import java.time.LocalDate;

public class Component {
    
    // Attribute declarations

    private int partNumber;

    private String material;

    private String[] partState; // partState is an array of string values, as each component's usability will be listed as a seperate string

    private LocalDate manufactureDate;


    // Getters and setters

    public void setPartNumber(int newPartNumber) {

        this.partNumber = newPartNumber;

    };

    public int getPartNumber() {

        return this.partNumber;

    };

    public void setMaterial(String newMaterial) {

        this.material = newMaterial;

    };

    public String getMaterial() {

        return this.material;

    };

    public void setManufactureDate() {

        this.manufactureDate = LocalDate.now();

    };

    public LocalDate getManufactureDate() {

        return this.manufactureDate;

    };



public static void main(String args[]) {}

}
