package androidx.camera.video.internal.audio;

import androidx.camera.core.e2;
import androidx.camera.video.internal.audio.AudioStream;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class f0 implements AudioStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f3667a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f3668b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f3671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f3672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AudioStream.a f3673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Executor f3674h;

    public f0(a aVar) {
        this.f3669c = aVar.getBytesPerFrame();
        this.f3670d = aVar.getCaptureSampleRate();
    }

    public static void b(long j10) {
        long jE = j10 - e();
        if (jE > 0) {
            try {
                Thread.sleep(TimeUnit.NANOSECONDS.toMillis(jE));
            } catch (InterruptedException e10) {
                e2.w("SilentAudioStream", "Ignore interruption", e10);
            }
        }
    }

    private void c() {
        androidx.core.util.i.checkState(!this.f3668b.get(), "AudioStream has been released.");
    }

    private void d() {
        androidx.core.util.i.checkState(this.f3667a.get(), "AudioStream has not been started.");
    }

    public static long e() {
        return System.nanoTime();
    }

    public final void f() {
        final AudioStream.a aVar = this.f3673g;
        Executor executor = this.f3674h;
        if (aVar == null || executor == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.e0
            @Override // java.lang.Runnable
            public final void run() {
                aVar.onSilenceStateChanged(true);
            }
        });
    }

    public final void g(ByteBuffer byteBuffer, int i10) {
        androidx.core.util.i.checkState(i10 <= byteBuffer.remaining());
        byte[] bArr = this.f3671e;
        if (bArr == null || bArr.length < i10) {
            this.f3671e = new byte[i10];
        }
        int iPosition = byteBuffer.position();
        byteBuffer.put(this.f3671e, 0, i10).limit(i10 + iPosition).position(iPosition);
    }

    @Override // androidx.camera.video.internal.audio.AudioStream
    public AudioStream.b read(ByteBuffer byteBuffer) {
        c();
        d();
        long jSizeToFrameCount = u.sizeToFrameCount(byteBuffer.remaining(), this.f3669c);
        int iFrameCountToSize = (int) u.frameCountToSize(jSizeToFrameCount, this.f3669c);
        if (iFrameCountToSize <= 0) {
            return AudioStream.b.of(0, this.f3672f);
        }
        long jFrameCountToDurationNs = this.f3672f + u.frameCountToDurationNs(jSizeToFrameCount, this.f3670d);
        b(jFrameCountToDurationNs);
        g(byteBuffer, iFrameCountToSize);
        AudioStream.b bVarOf = AudioStream.b.of(iFrameCountToSize, this.f3672f);
        this.f3672f = jFrameCountToDurationNs;
        return bVarOf;
    }

    @Override // androidx.camera.video.internal.audio.AudioStream
    public void release() {
        this.f3668b.getAndSet(true);
    }

    @Override // androidx.camera.video.internal.audio.AudioStream
    public void setCallback(AudioStream.a aVar, Executor executor) {
        boolean z10 = true;
        androidx.core.util.i.checkState(!this.f3667a.get(), "AudioStream can not be started when setCallback.");
        c();
        if (aVar != null && executor == null) {
            z10 = false;
        }
        androidx.core.util.i.checkArgument(z10, "executor can't be null with non-null callback.");
        this.f3673g = aVar;
        this.f3674h = executor;
    }

    @Override // androidx.camera.video.internal.audio.AudioStream
    public void start() {
        c();
        if (this.f3667a.getAndSet(true)) {
            return;
        }
        this.f3672f = e();
        f();
    }

    @Override // androidx.camera.video.internal.audio.AudioStream
    public void stop() {
        c();
        this.f3667a.set(false);
    }
}
