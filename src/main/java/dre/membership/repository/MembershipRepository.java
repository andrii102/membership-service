package dre.membership.repository;

import dre.membership.model.Membership;
import dre.membership.model.MembershipStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MembershipRepository extends JpaRepository<Membership, Long> {
    List<Membership> findByUserId(Long userId);
    List<Membership> findByUserIdAndStatus(Long userId, MembershipStatus status);
    Optional<Membership> findByUserIdAndPlanId(Long userId, Long planId);
}
