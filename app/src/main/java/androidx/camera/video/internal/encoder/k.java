package androidx.camera.video.internal.encoder;

import android.media.MediaCodec;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class k implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f3872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaCodec.BufferInfo f3873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ByteBuffer f3875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ListenableFuture f3876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CallbackToFutureAdapter.a f3877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f3878g = new AtomicBoolean(false);

    public k(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        this.f3872a = (MediaCodec) androidx.core.util.i.checkNotNull(mediaCodec);
        this.f3874c = i10;
        this.f3875d = mediaCodec.getOutputBuffer(i10);
        this.f3873b = (MediaCodec.BufferInfo) androidx.core.util.i.checkNotNull(bufferInfo);
        final AtomicReference atomicReference = new AtomicReference();
        this.f3876e = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.video.internal.encoder.j
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return k.a(atomicReference, aVar);
            }
        });
        this.f3877f = (CallbackToFutureAdapter.a) androidx.core.util.i.checkNotNull((CallbackToFutureAdapter.a) atomicReference.get());
    }

    public static /* synthetic */ Object a(AtomicReference atomicReference, CallbackToFutureAdapter.a aVar) {
        atomicReference.set(aVar);
        return "Data closed";
    }

    @Override // androidx.camera.video.internal.encoder.i, java.lang.AutoCloseable
    public void close() {
        if (this.f3878g.getAndSet(true)) {
            return;
        }
        try {
            this.f3872a.releaseOutputBuffer(this.f3874c, false);
            this.f3877f.set(null);
        } catch (IllegalStateException e10) {
            this.f3877f.setException(e10);
        }
    }

    public final void d() {
        if (this.f3878g.get()) {
            throw new IllegalStateException("encoded data is closed.");
        }
    }

    @Override // androidx.camera.video.internal.encoder.i
    public MediaCodec.BufferInfo getBufferInfo() {
        return this.f3873b;
    }

    @Override // androidx.camera.video.internal.encoder.i
    public ByteBuffer getByteBuffer() {
        d();
        this.f3875d.position(this.f3873b.offset);
        ByteBuffer byteBuffer = this.f3875d;
        MediaCodec.BufferInfo bufferInfo = this.f3873b;
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        return this.f3875d;
    }

    @Override // androidx.camera.video.internal.encoder.i
    public ListenableFuture<Void> getClosedFuture() {
        return n2.n.nonCancellationPropagating(this.f3876e);
    }

    @Override // androidx.camera.video.internal.encoder.i
    public long getPresentationTimeUs() {
        return this.f3873b.presentationTimeUs;
    }

    @Override // androidx.camera.video.internal.encoder.i
    public boolean isKeyFrame() {
        return (this.f3873b.flags & 1) != 0;
    }

    @Override // androidx.camera.video.internal.encoder.i
    public long size() {
        return this.f3873b.size;
    }
}
