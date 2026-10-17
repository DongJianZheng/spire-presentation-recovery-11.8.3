package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class sprvof {
   public static void spr_u232B__u201D_/* $VF was: spr⌫” */(long i, byte[] abyte, int j) {
      if (abyte == null) {
         throw new NullPointerException(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("4Z}\t`\u00143A1X"));
      }

      if (abyte.length - j < 8) {
         throw new IllegalArgumentException(sprgraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Zn@!Qo[tSi\u0014rD`Wd\u0014hZ!UsF`M"));
      }

      abyte[j] = (byte)(i >> 56 & 255L);
      abyte[j + 1] = (byte)(i >> 48 & 255L);
      abyte[j + 2] = (byte)(i >> 40 & 255L);
      abyte[j + 3] = (byte)(i >> 32 & 255L);
      abyte[j + 4] = (byte)(i >> 24 & 255L);
      abyte[j + 5] = (byte)(i >> 16 & 255L);
      abyte[j + 6] = (byte)(i >> 8 & 255L);
      abyte[j + 7] = (byte)(i & 255L);
   }

   public static byte[] spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(Object object) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      ObjectOutputStream objectoutputstream = new ObjectOutputStream(bytearrayoutputstream);
      objectoutputstream.writeObject(object);
      objectoutputstream.flush();
      return bytearrayoutputstream.toByteArray();
   }

   public static boolean spr_u2589__u222C_/* $VF was: spr▉∬ */(byte[][] abyte, byte[][] abyte1) {
      if (!spr_u00B6__u222F_/* $VF was: spr¶∯ */(abyte) && !spr_u00B6__u222F_/* $VF was: spr¶∯ */(abyte1)) {
         int i;
         for (int j = i = 0; j < abyte.length; j = ++i) {
            if (!sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte[i], abyte1[i])) {
               return false;
            }
         }

         return true;
      } else {
         throw new NullPointerException(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u00142F}V}\t`\u00143A1X"));
      }
   }

   public static byte[][] spr_u2013__u2242_/* $VF was: spr–≂ */(byte[][] abyte) {
      if (spr_u00B6__u222F_/* $VF was: spr¶∯ */(abyte)) {
         throw new NullPointerException(sprgraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("hZ!\\`G!ZtXm\u0014q[hZuQsG"));
      }

      byte[][] abyte3 = new byte[abyte.length][];
      boolean flag = true;
      byte[][] abyte1 = abyte3;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         byte[] abyte2 = new byte[abyte[i].length];
         boolean flag1 = true;
         abyte1[i] = abyte2;
         System.arraycopy(abyte[i], 0, abyte1[i], 0, abyte[i++].length);
      }

      return abyte1;
   }

   public static boolean spr_u2243__u222F_/* $VF was: spr≃∯ */(long i, int j, int k) {
      return i == 0L ? false : i % (long)Math.pow(1 << j, k + 1) == 0L;
   }

   public static byte[] spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(byte[] abyte) {
      if (abyte == null) {
         throw new NullPointerException(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("4Z}\t`\u00143A1X"));
      }

      byte[] abyte2 = new byte[abyte.length];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, 0, abyte1, 0, abyte.length);
      return abyte1;
   }

   public static void spr_u2042__u222F_/* $VF was: spr⁂∯ */(byte[] abyte, byte[] abyte1, int i) {
      if (abyte == null) {
         throw new NullPointerException(sprgraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Pr@!\t<\u0014oAmX"));
      }

      if (abyte1 == null) {
         throw new NullPointerException(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("G/W}\t`\u00143A1X"));
      }

      if (i < 0) {
         throw new IllegalArgumentException(sprgraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("nRgGd@!\\`Gu\u0014u[!Vd\u0014?\t!\u0004"));
      }

      if (abyte1.length + i > abyte.length) {
         throw new IllegalArgumentException(
            sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */(".F>\u00141Q3S)\\}\u001f}[;R.Q)\u00140A.@}Z2@}V8\u0014:F8U)Q/\u0014)\\<Z}G4N8\u00142R}P8G)]3U)]2Z")
         );
      }

      int j;
      for (int k = j = 0; k < abyte1.length; k = j) {
         int l = i + j;
         byte b0 = abyte1[j];
         j++;
         abyte[l] = b0;
      }
   }

   public static boolean spr_u00B6__u222F_/* $VF was: spr¶∯ */(byte[][] abyte) {
      if (abyte == null) {
         return true;
      }

      int i;
      for (int j = i = 0; j < abyte.length; j = ++i) {
         if (abyte[i] == null) {
            return true;
         }
      }

      return false;
   }

   public static byte[] spr_u3028__u222E_/* $VF was: spr〨∮ */(long i, int j) {
      byte[] abyte1 = new byte[j];
      boolean flag = true;
      byte[] abyte = abyte1;

      int k;
      for (int l = k = j - 1; l >= 0; l = k) {
         abyte[k] = (byte)i;
         k--;
         i >>>= 8;
      }

      return abyte;
   }

   public static void spr_u2154__u222E_/* $VF was: spr⅔∮ */(byte[][] abyte) {
      if (spr_u00B6__u222F_/* $VF was: spr¶∯ */(abyte)) {
         throw new NullPointerException(sprgraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("L!\\`G!ZtXm\u0014q[hZuQsG"));
      }

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         System.out.println(sprfqe.spr_u252A__u201D_/* $VF was: spr┪” */(abyte[i++]));
      }
   }

   public static int spr_u2339__u2046_/* $VF was: spr⌹⁆ */(int i) {
      int j = 0;

      for (int k = i; (i = k >> 1) != 0; j++) {
         k = i;
      }

      return j;
   }

   public static boolean spr_u258A__u222F_/* $VF was: spr▊∯ */(long i, int j, int k) {
      return i == 0L ? false : (i + 1L) % (long)Math.pow(1 << j, k) == 0L;
   }

   public static int spr_u2122__u2242_/* $VF was: spr™≂ */(sprgf sprgf) {
      if (sprgf == null) {
         throw new NullPointerException(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("9]:Q.@}\t`\u00143A1X"));
      } else {
         String s;
         if ((s = sprgf.spr_u2589_/* $VF was: spr▉ */()).equals("SHAKE128")) {
            return 32;
         } else {
            return s.equals("SHAKE256") ? 64 : sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
         }
      }
   }

   public static Object spr_u2157__u222E_/* $VF was: spr⅗∮ */(byte[] abyte, Class oclass) throws IOException, ClassNotFoundException {
      ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);
      sprrpf sprrpf = new sprrpf(oclass, bytearrayinputstream);
      Object object = sprrpf.readObject();
      if (sprrpf.available() != 0) {
         throw new IOException(sprgraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("AoQyDdWuQe\u0014eUuU!RnAoP!Uu\u0014dZe\u0014nR!{c^dWu}oDt@R@sQ`Y"));
      } else if (oclass.isInstance(object)) {
         return object;
      } else {
         throw new IOException(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("A3Q%D8W)Q9\u0014>X<G.\u0014;[(Z9\u00144Z}{?^8W)}3D(@\u000e@/Q<Y"));
      }
   }

   public static byte[] spr_u322D__u20DF__u222F_/* $VF was: spr㈭⃟∯ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new NullPointerException(sprgraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("GsW!\t<\u0014oAmX"));
      }

      if (i < 0) {
         throw new IllegalArgumentException(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("2R;G8@}\\<G)\u0014)[}V8\u0014c\t}\u0004"));
      }

      if (j < 0) {
         throw new IllegalArgumentException(sprgraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("mQoSu\\!\\`Gu\u0014u[!Vd\u0014?\t!\u0004"));
      }

      if (i + j > abyte.length) {
         throw new IllegalArgumentException(
            sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("[;R.Q)\u0014v\u00141Q3S)\\}Y(G)\u00143[)\u0014?Q}S/Q<@8F}@5Q3\u0014.]'Q}[;\u0014.[(F>Q}U/F<M")
         );
      }

      byte[] abyte2 = new byte[j];
      byte b0 = 1;
      byte[] abyte1 = abyte2;

      int k;
      for (int l = k = 0; l < abyte1.length; l = k) {
         int i1 = k;
         b0 = abyte[i + k];
         k++;
         abyte1[i1] = b0;
      }

      return abyte1;
   }

   public static int spr_u251D__u222F_/* $VF was: spr┝∯ */(long i, int j) {
      return (int)(i & (1L << j) - 1L);
   }

   public static long spr_u2584__u222F_/* $VF was: spr▄∯ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new NullPointerException(sprgraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("hZ!\t<\u0014oAmX"));
      }

      long k = 0L;

      int l;
      for (int j1 = l = i; j1 < i + j; j1 = l) {
         long i1 = k << 8;
         int k1 = abyte[l] & 255;
         l++;
         k = i1 | k1;
      }

      return k;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int k1 = 3 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 1;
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

   public static int spr_u2550__u222F_/* $VF was: spr═∯ */(int i, int j) {
      byte b0 = 0;

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         if ((i >> k & 1) == 0) {
            return k;
         }
      }

      return b0;
   }

   public static long spr_u3004__u222E_/* $VF was: spr〄∮ */(long i, int j) {
      return i >> j;
   }

   public static boolean spr_u2023__u2242_/* $VF was: spr‣≂ */(int i, long j) {
      if (j < 0L) {
         throw new IllegalStateException(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("4Z9Q%\u00140A.@}Z2@}V8\u00143Q:U)]+Q"));
      } else {
         return j < 1L << i;
      }
   }
}
