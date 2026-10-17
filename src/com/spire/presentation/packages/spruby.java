package com.spire.presentation.packages;

public class spruby extends sprppx {
   private long spr_u203C_;
   public static final int spr_u201D_ = 4015;
   private long spr_u2031_;

   public int spr_u2019__u2588_/* $VF was: spr’█ */() {
      return (int)(this.spr_u203C_ & 4294967295L);
   }

   public spruby() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(4015);
   }

   public void spr_u3028__u2587_/* $VF was: spr〨▇ */(long i) {
      this.spr_u2031_ = i;
   }

   public long spr_u203C__u2588_/* $VF was: spr‼█ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u3028__u2587_/* $VF was: spr〨▇ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u203C_ = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
   }

   public void spr_u2013__u2588_/* $VF was: spr–█ */(int i) {
      this.spr_u203C_ = i;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u203C__u2588_/* $VF was: spr‼█ */());
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u203C_);
   }
}
