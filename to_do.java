// To-Do List Manager
// enter task, show all, delete

import java.util.Scanner;

class tasks {
    Scanner sc = new Scanner(System.in);
    {
        System.out.println("Enter the task : ");
    }
    String task = sc.nextLine();

    void display() {
        System.out.println("Tasks are : " + task);
    }
}

class add extends tasks {
    Scanner sc = new Scanner(System.in);
    String add = "";

    void show() {
        String choice = "yes";

        while (choice.equals("yes")) {
            System.out.println("Add another task : ");
            add = sc.nextLine();

            System.out.println("Tasks are : " + add);

            System.out.println("Want to add another task? (yes/no) : ");
            choice = sc.nextLine();
        }
    }
}

public class to_do {
    public static void main(String[] args) {

        add t1 = new add();
        t1.display();
        t1.show();
        t1.display();j
    }
}