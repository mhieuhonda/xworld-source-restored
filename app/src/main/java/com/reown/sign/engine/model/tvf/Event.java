package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.reown.sign.engine.model.tvf.SignAndExecute$Event, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"com/reown/sign/engine/model/tvf/SignAndExecute$Event", "", "Lcom/reown/sign/engine/model/tvf/SignAndExecute$CoinBalanceChange;", "coinBalanceChange", "<init>", "(Lcom/reown/sign/engine/model/tvf/SignAndExecute$CoinBalanceChange;)V", "component1", "()Lcom/reown/sign/engine/model/tvf/SignAndExecute$CoinBalanceChange;", "Lcom/reown/sign/engine/model/tvf/SignAndExecute$Event;", "copy", "(Lcom/reown/sign/engine/model/tvf/SignAndExecute$CoinBalanceChange;)Lcom/reown/sign/engine/model/tvf/SignAndExecute$Event;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/reown/sign/engine/model/tvf/SignAndExecute$CoinBalanceChange;", "getCoinBalanceChange", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final CoinBalanceChange coinBalanceChange;

    public Event(CoinBalanceChange coinBalanceChange) {
        this.coinBalanceChange = coinBalanceChange;
    }

    public static /* synthetic */ Event copy$default(Event event, CoinBalanceChange coinBalanceChange, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coinBalanceChange = event.coinBalanceChange;
        }
        return event.copy(coinBalanceChange);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CoinBalanceChange getCoinBalanceChange() {
        return this.coinBalanceChange;
    }

    @NotNull
    public final Event copy(CoinBalanceChange coinBalanceChange) {
        return new Event(coinBalanceChange);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Event) && Intrinsics.areEqual(this.coinBalanceChange, ((Event) other).coinBalanceChange);
    }

    public final CoinBalanceChange getCoinBalanceChange() {
        return this.coinBalanceChange;
    }

    public int hashCode() {
        CoinBalanceChange coinBalanceChange = this.coinBalanceChange;
        if (coinBalanceChange == null) {
            return 0;
        }
        return coinBalanceChange.hashCode();
    }

    @NotNull
    public String toString() {
        return "Event(coinBalanceChange=" + this.coinBalanceChange + ")";
    }
}
