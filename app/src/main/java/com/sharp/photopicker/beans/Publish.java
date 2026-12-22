package com.sharp.photopicker.beans;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class Publish implements Serializable {
    private Photo photo;
    private Video video;

    public String getPath() {
        Photo photo = this.photo;
        if (photo != null) {
            return photo.getUri();
        }
        Video video = this.video;
        if (video != null) {
            return video.getPath();
        }
        return null;
    }

    public Photo getPhoto() {
        return this.photo;
    }

    public Video getVideo() {
        return this.video;
    }

    public void setPhoto(Photo photo) {
        this.photo = photo;
    }

    public void setVideo(Video video) {
        this.video = video;
    }
}
