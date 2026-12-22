package mh;

import org.bouncycastle.crypto.f;

/* JADX INFO: loaded from: classes7.dex */
public class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33180c;
    public static final b falcon_512 = new b("falcon-512", 9, 40);
    public static final b falcon_1024 = new b("falcon-1024", 10, 40);

    public b(String str, int i10, int i11) {
        if (i10 < 1 || i10 > 10) {
            throw new IllegalArgumentException("Log N degree should be between 1 and 10");
        }
        this.f33178a = str;
        this.f33179b = i10;
        this.f33180c = i11;
    }

    public int getLogN() {
        return this.f33179b;
    }

    public String getName() {
        return this.f33178a;
    }
}
