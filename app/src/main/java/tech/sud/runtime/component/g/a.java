package tech.sud.runtime.component.g;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Typeface;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f46319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Canvas f46320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f46321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f46322d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f46323e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f46324f = 1024;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HashMap<String, Typeface> f46325g = new HashMap<>();

    public a(AssetManager assetManager) {
        this.f46319a = assetManager;
    }

    public Typeface a(String str) {
        if (this.f46325g.containsKey(str)) {
            return this.f46325g.get(str);
        }
        try {
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (str.startsWith("/") && new File(str).exists()) {
            Typeface typefaceCreateFromFile = Typeface.createFromFile(str);
            tech.sud.runtime.component.h.f.c("TextBitmap", "font: ".concat(str));
            this.f46325g.put(str, typefaceCreateFromFile);
            return typefaceCreateFromFile;
        }
        if (str.contains("/") && a(this.f46319a, str)) {
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.f46319a, str);
            this.f46325g.put(str, typefaceCreateFromAsset);
            return typefaceCreateFromAsset;
        }
        return Typeface.create(str, 0);
    }

    public int b() {
        return this.f46324f;
    }

    public Bitmap c() {
        return this.f46321c;
    }

    public String b(String str) {
        try {
            if (!str.startsWith("/")) {
                if (a(this.f46319a, str)) {
                    return b.a(this.f46319a.open(str)).a();
                }
                return null;
            }
            File file = new File(str);
            if (file.exists()) {
                return b.a(new FileInputStream(file)).a();
            }
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public void a() {
        this.f46325g.clear();
    }

    public void a(int i10) {
        this.f46324f = i10;
    }

    public Canvas a(int i10, int i11) {
        boolean z10;
        int i12 = this.f46322d;
        if (i10 > i12 || i11 > this.f46323e || this.f46321c == null) {
            if (i10 > i12) {
                this.f46322d = i10;
            }
            if (i11 > this.f46323e) {
                this.f46323e = i11;
            }
            Bitmap bitmap = this.f46321c;
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.f46321c = Bitmap.createBitmap(this.f46322d, this.f46323e, Bitmap.Config.ARGB_8888);
            z10 = true;
        } else {
            z10 = false;
        }
        Canvas canvas = this.f46320b;
        if (canvas == null) {
            this.f46320b = new Canvas(this.f46321c);
        } else if (z10) {
            canvas.setBitmap(this.f46321c);
        }
        return this.f46320b;
    }

    private static boolean a(AssetManager assetManager, String str) {
        try {
            int iLastIndexOf = str.lastIndexOf("/");
            String strSubstring = str.substring(0, iLastIndexOf);
            String strSubstring2 = str.substring(iLastIndexOf + 1);
            String[] list = assetManager.list(strSubstring);
            for (String str2 : list) {
                if (str2.equals(strSubstring2)) {
                    return true;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return false;
    }
}
