public class Chicken{

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== СПОР: ЧТО ПОЯВИЛОСЬ РАНЬШЕ? ===\n");


        Thread chickenThread = new ChickenThread();
        Thread eggThread = new EggThread();


        chickenThread.setName("КУРИЦА");
        eggThread.setName("ЯЙЦО");

        System.out.println("Потоки созданы. Начинаем спор...\n");


        chickenThread.start();
        eggThread.start();


        System.out.println("\nГлавный поток: Жду завершения спора...");


        chickenThread.join();
        System.out.println("Главный поток: Поток КУРИЦА завершился. isAlive() = " + chickenThread.isAlive());

        eggThread.join();
        System.out.println("Главный поток: Поток ЯЙЦО завершился. isAlive() = " + eggThread.isAlive());


        determineWinner(chickenThread, eggThread);
    }

    private static void determineWinner(Thread chicken, Thread egg) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("АНАЛИЗ РЕЗУЛЬТАТОВ СПОРА:");
        System.out.println("=".repeat(50));




        if (!chicken.isAlive() && !egg.isAlive()) {
            System.out.println("Оба потока завершились.");


            long chickenTime = ((ChickenThread) chicken).getLastMessageTime();
            long eggTime = ((EggThread) egg).getLastMessageTime();

            System.out.println("Время последнего сообщения КУРИЦЫ: " + chickenTime + " мс от старта");
            System.out.println("Время последнего сообщения ЯЙЦА: " + eggTime + " мс от старта");

            if (chickenTime > eggTime) {
                System.out.println("\n🏆 ПОБЕДИТЕЛЬ: КУРИЦА!");
                System.out.println("Курица сказала последнее слово!");
                System.out.println("Вывод: Курица появилась раньше яйца!");
            } else if (eggTime > chickenTime) {
                System.out.println("\n🏆 ПОБЕДИТЕЛЬ: ЯЙЦО!");
                System.out.println("Яйцо сказало последнее слово!");
                System.out.println("Вывод: Яйцо появилось раньше курицы!");
            } else {
                System.out.println("\n⚡ НИЧЬЯ!");
                System.out.println("Оба сказали одновременно!");
                System.out.println("Вывод: Они появились вместе!");
            }
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.println("ИСПОЛЬЗОВАННЫЕ МЕТОДЫ:");
        System.out.println("=".repeat(50));
        System.out.println("1. isAlive() - проверяет, жив ли поток (выполняется ли он)");
        System.out.println("2. join() - блокирует текущий поток до завершения целевого потока");
        System.out.println("3. join(millis) - ожидает завершения не более указанного времени");
    }
}


class ChickenThread extends Thread {
    private long lastMessageTime = 0;

    @Override
    public void run() {
        System.out.println(getName() + ": Я появилась первой! (поток запущен)");
        lastMessageTime = System.currentTimeMillis();

        try {

            for (int i = 1; i <= 5; i++) {
                Thread.sleep(100 + (int)(Math.random() * 200)); // Случайная задержка
                System.out.println(getName() + ": Аргумент " + i + " - Курицы были всегда!");
                lastMessageTime = System.currentTimeMillis();
            }


            Thread.sleep(300);
            System.out.println(getName() + ": Без курицы не было бы яиц!");
            lastMessageTime = System.currentTimeMillis();

        } catch (InterruptedException e) {
            System.out.println(getName() + ": Меня прервали!");
        }

        System.out.println(getName() + ": Я закончила свои аргументы.");
    }

    public long getLastMessageTime() {
        return lastMessageTime;
    }
}

class EggThread extends Thread {
    private long lastMessageTime = 0;

    @Override
    public void run() {
        System.out.println(getName() + ": Я появилось первым! (поток запущен)");
        lastMessageTime = System.currentTimeMillis();

        try {

            for (int i = 1; i <= 6; i++) {
                Thread.sleep(80 + (int)(Math.random() * 250));
                System.out.println(getName() + ": Довод " + i + " - Яйца древнее куриц!");
                lastMessageTime = System.currentTimeMillis();
            }

            
            Thread.sleep(400);
            System.out.println(getName() + ": Из яйца вылупляется курица, значит яйцо было раньше!");
            lastMessageTime = System.currentTimeMillis();

        } catch (InterruptedException e) {
            System.out.println(getName() + ": Меня прервали!");
        }

        System.out.println(getName() + ": Я закончил свои доводы.");
    }

    public long getLastMessageTime() {
        return lastMessageTime;
    }
}