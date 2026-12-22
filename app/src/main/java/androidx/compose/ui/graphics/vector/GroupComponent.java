package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.a1;
import androidx.compose.ui.graphics.a6;
import androidx.compose.ui.graphics.b2;
import androidx.compose.ui.graphics.c5;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.u4;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class GroupComponent extends j {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f8892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f8893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f8896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8897g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c5 f8898h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function1 f8899i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function1 f8900j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f8901k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f8902l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f8903m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f8904n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f8905o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f8906p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f8907q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f8908r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f8909s;

    public GroupComponent() {
        super(null);
        this.f8893c = new ArrayList();
        this.f8894d = true;
        this.f8895e = b2.Companion.m2349getUnspecified0d7_KjU();
        this.f8896f = o.getEmptyPath();
        this.f8897g = true;
        this.f8900j = new Function1<j, Unit>() { // from class: androidx.compose.ui.graphics.vector.GroupComponent$wrappedListener$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(j jVar) {
                invoke2(jVar);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull j jVar) {
                this.this$0.e(jVar);
                Function1<j, Unit> invalidateListener$ui_release = this.this$0.getInvalidateListener$ui_release();
                if (invalidateListener$ui_release != null) {
                    invalidateListener$ui_release.invoke(jVar);
                }
            }
        };
        this.f8901k = "";
        this.f8905o = 1.0f;
        this.f8906p = 1.0f;
        this.f8909s = true;
    }

    public final boolean a() {
        return !this.f8896f.isEmpty();
    }

    public final void b() {
        this.f8894d = false;
        this.f8895e = b2.Companion.m2349getUnspecified0d7_KjU();
    }

    public final void c(q1 q1Var) {
        if (this.f8894d && q1Var != null) {
            if (q1Var instanceof a6) {
                d(((a6) q1Var).m2298getValue0d7_KjU());
            } else {
                b();
            }
        }
    }

    public final void d(long j10) {
        if (this.f8894d) {
            b2.a aVar = b2.Companion;
            if (j10 != aVar.m2349getUnspecified0d7_KjU()) {
                if (this.f8895e == aVar.m2349getUnspecified0d7_KjU()) {
                    this.f8895e = j10;
                } else {
                    if (o.m2792rgbEqualOWjLjI(this.f8895e, j10)) {
                        return;
                    }
                    b();
                }
            }
        }
    }

    @Override // androidx.compose.ui.graphics.vector.j
    public void draw(@NotNull a4.i iVar) {
        if (this.f8909s) {
            g();
            this.f8909s = false;
        }
        if (this.f8897g) {
            f();
            this.f8897g = false;
        }
        a4.f drawContext = iVar.getDrawContext();
        long jMo39getSizeNHjbRc = drawContext.mo39getSizeNHjbRc();
        drawContext.getCanvas().save();
        a4.l transform = drawContext.getTransform();
        float[] fArr = this.f8892b;
        if (fArr != null) {
            transform.mo47transform58bKbWc(u4.m2732boximpl(fArr).m2755unboximpl());
        }
        c5 c5Var = this.f8898h;
        if (a() && c5Var != null) {
            a4.k.c(transform, c5Var, 0, 2, null);
        }
        List list = this.f8893c;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((j) list.get(i10)).draw(iVar);
        }
        drawContext.getCanvas().restore();
        drawContext.mo40setSizeuvyYCjk(jMo39getSizeNHjbRc);
    }

    public final void e(j jVar) {
        if (jVar instanceof PathComponent) {
            PathComponent pathComponent = (PathComponent) jVar;
            c(pathComponent.getFill());
            c(pathComponent.getStroke());
        } else if (jVar instanceof GroupComponent) {
            GroupComponent groupComponent = (GroupComponent) jVar;
            if (groupComponent.f8894d && this.f8894d) {
                d(groupComponent.f8895e);
            } else {
                b();
            }
        }
    }

    public final void f() {
        if (a()) {
            c5 c5VarPath = this.f8898h;
            if (c5VarPath == null) {
                c5VarPath = a1.Path();
                this.f8898h = c5VarPath;
            }
            i.toPath(this.f8896f, c5VarPath);
        }
    }

    public final void g() {
        float[] fArrM2734constructorimpl$default = this.f8892b;
        if (fArrM2734constructorimpl$default == null) {
            fArrM2734constructorimpl$default = u4.m2734constructorimpl$default(null, 1, null);
            this.f8892b = fArrM2734constructorimpl$default;
        } else {
            u4.m2743resetimpl(fArrM2734constructorimpl$default);
        }
        float[] fArr = fArrM2734constructorimpl$default;
        u4.m2754translateimpl$default(fArr, this.f8903m + this.f8907q, this.f8904n + this.f8908r, 0.0f, 4, null);
        u4.m2746rotateZimpl(fArr, this.f8902l);
        u4.m2747scaleimpl(fArr, this.f8905o, this.f8906p, 1.0f);
        u4.m2754translateimpl$default(fArr, -this.f8903m, -this.f8904n, 0.0f, 4, null);
    }

    @NotNull
    public final List<f> getClipPathData() {
        return this.f8896f;
    }

    @Override // androidx.compose.ui.graphics.vector.j
    public Function1<j, Unit> getInvalidateListener$ui_release() {
        return this.f8899i;
    }

    @NotNull
    public final String getName() {
        return this.f8901k;
    }

    public final int getNumChildren() {
        return this.f8893c.size();
    }

    public final float getPivotX() {
        return this.f8903m;
    }

    public final float getPivotY() {
        return this.f8904n;
    }

    public final float getRotation() {
        return this.f8902l;
    }

    public final float getScaleX() {
        return this.f8905o;
    }

    public final float getScaleY() {
        return this.f8906p;
    }

    /* JADX INFO: renamed from: getTintColor-0d7_KjU, reason: not valid java name */
    public final long m2759getTintColor0d7_KjU() {
        return this.f8895e;
    }

    public final float getTranslationX() {
        return this.f8907q;
    }

    public final float getTranslationY() {
        return this.f8908r;
    }

    public final void insertAt(int i10, @NotNull j jVar) {
        if (i10 < getNumChildren()) {
            this.f8893c.set(i10, jVar);
        } else {
            this.f8893c.add(jVar);
        }
        e(jVar);
        jVar.setInvalidateListener$ui_release(this.f8900j);
        invalidate();
    }

    public final boolean isTintable() {
        return this.f8894d;
    }

    public final void move(int i10, int i11, int i12) {
        int i13 = 0;
        if (i10 > i11) {
            while (i13 < i12) {
                j jVar = (j) this.f8893c.get(i10);
                this.f8893c.remove(i10);
                this.f8893c.add(i11, jVar);
                i11++;
                i13++;
            }
        } else {
            while (i13 < i12) {
                j jVar2 = (j) this.f8893c.get(i10);
                this.f8893c.remove(i10);
                this.f8893c.add(i11 - 1, jVar2);
                i13++;
            }
        }
        invalidate();
    }

    public final void remove(int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (i10 < this.f8893c.size()) {
                ((j) this.f8893c.get(i10)).setInvalidateListener$ui_release(null);
                this.f8893c.remove(i10);
            }
        }
        invalidate();
    }

    public final void setClipPathData(@NotNull List<? extends f> list) {
        this.f8896f = list;
        this.f8897g = true;
        invalidate();
    }

    @Override // androidx.compose.ui.graphics.vector.j
    public void setInvalidateListener$ui_release(Function1<? super j, Unit> function1) {
        this.f8899i = function1;
    }

    public final void setName(@NotNull String str) {
        this.f8901k = str;
        invalidate();
    }

    public final void setPivotX(float f10) {
        this.f8903m = f10;
        this.f8909s = true;
        invalidate();
    }

    public final void setPivotY(float f10) {
        this.f8904n = f10;
        this.f8909s = true;
        invalidate();
    }

    public final void setRotation(float f10) {
        this.f8902l = f10;
        this.f8909s = true;
        invalidate();
    }

    public final void setScaleX(float f10) {
        this.f8905o = f10;
        this.f8909s = true;
        invalidate();
    }

    public final void setScaleY(float f10) {
        this.f8906p = f10;
        this.f8909s = true;
        invalidate();
    }

    public final void setTranslationX(float f10) {
        this.f8907q = f10;
        this.f8909s = true;
        invalidate();
    }

    public final void setTranslationY(float f10) {
        this.f8908r = f10;
        this.f8909s = true;
        invalidate();
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("VGroup: ");
        sb2.append(this.f8901k);
        List list = this.f8893c;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            j jVar = (j) list.get(i10);
            sb2.append("\t");
            sb2.append(jVar.toString());
            sb2.append(he.f.LINE_SEPARATOR_UNIX);
        }
        return sb2.toString();
    }
}
