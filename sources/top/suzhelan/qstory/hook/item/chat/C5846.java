package top.suzhelan.qstory.hook.item.chat;

import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.AbstractC5061;
import kotlin.text.AbstractC5143;
import net.bytebuddy.description.method.MethodDescription;
import p000.AbstractC6084;
import p026.AbstractC6289;
import p316.C8672;
import p392.AbstractC9118;
import p392.C9114;
import top.suzhelan.qstory.hook.api.C5817;
import top.suzhelan.qstory.hook.api.InterfaceC5808;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Ltop/suzhelan/qstory/hook/item/chat/飘花落叶言子楪世苏兰哲;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", "Ltop/suzhelan/qstory/hook/api/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "top/suzhelan/qstory/hook/item/chat/飘花落叶言子楪世苏哲兰", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5846 extends AbstractC6289 implements InterfaceC5808 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        HashMap map = C5817.f15949;
        C8672.m14349(this, this);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540585664877973171L);
    }

    @Override // top.suzhelan.qstory.hook.api.InterfaceC5808
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo11171(Object obj, View view) {
        AbstractC3056.m6668(-3540629666817920691L);
        AbstractC3056.m6668(-3540629615278313139L);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object objM14648 = C9114.m14648(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), obj);
        AbstractC3056.m6668(-3540665310751510195L);
        objM14648.getClass();
        Iterator it = ((ArrayList) objM14648).iterator();
        AbstractC3056.m6668(-3540419780356099763L);
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            AbstractC3056.m6668(-3540420287162240691L);
            next.getClass();
            String strM6668 = AbstractC3056.m6668(-3540515197349547699L);
            Class cls = Integer.TYPE;
            Integer num = (Integer) C9114.m14648(cls, strM6668, next);
            if (num != null && num.intValue() == 1) {
                Object objM10031 = AbstractC5061.m10031(next, AbstractC3056.m6668(-3540515145809940147L), new Object[0]);
                Integer num2 = (Integer) C9114.m14648(cls, AbstractC3056.m6668(-3540513118585376435L), objM10031);
                if (num2 != null && num2.intValue() == 2) {
                    linkedHashMap.put((String) AbstractC5061.m10031(objM10031, AbstractC3056.m6668(-3540513432117989043L), new Object[0]), (String) C9114.m14648(String.class, AbstractC3056.m6668(-3540492116195298995L), objM10031));
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        String str = (String) C9114.m14648(String.class, AbstractC3056.m6668(-3540469155300134579L), obj);
        Class clsM14655 = AbstractC9118.m14655(AbstractC3056.m6668(-3540511516562575027L));
        clsM14655.getClass();
        ArrayList<View> arrayListM11405 = AbstractC6084.m11405(view);
        AbstractC3056.m6668(-3540585578978627251L);
        for (View view2 : arrayListM11405) {
            if (view2.getClass().equals(clsM14655)) {
                AbstractC3056.m6668(-3540583818042035891L);
                TextView textView = (TextView) view2;
                str.getClass();
                CharSequence text = textView.getText();
                if (text != null && text.length() != 0) {
                    SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(text);
                    Object[] spans = spannableStringBuilderValueOf.getSpans(0, spannableStringBuilderValueOf.length(), C5847.class);
                    AbstractC3056.m6668(-3540584105804844723L);
                    spans.getClass();
                    for (Object obj2 : spans) {
                        spannableStringBuilderValueOf.removeSpan(obj2);
                    }
                    String string = spannableStringBuilderValueOf.toString();
                    AbstractC3056.m6668(-3540421163335569075L);
                    string.getClass();
                    boolean z = false;
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        String str2 = (String) entry.getKey();
                        String str3 = (String) entry.getValue();
                        if (str2.length() != 0) {
                            int iM10167 = AbstractC5143.m10167(string, str2, 0, false, 6);
                            while (iM10167 >= 0) {
                                int length = str2.length() + iM10167;
                                spannableStringBuilderValueOf.setSpan(new C5847(str3, str), iM10167, length, 33);
                                iM10167 = AbstractC5143.m10167(string, str2, length, false, 4);
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        textView.setText(spannableStringBuilderValueOf);
                        textView.setMovementMethod(LinkMovementMethod.getInstance());
                        textView.setLinksClickable(true);
                        textView.setHighlightColor(0);
                    }
                }
            }
        }
    }
}
