package p323;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AbstractC2270;
import androidx.core.view.C2281;
import androidx.recyclerview.widget.AbstractC2484;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import io.ktor.util.C4210;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.AbstractC4394;
import p217.AbstractC7964;
import p253.AbstractC8186;
import p315.C8668;
import p324.C8735;
import top.suzhelan.qstory.hook.item.stickerpanel.adapter.StickerDirAdapter$SpecialAction;

/* JADX INFO: renamed from: 飘花落叶言苏世兰楪哲子.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8731 extends AbstractC7964 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public String f24626;

    static {
        AbstractC3056.m6668(-3540560341750795955L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final void m14400(List list) {
        AbstractC3056.m6668(-3540560247261515443L);
        list.getClass();
        C8735.f24637.getClass();
        this.f24626 = C8735.m14405();
        ListBuilder listBuilderM13684 = AbstractC8186.m13684();
        listBuilderM13684.add(new C8727(StickerDirAdapter$SpecialAction.SORT_CONFIG));
        listBuilderM13684.add(new C8727(StickerDirAdapter$SpecialAction.ONLINE_STICKER));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            listBuilderM13684.add(new C8726((String) it.next()));
        }
        AbstractC7964.m13418(this, listBuilderM13684.build());
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final void m14401(C8668 c8668, String str, boolean z) {
        final GradientDrawable gradientDrawable;
        c8668.m14339(R.id.tv_dir_name, str);
        final TextView textView = (TextView) c8668.m14340(R.id.tv_dir_name);
        boolean zM8917 = AbstractC4394.m8917(this.f24626, str);
        Context context = textView.getContext();
        AbstractC3056.m6668(-3540424766813130419L);
        context.getClass();
        final C8728 c8728 = zM8917 ? new C8728(context.getColor(R.color.sticker_dir_selected_background), context.getColor(R.color.sticker_dir_selected_border), context.getColor(R.color.sticker_dir_selected_text), 1.0f, 1.0f, 4.0f) : new C8728(0, 0, context.getColor(R.color.sticker_dir_text), 0.94f, 0.72f, 0.0f);
        Drawable background = textView.getBackground();
        GradientDrawable gradientDrawable2 = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable2 == null) {
            Context context2 = textView.getContext();
            AbstractC3056.m6668(-3540424766813130419L);
            context2.getClass();
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setShape(0);
            gradientDrawable3.setCornerRadius(18.0f * context2.getResources().getDisplayMetrics().density);
            textView.setBackground(gradientDrawable3);
            gradientDrawable = gradientDrawable3;
        } else {
            gradientDrawable = gradientDrawable2;
        }
        Object tag = textView.getTag(R.id.tag_sticker_dir_state);
        final C8728 c87282 = tag instanceof C8728 ? (C8728) tag : null;
        Object tag2 = textView.getTag(R.id.tag_sticker_dir_color_animator);
        ValueAnimator valueAnimator = tag2 instanceof ValueAnimator ? (ValueAnimator) tag2 : null;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        textView.animate().cancel();
        float f = c8728.f24613;
        float f2 = c8728.f24614;
        float f3 = c8728.f24615;
        if (z && c87282 != null && textView.isAttachedToWindow()) {
            final ArgbEvaluator argbEvaluator = new ArgbEvaluator();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(220L);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.6f));
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(argbEvaluator, c87282, c8728, gradientDrawable, this, textView) { // from class: 飘花落叶言苏世兰楪哲子.飘花落叶言子楪世苏兰哲

                /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
                public final /* synthetic */ TextView f24619;

                /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
                public final /* synthetic */ GradientDrawable f24620;

                /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
                public final /* synthetic */ C8728 f24621;

                /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
                public final /* synthetic */ C8728 f24622;

                /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
                public final /* synthetic */ ArgbEvaluator f24623;

                {
                    this.f24619 = textView;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    AbstractC3056.m6668(-3540560212901777075L);
                    valueAnimator2.getClass();
                    float animatedFraction = valueAnimator2.getAnimatedFraction();
                    C8728 c87283 = this.f24622;
                    Integer numValueOf = Integer.valueOf(c87283.f24618);
                    C8728 c87284 = this.f24621;
                    Integer numValueOf2 = Integer.valueOf(c87284.f24618);
                    ArgbEvaluator argbEvaluator2 = this.f24623;
                    Object objEvaluate = argbEvaluator2.evaluate(animatedFraction, numValueOf, numValueOf2);
                    AbstractC3056.m6668(-3540621987416395443L);
                    objEvaluate.getClass();
                    int iIntValue = ((Integer) objEvaluate).intValue();
                    Object objEvaluate2 = argbEvaluator2.evaluate(animatedFraction, Integer.valueOf(c87283.f24617), Integer.valueOf(c87284.f24617));
                    AbstractC3056.m6668(-3540621987416395443L);
                    objEvaluate2.getClass();
                    int iIntValue2 = ((Integer) objEvaluate2).intValue();
                    Object objEvaluate3 = argbEvaluator2.evaluate(animatedFraction, Integer.valueOf(c87283.f24616), Integer.valueOf(c87284.f24616));
                    AbstractC3056.m6668(-3540621987416395443L);
                    objEvaluate3.getClass();
                    int iIntValue3 = ((Integer) objEvaluate3).intValue();
                    GradientDrawable gradientDrawable4 = this.f24620;
                    gradientDrawable4.setColor(iIntValue);
                    TextView textView2 = this.f24619;
                    Context context3 = textView2.getContext();
                    AbstractC3056.m6668(-3540424766813130419L);
                    context3.getClass();
                    int i = (int) (1.0f * context3.getResources().getDisplayMetrics().density);
                    if (i < 1) {
                        i = 1;
                    }
                    gradientDrawable4.setStroke(i, iIntValue2);
                    textView2.setTextColor(iIntValue3);
                }
            });
            valueAnimatorOfFloat.addListener(new C2281(textView, 4, c8728));
            textView.setTag(R.id.tag_sticker_dir_color_animator, valueAnimatorOfFloat);
            valueAnimatorOfFloat.start();
            textView.animate().scaleX(f3).scaleY(f3).alpha(f2).setDuration(220L).setInterpolator(new DecelerateInterpolator(1.6f)).start();
            Context context3 = textView.getContext();
            AbstractC3056.m6668(-3540424766813130419L);
            context3.getClass();
            float f4 = f * context3.getResources().getDisplayMetrics().density;
            WeakHashMap weakHashMap = AbstractC2270.f6593;
            textView.setElevation(f4);
            return;
        }
        gradientDrawable.setColor(c8728.f24618);
        Context context4 = textView.getContext();
        AbstractC3056.m6668(-3540424766813130419L);
        context4.getClass();
        int i = (int) (1.0f * context4.getResources().getDisplayMetrics().density);
        if (i < 1) {
            i = 1;
        }
        gradientDrawable.setStroke(i, c8728.f24617);
        textView.setTextColor(c8728.f24616);
        textView.setScaleX(f3);
        textView.setScaleY(f3);
        textView.setAlpha(f2);
        Context context5 = textView.getContext();
        AbstractC3056.m6668(-3540424766813130419L);
        context5.getClass();
        float f5 = f * context5.getResources().getDisplayMetrics().density;
        WeakHashMap weakHashMap2 = AbstractC2270.f6593;
        textView.setElevation(f5);
        textView.setTag(R.id.tag_sticker_dir_state, c8728);
        textView.setTag(R.id.tag_sticker_dir_color_animator, null);
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏 */
    public final int mo13413(int i, List list) {
        AbstractC3056.m6668(-3540421790400794291L);
        list.getClass();
        AbstractC8725 abstractC8725 = (AbstractC8725) list.get(i);
        if (abstractC8725 instanceof C8727) {
            return 0;
        }
        if (abstractC8725 instanceof C8726) {
            return 1;
        }
        C4210.m8621();
        return 0;
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏 */
    public final void mo13414(AbstractC2484 abstractC2484, int i, Object obj, List list) {
        C8668 c8668 = (C8668) abstractC2484;
        Object obj2 = (AbstractC8725) obj;
        AbstractC3056.m6668(-3540420957177138867L);
        AbstractC3056.m6668(-3540560363225632435L);
        list.getClass();
        if (obj2 == null) {
            return;
        }
        if ((obj2 instanceof C8726) && list.contains(AbstractC3056.m6668(-3540560341750795955L))) {
            m14401(c8668, ((C8726) obj2).f24611, true);
        } else {
            mo13417(c8668, i, obj2);
        }
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世 */
    public final AbstractC2484 mo13415(Context context, ViewGroup viewGroup, int i) {
        AbstractC3056.m6668(-3540495801277238963L);
        AbstractC3056.m6668(-3540420970062040755L);
        return new C8668(i == 0 ? R.layout.item_sticker_dir_action : R.layout.item_sticker_dir, viewGroup);
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final void mo13417(AbstractC2484 abstractC2484, int i, Object obj) {
        C8668 c8668 = (C8668) abstractC2484;
        AbstractC8725 abstractC8725 = (AbstractC8725) obj;
        AbstractC3056.m6668(-3540420957177138867L);
        if (abstractC8725 == null) {
            return;
        }
        if (!(abstractC8725 instanceof C8727)) {
            if (abstractC8725 instanceof C8726) {
                m14401(c8668, ((C8726) abstractC8725).f24611, false);
                return;
            } else {
                C4210.m8621();
                return;
            }
        }
        StickerDirAdapter$SpecialAction stickerDirAdapter$SpecialAction = ((C8727) abstractC8725).f24612;
        ImageView imageView = (ImageView) c8668.m14340(R.id.iv_action_icon);
        int i2 = AbstractC8732.f24627[stickerDirAdapter$SpecialAction.ordinal()];
        if (i2 == 1) {
            imageView.setImageResource(R.drawable.ic_settings_gear);
            imageView.setContentDescription(imageView.getContext().getString(R.string.sticker_action_sort_config));
        } else if (i2 != 2) {
            C4210.m8621();
        } else {
            imageView.setImageResource(R.drawable.ic_cloud);
            imageView.setContentDescription(imageView.getContext().getString(R.string.sticker_action_online_sticker));
        }
    }
}
