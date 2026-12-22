package j$.util.function;

import j$.util.Objects;
import java.util.function.LongUnaryOperator;

/* JADX INFO: renamed from: j$.util.function.LongUnaryOperator$-CC, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LongUnaryOperator$CC {
    public static LongUnaryOperator $default$compose(LongUnaryOperator longUnaryOperator, LongUnaryOperator longUnaryOperator2) {
        Objects.requireNonNull(longUnaryOperator2);
        return new h(longUnaryOperator, longUnaryOperator2, 1);
    }

    public static LongUnaryOperator $default$andThen(LongUnaryOperator longUnaryOperator, LongUnaryOperator longUnaryOperator2) {
        Objects.requireNonNull(longUnaryOperator2);
        return new h(longUnaryOperator, longUnaryOperator2, 0);
    }
}
