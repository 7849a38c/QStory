package p319;

import android.view.View;
import android.widget.EditText;
import com.bumptech.glide.AbstractC3056;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.AbstractC5138;
import kotlin.text.AbstractC5143;
import lin.xposed.hook.javaplugin.view.C5548;
import lin.xposed.hook.util.qq.QQEnvTool;
import org.json.JSONException;
import p007.AbstractC6133;
import p075.C6954;
import p257.C8208;
import p257.C8236;
import p324.C8734;
import p324.C8735;
import top.suzhelan.sticker.sdk.net.StickerSdkConfig;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲子楪.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC8703 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C8684 f24548;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ C8236 f24549;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ EditText f24550;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f24551;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final /* synthetic */ File f24552;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final /* synthetic */ String f24553;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final /* synthetic */ EditText f24554;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final /* synthetic */ Ref$ObjectRef f24555;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ EditText f24556;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ EditText f24557;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f24558 = 1;

    public /* synthetic */ ViewOnClickListenerC8703(EditText editText, EditText editText2, ArrayList arrayList, EditText editText3, EditText editText4, Ref$ObjectRef ref$ObjectRef, File file, String str, C8236 c8236, C8684 c8684) {
        this.f24556 = editText;
        this.f24557 = editText2;
        this.f24551 = arrayList;
        this.f24550 = editText3;
        this.f24554 = editText4;
        this.f24555 = ref$ObjectRef;
        this.f24552 = file;
        this.f24553 = str;
        this.f24549 = c8236;
        this.f24548 = c8684;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, IOException {
        int i = this.f24558;
        C8684 c8684 = this.f24548;
        C8236 c8236 = this.f24549;
        String str = this.f24553;
        File file = this.f24552;
        Ref$ObjectRef ref$ObjectRef = this.f24555;
        EditText editText = this.f24554;
        EditText editText2 = this.f24550;
        ArrayList arrayList = this.f24551;
        EditText editText3 = this.f24557;
        EditText editText4 = this.f24556;
        switch (i) {
            case 0:
                String string = AbstractC5143.m10150(editText4.getText().toString()).toString();
                if (string.length() != 0) {
                    Integer numM10136 = AbstractC5138.m10136(AbstractC5143.m10150(editText3.getText().toString()).toString());
                    C8734 c8734 = new C8734(string, AbstractC4343.m8804(arrayList), AbstractC5143.m10150(editText2.getText().toString()).toString(), AbstractC5143.m10150(editText.getText().toString()).toString(), numM10136 != null ? numM10136.intValue() : 1, (String) ref$ObjectRef.element);
                    if (string.equals(str)) {
                        C8734.f24629.getClass();
                        C6954.m12235(file, c8734);
                    } else {
                        C8735.f24637.getClass();
                        if (C8735.m14409().contains(string)) {
                            C8208.m13719(string.concat(AbstractC3056.m6668(-3540563597336006323L))).m13723();
                        } else {
                            File file2 = new File(C8735.m14403(), string);
                            if (!file.renameTo(file2)) {
                                C8208.m13719(AbstractC3056.m6668(-3540563562976267955L)).m13723();
                            } else {
                                C8734.f24629.getClass();
                                C6954.m12235(file2, c8734);
                            }
                        }
                    }
                    c8236.m13745();
                    C8208.m13719(AbstractC3056.m6668(-3540526639142424243L)).m13722();
                    c8684.invoke();
                } else {
                    C8208.m13719(AbstractC3056.m6668(-3540563627400777395L)).m13723();
                }
                break;
            default:
                String string2 = AbstractC5143.m10150(editText4.getText().toString()).toString();
                if (string2.length() != 0) {
                    Integer numM101362 = AbstractC5138.m10136(AbstractC5143.m10150(editText3.getText().toString()).toString());
                    C8734 c87342 = new C8734(string2, AbstractC4343.m8804(arrayList), AbstractC5143.m10150(editText2.getText().toString()).toString(), AbstractC5143.m10150(editText.getText().toString()).toString(), numM101362 != null ? numM101362.intValue() : 1, (String) ref$ObjectRef.element);
                    if (!string2.equals(str)) {
                        C8735.f24637.getClass();
                        if (C8735.m14409().contains(string2)) {
                            C8208.m13719(string2.concat(AbstractC3056.m6668(-3540563597336006323L))).m13723();
                        } else {
                            File file3 = new File(C8735.m14403(), string2);
                            if (!file.renameTo(file3)) {
                                C8208.m13719(AbstractC3056.m6668(-3540563562976267955L)).m13723();
                            } else {
                                file = file3;
                            }
                        }
                    }
                    C8734.f24629.getClass();
                    C6954.m12235(file, c87342);
                    c8236.m13745();
                    if (StickerSdkConfig.getSTICKER_DIR().length() == 0) {
                        C8735.f24637.getClass();
                        StickerSdkConfig.setSTICKER_DIR(C8735.m14403());
                    }
                    if (StickerSdkConfig.getUSER_UIN().length() == 0) {
                        String currentUin = QQEnvTool.getCurrentUin();
                        AbstractC3056.m6668(-3540420712364002995L);
                        currentUin.getClass();
                        StickerSdkConfig.setUSER_UIN(currentUin);
                        String currentAccountNickName = QQEnvTool.getCurrentAccountNickName();
                        AbstractC3056.m6668(-3540420647939493555L);
                        currentAccountNickName.getClass();
                        StickerSdkConfig.setUSER_NICKNAME(currentAccountNickName);
                    }
                    String name = file.getName();
                    AbstractC3056.m6668(-3540617894312562355L);
                    name.getClass();
                    AbstractC3056.m6668(-3540559100505247411L);
                    C8735.f24637.getClass();
                    File file4 = new File(C8735.m14403(), name);
                    if (file4.exists()) {
                        List listM12234 = C6954.m12234(file4);
                        if (listM12234.isEmpty()) {
                            C8208.m13719(AbstractC3056.m6668(-3540565573020962483L)).m13723();
                        } else {
                            C8734 c8734M12233 = C6954.m12233(file4);
                            C8236 c8236M13741 = C8236.m13741();
                            c8236M13741.f22760 = AbstractC3056.m6668(-3540565547251158707L);
                            c8236M13741.m13744();
                            StringBuilder sb = new StringBuilder();
                            AbstractC6133.m11544(-3540565504301485747L, sb, name);
                            sb.append(AbstractC3056.m6668(-3540565495711551155L));
                            c8236M13741.f22759 = sb.toString();
                            c8236M13741.m13744();
                            c8236M13741.f22763 = new C8695(name, listM12234, c8734M12233, file4);
                            c8236M13741.m13744();
                            String strM6668 = AbstractC3056.m6668(-3540436273030516403L);
                            C5548 c5548 = new C5548(3);
                            c8236M13741.f22762 = strM6668;
                            c8236M13741.f22758 = c5548;
                            c8236M13741.m13744();
                            c8236M13741.m13742();
                        }
                    } else {
                        C8208.m13719(AbstractC3056.m6668(-3540565620265602739L)).m13723();
                    }
                    c8684.invoke();
                } else {
                    C8208.m13719(AbstractC3056.m6668(-3540563554386333363L)).m13723();
                }
                break;
        }
    }

    public /* synthetic */ ViewOnClickListenerC8703(EditText editText, EditText editText2, ArrayList arrayList, EditText editText3, EditText editText4, Ref$ObjectRef ref$ObjectRef, String str, File file, C8236 c8236, C8684 c8684) {
        this.f24556 = editText;
        this.f24557 = editText2;
        this.f24551 = arrayList;
        this.f24550 = editText3;
        this.f24554 = editText4;
        this.f24555 = ref$ObjectRef;
        this.f24553 = str;
        this.f24552 = file;
        this.f24549 = c8236;
        this.f24548 = c8684;
    }
}
