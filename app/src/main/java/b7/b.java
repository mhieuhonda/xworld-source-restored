package b7;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.airbnb.lottie.utils.g;
import com.airbnb.lottie.utils.o;
import com.airbnb.lottie.w0;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f16138d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f16141c;

    public b(Drawable.Callback callback, String str, com.airbnb.lottie.b bVar, Map<String, w0> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f16140b = str;
        } else {
            this.f16140b = str + '/';
        }
        this.f16141c = map;
        setDelegate(bVar);
        if (callback instanceof View) {
            this.f16139a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f16139a = null;
        }
    }

    public final Bitmap a(String str, Bitmap bitmap) {
        synchronized (f16138d) {
            ((w0) this.f16141c.get(str)).setBitmap(bitmap);
        }
        return bitmap;
    }

    public Bitmap bitmapForId(String str) {
        w0 w0Var = (w0) this.f16141c.get(str);
        if (w0Var == null) {
            return null;
        }
        Bitmap bitmap = w0Var.getBitmap();
        if (bitmap != null) {
            return bitmap;
        }
        Context context = this.f16139a;
        if (context == null) {
            return null;
        }
        String fileName = w0Var.getFileName();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (fileName.startsWith("data:") && fileName.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(fileName.substring(fileName.indexOf(44) + 1), 0);
                try {
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                    if (bitmapDecodeByteArray != null) {
                        return a(str, o.resizeBitmapIfNeeded(bitmapDecodeByteArray, w0Var.getWidth(), w0Var.getHeight()));
                    }
                    g.warning("Decoded image `" + str + "` is null.");
                    return null;
                } catch (IllegalArgumentException e10) {
                    g.warning("Unable to decode image `" + str + "`.", e10);
                    return null;
                }
            } catch (IllegalArgumentException e11) {
                g.warning("data URL did not have correct base64 format.", e11);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f16140b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.f16140b + fileName), null, options);
                if (bitmapDecodeStream != null) {
                    return a(str, o.resizeBitmapIfNeeded(bitmapDecodeStream, w0Var.getWidth(), w0Var.getHeight()));
                }
                g.warning("Decoded image `" + str + "` is null.");
                return null;
            } catch (IllegalArgumentException e12) {
                g.warning("Unable to decode image `" + str + "`.", e12);
                return null;
            }
        } catch (IOException e13) {
            g.warning("Unable to open asset.", e13);
            return null;
        }
    }

    public w0 getImageAssetById(String str) {
        return (w0) this.f16141c.get(str);
    }

    public boolean hasSameContext(Context context) {
        if (context == null) {
            return this.f16139a == null;
        }
        if (this.f16139a instanceof Application) {
            context = context.getApplicationContext();
        }
        return context == this.f16139a;
    }

    public Bitmap updateBitmap(String str, Bitmap bitmap) {
        if (bitmap != null) {
            Bitmap bitmap2 = ((w0) this.f16141c.get(str)).getBitmap();
            a(str, bitmap);
            return bitmap2;
        }
        w0 w0Var = (w0) this.f16141c.get(str);
        Bitmap bitmap3 = w0Var.getBitmap();
        w0Var.setBitmap(null);
        return bitmap3;
    }

    public void setDelegate(com.airbnb.lottie.b bVar) {
    }
}
