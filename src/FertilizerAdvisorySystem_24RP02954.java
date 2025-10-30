// FertilizerAdvisorySystem_24RP02954.java
public class FertilizerAdvisorySystem_24RP02954 {

    public void analyzeSamples(SoilAnalysis[] samples) {
        int balancedCount = 0;
        int deficientCount = 0;
        int excessCount = 0;
        int invalidCount = 0;

        System.out.println("=== IHINDUKA CONNECT - FERTILIZER ADVISORY REPORT ===");
        System.out.println();

        for (SoilAnalysis sample : samples) {
            System.out.println(sample);
            try {
                String recommendation = sample.calculateFertilizerNeed();
                System.out.println("Recommendation: " + recommendation);

                if (sample.isBalanced()) balancedCount++;
                else if (recommendation.contains("DEFICIENT")) deficientCount++;
                else if (recommendation.contains("EXCESS")) excessCount++;

            } catch (IllegalArgumentException e) {
                System.out.println("Recommendation: INVALID - " + e.getMessage());
                invalidCount++;
            }

            System.out.println("----------------------------------------");
        }

        System.out.println("=== SUMMARY REPORT ===");
        System.out.println("Balanced Samples: " + balancedCount);
        System.out.println("Deficient Samples: " + deficientCount);
        System.out.println("Excess Samples: " + excessCount);
        System.out.println("Invalid Samples: " + invalidCount);
        System.out.println("Total Samples Analyzed: " + samples.length);
    }

    public static void main(String[] args) {
        FertilizerAdvisorySystem_24RP02954 system = new FertilizerAdvisorySystem_24RP02954();

        SoilAnalysis balanced = new SoilAnalysis("F101", "Kicukiro", 50.0, 70.0, 80.0, "Maize");
        SoilAnalysis deficient = new SoilAnalysis("F202", "Gasabo", 13.0, 15.0, 60.0, "Potato");
        SoilAnalysis invalid = new SoilAnalysis("F303", "Nyarugenge", -5.0, 90.0, 85.0, "Beans");
        SoilAnalysis excess = new SoilAnalysis("F404", "Kamonyi", 150.0, 45.0, 60.0, "Wheat");
        SoilAnalysis mixedDef = new SoilAnalysis("F505", "Bugesera", 15.0, 18.0, 12.0, "Rice");

        SoilAnalysis[] samples = { balanced, deficient, invalid, excess, mixedDef };
        system.analyzeSamples(samples);
    }
}
