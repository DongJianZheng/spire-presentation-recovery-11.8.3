package com.spire.presentation.packages;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class sprvah {
   private final sprcyg spr_u2031_;

   public static byte[][] spr_u253C__u232B_/* $VF was: spr┼⌫ */(int i, int j, byte[] abyte, byte[] abyte1, byte[] abyte2) throws sprtqg {
      sprivk sprivk = new sprivk(abyte, abyte1, abyte2);
      sprjzk sprjzk = new sprjzk(new sprohl());
      sprjzk.spr_u2590__u2013_/* $VF was: spr▐– */(sprivk);
      int k = sprycm.spr_u232D__u2476_/* $VF was: spr⌭⑶ */(j);
      int l = sprsgm.spr_u2591__u2476_/* $VF was: spr░⑶ */(i);
      byte[] abyte5 = new byte[k + l - 8];
      boolean flag1 = true;
      byte[] abyte3 = abyte5;
      sprjzk.spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(abyte3, 0, abyte3.length);
      byte[][] abyte4 = new byte[2][];
      boolean flag = true;
      abyte4[0] = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte3, 0, k);
      abyte4[1] = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte3, k, k + l);
      return abyte4;
   }

   public static long spr_u00AE__u232B_/* $VF was: spr®⌫ */(int i) {
      return 1L << i + 6;
   }

   public Cipher spr_u2529__u2326_/* $VF was: spr┩⌦ */(int i, int j) throws sprtqg {
      if (i != 7 && i != 8 && i != 9) {
         throw new sprtqg(
            spryzha.spr_u2156__u201C_/* $VF was: spr⅖“ */("^)^(?\u0003q\u0000fLl\u0019o\u001cp\u001ek\t{Ly\u0003mL^)LL}\rl\t{L~\u0000x\u0003m\u0005k\u0004r\u001f")
         );
      }

      String s;
      switch (j) {
         case 1:

            s = sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ch^");
            break;
         case 2:
            s = spryzha.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\\.");
            break;
         case 3:
            s = sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("AjK");
            break;
         default:
            throw new sprtqg(
               new StringBuilder()
                  .insert(0, spryzha.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0002|\u0003j\u0002k\tm\t{Lj\u0002t\u0002p\u001bqL^)^(?\rs\u000bp\u001ev\u0018w\u0001%L"))
                  .append(j)
                  .toString()
            );
      }

      String s1 = new StringBuilder()
         .insert(0, sprmxg.spr_u250A__u232B_/* $VF was: spr┊⌫ */(i))
         .append("/")
         .append(s)
         .append(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006HFVHbMoGa"))
         .toString();
      return this.spr_u2031_.spr_u2121_/* $VF was: spr℡ */(s1);
   }

   public sprvah(sprcyg sprcyg) {
      this.spr_u2031_ = sprcyg;
   }

   public sprbg spr_u2031__u232B_/* $VF was: spr‱⌫ */(sprojm sprojm, spraxg spraxg) throws sprtqg {
      byte b0 = sprojm.spr_u21AE__u00AC_/* $VF was: spr↮¬ */();
      byte[] abyte = sprojm.spr_u252A_/* $VF was: spr┪ */();
      int i = sprojm.spr_u233E__u00AC_/* $VF was: spr⌾¬ */();
      int j = spraxg.spr_u250F_/* $VF was: spr┏ */();
      byte[] abyte1 = spraxg.spr_u2447_/* $VF was: spr⑇ */();
      byte[] abyte2 = sprojm.spr_u2533__u2476_/* $VF was: spr┳⑶ */();

      try {
         SecretKeySpec secretkeyspec = new SecretKeySpec(abyte1, sprmxg.spr_u250A__u232B_/* $VF was: spr┊⌫ */(j));
         Cipher cipher = this.spr_u2529__u2326_/* $VF was: spr┩⌦ */(j, b0);
         return new sprbsg(this, cipher, secretkeyspec, abyte, j, b0, i, abyte2);
      } catch (sprtqg sprtqg) {
         throw sprtqg;
      } catch (Exception exception) {
         throw new sprtqg(spryzha.spr_u2156__u201C_/* $VF was: spr⅖“ */(")g\u000fz\u001ck\u0005p\u0002?\u000fm\t~\u0018v\u0002xL|\u0005o\u0004z\u001e"), exception);
      }
   }

   public static void spr_u2515__u232B_/* $VF was: spr┕⌫ */(byte[] abyte, long i) {
      int j = abyte.length - 8;
      abyte[j] = (byte)(abyte[j++] ^ (byte)(i >> 56));
      abyte[j] = (byte)(abyte[j++] ^ (byte)(i >> 48));
      abyte[j] = (byte)(abyte[j++] ^ (byte)(i >> 40));
      abyte[j] = (byte)(abyte[j++] ^ (byte)(i >> 32));
      abyte[j] = (byte)(abyte[j++] ^ (byte)(i >> 24));
      abyte[j] = (byte)(abyte[j++] ^ (byte)(i >> 16));
      abyte[j] = (byte)(abyte[j++] ^ (byte)(i >> 8));
      abyte[j] ^= (byte)i;
   }

   public sprbg spr_u2018__u232B_/* $VF was: spr‘⌫ */(sproam sproam, spraxg spraxg) throws sprtqg {
      int i = sproam.spr_u2018__u2500_/* $VF was: spr‘─ */();
      int j = sproam.spr_u2247__u2013_/* $VF was: spr≇– */();
      int k = sproam.spr_u233E__u00AC_/* $VF was: spr⌾¬ */();
      byte[] abyte = sproam.spr_u2501__u2031_/* $VF was: spr━‱ */();
      byte[] abyte1 = sproam.spr_u2533__u2476_/* $VF was: spr┳⑶ */();
      byte[][] abyte4 = spr_u253C__u232B_/* $VF was: spr┼⌫ */(j, i, spraxg.spr_u2447_/* $VF was: spr⑇ */(), abyte, abyte1);
      byte[] abyte2 = abyte4[0];
      byte[] abyte3 = abyte4[1];

      try {
         SecretKeySpec secretkeyspec = new SecretKeySpec(abyte2, sprmxg.spr_u250A__u232B_/* $VF was: spr┊⌫ */(i));
         Cipher cipher = this.spr_u2529__u2326_/* $VF was: spr┩⌦ */(i, j);
         return new sprdxg(this, cipher, secretkeyspec, abyte3, i, j, k, abyte1);
      } catch (sprtqg sprtqg) {
         throw sprtqg;
      } catch (Exception exception) {
         throw new sprtqg(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("CQeLv]oFh\te[cHr@hN&JoYnLt"), exception);
      }
   }

   public static byte[] spr_uFE34__u232B_/* $VF was: spr︴⌫ */(byte[] abyte, long i) {
      byte[] abyte1 = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      spr_u2515__u232B_/* $VF was: spr┕⌫ */(abyte1, i);
      return abyte1;
   }
}
