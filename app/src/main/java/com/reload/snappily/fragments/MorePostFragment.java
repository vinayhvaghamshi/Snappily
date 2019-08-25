package com.reload.snappily.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.TransitionManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.adapters.MorePostAdapter;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.libs.BackgroundSwitcherView;
import com.reload.snappily.models.AppPosts;
import com.reload.snappily.models.BestWishesPost;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link MorePostFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class MorePostFragment extends Fragment {

    private String param1;
    private String param2;
    private RecyclerView uRevMorePost;
    private MorePostAdapter morePostAdapter;
    private BackgroundSwitcherView overlay_layout;
    private RelativeLayout uImgCloseMorePost;
    private ConstraintLayout uConstraintLayoutMain;
    private boolean isLargeLayout = false;
    private ConstraintSet constraintSet1;
    private ConstraintSet constraintSet2;
    private LinearLayoutManager linearLayoutManager;

    public MorePostFragment() {
        // Required empty public constructor
    }

    private MorePostFragment(String param1, String param2) {
        this.param1 = param1;
        this.param2 = param2;
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment MorePostFragment.
     */

    public static MorePostFragment newInstance(String param1, String param2) {
        return new MorePostFragment(param1, param2);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_more_post_1, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        uRevMorePost = (RecyclerView) view.findViewById(R.id.uRevMorePost);
        overlay_layout = (BackgroundSwitcherView) view.findViewById(R.id.overlay_layout);
        uImgCloseMorePost = (RelativeLayout) view.findViewById(R.id.uImgCloseMorePost);
        uConstraintLayoutMain = (ConstraintLayout) view.findViewById(R.id.uConstraintLayoutMain);
         constraintSet1 = new ConstraintSet();
         constraintSet2 = new ConstraintSet();

        constraintSet2.clone(MainActivity.ourContext, R.layout.fragment_more_post_2);
//        setContentView(R.layout.activity_movie_rental_1);
        constraintSet1.clone(uConstraintLayoutMain);
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        setUpRevMorePost();
        getDataForRevMorePost();
        getDataForRevMorePost();
        getDataForRevMorePost();
        getDataForRevMorePost();
        getDataForRevMorePost();

        overlay_layout.updateCurrentBackground(morePostAdapter.appPosts.get(0).media_thumbnail_url);

        uImgCloseMorePost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TransitionManager.beginDelayedTransition(uConstraintLayoutMain);
                if (isLargeLayout) {
                    constraintSet1.applyTo(uConstraintLayoutMain);
                    setUpRevMorePost_1();
                } else {
                    constraintSet2.applyTo(uConstraintLayoutMain);
                    setUpRevMorePost_large();
                }
                isLargeLayout = !isLargeLayout;
            }
        });
    }

    private void setUpRevMorePost_1() {
        for(int i=0;i<morePostAdapter.appPosts.size();i++){
            morePostAdapter.appPosts.get(i).width=AppConfig.more_post_only_type_video_1;
        }
        morePostAdapter.notifyDataSetChanged();
        linearLayoutManager.setOrientation(RecyclerView.HORIZONTAL);
//        uRevMorePost.setLayoutManager(new LinearLayoutManager(MainActivity.ourContext, RecyclerView.VERTICAL, false));
    }

    private void setUpRevMorePost_large() {
        for(int i=0;i<morePostAdapter.appPosts.size();i++){
            morePostAdapter.appPosts.get(i).width=AppConfig.more_post_only_type_video_2;
        }
        morePostAdapter.notifyDataSetChanged();
        linearLayoutManager.setOrientation(RecyclerView.VERTICAL);
//        uRevMorePost.setLayoutManager(new LinearLayoutManager(MainActivity.ourContext, LinearLayoutManager.HORIZONTAL, false));
    }

    private void getDataForRevMorePost() {
        BestWishesPost.Result appPosts1 = new BestWishesPost.Result();
        appPosts1.media_thumbnail_url = "https://avatars.mds.yandex.net/get-pdb/224945/f358b199-97c2-45f4-a565-433a62935ec6/s375";
        appPosts1.type = AppConfig.more_post_only_type_video;
        appPosts1.width = AppConfig.more_post_only_type_video_1;
        morePostAdapter.appPosts.add(appPosts1);

        BestWishesPost.Result appPosts = new BestWishesPost.Result();
        appPosts.media_thumbnail_url = "https://justifiedgrid.com/wp-content/uploads/life/biking/137646854.jpg";
        appPosts.type = AppConfig.more_post_only_type_video;
        appPosts.width = AppConfig.more_post_only_type_video_1;
        morePostAdapter.appPosts.add(appPosts);

        morePostAdapter.notifyDataSetChanged();
    }

    private void setUpRevMorePost() {
        morePostAdapter = MorePostAdapter.getInstance(MainActivity.ourContext, "");
        morePostAdapter.appPosts = new ArrayList<>();
        linearLayoutManager = new LinearLayoutManager(MainActivity.ourContext, RecyclerView.HORIZONTAL, false);
        uRevMorePost.setLayoutManager(linearLayoutManager);
        uRevMorePost.setAdapter(morePostAdapter);
        morePostAdapter.notifyDataSetChanged();

        /*SnapHelper startSnapHelper = new LinearSnapHelper(position -> {
            overlay_layout.updateCurrentBackground(morePostAdapter.appPosts.get(position).media_thumbnail_url);
        });

        startSnapHelper.attachToRecyclerView(uRevMorePost);*/
    }
}
