package com.spire.presentation.packages;

@sprtea
public class sprzvn {
   private float spr_u201C_;
   private float spr_u2018_;
   private String spr_u2020_;
   private float spr_u2026_;
   private int spr_u203C_;
   private float spr_u201D_;
   private float spr_u2031_;

   @sprtea
   public sprzvn(String s, int i, float f) {
      this.spr_u2020_ = s;
      this.spr_u203C_ = i;
      this.spr_u201C_ = f;
   }

   @sprtea
   public static sprzvn spr_u250C__u2511_/* $VF was: spr┌┑ */(String s) {
      return new sprzvn(s, 1);
   }

   @sprtea
   public static sprzvn spr_u2159__u250D_/* $VF was: spr⅙┍ */(String s, float f, float f1, float f2) {
      if (f2 < 0.0F) {
         throw new IllegalArgumentException(sprvwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("if\\duhP}\\{"));
      }

      sprzvn sprzvn = new sprzvn(s, 0);
      sprzvn.spr_u2018_ = f;
      sprzvn.spr_u201C_ = f1;
      sprzvn.spr_u2031_ = f2;
      return sprzvn;
   }

   @sprtea
   public static sprzvn spr_u2519__u250D_/* $VF was: spr┙┍ */(String s, float f) {
      sprzvn sprzvn = new sprzvn(s, 2);
      sprzvn.spr_u201C_ = f;
      return sprzvn;
   }

   @sprtea
   public static sprzvn spr_u252D__u2511_/* $VF was: spr┭┑ */(String s, float f, float f1, float f2, float f3) {
      sprzvn sprzvn = new sprzvn(s, 4);
      sprzvn.spr_u2018_ = f;
      sprzvn.spr_u2026_ = f2;
      sprzvn.spr_u201D_ = f1;
      sprzvn.spr_u201C_ = f3;
      return sprzvn;
   }

   @sprtea
   public static sprzvn spr_u252F__u250D_/* $VF was: spr┯┍ */(String s, sprsuja sprsuja) {
      return spr_u2159__u250D_/* $VF was: spr⅙┍ */(s, sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_(), 0.0F);
   }

   @sprtea
   public void spr_u2518__u2510_(com.spire.presentation.packages.spryjn arg0) {
      this.spr_u2526__u250D_((com.spire.presentation.packages.spryjn)(arg0));
      this.spr_u215F__u250D_((com.spire.presentation.packages.spryjn)(arg0));
      return;
   }

   @sprtea
   public static sprzvn spr_u2580__u2511_/* $VF was: spr▀┑ */(String s, float f) {
      sprzvn sprzvn = new sprzvn(s, 6);
      sprzvn.spr_u201C_ = f;
      return sprzvn;
   }

   @sprtea
   public static sprzvn spr_u2543__u250D_/* $VF was: spr╃┍ */(String s) {
      return new sprzvn(s, 5);
   }

   @sprtea
   public sprzvn(String s, int i) {
      this.spr_u2020_ = s;
      this.spr_u203C_ = i;
   }

   @sprtea
   public static sprzvn spr_u257F__u2511_/* $VF was: spr╿┑ */(String s, float f) {
      sprzvn sprzvn = new sprzvn(s, 3);
      sprzvn.spr_u2018_ = f;
      return sprzvn;
   }

   @sprtea
   public static sprzvn spr_u2554__u250D_/* $VF was: spr╔┍ */(String s, float f) {
      sprzvn sprzvn = new sprzvn(s, 7);
      sprzvn.spr_u2018_ = f;
      return sprzvn;
   }

