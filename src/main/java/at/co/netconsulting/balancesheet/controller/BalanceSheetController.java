package at.co.netconsulting.balancesheet.controller;

import at.co.netconsulting.balancesheet.entity.BalanceSheetEntry;
import at.co.netconsulting.balancesheet.repository.BalanceSheetRepository;
import at.co.netconsulting.balancesheet.service.BalanceSheetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/balance-sheet")
@CrossOrigin(origins = "*")
public class BalanceSheetController {

    @Autowired
    private BalanceSheetRepository balanceSheetRepository;

    @Autowired
    private BalanceSheetService balanceSheetService;

    @GetMapping
    public ResponseEntity<List<BalanceSheetEntry>> getAllEntries() {
        List<BalanceSheetEntry> entries = balanceSheetRepository.findAll();
        return ResponseEntity.ok(entries);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BalanceSheetEntry> getEntryById(@PathVariable Integer id) {
        Optional<BalanceSheetEntry> entry = balanceSheetRepository.findById(id);
        return entry.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<BalanceSheetEntry> createEntry(@RequestBody BalanceSheetEntry entry, @RequestHeader("Transaction-Id") String transactionId) {
        try {
            if (balanceSheetService.isTransactionProcessed(transactionId)) {
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
            }
            BalanceSheetEntry savedEntry = balanceSheetService.createEntryWithTransactionLog(entry, transactionId);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedEntry);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<BalanceSheetEntry> updateEntry(@PathVariable Integer id, @RequestBody BalanceSheetEntry updatedEntry, @RequestHeader("Transaction-Id") String transactionId) {
        try {
            if (balanceSheetService.isTransactionProcessed(transactionId)) {
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
            }
            BalanceSheetEntry savedEntry = balanceSheetService.updateEntryWithTransactionLog(id, updatedEntry, transactionId);
            return ResponseEntity.ok(savedEntry);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEntry(@PathVariable Integer id, @RequestHeader("Transaction-Id") String transactionId) {
        try {
            if (balanceSheetService.isTransactionProcessed(transactionId)) {
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
            }
            balanceSheetService.deleteEntryWithTransactionLog(id, transactionId);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @GetMapping("/by-position")
    public ResponseEntity<List<BalanceSheetEntry>> getEntriesByPosition(@RequestParam String position) {
        List<BalanceSheetEntry> entries = balanceSheetRepository.findByPosition(position);
        return ResponseEntity.ok(entries);
    }

    @GetMapping("/by-date-range")
    public ResponseEntity<List<BalanceSheetEntry>> getEntriesByDateRange(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        List<BalanceSheetEntry> entries = balanceSheetRepository.findByOrderDateBetween(startDate, endDate);
        return ResponseEntity.ok(entries);
    }

    @GetMapping("/search")
    public ResponseEntity<List<BalanceSheetEntry>> searchByWho(@RequestParam String who) {
        List<BalanceSheetEntry> entries = balanceSheetRepository.findByWhoContainingIgnoreCase(who);
        return ResponseEntity.ok(entries);
    }
}