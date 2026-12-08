import java.util.Scanner;

class publication {
    String title;
    double price;

    void set(String title, double price) {
        this.title = title;
        this.price = price;
    }

    String getTitle() {
        return title;
    }

    double getPrice() {
        return price;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
    }
}

class book extends publication {
    int pageCount;

    void set(String title, double price, int pageCount) {
        super.set(title, price);
        this.pageCount = pageCount;
    }

    int getPageCount() {
        return pageCount;
    }

    void display() {
        super.display();
        System.out.println("Page Count: " + pageCount);
    }
}

class tape extends publication {
    double playingTime;

    void set(String title, double price, double playingTime) {
        super.set(title, price);
        this.playingTime = playingTime;
    }

    double getPlayingTime() {
        return playingTime;
    }

    void display() {
        super.display();
        System.out.println("Playing Time (minutes): " + playingTime);
    }
}

class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        book b = new book();
        System.out.println("Enter Book Details:");
        System.out.print("Title: ");
        String bTitle = sc.nextLine();
        System.out.print("Price: ");
        double bPrice = sc.nextDouble();
        System.out.print("Page Count: ");
        int pages = sc.nextInt();
        b.set(bTitle, bPrice, pages);

        tape t = new tape();
        System.out.println("\nEnter Tape Details:");
        sc.nextLine();
        System.out.print("Title: ");
        String tTitle = sc.nextLine();
        System.out.print("Price: ");
        double tPrice = sc.nextDouble();
        System.out.print("Playing Time (in minutes): ");
        double time = sc.nextDouble();
        t.set(tTitle, tPrice, time);

        System.out.println("\n--- Book Data ---");
        b.display();

        System.out.println("\n--- Tape Data ---");
        t.display();


    }
}