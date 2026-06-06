package p038;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p026.AbstractC6289;
import p026.InterfaceC6290;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6400 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final ConcurrentHashMap f17561 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public int f17562;

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        final int i;
        Member member;
        Class<?> type;
        final int i2;
        Field[] declaredFields = AbstractC6314.m11833(AbstractC3056.m6668(-3540507522242989747L)).getSuperclass().getDeclaredFields();
        int length = declaredFields.length;
        final int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            member = null;
            if (i4 >= length) {
                type = null;
                break;
            }
            Field field = declaredFields[i4];
            field.setAccessible(true);
            type = field.getType();
            if (type.getName().startsWith(AbstractC3056.m6668(-3540510034798857907L))) {
                break;
            } else {
                i4++;
            }
        }
        C6312 c6312M11821 = C6312.m11821(type);
        C1245 c1245 = c6312M11821.f17407;
        c1245.f3618 = new Class[]{ViewGroup.class, List.class};
        c1245.f3616 = List.class;
        m11797(c6312M11821.m11822(), new InterfaceC6290(this) { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪哲兰世苏

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C6400 f17563;

            {
                this.f17563 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                int i5 = i;
                C6400 c6400 = this.f17563;
                switch (i5) {
                    case 0:
                        ((ImageView) AbstractC6313.m11825(ImageView.class, methodHookParam.thisObject)).setOnLongClickListener(new ViewOnLongClickListenerC6405(c6400));
                        break;
                    case 1:
                        if (c6400.f17562 == 0) {
                            for (View view : (List) methodHookParam.getResult()) {
                                if (view instanceof TextView) {
                                    TextView textView = (TextView) view;
                                    if (textView.getText().toString().equals(AbstractC3056.m6668(-3540509519402782387L))) {
                                        c6400.f17562 = textView.getId();
                                        break;
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num = (Integer) methodHookParam.args[2];
                        num.getClass();
                        String.valueOf(methodHookParam.args[1]).replace(AbstractC3056.m6668(-3540509128560758451L), AbstractC3056.m6668(-3540498958078201523L));
                        c6400.f17561.put(methodHookParam.thisObject, num);
                        break;
                }
            }
        });
        C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540519492316843699L));
        String strM6668 = AbstractC3056.m6668(-3540505830025875123L);
        C1245 c12452 = c6312M11820.f17407;
        c12452.f3617 = strM6668;
        c12452.f3618 = new Class[]{Boolean.TYPE};
        m11797(c6312M11820.m11822(), new InterfaceC6290(this) { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪哲兰世苏

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C6400 f17563;

            {
                this.f17563 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                int i5 = i3;
                C6400 c6400 = this.f17563;
                switch (i5) {
                    case 0:
                        ((ImageView) AbstractC6313.m11825(ImageView.class, methodHookParam.thisObject)).setOnLongClickListener(new ViewOnLongClickListenerC6405(c6400));
                        break;
                    case 1:
                        if (c6400.f17562 == 0) {
                            for (View view : (List) methodHookParam.getResult()) {
                                if (view instanceof TextView) {
                                    TextView textView = (TextView) view;
                                    if (textView.getText().toString().equals(AbstractC3056.m6668(-3540509519402782387L))) {
                                        c6400.f17562 = textView.getId();
                                        break;
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num = (Integer) methodHookParam.args[2];
                        num.getClass();
                        String.valueOf(methodHookParam.args[1]).replace(AbstractC3056.m6668(-3540509128560758451L), AbstractC3056.m6668(-3540498958078201523L));
                        c6400.f17561.put(methodHookParam.thisObject, num);
                        break;
                }
            }
        });
        Method[] declaredMethods = AbstractC6314.m11833(AbstractC3056.m6668(-3540510408461012659L)).getDeclaredMethods();
        int length2 = declaredMethods.length;
        int i5 = 0;
        while (true) {
            i2 = 2;
            if (i5 >= length2) {
                break;
            }
            Method method = declaredMethods[i5];
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 3 && parameterTypes[0].getName().startsWith(AbstractC3056.m6668(-3540510687633886899L)) && parameterTypes[1].getName().startsWith(AbstractC3056.m6668(-3540510034798857907L)) && parameterTypes[2] == Integer.TYPE) {
                method.setAccessible(true);
                member = method;
                break;
            }
            i5++;
        }
        m11798(member, new InterfaceC6290(this) { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪哲兰世苏

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C6400 f17563;

            {
                this.f17563 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                int i52 = i2;
                C6400 c6400 = this.f17563;
                switch (i52) {
                    case 0:
                        ((ImageView) AbstractC6313.m11825(ImageView.class, methodHookParam.thisObject)).setOnLongClickListener(new ViewOnLongClickListenerC6405(c6400));
                        break;
                    case 1:
                        if (c6400.f17562 == 0) {
                            for (View view : (List) methodHookParam.getResult()) {
                                if (view instanceof TextView) {
                                    TextView textView = (TextView) view;
                                    if (textView.getText().toString().equals(AbstractC3056.m6668(-3540509519402782387L))) {
                                        c6400.f17562 = textView.getId();
                                        break;
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        Integer num = (Integer) methodHookParam.args[2];
                        num.getClass();
                        String.valueOf(methodHookParam.args[1]).replace(AbstractC3056.m6668(-3540509128560758451L), AbstractC3056.m6668(-3540498958078201523L));
                        c6400.f17561.put(methodHookParam.thisObject, num);
                        break;
                }
            }
        });
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540519131539590835L);
    }
}
