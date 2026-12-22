package io.adjoe.sdk.custom;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import io.adjoe.core.net.l6;
import io.adjoe.sdk.custom.PlaytimeCPAEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.w0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.f;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\b\u0018\u0000 -2\u00020\u0001:\u0001-B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013JH\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0013J\u001a\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0005\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0013R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010\u0013¨\u0006."}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeCPAConfig;", "", "", "cpa", "", "isCpa", "", "totalCoins", "", "Lio/adjoe/sdk/custom/PlaytimeCPAEvent;", DbParams.TABLE_EVENTS, "totalCoinsWithoutPromotion", "<init>", "(FZILjava/util/List;I)V", "component1", "()F", "component2", "()Z", "component3", "()I", "component4", "()Ljava/util/List;", "component5", "copy", "(FZILjava/util/List;I)Lio/adjoe/sdk/custom/PlaytimeCPAConfig;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "F", "getCpa", "b", "Z", "c", "I", "getTotalCoins", "d", "Ljava/util/List;", "getEvents", "e", "getTotalCoinsWithoutPromotion", "Companion", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlaytimeCPAConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final float cpa;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final boolean isCpa;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final int totalCoins;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final List events;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final int totalCoinsWithoutPromotion;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\b"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeCPAConfig$Companion;", "", "()V", "fromJson", "Lio/adjoe/sdk/custom/PlaytimeCPAConfig;", "cpaConfigJson", "Lorg/json/JSONObject;", "campaignJson", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPlaytimeCPAConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaytimeCPAConfig.kt\nio/adjoe/sdk/custom/PlaytimeCPAConfig$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,44:1\n1855#2,2:45\n*S KotlinDebug\n*F\n+ 1 PlaytimeCPAConfig.kt\nio/adjoe/sdk/custom/PlaytimeCPAConfig$Companion\n*L\n28#1:45,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        public final PlaytimeCPAConfig fromJson(JSONObject cpaConfigJson, JSONObject campaignJson) throws JSONException {
            if (cpaConfigJson == null || campaignJson == null) {
                return null;
            }
            int iOptInt = cpaConfigJson.optInt("TotalCoinsPossible", 0);
            int iOptInt2 = cpaConfigJson.optInt("TotalCoinsPossibleWithoutPromotion", iOptInt);
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = cpaConfigJson.optJSONArray("Events");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            Float fA = l6.a(campaignJson, "CPA");
            float fFloatValue = fA != null ? fA.floatValue() : 0.0f;
            boolean zOptBoolean = campaignJson.optBoolean("IsCPA", false);
            Iterator<Integer> it = f.until(0, jSONArrayOptJSONArray.length()).iterator();
            while (it.hasNext()) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(((w0) it).nextInt());
                PlaytimeCPAEvent.Companion companion = PlaytimeCPAEvent.INSTANCE;
                Intrinsics.checkNotNull(jSONObject);
                arrayList.add(companion.fromJson(jSONObject));
            }
            return new PlaytimeCPAConfig(fFloatValue, zOptBoolean, iOptInt, arrayList, iOptInt2);
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public PlaytimeCPAConfig(float f10, boolean z10, int i10, @NotNull List<PlaytimeCPAEvent> events, int i11) {
        Intrinsics.checkNotNullParameter(events, "events");
        this.cpa = f10;
        this.isCpa = z10;
        this.totalCoins = i10;
        this.events = events;
        this.totalCoinsWithoutPromotion = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlaytimeCPAConfig copy$default(PlaytimeCPAConfig playtimeCPAConfig, float f10, boolean z10, int i10, List list, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            f10 = playtimeCPAConfig.cpa;
        }
        if ((i12 & 2) != 0) {
            z10 = playtimeCPAConfig.isCpa;
        }
        if ((i12 & 4) != 0) {
            i10 = playtimeCPAConfig.totalCoins;
        }
        if ((i12 & 8) != 0) {
            list = playtimeCPAConfig.events;
        }
        if ((i12 & 16) != 0) {
            i11 = playtimeCPAConfig.totalCoinsWithoutPromotion;
        }
        int i13 = i11;
        int i14 = i10;
        return playtimeCPAConfig.copy(f10, z10, i14, list, i13);
    }

    public static final PlaytimeCPAConfig fromJson(JSONObject jSONObject, JSONObject jSONObject2) {
        return INSTANCE.fromJson(jSONObject, jSONObject2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getCpa() {
        return this.cpa;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsCpa() {
        return this.isCpa;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalCoins() {
        return this.totalCoins;
    }

    @NotNull
    public final List<PlaytimeCPAEvent> component4() {
        return this.events;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTotalCoinsWithoutPromotion() {
        return this.totalCoinsWithoutPromotion;
    }

    @NotNull
    public final PlaytimeCPAConfig copy(float cpa, boolean isCpa, int totalCoins, @NotNull List<PlaytimeCPAEvent> events, int totalCoinsWithoutPromotion) {
        Intrinsics.checkNotNullParameter(events, "events");
        return new PlaytimeCPAConfig(cpa, isCpa, totalCoins, events, totalCoinsWithoutPromotion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaytimeCPAConfig)) {
            return false;
        }
        PlaytimeCPAConfig playtimeCPAConfig = (PlaytimeCPAConfig) other;
        return Float.compare(this.cpa, playtimeCPAConfig.cpa) == 0 && this.isCpa == playtimeCPAConfig.isCpa && this.totalCoins == playtimeCPAConfig.totalCoins && Intrinsics.areEqual(this.events, playtimeCPAConfig.events) && this.totalCoinsWithoutPromotion == playtimeCPAConfig.totalCoinsWithoutPromotion;
    }

    public final float getCpa() {
        return this.cpa;
    }

    @NotNull
    public final List<PlaytimeCPAEvent> getEvents() {
        return this.events;
    }

    public final int getTotalCoins() {
        return this.totalCoins;
    }

    public final int getTotalCoinsWithoutPromotion() {
        return this.totalCoinsWithoutPromotion;
    }

    public int hashCode() {
        return this.totalCoinsWithoutPromotion + ((this.events.hashCode() + ((this.totalCoins + ((androidx.compose.animation.f.a(this.isCpa) + (Float.floatToIntBits(this.cpa) * 31)) * 31)) * 31)) * 31);
    }

    public final boolean isCpa() {
        return this.isCpa;
    }

    @NotNull
    public String toString() {
        return "PlaytimeCPAConfig(cpa=" + this.cpa + ", isCpa=" + this.isCpa + ", totalCoins=" + this.totalCoins + ", events=" + this.events + ", totalCoinsWithoutPromotion=" + this.totalCoinsWithoutPromotion + ')';
    }
}
