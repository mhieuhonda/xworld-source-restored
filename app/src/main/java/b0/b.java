package b0;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.widget.ImageView;
import j$.util.DesugarCollections;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public static final j0 f16022Sudchar = new j0(Looper.getMainLooper());
    public static volatile b Sudelse = null;
    public final WeakHashMap Sudbyte;
    public final ReferenceQueue Sudcase;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final List f16023Suddo;
    public final c Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final Context f16024Sudif;
    public final s Sudint;
    public final q0 Sudnew;
    public final WeakHashMap Sudtry;

    public b(Context context, c cVar, s sVar, q0 q0Var) {
        this.f16024Sudif = context;
        this.Sudfor = cVar;
        this.Sudint = sVar;
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(new s0(context));
        arrayList.add(new g(context));
        arrayList.add(new l0(context));
        arrayList.add(new n(context));
        arrayList.add(new t(context));
        arrayList.add(new f(context));
        arrayList.add(new c0(cVar.Sudfor, q0Var));
        this.f16023Suddo = DesugarCollections.unmodifiableList(arrayList);
        this.Sudnew = q0Var;
        this.Sudtry = new WeakHashMap();
        this.Sudbyte = new WeakHashMap();
        ReferenceQueue referenceQueue = new ReferenceQueue();
        this.Sudcase = referenceQueue;
        new p0(referenceQueue, f16022Sudchar).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Suddo(Bitmap bitmap, int i10, v vVar, Exception exc) {
        if (vVar.Sudcase) {
            return;
        }
        if (!vVar.Sudbyte) {
            this.Sudtry.remove(vVar.Sudif());
        }
        if (bitmap == null) {
            vVar.Suddo();
            return;
        }
        if (i10 == 0) {
            throw new AssertionError("LoadedFrom cannot be null.");
        }
        h hVar = (h) vVar;
        ImageView imageView = (ImageView) hVar.Sudfor.get();
        if (imageView == null) {
            return;
        }
        k.Suddo(imageView, hVar.f16068Suddo.f16024Sudif, bitmap, i10);
    }

    public final void Suddo(Object obj) {
        u0.Suddo();
        v vVar = (v) this.Sudtry.remove(obj);
        if (vVar != null) {
            ((h) vVar).Sudcase = true;
            b0 b0Var = this.Sudfor.Sudcase;
            b0Var.sendMessage(b0Var.obtainMessage(2, vVar));
        }
        if (obj instanceof ImageView) {
            if (this.Sudbyte.remove((ImageView) obj) != null) {
                throw new ClassCastException();
            }
        }
    }
}
