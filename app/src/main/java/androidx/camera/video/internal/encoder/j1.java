package androidx.camera.video.internal.encoder;

import android.media.MediaCodec;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class j1 implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f3864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ByteBuffer f3866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ListenableFuture f3867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CallbackToFutureAdapter.a f3868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f3869f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f3870g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3871h = false;

    public j1(MediaCodec mediaCodec, int i10) {
        this.f3864a = (MediaCodec) androidx.core.util.i.checkNotNull(mediaCodec);
        this.f3865b = androidx.core.util.i.checkArgumentNonnegative(i10);
        this.f3866c = mediaCodec.getInputBuffer(i10);
        final AtomicReference atomicReference = new AtomicReference();
        this.f3867d = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.video.internal.encoder.i1
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return j1.a(atomicReference, aVar);
            }
        });
        this.f3868e = (CallbackToFutureAdapter.a) androidx.core.util.i.checkNotNull((CallbackToFutureAdapter.a) atomicReference.get());
    }

    public static /* synthetic */ Object a(AtomicReference atomicReference, CallbackToFutureAdapter.a aVar) {
        atomicReference.set(aVar);
        return "Terminate InputBuffer";
    }

    public final void b() {
        if (this.f3869f.get()) {
            throw new IllegalStateException("The buffer is submitted or canceled.");
        }
    }

    @Override // androidx.camera.video.internal.encoder.h1
    public boolean cancel() {
        if (this.f3869f.getAndSet(true)) {
            return false;
        }
        try {
            this.f3864a.queueInputBuffer(this.f3865b, 0, 0, 0L, 0);
            this.f3868e.set(null);
        } catch (IllegalStateException e10) {
            this.f3868e.setException(e10);
        }
        return true;
    }

    @Override // androidx.camera.video.internal.encoder.h1
    public ByteBuffer getByteBuffer() {
        b();
        return this.f3866c;
    }

    @Override // androidx.camera.video.internal.encoder.h1
    public ListenableFuture<Void> getTerminationFuture() {
        return n2.n.nonCancellationPropagating(this.f3867d);
    }

    @Override // androidx.camera.video.internal.encoder.h1
    public void setEndOfStream(boolean z10) {
        b();
        this.f3871h = z10;
    }

    @Override // androidx.camera.video.internal.encoder.h1
    public void setPresentationTimeUs(long j10) {
        b();
        androidx.core.util.i.checkArgument(j10 >= 0);
        this.f3870g = j10;
    }

    @Override // androidx.camera.video.internal.encoder.h1
    public boolean submit() {
        if (this.f3869f.getAndSet(true)) {
            return false;
        }
        try {
            this.f3864a.queueInputBuffer(this.f3865b, this.f3866c.position(), this.f3866c.limit(), this.f3870g, this.f3871h ? 4 : 0);
            this.f3868e.set(null);
            return true;
        } catch (IllegalStateException e10) {
            this.f3868e.setException(e10);
            return false;
        }
    }
}
