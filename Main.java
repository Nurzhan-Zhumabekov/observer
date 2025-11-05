package org.example;
public class Main {
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("   СИСТЕМА ЛАЙКОВ С ПАТТЕРНОМ OBSERVER");
        System.out.println("=".repeat(60));
        Post post1 = new Post("POST-001", "Алексей Иванов",
                "Мой первый пост о Java!");
        Post post2 = new Post("POST-002", "Мария Петрова",
                "Советы по изучению паттернов проектирования");
        AnalyticsModule analytics = new AnalyticsModule("Google Analytics");
        NotificationService notifications = new NotificationService("Push Service");

        System.out.println("\n--- ПОДПИСКА НАБЛЮДАТЕЛЕЙ ---");
        post1.attach(analytics);
        post1.attach(notifications);

        post2.attach(analytics);
        System.out.println("\n--- АКТИВНОСТЬ НА ПОСТЕ 1 ---");
        for (int i = 0; i < 12; i++) {
            post1.like();
            pause(300);
        }
        System.out.println("\n--- АКТИВНОСТЬ НА ПОСТЕ 2 ---");
        for (int i = 0; i < 55; i++) {
            post2.like();
            if (i % 10 == 9) { // Вывод каждого 10-го для краткости
                pause(300);
            }
        }
        System.out.println("\n--- ОТПИСКА УВЕДОМЛЕНИЙ ОТ ПОСТА 1 ---");
        post1.detach(notifications);
        System.out.println("\n--- ДОПОЛНИТЕЛЬНАЯ АКТИВНОСТЬ НА ПОСТЕ 1 ---");
        post1.like();
        post1.like();
        System.out.println("\n");
        analytics.displayStatistics();

        System.out.println("\n--- ИНФОРМАЦИЯ О ПОСТАХ ---");
        System.out.println(post1);
        System.out.println("Активных наблюдателей: " + post1.getObserverCount());
        System.out.println();
        System.out.println(post2);
        System.out.println("Активных наблюдателей: " + post2.getObserverCount());
    }

    /**
     * Вспомогательный метод для паузы
     */
    private static void pause(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
