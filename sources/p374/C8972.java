package p374;

import java.time.Duration;
import java.util.function.Function;
import org.apache.commons.lang3.tuple.Pair;

/* JADX INFO: renamed from: 飘花落叶言苏子哲楪兰世.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8972 implements Function {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f25214;

    public /* synthetic */ C8972(int i) {
        this.f25214 = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f25214) {
            case 0:
                return (String) ((Pair) obj).getKey();
            default:
                return Duration.parse((String) obj);
        }
    }
}
