package com.spire.presentation.packages;

public class sprgts extends sprtwr {
   public static final int spr_u2020_ = 61755;
   private long spr_u203C_;
   private int spr_u201D_;

   public boolean spr_u257B__u2556_/* $VF was: spr╻╖ */() {
      return (this.spr_u201D_ & 2) == 2;
   }

   public void spr_u25CD__u2556_/* $VF was: spr◍╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 2;
      } else {
         this.spr_u201D_ &= -3;
      }
   }

   public void spr_u257A__u2557_/* $VF was: spr╺╗ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 1;
      } else {
         this.spr_u201D_ &= -2;
      }
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, this.spr_u201D_);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 4, this.spr_u203C_ & 4294967295L);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public boolean spr_u2102__u2556_/* $VF was: sprℂ╖ */() {
      return (this.spr_u201D_ & 1) == 1;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u201D_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u203C_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 4);
   }

   public void spr_u2507__u2556_/* $VF was: spr┇╖ */(long i) {
      this.spr_u203C_ = i;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 61755;
   }

   public sprgts(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61755);
   }

   public sprgts() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61755);
   }

   public long spr_u2030__u2556_/* $VF was: spr‰╖ */() {
      return this.spr_u203C_;
   }
}
