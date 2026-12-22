package kd;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.mikaelzero.mojito.bean.ActivityConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ActivityConfig f30109a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ActivityConfig get() {
            return getConfig();
        }

        public final ActivityConfig getConfig() {
            return b.f30109a;
        }

        public final void put(@NotNull ActivityConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            setConfig(config);
        }

        public final void remove() {
            setConfig(null);
        }

        public final void setConfig(ActivityConfig activityConfig) {
            b.f30109a = activityConfig;
        }

        public a() {
        }
    }
}
