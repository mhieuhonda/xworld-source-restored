package androidx.core.app;

import android.app.Person;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.share.internal.ShareConstants;
import j$.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f12291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f12292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f12294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12296f;

    public static class a {
        public static k0 a(PersistableBundle persistableBundle) {
            return new c().setName(persistableBundle.getString("name")).setUri(persistableBundle.getString(ShareConstants.MEDIA_URI)).setKey(persistableBundle.getString(v8.a.DID_METHOD_KEY)).setBot(persistableBundle.getBoolean("isBot")).setImportant(persistableBundle.getBoolean("isImportant")).build();
        }

        public static PersistableBundle b(k0 k0Var) {
            PersistableBundle persistableBundle = new PersistableBundle();
            CharSequence charSequence = k0Var.f12291a;
            persistableBundle.putString("name", charSequence != null ? charSequence.toString() : null);
            persistableBundle.putString(ShareConstants.MEDIA_URI, k0Var.f12293c);
            persistableBundle.putString(v8.a.DID_METHOD_KEY, k0Var.f12294d);
            persistableBundle.putBoolean("isBot", k0Var.f12295e);
            persistableBundle.putBoolean("isImportant", k0Var.f12296f);
            return persistableBundle;
        }
    }

    public static class b {
        public static k0 a(Person person) {
            return new c().setName(person.getName()).setIcon(person.getIcon() != null ? IconCompat.createFromIcon(person.getIcon()) : null).setUri(person.getUri()).setKey(person.getKey()).setBot(person.isBot()).setImportant(person.isImportant()).build();
        }

        public static Person b(k0 k0Var) {
            return new Person.Builder().setName(k0Var.getName()).setIcon(k0Var.getIcon() != null ? k0Var.getIcon().toIcon() : null).setUri(k0Var.getUri()).setKey(k0Var.getKey()).setBot(k0Var.isBot()).setImportant(k0Var.isImportant()).build();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CharSequence f12297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public IconCompat f12298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f12299c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f12300d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f12301e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f12302f;

        public c() {
        }

        @NonNull
        public k0 build() {
            return new k0(this);
        }

        @NonNull
        public c setBot(boolean z10) {
            this.f12301e = z10;
            return this;
        }

        @NonNull
        public c setIcon(IconCompat iconCompat) {
            this.f12298b = iconCompat;
            return this;
        }

        @NonNull
        public c setImportant(boolean z10) {
            this.f12302f = z10;
            return this;
        }

        @NonNull
        public c setKey(String str) {
            this.f12300d = str;
            return this;
        }

        @NonNull
        public c setName(CharSequence charSequence) {
            this.f12297a = charSequence;
            return this;
        }

        @NonNull
        public c setUri(String str) {
            this.f12299c = str;
            return this;
        }

        public c(k0 k0Var) {
            this.f12297a = k0Var.f12291a;
            this.f12298b = k0Var.f12292b;
            this.f12299c = k0Var.f12293c;
            this.f12300d = k0Var.f12294d;
            this.f12301e = k0Var.f12295e;
            this.f12302f = k0Var.f12296f;
        }
    }

    public k0(c cVar) {
        this.f12291a = cVar.f12297a;
        this.f12292b = cVar.f12298b;
        this.f12293c = cVar.f12299c;
        this.f12294d = cVar.f12300d;
        this.f12295e = cVar.f12301e;
        this.f12296f = cVar.f12302f;
    }

    @NonNull
    public static k0 fromAndroidPerson(@NonNull Person person) {
        return b.a(person);
    }

    @NonNull
    public static k0 fromBundle(@NonNull Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("icon");
        return new c().setName(bundle.getCharSequence("name")).setIcon(bundle2 != null ? IconCompat.createFromBundle(bundle2) : null).setUri(bundle.getString(ShareConstants.MEDIA_URI)).setKey(bundle.getString(v8.a.DID_METHOD_KEY)).setBot(bundle.getBoolean("isBot")).setImportant(bundle.getBoolean("isImportant")).build();
    }

    @NonNull
    public static k0 fromPersistableBundle(@NonNull PersistableBundle persistableBundle) {
        return a.a(persistableBundle);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        String key = getKey();
        String key2 = k0Var.getKey();
        return (key == null && key2 == null) ? Objects.equals(Objects.toString(getName()), Objects.toString(k0Var.getName())) && Objects.equals(getUri(), k0Var.getUri()) && Boolean.valueOf(isBot()).equals(Boolean.valueOf(k0Var.isBot())) && Boolean.valueOf(isImportant()).equals(Boolean.valueOf(k0Var.isImportant())) : Objects.equals(key, key2);
    }

    public IconCompat getIcon() {
        return this.f12292b;
    }

    public String getKey() {
        return this.f12294d;
    }

    public CharSequence getName() {
        return this.f12291a;
    }

    public String getUri() {
        return this.f12293c;
    }

    public int hashCode() {
        String key = getKey();
        return key != null ? key.hashCode() : Objects.hash(getName(), getUri(), Boolean.valueOf(isBot()), Boolean.valueOf(isImportant()));
    }

    public boolean isBot() {
        return this.f12295e;
    }

    public boolean isImportant() {
        return this.f12296f;
    }

    @NonNull
    public String resolveToLegacyUri() {
        String str = this.f12293c;
        if (str != null) {
            return str;
        }
        if (this.f12291a == null) {
            return "";
        }
        return "name:" + ((Object) this.f12291a);
    }

    @NonNull
    public Person toAndroidPerson() {
        return b.b(this);
    }

    @NonNull
    public c toBuilder() {
        return new c(this);
    }

    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f12291a);
        IconCompat iconCompat = this.f12292b;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.toBundle() : null);
        bundle.putString(ShareConstants.MEDIA_URI, this.f12293c);
        bundle.putString(v8.a.DID_METHOD_KEY, this.f12294d);
        bundle.putBoolean("isBot", this.f12295e);
        bundle.putBoolean("isImportant", this.f12296f);
        return bundle;
    }

    @NonNull
    public PersistableBundle toPersistableBundle() {
        return a.b(this);
    }
}
