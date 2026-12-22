package tech.sud.logger;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.util.ArrayMap;
import android.util.Log;
import com.reown.android.internal.common.crypto.kmr.BouncyCastleKeyManagementRepository;
import he.f;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Formatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import net.mikaelzero.mojito.view.sketch.core.zoom.block.DecodeHandler;
import qo.a;
import qo.b;
import qo.c;
import qo.d;
import qo.e;
import qo.g;
import qo.h;
import qo.i;
import qo.j;
import tech.sud.base.utils.Utils;
import tech.sud.base.utils.UtilsBridge;

/* JADX INFO: loaded from: classes8.dex */
public final class LogUtils {
    public static final int A = 7;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int f46098D = 3;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int f46099E = 6;
    public static final int I = 4;
    public static boolean Sudint = false;
    public static SimpleDateFormat Sudnew = null;
    public static final int V = 2;
    public static final int W = 5;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public static final char[] f46100Suddo = {'V', 'D', 'I', 'W', 'E', 'A'};

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public static final String f46101Sudif = System.getProperty("file.separator");
    public static final String LINE_SEP = System.getProperty("line.separator");
    public static final b Sudfor = new b();
    public static final int Sudtry = Process.myPid();
    public static final ExecutorService Sudbyte = Executors.newSingleThreadExecutor();
    public static final ArrayMap Sudcase = new ArrayMap();

    static {
        Suddo();
    }

    public static String Suddo(StackTraceElement stackTraceElement) {
        String fileName = stackTraceElement.getFileName();
        if (fileName != null) {
            return fileName;
        }
        String className = stackTraceElement.getClassName();
        String[] strArrSplit = className.split("\\.");
        if (strArrSplit.length > 0) {
            className = strArrSplit[strArrSplit.length - 1];
        }
        int iIndexOf = className.indexOf(36);
        if (iIndexOf != -1) {
            className = className.substring(0, iIndexOf);
        }
        return className + ".java";
    }

