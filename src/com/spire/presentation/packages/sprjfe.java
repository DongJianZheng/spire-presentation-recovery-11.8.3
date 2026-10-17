package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Enumeration;

/** @deprecated */
public class sprjfe extends sprkra {
   private BigInteger spr_u00A9_;
   private BigInteger spr_u2019_;
   private BigInteger spr_u00B6_;
   private BigInteger spr_u201C_;
   private int spr_u2018_;
   private BigInteger spr_u2020_;
   private BigInteger spr_u2026_;
   private sprbne spr_u203C_ = null;
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   public BigInteger spr_u3004__u21C7_/* $VF was: spr〄⇇ */() {
      return this.spr_u2026_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u2018_));
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()));
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u2157__uFE34_/* $VF was: spr⅗︴ */()));
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u257C__u21C7_/* $VF was: spr╼⇇ */()));
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u253D__u21C7_/* $VF was: spr┽⇇ */()));
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u3004__u21C7_/* $VF was: spr〄⇇ */()));
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u233E__u21C6_/* $VF was: spr⌾⇆ */()));
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u2339__u21C7_/* $VF was: spr⌹⇇ */()));
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u2154__u21C7_/* $VF was: spr⅔⇇ */()));
      if (this.spr_u203C_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      }

      return new sprpse(sprlre);
   }

   public BigInteger spr_u2542__uFE3B_/* $VF was: spr╂︻ */() {
      return this.spr_u201C_;
   }

   public BigInteger spr_u257C__u21C7_/* $VF was: spr╼⇇ */() {
      return this.spr_u2019_;
   }

   public sprjfe(sprbne sprbne) {
      Enumeration enumeration;
      BigInteger biginteger;
      if ((biginteger = ((sprooe)(enumeration = sprbne.spr_u2532__u222B_/* $VF was: spr┲∫ */()).nextElement()).spr_u2540_/* $VF was: spr╀ */()).intValue() != 0
         && biginteger.intValue() != 1) {
         throw new IllegalArgumentException(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("^JFVN\u0018_][K@WG\u0018OW[\u0018{kh\u0018YJ@NHLL\u0018B]P"));
      }

      this.spr_u2018_ = biginteger.intValue();
      this.spr_u201C_ = ((sprooe)enumeration.nextElement()).spr_u2540_/* $VF was: spr╀ */();
      this.spr_u2031_ = ((sprooe)enumeration.nextElement()).spr_u2540_/* $VF was: spr╀ */();
      this.spr_u2019_ = ((sprooe)enumeration.nextElement()).spr_u2540_/* $VF was: spr╀ */();
      this.spr_u00B6_ = ((sprooe)enumeration.nextElement()).spr_u2540_/* $VF was: spr╀ */();
      this.spr_u2026_ = ((sprooe)enumeration.nextElement()).spr_u2540_/* $VF was: spr╀ */();
      this.spr_u00A9_ = ((sprooe)enumeration.nextElement()).spr_u2540_/* $VF was: spr╀ */();
      this.spr_u2020_ = ((sprooe)enumeration.nextElement()).spr_u2540_/* $VF was: spr╀ */();
      this.spr_u201D_ = ((sprooe)enumeration.nextElement()).spr_u2540_/* $VF was: spr╀ */();
      if (enumeration.hasMoreElements()) {
         this.spr_u203C_ = (sprbne)enumeration.nextElement();
      }
   }

   public static sprjfe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprjfe) {
         return (sprjfe)object;
      } else if (object instanceof sprbne) {
         return new sprjfe((sprbne)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("fwxw|n}9|{y|pm3p}9uxpm|kj#3")).append(object.getClass().getName()).toString()
         );
      }
   }

   public BigInteger spr_u2154__u21C7_/* $VF was: spr⅔⇇ */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u253D__u21C7_/* $VF was: spr┽⇇ */() {
      return this.spr_u00B6_;
   }

   public sprjfe(
      BigInteger biginteger,
      BigInteger biginteger1,
      BigInteger biginteger2,
      BigInteger biginteger3,
      BigInteger biginteger4,
      BigInteger biginteger5,
      BigInteger biginteger6,
      BigInteger biginteger7
   ) {
      this.spr_u2018_ = 0;
      this.spr_u201C_ = biginteger;
      this.spr_u2031_ = biginteger1;
      this.spr_u2019_ = biginteger2;
      this.spr_u00B6_ = biginteger3;
      this.spr_u2026_ = biginteger4;
      this.spr_u00A9_ = biginteger5;
      this.spr_u2020_ = biginteger6;
      this.spr_u201D_ = biginteger7;
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2018_;
   }

   public BigInteger spr_u233E__u21C6_/* $VF was: spr⌾⇆ */() {
      return this.spr_u00A9_;
   }

   public BigInteger spr_u2157__uFE34_/* $VF was: spr⅗︴ */() {
      return this.spr_u2031_;
   }

   public static sprjfe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public BigInteger spr_u2339__u21C7_/* $VF was: spr⌹⇇ */() {
      return this.spr_u2020_;
   }
}
