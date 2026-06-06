package p167;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import p075.C6954;

/* JADX INFO: renamed from: 飘花落叶言子哲苏兰楪世.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7689 extends C6954 {
    @Override // p075.C6954
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final Signature[] mo12239(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
