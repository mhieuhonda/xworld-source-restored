package io.adjoe.sdk.custom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001c\u0018\u00002\u00020\u0001B%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB\u001d\b\u0016\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\u000bJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R$\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R$\u0010\"\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018R$\u0010%\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010\u0016\u001a\u0004\b$\u0010\u0018R$\u0010(\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b'\u0010\u0018R\u0017\u0010+\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b)\u0010\u0016\u001a\u0004\b*\u0010\u0018R\u0017\u0010.\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b,\u0010\u0016\u001a\u0004\b-\u0010\u0018¨\u0006/"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeAdvancePlusConfig;", "", "Lorg/json/JSONObject;", "json", "", "sequentialKey", "bonusKey", "<init>", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)V", "sequentialEventsJson", "bonusEventsJson", "(Lorg/json/JSONObject;Lorg/json/JSONObject;)V", "", "Lio/adjoe/sdk/custom/PlaytimeAdvancePlusEvent;", "getSequentialEvents", "()Ljava/util/List;", "getBonusEvents", "toString", "()Ljava/lang/String;", "", "<set-?>", "c", "I", "getTotalCoins", "()I", "totalCoins", "d", "getTotalCoinsWithoutPromotion", "totalCoinsWithoutPromotion", "e", "getTotalSequentialCoins", "totalSequentialCoins", "f", "getTotalSequentialCoinsWithoutPromotion", "totalSequentialCoinsWithoutPromotion", "g", "getTotalBonusCoins", "totalBonusCoins", "h", "getTotalBonusCoinsWithoutPromotion", "totalBonusCoinsWithoutPromotion", "i", "getHighestSequentialEventCoins", "highestSequentialEventCoins", "j", "getHighestBonusEventCoins", "highestBonusEventCoins", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlaytimeAdvancePlusConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaytimeAdvancePlusConfig.kt\nio/adjoe/sdk/custom/PlaytimeAdvancePlusConfig\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
public final class PlaytimeAdvancePlusConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f27679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f27680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final int totalCoins;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final int totalCoinsWithoutPromotion;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final int totalSequentialCoins;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final int totalSequentialCoinsWithoutPromotion;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final int totalBonusCoins;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final int totalBonusCoinsWithoutPromotion;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final int highestSequentialEventCoins;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public final int highestBonusEventCoins;

    public PlaytimeAdvancePlusConfig(@NotNull JSONObject json, String str, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(json, "json");
        this.f27679a = new ArrayList();
        this.f27680b = new ArrayList();
        JSONArray jSONArrayOptJSONArray = json.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i10);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                this.f27679a.add(new PlaytimeAdvancePlusEvent(jSONObject));
            }
        }
        JSONArray jSONArrayOptJSONArray2 = json.optJSONArray(str2);
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i11 = 0; i11 < length2; i11++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i11);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                this.f27680b.add(new PlaytimeAdvancePlusEvent(jSONObject2));
            }
        }
        int iOptInt = json.optInt("TotalCoins", 0);
        this.totalCoins = iOptInt;
        this.totalCoinsWithoutPromotion = json.optInt("TotalCoinsWithoutPromotion", iOptInt);
        int iOptInt2 = json.optInt("TotalSequentialCoins", 0);
        this.totalSequentialCoins = iOptInt2;
        this.totalSequentialCoinsWithoutPromotion = json.optInt("TotalSequentialCoinsWithoutPromotion", iOptInt2);
        int iOptInt3 = json.optInt("TotalBonusCoins", 0);
        this.totalBonusCoins = iOptInt3;
        this.totalBonusCoinsWithoutPromotion = json.optInt("TotalBonusCoinsWithoutPromotion", iOptInt3);
        this.highestBonusEventCoins = json.optInt("HighestBonusEventCoins");
        this.highestSequentialEventCoins = json.optInt("HighestSequentialEventCoins");
    }

    @NotNull
    public final List<PlaytimeAdvancePlusEvent> getBonusEvents() {
        return this.f27680b;
    }

    public final int getHighestBonusEventCoins() {
        return this.highestBonusEventCoins;
    }

    public final int getHighestSequentialEventCoins() {
        return this.highestSequentialEventCoins;
    }

    @NotNull
    public final List<PlaytimeAdvancePlusEvent> getSequentialEvents() {
        return this.f27679a;
    }

    public final int getTotalBonusCoins() {
        return this.totalBonusCoins;
    }

    public final int getTotalBonusCoinsWithoutPromotion() {
        return this.totalBonusCoinsWithoutPromotion;
    }

    public final int getTotalCoins() {
        return this.totalCoins;
    }

    public final int getTotalCoinsWithoutPromotion() {
        return this.totalCoinsWithoutPromotion;
    }

    public final int getTotalSequentialCoins() {
        return this.totalSequentialCoins;
    }

    public final int getTotalSequentialCoinsWithoutPromotion() {
        return this.totalSequentialCoinsWithoutPromotion;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("PlaytimeAdvancePlusConfig{\n\ttotalCoins=");
        sb2.append(this.totalCoins);
        sb2.append("\n\ttotalCoinsWithoutPromotion=");
        sb2.append(this.totalCoinsWithoutPromotion);
        sb2.append("\n\tsequentialEvents=[ ");
        if (this.f27679a.isEmpty()) {
            sb2.append("\n\tEmpty");
        }
        Iterator it = this.f27679a.iterator();
        while (it.hasNext()) {
            sb2.append(((PlaytimeAdvancePlusEvent) it.next()).toString());
            sb2.append(",");
        }
        sb2.append("\n\t],\n\t bonusEvents=[ ");
        if (this.f27680b.isEmpty()) {
            sb2.append("\n\tEmpty");
        }
        Iterator it2 = this.f27680b.iterator();
        while (it2.hasNext()) {
            sb2.append(((PlaytimeAdvancePlusEvent) it2.next()).toString());
            sb2.append(",");
        }
        sb2.append("\n\t],\n\t highestBonusEventCoins=");
        sb2.append(this.highestBonusEventCoins);
        sb2.append("\n\t highestSequentialEventCoins=");
        sb2.append(this.highestSequentialEventCoins);
        sb2.append("\n\t}");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public PlaytimeAdvancePlusConfig(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int iOptInt;
        int iOptInt2;
        int iOptInt3;
        int iOptInt4;
        Integer numValueOf;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        this.f27679a = new ArrayList();
        this.f27680b = new ArrayList();
        if (jSONObject != null && (jSONArrayOptJSONArray2 = jSONObject.optJSONArray("Events")) != null) {
            int length = jSONArrayOptJSONArray2.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i10);
                Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
                this.f27679a.add(new PlaytimeAdvancePlusEvent(jSONObject3));
            }
        }
        if (jSONObject2 != null && (jSONArrayOptJSONArray = jSONObject2.optJSONArray("Events")) != null) {
            int length2 = jSONArrayOptJSONArray.length();
            for (int i11 = 0; i11 < length2; i11++) {
                JSONObject jSONObject4 = jSONArrayOptJSONArray.getJSONObject(i11);
                Intrinsics.checkNotNullExpressionValue(jSONObject4, "getJSONObject(...)");
                this.f27680b.add(new PlaytimeAdvancePlusEvent(jSONObject4));
            }
        }
        if (jSONObject != null) {
            iOptInt2 = jSONObject.optInt("TotalCoinsPossible", 0);
            iOptInt = jSONObject.optInt("TotalCoinsWithoutPromotion", iOptInt2);
        } else {
            iOptInt = 0;
            iOptInt2 = 0;
        }
        if (jSONObject2 != null) {
            iOptInt4 = jSONObject2.optInt("TotalCoinsPossible", 0);
            iOptInt3 = jSONObject2.optInt("TotalCoinsWithoutPromotion", iOptInt4);
        } else {
            iOptInt3 = 0;
            iOptInt4 = 0;
        }
        this.totalCoinsWithoutPromotion = iOptInt + iOptInt3;
        this.totalCoins = iOptInt2 + iOptInt4;
        Iterator it = this.f27680b.iterator();
        Integer num = null;
        if (it.hasNext()) {
            numValueOf = Integer.valueOf(((PlaytimeAdvancePlusEvent) it.next()).getCoins());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((PlaytimeAdvancePlusEvent) it.next()).getCoins());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        this.highestBonusEventCoins = numValueOf != null ? numValueOf.intValue() : 0;
        Iterator it2 = this.f27679a.iterator();
        if (it2.hasNext()) {
            Integer numValueOf3 = Integer.valueOf(((PlaytimeAdvancePlusEvent) it2.next()).getCoins());
            loop2: while (true) {
                num = numValueOf3;
                while (it2.hasNext()) {
                    numValueOf3 = Integer.valueOf(((PlaytimeAdvancePlusEvent) it2.next()).getCoins());
                    if (num.compareTo(numValueOf3) < 0) {
                        break;
                    }
                }
            }
        }
        this.highestSequentialEventCoins = num != null ? num.intValue() : 0;
        this.totalSequentialCoins = iOptInt2;
        this.totalSequentialCoinsWithoutPromotion = iOptInt;
        this.totalBonusCoins = iOptInt4;
        this.totalBonusCoinsWithoutPromotion = iOptInt3;
    }
}
