package com.spire.presentation.packages;

public abstract class spryof {
   private final int spr_u2026_;
   private final int spr_u203C_;
   private final long spr_u201D_;
   private final int spr_u2031_;

   public spryof(spriqf spriqf) {
      this.spr_u203C_ = spriqf.spr_u251B__u222F_/* $VF was: spr┛∯ */(spriqf);
      this.spr_u201D_ = spriqf.spr_u2557__u222F_/* $VF was: spr╗∯ */(spriqf);
      this.spr_u2031_ = spriqf.spr_u233B__u222F_/* $VF was: spr⌻∯ */(spriqf);
      this.spr_u2026_ = spriqf.spr_u252B__u222F_/* $VF was: spr┫∯ */(spriqf);
   }

   public final long spr_u25D0__u222E_/* $VF was: spr◐∮ */() {
      return this.spr_u201D_;
   }

   public final int spr_u2592__u222F_/* $VF was: spr▒∯ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      byte[] abyte1 = new byte[32];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u203C_, abyte, 0);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u201D_, abyte, 4);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2031_, abyte, 12);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2026_, abyte, 28);
      return abyte;
   }

   public final int spr_u258C__u222F_/* $VF was: spr▌∯ */() {
      return this.spr_u2026_;
   }

   public final int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2031_;
   }
}
