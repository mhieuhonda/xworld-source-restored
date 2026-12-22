package io.adjoe.internal;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lio/adjoe/internal/SDKInfoProvider;", "", "getVersionCode", "", "getVersionName", "", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface SDKInfoProvider {
    long getVersionCode();

    @NotNull
    String getVersionName();
}
