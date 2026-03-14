class ThrowsDemo {
    static void demoThrows() throws Exception {
        throw new Exception("Demo exception");
    }
    public static void main(String[] args) {
        try {
            demoThrows();
        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}
