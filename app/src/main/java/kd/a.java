package kd;

import android.graphics.BitmapFactory;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final C0410a Companion = new C0410a(null);

    /* JADX INFO: renamed from: kd.a$a, reason: collision with other inner class name */
    public static final class C0410a {
        public /* synthetic */ C0410a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(String str) {
            try {
                return new o5.a(str).getAttributeInt(o5.a.TAG_ORIENTATION, 0);
            } catch (Exception unused) {
                return 0;
            }
        }

        @NotNull
        public final Integer[] getAdjustSize(@NotNull String sourcePath, @NotNull BitmapFactory.Options option) {
            Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
            Intrinsics.checkNotNullParameter(option, "option");
            int iA = a(sourcePath);
            return (iA == 5 || iA == 6) ? new Integer[]{Integer.valueOf(option.outHeight), Integer.valueOf(option.outWidth)} : (iA == 7 || iA == 8) ? new Integer[]{Integer.valueOf(option.outHeight), Integer.valueOf(option.outWidth)} : new Integer[]{Integer.valueOf(option.outWidth), Integer.valueOf(option.outHeight)};
        }

        public C0410a() {
        }
    }
}
