
import java.util.ArrayList;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.Comparator;

public class TrendSorter {

    public static void displayTop5(HashMap<String, Hashtag> map) {

        if (map.isEmpty()) {
            System.out.println("No hashtags available!");
            return;
        }

        PriorityQueue<Hashtag> pq = new PriorityQueue<>(
            Comparator.comparingInt(Hashtag::getFrequency)
                      .reversed()
                      .thenComparing(Hashtag::getName)
        );

        pq.addAll(map.values());

        System.out.println("\nTop 5 Trending Hashtags:");

        int count = 0;

        while (!pq.isEmpty() && count < 5) {

            Hashtag h = pq.poll();

            System.out.println(
                (count + 1) + ". " +
                h.getName() + " - " +
                h.getFrequency() + " times"
            );

            count++;
        }
    }
}
