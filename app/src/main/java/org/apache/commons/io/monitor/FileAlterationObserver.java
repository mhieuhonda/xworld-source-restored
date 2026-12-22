package org.apache.commons.io.monitor;

import androidx.appcompat.app.d0;
import he.d;
import java.io.File;
import java.io.FileFilter;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.commons.io.IOCase;
import org.apache.commons.io.comparator.NameFileComparator;

/* JADX INFO: loaded from: classes7.dex */
public class FileAlterationObserver implements Serializable {
    private static final long serialVersionUID = 1185122225658782848L;
    private final Comparator<File> comparator;
    private final FileFilter fileFilter;
    private final List<a> listeners;
    private final FileEntry rootEntry;

    public FileAlterationObserver(String str) {
        this(new File(str));
    }

    private FileEntry createFileEntry(FileEntry fileEntry, File file) {
        FileEntry fileEntryNewChildInstance = fileEntry.newChildInstance(file);
        fileEntryNewChildInstance.refresh(file);
        fileEntryNewChildInstance.setChildren(doListFiles(file, fileEntryNewChildInstance));
        return fileEntryNewChildInstance;
    }

    private void doCreate(FileEntry fileEntry) {
        Iterator<a> it = this.listeners.iterator();
        if (it.hasNext()) {
            d0.a(it.next());
            if (fileEntry.isDirectory()) {
                fileEntry.getFile();
                throw null;
            }
            fileEntry.getFile();
            throw null;
        }
        for (FileEntry fileEntry2 : fileEntry.getChildren()) {
            doCreate(fileEntry2);
        }
    }

    private void doDelete(FileEntry fileEntry) {
        Iterator<a> it = this.listeners.iterator();
        if (it.hasNext()) {
            d0.a(it.next());
            if (fileEntry.isDirectory()) {
                fileEntry.getFile();
                throw null;
            }
            fileEntry.getFile();
            throw null;
        }
    }

    private FileEntry[] doListFiles(File file, FileEntry fileEntry) {
        File[] fileArrListFiles = listFiles(file);
        FileEntry[] fileEntryArr = fileArrListFiles.length > 0 ? new FileEntry[fileArrListFiles.length] : FileEntry.EMPTY_ENTRIES;
        for (int i10 = 0; i10 < fileArrListFiles.length; i10++) {
            fileEntryArr[i10] = createFileEntry(fileEntry, fileArrListFiles[i10]);
        }
        return fileEntryArr;
    }

    private void doMatch(FileEntry fileEntry, File file) {
        if (fileEntry.refresh(file)) {
            Iterator<a> it = this.listeners.iterator();
            if (it.hasNext()) {
                d0.a(it.next());
                if (!fileEntry.isDirectory()) {
                    throw null;
                }
                throw null;
            }
        }
    }

