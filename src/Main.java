import javax.sound.sampled.*;
/**
 * Программа для генерации случайных чисел. Разработана в целях практики при обучении Java.
 * Функционал позволяет выбрать количество генерируемых чисел, а также диапазон чисел.
 * Код таймера задержки для выдачи чисел был сгенерирован нейросетью и доработан в дальнейшем.
 * Результат генерации чисел сохраняется в "Документы/Documents" пользователя в файл "СлучайныеЧисла".
 */
void main() throws InterruptedException, UnsupportedAudioFileException, LineUnavailableException, IOException {
    String runProgram;
    do {
        var userInput = new Scanner(System.in);

        IO.print("\nСколько чисел нужно сгенерировать? ");
        while (!userInput.hasNextInt()) {
            IO.println("Неверный ввод! Пожалуйста, введите целое число.");
            userInput.nextLine();
        }
        int quantityOfGeneratedNumbers = userInput.nextInt();
        if (quantityOfGeneratedNumbers < 0)
            quantityOfGeneratedNumbers *= -1;
        if (quantityOfGeneratedNumbers == 0) {
            quantityOfGeneratedNumbers = 1;
            IO.println("Кол-во чисел должно быть больше 0. Установлено 1 число для генерации.");
        }
        userInput.nextLine();

        IO.print("От: ");
        while (!userInput.hasNextInt()) {
            IO.println("Неверный ввод! Пожалуйста, введите целое число.");
            userInput.nextLine();
        }
        int from = userInput.nextInt();
        if (from < 0)
            from *= -1;
        if (from == 0) {
            from = 1;
            IO.println("Число должно быть больше 0. Установлено значение 1.");
        }
        userInput.nextLine();

        IO.print("До: ");
        while (!userInput.hasNextInt()) {
            IO.println("Неверный ввод! Пожалуйста, введите целое число.");
            userInput.nextLine();
        }
        int before = userInput.nextInt();
        if (before < 0)
            before *= -1;
        if (before == 0 || before == 1) {
            before = 2;
            IO.println("Минимально число должно быть не меньше 2. Установлено значение 2.");
        }
        if (before < quantityOfGeneratedNumbers) {
            IO.println("Конечный диапазон генерации чисел не должен быть меньше кол-ва генерируемых чисел.");
            IO.println("Установлено значение " + quantityOfGeneratedNumbers + ".");
            before = quantityOfGeneratedNumbers;
        }
        userInput.nextLine();

        IO.print("Промежуток времени для генерации (в минутах): ");
        while (!userInput.hasNextLong()) {
            IO.println("Неверный ввод! Пожалуйста, введите целое число.");
            userInput.nextLine();
        }
        long timeInterval = userInput.nextLong();
        if (timeInterval < 0) {
            timeInterval = ((timeInterval * (-1)) * 1000) * 60;
        }
        else {
            timeInterval = (timeInterval * 1000) * 60;
        }

        // Getting the required number of different time intervals to generate random numbers on a timer
        long initialLengthOfOneSegment = timeInterval / quantityOfGeneratedNumbers;
        long[] delaysMs = new long[quantityOfGeneratedNumbers];
        var random = new Random();
        for (int i = 0; i < quantityOfGeneratedNumbers; i++) {
            if (timeInterval > 0)
                delaysMs[i] = random.nextLong(1, initialLengthOfOneSegment);
            else
                delaysMs[i] = 0;
        }

        IO.println("\nИдёт генерация чисел. Пожалуйста, ожидайте...");

        int[] outputOfNumbers = new int[quantityOfGeneratedNumbers];
        for (int i = 0; i < quantityOfGeneratedNumbers; i++) {

            // Delay for generating random numbers by timer
            Thread.sleep(delaysMs[i]);

            outputOfNumbers[i] = random.nextInt(from, before);

            // Checking the generated numbers for a match
            if (i > 0) {
                for (int q = 0; q < i; q++) {
                    if (outputOfNumbers[i] == outputOfNumbers[q]) {
                        outputOfNumbers[i] = random.nextInt(from, before);
                        q = -1;
                    }
                }
            }

            IO.print(outputOfNumbers[i] + " ");
            if (timeInterval != 0)
                PlayingSounds.play("pressing_key");
        }

        IO.println();
        if (timeInterval != 0) {
            PlayingSounds.play("finish");
        }
        Arrays.sort(outputOfNumbers);
        RecordingResult.writeTheResultToFile(outputOfNumbers);

        IO.println("\nНажмите \"Enter\", чтобы повторить или введите \"N\", чтобы завершить программу.");
        userInput.nextLine(); // Absorbing a newline character
        runProgram = userInput.nextLine();

    } while(runProgram.isBlank());

    IO.println("\nПрограмма завершила свою работу.");
}