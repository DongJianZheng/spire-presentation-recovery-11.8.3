package com.spire.presentation.packages;

public abstract class sprdnd {
   private static final int spr_u2026_ = -520093696;
   private static final long spr_u203C_ = 63331869759897600L;
   private static final int[] spr_u201D_ = spr_u201C__uFE3C_/* $VF was: spr“︼ */();
   private static final byte spr_u2031_ = -31;

   public static int spr_u258A__uFE3C_/* $VF was: spr▊︼ */(int[] aint, int i) {
      int j = aint[0];
      int k = 32 - i;
      aint[0] = j >>> i;
      int l = j << k;
      j = aint[1];
      aint[1] = j >>> i | l;
      l = j << k;
      j = aint[2];
      aint[2] = j >>> i | l;
      l = j << k;
      j = aint[3];
      aint[3] = j >>> i | l;
      return j << k;
   }

   public static void spr_u00AC__u06E9_/* $VF was: spr¬۩ */(byte[] abyte, byte[] abyte1, int i, int j) {
      int k = j;

      while (true) {
         j--;
         if (k <= 0) {
            return;
         }

         k = j;
         abyte[j] ^= abyte1[i + j];
      }
   }

   public static int spr_u2551__uFE3C_/* $VF was: spr║︼ */(int[] aint, int[] aint1) {
      int i = aint[0];
      aint1[0] = i >>> 1;
      int j = i << 31;
      aint1[1] = (i = aint[1]) >>> 1 | j;
      j = i << 31;
      i = aint[2];
      aint1[2] = i >>> 1 | j;
      j = i << 31;
      i = aint[3];
      aint1[3] = i >>> 1 | j;
      return i << 31;
   }

   public static void spr_u25D1__uFE3C_/* $VF was: spr◑︼ */(byte[] abyte, int[] aint) {
      sprtsa.spr_u2531__u201D_/* $VF was: spr┱” */(abyte, 0, aint);
   }

   public static void spr_u2578__uFE3B_/* $VF was: spr╸︻ */(long[] along, long[] along1) {
      long[] along4 = new long[2];
      boolean flag = true;
      along4[0] = along[0];
      along4[1] = along[1];
      long[] along2 = along4;
      along4 = new long[2];
      flag = true;
      long[] along3 = along4;

      int i;
      for (int l = i = 0; l < 2; l = ++i) {
         long j = along1[i];

         int k;
         for (int i1 = k = 63; i1 >= 0; i1 = --k) {
            if ((j & 1L << k) != 0L) {
               spr_u2042__uFE3C_/* $VF was: spr⁂︼ */(along3, along2);
            }

            if (spr_u322C__u20DD__uFE3C_/* $VF was: spr㈬⃝︼ */(along2) != 0L) {
               along2[0] ^= 63331869759897600L;
            }
         }
      }

      along[0] = along3[0];
      along[1] = along3[1];
   }

   public static int spr_u2585__uFE3B_/* $VF was: spr▅︻ */(int[] aint) {
      int i = aint[0];
      aint[0] = i >>> 1;
      int j = i << 31;
      aint[1] = (i = aint[1]) >>> 1 | j;
      j = i << 31;
      i = aint[2];
      aint[2] = i >>> 1 | j;
      j = i << 31;
      i = aint[3];
      aint[3] = i >>> 1 | j;
      return i << 31;
   }

   public static void spr_u3004__u2021_/* $VF was: spr〄‡ */(int[] aint, int[] aint1) {
      int[] aint2 = sprzra.spr_u2247__u2021_/* $VF was: spr≇‡ */(aint);
      int[] aint4 = new int[4];
      boolean flag = true;
      int[] aint3 = aint4;

      int i;
      for (int l = i = 0; l < 4; l = ++i) {
         int j = aint1[i];

         int k;
         for (int i1 = k = 31; i1 >= 0; i1 = --k) {
            if ((j & 1 << k) != 0) {
               spr_u257A__uFE3C_/* $VF was: spr╺︼ */(aint3, aint2);
            }

            if (spr_u2585__uFE3B_/* $VF was: spr▅︻ */(aint2) != 0) {
               aint2[0] ^= -520093696;
            }
         }
      }

      System.arraycopy(aint3, 0, aint, 0, 4);
   }

   public static byte[] spr_u2122__uFE3C_/* $VF was: spr™︼ */() {
      byte[] abyte = new byte[16];
      boolean flag = true;
      abyte[0] = -128;
      return abyte;
   }

   public static void spr_u2020__uFE3C_/* $VF was: spr†︼ */(int[] aint, int[] aint1) {
      int i = spr_u2158__uFE3C_/* $VF was: spr⅘︼ */(aint, 8, aint1);
      aint1[0] ^= spr_u201D_[i >>> 24];
   }

   public static void spr_u257A__uFE3C_/* $VF was: spr╺︼ */(int[] aint, int[] aint1) {
      aint[0] ^= aint1[0];
      aint[1] ^= aint1[1];
      aint[2] ^= aint1[2];
      aint[3] ^= aint1[3];
   }

