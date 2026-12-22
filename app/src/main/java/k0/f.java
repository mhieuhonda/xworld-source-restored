package k0;

import Sudif.Sudtry;
import android.content.Context;
import j$.util.Objects;
import java.lang.reflect.InvocationTargetException;
import u.o;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public static volatile f f29826Sudchar;
    public final v.e Sudbyte;
    public final Context Sudcase;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final u.a f29827Suddo;
    public final o0.c Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final o f29828Sudif;
    public final h1.b Sudint;
    public final d0.f Sudnew;
    public final d0.c Sudtry;

    /* JADX WARN: Multi-variable type inference failed */
    public f(Context context, u.a aVar, o oVar, o0.c cVar, h1.b bVar, d0.f fVar, d0.c cVar2, v.e eVar) {
        this.Sudcase = context;
        this.f29827Suddo = aVar;
        this.f29828Sudif = oVar;
        this.Sudfor = cVar;
        this.Sudint = bVar;
        this.Sudnew = fVar;
        this.Sudtry = cVar2;
        this.Sudbyte = eVar;
        try {
            cVar = (o0.d) o0.c.class.getMethod("createRemitSelf", null).invoke(cVar, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        Objects.toString(cVar);
        aVar.f46605Sudchar = cVar;
    }

    public static f Suddo() {
        if (f29826Sudchar == null) {
            synchronized (f.class) {
                try {
                    if (f29826Sudchar == null) {
                        Context context = Sudtry.f76Suddo;
                        if (context == null) {
                            throw new IllegalStateException("context == null");
                        }
                        Context applicationContext = context.getApplicationContext();
                        u.a aVar = new u.a();
                        o oVar = new o();
                        o0.c cVar = new o0.c(applicationContext);
                        h1.b bVar = new h1.b();
                        f fVar = new f(applicationContext, aVar, oVar, cVar, bVar, new d0.f(), new d0.c(), new v.e());
                        Objects.toString(cVar);
                        Objects.toString(bVar);
                        f29826Sudchar = fVar;
                    }
                } finally {
                }
            }
        }
        return f29826Sudchar;
    }
}
