class New {
    public static void main(String[] args) {
        int[] a = new int[100]; // 
        
        int i = 0;
        int n = 3; // trying with an n that could exceed index[100] in a, would lead to array overflow

        while(n != 1) {
            a[i] = n;
            i++;

            if(n % 2 == 0) {
                n = n / 2;
            } else {
                n = 3 * n + 1;
            }
        }

        a[i] = n;
        i++;
    }
}