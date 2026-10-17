package com.spire.presentation.packages;

public class sprkcy extends sprvdy {
   public String spr_u203C_;
   public String spr_u201D_;
   public static final int spr_u2031_ = 4117;

   public String spr_u2538__u2587_/* $VF was: spr┸▇ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u25A6_/* $VF was: spr▦ */());
      byte[] a;
      int i = (a = new sprfkha().spr_u2557__u2513_/* $VF was: spr╗┓ */(this.spr_u203C_)).length < 128 ? a.length : 128;

      int ax;
      for (int l = ax = 0; l < i; l = ax) {
         sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */(a[ax++]);
      }

      for (int k = ax = i; k < 128; k = ax) {
         ax++;
         sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)0);
      }
   }

   public sprkcy(sprfgy sprfgy) {
      super(sprfgy);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(4117);
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u252A__u2508_/* $VF was: spr┪┈ */(sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */());
      char[] achar = new sprfkha()
         .spr_u2449__u215C_/* $VF was: spr⑉⅜ */(sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */() - 4));
      int a;
      int j = a = 0;

      while (j < achar.length && achar[a + 1] != 0) {
         j = ++a;
      }

      this.spr_u203C_ = new String(achar, 0, a);
      this.spr_u201D_ = this.spr_u203C_.replace(sprmvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003"), "");
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 132;
   }

   public String spr_u2440__u00AC_/* $VF was: spr⑀¬ */() {
      return this.spr_u203C_;
   }

   public void spr_u2242__u00B6_/* $VF was: spr≂¶ */(String s) {
      this.spr_u203C_ = s;
   }
}
