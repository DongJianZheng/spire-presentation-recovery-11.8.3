package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhxm;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprph;
import com.spire.presentation.packages.spruaf;
import com.spire.presentation.packages.sprxxm;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Vector;

public class sprsrg extends OutputStream implements sprph {
   public static final int spr_u222D_ = 20;
   private OutputStream spr_u21A1_;
   private int spr_u2328_;
   public static final int spr_u232E_ = 15;
   private short[] spr_u222B_;
   private int[] spr_u21C6_;
   public static final int spr_u06E9_ = -2097153;
   private static final int[] spr_u233A_ = new int[]{1, 4, 13, 40, 121, 364, 1093, 3280, 9841, 29524, 88573, 265720, 797161, 2391484};
   private int spr_u222C_;
   private final sprxxm spr_u2326_;
   private int spr_u2243_;
   private int spr_u2327_;
   private int spr_u232B_;
   private int spr_u2339_;
   public static final int spr_u21A0_ = 0;
   private int[] spr_u233B_;
   private boolean[] spr_u224C_;
   private int spr_u232D_;
   public boolean spr_u222E_;
   public static final int spr_u232C_ = 2097152;
   private boolean spr_u224B_;
   public boolean spr_uFE34_;
   private int[] spr_u2042_;
   private int spr_u2030_;
   public static final int spr_uFE3C_ = 10;
   private int[] spr_u2023_;
   private boolean spr_u2013_;
   public int spr_uFEFF__u2014_;
   private byte[] spr_u00AC_;
   public static final short[] spr_uFE3B_;
   private final int spr_u203B_;
   public int spr_u00A7_;
   public int spr_u2046_;
   private byte[] spr_u2122_;
   private final int spr_u2021_;
   public int spr_u2022_;
   private final Vector spr_u2031_ = new Vector();

   @Override
   public void finalize() throws Throwable {
      this.close();
      super.finalize();
   }

   @Override
   public void write(int i) throws IOException {
      int j = i & 0xFF;
      if (this.spr_u2243_ == j) {
         if (++this.spr_u232B_ > 254) {
            this.spr_u252E__u222B_/* $VF was: spr┮∫ */();
            this.spr_u2243_ = -1;
            this.spr_u232B_ = 0;
         }
      } else {
         if (this.spr_u2243_ >= 0) {
            this.spr_u252E__u222B_/* $VF was: spr┮∫ */();
         }

         this.spr_u2243_ = j;
         this.spr_u232B_ = 1;
      }
   }

   @Override
   public void close() throws IOException {
      if (!this.spr_uFE34_) {
         this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
         this.spr_uFE34_ = true;
         super.close();
         this.spr_u21A1_.close();
      }
   }

   public void spr_u2547__uFE34_/* $VF was: spr╇︴ */() throws IOException {
      if (!this.spr_u2013_) {
         if (this.spr_u232B_ > 0) {
            this.spr_u252E__u222B_/* $VF was: spr┮∫ */();
         }

         this.spr_u2243_ = -1;
         if (this.spr_u2022_ > 0) {
            this.spr_u2120__u222B_/* $VF was: spr℠∫ */();
         }

         this.spr_u2556__u222B_/* $VF was: spr╖∫ */();
         this.spr_u2013_ = true;
         this.flush();
      }
   }

   @Override
   public void flush() throws IOException {
      super.flush();
      this.spr_u21A1_.flush();
   }

   static {
      short[] ashort = new short[512];
      boolean flag = true;
      ashort[0] = 619;
      ashort[1] = 720;
      ashort[2] = 127;
      ashort[3] = 481;
      ashort[4] = 931;
      ashort[5] = 816;
      ashort[6] = 813;
      ashort[7] = 233;
      ashort[8] = 566;
      ashort[9] = 247;
      ashort[10] = 985;
      ashort[11] = 724;
      ashort[12] = 205;
      ashort[13] = 454;
      ashort[14] = 863;
      ashort[15] = 491;
      ashort[16] = 741;
      ashort[17] = 242;
      ashort[18] = 949;
      ashort[19] = 214;
      ashort[20] = 733;
      ashort[21] = 859;
      ashort[22] = 335;
      ashort[23] = 708;
      ashort[24] = 621;
      ashort[25] = 574;
      ashort[26] = 73;
      ashort[27] = 654;
      ashort[28] = 730;
      ashort[29] = 472;
      ashort[30] = 419;
      ashort[31] = 436;
      ashort[32] = 278;
      ashort[33] = 496;
      ashort[34] = 867;
      ashort[35] = 210;
      ashort[36] = 399;
      ashort[37] = 680;
      ashort[38] = 480;
      ashort[39] = 51;
      ashort[40] = 878;
      ashort[41] = 465;
      ashort[42] = 811;
      ashort[43] = 169;
      ashort[44] = 869;
      ashort[45] = 675;
      ashort[46] = 611;
      ashort[47] = 697;
      ashort[48] = 867;
      ashort[49] = 561;
      ashort[50] = 862;
      ashort[51] = 687;
      ashort[52] = 507;
      ashort[53] = 283;
      ashort[54] = 482;
      ashort[55] = 129;
      ashort[56] = 807;
      ashort[57] = 591;
      ashort[58] = 733;
      ashort[59] = 623;
      ashort[60] = 150;
      ashort[61] = 238;
      ashort[62] = 59;
      ashort[63] = 379;
      ashort[64] = 684;
      ashort[65] = 877;
      ashort[66] = 625;
      ashort[67] = 169;
      ashort[68] = 643;
      ashort[69] = 105;
      ashort[70] = 170;
      ashort[71] = 607;
      ashort[72] = 520;
      ashort[73] = 932;
      ashort[74] = 727;
      ashort[75] = 476;
      ashort[76] = 693;
      ashort[77] = 425;
      ashort[78] = 174;
      ashort[79] = 647;
      ashort[80] = 73;
      ashort[81] = 122;
      ashort[82] = 335;
      ashort[83] = 530;
      ashort[84] = 442;
      ashort[85] = 853;
      ashort[86] = 695;
      ashort[87] = 249;
      ashort[88] = 445;
      ashort[89] = 515;
      ashort[90] = 909;
      ashort[91] = 545;
      ashort[92] = 703;
      ashort[93] = 919;
      ashort[94] = 874;
      ashort[95] = 474;
      ashort[96] = 882;
      ashort[97] = 500;
      ashort[98] = 594;
      ashort[99] = 612;
      ashort[100] = 641;
      ashort[101] = 801;
      ashort[102] = 220;
      ashort[103] = 162;
      ashort[104] = 819;
      ashort[105] = 984;
      ashort[106] = 589;
      ashort[107] = 513;
      ashort[108] = 495;
      ashort[109] = 799;
      ashort[110] = 161;
      ashort[111] = 604;
      ashort[112] = 958;
      ashort[113] = 533;
      ashort[114] = 221;
      ashort[115] = 400;
      ashort[116] = 386;
      ashort[117] = 867;
      ashort[118] = 600;
      ashort[119] = 782;
      ashort[120] = 382;
      ashort[121] = 596;
      ashort[122] = 414;
      ashort[123] = 171;
      ashort[124] = 516;
      ashort[125] = 375;
      ashort[126] = 682;
      ashort[127] = 485;
      ashort[128] = 911;
      ashort[129] = 276;
      ashort[130] = 98;
      ashort[131] = 553;
      ashort[132] = 163;
      ashort[133] = 354;
      ashort[134] = 666;
      ashort[135] = 933;
      ashort[136] = 424;
      ashort[137] = 341;
      ashort[138] = 533;
      ashort[139] = 870;
      ashort[140] = 227;
      ashort[141] = 730;
      ashort[142] = 475;
      ashort[143] = 186;
      ashort[144] = 263;
      ashort[145] = 647;
      ashort[146] = 537;
      ashort[147] = 686;
      ashort[148] = 600;
      ashort[149] = 224;
      ashort[150] = 469;
      ashort[151] = 68;
      ashort[152] = 770;
      ashort[153] = 919;
      ashort[154] = 190;
      ashort[155] = 373;
      ashort[156] = 294;
      ashort[157] = 822;
      ashort[158] = 808;
      ashort[159] = 206;
      ashort[160] = 184;
      ashort[161] = 943;
      ashort[162] = 795;
      ashort[163] = 384;
      ashort[164] = 383;
      ashort[165] = 461;
      ashort[166] = 404;
      ashort[167] = 758;
      ashort[168] = 839;
      ashort[169] = 887;
      ashort[170] = 715;
      ashort[171] = 67;
      ashort[172] = 618;
      ashort[173] = 276;
      ashort[174] = 204;
      ashort[175] = 918;
      ashort[176] = 873;
      ashort[177] = 777;
      ashort[178] = 604;
      ashort[179] = 560;
      ashort[180] = 951;
      ashort[181] = 160;
      ashort[182] = 578;
      ashort[183] = 722;
      ashort[184] = 79;
      ashort[185] = 804;
      ashort[186] = 96;
      ashort[187] = 409;
      ashort[188] = 713;
      ashort[189] = 940;
      ashort[190] = 652;
      ashort[191] = 934;
      ashort[192] = 970;
      ashort[193] = 447;
      ashort[194] = 318;
      ashort[195] = 353;
      ashort[196] = 859;
      ashort[197] = 672;
      ashort[198] = 112;
      ashort[199] = 785;
      ashort[200] = 645;
      ashort[201] = 863;
      ashort[202] = 803;
      ashort[203] = 350;
      ashort[204] = 139;
      ashort[205] = 93;
      ashort[206] = 354;
      ashort[207] = 99;
      ashort[208] = 820;
      ashort[209] = 908;
      ashort[210] = 609;
      ashort[211] = 772;
      ashort[212] = 154;
      ashort[213] = 274;
      ashort[214] = 580;
      ashort[215] = 184;
      ashort[216] = 79;
      ashort[217] = 626;
      ashort[218] = 630;
      ashort[219] = 742;
      ashort[220] = 653;
      ashort[221] = 282;
      ashort[222] = 762;
      ashort[223] = 623;
      ashort[224] = 680;
      ashort[225] = 81;
      ashort[226] = 927;
      ashort[227] = 626;
      ashort[228] = 789;
      ashort[229] = 125;
      ashort[230] = 411;
      ashort[231] = 521;
      ashort[232] = 938;
      ashort[233] = 300;
      ashort[234] = 821;
      ashort[235] = 78;
      ashort[236] = 343;
      ashort[237] = 175;
      ashort[238] = 128;
      ashort[239] = 250;
      ashort[240] = 170;
      ashort[241] = 774;
      ashort[242] = 972;
      ashort[243] = 275;
      ashort[244] = 999;
      ashort[245] = 639;
      ashort[246] = 495;
      ashort[247] = 78;
      ashort[248] = 352;
      ashort[249] = 126;
      ashort[250] = 857;
      ashort[251] = 956;
      ashort[252] = 358;
      ashort[253] = 619;
      ashort[254] = 580;
      ashort[255] = 124;
      ashort[256] = 737;
      ashort[257] = 594;
      ashort[258] = 701;
      ashort[259] = 612;
      ashort[260] = 669;
      ashort[261] = 112;
      ashort[262] = 134;
      ashort[263] = 694;
      ashort[264] = 363;
      ashort[265] = 992;
      ashort[266] = 809;
      ashort[267] = 743;
      ashort[268] = 168;
      ashort[269] = 974;
      ashort[270] = 944;
      ashort[271] = 375;
      ashort[272] = 748;
      ashort[273] = 52;
      ashort[274] = 600;
      ashort[275] = 747;
      ashort[276] = 642;
      ashort[277] = 182;
      ashort[278] = 862;
      ashort[279] = 81;
      ashort[280] = 344;
      ashort[281] = 805;
      ashort[282] = 988;
      ashort[283] = 739;
      ashort[284] = 511;
      ashort[285] = 655;
      ashort[286] = 814;
      ashort[287] = 334;
      ashort[288] = 249;
      ashort[289] = 515;
      ashort[290] = 897;
      ashort[291] = 955;
      ashort[292] = 664;
      ashort[293] = 981;
      ashort[294] = 649;
      ashort[295] = 113;
      ashort[296] = 974;
      ashort[297] = 459;
      ashort[298] = 893;
      ashort[299] = 228;
      ashort[300] = 433;
      ashort[301] = 837;
      ashort[302] = 553;
      ashort[303] = 268;
      ashort[304] = 926;
      ashort[305] = 240;
      ashort[306] = 102;
      ashort[307] = 654;
      ashort[308] = 459;
      ashort[309] = 51;
      ashort[310] = 686;
      ashort[311] = 754;
      ashort[312] = 806;
      ashort[313] = 760;
      ashort[314] = 493;
      ashort[315] = 403;
      ashort[316] = 415;
      ashort[317] = 394;
      ashort[318] = 687;
      ashort[319] = 700;
      ashort[320] = 946;
      ashort[321] = 670;
      ashort[322] = 656;
      ashort[323] = 610;
      ashort[324] = 738;
      ashort[325] = 392;
      ashort[326] = 760;
      ashort[327] = 799;
      ashort[328] = 887;
      ashort[329] = 653;
      ashort[330] = 978;
      ashort[331] = 321;
      ashort[332] = 576;
      ashort[333] = 617;
      ashort[334] = 626;
      ashort[335] = 502;
      ashort[336] = 894;
      ashort[337] = 679;
      ashort[338] = 243;
      ashort[339] = 440;
      ashort[340] = 680;
      ashort[341] = 879;
      ashort[342] = 194;
      ashort[343] = 572;
      ashort[344] = 640;
      ashort[345] = 724;
      ashort[346] = 926;
      ashort[347] = 56;
      ashort[348] = 204;
      ashort[349] = 700;
      ashort[350] = 707;
      ashort[351] = 151;
      ashort[352] = 457;
      ashort[353] = 449;
      ashort[354] = 797;
      ashort[355] = 195;
      ashort[356] = 791;
      ashort[357] = 558;
      ashort[358] = 945;
      ashort[359] = 679;
      ashort[360] = 297;
      ashort[361] = 59;
      ashort[362] = 87;
      ashort[363] = 824;
      ashort[364] = 713;
      ashort[365] = 663;
      ashort[366] = 412;
      ashort[367] = 693;
      ashort[368] = 342;
      ashort[369] = 606;
      ashort[370] = 134;
      ashort[371] = 108;
      ashort[372] = 571;
      ashort[373] = 364;
      ashort[374] = 631;
      ashort[375] = 212;
      ashort[376] = 174;
      ashort[377] = 643;
      ashort[378] = 304;
      ashort[379] = 329;
      ashort[380] = 343;
      ashort[381] = 97;
      ashort[382] = 430;
      ashort[383] = 751;
      ashort[384] = 497;
      ashort[385] = 314;
      ashort[386] = 983;
      ashort[387] = 374;
      ashort[388] = 822;
      ashort[389] = 928;
      ashort[390] = 140;
      ashort[391] = 206;
      ashort[392] = 73;
      ashort[393] = 263;
      ashort[394] = 980;
      ashort[395] = 736;
      ashort[396] = 876;
      ashort[397] = 478;
      ashort[398] = 430;
      ashort[399] = 305;
      ashort[400] = 170;
      ashort[401] = 514;
      ashort[402] = 364;
      ashort[403] = 692;
      ashort[404] = 829;
      ashort[405] = 82;
      ashort[406] = 855;
      ashort[407] = 953;
      ashort[408] = 676;
      ashort[409] = 246;
      ashort[410] = 369;
      ashort[411] = 970;
      ashort[412] = 294;
      ashort[413] = 750;
      ashort[414] = 807;
      ashort[415] = 827;
      ashort[416] = 150;
      ashort[417] = 790;
      ashort[418] = 288;
      ashort[419] = 923;
      ashort[420] = 804;
      ashort[421] = 378;
      ashort[422] = 215;
      ashort[423] = 828;
      ashort[424] = 592;
      ashort[425] = 281;
      ashort[426] = 565;
      ashort[427] = 555;
      ashort[428] = 710;
      ashort[429] = 82;
      ashort[430] = 896;
      ashort[431] = 831;
      ashort[432] = 547;
      ashort[433] = 261;
      ashort[434] = 524;
      ashort[435] = 462;
      ashort[436] = 293;
      ashort[437] = 465;
      ashort[438] = 502;
      ashort[439] = 56;
      ashort[440] = 661;
      ashort[441] = 821;
      ashort[442] = 976;
      ashort[443] = 991;
      ashort[444] = 658;
      ashort[445] = 869;
      ashort[446] = 905;
      ashort[447] = 758;
      ashort[448] = 745;
      ashort[449] = 193;
      ashort[450] = 768;
      ashort[451] = 550;
      ashort[452] = 608;
      ashort[453] = 933;
      ashort[454] = 378;
      ashort[455] = 286;
      ashort[456] = 215;
      ashort[457] = 979;
      ashort[458] = 792;
      ashort[459] = 961;
      ashort[460] = 61;
      ashort[461] = 688;
      ashort[462] = 793;
      ashort[463] = 644;
      ashort[464] = 986;
      ashort[465] = 403;
      ashort[466] = 106;
      ashort[467] = 366;
      ashort[468] = 905;
      ashort[469] = 644;
      ashort[470] = 372;
      ashort[471] = 567;
      ashort[472] = 466;
      ashort[473] = 434;
      ashort[474] = 645;
      ashort[475] = 210;
      ashort[476] = 389;
      ashort[477] = 550;
      ashort[478] = 919;
      ashort[479] = 135;
      ashort[480] = 780;
      ashort[481] = 773;
      ashort[482] = 635;
      ashort[483] = 389;
      ashort[484] = 707;
      ashort[485] = 100;
      ashort[486] = 626;
      ashort[487] = 958;
      ashort[488] = 165;
      ashort[489] = 504;
      ashort[490] = 920;
      ashort[491] = 176;
      ashort[492] = 193;
      ashort[493] = 713;
      ashort[494] = 857;
      ashort[495] = 265;
      ashort[496] = 203;
      ashort[497] = 50;
      ashort[498] = 668;
      ashort[499] = 108;
      ashort[500] = 645;
      ashort[501] = 990;
      ashort[502] = 626;
      ashort[503] = 197;
      ashort[504] = 510;
      ashort[505] = 357;
      ashort[506] = 358;
      ashort[507] = 850;
      ashort[508] = 858;
      ashort[509] = 364;
      ashort[510] = 936;
      ashort[511] = 638;
      spr_uFE3B_ = ashort;
   }

   public sprsrg(OutputStream outputstream, int i) throws IOException {
      this.spr_u2326_ = new sprxxm();
      boolean[] aboolean = new boolean[256];
      boolean flag6 = true;
      this.spr_u224C_ = aboolean;
      byte[] abyte1 = new byte[18002];
      boolean flag3 = true;
      this.spr_u2122_ = abyte1;
      int[] aint2 = new int[258];
      boolean flag2 = true;
      this.spr_u233B_ = aint2;
      this.spr_u2243_ = -1;
      this.spr_u232B_ = 0;
      this.spr_uFE34_ = false;
      this.spr_u00AC_ = null;
      this.spr_u222B_ = null;
      this.spr_u2023_ = null;
      this.spr_u21C6_ = null;
      outputstream.write(66);
      outputstream.write(90);
      this.spr_u21A1_ = outputstream;
      this.spr_u2046_ = 0;
      this.spr_uFEFF__u2014_ = 32;
      this.spr_u232D_ = 50;
      sprsrg sprsrg;
      if (i > 9) {
         i = 9;
         sprsrg = this;
      } else {
         if (i < 1) {
            i = 1;
         }

         sprsrg = this;
      }

      this.spr_u203B_ = i;
      this.spr_u2021_ = 100000 * this.spr_u203B_ - 20;
      int j;
      byte[] abyte = new byte[(j = 100000 * this.spr_u203B_) + 1 + 20];
      boolean flag5 = true;
      this.spr_u00AC_ = abyte;
      short[] ashort = new short[j + 1 + 20];
      boolean flag4 = true;
      this.spr_u222B_ = ashort;
      int[] aint1 = new int[j];
      boolean flag1 = true;
      this.spr_u2023_ = aint1;
      int[] aint = new int[65537];
      boolean flag = true;
      this.spr_u21C6_ = aint;
      this.spr_u2042_ = this.spr_u2023_;
      outputstream.write(104);
      outputstream.write(48 + this.spr_u203B_);
      this.spr_u2327_ = 0;
      this.spr_u2326__u222B_/* $VF was: spr⌦∫ */();
   }

   public static void spr_u00B6__u232C_/* $VF was: spr¶⌬ */(byte[] abyte, int[] aint, int i, int j) {
      int[] aint5 = new int[260];
      int l7 = 1;
      int[] aint1 = aint5;
      aint5 = new int[516];
      l7 = 1;
      int[] aint2 = aint5;
      aint5 = new int[516];
      l7 = 1;
      int[] aint3 = aint5;

      int k1;
      for (int k5 = k1 = 0; k5 < i; k5 = k1) {
         int k7 = k1 + 1;
         l7 = (aint[k1] == 0 ? 1 : aint[k1]) << 8;
         k1++;
         aint2[k7] = l7;
      }

      while (true) {
         int k = i;
         int l = 0;
         int l5 = 1;
         aint3[aint2[aint1[0] = 0] = 0] = -2;

         for (int i3 = 1; l5 <= i; l5 = i3) {
            aint5 = aint2;
            l++;
            aint3[i3] = -1;
            aint1[l] = i3;
            int j2 = l;

            int k2;
            for (k2 = aint1[l]; aint5[k2] < aint2[aint1[j2 >> 1]]; j2 >>= 1) {
               aint5 = aint2;
               aint1[j2] = aint1[j2 >> 1];
            }

            i3++;
            aint1[j2] = k2;
         }

         if (l >= 260) {
            throw new IllegalStateException();
         }

         for (int i6 = l; i6 > 1; i6 = l) {
            int i1 = aint1[1];
            int i8 = aint1[l];
            l--;
            aint1[1] = i8;
            int k3 = 0;
            int k4 = 0;
            int l2 = 0;
            k3 = 1;
            l2 = aint1[1];
            int j6 = k3;

            label99: {
               while ((k4 = j6 << 1) <= l) {
                  if (k4 < l && aint2[aint1[k4 + 1]] < aint2[aint1[k4]]) {
                     k4++;
                  }

                  if (aint2[l2] < aint2[aint1[k4]]) {
                     aint5 = aint1;
                     break label99;
                  }

                  aint1[k3] = aint1[k4];
                  j6 = k3 = k4;
               }

               aint5 = aint1;
            }

            aint5[k3] = l2;
            int j1 = aint1[1];
            i8 = aint1[l];
            l--;
            aint1[1] = i8;
            int l3 = 0;
            int l4 = 0;
            int j5 = 0;
            l3 = 1;
            j5 = aint1[1];
            int k6 = l3;

            label110: {
               while ((l4 = k6 << 1) <= l) {
                  if (l4 < l && aint2[aint1[l4 + 1]] < aint2[aint1[l4]]) {
                     l4++;
                  }

                  if (aint2[j5] < aint2[aint1[l4]]) {
                     aint5 = aint1;
                     break label110;
                  }

                  aint1[l3] = aint1[l4];
                  k6 = l3 = l4;
               }

               aint5 = aint1;
            }

            k++;
            aint5[l3] = j5;
            aint3[i1] = aint3[j1] = k;
            aint2[k] = (aint2[i1] & -256) + (aint2[j1] & -256) | 1 + ((aint2[i1] & 0xFF) > (aint2[j1] & 0xFF) ? aint2[i1] & 0xFF : aint2[j1] & 0xFF);
            aint5 = aint2;
            l++;
            aint3[k] = -1;
            aint1[l] = k;
            int i4 = 0;
            int i5 = 0;
            i4 = l;

            for (i5 = aint1[l]; aint5[i5] < aint2[aint1[i4 >> 1]]; i4 >>= 1) {
               aint5 = aint2;
               aint1[i4] = aint1[i4 >> 1];
            }

            aint1[i4] = i5;
         }

         if (k >= 516) {
            throw new IllegalStateException();
         }

         int j4 = 0;

         for (int l6 = k1 = 1; l6 <= i; l6 = k1) {
            int l1 = 0;
            int i2 = k1;

            for (int[] aint4 = aint3; aint4[i2] >= 0; i2 = aint3[i2]) {
               aint4 = aint3;
               l1++;
            }

            abyte[k1 - 1] = (byte)l1;
            k1++;
            j4 |= j - l1;
         }

         if (j4 >= 0) {
            return;
         }

         for (int i7 = k1 = 1; i7 <= i; i7 = k1) {
            int j3 = aint2[k1] >> 8;
            j3 = 1 + j3 / 2;
            int j7 = k1;
            l7 = j3 << 8;
            k1++;
            aint2[j7] = l7;
         }
      }
   }

   public sprsrg(OutputStream outputstream) throws IOException {
      this(outputstream, 9);
   }

   private void spr_u252E__u222B_() throws IOException {
      if (this.spr_u2022_ > this.spr_u2021_) {
         this.spr_u2120__u222B_();
         this.spr_u2326__u222B_();
      }

      this.spr_u224C_[this.spr_u2243_] = true;
      switch (this.spr_u232B_) {
         case 1:

            this.spr_u00AC_[++this.spr_u2022_] = (byte)this.spr_u2243_;
            this.spr_u2326_.spr_u2586__u2476_(this.spr_u2243_);
            return;
         case 2:
            this.spr_u00AC_[++this.spr_u2022_] = (byte)this.spr_u2243_;
            this.spr_u00AC_[++this.spr_u2022_] = (byte)this.spr_u2243_;
            this.spr_u2326_.spr_u2586__u2476_(this.spr_u2243_);
            this.spr_u2326_.spr_u2586__u2476_(this.spr_u2243_);
            return;
         case 3:
            this.spr_u00AC_[++this.spr_u2022_] = (byte)this.spr_u2243_;
            this.spr_u00AC_[++this.spr_u2022_] = (byte)this.spr_u2243_;
            this.spr_u00AC_[++this.spr_u2022_] = (byte)this.spr_u2243_;
            this.spr_u2326_.spr_u2586__u2476_(this.spr_u2243_);
            this.spr_u2326_.spr_u2586__u2476_(this.spr_u2243_);
            this.spr_u2326_.spr_u2586__u2476_(this.spr_u2243_);
            return;
         default:
            this.spr_u00AC_[++this.spr_u2022_] = (byte)this.spr_u2243_;
            this.spr_u00AC_[++this.spr_u2022_] = (byte)this.spr_u2243_;
            this.spr_u00AC_[++this.spr_u2022_] = (byte)this.spr_u2243_;
            this.spr_u00AC_[++this.spr_u2022_] = (byte)this.spr_u2243_;
            this.spr_u00AC_[++this.spr_u2022_] = (byte)(this.spr_u232B_ - 4);
            this.spr_u224C_[this.spr_u232B_ - 4] = true;
            this.spr_u2326_.spr_u251B__u2502_(this.spr_u2243_, this.spr_u232B_);
      }
   }

