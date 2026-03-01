/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author febianaafra
 */
import java.util.Calendar;
import java.util.GregorianCalendar;

class Manager extends Employee { 

    private String secretaryName;

    public Manager(String n, double s, int d, int m, int y) {
        super(n, s, d, m, y);
        secretaryName = "";
    }

    @Override
    public void raiseSalary(double byPercent) {
        // Perbaikan lengkap: deklarasi variabel hilang sebelumnya
        GregorianCalendar todaysDate = new GregorianCalendar();
        int currentYear = todaysDate.get(Calendar.YEAR);
        double bonus = 0.5 * (currentYear - hireYear());
        super.raiseSalary(byPercent + bonus);
    }

    public String getSecretaryName() {
        return secretaryName;
    }

    // Tambahkan ini supaya sesuai Sortable (wajib kalau implements Sortable)
    @Override
    public int compare(Sortable b) {
        Employee other = (Employee) b;
        return Double.compare(this.getSalary(), other.getSalary());
    }
}