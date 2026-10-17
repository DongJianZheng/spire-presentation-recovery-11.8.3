package com.spire.presentation.packages;

import java.math.BigInteger;

public final class sprzra {
   public static void spr_u257A__u201D_/* $VF was: spr╺” */(long[] along, long i) {
      int j;
      for (int k = j = 0; k < along.length; k = j) {
         along[j++] = i;
      }
   }

   public static int spr_u2242__u201D_/* $VF was: spr≂” */(short[][] ashort) {
      int i = 0;

      int j;
      for (int k = j = 0; k != ashort.length; k = j) {
         k = i * 257;
         short[] ashort1 = ashort[j];
         j++;
         i = k + spr_u2157__u201D_/* $VF was: spr⅗” */(ashort1);
      }

      return i;
   }

   public static long[] spr_u2535__u201D_/* $VF was: spr┵” */(long[] along, long[] along1) {
      if (along == null) {
         return null;
      } else if (along1 != null && along1.length == along.length) {
         System.arraycopy(along, 0, along1, 0, along1.length);
         return along1;
      } else {
         return spr_u257E__u201D_/* $VF was: spr╾” */(along);
      }
   }

   public static byte[][][] spr_u2440__u2021_/* $VF was: spr⑀‡ */(byte[][][] abyte) {
      if (abyte == null) {
         return (byte[][][])null;
      }

      byte[][][] abyte3 = new byte[abyte.length][][];
      boolean flag = true;
      byte[][][] abyte1 = abyte3;

      int i;
      for (int j = i = 0; j != abyte1.length; j = i) {
         int k = i;
         byte[][] abyte2 = spr_u2522__u201D_/* $VF was: spr┢” */(abyte[i]);
         i++;
         abyte1[k] = abyte2;
      }

      return abyte1;
   }

   public static byte[] spr_u2023__u201D_/* $VF was: spr‣” */(byte[] abyte, int i) {
      byte[] abyte2 = new byte[i];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      if (i < abyte.length) {
         System.arraycopy(abyte, 0, abyte1, 0, i);
         return abyte1;
      } else {
         System.arraycopy(abyte, 0, abyte1, 0, abyte.length);
         return abyte1;
      }
   }

   public static long[] spr_u244A__u2021_/* $VF was: spr⑊‡ */(long[] along, int i) {
      long[] along2 = new long[i];
      boolean flag = true;
      long[] along1 = along2;
      if (i < along.length) {
         System.arraycopy(along, 0, along1, 0, i);
         return along1;
      } else {
         System.arraycopy(along, 0, along1, 0, along.length);
         return along1;
      }
   }

   public static int[] spr_u21C6__u2021_/* $VF was: spr⇆‡ */(int[] aint, int i) {
      if (aint == null) {
         int[] aint2 = new int[1];
         boolean flag = true;
         aint2[0] = i;
         return aint2;
      } else {
         int j;
         int[] aint3 = new int[(j = aint.length) + 1];
         boolean flag1 = true;
         int[] aint1 = aint3;
         System.arraycopy(aint, 0, aint1, 1, j);
         aint1[0] = i;
         return aint1;
      }
   }

   public static byte[] spr_u2510__u2021_/* $VF was: spr┐‡ */(byte[] abyte, byte[] abyte1, byte[] abyte2, byte[] abyte3) {
      if (abyte != null && abyte1 != null && abyte2 != null && abyte3 != null) {
         byte[] abyte5 = new byte[abyte.length + abyte1.length + abyte2.length + abyte3.length];
         boolean flag = true;
         byte[] abyte4 = abyte5;
         System.arraycopy(abyte, 0, abyte4, 0, abyte.length);
         System.arraycopy(abyte1, 0, abyte4, abyte.length, abyte1.length);
         System.arraycopy(abyte2, 0, abyte4, abyte.length + abyte1.length, abyte2.length);
         System.arraycopy(abyte3, 0, abyte4, abyte.length + abyte1.length + abyte2.length, abyte3.length);
         return abyte4;
      } else if (abyte3 == null) {
         return spr_u2584__u201D_/* $VF was: spr▄” */(abyte, abyte1, abyte2);
      } else if (abyte2 == null) {
         return spr_u2584__u201D_/* $VF was: spr▄” */(abyte, abyte1, abyte3);
      } else {
         return abyte1 == null ? spr_u2584__u201D_/* $VF was: spr▄” */(abyte, abyte2, abyte3) : spr_u2584__u201D_/* $VF was: spr▄” */(abyte1, abyte2, abyte3);
      }
   }

