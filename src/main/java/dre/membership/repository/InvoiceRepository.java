package dre.membership.repository;

import dre.membership.model.Invoice;
import dre.membership.model.InvoiceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    List<Invoice> findByUserId(Long userId);
    List<Invoice> findByMembershipId(Long membershipId);
    List<Invoice> findByStatus(InvoiceStatus status);
}
