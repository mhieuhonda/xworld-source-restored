package androidx.compose.ui.text;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements CharSequence {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f10347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f10348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f10349d;

    public static final class a implements Appendable {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final StringBuilder f10350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f10351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f10352c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f10353d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List f10354e;

        public a() {
            this(0, 1, null);
        }

        public final void addStringAnnotation(@NotNull String str, @NotNull String str2, int i10, int i11) {
            this.f10353d.add(new C0152a(str2, i10, i11, str));
        }

        public final void addStyle(@NotNull y yVar, int i10, int i11) {
            this.f10351b.add(new C0152a(yVar, i10, i11, null, 8, null));
        }

        public final void addTtsAnnotation(@NotNull h0 h0Var, int i10, int i11) {
            this.f10353d.add(new C0152a(h0Var, i10, i11, null, 8, null));
        }

        public final void addUrlAnnotation(@NotNull i0 i0Var, int i10, int i11) {
            this.f10353d.add(new C0152a(i0Var, i10, i11, null, 8, null));
        }

        public final int getLength() {
            return this.f10350a.length();
        }

        public final void pop() {
            if (this.f10354e.isEmpty()) {
                throw new IllegalStateException("Nothing to pop.");
            }
            ((C0152a) this.f10354e.remove(r0.size() - 1)).setEnd(this.f10350a.length());
        }

        public final int pushStringAnnotation(@NotNull String str, @NotNull String str2) {
            C0152a c0152a = new C0152a(str2, this.f10350a.length(), 0, str, 4, null);
            this.f10354e.add(c0152a);
            this.f10353d.add(c0152a);
            return this.f10354e.size() - 1;
        }

        public final int pushStyle(@NotNull y yVar) {
            C0152a c0152a = new C0152a(yVar, this.f10350a.length(), 0, null, 12, null);
            this.f10354e.add(c0152a);
            this.f10351b.add(c0152a);
            return this.f10354e.size() - 1;
        }

        public final int pushTtsAnnotation(@NotNull h0 h0Var) {
            C0152a c0152a = new C0152a(h0Var, this.f10350a.length(), 0, null, 12, null);
            this.f10354e.add(c0152a);
            this.f10353d.add(c0152a);
            return this.f10354e.size() - 1;
        }

        public final int pushUrlAnnotation(@NotNull i0 i0Var) {
            C0152a c0152a = new C0152a(i0Var, this.f10350a.length(), 0, null, 12, null);
            this.f10354e.add(c0152a);
            this.f10353d.add(c0152a);
            return this.f10354e.size() - 1;
        }

        @NotNull
        public final c toAnnotatedString() {
            String string = this.f10350a.toString();
            List list = this.f10351b;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(((C0152a) list.get(i10)).toRange(this.f10350a.length()));
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            List list2 = this.f10352c;
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                arrayList2.add(((C0152a) list2.get(i11)).toRange(this.f10350a.length()));
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            List list3 = this.f10353d;
            ArrayList arrayList3 = new ArrayList(list3.size());
            int size3 = list3.size();
            for (int i12 = 0; i12 < size3; i12++) {
                arrayList3.add(((C0152a) list3.get(i12)).toRange(this.f10350a.length()));
            }
            return new c(string, arrayList, arrayList2, arrayList3.isEmpty() ? null : arrayList3);
        }

        public a(int i10) {
            this.f10350a = new StringBuilder(i10);
            this.f10351b = new ArrayList();
            this.f10352c = new ArrayList();
            this.f10353d = new ArrayList();
            this.f10354e = new ArrayList();
        }

        public final void addStyle(@NotNull q qVar, int i10, int i11) {
            this.f10352c.add(new C0152a(qVar, i10, i11, null, 8, null));
        }

        public final void append(@NotNull String str) {
            this.f10350a.append(str);
        }

        /* JADX INFO: renamed from: androidx.compose.ui.text.c$a$a, reason: collision with other inner class name */
        public static final class C0152a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Object f10355a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f10356b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f10357c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final String f10358d;

            public C0152a(Object obj, int i10, int i11, @NotNull String str) {
                this.f10355a = obj;
                this.f10356b = i10;
                this.f10357c = i11;
                this.f10358d = str;
            }

            public static /* synthetic */ C0152a copy$default(C0152a c0152a, Object obj, int i10, int i11, String str, int i12, Object obj2) {
                if ((i12 & 1) != 0) {
                    obj = c0152a.f10355a;
                }
                if ((i12 & 2) != 0) {
                    i10 = c0152a.f10356b;
                }
                if ((i12 & 4) != 0) {
                    i11 = c0152a.f10357c;
                }
                if ((i12 & 8) != 0) {
                    str = c0152a.f10358d;
                }
                return c0152a.copy(obj, i10, i11, str);
            }

            public static /* synthetic */ b toRange$default(C0152a c0152a, int i10, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    i10 = Integer.MIN_VALUE;
                }
                return c0152a.toRange(i10);
            }

            public final Object component1() {
                return this.f10355a;
            }

            public final int component2() {
                return this.f10356b;
            }

            public final int component3() {
                return this.f10357c;
            }

            @NotNull
            public final String component4() {
                return this.f10358d;
            }

            @NotNull
            public final C0152a copy(Object obj, int i10, int i11, @NotNull String str) {
                return new C0152a(obj, i10, i11, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0152a)) {
                    return false;
                }
                C0152a c0152a = (C0152a) obj;
                return Intrinsics.areEqual(this.f10355a, c0152a.f10355a) && this.f10356b == c0152a.f10356b && this.f10357c == c0152a.f10357c && Intrinsics.areEqual(this.f10358d, c0152a.f10358d);
            }

            public final int getEnd() {
                return this.f10357c;
            }

            public final Object getItem() {
                return this.f10355a;
            }

            public final int getStart() {
                return this.f10356b;
            }

            @NotNull
            public final String getTag() {
                return this.f10358d;
            }

            public int hashCode() {
                Object obj = this.f10355a;
                return ((((((obj == null ? 0 : obj.hashCode()) * 31) + this.f10356b) * 31) + this.f10357c) * 31) + this.f10358d.hashCode();
            }

            public final void setEnd(int i10) {
                this.f10357c = i10;
            }

            @NotNull
            public final b toRange(int i10) {
                int i11 = this.f10357c;
                if (i11 != Integer.MIN_VALUE) {
                    i10 = i11;
                }
                if (i10 != Integer.MIN_VALUE) {
                    return new b(this.f10355a, this.f10356b, i10, this.f10358d);
                }
                throw new IllegalStateException("Item.end should be set first");
            }

            @NotNull
            public String toString() {
                return "MutableRange(item=" + this.f10355a + ", start=" + this.f10356b + ", end=" + this.f10357c + ", tag=" + this.f10358d + ')';
            }

            public /* synthetic */ C0152a(Object obj, int i10, int i11, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
                this(obj, i10, (i12 & 4) != 0 ? Integer.MIN_VALUE : i11, (i12 & 8) != 0 ? "" : str);
            }
        }

        public final void pop(int i10) {
            if (i10 < this.f10354e.size()) {
                while (this.f10354e.size() - 1 >= i10) {
                    pop();
                }
            } else {
                throw new IllegalStateException((i10 + " should be less than " + this.f10354e.size()).toString());
            }
        }

        public final int pushStyle(@NotNull q qVar) {
            C0152a c0152a = new C0152a(qVar, this.f10350a.length(), 0, null, 12, null);
            this.f10354e.add(c0152a);
            this.f10352c.add(c0152a);
            return this.f10354e.size() - 1;
        }

        @Override // java.lang.Appendable
        @NotNull
        public a append(CharSequence charSequence) {
            if (charSequence instanceof c) {
                append((c) charSequence);
                return this;
            }
            this.f10350a.append(charSequence);
            return this;
        }

        public /* synthetic */ a(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 16 : i10);
        }

        public a(@NotNull String str) {
            this(0, 1, null);
            append(str);
        }

        @Override // java.lang.Appendable
        @NotNull
        public a append(CharSequence charSequence, int i10, int i11) {
            if (charSequence instanceof c) {
                append((c) charSequence, i10, i11);
                return this;
            }
            this.f10350a.append(charSequence, i10, i11);
            return this;
        }

        public a(@NotNull c cVar) {
            this(0, 1, null);
            append(cVar);
        }

        @Override // java.lang.Appendable
        @NotNull
        public a append(char c10) {
            this.f10350a.append(c10);
            return this;
        }

        public final void append(@NotNull c cVar) {
            int length = this.f10350a.length();
            this.f10350a.append(cVar.getText());
            List<b> spanStylesOrNull$ui_text_release = cVar.getSpanStylesOrNull$ui_text_release();
            if (spanStylesOrNull$ui_text_release != null) {
                int size = spanStylesOrNull$ui_text_release.size();
                for (int i10 = 0; i10 < size; i10++) {
                    b bVar = spanStylesOrNull$ui_text_release.get(i10);
                    addStyle((y) bVar.getItem(), bVar.getStart() + length, bVar.getEnd() + length);
                }
            }
            List<b> paragraphStylesOrNull$ui_text_release = cVar.getParagraphStylesOrNull$ui_text_release();
            if (paragraphStylesOrNull$ui_text_release != null) {
                int size2 = paragraphStylesOrNull$ui_text_release.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    b bVar2 = paragraphStylesOrNull$ui_text_release.get(i11);
                    addStyle((q) bVar2.getItem(), bVar2.getStart() + length, bVar2.getEnd() + length);
                }
            }
            List<b> annotations$ui_text_release = cVar.getAnnotations$ui_text_release();
            if (annotations$ui_text_release != null) {
                int size3 = annotations$ui_text_release.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    b bVar3 = annotations$ui_text_release.get(i12);
                    this.f10353d.add(new C0152a(bVar3.getItem(), bVar3.getStart() + length, bVar3.getEnd() + length, bVar3.getTag()));
                }
            }
        }

        public final void append(@NotNull c cVar, int i10, int i11) {
            int length = this.f10350a.length();
            this.f10350a.append((CharSequence) cVar.getText(), i10, i11);
            List listD = AnnotatedStringKt.d(cVar, i10, i11);
            if (listD != null) {
                int size = listD.size();
                for (int i12 = 0; i12 < size; i12++) {
                    b bVar = (b) listD.get(i12);
                    addStyle((y) bVar.getItem(), bVar.getStart() + length, bVar.getEnd() + length);
                }
            }
            List listC = AnnotatedStringKt.c(cVar, i10, i11);
            if (listC != null) {
                int size2 = listC.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    b bVar2 = (b) listC.get(i13);
                    addStyle((q) bVar2.getItem(), bVar2.getStart() + length, bVar2.getEnd() + length);
                }
            }
            List listB = AnnotatedStringKt.b(cVar, i10, i11);
            if (listB != null) {
                int size3 = listB.size();
                for (int i14 = 0; i14 < size3; i14++) {
                    b bVar3 = (b) listB.get(i14);
                    this.f10353d.add(new C0152a(bVar3.getItem(), bVar3.getStart() + length, bVar3.getEnd() + length, bVar3.getTag()));
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.text.c$c, reason: collision with other inner class name */
    public static final class C0153c implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return nb.h.compareValues(Integer.valueOf(((b) obj).getStart()), Integer.valueOf(((b) obj2).getStart()));
        }
    }

    public c(@NotNull String str, List<b> list, List<b> list2, List<? extends b> list3) {
        List listSortedWith;
        this.f10346a = str;
        this.f10347b = list;
        this.f10348c = list2;
        this.f10349d = list3;
        if (list2 == null || (listSortedWith = p0.sortedWith(list2, new C0153c())) == null) {
            return;
        }
        int size = listSortedWith.size();
        int end = -1;
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = (b) listSortedWith.get(i10);
            if (bVar.getStart() < end) {
                throw new IllegalArgumentException("ParagraphStyle should not overlap");
            }
            if (bVar.getEnd() > this.f10346a.length()) {
                throw new IllegalArgumentException(("ParagraphStyle range [" + bVar.getStart() + ", " + bVar.getEnd() + ") is out of boundary").toString());
            }
            end = bVar.getEnd();
        }
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i10) {
        return get(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f10346a, cVar.f10346a) && Intrinsics.areEqual(this.f10347b, cVar.f10347b) && Intrinsics.areEqual(this.f10348c, cVar.f10348c) && Intrinsics.areEqual(this.f10349d, cVar.f10349d);
    }

    public char get(int i10) {
        return this.f10346a.charAt(i10);
    }

    public final List<b> getAnnotations$ui_text_release() {
        return this.f10349d;
    }

    public int getLength() {
        return this.f10346a.length();
    }

    @NotNull
    public final List<b> getParagraphStyles() {
        List<b> list = this.f10348c;
        return list == null ? kotlin.collections.f0.emptyList() : list;
    }

    public final List<b> getParagraphStylesOrNull$ui_text_release() {
        return this.f10348c;
    }

    @NotNull
    public final List<b> getSpanStyles() {
        List<b> list = this.f10347b;
        return list == null ? kotlin.collections.f0.emptyList() : list;
    }

    public final List<b> getSpanStylesOrNull$ui_text_release() {
        return this.f10347b;
    }

    @NotNull
    public final List<b> getStringAnnotations(@NotNull String str, int i10, int i11) {
        List listEmptyList;
        List list = this.f10349d;
        if (list != null) {
            listEmptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = list.get(i12);
                b bVar = (b) obj;
                if ((bVar.getItem() instanceof String) && Intrinsics.areEqual(str, bVar.getTag()) && AnnotatedStringKt.intersect(i10, i11, bVar.getStart(), bVar.getEnd())) {
                    listEmptyList.add(obj);
                }
            }
        } else {
            listEmptyList = kotlin.collections.f0.emptyList();
        }
        Intrinsics.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<kotlin.String>>");
        return listEmptyList;
    }

    @NotNull
    public final String getText() {
        return this.f10346a;
    }

    @NotNull
    public final List<b> getTtsAnnotations(int i10, int i11) {
        List listEmptyList;
        List list = this.f10349d;
        if (list != null) {
            listEmptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = list.get(i12);
                b bVar = (b) obj;
                if ((bVar.getItem() instanceof h0) && AnnotatedStringKt.intersect(i10, i11, bVar.getStart(), bVar.getEnd())) {
                    listEmptyList.add(obj);
                }
            }
        } else {
            listEmptyList = kotlin.collections.f0.emptyList();
        }
        Intrinsics.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.TtsAnnotation>>");
        return listEmptyList;
    }

    @NotNull
    public final List<b> getUrlAnnotations(int i10, int i11) {
        List listEmptyList;
        List list = this.f10349d;
        if (list != null) {
            listEmptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = list.get(i12);
                b bVar = (b) obj;
                if ((bVar.getItem() instanceof i0) && AnnotatedStringKt.intersect(i10, i11, bVar.getStart(), bVar.getEnd())) {
                    listEmptyList.add(obj);
                }
            }
        } else {
            listEmptyList = kotlin.collections.f0.emptyList();
        }
        Intrinsics.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.UrlAnnotation>>");
        return listEmptyList;
    }

    public final boolean hasStringAnnotations(@NotNull String str, int i10, int i11) {
        List list = this.f10349d;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                b bVar = (b) list.get(i12);
                if ((bVar.getItem() instanceof String) && Intrinsics.areEqual(str, bVar.getTag()) && AnnotatedStringKt.intersect(i10, i11, bVar.getStart(), bVar.getEnd())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f10346a.hashCode() * 31;
        List list = this.f10347b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.f10348c;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.f10349d;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    @NotNull
    public final c plus(@NotNull c cVar) {
        a aVar = new a(this);
        aVar.append(cVar);
        return aVar.toAnnotatedString();
    }

    @NotNull
    /* JADX INFO: renamed from: subSequence-5zc-tL8, reason: not valid java name */
    public final c m3315subSequence5zctL8(long j10) {
        return subSequence(d0.m3326getMinimpl(j10), d0.m3325getMaximpl(j10));
    }

    @Override // java.lang.CharSequence
    @NotNull
    public String toString() {
        return this.f10346a;
    }

    @Override // java.lang.CharSequence
    @NotNull
    public c subSequence(int i10, int i11) {
        if (i10 <= i11) {
            if (i10 == 0 && i11 == this.f10346a.length()) {
                return this;
            }
            String strSubstring = this.f10346a.substring(i10, i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return new c(strSubstring, AnnotatedStringKt.a(this.f10347b, i10, i11), AnnotatedStringKt.a(this.f10348c, i10, i11), AnnotatedStringKt.a(this.f10349d, i10, i11));
        }
        throw new IllegalArgumentException(("start (" + i10 + ") should be less or equal to end (" + i11 + ')').toString());
    }

    public static final class b {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f10359a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10360b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10361c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f10362d;

        public b(Object obj, int i10, int i11, @NotNull String str) {
            this.f10359a = obj;
            this.f10360b = i10;
            this.f10361c = i11;
            this.f10362d = str;
            if (i10 > i11) {
                throw new IllegalArgumentException("Reversed range is not supported");
            }
        }

        public static /* synthetic */ b copy$default(b bVar, Object obj, int i10, int i11, String str, int i12, Object obj2) {
            if ((i12 & 1) != 0) {
                obj = bVar.f10359a;
            }
            if ((i12 & 2) != 0) {
                i10 = bVar.f10360b;
            }
            if ((i12 & 4) != 0) {
                i11 = bVar.f10361c;
            }
            if ((i12 & 8) != 0) {
                str = bVar.f10362d;
            }
            return bVar.copy(obj, i10, i11, str);
        }

        public final Object component1() {
            return this.f10359a;
        }

        public final int component2() {
            return this.f10360b;
        }

        public final int component3() {
            return this.f10361c;
        }

        @NotNull
        public final String component4() {
            return this.f10362d;
        }

        @NotNull
        public final b copy(Object obj, int i10, int i11, @NotNull String str) {
            return new b(obj, i10, i11, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f10359a, bVar.f10359a) && this.f10360b == bVar.f10360b && this.f10361c == bVar.f10361c && Intrinsics.areEqual(this.f10362d, bVar.f10362d);
        }

        public final int getEnd() {
            return this.f10361c;
        }

        public final Object getItem() {
            return this.f10359a;
        }

        public final int getStart() {
            return this.f10360b;
        }

        @NotNull
        public final String getTag() {
            return this.f10362d;
        }

        public int hashCode() {
            Object obj = this.f10359a;
            return ((((((obj == null ? 0 : obj.hashCode()) * 31) + this.f10360b) * 31) + this.f10361c) * 31) + this.f10362d.hashCode();
        }

        @NotNull
        public String toString() {
            return "Range(item=" + this.f10359a + ", start=" + this.f10360b + ", end=" + this.f10361c + ", tag=" + this.f10362d + ')';
        }

        public b(Object obj, int i10, int i11) {
            this(obj, i10, i11, "");
        }
    }

    @NotNull
    public final List<b> getStringAnnotations(int i10, int i11) {
        List listEmptyList;
        List list = this.f10349d;
        if (list != null) {
            listEmptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = list.get(i12);
                b bVar = (b) obj;
                if ((bVar.getItem() instanceof String) && AnnotatedStringKt.intersect(i10, i11, bVar.getStart(), bVar.getEnd())) {
                    listEmptyList.add(obj);
                }
            }
        } else {
            listEmptyList = kotlin.collections.f0.emptyList();
        }
        Intrinsics.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<kotlin.String>>");
        return listEmptyList;
    }

    public /* synthetic */ c(String str, List list, List list2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : list2, (i10 & 8) != 0 ? null : list3);
    }

    public /* synthetic */ c(String str, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? kotlin.collections.f0.emptyList() : list, (i10 & 4) != 0 ? kotlin.collections.f0.emptyList() : list2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(@NotNull String str, @NotNull List<b> list, @NotNull List<b> list2) {
        List<b> list3 = list;
        List<b> list4 = list2;
        this(str, list3.isEmpty() ? null : list3, list4.isEmpty() ? null : list4, null);
    }
}
