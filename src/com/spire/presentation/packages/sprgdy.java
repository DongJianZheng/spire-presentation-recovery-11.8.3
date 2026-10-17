package com.spire.presentation.packages;

@sprtea
public class sprgdy extends sprppx {
   private int spr_u203C_;
   private long spr_u201D_;
   @sprtea
   public static final int spr_u2031_ = 61750;

   public void spr_u00AC__u2555_/* $VF was: spr¬╕ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 4;
      } else {
         this.spr_u203C_ &= -5;
      }
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u203C_);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u25A0__u2557_/* $VF was: spr■╗ */());
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u203C_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u215B__u2557_/* $VF was: spr⅛╗ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
   }

   public boolean spr_u2444__u2556_/* $VF was: spr⑄╖ */() {
      return (this.spr_u203C_ & 8) == 8;
   }

   public void spr_u257A__u2557_/* $VF was: spr╺╗ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 2;
      } else {
         this.spr_u203C_ &= -3;
      }
   }

   public void spr_u215B__u2557_/* $VF was: spr⅛╗ */(long i) {
      this.spr_u201D_ = i;
   }

   public void spr_u2540__u2556_/* $VF was: spr╀╖ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 8;
      } else {
         this.spr_u203C_ &= -9;
      }
   }

   public sprgdy() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61750);
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   public boolean spr_u2102__u2556_/* $VF was: sprℂ╖ */() {
      return (this.spr_u203C_ & 2) == 2;
   }

   public boolean spr_u2339__u2556_/* $VF was: spr⌹╖ */() {
      return (this.spr_u203C_ & 1) == 1;
   }

   public void spr_u215D__u2556_/* $VF was: spr⅝╖ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 1;
      } else {
         this.spr_u203C_ &= -2;
      }
   }

   public boolean spr_u2158__u2556_/* $VF was: spr⅘╖ */() {
      return (this.spr_u203C_ & 4) == 4;
   }

   public long spr_u25A0__u2557_/* $VF was: spr■╗ */() {
      return this.spr_u201D_;
   }
}
