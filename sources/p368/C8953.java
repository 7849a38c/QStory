package p368;

import com.google.flatbuffers.C3218;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import org.luckypray.dexkit.query.matchers.C5713;
import org.luckypray.dexkit.result.C5723;
import org.luckypray.dexkit.result.C5727;
import org.luckypray.dexkit.result.ClassDataList;
import org.luckypray.dexkit.result.MethodDataList;
import p364.AbstractC8940;

/* JADX INFO: renamed from: 飘花落叶言苏子兰楪哲世.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8953 extends AbstractC8940 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public C5713 f25177;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public MethodDataList f25178;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public ClassDataList f25179;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public List f25180;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public List f25181;

    @Override // com.bumptech.glide.AbstractC3055
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final int mo6650(C3218 c3218) {
        int iM7314;
        int iM73142;
        int iM7319;
        int iM73192;
        List list = this.f25181;
        if (list != null) {
            ArrayList arrayList = new ArrayList(AbstractC4344.m8832(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(c3218.m7315((String) it.next())));
            }
            iM7314 = c3218.m7314(AbstractC4343.m8807(arrayList));
        } else {
            iM7314 = 0;
        }
        List list2 = this.f25180;
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList(AbstractC4344.m8832(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(c3218.m7315((String) it2.next())));
            }
            iM73142 = c3218.m7314(AbstractC4343.m8807(arrayList2));
        } else {
            iM73142 = 0;
        }
        ClassDataList classDataList = this.f25179;
        if (classDataList != null) {
            ArrayList arrayList3 = new ArrayList(AbstractC4344.m8832(classDataList, 10));
            Iterator<C5723> it3 = classDataList.iterator();
            while (it3.hasNext()) {
                arrayList3.add(Long.valueOf(it3.next().m14537()));
            }
            long[] jArrM8805 = AbstractC4343.m8805(arrayList3);
            c3218.m7313(8, jArrM8805.length, 8);
            for (int length = jArrM8805.length - 1; -1 < length; length--) {
                c3218.m7307(jArrM8805[length]);
            }
            iM7319 = c3218.m7319();
        } else {
            iM7319 = 0;
        }
        MethodDataList methodDataList = this.f25178;
        if (methodDataList != null) {
            ArrayList arrayList4 = new ArrayList(AbstractC4344.m8832(methodDataList, 10));
            Iterator<C5727> it4 = methodDataList.iterator();
            while (it4.hasNext()) {
                arrayList4.add(Long.valueOf(it4.next().m14537()));
            }
            long[] jArrM88052 = AbstractC4343.m8805(arrayList4);
            c3218.m7313(8, jArrM88052.length, 8);
            for (int length2 = jArrM88052.length - 1; -1 < length2; length2--) {
                c3218.m7307(jArrM88052[length2]);
            }
            iM73192 = c3218.m7319();
        } else {
            iM73192 = 0;
        }
        C5713 c5713 = this.f25177;
        int iMo6650 = c5713 != null ? c5713.mo6650(c3218) : 0;
        c3218.m7312(7);
        c3218.m7305(6, iMo6650);
        c3218.m7305(4, iM73192);
        c3218.m7305(3, iM7319);
        c3218.m7305(1, iM73142);
        c3218.m7305(0, iM7314);
        int iM7318 = c3218.m7318();
        c3218.m7316(iM7318);
        return iM7318;
    }
}
