package p359;

import java.io.File;
import java.util.function.Predicate;
import org.apache.commons.io.filefilter.AndFileFilter;
import org.apache.commons.io.filefilter.OrFileFilter;
import org.apache.commons.io.filefilter.WildcardFilter;

/* JADX INFO: renamed from: 飘花落叶言苏子世哲兰楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8920 implements Predicate {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ File f25116;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f25117;

    public /* synthetic */ C8920(File file, int i) {
        this.f25117 = i;
        this.f25116 = file;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f25117;
        File file = this.f25116;
        switch (i) {
            case 0:
                return AndFileFilter.lambda$accept$0(file, (InterfaceC8918) obj);
            case 1:
                return OrFileFilter.lambda$accept$0(file, (InterfaceC8918) obj);
            default:
                return WildcardFilter.lambda$accept$0(file, (String) obj);
        }
    }
}
