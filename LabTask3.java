class Computer{
    protected int wordsize;
    protected int memorysize;
    protected int storagesize;
    protected String speed;

    Computer(){
        wordsize = 8;
        memorysize = 32;
        storagesize = 256;
        speed = "5G";
    }

    Computer(int a, int b, int c, String d){
        wordsize = a;
        memorysize = b;
        storagesize = c;
        speed = d;
    }

    void display(){
        System.out.println("Word size " + wordsize + " Memory size " + memorysize
        + " Storage size " + storagesize + " Speed " + speed);
    }
}

class Laptop extends Computer{
    private double length;
    private double width;
    private double height;
    private double weight;

    Laptop(){
        super();
        length = 7;
        width = 5;
        height = 6;
        weight = 75;
    }

    Laptop(int a, int b, int c, String d, double e, double f, double g, double h){
        super(a,b,c,d);
        length = e;
        width = f;
        height = g;
        weight = h;
    }

    void display(){
        super.display();
        System.out.println("Length " + length + " Width " + width
                + " Height " + height + " Weight " + weight);
    }
}