   public static void spr_u2326__u201D_/* $VF was: spr⌦” */(short[] ashort, short i) {
      int j;
      for (int k = j = 0; k < ashort.length; k = j) {
         ashort[j++] = (short)i;
      }
   }

   public static void spr_u25A4__u201D_/* $VF was: spr▤” */(char[] achar, char i) {
      int j;
      for (int k = j = 0; k < achar.length; k = j) {
         achar[j++] = (char)i;
      }
   }

   public static byte[][] spr_u2522__u201D_/* $VF was: spr┢” */(byte[][] abyte) {
      if (abyte == null) {
         return (byte[][])null;
      }

      byte[][] abyte3 = new byte[abyte.length][];
      boolean flag = true;
      byte[][] abyte1 = abyte3;

      int i;
      for (int j = i = 0; j != abyte1.length; j = i) {
         int k = i;
         byte[] abyte2 = spr_u2592__u201D_/* $VF was: spr▒” */(abyte[i]);
         i++;
         abyte1[k] = abyte2;
      }

      return abyte1;
   }

   public static BigInteger[] spr_u2533__u201D_/* $VF was: spr┳” */(BigInteger[] abiginteger) {
      if (abiginteger == null) {
         return null;
      }

      BigInteger[] abiginteger2 = new BigInteger[abiginteger.length];
      boolean flag = true;
      BigInteger[] abiginteger1 = abiginteger2;
      System.arraycopy(abiginteger, 0, abiginteger1, 0, abiginteger.length);
      return abiginteger1;
   }

   public static int[] spr_u3004__u201D_/* $VF was: spr〄” */(int[] aint, int i, int j) {
      int k;
      int[] aint2 = new int[k = spr_u253D__u201D_/* $VF was: spr┽” */(i, j)];
      boolean flag = true;
      int[] aint1 = aint2;
      if (aint.length - i < k) {
         System.arraycopy(aint, i, aint1, 0, aint.length - i);
         return aint1;
      } else {
         System.arraycopy(aint, i, aint1, 0, k);
         return aint1;
      }
   }

   public static byte[] spr_u25A7__u201D_/* $VF was: spr▧” */(byte[] abyte, int i, int j) {
      int k;
      byte[] abyte2 = new byte[k = spr_u253D__u201D_/* $VF was: spr┽” */(i, j)];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      if (abyte.length - i < k) {
         System.arraycopy(abyte, i, abyte1, 0, abyte.length - i);
         return abyte1;
      } else {
         System.arraycopy(abyte, i, abyte1, 0, k);
         return abyte1;
      }
   }

   public static long[] spr_u257E__u201D_/* $VF was: spr╾” */(long[] along) {
      if (along == null) {
         return null;
      }

      long[] along2 = new long[along.length];
      boolean flag = true;
      long[] along1 = along2;
      System.arraycopy(along, 0, along1, 0, along.length);
      return along1;
   }

   public static int[] spr_u3181__u201D_/* $VF was: sprㆁ” */(int[] aint, int[] aint1) {
      if (aint == null) {
         return spr_u2247__u2021_/* $VF was: spr≇‡ */(aint1);
      }

      if (aint1 == null) {
         return spr_u2247__u2021_/* $VF was: spr≇‡ */(aint);
      }

      int[] aint3 = new int[aint.length + aint1.length];
      boolean flag = true;
      int[] aint2 = aint3;
      System.arraycopy(aint, 0, aint2, 0, aint.length);
      System.arraycopy(aint1, 0, aint2, aint.length, aint1.length);
      return aint2;
   }

