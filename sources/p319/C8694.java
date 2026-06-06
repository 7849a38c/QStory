package p319;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.fastjson2.AbstractC2904;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.interfaces.AbstractC3748;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.AbstractC5143;
import lin.xposed.hook.javaplugin.view.ViewOnClickListenerC5543;
import lin.xposed.hook.util.qq.QQEnvTool;
import lin.xposed.hook.view.main.itemview.ViewOnClickListenerC5561;
import p007.AbstractC6133;
import p257.C8236;
import p324.C8734;
import top.suzhelan.qstory.hook.item.chat.ViewOnClickListenerC5839;
import top.suzhelan.qstory.ui.views.CustomChipGroup;
import top.suzhelan.qstory.ui.views.DialogXRecycleView;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲子楪.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8694 extends AbstractC3748 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final /* synthetic */ C8684 f24515;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final /* synthetic */ List f24516;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ C8734 f24517;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ String f24518;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ File f24519;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8694(View view, File file, String str, C8734 c8734, List list, C8684 c8684) {
        super(view);
        this.f24519 = file;
        this.f24518 = str;
        this.f24517 = c8734;
        this.f24516 = list;
        this.f24515 = c8684;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [T, androidx.recyclerview.widget.飘花落叶言子世兰哲楪苏, 飘花落叶言苏世兰哲子楪.飘花落叶言子楪苏兰哲世] */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, java.lang.String] */
    @Override // com.kongzue.dialogx.interfaces.AbstractC3748
    public final void onBind(Object obj, View view) {
        C8236 c8236 = (C8236) obj;
        AbstractC3056.m6668(-3540417199080754867L);
        c8236.getClass();
        AbstractC3056.m6668(-3540473652130893491L);
        view.getClass();
        EditText editText = (EditText) AbstractC6133.m11537(view, R.id.et_dir_name, -3540422292911967923L);
        C8734 c8734 = this.f24517;
        editText.setText(c8734.f24635);
        CustomChipGroup customChipGroup = (CustomChipGroup) AbstractC6133.m11537(view, R.id.chip_group_tags, -3540422292911967923L);
        EditText editText2 = (EditText) AbstractC6133.m11537(view, R.id.et_tag_input, -3540422292911967923L);
        View viewM11537 = AbstractC6133.m11537(view, R.id.btn_add_tag, -3540422292911967923L);
        ArrayList arrayListM8799 = AbstractC4343.m8799(c8734.f24634);
        AbstractC2904.m6252(customChipGroup, arrayListM8799, view);
        viewM11537.setOnClickListener(new ViewOnClickListenerC5839(editText2, arrayListM8799, customChipGroup, view, 2));
        EditText editText3 = (EditText) AbstractC6133.m11537(view, R.id.et_description, -3540422292911967923L);
        editText3.setText(c8734.f24633);
        EditText editText4 = (EditText) AbstractC6133.m11537(view, R.id.et_author, -3540422292911967923L);
        String currentAccountNickName = c8734.f24632;
        if (AbstractC5143.m10164(currentAccountNickName)) {
            currentAccountNickName = QQEnvTool.getCurrentAccountNickName();
        }
        editText4.setText(currentAccountNickName);
        EditText editText5 = (EditText) AbstractC6133.m11537(view, R.id.et_version, -3540422292911967923L);
        editText5.setText(String.valueOf(c8734.f24631));
        View viewFindViewById = view.findViewById(R.id.iv_cover_preview);
        AbstractC3056.m6668(-3540422292911967923L);
        viewFindViewById.getClass();
        ImageView imageView = (ImageView) viewFindViewById;
        ImageView imageView2 = (ImageView) AbstractC6133.m11537(view, R.id.iv_cover_arrow, -3540422292911967923L);
        View viewM115372 = AbstractC6133.m11537(view, R.id.ll_cover_preview, -3540422292911967923L);
        DialogXRecycleView dialogXRecycleView = (DialogXRecycleView) AbstractC6133.m11537(view, R.id.rv_cover_list, -3540422292911967923L);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = c8734.f24630;
        File file = this.f24519;
        AbstractC2904.m6253(ref$ObjectRef, imageView, file, view);
        view.getContext();
        dialogXRecycleView.setLayoutManager(new LinearLayoutManager(0));
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        ?? c8702 = new C8702(this.f24516, (String) ref$ObjectRef.element, new C8699(ref$ObjectRef, dialogXRecycleView, imageView2, ref$ObjectRef2, imageView, file, view));
        ref$ObjectRef2.element = c8702;
        dialogXRecycleView.setAdapter(c8702);
        viewM115372.setOnClickListener(new ViewOnClickListenerC5561(dialogXRecycleView, 10, imageView2));
        TextView textView = (TextView) view.findViewById(R.id.tv_save);
        String str = this.f24518;
        C8684 c8684 = this.f24515;
        textView.setOnClickListener(new ViewOnClickListenerC8703(editText, editText5, arrayListM8799, editText3, editText4, ref$ObjectRef, str, file, c8236, c8684));
        view.findViewById(R.id.btn_upload).setOnClickListener(new ViewOnClickListenerC8703(editText, editText5, arrayListM8799, editText3, editText4, ref$ObjectRef, file, str, c8236, c8684));
        ((TextView) view.findViewById(R.id.tv_delete)).setOnClickListener(new ViewOnClickListenerC5543(str, c8236, c8684, 5));
    }
}
