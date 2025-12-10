import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class StudentSave {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();

        int choice;

        do {
//            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("\n1. Insert Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. View All Students");
            System.out.println("5. View Students by Course");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                // ✅ INSERT
                case 1:
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Student Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Student Course: ");
                    String course = sc.nextLine();

                    Session session1 = factory.openSession();
                    Transaction tx1 = session1.beginTransaction();

                    Student s = new Student();
                    s.setName(name);
                    s.setEmail(email);
                    s.setCourse(course);

                    session1.save(s);
                    tx1.commit();
                    session1.close();

                    System.out.println("Student Inserted Successfully!");
                    break;

                // ✅ UPDATE
                case 2:
                    System.out.print("Enter Student ID to Update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    Session session2 = factory.openSession();
                    Transaction tx2 = session2.beginTransaction();

                    Student stu = session2.get(Student.class, uid);

                    if (stu != null) {
                        System.out.print("Enter New Name: ");
                        stu.setName(sc.nextLine());

                        System.out.print("Enter New Email: ");
                        stu.setEmail(sc.nextLine());

                        System.out.print("Enter New Course: ");
                        stu.setCourse(sc.nextLine());

                        session2.update(stu);
                        tx2.commit();

                        System.out.println("Student Updated Successfully!");
                    } else {
                        System.out.println("Student Not Found!");
                    }

                    session2.close();
                    break;

                // ✅ DELETE
                case 3:
                    System.out.print("Enter Student ID to Delete: ");
                    int did = sc.nextInt();

                    Session session3 = factory.openSession();
                    Transaction tx3 = session3.beginTransaction();

                    Student st = session3.get(Student.class, did);

                    if (st != null) {
                        session3.delete(st);
                        tx3.commit();
                        System.out.println("Student Deleted Successfully!");
                    } else {
                        System.out.println("Student Not Found!");
                    }

                    session3.close();
                    break;

                // ✅ VIEW ALL
                case 4:
                    Session session4 = factory.openSession();
                    Query<Student> query = session4.createQuery("from Student", Student.class);
                    List<Student> list = query.list();

                    System.out.println("\n----- ALL STUDENTS -----");
                    for (Student stu2 : list) {
                        System.out.println(
                            stu2.getId() + " | " +
                            stu2.getName() + " | " +
                            stu2.getEmail() + " | " +
                            stu2.getCourse()
                        );
                    }

                    session4.close();
                    break;

                // ✅ VIEW BY COURSE
                case 5:
                    sc.nextLine();
                    System.out.print("Enter Course Name: ");
                    String courseName = sc.nextLine();

                    Session session5 = factory.openSession();

                    Query<Student> q2 = session5.createQuery(
                            "from Student where course = :c", Student.class);
                    q2.setParameter("c", courseName);

                    List<Student> courseList = q2.list();

                    System.out.println("\n----- STUDENTS IN COURSE: " + courseName + " -----");
                    for (Student stu3 : courseList) {
                        System.out.println(
                            stu3.getId() + " | " +
                            stu3.getName() + " | " +
                            stu3.getEmail()
                        );
                    }

                    session5.close();
                    break;

                case 6:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        factory.close();
        sc.close();
    }
}