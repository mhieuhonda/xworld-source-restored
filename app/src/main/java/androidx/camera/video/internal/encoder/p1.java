package androidx.camera.video.internal.encoder;

/* JADX INFO: loaded from: classes.dex */
public abstract class p1 {
    public static final int VIDEO_COLOR_RANGE_UNSPECIFIED = 0;
    public static final int VIDEO_COLOR_STANDARD_UNSPECIFIED = 0;
    public static final int VIDEO_COLOR_TRANSFER_UNSPECIFIED = 0;
    public static final p1 ENCODER_DATA_SPACE_UNSPECIFIED = create(0, 0, 0);
    public static final p1 ENCODER_DATA_SPACE_BT709 = create(1, 3, 2);
    public static final p1 ENCODER_DATA_SPACE_SRGB = create(1, 3, 1);
    public static final p1 ENCODER_DATA_SPACE_BT2020_HLG = create(6, 7, 1);
    public static final p1 ENCODER_DATA_SPACE_BT2020_PQ = create(6, 6, 1);

    public static p1 create(int i10, int i11, int i12) {
        return new f(i10, i11, i12);
    }

    public abstract int getRange();

    public abstract int getStandard();

    public abstract int getTransfer();
}
