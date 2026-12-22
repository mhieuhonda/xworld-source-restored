package pro.xworld.app.net.normal.logging;

import androidx.core.app.v;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u0000 \t2\u00020\u0001:\u0001\tJ$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lpro/xworld/app/net/normal/logging/Logger;", "", "log", "", FirebaseAnalytics.Param.LEVEL, "", "tag", "", v.CATEGORY_MESSAGE, "Companion", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Logger {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lpro/xworld/app/net/normal/logging/Logger$Companion;", "", "<init>", "()V", "DEFAULT", "Lpro/xworld/app/net/normal/logging/Logger;", "getDEFAULT", "()Lpro/xworld/app/net/normal/logging/Logger;", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final Logger DEFAULT = new Logger() { // from class: pro.xworld.app.net.normal.logging.Logger$Companion$DEFAULT$1
            @Override // pro.xworld.app.net.normal.logging.Logger
            public void log(int level, String tag, String msg) {
                if (msg != null) {
                    Platform.Companion.get().log(msg, level, null);
                }
            }
        };

        private Companion() {
        }

        @NotNull
        public final Logger getDEFAULT() {
            return DEFAULT;
        }
    }

    void log(int level, String tag, String msg);
}
