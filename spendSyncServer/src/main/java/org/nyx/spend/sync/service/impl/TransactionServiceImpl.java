package org.nyx.spend.sync.service.impl;

import org.nyx.spend.sync.domain.model.Transaction;
import org.nyx.spend.sync.mapper.TransactionMapper;
import org.nyx.spend.sync.service.TransactionService;
import org.springframework.stereotype.Service;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionMapper transactionMapper;

    public TransactionServiceImpl(TransactionMapper transactionMapper) {
        this.transactionMapper = transactionMapper;
    }

    @Override
    public Transaction selectById(String id) {
        return transactionMapper.selectById(id);
    }
}
