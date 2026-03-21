package dre.membership.service;

import dre.membership.dto.CreateInvoiceRequest;
import dre.membership.dto.InvoiceDTO;

import java.util.List;

public interface InvoiceService {
    InvoiceDTO getById(Long id);

    List<InvoiceDTO> getAll();

    InvoiceDTO createInvoice(CreateInvoiceRequest request);

    InvoiceDTO payInvoice(Long invoiceId);

    List<InvoiceDTO> getUserInvoices(Long userId);

    InvoiceDTO cancelInvoice(Long invoiceId);
}
