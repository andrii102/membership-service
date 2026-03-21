package dre.membership.repository;

import dre.membership.exception.EntityNotFound;
import dre.membership.model.*;
import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class InMemoryStorage {
    @Getter
    private final List<User> users = new ArrayList<>();
    @Getter
    private final List<MembershipPlan> plans = new ArrayList<>();
    private final List<Membership> memberships = new ArrayList<>();
    private final List<Invoice> invoices = new ArrayList<>();
    private final List<PaymentHistory> paymentHistories = new ArrayList<>();

    public User findUserById(Long userId) {
        return users.stream()
                .filter(user -> user.getId().equals(userId))
                .findFirst()
                .orElseThrow(() -> new EntityNotFound("User not found"));
    }

    public User findUserByEmail(String email) {
        return users.stream()
                .filter(user -> user.getEmail().equals(email))
                .findFirst()
                .orElseThrow(() -> new EntityNotFound("User not found"));
    }

    public User findUserByUsername(String username) {
        return users.stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst()
                .orElseThrow(() -> new EntityNotFound("User not found"));
    }

    public User findUserByPhoneNumber(String phoneNumber) {
        return users.stream()
                .filter(user -> user.getPhoneNumber().equals(phoneNumber))
                .findFirst()
                .orElseThrow(() -> new EntityNotFound("User not found"));
    }

    public MembershipPlan findPlanById(Long planId) {
        return plans.stream()
                .filter(plan -> plan.getId().equals(planId))
                .findFirst()
                .orElseThrow(() -> new EntityNotFound("Membership plan not found"));
    }

    public Membership findMembershipById(Long membershipId) {
        return memberships.stream()
                .filter(membership -> membership.getId().equals(membershipId))
                .findFirst()
                .orElseThrow(() -> new EntityNotFound("Membership not found"));
    }

    public Invoice findInvoiceById(Long invoiceId) {
        return invoices.stream()
                .filter(invoice -> invoice.getId().equals(invoiceId))
                .findFirst()
                .orElseThrow(() -> new EntityNotFound("Invoice not found"));
    }

    public PaymentHistory findPaymentHistoryById(Long paymentHistoryId) {
        return paymentHistories.stream()
                .filter(paymentHistory -> paymentHistory.getId().equals(paymentHistoryId))
                .findFirst()
                .orElseThrow(() -> new EntityNotFound("Payment history not found"));
    }

    public List<Invoice> findAllInvoicesByUserId(Long userId) {
        return invoices.stream()
                .filter(invoice -> invoice.getUser().getId().equals(userId))
                .toList();
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void addPlan(MembershipPlan plan) {
        plans.add(plan);
    }

    public void addMembership(Membership membership) {
        memberships.add(membership);
    }

    public void addInvoice(Invoice invoice) {
        invoices.add(invoice);
    }

    public void addPaymentHistory(PaymentHistory paymentHistory) {
        paymentHistories.add(paymentHistory);
    }

    public List<PaymentHistory> getAllPaymentHistories() {
        return paymentHistories;
    }

    public List<Invoice> getAllInvoices() {
        return invoices;
    }

}
