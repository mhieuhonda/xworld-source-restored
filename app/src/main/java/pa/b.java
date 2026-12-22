package pa;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.tapjoy.TapjoyConstants;
import com.vk.id.internal.log.d;
import com.vk.id.internal.util.MD5;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0524b f37494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ta.a f37495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f37496c;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(Context context) {
            return Settings.Secure.getString(context.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID);
        }

        @NotNull
        public final String getDeviceId() {
            StringBuilder sb2 = new StringBuilder();
            String str = Build.PRODUCT;
            sb2.append(str);
            sb2.append(Build.BOARD);
            sb2.append(Build.BOOTLOADER);
            sb2.append(Build.BRAND);
            sb2.append(Build.DEVICE);
            sb2.append(Build.DISPLAY);
            sb2.append(Build.FINGERPRINT);
            sb2.append(Build.HARDWARE);
            sb2.append(Build.HOST);
            sb2.append(Build.ID);
            sb2.append(Build.MANUFACTURER);
            sb2.append(Build.MODEL);
            sb2.append(str);
            sb2.append(Build.TAGS);
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return MD5.convert(string);
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: pa.b$b, reason: collision with other inner class name */
    public interface InterfaceC0524b {
        void clearDeviceToken(long j10);

        @NotNull
        String getDeviceId();

        @NotNull
        String getDeviceToken(long j10);

        @NotNull
        String getSystemDeviceId();

        void setDeviceId(@NotNull String str);

        void setDeviceToken(long j10, @NotNull String str);

        void setSystemDeviceId(@NotNull String str);
    }

    public b(@NotNull InterfaceC0524b deviceIdStorage) {
        Intrinsics.checkNotNullParameter(deviceIdStorage, "deviceIdStorage");
        this.f37494a = deviceIdStorage;
        d dVar = d.INSTANCE;
        String simpleName = b.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.f37495b = dVar.createLoggerForTag$vkid_release(simpleName);
        this.f37496c = new String();
    }

    @NotNull
    public final String getDeviceId(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.f37496c.length() > 0) {
            return this.f37496c;
        }
        this.f37495b.debug("nextDeviceId is null or empty: " + this.f37496c);
        String deviceId = this.f37494a.getDeviceId();
        this.f37496c = deviceId;
        if (TextUtils.isEmpty(deviceId)) {
            a aVar = Companion;
            String strA = aVar.a(context);
            String deviceId2 = aVar.getDeviceId();
            ArrayList arrayList = new ArrayList();
            if (TextUtils.isEmpty(strA)) {
                strA = "default";
            }
            arrayList.add(strA);
            if (TextUtils.isEmpty(deviceId2)) {
                deviceId2 = "default";
            }
            arrayList.add(deviceId2);
            StringBuilder sb2 = new StringBuilder();
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append((String) arrayList.get(i10));
                if (i10 < arrayList.size() - 1) {
                    sb2.append(":");
                }
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.f37496c = string;
            this.f37494a.setDeviceId(string);
        }
        this.f37495b.debug("new nextDeviceId: " + this.f37496c);
        return this.f37496c;
    }
}