   public static int spr_u2505__u2021_/* $VF was: spr┅‡ */(int[] aint, int i, int j) {
      if (aint == null) {
         return 0;
      }

      int k = j;
      int l = j + 1;

      while (--k >= 0) {
         int i1;
         l = (i1 = l * 257) ^ aint[i + k];
      }

      return l;
   }

   public static byte[] spr_u222D__u201D_/* $VF was: spr∭” */(byte[] abyte) {
      if (abyte == null) {
         return null;
      }

      int i = 0;
      int j;
      byte[] abyte2 = new byte[j = abyte.length];
      byte b0 = 1;
      byte[] abyte1 = abyte2;

      while (--j >= 0) {
         b0 = abyte[i];
         i++;
         abyte1[j] = b0;
      }

      return abyte1;
   }

   public static short[] spr_u2449__u2021_/* $VF was: spr⑉‡ */(short[] ashort) {
      if (ashort == null) {
         return null;
      }

      short[] ashort2 = new short[ashort.length];
      boolean flag = true;
      short[] ashort1 = ashort2;
      System.arraycopy(ashort, 0, ashort1, 0, ashort.length);
      return ashort1;
   }

   public static void spr_u21C7__u2021_/* $VF was: spr⇇‡ */(byte[] abyte, byte i) {
      int j;
      for (int k = j = 0; k < abyte.length; k = j) {
         abyte[j++] = (byte)i;
      }
   }

   public static boolean spr_u2514__u2021_/* $VF was: spr└‡ */(int[] aint, int i) {
      int j;
      for (int k = j = 0; k < aint.length; k = ++j) {
         if (aint[j] == i) {
            return true;
         }
      }

      return false;
   }

   public static short[] spr_u232E__u201D_/* $VF was: spr⌮” */(short[] ashort, short i) {
      if (ashort == null) {
         short[] ashort2 = new short[1];
         boolean flag = true;
         ashort2[0] = (short)i;
         return ashort2;
      } else {
         int j;
         short[] ashort3 = new short[(j = ashort.length) + 1];
         boolean flag1 = true;
         short[] ashort1 = ashort3;
         System.arraycopy(ashort, 0, ashort1, 1, j);
         ashort1[0] = (short)i;
         return ashort1;
      }
   }

   public static int[] spr_u250E__u2021_/* $VF was: spr┎‡ */(int[] aint, int i) {
      int[] aint2 = new int[i];
      boolean flag = true;
      int[] aint1 = aint2;
      if (i < aint.length) {
         System.arraycopy(aint, 0, aint1, 0, i);
         return aint1;
      } else {
         System.arraycopy(aint, 0, aint1, 0, aint.length);
         return aint1;
      }
   }

   public static int spr_u06E9__u2021_/* $VF was: spr۩‡ */(byte[] abyte) {
      if (abyte == null) {
         return 0;
      }

      int i;
      int j = (i = abyte.length) + 1;

      while (--i >= 0) {
         int k;
         j = (k = j * 257) ^ abyte[i];
      }

      return j;
   }

   public static int[] spr_u2019__u2021_/* $VF was: spr’‡ */(int[] aint, int i) {
      if (aint == null) {
         int[] aint2 = new int[1];
         boolean flag = true;
         aint2[0] = i;
         return aint2;
      } else {
         int j;
         int[] aint3 = new int[(j = aint.length) + 1];
         boolean flag1 = true;
         int[] aint1 = aint3;
         System.arraycopy(aint, 0, aint1, 0, j);
         aint1[j] = i;
         return aint1;
      }
   }

   public static byte[] spr_u2339__u2021_/* $VF was: spr⌹‡ */(byte[] abyte, byte[] abyte1) {
      if (abyte != null && abyte1 != null) {
         byte[] abyte3 = new byte[abyte.length + abyte1.length];
         boolean flag = true;
         byte[] abyte2 = abyte3;
         System.arraycopy(abyte, 0, abyte2, 0, abyte.length);
         System.arraycopy(abyte1, 0, abyte2, abyte.length, abyte1.length);
         return abyte2;
      } else {
         return abyte1 != null ? spr_u2592__u201D_/* $VF was: spr▒” */(abyte1) : spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      }
   }

