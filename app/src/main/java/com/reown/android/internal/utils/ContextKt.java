package com.reown.android.internal.utils;

import com.reown.android.internal.common.model.AccountId;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.e;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u001d\u0010\u000b\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\n¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\r\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"\u0014\u0010\u000f\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e\"\u0014\u0010\u0010\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/reown/android/internal/common/model/AccountId;", "", "getInviteTag-PaLCHi0", "(Ljava/lang/String;)Ljava/lang/String;", "getInviteTag", "Lq8/e;", "getParticipantTag", "(Lq8/e;)Ljava/lang/String;", "getIdentityTag-PaLCHi0", "getIdentityTag", "Lkotlin/Pair;", "getPeerTag", "(Lkotlin/Pair;)Ljava/lang/String;", "SELF_PARTICIPANT_CONTEXT", "Ljava/lang/String;", "SELF_INVITE_PUBLIC_KEY_CONTEXT", "SELF_IDENTITY_PUBLIC_KEY_CONTEXT", "SELF_PEER_PUBLIC_KEY_CONTEXT", "android_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ContextKt {

    @NotNull
    private static final String SELF_IDENTITY_PUBLIC_KEY_CONTEXT = "self_identityKey/";

    @NotNull
    private static final String SELF_INVITE_PUBLIC_KEY_CONTEXT = "self_inviteKey/";

    @NotNull
    private static final String SELF_PARTICIPANT_CONTEXT = "self_participant/";

    @NotNull
    private static final String SELF_PEER_PUBLIC_KEY_CONTEXT = "self_peerKey/";

    @NotNull
    /* JADX INFO: renamed from: getIdentityTag-PaLCHi0, reason: not valid java name */
    public static final String m4310getIdentityTagPaLCHi0(@NotNull String getIdentityTag) {
        Intrinsics.checkNotNullParameter(getIdentityTag, "$this$getIdentityTag");
        return SELF_IDENTITY_PUBLIC_KEY_CONTEXT + getIdentityTag;
    }

    @NotNull
    /* JADX INFO: renamed from: getInviteTag-PaLCHi0, reason: not valid java name */
    public static final String m4311getInviteTagPaLCHi0(@NotNull String getInviteTag) {
        Intrinsics.checkNotNullParameter(getInviteTag, "$this$getInviteTag");
        return SELF_INVITE_PUBLIC_KEY_CONTEXT + getInviteTag;
    }

    @NotNull
    public static final String getParticipantTag(@NotNull e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return SELF_PARTICIPANT_CONTEXT + eVar.getValue();
    }

    @NotNull
    public static final String getPeerTag(@NotNull Pair<AccountId, e> pair) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        return SELF_PEER_PUBLIC_KEY_CONTEXT + pair.getFirst().m4259unboximpl() + "/" + pair.getSecond().getValue();
    }
}
