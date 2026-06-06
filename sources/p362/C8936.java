package p362;

import com.bumptech.glide.AbstractC3056;
import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: renamed from: 飘花落叶言苏子世楪哲兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8936 extends AbstractC3056 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final InputStream f25143;

    public C8936(InputStream inputStream) {
        Objects.requireNonNull(inputStream, "origin");
        this.f25143 = inputStream;
    }

    @Override // p358.InterfaceC8912
    public final Object get() {
        return this.f25143;
    }

    public final String toString() {
        return C8936.class.getSimpleName() + "[" + this.f25143.toString() + "]";
    }
}
