/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author febianaafra
 */
public class EmployeeTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];

        staff[0] = new Employee("Antonio Rossi", 2000000, 1, 10, 1989);
        staff[1] = new Employee("Maria Bianchi", 2500000, 1, 12, 1991);
        staff[2] = new Employee("Isabel Vidal", 3000000, 1, 11, 1993);
        staff[3] = new Employee("Budi Santoso", 2800000, 15, 5, 1995);

        //Penggunaan compare 
        System.out.println("\nContoh perbandingan gaji:");
        System.out.println(staff[0].getName() + " vs " + staff[1].getName() + " → " 
                           + staff[0].compare(staff[1]));   // -1 (Antonio lebih kecil)

        System.out.println(staff[2].getName() + " vs " + staff[3].getName() + " → " 
                           + staff[2].compare(staff[3]));   // 1 (Isabel lebih besar)

        // enggunakan shell_sort
        System.out.println("\nSebelum diurutkan:");
        for (Employee e : staff) {
            e.print();
        }

        Sortable[] sortableStaff = staff;   // polimorfisme
        Sortable.shell_sort(sortableStaff);

        System.out.println("\nSetelah diurutkan berdasarkan gaji:");
        for (Sortable s : sortableStaff) {
            ((Employee) s).print();   // cast kembali ke Employee untuk print
        }
    }
}