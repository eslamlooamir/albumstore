package com.pgu.albumstore.service;

import com.pgu.albumstore.model.Invoice;

import java.util.List;

public interface InvoiceService {
     Invoice saveInvoice(Invoice invoice);
     List<Invoice> getAllInvoice();
}
