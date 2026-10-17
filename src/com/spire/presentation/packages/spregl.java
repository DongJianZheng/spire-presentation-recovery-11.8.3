package com.spire.presentation.packages;

public class spregl implements spryy {
   private spruml spr_u201D_ = new spruml();
   private sprwvk spr_u2031_ = new sprwvk();

   @Override
   public byte[] spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(byte[] abyte, int i, int j) throws sprull {
      byte[] abyte4 = new byte[j - this.spr_u2031_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte, i, abyte1, 0);
      this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte, i + 8, abyte1, 8);
      this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte, i + 16, abyte1, 16);
      this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte, i + 24, abyte1, 24);
      byte[] abyte6 = new byte[this.spr_u2031_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag2 = true;
      byte[] abyte2 = abyte6;
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      byte[] abyte5 = new byte[this.spr_u2031_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag1 = true;
      byte[] abyte3 = abyte5;
      System.arraycopy(abyte, i + j - 4, abyte3, 0, this.spr_u2031_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */());
      if (!sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte2, abyte3)) {
         throw new IllegalStateException(spradda.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0017oVa\u001f\u007f\u001bm\u0002o\u001e"));
      } else {
         return abyte1;
      }
   }

   @Override
   public byte[] spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(byte[] abyte, int i, int j) {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
      byte[] abyte2 = new byte[j + this.spr_u2031_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte, i, abyte1, 0);
      this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte, i + 8, abyte1, 8);
      this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte, i + 16, abyte1, 16);
      this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte, i + 24, abyte1, 24);
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, j);
      return abyte1;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (sprbj instanceof sprbgk) {
         sprbgk sprbgk;
         sprbj = (sprbgk = (sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
      }

      sprknk sprknk = (sprknk)sprbj;
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprknk.spr_u25D1_/* $VF was: spr◑ */());
      this.spr_u2031_.spr_u2547__u2013_/* $VF was: spr╇– */(new sprkpk(sprknk.spr_u25D1_/* $VF was: spr◑ */(), sprknk.spr_u250A__u233E_/* $VF was: spr┊⌾ */()));
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("?j+qJ\u001dI\u0011Or\nD\b");
   }
}
