import java.util.Scanner;

abstract class PowerPlant {
    String plantName;
    static final double RATE_PER_KWH = 6.0;

    public PowerPlant(String plantName) {
        this.plantName = plantName;
    }

    public abstract double calculateEnergy();

    public double calculateRevenue() {
        return calculateEnergy() * RATE_PER_KWH;
    }

    public void displayReport() {
        System.out.println(plantName);
        System.out.printf("%.2f%n", calculateEnergy());
        System.out.printf("%.2f%n", calculateRevenue());
    }
}

class SolarPlant extends PowerPlant {
    double numPanels;
    double powerPerPanel;
    double sunlightHours;

    public SolarPlant(String plantName, double numPanels, double powerPerPanel, double sunlightHours) {
        super(plantName);
        this.numPanels = numPanels;
        this.powerPerPanel = powerPerPanel;
        this.sunlightHours = sunlightHours;
    }

    @Override
    public double calculateEnergy() {
        return numPanels * powerPerPanel * sunlightHours;
    }
}

class WindPlant extends PowerPlant {
    double numTurbines;
    double powerPerTurbine;
    double operatingHours;

    public WindPlant(String plantName, double numTurbines, double powerPerTurbine, double operatingHours) {
        super(plantName);
        this.numTurbines = numTurbines;
        this.powerPerTurbine = powerPerTurbine;
        this.operatingHours = operatingHours;
    }

    @Override
    public double calculateEnergy() {
        return numTurbines * powerPerTurbine * operatingHours * 0.40;
    }
}

class HydroPlant extends PowerPlant {
    double waterFlow;
    double height;
    double operatingHours;

    public HydroPlant(String plantName, double waterFlow, double height, double operatingHours) {
        super(plantName);
        this.waterFlow = waterFlow;
        this.height = height;
        this.operatingHours = operatingHours;
    }

    @Override
    public double calculateEnergy() {
        return waterFlow * height * 9.81 * 0.85 * operatingHours;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int category = scanner.nextInt();
        scanner.nextLine();
        String plantName = scanner.nextLine().trim();

        double v1 = scanner.nextDouble();
        double v2 = scanner.nextDouble();
        double v3 = scanner.nextDouble();

        PowerPlant plant;
        switch (category) {
            case 1:
                plant = new SolarPlant(plantName, v1, v2, v3);
                break;
            case 2:
                plant = new WindPlant(plantName, v1, v2, v3);
                break;
            case 3:
                plant = new HydroPlant(plantName, v1, v2, v3);
                break;
            default:
                scanner.close();
                return;
        }

        plant.displayReport();
        scanner.close();
    }
}
