package androidx.compose.ui.text;

import androidx.compose.ui.text.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AnnotatedStringKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f10223a = new c("", null, null, 6, null);

    @NotNull
    public static final c AnnotatedString(@NotNull String str, @NotNull y yVar, q qVar) {
        return new c(str, kotlin.collections.e0.listOf(new c.b(yVar, 0, str.length())), qVar == null ? kotlin.collections.f0.emptyList() : kotlin.collections.e0.listOf(new c.b(qVar, 0, str.length())));
    }

    public static /* synthetic */ c AnnotatedString$default(String str, y yVar, q qVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            qVar = null;
        }
        return AnnotatedString(str, yVar, qVar);
    }

    public static final List a(List list, int i10, int i11) {
        if (i10 > i11) {
            throw new IllegalArgumentException(("start (" + i10 + ") should be less than or equal to end (" + i11 + ')').toString());
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = list.get(i12);
            c.b bVar = (c.b) obj;
            if (intersect(i10, i11, bVar.getStart(), bVar.getEnd())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i13 = 0; i13 < size2; i13++) {
            c.b bVar2 = (c.b) arrayList.get(i13);
            arrayList2.add(new c.b(bVar2.getItem(), Math.max(i10, bVar2.getStart()) - i10, Math.min(i11, bVar2.getEnd()) - i10, bVar2.getTag()));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    public static final List b(c cVar, int i10, int i11) {
        List<c.b> annotations$ui_text_release;
        if (i10 == i11 || (annotations$ui_text_release = cVar.getAnnotations$ui_text_release()) == null) {
            return null;
        }
        if (i10 == 0 && i11 >= cVar.getText().length()) {
            return annotations$ui_text_release;
        }
        ArrayList arrayList = new ArrayList(annotations$ui_text_release.size());
        int size = annotations$ui_text_release.size();
        for (int i12 = 0; i12 < size; i12++) {
            c.b bVar = annotations$ui_text_release.get(i12);
            c.b bVar2 = bVar;
            if (intersect(i10, i11, bVar2.getStart(), bVar2.getEnd())) {
                arrayList.add(bVar);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i13 = 0; i13 < size2; i13++) {
            c.b bVar3 = (c.b) arrayList.get(i13);
            arrayList2.add(new c.b(bVar3.getItem(), kotlin.ranges.f.coerceIn(bVar3.getStart(), i10, i11) - i10, kotlin.ranges.f.coerceIn(bVar3.getEnd(), i10, i11) - i10, bVar3.getTag()));
        }
        return arrayList2;
    }

    @NotNull
    public static final c buildAnnotatedString(@NotNull Function1<? super c.a, Unit> function1) {
        c.a aVar = new c.a(0, 1, null);
        function1.invoke(aVar);
        return aVar.toAnnotatedString();
    }

    public static final List c(c cVar, int i10, int i11) {
        List<c.b> paragraphStylesOrNull$ui_text_release;
        if (i10 == i11 || (paragraphStylesOrNull$ui_text_release = cVar.getParagraphStylesOrNull$ui_text_release()) == null) {
            return null;
        }
        if (i10 == 0 && i11 >= cVar.getText().length()) {
            return paragraphStylesOrNull$ui_text_release;
        }
        ArrayList arrayList = new ArrayList(paragraphStylesOrNull$ui_text_release.size());
        int size = paragraphStylesOrNull$ui_text_release.size();
        for (int i12 = 0; i12 < size; i12++) {
            c.b bVar = paragraphStylesOrNull$ui_text_release.get(i12);
            c.b bVar2 = bVar;
            if (intersect(i10, i11, bVar2.getStart(), bVar2.getEnd())) {
                arrayList.add(bVar);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i13 = 0; i13 < size2; i13++) {
            c.b bVar3 = (c.b) arrayList.get(i13);
            arrayList2.add(new c.b(bVar3.getItem(), kotlin.ranges.f.coerceIn(bVar3.getStart(), i10, i11) - i10, kotlin.ranges.f.coerceIn(bVar3.getEnd(), i10, i11) - i10));
        }
        return arrayList2;
    }

    @NotNull
    public static final c capitalize(@NotNull c cVar, @NotNull final n4.h hVar) {
        return JvmAnnotatedString_jvmKt.transform(cVar, new ub.n() { // from class: androidx.compose.ui.text.AnnotatedStringKt.capitalize.1
            {
                super(3);
            }

            @Override // ub.n
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((String) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
            }

            @NotNull
            public final String invoke(@NotNull String str, int i10, int i11) {
                if (i10 == 0) {
                    String strSubstring = str.substring(i10, i11);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    return z.capitalize(strSubstring, hVar);
                }
                String strSubstring2 = str.substring(i10, i11);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring2;
            }
        });
    }

    public static /* synthetic */ c capitalize$default(c cVar, n4.h hVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hVar = n4.h.Companion.getCurrent();
        }
        return capitalize(cVar, hVar);
    }

    public static final boolean contains(int i10, int i11, int i12, int i13) {
        if (i10 <= i12 && i13 <= i11) {
            if (i11 == i13) {
                if ((i12 == i13) == (i10 == i11)) {
                }
            }
            return true;
        }
        return false;
    }

    public static final List d(c cVar, int i10, int i11) {
        List<c.b> spanStylesOrNull$ui_text_release;
        if (i10 == i11 || (spanStylesOrNull$ui_text_release = cVar.getSpanStylesOrNull$ui_text_release()) == null) {
            return null;
        }
        if (i10 == 0 && i11 >= cVar.getText().length()) {
            return spanStylesOrNull$ui_text_release;
        }
        ArrayList arrayList = new ArrayList(spanStylesOrNull$ui_text_release.size());
        int size = spanStylesOrNull$ui_text_release.size();
        for (int i12 = 0; i12 < size; i12++) {
            c.b bVar = spanStylesOrNull$ui_text_release.get(i12);
            c.b bVar2 = bVar;
            if (intersect(i10, i11, bVar2.getStart(), bVar2.getEnd())) {
                arrayList.add(bVar);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i13 = 0; i13 < size2; i13++) {
            c.b bVar3 = (c.b) arrayList.get(i13);
            arrayList2.add(new c.b(bVar3.getItem(), kotlin.ranges.f.coerceIn(bVar3.getStart(), i10, i11) - i10, kotlin.ranges.f.coerceIn(bVar3.getEnd(), i10, i11) - i10));
        }
        return arrayList2;
    }

    @NotNull
    public static final c decapitalize(@NotNull c cVar, @NotNull final n4.h hVar) {
        return JvmAnnotatedString_jvmKt.transform(cVar, new ub.n() { // from class: androidx.compose.ui.text.AnnotatedStringKt.decapitalize.1
            {
                super(3);
            }

            @Override // ub.n
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((String) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
            }

            @NotNull
            public final String invoke(@NotNull String str, int i10, int i11) {
                if (i10 == 0) {
                    String strSubstring = str.substring(i10, i11);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    return z.decapitalize(strSubstring, hVar);
                }
                String strSubstring2 = str.substring(i10, i11);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring2;
            }
        });
    }

    public static /* synthetic */ c decapitalize$default(c cVar, n4.h hVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hVar = n4.h.Companion.getCurrent();
        }
        return decapitalize(cVar, hVar);
    }

    public static final c e(c cVar, int i10, int i11) {
        String strSubstring;
        if (i10 != i11) {
            strSubstring = cVar.getText().substring(i10, i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        } else {
            strSubstring = "";
        }
        return new c(strSubstring, d(cVar, i10, i11), null, null, 12, null);
    }

    @NotNull
    public static final c emptyAnnotatedString() {
        return f10223a;
    }

    public static final boolean intersect(int i10, int i11, int i12, int i13) {
        return Math.max(i10, i12) < Math.min(i11, i13) || contains(i10, i11, i12, i13) || contains(i12, i13, i10, i11);
    }

    @NotNull
    public static final <T> List<T> mapEachParagraphStyle(@NotNull c cVar, @NotNull q qVar, @NotNull Function2<? super c, ? super c.b, ? extends T> function2) {
        List<c.b> listNormalizedParagraphStyles = normalizedParagraphStyles(cVar, qVar);
        ArrayList arrayList = new ArrayList(listNormalizedParagraphStyles.size());
        int size = listNormalizedParagraphStyles.size();
        for (int i10 = 0; i10 < size; i10++) {
            c.b bVar = listNormalizedParagraphStyles.get(i10);
            arrayList.add(function2.invoke(e(cVar, bVar.getStart(), bVar.getEnd()), bVar));
        }
        return arrayList;
    }

    @NotNull
    public static final List<c.b> normalizedParagraphStyles(@NotNull c cVar, @NotNull q qVar) {
        int length = cVar.getText().length();
        List<c.b> paragraphStylesOrNull$ui_text_release = cVar.getParagraphStylesOrNull$ui_text_release();
        if (paragraphStylesOrNull$ui_text_release == null) {
            paragraphStylesOrNull$ui_text_release = kotlin.collections.f0.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = paragraphStylesOrNull$ui_text_release.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            c.b bVar = paragraphStylesOrNull$ui_text_release.get(i10);
            q qVar2 = (q) bVar.component1();
            int iComponent2 = bVar.component2();
            int iComponent3 = bVar.component3();
            if (iComponent2 != i11) {
                arrayList.add(new c.b(qVar, i11, iComponent2));
            }
            arrayList.add(new c.b(qVar.merge(qVar2), iComponent2, iComponent3));
            i10++;
            i11 = iComponent3;
        }
        if (i11 != length) {
            arrayList.add(new c.b(qVar, i11, length));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new c.b(qVar, 0, 0));
        }
        return arrayList;
    }

    @NotNull
    public static final c toLowerCase(@NotNull c cVar, @NotNull final n4.h hVar) {
        return JvmAnnotatedString_jvmKt.transform(cVar, new ub.n() { // from class: androidx.compose.ui.text.AnnotatedStringKt.toLowerCase.1
            {
                super(3);
            }

            @Override // ub.n
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((String) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
            }

            @NotNull
            public final String invoke(@NotNull String str, int i10, int i11) {
                String strSubstring = str.substring(i10, i11);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                return z.toLowerCase(strSubstring, hVar);
            }
        });
    }

    public static /* synthetic */ c toLowerCase$default(c cVar, n4.h hVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hVar = n4.h.Companion.getCurrent();
        }
        return toLowerCase(cVar, hVar);
    }

    @NotNull
    public static final c toUpperCase(@NotNull c cVar, @NotNull final n4.h hVar) {
        return JvmAnnotatedString_jvmKt.transform(cVar, new ub.n() { // from class: androidx.compose.ui.text.AnnotatedStringKt.toUpperCase.1
            {
                super(3);
            }

            @Override // ub.n
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((String) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
            }

            @NotNull
            public final String invoke(@NotNull String str, int i10, int i11) {
                String strSubstring = str.substring(i10, i11);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                return z.toUpperCase(strSubstring, hVar);
            }
        });
    }

    public static /* synthetic */ c toUpperCase$default(c cVar, n4.h hVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hVar = n4.h.Companion.getCurrent();
        }
        return toUpperCase(cVar, hVar);
    }

    @NotNull
    public static final <R> R withAnnotation(@NotNull c.a aVar, @NotNull String str, @NotNull String str2, @NotNull Function1<? super c.a, ? extends R> function1) {
        int iPushStringAnnotation = aVar.pushStringAnnotation(str, str2);
        try {
            return function1.invoke(aVar);
        } finally {
            InlineMarker.finallyStart(1);
            aVar.pop(iPushStringAnnotation);
            InlineMarker.finallyEnd(1);
        }
    }

    @NotNull
    public static final <R> R withStyle(@NotNull c.a aVar, @NotNull y yVar, @NotNull Function1<? super c.a, ? extends R> function1) {
        int iPushStyle = aVar.pushStyle(yVar);
        try {
            return function1.invoke(aVar);
        } finally {
            InlineMarker.finallyStart(1);
            aVar.pop(iPushStyle);
            InlineMarker.finallyEnd(1);
        }
    }

    @NotNull
    public static final <R> R withAnnotation(@NotNull c.a aVar, @NotNull h0 h0Var, @NotNull Function1<? super c.a, ? extends R> function1) {
        int iPushTtsAnnotation = aVar.pushTtsAnnotation(h0Var);
        try {
            return function1.invoke(aVar);
        } finally {
            InlineMarker.finallyStart(1);
            aVar.pop(iPushTtsAnnotation);
            InlineMarker.finallyEnd(1);
        }
    }

    @NotNull
    public static final <R> R withStyle(@NotNull c.a aVar, @NotNull q qVar, @NotNull Function1<? super c.a, ? extends R> function1) {
        int iPushStyle = aVar.pushStyle(qVar);
        try {
            return function1.invoke(aVar);
        } finally {
            InlineMarker.finallyStart(1);
            aVar.pop(iPushStyle);
            InlineMarker.finallyEnd(1);
        }
    }

    @NotNull
    public static final c AnnotatedString(@NotNull String str, @NotNull q qVar) {
        return new c(str, kotlin.collections.f0.emptyList(), kotlin.collections.e0.listOf(new c.b(qVar, 0, str.length())));
    }

    @NotNull
    public static final <R> R withAnnotation(@NotNull c.a aVar, @NotNull i0 i0Var, @NotNull Function1<? super c.a, ? extends R> function1) {
        int iPushUrlAnnotation = aVar.pushUrlAnnotation(i0Var);
        try {
            return function1.invoke(aVar);
        } finally {
            InlineMarker.finallyStart(1);
            aVar.pop(iPushUrlAnnotation);
            InlineMarker.finallyEnd(1);
        }
    }
}
