package f8;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface a {
    void clearNetworkLogEntries();

    Object getLogger();

    void logNetwork(boolean z10, @NotNull String str, String str2, List<String> list, Long l10, long j10, @NotNull String str3);

    void register(@NotNull Function1<? super g8.a, Unit> function1, @NotNull Function0<Unit> function0);

    /* JADX INFO: renamed from: f8.a$a, reason: collision with other inner class name */
    public static final class C0362a {
        public static Object getLogger(@NotNull a aVar) {
            return null;
        }

        public static void logNetwork(@NotNull a aVar, boolean z10, @NotNull String url, String str, List<String> list, Long l10, long j10, @NotNull String id2) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(id2, "id");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void logNetwork$default(a aVar, boolean z10, String str, String str2, List list, Long l10, long j10, String str3, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logNetwork");
            }
            if ((i10 & 8) != 0) {
                list = null;
            }
            if ((i10 & 16) != 0) {
                l10 = null;
            }
            if ((i10 & 32) != 0) {
                j10 = b.getCurrentTimestamp();
            }
            if ((i10 & 64) != 0) {
                str3 = b.getRandomId();
            }
            aVar.logNetwork(z10, str, str2, list, l10, j10, str3);
        }

        public static void register(@NotNull a aVar, @NotNull Function1<? super g8.a, Unit> onNewLog, @NotNull Function0<Unit> clearLogs) {
            Intrinsics.checkNotNullParameter(onNewLog, "onNewLog");
            Intrinsics.checkNotNullParameter(clearLogs, "clearLogs");
        }

        public static void clearNetworkLogEntries(@NotNull a aVar) {
        }
    }
}
