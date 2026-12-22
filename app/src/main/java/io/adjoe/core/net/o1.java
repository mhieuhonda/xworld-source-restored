package io.adjoe.core.net;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import io.adjoe.core.net.o1;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LogTag f26374a = f7.f26059a;

    public static Bitmap a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return bitmapDrawable.getBitmap();
            }
        }
        Bitmap bitmapCreateBitmap = (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) ? Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static void a(final Context context, final HashMap map) {
        g9.a().execute(new Runnable() { // from class: db.d0
            @Override // java.lang.Runnable
            public final void run() {
                o1.a(map, context);
            }
        });
    }

    public static void a(Map map, Context context) {
        HashMap map2 = new HashMap();
        try {
            for (String str : map.keySet()) {
                String str2 = (String) map.get(str);
                if (str2 != null && !str2.trim().isEmpty()) {
                    z3.b().a(context, str2, new n1(map2, str));
                }
            }
            fe.f26095b.a(context).a(map2);
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Error in getAndSaveIcons"), new LogTag[]{f26374a}, e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap a(android.content.Context r14, java.lang.String r15) {
        /*
            r14.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L10
            android.content.pm.PackageManager r0 = r14.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L10
            android.graphics.drawable.Drawable r0 = r0.getApplicationIcon(r15)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L10
            android.graphics.Bitmap r14 = a(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L10
            return r14
        L10:
            r0 = move-exception
            kotlin.i r1 = io.adjoe.core.net.e7.f26033a
            java.lang.Object r1 = r1.getValue()
            io.adjoe.logger.JoeLogger r1 = (io.adjoe.logger.JoeLogger) r1
            java.lang.String r2 = "getIconForPackage: Could not retrieve icon from installed package"
            io.adjoe.logger.JoeLogger$Log r1 = r1.warn(r2)
            r2 = 1
            io.adjoe.logger.LogTag[] r3 = new io.adjoe.logger.LogTag[r2]
            io.adjoe.logger.LogTag r4 = io.adjoe.core.net.o1.f26374a
            r5 = 0
            r3[r5] = r4
            io.adjoe.logger.JoeLogger$Log r1 = r1.withTag(r3)
            io.adjoe.logger.JoeLogger$Log r0 = r1.withError(r0)
            r0.log()
            io.adjoe.core.net.td r0 = io.adjoe.core.net.fe.f26095b
            io.adjoe.core.net.fe r14 = r0.a(r14)
            r1 = 0
            if (r15 != 0) goto L3d
        L3b:
            r15 = r1
            goto L93
        L3d:
            kotlin.i r14 = r14.f26098a     // Catch: java.lang.Exception -> L73
            java.lang.Object r14 = r14.getValue()     // Catch: java.lang.Exception -> L73
            io.adjoe.core.net.sd r14 = (io.adjoe.core.net.sd) r14     // Catch: java.lang.Exception -> L73
            android.database.sqlite.SQLiteDatabase r6 = r14.getReadableDatabase()     // Catch: java.lang.Exception -> L73
            java.lang.String r7 = "PartnerAppIcon"
            java.lang.String r14 = "image_data"
            java.lang.String[] r8 = new java.lang.String[]{r14}     // Catch: java.lang.Exception -> L73
            java.lang.String r9 = "package_name = ?"
            java.lang.String[] r10 = new java.lang.String[]{r15}     // Catch: java.lang.Exception -> L73
            r12 = 0
            r13 = 0
            r11 = 0
            android.database.Cursor r14 = r6.query(r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> L73
            if (r14 == 0) goto L76
            boolean r15 = r14.moveToNext()     // Catch: java.lang.Throwable -> L6b
            if (r15 == 0) goto L76
            byte[] r15 = r14.getBlob(r5)     // Catch: java.lang.Throwable -> L6b
            goto L77
        L6b:
            r0 = move-exception
            r15 = r0
            throw r15     // Catch: java.lang.Throwable -> L6e
        L6e:
            r0 = move-exception
            kotlin.io.b.closeFinally(r14, r15)     // Catch: java.lang.Exception -> L73
            throw r0     // Catch: java.lang.Exception -> L73
        L73:
            r0 = move-exception
            r14 = r0
            goto L7b
        L76:
            r15 = r1
        L77:
            kotlin.io.b.closeFinally(r14, r1)     // Catch: java.lang.Exception -> L73
            goto L93
        L7b:
            kotlin.i r15 = io.adjoe.core.net.e7.f26033a
            java.lang.Object r15 = r15.getValue()
            io.adjoe.logger.JoeLogger r15 = (io.adjoe.logger.JoeLogger) r15
            java.lang.String r0 = "Database operation failed"
            io.adjoe.logger.JoeLogger$Log r15 = r15.warn(r0)
            io.adjoe.logger.LogTag[] r0 = new io.adjoe.logger.LogTag[r2]
            io.adjoe.logger.LogTag r3 = io.adjoe.core.net.fe.f26096c
            r0[r5] = r3
            io.adjoe.core.net.o.a(r15, r0, r14)
            goto L3b
        L93:
            if (r15 != 0) goto L96
            goto Lb5
        L96:
            int r14 = r15.length     // Catch: java.lang.Exception -> L9c
            android.graphics.Bitmap r1 = android.graphics.BitmapFactory.decodeByteArray(r15, r5, r14)     // Catch: java.lang.Exception -> L9c
            goto Lb5
        L9c:
            r0 = move-exception
            r14 = r0
            kotlin.i r15 = io.adjoe.core.net.e7.f26033a
            java.lang.Object r15 = r15.getValue()
            io.adjoe.logger.JoeLogger r15 = (io.adjoe.logger.JoeLogger) r15
            java.lang.String r0 = "getImage: Could not decode bitmap from byte array"
            io.adjoe.logger.JoeLogger$Log r15 = r15.warn(r0)
            io.adjoe.logger.LogTag[] r0 = new io.adjoe.logger.LogTag[r2]
            io.adjoe.logger.LogTag r2 = io.adjoe.core.net.o1.f26374a
            r0[r5] = r2
            io.adjoe.core.net.o.a(r15, r0, r14)
        Lb5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.core.net.o1.a(android.content.Context, java.lang.String):android.graphics.Bitmap");
    }

    public static byte[] a(File file) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
        if (bitmapDecodeFile == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bitmapDecodeFile.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            if (byteArray.length == 0) {
                return null;
            }
            return byteArray;
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("getBytes: Could not convert bitmap to byte array"), new LogTag[]{f26374a}, e10);
            return null;
        }
    }
}
