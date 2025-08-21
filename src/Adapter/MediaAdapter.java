package Adapter;

public class MediaAdapter implements MediaPlayer{
    private AdvanceMediaPlayer advanceMediaPlayer;

    public MediaAdapter(){
        this.advanceMediaPlayer = new AdvanceMediaPlayer();
    }

    @Override
    public void play(String fileType, String fileName) {
        if(fileType.equalsIgnoreCase("mp3")) {
            System.out.println("Playing mp3 file " + fileName);
        } else if(fileType.equalsIgnoreCase("vlc")) {
            advanceMediaPlayer.playVlc(fileName);
        } else if(fileType.equalsIgnoreCase("mp4")) {
            advanceMediaPlayer.playMp4(fileName);
        } else {
            System.out.println("Invalid file type");
        }
    }
}
