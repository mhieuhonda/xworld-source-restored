package j$.util.stream;

import j$.util.Spliterator;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final class z4 extends A4 implements Consumer {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Predicate f29634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f29635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f29636g;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(Spliterator spliterator, Predicate predicate, int i10) {
        super(spliterator);
        this.f29636g = i10;
        this.f29634e = predicate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(Spliterator spliterator, z4 z4Var, int i10) {
        super(spliterator, z4Var);
        this.f29636g = i10;
        this.f29634e = z4Var.f29634e;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f29210d = (this.f29210d + 1) & 63;
        this.f29635f = obj;
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        boolean zTryAdvance;
        boolean zTest;
        switch (this.f29636g) {
            case 0:
                boolean z10 = this.f29209c;
                Spliterator spliterator = this.f29207a;
                if (z10) {
                    boolean z11 = false;
                    this.f29209c = false;
                    while (true) {
                        zTryAdvance = spliterator.tryAdvance(this);
                        if (zTryAdvance && a() && this.f29634e.test(this.f29635f)) {
                            z11 = true;
                        }
                    }
                    if (!zTryAdvance) {
                        return zTryAdvance;
                    }
                    if (z11) {
                        this.f29208b.set(true);
                    }
                    consumer.accept(this.f29635f);
                    return zTryAdvance;
                }
                return spliterator.tryAdvance(consumer);
            default:
                if (this.f29209c && a() && this.f29207a.tryAdvance(this)) {
                    zTest = this.f29634e.test(this.f29635f);
                    if (zTest) {
                        consumer.accept(this.f29635f);
                        return true;
                    }
                } else {
                    zTest = true;
                }
                this.f29209c = false;
                if (!zTest) {
                    this.f29208b.set(true);
                }
                return false;
        }
    }

    @Override // j$.util.stream.A4, j$.util.Spliterator
    public Spliterator trySplit() {
        switch (this.f29636g) {
            case 1:
                if (!this.f29208b.get()) {
                    break;
                }
                break;
        }
        return super.trySplit();
    }

    @Override // j$.util.stream.A4
    public final Spliterator b(Spliterator spliterator) {
        switch (this.f29636g) {
            case 0:
                return new z4(spliterator, this, 0);
            default:
                return new z4(spliterator, this, 1);
        }
    }
}
