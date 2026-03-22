package dre.membership.service.impl;

import dre.membership.dto.CreateInvoiceRequest;
import dre.membership.dto.CreatePaymentHistoryDTO;
import dre.membership.dto.InvoiceDTO;
import dre.membership.exception.EntityNotFound;
import dre.membership.model.Invoice;
import dre.membership.model.InvoiceStatus;
import dre.membership.model.Membership;
import dre.membership.model.User;
import dre.membership.repository.InvoiceRepository;
import dre.membership.repository.MembershipRepository;
import dre.membership.repository.UserRepository;
import dre.membership.service.InvoiceService;
import dre.membership.service.PaymentHistoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class InvoiceServiceImpl implements InvoiceService {
    private final InvoiceRepository invoiceRepository;
    private final MembershipRepository membershipRepository;
    private final UserRepository userRepository;
    private final PaymentHistoryService paymentHistoryService;

    @Override
    @Transactional(readOnly = true)
    public InvoiceDTO getById(Long id) {
        log.info("Retrieving invoice with ID: {}", id);
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Invoice not found with ID: {}", id);
                    return new EntityNotFound("Invoice not found");
                });
        return toDTO(invoice);
    }

    @Override
    @Transactional(readOnly = true)
    public List<InvoiceDTO> getAll() {
        log.info("Retrieving all invoices");
        return invoiceRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public InvoiceDTO createInvoice(CreateInvoiceRequest request) {
        log.info("Creating new invoice for membership ID: {}", request.membershipId());

        Membership membership = membershipRepository.findById(request.membershipId())
                .orElseThrow(() -> new EntityNotFound("Membership not found"));
        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new EntityNotFound("User not found"));

        Invoice invoice = Invoice.builder()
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

        Invoice savedInvoice = invoiceRepository.save(invoice);
        log.info("Invoice created successfully with ID: {}", savedInvoice.getId());
        return toDTO(savedInvoice);
    }

    @Override
    public InvoiceDTO payInvoice(Long invoiceId) {
        log.info("Processing payment for invoice ID: {}", invoiceId);
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new EntityNotFound("Invoice not found"));

        if (invoice.getStatus() == InvoiceStatus.PAID) {
            throw new IllegalStateException("Invoice is already paid.");
        }
        if (invoice.getStatus() == InvoiceStatus.CANCELED) {
            throw new IllegalStateException("Cannot pay a cancelled invoice.");
        }

        invoice.setStatus(InvoiceStatus.PAID);
        invoice.setPaidDate(LocalDateTime.now());
        Invoice savedInvoice = invoiceRepository.save(invoice);

        paymentHistoryService.create(new CreatePaymentHistoryDTO(
            invoice.getId(),
            invoice.getUser().getId(),
            invoice.getTotalAmount(),
            invoice.getPaidDate(),
            null,
            null
        ));

        log.info("Payment processed successfully for invoice ID: {}", invoiceId);
        return toDTO(savedInvoice);
    }

    @Override
    public InvoiceDTO cancelInvoice(Long invoiceId) {
        log.info("Cancelling invoice ID: {}", invoiceId);
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new EntityNotFound("Invoice not found"));

        if (invoice.getStatus() == InvoiceStatus.PAID) {
            throw new IllegalStateException("Cannot cancel an invoice that has already been paid.");
        }

        invoice.setStatus(InvoiceStatus.CANCELED);
        Invoice savedInvoice = invoiceRepository.save(invoice);
        log.info("Invoice cancelled successfully");
        return toDTO(savedInvoice);
    }

    @Override
    @Transactional(readOnly = true)
    public List<InvoiceDTO> getUserInvoices(Long userId) {
        log.info("Retrieving invoices for user ID: {}", userId);
        List<Invoice> invoices = invoiceRepository.findByUserId(userId);
        return invoices.stream().map(this::toDTO).toList();
    }

    private InvoiceDTO toDTO(Invoice invoice) {
        return InvoiceDTO.builder()
                .id(invoice.getId())
                .membershipId(invoice.getMembership() != null ? invoice.getMembership().getId() : null)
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
