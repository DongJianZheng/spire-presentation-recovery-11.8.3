package com.spire.presentation.packages;

public class spriwf extends sprlag {
   private final sprzfl spr_u2026_;
   private final sprnil spr_u203C_;
   private final sprzfl spr_u201D_;
   private final sprnil spr_u2031_ = new sprnil(128);

   @Override
   public void spr_u2122__u2247_/* $VF was: spr™≇ */(byte[] abyte, byte[] abyte1, byte i) {
      byte[] abyte3 = new byte[abyte1.length + 1];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      System.arraycopy(abyte1, 0, abyte2, 0, abyte1.length);
      abyte2[abyte1.length] = (byte)i;
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
      this.spr_u203C_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, 0, abyte.length);
   }

   @Override
   public void spr_u2476__u2243_/* $VF was: spr⑶≃ */(byte[] abyte, byte[] abyte1) {
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u2026_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
   }

   @Override
   public void spr_u2523__u2328_/* $VF was: spr┣⌨ */(byte[] abyte, byte[] abyte1) {
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u203C_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, 0, abyte.length);
   }

   public spriwf() {
      super(168);
      this.spr_u203C_ = new sprnil(256);
      this.spr_u201D_ = new sprzfl(256);
      this.spr_u2026_ = new sprzfl(512);
   }

   @Override
   public void spr_u2122__u2243_/* $VF was: spr™≃ */(byte[] abyte, byte[] abyte1, int i) {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
   }

   @Override
   public void spr_u252C__u2328_/* $VF was: spr┬⌨ */(byte[] abyte, int i, int j) {
      this.spr_u2031_.spr_u2511__u2013_/* $VF was: spr┑– */(abyte, i, j);
   }

   @Override
   public void spr_u257F__u2328_/* $VF was: spr╿⌨ */(byte[] abyte, byte i, byte j) {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      byte[] abyte2 = new byte[abyte.length + 2];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, 0, abyte1, 0, abyte.length);
      abyte1[abyte.length] = (byte)i;
      abyte1[abyte.length + 1] = (byte)j;
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte.length + 2);
   }
}
