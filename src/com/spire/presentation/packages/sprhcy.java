package com.spire.presentation.packages;

public class sprhcy extends sprppx {
   public static final int spr_u203C_ = 2041;
   private byte spr_u201D_;
   private sprymy spr_u2031_;

   public sprhcy() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(2041);
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      int i = 0;
      if (this.spr_u2529__u2545_/* $VF was: spr┩╅ */() instanceof sprzsy) {
         i = ((sprzsy)this.spr_u2529__u2545_/* $VF was: spr┩╅ */()).spr_u2501__u258A_/* $VF was: spr━▊ */() * 257;
      }

      sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(i);
      this.spr_u2529__u2545_/* $VF was: spr┩╅ */().spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
   }

   public void spr_u2584__u2589_/* $VF was: spr▄▉ */(byte i) {
      this.spr_u201D_ = (byte)i;
   }

   public sprymy spr_u2529__u2545_/* $VF was: spr┩╅ */() {
      return this.spr_u2031_;
   }

   public void spr_u25A0__u2588_/* $VF was: spr■█ */(sprymy sprymy) {
      this.spr_u2031_ = sprymy;
   }

   public byte spr_u2019__u2589_/* $VF was: spr’▉ */() {
      return this.spr_u201D_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() throws Exception {
      return 2 + this.spr_u2529__u2545_/* $VF was: spr┩╅ */().spr_u222B__u2518_/* $VF was: spr∫┘ */() + 8;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u2584__u2589_/* $VF was: spr▄▉ */(sprujo.spr_u2501__u00A9_/* $VF was: spr━© */());
      sprujo.spr_u2501__u00A9_/* $VF was: spr━© */();
      sprpdja sprpdja = new sprpdja(sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */() - 2), false);
      sprujo sprujox = new sprujo(sprpdja);
      this.spr_u25A0__u2588_/* $VF was: spr■█ */((sprzsy)sprryx.spr_u2500__u2587_/* $VF was: spr─▇ */(sprujox, null));
      sprujox.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }
}
