package com.spire.presentation.packages;

/** @deprecated */
public final class sprnwe {
   private static final char[] spr_u2031_;

   public static byte[] spr_u2339__u2021_/* $VF was: spr⌹‡ */(byte[] abyte, byte[] abyte1) {
      byte[] abyte3 = new byte[abyte.length + abyte1.length];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      System.arraycopy(abyte, 0, abyte2, 0, abyte.length);
      System.arraycopy(abyte1, 0, abyte2, abyte.length, abyte1.length);
      return abyte2;
   }

   public static String spr_u2529__u2046_/* $VF was: spr┩⁆ */(byte[] abyte) {
      String s = "";

      int i;
      for (int i1 = i = 0; i1 < abyte.length; i1 = ++i) {
         byte b0 = abyte[i];

         int j;
         for (int l = j = 0; l < 8; l = j) {
            int k = b0 >>> j & 1;
            StringBuilder stringbuilder = new StringBuilder().insert(0, s);
            j++;
            s = stringbuilder.append(k).toString();
         }

         if (i != abyte.length - 1) {
            s = new StringBuilder().insert(0, s).append(" ").toString();
         }
      }

      return s;
   }

   public static String spr_u252A__u201D_/* $VF was: spr┪” */(byte[] abyte) {
      String s = "";

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         s = new StringBuilder().insert(0, s).append(spr_u2031_[abyte[i] >>> 4 & 15]).toString();
         StringBuilder stringbuilder = new StringBuilder().insert(0, s);
         char c0 = spr_u2031_[abyte[i] & 15];
         i++;
         s = stringbuilder.append(c0).toString();
      }

