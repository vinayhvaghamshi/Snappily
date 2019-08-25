package com.rd.dooo.dooo.ifff;

import com.rd.dooo.forrr.dooo.intt;
import com.rd.dooo.forrr.ifff.longg;
import com.rd.vecore.graphics.Path;

import java.util.ArrayList;
import java.util.List;

public class bytee {
    private final List<doo<longg, Path>> This;
    private final List<doo<Integer, Integer>> thing;
    private final List<com.rd.dooo.forrr.ifff.bytee> of;

    public bytee(List<com.rd.dooo.forrr.ifff.bytee> var1) {
        this.of = var1;
        this.This = new ArrayList(var1.size());
        this.thing = new ArrayList(var1.size());

        for (int var2 = 0; var2 < var1.size(); ++var2) {
            this.This.add(((com.rd.dooo.forrr.ifff.bytee) var1.get(var2)).thing().This());
            intt var3 = ((com.rd.dooo.forrr.ifff.bytee) var1.get(var2)).of();
            this.thing.add(var3.This());
        }

    }

    public List<com.rd.dooo.forrr.ifff.bytee> This() {
        return this.of;
    }

    public List<doo<longg, Path>> thing() {
        return this.This;
    }

    public List<doo<Integer, Integer>> of() {
        return this.thing;
    }
}
