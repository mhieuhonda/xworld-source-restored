package com.vk.id.test;

import com.vk.dto.common.id.UserId;
import com.vk.id.internal.ipc.e;
import com.vk.silentauth.SilentAuthInfo;
import java.util.List;
import kotlin.collections.e0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements com.vk.id.internal.ipc.e {
    public static final int $stable = 0;

    @Override // com.vk.id.internal.ipc.e
    public long getDefaultTimeout() {
        return e.a.getDefaultTimeout(this);
    }

    @Override // com.vk.id.internal.ipc.e
    public Object getSilentAuthInfos(long j10, @NotNull kotlin.coroutines.e<? super List<SilentAuthInfo>> eVar) {
        return e0.listOf(new SilentAuthInfo(UserId.DEFAULT, SilentAuthInfo.KEY_UUID, SilentAuthInfo.KEY_TOKEN, ((long) 1000) + System.currentTimeMillis(), null, null, null, null, null, null, null, null, 0, null, null, null, 0, 131056, null));
    }

    @Override // com.vk.id.internal.ipc.e
    public void setApiVersion(@NotNull String apiVersion) {
        Intrinsics.checkNotNullParameter(apiVersion, "apiVersion");
    }

    @Override // com.vk.id.internal.ipc.e
    public void setAppId(int i10) {
    }
}
