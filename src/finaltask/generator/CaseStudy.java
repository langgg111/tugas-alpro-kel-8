package finaltask.generator;

public enum CaseStudy {
    PERPUSTAKAAN(2, "Perpustakaan", "Tahun terbit", 1990, 2026);

    private final int code;
    private final String caseName;
    private final String attributeName;
    private final int minValue;
    private final int maxValue;

    CaseStudy(int code, String caseName, String attributeName, int minValue, int maxValue) {
        this.code = code;
        this.caseName = caseName;
        this.attributeName = attributeName;
        this.minValue = minValue;
        this.maxValue = maxValue;
    }

    public int getCode() {
        return code;
    }

    public String getCaseName() {
        return caseName;
    }

    public String getAttributeName() {
        return attributeName;
    }

    public int getMinValue() {
        return minValue;
    }

    public int getMaxValue() {
        return maxValue;
    }

    public static CaseStudy fromCode(int code) {
        for (CaseStudy study : values()) {
            if (study.code == code) {
                return study;
            }
        }
        throw new IllegalArgumentException("Kode studi kasus tidak valid: " + code);
    }
}
