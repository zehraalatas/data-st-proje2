package zehraalataşmainclass;

public class MultiLinkedList {

    Node head;

    public MultiLinkedList() {
        head = new Node(0);
        Node temp = head;
        for (int i = 1; i <= 4; i++) {
            Node newNode = new Node(0);
            temp.right = newNode;
            newNode.left = temp;
            temp = newNode;
        }
    }

    public void addNumber(int value, int column) {
        Node temp = head;

        for (int i = 1; i <= 5; i++) {
            if (column == i) {
                Node current = temp;
                while (current.down != null) {
                    current = current.down;
                }
                Node addNode = new Node(value);
                current.down = addNode;
                addNode.up = current;
                mergeNumber(addNode);
                display();
                return;
            }
            temp = temp.right;
        }
    }

    public void mergeNumber(Node newNode) {
        if (newNode.up != null && newNode.up.value != 0) {
            if (newNode.up.value == newNode.value) {
                newNode.up.value += newNode.up.value;
                newNode.up.down = null;
                mergeNumber(newNode.up);
            }

        }
    }

    public boolean isGameOver() {
        Node columnTemp = head;
        while (columnTemp != null) {
            int countNode = 0;
            Node rowTemp = columnTemp.down;
            while (rowTemp != null) {
                countNode++;
                rowTemp = rowTemp.down;
            }
            if (countNode >= 7) {
                System.out.println("GAME OVER!");
                return true;
            }
            columnTemp = columnTemp.right;
        }
        return false;
    }

    public void display() {

        System.out.println("-----------------------------------");

        for (int row = 1; row <= 7; row++) {
            Node currentColumnHead = head;

            for (int col = 1; col <= 5; col++) {

                int nodeCount = 0;
                Node tempCount = currentColumnHead.down;
                while (tempCount != null) {
                    nodeCount++;
                    tempCount = tempCount.down;
                }

                int emptyRows = 7 - nodeCount;

                if (row > emptyRows) {

                    Node printTemp = currentColumnHead.down;

                    int targetIndex = nodeCount - (row - emptyRows);

                    for (int k = 0; k < targetIndex; k++) {
                        if (printTemp != null) {
                            printTemp = printTemp.down;
                        }
                    }

                    if (printTemp != null) {
                        System.out.print(printTemp.value + "\t");
                    } else {
                        System.out.print("-\t");
                    }
                } else {
                    System.out.print("-\t");
                }
                currentColumnHead = currentColumnHead.right;
            }
            System.out.println();
        }
        System.out.println("-----------------------------------");
    }

    public String getValueAt(int row, int col) {
        Node temp = head;

        for (int i = 1; i < col; i++) {
            if (temp != null) {
                temp = temp.right;
            }
        }

        if (temp == null) {
            return "-";
        }

        int totalNodes = 0;
        Node counter = temp.down;
        while (counter != null) {
            totalNodes++;
            counter = counter.down;
        }

        int emptyRows = 7 - totalNodes;

        if (row <= emptyRows) {
            return "-";
        } else {

            Node target = temp.down;
            int targetIndex = totalNodes - (row - emptyRows);
            for (int j = 0; j < targetIndex; j++) {
                if (target != null) {
                    target = target.down;
                }
            }
            return (target != null) ? String.valueOf(target.value) : "-";
        }
    }

    public String getFutureNumber(int count) {
        switch (count + 1) {
            case 1:
                return "2";
            case 2:
                return "2";
            case 3:
                return "4";
            case 4:
                return "2";
            case 5:
                return "4";
            case 6:
                return "2";
            case 7:
                return "4";
            case 8:
                return "8";
            case 9:
                return "8";
            case 10:
                return "32";
            case 11:
                return "2";
            case 12:
                return "64";
            case 13:
                return "16";
            case 14:
                return "64";
            case 15:
                return "32";
            case 16:
                return "16";
            case 17:
                return "16";
            case 18:
                return "32";
            case 19:
                return "64";
            case 20:
                return "8";
            case 21:
                return "4";
            case 22:
                return "2";
            case 23:
                return "2";
            case 24:
                return "2";
            case 25:
                return "64";
            case 26:
                return "32";
            case 27:
                return "16";
            case 28:
                return "8";
            case 29:
                return "8";
            case 30:
                return "4";
            case 31:
                return "8";
            default:
                return "";
        }
    }

    public int getFutureColumn(int currentCount) {
        switch (currentCount + 1) {
            case 1:
                return 1;
            case 2:
                return 4;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 5;
            case 6:
                return 2;
            case 7:
                return 5;
            case 8:
                return 1;
            case 9:
                return 1;
            case 10:
                return 2;
            case 11:
                return 3;
            case 12:
                return 3;
            case 13:
                return 4;
            case 14:
                return 2;
            case 15:
                return 3;
            case 16:
                return 1;
            case 17:
                return 5;
            case 18:
                return 3;
            case 19:
                return 2;
            case 20:
                return 4;
            case 21:
                return 4;
            case 22:
                return 4;
            case 23:
                return 4;
            case 24:
                return 2;
            case 25:
                return 3;
            case 26:
                return 3;
            case 27:
                return 3;
            case 28:
                return 3;
            case 29:
                return 3;
            case 30:
                return 2;
            case 31:
                return 2;
            default:
                return 0;
        }
    }

}
