package com.spire.presentation.packages;

@sprtea
public class sprxcp {
   private static final int spr_uFE3C_ = 0;
   private double spr_u2023_;
   private double spr_u2013_;
   private double spr_uFEFF__u2014_;
   private static final int spr_u00AC_ = 4;
   private double spr_uFE3B_;
   private static final int spr_u203B_ = 16;
   private static final int spr_u00A7_ = 1;
   private double spr_u2046_;
   private double spr_u2122_;
   private double spr_u2021_;
   private int spr_u2022_;
   private double spr_u00AE_;
   private double spr_u00A9_;
   private double spr_u2019_;
   private double spr_u00B6_;
   private static final int spr_u201C_ = 2;
   private double spr_u2018_;
   private static final int spr_u2020_ = 8;
   private double spr_u2026_;
   private double spr_u203C_;
   private double spr_u201D_;
   private double spr_u2031_;

   public static sprxcp spr_u25A1__u2520_/* $VF was: spr□┠ */(double d0) {
      double d1 = 0.0;
      double d2 = 0.0;
      if (d0 != 0.0) {
         double d3;
         d1 = sprrgga.spr_u2513__u2042__uFEFF__u2014_/* $VF was: spr┓⁂﻿— */(d3 = Math.PI - spryxp.spr_u2594__u2523_/* $VF was: spr▔┣ */(d0)) / 2.0;
         d2 = sprrgga.spr_u2023__u203B__uFEFF__u2014_/* $VF was: spr‣※﻿— */(d3) / 2.0;
      }

      return new sprxcp(1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, -d1, -d2, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0);
   }

   public double spr_u2518__u2528_/* $VF was: spr┘┨ */() {
      return this.spr_u203C_;
   }

   public void spr_u215F__u2520_/* $VF was: spr⅟┠ */(double d0, double d1, double d2) {
      if ((this.spr_u2022_ & 1) == 1) {
         this.spr_u2019_ += d0;
         this.spr_u2026_ += d1;
         this.spr_u2031_ += d2;
      } else {
         this.spr_u2019_ = d0;
         this.spr_u2026_ = d1;
         this.spr_u2031_ = d2;
         this.spr_u2022_ |= 1;
      }
   }

   public double spr_u2156__u2520_/* $VF was: spr⅖┠ */() {
      return this.spr_u2031_;
   }

   public void spr_u2514__u2528_/* $VF was: spr└┨ */(sprukp[] asprukp) {
      this.spr_u2536__u2528_/* $VF was: spr┶┨ */(asprukp, 0, asprukp.length);
   }

   @Override
   public String toString() {
      String s = sproxz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "M%K9\u0016n\u0007h\u001a5M'K9\u0016n\u0005h\u001a5M!K9\u0016n\u0003h\u001a5M#K9\u0016n\u0001h\u001a5M-K9\u0016n\u000fh\u001a5M$\u0006h\u001a5M$\u0007h\u001a5M$\u0004h\u001a5M$\u0005h\u001a5M$\u0002h\u001a5M$\u0003h"
      );
      Object[] aobject = new Object[16];
      boolean flag = true;
      aobject[0] = this.spr_u00B6_;
      aobject[1] = this.spr_u2013_;
      aobject[2] = this.spr_u201D_;
      aobject[3] = this.spr_u2018_;
      aobject[4] = this.spr_u00A9_;
      aobject[5] = this.spr_uFEFF__u2014_;
      aobject[6] = this.spr_u2021_;
      aobject[7] = this.spr_u2046_;
      aobject[8] = this.spr_u00AE_;
      aobject[9] = this.spr_u2023_;
      aobject[10] = this.spr_u2122_;
      aobject[11] = this.spr_uFE3B_;
      aobject[12] = this.spr_u2019_;
      aobject[13] = this.spr_u2026_;
      aobject[14] = this.spr_u2031_;
      aobject[15] = this.spr_u203C_;
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   public void spr_u2536__u2528_/* $VF was: spr┶┨ */(sprukp[] asprukp, int i, int j) {
      int k;
      if ((k = i + j) > asprukp.length) {
         k = asprukp.length;
      }

      int l;
      for (int i1 = l = i; i1 < k; i1 = l) {
         int j1 = l;
         sprukp sprukp = this.spr_u2154__u2520_/* $VF was: spr⅔┠ */(asprukp[l]);
         l++;
         asprukp[j1] = sprukp;
      }
   }

   public double spr_u2578__u2520_/* $VF was: spr╸┠ */() {
      return this.spr_u00A9_;
   }

