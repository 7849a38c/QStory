package top.suzhelan.qstory.ui.components;

import androidx.compose.animation.core.C0325;
import com.bumptech.glide.AbstractC3056;
import com.google.gson.C3251;
import com.google.gson.C3252;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.C5175;
import kotlin.collections.EmptyList;
import lin.xposed.hook.javaplugin.view.C5548;
import p052.InterfaceC6539;
import p257.C8204;
import p335.AbstractC8800;
import p348.InterfaceC8857;
import p349.C8861;
import p352.RunnableC8868;
import p398.C9149;

/* JADX INFO: renamed from: top.suzhelan.qstory.ui.components.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5961 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6539 f16175;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16176;

    public /* synthetic */ C5961(InterfaceC6539 interfaceC6539, int i) {
        this.f16176 = i;
        this.f16175 = interfaceC6539;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        int i = this.f16176;
        InterfaceC6539 interfaceC6539 = this.f16175;
        switch (i) {
            case 0:
                interfaceC6539.invoke();
                C8861 c8861 = C8861.f24973;
                C3251 c3251 = new C3251();
                c3251.m7347();
                C3252 c3252M7348 = c3251.m7348();
                C0325 c0325 = new C0325(19);
                c0325.m971(AbstractC3056.m6668(-3540785410922008243L));
                C8861.f24973.getClass();
                c0325.f1095 = C8861.m14507(false);
                ((ArrayList) c0325.f1094).add(new C9149(c3252M7348));
                Object objM547 = c0325.m970().m547(InterfaceC8857.class);
                AbstractC3056.m6668(-3540785840418737843L);
                objM547.getClass();
                C8204 c8204 = new C8204();
                c8204.f22614 = AbstractC3056.m6668(-3540766126518849203L);
                c8204.mo13703();
                c8204.mo13702(false);
                c8204.mo13704(AbstractC3056.m6668(-3540766113633947315L));
                c8204.mo13701(AbstractC3056.m6668(-3540766899612962483L), new C5548(4));
                c8204.m13713();
                AbstractC8800.f24774.execute(new RunnableC8868(c8204, 0));
                return C5175.f14739;
            default:
                try {
                    return (List) interfaceC6539.invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return EmptyList.INSTANCE;
                }
        }
    }
}
