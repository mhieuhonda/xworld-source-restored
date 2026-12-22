package com.vk.silentauth;

import a2.k;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.bolts.AppLinks;
import com.reown.android.push.notifications.PushMessagingService;
import com.vk.dto.common.id.UserId;
import com.vk.dto.common.id.UserIdKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0080\b\u0018\u0000 d2\u00020\u0001:\u0001eB½\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001bBË\u0001\b\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u0012\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001dB\u0011\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001a\u0010 J\u001f\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0012H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0012H\u0016¢\u0006\u0004\b&\u0010'J\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0007¢\u0006\u0004\b+\u0010,J\u0010\u0010/\u001a\u00020\u0002HÀ\u0003¢\u0006\u0004\b-\u0010.J\u0010\u00100\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b2\u00101J\u0010\u00103\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b3\u0010,J\u0010\u00104\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b4\u00101J\u0012\u00105\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b5\u00101J\u0012\u00106\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b6\u00101J\u0012\u00107\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b7\u00101J\u0010\u00108\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b8\u00101J\u0012\u00109\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b9\u00101J\u0012\u0010:\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b:\u00101J\u0012\u0010;\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b=\u0010'J\u0010\u0010>\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b>\u00101J\u0012\u0010?\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b?\u00101J\u0016\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016HÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\bB\u0010'JÎ\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0012HÆ\u0001¢\u0006\u0004\bC\u0010DJ\u0010\u0010E\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bE\u00101J\u0010\u0010F\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\bF\u0010'J\u001a\u0010I\u001a\u00020(2\b\u0010H\u001a\u0004\u0018\u00010GHÖ\u0003¢\u0006\u0004\bI\u0010JR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010K\u001a\u0004\bL\u0010.R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010M\u001a\u0004\bN\u00101R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010M\u001a\u0004\bO\u00101R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010P\u001a\u0004\bQ\u0010,R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010M\u001a\u0004\bR\u00101R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010M\u001a\u0004\bS\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010M\u001a\u0004\bT\u00101R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010M\u001a\u0004\bU\u00101R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010M\u001a\u0004\bV\u00101R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010M\u001a\u0004\bW\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010M\u001a\u0004\bX\u00101R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010Y\u001a\u0004\bZ\u0010<R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010[\u001a\u0004\b\\\u0010'R\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010M\u001a\u0004\b]\u00101R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010M\u001a\u0004\b^\u00101R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010_\u001a\u0004\b`\u0010AR\u0017\u0010\u0019\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0019\u0010[\u001a\u0004\ba\u0010'R\u0013\u0010c\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\bb\u00101¨\u0006f"}, d2 = {"Lcom/vk/silentauth/SilentAuthInfo;", "Landroid/os/Parcelable;", "Lcom/vk/dto/common/id/UserId;", "userId", "", SilentAuthInfo.KEY_UUID, SilentAuthInfo.KEY_TOKEN, "", "expireTime", "firstName", "photo50", "photo100", "photo200", "lastName", "phone", "serviceInfo", "Landroid/os/Bundle;", AppLinks.KEY_NAME_EXTRAS, "", "weight", "userHash", "applicationProviderPackage", "", "Lcom/vk/silentauth/SilentTokenProviderInfo;", "providerInfoItems", "providerAppId", "<init>", "(Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;I)V", "userIdOld", "(ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/vk/dto/common/id/UserId;I)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "dest", PushMessagingService.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", SilentAuthInfo.KEY_IS_EXCHANGE_USER, "()Z", "getDistinctId", "()J", "component1$vkid_release", "()Lcom/vk/dto/common/id/UserId;", "component1", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "()Landroid/os/Bundle;", "component13", "component14", "component15", "component16", "()Ljava/util/List;", "component17", "copy", "(Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;I)Lcom/vk/silentauth/SilentAuthInfo;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/vk/dto/common/id/UserId;", "getUserId$vkid_release", "Ljava/lang/String;", "getUuid", "getToken", "J", "getExpireTime", "getFirstName", "getPhoto50", "getPhoto100", "getPhoto200", "getLastName", "getPhone", "getServiceInfo", "Landroid/os/Bundle;", "getExtras", "I", "getWeight", "getUserHash", "getApplicationProviderPackage", "Ljava/util/List;", "getProviderInfoItems", "getProviderAppId", "getOauthServiceName", "oauthServiceName", "Companion", "b", "vkid_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SilentAuthInfo implements Parcelable {

    @NotNull
    public static final String EMPTY_USER_HASH = "";

    @NotNull
    public static final String KEY_AVATAR = "avatar";

    @NotNull
    public static final String KEY_FIRST_NAME = "first_name";

    @NotNull
    public static final String KEY_ID = "id";

    @NotNull
    private static final String KEY_IS_EXCHANGE_USER = "isExchangeUser";

    @NotNull
    public static final String KEY_LAST_NAME = "last_name";

    @NotNull
    public static final String KEY_PHONE = "phone";

    @NotNull
    public static final String KEY_SERVICE = "key_service";

    @NotNull
    public static final String KEY_SERVICE_NAME = "key_service_name";

    @NotNull
    public static final String KEY_TOKEN = "token";

    @NotNull
    public static final String KEY_TTL = "ttl";

    @NotNull
    public static final String KEY_USER = "user";

    @NotNull
    public static final String KEY_UUID = "uuid";
    private final String applicationProviderPackage;
    private final long expireTime;
    private final Bundle extras;

    @NotNull
    private final String firstName;

    @NotNull
    private final String lastName;
    private final String phone;
    private final String photo100;
    private final String photo200;
    private final String photo50;
    private final int providerAppId;

    @NotNull
    private final List<SilentTokenProviderInfo> providerInfoItems;
    private final String serviceInfo;

    @NotNull
    private final String token;

    @NotNull
    private final String userHash;

    @NotNull
    private final UserId userId;

    @NotNull
    private final String uuid;
    private final int weight;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<SilentAuthInfo> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public SilentAuthInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SilentAuthInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public SilentAuthInfo[] newArray(int i10) {
            return new SilentAuthInfo[i10];
        }
    }

    /* JADX INFO: renamed from: com.vk.silentauth.SilentAuthInfo$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SilentAuthInfo createForExchangeUser(@NotNull UserId userId, @NotNull String exchangeToken, @NotNull String name, String str) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            Intrinsics.checkNotNullParameter(exchangeToken, "exchangeToken");
            Intrinsics.checkNotNullParameter(name, "name");
            Bundle bundle = new Bundle(1);
            bundle.putBoolean(SilentAuthInfo.KEY_IS_EXCHANGE_USER, true);
            Unit unit = Unit.INSTANCE;
            return new SilentAuthInfo(userId, "", exchangeToken, 0L, name, str, str, str, null, null, null, bundle, 0, null, null, null, 0, 128768, null);
        }

        @NotNull
        public final SilentAuthInfo createFromJSON(@NotNull JSONObject json) throws JSONException {
            Intrinsics.checkNotNullParameter(json, "json");
            JSONObject jSONObject = json.getJSONObject(SilentAuthInfo.KEY_USER);
            String strOptString = jSONObject.optString(SilentAuthInfo.KEY_AVATAR);
            UserId userId = new UserId(jSONObject.getLong("id"));
            String string = json.getString(SilentAuthInfo.KEY_UUID);
            String string2 = json.getString(SilentAuthInfo.KEY_TOKEN);
            long jOptLong = json.optLong(SilentAuthInfo.KEY_TTL);
            String strOptString2 = jSONObject.optString("phone");
            String strOptString3 = jSONObject.optString(SilentAuthInfo.KEY_FIRST_NAME);
            String strOptString4 = jSONObject.optString(SilentAuthInfo.KEY_LAST_NAME);
            Intrinsics.checkNotNull(string);
            Intrinsics.checkNotNull(string2);
            Intrinsics.checkNotNull(strOptString3);
            Intrinsics.checkNotNull(strOptString4);
            return new SilentAuthInfo(userId, string, string2, jOptLong, strOptString3, strOptString, strOptString, strOptString, strOptString4, strOptString2, null, null, 0, null, null, null, 0, 130048, null);
        }

        public Companion() {
        }
    }

    public SilentAuthInfo(@NotNull UserId userId, @NotNull String uuid, @NotNull String token, long j10, @NotNull String firstName, String str, String str2, String str3, @NotNull String lastName, String str4, String str5, Bundle bundle, int i10, @NotNull String userHash, String str6, @NotNull List<SilentTokenProviderInfo> providerInfoItems, int i11) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(userHash, "userHash");
        Intrinsics.checkNotNullParameter(providerInfoItems, "providerInfoItems");
        this.userId = userId;
        this.uuid = uuid;
        this.token = token;
        this.expireTime = j10;
        this.firstName = firstName;
        this.photo50 = str;
        this.photo100 = str2;
        this.photo200 = str3;
        this.lastName = lastName;
        this.phone = str4;
        this.serviceInfo = str5;
        this.extras = bundle;
        this.weight = i10;
        this.userHash = userHash;
        this.applicationProviderPackage = str6;
        this.providerInfoItems = providerInfoItems;
        this.providerAppId = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SilentAuthInfo copy$default(SilentAuthInfo silentAuthInfo, UserId userId, String str, String str2, long j10, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Bundle bundle, int i10, String str10, String str11, List list, int i11, int i12, Object obj) {
        int i13;
        List list2;
        UserId userId2 = (i12 & 1) != 0 ? silentAuthInfo.userId : userId;
        String str12 = (i12 & 2) != 0 ? silentAuthInfo.uuid : str;
        String str13 = (i12 & 4) != 0 ? silentAuthInfo.token : str2;
        long j11 = (i12 & 8) != 0 ? silentAuthInfo.expireTime : j10;
        String str14 = (i12 & 16) != 0 ? silentAuthInfo.firstName : str3;
        String str15 = (i12 & 32) != 0 ? silentAuthInfo.photo50 : str4;
        String str16 = (i12 & 64) != 0 ? silentAuthInfo.photo100 : str5;
        String str17 = (i12 & 128) != 0 ? silentAuthInfo.photo200 : str6;
        String str18 = (i12 & 256) != 0 ? silentAuthInfo.lastName : str7;
        String str19 = (i12 & 512) != 0 ? silentAuthInfo.phone : str8;
        String str20 = (i12 & 1024) != 0 ? silentAuthInfo.serviceInfo : str9;
        Bundle bundle2 = (i12 & 2048) != 0 ? silentAuthInfo.extras : bundle;
        int i14 = (i12 & 4096) != 0 ? silentAuthInfo.weight : i10;
        UserId userId3 = userId2;
        String str21 = (i12 & 8192) != 0 ? silentAuthInfo.userHash : str10;
        String str22 = (i12 & 16384) != 0 ? silentAuthInfo.applicationProviderPackage : str11;
        List list3 = (i12 & 32768) != 0 ? silentAuthInfo.providerInfoItems : list;
        if ((i12 & 65536) != 0) {
            list2 = list3;
            i13 = silentAuthInfo.providerAppId;
        } else {
            i13 = i11;
            list2 = list3;
        }
        return silentAuthInfo.copy(userId3, str12, str13, j11, str14, str15, str16, str17, str18, str19, str20, bundle2, i14, str21, str22, list2, i13);
    }

    @NotNull
    /* JADX INFO: renamed from: component1$vkid_release, reason: from getter */
    public final UserId getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getServiceInfo() {
        return this.serviceInfo;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Bundle getExtras() {
        return this.extras;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getWeight() {
        return this.weight;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getUserHash() {
        return this.userHash;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getApplicationProviderPackage() {
        return this.applicationProviderPackage;
    }

    @NotNull
    public final List<SilentTokenProviderInfo> component16() {
        return this.providerInfoItems;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getProviderAppId() {
        return this.providerAppId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getExpireTime() {
        return this.expireTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPhoto50() {
        return this.photo50;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPhoto100() {
        return this.photo100;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPhoto200() {
        return this.photo200;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @NotNull
    public final SilentAuthInfo copy(@NotNull UserId userId, @NotNull String uuid, @NotNull String token, long expireTime, @NotNull String firstName, String photo50, String photo100, String photo200, @NotNull String lastName, String phone, String serviceInfo, Bundle extras, int weight, @NotNull String userHash, String applicationProviderPackage, @NotNull List<SilentTokenProviderInfo> providerInfoItems, int providerAppId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(userHash, "userHash");
        Intrinsics.checkNotNullParameter(providerInfoItems, "providerInfoItems");
        return new SilentAuthInfo(userId, uuid, token, expireTime, firstName, photo50, photo100, photo200, lastName, phone, serviceInfo, extras, weight, userHash, applicationProviderPackage, providerInfoItems, providerAppId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SilentAuthInfo)) {
            return false;
        }
        SilentAuthInfo silentAuthInfo = (SilentAuthInfo) other;
        return Intrinsics.areEqual(this.userId, silentAuthInfo.userId) && Intrinsics.areEqual(this.uuid, silentAuthInfo.uuid) && Intrinsics.areEqual(this.token, silentAuthInfo.token) && this.expireTime == silentAuthInfo.expireTime && Intrinsics.areEqual(this.firstName, silentAuthInfo.firstName) && Intrinsics.areEqual(this.photo50, silentAuthInfo.photo50) && Intrinsics.areEqual(this.photo100, silentAuthInfo.photo100) && Intrinsics.areEqual(this.photo200, silentAuthInfo.photo200) && Intrinsics.areEqual(this.lastName, silentAuthInfo.lastName) && Intrinsics.areEqual(this.phone, silentAuthInfo.phone) && Intrinsics.areEqual(this.serviceInfo, silentAuthInfo.serviceInfo) && Intrinsics.areEqual(this.extras, silentAuthInfo.extras) && this.weight == silentAuthInfo.weight && Intrinsics.areEqual(this.userHash, silentAuthInfo.userHash) && Intrinsics.areEqual(this.applicationProviderPackage, silentAuthInfo.applicationProviderPackage) && Intrinsics.areEqual(this.providerInfoItems, silentAuthInfo.providerInfoItems) && this.providerAppId == silentAuthInfo.providerAppId;
    }

    public final String getApplicationProviderPackage() {
        return this.applicationProviderPackage;
    }

    public final long getDistinctId() {
        if (UserIdKt.isReal(this.userId)) {
            return this.userId.getValue();
        }
        String str = this.firstName;
        String str2 = this.lastName;
        String str3 = this.photo200;
        String str4 = this.phone;
        return -Math.abs((str + str2 + str3 + str4).hashCode());
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final Bundle getExtras() {
        return this.extras;
    }

    @NotNull
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final String getLastName() {
        return this.lastName;
    }

    public final String getOauthServiceName() {
        Bundle bundle = this.extras;
        if (bundle != null) {
            return bundle.getString(KEY_SERVICE_NAME);
        }
        return null;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getPhoto100() {
        return this.photo100;
    }

    public final String getPhoto200() {
        return this.photo200;
    }

    public final String getPhoto50() {
        return this.photo50;
    }

    public final int getProviderAppId() {
        return this.providerAppId;
    }

    @NotNull
    public final List<SilentTokenProviderInfo> getProviderInfoItems() {
        return this.providerInfoItems;
    }

    public final String getServiceInfo() {
        return this.serviceInfo;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final String getUserHash() {
        return this.userHash;
    }

    @NotNull
    public final UserId getUserId$vkid_release() {
        return this.userId;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    public final int getWeight() {
        return this.weight;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.userId.hashCode() * 31) + this.uuid.hashCode()) * 31) + this.token.hashCode()) * 31) + k.a(this.expireTime)) * 31) + this.firstName.hashCode()) * 31;
        String str = this.photo50;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.photo100;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.photo200;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.lastName.hashCode()) * 31;
        String str4 = this.phone;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.serviceInfo;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Bundle bundle = this.extras;
        int iHashCode7 = (((((iHashCode6 + (bundle == null ? 0 : bundle.hashCode())) * 31) + this.weight) * 31) + this.userHash.hashCode()) * 31;
        String str6 = this.applicationProviderPackage;
        return ((((iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.providerInfoItems.hashCode()) * 31) + this.providerAppId;
    }

    public final boolean isExchangeUser() {
        Bundle bundle = this.extras;
        if (bundle != null) {
            return bundle.getBoolean(KEY_IS_EXCHANGE_USER);
        }
        return false;
    }

    @NotNull
    public String toString() {
        return "SilentAuthInfo(userId=" + this.userId + ", uuid=" + this.uuid + ", token=" + this.token + ", expireTime=" + this.expireTime + ", firstName=" + this.firstName + ", photo50=" + this.photo50 + ", photo100=" + this.photo100 + ", photo200=" + this.photo200 + ", lastName=" + this.lastName + ", phone=" + this.phone + ", serviceInfo=" + this.serviceInfo + ", extras=" + this.extras + ", weight=" + this.weight + ", userHash=" + this.userHash + ", applicationProviderPackage=" + this.applicationProviderPackage + ", providerInfoItems=" + this.providerInfoItems + ", providerAppId=" + this.providerAppId + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt((int) this.userId.getValue());
        dest.writeString(this.uuid);
        dest.writeString(this.token);
        dest.writeLong(this.expireTime);
        dest.writeString(this.firstName);
        dest.writeString(this.photo50);
        dest.writeString(this.photo100);
        dest.writeString(this.photo200);
        dest.writeString(this.lastName);
        dest.writeString(this.phone);
        dest.writeString(this.serviceInfo);
        dest.writeParcelable(this.extras, 0);
        dest.writeInt(this.weight);
        dest.writeString(this.userHash);
        dest.writeString(this.applicationProviderPackage);
        dest.writeList(this.providerInfoItems);
        dest.writeParcelable(this.userId, 0);
        dest.writeInt(this.providerAppId);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ SilentAuthInfo(com.vk.dto.common.id.UserId r23, java.lang.String r24, java.lang.String r25, long r26, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, android.os.Bundle r35, int r36, java.lang.String r37, java.lang.String r38, java.util.List r39, int r40, int r41, kotlin.jvm.internal.DefaultConstructorMarker r42) {
        /*
            r22 = this;
            r0 = r41
            r1 = r0 & 16
            java.lang.String r2 = ""
            if (r1 == 0) goto La
            r9 = r2
            goto Lc
        La:
            r9 = r28
        Lc:
            r1 = r0 & 32
            r3 = 0
            if (r1 == 0) goto L13
            r10 = r3
            goto L15
        L13:
            r10 = r29
        L15:
            r1 = r0 & 64
            if (r1 == 0) goto L1b
            r11 = r3
            goto L1d
        L1b:
            r11 = r30
        L1d:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L23
            r12 = r3
            goto L25
        L23:
            r12 = r31
        L25:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L2b
            r13 = r2
            goto L2d
        L2b:
            r13 = r32
        L2d:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L33
            r14 = r3
            goto L35
        L33:
            r14 = r33
        L35:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L3b
            r15 = r3
            goto L3d
        L3b:
            r15 = r34
        L3d:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L44
            r16 = r3
            goto L46
        L44:
            r16 = r35
        L46:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            r4 = 0
            if (r1 == 0) goto L4e
            r17 = r4
            goto L50
        L4e:
            r17 = r36
        L50:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L57
            r18 = r2
            goto L59
        L57:
            r18 = r37
        L59:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L60
            r19 = r3
            goto L62
        L60:
            r19 = r38
        L62:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L6f
            java.util.List r1 = kotlin.collections.f0.emptyList()
            r20 = r1
            goto L71
        L6f:
            r20 = r39
        L71:
            r1 = 65536(0x10000, float:9.1835E-41)
            r0 = r0 & r1
            if (r0 == 0) goto L83
            r21 = r4
            r3 = r22
            r5 = r24
            r6 = r25
            r7 = r26
            r4 = r23
            goto L8f
        L83:
            r21 = r40
            r3 = r22
            r4 = r23
            r5 = r24
            r6 = r25
            r7 = r26
        L8f:
            r3.<init>(r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.silentauth.SilentAuthInfo.<init>(com.vk.dto.common.id.UserId, java.lang.String, java.lang.String, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, android.os.Bundle, int, java.lang.String, java.lang.String, java.util.List, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ SilentAuthInfo(int r24, java.lang.String r25, java.lang.String r26, long r27, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, android.os.Bundle r36, int r37, java.lang.String r38, java.lang.String r39, java.util.List r40, com.vk.dto.common.id.UserId r41, int r42, int r43, kotlin.jvm.internal.DefaultConstructorMarker r44) {
        /*
            r23 = this;
            r0 = r43
            r1 = r0 & 16
            java.lang.String r2 = ""
            if (r1 == 0) goto La
            r9 = r2
            goto Lc
        La:
            r9 = r29
        Lc:
            r1 = r0 & 32
            r3 = 0
            if (r1 == 0) goto L13
            r10 = r3
            goto L15
        L13:
            r10 = r30
        L15:
            r1 = r0 & 64
            if (r1 == 0) goto L1b
            r11 = r3
            goto L1d
        L1b:
            r11 = r31
        L1d:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L23
            r12 = r3
            goto L25
        L23:
            r12 = r32
        L25:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L2b
            r13 = r2
            goto L2d
        L2b:
            r13 = r33
        L2d:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L33
            r14 = r3
            goto L35
        L33:
            r14 = r34
        L35:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L3b
            r15 = r3
            goto L3d
        L3b:
            r15 = r35
        L3d:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L44
            r16 = r3
            goto L46
        L44:
            r16 = r36
        L46:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            r4 = 0
            if (r1 == 0) goto L4e
            r17 = r4
            goto L50
        L4e:
            r17 = r37
        L50:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L57
            r18 = r2
            goto L59
        L57:
            r18 = r38
        L59:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L60
            r19 = r3
            goto L62
        L60:
            r19 = r39
        L62:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L6f
            java.util.List r1 = kotlin.collections.f0.emptyList()
            r20 = r1
            goto L71
        L6f:
            r20 = r40
        L71:
            r1 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L79
            r21 = r3
            goto L7b
        L79:
            r21 = r41
        L7b:
            r1 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 & r1
            if (r0 == 0) goto L8d
            r22 = r4
            r3 = r23
            r5 = r25
            r6 = r26
            r7 = r27
            r4 = r24
            goto L99
        L8d:
            r22 = r42
            r3 = r23
            r4 = r24
            r5 = r25
            r6 = r26
            r7 = r27
        L99:
            r3.<init>(r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.silentauth.SilentAuthInfo.<init>(int, java.lang.String, java.lang.String, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, android.os.Bundle, int, java.lang.String, java.lang.String, java.util.List, com.vk.dto.common.id.UserId, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public SilentAuthInfo(int i10, @NotNull String uuid, @NotNull String token, long j10, @NotNull String firstName, String str, String str2, String str3, @NotNull String lastName, String str4, String str5, Bundle bundle, int i11, @NotNull String userHash, String str6, @NotNull List<SilentTokenProviderInfo> providerInfoItems, UserId userId, int i12) {
        List<SilentTokenProviderInfo> list;
        UserId userId2;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(userHash, "userHash");
        Intrinsics.checkNotNullParameter(providerInfoItems, "providerInfoItems");
        if (userId == null) {
            list = providerInfoItems;
            userId2 = new UserId(i10);
        } else {
            list = providerInfoItems;
            userId2 = userId;
        }
        this(userId2, uuid, token, j10, firstName, str, str2, str3, lastName, str4, str5, bundle, i11, userHash, str6, list, i12);
    }

    public SilentAuthInfo(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int i10 = parcel.readInt();
        String string = parcel.readString();
        Intrinsics.checkNotNull(string);
        String string2 = parcel.readString();
        Intrinsics.checkNotNull(string2);
        long j10 = parcel.readLong();
        String string3 = parcel.readString();
        Intrinsics.checkNotNull(string3);
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        Intrinsics.checkNotNull(string7);
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        Bundle bundle = (Bundle) parcel.readParcelable(Bundle.class.getClassLoader());
        int i11 = parcel.readInt();
        String string10 = parcel.readString();
        String str = string10 == null ? "" : string10;
        String string11 = parcel.readString();
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, SilentTokenProviderInfo.class.getClassLoader());
        Unit unit = Unit.INSTANCE;
        this(i10, string, string2, j10, string3, string4, string5, string6, string7, string8, string9, bundle, i11, str, string11, arrayList, (UserId) parcel.readParcelable(UserId.class.getClassLoader()), parcel.readInt());
    }
}
