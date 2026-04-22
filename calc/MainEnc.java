import java.util.ArrayList;

class Product {
    private int pid;
    private String productName;
    private double price;
    private int quantity;

    public Product(int pid, String productName, double price, int quantity) {
        super();
        this.pid = pid;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public int getPid() {   // should return int
        return pid;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {   // setter should be void
        this.price = price;
    }

    public int getQuantity() {   // should return int
        return quantity;
    }

    public String getProductName() {
        return productName;
    }
}
public class MainEnc {
    public static void main(String[] args) {
        ArrayList<Product> list=new ArrayList<Product>();
        list.add(new Product(1, "mobile ", 20000, 30));
        list.add(new Product(1, "mobile ", 20000, 30));
        list.add(new Product(1, "mobile ", 20000, 30));
        list.add(new Product(1, "mobile ", 20000, 30));
        list.add(new Product(1, "mobile ", 20000, 30));
        list.add(new Product(1, "mobile ", 20000, 30));
        System.out.println("Product ID\tProduct Name\tPrice\t\tQuantity");
        for(Product p:list){
            String result = String.format("\t%d\t%s\t\t%f\t%d", p.getPid(),p.getProductName(),p.getPrice(),p.getQuantity());
            System.out.println(result);
        }
    //     Product p1 = new Product(1, "mobile", 20000, 10);
    //     String result = String.format("Pid=%d, PName=%s, Price=%.2f and Quantity=%d",
    //                                   p1.getPid(), p1.getProductName(), p1.getPrice(), p1.getQuantity());
    //     System.out.println(result);
    // }
}
}
