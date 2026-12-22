package com.sharp.photopicker;

import android.app.Activity;
import android.content.Intent;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class VideoActivity extends Activity implements View.OnClickListener {
    public static final String EXTRA_NEXT = "extra_next";
    public static final String EXTRA_URL = "extra_url";
    private ImageView ivBack;
    private ImageView ivPlay;
    private VideoView mVideoView;
    private TextView tvNext;
    private String uri;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.back) {
            finish();
            return;
        }
        if (id2 != R.id.iv_play) {
            if (id2 == R.id.tv_next) {
                Intent intent = new Intent();
                ArrayList<String> arrayList = new ArrayList<>();
                arrayList.add(this.uri);
                intent.putStringArrayListExtra(PhotoPickerActivity.KEY_RESULT, arrayList);
                setResult(-1, intent);
                finish();
                return;
            }
            return;
        }
        Log.w("播放控制", "isPlaying " + this.mVideoView.isPlaying());
        if (this.mVideoView.isPlaying()) {
            this.mVideoView.pause();
            this.ivPlay.setImageResource(R.drawable.ic_play);
        } else {
            this.mVideoView.start();
            this.ivPlay.setImageDrawable(null);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_video_viewer);
        this.ivBack = (ImageView) findViewById(R.id.back);
        this.ivPlay = (ImageView) findViewById(R.id.iv_play);
        this.tvNext = (TextView) findViewById(R.id.tv_next);
        this.mVideoView = (VideoView) findViewById(R.id.video_viewer);
        this.uri = getIntent().getStringExtra(EXTRA_URL);
        if (getIntent().getBooleanExtra(EXTRA_NEXT, true)) {
            this.tvNext.setVisibility(0);
        } else {
            this.tvNext.setVisibility(8);
        }
        this.mVideoView.setVideoURI(Uri.parse(this.uri));
        this.mVideoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.sharp.photopicker.VideoActivity.1
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                mediaPlayer.setLooping(false);
                mediaPlayer.seekTo(0);
                VideoActivity.this.ivPlay.setImageResource(R.drawable.ic_play);
            }
        });
        this.mVideoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.sharp.photopicker.VideoActivity.2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                VideoActivity.this.ivPlay.setImageResource(R.drawable.ic_play);
            }
        });
        this.ivBack.setOnClickListener(this);
        this.ivPlay.setOnClickListener(this);
        this.tvNext.setOnClickListener(this);
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(this, Uri.parse(this.uri));
        int i10 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
        int i11 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
        int i12 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
        Log.w(TJAdUnitConstants.String.ORIENTATION, "orientation :" + i10 + ";" + i11 + "X" + i12 + ";" + getResources().getDisplayMetrics().widthPixels + "X" + getResources().getDisplayMetrics().heightPixels);
        if (i10 != 90) {
            this.mVideoView.getLayoutParams().width = getResources().getDisplayMetrics().widthPixels;
            this.mVideoView.getLayoutParams().height = (this.mVideoView.getLayoutParams().width * i12) / i11;
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mVideoView.stopPlayback();
    }

    @Override // android.app.Activity
    @SensorsDataInstrumented
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        PushAutoTrackHelper.onNewIntent(this, intent);
    }
}
