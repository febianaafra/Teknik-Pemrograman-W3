/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author febianaafra
 */
public class ManagerTest {
    public static void main(String[] args) {
        Sortable[] staff = new Sortable[4];

        staff[0] = new Employee("Antonio Rossi", 2000000, 1, 10, 1989);
        staff[1] = new Manager("Maria Bianchi", 2500000, 1, 12, 1991);
        staff[2] = new Employee("Isabel Vidal", 3000000, 1, 11, 1993);
        staff[3] = new Manager("Doni Pratama", 4800000, 15, 4, 2010);

        System.out.println("Sebelum diurutkan:");
        for (Sortable s : staff) {
            ((Employee) s).print();
        }

        Sortable.shell_sort(staff);

        System.out.println("\nSetelah diurutkan berdasarkan gaji (ascending):");
        for (Sortable s : staff) {
            ((Employee) s).print();
        }
    }
}