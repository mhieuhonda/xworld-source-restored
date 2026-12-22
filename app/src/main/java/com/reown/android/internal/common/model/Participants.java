package com.reown.android.internal.common.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.c;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\bJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\bJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/reown/android/internal/common/model/Participants;", "", "Lq8/c;", "senderPublicKey", "receiverPublicKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-uN_RPug", "()Ljava/lang/String;", "component1", "component2-uN_RPug", "component2", "copy-V_lFtQw", "(Ljava/lang/String;Ljava/lang/String;)Lcom/reown/android/internal/common/model/Participants;", "copy", "", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSenderPublicKey-uN_RPug", "getReceiverPublicKey-uN_RPug", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Participants {

    @NotNull
    private final String receiverPublicKey;

    @NotNull
    private final String senderPublicKey;

    public /* synthetic */ Participants(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    /* JADX INFO: renamed from: copy-V_lFtQw$default, reason: not valid java name */
    public static /* synthetic */ Participants m4274copyV_lFtQw$default(Participants participants, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = participants.senderPublicKey;
        }
        if ((i10 & 2) != 0) {
            str2 = participants.receiverPublicKey;
        }
        return participants.m4277copyV_lFtQw(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1-uN_RPug, reason: not valid java name and from getter */
    public final String getSenderPublicKey() {
        return this.senderPublicKey;
    }

    @NotNull
    /* JADX INFO: renamed from: component2-uN_RPug, reason: not valid java name and from getter */
    public final String getReceiverPublicKey() {
        return this.receiverPublicKey;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-V_lFtQw, reason: not valid java name */
    public final Participants m4277copyV_lFtQw(@NotNull String senderPublicKey, @NotNull String receiverPublicKey) {
        Intrinsics.checkNotNullParameter(senderPublicKey, "senderPublicKey");
        Intrinsics.checkNotNullParameter(receiverPublicKey, "receiverPublicKey");
        return new Participants(senderPublicKey, receiverPublicKey, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Participants)) {
            return false;
        }
        Participants participants = (Participants) other;
        return c.m6004equalsimpl0(this.senderPublicKey, participants.senderPublicKey) && c.m6004equalsimpl0(this.receiverPublicKey, participants.receiverPublicKey);
    }

    @NotNull
    /* JADX INFO: renamed from: getReceiverPublicKey-uN_RPug, reason: not valid java name */
    public final String m4278getReceiverPublicKeyuN_RPug() {
        return this.receiverPublicKey;
    }

    @NotNull
    /* JADX INFO: renamed from: getSenderPublicKey-uN_RPug, reason: not valid java name */
    public final String m4279getSenderPublicKeyuN_RPug() {
        return this.senderPublicKey;
    }

    public int hashCode() {
        return (c.m6006hashCodeimpl(this.senderPublicKey) * 31) + c.m6006hashCodeimpl(this.receiverPublicKey);
    }

    @NotNull
    public String toString() {
        return "Participants(senderPublicKey=" + c.m6007toStringimpl(this.senderPublicKey) + ", receiverPublicKey=" + c.m6007toStringimpl(this.receiverPublicKey) + ")";
    }

    private Participants(String senderPublicKey, String receiverPublicKey) {
        Intrinsics.checkNotNullParameter(senderPublicKey, "senderPublicKey");
        Intrinsics.checkNotNullParameter(receiverPublicKey, "receiverPublicKey");
        this.senderPublicKey = senderPublicKey;
        this.receiverPublicKey = receiverPublicKey;
    }
}
