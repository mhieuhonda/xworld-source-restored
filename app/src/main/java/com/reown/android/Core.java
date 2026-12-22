package com.reown.android;

import a2.k;
import androidx.compose.animation.f;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.share.internal.ShareConstants;
import com.reown.android.internal.common.model.AppMetaDataType;
import com.reown.android.push.notifications.PushMessagingService;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.sensorsdata.analytics.android.sdk.plugin.property.beans.SAPropertyFilter;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o5.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/reown/android/Core;", "", "<init>", "()V", "Listeners", a.TAG_MODEL, "Params", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Core {

    @NotNull
    public static final Core INSTANCE = new Core();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/reown/android/Core$Listeners;", "", "PairingPing", "Lcom/reown/android/Core$Listeners$PairingPing;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listeners {

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/reown/android/Core$Listeners$PairingPing;", "Lcom/reown/android/Core$Listeners;", "onSuccess", "", "pingSuccess", "Lcom/reown/android/Core$Model$Ping$Success;", "onError", "pingError", "Lcom/reown/android/Core$Model$Ping$Error;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public interface PairingPing extends Listeners {
            void onError(@NotNull Model.Ping.Error pingError);

            void onSuccess(@NotNull Model.Ping.Success pingSuccess);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/reown/android/Core$Model;", "", "<init>", "()V", "Error", "Ping", "AppMetaData", "DeletedPairing", "ExpiredPairing", "PairingState", "Pairing", "Namespace", "Message", "Lcom/reown/android/Core$Model$AppMetaData;", "Lcom/reown/android/Core$Model$DeletedPairing;", "Lcom/reown/android/Core$Model$Error;", "Lcom/reown/android/Core$Model$ExpiredPairing;", "Lcom/reown/android/Core$Model$Message;", "Lcom/reown/android/Core$Model$Message$SessionAuthenticate$PayloadParams;", "Lcom/reown/android/Core$Model$Namespace;", "Lcom/reown/android/Core$Model$Pairing;", "Lcom/reown/android/Core$Model$PairingState;", "Lcom/reown/android/Core$Model$Ping;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Model {

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003Je\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006)"}, d2 = {"Lcom/reown/android/Core$Model$AppMetaData;", "Lcom/reown/android/Core$Model;", "name", "", "description", "url", "icons", "", "redirect", "appLink", "linkMode", "", "verifyUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDescription", "getUrl", "getIcons", "()Ljava/util/List;", "getRedirect", "getAppLink", "getLinkMode", "()Z", "getVerifyUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AppMetaData extends Model {
            private final String appLink;

            @NotNull
            private final String description;

            @NotNull
            private final List<String> icons;
            private final boolean linkMode;

            @NotNull
            private final String name;
            private final String redirect;

            @NotNull
            private final String url;
            private final String verifyUrl;

            public /* synthetic */ AppMetaData(String str, String str2, String str3, List list, String str4, String str5, boolean z10, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, list, str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? false : z10, (i10 & 128) != 0 ? null : str6);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AppMetaData copy$default(AppMetaData appMetaData, String str, String str2, String str3, List list, String str4, String str5, boolean z10, String str6, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = appMetaData.name;
                }
                if ((i10 & 2) != 0) {
                    str2 = appMetaData.description;
                }
                if ((i10 & 4) != 0) {
                    str3 = appMetaData.url;
                }
                if ((i10 & 8) != 0) {
                    list = appMetaData.icons;
                }
                if ((i10 & 16) != 0) {
                    str4 = appMetaData.redirect;
                }
                if ((i10 & 32) != 0) {
                    str5 = appMetaData.appLink;
                }
                if ((i10 & 64) != 0) {
                    z10 = appMetaData.linkMode;
                }
                if ((i10 & 128) != 0) {
                    str6 = appMetaData.verifyUrl;
                }
                boolean z11 = z10;
                String str7 = str6;
                String str8 = str4;
                String str9 = str5;
                return appMetaData.copy(str, str2, str3, list, str8, str9, z11, str7);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getName() {
                return this.name;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            @NotNull
            public final List<String> component4() {
                return this.icons;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getRedirect() {
                return this.redirect;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getAppLink() {
                return this.appLink;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final boolean getLinkMode() {
                return this.linkMode;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final String getVerifyUrl() {
                return this.verifyUrl;
            }

            @NotNull
            public final AppMetaData copy(@NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<String> icons, String redirect, String appLink, boolean linkMode, String verifyUrl) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(icons, "icons");
                return new AppMetaData(name, description, url, icons, redirect, appLink, linkMode, verifyUrl);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AppMetaData)) {
                    return false;
                }
                AppMetaData appMetaData = (AppMetaData) other;
                return Intrinsics.areEqual(this.name, appMetaData.name) && Intrinsics.areEqual(this.description, appMetaData.description) && Intrinsics.areEqual(this.url, appMetaData.url) && Intrinsics.areEqual(this.icons, appMetaData.icons) && Intrinsics.areEqual(this.redirect, appMetaData.redirect) && Intrinsics.areEqual(this.appLink, appMetaData.appLink) && this.linkMode == appMetaData.linkMode && Intrinsics.areEqual(this.verifyUrl, appMetaData.verifyUrl);
            }

            public final String getAppLink() {
                return this.appLink;
            }

            @NotNull
            public final String getDescription() {
                return this.description;
            }

            @NotNull
            public final List<String> getIcons() {
                return this.icons;
            }

            public final boolean getLinkMode() {
                return this.linkMode;
            }

            @NotNull
            public final String getName() {
                return this.name;
            }

            public final String getRedirect() {
                return this.redirect;
            }

            @NotNull
            public final String getUrl() {
                return this.url;
            }

            public final String getVerifyUrl() {
                return this.verifyUrl;
            }

            public int hashCode() {
                int iHashCode = ((((((this.name.hashCode() * 31) + this.description.hashCode()) * 31) + this.url.hashCode()) * 31) + this.icons.hashCode()) * 31;
                String str = this.redirect;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.appLink;
                int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + f.a(this.linkMode)) * 31;
                String str3 = this.verifyUrl;
                return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "AppMetaData(name=" + this.name + ", description=" + this.description + ", url=" + this.url + ", icons=" + this.icons + ", redirect=" + this.redirect + ", appLink=" + this.appLink + ", linkMode=" + this.linkMode + ", verifyUrl=" + this.verifyUrl + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AppMetaData(@NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<String> icons, String str, String str2, boolean z10, String str3) {
                super(null);
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(icons, "icons");
                this.name = name;
                this.description = description;
                this.url = url;
                this.icons = icons;
                this.redirect = str;
                this.appLink = str2;
                this.linkMode = z10;
                this.verifyUrl = str3;
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/reown/android/Core$Model$DeletedPairing;", "Lcom/reown/android/Core$Model;", PushMessagingService.KEY_TOPIC, "", "reason", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTopic", "()Ljava/lang/String;", "getReason", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DeletedPairing extends Model {

            @NotNull
            private final String reason;

            @NotNull
            private final String topic;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeletedPairing(@NotNull String topic, @NotNull String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.topic = topic;
                this.reason = reason;
            }

            public static /* synthetic */ DeletedPairing copy$default(DeletedPairing deletedPairing, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = deletedPairing.topic;
                }
                if ((i10 & 2) != 0) {
                    str2 = deletedPairing.reason;
                }
                return deletedPairing.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTopic() {
                return this.topic;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            @NotNull
            public final DeletedPairing copy(@NotNull String topic, @NotNull String reason) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new DeletedPairing(topic, reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DeletedPairing)) {
                    return false;
                }
                DeletedPairing deletedPairing = (DeletedPairing) other;
                return Intrinsics.areEqual(this.topic, deletedPairing.topic) && Intrinsics.areEqual(this.reason, deletedPairing.reason);
            }

            @NotNull
            public final String getReason() {
                return this.reason;
            }

            @NotNull
            public final String getTopic() {
                return this.topic;
            }

            public int hashCode() {
                return (this.topic.hashCode() * 31) + this.reason.hashCode();
            }

            @NotNull
            public String toString() {
                return "DeletedPairing(topic=" + this.topic + ", reason=" + this.reason + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/reown/android/Core$Model$Error;", "Lcom/reown/android/Core$Model;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends Model {

            @NotNull
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull Throwable throwable) {
                super(null);
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.throwable = throwable;
            }

            public static /* synthetic */ Error copy$default(Error error, Throwable th2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    th2 = error.throwable;
                }
                return error.copy(th2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final Error copy(@NotNull Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                return new Error(throwable);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.throwable, ((Error) other).throwable);
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public int hashCode() {
                return this.throwable.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(throwable=" + this.throwable + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/reown/android/Core$Model$ExpiredPairing;", "Lcom/reown/android/Core$Model;", "pairing", "Lcom/reown/android/Core$Model$Pairing;", "<init>", "(Lcom/reown/android/Core$Model$Pairing;)V", "getPairing", "()Lcom/reown/android/Core$Model$Pairing;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ExpiredPairing extends Model {

            @NotNull
            private final Pairing pairing;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ExpiredPairing(@NotNull Pairing pairing) {
                super(null);
                Intrinsics.checkNotNullParameter(pairing, "pairing");
                this.pairing = pairing;
            }

            public static /* synthetic */ ExpiredPairing copy$default(ExpiredPairing expiredPairing, Pairing pairing, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    pairing = expiredPairing.pairing;
                }
                return expiredPairing.copy(pairing);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Pairing getPairing() {
                return this.pairing;
            }

            @NotNull
            public final ExpiredPairing copy(@NotNull Pairing pairing) {
                Intrinsics.checkNotNullParameter(pairing, "pairing");
                return new ExpiredPairing(pairing);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ExpiredPairing) && Intrinsics.areEqual(this.pairing, ((ExpiredPairing) other).pairing);
            }

            @NotNull
            public final Pairing getPairing() {
                return this.pairing;
            }

            public int hashCode() {
                return this.pairing.hashCode();
            }

            @NotNull
            public String toString() {
                return "ExpiredPairing(pairing=" + this.pairing + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/reown/android/Core$Model$Message;", "Lcom/reown/android/Core$Model;", "<init>", "()V", "Simple", "Notify", "SessionProposal", "SessionRequest", "SessionAuthenticate", "Lcom/reown/android/Core$Model$Message$Notify;", "Lcom/reown/android/Core$Model$Message$SessionAuthenticate;", "Lcom/reown/android/Core$Model$Message$SessionProposal;", "Lcom/reown/android/Core$Model$Message$SessionRequest;", "Lcom/reown/android/Core$Model$Message$Simple;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static abstract class Message extends Model {

            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/reown/android/Core$Model$Message$Notify;", "Lcom/reown/android/Core$Model$Message;", "title", "", PushMessagingService.KEY_BODY, "url", "type", PushMessagingService.KEY_TOPIC, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getBody", "getUrl", "getType", "getTopic", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Notify extends Message {

                @NotNull
                private final String body;

                @NotNull
                private final String title;

                @NotNull
                private final String topic;

                @NotNull
                private final String type;
                private final String url;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Notify(@NotNull String title, @NotNull String body, String str, @NotNull String type, @NotNull String topic) {
                    super(null);
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(body, "body");
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    this.title = title;
                    this.body = body;
                    this.url = str;
                    this.type = type;
                    this.topic = topic;
                }

                public static /* synthetic */ Notify copy$default(Notify notify, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        str = notify.title;
                    }
                    if ((i10 & 2) != 0) {
                        str2 = notify.body;
                    }
                    if ((i10 & 4) != 0) {
                        str3 = notify.url;
                    }
                    if ((i10 & 8) != 0) {
                        str4 = notify.type;
                    }
                    if ((i10 & 16) != 0) {
                        str5 = notify.topic;
                    }
                    String str6 = str5;
                    String str7 = str3;
                    return notify.copy(str, str2, str7, str4, str6);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getBody() {
                    return this.body;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getUrl() {
                    return this.url;
                }

                @NotNull
                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getType() {
                    return this.type;
                }

                @NotNull
                /* JADX INFO: renamed from: component5, reason: from getter */
                public final String getTopic() {
                    return this.topic;
                }

                @NotNull
                public final Notify copy(@NotNull String title, @NotNull String body, String url, @NotNull String type, @NotNull String topic) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(body, "body");
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    return new Notify(title, body, url, type, topic);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Notify)) {
                        return false;
                    }
                    Notify notify = (Notify) other;
                    return Intrinsics.areEqual(this.title, notify.title) && Intrinsics.areEqual(this.body, notify.body) && Intrinsics.areEqual(this.url, notify.url) && Intrinsics.areEqual(this.type, notify.type) && Intrinsics.areEqual(this.topic, notify.topic);
                }

                @NotNull
                public final String getBody() {
                    return this.body;
                }

                @NotNull
                public final String getTitle() {
                    return this.title;
                }

                @NotNull
                public final String getTopic() {
                    return this.topic;
                }

                @NotNull
                public final String getType() {
                    return this.type;
                }

                public final String getUrl() {
                    return this.url;
                }

                public int hashCode() {
                    int iHashCode = ((this.title.hashCode() * 31) + this.body.hashCode()) * 31;
                    String str = this.url;
                    return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.type.hashCode()) * 31) + this.topic.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Notify(title=" + this.title + ", body=" + this.body + ", url=" + this.url + ", type=" + this.type + ", topic=" + this.topic + ")";
                }
            }

            @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/reown/android/Core$Model$Message$SessionAuthenticate;", "Lcom/reown/android/Core$Model$Message;", "id", "", PushMessagingService.KEY_TOPIC, "", "metadata", "Lcom/reown/android/Core$Model$AppMetaData;", "payloadParams", "Lcom/reown/android/Core$Model$Message$SessionAuthenticate$PayloadParams;", "expiry", "<init>", "(JLjava/lang/String;Lcom/reown/android/Core$Model$AppMetaData;Lcom/reown/android/Core$Model$Message$SessionAuthenticate$PayloadParams;J)V", "getId", "()J", "getTopic", "()Ljava/lang/String;", "getMetadata", "()Lcom/reown/android/Core$Model$AppMetaData;", "getPayloadParams", "()Lcom/reown/android/Core$Model$Message$SessionAuthenticate$PayloadParams;", "getExpiry", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "PayloadParams", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class SessionAuthenticate extends Message {
                private final long expiry;
                private final long id;

                @NotNull
                private final AppMetaData metadata;

                @NotNull
                private final PayloadParams payloadParams;

                @NotNull
                private final String topic;

                @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b(\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0004HÆ\u0003J\t\u0010\"\u001a\u00020\u0004HÆ\u0003J\t\u0010#\u001a\u00020\u0004HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0004HÆ\u0003J\u008f\u0001\u0010+\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0004HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014¨\u00063"}, d2 = {"Lcom/reown/android/Core$Model$Message$SessionAuthenticate$PayloadParams;", "Lcom/reown/android/Core$Model;", "chains", "", "", bf.a.DOMAIN_ATTR, "nonce", AuthenticationTokenClaims.JSON_KEY_AUD, "type", "nbf", AuthenticationTokenClaims.JSON_KEY_EXP, "statement", "requestId", "resources", AuthenticationTokenClaims.JSON_KEY_IAT, "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getChains", "()Ljava/util/List;", "getDomain", "()Ljava/lang/String;", "getNonce", "getAud", "getType", "getNbf", "getExp", "getStatement", "getRequestId", "getResources", "setResources", "(Ljava/util/List;)V", "getIat", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class PayloadParams extends Model {

                    @NotNull
                    private final String aud;

                    @NotNull
                    private final List<String> chains;

                    @NotNull
                    private final String domain;
                    private final String exp;

                    @NotNull
                    private final String iat;
                    private final String nbf;

                    @NotNull
                    private final String nonce;
                    private final String requestId;
                    private List<String> resources;
                    private final String statement;
                    private final String type;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public PayloadParams(@NotNull List<String> chains, @NotNull String domain, @NotNull String nonce, @NotNull String aud, String str, String str2, String str3, String str4, String str5, List<String> list, @NotNull String iat) {
                        super(null);
                        Intrinsics.checkNotNullParameter(chains, "chains");
                        Intrinsics.checkNotNullParameter(domain, "domain");
                        Intrinsics.checkNotNullParameter(nonce, "nonce");
                        Intrinsics.checkNotNullParameter(aud, "aud");
                        Intrinsics.checkNotNullParameter(iat, "iat");
                        this.chains = chains;
                        this.domain = domain;
                        this.nonce = nonce;
                        this.aud = aud;
                        this.type = str;
                        this.nbf = str2;
                        this.exp = str3;
                        this.statement = str4;
                        this.requestId = str5;
                        this.resources = list;
                        this.iat = iat;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static /* synthetic */ PayloadParams copy$default(PayloadParams payloadParams, List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list2, String str9, int i10, Object obj) {
                        if ((i10 & 1) != 0) {
                            list = payloadParams.chains;
                        }
                        if ((i10 & 2) != 0) {
                            str = payloadParams.domain;
                        }
                        if ((i10 & 4) != 0) {
                            str2 = payloadParams.nonce;
                        }
                        if ((i10 & 8) != 0) {
                            str3 = payloadParams.aud;
                        }
                        if ((i10 & 16) != 0) {
                            str4 = payloadParams.type;
                        }
                        if ((i10 & 32) != 0) {
                            str5 = payloadParams.nbf;
                        }
                        if ((i10 & 64) != 0) {
                            str6 = payloadParams.exp;
                        }
                        if ((i10 & 128) != 0) {
                            str7 = payloadParams.statement;
                        }
                        if ((i10 & 256) != 0) {
                            str8 = payloadParams.requestId;
                        }
                        if ((i10 & 512) != 0) {
                            list2 = payloadParams.resources;
                        }
                        if ((i10 & 1024) != 0) {
                            str9 = payloadParams.iat;
                        }
                        List list3 = list2;
                        String str10 = str9;
                        String str11 = str7;
                        String str12 = str8;
                        String str13 = str5;
                        String str14 = str6;
                        String str15 = str4;
                        String str16 = str2;
                        return payloadParams.copy(list, str, str16, str3, str15, str13, str14, str11, str12, list3, str10);
                    }

                    @NotNull
                    public final List<String> component1() {
                        return this.chains;
                    }

                    public final List<String> component10() {
                        return this.resources;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component11, reason: from getter */
                    public final String getIat() {
                        return this.iat;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final String getDomain() {
                        return this.domain;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component3, reason: from getter */
                    public final String getNonce() {
                        return this.nonce;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component4, reason: from getter */
                    public final String getAud() {
                        return this.aud;
                    }

                    /* JADX INFO: renamed from: component5, reason: from getter */
                    public final String getType() {
                        return this.type;
                    }

                    /* JADX INFO: renamed from: component6, reason: from getter */
                    public final String getNbf() {
                        return this.nbf;
                    }

                    /* JADX INFO: renamed from: component7, reason: from getter */
                    public final String getExp() {
                        return this.exp;
                    }

                    /* JADX INFO: renamed from: component8, reason: from getter */
                    public final String getStatement() {
                        return this.statement;
                    }

                    /* JADX INFO: renamed from: component9, reason: from getter */
                    public final String getRequestId() {
                        return this.requestId;
                    }

                    @NotNull
                    public final PayloadParams copy(@NotNull List<String> chains, @NotNull String domain, @NotNull String nonce, @NotNull String aud, String type, String nbf, String exp, String statement, String requestId, List<String> resources, @NotNull String iat) {
                        Intrinsics.checkNotNullParameter(chains, "chains");
                        Intrinsics.checkNotNullParameter(domain, "domain");
                        Intrinsics.checkNotNullParameter(nonce, "nonce");
                        Intrinsics.checkNotNullParameter(aud, "aud");
                        Intrinsics.checkNotNullParameter(iat, "iat");
                        return new PayloadParams(chains, domain, nonce, aud, type, nbf, exp, statement, requestId, resources, iat);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof PayloadParams)) {
                            return false;
                        }
                        PayloadParams payloadParams = (PayloadParams) other;
                        return Intrinsics.areEqual(this.chains, payloadParams.chains) && Intrinsics.areEqual(this.domain, payloadParams.domain) && Intrinsics.areEqual(this.nonce, payloadParams.nonce) && Intrinsics.areEqual(this.aud, payloadParams.aud) && Intrinsics.areEqual(this.type, payloadParams.type) && Intrinsics.areEqual(this.nbf, payloadParams.nbf) && Intrinsics.areEqual(this.exp, payloadParams.exp) && Intrinsics.areEqual(this.statement, payloadParams.statement) && Intrinsics.areEqual(this.requestId, payloadParams.requestId) && Intrinsics.areEqual(this.resources, payloadParams.resources) && Intrinsics.areEqual(this.iat, payloadParams.iat);
                    }

                    @NotNull
                    public final String getAud() {
                        return this.aud;
                    }

                    @NotNull
                    public final List<String> getChains() {
                        return this.chains;
                    }

                    @NotNull
                    public final String getDomain() {
                        return this.domain;
                    }

                    public final String getExp() {
                        return this.exp;
                    }

                    @NotNull
                    public final String getIat() {
                        return this.iat;
                    }

                    public final String getNbf() {
                        return this.nbf;
                    }

                    @NotNull
                    public final String getNonce() {
                        return this.nonce;
                    }

                    public final String getRequestId() {
                        return this.requestId;
                    }

                    public final List<String> getResources() {
                        return this.resources;
                    }

                    public final String getStatement() {
                        return this.statement;
                    }

                    public final String getType() {
                        return this.type;
                    }

                    public int hashCode() {
                        int iHashCode = ((((((this.chains.hashCode() * 31) + this.domain.hashCode()) * 31) + this.nonce.hashCode()) * 31) + this.aud.hashCode()) * 31;
                        String str = this.type;
                        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                        String str2 = this.nbf;
                        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                        String str3 = this.exp;
                        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                        String str4 = this.statement;
                        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                        String str5 = this.requestId;
                        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
                        List<String> list = this.resources;
                        return ((iHashCode6 + (list != null ? list.hashCode() : 0)) * 31) + this.iat.hashCode();
                    }

                    public final void setResources(List<String> list) {
                        this.resources = list;
                    }

                    @NotNull
                    public String toString() {
                        return "PayloadParams(chains=" + this.chains + ", domain=" + this.domain + ", nonce=" + this.nonce + ", aud=" + this.aud + ", type=" + this.type + ", nbf=" + this.nbf + ", exp=" + this.exp + ", statement=" + this.statement + ", requestId=" + this.requestId + ", resources=" + this.resources + ", iat=" + this.iat + ")";
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public SessionAuthenticate(long j10, @NotNull String topic, @NotNull AppMetaData metadata, @NotNull PayloadParams payloadParams, long j11) {
                    super(null);
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    Intrinsics.checkNotNullParameter(metadata, "metadata");
                    Intrinsics.checkNotNullParameter(payloadParams, "payloadParams");
                    this.id = j10;
                    this.topic = topic;
                    this.metadata = metadata;
                    this.payloadParams = payloadParams;
                    this.expiry = j11;
                }

                public static /* synthetic */ SessionAuthenticate copy$default(SessionAuthenticate sessionAuthenticate, long j10, String str, AppMetaData appMetaData, PayloadParams payloadParams, long j11, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        j10 = sessionAuthenticate.id;
                    }
                    long j12 = j10;
                    if ((i10 & 2) != 0) {
                        str = sessionAuthenticate.topic;
                    }
                    String str2 = str;
                    if ((i10 & 4) != 0) {
                        appMetaData = sessionAuthenticate.metadata;
                    }
                    AppMetaData appMetaData2 = appMetaData;
                    if ((i10 & 8) != 0) {
                        payloadParams = sessionAuthenticate.payloadParams;
                    }
                    PayloadParams payloadParams2 = payloadParams;
                    if ((i10 & 16) != 0) {
                        j11 = sessionAuthenticate.expiry;
                    }
                    return sessionAuthenticate.copy(j12, str2, appMetaData2, payloadParams2, j11);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final long getId() {
                    return this.id;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getTopic() {
                    return this.topic;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final AppMetaData getMetadata() {
                    return this.metadata;
                }

                @NotNull
                /* JADX INFO: renamed from: component4, reason: from getter */
                public final PayloadParams getPayloadParams() {
                    return this.payloadParams;
                }

                /* JADX INFO: renamed from: component5, reason: from getter */
                public final long getExpiry() {
                    return this.expiry;
                }

                @NotNull
                public final SessionAuthenticate copy(long id2, @NotNull String topic, @NotNull AppMetaData metadata, @NotNull PayloadParams payloadParams, long expiry) {
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    Intrinsics.checkNotNullParameter(metadata, "metadata");
                    Intrinsics.checkNotNullParameter(payloadParams, "payloadParams");
                    return new SessionAuthenticate(id2, topic, metadata, payloadParams, expiry);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof SessionAuthenticate)) {
                        return false;
                    }
                    SessionAuthenticate sessionAuthenticate = (SessionAuthenticate) other;
                    return this.id == sessionAuthenticate.id && Intrinsics.areEqual(this.topic, sessionAuthenticate.topic) && Intrinsics.areEqual(this.metadata, sessionAuthenticate.metadata) && Intrinsics.areEqual(this.payloadParams, sessionAuthenticate.payloadParams) && this.expiry == sessionAuthenticate.expiry;
                }

                public final long getExpiry() {
                    return this.expiry;
                }

                public final long getId() {
                    return this.id;
                }

                @NotNull
                public final AppMetaData getMetadata() {
                    return this.metadata;
                }

                @NotNull
                public final PayloadParams getPayloadParams() {
                    return this.payloadParams;
                }

                @NotNull
                public final String getTopic() {
                    return this.topic;
                }

                public int hashCode() {
                    return (((((((k.a(this.id) * 31) + this.topic.hashCode()) * 31) + this.metadata.hashCode()) * 31) + this.payloadParams.hashCode()) * 31) + k.a(this.expiry);
                }

                @NotNull
                public String toString() {
                    return "SessionAuthenticate(id=" + this.id + ", topic=" + this.topic + ", metadata=" + this.metadata + ", payloadParams=" + this.payloadParams + ", expiry=" + this.expiry + ")";
                }
            }

            @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\nHÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u0015\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u0015\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u0017\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\rHÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J¹\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019¨\u0006<"}, d2 = {"Lcom/reown/android/Core$Model$Message$SessionProposal;", "Lcom/reown/android/Core$Model$Message;", "id", "", "pairingTopic", "", "name", "description", "url", "icons", "", "redirect", "requiredNamespaces", "", "Lcom/reown/android/Core$Model$Namespace$Proposal;", "optionalNamespaces", SAPropertyFilter.PROPERTIES, "proposerPublicKey", "relayProtocol", "relayData", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()J", "getPairingTopic", "()Ljava/lang/String;", "getName", "getDescription", "getUrl", "getIcons", "()Ljava/util/List;", "getRedirect", "getRequiredNamespaces", "()Ljava/util/Map;", "getOptionalNamespaces", "getProperties", "getProposerPublicKey", "getRelayProtocol", "getRelayData", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class SessionProposal extends Message {

                @NotNull
                private final String description;

                @NotNull
                private final List<String> icons;
                private final long id;

                @NotNull
                private final String name;

                @NotNull
                private final Map<String, Namespace.Proposal> optionalNamespaces;

                @NotNull
                private final String pairingTopic;
                private final Map<String, String> properties;

                @NotNull
                private final String proposerPublicKey;

                @NotNull
                private final String redirect;
                private final String relayData;

                @NotNull
                private final String relayProtocol;

                @NotNull
                private final Map<String, Namespace.Proposal> requiredNamespaces;

                @NotNull
                private final String url;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public SessionProposal(long j10, @NotNull String pairingTopic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<String> icons, @NotNull String redirect, @NotNull Map<String, Namespace.Proposal> requiredNamespaces, @NotNull Map<String, Namespace.Proposal> optionalNamespaces, Map<String, String> map, @NotNull String proposerPublicKey, @NotNull String relayProtocol, String str) {
                    super(null);
                    Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(description, "description");
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(icons, "icons");
                    Intrinsics.checkNotNullParameter(redirect, "redirect");
                    Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
                    Intrinsics.checkNotNullParameter(optionalNamespaces, "optionalNamespaces");
                    Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
                    Intrinsics.checkNotNullParameter(relayProtocol, "relayProtocol");
                    this.id = j10;
                    this.pairingTopic = pairingTopic;
                    this.name = name;
                    this.description = description;
                    this.url = url;
                    this.icons = icons;
                    this.redirect = redirect;
                    this.requiredNamespaces = requiredNamespaces;
                    this.optionalNamespaces = optionalNamespaces;
                    this.properties = map;
                    this.proposerPublicKey = proposerPublicKey;
                    this.relayProtocol = relayProtocol;
                    this.relayData = str;
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final long getId() {
                    return this.id;
                }

                public final Map<String, String> component10() {
                    return this.properties;
                }

                @NotNull
                /* JADX INFO: renamed from: component11, reason: from getter */
                public final String getProposerPublicKey() {
                    return this.proposerPublicKey;
                }

                @NotNull
                /* JADX INFO: renamed from: component12, reason: from getter */
                public final String getRelayProtocol() {
                    return this.relayProtocol;
                }

                /* JADX INFO: renamed from: component13, reason: from getter */
                public final String getRelayData() {
                    return this.relayData;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getPairingTopic() {
                    return this.pairingTopic;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getName() {
                    return this.name;
                }

                @NotNull
                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getDescription() {
                    return this.description;
                }

                @NotNull
                /* JADX INFO: renamed from: component5, reason: from getter */
                public final String getUrl() {
                    return this.url;
                }

                @NotNull
                public final List<String> component6() {
                    return this.icons;
                }

                @NotNull
                /* JADX INFO: renamed from: component7, reason: from getter */
                public final String getRedirect() {
                    return this.redirect;
                }

                @NotNull
                public final Map<String, Namespace.Proposal> component8() {
                    return this.requiredNamespaces;
                }

                @NotNull
                public final Map<String, Namespace.Proposal> component9() {
                    return this.optionalNamespaces;
                }

                @NotNull
                public final SessionProposal copy(long id2, @NotNull String pairingTopic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<String> icons, @NotNull String redirect, @NotNull Map<String, Namespace.Proposal> requiredNamespaces, @NotNull Map<String, Namespace.Proposal> optionalNamespaces, Map<String, String> properties, @NotNull String proposerPublicKey, @NotNull String relayProtocol, String relayData) {
                    Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(description, "description");
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(icons, "icons");
                    Intrinsics.checkNotNullParameter(redirect, "redirect");
                    Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
                    Intrinsics.checkNotNullParameter(optionalNamespaces, "optionalNamespaces");
                    Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
                    Intrinsics.checkNotNullParameter(relayProtocol, "relayProtocol");
                    return new SessionProposal(id2, pairingTopic, name, description, url, icons, redirect, requiredNamespaces, optionalNamespaces, properties, proposerPublicKey, relayProtocol, relayData);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof SessionProposal)) {
                        return false;
                    }
                    SessionProposal sessionProposal = (SessionProposal) other;
                    return this.id == sessionProposal.id && Intrinsics.areEqual(this.pairingTopic, sessionProposal.pairingTopic) && Intrinsics.areEqual(this.name, sessionProposal.name) && Intrinsics.areEqual(this.description, sessionProposal.description) && Intrinsics.areEqual(this.url, sessionProposal.url) && Intrinsics.areEqual(this.icons, sessionProposal.icons) && Intrinsics.areEqual(this.redirect, sessionProposal.redirect) && Intrinsics.areEqual(this.requiredNamespaces, sessionProposal.requiredNamespaces) && Intrinsics.areEqual(this.optionalNamespaces, sessionProposal.optionalNamespaces) && Intrinsics.areEqual(this.properties, sessionProposal.properties) && Intrinsics.areEqual(this.proposerPublicKey, sessionProposal.proposerPublicKey) && Intrinsics.areEqual(this.relayProtocol, sessionProposal.relayProtocol) && Intrinsics.areEqual(this.relayData, sessionProposal.relayData);
                }

                @NotNull
                public final String getDescription() {
                    return this.description;
                }

                @NotNull
                public final List<String> getIcons() {
                    return this.icons;
                }

                public final long getId() {
                    return this.id;
                }

                @NotNull
                public final String getName() {
                    return this.name;
                }

                @NotNull
                public final Map<String, Namespace.Proposal> getOptionalNamespaces() {
                    return this.optionalNamespaces;
                }

                @NotNull
                public final String getPairingTopic() {
                    return this.pairingTopic;
                }

                public final Map<String, String> getProperties() {
                    return this.properties;
                }

                @NotNull
                public final String getProposerPublicKey() {
                    return this.proposerPublicKey;
                }

                @NotNull
                public final String getRedirect() {
                    return this.redirect;
                }

                public final String getRelayData() {
                    return this.relayData;
                }

                @NotNull
                public final String getRelayProtocol() {
                    return this.relayProtocol;
                }

                @NotNull
                public final Map<String, Namespace.Proposal> getRequiredNamespaces() {
                    return this.requiredNamespaces;
                }

                @NotNull
                public final String getUrl() {
                    return this.url;
                }

                public int hashCode() {
                    int iA = ((((((((((((((((k.a(this.id) * 31) + this.pairingTopic.hashCode()) * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + this.url.hashCode()) * 31) + this.icons.hashCode()) * 31) + this.redirect.hashCode()) * 31) + this.requiredNamespaces.hashCode()) * 31) + this.optionalNamespaces.hashCode()) * 31;
                    Map<String, String> map = this.properties;
                    int iHashCode = (((((iA + (map == null ? 0 : map.hashCode())) * 31) + this.proposerPublicKey.hashCode()) * 31) + this.relayProtocol.hashCode()) * 31;
                    String str = this.relayData;
                    return iHashCode + (str != null ? str.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "SessionProposal(id=" + this.id + ", pairingTopic=" + this.pairingTopic + ", name=" + this.name + ", description=" + this.description + ", url=" + this.url + ", icons=" + this.icons + ", redirect=" + this.redirect + ", requiredNamespaces=" + this.requiredNamespaces + ", optionalNamespaces=" + this.optionalNamespaces + ", properties=" + this.properties + ", proposerPublicKey=" + this.proposerPublicKey + ", relayProtocol=" + this.relayProtocol + ", relayData=" + this.relayData + ")";
                }
            }

            @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/reown/android/Core$Model$Message$SessionRequest;", "Lcom/reown/android/Core$Model$Message;", PushMessagingService.KEY_TOPIC, "", "chainId", "peerMetaData", "Lcom/reown/android/Core$Model$AppMetaData;", "request", "Lcom/reown/android/Core$Model$Message$SessionRequest$JSONRPCRequest;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/Core$Model$AppMetaData;Lcom/reown/android/Core$Model$Message$SessionRequest$JSONRPCRequest;)V", "getTopic", "()Ljava/lang/String;", "getChainId", "getPeerMetaData", "()Lcom/reown/android/Core$Model$AppMetaData;", "getRequest", "()Lcom/reown/android/Core$Model$Message$SessionRequest$JSONRPCRequest;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "JSONRPCRequest", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class SessionRequest extends Message {
                private final String chainId;
                private final AppMetaData peerMetaData;

                @NotNull
                private final JSONRPCRequest request;

                @NotNull
                private final String topic;

                @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/reown/android/Core$Model$Message$SessionRequest$JSONRPCRequest;", "", "id", "", "method", "", "params", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "getId", "()J", "getMethod", "()Ljava/lang/String;", "getParams", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class JSONRPCRequest {
                    private final long id;

                    @NotNull
                    private final String method;

                    @NotNull
                    private final String params;

                    public JSONRPCRequest(long j10, @NotNull String method, @NotNull String params) {
                        Intrinsics.checkNotNullParameter(method, "method");
                        Intrinsics.checkNotNullParameter(params, "params");
                        this.id = j10;
                        this.method = method;
                        this.params = params;
                    }

                    public static /* synthetic */ JSONRPCRequest copy$default(JSONRPCRequest jSONRPCRequest, long j10, String str, String str2, int i10, Object obj) {
                        if ((i10 & 1) != 0) {
                            j10 = jSONRPCRequest.id;
                        }
                        if ((i10 & 2) != 0) {
                            str = jSONRPCRequest.method;
                        }
                        if ((i10 & 4) != 0) {
                            str2 = jSONRPCRequest.params;
                        }
                        return jSONRPCRequest.copy(j10, str, str2);
                    }

                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final long getId() {
                        return this.id;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final String getMethod() {
                        return this.method;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component3, reason: from getter */
                    public final String getParams() {
                        return this.params;
                    }

                    @NotNull
                    public final JSONRPCRequest copy(long id2, @NotNull String method, @NotNull String params) {
                        Intrinsics.checkNotNullParameter(method, "method");
                        Intrinsics.checkNotNullParameter(params, "params");
                        return new JSONRPCRequest(id2, method, params);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof JSONRPCRequest)) {
                            return false;
                        }
                        JSONRPCRequest jSONRPCRequest = (JSONRPCRequest) other;
                        return this.id == jSONRPCRequest.id && Intrinsics.areEqual(this.method, jSONRPCRequest.method) && Intrinsics.areEqual(this.params, jSONRPCRequest.params);
                    }

                    public final long getId() {
                        return this.id;
                    }

                    @NotNull
                    public final String getMethod() {
                        return this.method;
                    }

                    @NotNull
                    public final String getParams() {
                        return this.params;
                    }

                    public int hashCode() {
                        return (((k.a(this.id) * 31) + this.method.hashCode()) * 31) + this.params.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "JSONRPCRequest(id=" + this.id + ", method=" + this.method + ", params=" + this.params + ")";
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public SessionRequest(@NotNull String topic, String str, AppMetaData appMetaData, @NotNull JSONRPCRequest request) {
                    super(null);
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    Intrinsics.checkNotNullParameter(request, "request");
                    this.topic = topic;
                    this.chainId = str;
                    this.peerMetaData = appMetaData;
                    this.request = request;
                }

                public static /* synthetic */ SessionRequest copy$default(SessionRequest sessionRequest, String str, String str2, AppMetaData appMetaData, JSONRPCRequest jSONRPCRequest, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        str = sessionRequest.topic;
                    }
                    if ((i10 & 2) != 0) {
                        str2 = sessionRequest.chainId;
                    }
                    if ((i10 & 4) != 0) {
                        appMetaData = sessionRequest.peerMetaData;
                    }
                    if ((i10 & 8) != 0) {
                        jSONRPCRequest = sessionRequest.request;
                    }
                    return sessionRequest.copy(str, str2, appMetaData, jSONRPCRequest);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getTopic() {
                    return this.topic;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getChainId() {
                    return this.chainId;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final AppMetaData getPeerMetaData() {
                    return this.peerMetaData;
                }

                @NotNull
                /* JADX INFO: renamed from: component4, reason: from getter */
                public final JSONRPCRequest getRequest() {
                    return this.request;
                }

                @NotNull
                public final SessionRequest copy(@NotNull String topic, String chainId, AppMetaData peerMetaData, @NotNull JSONRPCRequest request) {
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    Intrinsics.checkNotNullParameter(request, "request");
                    return new SessionRequest(topic, chainId, peerMetaData, request);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof SessionRequest)) {
                        return false;
                    }
                    SessionRequest sessionRequest = (SessionRequest) other;
                    return Intrinsics.areEqual(this.topic, sessionRequest.topic) && Intrinsics.areEqual(this.chainId, sessionRequest.chainId) && Intrinsics.areEqual(this.peerMetaData, sessionRequest.peerMetaData) && Intrinsics.areEqual(this.request, sessionRequest.request);
                }

                public final String getChainId() {
                    return this.chainId;
                }

                public final AppMetaData getPeerMetaData() {
                    return this.peerMetaData;
                }

                @NotNull
                public final JSONRPCRequest getRequest() {
                    return this.request;
                }

                @NotNull
                public final String getTopic() {
                    return this.topic;
                }

                public int hashCode() {
                    int iHashCode = this.topic.hashCode() * 31;
                    String str = this.chainId;
                    int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                    AppMetaData appMetaData = this.peerMetaData;
                    return ((iHashCode2 + (appMetaData != null ? appMetaData.hashCode() : 0)) * 31) + this.request.hashCode();
                }

                @NotNull
                public String toString() {
                    return "SessionRequest(topic=" + this.topic + ", chainId=" + this.chainId + ", peerMetaData=" + this.peerMetaData + ", request=" + this.request + ")";
                }
            }

            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/reown/android/Core$Model$Message$Simple;", "Lcom/reown/android/Core$Model$Message;", "title", "", PushMessagingService.KEY_BODY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getBody", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Simple extends Message {

                @NotNull
                private final String body;

                @NotNull
                private final String title;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Simple(@NotNull String title, @NotNull String body) {
                    super(null);
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(body, "body");
                    this.title = title;
                    this.body = body;
                }

                public static /* synthetic */ Simple copy$default(Simple simple, String str, String str2, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        str = simple.title;
                    }
                    if ((i10 & 2) != 0) {
                        str2 = simple.body;
                    }
                    return simple.copy(str, str2);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getBody() {
                    return this.body;
                }

                @NotNull
                public final Simple copy(@NotNull String title, @NotNull String body) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(body, "body");
                    return new Simple(title, body);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Simple)) {
                        return false;
                    }
                    Simple simple = (Simple) other;
                    return Intrinsics.areEqual(this.title, simple.title) && Intrinsics.areEqual(this.body, simple.body);
                }

                @NotNull
                public final String getBody() {
                    return this.body;
                }

                @NotNull
                public final String getTitle() {
                    return this.title;
                }

                public int hashCode() {
                    return (this.title.hashCode() * 31) + this.body.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Simple(title=" + this.title + ", body=" + this.body + ")";
                }
            }

            public /* synthetic */ Message(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Message() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/reown/android/Core$Model$Namespace;", "Lcom/reown/android/Core$Model;", "<init>", "()V", "Proposal", "Session", "Lcom/reown/android/Core$Model$Namespace$Proposal;", "Lcom/reown/android/Core$Model$Namespace$Session;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static abstract class Namespace extends Model {

            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J;\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/reown/android/Core$Model$Namespace$Proposal;", "Lcom/reown/android/Core$Model$Namespace;", "chains", "", "", "methods", DbParams.TABLE_EVENTS, "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getChains", "()Ljava/util/List;", "getMethods", "getEvents", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Proposal extends Namespace {
                private final List<String> chains;

                @NotNull
                private final List<String> events;

                @NotNull
                private final List<String> methods;

                public /* synthetic */ Proposal(List list, List list2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? null : list, list2, list3);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ Proposal copy$default(Proposal proposal, List list, List list2, List list3, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        list = proposal.chains;
                    }
                    if ((i10 & 2) != 0) {
                        list2 = proposal.methods;
                    }
                    if ((i10 & 4) != 0) {
                        list3 = proposal.events;
                    }
                    return proposal.copy(list, list2, list3);
                }

                public final List<String> component1() {
                    return this.chains;
                }

                @NotNull
                public final List<String> component2() {
                    return this.methods;
                }

                @NotNull
                public final List<String> component3() {
                    return this.events;
                }

                @NotNull
                public final Proposal copy(List<String> chains, @NotNull List<String> methods, @NotNull List<String> events) {
                    Intrinsics.checkNotNullParameter(methods, "methods");
                    Intrinsics.checkNotNullParameter(events, "events");
                    return new Proposal(chains, methods, events);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Proposal)) {
                        return false;
                    }
                    Proposal proposal = (Proposal) other;
                    return Intrinsics.areEqual(this.chains, proposal.chains) && Intrinsics.areEqual(this.methods, proposal.methods) && Intrinsics.areEqual(this.events, proposal.events);
                }

                public final List<String> getChains() {
                    return this.chains;
                }

                @NotNull
                public final List<String> getEvents() {
                    return this.events;
                }

                @NotNull
                public final List<String> getMethods() {
                    return this.methods;
                }

                public int hashCode() {
                    List<String> list = this.chains;
                    return ((((list == null ? 0 : list.hashCode()) * 31) + this.methods.hashCode()) * 31) + this.events.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Proposal(chains=" + this.chains + ", methods=" + this.methods + ", events=" + this.events + ")";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Proposal(List<String> list, @NotNull List<String> methods, @NotNull List<String> events) {
                    super(null);
                    Intrinsics.checkNotNullParameter(methods, "methods");
                    Intrinsics.checkNotNullParameter(events, "events");
                    this.chains = list;
                    this.methods = methods;
                    this.events = events;
                }
            }

            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JK\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/reown/android/Core$Model$Namespace$Session;", "Lcom/reown/android/Core$Model$Namespace;", "chains", "", "", "accounts", "methods", DbParams.TABLE_EVENTS, "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getChains", "()Ljava/util/List;", "getAccounts", "getMethods", "getEvents", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Session extends Namespace {

                @NotNull
                private final List<String> accounts;
                private final List<String> chains;

                @NotNull
                private final List<String> events;

                @NotNull
                private final List<String> methods;

                public /* synthetic */ Session(List list, List list2, List list3, List list4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? null : list, list2, list3, list4);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ Session copy$default(Session session, List list, List list2, List list3, List list4, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        list = session.chains;
                    }
                    if ((i10 & 2) != 0) {
                        list2 = session.accounts;
                    }
                    if ((i10 & 4) != 0) {
                        list3 = session.methods;
                    }
                    if ((i10 & 8) != 0) {
                        list4 = session.events;
                    }
                    return session.copy(list, list2, list3, list4);
                }

                public final List<String> component1() {
                    return this.chains;
                }

                @NotNull
                public final List<String> component2() {
                    return this.accounts;
                }

                @NotNull
                public final List<String> component3() {
                    return this.methods;
                }

                @NotNull
                public final List<String> component4() {
                    return this.events;
                }

                @NotNull
                public final Session copy(List<String> chains, @NotNull List<String> accounts, @NotNull List<String> methods, @NotNull List<String> events) {
                    Intrinsics.checkNotNullParameter(accounts, "accounts");
                    Intrinsics.checkNotNullParameter(methods, "methods");
                    Intrinsics.checkNotNullParameter(events, "events");
                    return new Session(chains, accounts, methods, events);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Session)) {
                        return false;
                    }
                    Session session = (Session) other;
                    return Intrinsics.areEqual(this.chains, session.chains) && Intrinsics.areEqual(this.accounts, session.accounts) && Intrinsics.areEqual(this.methods, session.methods) && Intrinsics.areEqual(this.events, session.events);
                }

                @NotNull
                public final List<String> getAccounts() {
                    return this.accounts;
                }

                public final List<String> getChains() {
                    return this.chains;
                }

                @NotNull
                public final List<String> getEvents() {
                    return this.events;
                }

                @NotNull
                public final List<String> getMethods() {
                    return this.methods;
                }

                public int hashCode() {
                    List<String> list = this.chains;
                    return ((((((list == null ? 0 : list.hashCode()) * 31) + this.accounts.hashCode()) * 31) + this.methods.hashCode()) * 31) + this.events.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Session(chains=" + this.chains + ", accounts=" + this.accounts + ", methods=" + this.methods + ", events=" + this.events + ")";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Session(List<String> list, @NotNull List<String> accounts, @NotNull List<String> methods, @NotNull List<String> events) {
                    super(null);
                    Intrinsics.checkNotNullParameter(accounts, "accounts");
                    Intrinsics.checkNotNullParameter(methods, "methods");
                    Intrinsics.checkNotNullParameter(events, "events");
                    this.chains = list;
                    this.accounts = accounts;
                    this.methods = methods;
                    this.events = events;
                }
            }

            public /* synthetic */ Namespace(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Namespace() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J]\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u001c\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u000b\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006,"}, d2 = {"Lcom/reown/android/Core$Model$Pairing;", "Lcom/reown/android/Core$Model;", PushMessagingService.KEY_TOPIC, "", "expiry", "", "peerAppMetaData", "Lcom/reown/android/Core$Model$AppMetaData;", "relayProtocol", "relayData", ShareConstants.MEDIA_URI, "isActive", "", "registeredMethods", "<init>", "(Ljava/lang/String;JLcom/reown/android/Core$Model$AppMetaData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getTopic", "()Ljava/lang/String;", "getExpiry", "()J", "getPeerAppMetaData", "()Lcom/reown/android/Core$Model$AppMetaData;", "getRelayProtocol", "getRelayData", "getUri", "isActive$annotations", "()V", "()Z", "getRegisteredMethods", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Pairing extends Model {
            private final long expiry;
            private final boolean isActive;
            private final AppMetaData peerAppMetaData;

            @NotNull
            private final String registeredMethods;
            private final String relayData;

            @NotNull
            private final String relayProtocol;

            @NotNull
            private final String topic;

            @NotNull
            private final String uri;

            public /* synthetic */ Pairing(String str, long j10, AppMetaData appMetaData, String str2, String str3, String str4, boolean z10, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, j10, (i10 & 4) != 0 ? null : appMetaData, str2, str3, str4, z10, str5);
            }

            public static /* synthetic */ Pairing copy$default(Pairing pairing, String str, long j10, AppMetaData appMetaData, String str2, String str3, String str4, boolean z10, String str5, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = pairing.topic;
                }
                if ((i10 & 2) != 0) {
                    j10 = pairing.expiry;
                }
                if ((i10 & 4) != 0) {
                    appMetaData = pairing.peerAppMetaData;
                }
                if ((i10 & 8) != 0) {
                    str2 = pairing.relayProtocol;
                }
                if ((i10 & 16) != 0) {
                    str3 = pairing.relayData;
                }
                if ((i10 & 32) != 0) {
                    str4 = pairing.uri;
                }
                if ((i10 & 64) != 0) {
                    z10 = pairing.isActive;
                }
                if ((i10 & 128) != 0) {
                    str5 = pairing.registeredMethods;
                }
                boolean z11 = z10;
                String str6 = str5;
                return pairing.copy(str, j10, appMetaData, str2, str3, str4, z11, str6);
            }

            public static /* synthetic */ void isActive$annotations() {
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTopic() {
                return this.topic;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final long getExpiry() {
                return this.expiry;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final AppMetaData getPeerAppMetaData() {
                return this.peerAppMetaData;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getRelayProtocol() {
                return this.relayProtocol;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getRelayData() {
                return this.relayData;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getUri() {
                return this.uri;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final boolean getIsActive() {
                return this.isActive;
            }

            @NotNull
            /* JADX INFO: renamed from: component8, reason: from getter */
            public final String getRegisteredMethods() {
                return this.registeredMethods;
            }

            @NotNull
            public final Pairing copy(@NotNull String topic, long expiry, AppMetaData peerAppMetaData, @NotNull String relayProtocol, String relayData, @NotNull String uri, boolean isActive, @NotNull String registeredMethods) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(relayProtocol, "relayProtocol");
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(registeredMethods, "registeredMethods");
                return new Pairing(topic, expiry, peerAppMetaData, relayProtocol, relayData, uri, isActive, registeredMethods);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Pairing)) {
                    return false;
                }
                Pairing pairing = (Pairing) other;
                return Intrinsics.areEqual(this.topic, pairing.topic) && this.expiry == pairing.expiry && Intrinsics.areEqual(this.peerAppMetaData, pairing.peerAppMetaData) && Intrinsics.areEqual(this.relayProtocol, pairing.relayProtocol) && Intrinsics.areEqual(this.relayData, pairing.relayData) && Intrinsics.areEqual(this.uri, pairing.uri) && this.isActive == pairing.isActive && Intrinsics.areEqual(this.registeredMethods, pairing.registeredMethods);
            }

            public final long getExpiry() {
                return this.expiry;
            }

            public final AppMetaData getPeerAppMetaData() {
                return this.peerAppMetaData;
            }

            @NotNull
            public final String getRegisteredMethods() {
                return this.registeredMethods;
            }

            public final String getRelayData() {
                return this.relayData;
            }

            @NotNull
            public final String getRelayProtocol() {
                return this.relayProtocol;
            }

            @NotNull
            public final String getTopic() {
                return this.topic;
            }

            @NotNull
            public final String getUri() {
                return this.uri;
            }

            public int hashCode() {
                int iHashCode = ((this.topic.hashCode() * 31) + k.a(this.expiry)) * 31;
                AppMetaData appMetaData = this.peerAppMetaData;
                int iHashCode2 = (((iHashCode + (appMetaData == null ? 0 : appMetaData.hashCode())) * 31) + this.relayProtocol.hashCode()) * 31;
                String str = this.relayData;
                return ((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.uri.hashCode()) * 31) + f.a(this.isActive)) * 31) + this.registeredMethods.hashCode();
            }

            public final boolean isActive() {
                return this.isActive;
            }

            @NotNull
            public String toString() {
                return "Pairing(topic=" + this.topic + ", expiry=" + this.expiry + ", peerAppMetaData=" + this.peerAppMetaData + ", relayProtocol=" + this.relayProtocol + ", relayData=" + this.relayData + ", uri=" + this.uri + ", isActive=" + this.isActive + ", registeredMethods=" + this.registeredMethods + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Pairing(@NotNull String topic, long j10, AppMetaData appMetaData, @NotNull String relayProtocol, String str, @NotNull String uri, boolean z10, @NotNull String registeredMethods) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(relayProtocol, "relayProtocol");
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(registeredMethods, "registeredMethods");
                this.topic = topic;
                this.expiry = j10;
                this.peerAppMetaData = appMetaData;
                this.relayProtocol = relayProtocol;
                this.relayData = str;
                this.uri = uri;
                this.isActive = z10;
                this.registeredMethods = registeredMethods;
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/reown/android/Core$Model$PairingState;", "Lcom/reown/android/Core$Model;", "isPairingState", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PairingState extends Model {
            private final boolean isPairingState;

            public PairingState(boolean z10) {
                super(null);
                this.isPairingState = z10;
            }

            public static /* synthetic */ PairingState copy$default(PairingState pairingState, boolean z10, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    z10 = pairingState.isPairingState;
                }
                return pairingState.copy(z10);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsPairingState() {
                return this.isPairingState;
            }

            @NotNull
            public final PairingState copy(boolean isPairingState) {
                return new PairingState(isPairingState);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PairingState) && this.isPairingState == ((PairingState) other).isPairingState;
            }

            public int hashCode() {
                return f.a(this.isPairingState);
            }

            public final boolean isPairingState() {
                return this.isPairingState;
            }

            @NotNull
            public String toString() {
                return "PairingState(isPairingState=" + this.isPairingState + ")";
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/reown/android/Core$Model$Ping;", "Lcom/reown/android/Core$Model;", "<init>", "()V", "Success", "Error", "Lcom/reown/android/Core$Model$Ping$Error;", "Lcom/reown/android/Core$Model$Ping$Success;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static abstract class Ping extends Model {

            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/reown/android/Core$Model$Ping$Error;", "Lcom/reown/android/Core$Model$Ping;", "error", "", "<init>", "(Ljava/lang/Throwable;)V", "getError", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Error extends Ping {

                @NotNull
                private final Throwable error;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Error(@NotNull Throwable error) {
                    super(null);
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.error = error;
                }

                public static /* synthetic */ Error copy$default(Error error, Throwable th2, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        th2 = error.error;
                    }
                    return error.copy(th2);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final Throwable getError() {
                    return this.error;
                }

                @NotNull
                public final Error copy(@NotNull Throwable error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    return new Error(error);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
                }

                @NotNull
                public final Throwable getError() {
                    return this.error;
                }

                public int hashCode() {
                    return this.error.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Error(error=" + this.error + ")";
                }
            }

            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/reown/android/Core$Model$Ping$Success;", "Lcom/reown/android/Core$Model$Ping;", PushMessagingService.KEY_TOPIC, "", "<init>", "(Ljava/lang/String;)V", "getTopic", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Success extends Ping {

                @NotNull
                private final String topic;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Success(@NotNull String topic) {
                    super(null);
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    this.topic = topic;
                }

                public static /* synthetic */ Success copy$default(Success success, String str, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        str = success.topic;
                    }
                    return success.copy(str);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getTopic() {
                    return this.topic;
                }

                @NotNull
                public final Success copy(@NotNull String topic) {
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    return new Success(topic);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Success) && Intrinsics.areEqual(this.topic, ((Success) other).topic);
                }

                @NotNull
                public final String getTopic() {
                    return this.topic;
                }

                public int hashCode() {
                    return this.topic.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Success(topic=" + this.topic + ")";
                }
            }

            public /* synthetic */ Ping(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Ping() {
                super(null);
            }
        }

        public /* synthetic */ Model(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Model() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/reown/android/Core$Params;", "", "<init>", "()V", "Ping", "Pair", "Disconnect", "Delete", "RequestReceived", "UpdateMetadata", "Lcom/reown/android/Core$Params$Delete;", "Lcom/reown/android/Core$Params$Disconnect;", "Lcom/reown/android/Core$Params$Pair;", "Lcom/reown/android/Core$Params$Ping;", "Lcom/reown/android/Core$Params$RequestReceived;", "Lcom/reown/android/Core$Params$UpdateMetadata;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Params {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/reown/android/Core$Params$Delete;", "Lcom/reown/android/Core$Params;", PushMessagingService.KEY_TOPIC, "", "<init>", "(Ljava/lang/String;)V", "getTopic", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Delete extends Params {

            @NotNull
            private final String topic;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Delete(@NotNull String topic) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                this.topic = topic;
            }

            public static /* synthetic */ Delete copy$default(Delete delete, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = delete.topic;
                }
                return delete.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTopic() {
                return this.topic;
            }

            @NotNull
            public final Delete copy(@NotNull String topic) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                return new Delete(topic);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Delete) && Intrinsics.areEqual(this.topic, ((Delete) other).topic);
            }

            @NotNull
            public final String getTopic() {
                return this.topic;
            }

            public int hashCode() {
                return this.topic.hashCode();
            }

            @NotNull
            public String toString() {
                return "Delete(topic=" + this.topic + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/reown/android/Core$Params$Disconnect;", "Lcom/reown/android/Core$Params;", PushMessagingService.KEY_TOPIC, "", "<init>", "(Ljava/lang/String;)V", "getTopic", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Disconnect extends Params {

            @NotNull
            private final String topic;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Disconnect(@NotNull String topic) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                this.topic = topic;
            }

            public static /* synthetic */ Disconnect copy$default(Disconnect disconnect, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = disconnect.topic;
                }
                return disconnect.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTopic() {
                return this.topic;
            }

            @NotNull
            public final Disconnect copy(@NotNull String topic) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                return new Disconnect(topic);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Disconnect) && Intrinsics.areEqual(this.topic, ((Disconnect) other).topic);
            }

            @NotNull
            public final String getTopic() {
                return this.topic;
            }

            public int hashCode() {
                return this.topic.hashCode();
            }

            @NotNull
            public String toString() {
                return "Disconnect(topic=" + this.topic + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/reown/android/Core$Params$Pair;", "Lcom/reown/android/Core$Params;", ShareConstants.MEDIA_URI, "", "<init>", "(Ljava/lang/String;)V", "getUri", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Pair extends Params {

            @NotNull
            private final String uri;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Pair(@NotNull String uri) {
                super(null);
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.uri = uri;
            }

            public static /* synthetic */ Pair copy$default(Pair pair, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = pair.uri;
                }
                return pair.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getUri() {
                return this.uri;
            }

            @NotNull
            public final Pair copy(@NotNull String uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                return new Pair(uri);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Pair) && Intrinsics.areEqual(this.uri, ((Pair) other).uri);
            }

            @NotNull
            public final String getUri() {
                return this.uri;
            }

            public int hashCode() {
                return this.uri.hashCode();
            }

            @NotNull
            public String toString() {
                return "Pair(uri=" + this.uri + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/reown/android/Core$Params$Ping;", "Lcom/reown/android/Core$Params;", PushMessagingService.KEY_TOPIC, "", "<init>", "(Ljava/lang/String;)V", "getTopic", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Ping extends Params {

            @NotNull
            private final String topic;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Ping(@NotNull String topic) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                this.topic = topic;
            }

            public static /* synthetic */ Ping copy$default(Ping ping, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = ping.topic;
                }
                return ping.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTopic() {
                return this.topic;
            }

            @NotNull
            public final Ping copy(@NotNull String topic) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                return new Ping(topic);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Ping) && Intrinsics.areEqual(this.topic, ((Ping) other).topic);
            }

            @NotNull
            public final String getTopic() {
                return this.topic;
            }

            public int hashCode() {
                return this.topic.hashCode();
            }

            @NotNull
            public String toString() {
                return "Ping(topic=" + this.topic + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/reown/android/Core$Params$RequestReceived;", "Lcom/reown/android/Core$Params;", PushMessagingService.KEY_TOPIC, "", "<init>", "(Ljava/lang/String;)V", "getTopic", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class RequestReceived extends Params {

            @NotNull
            private final String topic;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RequestReceived(@NotNull String topic) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                this.topic = topic;
            }

            public static /* synthetic */ RequestReceived copy$default(RequestReceived requestReceived, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = requestReceived.topic;
                }
                return requestReceived.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTopic() {
                return this.topic;
            }

            @NotNull
            public final RequestReceived copy(@NotNull String topic) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                return new RequestReceived(topic);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RequestReceived) && Intrinsics.areEqual(this.topic, ((RequestReceived) other).topic);
            }

            @NotNull
            public final String getTopic() {
                return this.topic;
            }

            public int hashCode() {
                return this.topic.hashCode();
            }

            @NotNull
            public String toString() {
                return "RequestReceived(topic=" + this.topic + ")";
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/reown/android/Core$Params$UpdateMetadata;", "Lcom/reown/android/Core$Params;", PushMessagingService.KEY_TOPIC, "", "metadata", "Lcom/reown/android/Core$Model$AppMetaData;", "metaDataType", "Lcom/reown/android/internal/common/model/AppMetaDataType;", "<init>", "(Ljava/lang/String;Lcom/reown/android/Core$Model$AppMetaData;Lcom/reown/android/internal/common/model/AppMetaDataType;)V", "getTopic", "()Ljava/lang/String;", "getMetadata", "()Lcom/reown/android/Core$Model$AppMetaData;", "getMetaDataType", "()Lcom/reown/android/internal/common/model/AppMetaDataType;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UpdateMetadata extends Params {

            @NotNull
            private final AppMetaDataType metaDataType;

            @NotNull
            private final Model.AppMetaData metadata;

            @NotNull
            private final String topic;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateMetadata(@NotNull String topic, @NotNull Model.AppMetaData metadata, @NotNull AppMetaDataType metaDataType) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(metadata, "metadata");
                Intrinsics.checkNotNullParameter(metaDataType, "metaDataType");
                this.topic = topic;
                this.metadata = metadata;
                this.metaDataType = metaDataType;
            }

            public static /* synthetic */ UpdateMetadata copy$default(UpdateMetadata updateMetadata, String str, Model.AppMetaData appMetaData, AppMetaDataType appMetaDataType, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = updateMetadata.topic;
                }
                if ((i10 & 2) != 0) {
                    appMetaData = updateMetadata.metadata;
                }
                if ((i10 & 4) != 0) {
                    appMetaDataType = updateMetadata.metaDataType;
                }
                return updateMetadata.copy(str, appMetaData, appMetaDataType);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTopic() {
                return this.topic;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Model.AppMetaData getMetadata() {
                return this.metadata;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final AppMetaDataType getMetaDataType() {
                return this.metaDataType;
            }

            @NotNull
            public final UpdateMetadata copy(@NotNull String topic, @NotNull Model.AppMetaData metadata, @NotNull AppMetaDataType metaDataType) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(metadata, "metadata");
                Intrinsics.checkNotNullParameter(metaDataType, "metaDataType");
                return new UpdateMetadata(topic, metadata, metaDataType);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UpdateMetadata)) {
                    return false;
                }
                UpdateMetadata updateMetadata = (UpdateMetadata) other;
                return Intrinsics.areEqual(this.topic, updateMetadata.topic) && Intrinsics.areEqual(this.metadata, updateMetadata.metadata) && this.metaDataType == updateMetadata.metaDataType;
            }

            @NotNull
            public final AppMetaDataType getMetaDataType() {
                return this.metaDataType;
            }

            @NotNull
            public final Model.AppMetaData getMetadata() {
                return this.metadata;
            }

            @NotNull
            public final String getTopic() {
                return this.topic;
            }

            public int hashCode() {
                return (((this.topic.hashCode() * 31) + this.metadata.hashCode()) * 31) + this.metaDataType.hashCode();
            }

            @NotNull
            public String toString() {
                return "UpdateMetadata(topic=" + this.topic + ", metadata=" + this.metadata + ", metaDataType=" + this.metaDataType + ")";
            }
        }

        public /* synthetic */ Params(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Params() {
        }
    }

    private Core() {
    }
}
