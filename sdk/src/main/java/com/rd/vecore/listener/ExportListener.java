package com.rd.vecore.listener;

public interface ExportListener {
    void onExportStart();

    boolean onExporting(int var1, int var2);

    void onExportEnd(int var1);
}
