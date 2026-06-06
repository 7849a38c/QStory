package p324;

import java.io.File;
import java.util.Comparator;
import p175.AbstractC7734;

/* JADX INFO: renamed from: 飘花落叶言苏世兰楪子哲.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8736 implements Comparator {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ File f24638;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f24639;

    public /* synthetic */ C8736(File file, int i) {
        this.f24639 = i;
        this.f24638 = file;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.f24639;
        File file = this.f24638;
        switch (i) {
            case 0:
                return AbstractC7734.m13027(Long.valueOf(new File(file, (String) obj).lastModified()), Long.valueOf(new File(file, (String) obj2).lastModified()));
            default:
                return AbstractC7734.m13027(Long.valueOf(new File(file, (String) obj2).lastModified()), Long.valueOf(new File(file, (String) obj).lastModified()));
        }
    }
}
