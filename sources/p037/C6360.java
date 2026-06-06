package p037;

import android.view.View;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import java.util.HashMap;
import java.util.Map;
import p026.AbstractC6289;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏兰子.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6360 extends XC_MethodHook {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ C6364 f17494;

    public C6360(C6364 c6364) {
        this.f17494 = c6364;
    }

    public final void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        HashMap map = C6364.f17500;
        C6364 c6364 = this.f17494;
        c6364.getClass();
        try {
            Object obj = methodHookParam.thisObject;
            C6312 c6312M11821 = C6312.m11821(obj.getClass());
            c6312M11821.f17407.f3617 = AbstractC3056.m6668(-3540465843880349363L);
            View view = (View) c6312M11821.m11823(obj, new Object[0]);
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540511898814664371L));
            HashMap map2 = AbstractC6313.f17408;
            Object obj2 = AbstractC6313.m11828(obj.getClass(), clsM11833).get(obj);
            if (obj2 != null && view != null) {
                C6312 c6312M118212 = C6312.m11821(obj2.getClass());
                c6312M118212.f17407.f3617 = AbstractC3056.m6668(-3540515309018697395L);
                c6312M118212.m11823(obj2, new Object[0]);
                for (Map.Entry entry : C6364.f17500.entrySet()) {
                    AbstractC6289 abstractC6289 = (AbstractC6289) entry.getKey();
                    if (abstractC6289.f17374.booleanValue()) {
                        try {
                            if (entry.getValue() != null) {
                                throw new ClassCastException();
                            }
                            throw null;
                        } catch (Throwable th) {
                            abstractC6289.getExceptionCollectionToolInstance().m11799(th);
                        }
                    }
                }
            }
        } catch (Exception e) {
            c6364.getExceptionCollectionToolInstance().m11799(e);
        }
    }
}
