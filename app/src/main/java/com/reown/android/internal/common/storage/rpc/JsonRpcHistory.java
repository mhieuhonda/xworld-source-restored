package com.reown.android.internal.common.storage.rpc;

import com.reown.android.internal.common.json_rpc.model.JsonRpcHistoryRecord;
import com.reown.android.internal.common.model.TransportType;
import com.reown.android.push.notifications.PushMessagingService;
import com.reown.android.sdk.storage.data.dao.JsonRpcHistoryQueries;
import com.reown.foundation.util.Logger;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import q8.e;
import ub.q;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJC\u0010\u0015\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\n¢\u0006\u0004\b\"\u0010#J\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0$2\u0006\u0010\u0010\u001a\u00020\u0017¢\u0006\u0004\b%\u0010&J\u0013\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0$¢\u0006\u0004\b'\u0010(J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0$¢\u0006\u0004\b)\u0010(J\u0017\u0010*\u001a\u0004\u0018\u00010\b2\u0006\u0010!\u001a\u00020\n¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u0004\u0018\u00010\b2\u0006\u0010!\u001a\u00020\n¢\u0006\u0004\b,\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.¨\u0006/"}, d2 = {"Lcom/reown/android/internal/common/storage/rpc/JsonRpcHistory;", "", "Lcom/reown/android/sdk/storage/data/dao/JsonRpcHistoryQueries;", "jsonRpcHistoryQueries", "Lcom/reown/foundation/util/Logger;", "logger", "<init>", "(Lcom/reown/android/sdk/storage/data/dao/JsonRpcHistoryQueries;Lcom/reown/foundation/util/Logger;)V", "Lcom/reown/android/internal/common/json_rpc/model/JsonRpcHistoryRecord;", "record", "", "requestId", "", "response", "updateRecord", "(Lcom/reown/android/internal/common/json_rpc/model/JsonRpcHistoryRecord;JLjava/lang/String;)Lcom/reown/android/internal/common/json_rpc/model/JsonRpcHistoryRecord;", PushMessagingService.KEY_TOPIC, "method", PushMessagingService.KEY_BODY, "Lcom/reown/android/internal/common/model/TransportType;", "transportType", "toRecord", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/model/TransportType;)Lcom/reown/android/internal/common/json_rpc/model/JsonRpcHistoryRecord;", "Lq8/e;", "payload", "", "setRequest", "(JLq8/e;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/model/TransportType;)Z", "updateRequestWithResponse", "(JLjava/lang/String;)Lcom/reown/android/internal/common/json_rpc/model/JsonRpcHistoryRecord;", "", "deleteRecordsByTopic", "(Lq8/e;)V", "id", "deleteRecordById", "(J)V", "", "getListOfPendingRecordsByTopic", "(Lq8/e;)Ljava/util/List;", "getListOfPendingRecords", "()Ljava/util/List;", "getListOfPendingSessionRequests", "getPendingRecordById", "(J)Lcom/reown/android/internal/common/json_rpc/model/JsonRpcHistoryRecord;", "getRecordById", "Lcom/reown/android/sdk/storage/data/dao/JsonRpcHistoryQueries;", "Lcom/reown/foundation/util/Logger;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJsonRpcHistory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonRpcHistory.kt\ncom/reown/android/internal/common/storage/rpc/JsonRpcHistory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n774#2:81\n865#2,2:82\n774#2:84\n865#2,2:85\n*S KotlinDebug\n*F\n+ 1 JsonRpcHistory.kt\ncom/reown/android/internal/common/storage/rpc/JsonRpcHistory\n*L\n59#1:81\n59#1:82,2\n64#1:84\n64#1:85,2\n*E\n"})
public final class JsonRpcHistory {

    @NotNull
    private final JsonRpcHistoryQueries jsonRpcHistoryQueries;

    @NotNull
    private final Logger logger;

