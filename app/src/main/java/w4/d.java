package w4;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    @NonNull
    public static c create(@NonNull Resources resources, Bitmap bitmap) {
        return new b(resources, bitmap);
    }

    @NonNull
    public static c create(@NonNull Resources resources, @NonNull String str) {
        c cVarCreate = create(resources, BitmapFactory.decodeFile(str));
        if (cVarCreate.getBitmap() == null) {
            Log.w("RoundedBitmapDrawableFa", "RoundedBitmapDrawable cannot decode " + str);
        }
        return cVarCreate;
    }

    @NonNull
    public static c create(@NonNull Resources resources, @NonNull InputStream inputStream) {
        c cVarCreate = create(resources, BitmapFactory.decodeStream(inputStream));
        if (cVarCreate.getBitmap() == null) {
            Log.w("RoundedBitmapDrawableFa", "RoundedBitmapDrawable cannot decode " + inputStream);
        }
        return cVarCreate;
    }
}
