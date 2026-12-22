package androidx.camera.core.impl;

import android.util.ArrayMap;
import android.util.Pair;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class s3 {
    public static final String CAMERAX_USER_TAG_PREFIX = "android.hardware.camera2.CaptureRequest.setTag.CX";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s3 f2871a = new s3(new ArrayMap());
    protected final Map<String, Object> mTagMap;

    public s3(Map<String, Object> map) {
        this.mTagMap = map;
    }

    public static s3 create(Pair<String, Object> pair) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put((String) pair.first, pair.second);
        return new s3(arrayMap);
    }

    public static s3 emptyBundle() {
        return f2871a;
    }

    public static s3 from(s3 s3Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : s3Var.listKeys()) {
            arrayMap.put(str, s3Var.getTag(str));
        }
        return new s3(arrayMap);
    }

    public Object getTag(String str) {
        return this.mTagMap.get(str);
    }

    public Set<String> listKeys() {
        return this.mTagMap.keySet();
    }

    public final String toString() {
        return CAMERAX_USER_TAG_PREFIX;
    }
}
