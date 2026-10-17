package com.spire.presentation.packages;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class sprnjk {
   private static Set spr_u2031_ = new HashSet(5);

   public static sprcom spr_u2522__u222F_/* $VF was: spr┢∯ */(spryye spryye, spridn spridn) throws IOException {
      if (spryye instanceof sprkik) {
         sprkhk sprkhk = (sprkhk)spryye;
         return new sprcom(
            new sprddm(sprdl.spr_u252A_, sprpen.spr_u2031_),
            new sprctm(
               sprkhk.spr_u2542__uFE3B_/* $VF was: spr╂︻ */(),
               sprkhk.spr_u2157__uFE34_/* $VF was: spr⅗︴ */(),
               sprkhk.spr_u2555__uFE3B_/* $VF was: spr╕︻ */(),
               sprkhk.spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
               sprkhk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
               sprkhk.spr_u2327__uFE3B_/* $VF was: spr⌧︻ */(),
               sprkhk.spr_u2023__uFE3B_/* $VF was: spr‣︻ */(),
               sprkhk.spr_u2542__u2046_/* $VF was: spr╂⁆ */()
            ),
            spridn
         );
      }

      if (spryye instanceof sprusk) {
         sprusk sprusk;
         sprmqk sprmqk = (sprusk = (sprusk)spryye).spr_u25D1_/* $VF was: spr◑ */();
         return new sprcom(
            new sprddm(sprbr.spr_u2339_, new sprxem(sprmqk.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmqk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprmqk.spr_u2584__u2020_/* $VF was: spr▄† */())),
            new sprktm(sprusk.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()),
            spridn
         );
      }

      if (spryye instanceof sprzuk) {
         sprqxk sprqxk;
         sprcgm sprcgm;
         int i;
         sprzuk sprzuk;
         if ((sprqxk = (sprzuk = (sprzuk)spryye).spr_u25D1_/* $VF was: spr◑ */()) == null) {
            sprcgm = new sprcgm(sprpen.spr_u2031_);
            i = sprzuk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().bitLength();
         } else {
            if (sprqxk instanceof sprbuk) {
               sprxum sprxum = new sprxum(
                  ((sprbuk)sprqxk).spr_u25D1__u222B_/* $VF was: spr◑∫ */(), ((sprbuk)sprqxk).spr_u2444__u222B_/* $VF was: spr⑄∫ */(), ((sprbuk)sprqxk).spr_u2153__u21C6_/* $VF was: spr⅓⇆ */()
               );
               sprlem sprlem;
               int j;
               int k;
               if (spr_u2031_.contains(sprxum.spr_u25D1__u222B_/* $VF was: spr◑∫ */())) {
                  j = 32;
                  sprlem = sprqo.spr_u00AE_;
                  k = j;
               } else {
                  boolean flag = sprzuk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().bitLength() > 256;
                  sprlem = flag ? sprdt.spr_u2018_ : sprdt.spr_uFE3B_;
                  j = flag ? 64 : 32;
                  k = j;
               }

               byte[] abyte1 = new byte[k];
               boolean flag1 = true;
               byte[] abyte = abyte1;
               spr_u203B__u2440_/* $VF was: spr※⑀ */(abyte1, j, 0, sprzuk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */());
               return new sprcom(new sprddm(sprlem, sprxum), new sprfvg(abyte));
            }

            if (sprqxk instanceof sprxrk) {
               sprcgm = new sprcgm(((sprxrk)sprqxk).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               i = sprqxk.spr_u2444__u00AC_/* $VF was: spr⑄¬ */().bitLength();
            } else {
               sprhfm sprhfm = new sprhfm(
                  sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
                  new sprfim(sprqxk.spr_u2584__u2020_/* $VF was: spr▄† */(), false),
                  sprqxk.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
                  sprqxk.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
                  sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */()
               );
               sprcgm = new sprcgm(sprhfm);
               i = sprqxk.spr_u2444__u00AC_/* $VF was: spr⑄¬ */().bitLength();
            }
         }

         spreuh spreuh = new sprzph().spr_u2545__u2013_/* $VF was: spr╅– */(sprqxk.spr_u2584__u2020_/* $VF was: spr▄† */(), sprzuk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */());
         sprdye sprdye = new sprdye(spreuh.spr_u2593__u203B_/* $VF was: spr▓※ */(false));
         return new sprcom(new sprddm(sprbr.spr_u21C6_, sprcgm), new spridm(i, sprzuk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */(), sprdye, sprcgm), spridn);
      } else if (spryye instanceof sprsfk) {
         sprsfk sprsfk = (sprsfk)spryye;
         return new sprcom(
            new sprddm(sprtu.spr_u2031_), new sprfvg(sprsfk.spr_u2018_/* $VF was: spr‘ */()), spridn, sprsfk.spr_u00A9__u2446_/* $VF was: spr©⑆ */().spr_u2018_/* $VF was: spr‘ */()
         );
      } else if (spryye instanceof spruek) {
         spruek spruek = (spruek)spryye;
         return new sprcom(
            new sprddm(sprtu.spr_u201D_), new sprfvg(spruek.spr_u2018_/* $VF was: spr‘ */()), spridn, spruek.spr_u00A9__u2446_/* $VF was: spr©⑆ */().spr_u2018_/* $VF was: spr‘ */()
         );
      } else if (spryye instanceof sprhzk) {
         sprhzk sprhzk = (sprhzk)spryye;
         return new sprcom(
            new sprddm(sprtu.spr_u203C_), new sprfvg(sprhzk.spr_u2018_/* $VF was: spr‘ */()), spridn, sprhzk.spr_u00A9__u2446_/* $VF was: spr©⑆ */().spr_u2018_/* $VF was: spr‘ */()
         );
      } else if (spryye instanceof sprbyk) {
         sprbyk sprbyk = (sprbyk)spryye;
         return new sprcom(
            new sprddm(sprtu.spr_u2020_), new sprfvg(sprbyk.spr_u2018_/* $VF was: spr‘ */()), spridn, sprbyk.spr_u00A9__u2446_/* $VF was: spr©⑆ */().spr_u2018_/* $VF was: spr‘ */()
         );
      } else {
         throw new IOException(sprbfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("$X6\u001d?\\=\\\"X;X=NoS IoO*^ Z!T5X+"));
      }
   }

   static {
      spr_u2031_.add(sprqo.spr_u2013_);
      spr_u2031_.add(sprqo.spr_uFE3C_);
      spr_u2031_.add(sprqo.spr_u224B_);
      spr_u2031_.add(sprqo.spr_u222E_);
      spr_u2031_.add(sprqo.spr_u203B_);
   }

   public static sprcom spr_u2122__u222F_/* $VF was: spr™∯ */(spryye spryye) throws IOException {
      return spr_u2522__u222F_/* $VF was: spr┢∯ */(spryye, null);
   }

   private static void spr_u203B__u2440_(byte[] arg0, int arg1, int arg2, java.math.BigInteger arg3) {
      byte[] recoveredValue0 = ((java.math.BigInteger)(arg3)).toByteArray();
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      if (recoveredValue2 >= arg1) {
         int recoveredValue3 = 0;
         int recoveredValue4 = (int)(recoveredValue3);
         int recoveredValue5 = (int)(0);
         looprecoveredValue6: while (true) {
            if (recoveredValue5 == arg1) {
               return;
            } else {
               int recoveredValue7 = (arg2 + recoveredValue4);
               int recoveredValue8 = recoveredValue1.length;
               int recoveredValue9 = (recoveredValue8 - 1);
               int recoveredValue10 = (recoveredValue9 - recoveredValue4);
               byte recoveredValue11 = recoveredValue1[recoveredValue10];
               int recoveredValue12 = recoveredValue4 + (1);
               arg0[recoveredValue7] = recoveredValue11;
               int recoveredValue13 = (int)(recoveredValue12);
               int recoveredValue14 = (int)(recoveredValue12);
               recoveredValue4 = recoveredValue13;
               recoveredValue5 = recoveredValue14;
               continue looprecoveredValue6;
            }
         }
      } else {
         byte[] recoveredValue15 = new byte[arg1];
         byte[] recoveredValue16 = recoveredValue15;
         int recoveredValue17 = recoveredValue16.length;
         int recoveredValue18 = recoveredValue1.length;
         int recoveredValue19 = (recoveredValue17 - recoveredValue18);
         int recoveredValue20 = recoveredValue1.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(recoveredValue16), (int)(recoveredValue19), (int)(recoveredValue20));
         byte[] recoveredValue21 = recoveredValue16;
         int recoveredValue22 = 0;
         int recoveredValue23 = (int)(recoveredValue22);
         int recoveredValue24 = (int)(0);
         looprecoveredValue25: while (true) {
            if (recoveredValue24 == arg1) {
               return;
            } else {
               int recoveredValue26 = (arg2 + recoveredValue23);
               int recoveredValue27 = recoveredValue21.length;
               int recoveredValue28 = (recoveredValue27 - 1);
               int recoveredValue29 = (recoveredValue28 - recoveredValue23);
               byte recoveredValue30 = recoveredValue21[recoveredValue29];
               int recoveredValue31 = recoveredValue23 + (1);
               arg0[recoveredValue26] = recoveredValue30;
               int recoveredValue32 = (int)(recoveredValue31);
               int recoveredValue33 = (int)(recoveredValue31);
               recoveredValue23 = recoveredValue32;
               recoveredValue24 = recoveredValue33;
               continue looprecoveredValue25;
            }
         }
      }
   }
}
