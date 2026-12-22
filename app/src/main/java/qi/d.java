package qi;

/* JADX INFO: loaded from: classes7.dex */
public class d {
    public static <T> void assertThat(T t10, c cVar) {
        assertThat("", t10, cVar);
    }

    public static <T> void assertThat(String str, T t10, c cVar) {
        if (cVar.a(t10)) {
            return;
        }
        f fVar = new f();
        fVar.appendText(str).appendText("\nExpected: ").appendDescriptionOf(cVar).appendText("\n     but: ");
        cVar.b(t10, fVar);
        throw new AssertionError(fVar.toString());
    }

    public static void assertThat(String str, boolean z10) {
        if (!z10) {
            throw new AssertionError(str);
        }
    }
}
