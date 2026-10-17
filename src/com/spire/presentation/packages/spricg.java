package com.spire.presentation.packages;

public class spricg {
   public static int spr_u2515__u224B_/* $VF was: spr┕≋ */(int i) {
      int l;
      int j = (l = i * 2730) >> 27;
      l = i - j * 49156;
      int j1;
      l = (j1 = 49155 - l) >> 31;
      int i1;
      int k = (i1 = j - l) & 1;
      return spr_u2538__u224B_/* $VF was: spr┸≋ */(((i1 >> 1) + k) * 98312 - i);
   }

   public static int spr_u258B__u224B_/* $VF was: spr▋≋ */(int[] aint, int i, int j, int k) {
      int k1;
      int i1 = (k1 = k * 2730) >> 25;
      k1 = k - i1 * 12289;
      int i2;
      k1 = (i2 = 12288 - k1) >> 31;
      int l1;
      int j1 = (l1 = i1 - k1) & 1;
      int l = l1 >> 1;
      int j2 = l + j1;
      l1--;
      aint[i] = j2;
      j1 = l1 & 1;
      aint[j] = (l1 >> 1) + j1;
      return spr_u2538__u224B_/* $VF was: spr┸≋ */(k - aint[i] * 2 * 12289);
   }

   public static void spr_u2021__u224B_/* $VF was: spr‡≋ */(byte[] abyte, short[] ashort, short[] ashort1) {
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte, (byte)0);
      int[] aint1 = new int[4];
      byte b0 = 1;
      int[] aint = aint1;

      int i;
      for (int j = i = 0; j < 256; j = i) {
         aint[0] = 196624 + 8 * ashort[0 + i] - 12289 * (2 * ashort1[0 + i] + ashort1[768 + i]);
         aint[1] = 196624 + 8 * ashort[256 + i] - 12289 * (2 * ashort1[256 + i] + ashort1[768 + i]);
         aint[2] = 196624 + 8 * ashort[512 + i] - 12289 * (2 * ashort1[512 + i] + ashort1[768 + i]);
         aint[3] = 196624 + 8 * ashort[768 + i] - 12289 * ashort1[768 + i];
         int k = i >>> 3;
         b0 = (byte)(abyte[i >>> 3] | spr_u2593__u224B_/* $VF was: spr▓≋ */(aint[0], aint[1], aint[2], aint[3]) << (i & 7));
         i++;
         abyte[k] = b0;
      }
   }

   public static void spr_u257A__u2243_/* $VF was: spr╺≃ */(short[] ashort, short[] ashort1, byte[] abyte, byte i) {
      byte[] aint2 = new byte[8];
      short short1 = 1;
      byte[] abyte1 = (byte[])aint2;
      abyte1[0] = (byte)i;
      aint2 = new byte[32];
      short1 = 1;
      byte[] abyte2 = aint2;
      sprazf.spr_u25A1__u224B_/* $VF was: spr□≋ */(abyte, abyte1, abyte2, 0, abyte2.length);
      int[] aint2__int_array_735_52 = new int[8];
      short1 = 1;
      int[] aint = aint2__int_array_735_52;
      aint2__int_array_735_52 = new int[4];
      short1 = 1;
      int[] aint1 = aint2__int_array_735_52;

      int k;
      for (int i1 = k = 0; i1 < 256; i1 = k) {
         int l = abyte2[k >>> 3] >>> (k & 7) & 1;
         int j = spr_u258B__u224B_/* $VF was: spr▋≋ */(aint, 0, 4, 8 * ashort1[0 + k] + 4 * l)
            + spr_u258B__u224B_/* $VF was: spr▋≋ */(aint, 1, 5, 8 * ashort1[256 + k] + 4 * l)
            + spr_u258B__u224B_/* $VF was: spr▋≋ */(aint, 2, 6, 8 * ashort1[512 + k] + 4 * l)
            + spr_u258B__u224B_/* $VF was: spr▋≋ */(aint, 3, 7, 8 * ashort1[768 + k] + 4 * l);
         j = 24577 - j >> 31;
         aint1[0] = ~j & aint[0] ^ j & aint[4];
         aint1[1] = ~j & aint[1] ^ j & aint[5];
         aint1[2] = ~j & aint[2] ^ j & aint[6];
         aint1[3] = ~j & aint[3] ^ j & aint[7];
         ashort[0 + k] = (short)(aint1[0] - aint1[3] & 3);
         ashort[256 + k] = (short)(aint1[1] - aint1[3] & 3);
         ashort[512 + k] = (short)(aint1[2] - aint1[3] & 3);
         int j1 = 768 + k;
         short1 = (short)(-j + 2 * aint1[3] & 3);
         k++;
         ashort[j1] = short1;
      }
   }

   public static short spr_u2593__u224B_/* $VF was: spr▓≋ */(int i, int j, int k, int l) {
      return (short)(spr_u2515__u224B_/* $VF was: spr┕≋ */(i) + spr_u2515__u224B_/* $VF was: spr┕≋ */(j) + spr_u2515__u224B_/* $VF was: spr┕≋ */(k) + spr_u2515__u224B_/* $VF was: spr┕≋ */(l) - 98312 >>> 31);
   }

   public static int spr_u2538__u224B_/* $VF was: spr┸≋ */(int i) {
      int j = i >> 31;
      return (i ^ j) - j;
   }
}
