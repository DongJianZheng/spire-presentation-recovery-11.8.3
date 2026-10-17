package com.spire.presentation.packages;

@sprtea
public class sprjey extends sprppx {
   private int spr_u203C_;
   @sprtea
   public static final int spr_u201D_ = 61755;
   private long spr_u2031_;

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   public void spr_u25CD__u2556_/* $VF was: spr◍╖ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 2;
      } else {
         this.spr_u203C_ &= -3;
      }
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u203C_);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2030__u2556_/* $VF was: spr‰╖ */());
   }

   public boolean spr_u257B__u2556_/* $VF was: spr╻╖ */() {
      return (this.spr_u203C_ & 2) == 2;
   }

   public boolean spr_u2102__u2556_/* $VF was: sprℂ╖ */() {
      return (this.spr_u203C_ & 1) == 1;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u203C_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2507__u2556_/* $VF was: spr┇╖ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
   }

   public void spr_u2507__u2556_/* $VF was: spr┇╖ */(long i) {
      this.spr_u2031_ = i;
   }

   public sprjey() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61755);
   }

   public long spr_u2030__u2556_/* $VF was: spr‰╖ */() {
      return this.spr_u2031_;
   }

   public void spr_u257A__u2557_/* $VF was: spr╺╗ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 1;
      } else {
         this.spr_u203C_ &= -2;
      }
   }
}
