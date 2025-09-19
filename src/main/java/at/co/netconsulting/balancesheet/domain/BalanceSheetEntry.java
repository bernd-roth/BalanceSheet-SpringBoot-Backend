package at.co.netconsulting.balancesheet.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "incomeexpense")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BalanceSheetEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "orderdate")
    private LocalDate orderDate;

    @Column(name = "who")
    private String who;

    @Column(name = "position")
    private String position;

    @Column(name = "income", precision = 16, scale = 2)
    private BigDecimal income;

    @Column(name = "expense", precision = 16, scale = 2)
    private BigDecimal expense;

    @Column(name = "location")
    private String location;

    @Column(name = "comment")
    private String comment;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}