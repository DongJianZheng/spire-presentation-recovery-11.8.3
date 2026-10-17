package com.spire.presentation.packages;

public class sprkny extends sprtwr {
   private byte[] spr_u203C_;
   public static final int spr_u201D_ = 2023;

   public sprkny() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 2023;
      byte[] abyte = new byte[0];
      boolean flag = true;
      this.spr_u203C_ = abyte;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      byte[] abyte1 = new byte[j];
      boolean flag = true;
      this.spr_u203C_ = abyte1;
      System.arraycopy(abyte, i, this.spr_u203C_, 0, j);
   }

   public sprkny(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u203C_.length;
   }

   public byte[] spr_u2522__u2590_/* $VF was: spr┢▐ */() {
      return this.spr_u203C_;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 2023;
   }

   public void spr_u2531__u258F_/* $VF was: spr┱▏ */(byte[] abyte) {
      this.spr_u203C_ = abyte;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      System.arraycopy(this.spr_u203C_, 0, abyte, i, this.spr_u203C_.length);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }
}
