
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashtagAnalyzer analyzer = new HashtagAnalyzer();

        int choice;

        do {
            System.out.println("\n===== TREND TAG =====");
            System.out.println("1. Add Social Media Post");
            System.out.println("2. Display All Hashtags");
            System.out.println("3. Display Top 5 Trending Hashtags");
            System.out.println("4. Search Hashtag");
            System.out.println("5. Load Sample Posts");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter your post: ");
                    String post = sc.nextLine();
                    analyzer.addPost(post);
                    System.out.println("Post added successfully!");
                    break;

                case 2:
                    analyzer.displayAllHashtags();
                    break;

                case 3:
                    analyzer.displayTop5();
                    break;

                case 4:
                    System.out.print("Enter hashtag to search: ");
                    String tag = sc.nextLine();
                    analyzer.searchHashtag(tag);
                    break;

                case 5:
                    analyzer.loadSamplePosts();
                    System.out.println("Sample posts loaded!");
                    break;

                case 6:
                    System.out.println("Thank you for using TrendTag!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
