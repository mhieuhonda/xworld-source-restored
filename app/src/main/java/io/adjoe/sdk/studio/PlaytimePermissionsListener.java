package io.adjoe.sdk.studio;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimePermissionsListener;", "", "onError", "", "error", "Lio/adjoe/sdk/studio/PlaytimeResponseError;", "onReceived", "response", "Lio/adjoe/sdk/studio/PlaytimePermissionsResponse;", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface PlaytimePermissionsListener {
    void onError(@NotNull PlaytimeResponseError error);

    void onReceived(@NotNull PlaytimePermissionsResponse response);
}
