package com.spire.presentation.packages;

public final class sprdzaa {
   public float spr_u203C_;
   public float spr_u201D_;
   public float spr_u2031_;

   public sprdzaa(sprgvja sprgvja, float f) {
      this(sprgvja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgvja.spr_u3181_(), f);
   }

      public static com.spire.presentation.packages.sprdzaa spr_u252B__u25A2_(com.spire.presentation.packages.sprdzaa arg0, com.spire.presentation.packages.sprdzaa arg1) {
      com.spire.presentation.packages.sprdzaa recoveredValue10 = new com.spire.presentation.packages.sprdzaa((float)((((((com.spire.presentation.packages.sprdzaa)(arg0)).spr_u201D_) + (((com.spire.presentation.packages.sprdzaa)(arg1)).spr_u201D_)))), (float)((((((com.spire.presentation.packages.sprdzaa)(arg0)).spr_u203C_) + (((com.spire.presentation.packages.sprdzaa)(arg1)).spr_u203C_)))), (float)((((((com.spire.presentation.packages.sprdzaa)(arg0)).spr_u2031_) + (((com.spire.presentation.packages.sprdzaa)(arg1)).spr_u2031_)))));
      return (com.spire.presentation.packages.sprdzaa)(recoveredValue10);
   }


      public static float spr_u232C__u25A2_(com.spire.presentation.packages.sprdzaa arg0, com.spire.presentation.packages.sprdzaa arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprdzaa)(arg0)).spr_u201D_;
      float recoveredValue1 = ((com.spire.presentation.packages.sprdzaa)(arg1)).spr_u201D_;
      float recoveredValue2 = (recoveredValue0 * recoveredValue1);
      float recoveredValue3 = ((com.spire.presentation.packages.sprdzaa)(arg0)).spr_u203C_;
      float recoveredValue4 = ((com.spire.presentation.packages.sprdzaa)(arg1)).spr_u203C_;
      float recoveredValue5 = (recoveredValue3 * recoveredValue4);
      float recoveredValue6 = (recoveredValue2 + recoveredValue5);
      float recoveredValue7 = ((com.spire.presentation.packages.sprdzaa)(arg0)).spr_u2031_;
      float recoveredValue8 = ((com.spire.presentation.packages.sprdzaa)(arg1)).spr_u2031_;
      float recoveredValue9 = (recoveredValue7 * recoveredValue8);
      float recoveredValue10 = (recoveredValue6 + recoveredValue9);
      return (float)(recoveredValue10);
   }


   public float spr_u2557__u25A2_/* $VF was: spr╗▢ */() {
      return (float)Math.sqrt(this.spr_u201D_ * this.spr_u201D_ + this.spr_u203C_ * this.spr_u203C_ + this.spr_u2031_ * this.spr_u2031_);
   }

   public sprdzaa(sprsuja sprsuja) {
      this(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_(), 0.0F);
   }

   public sprdzaa(sprsuja sprsuja, float f) {
      this(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_(), f);
   }

   public void spr_u253D__u203C_/* $VF was: spr┽‼ */() {
      float a;
      if ((a = this.spr_u2557__u25A2_/* $VF was: spr╗▢ */()) != 0.0F) {
         this.spr_u201D_ /= a;
         this.spr_u203C_ /= a;
         this.spr_u2031_ /= a;
      }
   }

      public static com.spire.presentation.packages.sprdzaa spr_u2501__u25A2_(com.spire.presentation.packages.sprdzaa arg0, com.spire.presentation.packages.sprdzaa arg1) {
      com.spire.presentation.packages.sprdzaa recoveredValue10 = new com.spire.presentation.packages.sprdzaa((float)((((((com.spire.presentation.packages.sprdzaa)(arg0)).spr_u201D_) - (((com.spire.presentation.packages.sprdzaa)(arg1)).spr_u201D_)))), (float)((((((com.spire.presentation.packages.sprdzaa)(arg0)).spr_u203C_) - (((com.spire.presentation.packages.sprdzaa)(arg1)).spr_u203C_)))), (float)((((((com.spire.presentation.packages.sprdzaa)(arg0)).spr_u2031_) - (((com.spire.presentation.packages.sprdzaa)(arg1)).spr_u2031_)))));
      return (com.spire.presentation.packages.sprdzaa)(recoveredValue10);
   }


      public static com.spire.presentation.packages.sprdzaa spr_u252D__u25A2_(com.spire.presentation.packages.sprdzaa arg0, com.spire.presentation.packages.sprdzaa arg1) {
      com.spire.presentation.packages.sprdzaa recoveredValue22 = new com.spire.presentation.packages.sprdzaa((float)((((((((com.spire.presentation.packages.sprdzaa)(arg0)).spr_u203C_) * (((com.spire.presentation.packages.sprdzaa)(arg1)).spr_u2031_))) - (((((com.spire.presentation.packages.sprdzaa)(arg0)).spr_u2031_) * (((com.spire.presentation.packages.sprdzaa)(arg1)).spr_u203C_)))))), (float)((((((((com.spire.presentation.packages.sprdzaa)(arg0)).spr_u2031_) * (((com.spire.presentation.packages.sprdzaa)(arg1)).spr_u201D_))) - (((((com.spire.presentation.packages.sprdzaa)(arg0)).spr_u201D_) * (((com.spire.presentation.packages.sprdzaa)(arg1)).spr_u2031_)))))), (float)((((((((com.spire.presentation.packages.sprdzaa)(arg0)).spr_u201D_) * (((com.spire.presentation.packages.sprdzaa)(arg1)).spr_u203C_))) - (((((com.spire.presentation.packages.sprdzaa)(arg0)).spr_u203C_) * (((com.spire.presentation.packages.sprdzaa)(arg1)).spr_u201D_)))))));
      return (com.spire.presentation.packages.sprdzaa)(recoveredValue22);
   }


   public sprdzaa(float f, float f1, float f2) {
      this.spr_u201D_ = f;
      this.spr_u203C_ = f1;
      this.spr_u2031_ = f2;
   }

   public boolean spr_u2159__u25A4_/* $VF was: spr⅙▤ */(sprdzaa sprdzaa) {
      return this.spr_u201D_ == sprdzaa.spr_u201D_ && this.spr_u203C_ == sprdzaa.spr_u203C_ && this.spr_u2031_ == sprdzaa.spr_u2031_;
   }

   public sprdzaa(sprgvja sprgvja) {
      this(sprgvja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgvja.spr_u3181_(), 0.0F);
   }
}
