package tn;

import android.view.LayoutInflater;
import android.view.View;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    public static final int ANCHOR_BOTTOM = 4;
    public static final int ANCHOR_LEFT = 1;
    public static final int ANCHOR_OVER = 5;
    public static final int ANCHOR_RIGHT = 3;
    public static final int ANCHOR_TOP = 2;
    public static final int CIRCLE = 1;

    @NotNull
    public static final C0684a Companion = C0684a.f46570a;
    public static final int FIT_CENTER = 32;
    public static final int FIT_END = 48;
    public static final int FIT_NONE = 64;
    public static final int FIT_START = 16;
    public static final int ROUND = 0;

    /* JADX INFO: renamed from: tn.a$a, reason: collision with other inner class name */
    public static final class C0684a {
        public static final int ANCHOR_BOTTOM = 4;
        public static final int ANCHOR_LEFT = 1;
        public static final int ANCHOR_OVER = 5;
        public static final int ANCHOR_RIGHT = 3;
        public static final int ANCHOR_TOP = 2;
        public static final int CIRCLE = 1;
        public static final int FIT_CENTER = 32;
        public static final int FIT_END = 48;
        public static final int FIT_NONE = 64;
        public static final int FIT_START = 16;
        public static final int ROUND = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ C0684a f46570a = new C0684a();
    }

    void dismiss();

    int getAnchor();

    int getFitPosition();

    @NotNull
    View getView(@NotNull LayoutInflater layoutInflater);

    int getXOffset();

    int getYOffset();
}
