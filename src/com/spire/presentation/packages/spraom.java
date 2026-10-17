package com.spire.presentation.packages;

public class spraom extends sprqqe {
   private final byte[] spr_u203C_;
   private final sprddm spr_u201D_;
   private final int spr_u2031_;

   public spraom(sprddm sprddm, int i, byte[] abyte) {
      this.spr_u201D_ = sprddm;
      this.spr_u2031_ = i;
      this.spr_u203C_ = abyte;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local17_14 = sprrvmx = new sprrvm();
      sprrvmx__local17_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvmx__local17_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2031_));
      if (this.spr_u203C_ != null) {
         sprrvmx__local17_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 0, new sprfvg(this.spr_u203C_)));
      }

      return new sprcen(sprrvmx__local17_14);
   }

   public spraom(sprddm sprddm, int i) {
      this(sprddm, i, null);
   }
}
