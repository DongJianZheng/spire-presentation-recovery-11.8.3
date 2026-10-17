package com.spire.presentation.packages;

import java.awt.image.BufferedImage;

public abstract class sprzsy extends sprymy {
   public static final int spr_u2020_ = 61464;
   public long spr_u2026_ = 0L;
   private byte[] spr_u203C_;
   private sprlzia spr_u201D_;
   public static final int spr_u2031_ = 16;

   public sprzsy(int i, byte j) {
      super(i, (byte)j);
   }

   public void spr_u25D0__u2589_/* $VF was: spr◐▉ */(byte[] abyte) {
      this.spr_u232B__u258A_/* $VF was: spr⌫▊ */(sprsfp.spr_u252C__u2528_/* $VF was: spr┬┨ */(abyte));
   }

   public abstract BufferedImage spr_u322E__u20DE__u258A_/* $VF was: spr㈮⃞▊ */(sprphja sprphja) throws Exception;

   @Override
   public abstract int spr_u222B__u2518_/* $VF was: spr∫┘ */();

   public abstract byte[] spr_u2013__u2508_/* $VF was: spr–┈ */() throws Exception;

   public void spr_u232B__u258A_/* $VF was: spr⌫▊ */(sprlzia sprlzia) {
      this.spr_u201D_ = sprlzia;
   }

   public static sprlzia spr_u2026__u258A_/* $VF was: spr…▊ */(sprujo sprujo) throws Exception {
      return new sprlzia(sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(16));
   }

   public sprlzia spr_u2103__u2589_/* $VF was: spr℃▉ */() {
      return this.spr_u201D_;
   }

   public sprclja spr_u2525__u2506_/* $VF was: spr┥┆ */() throws Exception {
      switch (this.spr_u2501__u258A_/* $VF was: spr━▊ */()) {
         case 2:

            return sprclja.spr_u25D1__u233A__uFEFF__u2014_/* $VF was: spr◑⌺﻿— */();
         case 3:
            return sprclja.spr_u2155__u233A__uFEFF__u2014_/* $VF was: spr⅕⌺﻿— */();
         case 4:
            return sprclja.spr_u25D1__u233A__uFEFF__u2014_/* $VF was: spr◑⌺﻿— */();
         case 5:
            return sprclja.spr_u06E9__u233A__uFEFF__u2014_/* $VF was: spr۩⌺﻿— */();
         case 6:
            return sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */();
         case 7:
            return sprclja.spr_u25A8__u233A__uFEFF__u2014_/* $VF was: spr▨⌺﻿— */();
         default:
            throw new Exception(sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002`${'~8|#k3.>c6i2.1a%c6zy"));
      }
   }

   public byte[] spr_u215C__u2589_/* $VF was: spr⅜▉ */() {
      return this.spr_u203C_;
   }

   public int spr_u2501__u258A_/* $VF was: spr━▊ */() {
      return (this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2583_/* $VF was: spr▃ */() & 65535) - 61464;
   }

   public abstract void spr_u257A__u258A_/* $VF was: spr╺▊ */(spreen spreen) throws Exception;

   public void spr_u00A9__u258A_/* $VF was: spr©▊ */(byte[] abyte) {
      this.spr_u203C_ = abyte;
   }
}
