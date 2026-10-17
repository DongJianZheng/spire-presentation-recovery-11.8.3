package com.spire.presentation.packages;

@sprtea
public class sprnwx extends sprppx {
   private long spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_ = 2;
   @sprtea
   public static final int spr_u2031_ = 1024;

   public long spr_u252A__u2584_/* $VF was: spr┪▄ */() {
      return this.spr_u2026_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 12;
   }

   public boolean spr_u2527__u2585_/* $VF was: spr┧▅ */() {
      return this.spr_u203C_ == 1;
   }

   @sprtea
   public sprnwx() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2042__u258F_/* $VF was: spr⁂▏ */((byte)2);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(1024);
   }

   public void spr_u2444__u2585_/* $VF was: spr⑄▅ */(boolean i) {
      this.spr_u203C_ = i ? 1 : 0;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u2339__u2585_/* $VF was: spr⌹▅ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u203C_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u201D_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u252A__u2584_/* $VF was: spr┪▄ */());
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u203C_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u201D_);
   }

   public void spr_u2339__u2585_/* $VF was: spr⌹▅ */(long i) {
      this.spr_u2026_ = i;
   }
}
