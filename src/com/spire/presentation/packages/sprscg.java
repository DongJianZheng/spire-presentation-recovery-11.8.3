package com.spire.presentation.packages;

public class sprscg extends sprxzf {
   private final sprzfl spr_u203C_;
   private final sprud spr_u201D_ = new sprnil(128);
   private final sprzfl spr_u2031_ = new sprzfl(256);

   @Override
   public void spr_u2532__u2243_/* $VF was: spr┲≃ */(byte[] abyte, byte[] abyte1, int i, int j) {
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, i);
      this.spr_u201D_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, 0, j);
   }

   @Override
   public void spr_u2476__u2243_/* $VF was: spr⑶≃ */(byte[] abyte, byte[] abyte1) {
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
   }

   @Override
   public void spr_u2122__u2243_/* $VF was: spr™≃ */(byte[] abyte, byte[] abyte1, int i) {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
   }

   public sprscg() {
      this.spr_u203C_ = new sprzfl(512);
   }
}
