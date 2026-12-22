package androidx.camera.video.internal.audio;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager$AudioRecordingCallback;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTimestamp;
import android.os.Build;
import androidx.camera.core.e2;
import androidx.camera.video.internal.audio.AudioStream;
import androidx.camera.video.internal.compat.quirk.AudioTimestampFramePositionIncorrectQuirk;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class t implements AudioStream {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long f3690m = TimeUnit.MILLISECONDS.toNanos(500);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioRecord f3691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.camera.video.internal.audio.a f3692b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AudioStream.a f3698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Executor f3699i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f3700j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AudioManager$AudioRecordingCallback f3701k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f3693c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f3694d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f3695e = new AtomicReference(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3702l = false;

    public class a extends AudioManager$AudioRecordingCallback {
        public a() {
        }

        public void onRecordingConfigChanged(List<AudioRecordingConfiguration> list) {
            Iterator<AudioRecordingConfiguration> it = list.iterator();
            while (it.hasNext()) {
                AudioRecordingConfiguration audioRecordingConfigurationA = s.a(it.next());
                if (b3.b.getClientAudioSessionId(audioRecordingConfigurationA) == t.this.f3691a.getAudioSessionId()) {
                    t.this.l(b3.d.isClientSilenced(audioRecordingConfigurationA));
                    return;
                }
            }
        }
    }

    public t(androidx.camera.video.internal.audio.a aVar, Context context) throws AudioStream.AudioStreamException, IllegalArgumentException {
        if (!isSettingsSupported(aVar.getCaptureSampleRate(), aVar.getChannelCount(), aVar.getAudioFormat())) {
            throw new UnsupportedOperationException(String.format("The combination of sample rate %d, channel count %d and audio format %d is not supported.", Integer.valueOf(aVar.getCaptureSampleRate()), Integer.valueOf(aVar.getChannelCount()), Integer.valueOf(aVar.getAudioFormat())));
        }
        this.f3692b = aVar;
        this.f3697g = aVar.getBytesPerFrame();
        int iJ = j(aVar.getCaptureSampleRate(), aVar.getChannelCount(), aVar.getAudioFormat());
        androidx.core.util.i.checkState(iJ > 0);
        int i10 = iJ * 2;
        this.f3696f = i10;
        AudioRecord audioRecordH = h(i10, aVar, context);
        this.f3691a = audioRecordH;
        c(audioRecordH);
    }

    public static void c(AudioRecord audioRecord) throws AudioStream.AudioStreamException {
        if (audioRecord.getState() == 1) {
            return;
        }
        audioRecord.release();
        throw new AudioStream.AudioStreamException("Unable to initialize AudioRecord");
    }

    public static AudioFormat f(int i10, int i11, int i12) {
        return new AudioFormat.Builder().setSampleRate(i10).setChannelMask(u.channelCountToChannelMask(i11)).setEncoding(i12).build();
    }

    public static AudioFormat g(androidx.camera.video.internal.audio.a aVar) {
        return f(aVar.getCaptureSampleRate(), aVar.getChannelCount(), aVar.getAudioFormat());
    }

    public static AudioRecord h(int i10, androidx.camera.video.internal.audio.a aVar, Context context) {
        int i11 = Build.VERSION.SDK_INT;
        AudioFormat audioFormatG = g(aVar);
        AudioRecord.Builder builderCreateAudioRecordBuilder = b3.a.createAudioRecordBuilder();
        if (i11 >= 31 && context != null) {
            b3.e.setContext(builderCreateAudioRecordBuilder, context);
        }
        b3.a.setAudioSource(builderCreateAudioRecordBuilder, aVar.getAudioSource());
        b3.a.setAudioFormat(builderCreateAudioRecordBuilder, audioFormatG);
        b3.a.setBufferSizeInBytes(builderCreateAudioRecordBuilder, i10);
        try {
            return b3.a.build(builderCreateAudioRecordBuilder);
        } catch (UnsupportedOperationException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static boolean isSettingsSupported(int i10, int i11, int i12) {
        if (i10 <= 0 || i11 <= 0 || j(i10, i11, i12) <= 0) {
            return false;
        }
        try {
            f(i10, i11, i12);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public static int j(int i10, int i11, int i12) {
        return AudioRecord.getMinBufferSize(i10, u.channelCountToChannelConfig(i11), i12);
    }

    public static boolean k() {
        return c3.c.get(AudioTimestampFramePositionIncorrectQuirk.class) != null;
    }

    public final void d() {
        androidx.core.util.i.checkState(!this.f3693c.get(), "AudioStream has been released.");
    }

    public final void e() {
        androidx.core.util.i.checkState(this.f3694d.get(), "AudioStream has not been started.");
    }

    public final long i() {
        long jComputeInterpolatedTimeNs;
        if (Build.VERSION.SDK_INT < 24 || this.f3702l) {
            jComputeInterpolatedTimeNs = -1;
        } else {
            AudioTimestamp audioTimestamp = new AudioTimestamp();
            if (b3.b.getTimestamp(this.f3691a, audioTimestamp, 0) == 0) {
                jComputeInterpolatedTimeNs = u.computeInterpolatedTimeNs(this.f3692b.getCaptureSampleRate(), this.f3700j, audioTimestamp);
                if (Math.abs(jComputeInterpolatedTimeNs - System.nanoTime()) > f3690m) {
                    this.f3702l = true;
                }
            } else {
                e2.w("AudioStreamImpl", "Unable to get audio timestamp");
            }
            jComputeInterpolatedTimeNs = -1;
        }
        return jComputeInterpolatedTimeNs == -1 ? System.nanoTime() : jComputeInterpolatedTimeNs;
    }

    public void l(final boolean z10) {
        Executor executor = this.f3699i;
        final AudioStream.a aVar = this.f3698h;
        if (executor == null || aVar == null || Objects.equals(this.f3695e.getAndSet(Boolean.valueOf(z10)), Boolean.valueOf(z10))) {
            return;
        }
        executor.execute(new Runnable() { // from class: androidx.camera.video.internal.audio.r
            @Override // java.lang.Runnable
            public final void run() {
                aVar.onSilenceStateChanged(z10);
            }
        });
    }

    @Override // androidx.camera.video.internal.audio.AudioStream
    public AudioStream.b read(ByteBuffer byteBuffer) {
        long jI;
        d();
        e();
        int i10 = this.f3691a.read(byteBuffer, this.f3696f);
        if (i10 > 0) {
            byteBuffer.limit(i10);
            jI = i();
            this.f3700j += u.sizeToFrameCount(i10, this.f3697g);
        } else {
            jI = 0;
        }
        return AudioStream.b.of(i10, jI);
    }

    @Override // androidx.camera.video.internal.audio.AudioStream
    public void release() {
        AudioManager$AudioRecordingCallback audioManager$AudioRecordingCallback;
        if (this.f3693c.getAndSet(true)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 29 && (audioManager$AudioRecordingCallback = this.f3701k) != null) {
            b3.d.unregisterAudioRecordingCallback(this.f3691a, audioManager$AudioRecordingCallback);
        }
        this.f3691a.release();
    }

    @Override // androidx.camera.video.internal.audio.AudioStream
    public void setCallback(AudioStream.a aVar, Executor executor) {
        boolean z10 = true;
        androidx.core.util.i.checkState(!this.f3694d.get(), "AudioStream can not be started when setCallback.");
        d();
        if (aVar != null && executor == null) {
            z10 = false;
        }
        androidx.core.util.i.checkArgument(z10, "executor can't be null with non-null callback.");
        this.f3698h = aVar;
        this.f3699i = executor;
        if (Build.VERSION.SDK_INT >= 29) {
            AudioManager$AudioRecordingCallback audioManager$AudioRecordingCallback = this.f3701k;
            if (audioManager$AudioRecordingCallback != null) {
                b3.d.unregisterAudioRecordingCallback(this.f3691a, audioManager$AudioRecordingCallback);
            }
            if (aVar == null) {
                return;
            }
            if (this.f3701k == null) {
                this.f3701k = new a();
            }
            b3.d.registerAudioRecordingCallback(this.f3691a, executor, this.f3701k);
        }
    }

    @Override // androidx.camera.video.internal.audio.AudioStream
    public void start() throws AudioStream.AudioStreamException {
        d();
        if (this.f3694d.getAndSet(true)) {
            return;
        }
        if (k()) {
            c(this.f3691a);
        }
        this.f3691a.startRecording();
        boolean z10 = false;
        if (this.f3691a.getRecordingState() != 3) {
            this.f3694d.set(false);
            throw new AudioStream.AudioStreamException("Unable to start AudioRecord with state: " + this.f3691a.getRecordingState());
        }
        this.f3700j = 0L;
        this.f3702l = false;
        this.f3695e.set(null);
        if (Build.VERSION.SDK_INT >= 29) {
            AudioRecordingConfiguration activeRecordingConfiguration = b3.d.getActiveRecordingConfiguration(this.f3691a);
            z10 = activeRecordingConfiguration != null && b3.d.isClientSilenced(activeRecordingConfiguration);
        }
        l(z10);
    }

    @Override // androidx.camera.video.internal.audio.AudioStream
    @SuppressLint({"MissingPermission"})
    public void stop() {
        d();
        if (this.f3694d.getAndSet(false)) {
            this.f3691a.stop();
            if (this.f3691a.getRecordingState() != 1) {
                e2.w("AudioStreamImpl", "Failed to stop AudioRecord with state: " + this.f3691a.getRecordingState());
            }
            if (k()) {
                this.f3691a.release();
                this.f3691a = h(this.f3696f, this.f3692b, null);
            }
        }
    }
}
