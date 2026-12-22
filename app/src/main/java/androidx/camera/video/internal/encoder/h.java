package androidx.camera.video.internal.encoder;

import android.media.MediaCodec;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f3850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaCodec.BufferInfo f3851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ListenableFuture f3852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CallbackToFutureAdapter.a f3853d;

    public h(i iVar) {
        this.f3851b = c(iVar);
        this.f3850a = b(iVar);
        final AtomicReference atomicReference = new AtomicReference();
        this.f3852c = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.video.internal.encoder.g
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return h.a(atomicReference, aVar);
            }
        });
        this.f3853d = (CallbackToFutureAdapter.a) androidx.core.util.i.checkNotNull((CallbackToFutureAdapter.a) atomicReference.get());
    }

    public static /* synthetic */ Object a(AtomicReference atomicReference, CallbackToFutureAdapter.a aVar) {
        atomicReference.set(aVar);
        return "Data closed";
    }

    public final ByteBuffer b(i iVar) {
        ByteBuffer byteBuffer = iVar.getByteBuffer();
        MediaCodec.BufferInfo bufferInfo = iVar.getBufferInfo();
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bufferInfo.size);
        byteBufferAllocate.order(byteBuffer.order());
        byteBufferAllocate.put(byteBuffer);
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    public final MediaCodec.BufferInfo c(i iVar) {
        MediaCodec.BufferInfo bufferInfo = iVar.getBufferInfo();
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
        return bufferInfo2;
    }

    @Override // androidx.camera.video.internal.encoder.i, java.lang.AutoCloseable
    public void close() {
        this.f3853d.set(null);
    }

    @Override // androidx.camera.video.internal.encoder.i
    public MediaCodec.BufferInfo getBufferInfo() {
        return this.f3851b;
    }

    @Override // androidx.camera.video.internal.encoder.i
    public ByteBuffer getByteBuffer() {
        return this.f3850a;
    }

    @Override // androidx.camera.video.internal.encoder.i
    public ListenableFuture<Void> getClosedFuture() {
        return n2.n.nonCancellationPropagating(this.f3852c);
    }

    @Override // androidx.camera.video.internal.encoder.i
    public long getPresentationTimeUs() {
        return this.f3851b.presentationTimeUs;
    }

    @Override // androidx.camera.video.internal.encoder.i
    public boolean isKeyFrame() {
        return (this.f3851b.flags & 1) != 0;
    }

    @Override // androidx.camera.video.internal.encoder.i
    public long size() {
        return this.f3851b.size;
    }
}
