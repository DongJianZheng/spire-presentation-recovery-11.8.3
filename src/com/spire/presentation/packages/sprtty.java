package com.spire.presentation.packages;

public class sprtty extends sprtwr {
   public static final int spr_u201D_ = 4071;

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u201C_.length;
   }

   public sprtty() {
      this.spr_u2026_ = 4071;
   }

   public byte[] spr_u250D__u2587_/* $VF was: spr┍▇ */() {
      return this.spr_u201C_;
   }

   public sprtty(Object object, int i, int j, int k, byte[] abyte) {
      this.spr_u2026_ = i;
      this.spr_u2019_ = object;
      this.spr_u2031_ = k;
      byte[] abyte1 = new byte[k];
      boolean flag = true;
      this.spr_u201C_ = abyte1;
      System.arraycopy(abyte, j, this.spr_u201C_, 0, k);
      this.spr_u00AC__u2544_/* $VF was: spr¬╄ */(abyte, j, k);
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      System.arraycopy(this.spr_u201C_, 0, abyte, i, this.spr_u201C_.length);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4071;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
   }
}
