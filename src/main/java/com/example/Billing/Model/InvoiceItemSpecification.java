package com.example.Billing.Model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "invoice_item_specifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvoiceItemSpecification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "invoice_item_id")
    private InvoiceItem invoiceItem;

    private String specificationName;

    private String specificationValue;

}
