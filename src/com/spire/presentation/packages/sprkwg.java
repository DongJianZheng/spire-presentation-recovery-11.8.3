package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class sprkwg extends sprxug {
   public final sprhah spr_u2031_;

   @Override
   public sprbg spr_u233C__u00AC_/* $VF was: spr⌼¬ */(boolean i, int j, byte[] abyte) throws sprtqg {
      return sprhah.spr_u2539__u2326_/* $VF was: spr┹⌦ */(this.spr_u2031_).spr_u233C__u00AC_/* $VF was: spr⌼¬ */((boolean)i, j, abyte);
   }

   @Override
   public sprbg spr_u2593__u2013_/* $VF was: spr▓– */(sproam sproam, spraxg spraxg) throws sprtqg {
      return sprhah.spr_u2157__u2326_/* $VF was: spr⅗⌦ */(this.spr_u2031_).spr_u2018__u232B_/* $VF was: spr‘⌫ */(sproam, spraxg);
   }

   @Override
   public byte[] spr_u2022__u232B_/* $VF was: spr•⌫ */(int i, byte[] abyte, byte[] abyte1) throws sprtqg {
      try {
         if (abyte1 != null && abyte1.length > 0) {
            String s = sprmxg.spr_u250A__u232B_/* $VF was: spr┊⌫ */(i);
            Cipher cipher = sprhah.spr_u2539__u2326_/* $VF was: spr┹⌦ */(this.spr_u2031_)
               .spr_u2121_/* $VF was: spr℡ */(
                  new StringBuilder().insert(0, s).append(sprbim.spr_u2156__u201C_/* $VF was: spr⅖“ */("^'7&^*\u001e4\u0010\u0000\u0015\r\u001f\u0003")).toString()
               );
            byte b0 = 2;
            SecretKeySpec secretkeyspec = new SecretKeySpec(abyte, s);
            byte[] abyte4 = new byte[cipher.getBlockSize()];
            boolean flag1 = true;
            cipher.init(2, secretkeyspec, new IvParameterSpec(abyte4));
            return cipher.doFinal(abyte1);
         } else {
            byte[] abyte3 = new byte[abyte.length + 1];
            boolean flag = true;
            byte[] abyte2 = abyte3;
            abyte2[0] = (byte)i;
            System.arraycopy(abyte, 0, abyte2, 1, abyte.length);
            return abyte2;
         }
      } catch (Exception exception) {
         throw new sprtqg(sprdqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r#+>8/!4&{:>+4>>:2&<h(-(;2'5h2&='"), exception);
      }
   }

   @Override
   public byte[] spr_u2525__u232B_/* $VF was: spr┥⌫ */(sprjem sprjem, byte[] abyte) throws sprtqg {
      if (sprjem.spr_u201D_/* $VF was: spr” */() < 5) {
         throw new sprtqg(
            sprbim.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\"/47:D\u0001\u0005\u0012\u000f\u0014\u0010Q)$7%D\u0013\u0001Q\u0012\u0014\u0016\u0002\r\u001e\nQQQ\u000b\u0003D\u001d\u0005\u0005\u0001\u0003J"
            )
         );
      }

      byte[] abyte1 = sprjem.spr_u2533__u2476_/* $VF was: spr┳⑶ */();
      byte[] abyte7 = new byte[sprycm.spr_u232D__u2476_/* $VF was: spr⌭⑶ */(sprjem.spr_u2502__u2500_/* $VF was: spr│─ */())];
      boolean flag = true;
      byte[] abyte2 = abyte7;
      sprjzk sprjzk = new sprjzk(new sprohl());
      sprjzk.spr_u2590__u2013_/* $VF was: spr▐– */(new sprivk(abyte, null, abyte1));
      sprjzk.spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(abyte2, 0, abyte2.length);
      SecretKeySpec secretkeyspec = new SecretKeySpec(abyte2, sprmxg.spr_u250A__u232B_/* $VF was: spr┊⌫ */(sprjem.spr_u2502__u2500_/* $VF was: spr│─ */()));
      Cipher cipher = sprhah.spr_u2157__u2326_/* $VF was: spr⅗⌦ */(this.spr_u2031_)
         .spr_u2529__u2326_/* $VF was: spr┩⌦ */(sprjem.spr_u2502__u2500_/* $VF was: spr│─ */(), sprjem.spr_u2247__u2013_/* $VF was: spr≇– */());
      short short1 = 128;
      byte[] abyte3 = sprjem.spr_u2504__u2500_/* $VF was: spr┄─ */();
      byte[] abyte4 = sprjem.spr_u21AE__u2476_/* $VF was: spr↮⑶ */();
      byte[] abyte5 = sprjem.spr_u25A6__u2476_/* $VF was: spr▦⑶ */();
      abyte7 = new byte[abyte5.length + abyte3.length];
      flag = true;
      byte[] abyte6 = abyte7;
      System.arraycopy(abyte5, 0, abyte6, 0, abyte5.length);
      System.arraycopy(abyte3, 0, abyte6, abyte5.length, abyte3.length);

      try {
         sprjug.spr_u2042__u232B_/* $VF was: spr⁂⌫ */(cipher, secretkeyspec, 2, abyte4, short1, abyte1);
         return cipher.doFinal(abyte6, 0, abyte6.length);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprtqg(
            new StringBuilder().insert(0, sprdqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("=5)9$>h/'{'+-5h(<)-:%ah")).append(generalsecurityexception.getMessage()).toString()
         );
      }
   }

   public sprkwg(sprhah sprhah, char[] achar, sprth sprth) {
      super(achar, sprth);
      this.spr_u2031_ = sprhah;
   }

   @Override
   public sprbg spr_u2579__u2013_/* $VF was: spr╹– */(sprojm sprojm, spraxg spraxg) throws sprtqg {
      return sprhah.spr_u2157__u2326_/* $VF was: spr⅗⌦ */(this.spr_u2031_).spr_u2031__u232B_/* $VF was: spr‱⌫ */(sprojm, spraxg);
   }
}
