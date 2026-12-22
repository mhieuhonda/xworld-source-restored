package pro.xworld.app.views;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface l0 {

    @NotNull
    public static final a Companion = a.f42292a;
    public static final int SCROLL_STATE_FLING = 2;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_TOUCH_SCROLL = 1;

    public static final class a {
        public static final int SCROLL_STATE_FLING = 2;
        public static final int SCROLL_STATE_IDLE = 0;
        public static final int SCROLL_STATE_TOUCH_SCROLL = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f42292a = new a();
    }

    void onScroll(@NotNull CusNestedScrollView cusNestedScrollView, boolean z10, int i10, int i11, int i12, int i13);

    void onScrollStateChanged(@NotNull CusNestedScrollView cusNestedScrollView, int i10);
}
