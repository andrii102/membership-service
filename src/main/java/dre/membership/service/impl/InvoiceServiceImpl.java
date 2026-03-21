package dre.membership.service.impl;

import dre.membership.dto.CreateInvoiceRequest;
import dre.membership.dto.InvoiceDTO;
import dre.membership.model.Invoice;
import dre.membership.model.InvoiceStatus;
import dre.membership.model.Membership;
import dre.membership.model.User;
import dre.membership.repository.InMemoryStorage;
import dre.membership.service.InvoiceService;
import dre.membership.service.PaymentHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import dre.membership.dto.CreatePaymentHistoryDTO;

@Service
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class InvoiceServiceImpl implements InvoiceService {
    private final InMemoryStorage storage;
    private final PaymentHistoryService paymentHistoryService;

    @Override
    public InvoiceDTO getById(Long id) {
        Invoice invoice = storage.findInvoiceById(id);
        return toDTO(invoice);
    }

    @Override
    public List<InvoiceDTO> getAll() {
        return storage.getAllInvoices().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public InvoiceDTO createInvoice(CreateInvoiceRequest request) {
        Membership membership = storage.findMembershipById(request.membershipId());
        User user = storage.findUserById(request.userId());

        Invoice invoice = Invoice.builder()
                .id(System.currentTimeMillis())
                .user(user)
                .membership(membership)
                .discount(request.discount())
                .subTotal(request.subTotal())
                .totalAmount(request.subTotal().subtract(request.discount()))
                .dueDate(request.dueDate())
                .status(request.status())
                .createdDate(LocalDateTime.now())
                .paidDate(request.paidDate())
                .description(request.description())
                .build();
        storage.addInvoice(invoice);
        return toDTO(invoice);
    }


    public InvoiceDTO payInvoice(Long invoiceId) {
        Invoice invoice = storage.findInvoiceById(invoiceId);

        // Prevent paying an already paid or cancelled invoice
        if (invoice.getStatus() == InvoiceStatus.PAID) {
            throw new IllegalStateException("Invoice is already paid.");
        }
        if (invoice.getStatus() == InvoiceStatus.CANCELED) {
            throw new IllegalStateException("Cannot pay a cancelled invoice.");
        }

        // Here normally is integration part with a payment provider.
        // Assuming the payment is successful:

        invoice.setStatus(InvoiceStatus.PAID);
        invoice.setPaidDate(LocalDateTime.now());

        // Create PaymentHistory record
        paymentHistoryService.create(new CreatePaymentHistoryDTO(
            invoice.getId(),
            invoice.getUser().getId(),
            invoice.getTotalAmount(),
            invoice.getPaidDate(),
            null, // Set actual payment method if available
            null  // Set actual payment status if available
        ));

        return toDTO(invoice);
    }

    public InvoiceDTO cancelInvoice(Long invoiceId) {
        Invoice invoice = storage.findInvoiceById(invoiceId);

        if (invoice.getStatus() == InvoiceStatus.PAID) {
            throw new IllegalStateException("Cannot cancel an invoice that has already been paid.");
        }

        invoice.setStatus(InvoiceStatus.CANCELED);
        return toDTO(invoice);
    }


    public List<InvoiceDTO> getUserInvoices(Long userId) {
        List<Invoice> invoices = storage.findAllInvoicesByUserId(userId);
        return invoices.stream().map(this::toDTO)
                .toList();
    }

    private InvoiceDTO toDTO(Invoice invoice) {
        return InvoiceDTO.builder()
                .id(invoice.getId())
                .membershipId(invoice.getMembership().getId())
                .userId(invoice.getUser().getId())
                .subTotal(invoice.getSubTotal())
                .totalAmount(invoice.getTotalAmount())
                .dueDate(invoice.getDueDate())
                .status(invoice.getStatus())
                .createdDate(invoice.getCreatedDate())
                .paidDate(invoice.getPaidDate())
                .description(invoice.getDescription())
                .discount(invoice.getDiscount())
                .build();
    }
}
