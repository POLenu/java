interface AnimalI { void sound(); }
class Cat implements AnimalI {
    public void sound(){ System.out.println("Meow"); }
}
class DogI implements AnimalI {
    public void sound(){ System.out.println("Bark"); }
}
class interfacerunpoly{
    public static void main(String[] args){
        AnimalI a;
        a=new Cat(); a.sound();
        a=new DogI(); a.sound();
    }
    
}
