class Cashier {
    int n, discount;
    int[] products;
    int[] prices;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
    }
    int count = 0;
    public double getBill(int[] product, int[] amount) {
        double res = 0L;
        for(int i = 0; i < product.length; i++){
            int val = product[i], index = 0;
            for(int j = 0; j < products.length; j++){
                if(products[j] == val)
                    index = j;
            }
            res += (prices[index] * amount[i]);
        }
        
        count++;
        if(count % n == 0){
            res = (res * (double) (100 - discount) / 100);
        }
        return res;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */