package com.reown.android.internal.common.storage.metadata;

import com.reown.android.internal.common.model.AppMetaData;
import com.reown.android.internal.common.model.AppMetaDataType;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import q8.e;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\nJ \u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0006H&¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0006H&¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0018\u0010\n¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/reown/android/internal/common/storage/metadata/MetadataStorageRepositoryInterface;", "", "Lq8/e;", PushMessagingService.KEY_TOPIC, "Lcom/reown/android/internal/common/model/AppMetaData;", "appMetaData", "Lcom/reown/android/internal/common/model/AppMetaDataType;", "appMetaDataType", "", "insertOrAbortMetadata", "(Lq8/e;Lcom/reown/android/internal/common/model/AppMetaData;Lcom/reown/android/internal/common/model/AppMetaDataType;)V", "updateMetaData", "oldTopic", "newTopic", "updateOrAbortMetaDataTopic", "(Lq8/e;Lq8/e;Lkotlin/coroutines/e;)Ljava/lang/Object;", "deleteMetaData", "(Lq8/e;)V", "type", "", "existsByTopicAndType", "(Lq8/e;Lcom/reown/android/internal/common/model/AppMetaDataType;)Z", "getByTopicAndType", "(Lq8/e;Lcom/reown/android/internal/common/model/AppMetaDataType;)Lcom/reown/android/internal/common/model/AppMetaData;", "upsertPeerMetadata", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MetadataStorageRepositoryInterface {
    void deleteMetaData(@NotNull e topic);

    boolean existsByTopicAndType(@NotNull e topic, @NotNull AppMetaDataType type);

    AppMetaData getByTopicAndType(@NotNull e topic, @NotNull AppMetaDataType type);

    void insertOrAbortMetadata(@NotNull e topic, @NotNull AppMetaData appMetaData, @NotNull AppMetaDataType appMetaDataType);

    void updateMetaData(@NotNull e topic, @NotNull AppMetaData appMetaData, @NotNull AppMetaDataType appMetaDataType);

    Object updateOrAbortMetaDataTopic(@NotNull e eVar, @NotNull e eVar2, @NotNull kotlin.coroutines.e<? super Unit> eVar3);

    void upsertPeerMetadata(@NotNull e topic, @NotNull AppMetaData appMetaData, @NotNull AppMetaDataType appMetaDataType);
}
