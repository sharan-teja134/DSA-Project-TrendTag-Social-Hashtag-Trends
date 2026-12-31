
public class Hashtag {

    private String name;
    private int frequency;

    public Hashtag(String name) {
        this.name = name;
        this.frequency = 1;
    }

    public String getName() {
        return name;
    }

    public int getFrequency() {
        return frequency;
    }

    public void increaseFrequency() {
        frequency++;
    }
}
