public class Playlist{

  String name;
  Song start;
  
  Playlist(String n){
    name=n;
    System.out.println(n+" created.");
  }
  public void info(){
    System.out.println(name+" has the following songs:");
    if(start==null){
      System.out.println("No songs in "+name);
    }
    else{
      Song temp = start;
      int sCount=1;
      while(temp!=null){
        System.out.println("Song- "+sCount);
        System.out.println("Title: "+temp.title+",  Artist: "+temp.artist+", Length: "+temp.length+" minutes");
        temp = temp.next;
        sCount++;
      }
    }
  }
  
  public void addSong(Song s){
    if(start==null){
      start=s;}
    else{
      Song temp=start;
      while(temp.next != null){
        temp=temp.next;
      }
      temp.next=s;
    }
    System.out.println(s.title+" added to"+name);
  }
  public void addSong(Song s, int p){
    if(p==0){
      s.next=start;
      start=s;
      System.out.println(s.title+" added to "+name);
      return;
    }
    Song temp=start;
    int i=0;
    
    while (temp!= null && i < p-1){
      temp=temp.next;
      i++;
    }
    if(temp==null){
      System.out.println("Cannot add song to Index "+p);
      return;
    }
    s.next=temp.next;
    temp.next=s;
    System.out.println(s.title+" added to "+name);
  }
  
  
  
  
}