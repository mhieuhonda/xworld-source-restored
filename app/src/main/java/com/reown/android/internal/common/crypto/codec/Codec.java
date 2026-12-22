package com.reown.android.internal.common.crypto.codec;

import com.reown.android.internal.common.model.EnvelopeType;
import com.reown.android.internal.common.model.Participants;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import q8.e;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\nH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/reown/android/internal/common/crypto/codec/Codec;", "", "Lq8/e;", PushMessagingService.KEY_TOPIC, "", "payload", "Lcom/reown/android/internal/common/model/EnvelopeType;", "envelopeType", "Lcom/reown/android/internal/common/model/Participants;", "participants", "", "encrypt", "(Lq8/e;Ljava/lang/String;Lcom/reown/android/internal/common/model/EnvelopeType;Lcom/reown/android/internal/common/model/Participants;)[B", "cipherText", "decrypt", "(Lq8/e;[B)Ljava/lang/String;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Codec {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @NotNull
    String decrypt(@NotNull e topic, @NotNull byte[] cipherText);

    @NotNull
    byte[] encrypt(@NotNull e topic, @NotNull String payload, @NotNull EnvelopeType envelopeType, Participants participants);
}
