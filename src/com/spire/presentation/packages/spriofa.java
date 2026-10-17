package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprftfa;
import com.spire.presentation.packages.sprgufa;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprshn;
import com.spire.presentation.packages.sprsmfa;
import com.spire.presentation.packages.sprvna;
import com.spire.presentation.packages.sprvvja;
public final class spriofa implements sprvna {
   private sprftfa spr_u203C_;
   private int[] spr_u201D_;
   private boolean spr_u2031_;

   public spriofa(int[] aint) {
      this(aint, false);
   }

   @Override
   public int spr_u2536__u2018_/* $VF was: spr┶‘ */(sprmqja sprmqja) {
      return this.spr_u00A9__u2019_/* $VF was: spr©’ */(sprmqja.spr_u2447__u2528_/* $VF was: spr⑇┨ */());
   }

   @Override
   public int spr_u2554__u2018_/* $VF was: spr╔‘ */(int i) {
      if (i < this.spr_u201D_.length && i >= 0) {
         return this.spr_u201D_[i];
      } else {
         throw new sprawja(
            "index",
            sprshn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001e\u0015/]9\r/\u001e#\u001b#\u0018.]#\u0013.\u00182]&\u0014/\u000ej\u0012?\tj\u0012,]>\u0015/]/\u0013>\u000f#\u00189]&\u0018$\u001a>\u0015d"
            )
         );
      }
   }

   public static spriofa spr_u2579__u201C__uFEFF__u2014_/* $VF was: spr╹“﻿— */(sprvna sprvna) {
      return spr_u203B__u201C__uFEFF__u2014_/* $VF was: spr※“﻿— */(sprvna, sprvna != null ? sprvna.spr_u2586__u2018_/* $VF was: spr▆‘ */() : false);
   }

   @Override
   public int spr_u00A9__u2019_/* $VF was: spr©’ */(int i) {
      return this.spr_u203C_.spr_u00A9__u2019_/* $VF was: spr©’ */(i);
   }

   public spriofa(int[] aint, boolean i) {
      this.spr_u2581__u2019__uFEFF__u2014_/* $VF was: spr▁’﻿— */(aint, (boolean)i);
   }

   @Override
   public sprmqja spr_u2508__u2018_/* $VF was: spr┈‘ */(int i) {
      return sprmqja.spr_u251E__u2019__uFEFF__u2014_/* $VF was: spr┞’﻿— */(this.spr_u2554__u2018_/* $VF was: spr╔‘ */(i));
   }

   public spriofa(sprmqja[] asprmqja) {
      int[] aint1 = new int[asprmqja.length];
      int l = 1;
      int[] aint = aint1;

      int i;
      for (int j = i = 0; j < asprmqja.length; j = i) {
         int k = i;
         l = asprmqja[i].spr_u2447__u2528_/* $VF was: spr⑇┨ */();
         i++;
         aint[k] = l;
      }

      this.spr_u2581__u2019__uFEFF__u2014_/* $VF was: spr▁’﻿— */(aint, false);
   }

   public static spriofa spr_u203B__u201C__uFEFF__u2014_/* $VF was: spr※“﻿— */(sprvna sprvna, boolean i) {
      spriofa spriofa = null;
      if (sprvna != null) {
         int[] aint = sprsmfa.spr_u2516__u201D__uFEFF__u2014_/* $VF was: spr┖”﻿— */(sprvna.spr_u322F__u20E0__u2018_/* $VF was: spr㈯⃠‘ */());
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprvna.spr_u2557__u2019_/* $VF was: spr╗’ */()).copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aint), 0);
         spriofa = new spriofa(aint, (boolean)i);
      }

      return spriofa;
   }

   @Override
   public sprmqja[] spr_u2510__u2013_/* $VF was: spr┐– */() {
      sprmqja[] asprmqja1 = new sprmqja[this.spr_u201D_.length];
      boolean flag = true;
      sprmqja[] asprmqja = asprmqja1;

      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         int k = i;
         sprmqja sprmqja = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_/* $VF was: spr┞’﻿— */(this.spr_u201D_[i]);
         i++;
         asprmqja[k] = sprmqja;
      }

      return asprmqja;
   }

   @Override
   public boolean spr_u2586__u2018_/* $VF was: spr▆‘ */() {
      return this.spr_u2031_;
   }

   @Override
   public int[] spr_u2557__u2019_/* $VF was: spr╗’ */() {
      int[] aint = sprsmfa.spr_u2516__u201D__uFEFF__u2014_/* $VF was: spr┖”﻿— */(this.spr_u201D_.length);
      System.arraycopy(this.spr_u201D_, 0, aint, 0, this.spr_u201D_.length);
      return aint;
   }

   @Override
   public int spr_u322F__u20E0__u2018_/* $VF was: spr㈯⃠‘ */() {
      return this.spr_u201D_.length;
   }

   private void spr_u2581__u2019__uFEFF__u2014_(int[] arg0, boolean arg1) {
      int recoveredValue0 = 1;
      int[] recoveredValue1 = arg0;
      int recoveredValue2 = arg0.length;
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue0);
      int recoveredValue6 = (int)(recoveredValue4);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= recoveredValue3) {
            if (recoveredValue5 == 0) {
               com.spire.presentation.packages.sprgufa recoveredValue10 = new com.spire.presentation.packages.sprgufa((int[])(arg0));
               ((com.spire.presentation.packages.spriofa)(this)).spr_u203C_ = recoveredValue10;
               ((com.spire.presentation.packages.spriofa)(this)).spr_u201D_ = arg0;
               ((com.spire.presentation.packages.spriofa)(this)).spr_u2031_ = arg1;
               return;
            } else {
               com.spire.presentation.packages.sprftfa recoveredValue12 = new com.spire.presentation.packages.sprftfa((int[])(arg0));
               ((com.spire.presentation.packages.spriofa)(this)).spr_u203C_ = recoveredValue12;
               ((com.spire.presentation.packages.spriofa)(this)).spr_u201D_ = arg0;
               ((com.spire.presentation.packages.spriofa)(this)).spr_u2031_ = arg1;
               return;
            }
         } else {
            int recoveredValue13 = recoveredValue1[recoveredValue6];
            int recoveredValue14 = (recoveredValue13 >> 24);
            int recoveredValue15 = (recoveredValue14 & 255);
            if (recoveredValue15 == 255) {
               int recoveredValue16 = recoveredValue6 + (1);
               int recoveredValue17 = (int)(recoveredValue5);
               int recoveredValue18 = (int)(recoveredValue16);
               int recoveredValue19 = (int)(recoveredValue16);
               recoveredValue5 = recoveredValue17;
               recoveredValue6 = recoveredValue18;
               recoveredValue7 = recoveredValue19;
               continue looprecoveredValue8;
            } else {
               int recoveredValue20 = 0;
               if (recoveredValue20 == 0) {
                  com.spire.presentation.packages.sprgufa recoveredValue22 = new com.spire.presentation.packages.sprgufa((int[])(arg0));
                  ((com.spire.presentation.packages.spriofa)(this)).spr_u203C_ = recoveredValue22;
                  ((com.spire.presentation.packages.spriofa)(this)).spr_u201D_ = arg0;
                  ((com.spire.presentation.packages.spriofa)(this)).spr_u2031_ = arg1;
                  return;
               } else {
                  com.spire.presentation.packages.sprftfa recoveredValue24 = new com.spire.presentation.packages.sprftfa((int[])(arg0));
                  ((com.spire.presentation.packages.spriofa)(this)).spr_u203C_ = recoveredValue24;
                  ((com.spire.presentation.packages.spriofa)(this)).spr_u201D_ = arg0;
                  ((com.spire.presentation.packages.spriofa)(this)).spr_u2031_ = arg1;
                  return;
               }
            }
         }
      }
   }
}
