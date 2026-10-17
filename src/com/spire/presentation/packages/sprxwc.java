package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Hashtable;

public abstract class sprxwc extends sprczc {
   public byte[] spr_u203C_;
   public byte[] spr_u201D_;
   /** @deprecated */
   public static final Integer spr_u2031_ = sprnad.spr_u2031_;

   public sprxwc(byte[] abyte, byte[] abyte1) {
      this.spr_u203C_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u201D_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte1);
   }

   @Override
   public com.spire.presentation.packages.sprmc spr_u2531_() throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprczc)(this)).spr_u2031_;
      switch (recoveredValue0) {
         case 49178: case 49179: case 49180: {
         com.spire.presentation.packages.sprxwc recoveredValue1 = (com.spire.presentation.packages.sprxwc)(this);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprxwc recoveredValue3 = (com.spire.presentation.packages.sprxwc)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprye recoveredValue4 = ((com.spire.presentation.packages.sprczc)(recoveredValue1)).spr_u203C_;
               com.spire.presentation.packages.sprxc recoveredValue5 = ((com.spire.presentation.packages.sprczc)(recoveredValue1)).spr_u00B6_;
               com.spire.presentation.packages.sprmc recoveredValue6 = ((com.spire.presentation.packages.sprye)(recoveredValue4)).spr_u2530_((com.spire.presentation.packages.sprsc)(recoveredValue5), (int)(7), (int)(2));
               return (com.spire.presentation.packages.sprmc)(recoveredValue6);
            }
         }
         }
         case 49181: case 49182: case 49183: {
         com.spire.presentation.packages.sprye recoveredValue7 = ((com.spire.presentation.packages.sprczc)(this)).spr_u203C_;
         com.spire.presentation.packages.sprxc recoveredValue8 = ((com.spire.presentation.packages.sprczc)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprmc recoveredValue9 = ((com.spire.presentation.packages.sprye)(recoveredValue7)).spr_u2530_((com.spire.presentation.packages.sprsc)(recoveredValue8), (int)(8), (int)(2));
         return (com.spire.presentation.packages.sprmc)(recoveredValue9);
         }
         case 49184: case 49185: case 49186: {
         com.spire.presentation.packages.sprye recoveredValue10 = ((com.spire.presentation.packages.sprczc)(this)).spr_u203C_;
         com.spire.presentation.packages.sprxc recoveredValue11 = ((com.spire.presentation.packages.sprczc)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprmc recoveredValue12 = ((com.spire.presentation.packages.sprye)(recoveredValue10)).spr_u2530_((com.spire.presentation.packages.sprsc)(recoveredValue11), (int)(9), (int)(2));
         return (com.spire.presentation.packages.sprmc)(recoveredValue12);
         }
         default: {
         com.spire.presentation.packages.spryad recoveredValue14 = new com.spire.presentation.packages.spryad((short)((short)(80)));
         throw recoveredValue14;
         }
      }
   }

   @Override
   public void spr_u203B__uFEFF__u2014_/* $VF was: spr※﻿— */(Hashtable hashtable) throws IOException {
      if (!sprzsc.spr_u2026__uFE34_/* $VF was: spr…︴ */(hashtable, sprnad.spr_u2031_, (short)47)) {
      }
   }

   @Override
   public sproc spr_u2590__uFEFF__u2014_/* $VF was: spr▐﻿— */() throws IOException {
      switch (this.spr_u2031_) {
         case 49178:
         case 49181:
         case 49184:

            return this.spr_u2521__uFE34_/* $VF was: spr┡︴ */(21);
         case 49179:
         case 49182:
         case 49185:
            return this.spr_u2521__uFE34_/* $VF was: spr┡︴ */(23);
         case 49180:
         case 49183:
         case 49186:
            return this.spr_u2521__uFE34_/* $VF was: spr┡︴ */(22);
         default:
            throw new spryad((short)80);
      }
   }

   public sproc spr_u2521__uFE34_/* $VF was: spr┡︴ */(int i) {
      return new sprdvc(i, this.spr_u201C_, this.spr_u203C_, this.spr_u201D_);
   }

   public sprxwc(sprye sprye, byte[] abyte, byte[] abyte1) {
      super(sprye);
      this.spr_u203C_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u201D_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte1);
   }

   @Override
   public Hashtable spr_u2538_/* $VF was: spr┸ */() throws IOException {
      Hashtable hashtable = sprbcd.spr_u25A4__u2023_/* $VF was: spr▤‣ */(super.spr_u2538_/* $VF was: spr┸ */());
      sprnad.spr_u252A__u2023_/* $VF was: spr┪‣ */(hashtable, this.spr_u203C_);
      return hashtable;
   }

   @Override
   public int[] spr_u257F_/* $VF was: spr╿ */() {
      int[] aint = new int[1];
      boolean flag = true;
      aint[0] = 49182;
      return aint;
   }
}
