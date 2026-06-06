package p070;

import androidx.activity.AbstractC0053;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4346;
import kotlin.collections.C4342;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import net.bytebuddy.pool.TypePool;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世楪哲兰子苏.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6899 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final List f18411;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f18412;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f18413;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f18414;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int[] f18415;

    public AbstractC6899(int... iArr) {
        List listM8804;
        this.f18415 = iArr;
        Integer numM8846 = AbstractC4346.m8846(iArr, 0);
        this.f18414 = numM8846 != null ? numM8846.intValue() : -1;
        Integer numM88462 = AbstractC4346.m8846(iArr, 1);
        this.f18413 = numM88462 != null ? numM88462.intValue() : -1;
        Integer numM88463 = AbstractC4346.m8846(iArr, 2);
        this.f18412 = numM88463 != null ? numM88463.intValue() : -1;
        if (iArr.length <= 3) {
            listM8804 = EmptyList.INSTANCE;
        } else {
            if (iArr.length > 1024) {
                C5880.m11230(AbstractC0053.m154(new StringBuilder("BinaryVersion with length more than 1024 are not supported. Provided length "), iArr.length, TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH));
                throw null;
            }
            listM8804 = AbstractC4343.m8804(new C4342(iArr).subList(3, iArr.length));
        }
        this.f18411 = listM8804;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        AbstractC6899 abstractC6899 = (AbstractC6899) obj;
        return this.f18414 == abstractC6899.f18414 && this.f18413 == abstractC6899.f18413 && this.f18412 == abstractC6899.f18412 && AbstractC4394.m8917(this.f18411, abstractC6899.f18411);
    }

    public final int hashCode() {
        int i = this.f18414;
        int i2 = (i * 31) + this.f18413 + i;
        int i3 = (i2 * 31) + this.f18412 + i2;
        return this.f18411.hashCode() + (i3 * 31) + i3;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        for (int i : this.f18415) {
            if (i == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList.isEmpty() ? "unknown" : AbstractC4343.m8813(arrayList, ".", null, null, null, 62);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean m12157(int i, int i2, int i3) {
        int i4 = this.f18414;
        if (i4 > i) {
            return true;
        }
        if (i4 < i) {
            return false;
        }
        int i5 = this.f18413;
        if (i5 > i2) {
            return true;
        }
        return i5 >= i2 && this.f18412 >= i3;
    }
}
