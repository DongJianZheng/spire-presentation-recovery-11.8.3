package com.spire.presentation.packages;

public class sprlat extends sprtwr {
   private sprvps spr_u2018_;
   public static final int spr_u2020_ = 61749;
   private sprvps spr_u203C_;
   private int spr_u201D_;
   private sprvps spr_u2031_;

   public void spr_u2595__u2557_/* $VF was: spr▕╗ */(sprvps sprvps) {
      this.spr_u2018_ = sprvps;
   }

   public boolean spr_u00A7__u2556_/* $VF was: spr§╖ */() {
      return (this.spr_u201D_ & 1) == 1;
   }

   public boolean spr_u2504__u2556_/* $VF was: spr┄╖ */() {
      return (this.spr_u201D_ & 16) == 16;
   }

   public void spr_u06E9__u2556_/* $VF was: spr۩╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 4;
      } else {
         this.spr_u201D_ &= -5;
      }
   }

   public boolean spr_uFEFF__u2014__u2555_/* $VF was: spr﻿—╕ */() {
      return (this.spr_u201D_ & 8) == 8;
   }

   public boolean spr_u215C__u2557_/* $VF was: spr⅜╗ */() {
      return (this.spr_u201D_ & 4) == 4;
   }

   public sprvps spr_u2535__u2557_/* $VF was: spr┵╗ */() {
      return this.spr_u2018_;
   }

   public void spr_u2247__u2556_/* $VF was: spr≇╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 16;
      } else {
         this.spr_u201D_ &= -17;
      }
   }

   public sprlat(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61749);
   }

   public void spr_u201D__u2556_/* $VF was: spr”╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 2;
      } else {
         this.spr_u201D_ &= -3;
      }
   }

   public void spr_u2525__u2556_/* $VF was: spr┥╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 1;
      } else {
         this.spr_u201D_ &= -2;
      }
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 0 + i, this.spr_u201D_);
      this.spr_u203C_.spr_u2449__u2543_/* $VF was: spr⑉╃ */(4 + i, abyte);
      this.spr_u2018_.spr_u2449__u2543_/* $VF was: spr⑉╃ */(20 + i, abyte);
      this.spr_u2031_.spr_u2449__u2543_/* $VF was: spr⑉╃ */(36 + i, abyte);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public void spr_u2018__u2556_/* $VF was: spr‘╖ */(sprvps sprvps) {
      this.spr_u2031_ = sprvps;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 52;
   }

   public boolean spr_u2541__u2556_/* $VF was: spr╁╖ */() {
      return (this.spr_u201D_ & 2) == 2;
   }

   public sprlat() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61749);
   }

   public void spr_u222D__u2556_/* $VF was: spr∭╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 8;
      } else {
         this.spr_u201D_ &= -9;
      }
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u201D_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u203C_.spr_u00AC__u2544_/* $VF was: spr¬╄ */(abyte, i + 4, j);
      this.spr_u2018_.spr_u00AC__u2544_/* $VF was: spr¬╄ */(abyte, i + 20, j);
      this.spr_u2031_.spr_u00AC__u2544_/* $VF was: spr¬╄ */(abyte, i + 36, j);
   }

   public sprvps spr_u2524__u2556_/* $VF was: spr┤╖ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u253B__u2543_/* $VF was: spr┻╃ */() {
      super.spr_u253B__u2543_/* $VF was: spr┻╃ */();
      this.spr_u203C_ = new sprvps();
      this.spr_u2018_ = new sprvps();
      this.spr_u2031_ = new sprvps();
   }

   public void spr_u222E__u2556_/* $VF was: spr∮╖ */(sprvps sprvps) {
      this.spr_u203C_ = sprvps;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 61749;
   }

   public sprvps spr_u258A__u2547_/* $VF was: spr▊╇ */() {
      return this.spr_u2031_;
   }
}
