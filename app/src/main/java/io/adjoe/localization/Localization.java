package io.adjoe.localization;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.c1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v8.a;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u001a\u0010\t\u001a\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lio/adjoe/localization/Localization;", "", "()V", FirebaseAnalytics.Param.CONTENT, "", "", "localizedStringFor", a.DID_METHOD_KEY, "Lio/adjoe/localization/LocalizationKey;", "updateContent", "", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Localization {

    @NotNull
    private Map<String, String> content = c1.emptyMap();

    @NotNull
    public final String localizedStringFor(@NotNull LocalizationKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = this.content.get(key.getKey());
        return str == null ? key.getDefaultValue() : str;
    }

    public final void updateContent(@NotNull Map<String, String> content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.content = content;
    }
}
