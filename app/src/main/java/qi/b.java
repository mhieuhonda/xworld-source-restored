package qi;

/* JADX INFO: loaded from: classes7.dex */
public interface b {
    public static final b NONE = new a();

    public static final class a implements b {
        @Override // qi.b
        public <T> b appendValueList(String str, String str2, String str3, T... tArr) {
            return this;
        }

        public String toString() {
            return "";
        }

        @Override // qi.b
        public <T> b appendValueList(String str, String str2, String str3, Iterable<T> iterable) {
            return this;
        }

        @Override // qi.b
        public b appendDescriptionOf(e eVar) {
            return this;
        }

        @Override // qi.b
        public b appendText(String str) {
            return this;
        }

        @Override // qi.b
        public b appendValue(Object obj) {
            return this;
        }

        @Override // qi.b
        public b appendList(String str, String str2, String str3, Iterable<? extends e> iterable) {
            return this;
        }
    }

    b appendDescriptionOf(e eVar);

    b appendList(String str, String str2, String str3, Iterable<? extends e> iterable);

    b appendText(String str);

    b appendValue(Object obj);

    <T> b appendValueList(String str, String str2, String str3, Iterable<T> iterable);

    <T> b appendValueList(String str, String str2, String str3, T... tArr);
}
