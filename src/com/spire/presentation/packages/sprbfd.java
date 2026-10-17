package com.spire.presentation.packages;

public class sprbfd implements sprff {
   private static final int[] spr_u2046_;
   private static final int[] spr_u2122_;
   private int[] spr_u2021_ ;
   private static final int[] spr_u2022_;
   private static final int[] spr_u00AE_;
   private static final byte[] spr_u00A9_ = new byte[]{1, 2, 4, 6, 8, 10, 12, 14, 15, 17, 19, 21, 23, 25, 27, 28};
   private static final byte[] spr_u2019_;
   private static final int[] spr_u00B6_;
   private static final int[] spr_u201C_;
   private static final int[] spr_u2018_;
   private static final int[] spr_u2020_;
   public static final int spr_u2026_ = 8;
   private static final short[] spr_u203C_;
   private static final int[] spr_u201D_;
   private static final byte[] spr_u2031_;

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      if (this.spr_u2021_ == null) {
         throw new IllegalStateException(sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("h-\u007fHI\u0006K\u0001B\r\f\u0006C\u001c\f\u0001B\u0001X\u0001M\u0004E\u001bI\f"));
      }

      if (i + 8 > abyte.length) {
         throw new sprjkd(sprylaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\\{G\u007f\u0012iGmTn@+Fd]+Ac]yF"));
      }

