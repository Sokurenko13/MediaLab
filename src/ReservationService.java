import java.util.ArrayList;
import java.util.List;
public class ReservationService {
    private List<Student> students;
    private List<Equipment> equipmentList;
    private List<Reservation> reservations;
    private DiscountPolicy discountPolicy;
    public ReservationService(List<Student> students, List<Equipment> equipmentList, DiscountPolicy discountPolicy) {
        this.students = students;
        this.equipmentList = equipmentList;
        this.discountPolicy = discountPolicy;
        this.reservations = new ArrayList<>();
    }
    public void showStudents() {
        for (Student student : students) {
            System.out.println(
                    student.getId() + " | " + student.getFullName() + " | " + student.getGroupName() + " | points: " + student.getLoyaltyPoints());
        }
    }
    public void showEquipment() {
        for (Equipment equipment : equipmentList) {
            System.out.println(equipment.getDisplayText());
        }
    }
    public void createReservation(String studentId, String equipmentId, int days) {
        Student student = null;
        for (Student s : students) {
            if (s.getId().equals(studentId)) {
                student = s;
                break;
            }
        }
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        Equipment equipment = null;
        for (Equipment e : equipmentList) {
            if (e.getId().equals(equipmentId)) {
                equipment = e;
                break;
            }
        }
        if (equipment == null) {
            System.out.println("Equipment not found.");
            return;
        }
        if (!equipment.isAvailable()) {
            System.out.println("Equipment is not available.");
            return;
        }
        if (days < 1 || days > 14) {
            System.out.println("Days must be between 1 and 14.");
            return;
        }
        String reservationId = "R" + String.format("%03d", reservations.size() + 1);
        Reservation reservation = new Reservation(reservationId, student, equipment, days, ReservationStatus.ACTIVE);
        reservations.add(reservation);
        equipment.setAvailable(false);
        double cost = reservation.calculateTotalCost(discountPolicy);
        System.out.println("Reservation created.");
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Cost: " + cost + " PLN");
    }
    public void returnEquipment(String reservationId) {
        for (Reservation reservation : reservations) {
            if (reservation.getId().equals(reservationId) && reservation.getStatus() == ReservationStatus.ACTIVE) {
                reservation.setStatus(ReservationStatus.RETURNED);
                reservation.getEquipment().setAvailable(true);
                int points = (int) (reservation.calculateTotalCost(discountPolicy) / 10);
                reservation.getStudent().addLoyaltyPoints(points);
                System.out.println("Equipment returned. Added " + points + " loyalty points.");
                return;
            }
        }
        System.out.println("Reservation not found.");
    }
    public void showActiveReservations() {
        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.ACTIVE) {
                System.out.println(reservation.getDisplayText());
            }
        }
    }
    public void printReport() {
        double revenue = 0;
        System.out.println("Returned reservations:");
        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.RETURNED) {
                System.out.println(reservation.getDisplayText());
                revenue += reservation.calculateTotalCost(discountPolicy);
            }
        }
        System.out.println("Total revenue: " + revenue + " PLN");
        Student bestStudent = null;
        for (Student student : students) {
            if (bestStudent == null || student.getLoyaltyPoints() > bestStudent.getLoyaltyPoints()) {
                bestStudent = student;
            }
        }
        if (bestStudent != null) {
            System.out.println("Top student: " + bestStudent.getFullName() + " (" + bestStudent.getLoyaltyPoints() + " points)");
        }
    }
}