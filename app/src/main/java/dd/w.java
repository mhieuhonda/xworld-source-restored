package dd;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.l0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface w {

    @NotNull
    public static final a Builtins = a.f24160a;

    @NotNull
    String serialNameForJson(@NotNull ad.f fVar, int i10, @NotNull String str);

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f24160a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final w f24161b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final w f24162c = new C0352a();

        /* JADX INFO: renamed from: dd.w$a$a, reason: collision with other inner class name */
        public static final class C0352a implements w {
            @Override // dd.w
            public String serialNameForJson(ad.f descriptor, int i10, String serialName) {
                Intrinsics.checkNotNullParameter(descriptor, "descriptor");
                Intrinsics.checkNotNullParameter(serialName, "serialName");
                return a.f24160a.a(serialName, '-');
            }

            public String toString() {
                return "kotlinx.serialization.json.JsonNamingStrategy.KebabCase";
            }
        }

        public static final class b implements w {
            @Override // dd.w
            public String serialNameForJson(ad.f descriptor, int i10, String serialName) {
                Intrinsics.checkNotNullParameter(descriptor, "descriptor");
                Intrinsics.checkNotNullParameter(serialName, "serialName");
                return a.f24160a.a(serialName, '_');
            }

            public String toString() {
                return "kotlinx.serialization.json.JsonNamingStrategy.SnakeCase";
            }
        }

        public final String a(String str, char c10) {
            StringBuilder sb2 = new StringBuilder(str.length() * 2);
            Character chValueOf = null;
            int i10 = 0;
            for (int i11 = 0; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (Character.isUpperCase(cCharAt)) {
                    if (i10 == 0 && sb2.length() > 0 && l0.last(sb2) != c10) {
                        sb2.append(c10);
                    }
                    if (chValueOf != null) {
                        sb2.append(chValueOf.charValue());
                    }
                    i10++;
                    chValueOf = Character.valueOf(Character.toLowerCase(cCharAt));
                } else {
                    if (chValueOf != null) {
                        if (i10 > 1 && Character.isLetter(cCharAt)) {
                            sb2.append(c10);
                        }
                        sb2.append(chValueOf.charValue());
                        chValueOf = null;
                        i10 = 0;
                    }
                    sb2.append(cCharAt);
                }
            }
            if (chValueOf != null) {
                sb2.append(chValueOf.charValue());
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        @NotNull
        public final w getKebabCase() {
            return f24162c;
        }

        @NotNull
        public final w getSnakeCase() {
            return f24161b;
        }

        public static /* synthetic */ void getKebabCase$annotations() {
        }

        public static /* synthetic */ void getSnakeCase$annotations() {
        }
    }
}
