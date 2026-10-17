package com.spire.presentation.packages;

public final class sprbcs extends sprmtr {
   public static final boolean spr_u2031_ = !sprbcs.class.desiredAssertionStatus();

   private sprwvn spr_u201D_ = new sprwvn();

   public void spr_u2579__u2544_/* $VF was: spr╹╄ */(sprhtr sprhtr) {
      if (!spr_u2031_ && null == sprhtr) {
         throw new AssertionError();
      }

      int i = sprhtr.spr_u2526__u2544_/* $VF was: spr┦╄ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */();

      int a;
      for (int k = a = 0; k < i; k = a) {
         this.spr_u201D_.spr_u2512__u2510_/* $VF was: spr┒┐ */(sprhtr.spr_u2026_.spr_u2534_/* $VF was: spr┴ */(a++).spr_u2510__u2546_/* $VF was: spr┐╆ */());
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u21A1__u2545_/* $VF was: spr↡╅ */(spriba spriba) {
      sprcls a;
      if (!((a = this.spr_u2534__u2545_/* $VF was: spr┴╅ */().spr_u2042_/* $VF was: spr⁂ */().spr_u2531__u2556_/* $VF was: spr┱╖ */()) instanceof sprpks)) {
         int ax = this.spr_u201D_.size() / 3;
         int j = (this.spr_u2534__u2545_/* $VF was: spr┴╅ */().spr_u06E9__u2546_/* $VF was: spr۩╆ */() & 4294967295L) > 0L ? 1 : 0;
         double d0 = 1.0;
         double d1 = 0.0;
         spriba spribax;
         if (j != 0) {
            spribax = spriba;
            spriba.spr_u2159__u00AE_/* $VF was: spr⅙® */(new sprfat(1.0F, 1.0F, 1.0F, 0.0F));
            spriba.spr_u2018__u2122_/* $VF was: spr‘™ */(this.spr_u2534__u2545_/* $VF was: spr┴╅ */().spr_u06E9__u2546_/* $VF was: spr۩╆ */());
            double axx;
            d1 = (
                  (
                        d0 = Math.abs(
                              Math.cos(
                                 axx = this.spr_u2534__u2545_/* $VF was: spr┴╅ */().spr_u203B__u2122_/* $VF was: spr※™ */().spr_u250C__u00B6_/* $VF was: spr┌¶ */() / 60000.0 * Math.PI / 180.0
                              )
                           )
                           + Math.abs(Math.sin(axx))
                     )
                     - 1.0
               )
               / 2.0;
         } else {
            sprqgs sprqgs;
            if ((sprqgs = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprqgs.class)) != null) {
               spriba.spr_u2159__u00AE_/* $VF was: spr⅙® */(sprqgs.spr_u257F__u00AC_/* $VF was: spr╿¬ */());
            }

            try {
               spribax = spriba;
            } catch (Throwable throwable) {
               spriba.spr_u2018__u2122_/* $VF was: spr‘™ */(0L);
               spriba.spr_u2159__u00AE_/* $VF was: spr⅙® */(new sprfat(1.0F, 1.0F, 1.0F, 0.0F));
               throw throwable;
            }
         }

         try {
            spribax.spr_u25A0__u00AE_/* $VF was: spr■® */();

            try {
               int l = 0;

               while (l < ax) {
                  int k = l * 3;
                  sprfcs sprfcs = (sprfcs)this.spr_u201D_.get(k + 0);
                  sprfcs sprfcsx = (sprfcs)this.spr_u201D_.get(k + 1);
                  sprfcs sprfcsxx = (sprfcs)this.spr_u201D_.get(k + 2);
                  spraxr axx = this.spr_u2030__u2545_/* $VF was: spr‰╅ */(sprfcs);
                  spraxr axxx = this.spr_u2030__u2545_/* $VF was: spr‰╅ */(sprfcsx);
                  spraxr axxxx = this.spr_u2030__u2545_/* $VF was: spr‰╅ */(sprfcsxx);
                  double axxxxx = this.spr_u2534__u2545_/* $VF was: spr┴╅ */().spr_u203B__u2122_/* $VF was: spr※™ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */();
                  double d4 = this.spr_u2534__u2545_/* $VF was: spr┴╅ */().spr_u203B__u2122_/* $VF was: spr※™ */().spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2242__u2543_/* $VF was: spr≂╃ */();
                  double d5 = axxxxx / 2.0;
                  double d6 = d4 / 2.0;
                  if (j != 0) {
                     double axxxxxx = ((axx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + d5) / axxxxx + d1) / d0;
                     double axxxxxxx = ((axx.spr_u3181_() + d6) / d4 + d1) / d0;
                     spriba.spr_u2153__u00A9_/* $VF was: spr⅓© */(axxxxxx, axxxxxxx);
                  }

                  spriba.spr_u2588__u00AE_/* $VF was: spr█® */(axx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axx.spr_u3181_(), axx.spr_u253E__uFE3C_/* $VF was: spr┾︼ */());
                  if (j != 0) {
                     double d9 = ((axxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + d5) / axxxxx + d1) / d0;
                     double d11 = ((axxx.spr_u3181_() + d6) / d4 + d1) / d0;
                     spriba.spr_u2153__u00A9_/* $VF was: spr⅓© */(d9, d11);
                  }

                  spriba.spr_u2588__u00AE_/* $VF was: spr█® */(axxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxx.spr_u3181_(), axxx.spr_u253E__uFE3C_/* $VF was: spr┾︼ */());
                  if (j != 0) {
                     double d10 = ((axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + d5) / axxxxx + d1) / d0;
                     double d12 = ((axxxx.spr_u3181_() + d6) / d4 + d1) / d0;
                     spriba.spr_u2153__u00A9_/* $VF was: spr⅓© */(d10, d12);
                  }

                  double d13 = axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                  double d14 = axxxx.spr_u3181_();
                  l++;
                  spriba.spr_u2588__u00AE_/* $VF was: spr█® */(d13, d14, axxxx.spr_u253E__uFE3C_/* $VF was: spr┾︼ */());
               }
            } catch (Throwable throwable1) {
               spriba.spr_u2502__u00AE_/* $VF was: spr│® */();
               throw throwable1;
            }

            spribax = spriba;
            spriba.spr_u2502__u00AE_/* $VF was: spr│® */();
         } catch (Throwable throwable2) {
            spriba.spr_u2018__u2122_/* $VF was: spr‘™ */(0L);
            spriba.spr_u2159__u00AE_/* $VF was: spr⅙® */(new sprfat(1.0F, 1.0F, 1.0F, 0.0F));
            throw throwable2;
         }

         spribax.spr_u2018__u2122_/* $VF was: spr‘™ */(0L);
         spriba.spr_u2159__u00AE_/* $VF was: spr⅙® */(new sprfat(1.0F, 1.0F, 1.0F, 0.0F));
      }
   }

   public sprbcs(sprtks sprtks) {
      super(sprtks);
   }
}
