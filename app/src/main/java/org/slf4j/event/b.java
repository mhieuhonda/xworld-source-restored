package org.slf4j.event;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    public final String key;
    public final Object value;

    public b(String str, Object obj) {
        this.key = str;
        this.value = obj;
    }

    public String toString() {
        return String.valueOf(this.key) + "=\"" + String.valueOf(this.value) + "\"";
    }
}
