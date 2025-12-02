package Classes;

public class Legendari extends Pokemon implements Capturable {
    private String specialHability;

    public Legendari(String specialHability, String name, String type, String typesecondary, int number, int level) {
        // Herencia: Llamamos al constructor del padre con 'super'
        super(name, type, typesecondary, number, level);
        this.specialHability = specialHability;
    }

    @Override
    public void getInformation() {
        System.out.println("=== INFORMACIÓN DEL POKÉMON ===");
        System.out.println("Nombre: " + getName().toUpperCase());
        System.out.println("Número Pokedex: #" + getNumber());
        System.out.println("Nivel: " + getLevel());
        System.out.println("Tipo 1: " + getType());
        if (getTypesecondary() != null) {
            System.out.println("Tipo 2: " + getTypesecondary());
        } else {
            System.out.println("Tipo 2: N/A");
        }
    }

    @Override
    public void getSpecialHability() {
        System.out.println("Habilidad Especial: " + this.specialHability.toUpperCase());
        System.out.println("===============================");
    }
}