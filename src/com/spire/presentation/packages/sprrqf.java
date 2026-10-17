package com.spire.presentation.packages;

public final class sprrqf extends spryof {
   private sprrqf(sprtsf value) {
      super(value);
      this.spr_u2031_ = sprtsf.spr_u2546__u222F_(value);
      this.spr_u203C_ = sprtsf.spr_u233B__u222F_(value);
      this.spr_u2026_ = sprtsf.spr_u252B__u222F_(value);
   }

   public sprrqf(sprtsf value, sprklf ignored) { this(value); }


   private final int spr_u2026_;
   private final int spr_u203C_;
   private static final int spr_u201D_ = 0;
   private final int spr_u2031_;

   public int spr_u253C__u222F_/* $VF was: spr┼∯ */() {
      return this.spr_u203C_;
   }

   @Override
   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      byte[] abyte = super.spr_u21C7_/* $VF was: spr⇇ */();
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2031_, abyte, 16);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u203C_, abyte, 20);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2026_, abyte, 24);
      return abyte;
   }

   public int spr_u2022__u222F_/* $VF was: spr•∯ */() {
      return this.spr_u2031_;
   }

   public int spr_u2242__u222F_/* $VF was: spr≂∯ */() {
      return this.spr_u2026_;
   }
}
