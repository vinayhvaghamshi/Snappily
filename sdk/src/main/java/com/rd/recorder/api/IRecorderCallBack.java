package com.rd.recorder.api;

public interface IRecorderCallBack {
    void onCamera(int var1, String var2);

    void onPrepared(int var1, String var2);

    void onPermissionFailed(int var1, String var2);

    void onGetRecordStatus(int var1, int var2, int var3);

    void onRecordBegin(int var1, String var2);

    void onRecordFailed(int var1, String var2);

    void onRecordEnd(int var1, String var2);
}
