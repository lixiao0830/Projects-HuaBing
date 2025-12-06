package com.hypaintbrush.app.objectbox;

import java.io.Serializable;

import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;

@Entity
public class AdvertDataEntity implements Serializable {
    @Id
    private Long id;
    private int kaiPingNum;
    private int yuanShengNum;
    private int chaPingNum;
    private int jiLiNum;
    private int hengFuNum;
    private double kaiPingEcpm;
    private double yuanShengEcpm;
    private double chaPingEcpm;
    private double jiLiEcpm;
    private double hengFuEcpm;

    public AdvertDataEntity() {
    }

    public AdvertDataEntity(long id, int kaiPingNum, int yuanShengNum, int chaPingNum, int jiLiNum, int hengFuNum, double kaiPingEcpm, double yuanShengEcpm, double chaPingEcpm, double jiLiEcpm, double hengFuEcpm) {
        this.id = id;
        this.kaiPingNum = kaiPingNum;
        this.yuanShengNum = yuanShengNum;
        this.chaPingNum = chaPingNum;
        this.jiLiNum = jiLiNum;
        this.hengFuNum = hengFuNum;
        this.kaiPingEcpm = kaiPingEcpm;
        this.yuanShengEcpm = yuanShengEcpm;
        this.chaPingEcpm = chaPingEcpm;
        this.jiLiEcpm = jiLiEcpm;
        this.hengFuEcpm = hengFuEcpm;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getKaiPingNum() {
        return kaiPingNum;
    }

    public void setKaiPingNum(int kaiPingNum) {
        this.kaiPingNum = kaiPingNum;
    }

    public int getYuanShengNum() {
        return yuanShengNum;
    }

    public void setYuanShengNum(int yuanShengNum) {
        this.yuanShengNum = yuanShengNum;
    }

    public int getChaPingNum() {
        return chaPingNum;
    }

    public void setChaPingNum(int chaPingNum) {
        this.chaPingNum = chaPingNum;
    }

    public int getJiLiNum() {
        return jiLiNum;
    }

    public void setJiLiNum(int jiLiNum) {
        this.jiLiNum = jiLiNum;
    }

    public int getHengFuNum() {
        return hengFuNum;
    }

    public void setHengFuNum(int hengFuNum) {
        this.hengFuNum = hengFuNum;
    }

    public double getKaiPingEcpm() {
        return kaiPingEcpm;
    }

    public void setKaiPingEcpm(double kaiPingEcpm) {
        this.kaiPingEcpm = kaiPingEcpm;
    }

    public double getYuanShengEcpm() {
        return yuanShengEcpm;
    }

    public void setYuanShengEcpm(double yuanShengEcpm) {
        this.yuanShengEcpm = yuanShengEcpm;
    }

    public double getChaPingEcpm() {
        return chaPingEcpm;
    }

    public void setChaPingEcpm(double chaPingEcpm) {
        this.chaPingEcpm = chaPingEcpm;
    }

    public double getJiLiEcpm() {
        return jiLiEcpm;
    }

    public void setJiLiEcpm(double jiLiEcpm) {
        this.jiLiEcpm = jiLiEcpm;
    }

    public double getHengFuEcpm() {
        return hengFuEcpm;
    }

    public void setHengFuEcpm(double hengFuEcpm) {
        this.hengFuEcpm = hengFuEcpm;
    }
}
