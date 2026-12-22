package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.j2objc.annotations.ReflectionSupport;
import j$.util.function.DoubleUnaryOperator$CC;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleUnaryOperator;

/* JADX INFO: loaded from: classes5.dex */
@ReflectionSupport(ReflectionSupport.Level.FULL)
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public class AtomicDouble extends Number implements Serializable {
    private static final long serialVersionUID = 0;
    private static final AtomicLongFieldUpdater<AtomicDouble> updater = AtomicLongFieldUpdater.newUpdater(AtomicDouble.class, "value");
    private volatile transient long value;

    public AtomicDouble(double d10) {
        this.value = Double.doubleToRawLongBits(d10);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        set(objectInputStream.readDouble());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeDouble(get());
    }

    @CanIgnoreReturnValue
    public final double accumulateAndGet(final double d10, final DoubleBinaryOperator doubleBinaryOperator) {
        Preconditions.checkNotNull(doubleBinaryOperator);
        return updateAndGet(new DoubleUnaryOperator() { // from class: com.google.common.util.concurrent.f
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
    public final double addAndGet(double d10) {
        return accumulateAndGet(d10, new d());
    }

    public final boolean compareAndSet(double d10, double d11) {
        return updater.compareAndSet(this, Double.doubleToRawLongBits(d10), Double.doubleToRawLongBits(d11));
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return get();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) get();
    }

    public final double get() {
        return Double.longBitsToDouble(this.value);
    }

    @CanIgnoreReturnValue
    public final double getAndAccumulate(final double d10, final DoubleBinaryOperator doubleBinaryOperator) {
        Preconditions.checkNotNull(doubleBinaryOperator);
        return getAndUpdate(new DoubleUnaryOperator() { // from class: com.google.common.util.concurrent.e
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
    public final double getAndAdd(double d10) {
        return getAndAccumulate(d10, new d());
    }

    public final double getAndSet(double d10) {
        return Double.longBitsToDouble(updater.getAndSet(this, Double.doubleToRawLongBits(d10)));
    }

    @CanIgnoreReturnValue
    public final double getAndUpdate(DoubleUnaryOperator doubleUnaryOperator) {
        long j10;
        double dLongBitsToDouble;
        do {
            j10 = this.value;
            dLongBitsToDouble = Double.longBitsToDouble(j10);
        } while (!updater.compareAndSet(this, j10, Double.doubleToRawLongBits(doubleUnaryOperator.applyAsDouble(dLongBitsToDouble))));
        return dLongBitsToDouble;
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) get();
    }

    public final void lazySet(double d10) {
        updater.lazySet(this, Double.doubleToRawLongBits(d10));
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) get();
    }

    public final void set(double d10) {
        this.value = Double.doubleToRawLongBits(d10);
    }

    public String toString() {
        return Double.toString(get());
    }

    @CanIgnoreReturnValue
    public final double updateAndGet(DoubleUnaryOperator doubleUnaryOperator) {
        long j10;
        double dApplyAsDouble;
        do {
            j10 = this.value;
            dApplyAsDouble = doubleUnaryOperator.applyAsDouble(Double.longBitsToDouble(j10));
        } while (!updater.compareAndSet(this, j10, Double.doubleToRawLongBits(dApplyAsDouble)));
        return dApplyAsDouble;
    }

    public final boolean weakCompareAndSet(double d10, double d11) {
        return updater.weakCompareAndSet(this, Double.doubleToRawLongBits(d10), Double.doubleToRawLongBits(d11));
    }

    public AtomicDouble() {
    }
}
