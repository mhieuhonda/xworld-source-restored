package tech.sud.runtime.core;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import tech.sud.runtime.core.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes8.dex */
public class a extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f46412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f46413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final tech.sud.runtime.component.e.d f46414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final tech.sud.runtime.component.e.b f46415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f46416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f46417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f46418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f46419h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f46420i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f46421j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f46422k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final tech.sud.runtime.component.i.b f46423l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final g f46424m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private tech.sud.runtime.component.c.h f46425n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private tech.sud.runtime.component.a.a f46426o;

    public a(Context context, int i10, g gVar, boolean z10, int i11, String str, tech.sud.runtime.component.d.a aVar, Integer num) {
        View view;
        super(context);
        this.f46416e = false;
        this.f46417f = false;
        this.f46418g = true;
        this.f46419h = false;
        this.f46420i = -1;
        this.f46421j = 0;
        this.f46422k = 0;
        this.f46425n = new tech.sud.runtime.component.c.h();
        this.f46424m = gVar;
        this.f46417f = (i10 & 16) != 0;
        int i12 = i10 & 2;
        this.f46418g = i12 != 0;
        this.f46419h = (i10 & 64) != 0;
        this.f46416e = (i10 & 128) != 0;
        i iVar = new i(gVar, context, new i.a() { // from class: tech.sud.runtime.core.a.1
            @Override // tech.sud.runtime.core.i.a
            public void a() {
                a aVar2 = a.this;
                aVar2.a(aVar2.getContext());
            }
        });
        this.f46412a = iVar;
        this.f46423l = new tech.sud.runtime.component.i.b(iVar, gVar);
        if (i12 != 0) {
            f fVar = new f(gVar, context);
            fVar.setOpaque((i10 & 1) == 0);
            fVar.setExternalInterface(aVar);
            this.f46413b = fVar;
            view = fVar;
        } else {
            e eVar = new e(gVar, context, (i10 & 1) != 0);
            this.f46413b = eVar;
            view = eVar;
        }
        iVar.a(view);
        tech.sud.runtime.component.e.d dVar = new tech.sud.runtime.component.e.d(context, gVar);
        this.f46414c = dVar;
        iVar.addView(dVar);
        iVar.a(dVar);
        this.f46413b.a().a(dVar);
        this.f46426o = new tech.sud.runtime.component.a.a(context, iVar, i11, str, z10);
        this.f46425n.a(context, gVar);
        j();
        iVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(iVar);
        this.f46415d = new tech.sud.runtime.component.e.b(iVar, gVar, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j() {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tech.sud.runtime.core.a.j():void");
    }

    public tech.sud.runtime.component.e.d b() {
        return this.f46414c;
    }

    public i c() {
        return this.f46412a;
    }

    public tech.sud.runtime.component.e.b d() {
        return this.f46415d;
    }

    public c e() {
        return this.f46413b;
    }

    public void f() {
        a(getContext());
        this.f46413b.onResume();
    }

    public void g() {
        this.f46413b.onPause();
    }

    public void h() {
        this.f46413b.a().a();
        this.f46423l.a();
        this.f46412a.a();
        tech.sud.runtime.component.a.a aVar = this.f46426o;
        if (aVar != null) {
            aVar.a();
            this.f46426o = null;
        }
        this.f46414c.a();
        this.f46415d.a();
    }

    public tech.sud.runtime.component.a.a i() {
        return this.f46426o;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        if (i10 == this.f46421j && i11 == this.f46422k) {
            return;
        }
        this.f46421j = i10;
        this.f46422k = i11;
        post(new Runnable() { // from class: tech.sud.runtime.core.a.2
            @Override // java.lang.Runnable
            public void run() {
                a.this.j();
            }
        });
        super.onSizeChanged(i10, i11, i12, i13);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (z10) {
            a(getContext());
        }
    }

    public tech.sud.runtime.component.i.b a() {
        return this.f46423l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context) {
        a(context, false);
    }

    private void a(Context context, boolean z10) {
        if (this.f46416e) {
            return;
        }
        View decorView = tech.sud.runtime.component.h.c.a(context).getWindow().getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        boolean z11 = this.f46418g;
        int i10 = z11 ? 1028 : 0;
        if (this.f46417f) {
            i10 = z11 ? i10 | 4866 : i10 | 4098;
        }
        if (systemUiVisibility == i10) {
            return;
        }
        decorView.setSystemUiVisibility(i10);
    }
}
