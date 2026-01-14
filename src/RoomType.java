public enum RoomType {
    //Hotel room type

    STANDARD(100.0, 1),
    DOUBLE(150.0,2),
    DELUXE(500.0,6),
    SUITE(300.0, 4);

    private final double basePrice;
    private final int maxOccupancy;

    RoomType(double basePrice, int maxOccupancy){
        //if(basePrice <= 0){
            //throw new IllegalArgumentException("Base price cannot be 0 or less");
        //}
        //if(maxOccupancy <= 0){
            //throw new IllegalArgumentException("Max occupancy cannot be 0 or less");
        //}
        this.basePrice = basePrice;
        this.maxOccupancy = maxOccupancy;
    }

    public double getBasePRice(){
        return this.basePrice;
    }

    public int getMaxOccupancy(){
        return this.maxOccupancy;
    }

}
