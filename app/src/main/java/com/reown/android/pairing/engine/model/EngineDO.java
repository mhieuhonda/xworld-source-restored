package com.reown.android.pairing.engine.model;

import androidx.compose.animation.f;
import com.reown.android.internal.common.model.Pairing;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/reown/android/pairing/engine/model/EngineDO;", "", "<init>", "()V", "PairingDelete", "PairingExpire", "PairingState", "Lcom/reown/android/pairing/engine/model/EngineDO$PairingDelete;", "Lcom/reown/android/pairing/engine/model/EngineDO$PairingExpire;", "Lcom/reown/android/pairing/engine/model/EngineDO$PairingState;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class EngineDO {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/reown/android/pairing/engine/model/EngineDO$PairingDelete;", "Lcom/reown/android/pairing/engine/model/EngineDO;", PushMessagingService.KEY_TOPIC, "", "reason", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTopic", "()Ljava/lang/String;", "getReason", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PairingDelete extends EngineDO {

        @NotNull
        private final String reason;

        @NotNull
        private final String topic;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PairingDelete(@NotNull String topic, @NotNull String reason) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.topic = topic;
            this.reason = reason;
        }

        public static /* synthetic */ PairingDelete copy$default(PairingDelete pairingDelete, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = pairingDelete.topic;
            }
            if ((i10 & 2) != 0) {
                str2 = pairingDelete.reason;
            }
            return pairingDelete.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTopic() {
            return this.topic;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        @NotNull
        public final PairingDelete copy(@NotNull String topic, @NotNull String reason) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new PairingDelete(topic, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PairingDelete)) {
                return false;
            }
            PairingDelete pairingDelete = (PairingDelete) other;
            return Intrinsics.areEqual(this.topic, pairingDelete.topic) && Intrinsics.areEqual(this.reason, pairingDelete.reason);
        }

        @NotNull
        public final String getReason() {
            return this.reason;
        }

        @NotNull
        public final String getTopic() {
            return this.topic;
        }

        public int hashCode() {
            return (this.topic.hashCode() * 31) + this.reason.hashCode();
        }

        @NotNull
        public String toString() {
            return "PairingDelete(topic=" + this.topic + ", reason=" + this.reason + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/reown/android/pairing/engine/model/EngineDO$PairingExpire;", "Lcom/reown/android/pairing/engine/model/EngineDO;", "pairing", "Lcom/reown/android/internal/common/model/Pairing;", "<init>", "(Lcom/reown/android/internal/common/model/Pairing;)V", "getPairing", "()Lcom/reown/android/internal/common/model/Pairing;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PairingExpire extends EngineDO {

        @NotNull
        private final Pairing pairing;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PairingExpire(@NotNull Pairing pairing) {
            super(null);
            Intrinsics.checkNotNullParameter(pairing, "pairing");
            this.pairing = pairing;
        }

        public static /* synthetic */ PairingExpire copy$default(PairingExpire pairingExpire, Pairing pairing, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                pairing = pairingExpire.pairing;
            }
            return pairingExpire.copy(pairing);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Pairing getPairing() {
            return this.pairing;
        }

        @NotNull
        public final PairingExpire copy(@NotNull Pairing pairing) {
            Intrinsics.checkNotNullParameter(pairing, "pairing");
            return new PairingExpire(pairing);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PairingExpire) && Intrinsics.areEqual(this.pairing, ((PairingExpire) other).pairing);
        }

        @NotNull
        public final Pairing getPairing() {
            return this.pairing;
        }

        public int hashCode() {
            return this.pairing.hashCode();
        }

        @NotNull
        public String toString() {
            return "PairingExpire(pairing=" + this.pairing + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/reown/android/pairing/engine/model/EngineDO$PairingState;", "Lcom/reown/android/pairing/engine/model/EngineDO;", "isPairingState", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PairingState extends EngineDO {
        private final boolean isPairingState;

        public PairingState(boolean z10) {
            super(null);
            this.isPairingState = z10;
        }

        public static /* synthetic */ PairingState copy$default(PairingState pairingState, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = pairingState.isPairingState;
            }
            return pairingState.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsPairingState() {
            return this.isPairingState;
        }

        @NotNull
        public final PairingState copy(boolean isPairingState) {
            return new PairingState(isPairingState);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PairingState) && this.isPairingState == ((PairingState) other).isPairingState;
        }

        public int hashCode() {
            return f.a(this.isPairingState);
        }

        public final boolean isPairingState() {
            return this.isPairingState;
        }

        @NotNull
        public String toString() {
            return "PairingState(isPairingState=" + this.isPairingState + ")";
        }
    }

    public /* synthetic */ EngineDO(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private EngineDO() {
    }
}
