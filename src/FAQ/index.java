package FAQ;

import java.util.Scanner;

class index {

    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("\n=== FAQ ADMIN MENU ===");
            System.out.println("1. Create FAQ");
            System.out.println("2. List FAQS");
            System.out.println("3. Update FAQ");
            System.out.println("4. Delete FAQ");
            System.out.println("5. Toggle Status");
            System.out.println("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    base.createfaq();
                    break;
                case 2:
                    base.listFaqs();
                    break;
                case 3:
                    base.updatefaq();;
                    break;
                case 4:
                    base.deletefaq();
                    break;
                case 5:
                    base.toggleStatus();
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}