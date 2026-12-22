package u2;

import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final int FALLBACK_RULE_CLOSEST_HIGHER = 2;
    public static final int FALLBACK_RULE_CLOSEST_HIGHER_THEN_LOWER = 1;
    public static final int FALLBACK_RULE_CLOSEST_LOWER = 4;
    public static final int FALLBACK_RULE_CLOSEST_LOWER_THEN_HIGHER = 3;
    public static final int FALLBACK_RULE_NONE = 0;
    public static final d HIGHEST_AVAILABLE_STRATEGY = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Size f46652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f46653b;

    public d() {
        this.f46652a = null;
        this.f46653b = 0;
    }

    public Size getBoundSize() {
        return this.f46652a;
    }

    public int getFallbackRule() {
        return this.f46653b;
    }

    public d(Size size, int i10) {
        this.f46652a = size;
        this.f46653b = i10;
    }
}