   private void spr_u2526__u250D_(com.spire.presentation.packages.spryjn arg0) {
      java.lang.String recoveredValue0 = "!pJvZpKv";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprpdi.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprzvn)(this)).spr_u2020_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprzvn)(this)).spr_u203C_;
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprhxn.spr_u252A__u2511_((int)(recoveredValue3));
      ((com.spire.presentation.packages.spryjn)(arg0)).spr_u250F__u250A_((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue4));
      return;
   }

   private void spr_u215F__u250D_(com.spire.presentation.packages.spryjn arg0) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprzvn)(this)).spr_u2018_;
      int recoveredValue1 = (int)(recoveredValue0);
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprebp.spr_u2579__u2521_((int)(recoveredValue1));
      java.lang.String recoveredValue3 = recoveredValue2;
      float recoveredValue4 = ((com.spire.presentation.packages.sprzvn)(this)).spr_u201D_;
      int recoveredValue5 = (int)(recoveredValue4);
      java.lang.String recoveredValue6 = com.spire.presentation.packages.sprebp.spr_u2579__u2521_((int)(recoveredValue5));
      java.lang.String recoveredValue7 = recoveredValue6;
      float recoveredValue8 = ((com.spire.presentation.packages.sprzvn)(this)).spr_u2026_;
      int recoveredValue9 = (int)(recoveredValue8);
      java.lang.String recoveredValue10 = com.spire.presentation.packages.sprebp.spr_u2579__u2521_((int)(recoveredValue9));
      java.lang.String recoveredValue11 = recoveredValue10;
      float recoveredValue12 = ((com.spire.presentation.packages.sprzvn)(this)).spr_u201C_;
      int recoveredValue13 = (int)(recoveredValue12);
      java.lang.String recoveredValue14 = com.spire.presentation.packages.sprebp.spr_u2579__u2521_((int)(recoveredValue13));
      java.lang.String recoveredValue15 = recoveredValue14;
      float recoveredValue16 = ((com.spire.presentation.packages.sprzvn)(this)).spr_u2031_;
      java.lang.String recoveredValue17 = com.spire.presentation.packages.spryjn.spr_uFE3B__u250B_((float)(recoveredValue16));
      java.lang.String recoveredValue18 = recoveredValue17;
      int recoveredValue19 = ((com.spire.presentation.packages.sprzvn)(this)).spr_u203C_;
      switch (recoveredValue19) {
         case 0: {
         com.spire.presentation.packages.spryjn recoveredValue20 = (com.spire.presentation.packages.spryjn)(arg0);
         looprecoveredValue21: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.spryjn recoveredValue22 = (com.spire.presentation.packages.spryjn)(recoveredValue20);
               recoveredValue20 = recoveredValue22;
               continue looprecoveredValue21;
            } else {
               java.lang.String recoveredValue23 = "\u0013r\u0003t\u0013r\u0002t\u0013r\u0001t";
               java.lang.String recoveredValue24 = com.spire.presentation.packages.sprvwz.spr_u2156__u201C_((java.lang.String)(recoveredValue23));
               ((com.spire.presentation.packages.spryjn)(recoveredValue20)).spr_u2515__u250B_((java.lang.String)(recoveredValue24), (java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue15), (java.lang.String)(recoveredValue18));
               java.lang.String recoveredValue25 = "]";
               ((com.spire.presentation.packages.spryjn)(recoveredValue20)).spr_u251D__u250B_((java.lang.String)(recoveredValue25));
               return;
            }
         }
         }
         case 1: case 5: {
         java.lang.String recoveredValue26 = "]";
         ((com.spire.presentation.packages.spryjn)(arg0)).spr_u251D__u250B_((java.lang.String)(recoveredValue26));
         return;
         }
         case 2: case 6: {
         java.lang.String recoveredValue27 = "ZpJv";
         java.lang.String recoveredValue28 = com.spire.presentation.packages.sprpdi.spr_u2156__u201C_((java.lang.String)(recoveredValue27));
         ((com.spire.presentation.packages.spryjn)(arg0)).spr_u2586__u250A_((java.lang.String)(recoveredValue28), (java.lang.String)(recoveredValue15));
         java.lang.String recoveredValue29 = "]";
         ((com.spire.presentation.packages.spryjn)(arg0)).spr_u251D__u250B_((java.lang.String)(recoveredValue29));
         return;
         }
         case 3: case 7: {
         java.lang.String recoveredValue30 = "\u0013r\u0003t";
         java.lang.String recoveredValue31 = com.spire.presentation.packages.sprvwz.spr_u2156__u201C_((java.lang.String)(recoveredValue30));
         ((com.spire.presentation.packages.spryjn)(arg0)).spr_u2586__u250A_((java.lang.String)(recoveredValue31), (java.lang.String)(recoveredValue3));
         java.lang.String recoveredValue32 = "]";
         ((com.spire.presentation.packages.spryjn)(arg0)).spr_u251D__u250B_((java.lang.String)(recoveredValue32));
         return;
         }
         case 4: {
         java.lang.String recoveredValue33 = "r\u0003t\u0013r\u0002t";
         java.lang.String recoveredValue34 = "ZpJvZpKv";
         java.lang.String recoveredValue35 = com.spire.presentation.packages.sprpdi.spr_u2156__u201C_((java.lang.String)(recoveredValue34));
         ((com.spire.presentation.packages.spryjn)(arg0)).spr_u250F__u250A_((java.lang.String)(recoveredValue35), (java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue7));
         java.lang.String recoveredValue36 = com.spire.presentation.packages.sprvwz.spr_u2156__u201C_((java.lang.String)(recoveredValue33));
         ((com.spire.presentation.packages.spryjn)(arg0)).spr_u250F__u250A_((java.lang.String)(recoveredValue36), (java.lang.String)(recoveredValue11), (java.lang.String)(recoveredValue15));
         java.lang.String recoveredValue37 = "]";
         ((com.spire.presentation.packages.spryjn)(arg0)).spr_u251D__u250B_((java.lang.String)(recoveredValue37));
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue41 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpdi.spr_u2156__u201C_((java.lang.String)(("[\u001by\u001bf\u001f\u007f\u001fyZe\u001bf\u001f1ZM\u0013\u007f.r\nn"))))));
         throw recoveredValue41;
         }
      }
   }
}
