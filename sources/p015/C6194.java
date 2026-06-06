package p015;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import p005.C6096;
import p005.C6114;
import p005.InterfaceC6117;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子苏哲.飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6194 extends AbstractC6203 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ File f16947;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C6214 f16948;

    public C6194(C6214 c6214, File file) {
        this.f16948 = c6214;
        this.f16947 = file;
    }

    @Override // p015.AbstractC6203
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11094(InterfaceC6117 interfaceC6117) throws IOException {
        File file = this.f16947;
        file.getClass();
        C6114 c6114 = new C6114(new FileInputStream(file), C6096.f16652);
        try {
            interfaceC6117.mo11495(c6114);
            c6114.close();
        } finally {
        }
    }

    @Override // p015.AbstractC6203
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final C6214 mo11095() {
        return this.f16948;
    }

    @Override // p015.AbstractC6203
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final long mo11096() {
        return this.f16947.length();
    }
}
