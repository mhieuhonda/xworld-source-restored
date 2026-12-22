package g7;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class a0 implements n0 {
    public static final a0 INSTANCE = new a0();

    @Override // g7.n0
    public PointF parse(JsonReader jsonReader, float f10) throws IOException {
        return s.e(jsonReader, f10);
    }
}