      if (j + 8 > abyte1.length) {
         throw new spreid(sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007Y\u001c\\\u001dXHN\u001dJ\u000eI\u001a\f\u001cC\u0007\f\u001bD\u0007^\u001c"));
      }

      this.spr_u232D__u21A1_/* $VF was: spr⌭↡ */(this.spr_u2021_, abyte, i, abyte1, j);
      return 8;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 8;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (sprt instanceof sprnld) {
         if (((sprnld)sprt).spr_u2447_/* $VF was: spr⑇ */().length > 8) {
            throw new IllegalArgumentException(sprylaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("OwX\u0012`Wr\u0012\u007f]d\u0012g]eU+\u001f+Ac]~^o\u0012iW+\n+PrFnA"));
         }

         this.spr_u2021_ = this.spr_u2540__u06E9_/* $VF was: spr╀۩ */((boolean)i, ((sprnld)sprt).spr_u2447_/* $VF was: spr⑇ */());
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0001B\u001eM\u0004E\f\f\u0018M\u001aM\u0005I\u001cI\u001a\f\u0018M\u001b_\rHHX\u0007\f,i;\f\u0001B\u0001XH\u0001H"
                  )
               )
               .append(sprt.getClass().getName())
               .toString()
         );
      }
   }

   static {
      short[] recoveredStaticArray0_0 = new short[8];
      boolean flag = true;
      recoveredStaticArray0_0[0] = 128;
      recoveredStaticArray0_0[1] = 64;
      recoveredStaticArray0_0[2] = 32;
      recoveredStaticArray0_0[3] = 16;
      recoveredStaticArray0_0[4] = 8;
      recoveredStaticArray0_0[5] = 4;
      recoveredStaticArray0_0[6] = 2;
      recoveredStaticArray0_0[7] = 1;
      spr_u203C_ = (short[])recoveredStaticArray0_0;
      int[] recoveredStaticArray0_1 = new int[24];
      flag = true;
      recoveredStaticArray0_1[0] = 8388608;
      recoveredStaticArray0_1[1] = 4194304;
      recoveredStaticArray0_1[2] = 2097152;
      recoveredStaticArray0_1[3] = 1048576;
      recoveredStaticArray0_1[4] = 524288;
      recoveredStaticArray0_1[5] = 262144;
      recoveredStaticArray0_1[6] = 131072;
      recoveredStaticArray0_1[7] = 65536;
      recoveredStaticArray0_1[8] = 32768;
      recoveredStaticArray0_1[9] = 16384;
      recoveredStaticArray0_1[10] = 8192;
      recoveredStaticArray0_1[11] = 4096;
      recoveredStaticArray0_1[12] = 2048;
      recoveredStaticArray0_1[13] = 1024;
      recoveredStaticArray0_1[14] = 512;
      recoveredStaticArray0_1[15] = 256;
      recoveredStaticArray0_1[16] = 128;
      recoveredStaticArray0_1[17] = 64;
      recoveredStaticArray0_1[18] = 32;
      recoveredStaticArray0_1[19] = 16;
      recoveredStaticArray0_1[20] = 8;
      recoveredStaticArray0_1[21] = 4;
      recoveredStaticArray0_1[22] = 2;
      recoveredStaticArray0_1[23] = 1;
      spr_u2046_ = recoveredStaticArray0_1;
      byte[] aint = new byte[56];
      flag = true;
      aint[0] = 56;
      aint[1] = 48;
      aint[2] = 40;
      aint[3] = 32;
      aint[4] = 24;
      aint[5] = 16;
      aint[6] = 8;
      aint[7] = 0;
      aint[8] = 57;
      aint[9] = 49;
      aint[10] = 41;
      aint[11] = 33;
      aint[12] = 25;
      aint[13] = 17;
      aint[14] = 9;
      aint[15] = 1;
      aint[16] = 58;
      aint[17] = 50;
      aint[18] = 42;
      aint[19] = 34;
      aint[20] = 26;
      aint[21] = 18;
      aint[22] = 10;
      aint[23] = 2;
      aint[24] = 59;
      aint[25] = 51;
      aint[26] = 43;
      aint[27] = 35;
      aint[28] = 62;
      aint[29] = 54;
      aint[30] = 46;
      aint[31] = 38;
      aint[32] = 30;
      aint[33] = 22;
      aint[34] = 14;
      aint[35] = 6;
      aint[36] = 61;
      aint[37] = 53;
      aint[38] = 45;
      aint[39] = 37;
      aint[40] = 29;
      aint[41] = 21;
      aint[42] = 13;
      aint[43] = 5;
      aint[44] = 60;
      aint[45] = 52;
      aint[46] = 44;
      aint[47] = 36;
      aint[48] = 28;
      aint[49] = 20;
      aint[50] = 12;
      aint[51] = 4;
      aint[52] = 27;
      aint[53] = 19;
      aint[54] = 11;
      aint[55] = 3;
      spr_u2031_ = (byte[])aint;
      aint = new byte[48];
      flag = true;
      aint[0] = 13;
      aint[1] = 16;
      aint[2] = 10;
      aint[3] = 23;
      aint[4] = 0;
      aint[5] = 4;
      aint[6] = 2;
      aint[7] = 27;
      aint[8] = 14;
      aint[9] = 5;
      aint[10] = 20;
      aint[11] = 9;
      aint[12] = 22;
      aint[13] = 18;
      aint[14] = 11;
      aint[15] = 3;
      aint[16] = 25;
      aint[17] = 7;
      aint[18] = 15;
      aint[19] = 6;
      aint[20] = 26;
      aint[21] = 19;
      aint[22] = 12;
      aint[23] = 1;
      aint[24] = 40;
      aint[25] = 51;
      aint[26] = 30;
      aint[27] = 36;
      aint[28] = 46;
      aint[29] = 54;
      aint[30] = 29;
      aint[31] = 39;
      aint[32] = 50;
      aint[33] = 44;
      aint[34] = 32;
      aint[35] = 47;
      aint[36] = 43;
      aint[37] = 48;
      aint[38] = 38;
      aint[39] = 55;
      aint[40] = 33;
      aint[41] = 52;
      aint[42] = 45;
      aint[43] = 41;
      aint[44] = 49;
      aint[45] = 35;
      aint[46] = 28;
      aint[47] = 31;
      spr_u2019_ = aint;
      int[] aint__int_table_734 = new int[64];
      flag = true;
      aint__int_table_734[0] = 16843776;
      aint__int_table_734[1] = 0;
      aint__int_table_734[2] = 65536;
      aint__int_table_734[3] = 16843780;
      aint__int_table_734[4] = 16842756;
      aint__int_table_734[5] = 66564;
      aint__int_table_734[6] = 4;
      aint__int_table_734[7] = 65536;
      aint__int_table_734[8] = 1024;
      aint__int_table_734[9] = 16843776;
      aint__int_table_734[10] = 16843780;
      aint__int_table_734[11] = 1024;
      aint__int_table_734[12] = 16778244;
      aint__int_table_734[13] = 16842756;
      aint__int_table_734[14] = 16777216;
      aint__int_table_734[15] = 4;
      aint__int_table_734[16] = 1028;
      aint__int_table_734[17] = 16778240;
      aint__int_table_734[18] = 16778240;
      aint__int_table_734[19] = 66560;
      aint__int_table_734[20] = 66560;
      aint__int_table_734[21] = 16842752;
      aint__int_table_734[22] = 16842752;
      aint__int_table_734[23] = 16778244;
      aint__int_table_734[24] = 65540;
      aint__int_table_734[25] = 16777220;
      aint__int_table_734[26] = 16777220;
      aint__int_table_734[27] = 65540;
      aint__int_table_734[28] = 0;
      aint__int_table_734[29] = 1028;
      aint__int_table_734[30] = 66564;
      aint__int_table_734[31] = 16777216;
      aint__int_table_734[32] = 65536;
      aint__int_table_734[33] = 16843780;
      aint__int_table_734[34] = 4;
      aint__int_table_734[35] = 16842752;
      aint__int_table_734[36] = 16843776;
      aint__int_table_734[37] = 16777216;
      aint__int_table_734[38] = 16777216;
      aint__int_table_734[39] = 1024;
      aint__int_table_734[40] = 16842756;
      aint__int_table_734[41] = 65536;
      aint__int_table_734[42] = 66560;
      aint__int_table_734[43] = 16777220;
      aint__int_table_734[44] = 1024;
      aint__int_table_734[45] = 4;
      aint__int_table_734[46] = 16778244;
      aint__int_table_734[47] = 66564;
      aint__int_table_734[48] = 16843780;
      aint__int_table_734[49] = 65540;
      aint__int_table_734[50] = 16842752;
      aint__int_table_734[51] = 16778244;
      aint__int_table_734[52] = 16777220;
      aint__int_table_734[53] = 1028;
      aint__int_table_734[54] = 66564;
      aint__int_table_734[55] = 16843776;
      aint__int_table_734[56] = 1028;
      aint__int_table_734[57] = 16778240;
      aint__int_table_734[58] = 16778240;
      aint__int_table_734[59] = 0;
      aint__int_table_734[60] = 65540;
      aint__int_table_734[61] = 66560;
      aint__int_table_734[62] = 0;
      aint__int_table_734[63] = 16842756;
      spr_u00B6_ = aint__int_table_734;
      aint__int_table_734 = new int[64];
      flag = true;
      aint__int_table_734[0] = -2146402272;
      aint__int_table_734[1] = -2147450880;
      aint__int_table_734[2] = 32768;
      aint__int_table_734[3] = 1081376;
      aint__int_table_734[4] = 1048576;
      aint__int_table_734[5] = 32;
      aint__int_table_734[6] = -2146435040;
      aint__int_table_734[7] = -2147450848;
      aint__int_table_734[8] = -2147483616;
      aint__int_table_734[9] = -2146402272;
      aint__int_table_734[10] = -2146402304;
      aint__int_table_734[11] = Integer.MIN_VALUE;
      aint__int_table_734[12] = -2147450880;
      aint__int_table_734[13] = 1048576;
      aint__int_table_734[14] = 32;
      aint__int_table_734[15] = -2146435040;
      aint__int_table_734[16] = 1081344;
      aint__int_table_734[17] = 1048608;
      aint__int_table_734[18] = -2147450848;
      aint__int_table_734[19] = 0;
      aint__int_table_734[20] = Integer.MIN_VALUE;
      aint__int_table_734[21] = 32768;
      aint__int_table_734[22] = 1081376;
      aint__int_table_734[23] = -2146435072;
      aint__int_table_734[24] = 1048608;
      aint__int_table_734[25] = -2147483616;
      aint__int_table_734[26] = 0;
      aint__int_table_734[27] = 1081344;
      aint__int_table_734[28] = 32800;
      aint__int_table_734[29] = -2146402304;
      aint__int_table_734[30] = -2146435072;
      aint__int_table_734[31] = 32800;
      aint__int_table_734[32] = 0;
      aint__int_table_734[33] = 1081376;
      aint__int_table_734[34] = -2146435040;
      aint__int_table_734[35] = 1048576;
      aint__int_table_734[36] = -2147450848;
      aint__int_table_734[37] = -2146435072;
      aint__int_table_734[38] = -2146402304;
      aint__int_table_734[39] = 32768;
      aint__int_table_734[40] = -2146435072;
      aint__int_table_734[41] = -2147450880;
      aint__int_table_734[42] = 32;
      aint__int_table_734[43] = -2146402272;
      aint__int_table_734[44] = 1081376;
      aint__int_table_734[45] = 32;
      aint__int_table_734[46] = 32768;
      aint__int_table_734[47] = Integer.MIN_VALUE;
      aint__int_table_734[48] = 32800;
      aint__int_table_734[49] = -2146402304;
      aint__int_table_734[50] = 1048576;
      aint__int_table_734[51] = -2147483616;
      aint__int_table_734[52] = 1048608;
      aint__int_table_734[53] = -2147450848;
      aint__int_table_734[54] = -2147483616;
      aint__int_table_734[55] = 1048608;
      aint__int_table_734[56] = 1081344;
      aint__int_table_734[57] = 0;
      aint__int_table_734[58] = -2147450880;
      aint__int_table_734[59] = 32800;
      aint__int_table_734[60] = Integer.MIN_VALUE;
      aint__int_table_734[61] = -2146435040;
      aint__int_table_734[62] = -2146402272;
      aint__int_table_734[63] = 1081344;
      spr_u2122_ = aint__int_table_734;
      aint__int_table_734 = new int[64];
      flag = true;
      aint__int_table_734[0] = 520;
      aint__int_table_734[1] = 134349312;
      aint__int_table_734[2] = 0;
      aint__int_table_734[3] = 134348808;
      aint__int_table_734[4] = 134218240;
      aint__int_table_734[5] = 0;
      aint__int_table_734[6] = 131592;
      aint__int_table_734[7] = 134218240;
      aint__int_table_734[8] = 131080;
      aint__int_table_734[9] = 134217736;
      aint__int_table_734[10] = 134217736;
      aint__int_table_734[11] = 131072;
      aint__int_table_734[12] = 134349320;
      aint__int_table_734[13] = 131080;
      aint__int_table_734[14] = 134348800;
      aint__int_table_734[15] = 520;
      aint__int_table_734[16] = 134217728;
      aint__int_table_734[17] = 8;
      aint__int_table_734[18] = 134349312;
      aint__int_table_734[19] = 512;
      aint__int_table_734[20] = 131584;
      aint__int_table_734[21] = 134348800;
      aint__int_table_734[22] = 134348808;
      aint__int_table_734[23] = 131592;
      aint__int_table_734[24] = 134218248;
      aint__int_table_734[25] = 131584;
      aint__int_table_734[26] = 131072;
      aint__int_table_734[27] = 134218248;
      aint__int_table_734[28] = 8;
      aint__int_table_734[29] = 134349320;
      aint__int_table_734[30] = 512;
      aint__int_table_734[31] = 134217728;
      aint__int_table_734[32] = 134349312;
      aint__int_table_734[33] = 134217728;
      aint__int_table_734[34] = 131080;
      aint__int_table_734[35] = 520;
      aint__int_table_734[36] = 131072;
      aint__int_table_734[37] = 134349312;
      aint__int_table_734[38] = 134218240;
      aint__int_table_734[39] = 0;
      aint__int_table_734[40] = 512;
      aint__int_table_734[41] = 131080;
      aint__int_table_734[42] = 134349320;
      aint__int_table_734[43] = 134218240;
      aint__int_table_734[44] = 134217736;
      aint__int_table_734[45] = 512;
      aint__int_table_734[46] = 0;
      aint__int_table_734[47] = 134348808;
      aint__int_table_734[48] = 134218248;
      aint__int_table_734[49] = 131072;
      aint__int_table_734[50] = 134217728;
      aint__int_table_734[51] = 134349320;
      aint__int_table_734[52] = 8;
      aint__int_table_734[53] = 131592;
      aint__int_table_734[54] = 131584;
      aint__int_table_734[55] = 134217736;
      aint__int_table_734[56] = 134348800;
      aint__int_table_734[57] = 134218248;
      aint__int_table_734[58] = 520;
      aint__int_table_734[59] = 134348800;
      aint__int_table_734[60] = 131592;
      aint__int_table_734[61] = 8;
      aint__int_table_734[62] = 134348808;
      aint__int_table_734[63] = 131584;
      spr_u201C_ = aint__int_table_734;
      aint__int_table_734 = new int[64];
      flag = true;
      aint__int_table_734[0] = 8396801;
      aint__int_table_734[1] = 8321;
      aint__int_table_734[2] = 8321;
      aint__int_table_734[3] = 128;
      aint__int_table_734[4] = 8396928;
      aint__int_table_734[5] = 8388737;
      aint__int_table_734[6] = 8388609;
      aint__int_table_734[7] = 8193;
      aint__int_table_734[8] = 0;
      aint__int_table_734[9] = 8396800;
      aint__int_table_734[10] = 8396800;
      aint__int_table_734[11] = 8396929;
      aint__int_table_734[12] = 129;
      aint__int_table_734[13] = 0;
      aint__int_table_734[14] = 8388736;
      aint__int_table_734[15] = 8388609;
      aint__int_table_734[16] = 1;
      aint__int_table_734[17] = 8192;
      aint__int_table_734[18] = 8388608;
      aint__int_table_734[19] = 8396801;
      aint__int_table_734[20] = 128;
      aint__int_table_734[21] = 8388608;
      aint__int_table_734[22] = 8193;
      aint__int_table_734[23] = 8320;
      aint__int_table_734[24] = 8388737;
      aint__int_table_734[25] = 1;
      aint__int_table_734[26] = 8320;
      aint__int_table_734[27] = 8388736;
      aint__int_table_734[28] = 8192;
      aint__int_table_734[29] = 8396928;
      aint__int_table_734[30] = 8396929;
      aint__int_table_734[31] = 129;
      aint__int_table_734[32] = 8388736;
      aint__int_table_734[33] = 8388609;
      aint__int_table_734[34] = 8396800;
      aint__int_table_734[35] = 8396929;
      aint__int_table_734[36] = 129;
      aint__int_table_734[37] = 0;
      aint__int_table_734[38] = 0;
      aint__int_table_734[39] = 8396800;
      aint__int_table_734[40] = 8320;
      aint__int_table_734[41] = 8388736;
      aint__int_table_734[42] = 8388737;
      aint__int_table_734[43] = 1;
      aint__int_table_734[44] = 8396801;
      aint__int_table_734[45] = 8321;
      aint__int_table_734[46] = 8321;
      aint__int_table_734[47] = 128;
      aint__int_table_734[48] = 8396929;
      aint__int_table_734[49] = 129;
      aint__int_table_734[50] = 1;
      aint__int_table_734[51] = 8192;
      aint__int_table_734[52] = 8388609;
      aint__int_table_734[53] = 8193;
      aint__int_table_734[54] = 8396928;
      aint__int_table_734[55] = 8388737;
      aint__int_table_734[56] = 8193;
      aint__int_table_734[57] = 8320;
      aint__int_table_734[58] = 8388608;
      aint__int_table_734[59] = 8396801;
      aint__int_table_734[60] = 128;
      aint__int_table_734[61] = 8388608;
      aint__int_table_734[62] = 8192;
      aint__int_table_734[63] = 8396928;
      spr_u00AE_ = aint__int_table_734;
      aint__int_table_734 = new int[64];
      flag = true;
      aint__int_table_734[0] = 256;
      aint__int_table_734[1] = 34078976;
      aint__int_table_734[2] = 34078720;
      aint__int_table_734[3] = 1107296512;
      aint__int_table_734[4] = 524288;
      aint__int_table_734[5] = 256;
      aint__int_table_734[6] = 1073741824;
      aint__int_table_734[7] = 34078720;
      aint__int_table_734[8] = 1074266368;
      aint__int_table_734[9] = 524288;
      aint__int_table_734[10] = 33554688;
      aint__int_table_734[11] = 1074266368;
      aint__int_table_734[12] = 1107296512;
      aint__int_table_734[13] = 1107820544;
      aint__int_table_734[14] = 524544;
      aint__int_table_734[15] = 1073741824;
      aint__int_table_734[16] = 33554432;
      aint__int_table_734[17] = 1074266112;
      aint__int_table_734[18] = 1074266112;
      aint__int_table_734[19] = 0;
      aint__int_table_734[20] = 1073742080;
      aint__int_table_734[21] = 1107820800;
      aint__int_table_734[22] = 1107820800;
      aint__int_table_734[23] = 33554688;
      aint__int_table_734[24] = 1107820544;
      aint__int_table_734[25] = 1073742080;
      aint__int_table_734[26] = 0;
      aint__int_table_734[27] = 1107296256;
      aint__int_table_734[28] = 34078976;
      aint__int_table_734[29] = 33554432;
      aint__int_table_734[30] = 1107296256;
      aint__int_table_734[31] = 524544;
      aint__int_table_734[32] = 524288;
      aint__int_table_734[33] = 1107296512;
      aint__int_table_734[34] = 256;
      aint__int_table_734[35] = 33554432;
      aint__int_table_734[36] = 1073741824;
      aint__int_table_734[37] = 34078720;
      aint__int_table_734[38] = 1107296512;
      aint__int_table_734[39] = 1074266368;
      aint__int_table_734[40] = 33554688;
      aint__int_table_734[41] = 1073741824;
      aint__int_table_734[42] = 1107820544;
      aint__int_table_734[43] = 34078976;
      aint__int_table_734[44] = 1074266368;
      aint__int_table_734[45] = 256;
      aint__int_table_734[46] = 33554432;
      aint__int_table_734[47] = 1107820544;
      aint__int_table_734[48] = 1107820800;
      aint__int_table_734[49] = 524544;
      aint__int_table_734[50] = 1107296256;
      aint__int_table_734[51] = 1107820800;
      aint__int_table_734[52] = 34078720;
      aint__int_table_734[53] = 0;
      aint__int_table_734[54] = 1074266112;
      aint__int_table_734[55] = 1107296256;
      aint__int_table_734[56] = 524544;
      aint__int_table_734[57] = 33554688;
      aint__int_table_734[58] = 1073742080;
      aint__int_table_734[59] = 524288;
      aint__int_table_734[60] = 0;
      aint__int_table_734[61] = 1074266112;
      aint__int_table_734[62] = 34078976;
      aint__int_table_734[63] = 1073742080;
      spr_u2018_ = aint__int_table_734;
      aint__int_table_734 = new int[64];
      flag = true;
      aint__int_table_734[0] = 536870928;
      aint__int_table_734[1] = 541065216;
      aint__int_table_734[2] = 16384;
      aint__int_table_734[3] = 541081616;
      aint__int_table_734[4] = 541065216;
      aint__int_table_734[5] = 16;
      aint__int_table_734[6] = 541081616;
      aint__int_table_734[7] = 4194304;
      aint__int_table_734[8] = 536887296;
      aint__int_table_734[9] = 4210704;
      aint__int_table_734[10] = 4194304;
      aint__int_table_734[11] = 536870928;
      aint__int_table_734[12] = 4194320;
      aint__int_table_734[13] = 536887296;
      aint__int_table_734[14] = 536870912;
      aint__int_table_734[15] = 16400;
      aint__int_table_734[16] = 0;
      aint__int_table_734[17] = 4194320;
      aint__int_table_734[18] = 536887312;
      aint__int_table_734[19] = 16384;
      aint__int_table_734[20] = 4210688;
      aint__int_table_734[21] = 536887312;
      aint__int_table_734[22] = 16;
      aint__int_table_734[23] = 541065232;
      aint__int_table_734[24] = 541065232;
      aint__int_table_734[25] = 0;
      aint__int_table_734[26] = 4210704;
      aint__int_table_734[27] = 541081600;
      aint__int_table_734[28] = 16400;
      aint__int_table_734[29] = 4210688;
      aint__int_table_734[30] = 541081600;
      aint__int_table_734[31] = 536870912;
      aint__int_table_734[32] = 536887296;
      aint__int_table_734[33] = 16;
      aint__int_table_734[34] = 541065232;
      aint__int_table_734[35] = 4210688;
      aint__int_table_734[36] = 541081616;
      aint__int_table_734[37] = 4194304;
      aint__int_table_734[38] = 16400;
      aint__int_table_734[39] = 536870928;
      aint__int_table_734[40] = 4194304;
      aint__int_table_734[41] = 536887296;
      aint__int_table_734[42] = 536870912;
      aint__int_table_734[43] = 16400;
      aint__int_table_734[44] = 536870928;
      aint__int_table_734[45] = 541081616;
      aint__int_table_734[46] = 4210688;
      aint__int_table_734[47] = 541065216;
      aint__int_table_734[48] = 4210704;
      aint__int_table_734[49] = 541081600;
      aint__int_table_734[50] = 0;
      aint__int_table_734[51] = 541065232;
      aint__int_table_734[52] = 16;
      aint__int_table_734[53] = 16384;
      aint__int_table_734[54] = 541065216;
      aint__int_table_734[55] = 4210704;
      aint__int_table_734[56] = 16384;
      aint__int_table_734[57] = 4194320;
      aint__int_table_734[58] = 536887312;
      aint__int_table_734[59] = 0;
      aint__int_table_734[60] = 541081600;
      aint__int_table_734[61] = 536870912;
      aint__int_table_734[62] = 4194320;
      aint__int_table_734[63] = 536887312;
      spr_u2020_ = aint__int_table_734;
      aint__int_table_734 = new int[64];
      flag = true;
      aint__int_table_734[0] = 2097152;
      aint__int_table_734[1] = 69206018;
      aint__int_table_734[2] = 67110914;
      aint__int_table_734[3] = 0;
      aint__int_table_734[4] = 2048;
      aint__int_table_734[5] = 67110914;
      aint__int_table_734[6] = 2099202;
      aint__int_table_734[7] = 69208064;
      aint__int_table_734[8] = 69208066;
      aint__int_table_734[9] = 2097152;
      aint__int_table_734[10] = 0;
      aint__int_table_734[11] = 67108866;
      aint__int_table_734[12] = 2;
      aint__int_table_734[13] = 67108864;
      aint__int_table_734[14] = 69206018;
      aint__int_table_734[15] = 2050;
      aint__int_table_734[16] = 67110912;
      aint__int_table_734[17] = 2099202;
      aint__int_table_734[18] = 2097154;
      aint__int_table_734[19] = 67110912;
      aint__int_table_734[20] = 67108866;
      aint__int_table_734[21] = 69206016;
      aint__int_table_734[22] = 69208064;
      aint__int_table_734[23] = 2097154;
      aint__int_table_734[24] = 69206016;
      aint__int_table_734[25] = 2048;
      aint__int_table_734[26] = 2050;
      aint__int_table_734[27] = 69208066;
      aint__int_table_734[28] = 2099200;
      aint__int_table_734[29] = 2;
      aint__int_table_734[30] = 67108864;
      aint__int_table_734[31] = 2099200;
      aint__int_table_734[32] = 67108864;
      aint__int_table_734[33] = 2099200;
      aint__int_table_734[34] = 2097152;
      aint__int_table_734[35] = 67110914;
      aint__int_table_734[36] = 67110914;
      aint__int_table_734[37] = 69206018;
      aint__int_table_734[38] = 69206018;
      aint__int_table_734[39] = 2;
      aint__int_table_734[40] = 2097154;
      aint__int_table_734[41] = 67108864;
      aint__int_table_734[42] = 67110912;
      aint__int_table_734[43] = 2097152;
      aint__int_table_734[44] = 69208064;
      aint__int_table_734[45] = 2050;
      aint__int_table_734[46] = 2099202;
      aint__int_table_734[47] = 69208064;
      aint__int_table_734[48] = 2050;
      aint__int_table_734[49] = 67108866;
      aint__int_table_734[50] = 69208066;
      aint__int_table_734[51] = 69206016;
      aint__int_table_734[52] = 2099200;
      aint__int_table_734[53] = 0;
      aint__int_table_734[54] = 2;
      aint__int_table_734[55] = 69208066;
      aint__int_table_734[56] = 0;
      aint__int_table_734[57] = 2099202;
      aint__int_table_734[58] = 69206016;
      aint__int_table_734[59] = 2048;
      aint__int_table_734[60] = 67108866;
      aint__int_table_734[61] = 67110912;
      aint__int_table_734[62] = 2048;
      aint__int_table_734[63] = 2097154;
      spr_u2022_ = aint__int_table_734;
      aint__int_table_734 = new int[64];
      flag = true;
      aint__int_table_734[0] = 268439616;
      aint__int_table_734[1] = 4096;
      aint__int_table_734[2] = 262144;
      aint__int_table_734[3] = 268701760;
      aint__int_table_734[4] = 268435456;
      aint__int_table_734[5] = 268439616;
      aint__int_table_734[6] = 64;
      aint__int_table_734[7] = 268435456;
      aint__int_table_734[8] = 262208;
      aint__int_table_734[9] = 268697600;
      aint__int_table_734[10] = 268701760;
      aint__int_table_734[11] = 266240;
      aint__int_table_734[12] = 268701696;
      aint__int_table_734[13] = 266304;
      aint__int_table_734[14] = 4096;
      aint__int_table_734[15] = 64;
      aint__int_table_734[16] = 268697600;
      aint__int_table_734[17] = 268435520;
      aint__int_table_734[18] = 268439552;
      aint__int_table_734[19] = 4160;
      aint__int_table_734[20] = 266240;
      aint__int_table_734[21] = 262208;
      aint__int_table_734[22] = 268697664;
      aint__int_table_734[23] = 268701696;
      aint__int_table_734[24] = 4160;
      aint__int_table_734[25] = 0;
      aint__int_table_734[26] = 0;
      aint__int_table_734[27] = 268697664;
      aint__int_table_734[28] = 268435520;
      aint__int_table_734[29] = 268439552;
      aint__int_table_734[30] = 266304;
      aint__int_table_734[31] = 262144;
      aint__int_table_734[32] = 266304;
      aint__int_table_734[33] = 262144;
      aint__int_table_734[34] = 268701696;
      aint__int_table_734[35] = 4096;
      aint__int_table_734[36] = 64;
      aint__int_table_734[37] = 268697664;
      aint__int_table_734[38] = 4096;
      aint__int_table_734[39] = 266304;
      aint__int_table_734[40] = 268439552;
      aint__int_table_734[41] = 64;
      aint__int_table_734[42] = 268435520;
      aint__int_table_734[43] = 268697600;
      aint__int_table_734[44] = 268697664;
      aint__int_table_734[45] = 268435456;
      aint__int_table_734[46] = 262144;
      aint__int_table_734[47] = 268439616;
      aint__int_table_734[48] = 0;
      aint__int_table_734[49] = 268701760;
      aint__int_table_734[50] = 262208;
      aint__int_table_734[51] = 268435520;
      aint__int_table_734[52] = 268697600;
      aint__int_table_734[53] = 268439552;
      aint__int_table_734[54] = 268439616;
      aint__int_table_734[55] = 0;
      aint__int_table_734[56] = 268701760;
      aint__int_table_734[57] = 266240;
      aint__int_table_734[58] = 266240;
      aint__int_table_734[59] = 4160;
      aint__int_table_734[60] = 4160;
      aint__int_table_734[61] = 262208;
      aint__int_table_734[62] = 268435456;
      aint__int_table_734[63] = 268701696;
      spr_u201D_ = aint__int_table_734;
   }

   public void spr_u232D__u21A1_/* $VF was: spr⌭↡ */(int[] aint, byte[] abyte, int i, byte[] abyte1, int j) {
      int i1 = (abyte[i + 0] & 255) << 24 | (abyte[i + 1] & 255) << 16 | (abyte[i + 2] & 255) << 8 | abyte[i + 3] & 255;
      int l = (abyte[i + 4] & 255) << 24 | (abyte[i + 5] & 255) << 16 | (abyte[i + 6] & 255) << 8 | abyte[i + 7] & 255;
      int k = (i1 >>> 4 ^ l) & 252645135;
      l ^= k;
      int j2;
      k = ((j2 = i1 ^ k << 4) >>> 16 ^ l) & 65535;
      l ^= k;
      i1 = j2 ^ k << 16;
      k = (l >>> 2 ^ i1) & 858993459;
      i1 ^= k;
      int l1;
      k = ((l1 = l ^ k << 2) >>> 8 ^ i1) & 16711935;
      i1 ^= k;
      l = ((l = l1 ^ k << 8) << 1 | l >>> 31 & 1) & -1;
      k = (i1 ^ l) & -1431655766;
      i1 ^= k;
      l ^= k;
      i1 = (i1 << 1 | i1 >>> 31 & 1) & -1;

      int j1;
      for (int j3 = j1 = 0; j3 < 8; j3 = j1) {
         k = (l << 28 | l >>> 4) ^ aint[j1 * 4 + 0];
         int k1;
         k1 = (k1 = spr_u2022_[k & 63]) | spr_u2018_[k >>> 8 & 63] | spr_u201C_[k >>> 16 & 63] | spr_u00B6_[k >>> 24 & 63];
         k = l ^ aint[j1 * 4 + 1];
         int l2;
         k1 = (l2 = k1 | spr_u201D_[k & 63]) | spr_u2020_[k >>> 8 & 63] | spr_u00AE_[k >>> 16 & 63] | spr_u2122_[k >>> 24 & 63];
         k = ((i1 ^= k1) << 28 | i1 >>> 4) ^ aint[j1 * 4 + 2];
         k1 = (k1 = spr_u2022_[k & 63]) | spr_u2018_[k >>> 8 & 63] | spr_u201C_[k >>> 16 & 63] | spr_u00B6_[k >>> 24 & 63];
         k = i1 ^ aint[j1 * 4 + 3];
         int i3;
         k1 = (i3 = k1 | spr_u201D_[k & 63]) | spr_u2020_[k >>> 8 & 63] | spr_u00AE_[k >>> 16 & 63] | spr_u2122_[k >>> 24 & 63];
         j1++;
         l ^= k1;
      }

      l = l << 31 | l >>> 1;
      k = (i1 ^ l) & -1431655766;
      i1 ^= k;
      l ^= k;
      int k2;
      k = ((k2 = i1 << 31 | i1 >>> 1) >>> 8 ^ l) & 16711935;
      l ^= k;
      k = ((i1 = k2 ^ k << 8) >>> 2 ^ l) & 858993459;
      l ^= k;
      i1 ^= k << 2;
      k = (l >>> 16 ^ i1) & 65535;
      i1 ^= k;
      int i2;
      k = ((i2 = l ^ k << 16) >>> 4 ^ i1) & 252645135;
      i1 ^= k;
      l = i2 ^ k << 4;
      abyte1[j + 0] = (byte)(l >>> 24 & 0xFF);
      abyte1[j + 1] = (byte)(l >>> 16 & 0xFF);
      abyte1[j + 2] = (byte)(l >>> 8 & 0xFF);
      abyte1[j + 3] = (byte)(l & 0xFF);
      abyte1[j + 4] = (byte)(i1 >>> 24 & 0xFF);
      abyte1[j + 5] = (byte)(i1 >>> 16 & 0xFF);
      abyte1[j + 6] = (byte)(i1 >>> 8 & 0xFF);
      abyte1[j + 7] = (byte)(i1 & 0xFF);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return "DES";
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   public int[] spr_u2540__u06E9_/* $VF was: spr╀۩ */(boolean i, byte[] abyte) {
      int[] aint1 = new int[32];
      int l3 = 1;
      int[] aint = aint1;
      boolean[] aboolean2 = new boolean[56];
      l3 = 1;
      boolean[] aboolean = aboolean2;
      aboolean2 = new boolean[56];
      l3 = 1;
      boolean[] aboolean1 = aboolean2;

      int j;
      for (int j2 = j = 0; j2 < 56; j2 = ++j) {
         byte b0 = spr_u2031_[j];
         aboolean[j] = (abyte[b0 >>> 3] & spr_u203C_[b0 & 7]) != 0;
      }

      for (int k2 = j = 0; k2 < 16; k2 = ++j) {
         int k;
         int l = (i ? (k = j << 1) : (k = 15 - j << 1)) + 1;
         aint[k] = aint[l] = 0;

         int i1;
         for (int l2 = i1 = 0; l2 < 28; l2 = ++i1) {
            int j1;
            if ((j1 = i1 + spr_u00A9_[j]) < 28) {
               aboolean1[i1] = aboolean[j1];
            } else {
               aboolean1[i1] = aboolean[j1 - 28];
            }
         }

         for (int i3 = i1 = 28; i3 < 56; i3 = ++i1) {
            int k1;
            if ((k1 = i1 + spr_u00A9_[j]) < 56) {
               aboolean1[i1] = aboolean[k1];
            } else {
               aboolean1[i1] = aboolean[k1 - 28];
            }
         }

         for (int j3 = i1 = 0; j3 < 24; j3 = ++i1) {
            if (aboolean1[spr_u2019_[i1]]) {
               aint[k] |= spr_u2046_[i1];
            }

            if (aboolean1[spr_u2019_[i1 + 24]]) {
               aint[l] |= spr_u2046_[i1];
            }
         }
      }

      int b1;
      for (int b2 = b1 = 0; b2 != 32; b2 = b1) {
         int l1 = aint[b1];
         int i2 = aint[b1 + 1];
         aint[b1] = (l1 & 16515072) << 6 | (l1 & 4032) << 10 | (i2 & 16515072) >>> 10 | (i2 & 4032) >>> 6;
         int k3 = b1 + 1;
         l3 = (l1 & 258048) << 12 | (l1 & 63) << 16 | (i2 & 258048) >>> 4 | i2 & 63;
         b1 += 2;
         aint[k3] = l3;
      }

      return aint;
   }


   public sprbfd() {
      super();
      this.spr_u2021_ = null;
      return;
   }
}
