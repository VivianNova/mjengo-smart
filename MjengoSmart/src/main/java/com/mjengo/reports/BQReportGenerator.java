package com.mjengo.reports;

import com.mjengo.model.Estimate;
import com.mjengo.model.Material;

public class BQReportGenerator {

    public String generate(Estimate estimate) {
        StringBuilder report = new StringBuilder();

        appendHeader(report, estimate);
        appendProjectSummary(report, estimate);
        appendMaterialsTable(report, estimate);
        appendCostBreakdown(report, estimate);
        appendFooter(report);

        return report.toString();
    }

    private void appendHeader(StringBuilder sb, Estimate estimate) {
        sb.append("=".repeat(60)).append("\n");
        sb.append("         MJENGO SMART — BILL OF QUANTITIES\n");
        sb.append("=".repeat(60)).append("\n");
        sb.append(String.format("Date:     %s%n",
                estimate.getDateGenerated().toLocalDate()));
        sb.append(String.format("Ref No:   EST-%04d%n",
                estimate.getEstimateId()));
        sb.append(String.format("Prepared: %s%n",
                estimate.getUser() != null
                        ? estimate.getUser().getName()
                        : "N/A"));
        sb.append("\n");
    }

    private void appendProjectSummary(StringBuilder sb, Estimate estimate) {
        sb.append("-".repeat(60)).append("\n");
        sb.append("PROJECT SUMMARY\n");
        sb.append("-".repeat(60)).append("\n");
        sb.append(String.format("%-25s %.2f m²%n",
                "Floor Area:",
                estimate.getBuilding().getFloorArea()));
        sb.append(String.format("%-25s %d%n",
                "Number of Floors:",
                estimate.getBuilding().getNumberOfFloors()));
        sb.append(String.format("%-25s %.2f m²%n",
                "Total Area:",
                estimate.getBuilding().getTotalArea()));
        sb.append(String.format("%-25s %s%n",
                "Finishing Level:",
                estimate.getBuilding().getFinishingLevel()));
        sb.append(String.format("%-25s %s%n",
                "Soil Type:",
                estimate.getSoilType().getSoilName()));
        sb.append(String.format("%-25s %.1fm%n",
                "Foundation Depth:",
                estimate.getSoilType().getRecommendedDepth()));
        sb.append("\n");
    }

    private void appendMaterialsTable(StringBuilder sb, Estimate estimate) {
        sb.append("-".repeat(60)).append("\n");
        sb.append("MATERIALS\n");
        sb.append("-".repeat(60)).append("\n");
        sb.append(String.format("%-15s %-10s %-10s %-12s %s%n",
                "Material", "Qty", "Unit",
                "Unit Price", "Total (KES)"));
        sb.append("-".repeat(60)).append("\n");

        for (Material material : estimate.getMaterials()) {
            if (material.getName().equalsIgnoreCase("Ready-Mix")) {
                continue;
            }
            sb.append(String.format("%-15s %-10.0f %-10s %-12.2f %,.2f%n",
                    material.getName(),
                    material.getQuantity(),
                    material.getUnitType(),
                    material.getUnitPrice(),
                    material.getTotalCost()));
        }
        sb.append("-".repeat(60)).append("\n");
        sb.append(String.format("%-47s %,.2f%n",
                "Materials Subtotal (KES):",
                estimate.getMaterialsSubtotal()));
        sb.append("\n");
    }

    private void appendCostBreakdown(StringBuilder sb, Estimate estimate) {
        sb.append("-".repeat(60)).append("\n");
        sb.append("COST BREAKDOWN\n");
        sb.append("-".repeat(60)).append("\n");
        sb.append(String.format("%-47s %,.2f%n",
                "Materials Subtotal:",
                estimate.getMaterialsSubtotal()));
        sb.append(String.format("%-47s %,.2f%n",
                "Labor (25%):",
                estimate.getLaborCost()));
        sb.append(String.format("%-47s %,.2f%n",
                "Professional Fees (8%):",
                estimate.getProfessionalFees()));
        sb.append(String.format("%-47s %,.2f%n",
                "Contingency (10%):",
                estimate.getContingency()));
        sb.append("=".repeat(60)).append("\n");
        sb.append(String.format("%-47s %,.2f%n",
                "TOTAL COST (KES):",
                estimate.getTotalCost()));
        sb.append("=".repeat(60)).append("\n");
        sb.append("\n");
    }

    private void appendFooter(StringBuilder sb) {
        sb.append("Note: Quantities and costs are estimates based on\n");
        sb.append("the Kenya Building Code (2024). Prices subject to\n");
        sb.append("market fluctuations. Consult a certified engineer\n");
        sb.append("before commencing construction.\n");
        sb.append("=".repeat(60)).append("\n");
    }
}


//        **Sample output from `generate()`:**
//        ```
//        ============================================================
//MJENGO SMART — BILL OF QUANTITIES
//============================================================
//Date:     2026-04-01
//Ref No:   EST-0001
//Prepared: John Kamau
//
//------------------------------------------------------------
//PROJECT SUMMARY
//------------------------------------------------------------
//Floor Area:               45.00 m²
//Number of Floors:         2
//Total Area:               90.00 m²
//Finishing Level:          Standard
//Soil Type:                BlackCotton
//Foundation Depth:         1.5m
//
//------------------------------------------------------------
//MATERIALS
//------------------------------------------------------------
//Material        Qty        Unit       Unit Price   Total (KES)
//------------------------------------------------------------
//Cement          851        Bags       750.00       638,250.00
//Steel           12,636     kg         120.00       1,516,320.00
//Sand            61         Tons       3,500.00     213,500.00
//Ballast         98         Tons       4,000.00     392,000.00
//        ------------------------------------------------------------
//Materials Subtotal (KES):                          2,760,070.00
//
//        ------------------------------------------------------------
//COST BREAKDOWN
//------------------------------------------------------------
//Materials Subtotal:                                2,760,070.00
//Labor (25%):                                         690,017.50
//Professional Fees (8%):                              220,805.60
//Contingency (10%):                                   276,007.00
//        ============================================================
//TOTAL COST (KES):                                  3,946,900.10
//        ============================================================