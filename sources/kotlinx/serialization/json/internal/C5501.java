package kotlinx.serialization.json.internal;

import io.ktor.util.C4210;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC4394;
import p088.AbstractC7144;
import p088.AbstractC7172;
import p088.C7146;
import p088.C7148;
import p088.C7151;
import p088.C7153;

/* JADX INFO: renamed from: kotlinx.serialization.json.internal.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5501 extends C5498 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public boolean f15218;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public String f15219;

    @Override // kotlinx.serialization.json.internal.C5498
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世 */
    public final void mo10676(String str, AbstractC7172 abstractC7172) {
        str.getClass();
        abstractC7172.getClass();
        if (!this.f15218) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f15207;
            String str2 = this.f15219;
            if (str2 == null) {
                AbstractC4394.m8918("tag");
                throw null;
            }
            linkedHashMap.put(str2, abstractC7172);
            this.f15218 = true;
            return;
        }
        if (abstractC7172 instanceof AbstractC7144) {
            this.f15219 = ((AbstractC7144) abstractC7172).mo12397();
            this.f15218 = false;
        } else {
            if (abstractC7172 instanceof C7148) {
                throw AbstractC5506.m10686(C7146.f19115);
            }
            if (abstractC7172 instanceof C7153) {
                throw AbstractC5506.m10686(C7151.f19123);
            }
            C4210.m8621();
        }
    }

    @Override // kotlinx.serialization.json.internal.C5498
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final AbstractC7172 mo10678() {
        return new C7148((LinkedHashMap) this.f15207);
    }
}