   public sprxcp spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprxcp sprxcp = new sprxcp(
         this.spr_u00B6_,
         this.spr_u2013_,
         this.spr_u201D_,
         this.spr_u2018_,
         this.spr_u00A9_,
         this.spr_uFEFF__u2014_,
         this.spr_u2021_,
         this.spr_u2046_,
         this.spr_u00AE_,
         this.spr_u2023_,
         this.spr_u2122_,
         this.spr_uFE3B_,
         this.spr_u2019_,
         this.spr_u2026_,
         this.spr_u2031_,
         this.spr_u203C_
      );
      sprxcp.spr_u2022_ = this.spr_u2022_;
      return sprxcp;
   }

   public double spr_u254B__u2527_/* $VF was: spr╋┧ */() {
      return this.spr_u00B6_;
   }

   public double spr_u2554__u2528_/* $VF was: spr╔┨ */() {
      return this.spr_u2018_;
   }

   public double spr_u2505__u2527_/* $VF was: spr┅┧ */() {
      return this.spr_u2023_;
   }

   public double spr_u201D__u2521_/* $VF was: spr”┡ */() {
      return this.spr_u2046_;
   }

   public sprukp spr_u2154__u2520_/* $VF was: spr⅔┠ */(sprukp sprukp) {
      sprukp sprukpx = new sprukp(sprukp.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprukp.spr_u3181_(), sprukp.spr_u253E__uFE3C_/* $VF was: spr┾︼ */());
      int i = this.spr_u2022_;
      double d0 = sprukpx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double d1 = sprukpx.spr_u3181_();
      double d2 = sprukpx.spr_u253E__uFE3C_/* $VF was: spr┾︼ */();
      double d3 = (i & 24) == 0 ? 1.0 : sprrgga.spr_u215F__u252D_/* $VF was: spr⅟┭ */(d0 * this.spr_u2018_ + d1 * this.spr_u2046_ + d2 * this.spr_uFE3B_ + this.spr_u203C_);
      if (d3 == 0.0) {
         return new sprukp(d0, d1, d2);
      }

      sprukp sprukpxx;
      switch (i = i & 7) {
         case 1:
            sprukpxx = sprukpx = new sprukp(d0 + this.spr_u2019_, d1 + this.spr_u2026_, d2 + this.spr_u2031_);
            break;
         case 2:
            sprukpxx = sprukpx = new sprukp(d0 * this.spr_u00B6_, d1 * this.spr_uFEFF__u2014_, d2 * this.spr_u2122_);
            break;
         case 3:
            sprukpxx = sprukpx = new sprukp(d0 * this.spr_u00B6_ + this.spr_u2019_, d1 * this.spr_uFEFF__u2014_ + this.spr_u2026_, d2 * this.spr_u2122_ + this.spr_u2031_);
            break;
         case 4:
            sprukpxx = sprukpx = new sprukp(d1 * this.spr_u00A9_ + d2 * this.spr_u00AE_, d0 * this.spr_u2013_ + d2 * this.spr_u2023_, d0 * this.spr_u201D_ + d1 * this.spr_u2021_);
            break;
         case 5:
            sprukpxx = sprukpx = new sprukp(
               d1 * this.spr_u00A9_ + d2 * this.spr_u00AE_ + this.spr_u2019_, d0 * this.spr_u2013_ + d2 * this.spr_u2023_ + this.spr_u2026_, d0 * this.spr_u201D_ + d1 * this.spr_u2021_ + this.spr_u2031_
            );
            break;
         case 6:
            sprukpxx = sprukpx = new sprukp(
               d0 * this.spr_u00B6_ + d1 * this.spr_u00A9_ + d2 * this.spr_u00AE_,
               d0 * this.spr_u2013_ + d1 * this.spr_uFEFF__u2014_ + d2 * this.spr_u2023_,
               d0 * this.spr_u201D_ + d1 * this.spr_u2021_ + d2 * this.spr_u2122_
            );
            break;
         case 7:
            sprukpxx = sprukpx = new sprukp(
               d0 * this.spr_u00B6_ + d1 * this.spr_u00A9_ + d2 * this.spr_u00AE_ + this.spr_u2019_,
               d0 * this.spr_u2013_ + d1 * this.spr_uFEFF__u2014_ + d2 * this.spr_u2023_ + this.spr_u2026_,
               d0 * this.spr_u201D_ + d1 * this.spr_u2021_ + d2 * this.spr_u2122_ + this.spr_u2031_
            );
            break;
         default:
            spr_u2543__u2520_/* $VF was: spr╃┠ */();
         case 0:
            sprukpxx = sprukpx;
      }

      sprukpxx.spr_u233A__u00A9_/* $VF was: spr⌺© */(sprukpx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() / d3);
      sprukpx.spr_u2502__u00A9_/* $VF was: spr│© */(sprukpx.spr_u3181_() / d3);
      sprukpx.spr_u25D1__u2528_/* $VF was: spr◑┨ */(sprukpx.spr_u253E__uFE3C_/* $VF was: spr┾︼ */() / d3);
      return sprukpx;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u00B6_ = this.spr_uFEFF__u2014_ = this.spr_u2122_ = this.spr_u203C_ = 1.0;
      this.spr_u00A9_ = this.spr_u00AE_ = this.spr_u2019_ = this.spr_u2013_ = this.spr_u2023_ = this.spr_u2026_ = this.spr_u201D_ = this.spr_u2021_ = this.spr_u2031_ = this.spr_u2018_ = this.spr_u2046_ = this.spr_uFE3B_ = 0.0;
      this.spr_u2022_ = 0;
   }

   public double spr_u2242__u2528_/* $VF was: spr≂┨ */() {
      return this.spr_u2122_;
   }

   public double spr_u21AE__u2528_/* $VF was: spr↮┨ */() {
      return this.spr_u2021_;
   }

   public double spr_u2534__u2520_/* $VF was: spr┴┠ */() {
      return this.spr_u2013_;
   }

   public void spr_uFE3C__u2528_(com.spire.presentation.packages.sprxcp arg0) {
      if (!(arg0 != null)) {
         return;
      }
      int recoveredValue0 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprxcp)(arg0)).spr_u2022_;
      int recoveredValue3 = recoveredValue2;
      double recoveredValue4 = ((com.spire.presentation.packages.sprxcp)(arg0)).spr_u00B6_;
      double recoveredValue5 = recoveredValue4;
      double recoveredValue6 = ((com.spire.presentation.packages.sprxcp)(arg0)).spr_u00A9_;
      double recoveredValue7 = recoveredValue6;
      double recoveredValue8 = ((com.spire.presentation.packages.sprxcp)(arg0)).spr_u00AE_;
      double recoveredValue9 = recoveredValue8;
      double recoveredValue10 = ((com.spire.presentation.packages.sprxcp)(arg0)).spr_u2019_;
      double recoveredValue11 = recoveredValue10;
      double recoveredValue12 = ((com.spire.presentation.packages.sprxcp)(arg0)).spr_u2013_;
      double recoveredValue13 = recoveredValue12;
      double recoveredValue14 = ((com.spire.presentation.packages.sprxcp)(arg0)).spr_uFEFF__u2014_;
      double recoveredValue15 = recoveredValue14;
      double recoveredValue16 = ((com.spire.presentation.packages.sprxcp)(arg0)).spr_u2023_;
      double recoveredValue17 = recoveredValue16;
      double recoveredValue18 = ((com.spire.presentation.packages.sprxcp)(arg0)).spr_u2026_;
      double recoveredValue19 = recoveredValue18;
      double recoveredValue20 = ((com.spire.presentation.packages.sprxcp)(arg0)).spr_u201D_;
      double recoveredValue21 = recoveredValue20;
      double recoveredValue22 = ((com.spire.presentation.packages.sprxcp)(arg0)).spr_u2021_;
      double recoveredValue23 = recoveredValue22;
      double recoveredValue24 = ((com.spire.presentation.packages.sprxcp)(arg0)).spr_u2122_;
      double recoveredValue25 = recoveredValue24;
      double recoveredValue26 = ((com.spire.presentation.packages.sprxcp)(arg0)).spr_u2031_;
      double recoveredValue27 = recoveredValue26;
      double recoveredValue28 = ((com.spire.presentation.packages.sprxcp)(arg0)).spr_u2018_;
      double recoveredValue29 = recoveredValue28;
      double recoveredValue30 = ((com.spire.presentation.packages.sprxcp)(arg0)).spr_u2046_;
      double recoveredValue31 = recoveredValue30;
      double recoveredValue32 = ((com.spire.presentation.packages.sprxcp)(arg0)).spr_uFE3B_;
      double recoveredValue33 = recoveredValue32;
      double recoveredValue34 = ((com.spire.presentation.packages.sprxcp)(arg0)).spr_u203C_;
      double recoveredValue35 = recoveredValue34;
      int recoveredValue36 = (recoveredValue1 & 17);
      if (recoveredValue36 == 0) {
         ((com.spire.presentation.packages.sprxcp)(this)).spr_u2019_ = recoveredValue11;
         ((com.spire.presentation.packages.sprxcp)(this)).spr_u2026_ = recoveredValue19;
         ((com.spire.presentation.packages.sprxcp)(this)).spr_u2031_ = recoveredValue27;
         ((com.spire.presentation.packages.sprxcp)(this)).spr_u203C_ = recoveredValue35;
         int recoveredValue37 = (recoveredValue1 & 6);
         int recoveredValue38 = recoveredValue37;
         switch (recoveredValue37) {
            case 0: {
            com.spire.presentation.packages.sprxcp recoveredValue39 = (com.spire.presentation.packages.sprxcp)(this);
            looprecoveredValue40: while (true) {
               if (!(0 != 0)) {
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_ = recoveredValue5;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_ = recoveredValue13;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_ = recoveredValue21;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_ = recoveredValue29;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_ = recoveredValue7;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_ = recoveredValue15;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_ = recoveredValue23;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_ = recoveredValue31;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_ = recoveredValue9;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_ = recoveredValue17;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_ = recoveredValue25;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_ = recoveredValue33;
                  int recoveredValue41 = ((com.spire.presentation.packages.sprxcp)(recoveredValue39)).spr_u2022_;
                  int recoveredValue42 = (recoveredValue41 | recoveredValue3);
                  ((com.spire.presentation.packages.sprxcp)(recoveredValue39)).spr_u2022_ = recoveredValue42;
                  return;
               }
               com.spire.presentation.packages.sprxcp recoveredValue43 = (com.spire.presentation.packages.sprxcp)(recoveredValue39);
               recoveredValue39 = recoveredValue43;
               continue looprecoveredValue40;
            }
            }
            case 1: case 3: case 5: case 7: case 8: case 9: case 11: case 13: default: {
            com.spire.presentation.packages.sprxcp.spr_u2543__u2520_();
            this.spr_u2582__u2527_();
            return;
            }
            case 2: {
            double recoveredValue44 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_;
            double recoveredValue45 = recoveredValue44;
            double recoveredValue46 = (recoveredValue44 * recoveredValue5);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_ = recoveredValue46;
            double recoveredValue47 = (recoveredValue45 * recoveredValue13);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_ = recoveredValue47;
            double recoveredValue48 = (recoveredValue45 * recoveredValue21);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_ = recoveredValue48;
            double recoveredValue49 = (recoveredValue45 * recoveredValue29);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_ = recoveredValue49;
            double recoveredValue50 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_;
            double recoveredValue51 = recoveredValue50;
            double recoveredValue52 = (recoveredValue50 * recoveredValue7);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_ = recoveredValue52;
            double recoveredValue53 = (recoveredValue51 * recoveredValue15);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_ = recoveredValue53;
            double recoveredValue54 = (recoveredValue51 * recoveredValue23);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_ = recoveredValue54;
            double recoveredValue55 = (recoveredValue51 * recoveredValue31);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_ = recoveredValue55;
            double recoveredValue56 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_;
            double recoveredValue57 = recoveredValue56;
            double recoveredValue58 = (recoveredValue56 * recoveredValue9);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_ = recoveredValue58;
            double recoveredValue59 = (recoveredValue57 * recoveredValue17);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_ = recoveredValue59;
            double recoveredValue60 = (recoveredValue57 * recoveredValue25);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_ = recoveredValue60;
            double recoveredValue61 = (recoveredValue57 * recoveredValue33);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_ = recoveredValue61;
            this.spr_u2582__u2527_();
            return;
            }
            case 4: {
            double recoveredValue62 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_;
            double recoveredValue63 = recoveredValue62;
            double recoveredValue64 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_;
            double recoveredValue65 = recoveredValue64;
            double recoveredValue66 = (recoveredValue63 * recoveredValue7);
            double recoveredValue67 = (recoveredValue65 * recoveredValue9);
            double recoveredValue68 = (recoveredValue66 + recoveredValue67);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_ = recoveredValue68;
            double recoveredValue69 = (recoveredValue63 * recoveredValue15);
            double recoveredValue70 = (recoveredValue65 * recoveredValue17);
            double recoveredValue71 = (recoveredValue69 + recoveredValue70);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_ = recoveredValue71;
            double recoveredValue72 = (recoveredValue63 * recoveredValue23);
            double recoveredValue73 = (recoveredValue65 * recoveredValue25);
            double recoveredValue74 = (recoveredValue72 + recoveredValue73);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_ = recoveredValue74;
            double recoveredValue75 = (recoveredValue63 * recoveredValue31);
            double recoveredValue76 = (recoveredValue65 * recoveredValue33);
            double recoveredValue77 = (recoveredValue75 + recoveredValue76);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_ = recoveredValue77;
            double recoveredValue78 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_;
            double recoveredValue79 = recoveredValue78;
            double recoveredValue80 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_;
            double recoveredValue81 = recoveredValue80;
            double recoveredValue82 = (recoveredValue79 * recoveredValue5);
            double recoveredValue83 = (recoveredValue81 * recoveredValue9);
            double recoveredValue84 = (recoveredValue82 + recoveredValue83);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_ = recoveredValue84;
            double recoveredValue85 = (recoveredValue79 * recoveredValue13);
            double recoveredValue86 = (recoveredValue81 * recoveredValue17);
            double recoveredValue87 = (recoveredValue85 + recoveredValue86);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_ = recoveredValue87;
            double recoveredValue88 = (recoveredValue79 * recoveredValue21);
            double recoveredValue89 = (recoveredValue81 * recoveredValue25);
            double recoveredValue90 = (recoveredValue88 + recoveredValue89);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_ = recoveredValue90;
            double recoveredValue91 = (recoveredValue79 * recoveredValue29);
            double recoveredValue92 = (recoveredValue81 * recoveredValue33);
            double recoveredValue93 = (recoveredValue91 + recoveredValue92);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_ = recoveredValue93;
            double recoveredValue94 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_;
            double recoveredValue95 = recoveredValue94;
            double recoveredValue96 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_;
            double recoveredValue97 = recoveredValue96;
            double recoveredValue98 = (recoveredValue95 * recoveredValue5);
            double recoveredValue99 = (recoveredValue97 * recoveredValue7);
            double recoveredValue100 = (recoveredValue98 + recoveredValue99);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_ = recoveredValue100;
            double recoveredValue101 = (recoveredValue95 * recoveredValue13);
            double recoveredValue102 = (recoveredValue97 * recoveredValue15);
            double recoveredValue103 = (recoveredValue101 + recoveredValue102);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_ = recoveredValue103;
            double recoveredValue104 = (recoveredValue95 * recoveredValue21);
            double recoveredValue105 = (recoveredValue97 * recoveredValue23);
            double recoveredValue106 = (recoveredValue104 + recoveredValue105);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_ = recoveredValue106;
            double recoveredValue107 = (recoveredValue95 * recoveredValue29);
            double recoveredValue108 = (recoveredValue97 * recoveredValue31);
            double recoveredValue109 = (recoveredValue107 + recoveredValue108);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_ = recoveredValue109;
            this.spr_u2582__u2527_();
            return;
            }
            case 6: {
            double recoveredValue110 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_;
            double recoveredValue111 = recoveredValue110;
            double recoveredValue112 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_;
            double recoveredValue113 = recoveredValue112;
            double recoveredValue114 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_;
            double recoveredValue115 = recoveredValue114;
            double recoveredValue116 = (recoveredValue111 * recoveredValue5);
            double recoveredValue117 = (recoveredValue113 * recoveredValue7);
            double recoveredValue118 = (recoveredValue116 + recoveredValue117);
            double recoveredValue119 = (recoveredValue115 * recoveredValue9);
            double recoveredValue120 = (recoveredValue118 + recoveredValue119);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_ = recoveredValue120;
            double recoveredValue121 = (recoveredValue111 * recoveredValue13);
            double recoveredValue122 = (recoveredValue113 * recoveredValue15);
            double recoveredValue123 = (recoveredValue121 + recoveredValue122);
            double recoveredValue124 = (recoveredValue115 * recoveredValue17);
            double recoveredValue125 = (recoveredValue123 + recoveredValue124);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_ = recoveredValue125;
            double recoveredValue126 = (recoveredValue111 * recoveredValue21);
            double recoveredValue127 = (recoveredValue113 * recoveredValue23);
            double recoveredValue128 = (recoveredValue126 + recoveredValue127);
            double recoveredValue129 = (recoveredValue115 * recoveredValue25);
            double recoveredValue130 = (recoveredValue128 + recoveredValue129);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_ = recoveredValue130;
            double recoveredValue131 = (recoveredValue111 * recoveredValue29);
            double recoveredValue132 = (recoveredValue113 * recoveredValue31);
            double recoveredValue133 = (recoveredValue131 + recoveredValue132);
            double recoveredValue134 = (recoveredValue115 * recoveredValue33);
            double recoveredValue135 = (recoveredValue133 + recoveredValue134);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_ = recoveredValue135;
            double recoveredValue136 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_;
            double recoveredValue137 = recoveredValue136;
            double recoveredValue138 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_;
            double recoveredValue139 = recoveredValue138;
            double recoveredValue140 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_;
            double recoveredValue141 = recoveredValue140;
            double recoveredValue142 = (recoveredValue137 * recoveredValue5);
            double recoveredValue143 = (recoveredValue139 * recoveredValue7);
            double recoveredValue144 = (recoveredValue142 + recoveredValue143);
            double recoveredValue145 = (recoveredValue141 * recoveredValue9);
            double recoveredValue146 = (recoveredValue144 + recoveredValue145);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_ = recoveredValue146;
            double recoveredValue147 = (recoveredValue137 * recoveredValue13);
            double recoveredValue148 = (recoveredValue139 * recoveredValue15);
            double recoveredValue149 = (recoveredValue147 + recoveredValue148);
            double recoveredValue150 = (recoveredValue141 * recoveredValue17);
            double recoveredValue151 = (recoveredValue149 + recoveredValue150);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_ = recoveredValue151;
            double recoveredValue152 = (recoveredValue137 * recoveredValue21);
            double recoveredValue153 = (recoveredValue139 * recoveredValue23);
            double recoveredValue154 = (recoveredValue152 + recoveredValue153);
            double recoveredValue155 = (recoveredValue141 * recoveredValue25);
            double recoveredValue156 = (recoveredValue154 + recoveredValue155);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_ = recoveredValue156;
            double recoveredValue157 = (recoveredValue137 * recoveredValue29);
            double recoveredValue158 = (recoveredValue139 * recoveredValue31);
            double recoveredValue159 = (recoveredValue157 + recoveredValue158);
            double recoveredValue160 = (recoveredValue141 * recoveredValue33);
            double recoveredValue161 = (recoveredValue159 + recoveredValue160);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_ = recoveredValue161;
            double recoveredValue162 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_;
            double recoveredValue163 = recoveredValue162;
            double recoveredValue164 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_;
            double recoveredValue165 = recoveredValue164;
            double recoveredValue166 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_;
            double recoveredValue167 = recoveredValue166;
            double recoveredValue168 = (recoveredValue163 * recoveredValue5);
            double recoveredValue169 = (recoveredValue165 * recoveredValue7);
            double recoveredValue170 = (recoveredValue168 + recoveredValue169);
            double recoveredValue171 = (recoveredValue167 * recoveredValue9);
            double recoveredValue172 = (recoveredValue170 + recoveredValue171);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_ = recoveredValue172;
            double recoveredValue173 = (recoveredValue163 * recoveredValue13);
            double recoveredValue174 = (recoveredValue165 * recoveredValue15);
            double recoveredValue175 = (recoveredValue173 + recoveredValue174);
            double recoveredValue176 = (recoveredValue167 * recoveredValue17);
            double recoveredValue177 = (recoveredValue175 + recoveredValue176);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_ = recoveredValue177;
            double recoveredValue178 = (recoveredValue163 * recoveredValue21);
            double recoveredValue179 = (recoveredValue165 * recoveredValue23);
            double recoveredValue180 = (recoveredValue178 + recoveredValue179);
            double recoveredValue181 = (recoveredValue167 * recoveredValue25);
            double recoveredValue182 = (recoveredValue180 + recoveredValue181);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_ = recoveredValue182;
            double recoveredValue183 = (recoveredValue163 * recoveredValue29);
            double recoveredValue184 = (recoveredValue165 * recoveredValue31);
            double recoveredValue185 = (recoveredValue183 + recoveredValue184);
            double recoveredValue186 = (recoveredValue167 * recoveredValue33);
            double recoveredValue187 = (recoveredValue185 + recoveredValue186);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_ = recoveredValue187;
            this.spr_u2582__u2527_();
            return;
            }
            case 10: {
            double recoveredValue188 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_;
            double recoveredValue189 = recoveredValue188;
            double recoveredValue190 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_;
            double recoveredValue191 = recoveredValue190;
            double recoveredValue192 = (recoveredValue189 * recoveredValue5);
            double recoveredValue193 = (recoveredValue191 * recoveredValue11);
            double recoveredValue194 = (recoveredValue192 + recoveredValue193);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_ = recoveredValue194;
            double recoveredValue195 = (recoveredValue189 * recoveredValue13);
            double recoveredValue196 = (recoveredValue191 * recoveredValue19);
            double recoveredValue197 = (recoveredValue195 + recoveredValue196);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_ = recoveredValue197;
            double recoveredValue198 = (recoveredValue189 * recoveredValue21);
            double recoveredValue199 = (recoveredValue191 * recoveredValue27);
            double recoveredValue200 = (recoveredValue198 + recoveredValue199);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_ = recoveredValue200;
            double recoveredValue201 = (recoveredValue189 * recoveredValue29);
            double recoveredValue202 = (recoveredValue191 * recoveredValue35);
            double recoveredValue203 = (recoveredValue201 + recoveredValue202);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_ = recoveredValue203;
            double recoveredValue204 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_;
            double recoveredValue205 = recoveredValue204;
            double recoveredValue206 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_;
            double recoveredValue207 = recoveredValue206;
            double recoveredValue208 = (recoveredValue205 * recoveredValue7);
            double recoveredValue209 = (recoveredValue207 * recoveredValue11);
            double recoveredValue210 = (recoveredValue208 + recoveredValue209);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_ = recoveredValue210;
            double recoveredValue211 = (recoveredValue205 * recoveredValue15);
            double recoveredValue212 = (recoveredValue207 * recoveredValue19);
            double recoveredValue213 = (recoveredValue211 + recoveredValue212);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_ = recoveredValue213;
            double recoveredValue214 = (recoveredValue205 * recoveredValue23);
            double recoveredValue215 = (recoveredValue207 * recoveredValue27);
            double recoveredValue216 = (recoveredValue214 + recoveredValue215);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_ = recoveredValue216;
            double recoveredValue217 = (recoveredValue205 * recoveredValue31);
            double recoveredValue218 = (recoveredValue207 * recoveredValue35);
            double recoveredValue219 = (recoveredValue217 + recoveredValue218);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_ = recoveredValue219;
            double recoveredValue220 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_;
            double recoveredValue221 = recoveredValue220;
            double recoveredValue222 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_;
            double recoveredValue223 = recoveredValue222;
            double recoveredValue224 = (recoveredValue221 * recoveredValue9);
            double recoveredValue225 = (recoveredValue223 * recoveredValue11);
            double recoveredValue226 = (recoveredValue224 + recoveredValue225);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_ = recoveredValue226;
            double recoveredValue227 = (recoveredValue221 * recoveredValue17);
            double recoveredValue228 = (recoveredValue223 * recoveredValue19);
            double recoveredValue229 = (recoveredValue227 + recoveredValue228);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_ = recoveredValue229;
            double recoveredValue230 = (recoveredValue221 * recoveredValue25);
            double recoveredValue231 = (recoveredValue223 * recoveredValue27);
            double recoveredValue232 = (recoveredValue230 + recoveredValue231);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_ = recoveredValue232;
            double recoveredValue233 = (recoveredValue221 * recoveredValue33);
            double recoveredValue234 = (recoveredValue223 * recoveredValue35);
            double recoveredValue235 = (recoveredValue233 + recoveredValue234);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_ = recoveredValue235;
            this.spr_u2582__u2527_();
            return;
            }
            case 12: {
            double recoveredValue236 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_;
            double recoveredValue237 = recoveredValue236;
            double recoveredValue238 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_;
            double recoveredValue239 = recoveredValue238;
            double recoveredValue240 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_;
            double recoveredValue241 = recoveredValue240;
            double recoveredValue242 = (recoveredValue237 * recoveredValue7);
            double recoveredValue243 = (recoveredValue239 * recoveredValue9);
            double recoveredValue244 = (recoveredValue242 + recoveredValue243);
            double recoveredValue245 = (recoveredValue241 * recoveredValue11);
            double recoveredValue246 = (recoveredValue244 + recoveredValue245);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_ = recoveredValue246;
            double recoveredValue247 = (recoveredValue237 * recoveredValue15);
            double recoveredValue248 = (recoveredValue239 * recoveredValue17);
            double recoveredValue249 = (recoveredValue247 + recoveredValue248);
            double recoveredValue250 = (recoveredValue241 * recoveredValue19);
            double recoveredValue251 = (recoveredValue249 + recoveredValue250);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_ = recoveredValue251;
            double recoveredValue252 = (recoveredValue237 * recoveredValue23);
            double recoveredValue253 = (recoveredValue239 * recoveredValue25);
            double recoveredValue254 = (recoveredValue252 + recoveredValue253);
            double recoveredValue255 = (recoveredValue241 * recoveredValue27);
            double recoveredValue256 = (recoveredValue254 + recoveredValue255);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_ = recoveredValue256;
            double recoveredValue257 = (recoveredValue237 * recoveredValue31);
            double recoveredValue258 = (recoveredValue239 * recoveredValue33);
            double recoveredValue259 = (recoveredValue257 + recoveredValue258);
            double recoveredValue260 = (recoveredValue241 * recoveredValue35);
            double recoveredValue261 = (recoveredValue259 + recoveredValue260);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_ = recoveredValue261;
            double recoveredValue262 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_;
            double recoveredValue263 = recoveredValue262;
            double recoveredValue264 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_;
            double recoveredValue265 = recoveredValue264;
            double recoveredValue266 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_;
            double recoveredValue267 = recoveredValue266;
            double recoveredValue268 = (recoveredValue263 * recoveredValue5);
            double recoveredValue269 = (recoveredValue265 * recoveredValue9);
            double recoveredValue270 = (recoveredValue268 + recoveredValue269);
            double recoveredValue271 = (recoveredValue267 * recoveredValue11);
            double recoveredValue272 = (recoveredValue270 + recoveredValue271);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_ = recoveredValue272;
            double recoveredValue273 = (recoveredValue263 * recoveredValue13);
            double recoveredValue274 = (recoveredValue265 * recoveredValue17);
            double recoveredValue275 = (recoveredValue273 + recoveredValue274);
            double recoveredValue276 = (recoveredValue267 * recoveredValue19);
            double recoveredValue277 = (recoveredValue275 + recoveredValue276);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_ = recoveredValue277;
            double recoveredValue278 = (recoveredValue263 * recoveredValue21);
            double recoveredValue279 = (recoveredValue265 * recoveredValue25);
            double recoveredValue280 = (recoveredValue278 + recoveredValue279);
            double recoveredValue281 = (recoveredValue267 * recoveredValue27);
            double recoveredValue282 = (recoveredValue280 + recoveredValue281);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_ = recoveredValue282;
            double recoveredValue283 = (recoveredValue263 * recoveredValue29);
            double recoveredValue284 = (recoveredValue265 * recoveredValue33);
            double recoveredValue285 = (recoveredValue283 + recoveredValue284);
            double recoveredValue286 = (recoveredValue267 * recoveredValue35);
            double recoveredValue287 = (recoveredValue285 + recoveredValue286);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_ = recoveredValue287;
            double recoveredValue288 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_;
            double recoveredValue289 = recoveredValue288;
            double recoveredValue290 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_;
            double recoveredValue291 = recoveredValue290;
            double recoveredValue292 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_;
            double recoveredValue293 = recoveredValue292;
            double recoveredValue294 = (recoveredValue289 * recoveredValue5);
            double recoveredValue295 = (recoveredValue291 * recoveredValue7);
            double recoveredValue296 = (recoveredValue294 + recoveredValue295);
            double recoveredValue297 = (recoveredValue293 * recoveredValue11);
            double recoveredValue298 = (recoveredValue296 + recoveredValue297);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_ = recoveredValue298;
            double recoveredValue299 = (recoveredValue289 * recoveredValue13);
            double recoveredValue300 = (recoveredValue291 * recoveredValue15);
            double recoveredValue301 = (recoveredValue299 + recoveredValue300);
            double recoveredValue302 = (recoveredValue293 * recoveredValue19);
            double recoveredValue303 = (recoveredValue301 + recoveredValue302);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_ = recoveredValue303;
            double recoveredValue304 = (recoveredValue289 * recoveredValue21);
            double recoveredValue305 = (recoveredValue291 * recoveredValue23);
            double recoveredValue306 = (recoveredValue304 + recoveredValue305);
            double recoveredValue307 = (recoveredValue293 * recoveredValue27);
            double recoveredValue308 = (recoveredValue306 + recoveredValue307);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_ = recoveredValue308;
            double recoveredValue309 = (recoveredValue289 * recoveredValue29);
            double recoveredValue310 = (recoveredValue291 * recoveredValue31);
            double recoveredValue311 = (recoveredValue309 + recoveredValue310);
            double recoveredValue312 = (recoveredValue293 * recoveredValue35);
            double recoveredValue313 = (recoveredValue311 + recoveredValue312);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_ = recoveredValue313;
            this.spr_u2582__u2527_();
            return;
            }
            case 14: {
            double recoveredValue314 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_;
            double recoveredValue315 = recoveredValue314;
            double recoveredValue316 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_;
            double recoveredValue317 = recoveredValue316;
            double recoveredValue318 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_;
            double recoveredValue319 = recoveredValue318;
            double recoveredValue320 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_;
            double recoveredValue321 = recoveredValue320;
            double recoveredValue322 = (recoveredValue315 * recoveredValue5);
            double recoveredValue323 = (recoveredValue317 * recoveredValue7);
            double recoveredValue324 = (recoveredValue322 + recoveredValue323);
            double recoveredValue325 = (recoveredValue319 * recoveredValue9);
            double recoveredValue326 = (recoveredValue324 + recoveredValue325);
            double recoveredValue327 = (recoveredValue321 * recoveredValue11);
            double recoveredValue328 = (recoveredValue326 + recoveredValue327);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_ = recoveredValue328;
            double recoveredValue329 = (recoveredValue315 * recoveredValue13);
            double recoveredValue330 = (recoveredValue317 * recoveredValue15);
            double recoveredValue331 = (recoveredValue329 + recoveredValue330);
            double recoveredValue332 = (recoveredValue319 * recoveredValue17);
            double recoveredValue333 = (recoveredValue331 + recoveredValue332);
            double recoveredValue334 = (recoveredValue321 * recoveredValue19);
            double recoveredValue335 = (recoveredValue333 + recoveredValue334);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_ = recoveredValue335;
            double recoveredValue336 = (recoveredValue315 * recoveredValue21);
            double recoveredValue337 = (recoveredValue317 * recoveredValue23);
            double recoveredValue338 = (recoveredValue336 + recoveredValue337);
            double recoveredValue339 = (recoveredValue319 * recoveredValue25);
            double recoveredValue340 = (recoveredValue338 + recoveredValue339);
            double recoveredValue341 = (recoveredValue321 * recoveredValue27);
            double recoveredValue342 = (recoveredValue340 + recoveredValue341);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_ = recoveredValue342;
            double recoveredValue343 = (recoveredValue315 * recoveredValue29);
            double recoveredValue344 = (recoveredValue317 * recoveredValue31);
            double recoveredValue345 = (recoveredValue343 + recoveredValue344);
            double recoveredValue346 = (recoveredValue319 * recoveredValue33);
            double recoveredValue347 = (recoveredValue345 + recoveredValue346);
            double recoveredValue348 = (recoveredValue321 * recoveredValue35);
            double recoveredValue349 = (recoveredValue347 + recoveredValue348);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_ = recoveredValue349;
            double recoveredValue350 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_;
            double recoveredValue351 = recoveredValue350;
            double recoveredValue352 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_;
            double recoveredValue353 = recoveredValue352;
            double recoveredValue354 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_;
            double recoveredValue355 = recoveredValue354;
            double recoveredValue356 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_;
            double recoveredValue357 = recoveredValue356;
            double recoveredValue358 = (recoveredValue351 * recoveredValue5);
            double recoveredValue359 = (recoveredValue353 * recoveredValue7);
            double recoveredValue360 = (recoveredValue358 + recoveredValue359);
            double recoveredValue361 = (recoveredValue355 * recoveredValue9);
            double recoveredValue362 = (recoveredValue360 + recoveredValue361);
            double recoveredValue363 = (recoveredValue357 * recoveredValue11);
            double recoveredValue364 = (recoveredValue362 + recoveredValue363);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_ = recoveredValue364;
            double recoveredValue365 = (recoveredValue351 * recoveredValue13);
            double recoveredValue366 = (recoveredValue353 * recoveredValue15);
            double recoveredValue367 = (recoveredValue365 + recoveredValue366);
            double recoveredValue368 = (recoveredValue355 * recoveredValue17);
            double recoveredValue369 = (recoveredValue367 + recoveredValue368);
            double recoveredValue370 = (recoveredValue357 * recoveredValue19);
            double recoveredValue371 = (recoveredValue369 + recoveredValue370);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_ = recoveredValue371;
            double recoveredValue372 = (recoveredValue351 * recoveredValue21);
            double recoveredValue373 = (recoveredValue353 * recoveredValue23);
            double recoveredValue374 = (recoveredValue372 + recoveredValue373);
            double recoveredValue375 = (recoveredValue355 * recoveredValue25);
            double recoveredValue376 = (recoveredValue374 + recoveredValue375);
            double recoveredValue377 = (recoveredValue357 * recoveredValue27);
            double recoveredValue378 = (recoveredValue376 + recoveredValue377);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_ = recoveredValue378;
            double recoveredValue379 = (recoveredValue351 * recoveredValue29);
            double recoveredValue380 = (recoveredValue353 * recoveredValue31);
            double recoveredValue381 = (recoveredValue379 + recoveredValue380);
            double recoveredValue382 = (recoveredValue355 * recoveredValue33);
            double recoveredValue383 = (recoveredValue381 + recoveredValue382);
            double recoveredValue384 = (recoveredValue357 * recoveredValue35);
            double recoveredValue385 = (recoveredValue383 + recoveredValue384);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_ = recoveredValue385;
            double recoveredValue386 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_;
            double recoveredValue387 = recoveredValue386;
            double recoveredValue388 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_;
            double recoveredValue389 = recoveredValue388;
            double recoveredValue390 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_;
            double recoveredValue391 = recoveredValue390;
            double recoveredValue392 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_;
            double recoveredValue393 = recoveredValue392;
            double recoveredValue394 = (recoveredValue387 * recoveredValue5);
            double recoveredValue395 = (recoveredValue389 * recoveredValue7);
            double recoveredValue396 = (recoveredValue394 + recoveredValue395);
            double recoveredValue397 = (recoveredValue391 * recoveredValue9);
            double recoveredValue398 = (recoveredValue396 + recoveredValue397);
            double recoveredValue399 = (recoveredValue393 * recoveredValue11);
            double recoveredValue400 = (recoveredValue398 + recoveredValue399);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_ = recoveredValue400;
            double recoveredValue401 = (recoveredValue387 * recoveredValue13);
            double recoveredValue402 = (recoveredValue389 * recoveredValue15);
            double recoveredValue403 = (recoveredValue401 + recoveredValue402);
            double recoveredValue404 = (recoveredValue391 * recoveredValue17);
            double recoveredValue405 = (recoveredValue403 + recoveredValue404);
            double recoveredValue406 = (recoveredValue393 * recoveredValue19);
            double recoveredValue407 = (recoveredValue405 + recoveredValue406);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_ = recoveredValue407;
            double recoveredValue408 = (recoveredValue387 * recoveredValue21);
            double recoveredValue409 = (recoveredValue389 * recoveredValue23);
            double recoveredValue410 = (recoveredValue408 + recoveredValue409);
            double recoveredValue411 = (recoveredValue391 * recoveredValue25);
            double recoveredValue412 = (recoveredValue410 + recoveredValue411);
            double recoveredValue413 = (recoveredValue393 * recoveredValue27);
            double recoveredValue414 = (recoveredValue412 + recoveredValue413);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_ = recoveredValue414;
            double recoveredValue415 = (recoveredValue387 * recoveredValue29);
            double recoveredValue416 = (recoveredValue389 * recoveredValue31);
            double recoveredValue417 = (recoveredValue415 + recoveredValue416);
            double recoveredValue418 = (recoveredValue391 * recoveredValue33);
            double recoveredValue419 = (recoveredValue417 + recoveredValue418);
            double recoveredValue420 = (recoveredValue393 * recoveredValue35);
            double recoveredValue421 = (recoveredValue419 + recoveredValue420);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_ = recoveredValue421;
            this.spr_u2582__u2527_();
            return;
            }
         }
      } else {
         double recoveredValue422 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2019_;
         double recoveredValue423 = recoveredValue422;
         double recoveredValue424 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2026_;
         double recoveredValue425 = recoveredValue424;
         double recoveredValue426 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2031_;
         double recoveredValue427 = recoveredValue426;
         double recoveredValue428 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u203C_;
         double recoveredValue429 = recoveredValue428;
         double recoveredValue430 = (recoveredValue423 * recoveredValue5);
         double recoveredValue431 = (recoveredValue425 * recoveredValue7);
         double recoveredValue432 = (recoveredValue430 + recoveredValue431);
         double recoveredValue433 = (recoveredValue427 * recoveredValue9);
         double recoveredValue434 = (recoveredValue432 + recoveredValue433);
         double recoveredValue435 = (recoveredValue429 * recoveredValue11);
         double recoveredValue436 = (recoveredValue434 + recoveredValue435);
         ((com.spire.presentation.packages.sprxcp)(this)).spr_u2019_ = recoveredValue436;
         double recoveredValue437 = (recoveredValue423 * recoveredValue13);
         double recoveredValue438 = (recoveredValue425 * recoveredValue15);
         double recoveredValue439 = (recoveredValue437 + recoveredValue438);
         double recoveredValue440 = (recoveredValue427 * recoveredValue17);
         double recoveredValue441 = (recoveredValue439 + recoveredValue440);
         double recoveredValue442 = (recoveredValue429 * recoveredValue19);
         double recoveredValue443 = (recoveredValue441 + recoveredValue442);
         ((com.spire.presentation.packages.sprxcp)(this)).spr_u2026_ = recoveredValue443;
         double recoveredValue444 = (recoveredValue423 * recoveredValue21);
         double recoveredValue445 = (recoveredValue425 * recoveredValue23);
         double recoveredValue446 = (recoveredValue444 + recoveredValue445);
         double recoveredValue447 = (recoveredValue427 * recoveredValue25);
         double recoveredValue448 = (recoveredValue446 + recoveredValue447);
         double recoveredValue449 = (recoveredValue429 * recoveredValue27);
         double recoveredValue450 = (recoveredValue448 + recoveredValue449);
         ((com.spire.presentation.packages.sprxcp)(this)).spr_u2031_ = recoveredValue450;
         double recoveredValue451 = (recoveredValue423 * recoveredValue29);
         double recoveredValue452 = (recoveredValue425 * recoveredValue31);
         double recoveredValue453 = (recoveredValue451 + recoveredValue452);
         double recoveredValue454 = (recoveredValue427 * recoveredValue33);
         double recoveredValue455 = (recoveredValue453 + recoveredValue454);
         double recoveredValue456 = (recoveredValue429 * recoveredValue35);
         double recoveredValue457 = (recoveredValue455 + recoveredValue456);
         ((com.spire.presentation.packages.sprxcp)(this)).spr_u203C_ = recoveredValue457;
         int recoveredValue458 = (recoveredValue1 & 6);
         int recoveredValue459 = recoveredValue458;
         switch (recoveredValue458) {
            case 0: {
            com.spire.presentation.packages.sprxcp recoveredValue460 = (com.spire.presentation.packages.sprxcp)(this);
            looprecoveredValue461: while (true) {
               if (!(0 != 0)) {
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_ = recoveredValue5;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_ = recoveredValue13;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_ = recoveredValue21;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_ = recoveredValue29;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_ = recoveredValue7;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_ = recoveredValue15;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_ = recoveredValue23;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_ = recoveredValue31;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_ = recoveredValue9;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_ = recoveredValue17;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_ = recoveredValue25;
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_ = recoveredValue33;
                  int recoveredValue462 = ((com.spire.presentation.packages.sprxcp)(recoveredValue460)).spr_u2022_;
                  int recoveredValue463 = (recoveredValue462 | recoveredValue3);
                  ((com.spire.presentation.packages.sprxcp)(recoveredValue460)).spr_u2022_ = recoveredValue463;
                  return;
               }
               com.spire.presentation.packages.sprxcp recoveredValue464 = (com.spire.presentation.packages.sprxcp)(recoveredValue460);
               recoveredValue460 = recoveredValue464;
               continue looprecoveredValue461;
            }
            }
            case 1: case 3: case 5: case 7: case 8: case 9: case 11: case 13: default: {
            com.spire.presentation.packages.sprxcp.spr_u2543__u2520_();
            this.spr_u2582__u2527_();
            return;
            }
            case 2: {
            double recoveredValue465 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_;
            double recoveredValue466 = recoveredValue465;
            double recoveredValue467 = (recoveredValue465 * recoveredValue5);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_ = recoveredValue467;
            double recoveredValue468 = (recoveredValue466 * recoveredValue13);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_ = recoveredValue468;
            double recoveredValue469 = (recoveredValue466 * recoveredValue21);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_ = recoveredValue469;
            double recoveredValue470 = (recoveredValue466 * recoveredValue29);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_ = recoveredValue470;
            double recoveredValue471 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_;
            double recoveredValue472 = recoveredValue471;
            double recoveredValue473 = (recoveredValue471 * recoveredValue7);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_ = recoveredValue473;
            double recoveredValue474 = (recoveredValue472 * recoveredValue15);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_ = recoveredValue474;
            double recoveredValue475 = (recoveredValue472 * recoveredValue23);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_ = recoveredValue475;
            double recoveredValue476 = (recoveredValue472 * recoveredValue31);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_ = recoveredValue476;
            double recoveredValue477 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_;
            double recoveredValue478 = recoveredValue477;
            double recoveredValue479 = (recoveredValue477 * recoveredValue9);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_ = recoveredValue479;
            double recoveredValue480 = (recoveredValue478 * recoveredValue17);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_ = recoveredValue480;
            double recoveredValue481 = (recoveredValue478 * recoveredValue25);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_ = recoveredValue481;
            double recoveredValue482 = (recoveredValue478 * recoveredValue33);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_ = recoveredValue482;
            this.spr_u2582__u2527_();
            return;
            }
            case 4: {
            double recoveredValue483 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_;
            double recoveredValue484 = recoveredValue483;
            double recoveredValue485 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_;
            double recoveredValue486 = recoveredValue485;
            double recoveredValue487 = (recoveredValue484 * recoveredValue7);
            double recoveredValue488 = (recoveredValue486 * recoveredValue9);
            double recoveredValue489 = (recoveredValue487 + recoveredValue488);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_ = recoveredValue489;
            double recoveredValue490 = (recoveredValue484 * recoveredValue15);
            double recoveredValue491 = (recoveredValue486 * recoveredValue17);
            double recoveredValue492 = (recoveredValue490 + recoveredValue491);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_ = recoveredValue492;
            double recoveredValue493 = (recoveredValue484 * recoveredValue23);
            double recoveredValue494 = (recoveredValue486 * recoveredValue25);
            double recoveredValue495 = (recoveredValue493 + recoveredValue494);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_ = recoveredValue495;
            double recoveredValue496 = (recoveredValue484 * recoveredValue31);
            double recoveredValue497 = (recoveredValue486 * recoveredValue33);
            double recoveredValue498 = (recoveredValue496 + recoveredValue497);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_ = recoveredValue498;
            double recoveredValue499 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_;
            double recoveredValue500 = recoveredValue499;
            double recoveredValue501 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_;
            double recoveredValue502 = recoveredValue501;
            double recoveredValue503 = (recoveredValue500 * recoveredValue5);
            double recoveredValue504 = (recoveredValue502 * recoveredValue9);
            double recoveredValue505 = (recoveredValue503 + recoveredValue504);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_ = recoveredValue505;
            double recoveredValue506 = (recoveredValue500 * recoveredValue13);
            double recoveredValue507 = (recoveredValue502 * recoveredValue17);
            double recoveredValue508 = (recoveredValue506 + recoveredValue507);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_ = recoveredValue508;
            double recoveredValue509 = (recoveredValue500 * recoveredValue21);
            double recoveredValue510 = (recoveredValue502 * recoveredValue25);
            double recoveredValue511 = (recoveredValue509 + recoveredValue510);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_ = recoveredValue511;
            double recoveredValue512 = (recoveredValue500 * recoveredValue29);
            double recoveredValue513 = (recoveredValue502 * recoveredValue33);
            double recoveredValue514 = (recoveredValue512 + recoveredValue513);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_ = recoveredValue514;
            double recoveredValue515 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_;
            double recoveredValue516 = recoveredValue515;
            double recoveredValue517 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_;
            double recoveredValue518 = recoveredValue517;
            double recoveredValue519 = (recoveredValue516 * recoveredValue5);
            double recoveredValue520 = (recoveredValue518 * recoveredValue7);
            double recoveredValue521 = (recoveredValue519 + recoveredValue520);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_ = recoveredValue521;
            double recoveredValue522 = (recoveredValue516 * recoveredValue13);
            double recoveredValue523 = (recoveredValue518 * recoveredValue15);
            double recoveredValue524 = (recoveredValue522 + recoveredValue523);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_ = recoveredValue524;
            double recoveredValue525 = (recoveredValue516 * recoveredValue21);
            double recoveredValue526 = (recoveredValue518 * recoveredValue23);
            double recoveredValue527 = (recoveredValue525 + recoveredValue526);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_ = recoveredValue527;
            double recoveredValue528 = (recoveredValue516 * recoveredValue29);
            double recoveredValue529 = (recoveredValue518 * recoveredValue31);
            double recoveredValue530 = (recoveredValue528 + recoveredValue529);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_ = recoveredValue530;
            this.spr_u2582__u2527_();
            return;
            }
            case 6: {
            double recoveredValue531 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_;
            double recoveredValue532 = recoveredValue531;
            double recoveredValue533 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_;
            double recoveredValue534 = recoveredValue533;
            double recoveredValue535 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_;
            double recoveredValue536 = recoveredValue535;
            double recoveredValue537 = (recoveredValue532 * recoveredValue5);
            double recoveredValue538 = (recoveredValue534 * recoveredValue7);
            double recoveredValue539 = (recoveredValue537 + recoveredValue538);
            double recoveredValue540 = (recoveredValue536 * recoveredValue9);
            double recoveredValue541 = (recoveredValue539 + recoveredValue540);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_ = recoveredValue541;
            double recoveredValue542 = (recoveredValue532 * recoveredValue13);
            double recoveredValue543 = (recoveredValue534 * recoveredValue15);
            double recoveredValue544 = (recoveredValue542 + recoveredValue543);
            double recoveredValue545 = (recoveredValue536 * recoveredValue17);
            double recoveredValue546 = (recoveredValue544 + recoveredValue545);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_ = recoveredValue546;
            double recoveredValue547 = (recoveredValue532 * recoveredValue21);
            double recoveredValue548 = (recoveredValue534 * recoveredValue23);
            double recoveredValue549 = (recoveredValue547 + recoveredValue548);
            double recoveredValue550 = (recoveredValue536 * recoveredValue25);
            double recoveredValue551 = (recoveredValue549 + recoveredValue550);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_ = recoveredValue551;
            double recoveredValue552 = (recoveredValue532 * recoveredValue29);
            double recoveredValue553 = (recoveredValue534 * recoveredValue31);
            double recoveredValue554 = (recoveredValue552 + recoveredValue553);
            double recoveredValue555 = (recoveredValue536 * recoveredValue33);
            double recoveredValue556 = (recoveredValue554 + recoveredValue555);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_ = recoveredValue556;
            double recoveredValue557 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_;
            double recoveredValue558 = recoveredValue557;
            double recoveredValue559 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_;
            double recoveredValue560 = recoveredValue559;
            double recoveredValue561 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_;
            double recoveredValue562 = recoveredValue561;
            double recoveredValue563 = (recoveredValue558 * recoveredValue5);
            double recoveredValue564 = (recoveredValue560 * recoveredValue7);
            double recoveredValue565 = (recoveredValue563 + recoveredValue564);
            double recoveredValue566 = (recoveredValue562 * recoveredValue9);
            double recoveredValue567 = (recoveredValue565 + recoveredValue566);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_ = recoveredValue567;
            double recoveredValue568 = (recoveredValue558 * recoveredValue13);
            double recoveredValue569 = (recoveredValue560 * recoveredValue15);
            double recoveredValue570 = (recoveredValue568 + recoveredValue569);
            double recoveredValue571 = (recoveredValue562 * recoveredValue17);
            double recoveredValue572 = (recoveredValue570 + recoveredValue571);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_ = recoveredValue572;
            double recoveredValue573 = (recoveredValue558 * recoveredValue21);
            double recoveredValue574 = (recoveredValue560 * recoveredValue23);
            double recoveredValue575 = (recoveredValue573 + recoveredValue574);
            double recoveredValue576 = (recoveredValue562 * recoveredValue25);
            double recoveredValue577 = (recoveredValue575 + recoveredValue576);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_ = recoveredValue577;
            double recoveredValue578 = (recoveredValue558 * recoveredValue29);
            double recoveredValue579 = (recoveredValue560 * recoveredValue31);
            double recoveredValue580 = (recoveredValue578 + recoveredValue579);
            double recoveredValue581 = (recoveredValue562 * recoveredValue33);
            double recoveredValue582 = (recoveredValue580 + recoveredValue581);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_ = recoveredValue582;
            double recoveredValue583 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_;
            double recoveredValue584 = recoveredValue583;
            double recoveredValue585 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_;
            double recoveredValue586 = recoveredValue585;
            double recoveredValue587 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_;
            double recoveredValue588 = recoveredValue587;
            double recoveredValue589 = (recoveredValue584 * recoveredValue5);
            double recoveredValue590 = (recoveredValue586 * recoveredValue7);
            double recoveredValue591 = (recoveredValue589 + recoveredValue590);
            double recoveredValue592 = (recoveredValue588 * recoveredValue9);
            double recoveredValue593 = (recoveredValue591 + recoveredValue592);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_ = recoveredValue593;
            double recoveredValue594 = (recoveredValue584 * recoveredValue13);
            double recoveredValue595 = (recoveredValue586 * recoveredValue15);
            double recoveredValue596 = (recoveredValue594 + recoveredValue595);
            double recoveredValue597 = (recoveredValue588 * recoveredValue17);
            double recoveredValue598 = (recoveredValue596 + recoveredValue597);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_ = recoveredValue598;
            double recoveredValue599 = (recoveredValue584 * recoveredValue21);
            double recoveredValue600 = (recoveredValue586 * recoveredValue23);
            double recoveredValue601 = (recoveredValue599 + recoveredValue600);
            double recoveredValue602 = (recoveredValue588 * recoveredValue25);
            double recoveredValue603 = (recoveredValue601 + recoveredValue602);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_ = recoveredValue603;
            double recoveredValue604 = (recoveredValue584 * recoveredValue29);
            double recoveredValue605 = (recoveredValue586 * recoveredValue31);
            double recoveredValue606 = (recoveredValue604 + recoveredValue605);
            double recoveredValue607 = (recoveredValue588 * recoveredValue33);
            double recoveredValue608 = (recoveredValue606 + recoveredValue607);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_ = recoveredValue608;
            this.spr_u2582__u2527_();
            return;
            }
            case 10: {
            double recoveredValue609 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_;
            double recoveredValue610 = recoveredValue609;
            double recoveredValue611 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_;
            double recoveredValue612 = recoveredValue611;
            double recoveredValue613 = (recoveredValue610 * recoveredValue5);
            double recoveredValue614 = (recoveredValue612 * recoveredValue11);
            double recoveredValue615 = (recoveredValue613 + recoveredValue614);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_ = recoveredValue615;
            double recoveredValue616 = (recoveredValue610 * recoveredValue13);
            double recoveredValue617 = (recoveredValue612 * recoveredValue19);
            double recoveredValue618 = (recoveredValue616 + recoveredValue617);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_ = recoveredValue618;
            double recoveredValue619 = (recoveredValue610 * recoveredValue21);
            double recoveredValue620 = (recoveredValue612 * recoveredValue27);
            double recoveredValue621 = (recoveredValue619 + recoveredValue620);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_ = recoveredValue621;
            double recoveredValue622 = (recoveredValue610 * recoveredValue29);
            double recoveredValue623 = (recoveredValue612 * recoveredValue35);
            double recoveredValue624 = (recoveredValue622 + recoveredValue623);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_ = recoveredValue624;
            double recoveredValue625 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_;
            double recoveredValue626 = recoveredValue625;
            double recoveredValue627 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_;
            double recoveredValue628 = recoveredValue627;
            double recoveredValue629 = (recoveredValue626 * recoveredValue7);
            double recoveredValue630 = (recoveredValue628 * recoveredValue11);
            double recoveredValue631 = (recoveredValue629 + recoveredValue630);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_ = recoveredValue631;
            double recoveredValue632 = (recoveredValue626 * recoveredValue15);
            double recoveredValue633 = (recoveredValue628 * recoveredValue19);
            double recoveredValue634 = (recoveredValue632 + recoveredValue633);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_ = recoveredValue634;
            double recoveredValue635 = (recoveredValue626 * recoveredValue23);
            double recoveredValue636 = (recoveredValue628 * recoveredValue27);
            double recoveredValue637 = (recoveredValue635 + recoveredValue636);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_ = recoveredValue637;
            double recoveredValue638 = (recoveredValue626 * recoveredValue31);
            double recoveredValue639 = (recoveredValue628 * recoveredValue35);
            double recoveredValue640 = (recoveredValue638 + recoveredValue639);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_ = recoveredValue640;
            double recoveredValue641 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_;
            double recoveredValue642 = recoveredValue641;
            double recoveredValue643 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_;
            double recoveredValue644 = recoveredValue643;
            double recoveredValue645 = (recoveredValue642 * recoveredValue9);
            double recoveredValue646 = (recoveredValue644 * recoveredValue11);
            double recoveredValue647 = (recoveredValue645 + recoveredValue646);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_ = recoveredValue647;
            double recoveredValue648 = (recoveredValue642 * recoveredValue17);
            double recoveredValue649 = (recoveredValue644 * recoveredValue19);
            double recoveredValue650 = (recoveredValue648 + recoveredValue649);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_ = recoveredValue650;
            double recoveredValue651 = (recoveredValue642 * recoveredValue25);
            double recoveredValue652 = (recoveredValue644 * recoveredValue27);
            double recoveredValue653 = (recoveredValue651 + recoveredValue652);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_ = recoveredValue653;
            double recoveredValue654 = (recoveredValue642 * recoveredValue33);
            double recoveredValue655 = (recoveredValue644 * recoveredValue35);
            double recoveredValue656 = (recoveredValue654 + recoveredValue655);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_ = recoveredValue656;
            this.spr_u2582__u2527_();
            return;
            }
            case 12: {
            double recoveredValue657 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_;
            double recoveredValue658 = recoveredValue657;
            double recoveredValue659 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_;
            double recoveredValue660 = recoveredValue659;
            double recoveredValue661 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_;
            double recoveredValue662 = recoveredValue661;
            double recoveredValue663 = (recoveredValue658 * recoveredValue7);
            double recoveredValue664 = (recoveredValue660 * recoveredValue9);
            double recoveredValue665 = (recoveredValue663 + recoveredValue664);
            double recoveredValue666 = (recoveredValue662 * recoveredValue11);
            double recoveredValue667 = (recoveredValue665 + recoveredValue666);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_ = recoveredValue667;
            double recoveredValue668 = (recoveredValue658 * recoveredValue15);
            double recoveredValue669 = (recoveredValue660 * recoveredValue17);
            double recoveredValue670 = (recoveredValue668 + recoveredValue669);
            double recoveredValue671 = (recoveredValue662 * recoveredValue19);
            double recoveredValue672 = (recoveredValue670 + recoveredValue671);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_ = recoveredValue672;
            double recoveredValue673 = (recoveredValue658 * recoveredValue23);
            double recoveredValue674 = (recoveredValue660 * recoveredValue25);
            double recoveredValue675 = (recoveredValue673 + recoveredValue674);
            double recoveredValue676 = (recoveredValue662 * recoveredValue27);
            double recoveredValue677 = (recoveredValue675 + recoveredValue676);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_ = recoveredValue677;
            double recoveredValue678 = (recoveredValue658 * recoveredValue31);
            double recoveredValue679 = (recoveredValue660 * recoveredValue33);
            double recoveredValue680 = (recoveredValue678 + recoveredValue679);
            double recoveredValue681 = (recoveredValue662 * recoveredValue35);
            double recoveredValue682 = (recoveredValue680 + recoveredValue681);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_ = recoveredValue682;
            double recoveredValue683 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_;
            double recoveredValue684 = recoveredValue683;
            double recoveredValue685 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_;
            double recoveredValue686 = recoveredValue685;
            double recoveredValue687 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_;
            double recoveredValue688 = recoveredValue687;
            double recoveredValue689 = (recoveredValue684 * recoveredValue5);
            double recoveredValue690 = (recoveredValue686 * recoveredValue9);
            double recoveredValue691 = (recoveredValue689 + recoveredValue690);
            double recoveredValue692 = (recoveredValue688 * recoveredValue11);
            double recoveredValue693 = (recoveredValue691 + recoveredValue692);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_ = recoveredValue693;
            double recoveredValue694 = (recoveredValue684 * recoveredValue13);
            double recoveredValue695 = (recoveredValue686 * recoveredValue17);
            double recoveredValue696 = (recoveredValue694 + recoveredValue695);
            double recoveredValue697 = (recoveredValue688 * recoveredValue19);
            double recoveredValue698 = (recoveredValue696 + recoveredValue697);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_ = recoveredValue698;
            double recoveredValue699 = (recoveredValue684 * recoveredValue21);
            double recoveredValue700 = (recoveredValue686 * recoveredValue25);
            double recoveredValue701 = (recoveredValue699 + recoveredValue700);
            double recoveredValue702 = (recoveredValue688 * recoveredValue27);
            double recoveredValue703 = (recoveredValue701 + recoveredValue702);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_ = recoveredValue703;
            double recoveredValue704 = (recoveredValue684 * recoveredValue29);
            double recoveredValue705 = (recoveredValue686 * recoveredValue33);
            double recoveredValue706 = (recoveredValue704 + recoveredValue705);
            double recoveredValue707 = (recoveredValue688 * recoveredValue35);
            double recoveredValue708 = (recoveredValue706 + recoveredValue707);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_ = recoveredValue708;
            double recoveredValue709 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_;
            double recoveredValue710 = recoveredValue709;
            double recoveredValue711 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_;
            double recoveredValue712 = recoveredValue711;
            double recoveredValue713 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_;
            double recoveredValue714 = recoveredValue713;
            double recoveredValue715 = (recoveredValue710 * recoveredValue5);
            double recoveredValue716 = (recoveredValue712 * recoveredValue7);
            double recoveredValue717 = (recoveredValue715 + recoveredValue716);
            double recoveredValue718 = (recoveredValue714 * recoveredValue11);
            double recoveredValue719 = (recoveredValue717 + recoveredValue718);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_ = recoveredValue719;
            double recoveredValue720 = (recoveredValue710 * recoveredValue13);
            double recoveredValue721 = (recoveredValue712 * recoveredValue15);
            double recoveredValue722 = (recoveredValue720 + recoveredValue721);
            double recoveredValue723 = (recoveredValue714 * recoveredValue19);
            double recoveredValue724 = (recoveredValue722 + recoveredValue723);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_ = recoveredValue724;
            double recoveredValue725 = (recoveredValue710 * recoveredValue21);
            double recoveredValue726 = (recoveredValue712 * recoveredValue23);
            double recoveredValue727 = (recoveredValue725 + recoveredValue726);
            double recoveredValue728 = (recoveredValue714 * recoveredValue27);
            double recoveredValue729 = (recoveredValue727 + recoveredValue728);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_ = recoveredValue729;
            double recoveredValue730 = (recoveredValue710 * recoveredValue29);
            double recoveredValue731 = (recoveredValue712 * recoveredValue31);
            double recoveredValue732 = (recoveredValue730 + recoveredValue731);
            double recoveredValue733 = (recoveredValue714 * recoveredValue35);
            double recoveredValue734 = (recoveredValue732 + recoveredValue733);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_ = recoveredValue734;
            this.spr_u2582__u2527_();
            return;
            }
            case 14: {
            double recoveredValue735 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_;
            double recoveredValue736 = recoveredValue735;
            double recoveredValue737 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_;
            double recoveredValue738 = recoveredValue737;
            double recoveredValue739 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_;
            double recoveredValue740 = recoveredValue739;
            double recoveredValue741 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_;
            double recoveredValue742 = recoveredValue741;
            double recoveredValue743 = (recoveredValue736 * recoveredValue5);
            double recoveredValue744 = (recoveredValue738 * recoveredValue7);
            double recoveredValue745 = (recoveredValue743 + recoveredValue744);
            double recoveredValue746 = (recoveredValue740 * recoveredValue9);
            double recoveredValue747 = (recoveredValue745 + recoveredValue746);
            double recoveredValue748 = (recoveredValue742 * recoveredValue11);
            double recoveredValue749 = (recoveredValue747 + recoveredValue748);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_ = recoveredValue749;
            double recoveredValue750 = (recoveredValue736 * recoveredValue13);
            double recoveredValue751 = (recoveredValue738 * recoveredValue15);
            double recoveredValue752 = (recoveredValue750 + recoveredValue751);
            double recoveredValue753 = (recoveredValue740 * recoveredValue17);
            double recoveredValue754 = (recoveredValue752 + recoveredValue753);
            double recoveredValue755 = (recoveredValue742 * recoveredValue19);
            double recoveredValue756 = (recoveredValue754 + recoveredValue755);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_ = recoveredValue756;
            double recoveredValue757 = (recoveredValue736 * recoveredValue21);
            double recoveredValue758 = (recoveredValue738 * recoveredValue23);
            double recoveredValue759 = (recoveredValue757 + recoveredValue758);
            double recoveredValue760 = (recoveredValue740 * recoveredValue25);
            double recoveredValue761 = (recoveredValue759 + recoveredValue760);
            double recoveredValue762 = (recoveredValue742 * recoveredValue27);
            double recoveredValue763 = (recoveredValue761 + recoveredValue762);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_ = recoveredValue763;
            double recoveredValue764 = (recoveredValue736 * recoveredValue29);
            double recoveredValue765 = (recoveredValue738 * recoveredValue31);
            double recoveredValue766 = (recoveredValue764 + recoveredValue765);
            double recoveredValue767 = (recoveredValue740 * recoveredValue33);
            double recoveredValue768 = (recoveredValue766 + recoveredValue767);
            double recoveredValue769 = (recoveredValue742 * recoveredValue35);
            double recoveredValue770 = (recoveredValue768 + recoveredValue769);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_ = recoveredValue770;
            double recoveredValue771 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_;
            double recoveredValue772 = recoveredValue771;
            double recoveredValue773 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_;
            double recoveredValue774 = recoveredValue773;
            double recoveredValue775 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_;
            double recoveredValue776 = recoveredValue775;
            double recoveredValue777 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_;
            double recoveredValue778 = recoveredValue777;
            double recoveredValue779 = (recoveredValue772 * recoveredValue5);
            double recoveredValue780 = (recoveredValue774 * recoveredValue7);
            double recoveredValue781 = (recoveredValue779 + recoveredValue780);
            double recoveredValue782 = (recoveredValue776 * recoveredValue9);
            double recoveredValue783 = (recoveredValue781 + recoveredValue782);
            double recoveredValue784 = (recoveredValue778 * recoveredValue11);
            double recoveredValue785 = (recoveredValue783 + recoveredValue784);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_ = recoveredValue785;
            double recoveredValue786 = (recoveredValue772 * recoveredValue13);
            double recoveredValue787 = (recoveredValue774 * recoveredValue15);
            double recoveredValue788 = (recoveredValue786 + recoveredValue787);
            double recoveredValue789 = (recoveredValue776 * recoveredValue17);
            double recoveredValue790 = (recoveredValue788 + recoveredValue789);
            double recoveredValue791 = (recoveredValue778 * recoveredValue19);
            double recoveredValue792 = (recoveredValue790 + recoveredValue791);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_ = recoveredValue792;
            double recoveredValue793 = (recoveredValue772 * recoveredValue21);
            double recoveredValue794 = (recoveredValue774 * recoveredValue23);
            double recoveredValue795 = (recoveredValue793 + recoveredValue794);
            double recoveredValue796 = (recoveredValue776 * recoveredValue25);
            double recoveredValue797 = (recoveredValue795 + recoveredValue796);
            double recoveredValue798 = (recoveredValue778 * recoveredValue27);
            double recoveredValue799 = (recoveredValue797 + recoveredValue798);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_ = recoveredValue799;
            double recoveredValue800 = (recoveredValue772 * recoveredValue29);
            double recoveredValue801 = (recoveredValue774 * recoveredValue31);
            double recoveredValue802 = (recoveredValue800 + recoveredValue801);
            double recoveredValue803 = (recoveredValue776 * recoveredValue33);
            double recoveredValue804 = (recoveredValue802 + recoveredValue803);
            double recoveredValue805 = (recoveredValue778 * recoveredValue35);
            double recoveredValue806 = (recoveredValue804 + recoveredValue805);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_ = recoveredValue806;
            double recoveredValue807 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_;
            double recoveredValue808 = recoveredValue807;
            double recoveredValue809 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_;
            double recoveredValue810 = recoveredValue809;
            double recoveredValue811 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_;
            double recoveredValue812 = recoveredValue811;
            double recoveredValue813 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_;
            double recoveredValue814 = recoveredValue813;
            double recoveredValue815 = (recoveredValue808 * recoveredValue5);
            double recoveredValue816 = (recoveredValue810 * recoveredValue7);
            double recoveredValue817 = (recoveredValue815 + recoveredValue816);
            double recoveredValue818 = (recoveredValue812 * recoveredValue9);
            double recoveredValue819 = (recoveredValue817 + recoveredValue818);
            double recoveredValue820 = (recoveredValue814 * recoveredValue11);
            double recoveredValue821 = (recoveredValue819 + recoveredValue820);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_ = recoveredValue821;
            double recoveredValue822 = (recoveredValue808 * recoveredValue13);
            double recoveredValue823 = (recoveredValue810 * recoveredValue15);
            double recoveredValue824 = (recoveredValue822 + recoveredValue823);
            double recoveredValue825 = (recoveredValue812 * recoveredValue17);
            double recoveredValue826 = (recoveredValue824 + recoveredValue825);
            double recoveredValue827 = (recoveredValue814 * recoveredValue19);
            double recoveredValue828 = (recoveredValue826 + recoveredValue827);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_ = recoveredValue828;
            double recoveredValue829 = (recoveredValue808 * recoveredValue21);
            double recoveredValue830 = (recoveredValue810 * recoveredValue23);
            double recoveredValue831 = (recoveredValue829 + recoveredValue830);
            double recoveredValue832 = (recoveredValue812 * recoveredValue25);
            double recoveredValue833 = (recoveredValue831 + recoveredValue832);
            double recoveredValue834 = (recoveredValue814 * recoveredValue27);
            double recoveredValue835 = (recoveredValue833 + recoveredValue834);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_ = recoveredValue835;
            double recoveredValue836 = (recoveredValue808 * recoveredValue29);
            double recoveredValue837 = (recoveredValue810 * recoveredValue31);
            double recoveredValue838 = (recoveredValue836 + recoveredValue837);
            double recoveredValue839 = (recoveredValue812 * recoveredValue33);
            double recoveredValue840 = (recoveredValue838 + recoveredValue839);
            double recoveredValue841 = (recoveredValue814 * recoveredValue35);
            double recoveredValue842 = (recoveredValue840 + recoveredValue841);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_ = recoveredValue842;
            this.spr_u2582__u2527_();
            return;
            }
         }
      }
   }

   public double spr_u201C__u2521_/* $VF was: spr“┡ */() {
      return this.spr_u2026_;
   }

   public double spr_u25A2__u2528_/* $VF was: spr▢┨ */() {
      return this.spr_u2031_;
   }

   public double spr_u251F__u2520_/* $VF was: spr┟┠ */() {
      return this.spr_u00AE_;
   }

   public sprxcp(
      double d0,
      double d1,
      double d2,
      double d3,
      double d4,
      double d5,
      double d6,
      double d7,
      double d8,
      double d9,
      double d10,
      double d11,
      double d12,
      double d13,
      double d14,
      double d15
   ) {
      this.spr_u00B6_ = d0;
      this.spr_u2013_ = d1;
      this.spr_u201D_ = d2;
      this.spr_u2018_ = d3;
      this.spr_u00A9_ = d4;
      this.spr_uFEFF__u2014_ = d5;
      this.spr_u2021_ = d6;
      this.spr_u2046_ = d7;
      this.spr_u00AE_ = d8;
      this.spr_u2023_ = d9;
      this.spr_u2122_ = d10;
      this.spr_uFE3B_ = d11;
      this.spr_u2019_ = d12;
      this.spr_u2026_ = d13;
      this.spr_u2031_ = d14;
      this.spr_u203C_ = d15;
      this.spr_u2582__u2527_/* $VF was: spr▂┧ */();
   }

   public void spr_u222C__u2528_/* $VF was: spr∬┨ */(double d0, double d1, double d2) {
      if (d1 != 0.0) {
         this.spr_u2585__u2528_/* $VF was: spr▅┨ */(d1);
      }

      if (d0 != 0.0) {
         this.spr_u322D__u20DF__u2520_/* $VF was: spr㈭⃟┠ */(d0);
      }

      if (d2 != 0.0) {
         this.spr_u257A__u2528_/* $VF was: spr╺┨ */(d2);
      }
   }

   public double spr_u2594__u2528_/* $VF was: spr▔┨ */() {
      return this.spr_u2019_;
   }

   public double spr_u2539__u2527_/* $VF was: spr┹┧ */() {
      return this.spr_uFEFF__u2014_;
   }

   public static sprxcp spr_u2529__u2528_/* $VF was: spr┩┨ */(sprukp sprukp, sprsuja sprsuja) {
      double d0 = sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprukp.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double d1 = sprsuja.spr_u3181_() + sprukp.spr_u3181_();
      double d2 = -1.0 / sprukp.spr_u253E__uFE3C_/* $VF was: spr┾︼ */();
      return new sprxcp(1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, d0 * d2, d1 * d2, 0.0, d2, 0.0, 0.0, 0.0, 1.0);
   }

   public sprxcp() {
      this.spr_u00B6_ = this.spr_uFEFF__u2014_ = this.spr_u2122_ = this.spr_u203C_ = 1.0;
   }

   public double spr_u215C__u2520_/* $VF was: spr⅜┠ */() {
      return this.spr_u201D_;
   }

   private static void spr_u2543__u2520_() {
      throw new IllegalStateException(sprgtb.spr_u2156__u201C_("N\u0013p\tj\u0014dZ`\u001bp\u001f#\u0013mZw\bb\u0014p\u001cl\bnZp\u000eb\u000efZp\rj\u000e`\u0012-"));
   }

   private void spr_u2585__u2528_(double arg0) {
      double recoveredValue0 = com.spire.presentation.packages.spryxp.spr_u2594__u2523_((double)(arg0));
      double recoveredValue1 = recoveredValue0;
      double recoveredValue2 = com.spire.presentation.packages.sprrgga.spr_u2023__u203B__uFEFF__u2014_((double)(recoveredValue0));
      double recoveredValue3 = recoveredValue2;
      double recoveredValue4 = com.spire.presentation.packages.sprrgga.spr_u2513__u2042__uFEFF__u2014_((double)(recoveredValue1));
      double recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue4 > 1.0D ? 1 : recoveredValue4 == 1.0D ? 0 : -1);
      if (recoveredValue6 == 0) {
         return;
      } else {
         double recoveredValue7 = this.spr_u00B6_;
         double recoveredValue8 = recoveredValue7;
         double recoveredValue9 = this.spr_u201D_;
         double recoveredValue10 = recoveredValue9;
         double recoveredValue11 = (recoveredValue5 * recoveredValue8);
         double recoveredValue12 = (recoveredValue3 * recoveredValue10);
         double recoveredValue13 = (recoveredValue11 + recoveredValue12);
         this.spr_u00B6_ = recoveredValue13;
         double recoveredValue14 = -(recoveredValue3);
         double recoveredValue15 = (recoveredValue14 * recoveredValue8);
         double recoveredValue16 = (recoveredValue5 * recoveredValue10);
         double recoveredValue17 = (recoveredValue15 + recoveredValue16);
         this.spr_u201D_ = recoveredValue17;
         double recoveredValue18 = this.spr_u00A9_;
         double recoveredValue19 = recoveredValue18;
         double recoveredValue20 = this.spr_u2021_;
         double recoveredValue21 = recoveredValue20;
         double recoveredValue22 = (recoveredValue5 * recoveredValue19);
         double recoveredValue23 = (recoveredValue3 * recoveredValue21);
         double recoveredValue24 = (recoveredValue22 + recoveredValue23);
         this.spr_u00A9_ = recoveredValue24;
         double recoveredValue25 = -(recoveredValue3);
         double recoveredValue26 = (recoveredValue25 * recoveredValue19);
         double recoveredValue27 = (recoveredValue5 * recoveredValue21);
         double recoveredValue28 = (recoveredValue26 + recoveredValue27);
         this.spr_u2021_ = recoveredValue28;
         double recoveredValue29 = this.spr_u00AE_;
         double recoveredValue30 = recoveredValue29;
         double recoveredValue31 = this.spr_u2122_;
         double recoveredValue32 = recoveredValue31;
         double recoveredValue33 = (recoveredValue5 * recoveredValue30);
         double recoveredValue34 = (recoveredValue3 * recoveredValue32);
         double recoveredValue35 = (recoveredValue33 + recoveredValue34);
         this.spr_u00AE_ = recoveredValue35;
         double recoveredValue36 = -(recoveredValue3);
         double recoveredValue37 = (recoveredValue36 * recoveredValue30);
         double recoveredValue38 = (recoveredValue5 * recoveredValue32);
         double recoveredValue39 = (recoveredValue37 + recoveredValue38);
         this.spr_u2122_ = recoveredValue39;
         double recoveredValue40 = this.spr_u2019_;
         double recoveredValue41 = recoveredValue40;
         double recoveredValue42 = this.spr_u2031_;
         double recoveredValue43 = recoveredValue42;
         double recoveredValue44 = (recoveredValue5 * recoveredValue41);
         double recoveredValue45 = (recoveredValue3 * recoveredValue43);
         double recoveredValue46 = (recoveredValue44 + recoveredValue45);
         this.spr_u2019_ = recoveredValue46;
         double recoveredValue47 = -(recoveredValue3);
         double recoveredValue48 = (recoveredValue47 * recoveredValue41);
         double recoveredValue49 = (recoveredValue5 * recoveredValue43);
         double recoveredValue50 = (recoveredValue48 + recoveredValue49);
         this.spr_u2031_ = recoveredValue50;
         this.spr_u2582__u2527_();
         return;
      }
   }

   private void spr_u322D__u20DF__u2520_(double arg0) {
      double recoveredValue0 = com.spire.presentation.packages.spryxp.spr_u2594__u2523_((double)(arg0));
      double recoveredValue1 = recoveredValue0;
      double recoveredValue2 = com.spire.presentation.packages.sprrgga.spr_u2023__u203B__uFEFF__u2014_((double)(recoveredValue0));
      double recoveredValue3 = recoveredValue2;
      double recoveredValue4 = com.spire.presentation.packages.sprrgga.spr_u2513__u2042__uFEFF__u2014_((double)(recoveredValue1));
      double recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue4 > 1.0D ? 1 : recoveredValue4 == 1.0D ? 0 : -1);
      if (recoveredValue6 == 0) {
         return;
      } else {
         double recoveredValue7 = this.spr_u2013_;
         double recoveredValue8 = recoveredValue7;
         double recoveredValue9 = this.spr_u201D_;
         double recoveredValue10 = recoveredValue9;
         double recoveredValue11 = (recoveredValue5 * recoveredValue8);
         double recoveredValue12 = (recoveredValue3 * recoveredValue10);
         double recoveredValue13 = (recoveredValue11 - recoveredValue12);
         this.spr_u2013_ = recoveredValue13;
         double recoveredValue14 = (recoveredValue3 * recoveredValue8);
         double recoveredValue15 = (recoveredValue5 * recoveredValue10);
         double recoveredValue16 = (recoveredValue14 + recoveredValue15);
         this.spr_u201D_ = recoveredValue16;
         double recoveredValue17 = this.spr_uFEFF__u2014_;
         double recoveredValue18 = recoveredValue17;
         double recoveredValue19 = this.spr_u2021_;
         double recoveredValue20 = recoveredValue19;
         double recoveredValue21 = (recoveredValue5 * recoveredValue18);
         double recoveredValue22 = (recoveredValue3 * recoveredValue20);
         double recoveredValue23 = (recoveredValue21 - recoveredValue22);
         this.spr_uFEFF__u2014_ = recoveredValue23;
         double recoveredValue24 = (recoveredValue3 * recoveredValue18);
         double recoveredValue25 = (recoveredValue5 * recoveredValue20);
         double recoveredValue26 = (recoveredValue24 + recoveredValue25);
         this.spr_u2021_ = recoveredValue26;
         double recoveredValue27 = this.spr_u2023_;
         double recoveredValue28 = recoveredValue27;
         double recoveredValue29 = this.spr_u2122_;
         double recoveredValue30 = recoveredValue29;
         double recoveredValue31 = (recoveredValue5 * recoveredValue28);
         double recoveredValue32 = (recoveredValue3 * recoveredValue30);
         double recoveredValue33 = (recoveredValue31 - recoveredValue32);
         this.spr_u2023_ = recoveredValue33;
         double recoveredValue34 = (recoveredValue3 * recoveredValue28);
         double recoveredValue35 = (recoveredValue5 * recoveredValue30);
         double recoveredValue36 = (recoveredValue34 + recoveredValue35);
         this.spr_u2122_ = recoveredValue36;
         double recoveredValue37 = this.spr_u2026_;
         double recoveredValue38 = recoveredValue37;
         double recoveredValue39 = this.spr_u2031_;
         double recoveredValue40 = recoveredValue39;
         double recoveredValue41 = (recoveredValue5 * recoveredValue38);
         double recoveredValue42 = (recoveredValue3 * recoveredValue40);
         double recoveredValue43 = (recoveredValue41 - recoveredValue42);
         this.spr_u2026_ = recoveredValue43;
         double recoveredValue44 = (recoveredValue3 * recoveredValue38);
         double recoveredValue45 = (recoveredValue5 * recoveredValue40);
         double recoveredValue46 = (recoveredValue44 + recoveredValue45);
         this.spr_u2031_ = recoveredValue46;
         this.spr_u2582__u2527_();
         return;
      }
   }

   private void spr_u257A__u2528_(double arg0) {
      double recoveredValue0 = com.spire.presentation.packages.spryxp.spr_u2594__u2523_((double)(arg0));
      double recoveredValue1 = recoveredValue0;
      double recoveredValue2 = com.spire.presentation.packages.sprrgga.spr_u2023__u203B__uFEFF__u2014_((double)(recoveredValue0));
      double recoveredValue3 = recoveredValue2;
      double recoveredValue4 = com.spire.presentation.packages.sprrgga.spr_u2513__u2042__uFEFF__u2014_((double)(recoveredValue1));
      double recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue4 > 1.0D ? 1 : recoveredValue4 == 1.0D ? 0 : -1);
      if (recoveredValue6 == 0) {
         return;
      } else {
         double recoveredValue7 = this.spr_u00B6_;
         double recoveredValue8 = recoveredValue7;
         double recoveredValue9 = this.spr_u2013_;
         double recoveredValue10 = recoveredValue9;
         double recoveredValue11 = (recoveredValue5 * recoveredValue8);
         double recoveredValue12 = (recoveredValue3 * recoveredValue10);
         double recoveredValue13 = (recoveredValue11 - recoveredValue12);
         this.spr_u00B6_ = recoveredValue13;
         double recoveredValue14 = (recoveredValue3 * recoveredValue8);
         double recoveredValue15 = (recoveredValue5 * recoveredValue10);
         double recoveredValue16 = (recoveredValue14 + recoveredValue15);
         this.spr_u2013_ = recoveredValue16;
         double recoveredValue17 = this.spr_u00A9_;
         double recoveredValue18 = recoveredValue17;
         double recoveredValue19 = this.spr_uFEFF__u2014_;
         double recoveredValue20 = recoveredValue19;
         double recoveredValue21 = (recoveredValue5 * recoveredValue18);
         double recoveredValue22 = (recoveredValue3 * recoveredValue20);
         double recoveredValue23 = (recoveredValue21 - recoveredValue22);
         this.spr_u00A9_ = recoveredValue23;
         double recoveredValue24 = (recoveredValue3 * recoveredValue18);
         double recoveredValue25 = (recoveredValue5 * recoveredValue20);
         double recoveredValue26 = (recoveredValue24 + recoveredValue25);
         this.spr_uFEFF__u2014_ = recoveredValue26;
         double recoveredValue27 = this.spr_u00AE_;
         double recoveredValue28 = recoveredValue27;
         double recoveredValue29 = this.spr_u2023_;
         double recoveredValue30 = recoveredValue29;
         double recoveredValue31 = (recoveredValue5 * recoveredValue28);
         double recoveredValue32 = (recoveredValue3 * recoveredValue30);
         double recoveredValue33 = (recoveredValue31 - recoveredValue32);
         this.spr_u00AE_ = recoveredValue33;
         double recoveredValue34 = (recoveredValue3 * recoveredValue28);
         double recoveredValue35 = (recoveredValue5 * recoveredValue30);
         double recoveredValue36 = (recoveredValue34 + recoveredValue35);
         this.spr_u2023_ = recoveredValue36;
         double recoveredValue37 = this.spr_u2019_;
         double recoveredValue38 = recoveredValue37;
         double recoveredValue39 = this.spr_u2026_;
         double recoveredValue40 = recoveredValue39;
         double recoveredValue41 = (recoveredValue5 * recoveredValue38);
         double recoveredValue42 = (recoveredValue3 * recoveredValue40);
         double recoveredValue43 = (recoveredValue41 - recoveredValue42);
         this.spr_u2019_ = recoveredValue43;
         double recoveredValue44 = (recoveredValue3 * recoveredValue38);
         double recoveredValue45 = (recoveredValue5 * recoveredValue40);
         double recoveredValue46 = (recoveredValue44 + recoveredValue45);
         this.spr_u2026_ = recoveredValue46;
         this.spr_u2582__u2527_();
         return;
      }
   }

   private void spr_u2582__u2527_() {
      ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = 0;
      double recoveredValue0 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2019_;
      int recoveredValue1 = (recoveredValue0 > 0.0D ? 1 : recoveredValue0 == 0.0D ? 0 : -1);
      joinrecoveredValue2: {
if (recoveredValue1 != 0) {
         int recoveredValue3 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
         int recoveredValue4 = (recoveredValue3 | 1);
         ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue4;
         
         break joinrecoveredValue2;
      } else {
         double recoveredValue6 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2026_;
         int recoveredValue7 = (recoveredValue6 > 0.0D ? 1 : recoveredValue6 == 0.0D ? 0 : -1);
         if (recoveredValue7 != 0) {
            int recoveredValue8 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
            int recoveredValue9 = (recoveredValue8 | 1);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue9;
            
            break joinrecoveredValue2;
         } else {
            double recoveredValue11 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2031_;
            int recoveredValue12 = (recoveredValue11 > 0.0D ? 1 : recoveredValue11 == 0.0D ? 0 : -1);
            if (recoveredValue12 == 0) {
               
               break joinrecoveredValue2;
            } else {
               int recoveredValue14 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
               int recoveredValue15 = (recoveredValue14 | 1);
               ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue15;
               
               break joinrecoveredValue2;
            }
         }
      }
      }
      double recoveredValue17 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2018_;
      int recoveredValue18 = (recoveredValue17 > 0.0D ? 1 : recoveredValue17 == 0.0D ? 0 : -1);
      joinrecoveredValue19: {
if (recoveredValue18 != 0) {
         int recoveredValue20 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
         int recoveredValue21 = (recoveredValue20 | 8);
         ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue21;
         
         break joinrecoveredValue19;
      } else {
         double recoveredValue23 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2046_;
         int recoveredValue24 = (recoveredValue23 > 0.0D ? 1 : recoveredValue23 == 0.0D ? 0 : -1);
         if (recoveredValue24 != 0) {
            int recoveredValue25 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
            int recoveredValue26 = (recoveredValue25 | 8);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue26;
            
            break joinrecoveredValue19;
         } else {
            double recoveredValue28 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFE3B_;
            int recoveredValue29 = (recoveredValue28 > 0.0D ? 1 : recoveredValue28 == 0.0D ? 0 : -1);
            if (recoveredValue29 == 0) {
               
               break joinrecoveredValue19;
            } else {
               int recoveredValue31 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
               int recoveredValue32 = (recoveredValue31 | 8);
               ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue32;
               
               break joinrecoveredValue19;
            }
         }
      }
      }
      double recoveredValue34 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u203C_;
      int recoveredValue35 = (recoveredValue34 > 1.0D ? 1 : recoveredValue34 == 1.0D ? 0 : -1);
      joinrecoveredValue36: {
if (recoveredValue35 == 0) {
         
         break joinrecoveredValue36;
      } else {
         int recoveredValue38 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
         int recoveredValue39 = (recoveredValue38 | 16);
         ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue39;
         
         break joinrecoveredValue36;
      }
      }
      double recoveredValue41 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00A9_;
      int recoveredValue42 = (recoveredValue41 > 0.0D ? 1 : recoveredValue41 == 0.0D ? 0 : -1);
      joinrecoveredValue43: {
if (recoveredValue42 != 0) {
         double recoveredValue44 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_;
         int recoveredValue45 = (recoveredValue44 > 0.0D ? 1 : recoveredValue44 == 0.0D ? 0 : -1);
         if (recoveredValue45 != 0) {
            int recoveredValue46 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
            int recoveredValue47 = (recoveredValue46 | 6);
            ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue47;
            
            break joinrecoveredValue43;
         } else {
            double recoveredValue49 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_;
            int recoveredValue50 = (recoveredValue49 > 0.0D ? 1 : recoveredValue49 == 0.0D ? 0 : -1);
            if (recoveredValue50 != 0) {
               int recoveredValue51 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
               int recoveredValue52 = (recoveredValue51 | 6);
               ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue52;
               
               break joinrecoveredValue43;
            } else {
               double recoveredValue54 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_;
               int recoveredValue55 = (recoveredValue54 > 0.0D ? 1 : recoveredValue54 == 0.0D ? 0 : -1);
               if (recoveredValue55 != 0) {
                  int recoveredValue56 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                  int recoveredValue57 = (recoveredValue56 | 6);
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue57;
                  
                  break joinrecoveredValue43;
               } else {
                  int recoveredValue59 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                  int recoveredValue60 = (recoveredValue59 | 4);
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue60;
                  
                  break joinrecoveredValue43;
               }
            }
         }
      } else {
         double recoveredValue62 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00AE_;
         int recoveredValue63 = (recoveredValue62 > 0.0D ? 1 : recoveredValue62 == 0.0D ? 0 : -1);
         if (recoveredValue63 != 0) {
            double recoveredValue64 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_;
            int recoveredValue65 = (recoveredValue64 > 0.0D ? 1 : recoveredValue64 == 0.0D ? 0 : -1);
            if (recoveredValue65 != 0) {
               int recoveredValue66 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
               int recoveredValue67 = (recoveredValue66 | 6);
               ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue67;
               
               break joinrecoveredValue43;
            } else {
               double recoveredValue69 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_;
               int recoveredValue70 = (recoveredValue69 > 0.0D ? 1 : recoveredValue69 == 0.0D ? 0 : -1);
               if (recoveredValue70 != 0) {
                  int recoveredValue71 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                  int recoveredValue72 = (recoveredValue71 | 6);
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue72;
                  
                  break joinrecoveredValue43;
               } else {
                  double recoveredValue74 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_;
                  int recoveredValue75 = (recoveredValue74 > 0.0D ? 1 : recoveredValue74 == 0.0D ? 0 : -1);
                  if (recoveredValue75 != 0) {
                     int recoveredValue76 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                     int recoveredValue77 = (recoveredValue76 | 6);
                     ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue77;
                     
                     break joinrecoveredValue43;
                  } else {
                     int recoveredValue79 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                     int recoveredValue80 = (recoveredValue79 | 4);
                     ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue80;
                     
                     break joinrecoveredValue43;
                  }
               }
            }
         } else {
            double recoveredValue82 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2013_;
            int recoveredValue83 = (recoveredValue82 > 0.0D ? 1 : recoveredValue82 == 0.0D ? 0 : -1);
            if (recoveredValue83 != 0) {
               double recoveredValue84 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_;
               int recoveredValue85 = (recoveredValue84 > 0.0D ? 1 : recoveredValue84 == 0.0D ? 0 : -1);
               if (recoveredValue85 != 0) {
                  int recoveredValue86 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                  int recoveredValue87 = (recoveredValue86 | 6);
                  ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue87;
                  
                  break joinrecoveredValue43;
               } else {
                  double recoveredValue89 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_;
                  int recoveredValue90 = (recoveredValue89 > 0.0D ? 1 : recoveredValue89 == 0.0D ? 0 : -1);
                  if (recoveredValue90 != 0) {
                     int recoveredValue91 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                     int recoveredValue92 = (recoveredValue91 | 6);
                     ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue92;
                     
                     break joinrecoveredValue43;
                  } else {
                     double recoveredValue94 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_;
                     int recoveredValue95 = (recoveredValue94 > 0.0D ? 1 : recoveredValue94 == 0.0D ? 0 : -1);
                     if (recoveredValue95 != 0) {
                        int recoveredValue96 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                        int recoveredValue97 = (recoveredValue96 | 6);
                        ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue97;
                        
                        break joinrecoveredValue43;
                     } else {
                        int recoveredValue99 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                        int recoveredValue100 = (recoveredValue99 | 4);
                        ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue100;
                        
                        break joinrecoveredValue43;
                     }
                  }
               }
            } else {
               double recoveredValue102 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2023_;
               int recoveredValue103 = (recoveredValue102 > 0.0D ? 1 : recoveredValue102 == 0.0D ? 0 : -1);
               if (recoveredValue103 != 0) {
                  double recoveredValue104 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_;
                  int recoveredValue105 = (recoveredValue104 > 0.0D ? 1 : recoveredValue104 == 0.0D ? 0 : -1);
                  if (recoveredValue105 != 0) {
                     int recoveredValue106 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                     int recoveredValue107 = (recoveredValue106 | 6);
                     ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue107;
                     
                     break joinrecoveredValue43;
                  } else {
                     double recoveredValue109 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_;
                     int recoveredValue110 = (recoveredValue109 > 0.0D ? 1 : recoveredValue109 == 0.0D ? 0 : -1);
                     if (recoveredValue110 != 0) {
                        int recoveredValue111 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                        int recoveredValue112 = (recoveredValue111 | 6);
                        ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue112;
                        
                        break joinrecoveredValue43;
                     } else {
                        double recoveredValue114 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_;
                        int recoveredValue115 = (recoveredValue114 > 0.0D ? 1 : recoveredValue114 == 0.0D ? 0 : -1);
                        if (recoveredValue115 != 0) {
                           int recoveredValue116 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                           int recoveredValue117 = (recoveredValue116 | 6);
                           ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue117;
                           
                           break joinrecoveredValue43;
                        } else {
                           int recoveredValue119 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                           int recoveredValue120 = (recoveredValue119 | 4);
                           ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue120;
                           
                           break joinrecoveredValue43;
                        }
                     }
                  }
               } else {
                  double recoveredValue122 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u201D_;
                  int recoveredValue123 = (recoveredValue122 > 0.0D ? 1 : recoveredValue122 == 0.0D ? 0 : -1);
                  if (recoveredValue123 != 0) {
                     double recoveredValue124 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_;
                     int recoveredValue125 = (recoveredValue124 > 0.0D ? 1 : recoveredValue124 == 0.0D ? 0 : -1);
                     if (recoveredValue125 != 0) {
                        int recoveredValue126 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                        int recoveredValue127 = (recoveredValue126 | 6);
                        ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue127;
                        
                        break joinrecoveredValue43;
                     } else {
                        double recoveredValue129 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_;
                        int recoveredValue130 = (recoveredValue129 > 0.0D ? 1 : recoveredValue129 == 0.0D ? 0 : -1);
                        if (recoveredValue130 != 0) {
                           int recoveredValue131 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                           int recoveredValue132 = (recoveredValue131 | 6);
                           ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue132;
                           
                           break joinrecoveredValue43;
                        } else {
                           double recoveredValue134 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_;
                           int recoveredValue135 = (recoveredValue134 > 0.0D ? 1 : recoveredValue134 == 0.0D ? 0 : -1);
                           if (recoveredValue135 != 0) {
                              int recoveredValue136 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                              int recoveredValue137 = (recoveredValue136 | 6);
                              ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue137;
                              
                              break joinrecoveredValue43;
                           } else {
                              int recoveredValue139 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                              int recoveredValue140 = (recoveredValue139 | 4);
                              ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue140;
                              
                              break joinrecoveredValue43;
                           }
                        }
                     }
                  } else {
                     double recoveredValue142 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2021_;
                     int recoveredValue143 = (recoveredValue142 > 0.0D ? 1 : recoveredValue142 == 0.0D ? 0 : -1);
                     if (recoveredValue143 != 0) {
                        double recoveredValue144 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_;
                        int recoveredValue145 = (recoveredValue144 > 0.0D ? 1 : recoveredValue144 == 0.0D ? 0 : -1);
                        if (recoveredValue145 != 0) {
                           int recoveredValue146 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                           int recoveredValue147 = (recoveredValue146 | 6);
                           ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue147;
                           
                           break joinrecoveredValue43;
                        } else {
                           double recoveredValue149 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_;
                           int recoveredValue150 = (recoveredValue149 > 0.0D ? 1 : recoveredValue149 == 0.0D ? 0 : -1);
                           if (recoveredValue150 != 0) {
                              int recoveredValue151 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                              int recoveredValue152 = (recoveredValue151 | 6);
                              ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue152;
                              
                              break joinrecoveredValue43;
                           } else {
                              double recoveredValue154 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_;
                              int recoveredValue155 = (recoveredValue154 > 0.0D ? 1 : recoveredValue154 == 0.0D ? 0 : -1);
                              if (recoveredValue155 != 0) {
                                 int recoveredValue156 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                                 int recoveredValue157 = (recoveredValue156 | 6);
                                 ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue157;
                                 
                                 break joinrecoveredValue43;
                              } else {
                                 int recoveredValue159 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                                 int recoveredValue160 = (recoveredValue159 | 4);
                                 ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue160;
                                 
                                 break joinrecoveredValue43;
                              }
                           }
                        }
                     } else {
                        double recoveredValue162 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u00B6_;
                        int recoveredValue163 = (recoveredValue162 > 1.0D ? 1 : recoveredValue162 == 1.0D ? 0 : -1);
                        if (recoveredValue163 != 0) {
                           int recoveredValue164 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                           int recoveredValue165 = (recoveredValue164 | 2);
                           ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue165;
                           
                           break joinrecoveredValue43;
                        } else {
                           double recoveredValue167 = ((com.spire.presentation.packages.sprxcp)(this)).spr_uFEFF__u2014_;
                           int recoveredValue168 = (recoveredValue167 > 1.0D ? 1 : recoveredValue167 == 1.0D ? 0 : -1);
                           if (recoveredValue168 != 0) {
                              int recoveredValue169 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                              int recoveredValue170 = (recoveredValue169 | 2);
                              ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue170;
                              
                              break joinrecoveredValue43;
                           } else {
                              double recoveredValue172 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2122_;
                              int recoveredValue173 = (recoveredValue172 > 1.0D ? 1 : recoveredValue172 == 1.0D ? 0 : -1);
                              if (recoveredValue173 == 0) {
                                 
                                 break joinrecoveredValue43;
                              } else {
                                 int recoveredValue175 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
                                 int recoveredValue176 = (recoveredValue175 | 2);
                                 ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = recoveredValue176;
                                 
                                 break joinrecoveredValue43;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
      }
      int recoveredValue178 = ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_;
      joinrecoveredValue179: {
if (recoveredValue178 != 0) {
         
         break joinrecoveredValue179;
      } else {
         ((com.spire.presentation.packages.sprxcp)(this)).spr_u2022_ = 0;
         
         break joinrecoveredValue179;
      }
      }
      return;
   }
}
