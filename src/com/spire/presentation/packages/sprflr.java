/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.diagrams.SmartArtStyleType;
import com.spire.presentation.packages.sprdqr;
import com.spire.presentation.packages.sprglr;
import com.spire.presentation.packages.sprgpr;
import com.spire.presentation.packages.sprhor;
import com.spire.presentation.packages.sprikr;
import com.spire.presentation.packages.sprior;
import com.spire.presentation.packages.sprkhr;
import com.spire.presentation.packages.sprmqr;
import com.spire.presentation.packages.sprprr;
import com.spire.presentation.packages.sprqrr;
import com.spire.presentation.packages.sprrjr;
import com.spire.presentation.packages.sprrnr;
import com.spire.presentation.packages.sprthr;
import com.spire.presentation.packages.sprtmr;
import com.spire.presentation.packages.sprulr;
import com.spire.presentation.packages.sprwir;
import com.spire.presentation.packages.sprwnr;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxgr;
import com.spire.presentation.packages.spryjr;
import com.spire.presentation.packages.sprzlr;
import java.util.Iterator;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class sprflr
extends sprwnr {
    private /* synthetic */ sprzlr spr_u3028__u253C_(sprhor container) {
        double a;
        double a2 = container.spr_u2551__u253D_(sprrjr.spr_u2031_);
        if (a2 == 0.0) {
            a2 = container.spr_u2531__u2042_().spr_u2551__u253D_(sprrjr.spr_u2031_);
        }
        if ((a = container.spr_u2551__u253D_(sprrjr.spr_u222F_)) == 0.0) {
            a = container.spr_u2531__u2042_().spr_u2551__u253D_(sprrjr.spr_u222F_);
        }
        if (this.spr_u2019__u253D_().spr_u2524__u253C_() != 0.0) {
            return sprdqr.spr_u252F__u253D_((double)this.spr_u2019__u253D_().spr_u2524__u253C_(), (double)a2, (double)a);
        }
        return new sprzlr(a2, a);
    }

    public boolean spr_u2327__u253C_(sprhor parent) {
        return this.spr_u2503__u253C_(parent, false, null);
    }

    public void spr_u251D__u253C_(sprhor point) {
        sprflr sprflr2 = this;
        sprzlr a = sprflr2.spr_u3028__u253C_(point);
        sprflr2.spr_u2503__u253C_(point, true, null);
        Iterator a2 = point.spr_u21C7__u2018_().iterator();
        Iterator iterator = a2;
        while (iterator.hasNext()) {
            block7: {
                sprhor sprhor2;
                sprzlr a3;
                sprhor a4;
                block10: {
                    block9: {
                        double a5;
                        double a6;
                        block8: {
                            a4 = (sprhor)a2.next();
                            a3 = sprflr.spr_u2122__u253D_(a4, a);
                            a4.spr_u2593__u253E_().spr_uFE3C__u2540_(a3.spr_u222B__u00AC_());
                            a4.spr_u2593__u253E_().spr_u2580__u253F_(a3.spr_u2525__uFEFF__u2014_());
                            sprzlr sprzlr2 = a;
                            a6 = sprzlr2.spr_u222B__u00AC_() / a3.spr_u222B__u00AC_();
                            a5 = sprzlr2.spr_u2525__uFEFF__u2014_() / a3.spr_u2525__uFEFF__u2014_();
                            double a7 = Math.min(a6, a5);
                            if (!a4.spr_u2476__u253E_(sprrjr.spr_u2031_) && a4.spr_u250F_() instanceof sprikr) {
                                a4.spr_u232E__u253E_(sprrjr.spr_u2031_, a3.spr_u222B__u00AC_());
                            }
                            if (!a4.spr_u2476__u253E_(sprrjr.spr_u222F_) && a4.spr_u250F_() instanceof sprikr) {
                                a4.spr_u232E__u253E_(sprrjr.spr_u222F_, a3.spr_u2525__uFEFF__u2014_());
                            }
                            if (!sprflr.spr_u222E__u253D_((double)a7)) break block7;
                            if (!a4.spr_u250F_().spr_u2527__u253C_()) break block8;
                            if (a4.spr_u2476__u253E_(sprrjr.spr_u2031_)) {
                                sprhor sprhor3 = a4;
                                sprhor3.spr_u21C7__u253E_(sprrjr.spr_u2031_, sprhor3.spr_u2242__u253E_(sprrjr.spr_u2031_) * a7);
                            }
                            if (!a4.spr_u2476__u253E_(sprrjr.spr_u222F_)) break block9;
                            sprhor sprhor4 = a4;
                            sprhor2 = sprhor4;
                            sprhor4.spr_u21C7__u253E_(sprrjr.spr_u222F_, sprhor4.spr_u2242__u253E_(sprrjr.spr_u222F_) * a7);
                            break block10;
                        }
                        if (point.spr_u222F__u2026_() == null) {
                            if (a4.spr_u2476__u253E_(sprrjr.spr_u2031_) && sprflr.spr_u222E__u253D_((double)a6)) {
                                sprhor sprhor5 = a4;
                                sprhor5.spr_u21C7__u253E_(sprrjr.spr_u2031_, sprhor5.spr_u2242__u253E_(sprrjr.spr_u2031_) * a6);
                            }
                            if (a4.spr_u2476__u253E_(sprrjr.spr_u222F_) && sprflr.spr_u222E__u253D_((double)a5)) {
                                sprhor sprhor6 = a4;
                                sprhor6.spr_u21C7__u253E_(sprrjr.spr_u222F_, sprhor6.spr_u2242__u253E_(sprrjr.spr_u222F_) * a5);
                            }
                        }
                    }
                    sprhor2 = a4;
                }
                a3 = sprflr.spr_u2122__u253D_(sprhor2, a);
                sprhor sprhor7 = a4;
                sprhor7.spr_u2593__u253E_().spr_uFE3C__u2540_(a3.spr_u222B__u00AC_());
                sprhor7.spr_u2593__u253E_().spr_u2580__u253F_(a3.spr_u2525__uFEFF__u2014_());
            }
            this.spr_u2503__u253C_(point, true, null);
            iterator = a2;
        }
    }

    /*
     * WARNING - void declaration
     */
    private /* synthetic */ void spr_u224B__u253D_(sprhor parent) {
        for (sprhor a : (Iterable<sprhor>)parent.spr_u21C7__u2018_()) {
            if (!sprflr.spr_u21A0__u253C_(a)) continue;
            sprglr a3 = a.spr_u2593__u253E_();
            sprglr sprglr2 = this.spr_u2582__u253C_(a3);
            sprgpr a4 = sprglr2.spr_u2504__u21C7_().spr_u2592__u253D_();
            sprglr sprglr3 = a3;
            double a5 = sprglr3.spr_u322E__u20DE__u253E_(sprqrr.spr_u2046_) * a4.spr_u2595__u253E_();
            double a6 = sprglr3.spr_u322E__u20DE__u253E_(sprqrr.spr_u203B_) * a4.spr_u3180__u253D_();
            sprgpr sprgpr2 = sprglr2.spr_u2103__u253E_();
            a3.spr_u2103__u253F_(new sprgpr(sprgpr2.spr_u2595__u253E_() + a5, sprgpr2.spr_u3180__u253D_() + a6));
        }
    }

    private /* synthetic */ void spr_u2580__u253C_(sprhor parent) {
        for (sprhor a : (Iterable<sprhor>)parent.spr_u21C7__u2018_()) {
            sprglr a2 = this.spr_u2582__u253C_(a.spr_u2593__u253E_());
            if (a2 == null) continue;
            sprglr sprglr2 = a2;
            double a3 = sprglr2.spr_u322E__u20DE__u253E_(sprqrr.spr_u201D_);
            double a4 = sprglr2.spr_u322E__u20DE__u253E_(sprqrr.spr_u201C_);
            sprglr sprglr3 = a.spr_u2593__u253E_();
            double a5 = sprglr3.spr_u322E__u20DE__u253E_(sprqrr.spr_u201D_);
            double a6 = sprglr3.spr_u322E__u20DE__u253E_(sprqrr.spr_u201C_);
            sprglr3.spr_u25A9__u253D_(sprqrr.spr_u2046_, a5 - a3);
            sprglr3.spr_u25A9__u253D_(sprqrr.spr_u203B_, a6 - a4);
        }
    }

    /*
     * WARNING - void declaration
     */
    public boolean spr_u25A1__u253C_(sprhor sprhor2, sprzlr sprzlr2) {
        sprhor rootPresOf = sprhor2;
        sprzlr canvasSize = sprzlr2;
        sprzlr v0 = canvasSize;
        double a = v0.spr_u222B__u00AC_() / rootPresOf.spr_u2593__u253E_().spr_u232C__u253E_();
        double a2 = v0.spr_u2525__uFEFF__u2014_() / rootPresOf.spr_u2593__u253E_().spr_u258F__u253F_();
        if (this.spr_u2019__u253D_().spr_u2524__u253C_() != 0.0) {
            double a3 = Math.min(a, a2);
            if (sprflr.spr_u222E__u253D_((double)a3)) {
                Iterator a4;
                Iterator iterator = a4 = rootPresOf.spr_u21C7__u2018_().iterator();
                while (iterator.hasNext()) {
                    sprrjr[] sprrjrArray = new sprrjr[4];
                    sprrjrArray[0] = sprrjr.spr_u2031_;
                    sprrjrArray[1] = sprrjr.spr_u222F_;
                    sprrjrArray[2] = sprrjr.spr_u233A_;
                    sprrjrArray[3] = sprrjr.spr_u2503_;
                    ((sprhor)a4.next()).spr_u2158__u253D_(a3, sprrjrArray);
                    iterator = a4;
                }
                return true;
            }
        } else {
            if (sprflr.spr_u222E__u253D_((double)a)) {
                Iterator a5;
                Iterator iterator = a5 = rootPresOf.spr_u21C7__u2018_().iterator();
                while (iterator.hasNext()) {
                    sprhor a6 = (sprhor)a5.next();
                    iterator = a5;
                    a6.spr_u25A8__u253D_(a, sprrjr.spr_u2031_);
                }
                return true;
            }
            if (sprflr.spr_u222E__u253D_((double)a2)) {
                Iterator a7;
                Iterator iterator = a7 = rootPresOf.spr_u21C7__u2018_().iterator();
                while (iterator.hasNext()) {
                    sprhor a6 = (sprhor)a7.next();
                    iterator = a7;
                    a6.spr_u25A8__u253D_(a2, sprrjr.spr_u222F_);
                }
                return true;
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private static /* synthetic */ double spr_u2511__u253C_(sprhor sprhor2, double d, sprrjr sprrjr2, sprrjr sprrjr3, sprrjr sprrjr4, sprrjr sprrjr5, sprrjr sprrjr6, sprrjr sprrjr7, sprrjr sprrjr8, sprrjr sprrjr9, double[] dArray) {
        sprrjr centerOffset = sprrjr7;
        sprrjr center = sprrjr6;
        sprrjr rightOffset = sprrjr9;
        sprrjr right = sprrjr8;
        double[] offset = dArray;
        sprrjr leftOffset = sprrjr5;
        sprrjr left = sprrjr4;
        sprhor point = sprhor2;
        sprrjr side = sprrjr2;
        offset[0] = 0.0;
        double a = 0.0;
        if (sprhor2.spr_u2476__u253E_((sprrjr)side)) {
            sprrjr sideOffset = sprrjr3;
            sprhor sprhor3 = point;
            a = Math.abs(sprhor3.spr_u2551__u253D_((sprrjr)sideOffset) + point.spr_u2551__u253D_((sprrjr)side));
            if (sprhor3.spr_u2476__u253E_((sprrjr)left) && point.spr_u2551__u253D_((sprrjr)left) != 0.0 || point.spr_u2551__u253D_((sprrjr)leftOffset) != 0.0) {
                double[] v1 = offset;
                v1[0] = v1[0] + (point.spr_u2551__u253D_((sprrjr)leftOffset) + point.spr_u2551__u253D_((sprrjr)left));
                return a;
            }
            if (point.spr_u2476__u253E_((sprrjr)right) && point.spr_u2551__u253D_((sprrjr)right) != 0.0) {
                double[] v2 = offset;
                v2[0] = v2[0] + (point.spr_u2551__u253D_((sprrjr)rightOffset) + point.spr_u2551__u253D_((sprrjr)right) - a);
                return a;
            }
            if (point.spr_u2476__u253E_((sprrjr)center) && point.spr_u2551__u253D_((sprrjr)center) != 0.0) {
                double[] v3 = offset;
                v3[0] = v3[0] + (point.spr_u2551__u253D_((sprrjr)centerOffset) + point.spr_u2551__u253D_((sprrjr)center) - a / 2.0);
                return a;
            }
        } else {
            double canvasLength = d;
            if (point.spr_u2476__u253E_((sprrjr)left) && point.spr_u2551__u253D_((sprrjr)left) != 0.0 || point.spr_u2551__u253D_((sprrjr)leftOffset) != 0.0) {
                double[] v4;
                if (point.spr_u2476__u253E_((sprrjr)right) && point.spr_u2551__u253D_((sprrjr)right) != 0.0) {
                    v4 = offset;
                    a = Math.abs(point.spr_u2551__u253D_((sprrjr)right) + point.spr_u2551__u253D_((sprrjr)rightOffset) - (point.spr_u2551__u253D_((sprrjr)left) + point.spr_u2551__u253D_((sprrjr)leftOffset)));
                } else if (point.spr_u2476__u253E_((sprrjr)center) && point.spr_u2551__u253D_((sprrjr)center) != 0.0) {
                    v4 = offset;
                    a = Math.abs((point.spr_u2551__u253D_((sprrjr)center) + point.spr_u2551__u253D_((sprrjr)centerOffset) - (point.spr_u2551__u253D_((sprrjr)left) + point.spr_u2551__u253D_((sprrjr)leftOffset))) * 2.0);
                } else {
                    a = Math.abs((double)(canvasLength - (point.spr_u2551__u253D_((sprrjr)left) + point.spr_u2551__u253D_((sprrjr)leftOffset)) + point.spr_u2551__u253D_((sprrjr)rightOffset)));
                    v4 = offset;
                }
                v4[0] = point.spr_u2551__u253D_((sprrjr)leftOffset) + point.spr_u2551__u253D_((sprrjr)left);
                return a;
            }
            if (point.spr_u2476__u253E_((sprrjr)right) && point.spr_u2551__u253D_((sprrjr)right) != 0.0) {
                if (point.spr_u2476__u253E_((sprrjr)center) && point.spr_u2551__u253D_((sprrjr)center) != 0.0) {
                    a = Math.abs((point.spr_u2551__u253D_((sprrjr)center) + point.spr_u2551__u253D_((sprrjr)centerOffset) - (point.spr_u2551__u253D_((sprrjr)right) + point.spr_u2551__u253D_((sprrjr)rightOffset))) * 2.0);
                    offset[0] = Math.abs((point.spr_u2551__u253D_((sprrjr)center) + point.spr_u2551__u253D_((sprrjr)centerOffset)) * 2.0 - (point.spr_u2551__u253D_((sprrjr)right) + point.spr_u2551__u253D_((sprrjr)rightOffset)));
                    return a;
                }
                a = Math.abs(point.spr_u2551__u253D_((sprrjr)right) + point.spr_u2551__u253D_((sprrjr)rightOffset));
                return a;
            }
            if (point.spr_u2476__u253E_((sprrjr)center) && point.spr_u2551__u253D_((sprrjr)center) != 0.0) {
                a = 0.0;
                offset[0] = point.spr_u2551__u253D_((sprrjr)center);
                return 0.0;
            }
            a = canvasLength;
            point.spr_u2522__u253E_((sprrjr)side, a);
        }
        return a;
    }

    private static /* synthetic */ sprgpr spr_u233B__u253D_(sprhor item) {
        sprhor sprhor2 = item;
        sprglr a = sprhor2.spr_u2593__u253E_();
        double a2 = 0.0;
        double a3 = 0.0;
        if (sprhor2.spr_u250F_().spr_u252F__u253C_()) {
            sprglr sprglr2 = a;
            a2 = (a.spr_u2545__u253D_() - sprglr2.spr_uFE34__u00A9_()) / 2.0;
            a3 = (sprglr2.spr_u06E9__u253E_() - a.spr_u2159__u253F_()) / 2.0;
        } else if (item.spr_u250F_().spr_u2527__u253C_()) {
            a2 = Math.min(0.0, (a.spr_u232C__u253E_() - a.spr_uFE34__u00A9_()) / 2.0);
            a3 = Math.min(0.0, (a.spr_u258F__u253F_() - a.spr_u2159__u253F_()) / 2.0);
        }
        return new sprgpr(a2 + a.spr_u322E__u20DE__u253E_(sprqrr.spr_u201D_), a3 + a.spr_u322E__u20DE__u253E_(sprqrr.spr_u201C_));
    }

    /*
     * WARNING - void declaration
     */
    private static /* synthetic */ sprrnr spr_u2026__u253D_(sprhor parent, sprhor skip) {
        if (parent.spr_u21C7__u2018_().size() == 0) {
            return new sprrnr();
        }
        double a = Double.MAX_VALUE;
        double a2 = Double.MAX_VALUE;
        for (sprhor a3 : (Iterable<sprhor>)parent.spr_u21C7__u2018_()) {
            if (a3 == skip) continue;
            a = Math.min(a, a3.spr_u2593__u253E_().spr_u322E__u20DE__u253E_(sprqrr.spr_u201D_));
            a2 = Math.min(a2, a3.spr_u2593__u253E_().spr_u322E__u20DE__u253E_(sprqrr.spr_u201C_));
        }
        double a4 = 0.0;
        double a5 = 0.0;
        if (a == Double.MAX_VALUE || a2 == Double.MAX_VALUE) {
            return new sprrnr();
        }
        for (sprhor a6 : (Iterable<sprhor>)parent.spr_u21C7__u2018_()) {
            if (a6 == skip) continue;
            sprglr a7 = a6.spr_u2593__u253E_();
            sprglr v0 = a7;
            double a8 = Math.min(a7.spr_u232C__u253E_(), v0.spr_u2545__u253D_());
            double a9 = Math.min(v0.spr_u258F__u253F_(), a7.spr_u06E9__u253E_());
            a4 = Math.max(a4, a7.spr_u322E__u20DE__u253E_(sprqrr.spr_u201D_) - a + a8);
            a5 = Math.max(a5, a7.spr_u322E__u20DE__u253E_(sprqrr.spr_u201C_) - a2 + a9);
        }
        double d = a;
        return new sprrnr(d, a2, d + a4, a2 + a5);
    }

    private /* synthetic */ sprprr spr_u2019__u253D_() {
        return (sprprr)this.spr_u322D__u20DF__u224B_();
    }

    /*
     * Enabled aggressive block sorting
     */
    private /* synthetic */ boolean spr_u2503__u253C_(sprhor parent, boolean init, sprwvn processed) {
        boolean a;
        block12: {
            int a2;
            a = true;
            if (parent.spr_u2541__u253E_() == null) break block12;
            sprkhr a3 = new sprkhr();
            spryjr[] a4 = parent.spr_u2541__u253E_().spr_u2121__u253D_();
            int a5 = a4.length;
            int n = a2 = 0;
            while (n < a5) {
                block13: {
                    spryjr a6 = a4[a2];
                    sprhor a7 = a6.spr_u250A__u253E_(parent);
                    if (a7 == null) break block13;
                    Iterator a8 = a6.spr_u2525__u253D_(parent).iterator();
                    block7: while (true) {
                        Iterator iterator = a8;
                        while (iterator.hasNext()) {
                            double d;
                            sprmqr a9;
                            double a10;
                            sprhor a11;
                            block15: {
                                double a12;
                                block14: {
                                    a11 = (sprhor)a8.next();
                                    if (processed != null && processed.contains(a11) && sprdqr.spr_u2528__u253E_((sprrjr)a6.spr_u2583_())) {
                                        iterator = a8;
                                        continue;
                                    }
                                    double a13 = a7.spr_u2579__u253E_(a6);
                                    a10 = this.spr_u2102__u253C_(a7, a11, a6) * a13;
                                    if (a10 == 0.0) continue block7;
                                    a12 = a11.spr_u2551__u253D_(a6.spr_u2583_());
                                    a9 = a3.spr_u257C__u253D_(a11, a6.spr_u2583_());
                                    if (!sprflr.spr_u222F__u253C_((double)a12, (double)a10)) break block14;
                                    switch (sprthr.spr_u2031_[a6.spr_u2328__u2513_().ordinal()]) {
                                        case 1: {
                                            a9.spr_u258E__u250F_(a10);
                                            if (a11 != a7) break;
                                            sprmqr a14 = a3.spr_u257C__u253D_(a7, a6.spr_u250B__u253E_());
                                            if (!sprflr.spr_u222F__u253C_((double)a9.spr_u2540_(), (double)(a14.spr_u2540_() * a13)) || !(a9.spr_u2540_() < a14.spr_u2540_() * a13)) break;
                                            a14.spr_u258E__u250F_(a9.spr_u2540_() / a13);
                                            if (init) {
                                                a7.spr_u2522__u253E_(a6.spr_u250B__u253E_(), a14.spr_u2540_());
                                                break;
                                            }
                                            a7.spr_u232E__u253E_(a6.spr_u250B__u253E_(), a14.spr_u2540_());
                                            break;
                                        }
                                        case 2: {
                                            a9.spr_u322C__u20DD__u253D_(a10);
                                            d = a12;
                                            break block15;
                                        }
                                        case 3: {
                                            a9.spr_u257F__u253E_(a10);
                                            d = a12;
                                            break block15;
                                        }
                                        case 4: {
                                            a9.spr_u258E__u250F_(a10);
                                            d = a12;
                                            break block15;
                                        }
                                    }
                                }
                                d = a12;
                            }
                            if (!sprflr.spr_u222F__u253C_((double)d, (double)a9.spr_u2540_())) continue block7;
                            sprhor sprhor2 = a11;
                            if (init) {
                                sprhor2.spr_u2522__u253E_(a6.spr_u2583_(), a9.spr_u2540_());
                                continue block7;
                            }
                            sprhor2.spr_u232E__u253E_(a6.spr_u2583_(), a9.spr_u2540_());
                            if (!a11.spr_u250F_().spr_u2501__u253C_(a6.spr_u2583_()) && !sprdqr.spr_u258B__u253D_((sprrjr)a6.spr_u2583_())) continue block7;
                            a &= a11.spr_u2551__u253D_(a6.spr_u2583_()) != a10;
                            continue block7;
                        }
                        break;
                    }
                }
                n = ++a2;
            }
        }
        return a;
    }

    /*
     * WARNING - void declaration
     */
    private /* synthetic */ double spr_u2102__u253C_(sprhor refPoint, sprhor targetPoint, spryjr constraint) {
        if (constraint.spr_u244A__u253E_() == sprtmr.spr_u201C_) {
            sprhor a = refPoint.spr_u222F__u2026_();
            spryjr spryjr2 = constraint;
            sprrjr a2 = spryjr2.spr_u2583_();
            if (sprdqr.spr_u2528__u253E_((sprrjr)spryjr2.spr_u250B__u253E_()) && (a2 == sprrjr.spr_u2503_ || a2 == sprrjr.spr_u233A_) && a != null && a.spr_u250F_() instanceof sprxgr) {
                double d;
                sprqrr sprqrr2 = constraint.spr_u250B__u253E_() == sprrjr.spr_u2031_ ? sprqrr.spr_u2026_ : sprqrr.spr_u2122_;
                sprhor sprhor2 = refPoint;
                double a4 = sprhor2.spr_u2593__u253E_().spr_u322E__u20DE__u253E_(sprqrr2);
                sprrnr a5 = sprflr.spr_u2026__u253D_(sprhor2, targetPoint);
                sprrnr a6 = sprflr.spr_u2026__u253D_(sprhor2, null);
                boolean a7 = false;
                if (a2 == sprrjr.spr_u233A_) {
                    a7 = a5.spr_u222B__u00AC_() < a6.spr_u222B__u00AC_();
                    d = a4;
                } else {
                    a7 = a5.spr_u2525__uFEFF__u2014_() < a6.spr_u2525__uFEFF__u2014_();
                    d = a4;
                }
                if (d != 0.0 && a7) {
                    return a4;
                }
            } else if (sprdqr.spr_u2528__u253E_((sprrjr)constraint.spr_u250B__u253E_()) && a != null && a.spr_u250F_() instanceof sprulr) {
                sprqrr a8 = constraint.spr_u250B__u253E_() == sprrjr.spr_u2031_ ? sprqrr.spr_u2031_ : sprqrr.spr_uFE3B_;
                double a9 = refPoint.spr_u2593__u253E_().spr_u322E__u20DE__u253E_(a8);
                if (a9 != 0.0) {
                    return refPoint.spr_u2551__u253D_(constraint.spr_u250B__u253E_()) * a9;
                }
            }
            return refPoint.spr_u222D__u253E_(constraint.spr_u250B__u253E_());
        }
        return refPoint.spr_u2551__u253D_(constraint.spr_u250B__u253E_());
    }

    private /* synthetic */ void spr_u3027__u253C_(sprhor child, sprzlr canvasSize) throws Exception {
        boolean bl;
        block7: {
            boolean a;
            block6: {
                double a2;
                sprzlr a3;
                block5: {
                    sprhor sprhor2 = child;
                    a3 = sprflr.spr_u2122__u253D_(sprhor2, canvasSize);
                    sprhor2.spr_u2593__u253E_().spr_u222D__u253F_(a3.spr_u2525__uFEFF__u2014_());
                    sprhor2.spr_u2593__u253E_().spr_u21AE__u253E_(a3.spr_u222B__u00AC_());
                    a = false;
                    if (!sprhor2.spr_u250F_().spr_u252F__u253C_()) break block5;
                    if (!child.spr_u2476__u253E_(sprrjr.spr_u2031_)) {
                        child.spr_u232E__u253E_(sprrjr.spr_u2031_, a3.spr_u222B__u00AC_());
                    }
                    if (!child.spr_u2476__u253E_(sprrjr.spr_u222F_)) {
                        child.spr_u232E__u253E_(sprrjr.spr_u222F_, a3.spr_u2525__uFEFF__u2014_());
                    }
                    if (child.spr_u2593__u253E_().spr_u06E9__u253E_() == a3.spr_u2525__uFEFF__u2014_() && child.spr_u2593__u253E_().spr_u2545__u253D_() == a3.spr_u222B__u00AC_()) break block6;
                    bl = a = true;
                    break block7;
                }
                sprhor sprhor3 = child;
                double a4 = Math.min(sprhor3.spr_u2593__u253E_().spr_u232C__u253E_(), child.spr_u2593__u253E_().spr_uFE34__u00A9_());
                double a5 = Math.min(sprhor3.spr_u2593__u253E_().spr_u258F__u253F_(), child.spr_u2593__u253E_().spr_u25A9__u253F_());
                double a6 = a4 != 0.0 ? a3.spr_u222B__u00AC_() / a4 : 1.0;
                double d = a2 = a5 != 0.0 ? a3.spr_u2525__uFEFF__u2014_() / a5 : 1.0;
                if (sprflr.spr_u222E__u253D_((double)a6)) {
                    child.spr_u25A8__u253D_(a6, sprrjr.spr_u2031_);
                    a = true;
                }
                if (sprflr.spr_u222E__u253D_((double)a2)) {
                    child.spr_u25A8__u253D_(a2, sprrjr.spr_u222F_);
                    a = true;
                }
            }
            bl = a;
        }
        if (bl) {
            sprhor sprhor4 = child;
            sprhor4.spr_u253A__u253D_();
            sprhor4.spr_u2109__u253D_();
        }
    }

    private /* synthetic */ void spr_u244A__u253D_(sprhor parent) {
        for (sprhor a : (Iterable<sprhor>)parent.spr_u21C7__u2018_()) {
            if (sprflr.spr_u21A0__u253C_(a)) continue;
            sprhor sprhor2 = a;
            sprglr a2 = sprhor2.spr_u2593__u253E_();
            a2.spr_u21AE__u253E_(Math.min(a2.spr_u2544__u253F_(), parent.spr_u2593__u253E_().spr_u2545__u253D_()));
            a2.spr_u222D__u253F_(Math.min(a2.spr_u25A9__u253F_(), parent.spr_u2593__u253E_().spr_u06E9__u253E_()));
            sprior a3 = sprhor2.spr_u250F_().spr_u322D__u20DF__u224B_().spr_u250D__u253D_();
            sprwir a4 = sprhor2.spr_u250F_().spr_u322D__u20DF__u224B_().spr_u215E__u253C_();
            if (this.spr_u2594__u253C_().spr_u2504__u21C7_().getStyle() == SmartArtStyleType.MODERATE_EFFECT && a4 == sprwir.spr_u201D_) {
                a4 = sprwir.spr_u2018_;
            }
            sprhor sprhor3 = a;
            sprgpr sprgpr2 = sprflr.spr_u233B__u253D_(sprhor3);
            double a5 = sprgpr2.spr_u2595__u253E_();
            double a6 = sprgpr2.spr_u3180__u253D_();
            if (sprhor3.spr_u250F_().spr_u2527__u253C_()) {
                if (a4.spr_u2540_() == sprwir.spr_u201D_.spr_u2540_() && !a.spr_u2476__u253E_(sprrjr.spr_u233A_) && !a.spr_u2476__u253E_(sprrjr.spr_u2327_)) {
                    a5 = a2.spr_u2546__uFEFF__u2014_();
                }
                if (a3.spr_u2540_() == sprior.spr_u201C_.spr_u2540_() && !a.spr_u2476__u253E_(sprrjr.spr_u2503_) && !a.spr_u2476__u253E_(sprrjr.spr_u2507_)) {
                    a6 = a2.spr_u3181_();
                }
            }
            a2.spr_u2103__u253F_(new sprgpr(a5, a6));
            sprgpr a7 = sprflr.spr_u2022__u253D_((sprhor)a, (sprwir)a4, (sprior)a3);
            a2.spr_u00A7__u253E_(a7.spr_u2595__u253E_(), a7.spr_u3180__u253D_());
        }
    }

    private static /* synthetic */ boolean spr_u21A0__u253C_(sprhor point) {
        return point.spr_u2593__u253E_().spr_u253F__u2516_() && point.spr_u2593__u253E_().spr_u25D1__u253F_() != null;
    }

    private /* synthetic */ sprglr spr_u2582__u253C_(sprglr slave) {
        sprglr a = slave.spr_u25D1__u253F_();
        if (a != null) {
            sprglr sprglr2 = a;
            sprglr sprglr3 = sprglr2;
            sprhor a2 = sprglr2.spr_u2504__u21C7_().spr_u222F__u2026_();
            while (sprglr3.spr_u2504__u21C7_().spr_u250F_().spr_u252F__u253C_() && a2 != null && a2.spr_u250F_().spr_u252F__u253C_()) {
                sprhor sprhor2 = a2;
                a = sprhor2.spr_u2593__u253E_();
                a2 = sprhor2.spr_u222F__u2026_();
                sprglr3 = a;
            }
        }
        return a;
    }

    public boolean spr_u2554__u253C_(sprhor point) throws Exception {
        sprzlr a;
        sprzlr a2;
        sprzlr a4 = this.spr_u3028__u253C_(point);
        sprwvn a5 = new sprwvn();
        Iterator iterator = point.spr_u21C7__u2018_().iterator();
        while (iterator.hasNext()) {
            sprhor sprhor2 = (sprhor)iterator.next();
            this.spr_u2503__u253C_(point, false, a5);
            this.spr_u3027__u253C_(sprhor2, a4);
            a5.add(sprhor2);
        }
        sprhor sprhor3 = point;
        sprrnr a3 = sprflr.spr_u2026__u253D_(sprhor3, null);
        sprhor3.spr_u2593__u253E_().spr_u2339__u2540_(a3.spr_u222B__u00AC_());
        sprhor3.spr_u2593__u253E_().spr_u2157__u253E_(a3.spr_u2525__uFEFF__u2014_());
        sprhor3.spr_u2593__u253E_().spr_uFE3C__u2540_(a3.spr_u222B__u00AC_());
        sprhor3.spr_u2593__u253E_().spr_u2580__u253F_(a3.spr_u2525__uFEFF__u2014_());
        sprflr sprflr2 = this;
        sprhor sprhor4 = point;
        this.spr_u2580__u253C_(sprhor4);
        sprflr2.spr_u244A__u253D_(sprhor4);
        sprflr2.spr_u224B__u253D_(point);
        sprhor3.spr_u2593__u253E_().spr_u2242__u2540_();
        sprflr.spr_u2517__u253C_((sprhor)sprhor3, (sprwir)this.spr_u2019__u253D_().spr_u215E__u253C_(), (sprior)this.spr_u2019__u253D_().spr_u250D__u253D_());
        a2 = new sprzlr(point.spr_u251E__u253E_(sprrjr.spr_u2031_), point.spr_u251E__u253E_(sprrjr.spr_u222F_));
        if (this.spr_u25A1__u253C_(point, a2)) {
            point.spr_u253A__u253D_();
            return false;
        }
        if (point.spr_u222F__u2026_() != null && point.spr_u222F__u2026_().spr_u250F_() instanceof sprxgr && this.spr_u25A1__u253C_(point, a4)) {
            sprhor sprhor5 = point;
            sprhor5.spr_u2593__u253E_().spr_u25A9__u253D_(sprqrr.spr_u2019_, this.spr_u2019__u253D_().spr_u2524__u253C_());
            sprhor5.spr_u253A__u253D_();
            return false;
        }
        if (point.spr_u222F__u2026_() != null && point.spr_u222F__u2026_().spr_u250F_() instanceof sprulr && this.spr_u25A1__u253C_(point, a = new sprzlr(point.spr_u2551__u253D_(sprrjr.spr_u2031_), point.spr_u2551__u253D_(sprrjr.spr_u222F_)))) {
            sprzlr sprzlr2 = a;
            double a6 = sprzlr2.spr_u222B__u00AC_() / point.spr_u2593__u253E_().spr_u232C__u253E_();
            double a7 = sprzlr2.spr_u2525__uFEFF__u2014_() / point.spr_u2593__u253E_().spr_u258F__u253F_();
            if (sprflr.spr_u222E__u253D_((double)a6)) {
                point.spr_u2593__u253E_().spr_u25A9__u253D_(sprqrr.spr_u2031_, a6);
            }
            if (sprflr.spr_u222E__u253D_((double)a7)) {
                point.spr_u2593__u253E_().spr_u25A9__u253D_(sprqrr.spr_uFE3B_, a7);
            }
            point.spr_u253A__u253D_();
            return false;
        }
        return true;
    }

    private static /* synthetic */ sprzlr spr_u2122__u253D_(sprhor child, sprzlr canvasSize) {
        double a = 0.0;
        double[] dArray = new double[1];
        dArray[0] = a;
        double[] a2 = dArray;
        sprhor sprhor2 = child;
        double a3 = sprflr.spr_u2511__u253C_(child, canvasSize.spr_u222B__u00AC_(), sprrjr.spr_u2031_, sprrjr.spr_u2326_, sprrjr.spr_u233A_, sprrjr.spr_u2328_, sprrjr.spr_u2327_, sprrjr.spr_u203B_, sprrjr.spr_u2440_, sprrjr.spr_u21C7_, a2);
        a = a2[0];
        child.spr_u2593__u253E_().spr_u25A9__u253D_(sprqrr.spr_u201D_, a);
        a2[0] = a;
        double a4 = sprflr.spr_u2511__u253C_(sprhor2, canvasSize.spr_u2525__uFEFF__u2014_(), sprrjr.spr_u222F_, sprrjr.spr_u2020_, sprrjr.spr_u2503_, sprrjr.spr_u222D_, sprrjr.spr_u2507_, sprrjr.spr_uFE3B_, sprrjr.spr_u203C_, sprrjr.spr_u2510_, a2);
        a = dArray[0];
        sprhor2.spr_u2593__u253E_().spr_u25A9__u253D_(sprqrr.spr_u201C_, a);
        return new sprzlr(a3, a4);
    }
}

