package com.rd.dooo.dooo.ifff;

import com.rd.dooo.tryyy.forr;

import java.util.ArrayList;
import java.util.List;

public abstract class doo<K, A> {
    final List<com.rd.dooo.dooo.ifff.doo.dooo> This = new ArrayList();
    private boolean darkness = false;
    private List<? extends com.rd.dooo.tryyy.doo<K>> I;
    private float acknowledge = 0.0F;
    protected forr<A> thing;
    private com.rd.dooo.tryyy.doo<K> mine;
    private float From = 0.0F;
    private float The = 1.0F;
    String of = "BASEKeyFrameAnimation";

    public doo(int passValue) {
        if(passValue==1){
            this.I =  new ArrayList<>();
            if (!I.isEmpty()) {
                this.From = ((com.rd.dooo.tryyy.doo) I.get(0)).thing();
                this.The = ((com.rd.dooo.tryyy.doo) I.get(I.size() - 1)).of();
            }
        }
    }

    public doo(List<? extends com.rd.dooo.tryyy.doo<K>> var1) {
        this.I = var1;
        if (!var1.isEmpty()) {
            this.From = ((com.rd.dooo.tryyy.doo) var1.get(0)).thing();
            this.The = ((com.rd.dooo.tryyy.doo) var1.get(var1.size() - 1)).of();
        }

    }

    public void This() {
        this.darkness = true;
    }

    public void This(com.rd.dooo.dooo.ifff.doo.dooo var1) {
        this.This.add(var1);
    }

    public void This(float var1) {
        float var2 = this.The();
        if (var1 < var2) {
            var1 = var2;
        } else {
            float var3;
            if (var1 > (var3 = this.darkness())) {
                var1 = var3;
            }
        }

        if (var1 != this.acknowledge) {
            this.acknowledge = var1;
            this.thing();
        }

    }

    public void thing() {
        int var1 = this.This.size();

        for (int var2 = 0; var2 < var1; ++var2) {
            ((com.rd.dooo.dooo.ifff.doo.dooo) this.This.get(var2)).This();
        }

    }

    private com.rd.dooo.tryyy.doo<K> mine() {
        if (this.mine != null && this.mine.This(this.acknowledge)) {
            return this.mine;
        } else {
            int var1 = this.I.size();
            com.rd.dooo.tryyy.doo var2 = (com.rd.dooo.tryyy.doo) this.I.get(var1 - 1);
            if (this.acknowledge < var2.thing()) {
                for (int var3 = var1 - 1; var3 >= 0; --var3) {
                    var2 = (com.rd.dooo.tryyy.doo) this.I.get(var3);
                    if (var2.This(this.acknowledge)) {
                        break;
                    }
                }
            }

            this.mine = var2;
            return var2;
        }
    }

    float of() {
        if (this.darkness) {
            return 0.0F;
        } else {
            com.rd.dooo.tryyy.doo var1 = this.mine();
            if (var1.darkness()) {
                return 0.0F;
            } else {
                float var2 = this.acknowledge - var1.thing();
                float var3 = var1.of() - var1.thing();
                return var2 / var3;
            }
        }
    }

    private float From() {
        com.rd.dooo.tryyy.doo var1 = this.mine();
        return var1.darkness() ? 0.0F : var1.of.getInterpolation(this.of());
    }

    private float The() {
        return this.From;
    }

    float darkness() {
        return this.The;
    }

    public A I() {
        return this.This(this.mine(), this.From());
    }

    public float acknowledge() {
        return this.acknowledge;
    }

    abstract A This(com.rd.dooo.tryyy.doo<K> var1, float var2);

    public interface dooo {
        void This();
    }
}
