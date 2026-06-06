package p356;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import lin.xposed.hook.javaplugin.bean.GroupInfo;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪子兰世.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8898 extends AbstractC8900 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean f25074;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final GroupInfo f25075;

    public C8898(GroupInfo groupInfo, boolean z) {
        AbstractC3056.m6668(-3540653297727983283L);
        this.f25075 = groupInfo;
        this.f25074 = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8898)) {
            return false;
        }
        C8898 c8898 = (C8898) obj;
        return AbstractC4394.m8917(this.f25075, c8898.f25075) && this.f25074 == c8898.f25074;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f25074) + (this.f25075.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540798935774023347L));
        sb.append(this.f25075);
        sb.append(AbstractC3056.m6668(-3540798862759579315L));
        return AbstractC0053.m150(sb, this.f25074, ')');
    }
}
