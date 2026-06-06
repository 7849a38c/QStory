package com.alibaba.fastjson2.reader;

import android.graphics.ImageDecoder;
import android.text.PrecomputedText;
import android.text.TextPaint;
import android.view.DisplayCutout;

/* JADX INFO: renamed from: com.alibaba.fastjson2.reader.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2742 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ ImageDecoder.Source m5502(Object obj) {
        return (ImageDecoder.Source) obj;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ boolean m5508(Object obj) {
        return obj instanceof DisplayCutout;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ void m5510(Object obj) {
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ boolean m5511(CharSequence charSequence) {
        return charSequence instanceof PrecomputedText;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ DisplayCutout m5521(Object obj) {
        return (DisplayCutout) obj;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static /* synthetic */ PrecomputedText.Params.Builder m5522(TextPaint textPaint) {
        return new PrecomputedText.Params.Builder(textPaint);
    }
}
