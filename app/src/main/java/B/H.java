package B;

import D.C۰۰۶۰h;
import H.InterfaceC۰۱۸۲d0;
import H.Y0;
import java.util.ArrayList;
import java.util.List;
import p۰۴۲m.C۰۶۲۶o;

/* JADX INFO: loaded from: classes.dex */
public final class H extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۸۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Y0 f۱۸۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H(Y0 y3, int i3) {
        super(0);
        this.f۱۸۴i = i3;
        this.f۱۸۵j = y3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        Y0 y3 = this.f۱۸۵j;
        switch (this.f۱۸۴i) {
            case 0:
                return new Z.c(((Z.c) y3.getValue()).f۶۷۹۴a);
            case 1:
                C۰۶۲۶o r3 = M.f۱۹۹a;
                return new Z.c(((Z.c) y3.getValue()).f۶۷۹۴a);
            case 2:
                return (C۰۰۶۰h) y3.getValue();
            case 3:
                return (Float) y3.getValue();
            case 4:
                return Boolean.valueOf(((Number) y3.getValue()).floatValue() > 0.0f);
            case 5:
                return Boolean.valueOf(((Number) y3.getValue()).floatValue() > 0.0f);
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                return new p۰۶۱s.g((p۰۴۱l2.c) y3.getValue());
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                return (p۰۶۱s.i) ((p۰۴۱l2.a) y3.getValue()).invoke();
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                List list = (List) y3.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (p۰۴۵m2.j.a(((s1.h) obj).f۱۰۷۸۶i.f۱۰۸۴۳h, "composable")) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            default:
                Boolean bool = (Boolean) ((InterfaceC۰۱۸۲d0) y3).getValue();
                bool.booleanValue();
                return bool;
        }
    }
}
