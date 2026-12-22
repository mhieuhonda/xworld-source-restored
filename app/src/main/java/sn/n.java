package sn;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;
import sn.n;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f45751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f45752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f45753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Timer f45755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f45756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f45757g;

    public static final class a extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f45758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ n f45759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f45760c;

        public a(View view, n nVar, View view2) {
            this.f45758a = view;
            this.f45759b = nVar;
            this.f45760c = view2;
        }

        public static final void b(n nVar, View view, View view2) {
            nVar.f45756f++;
            if (nVar.f45756f <= nVar.f45757g) {
                nVar.a(view, view2);
                return;
            }
            Timer timer = nVar.f45755e;
            if (timer != null) {
                timer.cancel();
            }
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            final View view = this.f45758a;
            final n nVar = this.f45759b;
            final View view2 = this.f45760c;
            view.post(new Runnable() { // from class: sn.m
                @Override // java.lang.Runnable
                public final void run() {
                    n.a.b(nVar, view, view2);
                }
            });
        }
    }

    public n(@NotNull ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.f45751a = parent;
        this.f45752b = i10;
        this.f45753c = new o(parent);
        this.f45754d = "goldMoveAnimation";
        this.f45757g = 10;
    }

    public static /* synthetic */ void clearAnimation$default(n nVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        nVar.clearAnimation(z10);
    }

    public static /* synthetic */ void setGoldPathFactor$default(n nVar, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        nVar.setGoldPathFactor(i10, i11);
    }

    public static /* synthetic */ void showViewAnimation$default(n nVar, View view, View view2, s sVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            sVar = null;
        }
        nVar.showViewAnimation(view, view2, sVar);
    }

    public final void a(View view, View view2) {
        ImageView imageView = new ImageView(this.f45751a.getContext());
        imageView.setTag(this.f45754d);
        imageView.setImageResource(this.f45752b);
        this.f45753c.start(imageView, view, view2);
    }

    public final void b(View view, View view2) {
        if (view == null || view2 == null || view.getVisibility() != 0) {
            return;
        }
        this.f45756f = 0;
        Timer timer = this.f45755e;
        if (timer != null) {
            timer.cancel();
        }
        this.f45755e = null;
        Timer timer2 = new Timer();
        this.f45755e = timer2;
        timer2.schedule(new a(view, this, view2), 0L, 50L);
    }

    public final void clearAnimation(boolean z10) {
        int childCount = this.f45751a.getChildCount();
        int i10 = 0;
        while (true) {
            if (i10 >= childCount) {
                break;
            }
            try {
                View childAt = this.f45751a.getChildAt(i10);
                Object tag = childAt != null ? childAt.getTag() : null;
                String str = tag instanceof String ? (String) tag : null;
                if (str != null && z.equals(this.f45754d, str, true)) {
                    childAt.clearAnimation();
                    this.f45751a.removeView(childAt);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            i10++;
        }
        if (z10) {
            this.f45753c.clear();
        }
        Timer timer = this.f45755e;
        if (timer != null) {
            timer.cancel();
        }
        this.f45755e = null;
    }

    public final void setGoldPathFactor(int i10, int i11) {
        this.f45753c.setPathFactor(i10, i11);
    }

    public final void setGoldTotalCount(int i10) {
        this.f45757g = i10;
        this.f45753c.setTotalCount(i10);
    }

    public final void showViewAnimation(View view, View view2, s sVar) {
        if (view == null || view2 == null) {
            return;
        }
        try {
            this.f45753c.setPathListener(sVar);
            b(view, view2);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
