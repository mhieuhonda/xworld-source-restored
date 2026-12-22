package com.sharp.photopicker;

import com.sharp.photopicker.beans.Photo;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class DataHolder {
    private static DataHolder instance;
    Map<String, WeakReference<List<Photo>>> data = new HashMap();

    public static DataHolder getInstance() {
        if (instance == null) {
            instance = new DataHolder();
        }
        return instance;
    }

    public List<Photo> retrieve(String str) {
        WeakReference<List<Photo>> weakReference = this.data.get(str);
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void save(String str, List<Photo> list) {
        this.data.put(str, new WeakReference<>(list));
    }
}
