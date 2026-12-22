package b5;

import android.graphics.Typeface;
import android.os.Handler;
import b5.g;
import b5.h;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h.c f16082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f16083b;

    /* JADX INFO: renamed from: b5.a$a, reason: collision with other inner class name */
    public class RunnableC0241a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h.c f16084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Typeface f16085b;

        public RunnableC0241a(h.c cVar, Typeface typeface) {
            this.f16084a = cVar;
            this.f16085b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16084a.onTypefaceRetrieved(this.f16085b);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h.c f16087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f16088b;

        public b(h.c cVar, int i10) {
            this.f16087a = cVar;
            this.f16088b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16087a.onTypefaceRequestFailed(this.f16088b);
        }
    }

    public a(h.c cVar, Handler handler) {
        this.f16082a = cVar;
        this.f16083b = handler;
    }

    public final void a(int i10) {
        this.f16083b.post(new b(this.f16082a, i10));
    }

    public void b(g.e eVar) {
        if (eVar.a()) {
            c(eVar.f16113a);
        } else {
            a(eVar.f16114b);
        }
    }

    public final void c(Typeface typeface) {
        this.f16083b.post(new RunnableC0241a(this.f16082a, typeface));
    }

    public a(h.c cVar) {
        this.f16082a = cVar;
        this.f16083b = b5.b.a();
    }
}
