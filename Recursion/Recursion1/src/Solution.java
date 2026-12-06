    private int sum;
    public  Accumulator (){
        s = 0;
    }
    public void add(int x) {

        s += x;
    }
    public int sum() {
        return s;
    }
}