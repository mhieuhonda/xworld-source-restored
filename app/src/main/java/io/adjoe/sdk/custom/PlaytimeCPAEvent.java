package io.adjoe.sdk.custom;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001&B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\fJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010\fR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u000f¨\u0006'"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeCPAEvent;", "", "", "coins", "coinsWithoutPromotion", "", "description", "id", "name", "<init>", "(IILjava/lang/String;ILjava/lang/String;)V", "component1", "()I", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "copy", "(IILjava/lang/String;ILjava/lang/String;)Lio/adjoe/sdk/custom/PlaytimeCPAEvent;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getCoins", "b", "getCoinsWithoutPromotion", "c", "Ljava/lang/String;", "getDescription", "d", "getId", "e", "getName", "Companion", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlaytimeCPAEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final int coins;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final int coinsWithoutPromotion;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final String description;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final int id;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final String name;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeCPAEvent$Companion;", "", "()V", "fromJson", "Lio/adjoe/sdk/custom/PlaytimeCPAEvent;", "json", "Lorg/json/JSONObject;", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final PlaytimeCPAEvent fromJson(@NotNull JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            String strOptString = json.optString("Name", "");
            int iOptInt = json.optInt("Coins", 0);
            int iOptInt2 = json.optInt("CoinsWithoutPromotion", 0);
            int iOptInt3 = json.optInt("ID", 0);
            String strOptString2 = json.optString("Description", "");
            Intrinsics.checkNotNull(strOptString2);
            Intrinsics.checkNotNull(strOptString);
            return new PlaytimeCPAEvent(iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString);
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public PlaytimeCPAEvent(int i10, int i11, @NotNull String description, int i12, @NotNull String name) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(name, "name");
        this.coins = i10;
        this.coinsWithoutPromotion = i11;
        this.description = description;
        this.id = i12;
        this.name = name;
    }

    public static /* synthetic */ PlaytimeCPAEvent copy$default(PlaytimeCPAEvent playtimeCPAEvent, int i10, int i11, String str, int i12, String str2, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = playtimeCPAEvent.coins;
        }
        if ((i13 & 2) != 0) {
            i11 = playtimeCPAEvent.coinsWithoutPromotion;
        }
        if ((i13 & 4) != 0) {
            str = playtimeCPAEvent.description;
        }
        if ((i13 & 8) != 0) {
            i12 = playtimeCPAEvent.id;
        }
        if ((i13 & 16) != 0) {
            str2 = playtimeCPAEvent.name;
        }
        String str3 = str2;
        String str4 = str;
        return playtimeCPAEvent.copy(i10, i11, str4, i12, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCoins() {
        return this.coins;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCoinsWithoutPromotion() {
        return this.coinsWithoutPromotion;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final PlaytimeCPAEvent copy(int coins, int coinsWithoutPromotion, @NotNull String description, int id2, @NotNull String name) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(name, "name");
        return new PlaytimeCPAEvent(coins, coinsWithoutPromotion, description, id2, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaytimeCPAEvent)) {
            return false;
        }
        PlaytimeCPAEvent playtimeCPAEvent = (PlaytimeCPAEvent) other;
        return this.coins == playtimeCPAEvent.coins && this.coinsWithoutPromotion == playtimeCPAEvent.coinsWithoutPromotion && Intrinsics.areEqual(this.description, playtimeCPAEvent.description) && this.id == playtimeCPAEvent.id && Intrinsics.areEqual(this.name, playtimeCPAEvent.name);
    }

    public final int getCoins() {
        return this.coins;
    }

    public final int getCoinsWithoutPromotion() {
        return this.coinsWithoutPromotion;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + ((this.id + ((this.description.hashCode() + ((this.coinsWithoutPromotion + (this.coins * 31)) * 31)) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "PlaytimeCPAEvent(coins=" + this.coins + ", coinsWithoutPromotion=" + this.coinsWithoutPromotion + ", description=" + this.description + ", id=" + this.id + ", name=" + this.name + ')';
    }
}
