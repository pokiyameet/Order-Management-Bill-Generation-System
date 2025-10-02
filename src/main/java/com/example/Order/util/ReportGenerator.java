package com.example.Order.util;

import com.example.Order.model.Product;
import org.springframework.stereotype.Component;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@Component
public class ReportGenerator {

    public String generateThresholdReport(List<Product> lowStockProducts) throws IOException {
        String filePath = "threshold-report-" + LocalDate.now() + ".csv";

        try (FileWriter writer = new FileWriter(filePath)) {
            writer.append("Product ID,Product Name,Stock,Threshold\n");
            for (Product product : lowStockProducts) {
                writer.append(product.getProductId() + ",")
                        .append(product.getName() + ",")
                        .append(product.getStockQty() + ",")
                        .append("10\n"); // threshold = 10
            }
        }
        return filePath;
    }

    public String generateDailyReport(List<Product> allProducts) throws IOException {
        String filePath = "daily-report-" + LocalDate.now() + ".csv";

        try (FileWriter writer = new FileWriter(filePath)) {
            writer.append("Product ID,Product Name,Stock,Price,GST\n");
            for (Product product : allProducts) {
                writer.append(product.getProductId() + ",")
                        .append(product.getName() + ",")
                        .append(product.getStockQty() + ",")
                        .append(product.getPrice() + ",")
                        .append(product.getGst() + "\n");
            }
        }
        return filePath;
    }
}

