package com.sharp.photopicker.beans;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class Video implements Serializable {
    private int duration;
    private int height;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private long f21875id;
    private boolean isCamera;
    private String path;
    private int width;

    public Video(String str) {
        this.path = str;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getHeight() {
        return this.height;
    }

    public long getId() {
        return this.f21875id;
    }

    public String getPath() {
        return this.path;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isCamera() {
        return this.isCamera;
    }

    public void setDuration(int i10) {
        this.duration = i10;
    }

    public void setHeight(int i10) {
        this.height = i10;
    }

    public void setId(long j10) {
        this.f21875id = j10;
    }

    public void setIsCamera(boolean z10) {
        this.isCamera = z10;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setWidth(int i10) {
        this.width = i10;
    }

    public Video(long j10, String str, int i10, int i11, int i12) {
        this.f21875id = j10;
        this.path = str;
        this.width = i10;
        this.height = i11;
        this.duration = i12;
    }
}
