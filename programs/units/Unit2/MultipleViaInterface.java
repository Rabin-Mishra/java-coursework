interface Camera { void takePhoto(); }
interface MusicPlayer { void playMusic(); }

class Phone {
    void call(String no) { System.out.println("Calling " + no); }
}

// extends ONE class + implements MANY interfaces = multiple inheritance of type
class SmartPhone extends Phone implements Camera, MusicPlayer {
    public void takePhoto() { System.out.println("Photo clicked"); }
    public void playMusic() { System.out.println("Playing music"); }
}

public class MultipleViaInterface {
    public static void main(String[] args) {
        SmartPhone sp = new SmartPhone();
        sp.call("9800000000");
        sp.takePhoto();
        sp.playMusic();
        Camera c = sp; MusicPlayer m = sp; Phone p = sp;   // one object, three types
        System.out.println(c instanceof MusicPlayer && m instanceof Phone && p instanceof Camera);
    }
}
