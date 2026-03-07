class cl5{
    public static void main(String[] args) {
       
        int a[] = {1, 1, 2, 2, 1,3};
        int b[] = new int[5];
        int j=0;
       for(int i=0;i<a.length;i++){
        if((a[i]%2)!=0){
            b[j++]=a[i];
        }
       }
       for (int  i : b) {
        System.out.println(i);
       }
//        int p=0;
// int c[]=new int[b.length];

// for(int i=0;i<c.length;i++){
// boolean t=false;
// for(int k=0;k<p;k++ ){
// if()
// }
// }
    }
}