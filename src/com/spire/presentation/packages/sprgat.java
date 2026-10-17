package com.spire.presentation.packages;

public class sprgat extends sprtwr {
   private long spr_u2026_;
   public static final int spr_u203C_ = 61748;
   private int spr_u201D_;
   private long spr_u2031_;

   public long spr_u3020__u2556_/* $VF was: spr〠╖ */() {
      return this.spr_u2031_;
   }

   public void spr_u322C__u20DD__u2556_/* $VF was: spr㈬⃝╖ */(long i) {
      this.spr_u2031_ = i;
   }

   public void spr_u2525__u2556_/* $VF was: spr┥╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 1;
      } else {
         this.spr_u201D_ &= -2;
      }
   }

   public boolean spr_u00A7__u2556_/* $VF was: spr§╖ */() {
      return (this.spr_u201D_ & 1) == 1;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 12;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 61748;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2031_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
      this.spr_u201D_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 4);
      this.spr_u2026_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 8);
   }

   public boolean spr_u2103__u2557_/* $VF was: spr℃╗ */() {
      return (this.spr_u201D_ & 32) == 32;
   }

   public boolean spr_u215C__u2557_/* $VF was: spr⅜╗ */() {
      return (this.spr_u201D_ & 4) == 4;
   }

   public boolean spr_u2554__u2556_/* $VF was: spr╔╖ */() {
      return (this.spr_u201D_ & 16) == 16;
   }

   public void spr_u2500__u2556_/* $VF was: spr─╖ */(sprfxr sprfxr) {
      this.spr_u2026_ = sprfxr.spr_u2540_/* $VF was: spr╀ */();
   }

   public void spr_u2516__u2556_/* $VF was: spr┖╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 32;
      } else {
         this.spr_u201D_ &= -33;
      }
   }

   public void spr_u253E__u2556_/* $VF was: spr┾╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 8;
      } else {
         this.spr_u201D_ &= -9;
      }
   }

   public sprgat() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 61748;
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61748);
   }

   public void spr_u201D__u2556_/* $VF was: spr”╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 2;
      } else {
         this.spr_u201D_ &= -3;
      }
   }

   public sprgat(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61748);
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 0 + i, (int)(this.spr_u2031_ & 4294967295L));
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 4 + i, this.spr_u201D_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 8 + i, (int)(this.spr_u2026_ & 4294967295L));
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public sprfxr spr_u2594__u21AE_/* $VF was: spr▔↮ */() {
      return sprfxr.spr_u2446__u2544_/* $VF was: spr⑆╄ */(this.spr_u2026_ & 4294967295L);
   }

   public boolean spr_u2023__u2556_/* $VF was: spr‣╖ */() {
      return (this.spr_u201D_ & 8) == 8;
   }

   public void spr_u2550__u2557_/* $VF was: spr═╗ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 16;
      } else {
         this.spr_u201D_ &= -17;
      }
   }

   public boolean spr_u2541__u2556_/* $VF was: spr╁╖ */() {
      return (this.spr_u201D_ & 2) == 2;
   }

   public void spr_u06E9__u2556_/* $VF was: spr۩╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 4;
      } else {
         this.spr_u201D_ &= -5;
      }
   }
}
