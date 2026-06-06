package p067;

import com.alibaba.fastjson2.AbstractC2904;
import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: 飘花落叶言世楪兰子苏哲.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6882 extends AbstractC2904 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final String f18337;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String f18338;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6882(String str, String str2) {
        super(12);
        str.getClass();
        str2.getClass();
        this.f18338 = str;
        this.f18337 = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6882)) {
            return false;
        }
        C6882 c6882 = (C6882) obj;
        return AbstractC4394.m8917(this.f18338, c6882.f18338) && AbstractC4394.m8917(this.f18337, c6882.f18337);
    }

    public final int hashCode() {
        return this.f18337.hashCode() + (this.f18338.hashCode() * 31);
    }

    @Override // com.alibaba.fastjson2.AbstractC2904
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final String mo6280() {
        return this.f18338 + this.f18337;
    }
}