   public static int spr_u2585__u201D_/* $VF was: spr▅” */(char[] achar) {
      if (achar == null) {
         return 0;
      }

      int i;
      int j = (i = achar.length) + 1;

      while (--i >= 0) {
         int k;
         j = (k = j * 257) ^ achar[i];
      }

      return j;
   }

   public static int spr_u2020__u201D_/* $VF was: spr†” */(short[][][] ashort) {
      int i = 0;

      int j;
      for (int k = j = 0; k != ashort.length; k = j) {
         k = i * 257;
         short[][] ashort1 = ashort[j];
         j++;
         i = k + spr_u2242__u201D_/* $VF was: spr≂” */(ashort1);
      }

      return i;
   }

   public static int spr_u233A__u2021_/* $VF was: spr⌺‡ */(Object[] aobject) {
      if (aobject == null) {
         return 0;
      }

      int i;
      int j = (i = aobject.length) + 1;

      while (--i >= 0) {
         int k;
         j = (k = j * 257) ^ aobject[i].hashCode();
      }

      return j;
   }

   public static char[] spr_u2500__u2021_/* $VF was: spr─‡ */(char[] achar, int i) {
      char[] achar2 = new char[i];
      boolean flag = true;
      char[] achar1 = achar2;
      if (i < achar.length) {
         System.arraycopy(achar, 0, achar1, 0, i);
         return achar1;
      } else {
         System.arraycopy(achar, 0, achar1, 0, achar.length);
         return achar1;
      }
   }

   public static BigInteger[] spr_u2544__u201D_/* $VF was: spr╄” */(BigInteger[] abiginteger, int i, int j) {
      int k;
      BigInteger[] abiginteger2 = new BigInteger[k = spr_u253D__u201D_/* $VF was: spr┽” */(i, j)];
      boolean flag = true;
      BigInteger[] abiginteger1 = abiginteger2;
      if (abiginteger.length - i < k) {
         System.arraycopy(abiginteger, i, abiginteger1, 0, abiginteger.length - i);
         return abiginteger1;
      } else {
         System.arraycopy(abiginteger, i, abiginteger1, 0, k);
         return abiginteger1;
      }
   }

