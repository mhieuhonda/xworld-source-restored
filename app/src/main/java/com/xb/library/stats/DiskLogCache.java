package com.xb.library.stats;

import android.util.Log;
import com.xb.library.stats.StatsHelper;
import he.d;
import he.f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DiskLogCache implements StatsHelper.ILogStore {
    private static final String LTAG = "Stats DiskLog";
    private static final int MAX_LOG_FILES = 20;
    private static final String SAVE_NAME = "store.txt";
    private static final String UPLOADING_NAME_SUFFIX = ".tmp";
    private static final String UPLOAD_NAME_PREFIX = "upload";
    private String mStoreFilePath;
    private String mStorePath;

    public DiskLogCache(boolean z10, String str, String str2) {
        this.mStorePath = str2;
        if (z10) {
            this.mStoreFilePath = this.mStorePath + File.separator + SAVE_NAME;
            return;
        }
        this.mStoreFilePath = this.mStorePath + File.separator + str + "_" + SAVE_NAME;
    }

    private List<File> getStoreFiles() {
        if (this.mStorePath == null) {
            return new ArrayList();
        }
        File file = new File(this.mStorePath);
        ArrayList arrayList = new ArrayList();
        if (file.exists()) {
            for (File file2 : file.listFiles()) {
                if (file2.getName().endsWith(SAVE_NAME)) {
                    arrayList.add(file2);
                }
            }
        }
        return arrayList;
    }

    private static File unusedUploadFile(String str) {
        File file;
        int i10 = 0;
        while (true) {
            if (i10 >= 20) {
                file = null;
                break;
            }
            file = new File(str + File.separator + String.format("%s_%d.txt", UPLOAD_NAME_PREFIX, Integer.valueOf(i10)));
            if (!file.exists()) {
                break;
            }
            i10++;
        }
        if (file != null) {
            return file;
        }
        new File(str + File.separator + String.format("%s_%d.txt", UPLOAD_NAME_PREFIX, 0)).delete();
        for (int i11 = 1; i11 < 20; i11++) {
            String str2 = String.format("%s_%d.txt", UPLOAD_NAME_PREFIX, Integer.valueOf(i11));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            String str3 = File.separator;
            sb2.append(str3);
            sb2.append(str2);
            File file2 = new File(sb2.toString());
            File file3 = new File(str + str3 + String.format("%s_%d.txt", UPLOAD_NAME_PREFIX, Integer.valueOf(i11 - 1)));
            if (file2.exists() && !file2.renameTo(file3)) {
                Log.e(LTAG, "rename: " + str2 + " failed.");
            }
        }
        return new File(str + File.separator + String.format("%s_%d.txt", UPLOAD_NAME_PREFIX, 19));
    }

    private static boolean writeLine(File file, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, true);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e10) {
            e = e10;
        }
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream);
            if (file.length() != 0) {
                outputStreamWriter.write(f.LINE_SEPARATOR_UNIX);
            }
            outputStreamWriter.write(str);
            outputStreamWriter.flush();
            outputStreamWriter.close();
            try {
                fileOutputStream.close();
                return true;
            } catch (IOException e11) {
                Log.e(LTAG, e11.getMessage());
                return true;
            }
        } catch (IOException e12) {
            e = e12;
            fileOutputStream2 = fileOutputStream;
            Log.e(LTAG, e.getMessage());
            if (fileOutputStream2 == null) {
                return false;
            }
            try {
                fileOutputStream2.close();
                return false;
            } catch (IOException e13) {
                Log.e(LTAG, e13.getMessage());
                return false;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e14) {
                    Log.e(LTAG, e14.getMessage());
                }
            }
            throw th;
        }
    }

    @Override // com.xb.library.stats.StatsHelper.ILogStore
    public String getUploadLogName() {
        if (this.mStorePath == null) {
            return null;
        }
        File file = new File(this.mStorePath);
        if (file.exists()) {
            for (File file2 : file.listFiles()) {
                if (file2.getName().startsWith(UPLOAD_NAME_PREFIX) && !file2.getName().endsWith(UPLOADING_NAME_SUFFIX)) {
                    return file2.getName();
                }
            }
        }
        return null;
    }

    @Override // com.xb.library.stats.StatsHelper.ILogStore
    public List<String> getUploadLogNames() {
        File[] fileArrListFiles;
        if (this.mStorePath == null) {
            return new ArrayList();
        }
        File file = new File(this.mStorePath);
        ArrayList arrayList = new ArrayList();
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.getName().startsWith(UPLOAD_NAME_PREFIX) && !file2.getName().endsWith(UPLOADING_NAME_SUFFIX)) {
                    arrayList.add(file2.getName());
                }
            }
        }
        return arrayList;
    }

    @Override // com.xb.library.stats.StatsHelper.ILogStore
    public String getUploadingLog(String str) {
        if (this.mStorePath == null) {
            return null;
        }
        try {
            return d.readFileToString(new File((this.mStorePath + File.separator + str) + UPLOADING_NAME_SUFFIX), Charset.defaultCharset());
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Override // com.xb.library.stats.StatsHelper.ILogStore
    public boolean insertLog(int i10, String str) {
        if (this.mStorePath == null) {
            Log.e(LTAG, "insertLog error: mStorePath is null");
            return false;
        }
        File file = new File(this.mStoreFilePath);
        if (file.exists() && file.length() > StatsHelper.MAX_LOG_FILE_LENGTH) {
            String.format("%s length is %d > %d, startUpload", file.getName(), Long.valueOf(file.length()), Long.valueOf(StatsHelper.MAX_LOG_FILE_LENGTH));
            transStore2Upload();
            StatsHelper.startUpload();
        }
        if (!file.exists() || file.isDirectory()) {
            try {
                if (!file.createNewFile()) {
                    return false;
                }
            } catch (IOException e10) {
                e10.printStackTrace();
                return false;
            }
        }
        return writeLine(file, str);
    }

    @Override // com.xb.library.stats.StatsHelper.ILogStore
    public boolean recover2Upload(String str) {
        if (this.mStorePath == null) {
            return false;
        }
        String str2 = this.mStorePath + File.separator + str;
        File file = new File(str2);
        File file2 = new File(str2 + UPLOADING_NAME_SUFFIX);
        boolean zRenameTo = file2.renameTo(file);
        if (zRenameTo) {
            return zRenameTo;
        }
        File fileUnusedUploadFile = unusedUploadFile(this.mStorePath);
        boolean zRenameTo2 = file2.renameTo(fileUnusedUploadFile);
        fileUnusedUploadFile.getName();
        return zRenameTo2;
    }

    @Override // com.xb.library.stats.StatsHelper.ILogStore
    public boolean removeUploadingLog(String str) {
        if (this.mStorePath == null) {
            return false;
        }
        return new File((this.mStorePath + File.separator + str) + UPLOADING_NAME_SUFFIX).delete();
    }

    @Override // com.xb.library.stats.StatsHelper.ILogStore
    public boolean trans2Uploading(String str) {
        if (this.mStorePath == null) {
            return false;
        }
        String str2 = this.mStorePath + File.separator + str;
        return new File(str2).renameTo(new File(str2 + UPLOADING_NAME_SUFFIX));
    }

    @Override // com.xb.library.stats.StatsHelper.ILogStore
    public boolean transStore2Upload() {
        boolean z10 = false;
        if (this.mStorePath == null) {
            return false;
        }
        Iterator<File> it = getStoreFiles().iterator();
        while (it.hasNext()) {
            if (transStore2Upload(it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    private boolean transStore2Upload(File file) {
        if (this.mStorePath == null || !file.exists()) {
            return false;
        }
        File fileUnusedUploadFile = unusedUploadFile(this.mStorePath);
        file.getName();
        fileUnusedUploadFile.getName();
        return file.renameTo(fileUnusedUploadFile);
    }
}
