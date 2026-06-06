package p038;

import android.view.View;
import android.widget.EditText;
import com.bumptech.glide.AbstractC3056;
import p010.AbstractC6151;
import p027.DialogC6296;
import p028.C6297;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC6372 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ C6373 f17506;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ DialogC6296 f17507;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ EditText f17508;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ EditText f17509;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ EditText f17510;

    public ViewOnClickListenerC6372(C6373 c6373, EditText editText, EditText editText2, EditText editText3, DialogC6296 dialogC6296) {
        this.f17506 = c6373;
        this.f17510 = editText;
        this.f17508 = editText2;
        this.f17509 = editText3;
        this.f17507 = dialogC6296;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C6297 c6297 = this.f17506.f17512;
        c6297.m11803(this.f17510.getText().toString(), AbstractC3056.m6668(-3540528417258884787L));
        c6297.m11803(this.f17508.getText().toString(), AbstractC3056.m6668(-3540528387194113715L));
        c6297.m11803(this.f17509.getText().toString(), AbstractC3056.m6668(-3540528339949473459L));
        c6297.mo11802();
        AbstractC6151.m11561(AbstractC3056.m6668(-3540526639142424243L));
        this.f17507.dismiss();
    }
}
