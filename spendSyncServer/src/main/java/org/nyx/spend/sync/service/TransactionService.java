package org.nyx.spend.sync.service;

import org.nyx.spend.sync.domain.model.Transaction;

public interface TransactionService {
    public Transaction selectById(String id);
}
