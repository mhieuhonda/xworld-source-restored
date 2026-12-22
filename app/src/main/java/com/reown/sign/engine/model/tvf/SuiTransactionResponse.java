package com.reown.sign.engine.model.tvf;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.reown.sign.engine.model.tvf.SignAndExecute$SuiTransactionResponse, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JV\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0010J\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0012R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0014R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b,\u0010\u0014R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u0017¨\u00060"}, d2 = {"com/reown/sign/engine/model/tvf/SignAndExecute$SuiTransactionResponse", "", "", "digest", "Lcom/reown/sign/engine/model/tvf/SignAndExecute$Effects;", "effects", "", "Lcom/reown/sign/engine/model/tvf/SignAndExecute$Event;", DbParams.TABLE_EVENTS, "Lcom/reown/sign/engine/model/tvf/SignAndExecute$ObjectChange;", "object_changes", "", "confirmed_local_execution", "<init>", "(Ljava/lang/String;Lcom/reown/sign/engine/model/tvf/SignAndExecute$Effects;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/reown/sign/engine/model/tvf/SignAndExecute$Effects;", "component3", "()Ljava/util/List;", "component4", "component5", "()Ljava/lang/Boolean;", "Lcom/reown/sign/engine/model/tvf/SignAndExecute$SuiTransactionResponse;", "copy", "(Ljava/lang/String;Lcom/reown/sign/engine/model/tvf/SignAndExecute$Effects;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)Lcom/reown/sign/engine/model/tvf/SignAndExecute$SuiTransactionResponse;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getDigest", "b", "Lcom/reown/sign/engine/model/tvf/SignAndExecute$Effects;", "getEffects", "c", "Ljava/util/List;", "getEvents", "d", "getObject_changes", "e", "Ljava/lang/Boolean;", "getConfirmed_local_execution", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SuiTransactionResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final String digest;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final Effects effects;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public final List events;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    public final List object_changes;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    public final Boolean confirmed_local_execution;

    public SuiTransactionResponse(@NotNull String digest, Effects effects, List<Event> list, List<ObjectChange> list2, Boolean bool) {
        Intrinsics.checkNotNullParameter(digest, "digest");
        this.digest = digest;
        this.effects = effects;
        this.events = list;
        this.object_changes = list2;
        this.confirmed_local_execution = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SuiTransactionResponse copy$default(SuiTransactionResponse suiTransactionResponse, String str, Effects effects, List list, List list2, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = suiTransactionResponse.digest;
        }
        if ((i10 & 2) != 0) {
            effects = suiTransactionResponse.effects;
        }
        if ((i10 & 4) != 0) {
            list = suiTransactionResponse.events;
        }
        if ((i10 & 8) != 0) {
            list2 = suiTransactionResponse.object_changes;
        }
        if ((i10 & 16) != 0) {
            bool = suiTransactionResponse.confirmed_local_execution;
        }
        Boolean bool2 = bool;
        List list3 = list;
        return suiTransactionResponse.copy(str, effects, list3, list2, bool2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDigest() {
        return this.digest;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Effects getEffects() {
        return this.effects;
    }

    public final List<Event> component3() {
        return this.events;
    }

    public final List<ObjectChange> component4() {
        return this.object_changes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getConfirmed_local_execution() {
        return this.confirmed_local_execution;
    }

    @NotNull
    public final SuiTransactionResponse copy(@NotNull String digest, Effects effects, List<Event> events, List<ObjectChange> object_changes, Boolean confirmed_local_execution) {
        Intrinsics.checkNotNullParameter(digest, "digest");
        return new SuiTransactionResponse(digest, effects, events, object_changes, confirmed_local_execution);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuiTransactionResponse)) {
            return false;
        }
        SuiTransactionResponse suiTransactionResponse = (SuiTransactionResponse) other;
        return Intrinsics.areEqual(this.digest, suiTransactionResponse.digest) && Intrinsics.areEqual(this.effects, suiTransactionResponse.effects) && Intrinsics.areEqual(this.events, suiTransactionResponse.events) && Intrinsics.areEqual(this.object_changes, suiTransactionResponse.object_changes) && Intrinsics.areEqual(this.confirmed_local_execution, suiTransactionResponse.confirmed_local_execution);
    }

    public final Boolean getConfirmed_local_execution() {
        return this.confirmed_local_execution;
    }

    @NotNull
    public final String getDigest() {
        return this.digest;
    }

    public final Effects getEffects() {
        return this.effects;
    }

    public final List<Event> getEvents() {
        return this.events;
    }

    public final List<ObjectChange> getObject_changes() {
        return this.object_changes;
    }

    public int hashCode() {
        int iHashCode = this.digest.hashCode() * 31;
        Effects effects = this.effects;
        int iHashCode2 = (iHashCode + (effects == null ? 0 : effects.hashCode())) * 31;
        List list = this.events;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.object_changes;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.confirmed_local_execution;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SuiTransactionResponse(digest=" + this.digest + ", effects=" + this.effects + ", events=" + this.events + ", object_changes=" + this.object_changes + ", confirmed_local_execution=" + this.confirmed_local_execution + ")";
    }
}
