package com.spire.presentation.packages;

@sprtea
public class sprhqn {
   @sprtea
   public static byte[] spr_u2589__u2506_/* $VF was: spr▉┆ */(byte[] abyte) {
      byte b0 = abyte[0];
      byte b1 = abyte[1];
      byte b2 = abyte[2];
      byte b3 = (byte)(b0 & 0xFF ^ b1 & 0xFF);
      byte b4 = (byte)(b0 & 0xFF ^ b2 & 0xFF);
      byte b5 = b2;
      byte b6 = b1;
      int i;
      byte[] abyte6 = new byte[i = (b0 & 255 & 6) / 2];
      byte b16 = 1;
      byte[] abyte1 = abyte6;
      int j = 0;

      int k;
      for (int i2 = k = 3; i2 < i + 3; i2 = k) {
         b16 = abyte[k];
         k++;
         abyte1[j] = b16;
         j++;
      }

      byte[] abyte2 = abyte1;
      k = abyte1.length;

      int l;
      for (int j2 = l = 0; j2 < k; j2 = l) {
         byte b7;
         byte b8 = (byte)((b7 = abyte2[l]) & 0xFF ^ (b6 & 255) + (b4 & 255));
         b6 = b5;
         l++;
         b5 = b7;
         b4 = b8;
      }

      abyte6 = new byte[4];
      byte b14 = 1;
      byte[] abyte3 = abyte6;
      k = 0;

      for (int k2 = l = i + 3; k2 < i + 7; k2 = l) {
         b14 = abyte[l];
         l++;
         abyte3[k] = b14;
         k++;
      }

      byte b12 = 0;
      l = 0;
      byte[] abyte4 = abyte3;
      int j1 = abyte3.length;

      int i1;
      for (int l2 = i1 = 0; l2 < j1; l2 = i1) {
         byte b9;
         byte b10 = (byte)((b9 = abyte4[i1]) & 0xFF ^ (b6 & 255) + (b4 & 255));
         double d0 = Math.pow(256.0, b12) * (b10 & 0xFF);
         l += (int)d0;
         b6 = b5;
         b5 = b9;
         b4 = b10;
         i1++;
         b12++;
      }

      abyte6 = new byte[abyte.length - (i + 7)];
      byte b15 = 1;
      abyte4 = abyte6;
      j1 = 0;

      for (int i3 = i1 = i + 7; i3 < abyte.length; i3 = i1) {
         b15 = abyte[i1];
         i1++;
         abyte4[j1] = b15;
         j1++;
      }

      sprpdja sprpdja = new sprpdja();
      byte[] abyte5 = abyte4;
      int k1 = abyte4.length;

      int l1;
      for (int j3 = l1 = 0; j3 < k1; j3 = l1) {
         byte b11;
         byte b13;
         sprpdja.spr_u00AE__u2503_/* $VF was: spr®┃ */(b11 = (byte)((b13 = abyte5[l1]) & 0xFF ^ (b6 & 255) + (b4 & 255)));
         b6 = b5;
         l1++;
         b5 = b13;
         b4 = b11;
      }

      return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }

