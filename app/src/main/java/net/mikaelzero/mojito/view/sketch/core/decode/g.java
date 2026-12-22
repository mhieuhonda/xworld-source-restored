package net.mikaelzero.mojito.view.sketch.core.decode;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f33588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33589d;

    public g(@NonNull String str, int i10, int i11, int i12) {
        this.f33588c = str;
        this.f33586a = i10;
        this.f33587b = i11;
        this.f33589d = i12;
    }

    public void a(int i10, int i11) {
        this.f33586a = i10;
        this.f33587b = i11;
    }

    public int getExifOrientation() {
        return this.f33589d;
    }

    public int getHeight() {
        return this.f33587b;
    }

    @NonNull
    public String getMimeType() {
        return this.f33588c;
    }

    public int getWidth() {
        return this.f33586a;
    }
}
