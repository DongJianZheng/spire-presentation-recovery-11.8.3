package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprcca;
import com.spire.presentation.packages.sprcrfa;
import com.spire.presentation.packages.sprgho;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprsnn;
import com.spire.presentation.packages.sprvrx;
public class sprztfa {
   public static void spr_u252F__u2019__uFEFF__u2014_/* $VF was: spr┯’﻿— */(sprcrfa sprcrfa, int i, int j, sprcca sprcca) {
      if (sprcrfa.spr_u2518__u250A_/* $VF was: spr┘┊ */() > j) {
         throw new sprawja(
            sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("G[MBiKHIIZ"),
            sprgho.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "=|\f4\u001bq\n`\bz\u000ex\f4\u000b{\u001d`\u0006yI}\u001a4\u0004{\u001bqI`\u0001u\u00074\u000fa\u0005xI|\f}\u000e|\u001d:"
            )
         );
      }

      if (sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */() > i) {
         throw new sprawja(
            sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("HTBMyHJUF"),
            sprgho.spr_u2156__u201C_/* $VF was: spr⅖“ */("=|\f4\u001bq\n`\bz\u000ex\f4\u001b}\u000e|\u001d4\u0000gIy\u0006f\f4\u001d|\bzIr\u001cx\u00054\u001e}\r`\u0001:")
         );
      }

