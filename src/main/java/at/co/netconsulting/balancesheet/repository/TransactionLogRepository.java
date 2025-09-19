package at.co.netconsulting.balancesheet.repository;

import at.co.netconsulting.balancesheet.entity.TransactionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TransactionLogRepository extends JpaRepository<TransactionLog, String> {

    Optional<TransactionLog> findByTransactionIdAndProcessedTrue(String transactionId);

    boolean existsByTransactionIdAndProcessedTrue(String transactionId);
}