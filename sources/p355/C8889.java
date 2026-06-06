package p355;

import androidx.appcompat.widget.C0131;
import com.alibaba.fastjson2.AbstractC2906;
import com.bumptech.glide.AbstractC3056;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.text.Regex;
import p015.C6214;
import p253.AbstractC8186;
import p330.C8788;
import retrofit2.AbstractC5789;
import retrofit2.InterfaceC5788;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪子世兰.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8889 extends AbstractC5789 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6214 f25054;

    static {
        String strM6668 = AbstractC3056.m6668(-3540418444621270707L);
        Regex regex = C6214.f17097;
        f25054 = AbstractC8186.m13678(strM6668);
    }

    @Override // retrofit2.AbstractC5789
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final InterfaceC5788 mo11113(Type type, Annotation[] annotationArr, C0131 c0131) {
        return new C8788(AbstractC2906.m6294(type));
    }

    @Override // retrofit2.AbstractC5789
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final InterfaceC5788 mo11114(Type type) {
        return new C8890(0);
    }
}
