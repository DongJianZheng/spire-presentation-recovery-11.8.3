package com.spire.presentation.packages;

public class sprrhm extends sprqqe {
   public static final sprlem spr_u00AE_ = sprwr.spr_u2503_;
   public static final sprlem spr_u00A9_ = new sprlem("1.3.14.3.2.7");
   public static final sprlem spr_u2019_ = sprdl.spr_u3020_;
   public static final sprlem spr_u00B6_ = sprdl.spr_u251F_;
   public static final sprlem spr_u201C_ = sprwr.spr_u232D_;
   private sprco spr_u2018_;
   private sprlem spr_u2020_;
   public static final sprlem spr_u2026_ = sprdl.spr_uFE3C_;
   public static final sprlem spr_u203C_ = sprwr.spr_uFE3C_;
   public static final sprlem spr_u201D_ = sprdl.spr_u252F_;
   public static final sprlem spr_u2031_ = sprdl.spr_u251D_;

   public sprlem spr_u2553__u21C7_/* $VF was: spr╓⇇ */() {
      return this.spr_u2020_;
   }

   public static sprrhm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprrhm) {
         return (sprrhm)object;
      } else if (object instanceof sprszm) {
         return new sprrhm((sprszm)object);
      } else {
         throw new IllegalArgumentException(sprauq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004u;z!r);\u001eV\u0004V\bX,k,y$w$o4"));
      }
   }

   public sprrhm(sprszm sprszm) {
      this.spr_u2020_ = (sprlem)sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0);
      if (sprszm.spr_u2339_/* $VF was: spr⌹ */() > 1) {
         this.spr_u2018_ = (sprxgf)sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1);
      }
   }

   public sprco spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2018_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2020_);
      if (this.spr_u2018_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2018_);
      }

      return new sprcen(sprrvm);
   }

   public sprrhm(sprlem sprlem, sprco sprco) {
      this.spr_u2020_ = sprlem;
      this.spr_u2018_ = sprco;
   }
}
