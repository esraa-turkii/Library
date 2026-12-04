package Library;

import Library.LibraryException;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Library library = new Library();

        boolean running = true;

        while (running) {

            System.out.println("\n===== Library Lending System =====");
            System.out.println("1. Add Item");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("5. List Catalog");
            System.out.println("6. Report");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number.");
                continue;
            }

            try {

                switch (choice) {

                    case 1:

                        System.out.println("Choose item type:");
                        System.out.println("1. Book");
                        System.out.println("2. Magazine");
                        System.out.println("3. DVD");

                        System.out.print("Enter type: ");
                        int type = Integer.parseInt(scanner.nextLine().trim());

                        System.out.print("Enter title: ");
                        String title = scanner.nextLine();

                        LibraryItem item;

                        if (type == 1) {

                            System.out.print("Enter author: ");
                            String author = scanner.nextLine();

                            System.out.print("Enter pages: ");
                            int pages = Integer.parseInt(scanner.nextLine().trim());

                            item = new Book(title, author, pages);

                        } else if (type == 2) {

                            System.out.print("Enter issue number: ");
                            int issue = Integer.parseInt(scanner.nextLine().trim());

                            item = new Magazine(title, issue);

                        } else if (type == 3) {

                            System.out.print("Enter runtime minutes: ");
                            int runtime = Integer.parseInt(scanner.nextLine().trim());

                            item = new DVD(title, runtime);

                        } else {

                            System.out.println("Invalid item type.");
                            break;
                        }

                        library.addItem(item);

                        System.out.println(
                                "Item added successfully! ID: " + item.getId()
                        );

                        break;

                    case 2:

                        System.out.print("Enter member ID: ");
                        String memberId = scanner.nextLine();

                        System.out.print("Enter member name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter maximum allowed items: ");
                        int maxAllowed = Integer.parseInt(scanner.nextLine().trim());

                        Member member = new Member(
                                memberId, name, maxAllowed
                        );

                        library.addMember(member);

                        System.out.println("Member added successfully!");

                        break;

                    case 3:

                        System.out.print("Member id: ");
                        String borrowMemberId = scanner.nextLine();

                        System.out.print("Item id: ");
                        String borrowItemId = scanner.nextLine();

                        library.borrowItem(
                                borrowMemberId, borrowItemId
                        );

                        break;

                    case 4:

                        System.out.print("Member id: ");
                        String returnMemberId = scanner.nextLine();

                        System.out.print("Item id: ");
                        String returnItemId = scanner.nextLine();

                        library.returnItem(
                                returnMemberId, returnItemId
                        );

                        break;

                    case 5:

                        library.listCatalog();

                        break;

                    case 6:

                        library.printReport();

                        break;

                    case 7:

                        running = false;
                        System.out.println("Goodbye!");

                        break;

                    default:

                        System.out.println("Invalid choice. Try again.");
                }

            } catch (LibraryException e) {

                System.out.println("Could not complete operation: " + e.getMessage());

            } catch (NumberFormatException e) {

                System.out.println("Invalid input! Please enter a valid number.");

            } catch (IllegalArgumentException e) {

                System.out.println("Invalid data: " + e.getMessage());
            }
        }

        scanner.close();
    }
}