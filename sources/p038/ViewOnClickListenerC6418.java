package p038;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.RunnableC0099;
import androidx.compose.runtime.internal.C1245;
import androidx.fragment.app.C2358;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import java.lang.reflect.Method;
import java.util.List;
import lin.xposed.hook.view.main.itemview.C5564;
import p026.AbstractC6289;
import p027.DialogC6296;
import p032.AbstractC6314;
import p032.C6312;
import p035.AbstractC6336;
import p053.AbstractC6557;
import p175.AbstractC7734;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class ViewOnClickListenerC6418 extends AbstractC6289 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public EditText f17584;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public DialogC6296 f17585;

    public ViewOnClickListenerC6418() {
        AbstractC3056.m6668(-3540531329246711475L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static void m11931(ViewOnClickListenerC6418 viewOnClickListenerC6418, String str) {
        Activity activityM13018 = AbstractC7734.m13018();
        viewOnClickListenerC6418.f17585 = new DialogC6296(activityM13018);
        View viewInflate = LayoutInflater.from(activityM13018).inflate(R.layout.send_pic_card_dialog, (ViewGroup) null, false);
        viewOnClickListenerC6418.f17584 = (EditText) viewInflate.findViewById(R.id.send_pic_card_yx);
        Button button = (Button) viewInflate.findViewById(R.id.send_pic_card_btn);
        button.setTag(str);
        button.setOnClickListener(viewOnClickListenerC6418);
        viewOnClickListenerC6418.f17585.setContentView(viewInflate);
        viewOnClickListenerC6418.f17585.show();
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Method methodM11822;
        if (AbstractC6557.m12012()) {
            C5851 c5851 = new C5851(this, 7);
            int i = AbstractC6336.f17459;
            if (i >= 6458) {
                if (i > 5028) {
                    C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540511314699112115L));
                    String strM6668 = AbstractC3056.m6668(-3540511632526692019L);
                    C1245 c1245 = c6312M11820.f17407;
                    c1245.f3617 = strM6668;
                    c1245.f3618 = new Class[]{Object.class, View.class};
                    methodM11822 = c6312M11820.m11822();
                } else {
                    C6312 c6312M118202 = C6312.m11820(AbstractC3056.m6668(-3540511598166953651L));
                    String strM66682 = AbstractC3056.m6668(-3540511632526692019L);
                    C1245 c12452 = c6312M118202.f17407;
                    c12452.f3617 = strM66682;
                    c12452.f3618 = new Class[]{Object.class};
                    methodM11822 = c6312M118202.m11822();
                }
                m11798(methodM11822, new C2358(c5851, 18));
                return;
            }
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540511898814664371L));
            String[] strArr = {AbstractC3056.m6668(-3540515712745623219L), AbstractC3056.m6668(-3540516498724638387L)};
            Class clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540514686248439475L));
            C6312 c6312M11821 = C6312.m11821(clsM118332);
            c6312M11821.f17407.f3616 = clsM11833;
            Method methodM118222 = c6312M11821.m11822();
            C6312 c6312M118212 = C6312.m11821(clsM118332);
            c6312M118212.f17407.f3616 = List.class;
            Method methodM118223 = c6312M118212.m11822();
            for (int i2 = 0; i2 < 2; i2++) {
                C6312 c6312M118203 = C6312.m11820(strArr[i2]);
                String name = methodM118223.getName();
                C1245 c12453 = c6312M118203.f17407;
                c12453.f3617 = name;
                c12453.f3616 = List.class;
                ((ViewOnClickListenerC6418) c5851.f16007).m11797(c6312M118203.m11822(), new C5564(c5851, methodM118222, clsM11833, 6));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        new Thread(new RunnableC0099(this, 15, view)).start();
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540531221872529075L);
    }
}
