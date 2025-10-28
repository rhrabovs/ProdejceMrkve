//import java.math.BigDecimal;
import java.time.LocalDate;

public class Seller {
    String name;                      //nazev (jmeno) prodejce
    LocalDate birthdate;              // datum narozeni prodejce
    int numberOfContract;             // pocet sjednanych smluv
    double totalQuantityOfCarots;     //celkove mnozstvi prodane mrkve
    boolean senior;                   //seniorni prodejce (ano/ne)

    //get/set vstupy

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

    public int getNumberOfContract() {
        return numberOfContract;
    }

    public void setNumberOfContract(int numberOfContract) {
        this.numberOfContract = numberOfContract;
    }

    public double getTotalQuantityOfCarots() {
        return totalQuantityOfCarots;
    }

    public void setTotalQuantityOfCarots(double totalQuantityOfCarots) {
        this.totalQuantityOfCarots = totalQuantityOfCarots;
    }

    public boolean isSenior() {
        return senior;
    }

    public void setSenior(boolean senior) {
        this.senior = senior;
    }
}
