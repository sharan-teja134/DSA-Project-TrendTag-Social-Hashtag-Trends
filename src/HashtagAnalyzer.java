
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class HashtagAnalyzer {

    private ArrayList<String> posts;
    private HashMap<String, Hashtag> hashtagMap;

    public HashtagAnalyzer() {
        posts = new ArrayList<>();
        hashtagMap = new HashMap<>();
    }

    public void addPost(String post) {

        posts.add(post);

        String[] words = post.split("\\s+");

        for (String word : words) {

            if (word.startsWith("#") && word.length() > 1) {

                String tag = word.replaceAll("[^#a-zA-Z0-9_]", "");

                if (tag.length() > 1) {

                    tag = tag.toLowerCase();

                    if (hashtagMap.containsKey(tag)) {
                        hashtagMap.get(tag).increaseFrequency();
                    } else {
                        hashtagMap.put(tag, new Hashtag(tag));
                    }
                }
            }
        }
    }

    public void displayAllHashtags() {

        if (hashtagMap.isEmpty()) {
            System.out.println("No hashtags available!");
            return;
        }

        System.out.println("\nAll Hashtags:");

        for (Hashtag h : hashtagMap.values()) {
            System.out.println(
                h.getName() + " : " + h.getFrequency()
            );
        }
    }

    public void searchHashtag(String tag) {

        tag = tag.toLowerCase();

        if (!tag.startsWith("#")) {
            tag = "#" + tag;
        }

        if (hashtagMap.containsKey(tag)) {

            Hashtag h = hashtagMap.get(tag);

            System.out.println("Hashtag: " + h.getName());
            System.out.println("Frequency: " + h.getFrequency());

        } else {
            System.out.println("Hashtag not found!");
        }
    }

    public void displayTop5() {
        TrendSorter.displayTop5(hashtagMap);
    }

    public void loadSamplePosts() {

        addPost("Learning Java is fun! #java #coding");
        addPost("Practice DSA every day! #dsa #java");
        addPost("Python programming #python #coding");
        addPost("Keep learning and growing! #java #dsa");
        addPost("Explore technology #trending");
    }
}
