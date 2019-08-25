package com.rd.vecore.models;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.models.dooo.doo;
import com.rd.vecore.models.dooo.iff;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.EnhanceVideoEditor.bytee;
import com.rd.xpk.editor.modal.forr;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Scene implements Parcelable, VisualFilterInterface, forr {
    private List<MediaObject> This = new ArrayList();
    private Transition thing;
    private PermutationMode of;
    private float darkness;
    private List<doo> I;
    private Object acknowledge;
    public static final Creator<Scene> CREATOR = new Creator<Scene>() {
        public Scene createFromParcel(Parcel var1) {
            return new Scene(var1);
        }

        public Scene[] newArray(int var1) {
            return new Scene[var1];
        }
    };

    public Scene() {
        this.of = PermutationMode.LINEAR_MODE;
        this.darkness = 1.0F;
    }

    public Scene(String var1) throws InvalidArgumentException {
        this.of = PermutationMode.LINEAR_MODE;
        this.darkness = 1.0F;
        this.addMedia(var1);
    }

    public MediaObject addMedia(String var1) throws InvalidArgumentException {
        MediaObject var2 = new MediaObject(var1);
        this.This.add(var2);
        if (this.of == PermutationMode.COMBINATION_MODE) {
            Iterator var3 = this.This.iterator();

            while (var3.hasNext()) {
                MediaObject var4 = (MediaObject) var3.next();
                var4.setBackgroundVisiable(false);
            }
        }

        return var2;
    }

    public void addAEFragment(AEFragmentInfo var1, float var2, float var3) {
        if (this.I == null) {
            this.I = new ArrayList();
        }

        this.I.add(new doo((iff) var1, var2, var3, false));
    }

    public void addAEFragment(AEFragmentInfo var1) {
        this.addAEFragment(var1, 0.0F, 0.0F);
    }

    public void addMedia(MediaObject var1) {
        this.This.add(var1);
    }

    public List<doo> getAllAEFragmentList() {
        return this.I;
    }

    public void setDisAspectRatio(float var1) {
        this.darkness = Math.max(0.1F, Math.min(var1, 2.0F));
        this.of = PermutationMode.COMBINATION_MODE;
    }

    public void changeFilterList(List<VisualFilterConfig> var1) throws InvalidArgumentException {
        int var2 = this.This.size();

        for (int var3 = 0; var3 < var2; ++var3) {
            ((MediaObject) this.This.get(var3)).changeFilterList(var1);
        }

    }

    public void changeFilter(int var1, float... var2) throws InvalidArgumentException {
        int var3 = this.This.size();

        for (int var4 = 0; var4 < var3; ++var4) {
            ((MediaObject) this.This.get(var4)).changeFilter(var1, var2);
        }

    }

    public void changeFilter(VisualFilterConfig var1) throws InvalidArgumentException {
        if (null != this.This) {
            int var2 = this.This.size();

            for (int var3 = 0; var3 < var2; ++var3) {
                ((MediaObject) this.This.get(var3)).changeFilter(var1);
            }
        }

    }

    public List<VisualFilterConfig> getFilterList() {
        return this.This != null && this.This.size() > 0 ? ((MediaObject) this.This.get(0)).getFilterList() : null;
    }

    public List<MediaObject> getAllMedia() {
        return this.This;
    }

    public Transition setTransition(TransitionType var1, String var2) {
        if (this.thing == null) {
            this.thing = new Transition(var1, var2);
        } else {
            this.thing.setType(var1);
            this.thing.setGrayAlphaPath(var2);
        }

        return this.thing;
    }

    public void setTransition(Transition var1) {
        this.thing = var1;
    }

    public Transition getTransition() {
        return this.thing;
    }

    public float getDuration() {
        float var1 = 0.0F;
        if (this.This != null && this.This.size() != 0) {
            Iterator var2;
            MediaObject var3;
            float var4;
            if (this.of == PermutationMode.COMBINATION_MODE) {
                for (var2 = this.This.iterator(); var2.hasNext(); var1 = Math.max(var1, var4)) {
                    var3 = (MediaObject) var2.next();
                    var4 = var3.getTimelineTo();
                    if (var4 == 0.0F) {
                        var4 = var3.getDuration();
                    }
                }
            } else {
                for (var2 = this.This.iterator(); var2.hasNext(); var1 += Math.max(0.0F, var3.getDuration())) {
                    var3 = (MediaObject) var2.next();
                }
            }

            return var1;
        } else {
            return 0.0F;
        }
    }

    public float getTimeLineDuation() {
        float var1 = 0.0F;
        if (this.This != null && this.This.size() != 0) {
            Iterator var2;
            MediaObject var3;
            if (this.of == PermutationMode.COMBINATION_MODE) {
                for (var2 = this.This.iterator(); var2.hasNext(); var1 = Math.max(var1, Math.max(var3.getTimelineTo(), var3.getDuration()))) {
                    var3 = (MediaObject) var2.next();
                }
            } else {
                for (var2 = this.This.iterator(); var2.hasNext(); var1 += Math.max(0.0F, var3.getDuration())) {
                    var3 = (MediaObject) var2.next();
                }
            }

            return var1;
        } else {
            return 0.0F;
        }
    }

    public void setPermutationMode(PermutationMode var1) {
        this.of = var1;
        if (this.of == PermutationMode.COMBINATION_MODE) {
            Iterator var2 = this.This.iterator();

            while (var2.hasNext()) {
                MediaObject var3 = (MediaObject) var2.next();
                var3.setBackgroundVisiable(false);
            }
        }

    }

    public PermutationMode getPermutationMode() {
        return this.of;
    }

    public Object getTag() {
        return this.acknowledge;
    }

    public void setTag(Object var1) {
        this.acknowledge = var1;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString("190105SceneObj");
        var1.writeInt(1);
        var1.writeFloat(this.darkness);
        if (this.acknowledge instanceof Parcelable) {
            var1.writeInt(-200);
            var1.writeParcelable((Parcelable) this.acknowledge, var2);
        } else if (this.acknowledge instanceof Serializable) {
            var1.writeInt(-201);
            var1.writeSerializable((Serializable) this.acknowledge);
        } else {
            var1.writeInt(-202);
        }

        var1.writeTypedList(this.This);
        var1.writeParcelable(this.thing, var2);
        var1.writeInt(this.of == null ? -1 : this.of.ordinal());
    }

    protected Scene(Parcel var1) {
        this.of = PermutationMode.LINEAR_MODE;
        this.darkness = 1.0F;
        int var2 = var1.dataPosition();
        String var3 = var1.readString();
        int var4;
        if ("190105SceneObj".equals(var3)) {
            var4 = var1.readInt();
            this.darkness = var1.readFloat();
            int var5 = var1.readInt();
            if (var5 == -200) {
                this.acknowledge = var1.readParcelable(this.getClass().getClassLoader());
            } else if (var5 == -201) {
                this.acknowledge = var1.readSerializable();
            } else {
                this.acknowledge = null;
            }
        } else {
            var1.setDataPosition(var2);
        }

        this.This = var1.createTypedArrayList(MediaObject.CREATOR);
        if (null == this.This) {
            this.This = new ArrayList();
        }

        this.thing = (Transition) var1.readParcelable(Transition.class.getClassLoader());
        var4 = var1.readInt();
        this.of = var4 == -1 ? null : PermutationMode.values()[var4];
    }

    public float getDisAspectRatioByCombination() {
        return this.darkness;
    }

    public float getDisAspectRatio(float var1) {
        if (this.of == PermutationMode.COMBINATION_MODE) {
            return this.darkness;
        } else if (this.This != null) {
            if (this.This.size() == 1) {
                return ((MediaObject) this.This.get(0)).getDisAspectRatio(var1);
            } else {
                return this.This.size() > 1 ? EnhanceVideoEditor.getMediaObjectOutSize(new ArrayList(this.This), (bytee) null, var1, 640, false, false) : var1;
            }
        } else {
            return var1;
        }
    }

    public boolean isMultiMediaObjects() {
        return this.This != null && this.This.size() > 1;
    }
}
