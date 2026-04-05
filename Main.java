import java.util.*;

class TV {
    void on() {
        System.out.println("TV ON");
    }

    void off() {
        System.out.println("TV OFF");
    }

    void setChannel(int channel) {
        System.out.println("TV channel: " + channel);
    }

    void setInput(String input) {
        System.out.println("TV input: " + input);
    }
}

class AudioSystem {
    void on() {
        System.out.println("Audio ON");
    }

    void off() {
        System.out.println("Audio OFF");
    }

    void setVolume(int volume) {
        System.out.println("Volume: " + volume);
    }
}

class DVDPlayer {
    void play() {
        System.out.println("DVD PLAY");
    }

    void pause() {
        System.out.println("DVD PAUSE");
    }

    void stop() {
        System.out.println("DVD STOP");
    }
}

class GameConsole {
    void on() {
        System.out.println("Console ON");
    }

    void startGame(String game) {
        System.out.println("Starting game: " + game);
    }
}

class HomeTheaterFacade {
    private TV tv;
    private AudioSystem audio;
    private DVDPlayer dvd;
    private GameConsole console;

    HomeTheaterFacade(TV tv, AudioSystem audio, DVDPlayer dvd, GameConsole console) {
        this.tv = tv;
        this.audio = audio;
        this.dvd = dvd;
        this.console = console;
    }

    void watchMovie() {
        tv.on();
        tv.setChannel(1);
        audio.on();
        audio.setVolume(50);
        dvd.play();
    }

    void listenMusic() {
        tv.on();
        tv.setInput("AUX");
        audio.on();
        audio.setVolume(40);
    }

    void playGame(String game) {
        tv.on();
        audio.on();
        console.on();
        console.startGame(game);
    }

    void setVolume(int volume) {
        audio.setVolume(volume);
    }

    void turnOffSystem() {
        dvd.stop();
        audio.off();
        tv.off();
    }
}

abstract class FileSystemComponent {
    protected String name;

    FileSystemComponent(String name) {
        this.name = name;
    }

    abstract void display(String indent);

    abstract int getSize();
}

class FileItem extends FileSystemComponent {
    private int size;

    FileItem(String name, int size) {
        super(name);
        this.size = size;
    }

    void display(String indent) {
        System.out.println(indent + "File: " + name + " (" + size + " MB)");
    }

    int getSize() {
        return size;
    }
}

class Directory extends FileSystemComponent {
    private List<FileSystemComponent> children = new ArrayList<>();

    Directory(String name) {
        super(name);
    }

    void add(FileSystemComponent component) {
        if (!children.contains(component)) {
            children.add(component);
        }
    }

    void remove(FileSystemComponent component) {
        if (children.contains(component)) {
            children.remove(component);
        }
    }

    void display(String indent) {
        System.out.println(indent + "Directory: " + name);
        for (FileSystemComponent child : children) {
            child.display(indent + "   ");
        }
    }

    int getSize() {
        int total = 0;
        for (FileSystemComponent child : children) {
            total += child.getSize();
        }
        return total;
    }
}

public class Main {
    public static void main(String[] args) {
        TV tv = new TV();
        AudioSystem audio = new AudioSystem();
        DVDPlayer dvd = new DVDPlayer();
        GameConsole console = new GameConsole();

        HomeTheaterFacade home = new HomeTheaterFacade(tv, audio, dvd, console);

        home.watchMovie();
        home.playGame("FIFA 2026");
        home.listenMusic();
        home.setVolume(70);
        home.turnOffSystem();

        System.out.println();

        Directory root = new Directory("Root");
        Directory docs = new Directory("Documents");
        Directory pics = new Directory("Pictures");

        FileItem file1 = new FileItem("report.docx", 10);
        FileItem file2 = new FileItem("photo.png", 25);
        FileItem file3 = new FileItem("notes.txt", 5);

        docs.add(file1);
        docs.add(file3);
        pics.add(file2);

        root.add(docs);
        root.add(pics);

        root.display("");
        System.out.println("Total size: " + root.getSize() + " MB");
    }
}