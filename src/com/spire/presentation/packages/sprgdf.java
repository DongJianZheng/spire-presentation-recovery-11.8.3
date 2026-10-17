package com.spire.presentation.packages;

import java.io.PrintStream;

public class sprgdf {
   public byte[] spr_u2556__u2042_/* $VF was: spr╖⁂ */(byte[][] abyte) {
      byte[] abyte2 = new byte[abyte.length * abyte[0].length];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      int i = 0;

      int j;
      for (int k = j = 0; k < abyte.length; k = j) {
         System.arraycopy(abyte[j], 0, abyte1, i, abyte[j].length);
         byte[] abyte3 = abyte[j];
         j++;
         i += abyte3.length;
      }

      return abyte1;
   }

   public int spr_u2444__u2042_/* $VF was: spr⑄⁂ */(byte[] abyte) {
      return abyte[0] & 0xFF | (abyte[1] & 0xFF) << 8 | (abyte[2] & 0xFF) << 16 | (abyte[3] & 0xFF) << 24;
   }

   public int spr_u2539__u203B_/* $VF was: spr┹※ */(int i) {
      int j = 1;

      byte b0;
      for (byte b1 = b0 = 2; b1 < i; b1 = b0) {
         j++;
         b0 <<= 1;
      }

      return j;
   }

   public int spr_u25A5__u2042_/* $VF was: spr▥⁂ */(byte[] abyte, int i) {
      return abyte[i] & 0xFF | (abyte[++i] & 0xFF) << 8 | (abyte[++i] & 0xFF) << 16 | (abyte[++i] & 0xFF) << 24;
   }

   public void spr_u2583__u2042_/* $VF was: spr▃⁂ */(String s, byte[][] abyte) {
      System.out.println(s);
      int i = 0;

      int j;
      int k;
      for (int i1 = j = 0; i1 < abyte.length; i1 = ++j) {
         for (int l = k = 0; l < abyte[0].length; l = ++k) {
            PrintStream printstream = System.out;
            StringBuilder stringbuilder = new StringBuilder().append(i).append(sproeb.spr_u2156__u201C_/* $VF was: spr⅖“ */("}?"));
            byte b0 = abyte[j][k];
            i++;
            printstream.println(stringbuilder.append(b0).toString());
         }
      }
   }

   public boolean spr_u2440__u2042_/* $VF was: spr⑀⁂ */(int i) {
      byte b0;
      byte b1 = b0 = 1;

      while (b1 < i) {
         b1 = b0 <<= 1;
      }

      return i == b0;
   }

   public void spr_u215F__u2042_/* $VF was: spr⅟⁂ */(String s, byte[] abyte) {
      System.out.println(s);
      int i = 0;

      int j;
      for (int k = j = 0; k < abyte.length; k = ++j) {
         PrintStream printstream = System.out;
         StringBuilder stringbuilder = new StringBuilder().append(i).append(sprdwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u000f"));
         byte b0 = abyte[j];
         i++;
         printstream.println(stringbuilder.append(b0).toString());
      }
   }

   public byte[] spr_u222D__u203B_/* $VF was: spr∭※ */(int i) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)(i & 0xFF);
      abyte[1] = (byte)(i >> 8 & 0xFF);
      abyte[2] = (byte)(i >> 16 & 0xFF);
      abyte[3] = (byte)(i >> 24 & 0xFF);
      return abyte;
   }
}
