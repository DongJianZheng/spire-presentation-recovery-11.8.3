package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Enumeration;

/** @deprecated */
public class sprejm extends sprqqe {
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   public static sprejm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public BigInteger spr_u2542__uFE3B_/* $VF was: spr╂︻ */() {
      return this.spr_u201D_;
   }

   public static sprejm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprejm) {
         return (sprejm)object;
      } else if (object instanceof sprszm) {
         return new sprejm((sprszm)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprudz.spr_u2156__u201C_/* $VF was: spr⅖“ */("DI{FaNi\u0007_TlwxEaNnlh^^S\u007fRnSxUh\u001d-"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public sprejm(sprszm sprszm) {
      if (sprszm.spr_u2339_/* $VF was: spr⌹ */() != 2) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("~ XaO$M4Y/_$\u001c2U;Y{\u001c"))
               .append(sprszm.spr_u2339_/* $VF was: spr⌹ */())
               .toString()
         );
      }

      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = sprszm.spr_u2532__u222B_/* $VF was: spr┲∫ */();
      this.spr_u201D_ = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement()).spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
      this.spr_u2031_ = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration1.nextElement()).spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public sprejm(BigInteger biginteger, BigInteger biginteger1) {
      this.spr_u201D_ = biginteger;
      this.spr_u2031_ = biginteger1;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2157__uFE34_/* $VF was: spr⅗︴ */()));
      return new sprcen(sprrvm);
   }

   public BigInteger spr_u2157__uFE34_/* $VF was: spr⅗︴ */() {
      return this.spr_u2031_;
   }
}
