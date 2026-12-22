package org.bouncycastle.pqc.crypto.hqc;

import com.xiao.nicevideoplayer.NiceVideoPlayer;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;
import okhttp3.internal.http.HttpStatusCodesKt;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class f implements org.bouncycastle.crypto.f {
    public static final f hqc128 = new f("hqc-128", 17669, 46, lh.b.KyberPolyBytes, 16, 31, 15, 66, 75, 75, 16767881, 4, new int[]{89, 69, AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA, 116, 176, 117, NiceVideoPlayer.TYPE_IJK, 75, 73, 233, 242, 233, 65, 210, 21, 139, HttpStatusCodesKt.HTTP_EARLY_HINTS, 173, 67, 118, 105, 210, 174, IjkMediaMeta.FF_PROFILE_H264_HIGH_10, 74, 69, 228, 82, 255, 181, 1});
    public static final f hqc192 = new f("hqc-192", 35851, 56, 640, 24, 33, 16, 100, 114, 114, 16742417, 5, new int[]{45, 216, 239, 24, 253, 104, 27, 40, 107, 50, 163, 210, 227, 134, 224, 158, 119, 13, 158, 1, 238, 164, 82, 43, 15, 232, 246, 142, 50, 189, 29, 232, 1});
    public static final f hqc256 = new f("hqc-256", 57637, 90, 640, 32, 59, 29, 131, 149, 149, 16772367, 5, new int[]{49, 167, 49, 39, 200, 121, 124, 91, 240, 63, 148, 71, 150, 123, 87, 101, 32, 215, 159, 71, 201, 115, 97, 210, 186, 183, 141, 217, 123, 12, 31, 243, 180, 219, 152, 239, 99, 141, 4, 246, 191, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 8, 232, 47, 27, 141, 178, 130, 64, 124, 47, 39, 188, 216, 48, 199, 187, 1});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f35895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f35896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f35897k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f35898l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f35899m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d f35900n;

    public f(String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int[] iArr) {
        this.f35887a = str;
        this.f35888b = i10;
        this.f35889c = i11;
        this.f35890d = i12;
        this.f35891e = i13;
        this.f35893g = i15;
        this.f35894h = i16;
        this.f35895i = i17;
        this.f35896j = i18;
        this.f35899m = iArr;
        this.f35892f = i14;
        this.f35897k = i19;
        this.f35898l = i20;
        this.f35900n = new d(i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, iArr);
    }

    public String getName() {
        return this.f35887a;
    }

    public int getSessionKeySize() {
        return this.f35891e * 8;
    }
}
