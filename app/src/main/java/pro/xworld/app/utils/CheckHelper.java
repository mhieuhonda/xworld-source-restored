package pro.xworld.app.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Debug;
import com.facebook.appevents.AppEventsConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.utils.m0;

/* JADX INFO: loaded from: classes8.dex */
public final class CheckHelper {

    @NotNull
    public static final CheckHelper INSTANCE = new CheckHelper();

    /* JADX INFO: renamed from: pro.xworld.app.utils.CheckHelper$checkDebug$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @pb.d(c = "pro.xworld.app.utils.CheckHelper", f = "CheckHelper.kt", i = {0, 0, 0, 0, 0}, l = {98}, m = "checkDebug", n = {"debugger", "waiting", "tracer", "stat", "wchan"}, s = {"Z$0", "Z$1", "I$0", "Z$2", "Z$3"}, v = 1)
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        boolean Z$0;
        boolean Z$1;
        boolean Z$2;
        boolean Z$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CheckHelper.this.checkDebug(this);
        }
    }

    public final String a(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 != 9) {
                String hexString = Integer.toHexString(bArr[i10] & 255);
                Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String upperCase = hexString.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (upperCase.length() == 1) {
                    sb2.append(AppEventsConstants.EVENT_PARAM_VALUE_NO);
                }
                sb2.append(upperCase);
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean b(Context context) {
        try {
            Field declaredField = context.getPackageManager().getClass().getDeclaredField("mPM");
            declaredField.setAccessible(true);
            if (declaredField.get(context.getPackageManager()) != null) {
                return !Proxy.isProxyClass(r3.getClass());
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean c() {
        try {
            Socket socket = new Socket();
            try {
                socket.connect(new InetSocketAddress("127.0.0.1", 8700), 1000);
                Unit unit = Unit.INSTANCE;
                kotlin.io.b.closeFinally(socket, null);
                return true;
            } finally {
            }
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object checkDebug(@org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super java.lang.Boolean> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof pro.xworld.app.utils.CheckHelper.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r12
            pro.xworld.app.utils.CheckHelper$checkDebug$1 r0 = (pro.xworld.app.utils.CheckHelper.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            pro.xworld.app.utils.CheckHelper$checkDebug$1 r0 = new pro.xworld.app.utils.CheckHelper$checkDebug$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 != r4) goto L34
            boolean r1 = r0.Z$3
            boolean r2 = r0.Z$2
            int r5 = r0.I$0
            boolean r6 = r0.Z$1
            boolean r0 = r0.Z$0
            kotlin.l.throwOnFailure(r12)
            goto L86
        L34:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L3c:
            kotlin.l.throwOnFailure(r12)
            boolean r12 = r11.i()
            boolean r6 = r11.j()
            int r2 = r11.h()
            if (r2 == 0) goto L4f
            r5 = r4
            goto L50
        L4f:
            r5 = r3
        L50:
            java.lang.String r2 = r11.d()
            java.lang.String r7 = "bad"
            r8 = 2
            r9 = 0
            boolean r2 = kotlin.text.z.startsWith$default(r2, r7, r3, r8, r9)
            java.lang.String r7 = r11.g()
            java.lang.String r10 = "trace"
            boolean r7 = kotlin.text.e0.contains$default(r7, r10, r3, r8, r9)
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            pro.xworld.app.utils.CheckHelper$checkDebug$jdwp$1 r10 = new pro.xworld.app.utils.CheckHelper$checkDebug$jdwp$1
            r10.<init>(r9)
            r0.Z$0 = r12
            r0.Z$1 = r6
            r0.I$0 = r5
            r0.Z$2 = r2
            r0.Z$3 = r7
            r0.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r8, r10, r0)
            if (r0 != r1) goto L82
            return r1
        L82:
            r1 = r0
            r0 = r12
            r12 = r1
            r1 = r7
        L86:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r0 != 0) goto L98
            if (r6 != 0) goto L98
            if (r5 != 0) goto L98
            if (r2 != 0) goto L98
            if (r1 != 0) goto L98
            if (r12 == 0) goto L99
        L98:
            r3 = r4
        L99:
            java.lang.Boolean r12 = pb.a.boxBoolean(r3)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.utils.CheckHelper.checkDebug(kotlin.coroutines.e):java.lang.Object");
    }

    public final boolean checkSignature(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strF = f(context);
        if (strF.length() == 0) {
            return false;
        }
        Iterator<String> it = getSigns().iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(strF, it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String d() {
        try {
            List listSplit$default = kotlin.text.e0.split$default((CharSequence) kotlin.io.i.readText$default(new File("/proc/self/stat"), null, 1, null), new String[]{" "}, false, 0, 6, (Object) null);
            if (listSplit$default.size() <= 2) {
                return "unknown";
            }
            String str = (String) listSplit$default.get(2);
            int iHashCode = str.hashCode();
            if (iHashCode != 68) {
                if (iHashCode != 90) {
                    switch (iHashCode) {
                        case 82:
                            if (str.equals("R")) {
                                return "good: " + str;
                            }
                            break;
                        case 83:
                            if (str.equals(o5.a.LATITUDE_SOUTH)) {
                                return "good: " + str;
                            }
                            break;
                        case 84:
                            if (str.equals(o5.a.GPS_DIRECTION_TRUE)) {
                                return "bad";
                            }
                            break;
                    }
                } else if (str.equals("Z")) {
                    return "good: " + str;
                }
            } else if (str.equals("D")) {
                return "good: " + str;
            }
            return "unknown: " + str;
        } catch (Exception e10) {
            e10.printStackTrace();
            return "unknown";
        }
    }

    public final Signature e(Context context) {
        Signature[] signatureArr;
        try {
            String packageName = context.getPackageName();
            if (b(context) && (signatureArr = context.getPackageManager().getPackageInfo(packageName, 64).signatures) != null) {
                return signatureArr[0];
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    public final String f(Context context) {
        Signature signatureE = e(context);
        if (signatureE == null) {
            return "";
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA256").digest(signatureE.toByteArray());
            Intrinsics.checkNotNull(bArrDigest);
            return a(bArrDigest);
        } catch (Exception unused) {
            return "";
        }
    }

    public final String g() {
        try {
            File file = new File("/proc/self/wchan");
            return file.exists() ? kotlin.text.e0.trim(kotlin.io.i.readText$default(file, null, 1, null)).toString() : "unknown";
        } catch (Exception unused) {
            return "unknown";
        }
    }

    @NotNull
    public final String getSign() {
        return m0.Companion.getInstance().getQ() + e.getS();
    }

    @NotNull
    public final List<String> getSigns() {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        m0.a aVar = m0.Companion;
        sb2.append(aVar.getInstance().getQ());
        sb2.append(e.getS());
        arrayList.add(sb2.toString());
        arrayList.add(aVar.getInstance().getQ1() + e.getS1());
        arrayList.add(aVar.getInstance().getQ2() + e.getS2());
        return arrayList;
    }

    public final int h() {
        BufferedReader bufferedReader;
        String line;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/self/status"));
        } catch (Exception unused) {
        }
        do {
            try {
                line = bufferedReader.readLine();
                Intrinsics.checkNotNull(line);
                if (line == null) {
                    Unit unit = Unit.INSTANCE;
                    kotlin.io.b.closeFinally(bufferedReader, null);
                    return 0;
                }
            } finally {
            }
        } while (!kotlin.text.z.startsWith$default(line, "TracerPid:", false, 2, null));
        int i10 = Integer.parseInt(kotlin.text.e0.trim((String) kotlin.text.e0.split$default((CharSequence) line, new String[]{":"}, false, 0, 6, (Object) null).get(1)).toString());
        kotlin.io.b.closeFinally(bufferedReader, null);
        return i10;
    }

    public final boolean i() {
        return Debug.isDebuggerConnected();
    }

    public final boolean j() {
        return Debug.waitingForDebugger();
    }
}
