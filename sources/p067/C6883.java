package p067;

import com.alibaba.fastjson2.AbstractC2904;
import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: 飘花落叶言世楪兰子苏哲.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6883 extends AbstractC2904 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final String f18339;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String f18340;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6883(String str, String str2) {
        super(12);
        str.getClass();
        str2.getClass();
        this.f18340 = str;
        this.f18339 = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6883)) {
            return false;
        }
        C6883 c6883 = (C6883) obj;
        return AbstractC4394.m8917(this.f18340, c6883.f18340) && AbstractC4394.m8917(this.f18339, c6883.f18339);
    }

    public final int hashCode() {
        return this.f18339.hashCode() + (this.f18340.hashCode() * 31);
    }

    @Override // com.alibaba.fastjson2.AbstractC2904
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final String mo6280() {
        return this.f18340 + ':' + this.f18339;
    }
}