   public static boolean spr_u2447__u201D_/* $VF was: spr⑇” */(int[] aint, int[] aint1) {
      if (aint == aint1) {
         return true;
      }

      if (aint != null && aint1 != null) {
         if (aint.length != aint1.length) {
            return false;
         }

         int i;
         for (int j = i = 0; j != aint.length; j = ++i) {
            if (aint[i] != aint1[i]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static BigInteger[] spr_u222E__u2021_/* $VF was: spr∮‡ */(BigInteger[] abiginteger, int i) {
      BigInteger[] abiginteger2 = new BigInteger[i];
      boolean flag = true;
      BigInteger[] abiginteger1 = abiginteger2;
      if (i < abiginteger.length) {
         System.arraycopy(abiginteger, 0, abiginteger1, 0, i);
         return abiginteger1;
      } else {
         System.arraycopy(abiginteger, 0, abiginteger1, 0, abiginteger.length);
         return abiginteger1;
      }
   }

   public static int spr_u203B__u201D_/* $VF was: spr※” */(int[][] aint) {
      int i = 0;

      int j;
      for (int k = j = 0; k != aint.length; k = j) {
         k = i * 257;
         int[] aint1 = aint[j];
         j++;
         i = k + spr_u215E__u201D_/* $VF was: spr⅞” */(aint1);
      }

      return i;
   }

   public static boolean spr_u250D__u2021_/* $VF was: spr┍‡ */(boolean[] aboolean, boolean[] aboolean1) {
      if (aboolean == aboolean1) {
         return true;
      }

      if (aboolean != null && aboolean1 != null) {
         if (aboolean.length != aboolean1.length) {
            return false;
         }

         int i;
         for (int j = i = 0; j != aboolean.length; j = ++i) {
            if (aboolean[i] != aboolean1[i]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static int spr_u215E__u201D_/* $VF was: spr⅞” */(int[] aint) {
      if (aint == null) {
         return 0;
      }

      int i;
      int j = (i = aint.length) + 1;

      while (--i >= 0) {
         int k;
         j = (k = j * 257) ^ aint[i];
      }

      return j;
   }

   public static int spr_u2557__u201D_/* $VF was: spr╗” */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         return 0;
      }

      int k = j;
      int l = j + 1;

      while (--k >= 0) {
         int i1;
         l = (i1 = l * 257) ^ abyte[i + k];
      }

      return l;
   }

   public static byte[] spr_u2326__u2021_/* $VF was: spr⌦‡ */(byte[] abyte, byte i) {
      if (abyte == null) {
         byte[] abyte2 = new byte[1];
         boolean flag = true;
         abyte2[0] = (byte)i;
         return abyte2;
      } else {
         int j;
         byte[] abyte3 = new byte[(j = abyte.length) + 1];
         boolean flag1 = true;
         byte[] abyte1 = abyte3;
         System.arraycopy(abyte, 0, abyte1, 0, j);
         abyte1[j] = (byte)i;
         return abyte1;
      }
   }

   public static void spr_u322F__u20E0__u201D_/* $VF was: spr㈯⃠” */(int[] aint, int i) {
      int j;
      for (int k = j = 0; k < aint.length; k = j) {
         aint[j++] = i;
      }
   }

   public static boolean spr_u251D__u201D_/* $VF was: spr┝” */(short[] ashort, short i) {
      int j;
      for (int k = j = 0; k < ashort.length; k = ++j) {
         if (ashort[j] == i) {
            return true;
         }
      }

      return false;
   }

   public static boolean spr_u2516__u2021_/* $VF was: spr┖‡ */(Object[] aobject, Object[] aobject1) {
      if (aobject == aobject1) {
         return true;
      }

      if (aobject != null && aobject1 != null) {
         if (aobject.length != aobject1.length) {
            return false;
         }

         int i;
         for (int j = i = 0; j != aobject.length; j = ++i) {
            Object object = aobject[i];
            Object object1 = aobject1[i];
            if (object == null) {
               if (object1 != null) {
                  return false;
               }
            } else if (!object.equals(object1)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static int[] spr_u2247__u2021_/* $VF was: spr≇‡ */(int[] aint) {
      if (aint == null) {
         return null;
      }

      int[] aint2 = new int[aint.length];
      boolean flag = true;
      int[] aint1 = aint2;
      System.arraycopy(aint, 0, aint1, 0, aint.length);
      return aint1;
   }

   public static byte[] spr_u2584__u201D_/* $VF was: spr▄” */(byte[] abyte, byte[] abyte1, byte[] abyte2) {
      if (abyte != null && abyte1 != null && abyte2 != null) {
         byte[] abyte4 = new byte[abyte.length + abyte1.length + abyte2.length];
         boolean flag = true;
         byte[] abyte3 = abyte4;
         System.arraycopy(abyte, 0, abyte3, 0, abyte.length);
         System.arraycopy(abyte1, 0, abyte3, abyte.length, abyte1.length);
         System.arraycopy(abyte2, 0, abyte3, abyte.length + abyte1.length, abyte2.length);
         return abyte3;
      } else {
         return abyte1 == null ? spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte, abyte2) : spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte, abyte1);
      }
   }

   public static boolean spr_u233C__u2021_/* $VF was: spr⌼‡ */(byte[] abyte, byte[] abyte1) {
      if (abyte == abyte1) {
         return true;
      }

      if (abyte != null && abyte1 != null) {
         if (abyte.length != abyte1.length) {
            return false;
         }

         int i = 0;

         int j;
         for (int k = j = 0; k != abyte.length; k = j) {
            byte b0 = abyte[j];
            byte b1 = abyte1[j];
            j++;
            i |= b0 ^ b1;
         }

         return i == 0;
      } else {
         return false;
      }
   }

   public static byte[] spr_u233E__u201D_/* $VF was: spr⌾” */(byte[] abyte, byte i) {
      if (abyte == null) {
         byte[] abyte2 = new byte[1];
         boolean flag = true;
         abyte2[0] = (byte)i;
         return abyte2;
      } else {
         int j;
         byte[] abyte3 = new byte[(j = abyte.length) + 1];
         boolean flag1 = true;
         byte[] abyte1 = abyte3;
         System.arraycopy(abyte, 0, abyte1, 1, j);
         abyte1[0] = (byte)i;
         return abyte1;
      }
   }

   public static boolean spr_u2242__u2021_/* $VF was: spr≂‡ */(char[] achar, char[] achar1) {
      if (achar == achar1) {
         return true;
      }

      if (achar != null && achar1 != null) {
         if (achar.length != achar1.length) {
            return false;
         }

         int i;
         for (int j = i = 0; j != achar.length; j = ++i) {
            if (achar[i] != achar1[i]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static int spr_u2157__u201D_/* $VF was: spr⅗” */(short[] ashort) {
      if (ashort == null) {
         return 0;
      }

      int i;
      int j = (i = ashort.length) + 1;

      while (--i >= 0) {
         int k;
         j = (k = j * 257) ^ ashort[i] & 255;
      }

      return j;
   }

   public static long[] spr_u2103__u201D_/* $VF was: spr℃” */(long[] along, int i, int j) {
      int k;
      long[] along2 = new long[k = spr_u253D__u201D_/* $VF was: spr┽” */(i, j)];
      boolean flag = true;
      long[] along1 = along2;
      if (along.length - i < k) {
         System.arraycopy(along, i, along1, 0, along.length - i);
         return along1;
      } else {
         System.arraycopy(along, i, along1, 0, k);
         return along1;
      }
   }

   public static boolean spr_u2520__u201D_/* $VF was: spr┠” */(byte[] abyte, byte[] abyte1) {
      if (abyte == abyte1) {
         return true;
      }

      if (abyte != null && abyte1 != null) {
         if (abyte.length != abyte1.length) {
            return false;
         }

         int i;
         for (int j = i = 0; j != abyte.length; j = ++i) {
            if (abyte[i] != abyte1[i]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static short[] spr_u2504__u2021_/* $VF was: spr┄‡ */(short[] ashort, short i) {
      if (ashort == null) {
         short[] ashort2 = new short[1];
         boolean flag = true;
         ashort2[0] = (short)i;
         return ashort2;
      } else {
         int j;
         short[] ashort3 = new short[(j = ashort.length) + 1];
         boolean flag1 = true;
         short[] ashort1 = ashort3;
         System.arraycopy(ashort, 0, ashort1, 0, j);
         ashort1[j] = (short)i;
         return ashort1;
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 1 << 1;
      int l1 = (2 ^ 5) << 3 ^ 4;
      int i2 = 4 << 4 ^ 3 << 1;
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

   public static byte[] spr_u2042__u201D_/* $VF was: spr⁂” */(byte[] abyte, byte[] abyte1) {
      if (abyte == null) {
         return null;
      } else if (abyte1 != null && abyte1.length == abyte.length) {
         System.arraycopy(abyte, 0, abyte1, 0, abyte1.length);
         return abyte1;
      } else {
         return spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      }
   }

   public static byte[] spr_u2592__u201D_/* $VF was: spr▒” */(byte[] abyte) {
      if (abyte == null) {
         return null;
      }

      byte[] abyte2 = new byte[abyte.length];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, 0, abyte1, 0, abyte.length);
      return abyte1;
   }

   public static boolean spr_u250D__u201D_/* $VF was: spr┍” */(long[] along, long[] along1) {
      if (along == along1) {
         return true;
      }

      if (along != null && along1 != null) {
         if (along.length != along1.length) {
            return false;
         }

         int i;
         for (int j = i = 0; j != along.length; j = ++i) {
            if (along[i] != along1[i]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }
   private static int spr_u253D__u201D_(int i, int j) {
      int k = j - i;
      if (k < 0) {
         StringBuffer message = new StringBuffer(i);
         message.append(sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("5o5"));
         message.append(j);
         throw new IllegalArgumentException(message.toString());
      }
      return k;
   }

}
