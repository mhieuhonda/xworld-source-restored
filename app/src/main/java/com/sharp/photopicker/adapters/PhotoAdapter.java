package com.sharp.photopicker.adapters;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.bumptech.glide.Glide;
import com.sharp.photopicker.PhotoPickerActivity;
import com.sharp.photopicker.R;
import com.sharp.photopicker.beans.Photo;
import com.sharp.photopicker.utils.OtherUtils;
import com.sharp.photopicker.utils.PhotoUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class PhotoAdapter extends BaseAdapter {
    private static final int TYPE_CAMERA = 0;
    private static final int TYPE_PHOTO = 1;
    private PhotoClickCallBack mCallBack;
    private Context mContext;
    private List<Photo> mDatas;
    private int mImageWidth;
    private View.OnClickListener mOnPhotoClick;
    private List<String> mSelectedPhotos;
    private int mWidth;
    private boolean mIsShowCamera = false;
    private int mSelectMode = 0;
    private int mMaxNum = 9;
    private final Map<String, Bitmap> mThumbnails = new HashMap();
    private int showMode = 0;

    public interface PhotoClickCallBack {
        void onPhotoClick();

        void preView(Photo photo);
    }

    public class ViewHolder {
        private View checkMaskView;
        private FrameLayout flCheckMark;
        private View maskView;
        private ImageView photoImageView;
        private TextView selectView;
        private TextView tvDuration;
        private RelativeLayout wrapLayout;

        private ViewHolder() {
        }
    }

    public PhotoAdapter(Context context, List<Photo> list, int i10, int i11) {
        this.mDatas = list;
        this.mContext = context;
        int widthInPx = (OtherUtils.getWidthInPx(context) - (((int) TypedValue.applyDimension(1, 2.0f, context.getResources().getDisplayMetrics())) * (i10 - 1))) / i10;
        this.mWidth = widthInPx;
        this.mImageWidth = widthInPx;
    }

    private boolean hasImage() {
        boolean z10 = false;
        for (int i10 = 0; i10 < this.mSelectedPhotos.size(); i10++) {
            if (!TextUtils.isEmpty(this.mSelectedPhotos.get(i10))) {
                String[] strArrSplit = this.mSelectedPhotos.get(i10).split("\\.");
                z10 = strArrSplit[strArrSplit.length - 1].equals("jepg") || strArrSplit[strArrSplit.length - 1].equals("png") || strArrSplit[strArrSplit.length - 1].equals("jpg");
                if (z10) {
                    return z10;
                }
            }
        }
        return z10;
    }

    private boolean hasVideo() {
        boolean zEquals = false;
        for (int i10 = 0; i10 < this.mSelectedPhotos.size(); i10++) {
            if (!TextUtils.isEmpty(this.mSelectedPhotos.get(i10))) {
                zEquals = this.mSelectedPhotos.get(i10).split("\\.")[r1.length - 1].equals("mp4");
                if (zEquals) {
                    return zEquals;
                }
            }
        }
        return zEquals;
    }

    private void initMultiMode() {
        this.mSelectedPhotos = new ArrayList();
        this.mOnPhotoClick = new View.OnClickListener() { // from class: com.sharp.photopicker.adapters.PhotoAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int iIntValue = ((Integer) view.getTag()).intValue();
                if (iIntValue >= PhotoAdapter.this.mDatas.size() || iIntValue < 0) {
                    return;
                }
                Photo photo = (Photo) PhotoAdapter.this.mDatas.get(iIntValue);
                if (photo.getLength() / 1024 > PhotoUtils.LIMIT_PUBLISH_VIDEO_SIZE) {
                    Toast.makeText(PhotoAdapter.this.mContext, PhotoAdapter.this.mContext.getString(R.string.video_is_big, Integer.valueOf(PhotoUtils.LIMIT_PUBLISH_VIDEO_SIZE / 1024)), 0).show();
                    return;
                }
                if (OtherUtils.isVideo(photo.getMimeType()) && (photo.getDuration() / 1000 < PhotoUtils.LIMIT_PUBLISH_VIDEO_MIN_DURATION || photo.getDuration() / 1000 > PhotoUtils.LIMIT_PUBLISH_VIDEO_DURATION)) {
                    Toast.makeText(PhotoAdapter.this.mContext, PhotoAdapter.this.mContext.getString(R.string.video_is_long, Integer.valueOf(PhotoUtils.LIMIT_PUBLISH_VIDEO_MIN_DURATION), Integer.valueOf(PhotoUtils.LIMIT_PUBLISH_VIDEO_DURATION / 60)), 0).show();
                    return;
                }
                if (view.getId() != R.id.fl_check_mark) {
                    if (PhotoAdapter.this.mCallBack != null) {
                        PhotoAdapter.this.mCallBack.preView(photo);
                        return;
                    }
                    return;
                }
                if (PhotoAdapter.this.showMode == 2) {
                    PhotoAdapter.this.mSelectedPhotos.size();
                }
                if (PhotoAdapter.this.mSelectedPhotos.contains(photo.getUri())) {
                    PhotoAdapter.this.mSelectedPhotos.remove(photo.getUri());
                } else {
                    if (PhotoAdapter.this.mSelectedPhotos.size() >= PhotoAdapter.this.mMaxNum) {
                        Toast.makeText(PhotoAdapter.this.mContext, 1 == PhotoAdapter.this.showMode ? view.getResources().getString(R.string.msg_maxi_video_capacity_format, Integer.valueOf(PhotoAdapter.this.mMaxNum)) : view.getResources().getString(R.string.msg_maxi_capacity_format, Integer.valueOf(PhotoAdapter.this.mMaxNum)), 0).show();
                        return;
                    }
                    PhotoAdapter.this.mSelectedPhotos.add(photo.getUri());
                }
                if (PhotoAdapter.this.mCallBack != null) {
                    PhotoAdapter.this.mCallBack.onPhotoClick();
                }
            }
        };
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mDatas.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return this.mDatas.get(i10).getId();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i10) {
        return (getItem(i10) == null || !getItem(i10).isCamera()) ? 1 : 0;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        View viewInflate;
        if (getItemViewType(i10) == 0) {
            View viewInflate2 = LayoutInflater.from(this.mContext).inflate(R.layout.item_camera_layout, (ViewGroup) null);
            viewInflate2.setTag(null);
            int i11 = this.mWidth;
            viewInflate2.setLayoutParams(new AbsListView.LayoutParams(i11, i11));
            return viewInflate2;
        }
        if (view == null) {
            viewHolder = new ViewHolder();
            viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.item_photo_layout, (ViewGroup) null);
            viewHolder.photoImageView = (ImageView) viewInflate.findViewById(R.id.imageview_photo);
            viewHolder.flCheckMark = (FrameLayout) viewInflate.findViewById(R.id.fl_check_mark);
            viewHolder.selectView = (TextView) viewInflate.findViewById(R.id.checkmark);
            viewHolder.maskView = viewInflate.findViewById(R.id.mask);
            viewHolder.checkMaskView = viewInflate.findViewById(R.id.check_mask);
            viewHolder.wrapLayout = (RelativeLayout) viewInflate.findViewById(R.id.wrap_layout);
            viewHolder.tvDuration = (TextView) viewInflate.findViewById(R.id.tv_duration);
            viewInflate.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
            viewInflate = view;
        }
        Photo item = getItem(i10);
        if (this.mSelectMode == 1) {
            viewHolder.photoImageView.setOnClickListener(this.mOnPhotoClick);
            viewHolder.flCheckMark.setOnClickListener(this.mOnPhotoClick);
            viewHolder.flCheckMark.setTag(Integer.valueOf(i10));
            viewHolder.selectView.setVisibility(0);
            List<String> list = this.mSelectedPhotos;
            if (list == null || !list.contains(item.getUri())) {
                viewHolder.selectView.setSelected(false);
                viewHolder.selectView.setText("");
                viewHolder.checkMaskView.setVisibility(8);
            } else {
                viewHolder.selectView.setSelected(true);
                viewHolder.selectView.setText((this.mSelectedPhotos.indexOf(item.getUri()) + 1) + "");
                viewHolder.checkMaskView.setVisibility(0);
            }
        } else {
            viewHolder.selectView.setVisibility(8);
        }
        if (OtherUtils.isVideo(item.getMimeType())) {
            Log.w("视频信息", "长度" + item.getDuration() + ";大小：" + item.getLength());
            if (!OtherUtils.isVideo(item.getMimeType()) || (item.getLength() / 1024 <= PhotoUtils.LIMIT_PUBLISH_VIDEO_SIZE && item.getDuration() / 1000 <= PhotoUtils.LIMIT_PUBLISH_VIDEO_DURATION && item.getDuration() / 1000 >= PhotoUtils.LIMIT_PUBLISH_VIDEO_MIN_DURATION)) {
                viewHolder.maskView.setVisibility(8);
            } else {
                Log.w("视频信息", "遮罩" + item.getDuration() + ";大小：" + item.getLength());
                viewHolder.maskView.setVisibility(0);
            }
            viewHolder.tvDuration.setVisibility(0);
            viewHolder.tvDuration.setText(OtherUtils.secToTime((int) (item.getDuration() / 1000)));
        } else {
            viewHolder.tvDuration.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = viewHolder.photoImageView.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = viewHolder.photoImageView.getLayoutParams();
        int i12 = this.mWidth;
        layoutParams2.width = i12;
        layoutParams.height = i12;
        ViewGroup.LayoutParams layoutParams3 = viewHolder.maskView.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = viewHolder.maskView.getLayoutParams();
        int i13 = this.mWidth;
        layoutParams4.width = i13;
        layoutParams3.height = i13;
        ViewGroup.LayoutParams layoutParams5 = viewHolder.checkMaskView.getLayoutParams();
        ViewGroup.LayoutParams layoutParams6 = viewHolder.checkMaskView.getLayoutParams();
        int i14 = this.mWidth;
        layoutParams6.width = i14;
        layoutParams5.height = i14;
        Log.w(PhotoPickerActivity.TAG, "" + viewHolder.photoImageView.getTag() + ";//" + item.getUri());
        if (OtherUtils.isVideo(item.getMimeType()) && URLUtil.isContentUrl(item.getUri())) {
            viewHolder.photoImageView.setImageBitmap(this.mThumbnails.get(item.getUri()));
        } else {
            Glide.with(viewHolder.photoImageView.getContext()).asBitmap().load(Uri.parse(item.getUri())).placeholder(R.drawable.ic_photo_loading).into(viewHolder.photoImageView);
        }
        viewHolder.photoImageView.setTag(Integer.valueOf(i10));
        return viewInflate;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    public List<String> getmSelectedPhotos() {
        return this.mSelectedPhotos;
    }

    public boolean hasThumbnail(String str) {
        return this.mThumbnails.containsKey(str);
    }

    public boolean isShowCamera() {
        return this.mIsShowCamera;
    }

    public void recycleThumbnails() {
        Iterator<Map.Entry<String, Bitmap>> it = this.mThumbnails.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().recycle();
        }
        this.mThumbnails.clear();
    }

    public void setDatas(List<Photo> list) {
        this.mDatas = list;
    }

    public void setIsShowCamera(boolean z10) {
        this.mIsShowCamera = z10;
        if (z10) {
            Photo photo = new Photo(null);
            photo.setIsCamera(true);
            this.mDatas.add(0, photo);
        }
    }

    public void setMaxNum(int i10) {
        this.mMaxNum = i10;
    }

    public void setMode(int i10) {
        this.showMode = i10;
    }

    public void setPhotoClickCallBack(PhotoClickCallBack photoClickCallBack) {
        this.mCallBack = photoClickCallBack;
    }

    public void setPhotoSelected(String str) {
        if (this.mSelectedPhotos.size() < this.mMaxNum) {
            this.mSelectedPhotos.add(str);
        }
    }

    public void setSelectMode(int i10) {
        this.mSelectMode = i10;
        if (i10 == 1) {
            initMultiMode();
        }
    }

    public void setSelected(ArrayList<String> arrayList) {
        this.mSelectedPhotos = arrayList;
        notifyDataSetChanged();
    }

    public void setSelectedPhotos(List<String> list) {
        this.mSelectedPhotos.clear();
        this.mSelectedPhotos.addAll(list);
    }

    public void setThumbnail(String str, Bitmap bitmap) {
        this.mThumbnails.put(str, bitmap);
    }

    public void unselectedPhoto(String str) {
        this.mSelectedPhotos.remove(str);
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public Photo getItem(int i10) {
        List<Photo> list = this.mDatas;
        if (list == null || list.size() == 0) {
            return null;
        }
        return this.mDatas.get(i10);
    }
}
