package com.spire.presentation.packages;

public class sprdvs extends sprtwr {
   public static final int spr_u203C_ = 61750;
   private int spr_u201D_;
   private long spr_u2031_;

   public boolean spr_u2158__u2556_/* $VF was: spr⅘╖ */() {
      return (this.spr_u201D_ & 4) == 4;
   }

   public void spr_u215B__u2557_/* $VF was: spr⅛╗ */(long i) {
      this.spr_u2031_ = i;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 61750;
   }

   public long spr_u25A0__u2557_/* $VF was: spr■╗ */() {
      return this.spr_u2031_;
   }

   public void spr_u257A__u2557_/* $VF was: spr╺╗ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 2;
      } else {
         this.spr_u201D_ &= -3;
      }
   }

   public void spr_u215D__u2556_/* $VF was: spr⅝╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 1;
      } else {
         this.spr_u201D_ &= -2;
      }
   }

   public void spr_u2540__u2556_/* $VF was: spr╀╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 8;
      } else {
         this.spr_u201D_ &= -9;
      }
   }

   public void spr_u00AC__u2555_/* $VF was: spr¬╕ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 4;
      } else {
         this.spr_u201D_ &= -5;
      }
   }

   public boolean spr_u2444__u2556_/* $VF was: spr⑄╖ */() {
      return (this.spr_u201D_ & 8) == 8;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 0 + i, this.spr_u201D_);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, 4 + i, this.spr_u2031_ & 4294967295L);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public sprdvs() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61750);
   }

   public boolean spr_u2102__u2556_/* $VF was: sprℂ╖ */() {
      return (this.spr_u201D_ & 2) == 2;
   }

   public boolean spr_u2339__u2556_/* $VF was: spr⌹╖ */() {
      return (this.spr_u201D_ & 1) == 1;
   }

   public sprdvs(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u201D_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u2031_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 4);
   }
}
