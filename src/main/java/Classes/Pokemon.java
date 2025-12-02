package Classes;

public class Pokemon {
    private String name;
    private String type;
    private String typesecondary;
    private int number;
    private int level;

    public Pokemon(String name, String type, String typesecondary, int number, int level) {
        this.name = name;
        this.type = type;
        this.typesecondary = typesecondary;
        this.number = number;
        this.level = level;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getTypesecondary() { return typesecondary; }
    public void setTypesecondary(String typesecondary) { this.typesecondary = typesecondary; }

    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }
}