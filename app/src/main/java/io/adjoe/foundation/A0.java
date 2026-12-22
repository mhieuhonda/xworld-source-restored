package io.adjoe.foundation;

import android.content.Context;
import com.facebook.appevents.AppEventsConstants;
import io.adjoe.foundation.A0;
import java.io.File;
import java.io.FileFilter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26893a;

    public A0(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.f26893a = appContext;
    }

    public static String a() {
        StringBuilder sb2 = new StringBuilder("log_");
        String str = new SimpleDateFormat("yyyy-MM-dd-HH", Locale.US).format(new Date(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb2.append(str);
        sb2.append(".bin");
        return sb2.toString();
    }

    public static boolean b(String fileName) {
        try {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Date date = new SimpleDateFormat("yyyy-MM-dd-HH", Locale.US).parse(kotlin.text.e0.removeSuffix(kotlin.text.e0.removeSuffix(kotlin.text.e0.removePrefix(fileName, (CharSequence) "log_"), (CharSequence) ".bin"), (CharSequence) ".sent"));
            if (date == null) {
                return false;
            }
            long days = TimeUnit.MILLISECONDS.toDays(new Date().getTime() - date.getTime());
            if (0 <= days && days < 8) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final List c() {
        File[] fileArrListFiles = this.f26893a.getFilesDir().listFiles(new FileFilter() { // from class: fb.a
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return A0.a(file);
            }
        });
        if (fileArrListFiles == null) {
            return kotlin.collections.f0.emptyList();
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file : fileArrListFiles) {
            arrayList.add(file.getName());
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean a(java.lang.String r6, java.io.File r7) {
        /*
            java.lang.String r0 = "$currentFileName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r7.isFile()
            r1 = 0
            if (r0 == 0) goto L3a
            java.lang.String r0 = r7.getName()
            java.lang.String r2 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.String r3 = ".bin"
            r4 = 2
            r5 = 0
            boolean r0 = kotlin.text.z.endsWith$default(r0, r3, r1, r4, r5)
            if (r0 != 0) goto L2e
            java.lang.String r0 = r7.getName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.String r2 = ".sent"
            boolean r0 = kotlin.text.z.endsWith$default(r0, r2, r1, r4, r5)
            if (r0 == 0) goto L3a
        L2e:
            java.lang.String r7 = r7.getName()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            if (r6 != 0) goto L3a
            r6 = 1
            return r6
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.foundation.A0.a(java.lang.String, java.io.File):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList b() {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.foundation.A0.b():java.util.ArrayList");
    }

    public static final boolean a(File file) {
        if (file.isFile()) {
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (kotlin.text.z.endsWith$default(name, ".bin", false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    public static String a(String str) {
        List listSplit$default = kotlin.text.e0.split$default((CharSequence) kotlin.text.e0.substringBeforeLast$default(str, v8.a.JWT_DELIMITER, (String) null, 2, (Object) null), new String[]{"-"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() >= 4) {
            return kotlin.text.e0.removePrefix((String) listSplit$default.get(0), (CharSequence) "log_") + '-' + ((String) listSplit$default.get(1)) + '-' + ((String) listSplit$default.get(2));
        }
        return AppEventsConstants.EVENT_PARAM_VALUE_NO;
    }
}
