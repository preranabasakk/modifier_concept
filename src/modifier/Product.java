package modifier;

public class Product {
    public String  productName;
    public String category;
    private int stockCount;

    public Product(String productName,String category,int stockCount){
        this.productName=productName;
        this.category=category;
        this.stockCount=stockCount;
    }

    public int getStockCount() {
        return stockCount;
    }

    public void setStockCount(int stockCount) {
        this.stockCount = stockCount;
    }
    public void restock(int amount) {
        stockCount=stockCount+amount;
    }
    public void sell (int amount){
        if(stockCount>amount) {
            stockCount = stockCount - amount;
        }
        else{
            System.out.println("restock immediatly");
        }
    }
}
class Maiin{
    public static void main (String[]args){
        Product product= new Product("smartphone","mobile",10);
        System.out.println(product.productName+" "+product.category+" "+product.getStockCount());
        product.productName="abs";
        product.category="laptop";
        product.restock(10);
        product.sell(30);

        System.out.println(product.productName+" "+product.category+" "+product.getStockCount());
    }
}