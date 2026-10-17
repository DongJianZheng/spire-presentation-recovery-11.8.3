package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Enumeration;

public class sprjle extends sprkra {
   public int spr_u2026_;
   public sprooe spr_u203C_;
   public sprooe spr_u201D_;
   public sprooe spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u2026_));
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   public sprjle(int i, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      this.spr_u2026_ = i;
      this.spr_u201D_ = new sprooe(biginteger);
      this.spr_u203C_ = new sprooe(biginteger1);
      this.spr_u2031_ = new sprooe(biginteger2);
   }

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u201D_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public BigInteger spr_u2026__u00A9_/* $VF was: spr…© */() {
      return this.spr_u2031_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public static sprjle spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u203C_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public sprjle(sprbne sprbne) {
      Enumeration enumeration;
      this.spr_u2026_ = ((sprooe)(enumeration = sprbne.spr_u2532__u222B_/* $VF was: spr┲∫ */()).nextElement()).spr_u2540_/* $VF was: spr╀ */().intValue();
      this.spr_u201D_ = (sprooe)enumeration.nextElement();
      this.spr_u203C_ = (sprooe)enumeration.nextElement();
      this.spr_u2031_ = (sprooe)enumeration.nextElement();
   }

   public int spr_u251B__u2022_/* $VF was: spr┛• */() {
      return this.spr_u2026_;
   }

   /** @deprecated */
   public int spr_u2525__u222B_/* $VF was: spr┥∫ */() {
      return this.spr_u2026_;
   }

   public static sprjle spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprjle) {
         return (sprjle)object;
      } else if (object instanceof sprbne) {
         return new sprjle((sprbne)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprfwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("GExJbBj\u000bId]\u007f=\u001f?\u001b^J|JcNzN|\u0011."))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }
}
