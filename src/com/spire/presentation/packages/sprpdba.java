package com.spire.presentation.packages;

public class sprpdba {
   public static sprwvn spr_u2590__u322F__u20E0_/* $VF was: spr▐㈯⃠ */(sprxaa sprxaa, sprvz sprvz, sprpeja sprpeja, float f) {
      if (sprvz == null) {
         return new sprwvn();
      }

      sprwvn sprwvn = new sprwvn();
      sprqrba a;
      sprqrba sprqrbax = a = (sprqrba)sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
      sprlmba ax = sprqrbax.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      sprvuba sprvuba = sprqrbax.spr_u2550__u2109_/* $VF was: spr═℉ */();
      sprdmba axx = ax.spr_u2247__u3004_/* $VF was: spr≇〄 */();
      sprdmba axxx = ax.spr_u2156__u3004_/* $VF was: spr⅖〄 */();
      sprmqja[] asprmqja = ax.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u233C__u2109_/* $VF was: spr⌼℉ */(ax.spr_u222E__u2026_/* $VF was: spr∮… */(), 3);
      double d0 = axxx.spr_u232E__u2018_/* $VF was: spr⌮‘ */() ? axxx.spr_u2021__u3004_/* $VF was: spr‡〄 */(axxx.spr_u2510__u00A9_/* $VF was: spr┐© */()) : axxx.spr_u2510__u00A9_/* $VF was: spr┐© */();
      double axxxx = axxx.spr_u232E__u2018_/* $VF was: spr⌮‘ */() ? axxx.spr_u2021__u3004_/* $VF was: spr‡〄 */(axxx.spr_u2551__u00A9_/* $VF was: spr║© */()) : axxx.spr_u2551__u00A9_/* $VF was: spr║© */();
      int axxxxx = axx.spr_u00AC_.size();
      if (ax.spr_u232E__u00B6_/* $VF was: spr⌮¶ */() == 50) {
         ax.spr_u253E__u00A7_/* $VF was: spr┾§ */(150);
      }

      float f1;
      float f2;
      float f10;
      if (axxxxx != 0 && ax.spr_u232E__u00B6_/* $VF was: spr⌮¶ */() != 0) {
         sprpeja sprpejax;
         if (ax.spr_u232E__u00B6_/* $VF was: spr⌮¶ */() - 100.0F < 0.0F) {
            f1 = sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / axxxxx * (ax.spr_u232E__u00B6_/* $VF was: spr⌮¶ */() / 100.0F);
            sprpejax = sprpeja;
         } else {
            f1 = sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / axxxxx * (ax.spr_u232E__u00B6_/* $VF was: spr⌮¶ */() - 100.0F) / ax.spr_u232E__u00B6_/* $VF was: spr⌮¶ */();
            sprpejax = sprpeja;
         }

         f2 = sprpejax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / axxxxx - f1;
         f10 = f;
      } else {
         f1 = 0.0F;
         f2 = 0.0F;
         f10 = f;
      }

      float axxxxxx;
      float f4 = axxxxxx = f10 - (float)(0.0 - axxxx) / (float)(d0 - axxxx) * sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      sprsuja sprsuja = com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();

      int axxxxxxx;
      for (int l = axxxxxxx = 0; l < sprvuba.size(); l = ++axxxxxxx) {
         sprloba axxxxxxxx;
         if ((axxxxxxxx = sprvuba.spr_u258A__u2109_/* $VF was: spr▊℉ */(axxxxxxx)).spr_u2554__u2026_/* $VF was: spr╔… */() != sprciba.spr_u203C_) {
            double axxxxxxxxx = axxxxxxxx.spr_u215F__u2026_/* $VF was: spr⅟… */();
            float f5 = sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f1 / 2.0F + (f2 + f1) * axxxxxxx;
            float axxxxxxxxxx = (float)Math.abs(axxxxxxxxx) / (float)(d0 - axxxx) * sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
            float f7;
            if (!axxxxxxxx.spr_u257D__u2026_/* $VF was: spr╽… */() && (a.spr_u222D_ == null || !a.spr_u222D_.contains(axxxxxxx))) {
               f7 = f4;
            } else {
               f7 = axxxxxx;
               f4 = axxxxxx;
            }

            int k = 0;
            byte b0;
            sprloba sprlobax;
            if (axxxxxxxxx > 0.0) {
               f7 -= axxxxxxxxxx;
               f4 -= axxxxxxxxxx;
               b0 = 0;
               sprlobax = axxxxxxxx;
            } else {
               f4 += axxxxxxxxxx;
               b0 = 1;
               sprlobax = axxxxxxxx;
            }

            if (sprlobax.spr_u257D__u2026_/* $VF was: spr╽… */() || a.spr_u222D_ != null && a.spr_u222D_.contains(axxxxxxx)) {
               b0 = 2;
            }

            if (axxxxxxxx.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2584__u00B6_/* $VF was: spr▄¶ */() == sprpbba.spr_u2031_) {
               axxxxxxxx.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2020__u2018_/* $VF was: spr†‘ */(asprmqja[b0]);
               axxxxxxxx.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2103__u00B6_/* $VF was: spr℃¶ */(asprmqja[b0]);
            }

            sprgeja sprgeja = new sprgeja(f5, f7, f2, axxxxxxxxxx);
            axxxxxxxx.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u257B__u3004_/* $VF was: spr╻〄 */(sprgeja);
            axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */()
               .spr_u257B__u3004_/* $VF was: spr╻〄 */(
                  new sprgeja(
                     f5,
                     f7,
                     f2 - axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F,
                     axxxxxxxxxx - axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F
                  )
               );
            sprsuja axxxxxxxxxxx;
            float axxxxxxxxxxxx;
            float f9;
            if (axxxxxxxx.spr_u257D__u2026_/* $VF was: spr╽… */() || a.spr_u222D_ != null && a.spr_u222D_.contains(axxxxxxx)) {
               double d3;
               int j1 = (d3 = axxxxxxxxx - 0.0) == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
               sprsuja sprsujax = new sprsuja();
               if (j1 > 0) {
                  sprsujax = new sprsuja(sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_());
                  axxxxxxxxxxx = sprsujax;
                  sprqrbax = a;
                  axxxxxxxxxxxx = sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */();
                  f9 = sprgeja.spr_u3181_();
               } else {
                  sprsujax = new sprsuja(sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */());
                  axxxxxxxxxxx = sprsujax;
                  sprqrbax = a;
                  axxxxxxxxxxxx = sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */();
                  f9 = sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */();
               }
            } else {
               double d4;
               int i1 = (d4 = axxxxxxxxx - 0.0) == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
               sprsuja sprsujaxx = new sprsuja();
               if (i1 > 0) {
                  sprsujaxx = new sprsuja(sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */());
                  axxxxxxxxxxx = sprsujaxx;
                  sprqrbax = a;
                  axxxxxxxxxxxx = sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */();
                  f9 = sprgeja.spr_u3181_();
               } else {
                  sprsujaxx = new sprsuja(sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_());
                  axxxxxxxxxxx = sprsujaxx;
                  sprqrbax = a;
                  axxxxxxxxxxxx = sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */();
                  f9 = sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */();
               }
            }

            if (sprqrbax.spr_u2585__u2103_/* $VF was: spr▅℃ */() && !sprsuja.spr_u250A__u2013_/* $VF was: spr┊– */()) {
               sprfvja sprfvja = new sprfvja(new sprpgja(sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 165, 165, 165)), 1.0F);
               sprxaa.spr_u258E__u00A7_/* $VF was: spr▎§ */(sprfvja, sprsuja, axxxxxxxxxxx);
            }

            sprsuja = new sprsuja(axxxxxxxxxxxx, f9);
            Object[] aobject1 = new Object[4];
            boolean flag = true;
            Object[] aobject = aobject1;
            aobject[0] = axxxxxxxxx;
            aobject[1] = sprgeja;
            aobject[2] = axx;
            aobject[3] = a;
            sprwvn.add(aobject);
         }
      }

