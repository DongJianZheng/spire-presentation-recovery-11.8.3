package com.spire.presentation.packages;

public class sprebg {
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[11];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 101498;
      aint[2] = 208714;
      aint[3] = 428865;
      aint[4] = 892039;
      aint[5] = 1852696;
      aint[6] = 3842630;
      aint[7] = 7959734;
      aint[8] = 16468416;
      aint[9] = 34034726;
      aint[10] = 70265242;
      spr_u2031_ = aint;
   }

   public int spr_u2121__u2247_/* $VF was: spr℡≇ */(int i, short[] ashort, int j, int k) {
      int l = 1 << k;
      int j1 = -(i >>> 31);

      int i1;
      for (int l1 = i1 = 0; l1 < l; l1 = i1) {
         short short1 = ashort[j + i1];
         i += short1 * short1;
         i1++;
         j1 |= i;
      }

      int k1;
      return ((k1 = i | -(j1 >>> 31)) & 4294967295L) <= spr_u2031_[k] ? 1 : 0;
   }

   public void spr_u2595__u2328_/* $VF was: spr▕⌨ */(sprnvf sprnvf, short[] ashort, int i, int j) {
      int k = 1 << j;

      while (k > 0) {
         byte[] abyte1 = new byte[2];
         short short1 = 1;
         byte[] abyte = abyte1;
         sprnvf.spr_u2593__u224C_/* $VF was: spr▓≌ */(abyte, 0, 2);
         int l;
         if ((l = (abyte[0] & 255) << 8 | abyte[1] & 255) < 61445) {
            for (int i1 = l; i1 >= 12289; i1 = l) {
               l -= 12289;
            }

            int j1 = i;
            short1 = (short)l;
            i++;
            k--;
            ashort[j1] = short1;
         }
      }
   }

   public void spr_u232C__u2328_/* $VF was: spr⌬⌨ */(sprnvf sprnvf, short[] ashort, int i, int j, short[] ashort1, int k) {
      short[] ashort4 = new short[11];
      boolean flag = true;
      ashort4[0] = 0;
      ashort4[1] = 65;
      ashort4[2] = 67;
      ashort4[3] = 71;
      ashort4[4] = 77;
      ashort4[5] = 86;
      ashort4[6] = 100;
      ashort4[7] = 122;
      ashort4[8] = 154;
      ashort4[9] = 205;
      ashort4[10] = 287;
      short[] ashort2 = ashort4;
      ashort4 = new short[63];
      flag = true;
      short[] ashort3 = ashort4;
      int l;
      int i1 = (l = 1 << j) << 1;
      short short1 = ashort2[j];
      int k1 = l + short1;
      int l1 = k;

      int j1;
      for (int i4 = j1 = 0; i4 < k1; i4 = ++j1) {
         byte[] abyte1 = new byte[2];
         flag = true;
         byte[] abyte = abyte1;
         sprnvf.spr_u2593__u224C_/* $VF was: spr▓≌ */(abyte, 0, abyte.length);
         int i2 = (abyte[0] & 255) << 8 | abyte[1] & 255;
         int j2 = i2 - (24578 & (i2 - 24578 >>> 31) - 1);
         j2 -= 24578 & (j2 - 24578 >>> 31) - 1;
         int k3;
         j2 = (k3 = j2 - (12289 & (j2 - 12289 >>> 31) - 1)) | (i2 - 61445 >>> 31) - 1;
         if (j1 < l) {
            ashort[i + j1] = (short)j2;
         } else if (j1 < i1) {
            ashort1[l1 + j1 - l] = (short)j2;
         } else {
            ashort3[j1 - i1] = (short)j2;
         }
      }

      byte b0;
      for (byte b3 = b0 = 1; b3 <= short1; b3 = b0 <<= 1) {
         int i3 = 0;

         for (int j4 = j1 = 0; j4 < k1; j4 = ++j1) {
            byte b1;
            short short2;
            int j3;
            int k4;
            if (j1 < l) {
               b1 = 1;
               j3 = i + j1;
               short2 = ashort[j3];
               k4 = j1;
            } else if (j1 < i1) {
               b1 = 2;
               j3 = l1 + j1 - l;
               short2 = ashort1[j3];
               k4 = j1;
            } else {
               b1 = 3;
               j3 = j1 - i1;
               short2 = ashort3[j3];
               k4 = j1;
            }

            int k2 = k4 - i3;
            int l2 = (short2 >>> 15) - 1;
            i3 -= l2;
            if (j1 >= b0) {
               byte b2;
               short short3;
               int l3;
               int l4;
               if (j1 - b0 < l) {
                  b2 = 1;
                  l3 = i + j1 - b0;
                  short3 = ashort[l3];
                  l4 = l2;
               } else if (j1 - b0 < i1) {
                  b2 = 2;
                  l3 = l1 + (j1 - b0) - l;
                  short3 = ashort1[l3];
                  l4 = l2;
               } else {
                  b2 = 3;
                  l3 = j1 - b0 - i1;
                  short3 = ashort3[l3];
                  l4 = l2;
               }

               l2 = l4 & -((k2 & b0) + 511 >> 9);
               byte b4;
               if (b1 == 1) {
                  b4 = b2;
                  ashort[j3] = (short)(short2 ^ l2 & (short2 ^ short3));
               } else if (b1 == 2) {
                  b4 = b2;
                  ashort1[j3] = (short)(short2 ^ l2 & (short2 ^ short3));
               } else {
                  ashort3[j3] = (short)(short2 ^ l2 & (short2 ^ short3));
                  b4 = b2;
               }

               if (b4 == 1) {
                  ashort[l3] = (short)(short3 ^ l2 & (short2 ^ short3));
               } else if (b2 == 2) {
                  ashort1[l3] = (short)(short3 ^ l2 & (short2 ^ short3));
               } else {
                  ashort3[l3] = (short)(short3 ^ l2 & (short2 ^ short3));
               }
            }
         }
      }
   }

   public int spr_u250A__u2328_/* $VF was: spr┊⌨ */(short[] ashort, int i, short[] ashort1, int j, int k) {
      int l = 1 << k;
      int j1 = 0;
      int k1 = 0;

      int i1;
      for (int j2 = i1 = 0; j2 < l; j2 = i1) {
         short short1 = ashort[i + i1];
         int l1 = j1 + short1 * short1;
         k1 |= l1;
         short1 = ashort1[j + i1];
         j1 = l1 + short1 * short1;
         i1++;
         k1 |= j1;
      }

      int i2;
      return ((i2 = j1 | -(k1 >>> 31)) & 4294967295L) <= spr_u2031_[k] ? 1 : 0;
   }
}
