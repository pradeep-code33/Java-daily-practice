class pr8 {
    public int numWaterBottles(int numBottles, int numExchange) {
        int c=numBottles;
        while(numBottles>=numExchange){
            int newb=numBottles/numExchange;
            c=c+newb;
            numBottles=(numBottles%numExchange)+newb;
        }
        return c;
    }
    public static void main(String[] args){
pr8 p=new pr8();

        int b=p.numWaterBottles(15,4);
        System.out.print("totality of the bottle is "+b);
    }
}