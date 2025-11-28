package com.example.obfuskator;

import java.util.*;
import java.util.function.*;

// Заглушки для отсутствующих классов
class eq {
    private String value;

    public eq(String value) { this.value = value; }
    public static eq eh(char c) { return new eq(String.valueOf(c)); }
    public int ew() { return value != null ? value.length() : 0; }
    public eq dh(String... params) { return this; }
    public eq en(String param, eq item) { return this; }
    public String du() { return value != null ? value : ""; }
    public static eq valueOf(String s) { return new eq(s); }
    public String toString() { return value != null ? value : ""; }
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        eq other = (eq) obj;
        return Objects.equals(value, other.value);
    }
    public int hashCode() { return Objects.hashCode(value); }
}

class fq<T> extends ArrayList<T> {
    public void fw(Comparator<T> comparator) { this.sort(comparator); }
    public int fp() { return this.size(); }
    public T gh(int index) { return this.get(index); }
    public void gd(T item) { this.add(item); }
}

class ga<T> extends HashSet<T> {
    public void gd(T item) { this.add(item); }
    public void dn(Collection<T> collection) { this.addAll(collection); }
}

class gf<K, V> extends HashMap<K, V> {
    public boolean dg(K key) { return this.containsKey(key); }
    public V gh(K key) { return this.get(key); }
    public void ge(K key, V value) { this.put(key, value); }
    public Set<K> fb() { return this.keySet(); }
}

class fx {
    private eq data;
    private String context;

    public fx(eq data) { this.data = data; }
    public fx(String context, eq data) { this.context = context; this.data = data; }
    public boolean de() { return data != null; }
    public fx[] dq(BiFunction<eq, fr, fr> func) {
        return new fx[]{this};
    }
    public String ey() { return "default"; }
    public String cx() { return context != null ? context : "default"; }
    public String eb() { return data != null ? data.toString() : "null"; }
    public boolean ez(fx other) { return Objects.equals(this.data, other.data); }
    public void fa() { /* do nothing */ }
}

class fr {
    public fr dr(String param) { return this; }
}

class fe {
    public static eq dj(String param) { return new eq("default"); }
    public static void fi(String key, String value) { /* do nothing */ }
}

class el {
    public static final el ec = new el();
    public static final el ex = new el();
    public static final el do_el = new el(); // renamed from 'do'

    public static el ec(String param) { return new el(); }
    public static el ec(String param1, el param2) { return new el(); }

    public dz ei(eq data) { return new dz(data); }
}

class dz {
    private eq data;
    private int position = 0;
    private List<eq> items = Arrays.asList(new eq("item1"), new eq("item2"));

    public dz(eq data) { this.data = data; }
    public boolean fv() { return position < items.size(); }
    public eq fl() {
        if (position < items.size()) {
            return items.get(position++);
        }
        return new eq("default");
    }
    public eq fl(int index) {
        return index < items.size() ? items.get(index) : new eq("default");
    }
    public void co(cz gm, String param) { /* do nothing */ }
    public void di(cz gm) { /* do nothing */ }
}

class cz {
    public eq ds() { return new eq("processed"); }
}

class ed<T> extends ga<T> {
}

class dl<T> extends fq<T> {
    public dl() {}
}

class em<K, V> extends gf<K, V> {
}

class dk {
    final eq fy;
    final fq<eq> ek;

    dk(eq fy, fq<eq> ek) {
        this.fy = fy;
        this.ek = ek;
    }
}

class ee {
    public ee(eu param) {}
    public eq dw() { return new eq("default"); }
}

class eu {
    public static final eu gn = new eu();
    public static final gg gg = new gg();
}

class gg {
    public void fh(String param) { /* do nothing */ }
    public void eo(String param) { /* do nothing */ }
}

class dd extends Exception {
}

class fqStatic {
    public static <T> fq<T> er(T... items) {
        fq<T> result = new fq<>();
        for (T item : items) {
            result.gd(item);
        }
        return result;
    }
}

// Константы
class es {
    public static <T> fq<T> er(T... items) {
        return fqStatic.er(items);
    }
}

