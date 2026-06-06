package p257;

import android.app.Activity;
import android.content.res.Resources;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.app.RunnableC0062;
import com.alibaba.fastjson2.C2941;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.AbstractC3748;
import com.kongzue.dialogx.interfaces.BaseDialog$BUTTON_SELECT_RESULT;
import com.kongzue.dialogx.interfaces.InterfaceC3745;
import com.kongzue.dialogx.util.views.DialogScrollView;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import com.kongzue.dialogx.util.views.MaxRelativeLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p033.AbstractC6321;
import p230.C8044;
import p261.AbstractC8244;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8205 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final TextView f22631;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public InterfaceC3745 f22632;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final TextView f22633;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final MaxRelativeLayout f22634;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final DialogXBaseRelativeLayout f22635;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ArrayList f22636;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final TextView f22637;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final View f22638;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final TextView f22639;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ C8204 f22640;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final RelativeLayout f22641;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final ViewGroup f22642;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final TextView f22643;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final View f22644;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final EditText f22645;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final LinearLayout f22646;

    public C8205(C8204 c8204, View view) {
        this.f22640 = c8204;
        if (view == null) {
            return;
        }
        c8204.m8060(view);
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = (DialogXBaseRelativeLayout) view.findViewById(R.id.box_root);
        this.f22635 = dialogXBaseRelativeLayout;
        this.f22634 = (MaxRelativeLayout) view.findViewById(R.id.bkg);
        TextView textView = (TextView) view.findViewById(R.id.txt_dialog_title);
        this.f22633 = textView;
        this.f22632 = (InterfaceC3745) view.findViewById(R.id.scrollView);
        TextView textView2 = (TextView) view.findViewById(R.id.txt_dialog_tip);
        this.f22631 = textView2;
        this.f22642 = (ViewGroup) view.findViewById(R.id.box_list);
        this.f22641 = (RelativeLayout) view.findViewById(R.id.box_custom);
        this.f22645 = (EditText) view.findViewById(R.id.txt_input);
        this.f22646 = (LinearLayout) view.findViewById(R.id.box_button);
        TextView textView3 = (TextView) view.findViewById(R.id.btn_selectOther);
        this.f22643 = textView3;
        this.f22644 = view.findViewById(R.id.space_other_button);
        this.f22638 = view.findViewWithTag("split");
        TextView textView4 = (TextView) view.findViewById(R.id.btn_selectNegative);
        this.f22637 = textView4;
        TextView textView5 = (TextView) view.findViewById(R.id.btn_selectPositive);
        this.f22639 = textView5;
        this.f22636 = AbstractC3737.m8052(view);
        BaseDialog$BUTTON_SELECT_RESULT baseDialog$BUTTON_SELECT_RESULT = BaseDialog$BUTTON_SELECT_RESULT.NONE;
        c8204.m8068().setTranslationZ(0.0f);
        AbstractC6321 abstractC6321 = AbstractC8244.f22822;
        if (c8204.f22624 == null) {
            c8204.f22624 = null;
        }
        if (c8204.f22624 == null) {
            c8204.f22624 = null;
        }
        textView.getPaint().setFakeBoldText(true);
        textView4.getPaint().setFakeBoldText(true);
        textView5.getPaint().setFakeBoldText(true);
        textView3.getPaint().setFakeBoldText(true);
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        dialogXBaseRelativeLayout.m8087(0.0f);
        dialogXBaseRelativeLayout.m8086(c8204.f22615);
        dialogXBaseRelativeLayout.f11631 = new C8232(this, 3);
        dialogXBaseRelativeLayout.f11632 = new C8044(this, 6);
        textView5.setOnClickListener(new ViewOnClickListenerC8222(this, 0));
        textView4.setOnClickListener(new ViewOnClickListenerC8222(this, 1));
        textView3.setOnClickListener(new ViewOnClickListenerC8222(this, 2));
        c8204.f22620 = this;
        m13714();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m13714() {
        ?? r8;
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = this.f22635;
        if (dialogXBaseRelativeLayout != null) {
            C8204 c8204 = this.f22640;
            Activity activityM8071 = c8204.m8071();
            AbstractC3737 abstractC3737 = c8204.f22615;
            AbstractC6321 abstractC6321 = c8204.f11578;
            if (activityM8071 == null) {
                return;
            }
            dialogXBaseRelativeLayout.f11634 = c8204.f11589;
            int[] iArr = c8204.f11583;
            int i = 1;
            int i2 = 2;
            dialogXBaseRelativeLayout.m8085(iArr[0], iArr[1], iArr[2], iArr[3]);
            AbstractC6321 abstractC63212 = AbstractC8244.f22822;
            MaxRelativeLayout maxRelativeLayout = this.f22634;
            maxRelativeLayout.m8088(0);
            int i3 = c8204.f11585;
            if (i3 == 0) {
                i3 = 0;
            }
            maxRelativeLayout.m8089(i3);
            maxRelativeLayout.setMinimumWidth(0);
            int i4 = c8204.f11584;
            if (i4 == 0) {
                i4 = 0;
            }
            maxRelativeLayout.setMinimumHeight(i4);
            View viewFindViewWithTag = dialogXBaseRelativeLayout.findViewWithTag("dialogx_editbox");
            boolean z = abstractC3737 instanceof C8224;
            EditText editText = this.f22645;
            if (z) {
                if (viewFindViewWithTag != null) {
                    viewFindViewWithTag.setVisibility(0);
                }
                editText.setVisibility(0);
                if (editText != dialogXBaseRelativeLayout) {
                    dialogXBaseRelativeLayout.f11621 = new WeakReference(editText);
                }
            } else {
                if (viewFindViewWithTag != null) {
                    viewFindViewWithTag.setVisibility(8);
                }
                editText.setVisibility(8);
            }
            dialogXBaseRelativeLayout.setClickable(true);
            if (c8204.f22628 > -1.0f) {
                maxRelativeLayout.setOutlineProvider(new C8216(this, i2));
                maxRelativeLayout.setClipToOutline(true);
                ArrayList arrayList = this.f22636;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        ((View) it.next()).getClass();
                        C2941.m6336();
                        return;
                    }
                }
            }
            CharSequence charSequence = c8204.f22614;
            if (charSequence == null) {
                charSequence = null;
            }
            TextView textView = this.f22633;
            AbstractC3737.m8037(textView, charSequence);
            CharSequence charSequence2 = c8204.f22626;
            TextView textView2 = this.f22631;
            AbstractC3737.m8037(textView2, charSequence2);
            String str = c8204.f22625;
            TextView textView3 = this.f22639;
            AbstractC3737.m8037(textView3, str);
            String str2 = c8204.f22629;
            TextView textView4 = this.f22637;
            AbstractC3737.m8037(textView4, str2);
            String str3 = c8204.f22630;
            TextView textView5 = this.f22643;
            AbstractC3737.m8037(textView5, str3);
            editText.setText(c8204.f22627);
            editText.setHint((CharSequence) null);
            View view = this.f22644;
            if (view != null) {
                if (c8204.f22630 == null) {
                    view.setVisibility(8);
                } else {
                    view.setVisibility(0);
                }
            }
            AbstractC3737.m8036(textView, null);
            AbstractC3737.m8036(textView2, null);
            AbstractC3737.m8036(textView3, c8204.f22624);
            AbstractC3737.m8036(textView4, null);
            AbstractC3737.m8036(textView5, null);
            LinearLayout linearLayout = this.f22646;
            if (linearLayout != null) {
                linearLayout.setVisibility(((textView4 == null || textView4.getVisibility() != 0) && (textView5 == null || textView5.getVisibility() != 0) && (textView3 == null || textView3.getVisibility() != 0)) ? 8 : 0);
            }
            AbstractC3737.m8040(c8204.f22625);
            AbstractC3737.m8040(c8204.f22629);
            AbstractC3737.m8040(c8204.f22630);
            View view2 = this.f22638;
            if (view2 != null) {
                c8204.mo8057();
                abstractC6321.getClass();
                view2.setBackgroundColor(c8204.m8073(0));
            }
            linearLayout.setOrientation(0);
            abstractC6321.mo11875();
            if (abstractC6321.mo11875().length != 0) {
                linearLayout.removeAllViews();
                int[] iArrMo11875 = abstractC6321.mo11875();
                int length = iArrMo11875.length;
                int i5 = 0;
                while (i5 < length) {
                    int i6 = iArrMo11875[i5];
                    if (i6 == i) {
                        linearLayout.addView(textView3);
                        abstractC6321.mo11871();
                        textView3.setBackgroundResource(abstractC6321.mo11871().mo10052(c8204.mo8057()));
                    } else if (i6 == 2) {
                        linearLayout.addView(textView4);
                        abstractC6321.mo11871();
                        textView4.setBackgroundResource(abstractC6321.mo11871().mo10053(c8204.mo8057()));
                    } else if (i6 == 3) {
                        linearLayout.addView(textView5);
                        abstractC6321.mo11871();
                        textView5.setBackgroundResource(abstractC6321.mo11871().mo10054(c8204.mo8057()));
                    } else if (i6 != 4) {
                        if (i6 == 5 && linearLayout.getChildCount() >= i && linearLayout.getChildAt(linearLayout.getChildCount() - i).getVisibility() != 8) {
                            View view3 = new View(c8204.m8071());
                            Resources resourcesM8069 = c8204.m8069();
                            c8204.mo8057();
                            abstractC6321.getClass();
                            view3.setBackgroundColor(resourcesM8069.getColor(0));
                            abstractC6321.getClass();
                            linearLayout.addView(view3, new LinearLayout.LayoutParams(1, -1));
                        }
                    } else if (linearLayout.getChildCount() >= i && linearLayout.getChildAt(linearLayout.getChildCount() - i).getVisibility() != 8) {
                        Space space = new Space(c8204.m8071());
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                        layoutParams.weight = 1.0f;
                        linearLayout.addView(space, layoutParams);
                    }
                    i5++;
                    i = 1;
                }
            }
            if (c8204.f22619) {
                if (c8204.mo13707()) {
                    dialogXBaseRelativeLayout.setOnClickListener(new ViewOnClickListenerC8222(this, 3));
                } else {
                    dialogXBaseRelativeLayout.setOnClickListener(null);
                }
                r8 = 0;
            } else {
                r8 = 0;
                dialogXBaseRelativeLayout.setClickable(false);
            }
            AbstractC3748 abstractC3748 = c8204.f22616;
            RelativeLayout relativeLayout = this.f22641;
            if (abstractC3748 == null || abstractC3748.getCustomView() == null) {
                relativeLayout.setVisibility(8);
                return;
            }
            c8204.f22616.bindParent(relativeLayout, abstractC3737);
            relativeLayout.setVisibility(r8);
            if (c8204.f22616.getCustomView() instanceof InterfaceC3745) {
                InterfaceC3745 interfaceC3745 = this.f22632;
                if (interfaceC3745 instanceof DialogScrollView) {
                    ((DialogScrollView) interfaceC3745).setVerticalScrollBarEnabled(r8);
                }
                this.f22632 = (InterfaceC3745) c8204.f22616.getCustomView();
                return;
            }
            KeyEvent.Callback callbackFindViewWithTag = c8204.f22616.getCustomView().findViewWithTag("ScrollController");
            if (callbackFindViewWithTag instanceof InterfaceC3745) {
                InterfaceC3745 interfaceC37452 = this.f22632;
                if (interfaceC37452 instanceof DialogScrollView) {
                    ((DialogScrollView) interfaceC37452).setVerticalScrollBarEnabled(false);
                }
                this.f22632 = (InterfaceC3745) callbackFindViewWithTag;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final long m13715(Animation animation) {
        if (animation == null) {
            MaxRelativeLayout maxRelativeLayout = this.f22634;
            if (maxRelativeLayout.getAnimation() != null) {
                animation = maxRelativeLayout.getAnimation();
            }
        }
        long duration = (animation == null || animation.getDuration() == 0) ? 300L : animation.getDuration();
        long j = this.f22640.f11586;
        return j != -1 ? j : duration;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13716(View view) {
        C8204 c8204 = this.f22640;
        c8204.getClass();
        if (view != null) {
            view.setEnabled(false);
        }
        if (c8204.m8071() == null || c8204.f11582) {
            return;
        }
        int i = 3;
        if (c8204.f22617 == null) {
            c8204.f22617 = new C8213(this, i);
        }
        C8213 c8213 = c8204.f22617;
        if (c8213 != null) {
            c8204.f11582 = true;
            if (c8213 == null) {
                c8204.f22617 = new C8213(this, i);
            }
            c8204.f22617.m13725(c8204);
            AbstractC3737.m8042(m13715(null), new RunnableC0062(this, 22));
        }
    }
}
