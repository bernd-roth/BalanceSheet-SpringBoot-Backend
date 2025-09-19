package at.co.netconsulting.balancesheet.repository;

import at.co.netconsulting.balancesheet.entity.BalanceSheetEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BalanceSheetRepository extends JpaRepository<BalanceSheetEntry, Integer> {

    List<BalanceSheetEntry> findByPosition(String position);

    List<BalanceSheetEntry> findByOrderDateBetween(LocalDate startDate, LocalDate endDate);

    List<BalanceSheetEntry> findByWhoContainingIgnoreCase(String who);

    List<BalanceSheetEntry> findByLocation(String location);
}