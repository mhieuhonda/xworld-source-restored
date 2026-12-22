package pro.xworld.app;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.collection.r;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    public class a implements Comparator {
        @Override // java.util.Comparator
        public int compare(Long l10, Long l11) {
            return l10.compareTo(l11);
        }
    }

    public static int[] getReadPosition(Context context, long j10) {
        String str = "position_" + j10;
        String str2 = "y_" + j10;
        SharedPreferences sharedPreferences = context.getSharedPreferences("article_read_position.conf", 0);
        return new int[]{sharedPreferences.getInt(str, 0), sharedPreferences.getInt(str2, 0)};
    }

    public static void removeAll(Context context) {
        context.getSharedPreferences("article_read_position.conf", 0).edit().clear().apply();
    }

    public static void resizeStores(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("article_read_position.conf", 0);
        int i10 = sharedPreferences.getInt("total", 0);
        if (i10 < 200) {
            return;
        }
        int i11 = i10 / 2;
        Map<String, ?> all = sharedPreferences.getAll();
        System.currentTimeMillis();
        r rVar = new r();
        LinkedList<Long> linkedList = new LinkedList();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            if (key.startsWith("time")) {
                String strSubstring = key.substring(key.indexOf("_") + 1, key.length());
                Long l10 = (Long) entry.getValue();
                long jLongValue = l10.longValue();
                linkedList.add(l10);
                rVar.put(jLongValue, strSubstring);
            }
        }
        Collections.sort(linkedList, new a());
        linkedList.toString();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        int i12 = 0;
        for (Long l11 : linkedList) {
            i12++;
            if (i12 > i11 || i12 >= linkedList.size()) {
                break;
            }
            String str = (String) rVar.get(l11.longValue());
            String str2 = "y_" + str;
            editorEdit.remove("position_" + str).remove(str2).remove("time_" + str);
        }
        editorEdit.putInt("total", Math.max(i10 - i11, 0));
        editorEdit.apply();
        System.currentTimeMillis();
    }

    public static void saveReadPosition(Context context, long j10, int i10, int i11) {
        String str = "position_" + j10;
        String str2 = "y_" + j10;
        String str3 = "time_" + j10;
        SharedPreferences sharedPreferences = context.getSharedPreferences("article_read_position.conf", 0);
        int i12 = sharedPreferences.getInt("total", 0);
        if (!sharedPreferences.contains(str)) {
            i12++;
        }
        sharedPreferences.edit().putInt(str, i10).putInt(str2, i11).putLong(str3, System.currentTimeMillis()).putInt("total", i12).apply();
        if (i12 > 200) {
            resizeStores(context);
        }
    }
}
