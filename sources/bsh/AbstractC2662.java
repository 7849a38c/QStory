package bsh;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: bsh.飘花落叶言子苏世楪兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2662 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final Map f7971 = Collections.unmodifiableMap(new HashMap<String, Class<?>>() { // from class: bsh.Types$Suffix$1
        private static final long serialVersionUID = 1;

        {
            put("O", Byte.TYPE);
            put("S", Short.TYPE);
            put("I", Integer.TYPE);
            put("L", Long.TYPE);
            put("W", BigInteger.class);
            put("w", BigDecimal.class);
            put("d", Double.TYPE);
            put("f", Float.TYPE);
        }
    });
}
