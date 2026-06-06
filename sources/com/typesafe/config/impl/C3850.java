package com.typesafe.config.impl;

import androidx.compose.ui.graphics.C1609;

/* JADX INFO: renamed from: com.typesafe.config.impl.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3850 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C3841 f12072;

    public C3850(C3841 c3841) {
        this.f12072 = c3841;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AbstractC3842 m8242(C3852 c3852) {
        C1609 c1609;
        C1609[] c1609Arr = this.f12072.f12061;
        Object objM2954 = null;
        if (c1609Arr.length != 0 && (c1609 = c1609Arr[Math.abs(c3852.hashCode()) % c1609Arr.length]) != null) {
            objM2954 = c1609.m2954(c3852);
        }
        return (AbstractC3842) objM2954;
    }
}
