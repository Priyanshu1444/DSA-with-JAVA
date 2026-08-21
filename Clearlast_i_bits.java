public class Clearlast_i_bits {
    public static int clearIbits(int n, int i){
        int BitMask = (~0)<<i;
        return n & BitMask;
    }
    public static void main(String[] args) {
        System.out.println(clearIbits(15, 2));
    }
}
