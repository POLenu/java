class StringSplit {
    public static void main(String[] args){
        String s="one,two,three";
        String[] parts=s.split(",");
        for(String p:parts) System.out.println(p);
        System.out.println(s.endsWith("three"));
    }
}
