package p236;

import androidx.collection.C0265;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import io.ktor.util.InterfaceC4213;
import java.util.List;
import java.util.Set;
import kotlin.collections.AbstractC4343;
import p052.InterfaceC6550;

/* JADX INFO: renamed from: 飘花落叶言楪兰世哲子苏.飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8098 implements InterfaceC8090, InterfaceC4213 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final List f22387;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f22388;

    public C8098(String str, List list) {
        this.f22388 = str;
        this.f22387 = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC4213)) {
            return false;
        }
        InterfaceC4213 interfaceC4213 = (InterfaceC4213) obj;
        if (true != interfaceC4213.mo8362()) {
            return false;
        }
        return mo8363().equals(interfaceC4213.mo8363());
    }

    public final int hashCode() {
        Set setMo8363 = mo8363();
        return setMo8363.hashCode() + (Boolean.hashCode(true) * 961);
    }

    @Override // io.ktor.util.InterfaceC4213
    public final boolean isEmpty() {
        return false;
    }

    @Override // io.ktor.util.InterfaceC4213
    public final Set names() {
        return AbstractC0455.m1140(this.f22388);
    }

    public final String toString() {
        return "Parameters " + mo8363();
    }

    @Override // io.ktor.util.InterfaceC4213
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final boolean mo8362() {
        return true;
    }

    @Override // io.ktor.util.InterfaceC4213
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final Set mo8363() {
        return AbstractC0455.m1140(new C0265(this));
    }

    @Override // io.ktor.util.InterfaceC4213
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final List mo8364(String str) {
        str.getClass();
        if (this.f22388.equalsIgnoreCase(str)) {
            return this.f22387;
        }
        return null;
    }

    @Override // io.ktor.util.InterfaceC4213
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final void mo8365(InterfaceC6550 interfaceC6550) {
        interfaceC6550.invoke(this.f22388, this.f22387);
    }

    @Override // io.ktor.util.InterfaceC4213
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final String mo8366(String str) {
        if ("sessionId".equalsIgnoreCase(this.f22388)) {
            return (String) AbstractC4343.m8830(this.f22387);
        }
        return null;
    }
}
