package com.spire.presentation.packages;

public class spratg extends sprxug {
   @Override
   public sprbg spr_u233C__u00AC_/* $VF was: spr⌼¬ */(boolean i, int j, byte[] abyte) throws sprtqg {
      sprmr sprmr = sprczg.spr_u233A__u2326_/* $VF was: spr⌺⌦ */(j);
      return sprrxg.spr_u253A__u232B_/* $VF was: spr┺⌫ */((boolean)i, sprmr, abyte);
   }

   @Override
   public byte[] spr_u2525__u232B_/* $VF was: spr┥⌫ */(sprjem sprjem, byte[] abyte) throws sprtqg {
      if (sprjem.spr_u201D_/* $VF was: spr” */() < 5) {
         throw new sprtqg(sprgbo.spr_u2156__u201C_/* $VF was: spr⅖“ */("jO|Wr$IeZo\\p\u0019IlWm$[a\u0019r\\vJmVj\u00191\u0019kK$UeMaK*"));
      }

      byte[] abyte1 = sprjem.spr_u2533__u2476_/* $VF was: spr┳⑶ */();
      byte[] abyte7 = new byte[sprycm.spr_u232D__u2476_/* $VF was: spr⌭⑶ */(sprjem.spr_u2502__u2500_/* $VF was: spr│─ */())];
      boolean flag = true;
      byte[] abyte2 = abyte7;
      sprjzk sprjzk = new sprjzk(new sprohl());
      sprjzk.spr_u2590__u2013_/* $VF was: spr▐– */(new sprivk(abyte, null, abyte1));
      sprjzk.spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(abyte2, 0, abyte2.length);
      sprtpk sprtpk = new sprtpk(abyte2);
      sprzu sprzu = sprlxg.spr_u2529__u2326_/* $VF was: spr┩⌦ */(sprjem.spr_u2502__u2500_/* $VF was: spr│─ */(), sprjem.spr_u2247__u2013_/* $VF was: spr≇– */());
      short short1 = 128;
      byte[] abyte3 = sprjem.spr_u2504__u2500_/* $VF was: spr┄─ */();
      byte[] abyte4 = sprjem.spr_u21AE__u2476_/* $VF was: spr↮⑶ */();
      byte[] abyte5 = sprjem.spr_u25A6__u2476_/* $VF was: spr▦⑶ */();
      sprtxk sprtxk = new sprtxk(sprtpk, short1, abyte4, sprjem.spr_u2533__u2476_/* $VF was: spr┳⑶ */());
      sprzu.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprtxk);
      abyte7 = new byte[sprzu.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(abyte5.length + abyte3.length)];
      flag = true;
      byte[] abyte6 = abyte7;
      int i;
      i = (i = sprzu.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte5, 0, abyte5.length, abyte6, 0)) + sprzu.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte3, 0, abyte3.length, abyte6, i);

      try {
         sprzu.spr_u257E_/* $VF was: spr╾ */(abyte6, i);
         return abyte6;
      } catch (sprull sprull) {
         throw new sprtqg(sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\">?-.453z/?>5+?/33=})8).324}33<2"), sprull);
      }
   }

   @Override
   public sprbg spr_u2579__u2013_/* $VF was: spr╹– */(sprojm sprojm, spraxg spraxg) throws sprtqg {
      return sprlxg.spr_u2031__u232B_/* $VF was: spr‱⌫ */(sprojm, spraxg);
   }

   @Override
   public sprbg spr_u2593__u2013_/* $VF was: spr▓– */(sproam sproam, spraxg spraxg) throws sprtqg {
      return sprlxg.spr_u2018__u232B_/* $VF was: spr‘⌫ */(sproam, spraxg);
   }

   public spratg(char[] achar, sprcvg sprcvg) {
      super(achar, sprcvg);
   }

   @Override
   public byte[] spr_u2022__u232B_/* $VF was: spr•⌫ */(int i, byte[] abyte, byte[] abyte1) throws sprtqg {
      try {
         if (abyte1 != null && abyte1.length > 0) {
            sprmr sprmr = sprczg.spr_u233A__u2326_/* $VF was: spr⌺⌦ */(i);
            byte[] abyte6 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
            boolean flag2 = true;
            sprirk sprirk = sprrxg.spr_u222F__u232B_/* $VF was: spr∯⌫ */(false, sprmr, abyte, abyte6);
            byte[] abyte4 = new byte[abyte1.length];
            boolean flag = true;
            byte[] abyte3 = abyte4;
            int j = sprirk.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte1, 0, abyte1.length, abyte3, 0);
            j += sprirk.spr_u257E_/* $VF was: spr╾ */(abyte3, j);
            return abyte3;
         } else {
            byte[] abyte5 = new byte[abyte.length + 1];
            boolean flag1 = true;
            byte[] abyte2 = abyte5;
            abyte2[0] = (byte)i;
            System.arraycopy(abyte, 0, abyte2, 1, abyte.length);
            return abyte2;
         }
      } catch (Exception exception) {
         throw new sprtqg(sprgbo.spr_u2156__u201C_/* $VF was: spr⅖“ */("AAg\\tMmVj\u0019v\\gVr\\vPj^$JaJwPkW$Pj_k"), exception);
      }
   }
}
