package androidx.camera.video.internal.audio;

import android.content.Context;
import androidx.camera.core.e2;
import androidx.camera.core.impl.y2;
import androidx.camera.video.internal.BufferProvider;
import androidx.camera.video.internal.audio.AudioStream;
import androidx.camera.video.internal.encoder.h1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class AudioSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f3610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f3611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f3612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AudioStream f3613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f0 f3614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InternalState f3616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BufferProvider.State f3617h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3618i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Executor f3619j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f3620k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public BufferProvider f3621l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public n2.c f3622m;
    public final int mAudioSource;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public y2.a f3623n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3624o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f3625p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3626q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3627r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte[] f3628s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public double f3629t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f3630u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3631v;

    public enum InternalState {
        CONFIGURED,
        STARTED,
        RELEASED
    }

    public class a implements y2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ BufferProvider f3632a;

        public a(BufferProvider bufferProvider) {
            this.f3632a = bufferProvider;
        }

        @Override // androidx.camera.core.impl.y2.a
        public void onError(Throwable th2) {
            AudioSource audioSource = AudioSource.this;
            if (audioSource.f3621l == this.f3632a) {
                audioSource.q(th2);
            }
        }

        @Override // androidx.camera.core.impl.y2.a
        public void onNewData(BufferProvider.State state) {
            Objects.requireNonNull(state);
            if (AudioSource.this.f3621l == this.f3632a) {
                e2.d("AudioSource", "Receive BufferProvider state change: " + AudioSource.this.f3617h + " to " + state);
                AudioSource audioSource = AudioSource.this;
                if (audioSource.f3617h != state) {
                    audioSource.f3617h = state;
                    audioSource.B();
                }
            }
        }
    }

    public class b implements n2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ BufferProvider f3634a;

        public b(BufferProvider bufferProvider) {
            this.f3634a = bufferProvider;
        }

        @Override // n2.c
        public void onFailure(Throwable th2) {
            if (AudioSource.this.f3621l != this.f3634a) {
                return;
            }
            e2.d("AudioSource", "Unable to get input buffer, the BufferProvider could be transitioning to INACTIVE state.");
            if (th2 instanceof IllegalStateException) {
                return;
            }
            AudioSource.this.q(th2);
        }

        @Override // n2.c
        public void onSuccess(h1 h1Var) {
            AudioSource audioSource = AudioSource.this;
            if (!audioSource.f3618i || audioSource.f3621l != this.f3634a) {
                h1Var.cancel();
                return;
            }
            if (audioSource.f3624o && audioSource.p()) {
                AudioSource.this.w();
            }
            AudioStream audioStreamN = AudioSource.this.n();
            ByteBuffer byteBuffer = h1Var.getByteBuffer();
            AudioStream.b bVar = audioStreamN.read(byteBuffer);
            if (bVar.getSizeInBytes() > 0) {
                AudioSource audioSource2 = AudioSource.this;
                if (audioSource2.f3627r) {
                    audioSource2.t(byteBuffer, bVar.getSizeInBytes());
                }
                if (AudioSource.this.f3619j != null) {
                    long timestampNs = bVar.getTimestampNs();
                    AudioSource audioSource3 = AudioSource.this;
                    if (timestampNs - audioSource3.f3630u >= 200) {
                        audioSource3.f3630u = bVar.getTimestampNs();
                        AudioSource.this.u(byteBuffer);
                    }
                }
                byteBuffer.limit(byteBuffer.position() + bVar.getSizeInBytes());
                h1Var.setPresentationTimeUs(TimeUnit.NANOSECONDS.toMicros(bVar.getTimestampNs()));
                h1Var.submit();
            } else {
                e2.w("AudioSource", "Unable to read data from AudioStream.");
                h1Var.cancel();
            }
            AudioSource.this.x();
        }
    }

    public interface c {
        void onAmplitudeValue(double d10);

        void onError(Throwable th2);

        void onSilenceStateChanged(boolean z10);

        void onSuspendStateChanged(boolean z10);
    }

    public class d implements AudioStream.a {
        public d() {
        }

        @Override // androidx.camera.video.internal.audio.AudioStream.a
        public void onSilenceStateChanged(boolean z10) {
            AudioSource audioSource = AudioSource.this;
            audioSource.f3626q = z10;
            if (audioSource.f3616g == InternalState.STARTED) {
                audioSource.r();
            }
        }
    }

    public AudioSource(androidx.camera.video.internal.audio.a aVar, Executor executor, Context context) throws AudioSourceAccessException {
        this(aVar, executor, context, new q() { // from class: androidx.camera.video.internal.audio.l
            @Override // androidx.camera.video.internal.audio.q
            public final AudioStream create(a aVar2, Context context2) {
                return new t(aVar2, context2);
            }
        }, 3000L);
    }

    public static /* synthetic */ Object a(final AudioSource audioSource, final CallbackToFutureAdapter.a aVar) {
        audioSource.f3610a.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.n
            @Override // java.lang.Runnable
            public final void run() {
                AudioSource.f(this.f3686a, aVar);
            }
        });
        return "AudioSource-release";
    }

    public static /* synthetic */ void b(AudioSource audioSource, Executor executor, c cVar) {
        int iOrdinal = audioSource.f3616g.ordinal();
        if (iOrdinal == 0) {
            audioSource.f3619j = executor;
            audioSource.f3620k = cVar;
        } else if (iOrdinal == 1 || iOrdinal == 2) {
            throw new AssertionError("The audio recording callback must be registered before the audio source is started.");
        }
    }

    public static /* synthetic */ void d(AudioSource audioSource, BufferProvider bufferProvider) {
        int iOrdinal = audioSource.f3616g.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2) {
                throw new AssertionError("AudioSource is released");
            }
        } else if (audioSource.f3621l != bufferProvider) {
            audioSource.v(bufferProvider);
        }
    }

    public static /* synthetic */ void e(AudioSource audioSource, boolean z10) {
        int iOrdinal = audioSource.f3616g.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2) {
                throw new AssertionError("AudioSource is released");
            }
        } else {
            if (audioSource.f3627r == z10) {
                return;
            }
            audioSource.f3627r = z10;
            if (audioSource.f3616g == InternalState.STARTED) {
                audioSource.r();
            }
        }
    }

    public static /* synthetic */ void f(AudioSource audioSource, CallbackToFutureAdapter.a aVar) {
        audioSource.getClass();
        try {
            int iOrdinal = audioSource.f3616g.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                audioSource.v(null);
                audioSource.f3614e.release();
                audioSource.f3613d.release();
                audioSource.A();
                audioSource.y(InternalState.RELEASED);
            }
            aVar.set(null);
        } catch (Throwable th2) {
            aVar.setException(th2);
        }
    }

    public static /* synthetic */ void g(AudioSource audioSource) {
        int iOrdinal = audioSource.f3616g.ordinal();
        if (iOrdinal == 1) {
            audioSource.y(InternalState.CONFIGURED);
            audioSource.B();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            e2.w("AudioSource", "AudioSource is released. Calling stop() is a no-op.");
        }
    }

    public static boolean isSettingsSupported(int i10, int i11, int i12) {
        return t.isSettingsSupported(i10, i11, i12);
    }

    public static /* synthetic */ void k(AudioSource audioSource, boolean z10) {
        int iOrdinal = audioSource.f3616g.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 2) {
                throw new AssertionError("AudioSource is released");
            }
            return;
        }
        audioSource.f3611b.set(null);
        audioSource.f3612c.set(false);
        audioSource.y(InternalState.STARTED);
        audioSource.mute(z10);
        audioSource.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static BufferProvider.State m(BufferProvider bufferProvider) {
        try {
            ListenableFuture listenableFutureFetchData = bufferProvider.fetchData();
            if (listenableFutureFetchData.isDone()) {
                return (BufferProvider.State) listenableFutureFetchData.get();
            }
        } catch (InterruptedException | ExecutionException unused) {
        }
        return null;
    }

    public static long o() {
        return System.nanoTime();
    }

    public final void A() {
        if (this.f3618i) {
            this.f3618i = false;
            e2.d("AudioSource", "stopSendingAudio");
            this.f3613d.stop();
        }
    }

    public void B() {
        if (this.f3616g != InternalState.STARTED) {
            A();
            return;
        }
        boolean z10 = this.f3617h == BufferProvider.State.ACTIVE;
        s(!z10);
        if (z10) {
            z();
        } else {
            A();
        }
    }

    public void mute(final boolean z10) {
        this.f3610a.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.b
            @Override // java.lang.Runnable
            public final void run() {
                AudioSource.e(this.f3639a, z10);
            }
        });
    }

    public AudioStream n() {
        return this.f3624o ? this.f3614e : this.f3613d;
    }

    public boolean p() {
        androidx.core.util.i.checkState(this.f3625p > 0);
        return o() - this.f3625p >= this.f3615f;
    }

    public void q(final Throwable th2) {
        Executor executor = this.f3619j;
        final c cVar = this.f3620k;
        if (executor == null || cVar == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.e
            @Override // java.lang.Runnable
            public final void run() {
                cVar.onError(th2);
            }
        });
    }

    public void r() {
        Executor executor = this.f3619j;
        final c cVar = this.f3620k;
        if (executor == null || cVar == null) {
            return;
        }
        final boolean z10 = this.f3627r || this.f3624o || this.f3626q;
        if (Objects.equals(this.f3611b.getAndSet(Boolean.valueOf(z10)), Boolean.valueOf(z10))) {
            return;
        }
        executor.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.m
            @Override // java.lang.Runnable
            public final void run() {
                cVar.onSilenceStateChanged(z10);
            }
        });
    }

    public ListenableFuture<Void> release() {
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.video.internal.audio.g
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return AudioSource.a(this.f3675a, aVar);
            }
        });
    }

    public void s(final boolean z10) {
        Executor executor = this.f3619j;
        final c cVar = this.f3620k;
        if (executor == null || cVar == null || this.f3612c.getAndSet(z10) == z10) {
            return;
        }
        executor.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.d
            @Override // java.lang.Runnable
            public final void run() {
                cVar.onSuspendStateChanged(z10);
            }
        });
    }

    public void setAudioSourceCallback(final Executor executor, final c cVar) {
        this.f3610a.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.j
            @Override // java.lang.Runnable
            public final void run() {
                AudioSource.b(this.f3679a, executor, cVar);
            }
        });
    }

    public void setBufferProvider(final BufferProvider bufferProvider) {
        this.f3610a.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.k
            @Override // java.lang.Runnable
            public final void run() {
                AudioSource.d(this.f3682a, bufferProvider);
            }
        });
    }

    public void start() {
        this.f3610a.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.i
            @Override // java.lang.Runnable
            public final void run() {
                AudioSource audioSource = this.f3678a;
                audioSource.start(audioSource.f3627r);
            }
        });
    }

    public void stop() {
        this.f3610a.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.f
            @Override // java.lang.Runnable
            public final void run() {
                AudioSource.g(this.f3666a);
            }
        });
    }

    public void t(ByteBuffer byteBuffer, int i10) {
        byte[] bArr = this.f3628s;
        if (bArr == null || bArr.length < i10) {
            this.f3628s = new byte[i10];
        }
        int iPosition = byteBuffer.position();
        byteBuffer.put(this.f3628s, 0, i10);
        byteBuffer.limit(byteBuffer.position()).position(iPosition);
    }

    public void u(ByteBuffer byteBuffer) {
        Executor executor = this.f3619j;
        final c cVar = this.f3620k;
        if (this.f3631v == 2) {
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            double dMax = androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
            while (shortBufferAsShortBuffer.hasRemaining()) {
                dMax = Math.max(dMax, Math.abs((int) shortBufferAsShortBuffer.get()));
            }
            this.f3629t = dMax / 32767.0d;
            if (executor == null || cVar == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.c
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.onAmplitudeValue(this.f3642a.f3629t);
                }
            });
        }
    }

    public final void v(BufferProvider bufferProvider) {
        BufferProvider bufferProvider2 = this.f3621l;
        if (bufferProvider2 != null) {
            y2.a aVar = this.f3623n;
            Objects.requireNonNull(aVar);
            bufferProvider2.removeObserver(aVar);
            this.f3621l = null;
            this.f3623n = null;
            this.f3622m = null;
            this.f3617h = BufferProvider.State.INACTIVE;
            B();
        }
        if (bufferProvider != null) {
            this.f3621l = bufferProvider;
            this.f3623n = new a(bufferProvider);
            this.f3622m = new b(bufferProvider);
            BufferProvider.State stateM = m(bufferProvider);
            if (stateM != null) {
                this.f3617h = stateM;
                B();
            }
            this.f3621l.addObserver(this.f3610a, this.f3623n);
        }
    }

    public void w() {
        androidx.core.util.i.checkState(this.f3624o);
        try {
            this.f3613d.start();
            e2.d("AudioSource", "Retry start AudioStream succeed");
            this.f3614e.stop();
            this.f3624o = false;
        } catch (AudioStream.AudioStreamException e10) {
            e2.w("AudioSource", "Retry start AudioStream failed", e10);
            this.f3625p = o();
        }
    }

    public void x() {
        BufferProvider bufferProvider = this.f3621l;
        Objects.requireNonNull(bufferProvider);
        ListenableFuture<Object> listenableFutureAcquireBuffer = bufferProvider.acquireBuffer();
        n2.c cVar = this.f3622m;
        Objects.requireNonNull(cVar);
        n2.n.addCallback(listenableFutureAcquireBuffer, cVar, this.f3610a);
    }

    public void y(InternalState internalState) {
        e2.d("AudioSource", "Transitioning internal state: " + this.f3616g + " --> " + internalState);
        this.f3616g = internalState;
    }

    public final void z() {
        if (this.f3618i) {
            return;
        }
        try {
            e2.d("AudioSource", "startSendingAudio");
            this.f3613d.start();
            this.f3624o = false;
        } catch (AudioStream.AudioStreamException e10) {
            e2.w("AudioSource", "Failed to start AudioStream", e10);
            this.f3624o = true;
            this.f3614e.start();
            this.f3625p = o();
            r();
        }
        this.f3618i = true;
        x();
    }

    public AudioSource(androidx.camera.video.internal.audio.a aVar, Executor executor, Context context, q qVar, long j10) throws AudioSourceAccessException {
        this.f3611b = new AtomicReference(null);
        this.f3612c = new AtomicBoolean(false);
        this.f3616g = InternalState.CONFIGURED;
        this.f3617h = BufferProvider.State.INACTIVE;
        this.f3630u = 0L;
        Executor executorNewSequentialExecutor = androidx.camera.core.impl.utils.executor.c.newSequentialExecutor(executor);
        this.f3610a = executorNewSequentialExecutor;
        this.f3615f = TimeUnit.MILLISECONDS.toNanos(j10);
        try {
            d0 d0Var = new d0(qVar.create(aVar, context), aVar);
            this.f3613d = d0Var;
            d0Var.setCallback(new d(), executorNewSequentialExecutor);
            this.f3614e = new f0(aVar);
            this.f3631v = aVar.getAudioFormat();
            this.mAudioSource = aVar.getAudioSource();
        } catch (AudioStream.AudioStreamException | IllegalArgumentException e10) {
            throw new AudioSourceAccessException("Unable to create AudioStream", e10);
        }
    }

    public void start(final boolean z10) {
        this.f3610a.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.h
            @Override // java.lang.Runnable
            public final void run() {
                AudioSource.k(this.f3676a, z10);
            }
        });
    }
}
