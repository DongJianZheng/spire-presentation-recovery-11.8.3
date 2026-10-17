package com.spire.presentation.packages;

public class sprzvy extends sprtwr {
   private int[] spr_u203C_;
   public static final int spr_u201D_ = 2032;

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 2032;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 32;
   }

   public void spr_u2550__u2589_/* $VF was: spr═▉ */(int i, int j) {
      if (i > 7) {
         i = 7;
      }

      if (i < 0) {
         i = 0;
      }

      this.spr_u203C_[i] = j;
   }

   public int spr_u2508__u2018_/* $VF was: spr┈‘ */(int i) {
      if (i > 7) {
         i = 7;
      }

      if (i < 0) {
         i = 0;
      }

      return this.spr_u203C_[i];
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      int a;
      for (int k = a = 0; k < 8; k = a) {
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, a * 4 + i, this.spr_u203C_[a++]);
      }

      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public sprzvy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public sprzvy() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 2032;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      if (this.spr_u203C_ == null) {
         int[] aint1 = new int[8];
         boolean flag = true;
         this.spr_u203C_ = aint1;
      }

      int a;
      for (int i1 = a = 0; i1 < 8; i1 = a) {
         int[] aint = this.spr_u203C_;
         int l = a;
         int j1 = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, a * 4 + i);
         a++;
         aint[l] = j1;
      }
   }
}
