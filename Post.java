package org.example;

import org.example.Observer;
import org.example.Subject;
import java.util.ArrayList;
import java.util.List;
public class Post implements Subject {
    private final String postId;
    private final String authorName;
    private final String content;
    private int likeCount;
    private final List<Observer> observers;

    public Post(String postId, String authorName, String content) {
        this.postId = postId;
        this.authorName = authorName;
        this.content = content;
        this.likeCount = 0;
        this.observers = new ArrayList<>();
    }

    @Override
    public void attach(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            System.out.println("✓ Подписан новый наблюдатель на пост: " + postId);
        }
    }

    @Override
    public void detach(Observer observer) {
        if (observers.remove(observer)) {
            System.out.println("✗ Наблюдатель отписан от поста: " + postId);
        }
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(postId, likeCount, authorName);
        }
    }

    public void like() {
        likeCount++;
        System.out.println("\n👍 Новый лайк! Пост: " + postId +
                " | Всего лайков: " + likeCount);
        notifyObservers();
    }


    public void unlike() {
        if (likeCount > 0) {
            likeCount--;
            System.out.println("\nЛайк убран! Пост: " + postId +
                    " | Всего лайков: " + likeCount);
            notifyObservers();
        }
    }
    public String getPostId() {
        return postId;
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getContent() {
        return content;
    }

    public int getLikeCount() {
        return likeCount;
    }

    public int getObserverCount() {
        return observers.size();
    }
    @Override
    public String toString() {
        return String.format("Post[id=%s, author=%s, likes=%d, content='%s']",
                postId, authorName, likeCount, content);
    }
}
