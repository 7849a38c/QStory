package top.suzhelan.qstory.hook.item.chat;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.bumptech.glide.AbstractC3056;
import lin.xposed.hook.util.qq.QQEnvTool;
import p007.AbstractC6133;
import p392.AbstractC9118;
import p392.C9114;
import p392.C9116;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5847 extends ClickableSpan {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final String f16005;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final String f16006;

    public C5847(String str, String str2) {
        AbstractC6133.m11546(-3540442814265708211L, -3540582284738711219L, str);
        this.f16006 = str;
        this.f16005 = str2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        AbstractC3056.m6668(-3540582263263874739L);
        view.getClass();
        String str = this.f16006;
        String uinFromUid = QQEnvTool.getUinFromUid(str);
        Class clsM14655 = AbstractC9118.m14655(AbstractC3056.m6668(-3540582216019234483L));
        clsM14655.getClass();
        Object objM14652 = C9116.m14652(clsM14655, uinFromUid, 20);
        C9114.m14647(objM14652, AbstractC3056.m6668(-3540442814265708211L), str);
        String strM6668 = AbstractC3056.m6668(-3540582284738711219L);
        String str2 = this.f16005;
        C9114.m14647(objM14652, strM6668, str2);
        C9114.m14647(objM14652, AbstractC3056.m6668(-3540584762934841011L), str2);
        C9114.m14647(objM14652, AbstractC3056.m6668(-3540584737165037235L), 1);
        C9114.m14647(objM14652, AbstractC3056.m6668(-3540585213906407091L), 11);
        String strM66682 = AbstractC3056.m6668(-3540585162366799539L);
        Bundle bundle = new Bundle();
        bundle.putInt(AbstractC3056.m6668(-3540585132302028467L), 1);
        bundle.putInt(AbstractC3056.m6668(-3540585046402682547L), 11);
        C9114.m14647(objM14652, strM66682, bundle);
        Intent intent = new Intent();
        intent.setClassName(view.getContext(), AbstractC3056.m6668(-3540574197315292851L));
        intent.putExtra(AbstractC3056.m6668(-3540585480194379443L), str);
        intent.putExtra(AbstractC3056.m6668(-3540582284738711219L), str2);
        String strM66683 = AbstractC3056.m6668(-3540585454424575667L);
        AbstractC3056.m6668(-3540585398590000819L);
        intent.putExtra(strM66683, (Parcelable) objM14652);
        intent.addFlags(268435456);
        view.getContext().startActivity(intent);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        AbstractC3056.m6668(-3540585712122613427L);
        textPaint.getClass();
        super.updateDrawState(textPaint);
        textPaint.setColor(Color.parseColor(AbstractC3056.m6668(-3540585699237711539L)));
        textPaint.setUnderlineText(false);
    }
}
