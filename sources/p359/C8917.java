package p359;

import java.util.function.Predicate;
import org.apache.commons.io.filefilter.NameFileFilter;
import org.apache.commons.io.filefilter.PrefixFileFilter;
import org.apache.commons.io.filefilter.SuffixFileFilter;
import org.apache.commons.io.filefilter.WildcardFileFilter;

/* JADX INFO: renamed from: 飘花落叶言苏子世哲兰楪.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8917 implements Predicate {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ AbstractC8922 f25109;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ String f25110;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f25111;

    public /* synthetic */ C8917(AbstractC8922 abstractC8922, String str, int i) {
        this.f25111 = i;
        this.f25109 = abstractC8922;
        this.f25110 = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f25111;
        String str = this.f25110;
        AbstractC8922 abstractC8922 = this.f25109;
        switch (i) {
            case 0:
                return ((NameFileFilter) abstractC8922).lambda$acceptBaseName$0(str, (String) obj);
            case 1:
                return ((PrefixFileFilter) abstractC8922).lambda$accept$0(str, (String) obj);
            case 2:
                return ((SuffixFileFilter) abstractC8922).lambda$accept$0(str, (String) obj);
            default:
                return ((WildcardFileFilter) abstractC8922).lambda$accept$0(str, (String) obj);
        }
    }
}
