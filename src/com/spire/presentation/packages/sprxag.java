package com.spire.presentation.packages;

public class sprxag {
   private final byte[] spr_u2026_;
   private final int spr_u203C_;
   private final byte[] spr_u201D_;
   private final sprsuf spr_u2031_;

   public byte[] spr_u215E__uFE34_/* $VF was: spr⅞︴ */() {
      return this.spr_u2026_;
   }

   public int spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u203C_;
   }

   public sprnuf spr_u2581__u2243_/* $VF was: spr▁≃ */() {
      sprnuf sprnuf = new sprnuf(this.spr_u201D_, this.spr_u2026_, sprieg.spr_u2121__u224B_/* $VF was: spr℡≋ */(this.spr_u2031_));
      sprnuf.spr_u2247__u224B_/* $VF was: spr≇≋ */(this.spr_u203C_);
      return sprnuf;
   }

   public byte[] spr_u2120__u2243_/* $VF was: spr℠≃ */() {
      return this.spr_u201D_;
   }

   public sprsuf spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */() {
      return this.spr_u2031_;
   }

   public sprxag(sprsuf sprsuf, byte[] abyte, int i, byte[] abyte1) {
      this.spr_u2031_ = sprsuf;
      this.spr_u201D_ = abyte;
      this.spr_u203C_ = i;
      this.spr_u2026_ = abyte1;
   }

   public sprvcg spr_u233A__u224B_/* $VF was: spr⌺≋ */(sprgzf sprgzf, byte[][] abyte) {
      byte[] abyte2 = new byte[this.spr_u2031_.spr_u2444__u00AC_/* $VF was: spr⑄¬ */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      sprnuf sprnuf = this.spr_u2581__u2243_/* $VF was: spr▁≃ */();
      sprnuf.spr_u2582__u224B_/* $VF was: spr▂≋ */(-3);
      sprnuf.spr_u2539__u224B_/* $VF was: spr┹≋ */(abyte1, false);
      sprgf sprgf = sprieg.spr_u2121__u224B_/* $VF was: spr℡≋ */(this.spr_u2031_);
      sprpag.spr_u2586__u224B_/* $VF was: spr▆≋ */(this.spr_u2120__u2243_/* $VF was: spr℠≃ */(), sprgf);
      sprpag.spr_u2120__u224B_/* $VF was: spr℠≋ */(this.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprgf);
      sprpag.spr_u2551__u224B_/* $VF was: spr║≋ */((short)-32383, sprgf);
      sprpag.spr_u2586__u224B_/* $VF was: spr▆≋ */(abyte1, sprgf);
      return new sprvcg(this, sprgzf, sprgf, abyte1, abyte);
   }
}
