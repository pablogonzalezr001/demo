package com.example.demo.dto;

import java.util.Optional;

public record ProcessedTransaction(String id,
        Optional<String> status) {
}
