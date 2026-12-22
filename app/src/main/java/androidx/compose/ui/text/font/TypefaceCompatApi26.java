package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.compose.ui.text.font.a0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class TypefaceCompatApi26 {

    @NotNull
    public static final TypefaceCompatApi26 INSTANCE = new TypefaceCompatApi26();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ThreadLocal f10401a = new ThreadLocal();

    public final String a(a0.e eVar, Context context) {
        final o4.e eVarDensity = o4.a.Density(context);
        return q4.a.fastJoinToString$default(eVar.getSettings(), null, null, null, 0, null, new Function1<a0.a, CharSequence>() { // from class: androidx.compose.ui.text.font.TypefaceCompatApi26$toAndroidString$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final CharSequence invoke(@NotNull a0.a aVar) {
                return '\'' + aVar.getAxisName() + "' " + aVar.toVariationValue(eVarDensity);
            }
        }, 31, null);
    }

    public final Typeface setFontVariationSettings(Typeface typeface, @NotNull a0.e eVar, @NotNull Context context) {
        if (typeface == null) {
            return null;
        }
        if (eVar.getSettings().isEmpty()) {
            return typeface;
        }
        Paint paint = (Paint) f10401a.get();
        if (paint == null) {
            paint = new Paint();
            f10401a.set(paint);
        }
        paint.setTypeface(typeface);
        paint.setFontVariationSettings(a(eVar, context));
        return paint.getTypeface();
    }
}