   private void spr_u2120__u222B_() throws java.io.IOException {
      com.spire.presentation.packages.sprxxm recoveredValue0 = this.spr_u2326_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprxxm)(recoveredValue0)).spr_u25A9__u2501_();
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = this.spr_u2327_;
      int recoveredValue4 = com.spire.presentation.packages.spruaf.spr_u00AE__u2021_((int)(recoveredValue3), (int)(1));
      int recoveredValue5 = (recoveredValue4 ^ recoveredValue2);
      this.spr_u2327_ = recoveredValue5;
      this.spr_u2447__u222B_();
      this.spr_u258B__u232C_((long)(54156738319193L));
      this.spr_u2520__u232C_((int)(recoveredValue2));
      boolean recoveredValue6 = this.spr_u222E_;
      if ((recoveredValue6 ? 1 : 0) == 0) {
         this.spr_u2543__u232C_((int)(0));
         this.spr_u232E__u222B_();
         return;
      } else {
         this.spr_u2543__u232C_((int)(1));
         this.spr_u232E__u222B_();
         return;
      }
   }

   private /* synthetic */ void spr_u2326__u222B_() {
        int n;
        this.spr_u2326_.spr_u2021__u2502_();
        this.spr_u2022_ = 0;
        int n2 = n = 0;
        while (n2 < 256) {
            this.spr_u224C_[n++] = false;
            n2 = n;
        }
    }

   private void spr_u232E__u222B_() throws java.io.IOException {
      int recoveredValue0 = this.spr_u00A7_;
      this.spr_u251C__u232C_((int)(24), (int)(recoveredValue0));
      this.spr_u2551__u222B_();
      this.spr_u25A9__u222B_();
      return;
   }

   private void spr_u2556__u222B_() throws java.io.IOException {
      this.spr_u258B__u232C_((long)(25779555029136L));
      int recoveredValue1 = this.spr_u2327_;
      this.spr_u2520__u232C_((int)(recoveredValue1));
      this.spr_u232B__u222B_();
      return;
   }

   private void spr_u2520__u232C_(int arg0) throws java.io.IOException {
      int recoveredValue0 = (arg0 >>> 16);
      this.spr_u251C__u232C_((int)(16), (int)(recoveredValue0));
      int recoveredValue2 = (arg0 & 65535);
      this.spr_u251C__u232C_((int)(16), (int)(recoveredValue2));
      return;
   }

   private void spr_u258B__u232C_(long arg0) throws java.io.IOException {
      long recoveredValue0 = (arg0 >>> 24);
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (recoveredValue1 & 16777215);
      this.spr_u251C__u232C_((int)(24), (int)(recoveredValue2));
      int recoveredValue4 = (int)(arg0);
      int recoveredValue5 = (recoveredValue4 & 16777215);
      this.spr_u251C__u232C_((int)(24), (int)(recoveredValue5));
      return;
   }

   private void spr_u232B__u222B_() throws java.io.IOException {
      int recoveredValue0 = this.spr_uFEFF__u2014_;
      if (recoveredValue0 >= 32) {
         return;
      } else {
         java.io.OutputStream recoveredValue1 = this.spr_u21A1_;
         int recoveredValue2 = this.spr_u2046_;
         int recoveredValue3 = (recoveredValue2 >>> 24);
         ((java.io.OutputStream)(recoveredValue1)).write((int)(recoveredValue3));
         this.spr_u2046_ = 0;
         this.spr_uFEFF__u2014_ = 32;
         return;
      }
   }

   private void spr_u2543__u232C_(int arg0) throws java.io.IOException {
      int recoveredValue0 = this.spr_uFEFF__u2014_;
      int recoveredValue1 = (recoveredValue0 - 1);
      this.spr_uFEFF__u2014_ = recoveredValue1;
      int recoveredValue2 = this.spr_u2046_;
      int recoveredValue3 = this.spr_uFEFF__u2014_;
      int recoveredValue4 = (arg0 << recoveredValue3);
      int recoveredValue5 = (recoveredValue2 | recoveredValue4);
      this.spr_u2046_ = recoveredValue5;
      int recoveredValue6 = this.spr_uFEFF__u2014_;
      if (recoveredValue6 > 24) {
         return;
      } else {
         java.io.OutputStream recoveredValue7 = this.spr_u21A1_;
         int recoveredValue8 = this.spr_u2046_;
         int recoveredValue9 = (recoveredValue8 >>> 24);
         ((java.io.OutputStream)(recoveredValue7)).write((int)(recoveredValue9));
         int recoveredValue10 = this.spr_u2046_;
         int recoveredValue11 = (recoveredValue10 << 8);
         this.spr_u2046_ = recoveredValue11;
         int recoveredValue12 = this.spr_uFEFF__u2014_;
         int recoveredValue13 = (recoveredValue12 + 8);
         this.spr_uFEFF__u2014_ = recoveredValue13;
         return;
      }
   }

   private void spr_u2551__u222B_() {
      ((com.spire.presentation.packages.sprsrg)(this)).spr_u2030_ = 0;
      byte[] recoveredValue0 = new byte[256];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= 256) {
            int recoveredValue6 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2030_;
            int recoveredValue7 = (recoveredValue6 + 1);
            int recoveredValue8 = recoveredValue7;
            int recoveredValue9 = 0;
            int recoveredValue10 = (int)(recoveredValue9);
            int recoveredValue11 = (int)(0);
            looprecoveredValue12: while (true) {
               if (recoveredValue11 > recoveredValue8) {
                  int recoveredValue13 = 0;
                  int recoveredValue14 = 0;
                  int recoveredValue15 = 0;
                  int recoveredValue16 = (int)(recoveredValue15);
                  int recoveredValue17 = (int)(recoveredValue13);
                  int recoveredValue18 = (int)(recoveredValue14);
                  int recoveredValue19 = (int)(0);
                  looprecoveredValue20: while (true) {
                     int recoveredValue21 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
                     if (recoveredValue19 >= recoveredValue21) {
                        int recoveredValue22 = (int)(recoveredValue17);
                        int recoveredValue23 = (int)(recoveredValue18);
                        int recoveredValue24 = (int)(recoveredValue18);
                        looprecoveredValue25: while (true) {
                           if (recoveredValue24 <= 0) {
                              int[] recoveredValue26 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2042_;
                              int recoveredValue27 = recoveredValue22 + (1);
                              recoveredValue26[recoveredValue22] = recoveredValue8;
                              int[] recoveredValue28 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u233B_;
                              int recoveredValue29 = recoveredValue28[recoveredValue8];
                              int recoveredValue30 = (recoveredValue29 + 1);
                              recoveredValue28[recoveredValue8] = recoveredValue30;
                              ((com.spire.presentation.packages.sprsrg)(this)).spr_u2339_ = recoveredValue27;
                              return;
                           } else {
                              int recoveredValue31 = recoveredValue23 + (-1);
                              int recoveredValue32 = (recoveredValue31 & 1);
                              int recoveredValue33 = recoveredValue32;
                              int[] recoveredValue34 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2042_;
                              int recoveredValue35 = recoveredValue22 + (1);
                              recoveredValue34[recoveredValue22] = recoveredValue33;
                              int[] recoveredValue36 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u233B_;
                              int recoveredValue37 = recoveredValue36[recoveredValue33];
                              int recoveredValue38 = (recoveredValue37 + 1);
                              recoveredValue36[recoveredValue33] = recoveredValue38;
                              int recoveredValue39 = (recoveredValue31 >>> 1);
                              int recoveredValue40 = recoveredValue39;
                              int recoveredValue41 = (int)(recoveredValue35);
                              int recoveredValue42 = (int)(recoveredValue40);
                              int recoveredValue43 = (int)(recoveredValue39);
                              recoveredValue22 = recoveredValue41;
                              recoveredValue23 = recoveredValue42;
                              recoveredValue24 = recoveredValue43;
                              continue looprecoveredValue25;
                           }
                        }
                     } else {
                        byte[] recoveredValue44 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
                        int[] recoveredValue45 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                        int recoveredValue46 = recoveredValue45[recoveredValue16];
                        byte recoveredValue47 = recoveredValue44[recoveredValue46];
                        byte recoveredValue48 = recoveredValue47;
                        byte recoveredValue49 = recoveredValue1[0];
                        byte recoveredValue50 = recoveredValue49;
                        if (recoveredValue48 != recoveredValue50) {
                           int recoveredValue51 = 1;
                           int recoveredValue52 = (int)(recoveredValue50);
                           int recoveredValue53 = (int)(recoveredValue51);
                           looprecoveredValue54: while (true) {
                              int recoveredValue55 = recoveredValue52;
                              byte recoveredValue56 = recoveredValue1[recoveredValue53];
                              byte recoveredValue57 = recoveredValue56;
                              int recoveredValue58 = recoveredValue53 + (1);
                              recoveredValue1[recoveredValue53] = (byte)(recoveredValue55);
                              if (recoveredValue48 != recoveredValue57) {
                                 int recoveredValue59 = (int)(recoveredValue57);
                                 int recoveredValue60 = (int)(recoveredValue58);
                                 recoveredValue52 = recoveredValue59;
                                 recoveredValue53 = recoveredValue60;
                                 continue looprecoveredValue54;
                              } else {
                                 recoveredValue1[0] = recoveredValue57;
                                 int recoveredValue61 = (int)(recoveredValue17);
                                 int recoveredValue62 = (int)(recoveredValue18);
                                 int recoveredValue63 = (int)(recoveredValue55);
                                 int recoveredValue64 = (int)(recoveredValue18);
                                 looprecoveredValue65: while (true) {
                                    if (recoveredValue64 <= 0) {
                                       int[] recoveredValue66 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2042_;
                                       int recoveredValue67 = recoveredValue61 + (1);
                                       recoveredValue66[recoveredValue61] = recoveredValue58;
                                       int[] recoveredValue68 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u233B_;
                                       int recoveredValue69 = recoveredValue68[recoveredValue58];
                                       int recoveredValue70 = (recoveredValue69 + 1);
                                       recoveredValue68[recoveredValue58] = recoveredValue70;
                                       int recoveredValue71 = recoveredValue16 + (1);
                                       int recoveredValue72 = (int)(recoveredValue71);
                                       int recoveredValue73 = (int)(recoveredValue67);
                                       int recoveredValue74 = (int)(recoveredValue62);
                                       int recoveredValue75 = (int)(recoveredValue71);
                                       recoveredValue16 = recoveredValue72;
                                       recoveredValue17 = recoveredValue73;
                                       recoveredValue18 = recoveredValue74;
                                       recoveredValue19 = recoveredValue75;
                                       continue looprecoveredValue20;
                                    } else {
                                       int recoveredValue76 = recoveredValue62 + (-1);
                                       int recoveredValue77 = (recoveredValue76 & 1);
                                       int recoveredValue78 = recoveredValue77;
                                       int[] recoveredValue79 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2042_;
                                       int recoveredValue80 = recoveredValue61 + (1);
                                       recoveredValue79[recoveredValue61] = recoveredValue78;
                                       int[] recoveredValue81 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u233B_;
                                       int recoveredValue82 = recoveredValue81[recoveredValue78];
                                       int recoveredValue83 = (recoveredValue82 + 1);
                                       recoveredValue81[recoveredValue78] = recoveredValue83;
                                       int recoveredValue84 = (recoveredValue76 >>> 1);
                                       int recoveredValue85 = recoveredValue84;
                                       int recoveredValue86 = (int)(recoveredValue80);
                                       int recoveredValue87 = (int)(recoveredValue85);
                                       int recoveredValue88 = (int)(recoveredValue78);
                                       int recoveredValue89 = (int)(recoveredValue84);
                                       recoveredValue61 = recoveredValue86;
                                       recoveredValue62 = recoveredValue87;
                                       recoveredValue63 = recoveredValue88;
                                       recoveredValue64 = recoveredValue89;
                                       continue looprecoveredValue65;
                                    }
                                 }
                              }
                           }
                        } else {
                           int recoveredValue90 = recoveredValue18 + (1);
                           int recoveredValue91 = recoveredValue16 + (1);
                           int recoveredValue92 = (int)(recoveredValue91);
                           int recoveredValue93 = (int)(recoveredValue17);
                           int recoveredValue94 = (int)(recoveredValue90);
                           int recoveredValue95 = (int)(recoveredValue91);
                           recoveredValue16 = recoveredValue92;
                           recoveredValue17 = recoveredValue93;
                           recoveredValue18 = recoveredValue94;
                           recoveredValue19 = recoveredValue95;
                           continue looprecoveredValue20;
                        }
                     }
                  }
               } else {
                  int[] recoveredValue96 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u233B_;
                  int recoveredValue97 = recoveredValue10 + (1);
                  recoveredValue96[recoveredValue10] = 0;
                  int recoveredValue98 = (int)(recoveredValue97);
                  int recoveredValue99 = (int)(recoveredValue97);
                  recoveredValue10 = recoveredValue98;
                  recoveredValue11 = recoveredValue99;
                  continue looprecoveredValue12;
               }
            }
         } else {
            boolean[] recoveredValue100 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224C_;
            boolean recoveredValue101 = recoveredValue100[recoveredValue3];
            if ((recoveredValue101 ? 1 : 0) == 0) {
               int recoveredValue102 = recoveredValue3 + (1);
               int recoveredValue103 = (int)(recoveredValue102);
               int recoveredValue104 = (int)(recoveredValue102);
               recoveredValue3 = recoveredValue103;
               recoveredValue4 = recoveredValue104;
               continue looprecoveredValue5;
            } else {
               int recoveredValue105 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2030_;
               int recoveredValue106 = (recoveredValue105 + 1);
               ((com.spire.presentation.packages.sprsrg)(this)).spr_u2030_ = recoveredValue106;
               byte recoveredValue107 = (byte)(recoveredValue3);
               recoveredValue1[recoveredValue105] = recoveredValue107;
               int recoveredValue108 = recoveredValue3 + (1);
               int recoveredValue109 = (int)(recoveredValue108);
               int recoveredValue110 = (int)(recoveredValue108);
               recoveredValue3 = recoveredValue109;
               recoveredValue4 = recoveredValue110;
               continue looprecoveredValue5;
            }
         }
      }
   }

   private void spr_u251C__u232C_(int arg0, int arg1) throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprsrg)(this)).spr_uFEFF__u2014_;
      int recoveredValue1 = (recoveredValue0 - arg0);
      ((com.spire.presentation.packages.sprsrg)(this)).spr_uFEFF__u2014_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2046_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprsrg)(this)).spr_uFEFF__u2014_;
      int recoveredValue4 = (arg1 << recoveredValue3);
      int recoveredValue5 = (recoveredValue2 | recoveredValue4);
      ((com.spire.presentation.packages.sprsrg)(this)).spr_u2046_ = recoveredValue5;
      com.spire.presentation.packages.sprsrg recoveredValue6 = (com.spire.presentation.packages.sprsrg)(this);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = ((com.spire.presentation.packages.sprsrg)(recoveredValue6)).spr_uFEFF__u2014_;
         if (recoveredValue8 > 24) {
            return;
         } else {
            java.io.OutputStream recoveredValue9 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21A1_;
            int recoveredValue10 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2046_;
            int recoveredValue11 = (recoveredValue10 >>> 24);
            ((java.io.OutputStream)(recoveredValue9)).write((int)(recoveredValue11));
            int recoveredValue12 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2046_;
            int recoveredValue13 = (recoveredValue12 << 8);
            ((com.spire.presentation.packages.sprsrg)(this)).spr_u2046_ = recoveredValue13;
            int recoveredValue14 = ((com.spire.presentation.packages.sprsrg)(this)).spr_uFEFF__u2014_;
            int recoveredValue15 = (recoveredValue14 + 8);
            ((com.spire.presentation.packages.sprsrg)(this)).spr_uFEFF__u2014_ = recoveredValue15;
            com.spire.presentation.packages.sprsrg recoveredValue16 = (com.spire.presentation.packages.sprsrg)(this);
            recoveredValue6 = recoveredValue16;
            continue looprecoveredValue7;
         }
      }
   }

   private void spr_u2447__u222B_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u232D_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
      int recoveredValue2 = (recoveredValue1 - 1);
      int recoveredValue3 = (recoveredValue0 * recoveredValue2);
      ((com.spire.presentation.packages.sprsrg)(this)).spr_u222C_ = recoveredValue3;
      ((com.spire.presentation.packages.sprsrg)(this)).spr_u2328_ = 0;
      ((com.spire.presentation.packages.sprsrg)(this)).spr_u222E_ = ((0 & 1) != 0);
      ((com.spire.presentation.packages.sprsrg)(this)).spr_u224B_ = ((1 & 1) != 0);
      this.spr_u2247__u222B_();
      int recoveredValue4 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2328_;
      int recoveredValue5 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222C_;
      if (recoveredValue4 <= recoveredValue5) {
         ((com.spire.presentation.packages.sprsrg)(this)).spr_u00A7_ = -1;
         int recoveredValue6 = 0;
         int recoveredValue7 = (int)(recoveredValue6);
         int recoveredValue8 = (int)(0);
         looprecoveredValue9: while (true) {
            int recoveredValue10 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
            if (recoveredValue8 >= recoveredValue10) {
               int recoveredValue11 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00A7_;
               if (recoveredValue11 != -1) {
                  return;
               } else {
                  java.lang.IllegalStateException recoveredValue13 = new java.lang.IllegalStateException();
                  throw recoveredValue13;
               }
            } else {
               int[] recoveredValue14 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
               int recoveredValue15 = recoveredValue14[recoveredValue7];
               if (recoveredValue15 != 0) {
                  int recoveredValue16 = recoveredValue7 + (1);
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (int)(recoveredValue16);
                  recoveredValue7 = recoveredValue17;
                  recoveredValue8 = recoveredValue18;
                  continue looprecoveredValue9;
               } else {
                  ((com.spire.presentation.packages.sprsrg)(this)).spr_u00A7_ = recoveredValue7;
                  int recoveredValue19 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00A7_;
                  if (recoveredValue19 != -1) {
                     return;
                  } else {
                     java.lang.IllegalStateException recoveredValue21 = new java.lang.IllegalStateException();
                     throw recoveredValue21;
                  }
               }
            }
         }
      } else {
         boolean recoveredValue22 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224B_;
         if ((recoveredValue22 ? 1 : 0) == 0) {
            ((com.spire.presentation.packages.sprsrg)(this)).spr_u00A7_ = -1;
            int recoveredValue23 = 0;
            int recoveredValue24 = (int)(recoveredValue23);
            int recoveredValue25 = (int)(0);
            looprecoveredValue26: while (true) {
               int recoveredValue27 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
               if (recoveredValue25 >= recoveredValue27) {
                  int recoveredValue28 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00A7_;
                  if (recoveredValue28 != -1) {
                     return;
                  } else {
                     java.lang.IllegalStateException recoveredValue30 = new java.lang.IllegalStateException();
                     throw recoveredValue30;
                  }
               } else {
                  int[] recoveredValue31 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                  int recoveredValue32 = recoveredValue31[recoveredValue24];
                  if (recoveredValue32 != 0) {
                     int recoveredValue33 = recoveredValue24 + (1);
                     int recoveredValue34 = (int)(recoveredValue33);
                     int recoveredValue35 = (int)(recoveredValue33);
                     recoveredValue24 = recoveredValue34;
                     recoveredValue25 = recoveredValue35;
                     continue looprecoveredValue26;
                  } else {
                     ((com.spire.presentation.packages.sprsrg)(this)).spr_u00A7_ = recoveredValue24;
                     int recoveredValue36 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00A7_;
                     if (recoveredValue36 != -1) {
                        return;
                     } else {
                        java.lang.IllegalStateException recoveredValue38 = new java.lang.IllegalStateException();
                        throw recoveredValue38;
                     }
                  }
               }
            }
         } else {
            this.spr_u2155__u21C6_();
            ((com.spire.presentation.packages.sprsrg)(this)).spr_u2328_ = 0;
            ((com.spire.presentation.packages.sprsrg)(this)).spr_u222C_ = 0;
            ((com.spire.presentation.packages.sprsrg)(this)).spr_u222E_ = ((1 & 1) != 0);
            ((com.spire.presentation.packages.sprsrg)(this)).spr_u224B_ = ((0 & 1) != 0);
            this.spr_u2247__u222B_();
            ((com.spire.presentation.packages.sprsrg)(this)).spr_u00A7_ = -1;
            int recoveredValue39 = 0;
            int recoveredValue40 = (int)(recoveredValue39);
            int recoveredValue41 = (int)(0);
            looprecoveredValue42: while (true) {
               int recoveredValue43 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
               if (recoveredValue41 >= recoveredValue43) {
                  int recoveredValue44 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00A7_;
                  if (recoveredValue44 != -1) {
                     return;
                  } else {
                     java.lang.IllegalStateException recoveredValue46 = new java.lang.IllegalStateException();
                     throw recoveredValue46;
                  }
               } else {
                  int[] recoveredValue47 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                  int recoveredValue48 = recoveredValue47[recoveredValue40];
                  if (recoveredValue48 != 0) {
                     int recoveredValue49 = recoveredValue40 + (1);
                     int recoveredValue50 = (int)(recoveredValue49);
                     int recoveredValue51 = (int)(recoveredValue49);
                     recoveredValue40 = recoveredValue50;
                     recoveredValue41 = recoveredValue51;
                     continue looprecoveredValue42;
                  } else {
                     ((com.spire.presentation.packages.sprsrg)(this)).spr_u00A7_ = recoveredValue40;
                     int recoveredValue52 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00A7_;
                     if (recoveredValue52 != -1) {
                        return;
                     } else {
                        java.lang.IllegalStateException recoveredValue54 = new java.lang.IllegalStateException();
                        throw recoveredValue54;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u2155__u21C6_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 256) {
            int recoveredValue4 = 0;
            int recoveredValue5 = 0;
            int recoveredValue6 = 1;
            int recoveredValue7 = (int)(recoveredValue4);
            int recoveredValue8 = (int)(recoveredValue5);
            int recoveredValue9 = (int)(recoveredValue6);
            int recoveredValue10 = (int)(1);
            looprecoveredValue11: while (true) {
               int recoveredValue12 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
               if (recoveredValue10 > recoveredValue12) {
                  return;
               } else {
                  if (recoveredValue7 != 0) {
                     int recoveredValue13 = recoveredValue7 + (-1);
                     byte[] recoveredValue14 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
                     byte recoveredValue15 = recoveredValue14[recoveredValue9];
                     if (recoveredValue13 != 1) {
                        int recoveredValue16 = (recoveredValue15 ^ 0);
                        byte recoveredValue17 = (byte)(recoveredValue16);
                        recoveredValue14[recoveredValue9] = recoveredValue17;
                        boolean[] recoveredValue18 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224C_;
                        byte[] recoveredValue19 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
                        byte recoveredValue20 = recoveredValue19[recoveredValue9];
                        int recoveredValue21 = (recoveredValue20 & 255);
                        int recoveredValue22 = recoveredValue9 + (1);
                        recoveredValue18[recoveredValue21] = ((1 & 1) != 0);
                        int recoveredValue23 = (int)(recoveredValue13);
                        int recoveredValue24 = (int)(recoveredValue8);
                        int recoveredValue25 = (int)(recoveredValue22);
                        int recoveredValue26 = (int)(recoveredValue22);
                        recoveredValue7 = recoveredValue23;
                        recoveredValue8 = recoveredValue24;
                        recoveredValue9 = recoveredValue25;
                        recoveredValue10 = recoveredValue26;
                        continue looprecoveredValue11;
                     } else {
                        int recoveredValue27 = (recoveredValue15 ^ 1);
                        byte recoveredValue28 = (byte)(recoveredValue27);
                        recoveredValue14[recoveredValue9] = recoveredValue28;
                        boolean[] recoveredValue29 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224C_;
                        byte[] recoveredValue30 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
                        byte recoveredValue31 = recoveredValue30[recoveredValue9];
                        int recoveredValue32 = (recoveredValue31 & 255);
                        int recoveredValue33 = recoveredValue9 + (1);
                        recoveredValue29[recoveredValue32] = ((1 & 1) != 0);
                        int recoveredValue34 = (int)(recoveredValue13);
                        int recoveredValue35 = (int)(recoveredValue8);
                        int recoveredValue36 = (int)(recoveredValue33);
                        int recoveredValue37 = (int)(recoveredValue33);
                        recoveredValue7 = recoveredValue34;
                        recoveredValue8 = recoveredValue35;
                        recoveredValue9 = recoveredValue36;
                        recoveredValue10 = recoveredValue37;
                        continue looprecoveredValue11;
                     }
                  } else {
                     short[] recoveredValue38 = com.spire.presentation.packages.sprsrg.spr_uFE3B_;
                     short recoveredValue39 = recoveredValue38[recoveredValue8];
                     short recoveredValue40 = recoveredValue39;
                     int recoveredValue41 = recoveredValue8 + (1);
                     int recoveredValue42 = (recoveredValue41 & 511);
                     int recoveredValue43 = recoveredValue42;
                     int recoveredValue44 = recoveredValue40 + (-1);
                     byte[] recoveredValue45 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
                     byte recoveredValue46 = recoveredValue45[recoveredValue9];
                     if (recoveredValue44 != 1) {
                        int recoveredValue47 = (recoveredValue46 ^ 0);
                        byte recoveredValue48 = (byte)(recoveredValue47);
                        recoveredValue45[recoveredValue9] = recoveredValue48;
                        boolean[] recoveredValue49 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224C_;
                        byte[] recoveredValue50 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
                        byte recoveredValue51 = recoveredValue50[recoveredValue9];
                        int recoveredValue52 = (recoveredValue51 & 255);
                        int recoveredValue53 = recoveredValue9 + (1);
                        recoveredValue49[recoveredValue52] = ((1 & 1) != 0);
                        int recoveredValue54 = (int)(recoveredValue44);
                        int recoveredValue55 = (int)(recoveredValue43);
                        int recoveredValue56 = (int)(recoveredValue53);
                        int recoveredValue57 = (int)(recoveredValue53);
                        recoveredValue7 = recoveredValue54;
                        recoveredValue8 = recoveredValue55;
                        recoveredValue9 = recoveredValue56;
                        recoveredValue10 = recoveredValue57;
                        continue looprecoveredValue11;
                     } else {
                        int recoveredValue58 = (recoveredValue46 ^ 1);
                        byte recoveredValue59 = (byte)(recoveredValue58);
                        recoveredValue45[recoveredValue9] = recoveredValue59;
                        boolean[] recoveredValue60 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224C_;
                        byte[] recoveredValue61 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
                        byte recoveredValue62 = recoveredValue61[recoveredValue9];
                        int recoveredValue63 = (recoveredValue62 & 255);
                        int recoveredValue64 = recoveredValue9 + (1);
                        recoveredValue60[recoveredValue63] = ((1 & 1) != 0);
                        int recoveredValue65 = (int)(recoveredValue44);
                        int recoveredValue66 = (int)(recoveredValue43);
                        int recoveredValue67 = (int)(recoveredValue64);
                        int recoveredValue68 = (int)(recoveredValue64);
                        recoveredValue7 = recoveredValue65;
                        recoveredValue8 = recoveredValue66;
                        recoveredValue9 = recoveredValue67;
                        recoveredValue10 = recoveredValue68;
                        continue looprecoveredValue11;
                     }
                  }
               }
            }
         } else {
            boolean[] recoveredValue69 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224C_;
            int recoveredValue70 = recoveredValue1 + (1);
            recoveredValue69[recoveredValue1] = ((0 & 1) != 0);
            int recoveredValue71 = (int)(recoveredValue70);
            int recoveredValue72 = (int)(recoveredValue70);
            recoveredValue1 = recoveredValue71;
            recoveredValue2 = recoveredValue72;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u25A9__u222B_() throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2030_;
      int recoveredValue1 = (recoveredValue0 + 2);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2339_;
      if (!(recoveredValue3 > 0)) {
         java.lang.IllegalStateException recoveredValue5 = new java.lang.IllegalStateException();
         throw recoveredValue5;
      }
      int recoveredValue6 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2339_;
      int recoveredValue21;
      int recoveredValue22;
      joinrecoveredValue7: {
if (recoveredValue6 >= 200) {
         int recoveredValue8 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2339_;
         if (recoveredValue8 >= 600) {
            int recoveredValue9 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2339_;
            if (recoveredValue9 >= 1200) {
               int recoveredValue10 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2339_;
               if (recoveredValue10 >= 2400) {
                  int recoveredValue11 = 6;
                  recoveredValue21 = (int)(recoveredValue11);
recoveredValue22 = (int)(6);
                  break joinrecoveredValue7;
               } else {
                  int recoveredValue13 = 5;
                  recoveredValue21 = (int)(recoveredValue13);
recoveredValue22 = (int)(5);
                  break joinrecoveredValue7;
               }
            } else {
               int recoveredValue15 = 4;
               recoveredValue21 = (int)(recoveredValue15);
recoveredValue22 = (int)(4);
               break joinrecoveredValue7;
            }
         } else {
            int recoveredValue17 = 3;
            recoveredValue21 = (int)(recoveredValue17);
recoveredValue22 = (int)(3);
            break joinrecoveredValue7;
         }
      } else {
         int recoveredValue19 = 2;
         recoveredValue21 = (int)(recoveredValue19);
recoveredValue22 = (int)(2);
         break joinrecoveredValue7;
      }
      }
      byte[][] recoveredValue23 = new byte[recoveredValue22][recoveredValue2];
      byte[][] recoveredValue24 = recoveredValue23;
      int recoveredValue25 = 0;
      int recoveredValue27 = (int)(recoveredValue25);
      int recoveredValue28 = (int)(0);
      int recoveredValue35;
      loopExitrecoveredValue26: {
looprecoveredValue29: while (true) {
         if (recoveredValue28 >= recoveredValue21) {
            recoveredValue35 = (int)(recoveredValue27);
            break loopExitrecoveredValue26;
         } else {
            int recoveredValue31 = recoveredValue27 + (1);
            byte[] recoveredValue32 = recoveredValue24[recoveredValue27];
            com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue32), (byte)((byte)(15)));
            int recoveredValue33 = (int)(recoveredValue31);
            int recoveredValue34 = (int)(recoveredValue31);
            recoveredValue27 = recoveredValue33;
            recoveredValue28 = recoveredValue34;
            continue looprecoveredValue29;
         }
      }
      }
      int recoveredValue36 = recoveredValue21;
      int recoveredValue37 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2339_;
      int recoveredValue38 = recoveredValue37;
      int recoveredValue39 = -1;
      int recoveredValue41 = (int)(recoveredValue36);
      int recoveredValue42 = (int)(recoveredValue38);
      int recoveredValue43 = (int)(recoveredValue39);
      int recoveredValue44 = (int)(recoveredValue36);
      int recoveredValue137;
      int recoveredValue138;
      int recoveredValue139;
      loopExitrecoveredValue40: {
looprecoveredValue45: while (true) {
         if (recoveredValue44 <= 0) {
            recoveredValue137 = (int)(recoveredValue41);
recoveredValue138 = (int)(recoveredValue42);
recoveredValue139 = (int)(recoveredValue43);
            break loopExitrecoveredValue40;
         } else {
            int recoveredValue47 = (recoveredValue43 + 1);
            int recoveredValue48 = recoveredValue47;
            int recoveredValue49 = 0;
            int recoveredValue50 = (recoveredValue42 / recoveredValue41);
            int recoveredValue51 = recoveredValue50;
            int recoveredValue52 = (int)(recoveredValue43);
            int recoveredValue53 = (int)(recoveredValue49);
            int recoveredValue54 = (int)(recoveredValue49);
            looprecoveredValue55: while (true) {
               if (recoveredValue54 >= recoveredValue51) {
                  int recoveredValue69;
                  int recoveredValue70;
                  joinrecoveredValue56: {
            if (recoveredValue52 <= recoveredValue48) {
                     recoveredValue69 = (int)(recoveredValue52);
            recoveredValue70 = (int)(recoveredValue53);
                     break joinrecoveredValue56;
                  } else {
                     if (recoveredValue41 == recoveredValue21) {
                        recoveredValue69 = (int)(recoveredValue52);
            recoveredValue70 = (int)(recoveredValue53);
                        break joinrecoveredValue56;
                     } else {
                        if (recoveredValue41 == 1) {
                           recoveredValue69 = (int)(recoveredValue52);
            recoveredValue70 = (int)(recoveredValue53);
                           break joinrecoveredValue56;
                        } else {
                           int recoveredValue60 = (recoveredValue21 - recoveredValue41);
                           int recoveredValue61 = (recoveredValue60 % 2);
                           if (recoveredValue61 != 1) {
                              recoveredValue69 = (int)(recoveredValue52);
            recoveredValue70 = (int)(recoveredValue53);
                              break joinrecoveredValue56;
                           } else {
                              int[] recoveredValue63 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u233B_;
                              int recoveredValue64 = recoveredValue52 + (-1);
                              int recoveredValue65 = recoveredValue63[recoveredValue52];
                              int recoveredValue66 = (recoveredValue53 - recoveredValue65);
                              int recoveredValue67 = recoveredValue66;
                              recoveredValue69 = (int)(recoveredValue64);
            recoveredValue70 = (int)(recoveredValue67);
                              break joinrecoveredValue56;
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue71 = (recoveredValue41 - 1);
                  byte[] recoveredValue72 = recoveredValue24[recoveredValue71];
                  byte[] recoveredValue73 = recoveredValue72;
                  int recoveredValue74 = 0;
                  int recoveredValue75 = (int)(recoveredValue74);
                  int recoveredValue76 = (int)(0);
                  looprecoveredValue77: while (true) {
                     if (recoveredValue76 >= recoveredValue2) {
                        int recoveredValue78 = recoveredValue41 + (-1);
                        int recoveredValue79 = (recoveredValue42 - recoveredValue70);
                        int recoveredValue80 = recoveredValue79;
                        int recoveredValue81 = (int)(recoveredValue78);
                        int recoveredValue82 = (int)(recoveredValue80);
                        int recoveredValue83 = (int)(recoveredValue69);
                        int recoveredValue84 = (int)(recoveredValue78);
                        recoveredValue41 = recoveredValue81;
                        recoveredValue42 = recoveredValue82;
                        recoveredValue43 = recoveredValue83;
                        recoveredValue44 = recoveredValue84;
                        continue looprecoveredValue45;
                     } else {
                        joinrecoveredValue85: {
                  if (recoveredValue75 < recoveredValue48) {
                           recoveredValue73[recoveredValue75] = (byte)(15);
                           
                           break joinrecoveredValue85;
                        } else {
                           if (recoveredValue75 > recoveredValue69) {
                              recoveredValue73[recoveredValue75] = (byte)(15);
                              
                              break joinrecoveredValue85;
                           } else {
                              recoveredValue73[recoveredValue75] = (byte)(0);
                              
                              break joinrecoveredValue85;
                           }
                        }
                        }
                        int recoveredValue89 = recoveredValue75 + (1);
                        int recoveredValue90 = (int)(recoveredValue89);
                        int recoveredValue91 = (int)(recoveredValue89);
                        recoveredValue75 = recoveredValue90;
                        recoveredValue76 = recoveredValue91;
                        continue looprecoveredValue77;
                     }
                  }
               } else {
                  int recoveredValue92 = (recoveredValue2 - 1);
                  if (recoveredValue52 >= recoveredValue92) {
                     int recoveredValue106;
                     int recoveredValue107;
                     joinrecoveredValue93: {
               if (recoveredValue52 <= recoveredValue48) {
                        recoveredValue106 = (int)(recoveredValue52);
               recoveredValue107 = (int)(recoveredValue53);
                        break joinrecoveredValue93;
                     } else {
                        if (recoveredValue41 == recoveredValue21) {
                           recoveredValue106 = (int)(recoveredValue52);
               recoveredValue107 = (int)(recoveredValue53);
                           break joinrecoveredValue93;
                        } else {
                           if (recoveredValue41 == 1) {
                              recoveredValue106 = (int)(recoveredValue52);
               recoveredValue107 = (int)(recoveredValue53);
                              break joinrecoveredValue93;
                           } else {
                              int recoveredValue97 = (recoveredValue21 - recoveredValue41);
                              int recoveredValue98 = (recoveredValue97 % 2);
                              if (recoveredValue98 != 1) {
                                 recoveredValue106 = (int)(recoveredValue52);
               recoveredValue107 = (int)(recoveredValue53);
                                 break joinrecoveredValue93;
                              } else {
                                 int[] recoveredValue100 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u233B_;
                                 int recoveredValue101 = recoveredValue52 + (-1);
                                 int recoveredValue102 = recoveredValue100[recoveredValue52];
                                 int recoveredValue103 = (recoveredValue53 - recoveredValue102);
                                 int recoveredValue104 = recoveredValue103;
                                 recoveredValue106 = (int)(recoveredValue101);
               recoveredValue107 = (int)(recoveredValue104);
                                 break joinrecoveredValue93;
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue108 = (recoveredValue41 - 1);
                     byte[] recoveredValue109 = recoveredValue24[recoveredValue108];
                     byte[] recoveredValue110 = recoveredValue109;
                     int recoveredValue111 = 0;
                     int recoveredValue112 = (int)(recoveredValue111);
                     int recoveredValue113 = (int)(0);
                     looprecoveredValue114: while (true) {
                        if (recoveredValue113 >= recoveredValue2) {
                           int recoveredValue115 = recoveredValue41 + (-1);
                           int recoveredValue116 = (recoveredValue42 - recoveredValue107);
                           int recoveredValue117 = recoveredValue116;
                           int recoveredValue118 = (int)(recoveredValue115);
                           int recoveredValue119 = (int)(recoveredValue117);
                           int recoveredValue120 = (int)(recoveredValue106);
                           int recoveredValue121 = (int)(recoveredValue115);
                           recoveredValue41 = recoveredValue118;
                           recoveredValue42 = recoveredValue119;
                           recoveredValue43 = recoveredValue120;
                           recoveredValue44 = recoveredValue121;
                           continue looprecoveredValue45;
                        } else {
                           joinrecoveredValue122: {
                     if (recoveredValue112 < recoveredValue48) {
                              recoveredValue110[recoveredValue112] = (byte)(15);
                              
                              break joinrecoveredValue122;
                           } else {
                              if (recoveredValue112 > recoveredValue106) {
                                 recoveredValue110[recoveredValue112] = (byte)(15);
                                 
                                 break joinrecoveredValue122;
                              } else {
                                 recoveredValue110[recoveredValue112] = (byte)(0);
                                 
                                 break joinrecoveredValue122;
                              }
                           }
                           }
                           int recoveredValue126 = recoveredValue112 + (1);
                           int recoveredValue127 = (int)(recoveredValue126);
                           int recoveredValue128 = (int)(recoveredValue126);
                           recoveredValue112 = recoveredValue127;
                           recoveredValue113 = recoveredValue128;
                           continue looprecoveredValue114;
                        }
                     }
                  } else {
                     int[] recoveredValue129 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u233B_;
                     int recoveredValue130 = recoveredValue52 + (1);
                     int recoveredValue131 = recoveredValue129[recoveredValue130];
                     int recoveredValue132 = (recoveredValue53 + recoveredValue131);
                     int recoveredValue133 = recoveredValue132;
                     int recoveredValue134 = (int)(recoveredValue130);
                     int recoveredValue135 = (int)(recoveredValue133);
                     int recoveredValue136 = (int)(recoveredValue132);
                     recoveredValue52 = recoveredValue134;
                     recoveredValue53 = recoveredValue135;
                     recoveredValue54 = recoveredValue136;
                     continue looprecoveredValue55;
                  }
               }
            }
         }
      }
      }
      int[][] recoveredValue140 = new int[6][258];
      int[][] recoveredValue141 = recoveredValue140;
      int[] recoveredValue142 = new int[6];
      int[] recoveredValue143 = recoveredValue142;
      short[] recoveredValue144 = new short[6];
      short[] recoveredValue145 = recoveredValue144;
      int recoveredValue146 = 0;
      int recoveredValue147 = 0;
      int recoveredValue149 = (int)(recoveredValue35);
      int recoveredValue150 = (int)(recoveredValue147);
      int recoveredValue151 = (int)(recoveredValue146);
      int recoveredValue152 = (int)(0);
      int recoveredValue395;
      int recoveredValue396;
      int recoveredValue397;
      loopExitrecoveredValue148: {
looprecoveredValue153: while (true) {
         if (recoveredValue152 >= 4) {
            recoveredValue395 = (int)(recoveredValue149);
recoveredValue396 = (int)(recoveredValue150);
recoveredValue397 = (int)(recoveredValue151);
            break loopExitrecoveredValue148;
         } else {
            int recoveredValue155 = 0;
            int recoveredValue156 = (int)(recoveredValue155);
            int recoveredValue157 = (int)(0);
            looprecoveredValue158: while (true) {
               if (recoveredValue157 >= recoveredValue21) {
                  int recoveredValue159 = 0;
                  int recoveredValue160 = 0;
                  int recoveredValue161 = (int)(recoveredValue156);
                  int recoveredValue162 = (int)(recoveredValue159);
                  int recoveredValue163 = (int)(recoveredValue160);
                  int recoveredValue164 = (int)(0);
                  looprecoveredValue165: while (true) {
                     int recoveredValue166 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2339_;
                     if (recoveredValue164 >= recoveredValue166) {
                        int recoveredValue167 = 0;
                        int recoveredValue168 = (int)(recoveredValue167);
                        int recoveredValue169 = (int)(0);
                        looprecoveredValue170: while (true) {
                           if (recoveredValue169 >= recoveredValue21) {
                              int recoveredValue171 = recoveredValue150 + (1);
                              int recoveredValue172 = (int)(recoveredValue168);
                              int recoveredValue173 = (int)(recoveredValue171);
                              int recoveredValue174 = (int)(recoveredValue162);
                              int recoveredValue175 = (int)(recoveredValue171);
                              recoveredValue149 = recoveredValue172;
                              recoveredValue150 = recoveredValue173;
                              recoveredValue151 = recoveredValue174;
                              recoveredValue152 = recoveredValue175;
                              continue looprecoveredValue153;
                           } else {
                              byte[] recoveredValue176 = recoveredValue24[recoveredValue168];
                              int[] recoveredValue177 = recoveredValue141[recoveredValue168];
                              int recoveredValue178 = recoveredValue168 + (1);
                              com.spire.presentation.packages.sprsrg.spr_u00B6__u232C_((byte[])(recoveredValue176), (int[])(recoveredValue177), (int)(recoveredValue2), (int)(17));
                              int recoveredValue179 = (int)(recoveredValue178);
                              int recoveredValue180 = (int)(recoveredValue178);
                              recoveredValue168 = recoveredValue179;
                              recoveredValue169 = recoveredValue180;
                              continue looprecoveredValue170;
                           }
                        }
                     } else {
                        int recoveredValue181 = (recoveredValue163 + 50);
                        int recoveredValue182 = (recoveredValue181 - 1);
                        int recoveredValue183 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2339_;
                        int recoveredValue184 = (recoveredValue183 - 1);
                        int recoveredValue185 = java.lang.Math.min((int)(recoveredValue182), (int)(recoveredValue184));
                        int recoveredValue186 = recoveredValue185;
                        if (recoveredValue21 != 6) {
                           int recoveredValue187 = 0;
                           int recoveredValue188 = (int)(recoveredValue187);
                           int recoveredValue189 = (int)(0);
                           looprecoveredValue190: while (true) {
                              if (recoveredValue189 >= recoveredValue21) {
                                 int recoveredValue191 = recoveredValue163;
                                 int recoveredValue192 = (int)(recoveredValue188);
                                 int recoveredValue193 = (int)(recoveredValue191);
                                 int recoveredValue194 = (int)(recoveredValue163);
                                 looprecoveredValue195: while (true) {
                                    if (recoveredValue194 > recoveredValue186) {
                                       short recoveredValue196 = recoveredValue145[0];
                                       short recoveredValue197 = recoveredValue196;
                                       int recoveredValue198 = 0;
                                       int recoveredValue199 = 1;
                                       int recoveredValue200 = (int)(recoveredValue199);
                                       int recoveredValue201 = (int)(recoveredValue198);
                                       int recoveredValue202 = (int)(recoveredValue197);
                                       int recoveredValue203 = (int)(1);
                                       looprecoveredValue204: while (true) {
                                          if (recoveredValue203 >= recoveredValue21) {
                                             int recoveredValue205 = recoveredValue143[recoveredValue201];
                                             int recoveredValue206 = (recoveredValue205 + 1);
                                             recoveredValue143[recoveredValue201] = recoveredValue206;
                                             byte[] recoveredValue207 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2122_;
                                             byte recoveredValue208 = (byte)(recoveredValue201);
                                             int recoveredValue209 = recoveredValue162 + (1);
                                             recoveredValue207[recoveredValue162] = recoveredValue208;
                                             int[] recoveredValue210 = recoveredValue141[recoveredValue201];
                                             int[] recoveredValue211 = recoveredValue210;
                                             int recoveredValue212 = recoveredValue163;
                                             int recoveredValue213 = (int)(recoveredValue212);
                                             int recoveredValue214 = (int)(recoveredValue163);
                                             looprecoveredValue215: while (true) {
                                                if (recoveredValue214 > recoveredValue186) {
                                                   int recoveredValue216 = (recoveredValue186 + 1);
                                                   int recoveredValue217 = recoveredValue216;
                                                   int recoveredValue218 = (int)(recoveredValue200);
                                                   int recoveredValue219 = (int)(recoveredValue209);
                                                   int recoveredValue220 = (int)(recoveredValue217);
                                                   int recoveredValue221 = (int)(recoveredValue216);
                                                   recoveredValue161 = recoveredValue218;
                                                   recoveredValue162 = recoveredValue219;
                                                   recoveredValue163 = recoveredValue220;
                                                   recoveredValue164 = recoveredValue221;
                                                   continue looprecoveredValue165;
                                                } else {
                                                   int[] recoveredValue222 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2042_;
                                                   int recoveredValue223 = recoveredValue222[recoveredValue213];
                                                   int recoveredValue224 = recoveredValue211[recoveredValue223];
                                                   int recoveredValue225 = (recoveredValue224 + 1);
                                                   int recoveredValue226 = recoveredValue213 + (1);
                                                   recoveredValue211[recoveredValue223] = recoveredValue225;
                                                   int recoveredValue227 = (int)(recoveredValue226);
                                                   int recoveredValue228 = (int)(recoveredValue226);
                                                   recoveredValue213 = recoveredValue227;
                                                   recoveredValue214 = recoveredValue228;
                                                   continue looprecoveredValue215;
                                                }
                                             }
                                          } else {
                                             short recoveredValue229 = recoveredValue145[recoveredValue200];
                                             short recoveredValue230 = recoveredValue229;
                                             int recoveredValue236;
                                             int recoveredValue237;
                                             joinrecoveredValue231: {
                                       if (recoveredValue229 >= recoveredValue202) {
                                                recoveredValue236 = (int)(recoveredValue201);
                                       recoveredValue237 = (int)(recoveredValue202);
                                                break joinrecoveredValue231;
                                             } else {
                                                short recoveredValue233 = recoveredValue230;
                                                int recoveredValue234 = recoveredValue200;
                                                recoveredValue236 = (int)(recoveredValue234);
                                       recoveredValue237 = (int)(recoveredValue233);
                                                break joinrecoveredValue231;
                                             }
                                             }
                                             int recoveredValue238 = recoveredValue200 + (1);
                                             int recoveredValue239 = (int)(recoveredValue238);
                                             int recoveredValue240 = (int)(recoveredValue236);
                                             int recoveredValue241 = (int)(recoveredValue237);
                                             int recoveredValue242 = (int)(recoveredValue238);
                                             recoveredValue200 = recoveredValue239;
                                             recoveredValue201 = recoveredValue240;
                                             recoveredValue202 = recoveredValue241;
                                             recoveredValue203 = recoveredValue242;
                                             continue looprecoveredValue204;
                                          }
                                       }
                                    } else {
                                       int[] recoveredValue243 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2042_;
                                       int recoveredValue244 = recoveredValue243[recoveredValue193];
                                       int recoveredValue245 = recoveredValue244;
                                       int recoveredValue246 = 0;
                                       int recoveredValue247 = (int)(recoveredValue246);
                                       int recoveredValue248 = (int)(0);
                                       looprecoveredValue249: while (true) {
                                          if (recoveredValue248 >= recoveredValue21) {
                                             int recoveredValue250 = recoveredValue193 + (1);
                                             int recoveredValue251 = (int)(recoveredValue247);
                                             int recoveredValue252 = (int)(recoveredValue250);
                                             int recoveredValue253 = (int)(recoveredValue250);
                                             recoveredValue192 = recoveredValue251;
                                             recoveredValue193 = recoveredValue252;
                                             recoveredValue194 = recoveredValue253;
                                             continue looprecoveredValue195;
                                          } else {
                                             short recoveredValue254 = recoveredValue145[recoveredValue247];
                                             byte[] recoveredValue255 = recoveredValue24[recoveredValue247];
                                             byte recoveredValue256 = recoveredValue255[recoveredValue245];
                                             int recoveredValue257 = (recoveredValue256 & 255);
                                             int recoveredValue258 = (recoveredValue254 + recoveredValue257);
                                             short recoveredValue259 = (short)(recoveredValue258);
                                             int recoveredValue260 = recoveredValue247 + (1);
                                             recoveredValue145[recoveredValue247] = recoveredValue259;
                                             int recoveredValue261 = (int)(recoveredValue260);
                                             int recoveredValue262 = (int)(recoveredValue260);
                                             recoveredValue247 = recoveredValue261;
                                             recoveredValue248 = recoveredValue262;
                                             continue looprecoveredValue249;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue263 = recoveredValue188 + (1);
                                 recoveredValue145[recoveredValue188] = (short)(0);
                                 int recoveredValue264 = (int)(recoveredValue263);
                                 int recoveredValue265 = (int)(recoveredValue263);
                                 recoveredValue188 = recoveredValue264;
                                 recoveredValue189 = recoveredValue265;
                                 continue looprecoveredValue190;
                              }
                           }
                        } else {
                           byte[] recoveredValue266 = recoveredValue24[0];
                           byte[] recoveredValue267 = recoveredValue266;
                           byte[] recoveredValue268 = recoveredValue24[1];
                           byte[] recoveredValue269 = recoveredValue268;
                           byte[] recoveredValue270 = recoveredValue24[2];
                           byte[] recoveredValue271 = recoveredValue270;
                           byte[] recoveredValue272 = recoveredValue24[3];
                           byte[] recoveredValue273 = recoveredValue272;
                           byte[] recoveredValue274 = recoveredValue24[4];
                           byte[] recoveredValue275 = recoveredValue274;
                           byte[] recoveredValue276 = recoveredValue24[5];
                           byte[] recoveredValue277 = recoveredValue276;
                           int recoveredValue278 = 0;
                           int recoveredValue279 = 0;
                           int recoveredValue280 = 0;
                           int recoveredValue281 = 0;
                           int recoveredValue282 = 0;
                           int recoveredValue283 = 0;
                           int recoveredValue284 = recoveredValue163;
                           int recoveredValue285 = (int)(recoveredValue284);
                           int recoveredValue286 = (int)(recoveredValue278);
                           int recoveredValue287 = (int)(recoveredValue279);
                           int recoveredValue288 = (int)(recoveredValue280);
                           int recoveredValue289 = (int)(recoveredValue281);
                           int recoveredValue290 = (int)(recoveredValue282);
                           int recoveredValue291 = (int)(recoveredValue283);
                           int recoveredValue292 = (int)(recoveredValue163);
                           looprecoveredValue293: while (true) {
                              if (recoveredValue292 > recoveredValue186) {
                                 recoveredValue145[0] = (short)(recoveredValue286);
                                 recoveredValue145[1] = (short)(recoveredValue287);
                                 recoveredValue145[2] = (short)(recoveredValue288);
                                 recoveredValue145[3] = (short)(recoveredValue289);
                                 recoveredValue145[4] = (short)(recoveredValue290);
                                 recoveredValue145[5] = (short)(recoveredValue291);
                                 short recoveredValue294 = recoveredValue145[0];
                                 short recoveredValue295 = recoveredValue294;
                                 int recoveredValue296 = 0;
                                 int recoveredValue297 = 1;
                                 int recoveredValue298 = (int)(recoveredValue297);
                                 int recoveredValue299 = (int)(recoveredValue296);
                                 int recoveredValue300 = (int)(recoveredValue295);
                                 int recoveredValue301 = (int)(1);
                                 looprecoveredValue302: while (true) {
                                    if (recoveredValue301 >= recoveredValue21) {
                                       int recoveredValue303 = recoveredValue143[recoveredValue299];
                                       int recoveredValue304 = (recoveredValue303 + 1);
                                       recoveredValue143[recoveredValue299] = recoveredValue304;
                                       byte[] recoveredValue305 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2122_;
                                       byte recoveredValue306 = (byte)(recoveredValue299);
                                       int recoveredValue307 = recoveredValue162 + (1);
                                       recoveredValue305[recoveredValue162] = recoveredValue306;
                                       int[] recoveredValue308 = recoveredValue141[recoveredValue299];
                                       int[] recoveredValue309 = recoveredValue308;
                                       int recoveredValue310 = recoveredValue163;
                                       int recoveredValue311 = (int)(recoveredValue310);
                                       int recoveredValue312 = (int)(recoveredValue163);
                                       looprecoveredValue313: while (true) {
                                          if (recoveredValue312 > recoveredValue186) {
                                             int recoveredValue314 = (recoveredValue186 + 1);
                                             int recoveredValue315 = recoveredValue314;
                                             int recoveredValue316 = (int)(recoveredValue298);
                                             int recoveredValue317 = (int)(recoveredValue307);
                                             int recoveredValue318 = (int)(recoveredValue315);
                                             int recoveredValue319 = (int)(recoveredValue314);
                                             recoveredValue161 = recoveredValue316;
                                             recoveredValue162 = recoveredValue317;
                                             recoveredValue163 = recoveredValue318;
                                             recoveredValue164 = recoveredValue319;
                                             continue looprecoveredValue165;
                                          } else {
                                             int[] recoveredValue320 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2042_;
                                             int recoveredValue321 = recoveredValue320[recoveredValue311];
                                             int recoveredValue322 = recoveredValue309[recoveredValue321];
                                             int recoveredValue323 = (recoveredValue322 + 1);
                                             int recoveredValue324 = recoveredValue311 + (1);
                                             recoveredValue309[recoveredValue321] = recoveredValue323;
                                             int recoveredValue325 = (int)(recoveredValue324);
                                             int recoveredValue326 = (int)(recoveredValue324);
                                             recoveredValue311 = recoveredValue325;
                                             recoveredValue312 = recoveredValue326;
                                             continue looprecoveredValue313;
                                          }
                                       }
                                    } else {
                                       short recoveredValue327 = recoveredValue145[recoveredValue298];
                                       short recoveredValue328 = recoveredValue327;
                                       int recoveredValue334;
                                       int recoveredValue335;
                                       joinrecoveredValue329: {
                                 if (recoveredValue327 >= recoveredValue300) {
                                          recoveredValue334 = (int)(recoveredValue299);
                                 recoveredValue335 = (int)(recoveredValue300);
                                          break joinrecoveredValue329;
                                       } else {
                                          short recoveredValue331 = recoveredValue328;
                                          int recoveredValue332 = recoveredValue298;
                                          recoveredValue334 = (int)(recoveredValue332);
                                 recoveredValue335 = (int)(recoveredValue331);
                                          break joinrecoveredValue329;
                                       }
                                       }
                                       int recoveredValue336 = recoveredValue298 + (1);
                                       int recoveredValue337 = (int)(recoveredValue336);
                                       int recoveredValue338 = (int)(recoveredValue334);
                                       int recoveredValue339 = (int)(recoveredValue335);
                                       int recoveredValue340 = (int)(recoveredValue336);
                                       recoveredValue298 = recoveredValue337;
                                       recoveredValue299 = recoveredValue338;
                                       recoveredValue300 = recoveredValue339;
                                       recoveredValue301 = recoveredValue340;
                                       continue looprecoveredValue302;
                                    }
                                 }
                              } else {
                                 int[] recoveredValue341 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2042_;
                                 int recoveredValue342 = recoveredValue341[recoveredValue285];
                                 int recoveredValue343 = recoveredValue342;
                                 byte recoveredValue344 = recoveredValue267[recoveredValue343];
                                 int recoveredValue345 = (recoveredValue344 & 255);
                                 int recoveredValue346 = (recoveredValue286 + recoveredValue345);
                                 short recoveredValue347 = (short)(recoveredValue346);
                                 short recoveredValue348 = recoveredValue347;
                                 byte recoveredValue349 = recoveredValue269[recoveredValue343];
                                 int recoveredValue350 = (recoveredValue349 & 255);
                                 int recoveredValue351 = (recoveredValue287 + recoveredValue350);
                                 short recoveredValue352 = (short)(recoveredValue351);
                                 short recoveredValue353 = recoveredValue352;
                                 byte recoveredValue354 = recoveredValue271[recoveredValue343];
                                 int recoveredValue355 = (recoveredValue354 & 255);
                                 int recoveredValue356 = (recoveredValue288 + recoveredValue355);
                                 short recoveredValue357 = (short)(recoveredValue356);
                                 short recoveredValue358 = recoveredValue357;
                                 byte recoveredValue359 = recoveredValue273[recoveredValue343];
                                 int recoveredValue360 = (recoveredValue359 & 255);
                                 int recoveredValue361 = (recoveredValue289 + recoveredValue360);
                                 short recoveredValue362 = (short)(recoveredValue361);
                                 short recoveredValue363 = recoveredValue362;
                                 byte recoveredValue364 = recoveredValue275[recoveredValue343];
                                 int recoveredValue365 = (recoveredValue364 & 255);
                                 int recoveredValue366 = (recoveredValue290 + recoveredValue365);
                                 short recoveredValue367 = (short)(recoveredValue366);
                                 short recoveredValue368 = recoveredValue367;
                                 byte recoveredValue369 = recoveredValue277[recoveredValue343];
                                 int recoveredValue370 = (recoveredValue369 & 255);
                                 int recoveredValue371 = recoveredValue285 + (1);
                                 int recoveredValue372 = (recoveredValue291 + recoveredValue370);
                                 short recoveredValue373 = (short)(recoveredValue372);
                                 short recoveredValue374 = recoveredValue373;
                                 int recoveredValue375 = (int)(recoveredValue371);
                                 int recoveredValue376 = (int)(recoveredValue348);
                                 int recoveredValue377 = (int)(recoveredValue353);
                                 int recoveredValue378 = (int)(recoveredValue358);
                                 int recoveredValue379 = (int)(recoveredValue363);
                                 int recoveredValue380 = (int)(recoveredValue368);
                                 int recoveredValue381 = (int)(recoveredValue374);
                                 int recoveredValue382 = (int)(recoveredValue371);
                                 recoveredValue285 = recoveredValue375;
                                 recoveredValue286 = recoveredValue376;
                                 recoveredValue287 = recoveredValue377;
                                 recoveredValue288 = recoveredValue378;
                                 recoveredValue289 = recoveredValue379;
                                 recoveredValue290 = recoveredValue380;
                                 recoveredValue291 = recoveredValue381;
                                 recoveredValue292 = recoveredValue382;
                                 continue looprecoveredValue293;
                              }
                           }
                        }
                     }
                  }
               } else {
                  recoveredValue143[recoveredValue156] = 0;
                  int[] recoveredValue383 = recoveredValue141[recoveredValue156];
                  int[] recoveredValue384 = recoveredValue383;
                  int recoveredValue385 = 0;
                  int recoveredValue386 = (int)(recoveredValue385);
                  int recoveredValue387 = (int)(0);
                  looprecoveredValue388: while (true) {
                     if (recoveredValue387 >= recoveredValue2) {
                        int recoveredValue389 = recoveredValue156 + (1);
                        int recoveredValue390 = (int)(recoveredValue389);
                        int recoveredValue391 = (int)(recoveredValue389);
                        recoveredValue156 = recoveredValue390;
                        recoveredValue157 = recoveredValue391;
                        continue looprecoveredValue158;
                     } else {
                        int recoveredValue392 = recoveredValue386 + (1);
                        recoveredValue384[recoveredValue386] = 0;
                        int recoveredValue393 = (int)(recoveredValue392);
                        int recoveredValue394 = (int)(recoveredValue392);
                        recoveredValue386 = recoveredValue393;
                        recoveredValue387 = recoveredValue394;
                        continue looprecoveredValue388;
                     }
                  }
               }
            }
         }
      }
      }
      if (recoveredValue21 >= 8) {
         java.lang.IllegalStateException recoveredValue399 = new java.lang.IllegalStateException();
         throw recoveredValue399;
      } else {
         if (!(recoveredValue21 <= 6)) {
            java.lang.IllegalStateException recoveredValue401 = new java.lang.IllegalStateException();
            throw recoveredValue401;
         }
         if (recoveredValue397 >= 32768) {
            java.lang.IllegalStateException recoveredValue403 = new java.lang.IllegalStateException();
            throw recoveredValue403;
         } else {
            if (!(recoveredValue397 <= 18002)) {
               java.lang.IllegalStateException recoveredValue405 = new java.lang.IllegalStateException();
               throw recoveredValue405;
            }
            int[][] recoveredValue406 = new int[recoveredValue21][recoveredValue2];
            int[][] recoveredValue407 = recoveredValue406;
            int recoveredValue408 = 0;
            int recoveredValue410 = (int)(recoveredValue408);
            int recoveredValue411 = (int)(0);
            int recoveredValue451;
            loopExitrecoveredValue409: {
      looprecoveredValue412: while (true) {
               if (recoveredValue411 >= recoveredValue21) {
                  recoveredValue451 = (int)(recoveredValue410);
                  break loopExitrecoveredValue409;
               } else {
                  int recoveredValue414 = 0;
                  int recoveredValue415 = 32;
                  byte[] recoveredValue416 = recoveredValue24[recoveredValue410];
                  byte[] recoveredValue417 = recoveredValue416;
                  int recoveredValue418 = 0;
                  int recoveredValue419 = (int)(recoveredValue418);
                  int recoveredValue420 = (int)(recoveredValue414);
                  int recoveredValue421 = (int)(recoveredValue415);
                  int recoveredValue422 = (int)(0);
                  looprecoveredValue423: while (true) {
                     if (recoveredValue422 >= recoveredValue2) {
                        int recoveredValue427;
                        joinrecoveredValue424: {
                  if (recoveredValue421 >= 1) {
                           recoveredValue427 = (int)(0);
                           break joinrecoveredValue424;
                        } else {
                           recoveredValue427 = (int)(1);
                           break joinrecoveredValue424;
                        }
                        }
                        int recoveredValue431;
                        joinrecoveredValue428: {
                  if (recoveredValue420 <= 17) {
                           recoveredValue431 = (int)(0);
                           break joinrecoveredValue428;
                        } else {
                           recoveredValue431 = (int)(1);
                           break joinrecoveredValue428;
                        }
                        }
                        int recoveredValue432 = (recoveredValue427 | recoveredValue431);
                        if (!(recoveredValue432 == 0)) {
                           java.lang.IllegalStateException recoveredValue434 = new java.lang.IllegalStateException();
                           throw recoveredValue434;
                        }
                        int[] recoveredValue435 = recoveredValue407[recoveredValue410];
                        int recoveredValue436 = recoveredValue410 + (1);
                        this.spr_u257E__u232C_((int[])(recoveredValue435), (byte[])(recoveredValue417), (int)(recoveredValue421), (int)(recoveredValue420), (int)(recoveredValue2));
                        int recoveredValue437 = (int)(recoveredValue436);
                        int recoveredValue438 = (int)(recoveredValue436);
                        recoveredValue410 = recoveredValue437;
                        recoveredValue411 = recoveredValue438;
                        continue looprecoveredValue412;
                     } else {
                        byte recoveredValue439 = recoveredValue417[recoveredValue419];
                        int recoveredValue440 = (recoveredValue439 & 255);
                        int recoveredValue441 = recoveredValue440;
                        int recoveredValue442 = java.lang.Math.max((int)(recoveredValue420), (int)(recoveredValue441));
                        int recoveredValue443 = recoveredValue442;
                        int recoveredValue444 = recoveredValue419 + (1);
                        int recoveredValue445 = java.lang.Math.min((int)(recoveredValue421), (int)(recoveredValue441));
                        int recoveredValue446 = recoveredValue445;
                        int recoveredValue447 = (int)(recoveredValue444);
                        int recoveredValue448 = (int)(recoveredValue443);
                        int recoveredValue449 = (int)(recoveredValue446);
                        int recoveredValue450 = (int)(recoveredValue444);
                        recoveredValue419 = recoveredValue447;
                        recoveredValue420 = recoveredValue448;
                        recoveredValue421 = recoveredValue449;
                        recoveredValue422 = recoveredValue450;
                        continue looprecoveredValue423;
                     }
                  }
               }
            }
            }
            boolean[] recoveredValue452 = new boolean[16];
            boolean[] recoveredValue453 = recoveredValue452;
            int recoveredValue454 = 0;
            int recoveredValue456 = (int)(recoveredValue454);
            int recoveredValue457 = (int)(0);
            int recoveredValue478;
            loopExitrecoveredValue455: {
      looprecoveredValue458: while (true) {
               if (recoveredValue457 >= 16) {
                  recoveredValue478 = (int)(recoveredValue456);
                  break loopExitrecoveredValue455;
               } else {
                  recoveredValue453[recoveredValue456] = ((0 & 1) != 0);
                  int recoveredValue460 = (recoveredValue456 * 16);
                  int recoveredValue461 = recoveredValue460;
                  int recoveredValue462 = 0;
                  int recoveredValue463 = (int)(recoveredValue462);
                  int recoveredValue464 = (int)(0);
                  looprecoveredValue465: while (true) {
                     if (recoveredValue464 >= 16) {
                        int recoveredValue466 = recoveredValue456 + (1);
                        int recoveredValue467 = (int)(recoveredValue466);
                        int recoveredValue468 = (int)(recoveredValue466);
                        recoveredValue456 = recoveredValue467;
                        recoveredValue457 = recoveredValue468;
                        continue looprecoveredValue458;
                     } else {
                        boolean[] recoveredValue469 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224C_;
                        int recoveredValue470 = (recoveredValue461 + recoveredValue463);
                        boolean recoveredValue471 = recoveredValue469[recoveredValue470];
                        if ((recoveredValue471 ? 1 : 0) == 0) {
                           int recoveredValue472 = recoveredValue463 + (1);
                           int recoveredValue473 = (int)(recoveredValue472);
                           int recoveredValue474 = (int)(recoveredValue472);
                           recoveredValue463 = recoveredValue473;
                           recoveredValue464 = recoveredValue474;
                           continue looprecoveredValue465;
                        } else {
                           recoveredValue453[recoveredValue456] = ((1 & 1) != 0);
                           int recoveredValue475 = recoveredValue456 + (1);
                           int recoveredValue476 = (int)(recoveredValue475);
                           int recoveredValue477 = (int)(recoveredValue475);
                           recoveredValue456 = recoveredValue476;
                           recoveredValue457 = recoveredValue477;
                           continue looprecoveredValue458;
                        }
                     }
                  }
               }
            }
            }
            int recoveredValue479 = 0;
            int recoveredValue481 = (int)(recoveredValue479);
            int recoveredValue482 = (int)(0);
            int recoveredValue493;
            loopExitrecoveredValue480: {
      looprecoveredValue483: while (true) {
               if (recoveredValue482 >= 16) {
                  recoveredValue493 = (int)(recoveredValue481);
                  break loopExitrecoveredValue480;
               } else {
                  boolean recoveredValue485 = recoveredValue453[recoveredValue481];
                  int recoveredValue489;
                  joinrecoveredValue486: {
            if ((recoveredValue485 ? 1 : 0) == 0) {
                     recoveredValue489 = (int)(0);
                     break joinrecoveredValue486;
                  } else {
                     recoveredValue489 = (int)(1);
                     break joinrecoveredValue486;
                  }
                  }
                  this.spr_u2543__u232C_((int)(recoveredValue489));
                  int recoveredValue490 = recoveredValue481 + (1);
                  int recoveredValue491 = (int)(recoveredValue490);
                  int recoveredValue492 = (int)(recoveredValue490);
                  recoveredValue481 = recoveredValue491;
                  recoveredValue482 = recoveredValue492;
                  continue looprecoveredValue483;
               }
            }
            }
            int recoveredValue494 = 0;
            int recoveredValue496 = (int)(recoveredValue494);
            int recoveredValue497 = (int)(0);
            int recoveredValue523;
            loopExitrecoveredValue495: {
      looprecoveredValue498: while (true) {
               if (recoveredValue497 >= 16) {
                  recoveredValue523 = (int)(recoveredValue496);
                  break loopExitrecoveredValue495;
               } else {
                  boolean recoveredValue500 = recoveredValue453[recoveredValue496];
                  if ((recoveredValue500 ? 1 : 0) == 0) {
                     int recoveredValue501 = recoveredValue496 + (1);
                     int recoveredValue502 = (int)(recoveredValue501);
                     int recoveredValue503 = (int)(recoveredValue501);
                     recoveredValue496 = recoveredValue502;
                     recoveredValue497 = recoveredValue503;
                     continue looprecoveredValue498;
                  } else {
                     int recoveredValue504 = (recoveredValue496 * 16);
                     int recoveredValue505 = recoveredValue504;
                     int recoveredValue506 = 0;
                     int recoveredValue507 = (int)(recoveredValue506);
                     int recoveredValue508 = (int)(0);
                     looprecoveredValue509: while (true) {
                        if (recoveredValue508 >= 16) {
                           int recoveredValue510 = recoveredValue496 + (1);
                           int recoveredValue511 = (int)(recoveredValue510);
                           int recoveredValue512 = (int)(recoveredValue510);
                           recoveredValue496 = recoveredValue511;
                           recoveredValue497 = recoveredValue512;
                           continue looprecoveredValue498;
                        } else {
                           boolean[] recoveredValue513 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224C_;
                           int recoveredValue514 = (recoveredValue505 + recoveredValue507);
                           boolean recoveredValue515 = recoveredValue513[recoveredValue514];
                           int recoveredValue519;
                           joinrecoveredValue516: {
                     if ((recoveredValue515 ? 1 : 0) == 0) {
                              recoveredValue519 = (int)(0);
                              break joinrecoveredValue516;
                           } else {
                              recoveredValue519 = (int)(1);
                              break joinrecoveredValue516;
                           }
                           }
                           this.spr_u2543__u232C_((int)(recoveredValue519));
                           int recoveredValue520 = recoveredValue507 + (1);
                           int recoveredValue521 = (int)(recoveredValue520);
                           int recoveredValue522 = (int)(recoveredValue520);
                           recoveredValue507 = recoveredValue521;
                           recoveredValue508 = recoveredValue522;
                           continue looprecoveredValue509;
                        }
                     }
                  }
               }
            }
            }
            this.spr_u2449__u232C_((int)(3), (int)(recoveredValue21));
            this.spr_u251C__u232C_((int)(15), (int)(recoveredValue397));
            int recoveredValue524 = 6636321;
            int recoveredValue525 = 0;
            int recoveredValue527 = (int)(recoveredValue525);
            int recoveredValue528 = (int)(recoveredValue524);
            int recoveredValue529 = (int)(0);
            int recoveredValue561;
            int recoveredValue562;
            loopExitrecoveredValue526: {
      looprecoveredValue530: while (true) {
               if (recoveredValue529 >= recoveredValue397) {
                  recoveredValue561 = (int)(recoveredValue527);
      recoveredValue562 = (int)(recoveredValue528);
                  break loopExitrecoveredValue526;
               } else {
                  byte[] recoveredValue532 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2122_;
                  byte recoveredValue533 = recoveredValue532[recoveredValue527];
                  int recoveredValue534 = (recoveredValue533 & 255);
                  int recoveredValue535 = recoveredValue534;
                  int recoveredValue536 = (recoveredValue534 << 2);
                  int recoveredValue537 = recoveredValue536;
                  int recoveredValue538 = (recoveredValue528 >>> recoveredValue537);
                  int recoveredValue539 = (recoveredValue538 & 15);
                  int recoveredValue540 = recoveredValue539;
                  int recoveredValue554;
                  joinrecoveredValue541: {
            if (recoveredValue539 == 1) {
                     recoveredValue554 = (int)(recoveredValue528);
                     break joinrecoveredValue541;
                  } else {
                     int recoveredValue543 = (8947848 - recoveredValue528);
                     int recoveredValue544 = (1118481 * recoveredValue540);
                     int recoveredValue545 = (recoveredValue543 + recoveredValue544);
                     int recoveredValue546 = (recoveredValue545 & 8947848);
                     int recoveredValue547 = recoveredValue546;
                     int recoveredValue548 = (recoveredValue540 << recoveredValue537);
                     int recoveredValue549 = (recoveredValue528 - recoveredValue548);
                     int recoveredValue550 = (recoveredValue547 >>> 3);
                     int recoveredValue551 = (recoveredValue549 + recoveredValue550);
                     int recoveredValue552 = recoveredValue551;
                     recoveredValue554 = (int)(recoveredValue552);
                     break joinrecoveredValue541;
                  }
                  }
                  int recoveredValue555 = (1 << recoveredValue540);
                  int recoveredValue556 = recoveredValue527 + (1);
                  int recoveredValue557 = (recoveredValue555 - 2);
                  this.spr_u2449__u232C_((int)(recoveredValue540), (int)(recoveredValue557));
                  int recoveredValue558 = (int)(recoveredValue556);
                  int recoveredValue559 = (int)(recoveredValue554);
                  int recoveredValue560 = (int)(recoveredValue556);
                  recoveredValue527 = recoveredValue558;
                  recoveredValue528 = recoveredValue559;
                  recoveredValue529 = recoveredValue560;
                  continue looprecoveredValue530;
               }
            }
            }
            int recoveredValue563 = 0;
            int recoveredValue565 = (int)(recoveredValue563);
            int recoveredValue566 = (int)(recoveredValue561);
            int recoveredValue567 = (int)(0);
            int recoveredValue604;
            int recoveredValue605;
            loopExitrecoveredValue564: {
      looprecoveredValue568: while (true) {
               if (recoveredValue567 >= recoveredValue21) {
                  recoveredValue604 = (int)(recoveredValue565);
      recoveredValue605 = (int)(recoveredValue566);
                  break loopExitrecoveredValue564;
               } else {
                  byte[] recoveredValue570 = recoveredValue24[recoveredValue565];
                  byte[] recoveredValue571 = recoveredValue570;
                  byte recoveredValue572 = recoveredValue571[0];
                  int recoveredValue573 = (recoveredValue572 & 255);
                  int recoveredValue574 = recoveredValue573;
                  int recoveredValue575 = (recoveredValue574 << 1);
                  this.spr_u2449__u232C_((int)(6), (int)(recoveredValue575));
                  int recoveredValue576 = 1;
                  int recoveredValue577 = (int)(recoveredValue576);
                  int recoveredValue578 = (int)(recoveredValue574);
                  int recoveredValue579 = (int)(1);
                  looprecoveredValue580: while (true) {
                     if (recoveredValue579 >= recoveredValue2) {
                        int recoveredValue581 = recoveredValue565 + (1);
                        int recoveredValue582 = (int)(recoveredValue581);
                        int recoveredValue583 = (int)(recoveredValue577);
                        int recoveredValue584 = (int)(recoveredValue581);
                        recoveredValue565 = recoveredValue582;
                        recoveredValue566 = recoveredValue583;
                        recoveredValue567 = recoveredValue584;
                        continue looprecoveredValue568;
                     } else {
                        byte recoveredValue585 = recoveredValue571[recoveredValue577];
                        int recoveredValue586 = (recoveredValue585 & 255);
                        int recoveredValue587 = recoveredValue586;
                        int recoveredValue588 = (int)(recoveredValue578);
                        int recoveredValue589 = (int)(recoveredValue578);
                        looprecoveredValue590: while (true) {
                           if (recoveredValue589 >= recoveredValue587) {
                              int recoveredValue591 = (int)(recoveredValue588);
                              int recoveredValue592 = (int)(recoveredValue588);
                              looprecoveredValue593: while (true) {
                                 if (recoveredValue592 <= recoveredValue587) {
                                    int recoveredValue594 = recoveredValue577 + (1);
                                    this.spr_u2543__u232C_((int)(0));
                                    int recoveredValue595 = (int)(recoveredValue594);
                                    int recoveredValue596 = (int)(recoveredValue591);
                                    int recoveredValue597 = (int)(recoveredValue594);
                                    recoveredValue577 = recoveredValue595;
                                    recoveredValue578 = recoveredValue596;
                                    recoveredValue579 = recoveredValue597;
                                    continue looprecoveredValue580;
                                 } else {
                                    int recoveredValue598 = recoveredValue591 + (-1);
                                    this.spr_u2449__u232C_((int)(2), (int)(3));
                                    int recoveredValue599 = (int)(recoveredValue598);
                                    int recoveredValue600 = (int)(recoveredValue598);
                                    recoveredValue591 = recoveredValue599;
                                    recoveredValue592 = recoveredValue600;
                                    continue looprecoveredValue593;
                                 }
                              }
                           } else {
                              int recoveredValue601 = recoveredValue588 + (1);
                              this.spr_u2449__u232C_((int)(2), (int)(2));
                              int recoveredValue602 = (int)(recoveredValue601);
                              int recoveredValue603 = (int)(recoveredValue601);
                              recoveredValue588 = recoveredValue602;
                              recoveredValue589 = recoveredValue603;
                              continue looprecoveredValue590;
                           }
                        }
                     }
                  }
               }
            }
            }
            int recoveredValue606 = 0;
            int recoveredValue607 = 0;
            int recoveredValue608 = (int)(recoveredValue605);
            int recoveredValue609 = (int)(recoveredValue606);
            int recoveredValue610 = (int)(recoveredValue607);
            int recoveredValue611 = (int)(0);
            looprecoveredValue612: while (true) {
               int recoveredValue613 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2339_;
               if (recoveredValue611 >= recoveredValue613) {
                  if (!(recoveredValue609 == recoveredValue397)) {
                     java.lang.IllegalStateException recoveredValue615 = new java.lang.IllegalStateException();
                     throw recoveredValue615;
                  }
                  return;
               } else {
                  int recoveredValue616 = (recoveredValue610 + 50);
                  int recoveredValue617 = (recoveredValue616 - 1);
                  int recoveredValue618 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2339_;
                  int recoveredValue619 = (recoveredValue618 - 1);
                  int recoveredValue620 = java.lang.Math.min((int)(recoveredValue617), (int)(recoveredValue619));
                  int recoveredValue621 = recoveredValue620;
                  byte[] recoveredValue622 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2122_;
                  byte recoveredValue623 = recoveredValue622[recoveredValue609];
                  int recoveredValue624 = (recoveredValue623 & 255);
                  int recoveredValue625 = recoveredValue624;
                  byte[] recoveredValue626 = recoveredValue24[recoveredValue624];
                  byte[] recoveredValue627 = recoveredValue626;
                  int[] recoveredValue628 = recoveredValue407[recoveredValue625];
                  int[] recoveredValue629 = recoveredValue628;
                  int recoveredValue630 = recoveredValue610;
                  int recoveredValue631 = (int)(recoveredValue630);
                  int recoveredValue632 = (int)(recoveredValue610);
                  looprecoveredValue633: while (true) {
                     if (recoveredValue632 > recoveredValue621) {
                        int recoveredValue634 = recoveredValue609 + (1);
                        int recoveredValue635 = (recoveredValue621 + 1);
                        int recoveredValue636 = recoveredValue635;
                        int recoveredValue637 = (int)(recoveredValue631);
                        int recoveredValue638 = (int)(recoveredValue634);
                        int recoveredValue639 = (int)(recoveredValue636);
                        int recoveredValue640 = (int)(recoveredValue636);
                        recoveredValue608 = recoveredValue637;
                        recoveredValue609 = recoveredValue638;
                        recoveredValue610 = recoveredValue639;
                        recoveredValue611 = recoveredValue640;
                        continue looprecoveredValue612;
                     } else {
                        int[] recoveredValue641 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2042_;
                        int recoveredValue642 = recoveredValue641[recoveredValue631];
                        int recoveredValue643 = recoveredValue642;
                        byte recoveredValue644 = recoveredValue627[recoveredValue642];
                        int recoveredValue645 = (recoveredValue644 & 255);
                        int recoveredValue646 = recoveredValue631 + (1);
                        int recoveredValue647 = recoveredValue629[recoveredValue643];
                        this.spr_u251C__u232C_((int)(recoveredValue645), (int)(recoveredValue647));
                        int recoveredValue648 = (int)(recoveredValue646);
                        int recoveredValue649 = (int)(recoveredValue646);
                        recoveredValue631 = recoveredValue648;
                        recoveredValue632 = recoveredValue649;
                        continue looprecoveredValue633;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u2247__u222B_() {
      int[] recoveredValue0 = new int[256];
      int[] recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = new int[256];
      int[] recoveredValue3 = recoveredValue2;
      boolean[] recoveredValue4 = new boolean[256];
      boolean[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue8 = (int)(recoveredValue6);
      int recoveredValue9 = (int)(0);
      int recoveredValue24;
      loopExitrecoveredValue7: {
looprecoveredValue10: while (true) {
         if (recoveredValue9 >= 20) {
            recoveredValue24 = (int)(recoveredValue8);
            break loopExitrecoveredValue7;
         } else {
            byte[] recoveredValue12 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
            int recoveredValue13 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
            int recoveredValue14 = (recoveredValue13 + recoveredValue8);
            int recoveredValue15 = (recoveredValue14 + 1);
            byte[] recoveredValue16 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
            int recoveredValue17 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
            int recoveredValue18 = (recoveredValue8 % recoveredValue17);
            int recoveredValue19 = (recoveredValue18 + 1);
            byte recoveredValue20 = recoveredValue16[recoveredValue19];
            int recoveredValue21 = recoveredValue8 + (1);
            recoveredValue12[recoveredValue15] = recoveredValue20;
            int recoveredValue22 = (int)(recoveredValue21);
            int recoveredValue23 = (int)(recoveredValue21);
            recoveredValue8 = recoveredValue22;
            recoveredValue9 = recoveredValue23;
            continue looprecoveredValue10;
         }
      }
      }
      int recoveredValue25 = 0;
      int recoveredValue27 = (int)(recoveredValue25);
      int recoveredValue28 = (int)(0);
      int recoveredValue37;
      loopExitrecoveredValue26: {
looprecoveredValue29: while (true) {
         int recoveredValue30 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
         int recoveredValue31 = (recoveredValue30 + 20);
         if (recoveredValue28 > recoveredValue31) {
            recoveredValue37 = (int)(recoveredValue27);
            break loopExitrecoveredValue26;
         } else {
            short[] recoveredValue33 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222B_;
            int recoveredValue34 = recoveredValue27 + (1);
            recoveredValue33[recoveredValue27] = (short)(0);
            int recoveredValue35 = (int)(recoveredValue34);
            int recoveredValue36 = (int)(recoveredValue34);
            recoveredValue27 = recoveredValue35;
            recoveredValue28 = recoveredValue36;
            continue looprecoveredValue29;
         }
      }
      }
      byte[] recoveredValue38 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
      byte[] recoveredValue39 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
      int recoveredValue40 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
      byte recoveredValue41 = recoveredValue39[recoveredValue40];
      recoveredValue38[0] = recoveredValue41;
      int recoveredValue42 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
      if (recoveredValue42 > 4000) {
         int recoveredValue43 = 0;
         int recoveredValue45 = (int)(recoveredValue43);
         int recoveredValue46 = (int)(0);
         int recoveredValue52;
         loopExitrecoveredValue44: {
   looprecoveredValue47: while (true) {
            if (recoveredValue46 > 255) {
               recoveredValue52 = (int)(recoveredValue45);
               break loopExitrecoveredValue44;
            } else {
               int recoveredValue49 = recoveredValue45 + (1);
               recoveredValue5[recoveredValue45] = ((0 & 1) != 0);
               int recoveredValue50 = (int)(recoveredValue49);
               int recoveredValue51 = (int)(recoveredValue49);
               recoveredValue45 = recoveredValue50;
               recoveredValue46 = recoveredValue51;
               continue looprecoveredValue47;
            }
         }
         }
         int recoveredValue53 = 0;
         int recoveredValue55 = (int)(recoveredValue53);
         int recoveredValue56 = (int)(0);
         int recoveredValue63;
         loopExitrecoveredValue54: {
   looprecoveredValue57: while (true) {
            if (recoveredValue56 > 65536) {
               recoveredValue63 = (int)(recoveredValue55);
               break loopExitrecoveredValue54;
            } else {
               int[] recoveredValue59 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
               int recoveredValue60 = recoveredValue55 + (1);
               recoveredValue59[recoveredValue55] = 0;
               int recoveredValue61 = (int)(recoveredValue60);
               int recoveredValue62 = (int)(recoveredValue60);
               recoveredValue55 = recoveredValue61;
               recoveredValue56 = recoveredValue62;
               continue looprecoveredValue57;
            }
         }
         }
         byte[] recoveredValue64 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
         byte recoveredValue65 = recoveredValue64[0];
         int recoveredValue66 = (recoveredValue65 & 255);
         int recoveredValue67 = recoveredValue66;
         int recoveredValue68 = 0;
         int recoveredValue70 = (int)(recoveredValue68);
         int recoveredValue71 = (int)(recoveredValue67);
         int recoveredValue72 = (int)(0);
         int recoveredValue91;
         int recoveredValue92;
         loopExitrecoveredValue69: {
   looprecoveredValue73: while (true) {
            int recoveredValue74 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
            if (recoveredValue72 >= recoveredValue74) {
               recoveredValue91 = (int)(recoveredValue70);
   recoveredValue92 = (int)(recoveredValue71);
               break loopExitrecoveredValue69;
            } else {
               byte[] recoveredValue76 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
               int recoveredValue77 = (recoveredValue70 + 1);
               byte recoveredValue78 = recoveredValue76[recoveredValue77];
               int recoveredValue79 = (recoveredValue78 & 255);
               int recoveredValue80 = recoveredValue79;
               int[] recoveredValue81 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
               int recoveredValue82 = (recoveredValue71 << 8);
               int recoveredValue83 = (recoveredValue82 + recoveredValue80);
               int recoveredValue84 = recoveredValue81[recoveredValue83];
               int recoveredValue85 = (recoveredValue84 + 1);
               int recoveredValue86 = recoveredValue70 + (1);
               recoveredValue81[recoveredValue83] = recoveredValue85;
               int recoveredValue87 = recoveredValue80;
               int recoveredValue88 = (int)(recoveredValue86);
               int recoveredValue89 = (int)(recoveredValue87);
               int recoveredValue90 = (int)(recoveredValue86);
               recoveredValue70 = recoveredValue88;
               recoveredValue71 = recoveredValue89;
               recoveredValue72 = recoveredValue90;
               continue looprecoveredValue73;
            }
         }
         }
         int recoveredValue93 = 1;
         int recoveredValue95 = (int)(recoveredValue93);
         int recoveredValue96 = (int)(1);
         int recoveredValue108;
         loopExitrecoveredValue94: {
   looprecoveredValue97: while (true) {
            if (recoveredValue96 > 65536) {
               recoveredValue108 = (int)(recoveredValue95);
               break loopExitrecoveredValue94;
            } else {
               int[] recoveredValue99 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
               int recoveredValue100 = recoveredValue99[recoveredValue95];
               int[] recoveredValue101 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
               int recoveredValue102 = (recoveredValue95 - 1);
               int recoveredValue103 = recoveredValue101[recoveredValue102];
               int recoveredValue104 = (recoveredValue100 + recoveredValue103);
               int recoveredValue105 = recoveredValue95 + (1);
               recoveredValue99[recoveredValue95] = recoveredValue104;
               int recoveredValue106 = (int)(recoveredValue105);
               int recoveredValue107 = (int)(recoveredValue105);
               recoveredValue95 = recoveredValue106;
               recoveredValue96 = recoveredValue107;
               continue looprecoveredValue97;
            }
         }
         }
         byte[] recoveredValue109 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
         byte recoveredValue110 = recoveredValue109[1];
         int recoveredValue111 = (recoveredValue110 & 255);
         int recoveredValue112 = recoveredValue111;
         int recoveredValue113 = 0;
         int recoveredValue115 = (int)(recoveredValue113);
         int recoveredValue116 = (int)(recoveredValue112);
         int recoveredValue117 = (int)(0);
         int recoveredValue141;
         int recoveredValue142;
         loopExitrecoveredValue114: {
   looprecoveredValue118: while (true) {
            int recoveredValue119 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
            int recoveredValue120 = (recoveredValue119 - 1);
            if (recoveredValue117 >= recoveredValue120) {
               recoveredValue141 = (int)(recoveredValue115);
   recoveredValue142 = (int)(recoveredValue116);
               break loopExitrecoveredValue114;
            } else {
               byte[] recoveredValue122 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
               int recoveredValue123 = (recoveredValue115 + 2);
               byte recoveredValue124 = recoveredValue122[recoveredValue123];
               int recoveredValue125 = (recoveredValue124 & 255);
               int recoveredValue126 = recoveredValue125;
               int recoveredValue127 = (recoveredValue116 << 8);
               int recoveredValue128 = (recoveredValue127 + recoveredValue126);
               int recoveredValue129 = recoveredValue128;
               int recoveredValue130 = recoveredValue126;
               int[] recoveredValue131 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
               int recoveredValue132 = recoveredValue131[recoveredValue129];
               int recoveredValue133 = (recoveredValue132 - 1);
               recoveredValue131[recoveredValue129] = recoveredValue133;
               int[] recoveredValue134 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
               int[] recoveredValue135 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
               int recoveredValue136 = recoveredValue135[recoveredValue129];
               int recoveredValue137 = recoveredValue115 + (1);
               recoveredValue134[recoveredValue136] = recoveredValue115;
               int recoveredValue138 = (int)(recoveredValue137);
               int recoveredValue139 = (int)(recoveredValue130);
               int recoveredValue140 = (int)(recoveredValue137);
               recoveredValue115 = recoveredValue138;
               recoveredValue116 = recoveredValue139;
               recoveredValue117 = recoveredValue140;
               continue looprecoveredValue118;
            }
         }
         }
         byte[] recoveredValue143 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
         int recoveredValue144 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
         byte recoveredValue145 = recoveredValue143[recoveredValue144];
         int recoveredValue146 = (recoveredValue145 & 255);
         int recoveredValue147 = (recoveredValue146 << 8);
         byte[] recoveredValue148 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
         byte recoveredValue149 = recoveredValue148[1];
         int recoveredValue150 = (recoveredValue149 & 255);
         int recoveredValue151 = (recoveredValue147 + recoveredValue150);
         int recoveredValue152 = recoveredValue151;
         int[] recoveredValue153 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
         int recoveredValue154 = recoveredValue153[recoveredValue152];
         int recoveredValue155 = (recoveredValue154 - 1);
         recoveredValue153[recoveredValue152] = recoveredValue155;
         int[] recoveredValue156 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
         int[] recoveredValue157 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
         int recoveredValue158 = recoveredValue157[recoveredValue152];
         int recoveredValue159 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
         int recoveredValue160 = (recoveredValue159 - 1);
         recoveredValue156[recoveredValue158] = recoveredValue160;
         int recoveredValue161 = 0;
         int recoveredValue163 = (int)(recoveredValue161);
         int recoveredValue164 = (int)(0);
         int recoveredValue170;
         loopExitrecoveredValue162: {
   looprecoveredValue165: while (true) {
            if (recoveredValue164 > 255) {
               recoveredValue170 = (int)(recoveredValue163);
               break loopExitrecoveredValue162;
            } else {
               int recoveredValue167 = recoveredValue163 + (1);
               recoveredValue1[recoveredValue163] = recoveredValue163;
               int recoveredValue168 = (int)(recoveredValue167);
               int recoveredValue169 = (int)(recoveredValue167);
               recoveredValue163 = recoveredValue168;
               recoveredValue164 = recoveredValue169;
               continue looprecoveredValue165;
            }
         }
         }
         int recoveredValue171 = 1;
         int recoveredValue173 = (int)(recoveredValue171);
         int recoveredValue180;
         loopExitrecoveredValue172: {
   looprecoveredValue174: while (true) {
            int recoveredValue175 = (3 * recoveredValue173);
            int recoveredValue176 = (recoveredValue175 + 1);
            int recoveredValue177 = recoveredValue176;
            if (recoveredValue176 <= 256) {
               int recoveredValue178 = (int)(recoveredValue177);
               recoveredValue173 = recoveredValue178;
               continue looprecoveredValue174;
            } else {
               recoveredValue180 = (int)(recoveredValue177);
               break loopExitrecoveredValue172;
            }
         }
         }
         int recoveredValue182 = (int)(recoveredValue170);
         int recoveredValue183 = (int)(recoveredValue152);
         int recoveredValue184 = (int)(recoveredValue180);
         int recoveredValue240;
         int recoveredValue241;
         int recoveredValue242;
         loopExitrecoveredValue181: {
   looprecoveredValue185: while (true) {
            int recoveredValue186 = (recoveredValue184 / 3);
            int recoveredValue187 = recoveredValue186;
            int recoveredValue188 = recoveredValue186;
            int recoveredValue190 = (int)(recoveredValue188);
            int recoveredValue191 = (int)(recoveredValue183);
            int recoveredValue192 = (int)(recoveredValue188);
            int recoveredValue234;
            int recoveredValue235;
            loopExitrecoveredValue189: {
      looprecoveredValue193: while (true) {
               if (recoveredValue192 > 255) {
                  recoveredValue234 = (int)(recoveredValue190);
      recoveredValue235 = (int)(recoveredValue191);
                  break loopExitrecoveredValue189;
               } else {
                  int recoveredValue195 = recoveredValue1[recoveredValue190];
                  int recoveredValue196 = recoveredValue195;
                  int recoveredValue197 = recoveredValue190;
                  int recoveredValue198 = (int)(recoveredValue197);
                  looprecoveredValue199: while (true) {
                     int[] recoveredValue200 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                     int recoveredValue201 = (recoveredValue198 - recoveredValue187);
                     int recoveredValue202 = recoveredValue1[recoveredValue201];
                     int recoveredValue203 = (recoveredValue202 + 1);
                     int recoveredValue204 = (recoveredValue203 << 8);
                     int recoveredValue205 = recoveredValue200[recoveredValue204];
                     int[] recoveredValue206 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                     int recoveredValue207 = (recoveredValue198 - recoveredValue187);
                     int recoveredValue208 = recoveredValue1[recoveredValue207];
                     int recoveredValue209 = (recoveredValue208 << 8);
                     int recoveredValue210 = recoveredValue206[recoveredValue209];
                     int recoveredValue211 = (recoveredValue205 - recoveredValue210);
                     int[] recoveredValue212 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                     int recoveredValue213 = (recoveredValue196 + 1);
                     int recoveredValue214 = (recoveredValue213 << 8);
                     int recoveredValue215 = recoveredValue212[recoveredValue214];
                     int[] recoveredValue216 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                     int recoveredValue217 = (recoveredValue196 << 8);
                     int recoveredValue218 = recoveredValue216[recoveredValue217];
                     int recoveredValue219 = (recoveredValue215 - recoveredValue218);
                     if (recoveredValue211 <= recoveredValue219) {
                        int recoveredValue220 = recoveredValue190 + (1);
                        recoveredValue1[recoveredValue198] = recoveredValue196;
                        int recoveredValue221 = (int)(recoveredValue220);
                        int recoveredValue222 = (int)(recoveredValue198);
                        int recoveredValue223 = (int)(recoveredValue220);
                        recoveredValue190 = recoveredValue221;
                        recoveredValue191 = recoveredValue222;
                        recoveredValue192 = recoveredValue223;
                        continue looprecoveredValue193;
                     } else {
                        int recoveredValue224 = (recoveredValue198 - recoveredValue187);
                        int recoveredValue225 = recoveredValue1[recoveredValue224];
                        recoveredValue1[recoveredValue198] = recoveredValue225;
                        int recoveredValue226 = (recoveredValue198 - recoveredValue187);
                        int recoveredValue227 = recoveredValue226;
                        int recoveredValue228 = (recoveredValue187 - 1);
                        if (recoveredValue226 > recoveredValue228) {
                           int recoveredValue229 = (int)(recoveredValue227);
                           recoveredValue198 = recoveredValue229;
                           continue looprecoveredValue199;
                        } else {
                           int recoveredValue230 = recoveredValue190 + (1);
                           recoveredValue1[recoveredValue227] = recoveredValue196;
                           int recoveredValue231 = (int)(recoveredValue230);
                           int recoveredValue232 = (int)(recoveredValue227);
                           int recoveredValue233 = (int)(recoveredValue230);
                           recoveredValue190 = recoveredValue231;
                           recoveredValue191 = recoveredValue232;
                           recoveredValue192 = recoveredValue233;
                           continue looprecoveredValue193;
                        }
                     }
                  }
               }
            }
            }
            if (recoveredValue187 != 1) {
               int recoveredValue236 = (int)(recoveredValue234);
               int recoveredValue237 = (int)(recoveredValue235);
               int recoveredValue238 = (int)(recoveredValue187);
               recoveredValue182 = recoveredValue236;
               recoveredValue183 = recoveredValue237;
               recoveredValue184 = recoveredValue238;
               continue looprecoveredValue185;
            } else {
               recoveredValue240 = (int)(recoveredValue234);
   recoveredValue241 = (int)(recoveredValue235);
   recoveredValue242 = (int)(recoveredValue187);
               break loopExitrecoveredValue181;
            }
         }
         }
         int recoveredValue243 = 0;
         int recoveredValue245 = (int)(recoveredValue243);
         int recoveredValue246 = (int)(recoveredValue241);
         int recoveredValue247 = (int)(recoveredValue142);
         int recoveredValue248 = (int)(recoveredValue242);
         int recoveredValue249 = (int)(0);
         int recoveredValue523;
         int recoveredValue524;
         int recoveredValue525;
         int recoveredValue526;
         loopExitrecoveredValue244: {
   looprecoveredValue250: while (true) {
            if (recoveredValue249 > 255) {
               recoveredValue523 = (int)(recoveredValue245);
   recoveredValue524 = (int)(recoveredValue246);
   recoveredValue525 = (int)(recoveredValue247);
   recoveredValue526 = (int)(recoveredValue248);
               break loopExitrecoveredValue244;
            } else {
               int recoveredValue252 = recoveredValue1[recoveredValue245];
               int recoveredValue253 = recoveredValue252;
               int recoveredValue254 = 0;
               int recoveredValue256 = (int)(recoveredValue254);
               int recoveredValue257 = (int)(recoveredValue248);
               int recoveredValue258 = (int)(0);
               int recoveredValue305;
               int recoveredValue306;
               loopExitrecoveredValue255: {
         looprecoveredValue259: while (true) {
                  if (recoveredValue258 > 255) {
                     recoveredValue305 = (int)(recoveredValue256);
         recoveredValue306 = (int)(recoveredValue257);
                     break loopExitrecoveredValue255;
                  } else {
                     int recoveredValue261 = (recoveredValue253 << 8);
                     int recoveredValue262 = (recoveredValue261 + recoveredValue256);
                     int recoveredValue263 = recoveredValue262;
                     int[] recoveredValue264 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                     int recoveredValue265 = recoveredValue264[recoveredValue263];
                     int recoveredValue266 = (recoveredValue265 & 2097152);
                     if (recoveredValue266 == 2097152) {
                        int recoveredValue267 = recoveredValue256 + (1);
                        int recoveredValue268 = (int)(recoveredValue267);
                        int recoveredValue269 = (int)(recoveredValue257);
                        int recoveredValue270 = (int)(recoveredValue267);
                        recoveredValue256 = recoveredValue268;
                        recoveredValue257 = recoveredValue269;
                        recoveredValue258 = recoveredValue270;
                        continue looprecoveredValue259;
                     } else {
                        int[] recoveredValue271 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                        int recoveredValue272 = recoveredValue271[recoveredValue263];
                        int recoveredValue273 = (recoveredValue272 & -2097153);
                        int recoveredValue274 = recoveredValue273;
                        int[] recoveredValue275 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                        int recoveredValue276 = (recoveredValue263 + 1);
                        int recoveredValue277 = recoveredValue275[recoveredValue276];
                        int recoveredValue278 = (recoveredValue277 & -2097153);
                        int recoveredValue279 = (recoveredValue278 - 1);
                        int recoveredValue280 = recoveredValue279;
                        if (recoveredValue279 <= recoveredValue274) {
                           int[] recoveredValue281 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                           int recoveredValue282 = recoveredValue281[recoveredValue263];
                           int recoveredValue283 = (recoveredValue282 | 2097152);
                           recoveredValue281[recoveredValue263] = recoveredValue283;
                           int recoveredValue284 = recoveredValue256 + (1);
                           int recoveredValue285 = (int)(recoveredValue284);
                           int recoveredValue286 = (int)(recoveredValue280);
                           int recoveredValue287 = (int)(recoveredValue284);
                           recoveredValue256 = recoveredValue285;
                           recoveredValue257 = recoveredValue286;
                           recoveredValue258 = recoveredValue287;
                           continue looprecoveredValue259;
                        } else {
                           this.spr_u21A1__u222B_((int)(recoveredValue274), (int)(recoveredValue280), (int)(2));
                           int recoveredValue288 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2328_;
                           int recoveredValue289 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222C_;
                           if (recoveredValue288 <= recoveredValue289) {
                              int[] recoveredValue290 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                              int recoveredValue291 = recoveredValue290[recoveredValue263];
                              int recoveredValue292 = (recoveredValue291 | 2097152);
                              recoveredValue290[recoveredValue263] = recoveredValue292;
                              int recoveredValue293 = recoveredValue256 + (1);
                              int recoveredValue294 = (int)(recoveredValue293);
                              int recoveredValue295 = (int)(recoveredValue280);
                              int recoveredValue296 = (int)(recoveredValue293);
                              recoveredValue256 = recoveredValue294;
                              recoveredValue257 = recoveredValue295;
                              recoveredValue258 = recoveredValue296;
                              continue looprecoveredValue259;
                           } else {
                              boolean recoveredValue297 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224B_;
                              if (!((recoveredValue297 ? 1 : 0) == 0)) {
                                 return;
                              }
                              int[] recoveredValue298 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                              int recoveredValue299 = recoveredValue298[recoveredValue263];
                              int recoveredValue300 = (recoveredValue299 | 2097152);
                              recoveredValue298[recoveredValue263] = recoveredValue300;
                              int recoveredValue301 = recoveredValue256 + (1);
                              int recoveredValue302 = (int)(recoveredValue301);
                              int recoveredValue303 = (int)(recoveredValue280);
                              int recoveredValue304 = (int)(recoveredValue301);
                              recoveredValue256 = recoveredValue302;
                              recoveredValue257 = recoveredValue303;
                              recoveredValue258 = recoveredValue304;
                              continue looprecoveredValue259;
                           }
                        }
                     }
                  }
               }
               }
               recoveredValue5[recoveredValue253] = ((1 & 1) != 0);
               if (recoveredValue245 >= 255) {
                  int recoveredValue307 = 0;
                  int recoveredValue309 = (int)(recoveredValue307);
                  int recoveredValue310 = (int)(0);
                  int recoveredValue321;
                  loopExitrecoveredValue308: {
            looprecoveredValue311: while (true) {
                     if (recoveredValue310 > 255) {
                        recoveredValue321 = (int)(recoveredValue309);
                        break loopExitrecoveredValue308;
                     } else {
                        int[] recoveredValue313 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                        int recoveredValue314 = (recoveredValue309 << 8);
                        int recoveredValue315 = (recoveredValue314 + recoveredValue253);
                        int recoveredValue316 = recoveredValue313[recoveredValue315];
                        int recoveredValue317 = (recoveredValue316 & -2097153);
                        int recoveredValue318 = recoveredValue309 + (1);
                        recoveredValue3[recoveredValue309] = recoveredValue317;
                        int recoveredValue319 = (int)(recoveredValue318);
                        int recoveredValue320 = (int)(recoveredValue318);
                        recoveredValue309 = recoveredValue319;
                        recoveredValue310 = recoveredValue320;
                        continue looprecoveredValue311;
                     }
                  }
                  }
                  int[] recoveredValue322 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                  int recoveredValue323 = (recoveredValue253 << 8);
                  int recoveredValue324 = recoveredValue322[recoveredValue323];
                  int recoveredValue325 = (recoveredValue324 & -2097153);
                  int recoveredValue326 = recoveredValue325;
                  int recoveredValue328 = (int)(recoveredValue326);
                  int recoveredValue329 = (int)(recoveredValue247);
                  int recoveredValue330 = (int)(recoveredValue325);
                  int recoveredValue366;
                  int recoveredValue367;
                  loopExitrecoveredValue327: {
            looprecoveredValue331: while (true) {
                     int[] recoveredValue332 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                     int recoveredValue333 = (recoveredValue253 + 1);
                     int recoveredValue334 = (recoveredValue333 << 8);
                     int recoveredValue335 = recoveredValue332[recoveredValue334];
                     int recoveredValue336 = (recoveredValue335 & -2097153);
                     if (recoveredValue330 >= recoveredValue336) {
                        recoveredValue366 = (int)(recoveredValue328);
            recoveredValue367 = (int)(recoveredValue329);
                        break loopExitrecoveredValue327;
                     } else {
                        byte[] recoveredValue338 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
                        int[] recoveredValue339 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                        int recoveredValue340 = recoveredValue339[recoveredValue328];
                        byte recoveredValue341 = recoveredValue338[recoveredValue340];
                        int recoveredValue342 = (recoveredValue341 & 255);
                        int recoveredValue343 = recoveredValue342;
                        boolean recoveredValue344 = recoveredValue5[recoveredValue342];
                        joinrecoveredValue345: {
                  if ((recoveredValue344 ? 1 : 0) != 0) {
                           
                           break joinrecoveredValue345;
                        } else {
                           int[] recoveredValue347 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                           int recoveredValue348 = recoveredValue3[recoveredValue343];
                           int[] recoveredValue349 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                           int recoveredValue350 = recoveredValue349[recoveredValue328];
                           int recoveredValue357;
                           joinrecoveredValue351: {
                     if (recoveredValue350 != 0) {
                              int[] recoveredValue352 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                              int recoveredValue353 = recoveredValue352[recoveredValue328];
                              recoveredValue357 = (int)(recoveredValue353);
                              break joinrecoveredValue351;
                           } else {
                              int recoveredValue355 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
                              recoveredValue357 = (int)(recoveredValue355);
                              break joinrecoveredValue351;
                           }
                           }
                           int recoveredValue358 = (recoveredValue357 - 1);
                           recoveredValue347[recoveredValue348] = recoveredValue358;
                           int recoveredValue359 = recoveredValue3[recoveredValue343];
                           int recoveredValue360 = (recoveredValue359 + 1);
                           recoveredValue3[recoveredValue343] = recoveredValue360;
                           
                           break joinrecoveredValue345;
                        }
                        }
                        int recoveredValue362 = recoveredValue328 + (1);
                        int recoveredValue363 = (int)(recoveredValue362);
                        int recoveredValue364 = (int)(recoveredValue343);
                        int recoveredValue365 = (int)(recoveredValue362);
                        recoveredValue328 = recoveredValue363;
                        recoveredValue329 = recoveredValue364;
                        recoveredValue330 = recoveredValue365;
                        continue looprecoveredValue331;
                     }
                  }
                  }
                  int recoveredValue368 = 0;
                  int recoveredValue370 = (int)(recoveredValue368);
                  int recoveredValue371 = (int)(0);
                  int recoveredValue382;
                  loopExitrecoveredValue369: {
            looprecoveredValue372: while (true) {
                     if (recoveredValue371 > 255) {
                        recoveredValue382 = (int)(recoveredValue370);
                        break loopExitrecoveredValue369;
                     } else {
                        int[] recoveredValue374 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                        int recoveredValue375 = (recoveredValue370 << 8);
                        int recoveredValue376 = (recoveredValue375 + recoveredValue253);
                        int recoveredValue377 = recoveredValue374[recoveredValue376];
                        int recoveredValue378 = (recoveredValue377 | 2097152);
                        int recoveredValue379 = recoveredValue370 + (1);
                        recoveredValue374[recoveredValue376] = recoveredValue378;
                        int recoveredValue380 = (int)(recoveredValue379);
                        int recoveredValue381 = (int)(recoveredValue379);
                        recoveredValue370 = recoveredValue380;
                        recoveredValue371 = recoveredValue381;
                        continue looprecoveredValue372;
                     }
                  }
                  }
                  int recoveredValue383 = recoveredValue245 + (1);
                  int recoveredValue384 = (int)(recoveredValue383);
                  int recoveredValue385 = (int)(recoveredValue382);
                  int recoveredValue386 = (int)(recoveredValue367);
                  int recoveredValue387 = (int)(recoveredValue306);
                  int recoveredValue388 = (int)(recoveredValue383);
                  recoveredValue245 = recoveredValue384;
                  recoveredValue246 = recoveredValue385;
                  recoveredValue247 = recoveredValue386;
                  recoveredValue248 = recoveredValue387;
                  recoveredValue249 = recoveredValue388;
                  continue looprecoveredValue250;
               } else {
                  int[] recoveredValue389 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                  int recoveredValue390 = (recoveredValue253 << 8);
                  int recoveredValue391 = recoveredValue389[recoveredValue390];
                  int recoveredValue392 = (recoveredValue391 & -2097153);
                  int recoveredValue393 = recoveredValue392;
                  int[] recoveredValue394 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                  int recoveredValue395 = (recoveredValue253 + 1);
                  int recoveredValue396 = (recoveredValue395 << 8);
                  int recoveredValue397 = recoveredValue394[recoveredValue396];
                  int recoveredValue398 = (recoveredValue397 & -2097153);
                  int recoveredValue399 = (recoveredValue398 - recoveredValue393);
                  int recoveredValue400 = recoveredValue399;
                  int recoveredValue401 = 0;
                  int recoveredValue403 = (int)(recoveredValue401);
                  int recoveredValue404 = (int)(recoveredValue400);
                  int recoveredValue411;
                  loopExitrecoveredValue402: {
            looprecoveredValue405: while (true) {
                     int recoveredValue406 = (recoveredValue404 >> recoveredValue403);
                     if (recoveredValue406 <= 65534) {
                        recoveredValue411 = (int)(recoveredValue403);
                        break loopExitrecoveredValue402;
                     } else {
                        int recoveredValue408 = recoveredValue403 + (1);
                        int recoveredValue409 = (int)(recoveredValue408);
                        int recoveredValue410 = (int)(recoveredValue400);
                        recoveredValue403 = recoveredValue409;
                        recoveredValue404 = recoveredValue410;
                        continue looprecoveredValue405;
                     }
                  }
                  }
                  int recoveredValue412 = 0;
                  int recoveredValue414 = (int)(recoveredValue412);
                  int recoveredValue415 = (int)(0);
                  int recoveredValue436;
                  loopExitrecoveredValue413: {
            looprecoveredValue416: while (true) {
                     if (recoveredValue415 >= recoveredValue400) {
                        recoveredValue436 = (int)(recoveredValue414);
                        break loopExitrecoveredValue413;
                     } else {
                        int[] recoveredValue418 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                        int recoveredValue419 = (recoveredValue393 + recoveredValue414);
                        int recoveredValue420 = recoveredValue418[recoveredValue419];
                        int recoveredValue421 = (recoveredValue420 + 1);
                        int recoveredValue422 = recoveredValue421;
                        int recoveredValue423 = (recoveredValue414 >> recoveredValue411);
                        short recoveredValue424 = (short)(recoveredValue423);
                        short recoveredValue425 = recoveredValue424;
                        short[] recoveredValue426 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222B_;
                        recoveredValue426[recoveredValue422] = recoveredValue425;
                        joinrecoveredValue427: {
                  if (recoveredValue422 > 20) {
                           
                           break joinrecoveredValue427;
                        } else {
                           short[] recoveredValue429 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222B_;
                           int recoveredValue430 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
                           int recoveredValue431 = (recoveredValue422 + recoveredValue430);
                           recoveredValue429[recoveredValue431] = recoveredValue425;
                           
                           break joinrecoveredValue427;
                        }
                        }
                        int recoveredValue433 = recoveredValue414 + (1);
                        int recoveredValue434 = (int)(recoveredValue433);
                        int recoveredValue435 = (int)(recoveredValue433);
                        recoveredValue414 = recoveredValue434;
                        recoveredValue415 = recoveredValue435;
                        continue looprecoveredValue416;
                     }
                  }
                  }
                  int recoveredValue437 = (recoveredValue400 - 1);
                  int recoveredValue438 = (recoveredValue437 >> recoveredValue411);
                  if (!(recoveredValue438 <= 65535)) {
                     java.lang.IllegalStateException recoveredValue440 = new java.lang.IllegalStateException();
                     throw recoveredValue440;
                  }
                  int recoveredValue441 = 0;
                  int recoveredValue443 = (int)(recoveredValue441);
                  int recoveredValue444 = (int)(0);
                  int recoveredValue455;
                  loopExitrecoveredValue442: {
            looprecoveredValue445: while (true) {
                     if (recoveredValue444 > 255) {
                        recoveredValue455 = (int)(recoveredValue443);
                        break loopExitrecoveredValue442;
                     } else {
                        int[] recoveredValue447 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                        int recoveredValue448 = (recoveredValue443 << 8);
                        int recoveredValue449 = (recoveredValue448 + recoveredValue253);
                        int recoveredValue450 = recoveredValue447[recoveredValue449];
                        int recoveredValue451 = (recoveredValue450 & -2097153);
                        int recoveredValue452 = recoveredValue443 + (1);
                        recoveredValue3[recoveredValue443] = recoveredValue451;
                        int recoveredValue453 = (int)(recoveredValue452);
                        int recoveredValue454 = (int)(recoveredValue452);
                        recoveredValue443 = recoveredValue453;
                        recoveredValue444 = recoveredValue454;
                        continue looprecoveredValue445;
                     }
                  }
                  }
                  int[] recoveredValue456 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                  int recoveredValue457 = (recoveredValue253 << 8);
                  int recoveredValue458 = recoveredValue456[recoveredValue457];
                  int recoveredValue459 = (recoveredValue458 & -2097153);
                  int recoveredValue460 = recoveredValue459;
                  int recoveredValue462 = (int)(recoveredValue460);
                  int recoveredValue463 = (int)(recoveredValue247);
                  int recoveredValue464 = (int)(recoveredValue459);
                  int recoveredValue500;
                  int recoveredValue501;
                  loopExitrecoveredValue461: {
            looprecoveredValue465: while (true) {
                     int[] recoveredValue466 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                     int recoveredValue467 = (recoveredValue253 + 1);
                     int recoveredValue468 = (recoveredValue467 << 8);
                     int recoveredValue469 = recoveredValue466[recoveredValue468];
                     int recoveredValue470 = (recoveredValue469 & -2097153);
                     if (recoveredValue464 >= recoveredValue470) {
                        recoveredValue500 = (int)(recoveredValue462);
            recoveredValue501 = (int)(recoveredValue463);
                        break loopExitrecoveredValue461;
                     } else {
                        byte[] recoveredValue472 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
                        int[] recoveredValue473 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                        int recoveredValue474 = recoveredValue473[recoveredValue462];
                        byte recoveredValue475 = recoveredValue472[recoveredValue474];
                        int recoveredValue476 = (recoveredValue475 & 255);
                        int recoveredValue477 = recoveredValue476;
                        boolean recoveredValue478 = recoveredValue5[recoveredValue476];
                        joinrecoveredValue479: {
                  if ((recoveredValue478 ? 1 : 0) != 0) {
                           
                           break joinrecoveredValue479;
                        } else {
                           int[] recoveredValue481 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                           int recoveredValue482 = recoveredValue3[recoveredValue477];
                           int[] recoveredValue483 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                           int recoveredValue484 = recoveredValue483[recoveredValue462];
                           int recoveredValue491;
                           joinrecoveredValue485: {
                     if (recoveredValue484 != 0) {
                              int[] recoveredValue486 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                              int recoveredValue487 = recoveredValue486[recoveredValue462];
                              recoveredValue491 = (int)(recoveredValue487);
                              break joinrecoveredValue485;
                           } else {
                              int recoveredValue489 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
                              recoveredValue491 = (int)(recoveredValue489);
                              break joinrecoveredValue485;
                           }
                           }
                           int recoveredValue492 = (recoveredValue491 - 1);
                           recoveredValue481[recoveredValue482] = recoveredValue492;
                           int recoveredValue493 = recoveredValue3[recoveredValue477];
                           int recoveredValue494 = (recoveredValue493 + 1);
                           recoveredValue3[recoveredValue477] = recoveredValue494;
                           
                           break joinrecoveredValue479;
                        }
                        }
                        int recoveredValue496 = recoveredValue462 + (1);
                        int recoveredValue497 = (int)(recoveredValue496);
                        int recoveredValue498 = (int)(recoveredValue477);
                        int recoveredValue499 = (int)(recoveredValue496);
                        recoveredValue462 = recoveredValue497;
                        recoveredValue463 = recoveredValue498;
                        recoveredValue464 = recoveredValue499;
                        continue looprecoveredValue465;
                     }
                  }
                  }
                  int recoveredValue502 = 0;
                  int recoveredValue504 = (int)(recoveredValue502);
                  int recoveredValue505 = (int)(0);
                  int recoveredValue516;
                  loopExitrecoveredValue503: {
            looprecoveredValue506: while (true) {
                     if (recoveredValue505 > 255) {
                        recoveredValue516 = (int)(recoveredValue504);
                        break loopExitrecoveredValue503;
                     } else {
                        int[] recoveredValue508 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21C6_;
                        int recoveredValue509 = (recoveredValue504 << 8);
                        int recoveredValue510 = (recoveredValue509 + recoveredValue253);
                        int recoveredValue511 = recoveredValue508[recoveredValue510];
                        int recoveredValue512 = (recoveredValue511 | 2097152);
                        int recoveredValue513 = recoveredValue504 + (1);
                        recoveredValue508[recoveredValue510] = recoveredValue512;
                        int recoveredValue514 = (int)(recoveredValue513);
                        int recoveredValue515 = (int)(recoveredValue513);
                        recoveredValue504 = recoveredValue514;
                        recoveredValue505 = recoveredValue515;
                        continue looprecoveredValue506;
                     }
                  }
                  }
                  int recoveredValue517 = recoveredValue245 + (1);
                  int recoveredValue518 = (int)(recoveredValue517);
                  int recoveredValue519 = (int)(recoveredValue516);
                  int recoveredValue520 = (int)(recoveredValue501);
                  int recoveredValue521 = (int)(recoveredValue400);
                  int recoveredValue522 = (int)(recoveredValue517);
                  recoveredValue245 = recoveredValue518;
                  recoveredValue246 = recoveredValue519;
                  recoveredValue247 = recoveredValue520;
                  recoveredValue248 = recoveredValue521;
                  recoveredValue249 = recoveredValue522;
                  continue looprecoveredValue250;
               }
            }
         }
         }
         return;
      } else {
         int recoveredValue527 = 0;
         int recoveredValue528 = (int)(recoveredValue527);
         int recoveredValue529 = (int)(0);
         looprecoveredValue530: while (true) {
            int recoveredValue531 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
            if (recoveredValue529 >= recoveredValue531) {
               ((com.spire.presentation.packages.sprsrg)(this)).spr_u224B_ = ((0 & 1) != 0);
               ((com.spire.presentation.packages.sprsrg)(this)).spr_u222C_ = 0;
               ((com.spire.presentation.packages.sprsrg)(this)).spr_u2328_ = 0;
               int recoveredValue532 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
               int recoveredValue533 = (recoveredValue532 - 1);
               this.spr_u2476__u222B_((int)(0), (int)(recoveredValue533), (int)(0));
               return;
            } else {
               int[] recoveredValue534 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
               int recoveredValue535 = recoveredValue528 + (1);
               recoveredValue534[recoveredValue528] = recoveredValue528;
               int recoveredValue536 = (int)(recoveredValue535);
               int recoveredValue537 = (int)(recoveredValue535);
               recoveredValue528 = recoveredValue536;
               recoveredValue529 = recoveredValue537;
               continue looprecoveredValue530;
            }
         }
      }
   }

   private void spr_u2449__u232C_(int arg0, int arg1) throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprsrg)(this)).spr_uFEFF__u2014_;
      int recoveredValue1 = (recoveredValue0 - arg0);
      ((com.spire.presentation.packages.sprsrg)(this)).spr_uFEFF__u2014_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2046_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprsrg)(this)).spr_uFEFF__u2014_;
      int recoveredValue4 = (arg1 << recoveredValue3);
      int recoveredValue5 = (recoveredValue2 | recoveredValue4);
      ((com.spire.presentation.packages.sprsrg)(this)).spr_u2046_ = recoveredValue5;
      int recoveredValue6 = ((com.spire.presentation.packages.sprsrg)(this)).spr_uFEFF__u2014_;
      if (recoveredValue6 > 24) {
         return;
      } else {
         java.io.OutputStream recoveredValue7 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u21A1_;
         int recoveredValue8 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2046_;
         int recoveredValue9 = (recoveredValue8 >>> 24);
         ((java.io.OutputStream)(recoveredValue7)).write((int)(recoveredValue9));
         int recoveredValue10 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2046_;
         int recoveredValue11 = (recoveredValue10 << 8);
         ((com.spire.presentation.packages.sprsrg)(this)).spr_u2046_ = recoveredValue11;
         int recoveredValue12 = ((com.spire.presentation.packages.sprsrg)(this)).spr_uFEFF__u2014_;
         int recoveredValue13 = (recoveredValue12 + 8);
         ((com.spire.presentation.packages.sprsrg)(this)).spr_uFEFF__u2014_ = recoveredValue13;
         return;
      }
   }

   private void spr_u257E__u232C_(int[] arg0, byte[] arg1, int arg2, int arg3, int arg4) {
      int recoveredValue0 = 0;
      int recoveredValue1 = arg2;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(arg2);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 > arg3) {
            return;
         } else {
            int recoveredValue6 = 0;
            int recoveredValue7 = (int)(recoveredValue2);
            int recoveredValue8 = (int)(recoveredValue6);
            int recoveredValue9 = (int)(0);
            looprecoveredValue10: while (true) {
               if (recoveredValue9 >= arg4) {
                  int recoveredValue11 = recoveredValue3 + (1);
                  int recoveredValue12 = (recoveredValue7 << 1);
                  int recoveredValue13 = recoveredValue12;
                  int recoveredValue14 = (int)(recoveredValue13);
                  int recoveredValue15 = (int)(recoveredValue11);
                  int recoveredValue16 = (int)(recoveredValue11);
                  recoveredValue2 = recoveredValue14;
                  recoveredValue3 = recoveredValue15;
                  recoveredValue4 = recoveredValue16;
                  continue looprecoveredValue5;
               } else {
                  byte recoveredValue17 = arg1[recoveredValue8];
                  int recoveredValue18 = (recoveredValue17 & 255);
                  int recoveredValue23;
                  joinrecoveredValue19: {
            if (recoveredValue18 != recoveredValue3) {
                     recoveredValue23 = (int)(recoveredValue7);
                     break joinrecoveredValue19;
                  } else {
                     arg0[recoveredValue8] = recoveredValue7;
                     int recoveredValue21 = recoveredValue7 + (1);
                     recoveredValue23 = (int)(recoveredValue21);
                     break joinrecoveredValue19;
                  }
                  }
                  int recoveredValue24 = recoveredValue8 + (1);
                  int recoveredValue25 = (int)(recoveredValue23);
                  int recoveredValue26 = (int)(recoveredValue24);
                  int recoveredValue27 = (int)(recoveredValue24);
                  recoveredValue7 = recoveredValue25;
                  recoveredValue8 = recoveredValue26;
                  recoveredValue9 = recoveredValue27;
                  continue looprecoveredValue10;
               }
            }
         }
      }
   }

   private void spr_u21A1__u222B_(int arg0, int arg1, int arg2) {
      java.util.Vector recoveredValue0 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2031_;
      java.util.Vector recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = arg0;
      int recoveredValue4 = arg1;
      int recoveredValue5 = arg2;
      int recoveredValue6 = (int)(recoveredValue2);
      int recoveredValue7 = (int)(recoveredValue3);
      int recoveredValue8 = (int)(recoveredValue4);
      int recoveredValue9 = (int)(recoveredValue5);
      int recoveredValue10 = (int)(recoveredValue4);
      looprecoveredValue11: while (true) {
         int recoveredValue12 = (recoveredValue10 - recoveredValue7);
         if (recoveredValue12 < 20) {
            this.spr_u2476__u222B_((int)(recoveredValue7), (int)(recoveredValue8), (int)(recoveredValue9));
            if (recoveredValue6 < 1) {
               return;
            } else {
               int recoveredValue13 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2328_;
               int recoveredValue14 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222C_;
               if (recoveredValue13 <= recoveredValue14) {
                  int recoveredValue15 = recoveredValue6 + (-1);
                  java.lang.Object recoveredValue16 = ((java.util.Vector)(recoveredValue1)).elementAt((int)(recoveredValue15));
                  com.spire.presentation.packages.sprhxm recoveredValue17 = (com.spire.presentation.packages.sprhxm)((java.lang.Object)(recoveredValue16));
                  int recoveredValue18 = ((com.spire.presentation.packages.sprhxm)(recoveredValue17)).spr_u203C_;
                  int recoveredValue19 = recoveredValue18;
                  int recoveredValue20 = ((com.spire.presentation.packages.sprhxm)(recoveredValue17)).spr_u2031_;
                  int recoveredValue21 = recoveredValue20;
                  int recoveredValue22 = ((com.spire.presentation.packages.sprhxm)(recoveredValue17)).spr_u201D_;
                  int recoveredValue23 = recoveredValue22;
                  int recoveredValue24 = (int)(recoveredValue15);
                  int recoveredValue25 = (int)(recoveredValue19);
                  int recoveredValue26 = (int)(recoveredValue21);
                  int recoveredValue27 = (int)(recoveredValue23);
                  int recoveredValue28 = (int)(recoveredValue21);
                  recoveredValue6 = recoveredValue24;
                  recoveredValue7 = recoveredValue25;
                  recoveredValue8 = recoveredValue26;
                  recoveredValue9 = recoveredValue27;
                  recoveredValue10 = recoveredValue28;
                  continue looprecoveredValue11;
               } else {
                  boolean recoveredValue29 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224B_;
                  if (!((recoveredValue29 ? 1 : 0) == 0)) {
                     return;
                  }
                  int recoveredValue30 = recoveredValue6 + (-1);
                  java.lang.Object recoveredValue31 = ((java.util.Vector)(recoveredValue1)).elementAt((int)(recoveredValue30));
                  com.spire.presentation.packages.sprhxm recoveredValue32 = (com.spire.presentation.packages.sprhxm)((java.lang.Object)(recoveredValue31));
                  int recoveredValue33 = ((com.spire.presentation.packages.sprhxm)(recoveredValue32)).spr_u203C_;
                  int recoveredValue34 = recoveredValue33;
                  int recoveredValue35 = ((com.spire.presentation.packages.sprhxm)(recoveredValue32)).spr_u2031_;
                  int recoveredValue36 = recoveredValue35;
                  int recoveredValue37 = ((com.spire.presentation.packages.sprhxm)(recoveredValue32)).spr_u201D_;
                  int recoveredValue38 = recoveredValue37;
                  int recoveredValue39 = (int)(recoveredValue30);
                  int recoveredValue40 = (int)(recoveredValue34);
                  int recoveredValue41 = (int)(recoveredValue36);
                  int recoveredValue42 = (int)(recoveredValue38);
                  int recoveredValue43 = (int)(recoveredValue36);
                  recoveredValue6 = recoveredValue39;
                  recoveredValue7 = recoveredValue40;
                  recoveredValue8 = recoveredValue41;
                  recoveredValue9 = recoveredValue42;
                  recoveredValue10 = recoveredValue43;
                  continue looprecoveredValue11;
               }
            }
         } else {
            if (recoveredValue9 <= 10) {
               int recoveredValue44 = (recoveredValue9 + 1);
               int recoveredValue45 = recoveredValue44;
               byte[] recoveredValue46 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
               int[] recoveredValue47 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
               int recoveredValue48 = recoveredValue47[recoveredValue7];
               int recoveredValue49 = (recoveredValue48 + recoveredValue45);
               byte recoveredValue50 = recoveredValue46[recoveredValue49];
               int recoveredValue51 = (recoveredValue50 & 255);
               byte[] recoveredValue52 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
               int[] recoveredValue53 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
               int recoveredValue54 = recoveredValue53[recoveredValue8];
               int recoveredValue55 = (recoveredValue54 + recoveredValue45);
               byte recoveredValue56 = recoveredValue52[recoveredValue55];
               int recoveredValue57 = (recoveredValue56 & 255);
               byte[] recoveredValue58 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
               int[] recoveredValue59 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
               int recoveredValue60 = (recoveredValue7 + recoveredValue8);
               int recoveredValue61 = (recoveredValue60 >>> 1);
               int recoveredValue62 = recoveredValue59[recoveredValue61];
               int recoveredValue63 = (recoveredValue62 + recoveredValue45);
               byte recoveredValue64 = recoveredValue58[recoveredValue63];
               int recoveredValue65 = (recoveredValue64 & 255);
               int recoveredValue66 = this.spr_u2593__u232B_((int)(recoveredValue51), (int)(recoveredValue57), (int)(recoveredValue65));
               int recoveredValue67 = recoveredValue66;
               int recoveredValue68 = recoveredValue7;
               int recoveredValue69 = recoveredValue7;
               int recoveredValue70 = recoveredValue8;
               int recoveredValue71 = recoveredValue8;
               int recoveredValue72 = (int)(recoveredValue69);
               int recoveredValue73 = (int)(recoveredValue71);
               int recoveredValue74 = (int)(recoveredValue68);
               int recoveredValue75 = (int)(recoveredValue70);
               int recoveredValue76 = (int)(recoveredValue69);
               looprecoveredValue77: while (true) {
                  if (recoveredValue76 > recoveredValue73) {
                     int recoveredValue78 = (int)(recoveredValue73);
                     int recoveredValue79 = (int)(recoveredValue75);
                     int recoveredValue80 = (int)(recoveredValue72);
                     looprecoveredValue81: while (true) {
                        if (recoveredValue80 > recoveredValue78) {
                           if (recoveredValue72 <= recoveredValue78) {
                              int[] recoveredValue82 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                              int recoveredValue83 = recoveredValue82[recoveredValue72];
                              int recoveredValue84 = recoveredValue83;
                              int[] recoveredValue85 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                              int[] recoveredValue86 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                              int recoveredValue87 = recoveredValue72 + (1);
                              int recoveredValue88 = recoveredValue86[recoveredValue78];
                              recoveredValue85[recoveredValue72] = recoveredValue88;
                              int[] recoveredValue89 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                              int recoveredValue90 = recoveredValue78 + (-1);
                              recoveredValue89[recoveredValue78] = recoveredValue84;
                              int recoveredValue91 = (int)(recoveredValue87);
                              int recoveredValue92 = (int)(recoveredValue90);
                              int recoveredValue93 = (int)(recoveredValue74);
                              int recoveredValue94 = (int)(recoveredValue79);
                              int recoveredValue95 = (int)(recoveredValue87);
                              recoveredValue72 = recoveredValue91;
                              recoveredValue73 = recoveredValue92;
                              recoveredValue74 = recoveredValue93;
                              recoveredValue75 = recoveredValue94;
                              recoveredValue76 = recoveredValue95;
                              continue looprecoveredValue77;
                           } else {
                              if (recoveredValue79 >= recoveredValue74) {
                                 int recoveredValue96 = (recoveredValue74 - recoveredValue7);
                                 int recoveredValue97 = (recoveredValue72 - recoveredValue74);
                                 int recoveredValue98 = java.lang.Math.min((int)(recoveredValue96), (int)(recoveredValue97));
                                 int recoveredValue99 = recoveredValue98;
                                 int recoveredValue100 = (recoveredValue72 - recoveredValue99);
                                 this.spr_u215A__u21C6_((int)(recoveredValue7), (int)(recoveredValue100), (int)(recoveredValue99));
                                 int recoveredValue101 = (recoveredValue8 - recoveredValue79);
                                 int recoveredValue102 = (recoveredValue79 - recoveredValue78);
                                 int recoveredValue103 = java.lang.Math.min((int)(recoveredValue101), (int)(recoveredValue102));
                                 int recoveredValue104 = recoveredValue103;
                                 int recoveredValue105 = (recoveredValue8 - recoveredValue104);
                                 int recoveredValue106 = (recoveredValue105 + 1);
                                 this.spr_u215A__u21C6_((int)(recoveredValue72), (int)(recoveredValue106), (int)(recoveredValue104));
                                 int recoveredValue107 = (recoveredValue72 - recoveredValue74);
                                 int recoveredValue108 = (recoveredValue7 + recoveredValue107);
                                 int recoveredValue109 = recoveredValue108;
                                 int recoveredValue110 = (recoveredValue79 - recoveredValue78);
                                 int recoveredValue111 = (recoveredValue8 - recoveredValue110);
                                 int recoveredValue112 = recoveredValue111;
                                 int recoveredValue113 = recoveredValue6 + (1);
                                 int recoveredValue114 = (recoveredValue109 - 1);
                                 com.spire.presentation.packages.sprsrg.spr_u250B__u232C_((java.util.Vector)(recoveredValue1), (int)(recoveredValue6), (int)(recoveredValue7), (int)(recoveredValue114), (int)(recoveredValue9));
                                 int recoveredValue115 = recoveredValue113 + (1);
                                 com.spire.presentation.packages.sprsrg.spr_u250B__u232C_((java.util.Vector)(recoveredValue1), (int)(recoveredValue113), (int)(recoveredValue109), (int)(recoveredValue112), (int)(recoveredValue45));
                                 int recoveredValue116 = (recoveredValue112 + 1);
                                 int recoveredValue117 = recoveredValue116;
                                 int recoveredValue118 = (int)(recoveredValue115);
                                 int recoveredValue119 = (int)(recoveredValue117);
                                 int recoveredValue120 = (int)(recoveredValue8);
                                 int recoveredValue121 = (int)(recoveredValue9);
                                 int recoveredValue122 = (int)(recoveredValue8);
                                 recoveredValue6 = recoveredValue118;
                                 recoveredValue7 = recoveredValue119;
                                 recoveredValue8 = recoveredValue120;
                                 recoveredValue9 = recoveredValue121;
                                 recoveredValue10 = recoveredValue122;
                                 continue looprecoveredValue11;
                              } else {
                                 int recoveredValue123 = recoveredValue45;
                                 int recoveredValue124 = (int)(recoveredValue6);
                                 int recoveredValue125 = (int)(recoveredValue7);
                                 int recoveredValue126 = (int)(recoveredValue8);
                                 int recoveredValue127 = (int)(recoveredValue123);
                                 int recoveredValue128 = (int)(recoveredValue8);
                                 recoveredValue6 = recoveredValue124;
                                 recoveredValue7 = recoveredValue125;
                                 recoveredValue8 = recoveredValue126;
                                 recoveredValue9 = recoveredValue127;
                                 recoveredValue10 = recoveredValue128;
                                 continue looprecoveredValue11;
                              }
                           }
                        } else {
                           int[] recoveredValue129 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                           int recoveredValue130 = recoveredValue129[recoveredValue78];
                           int recoveredValue131 = recoveredValue130;
                           byte[] recoveredValue132 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
                           int recoveredValue133 = (recoveredValue131 + recoveredValue45);
                           byte recoveredValue134 = recoveredValue132[recoveredValue133];
                           int recoveredValue135 = (recoveredValue134 & 255);
                           int recoveredValue136 = (recoveredValue135 - recoveredValue67);
                           int recoveredValue137 = recoveredValue136;
                           if (recoveredValue136 >= 0) {
                              int recoveredValue146;
                              joinrecoveredValue138: {
                        if (recoveredValue137 != 0) {
                                 recoveredValue146 = (int)(recoveredValue79);
                                 break joinrecoveredValue138;
                              } else {
                                 int[] recoveredValue140 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                 int[] recoveredValue141 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                 int recoveredValue142 = recoveredValue141[recoveredValue79];
                                 recoveredValue140[recoveredValue78] = recoveredValue142;
                                 int[] recoveredValue143 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                 int recoveredValue144 = recoveredValue79 + (-1);
                                 recoveredValue143[recoveredValue79] = recoveredValue131;
                                 recoveredValue146 = (int)(recoveredValue144);
                                 break joinrecoveredValue138;
                              }
                              }
                              int recoveredValue147 = recoveredValue78 + (-1);
                              int recoveredValue148 = (int)(recoveredValue147);
                              int recoveredValue149 = (int)(recoveredValue146);
                              int recoveredValue150 = (int)(recoveredValue72);
                              recoveredValue78 = recoveredValue148;
                              recoveredValue79 = recoveredValue149;
                              recoveredValue80 = recoveredValue150;
                              continue looprecoveredValue81;
                           } else {
                              if (recoveredValue72 <= recoveredValue78) {
                                 int[] recoveredValue151 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                 int recoveredValue152 = recoveredValue151[recoveredValue72];
                                 int recoveredValue153 = recoveredValue152;
                                 int[] recoveredValue154 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                 int[] recoveredValue155 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                 int recoveredValue156 = recoveredValue72 + (1);
                                 int recoveredValue157 = recoveredValue155[recoveredValue78];
                                 recoveredValue154[recoveredValue72] = recoveredValue157;
                                 int[] recoveredValue158 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                 int recoveredValue159 = recoveredValue78 + (-1);
                                 recoveredValue158[recoveredValue78] = recoveredValue153;
                                 int recoveredValue160 = (int)(recoveredValue156);
                                 int recoveredValue161 = (int)(recoveredValue159);
                                 int recoveredValue162 = (int)(recoveredValue74);
                                 int recoveredValue163 = (int)(recoveredValue79);
                                 int recoveredValue164 = (int)(recoveredValue156);
                                 recoveredValue72 = recoveredValue160;
                                 recoveredValue73 = recoveredValue161;
                                 recoveredValue74 = recoveredValue162;
                                 recoveredValue75 = recoveredValue163;
                                 recoveredValue76 = recoveredValue164;
                                 continue looprecoveredValue77;
                              } else {
                                 if (recoveredValue79 >= recoveredValue74) {
                                    int recoveredValue165 = (recoveredValue74 - recoveredValue7);
                                    int recoveredValue166 = (recoveredValue72 - recoveredValue74);
                                    int recoveredValue167 = java.lang.Math.min((int)(recoveredValue165), (int)(recoveredValue166));
                                    int recoveredValue168 = recoveredValue167;
                                    int recoveredValue169 = (recoveredValue72 - recoveredValue168);
                                    this.spr_u215A__u21C6_((int)(recoveredValue7), (int)(recoveredValue169), (int)(recoveredValue168));
                                    int recoveredValue170 = (recoveredValue8 - recoveredValue79);
                                    int recoveredValue171 = (recoveredValue79 - recoveredValue78);
                                    int recoveredValue172 = java.lang.Math.min((int)(recoveredValue170), (int)(recoveredValue171));
                                    int recoveredValue173 = recoveredValue172;
                                    int recoveredValue174 = (recoveredValue8 - recoveredValue173);
                                    int recoveredValue175 = (recoveredValue174 + 1);
                                    this.spr_u215A__u21C6_((int)(recoveredValue72), (int)(recoveredValue175), (int)(recoveredValue173));
                                    int recoveredValue176 = (recoveredValue72 - recoveredValue74);
                                    int recoveredValue177 = (recoveredValue7 + recoveredValue176);
                                    int recoveredValue178 = recoveredValue177;
                                    int recoveredValue179 = (recoveredValue79 - recoveredValue78);
                                    int recoveredValue180 = (recoveredValue8 - recoveredValue179);
                                    int recoveredValue181 = recoveredValue180;
                                    int recoveredValue182 = recoveredValue6 + (1);
                                    int recoveredValue183 = (recoveredValue178 - 1);
                                    com.spire.presentation.packages.sprsrg.spr_u250B__u232C_((java.util.Vector)(recoveredValue1), (int)(recoveredValue6), (int)(recoveredValue7), (int)(recoveredValue183), (int)(recoveredValue9));
                                    int recoveredValue184 = recoveredValue182 + (1);
                                    com.spire.presentation.packages.sprsrg.spr_u250B__u232C_((java.util.Vector)(recoveredValue1), (int)(recoveredValue182), (int)(recoveredValue178), (int)(recoveredValue181), (int)(recoveredValue45));
                                    int recoveredValue185 = (recoveredValue181 + 1);
                                    int recoveredValue186 = recoveredValue185;
                                    int recoveredValue187 = (int)(recoveredValue184);
                                    int recoveredValue188 = (int)(recoveredValue186);
                                    int recoveredValue189 = (int)(recoveredValue8);
                                    int recoveredValue190 = (int)(recoveredValue9);
                                    int recoveredValue191 = (int)(recoveredValue8);
                                    recoveredValue6 = recoveredValue187;
                                    recoveredValue7 = recoveredValue188;
                                    recoveredValue8 = recoveredValue189;
                                    recoveredValue9 = recoveredValue190;
                                    recoveredValue10 = recoveredValue191;
                                    continue looprecoveredValue11;
                                 } else {
                                    int recoveredValue192 = recoveredValue45;
                                    int recoveredValue193 = (int)(recoveredValue6);
                                    int recoveredValue194 = (int)(recoveredValue7);
                                    int recoveredValue195 = (int)(recoveredValue8);
                                    int recoveredValue196 = (int)(recoveredValue192);
                                    int recoveredValue197 = (int)(recoveredValue8);
                                    recoveredValue6 = recoveredValue193;
                                    recoveredValue7 = recoveredValue194;
                                    recoveredValue8 = recoveredValue195;
                                    recoveredValue9 = recoveredValue196;
                                    recoveredValue10 = recoveredValue197;
                                    continue looprecoveredValue11;
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     int[] recoveredValue198 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                     int recoveredValue199 = recoveredValue198[recoveredValue72];
                     int recoveredValue200 = recoveredValue199;
                     byte[] recoveredValue201 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
                     int recoveredValue202 = (recoveredValue200 + recoveredValue45);
                     byte recoveredValue203 = recoveredValue201[recoveredValue202];
                     int recoveredValue204 = (recoveredValue203 & 255);
                     int recoveredValue205 = (recoveredValue204 - recoveredValue67);
                     int recoveredValue206 = recoveredValue205;
                     if (recoveredValue205 <= 0) {
                        int recoveredValue215;
                        joinrecoveredValue207: {
                  if (recoveredValue206 != 0) {
                           recoveredValue215 = (int)(recoveredValue74);
                           break joinrecoveredValue207;
                        } else {
                           int[] recoveredValue209 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                           int[] recoveredValue210 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                           int recoveredValue211 = recoveredValue210[recoveredValue74];
                           recoveredValue209[recoveredValue72] = recoveredValue211;
                           int[] recoveredValue212 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                           int recoveredValue213 = recoveredValue74 + (1);
                           recoveredValue212[recoveredValue74] = recoveredValue200;
                           recoveredValue215 = (int)(recoveredValue213);
                           break joinrecoveredValue207;
                        }
                        }
                        int recoveredValue216 = recoveredValue72 + (1);
                        int recoveredValue217 = (int)(recoveredValue216);
                        int recoveredValue218 = (int)(recoveredValue73);
                        int recoveredValue219 = (int)(recoveredValue215);
                        int recoveredValue220 = (int)(recoveredValue75);
                        int recoveredValue221 = (int)(recoveredValue216);
                        recoveredValue72 = recoveredValue217;
                        recoveredValue73 = recoveredValue218;
                        recoveredValue74 = recoveredValue219;
                        recoveredValue75 = recoveredValue220;
                        recoveredValue76 = recoveredValue221;
                        continue looprecoveredValue77;
                     } else {
                        int recoveredValue222 = (int)(recoveredValue73);
                        int recoveredValue223 = (int)(recoveredValue75);
                        int recoveredValue224 = (int)(recoveredValue72);
                        looprecoveredValue225: while (true) {
                           if (recoveredValue224 > recoveredValue222) {
                              if (recoveredValue72 <= recoveredValue222) {
                                 int[] recoveredValue226 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                 int recoveredValue227 = recoveredValue226[recoveredValue72];
                                 int recoveredValue228 = recoveredValue227;
                                 int[] recoveredValue229 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                 int[] recoveredValue230 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                 int recoveredValue231 = recoveredValue72 + (1);
                                 int recoveredValue232 = recoveredValue230[recoveredValue222];
                                 recoveredValue229[recoveredValue72] = recoveredValue232;
                                 int[] recoveredValue233 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                 int recoveredValue234 = recoveredValue222 + (-1);
                                 recoveredValue233[recoveredValue222] = recoveredValue228;
                                 int recoveredValue235 = (int)(recoveredValue231);
                                 int recoveredValue236 = (int)(recoveredValue234);
                                 int recoveredValue237 = (int)(recoveredValue74);
                                 int recoveredValue238 = (int)(recoveredValue223);
                                 int recoveredValue239 = (int)(recoveredValue231);
                                 recoveredValue72 = recoveredValue235;
                                 recoveredValue73 = recoveredValue236;
                                 recoveredValue74 = recoveredValue237;
                                 recoveredValue75 = recoveredValue238;
                                 recoveredValue76 = recoveredValue239;
                                 continue looprecoveredValue77;
                              } else {
                                 if (recoveredValue223 >= recoveredValue74) {
                                    int recoveredValue240 = (recoveredValue74 - recoveredValue7);
                                    int recoveredValue241 = (recoveredValue72 - recoveredValue74);
                                    int recoveredValue242 = java.lang.Math.min((int)(recoveredValue240), (int)(recoveredValue241));
                                    int recoveredValue243 = recoveredValue242;
                                    int recoveredValue244 = (recoveredValue72 - recoveredValue243);
                                    this.spr_u215A__u21C6_((int)(recoveredValue7), (int)(recoveredValue244), (int)(recoveredValue243));
                                    int recoveredValue245 = (recoveredValue8 - recoveredValue223);
                                    int recoveredValue246 = (recoveredValue223 - recoveredValue222);
                                    int recoveredValue247 = java.lang.Math.min((int)(recoveredValue245), (int)(recoveredValue246));
                                    int recoveredValue248 = recoveredValue247;
                                    int recoveredValue249 = (recoveredValue8 - recoveredValue248);
                                    int recoveredValue250 = (recoveredValue249 + 1);
                                    this.spr_u215A__u21C6_((int)(recoveredValue72), (int)(recoveredValue250), (int)(recoveredValue248));
                                    int recoveredValue251 = (recoveredValue72 - recoveredValue74);
                                    int recoveredValue252 = (recoveredValue7 + recoveredValue251);
                                    int recoveredValue253 = recoveredValue252;
                                    int recoveredValue254 = (recoveredValue223 - recoveredValue222);
                                    int recoveredValue255 = (recoveredValue8 - recoveredValue254);
                                    int recoveredValue256 = recoveredValue255;
                                    int recoveredValue257 = recoveredValue6 + (1);
                                    int recoveredValue258 = (recoveredValue253 - 1);
                                    com.spire.presentation.packages.sprsrg.spr_u250B__u232C_((java.util.Vector)(recoveredValue1), (int)(recoveredValue6), (int)(recoveredValue7), (int)(recoveredValue258), (int)(recoveredValue9));
                                    int recoveredValue259 = recoveredValue257 + (1);
                                    com.spire.presentation.packages.sprsrg.spr_u250B__u232C_((java.util.Vector)(recoveredValue1), (int)(recoveredValue257), (int)(recoveredValue253), (int)(recoveredValue256), (int)(recoveredValue45));
                                    int recoveredValue260 = (recoveredValue256 + 1);
                                    int recoveredValue261 = recoveredValue260;
                                    int recoveredValue262 = (int)(recoveredValue259);
                                    int recoveredValue263 = (int)(recoveredValue261);
                                    int recoveredValue264 = (int)(recoveredValue8);
                                    int recoveredValue265 = (int)(recoveredValue9);
                                    int recoveredValue266 = (int)(recoveredValue8);
                                    recoveredValue6 = recoveredValue262;
                                    recoveredValue7 = recoveredValue263;
                                    recoveredValue8 = recoveredValue264;
                                    recoveredValue9 = recoveredValue265;
                                    recoveredValue10 = recoveredValue266;
                                    continue looprecoveredValue11;
                                 } else {
                                    int recoveredValue267 = recoveredValue45;
                                    int recoveredValue268 = (int)(recoveredValue6);
                                    int recoveredValue269 = (int)(recoveredValue7);
                                    int recoveredValue270 = (int)(recoveredValue8);
                                    int recoveredValue271 = (int)(recoveredValue267);
                                    int recoveredValue272 = (int)(recoveredValue8);
                                    recoveredValue6 = recoveredValue268;
                                    recoveredValue7 = recoveredValue269;
                                    recoveredValue8 = recoveredValue270;
                                    recoveredValue9 = recoveredValue271;
                                    recoveredValue10 = recoveredValue272;
                                    continue looprecoveredValue11;
                                 }
                              }
                           } else {
                              int[] recoveredValue273 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                              int recoveredValue274 = recoveredValue273[recoveredValue222];
                              int recoveredValue275 = recoveredValue274;
                              byte[] recoveredValue276 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
                              int recoveredValue277 = (recoveredValue275 + recoveredValue45);
                              byte recoveredValue278 = recoveredValue276[recoveredValue277];
                              int recoveredValue279 = (recoveredValue278 & 255);
                              int recoveredValue280 = (recoveredValue279 - recoveredValue67);
                              int recoveredValue281 = recoveredValue280;
                              if (recoveredValue280 >= 0) {
                                 int recoveredValue290;
                                 joinrecoveredValue282: {
                           if (recoveredValue281 != 0) {
                                    recoveredValue290 = (int)(recoveredValue223);
                                    break joinrecoveredValue282;
                                 } else {
                                    int[] recoveredValue284 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                    int[] recoveredValue285 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                    int recoveredValue286 = recoveredValue285[recoveredValue223];
                                    recoveredValue284[recoveredValue222] = recoveredValue286;
                                    int[] recoveredValue287 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                    int recoveredValue288 = recoveredValue223 + (-1);
                                    recoveredValue287[recoveredValue223] = recoveredValue275;
                                    recoveredValue290 = (int)(recoveredValue288);
                                    break joinrecoveredValue282;
                                 }
                                 }
                                 int recoveredValue291 = recoveredValue222 + (-1);
                                 int recoveredValue292 = (int)(recoveredValue291);
                                 int recoveredValue293 = (int)(recoveredValue290);
                                 int recoveredValue294 = (int)(recoveredValue72);
                                 recoveredValue222 = recoveredValue292;
                                 recoveredValue223 = recoveredValue293;
                                 recoveredValue224 = recoveredValue294;
                                 continue looprecoveredValue225;
                              } else {
                                 if (recoveredValue72 <= recoveredValue222) {
                                    int[] recoveredValue295 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                    int recoveredValue296 = recoveredValue295[recoveredValue72];
                                    int recoveredValue297 = recoveredValue296;
                                    int[] recoveredValue298 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                    int[] recoveredValue299 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                    int recoveredValue300 = recoveredValue72 + (1);
                                    int recoveredValue301 = recoveredValue299[recoveredValue222];
                                    recoveredValue298[recoveredValue72] = recoveredValue301;
                                    int[] recoveredValue302 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                    int recoveredValue303 = recoveredValue222 + (-1);
                                    recoveredValue302[recoveredValue222] = recoveredValue297;
                                    int recoveredValue304 = (int)(recoveredValue300);
                                    int recoveredValue305 = (int)(recoveredValue303);
                                    int recoveredValue306 = (int)(recoveredValue74);
                                    int recoveredValue307 = (int)(recoveredValue223);
                                    int recoveredValue308 = (int)(recoveredValue300);
                                    recoveredValue72 = recoveredValue304;
                                    recoveredValue73 = recoveredValue305;
                                    recoveredValue74 = recoveredValue306;
                                    recoveredValue75 = recoveredValue307;
                                    recoveredValue76 = recoveredValue308;
                                    continue looprecoveredValue77;
                                 } else {
                                    if (recoveredValue223 >= recoveredValue74) {
                                       int recoveredValue309 = (recoveredValue74 - recoveredValue7);
                                       int recoveredValue310 = (recoveredValue72 - recoveredValue74);
                                       int recoveredValue311 = java.lang.Math.min((int)(recoveredValue309), (int)(recoveredValue310));
                                       int recoveredValue312 = recoveredValue311;
                                       int recoveredValue313 = (recoveredValue72 - recoveredValue312);
                                       this.spr_u215A__u21C6_((int)(recoveredValue7), (int)(recoveredValue313), (int)(recoveredValue312));
                                       int recoveredValue314 = (recoveredValue8 - recoveredValue223);
                                       int recoveredValue315 = (recoveredValue223 - recoveredValue222);
                                       int recoveredValue316 = java.lang.Math.min((int)(recoveredValue314), (int)(recoveredValue315));
                                       int recoveredValue317 = recoveredValue316;
                                       int recoveredValue318 = (recoveredValue8 - recoveredValue317);
                                       int recoveredValue319 = (recoveredValue318 + 1);
                                       this.spr_u215A__u21C6_((int)(recoveredValue72), (int)(recoveredValue319), (int)(recoveredValue317));
                                       int recoveredValue320 = (recoveredValue72 - recoveredValue74);
                                       int recoveredValue321 = (recoveredValue7 + recoveredValue320);
                                       int recoveredValue322 = recoveredValue321;
                                       int recoveredValue323 = (recoveredValue223 - recoveredValue222);
                                       int recoveredValue324 = (recoveredValue8 - recoveredValue323);
                                       int recoveredValue325 = recoveredValue324;
                                       int recoveredValue326 = recoveredValue6 + (1);
                                       int recoveredValue327 = (recoveredValue322 - 1);
                                       com.spire.presentation.packages.sprsrg.spr_u250B__u232C_((java.util.Vector)(recoveredValue1), (int)(recoveredValue6), (int)(recoveredValue7), (int)(recoveredValue327), (int)(recoveredValue9));
                                       int recoveredValue328 = recoveredValue326 + (1);
                                       com.spire.presentation.packages.sprsrg.spr_u250B__u232C_((java.util.Vector)(recoveredValue1), (int)(recoveredValue326), (int)(recoveredValue322), (int)(recoveredValue325), (int)(recoveredValue45));
                                       int recoveredValue329 = (recoveredValue325 + 1);
                                       int recoveredValue330 = recoveredValue329;
                                       int recoveredValue331 = (int)(recoveredValue328);
                                       int recoveredValue332 = (int)(recoveredValue330);
                                       int recoveredValue333 = (int)(recoveredValue8);
                                       int recoveredValue334 = (int)(recoveredValue9);
                                       int recoveredValue335 = (int)(recoveredValue8);
                                       recoveredValue6 = recoveredValue331;
                                       recoveredValue7 = recoveredValue332;
                                       recoveredValue8 = recoveredValue333;
                                       recoveredValue9 = recoveredValue334;
                                       recoveredValue10 = recoveredValue335;
                                       continue looprecoveredValue11;
                                    } else {
                                       int recoveredValue336 = recoveredValue45;
                                       int recoveredValue337 = (int)(recoveredValue6);
                                       int recoveredValue338 = (int)(recoveredValue7);
                                       int recoveredValue339 = (int)(recoveredValue8);
                                       int recoveredValue340 = (int)(recoveredValue336);
                                       int recoveredValue341 = (int)(recoveredValue8);
                                       recoveredValue6 = recoveredValue337;
                                       recoveredValue7 = recoveredValue338;
                                       recoveredValue8 = recoveredValue339;
                                       recoveredValue9 = recoveredValue340;
                                       recoveredValue10 = recoveredValue341;
                                       continue looprecoveredValue11;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               this.spr_u2476__u222B_((int)(recoveredValue7), (int)(recoveredValue8), (int)(recoveredValue9));
               if (recoveredValue6 < 1) {
                  return;
               } else {
                  int recoveredValue342 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2328_;
                  int recoveredValue343 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222C_;
                  if (recoveredValue342 <= recoveredValue343) {
                     int recoveredValue344 = recoveredValue6 + (-1);
                     java.lang.Object recoveredValue345 = ((java.util.Vector)(recoveredValue1)).elementAt((int)(recoveredValue344));
                     com.spire.presentation.packages.sprhxm recoveredValue346 = (com.spire.presentation.packages.sprhxm)((java.lang.Object)(recoveredValue345));
                     int recoveredValue347 = ((com.spire.presentation.packages.sprhxm)(recoveredValue346)).spr_u203C_;
                     int recoveredValue348 = recoveredValue347;
                     int recoveredValue349 = ((com.spire.presentation.packages.sprhxm)(recoveredValue346)).spr_u2031_;
                     int recoveredValue350 = recoveredValue349;
                     int recoveredValue351 = ((com.spire.presentation.packages.sprhxm)(recoveredValue346)).spr_u201D_;
                     int recoveredValue352 = recoveredValue351;
                     int recoveredValue353 = (int)(recoveredValue344);
                     int recoveredValue354 = (int)(recoveredValue348);
                     int recoveredValue355 = (int)(recoveredValue350);
                     int recoveredValue356 = (int)(recoveredValue352);
                     int recoveredValue357 = (int)(recoveredValue350);
                     recoveredValue6 = recoveredValue353;
                     recoveredValue7 = recoveredValue354;
                     recoveredValue8 = recoveredValue355;
                     recoveredValue9 = recoveredValue356;
                     recoveredValue10 = recoveredValue357;
                     continue looprecoveredValue11;
                  } else {
                     boolean recoveredValue358 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224B_;
                     if (!((recoveredValue358 ? 1 : 0) == 0)) {
                        return;
                     }
                     int recoveredValue359 = recoveredValue6 + (-1);
                     java.lang.Object recoveredValue360 = ((java.util.Vector)(recoveredValue1)).elementAt((int)(recoveredValue359));
                     com.spire.presentation.packages.sprhxm recoveredValue361 = (com.spire.presentation.packages.sprhxm)((java.lang.Object)(recoveredValue360));
                     int recoveredValue362 = ((com.spire.presentation.packages.sprhxm)(recoveredValue361)).spr_u203C_;
                     int recoveredValue363 = recoveredValue362;
                     int recoveredValue364 = ((com.spire.presentation.packages.sprhxm)(recoveredValue361)).spr_u2031_;
                     int recoveredValue365 = recoveredValue364;
                     int recoveredValue366 = ((com.spire.presentation.packages.sprhxm)(recoveredValue361)).spr_u201D_;
                     int recoveredValue367 = recoveredValue366;
                     int recoveredValue368 = (int)(recoveredValue359);
                     int recoveredValue369 = (int)(recoveredValue363);
                     int recoveredValue370 = (int)(recoveredValue365);
                     int recoveredValue371 = (int)(recoveredValue367);
                     int recoveredValue372 = (int)(recoveredValue365);
                     recoveredValue6 = recoveredValue368;
                     recoveredValue7 = recoveredValue369;
                     recoveredValue8 = recoveredValue370;
                     recoveredValue9 = recoveredValue371;
                     recoveredValue10 = recoveredValue372;
                     continue looprecoveredValue11;
                  }
               }
            }
         }
      }
   }

   private void spr_u2476__u222B_(int arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg1 - arg0);
      int recoveredValue1 = (recoveredValue0 + 1);
      int recoveredValue2 = recoveredValue1;
      if (!(recoveredValue1 >= 2)) {
         return;
      }
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      looprecoveredValue5: while (true) {
         int[] recoveredValue6 = com.spire.presentation.packages.sprsrg.spr_u233A_;
         int recoveredValue7 = recoveredValue6[recoveredValue4];
         if (recoveredValue7 >= recoveredValue2) {
            int recoveredValue8 = recoveredValue4 + (-1);
            int recoveredValue9 = (int)(recoveredValue8);
            int recoveredValue10 = (int)(recoveredValue8);
            looprecoveredValue11: while (true) {
               if (recoveredValue10 < 0) {
                  return;
               } else {
                  int[] recoveredValue12 = com.spire.presentation.packages.sprsrg.spr_u233A_;
                  int recoveredValue13 = recoveredValue12[recoveredValue9];
                  int recoveredValue14 = recoveredValue13;
                  int recoveredValue15 = (arg0 + recoveredValue14);
                  int recoveredValue16 = recoveredValue15;
                  int recoveredValue17 = (int)(recoveredValue16);
                  looprecoveredValue18: while (true) {
                     if (recoveredValue17 <= arg1) {
                        int[] recoveredValue19 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                        int recoveredValue20 = recoveredValue19[recoveredValue17];
                        int recoveredValue21 = recoveredValue20;
                        int recoveredValue22 = recoveredValue17;
                        int recoveredValue23 = (int)(recoveredValue22);
                        looprecoveredValue24: while (true) {
                           int[] recoveredValue25 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                           int recoveredValue26 = (recoveredValue23 - recoveredValue14);
                           int recoveredValue27 = recoveredValue25[recoveredValue26];
                           int recoveredValue28 = (recoveredValue27 + arg2);
                           int recoveredValue29 = (recoveredValue21 + arg2);
                           boolean recoveredValue30 = this.spr_u2536__u222B_((int)(recoveredValue28), (int)(recoveredValue29));
                           if ((recoveredValue30 ? 1 : 0) == 0) {
                              int[] recoveredValue31 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                              int recoveredValue32 = recoveredValue17 + (1);
                              recoveredValue31[recoveredValue23] = recoveredValue21;
                              if (recoveredValue32 <= arg1) {
                                 int[] recoveredValue33 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                 int recoveredValue34 = recoveredValue33[recoveredValue32];
                                 int recoveredValue35 = recoveredValue34;
                                 int recoveredValue36 = recoveredValue32;
                                 int recoveredValue37 = (int)(recoveredValue36);
                                 looprecoveredValue38: while (true) {
                                    int[] recoveredValue39 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                    int recoveredValue40 = (recoveredValue37 - recoveredValue14);
                                    int recoveredValue41 = recoveredValue39[recoveredValue40];
                                    int recoveredValue42 = (recoveredValue41 + arg2);
                                    int recoveredValue43 = (recoveredValue35 + arg2);
                                    boolean recoveredValue44 = this.spr_u2536__u222B_((int)(recoveredValue42), (int)(recoveredValue43));
                                    if ((recoveredValue44 ? 1 : 0) == 0) {
                                       int[] recoveredValue45 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                       int recoveredValue46 = recoveredValue32 + (1);
                                       recoveredValue45[recoveredValue37] = recoveredValue35;
                                       if (recoveredValue46 <= arg1) {
                                          int[] recoveredValue47 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                          int recoveredValue48 = recoveredValue47[recoveredValue46];
                                          int recoveredValue49 = recoveredValue48;
                                          int recoveredValue50 = recoveredValue46;
                                          int recoveredValue51 = (int)(recoveredValue50);
                                          looprecoveredValue52: while (true) {
                                             int[] recoveredValue53 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                             int recoveredValue54 = (recoveredValue51 - recoveredValue14);
                                             int recoveredValue55 = recoveredValue53[recoveredValue54];
                                             int recoveredValue56 = (recoveredValue55 + arg2);
                                             int recoveredValue57 = (recoveredValue49 + arg2);
                                             boolean recoveredValue58 = this.spr_u2536__u222B_((int)(recoveredValue56), (int)(recoveredValue57));
                                             if ((recoveredValue58 ? 1 : 0) == 0) {
                                                int[] recoveredValue59 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                int recoveredValue60 = recoveredValue46 + (1);
                                                recoveredValue59[recoveredValue51] = recoveredValue49;
                                                int recoveredValue61 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2328_;
                                                int recoveredValue62 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222C_;
                                                if (recoveredValue61 <= recoveredValue62) {
                                                   int recoveredValue63 = (int)(recoveredValue60);
                                                   recoveredValue17 = recoveredValue63;
                                                   continue looprecoveredValue18;
                                                } else {
                                                   boolean recoveredValue64 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224B_;
                                                   if ((recoveredValue64 ? 1 : 0) == 0) {
                                                      int recoveredValue65 = (int)(recoveredValue60);
                                                      recoveredValue17 = recoveredValue65;
                                                      continue looprecoveredValue18;
                                                   } else {
                                                      return;
                                                   }
                                                }
                                             } else {
                                                int[] recoveredValue66 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                int[] recoveredValue67 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                int recoveredValue68 = (recoveredValue51 - recoveredValue14);
                                                int recoveredValue69 = recoveredValue67[recoveredValue68];
                                                recoveredValue66[recoveredValue51] = recoveredValue69;
                                                int recoveredValue70 = (recoveredValue51 - recoveredValue14);
                                                int recoveredValue71 = recoveredValue70;
                                                int recoveredValue72 = (arg0 + recoveredValue14);
                                                int recoveredValue73 = (recoveredValue72 - 1);
                                                if (recoveredValue70 > recoveredValue73) {
                                                   int recoveredValue74 = (int)(recoveredValue71);
                                                   recoveredValue51 = recoveredValue74;
                                                   continue looprecoveredValue52;
                                                } else {
                                                   int[] recoveredValue75 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                   int recoveredValue76 = recoveredValue46 + (1);
                                                   recoveredValue75[recoveredValue71] = recoveredValue49;
                                                   int recoveredValue77 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2328_;
                                                   int recoveredValue78 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222C_;
                                                   if (recoveredValue77 <= recoveredValue78) {
                                                      int recoveredValue79 = (int)(recoveredValue76);
                                                      recoveredValue17 = recoveredValue79;
                                                      continue looprecoveredValue18;
                                                   } else {
                                                      boolean recoveredValue80 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224B_;
                                                      if ((recoveredValue80 ? 1 : 0) == 0) {
                                                         int recoveredValue81 = (int)(recoveredValue76);
                                                         recoveredValue17 = recoveredValue81;
                                                         continue looprecoveredValue18;
                                                      } else {
                                                         return;
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          int recoveredValue82 = recoveredValue9 + (-1);
                                          int recoveredValue83 = (int)(recoveredValue82);
                                          int recoveredValue84 = (int)(recoveredValue82);
                                          recoveredValue9 = recoveredValue83;
                                          recoveredValue10 = recoveredValue84;
                                          continue looprecoveredValue11;
                                       }
                                    } else {
                                       int[] recoveredValue85 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                       int[] recoveredValue86 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                       int recoveredValue87 = (recoveredValue37 - recoveredValue14);
                                       int recoveredValue88 = recoveredValue86[recoveredValue87];
                                       recoveredValue85[recoveredValue37] = recoveredValue88;
                                       int recoveredValue89 = (recoveredValue37 - recoveredValue14);
                                       int recoveredValue90 = recoveredValue89;
                                       int recoveredValue91 = (arg0 + recoveredValue14);
                                       int recoveredValue92 = (recoveredValue91 - 1);
                                       if (recoveredValue89 > recoveredValue92) {
                                          int recoveredValue93 = (int)(recoveredValue90);
                                          recoveredValue37 = recoveredValue93;
                                          continue looprecoveredValue38;
                                       } else {
                                          int[] recoveredValue94 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                          int recoveredValue95 = recoveredValue32 + (1);
                                          recoveredValue94[recoveredValue90] = recoveredValue35;
                                          if (recoveredValue95 <= arg1) {
                                             int[] recoveredValue96 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                             int recoveredValue97 = recoveredValue96[recoveredValue95];
                                             int recoveredValue98 = recoveredValue97;
                                             int recoveredValue99 = recoveredValue95;
                                             int recoveredValue100 = (int)(recoveredValue99);
                                             looprecoveredValue101: while (true) {
                                                int[] recoveredValue102 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                int recoveredValue103 = (recoveredValue100 - recoveredValue14);
                                                int recoveredValue104 = recoveredValue102[recoveredValue103];
                                                int recoveredValue105 = (recoveredValue104 + arg2);
                                                int recoveredValue106 = (recoveredValue98 + arg2);
                                                boolean recoveredValue107 = this.spr_u2536__u222B_((int)(recoveredValue105), (int)(recoveredValue106));
                                                if ((recoveredValue107 ? 1 : 0) == 0) {
                                                   int[] recoveredValue108 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                   int recoveredValue109 = recoveredValue95 + (1);
                                                   recoveredValue108[recoveredValue100] = recoveredValue98;
                                                   int recoveredValue110 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2328_;
                                                   int recoveredValue111 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222C_;
                                                   if (recoveredValue110 <= recoveredValue111) {
                                                      int recoveredValue112 = (int)(recoveredValue109);
                                                      recoveredValue17 = recoveredValue112;
                                                      continue looprecoveredValue18;
                                                   } else {
                                                      boolean recoveredValue113 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224B_;
                                                      if ((recoveredValue113 ? 1 : 0) == 0) {
                                                         int recoveredValue114 = (int)(recoveredValue109);
                                                         recoveredValue17 = recoveredValue114;
                                                         continue looprecoveredValue18;
                                                      } else {
                                                         return;
                                                      }
                                                   }
                                                } else {
                                                   int[] recoveredValue115 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                   int[] recoveredValue116 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                   int recoveredValue117 = (recoveredValue100 - recoveredValue14);
                                                   int recoveredValue118 = recoveredValue116[recoveredValue117];
                                                   recoveredValue115[recoveredValue100] = recoveredValue118;
                                                   int recoveredValue119 = (recoveredValue100 - recoveredValue14);
                                                   int recoveredValue120 = recoveredValue119;
                                                   int recoveredValue121 = (arg0 + recoveredValue14);
                                                   int recoveredValue122 = (recoveredValue121 - 1);
                                                   if (recoveredValue119 > recoveredValue122) {
                                                      int recoveredValue123 = (int)(recoveredValue120);
                                                      recoveredValue100 = recoveredValue123;
                                                      continue looprecoveredValue101;
                                                   } else {
                                                      int[] recoveredValue124 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                      int recoveredValue125 = recoveredValue95 + (1);
                                                      recoveredValue124[recoveredValue120] = recoveredValue98;
                                                      int recoveredValue126 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2328_;
                                                      int recoveredValue127 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222C_;
                                                      if (recoveredValue126 <= recoveredValue127) {
                                                         int recoveredValue128 = (int)(recoveredValue125);
                                                         recoveredValue17 = recoveredValue128;
                                                         continue looprecoveredValue18;
                                                      } else {
                                                         boolean recoveredValue129 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224B_;
                                                         if ((recoveredValue129 ? 1 : 0) == 0) {
                                                            int recoveredValue130 = (int)(recoveredValue125);
                                                            recoveredValue17 = recoveredValue130;
                                                            continue looprecoveredValue18;
                                                         } else {
                                                            return;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          } else {
                                             int recoveredValue131 = recoveredValue9 + (-1);
                                             int recoveredValue132 = (int)(recoveredValue131);
                                             int recoveredValue133 = (int)(recoveredValue131);
                                             recoveredValue9 = recoveredValue132;
                                             recoveredValue10 = recoveredValue133;
                                             continue looprecoveredValue11;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue134 = recoveredValue9 + (-1);
                                 int recoveredValue135 = (int)(recoveredValue134);
                                 int recoveredValue136 = (int)(recoveredValue134);
                                 recoveredValue9 = recoveredValue135;
                                 recoveredValue10 = recoveredValue136;
                                 continue looprecoveredValue11;
                              }
                           } else {
                              int[] recoveredValue137 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                              int[] recoveredValue138 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                              int recoveredValue139 = (recoveredValue23 - recoveredValue14);
                              int recoveredValue140 = recoveredValue138[recoveredValue139];
                              recoveredValue137[recoveredValue23] = recoveredValue140;
                              int recoveredValue141 = (recoveredValue23 - recoveredValue14);
                              int recoveredValue142 = recoveredValue141;
                              int recoveredValue143 = (arg0 + recoveredValue14);
                              int recoveredValue144 = (recoveredValue143 - 1);
                              if (recoveredValue141 > recoveredValue144) {
                                 int recoveredValue145 = (int)(recoveredValue142);
                                 recoveredValue23 = recoveredValue145;
                                 continue looprecoveredValue24;
                              } else {
                                 int[] recoveredValue146 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                 int recoveredValue147 = recoveredValue17 + (1);
                                 recoveredValue146[recoveredValue142] = recoveredValue21;
                                 if (recoveredValue147 <= arg1) {
                                    int[] recoveredValue148 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                    int recoveredValue149 = recoveredValue148[recoveredValue147];
                                    int recoveredValue150 = recoveredValue149;
                                    int recoveredValue151 = recoveredValue147;
                                    int recoveredValue152 = (int)(recoveredValue151);
                                    looprecoveredValue153: while (true) {
                                       int[] recoveredValue154 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                       int recoveredValue155 = (recoveredValue152 - recoveredValue14);
                                       int recoveredValue156 = recoveredValue154[recoveredValue155];
                                       int recoveredValue157 = (recoveredValue156 + arg2);
                                       int recoveredValue158 = (recoveredValue150 + arg2);
                                       boolean recoveredValue159 = this.spr_u2536__u222B_((int)(recoveredValue157), (int)(recoveredValue158));
                                       if ((recoveredValue159 ? 1 : 0) == 0) {
                                          int[] recoveredValue160 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                          int recoveredValue161 = recoveredValue147 + (1);
                                          recoveredValue160[recoveredValue152] = recoveredValue150;
                                          if (recoveredValue161 <= arg1) {
                                             int[] recoveredValue162 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                             int recoveredValue163 = recoveredValue162[recoveredValue161];
                                             int recoveredValue164 = recoveredValue163;
                                             int recoveredValue165 = recoveredValue161;
                                             int recoveredValue166 = (int)(recoveredValue165);
                                             looprecoveredValue167: while (true) {
                                                int[] recoveredValue168 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                int recoveredValue169 = (recoveredValue166 - recoveredValue14);
                                                int recoveredValue170 = recoveredValue168[recoveredValue169];
                                                int recoveredValue171 = (recoveredValue170 + arg2);
                                                int recoveredValue172 = (recoveredValue164 + arg2);
                                                boolean recoveredValue173 = this.spr_u2536__u222B_((int)(recoveredValue171), (int)(recoveredValue172));
                                                if ((recoveredValue173 ? 1 : 0) == 0) {
                                                   int[] recoveredValue174 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                   int recoveredValue175 = recoveredValue161 + (1);
                                                   recoveredValue174[recoveredValue166] = recoveredValue164;
                                                   int recoveredValue176 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2328_;
                                                   int recoveredValue177 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222C_;
                                                   if (recoveredValue176 <= recoveredValue177) {
                                                      int recoveredValue178 = (int)(recoveredValue175);
                                                      recoveredValue17 = recoveredValue178;
                                                      continue looprecoveredValue18;
                                                   } else {
                                                      boolean recoveredValue179 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224B_;
                                                      if ((recoveredValue179 ? 1 : 0) == 0) {
                                                         int recoveredValue180 = (int)(recoveredValue175);
                                                         recoveredValue17 = recoveredValue180;
                                                         continue looprecoveredValue18;
                                                      } else {
                                                         return;
                                                      }
                                                   }
                                                } else {
                                                   int[] recoveredValue181 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                   int[] recoveredValue182 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                   int recoveredValue183 = (recoveredValue166 - recoveredValue14);
                                                   int recoveredValue184 = recoveredValue182[recoveredValue183];
                                                   recoveredValue181[recoveredValue166] = recoveredValue184;
                                                   int recoveredValue185 = (recoveredValue166 - recoveredValue14);
                                                   int recoveredValue186 = recoveredValue185;
                                                   int recoveredValue187 = (arg0 + recoveredValue14);
                                                   int recoveredValue188 = (recoveredValue187 - 1);
                                                   if (recoveredValue185 > recoveredValue188) {
                                                      int recoveredValue189 = (int)(recoveredValue186);
                                                      recoveredValue166 = recoveredValue189;
                                                      continue looprecoveredValue167;
                                                   } else {
                                                      int[] recoveredValue190 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                      int recoveredValue191 = recoveredValue161 + (1);
                                                      recoveredValue190[recoveredValue186] = recoveredValue164;
                                                      int recoveredValue192 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2328_;
                                                      int recoveredValue193 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222C_;
                                                      if (recoveredValue192 <= recoveredValue193) {
                                                         int recoveredValue194 = (int)(recoveredValue191);
                                                         recoveredValue17 = recoveredValue194;
                                                         continue looprecoveredValue18;
                                                      } else {
                                                         boolean recoveredValue195 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224B_;
                                                         if ((recoveredValue195 ? 1 : 0) == 0) {
                                                            int recoveredValue196 = (int)(recoveredValue191);
                                                            recoveredValue17 = recoveredValue196;
                                                            continue looprecoveredValue18;
                                                         } else {
                                                            return;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          } else {
                                             int recoveredValue197 = recoveredValue9 + (-1);
                                             int recoveredValue198 = (int)(recoveredValue197);
                                             int recoveredValue199 = (int)(recoveredValue197);
                                             recoveredValue9 = recoveredValue198;
                                             recoveredValue10 = recoveredValue199;
                                             continue looprecoveredValue11;
                                          }
                                       } else {
                                          int[] recoveredValue200 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                          int[] recoveredValue201 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                          int recoveredValue202 = (recoveredValue152 - recoveredValue14);
                                          int recoveredValue203 = recoveredValue201[recoveredValue202];
                                          recoveredValue200[recoveredValue152] = recoveredValue203;
                                          int recoveredValue204 = (recoveredValue152 - recoveredValue14);
                                          int recoveredValue205 = recoveredValue204;
                                          int recoveredValue206 = (arg0 + recoveredValue14);
                                          int recoveredValue207 = (recoveredValue206 - 1);
                                          if (recoveredValue204 > recoveredValue207) {
                                             int recoveredValue208 = (int)(recoveredValue205);
                                             recoveredValue152 = recoveredValue208;
                                             continue looprecoveredValue153;
                                          } else {
                                             int[] recoveredValue209 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                             int recoveredValue210 = recoveredValue147 + (1);
                                             recoveredValue209[recoveredValue205] = recoveredValue150;
                                             if (recoveredValue210 <= arg1) {
                                                int[] recoveredValue211 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                int recoveredValue212 = recoveredValue211[recoveredValue210];
                                                int recoveredValue213 = recoveredValue212;
                                                int recoveredValue214 = recoveredValue210;
                                                int recoveredValue215 = (int)(recoveredValue214);
                                                looprecoveredValue216: while (true) {
                                                   int[] recoveredValue217 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                   int recoveredValue218 = (recoveredValue215 - recoveredValue14);
                                                   int recoveredValue219 = recoveredValue217[recoveredValue218];
                                                   int recoveredValue220 = (recoveredValue219 + arg2);
                                                   int recoveredValue221 = (recoveredValue213 + arg2);
                                                   boolean recoveredValue222 = this.spr_u2536__u222B_((int)(recoveredValue220), (int)(recoveredValue221));
                                                   if ((recoveredValue222 ? 1 : 0) == 0) {
                                                      int[] recoveredValue223 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                      int recoveredValue224 = recoveredValue210 + (1);
                                                      recoveredValue223[recoveredValue215] = recoveredValue213;
                                                      int recoveredValue225 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2328_;
                                                      int recoveredValue226 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222C_;
                                                      if (recoveredValue225 <= recoveredValue226) {
                                                         int recoveredValue227 = (int)(recoveredValue224);
                                                         recoveredValue17 = recoveredValue227;
                                                         continue looprecoveredValue18;
                                                      } else {
                                                         boolean recoveredValue228 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224B_;
                                                         if ((recoveredValue228 ? 1 : 0) == 0) {
                                                            int recoveredValue229 = (int)(recoveredValue224);
                                                            recoveredValue17 = recoveredValue229;
                                                            continue looprecoveredValue18;
                                                         } else {
                                                            return;
                                                         }
                                                      }
                                                   } else {
                                                      int[] recoveredValue230 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                      int[] recoveredValue231 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                      int recoveredValue232 = (recoveredValue215 - recoveredValue14);
                                                      int recoveredValue233 = recoveredValue231[recoveredValue232];
                                                      recoveredValue230[recoveredValue215] = recoveredValue233;
                                                      int recoveredValue234 = (recoveredValue215 - recoveredValue14);
                                                      int recoveredValue235 = recoveredValue234;
                                                      int recoveredValue236 = (arg0 + recoveredValue14);
                                                      int recoveredValue237 = (recoveredValue236 - 1);
                                                      if (recoveredValue234 > recoveredValue237) {
                                                         int recoveredValue238 = (int)(recoveredValue235);
                                                         recoveredValue215 = recoveredValue238;
                                                         continue looprecoveredValue216;
                                                      } else {
                                                         int[] recoveredValue239 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
                                                         int recoveredValue240 = recoveredValue210 + (1);
                                                         recoveredValue239[recoveredValue235] = recoveredValue213;
                                                         int recoveredValue241 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2328_;
                                                         int recoveredValue242 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222C_;
                                                         if (recoveredValue241 <= recoveredValue242) {
                                                            int recoveredValue243 = (int)(recoveredValue240);
                                                            recoveredValue17 = recoveredValue243;
                                                            continue looprecoveredValue18;
                                                         } else {
                                                            boolean recoveredValue244 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u224B_;
                                                            if ((recoveredValue244 ? 1 : 0) == 0) {
                                                               int recoveredValue245 = (int)(recoveredValue240);
                                                               recoveredValue17 = recoveredValue245;
                                                               continue looprecoveredValue18;
                                                            } else {
                                                               return;
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             } else {
                                                int recoveredValue246 = recoveredValue9 + (-1);
                                                int recoveredValue247 = (int)(recoveredValue246);
                                                int recoveredValue248 = (int)(recoveredValue246);
                                                recoveredValue9 = recoveredValue247;
                                                recoveredValue10 = recoveredValue248;
                                                continue looprecoveredValue11;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue249 = recoveredValue9 + (-1);
                                    int recoveredValue250 = (int)(recoveredValue249);
                                    int recoveredValue251 = (int)(recoveredValue249);
                                    recoveredValue9 = recoveredValue250;
                                    recoveredValue10 = recoveredValue251;
                                    continue looprecoveredValue11;
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue252 = recoveredValue9 + (-1);
                        int recoveredValue253 = (int)(recoveredValue252);
                        int recoveredValue254 = (int)(recoveredValue252);
                        recoveredValue9 = recoveredValue253;
                        recoveredValue10 = recoveredValue254;
                        continue looprecoveredValue11;
                     }
                  }
               }
            }
         } else {
            int recoveredValue255 = recoveredValue4 + (1);
            int recoveredValue256 = (int)(recoveredValue255);
            recoveredValue4 = recoveredValue256;
            continue looprecoveredValue5;
         }
      }
   }

   private static void spr_u250B__u232C_(java.util.Vector arg0, int arg1, int arg2, int arg3, int arg4) {
      int recoveredValue0 = ((java.util.Vector)(arg0)).size();
      if (arg1 >= recoveredValue0) {
         com.spire.presentation.packages.sprhxm recoveredValue2 = new com.spire.presentation.packages.sprhxm((com.spire.presentation.packages.sprxym)(null));
         com.spire.presentation.packages.sprhxm recoveredValue3 = recoveredValue2;
         ((java.util.Vector)(arg0)).addElement((java.lang.Object)(recoveredValue3));
         ((com.spire.presentation.packages.sprhxm)(recoveredValue3)).spr_u203C_ = arg2;
         ((com.spire.presentation.packages.sprhxm)(recoveredValue3)).spr_u2031_ = arg3;
         ((com.spire.presentation.packages.sprhxm)(recoveredValue3)).spr_u201D_ = arg4;
         return;
      } else {
         java.lang.Object recoveredValue4 = ((java.util.Vector)(arg0)).elementAt((int)(arg1));
         com.spire.presentation.packages.sprhxm recoveredValue5 = (com.spire.presentation.packages.sprhxm)((java.lang.Object)(recoveredValue4));
         com.spire.presentation.packages.sprhxm recoveredValue6 = recoveredValue5;
         ((com.spire.presentation.packages.sprhxm)(recoveredValue5)).spr_u203C_ = arg2;
         ((com.spire.presentation.packages.sprhxm)(recoveredValue6)).spr_u2031_ = arg3;
         ((com.spire.presentation.packages.sprhxm)(recoveredValue6)).spr_u201D_ = arg4;
         return;
      }
   }

   private int spr_u2593__u232B_(int arg0, int arg1, int arg2) {
      if (!(arg0 <= arg1)) {
         if (!(arg2 >= arg1)) {
            return (int)(arg1);
         }
         if (!(arg2 <= arg0)) {
            return (int)(arg0);
         }
         return (int)(arg2);
      }
      if (!(arg2 >= arg0)) {
         return (int)(arg0);
      }
      if (!(arg2 <= arg1)) {
         return (int)(arg1);
      }
      return (int)(arg2);
   }

   private void spr_u215A__u21C6_(int arg0, int arg1, int arg2) {
      int recoveredValue0 = (int)(arg0);
      int recoveredValue1 = (int)(arg1);
      int recoveredValue2 = (int)(arg2);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = recoveredValue2 + (-1);
         if (recoveredValue4 < 0) {
            return;
         } else {
            int[] recoveredValue5 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
            int recoveredValue6 = recoveredValue5[recoveredValue0];
            int recoveredValue7 = recoveredValue6;
            int[] recoveredValue8 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
            int recoveredValue9 = recoveredValue8[recoveredValue1];
            int recoveredValue10 = recoveredValue9;
            int[] recoveredValue11 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
            int recoveredValue12 = recoveredValue0 + (1);
            recoveredValue11[recoveredValue0] = recoveredValue10;
            int[] recoveredValue13 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2023_;
            int recoveredValue14 = recoveredValue1 + (1);
            recoveredValue13[recoveredValue1] = recoveredValue7;
            int recoveredValue15 = (int)(recoveredValue12);
            int recoveredValue16 = (int)(recoveredValue14);
            int recoveredValue17 = (int)(recoveredValue4);
            recoveredValue0 = recoveredValue15;
            recoveredValue1 = recoveredValue16;
            recoveredValue2 = recoveredValue17;
            continue looprecoveredValue3;
         }
      }
   }

   private boolean spr_u2536__u222B_(int arg0, int arg1) {
      int recoveredValue0 = arg0 + (1);
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
      byte recoveredValue2 = recoveredValue1[recoveredValue0];
      int recoveredValue3 = arg1 + (1);
      int recoveredValue4 = (recoveredValue2 & 255);
      int recoveredValue5 = recoveredValue4;
      byte[] recoveredValue6 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
      byte recoveredValue7 = recoveredValue6[recoveredValue3];
      int recoveredValue8 = (recoveredValue7 & 255);
      int recoveredValue9 = recoveredValue8;
      if (!(recoveredValue5 == recoveredValue9)) {
         if (!(recoveredValue5 <= recoveredValue9)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
      int recoveredValue10 = recoveredValue0 + (1);
      byte[] recoveredValue11 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
      byte recoveredValue12 = recoveredValue11[recoveredValue10];
      int recoveredValue13 = recoveredValue3 + (1);
      int recoveredValue14 = (recoveredValue12 & 255);
      int recoveredValue15 = recoveredValue14;
      byte[] recoveredValue16 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
      byte recoveredValue17 = recoveredValue16[recoveredValue13];
      int recoveredValue18 = (recoveredValue17 & 255);
      int recoveredValue19 = recoveredValue18;
      if (!(recoveredValue15 == recoveredValue19)) {
         if (!(recoveredValue15 <= recoveredValue19)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
      int recoveredValue20 = recoveredValue10 + (1);
      byte[] recoveredValue21 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
      byte recoveredValue22 = recoveredValue21[recoveredValue20];
      int recoveredValue23 = recoveredValue13 + (1);
      int recoveredValue24 = (recoveredValue22 & 255);
      int recoveredValue25 = recoveredValue24;
      byte[] recoveredValue26 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
      byte recoveredValue27 = recoveredValue26[recoveredValue23];
      int recoveredValue28 = (recoveredValue27 & 255);
      int recoveredValue29 = recoveredValue28;
      if (!(recoveredValue25 == recoveredValue29)) {
         if (!(recoveredValue25 <= recoveredValue29)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
      int recoveredValue30 = recoveredValue20 + (1);
      byte[] recoveredValue31 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
      byte recoveredValue32 = recoveredValue31[recoveredValue30];
      int recoveredValue33 = recoveredValue23 + (1);
      int recoveredValue34 = (recoveredValue32 & 255);
      int recoveredValue35 = recoveredValue34;
      byte[] recoveredValue36 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
      byte recoveredValue37 = recoveredValue36[recoveredValue33];
      int recoveredValue38 = (recoveredValue37 & 255);
      int recoveredValue39 = recoveredValue38;
      if (!(recoveredValue35 == recoveredValue39)) {
         if (!(recoveredValue35 <= recoveredValue39)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
      int recoveredValue40 = recoveredValue30 + (1);
      byte[] recoveredValue41 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
      byte recoveredValue42 = recoveredValue41[recoveredValue40];
      int recoveredValue43 = recoveredValue33 + (1);
      int recoveredValue44 = (recoveredValue42 & 255);
      int recoveredValue45 = recoveredValue44;
      byte[] recoveredValue46 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
      byte recoveredValue47 = recoveredValue46[recoveredValue43];
      int recoveredValue48 = (recoveredValue47 & 255);
      int recoveredValue49 = recoveredValue48;
      if (!(recoveredValue45 == recoveredValue49)) {
         if (!(recoveredValue45 <= recoveredValue49)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
      int recoveredValue50 = recoveredValue40 + (1);
      byte[] recoveredValue51 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
      byte recoveredValue52 = recoveredValue51[recoveredValue50];
      int recoveredValue53 = recoveredValue43 + (1);
      int recoveredValue54 = (recoveredValue52 & 255);
      int recoveredValue55 = recoveredValue54;
      byte[] recoveredValue56 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
      byte recoveredValue57 = recoveredValue56[recoveredValue53];
      int recoveredValue58 = (recoveredValue57 & 255);
      int recoveredValue59 = recoveredValue58;
      if (!(recoveredValue55 == recoveredValue59)) {
         if (!(recoveredValue55 <= recoveredValue59)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
      int recoveredValue60 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
      int recoveredValue61 = recoveredValue60;
      int recoveredValue62 = (int)(recoveredValue50);
      int recoveredValue63 = (int)(recoveredValue53);
      int recoveredValue64 = (int)(recoveredValue55);
      int recoveredValue65 = (int)(recoveredValue59);
      int recoveredValue66 = (int)(recoveredValue61);
      looprecoveredValue67: while (true) {
         int recoveredValue68 = recoveredValue62 + (1);
         byte[] recoveredValue69 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
         byte recoveredValue70 = recoveredValue69[recoveredValue68];
         int recoveredValue71 = recoveredValue63 + (1);
         int recoveredValue72 = (recoveredValue70 & 255);
         int recoveredValue73 = recoveredValue72;
         byte[] recoveredValue74 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
         byte recoveredValue75 = recoveredValue74[recoveredValue71];
         int recoveredValue76 = (recoveredValue75 & 255);
         int recoveredValue77 = recoveredValue76;
         if (!(recoveredValue73 == recoveredValue77)) {
            if (!(recoveredValue73 <= recoveredValue77)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         short[] recoveredValue78 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222B_;
         short recoveredValue79 = recoveredValue78[recoveredValue68];
         int recoveredValue80 = (recoveredValue79 & 65535);
         int recoveredValue81 = recoveredValue80;
         short[] recoveredValue82 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222B_;
         short recoveredValue83 = recoveredValue82[recoveredValue71];
         int recoveredValue84 = (recoveredValue83 & 65535);
         int recoveredValue85 = recoveredValue84;
         if (!(recoveredValue81 == recoveredValue85)) {
            if (!(recoveredValue81 <= recoveredValue85)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         int recoveredValue86 = recoveredValue68 + (1);
         byte[] recoveredValue87 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
         byte recoveredValue88 = recoveredValue87[recoveredValue86];
         int recoveredValue89 = recoveredValue71 + (1);
         int recoveredValue90 = (recoveredValue88 & 255);
         int recoveredValue91 = recoveredValue90;
         byte[] recoveredValue92 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
         byte recoveredValue93 = recoveredValue92[recoveredValue89];
         int recoveredValue94 = (recoveredValue93 & 255);
         int recoveredValue95 = recoveredValue94;
         if (!(recoveredValue91 == recoveredValue95)) {
            if (!(recoveredValue91 <= recoveredValue95)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         short[] recoveredValue96 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222B_;
         short recoveredValue97 = recoveredValue96[recoveredValue86];
         int recoveredValue98 = (recoveredValue97 & 65535);
         int recoveredValue99 = recoveredValue98;
         short[] recoveredValue100 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222B_;
         short recoveredValue101 = recoveredValue100[recoveredValue89];
         int recoveredValue102 = (recoveredValue101 & 65535);
         int recoveredValue103 = recoveredValue102;
         if (!(recoveredValue99 == recoveredValue103)) {
            if (!(recoveredValue99 <= recoveredValue103)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         int recoveredValue104 = recoveredValue86 + (1);
         byte[] recoveredValue105 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
         byte recoveredValue106 = recoveredValue105[recoveredValue104];
         int recoveredValue107 = recoveredValue89 + (1);
         int recoveredValue108 = (recoveredValue106 & 255);
         int recoveredValue109 = recoveredValue108;
         byte[] recoveredValue110 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
         byte recoveredValue111 = recoveredValue110[recoveredValue107];
         int recoveredValue112 = (recoveredValue111 & 255);
         int recoveredValue113 = recoveredValue112;
         if (!(recoveredValue109 == recoveredValue113)) {
            if (!(recoveredValue109 <= recoveredValue113)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         short[] recoveredValue114 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222B_;
         short recoveredValue115 = recoveredValue114[recoveredValue104];
         int recoveredValue116 = (recoveredValue115 & 65535);
         int recoveredValue117 = recoveredValue116;
         short[] recoveredValue118 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222B_;
         short recoveredValue119 = recoveredValue118[recoveredValue107];
         int recoveredValue120 = (recoveredValue119 & 65535);
         int recoveredValue121 = recoveredValue120;
         if (!(recoveredValue117 == recoveredValue121)) {
            if (!(recoveredValue117 <= recoveredValue121)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         int recoveredValue122 = recoveredValue104 + (1);
         byte[] recoveredValue123 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
         byte recoveredValue124 = recoveredValue123[recoveredValue122];
         int recoveredValue125 = recoveredValue107 + (1);
         int recoveredValue126 = (recoveredValue124 & 255);
         int recoveredValue127 = recoveredValue126;
         byte[] recoveredValue128 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u00AC_;
         byte recoveredValue129 = recoveredValue128[recoveredValue125];
         int recoveredValue130 = (recoveredValue129 & 255);
         int recoveredValue131 = recoveredValue130;
         if (!(recoveredValue127 == recoveredValue131)) {
            if (!(recoveredValue127 <= recoveredValue131)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         short[] recoveredValue132 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222B_;
         short recoveredValue133 = recoveredValue132[recoveredValue122];
         int recoveredValue134 = (recoveredValue133 & 65535);
         int recoveredValue135 = recoveredValue134;
         short[] recoveredValue136 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u222B_;
         short recoveredValue137 = recoveredValue136[recoveredValue125];
         int recoveredValue138 = (recoveredValue137 & 65535);
         int recoveredValue139 = recoveredValue138;
         if (!(recoveredValue135 == recoveredValue139)) {
            if (!(recoveredValue135 <= recoveredValue139)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         int recoveredValue140 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
         int recoveredValue147;
         joinrecoveredValue141: {
   if (recoveredValue122 < recoveredValue140) {
            recoveredValue147 = (int)(recoveredValue122);
            break joinrecoveredValue141;
         } else {
            int recoveredValue143 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
            int recoveredValue144 = (recoveredValue122 - recoveredValue143);
            int recoveredValue145 = recoveredValue144;
            recoveredValue147 = (int)(recoveredValue145);
            break joinrecoveredValue141;
         }
         }
         int recoveredValue148 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
         int recoveredValue155;
         joinrecoveredValue149: {
   if (recoveredValue125 < recoveredValue148) {
            recoveredValue155 = (int)(recoveredValue125);
            break joinrecoveredValue149;
         } else {
            int recoveredValue151 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2022_;
            int recoveredValue152 = (recoveredValue125 - recoveredValue151);
            int recoveredValue153 = recoveredValue152;
            recoveredValue155 = (int)(recoveredValue153);
            break joinrecoveredValue149;
         }
         }
         int recoveredValue156 = recoveredValue66 + (-4);
         int recoveredValue157 = ((com.spire.presentation.packages.sprsrg)(this)).spr_u2328_;
         int recoveredValue158 = (recoveredValue157 + 1);
         ((com.spire.presentation.packages.sprsrg)(this)).spr_u2328_ = recoveredValue158;
         if (recoveredValue156 >= 0) {
            int recoveredValue159 = (int)(recoveredValue147);
            int recoveredValue160 = (int)(recoveredValue155);
            int recoveredValue161 = (int)(recoveredValue127);
            int recoveredValue162 = (int)(recoveredValue131);
            int recoveredValue163 = (int)(recoveredValue156);
            recoveredValue62 = recoveredValue159;
            recoveredValue63 = recoveredValue160;
            recoveredValue64 = recoveredValue161;
            recoveredValue65 = recoveredValue162;
            recoveredValue66 = recoveredValue163;
            continue looprecoveredValue67;
         } else {
            return ((0 & 1) != 0);
         }
      }
   }
}
