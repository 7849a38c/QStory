package p355;

import android.view.View;
import androidx.core.view.C2225;
import androidx.core.view.InterfaceC2205;
import com.alibaba.fastjson2.InterfaceC2915;
import com.bumptech.glide.AbstractC3056;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.InterfaceC3751;
import io.ktor.util.C4210;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;
import p015.AbstractC6203;
import p015.C6214;
import p217.InterfaceC7962;
import p257.C8204;
import p316.C8672;
import p356.AbstractC8892;
import p356.AbstractC8900;
import p356.C8893;
import p356.C8894;
import p356.C8898;
import p356.C8899;
import p358.InterfaceC8915;
import p370.InterfaceC8960;
import p372.AbstractC8969;
import retrofit2.InterfaceC5788;
import top.suzhelan.plugin.sdk.online.activity.PluginActivity;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪子世兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8890 implements InterfaceC5788, InterfaceC7962, InterfaceC8915, InterfaceC8960, InterfaceC3751, InterfaceC2205 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f25055;

    public /* synthetic */ C8890(int i) {
        this.f25055 = i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static /* synthetic */ void m14523(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static /* synthetic */ void m14524(Object obj, String str, Object obj2) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    @Override // p370.InterfaceC8960
    public void accept(Object obj, Object obj2) throws IOException {
        Appendable appendable = (Appendable) obj;
        switch (this.f25055) {
            case 4:
                appendable.append(AbstractC8969.m14552((Type) obj2));
                break;
            case 5:
                TypeVariable typeVariable = (TypeVariable) obj2;
                appendable.append(typeVariable != null ? AbstractC8969.m14552(typeVariable) : typeVariable.toString());
                break;
            default:
                appendable.append(obj2 instanceof Type ? AbstractC8969.m14552((Type) obj2) : obj2.toString());
                break;
        }
    }

    @Override // retrofit2.InterfaceC5788
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public Object mo4149(Object obj) {
        String strM6317 = InterfaceC2915.m6317(obj);
        C6214 c6214 = C8889.f25054;
        int i = AbstractC6203.f17027;
        return C8672.m14358(strM6317, c6214);
    }

    @Override // com.kongzue.dialogx.interfaces.InterfaceC3751
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public void mo8081(AbstractC3737 abstractC3737) {
        C8204 c8204 = (C8204) abstractC3737;
        switch (this.f25055) {
            case 8:
                c8204.mo13706().f22633.setTextIsSelectable(true);
                c8204.mo13706().f22631.setTextIsSelectable(true);
                break;
            default:
                c8204.mo13706().f22633.setTextIsSelectable(true);
                c8204.mo13706().f22631.setTextIsSelectable(true);
                break;
        }
    }

    @Override // p217.InterfaceC7962
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public int mo11236(int i, List list) {
        switch (this.f25055) {
            case 1:
                AbstractC3056.m6668(-3540421790400794291L);
                list.getClass();
                AbstractC8892 abstractC8892 = (AbstractC8892) list.get(i);
                if (!(abstractC8892 instanceof C8893)) {
                    if (!(abstractC8892 instanceof C8894)) {
                        C4210.m8621();
                    }
                }
                break;
            default:
                AbstractC3056.m6668(-3540421790400794291L);
                list.getClass();
                AbstractC8900 abstractC8900 = (AbstractC8900) list.get(i);
                if (!(abstractC8900 instanceof C8899)) {
                    if (!(abstractC8900 instanceof C8898)) {
                        C4210.m8621();
                    }
                }
                break;
        }
        return 0;
    }

    @Override // androidx.core.view.InterfaceC2205
    /* JADX INFO: renamed from: 飘花落叶言子苏哲楪兰世 */
    public C2225 mo302(View view, C2225 c2225) {
        return PluginActivity.onCreate$lambda$0(view, c2225);
    }

    @Override // p358.InterfaceC8915
    public void accept(Object obj) throws IOException {
        throw ((IOException) obj);
    }
}
