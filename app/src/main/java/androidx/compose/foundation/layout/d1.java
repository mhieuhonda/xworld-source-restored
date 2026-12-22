package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface d1 {

    @NotNull
    public static final a Companion = a.f5241a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f5241a = new a();
    }

    int getBottom(@NotNull o4.e eVar);

    int getLeft(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection);

    int getRight(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection);

    int getTop(@NotNull o4.e eVar);
}
