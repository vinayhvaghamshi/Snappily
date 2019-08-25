package com.rd.xpk.editor;

import com.rd.xpk.editor.modal.AudioObject;
import com.rd.xpk.editor.modal.M;
import com.rd.xpk.editor.modal.iff;

public interface doo {
        boolean addDataSource(M var1);

        boolean addAudioSource(AudioObject var1, boolean var2);

        void reset();

        boolean setAudioNsLevel(int var1);

        int getAudioNsLevel();

        int registerCustomFilter(iff var1);
        }
