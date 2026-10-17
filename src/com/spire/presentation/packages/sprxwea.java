package com.spire.presentation.packages;

import java.awt.Color;

public class sprxwea extends sprvuea {
   private byte spr_u203C_;
   private byte spr_u201D_;
   private byte spr_u2031_;

   @Override
   public void spr_u2556__u00B6__uFEFF__u2014_/* $VF was: spr╖¶﻿— */() {
      this.spr_u201D_ = this.spr_u203C_ = 0;
      this.spr_u2031_ = 0;
   }

   @Override
   public void spr_u25A0__u00A7__uFEFF__u2014_/* $VF was: spr■§﻿— */(byte[] abyte, int i, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         this.spr_u203C_ = (byte)((abyte[i] & 255) + (this.spr_u203C_ & 255));
         this.spr_u201D_ = (byte)((abyte[i + 1] & 255) + (this.spr_u201D_ & 255));
         this.spr_u2031_ = (byte)((abyte[i + 2] & 255) + (this.spr_u2031_ & 255));
         l++;
         i += this.spr_u2031_;
      }
   }

   @Override
   public void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         this.spr_u203C_ = (byte)((abyte[i] & 255) + (this.spr_u203C_ & 255));
         byte b0 = (byte)(0.5 + 100.0 * (this.spr_u203C_ & 0xFF) / 255.0);
         this.spr_u201D_ = (byte)((abyte[i + 1] & 255) + (this.spr_u201D_ & 255));
         this.spr_u2031_ = (byte)((abyte[i + 2] & 255) + (this.spr_u2031_ & 255));
         byte[] abyte2 = new byte[3];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         abyte2 = new byte[3];
         flag = true;
         abyte2[0] = b0;
         abyte2[1] = this.spr_u201D_;
         abyte2[2] = this.spr_u2031_;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, 3);
         Color color = super.spr_u2539__u00A7__uFEFF__u2014_/* $VF was: spr┹§﻿— */(abyte1[0], abyte1[1], abyte1[2]);
         aint[aint1[0]++] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(color);
         l++;
         i += this.spr_u2031_;
      }
   }

   public sprxwea(int i, int j, int k, sprcrfa sprcrfa) {
      super(i, j, k, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
   }
}
