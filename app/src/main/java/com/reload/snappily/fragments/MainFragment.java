package com.reload.snappily.fragments;


import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.widget.Toolbar;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.view.ViewTreeObserver;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.adapters.MainBoardViewPagerAdapter;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.models.AppMessageSuggestion;

public class MainFragment extends Fragment {

    private static MainFragment ourInstance = null;
    private String hashTag = MainFragment.class.getSimpleName();

    public MainFragment() {
        // Required empty public constructor
    }

    @SuppressLint("ValidFragment")
    private MainFragment(String param1, String param2, MainActivity ourContext) {

    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1     Parameter 1.
     * @param param2     Parameter 2.
     * @param ourContext Parameter 3.
     * @return A new instance of fragment MainFragment.
     */

    public static MainFragment newInstance(String param1, String param2, MainActivity ourContext) {
        if (ourInstance == null) {
            synchronized (MainFragment.class) {
                if (ourInstance == null) {
                    ourInstance = new MainFragment(param1, param2, ourContext);
                }
            }
        }
        return ourInstance;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_main, container, false);
    }

    private CollapsingToolbarLayout.LayoutParams params;
    private int originalBottom = 0;
    private int collapsedTop = 0;
    private int pinDistance = 0;

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Toolbar mToolbar = (Toolbar) view.findViewById(R.id.toolbar);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(MainActivity.ourContext, MainActivity.drawer, mToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        MainActivity.drawer.addDrawerListener(toggle);
        toggle.syncState();

        final FloatingActionButton uFabAddNewPost = (FloatingActionButton) view.findViewById(R.id.uFabAddNewPost);
        uFabAddNewPost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /*AppPosts gp1 = new AppPosts();

                gp1._id = 1;
                gp1.reference_key = "";
                gp1.data = "fweewt";
                gp1.message = "Message";
                gp1.media_url = "https://www.gettyimages.in/gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg";
                gp1.media_mime_type = AppConfig.media_mime_type_jpg;

                ArrayList<String> ad = new ArrayList<>();
                ad.add("https://www.gettyimages.in/gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg");
                ad.add("https://www.gettyimages.in/gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg");
                ad.add("https://www.gettyimages.in/gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg");
                ad.add("https://www.gettyimages.in/gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg");
                ad.add("https://www.gettyimages.in/gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg");
                gp1.other_media_url = ad;
//                gp1.likes;
                gp1.time_stamp = new Date().getTime();
                gp1.date = new Date().toString();
                gp1.width = 630;
                gp1.height = 1200;
                gp1.status = 1;
                gp1.type = AppConfig.POST_BOARD_TEXT_WITH_SINGLE_IMAGE_TYPE;
                gp1.order_by = -1 * new Date().getTime();

                FirebaseDatabase.getInstance().getReference().child("BestWishes").getRef().push().setValue(gp1, new DatabaseReference.CompletionListener() {
                    @Override
                    public void onComplete(DatabaseError error, @NonNull DatabaseReference reference) {
                        if (error == null) {
                            Log.d(hashTag, reference.getKey() + " and " + reference.getRef());
                        } else {
                            Log.d(hashTag, error.getMessage() + " AND " + error.toString());
                        }
                    }
                });*/

            }
        });
        final AppBarLayout mAppBarLayoutForMainPostBoard = (AppBarLayout) view.findViewById(R.id.uAppBarLayoutForMainPostBoard);

        final TabLayout mTabLayoutForPost = (TabLayout) view.findViewById(R.id.uTabLayoutForPost);

        ViewPager mViewPagerForPost = (ViewPager) view.findViewById(R.id.uViewPagerForPost);

        final String[] title = new String[]{
                getString(R.string.TAB_First),
                getString(R.string.TAB_Second)
        };
        final Fragment[] mFragments = new Fragment[]{
                BestWishesFragment.newInstance("Assistant", AppConfig.fragment_best_wishes, MainActivity.ourContext),
//                BirthdayFragment.newInstance("Assistant", "9067200660", MainActivity.ourContext)
        };

        MainBoardViewPagerAdapter mainBoardViewPagerAdapter = new MainBoardViewPagerAdapter(getChildFragmentManager(), title, mFragments);
        mViewPagerForPost.setAdapter(mainBoardViewPagerAdapter);
        mainBoardViewPagerAdapter.notifyDataSetChanged();
        mTabLayoutForPost.setupWithViewPager(mViewPagerForPost);

        view.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() {
            @Override
            public void onWindowFocusChanged(boolean hasFocus) {
                if (!hasFocus) {
                    return;
                }

                if (params != null) {
                    return;
                }

                params = new CollapsingToolbarLayout.LayoutParams(mTabLayoutForPost.getLayoutParams());

                originalBottom = params.bottomMargin;

                collapsedTop = -mAppBarLayoutForMainPostBoard.getTotalScrollRange();
                pinDistance = -mTabLayoutForPost.getTop() + 100;
            }
        });

        mAppBarLayoutForMainPostBoard.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() {
            @Override
            public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
                if (params == null) {
                    return;
                }

                int oldBottom = params.bottomMargin;
                int newBottom = originalBottom * (collapsedTop - verticalOffset) / pinDistance;

                if (newBottom > originalBottom) {
                    newBottom = originalBottom;
                }

                if (newBottom < 0) {
                    newBottom = 0;
                }

                if (newBottom != oldBottom) {
                    params.bottomMargin = newBottom;
                    mTabLayoutForPost.setLayoutParams(params);
                }
            }
        });
    }
    /*@Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        FirebaseDatabase.getInstance().getReference().child("DashBoardSuggestion").orderByChild("orderBy").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                for (DataSnapshot postSnapshot : dataSnapshot.getChildren()) {
                    AppMessageSuggestion appMessageSuggestion = postSnapshot.getValue(AppMessageSuggestion.class);

                    Log.d("Hidden", appMessageSuggestion.getSuggestion() + " okk");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Log.w(hashTag, "Failed to read value.", databaseError.toException());
            }
        });
    }*/
}
