//Target Interface
//Client excepts

package adapter;
//target interface
interface MediaPlayer{
    void play(String filename);
}

//Adaptee - inomcpatible class
class MP4Player{
    public void playMP4(String fileName){
        System.out.println("Playing mp4 :"+fileName);
    }
}

//Adapter--makes mp4player compatible with mediaplayer
class MediaAdapter implements MediaPlayer{
    private MP4Player mp4Player;
    //create object with constrcutor
    public MediaAdapter(){
        mp4Player=new MP4Player(); 
    }
    public void play(String fileName){
        mp4Player.playMP4(fileName);
    }
}

//Cleint
public class AdapterExample{
    public static void main(String[] args) {
        MediaPlayer player=new MediaAdapter();
        player.play("video.mp4");
    }
}