package ma.hanout.sales.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalesStats {
    private long totalSales;
    private Double totalRevenue;
    private Double todayRevenue;
    private Double weekRevenue;
    private Double monthRevenue;
    private Double averageSaleAmount;
}

