package com.spire.presentation.packages;

public class sprspz {
   public double spr_u2026_;
   public double spr_u203C_;
   public String spr_u201D_;
   public double spr_u2031_;

   public void spr_u2502__u00A9_/* $VF was: spr│© */(double d0) {
      this.spr_u2026_ = d0;
   }

   public sprspz() {
   }

   public double spr_u3181_() {
      return this.spr_u2026_;
   }

   public double spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u233A__u00A9_/* $VF was: spr⌺© */(double d0) {
      this.spr_u203C_ = d0;
   }

   public sprspz(sprzmz sprzmz, String s, String s1, String s2) {
      if (sprzmz != null) {
         this.spr_u201C__u2593_/* $VF was: spr“▓ */(sprzmz, s, s1, s2);
      }
   }

   public void spr_u25D1__u2528_/* $VF was: spr◑┨ */(double d0) {
      this.spr_u2031_ = d0;
   }

   public String spr_u00A9__u2593_/* $VF was: spr©▓ */(double d0) {
      String s1 = "" + sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */() + 0.0 * d0 + "";
      Object[] aobject = new Object[0];
      boolean flag = true;
      String s = String.format(s1, aobject);
      return new StringBuilder().insert(0, s).append("cm").toString();
   }

   public void spr_u215C__u2590_/* $VF was: spr⅜▐ */(sprzmz sprzmz, String s, String s1) {
      if (!Double.isNaN(this.spr_u203C_) && !Double.isNaN(this.spr_u2026_) && !Double.isNaN(this.spr_u2031_)) {
         String s3 = sprutr.spr_u2156__u201C_/* $VF was: spr⅖“ */("UkMm]kLm]kOmT");
         Object[] aobject = new Object[3];
         boolean flag = true;
         aobject[0] = this.spr_u00A9__u2593_/* $VF was: spr©▓ */(this.spr_u203C_);
         aobject[1] = this.spr_u00A9__u2593_/* $VF was: spr©▓ */(this.spr_u2026_);
         aobject[2] = this.spr_u00A9__u2593_/* $VF was: spr©▓ */(this.spr_u2031_);
         String s2 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject);
         sprzmz.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, s2);
      }
   }

   public void spr_u201C__u2593_/* $VF was: spr“▓ */(sprzmz sprzmz, String s, String s1, String s2) {
      if (sprzmz != null) {
         this.spr_u201D_ = sprzmz.spr_u258A__u253B_/* $VF was: spr▊┻ */(s, s1, s2);
         this.spr_u201D_ = this.spr_u201D_.replace("(", "");
         this.spr_u201D_ = this.spr_u201D_.replace(")", "");
         if (!"".equals(this.spr_u201D_)) {
            String[] a = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(this.spr_u201D_, ' ');
            this.spr_u203C_ = sprzmz.spr_u2158__u2590_/* $VF was: spr⅘▐ */(a[0]);
            this.spr_u2026_ = sprzmz.spr_u2158__u2590_/* $VF was: spr⅘▐ */(a[1]);
            this.spr_u2031_ = sprzmz.spr_u2158__u2590_/* $VF was: spr⅘▐ */(a[2]);
         }
      }
   }

   public double spr_u253E__uFE3C_/* $VF was: spr┾︼ */() {
      return this.spr_u2031_;
   }
}
