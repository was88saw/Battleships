package battleship;

public class Field {

    private String value;
    private final String position;
    private int corX;
    private int corY;

    public Field(String value, String position) {
        this.value = value;
        this.position = position;
    }

    public Field(String value) {
        this.value = value;
        this.position = "";
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public void setCorXY(int corX, int corY) {
        this.corX = corX;
        this.corY = corY;
    }

    public int getCorX() {
        return corX;
    }

    public int getCorY() {
        return corY;
    }

    public String getPosition() {
        return position;
    }
}
