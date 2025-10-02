package com.example.Order.service;

import com.example.Order.model.Product;
import com.example.Order.repository.ProductRepository;
import com.example.Order.util.ReportGenerator;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReportService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ReportGenerator reportGenerator;

    @Autowired
    private EmailService emailService;

    private static final int THRESHOLD = 35;

    public void sendThresholdReport() throws IOException, MessagingException {
        List<Product> lowStockProducts = productRepository.findAll().stream()
                .filter(p -> p.getStockQty() < THRESHOLD)
                .collect(Collectors.toList());

        if (!lowStockProducts.isEmpty()) {
            String filePath = reportGenerator.generateThresholdReport(lowStockProducts);

            emailService.sendReport(
                    "pokiyameet0@gmail.com",
                    "Threshold Report - Low Stock Products",
                    "Dear Admin,\n\nPlease find attached the threshold report.\n\nRegards,\nInventory System",
                    filePath
            );
        }
    }

    public void sendDailyReport() throws IOException, MessagingException {
        List<Product> allProducts = productRepository.findAll();
        String filePath = reportGenerator.generateDailyReport(allProducts);

        emailService.sendReport(
                "pokiyameet0@gmail.com",
                "Daily Product Report",
                "Dear Admin,\n\nPlease find attached the daily product report.\n\nRegards,\nInventory System",
                filePath
        );
    }
}
