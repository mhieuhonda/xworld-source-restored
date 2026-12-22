package o1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.e0;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static ColorStateList getColorStateList(@NonNull Context context, int i10) {
        return ContextCompat.getColorStateList(context, i10);
    }

    public static Drawable getDrawable(@NonNull Context context, int i10) {
        return e0.get().getDrawable(context, i10);
    }
}
