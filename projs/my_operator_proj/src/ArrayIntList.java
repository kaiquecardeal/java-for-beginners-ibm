public class ArrayIntList {
    public static void main(String[] args) {
        int intArray[] = {12, 17, 3, 165, 87, 15, 123, 98, 23, 10};

        for (int i = 0; i < intArray.length -1; i++) {
            String output = intArray[i] <= intArray[i + 1] ? (intArray[i] < intArray[i + 1] ? " menor que " : " igual a ") : " maior que ";
            System.out.println(intArray[i] + output + intArray[i + 1]);
        }
        System.out.println("Fim da comparação.");

    }
}