   public static void spr_u2589__uFE3C_/* $VF was: spr▉︼ */(int[] aint) {
      if (spr_u2585__uFE3B_/* $VF was: spr▅︻ */(aint) != 0) {
         aint[0] ^= -520093696;
      }
   }

   public static long[] spr_u2553__uFE3B_/* $VF was: spr╓︻ */(byte[] abyte) {
      long[] along1 = new long[2];
      boolean flag = true;
      long[] along = along1;
      sprtsa.spr_u21A0__u201D_/* $VF was: spr↠” */(abyte, 0, along);
      return along;
   }

   public static void spr_u258E__uFE3B_/* $VF was: spr▎︻ */(int[] aint, int[] aint1) {
      if (spr_u2551__uFE3C_/* $VF was: spr║︼ */(aint, aint1) != 0) {
         aint1[0] ^= -520093696;
      }
   }

   public static void spr_u2534__uFE3C_/* $VF was: spr┴︼ */(int[] aint, int[] aint1, int[] aint2) {
      aint2[0] = aint[0] ^ aint1[0];
      aint2[1] = aint[1] ^ aint1[1];
      aint2[2] = aint[2] ^ aint1[2];
      aint2[3] = aint[3] ^ aint1[3];
   }

   public static void spr_u2102__uFE3C_/* $VF was: sprℂ︼ */(byte[] abyte, byte[] abyte1, byte[] abyte2) {
      int i = 0;

      do {
         byte b3 = abyte[i];
         int i1 = i;
         b3 = (byte)(b3 ^ abyte1[i]);
         i++;
         abyte2[i1] = b3;
         byte b2 = abyte[i];
         int l = i;
         b2 = (byte)(b2 ^ abyte1[i]);
         i++;
         abyte2[l] = b2;
         byte b1 = abyte[i];
         int k = i;
         b1 = (byte)(b1 ^ abyte1[i]);
         i++;
         abyte2[k] = b1;
         byte b0 = abyte[i];
         int j = i;
         b0 = (byte)(b0 ^ abyte1[i]);
         i++;
         abyte2[j] = b0;
      } while (i < 16);
   }

   public static void spr_u254B__uFE3C_/* $VF was: spr╋︼ */(long[] along, byte[] abyte) {
      sprtsa.spr_u2156__u201D_/* $VF was: spr⅖” */(along, abyte, 0);
   }

   public static long spr_u322C__u20DD__uFE3C_/* $VF was: spr㈬⃝︼ */(long[] along) {
      long i = along[0];
      along[0] = i >>> 1;
      long j = i << 63;
      along[1] = (i = along[1]) >>> 1 | j;
      return i << 63;
   }

   public static void spr_u2522__uFE3C_/* $VF was: spr┢︼ */(int[] aint) {
      int i = spr_u258A__uFE3C_/* $VF was: spr▊︼ */(aint, 8);
      aint[0] ^= spr_u201D_[i >>> 24];
   }

   public static void spr_u25D1__u2046_/* $VF was: spr◑⁆ */(byte[] abyte, byte[] abyte1) {
      int i = 0;

      do {
         int i1 = i;
         byte b3 = (byte)(abyte[i] ^ abyte1[i]);
         i++;
         abyte[i1] = b3;
         int l = i;
         byte b2 = (byte)(abyte[i] ^ abyte1[i]);
         i++;
         abyte[l] = b2;
         int k = i;
         byte b1 = (byte)(abyte[i] ^ abyte1[i]);
         i++;
         abyte[k] = b1;
         int j = i;
         byte b0 = (byte)(abyte[i] ^ abyte1[i]);
         i++;
         abyte[j] = b0;
      } while (i < 16);
   }

   public static byte spr_u3027__uFE3B_/* $VF was: spr〧︻ */(byte[] abyte) {
      int i = 0;
      int j = 0;

      do {
         int k = abyte[i] & 255;
         int j2 = i;
         int k2 = k >>> 1;
         i++;
         abyte[j2] = (byte)(k2 | j);
         j = (k & 1) << 7;
         k = abyte[i] & 255;
         int l1 = i;
         int i2 = k >>> 1;
         i++;
         abyte[l1] = (byte)(i2 | j);
         j = (k & 1) << 7;
         k = abyte[i] & 255;
         int j1 = i;
         int k1 = k >>> 1;
         i++;
         abyte[j1] = (byte)(k1 | j);
         j = (k & 1) << 7;
         k = abyte[i] & 255;
         int l = i;
         int i1 = k >>> 1;
         i++;
         abyte[l] = (byte)(i1 | j);
         j = (k & 1) << 7;
      } while (i < 16);

      return (byte)j;
   }

   public static void spr_u2589__uFE3B_/* $VF was: spr▉︻ */(int[] aint, byte[] abyte) {
      sprtsa.spr_u3020__u201D_/* $VF was: spr〠” */(aint, abyte, 0);
   }

