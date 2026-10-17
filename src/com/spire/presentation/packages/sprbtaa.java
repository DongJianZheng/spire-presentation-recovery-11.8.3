/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.Cell;
import com.spire.presentation.GroupShape;
import com.spire.presentation.ISlide;
import com.spire.presentation.Shape;
import com.spire.presentation.ShapeCollection;
import com.spire.presentation.collections.MasterSlideCollection;
import com.spire.presentation.collections.SlideCollection;
import com.spire.presentation.packages.spragp;
import com.spire.presentation.packages.sprbjba;
import com.spire.presentation.packages.sprccba;
import com.spire.presentation.packages.sprdgca;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.spriia;
import com.spire.presentation.packages.sprjzaa;
import com.spire.presentation.packages.sprmpaa;
import com.spire.presentation.packages.sprnwba;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.sprrraa;
import com.spire.presentation.packages.sprvz;
import com.spire.presentation.packages.sprwmca;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxbca;
import com.spire.presentation.packages.sprxraa;
import com.spire.presentation.packages.sprxwaa;
import com.spire.presentation.packages.sprxxaa;
import com.spire.presentation.packages.sprzraa;
import java.util.ArrayList;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class sprbtaa {
    public static sprwvn spr_u2328__u25A4_(sprrraa pres) {
        int a;
        sprwvn a2 = new sprwvn();
        sprxwaa a3 = pres.spr_u2511__u322E__u20DE_();
        int n = a = 0;
        while (n < a3.spr_u2593__u00AC_()) {
            sprbtaa.spr_u2529__u25A4_(a2, a3.spr_u2534_(a++).spr_u00AC__u00AE_());
            n = a;
        }
        a3 = pres.spr_u250A__u3181_();
        int n2 = a = 0;
        while (n2 < a3.spr_u2593__u00AC_()) {
            sprbtaa.spr_u2529__u25A4_(a2, a3.spr_u2534_(a++).spr_u00AC__u00AE_());
            n2 = a;
        }
        return a2;
    }

    public static sprxraa spr_u2030__u25A4_(sprccba slide, int id) {
        return sprbtaa.spr_u2592__u25A5_(slide.spr_u00AC__u00AE_(), id);
    }

    public static spriia[] spr_u2588__u25A5_(sprrraa pres, boolean withMasters) {
        int a;
        sprxwaa a2;
        sprwvn a3 = new sprwvn();
        if (withMasters) {
            a2 = pres.spr_u2511__u322E__u20DE_();
            int n = a = 0;
            while (n < a2.spr_u2593__u00AC_()) {
                sprccba sprccba2 = a2.spr_u2534_(a);
                sprbtaa.spr_u2535__u25A4_(sprccba2.spr_u00AC__u00AE_(), a3);
                n = ++a;
            }
        }
        a2 = pres.spr_u250A__u3181_();
        int n = a = 0;
        while (n < a2.spr_u2593__u00AC_()) {
            sprxwaa sprxwaa2 = a2;
            sprbtaa.spr_u2551__u25A5_(sprxwaa2.spr_u2534_(a).spr_u3027__u322D__u20DF_(), a3);
            sprccba sprccba3 = sprxwaa2.spr_u2534_(a);
            sprbtaa.spr_u2535__u25A4_(sprccba3.spr_u00AC__u00AE_(), a3);
            n = ++a;
        }
        return (spriia[])sprovja.spr_u2509__u2444__uFEFF__u2014_((ArrayList)((ArrayList)sprwvn.spr_u233C__u2510_(a3)), spriia.class);
    }

    public static sprxraa spr_u233B__u25A4_(sprrraa pres, String altText) {
        sprxraa a;
        int a2;
        sprxwaa a3 = pres.spr_u2511__u322E__u20DE_();
        int n = a2 = 0;
        while (n < a3.spr_u2593__u00AC_()) {
            a = sprbtaa.spr_u2242__u25A4_(a3.spr_u2534_(a2), altText);
            if (a != null) {
                return a;
            }
            n = ++a2;
        }
        a3 = pres.spr_u250A__u3181_();
        int n2 = a2 = 0;
        while (n2 < a3.spr_u2593__u00AC_()) {
            a = sprbtaa.spr_u2242__u25A4_(a3.spr_u2534_(a2), altText);
            if (a != null) {
                return a;
            }
            n2 = ++a2;
        }
        return null;
    }

    private static /* synthetic */ void spr_u2579__u25A5_(spragp slist, sprxxaa shapes) {
        int a;
        int n = a = 0;
        while (n < shapes.spr_u2593__u00AC_()) {
            if (shapes.spr_u2534_(a) instanceof sprjzaa) {
                sprbtaa.spr_u2579__u25A5_(slist, ((sprjzaa)shapes.spr_u2534_(a)).spr_u00AC__u00AE_());
            } else {
                slist.spr_u257A__u00AC_(shapes.spr_u2534_(a).spr_u2544__u00B6_(), shapes.spr_u2534_(a));
            }
            n = ++a;
        }
    }

    public static sprxraa spr_u2242__u25A4_(sprccba slide, String altText) {
        return sprbtaa.spr_u2580__u25A5_(slide.spr_u00AC__u00AE_(), altText);
    }

    private static /* synthetic */ sprxraa spr_u2592__u25A5_(sprxxaa shapes, int id) {
        int a;
        int n = a = 0;
        while (n < shapes.spr_u2593__u00AC_()) {
            sprxraa a2;
            if (shapes.spr_u2534_(a).spr_u2544__u00B6_() == id) {
                return shapes.spr_u2534_(a);
            }
            if (shapes.spr_u2534_(a) instanceof sprjzaa && (a2 = sprbtaa.spr_u2592__u25A5_(((sprjzaa)shapes.spr_u2534_(a)).spr_u00AC__u00AE_(), id)) != null) {
                return a2;
            }
            n = ++a;
        }
        return null;
    }

    private static /* synthetic */ Shape spr_u253E__u25A5_(ShapeCollection shapes, String altText) {
        int a;
        int n = a = 0;
        while (n < shapes.getCount()) {
            Shape a2;
            Shape a3 = (Shape)shapes.get(a);
            if (sprraia.spr_u3004__u252B_((String)a3.getAlternativeText(), (String)altText) == 0) {
                return a3;
            }
            if (a3 instanceof GroupShape && (a2 = sprbtaa.spr_u253E__u25A5_(((GroupShape)a3).getShapes(), altText)) != null) {
                return a2;
            }
            n = ++a;
        }
        return null;
    }

    public static Shape spr_u2510__u25A4_(sprrbca pres, String altText) {
        int a;
        int a2;
        MasterSlideCollection a3 = pres.spr_u2511__u322E__u20DE_();
        int n = a2 = 0;
        while (n < a3.getCount()) {
            Shape a4 = sprbtaa.spr_u253E__u25A5_(((ActiveSlide)spresca.spr_u2527__u2158_((Object)a3.get(a2), sprwmca.class)).getShapes(), altText);
            if (a4 != null) {
                return a4;
            }
            n = ++a2;
        }
        SlideCollection a22 = pres.spr_u250A__u3181_();
        int n2 = a = 0;
        while (n2 < a22.getCount()) {
            Shape a5 = sprbtaa.spr_u253E__u25A5_(((ActiveSlide)spresca.spr_u2527__u2158_((Object)a22.get(a), sprnwba.class)).getShapes(), altText);
            if (a5 != null) {
                return a5;
            }
            n2 = ++a;
        }
        return null;
    }

    public static String spr_u2156__u201C_(String s) {
        int n = s.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 4 << 1;
        int cfr_ignored_0 = (2 ^ 5) << 4;
        int n4 = n2;
        int n5 = 2;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(s.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(s.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    private static /* synthetic */ void spr_u2551__u25A5_(sprmpaa holders, sprvz tframes) {
        int a;
        int n = a = 0;
        while (n < 8) {
            spriia a2 = (spriia)spresca.spr_u2527__u2158_((Object)holders.spr_u2534_(a), spriia.class);
            if (a2 != null) {
                tframes.spr_u3028__u00AC_((Object)a2);
            }
            n = ++a;
        }
    }

    private static /* synthetic */ void spr_u2535__u25A4_(sprxxaa shapes, sprvz tframes) {
        int a;
        int n = a = 0;
        while (n < shapes.spr_u2593__u00AC_()) {
            if (shapes.spr_u2534_(a) instanceof sprjzaa) {
                sprbtaa.spr_u2535__u25A4_(((sprjzaa)shapes.spr_u2534_(a)).spr_u00AC__u00AE_(), tframes);
            } else {
                sprzraa a2 = shapes.spr_u2534_(a).spr_u322B__u20E1__u253E_();
                if (a2 != null) {
                    tframes.spr_u3028__u00AC_((Object)a2);
                }
            }
            n = ++a;
        }
    }

    private static /* synthetic */ void spr_u251A__u25A5_(ShapeCollection shapes, sprvz tframes) {
        int a;
        int n = a = 0;
        while (n < shapes.getCount()) {
            if (shapes.get(a) instanceof GroupShape) {
                sprbtaa.spr_u251A__u25A5_(((GroupShape)shapes.get(a)).getShapes(), tframes);
            } else {
                sprxbca a2;
                sprbjba a3 = (sprbjba)spresca.spr_u2527__u2158_((Object)shapes.get(a), sprbjba.class);
                if (a3 != null) {
                    a2 = (sprxbca)((Object)spresca.spr_u2527__u2158_((Object)a3.spr_u322B__u20E1__u253E_(), sprxbca.class));
                    if (a2 != null) {
                        tframes.spr_u3028__u00AC_((Object)a2);
                    }
                } else {
                    sprdgca table = (sprdgca)spresca.spr_u2527__u2158_((Object)shapes.get(a), sprdgca.class);
                    if (table != null) {
                        int a4;
                        int n2 = a4 = 0;
                        while (n2 < table.getTableRows().getCount()) {
                            int a5;
                            int n3 = a5 = 0;
                            while (n3 < table.getColumnsList().getCount()) {
                                Cell a6 = table.getTableRows().get(a4).spr_u322C__u20DD__u3004_(a5);
                                if (a6.getTextFrame() != null) {
                                    tframes.spr_u3028__u00AC_((Object)a6.getTextFrame());
                                }
                                n3 = ++a5;
                            }
                            n2 = ++a4;
                        }
                    }
                }
            }
            n = ++a;
        }
    }

    private /* synthetic */ sprbtaa() {
    }

    public static sprxraa spr_u232D__u25A4_(sprrraa pres, int id) {
        int a;
        int a2;
        sprxwaa a3 = pres.spr_u2511__u322E__u20DE_();
        int n = a2 = 0;
        while (n < a3.spr_u2593__u00AC_()) {
            int n2 = a = 0;
            while (n2 < a3.spr_u2534_(a2).spr_u00AC__u00AE_().spr_u2593__u00AC_()) {
                if (!(a3.spr_u2534_(a2).spr_u00AC__u00AE_().spr_u2534_(a) instanceof sprjzaa) && a3.spr_u2534_(a2).spr_u00AC__u00AE_().spr_u2534_(a).spr_u2544__u00B6_() == id) {
                    return a3.spr_u2534_(a2).spr_u00AC__u00AE_().spr_u2534_(a);
                }
                n2 = ++a;
            }
            n = ++a2;
        }
        a3 = pres.spr_u250A__u3181_();
        int n3 = a2 = 0;
        while (n3 < a3.spr_u2593__u00AC_()) {
            if (a3.spr_u2534_(a2).spr_u25A7__u3181_()) {
                int n4 = a = 0;
                while (n4 < a3.spr_u2534_(a2).spr_u00AC__u00AE_().spr_u2593__u00AC_()) {
                    if (!(a3.spr_u2534_(a2).spr_u00AC__u00AE_().spr_u2534_(a) instanceof sprjzaa) && a3.spr_u2534_(a2).spr_u00AC__u00AE_().spr_u2534_(a).spr_u2544__u00B6_() == id) {
                        return a3.spr_u2534_(a2).spr_u00AC__u00AE_().spr_u2534_(a);
                    }
                    n4 = ++a;
                }
            }
            n3 = ++a2;
        }
        return null;
    }

    public static spriia[] spr_u2476__u25A4_(sprccba slide) {
        sprwvn a = new sprwvn();
        sprccba sprccba2 = slide;
        sprwvn sprwvn2 = a;
        sprbtaa.spr_u2551__u25A5_(sprccba2.spr_u3027__u322D__u20DF_(), sprwvn2);
        sprbtaa.spr_u2535__u25A4_(sprccba2.spr_u00AC__u00AE_(), a);
        return (spriia[])sprovja.spr_u2509__u2444__uFEFF__u2014_((ArrayList)((ArrayList)sprwvn.spr_u233C__u2510_(sprwvn2)), spriia.class);
    }

    public static sprxbca[] spr_u3028__u25A5_(sprrbca pres, boolean withMasters) {
        int a;
        MasterSlideCollection a2;
        sprwvn a3 = new sprwvn();
        if (withMasters) {
            a2 = pres.spr_u2511__u322E__u20DE_();
            int n = a = 0;
            while (n < a2.getCount()) {
                sprwmca sprwmca2 = (sprwmca)spresca.spr_u2527__u2158_((Object)a2.get(a), sprwmca.class);
                sprbtaa.spr_u251A__u25A5_(sprwmca2.getShapes(), a3);
                n = ++a;
            }
        }
        SlideCollection slides = pres.spr_u250A__u3181_();
        int n = a = 0;
        while (n < slides.getCount()) {
            ISlide iSlide = slides.get(a);
            sprbtaa.spr_u251A__u25A5_(iSlide.getShapes(), a3);
            n = ++a;
        }
        return (sprxbca[])sprovja.spr_u2509__u2444__uFEFF__u2014_((ArrayList)((ArrayList)sprwvn.spr_u233C__u2510_(a3)), sprxbca.class);
    }

    private static /* synthetic */ void spr_u2529__u25A4_(sprwvn slist, sprxxaa shapes) {
        int a;
        int n = a = 0;
        while (n < shapes.spr_u2593__u00AC_()) {
            sprxxaa sprxxaa2 = shapes;
            sprovja.spr_u2122__u2446__uFEFF__u2014_((sprwvn)slist, (Object)sprxxaa2.spr_u2534_(a));
            if (sprxxaa2.spr_u2534_(a) instanceof sprjzaa) {
                sprbtaa.spr_u2529__u25A4_(slist, ((sprjzaa)shapes.spr_u2534_(a)).spr_u00AC__u00AE_());
            }
            n = ++a;
        }
    }

    public static spragp spr_u2157__u25A5_(sprccba slide) {
        spragp spragp2 = new spragp();
        sprbtaa.spr_u2579__u25A5_(spragp2, slide.spr_u00AC__u00AE_());
        return spragp2;
    }

    public static spragp spr_u2509__u25A5_(sprrraa pres) {
        int a;
        spragp a2 = new spragp();
        sprxwaa a3 = pres.spr_u2511__u322E__u20DE_();
        int n = a = 0;
        while (n < a3.spr_u2593__u00AC_()) {
            sprbtaa.spr_u2579__u25A5_(a2, a3.spr_u2534_(a++).spr_u00AC__u00AE_());
            n = a;
        }
        a3 = pres.spr_u250A__u3181_();
        int n2 = a = 0;
        while (n2 < a3.spr_u2593__u00AC_()) {
            sprbtaa.spr_u2579__u25A5_(a2, a3.spr_u2534_(a++).spr_u00AC__u00AE_());
            n2 = a;
        }
        return a2;
    }

    private static /* synthetic */ sprxraa spr_u2580__u25A5_(sprxxaa shapes, String altText) {
        int a;
        int n = a = 0;
        while (n < shapes.spr_u2593__u00AC_()) {
            sprxraa a2;
            sprxraa a3 = shapes.spr_u2534_(a);
            if (sprraia.spr_u3004__u252B_((String)a3.spr_u252F__u25A4_(), (String)altText) == 0) {
                return a3;
            }
            if (a3 instanceof sprjzaa && (a2 = sprbtaa.spr_u2580__u25A5_(((sprjzaa)a3).spr_u00AC__u00AE_(), altText)) != null) {
                return a2;
            }
            n = ++a;
        }
        return null;
    }

    public static sprxbca[] spr_u2578__u25A5_(ActiveSlide slide) {
        sprwvn a;
        sprwvn sprwvn2 = a = new sprwvn();
        sprbtaa.spr_u251A__u25A5_(slide.getShapes(), sprwvn2);
        return (sprxbca[])sprovja.spr_u2509__u2444__uFEFF__u2014_((ArrayList)((ArrayList)sprwvn.spr_u233C__u2510_(sprwvn2)), sprxbca.class);
    }

    public static sprxraa spr_u233C__u25A4_(sprrraa pres, int id) {
        sprxraa a;
        int a2;
        sprxwaa a3 = pres.spr_u2511__u322E__u20DE_();
        int n = a2 = 0;
        while (n < a3.spr_u2593__u00AC_()) {
            a = sprbtaa.spr_u2030__u25A4_(a3.spr_u2534_(a2), id);
            if (a != null) {
                return a;
            }
            n = ++a2;
        }
        a3 = pres.spr_u250A__u3181_();
        int n2 = a2 = 0;
        while (n2 < a3.spr_u2593__u00AC_()) {
            a = sprbtaa.spr_u2030__u25A4_(a3.spr_u2534_(a2), id);
            if (a != null) {
                return a;
            }
            n2 = ++a2;
        }
        return null;
    }
}

