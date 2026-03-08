import java.util.*;
class pr1{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a,b,c;
        while(true){
        System.out.println("1.add/n2.sub/n3.mul/n4.div::");
        System.out.println("enter the choice:  ");
        c=sc.nextInt();
        if(c>4||c<1){
            System.exit(0);
        }else{
        System.out.println("enter the value of the a and b: ");
       a=sc.nextInt();
       b=sc.nextInt();
        switch (c) {
            case 1:System.out.println("addition value of the a and b is "+(a+b));
                break;
            case 2:System.out.println("addition value of the a and b is "+(a-b));
                break;
            case 3:System.out.println("addition value of the a and b is "+(a*b));
                break;
             case 4:System.out.println("addition value of the a and b is "+(a/b));
                break;   
            default:System.exit(0);
                break;
        }}}
    }
}