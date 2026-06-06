package p011;

import android.content.res.Resources;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.animation.core.C0325;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3061;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.davemorrissey.labs.subscaleview.R;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import com.google.gson.C3251;
import com.google.gson.C3252;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC4394;
import lin.xposed.hook.javaplugin.view.C5548;
import p027.DialogC6296;
import p161.AbstractC7641;
import p257.C8204;
import p331.C8795;
import p335.AbstractC8800;
import p342.C8817;
import p348.InterfaceC8857;
import p349.C8861;
import p352.RunnableC8868;
import p398.C9149;

/* JADX INFO: renamed from: 飘花落叶言世兰子苏楪哲.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC6159 extends DialogC6296 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public Button f16782;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public TextView f16783;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public ImageView f16784;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public Button f16785;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public TextView f16786;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public TextView f16787;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public TextView f16788;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AbstractC3056.m6668(-3540473652130893491L);
        view.getClass();
        dismiss();
        C8861 c8861 = C8861.f24973;
        C3251 c3251 = new C3251();
        c3251.m7347();
        C3252 c3252M7348 = c3251.m7348();
        C0325 c0325 = new C0325(19);
        c0325.m971(AbstractC3056.m6668(-3540785410922008243L));
        C8861.f24973.getClass();
        c0325.f1095 = C8861.m14507(false);
        ((ArrayList) c0325.f1094).add(new C9149(c3252M7348));
        Object objM547 = c0325.m970().m547(InterfaceC8857.class);
        AbstractC3056.m6668(-3540785840418737843L);
        objM547.getClass();
        C8204 c8204 = new C8204();
        c8204.f22614 = AbstractC3056.m6668(-3540766126518849203L);
        c8204.mo13703();
        c8204.mo13702(false);
        c8204.mo13704(AbstractC3056.m6668(-3540766113633947315L));
        c8204.mo13701(AbstractC3056.m6668(-3540766899612962483L), new C5548(4));
        c8204.m13713();
        AbstractC8800.f24774.execute(new RunnableC8868(c8204, 0));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m11584() {
        String strM6668;
        Button button = this.f16782;
        if (button == null) {
            AbstractC4394.m8918(AbstractC3056.m6668(-3540422232782425779L));
            throw null;
        }
        button.setOnClickListener(this);
        C8795 c8795 = new C8795();
        c8795.f24758 = AbstractC3056.m6668(-3540499731172314803L);
        c8795.f24757 = AbstractC3056.m6668(-3540653606965628595L);
        c8795.f24756 = 0;
        c8795.f24755 = AbstractC3056.m6668(-3540653606965628595L);
        C8795 c87952 = (C8795) new C8817().m14462(C8795.class, AbstractC3056.m6668(-3540653632735432371L));
        if (c87952 != null) {
            c8795 = c87952;
        }
        TextView textView = this.f16783;
        if (textView == null) {
            AbstractC4394.m8918(AbstractC3056.m6668(-3540422696638893747L));
            throw null;
        }
        String strM66682 = AbstractC3056.m6668(-3540422623624449715L);
        LocalDateTime localDateTime = c8795.f24753;
        if (localDateTime == null) {
            strM6668 = AbstractC3056.m6668(-3540421094616092339L);
        } else {
            strM6668 = localDateTime.format(DateTimeFormatter.ofPattern(AbstractC3056.m6668(-3540413393739730611L)));
            AbstractC3056.m6668(-3540421077436223155L);
            strM6668.getClass();
        }
        textView.setText(strM66682.concat(strM6668));
        TextView textView2 = this.f16788;
        if (textView2 == null) {
            AbstractC4394.m8918(AbstractC3056.m6668(-3540422589264711347L));
            throw null;
        }
        textView2.setText(c8795.f24757);
        TextView textView3 = this.f16786;
        if (textView3 == null) {
            AbstractC4394.m8918(AbstractC3056.m6668(-3540422499070398131L));
            throw null;
        }
        textView3.setText(c8795.f24755.toString());
        String strM66683 = c8795.f24754;
        int color = getContext().getColor(R.color.____res_0x2406048a);
        if (strM66683 == null || strM66683.length() == 0) {
            strM66683 = AbstractC3056.m6668(-3540422958631898803L);
        } else {
            TextView textView4 = this.f16787;
            if (textView4 == null) {
                AbstractC4394.m8918(AbstractC3056.m6668(-3540422967221833395L));
                throw null;
            }
            textView4.setTextColor(color);
        }
        TextView textView5 = this.f16787;
        if (textView5 == null) {
            AbstractC4394.m8918(AbstractC3056.m6668(-3540422967221833395L));
            throw null;
        }
        textView5.setText(AbstractC3056.m6668(-3540436328865091251L).concat(strM66683));
        Button button2 = this.f16785;
        if (button2 == null) {
            AbstractC4394.m8918(AbstractC3056.m6668(-3540422872732552883L));
            throw null;
        }
        button2.setOnClickListener(new ViewOnClickListenerC3182(this, 12));
        C3061 c3061 = (C3061) ComponentCallbacks2C3057.m6720(getContext()).m6751(AbstractC3056.m6668(-3540409077297598131L) + c8795.f24758 + AbstractC3056.m6668(-3540409481024523955L)).m6554();
        ImageView imageView = this.f16784;
        if (imageView == null) {
            AbstractC4394.m8918(AbstractC3056.m6668(-3540422773948305075L));
            throw null;
        }
        c3061.m6744(imageView);
        if (c8795.f24756.intValue() >= 1) {
            TextView textView6 = this.f16786;
            if (textView6 == null) {
                AbstractC4394.m8918(AbstractC3056.m6668(-3540422499070398131L));
                throw null;
            }
            Resources resources = getContext().getResources();
            ThreadLocal threadLocal = AbstractC7641.f20759;
            textView6.setTextColor(resources.getColor(R.color.vip_color, null));
        }
    }
}
