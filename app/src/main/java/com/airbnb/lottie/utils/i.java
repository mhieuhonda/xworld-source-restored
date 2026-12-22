package com.airbnb.lottie.utils;

import androidx.core.os.v;

/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f17519a = new String[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f17520b = new long[5];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17521c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17522d = 0;

    public void beginSection(String str) {
        int i10 = this.f17521c;
        if (i10 == 5) {
            this.f17522d++;
            return;
        }
        this.f17519a[i10] = str;
        this.f17520b[i10] = System.nanoTime();
        v.beginSection(str);
        this.f17521c++;
    }

    public float endSection(String str) {
        int i10 = this.f17522d;
        if (i10 > 0) {
            this.f17522d = i10 - 1;
            return 0.0f;
        }
        int i11 = this.f17521c - 1;
        this.f17521c = i11;
        if (i11 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(this.f17519a[i11])) {
            v.endSection();
            return (System.nanoTime() - this.f17520b[this.f17521c]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + this.f17519a[this.f17521c] + v8.a.JWT_DELIMITER);
    }
}
