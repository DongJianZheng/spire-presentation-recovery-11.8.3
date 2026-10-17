package com.spire.presentation.packages;

public class sprfzf {
   public final byte[] spr_u203C_;
   public final byte[] spr_u201D_;
   public final byte[] spr_u2031_;

   public int spr_u2555__u2247_/* $VF was: spr╕≇ */(byte[] abyte, int i, int j, short[] ashort, int k, int l) {
      int i1 = 1 << l;

      int k1;
      for (int k2 = k1 = 0; k2 < i1; k2 = ++k1) {
         if ((ashort[k + k1] & '\uffff') >= 12289) {
            return 0;
         }
      }

      int j1 = i1 * 14 + 7 >> 3;
      if (abyte == null) {
         return j1;
      }

      if (j1 > j) {
         return 0;
      }

      int l1 = i;
      int i2 = 0;
      byte b0 = 0;

      for (int j2 = k1 = 0; j2 < i1; j2 = ++k1) {
         j2 = i2 << 14;
         int l2 = ashort[k + k1];
         b0 += 14;
         i2 = j2 | l2 & 65535;

         for (byte b1 = b0; b1 >= 8; b1 = b0) {
            l2 = l1++;
            b0 -= 8;
            abyte[l2] = (byte)(i2 >> b0);
         }
      }

      if (b0 > 0) {
         abyte[l1] = (byte)(i2 << 8 - b0);
      }

      return j1;
   }

   public int spr_u2553__u2247_/* $VF was: spr╓≇ */(short[] ashort, int i, int j, byte[] abyte, int k, int l) {
      int i1;
      int j1;
      if ((j1 = (i1 = 1 << j) * 14 + 7 >> 3) > l) {
         return 0;
      }

      int l1 = k;
      int i2 = 0;
      byte b0 = 0;
      int k1 = 0;

      label31:
      while (true) {
         for (int k2 = k1; k2 < i1; k2 = k1) {
            k2 = i2 << 8;
            int l2 = abyte[l1] & 255;
            b0 += 8;
            l1++;
            i2 = k2 | l2;
            if (b0 < 14) {
               continue label31;
            }

            b0 -= 14;
            int j2;
            if ((j2 = i2 >>> b0 & 16383) >= 12289) {
               return 0;
            }

            l2 = i + k1;
            short short1 = (short)j2;
            k1++;
            ashort[l2] = short1;
         }

         if ((i2 & (1 << b0) - 1) != 0) {
            return 0;
         }

         return j1;
      }
   }

   public int spr_u3027__u2247_/* $VF was: spr〧≇ */(byte[] abyte, int i, int j, byte[] abyte1, int k, int l, int i1) {
      int j1 = 1 << l;
      int j2;
      int i2 = -(j2 = (1 << i1 - 1) - 1);

      int k1;
      for (int i4 = k1 = 0; i4 < j1; i4 = ++k1) {
         if (abyte1[k + k1] < i2 || abyte1[k + k1] > j2) {
            return 0;
         }
      }

      int l1 = j1 * i1 + 7 >> 3;
      if (abyte == null) {
         return l1;
      }

      if (l1 > j) {
         return 0;
      }

      int k2 = i;
      int l2 = 0;
      int j3 = 0;
      int i3 = (1 << i1) - 1;

      for (int k3 = k1 = 0; k3 < j1; k3 = ++k1) {
         l2 = l2 << i1 | abyte1[k + k1] & '\uffff' & i3;

         for (int l3 = j3 += i1; l3 >= 8; l3 = j3) {
            int j4 = k2++;
            j3 -= 8;
            abyte[j4] = (byte)(l2 >>> j3);
         }
      }

      if (j3 > 0) {
         abyte[k2++] = (byte)(l2 << 8 - j3);
      }

      return l1;
   }

