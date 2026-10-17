package com.spire.presentation.packages;

public class spruey extends sprppx {
   private byte spr_u2020_;
   private byte spr_u2026_;
   private short spr_u203C_;
   private short spr_u201D_;
   public static final int spr_u2031_ = 4114;

   public byte spr_u25A1__u2588_/* $VF was: spr□█ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u2583__u2589_/* $VF was: spr▃▉ */(sprujo.spr_u2501__u00A9_/* $VF was: spr━© */());
      this.spr_u2155__u2588_/* $VF was: spr⅕█ */((short)((sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255) * 60 + (sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255)));
      sprujo.spr_u2501__u00A9_/* $VF was: spr━© */();
      this.spr_u21C6__u2589_/* $VF was: spr⇆▉ */(sprujo.spr_u2501__u00A9_/* $VF was: spr━© */());
      this.spr_u2587__u2588_/* $VF was: spr▇█ */((short)((sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255) * 60 + (sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255)));
      sprujo.spr_u2501__u00A9_/* $VF was: spr━© */();
   }

   public void spr_u21C6__u2589_/* $VF was: spr⇆▉ */(byte i) {
      this.spr_u2026_ = (byte)i;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u25A1__u2588_/* $VF was: spr□█ */());
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(this.spr_u2327__u2532_/* $VF was: spr⌧┲ */() / 60));
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(this.spr_u2327__u2532_/* $VF was: spr⌧┲ */() % 60));
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)0);
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u2013__u2589_/* $VF was: spr–▉ */());
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(this.spr_u2447__u2532_/* $VF was: spr⑇┲ */() / 60));
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(this.spr_u2447__u2532_/* $VF was: spr⑇┲ */() % 60));
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)0);
   }

   public void spr_u2587__u2588_/* $VF was: spr▇█ */(short i) {
      this.spr_u201D_ = (short)i;
   }

   public void spr_u2155__u2588_/* $VF was: spr⅕█ */(short i) {
      this.spr_u203C_ = (short)i;
   }

   public byte spr_u2013__u2589_/* $VF was: spr–▉ */() {
      return this.spr_u2026_;
   }

   public void spr_u2583__u2589_/* $VF was: spr▃▉ */(byte i) {
      this.spr_u2020_ = (byte)i;
   }

   public spruey() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(4114);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)1);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2042__u258F_/* $VF was: spr⁂▏ */((byte)1);
   }

   public short spr_u2327__u2532_/* $VF was: spr⌧┲ */() {
      return this.spr_u203C_;
   }

   public short spr_u2447__u2532_/* $VF was: spr⑇┲ */() {
      return this.spr_u201D_;
   }
}
