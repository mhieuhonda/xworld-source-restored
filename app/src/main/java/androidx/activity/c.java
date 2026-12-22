package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    @NotNull
    public static final a Companion = new a(null);
    public static final int EDGE_LEFT = 0;
    public static final int EDGE_RIGHT = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f520d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public c(float f10, float f11, float f12, int i10) {
        this.f517a = f10;
        this.f518b = f11;
        this.f519c = f12;
        this.f520d = i10;
    }

    public final float getProgress() {
        return this.f519c;
    }

    public final int getSwipeEdge() {
        return this.f520d;
    }

    public final float getTouchX() {
        return this.f517a;
    }

    public final float getTouchY() {
        return this.f518b;
    }

    @NotNull
    public final BackEvent toBackEvent() {
        if (Build.VERSION.SDK_INT >= 34) {
            return b.INSTANCE.createOnBackEvent(this.f517a, this.f518b, this.f519c, this.f520d);
        }
        throw new UnsupportedOperationException("This method is only supported on API level 34+");
    }

    @NotNull
    public String toString() {
        return "BackEventCompat{touchX=" + this.f517a + ", touchY=" + this.f518b + ", progress=" + this.f519c + ", swipeEdge=" + this.f520d + kotlinx.serialization.json.internal.b.END_OBJ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(@NotNull BackEvent backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        b bVar = b.INSTANCE;
        this(bVar.touchX(backEvent), bVar.touchY(backEvent), bVar.progress(backEvent), bVar.swipeEdge(backEvent));
    }
}
