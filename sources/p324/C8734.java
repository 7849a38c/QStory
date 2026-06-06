package p324;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import java.util.List;
import java.util.Set;
import kotlin.collections.AbstractC4346;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p075.C6954;

/* JADX INFO: renamed from: 飘花落叶言苏世兰楪子哲.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8734 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final Set f24628;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final C6954 f24629;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final String f24630;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int f24631;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String f24632;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f24633;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final List f24634;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f24635;

    static {
        AbstractC3056.m6668(-3540558941591457459L);
        f24629 = new C6954(23);
        f24628 = AbstractC4346.m8852(new String[]{AbstractC3056.m6668(-3540557245079375539L), AbstractC3056.m6668(-3540557227899506355L), AbstractC3056.m6668(-3540557189244800691L), AbstractC3056.m6668(-3540557721820745395L), AbstractC3056.m6668(-3540557704640876211L), AbstractC3056.m6668(-3540557683166039731L)});
    }

    public C8734(String str, List list, String str2, String str3, int i, String str4) {
        AbstractC6133.m11546(-3540478612818120371L, -3540431235033878195L, str);
        list.getClass();
        AbstractC3056.m6668(-3540601551962001075L);
        str2.getClass();
        AbstractC6133.m11546(-3540430771177410227L, -3540559147749887667L, str3);
        str4.getClass();
        this.f24635 = str;
        this.f24634 = list;
        this.f24633 = str2;
        this.f24632 = str3;
        this.f24631 = i;
        this.f24630 = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8734)) {
            return false;
        }
        C8734 c8734 = (C8734) obj;
        return AbstractC4394.m8917(this.f24635, c8734.f24635) && AbstractC4394.m8917(this.f24634, c8734.f24634) && AbstractC4394.m8917(this.f24633, c8734.f24633) && AbstractC4394.m8917(this.f24632, c8734.f24632) && this.f24631 == c8734.f24631 && AbstractC4394.m8917(this.f24630, c8734.f24630);
    }

    public final int hashCode() {
        return this.f24630.hashCode() + AbstractC0053.m143(this.f24631, AbstractC6133.m11539(AbstractC6133.m11539(AbstractC0053.m159(this.f24634, this.f24635.hashCode() * 31, 31), 31, this.f24633), 31, this.f24632), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540557442647871155L));
        AbstractC6133.m11531(sb, this.f24635, -3540557343863623347L);
        sb.append(this.f24634);
        sb.append(AbstractC3056.m6668(-3540423190560132787L));
        AbstractC6133.m11531(sb, this.f24633, -3540557309503884979L);
        AbstractC6133.m11531(sb, this.f24632, -3540653409397132979L);
        AbstractC6133.m11533(sb, this.f24631, -3540557283734081203L);
        return AbstractC0053.m155(sb, this.f24630, ')');
    }

    public C8734(String str) {
        this(str, EmptyList.INSTANCE, AbstractC3056.m6668(-3540498958078201523L), AbstractC3056.m6668(-3540498958078201523L), 1, AbstractC3056.m6668(-3540498958078201523L));
    }
}
