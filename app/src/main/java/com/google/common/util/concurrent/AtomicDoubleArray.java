package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.ImmutableLongArray;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import j$.util.function.DoubleUnaryOperator$CC;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleUnaryOperator;
import okhttp3.internal.url._UrlKt;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public class AtomicDoubleArray implements Serializable {
    private static final long serialVersionUID = 0;
    private transient AtomicLongArray longs;

    public AtomicDoubleArray(int i10) {
        this.longs = new AtomicLongArray(i10);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        ImmutableLongArray.Builder builder = ImmutableLongArray.builder();
        for (int i11 = 0; i11 < i10; i11++) {
            builder.add(Double.doubleToRawLongBits(objectInputStream.readDouble()));
        }
        this.longs = new AtomicLongArray(builder.build().toArray());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        int length = length();
        objectOutputStream.writeInt(length);
        for (int i10 = 0; i10 < length; i10++) {
            objectOutputStream.writeDouble(get(i10));
        }
    }

    @CanIgnoreReturnValue
    public final double accumulateAndGet(int i10, final double d10, final DoubleBinaryOperator doubleBinaryOperator) {
        Preconditions.checkNotNull(doubleBinaryOperator);
        return updateAndGet(i10, new DoubleUnaryOperator() { // from class: com.google.common.util.concurrent.g
            public /* synthetic */ DoubleUnaryOperator andThen(DoubleUnaryOperator doubleUnaryOperator) {
                return DoubleUnaryOperator$CC.$default$andThen(this, doubleUnaryOperator);
            }

            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d11) {
                return doubleBinaryOperator.applyAsDouble(d11, d10);
            }

            public /* synthetic */ DoubleUnaryOperator compose(DoubleUnaryOperator doubleUnaryOperator) {
                return DoubleUnaryOperator$CC.$default$compose(this, doubleUnaryOperator);
            }
        });
    }

    @CanIgnoreReturnValue
    public double addAndGet(int i10, double d10) {
        return accumulateAndGet(i10, d10, new d());
    }

    public final boolean compareAndSet(int i10, double d10, double d11) {
        return this.longs.compareAndSet(i10, Double.doubleToRawLongBits(d10), Double.doubleToRawLongBits(d11));
    }

    public final double get(int i10) {
        return Double.longBitsToDouble(this.longs.get(i10));
    }

    @CanIgnoreReturnValue
    public final double getAndAccumulate(int i10, final double d10, final DoubleBinaryOperator doubleBinaryOperator) {
        Preconditions.checkNotNull(doubleBinaryOperator);
        return getAndUpdate(i10, new DoubleUnaryOperator() { // from class: com.google.common.util.concurrent.h
            public /* synthetic */ DoubleUnaryOperator andThen(DoubleUnaryOperator doubleUnaryOperator) {
                return DoubleUnaryOperator$CC.$default$andThen(this, doubleUnaryOperator);
            }

            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d11) {
                return doubleBinaryOperator.applyAsDouble(d11, d10);
            }

            public /* synthetic */ DoubleUnaryOperator compose(DoubleUnaryOperator doubleUnaryOperator) {
                return DoubleUnaryOperator$CC.$default$compose(this, doubleUnaryOperator);
            }
        });
    }

    @CanIgnoreReturnValue
    public final double getAndAdd(int i10, double d10) {
        return getAndAccumulate(i10, d10, new d());
    }

    public final double getAndSet(int i10, double d10) {
        return Double.longBitsToDouble(this.longs.getAndSet(i10, Double.doubleToRawLongBits(d10)));
    }

    @CanIgnoreReturnValue
    public final double getAndUpdate(int i10, DoubleUnaryOperator doubleUnaryOperator) {
        while (true) {
            long j10 = this.longs.get(i10);
            double dLongBitsToDouble = Double.longBitsToDouble(j10);
            int i11 = i10;
            if (this.longs.compareAndSet(i11, j10, Double.doubleToRawLongBits(doubleUnaryOperator.applyAsDouble(dLongBitsToDouble)))) {
                return dLongBitsToDouble;
            }
            i10 = i11;
        }
    }

    public final void lazySet(int i10, double d10) {
        this.longs.lazySet(i10, Double.doubleToRawLongBits(d10));
    }

    public final int length() {
        return this.longs.length();
    }

    public final void set(int i10, double d10) {
        this.longs.set(i10, Double.doubleToRawLongBits(d10));
    }

    public String toString() {
        int length = length();
        int i10 = length - 1;
        if (i10 == -1) {
            return _UrlKt.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb2 = new StringBuilder(length * 19);
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_LIST);
        int i11 = 0;
        while (true) {
            sb2.append(Double.longBitsToDouble(this.longs.get(i11)));
            if (i11 == i10) {
                sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
                return sb2.toString();
            }
            sb2.append(kotlinx.serialization.json.internal.b.COMMA);
            sb2.append(org.apache.http.message.r.SP);
            i11++;
        }
    }

    @CanIgnoreReturnValue
    public final double updateAndGet(int i10, DoubleUnaryOperator doubleUnaryOperator) {
        while (true) {
            long j10 = this.longs.get(i10);
            double dApplyAsDouble = doubleUnaryOperator.applyAsDouble(Double.longBitsToDouble(j10));
            int i11 = i10;
            if (this.longs.compareAndSet(i11, j10, Double.doubleToRawLongBits(dApplyAsDouble))) {
                return dApplyAsDouble;
            }
            i10 = i11;
        }
    }

    public final boolean weakCompareAndSet(int i10, double d10, double d11) {
        return this.longs.weakCompareAndSet(i10, Double.doubleToRawLongBits(d10), Double.doubleToRawLongBits(d11));
    }

    public AtomicDoubleArray(double[] dArr) {
        int length = dArr.length;
        long[] jArr = new long[length];
        for (int i10 = 0; i10 < length; i10++) {
            jArr[i10] = Double.doubleToRawLongBits(dArr[i10]);
        }
        this.longs = new AtomicLongArray(jArr);
    }
}
