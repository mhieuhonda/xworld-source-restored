package t;

import java.lang.reflect.Field;
import tech.sud.gip.logger.SudLogger;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public static final String f45804Suddo = "SudGIP ".concat(d.class.getSimpleName());

    public static Object Suddo() {
        Object obj;
        try {
            Field declaredField = Class.forName("android.app.ActivityThread").getDeclaredField("sCurrentActivityThread");
            declaredField.setAccessible(true);
            obj = declaredField.get(null);
        } catch (Exception e10) {
            SudLogger.e(f45804Suddo, "getActivityThreadInActivityThreadStaticField: " + e10.getMessage());
            obj = null;
        }
        if (obj != null) {
            return obj;
        }
        try {
            return Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null).invoke(null, null);
        } catch (Exception e11) {
            SudLogger.e(f45804Suddo, "getActivityThreadInActivityThreadStaticMethod: " + e11.getMessage());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.app.Activity Sudif() {
        /*
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r1 = 0
            java.lang.Object r2 = Suddo()     // Catch: java.lang.Exception -> L6a
            if (r2 != 0) goto Le
            goto L88
        Le:
            java.lang.Class r3 = r2.getClass()     // Catch: java.lang.Exception -> L6a
            java.lang.String r4 = "mActivities"
            java.lang.reflect.Field r3 = r3.getDeclaredField(r4)     // Catch: java.lang.Exception -> L6a
            r4 = 1
            r3.setAccessible(r4)     // Catch: java.lang.Exception -> L6a
            java.lang.Object r2 = r3.get(r2)     // Catch: java.lang.Exception -> L6a
            boolean r3 = r2 instanceof java.util.Map     // Catch: java.lang.Exception -> L6a
            if (r3 != 0) goto L25
            goto L88
        L25:
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Exception -> L6a
            java.util.Collection r2 = r2.values()     // Catch: java.lang.Exception -> L6a
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Exception -> L6a
            r3 = r1
        L30:
            boolean r5 = r2.hasNext()     // Catch: java.lang.Exception -> L64
            if (r5 == 0) goto L83
            java.lang.Object r5 = r2.next()     // Catch: java.lang.Exception -> L64
            java.lang.Class r6 = r5.getClass()     // Catch: java.lang.Exception -> L64
            java.lang.String r7 = "activity"
            java.lang.reflect.Field r7 = r6.getDeclaredField(r7)     // Catch: java.lang.Exception -> L64
            r7.setAccessible(r4)     // Catch: java.lang.Exception -> L64
            java.lang.Object r7 = r7.get(r5)     // Catch: java.lang.Exception -> L64
            android.app.Activity r7 = (android.app.Activity) r7     // Catch: java.lang.Exception -> L64
            if (r3 != 0) goto L66
            java.lang.String r8 = "paused"
            java.lang.reflect.Field r6 = r6.getDeclaredField(r8)     // Catch: java.lang.Exception -> L64
            r6.setAccessible(r4)     // Catch: java.lang.Exception -> L64
            boolean r5 = r6.getBoolean(r5)     // Catch: java.lang.Exception -> L64
            if (r5 != 0) goto L60
            r3 = r7
            goto L30
        L60:
            r0.addFirst(r7)     // Catch: java.lang.Exception -> L64
            goto L30
        L64:
            r2 = move-exception
            goto L6c
        L66:
            r0.addFirst(r7)     // Catch: java.lang.Exception -> L64
            goto L30
        L6a:
            r2 = move-exception
            r3 = r1
        L6c:
            java.lang.String r4 = t.d.f45804Suddo
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "getActivitiesByReflect: "
            r5.<init>(r6)
            java.lang.String r2 = r2.getMessage()
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            tech.sud.gip.logger.SudLogger.e(r4, r2)
        L83:
            if (r3 == 0) goto L88
            r0.addFirst(r3)
        L88:
            java.util.Iterator r0 = r0.iterator()
        L8c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto La7
            java.lang.Object r2 = r0.next()
            android.app.Activity r2 = (android.app.Activity) r2
            if (r2 == 0) goto L8c
            boolean r3 = r2.isFinishing()
            if (r3 != 0) goto L8c
            boolean r3 = r2.isDestroyed()
            if (r3 != 0) goto L8c
            return r2
        La7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: t.d.Sudif():android.app.Activity");
    }
}
