class arr{
    int ar1[]=new int[10];
    int size;
    void insert(int pos,int data){
        if(pos<1||pos>size+1){
        System.out.println("invalid position");
        return;
        }
        for(int i=size;i>=pos;i--){
            ar1[i]=ar1[i-1];
        }
        ar1[pos-1]=data;
        size++;
    }
    void delete(int pos){
if(pos<1||pos>size){
    System.out.println("invalid posidtion: ");
    return;
}
for(int i=pos-1;i<=size;i++){
    ar1[i]=ar1[i+1];
}
   
size--;}
    void display(){
        for(int i=0;i<size;i++){
            System.out.println(ar1[i]);
        }
    }
    public static void main(String[] args) {
        arr ar=new arr();
        ar.size=5;
        ar.ar1[0]=1;
        ar.ar1[1]=2;
        ar.ar1[2]=3;
        ar.ar1[3]=4;
        ar.ar1[4]=5;
        ar.insert(2,9);
      ar.delete(2);
       
        ar.display();
    }
}