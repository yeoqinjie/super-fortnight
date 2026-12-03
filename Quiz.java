public class Quiz {
    public static void main(String[] args) {
        int[] values = {5, 10, 15, 20, 25};
        System.out.println(values[values.length - (2 + 5 % 2)]);
    }
    
}
