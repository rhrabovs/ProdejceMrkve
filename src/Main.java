import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Seller seller1 = new Seller();
        Seller seller2 = new Seller();
        Seller seller3 = new Seller();

        seller1.setName("Zelenina Juvita");
        seller1.setBirthdate(LocalDate.of(1970,1,1));
        seller1.setNumberOfContract(700);
        seller1.setTotalQuantityOfCarots(1503.46);
        seller1.setSenior(true);

        seller2.setName("ZANE");
        seller2.setBirthdate(LocalDate.of(1993,5,20));
        seller2.setNumberOfContract(200);
        seller2.setTotalQuantityOfCarots(534.77);
        seller2.setSenior(true);

        seller3.setName("Janko Hrasko");
        seller3.setBirthdate(LocalDate.of(2025,6,17));
        seller3.setNumberOfContract(10);
        seller3.setTotalQuantityOfCarots(0.61);
        seller3.setSenior(false);


        System.out.println("\nS e z n a m   p r o d e j c u   m r k v e");
        System.out.println("=========================================\n\n");

        if (seller1.senior == true) {
            System.out.println(seller1.getName() + " - seniorni prodejce");
        } else {
            System.out.println(seller1.getName() + " - juniorni prodejce");
        }
        System.out.println("Datum vzniku spolecnosti: "+ seller1.getBirthdate());
        System.out.println("Celkovy objem prodeje...: " + seller1.getTotalQuantityOfCarots()+"t");
        System.out.println("Celkovy pocet smluv.....: "+ seller1.getNumberOfContract()+"\n\n");

        if (seller2.senior == true) {
            System.out.println(seller2.getName() + " - seniorni prodejce");
        } else {
            System.out.println(seller2.getName() + " - juniorni prodejce");
        }
        System.out.println("Datum vzniku spolecnosti: "+ seller2.getBirthdate());
        System.out.println("Celkovy objem prodeje...: " + seller2.getTotalQuantityOfCarots()+"t");
        System.out.println("Celkovy pocet smluv.....: "+ seller2.getNumberOfContract()+"\n\n");

        if (seller3.senior == true) {
            System.out.println(seller3.getName() + " - seniorni prodejce");
        } else {
            System.out.println(seller3.getName() + " - juniorni prodejce");
        }
        System.out.println("Datum vzniku spolecnosti: "+ seller3.getBirthdate());
        System.out.println("Celkovy objem prodeje...: " + seller3.getTotalQuantityOfCarots()+"t");
        System.out.println("Celkovy pocet smluv.....: "+ seller3.getNumberOfContract()+"\n\n");

    }
}