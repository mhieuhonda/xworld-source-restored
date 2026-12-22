package net.mikaelzero.mojito.view.sketch.core.request;

import androidx.annotation.NonNull;
import od.c;

/* JADX INFO: loaded from: classes7.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c.b f33685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f33686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageFrom f33687c;

    public l(@NonNull c.b bVar, @NonNull ImageFrom imageFrom) {
        this.f33685a = bVar;
        this.f33687c = imageFrom;
    }

    public c.b getDiskCacheEntry() {
        return this.f33685a;
    }

    public byte[] getImageData() {
        return this.f33686b;
    }

    @NonNull
    public ImageFrom getImageFrom() {
        return this.f33687c;
    }

    public boolean hasData() {
        if (this.f33685a != null) {
            return true;
        }
        byte[] bArr = this.f33686b;
        return bArr != null && bArr.length > 0;
    }

    public l(@NonNull byte[] bArr, @NonNull ImageFrom imageFrom) {
        this.f33686b = bArr;
        this.f33687c = imageFrom;
    }
}
