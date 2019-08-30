package com.rd.xpk.editor;

import com.rd.xpk.editor.modal.AudioObject;
import com.rd.xpk.editor.modal.M;
import com.rd.xpk.editor.modal.iff;

public interface doo {
    boolean addDataSource(final M p0);

    boolean addAudioSource(final AudioObject p0, final boolean p1);

    void reset();

    boolean setAudioNsLevel(final int p0);

    int getAudioNsLevel();

    int registerCustomFilter(final iff p0);
}
