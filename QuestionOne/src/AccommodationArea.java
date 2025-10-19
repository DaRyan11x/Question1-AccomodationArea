// SpekeApartmentsManager.java


// --- Abstract Base Class for Accommodation Areas ---
public class AccommodationArea {
    protected String areaName;
    protected int occupants;
    protected boolean[] lights = new boolean[3];

    public AccommodationArea(String name) {
        this.areaName = name;
        this.occupants = 0;
    }

    public String getAreaName() {
        return areaName;
    }

    // Command W: Add occupants
    public void addOccupants(int n) {
        if (n > 0) {
            this.occupants += n;
            System.out.println(" " + n + " occupants added to " + areaName + ". Total: " + occupants);
        }
    }

    // Command X: Remove occupants (count must not go below zero)
    public void removeOccupants(int n) {
        if (n > 0) {
            int removed = Math.min(n, this.occupants);
            this.occupants -= removed;
            System.out.println(" " + removed + " occupants removed from " + areaName + ". Total: " + occupants);
            if (removed < n) {
                System.out.println("⚠ Warning: Only " + removed + " occupants were in the area.");
            }
        }
    }

    // Command Y: Switch ON light
    public void switchLightOn(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            int index = lightNumber - 1;
            if (!lights[index]) {
                lights[index] = true;
                System.out.println(" Light " + lightNumber + " switched *ON* in " + areaName + ".");
            } else {
                System.out.println("ℹ Light " + lightNumber + " is already ON.");
            }
        }
    }

    // Command Z: Switch OFF light
    public void switchLightOff(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            int index = lightNumber - 1;
            if (lights[index]) {
                lights[index] = false;
                System.out.println("Light " + lightNumber + " switched *OFF* in " + areaName + ".");
            } else {
                System.out.println("Light " + lightNumber + " is already OFF.");
            }
        }
    }

    // Command R: Report status
    public void reportStatus() {
        System.out.println("\n---  " + areaName + " Status ---");
        System.out.println("Occupants: *" + occupants + "*");
        System.out.print("Lights: ");
        for (int i = 0; i < 3; i++) {
            System.out.print("L" + (i + 1) + ": " + (lights[i] ? " ON" : "OFF"));
            if (i < 2) {
                System.out.print(" | ");
            }
        }
        System.out.println("\n------------------------------------");
    }
}

// --- Concrete Area Class 1 ---
class GymArea extends AccommodationArea {
    public GymArea() {
        super("Gym Area");
    }
}

// --- Concrete Area Class 2 ---
class SwimmingArea extends AccommodationArea {
    public SwimmingArea() {
        super("Swimming Pool Area");
    }
}