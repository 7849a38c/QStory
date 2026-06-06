package p147;

import androidx.activity.AbstractC0053;
import java.math.BigInteger;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.text.AbstractC5143;
import net.bytebuddy.pool.TypePool;
import p116.C7338;

/* JADX INFO: renamed from: 飘花落叶言子兰苏哲世楪.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7567 implements Comparable {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public static final C7567 f20495;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final InterfaceC5183 f20496 = AbstractC5186.m10210(new C7338(this, 6));

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final String f20497;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final int f20498;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final int f20499;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final int f20500;

    static {
        new C7567(0, 0, "", 0);
        f20495 = new C7567(0, 1, "", 0);
        new C7567(1, 0, "", 0);
    }

    public C7567(int i, int i2, String str, int i3) {
        this.f20500 = i;
        this.f20498 = i2;
        this.f20499 = i3;
        this.f20497 = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C7567 c7567 = (C7567) obj;
        c7567.getClass();
        Object value = this.f20496.getValue();
        value.getClass();
        Object value2 = c7567.f20496.getValue();
        value2.getClass();
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7567)) {
            return false;
        }
        C7567 c7567 = (C7567) obj;
        return this.f20500 == c7567.f20500 && this.f20498 == c7567.f20498 && this.f20499 == c7567.f20499;
    }

    public final int hashCode() {
        return ((((527 + this.f20500) * 31) + this.f20498) * 31) + this.f20499;
    }

    public final String toString() {
        String str = this.f20497;
        String strConcat = !AbstractC5143.m10164(str) ? "-".concat(str) : "";
        StringBuilder sb = new StringBuilder();
        sb.append(this.f20500);
        sb.append(TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH);
        sb.append(this.f20498);
        sb.append(TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH);
        return AbstractC0053.m147(sb, strConcat, this.f20499);
    }
}
