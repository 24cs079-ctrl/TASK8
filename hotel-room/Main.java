import java.util.Scanner;

class HotelRoom {
    int nights;

    public HotelRoom(int nights) {
        this.nights = nights;
    }

    public double calculateRoomCharge() {
        return 0.0;
    }

    public double calculateDiscount() {
        return 0.0;
    }

    public double calculateFinalAmount() {
        return calculateRoomCharge() - calculateDiscount();
    }
}

class StandardRoom extends HotelRoom {
    static final double RATE_PER_NIGHT = 1500.0;
    static final int MIN_NIGHTS_FOR_DISCOUNT = 5;
    static final double DISCOUNT_RATE = 0.10;

    public StandardRoom(int nights) {
        super(nights);
    }

    @Override
    public double calculateRoomCharge() {
        return nights * RATE_PER_NIGHT;
    }

    @Override
    public double calculateDiscount() {
        if (nights >= MIN_NIGHTS_FOR_DISCOUNT) {
            return calculateRoomCharge() * DISCOUNT_RATE;
        }
        return 0.0;
    }
}

class DeluxeRoom extends HotelRoom {
    static final double RATE_PER_NIGHT = 2500.0;
    static final int MIN_NIGHTS_FOR_DISCOUNT = 4;
    static final double DISCOUNT_RATE = 0.15;

    public DeluxeRoom(int nights) {
        super(nights);
    }

    @Override
    public double calculateRoomCharge() {
        return nights * RATE_PER_NIGHT;
    }

    @Override
    public double calculateDiscount() {
        if (nights >= MIN_NIGHTS_FOR_DISCOUNT) {
            return calculateRoomCharge() * DISCOUNT_RATE;
        }
        return 0.0;
    }
}

class LuxurySuite extends HotelRoom {
    static final double RATE_PER_NIGHT = 5000.0;
    static final int MIN_NIGHTS_FOR_DISCOUNT = 3;
    static final double DISCOUNT_RATE = 0.20;

    public LuxurySuite(int nights) {
        super(nights);
    }

    @Override
    public double calculateRoomCharge() {
        return nights * RATE_PER_NIGHT;
    }

    @Override
    public double calculateDiscount() {
        if (nights >= MIN_NIGHTS_FOR_DISCOUNT) {
            return calculateRoomCharge() * DISCOUNT_RATE;
        }
        return 0.0;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int roomCategory = scanner.nextInt();
        int nights = scanner.nextInt();

        HotelRoom room;
        switch (roomCategory) {
            case 1:
                room = new StandardRoom(nights);
                break;
            case 2:
                room = new DeluxeRoom(nights);
                break;
            case 3:
                room = new LuxurySuite(nights);
                break;
            default:
                scanner.close();
                return;
        }

        double originalCharge = room.calculateRoomCharge();
        double discount = room.calculateDiscount();
        double finalAmount = room.calculateFinalAmount();

        System.out.printf("%.2f%n", originalCharge);
        System.out.printf("%.2f%n", discount);
        System.out.printf("%.2f%n", finalAmount);

        scanner.close();
    }
}
