package com.google.gson;

import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: com.google.gson.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3244 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C3244 f10910 = new C3244("", "", false);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean f10911;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f10912;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f10913;

    static {
        new C3244("\n", "  ", true);
    }

    public C3244(String str, String str2, boolean z) {
        if (!str.matches("[\r\n]*")) {
            C5880.m11230("Only combinations of \\n and \\r are allowed in newline.");
            throw null;
        }
        if (!str2.matches("[ \t]*")) {
            C5880.m11230("Only combinations of spaces and tabs are allowed in indent.");
            throw null;
        }
        this.f10913 = str;
        this.f10912 = str2;
        this.f10911 = z;
    }
}
