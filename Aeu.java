public class Aeu {
    interface Animal{
        void hacerSonido();
    }

    static class Perro implements Animal{
        public void hacerSonido(){
            System.out.println("Guau");
        }
    }

    static class Gato implements Animal{
        public void hacerSonido(){
            System.out.println("Miau");
        }
    }
    public static void main(String[] args) {
        Animal a = new Perro();
        Animal b =new Gato();

        a.hacerSonido();
        b.hacerSonido();
    }
}
