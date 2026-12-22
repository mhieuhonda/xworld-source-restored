package pro.xworld.app.webview.cacheload;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import com.facebook.share.internal.ShareConstants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile b f43008e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AssetManager f43010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CopyOnWriteArraySet f43011c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f43009a = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f43012d = false;

    public static b getInstance() {
        if (f43008e == null) {
            synchronized (b.class) {
                try {
                    if (f43008e == null) {
                        f43008e = new b();
                    }
                } finally {
                }
            }
        }
        return f43008e;
    }

    public final void b(String str) {
        if (TextUtils.isEmpty(this.f43009a)) {
            return;
        }
        String str2 = this.f43009a + File.separator;
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf >= 0) {
            str = str.substring(iIndexOf + str2.length());
        }
        this.f43011c.add(str);
    }

    public final String c(String str) {
        if (!str.endsWith(".css")) {
            return "";
        }
        String strSubstring = str.substring(str.lastIndexOf("/") + 1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(r7.e.DEFAULT_BUILD_METHOD);
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append("static");
        sb2.append(str2);
        sb2.append("css");
        sb2.append(str2);
        sb2.append(strSubstring);
        return sb2.toString();
    }

    public void clear() {
        this.f43012d = true;
        CopyOnWriteArraySet copyOnWriteArraySet = this.f43011c;
        if (copyOnWriteArraySet == null || copyOnWriteArraySet.size() <= 0) {
            return;
        }
        this.f43011c.clear();
    }

    public final String d(String str) {
        if (TextUtils.isEmpty(this.f43009a)) {
            return "";
        }
        String strG = g(str);
        if (!TextUtils.isEmpty(strG)) {
            return this.f43009a + File.separator + strG;
        }
        String strC = c(str);
        if (!TextUtils.isEmpty(strC)) {
            return this.f43009a + File.separator + strC;
        }
        String strE = e(str);
        if (!TextUtils.isEmpty(strE)) {
            return this.f43009a + File.separator + strE;
        }
        String strF = f(str);
        if (TextUtils.isEmpty(strF)) {
            return "";
        }
        return this.f43009a + File.separator + strF;
    }

    public final String e(String str) {
        if (!str.endsWith(".png") && !str.endsWith(".jpg")) {
            return "";
        }
        String strSubstring = str.substring(str.lastIndexOf("/") + 1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(r7.e.DEFAULT_BUILD_METHOD);
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append("static");
        sb2.append(str2);
        sb2.append(ShareConstants.WEB_DIALOG_PARAM_MEDIA);
        sb2.append(str2);
        sb2.append(strSubstring);
        return sb2.toString();
    }

    public final String f(String str) {
        if (!str.endsWith(".js")) {
            return "";
        }
        if (str.contains("/pages/")) {
            String strSubstring = str.substring(str.lastIndexOf("/pages/") + 1);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(r7.e.DEFAULT_BUILD_METHOD);
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append("static");
            sb2.append(str2);
            sb2.append("chunks");
            sb2.append(str2);
            sb2.append(strSubstring);
            return sb2.toString();
        }
        String strSubstring2 = str.substring(str.lastIndexOf("/") + 1);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(r7.e.DEFAULT_BUILD_METHOD);
        String str3 = File.separator;
        sb3.append(str3);
        sb3.append("static");
        sb3.append(str3);
        sb3.append("chunks");
        sb3.append(str3);
        sb3.append(strSubstring2);
        return sb3.toString();
    }

    public final String g(String str) {
        if (str.endsWith("fixHtmlFontSize.js")) {
            return "public" + File.separator + "fixHtmlFontSize.js";
        }
        if (!str.endsWith("sensorsdata-sat.es6.min.js")) {
            return "";
        }
        return "public" + File.separator + "sensorsdata-sat.es6.min.js";
    }

    public InputStream getResByUrl(String str) {
        if (TextUtils.isEmpty(this.f43009a)) {
            return null;
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.f43011c;
        if (copyOnWriteArraySet == null || copyOnWriteArraySet.isEmpty()) {
            return h(d(str));
        }
        String strI = i(str);
        if (TextUtils.isEmpty(strI)) {
            return null;
        }
        for (String str2 : this.f43011c) {
            if (strI.endsWith(str2)) {
                return h(this.f43009a + File.separator + str2);
            }
        }
        return null;
    }

    public final InputStream h(String str) {
        if (this.f43010b == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return this.f43010b.open(str);
        } catch (IOException unused) {
            return null;
        }
    }

    public final String i(String str) {
        String path = "";
        try {
            path = new URL(str).getPath();
            if (path.startsWith("/") && path.length() != 1) {
                return path.substring(1);
            }
            return path;
        } catch (MalformedURLException e10) {
            e10.printStackTrace();
            return path;
        }
    }

    public b init(Context context) {
        this.f43010b = context.getApplicationContext().getAssets();
        this.f43011c = new CopyOnWriteArraySet();
        this.f43012d = false;
        return this;
    }

    public b initData() {
        if (this.f43011c == null) {
            this.f43011c = new CopyOnWriteArraySet();
        }
        if (this.f43011c.size() == 0) {
            new Thread(new Runnable() { // from class: pro.xworld.app.webview.cacheload.a
                @Override // java.lang.Runnable
                public final void run() {
                    b bVar = this.f43007a;
                    bVar.j(bVar.f43009a);
                }
            }).start();
        }
        return this;
    }

    public final void j(String str) {
        if (TextUtils.isEmpty(str) || this.f43010b == null) {
            return;
        }
        try {
            LinkedList linkedList = new LinkedList();
            for (String str2 : this.f43010b.list(str)) {
                String str3 = str + File.separator + str2;
                if (this.f43010b.list(str3).length == 0) {
                    b(str3);
                } else {
                    linkedList.add(str3);
                }
            }
            while (!linkedList.isEmpty() && !this.f43012d) {
                String str4 = (String) linkedList.removeFirst();
                String[] list = this.f43010b.list(str4);
                if (list.length == 0) {
                    b(str4);
                } else {
                    for (String str5 : list) {
                        AssetManager assetManager = this.f43010b;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str4);
                        String str6 = File.separator;
                        sb2.append(str6);
                        sb2.append(str5);
                        if (assetManager.list(sb2.toString()).length == 0) {
                            b(str4 + str6 + str5);
                        } else {
                            linkedList.add(str4 + str6 + str5);
                        }
                    }
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public b setDir(String str) {
        this.f43009a = str;
        return this;
    }
}
