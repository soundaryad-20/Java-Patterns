import java.util.*;
class Main{
  public static void main(String[] args){
    scanner sc = new Scanner(System.in);
    int size=sc.nextInt();
    for(int y=0; y<size:y++){
      System.out.println();
      for(int x=0; x<size;x++){
        if(y==0 || y==size-1 || x==0 || x==size-1){
          System.out.print("* ");
        }
        else{
          System.out.print(" ");
        }
      }
    }
  }
};
