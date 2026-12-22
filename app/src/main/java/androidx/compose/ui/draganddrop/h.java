package androidx.compose.ui.draganddrop;

import android.content.ClipData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClipData f8453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8455c;

    public h(@NotNull ClipData clipData, Object obj, int i10) {
        this.f8453a = clipData;
        this.f8454b = obj;
        this.f8455c = i10;
    }

    @NotNull
    public final ClipData getClipData() {
        return this.f8453a;
    }

    public final int getFlags() {
        return this.f8455c;
    }

    public final Object getLocalState() {
        return this.f8454b;
    }

    public /* synthetic */ h(ClipData clipData, Object obj, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(clipData, (i11 & 2) != 0 ? null : obj, (i11 & 4) != 0 ? 0 : i10);
    }
}
