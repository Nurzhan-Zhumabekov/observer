package org.example;

import org.example.Observer;


public class AnalyticsModule implements Observer {
    private final String moduleName;
    private int totalLikesProcessed;

    public AnalyticsModule(String moduleName) {
        this.moduleName = moduleName;
        this.totalLikesProcessed = 0;
    }
    @Override
    public void update(String postId, int likeCount, String authorName) {
        totalLikesProcessed++;

        System.out.println("   [" + moduleName + "] Аналитика обновлена:");
        System.out.println("     - Пост ID: " + postId);
        System.out.println("     - Текущие лайки: " + likeCount);
        System.out.println("     - Автор: " + authorName);

        if (likeCount >= 100) {
            System.out.println("     ВИРУСНЫЙ КОНТЕНТ! Пост набрал 100+ лайков!");
        } else if (likeCount >= 50) {
            System.out.println("      Популярный пост! Хорошая вовлеченность.");
        } else if (likeCount >= 10) {
            System.out.println("      Растущий интерес к посту.");
        }
    }
    public int getTotalLikesProcessed() {
        return totalLikesProcessed;
    }
    public void displayStatistics() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(" Статистика модуля: " + moduleName);
        System.out.println("Всего обработано событий лайков: " + totalLikesProcessed);
        System.out.println("=".repeat(50));
    }
}
