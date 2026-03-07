import java.util.Scanner;
public class cl2 {
public static void main(String[] args) {
   Scanner sc=new Scanner(System.in);
   System.out.println("enter the size of the array: ");
   int a=sc.nextInt();
   int b[]=new int[a]; 
   for(int i=0;i<a;i++){
b[i]=i;
   } 
   boolean found=false;
   System.out.println("enter the target:  ");
   int t=sc.nextInt();
   for(int i=0;i<a;i++){
    for(int j=i+1;j<a;j++){
       if(b[i]+b[j]==t){
        System.out.println("we found the target");

       System.exit(0);
       }
    }
    
   }
}
}