      return sprwvn;
   }

   public static void spr_u2514__u322B__u20E1_/* $VF was: spr└㈫⃡ */(sprxaa sprxaa, sprspba sprspba, sprlmba sprlmba, sprgeja sprgeja, int i) {
      float a = sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      float f1 = sprspba.spr_u2530__u3004_/* $VF was: spr┰〄 */();
      sprgeja sprgejax = new sprgeja(sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_() + sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0F - f1 / 2.0F, a, f1);
      sprmqja[] asprmqja = sprlmba.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u233C__u2109_/* $VF was: spr⌼℉ */(sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */(), 3);
      sprdrja ax;
      (ax = new sprdrja()).spr_u2023__u250A_/* $VF was: spr‣┊ */(sprgejax);
      spricja spricja = new sprpgja(asprmqja[i]);
      sprxaa.spr_u2546__u00B6_/* $VF was: spr╆¶ */(spricja, ax);
      spricja.dispose();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u2551__u322F__u20E0_(com.spire.presentation.packages.sprxaa arg0, com.spire.presentation.packages.sprlmba arg1, com.spire.presentation.packages.sprwvn arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprwvn)(arg2)).size();
         if (recoveredValue2 >= recoveredValue4) {
            return;
         } else {
            java.lang.Object recoveredValue5 = ((com.spire.presentation.packages.sprwvn)(arg2)).get((int)(recoveredValue1));
            java.lang.Object[] recoveredValue6 = (java.lang.Object[])((java.lang.Object)(recoveredValue5));
            java.lang.Object[] recoveredValue7 = (java.lang.Object[])((java.lang.Object)(recoveredValue6));
            java.lang.Object[] recoveredValue8 = recoveredValue7;
            java.lang.Object recoveredValue9 = recoveredValue7[0];
            java.lang.Double recoveredValue10 = (java.lang.Double)((java.lang.Object)(recoveredValue9));
            double recoveredValue11 = ((java.lang.Double)(recoveredValue10)).doubleValue();
            double recoveredValue12 = recoveredValue11;
            java.lang.Object recoveredValue13 = recoveredValue8[1];
            com.spire.presentation.packages.sprgeja recoveredValue14 = (com.spire.presentation.packages.sprgeja)((java.lang.Object)(recoveredValue13));
            com.spire.presentation.packages.sprgeja recoveredValue15 = recoveredValue14;
            java.lang.Object recoveredValue16 = recoveredValue8[2];
            com.spire.presentation.packages.sprdmba recoveredValue17 = (com.spire.presentation.packages.sprdmba)((java.lang.Object)(recoveredValue16));
            com.spire.presentation.packages.sprdmba recoveredValue18 = recoveredValue17;
            java.lang.Object recoveredValue19 = recoveredValue8[3];
            com.spire.presentation.packages.sprqrba recoveredValue20 = (com.spire.presentation.packages.sprqrba)((java.lang.Object)(recoveredValue19));
            com.spire.presentation.packages.sprqrba recoveredValue21 = recoveredValue20;
            com.spire.presentation.packages.sprvuba recoveredValue22 = ((com.spire.presentation.packages.sprqrba)(recoveredValue20)).spr_u2550__u2109_();
            com.spire.presentation.packages.sprloba recoveredValue23 = ((com.spire.presentation.packages.sprvuba)(recoveredValue22)).spr_u258A__u2109_((int)(recoveredValue1));
            com.spire.presentation.packages.sprloba recoveredValue24 = recoveredValue23;
            com.spire.presentation.packages.sprctba recoveredValue25 = ((com.spire.presentation.packages.sprloba)(recoveredValue23)).spr_u251E__u2109_();
            com.spire.presentation.packages.sprctba recoveredValue26 = recoveredValue25;
            java.lang.String recoveredValue27 = ((com.spire.presentation.packages.sprctba)(recoveredValue25)).spr_u2440__u00AC_();
            java.lang.String recoveredValue28 = recoveredValue27;
            boolean recoveredValue29 = ((com.spire.presentation.packages.sprctba)(recoveredValue25)).spr_u257C__u00B6_();
            boolean recoveredValue30 = recoveredValue29;
            boolean recoveredValue31 = ((com.spire.presentation.packages.sprctba)(recoveredValue25)).spr_u2158__u00A7_();
            boolean recoveredValue32 = recoveredValue31;
            java.lang.Double recoveredValue33 = java.lang.Double.valueOf((double)(recoveredValue12));
            java.lang.String recoveredValue34 = com.spire.presentation.packages.sprilba.spr_u224B__u2102_((java.lang.Object)(recoveredValue33), (java.lang.String)(recoveredValue28), (boolean)(recoveredValue30));
            java.lang.String recoveredValue35 = recoveredValue34;
            java.lang.String recoveredValue44;
            joinrecoveredValue36: {
      if ((recoveredValue32 ? 1 : 0) == 0) {
               recoveredValue44 = (java.lang.String)(recoveredValue35);
               break joinrecoveredValue36;
            } else {
               java.lang.Double recoveredValue38 = java.lang.Double.valueOf((double)(recoveredValue12));
               java.lang.String recoveredValue39 = ((com.spire.presentation.packages.sprloba)(recoveredValue24)).spr_u2579__u2026_();
               boolean recoveredValue40 = ((com.spire.presentation.packages.sprloba)(recoveredValue24)).spr_u2447__u2026_();
               java.lang.String recoveredValue41 = com.spire.presentation.packages.sprilba.spr_u224B__u2102_((java.lang.Object)(recoveredValue38), (java.lang.String)(recoveredValue39), (boolean)(recoveredValue40));
               java.lang.String recoveredValue42 = recoveredValue41;
               recoveredValue44 = (java.lang.String)(recoveredValue42);
               break joinrecoveredValue36;
            }
            }
            com.spire.presentation.packages.sprkcba recoveredValue45 = ((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2528__u2026_();
            java.lang.String recoveredValue46 = com.spire.presentation.packages.sprilba.spr_u2507__u2102_((com.spire.presentation.packages.sprkcba)(recoveredValue45));
            java.lang.String recoveredValue47 = recoveredValue46;
            java.lang.String recoveredValue48 = "";
            java.lang.String recoveredValue49 = recoveredValue48;
            boolean recoveredValue50 = ((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2582__u2026_();
            java.lang.String recoveredValue61;
            joinrecoveredValue51: {
      if ((recoveredValue50 ? 1 : 0) == 0) {
               recoveredValue61 = (java.lang.String)(recoveredValue49);
               break joinrecoveredValue51;
            } else {
               java.lang.StringBuilder recoveredValue54 = new java.lang.StringBuilder();
               java.lang.StringBuilder recoveredValue55 = ((java.lang.StringBuilder)(recoveredValue54)).insert((int)(0), (java.lang.String)(recoveredValue49));
               java.lang.String recoveredValue56 = ((com.spire.presentation.packages.sprqrba)(recoveredValue21)).spr_u232D__uFEFF__u2014_();
               java.lang.StringBuilder recoveredValue57 = ((java.lang.StringBuilder)(recoveredValue55)).append((java.lang.String)(recoveredValue56));
               java.lang.String recoveredValue58 = ((java.lang.StringBuilder)(recoveredValue57)).toString();
               java.lang.String recoveredValue59 = recoveredValue58;
               recoveredValue61 = (java.lang.String)(recoveredValue59);
               break joinrecoveredValue51;
            }
            }
            boolean recoveredValue62 = ((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u25A1__u2026_();
            java.lang.String recoveredValue82;
            joinrecoveredValue63: {
      if ((recoveredValue62 ? 1 : 0) == 0) {
               recoveredValue82 = (java.lang.String)(recoveredValue61);
               break joinrecoveredValue63;
            } else {
               java.lang.String recoveredValue65 = "";
               if (((java.lang.Object)(recoveredValue61)) == ((java.lang.Object)(recoveredValue65))) {
                  java.lang.StringBuilder recoveredValue67 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue68 = ((java.lang.StringBuilder)(recoveredValue67)).insert((int)(0), (java.lang.String)(recoveredValue61));
                  java.lang.StringBuilder recoveredValue69 = ((java.lang.StringBuilder)(recoveredValue68)).append((java.lang.String)(recoveredValue44));
                  java.lang.String recoveredValue70 = ((java.lang.StringBuilder)(recoveredValue69)).toString();
                  java.lang.String recoveredValue71 = recoveredValue70;
                  recoveredValue82 = (java.lang.String)(recoveredValue71);
                  break joinrecoveredValue63;
               } else {
                  java.lang.StringBuilder recoveredValue74 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue75 = ((java.lang.StringBuilder)(recoveredValue74)).insert((int)(0), (java.lang.String)(recoveredValue61));
                  java.lang.String recoveredValue76 = ",";
                  java.lang.StringBuilder recoveredValue77 = ((java.lang.StringBuilder)(recoveredValue75)).append((java.lang.String)(recoveredValue76));
                  java.lang.StringBuilder recoveredValue78 = ((java.lang.StringBuilder)(recoveredValue77)).append((java.lang.String)(recoveredValue44));
                  java.lang.String recoveredValue79 = ((java.lang.StringBuilder)(recoveredValue78)).toString();
                  java.lang.String recoveredValue80 = recoveredValue79;
                  recoveredValue82 = (java.lang.String)(recoveredValue80);
                  break joinrecoveredValue63;
               }
            }
            }
            com.spire.presentation.packages.sprwjba recoveredValue83 = ((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u258A__u00A7_();
            com.spire.presentation.packages.sprwjba recoveredValue84 = recoveredValue83;
            com.spire.presentation.packages.sprwjba recoveredValue85 = ((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2585__u00A7_();
            com.spire.presentation.packages.sprwjba recoveredValue86 = recoveredValue85;
            com.spire.presentation.packages.sprtmba recoveredValue87 = ((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_();
            com.spire.presentation.packages.sprhhp recoveredValue88 = ((com.spire.presentation.packages.sprtmba)(recoveredValue87)).spr_u224B__u2018_();
            com.spire.presentation.packages.sprhhp recoveredValue89 = recoveredValue88;
            com.spire.presentation.packages.sprtmba recoveredValue90 = ((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_();
            com.spire.presentation.packages.sprmqja recoveredValue91 = ((com.spire.presentation.packages.sprtmba)(recoveredValue90)).spr_u2592__u00A7_();
            com.spire.presentation.packages.sprmqja recoveredValue92 = recoveredValue91;
            int recoveredValue93 = ((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u250C__u00B6_();
            int recoveredValue94 = recoveredValue93;
            int recoveredValue95 = ((com.spire.presentation.packages.sprlmba)(arg1)).spr_u232E__u00B6_();
            float recoveredValue96 = (float)(recoveredValue95);
            float recoveredValue97 = com.spire.presentation.packages.sprtkba.spr_u2026_;
            float recoveredValue98 = (recoveredValue96 * recoveredValue97);
            int recoveredValue99 = (int)(recoveredValue98);
            int recoveredValue100 = recoveredValue99;
            com.spire.presentation.packages.sprphja recoveredValue107 = new com.spire.presentation.packages.sprphja((float)(((float)(recoveredValue100))), (float)(((((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprlmba)(arg1)).spr_u25A6_()))).spr_u2525__uFEFF__u2014_()))) * 0.5F))));
            com.spire.presentation.packages.sprphja recoveredValue108 = recoveredValue107;
            com.spire.presentation.packages.sprlfja recoveredValue109 = com.spire.presentation.packages.sprzdba.spr_u2515__u2102_((com.spire.presentation.packages.sprxaa)(arg0), (java.lang.String)(recoveredValue82), (int)(recoveredValue94), (com.spire.presentation.packages.sprhhp)(recoveredValue89), (com.spire.presentation.packages.sprphja)(recoveredValue108), (com.spire.presentation.packages.sprwjba)(recoveredValue84), (com.spire.presentation.packages.sprwjba)(recoveredValue86));
            com.spire.presentation.packages.sprlfja recoveredValue110 = recoveredValue109;
            float recoveredValue111 = ((com.spire.presentation.packages.sprgeja)(recoveredValue15)).spr_u2546__uFEFF__u2014_();
            float recoveredValue112 = ((com.spire.presentation.packages.sprgeja)(recoveredValue15)).spr_u222B__u00AC_();
            float recoveredValue113 = (recoveredValue112 / 2.0F);
            float recoveredValue114 = (recoveredValue111 + recoveredValue113);
            int recoveredValue115 = ((com.spire.presentation.packages.sprlfja)(recoveredValue110)).spr_u222B__u00AC_();
            int recoveredValue116 = (recoveredValue115 / 2);
            float recoveredValue117 = (float)(recoveredValue116);
            float recoveredValue118 = (recoveredValue114 - recoveredValue117);
            float recoveredValue119 = recoveredValue118;
            float recoveredValue120 = 0.0F;
            com.spire.presentation.packages.sprdjba recoveredValue121 = ((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u258B__u2026_();
            com.spire.presentation.packages.sprdjba recoveredValue122 = recoveredValue121;
            int[] recoveredValue123 = com.spire.presentation.packages.spryzaa.spr_u2031_;
            int recoveredValue124 = ((com.spire.presentation.packages.sprdjba)(recoveredValue122)).ordinal();
            int recoveredValue125 = recoveredValue123[recoveredValue124];
            switch (recoveredValue125) {
               case 1: {
               float recoveredValue126 = (float)(recoveredValue120);
               com.spire.presentation.packages.sprgeja recoveredValue127 = (com.spire.presentation.packages.sprgeja)(recoveredValue15);
               looprecoveredValue128: while (true) {
                  if (0 != 0) {
                     float recoveredValue129 = (float)(recoveredValue126);
                     com.spire.presentation.packages.sprgeja recoveredValue130 = (com.spire.presentation.packages.sprgeja)(recoveredValue127);
                     recoveredValue126 = recoveredValue129;
                     recoveredValue127 = recoveredValue130;
                     continue looprecoveredValue128;
                  } else {
                     float recoveredValue131 = ((com.spire.presentation.packages.sprgeja)(recoveredValue127)).spr_u3181_();
                     float recoveredValue132 = ((com.spire.presentation.packages.sprgeja)(recoveredValue15)).spr_u2525__uFEFF__u2014_();
                     float recoveredValue133 = (recoveredValue132 / 2.0F);
                     float recoveredValue134 = (recoveredValue131 + recoveredValue133);
                     int recoveredValue135 = ((com.spire.presentation.packages.sprlfja)(recoveredValue110)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue136 = (recoveredValue135 / 2);
                     float recoveredValue137 = (float)(recoveredValue136);
                     float recoveredValue138 = (recoveredValue134 - recoveredValue137);
                     float recoveredValue139 = recoveredValue138;
                     com.spire.presentation.packages.sprtmba recoveredValue140 = ((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_();
                     com.spire.presentation.packages.sprpeja recoveredValue152 = new com.spire.presentation.packages.sprpeja((int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue119)))))), (int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue139)))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue110)).spr_u222B__u00AC_()))))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue110)).spr_u2525__uFEFF__u2014_()))))))));
                     ((com.spire.presentation.packages.sprtmba)(recoveredValue140)).spr_u00AE_ = recoveredValue152;
                     com.spire.presentation.packages.sprtmba recoveredValue153 = ((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_();
                     ((com.spire.presentation.packages.sprtmba)(recoveredValue153)).spr_u258A__u3004_();
                     com.spire.presentation.packages.sprgeja recoveredValue171 = new com.spire.presentation.packages.sprgeja((float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2546__uFEFF__u2014_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u3181_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u222B__u00AC_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2525__uFEFF__u2014_())))));
                     com.spire.presentation.packages.sprgeja recoveredValue172 = recoveredValue171;
                     com.spire.presentation.packages.sprgeja[] recoveredValue173 = new com.spire.presentation.packages.sprgeja[1];
                     ((java.lang.Object[])(recoveredValue173))[0] = recoveredValue172;
                     com.spire.presentation.packages.sprgeja[] recoveredValue174 = recoveredValue173;
                     ((com.spire.presentation.packages.sprlmba)(arg1)).spr_u2582__u3004_((com.spire.presentation.packages.sprgeja[])(recoveredValue174));
                     com.spire.presentation.packages.sprgeja recoveredValue175 = recoveredValue174[0];
                     com.spire.presentation.packages.sprgeja recoveredValue176 = recoveredValue175;
                     com.spire.presentation.packages.sprpeja recoveredValue186 = new com.spire.presentation.packages.sprpeja((int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue176)).spr_u2546__uFEFF__u2014_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue176)).spr_u3181_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue176)).spr_u222B__u00AC_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue176)).spr_u2525__uFEFF__u2014_())))));
                     com.spire.presentation.packages.sprpeja recoveredValue187 = recoveredValue186;
                     int recoveredValue188 = recoveredValue1 + (1);
                     com.spire.presentation.packages.sprilba.spr_u215C__u322B__u20E1_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprctba)(recoveredValue26), (com.spire.presentation.packages.sprpeja)(recoveredValue187), (java.lang.String)(recoveredValue82), (int)(recoveredValue94), (com.spire.presentation.packages.sprhhp)(recoveredValue89), (com.spire.presentation.packages.sprmqja)(recoveredValue92), (com.spire.presentation.packages.sprwjba)(recoveredValue84), (com.spire.presentation.packages.sprwjba)(recoveredValue86));
                     int recoveredValue189 = (int)(recoveredValue188);
                     int recoveredValue190 = (int)(recoveredValue188);
                     recoveredValue1 = recoveredValue189;
                     recoveredValue2 = recoveredValue190;
                     continue looprecoveredValue3;
                  }
               }
               }
               case 2: {
               int recoveredValue191 = (recoveredValue12 > 0.0D ? 1 : recoveredValue12 == 0.0D ? 0 : -1);
               float recoveredValue202;
               joinrecoveredValue192: {
         if (recoveredValue191 <= 0) {
                  float recoveredValue193 = ((com.spire.presentation.packages.sprgeja)(recoveredValue15)).spr_u3181_();
                  float recoveredValue194 = recoveredValue193;
                  recoveredValue202 = (float)(recoveredValue194);
                  break joinrecoveredValue192;
               } else {
                  float recoveredValue196 = ((com.spire.presentation.packages.sprgeja)(recoveredValue15)).spr_u2518__u250A_();
                  int recoveredValue197 = ((com.spire.presentation.packages.sprlfja)(recoveredValue110)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue198 = (float)(recoveredValue197);
                  float recoveredValue199 = (recoveredValue196 - recoveredValue198);
                  float recoveredValue200 = recoveredValue199;
                  recoveredValue202 = (float)(recoveredValue200);
                  break joinrecoveredValue192;
               }
               }
               com.spire.presentation.packages.sprtmba recoveredValue203 = ((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_();
               com.spire.presentation.packages.sprpeja recoveredValue215 = new com.spire.presentation.packages.sprpeja((int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue119)))))), (int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue202)))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue110)).spr_u222B__u00AC_()))))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue110)).spr_u2525__uFEFF__u2014_()))))))));
               ((com.spire.presentation.packages.sprtmba)(recoveredValue203)).spr_u00AE_ = recoveredValue215;
               com.spire.presentation.packages.sprtmba recoveredValue216 = ((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_();
               ((com.spire.presentation.packages.sprtmba)(recoveredValue216)).spr_u258A__u3004_();
               com.spire.presentation.packages.sprgeja recoveredValue234 = new com.spire.presentation.packages.sprgeja((float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2546__uFEFF__u2014_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u3181_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u222B__u00AC_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2525__uFEFF__u2014_())))));
               com.spire.presentation.packages.sprgeja recoveredValue235 = recoveredValue234;
               com.spire.presentation.packages.sprgeja[] recoveredValue236 = new com.spire.presentation.packages.sprgeja[1];
               ((java.lang.Object[])(recoveredValue236))[0] = recoveredValue235;
               com.spire.presentation.packages.sprgeja[] recoveredValue237 = recoveredValue236;
               ((com.spire.presentation.packages.sprlmba)(arg1)).spr_u2582__u3004_((com.spire.presentation.packages.sprgeja[])(recoveredValue237));
               com.spire.presentation.packages.sprgeja recoveredValue238 = recoveredValue237[0];
               com.spire.presentation.packages.sprgeja recoveredValue239 = recoveredValue238;
               com.spire.presentation.packages.sprpeja recoveredValue249 = new com.spire.presentation.packages.sprpeja((int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue239)).spr_u2546__uFEFF__u2014_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue239)).spr_u3181_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue239)).spr_u222B__u00AC_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue239)).spr_u2525__uFEFF__u2014_())))));
               com.spire.presentation.packages.sprpeja recoveredValue250 = recoveredValue249;
               int recoveredValue251 = recoveredValue1 + (1);
               com.spire.presentation.packages.sprilba.spr_u215C__u322B__u20E1_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprctba)(recoveredValue26), (com.spire.presentation.packages.sprpeja)(recoveredValue250), (java.lang.String)(recoveredValue82), (int)(recoveredValue94), (com.spire.presentation.packages.sprhhp)(recoveredValue89), (com.spire.presentation.packages.sprmqja)(recoveredValue92), (com.spire.presentation.packages.sprwjba)(recoveredValue84), (com.spire.presentation.packages.sprwjba)(recoveredValue86));
               int recoveredValue252 = (int)(recoveredValue251);
               int recoveredValue253 = (int)(recoveredValue251);
               recoveredValue1 = recoveredValue252;
               recoveredValue2 = recoveredValue253;
               continue looprecoveredValue3;
               }
               case 3: {
               int recoveredValue254 = (recoveredValue12 < 0.0D ? -1 : recoveredValue12 == 0.0D ? 0 : 1);
               float recoveredValue265;
               joinrecoveredValue255: {
         if (recoveredValue254 >= 0) {
                  float recoveredValue256 = ((com.spire.presentation.packages.sprgeja)(recoveredValue15)).spr_u3181_();
                  float recoveredValue257 = recoveredValue256;
                  recoveredValue265 = (float)(recoveredValue257);
                  break joinrecoveredValue255;
               } else {
                  float recoveredValue259 = ((com.spire.presentation.packages.sprgeja)(recoveredValue15)).spr_u2518__u250A_();
                  int recoveredValue260 = ((com.spire.presentation.packages.sprlfja)(recoveredValue110)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue261 = (float)(recoveredValue260);
                  float recoveredValue262 = (recoveredValue259 - recoveredValue261);
                  float recoveredValue263 = recoveredValue262;
                  recoveredValue265 = (float)(recoveredValue263);
                  break joinrecoveredValue255;
               }
               }
               com.spire.presentation.packages.sprtmba recoveredValue266 = ((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_();
               com.spire.presentation.packages.sprpeja recoveredValue278 = new com.spire.presentation.packages.sprpeja((int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue119)))))), (int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue265)))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue110)).spr_u222B__u00AC_()))))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue110)).spr_u2525__uFEFF__u2014_()))))))));
               ((com.spire.presentation.packages.sprtmba)(recoveredValue266)).spr_u00AE_ = recoveredValue278;
               com.spire.presentation.packages.sprtmba recoveredValue279 = ((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_();
               ((com.spire.presentation.packages.sprtmba)(recoveredValue279)).spr_u258A__u3004_();
               com.spire.presentation.packages.sprgeja recoveredValue297 = new com.spire.presentation.packages.sprgeja((float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2546__uFEFF__u2014_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u3181_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u222B__u00AC_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2525__uFEFF__u2014_())))));
               com.spire.presentation.packages.sprgeja recoveredValue298 = recoveredValue297;
               com.spire.presentation.packages.sprgeja[] recoveredValue299 = new com.spire.presentation.packages.sprgeja[1];
               ((java.lang.Object[])(recoveredValue299))[0] = recoveredValue298;
               com.spire.presentation.packages.sprgeja[] recoveredValue300 = recoveredValue299;
               ((com.spire.presentation.packages.sprlmba)(arg1)).spr_u2582__u3004_((com.spire.presentation.packages.sprgeja[])(recoveredValue300));
               com.spire.presentation.packages.sprgeja recoveredValue301 = recoveredValue300[0];
               com.spire.presentation.packages.sprgeja recoveredValue302 = recoveredValue301;
               com.spire.presentation.packages.sprpeja recoveredValue312 = new com.spire.presentation.packages.sprpeja((int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue302)).spr_u2546__uFEFF__u2014_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue302)).spr_u3181_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue302)).spr_u222B__u00AC_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue302)).spr_u2525__uFEFF__u2014_())))));
               com.spire.presentation.packages.sprpeja recoveredValue313 = recoveredValue312;
               int recoveredValue314 = recoveredValue1 + (1);
               com.spire.presentation.packages.sprilba.spr_u215C__u322B__u20E1_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprctba)(recoveredValue26), (com.spire.presentation.packages.sprpeja)(recoveredValue313), (java.lang.String)(recoveredValue82), (int)(recoveredValue94), (com.spire.presentation.packages.sprhhp)(recoveredValue89), (com.spire.presentation.packages.sprmqja)(recoveredValue92), (com.spire.presentation.packages.sprwjba)(recoveredValue84), (com.spire.presentation.packages.sprwjba)(recoveredValue86));
               int recoveredValue315 = (int)(recoveredValue314);
               int recoveredValue316 = (int)(recoveredValue314);
               recoveredValue1 = recoveredValue315;
               recoveredValue2 = recoveredValue316;
               continue looprecoveredValue3;
               }
               default: {
               int recoveredValue317 = (recoveredValue12 < 0.0D ? -1 : recoveredValue12 == 0.0D ? 0 : 1);
               float recoveredValue328;
               joinrecoveredValue318: {
         if (recoveredValue317 >= 0) {
                  float recoveredValue319 = ((com.spire.presentation.packages.sprgeja)(recoveredValue15)).spr_u3181_();
                  int recoveredValue320 = ((com.spire.presentation.packages.sprlfja)(recoveredValue110)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue321 = (float)(recoveredValue320);
                  float recoveredValue322 = (recoveredValue319 - recoveredValue321);
                  float recoveredValue323 = recoveredValue322;
                  recoveredValue328 = (float)(recoveredValue323);
                  break joinrecoveredValue318;
               } else {
                  float recoveredValue325 = ((com.spire.presentation.packages.sprgeja)(recoveredValue15)).spr_u2518__u250A_();
                  float recoveredValue326 = recoveredValue325;
                  recoveredValue328 = (float)(recoveredValue326);
                  break joinrecoveredValue318;
               }
               }
               com.spire.presentation.packages.sprtmba recoveredValue329 = ((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_();
               com.spire.presentation.packages.sprpeja recoveredValue341 = new com.spire.presentation.packages.sprpeja((int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue119)))))), (int)((com.spire.presentation.packages.sprtkba.spr_u2542__u322F__u20E0_((double)(((double)(recoveredValue328)))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue110)).spr_u222B__u00AC_()))))))), (int)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)((((com.spire.presentation.packages.sprlfja)(recoveredValue110)).spr_u2525__uFEFF__u2014_()))))))));
               ((com.spire.presentation.packages.sprtmba)(recoveredValue329)).spr_u00AE_ = recoveredValue341;
               com.spire.presentation.packages.sprtmba recoveredValue342 = ((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_();
               ((com.spire.presentation.packages.sprtmba)(recoveredValue342)).spr_u258A__u3004_();
               com.spire.presentation.packages.sprgeja recoveredValue360 = new com.spire.presentation.packages.sprgeja((float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2546__uFEFF__u2014_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u3181_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u222B__u00AC_())))), (float)(((float)((((com.spire.presentation.packages.sprpeja)((((com.spire.presentation.packages.sprtmba)((((com.spire.presentation.packages.sprctba)(recoveredValue26)).spr_u2503__u2109_()))).spr_uFE3C_))).spr_u2525__uFEFF__u2014_())))));
               com.spire.presentation.packages.sprgeja recoveredValue361 = recoveredValue360;
               com.spire.presentation.packages.sprgeja[] recoveredValue362 = new com.spire.presentation.packages.sprgeja[1];
               ((java.lang.Object[])(recoveredValue362))[0] = recoveredValue361;
               com.spire.presentation.packages.sprgeja[] recoveredValue363 = recoveredValue362;
               ((com.spire.presentation.packages.sprlmba)(arg1)).spr_u2582__u3004_((com.spire.presentation.packages.sprgeja[])(recoveredValue363));
               com.spire.presentation.packages.sprgeja recoveredValue364 = recoveredValue363[0];
               com.spire.presentation.packages.sprgeja recoveredValue365 = recoveredValue364;
               com.spire.presentation.packages.sprpeja recoveredValue375 = new com.spire.presentation.packages.sprpeja((int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue365)).spr_u2546__uFEFF__u2014_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue365)).spr_u3181_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue365)).spr_u222B__u00AC_())))), (int)(((int)((((com.spire.presentation.packages.sprgeja)(recoveredValue365)).spr_u2525__uFEFF__u2014_())))));
               com.spire.presentation.packages.sprpeja recoveredValue376 = recoveredValue375;
               int recoveredValue377 = recoveredValue1 + (1);
               com.spire.presentation.packages.sprilba.spr_u215C__u322B__u20E1_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprctba)(recoveredValue26), (com.spire.presentation.packages.sprpeja)(recoveredValue376), (java.lang.String)(recoveredValue82), (int)(recoveredValue94), (com.spire.presentation.packages.sprhhp)(recoveredValue89), (com.spire.presentation.packages.sprmqja)(recoveredValue92), (com.spire.presentation.packages.sprwjba)(recoveredValue84), (com.spire.presentation.packages.sprwjba)(recoveredValue86));
               int recoveredValue378 = (int)(recoveredValue377);
               int recoveredValue379 = (int)(recoveredValue377);
               recoveredValue1 = recoveredValue378;
               recoveredValue2 = recoveredValue379;
               continue looprecoveredValue3;
               }
            }
         }
      }
   }

   public static void spr_u2553__u322B__u20E1_/* $VF was: spr╓㈫⃡ */(sprvz sprvz) {
      if (sprvz != null) {
         sprqrba a;
         sprlmba ax;
         sprlmba sprlmbax = ax = (a = (sprqrba)sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u252C__u2103_/* $VF was: spr┬℃ */();
         sprdmba axx = sprlmbax.spr_u2156__u3004_/* $VF was: spr⅖〄 */();
         sprdmba axxx;
         sprdmba sprdmbaxx = axxx = sprlmbax.spr_u2247__u3004_/* $VF was: spr≇〄 */();
         sprdmbaxx.spr_u00AC_.clear();
         spruba spruba;
         if (sprdmbaxx.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u00B6_) {
            spruba = ax.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u257C__u00A7_/* $VF was: spr╼§ */();
         } else {
            spruba = ax.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u25A9__u00B6_/* $VF was: spr▩¶ */();
         }

         int axxxx;
         for (int k = axxxx = 0; k < spruba.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = axxxx) {
            sprfnba axxxxx;
            String s = sprilba.spr_u224B__u2102_/* $VF was: spr≋ℂ */(
               (axxxxx = (sprfnba)spruba.spr_u2534_/* $VF was: spr┴ */(axxxx)).spr_u00A9__u2018_/* $VF was: spr©‘ */(),
               axxxxx.spr_u2591__u2026_/* $VF was: spr░… */(),
               axxxxx.spr_u257C__u00B6_/* $VF was: spr╼¶ */()
            );
            axxxx++;
            axxx.spr_u00AC_.add(s);
         }

         sprvuba sprvuba = a.spr_u2550__u2109_/* $VF was: spr═℉ */();
         double d3 = -Double.MAX_VALUE;
         double d0 = Double.MAX_VALUE;
         double d1 = 0.0;

         int axxxxx;
         for (int l = axxxxx = 0; l < sprvuba.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l = ++axxxxx) {
            sprwka axxxxxx;
            if ((axxxxxx = sprvuba.spr_u2534_/* $VF was: spr┴ */(axxxxx)).spr_u2554__u2026_/* $VF was: spr╔… */() != sprciba.spr_u203C_) {
               double axxxxxxx = axxxxxx.spr_u215F__u2026_/* $VF was: spr⅟… */();
               double d4;
               if (!axxxxxx.spr_u257D__u2026_/* $VF was: spr╽… */() && (a.spr_u222D_ == null || !a.spr_u222D_.contains(axxxxx))) {
                  d1 += axxxxxxx;
                  d4 = d3;
               } else {
                  d1 = axxxxxxx;
                  d4 = d3;
               }

               if (d4 < d1) {
                  d3 = d1;
               }

               if (d0 > d1) {
                  d0 = d1;
               }
            }
         }

         if (axx.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
            axx.spr_u2524__u2026_/* $VF was: spr┤… */(d3);
            axx.spr_u322D__u20DF__u2026_/* $VF was: spr㈭⃟… */(true);
         }

         if (axx.spr_u2510__u2026_/* $VF was: spr┐… */()) {
            axx.spr_u201C__u2018_/* $VF was: spr“‘ */(d0);
            axx.spr_u2529__u2026_/* $VF was: spr┩… */(true);
         }
      }
   }
}
