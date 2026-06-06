package top.suzhelan.qstory.hook.item.chat;

import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.material.ripple.RunnableC1107;
import bsh.C2643;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC4387;
import kotlin.text.AbstractC5143;
import kotlin.text.Regex;
import p026.InterfaceC6290;
import p392.C9114;
import p392.C9122;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5864 implements InterfaceC6290 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16020;

    @Override // p026.InterfaceC6290
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
        char c;
        int i = 0;
        switch (this.f16020) {
            case 0:
                Object obj = methodHookParam.thisObject;
                AbstractC3056.m6668(-3540587919735803571L);
                obj.getClass();
                LinearLayout linearLayout = (LinearLayout) obj;
                int childCount = linearLayout.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    CharSequence contentDescription = linearLayout.getChildAt(i2).getContentDescription();
                    if (contentDescription != null && contentDescription.equals(AbstractC3056.m6668(-3540586008475356851L))) {
                        linearLayout.removeViewAt(i2);
                    }
                    break;
                }
                break;
            case 1:
                Object obj2 = methodHookParam.thisObject;
                AbstractC3056.m6668(-3540587919735803571L);
                obj2.getClass();
                final LinearLayout linearLayout2 = (LinearLayout) obj2;
                if (linearLayout2.getChildCount() >= 4) {
                    final View childAt = linearLayout2.getChildAt(2);
                    if (childAt != null) {
                        linearLayout2.post(new Runnable() { // from class: top.suzhelan.qstory.hook.item.chat.飘花落叶言子楪苏哲兰世
                            @Override // java.lang.Runnable
                            public final void run() {
                                linearLayout2.removeView(childAt);
                            }
                        });
                    }
                } else if (linearLayout2.getChildCount() >= 2) {
                    linearLayout2.post(new RunnableC1107(linearLayout2, 12));
                }
                break;
            case 2:
                Object result = methodHookParam.getResult();
                List list = AbstractC4387.m8903(result) ? (List) result : null;
                if (list != null) {
                    list.removeIf(new C2643(new C5858(), 2));
                    break;
                }
                break;
            case 3:
                methodHookParam.setResult(Boolean.TRUE);
                break;
            case 4:
                methodHookParam.getClass();
                Object obj3 = methodHookParam.thisObject;
                AbstractC3056.m6668(-3540587919735803571L);
                obj3.getClass();
                LinearLayout linearLayout3 = (LinearLayout) obj3;
                int childCount2 = linearLayout3.getChildCount();
                for (int i3 = 0; i3 < childCount2; i3++) {
                    CharSequence contentDescription2 = linearLayout3.getChildAt(i3).getContentDescription();
                    if (contentDescription2 != null && (contentDescription2.equals(AbstractC3056.m6668(-3540590479536311987L)) || contentDescription2.equals(AbstractC3056.m6668(-3540590475241344691L)))) {
                        linearLayout3.removeViewAt(i3);
                    }
                    break;
                }
                break;
            case 5:
                methodHookParam.args[2] = Integer.MAX_VALUE;
                break;
            case 6:
                XposedHelpers.setObjectField(methodHookParam.thisObject, AbstractC3056.m6668(-3540488667336560307L), new FakeMap());
                break;
            case 7:
                Object obj4 = methodHookParam.thisObject;
                AbstractC3056.m6668(-3540625620958727859L);
                obj4.getClass();
                C5831.m11185(obj4);
                break;
            case 8:
                Object obj5 = methodHookParam.thisObject;
                AbstractC3056.m6668(-3540625620958727859L);
                obj5.getClass();
                C5831.m11185(obj5);
                break;
            case 9:
                methodHookParam.setResult((Object) null);
                break;
            case 10:
                Object obj6 = methodHookParam.args[2];
                AbstractC3056.m6668(-3540595959914581683L);
                obj6.getClass();
                Iterator it = ((ArrayList) obj6).iterator();
                AbstractC3056.m6668(-3540419780356099763L);
                it.getClass();
                while (it.hasNext()) {
                    Object next = it.next();
                    String strM6668 = AbstractC3056.m6668(-3540515197349547699L);
                    Class cls = Integer.TYPE;
                    Object objM14648 = C9114.m14648(cls, strM6668, next);
                    AbstractC3056.m6668(-3540665310751510195L);
                    objM14648.getClass();
                    if (((Number) objM14648).intValue() == 1) {
                        int i4 = C9122.f25498;
                        C9122 c9122M14677 = C9122.m14677(next.getClass());
                        c9122M14677.f25499 = AbstractC3056.m6668(-3540515145809940147L);
                        Object objM14680 = c9122M14677.m14680(next, new Object[i]);
                        Integer num = (Integer) C9114.m14648(cls, AbstractC3056.m6668(-3540513118585376435L), objM14680);
                        if (num == null || num.intValue() != 2) {
                            C9122 c9122M146772 = C9122.m14677(objM14680.getClass());
                            c9122M146772.f25499 = AbstractC3056.m6668(-3540513432117989043L);
                            c9122M146772.f25501 = String.class;
                            String string = (String) c9122M146772.m14680(objM14680, new Object[i]);
                            C9122 c9122M146773 = C9122.m14677(objM14680.getClass());
                            c9122M146773.f25499 = AbstractC3056.m6668(-3540469120940396211L);
                            string.getClass();
                            if (string.length() != 0) {
                                StringBuilder sb = new StringBuilder();
                                char[] charArray = string.toCharArray();
                                AbstractC3056.m6668(-3540595715101445811L);
                                charArray.getClass();
                                int i5 = (C5826.m11181(charArray[i]) || C5826.m11182(charArray[i])) ? 1 : i;
                                int i6 = (C5826.m11182(charArray[i]) || (12288 <= (c = charArray[i]) && c < 12352) || (65280 <= c && c < 65520)) ? 1 : i;
                                int length = charArray.length;
                                int i7 = i;
                                while (i7 < length) {
                                    char c2 = charArray[i7];
                                    if (C5826.m11181(c2) || C5826.m11182(c2)) {
                                        i = 1;
                                    }
                                    int i8 = (C5826.m11182(c2) || (12288 <= c2 && c2 < 12352) || (65280 <= c2 && c2 < 65520)) ? 1 : 0;
                                    if (i != i5 && (i6 == 0 || i8 == 0)) {
                                        sb.append(AbstractC3056.m6668(-3540445567339744947L));
                                    }
                                    sb.append(c2);
                                    i7++;
                                    i5 = i;
                                    i6 = i8;
                                    i = 0;
                                }
                                String string2 = sb.toString();
                                AbstractC3056.m6668(-3540421163335569075L);
                                string = AbstractC5143.m10150(new Regex(AbstractC3056.m6668(-3540596136008240819L)).replace(new Regex(AbstractC3056.m6668(-3540596191842815667L)).replace(string2, AbstractC3056.m6668(-3540445567339744947L)), AbstractC3056.m6668(-3540498958078201523L))).toString();
                            }
                            c9122M146773.m14680(objM14680, string);
                            i = 0;
                        }
                    }
                }
                break;
            default:
                methodHookParam.setResult((Object) null);
                break;
        }
    }
}