   public sprfzf() {
      byte[] abyte2 = new byte[11];
      boolean flag2 = true;
      abyte2[0] = 0;
      abyte2[1] = 8;
      abyte2[2] = 8;
      abyte2[3] = 8;
      abyte2[4] = 8;
      abyte2[5] = 8;
      abyte2[6] = 7;
      abyte2[7] = 7;
      abyte2[8] = 6;
      abyte2[9] = 6;
      abyte2[10] = 5;
      this.spr_u203C_ = abyte2;
      byte[] abyte1 = new byte[11];
      boolean flag1 = true;
      abyte1[0] = 0;
      abyte1[1] = 8;
      abyte1[2] = 8;
      abyte1[3] = 8;
      abyte1[4] = 8;
      abyte1[5] = 8;
      abyte1[6] = 8;
      abyte1[7] = 8;
      abyte1[8] = 8;
      abyte1[9] = 8;
      abyte1[10] = 8;
      this.spr_u2031_ = abyte1;
      byte[] abyte = new byte[11];
      boolean flag = true;
      abyte[0] = 0;
      abyte[1] = 10;
      abyte[2] = 11;
      abyte[3] = 11;
      abyte[4] = 12;
      abyte[5] = 12;
      abyte[6] = 12;
      abyte[7] = 12;
      abyte[8] = 12;
      abyte[9] = 12;
      abyte[10] = 12;
      this.spr_u201D_ = abyte;
   }

   public int spr_u252B__u2328_/* $VF was: spr┫⌨ */(byte[] abyte, int i, int j, int k, byte[] abyte1, int l, int i1) {
      int j1;
      int k1;
      if ((k1 = (j1 = 1 << j) * k + 7 >> 3) > i1) {
         return 0;
      }

      int l1 = l;
      int i2 = 0;
      int j2 = 0;
      int i3 = 0;
      int k2 = (1 << k) - 1;
      int l2 = 1 << k - 1;

      while (i2 < j1) {
         int l3 = j2 << 8;
         int i4 = abyte1[l1] & 255;
         i3 += 8;
         l1++;
         j2 = l3 | i4;

         for (int k3 = i3; k3 >= k && i2 < j1; k3 = i3) {
            i3 -= k;
            int j3;
            if ((j3 = j2 >>> i3 & k2 | -(j2 >>> i3 & k2 & l2)) == -l2) {
               return 0;
            }

            i4 = i + i2;
            byte b0 = (byte)j3;
            i2++;
            abyte[i4] = b0;
         }
      }

      return (j2 & (1 << i3) - 1) != 0 ? 0 : k1;
   }

   public int spr_u2583__u2328_/* $VF was: spr▃⌨ */(short[] ashort, int i, int j, int k, byte[] abyte, int l, int i1) {
      int j1;
      int k1;
      if ((k1 = (j1 = 1 << j) * k + 7 >> 3) > i1) {
         return 0;
      }

      int l1 = l;
      int i2 = 0;
      int j2 = 0;
      int i3 = 0;
      int k2 = (1 << k) - 1;
      int l2 = 1 << k - 1;

      while (i2 < j1) {
         int l3 = j2 << 8;
         int i4 = abyte[l1] & 255;
         i3 += 8;
         l1++;
         j2 = l3 | i4;

         for (int k3 = i3; k3 >= k && i2 < j1; k3 = i3) {
            i3 -= k;
            int j3;
            if ((j3 = j2 >>> i3 & k2 | -(j2 >>> i3 & k2 & l2)) == -l2) {
               return 0;
            }

            j3 |= -(j3 & l2);
            i4 = i + i2;
            short short1 = (short)j3;
            i2++;
            ashort[i4] = short1;
         }
      }

      return (j2 & (1 << i3) - 1) != 0 ? 0 : k1;
   }

