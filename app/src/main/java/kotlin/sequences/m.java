package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends n implements Iterator, kotlin.coroutines.e, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f32463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f32464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlin.coroutines.e f32465d;

    public final Throwable a() {
        int i10 = this.f32462a;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f32462a);
    }

    public final Object b() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // kotlin.coroutines.e
    @NotNull
    /* JADX INFO: renamed from: getContext */
    public CoroutineContext get$context() {
        return EmptyCoroutineContext.INSTANCE;
    }

    public final kotlin.coroutines.e<Unit> getNextStep() {
        return this.f32465d;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i10 = this.f32462a;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw a();
                }
                Iterator it = this.f32464c;
                Intrinsics.checkNotNull(it);
                if (it.hasNext()) {
                    this.f32462a = 2;
                    return true;
                }
                this.f32464c = null;
            }
            this.f32462a = 5;
            kotlin.coroutines.e eVar = this.f32465d;
            Intrinsics.checkNotNull(eVar);
            this.f32465d = null;
            eVar.resumeWith(Result.m4919constructorimpl(Unit.INSTANCE));
        }
    }

    @Override // java.util.Iterator
    public Object next() throws Throwable {
        int i10 = this.f32462a;
        if (i10 == 0 || i10 == 1) {
            return b();
        }
        if (i10 == 2) {
            this.f32462a = 1;
            Iterator it = this.f32464c;
            Intrinsics.checkNotNull(it);
            return it.next();
        }
        if (i10 != 3) {
            throw a();
        }
        this.f32462a = 0;
        Object obj = this.f32463b;
        this.f32463b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.e
    public void resumeWith(@NotNull Object obj) {
        kotlin.l.throwOnFailure(obj);
        this.f32462a = 4;
    }

    public final void setNextStep(kotlin.coroutines.e<? super Unit> eVar) {
        this.f32465d = eVar;
    }

    @Override // kotlin.sequences.n
    public Object yield(Object obj, @NotNull kotlin.coroutines.e<? super Unit> eVar) {
        this.f32463b = obj;
        this.f32462a = 3;
        this.f32465d = eVar;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (coroutine_suspended == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            pb.f.probeCoroutineSuspended(eVar);
        }
        return coroutine_suspended == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? coroutine_suspended : Unit.INSTANCE;
    }

    @Override // kotlin.sequences.n
    public Object yieldAll(@NotNull Iterator<Object> it, @NotNull kotlin.coroutines.e<? super Unit> eVar) {
        if (!it.hasNext()) {
            return Unit.INSTANCE;
        }
        this.f32464c = it;
        this.f32462a = 2;
        this.f32465d = eVar;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (coroutine_suspended == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            pb.f.probeCoroutineSuspended(eVar);
        }
        return coroutine_suspended == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? coroutine_suspended : Unit.INSTANCE;
    }
}
