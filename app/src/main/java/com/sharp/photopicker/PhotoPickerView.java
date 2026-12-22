package com.sharp.photopicker;

import android.content.Context;
import android.os.AsyncTask;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import com.sharp.photopicker.adapters.PhotoAdapter;
import com.sharp.photopicker.beans.Photo;
import com.sharp.photopicker.beans.PhotoFolder;
import com.sharp.photopicker.utils.ImageLoader;
import com.sharp.photopicker.utils.PhotoUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class PhotoPickerView extends FrameLayout implements PhotoAdapter.PhotoClickCallBack {
    private static final String ALL_PHOTO = "所有图片";
    public static final int DEFAULT_NUM = 9;
    private static final int DEFAULT_NUM_COLUMNS = 3;
    private static final int DEFAULT_SPACING = 2;
    public static final String EXTRA_MAX_MUN = "max_num";
    public static final String EXTRA_SELECT_MODE = "select_mode";
    public static final String EXTRA_SHOW_CAMERA = "is_show_camera";
    public static final int MODE_MULTI = 1;
    public static final int MODE_SINGLE = 0;
    private static final String TAG = "PhotoPickerView";
    private AsyncTask getPhotosTask;
    private boolean mDestroyed;
    private Map<String, PhotoFolder> mFolderMap;
    protected GridView mGridView;
    private List<String> mInitPhotos;
    private boolean mIsShowCamera;
    private int mMaxNum;
    private int mNumColumns;
    private OnPhotoSelectedListener mOnPhotoSelectedListener;
    private PhotoAdapter mPhotoAdapter;
    private List<Photo> mPhotoLists;
    private ProgressBar mProgressBar;
    private ArrayList<String> mSelectList;
    private int mSelectMode;
    private int mSpacing;

    public interface OnPhotoSelectedListener {
        void onCameraClicked();

        void onPhotoSelected(List<String> list);
    }

    public PhotoPickerView(@NonNull Context context) {
        super(context);
        this.mIsShowCamera = false;
        this.mSelectMode = 0;
        this.mPhotoLists = new ArrayList();
        this.mSelectList = new ArrayList<>();
        this.mDestroyed = false;
        this.getPhotosTask = new AsyncTask() { // from class: com.sharp.photopicker.PhotoPickerView.1
            @Override // android.os.AsyncTask
            public Object doInBackground(Object[] objArr) {
                PhotoPickerView photoPickerView = PhotoPickerView.this;
                photoPickerView.mFolderMap = PhotoUtils.getPhotos(photoPickerView.getContext());
                return null;
            }

            @Override // android.os.AsyncTask
            public void onPostExecute(Object obj) {
                if (PhotoPickerView.this.mDestroyed) {
                    return;
                }
                PhotoPickerView.this.getPhotosSuccess();
            }

            @Override // android.os.AsyncTask
            public void onPreExecute() {
                PhotoPickerView.this.mProgressBar.setVisibility(0);
            }
        };
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getPhotosSuccess() {
        this.mProgressBar.setVisibility(4);
        this.mPhotoLists.addAll(this.mFolderMap.get(ALL_PHOTO).getPhotoList());
        PhotoAdapter photoAdapter = new PhotoAdapter(getContext(), this.mPhotoLists, this.mNumColumns, this.mSpacing);
        this.mPhotoAdapter = photoAdapter;
        photoAdapter.setIsShowCamera(this.mIsShowCamera);
        this.mPhotoAdapter.setSelectMode(this.mSelectMode);
        this.mPhotoAdapter.setMaxNum(this.mMaxNum);
        this.mPhotoAdapter.setPhotoClickCallBack(this);
        List<String> list = this.mInitPhotos;
        if (list != null && list.size() > 0) {
            this.mPhotoAdapter.setSelectedPhotos(this.mInitPhotos);
            this.mInitPhotos = null;
        }
        this.mGridView.setAdapter((ListAdapter) this.mPhotoAdapter);
        Set<String> setKeySet = this.mFolderMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (String str : setKeySet) {
            if (ALL_PHOTO.equals(str)) {
                PhotoFolder photoFolder = this.mFolderMap.get(str);
                photoFolder.setIsSelected(true);
                arrayList.add(0, photoFolder);
            } else {
                arrayList.add(this.mFolderMap.get(str));
            }
        }
        this.mGridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.sharp.photopicker.PhotoPickerView.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                if (!PhotoPickerView.this.mPhotoAdapter.isShowCamera() || i10 != 0) {
                    PhotoPickerView photoPickerView = PhotoPickerView.this;
                    photoPickerView.selectPhoto(photoPickerView.mPhotoAdapter.getItem(i10));
                } else if (PhotoPickerView.this.mOnPhotoSelectedListener != null) {
                    PhotoPickerView.this.mOnPhotoSelectedListener.onCameraClicked();
                }
            }
        });
    }

    private void init() {
        this.mSelectMode = 1;
        this.mMaxNum = 9;
        this.mIsShowCamera = false;
        GridView gridView = new GridView(getContext());
        this.mGridView = gridView;
        gridView.setStretchMode(2);
        addView(this.mGridView, new FrameLayout.LayoutParams(-1, -1));
        this.mProgressBar = new ProgressBar(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(this.mProgressBar, layoutParams);
        this.mProgressBar.setVisibility(4);
        setNumColumns(3);
        setSpacing(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void selectPhoto(Photo photo) {
        Log.e(TAG, "selectPhoto");
        if (photo != null) {
            String uri = photo.getUri();
            if (this.mSelectMode == 0) {
                this.mSelectList.add(uri);
            }
        }
    }

    public void destroy() {
        this.mDestroyed = true;
        AsyncTask asyncTask = this.getPhotosTask;
        if (asyncTask != null) {
            asyncTask.cancel(true);
        }
        ImageLoader.getInstance(getContext().getApplicationContext()).destroy();
    }

    public int getSelectedPhotoNum() {
        PhotoAdapter photoAdapter = this.mPhotoAdapter;
        if (photoAdapter == null || photoAdapter.getmSelectedPhotos() == null) {
            return 0;
        }
        return this.mPhotoAdapter.getmSelectedPhotos().size();
    }

    public void loadPhotos() {
        this.getPhotosTask.execute(new Object[0]);
    }

    public void onCameraPhoto(String str) {
        Photo photo = new Photo(str);
        if (this.mPhotoLists.size() <= 0 || !this.mPhotoLists.get(0).isCamera()) {
            this.mPhotoLists.add(0, photo);
        } else {
            this.mPhotoLists.add(1, photo);
        }
        PhotoAdapter photoAdapter = this.mPhotoAdapter;
        if (photoAdapter != null) {
            photoAdapter.setPhotoSelected(str);
            this.mPhotoAdapter.notifyDataSetChanged();
            if (this.mOnPhotoSelectedListener != null) {
                this.mOnPhotoSelectedListener.onPhotoSelected(this.mPhotoAdapter.getmSelectedPhotos());
                return;
            }
            return;
        }
        if (this.mInitPhotos == null) {
            this.mInitPhotos = new ArrayList();
        }
        this.mInitPhotos.add(str);
        OnPhotoSelectedListener onPhotoSelectedListener = this.mOnPhotoSelectedListener;
        if (onPhotoSelectedListener != null) {
            onPhotoSelectedListener.onPhotoSelected(this.mInitPhotos);
        }
    }

    @Override // com.sharp.photopicker.adapters.PhotoAdapter.PhotoClickCallBack
    public void onPhotoClick() {
        List<String> list = this.mPhotoAdapter.getmSelectedPhotos();
        OnPhotoSelectedListener onPhotoSelectedListener = this.mOnPhotoSelectedListener;
        if (onPhotoSelectedListener != null) {
            onPhotoSelectedListener.onPhotoSelected(list);
        }
    }

    @Override // com.sharp.photopicker.adapters.PhotoAdapter.PhotoClickCallBack
    public void preView(Photo photo) {
    }

    public void setInitPhotos(List<String> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        PhotoAdapter photoAdapter = this.mPhotoAdapter;
        if (photoAdapter != null) {
            photoAdapter.setSelectedPhotos(list);
            this.mPhotoAdapter.notifyDataSetChanged();
        } else {
            ArrayList arrayList = new ArrayList();
            this.mInitPhotos = arrayList;
            arrayList.addAll(list);
        }
    }

    public void setNumColumns(int i10) {
        this.mNumColumns = i10;
        this.mGridView.setNumColumns(i10);
    }

    public void setOnPhotoSelectedListener(OnPhotoSelectedListener onPhotoSelectedListener) {
        this.mOnPhotoSelectedListener = onPhotoSelectedListener;
    }

    public void setSpacing(int i10) {
        this.mSpacing = i10;
        this.mGridView.setVerticalSpacing(i10);
        this.mGridView.setHorizontalSpacing(i10);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mGridView.getLayoutParams();
        int i11 = this.mSpacing;
        layoutParams.topMargin = i11;
        layoutParams.leftMargin = i11;
        layoutParams.rightMargin = i11;
        layoutParams.bottomMargin = i11;
    }

    public void unselectedPhoto(String str) {
        this.mPhotoAdapter.unselectedPhoto(str);
    }

    public PhotoPickerView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsShowCamera = false;
        this.mSelectMode = 0;
        this.mPhotoLists = new ArrayList();
        this.mSelectList = new ArrayList<>();
        this.mDestroyed = false;
        this.getPhotosTask = new AsyncTask() { // from class: com.sharp.photopicker.PhotoPickerView.1
            @Override // android.os.AsyncTask
            public Object doInBackground(Object[] objArr) {
                PhotoPickerView photoPickerView = PhotoPickerView.this;
                photoPickerView.mFolderMap = PhotoUtils.getPhotos(photoPickerView.getContext());
                return null;
            }

            @Override // android.os.AsyncTask
            public void onPostExecute(Object obj) {
                if (PhotoPickerView.this.mDestroyed) {
                    return;
                }
                PhotoPickerView.this.getPhotosSuccess();
            }

            @Override // android.os.AsyncTask
            public void onPreExecute() {
                PhotoPickerView.this.mProgressBar.setVisibility(0);
            }
        };
        init();
    }

    public PhotoPickerView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mIsShowCamera = false;
        this.mSelectMode = 0;
        this.mPhotoLists = new ArrayList();
        this.mSelectList = new ArrayList<>();
        this.mDestroyed = false;
        this.getPhotosTask = new AsyncTask() { // from class: com.sharp.photopicker.PhotoPickerView.1
            @Override // android.os.AsyncTask
            public Object doInBackground(Object[] objArr) {
                PhotoPickerView photoPickerView = PhotoPickerView.this;
                photoPickerView.mFolderMap = PhotoUtils.getPhotos(photoPickerView.getContext());
                return null;
            }

            @Override // android.os.AsyncTask
            public void onPostExecute(Object obj) {
                if (PhotoPickerView.this.mDestroyed) {
                    return;
                }
                PhotoPickerView.this.getPhotosSuccess();
            }

            @Override // android.os.AsyncTask
            public void onPreExecute() {
                PhotoPickerView.this.mProgressBar.setVisibility(0);
            }
        };
        init();
    }
}