   public int spr_u2158__u2247_/* $VF was: spr⅘≇ */(short[] ashort, int i, int j, byte[] abyte, int k, int l) {
      int j1 = 1 << j;
      int i1 = k;
      int i2 = 0;
      int j2 = 0;
      int l1 = 0;

      int k1;
      label52:
      for (int j3 = k1 = 0; j3 < j1; j3 = k1) {
         if (l1 >= l) {
            return 0;
         }

         j3 = i2 << 8;
         int k3 = abyte[i1 + l1];
         l1++;
         i2 = j3 | k3 & 0xFF;
         int k2;
         int l2 = (k2 = i2 >>> j2) & 128;
         int i3 = k2 & 127;

         do {
            if (j2 == 0) {
               if (l1 >= l) {
                  return 0;
               }

               j3 = i2 << 8;
               k3 = abyte[i1 + l1];
               l1++;
               i2 = j3 | k3 & 255;
               j2 = 8;
            }

            if ((i2 >>> --j2 & 1) != 0) {
               if (l2 != 0 && i3 == 0) {
                  return 0;
               }

               k3 = i + k1;
               short short1 = (short)(l2 != 0 ? -i3 : i3);
               k1++;
               ashort[k3] = short1;
               continue label52;
            }

            i3 += 128;
         } while (i3 <= 2047);

         return 0;
      }

      return (i2 & (1 << j2) - 1) != 0 ? 0 : l1;
   }

   public int spr_u253E__u2328_/* $VF was: spr┾⌨ */(byte[] abyte, int i, int j, short[] ashort, int k, int l) {
      int j1 = 1 << l;
      int i1 = i;

      int k1;
      for (int i4 = k1 = 0; i4 < j1; i4 = ++k1) {
         if (ashort[k + k1] < -2047 || ashort[k + k1] > 2047) {
            return 0;
         }
      }

      int i2 = 0;
      int j2 = 0;
      int l1 = 0;

      for (int k3 = k1 = 0; k3 < j1; k3 = ++k1) {
         i2 <<= 1;
         int k2;
         if ((k2 = ashort[k + k1]) < 0) {
            k2 = -k2;
            i2 |= 1;
         }

         int l2 = k2;
         int i3;
         i2 = (i3 = i2 << 7) | l2 & 127;
         j2 += 8;
         l2 >>>= 7;
         int j3;
         i2 = (j3 = i2 << l2 + 1) | 1;

         for (int l3 = j2 = j2 + l2 + 1; l3 >= 8; l3 = j2) {
            j2 -= 8;
            if (abyte != null) {
               if (l1 >= j) {
                  return 0;
               }

               abyte[i1 + l1] = (byte)(i2 >>> j2);
            }

            l1++;
         }
      }

      if (j2 > 0) {
         if (abyte != null) {
            if (l1 >= j) {
               return 0;
            }

            abyte[i1 + l1] = (byte)(i2 << 8 - j2);
         }

         l1++;
      }

      return l1;
   }

   public int spr_u251A__u2247_/* $VF was: spr┚≇ */(byte[] abyte, int i, int j, short[] ashort, int k, int l, int i1) {
      int j1 = 1 << l;
      int j2;
      int i2 = -(j2 = (1 << i1 - 1) - 1);

      int k1;
      for (int i4 = k1 = 0; i4 < j1; i4 = ++k1) {
         if (ashort[k + k1] < i2 || ashort[k + k1] > j2) {
            return 0;
         }
      }

      int l1 = j1 * i1 + 7 >> 3;
      if (abyte == null) {
         return l1;
      }

      if (l1 > j) {
         return 0;
      }

      int k2 = i;
      int l2 = 0;
      int j3 = 0;
      int i3 = (1 << i1) - 1;

      for (int k3 = k1 = 0; k3 < j1; k3 = ++k1) {
         l2 = l2 << i1 | ashort[k + k1] & 4095 & i3;

         for (int l3 = j3 += i1; l3 >= 8; l3 = j3) {
            int j4 = k2++;
            j3 -= 8;
            abyte[j4] = (byte)(l2 >> j3);
         }
      }

      if (j3 > 0) {
         abyte[k2++] = (byte)(l2 << 8 - j3);
      }

      return l1;
   }
}
