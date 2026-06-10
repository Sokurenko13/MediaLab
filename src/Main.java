import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main { public static void main(String[] args) {
    List<Student> students = new ArrayList<>();
    students.add(new Student("S001", "Anna Kowalska", "12c", 120));
    students.add(new Student("S002", "Marek Nowak", "12c", 40));
    students.add(new Student("S003", "Julia Zielinska", "13a", 0));
    List<Equipment> equipment = new ArrayList<>();
    equipment.add(new LaptopSet("E001", "Lenovo ThinkPad Lab", 80, true, 32, true));
    equipment.add(new LaptopSet("E002", "Dell XPS Demo", 100, true, 16, false));
    equipment.add(new CameraKit("E003", "Sony Content Kit", 90, true, 3, true));
    equipment.add(new CameraKit("E004", "Canon Interview Kit", 70, true, 1, true));
    DiscountPolicy discountPolicy = new LoyaltyDiscountPolicy();
    ReservationService service = new ReservationService(students, equipment, discountPolicy);
    Scanner scanner = new Scanner(System.in);
    int choice;
    do {
        System.out.println("\n===== MEDIA LAB =====");
        System.out.println("1. Show students");
        System.out.println("2. Show equipment");
        System.out.println("3. Create reservation");
        System.out.println("4. Return equipment");
        System.out.println("5. Show active reservations");
        System.out.println("6. Show report");
        System.out.println("0. Exit");
        System.out.print("Choose option: ");
        choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1: service.showStudents();
                    break;
            case 2: service.showEquipment();
                    break;
            case 3: System.out.print("Student ID: ");
                    String studentId = scanner.nextLine();
                    System.out.print("Equipment ID: ");
                    String equipmentId = scanner.nextLine();
                    System.out.print("Days: ");
                    int days = scanner.nextInt();
                    scanner.nextLine();
                    service.createReservation(studentId, equipmentId, days);
                    break;
            case 4: System.out.print("Reservation ID: ");
                    String reservationId = scanner.nextLine();
                    service.returnEquipment(reservationId);
                    break;

            case 5: service.showActiveReservations();
                    break;

            case 6: service.printReport();
                    break;

            case 0: System.out.println("Program finished.");
                    break;
                    default:
                    System.out.println("Wrong option.");
            }

        } while (choice != 0);

        scanner.close();
    }
}