package com.alibaba.fastjson2.util;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public enum DateUtils$DateTimeFormatPattern {
    DATE_FORMAT_10_DASH("yyyy-MM-dd", 10),
    DATE_FORMAT_10_SLASH("yyyy/MM/dd", 10),
    DATE_FORMAT_10_DOT("dd.MM.yyyy", 10),
    DATE_TIME_FORMAT_19_DASH("yyyy-MM-dd HH:mm:ss", 19),
    DATE_TIME_FORMAT_19_DASH_T("yyyy-MM-dd'T'HH:mm:ss", 19),
    DATE_TIME_FORMAT_19_SLASH("yyyy/MM/dd HH:mm:ss", 19),
    DATE_TIME_FORMAT_19_DOT("dd.MM.yyyy HH:mm:ss", 19);

    public final int length;
    public final String pattern;

    DateUtils$DateTimeFormatPattern(String str, int i) {
        this.pattern = str;
        this.length = i;
    }
}
