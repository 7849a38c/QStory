package com.android.dx.command.findusages;

import java.io.File;
import java.io.PrintWriter;
import p292.C8563;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class Main {
    public static void main(String[] strArr) {
        String str = strArr[0];
        String str2 = strArr[1];
        String str3 = strArr[2];
        C8563 c8563 = new C8563(new File(str));
        PrintWriter printWriter = new PrintWriter(System.out);
        new FindUsages(c8563, str2, str3, printWriter).findUsages();
        printWriter.flush();
    }
}
