package com.spire.presentation.packages;

@sprtea
public class sprqjp {
   private int spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private static sprqjp[] spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @sprtea
   public static void spr_u250E__u2526_/* $VF was: spr┎┦ */(sprmzo sprmzo, byte i, sprrgp sprrgp) {
      sprrgp.spr_u201D_ = (i & 0xFF & 128) == 0;
      int j = i & 0xFF & 127;
      sprqjp sprqjp = spr_u2020_[j];
      byte[] abyte = sprmzo.spr_u2046__u2514_/* $VF was: spr⁆└ */(sprqjp.spr_u2018_ - 1);
      sprpdja sprpdja = new sprpdja(abyte);

      try {
         spryyo spryyo = new spryyo(sprpdja, true);
         long k = spryyo.spr_u2500__u2517_/* $VF was: spr─┗ */(sprqjp.spr_u2026_);
         long l = spryyo.spr_u2500__u2517_/* $VF was: spr─┗ */(sprqjp.spr_u2031_);
         sprrgp.spr_u203C_ = (short)(sprqjp.spr_u201D_ * (k + sprqjp.spr_u203C_));
         sprrgp.spr_u2031_ = (short)(sprqjp.spr_u00B6_ * (l + sprqjp.spr_u201C_));
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   @sprtea
   public static byte spr_u2544__u251E_/* $VF was: spr╄┞ */(int i, int j) {
      int k;
      int l2;
      label65: {
         int l = sprrgga.spr_u2538__u224B_/* $VF was: spr┸≋ */(i);
         int i1 = sprrgga.spr_u2538__u224B_/* $VF was: spr┸≋ */(j);
         if (l == 0 && i1 < 1280) {
            int j2 = (i1 & 0xFF00) >> 8;
            k = 1 + 2 * j2;
            if (j < 0) {
               k++;
            }
         } else {
            if (l < 1280 && i1 == 0) {
               int i2 = (l & 0xFF00) >> 8;
               k = 11 + 2 * i2;
               l2 = i;
               break label65;
            }

            if (l > 4095 || i1 > 4095) {
               k = 127;
               l2 = i;
               break label65;
            }

            if (l > 768 || i1 > 768) {
               k = 123;
               l2 = i;
               break label65;
            }

            if (l > 64 || i1 > 64) {
               int l1 = (l - 1 & 3840) >> 8;
               int k2 = (i1 - 1 & 3840) >> 8;
               k = 87 + l1 * 12 + k2 * 4;
               l2 = i;
               break label65;
            }

            int j1 = (l - 1 & 240) >> 4;
            int k1 = (i1 - 1 & 240) >> 4;
            k = 23 + j1 * 16 + k1 * 4;
         }

         l2 = i;
      }

      if (l2 < 0) {
         k--;
      }

      if (j < 0) {
         k -= 2;
      }

      return (byte)k;
   }

   @sprtea
   public static void spr_u2587__u2526_/* $VF was: spr▇┦ */(spryqo spryqo, byte i, sprbyo sprbyo) {
      int j = i & 0xFF & 127;
      sprqjp sprqjp = spr_u2020_[j];
      spryqo.spr_u258E__u251A_/* $VF was: spr▎┚ */(sprrgga.spr_u2538__u224B_/* $VF was: spr┸≋ */(sprbyo.spr_u222D__u2524_/* $VF was: spr∭┤ */()) - sprqjp.spr_u203C_, sprqjp.spr_u2026_);
      spryqo.spr_u258E__u251A_/* $VF was: spr▎┚ */(sprrgga.spr_u2538__u224B_/* $VF was: spr┸≋ */(sprbyo.spr_u2555__u251C_/* $VF was: spr╕├ */()) - sprqjp.spr_u201C_, sprqjp.spr_u2031_);
   }

   private sprqjp(int a, int b, int c, int d, int e, int f, int g) {
      this.spr_u2018_ = a;
      this.spr_u2026_ = b;
      this.spr_u2031_ = c;
      this.spr_u203C_ = d;
      this.spr_u201C_ = e;
      this.spr_u201D_ = f;
      this.spr_u00B6_ = g;
   }

   static {
      sprqjp[] asprqjp = new sprqjp[128];
      boolean flag = true;
      boolean flag1 = false;
      asprqjp[0] = new sprqjp(2, 0, 8, 0, 0, 0, -1);
      asprqjp[1] = new sprqjp(2, 0, 8, 0, 0, 0, 1);
      asprqjp[2] = new sprqjp(2, 0, 8, 0, 256, 0, -1);
      asprqjp[3] = new sprqjp(2, 0, 8, 0, 256, 0, 1);
      asprqjp[4] = new sprqjp(2, 0, 8, 0, 512, 0, -1);
      asprqjp[5] = new sprqjp(2, 0, 8, 0, 512, 0, 1);
      asprqjp[6] = new sprqjp(2, 0, 8, 0, 768, 0, -1);
      asprqjp[7] = new sprqjp(2, 0, 8, 0, 768, 0, 1);
      asprqjp[8] = new sprqjp(2, 0, 8, 0, 1024, 0, -1);
      asprqjp[9] = new sprqjp(2, 0, 8, 0, 1024, 0, 1);
      asprqjp[10] = new sprqjp(2, 8, 0, 0, 0, -1, 0);
      asprqjp[11] = new sprqjp(2, 8, 0, 0, 0, 1, 0);
      asprqjp[12] = new sprqjp(2, 8, 0, 256, 0, -1, 0);
      asprqjp[13] = new sprqjp(2, 8, 0, 256, 0, 1, 0);
      asprqjp[14] = new sprqjp(2, 8, 0, 512, 0, -1, 0);
      asprqjp[15] = new sprqjp(2, 8, 0, 512, 0, 1, 0);
      asprqjp[16] = new sprqjp(2, 8, 0, 768, 0, -1, 0);
      asprqjp[17] = new sprqjp(2, 8, 0, 768, 0, 1, 0);
      asprqjp[18] = new sprqjp(2, 8, 0, 1024, 0, -1, 0);
      asprqjp[19] = new sprqjp(2, 8, 0, 1024, 0, 1, 0);
      asprqjp[20] = new sprqjp(2, 4, 4, 1, 1, -1, -1);
      asprqjp[21] = new sprqjp(2, 4, 4, 1, 1, 1, -1);
      asprqjp[22] = new sprqjp(2, 4, 4, 1, 1, -1, 1);
      asprqjp[23] = new sprqjp(2, 4, 4, 1, 1, 1, 1);
      asprqjp[24] = new sprqjp(2, 4, 4, 1, 17, -1, -1);
      asprqjp[25] = new sprqjp(2, 4, 4, 1, 17, 1, -1);
      asprqjp[26] = new sprqjp(2, 4, 4, 1, 17, -1, 1);
      asprqjp[27] = new sprqjp(2, 4, 4, 1, 17, 1, 1);
      asprqjp[28] = new sprqjp(2, 4, 4, 1, 33, -1, -1);
      asprqjp[29] = new sprqjp(2, 4, 4, 1, 33, 1, -1);
      asprqjp[30] = new sprqjp(2, 4, 4, 1, 33, -1, 1);
      asprqjp[31] = new sprqjp(2, 4, 4, 1, 33, 1, 1);
      asprqjp[32] = new sprqjp(2, 4, 4, 1, 49, -1, -1);
      asprqjp[33] = new sprqjp(2, 4, 4, 1, 49, 1, -1);
      asprqjp[34] = new sprqjp(2, 4, 4, 1, 49, -1, 1);
      asprqjp[35] = new sprqjp(2, 4, 4, 1, 49, 1, 1);
      asprqjp[36] = new sprqjp(2, 4, 4, 17, 1, -1, -1);
      asprqjp[37] = new sprqjp(2, 4, 4, 17, 1, 1, -1);
      asprqjp[38] = new sprqjp(2, 4, 4, 17, 1, -1, 1);
      asprqjp[39] = new sprqjp(2, 4, 4, 17, 1, 1, 1);
      asprqjp[40] = new sprqjp(2, 4, 4, 17, 17, -1, -1);
      asprqjp[41] = new sprqjp(2, 4, 4, 17, 17, 1, -1);
      asprqjp[42] = new sprqjp(2, 4, 4, 17, 17, -1, 1);
      asprqjp[43] = new sprqjp(2, 4, 4, 17, 17, 1, 1);
      asprqjp[44] = new sprqjp(2, 4, 4, 17, 33, -1, -1);
      asprqjp[45] = new sprqjp(2, 4, 4, 17, 33, 1, -1);
      asprqjp[46] = new sprqjp(2, 4, 4, 17, 33, -1, 1);
      asprqjp[47] = new sprqjp(2, 4, 4, 17, 33, 1, 1);
      asprqjp[48] = new sprqjp(2, 4, 4, 17, 49, -1, -1);
      asprqjp[49] = new sprqjp(2, 4, 4, 17, 49, 1, -1);
      asprqjp[50] = new sprqjp(2, 4, 4, 17, 49, -1, 1);
      asprqjp[51] = new sprqjp(2, 4, 4, 17, 49, 1, 1);
      asprqjp[52] = new sprqjp(2, 4, 4, 33, 1, -1, -1);
      asprqjp[53] = new sprqjp(2, 4, 4, 33, 1, 1, -1);
      asprqjp[54] = new sprqjp(2, 4, 4, 33, 1, -1, 1);
      asprqjp[55] = new sprqjp(2, 4, 4, 33, 1, 1, 1);
      asprqjp[56] = new sprqjp(2, 4, 4, 33, 17, -1, -1);
      asprqjp[57] = new sprqjp(2, 4, 4, 33, 17, 1, -1);
      asprqjp[58] = new sprqjp(2, 4, 4, 33, 17, -1, 1);
      asprqjp[59] = new sprqjp(2, 4, 4, 33, 17, 1, 1);
      asprqjp[60] = new sprqjp(2, 4, 4, 33, 33, -1, -1);
      asprqjp[61] = new sprqjp(2, 4, 4, 33, 33, 1, -1);
      asprqjp[62] = new sprqjp(2, 4, 4, 33, 33, -1, 1);
      asprqjp[63] = new sprqjp(2, 4, 4, 33, 33, 1, 1);
      asprqjp[64] = new sprqjp(2, 4, 4, 33, 49, -1, -1);
      asprqjp[65] = new sprqjp(2, 4, 4, 33, 49, 1, -1);
      asprqjp[66] = new sprqjp(2, 4, 4, 33, 49, -1, 1);
      asprqjp[67] = new sprqjp(2, 4, 4, 33, 49, 1, 1);
      asprqjp[68] = new sprqjp(2, 4, 4, 49, 1, -1, -1);
      asprqjp[69] = new sprqjp(2, 4, 4, 49, 1, 1, -1);
      asprqjp[70] = new sprqjp(2, 4, 4, 49, 1, -1, 1);
      asprqjp[71] = new sprqjp(2, 4, 4, 49, 1, 1, 1);
      asprqjp[72] = new sprqjp(2, 4, 4, 49, 17, -1, -1);
      asprqjp[73] = new sprqjp(2, 4, 4, 49, 17, 1, -1);
      asprqjp[74] = new sprqjp(2, 4, 4, 49, 17, -1, 1);
      asprqjp[75] = new sprqjp(2, 4, 4, 49, 17, 1, 1);
      asprqjp[76] = new sprqjp(2, 4, 4, 49, 33, -1, -1);
      asprqjp[77] = new sprqjp(2, 4, 4, 49, 33, 1, -1);
      asprqjp[78] = new sprqjp(2, 4, 4, 49, 33, -1, 1);
      asprqjp[79] = new sprqjp(2, 4, 4, 49, 33, 1, 1);
      asprqjp[80] = new sprqjp(2, 4, 4, 49, 49, -1, -1);
      asprqjp[81] = new sprqjp(2, 4, 4, 49, 49, 1, -1);
      asprqjp[82] = new sprqjp(2, 4, 4, 49, 49, -1, 1);
      asprqjp[83] = new sprqjp(2, 4, 4, 49, 49, 1, 1);
      asprqjp[84] = new sprqjp(3, 8, 8, 1, 1, -1, -1);
      asprqjp[85] = new sprqjp(3, 8, 8, 1, 1, 1, -1);
      asprqjp[86] = new sprqjp(3, 8, 8, 1, 1, -1, 1);
      asprqjp[87] = new sprqjp(3, 8, 8, 1, 1, 1, 1);
      asprqjp[88] = new sprqjp(3, 8, 8, 1, 257, -1, -1);
      asprqjp[89] = new sprqjp(3, 8, 8, 1, 257, 1, -1);
      asprqjp[90] = new sprqjp(3, 8, 8, 1, 257, -1, 1);
      asprqjp[91] = new sprqjp(3, 8, 8, 1, 257, 1, 1);
      asprqjp[92] = new sprqjp(3, 8, 8, 1, 513, -1, -1);
      asprqjp[93] = new sprqjp(3, 8, 8, 1, 513, 1, -1);
      asprqjp[94] = new sprqjp(3, 8, 8, 1, 513, -1, 1);
      asprqjp[95] = new sprqjp(3, 8, 8, 1, 513, 1, 1);
      asprqjp[96] = new sprqjp(3, 8, 8, 257, 1, -1, -1);
      asprqjp[97] = new sprqjp(3, 8, 8, 257, 1, 1, -1);
      asprqjp[98] = new sprqjp(3, 8, 8, 257, 1, -1, 1);
      asprqjp[99] = new sprqjp(3, 8, 8, 257, 1, 1, 1);
      asprqjp[100] = new sprqjp(3, 8, 8, 257, 257, -1, -1);
      asprqjp[101] = new sprqjp(3, 8, 8, 257, 257, 1, -1);
      asprqjp[102] = new sprqjp(3, 8, 8, 257, 257, -1, 1);
      asprqjp[103] = new sprqjp(3, 8, 8, 257, 257, 1, 1);
      asprqjp[104] = new sprqjp(3, 8, 8, 257, 513, -1, -1);
      asprqjp[105] = new sprqjp(3, 8, 8, 257, 513, 1, -1);
      asprqjp[106] = new sprqjp(3, 8, 8, 257, 513, -1, 1);
      asprqjp[107] = new sprqjp(3, 8, 8, 257, 513, 1, 1);
      asprqjp[108] = new sprqjp(3, 8, 8, 513, 1, -1, -1);
      asprqjp[109] = new sprqjp(3, 8, 8, 513, 1, 1, -1);
      asprqjp[110] = new sprqjp(3, 8, 8, 513, 1, -1, 1);
      asprqjp[111] = new sprqjp(3, 8, 8, 513, 1, 1, 1);
      asprqjp[112] = new sprqjp(3, 8, 8, 513, 257, -1, -1);
      asprqjp[113] = new sprqjp(3, 8, 8, 513, 257, 1, -1);
      asprqjp[114] = new sprqjp(3, 8, 8, 513, 257, -1, 1);
      asprqjp[115] = new sprqjp(3, 8, 8, 513, 257, 1, 1);
      asprqjp[116] = new sprqjp(3, 8, 8, 513, 513, -1, -1);
      asprqjp[117] = new sprqjp(3, 8, 8, 513, 513, 1, -1);
      asprqjp[118] = new sprqjp(3, 8, 8, 513, 513, -1, 1);
      asprqjp[119] = new sprqjp(3, 8, 8, 513, 513, 1, 1);
      asprqjp[120] = new sprqjp(4, 12, 12, 0, 0, -1, -1);
      asprqjp[121] = new sprqjp(4, 12, 12, 0, 0, 1, -1);
      asprqjp[122] = new sprqjp(4, 12, 12, 0, 0, -1, 1);
      asprqjp[123] = new sprqjp(4, 12, 12, 0, 0, 1, 1);
      asprqjp[124] = new sprqjp(5, 16, 16, 0, 0, -1, -1);
      asprqjp[125] = new sprqjp(5, 16, 16, 0, 0, 1, -1);
      asprqjp[126] = new sprqjp(5, 16, 16, 0, 0, -1, 1);
      asprqjp[127] = new sprqjp(5, 16, 16, 0, 0, 1, 1);
      spr_u2020_ = asprqjp;
   }
}
