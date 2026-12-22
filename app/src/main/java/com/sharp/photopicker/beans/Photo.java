package com.sharp.photopicker.beans;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class Photo implements Serializable {
    private long duration;
    private int height;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private long f21874id;
    private boolean isCamera;
    private long length;
    private String mimeType;
    private long modifiedDate;
    private String uri;
    private int width;

    public Photo(String str) {
        this.uri = str;
    }

    public long getDuration() {
        return this.duration;
    }

    public int getHeight() {
        return this.height;
    }

    public long getId() {
        return this.f21874id;
    }

    public long getLength() {
        return this.length;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public long getModifiedDate() {
        return this.modifiedDate;
    }

    public String getUri() {
        return this.uri;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isCamera() {
        return this.isCamera;
    }

    public void setDuration(long j10) {
        this.duration = j10;
    }

    public void setHeight(int i10) {
        this.height = i10;
    }

    public void setId(long j10) {
        this.f21874id = j10;
    }

    public void setIsCamera(boolean z10) {
        this.isCamera = z10;
    }

    public void setLength(long j10) {
        this.length = j10;
    }

    public void setMimeType(String str) {
        this.mimeType = str;
    }

    public void setModifiedDate(long j10) {
        this.modifiedDate = j10;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    public void setWidth(int i10) {
        this.width = i10;
    }
}
