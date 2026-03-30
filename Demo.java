class Media {
    private int testAttribute;
    protected String title;
    protected double fileSize;
    protected double duration;

    public Media(String title, double fileSize, double duration) {
        this.title = title;
        this.fileSize = fileSize;
        this.duration = duration;
    }

    public void pause() {
        System.out.println("Media paused.");
    }

    public void stop() {
        System.out.println("Media stopped.");
    }

    public void play() {
        System.out.println("Media playing.");
    }

    public void test() {
        System.out.println("Test method in Media.");
    }

    public void setTestAttribute(int testAttribute) {
        this.testAttribute = testAttribute;
    }

    public int getTestAttribute() {
        return testAttribute;
    }

    public void display() {
        System.out.println("Title: " + title);
        System.out.println("File size: " + fileSize);
        System.out.println("Duration: " + duration);
    }

    @Override
    public String toString() {
        return "Media [title=" + title + ", fileSize=" + fileSize + ", duration=" + duration + "]";
    }
}

class Audio extends Media {
    protected int bitrate;
    protected String artist;

    public Audio(String title, double fileSize, double duration, int bitrate, String artist) {
        super(title, fileSize, duration);
        this.bitrate = bitrate;
        this.artist = artist;
    }

    public void test(int x) {
        System.out.println("Audio test method with value: " + x);
    }

    @Override
    public String toString() {
        return "Audio [artist=" + artist + ", bitrate" + bitrate + "]";
    }
}

class Video extends Media {
    protected int frameRate;
    protected int resolution;

    public Video(String title, double fileSize, double duration, int frameRate, int resolution) {
        super(title, fileSize, duration);
        this.frameRate = frameRate;
        this.resolution = resolution;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Frame Rate: " + frameRate);
        System.out.println("Resolution: " + resolution);
    }
}

class Podcast extends Audio {
    private String hostname;
    private int episodeNumber;

    public Podcast(String title, double fileSize, double duration,
            int bitrate, String artist,
            String hostname, int episodeNumber) {

        super(title, fileSize, duration, bitrate, artist);
        this.hostname = hostname;
        this.episodeNumber = episodeNumber;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Host Name: " + hostname);
        System.out.println("Episode Number: " + episodeNumber);
    }

    @Override
    public String toString() {
        return "Podcast [hostname=" + hostname + ", episodeNumber=" + episodeNumber + "]";
    }
}

class LiveStream extends Video {
    private boolean isLive;
    private String streamerName;

    public LiveStream(String title, double fileSize, double duration,
            int frameRate, int resolution,
            boolean isLive, String streamerName) {

        super(title, fileSize, duration, frameRate, resolution);
        this.isLive = isLive;
        this.streamerName = streamerName;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Is Live: " + isLive);
        System.out.println("Streamer Name: " + streamerName);
    }
}

public class Demo {
    public static void main(String[] args) {

        Podcast p = new Podcast(
                "Tech Talk", 50.5, 30.0,
                320, "John",
                "Alice", 5);

        LiveStream l = new LiveStream(
                "Gaming Stream", 1024, 120,
                60, 1080,
                true, "GamerX");

        System.out.println("----- Podcast -----");
        p.display();

        System.out.println("\n----- LiveStream -----");
        l.display();
    }
}
