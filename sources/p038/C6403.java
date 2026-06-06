package p038;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import de.robv.android.xposed.XposedHelpers;
import java.util.ArrayList;
import java.util.Iterator;
import lin.xposed.hook.javaplugin.view.ViewOnLongClickListenerC5544;
import p032.AbstractC6313;
import p175.AbstractC7734;
import top.suzhelan.qstory.hook.api.InterfaceC5808;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6403 implements InterfaceC5808 {
    @Override // top.suzhelan.qstory.hook.api.InterfaceC5808
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo11171(Object obj, View view) {
        Iterator it = ((ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), obj)).iterator();
        while (it.hasNext()) {
            Object objCallMethod = XposedHelpers.callMethod(it.next(), AbstractC3056.m6668(-3540515914609086131L), new Object[0]);
            if (objCallMethod != null) {
                ViewGroup viewGroup = (ViewGroup) view;
                String str = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540515837299674803L), objCallMethod);
                Activity activityM13018 = AbstractC7734.m13018();
                TextView textView = (TextView) viewGroup.findViewById(2699907);
                if (textView != null) {
                    viewGroup.removeView(textView);
                }
                TextView textView2 = new TextView(activityM13018);
                textView2.setId(2699907);
                textView2.setTextColor(activityM13018.getColor(R.color.____res_0x2406047a));
                textView2.setTextSize(18.0f);
                textView2.setGravity(1);
                textView2.setOnLongClickListener(new ViewOnLongClickListenerC5544(activityM13018, 3, str));
                textView2.setText(AbstractC3056.m6668(-3540515811529871027L));
                viewGroup.addView(textView2, new RelativeLayout.LayoutParams(-1, -2));
                return;
            }
        }
    }
}
