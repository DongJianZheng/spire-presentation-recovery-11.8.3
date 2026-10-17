package com.spire.presentation.packages;

public final class sprdjf extends spryof {
   private sprdjf(sprhnf value) {
      super(value);
      this.spr_u203C_ = sprhnf.spr_u222F__u222F_(value);
      this.spr_u201D_ = sprhnf.spr_u2591__u222F_(value);
      this.spr_u2031_ = sprhnf.spr_u25D1__u222F_(value);
   }

   public sprdjf(sprhnf value, sprnmf ignored) { this(value); }


   private static final int spr_u2026_ = 1;
   private final int spr_u203C_;
   private final int spr_u201D_;
   private final int spr_u2031_;

   @Override
   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      byte[] abyte = super.spr_u21C7_/* $VF was: spr⇇ */();
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u203C_, abyte, 16);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u201D_, abyte, 20);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2031_, abyte, 24);
      return abyte;
   }

   public int spr_u2327__u222F_/* $VF was: spr⌧∯ */() {
      return this.spr_u2031_;
   }

   public int spr_u258F__u222F_/* $VF was: spr▏∯ */() {
      return this.spr_u201D_;
   }

   public int spr_u222D__u2242_/* $VF was: spr∭≂ */() {
      return this.spr_u203C_;
   }
}
