package androidx.compose.ui.text.input;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10531b = m3473constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10532c = m3473constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10533d = m3473constructorimpl(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10534e = m3473constructorimpl(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10535a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getCharacters-IUNYP9k$annotations, reason: not valid java name */
        public static /* synthetic */ void m3479getCharactersIUNYP9k$annotations() {
        }

        /* JADX INFO: renamed from: getNone-IUNYP9k$annotations, reason: not valid java name */
        public static /* synthetic */ void m3480getNoneIUNYP9k$annotations() {
        }

        /* JADX INFO: renamed from: getSentences-IUNYP9k$annotations, reason: not valid java name */
        public static /* synthetic */ void m3481getSentencesIUNYP9k$annotations() {
        }

        /* JADX INFO: renamed from: getWords-IUNYP9k$annotations, reason: not valid java name */
        public static /* synthetic */ void m3482getWordsIUNYP9k$annotations() {
        }

        /* JADX INFO: renamed from: getCharacters-IUNYP9k, reason: not valid java name */
        public final int m3483getCharactersIUNYP9k() {
            return b0.f10532c;
        }

        /* JADX INFO: renamed from: getNone-IUNYP9k, reason: not valid java name */
        public final int m3484getNoneIUNYP9k() {
            return b0.f10531b;
        }

        /* JADX INFO: renamed from: getSentences-IUNYP9k, reason: not valid java name */
        public final int m3485getSentencesIUNYP9k() {
            return b0.f10534e;
        }

        /* JADX INFO: renamed from: getWords-IUNYP9k, reason: not valid java name */
        public final int m3486getWordsIUNYP9k() {
            return b0.f10533d;
        }

        public a() {
        }
    }

    public /* synthetic */ b0(int i10) {
        this.f10535a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ b0 m3472boximpl(int i10) {
        return new b0(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3473constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3474equalsimpl(int i10, Object obj) {
        return (obj instanceof b0) && i10 == ((b0) obj).m3478unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3475equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3476hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3477toStringimpl(int i10) {
        return m3475equalsimpl0(i10, f10531b) ? "None" : m3475equalsimpl0(i10, f10532c) ? "Characters" : m3475equalsimpl0(i10, f10533d) ? "Words" : m3475equalsimpl0(i10, f10534e) ? "Sentences" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m3474equalsimpl(this.f10535a, obj);
    }

    public int hashCode() {
        return m3476hashCodeimpl(this.f10535a);
    }

    @NotNull
    public String toString() {
        return m3477toStringimpl(this.f10535a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3478unboximpl() {
        return this.f10535a;
    }
}
