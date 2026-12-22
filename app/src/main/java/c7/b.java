package c7;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f16476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Typeface f16477e;

    public b(String str, String str2, String str3, float f10) {
        this.f16473a = str;
        this.f16474b = str2;
        this.f16475c = str3;
        this.f16476d = f10;
    }

    public String getFamily() {
        return this.f16473a;
    }

    public String getName() {
        return this.f16474b;
    }

    public String getStyle() {
        return this.f16475c;
    }

    public Typeface getTypeface() {
        return this.f16477e;
    }

    public void setTypeface(Typeface typeface) {
        this.f16477e = typeface;
    }
}
