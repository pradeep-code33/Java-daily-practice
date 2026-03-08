class pr4{
    public static void main(String[] args) {
        for(int i=0;i<=4;i++){
System.out.print("\n");
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            int s=(4-i)*2;
            for(int j=0;j<s;j++){
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++){
            System.out.print("*");
        }
        }
        for(int i=4;i>=0;i--){
            System.out.print("\n");
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            int s=(4-i)*2;
for(int j=0;j<s;j++){
    System.out.print(" ");
}
for(int j=0;j<=i;j++){
    System.out.print("*");
}
        }
        
    }
}