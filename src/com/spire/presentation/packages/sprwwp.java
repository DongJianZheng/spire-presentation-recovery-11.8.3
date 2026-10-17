package com.spire.presentation.packages;


import com.spire.presentation.packages.sprkop;
import java.io.UnsupportedEncodingException;
public final class sprwwp {
   private static final byte[] spr_u201D_;
   private static final byte[] spr_u2031_;

   public static byte[] spr_u250A__u201D_/* $VF was: spr┊” */(String s) {
      int i;
      int j2 = i = s.length();

      while (true) {
         if (j2 <= 0) {
            j2 = i;
            break;
         }

         char c0;
         if ((c0 = s.charAt(i - 1)) != '=' && c0 != '\n' && c0 != '\r' && c0 != ' ' && c0 != '\t') {
            j2 = i;
            break;
         }

         j2 = --i;
      }

      byte[] abyte2 = new byte[(int)(j2 * 6L / 8L)];
      int l2 = 1;
      byte[] abyte = abyte2;
      int j = 0;
      int k = 0;
      int l = 0;

      int i1;
      for (j2 = i1 = 0; j2 < i; j2 = ++i1) {
         char c1;
         int j1;
         if ((c1 = s.charAt(i1)) >= 'A' && c1 <= 'Z') {
            j1 = c1 - 'A';
            j2 = l;
         } else if (c1 >= 'a' && c1 <= 'z') {
            j1 = c1 - 'G';
            j2 = l;
         } else if (c1 >= '0' && c1 <= '9') {
            j1 = c1 + 4;
            j2 = l;
         } else if (c1 != '+' && c1 != '-') {
            if (c1 != '/' && c1 != '_') {
               if (c1 != '\n' && c1 != '\r' && c1 != ' ' && c1 != '\t') {
                  return null;
               }
               continue;
            }

            j1 = 63;
            j2 = l;
         } else {
            j1 = 62;
            j2 = l;
         }

         j2 <<= 6;
         k++;
         l = j2 | (byte)j1;
         if (k % 4 == 0) {
            int i3 = j;
            int j3 = l >> 16;
            j++;
            abyte[i3] = (byte)j3;
            l2 = j;
            i3 = l >> 8;
            j++;
            abyte[l2] = (byte)i3;
            int k2 = j;
            byte b0 = (byte)l;
            j++;
            abyte[k2] = b0;
         }
      }

      if ((i1 = k % 4) == 1) {
         return null;
      }

      if (i1 == 2) {
         l <<= 12;
         int k1 = j;
         l2 = l >> 16;
         j++;
         abyte[k1] = (byte)l2;
         j2 = j;
      } else {
         if (i1 == 3) {
            l <<= 6;
            l2 = j;
            int i2 = l >> 16;
            j++;
            abyte[l2] = (byte)i2;
            int l1 = j;
            l2 = l >> 8;
            j++;
            abyte[l1] = (byte)l2;
         }

         j2 = j;
      }

      if (j2 == abyte.length) {
         return abyte;
      }

      byte[] abyte3 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte3;
      System.arraycopy(abyte, 0, abyte1, 0, j);
      return abyte1;
   }

   public static String spr_u2594__u252B_/* $VF was: spr▔┫ */(byte[] abyte) {
      return spr_u222E__u2536_/* $VF was: spr∮┶ */(abyte, spr_u2031_);
   }

