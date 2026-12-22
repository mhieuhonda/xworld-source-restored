package io.adjoe.sdk.custom;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, d2 = {"Lio/adjoe/sdk/custom/CategoryTranslation;", "", "Lorg/json/JSONObject;", "json", "<init>", "(Lorg/json/JSONObject;)V", "", "a", "Ljava/lang/String;", "getLanguage", "()Ljava/lang/String;", IjkMediaMeta.IJKM_KEY_LANGUAGE, "b", "getName", "name", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCategoryTranslation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CategoryTranslation.kt\nio/adjoe/sdk/custom/CategoryTranslation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,16:1\n1#2:17\n*E\n"})
public final class CategoryTranslation {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String language;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String name;

    public CategoryTranslation(JSONObject jSONObject) {
        if (jSONObject == null) {
            throw new IllegalArgumentException("Null Json Object");
        }
        String strOptString = jSONObject.optString("Name");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        this.name = strOptString;
        String strOptString2 = jSONObject.optString("Language");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        this.language = strOptString2;
    }

    @NotNull
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }
}
