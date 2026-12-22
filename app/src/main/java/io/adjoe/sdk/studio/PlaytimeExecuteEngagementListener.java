package io.adjoe.sdk.studio;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeExecuteEngagementListener;", "", "onAlreadyEngaging", "", "onError", "error", "Lio/adjoe/sdk/studio/PlaytimeResponseError;", "onFinished", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface PlaytimeExecuteEngagementListener {
    void onAlreadyEngaging();

    void onError(PlaytimeResponseError error);

    void onFinished();
}
