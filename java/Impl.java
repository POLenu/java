interface DefaultDemo {
    default void msg(){ System.out.println("Default method"); }
}
class Impl implements DefaultDemo {
    public void msg(){ System.out.println("Overridden method"); }

    public static void main(String[] args) {
        Impl obj = new Impl();
        obj.msg();
    }
}