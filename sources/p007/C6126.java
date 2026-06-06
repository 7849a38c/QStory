package p007;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC2484;
import androidx.recyclerview.widget.C2518;
import com.bumptech.glide.AbstractC3054;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import java.util.List;
import lin.xposed.hook.loader.config.AbstractC5554;
import lin.xposed.hook.view.main.itemview.base.OtherViewItemInfo;
import lin.xposed.hook.view.main.itemview.info.DirectoryUiInfo;
import lin.xposed.hook.view.main.itemview.info.ItemUiInfo;
import lin.xposed.hook.view.main.itemview.info.ItemUiInfoGroupWrapper;
import p026.AbstractC6289;
import p026.AbstractC6292;
import p217.InterfaceC7961;
import p336.AbstractC8801;

/* JADX INFO: renamed from: 飘花落叶言世兰子哲楪苏.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6126 implements InterfaceC7961 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C6145 f16707;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f16708;

    public /* synthetic */ C6126(C6145 c6145, int i) {
        this.f16708 = i;
        this.f16707 = c6145;
    }

    @Override // p217.InterfaceC7961
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void mo11521(AbstractC2484 abstractC2484, int i, Object obj) {
        int i2 = this.f16708;
        final C6145 c6145 = this.f16707;
        switch (i2) {
            case 0:
                C6124 c6124 = (C6124) abstractC2484;
                AbstractC3056.m6668(-3540420957177138867L);
                c6124.getClass();
                final C6141 c6141 = c6124.f16705;
                ItemUiInfo itemUiInfo = obj instanceof ItemUiInfo ? (ItemUiInfo) obj : null;
                if (itemUiInfo != null) {
                    AbstractC6292 abstractC6292 = itemUiInfo.item;
                    final AbstractC6289 abstractC6289 = abstractC6292 instanceof AbstractC6289 ? (AbstractC6289) abstractC6292 : null;
                    if (abstractC6289 != null) {
                        View view = c6141.f16748;
                        TextView textView = c6141.f16747;
                        Switch r4 = c6141.f16745;
                        C6145.m11560(c6145, view, i, itemUiInfo);
                        if (textView != null) {
                            textView.setText(itemUiInfo.getItemName());
                        }
                        TextView textView2 = c6141.f16746;
                        if (textView2 != null) {
                            String strMo11177 = abstractC6289.mo11177();
                            if (strMo11177 != null) {
                                textView2.setText(strMo11177);
                                textView2.setVisibility(0);
                            } else {
                                textView2.setVisibility(8);
                            }
                        }
                        if (textView != null) {
                            textView.setTextColor(c6145.m13419().getColor(R.color.text_color));
                        }
                        if (r4 != null) {
                            r4.setOnCheckedChangeListener(null);
                        }
                        if (r4 != null) {
                            r4.setChecked(abstractC6289.f17374.booleanValue());
                        }
                        if (r4 != null) {
                            r4.setClickable(true);
                        }
                        if (abstractC6289 instanceof AbstractC8801) {
                            AbstractC8801 abstractC8801 = (AbstractC8801) abstractC6289;
                            if (!abstractC8801.mo11255(AbstractC3054.m6612())) {
                                view.setVisibility(8);
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                AbstractC3056.m6668(-3540421635781971635L);
                                layoutParams.getClass();
                                C2518 c2518 = (C2518) layoutParams;
                                ((ViewGroup.MarginLayoutParams) c2518).width = 0;
                                ((ViewGroup.MarginLayoutParams) c2518).height = 0;
                                view.setLayoutParams(c2518);
                            } else {
                                boolean zMo11257 = abstractC8801.mo11257(AbstractC3054.m6612());
                                View view2 = c6141.f16755;
                                if (!zMo11257) {
                                    if (view2 == null) {
                                        ViewStub viewStub = c6141.f16744;
                                        c6141.f16755 = viewStub != null ? viewStub.inflate() : null;
                                    }
                                    View view3 = c6141.f16755;
                                    if (view3 != null) {
                                        ((TextView) view3.findViewById(R.id.limit_text)).setText(AbstractC3056.m6668(-3540401689953849011L));
                                    }
                                    if (r4 != null) {
                                        r4.setClickable(false);
                                    }
                                    GradientDrawable gradientDrawable = new GradientDrawable();
                                    gradientDrawable.setColor(c6145.m13419().getColor(R.color.___res_0x24060489));
                                    gradientDrawable.setAlpha(130);
                                    view.setBackground(gradientDrawable);
                                } else if (view2 != null) {
                                    view2.setVisibility(8);
                                }
                            }
                        }
                        c6141.f16752 = abstractC6289;
                        if ((abstractC6289.getExceptionCollectionToolInstance().f17379 != null ? !r11.isEmpty() : false) && textView != null) {
                            textView.setTextColor(c6145.m13419().getColor(R.color.____res_0x24060487));
                        }
                        if (r4 != null) {
                            r4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: 飘花落叶言世兰子哲楪苏.飘花落叶言子楪世苏兰哲
                                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                                    AbstractC3056.m6668(-3540420927112367795L);
                                    compoundButton.getClass();
                                    Boolean boolValueOf = Boolean.valueOf(z);
                                    AbstractC6289 abstractC62892 = abstractC6289;
                                    abstractC62892.f17374 = boolValueOf;
                                    AbstractC5554.m10832(abstractC62892);
                                    if (z) {
                                        try {
                                            abstractC62892.startLoadHook();
                                        } catch (Exception e) {
                                            abstractC62892.getExceptionCollectionToolInstance().m11799(e);
                                            TextView textView3 = c6141.f16747;
                                            if (textView3 != null) {
                                                textView3.setTextColor(c6145.m13419().getColor(R.color.____res_0x24060487));
                                            }
                                        }
                                    }
                                }
                            });
                        }
                        break;
                    }
                }
                break;
            case 1:
                C6125 c6125 = (C6125) abstractC2484;
                AbstractC3056.m6668(-3540420957177138867L);
                c6125.getClass();
                C6141 c61412 = c6125.f16706;
                DirectoryUiInfo directoryUiInfo = obj instanceof DirectoryUiInfo ? (DirectoryUiInfo) obj : null;
                if (directoryUiInfo != null) {
                    C6145.m11560(c6145, c61412.f16748, i, directoryUiInfo);
                    TextView textView3 = c61412.f16750;
                    if (textView3 != null) {
                        textView3.setText(directoryUiInfo.getItemName());
                    }
                    c61412.f16748.setOnClickListener(new ViewOnClickListenerC3182(directoryUiInfo, 9));
                    break;
                }
                break;
            case 2:
                C6123 c6123 = (C6123) abstractC2484;
                AbstractC3056.m6668(-3540420957177138867L);
                c6123.getClass();
                C6141 c61413 = c6123.f16704;
                ItemUiInfoGroupWrapper itemUiInfoGroupWrapper = obj instanceof ItemUiInfoGroupWrapper ? (ItemUiInfoGroupWrapper) obj : null;
                if (itemUiInfoGroupWrapper != null) {
                    C6145.m11560(c6145, c61413.f16748, i, itemUiInfoGroupWrapper);
                    TextView textView4 = c61413.f16754;
                    if (textView4 != null) {
                        textView4.setText(itemUiInfoGroupWrapper.getGroupName());
                    }
                    break;
                }
                break;
            default:
                C6142 c6142 = (C6142) abstractC2484;
                AbstractC3056.m6668(-3540420957177138867L);
                c6142.getClass();
                C6141 c61414 = c6142.f16756;
                OtherViewItemInfo otherViewItemInfo = obj instanceof OtherViewItemInfo ? (OtherViewItemInfo) obj : null;
                if (otherViewItemInfo != null) {
                    C6145.m11560(c6145, c61414.f16748, i, otherViewItemInfo);
                    TextView textView5 = c61414.f16743;
                    if (textView5 != null) {
                        textView5.setText(otherViewItemInfo.getLeftText());
                    }
                    TextView textView6 = c61414.f16751;
                    if (textView6 != null) {
                        textView6.setText(otherViewItemInfo.getTips());
                    }
                    c61414.f16748.setOnClickListener(otherViewItemInfo.getOnClick());
                    break;
                }
                break;
        }
    }

    @Override // p217.InterfaceC7961
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final AbstractC2484 mo11522(Context context, ViewGroup viewGroup) {
        switch (this.f16708) {
            case 0:
                AbstractC3056.m6668(-3540495801277238963L);
                AbstractC3056.m6668(-3540420970062040755L);
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.item_withtips_layout, viewGroup, false);
                viewInflate.getClass();
                C6141 c6141 = new C6141(viewInflate);
                viewInflate.setOnClickListener(new ViewOnClickListenerC3182(c6141, 8));
                return new C6124(c6141);
            case 1:
                AbstractC3056.m6668(-3540495801277238963L);
                AbstractC3056.m6668(-3540420970062040755L);
                View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.directory_item_root_layout, viewGroup, false);
                viewInflate2.getClass();
                return new C6125(new C6141(viewInflate2));
            case 2:
                AbstractC3056.m6668(-3540495801277238963L);
                AbstractC3056.m6668(-3540420970062040755L);
                View viewInflate3 = LayoutInflater.from(context).inflate(R.layout.group_name_layout, viewGroup, false);
                viewInflate3.getClass();
                return new C6123(new C6141(viewInflate3));
            default:
                AbstractC3056.m6668(-3540495801277238963L);
                AbstractC3056.m6668(-3540420970062040755L);
                View viewInflate4 = LayoutInflater.from(context).inflate(R.layout.main_base_item_layout, viewGroup, false);
                viewInflate4.getClass();
                return new C6142(new C6141(viewInflate4));
        }
    }

    @Override // p217.InterfaceC7961
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* bridge */ void mo11523(AbstractC2484 abstractC2484, int i, Object obj, List list) {
        switch (this.f16708) {
            case 0:
                super.mo11523((C6124) abstractC2484, i, obj, list);
                break;
            case 1:
                super.mo11523((C6125) abstractC2484, i, obj, list);
                break;
            case 2:
                super.mo11523((C6123) abstractC2484, i, obj, list);
                break;
            default:
                super.mo11523((C6142) abstractC2484, i, obj, list);
                break;
        }
    }
}
