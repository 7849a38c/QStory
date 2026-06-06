package p033;

import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import com.bumptech.glide.AbstractC3056;
import java.io.File;
import java.io.IOException;
import p010.AbstractC6151;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世哲楪兰子苏.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC6318 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C6325 f17418;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f17419;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17420 = 0;

    public /* synthetic */ DialogInterfaceOnClickListenerC6318(C6325 c6325, String str) {
        this.f17418 = c6325;
        this.f17419 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f17420;
        C6325 c6325 = this.f17418;
        Object obj = this.f17419;
        switch (i2) {
            case 0:
                String str = (String) obj;
                if (TextUtils.isEmpty(AbstractC6329.f17446)) {
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540470997841104563L));
                } else if (TextUtils.isEmpty(c6325.f17442)) {
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540470946301497011L));
                } else {
                    try {
                        String str2 = c6325.f17442;
                        StringBuilder sb = new StringBuilder();
                        String str3 = AbstractC6324.f17438;
                        sb.append(str3);
                        sb.append(AbstractC6329.f17446);
                        sb.append(AbstractC3056.m6668(-3540499374690029235L));
                        sb.append(str);
                        AbstractC0455.m1170(str2, sb.toString());
                        AbstractC6151.m11561(AbstractC3056.m6668(-3540470903351824051L) + str3 + AbstractC6329.f17446 + AbstractC3056.m6668(-3540499374690029235L) + str);
                    } catch (IOException e) {
                        C5880.m11235(e);
                        return;
                    }
                }
                break;
            default:
                new File(c6325.f17442).delete();
                ((C6327) obj).f17444.m11878(C6323.f17430);
                break;
        }
    }

    public /* synthetic */ DialogInterfaceOnClickListenerC6318(C6327 c6327, C6325 c6325) {
        this.f17419 = c6327;
        this.f17418 = c6325;
    }
}
