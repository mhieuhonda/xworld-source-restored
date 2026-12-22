package z9;

import io.reactivex.Observable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    public final boolean granted;
    public final String name;
    public final boolean shouldShowRequestPermissionRationale;

    /* JADX INFO: renamed from: z9.a$a, reason: collision with other inner class name */
    public class C0726a implements BiConsumer {
        public C0726a() {
        }

        @Override // io.reactivex.functions.BiConsumer
        public void accept(StringBuilder sb2, String str) throws Exception {
            if (sb2.length() == 0) {
                sb2.append(str);
            } else {
                sb2.append(", ");
                sb2.append(str);
            }
        }
    }

    public class b implements Function {
        public b() {
        }

        @Override // io.reactivex.functions.Function
        public String apply(a aVar) throws Exception {
            return aVar.name;
        }
    }

    public class c implements Predicate {
        public c() {
        }

        @Override // io.reactivex.functions.Predicate
        public boolean test(a aVar) throws Exception {
            return aVar.granted;
        }
    }

    public class d implements Predicate {
        public d() {
        }

        @Override // io.reactivex.functions.Predicate
        public boolean test(a aVar) throws Exception {
            return aVar.shouldShowRequestPermissionRationale;
        }
    }

    public a(String str, boolean z10) {
        this(str, z10, false);
    }

    public final Boolean a(List list) {
        return Observable.fromIterable(list).all(new c()).blockingGet();
    }

    public final String b(List list) {
        return ((StringBuilder) Observable.fromIterable(list).map(new b()).collectInto(new StringBuilder(), new C0726a()).blockingGet()).toString();
    }

    public final Boolean c(List list) {
        return Observable.fromIterable(list).any(new d()).blockingGet();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.granted == aVar.granted && this.shouldShowRequestPermissionRationale == aVar.shouldShowRequestPermissionRationale) {
            return this.name.equals(aVar.name);
        }
        return false;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + (this.granted ? 1 : 0)) * 31) + (this.shouldShowRequestPermissionRationale ? 1 : 0);
    }

    public String toString() {
        return "Permission{name='" + this.name + "', granted=" + this.granted + ", shouldShowRequestPermissionRationale=" + this.shouldShowRequestPermissionRationale + kotlinx.serialization.json.internal.b.END_OBJ;
    }

    public a(String str, boolean z10, boolean z11) {
        this.name = str;
        this.granted = z10;
        this.shouldShowRequestPermissionRationale = z11;
    }

    public a(List<a> list) {
        this.name = b(list);
        this.granted = a(list).booleanValue();
        this.shouldShowRequestPermissionRationale = c(list).booleanValue();
    }
}
