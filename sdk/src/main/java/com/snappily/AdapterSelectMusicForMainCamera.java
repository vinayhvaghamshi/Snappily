package com.snappily;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.rd.recorder.AudioPlayer;
import com.rd.veuisdk.R;
import com.rd.veuisdk.RecorderActivity_1;
import com.rd.veuisdk.dooo.gotoo;
import com.rd.veuisdk.ui.ExpRangeSeekBar;
import com.rd.veuisdk.utils.charr;

import java.io.IOException;
import java.util.ArrayList;

public class AdapterSelectMusicForMainCamera extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    @SuppressLint("StaticFieldLeak")
    private static AdapterSelectMusicForMainCamera ourInstance;
    private final String justName;
    private final Activity ourContext;
    private final MainCameraSelectMusicFragment mainCameraSelectMusicFragment;
    private final RecorderActivity_1 recorderActivity_1;
    private final AudioPlayer audioPlayer;
    private ArrayList<MusicForMainCamera> musicForMainCameraList;

    @NonNull
    public static AdapterSelectMusicForMainCamera getInstance(RecorderActivity_1 recorderActivity_1, MainCameraSelectMusicFragment mainCameraSelectMusicFragment, AudioPlayer audioPlayer, Activity ourContext, String justName) {
        /*if (ourInstance == null) {
            synchronized (AdapterSelectMusicForMainCamera.class) {
                ourInstance = new AdapterSelectMusicForMainCamera(mainCameraSelectMusicFragment,ourContext, justName);
            }
        }*/
        return new AdapterSelectMusicForMainCamera(recorderActivity_1, mainCameraSelectMusicFragment, audioPlayer, ourContext, justName);
    }

    private AdapterSelectMusicForMainCamera(RecorderActivity_1 recorderActivity_1, MainCameraSelectMusicFragment mainCameraSelectMusicFragment, AudioPlayer audioPlayer, Activity ourContext, String justName) {
        this.recorderActivity_1 = recorderActivity_1;
        this.mainCameraSelectMusicFragment = mainCameraSelectMusicFragment;
        this.audioPlayer = audioPlayer;
        this.ourContext = ourContext;
        this.justName = justName;
        musicForMainCameraList = TempAppConfig.musicForMainCameraList;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case TempAppConfig.main_camera_select_music:
                return new MainCameraSelectMusicHolder(LayoutInflater.from(ourContext).inflate(R.layout.layout_main_camera_select_music, parent, false));

            default:
                return new MainCameraNoLayoutHolder(LayoutInflater.from(ourContext).inflate(R.layout.layout_main_camera_no_layout, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        final MusicForMainCamera musicForMainCamera = musicForMainCameraList.get(position);
        switch (musicForMainCamera.type) {
            case TempAppConfig.main_camera_select_music:
                ((MainCameraSelectMusicHolder) holder).onBindView(recorderActivity_1, mainCameraSelectMusicFragment, this, audioPlayer, musicForMainCameraList, musicForMainCamera, position);
                break;

            default:
                ((MainCameraNoLayoutHolder) holder).onBindView(mainCameraSelectMusicFragment, this, musicForMainCameraList, musicForMainCamera, position);
        }
    }

    @Override
    public int getItemViewType(int position) {
        final MusicForMainCamera musicForMainCamera = musicForMainCameraList.get(position);
        switch (musicForMainCamera.type) {
            case TempAppConfig.main_camera_select_music:
                return TempAppConfig.main_camera_select_music;


            default:
                return TempAppConfig.main_camera_no_layout;
        }
    }

    @Override
    public int getItemCount() {
        return musicForMainCameraList.size();
    }

    public void NotifyDataSetChanged() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                ourContext.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        notifyDataSetChanged();
                    }
                });
            }
        }).start();
    }

    private class MainCameraSelectMusicHolder extends RecyclerView.ViewHolder {
        private final TextView uTxtSelectMusicDuration;
        private final TextView uTxtSelectMusicName;
        private final ConstraintLayout uConstraintLayoutSelectMusic;

        private MainCameraSelectMusicHolder(View inflate) {
            super(inflate);
            uConstraintLayoutSelectMusic = (ConstraintLayout) inflate.findViewById(R.id.uConstraintLayoutSelectMusic);
            uTxtSelectMusicDuration = (TextView) inflate.findViewById(R.id.uTxtSelectMusicDuration);
            uTxtSelectMusicName = (TextView) inflate.findViewById(R.id.uTxtSelectMusicName);
        }

        @SuppressLint("SetTextI18n")
        private void onBindView(final RecorderActivity_1 recorderActivity_1, final MainCameraSelectMusicFragment mainCameraSelectMusicFragment, AdapterSelectMusicForMainCamera adapterSelectMusicForMainCamera, final AudioPlayer audioPlayer, final ArrayList<MusicForMainCamera> musicForMainCameraList, final MusicForMainCamera musicForMainCamera, final int position) {
            uTxtSelectMusicDuration.setText(charr.This(musicForMainCamera.duration) + "");
            uTxtSelectMusicName.setText(musicForMainCamera.musicName + "");


            uConstraintLayoutSelectMusic.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    recorderActivity_1.sendSelectedMusic(position);
                    mainCameraSelectMusicFragment.dismiss();
                }
            });
        }
    }

    private class MainCameraNoLayoutHolder extends RecyclerView.ViewHolder {
        private MainCameraNoLayoutHolder(View inflate) {
            super(inflate);
        }

        private void onBindView(MainCameraSelectMusicFragment mainCameraSelectMusicFragment, AdapterSelectMusicForMainCamera adapterSelectMusicForMainCamera, ArrayList<MusicForMainCamera> musicForMainCameraList, MusicForMainCamera musicForMainCamera, int position) {

        }
    }
}
