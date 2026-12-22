package com.xb.library.stats;

import com.xb.library.stats.StatsHelper;
import he.f;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class MemoryLogCache implements StatsHelper.ILogStore {
    private static final String LTAG = "Stats MemoryLog";
    private StringBuffer storeLog = new StringBuffer();
    private Hashtable<String, String> uploadLogs = new Hashtable<>();
    private Hashtable<String, String> uploadingLogs = new Hashtable<>();

    private void writeLine(String str) {
        if (this.storeLog.length() > 0) {
            this.storeLog.append(f.LINE_SEPARATOR_UNIX);
        }
        this.storeLog.append(str);
    }

    @Override // com.xb.library.stats.StatsHelper.ILogStore
    public String getUploadLogName() {
        if (this.uploadLogs.size() > 0) {
            return this.uploadLogs.keys().nextElement();
        }
        return null;
    }

    @Override // com.xb.library.stats.StatsHelper.ILogStore
    public List<String> getUploadLogNames() {
        ArrayList arrayList = new ArrayList();
        Enumeration<String> enumerationKeys = this.uploadLogs.keys();
        while (enumerationKeys.hasMoreElements()) {
            arrayList.add(enumerationKeys.nextElement());
        }
        return arrayList;
    }

    @Override // com.xb.library.stats.StatsHelper.ILogStore
    public String getUploadingLog(String str) {
        return this.uploadingLogs.get(str);
    }

    @Override // com.xb.library.stats.StatsHelper.ILogStore
    public synchronized boolean insertLog(int i10, String str) {
        try {
            if (this.storeLog.length() > StatsHelper.MAX_LOG_FILE_LENGTH) {
                transStore2Upload();
                StatsHelper.startUpload();
            }
            writeLine(str);
        } catch (Throwable th2) {
            throw th2;
        }
        return true;
    }

    @Override // com.xb.library.stats.StatsHelper.ILogStore
    public boolean recover2Upload(String str) {
        String strRemove = this.uploadingLogs.remove(str);
        if (strRemove == null) {
            return false;
        }
        this.uploadLogs.put(str, strRemove);
        return true;
    }

    @Override // com.xb.library.stats.StatsHelper.ILogStore
    public boolean removeUploadingLog(String str) {
        return this.uploadLogs.remove(str) != null;
    }

    @Override // com.xb.library.stats.StatsHelper.ILogStore
    public boolean trans2Uploading(String str) {
        String strRemove = this.uploadLogs.remove(str);
        if (strRemove == null) {
            return false;
        }
        this.uploadingLogs.put(str, strRemove);
        return true;
    }

    @Override // com.xb.library.stats.StatsHelper.ILogStore
    public boolean transStore2Upload() {
        if (this.storeLog.length() <= 0) {
            return false;
        }
        String string = this.storeLog.toString();
        StringBuffer stringBuffer = this.storeLog;
        stringBuffer.delete(0, stringBuffer.length());
        this.uploadLogs.put(System.currentTimeMillis() + ":" + string.length(), string);
        return true;
    }
}
