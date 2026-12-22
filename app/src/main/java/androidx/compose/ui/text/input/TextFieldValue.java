package androidx.compose.ui.text.input;

import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.text.SaversKt;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class TextFieldValue {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.runtime.saveable.d f10509d = SaverKt.Saver(new Function2<androidx.compose.runtime.saveable.e, TextFieldValue, Object>() { // from class: androidx.compose.ui.text.input.TextFieldValue$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull androidx.compose.runtime.saveable.e eVar, @NotNull TextFieldValue textFieldValue) {
            return kotlin.collections.f0.arrayListOf(SaversKt.save(textFieldValue.getAnnotatedString(), SaversKt.getAnnotatedStringSaver(), eVar), SaversKt.save(androidx.compose.ui.text.d0.m3316boximpl(textFieldValue.m3468getSelectiond9O1mEE()), SaversKt.getSaver(androidx.compose.ui.text.d0.Companion), eVar));
        }
    }, new Function1<Object, TextFieldValue>() { // from class: androidx.compose.ui.text.input.TextFieldValue$Companion$Saver$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function1
        public final TextFieldValue invoke(@NotNull Object obj) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            androidx.compose.runtime.saveable.d annotatedStringSaver = SaversKt.getAnnotatedStringSaver();
            Boolean bool = Boolean.FALSE;
            androidx.compose.ui.text.d0 d0Var = null;
            androidx.compose.ui.text.c cVar = (Intrinsics.areEqual(obj2, bool) || obj2 == null) ? null : (androidx.compose.ui.text.c) annotatedStringSaver.restore(obj2);
            Intrinsics.checkNotNull(cVar);
            Object obj3 = list.get(1);
            androidx.compose.runtime.saveable.d saver = SaversKt.getSaver(androidx.compose.ui.text.d0.Companion);
            if (!Intrinsics.areEqual(obj3, bool) && obj3 != null) {
                d0Var = (androidx.compose.ui.text.d0) saver.restore(obj3);
            }
            Intrinsics.checkNotNull(d0Var);
            return new TextFieldValue(cVar, d0Var.m3332unboximpl(), (androidx.compose.ui.text.d0) null, 4, (DefaultConstructorMarker) null);
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.c f10510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.text.d0 f10512c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final androidx.compose.runtime.saveable.d getSaver() {
            return TextFieldValue.f10509d;
        }

        public a() {
        }
    }

    public /* synthetic */ TextFieldValue(androidx.compose.ui.text.c cVar, long j10, androidx.compose.ui.text.d0 d0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, j10, d0Var);
    }

    /* JADX INFO: renamed from: copy-3r_uNRQ$default, reason: not valid java name */
    public static /* synthetic */ TextFieldValue m3463copy3r_uNRQ$default(TextFieldValue textFieldValue, androidx.compose.ui.text.c cVar, long j10, androidx.compose.ui.text.d0 d0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cVar = textFieldValue.f10510a;
        }
        if ((i10 & 2) != 0) {
            j10 = textFieldValue.f10511b;
        }
        if ((i10 & 4) != 0) {
            d0Var = textFieldValue.f10512c;
        }
        return textFieldValue.m3465copy3r_uNRQ(cVar, j10, d0Var);
    }

    @NotNull
    /* JADX INFO: renamed from: copy-3r_uNRQ, reason: not valid java name */
    public final TextFieldValue m3465copy3r_uNRQ(@NotNull androidx.compose.ui.text.c cVar, long j10, androidx.compose.ui.text.d0 d0Var) {
        return new TextFieldValue(cVar, j10, d0Var, (DefaultConstructorMarker) null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextFieldValue)) {
            return false;
        }
        TextFieldValue textFieldValue = (TextFieldValue) obj;
        return androidx.compose.ui.text.d0.m3321equalsimpl0(this.f10511b, textFieldValue.f10511b) && Intrinsics.areEqual(this.f10512c, textFieldValue.f10512c) && Intrinsics.areEqual(this.f10510a, textFieldValue.f10510a);
    }

    @NotNull
    public final androidx.compose.ui.text.c getAnnotatedString() {
        return this.f10510a;
    }

    /* JADX INFO: renamed from: getComposition-MzsxiRA, reason: not valid java name */
    public final androidx.compose.ui.text.d0 m3467getCompositionMzsxiRA() {
        return this.f10512c;
    }

    /* JADX INFO: renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m3468getSelectiond9O1mEE() {
        return this.f10511b;
    }

    @NotNull
    public final String getText() {
        return this.f10510a.getText();
    }

    public int hashCode() {
        int iHashCode = ((this.f10510a.hashCode() * 31) + androidx.compose.ui.text.d0.m3329hashCodeimpl(this.f10511b)) * 31;
        androidx.compose.ui.text.d0 d0Var = this.f10512c;
        return iHashCode + (d0Var != null ? androidx.compose.ui.text.d0.m3329hashCodeimpl(d0Var.m3332unboximpl()) : 0);
    }

    @NotNull
    public String toString() {
        return "TextFieldValue(text='" + ((Object) this.f10510a) + "', selection=" + ((Object) androidx.compose.ui.text.d0.m3331toStringimpl(this.f10511b)) + ", composition=" + this.f10512c + ')';
    }

    public /* synthetic */ TextFieldValue(String str, long j10, androidx.compose.ui.text.d0 d0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10, d0Var);
    }

    @NotNull
    /* JADX INFO: renamed from: copy-3r_uNRQ, reason: not valid java name */
    public final TextFieldValue m3466copy3r_uNRQ(@NotNull String str, long j10, androidx.compose.ui.text.d0 d0Var) {
        return new TextFieldValue(new androidx.compose.ui.text.c(str, null, null, 6, null), j10, d0Var, (DefaultConstructorMarker) null);
    }

    public TextFieldValue(androidx.compose.ui.text.c cVar, long j10, androidx.compose.ui.text.d0 d0Var) {
        this.f10510a = cVar;
        this.f10511b = androidx.compose.ui.text.e0.m3342coerceIn8ffj60Q(j10, 0, getText().length());
        this.f10512c = d0Var != null ? androidx.compose.ui.text.d0.m3316boximpl(androidx.compose.ui.text.e0.m3342coerceIn8ffj60Q(d0Var.m3332unboximpl(), 0, getText().length())) : null;
    }

    /* JADX INFO: renamed from: copy-3r_uNRQ$default, reason: not valid java name */
    public static /* synthetic */ TextFieldValue m3464copy3r_uNRQ$default(TextFieldValue textFieldValue, String str, long j10, androidx.compose.ui.text.d0 d0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = textFieldValue.f10511b;
        }
        if ((i10 & 4) != 0) {
            d0Var = textFieldValue.f10512c;
        }
        return textFieldValue.m3466copy3r_uNRQ(str, j10, d0Var);
    }

    public /* synthetic */ TextFieldValue(androidx.compose.ui.text.c cVar, long j10, androidx.compose.ui.text.d0 d0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, (i10 & 2) != 0 ? androidx.compose.ui.text.d0.Companion.m3333getZerod9O1mEE() : j10, (i10 & 4) != 0 ? null : d0Var, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ TextFieldValue(String str, long j10, androidx.compose.ui.text.d0 d0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? androidx.compose.ui.text.d0.Companion.m3333getZerod9O1mEE() : j10, (i10 & 4) != 0 ? null : d0Var, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextFieldValue(String str, long j10, androidx.compose.ui.text.d0 d0Var) {
        DefaultConstructorMarker defaultConstructorMarker = null;
        this(new androidx.compose.ui.text.c(str, null, null, 6, defaultConstructorMarker), j10, d0Var, defaultConstructorMarker);
    }
}
