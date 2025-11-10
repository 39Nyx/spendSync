package org.nyx.spend.sync.controller;

import org.nyx.spend.sync.domain.model.Transaction;
import org.nyx.spend.sync.service.TransactionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transaction")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/select")
    public Transaction selectById(@RequestParam("id") String id) {
        return transactionService.selectById(id);
    }

}
