class pr3{
    public static void main(String[] args){
int n=4;
for(int i=0;i<n;i++){
    System.out.print("\n");
    for(int j=0;j<n-i;j++){
        System.out.print(" ");
    }
    for(int j=0;j<=i;j++){
    System.out.print("*");
    }
}
    }
}