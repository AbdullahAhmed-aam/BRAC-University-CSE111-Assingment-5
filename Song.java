public class Song{
  
  public String title;
  public String artist;
  public int length;
  public Song next;
  
  
  Song(String t, String a, int m){
    title=t;
    artist=a;
    length=m;
    next = null;
  }
  public void songInfo(){
    System.out.println("Title: "+title+",  Artist: "+artist+", Length: "+length);
  }
}