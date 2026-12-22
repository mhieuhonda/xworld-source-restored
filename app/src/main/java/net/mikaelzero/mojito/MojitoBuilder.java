package net.mikaelzero.mojito;

import android.view.View;
import androidx.appcompat.app.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import jd.e;
import jd.f;
import kotlin.Unit;
import kotlin.collections.e0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.mikaelzero.mojito.bean.ActivityConfig;
import net.mikaelzero.mojito.bean.ViewParams;
import net.mikaelzero.mojito.interfaces.ActivityCoverLoader;
import net.mikaelzero.mojito.interfaces.IIndicator;
import net.mikaelzero.mojito.interfaces.IProgress;
import net.mikaelzero.mojito.interfaces.ImageViewLoadFactory;
import net.mikaelzero.mojito.interfaces.OnMojitoListener;
import net.mikaelzero.mojito.ui.ImageMojitoActivity;
import org.jetbrains.annotations.NotNull;
import ub.n;
import ub.o;
import ub.p;

/* JADX INFO: loaded from: classes7.dex */
public final class MojitoBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f33486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f33487b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f33489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33492g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f33488c = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f33493h = true;

    public static final class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0 f33494a;

        public a(Function0<? extends jd.c> function0) {
            this.f33494a = function0;
        }

        @Override // jd.e
        public /* bridge */ /* synthetic */ Object providerInstance() {
            providerInstance();
            return null;
        }

        @Override // jd.e
        @NotNull
        public jd.c providerInstance() {
            d0.a(this.f33494a.invoke());
            return null;
        }
    }

    public static final class b implements OnMojitoListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f33495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ o f33496b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p f33497c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Function2 f33498d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Function1 f33499e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ n f33500f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Function1 f33501g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Function1 f33502h;

        public b(Function1<? super Integer, Unit> function1, o oVar, p pVar, Function2<? super MojitoView, ? super Boolean, Unit> function2, Function1<? super Integer, Unit> function12, n nVar, Function1<? super Float, Unit> function13, Function1<? super Integer, Unit> function14) {
            this.f33495a = function1;
            this.f33496b = oVar;
            this.f33497c = pVar;
            this.f33498d = function2;
            this.f33499e = function12;
            this.f33500f = nVar;
            this.f33501g = function13;
            this.f33502h = function14;
        }

        @Override // net.mikaelzero.mojito.interfaces.OnMojitoListener
        public void onClick(@NotNull View view, float f10, float f11, int i10) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f33496b.invoke(view, Float.valueOf(f10), Float.valueOf(f11), Integer.valueOf(i10));
        }

        @Override // net.mikaelzero.mojito.interfaces.OnMojitoListener
        public void onDrag(@NotNull MojitoView view, float f10, float f11) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f33500f.invoke(view, Float.valueOf(f10), Float.valueOf(f11));
        }

        @Override // net.mikaelzero.mojito.interfaces.OnMojitoListener
        public void onLongClick(FragmentActivity fragmentActivity, @NotNull View view, float f10, float f11, int i10) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f33497c.invoke(fragmentActivity, view, Float.valueOf(f10), Float.valueOf(f11), Integer.valueOf(i10));
        }

        @Override // net.mikaelzero.mojito.interfaces.OnMojitoListener
        public void onLongImageMove(float f10) {
            this.f33501g.invoke(Float.valueOf(f10));
        }

        @Override // net.mikaelzero.mojito.interfaces.OnMojitoListener
        public void onMojitoViewFinish(int i10) {
            this.f33499e.invoke(Integer.valueOf(i10));
        }

        @Override // net.mikaelzero.mojito.interfaces.OnMojitoListener
        public void onShowFinish(@NotNull MojitoView mojitoView, boolean z10) {
            Intrinsics.checkNotNullParameter(mojitoView, "mojitoView");
            this.f33498d.invoke(mojitoView, Boolean.valueOf(z10));
        }

        @Override // net.mikaelzero.mojito.interfaces.OnMojitoListener
        public void onStartAnim(int i10) {
            this.f33495a.invoke(Integer.valueOf(i10));
        }

        @Override // net.mikaelzero.mojito.interfaces.OnMojitoListener
        public void onViewPageSelected(int i10) {
            this.f33502h.invoke(Integer.valueOf(i10));
        }
    }

    public static final class c implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f33503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function1 f33504b;

        public c(Function1<? super Integer, ? extends ImageViewLoadFactory> function1, Function1<? super Integer, Boolean> function12) {
            this.f33503a = function1;
            this.f33504b = function12;
        }

        @Override // jd.f
        public boolean providerEnableTargetLoad(int i10) {
            return ((Boolean) this.f33504b.invoke(Integer.valueOf(i10))).booleanValue();
        }

        @Override // jd.f
        @NotNull
        public ImageViewLoadFactory providerLoader(int i10) {
            return (ImageViewLoadFactory) this.f33503a.invoke(Integer.valueOf(i10));
        }
    }

    public static final class d implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0 f33505a;

        public d(Function0<? extends IProgress> function0) {
            this.f33505a = function0;
        }

        @Override // jd.e
        @NotNull
        public IProgress providerInstance() {
            return (IProgress) this.f33505a.invoke();
        }
    }

    public static /* synthetic */ MojitoBuilder mojitoListener$default(MojitoBuilder mojitoBuilder, Function1 onStartAnim, o onClick, p onLongClick, Function2 onShowFinish, Function1 onMojitoViewFinish, n onDrag, Function1 onLongImageMove, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            onStartAnim = new Function1<Integer, Unit>() { // from class: net.mikaelzero.mojito.MojitoBuilder.mojitoListener.1
                public final void invoke(int i11) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i10 & 2) != 0) {
            onClick = new o() { // from class: net.mikaelzero.mojito.MojitoBuilder.mojitoListener.2
                public final void invoke(@NotNull View noName_0, float f10, float f11, int i11) {
                    Intrinsics.checkNotNullParameter(noName_0, "$noName_0");
                }

                @Override // ub.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                    invoke((View) obj2, ((Number) obj3).floatValue(), ((Number) obj4).floatValue(), ((Number) obj5).intValue());
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i10 & 4) != 0) {
            onLongClick = new p() { // from class: net.mikaelzero.mojito.MojitoBuilder.mojitoListener.3
                public final void invoke(FragmentActivity fragmentActivity, @NotNull View noName_1, float f10, float f11, int i11) {
                    Intrinsics.checkNotNullParameter(noName_1, "$noName_1");
                }

                @Override // ub.p
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                    invoke((FragmentActivity) obj2, (View) obj3, ((Number) obj4).floatValue(), ((Number) obj5).floatValue(), ((Number) obj6).intValue());
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i10 & 8) != 0) {
            onShowFinish = new Function2<MojitoView, Boolean, Unit>() { // from class: net.mikaelzero.mojito.MojitoBuilder.mojitoListener.4
                public final void invoke(@NotNull MojitoView noName_0, boolean z10) {
                    Intrinsics.checkNotNullParameter(noName_0, "$noName_0");
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(MojitoView mojitoView, Boolean bool) {
                    invoke(mojitoView, bool.booleanValue());
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i10 & 16) != 0) {
            onMojitoViewFinish = new Function1<Integer, Unit>() { // from class: net.mikaelzero.mojito.MojitoBuilder.mojitoListener.5
                public final void invoke(int i11) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i10 & 32) != 0) {
            onDrag = new n() { // from class: net.mikaelzero.mojito.MojitoBuilder.mojitoListener.6
                public final void invoke(@NotNull MojitoView noName_0, float f10, float f11) {
                    Intrinsics.checkNotNullParameter(noName_0, "$noName_0");
                }

                @Override // ub.n
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                    invoke((MojitoView) obj2, ((Number) obj3).floatValue(), ((Number) obj4).floatValue());
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i10 & 64) != 0) {
            onLongImageMove = new Function1<Float, Unit>() { // from class: net.mikaelzero.mojito.MojitoBuilder.mojitoListener.7
                public final void invoke(float f10) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Float f10) {
                    invoke(f10.floatValue());
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i10 & 128) != 0) {
            function1 = new Function1<Integer, Unit>() { // from class: net.mikaelzero.mojito.MojitoBuilder.mojitoListener.8
                public final void invoke(int i11) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }
            };
        }
        Function1 onViewPageSelected = function1;
        Intrinsics.checkNotNullParameter(onStartAnim, "onStartAnim");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onLongClick, "onLongClick");
        Intrinsics.checkNotNullParameter(onShowFinish, "onShowFinish");
        Intrinsics.checkNotNullParameter(onMojitoViewFinish, "onMojitoViewFinish");
        Intrinsics.checkNotNullParameter(onDrag, "onDrag");
        Intrinsics.checkNotNullParameter(onLongImageMove, "onLongImageMove");
        Intrinsics.checkNotNullParameter(onViewPageSelected, "onViewPageSelected");
        n nVar = onDrag;
        Function1 function12 = onLongImageMove;
        Function1 function13 = onMojitoViewFinish;
        p pVar = onLongClick;
        return mojitoBuilder.setOnMojitoListener(new b(onStartAnim, onClick, pVar, onShowFinish, function13, nVar, function12, onViewPageSelected));
    }

    public static /* synthetic */ MojitoBuilder position$default(MojitoBuilder mojitoBuilder, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = 0;
        }
        return mojitoBuilder.position(i10, i11, i12);
    }

    public final void a(List list, int i10, int i11, int i12) {
        int i13;
        if (i11 > 0 && 1 <= i11) {
            do {
                i11--;
                list.add(0, null);
            } while (1 <= i11);
        }
        if (i12 >= i10 || 1 > (i13 = (i10 - 1) - i12)) {
            return;
        }
        do {
            i13--;
            list.add(null);
        } while (1 <= i13);
    }

    @NotNull
    public final MojitoBuilder autoLoadTarget(boolean z10) {
        this.f33493h = z10;
        return this;
    }

    public final int b(int[] iArr) {
        int i10 = 0;
        if (iArr.length == 0) {
            return 0;
        }
        int i11 = iArr[0];
        int length = iArr.length;
        while (i10 < length) {
            int i12 = iArr[i10];
            i10++;
            if (i12 < i11) {
                i11 = i12;
            }
        }
        return i11;
    }

    @NotNull
    public final ActivityConfig build() {
        return new ActivityConfig(this.f33486a, this.f33487b, this.f33489d, this.f33490e, this.f33491f, this.f33492g, this.f33493h, this.f33488c);
    }

    public final int c(int[] iArr) {
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = iArr[i10];
            i10++;
            if (i12 > i11) {
                i11 = i12;
            }
        }
        return i11;
    }

    @NotNull
    public final MojitoBuilder errorDrawableResId(int i10, int i11) {
        this.f33488c.put(Integer.valueOf(i10), Integer.valueOf(i11));
        return this;
    }

    @NotNull
    public final MojitoBuilder footerSize(int i10) {
        this.f33492g = i10;
        return this;
    }

    @NotNull
    public final MojitoBuilder fragmentCoverLoader(@NotNull Function0<? extends jd.c> providerInstance) {
        Intrinsics.checkNotNullParameter(providerInstance, "providerInstance");
        return setFragmentCoverLoader(new a(providerInstance));
    }

    @NotNull
    public final MojitoBuilder headerSize(int i10) {
        this.f33491f = i10;
        return this;
    }

    @NotNull
    public final MojitoBuilder mojitoListener(@NotNull Function1<? super Integer, Unit> onStartAnim, @NotNull o onClick, @NotNull p onLongClick, @NotNull Function2<? super MojitoView, ? super Boolean, Unit> onShowFinish, @NotNull Function1<? super Integer, Unit> onMojitoViewFinish, @NotNull n onDrag, @NotNull Function1<? super Float, Unit> onLongImageMove, @NotNull Function1<? super Integer, Unit> onViewPageSelected) {
        Intrinsics.checkNotNullParameter(onStartAnim, "onStartAnim");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onLongClick, "onLongClick");
        Intrinsics.checkNotNullParameter(onShowFinish, "onShowFinish");
        Intrinsics.checkNotNullParameter(onMojitoViewFinish, "onMojitoViewFinish");
        Intrinsics.checkNotNullParameter(onDrag, "onDrag");
        Intrinsics.checkNotNullParameter(onLongImageMove, "onLongImageMove");
        Intrinsics.checkNotNullParameter(onViewPageSelected, "onViewPageSelected");
        return setOnMojitoListener(new b(onStartAnim, onClick, onLongClick, onShowFinish, onMojitoViewFinish, onDrag, onLongImageMove, onViewPageSelected));
    }

    @NotNull
    public final MojitoBuilder multiContentLoader(@NotNull Function1<? super Integer, ? extends ImageViewLoadFactory> providerLoader, @NotNull Function1<? super Integer, Boolean> providerEnableTargetLoad) {
        Intrinsics.checkNotNullParameter(providerLoader, "providerLoader");
        Intrinsics.checkNotNullParameter(providerEnableTargetLoad, "providerEnableTargetLoad");
        return setMultiContentLoader(new c(providerLoader, providerEnableTargetLoad));
    }

    @NotNull
    public final MojitoBuilder originImageUrls(@NotNull List<String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f33486a = data;
        return this;
    }

    @NotNull
    public final MojitoBuilder position(int i10) {
        this.f33490e = i10;
        return this;
    }

    @NotNull
    public final MojitoBuilder progressLoader(@NotNull Function0<? extends IProgress> providerInstance) {
        Intrinsics.checkNotNullParameter(providerInstance, "providerInstance");
        return setProgressLoader(new d(providerInstance));
    }

    @NotNull
    public final MojitoBuilder setActivityCoverLoader(@NotNull ActivityCoverLoader on2) {
        Intrinsics.checkNotNullParameter(on2, "on");
        ImageMojitoActivity.INSTANCE.setActivityCoverLoader(on2);
        return this;
    }

    @NotNull
    public final MojitoBuilder setFragmentCoverLoader(@NotNull e loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        ImageMojitoActivity.INSTANCE.setFragmentCoverLoader(loader);
        return this;
    }

    @NotNull
    public final MojitoBuilder setIndicator(IIndicator iIndicator) {
        ImageMojitoActivity.INSTANCE.setIIndicator(iIndicator);
        return this;
    }

    @NotNull
    public final MojitoBuilder setMultiContentLoader(@NotNull f loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        ImageMojitoActivity.INSTANCE.setMultiContentLoader(loader);
        return this;
    }

    @NotNull
    public final MojitoBuilder setOnMojitoListener(OnMojitoListener onMojitoListener) {
        ImageMojitoActivity.INSTANCE.setOnMojitoListener(onMojitoListener);
        return this;
    }

    @NotNull
    public final MojitoBuilder setProgressLoader(@NotNull e loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        ImageMojitoActivity.INSTANCE.setProgressLoader(loader);
        return this;
    }

    @NotNull
    public final MojitoBuilder targetImageUrls(@NotNull List<String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f33487b = data;
        return this;
    }

    @NotNull
    public final MojitoBuilder urls(@NotNull String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.f33486a = e0.listOf(imageUrl);
        return this;
    }

    @NotNull
    public final MojitoBuilder viewParams(@NotNull List<? extends ViewParams> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f33489d = data;
        return this;
    }

    @NotNull
    public final MojitoBuilder views(View view) {
        views(new View[]{view});
        return this;
    }

    @NotNull
    public final MojitoBuilder position(int i10, int i11, int i12) {
        this.f33491f = i11;
        this.f33492g = i12;
        this.f33490e = i10;
        return this;
    }

    @NotNull
    public final MojitoBuilder urls(@NotNull String imageUrl, @NotNull String targetUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        this.f33486a = e0.listOf(imageUrl);
        this.f33487b = e0.listOf(targetUrl);
        return this;
    }

    @NotNull
    public final MojitoBuilder views(@NotNull View[] views) {
        Intrinsics.checkNotNullParameter(views, "views");
        ArrayList arrayList = new ArrayList();
        int length = views.length;
        int i10 = 0;
        while (i10 < length) {
            View view = views[i10];
            i10++;
            ViewParams viewParams = new ViewParams();
            if (view == null) {
                viewParams.left = 0;
                viewParams.top = 0;
                viewParams.width = 0;
                viewParams.height = 0;
            } else {
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                viewParams.left = iArr[0];
                viewParams.top = iArr[1];
                viewParams.width = view.getWidth();
                viewParams.height = view.getHeight();
            }
            arrayList.add(viewParams);
        }
        this.f33489d = arrayList;
        return this;
    }

    @NotNull
    public final MojitoBuilder urls(List<String> list) {
        this.f33486a = list;
        return this;
    }

    @NotNull
    public final MojitoBuilder urls(List<String> list, List<String> list2) {
        this.f33486a = list;
        this.f33487b = list2;
        return this;
    }

    @NotNull
    public final MojitoBuilder views(@NotNull RecyclerView recyclerView, int i10) {
        int iFindLastVisibleItemPosition;
        int iB;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ArrayList arrayList = new ArrayList();
        int childCount = recyclerView.getChildCount();
        int i11 = 0;
        if (childCount > 0) {
            int i12 = 0;
            while (true) {
                int i13 = i12 + 1;
                View viewFindViewById = recyclerView.getChildAt(i12).findViewById(i10);
                if (viewFindViewById != null) {
                    arrayList.add(viewFindViewById);
                }
                if (i13 >= childCount) {
                    break;
                }
                i12 = i13;
            }
        }
        RecyclerView.o layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager);
        int itemCount = (layoutManager.getItemCount() - this.f33491f) - this.f33492g;
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            iB = gridLayoutManager.findFirstVisibleItemPosition();
            iFindLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition();
        } else if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            iB = linearLayoutManager.findFirstVisibleItemPosition();
            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int[] lastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
            int[] firstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(lastVisibleItemPositions, "lastVisibleItemPositions");
            int iC = c(lastVisibleItemPositions);
            Intrinsics.checkNotNullExpressionValue(firstVisibleItemPositions, "firstVisibleItemPositions");
            iB = b(firstVisibleItemPositions);
            iFindLastVisibleItemPosition = iC;
        } else {
            iFindLastVisibleItemPosition = 0;
            iB = 0;
        }
        int i14 = this.f33491f;
        a(arrayList, itemCount, iB < i14 ? 0 : iB - i14, iFindLastVisibleItemPosition > itemCount ? itemCount - 1 : iFindLastVisibleItemPosition - i14);
        View[] viewArr = new View[arrayList.size()];
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i15 = i11 + 1;
                viewArr[i11] = (View) arrayList.get(i11);
                if (i15 > size) {
                    break;
                }
                i11 = i15;
            }
        }
        views(viewArr);
        return this;
    }
}
