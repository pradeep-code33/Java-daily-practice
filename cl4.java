class cl4 {
    public static void main(String[] args) {

        int a[] = {1, 1, 2, 2, 1};
        int b[] = new int[5];

        int j = 0;

        for (int i = 0; i < a.length; i++) {

            boolean t = false;   

            for (int k = 0; k < j; k++) {  
                if (a[i] == b[k]) {
                    t = true;
                    break;
                }
            }

            if (!t) {
                b[j++] = a[i];
            }
        }


        for (int i = 0; i < j; i++) {
            System.out.println(b[i]);
        }
    }
}