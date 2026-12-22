package b5;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.collection.l0;
import androidx.collection.t;
import b5.h;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.face.ModuleDescriptor;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f16099a = new t(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ExecutorService f16100b = i.a("fonts-androidx", 10, ModuleDescriptor.MODULE_VERSION);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f16101c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l0 f16102d = new l0();

    public class a implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f16103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f16104b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ f f16105c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f16106d;

        public a(String str, Context context, f fVar, int i10) {
            this.f16103a = str;
            this.f16104b = context;
            this.f16105c = fVar;
            this.f16106d = i10;
        }

        @Override // java.util.concurrent.Callable
        public e call() {
            return g.c(this.f16103a, this.f16104b, this.f16105c, this.f16106d);
        }
    }

    public class b implements androidx.core.util.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b5.a f16107a;

        public b(b5.a aVar) {
            this.f16107a = aVar;
        }

        @Override // androidx.core.util.b
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f16107a.b(eVar);
        }
    }

    public class c implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f16108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f16109b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ f f16110c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f16111d;

        public c(String str, Context context, f fVar, int i10) {
            this.f16108a = str;
            this.f16109b = context;
            this.f16110c = fVar;
            this.f16111d = i10;
        }

        @Override // java.util.concurrent.Callable
        public e call() {
            try {
                return g.c(this.f16108a, this.f16109b, this.f16110c, this.f16111d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    public class d implements androidx.core.util.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f16112a;

        public d(String str) {
            this.f16112a = str;
        }

        @Override // androidx.core.util.b
        public void accept(e eVar) {
            synchronized (g.f16101c) {
                try {
                    l0 l0Var = g.f16102d;
                    ArrayList arrayList = (ArrayList) l0Var.get(this.f16112a);
                    if (arrayList == null) {
                        return;
                    }
                    l0Var.remove(this.f16112a);
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        ((androidx.core.util.b) arrayList.get(i10)).accept(eVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static String a(f fVar, int i10) {
        return fVar.b() + "-" + i10;
    }

    public static int b(h.a aVar) {
        int i10 = 1;
        if (aVar.getStatusCode() != 0) {
            return aVar.getStatusCode() != 1 ? -3 : -2;
        }
        h.b[] fonts = aVar.getFonts();
        if (fonts != null && fonts.length != 0) {
            i10 = 0;
            for (h.b bVar : fonts) {
                int resultCode = bVar.getResultCode();
                if (resultCode != 0) {
                    if (resultCode < 0) {
                        return -3;
                    }
                    return resultCode;
                }
            }
        }
        return i10;
    }

    public static e c(String str, Context context, f fVar, int i10) {
        t tVar = f16099a;
        Typeface typeface = (Typeface) tVar.get(str);
        if (typeface != null) {
            return new e(typeface);
        }
        try {
            h.a aVarE = b5.e.e(context, fVar, null);
            int iB = b(aVarE);
            if (iB != 0) {
                return new e(iB);
            }
            Typeface typefaceCreateFromFontInfo = androidx.core.graphics.g.createFromFontInfo(context, null, aVarE.getFonts(), i10);
            if (typefaceCreateFromFontInfo == null) {
                return new e(-3);
            }
            tVar.put(str, typefaceCreateFromFontInfo);
            return new e(typefaceCreateFromFontInfo);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }

    public static Typeface d(Context context, f fVar, int i10, Executor executor, b5.a aVar) {
        String strA = a(fVar, i10);
        Typeface typeface = (Typeface) f16099a.get(strA);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(aVar);
        synchronized (f16101c) {
            try {
                l0 l0Var = f16102d;
                ArrayList arrayList = (ArrayList) l0Var.get(strA);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                l0Var.put(strA, arrayList2);
                c cVar = new c(strA, context, fVar, i10);
                if (executor == null) {
                    executor = f16100b;
                }
                i.c(executor, cVar, new d(strA));
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static Typeface e(Context context, f fVar, b5.a aVar, int i10, int i11) {
        String strA = a(fVar, i10);
        Typeface typeface = (Typeface) f16099a.get(strA);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        if (i11 == -1) {
            e eVarC = c(strA, context, fVar, i10);
            aVar.b(eVarC);
            return eVarC.f16113a;
        }
        try {
            e eVar = (e) i.d(f16100b, new a(strA, context, fVar, i10), i11);
            aVar.b(eVar);
            return eVar.f16113a;
        } catch (InterruptedException unused) {
            aVar.b(new e(-3));
            return null;
        }
    }

    public static void f() {
        f16099a.evictAll();
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Typeface f16113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f16114b;

        public e(int i10) {
            this.f16113a = null;
            this.f16114b = i10;
        }

        public boolean a() {
            return this.f16114b == 0;
        }

        public e(Typeface typeface) {
            this.f16113a = typeface;
            this.f16114b = 0;
        }
    }
}
