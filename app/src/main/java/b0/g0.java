package b0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends Handler {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final q0 f16042Suddo;

    public g0(Looper looper, q0 q0Var) {
        super(looper);
        this.f16042Suddo = q0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            this.f16042Suddo.Sudfor++;
            return;
        }
        if (i10 == 1) {
            this.f16042Suddo.Sudint++;
            return;
        }
        if (i10 == 2) {
            q0 q0Var = this.f16042Suddo;
            long j10 = message.arg1;
            int i11 = q0Var.Sudlong + 1;
            q0Var.Sudlong = i11;
            long j11 = q0Var.Sudtry + j10;
            q0Var.Sudtry = j11;
            q0Var.f16058Sudchar = j11 / ((long) i11);
            return;
        }
        if (i10 == 3) {
            q0 q0Var2 = this.f16042Suddo;
            long j12 = message.arg1;
            q0Var2.Sudthis++;
            long j13 = q0Var2.Sudbyte + j12;
            q0Var2.Sudbyte = j13;
            q0Var2.Sudelse = j13 / ((long) q0Var2.Sudlong);
            return;
        }
        if (i10 != 4) {
            b.f16022Sudchar.post(new z(message));
            return;
        }
        q0 q0Var3 = this.f16042Suddo;
        Long l10 = (Long) message.obj;
        q0Var3.Sudgoto++;
        long jLongValue = l10.longValue() + q0Var3.Sudnew;
        q0Var3.Sudnew = jLongValue;
        q0Var3.Sudcase = jLongValue / ((long) q0Var3.Sudgoto);
    }
}
