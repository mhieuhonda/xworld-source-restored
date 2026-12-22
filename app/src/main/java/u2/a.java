package u2;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final int FALLBACK_RULE_AUTO = 1;
    public static final int FALLBACK_RULE_NONE = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46643b;
    public static final a RATIO_4_3_FALLBACK_AUTO_STRATEGY = new a(0, 1);
    public static final a RATIO_16_9_FALLBACK_AUTO_STRATEGY = new a(1, 1);

    public a(int i10, int i11) {
        this.f46642a = i10;
        this.f46643b = i11;
    }

    public int getFallbackRule() {
        return this.f46643b;
    }

    public int getPreferredAspectRatio() {
        return this.f46642a;
    }
}
