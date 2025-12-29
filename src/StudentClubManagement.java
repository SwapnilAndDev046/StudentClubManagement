import java.util.*;

public class StudentClubManagement {
    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            Map<Student, String> ClubManagement = new HashMap<>();
            //Sample Data
            Student sc1 = new Student(1, "Swapnil", "First");
            Student sc2 = new Student(2, "Sneha", "First");
            Student sc3 = new Student(3, "Siddhesh", "First");
            Student sc4 = new Student(4, "Sid", "First");
            Student sc5 = new Student(5, "Sunil", "First");
            ClubManagement.put(sc1, "Astronomy Club");
            ClubManagement.put(sc2, "Body Improvement Club");
            ClubManagement.put(sc3, "Astrology Club");
            ClubManagement.put(sc4, "Sports Club");
            ClubManagement.put(sc5, "UFO Club");
            int n;
            do {
                System.out.print("1.Add Student and their Club\n2.Update Club of Student\n3.Delete Student from Club\n4.View All Student and their Clubs\nEnter what you want: ");
                n = in.nextInt();
                switch (n) {
                    case 1:
                        System.out.print("Enter Student Name: ");
                        String name = in.next();
                        System.out.print("Enter his id: ");
                        int id = in.nextInt();
                        System.out.print("Enter his Classroom: ");
                        String classroom = in.next();
                        System.out.print("Enter Club Name: ");
                        String club = in.next();
                        Student nnnnn = new Student(id, name, classroom);
                        ClubManagement.put(nnnnn, club);
                        break;
                    case 2:
                        System.out.print("Enter Student Id to Update the Details:");
                        int Id = in.nextInt();
                        for (Map.Entry<Student, String> i : ClubManagement.entrySet()) {
                            if (i.getKey().getId()==(Id)) {
                                System.out.print("Enter Updated Club: ");
                                String ClubUpdate = in.next();
                                i.setValue(ClubUpdate);
                                break;
                            }
                        }
                        break;
                    case 3:
                        System.out.print("Enter the id of Student you want to delete: ");
                        int DeleteId = in.nextInt();
                        for (Map.Entry<Student, String> j : ClubManagement.entrySet()) {
                            if (j.getKey().getId() == DeleteId) {
                                ClubManagement.remove(j.getKey(), j.getValue());
                                System.out.println("Successfully  Removed");
                                break;
                            }
                        }
                        break;
                    case 4:

                        System.out.println("Here is the List of Club Students:");
                        for (Map.Entry<Student, String> k : ClubManagement.entrySet()) {
                            System.out.print("[" + k.getKey().getId() + "  " + k.getKey().getClassroom() + "  " + k.getKey().getName() + "---> " + k.getValue() + "]\n");
                        }

                        break;
                }
            } while (n <= 4);
        }
    }
}
