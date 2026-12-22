package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.core.graphics.n;
import androidx.core.os.v;
import androidx.core.util.i;
import androidx.emoji2.text.c;
import b5.h;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes3.dex */
public class e extends c.AbstractC0203c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f13741k = new a();

    public static class a {
        public Typeface buildTypeface(@NonNull Context context, @NonNull h.b bVar) throws PackageManager.NameNotFoundException {
            return h.buildTypeface(context, null, new h.b[]{bVar});
        }

        @NonNull
        public h.a fetchFonts(@NonNull Context context, @NonNull b5.f fVar) throws PackageManager.NameNotFoundException {
            return h.fetchFonts(context, null, fVar);
        }

        public void registerObserver(@NonNull Context context, @NonNull Uri uri, @NonNull ContentObserver contentObserver) {
            context.getContentResolver().registerContentObserver(uri, false, contentObserver);
        }

        public void unregisterObserver(@NonNull Context context, @NonNull ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    public static class b implements c.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f13742a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b5.f f13743b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f13744c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f13745d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Handler f13746e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Executor f13747f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ThreadPoolExecutor f13748g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public c f13749h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public c.i f13750i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public ContentObserver f13751j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Runnable f13752k;

        public class a extends ContentObserver {
            public a(Handler handler) {
                super(handler);
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z10, Uri uri) {
                b.this.c();
            }
        }

        public b(Context context, b5.f fVar, a aVar) {
            i.checkNotNull(context, "Context cannot be null");
            i.checkNotNull(fVar, "FontRequest cannot be null");
            this.f13742a = context.getApplicationContext();
            this.f13743b = fVar;
            this.f13744c = aVar;
        }

        public final void a() {
            synchronized (this.f13745d) {
                try {
                    this.f13750i = null;
                    ContentObserver contentObserver = this.f13751j;
                    if (contentObserver != null) {
                        this.f13744c.unregisterObserver(this.f13742a, contentObserver);
                        this.f13751j = null;
                    }
                    Handler handler = this.f13746e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f13752k);
                    }
                    this.f13746e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f13748g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f13747f = null;
                    this.f13748g = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void b() {
            synchronized (this.f13745d) {
                try {
                    if (this.f13750i == null) {
                        return;
                    }
                    try {
                        h.b bVarD = d();
                        int resultCode = bVarD.getResultCode();
                        if (resultCode == 2) {
                            synchronized (this.f13745d) {
                                try {
                                    c cVar = this.f13749h;
                                    if (cVar != null) {
                                        long retryDelay = cVar.getRetryDelay();
                                        if (retryDelay >= 0) {
                                            e(bVarD.getUri(), retryDelay);
                                            return;
                                        }
                                    }
                                } finally {
                                }
                            }
                        }
                        if (resultCode != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + resultCode + ")");
                        }
                        try {
                            v.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceBuildTypeface = this.f13744c.buildTypeface(this.f13742a, bVarD);
                            ByteBuffer byteBufferMmap = n.mmap(this.f13742a, null, bVarD.getUri());
                            if (byteBufferMmap == null || typefaceBuildTypeface == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            f fVarCreate = f.create(typefaceBuildTypeface, byteBufferMmap);
                            v.endSection();
                            synchronized (this.f13745d) {
                                try {
                                    c.i iVar = this.f13750i;
                                    if (iVar != null) {
                                        iVar.onLoaded(fVarCreate);
                                    }
                                } finally {
                                }
                            }
                            a();
                        } catch (Throwable th2) {
                            v.endSection();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        synchronized (this.f13745d) {
                            try {
                                c.i iVar2 = this.f13750i;
                                if (iVar2 != null) {
                                    iVar2.onFailed(th3);
                                }
                                a();
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        public void c() {
            synchronized (this.f13745d) {
                try {
                    if (this.f13750i == null) {
                        return;
                    }
                    if (this.f13747f == null) {
                        ThreadPoolExecutor threadPoolExecutorC = m5.d.c("emojiCompat");
                        this.f13748g = threadPoolExecutorC;
                        this.f13747f = threadPoolExecutorC;
                    }
                    this.f13747f.execute(new Runnable() { // from class: m5.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f33077a.b();
                        }
                    });
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final h.b d() {
            try {
                h.a aVarFetchFonts = this.f13744c.fetchFonts(this.f13742a, this.f13743b);
                if (aVarFetchFonts.getStatusCode() == 0) {
                    h.b[] fonts = aVarFetchFonts.getFonts();
                    if (fonts == null || fonts.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return fonts[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarFetchFonts.getStatusCode() + ")");
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }

        public final void e(Uri uri, long j10) {
            synchronized (this.f13745d) {
                try {
                    Handler handlerD = this.f13746e;
                    if (handlerD == null) {
                        handlerD = m5.d.d();
                        this.f13746e = handlerD;
                    }
                    if (this.f13751j == null) {
                        a aVar = new a(handlerD);
                        this.f13751j = aVar;
                        this.f13744c.registerObserver(this.f13742a, uri, aVar);
                    }
                    if (this.f13752k == null) {
                        this.f13752k = new Runnable() { // from class: m5.i
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f33078a.c();
                            }
                        };
                    }
                    handlerD.postDelayed(this.f13752k, j10);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.emoji2.text.c.h
        public void load(@NonNull c.i iVar) {
            i.checkNotNull(iVar, "LoaderCallback cannot be null");
            synchronized (this.f13745d) {
                this.f13750i = iVar;
            }
            c();
        }

        public void setExecutor(@NonNull Executor executor) {
            synchronized (this.f13745d) {
                this.f13747f = executor;
            }
        }

        public void setRetryPolicy(c cVar) {
            synchronized (this.f13745d) {
                this.f13749h = cVar;
            }
        }
    }

    public static abstract class c {
        public abstract long getRetryDelay();
    }

    public e(@NonNull Context context, @NonNull b5.f fVar) {
        super(new b(context, fVar, f13741k));
    }

    @NonNull
    @Deprecated
    public e setHandler(Handler handler) {
        if (handler == null) {
            return this;
        }
        setLoadingExecutor(m5.d.b(handler));
        return this;
    }

    @NonNull
    public e setLoadingExecutor(@NonNull Executor executor) {
        ((b) getMetadataRepoLoader()).setExecutor(executor);
        return this;
    }

    @NonNull
    public e setRetryPolicy(c cVar) {
        ((b) getMetadataRepoLoader()).setRetryPolicy(cVar);
        return this;
    }

    public e(@NonNull Context context, @NonNull b5.f fVar, @NonNull a aVar) {
        super(new b(context, fVar, aVar));
    }
}
