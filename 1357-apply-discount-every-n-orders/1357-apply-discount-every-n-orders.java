class Cashier {
    int n ;
    int discount ;
    int arr[];
    int price [];
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n ; this.discount = discount ;
        arr = products.clone();
        price = prices.clone();
    }
    int cureC = 0 ;
    public double getBill(int[] product, int[] amount) {
        double ans = 0 ;
        cureC++;
      for(int i = 0; i < product.length; i++){
            for(int j = 0; j < arr.length; j++){
                if(arr[j] == product[i]){
                    int ic = price[j];
                    ans += (double)ic * amount[i];
                    break;
                }
            }
        }

        if(cureC == n ){
            ans -= ans*discount /100;
            cureC=0;
        }
        return ans;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */