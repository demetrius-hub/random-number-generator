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

    int[] checkingNums;
    System.out.println();
    System.out.println("Результат: ");
    for (int i = 0; i < quantityOfGeneratedNumbers; i++) {
        Random random = new Random();
        int randomNum = random.nextInt(from, before);
        System.out.print(randomNum + " ");
    }
    System.out.println();
}