package androidx.compose.ui.semantics;

import java.util.Comparator;
import kotlin.Pair;
import p112.C7324;

/* JADX INFO: renamed from: androidx.compose.ui.semantics.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1936 implements Comparator {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f5698;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final C1936 f5696 = new C1936(0);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final C1936 f5697 = new C1936(1);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static final C1936 f5695 = new C1936(2);

    public /* synthetic */ C1936(int i) {
        this.f5698 = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f5698) {
            case 0:
                C7324 c7324M3655 = ((C1953) obj).m3655();
                C7324 c7324M36552 = ((C1953) obj2).m3655();
                int iCompare = Float.compare(c7324M3655.f19544, c7324M36552.f19544);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(c7324M3655.f19543, c7324M36552.f19543);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(c7324M3655.f19541, c7324M36552.f19541);
                return iCompare3 != 0 ? iCompare3 : Float.compare(c7324M3655.f19542, c7324M36552.f19542);
            case 1:
                C7324 c7324M36553 = ((C1953) obj).m3655();
                C7324 c7324M36554 = ((C1953) obj2).m3655();
                int iCompare4 = Float.compare(c7324M36554.f19542, c7324M36553.f19542);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(c7324M36553.f19543, c7324M36554.f19543);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(c7324M36553.f19541, c7324M36554.f19541);
                return iCompare6 != 0 ? iCompare6 : Float.compare(c7324M36554.f19544, c7324M36553.f19544);
            default:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                int iCompare7 = Float.compare(((C7324) pair.getFirst()).f19543, ((C7324) pair2.getFirst()).f19543);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((C7324) pair.getFirst()).f19541, ((C7324) pair2.getFirst()).f19541);
        }
    }
}
