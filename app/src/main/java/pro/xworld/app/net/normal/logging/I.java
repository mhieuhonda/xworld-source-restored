package pro.xworld.app.net.normal.logging;

import androidx.core.app.v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0010\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lpro/xworld/app/net/normal/logging/I;", "", "<init>", "()V", "Companion", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class I {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t¨\u0006\u000b"}, d2 = {"Lpro/xworld/app/net/normal/logging/I$Companion;", "", "<init>", "()V", "log", "", "type", "", "tag", "", v.CATEGORY_MESSAGE, "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void log(int type, @NotNull String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            java.util.logging.Logger logger = java.util.logging.Logger.getLogger(tag);
            if (type == 4) {
                logger.log(java.util.logging.Level.INFO, msg);
            } else {
                logger.log(java.util.logging.Level.WARNING, msg);
            }
        }

        private Companion() {
        }
    }

    public I() {
        throw new UnsupportedOperationException();
    }
}
