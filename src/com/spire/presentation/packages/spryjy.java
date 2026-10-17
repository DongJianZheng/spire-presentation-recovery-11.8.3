package com.spire.presentation.packages;

public class spryjy extends sprtwr {
   public spryjy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      if (this.spr_u201C_ != null) {
         System.arraycopy(this.spr_u201C_, 0, abyte, 0 + i, this.spr_u201C_.length);
      }

      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u201C_ == null ? 0 : this.spr_u201C_.length;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2031_ = j;
      byte[] abyte1 = new byte[j];
      boolean flag = true;
      this.spr_u201C_ = abyte1;
      System.arraycopy(abyte, i, this.spr_u201C_, 0, j);
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return this.spr_u2026_;
   }
}
