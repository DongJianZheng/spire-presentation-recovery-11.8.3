package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public final class sprkqe {
   private static int spr_u2031_ = 4096;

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

   public static void spr_u2502__u201D_/* $VF was: spr│” */(InputStream inputstream, OutputStream outputstream) throws IOException {
      spr_u252D__u222C_/* $VF was: spr┭∬ */(inputstream, outputstream, spr_u2031_);
   }

   public static void spr_u2449__u222D_/* $VF was: spr⑉∭ */(ByteArrayOutputStream bytearrayoutputstream, OutputStream outputstream) throws IOException {
      bytearrayoutputstream.writeTo(outputstream);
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

   public static void spr_u2541__u222C_/* $VF was: spr╁∬ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new NullPointerException();
      }

      int k;
      int l = (k = abyte.length - i) - j;
      if ((i | j | k | l) < 0) {
         throw new IndexOutOfBoundsException();
      }
   }

   public static void spr_u252D__u222C_/* $VF was: spr┭∬ */(InputStream inputstream, OutputStream outputstream, int i) throws IOException {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      InputStream inputstream1 = inputstream;

      int j;
      while ((j = inputstream1.read(abyte, 0, abyte.length)) >= 0) {
         inputstream1 = inputstream;
         outputstream.write(abyte, 0, j);
      }
   }

   public static int spr_u222F__u201D_/* $VF was: spr∯” */(InputStream inputstream, byte[] abyte) throws IOException {
      return spr_u2542__u201D_/* $VF was: spr╂” */(inputstream, abyte, 0, abyte.length);
   }

   public static byte[] spr_u203C__u201D_/* $VF was: spr‼” */(InputStream inputstream) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      spr_u2502__u201D_/* $VF was: spr│” */(inputstream, bytearrayoutputstream);
      return bytearrayoutputstream.toByteArray();
   }

   public static byte[] spr_u232E__u2021_/* $VF was: spr⌮‡ */(InputStream inputstream, int i) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream;
      ByteArrayOutputStream bytearrayoutputstream1 = bytearrayoutputstream = new ByteArrayOutputStream();
      spr_u253B__u201D_/* $VF was: spr┻” */(inputstream, i, bytearrayoutputstream);
      return bytearrayoutputstream1.toByteArray();
   }

   public static long spr_u253B__u201D_/* $VF was: spr┻” */(InputStream inputstream, long i, OutputStream outputstream) throws IOException {
      long j = 0L;
      byte[] abyte1 = new byte[spr_u2031_];
      boolean flag = true;
      byte[] abyte = abyte1;
      InputStream inputstream1 = inputstream;

      int k;
      while ((k = inputstream1.read(abyte, 0, abyte.length)) >= 0) {
         if (i - j < k) {
            throw new sprlte(sprfar.spr_u2156__u201C_/* $VF was: spr⅖“ */("#O\u0013OGa\u0011K\u0015H\u000bA\u0010"));
         }

         j += k;
         inputstream1 = inputstream;
         outputstream.write(abyte, 0, k);
      }

      return j;
   }
}
