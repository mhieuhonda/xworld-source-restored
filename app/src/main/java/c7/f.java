package c7;

import androidx.collection.t;

/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f16486b = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f16487a = new t(20);

    public static f getInstance() {
        return f16486b;
    }

    public void clear() {
        this.f16487a.evictAll();
    }

    public com.airbnb.lottie.h get(String str) {
        if (str == null) {
            return null;
        }
        return (com.airbnb.lottie.h) this.f16487a.get(str);
    }

    public void put(String str, com.airbnb.lottie.h hVar) {
        if (str == null) {
            return;
        }
        this.f16487a.put(str, hVar);
    }

    public void resize(int i10) {
        this.f16487a.resize(i10);
    }
}
