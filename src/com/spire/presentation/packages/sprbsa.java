package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public final class sprbsa {
   private static int spr_u2031_ = 512;

   public static byte[] spr_u203C__u201D_/* $VF was: spr‼” */(InputStream inputstream) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      spr_u2502__u201D_/* $VF was: spr│” */(inputstream, bytearrayoutputstream);
      return bytearrayoutputstream.toByteArray();
   }

   public static int spr_u2542__u201D_/* $VF was: spr╂” */(InputStream inputstream, byte[] abyte, int i, int j) throws IOException {
      int k;
      int i1 = k = 0;

      while (i1 < j) {
         int l;
         if ((l = inputstream.read(abyte, i + k, j - k)) < 0) {
            return k;
         }

         i1 = k += l;
      }

      return k;
   }

   public static byte[] spr_u232E__u2021_/* $VF was: spr⌮‡ */(InputStream inputstream, int i) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream;
      ByteArrayOutputStream bytearrayoutputstream1 = bytearrayoutputstream = new ByteArrayOutputStream();
      spr_u253B__u201D_/* $VF was: spr┻” */(inputstream, i, bytearrayoutputstream);
      return bytearrayoutputstream1.toByteArray();
   }

   public static int spr_u222F__u201D_/* $VF was: spr∯” */(InputStream inputstream, byte[] abyte) throws IOException {
      return spr_u2542__u201D_/* $VF was: spr╂” */(inputstream, abyte, 0, abyte.length);
   }

   public static void spr_u252D__u201D_/* $VF was: spr┭” */(InputStream inputstream) throws IOException {
      byte[] abyte1 = new byte[spr_u2031_];
      boolean flag = true;
      byte[] abyte = abyte1;
      InputStream inputstream1 = inputstream;

      while (inputstream1.read(abyte, 0, abyte.length) >= 0) {
         inputstream1 = inputstream;
      }
   }

   public static void spr_u2502__u201D_/* $VF was: spr│” */(InputStream inputstream, OutputStream outputstream) throws IOException {
      byte[] abyte1 = new byte[spr_u2031_];
      boolean flag = true;
      byte[] abyte = abyte1;
      InputStream inputstream1 = inputstream;

      int i;
      while ((i = inputstream1.read(abyte, 0, abyte.length)) >= 0) {
         inputstream1 = inputstream;
         outputstream.write(abyte, 0, i);
      }
   }

   public static long spr_u253B__u201D_/* $VF was: spr┻” */(InputStream inputstream, long i, OutputStream outputstream) throws IOException {
      long j = 0L;
      byte[] abyte1 = new byte[spr_u2031_];
      boolean flag = true;
      byte[] abyte = abyte1;

      int k;
      for (InputStream inputstream1 = inputstream; (k = inputstream1.read(abyte, 0, abyte.length)) >= 0; inputstream1 = inputstream) {
         if ((j += k) > i) {
            throw new sprcma(sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f~O~\u001bPMzIyWpL"));
         }

         outputstream.write(abyte, 0, k);
      }

      return j;
   }
}
