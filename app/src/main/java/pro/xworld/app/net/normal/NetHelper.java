package pro.xworld.app.net.normal;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.tapjoy.TJAdUnitConstants;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.normal.utils.AesUtil;
import pro.xworld.app.net.normal.utils.SpUtil;
import pro.xworld.app.net.report.helper.BatteryBroadcastReceiver;
import pro.xworld.app.net.report.helper.BatteryData;
import pro.xworld.app.net.report.helper.WifiBroadcastReceiver;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 <2\u00020\u0001:\u0001<B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00100\u001a\u0002012\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u00102\u001a\u000201J\u0006\u00103\u001a\u000201J\u0006\u00104\u001a\u00020%J\b\u00105\u001a\u000201H\u0002J\b\u00106\u001a\u000201H\u0002J\u0006\u00107\u001a\u00020%J\b\u00108\u001a\u000201H\u0002J\b\u00109\u001a\u000201H\u0002J\b\u0010:\u001a\u000201H\u0002J\b\u0010;\u001a\u000201H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR+\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u000fR\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\r\"\u0004\b,\u0010\u000fR\u001a\u0010-\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\r\"\u0004\b/\u0010\u000f¨\u0006="}, d2 = {"Lpro/xworld/app/net/normal/NetHelper;", "", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "gaid", "", "getGaid", "()Ljava/lang/String;", "setGaid", "(Ljava/lang/String;)V", "batteryData", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lpro/xworld/app/net/report/helper/BatteryData;", "getBatteryData", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "setBatteryData", "(Ljava/util/concurrent/CopyOnWriteArrayList;)V", TJAdUnitConstants.String.USER_AGENT, "getUserAgent", "setUserAgent", "<set-?>", "deviceToken", "getDeviceToken", "setDeviceToken", "deviceToken$delegate", "Lpro/xworld/app/net/normal/utils/SpUtil;", "checkBatteryTime", "", "batteryBroadcastReceiver", "Lpro/xworld/app/net/report/helper/BatteryBroadcastReceiver;", "batteryTag", "", "checkWifiTime", "wifiBroadcastReceiver", "Lpro/xworld/app/net/report/helper/WifiBroadcastReceiver;", "wifiTag", IjkMediaMeta.IJKM_KEY_LANGUAGE, "getLanguage", "setLanguage", "countryCode", "getCountryCode", "setCountryCode", "init", "", "initBroadcast", "removeBroadcast", "checkBattery", "initBatteryBroadcast", "removeBatteryBroadcast", "checkWifi", "initWifiBroadcast", "removeWifiBroadcast", "initNetEasy", "scanWifi", "Companion", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NetHelper {
    public static final int INTERVAL_VALUE_BATTERY = 300000;
    public static final long INTERVAL_VALUE_WIFI = 120000;

    @NotNull
    public static final String IV_3 = "UT6joMxQ";

    @NotNull
    public static final String KEY_3 = "UT6joMxQ";
    private BatteryBroadcastReceiver batteryBroadcastReceiver;
    private boolean batteryTag;
    private long checkBatteryTime;
    private long checkWifiTime;
    public Context context;
    private String gaid;
    private String userAgent;
    private WifiBroadcastReceiver wifiBroadcastReceiver;
    private boolean wifiTag;
    static final /* synthetic */ m[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(NetHelper.class, "deviceToken", "getDeviceToken()Ljava/lang/String;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final i instance$delegate = j.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0() { // from class: pro.xworld.app.net.normal.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NetHelper.instance_delegate$lambda$0();
        }
    });

    @NotNull
    private CopyOnWriteArrayList<BatteryData> batteryData = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: deviceToken$delegate, reason: from kotlin metadata */
    @NotNull
    private final SpUtil deviceToken = new SpUtil("deviceToken", "", "xb_report", false, 8, null);

    @NotNull
    private String language = "";

    @NotNull
    private String countryCode = "";

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lpro/xworld/app/net/normal/NetHelper$Companion;", "", "<init>", "()V", "Lpro/xworld/app/net/normal/NetHelper;", "instance$delegate", "Lkotlin/i;", "getInstance", "()Lpro/xworld/app/net/normal/NetHelper;", "instance", "", "IV_3", "Ljava/lang/String;", "KEY_3", "", "INTERVAL_VALUE_BATTERY", "I", "", "INTERVAL_VALUE_WIFI", "J", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final NetHelper getInstance() {
            return (NetHelper) NetHelper.instance$delegate.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: pro.xworld.app.net.normal.NetHelper$scanWifi$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @pb.d(c = "pro.xworld.app.net.normal.NetHelper$scanWifi$1", f = "NetHelper.kt", i = {0, 0}, l = {146}, m = "invokeSuspend", n = {"it", "$i$a$-repeat-NetHelper$scanWifi$1$1"}, s = {"I$2", "I$3"}, v = 1)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        int label;

        public AnonymousClass1(kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
            return NetHelper.this.new AnonymousClass1(eVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x002f A[Catch: Exception -> 0x0018, TryCatch #0 {Exception -> 0x0018, blocks: (B:6:0x0014, B:18:0x0045, B:15:0x002f, B:13:0x0025), top: B:23:0x0008 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 != r3) goto L1a
                int r1 = r8.I$1
                int r4 = r8.I$0
                java.lang.Object r5 = r8.L$0
                pro.xworld.app.net.normal.NetHelper r5 = (pro.xworld.app.net.normal.NetHelper) r5
                kotlin.l.throwOnFailure(r9)     // Catch: java.lang.Exception -> L18
                goto L45
            L18:
                r9 = move-exception
                goto L5f
            L1a:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L22:
                kotlin.l.throwOnFailure(r9)
                pro.xworld.app.net.normal.NetHelper r9 = pro.xworld.app.net.normal.NetHelper.this     // Catch: java.lang.Exception -> L18
                r1 = 2147483647(0x7fffffff, float:NaN)
                r5 = r9
                r4 = r1
                r1 = r2
            L2d:
                if (r1 >= r4) goto L62
                r8.L$0 = r5     // Catch: java.lang.Exception -> L18
                r8.I$0 = r4     // Catch: java.lang.Exception -> L18
                r8.I$1 = r1     // Catch: java.lang.Exception -> L18
                r8.I$2 = r1     // Catch: java.lang.Exception -> L18
                r8.I$3 = r2     // Catch: java.lang.Exception -> L18
                r8.label = r3     // Catch: java.lang.Exception -> L18
                r6 = 120000(0x1d4c0, double:5.9288E-319)
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r6, r8)     // Catch: java.lang.Exception -> L18
                if (r9 != r0) goto L45
                return r0
            L45:
                android.content.Context r9 = r5.getContext()     // Catch: java.lang.Exception -> L18
                android.content.Context r9 = r9.getApplicationContext()     // Catch: java.lang.Exception -> L18
                java.lang.String r6 = "wifi"
                java.lang.Object r9 = r9.getSystemService(r6)     // Catch: java.lang.Exception -> L18
                java.lang.String r6 = "null cannot be cast to non-null type android.net.wifi.WifiManager"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r9, r6)     // Catch: java.lang.Exception -> L18
                android.net.wifi.WifiManager r9 = (android.net.wifi.WifiManager) r9     // Catch: java.lang.Exception -> L18
                r9.startScan()     // Catch: java.lang.Exception -> L18
                int r1 = r1 + r3
                goto L2d
            L5f:
                r9.printStackTrace()
            L62:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.net.normal.NetHelper.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((AnonymousClass1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private NetHelper() {
    }

    private final void initBatteryBroadcast() {
        try {
            if (this.batteryTag) {
                return;
            }
            this.batteryBroadcastReceiver = new BatteryBroadcastReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            if (Build.VERSION.SDK_INT >= 33) {
                getContext().registerReceiver(this.batteryBroadcastReceiver, intentFilter, 2);
            } else {
                getContext().registerReceiver(this.batteryBroadcastReceiver, intentFilter);
            }
            this.batteryTag = true;
        } catch (Exception unused) {
        }
    }

    private final void initNetEasy() {
    }

    private final void initWifiBroadcast() {
        try {
            if (this.wifiTag) {
                return;
            }
            this.wifiBroadcastReceiver = new WifiBroadcastReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
            intentFilter.addAction("android.net.wifi.CONFIGURED_NETWORKS_CHANGE");
            intentFilter.addAction("android.net.wifi.LINK_CONFIGURATION_CHANGED");
            intentFilter.addAction("android.net.wifi.STATE_CHANGE");
            if (Build.VERSION.SDK_INT >= 33) {
                getContext().registerReceiver(this.wifiBroadcastReceiver, intentFilter, 2);
            } else {
                getContext().registerReceiver(this.wifiBroadcastReceiver, intentFilter);
            }
            this.wifiTag = true;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetHelper instance_delegate$lambda$0() {
        return new NetHelper();
    }

    private final void removeBatteryBroadcast() {
        try {
            if (this.batteryTag) {
                getContext().unregisterReceiver(this.batteryBroadcastReceiver);
                this.batteryTag = false;
            }
        } catch (Exception unused) {
        }
    }

    private final void removeWifiBroadcast() {
        try {
            if (this.wifiTag) {
                getContext().unregisterReceiver(this.wifiBroadcastReceiver);
                this.wifiTag = false;
            }
        } catch (Exception unused) {
        }
    }

    private final void scanWifi() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new AnonymousClass1(null), 3, null);
    }

    public final boolean checkBattery() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis <= this.checkBatteryTime + ((long) INTERVAL_VALUE_BATTERY)) {
            return false;
        }
        this.checkBatteryTime = jCurrentTimeMillis;
        return true;
    }

    public final boolean checkWifi() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis <= this.checkWifiTime + INTERVAL_VALUE_WIFI) {
            return false;
        }
        this.checkWifiTime = jCurrentTimeMillis;
        return true;
    }

    @NotNull
    public final CopyOnWriteArrayList<BatteryData> getBatteryData() {
        return this.batteryData;
    }

    @NotNull
    public final Context getContext() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final String getDeviceToken() {
        return (String) this.deviceToken.getValue(this, $$delegatedProperties[0]);
    }

    public final String getGaid() {
        return this.gaid;
    }

    @NotNull
    public final String getLanguage() {
        return this.language;
    }

    public final String getUserAgent() {
        return this.userAgent;
    }

    public final void init(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        setContext(context);
        AesUtil.INSTANCE.getInstance().initSecretKey();
        initBroadcast();
        initNetEasy();
    }

    public final void initBroadcast() {
        initBatteryBroadcast();
    }

    public final void removeBroadcast() {
        removeBatteryBroadcast();
    }

    public final void setBatteryData(@NotNull CopyOnWriteArrayList<BatteryData> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<set-?>");
        this.batteryData = copyOnWriteArrayList;
    }

    public final void setContext(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final void setCountryCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.countryCode = str;
    }

    public final void setDeviceToken(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceToken.setValue(this, $$delegatedProperties[0], str);
    }

    public final void setGaid(String str) {
        this.gaid = str;
    }

    public final void setLanguage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.language = str;
    }

    public final void setUserAgent(String str) {
        this.userAgent = str;
    }
}
