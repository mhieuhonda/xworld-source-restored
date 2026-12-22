package androidx.camera.video.internal.audio;

import android.annotation.SuppressLint;
import androidx.camera.core.e2;
import androidx.camera.video.internal.audio.AudioStream;
import java.nio.ByteBuffer;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class d0 implements AudioStream {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AudioStream f3653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3655i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3656j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3658l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f3647a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f3648b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Queue f3649c = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f3650d = androidx.camera.core.impl.utils.executor.c.newSequentialExecutor(androidx.camera.core.impl.utils.executor.c.audioExecutor());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f3651e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f3652f = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicBoolean f3657k = new AtomicBoolean(false);

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ByteBuffer f3661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f3662d;

        public a(ByteBuffer byteBuffer, AudioStream.b bVar, int i10, int i11) {
            byteBuffer.rewind();
            int iLimit = byteBuffer.limit() - byteBuffer.position();
            if (iLimit == bVar.getSizeInBytes()) {
                this.f3659a = i10;
                this.f3660b = i11;
                this.f3661c = byteBuffer;
                this.f3662d = bVar.getTimestampNs();
                return;
            }
            throw new IllegalStateException("Byte buffer size is not match with packet info: " + iLimit + " != " + bVar.getSizeInBytes());
        }

        public int getRemainingBufferSizeInBytes() {
            return this.f3661c.remaining();
        }

        public AudioStream.b read(ByteBuffer byteBuffer) {
            int iRemaining;
            long j10 = this.f3662d;
            int iPosition = this.f3661c.position();
            int iPosition2 = byteBuffer.position();
            if (this.f3661c.remaining() > byteBuffer.remaining()) {
                iRemaining = byteBuffer.remaining();
                this.f3662d += u.frameCountToDurationNs(u.sizeToFrameCount(iRemaining, this.f3659a), this.f3660b);
                ByteBuffer byteBufferDuplicate = this.f3661c.duplicate();
                byteBufferDuplicate.position(iPosition).limit(iPosition + iRemaining);
                byteBuffer.put(byteBufferDuplicate).limit(iPosition2 + iRemaining).position(iPosition2);
            } else {
                iRemaining = this.f3661c.remaining();
                byteBuffer.put(this.f3661c).limit(iPosition2 + iRemaining).position(iPosition2);
            }
            this.f3661c.position(iPosition + iRemaining);
            return AudioStream.b.of(iRemaining, j10);
        }
    }

    public d0(AudioStream audioStream, androidx.camera.video.internal.audio.a aVar) {
        this.f3653g = audioStream;
        int bytesPerFrame = aVar.getBytesPerFrame();
        this.f3654h = bytesPerFrame;
        int captureSampleRate = aVar.getCaptureSampleRate();
        this.f3655i = captureSampleRate;
        androidx.core.util.i.checkArgument(((long) bytesPerFrame) > 0, "mBytesPerFrame must be greater than 0.");
        androidx.core.util.i.checkArgument(((long) captureSampleRate) > 0, "mSampleRate must be greater than 0.");
        this.f3656j = 500;
        this.f3658l = bytesPerFrame * 1024;
    }

    public static /* synthetic */ void a(d0 d0Var) {
        d0Var.f3657k.set(false);
        d0Var.f3653g.stop();
        synchronized (d0Var.f3651e) {
            d0Var.f3652f = null;
            d0Var.f3649c.clear();
        }
    }

    public static /* synthetic */ void b(d0 d0Var) {
        d0Var.getClass();
        try {
            d0Var.f3653g.start();
            d0Var.j();
        } catch (AudioStream.AudioStreamException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static /* synthetic */ void c(d0 d0Var) {
        d0Var.f3657k.set(false);
        d0Var.f3653g.release();
        synchronized (d0Var.f3651e) {
            d0Var.f3652f = null;
            d0Var.f3649c.clear();
        }
    }

    private void g() {
        androidx.core.util.i.checkState(!this.f3648b.get(), "AudioStream has been released.");
    }

    private void h() {
        androidx.core.util.i.checkState(this.f3647a.get(), "AudioStream has not been started.");
    }

    public final void i() {
        if (this.f3657k.get()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f3658l);
            a aVar = new a(byteBufferAllocateDirect, this.f3653g.read(byteBufferAllocateDirect), this.f3654h, this.f3655i);
            int i10 = this.f3656j;
            synchronized (this.f3651e) {
                try {
                    this.f3649c.offer(aVar);
                    while (this.f3649c.size() > i10) {
                        this.f3649c.poll();
                        e2.w("BufferedAudioStream", "Drop audio data due to full of queue.");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f3657k.get()) {
                this.f3650d.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f3644a.i();
                    }
                });
            }
        }
    }

    public final void j() {
        if (this.f3657k.getAndSet(true)) {
            return;
        }
        i();
    }

    public final void k(int i10) {
        int i11 = this.f3658l;
        if (i11 == i10) {
            return;
        }
        int i12 = this.f3654h;
        this.f3658l = (i10 / i12) * i12;
        e2.d("BufferedAudioStream", "Update buffer size from " + i11 + " to " + this.f3658l);
    }

    public final void l(final int i10) {
        this.f3650d.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f3637a.k(i10);
            }
        });
    }

    @Override // androidx.camera.video.internal.audio.AudioStream
    @SuppressLint({"BanThreadSleep"})
    public AudioStream.b read(ByteBuffer byteBuffer) {
        boolean z10;
        g();
        h();
        l(byteBuffer.remaining());
        AudioStream.b bVarOf = AudioStream.b.of(0, 0L);
        do {
            synchronized (this.f3651e) {
                try {
                    a aVar = this.f3652f;
                    this.f3652f = null;
                    if (aVar == null) {
                        aVar = (a) this.f3649c.poll();
                    }
                    if (aVar != null) {
                        bVarOf = aVar.read(byteBuffer);
                        if (aVar.getRemainingBufferSizeInBytes() > 0) {
                            this.f3652f = aVar;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            z10 = bVarOf.getSizeInBytes() <= 0 && this.f3647a.get() && !this.f3648b.get();
            if (z10) {
                try {
                    Thread.sleep(1L);
                } catch (InterruptedException e10) {
                    e2.w("BufferedAudioStream", "Interruption while waiting for audio data", e10);
                    return bVarOf;
                }
            }
        } while (z10);
        return bVarOf;
    }

    @Override // androidx.camera.video.internal.audio.AudioStream
    public void release() {
        if (this.f3648b.getAndSet(true)) {
            return;
        }
        this.f3650d.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.b0
            @Override // java.lang.Runnable
            public final void run() {
                d0.c(this.f3641a);
            }
        });
    }

    @Override // androidx.camera.video.internal.audio.AudioStream
    public void setCallback(final AudioStream.a aVar, final Executor executor) {
        boolean z10 = true;
        androidx.core.util.i.checkState(!this.f3647a.get(), "AudioStream can not be started when setCallback.");
        g();
        if (aVar != null && executor == null) {
            z10 = false;
        }
        androidx.core.util.i.checkArgument(z10, "executor can't be null with non-null callback.");
        this.f3650d.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f3717a.f3653g.setCallback(aVar, executor);
            }
        });
    }

    @Override // androidx.camera.video.internal.audio.AudioStream
    public void start() throws IllegalStateException, AudioStream.AudioStreamException {
        g();
        if (this.f3647a.getAndSet(true)) {
            return;
        }
        FutureTask futureTask = new FutureTask(new Runnable() { // from class: androidx.camera.video.internal.audio.z
            @Override // java.lang.Runnable
            public final void run() {
                d0.b(this.f3720a);
            }
        }, null);
        this.f3650d.execute(futureTask);
        try {
            futureTask.get();
        } catch (InterruptedException | ExecutionException e10) {
            this.f3647a.set(false);
            throw new AudioStream.AudioStreamException(e10);
        }
    }

    @Override // androidx.camera.video.internal.audio.AudioStream
    public void stop() throws IllegalStateException {
        g();
        if (this.f3647a.getAndSet(false)) {
            this.f3650d.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.x
                @Override // java.lang.Runnable
                public final void run() {
                    d0.a(this.f3716a);
                }
            });
        }
    }
}
