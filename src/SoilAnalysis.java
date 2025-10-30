// SoilAnalysis.java
public class SoilAnalysis {
    private String farmerId;
    private String districtName;
    private double nitrogenLevel;
    private double phosphorusLevel;
    private double potassiumLevel;
    private String cropType;

    public SoilAnalysis(String farmerId, String districtName, double nitrogenLevel,
                        double phosphorusLevel, double potassiumLevel, String cropType) {
        this.farmerId = farmerId;
        this.districtName = districtName;
        this.nitrogenLevel = nitrogenLevel;
        this.phosphorusLevel = phosphorusLevel;
        this.potassiumLevel = potassiumLevel;
        this.cropType = cropType;
    }

    public String getFarmerId() { return farmerId; }
    public String getDistrictName() { return districtName; }
    public double getNitrogenLevel() { return nitrogenLevel; }
    public double getPhosphorusLevel() { return phosphorusLevel; }
    public double getPotassiumLevel() { return potassiumLevel; }
    public String getCropType() { return cropType; }

    public boolean isBalanced() {
        return nitrogenLevel >= 20 && nitrogenLevel <= 100 &&
                phosphorusLevel >= 20 && phosphorusLevel <= 100 &&
                potassiumLevel >= 20 && potassiumLevel <= 100;
    }

    public String calculateFertilizerNeed() {
        if (nitrogenLevel <= 0 || phosphorusLevel <= 0 || potassiumLevel <= 0) {
            throw new IllegalArgumentException("Invalid nutrient reading");
        }
        if (nitrogenLevel < 20) return "DEFICIENT - High application needed for Nitrogen";
        if (phosphorusLevel < 20) return "DEFICIENT - High application needed for Phosphorus";
        if (potassiumLevel < 20) return "DEFICIENT - High application needed for Potassium";
        if (nitrogenLevel > 100) return "EXCESS - Reduce Nitrogen application";
        if (phosphorusLevel > 100) return "EXCESS - Reduce Phosphorus application";
        if (potassiumLevel > 100) return "EXCESS - Reduce Potassium application";
        return "OPTIMAL - Maintenance fertilizer only";
    }

    @Override
    public String toString() {
        return String.format("Farmer ID: %s | District: %s | Crop: %s | N: %.1f | P: %.1f | K: %.1f",
                farmerId, districtName, cropType, nitrogenLevel, phosphorusLevel, potassiumLevel);
    }
}
