public class VideoConsumingService{

    private Database database;
     public int seektime(String userId,String videoId){
         WatchedVideo watchedVideo = database.getWatchedVideo(userId, videoId);
            return watchedVideo.getSeekTime();
         }
}

class VideoService{
    private FileSystem fileSystem;
    public Frame getFrame(String videoId, int timestamp){
      Video video = fileSystem.getVideo(videoId);
      return video.getFrame(timestamp);
    }
}

class FileSystem {
       public Video getVideo(String videoId){
        return null;
       }
}

class Database{
    public WatchedVideo getWatchedVideo(String userId,String videoId){
        return null;
    }
}

class Video{
    String id;
    Frame[] frames;
    String jsonMetadata;
    public Frame getFrame(int timestamp){
    for(int i=0;i<frames.length;i++){
        if(frames[i].starttimestamp <= timestamp && frames[i].endtimestamp + Frame.frame_time> timestamp)
        {
            return frames[i];
        }
    }
    throw new IndexOutOfBoundsException();
    }
}

class Frame{
    public static int frame_time = 10;
    byte[] bytes;
    int starttimestamp;
    int endtimestamp;
}

class User{
    String id;
    String name;
    String email;

    public String getId(){
        return id;
    }
}

class WatchedVideo{
    String id;
    String video_Id;
    String userId;
    int seektime;

    public int getSeekTime(){
        return seektime;
    }
}


