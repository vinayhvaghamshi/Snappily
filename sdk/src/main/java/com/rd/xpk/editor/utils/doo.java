package com.rd.xpk.editor.utils;

public class doo {
    private static boolean This = false;

    public doo() {
    }

    public static void loadLibrary() {
        if (!This) {
            System.loadLibrary("RdBase");
            System.loadLibrary("RdVECore");
            System.loadLibrary("RdVECoreImpl");
            This = true;
        }

    }

    public static boolean isLibraryLoaded() {
        return This;
    }
}
