package um;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static void verifyPrecondition(boolean z10, String str) {
        if (!z10) {
            throw new RuntimeException(str);
        }
    }
}
