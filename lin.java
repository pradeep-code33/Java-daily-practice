class lin{
    class node{
        int data;
        node pre,next;
        node(int data){
            this.data=data;
            this.pre=null;
            this.next=null;
        }
    }
    node head=null,temp;
    void insert(int data){
        node newnode= new node(data);
        if(head==null){
head=newnode;
temp=head;
        }else{
temp.next=newnode;
newnode.pre=temp;
temp=newnode;
        }
    }
   void display(){
    node t=head;
    while(t!=null){
        System.out.println(t.data);
        t=t.next;
    }
   }
   public static void main(String[] args){
    lin a=new lin();
    a.insert(1);
    a.insert(1);
    a.insert(1);
    a.insert(1);
    a.display();
   }
}