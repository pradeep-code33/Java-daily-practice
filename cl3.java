import java.util.Scanner;
public class cl3 {
public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.println("enter the size of the array:  ");
int a=sc.nextInt();
int b[]=new int[a];
for(int i=0;i<a;i++){
b[i]=i;
}
System.out.println("enter the key elements can be search: ");
int key=sc.nextInt();
long s=System.nanoTime();
int re=l(b,a,key);
long e=System.nanoTime();
long r=e-s;
if(re==-1){
    System.out.println("key not found:  ");
    
}else{
    System.out.println("we found the key");
    System.out.println("time"+(double)r/1000000);
}
sc.close();
}
public static int l(int arr[],int n,int key){
for(int i=0;i<n;i++){
    if(arr[i]==key){
        return i;
    }
}
return -1;
}
}
