
package home;

import java.util.Scanner;


public class Home {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        while (true) {

            System.out.println("1.Insert");
            System.out.println("2.View All");
            System.out.println("3.Update");
            System.out.println("4.Delete");
            System.out.println("5.Search By Email");
            System.out.println("6.Exit");

            System.out.print("Enter Choice : ");
            int ch = sc.nextInt();

            try {

                switch (ch) {

                    case 1:

                        Student s1 = new Student();

                        System.out.print("Name : ");
                        s1.setName(sc.next());

                        System.out.print("Email : ");
                        s1.setEmail(sc.next());

                        System.out.print("Course : ");
                        s1.setCourse(sc.next());

                        System.out.print("Fee : ");
                        s1.setFee(sc.nextDouble());

                        dao.insertStudent(s1);

                        break;

                    case 2:

                        dao.viewAllStudents();

                        break;

                    case 3:

                        Student s2 = new Student();

                        System.out.print("ID : ");
                        s2.setId(sc.nextInt());

                        System.out.print("Name : ");
                        s2.setName(sc.next());

                        System.out.print("Email : ");
                        s2.setEmail(sc.next());

                        System.out.print("Course : ");
                        s2.setCourse(sc.next());

                        System.out.print("Fee : ");
                        s2.setFee(sc.nextDouble());

                        dao.updateStudent(s2);

                        break;

                    case 4:

                        System.out.print("Enter ID : ");
                        int id = sc.nextInt();

                        dao.deleteStudent(id);

                        break;

                    case 5:

                        System.out.print("Enter Email : ");
                        String email = sc.next();

                        dao.searchByEmail(email);

                        break;

                    case 6:

                        System.exit(0);

                    default:

                        System.out.println("Invalid Choice");
                }

            } catch (Exception e) {

                System.out.println(e.getMessage());
            }
        }
    }
}