   @sprtea
   public static spreen spr_u2522__u2506_/* $VF was: spr┢┆ */(spreen spreen) throws Exception {
      byte[] abyte1 = new byte[(int)spreen.spr_u2031__u2013_/* $VF was: spr‱– */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, (int)spreen.spr_u2031__u2013_/* $VF was: spr‱– */());
      sprpdja sprpdjax = new sprpdja(4096);
      int i = abyte.length;
      int j = 0;
      long k = sprpdjax.spr_u25A6_/* $VF was: spr▦ */();
      int l = 0;
      int i1 = 0;
      if (abyte[0] != 1) {
         throw new Exception(sprloia.spr_u2156__u201C_/* $VF was: spr⅖“ */("T?u.f&'\"tkd$u9r;s.c"));
      }

      j++;

      while (j < i) {
         l = j;
         int j1;
         int k1 = ((j1 = sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, l) & 65535) & 4095) + 3;
         int l1 = (j1 & 32768) >> 15;
         i1 = (int)k;
         int i2 = Math.min(i, l + k1);
         j = l + 2;
         if (l1 == 1) {
            while (j < i2) {
               byte b0 = abyte[j++];
               int j2;
               if (j < i2) {
                  for (int k5 = j2 = 0; k5 <= 7; k5 = ++j2) {
                     if (j < i2) {
                        if (((b0 & 255) >> j2 & 1) == 0) {
                           sprpdjax.spr_u25CF__u2501_/* $VF was: spr●━ */(k);
                           sprpdjax.spr_u00AE__u2503_/* $VF was: spr®┃ */(abyte[j]);
                           j++;
                           k++;
                        } else {
                           int k2 = sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, j) & 65535;
                           double d0;
                           int l2;
                           int i3;
                           int j3 = ~(
                              (
                                    i3 = 65535
                                       >> (
                                          (
                                                l2 = Math.max(
                                                      (int)(
                                                         (d0 = sprrgga.spr_u201D__u2042__uFEFF__u2014_/* $VF was: spr”⁂﻿— */((int)k - i1, 2.0)) % 1.0 == 0.0
                                                            ? d0
                                                            : (int)(Math.floor(d0) + 1.0) & 65535
                                                      ),
                                                      4
                                                   )
                                                   & 65535
                                             )
                                             & 65535
                                       )
                                 )
                                 & 65535
                           );
                           int k3 = (i3 & 65535) + 3;
                           int l3 = (k2 & i3 & 65535) + 3;
                           int i4 = ((k2 & j3 & 65535) >> 16 - (l2 & 65535)) + 1;
                           int j4 = (int)k - (i4 & 65535);
                           int k4 = (int)k;

                           int l4;
                           for (int i5 = l4 = 1; i5 <= (l3 & 65535); i5 = l4) {
                              sprpdjax.spr_u25CF__u2501_/* $VF was: spr●━ */(k4);
                              abyte1 = sprpdjax.spr_u2584__u222B_/* $VF was: spr▄∫ */();
                              k4++;
                              l4++;
                              sprpdjax.spr_u00AE__u2503_/* $VF was: spr®┃ */(abyte1[j4]);
                              j4++;
                           }

                           int j5 = l3 & 65535;
                           j += 2;
                           k += j5;
                        }
                     }
                  }
               }
            }
         } else {
            sprpdja sprpdjax__local190_21;
            (sprpdjax__local190_21 = new sprpdja(4096)).spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
            sprpdjax__local190_21.spr_u215B__u3181_/* $VF was: spr⅛ㆁ */(sprpdjax__local190_21);
            j += 4096;
            k += 4096L;
         }
      }

      return sprpdjax;
   }

   @sprtea
   public static com.spire.presentation.packages.spreen spr_u2547__u2506_(com.spire.presentation.packages.spreen arg0) {
      long recoveredValue0 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2031__u2013_();
      int recoveredValue1 = (int)(recoveredValue0);
      byte[] recoveredValue2 = new byte[recoveredValue1];
      byte[] recoveredValue3 = recoveredValue2;
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u25CF__u2501_((long)(0L));
      long recoveredValue4 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2031__u2013_();
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2586__u00AC_((byte[])(recoveredValue3), (int)(0), (int)(recoveredValue5));
      com.spire.presentation.packages.sprpdja recoveredValue8 = new com.spire.presentation.packages.sprpdja();
      com.spire.presentation.packages.sprpdja recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 0;
      long recoveredValue11 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2031__u2013_();
      int recoveredValue12 = (int)(recoveredValue11);
      int recoveredValue13 = recoveredValue12;
      int recoveredValue14 = 0;
      int recoveredValue15 = 0;
      int recoveredValue16 = recoveredValue14 + (1);
      int recoveredValue17 = 0;
      ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u00AE__u2503_((byte)((byte)(1)));
      int recoveredValue18 = (int)(recoveredValue10);
      int recoveredValue19 = (int)(recoveredValue16);
      int recoveredValue20 = (int)(recoveredValue15);
      int recoveredValue21 = (int)(recoveredValue17);
      int recoveredValue22 = (int)(recoveredValue10);
      looprecoveredValue23: while (true) {
         if (recoveredValue22 >= recoveredValue13) {
            return (com.spire.presentation.packages.spreen)(recoveredValue9);
         } else {
            int recoveredValue24 = recoveredValue19;
            int recoveredValue25 = recoveredValue18;
            int recoveredValue26 = (recoveredValue24 + 4098);
            int recoveredValue27 = recoveredValue26;
            int recoveredValue28 = (recoveredValue24 + 2);
            int recoveredValue29 = recoveredValue28;
            int recoveredValue30 = (recoveredValue25 + 4096);
            int recoveredValue31 = java.lang.Math.min((int)(recoveredValue30), (int)(recoveredValue13));
            int recoveredValue32 = recoveredValue31;
            int recoveredValue33 = (int)(recoveredValue18);
            int recoveredValue34 = (int)(recoveredValue29);
            int recoveredValue35 = (int)(recoveredValue18);
            looprecoveredValue36: while (true) {
               if (recoveredValue35 >= recoveredValue32) {
                  int recoveredValue37 = 0;
                  if (recoveredValue33 >= recoveredValue32) {
                     int recoveredValue38 = 1;
                     int recoveredValue39 = (recoveredValue34 - recoveredValue24);
                     int recoveredValue40 = recoveredValue39;
                     int recoveredValue41 = 0;
                     int recoveredValue42 = (0 & 65535);
                     int recoveredValue43 = (recoveredValue42 & 61440);
                     int recoveredValue44 = (recoveredValue40 - 3);
                     int recoveredValue45 = (recoveredValue43 | recoveredValue44);
                     int recoveredValue46 = recoveredValue45;
                     int recoveredValue47 = (recoveredValue45 & 65535);
                     int recoveredValue48 = (recoveredValue47 & 32767);
                     int recoveredValue49 = (recoveredValue38 << 15);
                     int recoveredValue50 = (recoveredValue48 | recoveredValue49);
                     int recoveredValue51 = recoveredValue50;
                     int recoveredValue52 = (recoveredValue50 & 65535);
                     int recoveredValue53 = (recoveredValue52 & 36863);
                     int recoveredValue54 = (recoveredValue53 | 12288);
                     int recoveredValue55 = recoveredValue54;
                     long recoveredValue56 = (long)(recoveredValue24);
                     ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u25CF__u2501_((long)(recoveredValue56));
                     byte[] recoveredValue57 = com.spire.presentation.packages.sprtzja.spr_u2542__u2446__uFEFF__u2014_((int)(recoveredValue54));
                     byte[] recoveredValue58 = recoveredValue57;
                     int recoveredValue59 = recoveredValue58.length;
                     ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u215F__u00A9_((byte[])(recoveredValue58), (int)(0), (int)(recoveredValue59));
                     long recoveredValue60 = (long)(recoveredValue34);
                     ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u25CF__u2501_((long)(recoveredValue60));
                     int recoveredValue61 = (int)(recoveredValue33);
                     int recoveredValue62 = (int)(recoveredValue34);
                     int recoveredValue63 = (int)(recoveredValue24);
                     int recoveredValue64 = (int)(recoveredValue25);
                     int recoveredValue65 = (int)(recoveredValue33);
                     recoveredValue18 = recoveredValue61;
                     recoveredValue19 = recoveredValue62;
                     recoveredValue20 = recoveredValue63;
                     recoveredValue21 = recoveredValue64;
                     recoveredValue22 = recoveredValue65;
                     continue looprecoveredValue23;
                  } else {
                     int recoveredValue66 = (recoveredValue32 - 1);
                     int recoveredValue67 = recoveredValue66;
                     int recoveredValue68 = (recoveredValue24 + 2);
                     int recoveredValue69 = recoveredValue68;
                     int recoveredValue70 = recoveredValue25;
                     int recoveredValue71 = 4096;
                     int recoveredValue72 = recoveredValue25;
                     int recoveredValue73 = (int)(recoveredValue70);
                     int recoveredValue74 = (int)(recoveredValue69);
                     int recoveredValue75 = (int)(recoveredValue71);
                     int recoveredValue76 = (int)(recoveredValue72);
                     int recoveredValue77 = (int)(recoveredValue25);
                     looprecoveredValue78: while (true) {
                        if (recoveredValue77 > recoveredValue67) {
                           int recoveredValue79 = 1;
                           int recoveredValue80 = (int)(recoveredValue74);
                           int recoveredValue81 = (int)(recoveredValue79);
                           int recoveredValue82 = (int)(1);
                           looprecoveredValue83: while (true) {
                              if (recoveredValue82 > recoveredValue75) {
                                 int recoveredValue84 = 0;
                                 int recoveredValue85 = (recoveredValue80 - recoveredValue24);
                                 int recoveredValue86 = recoveredValue85;
                                 int recoveredValue87 = 0;
                                 int recoveredValue88 = (0 & 65535);
                                 int recoveredValue89 = (recoveredValue88 & 61440);
                                 int recoveredValue90 = (recoveredValue86 - 3);
                                 int recoveredValue91 = (recoveredValue89 | recoveredValue90);
                                 int recoveredValue92 = recoveredValue91;
                                 int recoveredValue93 = (recoveredValue91 & 65535);
                                 int recoveredValue94 = (recoveredValue93 & 32767);
                                 int recoveredValue95 = (recoveredValue84 << 15);
                                 int recoveredValue96 = (recoveredValue94 | recoveredValue95);
                                 int recoveredValue97 = recoveredValue96;
                                 int recoveredValue98 = (recoveredValue96 & 65535);
                                 int recoveredValue99 = (recoveredValue98 & 36863);
                                 int recoveredValue100 = (recoveredValue99 | 12288);
                                 int recoveredValue101 = recoveredValue100;
                                 long recoveredValue102 = (long)(recoveredValue24);
                                 ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u25CF__u2501_((long)(recoveredValue102));
                                 byte[] recoveredValue103 = com.spire.presentation.packages.sprtzja.spr_u2542__u2446__uFEFF__u2014_((int)(recoveredValue100));
                                 byte[] recoveredValue104 = recoveredValue103;
                                 int recoveredValue105 = recoveredValue104.length;
                                 ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u215F__u00A9_((byte[])(recoveredValue104), (int)(0), (int)(recoveredValue105));
                                 long recoveredValue106 = (long)(recoveredValue80);
                                 ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u25CF__u2501_((long)(recoveredValue106));
                                 int recoveredValue107 = (int)(recoveredValue73);
                                 int recoveredValue108 = (int)(recoveredValue80);
                                 int recoveredValue109 = (int)(recoveredValue24);
                                 int recoveredValue110 = (int)(recoveredValue25);
                                 int recoveredValue111 = (int)(recoveredValue73);
                                 recoveredValue18 = recoveredValue107;
                                 recoveredValue19 = recoveredValue108;
                                 recoveredValue20 = recoveredValue109;
                                 recoveredValue21 = recoveredValue110;
                                 recoveredValue22 = recoveredValue111;
                                 continue looprecoveredValue23;
                              } else {
                                 int recoveredValue112 = recoveredValue80 + (1);
                                 long recoveredValue113 = (long)(recoveredValue80);
                                 ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u25CF__u2501_((long)(recoveredValue113));
                                 ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u00AE__u2503_((byte)((byte)(0)));
                                 int recoveredValue114 = recoveredValue81 + (1);
                                 int recoveredValue115 = (int)(recoveredValue112);
                                 int recoveredValue116 = (int)(recoveredValue114);
                                 int recoveredValue117 = (int)(recoveredValue114);
                                 recoveredValue80 = recoveredValue115;
                                 recoveredValue81 = recoveredValue116;
                                 recoveredValue82 = recoveredValue117;
                                 continue looprecoveredValue83;
                              }
                           }
                        } else {
                           long recoveredValue118 = (long)(recoveredValue74);
                           ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u25CF__u2501_((long)(recoveredValue118));
                           int recoveredValue119 = recoveredValue74 + (1);
                           int recoveredValue120 = recoveredValue75 + (-1);
                           byte recoveredValue121 = recoveredValue3[recoveredValue76];
                           ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u00AE__u2503_((byte)(recoveredValue121));
                           int recoveredValue122 = recoveredValue73 + (1);
                           int recoveredValue123 = recoveredValue76 + (1);
                           int recoveredValue124 = (int)(recoveredValue122);
                           int recoveredValue125 = (int)(recoveredValue119);
                           int recoveredValue126 = (int)(recoveredValue120);
                           int recoveredValue127 = (int)(recoveredValue123);
                           int recoveredValue128 = (int)(recoveredValue123);
                           recoveredValue73 = recoveredValue124;
                           recoveredValue74 = recoveredValue125;
                           recoveredValue75 = recoveredValue126;
                           recoveredValue76 = recoveredValue127;
                           recoveredValue77 = recoveredValue128;
                           continue looprecoveredValue78;
                        }
                     }
                  }
               } else {
                  if (recoveredValue34 >= recoveredValue27) {
                     int recoveredValue129 = 0;
                     if (recoveredValue33 >= recoveredValue32) {
                        int recoveredValue130 = 1;
                        int recoveredValue131 = (recoveredValue34 - recoveredValue24);
                        int recoveredValue132 = recoveredValue131;
                        int recoveredValue133 = 0;
                        int recoveredValue134 = (0 & 65535);
                        int recoveredValue135 = (recoveredValue134 & 61440);
                        int recoveredValue136 = (recoveredValue132 - 3);
                        int recoveredValue137 = (recoveredValue135 | recoveredValue136);
                        int recoveredValue138 = recoveredValue137;
                        int recoveredValue139 = (recoveredValue137 & 65535);
                        int recoveredValue140 = (recoveredValue139 & 32767);
                        int recoveredValue141 = (recoveredValue130 << 15);
                        int recoveredValue142 = (recoveredValue140 | recoveredValue141);
                        int recoveredValue143 = recoveredValue142;
                        int recoveredValue144 = (recoveredValue142 & 65535);
                        int recoveredValue145 = (recoveredValue144 & 36863);
                        int recoveredValue146 = (recoveredValue145 | 12288);
                        int recoveredValue147 = recoveredValue146;
                        long recoveredValue148 = (long)(recoveredValue24);
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u25CF__u2501_((long)(recoveredValue148));
                        byte[] recoveredValue149 = com.spire.presentation.packages.sprtzja.spr_u2542__u2446__uFEFF__u2014_((int)(recoveredValue146));
                        byte[] recoveredValue150 = recoveredValue149;
                        int recoveredValue151 = recoveredValue150.length;
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u215F__u00A9_((byte[])(recoveredValue150), (int)(0), (int)(recoveredValue151));
                        long recoveredValue152 = (long)(recoveredValue34);
                        ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u25CF__u2501_((long)(recoveredValue152));
                        int recoveredValue153 = (int)(recoveredValue33);
                        int recoveredValue154 = (int)(recoveredValue34);
                        int recoveredValue155 = (int)(recoveredValue24);
                        int recoveredValue156 = (int)(recoveredValue25);
                        int recoveredValue157 = (int)(recoveredValue33);
                        recoveredValue18 = recoveredValue153;
                        recoveredValue19 = recoveredValue154;
                        recoveredValue20 = recoveredValue155;
                        recoveredValue21 = recoveredValue156;
                        recoveredValue22 = recoveredValue157;
                        continue looprecoveredValue23;
                     } else {
                        int recoveredValue158 = (recoveredValue32 - 1);
                        int recoveredValue159 = recoveredValue158;
                        int recoveredValue160 = (recoveredValue24 + 2);
                        int recoveredValue161 = recoveredValue160;
                        int recoveredValue162 = recoveredValue25;
                        int recoveredValue163 = 4096;
                        int recoveredValue164 = recoveredValue25;
                        int recoveredValue165 = (int)(recoveredValue162);
                        int recoveredValue166 = (int)(recoveredValue161);
                        int recoveredValue167 = (int)(recoveredValue163);
                        int recoveredValue168 = (int)(recoveredValue164);
                        int recoveredValue169 = (int)(recoveredValue25);
                        looprecoveredValue170: while (true) {
                           if (recoveredValue169 > recoveredValue159) {
                              int recoveredValue171 = 1;
                              int recoveredValue172 = (int)(recoveredValue166);
                              int recoveredValue173 = (int)(recoveredValue171);
                              int recoveredValue174 = (int)(1);
                              looprecoveredValue175: while (true) {
                                 if (recoveredValue174 > recoveredValue167) {
                                    int recoveredValue176 = 0;
                                    int recoveredValue177 = (recoveredValue172 - recoveredValue24);
                                    int recoveredValue178 = recoveredValue177;
                                    int recoveredValue179 = 0;
                                    int recoveredValue180 = (0 & 65535);
                                    int recoveredValue181 = (recoveredValue180 & 61440);
                                    int recoveredValue182 = (recoveredValue178 - 3);
                                    int recoveredValue183 = (recoveredValue181 | recoveredValue182);
                                    int recoveredValue184 = recoveredValue183;
                                    int recoveredValue185 = (recoveredValue183 & 65535);
                                    int recoveredValue186 = (recoveredValue185 & 32767);
                                    int recoveredValue187 = (recoveredValue176 << 15);
                                    int recoveredValue188 = (recoveredValue186 | recoveredValue187);
                                    int recoveredValue189 = recoveredValue188;
                                    int recoveredValue190 = (recoveredValue188 & 65535);
                                    int recoveredValue191 = (recoveredValue190 & 36863);
                                    int recoveredValue192 = (recoveredValue191 | 12288);
                                    int recoveredValue193 = recoveredValue192;
                                    long recoveredValue194 = (long)(recoveredValue24);
                                    ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u25CF__u2501_((long)(recoveredValue194));
                                    byte[] recoveredValue195 = com.spire.presentation.packages.sprtzja.spr_u2542__u2446__uFEFF__u2014_((int)(recoveredValue192));
                                    byte[] recoveredValue196 = recoveredValue195;
                                    int recoveredValue197 = recoveredValue196.length;
                                    ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u215F__u00A9_((byte[])(recoveredValue196), (int)(0), (int)(recoveredValue197));
                                    long recoveredValue198 = (long)(recoveredValue172);
                                    ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u25CF__u2501_((long)(recoveredValue198));
                                    int recoveredValue199 = (int)(recoveredValue165);
                                    int recoveredValue200 = (int)(recoveredValue172);
                                    int recoveredValue201 = (int)(recoveredValue24);
                                    int recoveredValue202 = (int)(recoveredValue25);
                                    int recoveredValue203 = (int)(recoveredValue165);
                                    recoveredValue18 = recoveredValue199;
                                    recoveredValue19 = recoveredValue200;
                                    recoveredValue20 = recoveredValue201;
                                    recoveredValue21 = recoveredValue202;
                                    recoveredValue22 = recoveredValue203;
                                    continue looprecoveredValue23;
                                 } else {
                                    int recoveredValue204 = recoveredValue172 + (1);
                                    long recoveredValue205 = (long)(recoveredValue172);
                                    ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u25CF__u2501_((long)(recoveredValue205));
                                    ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u00AE__u2503_((byte)((byte)(0)));
                                    int recoveredValue206 = recoveredValue173 + (1);
                                    int recoveredValue207 = (int)(recoveredValue204);
                                    int recoveredValue208 = (int)(recoveredValue206);
                                    int recoveredValue209 = (int)(recoveredValue206);
                                    recoveredValue172 = recoveredValue207;
                                    recoveredValue173 = recoveredValue208;
                                    recoveredValue174 = recoveredValue209;
                                    continue looprecoveredValue175;
                                 }
                              }
                           } else {
                              long recoveredValue210 = (long)(recoveredValue166);
                              ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u25CF__u2501_((long)(recoveredValue210));
                              int recoveredValue211 = recoveredValue166 + (1);
                              int recoveredValue212 = recoveredValue167 + (-1);
                              byte recoveredValue213 = recoveredValue3[recoveredValue168];
                              ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u00AE__u2503_((byte)(recoveredValue213));
                              int recoveredValue214 = recoveredValue165 + (1);
                              int recoveredValue215 = recoveredValue168 + (1);
                              int recoveredValue216 = (int)(recoveredValue214);
                              int recoveredValue217 = (int)(recoveredValue211);
                              int recoveredValue218 = (int)(recoveredValue212);
                              int recoveredValue219 = (int)(recoveredValue215);
                              int recoveredValue220 = (int)(recoveredValue215);
                              recoveredValue165 = recoveredValue216;
                              recoveredValue166 = recoveredValue217;
                              recoveredValue167 = recoveredValue218;
                              recoveredValue168 = recoveredValue219;
                              recoveredValue169 = recoveredValue220;
                              continue looprecoveredValue170;
                           }
                        }
                     }
                  } else {
                     int recoveredValue221 = recoveredValue34 + (1);
                     int recoveredValue222 = recoveredValue34;
                     int recoveredValue223 = 0;
                     int recoveredValue224 = 0;
                     int recoveredValue225 = (int)(recoveredValue33);
                     int recoveredValue226 = (int)(recoveredValue221);
                     int recoveredValue227 = (int)(recoveredValue223);
                     int recoveredValue228 = (int)(recoveredValue224);
                     int recoveredValue229 = (int)(0);
                     looprecoveredValue230: while (true) {
                        if (recoveredValue229 > 7) {
                           long recoveredValue231 = (long)(recoveredValue222);
                           ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u25CF__u2501_((long)(recoveredValue231));
                           ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u00AE__u2503_((byte)((byte)(recoveredValue227)));
                           int recoveredValue232 = (int)(recoveredValue225);
                           int recoveredValue233 = (int)(recoveredValue226);
                           int recoveredValue234 = (int)(recoveredValue225);
                           recoveredValue33 = recoveredValue232;
                           recoveredValue34 = recoveredValue233;
                           recoveredValue35 = recoveredValue234;
                           continue looprecoveredValue36;
                        } else {
                           if (recoveredValue225 >= recoveredValue32) {
                              int recoveredValue235 = recoveredValue228 + (1);
                              int recoveredValue236 = (int)(recoveredValue225);
                              int recoveredValue237 = (int)(recoveredValue226);
                              int recoveredValue238 = (int)(recoveredValue227);
                              int recoveredValue239 = (int)(recoveredValue235);
                              int recoveredValue240 = (int)(recoveredValue235);
                              recoveredValue225 = recoveredValue236;
                              recoveredValue226 = recoveredValue237;
                              recoveredValue227 = recoveredValue238;
                              recoveredValue228 = recoveredValue239;
                              recoveredValue229 = recoveredValue240;
                              continue looprecoveredValue230;
                           } else {
                              if (recoveredValue226 >= recoveredValue27) {
                                 int recoveredValue241 = recoveredValue228 + (1);
                                 int recoveredValue242 = (int)(recoveredValue225);
                                 int recoveredValue243 = (int)(recoveredValue226);
                                 int recoveredValue244 = (int)(recoveredValue227);
                                 int recoveredValue245 = (int)(recoveredValue241);
                                 int recoveredValue246 = (int)(recoveredValue241);
                                 recoveredValue225 = recoveredValue242;
                                 recoveredValue226 = recoveredValue243;
                                 recoveredValue227 = recoveredValue244;
                                 recoveredValue228 = recoveredValue245;
                                 recoveredValue229 = recoveredValue246;
                                 continue looprecoveredValue230;
                              } else {
                                 int recoveredValue247 = 0;
                                 int recoveredValue248 = (recoveredValue225 - 1);
                                 int recoveredValue249 = recoveredValue248;
                                 int recoveredValue250 = 0;
                                 int recoveredValue251 = 0;
                                 int recoveredValue252 = (int)(recoveredValue249);
                                 int recoveredValue253 = (int)(recoveredValue250);
                                 int recoveredValue254 = (int)(recoveredValue251);
                                 int recoveredValue255 = (int)(recoveredValue249);
                                 looprecoveredValue256: while (true) {
                                    if (recoveredValue255 < recoveredValue25) {
                                       int recoveredValue257 = 0;
                                       int recoveredValue298;
                                       int recoveredValue299;
                                       int recoveredValue300;
                                       joinrecoveredValue258: {
                                 if (recoveredValue253 < 3) {
                                          int recoveredValue259 = 0;
                                          int recoveredValue260 = 0;
                                          recoveredValue298 = (int)(recoveredValue260);
                                 recoveredValue299 = (int)(recoveredValue259);
                                 recoveredValue300 = (int)(0);
                                          break joinrecoveredValue258;
                                       } else {
                                          int recoveredValue262 = (recoveredValue225 - recoveredValue25);
                                          double recoveredValue263 = (double)(recoveredValue262);
                                          double recoveredValue264 = recoveredValue263;
                                          double recoveredValue265 = com.spire.presentation.packages.sprrgga.spr_u201D__u2042__uFEFF__u2014_((double)(recoveredValue263), (double)(2.0D));
                                          double recoveredValue266 = recoveredValue265;
                                          double recoveredValue267 = (recoveredValue265 % 1.0D);
                                          int recoveredValue268 = (recoveredValue267 > 0.0D ? 1 : recoveredValue267 == 0.0D ? 0 : -1);
                                          double recoveredValue277;
                                          joinrecoveredValue269: {
                                    if (recoveredValue268 != 0) {
                                             double recoveredValue270 = java.lang.Math.floor((double)(recoveredValue266));
                                             double recoveredValue271 = (recoveredValue270 + 1.0D);
                                             int recoveredValue272 = (int)(recoveredValue271);
                                             int recoveredValue273 = (recoveredValue272 & 65535);
                                             double recoveredValue274 = (double)(recoveredValue273);
                                             recoveredValue277 = (double)(recoveredValue274);
                                             break joinrecoveredValue269;
                                          } else {
                                             recoveredValue277 = (double)(recoveredValue266);
                                             break joinrecoveredValue269;
                                          }
                                          }
                                          int recoveredValue278 = (int)(recoveredValue277);
                                          int recoveredValue279 = recoveredValue278;
                                          int recoveredValue280 = java.lang.Math.max((int)(recoveredValue278), (int)(4));
                                          int recoveredValue281 = (recoveredValue280 & 65535);
                                          int recoveredValue282 = recoveredValue281;
                                          int recoveredValue283 = (recoveredValue281 & 65535);
                                          int recoveredValue284 = (65535 >> recoveredValue283);
                                          int recoveredValue285 = recoveredValue284;
                                          int recoveredValue286 = (recoveredValue284 & 65535);
                                          int recoveredValue287 = (recoveredValue286 ^ -1);
                                          int recoveredValue288 = recoveredValue287;
                                          int recoveredValue289 = (recoveredValue285 & 65535);
                                          int recoveredValue290 = (recoveredValue289 + 3);
                                          int recoveredValue291 = recoveredValue290;
                                          int recoveredValue292 = (recoveredValue291 & 65535);
                                          int recoveredValue293 = java.lang.Math.min((int)(recoveredValue253), (int)(recoveredValue292));
                                          int recoveredValue294 = recoveredValue293;
                                          int recoveredValue295 = (recoveredValue225 - recoveredValue254);
                                          int recoveredValue296 = recoveredValue295;
                                          recoveredValue298 = (int)(recoveredValue296);
                                 recoveredValue299 = (int)(recoveredValue294);
                                 recoveredValue300 = (int)(recoveredValue295);
                                          break joinrecoveredValue258;
                                       }
                                       }
                                       int recoveredValue301 = (recoveredValue300 & 65535);
                                       int recoveredValue370;
                                       int recoveredValue371;
                                       int recoveredValue372;
                                       joinrecoveredValue302: {
                                 if (recoveredValue301 == 0) {
                                          if (recoveredValue226 >= recoveredValue27) {
                                             int recoveredValue303 = recoveredValue27;
                                             recoveredValue370 = (int)(recoveredValue225);
                                 recoveredValue371 = (int)(recoveredValue303);
                                 recoveredValue372 = (int)(recoveredValue227);
                                             break joinrecoveredValue302;
                                          } else {
                                             long recoveredValue305 = (long)(recoveredValue226);
                                             ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u25CF__u2501_((long)(recoveredValue305));
                                             int recoveredValue306 = recoveredValue226 + (1);
                                             byte recoveredValue307 = recoveredValue3[recoveredValue225];
                                             ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u00AE__u2503_((byte)(recoveredValue307));
                                             int recoveredValue308 = recoveredValue225 + (1);
                                             recoveredValue370 = (int)(recoveredValue308);
                                 recoveredValue371 = (int)(recoveredValue306);
                                 recoveredValue372 = (int)(recoveredValue227);
                                             break joinrecoveredValue302;
                                          }
                                       } else {
                                          int recoveredValue310 = (recoveredValue226 + 1);
                                          if (recoveredValue310 >= recoveredValue27) {
                                             int recoveredValue311 = recoveredValue27;
                                             recoveredValue370 = (int)(recoveredValue225);
                                 recoveredValue371 = (int)(recoveredValue311);
                                 recoveredValue372 = (int)(recoveredValue227);
                                             break joinrecoveredValue302;
                                          } else {
                                             int recoveredValue313 = (recoveredValue225 - recoveredValue25);
                                             double recoveredValue314 = (double)(recoveredValue313);
                                             double recoveredValue315 = recoveredValue314;
                                             double recoveredValue316 = com.spire.presentation.packages.sprrgga.spr_u201D__u2042__uFEFF__u2014_((double)(recoveredValue314), (double)(2.0D));
                                             double recoveredValue317 = recoveredValue316;
                                             double recoveredValue318 = (recoveredValue316 % 1.0D);
                                             int recoveredValue319 = (recoveredValue318 > 0.0D ? 1 : recoveredValue318 == 0.0D ? 0 : -1);
                                             double recoveredValue328;
                                             joinrecoveredValue320: {
                                       if (recoveredValue319 != 0) {
                                                double recoveredValue321 = java.lang.Math.floor((double)(recoveredValue317));
                                                double recoveredValue322 = (recoveredValue321 + 1.0D);
                                                int recoveredValue323 = (int)(recoveredValue322);
                                                int recoveredValue324 = (recoveredValue323 & 65535);
                                                double recoveredValue325 = (double)(recoveredValue324);
                                                recoveredValue328 = (double)(recoveredValue325);
                                                break joinrecoveredValue320;
                                             } else {
                                                recoveredValue328 = (double)(recoveredValue317);
                                                break joinrecoveredValue320;
                                             }
                                             }
                                             int recoveredValue329 = (int)(recoveredValue328);
                                             int recoveredValue330 = recoveredValue329;
                                             int recoveredValue331 = java.lang.Math.max((int)(recoveredValue329), (int)(4));
                                             int recoveredValue332 = (recoveredValue331 & 65535);
                                             int recoveredValue333 = recoveredValue332;
                                             int recoveredValue334 = (recoveredValue332 & 65535);
                                             int recoveredValue335 = (65535 >> recoveredValue334);
                                             int recoveredValue336 = recoveredValue335;
                                             int recoveredValue337 = (recoveredValue335 & 65535);
                                             int recoveredValue338 = (recoveredValue337 ^ -1);
                                             int recoveredValue339 = recoveredValue338;
                                             int recoveredValue340 = (recoveredValue336 & 65535);
                                             int recoveredValue341 = (recoveredValue340 + 3);
                                             int recoveredValue342 = recoveredValue341;
                                             int recoveredValue343 = (recoveredValue298 & 65535);
                                             int recoveredValue344 = (recoveredValue343 - 1);
                                             int recoveredValue345 = (recoveredValue344 & 65535);
                                             int recoveredValue346 = (recoveredValue333 & 65535);
                                             int recoveredValue347 = (16 - recoveredValue346);
                                             int recoveredValue348 = (recoveredValue347 & 65535);
                                             int recoveredValue349 = (recoveredValue345 << recoveredValue348);
                                             int recoveredValue350 = (recoveredValue299 & 65535);
                                             int recoveredValue351 = (recoveredValue350 - 3);
                                             int recoveredValue352 = (recoveredValue351 & 65535);
                                             int recoveredValue353 = (recoveredValue349 | recoveredValue352);
                                             byte[] recoveredValue354 = com.spire.presentation.packages.sprtzja.spr_u2542__u2446__uFEFF__u2014_((int)(recoveredValue353));
                                             byte[] recoveredValue355 = recoveredValue354;
                                             long recoveredValue356 = (long)(recoveredValue226);
                                             ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u25CF__u2501_((long)(recoveredValue356));
                                             ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u215F__u00A9_((byte[])(recoveredValue355), (int)(0), (int)(2));
                                             int recoveredValue357 = (recoveredValue227 & 255);
                                             int recoveredValue358 = (1 << recoveredValue228);
                                             int recoveredValue359 = (recoveredValue358 ^ -1);
                                             int recoveredValue360 = (recoveredValue357 & recoveredValue359);
                                             int recoveredValue361 = (1 << recoveredValue228);
                                             int recoveredValue362 = recoveredValue226 + (2);
                                             int recoveredValue363 = (recoveredValue360 | recoveredValue361);
                                             byte recoveredValue364 = (byte)(recoveredValue363);
                                             byte recoveredValue365 = recoveredValue364;
                                             int recoveredValue366 = (recoveredValue299 & 65535);
                                             int recoveredValue367 = (recoveredValue225 + recoveredValue366);
                                             int recoveredValue368 = recoveredValue367;
                                             recoveredValue370 = (int)(recoveredValue368);
                                 recoveredValue371 = (int)(recoveredValue362);
                                 recoveredValue372 = (int)(recoveredValue365);
                                             break joinrecoveredValue302;
                                          }
                                       }
                                       }
                                       int recoveredValue373 = recoveredValue228 + (1);
                                       int recoveredValue374 = (int)(recoveredValue370);
                                       int recoveredValue375 = (int)(recoveredValue371);
                                       int recoveredValue376 = (int)(recoveredValue372);
                                       int recoveredValue377 = (int)(recoveredValue373);
                                       int recoveredValue378 = (int)(recoveredValue373);
                                       recoveredValue225 = recoveredValue374;
                                       recoveredValue226 = recoveredValue375;
                                       recoveredValue227 = recoveredValue376;
                                       recoveredValue228 = recoveredValue377;
                                       recoveredValue229 = recoveredValue378;
                                       continue looprecoveredValue230;
                                    } else {
                                       int recoveredValue379 = recoveredValue252;
                                       int recoveredValue380 = recoveredValue225;
                                       int recoveredValue381 = 0;
                                       int recoveredValue382 = (int)(recoveredValue379);
                                       int recoveredValue383 = (int)(recoveredValue380);
                                       int recoveredValue384 = (int)(recoveredValue381);
                                       int recoveredValue385 = (int)(recoveredValue380);
                                       looprecoveredValue386: while (true) {
                                          if (recoveredValue385 >= recoveredValue32) {
                                             int recoveredValue392;
                                             int recoveredValue393;
                                             joinrecoveredValue387: {
                                       if (recoveredValue384 <= recoveredValue253) {
                                                recoveredValue392 = (int)(recoveredValue253);
                                       recoveredValue393 = (int)(recoveredValue254);
                                                break joinrecoveredValue387;
                                             } else {
                                                int recoveredValue389 = recoveredValue384;
                                                int recoveredValue390 = recoveredValue252;
                                                recoveredValue392 = (int)(recoveredValue389);
                                       recoveredValue393 = (int)(recoveredValue390);
                                                break joinrecoveredValue387;
                                             }
                                             }
                                             int recoveredValue394 = recoveredValue252 + (-1);
                                             int recoveredValue395 = (int)(recoveredValue394);
                                             int recoveredValue396 = (int)(recoveredValue392);
                                             int recoveredValue397 = (int)(recoveredValue393);
                                             int recoveredValue398 = (int)(recoveredValue394);
                                             recoveredValue252 = recoveredValue395;
                                             recoveredValue253 = recoveredValue396;
                                             recoveredValue254 = recoveredValue397;
                                             recoveredValue255 = recoveredValue398;
                                             continue looprecoveredValue256;
                                          } else {
                                             byte recoveredValue399 = recoveredValue3[recoveredValue382];
                                             byte recoveredValue400 = recoveredValue3[recoveredValue383];
                                             if (recoveredValue399 != recoveredValue400) {
                                                int recoveredValue406;
                                                int recoveredValue407;
                                                joinrecoveredValue401: {
                                          if (recoveredValue384 <= recoveredValue253) {
                                                   recoveredValue406 = (int)(recoveredValue253);
                                          recoveredValue407 = (int)(recoveredValue254);
                                                   break joinrecoveredValue401;
                                                } else {
                                                   int recoveredValue403 = recoveredValue384;
                                                   int recoveredValue404 = recoveredValue252;
                                                   recoveredValue406 = (int)(recoveredValue403);
                                          recoveredValue407 = (int)(recoveredValue404);
                                                   break joinrecoveredValue401;
                                                }
                                                }
                                                int recoveredValue408 = recoveredValue252 + (-1);
                                                int recoveredValue409 = (int)(recoveredValue408);
                                                int recoveredValue410 = (int)(recoveredValue406);
                                                int recoveredValue411 = (int)(recoveredValue407);
                                                int recoveredValue412 = (int)(recoveredValue408);
                                                recoveredValue252 = recoveredValue409;
                                                recoveredValue253 = recoveredValue410;
                                                recoveredValue254 = recoveredValue411;
                                                recoveredValue255 = recoveredValue412;
                                                continue looprecoveredValue256;
                                             } else {
                                                int recoveredValue413 = recoveredValue382 + (1);
                                                int recoveredValue414 = recoveredValue383 + (1);
                                                int recoveredValue415 = recoveredValue384 + (1);
                                                int recoveredValue416 = (int)(recoveredValue413);
                                                int recoveredValue417 = (int)(recoveredValue414);
                                                int recoveredValue418 = (int)(recoveredValue415);
                                                int recoveredValue419 = (int)(recoveredValue414);
                                                recoveredValue382 = recoveredValue416;
                                                recoveredValue383 = recoveredValue417;
                                                recoveredValue384 = recoveredValue418;
                                                recoveredValue385 = recoveredValue419;
                                                continue looprecoveredValue386;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @sprtea
   public static byte[] spr_u2019__u2507_/* $VF was: spr’┇ */(byte[] abyte, String s) {
      byte b3 = 2;
      int i = abyte.length;
      byte b0 = 3;
      byte b1 = (byte)(3 & 0xFF ^ b3 & 0xFF);
      byte b4 = 0;

      int j;
      for (int j2 = j = 0; j2 < s.length(); j2 = j) {
         char c0 = s.charAt(j);
         j2 = b4 & 255;
         int k2 = (byte)c0 & 255;
         j++;
         b4 = (byte)(j2 + k2);
      }

      byte b2 = (byte)(b0 & 0xFF ^ b4 & 0xFF);
      byte b10 = b4;
      byte b11 = b2;
      byte b5 = b1;
      int k;
      byte[] abyte5 = new byte[k = (b0 & 255 & 6) / 2];
      boolean flag = true;
      byte[] abyte1 = abyte5;

      int l;
      for (int k1 = l = 1; k1 <= k; k1 = l) {
         byte b6 = 1;
         byte b7 = (byte)(1 & 0xFF ^ (b5 & 255) + (b10 & 255));
         abyte1[l - 1] = b7;
         b5 = b11;
         l++;
         b11 = b7;
         b10 = b6;
      }

      byte[] abyte2 = sprtzja.spr_u2542__u2446__uFEFF__u2014_/* $VF was: spr╂⑆﻿— */(i);
      abyte5 = new byte[4];
      flag = true;
      byte[] abyte3 = abyte5;
      int j1 = 3;
      int i1 = 0;

      for (int l1 = j1; l1 >= 0; l1 = j1) {
         byte b8;
         byte b9 = (byte)((b8 = abyte2[j1]) & 0xFF ^ (b5 & 255) + (b10 & 255));
         abyte3[i1] = b9;
         b5 = b11;
         j1--;
         b11 = b9;
         b10 = b8;
         i1++;
      }

      sprpdja sprpdjax = new sprpdja();

      for (int i2 = i1 = 0; i2 < abyte.length; i2 = i1) {
         byte b12;
         byte b13;
         sprpdjax.spr_u00AE__u2503_/* $VF was: spr®┃ */(b13 = (byte)((b12 = abyte[i1]) & 0xFF ^ (b5 & 255) + (b10 & 255)));
         b5 = b11;
         i1++;
         b11 = b13;
         b10 = b12;
      }

      byte[] abyte4 = sprpdjax.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      sprpdja sprpdjax__local448_15 = new sprpdja();
      sprpdjax__local448_15.spr_u00AE__u2503_/* $VF was: spr®┃ */(b0);
      sprpdjax__local448_15.spr_u00AE__u2503_/* $VF was: spr®┃ */(b1);
      sprpdjax__local448_15.spr_u00AE__u2503_/* $VF was: spr®┃ */(b2);
      sprpdjax__local448_15.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte1, 0, abyte1.length);
      sprpdjax__local448_15.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte3, 0, 4);
      sprpdjax__local448_15.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte4, 0, abyte4.length);
      return sprpdjax__local448_15.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }
}
