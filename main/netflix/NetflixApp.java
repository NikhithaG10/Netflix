package main.netflix;
import java.util.Scanner;
import model.netflix.Content;
import service.netflix.*;
public class NetflixApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CatalogService catalog = new CatalogService();
        SearchService search = new SearchService();
        WatchService watch = new WatchService();
        RecommendationService rec = new RecommendationService();
        while(true){
            System.out.println("\n=========== NETFLIX APP ===========");
            System.out.println("1. Add Multiple Content");
            System.out.println("2. Show Available Content");
            System.out.println("3. Search & Watch");
            System.out.println("4. Recently Watched");
            System.out.println("5. Get Recommendations");
            System.out.println("6. Exit");
            System.out.println("===================================");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:

                    System.out.print("How many movies/series do you want to add? ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    for(int i = 1; i <= n; i++){

                        System.out.println("\nEnter details for Content " + i);

                        System.out.print("Enter Type (Movie/Series): ");
                        String type = sc.nextLine();

                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Rating: ");
                        double rating = sc.nextDouble();
                        sc.nextLine();

                        catalog.addContent(type,title,rating);
                    }

                    System.out.println("\n✔ All contents added successfully");
                    break;

                case 2:

                    catalog.showAvailableContent();
                    break;

                case 3:

                    System.out.print("Enter title to watch: ");
                    String searchTitle = sc.nextLine();

                    Content c = search.binarySearch(catalog,searchTitle);

                    if(c!=null){

                        System.out.println("✔ Found: "+c.title+" ★ "+c.rating);
                        watch.watch(c);

                    }else{
                        System.out.println("❌ Content not found");
                    }

                    break;

                case 4:

                    watch.showRecentlyWatched();
                    break;

                case 5:

                    System.out.print("How many recommendations? ");
                    int k = sc.nextInt();

                    rec.load(catalog);
                    rec.recommend(k);
                    break;

                case 6:

                    System.out.println("Thank you for using Netflix App 🎬");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}