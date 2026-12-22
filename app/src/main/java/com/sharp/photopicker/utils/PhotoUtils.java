package com.sharp.photopicker.utils;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.sharp.photopicker.R;
import com.sharp.photopicker.beans.Photo;
import com.sharp.photopicker.beans.PhotoFolder;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import xd.m;

/* JADX INFO: loaded from: classes3.dex */
public class PhotoUtils {
    public static int LIMIT_PUBLISH_VIDEO_DURATION = 360;
    public static int LIMIT_PUBLISH_VIDEO_MIN_DURATION = 3;
    public static int LIMIT_PUBLISH_VIDEO_SIZE = 204800;

    public static Map<String, PhotoFolder> getAll(Context context) {
        HashMap map = new HashMap();
        map.putAll(getPhotos(context));
        for (Map.Entry<String, PhotoFolder> entry : getVideos(context).entrySet()) {
            if (map.get(entry.getKey()) != null) {
                ((PhotoFolder) map.get(entry.getKey())).getPhotoList().addAll(entry.getValue().getPhotoList());
            } else {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            Collections.sort(((PhotoFolder) it.next()).getPhotoList(), new Comparator<Photo>() { // from class: com.sharp.photopicker.utils.PhotoUtils.1
                @Override // java.util.Comparator
                public int compare(Photo photo, Photo photo2) {
                    if (photo.isCamera()) {
                        return 1;
                    }
                    if (photo2.isCamera()) {
                        return -1;
                    }
                    return Long.compare(photo2.getModifiedDate(), photo.getModifiedDate());
                }
            });
        }
        return map;
    }

    public static Map<String, PhotoFolder> getPhotos(Context context) {
        Cursor cursor;
        File parentFile;
        String string;
        int i10;
        int i11;
        String str;
        int i12;
        int i13;
        HashMap map = new HashMap();
        String string2 = context.getResources().getString(R.string.all_pic);
        PhotoFolder photoFolder = new PhotoFolder();
        photoFolder.setName(string2);
        photoFolder.setDirPath(string2);
        photoFolder.setPhotoList(new ArrayList());
        map.put(string2, photoFolder);
        String str2 = string2;
        int i14 = 29;
        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, Build.VERSION.SDK_INT >= 29 ? new String[]{"_id", "relative_path", "mime_type", "width", "height", "date_modified"} : new String[]{"_id", "_data", "mime_type", "width", "height", "date_modified"}, "mime_type in(?, ?, ?, ?)", new String[]{"image/jpeg", "image/png", "image/jpg", "image/gif"}, "date_modified desc");
        if (cursorQuery == null) {
            return map;
        }
        int columnIndex = cursorQuery.getColumnIndex("relative_path");
        int columnIndex2 = cursorQuery.getColumnIndex("_data");
        int columnIndex3 = cursorQuery.getColumnIndex("mime_type");
        int columnIndex4 = cursorQuery.getColumnIndex("width");
        int columnIndex5 = cursorQuery.getColumnIndex("height");
        int columnIndex6 = cursorQuery.getColumnIndex("date_modified");
        if (cursorQuery.moveToFirst()) {
            while (true) {
                Uri uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, cursorQuery.getLong(cursorQuery.getColumnIndex("_id")));
                if (Build.VERSION.SDK_INT >= i14) {
                    parentFile = new File(cursorQuery.getString(columnIndex));
                    string = uriWithAppendedId.toString();
                } else {
                    String string3 = cursorQuery.getString(columnIndex2);
                    parentFile = new File(string3).getParentFile();
                    string = m.SCHEME + string3;
                }
                if (parentFile == null) {
                    cursor = cursorQuery;
                    i10 = columnIndex2;
                    i11 = columnIndex;
                    i13 = columnIndex4;
                    str = str2;
                    i12 = columnIndex3;
                } else {
                    String string4 = cursorQuery.getString(columnIndex3);
                    int i15 = cursorQuery.getInt(columnIndex4);
                    int i16 = cursorQuery.getInt(columnIndex5);
                    i10 = columnIndex2;
                    i11 = columnIndex;
                    long j10 = cursorQuery.getLong(columnIndex6);
                    String absolutePath = parentFile.getAbsolutePath();
                    if (map.containsKey(absolutePath)) {
                        Photo photo = new Photo(string);
                        photo.setMimeType(string4);
                        photo.setWidth(i15);
                        photo.setHeight(i16);
                        photo.setModifiedDate(j10);
                        ((PhotoFolder) map.get(absolutePath)).getPhotoList().add(photo);
                        String str3 = str2;
                        ((PhotoFolder) map.get(str3)).getPhotoList().add(photo);
                        cursor = cursorQuery;
                        str = str3;
                        i12 = columnIndex3;
                        i13 = columnIndex4;
                    } else {
                        cursor = cursorQuery;
                        str = str2;
                        PhotoFolder photoFolder2 = new PhotoFolder();
                        i12 = columnIndex3;
                        ArrayList arrayList = new ArrayList();
                        i13 = columnIndex4;
                        Photo photo2 = new Photo(string);
                        photo2.setMimeType(string4);
                        photo2.setWidth(i15);
                        photo2.setHeight(i16);
                        photo2.setModifiedDate(j10);
                        arrayList.add(photo2);
                        photoFolder2.setPhotoList(arrayList);
                        photoFolder2.setDirPath(absolutePath);
                        photoFolder2.setName(absolutePath.substring(absolutePath.lastIndexOf(File.separator) + 1, absolutePath.length()));
                        map.put(absolutePath, photoFolder2);
                        ((PhotoFolder) map.get(str)).getPhotoList().add(photo2);
                    }
                }
                if (!cursor.moveToNext()) {
                    break;
                }
                columnIndex = i11;
                columnIndex2 = i10;
                cursorQuery = cursor;
                columnIndex3 = i12;
                columnIndex4 = i13;
                str2 = str;
                i14 = 29;
            }
        } else {
            cursor = cursorQuery;
        }
        cursor.close();
        return map;
    }

    public static Map<String, PhotoFolder> getVideos(Context context) {
        Cursor cursor;
        Map<String, PhotoFolder> map;
        File parentFile;
        String string;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        String str;
        int i16;
        String str2;
        int i17;
        HashMap map2 = new HashMap();
        String string2 = context.getResources().getString(R.string.all_pic);
        PhotoFolder photoFolder = new PhotoFolder();
        photoFolder.setName(string2);
        photoFolder.setDirPath(string2);
        photoFolder.setPhotoList(new ArrayList());
        map2.put(string2, photoFolder);
        String str3 = string2;
        Map<String, PhotoFolder> map3 = map2;
        int i18 = 29;
        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, Build.VERSION.SDK_INT >= 29 ? new String[]{"_id", "relative_path", "mime_type", "width", "height", "date_modified", "duration", "_size"} : new String[]{"_id", "_data", "mime_type", "width", "height", "date_modified", "duration", "_size"}, "mime_type in(?)", new String[]{"video/mp4"}, "date_modified desc");
        if (cursorQuery == null) {
            return map3;
        }
        int columnIndex = cursorQuery.getColumnIndex("relative_path");
        int columnIndex2 = cursorQuery.getColumnIndex("_data");
        int columnIndex3 = cursorQuery.getColumnIndex("duration");
        int columnIndex4 = cursorQuery.getColumnIndex("_size");
        int columnIndex5 = cursorQuery.getColumnIndex("mime_type");
        int columnIndex6 = cursorQuery.getColumnIndex("width");
        int columnIndex7 = cursorQuery.getColumnIndex("height");
        int columnIndex8 = cursorQuery.getColumnIndex("date_modified");
        if (cursorQuery.moveToFirst()) {
            String str4 = "_id";
            while (true) {
                Uri uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, cursorQuery.getLong(cursorQuery.getColumnIndex(str4)));
                long j10 = cursorQuery.getLong(columnIndex3);
                if (Build.VERSION.SDK_INT >= i18) {
                    parentFile = new File(cursorQuery.getString(columnIndex));
                    string = uriWithAppendedId.toString();
                } else {
                    String string3 = cursorQuery.getString(columnIndex2);
                    parentFile = new File(string3).getParentFile();
                    string = m.SCHEME + string3;
                }
                if (parentFile == null || j10 < 100) {
                    i10 = columnIndex5;
                    cursor = cursorQuery;
                    i11 = columnIndex2;
                    i12 = columnIndex;
                    i13 = columnIndex3;
                    i14 = columnIndex4;
                    i15 = columnIndex6;
                    str = str4;
                    map = map3;
                    i16 = columnIndex7;
                    str2 = str3;
                    i17 = columnIndex8;
                } else {
                    int i19 = columnIndex2;
                    long j11 = cursorQuery.getLong(columnIndex4);
                    i12 = columnIndex;
                    String string4 = cursorQuery.getString(columnIndex5);
                    i10 = columnIndex5;
                    int i20 = cursorQuery.getInt(columnIndex6);
                    i13 = columnIndex3;
                    int i21 = cursorQuery.getInt(columnIndex7);
                    i14 = columnIndex4;
                    i15 = columnIndex6;
                    long j12 = cursorQuery.getLong(columnIndex8);
                    String absolutePath = parentFile.getAbsolutePath();
                    cursor = cursorQuery;
                    map = map3;
                    if (map.containsKey(absolutePath)) {
                        i16 = columnIndex7;
                        Photo photo = new Photo(string);
                        photo.setDuration(j10);
                        photo.setMimeType(string4);
                        photo.setLength(j11);
                        photo.setWidth(i20);
                        photo.setHeight(i21);
                        photo.setModifiedDate(j12);
                        map.get(absolutePath).getPhotoList().add(photo);
                        String str5 = str3;
                        map.get(str5).getPhotoList().add(photo);
                        str2 = str5;
                        i17 = columnIndex8;
                        str = str4;
                        i11 = i19;
                    } else {
                        i16 = columnIndex7;
                        str2 = str3;
                        i17 = columnIndex8;
                        PhotoFolder photoFolder2 = new PhotoFolder();
                        str = str4;
                        ArrayList arrayList = new ArrayList();
                        i11 = i19;
                        Photo photo2 = new Photo(string);
                        photo2.setDuration(j10);
                        photo2.setLength(j11);
                        photo2.setMimeType(string4);
                        photo2.setWidth(i20);
                        photo2.setHeight(i21);
                        photo2.setModifiedDate(j12);
                        arrayList.add(photo2);
                        photoFolder2.setPhotoList(arrayList);
                        photoFolder2.setDirPath(absolutePath);
                        photoFolder2.setName(absolutePath.substring(absolutePath.lastIndexOf(File.separator) + 1, absolutePath.length()));
                        map.put(absolutePath, photoFolder2);
                        map.get(str2).getPhotoList().add(photo2);
                    }
                }
                if (!cursor.moveToNext()) {
                    break;
                }
                columnIndex = i12;
                columnIndex5 = i10;
                columnIndex3 = i13;
                columnIndex4 = i14;
                columnIndex8 = i17;
                columnIndex6 = i15;
                str4 = str;
                columnIndex2 = i11;
                i18 = 29;
                str3 = str2;
                columnIndex7 = i16;
                map3 = map;
                cursorQuery = cursor;
            }
        } else {
            cursor = cursorQuery;
            map = map3;
        }
        cursor.close();
        return map;
    }
}
