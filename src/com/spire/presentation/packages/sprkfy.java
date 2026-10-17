package com.spire.presentation.packages;

public class sprkfy extends sprppx {
   private short spr_u2020_;
   public static final int spr_u2026_ = 3011;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public void spr_u215F__u2586_/* $VF was: spr⅟▆ */(int i) {
      this.spr_u203C_ = i;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u25A6_/* $VF was: spr▦ */());
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)this.spr_u25A0__u2587_/* $VF was: spr■▇ */());
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)this.spr_u252F__u2013_/* $VF was: spr┯– */());
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(this.spr_u2020_);
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u252A__u2508_/* $VF was: spr┪┈ */(sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */());
      this.spr_u215F__u2586_/* $VF was: spr⅟▆ */(sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255);
      this.spr_u253E__u2587_/* $VF was: spr┾▇ */(sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255);
      this.spr_u2020_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
   }

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2031_;
   }

   public void spr_u252A__u2508_/* $VF was: spr┪┈ */(int i) {
      this.spr_u201D_ = i;
   }

   public int spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u201D_;
   }

   public sprkfy() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(3011);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2042__u258F_/* $VF was: spr⁂▏ */((byte)0);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)0);
      this.spr_u2020_ = 0;
   }

   public int spr_u25A0__u2587_/* $VF was: spr■▇ */() {
      return this.spr_u203C_;
   }

   public void spr_u253E__u2587_/* $VF was: spr┾▇ */(int i) {
      this.spr_u2031_ = i;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }
}
