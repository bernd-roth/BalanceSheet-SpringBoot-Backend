package at.co.netconsulting.balancesheet.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "transaction_log")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionLog {

    @Id
    @Column(name = "transaction_id", length = 50)
    private String transactionId;

    @Column(name = "timestamp", insertable = false, updatable = false)
    private LocalDateTime timestamp;

    @Column(name = "processed")
    private Boolean processed = false;

    public TransactionLog(String transactionId) {
        this.transactionId = transactionId;
        this.processed = false;
    }
}