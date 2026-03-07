public class lin2 {
    class node{
        int data;
        node left,right;
        node(int data){
            this.data=data;
            left=right=null;
        }
    }
    node root=null;
    void insert(int data){
        node newnode=new node(data);
        if (root==null) {
            root=newnode;
            return;
        }
        node cur=root;
        while(true){
            if(cur.data>data){
                if(cur.left==null){
                    cur.left=newnode;
                    break;
                }
                cur=cur.left;
            }else{
                if(cur.right==null){
                    cur.right=newnode;
                    break;
                }
                cur=cur.right;
            }
        }
    }
    void search(int key){
        if(root==null){
            System.out.println("it is underflow condition");
        }
        node cur=root;
        while(true){
        if(key==cur.data){
          System.out.println("we found the elements");  
        }
      else if(key>cur.data){
cur=cur.right;
        }
        else{
            cur=cur.left;
        }
    }
    }
    void display(node t){  
        if(t==null){
            return;
        }
        display(t.left);
        System.out.println(t.data);
        display(t.right);
    }
    public static void main(String[] args) {
        lin2 d=new lin2();
        d.insert(10);
        d.insert(5);
        d.insert(15);
        d.display(d.root);
    }
}
