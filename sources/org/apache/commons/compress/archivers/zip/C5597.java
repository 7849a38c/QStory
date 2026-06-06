package org.apache.commons.compress.archivers.zip;

import androidx.activity.AbstractC0053;
import java.io.IOException;
import p376.C8975;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: org.apache.commons.compress.archivers.zip.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5597 extends C8975 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final long m10909(int i) throws IOException {
        if (i >= 0 && i <= 8) {
            return m14565(i);
        }
        C5880.m11229(AbstractC0053.m161(i, "Trying to read ", " bits, at most 8 are allowed"));
        return 0L;
    }
}