    private File[] listFiles(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory()) {
            FileFilter fileFilter = this.fileFilter;
            fileArrListFiles = fileFilter == null ? file.listFiles() : file.listFiles(fileFilter);
        } else {
            fileArrListFiles = null;
        }
        if (fileArrListFiles == null) {
            fileArrListFiles = d.EMPTY_FILE_ARRAY;
        }
        Comparator<File> comparator = this.comparator;
        if (comparator != null && fileArrListFiles.length > 1) {
            Arrays.sort(fileArrListFiles, comparator);
        }
        return fileArrListFiles;
    }

    public void addListener(a aVar) {
        if (aVar != null) {
            this.listeners.add(aVar);
        }
    }

    public void checkAndNotify() {
        Iterator<a> it = this.listeners.iterator();
        if (it.hasNext()) {
            d0.a(it.next());
            throw null;
        }
        File file = this.rootEntry.getFile();
        if (file.exists()) {
            FileEntry fileEntry = this.rootEntry;
            checkAndNotify(fileEntry, fileEntry.getChildren(), listFiles(file));
        } else if (this.rootEntry.isExists()) {
            FileEntry fileEntry2 = this.rootEntry;
            checkAndNotify(fileEntry2, fileEntry2.getChildren(), d.EMPTY_FILE_ARRAY);
        }
        Iterator<a> it2 = this.listeners.iterator();
        if (it2.hasNext()) {
            d0.a(it2.next());
            throw null;
        }
    }

    public void destroy() throws Exception {
    }

    public File getDirectory() {
        return this.rootEntry.getFile();
    }

    public FileFilter getFileFilter() {
        return this.fileFilter;
    }

    public Iterable<a> getListeners() {
        return this.listeners;
    }

    public void initialize() throws Exception {
        FileEntry fileEntry = this.rootEntry;
        fileEntry.refresh(fileEntry.getFile());
        this.rootEntry.setChildren(doListFiles(this.rootEntry.getFile(), this.rootEntry));
    }

    public void removeListener(a aVar) {
        if (aVar != null) {
            while (this.listeners.remove(aVar)) {
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("[file='");
        sb2.append(getDirectory().getPath());
        sb2.append('\'');
        if (this.fileFilter != null) {
            sb2.append(", ");
            sb2.append(this.fileFilter.toString());
        }
        sb2.append(", listeners=");
        sb2.append(this.listeners.size());
        sb2.append("]");
        return sb2.toString();
    }

    public FileAlterationObserver(String str, FileFilter fileFilter) {
        this(new File(str), fileFilter);
    }

    public FileAlterationObserver(String str, FileFilter fileFilter, IOCase iOCase) {
        this(new File(str), fileFilter, iOCase);
    }

    public FileAlterationObserver(File file) {
        this(file, (FileFilter) null);
    }

    public FileAlterationObserver(File file, FileFilter fileFilter) {
        this(file, fileFilter, (IOCase) null);
    }

    public FileAlterationObserver(File file, FileFilter fileFilter, IOCase iOCase) {
        this(new FileEntry(file), fileFilter, iOCase);
    }

    public FileAlterationObserver(FileEntry fileEntry, FileFilter fileFilter, IOCase iOCase) {
        this.listeners = new CopyOnWriteArrayList();
        if (fileEntry != null) {
            if (fileEntry.getFile() != null) {
                this.rootEntry = fileEntry;
                this.fileFilter = fileFilter;
                if (iOCase != null && !iOCase.equals(IOCase.SYSTEM)) {
                    if (iOCase.equals(IOCase.INSENSITIVE)) {
                        this.comparator = NameFileComparator.NAME_INSENSITIVE_COMPARATOR;
                        return;
                    } else {
                        this.comparator = NameFileComparator.NAME_COMPARATOR;
                        return;
                    }
                }
                this.comparator = NameFileComparator.NAME_SYSTEM_COMPARATOR;
                return;
            }
            throw new IllegalArgumentException("Root directory is missing");
        }
        throw new IllegalArgumentException("Root entry is missing");
    }

    private void checkAndNotify(FileEntry fileEntry, FileEntry[] fileEntryArr, File[] fileArr) {
        FileEntry[] fileEntryArr2 = fileArr.length > 0 ? new FileEntry[fileArr.length] : FileEntry.EMPTY_ENTRIES;
        int i10 = 0;
        for (FileEntry fileEntry2 : fileEntryArr) {
            while (i10 < fileArr.length && this.comparator.compare(fileEntry2.getFile(), fileArr[i10]) > 0) {
                FileEntry fileEntryCreateFileEntry = createFileEntry(fileEntry, fileArr[i10]);
                fileEntryArr2[i10] = fileEntryCreateFileEntry;
                doCreate(fileEntryCreateFileEntry);
                i10++;
            }
            if (i10 < fileArr.length && this.comparator.compare(fileEntry2.getFile(), fileArr[i10]) == 0) {
                doMatch(fileEntry2, fileArr[i10]);
                checkAndNotify(fileEntry2, fileEntry2.getChildren(), listFiles(fileArr[i10]));
                fileEntryArr2[i10] = fileEntry2;
                i10++;
            } else {
                checkAndNotify(fileEntry2, fileEntry2.getChildren(), d.EMPTY_FILE_ARRAY);
                doDelete(fileEntry2);
            }
        }
        while (i10 < fileArr.length) {
            FileEntry fileEntryCreateFileEntry2 = createFileEntry(fileEntry, fileArr[i10]);
            fileEntryArr2[i10] = fileEntryCreateFileEntry2;
            doCreate(fileEntryCreateFileEntry2);
            i10++;
        }
        fileEntry.setChildren(fileEntryArr2);
    }
}
