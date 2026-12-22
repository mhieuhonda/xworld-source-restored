package io.adjoe.core.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LogTag f26632a = f7.f26059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f26633b = new ConcurrentLinkedQueue();

    public static Unit a(Context context, String str) {
        g7 g7VarC = fe.f26095b.a(context).c(str);
        if (g7VarC == null || g7VarC.f26125e) {
            return null;
        }
        a(context);
        return null;
    }

    public static void b(Context context) {
        Collection collectionEmptyList;
        Map mapEmptyMap;
        h0 h0Var;
        HashMap map;
        Cursor cursorQuery;
        if (context == null) {
            a();
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        fe feVarA = fe.f26095b.a(context);
        try {
            Cursor cursorQuery2 = ((sd) feVarA.f26098a.getValue()).getReadableDatabase().query("PartnerApp", null, "click_uuid IS NOT NULL AND click_uuid != ?", new String[]{""}, null, null, null);
            try {
                collectionEmptyList = fe.c(cursorQuery2).values();
                kotlin.io.b.closeFinally(cursorQuery2, null);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } catch (Exception e10) {
            ((JoeLogger) e7.f26033a.getValue()).warn("Database operation failed").withTag(fe.f26096c).withError(e10).log();
            collectionEmptyList = kotlin.collections.f0.emptyList();
        }
        Collection<g7> collection = collectionEmptyList;
        try {
            SQLiteDatabase readableDatabase = ((sd) feVarA.f26098a.getValue()).getReadableDatabase();
            map = new HashMap();
            cursorQuery = readableDatabase.query("AppSignature", null, null, null, null, null, null);
        } catch (Exception e11) {
            ((JoeLogger) e7.f26033a.getValue()).warn("Database operation failed").withTag(fe.f26096c).withError(e11).log();
            mapEmptyMap = kotlin.collections.c1.emptyMap();
        }
        try {
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("package_name");
            int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("signature");
            while (cursorQuery.moveToNext()) {
                if (cursorQuery.getString(0) != null) {
                    String string = cursorQuery.getString(columnIndexOrThrow);
                    String string2 = cursorQuery.getString(columnIndexOrThrow2);
                    Intrinsics.checkNotNull(string);
                    Intrinsics.checkNotNull(string2);
                    map.put(string, string2);
                }
            }
            kotlin.io.b.closeFinally(cursorQuery, null);
            mapEmptyMap = map;
            if (collection.isEmpty()) {
                a();
                return;
            }
            new j6();
            HashMap mapA = j6.a(context);
            boolean z10 = false;
            for (g7 g7Var : collection) {
                if (Cif.c(g7Var.f26126f) && mapA.containsKey(g7Var.f26121a) && (h0Var = (h0) mapA.get(g7Var.f26121a)) != null) {
                    long j10 = g7Var.f26135o;
                    long j11 = h0Var.f26154b;
                    boolean z11 = j10 != j11;
                    if (!g7Var.f26125e || j11 != 0) {
                        if (z11) {
                            ((JoeLogger) e7.f26033a.getValue()).info("Reinstalled app").withData("packageName", g7Var.f26121a).withTag(f7.f26059a).log();
                            a(context, g7Var);
                        } else {
                            String strB = io.adjoe.sdk.internal.o.b(packageManager, g7Var.f26121a);
                            if (!strB.equals("error_reading")) {
                                String str = (String) mapEmptyMap.get(g7Var.f26121a);
                                if (str == null) {
                                    feVarA.a(g7Var.f26121a, strB);
                                } else if (!str.equals(strB)) {
                                    kotlin.i iVar = e7.f26033a;
                                    ((JoeLogger) iVar.getValue()).info("Installed app").withData("packageName", g7Var.f26121a).withTag(f7.f26059a).log();
                                    ((JoeLogger) iVar.getValue()).debug("Is partner app").withData("packageName", g7Var.f26121a).withTag(f26632a).log();
                                    a(context, g7Var);
                                }
                            }
                        }
                        z10 = true;
                    }
                }
            }
            if (!z10) {
                a();
                return;
            }
            try {
                z3.b().a(context, new u(), mapA.values());
            } catch (Exception unused) {
                a();
            }
        } finally {
        }
    }

    public static void c(Context context) {
        try {
            ConcurrentLinkedQueue concurrentLinkedQueue = f26633b;
            concurrentLinkedQueue.add(context);
            if (concurrentLinkedQueue.size() > 1) {
                return;
            }
            b(context);
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Exception while handling installed apps from Intent Receiver"), new LogTag[]{f26632a}, e10);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context context, Intent intent) {
        Uri data;
        PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
        try {
            String action = intent.getAction();
            if (action != null && action.equals("android.intent.action.PACKAGE_ADDED") && (data = intent.getData()) != null) {
                final String schemeSpecificPart = data.getSchemeSpecificPart();
                ((JoeLogger) e7.f26033a.getValue()).debug("Package installed. Checking if partner app...").withData("packageName", schemeSpecificPart).withTag(f26632a).log();
                g9.a(new Function0() { // from class: db.h0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return io.adjoe.core.net.v.a(context, schemeSpecificPart);
                    }
                });
            }
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Unexpected error"), new LogTag[]{f26632a}, e10);
        }
    }

    public static void a(final Context context) {
        g9.a().execute(new Runnable() { // from class: db.i0
            @Override // java.lang.Runnable
            public final void run() {
                io.adjoe.core.net.v.c(context);
            }
        });
    }

    public static void a() {
        ConcurrentLinkedQueue concurrentLinkedQueue = f26633b;
        concurrentLinkedQueue.remove();
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        b((Context) concurrentLinkedQueue.peek());
    }

    public static void a(Context context, g7 g7Var) {
        try {
            HashMap map = new HashMap();
            map.put("AppID", g7Var.f26121a);
            map.put("ClickUUID", g7Var.f26126f);
            map.put("ViewUUID", g7Var.f26127g);
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(g7Var.f26121a, 0);
                map.put("InstalledAt", io.adjoe.sdk.internal.o.a(packageInfo.firstInstallTime));
                map.put("AppUpdatedAt", io.adjoe.sdk.internal.o.a(packageInfo.lastUpdateTime));
            } catch (PackageManager.NameNotFoundException unused) {
                ((JoeLogger) e7.f26033a.getValue()).debug("Cannot get the first install and last update time of " + g7Var.f26121a + " because of Android 11 restrictions.").withTag(f26632a).log();
            }
            ((z4) z3.G.getValue()).a(context, new c9("app_installed", d9.f25992c, map, new HashMap(), null));
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Unexpected error"), new LogTag[]{f26632a}, e10);
        }
    }
}