    /* JADX INFO: renamed from: com.reown.android.internal.common.storage.rpc.JsonRpcHistory$getListOfPendingRecords$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements q {
        public AnonymousClass1(Object obj) {
            super(6, obj, JsonRpcHistory.class, "toRecord", "toRecord(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/model/TransportType;)Lcom/reown/android/internal/common/json_rpc/model/JsonRpcHistoryRecord;", 0);
        }

        public final JsonRpcHistoryRecord invoke(long j10, String p12, String p22, String p32, String str, TransportType transportType) {
            Intrinsics.checkNotNullParameter(p12, "p1");
            Intrinsics.checkNotNullParameter(p22, "p2");
            Intrinsics.checkNotNullParameter(p32, "p3");
            return ((JsonRpcHistory) this.receiver).toRecord(j10, p12, p22, p32, str, transportType);
        }

        @Override // ub.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            return invoke(((Number) obj).longValue(), (String) obj2, (String) obj3, (String) obj4, (String) obj5, (TransportType) obj6);
        }
    }

    /* JADX INFO: renamed from: com.reown.android.internal.common.storage.rpc.JsonRpcHistory$getListOfPendingRecordsByTopic$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C10561 extends FunctionReferenceImpl implements q {
        public C10561(Object obj) {
            super(6, obj, JsonRpcHistory.class, "toRecord", "toRecord(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/model/TransportType;)Lcom/reown/android/internal/common/json_rpc/model/JsonRpcHistoryRecord;", 0);
        }

        public final JsonRpcHistoryRecord invoke(long j10, String p12, String p22, String p32, String str, TransportType transportType) {
            Intrinsics.checkNotNullParameter(p12, "p1");
            Intrinsics.checkNotNullParameter(p22, "p2");
            Intrinsics.checkNotNullParameter(p32, "p3");
            return ((JsonRpcHistory) this.receiver).toRecord(j10, p12, p22, p32, str, transportType);
        }

        @Override // ub.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            return invoke(((Number) obj).longValue(), (String) obj2, (String) obj3, (String) obj4, (String) obj5, (TransportType) obj6);
        }
    }

    /* JADX INFO: renamed from: com.reown.android.internal.common.storage.rpc.JsonRpcHistory$getListOfPendingSessionRequests$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C10571 extends FunctionReferenceImpl implements q {
        public C10571(Object obj) {
            super(6, obj, JsonRpcHistory.class, "toRecord", "toRecord(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/model/TransportType;)Lcom/reown/android/internal/common/json_rpc/model/JsonRpcHistoryRecord;", 0);
        }

        public final JsonRpcHistoryRecord invoke(long j10, String p12, String p22, String p32, String str, TransportType transportType) {
            Intrinsics.checkNotNullParameter(p12, "p1");
            Intrinsics.checkNotNullParameter(p22, "p2");
            Intrinsics.checkNotNullParameter(p32, "p3");
            return ((JsonRpcHistory) this.receiver).toRecord(j10, p12, p22, p32, str, transportType);
        }

        @Override // ub.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            return invoke(((Number) obj).longValue(), (String) obj2, (String) obj3, (String) obj4, (String) obj5, (TransportType) obj6);
        }
    }

    /* JADX INFO: renamed from: com.reown.android.internal.common.storage.rpc.JsonRpcHistory$getRecordById$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C10581 extends FunctionReferenceImpl implements q {
        public C10581(Object obj) {
            super(6, obj, JsonRpcHistory.class, "toRecord", "toRecord(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/model/TransportType;)Lcom/reown/android/internal/common/json_rpc/model/JsonRpcHistoryRecord;", 0);
        }

        public final JsonRpcHistoryRecord invoke(long j10, String p12, String p22, String p32, String str, TransportType transportType) {
            Intrinsics.checkNotNullParameter(p12, "p1");
            Intrinsics.checkNotNullParameter(p22, "p2");
            Intrinsics.checkNotNullParameter(p32, "p3");
            return ((JsonRpcHistory) this.receiver).toRecord(j10, p12, p22, p32, str, transportType);
        }

        @Override // ub.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            return invoke(((Number) obj).longValue(), (String) obj2, (String) obj3, (String) obj4, (String) obj5, (TransportType) obj6);
        }
    }

    public JsonRpcHistory(@NotNull JsonRpcHistoryQueries jsonRpcHistoryQueries, @NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(jsonRpcHistoryQueries, "jsonRpcHistoryQueries");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.jsonRpcHistoryQueries = jsonRpcHistoryQueries;
        this.logger = logger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JsonRpcHistoryRecord toRecord(long requestId, String topic, String method, String body, String response, TransportType transportType) {
        return new JsonRpcHistoryRecord(requestId, topic, method, body, response, transportType);
    }

    private final JsonRpcHistoryRecord updateRecord(JsonRpcHistoryRecord record, long requestId, String response) {
        if (record.getResponse() == null) {
            this.jsonRpcHistoryQueries.updateJsonRpcHistory(response, requestId);
            return record;
        }
        this.logger.log("Duplicated JsonRpc RequestId: " + requestId);
        return null;
    }

    public final void deleteRecordById(long id2) {
        this.jsonRpcHistoryQueries.deleteJsonRpcHistoryByRequestId(id2);
    }

    public final void deleteRecordsByTopic(@NotNull e topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.jsonRpcHistoryQueries.deleteJsonRpcHistory(topic.getValue());
    }

    @NotNull
    public final List<JsonRpcHistoryRecord> getListOfPendingRecords() {
        List<Object> listExecuteAsList = this.jsonRpcHistoryQueries.getJsonRpcRecords(new AnonymousClass1(this)).executeAsList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listExecuteAsList) {
            if (((JsonRpcHistoryRecord) obj).getResponse() == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<JsonRpcHistoryRecord> getListOfPendingRecordsByTopic(@NotNull e topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        List<Object> listExecuteAsList = this.jsonRpcHistoryQueries.getJsonRpcRecordsByTopic(topic.getValue(), new C10561(this)).executeAsList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listExecuteAsList) {
            if (((JsonRpcHistoryRecord) obj).getResponse() == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<JsonRpcHistoryRecord> getListOfPendingSessionRequests() {
        return this.jsonRpcHistoryQueries.getPendingSessionRequests(new C10571(this)).executeAsList();
    }

    public final JsonRpcHistoryRecord getPendingRecordById(long id2) {
        JsonRpcHistoryRecord jsonRpcHistoryRecord = (JsonRpcHistoryRecord) this.jsonRpcHistoryQueries.getJsonRpcHistoryRecord(id2, new JsonRpcHistory$getPendingRecordById$record$1(this)).executeAsOneOrNull();
        if (jsonRpcHistoryRecord == null || jsonRpcHistoryRecord.getResponse() != null) {
            return null;
        }
        return jsonRpcHistoryRecord;
    }

    public final JsonRpcHistoryRecord getRecordById(long id2) {
        return (JsonRpcHistoryRecord) this.jsonRpcHistoryQueries.getJsonRpcHistoryRecord(id2, new C10581(this)).executeAsOneOrNull();
    }

    public final boolean setRequest(long requestId, @NotNull e topic, @NotNull String method, @NotNull String payload, @NotNull TransportType transportType) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(transportType, "transportType");
        try {
            if (((Boolean) this.jsonRpcHistoryQueries.doesJsonRpcNotExist(requestId).executeAsOne()).booleanValue()) {
                this.jsonRpcHistoryQueries.insertOrAbortJsonRpcHistory(requestId, topic.getValue(), method, payload, transportType);
                return ((Number) this.jsonRpcHistoryQueries.selectLastInsertedRowId().executeAsOne()).longValue() > 0;
            }
            this.logger.error("Duplicated JsonRpc RequestId: " + requestId);
            return false;
        } catch (Exception e10) {
            this.logger.error(e10);
            return false;
        }
    }

    public final JsonRpcHistoryRecord updateRequestWithResponse(long requestId, @NotNull String response) {
        Intrinsics.checkNotNullParameter(response, "response");
        JsonRpcHistoryRecord jsonRpcHistoryRecord = (JsonRpcHistoryRecord) this.jsonRpcHistoryQueries.getJsonRpcHistoryRecord(requestId, new JsonRpcHistory$updateRequestWithResponse$record$1(this)).executeAsOneOrNull();
        if (jsonRpcHistoryRecord != null) {
            return updateRecord(jsonRpcHistoryRecord, requestId, response);
        }
        this.logger.log("No JsonRpcRequest matching response");
        return null;
    }
}
