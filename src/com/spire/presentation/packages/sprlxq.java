package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.PatternFillFormat;
import com.spire.presentation.drawing.PatternFillType;
import java.awt.Color;

public class sprlxq {
   private sprmqja spr_u203C_;
   private PatternFillType spr_u201D_;
   private sprmqja spr_u2031_;

   public PatternFillType spr_u2588__u2539_/* $VF was: spr█┹ */() {
      return this.spr_u201D_;
   }

   public sprlxq(PatternFillFormat patternfillformat, ActiveSlide activeslide, sprodr sprodr) {
      this.spr_u232C__u253A_/* $VF was: spr⌬┺ */(patternfillformat, activeslide, sprodr);
   }

   public sprmqja spr_u233C__u253A_/* $VF was: spr⌼┺ */() {
      return this.spr_u2031_;
   }

   public sprlxq() {
      this.spr_u201D_ = PatternFillType.UN_DEFINED;
      this.spr_u203C_ = sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(Color.BLACK);
      this.spr_u2031_ = sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(Color.WHITE);
   }

      public static com.spire.presentation.packages.sprvkja spr_u2532__u2539_(int arg0, com.spire.presentation.drawing.PatternFillType arg1, com.spire.presentation.packages.sprmqja arg2, com.spire.presentation.packages.sprmqja arg3) {
      com.spire.presentation.packages.sprmy recoveredValue0 = com.spire.presentation.drawing.PatternFillFormat.spr_u00A9_;
      byte recoveredValue1 = ((com.spire.presentation.drawing.PatternFillType)(arg1)).getValue();
      java.lang.Integer recoveredValue2 = java.lang.Integer.valueOf((int)(recoveredValue1));
      java.lang.Object recoveredValue3 = ((com.spire.presentation.packages.sprmy)(recoveredValue0)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue2));
      byte[][] recoveredValue4 = (byte[][])((java.lang.Object)(recoveredValue3));
      byte[][] recoveredValue5 = (byte[][])((java.lang.Object)(recoveredValue4));
      byte[][] recoveredValue6 = recoveredValue5;
      byte[][] recoveredValue18;
      joinrecoveredValue7: {
if (recoveredValue5 != null) {
         recoveredValue18 = (byte[][])(recoveredValue6);
         break joinrecoveredValue7;
      } else {
         com.spire.presentation.packages.sprmy recoveredValue9 = com.spire.presentation.drawing.PatternFillFormat.spr_u00A9_;
         com.spire.presentation.drawing.PatternFillType recoveredValue10 = com.spire.presentation.drawing.PatternFillType.PERCENT_05;
         byte recoveredValue11 = ((com.spire.presentation.drawing.PatternFillType)(recoveredValue10)).getValue();
         java.lang.Integer recoveredValue12 = java.lang.Integer.valueOf((int)(recoveredValue11));
         java.lang.Object recoveredValue13 = ((com.spire.presentation.packages.sprmy)(recoveredValue9)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue12));
         byte[][] recoveredValue14 = (byte[][])((java.lang.Object)(recoveredValue13));
         byte[][] recoveredValue15 = (byte[][])((java.lang.Object)(recoveredValue14));
         byte[][] recoveredValue16 = recoveredValue15;
         recoveredValue18 = (byte[][])(recoveredValue16);
         break joinrecoveredValue7;
      }
      }
      com.spire.presentation.packages.sprvkja recoveredValue25 = new com.spire.presentation.packages.sprvkja((int)(((((recoveredValue18[0]).length) + 1))), (int)((((recoveredValue18.length) + 1))), (int)(arg0));
      com.spire.presentation.packages.sprvkja recoveredValue26 = recoveredValue25;
      int recoveredValue27 = 0;
      int recoveredValue28 = (int)(recoveredValue27);
      int recoveredValue29 = (int)(0);
      looprecoveredValue30: while (true) {
         int recoveredValue31 = recoveredValue18.length;
         if (recoveredValue29 > recoveredValue31) {
            return (com.spire.presentation.packages.sprvkja)(recoveredValue26);
         } else {
            int recoveredValue32 = 0;
            int recoveredValue33 = (int)(recoveredValue32);
            int recoveredValue34 = (int)(0);
            looprecoveredValue35: while (true) {
               byte[] recoveredValue36 = recoveredValue18[0];
               int recoveredValue37 = recoveredValue36.length;
               if (recoveredValue34 > recoveredValue37) {
                  int recoveredValue38 = recoveredValue28 + (1);
                  int recoveredValue39 = (int)(recoveredValue38);
                  int recoveredValue40 = (int)(recoveredValue38);
                  recoveredValue28 = recoveredValue39;
                  recoveredValue29 = recoveredValue40;
                  continue looprecoveredValue30;
               } else {
                  byte[] recoveredValue41 = recoveredValue18[recoveredValue28];
                  byte recoveredValue42 = recoveredValue41[recoveredValue33];
                  float recoveredValue43 = (float)(recoveredValue42);
                  float recoveredValue44 = (recoveredValue43 / 255.0F);
                  float recoveredValue45 = recoveredValue44;
                  float recoveredValue46 = (1.0F - recoveredValue45);
                  float recoveredValue47 = recoveredValue46;
                  int recoveredValue48 = ((com.spire.presentation.packages.sprmqja)(arg3)).spr_u2589__u233C__uFEFF__u2014_();
                  float recoveredValue49 = (float)(recoveredValue48);
                  float recoveredValue50 = (recoveredValue49 * recoveredValue45);
                  int recoveredValue51 = ((com.spire.presentation.packages.sprmqja)(arg2)).spr_u2589__u233C__uFEFF__u2014_();
                  float recoveredValue52 = (float)(recoveredValue51);
                  float recoveredValue53 = (recoveredValue52 * recoveredValue47);
                  float recoveredValue54 = (recoveredValue50 + recoveredValue53);
                  int recoveredValue55 = java.lang.Math.round((float)(recoveredValue54));
                  int recoveredValue56 = ((com.spire.presentation.packages.sprmqja)(arg3)).spr_u201D__u233E__uFEFF__u2014_();
                  float recoveredValue57 = (float)(recoveredValue56);
                  float recoveredValue58 = (recoveredValue57 * recoveredValue45);
                  int recoveredValue59 = ((com.spire.presentation.packages.sprmqja)(arg2)).spr_u201D__u233E__uFEFF__u2014_();
                  float recoveredValue60 = (float)(recoveredValue59);
                  float recoveredValue61 = (recoveredValue60 * recoveredValue47);
                  float recoveredValue62 = (recoveredValue58 + recoveredValue61);
                  int recoveredValue63 = java.lang.Math.round((float)(recoveredValue62));
                  int recoveredValue64 = ((com.spire.presentation.packages.sprmqja)(arg3)).spr_u2156__u233C__uFEFF__u2014_();
                  float recoveredValue65 = (float)(recoveredValue64);
                  float recoveredValue66 = (recoveredValue65 * recoveredValue45);
                  int recoveredValue67 = ((com.spire.presentation.packages.sprmqja)(arg2)).spr_u2156__u233C__uFEFF__u2014_();
                  float recoveredValue68 = (float)(recoveredValue67);
                  float recoveredValue69 = (recoveredValue68 * recoveredValue47);
                  float recoveredValue70 = (recoveredValue66 + recoveredValue69);
                  int recoveredValue71 = java.lang.Math.round((float)(recoveredValue70));
                  int recoveredValue72 = ((com.spire.presentation.packages.sprmqja)(arg3)).spr_u2018__u233E__uFEFF__u2014_();
                  float recoveredValue73 = (float)(recoveredValue72);
                  float recoveredValue74 = (recoveredValue73 * recoveredValue45);
                  int recoveredValue75 = ((com.spire.presentation.packages.sprmqja)(arg2)).spr_u2018__u233E__uFEFF__u2014_();
                  float recoveredValue76 = (float)(recoveredValue75);
                  float recoveredValue77 = (recoveredValue76 * recoveredValue47);
                  float recoveredValue78 = (recoveredValue74 + recoveredValue77);
                  int recoveredValue79 = recoveredValue33 + (1);
                  int recoveredValue80 = java.lang.Math.round((float)(recoveredValue78));
                  com.spire.presentation.packages.sprmqja recoveredValue81 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue55), (int)(recoveredValue63), (int)(recoveredValue71), (int)(recoveredValue80));
                  ((com.spire.presentation.packages.sprvkja)(recoveredValue26)).spr_u2519__u233E__uFEFF__u2014_((int)(recoveredValue33), (int)(recoveredValue28), (com.spire.presentation.packages.sprmqja)(recoveredValue81));
                  int recoveredValue82 = (int)(recoveredValue79);
                  int recoveredValue83 = (int)(recoveredValue79);
                  recoveredValue33 = recoveredValue82;
                  recoveredValue34 = recoveredValue83;
                  continue looprecoveredValue35;
               }
            }
         }
      }
   }


   public void spr_u25A4__u2539_/* $VF was: spr▤┹ */(PatternFillFormat patternfillformat, ActiveSlide activeslide, sprodr sprodr) {
      if (patternfillformat != null) {
         if (patternfillformat.getPatternType() != PatternFillType.UN_DEFINED) {
            this.spr_u201D_ = patternfillformat.getPatternType();
         }

         if (patternfillformat.getForegroundColor().spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
            this.spr_u203C_ = patternfillformat.getForegroundColor().spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr);
         }

         if (patternfillformat.getBackgroundColor().spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
            this.spr_u2031_ = patternfillformat.getBackgroundColor().spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr);
         }
      }
   }

   public sprmqja spr_u2503__u2539_/* $VF was: spr┃┹ */() {
      return this.spr_u203C_;
   }

   public void spr_u232C__u253A_/* $VF was: spr⌬┺ */(PatternFillFormat patternfillformat, ActiveSlide activeslide, sprodr sprodr) {
      if (patternfillformat != null) {
         this.spr_u201D_ = patternfillformat.getPatternType();
         this.spr_u203C_ = patternfillformat.getForegroundColor().spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr);
         this.spr_u2031_ = patternfillformat.getBackgroundColor().spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr);
      }
   }

      public com.spire.presentation.packages.sprvkja spr_u2020__u253A_(com.spire.presentation.packages.sprmqja arg0, com.spire.presentation.packages.sprmqja arg1) {
      com.spire.presentation.drawing.PatternFillType recoveredValue0 = ((com.spire.presentation.packages.sprlxq)(this)).spr_u2588__u2539_();
      com.spire.presentation.packages.sprvkja recoveredValue1 = com.spire.presentation.packages.sprlxq.spr_u2532__u2539_((int)(139273), (com.spire.presentation.drawing.PatternFillType)(recoveredValue0), (com.spire.presentation.packages.sprmqja)(arg0), (com.spire.presentation.packages.sprmqja)(arg1));
      return (com.spire.presentation.packages.sprvkja)(recoveredValue1);
   }

}
