package p039;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.alibaba.fastjson2.AbstractC2904;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.HashMap;
import p026.AbstractC6289;
import p026.InterfaceC6290;

/* JADX INFO: renamed from: 飘花落叶言世哲苏兰子楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6419 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final HashMap f17586 = new HashMap();

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) throws NoSuchMethodException {
        final int i = 0;
        m11798(View.class.getDeclaredMethod(AbstractC3056.m6668(-3540489874222370483L), null), new InterfaceC6290(this) { // from class: 飘花落叶言世哲苏兰子楪.飘花落叶言子楪世苏哲兰

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C6419 f17593;

            {
                this.f17593 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                int i2 = i;
                C6419 c6419 = this.f17593;
                switch (i2) {
                    case 0:
                        Object obj = methodHookParam.thisObject;
                        if (((View) obj) instanceof TextView) {
                            c6419.f17586.remove((TextView) obj);
                        }
                        break;
                    case 1:
                        TextView textView = (TextView) methodHookParam.thisObject;
                        HashMap map = c6419.f17586;
                        if (((C6420) map.get(textView)) == null) {
                            C6420 c6420 = new C6420();
                            c6420.f17592 = new Matrix();
                            c6420.f17589 = AbstractC2904.m6267(textView.getContext(), 150.0f);
                            c6420.f17590 = AbstractC2904.m6267(textView.getContext(), 5.0f);
                            c6420.f17587 = new LinearGradient(0.0f, 0.0f, c6420.f17589, 0.0f, c6420.f17588, (float[]) null, Shader.TileMode.MIRROR);
                            textView.getPaint().setShader(c6420.f17587);
                            map.put(textView, c6420);
                        }
                        break;
                    default:
                        TextView textView2 = (TextView) methodHookParam.thisObject;
                        C6420 c64202 = (C6420) c6419.f17586.get(textView2);
                        if (c64202.f17592 == null) {
                            c64202.f17592 = new Matrix();
                        }
                        float f = c64202.f17591 + c64202.f17590;
                        c64202.f17591 = f;
                        c64202.f17592.setTranslate(f, 0.0f);
                        c64202.f17587.setLocalMatrix(c64202.f17592);
                        textView2.postInvalidateDelayed(100L);
                        break;
                }
            }
        });
        Method declaredMethod = TextView.class.getDeclaredMethod(AbstractC3056.m6668(-3540492549986995891L), Canvas.class);
        Class cls = Integer.TYPE;
        Constructor constructor = TextView.class.getConstructor(Context.class, AttributeSet.class, cls, cls);
        final int i2 = 1;
        m11797(constructor, new InterfaceC6290(this) { // from class: 飘花落叶言世哲苏兰子楪.飘花落叶言子楪世苏哲兰

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C6419 f17593;

            {
                this.f17593 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                int i22 = i2;
                C6419 c6419 = this.f17593;
                switch (i22) {
                    case 0:
                        Object obj = methodHookParam.thisObject;
                        if (((View) obj) instanceof TextView) {
                            c6419.f17586.remove((TextView) obj);
                        }
                        break;
                    case 1:
                        TextView textView = (TextView) methodHookParam.thisObject;
                        HashMap map = c6419.f17586;
                        if (((C6420) map.get(textView)) == null) {
                            C6420 c6420 = new C6420();
                            c6420.f17592 = new Matrix();
                            c6420.f17589 = AbstractC2904.m6267(textView.getContext(), 150.0f);
                            c6420.f17590 = AbstractC2904.m6267(textView.getContext(), 5.0f);
                            c6420.f17587 = new LinearGradient(0.0f, 0.0f, c6420.f17589, 0.0f, c6420.f17588, (float[]) null, Shader.TileMode.MIRROR);
                            textView.getPaint().setShader(c6420.f17587);
                            map.put(textView, c6420);
                        }
                        break;
                    default:
                        TextView textView2 = (TextView) methodHookParam.thisObject;
                        C6420 c64202 = (C6420) c6419.f17586.get(textView2);
                        if (c64202.f17592 == null) {
                            c64202.f17592 = new Matrix();
                        }
                        float f = c64202.f17591 + c64202.f17590;
                        c64202.f17591 = f;
                        c64202.f17592.setTranslate(f, 0.0f);
                        c64202.f17587.setLocalMatrix(c64202.f17592);
                        textView2.postInvalidateDelayed(100L);
                        break;
                }
            }
        });
        final int i3 = 2;
        m11797(declaredMethod, new InterfaceC6290(this) { // from class: 飘花落叶言世哲苏兰子楪.飘花落叶言子楪世苏哲兰

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C6419 f17593;

            {
                this.f17593 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                int i22 = i3;
                C6419 c6419 = this.f17593;
                switch (i22) {
                    case 0:
                        Object obj = methodHookParam.thisObject;
                        if (((View) obj) instanceof TextView) {
                            c6419.f17586.remove((TextView) obj);
                        }
                        break;
                    case 1:
                        TextView textView = (TextView) methodHookParam.thisObject;
                        HashMap map = c6419.f17586;
                        if (((C6420) map.get(textView)) == null) {
                            C6420 c6420 = new C6420();
                            c6420.f17592 = new Matrix();
                            c6420.f17589 = AbstractC2904.m6267(textView.getContext(), 150.0f);
                            c6420.f17590 = AbstractC2904.m6267(textView.getContext(), 5.0f);
                            c6420.f17587 = new LinearGradient(0.0f, 0.0f, c6420.f17589, 0.0f, c6420.f17588, (float[]) null, Shader.TileMode.MIRROR);
                            textView.getPaint().setShader(c6420.f17587);
                            map.put(textView, c6420);
                        }
                        break;
                    default:
                        TextView textView2 = (TextView) methodHookParam.thisObject;
                        C6420 c64202 = (C6420) c6419.f17586.get(textView2);
                        if (c64202.f17592 == null) {
                            c64202.f17592 = new Matrix();
                        }
                        float f = c64202.f17591 + c64202.f17590;
                        c64202.f17591 = f;
                        c64202.f17592.setTranslate(f, 0.0f);
                        c64202.f17587.setLocalMatrix(c64202.f17592);
                        textView2.postInvalidateDelayed(100L);
                        break;
                }
            }
        });
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540489947236814515L);
    }
}
