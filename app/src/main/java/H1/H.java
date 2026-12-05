package H1;

import android.util.Base64;
import com.youdidking.nightlineng.data.local.SubscriptionDao;
import com.youdidking.nightlineng.data.local.SubscriptionEntity;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import javax.crypto.Cipher;
import p۰۹۰z2.V;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f۳۰۵۰a = new H();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile SubscriptionDao f۳۰۵۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V f۳۰۵۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V f۳۰۵۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile String f۳۰۵۴e;

    static {
        V vC = p۰۹۰z2.H.c(Z1.w.f۶۸۷۷h);
        f۳۰۵۲c = vC;
        f۳۰۵۳d = vC;
    }

    public static String e() {
        Object objS;
        String rawPath;
        int iF;
        String str;
        String str2 = f۳۰۵۴e;
        if (str2 == null) {
            return null;
        }
        try {
            URI uri = new URI(str2);
            if (!p۰۷۱u2.n.p(uri.getScheme(), "https") || (rawPath = uri.getRawPath()) == null || (iF = p۰۷۱u2.g.F(rawPath, "/sub/", 0, false, 6)) < 0) {
                return null;
            }
            String strSubstring = rawPath.substring(iF + 5);
            p۰۴۵m2.j.e(strSubstring, "substring(...)");
            String strB0 = p۰۷۱u2.g.b0(strSubstring, '/');
            if (strB0.length() == 0) {
                return null;
            }
            if (uri.getPort() > 0) {
                str = ":" + uri.getPort();
            } else {
                str = "";
            }
            objS = uri.getScheme() + "://" + uri.getHost() + str + "/dns-query/" + strB0;
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        return (String) (objS instanceof Y1.i ? null : objS);
    }

    public static z i(SubscriptionEntity subscriptionEntity) {
        return new z(subscriptionEntity.getId(), subscriptionEntity.getName(), subscriptionEntity.isNightLinePanel(), subscriptionEntity.getLastUpdatedEpochMs(), subscriptionEntity.getInfoUploadBytes(), subscriptionEntity.getInfoDownloadBytes(), subscriptionEntity.getInfoTotalBytes(), subscriptionEntity.getInfoExpireEpochSeconds(), subscriptionEntity.getProfileTitle(), subscriptionEntity.getInactive());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(String str, String str2, c2.d dVar) throws Throwable {
        A a3;
        SubscriptionEntity subscriptionEntity;
        H h3;
        H h4;
        if (dVar instanceof A) {
            a3 = (A) dVar;
            int i3 = a3.f۳۰۱۹l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                a3.f۳۰۱۹l = i3 - Integer.MIN_VALUE;
            } else {
                a3 = new A(this, dVar);
            }
        } else {
            a3 = new A(this, dVar);
        }
        Object obj = a3.f۳۰۱۷j;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = a3.f۳۰۱۹l;
        if (i4 != 0) {
            if (i4 == 1) {
                subscriptionEntity = a3.f۳۰۱۶i;
                h3 = a3.f۳۰۱۵h;
                Y0.d.T(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                subscriptionEntity = a3.f۳۰۱۶i;
                h4 = a3.f۳۰۱۵h;
                Y0.d.T(obj);
            }
            h4.getClass();
            return i(subscriptionEntity);
        }
        Y0.d.T(obj);
        SubscriptionDao subscriptionDao = f۳۰۵۱b;
        if (subscriptionDao == null) {
            throw new IllegalStateException("SubscriptionStore.init() was not called".toString());
        }
        String string = UUID.randomUUID().toString();
        p۰۴۵m2.j.e(string, "toString(...)");
        p۰۴۵m2.j.f(str2, "plain");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, AbstractC۰۲۳۶a.b());
        byte[] iv = cipher.getIV();
        p۰۴۵m2.j.e(iv, "getIV(...)");
        byte[] bytes = str2.getBytes(p۰۷۱u2.a.f۱۱۶۰۰a);
        p۰۴۵m2.j.e(bytes, "getBytes(...)");
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        p۰۴۵m2.j.e(bArrDoFinal, "doFinal(...)");
        String strEncodeToString = Base64.encodeToString(Z1.m.j0(iv, bArrDoFinal), 2);
        p۰۴۵m2.j.e(strEncodeToString, "encodeToString(...)");
        SubscriptionEntity subscriptionEntity2 = new SubscriptionEntity(string, str, strEncodeToString, p۰۷۱u2.g.y(str2, "/sub/", false), null, null, null, null, null, null, null, false, 4064, null);
        a3.f۳۰۱۵h = this;
        a3.f۳۰۱۶i = subscriptionEntity2;
        a3.f۳۰۱۹l = 1;
        if (subscriptionDao.upsert(subscriptionEntity2, a3) == aVar) {
            return aVar;
        }
        subscriptionEntity = subscriptionEntity2;
        h3 = this;
        a3.f۳۰۱۵h = h3;
        a3.f۳۰۱۶i = subscriptionEntity;
        a3.f۳۰۱۹l = 2;
        if (h3.g(a3) == aVar) {
            return aVar;
        }
        h4 = h3;
        h4.getClass();
        return i(subscriptionEntity);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, c2.d dVar) throws Throwable {
        B b3;
        if (dVar instanceof B) {
            b3 = (B) dVar;
            int i3 = b3.f۳۰۲۲j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                b3.f۳۰۲۲j = i3 - Integer.MIN_VALUE;
            } else {
                b3 = new B(this, dVar);
            }
        } else {
            b3 = new B(this, dVar);
        }
        Object byId = b3.f۳۰۲۰h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = b3.f۳۰۲۲j;
        if (i4 == 0) {
            Y0.d.T(byId);
            SubscriptionDao subscriptionDao = f۳۰۵۱b;
            if (subscriptionDao == null) {
                return null;
            }
            b3.f۳۰۲۲j = 1;
            byId = subscriptionDao.getById(str, b3);
            if (byId == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(byId);
        }
        SubscriptionEntity subscriptionEntity = (SubscriptionEntity) byId;
        if (subscriptionEntity == null) {
            return null;
        }
        return AbstractC۰۲۳۶a.a(subscriptionEntity.getUrlEncrypted());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, c2.d dVar) throws Throwable {
        C c3;
        H h3;
        if (dVar instanceof C) {
            c3 = (C) dVar;
            int i3 = c3.f۳۰۲۶k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3.f۳۰۲۶k = i3 - Integer.MIN_VALUE;
            } else {
                c3 = new C(this, dVar);
            }
        } else {
            c3 = new C(this, dVar);
        }
        Object obj = c3.f۳۰۲۴i;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = c3.f۳۰۲۶k;
        if (i4 != 0) {
            if (i4 == 1) {
                h3 = c3.f۳۰۲۳h;
                Y0.d.T(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
            return Y1.n.f۶۷۷۲a;
        }
        Y0.d.T(obj);
        SubscriptionDao subscriptionDao = f۳۰۵۱b;
        if (subscriptionDao == null) {
            throw new IllegalStateException("SubscriptionStore.init() was not called".toString());
        }
        c3.f۳۰۲۳h = this;
        c3.f۳۰۲۶k = 1;
        if (subscriptionDao.deleteById(str, c3) == aVar) {
            return aVar;
        }
        h3 = this;
        c3.f۳۰۲۳h = null;
        c3.f۳۰۲۶k = 2;
        if (h3.g(c3) == aVar) {
            return aVar;
        }
        return Y1.n.f۶۷۷۲a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, c2.d dVar) throws Throwable {
        D d3;
        Object objS;
        if (dVar instanceof D) {
            d3 = (D) dVar;
            int i3 = d3.f۳۰۳۰k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                d3.f۳۰۳۰k = i3 - Integer.MIN_VALUE;
            } else {
                d3 = new D(this, dVar);
            }
        } else {
            d3 = new D(this, dVar);
        }
        Object allOnce = d3.f۳۰۲۸i;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = d3.f۳۰۳۰k;
        boolean z3 = true;
        if (i4 == 0) {
            Y0.d.T(allOnce);
            SubscriptionDao subscriptionDao = f۳۰۵۱b;
            if (subscriptionDao == null) {
                return Boolean.FALSE;
            }
            d3.f۳۰۲۷h = str;
            d3.f۳۰۳۰k = 1;
            allOnce = subscriptionDao.getAllOnce(d3);
            if (allOnce == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = d3.f۳۰۲۷h;
            Y0.d.T(allOnce);
        }
        Iterable iterable = (Iterable) allOnce;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z3 = false;
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                try {
                    objS = AbstractC۰۲۳۶a.a(((SubscriptionEntity) it.next()).getUrlEncrypted());
                } catch (Throwable th) {
                    objS = Y0.d.s(th);
                }
                if (objS instanceof Y1.i) {
                    objS = null;
                }
                if (p۰۴۵m2.j.a(objS, str)) {
                }
            }
            z3 = false;
        }
        return Boolean.valueOf(z3);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x010a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object f(String str, long j3, String str2, Long l3, Long l4, Long l5, Long l6, String str3, boolean z3, c2.d dVar) throws Throwable {
        E e3;
        String etag;
        Long l7;
        Long l8;
        Long l9;
        Long l10;
        boolean z4;
        H h3;
        SubscriptionDao subscriptionDao;
        String str4;
        long j4;
        H h4;
        if (dVar instanceof E) {
            e3 = (E) dVar;
            int i3 = e3.f۳۰۴۳t;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                e3.f۳۰۴۳t = i3 - Integer.MIN_VALUE;
            } else {
                e3 = new E(this, dVar);
            }
        } else {
            e3 = new E(this, dVar);
        }
        Object obj = e3.f۳۰۴۱r;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = e3.f۳۰۴۳t;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        if (i4 != 0) {
            if (i4 == 1) {
                boolean z5 = e3.f۳۰۴۰q;
                j4 = e3.f۳۰۳۹p;
                subscriptionDao = e3.f۳۰۳۸o;
                str4 = e3.f۳۰۳۷n;
                Long l11 = e3.f۳۰۳۶m;
                Long l12 = e3.f۳۰۳۵l;
                Long l13 = e3.f۳۰۳۴k;
                Long l14 = e3.f۳۰۳۳j;
                String str5 = e3.f۳۰۳۲i;
                h3 = e3.f۳۰۳۱h;
                Y0.d.T(obj);
                z4 = z5;
                l7 = l14;
                etag = str5;
                l10 = l11;
                l9 = l12;
                l8 = l13;
            } else if (i4 == 2) {
                H h5 = e3.f۳۰۳۱h;
                Y0.d.T(obj);
                h3 = h5;
                h4 = null;
                e3.f۳۰۳۱h = h4;
                e3.f۳۰۴۳t = 3;
                if (h3.g(e3) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
            return nVar;
        }
        Y0.d.T(obj);
        SubscriptionDao subscriptionDao2 = f۳۰۵۱b;
        if (subscriptionDao2 == null) {
            throw new IllegalStateException("SubscriptionStore.init() was not called".toString());
        }
        e3.f۳۰۳۱h = this;
        etag = str2;
        e3.f۳۰۳۲i = etag;
        e3.f۳۰۳۳j = l3;
        e3.f۳۰۳۴k = l4;
        e3.f۳۰۳۵l = l5;
        e3.f۳۰۳۶m = l6;
        e3.f۳۰۳۷n = str3;
        e3.f۳۰۳۸o = subscriptionDao2;
        e3.f۳۰۳۹p = j3;
        e3.f۳۰۴۰q = z3;
        e3.f۳۰۴۳t = 1;
        Object byId = subscriptionDao2.getById(str, e3);
        if (byId == aVar) {
            return aVar;
        }
        l7 = l3;
        l8 = l4;
        l9 = l5;
        l10 = l6;
        z4 = z3;
        h3 = this;
        subscriptionDao = subscriptionDao2;
        obj = byId;
        str4 = str3;
        j4 = j3;
        SubscriptionEntity subscriptionEntity = (SubscriptionEntity) obj;
        if (subscriptionEntity == null) {
            return nVar;
        }
        Long l15 = new Long(j4);
        if (etag == null) {
            etag = subscriptionEntity.getEtag();
        }
        SubscriptionEntity subscriptionEntityCopy = subscriptionEntity.copy((15 & 1) != 0 ? subscriptionEntity.id : null, (15 & 2) != 0 ? subscriptionEntity.name : null, (15 & 4) != 0 ? subscriptionEntity.urlEncrypted : null, (15 & 8) != 0 ? subscriptionEntity.isNightLinePanel : false, (15 & 16) != 0 ? subscriptionEntity.lastUpdatedEpochMs : l15, (15 & 32) != 0 ? subscriptionEntity.etag : etag, (15 & 64) != 0 ? subscriptionEntity.infoUploadBytes : l7, (15 & 128) != 0 ? subscriptionEntity.infoDownloadBytes : l8, (15 & 256) != 0 ? subscriptionEntity.infoTotalBytes : l9, (15 & 512) != 0 ? subscriptionEntity.infoExpireEpochSeconds : l10, (15 & 1024) != 0 ? subscriptionEntity.profileTitle : str4 == null ? subscriptionEntity.getProfileTitle() : str4, (15 & 2048) != 0 ? subscriptionEntity.inactive : z4);
        e3.f۳۰۳۱h = h3;
        h4 = null;
        e3.f۳۰۳۲i = null;
        e3.f۳۰۳۳j = null;
        e3.f۳۰۳۴k = null;
        e3.f۳۰۳۵l = null;
        e3.f۳۰۳۶m = null;
        e3.f۳۰۳۷n = null;
        e3.f۳۰۳۸o = null;
        e3.f۳۰۴۳t = 2;
        if (subscriptionDao.upsert(subscriptionEntityCopy, e3) == aVar) {
            return aVar;
        }
        e3.f۳۰۳۱h = h4;
        e3.f۳۰۴۳t = 3;
        if (h3.g(e3) == aVar) {
            return aVar;
        }
        return nVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x0060 A[LOOP:0: B:24:0x005a->B:26:0x0060, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(c2.d dVar) throws Throwable {
        F f3;
        List list;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        Object next;
        SubscriptionEntity subscriptionEntity;
        Object objS;
        if (dVar instanceof F) {
            f3 = (F) dVar;
            int i3 = f3.f۳۰۴۶j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                f3.f۳۰۴۶j = i3 - Integer.MIN_VALUE;
            } else {
                f3 = new F(this, dVar);
            }
        } else {
            f3 = new F(this, dVar);
        }
        Object allOnce = f3.f۳۰۴۴h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = f3.f۳۰۴۶j;
        String str = null;
        if (i4 == 0) {
            Y0.d.T(allOnce);
            SubscriptionDao subscriptionDao = f۳۰۵۱b;
            if (subscriptionDao != null) {
                f3.getClass();
                f3.f۳۰۴۶j = 1;
                allOnce = subscriptionDao.getAllOnce(f3);
                if (allOnce == aVar) {
                    return aVar;
                }
            } else {
                list = null;
            }
            if (list == null) {
                list = Z1.w.f۶۸۷۷h;
            }
            V v3 = f۳۰۵۲c;
            arrayList = new ArrayList(Z1.p.W(list));
            it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(i((SubscriptionEntity) it.next()));
            }
            v3.getClass();
            v3.l(null, arrayList);
            it2 = list.iterator();
            do {
                if (it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((SubscriptionEntity) next).isNightLinePanel());
            subscriptionEntity = (SubscriptionEntity) next;
            if (subscriptionEntity != null) {
                try {
                    objS = AbstractC۰۲۳۶a.a(subscriptionEntity.getUrlEncrypted());
                } catch (Throwable th) {
                    objS = Y0.d.s(th);
                }
                str = (String) (objS instanceof Y1.i ? null : objS);
            }
            f۳۰۵۴e = str;
            return Y1.n.f۶۷۷۲a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Y0.d.T(allOnce);
        list = (List) allOnce;
        if (list == null) {
            list = Z1.w.f۶۸۷۷h;
        }
        V v4 = f۳۰۵۲c;
        arrayList = new ArrayList(Z1.p.W(list));
        it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(i((SubscriptionEntity) it.next()));
        }
        v4.getClass();
        v4.l(null, arrayList);
        it2 = list.iterator();
        do {
            if (it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((SubscriptionEntity) next).isNightLinePanel());
        subscriptionEntity = (SubscriptionEntity) next;
        if (subscriptionEntity != null) {
            objS = AbstractC۰۲۳۶a.a(subscriptionEntity.getUrlEncrypted());
            str = (String) (objS instanceof Y1.i ? null : objS);
        }
        f۳۰۵۴e = str;
        return Y1.n.f۶۷۷۲a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, c2.d dVar) throws Throwable {
        G g3;
        if (dVar instanceof G) {
            g3 = (G) dVar;
            int i3 = g3.f۳۰۴۹j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                g3.f۳۰۴۹j = i3 - Integer.MIN_VALUE;
            } else {
                g3 = new G(this, dVar);
            }
        } else {
            g3 = new G(this, dVar);
        }
        Object byId = g3.f۳۰۴۷h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = g3.f۳۰۴۹j;
        if (i4 == 0) {
            Y0.d.T(byId);
            SubscriptionDao subscriptionDao = f۳۰۵۱b;
            if (subscriptionDao != null) {
                g3.f۳۰۴۹j = 1;
                byId = subscriptionDao.getById(str, g3);
                if (byId == aVar) {
                    return aVar;
                }
            }
            return null;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Y0.d.T(byId);
        SubscriptionEntity subscriptionEntity = (SubscriptionEntity) byId;
        if (subscriptionEntity != null) {
            return subscriptionEntity.getEtag();
        }
        return null;
    }
}
