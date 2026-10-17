package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Enumeration;

public class sprtrm extends sprqqe {
   public int spr_u2026_;
   public sprktm spr_u203C_;
   public sprktm spr_u201D_;
   public sprktm spr_u2031_;

   public int spr_u251B__u2022_/* $VF was: spr┛• */() {
      return this.spr_u2026_;
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u201D_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public static sprtrm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u203C_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public sprtrm(int i, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      this.spr_u2026_ = i;
      this.spr_u203C_ = new sprktm(biginteger);
      this.spr_u201D_ = new sprktm(biginteger1);
      this.spr_u2031_ = new sprktm(biginteger2);
   }

   public BigInteger spr_u2026__u00A9_/* $VF was: spr…© */() {
      return this.spr_u2031_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   /** @deprecated */
   public int spr_u2525__u222B_/* $VF was: spr┥∫ */() {
      return this.spr_u2026_;
   }

   public sprtrm(sprszm sprszm) {
      Enumeration enumeration;
      this.spr_u2026_ = ((sprktm)(enumeration = sprszm.spr_u2532__u222B_/* $VF was: spr┲∫ */()).nextElement()).spr_u2122__u232E_/* $VF was: spr™⌮ */();
      this.spr_u203C_ = (sprktm)enumeration.nextElement();
      this.spr_u201D_ = (sprktm)enumeration.nextElement();
      this.spr_u2031_ = (sprktm)enumeration.nextElement();
   }

   public static sprtrm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprtrm) {
         return (sprtrm)object;
      } else if (object instanceof sprszm) {
         return new sprtrm((sprszm)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0012[\u001dA\u0015I\\j3~(\u001eH\u001cL}\u001d_\u001d@\u0019Y\u0019_F\r"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(4);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2026_));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      return new sprcen(sprrvm);
   }
}
