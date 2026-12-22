package pro.xworld.app.net.base;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u0000 \f*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0017\u0010\u0005\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\nH&¢\u0006\u0002\u0010\u000b¨\u0006\r"}, d2 = {"Lpro/xworld/app/net/base/ResponseParser;", o5.a.GPS_DIRECTION_TRUE, "", "<init>", "()V", "parse", "inputStream", "Ljava/io/InputStream;", "(Ljava/io/InputStream;)Ljava/lang/Object;", "response", "", "(Ljava/lang/String;)Ljava/lang/Object;", "Companion", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ResponseParser<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lpro/xworld/app/net/base/ResponseParser$Companion;", "", "<init>", "()V", "inputStream2String", "", "inputStream", "Ljava/io/InputStream;", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nResponseParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResponseParser.kt\npro/xworld/app/net/base/ResponseParser$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n1#2:48\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String inputStream2String(@NotNull InputStream inputStream) throws Throwable {
            BufferedReader bufferedReader;
            Throwable th2;
            Intrinsics.checkNotNullParameter(inputStream, "inputStream");
            char[] cArr = new char[1024];
            StringBuilder sb2 = new StringBuilder(1024);
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charset.forName("utf8")));
                while (true) {
                    try {
                        int i10 = bufferedReader.read(cArr);
                        if (i10 == -1) {
                            String string = sb2.toString();
                            Intrinsics.checkNotNull(string);
                            inputStream.close();
                            bufferedReader.close();
                            return string;
                        }
                        sb2.append(cArr, 0, i10);
                    } catch (Throwable th3) {
                        th2 = th3;
                        inputStream.close();
                        Intrinsics.checkNotNull(bufferedReader);
                        bufferedReader.close();
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                bufferedReader = null;
                th2 = th4;
            }
        }

        private Companion() {
        }
    }

    public final T parse(@NotNull InputStream inputStream) throws Exception {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        return parse(INSTANCE.inputStream2String(inputStream));
    }

    public abstract T parse(@NotNull String response) throws Exception;
}
