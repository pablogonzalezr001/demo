package com.example.demo.dto;

import java.util.Optional;

public class ProcessedOrder {

   private String id;

   private Optional<String> status;

   public void setId(String id) {
       this.id = id;
   }

   public void setStatus(Optional<String> status) {
       this.status = status;
   }

   public String getId() {
       return id;
   }

   public Optional<String> getStatus() {
       return Optional.of(status.orElse("NONE"));
   }
}
