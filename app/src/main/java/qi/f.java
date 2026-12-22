package qi;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class f extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Appendable f43556a;

    public f() {
        this(new StringBuilder());
    }

    public static String asString(e eVar) {
        return toString(eVar);
    }

    public static String toString(e eVar) {
        return new f().appendDescriptionOf(eVar).toString();
    }

    @Override // qi.a
    public void append(String str) {
        try {
            this.f43556a.append(str);
        } catch (IOException e10) {
            throw new RuntimeException("Could not write description", e10);
        }
    }

    public f(Appendable appendable) {
        this.f43556a = appendable;
    }

    public String toString() {
        return this.f43556a.toString();
    }

    @Override // qi.a
    public void append(char c10) {
        try {
            this.f43556a.append(c10);
        } catch (IOException e10) {
            throw new RuntimeException("Could not write description", e10);
        }
    }
}
