package io.adjoe.core.net;

import android.content.Context;
import android.database.Cursor;
import com.facebook.internal.NativeProtocol;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.reown.android.push.notifications.PushMessagingService;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class fe {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final td f26095b = new td();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LogTag f26096c = f7.f26062d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile fe f26097d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.i f26098a;

    public fe(Context context) {
        this.f26098a = kotlin.j.lazy(new ee(context));
        try {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler instanceof y) {
                return;
            }
            y yVar = new y(defaultUncaughtExceptionHandler);
            Thread.setDefaultUncaughtExceptionHandler(yVar);
            y.f26737b = yVar;
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Error in setupReporting"), new LogTag[]{f7.f26079u}, e10);
        }
    }

    public final void a(Set packageNames) {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        Collection<g7> collectionValues = d().values();
        ArrayList arrayList = new ArrayList();
        for (g7 g7Var : collectionValues) {
            if (packageNames.contains(g7Var.f26121a) && !g7Var.f26137q) {
                g7Var.f26137q = true;
                arrayList.add(g7Var);
            }
        }
        b(arrayList);
    }

    public final Map b() {
        try {
            Cursor cursorQuery = ((sd) this.f26098a.getValue()).getReadableDatabase().query("PartnerApp", null, "installed = 1 AND (campaign_type = 'advance' OR campaign_type = 'advance_plus')", null, null, null, null);
            try {
                Map mapC = c(cursorQuery);
                kotlin.io.b.closeFinally(cursorQuery, null);
                return mapC;
            } finally {
            }
        } catch (Exception e10) {
            ((JoeLogger) e7.f26033a.getValue()).warn("Database operation failed").withTag(f26096c).withError(e10).log();
            return kotlin.collections.c1.emptyMap();
        }
    }

    public final Map c() {
        try {
            Cursor cursorQuery = ((sd) this.f26098a.getValue()).getReadableDatabase().query("PartnerApp", null, "installed = 1", null, null, null, null);
            try {
                Map mapC = c(cursorQuery);
                kotlin.io.b.closeFinally(cursorQuery, null);
                return mapC;
            } finally {
            }
        } catch (Exception e10) {
            ((JoeLogger) e7.f26033a.getValue()).warn("Database operation failed").withTag(f26096c).withError(e10).log();
            return kotlin.collections.c1.emptyMap();
        }
    }

    public final Map d() {
        try {
            Cursor cursorQuery = ((sd) this.f26098a.getValue()).getReadableDatabase().query("PartnerApp", null, null, null, null, null, null);
            try {
                Map mapC = c(cursorQuery);
                kotlin.io.b.closeFinally(cursorQuery, null);
                return mapC;
            } finally {
            }
        } catch (Exception e10) {
            ((JoeLogger) e7.f26033a.getValue()).warn("Database operation failed").withTag(f26096c).withError(e10).log();
            return kotlin.collections.c1.emptyMap();
        }
    }

    public static List d(Cursor cursor) {
        if (cursor == null) {
            return kotlin.collections.f0.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow(FirebaseAnalytics.Param.LEVEL);
        int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("package_name");
        int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("seconds");
        int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("value");
        int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow(FirebaseAnalytics.Param.CURRENCY);
        while (cursor.moveToNext()) {
            gd gdVar = new gd();
            gdVar.f26142a = cursor.getInt(columnIndexOrThrow);
            gdVar.f26143b = cursor.getString(columnIndexOrThrow2);
            gdVar.f26144c = cursor.getLong(columnIndexOrThrow3);
            gdVar.f26145d = cursor.getLong(columnIndexOrThrow4);
            gdVar.f26146e = cursor.getString(columnIndexOrThrow5);
            arrayList.add(gdVar);
        }
        return arrayList;
    }

    public final TreeSet a(String str) {
        if (str == null) {
            return new TreeSet();
        }
        try {
            Cursor cursorQuery = ((sd) this.f26098a.getValue()).getReadableDatabase().query("AppActivityLog", null, "package_name = ? AND is_sending = 0", new String[]{str}, null, null, null);
            try {
                TreeSet treeSetA = a(cursorQuery);
                kotlin.io.b.closeFinally(cursorQuery, null);
                return treeSetA;
            } finally {
            }
        } catch (Exception e10) {
            ((JoeLogger) e7.f26033a.getValue()).warn("Database operation failed").withTag(f26096c).withError(e10).log();
            return new TreeSet();
        }
    }

    public final gd b(String str) {
        if (str == null) {
            return null;
        }
        try {
            Cursor cursorQuery = ((sd) this.f26098a.getValue()).getReadableDatabase().query("RewardLevel rlo", new String[]{"rlo.*"}, "rlo.package_name = ? AND rlo.level = (SELECT MAX(level) FROM RewardLevel WHERE package_name = ?)", new String[]{str, str}, null, null, "rlo.level DESC LIMIT 1");
            try {
                gd gdVar = (gd) kotlin.collections.p0.firstOrNull(d(cursorQuery));
                kotlin.io.b.closeFinally(cursorQuery, null);
                return gdVar;
            } finally {
            }
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Database operation failed"), new LogTag[]{f26096c}, e10);
            return null;
        }
    }

    public final g7 c(String str) {
        g7 g7Var;
        if (str == null) {
            return null;
        }
        try {
            Cursor cursorQuery = ((sd) this.f26098a.getValue()).getReadableDatabase().query("PartnerApp", null, "package_name = ?", new String[]{str}, null, null, null);
            try {
                Iterator it = c(cursorQuery).entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        g7Var = null;
                        break;
                    }
                    g7Var = (g7) ((Map.Entry) it.next()).getValue();
                    if (g7Var != null) {
                        break;
                    }
                }
                kotlin.io.b.closeFinally(cursorQuery, null);
                return g7Var;
            } finally {
            }
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Database operation failed"), new LogTag[]{f26096c}, e10);
            return null;
        }
    }

    public static TreeSet a(Cursor cursor) {
        TreeSet treeSet = new TreeSet();
        if (cursor != null) {
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow("package_name");
            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(TJAdUnitConstants.String.VIDEO_START);
            int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("stop");
            int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("is_partner_app");
            int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow("is_sending");
            int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow(FirebaseAnalytics.Param.TRANSACTION_ID);
            int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow("updated_at");
            while (cursor.moveToNext()) {
                c0 c0Var = new c0();
                c0Var.f25919a = cursor.getString(columnIndexOrThrow);
                c0Var.f25920b = cursor.getLong(columnIndexOrThrow2);
                c0Var.f25921c = cursor.getLong(columnIndexOrThrow3);
                boolean z10 = false;
                c0Var.f25922d = cursor.getInt(columnIndexOrThrow4) == 1;
                if (cursor.getInt(columnIndexOrThrow5) == 1) {
                    z10 = true;
                }
                c0Var.f25923e = z10;
                c0Var.f25924f = cursor.getString(columnIndexOrThrow6);
                c0Var.f25925g = cursor.getLong(columnIndexOrThrow7);
                treeSet.add(c0Var);
            }
        }
        return treeSet;
    }

    public static Map c(Cursor cursor) {
        int i10;
        Cursor cursor2 = cursor;
        if (cursor2 == null) {
            return kotlin.collections.c1.emptyMap();
        }
        HashMap map = new HashMap(cursor2.getCount());
        int columnIndexOrThrow = cursor2.getColumnIndexOrThrow("package_name");
        int columnIndexOrThrow2 = cursor2.getColumnIndexOrThrow("install_clicked");
        int columnIndexOrThrow3 = cursor2.getColumnIndexOrThrow(TapjoyConstants.TJC_INSTALLED);
        int columnIndexOrThrow4 = cursor2.getColumnIndexOrThrow("click_uuid");
        int columnIndexOrThrow5 = cursor2.getColumnIndexOrThrow("view_uuid");
        int columnIndexOrThrow6 = cursor2.getColumnIndexOrThrow("creative_set_uuid");
        int columnIndexOrThrow7 = cursor2.getColumnIndexOrThrow("targeting_group_uuid");
        int columnIndexOrThrow8 = cursor2.getColumnIndexOrThrow("click_url");
        int columnIndexOrThrow9 = cursor2.getColumnIndexOrThrow("view_url");
        int columnIndexOrThrow10 = cursor2.getColumnIndexOrThrow("campaign_uuid");
        int columnIndexOrThrow11 = cursor2.getColumnIndexOrThrow("usage");
        int columnIndexOrThrow12 = cursor2.getColumnIndexOrThrow("last_reward_time");
        int columnIndexOrThrow13 = cursor2.getColumnIndexOrThrow(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING);
        int columnIndexOrThrow14 = cursor2.getColumnIndexOrThrow("installed_at");
        int columnIndexOrThrow15 = cursor2.getColumnIndexOrThrow("post_install_reward_coins");
        int columnIndexOrThrow16 = cursor2.getColumnIndexOrThrow("hide_engagement_notif");
        int columnIndexOrThrow17 = cursor2.getColumnIndexOrThrow("campaign_type");
        while (cursor2.moveToNext()) {
            int i11 = columnIndexOrThrow17;
            g7 g7Var = new g7();
            int i12 = columnIndexOrThrow14;
            g7Var.f26121a = cursor2.getString(columnIndexOrThrow);
            int i13 = columnIndexOrThrow13;
            g7Var.f26124d = cursor2.getLong(columnIndexOrThrow2);
            g7Var.f26125e = cursor2.getInt(columnIndexOrThrow3) == 1;
            g7Var.f26126f = cursor2.getString(columnIndexOrThrow4);
            g7Var.f26127g = cursor2.getString(columnIndexOrThrow5);
            g7Var.f26128h = cursor2.getString(columnIndexOrThrow6);
            g7Var.f26129i = cursor2.getString(columnIndexOrThrow7);
            g7Var.f26130j = cursor2.getString(columnIndexOrThrow8);
            g7Var.f26131k = cursor2.getString(columnIndexOrThrow9);
            g7Var.f26132l = cursor2.getString(columnIndexOrThrow10);
            int i14 = columnIndexOrThrow;
            int i15 = columnIndexOrThrow2;
            g7Var.f26133m = cursor2.getLong(columnIndexOrThrow11);
            g7Var.f26134n = cursor2.getLong(columnIndexOrThrow12);
            String string = cursor2.getString(i13);
            g7Var.f26122b = string;
            if (string == null) {
                i10 = i13;
                ((JoeLogger) e7.f26033a.getValue()).warn("Partner App name is null. This is used in user notification.").withTag(f26096c).withError(new Exception("Partner App name is null")).withData("packageName", g7Var.f26121a).log();
            } else {
                i10 = i13;
            }
            int i16 = columnIndexOrThrow3;
            g7Var.f26135o = cursor2.getLong(i12);
            g7Var.f26136p = cursor2.getInt(columnIndexOrThrow15);
            int i17 = columnIndexOrThrow16;
            g7Var.f26137q = cursor2.getInt(i17) == 1;
            String string2 = cursor2.getString(i11);
            if (Cif.a(string2)) {
                string2 = "offerwall";
                if (Cif.a("offerwall")) {
                    string2 = null;
                }
            }
            g7Var.f26123c = string2;
            String str = g7Var.f26121a;
            Intrinsics.checkNotNullExpressionValue(str, "getPackageName(...)");
            map.put(str, g7Var);
            columnIndexOrThrow17 = i11;
            columnIndexOrThrow16 = i17;
            columnIndexOrThrow = i14;
            columnIndexOrThrow3 = i16;
            columnIndexOrThrow14 = i12;
            columnIndexOrThrow13 = i10;
            columnIndexOrThrow2 = i15;
            cursor2 = cursor;
        }
        return map;
    }

    public final void b(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        try {
            ce t10 = new ce(this, collection);
            kotlin.i iVar = g9.f26138a;
            Intrinsics.checkNotNullParameter(t10, "t");
            ((JoExecutorScope) g9.f26138a.getValue()).io(t10);
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Database operation failed"), new LogTag[]{f26096c}, e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long b(java.lang.String r14, int r15) {
        /*
            r13 = this;
            java.lang.String r0 = "package_name = ? AND level <= "
            r1 = -1
            if (r14 != 0) goto L7
            return r1
        L7:
            r3 = 0
            kotlin.i r4 = r13.f26098a     // Catch: java.lang.Exception -> L48
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Exception -> L48
            io.adjoe.core.net.sd r4 = (io.adjoe.core.net.sd) r4     // Catch: java.lang.Exception -> L48
            android.database.sqlite.SQLiteDatabase r5 = r4.getReadableDatabase()     // Catch: java.lang.Exception -> L48
            java.lang.String r6 = "RewardLevel"
            java.lang.String r4 = "SUM(seconds)"
            java.lang.String[] r7 = new java.lang.String[]{r4}     // Catch: java.lang.Exception -> L48
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L48
            r4.<init>(r0)     // Catch: java.lang.Exception -> L48
            r4.append(r15)     // Catch: java.lang.Exception -> L48
            java.lang.String r8 = r4.toString()     // Catch: java.lang.Exception -> L48
            java.lang.String[] r9 = new java.lang.String[]{r14}     // Catch: java.lang.Exception -> L48
            r11 = 0
            r12 = 0
            r10 = 0
            android.database.Cursor r14 = r5.query(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L48
            if (r14 == 0) goto L4b
            boolean r15 = r14.moveToNext()     // Catch: java.lang.Throwable -> L40
            if (r15 == 0) goto L4b
            long r4 = r14.getLong(r3)     // Catch: java.lang.Throwable -> L40
            goto L4c
        L40:
            r0 = move-exception
            r15 = r0
            throw r15     // Catch: java.lang.Throwable -> L43
        L43:
            r0 = move-exception
            kotlin.io.b.closeFinally(r14, r15)     // Catch: java.lang.Exception -> L48
            throw r0     // Catch: java.lang.Exception -> L48
        L48:
            r0 = move-exception
            r14 = r0
            goto L51
        L4b:
            r4 = r1
        L4c:
            r15 = 0
            kotlin.io.b.closeFinally(r14, r15)     // Catch: java.lang.Exception -> L48
            return r4
        L51:
            kotlin.i r15 = io.adjoe.core.net.e7.f26033a
            java.lang.Object r15 = r15.getValue()
            io.adjoe.logger.JoeLogger r15 = (io.adjoe.logger.JoeLogger) r15
            java.lang.String r0 = "Database operation failed"
            io.adjoe.logger.JoeLogger$Log r15 = r15.warn(r0)
            r0 = 1
            io.adjoe.logger.LogTag[] r0 = new io.adjoe.logger.LogTag[r0]
            io.adjoe.logger.LogTag r4 = io.adjoe.core.net.fe.f26096c
            r0[r3] = r4
            io.adjoe.core.net.o.a(r15, r0, r14)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.core.net.fe.b(java.lang.String, int):long");
    }

    public static Map b(Cursor cursor) {
        if (cursor == null) {
            return kotlin.collections.c1.emptyMap();
        }
        HashMap map = new HashMap();
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow("package_name");
        int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("installed_at");
        int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow(PushMessagingService.KEY_FLAGS);
        int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("seconds_sum");
        while (cursor.moveToNext()) {
            h0 h0Var = new h0();
            h0Var.f26153a = cursor.getString(columnIndexOrThrow);
            h0Var.f26154b = cursor.getLong(columnIndexOrThrow2);
            h0Var.f26155c = cursor.getInt(columnIndexOrThrow3);
            h0Var.f26156d = cursor.getLong(columnIndexOrThrow4);
            String string = cursor.getString(columnIndexOrThrow);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            map.put(string, h0Var);
        }
        return map;
    }

    public final void a(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            zd t10 = new zd(this, list);
            kotlin.i iVar = g9.f26138a;
            Intrinsics.checkNotNullParameter(t10, "t");
            ((JoExecutorScope) g9.f26138a.getValue()).io(t10);
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Database operation failed"), new LogTag[]{f26096c}, e10);
        }
    }

    public final void a(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        try {
            de t10 = new de(this, arrayList);
            kotlin.i iVar = g9.f26138a;
            Intrinsics.checkNotNullParameter(t10, "t");
            ((JoExecutorScope) g9.f26138a.getValue()).io(t10);
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Database operation failed"), new LogTag[]{f26096c}, e10);
        }
    }

    public final void a() {
        try {
            ud t10 = new ud(this);
            kotlin.i iVar = g9.f26138a;
            Intrinsics.checkNotNullParameter(t10, "t");
            ((JoExecutorScope) g9.f26138a.getValue()).io(t10);
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Database operation failed"), new LogTag[]{f26096c}, e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long a(java.lang.String r14, int r15, int r16) {
        /*
            r13 = this;
            java.lang.String r0 = "package_name = ? AND level > "
            r1 = 0
            if (r14 != 0) goto L7
            return r1
        L7:
            r3 = 0
            kotlin.i r4 = r13.f26098a     // Catch: java.lang.Exception -> L52
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Exception -> L52
            io.adjoe.core.net.sd r4 = (io.adjoe.core.net.sd) r4     // Catch: java.lang.Exception -> L52
            android.database.sqlite.SQLiteDatabase r5 = r4.getReadableDatabase()     // Catch: java.lang.Exception -> L52
            java.lang.String r4 = "SUM(value)"
            java.lang.String[] r7 = new java.lang.String[]{r4}     // Catch: java.lang.Exception -> L52
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L52
            r4.<init>(r0)     // Catch: java.lang.Exception -> L52
            r4.append(r15)     // Catch: java.lang.Exception -> L52
            java.lang.String r15 = " AND level <= "
            r4.append(r15)     // Catch: java.lang.Exception -> L52
            r15 = r16
            r4.append(r15)     // Catch: java.lang.Exception -> L52
            java.lang.String r8 = r4.toString()     // Catch: java.lang.Exception -> L52
            java.lang.String[] r9 = new java.lang.String[]{r14}     // Catch: java.lang.Exception -> L52
            java.lang.String r6 = "RewardLevel"
            r11 = 0
            r12 = 0
            r10 = 0
            android.database.Cursor r14 = r5.query(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L52
            if (r14 == 0) goto L55
            boolean r15 = r14.moveToNext()     // Catch: java.lang.Throwable -> L4a
            if (r15 == 0) goto L55
            long r4 = r14.getLong(r3)     // Catch: java.lang.Throwable -> L4a
            goto L56
        L4a:
            r0 = move-exception
            r15 = r0
            throw r15     // Catch: java.lang.Throwable -> L4d
        L4d:
            r0 = move-exception
            kotlin.io.b.closeFinally(r14, r15)     // Catch: java.lang.Exception -> L52
            throw r0     // Catch: java.lang.Exception -> L52
        L52:
            r0 = move-exception
            r14 = r0
            goto L5b
        L55:
            r4 = r1
        L56:
            r15 = 0
            kotlin.io.b.closeFinally(r14, r15)     // Catch: java.lang.Exception -> L52
            return r4
        L5b:
            kotlin.i r15 = io.adjoe.core.net.e7.f26033a
            java.lang.Object r15 = r15.getValue()
            io.adjoe.logger.JoeLogger r15 = (io.adjoe.logger.JoeLogger) r15
            java.lang.String r0 = "Database operation failed"
            io.adjoe.logger.JoeLogger$Log r15 = r15.warn(r0)
            r0 = 1
            io.adjoe.logger.LogTag[] r0 = new io.adjoe.logger.LogTag[r0]
            io.adjoe.logger.LogTag r4 = io.adjoe.core.net.fe.f26096c
            r0[r3] = r4
            io.adjoe.core.net.o.a(r15, r0, r14)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.core.net.fe.a(java.lang.String, int, int):long");
    }

    public final void a(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        try {
            yd t10 = new yd(this, collection);
            kotlin.i iVar = g9.f26138a;
            Intrinsics.checkNotNullParameter(t10, "t");
            ((JoExecutorScope) g9.f26138a.getValue()).io(t10);
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Database operation failed"), new LogTag[]{f26096c}, e10);
        }
    }

    public final void a(String str, int i10) {
        if (str == null) {
            return;
        }
        try {
            xd t10 = new xd(this, i10, str);
            kotlin.i iVar = g9.f26138a;
            Intrinsics.checkNotNullParameter(t10, "t");
            ((JoExecutorScope) g9.f26138a.getValue()).io(t10);
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Database operation failed"), new LogTag[]{f26096c}, e10);
        }
    }

    public final void a(HashMap map) {
        if (map.isEmpty()) {
            return;
        }
        try {
            be t10 = new be(this, map);
            kotlin.i iVar = g9.f26138a;
            Intrinsics.checkNotNullParameter(t10, "t");
            ((JoExecutorScope) g9.f26138a.getValue()).io(t10);
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Database operation failed"), new LogTag[]{f26096c}, e10);
        }
    }

    public final gd a(String str, long j10) {
        if (str == null) {
            return null;
        }
        try {
            Cursor cursorQuery = ((sd) this.f26098a.getValue()).getReadableDatabase().query("RewardLevel rlo", new String[]{"rlo.*", "(SELECT SUM(rl.seconds) FROM RewardLevel rl WHERE rl.level <= rlo.level AND rl.package_name = rlo.package_name) AS cum_seconds"}, "rlo.package_name = ? AND cum_seconds <= " + j10, new String[]{str}, null, null, "rlo.level DESC LIMIT 1");
            try {
                gd gdVar = (gd) kotlin.collections.p0.firstOrNull(d(cursorQuery));
                kotlin.io.b.closeFinally(cursorQuery, null);
                return gdVar;
            } finally {
            }
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Database operation failed"), new LogTag[]{f26096c}, e10);
            return null;
        }
    }

    public final void a(String packageName, String str) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            ae t10 = new ae(this, packageName, str);
            kotlin.i iVar = g9.f26138a;
            Intrinsics.checkNotNullParameter(t10, "t");
            ((JoExecutorScope) g9.f26138a.getValue()).io(t10);
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Database operation failed"), new LogTag[]{f26096c}, e10);
        }
    }
}
