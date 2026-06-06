package p342;

import android.content.Context;
import android.os.Handler;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.compose.runtime.internal.C1251;
import androidx.fragment.app.RunnableC2346;
import com.bumptech.glide.AbstractC3056;
import com.kongzue.dialogx.dialogs.WaitDialog$TYPE;
import java.util.ArrayList;
import kotlin.collections.AbstractC4344;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.jvm.internal.Ref$ObjectRef;
import lin.xposed.hook.javaplugin.bean.GroupInfo;
import lin.xposed.hook.util.qq.QQEnvTool;
import lin.xposed.hook.util.qq.QQFriendTool;
import p010.AbstractC6154;
import p087.C7064;
import p193.C7823;
import p257.AbstractC8207;
import p257.C8194;
import p338.C8806;
import p352.C8869;
import p356.C8898;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言苏哲世子楪兰.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC8815 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f24803;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f24804;

    public /* synthetic */ RunnableC8815(Object obj, int i) {
        this.f24804 = i;
        this.f24803 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, java.lang.Object, java.util.Map<java.lang.Integer, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Object, java.util.ArrayList<top.suzhelan.qstory.hook.plugin.entity.NewFriendInfo>] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f24804;
        final int i2 = 1;
        Object obj = this.f24803;
        switch (i) {
            case 0:
                ((C7064) obj).invoke(AbstractC3056.m6668(-3540498958078201523L));
                return;
            case 1:
                C8869 c8869 = (C8869) obj;
                Handler handler = c8869.f25006;
                try {
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    C8806.f24793.getClass();
                    ref$ObjectRef.element = C8806.m14450();
                    Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                    ref$ObjectRef2.element = C8806.m14453();
                    if (((ArrayList) ref$ObjectRef.element).isEmpty()) {
                        QQFriendTool.FriendListResult allFriendWithCategories = QQFriendTool.getAllFriendWithCategories();
                        ?? r4 = allFriendWithCategories.friends;
                        AbstractC3056.m6668(-3540798227104419507L);
                        r4.getClass();
                        ref$ObjectRef.element = r4;
                        ?? r3 = allFriendWithCategories.categories;
                        AbstractC3056.m6668(-3540764906748137139L);
                        r3.getClass();
                        ref$ObjectRef2.element = r3;
                    }
                    handler.post(new RunnableC2346(ref$ObjectRef, c8869, ref$ObjectRef2, 12));
                    return;
                } catch (Exception e) {
                    final int i3 = 0;
                    handler.post(new Runnable() { // from class: 飘花落叶言苏哲楪世子兰.飘花落叶言子楪世苏哲兰
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i4 = i3;
                            Exception exc = e;
                            switch (i4) {
                                case 0:
                                    C8194.m13692();
                                    AbstractC8207.m13717(AbstractC3056.m6668(-3540767247505313459L) + exc.getMessage(), WaitDialog$TYPE.ERROR);
                                    break;
                                default:
                                    C8194.m13692();
                                    AbstractC8207.m13717(AbstractC3056.m6668(-3540767247505313459L) + exc.getMessage(), WaitDialog$TYPE.ERROR);
                                    break;
                            }
                        }
                    });
                    return;
                }
            case 2:
                C7823 c7823 = (C7823) obj;
                Handler handler2 = (Handler) c7823.f21368;
                try {
                    ArrayList<GroupInfo> arrayListM14669 = AbstractC9121.m14669();
                    String currentUin = QQEnvTool.getCurrentUin();
                    String str = AbstractC3056.m6668(-3540767591102697139L) + arrayListM14669;
                    String str2 = AbstractC6154.f16778;
                    AbstractC6154.m11573(str, AbstractC3056.m6668(-3540443608834657971L));
                    ArrayList arrayList = new ArrayList(AbstractC4344.m8832(arrayListM14669, 10));
                    for (GroupInfo groupInfo : arrayListM14669) {
                        arrayList.add(new C8898(groupInfo, AbstractC4394.m8917(groupInfo.GroupOwner, currentUin)));
                    }
                    handler2.post(new RunnableC8816(arrayList, 5, c7823));
                    return;
                } catch (Exception e2) {
                    handler2.post(new Runnable() { // from class: 飘花落叶言苏哲楪世子兰.飘花落叶言子楪世苏哲兰
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i4 = i2;
                            Exception exc = e2;
                            switch (i4) {
                                case 0:
                                    C8194.m13692();
                                    AbstractC8207.m13717(AbstractC3056.m6668(-3540767247505313459L) + exc.getMessage(), WaitDialog$TYPE.ERROR);
                                    break;
                                default:
                                    C8194.m13692();
                                    AbstractC8207.m13717(AbstractC3056.m6668(-3540767247505313459L) + exc.getMessage(), WaitDialog$TYPE.ERROR);
                                    break;
                            }
                        }
                    });
                    return;
                }
            default:
                C1251 c1251 = (C1251) obj;
                EditText editText = (EditText) c1251.f3635;
                if (editText == null) {
                    AbstractC4394.m8918("inputEdit");
                    throw null;
                }
                editText.requestFocus();
                Object systemService = ((Context) c1251.f3631).getSystemService("input_method");
                systemService.getClass();
                InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                EditText editText2 = (EditText) c1251.f3635;
                if (editText2 != null) {
                    inputMethodManager.showSoftInput(editText2, 1);
                    return;
                } else {
                    AbstractC4394.m8918("inputEdit");
                    throw null;
                }
        }
    }
}
