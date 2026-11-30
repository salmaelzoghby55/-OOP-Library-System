package library;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Library library = new Library();

        int choice = 0;

        do {
            System.out.println("===== Library Lending System =====");
            System.out.println("1. Add Item");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("5. List Catalog");
            System.out.println("6. Report");
            System.out.println("7. Exit");
            System.out.println("8. Search by Title");
            System.out.println("9. Show Available Items");
            System.out.print("Enter choice: ");

            try {
                choice = input.nextInt();
                input.nextLine();

                switch (choice) {

                    case 1:
                        System.out.println("1. Book");
                        System.out.println("2. Magazine");
                        System.out.println("3. DVD");
                        System.out.print("Choose item type: ");

                        int type = input.nextInt();
                        input.nextLine();

                        if (type < 1 || type > 3) {
                            System.out.println("Invalid item type");
                            break;
                        }

                        System.out.print("Enter title: ");
                        String title = input.nextLine();

                        if (type == 1) {
                            System.out.print("Enter author: ");
                            String author = input.nextLine();

                            System.out.print("Enter pages: ");
                            int pages = input.nextInt();

                            library.addItem(new Book(title, author, pages));

                        } else if (type == 2) {
                            System.out.print("Enter issue number: ");
                            int issue = input.nextInt();

                            library.addItem(new Magazine(title, issue));

                        } else {
                            System.out.print("Enter runtime minutes: ");
                            int runtime = input.nextInt();

                            library.addItem(new DVD(title, runtime));
                        }

                        System.out.println("Item added successfully");
                        break;

                    case 2:
                        System.out.print("Enter member ID: ");
                        String memberId = input.nextLine();

                        System.out.print("Enter member name: ");
                        String name = input.nextLine();

                        System.out.print("Enter borrowing limit: ");
                        int limit = input.nextInt();

                        library.addMember(new Member(memberId, name, limit));

                        System.out.println("Member added successfully");
                        break;

                    case 3:
                        System.out.print("Enter member ID: ");
                        String borrowMember = input.nextLine();

                        System.out.print("Enter item ID: ");
                        String borrowItem = input.nextLine();

                        library.borrowItem(borrowMember, borrowItem);
                        break;

                    case 4:
                        System.out.print("Enter member ID: ");
                        String returnMember = input.nextLine();

                        System.out.print("Enter item ID: ");
                        String returnItem = input.nextLine();

                        library.returnItem(returnMember, returnItem);
                        break;

                    case 5:
                        library.listCatalog();
                        break;

                    case 6:
                        library.printReport();
                        break;

                    case 7:
                        System.out.println("Goodbye!");
                        break;
                    case 8:
                        System.out.print("Enter title: ");
                        String searchTitle = input.nextLine();
                        library.searchByTitle(searchTitle);
                        break;
                    case 9:
                        library.showAvailableItems();
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Enter a number.");
                input.nextLine();

            } catch (LibraryException | IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

            System.out.println();

        } while (choice != 7);

        input.close();
    }
}