package com.polytechnic.cms.controller;

import com.polytechnic.cms.model.Fee;
import com.polytechnic.cms.repository.FeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fees")
@CrossOrigin(origins = "*")
public class FeeController {

    @Autowired
    private FeeRepository feeRepository;

    @GetMapping
    public List<Fee> getAllFees() {
        return feeRepository.findAll();
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Fee> updateFeeStatus(@PathVariable Long id, @RequestParam String status) {
        return feeRepository.findById(id)
                .map(fee -> {
                    fee.setStatus(status);
                    return ResponseEntity.ok(feeRepository.save(fee));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
