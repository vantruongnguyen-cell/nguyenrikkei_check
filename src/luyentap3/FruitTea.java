package luyentap3;

public class FruitTea extends Drink{
    public FruitTea(String id, String name, double price){
        super(id, name, price);
    }

    @Override
    public void prepare(){
        System.out.println("Lắc với đá và trái cây tươi");
    }

    @Override
    public String toString(){
        return "[FruitTea] " + super.toString();
    }
}
