package androidx.compose.ui.input.pointer;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface u {

    @NotNull
    public static final a Companion = a.f9233a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f9233a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final u f9234b = x.getPointerIconDefault();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final u f9235c = x.getPointerIconCrosshair();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final u f9236d = x.getPointerIconText();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final u f9237e = x.getPointerIconHand();

        @NotNull
        public final u getCrosshair() {
            return f9235c;
        }

        @NotNull
        public final u getDefault() {
            return f9234b;
        }

        @NotNull
        public final u getHand() {
            return f9237e;
        }

        @NotNull
        public final u getText() {
            return f9236d;
        }
    }
}
