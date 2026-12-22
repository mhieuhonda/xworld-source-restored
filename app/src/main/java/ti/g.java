package ti;

import com.sensorsdata.analytics.android.autotrack.aop.AppAopHelper;
import java.io.PrintStream;

/* JADX INFO: loaded from: classes7.dex */
public class g implements e {
    @Override // ti.e
    @Deprecated
    public void exit(int i10) {
        AppAopHelper.onAppExit();
        System.exit(i10);
    }

    @Override // ti.e
    public PrintStream out() {
        return System.out;
    }
}
