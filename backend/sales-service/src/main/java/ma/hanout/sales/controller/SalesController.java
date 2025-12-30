package ma.hanout.sales.controller;

import jakarta.validation.Valid;
import ma.hanout.sales.dto.SaleRequest;
import ma.hanout.sales.dto.SaleResponse;
import ma.hanout.sales.dto.SalesStats;
import ma.hanout.sales.service.SalesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/sales")
public class SalesController {

    @Autowired
    private SalesService salesService;

    private Long getHanoutId(String hanoutIdHeader) {
        if (hanoutIdHeader == null) {
            throw new RuntimeException("Non autorisé");
        }
        return Long.parseLong(hanoutIdHeader);
    }

    @GetMapping
    public ResponseEntity<List<SaleResponse>> getAllSales(
            @RequestHeader("X-Hanout-Id") String hanoutIdHeader) {
        Long hanoutId = getHanoutId(hanoutIdHeader);
        List<SaleResponse> sales = salesService.getAllSales(hanoutId);
        return ResponseEntity.ok(sales);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getSaleById(
            @PathVariable Long id,
            @RequestHeader("X-Hanout-Id") String hanoutIdHeader) {
        try {
            Long hanoutId = getHanoutId(hanoutIdHeader);
            SaleResponse sale = salesService.getSaleById(id, hanoutId);
            return ResponseEntity.ok(sale);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(e.getMessage()));
        }
    }

    @PostMapping
    public ResponseEntity<?> createSale(
            @Valid @RequestBody SaleRequest request,
            @RequestHeader("X-Hanout-Id") String hanoutIdHeader) {
        try {
            Long hanoutId = getHanoutId(hanoutIdHeader);
            SaleResponse sale = salesService.createSale(request, hanoutId);
            return ResponseEntity.status(HttpStatus.CREATED).body(sale);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(e.getMessage()));
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<SalesStats> getSalesStats(
            @RequestHeader("X-Hanout-Id") String hanoutIdHeader) {
        Long hanoutId = getHanoutId(hanoutIdHeader);
        SalesStats stats = salesService.getSalesStats(hanoutId);
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/period")
    public ResponseEntity<List<SaleResponse>> getSalesByPeriod(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end,
            @RequestHeader("X-Hanout-Id") String hanoutIdHeader) {
        Long hanoutId = getHanoutId(hanoutIdHeader);
        List<SaleResponse> sales = salesService.getSalesByPeriod(hanoutId, start, end);
        return ResponseEntity.ok(sales);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Sales Service is running");
    }

    private static class ErrorResponse {
        private String message;

        public ErrorResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }
    }
}

