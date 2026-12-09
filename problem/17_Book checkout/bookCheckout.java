
class book {
    String name;
    int checkout;
    int bookCnt;

    void setInfo(String name, int bookCnt) {
        this.name = name;
        this.bookCnt = bookCnt;
    }

    void borrowBook(int checkout) {
        this.checkout = checkout;
        
        if (bookCnt < checkout) System.out.println("재고 부족");
        else {
            bookCnt -= checkout;
            System.out.println("대출 성공");
            System.out.println("남은 재고: " + bookCnt);
        }

        System.out.println(" ");
    }
    
    void returnBook(int cnt) {
        bookCnt += cnt;

        System.out.println("반납 성공");
        System.out.println("남은 재고: " + bookCnt);

        System.out.println(" ");
    }
    
    void showInfo() {
        System.out.println("도서명: " + this.name);
        System.out.println("재고: " + this.bookCnt);
    }
}

public class bookCheckout {
    public static void main(String[] args) {
        book Java = new book();
        
        Java.setInfo("Java", 1);
        Java.borrowBook(1);
        Java.borrowBook(1);

        Java.returnBook(1);
    }
}