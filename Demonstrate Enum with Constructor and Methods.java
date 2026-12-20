
enum Category {
    ELECTRONICS(101),
    CLOTHING(102),
    BOOKS(103);

    int code;

    Category(int code) {
        this.code = code;
    }

    int getCode() {
        return code;
    }
}

public class Main {
    public static void main(String[] args) {
        for (Category c : Category.values()) {
            System.out.println(
                c + " - " + c.getCode()
            );
        }
    }
}
