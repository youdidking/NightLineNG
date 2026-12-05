package p۰۷۱u2;

import Y1.g;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۴۵m2.k;
import p۰۶۰r2.d;

/* JADX INFO: loaded from: classes.dex */
public final class o extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۶۱۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۱۶۱۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۱۱۶۲۰k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(int i3, Object obj, boolean z3) {
        super(2);
        this.f۱۱۶۱۸i = i3;
        this.f۱۱۶۲۰k = obj;
        this.f۱۱۶۱۹j = z3;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x009f A[LOOP:0: B:26:0x006c->B:37:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d6 A[LOOP:2: B:40:0x00a5->B:51:0x00d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:61:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00d9 A[SYNTHETIC] */
    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        Object next;
        String str;
        g gVar;
        String str2;
        Object next2;
        String str3;
        String str4;
        int i3 = this.f۱۱۶۱۸i;
        CharSequence charSequence = (CharSequence) obj;
        int iIntValue = ((Number) obj2).intValue();
        switch (i3) {
            case 0:
                j.f(charSequence, "$this$$receiver");
                int iG = g.G(charSequence, (char[]) this.f۱۱۶۲۰k, iIntValue, this.f۱۱۶۱۹j);
                if (iG < 0) {
                    return null;
                }
                return new g(Integer.valueOf(iG), 1);
            default:
                j.f(charSequence, "$this$$receiver");
                List list = (List) this.f۱۱۶۲۰k;
                boolean z3 = this.f۱۱۶۱۹j;
                if (z3 || list.size() != 1) {
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                    boolean z4 = charSequence instanceof String;
                    int i4 = new d(iIntValue, charSequence.length(), 1).f۱۰۳۰۲i;
                    if (z4) {
                        if (iIntValue > i4) {
                            gVar = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        gVar = new g(Integer.valueOf(iIntValue), str3);
                                    } else if (iIntValue != i4) {
                                        iIntValue++;
                                    } else {
                                        gVar = null;
                                    }
                                } while (!n.q(0, iIntValue, str4.length(), str4, (String) charSequence, z3));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    gVar = new g(Integer.valueOf(iIntValue), str3);
                                } else if (iIntValue != i4) {
                                    iIntValue++;
                                } else {
                                    gVar = null;
                                }
                            }
                        }
                    } else if (iIntValue > i4) {
                        gVar = null;
                    } else {
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    gVar = new g(Integer.valueOf(iIntValue), str);
                                } else if (iIntValue != i4) {
                                    iIntValue++;
                                } else {
                                    gVar = null;
                                }
                            } while (!g.M(str2, 0, charSequence, iIntValue, str2.length(), z3));
                            str = (String) next;
                            if (str != null) {
                                gVar = new g(Integer.valueOf(iIntValue), str);
                            } else if (iIntValue != i4) {
                                iIntValue++;
                            } else {
                                gVar = null;
                            }
                        }
                    }
                } else {
                    int size = list.size();
                    if (size == 0) {
                        throw new NoSuchElementException("List is empty.");
                    }
                    if (size != 1) {
                        throw new IllegalArgumentException("List has more than one element.");
                    }
                    String str5 = (String) list.get(0);
                    int iF = g.F(charSequence, str5, iIntValue, false, 4);
                    if (iF < 0) {
                        gVar = null;
                    } else {
                        gVar = new g(Integer.valueOf(iF), str5);
                    }
                }
                if (gVar == null) {
                    return null;
                }
                return new g(gVar.f۶۷۶۱h, Integer.valueOf(((String) gVar.f۶۷۶۲i).length()));
        }
    }
}
