package com.spire.presentation.packages;

public class sprwbz extends sprtwr {
   private int spr_u2020_;
   private short spr_u2026_;
   public static final int spr_u201D_ = 4058;

   public void spr_u2516__u2590_/* $VF was: spr┖▐ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 1;
      } else {
         this.spr_u2020_ &= -2;
      }
   }

   public sprwbz(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public boolean spr_u2122__u2590_/* $VF was: spr™▐ */() {
      return (this.spr_u2020_ & 32) != 0;
   }

   public void spr_u250B__u2589_/* $VF was: spr┋▉ */(boolean i) {
      if (i) {
         this.spr_u2020_ &= -3;
         this.spr_u2020_ |= 4;
      } else {
         this.spr_u2020_ &= -5;
         this.spr_u2020_ |= 2;
      }
   }

   public void spr_u2500__u2590_/* $VF was: spr─▐ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 16;
      } else {
         this.spr_u2020_ &= -17;
      }
   }

   public boolean spr_u2525__u2589_/* $VF was: spr┥▉ */() {
      return (this.spr_u2020_ & 4) != 0;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i, this.spr_u2026_);
      sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(abyte, i + 2, this.spr_u2020_);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public boolean spr_u233A__u2590_/* $VF was: spr⌺▐ */() {
      return (this.spr_u2020_ & 8) != 0;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4058;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2026_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i);
      this.spr_u2020_ = sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(abyte, i + 2);
   }

   public short spr_u2339__u00AE_/* $VF was: spr⌹® */() {
      return this.spr_u2026_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 4;
   }

   public void spr_u2550__u2590_/* $VF was: spr═▐ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 32;
      } else {
         this.spr_u2020_ &= -33;
      }
   }

   public void spr_u2554__u2590_/* $VF was: spr╔▐ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 8;
      } else {
         this.spr_u2020_ &= -9;
      }
   }

   public sprwbz() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 4058;
      this.spr_u2020_ = 2;
   }

   public boolean spr_u2013__u2590_/* $VF was: spr–▐ */() {
      return (this.spr_u2020_ & 1) != 0;
   }

   public void spr_u322C__u20DD__u258F_/* $VF was: spr㈬⃝▏ */(short i) {
      this.spr_u2026_ = (short)i;
   }

   public boolean spr_u2514__u258F_/* $VF was: spr└▏ */() {
      return (this.spr_u2020_ & 16) != 0;
   }
}
