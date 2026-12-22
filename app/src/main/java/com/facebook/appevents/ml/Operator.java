package com.facebook.appevents.ml;

import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u001b\u0010\b\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0007¢\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0007J \u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J+\u0010\u000f\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0013H\u0007J\u0018\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0013H\u0007J\u0018\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0007J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u001e"}, d2 = {"Lcom/facebook/appevents/ml/Operator;", "", "()V", "addmv", "", "x", "Lcom/facebook/appevents/ml/MTensor;", "b", "concatenate", "tensors", "", "([Lcom/facebook/appevents/ml/MTensor;)Lcom/facebook/appevents/ml/MTensor;", "conv1D", "w", "dense", "embedding", "texts", "", "seqLength", "", "([Ljava/lang/String;ILcom/facebook/appevents/ml/MTensor;)Lcom/facebook/appevents/ml/MTensor;", "flatten", "startDim", "maxPool1D", "poolSize", "mul", "relu", "softmax", "transpose2D", "transpose3D", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Operator {

    @NotNull
    public static final Operator INSTANCE = new Operator();

    private Operator() {
    }

    public static final void addmv(@NotNull MTensor x10, @NotNull MTensor b10) {
        if (CrashShieldHandler.isObjectCrashing(Operator.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            Intrinsics.checkNotNullParameter(b10, "b");
            int shape = x10.getShape(0);
            int shape2 = x10.getShape(1);
            int shape3 = x10.getShape(2);
            float[] data = x10.getData();
            float[] data2 = b10.getData();
            if (shape <= 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (shape2 > 0) {
                    int i12 = 0;
                    while (true) {
                        int i13 = i12 + 1;
                        if (shape3 > 0) {
                            int i14 = 0;
                            while (true) {
                                int i15 = i14 + 1;
                                int i16 = (i10 * shape2 * shape3) + (i12 * shape3) + i14;
                                data[i16] = data[i16] + data2[i14];
                                if (i15 >= shape3) {
                                    break;
                                } else {
                                    i14 = i15;
                                }
                            }
                        }
                        if (i13 >= shape2) {
                            break;
                        } else {
                            i12 = i13;
                        }
                    }
                }
                if (i11 >= shape) {
                    return;
                } else {
                    i10 = i11;
                }
            }
        } catch (Throwable th2) {
            CrashShieldHandler.handleThrowable(th2, Operator.class);
        }
    }

    @NotNull
    public static final MTensor concatenate(@NotNull MTensor[] tensors) {
        int shape;
        if (CrashShieldHandler.isObjectCrashing(Operator.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(tensors, "tensors");
            int i10 = 0;
            int shape2 = tensors[0].getShape(0);
            int length = tensors.length - 1;
            if (length >= 0) {
                int i11 = 0;
                shape = 0;
                while (true) {
                    int i12 = i11 + 1;
                    shape += tensors[i11].getShape(1);
                    if (i12 > length) {
                        break;
                    }
                    i11 = i12;
                }
            } else {
                shape = 0;
            }
            MTensor mTensor = new MTensor(new int[]{shape2, shape});
            float[] data = mTensor.getData();
            if (shape2 > 0) {
                int i13 = 0;
                while (true) {
                    int i14 = i13 + 1;
                    int i15 = i13 * shape;
                    int length2 = tensors.length - 1;
                    if (length2 >= 0) {
                        int i16 = i10;
                        while (true) {
                            int i17 = i16 + 1;
                            float[] data2 = tensors[i16].getData();
                            int shape3 = tensors[i16].getShape(1);
                            System.arraycopy(data2, i13 * shape3, data, i15, shape3);
                            i15 += shape3;
                            if (i17 > length2) {
                                break;
                            }
                            i16 = i17;
                        }
                    }
                    if (i14 >= shape2) {
                        break;
                    }
                    i13 = i14;
                    i10 = 0;
                }
            }
            return mTensor;
        } catch (Throwable th2) {
            CrashShieldHandler.handleThrowable(th2, Operator.class);
            return null;
        }
    }

    @NotNull
    public static final MTensor conv1D(@NotNull MTensor x10, @NotNull MTensor w10) {
        MTensor mTensor;
        float[] fArr;
        float[] fArr2;
        MTensor mTensor2 = null;
        if (CrashShieldHandler.isObjectCrashing(Operator.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            Intrinsics.checkNotNullParameter(w10, "w");
            int i10 = 0;
            int shape = x10.getShape(0);
            int shape2 = x10.getShape(1);
            int shape3 = x10.getShape(2);
            int shape4 = w10.getShape(0);
            int i11 = (shape2 - shape4) + 1;
            int shape5 = w10.getShape(2);
            MTensor mTensor3 = new MTensor(new int[]{shape, i11, shape5});
            float[] data = x10.getData();
            float[] data2 = mTensor3.getData();
            float[] data3 = w10.getData();
            if (shape > 0) {
                int i12 = 0;
                while (true) {
                    int i13 = i12 + 1;
                    if (shape5 > 0) {
                        int i14 = i10;
                        while (true) {
                            int i15 = i14 + 1;
                            if (i11 > 0) {
                                int i16 = 0;
                                while (true) {
                                    mTensor = mTensor2;
                                    int i17 = i16 + 1;
                                    float f10 = 0.0f;
                                    if (shape4 > 0) {
                                        int i18 = 0;
                                        while (true) {
                                            fArr = data;
                                            int i19 = i18 + 1;
                                            if (shape3 > 0) {
                                                int i20 = 0;
                                                while (true) {
                                                    fArr2 = data3;
                                                    int i21 = i20 + 1;
                                                    try {
                                                        f10 += fArr[(shape2 * shape3 * i12) + ((i18 + i16) * shape3) + i20] * fArr2[(((i18 * shape3) + i20) * shape5) + i14];
                                                        if (i21 >= shape3) {
                                                            break;
                                                        }
                                                        i20 = i21;
                                                        data3 = fArr2;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        CrashShieldHandler.handleThrowable(th, Operator.class);
                                                        return mTensor;
                                                    }
                                                }
                                            } else {
                                                fArr2 = data3;
                                            }
                                            if (i19 >= shape4) {
                                                break;
                                            }
                                            data3 = fArr2;
                                            i18 = i19;
                                            data = fArr;
                                        }
                                    } else {
                                        fArr = data;
                                        fArr2 = data3;
                                    }
                                    data2[(i11 * shape5 * i12) + (i16 * shape5) + i14] = f10;
                                    if (i17 >= i11) {
                                        break;
                                    }
                                    data = fArr;
                                    data3 = fArr2;
                                    i16 = i17;
                                    mTensor2 = mTensor;
                                }
                            } else {
                                fArr = data;
                                fArr2 = data3;
                                mTensor = mTensor2;
                            }
                            if (i15 >= shape5) {
                                break;
                            }
                            data = fArr;
                            data3 = fArr2;
                            i14 = i15;
                            mTensor2 = mTensor;
                        }
                    } else {
                        fArr = data;
                        fArr2 = data3;
                        mTensor = mTensor2;
                    }
                    if (i13 >= shape) {
                        break;
                    }
                    data = fArr;
                    data3 = fArr2;
                    i12 = i13;
                    mTensor2 = mTensor;
                    i10 = 0;
                }
            }
            return mTensor3;
        } catch (Throwable th3) {
            th = th3;
            mTensor = null;
        }
    }

    @NotNull
    public static final MTensor dense(@NotNull MTensor x10, @NotNull MTensor w10, @NotNull MTensor b10) {
        if (CrashShieldHandler.isObjectCrashing(Operator.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            Intrinsics.checkNotNullParameter(w10, "w");
            Intrinsics.checkNotNullParameter(b10, "b");
            int shape = x10.getShape(0);
            int shape2 = b10.getShape(0);
            MTensor mTensorMul = mul(x10, w10);
            float[] data = b10.getData();
            float[] data2 = mTensorMul.getData();
            if (shape > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    if (shape2 > 0) {
                        int i12 = 0;
                        while (true) {
                            int i13 = i12 + 1;
                            int i14 = (i10 * shape2) + i12;
                            data2[i14] = data2[i14] + data[i12];
                            if (i13 >= shape2) {
                                break;
                            }
                            i12 = i13;
                        }
                    }
                    if (i11 >= shape) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return mTensorMul;
        } catch (Throwable th2) {
            CrashShieldHandler.handleThrowable(th2, Operator.class);
            return null;
        }
    }

    @NotNull
    public static final MTensor embedding(@NotNull String[] texts, int seqLength, @NotNull MTensor w10) {
        if (CrashShieldHandler.isObjectCrashing(Operator.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(texts, "texts");
            Intrinsics.checkNotNullParameter(w10, "w");
            int length = texts.length;
            int shape = w10.getShape(1);
            MTensor mTensor = new MTensor(new int[]{length, seqLength, shape});
            float[] data = mTensor.getData();
            float[] data2 = w10.getData();
            if (length > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    int[] iArrVectorize = Utils.INSTANCE.vectorize(texts[i10], seqLength);
                    if (seqLength > 0) {
                        int i12 = 0;
                        while (true) {
                            int i13 = i12 + 1;
                            System.arraycopy(data2, iArrVectorize[i12] * shape, data, (shape * seqLength * i10) + (i12 * shape), shape);
                            if (i13 >= seqLength) {
                                break;
                            }
                            i12 = i13;
                        }
                    }
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return mTensor;
        } catch (Throwable th2) {
            CrashShieldHandler.handleThrowable(th2, Operator.class);
            return null;
        }
    }

    public static final void flatten(@NotNull MTensor x10, int startDim) {
        if (CrashShieldHandler.isObjectCrashing(Operator.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            if (startDim >= x10.getShapeSize()) {
                return;
            }
            int shapeSize = x10.getShapeSize();
            int shape = 1;
            if (startDim < shapeSize) {
                int i10 = startDim;
                while (true) {
                    int i11 = i10 + 1;
                    shape *= x10.getShape(i10);
                    if (i11 >= shapeSize) {
                        break;
                    } else {
                        i10 = i11;
                    }
                }
            }
            int[] iArr = new int[startDim + 1];
            if (startDim > 0) {
                int i12 = 0;
                while (true) {
                    int i13 = i12 + 1;
                    iArr[i12] = x10.getShape(i12);
                    if (i13 >= startDim) {
                        break;
                    } else {
                        i12 = i13;
                    }
                }
            }
            iArr[startDim] = shape;
            x10.reshape(iArr);
        } catch (Throwable th2) {
            CrashShieldHandler.handleThrowable(th2, Operator.class);
        }
    }

    @NotNull
    public static final MTensor maxPool1D(@NotNull MTensor x10, int poolSize) {
        MTensor mTensor;
        float[] fArr;
        MTensor mTensor2 = null;
        if (CrashShieldHandler.isObjectCrashing(Operator.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            int i10 = 0;
            int shape = x10.getShape(0);
            int shape2 = x10.getShape(1);
            int shape3 = x10.getShape(2);
            int i11 = (shape2 - poolSize) + 1;
            MTensor mTensor3 = new MTensor(new int[]{shape, i11, shape3});
            float[] data = x10.getData();
            float[] data2 = mTensor3.getData();
            if (shape > 0) {
                int i12 = 0;
                while (true) {
                    int i13 = i12 + 1;
                    if (shape3 > 0) {
                        int i14 = i10;
                        while (true) {
                            int i15 = i14 + 1;
                            if (i11 > 0) {
                                int i16 = i10;
                                while (true) {
                                    int i17 = i16 + 1;
                                    int i18 = i16 * shape3;
                                    int i19 = (i12 * i11 * shape3) + i18 + i14;
                                    int i20 = (i12 * shape2 * shape3) + i18 + i14;
                                    data2[i19] = Float.MIN_VALUE;
                                    if (poolSize > 0) {
                                        int i21 = 0;
                                        while (true) {
                                            mTensor = mTensor2;
                                            int i22 = i21 + 1;
                                            fArr = data;
                                            try {
                                                data2[i19] = Math.max(data2[i19], fArr[i20 + (i21 * shape3)]);
                                                if (i22 >= poolSize) {
                                                    break;
                                                }
                                                data = fArr;
                                                i21 = i22;
                                                mTensor2 = mTensor;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                CrashShieldHandler.handleThrowable(th, Operator.class);
                                                return mTensor;
                                            }
                                        }
                                    } else {
                                        fArr = data;
                                        mTensor = mTensor2;
                                    }
                                    if (i17 >= i11) {
                                        break;
                                    }
                                    data = fArr;
                                    i16 = i17;
                                    mTensor2 = mTensor;
                                }
                            } else {
                                fArr = data;
                                mTensor = mTensor2;
                            }
                            if (i15 >= shape3) {
                                break;
                            }
                            data = fArr;
                            i14 = i15;
                            mTensor2 = mTensor;
                            i10 = 0;
                        }
                    } else {
                        fArr = data;
                        mTensor = mTensor2;
                    }
                    if (i13 >= shape) {
                        break;
                    }
                    data = fArr;
                    i12 = i13;
                    mTensor2 = mTensor;
                    i10 = 0;
                }
            }
            return mTensor3;
        } catch (Throwable th3) {
            th = th3;
            mTensor = mTensor2;
        }
    }

    @NotNull
    public static final MTensor mul(@NotNull MTensor x10, @NotNull MTensor w10) {
        if (CrashShieldHandler.isObjectCrashing(Operator.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            Intrinsics.checkNotNullParameter(w10, "w");
            int i10 = 0;
            int shape = x10.getShape(0);
            int shape2 = w10.getShape(0);
            int shape3 = w10.getShape(1);
            MTensor mTensor = new MTensor(new int[]{shape, shape3});
            float[] data = x10.getData();
            float[] data2 = w10.getData();
            float[] data3 = mTensor.getData();
            if (shape > 0) {
                int i11 = 0;
                while (true) {
                    int i12 = i11 + 1;
                    if (shape3 > 0) {
                        int i13 = i10;
                        while (true) {
                            int i14 = i13 + 1;
                            int i15 = (i11 * shape3) + i13;
                            data3[i15] = 0.0f;
                            if (shape2 > 0) {
                                int i16 = i10;
                                while (true) {
                                    int i17 = i16 + 1;
                                    data3[i15] = data3[i15] + (data[(i11 * shape2) + i16] * data2[(i16 * shape3) + i13]);
                                    if (i17 >= shape2) {
                                        break;
                                    }
                                    i16 = i17;
                                }
                            }
                            if (i14 >= shape3) {
                                break;
                            }
                            i13 = i14;
                            i10 = 0;
                        }
                    }
                    if (i12 >= shape) {
                        break;
                    }
                    i11 = i12;
                    i10 = 0;
                }
            }
            return mTensor;
        } catch (Throwable th2) {
            CrashShieldHandler.handleThrowable(th2, Operator.class);
            return null;
        }
    }

    public static final void relu(@NotNull MTensor x10) {
        if (CrashShieldHandler.isObjectCrashing(Operator.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            float[] data = x10.getData();
            int length = data.length - 1;
            if (length < 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (data[i10] < 0.0f) {
                    data[i10] = 0.0f;
                }
                if (i11 > length) {
                    return;
                } else {
                    i10 = i11;
                }
            }
        } catch (Throwable th2) {
            CrashShieldHandler.handleThrowable(th2, Operator.class);
        }
    }

    public static final void softmax(@NotNull MTensor x10) {
        if (CrashShieldHandler.isObjectCrashing(Operator.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            int i10 = 0;
            int shape = x10.getShape(0);
            int shape2 = x10.getShape(1);
            float[] data = x10.getData();
            if (shape <= 0) {
                return;
            }
            while (true) {
                int i11 = i10 + 1;
                int i12 = i10 * shape2;
                int i13 = i12 + shape2;
                float f10 = Float.MIN_VALUE;
                if (i12 < i13) {
                    int i14 = i12;
                    while (true) {
                        int i15 = i14 + 1;
                        float f11 = data[i14];
                        if (f11 > f10) {
                            f10 = f11;
                        }
                        if (i15 >= i13) {
                            break;
                        } else {
                            i14 = i15;
                        }
                    }
                }
                float f12 = 0.0f;
                if (i12 < i13) {
                    int i16 = i12;
                    while (true) {
                        int i17 = i16 + 1;
                        float fExp = (float) Math.exp(data[i16] - f10);
                        data[i16] = fExp;
                        f12 += fExp;
                        if (i17 >= i13) {
                            break;
                        } else {
                            i16 = i17;
                        }
                    }
                }
                if (i12 < i13) {
                    while (true) {
                        int i18 = i12 + 1;
                        data[i12] = data[i12] / f12;
                        if (i18 >= i13) {
                            break;
                        } else {
                            i12 = i18;
                        }
                    }
                }
                if (i11 >= shape) {
                    return;
                } else {
                    i10 = i11;
                }
            }
        } catch (Throwable th2) {
            CrashShieldHandler.handleThrowable(th2, Operator.class);
        }
    }

    @NotNull
    public static final MTensor transpose2D(@NotNull MTensor x10) {
        if (CrashShieldHandler.isObjectCrashing(Operator.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            int shape = x10.getShape(0);
            int shape2 = x10.getShape(1);
            MTensor mTensor = new MTensor(new int[]{shape2, shape});
            float[] data = x10.getData();
            float[] data2 = mTensor.getData();
            if (shape > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    if (shape2 > 0) {
                        int i12 = 0;
                        while (true) {
                            int i13 = i12 + 1;
                            data2[(i12 * shape) + i10] = data[(i10 * shape2) + i12];
                            if (i13 >= shape2) {
                                break;
                            }
                            i12 = i13;
                        }
                    }
                    if (i11 >= shape) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return mTensor;
        } catch (Throwable th2) {
            CrashShieldHandler.handleThrowable(th2, Operator.class);
            return null;
        }
    }

    @NotNull
    public static final MTensor transpose3D(@NotNull MTensor x10) {
        if (CrashShieldHandler.isObjectCrashing(Operator.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            int shape = x10.getShape(0);
            int shape2 = x10.getShape(1);
            int shape3 = x10.getShape(2);
            MTensor mTensor = new MTensor(new int[]{shape3, shape2, shape});
            float[] data = x10.getData();
            float[] data2 = mTensor.getData();
            if (shape > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    if (shape2 > 0) {
                        int i12 = 0;
                        while (true) {
                            int i13 = i12 + 1;
                            if (shape3 > 0) {
                                int i14 = 0;
                                while (true) {
                                    int i15 = i14 + 1;
                                    data2[(i14 * shape * shape2) + (i12 * shape) + i10] = data[(i10 * shape2 * shape3) + (i12 * shape3) + i14];
                                    if (i15 >= shape3) {
                                        break;
                                    }
                                    i14 = i15;
                                }
                            }
                            if (i13 >= shape2) {
                                break;
                            }
                            i12 = i13;
                        }
                    }
                    if (i11 >= shape) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return mTensor;
        } catch (Throwable th2) {
            CrashShieldHandler.handleThrowable(th2, Operator.class);
            return null;
        }
    }
}
