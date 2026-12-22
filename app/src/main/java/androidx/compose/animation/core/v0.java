package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes.dex */
public abstract class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f4525a = Float.MAX_VALUE;

    public static final long Motion(float f10, float f11) {
        return p0.m255constructorimpl((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }

    public static final float getUNSET() {
        return f4525a;
    }
}
