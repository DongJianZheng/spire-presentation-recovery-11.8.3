package com.spire.presentation.packages;

public class sprssea {
   private float[] spr_u2031_;

   public sprssea(float[] afloat) {
      if (afloat.length != 12 && afloat.length != 9) {
         throw new sprquha(sprxyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("}BDQY[\u0010@QM\u0010KQUU\u0003\u0001\u0011\u0010LB\u0003\t\u0003UOUNUMDP\u0010L^OI"));
      }

      this.spr_u2031_ = afloat;
   }

   public void spr_u25A9__u00AE__uFEFF__u2014_/* $VF was: spr▩®﻿— */(float[] afloat) {
      float f = sprzeea.spr_u2547__u00AE__uFEFF__u2014_/* $VF was: spr╇®﻿— */(afloat[0]);
      float f1 = sprzeea.spr_u2547__u00AE__uFEFF__u2014_/* $VF was: spr╇®﻿— */(afloat[1]);
      float f2 = sprzeea.spr_u2547__u00AE__uFEFF__u2014_/* $VF was: spr╇®﻿— */(afloat[2]);
      float f3 = this.spr_u2031_[0] * f + this.spr_u2031_[1] * f1 + this.spr_u2031_[2] * f2;
      float f4 = this.spr_u2031_[3] * f + this.spr_u2031_[4] * f1 + this.spr_u2031_[5] * f2;
      float f5 = this.spr_u2031_[6] * f + this.spr_u2031_[7] * f1 + this.spr_u2031_[8] * f2;
      if (this.spr_u2031_.length == 12) {
         f3 += this.spr_u2031_[9];
         f4 += this.spr_u2031_[10];
         f5 += this.spr_u2031_[11];
      }

      afloat[0] = sprzeea.spr_u2547__u00AE__uFEFF__u2014_/* $VF was: spr╇®﻿— */(f3);
      afloat[1] = sprzeea.spr_u2547__u00AE__uFEFF__u2014_/* $VF was: spr╇®﻿— */(f4);
      afloat[2] = sprzeea.spr_u2547__u00AE__uFEFF__u2014_/* $VF was: spr╇®﻿— */(f5);
   }
}
