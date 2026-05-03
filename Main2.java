package PraktikumPemlan.Modul3Bab8;

public class Main2 {
     public static void main(String[] args) {

        // invoice
        Invoice inv1 = new Invoice("Beras", 2, 50000);
        Invoice inv2 = new Invoice("Minyak", 1, 20000);
        Invoice inv3 = new Invoice("Gula", 3, 15000);

        Invoice[] invoices = {inv1, inv2, inv3};

        // employee
        Employee emp = new Employee(101, "Javi", 3000000, invoices);

        // POLYMORPHISM
        Payable[] payables = new Payable[4];
        payables[0] = inv1;
        payables[1] = inv2;
        payables[2] = inv3;
        payables[3] = emp;

        System.out.println("=== SEMUA PAYABLE OBJECT ===");
        for (Payable p : payables) {
            System.out.println("Jumlah Bayar: " + p.getPayableAmount());
        }

        System.out.println("\n========================\n");

        emp.display();
    }
}
