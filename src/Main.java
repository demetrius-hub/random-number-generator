/**
 * A program for generating random numbers.
 * The functionality allows you to select the number of generated numbers, as well as a range of numbers.
 */
void main() {
    System.out.print("Сколько чисел нужно сгенерировать? ");
    Scanner input = new Scanner(System.in);
    int quantityOfGeneratedNumbers = input.nextInt();

    System.out.print("От: ");
    int from = input.nextInt();

    System.out.print("До: ");
    int before = input.nextInt();

    System.out.println();
    System.out.println("Результат: ");

    Random random = new Random();
    int[] checkingNums = new int[quantityOfGeneratedNumbers];
    for (int i = 0; i < quantityOfGeneratedNumbers; i++) {
        checkingNums[i] = random.nextInt(from, before);

        // Checking the generated numbers for a match
        if (i > 0) {
            for (int q = 0; q < i; q++) {
                if (checkingNums[i] == checkingNums[q]) {
                    checkingNums[i] = random.nextInt(from, before);
                    q = 0;
                }
            }
        }

        System.out.print(checkingNums[i] + " ");
    }
    System.out.println();
}