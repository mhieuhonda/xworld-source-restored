package pro.xworld.app.utils.stats;

import android.content.Context;
import android.util.Base64InputStream;
import android.util.Base64OutputStream;
import com.google.gson.JsonSyntaxException;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import pro.xworld.app.net.base.GsonResultParse;

/* JADX INFO: loaded from: classes8.dex */
public class SerializeObject {
    private static final String TAG = "SerializeObject";

    public static <T> T loadDataFromLocal(Context context, String str, Class<T> cls) {
        String settings;
        if (context == null || (settings = readSettings(context, str)) == null) {
            return null;
        }
        try {
            return (T) GsonResultParse.gson.fromJson(settings, (Class) cls);
        } catch (JsonSyntaxException unused) {
            return null;
        }
    }

    public static String objectToString(Serializable serializable) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new ObjectOutputStream(byteArrayOutputStream).writeObject(serializable);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 0);
            base64OutputStream.write(byteArray);
            base64OutputStream.close();
            byteArrayOutputStream2.close();
            return new String(byteArrayOutputStream2.toByteArray());
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0050 A[EXC_TOP_SPLITTER, PHI: r5
      0x0050: PHI (r5v5 java.io.FileInputStream) = (r5v4 java.io.FileInputStream), (r5v7 java.io.FileInputStream) binds: [B:23:0x004e, B:29:0x006d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String readSettings(android.content.Context r5, java.lang.String r6) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "SerializeObject"
            r1 = 0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36 java.io.FileNotFoundException -> L38
            r2.<init>()     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36 java.io.FileNotFoundException -> L38
            java.io.FileInputStream r5 = r5.openFileInput(r6)     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36 java.io.FileNotFoundException -> L38
            if (r5 == 0) goto L25
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L3a java.io.FileNotFoundException -> L59
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L3a java.io.FileNotFoundException -> L59
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L3a java.io.FileNotFoundException -> L59
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L3a java.io.FileNotFoundException -> L59
        L18:
            java.lang.String r3 = r4.readLine()     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L3a java.io.FileNotFoundException -> L59
            if (r3 == 0) goto L25
            r2.append(r3)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L3a java.io.FileNotFoundException -> L59
            goto L18
        L22:
            r6 = move-exception
            r1 = r5
            goto L71
        L25:
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L3a java.io.FileNotFoundException -> L59
            if (r5 == 0) goto L33
            r5.close()     // Catch: java.io.IOException -> L2f
            return r6
        L2f:
            r5 = move-exception
            r5.printStackTrace()
        L33:
            return r6
        L34:
            r6 = move-exception
            goto L71
        L36:
            r5 = r1
            goto L3a
        L38:
            r5 = r1
            goto L59
        L3a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L22
            r2.<init>()     // Catch: java.lang.Throwable -> L22
            java.lang.String r3 = "IO Error in ReadSettings filename = "
            r2.append(r3)     // Catch: java.lang.Throwable -> L22
            r2.append(r6)     // Catch: java.lang.Throwable -> L22
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Throwable -> L22
            android.util.Log.e(r0, r6)     // Catch: java.lang.Throwable -> L22
            if (r5 == 0) goto L70
        L50:
            r5.close()     // Catch: java.io.IOException -> L54
            goto L70
        L54:
            r5 = move-exception
            r5.printStackTrace()
            goto L70
        L59:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L22
            r2.<init>()     // Catch: java.lang.Throwable -> L22
            java.lang.String r3 = "FileNot Found in ReadSettings filename = "
            r2.append(r3)     // Catch: java.lang.Throwable -> L22
            r2.append(r6)     // Catch: java.lang.Throwable -> L22
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Throwable -> L22
            android.util.Log.e(r0, r6)     // Catch: java.lang.Throwable -> L22
            if (r5 == 0) goto L70
            goto L50
        L70:
            return r1
        L71:
            if (r1 == 0) goto L7b
            r1.close()     // Catch: java.io.IOException -> L77
            goto L7b
        L77:
            r5 = move-exception
            r5.printStackTrace()
        L7b:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.utils.stats.SerializeObject.readSettings(android.content.Context, java.lang.String):java.lang.String");
    }

    public static void saveDataToLocal(Context context, String str, Object obj) throws Throwable {
        if (context == null) {
            return;
        }
        writeSettings(context, GsonResultParse.gson.toJson(obj), str);
    }

    public static Object stringToObject(String str) {
        try {
            return new ObjectInputStream(new Base64InputStream(new ByteArrayInputStream(str.getBytes()), 0)).readObject();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.FileOutputStream, java.io.OutputStream] */
    public static void writeSettings(Context e10, String str, String str2) throws Throwable {
        OutputStreamWriter outputStreamWriter;
        OutputStreamWriter outputStreamWriter2 = null;
        try {
            try {
                try {
                    e10 = e10.openFileOutput(str2, 0);
                    try {
                        outputStreamWriter = new OutputStreamWriter(e10);
                    } catch (Exception e11) {
                        e = e11;
                    }
                } catch (IOException e12) {
                    e10 = e12;
                    e10.printStackTrace();
                }
            } catch (Exception e13) {
                e = e13;
                e10 = 0;
            } catch (Throwable th2) {
                th = th2;
                e10 = 0;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.flush();
            outputStreamWriter.close();
            if (e10 != 0) {
                e10.close();
            }
        } catch (Exception e14) {
            e = e14;
            outputStreamWriter2 = outputStreamWriter;
            e.printStackTrace();
            if (outputStreamWriter2 != null) {
                outputStreamWriter2.close();
            }
            if (e10 != 0) {
                e10.close();
            }
        } catch (Throwable th4) {
            th = th4;
            outputStreamWriter2 = outputStreamWriter;
            if (outputStreamWriter2 != null) {
                try {
                    outputStreamWriter2.close();
                } catch (IOException e15) {
                    e15.printStackTrace();
                    throw th;
                }
            }
            if (e10 != 0) {
                e10.close();
            }
            throw th;
        }
    }
}
