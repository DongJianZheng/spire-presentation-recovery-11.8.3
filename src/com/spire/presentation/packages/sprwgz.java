package com.spire.presentation.packages;

import java.util.Locale;

public class sprwgz {
   private double spr_u203C_;
   private double spr_u201D_;
   private String spr_u2031_;

   public void spr_u2527__u2591_/* $VF was: spr┧░ */(sprzmz sprzmz, String s) {
      if (!"".equals(this.spr_u203C_ + "") && !Double.isNaN(this.spr_u201D_)) {
         String s2 = sprrcy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fg\t4\u0019w\u000ff\t");
         Object[] aobject = new Object[2];
         boolean flag = true;
         Locale locale = sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         String s3 = sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u0017;\n4\u00173\u000fnzg@sQk\f");
         Object[] aobject1 = new Object[0];
         boolean flag1 = true;
         aobject[0] = String.format(locale, s3, aobject1);
         Locale locale1 = sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         s3 = sprrcy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fFo[`Fg^:+3\u0011'\u0000?]");
         aobject1 = new Object[0];
         flag1 = true;
         aobject[1] = String.format(locale1, s3, aobject1);
         String a = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject);
         sprzmz.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, sprzmz.spr_u25A0__u250E_/* $VF was: spr■┎ */(), a);
      }
   }

   public void spr_u2030__u2591_/* $VF was: spr‰░ */(sprzmz sprzmz, String s, String s1) {
      if (sprzmz != null) {
         this.spr_u2031_ = sprzmz.spr_u258A__u253B_/* $VF was: spr▊┻ */(s, sprzmz.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s1);
         if (!"".equals(this.spr_u2031_)) {
            String[] a = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(this.spr_u2031_, ' ');
            this.spr_u203C_ = sprzmz.spr_u2158__u2590_/* $VF was: spr⅘▐ */(a[0]);
            this.spr_u201D_ = sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(a[1], sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         }
      }
   }

   public void spr_u2535__u2594_/* $VF was: spr┵▔ */(double d0) {
      this.spr_u203C_ = d0;
   }

   public sprwgz(sprzmz sprzmz, String s, String s1) {
      if (sprzmz != null) {
         this.spr_u2030__u2591_/* $VF was: spr‰░ */(sprzmz, s, s1);
      }
   }

   public void spr_u3027__u2594_/* $VF was: spr〧▔ */(double d0) {
      if (d0 < 0.0) {
         this.spr_u201D_ = 0.0;
      } else if (d0 > 1.0) {
         this.spr_u201D_ = 1.0;
      } else {
         this.spr_u201D_ = d0;
      }
   }

   public double spr_u322F__u20E0__u2593_/* $VF was: spr㈯⃠▓ */() {
      return this.spr_u201D_;
   }

   public double spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */() {
      return this.spr_u203C_;
   }

   public sprwgz() {
   }
}
