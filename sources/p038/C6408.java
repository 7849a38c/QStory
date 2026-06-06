package p038;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.ViewOnClickListenerC0070;
import com.alibaba.fastjson2.AbstractC2904;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import lin.xposed.hook.util.qq.QQAIOTool;
import lin.xposed.hook.util.qq.QQEnvTool;
import lin.xposed.hook.util.qq.QQSessionUtils;
import p000.AbstractC6084;
import p026.AbstractC6289;
import p028.C6297;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p175.AbstractC7734;
import p346.C8845;
import p383.C9019;
import top.suzhelan.qstory.hook.api.InterfaceC5808;
import top.suzhelan.qstory.hook.item.C5877;
import top.suzhelan.qstory.hook.item.C5880;
import top.suzhelan.qstory.hook.item.chat.C5829;
import top.suzhelan.qstory.hook.item.chat.C5835;
import top.suzhelan.qstory.hook.item.chat.C5841;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6408 implements InterfaceC5808 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ AbstractC6289 f17568;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17569;

    public /* synthetic */ C6408(AbstractC6289 abstractC6289, int i) {
        this.f17569 = i;
        this.f17568 = abstractC6289;
    }

    @Override // top.suzhelan.qstory.hook.api.InterfaceC5808
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo11171(Object obj, View view) {
        ViewGroup.LayoutParams layoutParams;
        int i = this.f17569;
        Class cls = Integer.TYPE;
        Class cls2 = Long.TYPE;
        AbstractC6289 abstractC6289 = this.f17568;
        switch (i) {
            case 0:
                Long l = (Long) AbstractC6313.m11826(cls2, AbstractC3056.m6668(-3540511538037411507L), obj);
                l.getClass();
                HashMap map = ((C6412) abstractC6289).f17575;
                if (map.containsKey(l)) {
                    Log.d(C6408.class.getSimpleName(), AbstractC3056.m6668(-3540511529447476915L));
                    for (View view2 : AbstractC7734.m13039(QQAIOTool.getContentView((ViewGroup) view))) {
                        if (view2.getClass().getName().equals(AbstractC3056.m6668(-3540511516562575027L))) {
                            ((TextView) view2).setText((CharSequence) map.get(l));
                        }
                    }
                    break;
                }
                break;
            case 1:
                AbstractC3056.m6668(-3540629666817920691L);
                AbstractC3056.m6668(-3540629615278313139L);
                Context context = view.getContext();
                ViewGroup viewGroup = (ViewGroup) view;
                Long l2 = (Long) AbstractC6313.m11826(cls2, AbstractC3056.m6668(-3540511538037411507L), obj);
                C5877 c5877 = (C5877) abstractC6289;
                int i2 = c5877.f16048;
                View viewFindViewById = viewGroup.findViewById(i2);
                if (viewFindViewById != null) {
                    viewGroup.removeView(viewFindViewById);
                }
                if (c5877.f16047.contains(l2)) {
                    TextView textView = new TextView(context);
                    textView.setText(AbstractC3056.m6668(-3540629589508509363L));
                    textView.setId(i2);
                    textView.setGravity(17);
                    textView.setTextSize(20.0f);
                    textView.setTextColor(context.getColor(R.color.___res_0x24060482));
                    textView.setClickable(false);
                    try {
                        viewGroup.getContext();
                        int id = viewGroup.getId();
                        int contentId = QQAIOTool.getContentId(viewGroup);
                        Object objM11389 = AbstractC6084.m11389(new Object[]{-2, -2}, new Class[]{cls, cls}, AbstractC6314.m11833(AbstractC3056.m6668(-3540627772737343155L)));
                        AbstractC3056.m6668(-3540628034730348211L);
                        objM11389.getClass();
                        layoutParams = (ViewGroup.LayoutParams) objM11389;
                        AbstractC6313.m11832(layoutParams, AbstractC3056.m6668(-3540628288133418675L), Integer.valueOf(id));
                        AbstractC6313.m11832(layoutParams, AbstractC3056.m6668(-3540628232298843827L), Integer.valueOf(id));
                        AbstractC6313.m11832(layoutParams, AbstractC3056.m6668(-3540628176464268979L), Integer.valueOf(contentId));
                    } catch (Exception unused) {
                        layoutParams = null;
                    }
                    viewGroup.addView(textView, layoutParams);
                }
                break;
            case 2:
                C5835 c5835 = (C5835) abstractC6289;
                LinkedHashMap linkedHashMap = c5835.f15975;
                AbstractC3056.m6668(-3540629666817920691L);
                AbstractC3056.m6668(-3540629615278313139L);
                ViewGroup viewGroup2 = (ViewGroup) view;
                if (QQAIOTool.hasContentMessage(viewGroup2)) {
                    String str = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540469155300134579L), obj);
                    Object objM11826 = AbstractC6313.m11826(cls2, AbstractC3056.m6668(-3540494194959470259L), obj);
                    objM11826.getClass();
                    long jLongValue = ((Number) objM11826).longValue();
                    View viewFindViewById2 = viewGroup2.findViewById(c5835.f15979);
                    if (viewFindViewById2 != null) {
                        viewGroup2.removeView(viewFindViewById2);
                    }
                    Object objM118262 = AbstractC6313.m11826(cls2, AbstractC3056.m6668(-3540491828432490163L), obj);
                    objM118262.getClass();
                    if (System.currentTimeMillis() - (((Number) objM118262).longValue() * 1000) >= 2000) {
                        Object objM118263 = AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540513157240082099L), obj);
                        AbstractC3056.m6668(-3540665310751510195L);
                        objM118263.getClass();
                        int iIntValue = ((Number) objM118263).intValue();
                        String str2 = str + jLongValue;
                        if (iIntValue != 1) {
                            if (iIntValue == 2) {
                                if (linkedHashMap.containsKey(str2)) {
                                    C9019 c9019 = (C9019) linkedHashMap.get(str2);
                                    StringBuilder sb = new StringBuilder();
                                    if (c9019 != null) {
                                        sb.append(AbstractC3056.m6668(-3540591269810294451L));
                                        String uinFromUid = QQEnvTool.getUinFromUid(c9019.f25314);
                                        sb.append(C8845.m14473(c9019.f25315, uinFromUid));
                                        sb.append(AbstractC3056.m6668(-3540526136631250611L));
                                        sb.append(uinFromUid);
                                        sb.append(AbstractC3056.m6668(-3540524461594005171L));
                                        c5835.m11187(viewGroup2, sb.toString());
                                    } else {
                                        C5880.m11233(AbstractC3056.m6668(-3540643058525949619L));
                                    }
                                }
                                break;
                            } else if (iIntValue != 100) {
                            }
                        }
                        if (c5835.f15976.containsKey(str2)) {
                            c5835.m11187(viewGroup2, AbstractC3056.m6668(-3540498958078201523L));
                        }
                        break;
                    }
                }
                break;
            case 3:
                C5841 c5841 = (C5841) abstractC6289;
                int i3 = c5841.f15999;
                AbstractC3056.m6668(-3540629666817920691L);
                AbstractC3056.m6668(-3540629615278313139L);
                Long l3 = (Long) AbstractC6313.m11826(cls2, AbstractC3056.m6668(-3540482937850187443L), obj);
                ViewGroup viewGroup3 = (ViewGroup) view;
                Context context2 = viewGroup3.getContext();
                int contentId2 = QQAIOTool.getContentId(viewGroup3);
                if (QQAIOTool.hasContentMessage(viewGroup3) && viewGroup3.findViewById(contentId2) != null) {
                    ImageView imageView = (ImageView) viewGroup3.findViewById(i3);
                    if (imageView != null) {
                        viewGroup3.removeView(imageView);
                    }
                    ImageView imageView2 = new ImageView(context2);
                    imageView2.setId(i3);
                    imageView2.setImageDrawable(c5841.f15997);
                    Object currentContact = QQSessionUtils.getCurrentContact();
                    AbstractC3056.m6668(-3540591055061929651L);
                    currentContact.getClass();
                    imageView2.setOnClickListener(new ViewOnClickListenerC0070(c5841, obj, currentContact));
                    context2.getClass();
                    int iM6267 = c5841.f15996;
                    if (iM6267 == 0) {
                        C6297 c6297 = c5841.f16000;
                        c6297.getClass();
                        Object objM11807 = c6297.m11807(26, AbstractC3056.m6668(-3540593988524592819L));
                        AbstractC3056.m6668(-3540621987416395443L);
                        objM11807.getClass();
                        iM6267 = AbstractC2904.m6267(context2, ((Integer) objM11807).intValue());
                        c5841.f15996 = iM6267;
                    }
                    Object objM113892 = AbstractC6084.m11389(new Object[]{Integer.valueOf(iM6267), Integer.valueOf(iM6267)}, new Class[]{cls, cls}, AbstractC6314.m11833(AbstractC3056.m6668(-3540627772737343155L)));
                    AbstractC3056.m6668(-3540628034730348211L);
                    objM113892.getClass();
                    ViewGroup.LayoutParams layoutParams2 = (ViewGroup.LayoutParams) objM113892;
                    AbstractC6313.m11832(layoutParams2, AbstractC3056.m6668(-3540628176464268979L), Integer.valueOf(contentId2));
                    AbstractC6313.m11832(layoutParams2, AbstractC3056.m6668(-3540593705056751283L), Integer.valueOf(contentId2));
                    String strValueOf = String.valueOf(l3);
                    String currentUin = c5841.f15995;
                    if (currentUin == null) {
                        currentUin = QQEnvTool.getCurrentUin();
                        c5841.f15995 = currentUin;
                    }
                    if (strValueOf.equals(currentUin)) {
                        AbstractC6313.m11832(layoutParams2, AbstractC3056.m6668(-3540593623452372659L), Integer.valueOf(contentId2));
                    } else {
                        AbstractC6313.m11832(layoutParams2, AbstractC3056.m6668(-3540593576207732403L), Integer.valueOf(contentId2));
                    }
                    viewGroup3.addView(imageView2, layoutParams2);
                    break;
                }
                break;
            default:
                int i4 = ((C5829) abstractC6289).f15963;
                AbstractC3056.m6668(-3540629666817920691L);
                AbstractC3056.m6668(-3540629615278313139L);
                ViewGroup viewGroup4 = (ViewGroup) view;
                Context context3 = view.getContext();
                if (QQAIOTool.hasContentMessage(viewGroup4)) {
                    int contentId3 = QQAIOTool.getContentId(viewGroup4);
                    String str3 = new SimpleDateFormat(AbstractC3056.m6668(-3540443497165508275L), Locale.CHINA).format(new Date(1000 * ((Long) AbstractC6313.m11826(cls2, AbstractC3056.m6668(-3540491828432490163L), obj)).longValue()));
                    TextView textView2 = (TextView) viewGroup4.findViewById(i4);
                    if (textView2 != null) {
                        viewGroup4.removeView(textView2);
                    }
                    TextView textView3 = new TextView(context3);
                    textView3.setTextSize(9.0f);
                    textView3.setId(i4);
                    textView3.setText(str3);
                    Object objM113893 = AbstractC6084.m11389(new Object[]{-2, -2}, new Class[]{cls, cls}, AbstractC6314.m11833(AbstractC3056.m6668(-3540627772737343155L)));
                    AbstractC3056.m6668(-3540628034730348211L);
                    objM113893.getClass();
                    ViewGroup.LayoutParams layoutParams3 = (ViewGroup.LayoutParams) objM113893;
                    AbstractC6313.m11832(layoutParams3, AbstractC3056.m6668(-3540593705056751283L), Integer.valueOf(contentId3));
                    AbstractC6313.m11832(layoutParams3, AbstractC3056.m6668(-3540628232298843827L), Integer.valueOf(contentId3));
                    AbstractC6313.m11832(layoutParams3, AbstractC3056.m6668(-3540596251972357811L), Integer.valueOf(AbstractC2904.m6267(context3, 3.0f)));
                    viewGroup4.addView(textView3, layoutParams3);
                    break;
                }
                break;
        }
    }
}
