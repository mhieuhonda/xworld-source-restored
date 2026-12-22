package wn;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wn.e;
import wn.f;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    public static final b INSTANCE = new b();

    @NotNull
    public final e.a bind(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        return new e.a(recyclerView);
    }

    @NotNull
    public final f.a bind(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new f.a(view);
    }
}
