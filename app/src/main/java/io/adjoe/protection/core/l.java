package io.adjoe.protection.core;

import tv.danmaku.ijk.media.player.IMediaPlayer;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f27471b;

    public l(String str, String str2, int i10) {
        super("Http Error");
        this.f27470a = i10;
        this.f27471b = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "HttpStatusException{code=" + this.f27470a + ", errorBody='" + this.f27471b + '\'' + kotlinx.serialization.json.internal.b.END_OBJ + '\'' + super.toString();
    }

    public l(String str, int i10) {
        super(str);
        this.f27470a = i10;
    }

    public l(Throwable th2) {
        super("HTTP request failed", th2);
        this.f27470a = IMediaPlayer.MEDIA_INFO_BUFFERING_END;
    }
}