   public static int spr_u2158__uFE3C_/* $VF was: spr⅘︼ */(int[] aint, int i, int[] aint1) {
      int j = aint[0];
      int k = 32 - i;
      aint1[0] = j >>> i;
      int l = j << k;
      j = aint[1];
      aint1[1] = j >>> i | l;
      l = j << k;
      j = aint[2];
      aint1[2] = j >>> i | l;
      l = j << k;
      j = aint[3];
      aint1[3] = j >>> i | l;
      return j << k;
   }

   public static void spr_u2042__uFE3C_/* $VF was: spr⁂︼ */(long[] along, long[] along1) {
      along[0] ^= along1[0];
      along[1] ^= along1[1];
   }

   public static long[] spr_u25A7__uFE3C_/* $VF was: spr▧︼ */() {
      long[] along = new long[2];
      boolean flag = true;
      along[0] = Long.MIN_VALUE;
      return along;
   }

   public static void spr_u2122__u06E9_/* $VF was: spr™۩ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
   }

   public static long spr_u2583__uFE3B_/* $VF was: spr▃︻ */(long[] along, long[] along1) {
      long i = along[0];
      along1[0] = i >>> 1;
      long j = i << 63;
      along1[1] = (i = along[1]) >>> 1 | j;
      return i << 63;
   }

   public static int[] spr_u2327__uFE3C_/* $VF was: spr⌧︼ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = Integer.MIN_VALUE;
      return aint;
   }

   public static int[] spr_u2514__uFE3C_/* $VF was: spr└︼ */(byte[] abyte) {
      int[] aint1 = new int[4];
      boolean flag = true;
      int[] aint = aint1;
      sprtsa.spr_u2531__u201D_/* $VF was: spr┱” */(abyte, 0, aint);
      return aint;
   }

   public static byte[] spr_u222E__uFE3C_/* $VF was: spr∮︼ */(int[] aint) {
      byte[] abyte1 = new byte[16];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprtsa.spr_u3020__u201D_/* $VF was: spr〠” */(aint, abyte, 0);
      return abyte;
   }

   public static byte[] spr_uFE3B__uFE3C_/* $VF was: spr︻︼ */(long[] along) {
      byte[] abyte1 = new byte[16];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprtsa.spr_u2156__u201D_/* $VF was: spr⅖” */(along, abyte, 0);
      return abyte;
   }

   public static void spr_u2440__uFE3C_/* $VF was: spr⑀︼ */(byte[] abyte, long[] along) {
      sprtsa.spr_u21A0__u201D_/* $VF was: spr↠” */(abyte, 0, along);
   }

   public static void spr_u25A0__uFE3B_/* $VF was: spr■︻ */(byte[] abyte, byte[] abyte1) {
      byte[] abyte2 = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      byte[] abyte4 = new byte[16];
      boolean flag = true;
      byte[] abyte3 = abyte4;

      int i;
      for (int k = i = 0; k < 16; k = ++i) {
         byte b0 = abyte1[i];

         int j;
         for (int l = j = 7; l >= 0; l = --j) {
            if ((b0 & 1 << j) != 0) {
               spr_u25D1__u2046_/* $VF was: spr◑⁆ */(abyte3, abyte2);
            }

            if (spr_u3027__uFE3B_/* $VF was: spr〧︻ */(abyte2) != 0) {
               abyte2[0] = (byte)(abyte2[0] ^ -31);
            }
         }
      }

      System.arraycopy(abyte3, 0, abyte, 0, 16);
   }

   public static byte spr_u258D__uFE3C_/* $VF was: spr▍︼ */(byte[] abyte, byte[] abyte1) {
      int i = 0;
      int j = 0;

      do {
         int k = abyte[i] & 255;
         int i2 = i;
         int j2 = k >>> 1;
         i++;
         abyte1[i2] = (byte)(j2 | j);
         j = (k & 1) << 7;
         k = abyte[i] & 255;
         int k1 = i;
         int l1 = k >>> 1;
         i++;
         abyte1[k1] = (byte)(l1 | j);
         j = (k & 1) << 7;
         k = abyte[i] & 255;
         int i1 = i;
         int j1 = k >>> 1;
         i++;
         abyte1[i1] = (byte)(j1 | j);
         j = (k & 1) << 7;
         k = abyte[i] & 255;
         int l = i;
         i1 = k >>> 1;
         i++;
         abyte1[l] = (byte)(i1 | j);
         j = (k & 1) << 7;
      } while (i < 16);

      return (byte)j;
   }


    private static  int[] spr_u201C__uFE3C_() {
        int n;
        int[] nArray = new int[256];
        int n2 = n = 0;
        while (n2 < 256) {
            int n3;
            int n4 = 0;
            int n5 = n3 = 7;
            while (n5 >= 0) {
                if ((n & 1 << n3) != 0) {
                    n4 ^= -520093696 >>> 7 - n3;
                }
                n5 = --n3;
            }
            nArray[n++] = n4;
            n2 = n;
        }
        return nArray;
    }
}
