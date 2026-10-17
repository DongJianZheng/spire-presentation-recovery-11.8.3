package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Enumeration;

public class sprrom extends sprqqe {
   public sprktm spr_u2018_;
   public sprktm spr_u2020_;
   public sprktm spr_u2026_;
   public sprktm spr_u203C_;
   public sprktm spr_u201D_;
   public sprktm spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(6);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2018_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2020_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2026_);
      return new sprcen(sprrvm);
   }

   public sprrom(sprszm sprszm) {
      Enumeration enumeration;
      this.spr_u203C_ = (sprktm)(enumeration = sprszm.spr_u2532__u222B_/* $VF was: spr┲∫ */()).nextElement();
      this.spr_u201D_ = (sprktm)enumeration.nextElement();
      this.spr_u2018_ = (sprktm)enumeration.nextElement();
      this.spr_u2020_ = (sprktm)enumeration.nextElement();
      this.spr_u2031_ = (sprktm)enumeration.nextElement();
      this.spr_u2026_ = (sprktm)enumeration.nextElement();
   }

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u2018_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public static sprrom spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u2020_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public BigInteger spr_u2026__u00A9_/* $VF was: spr…© */() {
      return this.spr_u203C_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public sprrom(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3, int i, BigInteger biginteger4) {
      this.spr_u203C_ = new sprktm(biginteger);
      this.spr_u201D_ = new sprktm(biginteger1);
      this.spr_u2018_ = new sprktm(biginteger2);
      this.spr_u2020_ = new sprktm(biginteger3);
      this.spr_u2031_ = new sprktm(i);
      this.spr_u2026_ = new sprktm(biginteger4);
   }

   public static sprrom spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprrom) {
         return (sprrom)object;
      } else if (object instanceof sprszm) {
         return new sprrom((sprszm)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprcno.spr_u2156__u201C_/* $VF was: spr⅖“ */("w;H4R<Zuy\u001am\u0001\ra\u000fen4L4S0J0Lo\u001e"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }
}
