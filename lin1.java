class lin1{
    class node{
    int data;
    node next,pre;
    node(int data){
        this.data=data;
        next=pre=null;
    }
    }
    node head=null,temp=null;
    void creat(int value){
        node newnode=new node(value);
        if(head==null){
            head=newnode;
            temp=newnode;
        }else{
            temp.next=newnode;
            newnode.pre=temp;
            temp=newnode;
        }
    }
    void inf(int data){
            node newnode=new node(data);
            if(head==null){
                head=newnode;
                temp=newnode;
            }else{
                newnode.next=head;
                head.pre=newnode;
                head=newnode;
            }
    }
    void inr(int data){
        node newnode=new node(data);
        if(head==null){
            head=newnode;
            temp=newnode;
        }else{
            temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=newnode;
            newnode.pre=temp;
            temp=newnode;
        }
    }
    void inp(int data,int p){
        node newnode=new node(data);
       
        if(head==null){
            head=newnode;
            temp=newnode;
        }else{
int i=1;
temp=head;
while(i<p){
temp=temp.next;
i++;
}
newnode.pre=temp;
newnode.next=temp.next;
temp.next.pre=newnode;
temp.next=newnode;

        }
    }
    void display(){
        node t=head;
        while(t!=null){
        System.out.println(t.data);
        t=t.next;
        }
    }
    public static void main(String[] args) {
        lin1 c=new lin1();
        c.creat(1);
        c.creat(1);
        c.creat(1);
        c.creat(1);
        c.inf(2);
        c.inr(5);
        c.inp(3,2);
        c.display();
    }
}