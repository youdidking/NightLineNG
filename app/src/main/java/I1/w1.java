package I1;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class w1 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۳۹۶۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۳۹۶۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f۳۹۶۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۳۹۶۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ H1.z f۳۹۶۶l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(H1.z zVar, c2.d dVar) {
        super(2, dVar);
        this.f۳۹۶۶l = zVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new w1(this.f۳۹۶۶l, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((w1) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x0130 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x02c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0098 A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TryCatch #2 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:10:0x0020, B:86:0x0296, B:18:0x0033, B:90:0x030f, B:19:0x0038, B:47:0x0114, B:49:0x0120, B:62:0x0153, B:52:0x012b, B:53:0x0130, B:55:0x0136, B:57:0x0146, B:60:0x014b, B:61:0x0152, B:22:0x0046, B:37:0x0090, B:38:0x0092, B:40:0x0098, B:41:0x00b2, B:44:0x00c8, B:64:0x0179, B:65:0x018b, B:67:0x0191, B:68:0x01ff, B:70:0x0205, B:87:0x02c0, B:73:0x020d, B:74:0x0211, B:76:0x0217, B:78:0x022e, B:80:0x0238, B:83:0x0246, B:92:0x0322, B:93:0x0329, B:23:0x004c, B:29:0x0062, B:31:0x0066, B:34:0x007d, B:94:0x032a, B:95:0x0331, B:26:0x0055), top: B:103:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c8 A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TRY_ENTER, TryCatch #2 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:10:0x0020, B:86:0x0296, B:18:0x0033, B:90:0x030f, B:19:0x0038, B:47:0x0114, B:49:0x0120, B:62:0x0153, B:52:0x012b, B:53:0x0130, B:55:0x0136, B:57:0x0146, B:60:0x014b, B:61:0x0152, B:22:0x0046, B:37:0x0090, B:38:0x0092, B:40:0x0098, B:41:0x00b2, B:44:0x00c8, B:64:0x0179, B:65:0x018b, B:67:0x0191, B:68:0x01ff, B:70:0x0205, B:87:0x02c0, B:73:0x020d, B:74:0x0211, B:76:0x0217, B:78:0x022e, B:80:0x0238, B:83:0x0246, B:92:0x0322, B:93:0x0329, B:23:0x004c, B:29:0x0062, B:31:0x0066, B:34:0x007d, B:94:0x032a, B:95:0x0331, B:26:0x0055), top: B:103:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0113 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0120 A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TryCatch #2 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:10:0x0020, B:86:0x0296, B:18:0x0033, B:90:0x030f, B:19:0x0038, B:47:0x0114, B:49:0x0120, B:62:0x0153, B:52:0x012b, B:53:0x0130, B:55:0x0136, B:57:0x0146, B:60:0x014b, B:61:0x0152, B:22:0x0046, B:37:0x0090, B:38:0x0092, B:40:0x0098, B:41:0x00b2, B:44:0x00c8, B:64:0x0179, B:65:0x018b, B:67:0x0191, B:68:0x01ff, B:70:0x0205, B:87:0x02c0, B:73:0x020d, B:74:0x0211, B:76:0x0217, B:78:0x022e, B:80:0x0238, B:83:0x0246, B:92:0x0322, B:93:0x0329, B:23:0x004c, B:29:0x0062, B:31:0x0066, B:34:0x007d, B:94:0x032a, B:95:0x0331, B:26:0x0055), top: B:103:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x012b A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TryCatch #2 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:10:0x0020, B:86:0x0296, B:18:0x0033, B:90:0x030f, B:19:0x0038, B:47:0x0114, B:49:0x0120, B:62:0x0153, B:52:0x012b, B:53:0x0130, B:55:0x0136, B:57:0x0146, B:60:0x014b, B:61:0x0152, B:22:0x0046, B:37:0x0090, B:38:0x0092, B:40:0x0098, B:41:0x00b2, B:44:0x00c8, B:64:0x0179, B:65:0x018b, B:67:0x0191, B:68:0x01ff, B:70:0x0205, B:87:0x02c0, B:73:0x020d, B:74:0x0211, B:76:0x0217, B:78:0x022e, B:80:0x0238, B:83:0x0246, B:92:0x0322, B:93:0x0329, B:23:0x004c, B:29:0x0062, B:31:0x0066, B:34:0x007d, B:94:0x032a, B:95:0x0331, B:26:0x0055), top: B:103:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0136 A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TryCatch #2 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:10:0x0020, B:86:0x0296, B:18:0x0033, B:90:0x030f, B:19:0x0038, B:47:0x0114, B:49:0x0120, B:62:0x0153, B:52:0x012b, B:53:0x0130, B:55:0x0136, B:57:0x0146, B:60:0x014b, B:61:0x0152, B:22:0x0046, B:37:0x0090, B:38:0x0092, B:40:0x0098, B:41:0x00b2, B:44:0x00c8, B:64:0x0179, B:65:0x018b, B:67:0x0191, B:68:0x01ff, B:70:0x0205, B:87:0x02c0, B:73:0x020d, B:74:0x0211, B:76:0x0217, B:78:0x022e, B:80:0x0238, B:83:0x0246, B:92:0x0322, B:93:0x0329, B:23:0x004c, B:29:0x0062, B:31:0x0066, B:34:0x007d, B:94:0x032a, B:95:0x0331, B:26:0x0055), top: B:103:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0179 A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TryCatch #2 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:10:0x0020, B:86:0x0296, B:18:0x0033, B:90:0x030f, B:19:0x0038, B:47:0x0114, B:49:0x0120, B:62:0x0153, B:52:0x012b, B:53:0x0130, B:55:0x0136, B:57:0x0146, B:60:0x014b, B:61:0x0152, B:22:0x0046, B:37:0x0090, B:38:0x0092, B:40:0x0098, B:41:0x00b2, B:44:0x00c8, B:64:0x0179, B:65:0x018b, B:67:0x0191, B:68:0x01ff, B:70:0x0205, B:87:0x02c0, B:73:0x020d, B:74:0x0211, B:76:0x0217, B:78:0x022e, B:80:0x0238, B:83:0x0246, B:92:0x0322, B:93:0x0329, B:23:0x004c, B:29:0x0062, B:31:0x0066, B:34:0x007d, B:94:0x032a, B:95:0x0331, B:26:0x0055), top: B:103:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0191 A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, LOOP:1: B:65:0x018b->B:67:0x0191, LOOP_END, TryCatch #2 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:10:0x0020, B:86:0x0296, B:18:0x0033, B:90:0x030f, B:19:0x0038, B:47:0x0114, B:49:0x0120, B:62:0x0153, B:52:0x012b, B:53:0x0130, B:55:0x0136, B:57:0x0146, B:60:0x014b, B:61:0x0152, B:22:0x0046, B:37:0x0090, B:38:0x0092, B:40:0x0098, B:41:0x00b2, B:44:0x00c8, B:64:0x0179, B:65:0x018b, B:67:0x0191, B:68:0x01ff, B:70:0x0205, B:87:0x02c0, B:73:0x020d, B:74:0x0211, B:76:0x0217, B:78:0x022e, B:80:0x0238, B:83:0x0246, B:92:0x0322, B:93:0x0329, B:23:0x004c, B:29:0x0062, B:31:0x0066, B:34:0x007d, B:94:0x032a, B:95:0x0331, B:26:0x0055), top: B:103:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0205 A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TryCatch #2 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:10:0x0020, B:86:0x0296, B:18:0x0033, B:90:0x030f, B:19:0x0038, B:47:0x0114, B:49:0x0120, B:62:0x0153, B:52:0x012b, B:53:0x0130, B:55:0x0136, B:57:0x0146, B:60:0x014b, B:61:0x0152, B:22:0x0046, B:37:0x0090, B:38:0x0092, B:40:0x0098, B:41:0x00b2, B:44:0x00c8, B:64:0x0179, B:65:0x018b, B:67:0x0191, B:68:0x01ff, B:70:0x0205, B:87:0x02c0, B:73:0x020d, B:74:0x0211, B:76:0x0217, B:78:0x022e, B:80:0x0238, B:83:0x0246, B:92:0x0322, B:93:0x0329, B:23:0x004c, B:29:0x0062, B:31:0x0066, B:34:0x007d, B:94:0x032a, B:95:0x0331, B:26:0x0055), top: B:103:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x020b  */
    /* JADX WARN: Code duplicated, block: B:73:0x020d A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TryCatch #2 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:10:0x0020, B:86:0x0296, B:18:0x0033, B:90:0x030f, B:19:0x0038, B:47:0x0114, B:49:0x0120, B:62:0x0153, B:52:0x012b, B:53:0x0130, B:55:0x0136, B:57:0x0146, B:60:0x014b, B:61:0x0152, B:22:0x0046, B:37:0x0090, B:38:0x0092, B:40:0x0098, B:41:0x00b2, B:44:0x00c8, B:64:0x0179, B:65:0x018b, B:67:0x0191, B:68:0x01ff, B:70:0x0205, B:87:0x02c0, B:73:0x020d, B:74:0x0211, B:76:0x0217, B:78:0x022e, B:80:0x0238, B:83:0x0246, B:92:0x0322, B:93:0x0329, B:23:0x004c, B:29:0x0062, B:31:0x0066, B:34:0x007d, B:94:0x032a, B:95:0x0331, B:26:0x0055), top: B:103:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0217 A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TryCatch #2 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:10:0x0020, B:86:0x0296, B:18:0x0033, B:90:0x030f, B:19:0x0038, B:47:0x0114, B:49:0x0120, B:62:0x0153, B:52:0x012b, B:53:0x0130, B:55:0x0136, B:57:0x0146, B:60:0x014b, B:61:0x0152, B:22:0x0046, B:37:0x0090, B:38:0x0092, B:40:0x0098, B:41:0x00b2, B:44:0x00c8, B:64:0x0179, B:65:0x018b, B:67:0x0191, B:68:0x01ff, B:70:0x0205, B:87:0x02c0, B:73:0x020d, B:74:0x0211, B:76:0x0217, B:78:0x022e, B:80:0x0238, B:83:0x0246, B:92:0x0322, B:93:0x0329, B:23:0x004c, B:29:0x0062, B:31:0x0066, B:34:0x007d, B:94:0x032a, B:95:0x0331, B:26:0x0055), top: B:103:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0295 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x030e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x0322 A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TryCatch #2 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:10:0x0020, B:86:0x0296, B:18:0x0033, B:90:0x030f, B:19:0x0038, B:47:0x0114, B:49:0x0120, B:62:0x0153, B:52:0x012b, B:53:0x0130, B:55:0x0136, B:57:0x0146, B:60:0x014b, B:61:0x0152, B:22:0x0046, B:37:0x0090, B:38:0x0092, B:40:0x0098, B:41:0x00b2, B:44:0x00c8, B:64:0x0179, B:65:0x018b, B:67:0x0191, B:68:0x01ff, B:70:0x0205, B:87:0x02c0, B:73:0x020d, B:74:0x0211, B:76:0x0217, B:78:0x022e, B:80:0x0238, B:83:0x0246, B:92:0x0322, B:93:0x0329, B:23:0x004c, B:29:0x0062, B:31:0x0066, B:34:0x007d, B:94:0x032a, B:95:0x0331, B:26:0x0055), top: B:103:0x0010 }] */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        Object objB;
        String strB;
        int i3;
        x1 x1Var;
        Object objH;
        String str;
        H2.e eVarA;
        long jCurrentTimeMillis;
        String str2;
        Map map;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        C۰۲۹۰m1 r5;
        Iterator it3;
        H1.H h3;
        String str3;
        String str4;
        Long l3;
        Long l4;
        Long l5;
        Long l6;
        String str5;
        List list;
        H1.H h4;
        String str6;
        String str7;
        Long l7;
        Long l8;
        Long l9;
        Long l10;
        String str8;
        H1.H h5;
        String str9;
        String str10;
        Long l11;
        Long l12;
        Long l13;
        Long l14;
        String str11;
        boolean z3;
        H1.z zVar;
        Iterable iterable;
        Iterator it4;
        int i4;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i5 = this.f۳۹۶۵k;
        H1.z zVar2 = this.f۳۹۶۶l;
        try {
            if (i5 == 0) {
                Y0.d.T(obj);
                H1.H h6 = H1.H.f۳۰۵۰a;
                String str12 = zVar2.f۳۳۰۳a;
                this.f۳۹۶۵k = 1;
                objB = h6.b(str12, this);
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            if (i5 == 4) {
                                Y0.d.T(obj);
                                L.f۳۵۲۶a.b("SUB", "Subscription is inactive (dead node returned)");
                                return new Y1.j(new Integer(0));
                            }
                            if (i5 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            list = (List) this.f۳۹۶۳i;
                            Y0.d.T(obj);
                            L.f۳۵۲۶a.b("SUB", "Subscription updated: " + list.size() + " servers imported");
                            objS = new Integer(list.size());
                            return new Y1.j(objS);
                        }
                        Y0.d.T(obj);
                        zVar = zVar2;
                        iterable = (Iterable) E.f۳۴۳۷c.getValue();
                        if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                            it4 = iterable.iterator();
                            i4 = 0;
                            while (it4.hasNext()) {
                                if (!p۰۴۵m2.j.a(((C۰۲۹۰m1) it4.next()).f۳۸۳۵x0, zVar.f۳۳۰۳a) && (i4 = i4 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                            }
                        } else {
                            i4 = 0;
                        }
                        L.f۳۵۲۶a.b("SUB", "Subscription unchanged (304): " + i4 + " servers kept");
                        return new Y1.j(new Integer(i4));
                    }
                    i3 = this.f۳۹۶۲h;
                    strB = this.f۳۹۶۴j;
                    x1Var = (x1) this.f۳۹۶۳i;
                    Y0.d.T(obj);
                    objH = obj;
                    str = (String) objH;
                    eVarA = x1.a(x1Var, strB, str);
                    if (i3 != 0) {
                        Set set = C۰۳۰۰q.f۳۸۸۶a;
                        String str13 = zVar2.f۳۳۰۴b;
                        p۰۴۵m2.j.f(str13, "name");
                        H1.m.e(new C۰۲۹۴o(2, "", str13));
                        L.f۳۵۲۶a.b("SUB", "Automatic mode: panel subscription fetched with the panel's automatic profile (profile=auto)");
                    }
                    jCurrentTimeMillis = System.currentTimeMillis();
                    str2 = (String) eVarA.f۳۳۳۴i;
                    map = (Map) eVarA.f۳۳۳۶k;
                    if (str2 == null) {
                        h5 = H1.H.f۳۰۵۰a;
                        str9 = zVar2.f۳۳۰۳a;
                        str10 = (String) eVarA.f۳۳۳۵j;
                        l11 = (Long) map.get("upload");
                        l12 = (Long) map.get("download");
                        l13 = (Long) map.get("total");
                        l14 = (Long) map.get("expire");
                        str11 = (String) eVarA.f۳۳۳۷l;
                        z3 = zVar2.f۳۳۱۲j;
                        this.f۳۹۶۳i = null;
                        this.f۳۹۶۴j = null;
                        this.f۳۹۶۵k = 3;
                        zVar = zVar2;
                        if (h5.f(str9, jCurrentTimeMillis, str10, l11, l12, l13, l14, str11, z3, this) == aVar) {
                            return aVar;
                        }
                        iterable = (Iterable) E.f۳۴۳۷c.getValue();
                        if (iterable instanceof Collection) {
                            it4 = iterable.iterator();
                            i4 = 0;
                            while (it4.hasNext()) {
                                if (!p۰۴۵m2.j.a(((C۰۲۹۰m1) it4.next()).f۳۸۳۵x0, zVar.f۳۳۰۳a)) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                            }
                        } else {
                            it4 = iterable.iterator();
                            i4 = 0;
                            while (it4.hasNext()) {
                                if (!p۰۴۵m2.j.a(((C۰۲۹۰m1) it4.next()).f۳۸۳۵x0, zVar.f۳۳۰۳a)) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                            }
                        }
                        L.f۳۵۲۶a.b("SUB", "Subscription unchanged (304): " + i4 + " servers kept");
                        return new Y1.j(new Integer(i4));
                    }
                    List listA0 = C1.a0(str2);
                    arrayList = new ArrayList(Z1.p.W(listA0));
                    it = listA0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(C۰۲۹۰m1.a((C۰۲۹۰m1) it.next(), null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, zVar2.f۳۳۰۳a, -1, -1, 2047));
                    }
                    if (!arrayList.isEmpty()) {
                        throw new IOException("Subscription update failed (no servers found in the response)");
                    }
                    if (arrayList.isEmpty()) {
                        it2 = arrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                r5 = (C۰۲۹۰m1) it2.next();
                                p۰۴۵m2.j.f(r5, "config");
                                it3 = it2;
                                if (p۰۴۵m2.j.a(r5.f۳۷۹۳c, "VLESS") || !p۰۴۵m2.j.a(r5.f۳۷۹۹f, "00000000-0000-0000-0000-000000000000") || !p۰۴۵m2.j.a(r5.f۳۷۹۵d, "127.0.0.1")) {
                                    p۰۴۱l2.c cVar = E.f۳۴۳۵a;
                                    E.j(zVar2.f۳۳۰۳a, arrayList);
                                    h3 = H1.H.f۳۰۵۰a;
                                    str3 = zVar2.f۳۳۰۳a;
                                    str4 = (String) eVarA.f۳۳۳۵j;
                                    l3 = (Long) map.get("upload");
                                    l4 = (Long) map.get("download");
                                    l5 = (Long) map.get("total");
                                    l6 = (Long) map.get("expire");
                                    str5 = (String) eVarA.f۳۳۳۷l;
                                    this.f۳۹۶۳i = arrayList;
                                    this.f۳۹۶۴j = null;
                                    this.f۳۹۶۵k = 5;
                                    list = arrayList;
                                    if (h3.f(str3, jCurrentTimeMillis, str4, l3, l4, l5, l6, str5, false, this) == aVar) {
                                        return aVar;
                                    }
                                    L.f۳۵۲۶a.b("SUB", "Subscription updated: " + list.size() + " servers imported");
                                    objS = new Integer(list.size());
                                    return new Y1.j(objS);
                                }
                                it2 = it3;
                            }
                        }
                    }
                    p۰۴۱l2.c cVar2 = E.f۳۴۳۵a;
                    E.j(zVar2.f۳۳۰۳a, Z1.w.f۶۸۷۷h);
                    h4 = H1.H.f۳۰۵۰a;
                    str6 = zVar2.f۳۳۰۳a;
                    str7 = (String) eVarA.f۳۳۳۵j;
                    l7 = (Long) map.get("upload");
                    l8 = (Long) map.get("download");
                    l9 = (Long) map.get("total");
                    l10 = (Long) map.get("expire");
                    str8 = (String) eVarA.f۳۳۳۷l;
                    this.f۳۹۶۳i = null;
                    this.f۳۹۶۴j = null;
                    this.f۳۹۶۵k = 4;
                    if (h4.f(str6, jCurrentTimeMillis, str7, l7, l8, l9, l10, str8, true, this) == aVar) {
                        return aVar;
                    }
                    L.f۳۵۲۶a.b("SUB", "Subscription is inactive (dead node returned)");
                    return new Y1.j(new Integer(0));
                }
                Y0.d.T(obj);
                objB = obj;
            }
            String str14 = (String) objB;
            if (str14 == null) {
                throw new IOException("Subscription address unavailable");
            }
            Set set2 = C۰۳۰۰q.f۳۸۸۶a;
            strB = C۰۳۰۰q.b(str14, zVar2.f۳۳۰۵c, H1.m.a());
            i3 = !p۰۴۵m2.j.a(strB, str14) ? 1 : 0;
            x1Var = x1.f۳۹۷۰a;
            if (i3 != 0) {
                str = null;
            } else {
                H1.H h7 = H1.H.f۳۰۵۰a;
                String str15 = zVar2.f۳۳۰۳a;
                this.f۳۹۶۳i = x1Var;
                this.f۳۹۶۴j = strB;
                this.f۳۹۶۲h = i3;
                this.f۳۹۶۵k = 2;
                objH = h7.h(str15, this);
                if (objH == aVar) {
                    return aVar;
                }
                str = (String) objH;
            }
            eVarA = x1.a(x1Var, strB, str);
            if (i3 != 0) {
                Set set3 = C۰۳۰۰q.f۳۸۸۶a;
                String str16 = zVar2.f۳۳۰۴b;
                p۰۴۵m2.j.f(str16, "name");
                H1.m.e(new C۰۲۹۴o(2, "", str16));
                L.f۳۵۲۶a.b("SUB", "Automatic mode: panel subscription fetched with the panel's automatic profile (profile=auto)");
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            str2 = (String) eVarA.f۳۳۳۴i;
            map = (Map) eVarA.f۳۳۳۶k;
            if (str2 == null) {
                h5 = H1.H.f۳۰۵۰a;
                str9 = zVar2.f۳۳۰۳a;
                str10 = (String) eVarA.f۳۳۳۵j;
                l11 = (Long) map.get("upload");
                l12 = (Long) map.get("download");
                l13 = (Long) map.get("total");
                l14 = (Long) map.get("expire");
                str11 = (String) eVarA.f۳۳۳۷l;
                z3 = zVar2.f۳۳۱۲j;
                this.f۳۹۶۳i = null;
                this.f۳۹۶۴j = null;
                this.f۳۹۶۵k = 3;
                zVar = zVar2;
                if (h5.f(str9, jCurrentTimeMillis, str10, l11, l12, l13, l14, str11, z3, this) == aVar) {
                    return aVar;
                }
                iterable = (Iterable) E.f۳۴۳۷c.getValue();
                if (iterable instanceof Collection) {
                    it4 = iterable.iterator();
                    i4 = 0;
                    while (it4.hasNext()) {
                        if (!p۰۴۵m2.j.a(((C۰۲۹۰m1) it4.next()).f۳۸۳۵x0, zVar.f۳۳۰۳a)) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                } else {
                    it4 = iterable.iterator();
                    i4 = 0;
                    while (it4.hasNext()) {
                        if (!p۰۴۵m2.j.a(((C۰۲۹۰m1) it4.next()).f۳۸۳۵x0, zVar.f۳۳۰۳a)) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                L.f۳۵۲۶a.b("SUB", "Subscription unchanged (304): " + i4 + " servers kept");
                return new Y1.j(new Integer(i4));
            }
            List listA1 = C1.a0(str2);
            arrayList = new ArrayList(Z1.p.W(listA1));
            it = listA1.iterator();
            while (it.hasNext()) {
                arrayList.add(C۰۲۹۰m1.a((C۰۲۹۰m1) it.next(), null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, zVar2.f۳۳۰۳a, -1, -1, 2047));
            }
            if (!arrayList.isEmpty()) {
                throw new IOException("Subscription update failed (no servers found in the response)");
            }
            if (arrayList.isEmpty()) {
                it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        r5 = (C۰۲۹۰m1) it2.next();
                        p۰۴۵m2.j.f(r5, "config");
                        it3 = it2;
                        if (p۰۴۵m2.j.a(r5.f۳۷۹۳c, "VLESS")) {
                        }
                        p۰۴۱l2.c cVar3 = E.f۳۴۳۵a;
                        E.j(zVar2.f۳۳۰۳a, arrayList);
                        h3 = H1.H.f۳۰۵۰a;
                        str3 = zVar2.f۳۳۰۳a;
                        str4 = (String) eVarA.f۳۳۳۵j;
                        l3 = (Long) map.get("upload");
                        l4 = (Long) map.get("download");
                        l5 = (Long) map.get("total");
                        l6 = (Long) map.get("expire");
                        str5 = (String) eVarA.f۳۳۳۷l;
                        this.f۳۹۶۳i = arrayList;
                        this.f۳۹۶۴j = null;
                        this.f۳۹۶۵k = 5;
                        list = arrayList;
                        if (h3.f(str3, jCurrentTimeMillis, str4, l3, l4, l5, l6, str5, false, this) == aVar) {
                            return aVar;
                        }
                        L.f۳۵۲۶a.b("SUB", "Subscription updated: " + list.size() + " servers imported");
                        objS = new Integer(list.size());
                        return new Y1.j(objS);
                    }
                    it2 = it3;
                }
            }
            p۰۴۱l2.c cVar4 = E.f۳۴۳۵a;
            E.j(zVar2.f۳۳۰۳a, Z1.w.f۶۸۷۷h);
            h4 = H1.H.f۳۰۵۰a;
            str6 = zVar2.f۳۳۰۳a;
            str7 = (String) eVarA.f۳۳۳۵j;
            l7 = (Long) map.get("upload");
            l8 = (Long) map.get("download");
            l9 = (Long) map.get("total");
            l10 = (Long) map.get("expire");
            str8 = (String) eVarA.f۳۳۳۷l;
            this.f۳۹۶۳i = null;
            this.f۳۹۶۴j = null;
            this.f۳۹۶۵k = 4;
            if (h4.f(str6, jCurrentTimeMillis, str7, l7, l8, l9, l10, str8, true, this) == aVar) {
                return aVar;
            }
            L.f۳۵۲۶a.b("SUB", "Subscription is inactive (dead node returned)");
            return new Y1.j(new Integer(0));
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e4) {
            String message = e4.getMessage();
            if (message == null) {
                message = "Subscription update failed";
            }
            objS = Y0.d.s(new IOException(message, e4));
        }
    }
}
