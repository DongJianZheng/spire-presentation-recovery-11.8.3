package com.spire.presentation.packages;

import java.util.Locale;

public class sprjnz {
   public double spr_u2026_;
   public double spr_u203C_;
   public String spr_u201D_;
   public double spr_u2031_;

   public sprjnz() {
   }

   public void spr_u2502__u00A9_/* $VF was: spr│© */(double d0) {
      this.spr_u2031_ = d0;
   }

   public void spr_u25D1__u2528_/* $VF was: spr◑┨ */(double d0) {
      this.spr_u203C_ = d0;
   }

   public double spr_u253E__uFE3C_/* $VF was: spr┾︼ */() {
      return this.spr_u203C_;
   }

   public double spr_u3181_() {
      return this.spr_u2031_;
   }

   public void spr_u2527__u2591_/* $VF was: spr┧░ */(sprzmz sprzmz, String s) {
      if (!Double.isNaN(this.spr_u2026_) && !Double.isNaN(this.spr_u2031_) && !Double.isNaN(this.spr_u203C_)) {
         String s2 = sprwxo.spr_u2156__u201C_/* $VF was: spr⅖“ */("|IzY|HzY|Kz");
         Object[] aobject = new Object[3];
         boolean flag = true;
         Locale locale = sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         String s3 = this.spr_u2026_ + "";
         Object[] aobject1 = new Object[0];
         boolean flag1 = true;
         aobject[0] = String.format(locale, s3, aobject1);
         Locale locale1 = sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         s3 = this.spr_u2031_ + "";
         aobject1 = new Object[0];
         flag1 = true;
         aobject[1] = String.format(locale1, s3, aobject1);
         locale1 = sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         s3 = this.spr_u203C_ + "";
         aobject1 = new Object[0];
         flag1 = true;
         aobject[2] = String.format(locale1, s3, aobject1);
         String a = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject);
         sprzmz.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, sprzmz.spr_u25A0__u250E_/* $VF was: spr■┎ */(), a);
      }
   }

   public double spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u2026_;
   }

   public void spr_u2030__u2591_/* $VF was: spr‰░ */(sprzmz sprzmz, String s, String s1) {
      if (sprzmz != null) {
         this.spr_u201D_ = sprzmz.spr_u258A__u253B_/* $VF was: spr▊┻ */(s, sprzmz.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s1);
      } else {
         this.spr_u201D_ = s1;
      }

      if (!"".equals(this.spr_u201D_)) {
         String[] a;
         this.spr_u2026_ = sprpkja.spr_u2476__u2446__uFEFF__u2014_/* $VF was: spr⑶⑆﻿— */((a = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(this.spr_u201D_, ' '))[0], sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         this.spr_u2031_ = sprpkja.spr_u2476__u2446__uFEFF__u2014_/* $VF was: spr⑶⑆﻿— */(a[1], sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         this.spr_u203C_ = sprpkja.spr_u2476__u2446__uFEFF__u2014_/* $VF was: spr⑶⑆﻿— */(a[2], sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
      }
   }

   public sprjnz(sprzmz sprzmz, String s, String s1) {
      if (sprzmz != null) {
         this.spr_u2030__u2591_/* $VF was: spr‰░ */(sprzmz, s, s1);
      }
   }

   public void spr_u233A__u00A9_/* $VF was: spr⌺© */(double d0) {
      this.spr_u2026_ = d0;
   }
}
