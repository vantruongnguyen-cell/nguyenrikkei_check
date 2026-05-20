package luyentap2;

public class NetworkDevice extends Asset {
    private int numberOfPorts;

    public NetworkDevice(String assetCode, String name, double purchasePrice, int numberOfPorts) {
        super(assetCode, name, purchasePrice);
        this.numberOfPorts = numberOfPorts;
    }

    @Override
    public double getMarketValue() {
        return getPurchasePrice() * 0.9;
    }

    @Override
    public String toString() {
        return "[NetworkDevice] "+super.toString()+
                ", So cong: " + numberOfPorts +
                ", Gia tri hien tai: " + getMarketValue();
    }
}
