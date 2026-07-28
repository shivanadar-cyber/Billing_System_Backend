package com.example.Billing.Model;

import com.example.Billing.ExchangeStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "exchange")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Exchange {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long exchangeId;

    // Return Record
    @OneToOne
    @JoinColumn(name = "return_id")
    private ReturnProduct returnProduct;

    // Old Sold Inventory
    @ManyToOne
    @JoinColumn(name = "old_inventory_id")
    private Inventory oldInventory;

    // New Inventory Given
    @ManyToOne
    @JoinColumn(name = "new_inventory_id")
    private Inventory newInventory;

    // Invoice Generated (optional)
    @ManyToOne
    @JoinColumn(name = "new_invoice_id")
    private Invoice newInvoice;

    private LocalDate exchangeDate;

    private Long oldProductPrice;

    private Long newProductPrice;

    private Long priceDifference;

    private String remarks;

    @Enumerated(EnumType.STRING)
    private ExchangeStatus status;

}
