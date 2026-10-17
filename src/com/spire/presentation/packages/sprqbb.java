package com.spire.presentation.packages;

import com.spire.presentation.collections.CommentList;
import java.io.PrintStream;

public class sprqbb {
   public void spr_u2583__u2042_/* $VF was: spr▃⁂ */(String s, byte[][] abyte) {
      System.out.println(s);
      int i = 0;

      int j;
      int k;
      for (int i1 = j = 0; i1 < abyte.length; i1 = ++j) {
         for (int l = k = 0; l < abyte[0].length; l = ++k) {
            PrintStream printstream = System.out;
            StringBuilder stringbuilder = new StringBuilder().append(i).append(CommentList.spr_u2156__u201C_/* $VF was: spr⅖“ */("Yn"));
            byte b0 = abyte[j][k];
            i++;
            printstream.println(stringbuilder.append(b0).toString());
         }
      }
   }

   public int spr_u2444__u2042_/* $VF was: spr⑄⁂ */(byte[] abyte) {
      return abyte[0] & 0xFF | (abyte[1] & 0xFF) << 8 | (abyte[2] & 0xFF) << 16 | (abyte[3] & 0xFF) << 24;
   }

   public boolean spr_u2440__u2042_/* $VF was: spr⑀⁂ */(int i) {
      byte b0;
      byte b1 = b0 = 1;

      while (b1 < i) {
         b1 = b0 <<= 1;
      }

      return i == b0;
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

   public void spr_u215F__u2042_/* $VF was: spr⅟⁂ */(String s, byte[] abyte) {
      System.out.println(s);
      int i = 0;

      int j;
      for (int k = j = 0; k < abyte.length; k = ++j) {
         PrintStream printstream = System.out;
         StringBuilder stringbuilder = new StringBuilder().append(i).append(sprrol.spr_u2156__u201C_/* $VF was: spr⅖“ */("4)"));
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

   public int spr_u25A5__u2042_/* $VF was: spr▥⁂ */(byte[] abyte, int i) {
      return abyte[i] & 0xFF | (abyte[++i] & 0xFF) << 8 | (abyte[++i] & 0xFF) << 16 | (abyte[++i] & 0xFF) << 24;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 4 << 1;
      int l1 = (3 ^ 5) << 4 ^ 3 << 1;
      int i2 = 1 << 3 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }
}
