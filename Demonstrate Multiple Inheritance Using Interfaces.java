
interface Music {
    void playMusic();
}

interface Internet {
    void connectInternet();
}

class SmartDevice implements Music, Internet {
    public void playMusic() {
        System.out.println("Music is playing");
    }

    public void connectInternet() {
        System.out.println("Internet connected");
    }
}

public class Main {
    public static void main(String[] args) {
        SmartDevice s = new SmartDevice();

        s.playMusic();
        s.connectInternet();
    }
}
