package lin.xposed.hook.javaplugin.view;

import android.app.Activity;
import android.app.AlertDialog;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.AbstractC2484;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3061;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.lxj.xpopup.util.AbstractC3787;
import java.io.File;
import lin.xposed.hook.javaplugin.bean.PluginInfo;
import p010.AbstractC6151;
import p033.AbstractC6329;
import p033.C6323;
import p033.C6325;
import p033.C6327;
import p033.DialogInterfaceOnClickListenerC6316;
import p033.DialogInterfaceOnClickListenerC6318;
import p035.AbstractC6336;
import p052.InterfaceC6554;
import p217.AbstractC7964;
import p217.InterfaceC7958;
import p316.C8672;
import p341.C8812;
import p385.C9087;
import top.suzhelan.plugin.sdk.online.entity.Message;
import top.suzhelan.sticker.sdk.entity.OnlineStickerInfo;

/* JADX INFO: renamed from: lin.xposed.hook.javaplugin.view.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnLongClickListenerC5544 implements View.OnLongClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f15302;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f15303;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f15304;

    public /* synthetic */ ViewOnLongClickListenerC5544(Object obj, int i, Object obj2) {
        this.f15304 = i;
        this.f15302 = obj;
        this.f15303 = obj2;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int i = this.f15304;
        int i2 = 2;
        Object obj = this.f15303;
        Object obj2 = this.f15302;
        switch (i) {
            case 0:
                return ((PluginItemView) obj2).lambda$bindPluginInfoData$6((PluginInfo) obj, view);
            case 1:
                C6323 c6323 = (C6323) obj2;
                String str = (String) obj;
                EditText editText = new EditText(c6323.getContext());
                editText.setText(str);
                new AlertDialog.Builder(c6323.getContext(), 3).setTitle(AbstractC3056.m6668(-3540471246949207731L)).setView(editText).setNeutralButton(AbstractC3056.m6668(-3540471225474371251L), new DialogInterfaceOnClickListenerC6316(c6323, str, editText, i2)).show();
                return true;
            case 2:
                C6327 c6327 = (C6327) obj2;
                C6325 c6325 = (C6325) obj;
                C6323 c63232 = c6327.f17444;
                LinearLayout linearLayout = new LinearLayout(c63232.getContext());
                linearLayout.setGravity(17);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(AbstractC3787.m8122(c63232.getContext()) / 2, AbstractC3787.m8122(c63232.getContext()) / 2);
                ImageView imageView = new ImageView(c63232.getContext());
                linearLayout.addView(imageView, layoutParams);
                ((C3061) ComponentCallbacks2C3057.m6720(AbstractC6336.f17458).m6754(new File(c6325.f17442)).m6554()).m6744(imageView);
                c63232.f17436.add(imageView);
                new AlertDialog.Builder(c63232.getContext(), AbstractC6329.m11881(c63232.getContext()) ? 2 : 3).setTitle(AbstractC3056.m6668(-3540471281308946099L)).setView(linearLayout).setNeutralButton(AbstractC3056.m6668(-3540509519402782387L), new DialogInterfaceOnClickListenerC6318(c6327, c6325)).show();
                return true;
            case 3:
                C8672.m14359((Activity) obj2, (String) obj);
                AbstractC6151.m11561(AbstractC3056.m6668(-3540515764285230771L));
                return true;
            case 4:
                AbstractC7964 abstractC7964 = (AbstractC7964) obj;
                int bindingAdapterPosition = ((AbstractC2484) obj2).getBindingAdapterPosition();
                if (bindingAdapterPosition != -1) {
                    view.getClass();
                    InterfaceC7958 interfaceC7958 = abstractC7964.f22041;
                    if (interfaceC7958 != null) {
                        return interfaceC7958.mo13411(abstractC7964, view, bindingAdapterPosition);
                    }
                }
                return false;
            case 5:
                OnlineStickerInfo onlineStickerInfo = (OnlineStickerInfo) obj;
                InterfaceC6554 interfaceC6554 = ((C8812) obj2).f24797;
                if (interfaceC6554 != null) {
                    interfaceC6554.invoke(onlineStickerInfo);
                }
                return true;
            default:
                ((C9087) ((C8812) obj2).f24797).invoke((Message) obj);
                return Boolean.TRUE.booleanValue();
        }
    }
}
