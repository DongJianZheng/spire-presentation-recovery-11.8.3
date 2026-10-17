package com.spire.presentation.packages;


import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprkgka;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprywda;
public class sprquda extends sprywda {
   private long[] spr_uFE3B_;
   private long[] spr_u203B_;
   private static final int spr_u00A7_ = 3;
   private static final int spr_u2046_ = 15;
   private long[] spr_u2122_;
   private static final int spr_u2021_ = 9;
   private static final int spr_u2022_ = 5;
   private static final int spr_u00AE_ = 11;
   private static final int spr_u00A9_ = 3;
   private static final int spr_u2019_ = 9;
   private static final int spr_u00B6_ = 13;
   private static final int spr_u201C_ = 19;
   private byte[] spr_u2018_;
   private static final int spr_u2020_ = 3;
   private static final int spr_u2026_ = 7;
   private byte[] spr_u203C_;
   private static final int spr_u201D_ = 11;

   @Override
   public void spr_u2504__u215C_/* $VF was: spr┄⅜ */(byte[] abyte, int i, int j) {
      int k = (int)((this.spr_u2122_[0] & 4294967295L) >> 3 & 63L);
      this.spr_u2122_[0] = (this.spr_u2122_[0] & 4294967295L) + (j << 3 & 4294967295L);
      if ((this.spr_u2122_[0] & 4294967295L) < j << 3) {
         this.spr_u2122_[1]++;
      }

      this.spr_u2122_[1] = (this.spr_u2122_[1] & 4294967295L) + (j >> 29 & 4294967295L);
      int l = 64 - k;
      int i1 = 0;
      if (j >= l) {
         int j1 = l;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2018_), k, l);
         this.spr_u233E__u215F_/* $VF was: spr⌾⅟ */(this.spr_u203B_, this.spr_u2018_, 0);

         for (i1 = l; j1 + 63 < j; j1 = i1) {
            int k1 = i1;
            i1 += 64;
            this.spr_u233E__u215F_/* $VF was: spr⌾⅟ */(this.spr_u203B_, abyte, i + k1);
         }

