package androidx.compose.material.ripple;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.compose.ui.graphics.b2;
import androidx.compose.ui.graphics.d2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j extends RippleDrawable {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b2 f6730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f6731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6732d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public static final class b {

        @NotNull
        public static final b INSTANCE = new b();

        public final void setRadius(@NotNull RippleDrawable rippleDrawable, int i10) {
            rippleDrawable.setRadius(i10);
        }
    }

    public j(boolean z10) {
        super(ColorStateList.valueOf(-16777216), null, z10 ? new ColorDrawable(-1) : null);
        this.f6729a = z10;
    }

    public final long a(long j10, float f10) {
        if (Build.VERSION.SDK_INT < 28) {
            f10 *= 2;
        }
        return b2.m2312copywmQWz5c$default(j10, kotlin.ranges.f.coerceAtMost(f10, 1.0f), 0.0f, 0.0f, 0.0f, 14, null);
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    @NotNull
    public Rect getDirtyBounds() {
        if (!this.f6729a) {
            this.f6732d = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.f6732d = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public boolean isProjected() {
        return this.f6732d;
    }

    /* JADX INFO: renamed from: setColor-DxMtmZc, reason: not valid java name */
    public final void m1130setColorDxMtmZc(long j10, float f10) {
        long jA = a(j10, f10);
        b2 b2Var = this.f6730b;
        if (b2Var == null ? false : b2.m2314equalsimpl0(b2Var.m2323unboximpl(), jA)) {
            return;
        }
        this.f6730b = b2.m2303boximpl(jA);
        setColor(ColorStateList.valueOf(d2.m2425toArgb8_81llA(jA)));
    }

    public final void trySetRadius(int i10) {
        Integer num = this.f6731c;
        if (num != null && num.intValue() == i10) {
            return;
        }
        this.f6731c = Integer.valueOf(i10);
        b.INSTANCE.setRadius(this, i10);
    }
}
