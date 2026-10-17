package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Enumeration;

public class sprore extends sprkra {
   public sprooe spr_u2018_;
   public sprooe spr_u2020_;
   public sprooe spr_u2026_;
   public sprooe spr_u203C_;
   public sprooe spr_u201D_;
   public sprooe spr_u2031_;

   public sprore(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3, int i, BigInteger biginteger4) {
      this.spr_u2018_ = new sprooe(biginteger);
      this.spr_u2026_ = new sprooe(biginteger1);
      this.spr_u2031_ = new sprooe(biginteger2);
      this.spr_u201D_ = new sprooe(biginteger3);
      this.spr_u203C_ = new sprooe(i);
      this.spr_u2020_ = new sprooe(biginteger4);
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u201D_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public static sprore spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public BigInteger spr_u2026__u00A9_/* $VF was: spr…© */() {
      return this.spr_u2018_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public static sprore spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprore) {
         return (sprore)object;
      } else if (object instanceof sprbne) {
         return new sprore((sprbne)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprfma.spr_u2156__u201C_/* $VF was: spr⅖“ */("t!K.Q&Yoz\u0000n\u001b\u000e{\f\u007fm.O.P*I*Ou\u001d"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u2031_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public sprore(sprbne sprbne) {
      Enumeration enumeration;
      this.spr_u2018_ = (sprooe)(enumeration = sprbne.spr_u2532__u222B_/* $VF was: spr┲∫ */()).nextElement();
      this.spr_u2026_ = (sprooe)enumeration.nextElement();
      this.spr_u2031_ = (sprooe)enumeration.nextElement();
      this.spr_u201D_ = (sprooe)enumeration.nextElement();
      this.spr_u203C_ = (sprooe)enumeration.nextElement();
      this.spr_u2020_ = (sprooe)enumeration.nextElement();
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2018_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2026_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2020_);
      return new sprpse(sprlre);
   }
}
