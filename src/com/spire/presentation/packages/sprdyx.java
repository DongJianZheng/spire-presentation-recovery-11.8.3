package com.spire.presentation.packages;

@sprtea
public class sprdyx extends sprppx {
   private long spr_u203C_;
   @sprtea
   public static final int spr_u201D_ = 61754;
   private int spr_u2031_;

   public void spr_u2516__u2556_/* $VF was: spr┖╖ */(boolean i) {
      if (i) {
         this.spr_u2031_ |= 2;
      } else {
         this.spr_u2031_ &= -3;
      }
   }

   public void spr_u3020__u2584_/* $VF was: spr〠▄ */(int i) {
      this.spr_u203C_ = i;
   }

   public boolean spr_u2103__u2557_/* $VF was: spr℃╗ */() {
      return (this.spr_u2031_ & 2) == 2;
   }

   public int spr_u2594__u21AE_/* $VF was: spr▔↮ */() {
      return (int)(this.spr_u203C_ & 4294967295L);
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u2031_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u203C_ = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   public sprdyx() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61754);
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2031_);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u203C_);
   }

   public void spr_u06E9__u2556_/* $VF was: spr۩╖ */(boolean i) {
      if (i) {
         this.spr_u2031_ |= 1;
      } else {
         this.spr_u2031_ &= -2;
      }
   }

   public boolean spr_u215C__u2557_/* $VF was: spr⅜╗ */() {
      return (this.spr_u2031_ & 1) == 1;
   }
}
