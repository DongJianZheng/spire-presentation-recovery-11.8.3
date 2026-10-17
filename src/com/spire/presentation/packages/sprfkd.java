package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprfkd implements sprh {
   private sprh spr_u2019_;
   private static final BigInteger spr_u00B6_ = BigInteger.valueOf(16L);
   private int spr_u201C_ = 0;
   private static byte[] spr_u2018_;
   private BigInteger spr_u2020_;
   private static final BigInteger spr_u2026_ = BigInteger.valueOf(6L);
   private static byte[] spr_u203C_;
   private boolean spr_u201D_;
   private int spr_u2031_;

   public sprfkd(sprh sprh) {
      this.spr_u2019_ = sprh;
   }

   @Override
   public byte[] spr_u250A_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprpjd {
      boolean recoveredValue0 = this.spr_u201D_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         byte[] recoveredValue1 = this.spr_u258F__u06E9_((byte[])(arg0), (int)(arg1), (int)(arg2));
         return (byte[])(recoveredValue1);
      } else {
         byte[] recoveredValue2 = this.spr_u2591__u06E9_((byte[])(arg0), (int)(arg1), (int)(arg2));
         return (byte[])(recoveredValue2);
      }
   }

   static {
      byte[] abyte = new byte[16];
      boolean flag = true;
      abyte[0] = 14;
      abyte[1] = 3;
      abyte[2] = 5;
      abyte[3] = 8;
      abyte[4] = 9;
      abyte[5] = 4;
      abyte[6] = 2;
      abyte[7] = 15;
      abyte[8] = 0;
      abyte[9] = 13;
      abyte[10] = 11;
      abyte[11] = 6;
      abyte[12] = 7;
      abyte[13] = 10;
      abyte[14] = 12;
      abyte[15] = 1;
      spr_u203C_ = abyte;
      abyte = new byte[16];
      flag = true;
      abyte[0] = 8;
      abyte[1] = 15;
      abyte[2] = 6;
      abyte[3] = 1;
      abyte[4] = 5;
      abyte[5] = 2;
      abyte[6] = 11;
      abyte[7] = 12;
      abyte[8] = 3;
      abyte[9] = 4;
      abyte[10] = 13;
      abyte[11] = 10;
      abyte[12] = 14;
      abyte[13] = 9;
      abyte[14] = 0;
      abyte[15] = 7;
      spr_u2018_ = abyte;
   }

   public sprh spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2019_;
   }

   public void spr_u2157__u06E9_/* $VF was: spr⅗۩ */(int i) {
      if (i > 7) {
         throw new IllegalArgumentException(sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("sLgojYp\r=\r4"));
      }

      this.spr_u201C_ = i;
   }

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      int i = this.spr_u2019_.spr_u2502_/* $VF was: spr│ */();
      return this.spr_u201D_ ? i : (i + 1) / 2;
   }

   public int spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */() {
      return this.spr_u201C_;
   }

   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      int i = this.spr_u2019_.spr_u2507_/* $VF was: spr┇ */();
      return this.spr_u201D_ ? (i + 1) / 2 : i;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      sprmtc sprmtc = null;
      sprfkd sprfkd;
      if (sprt instanceof spraed) {
         sprmtc = (sprmtc)((spraed)sprt).spr_u25D1_/* $VF was: spr◑ */();
         sprfkd = this;
      } else {
         sprmtc = (sprmtc)sprt;
         sprfkd = this;
      }

      sprfkd.spr_u2019_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
      this.spr_u2020_ = sprmtc.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
      this.spr_u2031_ = this.spr_u2020_.bitLength();
      this.spr_u201D_ = (boolean)i;
   }

   private byte[] spr_u258F__u06E9_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprpjd {
      com.spire.presentation.packages.sprh recoveredValue0 = ((com.spire.presentation.packages.sprfkd)(this)).spr_u2019_;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprh)(recoveredValue0)).spr_u250A_((byte[])(arg0), (int)(arg1), (int)(arg2));
      byte[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 1;
      int recoveredValue4 = ((com.spire.presentation.packages.sprfkd)(this)).spr_u2031_;
      int recoveredValue5 = (recoveredValue4 + 13);
      int recoveredValue6 = (recoveredValue5 / 16);
      int recoveredValue7 = recoveredValue6;
      java.math.BigInteger recoveredValue9 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue2));
      java.math.BigInteger recoveredValue10 = recoveredValue9;
      java.math.BigInteger recoveredValue11 = com.spire.presentation.packages.sprfkd.spr_u00B6_;
      java.math.BigInteger recoveredValue12 = ((java.math.BigInteger)(recoveredValue9)).mod((java.math.BigInteger)(recoveredValue11));
      java.math.BigInteger recoveredValue13 = com.spire.presentation.packages.sprfkd.spr_u2026_;
      boolean recoveredValue14 = ((java.math.BigInteger)(recoveredValue12)).equals((java.lang.Object)(recoveredValue13));
      if ((recoveredValue14 ? 1 : 0) == 0) {
         java.math.BigInteger recoveredValue15 = ((com.spire.presentation.packages.sprfkd)(this)).spr_u2020_;
         java.math.BigInteger recoveredValue16 = ((java.math.BigInteger)(recoveredValue15)).subtract((java.math.BigInteger)(recoveredValue10));
         java.math.BigInteger recoveredValue17 = com.spire.presentation.packages.sprfkd.spr_u00B6_;
         java.math.BigInteger recoveredValue18 = ((java.math.BigInteger)(recoveredValue16)).mod((java.math.BigInteger)(recoveredValue17));
         java.math.BigInteger recoveredValue19 = com.spire.presentation.packages.sprfkd.spr_u2026_;
         boolean recoveredValue20 = ((java.math.BigInteger)(recoveredValue18)).equals((java.lang.Object)(recoveredValue19));
         if ((recoveredValue20 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprpjd recoveredValue24 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprrbfa.spr_u2156__u201C_((java.lang.String)(("\u0000P\u0001@\u001eA\u001b[\u0015\u0015\u001b[\u0006P\u0015P\u0000\u0015\u001bfRZ\u0000\u0015ZX\u001dQ\u0007Y\u0007FR\u0018R\\!\u001cR\\\u0001\u0015\u001cZ\u0006\u0015\u0011Z\u001cR\u0000@\u0017[\u0006\u0015\u0006ZR\u0003RX\u001dQR\u0004D"))))));
            throw recoveredValue24;
         } else {
            java.math.BigInteger recoveredValue25 = ((com.spire.presentation.packages.sprfkd)(this)).spr_u2020_;
            java.math.BigInteger recoveredValue26 = ((java.math.BigInteger)(recoveredValue25)).subtract((java.math.BigInteger)(recoveredValue10));
            java.math.BigInteger recoveredValue27 = recoveredValue26;
            byte[] recoveredValue28 = com.spire.presentation.packages.sprfkd.spr_u2500__u21A1_((java.math.BigInteger)(recoveredValue26));
            byte[] recoveredValue29 = recoveredValue28;
            int recoveredValue30 = recoveredValue28.length;
            int recoveredValue31 = (recoveredValue30 - 1);
            byte recoveredValue32 = recoveredValue28[recoveredValue31];
            int recoveredValue33 = (recoveredValue32 & 15);
            if (!(recoveredValue33 == 6)) {
               com.spire.presentation.packages.sprpjd recoveredValue37 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprefg.spr_u2156__u201C_((java.lang.String)(("jCuLoDg\reBqNjCd\raTwH#Dm\raAlNh"))))));
               throw recoveredValue37;
            }
            int recoveredValue38 = recoveredValue29.length;
            int recoveredValue39 = (recoveredValue38 - 1);
            int recoveredValue40 = recoveredValue29.length;
            int recoveredValue41 = (recoveredValue40 - 1);
            byte recoveredValue42 = recoveredValue29[recoveredValue41];
            int recoveredValue43 = (recoveredValue42 & 255);
            int recoveredValue44 = (recoveredValue43 >>> 4);
            byte[] recoveredValue45 = com.spire.presentation.packages.sprfkd.spr_u2018_;
            int recoveredValue46 = recoveredValue29.length;
            int recoveredValue47 = (recoveredValue46 - 2);
            byte recoveredValue48 = recoveredValue29[recoveredValue47];
            int recoveredValue49 = (recoveredValue48 & 255);
            int recoveredValue50 = (recoveredValue49 >> 4);
            byte recoveredValue51 = recoveredValue45[recoveredValue50];
            int recoveredValue52 = (recoveredValue51 << 4);
            int recoveredValue53 = (recoveredValue44 | recoveredValue52);
            byte recoveredValue54 = (byte)(recoveredValue53);
            recoveredValue29[recoveredValue39] = recoveredValue54;
            byte[] recoveredValue55 = com.spire.presentation.packages.sprfkd.spr_u203C_;
            byte recoveredValue56 = recoveredValue29[1];
            int recoveredValue57 = (recoveredValue56 & 255);
            int recoveredValue58 = (recoveredValue57 >>> 4);
            byte recoveredValue59 = recoveredValue55[recoveredValue58];
            int recoveredValue60 = (recoveredValue59 << 4);
            byte[] recoveredValue61 = com.spire.presentation.packages.sprfkd.spr_u203C_;
            byte recoveredValue62 = recoveredValue29[1];
            int recoveredValue63 = (recoveredValue62 & 15);
            byte recoveredValue64 = recoveredValue61[recoveredValue63];
            int recoveredValue65 = (recoveredValue60 | recoveredValue64);
            byte recoveredValue66 = (byte)(recoveredValue65);
            recoveredValue29[0] = recoveredValue66;
            int recoveredValue67 = 0;
            int recoveredValue68 = 0;
            int recoveredValue69 = recoveredValue29.length;
            int recoveredValue70 = (recoveredValue69 - 1);
            int recoveredValue71 = recoveredValue70;
            int recoveredValue72 = (int)(recoveredValue3);
            int recoveredValue73 = (int)(recoveredValue67);
            int recoveredValue74 = (int)(recoveredValue68);
            int recoveredValue75 = (int)(recoveredValue71);
            int recoveredValue76 = (int)(recoveredValue70);
            looprecoveredValue77: while (true) {
               int recoveredValue78 = recoveredValue29.length;
               int recoveredValue79 = (2 * recoveredValue7);
               int recoveredValue80 = (recoveredValue78 - recoveredValue79);
               if (recoveredValue76 < recoveredValue80) {
                  recoveredValue29[recoveredValue74] = (byte)(0);
                  int recoveredValue81 = recoveredValue29.length;
                  int recoveredValue82 = (recoveredValue81 - recoveredValue74);
                  int recoveredValue83 = (recoveredValue82 / 2);
                  byte[] recoveredValue84 = new byte[recoveredValue83];
                  byte[] recoveredValue85 = recoveredValue84;
                  int recoveredValue86 = 0;
                  int recoveredValue87 = (int)(recoveredValue86);
                  int recoveredValue88 = (int)(0);
                  looprecoveredValue89: while (true) {
                     int recoveredValue90 = recoveredValue85.length;
                     if (recoveredValue88 >= recoveredValue90) {
                        int recoveredValue91 = (recoveredValue72 - 1);
                        ((com.spire.presentation.packages.sprfkd)(this)).spr_u201C_ = recoveredValue91;
                        return (byte[])(recoveredValue85);
                     } else {
                        int recoveredValue92 = (2 * recoveredValue87);
                        int recoveredValue93 = (recoveredValue92 + recoveredValue74);
                        int recoveredValue94 = (recoveredValue93 + 1);
                        byte recoveredValue95 = recoveredValue29[recoveredValue94];
                        int recoveredValue96 = recoveredValue87 + (1);
                        recoveredValue85[recoveredValue87] = recoveredValue95;
                        int recoveredValue97 = (int)(recoveredValue96);
                        int recoveredValue98 = (int)(recoveredValue96);
                        recoveredValue87 = recoveredValue97;
                        recoveredValue88 = recoveredValue98;
                        continue looprecoveredValue89;
                     }
                  }
               } else {
                  byte[] recoveredValue99 = com.spire.presentation.packages.sprfkd.spr_u203C_;
                  byte recoveredValue100 = recoveredValue29[recoveredValue75];
                  int recoveredValue101 = (recoveredValue100 & 255);
                  int recoveredValue102 = (recoveredValue101 >>> 4);
                  byte recoveredValue103 = recoveredValue99[recoveredValue102];
                  int recoveredValue104 = (recoveredValue103 << 4);
                  byte[] recoveredValue105 = com.spire.presentation.packages.sprfkd.spr_u203C_;
                  byte recoveredValue106 = recoveredValue29[recoveredValue75];
                  int recoveredValue107 = (recoveredValue106 & 15);
                  byte recoveredValue108 = recoveredValue105[recoveredValue107];
                  int recoveredValue109 = (recoveredValue104 | recoveredValue108);
                  int recoveredValue110 = recoveredValue109;
                  int recoveredValue111 = (recoveredValue75 - 1);
                  byte recoveredValue112 = recoveredValue29[recoveredValue111];
                  int recoveredValue113 = (recoveredValue112 ^ recoveredValue110);
                  int recoveredValue114 = (recoveredValue113 & 255);
                  if (recoveredValue114 == 0) {
                     int recoveredValue115 = recoveredValue75 + (-2);
                     int recoveredValue116 = (int)(recoveredValue72);
                     int recoveredValue117 = (int)(recoveredValue73);
                     int recoveredValue118 = (int)(recoveredValue74);
                     int recoveredValue119 = (int)(recoveredValue115);
                     int recoveredValue120 = (int)(recoveredValue115);
                     recoveredValue72 = recoveredValue116;
                     recoveredValue73 = recoveredValue117;
                     recoveredValue74 = recoveredValue118;
                     recoveredValue75 = recoveredValue119;
                     recoveredValue76 = recoveredValue120;
                     continue looprecoveredValue77;
                  } else {
                     if (recoveredValue73 != 0) {
                        com.spire.presentation.packages.sprpjd recoveredValue124 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprrbfa.spr_u2156__u201C_((java.lang.String)(("\\\u001cC\u0013Y\u001bQRA\u0001@\u001fFR\\\u001c\u0015\u0010Y\u001dV\u0019"))))));
                        throw recoveredValue124;
                     } else {
                        int recoveredValue125 = 1;
                        int recoveredValue126 = (recoveredValue75 - 1);
                        byte recoveredValue127 = recoveredValue29[recoveredValue126];
                        int recoveredValue128 = (recoveredValue127 ^ recoveredValue110);
                        int recoveredValue129 = (recoveredValue128 & 255);
                        int recoveredValue130 = recoveredValue129;
                        int recoveredValue131 = (recoveredValue75 - 1);
                        int recoveredValue132 = recoveredValue131;
                        int recoveredValue133 = recoveredValue75 + (-2);
                        int recoveredValue134 = (int)(recoveredValue130);
                        int recoveredValue135 = (int)(recoveredValue125);
                        int recoveredValue136 = (int)(recoveredValue132);
                        int recoveredValue137 = (int)(recoveredValue133);
                        int recoveredValue138 = (int)(recoveredValue133);
                        recoveredValue72 = recoveredValue134;
                        recoveredValue73 = recoveredValue135;
                        recoveredValue74 = recoveredValue136;
                        recoveredValue75 = recoveredValue137;
                        recoveredValue76 = recoveredValue138;
                        continue looprecoveredValue77;
                     }
                  }
               }
            }
         }
      } else {
         java.math.BigInteger recoveredValue139 = recoveredValue10;
         byte[] recoveredValue140 = com.spire.presentation.packages.sprfkd.spr_u2500__u21A1_((java.math.BigInteger)(recoveredValue10));
         byte[] recoveredValue141 = recoveredValue140;
         int recoveredValue142 = recoveredValue140.length;
         int recoveredValue143 = (recoveredValue142 - 1);
         byte recoveredValue144 = recoveredValue140[recoveredValue143];
         int recoveredValue145 = (recoveredValue144 & 15);
         if (!(recoveredValue145 == 6)) {
            com.spire.presentation.packages.sprpjd recoveredValue149 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprefg.spr_u2156__u201C_((java.lang.String)(("jCuLoDg\reBqNjCd\raTwH#Dm\raAlNh"))))));
            throw recoveredValue149;
         }
         int recoveredValue150 = recoveredValue141.length;
         int recoveredValue151 = (recoveredValue150 - 1);
         int recoveredValue152 = recoveredValue141.length;
         int recoveredValue153 = (recoveredValue152 - 1);
         byte recoveredValue154 = recoveredValue141[recoveredValue153];
         int recoveredValue155 = (recoveredValue154 & 255);
         int recoveredValue156 = (recoveredValue155 >>> 4);
         byte[] recoveredValue157 = com.spire.presentation.packages.sprfkd.spr_u2018_;
         int recoveredValue158 = recoveredValue141.length;
         int recoveredValue159 = (recoveredValue158 - 2);
         byte recoveredValue160 = recoveredValue141[recoveredValue159];
         int recoveredValue161 = (recoveredValue160 & 255);
         int recoveredValue162 = (recoveredValue161 >> 4);
         byte recoveredValue163 = recoveredValue157[recoveredValue162];
         int recoveredValue164 = (recoveredValue163 << 4);
         int recoveredValue165 = (recoveredValue156 | recoveredValue164);
         byte recoveredValue166 = (byte)(recoveredValue165);
         recoveredValue141[recoveredValue151] = recoveredValue166;
         byte[] recoveredValue167 = com.spire.presentation.packages.sprfkd.spr_u203C_;
         byte recoveredValue168 = recoveredValue141[1];
         int recoveredValue169 = (recoveredValue168 & 255);
         int recoveredValue170 = (recoveredValue169 >>> 4);
         byte recoveredValue171 = recoveredValue167[recoveredValue170];
         int recoveredValue172 = (recoveredValue171 << 4);
         byte[] recoveredValue173 = com.spire.presentation.packages.sprfkd.spr_u203C_;
         byte recoveredValue174 = recoveredValue141[1];
         int recoveredValue175 = (recoveredValue174 & 15);
         byte recoveredValue176 = recoveredValue173[recoveredValue175];
         int recoveredValue177 = (recoveredValue172 | recoveredValue176);
         byte recoveredValue178 = (byte)(recoveredValue177);
         recoveredValue141[0] = recoveredValue178;
         int recoveredValue179 = 0;
         int recoveredValue180 = 0;
         int recoveredValue181 = recoveredValue141.length;
         int recoveredValue182 = (recoveredValue181 - 1);
         int recoveredValue183 = recoveredValue182;
         int recoveredValue184 = (int)(recoveredValue3);
         int recoveredValue185 = (int)(recoveredValue179);
         int recoveredValue186 = (int)(recoveredValue180);
         int recoveredValue187 = (int)(recoveredValue183);
         int recoveredValue188 = (int)(recoveredValue182);
         looprecoveredValue189: while (true) {
            int recoveredValue190 = recoveredValue141.length;
            int recoveredValue191 = (2 * recoveredValue7);
            int recoveredValue192 = (recoveredValue190 - recoveredValue191);
            if (recoveredValue188 < recoveredValue192) {
               recoveredValue141[recoveredValue186] = (byte)(0);
               int recoveredValue193 = recoveredValue141.length;
               int recoveredValue194 = (recoveredValue193 - recoveredValue186);
               int recoveredValue195 = (recoveredValue194 / 2);
               byte[] recoveredValue196 = new byte[recoveredValue195];
               byte[] recoveredValue197 = recoveredValue196;
               int recoveredValue198 = 0;
               int recoveredValue199 = (int)(recoveredValue198);
               int recoveredValue200 = (int)(0);
               looprecoveredValue201: while (true) {
                  int recoveredValue202 = recoveredValue197.length;
                  if (recoveredValue200 >= recoveredValue202) {
                     int recoveredValue203 = (recoveredValue184 - 1);
                     ((com.spire.presentation.packages.sprfkd)(this)).spr_u201C_ = recoveredValue203;
                     return (byte[])(recoveredValue197);
                  } else {
                     int recoveredValue204 = (2 * recoveredValue199);
                     int recoveredValue205 = (recoveredValue204 + recoveredValue186);
                     int recoveredValue206 = (recoveredValue205 + 1);
                     byte recoveredValue207 = recoveredValue141[recoveredValue206];
                     int recoveredValue208 = recoveredValue199 + (1);
                     recoveredValue197[recoveredValue199] = recoveredValue207;
                     int recoveredValue209 = (int)(recoveredValue208);
                     int recoveredValue210 = (int)(recoveredValue208);
                     recoveredValue199 = recoveredValue209;
                     recoveredValue200 = recoveredValue210;
                     continue looprecoveredValue201;
                  }
               }
            } else {
               byte[] recoveredValue211 = com.spire.presentation.packages.sprfkd.spr_u203C_;
               byte recoveredValue212 = recoveredValue141[recoveredValue187];
               int recoveredValue213 = (recoveredValue212 & 255);
               int recoveredValue214 = (recoveredValue213 >>> 4);
               byte recoveredValue215 = recoveredValue211[recoveredValue214];
               int recoveredValue216 = (recoveredValue215 << 4);
               byte[] recoveredValue217 = com.spire.presentation.packages.sprfkd.spr_u203C_;
               byte recoveredValue218 = recoveredValue141[recoveredValue187];
               int recoveredValue219 = (recoveredValue218 & 15);
               byte recoveredValue220 = recoveredValue217[recoveredValue219];
               int recoveredValue221 = (recoveredValue216 | recoveredValue220);
               int recoveredValue222 = recoveredValue221;
               int recoveredValue223 = (recoveredValue187 - 1);
               byte recoveredValue224 = recoveredValue141[recoveredValue223];
               int recoveredValue225 = (recoveredValue224 ^ recoveredValue222);
               int recoveredValue226 = (recoveredValue225 & 255);
               if (recoveredValue226 == 0) {
                  int recoveredValue227 = recoveredValue187 + (-2);
                  int recoveredValue228 = (int)(recoveredValue184);
                  int recoveredValue229 = (int)(recoveredValue185);
                  int recoveredValue230 = (int)(recoveredValue186);
                  int recoveredValue231 = (int)(recoveredValue227);
                  int recoveredValue232 = (int)(recoveredValue227);
                  recoveredValue184 = recoveredValue228;
                  recoveredValue185 = recoveredValue229;
                  recoveredValue186 = recoveredValue230;
                  recoveredValue187 = recoveredValue231;
                  recoveredValue188 = recoveredValue232;
                  continue looprecoveredValue189;
               } else {
                  if (recoveredValue185 != 0) {
                     com.spire.presentation.packages.sprpjd recoveredValue236 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprrbfa.spr_u2156__u201C_((java.lang.String)(("\\\u001cC\u0013Y\u001bQRA\u0001@\u001fFR\\\u001c\u0015\u0010Y\u001dV\u0019"))))));
                     throw recoveredValue236;
                  } else {
                     int recoveredValue237 = 1;
                     int recoveredValue238 = (recoveredValue187 - 1);
                     byte recoveredValue239 = recoveredValue141[recoveredValue238];
                     int recoveredValue240 = (recoveredValue239 ^ recoveredValue222);
                     int recoveredValue241 = (recoveredValue240 & 255);
                     int recoveredValue242 = recoveredValue241;
                     int recoveredValue243 = (recoveredValue187 - 1);
                     int recoveredValue244 = recoveredValue243;
                     int recoveredValue245 = recoveredValue187 + (-2);
                     int recoveredValue246 = (int)(recoveredValue242);
                     int recoveredValue247 = (int)(recoveredValue237);
                     int recoveredValue248 = (int)(recoveredValue244);
                     int recoveredValue249 = (int)(recoveredValue245);
                     int recoveredValue250 = (int)(recoveredValue245);
                     recoveredValue184 = recoveredValue246;
                     recoveredValue185 = recoveredValue247;
                     recoveredValue186 = recoveredValue248;
                     recoveredValue187 = recoveredValue249;
                     recoveredValue188 = recoveredValue250;
                     continue looprecoveredValue189;
                  }
               }
            }
         }
      }
   }

   private byte[] spr_u2591__u06E9_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprpjd {
      int recoveredValue0 = ((com.spire.presentation.packages.sprfkd)(this)).spr_u2031_;
      int recoveredValue1 = (recoveredValue0 + 7);
      int recoveredValue2 = (recoveredValue1 / 8);
      byte[] recoveredValue3 = new byte[recoveredValue2];
      byte[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprfkd)(this)).spr_u201C_;
      int recoveredValue6 = (recoveredValue5 + 1);
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = arg2;
      int recoveredValue9 = ((com.spire.presentation.packages.sprfkd)(this)).spr_u2031_;
      int recoveredValue10 = (recoveredValue9 + 13);
      int recoveredValue11 = (recoveredValue10 / 16);
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = 0;
      int recoveredValue14 = (int)(recoveredValue13);
      int recoveredValue15 = (int)(0);
      looprecoveredValue16: while (true) {
         if (recoveredValue15 >= recoveredValue12) {
            int recoveredValue17 = recoveredValue4.length;
            int recoveredValue18 = (2 * recoveredValue12);
            int recoveredValue19 = (recoveredValue17 - recoveredValue18);
            int recoveredValue20 = recoveredValue19;
            int recoveredValue21 = (int)(recoveredValue20);
            int recoveredValue22 = (int)(recoveredValue19);
            looprecoveredValue23: while (true) {
               int recoveredValue24 = recoveredValue4.length;
               if (recoveredValue22 == recoveredValue24) {
                  int recoveredValue25 = recoveredValue4.length;
                  int recoveredValue26 = (2 * recoveredValue8);
                  int recoveredValue27 = (recoveredValue25 - recoveredValue26);
                  byte recoveredValue28 = recoveredValue4[recoveredValue27];
                  int recoveredValue29 = (recoveredValue28 ^ recoveredValue7);
                  byte recoveredValue30 = (byte)(recoveredValue29);
                  recoveredValue4[recoveredValue27] = recoveredValue30;
                  int recoveredValue31 = recoveredValue4.length;
                  int recoveredValue32 = (recoveredValue31 - 1);
                  int recoveredValue33 = recoveredValue4.length;
                  int recoveredValue34 = (recoveredValue33 - 1);
                  byte recoveredValue35 = recoveredValue4[recoveredValue34];
                  int recoveredValue36 = (recoveredValue35 << 4);
                  int recoveredValue37 = (recoveredValue36 | 6);
                  byte recoveredValue38 = (byte)(recoveredValue37);
                  recoveredValue4[recoveredValue32] = recoveredValue38;
                  int recoveredValue39 = ((com.spire.presentation.packages.sprfkd)(this)).spr_u2031_;
                  int recoveredValue40 = (recoveredValue39 - 1);
                  int recoveredValue41 = (recoveredValue40 % 8);
                  int recoveredValue42 = (8 - recoveredValue41);
                  int recoveredValue43 = recoveredValue42;
                  int recoveredValue44 = 0;
                  if (recoveredValue43 == 8) {
                     recoveredValue4[0] = (byte)(0);
                     byte recoveredValue45 = recoveredValue4[1];
                     int recoveredValue46 = (recoveredValue45 | 128);
                     byte recoveredValue47 = (byte)(recoveredValue46);
                     recoveredValue4[1] = recoveredValue47;
                     int recoveredValue48 = 1;
                     com.spire.presentation.packages.sprh recoveredValue49 = ((com.spire.presentation.packages.sprfkd)(this)).spr_u2019_;
                     int recoveredValue50 = recoveredValue4.length;
                     int recoveredValue51 = (recoveredValue50 - recoveredValue48);
                     byte[] recoveredValue52 = ((com.spire.presentation.packages.sprh)(recoveredValue49)).spr_u250A_((byte[])(recoveredValue4), (int)(recoveredValue48), (int)(recoveredValue51));
                     return (byte[])(recoveredValue52);
                  } else {
                     byte recoveredValue53 = recoveredValue4[0];
                     int recoveredValue54 = (255 >>> recoveredValue43);
                     int recoveredValue55 = (recoveredValue53 & recoveredValue54);
                     byte recoveredValue56 = (byte)(recoveredValue55);
                     recoveredValue4[0] = recoveredValue56;
                     byte recoveredValue57 = recoveredValue4[0];
                     int recoveredValue58 = (128 >>> recoveredValue43);
                     int recoveredValue59 = (recoveredValue57 | recoveredValue58);
                     byte recoveredValue60 = (byte)(recoveredValue59);
                     recoveredValue4[0] = recoveredValue60;
                     com.spire.presentation.packages.sprh recoveredValue61 = ((com.spire.presentation.packages.sprfkd)(this)).spr_u2019_;
                     int recoveredValue62 = recoveredValue4.length;
                     int recoveredValue63 = (recoveredValue62 - recoveredValue44);
                     byte[] recoveredValue64 = ((com.spire.presentation.packages.sprh)(recoveredValue61)).spr_u250A_((byte[])(recoveredValue4), (int)(recoveredValue44), (int)(recoveredValue63));
                     return (byte[])(recoveredValue64);
                  }
               } else {
                  int recoveredValue65 = recoveredValue4.length;
                  int recoveredValue66 = (recoveredValue65 - recoveredValue12);
                  int recoveredValue67 = (recoveredValue21 / 2);
                  int recoveredValue68 = (recoveredValue66 + recoveredValue67);
                  byte recoveredValue69 = recoveredValue4[recoveredValue68];
                  byte recoveredValue70 = recoveredValue69;
                  byte[] recoveredValue71 = com.spire.presentation.packages.sprfkd.spr_u203C_;
                  int recoveredValue72 = (recoveredValue70 & 255);
                  int recoveredValue73 = (recoveredValue72 >>> 4);
                  byte recoveredValue74 = recoveredValue71[recoveredValue73];
                  int recoveredValue75 = (recoveredValue74 << 4);
                  byte[] recoveredValue76 = com.spire.presentation.packages.sprfkd.spr_u203C_;
                  int recoveredValue77 = (recoveredValue70 & 15);
                  byte recoveredValue78 = recoveredValue76[recoveredValue77];
                  int recoveredValue79 = (recoveredValue75 | recoveredValue78);
                  byte recoveredValue80 = (byte)(recoveredValue79);
                  recoveredValue4[recoveredValue21] = recoveredValue80;
                  int recoveredValue81 = (recoveredValue21 + 1);
                  int recoveredValue82 = recoveredValue21 + (2);
                  recoveredValue4[recoveredValue81] = recoveredValue70;
                  int recoveredValue83 = (int)(recoveredValue82);
                  int recoveredValue84 = (int)(recoveredValue82);
                  recoveredValue21 = recoveredValue83;
                  recoveredValue22 = recoveredValue84;
                  continue looprecoveredValue23;
               }
            }
         } else {
            int recoveredValue85 = (recoveredValue12 - recoveredValue8);
            if (recoveredValue14 <= recoveredValue85) {
               int recoveredValue86 = recoveredValue4.length;
               int recoveredValue87 = (recoveredValue14 + recoveredValue8);
               int recoveredValue88 = (recoveredValue86 - recoveredValue87);
               java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue4), (int)(recoveredValue88), (int)(recoveredValue8));
               int recoveredValue89 = (recoveredValue14 + recoveredValue8);
               int recoveredValue90 = recoveredValue89;
               int recoveredValue91 = (int)(recoveredValue90);
               int recoveredValue92 = (int)(recoveredValue89);
               recoveredValue14 = recoveredValue91;
               recoveredValue15 = recoveredValue92;
               continue looprecoveredValue16;
            } else {
               int recoveredValue93 = (arg1 + arg2);
               int recoveredValue94 = (recoveredValue12 - recoveredValue14);
               int recoveredValue95 = (recoveredValue93 - recoveredValue94);
               int recoveredValue96 = recoveredValue4.length;
               int recoveredValue97 = (recoveredValue96 - recoveredValue12);
               int recoveredValue98 = (recoveredValue12 - recoveredValue14);
               java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue95), (java.lang.Object)(recoveredValue4), (int)(recoveredValue97), (int)(recoveredValue98));
               int recoveredValue99 = (recoveredValue14 + recoveredValue8);
               int recoveredValue100 = recoveredValue99;
               int recoveredValue101 = (int)(recoveredValue100);
               int recoveredValue102 = (int)(recoveredValue99);
               recoveredValue14 = recoveredValue101;
               recoveredValue15 = recoveredValue102;
               continue looprecoveredValue16;
            }
         }
      }
   }

   private static byte[] spr_u2500__u21A1_(java.math.BigInteger arg0) {
      byte[] recoveredValue0 = ((java.math.BigInteger)(arg0)).toByteArray();
      byte[] recoveredValue1 = recoveredValue0;
      byte recoveredValue2 = recoveredValue0[0];
      if (recoveredValue2 != 0) {
         return (byte[])(recoveredValue1);
      } else {
         int recoveredValue3 = recoveredValue1.length;
         int recoveredValue4 = (recoveredValue3 - 1);
         byte[] recoveredValue5 = new byte[recoveredValue4];
         byte[] recoveredValue6 = recoveredValue5;
         int recoveredValue7 = recoveredValue6.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(1), (java.lang.Object)(recoveredValue6), (int)(0), (int)(recoveredValue7));
         return (byte[])(recoveredValue6);
      }
   }
}