      return s;
   }

   static {
      char[] achar = new char[16];
      boolean flag = true;
      achar[0] = '0';
      achar[1] = '1';
      achar[2] = '2';
      achar[3] = '3';
      achar[4] = '4';
      achar[5] = '5';
      achar[6] = '6';
      achar[7] = '7';
      achar[8] = '8';
      achar[9] = '9';
      achar[10] = 'a';
      achar[11] = 'b';
      achar[12] = 'c';
      achar[13] = 'd';
      achar[14] = 'e';
      achar[15] = 'f';
      spr_u2031_ = achar;
   }

   public static int spr_u2159__u2020_/* $VF was: spr⅙† */(byte[][] abyte) {
      int i = 1;

      int j;
      for (int k = j = 0; k < abyte.length; k = j) {
         k = 31 * i;
         byte[] abyte1 = abyte[j];
         j++;
         i = k + spr_u215A__u2020_/* $VF was: spr⅚† */(abyte1);
      }

      return i;
   }

   public static int spr_u251D__u2046_/* $VF was: spr┝⁆ */(byte[][][] abyte) {
      int i = 1;

      int j;
      for (int k = j = 0; k < abyte.length; k = j) {
         k = 31 * i;
         byte[][] abyte1 = abyte[j];
         j++;
         i = k + spr_u2159__u2020_/* $VF was: spr⅙† */(abyte1);
      }

      return i;
   }

   public static byte[] spr_u2109__u2020_/* $VF was: spr℉† */(byte[] abyte, int i) {
      return spr_u2528__u2046_/* $VF was: spr┨⁆ */(abyte, i, abyte.length);
   }

   public static byte[][] spr_u21A0__u2042_/* $VF was: spr↠⁂ */(byte[] abyte, int i) throws ArrayIndexOutOfBoundsException {
      if (i > abyte.length) {
         throw new ArrayIndexOutOfBoundsException();
      }

      byte[][] abyte3 = new byte[2][];
      boolean flag1 = true;
      byte[][] abyte1 = abyte3;
      byte[] abyte4 = new byte[i];
      boolean flag2 = true;
      abyte1[0] = abyte4;
      byte[] abyte2 = new byte[abyte.length - i];
      boolean flag = true;
      abyte1[1] = abyte2;
      System.arraycopy(abyte, 0, abyte1[0], 0, i);
      System.arraycopy(abyte, i, abyte1[1], 0, abyte.length - i);
      return abyte1;
   }

   public static int spr_u215A__u2020_/* $VF was: spr⅚† */(byte[] abyte) {
      int i = 1;

      int j;
      for (int k = j = 0; k < abyte.length; k = j) {
         i = 31 * i + abyte[j++];
      }

      return i;
   }

   public static byte[] spr_u2551__u2046_/* $VF was: spr║⁆ */(byte[][] abyte) {
      int i = abyte[0].length;
      byte[] abyte2 = new byte[abyte.length * i];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      int j = 0;

      int k;
      for (int l = k = 0; l < abyte.length; l = k) {
         System.arraycopy(abyte[k], 0, abyte1, j, i);
         k++;
         j += i;
      }

      return abyte1;
   }

   public static boolean spr_u2588__u2046_/* $VF was: spr█⁆ */(byte[][][] abyte, byte[][][] abyte1) {
      if (abyte.length != abyte1.length) {
         return false;
      }

      boolean flag = true;

      int i;
      for (int l = i = abyte.length - 1; l >= 0; l = --i) {
         if (abyte[i].length != abyte1[i].length) {
            return false;
         }

         int j;
         for (int k = j = abyte[i].length - 1; k >= 0; k = j) {
            byte[] abyte2 = abyte[i][j];
            byte[] abyte3 = abyte1[i][j];
            j--;
            flag &= spr_u2154__u2020_/* $VF was: spr⅔† */(abyte2, abyte3);
         }
      }

      return flag;
   }

   public static boolean spr_u21C7__u2046_/* $VF was: spr⇇⁆ */(byte[][] abyte, byte[][] abyte1) {
      if (abyte.length != abyte1.length) {
         return false;
      }

      boolean flag = true;

      int i;
      for (int j = i = abyte.length - 1; j >= 0; j = i) {
         byte[] abyte2 = abyte[i];
         byte[] abyte3 = abyte1[i];
         i--;
         flag &= spr_u2154__u2020_/* $VF was: spr⅔† */(abyte2, abyte3);
      }

      return flag;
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

   public static String spr_u253D__u2046_/* $VF was: spr┽⁆ */(byte[] abyte, String s, String s1) {
      String s2 = new String(s);

      int i;
      for (int j = i = 0; j < abyte.length; j = ++i) {
         s2 = new StringBuilder().insert(0, s2).append(spr_u2031_[abyte[i] >>> 4 & 15]).toString();
         s2 = new StringBuilder().insert(0, s2).append(spr_u2031_[abyte[i] & 15]).toString();
         if (i < abyte.length - 1) {
            s2 = new StringBuilder().insert(0, s2).append(s1).toString();
         }
      }

      return s2;
   }

   public static char[] spr_u2589__u2046_/* $VF was: spr▉⁆ */(byte[] abyte) {
      char[] achar1 = new char[abyte.length];
      char c0 = '\u0001';
      char[] achar = achar1;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         c0 = (char)abyte[i];
         i++;
         achar[k] = c0;
      }

      return achar;
   }

   public static byte[] spr_u2528__u2046_/* $VF was: spr┨⁆ */(byte[] abyte, int i, int j) {
      byte[] abyte2 = new byte[j - i];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, i, abyte1, 0, j - i);
      return abyte1;
   }

   public static byte[] spr_u25D1__u2046_/* $VF was: spr◑⁆ */(byte[] abyte, byte[] abyte1) {
      byte[] abyte3 = new byte[abyte.length];
      byte b0 = 1;
      byte[] abyte2 = abyte3;

      int i;
      for (int j = i = abyte.length - 1; j >= 0; j = i) {
         b0 = abyte[i];
         int k = i;
         b0 = (byte)(b0 ^ abyte1[i]);
         i--;
         abyte2[k] = b0;
      }

      return abyte2;
   }

   public static boolean spr_u2154__u2020_/* $VF was: spr⅔† */(byte[] abyte, byte[] abyte1) {
      if (abyte == null) {
         return abyte1 == null;
      }

      if (abyte1 == null) {
         return false;
      }

      if (abyte.length != abyte1.length) {
         return false;
      }

      boolean flag = true;

      int i;
      for (int j = i = abyte.length - 1; j >= 0; j = i) {
         boolean flag1 = flag & abyte[i] == abyte1[i];
         i--;
         flag = flag1;
      }

      return flag;
   }

   public static byte[] spr_u2102__u2020_/* $VF was: sprℂ† */(String s) {
      char[] achar = s.toUpperCase().toCharArray();
      int i = 0;

      int j;
      for (int j1 = j = 0; j1 < achar.length; j1 = ++j) {
         if (achar[j] >= '0' && achar[j] <= '9' || achar[j] >= 'A' && achar[j] <= 'F') {
            i++;
         }
      }

      byte[] abyte1 = new byte[i + 1 >> 1];
      boolean flag = true;
      byte[] abyte = abyte1;
      int k = i & 1;

      int l;
      for (int i1 = l = 0; i1 < achar.length; i1 = ++l) {
         if (achar[l] >= '0' && achar[l] <= '9') {
            abyte[k >> 1] = (byte)(abyte[k >> 1] << 4);
            abyte[k >> 1] = (byte)(abyte[k >> 1] | achar[l] - '0');
         } else {
            if (achar[l] < 'A' || achar[l] > 'F') {
               continue;
            }

            abyte[k >> 1] = (byte)(abyte[k >> 1] << 4);
            abyte[k >> 1] = (byte)(abyte[k >> 1] | achar[l] - 'A' + 10);
         }

         k++;
      }

      return abyte;
   }
}
