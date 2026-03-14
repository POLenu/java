class ThrowDemo {
    static void checkAge(int age) {
        if(age < 18)
            throw new ArithmeticException("Not eligible");
    }
    public static void main(String[] args) {
        try {
            checkAge(15);
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}
