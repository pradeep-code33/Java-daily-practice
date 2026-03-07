class cl6{
    public static void main(String[] args){
        System.err.println(1);
        int a[]={1,2,3,6,5};
        int j=a[0];
        System.out.println(j);
        for(int i=1;i<a.length;i++){
            j++;
            if(j==a[i]){
                
                System.out.println(a[i]+" "+j);
            }else{
                System.out.println()
            }
        }
    }
}