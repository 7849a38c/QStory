package p293;

import androidx.collection.C0276;
import java.lang.reflect.Constructor;
import java.util.function.LongFunction;

/* JADX INFO: renamed from: 飘花落叶言楪子哲苏世兰.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8568 implements LongFunction {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Constructor f23912;

    public C8568(Constructor constructor) {
        this.f23912 = constructor;
    }

    @Override // java.util.function.LongFunction
    public final Object apply(long j) {
        try {
            return this.f23912.newInstance(Long.valueOf(j));
        } catch (Exception e) {
            C0276.m842("createInstance error", e);
            return null;
        }
    }
}
