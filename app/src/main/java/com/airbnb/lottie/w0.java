package com.airbnb.lottie;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes3.dex */
public class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f17568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f17569f;

    public w0(int i10, int i11, String str, String str2, String str3) {
        this.f17564a = i10;
        this.f17565b = i11;
        this.f17566c = str;
        this.f17567d = str2;
        this.f17568e = str3;
    }

    public w0 copyWithScale(float f10) {
        w0 w0Var = new w0((int) (this.f17564a * f10), (int) (this.f17565b * f10), this.f17566c, this.f17567d, this.f17568e);
        Bitmap bitmap = this.f17569f;
        if (bitmap != null) {
            w0Var.setBitmap(Bitmap.createScaledBitmap(bitmap, w0Var.f17564a, w0Var.f17565b, true));
        }
        return w0Var;
    }

    public Bitmap getBitmap() {
        return this.f17569f;
    }

    public String getDirName() {
        return this.f17568e;
    }

    public String getFileName() {
        return this.f17567d;
    }

    public int getHeight() {
        return this.f17565b;
    }

    public String getId() {
        return this.f17566c;
    }

    public int getWidth() {
        return this.f17564a;
    }

    public boolean hasBitmap() {
        if (this.f17569f == null) {
            return this.f17567d.startsWith("data:") && this.f17567d.indexOf("base64,") > 0;
        }
        return true;
    }

    public void setBitmap(Bitmap bitmap) {
        this.f17569f = bitmap;
    }
}
