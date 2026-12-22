package androidx.camera.core.impl;

import android.util.ArrayMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class x2 extends s3 {
    public x2(Map map) {
        super(map);
    }

    public static x2 create() {
        return new x2(new ArrayMap());
    }

    public static x2 from(s3 s3Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : s3Var.listKeys()) {
            arrayMap.put(str, s3Var.getTag(str));
        }
        return new x2(arrayMap);
    }

    public void addTagBundle(s3 s3Var) {
        Map<String, Object> map;
        Map<String, Object> map2 = this.mTagMap;
        if (map2 == null || (map = s3Var.mTagMap) == null) {
            return;
        }
        map2.putAll(map);
    }

    public void putTag(String str, Object obj) {
        this.mTagMap.put(str, obj);
    }
}
