package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.CompoundButton.OnCheckedChangeListener;

import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.model.thisss;
import com.rd.veuisdk.model.voidd;
import com.rd.veuisdk.ui.CircleProgressBar;
import com.rd.veuisdk.utils.bytee;
import com.rd.veuisdk.utils.catchh;
import com.rd.veuisdk.utils.longg;
import com.rd.veuisdk.utils.publicc;
import com.rd.veuisdk.utils.returnn;

import java.io.File;
import java.io.FileFilter;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

public class SightseeingFileActivity extends BaseActivity {
    private TextView This;
    private ListView thing;
    private String of = "/";
    private File darkness;
    private SightseeingFileActivity.iff I;
    private CheckBox acknowledge;
    private ImageButton mine;
    private voidd From = new voidd(this);
    private boolean The;
    private boolean Tempest;
    private CircleProgressBar V;
    private File var1x;

    private FileFilter i = new FileFilter() {
        public boolean accept(File var1) {
            return !var1.isHidden();
        }
    };

    public SightseeingFileActivity() {
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        this.setContentView(layout.rdveuisdk_sightseeing_file_folder);
        this.darkness = new File(publicc.This());
        this.This();
    }

    @SuppressLint("WrongConstant")
    private void This() {
        Button var1 = (Button) this.findViewById(id.btn_Back);
        var1.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                SightseeingFileActivity.this.finish();
            }
        });
        this.mine = (ImageButton) this.findViewById(id.btn_backRootPath);
        this.mine.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                String var2 = SightseeingFileActivity.this.This.getText().toString();
                var2 = var2.substring(0, var2.lastIndexOf("/") + 1);
                SightseeingFileActivity.this.This(var2);
            }
        });
        this.This = (TextView) this.findViewById(id.tv_rootPath);
        this.This.setText(this.darkness.getAbsolutePath());
        this.I = new SightseeingFileActivity.iff(this);
        this.thing = (ListView) this.findViewById(id.lv_folderList);
        this.thing.setAdapter(this.I);
        this.acknowledge = (CheckBox) this.findViewById(id.cb_selectAll);
        this.acknowledge.setOnCheckedChangeListener(new OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton var1, boolean var2) {
                SightseeingFileActivity.this.I.This(var2);
            }
        });
        this.findViewById(id.tv_BeginScan).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                SightseeingFileActivity.this.thing();
            }
        });
        this.V = (CircleProgressBar) this.findViewById(id.cpb_loadFileProgress);
        this.V.setVisibility(8);
        if (!bytee.This()) {
            returnn.This(this, string.dialog_tips, string.sd_umount, 0);
            this.finish();
        } else {
            this.This(this.darkness.getAbsolutePath());
        }

    }

    public void clickView(View var1) {
        int var2 = var1.getId();
        if (var2 == id.public_menu_cancel) {
            this.finish();
        }

    }

    private void thing() {
        if (this.I.This().size() <= 0) {
            returnn.This(this, "", this.getString(string.p_select_dir), 0);
        } else {
            longg var1 = new longg(this);
            var1.This(new com.rd.veuisdk.utils.longg.doo() {
                public void This() {
                    SightseeingFileActivity.this.From.This(true);
                }

                public void thing() {
                    Intent var1 = new Intent("intent_update");
                    var1.putExtra("siahtseeingUpdate", true);
                    SightseeingFileActivity.this.sendBroadcast(var1);
                    SightseeingFileActivity.this.finish();
                }
            });
            var1.show();
            this.From.This(var1);
            ThreadPoolUtils.execute(new Runnable() {
                public void run() {
                    SightseeingFileActivity.this.From.This(false);
                    SightseeingFileActivity.this.From.This(3, SightseeingFileActivity.this.I.This());
                }
            });
        }
    }

    public void onBackPressed() {
        String var1 = this.This.getText().toString();
        if (var1.equals(this.of)) {
            super.onBackPressed();
        } else {
            var1 = var1.substring(0, var1.lastIndexOf("/") + 1);
            this.This(var1);
        }

    }

    protected void onStop() {
        super.onStop();
        if (null != this.From) {
            this.From.This(true);
        }

    }

    @SuppressLint("WrongConstant")
    private void This(final String var1) {
        if (this.The) {
            this.Tempest = true;
        } else {
            this.Tempest = false;
            this.V.setVisibility(0);
            final ArrayList var2 = new ArrayList();
            ThreadPoolUtils.execute(new Runnable() {
                private File[] darkness = null;

                public void run() {
                    SightseeingFileActivity.this.The = true;
                    if (!var1.equals(SightseeingFileActivity.this.of)) {
                        var1x = new File(var1);
                        SightseeingFileActivity.this.runOnUiThread(new Runnable() {
                            public void run() {
                                SightseeingFileActivity.this.mine.setEnabled(true);
                                SightseeingFileActivity.this.This.setText(var1x.getPath());
                            }
                        });
                        this.darkness = var1x.listFiles(SightseeingFileActivity.this.i);
                    } else {
                        var1x = new File(SightseeingFileActivity.this.of);
                        SightseeingFileActivity.this.runOnUiThread(new Runnable() {
                            public void run() {
                                SightseeingFileActivity.this.mine.setEnabled(false);
                                SightseeingFileActivity.this.This.setText(var1x.getPath());
                            }
                        });
                        this.darkness = var1x.listFiles(SightseeingFileActivity.this.i);
                    }

                    if (this.darkness != null) {
                        var1x = new File(publicc.This());

                        for (int var2x = 0; var2x < this.darkness.length; ++var2x) {
                            if (SightseeingFileActivity.this.Tempest) {
                                SightseeingFileActivity.this.The = false;
                                SightseeingFileActivity.this.runOnUiThread(new Runnable() {
                                    public void run() {
                                        SightseeingFileActivity.this.V.setVisibility(8);
                                    }
                                });
                                return;
                            }

                            SightseeingFileActivity.forr var3 = SightseeingFileActivity.this.new forr();
                            if (this.darkness[var2x].isDirectory()) {
                                if (!SightseeingFileActivity.this.thing(this.darkness[var2x].getName()) && (!this.darkness[var2x].getParent().equals(var1x.getParent()) || this.darkness[var2x].getPath().equals(var1x.getPath()))) {
                                    var3.This(drawable.select_music_scan_content);
                                    var3.This(this.darkness[var2x].getName());
                                    var3.thing(this.darkness[var2x].getAbsolutePath());
                                    var2.add(var3);
                                }
                            } else if (this.darkness[var2x].isFile() && SightseeingFileActivity.this.of(this.darkness[var2x].getAbsolutePath())) {
                                var3.This(drawable.select_music_list_left_icon);
                                var3.This(this.darkness[var2x].getName());
                                var3.thing(this.darkness[var2x].getAbsolutePath());
                                var2.add(var3);
                            }
                        }
                    }

                    Collections.sort(var2, new SightseeingFileActivity.doo());
                    SightseeingFileActivity.this.The = false;
                    SightseeingFileActivity.this.runOnUiThread(new Runnable() {
                        public void run() {
                            SightseeingFileActivity.this.V.setVisibility(8);
                            if (SightseeingFileActivity.this.I != null) {
                                SightseeingFileActivity.this.acknowledge.setChecked(false);
                                SightseeingFileActivity.this.I.thing();
                                SightseeingFileActivity.this.I.This(var2, true);
                            }

                        }
                    });
                }
            });
        }

    }

    private boolean thing(String var1) {
        return var1.equals("17rd") || var1.equals("proc");
    }

    private boolean of(String var1) {
        if (TextUtils.isEmpty(var1)) {
            return false;
        } else {
            File var2 = new File(var1);
            return this.thing(var1) && var2.exists();
        }
    }

    class forr {
        private int thing;
        private String of;
        private String darkness;
        private int I;
        private boolean acknowledge = false;

        forr() {
        }

        public int This() {
            return this.I;
        }

        public void This(int var1) {
            this.I = var1;
        }

        public String thing() {
            return this.of;
        }

        public void This(String var1) {
            this.of = var1;
        }

        public String of() {
            return this.darkness;
        }

        public void thing(String var1) {
            this.darkness = var1;
        }

        public boolean darkness() {
            return this.acknowledge;
        }

        public void This(boolean var1) {
            this.acknowledge = var1;
        }

        public String toString() {
            return "ShowFileNameItem [mid=" + this.thing + ",mfileName=" + this.of + ",mfilePath=" + this.darkness + ",imageRes=" + this.I + ",isSelectFile=" + this.acknowledge + "]";
        }
    }

    class iff extends BaseAdapter {
        private ArrayList<SightseeingFileActivity.forr> thing;
        private Context of;

        public iff(Context var2) {
            this.of = var2;
        }

        public void This(ArrayList<SightseeingFileActivity.forr> var1, boolean var2) {
            this.thing = var1;
            if (var2) {
                this.notifyDataSetChanged();
            }

        }

        public ArrayList<String> This() {
            ArrayList var1 = new ArrayList();
            Iterator var2 = this.thing.iterator();

            while (var2.hasNext()) {
                SightseeingFileActivity.forr var3 = (SightseeingFileActivity.forr) var2.next();
                if (var3.darkness()) {
                    String var4 = var3.of();
                    var1.add(var4);
                }
            }

            return var1;
        }

        public int getCount() {
            return this.thing != null && this.thing.size() > 0 ? this.thing.size() : 0;
        }

        @Override
        public Object getItem(int position) {
            return position;
        }

        public SightseeingFileActivity.forr This(int var1) {
            return (SightseeingFileActivity.forr) this.thing.get(var1);
        }

        public long getItemId(int var1) {
            return (long) var1;
        }

        public View getView(int var1, View var2, ViewGroup var3) {
            final SightseeingFileActivity.forr var4 = (SightseeingFileActivity.forr) this.thing.get(var1);
            if (null == var2) {
                var2 = LayoutInflater.from(this.of).inflate(layout.folder_item, (ViewGroup) null);
            }

            final TextView var5 = (TextView) var2.findViewById(id.tv_folderPathName);
            CheckBox var6 = (CheckBox) var2.findViewById(id.cb_select_one_folder);
            var5.setCompoundDrawablesWithIntrinsicBounds(var4.This(), 0, 0, 0);
            var5.setText(var4.thing());
            var6.setOnCheckedChangeListener(new OnCheckedChangeListener() {
                public void onCheckedChanged(CompoundButton var1, boolean var2) {
                    var5.setSelected(var2);
                    var4.This(var2);
                }
            });
            if (var4.darkness()) {
                var6.setChecked(true);
            } else {
                var6.setChecked(false);
            }

            var2.setOnClickListener(new OnClickListener() {
                public void onClick(View var1) {
                    File var2 = new File(var4.of());
                    if (var2.isDirectory()) {
                        SightseeingFileActivity.this.This(var4.of());
                    }

                }
            });
            return var2;
        }

        public void This(boolean var1) {
            for (int var2 = 0; var2 < this.thing.size(); ++var2) {
                ((SightseeingFileActivity.forr) this.thing.get(var2)).This(var1);
            }

            this.notifyDataSetChanged();
        }

        public void thing() {
            if (this.thing != null) {
                this.thing.clear();
                this.thing = null;
            }

        }
    }

    private static class doo implements Comparator<SightseeingFileActivity.forr> {
        private final Collator This;

        private doo() {
            this.This = Collator.getInstance();
        }

        public int This(SightseeingFileActivity.forr var1, SightseeingFileActivity.forr var2) {
            String var3 = catchh.thing(var1.thing());
            String var4 = catchh.thing(var2.thing());
            return this.This.compare(var3, var4);
        }

        @Override
        public int compare(forr obj1, forr obj2) {
            if (obj1 == obj2) {
                return 0;
            }
            if (obj1 == null) {
                return -1;
            }
            if (obj2 == null) {
                return 1;
            }
            return 0;
        }
    }
}
