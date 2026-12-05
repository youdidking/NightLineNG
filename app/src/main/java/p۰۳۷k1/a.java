package p۰۳۷k1;

import Z1.m;
import java.util.Map;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class a extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f۸۷۱۸i = new a(1);

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        j.f(entry, "entry");
        Object value = entry.getValue();
        return "  " + ((d) entry.getKey()).f۸۷۲۴a + " = " + (value instanceof byte[] ? m.i0((byte[]) value, ", ", "[", "]", null, 56) : String.valueOf(entry.getValue()));
    }
}
