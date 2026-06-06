package p352;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.foundation.lazy.C0755;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import com.kongzue.dialogx.interfaces.AbstractC3748;
import java.util.ArrayList;
import java.util.Map;
import p007.ViewOnClickListenerC6136;
import p257.C8204;
import p356.C8895;
import top.suzhelan.qstory.hook.item.C5873;
import top.suzhelan.qstory.ui.views.DialogXRecycleView;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪世子兰.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8870 extends AbstractC3748 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ Map f25009;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f25010;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ C8869 f25011;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8870(C8869 c8869, ArrayList arrayList, Map map) {
        super(R.layout.dialog_manage_friends);
        this.f25011 = c8869;
        this.f25010 = arrayList;
        this.f25009 = map;
    }

    @Override // com.kongzue.dialogx.interfaces.AbstractC3748
    public final void onBind(Object obj, View view) {
        AbstractC3056.m6668(-3540417199080754867L);
        ((C8204) obj).getClass();
        AbstractC3056.m6668(-3540473652130893491L);
        view.getClass();
        EditText editText = (EditText) view.findViewById(R.id.et_search);
        ImageView imageView = (ImageView) view.findViewById(R.id.iv_clear);
        TextView textView = (TextView) view.findViewById(R.id.tv_selected_count);
        DialogXRecycleView dialogXRecycleView = (DialogXRecycleView) view.findViewById(R.id.rv_friend_list);
        Button button = (Button) view.findViewById(R.id.btn_delete);
        C8869 c8869 = this.f25011;
        editText.addTextChangedListener(new C5873(1, imageView, c8869));
        imageView.setOnClickListener(new ViewOnClickListenerC6136(editText, 1));
        view.getContext();
        dialogXRecycleView.setLayoutManager(new LinearLayoutManager(1));
        C8895 c8895 = c8869.f25008;
        dialogXRecycleView.setAdapter(c8895);
        c8895.f25065 = new C0755(c8869, textView, button, 11);
        AbstractC3056.m6668(-3540798227104419507L);
        ArrayList arrayList = this.f25010;
        arrayList.getClass();
        AbstractC3056.m6668(-3540798192744681139L);
        Map map = this.f25009;
        map.getClass();
        c8895.f25067 = arrayList;
        c8895.f25063 = map;
        c8895.m14525();
        button.setOnClickListener(new ViewOnClickListenerC3182(c8869, 27));
        textView.getClass();
        c8869.m14517(textView, button);
    }
}
