package on;

import android.app.Notification;
import android.content.Context;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.utils.y1;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f34389b = j.lazy(new Function0() { // from class: on.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return b.b();
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f34390a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b getInstance() {
            return (b) b.f34389b.getValue();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: on.b$b, reason: collision with other inner class name */
    public static final class C0498b implements g {
        @Override // on.g
        public void setBadgeNumber(@NotNull Context context, Notification notification, int i10) {
            Intrinsics.checkNotNullParameter(context, "context");
            on.c.INSTANCE.setBadgeNumber(context, i10);
        }
    }

    public static final class c implements g {
        @Override // on.g
        public void setBadgeNumber(@NotNull Context context, Notification notification, int i10) {
            Intrinsics.checkNotNullParameter(context, "context");
            on.d.INSTANCE.setBadgeNumber(context, i10);
        }
    }

    public static final class d implements g {
        @Override // on.g
        public void setBadgeNumber(@NotNull Context context, Notification notification, int i10) {
            Intrinsics.checkNotNullParameter(context, "context");
            on.e.INSTANCE.setBadgeNumber(context, i10);
        }
    }

    public static final class e implements g {
        @Override // on.g
        public void setBadgeNumber(@NotNull Context context, Notification notification, int i10) {
            Intrinsics.checkNotNullParameter(context, "context");
            f.INSTANCE.setBadgeNumber(notification, i10);
        }
    }

    public b() {
        if (y1.isOppo()) {
            this.f34390a = new c();
            return;
        }
        if (y1.isVivo()) {
            this.f34390a = new d();
        } else if (y1.isHuawei()) {
            this.f34390a = new C0498b();
        } else if (y1.isXiaomi()) {
            this.f34390a = new e();
        }
    }

    public static final b b() {
        return new b();
    }

    public final void setBadgeNumber(@NotNull Context context, Notification notification, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        g gVar = this.f34390a;
        if (gVar != null) {
            gVar.setBadgeNumber(context, notification, i10);
        }
    }
}
