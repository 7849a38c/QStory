package androidx.fragment.app;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import com.alibaba.fastjson2.InterfaceC2915;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import com.kongzue.dialogx.dialogs.WaitDialog$TYPE;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.ZipEntry;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.jvm.internal.impl.types.C4870;
import lin.xposed.hook.javaplugin.PluginCallback;
import lin.xposed.hook.javaplugin.controller.PluginLoader;
import lin.xposed.hook.javaplugin.controller.PluginManager;
import lin.xposed.hook.javaplugin.view.menu.PluginMenuGroupView;
import p010.AbstractC6151;
import p032.AbstractC6313;
import p034.C6331;
import p037.C6355;
import p038.C6369;
import p038.C6381;
import p038.C6398;
import p167.C7693;
import p167.C7701;
import p167.C7706;
import p167.C7707;
import p167.InterfaceC7704;
import p175.AbstractC7734;
import p251.AbstractC8170;
import p251.SharedPreferencesC8171;
import p257.AbstractC8207;
import p257.C8194;
import p257.C8204;
import p337.C8805;
import p352.C8869;
import p352.C8870;
import retrofit2.C5754;
import retrofit2.C5792;
import retrofit2.InterfaceC5794;
import top.linl.dexparser.DexFinder;
import top.suzhelan.qstory.hook.item.C5919;
import top.suzhelan.qstory.hook.item.C5920;

