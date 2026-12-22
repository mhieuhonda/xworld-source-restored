package androidx.compose.ui.text.input;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p {
    public static final boolean a(char c10, char c11) {
        return Character.isHighSurrogate(c10) && Character.isLowSurrogate(c11);
    }
}
