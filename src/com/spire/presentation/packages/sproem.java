package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Enumeration;

/** @deprecated */
public class sproem extends sprqqe {
   private BigInteger spr_u00A9_;
   private BigInteger spr_u2019_;
   private BigInteger spr_u00B6_;
   private BigInteger spr_u201C_;
   private BigInteger spr_u2018_;
   private BigInteger spr_u2020_;
   private BigInteger spr_u2026_;
   private BigInteger spr_u203C_;
   private int spr_u201D_;
   private sprszm spr_u2031_ = null;

   public BigInteger spr_u2542__uFE3B_/* $VF was: spr╂︻ */() {
      return this.spr_u00B6_;
   }

   public BigInteger spr_u3004__u21C7_/* $VF was: spr〄⇇ */() {
      return this.spr_u201C_;
   }

   public static sproem spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public BigInteger spr_u2157__uFE34_/* $VF was: spr⅗︴ */() {
      return this.spr_u2018_;
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201D_;
   }

   public static sproem spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sproem) {
         return (sproem)object;
      } else if (object instanceof sprszm) {
         return new sproem((sprszm)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("T:J:N#OtN6K1B \u0001=OtG5B N&Xn\u0001"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public BigInteger spr_u253D__u21C7_/* $VF was: spr┽⇇ */() {
      return this.spr_u2026_;
   }

   public sproem(
      BigInteger biginteger,
      BigInteger biginteger1,
      BigInteger biginteger2,
      BigInteger biginteger3,
      BigInteger biginteger4,
      BigInteger biginteger5,
      BigInteger biginteger6,
      BigInteger biginteger7
   ) {
      this.spr_u201D_ = 0;
      this.spr_u00B6_ = biginteger;
      this.spr_u2018_ = biginteger1;
      this.spr_u2020_ = biginteger2;
      this.spr_u2026_ = biginteger3;
      this.spr_u201C_ = biginteger4;
      this.spr_u203C_ = biginteger5;
      this.spr_u00A9_ = biginteger6;
      this.spr_u2019_ = biginteger7;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(10);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u201D_));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2157__uFE34_/* $VF was: spr⅗︴ */()));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u257C__u21C7_/* $VF was: spr╼⇇ */()));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u253D__u21C7_/* $VF was: spr┽⇇ */()));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u3004__u21C7_/* $VF was: spr〄⇇ */()));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u233E__u21C6_/* $VF was: spr⌾⇆ */()));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2339__u21C7_/* $VF was: spr⌹⇇ */()));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2154__u21C7_/* $VF was: spr⅔⇇ */()));
      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      }

      return new sprcen(sprrvm);
   }

   public sproem(sprszm sprszm) {
      Enumeration enumeration;
      int i;
      if ((i = ((sprktm)(enumeration = sprszm.spr_u2532__u222B_/* $VF was: spr┲∫ */()).nextElement()).spr_u2122__u232E_/* $VF was: spr™⌮ */()) >= 0 && i <= 1) {
         this.spr_u201D_ = i;
         this.spr_u00B6_ = ((sprktm)enumeration.nextElement()).spr_u2540_/* $VF was: spr╀ */();
         this.spr_u2018_ = ((sprktm)enumeration.nextElement()).spr_u2540_/* $VF was: spr╀ */();
         this.spr_u2020_ = ((sprktm)enumeration.nextElement()).spr_u2540_/* $VF was: spr╀ */();
         this.spr_u2026_ = ((sprktm)enumeration.nextElement()).spr_u2540_/* $VF was: spr╀ */();
         this.spr_u201C_ = ((sprktm)enumeration.nextElement()).spr_u2540_/* $VF was: spr╀ */();
         this.spr_u203C_ = ((sprktm)enumeration.nextElement()).spr_u2540_/* $VF was: spr╀ */();
         this.spr_u00A9_ = ((sprktm)enumeration.nextElement()).spr_u2540_/* $VF was: spr╀ */();
         this.spr_u2019_ = ((sprktm)enumeration.nextElement()).spr_u2540_/* $VF was: spr╀ */();
         if (enumeration.hasMoreElements()) {
            this.spr_u2031_ = (sprszm)enumeration.nextElement();
         }
      } else {
         throw new IllegalArgumentException(
            sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u0013;\u000f3A\"\u0004&\u0012=\u000e:A2\u000e&A\u00062\u0015A$\u0013=\u00175\u00151A?\u0004-")
         );
      }
   }

   public BigInteger spr_u2154__u21C7_/* $VF was: spr⅔⇇ */() {
      return this.spr_u2019_;
   }

   public BigInteger spr_u233E__u21C6_/* $VF was: spr⌾⇆ */() {
      return this.spr_u203C_;
   }

   public BigInteger spr_u2339__u21C7_/* $VF was: spr⌹⇇ */() {
      return this.spr_u00A9_;
   }

   public BigInteger spr_u257C__u21C7_/* $VF was: spr╼⇇ */() {
      return this.spr_u2020_;
   }
}
