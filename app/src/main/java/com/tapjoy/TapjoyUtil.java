package com.tapjoy;

import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.StatFs;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.common.base.Ascii;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.internal.w1;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import javax.xml.parsers.DocumentBuilderFactory;
import org.bouncycastle.pqc.crypto.xmss.n;
import org.json.JSONObject;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import v8.a;

/* JADX INFO: loaded from: classes6.dex */
public class TapjoyUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f22304a = new AtomicInteger(1);

    public static String SHA1(String str) {
        return a("SHA-1", str);
    }

    public static String SHA256(String str) {
        return a(n.SHA_256, str);
    }

    public static String a(String str, String str2) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(str2.getBytes("iso-8859-1"), 0, str2.length());
        return convertToHex(messageDigest.digest());
    }

    public static Document buildDocument(String str) {
        try {
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            return documentBuilderFactoryNewInstance.newDocumentBuilder().parse(new ByteArrayInputStream(str.getBytes("UTF-8")));
        } catch (Exception e10) {
            StringBuilder sbA = w1.a("buildDocument exception: ");
            sbA.append(e10.toString());
            TapjoyLog.e("TapjoyUtil", sbA.toString());
            return null;
        }
    }

    public static String convertToHex(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < bArr.length; i10++) {
            int i11 = (bArr[i10] >>> 4) & 15;
            int i12 = 0;
            while (true) {
                if (i11 < 0 || i11 > 9) {
                    stringBuffer.append((char) (i11 + 87));
                } else {
                    stringBuffer.append((char) (i11 + 48));
                }
                i11 = bArr[i10] & Ascii.SI;
                int i13 = i12 + 1;
                if (i12 >= 1) {
                    break;
                }
                i12 = i13;
            }
        }
        return stringBuffer.toString();
    }

    public static String convertURLParams(Map<String, String> map, boolean z10) {
        String string = "";
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (string.length() > 0) {
                string = string + "&";
            }
            if (z10) {
                StringBuilder sbA = w1.a(string);
                sbA.append(Uri.encode(entry.getKey()));
                sbA.append("=");
                sbA.append(Uri.encode(entry.getValue()));
                string = sbA.toString();
            } else {
                StringBuilder sbA2 = w1.a(string);
                sbA2.append(entry.getKey());
                sbA2.append("=");
                sbA2.append(entry.getValue());
                string = sbA2.toString();
            }
        }
        return string;
    }

    public static Bitmap createBitmapFromView(View view) {
        Bitmap bitmapCreateBitmap = null;
        if (view != null && view.getLayoutParams().width > 0 && view.getLayoutParams().height > 0) {
            try {
                bitmapCreateBitmap = Bitmap.createBitmap(view.getLayoutParams().width, view.getLayoutParams().height, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                view.draw(canvas);
                return bitmapCreateBitmap;
            } catch (Exception e10) {
                StringBuilder sbA = w1.a("error creating bitmap: ");
                sbA.append(e10.toString());
                TapjoyLog.d("TapjoyUtil", sbA.toString());
            }
        }
        return bitmapCreateBitmap;
    }

    public static void deleteFileOrDirectory(File file) {
        File[] fileArrListFiles;
        if (file == null) {
            return;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                deleteFileOrDirectory(file2);
            }
        }
        TapjoyLog.d("TapjoyUtil", "****************************************");
        TapjoyLog.d("TapjoyUtil", "deleteFileOrDirectory: " + file.getAbsolutePath());
        TapjoyLog.d("TapjoyUtil", "****************************************");
        file.delete();
    }

    public static String determineMimeType(String str) {
        if (str.endsWith(a.JWT_DELIMITER)) {
            str = str.substring(0, str.length() - 1);
        }
        String strSubstring = str.lastIndexOf(46) != -1 ? str.substring(str.lastIndexOf(46) + 1) : "";
        return strSubstring.equals("css") ? "text/css" : strSubstring.equals("js") ? "text/javascript" : strSubstring.equals(TJAdUnitConstants.String.HTML) ? "text/html" : "application/octet-stream";
    }

    public static long fileOrDirectorySize(File file) {
        long length = 0;
        for (File file2 : file.listFiles()) {
            length = (file2.isFile() ? file2.length() : fileOrDirectorySize(file2)) + length;
        }
        return length;
    }

    public static int generateViewId() {
        AtomicInteger atomicInteger;
        int i10;
        int i11;
        do {
            atomicInteger = f22304a;
            i10 = atomicInteger.get();
            i11 = i10 + 1;
            if (i11 > 16777215) {
                i11 = 1;
            }
        } while (!atomicInteger.compareAndSet(i10, i11));
        return i10;
    }

    public static Long getAvailableDiskSpace() {
        return Long.valueOf(new StatFs(Environment.getDataDirectory().getPath()).getFreeBytes() / 1000000);
    }

    public static String getFileContents(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = false;
        while (!z10) {
            String line = bufferedReader.readLine();
            boolean z11 = line == null;
            if (line != null) {
                sb2.append(line);
            }
            z10 = z11;
        }
        bufferedReader.close();
        fileInputStream.close();
        return sb2.toString();
    }

    public static String getNodeTrimValue(NodeList nodeList) {
        Element element = (Element) nodeList.item(0);
        if (element != null) {
            NodeList childNodes = element.getChildNodes();
            int length = childNodes.getLength();
            String string = "";
            for (int i10 = 0; i10 < length; i10++) {
                Node nodeItem = childNodes.item(i10);
                if (nodeItem != null) {
                    StringBuilder sbA = w1.a(string);
                    sbA.append(nodeItem.getNodeValue());
                    string = sbA.toString();
                }
            }
            if (string != null && !string.equals("")) {
                return string.trim();
            }
        }
        return null;
    }

    public static String getRedirectDomain(String str) {
        return str != null ? str.substring(str.indexOf("//") + 2, str.lastIndexOf("/")) : "";
    }

    public static Float getScreenBrightness(Context context) {
        try {
            return Float.valueOf(new BigDecimal(Settings.System.getInt(context.getContentResolver(), "screen_brightness") / 255.0f).setScale(2, 4).floatValue());
        } catch (Settings.SettingNotFoundException e10) {
            TapjoyLog.e("TapjoyUtil", e10.getLocalizedMessage());
            return null;
        }
    }

    public static String getTheme(Context context) {
        return ((UiModeManager) context.getSystemService("uimode")).getNightMode() == 2 ? TapjoyConstants.TJC_THEME_DARK : TapjoyConstants.TJC_THEME_LIGHT;
    }

    public static Long getTotalDiskSpace() {
        return Long.valueOf(new StatFs(Environment.getDataDirectory().getPath()).getTotalBytes() / 1000000);
    }

    public static Float getVolume(Context context) {
        if (context == null) {
            return null;
        }
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            return Float.valueOf(new BigDecimal(audioManager.getStreamVolume(3) / audioManager.getStreamMaxVolume(3)).setScale(2, 4).floatValue());
        } catch (Exception unused) {
            TapjoyLog.e("TapjoyUtil", "Unable to fetch volume");
            return null;
        }
    }

    public static Map<String, String> jsonToStringMap(JSONObject jSONObject) {
        return jSONObject != JSONObject.NULL ? toStringMap(jSONObject) : new HashMap();
    }

    public static void runOnMainThread(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    public static void safePut(Map<String, String> map, String str, String str2, boolean z10) {
        if (str == null || str.length() <= 0 || str2 == null || str2.length() <= 0) {
            return;
        }
        if (z10) {
            map.put(Uri.encode(str), Uri.encode(str2));
        } else {
            map.put(str, str2);
        }
    }

    public static View scaleDisplayAd(View view, int i10) {
        int i11 = view.getLayoutParams().width;
        int i12 = view.getLayoutParams().height;
        TapjoyLog.d("TapjoyUtil", "wxh: " + i11 + "x" + i12);
        if (i11 > i10) {
            int iIntValue = Double.valueOf((((double) i10) / ((double) i11)) * 100.0d).intValue();
            WebView webView = (WebView) view;
            webView.getSettings().setSupportZoom(true);
            webView.setPadding(0, 0, 0, 0);
            webView.setVerticalScrollBarEnabled(false);
            webView.setHorizontalScrollBarEnabled(false);
            webView.setInitialScale(iIntValue);
            view.setLayoutParams(new ViewGroup.LayoutParams(i10, (i12 * i10) / i11));
        }
        return view;
    }

    public static Map<String, String> toStringMap(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.get(next).toString());
        }
        return map;
    }

    public static void writeFileToDevice(BufferedInputStream bufferedInputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i10 = bufferedInputStream.read(bArr);
            if (i10 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i10);
            }
        }
    }

    public static void safePut(Map<String, String> map, String str, Number number) {
        if (str == null || str.length() <= 0 || number == null) {
            return;
        }
        map.put(str, number.toString());
    }

    public static Map<String, String> convertURLParams(String str, boolean z10) {
        HashMap map = new HashMap();
        boolean z11 = false;
        String strDecode = "";
        String str2 = strDecode;
        for (int i10 = 0; i10 < str.length() && i10 != -1; i10++) {
            char cCharAt = str.charAt(i10);
            if (z11) {
                if (z11) {
                    if (cCharAt == '&') {
                        if (z10) {
                            strDecode = Uri.decode(strDecode);
                        }
                        map.put(str2, strDecode);
                        z11 = false;
                        strDecode = "";
                    } else {
                        strDecode = strDecode + cCharAt;
                    }
                }
            } else if (cCharAt == '=') {
                if (z10) {
                    strDecode = Uri.decode(strDecode);
                }
                str2 = strDecode;
                z11 = true;
                strDecode = "";
            } else {
                strDecode = strDecode + cCharAt;
            }
        }
        if (z11 && strDecode.length() > 0) {
            if (z10) {
                strDecode = Uri.decode(strDecode);
            }
            map.put(str2, strDecode);
        }
        return map;
    }
}