// Основной класс
public class gb {
    // Константы (заглушки)
    private static final eq ca = new eq("ca");
    private static final eq cb = new eq("cb");
    private static final eq cc = new eq("cc");
    private static final eq cd = new eq("cd");
    private static final eq ce = new eq("ce");
    private static final eq cf = new eq("cf");
    private static final eq cg = new eq("cg");
    private static final eq ch = new eq("ch");
    private static final eq ci = new eq("ci");
    private static final eq cj = new eq("cj");
    private static final eq as = new eq("as");
    private static final eq au = new eq("au");
    private static final eq at = new eq("at");
    private static final eq aw = new eq("aw");
    private static final eq av = new eq("av");
    private static final eq ay = new eq("ay");
    private static final eq ax = new eq("ax");
    private static final eq gq = new eq("gq");
    private static final eq gp = new eq("gp");
    private static final eq gr = new eq("gr");
    private static final eq e = new eq("e");
    private static final eq gs = new eq("gs");
    private static final eq g = new eq("g");
    private static final eq f = new eq("f");
    private static final eq gt = new eq("gt");
    private static final eq h = new eq("h");
    private static final eq k = new eq("k");
    private static final eq j = new eq("j");
    private static final eq m = new eq("m");
    private static final eq l = new eq("l");
    private static final eq v = new eq("v");
    private static final eq o = new eq("o");
    private static final eq n = new eq("n");
    private static final eq q = new eq("q");
    private static final eq p = new eq("p");
    private static final eq s = new eq("s");
    private static final eq r = new eq("r");
    private static final eq u = new eq("u");
    private static final eq t = new eq("t");
    private static final eq w = new eq("w");
    private static final eq ag = new eq("ag");
    private static final eq af = new eq("af");
    private static final eq y = new eq("y");
    private static final eq x = new eq("x");
    private static final eq aa = new eq("aa");
    private static final eq z = new eq("z");
    private static final eq ac = new eq("ac");
    private static final eq ab = new eq("ab");
    private static final eq ae = new eq("ae");
    private static final eq ad = new eq("ad");

    private static final String ao = "ao";
    private static final String aq = "aq";
    private static final String ap = "ap";
    private static final String ai = "ai";
    private static final String ah = "ah";
    private static final String ak = "ak";
    private static final String aj = "aj";
    private static final String am = "am";
    private static final String al = "al";
    private static final String an = "an";
    private static final String bg = "bg";
    private static final String bf = "bf";
    private static final String bi = "bi";
    private static final String bh = "bh";
    private static final String ba = "ba";
    private static final String az = "az";
    private static final String bc = "bc";
    private static final String bb = "bb";
    private static final String be = "be";
    private static final String bd = "bd";
    private static final String bo = "bo";
    private static final String bq = "bq";
    private static final char bp = 'a';
    private static final char bs = 'z';
    private static final char br = 'A';
    private static final char bk = 'Z';
    private static final char bj = '0';
    private static final char bm = '9';
    private static final char bl = '\u4e00';
    private static final char bn = '\u9fff';
    private static final char bv = '\u4e00';
    private static final char bu = '\u9fff';
    private static final char bx = '\u4e00';
    private static final char bw = '\u9fff';
    private static final String bz = "bz";
    private static final String by = "by";
    private static final String bt = "bt";

    private static final fq<eq> dt = es.er(ca, cb, cc, cd, ce, cf, cg, ch, ci, cj, as, au, at, aw, av, ay, ax, gq, gp, gr, e, gs, g, f, gt, h, k, j, m, l, v, o, n, q, p, s, r, u, t, w, ag, af, y, x, aa, z, ac, ab, ae, ad);

    public static void fu(eq[] fs) throws dd {
        ee dy = new ee(eu.gn);
        eu.gg.fh(ao);
        eq ep = dy.dw();
        fx gc = new fx(ep);

        if (!gc.de()) {
            eu.gg.eo(aq);
            return;
        }

        fx[] dp = gc.dq((gs, fr) -> fr.dr(ap));
        if (dp == null || dp.length == 0) {
            eu.gg.eo(ai);
            return;
        }

        for (fx dx : dp) {
            cq(dx);
        }

        eu.gg.eo(ah);
    }