    public static void Sudif(String str, String str2) {
        File[] fileArrListFiles;
        b bVar = Sudfor;
        if (bVar.Sudbyte > 0 && (fileArrListFiles = new File(str).getParentFile().listFiles(new j())) != null && fileArrListFiles.length > 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd", Locale.US);
            try {
                long time = simpleDateFormat.parse(str2).getTime() - (((long) bVar.Sudbyte) * 86400000);
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    name.getClass();
                    Matcher matcher = Pattern.compile("[0-9]{4}_[0-9]{2}_[0-9]{2}").matcher(name);
                    if (simpleDateFormat.parse(matcher.find() ? matcher.group() : "").getTime() <= time) {
                        Sudbyte.execute(new a(file));
                    }
                }
            } catch (ParseException e10) {
                e10.printStackTrace();
            }
        }
    }

    public static void a(Object... objArr) {
        Sudfor.getClass();
        UtilsBridge.isSpace("");
        log(7, "", objArr);
    }

    public static void aTag(String str, Object... objArr) {
        log(7, str, objArr);
    }

    public static String buildField(String str, Object obj) {
        return "  " + str + "：" + obj;
    }

    public static void d(Object... objArr) {
        Sudfor.getClass();
        UtilsBridge.isSpace("");
        log(3, "", objArr);
    }

    public static void dTag(String str, Object... objArr) {
        log(3, str, objArr);
    }

    public static void e(Object... objArr) {
        Sudfor.getClass();
        UtilsBridge.isSpace("");
        log(6, "", objArr);
    }

    public static void eTag(String str, Object... objArr) {
        log(6, str, objArr);
    }

    public static void file(Object obj) {
        Sudfor.getClass();
        UtilsBridge.isSpace("");
        log(19, "", obj);
    }

    public static b getConfig() {
        return Sudfor;
    }

    public static String getErrorInfo(Throwable th2) {
        if (th2 == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        for (Throwable cause = th2.getCause(); cause != null; cause = cause.getCause()) {
            cause.printStackTrace(printWriter);
        }
        printWriter.close();
        stringBuffer.append(stringWriter.toString());
        stringBuffer.append(f.LINE_SEPARATOR_UNIX + Log.getStackTraceString(th2));
        return stringBuffer.toString();
    }

    public static String getLogDirPath(Context context) {
        if (context == null) {
            return null;
        }
        File filesDir = (!UtilsBridge.isSDCardEnableByEnvironment() || context.getExternalFilesDir(null) == null) ? context.getFilesDir() : context.getExternalFilesDir(null);
        if (filesDir == null) {
            return null;
        }
        return filesDir.getAbsolutePath() + File.separator + "SudMGPLogs";
    }

    public static List<File> getLogFiles() {
        b bVar = Sudfor;
        String str = bVar.f43578Sudif;
        if (str == null) {
            str = bVar.f43577Suddo;
        }
        File file = new File(str);
        if (!file.exists()) {
            return new ArrayList();
        }
        File[] fileArrListFiles = file.listFiles(new g());
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fileArrListFiles);
        return arrayList;
    }

    public static void i(Object... objArr) {
        Sudfor.getClass();
        UtilsBridge.isSpace("");
        log(4, "", objArr);
    }

    public static void iTag(String str, Object... objArr) {
        log(4, str, objArr);
    }

    public static void json(Object obj) {
        Sudfor.getClass();
        UtilsBridge.isSpace("");
        log(35, "", obj);
    }

    public static void log(int i10, String str, Object... objArr) {
        e eVar;
        String str2;
        String strSubstring;
        if (!Sudint) {
            Suddo();
        }
        b bVar = Sudfor;
        bVar.getClass();
        int i11 = i10 & 15;
        int i12 = i10 & 240;
        if (bVar.Sudint || i12 == 16) {
            if (i11 >= 2 || i11 >= 2) {
                StackTraceElement[] stackTrace = new Throwable().getStackTrace();
                if (stackTrace == null || stackTrace.length == 0) {
                    eVar = new e(str, ": ", null);
                } else if (3 >= stackTrace.length) {
                    String strSuddo = Suddo(stackTrace[stackTrace.length - 1]);
                    if (UtilsBridge.isSpace(str)) {
                        int iIndexOf = strSuddo.indexOf(46);
                        if (iIndexOf != -1) {
                            strSuddo = strSuddo.substring(0, iIndexOf);
                        }
                    } else {
                        strSuddo = str;
                    }
                    eVar = new e(strSuddo, ": ", null);
                } else {
                    StackTraceElement stackTraceElement = stackTrace[3];
                    String strSuddo2 = Suddo(stackTraceElement);
                    if (UtilsBridge.isSpace(str)) {
                        int iIndexOf2 = strSuddo2.indexOf(46);
                        strSubstring = iIndexOf2 == -1 ? strSuddo2 : strSuddo2.substring(0, iIndexOf2);
                    } else {
                        strSubstring = str;
                    }
                    if (bVar.Sudnew) {
                        String string = new Formatter().format("%s, %s.%s(%s:%d)", Thread.currentThread().getName(), stackTraceElement.getClassName(), stackTraceElement.getMethodName(), strSuddo2, Integer.valueOf(stackTraceElement.getLineNumber())).toString();
                        eVar = new e(strSubstring, " [" + string + "]: ", new String[]{string});
                    } else {
                        eVar = new e(strSubstring, ": ", null);
                    }
                }
                String string2 = kotlinx.serialization.json.internal.b.NULL;
                if (objArr != null) {
                    if (objArr.length == 1) {
                        Object obj = objArr[0];
                        if (obj != null) {
                            string2 = i12 == 32 ? c.Suddo(32, obj) : i12 == 48 ? c.Suddo(48, obj) : Suddo(obj);
                        }
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        int length = objArr.length;
                        for (int i13 = 0; i13 < length; i13++) {
                            Object obj2 = objArr[i13];
                            sb2.append("args[");
                            sb2.append(i13);
                            sb2.append("] = ");
                            sb2.append(Suddo(obj2));
                            sb2.append(LINE_SEP);
                        }
                        string2 = sb2.toString();
                    }
                }
                if (string2.length() == 0) {
                    string2 = "log nothing";
                }
                b bVar2 = Sudfor;
                if (!bVar2.Sudint || i12 == 16 || i11 < 2) {
                    str2 = string2;
                } else {
                    String str3 = eVar.f43581Suddo;
                    String[] strArr = eVar.f43582Sudif;
                    StringBuilder sb3 = new StringBuilder();
                    if (bVar2.Sudtry) {
                        sb3.append(" ");
                        String str4 = LINE_SEP;
                        sb3.append(str4);
                        sb3.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                        sb3.append(str4);
                        if (strArr != null) {
                            for (String str5 : strArr) {
                                sb3.append("│ ");
                                sb3.append(str5);
                                sb3.append(LINE_SEP);
                            }
                            sb3.append("├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
                            sb3.append(LINE_SEP);
                        }
                        for (String str6 : string2.split(LINE_SEP)) {
                            sb3.append("│ ");
                            sb3.append(str6);
                            sb3.append(LINE_SEP);
                        }
                        sb3.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                    } else {
                        if (strArr != null) {
                            sb3.append(" ");
                            sb3.append(LINE_SEP);
                            for (String str7 : strArr) {
                                sb3.append(str7);
                                sb3.append(LINE_SEP);
                            }
                        }
                        sb3.append(string2);
                    }
                    String string3 = sb3.toString();
                    int length2 = string3.length();
                    boolean z10 = Sudfor.Sudtry;
                    int i14 = z10 ? (length2 - 113) / DecodeHandler.DecodeErrorException.CAUSE_BITMAP_RECYCLED : length2 / DecodeHandler.DecodeErrorException.CAUSE_BITMAP_RECYCLED;
                    if (i14 <= 0) {
                        str2 = string2;
                        Log.println(i11, str3, string3);
                    } else if (z10) {
                        Log.println(i11, str3, string3.substring(0, DecodeHandler.DecodeErrorException.CAUSE_BITMAP_RECYCLED) + LINE_SEP + "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                        int i15 = 1100;
                        int i16 = 1;
                        while (i16 < i14) {
                            StringBuilder sb4 = new StringBuilder(" ");
                            String str8 = LINE_SEP;
                            sb4.append(str8);
                            sb4.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                            sb4.append(str8);
                            sb4.append("│ ");
                            String str9 = string2;
                            int i17 = i15 + DecodeHandler.DecodeErrorException.CAUSE_BITMAP_RECYCLED;
                            sb4.append(string3.substring(i15, i17));
                            sb4.append(str8);
                            sb4.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                            Log.println(i11, str3, sb4.toString());
                            Sudfor.getClass();
                            i16++;
                            i15 = i17;
                            string2 = str9;
                        }
                        str2 = string2;
                        if (i15 != length2 - 113) {
                            StringBuilder sb5 = new StringBuilder(" ");
                            String str10 = LINE_SEP;
                            sb5.append(str10);
                            sb5.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                            sb5.append(str10);
                            sb5.append("│ ");
                            sb5.append(string3.substring(i15, length2));
                            Log.println(i11, str3, sb5.toString());
                            Sudfor.getClass();
                        }
                    } else {
                        str2 = string2;
                        Log.println(i11, str3, string3.substring(0, DecodeHandler.DecodeErrorException.CAUSE_BITMAP_RECYCLED));
                        int i18 = 1100;
                        int i19 = 1;
                        while (i19 < i14) {
                            StringBuilder sb6 = new StringBuilder(" ");
                            sb6.append(LINE_SEP);
                            int i20 = i18 + DecodeHandler.DecodeErrorException.CAUSE_BITMAP_RECYCLED;
                            sb6.append(string3.substring(i18, i20));
                            Log.println(i11, str3, sb6.toString());
                            Sudfor.getClass();
                            i19++;
                            i18 = i20;
                        }
                        if (i18 != length2) {
                            Log.println(i11, str3, " " + LINE_SEP + string3.substring(i18, length2));
                            Sudfor.getClass();
                        }
                    }
                }
                Sudfor.getClass();
                if (i12 != 16 || i11 < 2) {
                    return;
                }
                Thread threadCurrentThread = Thread.currentThread();
                Sudbyte.execute(new d(i11, eVar, str2, threadCurrentThread.getId(), threadCurrentThread.getName()));
            }
        }
    }

    public static void v(Object... objArr) {
        Sudfor.getClass();
        UtilsBridge.isSpace("");
        log(2, "", objArr);
    }

    public static void vTag(String str, Object... objArr) {
        log(2, str, objArr);
    }

    public static void w(Object... objArr) {
        Sudfor.getClass();
        UtilsBridge.isSpace("");
        log(5, "", objArr);
    }

    public static void wTag(String str, Object... objArr) {
        log(5, str, objArr);
    }

    public static void xml(String str) {
        Sudfor.getClass();
        UtilsBridge.isSpace("");
        log(51, "", str);
    }

    public static void file(int i10, Object obj) {
        Sudfor.getClass();
        UtilsBridge.isSpace("");
        log(i10 | 16, "", obj);
    }

    public static void json(int i10, Object obj) {
        Sudfor.getClass();
        UtilsBridge.isSpace("");
        log(i10 | 32, "", obj);
    }

    public static void xml(int i10, String str) {
        Sudfor.getClass();
        UtilsBridge.isSpace("");
        log(i10 | 48, "", str);
    }

    public static void file(String str, Object obj) {
        log(19, str, obj);
    }

    public static void json(String str, Object obj) {
        log(35, str, obj);
    }

    public static void xml(String str, String str2) {
        log(51, str, str2);
    }

    public static void file(int i10, String str, Object obj) {
        log(i10 | 16, str, obj);
    }

    public static void json(int i10, String str, Object obj) {
        log(i10 | 32, str, obj);
    }

    public static void xml(int i10, String str, String str2) {
        log(i10 | 48, str, str2);
    }

    public static String Suddo(Object obj) {
        String string;
        if (obj == null) {
            return kotlinx.serialization.json.internal.b.NULL;
        }
        ArrayMap arrayMap = Sudcase;
        if (!arrayMap.isEmpty()) {
            Class<?> cls = obj.getClass();
            if (cls.isAnonymousClass() || cls.isSynthetic()) {
                Type[] genericInterfaces = cls.getGenericInterfaces();
                if (genericInterfaces.length == 1) {
                    Type rawType = genericInterfaces[0];
                    while (rawType instanceof ParameterizedType) {
                        rawType = ((ParameterizedType) rawType).getRawType();
                    }
                    string = rawType.toString();
                } else {
                    Type genericSuperclass = cls.getGenericSuperclass();
                    while (genericSuperclass instanceof ParameterizedType) {
                        genericSuperclass = ((ParameterizedType) genericSuperclass).getRawType();
                    }
                    string = genericSuperclass.toString();
                }
                if (string.startsWith("class ")) {
                    string = string.substring(6);
                } else if (string.startsWith("interface ")) {
                    string = string.substring(10);
                }
                try {
                    cls = Class.forName(string);
                } catch (ClassNotFoundException e10) {
                    e10.printStackTrace();
                }
            }
            if (arrayMap.get(cls) != null) {
                throw new ClassCastException();
            }
        }
        return c.Suddo(-1, obj);
    }

    public static boolean Suddo(String str, String str2) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        boolean zCreateNewFile = false;
        if (!UtilsBridge.createOrExistsDir(file.getParentFile())) {
            return false;
        }
        try {
            Suddo(str);
            Sudif(str, str2);
            zCreateNewFile = file.createNewFile();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        if (zCreateNewFile) {
            b bVar = Sudfor;
            bVar.f43576Sudchar.addFirst("Date of Log", str2);
            Suddo(str, bVar.f43576Sudchar.toString(), true);
        }
        return zCreateNewFile;
    }

    public static void Suddo(String str) {
        File[] fileArrListFiles;
        int i10 = Sudfor.Sudlong;
        if (i10 >= 1 && (fileArrListFiles = new File(str).getParentFile().listFiles(new qo.f())) != null && fileArrListFiles.length > 0 && fileArrListFiles.length >= i10) {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                arrayList.add(file);
            }
            Collections.sort(arrayList, new h());
            int size = arrayList.size() - i10;
            for (int i11 = 0; i11 < size; i11++) {
                Sudbyte.execute(new i((File) arrayList.get(i11)));
            }
        }
    }

    public static void Suddo(String str, String str2, boolean z10) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArrDoFinal;
        if (Sudfor.Sudelse) {
            if (z10) {
                HashMap map = h.d.f25391Suddo;
                KeyGenerator keyGenerator = KeyGenerator.getInstance(BouncyCastleKeyManagementRepository.AES);
                keyGenerator.init(256);
                byte[] encoded = keyGenerator.generateKey().getEncoded();
                h.b bVar = new h.b();
                bVar.f25389Suddo = encoded;
                h.d.f25391Suddo.put(str, bVar);
                int length = encoded.length;
                byte[] bArr = new byte[length];
                for (int i10 = 0; i10 < length; i10++) {
                    byte b10 = encoded[i10];
                    bArr[i10] = b10;
                    bArr[i10] = (byte) (b10 ^ 2);
                }
                String strSuddo = h.a.Suddo(bArr);
                SharedPreferences.Editor editorEdit = g.a.Suddo().f24922Suddo.edit();
                editorEdit.putString("key_aes_key_prefix_" + str, strSuddo);
                editorEdit.commit();
                PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(h.a.Suddo("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA84624QluMte2OQf27WRmq4q3nVjVCQX0o+2lZm3ktKHG2PZf5AjxjZiCuNjqfWSo1gJDsyJZC4FSubhhjDSXrPcJRKS6lXt5DKuhABWWqgkUhcJX3/loigHG4Abyi/+b0NkKPaqTbJ64j9jylyXvO6fj1TMmOw+5zJ/6rV0FMVHosyTUX0zTCt6T5OooGiSt+wCvxlj1IT6vqJ4k8EyM6zYhPzQMK7xZniUyYfdl4OeS9NMT1wW62scuEQ5y2VVeHxFSeauGw9CaQLMIjZl2yj87N8gEtsRj5+hQWmG2kEQOZMv9jRwLGpsH0JoBdJwiThf0fYdB3T1jtgL5eyUnewIDAQAB")));
                if (encoded.length == 0) {
                    bArrDoFinal = null;
                } else {
                    Cipher cipher = Cipher.getInstance("RSA/None/PKCS1Padding");
                    cipher.init(1, publicKeyGeneratePublic);
                    bArrDoFinal = cipher.doFinal(encoded);
                }
                String str3 = h.a.Suddo(bArrDoFinal) + LINE_SEP;
                Sudfor.getClass();
                UtilsBridge.writeFileFromString(str, str3, true);
            }
            str2 = h.d.Suddo(str, str2) + LINE_SEP;
        }
        Sudfor.getClass();
        UtilsBridge.writeFileFromString(str, str2, true);
    }

    public static void Suddo() {
        b config;
        Application app2 = Utils.getApp();
        if (app2 == null || (config = getConfig()) == null) {
            return;
        }
        config.Sudint = false;
        config.Sudbyte = 5;
        config.Sudnew = false;
        config.Sudtry = false;
        String logDirPath = getLogDirPath(app2);
        if (UtilsBridge.isSpace(logDirPath)) {
            config.f43578Sudif = null;
        } else {
            String str = f46101Sudif;
            if (!logDirPath.endsWith(str)) {
                logDirPath = logDirPath + str;
            }
            config.f43578Sudif = logDirPath;
        }
        if (UtilsBridge.isSpace("SudMGP")) {
            config.Sudfor = "util";
        } else {
            config.Sudfor = "SudMGP";
        }
        config.Sudgoto = 20971520L;
        config.Sudlong = 4;
        Sudint = true;
    }
}
