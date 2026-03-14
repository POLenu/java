interface Playable {
    void play();
    void pause();
    void stop();
}
 
class MusicPlayer implements Playable {
    private String song;
    public MusicPlayer(String song) { this.song = song; }
    public void play()  { System.out.println("Playing song: " + song); }
    public void pause() { System.out.println("Song paused: " + song); }
    public void stop()  { System.out.println("Song stopped: " + song); }
}
 
class VideoPlayer implements Playable {
    private String video;
    public VideoPlayer(String video) { this.video = video; }
    public void play()  { System.out.println("Playing video: " + video); }
    public void pause() { System.out.println("Video paused: " + video); }
    public void stop()  { System.out.println("Video stopped: " + video); }
}
 
public class s9 {
    public static void main(String[] args) {
        Playable music = new MusicPlayer("Shape of You");
        music.play();
        music.pause();
        music.stop();
 
        Playable video = new VideoPlayer("Avatar.mp4");
        video.play();
        video.pause();
        video.stop();
    }
}
