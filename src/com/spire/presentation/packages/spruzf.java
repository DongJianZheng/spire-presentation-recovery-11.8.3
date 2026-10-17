package com.spire.presentation.packages;

@sprtea
public class spruzf {
   public static final short spr_u201D_ = -32126;
   public static final short spr_u2031_ = -31869;

   public static spriyf spr_u2533__u224B_/* $VF was: spr┳≋ */(sprgzf sprgzf, sprsuf sprsuf, int i, byte[] abyte, byte[] abyte1) throws IllegalArgumentException {
      if (abyte1 != null && abyte1.length >= sprgzf.spr_u21AE__u2042_/* $VF was: spr↮⁂ */()) {
         int j = 1 << sprgzf.spr_u2507__u2046_/* $VF was: spr┇⁆ */();
         return new spriyf(sprgzf, sprsuf, i, abyte, j, abyte1);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprvei.spr_u2156__u201C_/* $VF was: spr⅖“ */("t<i'& c6bso &?c usr;g=&")).append(sprgzf.spr_u21AE__u2042_/* $VF was: spr↮⁂ */()).toString()
         );
      }
   }

   public static boolean spr_u00AE__u224B_/* $VF was: spr®≋ */(sprbxf sprbxf, sprvcg sprvcg) {
      sprlyf sprlyfx;
      sprlyf sprlyfx__local21_14 = sprlyfx = (sprlyf)sprvcg.spr_u2046_/* $VF was: spr⁆ */();
      sprgzf sprgzf;
      int i = (sprgzf = sprlyfx__local21_14.spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */()).spr_u2507__u2046_/* $VF was: spr┇⁆ */();
      byte[][] abyte = sprlyfx__local21_14.spr_u3181_();
      byte[] abyte1 = sprqxf.spr_u252F__u224B_/* $VF was: spr┯≋ */(sprvcg);
      int j = (1 << i) + sprlyfx__local21_14.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      byte[] abyte2 = sprbxf.spr_u2120__u2243_/* $VF was: spr℠≃ */();
      sprgf sprgfx;
      sprgf sprgfx__local29_13 = sprgfx = sprieg.spr_u251E__u224B_/* $VF was: spr┞≋ */(sprgzf);
      byte[] abyte5 = new byte[sprgfx__local29_13.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte3 = abyte5;
      sprgfx__local29_13.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
      sprpag.spr_u2120__u224B_/* $VF was: spr℠≋ */(j, sprgfx__local29_13);
      sprpag.spr_u2551__u224B_/* $VF was: spr║≋ */((short)-32126, sprgfx__local29_13);
      sprgfx__local29_13.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      sprgfx__local29_13.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
      int k = 0;

      while (j > 1) {
         int l;
         if ((j & 1) == 1) {
            sprgfx__local29_13.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
            sprpag.spr_u2120__u224B_/* $VF was: spr℠≋ */(j / 2, sprgfx__local29_13);
            sprpag.spr_u2551__u224B_/* $VF was: spr║≋ */((short)-31869, sprgfx__local29_13);
            sprgfx__local29_13.spr_u2449_/* $VF was: spr⑉ */(abyte[k], 0, abyte[k].length);
            sprgfx__local29_13.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
            l = j;
            sprgfx__local29_13.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
         } else {
            sprgfx__local29_13.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
            sprpag.spr_u2120__u224B_/* $VF was: spr℠≋ */(j / 2, sprgfx__local29_13);
            sprpag.spr_u2551__u224B_/* $VF was: spr║≋ */((short)-31869, sprgfx__local29_13);
            sprgfx__local29_13.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
            sprgfx__local29_13.spr_u2449_/* $VF was: spr⑉ */(abyte[k], 0, abyte[k].length);
            l = j;
            sprgfx__local29_13.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
         }

         k++;
         j = l / 2;
         if (k == abyte.length && j > 1) {
            return false;
         }
      }

      byte[] abyte4 = abyte3;
      return sprbxf.spr_u25CF__u224B_/* $VF was: spr●≋ */(abyte4);
   }

   public static boolean spr_u2544__u224B_/* $VF was: spr╄≋ */(sprbxf sprbxf, sprlyf sprlyf, byte[] abyte) {
      sprvcg sprvcg = sprbxf.spr_u258C__u2243_/* $VF was: spr▌≃ */(sprlyf);
      sprpag.spr_u2586__u224B_/* $VF was: spr▆≋ */(abyte, sprvcg);
      return spr_u00AE__u224B_/* $VF was: spr®≋ */(sprbxf, sprvcg);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 << 3 ^ 2 ^ 5;
      int k1 = (2 ^ 5) << 4 ^ 2 ^ 5;
      int l1 = 1 << 3 ^ 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static sprlyf spr_u2019__u224B_/* $VF was: spr’≋ */(sprvcg sprvcg) {
      sprycg sprycg = sprqxf.spr_u2532__u224B_/* $VF was: spr┲≋ */(
         sprvcg.spr_u25D1__u2042_/* $VF was: spr◑⁂ */(), sprvcg.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprvcg.spr_u2532__u00AC_/* $VF was: spr┲¬ */()
      );
      return new sprlyf(
         sprvcg.spr_u25D1__u2042_/* $VF was: spr◑⁂ */().spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprycg, sprvcg.spr_u258E__u222F_/* $VF was: spr▎∯ */(), sprvcg.spr_u233C__u224B_/* $VF was: spr⌼≋ */()
      );
   }

   public static boolean spr_u2506__u224B_/* $VF was: spr┆≋ */(sprbxf sprbxf, byte[] abyte, byte[] abyte1) {
      sprvcg sprvcg = sprbxf.spr_u2121__u2013_/* $VF was: spr℡– */(abyte);
      sprpag.spr_u2586__u224B_/* $VF was: spr▆≋ */(abyte1, sprvcg);
      return spr_u00AE__u224B_/* $VF was: spr®≋ */(sprbxf, sprvcg);
   }

   public static sprlyf spr_u257B__u2243_/* $VF was: spr╻≃ */(spriyf spriyf, byte[] abyte) {
      sprvcg sprvcg;
      (sprvcg = spriyf.spr_u06E9__u00AC_/* $VF was: spr۩¬ */()).spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      return spr_u2019__u224B_/* $VF was: spr’≋ */(sprvcg);
   }
}
