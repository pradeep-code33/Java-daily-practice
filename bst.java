class bst{
  class  node{
int data;
node left,right;
node(int data){
    this.data=data;
    this.left=null;
    this.right=null;
}
    }
    node root=null;
void insert(int data){
    if(root==null){
        root=new node(data);
        return;
    }
    node cur=root;
    while(true){
        if(cur.data<data){
            if(cur.right==null){
                cur.right=new node(data);
                break;
            }
            cur=cur.right;
        }else{
            if(cur.left==null){
                cur.left=new node(data);
                break;
            }
            cur=cur.left;
        }
    }
}
void display(node n){
   if(n==null){
    return;
   }
    display(n.left);
    System.out.println(n.data);
    display(n.right);
}
public static void main(String[] args) {
    bst g=new bst();
    g.insert(10);
    g.insert(5);
    g.insert(15);
    g.display(g.root);

}
}