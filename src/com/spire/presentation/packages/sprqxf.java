package com.spire.presentation.packages;

public class sprqxf {
   private static final short spr_u201C_ = -32640;
   private static final int spr_u2018_ = 23;
   private static final int spr_u2020_ = 22;
   public static final int spr_u2026_ = -3;
   public static final short spr_u203C_ = -32383;
   public static final int spr_u201D_ = 32;
   private static final int spr_u2031_ = 20;

   public static sprqdg spr_u322D__u20DF__u2243_/* $VF was: spr㈭⃟≃ */(sprxag sprxag) {
      byte[] abyte = spr_u232B__u224B_/* $VF was: spr⌫≋ */(
         sprxag.spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */(), sprxag.spr_u2120__u2243_/* $VF was: spr℠≃ */(), sprxag.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprxag.spr_u215E__uFE34_/* $VF was: spr⅞︴ */()
      );
      return new sprqdg(sprxag.spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */(), sprxag.spr_u2120__u2243_/* $VF was: spr℠≃ */(), sprxag.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), abyte);
   }

   public static sprycg spr_u2532__u224B_/* $VF was: spr┲≋ */(sprxag sprxag, byte[] abyte, byte[] abyte1) {
      sprsuf sprsufx;
      sprsuf sprsufx__local21_14 = sprsufx = sprxag.spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */();
      int i = sprsufx__local21_14.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      int j = sprsufx__local21_14.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      int k = sprsufx__local21_14.spr_u2521__u203B_/* $VF was: spr┡※ */();
      byte[] abyte4 = new byte[j * i];
      boolean flag = true;
      byte[] abyte2 = abyte4;
      sprgf sprgf = sprieg.spr_u2121__u224B_/* $VF was: spr℡≋ */(sprsufx__local21_14);
      sprnuf sprnuf = sprxag.spr_u2581__u2243_/* $VF was: spr▁≃ */();
      int l = spr_u25A4__u2243_/* $VF was: spr▤≃ */(abyte, i, sprsufx__local21_14);
      abyte[i] = (byte)(l >>> 8 & 0xFF);
      abyte[i + 1] = (byte)l;
      byte[] abyte3 = sprutf.spr_u215D__u224B_/* $VF was: spr⅝≋ */()
         .spr_u215C__u224B_/* $VF was: spr⅜≋ */(sprxag.spr_u2120__u2243_/* $VF was: spr℠≃ */())
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(sprxag.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */())
         .spr_u2444__u224B_/* $VF was: spr⑄≋ */(0, 23 + i)
         .spr_u2535__u2013_/* $VF was: spr┵– */();
      int i2 = 0;
      sprnuf.spr_u2582__u224B_/* $VF was: spr▂≋ */(0);

      for (int i1 = 0; i2 < j; i2 = i1) {
         sprpxe.spr_u2030__u222D_/* $VF was: spr‰∭ */((short)i1, abyte3, 20);
         sprnuf.spr_u2156__u2243_/* $VF was: spr⅖≃ */(abyte3, i1 < j - 1, 23);
         int j1 = spr_u257E__u224B_/* $VF was: spr╾≋ */(abyte, i1, k);

         int k1;
         for (int l1 = k1 = 0; l1 < j1; l1 = k1) {
            abyte3[22] = (byte)k1;
            k1++;
            sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, 23 + i);
            sprgf.spr_u257E_/* $VF was: spr╾ */(abyte3, 23);
         }

         System.arraycopy(abyte3, 23, abyte2, i * i1++, i);
      }

      return new sprycg(sprsufx__local21_14, abyte1, abyte2);
   }

   public static byte[] spr_u2545__u2243_/* $VF was: spr╅≃ */(sprqdg sprqdg, sprycg sprycg, byte[] abyte) {
      sprvcg sprvcg = sprqdg.spr_u2546__u224B_/* $VF was: spr╆≋ */(sprycg);
      sprpag.spr_u2586__u224B_/* $VF was: spr▆≋ */(abyte, sprvcg);
      return spr_u252F__u224B_/* $VF was: spr┯≋ */(sprvcg);
   }

   public static boolean spr_u258B__u2243_/* $VF was: spr▋≃ */(sprqdg sprqdg, sprycg sprycg, byte[] abyte, boolean i) throws sprttf {
      if (!sprycg.spr_u2583_/* $VF was: spr▃ */().equals(sprqdg.spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */())) {
         throw new sprttf(
            sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "(\u0013:\n1\u0005x\r=\u001fx\u00076\u0002x\u00151\u00016\u0007,\u0013*\u0003x\t,\u0015x\u0012!\u0016=\u0015x\u00027F6\t,F5\u0007,\u00050"
            )
         );
      } else {
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(spr_u2545__u2243_/* $VF was: spr╅≃ */(sprqdg, sprycg, abyte), sprqdg.spr_u2522__u2046_/* $VF was: spr┢⁆ */());
      }
   }

   public static byte[] spr_u232B__u224B_/* $VF was: spr⌫≋ */(sprsuf sprsuf, byte[] abyte, int i, byte[] abyte1) {
      sprgf sprgfx = sprieg.spr_u2121__u224B_/* $VF was: spr℡≋ */(sprsuf);
      byte[] abyte2 = sprutf.spr_u215D__u224B_/* $VF was: spr⅝≋ */()
         .spr_u215C__u224B_/* $VF was: spr⅜≋ */(abyte)
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(i)
         .spr_u258D__u224B_/* $VF was: spr▍≋ */(-32640)
         .spr_u2444__u224B_/* $VF was: spr⑄≋ */(0, 22)
         .spr_u2535__u2013_/* $VF was: spr┵– */();
      sprgfx.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
      sprgf sprgfx__local87_13 = sprieg.spr_u2121__u224B_/* $VF was: spr℡≋ */(sprsuf);
      byte[] abyte3 = sprutf.spr_u215D__u224B_/* $VF was: spr⅝≋ */()
         .spr_u215C__u224B_/* $VF was: spr⅜≋ */(abyte)
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(i)
         .spr_u2444__u224B_/* $VF was: spr⑄≋ */(0, 23 + sprgfx__local87_13.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */())
         .spr_u2535__u2013_/* $VF was: spr┵– */();
      sprnuf sprnuf = new sprnuf(abyte, abyte1, sprieg.spr_u2121__u224B_/* $VF was: spr℡≋ */(sprsuf));
      sprnuf.spr_u2247__u224B_/* $VF was: spr≇≋ */(i);
      sprnuf.spr_u2582__u224B_/* $VF was: spr▂≋ */(0);
      int j = sprsuf.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      int k = sprsuf.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      int l = (1 << sprsuf.spr_u2521__u203B_/* $VF was: spr┡※ */()) - 1;

      int i1;
      for (int l1 = i1 = 0; l1 < j; l1 = i1) {
         sprnuf.spr_u2156__u2243_/* $VF was: spr⅖≃ */(abyte3, i1 < j - 1, 23);
         sprpxe.spr_u2030__u222D_/* $VF was: spr‰∭ */((short)i1, abyte3, 20);

         int j1;
         for (int k1 = j1 = 0; k1 < l; k1 = j1) {
            abyte3[22] = (byte)j1;
            sprgfx__local87_13.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
            j1++;
            sprgfx__local87_13.spr_u257E_/* $VF was: spr╾ */(abyte3, 23);
         }

         i1++;
         sprgfx__local87_13.spr_u2449_/* $VF was: spr⑉ */(abyte3, 23, k);
      }

      byte[] abyte5 = new byte[sprgfx__local87_13.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte4 = abyte5;
      sprgfx__local87_13.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
      return abyte4;
   }

   public static int spr_u257E__u224B_/* $VF was: spr╾≋ */(byte[] abyte, int i, int j) {
      int k = i * j / 8;
      int l = 8 / j;
      int i1 = j * (~i & l - 1);
      int j1 = (1 << j) - 1;
      return abyte[k] >>> i1 & j1;
   }

   public static byte[] spr_u252F__u224B_/* $VF was: spr┯≋ */(sprvcg sprvcg) {
      sprqdg sprqdg;
      sprsuf sprsufx = (sprqdg = sprvcg.spr_u2157_/* $VF was: spr⅗ */()).spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */();
      Object object;
      sprycg sprycg;
      sprsuf sprsufx__local137_14 = sprsufx;
      if ((object = sprvcg.spr_u2046_/* $VF was: spr⁆ */()) instanceof sprlyf) {
         sprycg = ((sprlyf)object).spr_u2102__u224B_/* $VF was: sprℂ≋ */();
      } else {
         sprycg = (sprycg)object;
      }

      int i = sprsufx__local137_14.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      int j = sprsufx__local137_14.spr_u2521__u203B_/* $VF was: spr┡※ */();
      int k = sprsufx__local137_14.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      byte[] abyte = sprvcg.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      int l = spr_u25A4__u2243_/* $VF was: spr▤≃ */(abyte, i, sprsufx__local137_14);
      abyte[i] = (byte)(l >>> 8 & 0xFF);
      abyte[i + 1] = (byte)l;
      byte[] abyte1 = sprqdg.spr_u2120__u2243_/* $VF was: spr℠≃ */();
      int i1 = sprqdg.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      sprgf sprgfx = sprieg.spr_u2121__u224B_/* $VF was: spr℡≋ */(sprsufx__local137_14);
      sprpag.spr_u2586__u224B_/* $VF was: spr▆≋ */(abyte1, sprgfx);
      sprpag.spr_u2120__u224B_/* $VF was: spr℠≋ */(i1, sprgfx);
      sprpag.spr_u2551__u224B_/* $VF was: spr║≋ */((short)-32640, sprgfx);
      byte[] abyte2 = sprutf.spr_u215D__u224B_/* $VF was: spr⅝≋ */()
         .spr_u215C__u224B_/* $VF was: spr⅜≋ */(abyte1)
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(i1)
         .spr_u2444__u224B_/* $VF was: spr⑄≋ */(0, 23 + i)
         .spr_u2535__u2013_/* $VF was: spr┵– */();
      int j1 = (1 << j) - 1;
      byte[] abyte3 = sprycg.spr_u3181_();
      sprgf sprgfx__local166_13 = sprieg.spr_u2121__u224B_/* $VF was: spr℡≋ */(sprsufx__local137_14);

      int k1;
      for (int i2 = k1 = 0; i2 < k; i2 = k1) {
         sprpxe.spr_u2030__u222D_/* $VF was: spr‰∭ */((short)k1, abyte2, 20);
         System.arraycopy(abyte3, k1 * i, abyte2, 23, i);

         int l1;
         for (int j2 = l1 = spr_u257E__u224B_/* $VF was: spr╾≋ */(abyte, k1, j); j2 < j1; j2 = l1) {
            abyte2[22] = (byte)l1;
            l1++;
            sprgfx__local166_13.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, 23 + i);
            sprgfx__local166_13.spr_u257E_/* $VF was: spr╾ */(abyte2, 23);
         }

         k1++;
         sprgfx__local166_13.spr_u2449_/* $VF was: spr⑉ */(abyte2, 23, i);
      }

      byte[] abyte5 = new byte[i];
      boolean flag = true;
      byte[] abyte4 = abyte5;
      sprgfx__local166_13.spr_u257E_/* $VF was: spr╾ */(abyte4, 0);
      return abyte4;
   }

   public static int spr_u25A4__u2243_/* $VF was: spr▤≃ */(byte[] abyte, int i, sprsuf sprsuf) {
      int j = 0;
      int k = sprsuf.spr_u2521__u203B_/* $VF was: spr┡※ */();
      int l = (1 << k) - 1;

      int i1;
      for (int j1 = i1 = 0; j1 < i * 8 / sprsuf.spr_u2521__u203B_/* $VF was: spr┡※ */(); j1 = i1) {
         j1 = j + l;
         int k1 = i1;
         int l1 = sprsuf.spr_u2521__u203B_/* $VF was: spr┡※ */();
         i1++;
         j = j1 - spr_u257E__u224B_/* $VF was: spr╾≋ */(abyte, k1, l1);
      }

      return j << sprsuf.spr_u2449__u224B_/* $VF was: spr⑉≋ */();
   }

   public static sprycg spr_u2582__u2243_/* $VF was: spr▂≃ */(sprgzf sprgzf, sprxag sprxag, byte[][] abyte, byte[] abyte1, boolean i) {
      byte[] abyte4 = new byte[34];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      byte[] abyte2;
      sprxag sprxagx;
      if (!i) {
         sprvcg sprvcg = sprxag.spr_u233A__u224B_/* $VF was: spr⌺≋ */(sprgzf, abyte);
         sprpag.spr_u2103__u224B_/* $VF was: spr℃≋ */(abyte1, 0, abyte1.length, sprvcg);
         abyte2 = sprvcg.spr_u2532__u00AC_/* $VF was: spr┲¬ */();
         abyte3 = sprvcg.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
         sprxagx = sprxag;
      } else {
         sprxagx = sprxag;
         int j;
         byte[] abyte5 = new byte[j = sprxag.spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */()];
         boolean flag1 = true;
         abyte2 = abyte5;
         System.arraycopy(abyte1, 0, abyte3, 0, j);
      }

      return spr_u2532__u224B_/* $VF was: spr┲≋ */(sprxagx, abyte3, abyte2);
   }
}