      spr_u258E__u2019__uFEFF__u2014_/* $VF was: spr▎’﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprcca, 1, i, j);
   }

   public static void spr_u2528__u2019__uFEFF__u2014_/* $VF was: spr┨’﻿— */(sprcrfa sprcrfa, sprcca sprcca) {
      spr_u258E__u2019__uFEFF__u2014_/* $VF was: spr▎’﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprcca, 0, 0, 0);
   }

   private static /* synthetic */ void spr_u258E__u2019__uFEFF__u2014_(sprcrfa arg0, sprcca arg1, int arg2, int arg3, int arg4) {
        int n;
        int n2;
        int n3;
        if (arg1 == null) {
            throw new sprkyja(sprgho.spr_u2156__u201C_((String)"\u0019u\u001b`\u0000u\u0005D\u001b{\nq\u001ag\u0006f"));
        }
        if (arg0.spr_u222B__u00AC_() <= 0) {
            throw new sprawja(sprsnn.spr_u2156__u201C_((String)"OSK@zN~SABKR]"), sprgho.spr_u2156__u201C_((String)"@\u0001qId\u001b{\nq\u001ag\u0000z\u000e4\bf\fuIc\u0000p\u0001`Iy\u001cg\u001d4\u000bqId\u0006g\u0000`\u0000b\f4\bz\r4\u0004{\u001bqI`\u0001u\u00074Y:"));
        }
        if (arg0.spr_u2525__uFEFF__u2014_() <= 0) {
            throw new sprawja(sprsnn.spr_u2156__u201C_((String)"OSK@zN~SABKR]"), sprgho.spr_u2156__u201C_((String)"=|\f4\u0019f\u0006w\fg\u001a}\u0007sIu\u001bq\b4\u0001q\u0000s\u0001`Iy\u001cg\u001d4\u000bqId\u0006g\u0000`\u0000b\f4\bz\r4\u0004{\u001bqI`\u0001u\u00074Y:"));
        }
        if (arg0.spr_u2580__u2509_() < 0) {
            throw new sprawja(sprsnn.spr_u2156__u201C_((String)"OSK@zN~SABKR]"), sprgho.spr_u2156__u201C_((String)"=|\f4\u0019f\u0006w\fg\u001a}\u0007sIu\u001bq\b4\u0005q\u000f`Iy\u001cg\u001d4\u000bqId\u0006g\u0000`\u0000b\f:"));
        }
        if (arg0.spr_u250E__u250A_() < 0) {
            throw new sprawja(sprsnn.spr_u2156__u201C_((String)"OSK@zN~SABKR]"), sprgho.spr_u2156__u201C_((String)"@\u0001qId\u001b{\nq\u001ag\u0000z\u000e4\bf\fuI`\u0006dIy\u001cg\u001d4\u000bqId\u0006g\u0000`\u0000b\f:"));
        }
        sprvrx sprvrx2 = new sprvrx();
        if (arg2 == 1) {
            int n4;
            int n5;
            int n6;
            block32: {
                n6 = 0;
                sprcrfa sprcrfa2 = arg0;
                n3 = sprcrfa2.spr_u2518__u250A_();
                if (sprcrfa2.spr_u2525__uFEFF__u2014_() >= 8) {
                    n5 = n6 = 4;
                } else {
                    int n7 = n2 = arg0.spr_u250E__u250A_();
                    while (n7 < n3) {
                        n4 = n2 % 2;
                        if (n4 == 1) {
                            n5 = n6 = 4;
                            break block32;
                        }
                        int n8 = n2 % 4;
                        if (n8 == 2) {
                            n6 = 3;
                        } else {
                            n = n2 % 8;
                            if (n == 4) {
                                n6 = sprrgga.spr_u2042__u2022_((int)n6, (int)2);
                            } else if (n == 0) {
                                n6 = sprrgga.spr_u2042__u2022_((int)n6, (int)1);
                            }
                        }
                        n7 = ++n2;
                    }
                    n5 = n6;
                }
            }
            if (n5 == 4) {
                int n9 = n2 = 1;
                while (n9 < n3) {
                    int n10 = n2;
                    sprvrx2.spr_u3028__u00AC_((Object)new sprcrfa(0, n10, arg3, 1));
                    n9 = n2 += 2;
                }
                n3 = arg4;
            }
            if (n6 >= 3) {
                n2 = 0;
                int n11 = n4 = 2;
                while (n11 < n3) {
                    int n12 = n2++;
                    int n13 = n4;
                    sprvrx2.spr_u2328__u00A9_(n12, (Object)new sprcrfa(0, n13, arg3, 1));
                    n11 = n4 += 4;
                }
                n3 = arg4;
            }
            if (n6 >= 2) {
                n2 = 0;
                int n14 = n4 = 4;
                while (n14 < n3) {
                    int n15 = n2++;
                    int n16 = n4;
                    sprvrx2.spr_u2328__u00A9_(n15, (Object)new sprcrfa(0, n16, arg3, 1));
                    n14 = n4 += 8;
                }
                n3 = arg4;
            }
            if (n6 >= 1) {
                n2 = 0;
                int n17 = n4 = 0;
                while (n17 < n3) {
                    int n18 = n2++;
                    int n19 = n4;
                    sprvrx2.spr_u2328__u00A9_(n18, (Object)new sprcrfa(0, n19, arg3, 1));
                    n17 = n4 += 8;
                }
            }
        } else {
            sprvrx2.spr_u3028__u00AC_((Object)arg0.spr_u215C__u2530_());
        }
        sprvrx sprvrx3 = sprvrx2;
        while (sprvrx3.size() > 0) {
            try {
                ((sprcrfa)sprvrx2.spr_u232C__u00A9_(0)).spr_u258E__u201C__uFEFF__u2014_(arg0);
                sprvrx2.spr_u233B__u00A9_(0);
                arg1.spr_u2591__u2018_(arg0.spr_u215C__u2530_());
                sprvrx3 = sprvrx2;
            }
            catch (OutOfMemoryError outOfMemoryError) {
                sprvrx sprvrx4;
                sprcrfa sprcrfa3 = arg0;
                n3 = sprcrfa3.spr_u222B__u00AC_();
                n2 = sprcrfa3.spr_u2525__uFEFF__u2014_();
                if (n2 > 1) {
                    n2 /= 2;
                } else {
                    if (n3 == 1) {
                        throw outOfMemoryError;
                    }
                    n3 /= 2;
                }
                sprcrfa sprcrfa4 = new sprcrfa(arg0.spr_u2580__u2509_(), arg0.spr_u250E__u250A_(), n3, n2);
                sprcrfa sprcrfa5 = new sprcrfa();
                if (arg0.spr_u2525__uFEFF__u2014_() != n2) {
                    n = arg0.spr_u250E__u250A_() + n2;
                    sprcrfa5 = new sprcrfa(arg0.spr_u2580__u2509_(), n, n3, arg0.spr_u2525__uFEFF__u2014_() - n2);
                    sprvrx4 = sprvrx2;
                } else {
                    n = arg0.spr_u2580__u2509_() + n3;
                    sprcrfa5 = new sprcrfa(n, arg0.spr_u250E__u250A_(), arg0.spr_u222B__u00AC_() - n3, n2);
                    sprvrx4 = sprvrx2;
                }
                sprvrx4.spr_u2328__u00A9_(0, (Object)sprcrfa4.spr_u215C__u2530_());
                sprvrx sprvrx5 = sprvrx2;
                sprvrx3 = sprvrx5;
                sprvrx5.spr_u2328__u00A9_(1, (Object)sprcrfa5.spr_u215C__u2530_());
            }
        }
    }
}
