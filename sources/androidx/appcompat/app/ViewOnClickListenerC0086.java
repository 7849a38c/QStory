package androidx.appcompat.app;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.widget.C0159;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.animation.core.C0325;
import androidx.recyclerview.widget.C2492;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import p008.C6147;
import p027.DialogC6296;
import p038.ViewOnClickListenerC6413;
import p190.C7795;
import p192.AbstractC7805;
import p257.C8219;

/* JADX INFO: renamed from: androidx.appcompat.app.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC0086 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f257;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f258;

    public /* synthetic */ ViewOnClickListenerC0086(Object obj, int i) {
        this.f258 = i;
        this.f257 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f258;
        Object obj = this.f257;
        switch (i) {
            case 0:
                C0106 c0106 = (C0106) obj;
                c0106.f301.obtainMessage(1, c0106.f295).sendToTarget();
                break;
            case 1:
                ((AbstractC7805) obj).mo410();
                break;
            case 2:
                C0159 c0159 = ((Toolbar) obj).f522;
                C7795 c7795 = c0159 != null ? c0159.f643 : null;
                if (c7795 != null) {
                    c7795.collapseActionView();
                }
                break;
            case 3:
                ((C6147) obj).m4433().finish();
                break;
            case 4:
                ViewOnClickListenerC6413 viewOnClickListenerC6413 = (ViewOnClickListenerC6413) obj;
                Context context = view.getContext();
                viewOnClickListenerC6413.f17579 = new DialogC6296(context);
                ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.set_pic_summary, (ViewGroup) null, false);
                EditText editText = (EditText) viewGroup.findViewById(R.id.summary_edit);
                viewOnClickListenerC6413.f17576 = editText;
                editText.setText(viewOnClickListenerC6413.m11929());
                ((Button) viewGroup.findViewById(R.id.save_summary_btn)).setOnClickListener(viewOnClickListenerC6413);
                viewOnClickListenerC6413.f17579.setContentView(viewGroup);
                viewOnClickListenerC6413.f17579.show();
                break;
            case 5:
                ((C0325) obj).m978(view);
                break;
            case 6:
                ((C8219) obj).m13731(view);
                break;
            default:
                AbstractC3737.m8049(view);
                ((C2492) obj).m4923(view);
                break;
        }
    }
}
