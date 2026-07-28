package com.example.Billing.Util;

import java.time.Year;

public class InvoiceNumberGenerator {
    private InvoiceNumberGenerator() {
    }

    public static String generate(long id) {

        return "INV"
                + Year.now().getValue()
                + String.format("%05d", id);

    }
}
