package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

public class sprcme {
   private static final long spr_u2031_ = Runtime.getRuntime().maxMemory();

   public static int spr_u2594__u21C6_/* $VF was: spr▔⇆ */(InputStream inputstream) {
      if (inputstream instanceof sprgqe) {
         return ((sprgqe)inputstream).spr_u257A__u21C6_/* $VF was: spr╺⇆ */();
      }

      if (inputstream instanceof sprgle) {
         return ((sprgle)inputstream).spr_u2589__u222B_/* $VF was: spr▉∫ */();
      }

      if (inputstream instanceof ByteArrayInputStream) {
         return ((ByteArrayInputStream)inputstream).available();
      }

      if (inputstream instanceof FileInputStream) {
         try {
            FileChannel filechannel;
            long i = (filechannel = ((FileInputStream)inputstream).getChannel()) != null ? filechannel.size() : 2147483647L;
            if (i < 2147483647L) {
               return (int)i;
            }
         } catch (IOException ioexception) {
         }
      }

      return spr_u2031_ > 2147483647L ? Integer.MAX_VALUE : (int)spr_u2031_;
   }

   public static int spr_uFEFF__u2014__u222C_/* $VF was: spr﻿—∬ */(int i) throws IOException {
      int j = 1;
      if (i >= 31) {
         if (i < 128) {
            return j + 1;
         }

         byte[] abyte1 = new byte[5];
         boolean flag = true;
         byte[] abyte = abyte1;
         int k = abyte1.length;
         abyte[--k] = (byte)(i & 127);

         do {
            k--;
            i >>= 7;
            abyte[k] = (byte)(i & 127 | 128);
         } while (i > 127);

         j += abyte.length - k;
      }

      return j;
   }

   public static int spr_u252C__u222B_/* $VF was: spr┬∫ */(int i) {
      int j = 1;
      if (i > 127) {
         int k = 1;

         int l;
         for (int k1 = i; (l = k1 >>> 8) != 0; k++) {
            k1 = l;
         }

         int i1;
         for (int j1 = i1 = (k - 1) * 8; j1 >= 0; j++) {
            i1 -= 8;
            j1 = i1;
         }
      }

      return j;
   }
}
