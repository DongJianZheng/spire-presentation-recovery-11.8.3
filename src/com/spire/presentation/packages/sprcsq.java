package com.spire.presentation.packages;

public abstract class sprcsq extends sprmuq {
   private sprwoq spr_u2031_;

   public sprwoq spr_u2531__u00AC_/* $VF was: spr┱¬ */() {
      return this.spr_u2031_;
   }

   public sprcsq(sprwoq sprwoq, sprcsq sprcsq) {
      super(sprcsq, sprwoq.spr_u250F__u250E_/* $VF was: spr┏┎ */());
      this.spr_u2031_ = sprwoq;
      if (sprwoq.spr_u250F__u250E_/* $VF was: spr┏┎ */() == null) {
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = this.getClass().getName();
         throw new sprpjq(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */("The parser {0} parsing content is empty", aobject));
      }
   }

   @Override
   public void spr_u258C__u252F_/* $VF was: spr▌┯ */(int i, int[] aint) {
      try {
         super.spr_u258C__u252F_/* $VF was: spr▌┯ */(i, aint);
      } catch (Exception exception) {
         Object[] aobject = new Object[1];
         boolean flag = true;
         boolean flag1 = false;
         aobject[0] = this.getClass().getName() + new sprooq().spr_u06E9__u252D_/* $VF was: spr۩┭ */(this);
         throw new sprpjq(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */("Error parsing {0}", aobject), exception);
      }
   }
}
