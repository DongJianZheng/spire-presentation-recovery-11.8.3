package com.spire.presentation.packages;

public class sprouy extends sprtwr {
   private static spripaa spr_u2026_ = null;
   public static final int spr_u203C_ = 2041;
   private static int spr_u201D_ = 0;

   

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) throws Exception {
      spr_u201D_ = spr_u2026_.spr_u2501__u258A_/* $VF was: spr━▊ */().spr_u2540_/* $VF was: spr╀ */() * 257;
      sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(abyte, i, spr_u201D_ & 65535);
      sprpdja sprpdja = new sprpdja(abyte, i + 2, spr_u2026_.spr_u222B__u2518_/* $VF was: spr∫┘ */(), true);
      sprfgja sprfgja = new sprfgja(sprpdja);
      int j = spr_u2026_.spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
      sprfgja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      return j + 2;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) throws Exception {
      sprpdja sprpdja = new sprpdja(abyte, i + 2, j - 2, false);
      sprujo a = new sprujo(sprpdja);
      spr_u201D_ = sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(abyte, i);
      spr_u2026_ = (spripaa)sprlzaa.spr_u2554__u25A4_/* $VF was: spr╔▤ */(this.spr_u2019_, a);
      a.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   public spripaa spr_u2529__u2545_/* $VF was: spr┩╅ */() {
      return spr_u2026_;
   }

   public void spr_u2553__u2590_/* $VF was: spr╓▐ */(spripaa spripaa) {
      spr_u2026_ = spripaa;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return spr_u2026_.spr_u222B__u2518_/* $VF was: spr∫┘ */() + 2;
   }

   

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 2041;
   }


   public sprouy() {
      com.spire.presentation.packages.sprcyaa recoveredValue0 = com.spire.presentation.packages.sprcyaa.spr_uFE34_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue0)).spr_u2540_();
      super((int)(recoveredValue1), (int)(0));
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2026_ = 2041;
      return;
   }

   public sprouy(java.lang.Object arg0, int arg1, int arg2, int arg3, byte[] arg4) throws java.lang.Exception {
      super((java.lang.Object)(arg0), (int)(arg1), (int)(arg2), (int)(arg3), (byte[])(arg4));
      return;
   }
}
