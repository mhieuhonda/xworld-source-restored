package nd;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.Sketch;
import net.mikaelzero.mojito.view.sketch.core.decode.i;
import net.mikaelzero.mojito.view.sketch.core.decode.j;
import net.mikaelzero.mojito.view.sketch.core.decode.k;
import net.mikaelzero.mojito.view.sketch.core.decode.o;
import net.mikaelzero.mojito.view.sketch.core.request.a0;
import net.mikaelzero.mojito.view.sketch.core.request.b0;
import net.mikaelzero.mojito.view.sketch.core.request.p;
import od.g;
import od.h;
import xd.q;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f33461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f33462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public td.e f33463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public od.c f33464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public od.a f33465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f33466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o f33467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public sd.a f33468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i f33469i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public sd.e f33470j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f33471k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public rd.b f33472l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ud.a f33473m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public net.mikaelzero.mojito.view.sketch.core.decode.q f33474n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public k f33475o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a0 f33476p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p f33477q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public net.mikaelzero.mojito.view.sketch.core.request.q f33478r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public b0 f33479s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public nd.b f33480t;

    public static class b implements ComponentCallbacks2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f33481a;

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            Sketch.with(this.f33481a).onLowMemory();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i10) {
            Sketch.with(this.f33481a).onTrimMemory(i10);
        }

        public b(Context context) {
            this.f33481a = context.getApplicationContext();
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }
    }

    public a(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f33461a = applicationContext;
        this.f33462b = new q();
        this.f33463c = new td.e();
        this.f33464d = new od.e(applicationContext, this, 2, od.c.DISK_CACHE_MAX_SIZE);
        h hVar = new h(applicationContext);
        this.f33465e = new od.d(applicationContext, hVar.getBitmapPoolSize());
        this.f33466f = new od.f(applicationContext, hVar.getMemoryCacheSize());
        this.f33469i = new i();
        this.f33476p = new a0();
        this.f33468h = new sd.d();
        this.f33470j = new sd.e();
        this.f33475o = new k();
        this.f33477q = new p();
        this.f33473m = new ud.b();
        this.f33474n = new net.mikaelzero.mojito.view.sketch.core.decode.q();
        this.f33472l = new rd.a();
        this.f33467g = new o();
        this.f33471k = new j();
        this.f33478r = new net.mikaelzero.mojito.view.sketch.core.request.q();
        this.f33479s = new b0();
        this.f33480t = new nd.b(applicationContext);
        applicationContext.getApplicationContext().registerComponentCallbacks(new b(applicationContext));
    }

    @NonNull
    public od.a getBitmapPool() {
        return this.f33465e;
    }

    @NonNull
    public Context getContext() {
        return this.f33461a;
    }

    @NonNull
    public i getDecoder() {
        return this.f33469i;
    }

    @NonNull
    public rd.b getDefaultDisplayer() {
        return this.f33472l;
    }

    @NonNull
    public od.c getDiskCache() {
        return this.f33464d;
    }

    @NonNull
    public sd.e getDownloader() {
        return this.f33470j;
    }

    @NonNull
    public nd.b getErrorTracker() {
        return this.f33480t;
    }

    @NonNull
    public a0 getExecutor() {
        return this.f33476p;
    }

    @NonNull
    public p getFreeRideManager() {
        return this.f33477q;
    }

    @NonNull
    public net.mikaelzero.mojito.view.sketch.core.request.q getHelperFactory() {
        return this.f33478r;
    }

    @NonNull
    public sd.a getHttpStack() {
        return this.f33468h;
    }

    @NonNull
    public g getMemoryCache() {
        return this.f33466f;
    }

    @NonNull
    public td.e getOptionsFilterManager() {
        return this.f33463c;
    }

    @NonNull
    public j getOrientationCorrector() {
        return this.f33471k;
    }

    @NonNull
    public o getProcessedImageCache() {
        return this.f33467g;
    }

    @NonNull
    public b0 getRequestFactory() {
        return this.f33479s;
    }

    @NonNull
    public net.mikaelzero.mojito.view.sketch.core.decode.q getResizeCalculator() {
        return this.f33474n;
    }

    @NonNull
    public ud.a getResizeProcessor() {
        return this.f33473m;
    }

    @NonNull
    public k getSizeCalculator() {
        return this.f33475o;
    }

    @NonNull
    public q getUriModelManager() {
        return this.f33462b;
    }

    public boolean isInPreferQualityOverSpeedEnabled() {
        return this.f33463c.isInPreferQualityOverSpeedEnabled();
    }

    public boolean isLowQualityImageEnabled() {
        return this.f33463c.isLowQualityImageEnabled();
    }

    public boolean isMobileDataPauseDownloadEnabled() {
        return this.f33463c.isMobileDataPauseDownloadEnabled();
    }

    public boolean isPauseDownloadEnabled() {
        return this.f33463c.isPauseDownloadEnabled();
    }

    public boolean isPauseLoadEnabled() {
        return this.f33463c.isPauseLoadEnabled();
    }

    @NonNull
    public a setBitmapPool(@NonNull od.a aVar) {
        if (aVar != null) {
            od.a aVar2 = this.f33465e;
            this.f33465e = aVar;
            aVar2.close();
            e.w("Configuration", "bitmapPool=%s", this.f33465e.toString());
        }
        return this;
    }

    @NonNull
    public a setDecoder(@NonNull i iVar) {
        if (iVar != null) {
            this.f33469i = iVar;
            e.w("Configuration", "decoder=%s", iVar.toString());
        }
        return this;
    }

    @NonNull
    public a setDefaultDisplayer(@NonNull rd.b bVar) {
        if (bVar != null) {
            this.f33472l = bVar;
            e.w("Configuration", "defaultDisplayer=%s", bVar.toString());
        }
        return this;
    }

    @NonNull
    public a setDiskCache(@NonNull od.c cVar) {
        if (cVar != null) {
            od.c cVar2 = this.f33464d;
            this.f33464d = cVar;
            cVar2.close();
            e.w("Configuration", "diskCache=%s", this.f33464d.toString());
        }
        return this;
    }

    @NonNull
    public a setDownloader(@NonNull sd.e eVar) {
        if (eVar != null) {
            this.f33470j = eVar;
            e.w("Configuration", "downloader=%s", eVar.toString());
        }
        return this;
    }

    @NonNull
    public a setErrorTracker(@NonNull nd.b bVar) {
        if (bVar != null) {
            this.f33480t = bVar;
            e.w("Configuration", "errorTracker=%s", bVar.toString());
        }
        return this;
    }

    @NonNull
    public a setExecutor(@NonNull a0 a0Var) {
        if (a0Var != null) {
            a0 a0Var2 = this.f33476p;
            this.f33476p = a0Var;
            a0Var2.shutdown();
            e.w("Configuration", "executor=%s", this.f33476p.toString());
        }
        return this;
    }

    @NonNull
    public a setFreeRideManager(@NonNull p pVar) {
        if (pVar != null) {
            this.f33477q = pVar;
            e.w("Configuration", "freeRideManager=%s", pVar.toString());
        }
        return this;
    }

    @NonNull
    public a setHelperFactory(@NonNull net.mikaelzero.mojito.view.sketch.core.request.q qVar) {
        if (qVar != null) {
            this.f33478r = qVar;
            e.w("Configuration", "helperFactory=%s", qVar.toString());
        }
        return this;
    }

    @NonNull
    public a setHttpStack(@NonNull sd.a aVar) {
        if (aVar != null) {
            this.f33468h = aVar;
            e.w("Configuration", "httpStack=", aVar.toString());
        }
        return this;
    }

    @NonNull
    public a setInPreferQualityOverSpeedEnabled(boolean z10) {
        if (this.f33463c.isInPreferQualityOverSpeedEnabled() != z10) {
            this.f33463c.setInPreferQualityOverSpeedEnabled(z10);
            e.w("Configuration", "inPreferQualityOverSpeed=%s", Boolean.valueOf(z10));
        }
        return this;
    }

    @NonNull
    public a setLowQualityImageEnabled(boolean z10) {
        if (this.f33463c.isLowQualityImageEnabled() != z10) {
            this.f33463c.setLowQualityImageEnabled(z10);
            e.w("Configuration", "lowQualityImage=%s", Boolean.valueOf(z10));
        }
        return this;
    }

    @NonNull
    public a setMemoryCache(@NonNull g gVar) {
        if (gVar != null) {
            g gVar2 = this.f33466f;
            this.f33466f = gVar;
            gVar2.close();
            e.w("Configuration", "memoryCache=", gVar.toString());
        }
        return this;
    }

    @NonNull
    public a setMobileDataPauseDownloadEnabled(boolean z10) {
        if (isMobileDataPauseDownloadEnabled() != z10) {
            this.f33463c.setMobileDataPauseDownloadEnabled(this, z10);
            e.w("Configuration", "mobileDataPauseDownload=%s", Boolean.valueOf(isMobileDataPauseDownloadEnabled()));
        }
        return this;
    }

    @NonNull
    public a setOrientationCorrector(@NonNull j jVar) {
        if (jVar != null) {
            this.f33471k = jVar;
            e.w("Configuration", "orientationCorrector=%s", jVar.toString());
        }
        return this;
    }

    @NonNull
    public a setPauseDownloadEnabled(boolean z10) {
        if (this.f33463c.isPauseDownloadEnabled() != z10) {
            this.f33463c.setPauseDownloadEnabled(z10);
            e.w("Configuration", "pauseDownload=%s", Boolean.valueOf(z10));
        }
        return this;
    }

    @NonNull
    public a setPauseLoadEnabled(boolean z10) {
        if (this.f33463c.isPauseLoadEnabled() != z10) {
            this.f33463c.setPauseLoadEnabled(z10);
            e.w("Configuration", "pauseLoad=%s", Boolean.valueOf(z10));
        }
        return this;
    }

    @NonNull
    public a setProcessedImageCache(@NonNull o oVar) {
        if (oVar != null) {
            this.f33467g = oVar;
            e.w("Configuration", "processedCache=", oVar.toString());
        }
        return this;
    }

    @NonNull
    public a setRequestFactory(@NonNull b0 b0Var) {
        if (b0Var != null) {
            this.f33479s = b0Var;
            e.w("Configuration", "requestFactory=%s", b0Var.toString());
        }
        return this;
    }

    @NonNull
    public a setResizeCalculator(@NonNull net.mikaelzero.mojito.view.sketch.core.decode.q qVar) {
        if (qVar != null) {
            this.f33474n = qVar;
            e.w("Configuration", "resizeCalculator=%s", qVar.toString());
        }
        return this;
    }

    @NonNull
    public a setResizeProcessor(@NonNull ud.a aVar) {
        if (aVar != null) {
            this.f33473m = aVar;
            e.w("Configuration", "resizeProcessor=%s", aVar.toString());
        }
        return this;
    }

    @NonNull
    public a setSizeCalculator(@NonNull k kVar) {
        if (kVar != null) {
            this.f33475o = kVar;
            e.w("Configuration", "sizeCalculator=%s", kVar.toString());
        }
        return this;
    }

    @NonNull
    public String toString() {
        return "Configuration: \nuriModelManager：" + this.f33462b.toString() + "\noptionsFilterManager：" + this.f33463c.toString() + "\ndiskCache：" + this.f33464d.toString() + "\nbitmapPool：" + this.f33465e.toString() + "\nmemoryCache：" + this.f33466f.toString() + "\nprocessedImageCache：" + this.f33467g.toString() + "\nhttpStack：" + this.f33468h.toString() + "\ndecoder：" + this.f33469i.toString() + "\ndownloader：" + this.f33470j.toString() + "\norientationCorrector：" + this.f33471k.toString() + "\ndefaultDisplayer：" + this.f33472l.toString() + "\nresizeProcessor：" + this.f33473m.toString() + "\nresizeCalculator：" + this.f33474n.toString() + "\nsizeCalculator：" + this.f33475o.toString() + "\nfreeRideManager：" + this.f33477q.toString() + "\nexecutor：" + this.f33476p.toString() + "\nhelperFactory：" + this.f33478r.toString() + "\nrequestFactory：" + this.f33479s.toString() + "\nerrorTracker：" + this.f33480t.toString() + "\npauseDownload：" + this.f33463c.isPauseDownloadEnabled() + "\npauseLoad：" + this.f33463c.isPauseLoadEnabled() + "\nlowQualityImage：" + this.f33463c.isLowQualityImageEnabled() + "\ninPreferQualityOverSpeed：" + this.f33463c.isInPreferQualityOverSpeedEnabled() + "\nmobileDataPauseDownload：" + isMobileDataPauseDownloadEnabled();
    }
}
