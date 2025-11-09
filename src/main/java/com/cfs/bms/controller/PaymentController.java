package com.cfs.bms.controller;

import com.cfs.bms.dto.PaymentDto;
import com.cfs.bms.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@CrossOrigin(origins = "")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<PaymentDto> createPayment(@RequestBody PaymentDto paymentDto){
        PaymentDto create = paymentService.createPayment(paymentDto);
        return ResponseEntity.ok(create);
    }
    @GetMapping("/{transactionId}")
    public ResponseEntity<PaymentDto> getByTransactionId(@PathVariable String transactionId) {
        PaymentDto paymentDto = paymentService.getByTransactionId(transactionId);
        return ResponseEntity.ok(paymentDto);
    }
}
