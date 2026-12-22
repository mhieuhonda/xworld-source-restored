package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.widget.MediaController;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class GifDrawable extends Drawable implements Animatable, MediaController.MediaPlayerControl {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f37605r = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f37606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f37607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f37608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f37609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GifInfoHandle f37610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentLinkedQueue f37611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f37612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuffColorFilter f37613h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f37614i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f37615j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f37616k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j f37617l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f37618m;
    protected final Bitmap mBuffer;
    protected final Paint mPaint;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ScheduledFuture f37619n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f37620o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f37621p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public wm.b f37622q;

    public class a extends k {
        public a(GifDrawable gifDrawable) {
            super(gifDrawable);
        }

        @Override // pl.droidsonroids.gif.k
        public void doWork() {
            if (GifDrawable.this.f37610e.z()) {
                GifDrawable.this.start();
            }
        }
    }

    public class b extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f37624b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(GifDrawable gifDrawable, int i10) {
            super(gifDrawable);
            this.f37624b = i10;
        }

        @Override // pl.droidsonroids.gif.k
        public void doWork() {
            GifDrawable gifDrawable = GifDrawable.this;
            gifDrawable.f37610e.E(this.f37624b, gifDrawable.mBuffer);
            this.f37662a.f37616k.sendEmptyMessageAtTime(-1, 0L);
        }
    }

    public class c extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f37626b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(GifDrawable gifDrawable, int i10) {
            super(gifDrawable);
            this.f37626b = i10;
        }

        @Override // pl.droidsonroids.gif.k
        public void doWork() {
            GifDrawable gifDrawable = GifDrawable.this;
            gifDrawable.f37610e.D(this.f37626b, gifDrawable.mBuffer);
            GifDrawable.this.f37616k.sendEmptyMessageAtTime(-1, 0L);
        }
    }

    public GifDrawable(@NonNull Resources resources, int i10) throws Resources.NotFoundException, IOException {
        this(resources.openRawResourceFd(i10));
        float fB = e.b(resources, i10);
        this.f37621p = (int) (this.f37610e.i() * fB);
        this.f37620o = (int) (this.f37610e.q() * fB);
    }

    public static GifDrawable createFromResource(@NonNull Resources resources, int i10) {
        try {
            return new GifDrawable(resources, i10);
        } catch (IOException unused) {
            return null;
        }
    }

    public final void a() {
        ScheduledFuture scheduledFuture = this.f37619n;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f37616k.removeMessages(-1);
    }

    public void addAnimationListener(@NonNull pl.droidsonroids.gif.a aVar) {
        this.f37611f.add(aVar);
    }

    public final void b() {
        if (this.f37615j && this.f37607b) {
            long j10 = this.f37608c;
            if (j10 != Long.MIN_VALUE) {
                long jMax = Math.max(0L, j10 - SystemClock.uptimeMillis());
                this.f37608c = Long.MIN_VALUE;
                this.f37606a.remove(this.f37617l);
                this.f37619n = this.f37606a.schedule(this.f37617l, jMax, TimeUnit.MILLISECONDS);
            }
        }
    }

    public final void c() {
        this.f37607b = false;
        this.f37616k.removeMessages(-1);
        this.f37610e.x();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return getNumberOfFrames() > 1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return getNumberOfFrames() > 1;
    }

    public void d(long j10) {
        if (this.f37615j) {
            this.f37608c = 0L;
            this.f37616k.sendEmptyMessageAtTime(-1, 0L);
        } else {
            a();
            this.f37619n = this.f37606a.schedule(this.f37617l, Math.max(j10, 0L), TimeUnit.MILLISECONDS);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        boolean z10;
        if (this.f37613h == null || this.mPaint.getColorFilter() != null) {
            z10 = false;
        } else {
            this.mPaint.setColorFilter(this.f37613h);
            z10 = true;
        }
        wm.b bVar = this.f37622q;
        if (bVar == null) {
            canvas.drawBitmap(this.mBuffer, this.f37618m, this.f37609d, this.mPaint);
        } else {
            bVar.onDraw(canvas, this.mPaint, this.mBuffer);
        }
        if (z10) {
            this.mPaint.setColorFilter(null);
        }
    }

    public final PorterDuffColorFilter e(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public long getAllocationByteCount() {
        return this.f37610e.b() + ((long) this.mBuffer.getAllocationByteCount());
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.mPaint.getAlpha();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        return 100;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.mPaint.getColorFilter();
    }

    public String getComment() {
        return this.f37610e.c();
    }

    public float getCornerRadius() {
        wm.b bVar = this.f37622q;
        if (bVar instanceof wm.a) {
            return ((wm.a) bVar).getCornerRadius();
        }
        return 0.0f;
    }

    public Bitmap getCurrentFrame() {
        Bitmap bitmap = this.mBuffer;
        Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), this.mBuffer.isMutable());
        bitmapCopy.setHasAlpha(this.mBuffer.hasAlpha());
        return bitmapCopy;
    }

    public int getCurrentFrameIndex() {
        return this.f37610e.d();
    }

    public int getCurrentLoop() {
        int iE = this.f37610e.e();
        return (iE == 0 || iE < this.f37610e.j()) ? iE : iE - 1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        return this.f37610e.f();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        return this.f37610e.g();
    }

    @NonNull
    public GifError getError() {
        return GifError.fromCode(this.f37610e.l());
    }

    public int getFrameByteCount() {
        return this.mBuffer.getRowBytes() * this.mBuffer.getHeight();
    }

    public int getFrameDuration(int i10) {
        return this.f37610e.h(i10);
    }

    public long getInputSourceByteCount() {
        return this.f37610e.p();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f37621p;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f37620o;
    }

    public int getLoopCount() {
        return this.f37610e.j();
    }

    public long getMetadataAllocationByteCount() {
        return this.f37610e.k();
    }

    public int getNumberOfFrames() {
        return this.f37610e.n();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return (!this.f37610e.s() || this.mPaint.getAlpha() < 255) ? -2 : -1;
    }

    @NonNull
    public final Paint getPaint() {
        return this.mPaint;
    }

    public int getPixel(int i10, int i11) {
        if (i10 >= this.f37610e.q()) {
            throw new IllegalArgumentException("x must be < width");
        }
        if (i11 < this.f37610e.i()) {
            return this.mBuffer.getPixel(i10, i11);
        }
        throw new IllegalArgumentException("y must be < height");
    }

    public void getPixels(@NonNull int[] iArr) {
        this.mBuffer.getPixels(iArr, 0, this.f37610e.q(), 0, 0, this.f37610e.q(), this.f37610e.i());
    }

    public wm.b getTransform() {
        return this.f37622q;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        b();
    }

    public boolean isAnimationCompleted() {
        return this.f37610e.r();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return this.f37607b;
    }

    public boolean isRecycled() {
        return this.f37610e.t();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f37607b;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f37612g;
        return colorStateList != null && colorStateList.isStateful();
    }

    public Bitmap makeBitmap(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f37609d.set(rect);
        wm.b bVar = this.f37622q;
        if (bVar != null) {
            bVar.onBoundsChange(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f37612g;
        if (colorStateList == null || (mode = this.f37614i) == null) {
            return false;
        }
        this.f37613h = e(colorStateList, mode);
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        stop();
    }

    public void recycle() {
        c();
        recycleBitmap();
    }

    public void recycleBitmap() {
        Bitmap bitmap = this.mBuffer;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }

    public boolean removeAnimationListener(pl.droidsonroids.gif.a aVar) {
        return this.f37611f.remove(aVar);
    }

    public void reset() {
        this.f37606a.execute(new a(this));
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        this.f37606a.execute(new b(this, i10));
    }

    public void seekToBlocking(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        synchronized (this.f37610e) {
            this.f37610e.E(i10, this.mBuffer);
        }
        this.f37616k.sendEmptyMessageAtTime(-1, 0L);
    }

    public void seekToFrame(int i10) {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Frame index is not positive");
        }
        this.f37606a.execute(new c(this, i10));
    }

    public Bitmap seekToFrameAndGet(int i10) {
        Bitmap currentFrame;
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Frame index is not positive");
        }
        synchronized (this.f37610e) {
            this.f37610e.D(i10, this.mBuffer);
            currentFrame = getCurrentFrame();
        }
        this.f37616k.sendEmptyMessageAtTime(-1, 0L);
        return currentFrame;
    }

    public Bitmap seekToPositionAndGet(int i10) {
        Bitmap currentFrame;
        if (i10 < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        synchronized (this.f37610e) {
            this.f37610e.E(i10, this.mBuffer);
            currentFrame = getCurrentFrame();
        }
        this.f37616k.sendEmptyMessageAtTime(-1, 0L);
        return currentFrame;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.mPaint.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
    }

    public void setCornerRadius(float f10) {
        wm.a aVar = new wm.a(f10);
        this.f37622q = aVar;
        aVar.onBoundsChange(this.f37609d);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public void setDither(boolean z10) {
        this.mPaint.setDither(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.mPaint.setFilterBitmap(z10);
        invalidateSelf();
    }

    public void setLoopCount(int i10) {
        this.f37610e.F(i10);
    }

    public void setSpeed(float f10) {
        this.f37610e.H(f10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f37612g = colorStateList;
        this.f37613h = e(colorStateList, this.f37614i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f37614i = mode;
        this.f37613h = e(this.f37612g, mode);
        invalidateSelf();
    }

    public void setTransform(wm.b bVar) {
        this.f37622q = bVar;
        if (bVar != null) {
            bVar.onBoundsChange(this.f37609d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (!this.f37615j) {
            if (z10) {
                if (z11) {
                    reset();
                }
                if (visible) {
                    start();
                    return visible;
                }
            } else if (visible) {
                stop();
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable, android.widget.MediaController.MediaPlayerControl
    public void start() {
        synchronized (this) {
            try {
                if (this.f37607b) {
                    return;
                }
                this.f37607b = true;
                d(this.f37610e.A());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        synchronized (this) {
            try {
                if (this.f37607b) {
                    this.f37607b = false;
                    a();
                    this.f37610e.C();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NonNull
    public String toString() {
        return String.format(Locale.ENGLISH, "GIF: size: %dx%d, frames: %d, error: %d", Integer.valueOf(this.f37610e.q()), Integer.valueOf(this.f37610e.i()), Integer.valueOf(this.f37610e.n()), Integer.valueOf(this.f37610e.l()));
    }

    public GifDrawable(@NonNull AssetManager assetManager, @NonNull String str) throws IOException {
        this(assetManager.openFd(str));
    }

    public GifDrawable(@NonNull String str) throws IOException {
        this(new GifInfoHandle(str), null, null, true);
    }

    public GifDrawable(@NonNull File file) throws IOException {
        this(file.getPath());
    }

    public GifDrawable(@NonNull InputStream inputStream) throws IOException {
        this(new GifInfoHandle(inputStream), null, null, true);
    }

    public GifDrawable(@NonNull AssetFileDescriptor assetFileDescriptor) throws IOException {
        this(new GifInfoHandle(assetFileDescriptor), null, null, true);
    }

    public GifDrawable(@NonNull FileDescriptor fileDescriptor) throws IOException {
        this(new GifInfoHandle(fileDescriptor), null, null, true);
    }

    public GifDrawable(@NonNull byte[] bArr) throws IOException {
        this(new GifInfoHandle(bArr), null, null, true);
    }

    public GifDrawable(@NonNull ByteBuffer byteBuffer) throws IOException {
        this(new GifInfoHandle(byteBuffer), null, null, true);
    }

    public GifDrawable(ContentResolver contentResolver, @NonNull Uri uri) throws IOException {
        this(GifInfoHandle.v(contentResolver, uri), null, null, true);
    }

    public GifDrawable(@NonNull f fVar, GifDrawable gifDrawable, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z10, @NonNull pl.droidsonroids.gif.c cVar) throws IOException {
        this(fVar.a(cVar), gifDrawable, scheduledThreadPoolExecutor, z10);
    }

    public GifDrawable(GifInfoHandle gifInfoHandle, GifDrawable gifDrawable, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z10) {
        this.f37607b = true;
        this.f37608c = Long.MIN_VALUE;
        this.f37609d = new Rect();
        this.mPaint = new Paint(6);
        this.f37611f = new ConcurrentLinkedQueue();
        j jVar = new j(this);
        this.f37617l = jVar;
        this.f37615j = z10;
        this.f37606a = scheduledThreadPoolExecutor == null ? d.d() : scheduledThreadPoolExecutor;
        this.f37610e = gifInfoHandle;
        Bitmap bitmap = null;
        if (gifDrawable != null) {
            synchronized (gifDrawable.f37610e) {
                try {
                    if (!gifDrawable.f37610e.t() && gifDrawable.f37610e.i() >= gifInfoHandle.i() && gifDrawable.f37610e.q() >= gifInfoHandle.q()) {
                        gifDrawable.c();
                        bitmap = gifDrawable.mBuffer;
                        bitmap.eraseColor(0);
                    }
                } finally {
                }
            }
        }
        if (bitmap == null) {
            this.mBuffer = makeBitmap(gifInfoHandle.q(), gifInfoHandle.i(), Bitmap.Config.ARGB_8888);
        } else {
            this.mBuffer = bitmap;
        }
        this.mBuffer.setHasAlpha(!gifInfoHandle.s());
        this.f37618m = new Rect(0, 0, gifInfoHandle.q(), gifInfoHandle.i());
        this.f37616k = new g(this);
        jVar.doWork();
        this.f37620o = gifInfoHandle.q();
        this.f37621p = gifInfoHandle.i();
    }
}
