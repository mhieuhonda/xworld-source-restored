package pro.xworld.app.webview.cacheload;

import android.text.TextUtils;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashSet;
import pro.xworld.app.net.bean.rich.RichContent;

/* JADX INFO: loaded from: classes8.dex */
public class ExtensionCacheConfig {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashSet f43003c = new HashSet<String>() { // from class: pro.xworld.app.webview.cacheload.ExtensionCacheConfig.1
        {
            add(TJAdUnitConstants.String.HTML);
            add("htm");
            add("js");
            add("ico");
            add("css");
            add("png");
            add("jpg");
            add("jpeg");
            add(RichContent.RICH_TYPE_GIF);
            add("bmp");
            add("ttf");
            add("woff");
            add("woff2");
            add("otf");
            add("eot");
            add("svg");
            add("xml");
            add("swf");
            add("txt");
            add("text");
            add("conf");
            add("webp");
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashSet f43004d = new HashSet<String>() { // from class: pro.xworld.app.webview.cacheload.ExtensionCacheConfig.2
        {
            add("mp4");
            add("mp3");
            add("ogg");
            add("avi");
            add("wmv");
            add("flv");
            add("rmvb");
            add("3gp");
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f43005a = new HashSet(f43003c);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f43006b = new HashSet(f43004d);

    public static void a(HashSet hashSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        hashSet.add(str.replace(v8.a.JWT_DELIMITER, "").toLowerCase().trim());
    }

    public static void addGlobalExtension(String str) {
        a(f43003c, str);
    }

    public static void c(HashSet hashSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        hashSet.remove(str.replace(v8.a.JWT_DELIMITER, "").toLowerCase().trim());
    }

    public static void removeGlobalExtension(String str) {
        c(f43003c, str);
    }

    public ExtensionCacheConfig addExtension(String str) {
        a(this.f43005a, str);
        return this;
    }

    public final void b() {
        this.f43005a.clear();
    }

    public boolean canCache(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strTrim = str.toLowerCase().trim();
        if (f43003c.contains(strTrim)) {
            return true;
        }
        return this.f43005a.contains(strTrim);
    }

    public void clearAll() {
        b();
    }

    public boolean isHtml(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase().contains(TJAdUnitConstants.String.HTML) || str.toLowerCase().contains("htm");
    }

    public boolean isMedia(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (f43004d.contains(str)) {
            return true;
        }
        return this.f43006b.contains(str.toLowerCase().trim());
    }

    public ExtensionCacheConfig removeExtension(String str) {
        c(this.f43005a, str);
        return this;
    }
}
