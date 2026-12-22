package com.vk.id.internal.ipc;

import com.vk.silentauth.SilentAuthInfo;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface e {

    public static final class a {
        public static long getDefaultTimeout(@NotNull e eVar) {
            return TimeUnit.SECONDS.toMillis(30L);
        }

        public static /* synthetic */ void getDefaultTimeout$annotations() {
        }

        public static /* synthetic */ Object getSilentAuthInfos$default(e eVar, long j10, kotlin.coroutines.e eVar2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSilentAuthInfos");
            }
            if ((i10 & 1) != 0) {
                j10 = eVar.getDefaultTimeout();
            }
            return eVar.getSilentAuthInfos(j10, eVar2);
        }
    }

    long getDefaultTimeout();

    Object getSilentAuthInfos(long j10, @NotNull kotlin.coroutines.e<? super List<SilentAuthInfo>> eVar);

    void setApiVersion(@NotNull String str);

    void setAppId(int i10);
}
