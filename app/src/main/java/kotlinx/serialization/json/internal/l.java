package kotlinx.serialization.json.internal;

import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l {

    @NotNull
    public static final byte[] CHAR_TO_TOKEN;

    @NotNull
    public static final char[] ESCAPE_2_CHAR;

    @NotNull
    public static final l INSTANCE;

    static {
        l lVar = new l();
        INSTANCE = lVar;
        ESCAPE_2_CHAR = new char[117];
        CHAR_TO_TOKEN = new byte[WebSocketProtocol.PAYLOAD_SHORT];
        lVar.f();
        lVar.e();
    }

    public final void a(char c10, char c11) {
        b(c10, c11);
    }

    public final void b(int i10, char c10) {
        if (c10 != 'u') {
            ESCAPE_2_CHAR[c10] = (char) i10;
        }
    }

    public final void c(char c10, byte b10) {
        d(c10, b10);
    }

    public final void d(int i10, byte b10) {
        CHAR_TO_TOKEN[i10] = b10;
    }

    public final void e() {
        for (int i10 = 0; i10 < 33; i10++) {
            d(i10, (byte) 127);
        }
        d(9, (byte) 3);
        d(10, (byte) 3);
        d(13, (byte) 3);
        d(32, (byte) 3);
        c(b.COMMA, (byte) 4);
        c(b.COLON, (byte) 5);
        c(b.BEGIN_OBJ, (byte) 6);
        c(b.END_OBJ, (byte) 7);
        c(b.BEGIN_LIST, (byte) 8);
        c(b.END_LIST, (byte) 9);
        c('\"', (byte) 1);
        c('\\', (byte) 2);
    }

    public final void f() {
        for (int i10 = 0; i10 < 32; i10++) {
            b(i10, b.UNICODE_ESC);
        }
        b(8, 'b');
        b(9, 't');
        b(10, 'n');
        b(12, 'f');
        b(13, 'r');
        a('/', '/');
        a('\"', '\"');
        a('\\', '\\');
    }
}
