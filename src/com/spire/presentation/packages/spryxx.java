package com.spire.presentation.packages;

public class spryxx extends sprppx {
   private int spr_u2026_;
   private int spr_u203C_;
   private long spr_u201D_;
   public static final int spr_u2031_ = 4100;

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   public void spr_u251E__u2589_/* $VF was: spr┞▉ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 4;
      } else {
         this.spr_u203C_ &= -5;
      }
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u257E__u2588_/* $VF was: spr╾█ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u203C_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
      this.spr_u2026_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
   }

   public boolean spr_u257B__u2589_/* $VF was: spr╻▉ */() {
      return (this.spr_u203C_ & 4) == 4;
   }

   public void spr_u257E__u2588_/* $VF was: spr╾█ */(long i) {
      this.spr_u201D_ = i;
   }

   public void spr_u252C__u2588_/* $VF was: spr┬█ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 2;
      } else {
         this.spr_u203C_ &= -3;
      }
   }

   public long spr_u2541__u2589_/* $VF was: spr╁▉ */() {
      return this.spr_u201D_;
   }

   public spryxx() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(4100);
      this.spr_u203C_ = 0;
      this.spr_u2026_ = 1077;
   }

   public boolean spr_u2555__u2588_/* $VF was: spr╕█ */() {
      return (this.spr_u203C_ & 1) == 1;
   }

   public void spr_u251B__u2588_/* $VF was: spr┛█ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 1;
      } else {
         this.spr_u203C_ &= -2;
      }
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2541__u2589_/* $VF was: spr╁▉ */());
      sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u203C_);
      sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u2026_);
   }

   public boolean spr_u222D__u2589_/* $VF was: spr∭▉ */() {
      return (this.spr_u203C_ & 2) == 2;
   }
}
