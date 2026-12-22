package tech.sud.runtime.core;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
class i extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f46486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f46487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f46488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f46489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f46490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f46491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Window f46492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final View f46493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f46494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f46495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f46496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final g f46497l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private tech.sud.runtime.component.e.d f46498m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final a f46499n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f46500o;

    public interface a {
        void a();
    }

    public i(g gVar, Context context, a aVar) {
        super(context);
        this.f46487b = false;
        this.f46488c = 0;
        this.f46489d = 0;
        this.f46490e = 0;
        this.f46491f = 0;
        this.f46495j = 0;
        this.f46496k = new AtomicInteger(0);
        this.f46500o = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: tech.sud.runtime.core.i.2

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Rect f46502a = new Rect();

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if ((i.this.f46492g.getAttributes().flags & 512) != 0) {
                    return;
                }
                this.f46502a.setEmpty();
                i.this.f46493h.getWindowVisibleDisplayFrame(this.f46502a);
                int iHeight = this.f46502a.height();
                if (i.this.f46495j == 0) {
                    i.this.f46495j = iHeight;
                    i iVar = i.this;
                    iVar.f46494i = tech.sud.runtime.component.c.h.b(iVar.getContext());
                    return;
                }
                if (i.this.f46495j == iHeight) {
                    return;
                }
                boolean zB = tech.sud.runtime.component.c.h.b(i.this.getContext());
                if (zB != i.this.f46494i) {
                    i.this.f46495j = iHeight;
                    i.this.f46494i = zB;
                    if (i.this.f46498m != null) {
                        i.this.f46498m.b();
                    }
                    i.this.b(false);
                    return;
                }
                if (i.this.f46495j - iHeight > 200) {
                    i.this.b(true);
                } else if (iHeight - i.this.f46495j > 200) {
                    i.this.b(false);
                    i.this.f46499n.a();
                }
                i.this.f46495j = iHeight;
            }
        };
        this.f46497l = gVar;
        Window window = tech.sud.runtime.component.h.c.a(context).getWindow();
        this.f46492g = window;
        this.f46493h = window.getDecorView();
        this.f46499n = aVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        this.f46490e = i10;
        this.f46491f = i11;
        b();
    }

    private void d() {
        if ((this.f46490e == this.f46488c && this.f46491f == this.f46489d) || this.f46486a == null) {
            return;
        }
        post(new Runnable() { // from class: tech.sud.runtime.core.i.1
            @Override // java.lang.Runnable
            public void run() {
                if (i.this.c()) {
                    if ((i.this.f46490e == i.this.f46488c && i.this.f46491f == i.this.f46489d) || i.this.f46486a == null) {
                        return;
                    }
                    i.this.f46486a.setLayoutParams(new FrameLayout.LayoutParams(i.this.f46490e, i.this.f46491f));
                    i iVar = i.this;
                    iVar.f46488c = iVar.f46490e;
                    i iVar2 = i.this;
                    iVar2.f46489d = iVar2.f46491f;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c() {
        return (this.f46487b || this.f46498m.c() || this.f46496k.get() != 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z10) {
        this.f46487b = z10;
        b();
    }

    public void a(tech.sud.runtime.component.e.d dVar) {
        this.f46498m = dVar;
    }

    public void a(View view) {
        this.f46486a = view;
        addView(view);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f46500o);
    }

    public void b() {
        if (c()) {
            d();
        }
    }

    public void a() {
        removeView(this.f46486a);
        this.f46486a = null;
    }

    public void a(boolean z10) {
        this.f46496k.addAndGet(z10 ? 1 : -1);
    }
}