    private static void cq(fx ft) throws dd {
        eq eg = fe.dj(ft.ey());
        dk dm = cu(eg);
        eq cm = dm.fy;
        fq<eq> ek = dm.ek;
        eq ck = cv(cm);
        eq ct = da(ck);
        eq db = cy(ct);
        ga<eq> df = cr(ct);
        df.dn(dt);
        df.add(new eq(ak));
        df.add(new eq(aj));
        df.add(new eq(am));

        gf<eq, eq> cw = ar(df);
        eq ea = cl(ct, cw);
        ea = cs(ea, ek);
        fx ef;

        if (db != null && cw.dg(db)) {
            eq dc = cw.gh(db);
            ef = new fx(ft.cx(), new eq(dc.toString() + al));
        } else {
            ef = ft;
        }

        fe.fi(ef.ey(), ea.du());
        if (!ef.ez(ft)) {
            ft.fa();
        }

        eu.gg.eo(an + ft.eb() + (db != null ? bg + ef.eb() : bf));
    }

    private static dk cu(eq fy) {
        fq<eq> ek = new dl<>();
        el ej = el.ec(bi);
        dz ei = ej.ei(fy);
        cz gm = new cz();
        int fj = 0;

        while (ei.fv()) {
            ek.gd(ei.fl());
            ei.co(gm, bh + fj++);
        }

        ei.di(gm);
        return new dk(gm.ds(), ek);
    }

    private static eq cv(eq fy) {
        el ej1 = el.ec(ba, el.ex);
        dz ei1 = ej1.ei(fy);
        eq result1 = ei1.fl().dh(az);

        el ej2 = el.ec(bc, el.do_el);
        dz ei2 = ej2.ei(result1);
        eq result2 = ei2.fl().dh(bb);

        return result2;
    }

    private static eq da(eq fy) {
        String[] params = {be, bd};
        return fy.dh(params);
    }

    private static eq cy(eq fy) {
        el ej = el.ec(bo);
        dz ei = ej.ei(fy);
        return ei.fv() ? ei.fl(1) : null;
    }

    private static ga<eq> cr(eq fy) {
        ga<eq> df = new ed<>();
        el ej = el.ec(bq);
        dz ei = ej.ei(fy);

        while (ei.fv()) {
            df.gd(ei.fl());
        }

        return df;
    }

    private static gf<eq, eq> ar(ga<eq> df) {
        fq<eq> et = new dl<>();
        et.addAll(df);
        et.fw((gp, gq) -> gq.ew() - gp.ew());
        fq<eq> dv = cp(et.fp());
        gf<eq, eq> gi = new em<>();

        for (int gt = 0; gt < et.fp(); gt++) {
            gi.ge(et.gh(gt), dv.gh(gt));
        }

        return gi;
    }

    private static fq<eq> cp(int ff) {
        fq<eq> fk = new dl<>();

        for (char gr = bp; gr <= bs; gr++) {
            if (fk.fp() >= ff) break;
            fk.gd(eq.eh(gr));
        }

        if (fk.fp() < ff) {
            for (char gj = br; gj <= bk; gj++) {
                for (char gk = bj; gk <= bm; gk++) {
                    if (fk.fp() >= ff) break;
                    fk.gd(new eq(String.valueOf(gj) + gk));
                }
                if (fk.fp() >= ff) break;
            }
        }

        if (fk.fp() < ff) {
            for (char gj = bl; gj <= bn; gj++) {
                for (char gk = bv; gk <= bu; gk++) {
                    for (char gl = bx; gl <= bw; gl++) {
                        if (fk.fp() >= ff) break;
                        fk.gd(new eq(String.valueOf(gj) + String.valueOf(gk) + String.valueOf(gl)));
                    }
                    if (fk.fp() >= ff) break;
                }
                if (fk.fp() >= ff) break;
            }
        }

        return fk;
    }

    private static eq cl(eq fy, gf<eq, eq> cw) {
        fq<eq> cn = new dl<>();
        cn.addAll(cw.fb());
        cn.fw((gp, gq) -> gq.ew() - gp.ew());

        for (eq fm : cn) {
            eq fg = cw.gh(fm);
            String[] params = {bz + fm + by, fg.toString()};
            fy = fy.dh(params);
        }

        return fy;
    }

    private static eq cs(eq fy, fq<eq> ek) {
        for (int gt = 0; gt < ek.fp(); gt++) {
            fy = fy.en(bt + gt, ek.gh(gt));
        }

        return fy;
    }
}