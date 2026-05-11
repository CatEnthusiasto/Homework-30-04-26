void main() {

    System.out.println("\n--Task 1--");

    byte [] arrayOne = new byte[]{1,2,3};

    float [] arrayTwo = {1.57f,7.654f,9.986f};

    String [] arrayThree = new String[5];
    arrayThree[0] = "dwadwadwadwadwadwa";

    System.out.println("\n--Task 2--");

    System.out.println("\n--Task 2.1--");

    for (int i = 0; i < arrayOne.length; i++) {
        if (i == arrayOne.length - 1) {
            System.out.print(arrayOne[i] + "\n");
            break;
        }
        System.out.print(arrayOne[i] + ", ");
    }

    System.out.println("\n--Task 2.2--");

    System.out.println(Arrays.toString(arrayTwo));

    System.out.println("\n--Task 2.3--");

    int arrayLength = 0;
    while (true) {
        if (arrayLength == arrayThree.length - 1) {
            System.out.print(arrayThree[arrayLength] + "\n");
            break;
        }
        System.out.print(arrayThree[arrayLength] + ", ");
        arrayLength++;
    }

    System.out.println("\n--Task 3--");

    System.out.println("\n--Task 3.1--");

    for (int i = arrayOne.length - 1; ; i--) {
        if (i == 0) {
            System.out.print(arrayOne[i] + "\n");
            break;
        }
        System.out.print(arrayOne[i] + ", ");
    }

    System.out.println("\n--Task 3.2--");

    //не придумал как командой инвертировать...
    for (int i = arrayOne.length - 1; ; i--) {
        if (i == 0) {
            System.out.print(arrayTwo[i] + "\n");
            break;
        }
        System.out.print(arrayTwo[i] + ", ");
    }

    System.out.println("\n--Task 3.3--");

    arrayLength = arrayThree.length - 1;
    while (true) {
        if (arrayLength == 0) {
            System.out.print(arrayThree[arrayLength] + "\n");
            break;
        }
        System.out.print(arrayThree[arrayLength] + ", ");
        arrayLength--;
    }

    System.out.println("\n--Task 4--");

    for (int i = 0; i < arrayOne.length; i++) {
        if (arrayOne[i] % 2 != 0) {
            arrayOne[i] += 1;
        }
        if (i == arrayOne.length - 1) {
            System.out.print(arrayOne[i] + "\n");
            break;
        }
        System.out.print(arrayOne[i] + ", ");
    }
}
