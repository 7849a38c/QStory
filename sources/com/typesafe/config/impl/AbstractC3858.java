package com.typesafe.config.impl;

import java.util.HashMap;

/* JADX INFO: renamed from: com.typesafe.config.impl.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3858 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final boolean f12082;

    static {
        HashMap map = new HashMap();
        Boolean bool = Boolean.FALSE;
        map.put("loads", bool);
        map.put("substitutions", bool);
        String property = System.getProperty("config.trace");
        if (property != null) {
            for (String str : property.split(",")) {
                if (str.equals("loads")) {
                    map.put("loads", Boolean.TRUE);
                } else if (str.equals("substitutions")) {
                    map.put("substitutions", Boolean.TRUE);
                } else {
                    System.err.println("config.trace property contains unknown trace topic '" + str + "'");
                }
            }
        }
        ((Boolean) map.get("loads")).getClass();
        f12082 = ((Boolean) map.get("substitutions")).booleanValue();
    }
}
