package at.co.netconsulting.balancesheet.service;

import at.co.netconsulting.balancesheet.entity.BalanceSheetEntry;
import at.co.netconsulting.balancesheet.entity.TransactionLog;
import at.co.netconsulting.balancesheet.repository.BalanceSheetRepository;
import at.co.netconsulting.balancesheet.repository.TransactionLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class BalanceSheetService {

    @Autowired
    private BalanceSheetRepository balanceSheetRepository;

    @Autowired
    private TransactionLogRepository transactionLogRepository;

    @Transactional
    public BalanceSheetEntry createEntryWithTransactionLog(BalanceSheetEntry entry, String transactionId) {
        if (transactionLogRepository.existsByTransactionIdAndProcessedTrue(transactionId)) {
            throw new IllegalArgumentException("Transaction already processed: " + transactionId);
        }

        TransactionLog transactionLog = new TransactionLog(transactionId);
        transactionLogRepository.save(transactionLog);

        BalanceSheetEntry savedEntry = balanceSheetRepository.save(entry);

        transactionLog.setProcessed(true);
        transactionLogRepository.save(transactionLog);

        return savedEntry;
    }

    @Transactional
    public BalanceSheetEntry updateEntryWithTransactionLog(Integer id, BalanceSheetEntry updatedEntry, String transactionId) {
        if (transactionLogRepository.existsByTransactionIdAndProcessedTrue(transactionId)) {
            throw new IllegalArgumentException("Transaction already processed: " + transactionId);
        }

        Optional<BalanceSheetEntry> existingEntry = balanceSheetRepository.findById(id);
        if (existingEntry.isEmpty()) {
            throw new IllegalArgumentException("Entry not found with id: " + id);
        }

        TransactionLog transactionLog = new TransactionLog(transactionId);
        transactionLogRepository.save(transactionLog);

        BalanceSheetEntry entry = existingEntry.get();
        entry.setOrderDate(updatedEntry.getOrderDate());
        entry.setWho(updatedEntry.getWho());
        entry.setPosition(updatedEntry.getPosition());
        entry.setIncome(updatedEntry.getIncome());
        entry.setExpense(updatedEntry.getExpense());
        entry.setLocation(updatedEntry.getLocation());
        entry.setComment(updatedEntry.getComment());

        BalanceSheetEntry savedEntry = balanceSheetRepository.save(entry);

        transactionLog.setProcessed(true);
        transactionLogRepository.save(transactionLog);

        return savedEntry;
    }

    @Transactional
    public void deleteEntryWithTransactionLog(Integer id, String transactionId) {
        if (transactionLogRepository.existsByTransactionIdAndProcessedTrue(transactionId)) {
            throw new IllegalArgumentException("Transaction already processed: " + transactionId);
        }

        if (!balanceSheetRepository.existsById(id)) {
            throw new IllegalArgumentException("Entry not found with id: " + id);
        }

        TransactionLog transactionLog = new TransactionLog(transactionId);
        transactionLogRepository.save(transactionLog);

        balanceSheetRepository.deleteById(id);

        transactionLog.setProcessed(true);
        transactionLogRepository.save(transactionLog);
    }

    public boolean isTransactionProcessed(String transactionId) {
        return transactionLogRepository.existsByTransactionIdAndProcessedTrue(transactionId);
    }
}