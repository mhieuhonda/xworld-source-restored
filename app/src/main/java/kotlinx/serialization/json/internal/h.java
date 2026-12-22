package kotlinx.serialization.json.internal;

import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f32717a;

    static {
        Object objM4919constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            Intrinsics.checkNotNullExpressionValue(property, "getProperty(...)");
            objM4919constructorimpl = Result.m4919constructorimpl(kotlin.text.y.toIntOrNull(property));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4919constructorimpl = Result.m4919constructorimpl(kotlin.l.createFailure(th2));
        }
        if (Result.m4925isFailureimpl(objM4919constructorimpl)) {
            objM4919constructorimpl = null;
        }
        Integer num = (Integer) objM4919constructorimpl;
        f32717a = num != null ? num.intValue() : 2097152;
    }
}
