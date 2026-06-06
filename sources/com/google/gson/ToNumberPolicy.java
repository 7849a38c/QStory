package com.google.gson;

import com.google.gson.internal.AbstractC3220;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.math.BigDecimal;
import p007.AbstractC6133;
import p259.C8241;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public enum ToNumberPolicy implements InterfaceC3246 {
    DOUBLE { // from class: com.google.gson.ToNumberPolicy.1
        @Override // com.google.gson.ToNumberPolicy, com.google.gson.InterfaceC3246
        public Double readNumber(C8241 c8241) {
            return Double.valueOf(c8241.m13779());
        }
    },
    LAZILY_PARSED_NUMBER { // from class: com.google.gson.ToNumberPolicy.2
        @Override // com.google.gson.ToNumberPolicy, com.google.gson.InterfaceC3246
        public Number readNumber(C8241 c8241) {
            return new LazilyParsedNumber(c8241.m13769());
        }
    },
    LONG_OR_DOUBLE { // from class: com.google.gson.ToNumberPolicy.3
        private Number parseAsDouble(String str, C8241 c8241) throws MalformedJsonException {
            try {
                Double dValueOf = Double.valueOf(str);
                if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                    if (!(c8241.f22809 == Strictness.LENIENT)) {
                        throw new MalformedJsonException("JSON forbids NaN and infinities: " + dValueOf + "; at path " + c8241.m13787(true));
                    }
                }
                return dValueOf;
            } catch (NumberFormatException e) {
                StringBuilder sbM11550 = AbstractC6133.m11550("Cannot parse ", str, "; at path ");
                sbM11550.append(c8241.m13787(true));
                throw new JsonParseException(sbM11550.toString(), e);
            }
        }

        @Override // com.google.gson.ToNumberPolicy, com.google.gson.InterfaceC3246
        public Number readNumber(C8241 c8241) throws IOException {
            String strM13769 = c8241.m13769();
            if (strM13769.indexOf(46) >= 0) {
                return parseAsDouble(strM13769, c8241);
            }
            try {
                return Long.valueOf(Long.parseLong(strM13769));
            } catch (NumberFormatException unused) {
                return this.parseAsDouble(strM13769, c8241);
            }
        }
    },
    BIG_DECIMAL { // from class: com.google.gson.ToNumberPolicy.4
        @Override // com.google.gson.ToNumberPolicy, com.google.gson.InterfaceC3246
        public BigDecimal readNumber(C8241 c8241) throws IOException {
            String strM13769 = c8241.m13769();
            try {
                return AbstractC3220.m7331(strM13769);
            } catch (NumberFormatException e) {
                StringBuilder sbM11550 = AbstractC6133.m11550("Cannot parse ", strM13769, "; at path ");
                sbM11550.append(c8241.m13787(true));
                throw new JsonParseException(sbM11550.toString(), e);
            }
        }
    };

    @Override // com.google.gson.InterfaceC3246
    public abstract /* synthetic */ Number readNumber(C8241 c8241);
}