   static {
      byte[] abyte = new byte[64];
      boolean flag = true;
      abyte[0] = 65;
      abyte[1] = 66;
      abyte[2] = 67;
      abyte[3] = 68;
      abyte[4] = 69;
      abyte[5] = 70;
      abyte[6] = 71;
      abyte[7] = 72;
      abyte[8] = 73;
      abyte[9] = 74;
      abyte[10] = 75;
      abyte[11] = 76;
      abyte[12] = 77;
      abyte[13] = 78;
      abyte[14] = 79;
      abyte[15] = 80;
      abyte[16] = 81;
      abyte[17] = 82;
      abyte[18] = 83;
      abyte[19] = 84;
      abyte[20] = 85;
      abyte[21] = 86;
      abyte[22] = 87;
      abyte[23] = 88;
      abyte[24] = 89;
      abyte[25] = 90;
      abyte[26] = 97;
      abyte[27] = 98;
      abyte[28] = 99;
      abyte[29] = 100;
      abyte[30] = 101;
      abyte[31] = 102;
      abyte[32] = 103;
      abyte[33] = 104;
      abyte[34] = 105;
      abyte[35] = 106;
      abyte[36] = 107;
      abyte[37] = 108;
      abyte[38] = 109;
      abyte[39] = 110;
      abyte[40] = 111;
      abyte[41] = 112;
      abyte[42] = 113;
      abyte[43] = 114;
      abyte[44] = 115;
      abyte[45] = 116;
      abyte[46] = 117;
      abyte[47] = 118;
      abyte[48] = 119;
      abyte[49] = 120;
      abyte[50] = 121;
      abyte[51] = 122;
      abyte[52] = 48;
      abyte[53] = 49;
      abyte[54] = 50;
      abyte[55] = 51;
      abyte[56] = 52;
      abyte[57] = 53;
      abyte[58] = 54;
      abyte[59] = 55;
      abyte[60] = 56;
      abyte[61] = 57;
      abyte[62] = 43;
      abyte[63] = 47;
      spr_u201D_ = abyte;
      abyte = new byte[64];
      flag = true;
      abyte[0] = 65;
      abyte[1] = 66;
      abyte[2] = 67;
      abyte[3] = 68;
      abyte[4] = 69;
      abyte[5] = 70;
      abyte[6] = 71;
      abyte[7] = 72;
      abyte[8] = 73;
      abyte[9] = 74;
      abyte[10] = 75;
      abyte[11] = 76;
      abyte[12] = 77;
      abyte[13] = 78;
      abyte[14] = 79;
      abyte[15] = 80;
      abyte[16] = 81;
      abyte[17] = 82;
      abyte[18] = 83;
      abyte[19] = 84;
      abyte[20] = 85;
      abyte[21] = 86;
      abyte[22] = 87;
      abyte[23] = 88;
      abyte[24] = 89;
      abyte[25] = 90;
      abyte[26] = 97;
      abyte[27] = 98;
      abyte[28] = 99;
      abyte[29] = 100;
      abyte[30] = 101;
      abyte[31] = 102;
      abyte[32] = 103;
      abyte[33] = 104;
      abyte[34] = 105;
      abyte[35] = 106;
      abyte[36] = 107;
      abyte[37] = 108;
      abyte[38] = 109;
      abyte[39] = 110;
      abyte[40] = 111;
      abyte[41] = 112;
      abyte[42] = 113;
      abyte[43] = 114;
      abyte[44] = 115;
      abyte[45] = 116;
      abyte[46] = 117;
      abyte[47] = 118;
      abyte[48] = 119;
      abyte[49] = 120;
      abyte[50] = 121;
      abyte[51] = 122;
      abyte[52] = 48;
      abyte[53] = 49;
      abyte[54] = 50;
      abyte[55] = 51;
      abyte[56] = 52;
      abyte[57] = 53;
      abyte[58] = 54;
      abyte[59] = 55;
      abyte[60] = 56;
      abyte[61] = 57;
      abyte[62] = 45;
      abyte[63] = 95;
      spr_u2031_ = abyte;
   }

   public static String spr_u251C__u201D_/* $VF was: spr├” */(byte[] abyte) {
      return spr_u222E__u2536_/* $VF was: spr∮┶ */(abyte, spr_u201D_);
   }

   private static /* synthetic */ String spr_u222E__u2536_(byte[] arg0, byte[] arg1) {
        int n;
        byte[] byArray = new byte[(arg0.length + 2) * 4 / 3];
        int n2 = 0;
        int n3 = arg0.length - arg0.length % 3;
        int n4 = n = 0;
        while (n4 < n3) {
            byte[] byArray2 = byArray;
            byte[] byArray3 = byArray;
            byArray2[n2++] = arg1[(arg0[n] & 0xFF) >> 2];
            byArray3[n2++] = arg1[(arg0[n] & 3) << 4 | (arg0[n + 1] & 0xFF) >> 4];
            byArray2[n2++] = arg1[(arg0[n + 1] & 0xF) << 2 | (arg0[n + 2] & 0xFF) >> 6];
            int n5 = n2++;
            byte by = arg1[arg0[n + 2] & 0x3F];
            byArray3[n5] = by;
            n4 = n += 3;
        }
        switch (arg0.length % 3) {
            case 1: {
                byte[] byArray4 = byArray;
                byte[] byArray5 = byArray;
                byArray4[n2++] = arg1[(arg0[n3] & 0xFF) >> 2];
                byArray5[n2++] = arg1[(arg0[n3] & 3) << 4];
                byArray4[n2++] = 61;
                byArray5[n2++] = 61;
                break;
            }
            case 2: {
                byte[] byArray6 = byArray;
                byte[] byArray7 = byArray;
                byArray6[n2++] = arg1[(arg0[n3] & 0xFF) >> 2];
                byArray7[n2++] = arg1[(arg0[n3] & 3) << 4 | (arg0[n3 + 1] & 0xFF) >> 4];
                byArray6[n2++] = arg1[(arg0[n3 + 1] & 0xF) << 2];
                byArray7[n2++] = 61;
                break;
            }
        }
        try {
            return new String(byArray, 0, n2, sprkop.spr_u2156__u201C_((String)"\u0007\u007f\u007fm\u0001o\u001be"));
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            throw new AssertionError((Object)unsupportedEncodingException);
        }
    }
}
