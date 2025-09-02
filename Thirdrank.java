import java.util.Scanner;

public class Thirdrank {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("name of student 1: ");
        String n1 = sc.nextLine();
        System.out.print("Enter marks of " + n1 + ": ");
        int m1 = sc.nextInt();
        sc.nextLine();
        System.out.print(" name of student 2: ");
        String n2 = sc.nextLine();
        System.out.print("Enter marks of " + n2 + ": ");
        int m2 = sc.nextInt();
        sc.nextLine();
        System.out.print(" name of student 3: ");
        String n3 = sc.nextLine();
        System.out.print("Enter marks of " + n3 + ": ");
        int m3 = sc.nextInt();
        sc.nextLine();
        System.out.print(" name of student 4: ");
        String n4 = sc.nextLine();
        System.out.print("Enter marks of " + n4 + ": ");
        int m4 = sc.nextInt();
        String firstName = "";
        int firstMarks = -1;
        if (m1 >= m2 && m1 >= m3 && m1 >= m4) {
            firstMarks = m1;
            firstName = n1;
        } else if (m2 >= m1 && m2 >= m3 && m2 >= m4) {
            firstMarks = m2;
            firstName = n2;
        } else if (m3 >= m1 && m3 >= m2 && m3 >= m4) {
            firstMarks = m3;
            firstName = n3;
        } else {
            firstMarks = m4;
            firstName = n4;
        }
        String secondName = "";
        int secondMarks = -1;

        if (m1 != firstMarks && m1 >= secondMarks) {
            secondMarks = m1;
            secondName = n1;
        }
        if (m2 != firstMarks && m2 >= secondMarks) {
            secondMarks = m2;
            secondName = n2;
        }
        if (m3 != firstMarks && m3 >= secondMarks) {
            secondMarks = m3;
            secondName = n3;
        }
        if (m4 != firstMarks && m4 >= secondMarks) {
            secondMarks = m4;
            secondName = n4;
        }
        String thirdName = "";
        int thirdMarks = -1;

        if (m1 != firstMarks && m1 != secondMarks && m1 >= thirdMarks) {
            thirdMarks = m1;
            thirdName = n1;
        }
        if (m2 != firstMarks && m2 != secondMarks && m2 >= thirdMarks) {
            thirdMarks = m2;
            thirdName = n2;
        }
        if (m3 != firstMarks && m3 != secondMarks && m3 >= thirdMarks) {
            thirdMarks = m3;
            thirdName = n3;
        }
        if (m4 != firstMarks && m4 != secondMarks && m4 >= thirdMarks) {
            thirdMarks = m4;
            thirdName = n4;
        }
        System.out.println("\nThird Ranker: " + thirdName + " with " + thirdMarks + " marks");
    }
}
