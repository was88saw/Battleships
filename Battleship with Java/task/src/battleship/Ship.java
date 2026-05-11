package battleship;

public class Ship {

    private final String name;
    private final int length;
    private Field[] fields;

    public Ship(String name, int length) {
        this.name = name;
        this.length = length;
        this.fields = new Field[length];
    }

    public Field[] getFields() {
        return fields;
    }

    public void setFields(Field[] fields) {
        this.fields = fields;
    }

    public String getName() {
        return name;
    }

    public int getLength() {
        return length;
    }

    private Field getField(String position) {
        for (Field field : fields) {
            if (field.getPosition().equals(position)) return field;
        }
        return null;
    }

    public void setHit(String position) {
        Field field = getField(position);
        if (field != null) {
            field.setValue("X");
        }
    }
    
    public boolean isShipIsSunk() {
        for (Field f : fields) {
            if (!f.getValue().equals("X")) return false;
        }
        return true;
    }
}
