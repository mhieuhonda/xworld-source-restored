package androidx.compose.ui.platform;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class y1 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f10099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i5 f10100c = new i5();

    public final String getName() {
        return this.f10098a;
    }

    @NotNull
    public final i5 getProperties() {
        return this.f10100c;
    }

    public final Object getValue() {
        return this.f10099b;
    }

    public final void setName(String str) {
        this.f10098a = str;
    }

    public final void setValue(Object obj) {
        this.f10099b = obj;
    }
}
