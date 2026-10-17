package com.spire.presentation.packages;

public class sprdmy extends sprtwr {
   private int spr_u00B6_;
   public static final int spr_u201C_ = 1025;
   private byte[] spr_u2018_;
   private long spr_u2020_;
   private short spr_u2026_;
   private int spr_u201D_;
   private short spr_u2031_;

   public long spr_uFE3B__u2590_/* $VF was: spr︻▐ */() {
      return this.spr_u2020_;
   }

   public void spr_u21C6__u2588_/* $VF was: spr⇆█ */(int i) {
      this.spr_u00B6_ = i;
   }

   public int spr_u2121__u2586_/* $VF was: spr℡▆ */() {
      return this.spr_u00B6_;
   }

   public void spr_u00A9__u2588_/* $VF was: spr©█ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 128;
      } else {
         this.spr_u201D_ &= -129;
      }
   }

   public void spr_uFEFF__u2014__u2590_/* $VF was: spr﻿—▐ */(short i) {
      this.spr_u2026_ = (short)i;
   }

   public short spr_u2327__u2590_/* $VF was: spr⌧▐ */() {
      return this.spr_u2031_;
   }

   public void spr_u2505__u2588_/* $VF was: spr┅█ */(boolean i) {
      if (!i) {
         this.spr_u201D_ |= 64;
      } else {
         this.spr_u201D_ &= -65;
      }
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2020_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
      this.spr_u00B6_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 4);
      this.spr_u2031_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + 8);
      this.spr_u2026_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + 10);
      this.spr_u2018_ = sprtxaa.spr_u322C__u20DD__u25A5_/* $VF was: spr㈬⃝▥ */(abyte, i + 12, 64);
      this.spr_u201D_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 76);
   }

   public void spr_u2529__u258F_/* $VF was: spr┩▏ */(long i) {
      this.spr_u2020_ = i;
   }

   public void spr_u215F__u2551_/* $VF was: spr⅟║ */(boolean i) {
      if (!i) {
         this.spr_u201D_ |= 256;
      } else {
         this.spr_u201D_ &= -257;
      }
   }

   public boolean spr_u2046__u2551_/* $VF was: spr⁆║ */() {
      return (this.spr_u201D_ & 256) == 0;
   }

   public void spr_u2590__u2587_/* $VF was: spr▐▇ */(boolean i) {
      if (!i) {
         this.spr_u201D_ |= 2;
      } else {
         this.spr_u201D_ &= -3;
      }
   }

   public void spr_uFEFF__u2014__u2588_/* $VF was: spr﻿—█ */(boolean i) {
      if (!i) {
         this.spr_u201D_ |= 1;
      } else {
         this.spr_u201D_ &= -2;
      }
   }

   public boolean spr_u2447__u2588_/* $VF was: spr⑇█ */() {
      return (this.spr_u201D_ & 2) == 0;
   }

   public sprdmy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public void spr_u3180__u2587_/* $VF was: sprㆀ▇ */(int i) {
      if (i == 0) {
         this.spr_u201D_ &= -15;
      } else if (i == 1) {
         this.spr_u201D_ &= -5;
         this.spr_u201D_ |= 8;
      } else {
         this.spr_u201D_ &= -9;
         this.spr_u201D_ |= 4;
      }
   }

   public boolean spr_u21A1__u2587_/* $VF was: spr↡▇ */() {
      return (this.spr_u201D_ & 1) == 0;
   }

   public int spr_u233B__u2588_/* $VF was: spr⌻█ */() {
      if ((this.spr_u201D_ & 416) == 416) {
         return 0;
      } else {
         return (this.spr_u201D_ & 16) == 16 ? 1 : 2;
      }
   }

   public void spr_u2243__u2588_/* $VF was: spr≃█ */(int i) {
      if (i == 2) {
         this.spr_u201D_ &= -433;
      } else if (i == 1) {
         this.spr_u201D_ &= -417;
         this.spr_u201D_ |= 16;
      } else {
         this.spr_u201D_ &= -17;
         this.spr_u201D_ |= 416;
      }
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, 0 + i, this.spr_u2020_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 4 + i, this.spr_u00B6_);
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, 8 + i, this.spr_u2031_);
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, 10 + i, this.spr_u2026_);
      System.arraycopy(this.spr_u2018_, 0, abyte, 12 + i, 64);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 76 + i, this.spr_u201D_);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 1025;
   }

   public sprdmy() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 1025;
      this.spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)1);
      this.spr_u2020_ = 16777216L;
      this.spr_u00B6_ = Integer.MAX_VALUE;
      this.spr_u2031_ = 0;
      this.spr_u2026_ = 0;
      this.spr_u201D_ = 1;
      byte[] abyte = new byte[64];
      boolean flag = true;
      this.spr_u2018_ = abyte;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 80;
   }

   public boolean spr_u2122__u2588_/* $VF was: spr™█ */() {
      return (this.spr_u201D_ & 128) != 0;
   }

   public short spr_u2557__u2590_/* $VF was: spr╗▐ */() {
      return this.spr_u2026_;
   }

   public void spr_u2120__u258F_/* $VF was: spr℠▏ */(short i) {
      this.spr_u2031_ = (short)i;
   }

   public boolean spr_u250E__u2587_/* $VF was: spr┎▇ */() {
      return (this.spr_u201D_ & 64) == 0;
   }

   public int spr_u233E__u2587_/* $VF was: spr⌾▇ */() {
      if ((this.spr_u201D_ & 4) == 4) {
         return 2;
      } else {
         return (this.spr_u201D_ & 8) == 8 ? 1 : 0;
      }
   }
}
