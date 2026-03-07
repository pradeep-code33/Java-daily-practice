class cl{
    class  pen{
       int no;
      void print(){
        System.out.println(this.no);
      }
    }
public static void main(String[] args) {
  cl pr=new cl();
  cl.pen p=pr.new pen();    
  p.no=4;
  p.print();


}}