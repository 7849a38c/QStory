package com.kongzue.dialogx.interfaces;

import com.kongzue.dialogx.DialogX$IMPL_MODE;

/* JADX INFO: renamed from: com.kongzue.dialogx.interfaces.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC3738 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final /* synthetic */ int[] f11596;

    static {
        int[] iArr = new int[DialogX$IMPL_MODE.values().length];
        f11596 = iArr;
        try {
            iArr[DialogX$IMPL_MODE.WINDOW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f11596[DialogX$IMPL_MODE.DIALOG_FRAGMENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f11596[DialogX$IMPL_MODE.FLOATING_ACTIVITY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
