package battleship;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Board {

    private final Field[][] playerBoard;
    private final Field[][] enemyBoard;
    private final Map<String, Field> playerBoardMap;
    private final Map<String, Field> enemyBoardMap;
    private final ArrayList<Ship> ships;

    public Board() {
        this.playerBoard = new Field[11][11];
        createPlayerBoard();
        this.enemyBoard = new Field[11][11];
        createEnemyBoard();
        this.playerBoardMap = getPlayerBoardMap();
        this.enemyBoardMap = getEnemyBoardMap();
        this.ships = new ArrayList<>();
    }

    // Check if entered coordinates are correct
    public String checkFields(Field startField, Field endField) {
        if (startField.getCorX() != endField.getCorX() && startField.getCorY() != endField.getCorY()) {
            System.out.println("Error!");
            return null;
        }

        int length = 0;
        StringBuilder path = new StringBuilder("Path: ");

        if (startField == endField) {
            path.append(startField.getPosition());
            length = 1;
        } else if (startField.getCorX() == endField.getCorX()) {
            if (startField.getCorY() > endField.getCorY()) {
                for (int i = endField.getCorY(); i <= startField.getCorY(); i++) {
                    path.append(playerBoard[startField.getCorX()][i].getPosition()).append(" ");
                    length++;
                }
            } else {
                for (int i = startField.getCorY(); i <= endField.getCorY(); i++) {
                    path.append(playerBoard[startField.getCorX()][i].getPosition()).append(" ");
                    length++;
                }
            }
        } else if (startField.getCorY() == endField.getCorY()) {
            if (startField.getCorX() > endField.getCorX()) {
                for (int i = endField.getCorX(); i <= startField.getCorX(); i++) {
                    path.append(playerBoard[i][startField.getCorY()].getPosition()).append(" ");
                    length++;
                }
            } else {
                for (int i = startField.getCorX(); i <= endField.getCorX(); i++) {
                    path.append(playerBoard[i][startField.getCorY()].getPosition()).append(" ");
                    length++;
                }
            }
        } else return null;

        return "Length: " + length + "\n" + path;
    }

    // Adding ship with specified length
    public boolean addShip(Field startField, Field endField, Ship ship) {
        String checkShip = checkFields(startField, endField);

        if (checkShip != null) {
            try (Scanner checkShipScan = new Scanner(checkShip)) {
                String inputLine = checkShipScan.nextLine();
                int inputLength = Integer.parseInt(inputLine.substring(8));

                if (ship.getLength() == inputLength && checkFieldSurroundings(startField, endField)) {
                    String[] shipFields = checkShipScan.nextLine().split(" ");

                    Field[] newShipFields = new Field[ship.getLength()];

                    for (int i = 1; i < shipFields.length; i++) {
                        getPlayerField(shipFields[i]).setValue("O");
                        newShipFields[i - 1] = getPlayerField(shipFields[i]);
                    }
                    ship.setFields(newShipFields);
                    ships.add(ship);
                    return true;
                } else System.out.println("Error! Wrong length of the "+ ship.getName() +" Try again:");
            }
        } else System.out.println("Error! Wrong ship location! Try again:");
        return false;
    }

    private boolean checkFieldSurroundings(Field startField, Field endField) {

        // return true if ship can be placed in specified place

        int startX;
        int endX;
        int startY;
        int endY;

        if (startField.getCorX() < endField.getCorX()) {
            startX = (startField.getCorX() == 1) ? 1 : startField.getCorX() - 1;
            endX = (endField.getCorX() == 10) ? 10 : endField.getCorX() + 1;
        } else {
            startX = (endField.getCorX() == 1) ? 1 : endField.getCorX() - 1;
            endX = (startField.getCorX() == 10) ? 10 : startField.getCorX() + 1;
        }

        if (startField.getCorX() < endField.getCorX()) {
            startY = (startField.getCorY() == 1) ? 1 : startField.getCorY() - 1;
            endY = (endField.getCorY() == 10) ? 10 : endField.getCorY() + 1;
        } else {
            startY = (endField.getCorY() == 1) ? 1 : endField.getCorY() - 1;
            endY = (startField.getCorY() == 10) ? 10 : startField.getCorY() + 1;
        }

        for (int i = startX; i <= endX; i++) {
            for (int j = startY; j <= endY; j++) {
                if (playerBoard[i][j].getValue().equals("O")) {
                    System.out.println("Error! You placed it too close to another one. Try again:");
                    return false;
                }
            }
        }
        return true;
    }

    private Map<String, Field> getPlayerBoardMap() {

        Map<String, Field> boardMap = new HashMap<>();

        for (Field[] row : playerBoard) {
            for (Field cell : row) {
                if (cell.getPosition() != null) {
                    boardMap.put(cell.getPosition(), cell);
                }
            }
        }

        return boardMap;
    }

    private Map<String, Field> getEnemyBoardMap() {

        Map<String, Field> boardMap = new HashMap<>();

        for (Field[] row : enemyBoard) {
            for (Field cell : row) {
                if (cell.getPosition() != null) {
                    boardMap.put(cell.getPosition(), cell);
                }
            }
        }

        return boardMap;
    }

    public Field getPlayerField(String position) {
        return playerBoardMap.get(position);
    }

    public Field getEnemyField(String position) {
        return enemyBoardMap.get(position);
    }

    public void createPlayerBoard() {
        for (int i = 0; i < this.playerBoard.length; i++) {
            for (int j = 0; j < this.playerBoard[i].length; j++) {
                if (i == 0 && j == 0) {
                    this.playerBoard[i][j] = new Field(" ");
                } else if (i == 0) {
                    this.playerBoard[i][j] = new Field(String.valueOf(j));
                } else if (j == 0) {
                    this.playerBoard[i][j] = new Field(String.valueOf((char) (i + 64)));
                } else {
                    this.playerBoard[i][j] = new Field("~", (char) (i + 64) + String.valueOf((j)));
                    this.playerBoard[i][j].setCorXY(i, j);
                }
                System.out.print(this.playerBoard[i][j].getValue() + " ");
            }
            System.out.println();
        }
    }

    public void createEnemyBoard() {
        for (int i = 0; i < this.enemyBoard.length; i++) {
            for (int j = 0; j < this.enemyBoard[i].length; j++) {
                if (i == 0 && j == 0) {
                    this.enemyBoard[i][j] = new Field(" ");
                } else if (i == 0) {
                    this.enemyBoard[i][j] = new Field(String.valueOf(j));
                } else if (j == 0) {
                    this.enemyBoard[i][j] = new Field(String.valueOf((char) (i + 64)));
                } else {
                    this.enemyBoard[i][j] = new Field("~", (char) (i + 64) + String.valueOf((j)));
                    this.enemyBoard[i][j].setCorXY(i, j);
                }
            }
        }
    }

    // Function returns true if move is valid
    public boolean move(String position) {
        Field targetField = getPlayerField(position);
        Field enemyMapField = getEnemyField(position);

        if (targetField == null) {
            System.out.println("Error! You entered the wrong coordinates! Try again:");
            return false;
        }

        if (targetField.getValue().equals("O") || targetField.getValue().equals("X")) {
            targetField.setValue("X");
            enemyMapField.setValue("X");
            printEnemyBoard();
            System.out.println("---------------------");
            printBoard();
            Ship ship = getShip(targetField.getPosition());

            if (ship != null) ship.setHit(targetField.getPosition());

            System.out.println("You hit a ship!");

            if (ship != null && ship.isShipIsSunk()) {
                ships.remove(ship);
                if (ships.isEmpty()) {
                    System.out.println("You sank the last ship. You won. Congratulations!");
                } else {
                    System.out.println("You sank a " + ship.getName() + "!");
                }
            }
        } else if (!targetField.getValue().equals("X") && !targetField.getValue().equals("M")){
            targetField.setValue("M");
            enemyMapField.setValue("M");
            printEnemyBoard();
            System.out.println("---------------------");
            printBoard();
            System.out.println("You missed!");
        } else {
            System.out.println("You already hit that spot! Try again:");
        }
        return true;
    }

    private Ship getShip(String position) {
        for (Ship ship : ships) {
            for (Field field : ship.getFields()) {
                if (field.getPosition().equals(position)) return ship;
            }
        }
        return null;
    }

    public boolean isAnyShipLeft() {
        return !ships.isEmpty();
    }

    public void printBoard() {
        for (Field[] fields : this.playerBoard) {
            for (Field field : fields) {
                System.out.print(field.getValue() + " ");
            }
            System.out.println();
        }
    }

    public void printEnemyBoard() {
        for (Field[] fields : this.enemyBoard) {
            for (Field field : fields) {
                System.out.print(field.getValue() + " ");
            }
            System.out.println();
        }
    }
}
