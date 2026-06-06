package androidx.compose.foundation.lazy.layout;

import android.animation.Animator;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import androidx.compose.runtime.InterfaceC1342;
import androidx.core.os.InterfaceC2170;
import androidx.core.view.C2225;
import androidx.core.view.InterfaceC2205;
import androidx.fragment.app.AbstractC2313;
import androidx.fragment.app.C2357;
import androidx.fragment.app.RunnableC2346;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.util.views.C3752;
import com.kongzue.dialogx.util.views.C3753;
import de.robv.android.xposed.XC_MethodHook;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.AbstractC5143;
import lin.xposed.hook.util.qq.CreateElement;
import lin.xposed.hook.util.qq.QQNTSendMsgUtils;
import lin.xposed.hook.util.qq.QQSessionUtils;
import org.apache.commons.io.filefilter.AgeFileFilter;
import org.apache.commons.io.filefilter.EmptyFileFilter;
import org.apache.commons.io.filefilter.HiddenFileFilter;
import org.apache.commons.io.filefilter.SizeFileFilter;
import p010.AbstractC6151;
import p026.InterfaceC6290;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p037.C6357;
import p038.C6369;
import p038.C6412;
import p038.CallableC6390;
import p217.AbstractC7964;
import p217.InterfaceC7959;
import p257.C8236;
import p319.C8700;
import p319.RunnableC8686;
import p324.C8735;
import p324.C8741;
import p324.C8743;
import p358.InterfaceC8912;
import top.suzhelan.qstory.hook.item.stickerpanel.StickerPanelSettingsConfig$SortMode;
import top.suzhelan.qstory.ui.views.DialogXRecycleView;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0679 implements InterfaceC1342, InterfaceC2170, InterfaceC2205, InterfaceC6290, InterfaceC7959, InterfaceC8912 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f1894;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f1895;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f1896;

    public /* synthetic */ C0679(Object obj, int i, Object obj2) {
        this.f1896 = i;
        this.f1894 = obj;
        this.f1895 = obj2;
    }

    @Override // p358.InterfaceC8912
    public Object get() {
        int i = this.f1896;
        Object obj = this.f1895;
        Object obj2 = this.f1894;
        switch (i) {
            case 7:
                return ((AgeFileFilter) obj2).lambda$accept$0((Path) obj);
            case 8:
                return ((EmptyFileFilter) obj2).lambda$accept$0((Path) obj);
            case 9:
                return ((HiddenFileFilter) obj2).lambda$accept$0((Path) obj);
            default:
                return ((SizeFileFilter) obj2).lambda$accept$0((Path) obj);
        }
    }

    @Override // androidx.core.os.InterfaceC2170
    public void onCancel() {
        Animator animator = (Animator) this.f1894;
        C2357 c2357 = (C2357) this.f1895;
        animator.end();
        if (AbstractC2313.m4352(2)) {
            Log.v("FragmentManager", "Animator from operation " + c2357 + " has been canceled.");
        }
    }

    @Override // p217.InterfaceC7959
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public void mo1468(AbstractC7964 abstractC7964, View view, int i) {
        C8700 c8700 = (C8700) this.f1894;
        C8236 c8236 = (C8236) this.f1895;
        AbstractC3056.m6668(-3540562957385879219L);
        AbstractC3056.m6668(-3540420927112367795L);
        C8741 c8741 = (C8741) abstractC7964.f22043.get(i);
        c8700.getClass();
        try {
            Object objCreateEmojiElement = CreateElement.createEmojiElement(c8741.f24647);
            Object objM11826 = AbstractC6313.m11826(AbstractC6314.m11833(AbstractC3056.m6668(-3540518178056851123L)), AbstractC3056.m6668(-3540532965629251251L), objCreateEmojiElement);
            AbstractC6313.m11832(objM11826, AbstractC3056.m6668(-3540516661933395635L), AbstractC3056.m6668(-3540471311373717171L));
            int i2 = 1;
            AbstractC6313.m11832(objM11826, AbstractC3056.m6668(-3540563030400323251L), 1);
            AbstractC6313.m11832(objM11826, AbstractC3056.m6668(-3540516563149147827L), 0);
            ArrayList arrayList = new ArrayList();
            arrayList.add(objCreateEmojiElement);
            QQNTSendMsgUtils.sendMsg(QQSessionUtils.getCurrentContact(), arrayList);
            C8735 c8735 = C8735.f24637;
            String str = c8741.f24647;
            c8735.getClass();
            C8735.m14402(str);
            C8743.f24648.getClass();
            if (C8743.m14412() == StickerPanelSettingsConfig$SortMode.RECENT_USAGE) {
                String strM14405 = C8735.m14405();
                if (!AbstractC5143.m10164(strM14405)) {
                    c8700.m14383(strM14405);
                    DialogXRecycleView dialogXRecycleView = c8700.f24540;
                    if (dialogXRecycleView != null) {
                        dialogXRecycleView.post(new RunnableC8686(c8700, i2));
                    }
                }
            }
        } catch (Exception e) {
            AbstractC6151.m11561(AbstractC3056.m6668(-3540562996040584883L) + e.getMessage());
        }
        C8743.f24648.getClass();
        if (C8743.m14411()) {
            return;
        }
        c8236.m13745();
    }

    @Override // androidx.compose.runtime.InterfaceC1342
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public boolean mo851() {
        C0730 c0730 = (C0730) this.f1894;
        C0705 c0705 = (C0705) this.f1895;
        if (!c0730.f2051) {
            c0730.m1524();
            c0705.f1985 = C0705.m1493(c0730.f2053, c0705.f1985);
            c0730.f2051 = !c0730.m1525(c0730.f2049, r1 + c0705.f1984);
        }
        return c0730.f2051;
    }

    @Override // p026.InterfaceC6290
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public void mo1469(XC_MethodHook.MethodHookParam methodHookParam) throws IllegalAccessException, InvocationTargetException {
        int i = this.f1896;
        Object obj = this.f1895;
        Object obj2 = this.f1894;
        switch (i) {
            case 3:
                Object objInvoke = ((Method) obj).invoke(methodHookParam.thisObject, null);
                Object objM11914 = C6357.m11914(objInvoke, AbstractC3056.m6668(-3540515330493533875L), R.mipmap.ic_launcher_round, new CallableC6390((C6412) obj2, objInvoke, 0));
                List list = (List) methodHookParam.getResult();
                ArrayList arrayList = new ArrayList();
                arrayList.add(objM11914);
                arrayList.addAll(list);
                methodHookParam.setResult(arrayList);
                break;
            default:
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC2346((C6369) obj2, methodHookParam.thisObject, (Method) obj, 9), 200L);
                break;
        }
    }

    @Override // androidx.core.view.InterfaceC2205
    /* JADX INFO: renamed from: 飘花落叶言子苏哲楪兰世 */
    public C2225 mo302(View view, C2225 c2225) {
        C3752 c3752 = (C3752) this.f1894;
        C3753 c3753 = (C3753) this.f1895;
        if (c3752.f11659) {
            return c2225;
        }
        c3752.m8094(c2225, new C3753(c3753));
        return c2225;
    }
}
