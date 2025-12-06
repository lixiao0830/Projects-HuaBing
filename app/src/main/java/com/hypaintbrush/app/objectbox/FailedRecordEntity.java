package com.hypaintbrush.app.objectbox;

import java.io.Serializable;

import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;


@Entity
public class FailedRecordEntity implements Serializable {
    @Id
    private Long id;
    private String title;

    private long time;

    public FailedRecordEntity() {
    }

    public FailedRecordEntity(String title, long time) {
        this.title = title;
        this.time = time;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }
}
