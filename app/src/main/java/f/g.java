package f;

import android.os.Handler;
import android.os.Looper;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.WebSocket;
import tech.sud.base.utils.BytesUtils;
import tech.sud.base.utils.CrcChecker;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public WebSocket Sudcase;
    public final String Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final String f24607Sudif;
    public final long Sudint;
    public final n0.b Sudnew;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final String f24606Suddo = "SudGIP ".concat(g.class.getSimpleName());
    public final AtomicBoolean Sudtry = new AtomicBoolean(false);
    public final Handler Sudbyte = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public final b f24605Sudchar = new b(this);

    public g(String str, String str2, String str3, long j10, n0.b bVar) {
        this.f24607Sudif = str;
        this.Sudfor = str3;
        this.Sudint = j10;
        this.Sudnew = bVar;
    }

    public final void Suddo() {
        SudLogger.d(this.f24606Suddo, "getGateToken curIsRunning:" + this.Sudtry.get());
        LogUtils.file("SudGIPWebSocket", "getGateToken curIsRunning:" + this.Sudtry.get());
        if (this.Sudtry.get()) {
            xo.a aVar = new xo.a();
            aVar.f47779Suddo = this.f24607Sudif;
            d.c.f23804Sudif.Suddo(aVar, new a(this));
        }
    }

    public final void Suddo(long j10) {
        SudLogger.d(this.f24606Suddo, "delayGetGateToken curIsRunning:" + this.Sudtry.get());
        LogUtils.file("SudGIPWebSocket", "delayGetGateToken curIsRunning:" + this.Sudtry.get());
        if (this.Sudtry.get()) {
            this.Sudbyte.removeCallbacks(this.f24605Sudchar);
            this.Sudbyte.postDelayed(this.f24605Sudchar, j10);
        }
    }

    public final void Suddo(byte[] bArr) {
        j1.b bVar;
        if (bArr != null && bArr.length != 0) {
            if (bArr.length < 12) {
                SudLogger.d(this.f24606Suddo, "WebSocket后端发的数组长度不对,length:" + bArr.length);
                LogUtils.file("SudGIPWebSocket", "WebSocket后端发的数组长度不对,length:" + bArr.length);
                return;
            }
            byte[] bArr2 = new byte[4];
            System.arraycopy(bArr, 0, bArr2, 0, 4);
            int iBytesToInt = BytesUtils.bytesToInt(bArr2);
            byte[] bArr3 = new byte[2];
            System.arraycopy(bArr, 4, bArr3, 0, 2);
            short sBytesToShort = BytesUtils.bytesToShort(bArr3);
            byte[] bArr4 = new byte[2];
            System.arraycopy(bArr, 6, bArr4, 0, 2);
            short sBytesToShort2 = BytesUtils.bytesToShort(bArr4);
            Locale locale = Locale.US;
            String str = "parseWebSocketMessage magic:" + iBytesToInt + " version:" + ((int) sBytesToShort) + " cmd:" + ((int) sBytesToShort2);
            SudLogger.d(this.f24606Suddo, str);
            LogUtils.file("SudGIPWebSocket", str);
            if (sBytesToShort2 == 1001) {
                if (bArr.length > 12) {
                    byte[] bArr5 = new byte[4];
                    System.arraycopy(bArr, 8, bArr5, 0, 4);
                    int length = bArr.length - 12;
                    byte[] bArr6 = new byte[length];
                    System.arraycopy(bArr, 12, bArr6, 0, length);
                    CrcChecker.check(bArr5, bArr6);
                    String str2 = new String(bArr6, StandardCharsets.UTF_8);
                    n0.b bVar2 = this.Sudnew;
                    if (bVar2 == null || (bVar = bVar2.f33314Suddo.Sudpublic) == null || bVar.Sudelse == null) {
                        return;
                    }
                    SudLogger.d(bVar.f29651Suddo, "onRoomChatMessage:".concat(str2));
                    LogUtils.file("AiAgentImpl", "onRoomChatMessage:".concat(str2));
                    bVar.Sudelse.onRoomChatMessage(str2);
                    return;
                }
                SudLogger.d(this.f24606Suddo, "WebSocket后端发的数组长度不对,length:" + bArr.length);
                LogUtils.file("SudGIPWebSocket", "WebSocket后端发的数组长度不对,length:" + bArr.length);
                return;
            }
            return;
        }
        SudLogger.d(this.f24606Suddo, "WebSocket后端发的数组为空");
        LogUtils.file("SudGIPWebSocket", "WebSocket后端发的数组为空");
    }
}
