package pro.xworld.app.ui.wallet;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import cn.a4;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Marker;
import pro.xworld.app.R$mipmap;
import pro.xworld.app.net.bean.TransferHistory;
import pro.xworld.app.utils.m2;

/* JADX INFO: loaded from: classes8.dex */
public final class a2 extends RecyclerView.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a4 f41045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DateFormat f41046b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(@NotNull a4 binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f41045a = binding;
        this.f41046b = new SimpleDateFormat("dd/MM HH:mm", Locale.getDefault());
    }

    public final void show(@NotNull TransferHistory history) {
        Intrinsics.checkNotNullParameter(history, "history");
        this.f41045a.reason.setText(history.getReason());
        String str = "";
        if (history.getUtcSecond() != null) {
            TextView textView = this.f41045a.date;
            DateFormat dateFormat = this.f41046b;
            Long utcSecond = history.getUtcSecond();
            Intrinsics.checkNotNull(utcSecond);
            textView.setText(dateFormat.format(new Date(utcSecond.longValue() * ((long) 1000))));
        } else {
            this.f41045a.date.setText("");
        }
        if (Intrinsics.areEqual(history.getDirection(), "in")) {
            this.f41045a.logo.setImageResource(R$mipmap.ic_wallet_record_transfer_in);
        } else if (Intrinsics.areEqual(history.getDirection(), "out")) {
            this.f41045a.logo.setImageResource(R$mipmap.ic_wallet_record_transfer_out);
        }
        Integer tokenType = history.getTokenType();
        String str2 = (tokenType != null && tokenType.intValue() == 0) ? "USDT" : (tokenType != null && tokenType.intValue() == 1) ? "WORLD" : (tokenType != null && tokenType.intValue() == 2) ? "BUILD" : "";
        String direction = history.getDirection();
        if (Intrinsics.areEqual(direction, "in")) {
            str = Marker.ANY_NON_NULL_MARKER;
        } else if (Intrinsics.areEqual(direction, "out")) {
            str = "-";
        }
        TextView textView2 = this.f41045a.tokenValue;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        Double ctokenValue = history.getCtokenValue();
        double dDoubleValue = androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
        sb2.append(m2.humanWalletNum(ctokenValue != null ? ctokenValue.doubleValue() : 0.0d, 4));
        sb2.append(org.apache.http.message.r.SP);
        sb2.append(str2);
        textView2.setText(sb2.toString());
        TextView textView3 = this.f41045a.usdtValue;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("≈$");
        Double usdtValue = history.getUsdtValue();
        if (usdtValue != null) {
            dDoubleValue = usdtValue.doubleValue();
        }
        sb3.append(m2.humanWalletNum(dDoubleValue, 4));
        sb3.append(" USD");
        textView3.setText(sb3.toString());
    }
}
