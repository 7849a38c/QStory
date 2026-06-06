package p386;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC2484;
import com.bumptech.glide.C3061;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.davemorrissey.labs.subscaleview.R;
import com.google.android.material.chip.Chip;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.AbstractC5138;
import lin.xposed.hook.javaplugin.view.C5548;
import lin.xposed.hook.javaplugin.view.ViewOnClickListenerC5543;
import lin.xposed.hook.view.main.itemview.ViewOnClickListenerC5561;
import p052.InterfaceC6539;
import p053.AbstractC6557;
import p128.AbstractC7475;
import p128.C7463;
import p192.C7803;
import p217.AbstractC7964;
import p257.C8204;
import p257.C8208;
import p315.C8668;
import p319.C8697;
import p355.C8890;
import p387.AbstractC9095;
import p388.C9096;
import top.suzhelan.plugin.sdk.online.net.PluginSdkConfig;
import top.suzhelan.plugin.sdk.online.presenter.C5804;
import top.suzhelan.plugin.sdk.online.widget.CustomChipGroup;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言苏楪兰世子哲.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C9091 extends AbstractC7964 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final /* synthetic */ int f25400 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C5804 f25401;

    public C9091(C5804 c5804) {
        c5804.getClass();
        this.f25401 = c5804;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public static void m14599(TextView textView, LinearLayout linearLayout) {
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
            Object tag2 = linearLayout.getTag();
            if (AbstractC4394.m8917(tag2 instanceof Boolean ? (Boolean) tag2 : null, Boolean.TRUE)) {
                linearLayout.setVisibility(0);
            }
        } else {
            textView.setMaxLines(2);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.setVisibility(8);
        }
        textView.setTag(Boolean.valueOf(!zBooleanValue));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public static void m14600(String str, String str2, InterfaceC6539 interfaceC6539) {
        C8204 c8204 = new C8204();
        c8204.f22614 = str;
        c8204.mo13703();
        c8204.f22626 = str2;
        c8204.mo13703();
        C8890 c8890 = new C8890(9);
        c8204.f11592 = c8890;
        if (c8204.f11579) {
            c8890.mo8081(c8204);
        }
        c8204.mo13701("复制", new C8697(interfaceC6539, 5));
        C5548 c5548 = new C5548(7);
        c8204.f22629 = "取消";
        c8204.f22622 = c5548;
        c8204.mo13703();
        c8204.m13713();
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public static void m14601(Context context, String str) {
        try {
            Object systemService = context.getSystemService("clipboard");
            systemService.getClass();
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("text", str));
        } catch (Exception e) {
            C8208.m13719("复制失败：" + e);
        }
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世 */
    public final AbstractC2484 mo13415(Context context, ViewGroup viewGroup, int i) {
        View viewInflate = AbstractC6557.m12029(context).inflate(R.layout.item_online_plugin, viewGroup, false);
        viewInflate.getClass();
        return new C8668(viewInflate);
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final void mo13417(AbstractC2484 abstractC2484, int i, Object obj) {
        C8668 c8668 = (C8668) abstractC2484;
        C9096 c9096 = (C9096) obj;
        if (c9096 == null) {
            C5880.m11233("Check failed.");
            return;
        }
        C7803 c7803 = new C7803(m13419(), R.style.AppTheme);
        TextView textView = (TextView) c8668.m14340(R.id.pluginName);
        textView.setText(c9096.getPluginInfo().getName() + " v" + c9096.getPluginInfo().getVersion());
        TextView textView2 = (TextView) c8668.m14340(R.id.pluginAuthor);
        textView2.setText("作者: " + c9096.getPluginInfo().getAuthor());
        final TextView textView3 = (TextView) c8668.m14340(R.id.pluginDescription);
        textView3.setText(c9096.getPluginInfo().getDescription());
        textView3.setMaxLines(2);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setTag(Boolean.TRUE);
        c8668.m14339(R.id.downloadCount, "下载: " + c9096.getDownloadCount());
        int i2 = AbstractC9095.f25412;
        c8668.m14339(R.id.tv_date, AbstractC9095.m14602(c9096.getUpdatedAt()));
        CustomChipGroup customChipGroup = (CustomChipGroup) c8668.m14340(R.id.pluginTags);
        customChipGroup.removeAllViews();
        for (String str : c9096.getPluginInfo().getTags()) {
            Chip chip = new Chip(c7803, null);
            chip.setText(str);
            chip.setClickable(false);
            chip.setTextAppearance(R.style.TextAppearance_Material3_LabelSmall);
            customChipGroup.addView(chip);
        }
        final LinearLayout linearLayout = (LinearLayout) c8668.m14340(R.id.previewsContainer);
        linearLayout.removeAllViews();
        boolean z = c9096.getPluginInfo().getImages().getPreviewStatus() == 1 && !c9096.getPluginInfo().getImages().getPreviewFilename().isEmpty();
        linearLayout.setTag(Boolean.valueOf(z));
        if (z) {
            Iterator it = c9096.getPluginInfo().getImages().getPreviewFilename().iterator();
            while (it.hasNext()) {
                String strM10128 = AbstractC5138.m10128(AbstractC5138.m10128(PluginSdkConfig.IMAGE_URL, "{cloudId}", c9096.getCloudId()), "{filename}", (String) it.next());
                ImageView imageView = new ImageView(c8668.itemView.getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) imageView.getResources().getDimension(R.dimen.preview_image_width), -1);
                layoutParams.setMarginEnd((int) imageView.getResources().getDimension(R.dimen.preview_image_spacing));
                imageView.setLayoutParams(layoutParams);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imageView.setOnClickListener(new ViewOnClickListenerC5543(c8668, c9096, strM10128, 10));
                ((C3061) ((C3061) ComponentCallbacks2C3057.m6719(imageView).m6751(strM10128).m6565(R.drawable.ic_downloading)).m6555(R.drawable.ic_error)).m6744(imageView);
                linearLayout.addView(imageView);
            }
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(8);
        }
        ImageView imageView2 = (ImageView) c8668.m14340(R.id.pluginIcon);
        if (c9096.getPluginInfo().getImages().getIconStatus() == 1) {
            ((C3061) ComponentCallbacks2C3057.m6719(imageView2).m6751(AbstractC5138.m10128(AbstractC5138.m10128(PluginSdkConfig.IMAGE_URL, "{cloudId}", c9096.getCloudId()), "{filename}", c9096.getPluginInfo().getImages().getIconFilename())).m6565(R.drawable.ic_plugin_icon)).m6744(imageView2);
        } else {
            imageView2.setImageResource(R.drawable.ic_plugin_icon);
        }
        final int i3 = 0;
        c8668.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: 飘花落叶言苏楪兰世子哲.飘花落叶言子楪世苏兰哲
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                LinearLayout linearLayout2 = linearLayout;
                TextView textView4 = textView3;
                switch (i4) {
                    case 0:
                        C9091.m14599(textView4, linearLayout2);
                        break;
                    default:
                        C9091.m14599(textView4, linearLayout2);
                        break;
                }
            }
        });
        textView.setOnLongClickListener(new ViewOnLongClickListenerC9092(this, c8668, c9096, i3));
        final int i4 = 1;
        textView2.setOnLongClickListener(new ViewOnLongClickListenerC9092(this, c8668, c9096, i4));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: 飘花落叶言苏楪兰世子哲.飘花落叶言子楪世苏兰哲
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i4;
                LinearLayout linearLayout2 = linearLayout;
                TextView textView4 = textView3;
                switch (i42) {
                    case 0:
                        C9091.m14599(textView4, linearLayout2);
                        break;
                    default:
                        C9091.m14599(textView4, linearLayout2);
                        break;
                }
            }
        });
        textView3.setOnLongClickListener(new ViewOnLongClickListenerC9092(this, c8668, c9096, 2));
        ((TextView) c8668.m14340(R.id.installButton)).setOnClickListener(new ViewOnClickListenerC5561(c9096, 23, this));
        TextView textView4 = (TextView) c8668.m14340(R.id.commentButton);
        textView4.setText("评论(" + c9096.getCommentCount() + ")");
        textView4.setOnClickListener(new ViewOnClickListenerC5561(c8668, 24, c9096));
    }
}
