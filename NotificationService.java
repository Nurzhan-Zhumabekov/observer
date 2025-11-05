package org.example;
import org.example.Observer;

public class NotificationService implements Observer {
    private final String serviceName;

    public NotificationService(String serviceName) {
        this.serviceName = serviceName;
    }

    @Override
    public void update(String postId, int likeCount, String authorName) {
        System.out.println("[" + serviceName + "] Уведомление отправлено:");
        System.out.println("Кому: " + authorName);
        System.out.println("Сообщение: Ваш пост получил новую активность!");
        System.out.println("Всего лайков: " + likeCount);
        if (likeCount % 10 == 0 && likeCount > 0) {
            System.out.println("Поздравляем! Вы достигли " + likeCount + " лайков!");
        }
    }
}