/* JADX INFO: renamed from: androidx.fragment.app.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC2346 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ Object f6946;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f6947;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f6948;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f6949;

    public /* synthetic */ RunnableC2346(Object obj, Object obj2, Object obj3, int i) {
        this.f6949 = i;
        this.f6947 = obj;
        this.f6948 = obj2;
        this.f6946 = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        switch (this.f6949) {
            case 0:
                C2349 c2349 = (C2349) this.f6947;
                View view = (View) this.f6948;
                C2329 c2329 = (C2329) this.f6946;
                c2349.f6956.endViewTransition(view);
                c2329.m305();
                return;
            case 1:
                PluginManager.lambda$invokeToPluginMethod$0((PluginLoader) this.f6947, (String) this.f6948, (Object[]) this.f6946);
                return;
            case 2:
                C4870 c4870 = (C4870) this.f6947;
                InterfaceC5794 interfaceC5794 = (InterfaceC5794) this.f6948;
                C5754 c5754 = (C5754) this.f6946;
                C5792 c5792 = (C5792) c4870.f14161;
                if (c5792.f15890.mo11104()) {
                    interfaceC5794.onFailure(c5792, new IOException("Canceled"));
                    return;
                } else {
                    interfaceC5794.onResponse(c5792, c5754);
                    return;
                }
            case 3:
                ((InterfaceC5794) this.f6948).onFailure((C5792) ((C4870) this.f6947).f14161, (Throwable) this.f6946);
                return;
            case 4:
                C5919 c5919 = (C5919) this.f6947;
                String str = (String) this.f6948;
                C8805 c8805 = (C8805) this.f6946;
                try {
                    JSONObject jSONObjectM6316 = InterfaceC2915.m6316(str);
                    String string = jSONObjectM6316.getString(AbstractC3056.m6668(-3540484458268610227L));
                    c8805.f24790 = string;
                    if (string == null) {
                        return;
                    }
                    long j = Long.parseLong(String.valueOf(c5919.f16103.m11807(0, AbstractC3056.m6668(-3540398619052232371L))));
                    if (j > 0) {
                        JSONObject jSONObject = jSONObjectM6316.getJSONObject(AbstractC3056.m6668(-3540484376664231603L));
                        if (Integer.parseInt(jSONObject.getString(AbstractC3056.m6668(-3540400096520982195L))) / Integer.parseInt(jSONObject.getString(AbstractC3056.m6668(-3540400156650524339L))) < j) {
                            return;
                        }
                    }
                    TimeUnit.MILLISECONDS.sleep(Long.parseLong(String.valueOf(c5919.f16103.m11807(0, AbstractC3056.m6668(-3540398309814587059L)))));
                    c8805.m14449(new C5920(c5919, c8805, i));
                    return;
                } catch (Exception e) {
                    c5919.getExceptionCollectionToolInstance().m11799(e);
                    return;
                }
            case 5:
                ((PluginMenuGroupView) this.f6947).lambda$new$0((PluginLoader) this.f6948, (String) this.f6946);
                return;
            case 6:
                ((StringBuilder) this.f6947).append(C6331.m11889((String) this.f6948, (String) this.f6946));
                return;
            case 7:
                String str2 = (String) this.f6947;
                String str3 = (String) this.f6948;
                String str4 = (String) this.f6946;
                String strM11912 = C6355.m11912(str2);
                String strM119122 = C6355.m11912(str3);
                if (strM11912.isEmpty()) {
                    for (int i2 = 0; i2 < 10; i2++) {
                        strM11912 = C6355.m11912(str2);
                        if (strM11912.isEmpty()) {
                        }
                    }
                }
                PluginCallback.onJoinTroop(str4, strM11912, strM119122);
                return;
            case 8:
                C6398 c6398 = (C6398) this.f6947;
                LinearLayout linearLayout = (LinearLayout) this.f6948;
                linearLayout.addView(C6381.m11919(c6398.f17557, (Context) this.f6946), 1, linearLayout.getChildAt(0).getLayoutParams());
                return;
            case 9:
                C6369 c6369 = (C6369) this.f6947;
                Object obj = this.f6948;
                Method method = (Method) this.f6946;
                try {
                    AbstractC6313.m11830(obj, AbstractC3056.m6668(-3540530307044495027L), Boolean.TYPE, Boolean.TRUE);
                    method.invoke(obj, null);
                    return;
                } catch (Exception e2) {
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540530281274691251L) + e2);
                    c6369.getExceptionCollectionToolInstance().m11799(e2);
                    return;
                }
            case 10:
                C7707 c7707 = (C7707) this.f6947;
                AbstractC8170 abstractC8170 = (AbstractC8170) this.f6948;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f6946;
                try {
                    C7693 c7693M13042 = AbstractC7734.m13042(c7707.f20918);
                    if (c7693M13042 == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    C7701 c7701 = (C7701) ((InterfaceC7704) c7693M13042.f7308);
                    synchronized (c7701.f20906) {
                        c7701.f20908 = threadPoolExecutor;
                        break;
                    }
                    ((InterfaceC7704) c7693M13042.f7308).mo12964(new C7706(abstractC8170, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    abstractC8170.mo12949(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 11:
                ((SharedPreferences.OnSharedPreferenceChangeListener) this.f6948).onSharedPreferenceChanged((SharedPreferencesC8171) this.f6947, (String) this.f6946);
                return;
            case 12:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f6947;
                C8869 c8869 = (C8869) this.f6948;
                Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) this.f6946;
                C8194.m13692();
                if (((ArrayList) ref$ObjectRef.element).isEmpty()) {
                    AbstractC8207.m13717(AbstractC3056.m6668(-3540767277570084531L), WaitDialog$TYPE.WARNING);
                    return;
                }
                ArrayList arrayList = (ArrayList) ref$ObjectRef.element;
                Map map = (Map) ref$ObjectRef2.element;
                C8204 c8204 = new C8204();
                c8204.f22614 = AbstractC3056.m6668(-3540764859503496883L) + arrayList.size() + ')';
                c8204.mo13703();
                c8204.f22626 = AbstractC3056.m6668(-3540764820848791219L);
                c8204.mo13703();
                c8204.mo13702(true);
                c8204.mo13705(new C8870(c8869, arrayList, map));
                c8204.f22625 = AbstractC3056.m6668(-3540532308499254963L);
                c8204.mo13703();
                c8204.m13713();
                c8869.f25007 = c8204;
                return;
            default:
                ((DexFinder.Builder) this.f6947).lambda$initializeDexParserList$1((ZipEntry) this.f6948, (AtomicInteger) this.f6946);
                return;
        }
    }
}
