package om;

import com.fasterxml.jackson.annotation.z;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f34368a = a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f34369b = new ArrayList();

    public interface a {
        @z
        Object getValue();
    }

    /* JADX INFO: renamed from: om.b$b, reason: collision with other inner class name */
    public static class C0497b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List f34370a = new ArrayList();

        public C0497b(String... strArr) {
            for (String str : strArr) {
                if (str != null) {
                    this.f34370a.add(new c(str));
                } else {
                    this.f34370a.add(new c());
                }
            }
        }

        @Override // om.b.a
        public List<c> getValue() {
            return this.f34370a;
        }
    }

    public static class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f34371a;

        public c() {
            this.f34371a = null;
        }

        @Override // om.b.a
        public String getValue() {
            return this.f34371a;
        }

        public c(String str) {
            this.f34371a = str;
        }
    }

    public abstract b a();

    public b addNullTopic() {
        this.f34369b.add(new c());
        return a();
    }

    public b addOptionalTopics(String... strArr) {
        this.f34369b.add(new C0497b(strArr));
        return a();
    }

    public b addSingleTopic(String str) {
        this.f34369b.add(new c(str));
        return a();
    }

    public List<a> getTopics() {
        return this.f34369b;
    }
}
