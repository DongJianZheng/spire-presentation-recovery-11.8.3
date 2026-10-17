package com.spire.presentation.packages;

@sprtea
public class sprmzx extends sprppx {
   private long spr_u2026_;
   private long spr_u203C_;
   private int spr_u201D_;
   @sprtea
   public static final int spr_u2031_ = 61748;

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 12;
   }

   public void spr_u322C__u20DD__u2556_/* $VF was: spr㈬⃝╖ */(long i) {
      this.spr_u2026_ = i;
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

   public void spr_u201D__u2556_/* $VF was: spr”╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 2;
      } else {
         this.spr_u201D_ &= -3;
      }
   }

   public sprmzx() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61748);
   }

   public void spr_u2550__u2557_/* $VF was: spr═╗ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 16;
      } else {
         this.spr_u201D_ &= -17;
      }
   }

   public boolean spr_u2103__u2557_/* $VF was: spr℃╗ */() {
      return (this.spr_u201D_ & 32) == 32;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u322C__u20DD__u2556_/* $VF was: spr㈬⃝╖ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u201D_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u203C_ = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
   }

   public boolean spr_u2554__u2556_/* $VF was: spr╔╖ */() {
      return (this.spr_u201D_ & 16) == 16;
   }

   public void spr_u2525__u2556_/* $VF was: spr┥╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 1;
      } else {
         this.spr_u201D_ &= -2;
      }
   }

   public void spr_u06E9__u2556_/* $VF was: spr۩╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 4;
      } else {
         this.spr_u201D_ &= -5;
      }
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u3020__u2556_/* $VF was: spr〠╖ */());
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u201D_);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u203C_);
   }

   public int spr_u2594__u21AE_/* $VF was: spr▔↮ */() {
      return (int)(this.spr_u203C_ & 4294967295L);
   }

   public boolean spr_u2541__u2556_/* $VF was: spr╁╖ */() {
      return (this.spr_u201D_ & 2) == 2;
   }

   public boolean spr_u00A7__u2556_/* $VF was: spr§╖ */() {
      return (this.spr_u201D_ & 1) == 1;
   }

   public boolean spr_u2023__u2556_/* $VF was: spr‣╖ */() {
      return (this.spr_u201D_ & 8) == 8;
   }

   public boolean spr_u215C__u2557_/* $VF was: spr⅜╗ */() {
      return (this.spr_u201D_ & 4) == 4;
   }

   public void spr_u3020__u2584_/* $VF was: spr〠▄ */(int i) {
      this.spr_u203C_ = i;
   }

   public long spr_u3020__u2556_/* $VF was: spr〠╖ */() {
      return this.spr_u2026_;
   }
}
