package androidx.activity;

import android.content.res.Resources;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class SystemBarStyle {

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f516d;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SystemBarStyle auto$default(Companion companion, int i10, int i11, Function1 function1, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                function1 = new Function1<Resources, Boolean>() { // from class: androidx.activity.SystemBarStyle$Companion$auto$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(Resources resources) {
                        Intrinsics.checkNotNullParameter(resources, "resources");
                        return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
                    }
                };
            }
            return companion.auto(i10, i11, function1);
        }

        @NotNull
        public final SystemBarStyle auto(int i10, int i11) {
            return auto$default(this, i10, i11, null, 4, null);
        }

        @NotNull
        public final SystemBarStyle dark(int i10) {
            return new SystemBarStyle(i10, i10, 2, new Function1<Resources, Boolean>() { // from class: androidx.activity.SystemBarStyle$Companion$dark$1
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Resources resources) {
                    Intrinsics.checkNotNullParameter(resources, "<anonymous parameter 0>");
                    return Boolean.TRUE;
                }
            }, null);
        }

        @NotNull
        public final SystemBarStyle light(int i10, int i11) {
            return new SystemBarStyle(i10, i11, 1, new Function1<Resources, Boolean>() { // from class: androidx.activity.SystemBarStyle$Companion$light$1
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Resources resources) {
                    Intrinsics.checkNotNullParameter(resources, "<anonymous parameter 0>");
                    return Boolean.FALSE;
                }
            }, null);
        }

        public Companion() {
        }

        @NotNull
        public final SystemBarStyle auto(int i10, int i11, @NotNull Function1<? super Resources, Boolean> detectDarkMode) {
            Intrinsics.checkNotNullParameter(detectDarkMode, "detectDarkMode");
            return new SystemBarStyle(i10, i11, 0, detectDarkMode, null);
        }
    }

    public /* synthetic */ SystemBarStyle(int i10, int i11, int i12, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, function1);
    }

    @NotNull
    public static final SystemBarStyle auto(int i10, int i11) {
        return Companion.auto(i10, i11);
    }

    @NotNull
    public static final SystemBarStyle dark(int i10) {
        return Companion.dark(i10);
    }

    @NotNull
    public static final SystemBarStyle light(int i10, int i11) {
        return Companion.light(i10, i11);
    }

    public final int getDarkScrim$activity_release() {
        return this.f514b;
    }

    @NotNull
    public final Function1<Resources, Boolean> getDetectDarkMode$activity_release() {
        return this.f516d;
    }

    public final int getNightMode$activity_release() {
        return this.f515c;
    }

    public final int getScrim$activity_release(boolean z10) {
        return z10 ? this.f514b : this.f513a;
    }

    public final int getScrimWithEnforcedContrast$activity_release(boolean z10) {
        if (this.f515c == 0) {
            return 0;
        }
        return z10 ? this.f514b : this.f513a;
    }

    public SystemBarStyle(int i10, int i11, int i12, Function1 function1) {
        this.f513a = i10;
        this.f514b = i11;
        this.f515c = i12;
        this.f516d = function1;
    }

    @NotNull
    public static final SystemBarStyle auto(int i10, int i11, @NotNull Function1<? super Resources, Boolean> function1) {
        return Companion.auto(i10, i11, function1);
    }
}
