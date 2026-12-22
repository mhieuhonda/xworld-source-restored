package com.getkeepsafe.relinker;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.getkeepsafe.relinker.b;
import com.sensorsdata.analytics.android.sdk.plugin.property.beans.SAPropertyFilter;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes4.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: com.getkeepsafe.relinker.a$a, reason: collision with other inner class name */
    public static class C0266a {
        public ZipEntry zipEntry;
        public ZipFile zipFile;

        public C0266a(ZipFile zipFile, ZipEntry zipEntry) {
            this.zipFile = zipFile;
            this.zipEntry = zipEntry;
        }
    }

    public final void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public final long b(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j10 = 0;
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                outputStream.flush();
                return j10;
            }
            outputStream.write(bArr, 0, i10);
            j10 += (long) i10;
        }
    }

    public final C0266a c(Context context, String[] strArr, String str, c cVar) {
        String[] strArrE = e(context);
        int length = strArrE.length;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i11 >= length) {
                return null;
            }
            String str2 = strArrE[i11];
            int i12 = i10;
            while (true) {
                int i13 = i12 + 1;
                if (i12 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i12 = i13;
                }
            }
            if (zipFile != null) {
                int i14 = i10;
                while (true) {
                    int i15 = i14 + 1;
                    if (i14 < 5) {
                        int length2 = strArr.length;
                        int i16 = i10;
                        while (i16 < length2) {
                            String str3 = strArr[i16];
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(SAPropertyFilter.LIB);
                            char c10 = File.separatorChar;
                            sb2.append(c10);
                            sb2.append(str3);
                            sb2.append(c10);
                            sb2.append(str);
                            String string = sb2.toString();
                            Object[] objArr = new Object[2];
                            objArr[i10] = string;
                            objArr[1] = str2;
                            cVar.log("Looking for %s in APK %s...", objArr);
                            ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                return new C0266a(zipFile, entry);
                            }
                            i16++;
                            i10 = 0;
                        }
                        i14 = i15;
                        i10 = 0;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i11++;
            i10 = 0;
        }
    }

    public final String[] d(Context context, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(SAPropertyFilter.LIB);
        char c10 = File.separatorChar;
        sb2.append(c10);
        sb2.append("([^\\");
        sb2.append(c10);
        sb2.append("]*)");
        sb2.append(c10);
        sb2.append(str);
        Pattern patternCompile = Pattern.compile(sb2.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : e(context)) {
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(new File(str2), 1).entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCompile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public final String[] e(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:?, code lost:
    
        return;
     */
    @Override // com.getkeepsafe.relinker.b.a
    @android.annotation.SuppressLint({"SetWorldReadable"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void installLibrary(android.content.Context r10, java.lang.String[] r11, java.lang.String r12, java.io.File r13, com.getkeepsafe.relinker.c r14) throws java.lang.Throwable {
        /*
            r9 = this;
            r0 = 0
            com.getkeepsafe.relinker.a$a r1 = r9.c(r10, r11, r12, r14)     // Catch: java.lang.Throwable -> Lac
            if (r1 == 0) goto L98
            r10 = 0
            r11 = r10
        L9:
            int r2 = r11 + 1
            r3 = 5
            if (r11 >= r3) goto L8d
            java.lang.String r11 = "Found %s! Extracting..."
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L26
            r4[r10] = r12     // Catch: java.lang.Throwable -> L26
            r14.log(r11, r4)     // Catch: java.lang.Throwable -> L26
            boolean r11 = r13.exists()     // Catch: java.lang.Throwable -> L26 java.io.IOException -> L8a
            if (r11 != 0) goto L2a
            boolean r11 = r13.createNewFile()     // Catch: java.lang.Throwable -> L26 java.io.IOException -> L8a
            if (r11 != 0) goto L2a
            goto L8a
        L26:
            r10 = move-exception
            r0 = r1
            goto Lad
        L2a:
            java.util.zip.ZipFile r11 = r1.zipFile     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.io.FileNotFoundException -> L78
            java.util.zip.ZipEntry r4 = r1.zipEntry     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.io.FileNotFoundException -> L78
            java.io.InputStream r11 = r11.getInputStream(r4)     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.io.FileNotFoundException -> L78
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6e java.io.FileNotFoundException -> L70
            r4.<init>(r13)     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6e java.io.FileNotFoundException -> L70
            long r5 = r9.b(r11, r4)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L82 java.io.FileNotFoundException -> L86
            java.io.FileDescriptor r7 = r4.getFD()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L82 java.io.FileNotFoundException -> L86
            r7.sync()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L82 java.io.FileNotFoundException -> L86
            long r7 = r13.length()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L82 java.io.FileNotFoundException -> L86
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L51
            r9.a(r11)     // Catch: java.lang.Throwable -> L26
        L4d:
            r9.a(r4)     // Catch: java.lang.Throwable -> L26
            goto L8a
        L51:
            r9.a(r11)     // Catch: java.lang.Throwable -> L26
            r9.a(r4)     // Catch: java.lang.Throwable -> L26
            r13.setReadable(r3, r10)     // Catch: java.lang.Throwable -> L26
            r13.setExecutable(r3, r10)     // Catch: java.lang.Throwable -> L26
            r13.setWritable(r3)     // Catch: java.lang.Throwable -> L26
            java.util.zip.ZipFile r10 = r1.zipFile     // Catch: java.io.IOException -> L97
            if (r10 == 0) goto L97
        L64:
            r10.close()     // Catch: java.io.IOException -> L97
            goto L97
        L68:
            r10 = move-exception
        L69:
            r0 = r11
            goto L7b
        L6b:
            r10 = move-exception
            r4 = r0
            goto L69
        L6e:
            r4 = r0
            goto L82
        L70:
            r4 = r0
            goto L86
        L72:
            r10 = move-exception
            r4 = r0
            goto L7b
        L75:
            r11 = r0
            r4 = r11
            goto L82
        L78:
            r11 = r0
            r4 = r11
            goto L86
        L7b:
            r9.a(r0)     // Catch: java.lang.Throwable -> L26
            r9.a(r4)     // Catch: java.lang.Throwable -> L26
            throw r10     // Catch: java.lang.Throwable -> L26
        L82:
            r9.a(r11)     // Catch: java.lang.Throwable -> L26
            goto L4d
        L86:
            r9.a(r11)     // Catch: java.lang.Throwable -> L26
            goto L4d
        L8a:
            r11 = r2
            goto L9
        L8d:
            java.lang.String r10 = "FATAL! Couldn't extract the library from the APK!"
            r14.log(r10)     // Catch: java.lang.Throwable -> L26
            java.util.zip.ZipFile r10 = r1.zipFile     // Catch: java.io.IOException -> L97
            if (r10 == 0) goto L97
            goto L64
        L97:
            return
        L98:
            java.lang.String[] r10 = r9.d(r10, r12)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L9d
            goto La6
        L9d:
            r10 = move-exception
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L26
            java.lang.String[] r10 = new java.lang.String[]{r10}     // Catch: java.lang.Throwable -> L26
        La6:
            com.getkeepsafe.relinker.MissingLibraryException r13 = new com.getkeepsafe.relinker.MissingLibraryException     // Catch: java.lang.Throwable -> L26
            r13.<init>(r12, r11, r10)     // Catch: java.lang.Throwable -> L26
            throw r13     // Catch: java.lang.Throwable -> L26
        Lac:
            r10 = move-exception
        Lad:
            if (r0 == 0) goto Lb6
            java.util.zip.ZipFile r11 = r0.zipFile     // Catch: java.io.IOException -> Lb6
            if (r11 == 0) goto Lb6
            r11.close()     // Catch: java.io.IOException -> Lb6
        Lb6:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getkeepsafe.relinker.a.installLibrary(android.content.Context, java.lang.String[], java.lang.String, java.io.File, com.getkeepsafe.relinker.c):void");
    }
}
