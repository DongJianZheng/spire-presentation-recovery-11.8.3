package com.spire.presentation.packages;

public class sprnaz extends sprtwr {
   private int spr_u201C_;
   private int spr_u2020_;
   public static final int spr_u203C_ = 4100;
   private int spr_u201D_;

   public void spr_u203C__u2590_/* $VF was: spr‼▐ */(int i) {
      this.spr_u201C_ = i;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   public void spr_u2526__u258F_/* $VF was: spr┦▏ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 1;
      } else {
         this.spr_u201D_ &= -2;
      }
   }

   public boolean spr_u2546__u2590_/* $VF was: spr╆▐ */() {
      return (this.spr_u201D_ & 2) == 2;
   }

   public int spr_u2541__u2589_/* $VF was: spr╁▉ */() {
      return this.spr_u201C_;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4100;
   }

   public void spr_u258B__u2590_/* $VF was: spr▋▐ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 2;
      } else {
         this.spr_u201D_ &= -3;
      }
   }

   public boolean spr_u21C6__u2590_/* $VF was: spr⇆▐ */() {
      return (this.spr_u201D_ & 4) == 4;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u201C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u201D_ = sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(abyte, i + 4);
      this.spr_u2020_ = sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(abyte, i + 6);
   }

   public void spr_u3004__u2554_/* $VF was: spr〄╔ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 4;
      } else {
         this.spr_u201D_ &= -5;
      }
   }

   public boolean spr_u222F__u2590_/* $VF was: spr∯▐ */() {
      return (this.spr_u201D_ & 1) == 1;
   }

   public sprnaz() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 4100;
      this.spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)0);
      this.spr_u201D_ = 0;
      this.spr_u2020_ = 1077;
   }

   public sprnaz(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, this.spr_u201C_);
      sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(abyte, i + 4, this.spr_u201D_);
      sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(abyte, i + 6, this.spr_u2020_);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }
}
