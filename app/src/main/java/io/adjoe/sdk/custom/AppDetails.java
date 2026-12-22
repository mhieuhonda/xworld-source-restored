package io.adjoe.sdk.custom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.g0;
import kotlin.collections.w0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.f;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u001a\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\b\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u001d\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\b\u001a\u0004\b\u001c\u0010\nR\u0017\u0010 \u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u001f\u0010\nR\u0017\u0010#\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\b\u001a\u0004\b\"\u0010\nR*\u0010,\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0017\u00102\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Lio/adjoe/sdk/custom/AppDetails;", "", "Lorg/json/JSONObject;", "json", "<init>", "(Lorg/json/JSONObject;)V", "", "a", "Ljava/lang/String;", "getPlatform", "()Ljava/lang/String;", "platform", "", "b", "I", "getAndroidVersion", "()I", "androidVersion", "c", "getRating", "rating", "d", "getNumOfRatings", "numOfRatings", "e", "getSize", "size", "f", "getInstalls", "installs", "g", "getAgeRating", "ageRating", "h", "getCategory", "category", "", "Lio/adjoe/sdk/custom/CategoryTranslation;", "i", "Ljava/util/List;", "getCategoryTranslations", "()Ljava/util/List;", "setCategoryTranslations", "(Ljava/util/List;)V", "categoryTranslations", "", "j", "Z", "getHasInAppPurchases", "()Z", "hasInAppPurchases", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppDetails.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppDetails.kt\nio/adjoe/sdk/custom/AppDetails\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,34:1\n1#2:35\n1549#3:36\n1620#3,3:37\n*S KotlinDebug\n*F\n+ 1 AppDetails.kt\nio/adjoe/sdk/custom/AppDetails\n*L\n30#1:36\n30#1:37,3\n*E\n"})
public final class AppDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String platform;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final int androidVersion;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final String rating;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final String numOfRatings;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final String size;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final String installs;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final String ageRating;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final String category;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public List categoryTranslations;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public final boolean hasInAppPurchases;

    public AppDetails(JSONObject jSONObject) {
        List listEmptyList;
        if (jSONObject == null) {
            throw new IllegalArgumentException("Null Json Object");
        }
        String strOptString = jSONObject.optString("Platform");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        this.platform = strOptString;
        this.androidVersion = jSONObject.optInt("AndroidVersion");
        String strOptString2 = jSONObject.optString("Rating");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        this.rating = strOptString2;
        String strOptString3 = jSONObject.optString("NumOfRatings");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        this.numOfRatings = strOptString3;
        String strOptString4 = jSONObject.optString("Size");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        this.size = strOptString4;
        String strOptString5 = jSONObject.optString("Installs");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        this.installs = strOptString5;
        String strOptString6 = jSONObject.optString("AgeRating");
        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
        this.ageRating = strOptString6;
        String strOptString7 = jSONObject.optString("Category");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
        this.category = strOptString7;
        this.hasInAppPurchases = jSONObject.optBoolean("HasInAppPurchases");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("CategoryTranslations");
        if (jSONArrayOptJSONArray != null) {
            IntRange intRangeUntil = f.until(0, jSONArrayOptJSONArray.length());
            listEmptyList = new ArrayList(g0.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                listEmptyList.add(new CategoryTranslation(jSONArrayOptJSONArray.getJSONObject(((w0) it).nextInt())));
            }
        } else {
            listEmptyList = f0.emptyList();
        }
        this.categoryTranslations = listEmptyList;
    }

    @NotNull
    public final String getAgeRating() {
        return this.ageRating;
    }

    public final int getAndroidVersion() {
        return this.androidVersion;
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    public final List<CategoryTranslation> getCategoryTranslations() {
        return this.categoryTranslations;
    }

    public final boolean getHasInAppPurchases() {
        return this.hasInAppPurchases;
    }

    @NotNull
    public final String getInstalls() {
        return this.installs;
    }

    @NotNull
    public final String getNumOfRatings() {
        return this.numOfRatings;
    }

    @NotNull
    public final String getPlatform() {
        return this.platform;
    }

    @NotNull
    public final String getRating() {
        return this.rating;
    }

    @NotNull
    public final String getSize() {
        return this.size;
    }

    public final void setCategoryTranslations(List<CategoryTranslation> list) {
        this.categoryTranslations = list;
    }
}
