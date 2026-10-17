package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Enumeration;

/** @deprecated */
public class sprzae extends sprkra {
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()));
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u2157__uFE34_/* $VF was: spr⅗︴ */()));
      return new sprpse(sprlre);
   }

   public static sprzae spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprzae) {
         return (sprzae)object;
      } else if (object instanceof sprbne) {
         return new sprzae((sprbne)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprjze.spr_u2156__u201C_/* $VF was: spr⅖“ */("0M\u000fB\u0015J\u001d\u0003+p8s\fA\u0015J\u001ah\u001cZ*W\u000bV\u001aW\fQ\u001c\u0019Y"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public sprzae(BigInteger biginteger, BigInteger biginteger1) {
      this.spr_u2031_ = biginteger;
      this.spr_u201D_ = biginteger1;
   }

   public BigInteger spr_u2542__uFE3B_/* $VF was: spr╂︻ */() {
      return this.spr_u2031_;
   }

   public sprzae(sprbne sprbne) {
      if (sprbne.spr_u2339_/* $VF was: spr⌹ */() != 2) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprizd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\\3\u001d$X&H2S4XwN>G2\u0007w"))
               .append(sprbne.spr_u2339_/* $VF was: spr⌹ */())
               .toString()
         );
      }

      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = sprbne.spr_u2532__u222B_/* $VF was: spr┲∫ */();
      this.spr_u2031_ = sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement()).spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
      this.spr_u201D_ = sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration1.nextElement()).spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public static sprzae spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public BigInteger spr_u2157__uFE34_/* $VF was: spr⅗︴ */() {
      return this.spr_u201D_;
   }
}
