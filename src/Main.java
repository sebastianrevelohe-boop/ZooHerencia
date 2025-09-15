public class Main {
    public static void main(String[] args) {
        // Crear objetos con composición
        Collar collar = new Collar("Rojo");
        Perro perro = new Perro("Rocky", collar);
        Gato gato = new Gato("Michi");

        // Mostrar sonidos
        perro.sonido();
        gato.sonido();

        // Veterinaria y consultorio
        Consultorio consultorio = new Consultorio("Av. Siempre Viva 123");
        Veterinaria vet = new Veterinaria(consultorio);

        // Atender animales
        vet.atender(perro);
        vet.atender(gato);

        // Caja genérica
        Caja<Animal> cajaAnimal = new Caja<>();
        cajaAnimal.guardar(gato);
        System.out.println("Caja contiene un animal:");
        cajaAnimal.obtener().sonido();

        // Casting
        Animal a = new Perro("Firulais", new Collar("Azul"));
        if (a instanceof Perro) {
            Perro p = (Perro) a;
            p.moverCola();
            System.out.println("Collar del perro: " + p.getCollar().getColor());
        }
    }
}