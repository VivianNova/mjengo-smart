package com.mjengo.calculation;

public class QuantityFormulas {

    // Cement: bags per m²
    public static final double CEMENT_BAGS_PER_SQM_BASIC    = 6.0;
    public static final double CEMENT_BAGS_PER_SQM_STANDARD = 7.0;
    public static final double CEMENT_BAGS_PER_SQM_HIGHEND  = 8.0;

    // Steel: kg per m²
    public static final double STEEL_KG_PER_SQM_BASIC    = 90.0;
    public static final double STEEL_KG_PER_SQM_STANDARD = 104.0;
    public static final double STEEL_KG_PER_SQM_HIGHEND  = 130.0;

    // Sand: tons per m²
    public static final double SAND_TONS_PER_SQM = 0.5;

    // Ballast: tons per m²
    public static final double BALLAST_TONS_PER_SQM = 0.8;

    // Ready-Mix: m³ per m²
    public static final double READYMIX_M3_PER_SQM = 0.15;

    public static double getCementBagsPerSqm(String finishingLevel) {
        switch (finishingLevel.toLowerCase()) {
            case "basic":    return CEMENT_BAGS_PER_SQM_BASIC;
            case "highend":
            case "high-end": return CEMENT_BAGS_PER_SQM_HIGHEND;
            default:         return CEMENT_BAGS_PER_SQM_STANDARD;
        }
    }

    public static double getSteelKgPerSqm(String finishingLevel) {
        switch (finishingLevel.toLowerCase()) {
            case "basic":    return STEEL_KG_PER_SQM_BASIC;
            case "highend":
            case "high-end": return STEEL_KG_PER_SQM_HIGHEND;
            default:         return STEEL_KG_PER_SQM_STANDARD;
        }
    }

    public static double getSandTonsPerSqm() {
        return SAND_TONS_PER_SQM;
    }

    public static double getBallastTonsPerSqm() {
        return BALLAST_TONS_PER_SQM;
    }

    public static double getReadyMixM3PerSqm() {
        return READYMIX_M3_PER_SQM;
    }
}
//        **Why a separate class for formulas:**
//
//If the Kenya Building Code updates the ratios, only this one file changes — `MaterialCalculator` never needs to be touched. All constants live here, all other classes read from here.
//
//**How quantities scale with finishing level:**
//        ```
//Total area = 45m² × 2 floors = 90m²
//
//Basic finish:
//Cement  = 90 × 6.0  = 540 bags
//        Steel   = 90 × 90.0 = 8,100 kg
//
//Standard finish:
//Cement  = 90 × 7.0   = 630 bags
//        Steel   = 90 × 104.0 = 9,360 kg
//
//High-End finish:
//Cement  = 90 × 8.0   = 720 bags
//        Steel   = 90 × 130.0 = 11,700 kg