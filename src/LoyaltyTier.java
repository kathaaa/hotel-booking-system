public enum LoyaltyTier {

    REGULAR(0.0),
    SILVER(0.10),
    GOLD(0.15),
    PLATINUM(0.20);

    private final double discountRate;
    LoyaltyTier(double discountRate){
        this.discountRate = discountRate;
    }

    public double getDiscountRate(){
        return this.discountRate;
    }


}
