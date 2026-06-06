package p383;

import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9007 {
    public static final C9011 Companion = new C9011();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C9008 f25302;

    public /* synthetic */ C9007(int i, C9008 c9008) {
        if (1 == (i & 1)) {
            this.f25302 = c9008;
        } else {
            AbstractC7140.m12394(i, 1, C9012.f25309.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9007) && AbstractC4394.m8917(this.f25302, ((C9007) obj).f25302);
    }

    public final int hashCode() {
        return this.f25302.hashCode();
    }

    public final String toString() {
        return AbstractC3056.m6668(-3540646941176385203L) + this.f25302 + ')';
    }

    public C9007(C9008 c9008) {
        AbstractC3056.m6668(-3540646477319917235L);
        this.f25302 = c9008;
    }
}
