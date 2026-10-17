package com.spire.presentation.packages;

public class sprgvy extends sprtwr {
   public sprqjy spr_u203C_;
   public static final int spr_u201D_ = 4002;

   public sprgvy(Object object, int i, int j, int k, byte[] abyte, sprqjy sprqjy) {
      this.spr_u2026_ = i;
      this.spr_u203C_ = sprqjy;
      this.spr_u2019_ = object;
      this.spr_u00AC__u2544_/* $VF was: spr¬╄ */(abyte, j, k);
   }

   public sprgvy() {
      this.spr_u2026_ = 4002;
   }

   public sprgvy(sprqjy sprqjy) {
      this.spr_u2026_ = 4002;
      this.spr_u2031_ = 0;
      byte[] abyte = new byte[0];
      boolean flag = true;
      this.spr_u201C_ = abyte;
      this.spr_u203C_ = sprqjy;
      this.spr_u2019_ = sprqjy.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2019_;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      System.arraycopy(this.spr_u201C_, 0, abyte, i, this.spr_u201C_.length);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4002;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u201C_.length;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2031_ = j;
      byte[] abyte1 = new byte[j];
      boolean flag = true;
      this.spr_u201C_ = abyte1;
      System.arraycopy(abyte, i, this.spr_u201C_, 0, j);
   }
}
