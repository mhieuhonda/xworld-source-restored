package b7;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import c7.h;
import com.airbnb.lottie.utils.g;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AssetManager f16135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.airbnb.lottie.a f16136e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f16132a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f16133b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f16134c = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16137f = ".ttf";

    public a(Drawable.Callback callback, com.airbnb.lottie.a aVar) {
        this.f16136e = aVar;
        if (callback instanceof View) {
            this.f16135d = ((View) callback).getContext().getAssets();
        } else {
            g.warning("LottieDrawable must be inside of a view for images to work.");
            this.f16135d = null;
        }
    }

    public final Typeface a(c7.b bVar) {
        Typeface typefaceCreateFromAsset;
        String family = bVar.getFamily();
        Typeface typeface = (Typeface) this.f16134c.get(family);
        if (typeface != null) {
            return typeface;
        }
        String style = bVar.getStyle();
        String name = bVar.getName();
        com.airbnb.lottie.a aVar = this.f16136e;
        if (aVar != null) {
            typefaceCreateFromAsset = aVar.fetchFont(family, style, name);
            if (typefaceCreateFromAsset == null) {
                typefaceCreateFromAsset = this.f16136e.fetchFont(family);
            }
        } else {
            typefaceCreateFromAsset = null;
        }
        com.airbnb.lottie.a aVar2 = this.f16136e;
        if (aVar2 != null && typefaceCreateFromAsset == null) {
            String fontPath = aVar2.getFontPath(family, style, name);
            if (fontPath == null) {
                fontPath = this.f16136e.getFontPath(family);
            }
            if (fontPath != null) {
                typefaceCreateFromAsset = Typeface.createFromAsset(this.f16135d, fontPath);
            }
        }
        if (bVar.getTypeface() != null) {
            return bVar.getTypeface();
        }
        if (typefaceCreateFromAsset == null) {
            typefaceCreateFromAsset = Typeface.createFromAsset(this.f16135d, "fonts/" + family + this.f16137f);
        }
        this.f16134c.put(family, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    public final Typeface b(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i10 = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i10 ? typeface : Typeface.create(typeface, i10);
    }

    public Typeface getTypeface(c7.b bVar) {
        this.f16132a.set(bVar.getFamily(), bVar.getStyle());
        Typeface typeface = (Typeface) this.f16133b.get(this.f16132a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceB = b(a(bVar), bVar.getStyle());
        this.f16133b.put(this.f16132a, typefaceB);
        return typefaceB;
    }

    public void setDefaultFontFileExtension(String str) {
        this.f16137f = str;
    }

    public void setDelegate(com.airbnb.lottie.a aVar) {
        this.f16136e = aVar;
    }
}
