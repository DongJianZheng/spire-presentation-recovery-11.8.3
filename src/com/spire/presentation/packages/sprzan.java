package com.spire.presentation.packages;

@sprtea
public class sprzan extends sprdzm implements sprer {
   private sprthn spr_u2031_;

   public sprzan(
      sprrw sprrw,
      String s,
      byte[] abyte,
      int i,
      double d0,
      spralq spralq,
      double d1,
      int j,
      double d2,
      double d3,
      sprvp sprvp,
      boolean k,
      boolean l,
      sprigp sprigp,
      boolean i1
   ) {
      super(sprrw, s, abyte, i, d0, spralq, d1, j, d3, sprvp, (boolean)k, (boolean)l, sprigp);
      if (!l) {
         if (sprrw == null) {
            throw new NullPointerException("layer");
         }

         if (abyte == null) {
            throw new NullPointerException(sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("4u\"i%"));
         }

         sprtz sprtz;
         if ((sprtz = (sprtz)sprrw.spr_u2554__u2013_/* $VF was: spr╔– */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */()).spr_u3004__u2013_/* $VF was: spr〄– */() < 0.0) {
            sprtz.spr_u2506__u00AC_/* $VF was: spr┆¬ */(Math.abs(sprtz.spr_u3004__u2013_/* $VF was: spr〄– */()));
         }

         float f;
         boolean flag = (f = this.spr_u2242__u2506_/* $VF was: spr≂┆ */(sprrw)) < 0.0F;
         if (flag) {
            f = Math.abs(f);
         }
      }
   }

   @sprtea
   public static void spr_u2122__u2506_/* $VF was: spr™┆ */() {
   }

   @Override
   public String toString() {
      String s = sprvnd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "9I\u0018T\u0004ZP\u001dHFZ@H\u0006Ji\u000fE\u001ej\u0003Y\u001eUP\u001d\u0011\f\u0017\u0006Ji\u000fE\u001eu\u000fT\rU\u001e\u0007JFX@Q\u001d\u0005[\fN\u000fI2\u0007\u0011\u000e\u0017\u0006JR\f[\u0019X\u001edPF^@"
      );
      Object[] aobject = new Object[5];
      boolean flag = true;
      aobject[0] = this.spr_u2327_/* $VF was: spr⌧ */();
      aobject[1] = this.spr_u322D__u20DF__u2013_/* $VF was: spr㈭⃟– */();
      aobject[2] = this.spr_u232E__u2013_/* $VF was: spr⌮– */();
      aobject[3] = this.spr_u224C__u2013_/* $VF was: spr≌– */().spr_u253C__u00A9_/* $VF was: spr┼© */();
      aobject[4] = this.spr_u224C__u2013_/* $VF was: spr≌– */().spr_u222B__u00A9_/* $VF was: spr∫© */();
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   @Override
   public Object spr_u21A0__u00AC_/* $VF was: spr↠¬ */() {
      return this.spr_u2031_;
   }

   private float spr_u2242__u2506_(com.spire.presentation.packages.sprrw arg0) {
      com.spire.presentation.packages.sprtz recoveredValue0 = ((com.spire.presentation.packages.sprrw)(arg0)).spr_u2554__u2013_();
      double recoveredValue1 = ((com.spire.presentation.packages.sprtz)(recoveredValue0)).spr_u3004__u2013_();
      float recoveredValue2 = (float)(recoveredValue1);
      return (float)(recoveredValue2);
   }
}
