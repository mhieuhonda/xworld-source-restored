package com.reown.android.internal.common.model.params;

import com.reown.android.internal.common.model.type.ClientParams;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0007\t\n\u000b\f\r\u000e\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/reown/android/internal/common/model/params/CoreNotifyParams;", "Lcom/reown/android/internal/common/model/type/ClientParams;", "SubscribeParams", "MessageParams", "UpdateParams", "DeleteParams", "WatchSubscriptionsParams", "SubscriptionsChangedParams", "GetNotificationsParams", "Lcom/reown/android/internal/common/model/params/CoreNotifyParams$DeleteParams;", "Lcom/reown/android/internal/common/model/params/CoreNotifyParams$GetNotificationsParams;", "Lcom/reown/android/internal/common/model/params/CoreNotifyParams$MessageParams;", "Lcom/reown/android/internal/common/model/params/CoreNotifyParams$SubscribeParams;", "Lcom/reown/android/internal/common/model/params/CoreNotifyParams$SubscriptionsChangedParams;", "Lcom/reown/android/internal/common/model/params/CoreNotifyParams$UpdateParams;", "Lcom/reown/android/internal/common/model/params/CoreNotifyParams$WatchSubscriptionsParams;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CoreNotifyParams extends ClientParams {

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/reown/android/internal/common/model/params/CoreNotifyParams$DeleteParams;", "Lcom/reown/android/internal/common/model/params/CoreNotifyParams;", "deleteAuth", "", "<init>", "(Ljava/lang/String;)V", "getDeleteAuth", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DeleteParams implements CoreNotifyParams {

        @NotNull
        private final String deleteAuth;

        public DeleteParams(@Json(name = "deleteAuth") @NotNull String deleteAuth) {
            Intrinsics.checkNotNullParameter(deleteAuth, "deleteAuth");
            this.deleteAuth = deleteAuth;
        }

        public static /* synthetic */ DeleteParams copy$default(DeleteParams deleteParams, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = deleteParams.deleteAuth;
            }
            return deleteParams.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDeleteAuth() {
            return this.deleteAuth;
        }

        @NotNull
        public final DeleteParams copy(@Json(name = "deleteAuth") @NotNull String deleteAuth) {
            Intrinsics.checkNotNullParameter(deleteAuth, "deleteAuth");
            return new DeleteParams(deleteAuth);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeleteParams) && Intrinsics.areEqual(this.deleteAuth, ((DeleteParams) other).deleteAuth);
        }

        @NotNull
        public final String getDeleteAuth() {
            return this.deleteAuth;
        }

        public int hashCode() {
            return this.deleteAuth.hashCode();
        }

        @NotNull
        public String toString() {
            return "DeleteParams(deleteAuth=" + this.deleteAuth + ")";
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/reown/android/internal/common/model/params/CoreNotifyParams$GetNotificationsParams;", "Lcom/reown/android/internal/common/model/params/CoreNotifyParams;", "auth", "", "<init>", "(Ljava/lang/String;)V", "getAuth", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GetNotificationsParams implements CoreNotifyParams {

        @NotNull
        private final String auth;

        public GetNotificationsParams(@Json(name = "auth") @NotNull String auth) {
            Intrinsics.checkNotNullParameter(auth, "auth");
            this.auth = auth;
        }

        public static /* synthetic */ GetNotificationsParams copy$default(GetNotificationsParams getNotificationsParams, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = getNotificationsParams.auth;
            }
            return getNotificationsParams.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAuth() {
            return this.auth;
        }

        @NotNull
        public final GetNotificationsParams copy(@Json(name = "auth") @NotNull String auth) {
            Intrinsics.checkNotNullParameter(auth, "auth");
            return new GetNotificationsParams(auth);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetNotificationsParams) && Intrinsics.areEqual(this.auth, ((GetNotificationsParams) other).auth);
        }

        @NotNull
        public final String getAuth() {
            return this.auth;
        }

        public int hashCode() {
            return this.auth.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetNotificationsParams(auth=" + this.auth + ")";
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/reown/android/internal/common/model/params/CoreNotifyParams$MessageParams;", "Lcom/reown/android/internal/common/model/params/CoreNotifyParams;", "messageAuth", "", "<init>", "(Ljava/lang/String;)V", "getMessageAuth", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MessageParams implements CoreNotifyParams {

        @NotNull
        private final String messageAuth;

        public MessageParams(@Json(name = "messageAuth") @NotNull String messageAuth) {
            Intrinsics.checkNotNullParameter(messageAuth, "messageAuth");
            this.messageAuth = messageAuth;
        }

        public static /* synthetic */ MessageParams copy$default(MessageParams messageParams, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = messageParams.messageAuth;
            }
            return messageParams.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageAuth() {
            return this.messageAuth;
        }

        @NotNull
        public final MessageParams copy(@Json(name = "messageAuth") @NotNull String messageAuth) {
            Intrinsics.checkNotNullParameter(messageAuth, "messageAuth");
            return new MessageParams(messageAuth);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MessageParams) && Intrinsics.areEqual(this.messageAuth, ((MessageParams) other).messageAuth);
        }

        @NotNull
        public final String getMessageAuth() {
            return this.messageAuth;
        }

        public int hashCode() {
            return this.messageAuth.hashCode();
        }

        @NotNull
        public String toString() {
            return "MessageParams(messageAuth=" + this.messageAuth + ")";
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/reown/android/internal/common/model/params/CoreNotifyParams$SubscribeParams;", "Lcom/reown/android/internal/common/model/params/CoreNotifyParams;", "subscriptionAuth", "", "<init>", "(Ljava/lang/String;)V", "getSubscriptionAuth", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SubscribeParams implements CoreNotifyParams {

        @NotNull
        private final String subscriptionAuth;

        public SubscribeParams(@Json(name = "subscriptionAuth") @NotNull String subscriptionAuth) {
            Intrinsics.checkNotNullParameter(subscriptionAuth, "subscriptionAuth");
            this.subscriptionAuth = subscriptionAuth;
        }

        public static /* synthetic */ SubscribeParams copy$default(SubscribeParams subscribeParams, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = subscribeParams.subscriptionAuth;
            }
            return subscribeParams.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSubscriptionAuth() {
            return this.subscriptionAuth;
        }

        @NotNull
        public final SubscribeParams copy(@Json(name = "subscriptionAuth") @NotNull String subscriptionAuth) {
            Intrinsics.checkNotNullParameter(subscriptionAuth, "subscriptionAuth");
            return new SubscribeParams(subscriptionAuth);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubscribeParams) && Intrinsics.areEqual(this.subscriptionAuth, ((SubscribeParams) other).subscriptionAuth);
        }

        @NotNull
        public final String getSubscriptionAuth() {
            return this.subscriptionAuth;
        }

        public int hashCode() {
            return this.subscriptionAuth.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubscribeParams(subscriptionAuth=" + this.subscriptionAuth + ")";
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/reown/android/internal/common/model/params/CoreNotifyParams$SubscriptionsChangedParams;", "Lcom/reown/android/internal/common/model/params/CoreNotifyParams;", "subscriptionsChangedAuth", "", "<init>", "(Ljava/lang/String;)V", "getSubscriptionsChangedAuth", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SubscriptionsChangedParams implements CoreNotifyParams {

        @NotNull
        private final String subscriptionsChangedAuth;

        public SubscriptionsChangedParams(@Json(name = "subscriptionsChangedAuth") @NotNull String subscriptionsChangedAuth) {
            Intrinsics.checkNotNullParameter(subscriptionsChangedAuth, "subscriptionsChangedAuth");
            this.subscriptionsChangedAuth = subscriptionsChangedAuth;
        }

        public static /* synthetic */ SubscriptionsChangedParams copy$default(SubscriptionsChangedParams subscriptionsChangedParams, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = subscriptionsChangedParams.subscriptionsChangedAuth;
            }
            return subscriptionsChangedParams.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSubscriptionsChangedAuth() {
            return this.subscriptionsChangedAuth;
        }

        @NotNull
        public final SubscriptionsChangedParams copy(@Json(name = "subscriptionsChangedAuth") @NotNull String subscriptionsChangedAuth) {
            Intrinsics.checkNotNullParameter(subscriptionsChangedAuth, "subscriptionsChangedAuth");
            return new SubscriptionsChangedParams(subscriptionsChangedAuth);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubscriptionsChangedParams) && Intrinsics.areEqual(this.subscriptionsChangedAuth, ((SubscriptionsChangedParams) other).subscriptionsChangedAuth);
        }

        @NotNull
        public final String getSubscriptionsChangedAuth() {
            return this.subscriptionsChangedAuth;
        }

        public int hashCode() {
            return this.subscriptionsChangedAuth.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubscriptionsChangedParams(subscriptionsChangedAuth=" + this.subscriptionsChangedAuth + ")";
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/reown/android/internal/common/model/params/CoreNotifyParams$UpdateParams;", "Lcom/reown/android/internal/common/model/params/CoreNotifyParams;", "updateAuth", "", "<init>", "(Ljava/lang/String;)V", "getUpdateAuth", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UpdateParams implements CoreNotifyParams {

        @NotNull
        private final String updateAuth;

        public UpdateParams(@Json(name = "updateAuth") @NotNull String updateAuth) {
            Intrinsics.checkNotNullParameter(updateAuth, "updateAuth");
            this.updateAuth = updateAuth;
        }

        public static /* synthetic */ UpdateParams copy$default(UpdateParams updateParams, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = updateParams.updateAuth;
            }
            return updateParams.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUpdateAuth() {
            return this.updateAuth;
        }

        @NotNull
        public final UpdateParams copy(@Json(name = "updateAuth") @NotNull String updateAuth) {
            Intrinsics.checkNotNullParameter(updateAuth, "updateAuth");
            return new UpdateParams(updateAuth);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateParams) && Intrinsics.areEqual(this.updateAuth, ((UpdateParams) other).updateAuth);
        }

        @NotNull
        public final String getUpdateAuth() {
            return this.updateAuth;
        }

        public int hashCode() {
            return this.updateAuth.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateParams(updateAuth=" + this.updateAuth + ")";
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/reown/android/internal/common/model/params/CoreNotifyParams$WatchSubscriptionsParams;", "Lcom/reown/android/internal/common/model/params/CoreNotifyParams;", "watchSubscriptionsAuth", "", "<init>", "(Ljava/lang/String;)V", "getWatchSubscriptionsAuth", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class WatchSubscriptionsParams implements CoreNotifyParams {

        @NotNull
        private final String watchSubscriptionsAuth;

        public WatchSubscriptionsParams(@Json(name = "watchSubscriptionsAuth") @NotNull String watchSubscriptionsAuth) {
            Intrinsics.checkNotNullParameter(watchSubscriptionsAuth, "watchSubscriptionsAuth");
            this.watchSubscriptionsAuth = watchSubscriptionsAuth;
        }

        public static /* synthetic */ WatchSubscriptionsParams copy$default(WatchSubscriptionsParams watchSubscriptionsParams, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = watchSubscriptionsParams.watchSubscriptionsAuth;
            }
            return watchSubscriptionsParams.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getWatchSubscriptionsAuth() {
            return this.watchSubscriptionsAuth;
        }

        @NotNull
        public final WatchSubscriptionsParams copy(@Json(name = "watchSubscriptionsAuth") @NotNull String watchSubscriptionsAuth) {
            Intrinsics.checkNotNullParameter(watchSubscriptionsAuth, "watchSubscriptionsAuth");
            return new WatchSubscriptionsParams(watchSubscriptionsAuth);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WatchSubscriptionsParams) && Intrinsics.areEqual(this.watchSubscriptionsAuth, ((WatchSubscriptionsParams) other).watchSubscriptionsAuth);
        }

        @NotNull
        public final String getWatchSubscriptionsAuth() {
            return this.watchSubscriptionsAuth;
        }

        public int hashCode() {
            return this.watchSubscriptionsAuth.hashCode();
        }

        @NotNull
        public String toString() {
            return "WatchSubscriptionsParams(watchSubscriptionsAuth=" + this.watchSubscriptionsAuth + ")";
        }
    }
}
