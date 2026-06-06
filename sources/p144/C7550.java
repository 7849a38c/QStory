package p144;

import androidx.compose.foundation.draganddrop.AbstractC0455;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.collections.C4350;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.AbstractC4394;
import kotlinx.coroutines.flow.AbstractC5321;
import kotlinx.coroutines.flow.C5266;
import kotlinx.coroutines.flow.C5295;
import net.bytebuddy.pool.TypePool;
import p253.AbstractC8186;

/* JADX INFO: renamed from: 飘花落叶言子兰楪苏哲世.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7550 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public AbstractC7544 f20450;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C4350 f20451;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C4350 f20452;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C5295 f20453;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C5266 f20454;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C5266 f20455 = AbstractC5321.m10328(C7554.f20470);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public boolean f20456;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public boolean f20457;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public AbstractC7551 f20458;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public int f20459;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final LinkedHashSet f20460;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public boolean f20461;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final LinkedHashSet f20462;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final LinkedHashSet f20463;

    public C7550() {
        C5266 c5266M10328 = AbstractC5321.m10328(new C7543());
        this.f20454 = c5266M10328;
        this.f20453 = new C5295(c5266M10328, null);
        this.f20452 = new C4350();
        this.f20451 = new C4350();
        this.f20462 = new LinkedHashSet();
        this.f20463 = new LinkedHashSet();
        this.f20460 = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final AbstractC7544 m12745(int i) {
        Object next;
        Object next2;
        Object next3;
        C4350 c4350 = this.f20451;
        C4350 c43502 = this.f20452;
        Object obj = null;
        if (i == -1) {
            Iterator it = c43502.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((AbstractC7544) next).m12737()) {
                    break;
                }
            }
            AbstractC7544 abstractC7544 = (AbstractC7544) next;
            if (abstractC7544 != null) {
                return abstractC7544;
            }
            Iterator it2 = c4350.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next4 = it2.next();
                if (((AbstractC7544) next4).m12737()) {
                    obj = next4;
                    break;
                }
            }
            return (AbstractC7544) obj;
        }
        if (i == 0) {
            Iterator it3 = c43502.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                AbstractC7544 abstractC75442 = (AbstractC7544) next2;
                if (abstractC75442.m12737() || abstractC75442.m12736()) {
                    break;
                }
            }
            AbstractC7544 abstractC75443 = (AbstractC7544) next2;
            if (abstractC75443 != null) {
                return abstractC75443;
            }
            for (Object obj2 : c4350) {
                AbstractC7544 abstractC75444 = (AbstractC7544) obj2;
                if (abstractC75444.m12737() || abstractC75444.m12736()) {
                    obj = obj2;
                    break;
                }
            }
            return (AbstractC7544) obj;
        }
        if (i != 1) {
            throw new IllegalStateException(("Unsupported direction: '" + i + "'.").toString());
        }
        Iterator it4 = c43502.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it4.next();
            if (((AbstractC7544) next3).m12736()) {
                break;
            }
        }
        AbstractC7544 abstractC75445 = (AbstractC7544) next3;
        if (abstractC75445 != null) {
            return abstractC75445;
        }
        Iterator it5 = c4350.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next5 = it5.next();
            if (((AbstractC7544) next5).m12736()) {
                obj = next5;
                break;
            }
        }
        return (AbstractC7544) obj;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m12746() {
        boolean z;
        boolean z2;
        C7543 c7543;
        C4350<AbstractC7544> c4350 = this.f20452;
        if (c4350 == null || !c4350.isEmpty()) {
            for (AbstractC7544 abstractC7544 : c4350) {
                if (abstractC7544.m12737() || abstractC7544.m12736()) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        C4350<AbstractC7544> c43502 = this.f20451;
        if (c43502 == null || !c43502.isEmpty()) {
            for (AbstractC7544 abstractC75442 : c43502) {
                if (abstractC75442.m12737() || abstractC75442.m12736()) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        } else {
            z2 = false;
        }
        boolean z3 = z || z2;
        boolean z4 = this.f20457 != z;
        boolean z5 = this.f20461 != z2;
        boolean z6 = this.f20456 != z3;
        LinkedHashSet linkedHashSet = this.f20460;
        if (z4) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((AbstractC7551) it.next()).mo63(z);
            }
        }
        LinkedHashSet linkedHashSet2 = this.f20463;
        if (z5) {
            Iterator it2 = linkedHashSet2.iterator();
            while (it2.hasNext()) {
                ((AbstractC7551) it2.next()).mo63(z2);
            }
        }
        LinkedHashSet linkedHashSet3 = this.f20462;
        if (z6) {
            Iterator it3 = linkedHashSet3.iterator();
            while (it3.hasNext()) {
                ((AbstractC7551) it3.next()).mo63(z3);
            }
        }
        this.f20457 = z;
        this.f20461 = z2;
        this.f20456 = z3;
        AbstractC7544 abstractC7544M12745 = this.f20450;
        if (abstractC7544M12745 == null) {
            abstractC7544M12745 = m12745(0);
        }
        AbstractC7544 abstractC7544M127452 = this.f20450;
        if (abstractC7544M127452 == null) {
            abstractC7544M127452 = m12745(0);
        }
        if (AbstractC4394.m8917(abstractC7544M127452, abstractC7544M12745)) {
            if (abstractC7544M127452 == null) {
                c7543 = new C7543();
            } else {
                ArrayList arrayList = new ArrayList();
                for (AbstractC7544 abstractC75443 : c4350) {
                    if (abstractC75443.m12737() && !abstractC75443.f20437.isEmpty()) {
                        arrayList.addAll(abstractC75443.f20437);
                    }
                }
                for (AbstractC7544 abstractC75444 : c43502) {
                    if (abstractC75444.m12737() && !abstractC75444.f20437.isEmpty()) {
                        arrayList.addAll(abstractC75444.f20437);
                    }
                }
                AbstractC0455 abstractC0455 = abstractC7544M127452.f20438;
                List list = abstractC7544M127452.f20436;
                abstractC0455.getClass();
                list.getClass();
                ListBuilder listBuilderM13684 = AbstractC8186.m13684();
                AbstractC4343.m8794(arrayList, listBuilderM13684);
                listBuilderM13684.add(abstractC0455);
                AbstractC4343.m8794(list, listBuilderM13684);
                c7543 = new C7543(arrayList.size(), listBuilderM13684.build());
            }
            C5266 c5266 = this.f20454;
            if (AbstractC4394.m8917((C7543) c5266.getValue(), c7543)) {
                return;
            }
            c5266.m10307(null, c7543);
            Iterator it4 = linkedHashSet.iterator();
            while (it4.hasNext()) {
                ((AbstractC7551) it4.next()).getClass();
            }
            Iterator it5 = linkedHashSet2.iterator();
            while (it5.hasNext()) {
                ((AbstractC7551) it5.next()).getClass();
            }
            Iterator it6 = linkedHashSet3.iterator();
            while (it6.hasNext()) {
                ((AbstractC7551) it6.next()).getClass();
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m12747(C7546 c7546, AbstractC7551 abstractC7551, int i) {
        c7546.getClass();
        if (abstractC7551.f20465 == null) {
            (i != 0 ? i != 1 ? this.f20462 : this.f20463 : this.f20460).add(abstractC7551);
            abstractC7551.f20465 = c7546;
            ((C7543) this.f20453.f14880.getValue()).getClass();
            abstractC7551.mo63(i != 0 ? i != 1 ? this.f20456 : this.f20461 : this.f20457);
            return;
        }
        StringBuilder sb = new StringBuilder("Input '");
        sb.append(abstractC7551);
        C7546 c75462 = abstractC7551.f20465;
        sb.append("' is already added to dispatcher ");
        sb.append(c75462);
        sb.append(TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH);
        throw new IllegalArgumentException(sb.toString().toString());
    }
}
