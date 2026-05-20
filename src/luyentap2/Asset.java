package luyentap2;

public abstract class Asset {
    private String assetCode;
    private String name;
    private double purchasePrice;

    public Asset(String assetCode, String name, double purchasePrice) {
        this.assetCode = assetCode;
        this.name = name;
        this.purchasePrice = purchasePrice;
    }
    public String getAssetCode() {
        return assetCode;
    }
    public String getName() {
        return name;
    }
    public double getPurchasePrice() {
        return purchasePrice;
    }
    public void setPurchasePrice(double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public abstract double getMarketValue();
    @Override
    public String toString() {
        return "Ma TS: " + assetCode + ", Ten: " + name + ", Gia mua: " + purchasePrice;
    }
}
