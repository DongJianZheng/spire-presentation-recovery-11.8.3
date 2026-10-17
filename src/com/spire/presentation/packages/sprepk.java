package com.spire.presentation.packages;

public final class sprepk {
   private final sprddm spr_u2020_;
   private sprnvm spr_u2026_;
   private final sproug spr_u203C_;
   private sprnvm spr_u201D_;
   private final sproug spr_u2031_;

   public sprepk spr_u2579__u2446_/* $VF was: spr╹⑆ */(byte[] abyte) {
      this.spr_u201D_ = new sprycn(false, 1, sprqnk.spr_u215E__u2444_/* $VF was: spr⅞⑄ */(abyte));
      return this;
   }

   public sprepk spr_u2476__u222F_/* $VF was: spr⑶∯ */(byte[] abyte) {
      this.spr_u2026_ = new sprycn(false, 0, sprqnk.spr_u215E__u2444_/* $VF was: spr⅞⑄ */(abyte));
      return this;
   }

   public sprepk(sprddm sprddm, byte[] abyte, byte[] abyte1) {
      this.spr_u2020_ = sprddm;
      this.spr_u203C_ = sprqnk.spr_u215E__u2444_/* $VF was: spr⅞⑄ */(abyte);
      this.spr_u2031_ = sprqnk.spr_u215E__u2444_/* $VF was: spr⅞⑄ */(abyte1);
   }

   public spramk spr_u2535__u2013_/* $VF was: spr┵– */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local28_14 = sprrvmx = new sprrvm();
      sprrvmx__local28_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2020_);
      sprrvmx__local28_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      sprrvmx__local28_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      if (this.spr_u2026_ != null) {
         sprrvmx__local28_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2026_);
      }

      if (this.spr_u201D_ != null) {
         sprrvmx__local28_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      }

      return new spramk(new sprcen(sprrvmx__local28_14), null);
   }
}
