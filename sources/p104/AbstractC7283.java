package p104;

import com.bumptech.glide.AbstractC3055;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.C4564;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.AbstractC4772;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: 飘花落叶言世苏楪子兰哲.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7283 implements InterfaceC7276 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f19393;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC6554 f19394;

    public AbstractC7283(String str, InterfaceC6554 interfaceC6554) {
        this.f19394 = interfaceC6554;
        this.f19393 = "must return ".concat(str);
    }

    @Override // p104.InterfaceC7276
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final /* bridge */ String mo12470(C4564 c4564) {
        return AbstractC3055.m6641(this, c4564);
    }

    @Override // p104.InterfaceC7276
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final boolean mo12471(C4564 c4564) {
        return AbstractC4394.m8917(c4564.f18789, this.f19394.invoke(AbstractC4772.m9509(c4564)));
    }

    @Override // p104.InterfaceC7276
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final String mo12472() {
        return this.f19393;
    }
}
