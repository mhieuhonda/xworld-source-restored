package com.reown.sign.client;

import com.reown.sign.client.Sign$Model;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"com/reown/sign/client/Sign$Listeners", "", "SessionPing", "Lcom/reown/sign/client/Sign$Listeners$SessionPing;", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Sign$Listeners {

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/reown/sign/client/Sign$Listeners$SessionPing;", "Lcom/reown/sign/client/Sign$Listeners;", "Lcom/reown/sign/client/Sign$Model$n$b;", "pingSuccess", "", "onSuccess", "(Lcom/reown/sign/client/Sign$Model$n$b;)V", "Lcom/reown/sign/client/Sign$Model$n$a;", "pingError", "onError", "(Lcom/reown/sign/client/Sign$Model$n$a;)V", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface SessionPing extends Sign$Listeners {
        void onError(@NotNull Sign$Model.n.a pingError);

        void onSuccess(@NotNull Sign$Model.n.b pingSuccess);
    }
}
