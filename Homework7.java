abstract class Printer {
    String model;
    int printedCount, availableCount;

    Printer(String model, int availableCount) {
        this.model = model;
        this.printedCount = 0;
        this.availableCount = availableCount;
    }

    abstract boolean print();
}

class InkjetPrinter extends Printer {
    InkjetPrinter(String model, int availableCount) {
        super(model, availableCount);
    }

    public boolean print() {
        if (availableCount > 0) {
            this.printedCount++;
            this.availableCount--;
            return true;
        } else {
            System.out.println(model + ": " + (printedCount + 1) + "매째 인쇄 실패 - 잉크 부족.");
            return false;
        }
    }
}

class LaserPrinter extends Printer {
    LaserPrinter(String model, int availableCount) {
        super(model, availableCount);
    }

    public boolean print() {
        if (availableCount > 0) {
            this.printedCount++;
            this.availableCount--;
            return true;
        } else {
            System.out.println(model + ": " + (printedCount + 1) + "매째 인쇄 실패 - 토너 부족.");
            return false;
        }
    }
}

public class Homework7 {
    public static void main(String[] args) {
        InkjetPrinter inkjet = new InkjetPrinter("Brother DCP-T730DW", 7500);
        LaserPrinter laser = new LaserPrinter("Canon MFC643Cdw", 1500);
        while (inkjet.print());
        while (laser.print());
    }
}
