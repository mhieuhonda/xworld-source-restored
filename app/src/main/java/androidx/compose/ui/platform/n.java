package androidx.compose.ui.platform;

import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import androidx.compose.ui.text.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n {
    public static final androidx.compose.ui.text.c convertToAnnotatedString(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        if (!(charSequence instanceof Spanned)) {
            return new androidx.compose.ui.text.c(charSequence.toString(), null, null, 6, null);
        }
        Spanned spanned = (Spanned) charSequence;
        int i10 = 0;
        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, charSequence.length(), Annotation.class);
        ArrayList arrayList = new ArrayList();
        int lastIndex = kotlin.collections.z.getLastIndex(annotationArr);
        if (lastIndex >= 0) {
            while (true) {
                Annotation annotation = annotationArr[i10];
                if (Intrinsics.areEqual(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                    arrayList.add(new c.b(new l1(annotation.getValue()).decodeSpanStyle(), spanned.getSpanStart(annotation), spanned.getSpanEnd(annotation)));
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return new androidx.compose.ui.text.c(charSequence.toString(), arrayList, null, 4, null);
    }

    @NotNull
    public static final CharSequence convertToCharSequence(@NotNull androidx.compose.ui.text.c cVar) {
        if (cVar.getSpanStyles().isEmpty()) {
            return cVar.getText();
        }
        SpannableString spannableString = new SpannableString(cVar.getText());
        r1 r1Var = new r1();
        List<c.b> spanStyles = cVar.getSpanStyles();
        int size = spanStyles.size();
        for (int i10 = 0; i10 < size; i10++) {
            c.b bVar = spanStyles.get(i10);
            androidx.compose.ui.text.y yVar = (androidx.compose.ui.text.y) bVar.component1();
            int iComponent2 = bVar.component2();
            int iComponent3 = bVar.component3();
            r1Var.reset();
            r1Var.encode(yVar);
            spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", r1Var.encodedString()), iComponent2, iComponent3, 33);
        }
        return spannableString;
    }
}
