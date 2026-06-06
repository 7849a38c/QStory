package retrofit2;

import java.util.Objects;
import javax.annotation.Nullable;
import p015.C6201;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class HttpException extends RuntimeException {
    private final int code;
    private final String message;
    private final transient C5754<?> response;

    public HttpException(C5754<?> c5754) {
        super(getMessage(c5754));
        C6201 c6201 = c5754.f15757;
        this.code = c6201.f17004;
        this.message = c6201.f17010;
        this.response = c5754;
    }

    private static String getMessage(C5754<?> c5754) {
        Objects.requireNonNull(c5754, "response == null");
        StringBuilder sb = new StringBuilder("HTTP ");
        C6201 c6201 = c5754.f15757;
        sb.append(c6201.f17004);
        sb.append(" ");
        sb.append(c6201.f17010);
        return sb.toString();
    }

    public int code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    @Nullable
    public C5754<?> response() {
        return this.response;
    }
}
