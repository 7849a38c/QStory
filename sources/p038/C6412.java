package p038;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import androidx.compose.foundation.lazy.layout.C0679;
import androidx.compose.runtime.internal.C1245;
import androidx.fragment.app.C2358;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import p010.AbstractC6151;
import p027.DialogC6296;
import p032.AbstractC6314;
import p032.C6312;
import p035.AbstractC6336;
import p175.AbstractC7734;
import p316.C8672;
import p331.C8795;
import p336.AbstractC8801;
import top.suzhelan.qstory.hook.api.C5817;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6412 extends AbstractC8801 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final HashMap f17575 = new HashMap();

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Method methodM11822;
        C6408 c6408 = new C6408(this, 0);
        HashMap map = C5817.f15949;
        C8672.m14349(this, c6408);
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
            m11798(methodM11822, new C2358(this, 10));
            return;
        }
        Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540511898814664371L));
        Class clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540514475795041971L));
        Class clsM118333 = AbstractC6314.m11833(AbstractC3056.m6668(-3540514686248439475L));
        C6312 c6312M11821 = C6312.m11821(clsM118333);
        c6312M11821.f17407.f3616 = clsM11833;
        Method methodM118222 = c6312M11821.m11822();
        C6312 c6312M118212 = C6312.m11821(clsM118333);
        c6312M118212.f17407.f3616 = List.class;
        Method methodM118223 = c6312M118212.m11822();
        C6312 c6312M118213 = C6312.m11821(clsM118332);
        String name = methodM118223.getName();
        C1245 c12453 = c6312M118213.f17407;
        c12453.f3617 = name;
        c12453.f3616 = List.class;
        m11797(c6312M118213.m11822(), new C0679(this, 3, methodM118222));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540514948241444531L);
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final boolean mo11255(C8795 c8795) {
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final void m11928(final long j, String str) {
        Activity activityM13018 = AbstractC7734.m13018();
        final DialogC6296 dialogC6296 = new DialogC6296(activityM13018);
        View viewInflate = LayoutInflater.from(activityM13018).inflate(R.layout.change_message, (ViewGroup) null, false);
        final EditText editText = (EditText) viewInflate.findViewById(R.id.change_message_content);
        editText.setText(str);
        ((Button) viewInflate.findViewById(R.id.change_message_save)).setOnClickListener(new View.OnClickListener() { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪苏世哲兰
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f17573.f17575.put(Long.valueOf(j), editText.getText().toString());
                dialogC6296.dismiss();
                AbstractC6151.m11561(AbstractC3056.m6668(-3540513402053217971L));
            }
        });
        dialogC6296.setContentView(viewInflate);
        dialogC6296.show();
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final boolean mo11257(C8795 c8795) {
        return c8795.f24756.intValue() >= 1;
    }
}
