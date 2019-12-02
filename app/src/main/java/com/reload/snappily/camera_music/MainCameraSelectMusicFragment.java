package com.reload.snappily.camera_music;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.rd.recorder.AudioPlayer;
import com.rd.veuisdk.R;
import com.rd.veuisdk.RecorderActivity_1;
import com.rd.veuisdk.dooo.gotoo;
import com.rd.veuisdk.ifff.casee;
import com.rd.veuisdk.model.breakk;
import com.rd.veuisdk.model.nativee;
import com.rd.veuisdk.model.thisss;
import com.reload.snappily.MainActivity;
import com.reload.snappily.fragments.MainCameraFragment;
import com.snappily.MusicForMainCamera;
import com.snappily.TempAppConfig;

import java.io.File;
import java.util.ArrayList;

public class MainCameraSelectMusicFragment extends BottomSheetDialogFragment {

//    private RecorderActivity_1 recorderActivity_1;
private MainActivity mainCameraFragment;

    private MainCameraSelectMusicFragment(MainActivity mainCameraFragment) {
        this.mainCameraFragment = mainCameraFragment;
    }

//    public static MainCameraSelectMusicFragment newInstance(RecorderActivity_1 recorderActivity_1, int itemCount) {
//        return new MainCameraSelectMusicFragment(recorderActivity_1);
//    }

    /*private MainCameraSelectMusicFragment(RecorderActivity_1 recorderActivity_1) {
        this.recorderActivity_1 = recorderActivity_1;
    }*/

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(STYLE_NORMAL, R.style.SheetDialogMainCameraSelectMusicFragment);
    }

    public static MainCameraSelectMusicFragment newInstance(MainActivity mainCameraFragment, int i) {
        return new MainCameraSelectMusicFragment(mainCameraFragment);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_main_camera_select_music, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        TempAppConfig.musicForMainCameraList.clear();

        casee.This().This(getActivity());
        com.rd.veuisdk.model.voidd music = new com.rd.veuisdk.model.voidd(getActivity());
        music.This(1, (ArrayList<String>) null);
        int var7 = music.size();

        for (int var9 = 0; var9 < var7; ++var9) {
            thisss var4 = (thisss) music.get(var9);
            File var5 = new File(var4.mine());
            if (!var5.exists()) {
                var5.delete();
                music.This(var9);
            } else {
                breakk var3 = new breakk();
                nativee var8 = new nativee();
                var8.of(var4.mine());
                var8.This(var4.I());
                var8.darkness(var4.This());
                var8.thing(var4.thing());
                var3.This(var8);
                gotoo.forr var6 = new gotoo.forr();
                var6.of = var3;
                var6.acknowledge = 2;
                var6.This = 0;
                var6.darkness = 0;
                var6.I = 0;

                MusicForMainCamera musicForMainCamera = new MusicForMainCamera();
                musicForMainCamera.id = var6.of.This().This();
                musicForMainCamera.musicName = var6.of.This().thing();
                musicForMainCamera.musicUrl = var6.of.This().of();
                musicForMainCamera.localPath = var6.of.This().darkness();
                musicForMainCamera.artName = var6.of.This().I();
                musicForMainCamera.duration = var6.of.This().acknowledge();
                musicForMainCamera.duration_start = 0;
                musicForMainCamera.duration_end = var6.of.This().acknowledge();
                musicForMainCamera.type = TempAppConfig.main_camera_select_music;
                TempAppConfig.musicForMainCameraList.add(musicForMainCamera);
            }
        }

        AudioPlayer audioPlayer = new AudioPlayer();
        final RecyclerView uRecyclerViewSelectMusicForMainCamera = (RecyclerView) view.findViewById(R.id.uRecyclerViewSelectMusicForMainCamera);
        uRecyclerViewSelectMusicForMainCamera.setHasFixedSize(true);
        uRecyclerViewSelectMusicForMainCamera.setLayoutManager(new GridLayoutManager(getContext(), 1));
        AdapterSelectMusicForMainCamera adapterSelectMusicForMainCamera = AdapterSelectMusicForMainCamera.getInstance(mainCameraFragment, this, audioPlayer, getActivity(), "");
        uRecyclerViewSelectMusicForMainCamera.setAdapter(adapterSelectMusicForMainCamera);
        adapterSelectMusicForMainCamera.NotifyDataSetChanged();

        final ImageView uImgCloseSelectMusic = (ImageView) view.findViewById(R.id.uImgCloseSelectMusic);
        uImgCloseSelectMusic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dismiss();
            }
        });
    }
}
