package org.apache.commons.sudcompress.archivers.zip;

import j$.util.Objects;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class ZipSplitReadOnlySeekableByteChannel extends h0.i {
    private static final int ZIP_SPLIT_SIGNATURE_LENGTH = 4;
    private final ByteBuffer zipSplitSignatureByteBuffer;

    public static class ZipSplitSegmentComparator implements Comparator<File>, Serializable {
        private static final long serialVersionUID = 20200123;

        private ZipSplitSegmentComparator() {
        }

        @Override // java.util.Comparator
        public int compare(File file, File file2) {
            String strSubstring;
            String path = file.getPath();
            String strSubstring2 = "";
            if (path == null) {
                strSubstring = null;
            } else {
                String name = new File(path).getName();
                int iLastIndexOf = name.lastIndexOf(46);
                strSubstring = iLastIndexOf < 0 ? "" : name.substring(iLastIndexOf + 1);
            }
            String path2 = file2.getPath();
            if (path2 == null) {
                strSubstring2 = null;
            } else {
                String name2 = new File(path2).getName();
                int iLastIndexOf2 = name2.lastIndexOf(46);
                if (iLastIndexOf2 >= 0) {
                    strSubstring2 = name2.substring(iLastIndexOf2 + 1);
                }
            }
            if (!strSubstring.startsWith("z")) {
                return -1;
            }
            if (strSubstring2.startsWith("z")) {
                return Integer.valueOf(Integer.parseInt(strSubstring.substring(1))).compareTo(Integer.valueOf(Integer.parseInt(strSubstring2.substring(1))));
            }
            return 1;
        }
    }

    public ZipSplitReadOnlySeekableByteChannel(List<SeekableByteChannel> list) throws IOException {
        super(list);
        this.zipSplitSignatureByteBuffer = ByteBuffer.allocate(4);
        assertSplitSignature(list);
    }

    private void assertSplitSignature(List<SeekableByteChannel> list) throws IOException {
        SeekableByteChannel seekableByteChannelA = h0.b.a(list.get(0));
        seekableByteChannelA.position(0L);
        this.zipSplitSignatureByteBuffer.rewind();
        seekableByteChannelA.read(this.zipSplitSignatureByteBuffer);
        if (new ZipLong(this.zipSplitSignatureByteBuffer.array()).equals(ZipLong.DD_SIG)) {
            seekableByteChannelA.position(0L);
        } else {
            seekableByteChannelA.position(0L);
            throw new IOException("The first zip split segment does not begin with split zip file signature");
        }
    }

    public static SeekableByteChannel buildFromLastSplitSegment(File file) throws IOException {
        String strSubstring;
        String name;
        String canonicalPath = file.getCanonicalPath();
        if (canonicalPath == null) {
            strSubstring = null;
        } else {
            String name2 = new File(canonicalPath).getName();
            int iLastIndexOf = name2.lastIndexOf(46);
            strSubstring = iLastIndexOf < 0 ? "" : name2.substring(iLastIndexOf + 1);
        }
        if (!strSubstring.equalsIgnoreCase("zip")) {
            throw new IllegalArgumentException("The extension of last zip split segment should be .zip");
        }
        File parentFile = file.getParentFile();
        String canonicalPath2 = file.getCanonicalPath();
        if (canonicalPath2 == null) {
            name = null;
        } else {
            name = new File(canonicalPath2).getName();
            int iLastIndexOf2 = name.lastIndexOf(46);
            if (iLastIndexOf2 >= 0) {
                name = name.substring(0, iLastIndexOf2);
            }
        }
        ArrayList arrayList = new ArrayList();
        Pattern patternCompile = Pattern.compile(Pattern.quote(name) + ".[zZ][0-9]+");
        File[] fileArrListFiles = parentFile.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (patternCompile.matcher(file2.getName()).matches()) {
                    arrayList.add(file2);
                }
            }
        }
        Collections.sort(arrayList, new ZipSplitSegmentComparator());
        return forFiles(file, arrayList);
    }

    public static SeekableByteChannel forFiles(File... fileArr) {
        ArrayList arrayList = new ArrayList();
        Objects.requireNonNull(fileArr, "files must not be null");
        for (File file : fileArr) {
            arrayList.add(Files.newByteChannel(file.toPath(), StandardOpenOption.READ));
        }
        return arrayList.size() == 1 ? h0.b.a(arrayList.get(0)) : new ZipSplitReadOnlySeekableByteChannel(arrayList);
    }

    public static SeekableByteChannel forOrderedSeekableByteChannels(SeekableByteChannel... seekableByteChannelArr) {
        Objects.requireNonNull(seekableByteChannelArr, "channels must not be null");
        return seekableByteChannelArr.length == 1 ? seekableByteChannelArr[0] : new ZipSplitReadOnlySeekableByteChannel(Arrays.asList(seekableByteChannelArr));
    }

    public static SeekableByteChannel forOrderedSeekableByteChannels(SeekableByteChannel seekableByteChannel, Iterable<SeekableByteChannel> iterable) {
        Objects.requireNonNull(iterable, "channels");
        Objects.requireNonNull(seekableByteChannel, "lastSegmentChannel");
        ArrayList arrayList = new ArrayList();
        Iterator<SeekableByteChannel> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(h0.b.a(it.next()));
        }
        arrayList.add(seekableByteChannel);
        return forOrderedSeekableByteChannels((SeekableByteChannel[]) arrayList.toArray(new SeekableByteChannel[arrayList.size()]));
    }

    public static SeekableByteChannel forFiles(File file, Iterable<File> iterable) {
        Objects.requireNonNull(iterable, "files");
        Objects.requireNonNull(file, "lastSegmentFile");
        ArrayList arrayList = new ArrayList();
        Iterator<File> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add(file);
        return forFiles((File[]) arrayList.toArray(new File[arrayList.size()]));
    }
}