         k = 0;
      }

      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i + i1, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2018_), k, j - i1);
   }

   public sprquda() {
      long[] along2 = new long[4];
      boolean flag4 = true;
      this.spr_u203B_ = along2;
      long[] along1 = new long[2];
      boolean flag3 = true;
      this.spr_u2122_ = along1;
      byte[] abyte1 = new byte[64];
      boolean flag2 = true;
      this.spr_u2018_ = abyte1;
      byte[] abyte = new byte[16];
      boolean flag1 = true;
      this.spr_u203C_ = abyte;
      long[] along = new long[16];
      boolean flag = true;
      this.spr_uFE3B_ = along;
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
   }

   @Override
   public void spr_u250A__u2018_/* $VF was: spr┊‘ */() {
      this.spr_u2122_[0] = 0L;
      this.spr_u2122_[1] = 0L;
      this.spr_u203B_[0] = 1732584193L;
      this.spr_u203B_[1] = 4023233417L;
      this.spr_u203B_[2] = 2562383102L;
      this.spr_u203B_[3] = 271733878L;
      sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(this.spr_u2018_, 0, 64);
      sprjgga.spr_u2589__u201D__uFEFF__u2014_/* $VF was: spr▉”﻿— */(this.spr_uFE3B_, 0, 16);
   }

   @Override
   public byte[] spr_u2524__u215B_/* $VF was: spr┤⅛ */() {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_uFE34__u215F_/* $VF was: spr︴⅟ */(abyte1, this.spr_u2122_);
      long i;
      int j = (int)(((i = (this.spr_u2122_[0] & 4294967295L) >> 3 & 63L) & 4294967295L) < 56L ? 56L - (i & 4294967295L) : 120L - (i & 4294967295L));
      this.spr_u2504__u215C_/* $VF was: spr┄⅜ */(this.spr_u203C__u215F_/* $VF was: spr‼⅟ */(j), 0, j);
      this.spr_u2504__u215C_/* $VF was: spr┄⅜ */(abyte, 0, 8);
      this.spr_uFE34__u215F_/* $VF was: spr︴⅟ */(this.spr_u203C_, this.spr_u203B_);
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      return this.spr_u203C_;
   }

   private void spr_u233E__u215F_(long[] arg0, byte[] arg1, int arg2) {
      long recoveredValue0 = arg0[0];
      long recoveredValue1 = recoveredValue0;
      long recoveredValue2 = arg0[1];
      long recoveredValue3 = recoveredValue2;
      long recoveredValue4 = arg0[2];
      long recoveredValue5 = recoveredValue4;
      long recoveredValue6 = arg0[3];
      long recoveredValue7 = recoveredValue6;
      long[] recoveredValue8 = this.spr_uFE3B_;
      this.spr_u233C__u215F_((long[])(recoveredValue8), (byte[])(arg1), (int)(arg2));
      long[] recoveredValue9 = new long[1];
      recoveredValue9[0] = recoveredValue1;
      long[] recoveredValue10 = recoveredValue9;
      long[] recoveredValue11 = this.spr_uFE3B_;
      long recoveredValue12 = recoveredValue11[0];
      this.spr_u251E__u215F_((long[])(recoveredValue9), (long)(recoveredValue3), (long)(recoveredValue5), (long)(recoveredValue7), (long)(recoveredValue12), (byte)((byte)(3)));
      long recoveredValue13 = recoveredValue10[0];
      long recoveredValue14 = recoveredValue13;
      long[] recoveredValue15 = new long[1];
      recoveredValue15[0] = recoveredValue7;
      long[] recoveredValue16 = recoveredValue15;
      long[] recoveredValue17 = this.spr_uFE3B_;
      long recoveredValue18 = recoveredValue17[1];
      this.spr_u251E__u215F_((long[])(recoveredValue15), (long)(recoveredValue14), (long)(recoveredValue3), (long)(recoveredValue5), (long)(recoveredValue18), (byte)((byte)(7)));
      long recoveredValue19 = recoveredValue16[0];
      long recoveredValue20 = recoveredValue19;
      long[] recoveredValue21 = new long[1];
      recoveredValue21[0] = recoveredValue5;
      long[] recoveredValue22 = recoveredValue21;
      long[] recoveredValue23 = this.spr_uFE3B_;
      long recoveredValue24 = recoveredValue23[2];
      this.spr_u251E__u215F_((long[])(recoveredValue21), (long)(recoveredValue20), (long)(recoveredValue14), (long)(recoveredValue3), (long)(recoveredValue24), (byte)((byte)(11)));
      long recoveredValue25 = recoveredValue22[0];
      long recoveredValue26 = recoveredValue25;
      long[] recoveredValue27 = new long[1];
      recoveredValue27[0] = recoveredValue3;
      long[] recoveredValue28 = recoveredValue27;
      long[] recoveredValue29 = this.spr_uFE3B_;
      long recoveredValue30 = recoveredValue29[3];
      this.spr_u251E__u215F_((long[])(recoveredValue27), (long)(recoveredValue26), (long)(recoveredValue20), (long)(recoveredValue14), (long)(recoveredValue30), (byte)((byte)(19)));
      long recoveredValue31 = recoveredValue28[0];
      long recoveredValue32 = recoveredValue31;
      recoveredValue10[0] = recoveredValue14;
      long[] recoveredValue33 = this.spr_uFE3B_;
      long recoveredValue34 = recoveredValue33[4];
      this.spr_u251E__u215F_((long[])(recoveredValue10), (long)(recoveredValue31), (long)(recoveredValue26), (long)(recoveredValue20), (long)(recoveredValue34), (byte)((byte)(3)));
      long recoveredValue35 = recoveredValue10[0];
      long recoveredValue36 = recoveredValue35;
      recoveredValue16[0] = recoveredValue20;
      long[] recoveredValue37 = this.spr_uFE3B_;
      long recoveredValue38 = recoveredValue37[5];
      this.spr_u251E__u215F_((long[])(recoveredValue16), (long)(recoveredValue35), (long)(recoveredValue32), (long)(recoveredValue26), (long)(recoveredValue38), (byte)((byte)(7)));
      long recoveredValue39 = recoveredValue16[0];
      long recoveredValue40 = recoveredValue39;
      recoveredValue22[0] = recoveredValue26;
      long[] recoveredValue41 = this.spr_uFE3B_;
      long recoveredValue42 = recoveredValue41[6];
      this.spr_u251E__u215F_((long[])(recoveredValue22), (long)(recoveredValue39), (long)(recoveredValue36), (long)(recoveredValue32), (long)(recoveredValue42), (byte)((byte)(11)));
      long recoveredValue43 = recoveredValue22[0];
      long recoveredValue44 = recoveredValue43;
      recoveredValue28[0] = recoveredValue32;
      long[] recoveredValue45 = this.spr_uFE3B_;
      long recoveredValue46 = recoveredValue45[7];
      this.spr_u251E__u215F_((long[])(recoveredValue28), (long)(recoveredValue43), (long)(recoveredValue40), (long)(recoveredValue36), (long)(recoveredValue46), (byte)((byte)(19)));
      long recoveredValue47 = recoveredValue28[0];
      long recoveredValue48 = recoveredValue47;
      recoveredValue10[0] = recoveredValue36;
      long[] recoveredValue49 = this.spr_uFE3B_;
      long recoveredValue50 = recoveredValue49[8];
      this.spr_u251E__u215F_((long[])(recoveredValue10), (long)(recoveredValue47), (long)(recoveredValue44), (long)(recoveredValue40), (long)(recoveredValue50), (byte)((byte)(3)));
      long recoveredValue51 = recoveredValue10[0];
      long recoveredValue52 = recoveredValue51;
      recoveredValue16[0] = recoveredValue40;
      long[] recoveredValue53 = this.spr_uFE3B_;
      long recoveredValue54 = recoveredValue53[9];
      this.spr_u251E__u215F_((long[])(recoveredValue16), (long)(recoveredValue51), (long)(recoveredValue48), (long)(recoveredValue44), (long)(recoveredValue54), (byte)((byte)(7)));
      long recoveredValue55 = recoveredValue16[0];
      long recoveredValue56 = recoveredValue55;
      recoveredValue22[0] = recoveredValue44;
      long[] recoveredValue57 = this.spr_uFE3B_;
      long recoveredValue58 = recoveredValue57[10];
      this.spr_u251E__u215F_((long[])(recoveredValue22), (long)(recoveredValue55), (long)(recoveredValue52), (long)(recoveredValue48), (long)(recoveredValue58), (byte)((byte)(11)));
      long recoveredValue59 = recoveredValue22[0];
      long recoveredValue60 = recoveredValue59;
      recoveredValue28[0] = recoveredValue48;
      long[] recoveredValue61 = this.spr_uFE3B_;
      long recoveredValue62 = recoveredValue61[11];
      this.spr_u251E__u215F_((long[])(recoveredValue28), (long)(recoveredValue59), (long)(recoveredValue56), (long)(recoveredValue52), (long)(recoveredValue62), (byte)((byte)(19)));
      long recoveredValue63 = recoveredValue28[0];
      long recoveredValue64 = recoveredValue63;
      recoveredValue10[0] = recoveredValue52;
      long[] recoveredValue65 = this.spr_uFE3B_;
      long recoveredValue66 = recoveredValue65[12];
      this.spr_u251E__u215F_((long[])(recoveredValue10), (long)(recoveredValue63), (long)(recoveredValue60), (long)(recoveredValue56), (long)(recoveredValue66), (byte)((byte)(3)));
      long recoveredValue67 = recoveredValue10[0];
      long recoveredValue68 = recoveredValue67;
      recoveredValue16[0] = recoveredValue56;
      long[] recoveredValue69 = this.spr_uFE3B_;
      long recoveredValue70 = recoveredValue69[13];
      this.spr_u251E__u215F_((long[])(recoveredValue16), (long)(recoveredValue67), (long)(recoveredValue64), (long)(recoveredValue60), (long)(recoveredValue70), (byte)((byte)(7)));
      long recoveredValue71 = recoveredValue16[0];
      long recoveredValue72 = recoveredValue71;
      recoveredValue22[0] = recoveredValue60;
      long[] recoveredValue73 = this.spr_uFE3B_;
      long recoveredValue74 = recoveredValue73[14];
      this.spr_u251E__u215F_((long[])(recoveredValue22), (long)(recoveredValue71), (long)(recoveredValue68), (long)(recoveredValue64), (long)(recoveredValue74), (byte)((byte)(11)));
      long recoveredValue75 = recoveredValue22[0];
      long recoveredValue76 = recoveredValue75;
      recoveredValue28[0] = recoveredValue64;
      long[] recoveredValue77 = this.spr_uFE3B_;
      long recoveredValue78 = recoveredValue77[15];
      this.spr_u251E__u215F_((long[])(recoveredValue28), (long)(recoveredValue75), (long)(recoveredValue72), (long)(recoveredValue68), (long)(recoveredValue78), (byte)((byte)(19)));
      long recoveredValue79 = recoveredValue28[0];
      long recoveredValue80 = recoveredValue79;
      recoveredValue10[0] = recoveredValue68;
      long[] recoveredValue81 = this.spr_uFE3B_;
      long recoveredValue82 = recoveredValue81[0];
      this.spr_u2585__u215E_((long[])(recoveredValue10), (long)(recoveredValue79), (long)(recoveredValue76), (long)(recoveredValue72), (long)(recoveredValue82), (byte)((byte)(3)));
      long recoveredValue83 = recoveredValue10[0];
      long recoveredValue84 = recoveredValue83;
      recoveredValue16[0] = recoveredValue72;
      long[] recoveredValue85 = this.spr_uFE3B_;
      long recoveredValue86 = recoveredValue85[4];
      this.spr_u2585__u215E_((long[])(recoveredValue16), (long)(recoveredValue83), (long)(recoveredValue80), (long)(recoveredValue76), (long)(recoveredValue86), (byte)((byte)(5)));
      long recoveredValue87 = recoveredValue16[0];
      long recoveredValue88 = recoveredValue87;
      recoveredValue22[0] = recoveredValue76;
      long[] recoveredValue89 = this.spr_uFE3B_;
      long recoveredValue90 = recoveredValue89[8];
      this.spr_u2585__u215E_((long[])(recoveredValue22), (long)(recoveredValue87), (long)(recoveredValue84), (long)(recoveredValue80), (long)(recoveredValue90), (byte)((byte)(9)));
      long recoveredValue91 = recoveredValue22[0];
      long recoveredValue92 = recoveredValue91;
      recoveredValue28[0] = recoveredValue80;
      long[] recoveredValue93 = this.spr_uFE3B_;
      long recoveredValue94 = recoveredValue93[12];
      this.spr_u2585__u215E_((long[])(recoveredValue28), (long)(recoveredValue91), (long)(recoveredValue88), (long)(recoveredValue84), (long)(recoveredValue94), (byte)((byte)(13)));
      long recoveredValue95 = recoveredValue28[0];
      long recoveredValue96 = recoveredValue95;
      recoveredValue10[0] = recoveredValue84;
      long[] recoveredValue97 = this.spr_uFE3B_;
      long recoveredValue98 = recoveredValue97[1];
      this.spr_u2585__u215E_((long[])(recoveredValue10), (long)(recoveredValue95), (long)(recoveredValue92), (long)(recoveredValue88), (long)(recoveredValue98), (byte)((byte)(3)));
      long recoveredValue99 = recoveredValue10[0];
      long recoveredValue100 = recoveredValue99;
      recoveredValue16[0] = recoveredValue88;
      long[] recoveredValue101 = this.spr_uFE3B_;
      long recoveredValue102 = recoveredValue101[5];
      this.spr_u2585__u215E_((long[])(recoveredValue16), (long)(recoveredValue99), (long)(recoveredValue96), (long)(recoveredValue92), (long)(recoveredValue102), (byte)((byte)(5)));
      long recoveredValue103 = recoveredValue16[0];
      long recoveredValue104 = recoveredValue103;
      recoveredValue22[0] = recoveredValue92;
      long[] recoveredValue105 = this.spr_uFE3B_;
      long recoveredValue106 = recoveredValue105[9];
      this.spr_u2585__u215E_((long[])(recoveredValue22), (long)(recoveredValue103), (long)(recoveredValue100), (long)(recoveredValue96), (long)(recoveredValue106), (byte)((byte)(9)));
      long recoveredValue107 = recoveredValue22[0];
      long recoveredValue108 = recoveredValue107;
      recoveredValue28[0] = recoveredValue96;
      long[] recoveredValue109 = this.spr_uFE3B_;
      long recoveredValue110 = recoveredValue109[13];
      this.spr_u2585__u215E_((long[])(recoveredValue28), (long)(recoveredValue107), (long)(recoveredValue104), (long)(recoveredValue100), (long)(recoveredValue110), (byte)((byte)(13)));
      long recoveredValue111 = recoveredValue28[0];
      long recoveredValue112 = recoveredValue111;
      recoveredValue10[0] = recoveredValue100;
      long[] recoveredValue113 = this.spr_uFE3B_;
      long recoveredValue114 = recoveredValue113[2];
      this.spr_u2585__u215E_((long[])(recoveredValue10), (long)(recoveredValue111), (long)(recoveredValue108), (long)(recoveredValue104), (long)(recoveredValue114), (byte)((byte)(3)));
      long recoveredValue115 = recoveredValue10[0];
      long recoveredValue116 = recoveredValue115;
      recoveredValue16[0] = recoveredValue104;
      long[] recoveredValue117 = this.spr_uFE3B_;
      long recoveredValue118 = recoveredValue117[6];
      this.spr_u2585__u215E_((long[])(recoveredValue16), (long)(recoveredValue115), (long)(recoveredValue112), (long)(recoveredValue108), (long)(recoveredValue118), (byte)((byte)(5)));
      long recoveredValue119 = recoveredValue16[0];
      long recoveredValue120 = recoveredValue119;
      recoveredValue22[0] = recoveredValue108;
      long[] recoveredValue121 = this.spr_uFE3B_;
      long recoveredValue122 = recoveredValue121[10];
      this.spr_u2585__u215E_((long[])(recoveredValue22), (long)(recoveredValue119), (long)(recoveredValue116), (long)(recoveredValue112), (long)(recoveredValue122), (byte)((byte)(9)));
      long recoveredValue123 = recoveredValue22[0];
      long recoveredValue124 = recoveredValue123;
      recoveredValue28[0] = recoveredValue112;
      long[] recoveredValue125 = this.spr_uFE3B_;
      long recoveredValue126 = recoveredValue125[14];
      this.spr_u2585__u215E_((long[])(recoveredValue28), (long)(recoveredValue123), (long)(recoveredValue120), (long)(recoveredValue116), (long)(recoveredValue126), (byte)((byte)(13)));
      long recoveredValue127 = recoveredValue28[0];
      long recoveredValue128 = recoveredValue127;
      recoveredValue10[0] = recoveredValue116;
      long[] recoveredValue129 = this.spr_uFE3B_;
      long recoveredValue130 = recoveredValue129[3];
      this.spr_u2585__u215E_((long[])(recoveredValue10), (long)(recoveredValue127), (long)(recoveredValue124), (long)(recoveredValue120), (long)(recoveredValue130), (byte)((byte)(3)));
      long recoveredValue131 = recoveredValue10[0];
      long recoveredValue132 = recoveredValue131;
      recoveredValue16[0] = recoveredValue120;
      long[] recoveredValue133 = this.spr_uFE3B_;
      long recoveredValue134 = recoveredValue133[7];
      this.spr_u2585__u215E_((long[])(recoveredValue16), (long)(recoveredValue131), (long)(recoveredValue128), (long)(recoveredValue124), (long)(recoveredValue134), (byte)((byte)(5)));
      long recoveredValue135 = recoveredValue16[0];
      long recoveredValue136 = recoveredValue135;
      recoveredValue22[0] = recoveredValue124;
      long[] recoveredValue137 = this.spr_uFE3B_;
      long recoveredValue138 = recoveredValue137[11];
      this.spr_u2585__u215E_((long[])(recoveredValue22), (long)(recoveredValue135), (long)(recoveredValue132), (long)(recoveredValue128), (long)(recoveredValue138), (byte)((byte)(9)));
      long recoveredValue139 = recoveredValue22[0];
      long recoveredValue140 = recoveredValue139;
      recoveredValue28[0] = recoveredValue128;
      long[] recoveredValue141 = this.spr_uFE3B_;
      long recoveredValue142 = recoveredValue141[15];
      this.spr_u2585__u215E_((long[])(recoveredValue28), (long)(recoveredValue139), (long)(recoveredValue136), (long)(recoveredValue132), (long)(recoveredValue142), (byte)((byte)(13)));
      long recoveredValue143 = recoveredValue28[0];
      long recoveredValue144 = recoveredValue143;
      recoveredValue10[0] = recoveredValue132;
      long[] recoveredValue145 = this.spr_uFE3B_;
      long recoveredValue146 = recoveredValue145[0];
      this.spr_u203C__u215E_((long[])(recoveredValue10), (long)(recoveredValue143), (long)(recoveredValue140), (long)(recoveredValue136), (long)(recoveredValue146), (byte)((byte)(3)));
      long recoveredValue147 = recoveredValue10[0];
      long recoveredValue148 = recoveredValue147;
      recoveredValue16[0] = recoveredValue136;
      long[] recoveredValue149 = this.spr_uFE3B_;
      long recoveredValue150 = recoveredValue149[8];
      this.spr_u203C__u215E_((long[])(recoveredValue16), (long)(recoveredValue147), (long)(recoveredValue144), (long)(recoveredValue140), (long)(recoveredValue150), (byte)((byte)(9)));
      long recoveredValue151 = recoveredValue16[0];
      long recoveredValue152 = recoveredValue151;
      recoveredValue22[0] = recoveredValue140;
      long[] recoveredValue153 = this.spr_uFE3B_;
      long recoveredValue154 = recoveredValue153[4];
      this.spr_u203C__u215E_((long[])(recoveredValue22), (long)(recoveredValue151), (long)(recoveredValue148), (long)(recoveredValue144), (long)(recoveredValue154), (byte)((byte)(11)));
      long recoveredValue155 = recoveredValue22[0];
      long recoveredValue156 = recoveredValue155;
      recoveredValue28[0] = recoveredValue144;
      long[] recoveredValue157 = this.spr_uFE3B_;
      long recoveredValue158 = recoveredValue157[12];
      this.spr_u203C__u215E_((long[])(recoveredValue28), (long)(recoveredValue155), (long)(recoveredValue152), (long)(recoveredValue148), (long)(recoveredValue158), (byte)((byte)(15)));
      long recoveredValue159 = recoveredValue28[0];
      long recoveredValue160 = recoveredValue159;
      recoveredValue10[0] = recoveredValue148;
      long[] recoveredValue161 = this.spr_uFE3B_;
      long recoveredValue162 = recoveredValue161[2];
      this.spr_u203C__u215E_((long[])(recoveredValue10), (long)(recoveredValue159), (long)(recoveredValue156), (long)(recoveredValue152), (long)(recoveredValue162), (byte)((byte)(3)));
      long recoveredValue163 = recoveredValue10[0];
      long recoveredValue164 = recoveredValue163;
      recoveredValue16[0] = recoveredValue152;
      long[] recoveredValue165 = this.spr_uFE3B_;
      long recoveredValue166 = recoveredValue165[10];
      this.spr_u203C__u215E_((long[])(recoveredValue16), (long)(recoveredValue163), (long)(recoveredValue160), (long)(recoveredValue156), (long)(recoveredValue166), (byte)((byte)(9)));
      long recoveredValue167 = recoveredValue16[0];
      long recoveredValue168 = recoveredValue167;
      recoveredValue22[0] = recoveredValue156;
      long[] recoveredValue169 = this.spr_uFE3B_;
      long recoveredValue170 = recoveredValue169[6];
      this.spr_u203C__u215E_((long[])(recoveredValue22), (long)(recoveredValue167), (long)(recoveredValue164), (long)(recoveredValue160), (long)(recoveredValue170), (byte)((byte)(11)));
      long recoveredValue171 = recoveredValue22[0];
      long recoveredValue172 = recoveredValue171;
      recoveredValue28[0] = recoveredValue160;
      long[] recoveredValue173 = this.spr_uFE3B_;
      long recoveredValue174 = recoveredValue173[14];
      this.spr_u203C__u215E_((long[])(recoveredValue28), (long)(recoveredValue171), (long)(recoveredValue168), (long)(recoveredValue164), (long)(recoveredValue174), (byte)((byte)(15)));
      long recoveredValue175 = recoveredValue28[0];
      long recoveredValue176 = recoveredValue175;
      recoveredValue10[0] = recoveredValue164;
      long[] recoveredValue177 = this.spr_uFE3B_;
      long recoveredValue178 = recoveredValue177[1];
      this.spr_u203C__u215E_((long[])(recoveredValue10), (long)(recoveredValue176), (long)(recoveredValue172), (long)(recoveredValue168), (long)(recoveredValue178), (byte)((byte)(3)));
      long recoveredValue179 = recoveredValue10[0];
      long recoveredValue180 = recoveredValue179;
      recoveredValue16[0] = recoveredValue168;
      long[] recoveredValue181 = this.spr_uFE3B_;
      long recoveredValue182 = recoveredValue181[9];
      this.spr_u203C__u215E_((long[])(recoveredValue16), (long)(recoveredValue180), (long)(recoveredValue176), (long)(recoveredValue172), (long)(recoveredValue182), (byte)((byte)(9)));
      long recoveredValue183 = recoveredValue16[0];
      long recoveredValue184 = recoveredValue183;
      recoveredValue22[0] = recoveredValue172;
      long[] recoveredValue185 = this.spr_uFE3B_;
      long recoveredValue186 = recoveredValue185[5];
      this.spr_u203C__u215E_((long[])(recoveredValue22), (long)(recoveredValue184), (long)(recoveredValue180), (long)(recoveredValue176), (long)(recoveredValue186), (byte)((byte)(11)));
      long recoveredValue187 = recoveredValue22[0];
      long recoveredValue188 = recoveredValue187;
      recoveredValue28[0] = recoveredValue176;
      long[] recoveredValue189 = this.spr_uFE3B_;
      long recoveredValue190 = recoveredValue189[13];
      this.spr_u203C__u215E_((long[])(recoveredValue28), (long)(recoveredValue188), (long)(recoveredValue184), (long)(recoveredValue180), (long)(recoveredValue190), (byte)((byte)(15)));
      long recoveredValue191 = recoveredValue28[0];
      long recoveredValue192 = recoveredValue191;
      recoveredValue10[0] = recoveredValue180;
      long[] recoveredValue193 = this.spr_uFE3B_;
      long recoveredValue194 = recoveredValue193[3];
      this.spr_u203C__u215E_((long[])(recoveredValue10), (long)(recoveredValue192), (long)(recoveredValue188), (long)(recoveredValue184), (long)(recoveredValue194), (byte)((byte)(3)));
      long recoveredValue195 = recoveredValue10[0];
      long recoveredValue196 = recoveredValue195;
      recoveredValue16[0] = recoveredValue184;
      long[] recoveredValue197 = this.spr_uFE3B_;
      long recoveredValue198 = recoveredValue197[11];
      this.spr_u203C__u215E_((long[])(recoveredValue16), (long)(recoveredValue196), (long)(recoveredValue192), (long)(recoveredValue188), (long)(recoveredValue198), (byte)((byte)(9)));
      long recoveredValue199 = recoveredValue16[0];
      long recoveredValue200 = recoveredValue199;
      recoveredValue22[0] = recoveredValue188;
      long[] recoveredValue201 = this.spr_uFE3B_;
      long recoveredValue202 = recoveredValue201[7];
      this.spr_u203C__u215E_((long[])(recoveredValue22), (long)(recoveredValue200), (long)(recoveredValue196), (long)(recoveredValue192), (long)(recoveredValue202), (byte)((byte)(11)));
      long recoveredValue203 = recoveredValue22[0];
      long recoveredValue204 = recoveredValue203;
      recoveredValue28[0] = recoveredValue192;
      long[] recoveredValue205 = this.spr_uFE3B_;
      long recoveredValue206 = recoveredValue205[15];
      this.spr_u203C__u215E_((long[])(recoveredValue28), (long)(recoveredValue204), (long)(recoveredValue200), (long)(recoveredValue196), (long)(recoveredValue206), (byte)((byte)(15)));
      long recoveredValue207 = recoveredValue28[0];
      long recoveredValue208 = recoveredValue207;
      long recoveredValue209 = arg0[0];
      long recoveredValue210 = (recoveredValue209 & 4294967295L);
      long recoveredValue211 = (recoveredValue196 & 4294967295L);
      long recoveredValue212 = (recoveredValue210 + recoveredValue211);
      arg0[0] = recoveredValue212;
      long recoveredValue213 = arg0[1];
      long recoveredValue214 = (recoveredValue213 & 4294967295L);
      long recoveredValue215 = (recoveredValue208 & 4294967295L);
      long recoveredValue216 = (recoveredValue214 + recoveredValue215);
      arg0[1] = recoveredValue216;
      long recoveredValue217 = arg0[2];
      long recoveredValue218 = (recoveredValue217 & 4294967295L);
      long recoveredValue219 = (recoveredValue204 & 4294967295L);
      long recoveredValue220 = (recoveredValue218 + recoveredValue219);
      arg0[2] = recoveredValue220;
      long recoveredValue221 = arg0[3];
      long recoveredValue222 = (recoveredValue221 & 4294967295L);
      long recoveredValue223 = (recoveredValue200 & 4294967295L);
      long recoveredValue224 = (recoveredValue222 + recoveredValue223);
      arg0[3] = recoveredValue224;
      return;
   }

   private /* synthetic */ void spr_uFE34__u215F_(byte[] arg0, long[] arg1) {
        int n;
        int n2 = 0;
        int n3 = n = 0;
        while (n3 < arg0.length) {
            int n4 = n;
            arg0[n] = (byte)(arg1[n2] & 0xFFFFFFFFL);
            arg0[n4 + 1] = (byte)((arg1[n2] & 0xFFFFFFFFL) >> 8);
            arg0[n4 + 2] = (byte)((arg1[n2] & 0xFFFFFFFFL) >> 16);
            byte by = (byte)((arg1[n2] & 0xFFFFFFFFL) >> 24);
            ++n2;
            arg0[n + 3] = by;
            n3 = n += 4;
        }
    }

   private void spr_u251E__u215F_(long[] arg0, long arg1, long arg2, long arg3, long arg4, byte arg5) {
      arg0[0] = (arg0[0] & 4294967295L) + (this.spr_u2030__u215E_(arg1, arg2, arg3) & 4294967295L) + (arg4 & 4294967295L);
      arg0[0] = this.spr_u322E__u20DE__u215E_(arg0[0], (byte)arg5);
   }

   private void spr_u2585__u215E_(long[] arg0, long arg1, long arg2, long arg3, long arg4, byte arg5) {
      arg0[0] = (arg0[0] & 4294967295L) + (this.spr_u25A1__u215E_(arg1, arg2, arg3) & 4294967295L) + (arg4 & 4294967295L) + 1518500249L;
      arg0[0] = this.spr_u322E__u20DE__u215E_(arg0[0], (byte)arg5);
   }

   private void spr_u203C__u215E_(long[] arg0, long arg1, long arg2, long arg3, long arg4, byte arg5) {
      arg0[0] = (arg0[0] & 4294967295L) + (this.spr_u2327__u215E_(arg1, arg2, arg3) & 4294967295L) + (arg4 & 4294967295L) + 1859775393L;
      arg0[0] = this.spr_u322E__u20DE__u215E_(arg0[0], (byte)arg5);
   }

   private long spr_u2030__u215E_(long arg0, long arg1, long arg2) {
      long recoveredValue0 = (arg0 & 4294967295L);
      long recoveredValue1 = (arg1 & 4294967295L);
      long recoveredValue2 = (recoveredValue0 & recoveredValue1);
      long recoveredValue3 = (arg0 & 4294967295L);
      long recoveredValue4 = (recoveredValue3 ^ -1L);
      long recoveredValue5 = (arg2 & 4294967295L);
      long recoveredValue6 = (recoveredValue4 & recoveredValue5);
      long recoveredValue7 = (recoveredValue2 | recoveredValue6);
      return (long)(recoveredValue7);
   }

   private long spr_u25A1__u215E_(long arg0, long arg1, long arg2) {
      long recoveredValue0 = (arg0 & 4294967295L);
      long recoveredValue1 = (arg1 & 4294967295L);
      long recoveredValue2 = (recoveredValue0 & recoveredValue1);
      long recoveredValue3 = (arg0 & 4294967295L);
      long recoveredValue4 = (arg2 & 4294967295L);
      long recoveredValue5 = (recoveredValue3 & recoveredValue4);
      long recoveredValue6 = (recoveredValue2 | recoveredValue5);
      long recoveredValue7 = (arg1 & 4294967295L);
      long recoveredValue8 = (arg2 & 4294967295L);
      long recoveredValue9 = (recoveredValue7 & recoveredValue8);
      long recoveredValue10 = (recoveredValue6 | recoveredValue9);
      return (long)(recoveredValue10);
   }

   private long spr_u322E__u20DE__u215E_(long arg0, byte arg1) {
      long recoveredValue0 = (arg0 & 4294967295L);
      int recoveredValue1 = (arg1 & 255);
      int recoveredValue2 = (recoveredValue1 & 31);
      long recoveredValue3 = (recoveredValue0 << recoveredValue2);
      long recoveredValue4 = (recoveredValue3 & 4294967295L);
      long recoveredValue5 = (arg0 & 4294967295L);
      int recoveredValue6 = (arg1 & 255);
      int recoveredValue7 = (32 - recoveredValue6);
      long recoveredValue8 = (recoveredValue5 >> recoveredValue7);
      long recoveredValue9 = (recoveredValue4 | recoveredValue8);
      return (long)(recoveredValue9);
   }

   private long spr_u2327__u215E_(long arg0, long arg1, long arg2) {
      long recoveredValue0 = (arg0 & 4294967295L);
      long recoveredValue1 = (arg1 & 4294967295L);
      long recoveredValue2 = (recoveredValue0 ^ recoveredValue1);
      long recoveredValue3 = (arg2 & 4294967295L);
      long recoveredValue4 = (recoveredValue2 ^ recoveredValue3);
      return (long)(recoveredValue4);
   }

   private byte[] spr_u203C__u215F_(int arg0) {
      if (arg0 <= 0) {
         return (byte[])(null);
      } else {
         byte[] recoveredValue0 = new byte[arg0];
         recoveredValue0[0] = (byte)-128;
         return (byte[])(recoveredValue0);
      }
   }

   private void spr_u233C__u215F_(long[] arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = arg2;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(recoveredValue0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = arg0.length;
         if (recoveredValue4 >= recoveredValue6) {
            return;
         } else {
            byte recoveredValue7 = arg1[recoveredValue3];
            int recoveredValue8 = (recoveredValue7 & 255);
            int recoveredValue9 = (recoveredValue3 + 1);
            byte recoveredValue10 = arg1[recoveredValue9];
            int recoveredValue11 = (recoveredValue10 & 255);
            int recoveredValue12 = (recoveredValue11 << 8);
            int recoveredValue13 = (recoveredValue8 | recoveredValue12);
            int recoveredValue14 = (recoveredValue3 + 2);
            byte recoveredValue15 = arg1[recoveredValue14];
            int recoveredValue16 = (recoveredValue15 & 255);
            int recoveredValue17 = (recoveredValue16 << 16);
            int recoveredValue18 = (recoveredValue13 | recoveredValue17);
            int recoveredValue19 = (recoveredValue3 + 3);
            byte recoveredValue20 = arg1[recoveredValue19];
            int recoveredValue21 = (recoveredValue20 & 255);
            int recoveredValue22 = (recoveredValue21 << 24);
            int recoveredValue23 = (recoveredValue18 | recoveredValue22);
            long recoveredValue24 = (long)(recoveredValue23);
            int recoveredValue25 = recoveredValue2 + (1);
            arg0[recoveredValue2] = recoveredValue24;
            int recoveredValue26 = recoveredValue3 + (4);
            int recoveredValue27 = (int)(recoveredValue25);
            int recoveredValue28 = (int)(recoveredValue26);
            int recoveredValue29 = (int)(recoveredValue25);
            recoveredValue2 = recoveredValue27;
            recoveredValue3 = recoveredValue28;
            recoveredValue4 = recoveredValue29;
            continue looprecoveredValue5;
         }
      }
   }
}
