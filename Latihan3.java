/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Latihanpolimorfisme;

interface Payable {
    double pay();
}

class Employee implements Payable {
    private double gajitetap;

    public Employee(double gajitetap) {
        this.gajitetap = gajitetap;
    }

    @Override
    public double pay() {
        return gajitetap;
    }
}

class Contractor implements Payable {
    private double gajijam;
    private int jamkerja;

    public Contractor(double gajijam, int jamkerja) {
        this.gajijam = gajijam;
        this.jamkerja = jamkerja;
    }

    @Override
    public double pay() {
        return gajijam * jamkerja;
    }
}

public class Latihan3 {
    public static void main(String[] args) {
        java.util.List<Payable> payroll = new java.util.ArrayList<>();

        Employee emp = new Employee(5000000);            // gaji tetap
        Contractor con = new Contractor(150000, 40);      // contractor

        payroll.add(emp);
        payroll.add(con);

        double totalPay = 0;

        for (Payable p : payroll) {
            double amount = p.pay();
            totalPay += amount;

            if (p instanceof Employee) {
                System.out.println("Bayaran Gaji tetap: Rp " + String.format("%,.0f", amount));
            } else if (p instanceof Contractor) {
                System.out.println("Bayaran Kontraktor per jam: Rp " + String.format("%,.0f", amount));
            }
        }

        System.out.println("------------------------");
        System.out.println("Total Bayaran: Rp " + String.format("%,.0f", totalPay));
    }
}

