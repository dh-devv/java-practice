
class Product {
    String name;
    int price;
    int count;

    void setInfo(String name, int price, int count) {
        this.name = name;
        this.price = price;
        this.count = count;
    }

    void printInfo() {
        System.out.println("==== 상품 정보 ====");

        System.out.println(String.format("상품명: %s", this.name));
        System.out.println(String.format("가격: %d", this.price));
        System.out.println(String.format("재고: %d", this.count));
        
        System.out.println("-------------------");
    }
}


public class ProductManager {
    public static void main(String[] args) {
        Product keyboard = new Product();
        Product mouse = new Product();

        keyboard.setInfo("키보드", 20000, 10);
        mouse.setInfo("마우스", 25000, 15);

        keyboard.printInfo();
        mouse.printInfo();
        
    }
}