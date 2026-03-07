class avl{
    class node{
        int data;
        node left,right;
        int height;
        node(int data){
            this.data=data;
            left=right=null;
            this.height=1;
        }
    }
    node root=null;
    int height(node n){
        if(n==null){
            return 0;
        }
        return n.height;
    }
    int max(int a,int b){
        if(a>b){
            return a;
        }else{
            return b;
        }
    }
    int bf(node n){
if(n==null){
    return 0;
}
return height(n.left)-height(n.right) ;
    }
   node rr(node y){
    node x,t2;
    x=y.left;
    t2=x.right;
    x.right=y;
    y.left=t2;
    y.height=max(height(y.left),height(y.right))+1;
   x.height=max(height(x.right),height(x.left))+1;
   return x; 
   } 
   node ll(node x){
    node y,t2;
    y=x.left;
    t2=y.right;
    y.left=x;
    x.right=t2;
    y.height=max(height(y.left),height(y.right))+1;
   x.height=max(height(x.right),height(x.left))+1;
return y;
   }
   node insert(int key){
    node newnode=new node(key);
    if(root==null){
     return root=newnode;   
    }
    node cur=root;
    node pre;
    while(cur!=null){
        pre=cur;
        if(key>cur.data){
            if(cur.right==null){
                cur.right=newnode;
                break;
            }
              cur=cur.right;
        }else{
            if(cur.left==null){
                cur.left=newnode;
                break;
            }
            cur=cur.left;
        }
        newnode.height=1+max(height(newnode.left),height(newnode.right));
        int balance=bf(newnode);
        if(balance>1&&key<pre.data){
            return rr(pre);
        }else if(balance<-1&&key>pre.data){
            return ll(pre);
        }else if(balance>1&&key>pre.data){
            pre.left=ll(pre.left);
            return rr(pre);
        }else{
            pre.right=rr(pre.right);
            return ll(pre);
        }

    }
    
    return root;
   }
   void pre(node n){
    if(n!=null){
        System.out.print(n.data+" ");
        pre(n.left);
        pre(n.right);
    }
   }
public static void main(String[] args) {
    avl a=new avl();
a.insert(15);
a.insert(10);
a.insert(20);
a.pre(a.root);

}
}