package p385;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.TextView;
import androidx.compose.runtime.internal.C1251;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import kotlin.jvm.internal.AbstractC4394;
import p128.AbstractC7475;
import p128.C7463;
import p257.C8223;
import p257.RunnableC8230;
import p319.C8681;
import p319.C8682;
import p343.C8827;
import top.suzhelan.plugin.sdk.online.presenter.C5806;

/* JADX INFO: renamed from: 飘花落叶言苏楪兰世哲子.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC9088 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f25394;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f25395;

    public /* synthetic */ ViewOnClickListenerC9088(C8827 c8827, TextView textView) {
        this.f25395 = 2;
        this.f25394 = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f25395;
        Object obj = this.f25394;
        switch (i) {
            case 0:
                C1251 c1251 = (C1251) obj;
                ((C5806) c1251.f3628).f15924 = null;
                EditText editText = (EditText) c1251.f3635;
                if (editText != null) {
                    editText.setHint("期待你的评论");
                    return;
                } else {
                    AbstractC4394.m8918("inputEdit");
                    throw null;
                }
            case 1:
                C9085 c9085 = new C9085(((C9089) obj).m13419());
                C8681 c8681 = new C8681(c9085);
                C8223 c8223 = c9085.f25379;
                c8223.f22706 = c8681;
                if (c8223.f22708 != null) {
                    AbstractC3737.m8043(new RunnableC8230(c8223, 0));
                }
                C8682 c8682 = new C8682(c9085, 3);
                c8223.f22700 = c8682;
                if (c8223.f11579) {
                    c8682.mo8079(c8223.f22701);
                }
                c8223.m13732();
                return;
            default:
                TextView textView = (TextView) obj;
                C7463 c7463 = new C7463();
                c7463.mo12646(300L);
                ViewParent parent = textView.getParent();
                parent.getClass();
                AbstractC7475.m12669((ViewGroup) parent, c7463);
                Object tag = textView.getTag();
                Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                if (zBooleanValue) {
                    textView.setMaxLines(Integer.MAX_VALUE);
                    textView.setEllipsize(null);
                } else {
                    textView.setMaxLines(2);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
                textView.setTag(Boolean.valueOf(!zBooleanValue));
                return;
        }
    }

    public /* synthetic */ ViewOnClickListenerC9088(Object obj, int i) {
        this.f25395 = i;
        this.f25394 = obj;
    }
}
