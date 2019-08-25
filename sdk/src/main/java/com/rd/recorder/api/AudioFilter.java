package com.rd.recorder.api;

public enum AudioFilter {
    AUDIO_FILTER_NORMAL,
    AUDIO_FILTER_BOY,
    AUDIO_FILTER_GIRL,
    AUDIO_FILTER_MONSTER,
    AUDIO_FILTER_CARTOON,
    AUDIO_FILTER_REVERB,
    AUDIO_FILTER_ECHO,
    AUDIO_FILTER_ECHO2,
    AUDIO_FILTER_ECHO3,
    AUDIO_FILTER_ECHO4,
    AUDIO_FILTER_ROOM,
    AUDIO_FILTER_DANCE,
    AUDIO_FILTER_KTV,
    AUDIO_FILTER_FACTORY,
    AUDIO_FILTER_ARENA,
    AUDIO_FILTER_ELECTRI;

    private AudioFilter() {
    }

    public static AudioFilter valueOf(int var0) {
        return var0 >= 0 && var0 < values().length ? values()[var0] : AUDIO_FILTER_NORMAL;
    }
}
