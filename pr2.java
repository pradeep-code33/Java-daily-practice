class pr2{
     public static void main(String[] args){
       
        // for(int i=0;i<=4;i++){
        //     System.out.print("\n");
        //     for(int j=0;j<=4;j++){
        //         if(i==0||i==4){
        //         System.out.print("* ");
        //         }else{
        //             if(j==0||j==4){
        //                 System.out.print("* ");
        //             }else{
        //                 System.out.print("  ");
        //             }
        //         }
        //     }
         
        // }
          pr2 p=new pr2();
        //    p.p1();
        //    p.p2();
        //   
        // p.p4();
     
    }
     public void p1(){
       
        for(int i=0;i<4;i++){
            System.out.print("\n");
            for(int j=0;j<=i;j++){
                System.out.print("* ");
            }
        }
    }
    public void p2(){
         for(int i=4;i>0;i--){
            System.out.print("\n");
            for(int j=0;j<=i;j++){
                System.out.print("* ");
            }
        }
    }
    public void p3(){
       for(int i=0;i<4;i++){
            System.out.print("\n");
            for(int j=4;j>0;j--){
              if(j-i>=i)System.out.print(" ");
              else System.out.print("*");
            }
        }
    }
    public void p4(){
        for(int i=0;i<5;i++){
            System.out.print("\n");
            for(int j=0;j<=i;j++){
                if((i+j)%2==0){
                    System.out.print("1");
                }else{
                    System.out.print("0");
                }
            }
        }
    }
    public void p5(){
        for(int i=0;i<4;i++){
            System.out.print("\n");
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            for(int j=4;j>0;j--){
                if(4-i>i){
                    System.out.print(" ");
                }else{
                    System.out.print("*");
                }
            }
        }
    }
    void p6(){
    
        for(int i=0;i<5;i++){
            System.out.print("\n");
          for(int j=0;j<5-i;j++){
            System.out.print(" ");
          }
          for(int j=0;j<5;j++){
            System.out.print("*");
          }
        }
    }
}
