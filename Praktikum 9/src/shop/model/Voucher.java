package shop.model;

/** Voucher diskon yang dirakit melalui Builder. */
public class Voucher {
    private final String code;
    private final int percent;
    private final long minimumPurchase;
    private final String description;

    private Voucher(Builder builder) {
        this.code = builder.code;
        this.percent = builder.percent;
        this.minimumPurchase = builder.minimumPurchase;
        this.description = builder.description;
    }

    public static class Builder {
        private final String code;
        private final int percent;
        private long minimumPurchase;
        private String description = "";

        public Builder(String code, int percent) {
            this.code = code;
            this.percent = percent;
        }

        public Builder minimumPurchase(long minimumPurchase) {
            this.minimumPurchase = minimumPurchase;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Voucher build() {
            if (percent < 1 || percent > 50) {
                throw new IllegalStateException(
                        "Persentase voucher harus antara 1 dan 50");
            }
            return new Voucher(this);
        }
    }

    public String getCode() { return code; }
    public int getPercent() { return percent; }
    public long getMinimumPurchase() { return minimumPurchase; }
    public String getDescription() { return description; }
}
