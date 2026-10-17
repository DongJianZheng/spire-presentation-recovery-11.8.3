package com.spire.presentation.packages;

public class sprdgy extends sprppx {
   private int spr_u203C_;
   public static final int spr_u201D_ = 1009;
   private long spr_u2031_;

   public long spr_u203C__u2588_/* $VF was: spr‼█ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u3028__u2587_/* $VF was: spr〨▇ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u203C_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
      sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
   }

   public void spr_u203B__u2587_/* $VF was: spr※▇ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 4;
      } else {
         this.spr_u203C_ &= -5;
      }
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   public void spr_u2159__u2587_/* $VF was: spr⅙▇ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 2;
      } else {
         this.spr_u203C_ &= -3;
      }
   }

   public void spr_uFE34__u2588_/* $VF was: spr︴█ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 1;
      } else {
         this.spr_u203C_ &= -2;
      }
   }

   public boolean spr_u2026__u2588_/* $VF was: spr…█ */() {
      return (this.spr_u203C_ & 2) == 2;
   }

   public boolean spr_u224B__u2588_/* $VF was: spr≋█ */() {
      return (this.spr_u203C_ & 4) == 4;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u203C__u2588_/* $VF was: spr‼█ */());
      sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u203C_);
      sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(12298);
   }

   public boolean spr_u201C__u2588_/* $VF was: spr“█ */() {
      return (this.spr_u203C_ & 1) == 1;
   }

   public void spr_u3028__u2587_/* $VF was: spr〨▇ */(long i) {
      this.spr_u2031_ = i;
   }

   public sprdgy() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2042__u258F_/* $VF was: spr⁂▏ */((byte)1);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(1009);
   }
}
