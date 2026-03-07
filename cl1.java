class payment{
    void add(){

    }
}
class upi extends payment{
    void add(){
        System.out.println("payment through the upi");
    }
}
class card extends payment{
    void add(){
        System.out.println("payment through  card");
    }
}
class cl1{
    public static void main(String[] args) {
        payment p;
        p=new upi();
        p.add();
        p=new card();
        p.add();
    }
}