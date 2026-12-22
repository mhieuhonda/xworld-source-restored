package sn;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;
import sn.j;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final kotlin.i f45733e = kotlin.j.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0() { // from class: sn.i
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return j.b();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Timer f45735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45736c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f45734a = new q();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f45737d = 10;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final j getInstance() {
            return (j) j.f45733e.getValue();
        }

        public a() {
        }
    }

    public static final class b extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f45738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ j f45739b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f45740c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ View f45741d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f45742e;

        public b(View view, j jVar, ViewGroup viewGroup, View view2, int i10) {
            this.f45738a = view;
            this.f45739b = jVar;
            this.f45740c = viewGroup;
            this.f45741d = view2;
            this.f45742e = i10;
        }

        public static final void b(j jVar, ViewGroup viewGroup, View view, View view2, int i10) {
            jVar.f45736c++;
            if (jVar.f45736c <= jVar.f45737d) {
                jVar.addImageView(viewGroup, view, view2, i10);
                return;
            }
            Timer timer = jVar.f45735b;
            if (timer != null) {
                timer.cancel();
            }
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            final View view = this.f45738a;
            final j jVar = this.f45739b;
            final ViewGroup viewGroup = this.f45740c;
            final View view2 = this.f45741d;
            final int i10 = this.f45742e;
            view.post(new Runnable() { // from class: sn.k
                @Override // java.lang.Runnable
                public final void run() {
                    j.b.b(jVar, viewGroup, view, view2, i10);
                }
            });
        }
    }

    public static final j b() {
        return new j();
    }

    public static /* synthetic */ void setGoldPathFactor$default(j jVar, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        jVar.setGoldPathFactor(i10, i11);
    }

    public final void addImageView(@NotNull ViewGroup parent, View view, View view2, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ImageView imageView = new ImageView(parent.getContext());
        imageView.setTag("goldAnimator");
        imageView.setImageResource(i10);
        this.f45734a.start(parent, imageView, view, view2);
    }

    public final void c(ViewGroup viewGroup, View view, View view2, int i10) {
        if (viewGroup == null || view == null || view2 == null || view.getVisibility() != 0) {
            return;
        }
        this.f45736c = 0;
        Timer timer = this.f45735b;
        if (timer != null) {
            Intrinsics.checkNotNull(timer);
            timer.cancel();
            this.f45735b = null;
        }
        Timer timer2 = new Timer();
        this.f45735b = timer2;
        Intrinsics.checkNotNull(timer2);
        timer2.scheduleAtFixedRate(new b(view, this, viewGroup, view2, i10), 0L, 50L);
    }

    public final void clearAnimation(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        this.f45734a.setGoldTotalCount(this.f45737d);
        for (int i10 = 0; i10 < childCount; i10++) {
            try {
                View childAt = viewGroup.getChildAt(i10);
                if ((childAt != null ? childAt.getTag() : null) != null && z.equals("goldAnimator", (String) childAt.getTag(), true)) {
                    childAt.clearAnimation();
                    viewGroup.removeView(childAt);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public final void setGoldListener(l lVar) {
        this.f45734a.setGoldListener(lVar);
    }

    public final void setGoldPathFactor(int i10, int i11) {
        this.f45734a.setGoldPathFactor(i10, i11);
    }

    public final void setGoldTotalCount(int i10) {
        this.f45737d = i10;
        this.f45734a.setGoldTotalCount(i10);
    }

    public final void showViewAnimation(ViewGroup viewGroup, View view, View view2, int i10) {
        try {
            c(viewGroup, view, view2, i10);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
