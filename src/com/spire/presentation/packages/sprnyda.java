package com.spire.presentation.packages;

import java.awt.image.WritableRaster;

public class sprnyda extends sprftda {
   public sprnyda(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }

   @Override
   public sprdrda spr_u2504__u2121_/* $VF was: spr┄℡ */(byte[] abyte) {
      return new spriyda(this.spr_u2026_, this.spr_u201C_, abyte);
   }

   @Override
   public void spr_u2501__u2121_() {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprnyda)(this)).spr_u2557__u2121_();
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
      int recoveredValue3 = (recoveredValue2 % 2);
      if (recoveredValue3 != 0) {
         java.awt.image.WritableRaster recoveredValue4 = ((com.spire.presentation.packages.sprnyda)(this)).spr_u2327__u2120_();
         java.awt.image.WritableRaster recoveredValue5 = recoveredValue4;
         com.spire.presentation.packages.sprdrda recoveredValue6 = ((com.spire.presentation.packages.sprnyda)(this)).spr_u2504__u2121_((byte[])(recoveredValue1));
         com.spire.presentation.packages.sprdrda recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.spruxda recoveredValue13 = new com.spire.presentation.packages.spruxda((int)((((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_)), (int)((((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_)), (int)((((com.spire.presentation.packages.sprgwda)(this)).spr_u2026_)), (int)((((com.spire.presentation.packages.sprgwda)(this)).spr_u2018_)), (com.spire.presentation.packages.sprdrda)(recoveredValue7));
         com.spire.presentation.packages.spruxda recoveredValue14 = recoveredValue13;
         com.spire.presentation.packages.sprqtda recoveredValue16 = new com.spire.presentation.packages.sprqtda((com.spire.presentation.packages.sprnyda)(this), (java.awt.image.WritableRaster)(recoveredValue5));
         ((com.spire.presentation.packages.spruxda)(recoveredValue14)).spr_u21C6__u2120_((com.spire.presentation.packages.sprgka)(recoveredValue16));
         return;
      } else {
         this.spr_u3004__u2122_((byte[])(recoveredValue1));
         return;
      }
   }

   @Override
   public int spr_u00B6__u2121_/* $VF was: spr¶℡ */(int i) {
      return sprcmja.spr_u201D_[i];
   }

   private void spr_u3004__u2122_(byte[] arg0) {
      java.awt.image.DataBuffer recoveredValue0 = ((com.spire.presentation.packages.sprnyda)(this)).spr_u2508__u2121_();
      java.awt.image.DataBufferByte recoveredValue1 = (java.awt.image.DataBufferByte)(recoveredValue0);
      byte[] recoveredValue2 = ((java.awt.image.DataBufferByte)(recoveredValue1)).getData();
      byte[] recoveredValue3 = recoveredValue2;
      java.awt.image.BufferedImage recoveredValue4 = ((com.spire.presentation.packages.sprnyda)(this)).spr_u2514__u2121_();
      int recoveredValue5 = ((java.awt.image.BufferedImage)(recoveredValue4)).getWidth();
      float recoveredValue6 = (float)(recoveredValue5);
      float recoveredValue7 = (recoveredValue6 / 2.0F);
      double recoveredValue8 = (double)(recoveredValue7);
      double recoveredValue9 = java.lang.Math.ceil((double)(recoveredValue8));
      int recoveredValue10 = (int)(recoveredValue9);
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u2026_;
      float recoveredValue13 = (float)(recoveredValue12);
      float recoveredValue14 = (recoveredValue13 / 2.0F);
      double recoveredValue15 = (double)(recoveredValue14);
      double recoveredValue16 = java.lang.Math.ceil((double)(recoveredValue15));
      int recoveredValue17 = (int)(recoveredValue16);
      int recoveredValue18 = recoveredValue17;
      int recoveredValue19 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u2026_;
      int recoveredValue20 = (recoveredValue19 % 2);
      if (recoveredValue20 == 0) {
         int recoveredValue21 = 0;
         int recoveredValue22 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
         int recoveredValue23 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u2026_;
         int recoveredValue24 = (recoveredValue22 + recoveredValue23);
         java.awt.image.BufferedImage recoveredValue25 = ((com.spire.presentation.packages.sprnyda)(this)).spr_u2514__u2121_();
         int recoveredValue26 = ((java.awt.image.BufferedImage)(recoveredValue25)).getWidth();
         if (recoveredValue24 < recoveredValue26) {
            int recoveredValue27 = 0;
            int recoveredValue28 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
            int recoveredValue29 = (recoveredValue28 / 2);
            int recoveredValue30 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
            int recoveredValue31 = (recoveredValue30 * recoveredValue11);
            int recoveredValue32 = (recoveredValue29 + recoveredValue31);
            int recoveredValue33 = recoveredValue32;
            int recoveredValue34 = 0;
            int recoveredValue35 = 0;
            int recoveredValue36 = (int)(recoveredValue33);
            int recoveredValue37 = (int)(recoveredValue34);
            int recoveredValue38 = (int)(recoveredValue35);
            int recoveredValue39 = (int)(0);
            looprecoveredValue40: while (true) {
               int recoveredValue41 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u2018_;
               if (recoveredValue39 >= recoveredValue41) {
                  return;
               } else {
                  if (recoveredValue21 == 0) {
                     java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue37), (java.lang.Object)(recoveredValue3), (int)(recoveredValue36), (int)(recoveredValue18));
                     int recoveredValue42 = (recoveredValue36 + recoveredValue11);
                     int recoveredValue43 = recoveredValue42;
                     int recoveredValue44 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u201C_;
                     int recoveredValue45 = recoveredValue38 + (1);
                     int recoveredValue46 = (recoveredValue44 + recoveredValue18);
                     int recoveredValue47 = (recoveredValue37 + recoveredValue46);
                     int recoveredValue48 = recoveredValue47;
                     int recoveredValue49 = (int)(recoveredValue43);
                     int recoveredValue50 = (int)(recoveredValue48);
                     int recoveredValue51 = (int)(recoveredValue45);
                     int recoveredValue52 = (int)(recoveredValue45);
                     recoveredValue36 = recoveredValue49;
                     recoveredValue37 = recoveredValue50;
                     recoveredValue38 = recoveredValue51;
                     recoveredValue39 = recoveredValue52;
                     continue looprecoveredValue40;
                  } else {
                     if (recoveredValue27 == 0) {
                        int recoveredValue53 = (recoveredValue18 - 1);
                        java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue37), (java.lang.Object)(recoveredValue3), (int)(recoveredValue36), (int)(recoveredValue53));
                        int recoveredValue54 = (recoveredValue36 + recoveredValue18);
                        int recoveredValue55 = (recoveredValue54 - 1);
                        int recoveredValue56 = recoveredValue55;
                        int recoveredValue57 = (recoveredValue37 + recoveredValue18);
                        int recoveredValue58 = (recoveredValue57 - 1);
                        byte recoveredValue59 = arg0[recoveredValue58];
                        byte recoveredValue60 = recoveredValue59;
                        byte recoveredValue61 = recoveredValue3[recoveredValue56];
                        int recoveredValue62 = (recoveredValue60 & 240);
                        byte recoveredValue63 = (byte)(recoveredValue62);
                        int recoveredValue64 = (recoveredValue61 | recoveredValue63);
                        byte recoveredValue65 = (byte)(recoveredValue64);
                        recoveredValue3[recoveredValue56] = recoveredValue65;
                        int recoveredValue66 = (recoveredValue36 + recoveredValue11);
                        int recoveredValue67 = recoveredValue66;
                        int recoveredValue68 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u201C_;
                        int recoveredValue69 = recoveredValue38 + (1);
                        int recoveredValue70 = (recoveredValue68 + recoveredValue18);
                        int recoveredValue71 = (recoveredValue37 + recoveredValue70);
                        int recoveredValue72 = recoveredValue71;
                        int recoveredValue73 = (int)(recoveredValue67);
                        int recoveredValue74 = (int)(recoveredValue72);
                        int recoveredValue75 = (int)(recoveredValue69);
                        int recoveredValue76 = (int)(recoveredValue69);
                        recoveredValue36 = recoveredValue73;
                        recoveredValue37 = recoveredValue74;
                        recoveredValue38 = recoveredValue75;
                        recoveredValue39 = recoveredValue76;
                        continue looprecoveredValue40;
                     } else {
                        java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue37), (java.lang.Object)(recoveredValue3), (int)(recoveredValue36), (int)(recoveredValue18));
                        int recoveredValue77 = (recoveredValue36 + recoveredValue11);
                        int recoveredValue78 = recoveredValue77;
                        int recoveredValue79 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u201C_;
                        int recoveredValue80 = recoveredValue38 + (1);
                        int recoveredValue81 = (recoveredValue79 + recoveredValue18);
                        int recoveredValue82 = (recoveredValue37 + recoveredValue81);
                        int recoveredValue83 = recoveredValue82;
                        int recoveredValue84 = (int)(recoveredValue78);
                        int recoveredValue85 = (int)(recoveredValue83);
                        int recoveredValue86 = (int)(recoveredValue80);
                        int recoveredValue87 = (int)(recoveredValue80);
                        recoveredValue36 = recoveredValue84;
                        recoveredValue37 = recoveredValue85;
                        recoveredValue38 = recoveredValue86;
                        recoveredValue39 = recoveredValue87;
                        continue looprecoveredValue40;
                     }
                  }
               }
            }
         } else {
            int recoveredValue88 = 1;
            int recoveredValue89 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
            int recoveredValue90 = (recoveredValue89 / 2);
            int recoveredValue91 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
            int recoveredValue92 = (recoveredValue91 * recoveredValue11);
            int recoveredValue93 = (recoveredValue90 + recoveredValue92);
            int recoveredValue94 = recoveredValue93;
            int recoveredValue95 = 0;
            int recoveredValue96 = 0;
            int recoveredValue97 = (int)(recoveredValue94);
            int recoveredValue98 = (int)(recoveredValue95);
            int recoveredValue99 = (int)(recoveredValue96);
            int recoveredValue100 = (int)(0);
            looprecoveredValue101: while (true) {
               int recoveredValue102 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u2018_;
               if (recoveredValue100 >= recoveredValue102) {
                  return;
               } else {
                  if (recoveredValue21 == 0) {
                     java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue98), (java.lang.Object)(recoveredValue3), (int)(recoveredValue97), (int)(recoveredValue18));
                     int recoveredValue103 = (recoveredValue97 + recoveredValue11);
                     int recoveredValue104 = recoveredValue103;
                     int recoveredValue105 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u201C_;
                     int recoveredValue106 = recoveredValue99 + (1);
                     int recoveredValue107 = (recoveredValue105 + recoveredValue18);
                     int recoveredValue108 = (recoveredValue98 + recoveredValue107);
                     int recoveredValue109 = recoveredValue108;
                     int recoveredValue110 = (int)(recoveredValue104);
                     int recoveredValue111 = (int)(recoveredValue109);
                     int recoveredValue112 = (int)(recoveredValue106);
                     int recoveredValue113 = (int)(recoveredValue106);
                     recoveredValue97 = recoveredValue110;
                     recoveredValue98 = recoveredValue111;
                     recoveredValue99 = recoveredValue112;
                     recoveredValue100 = recoveredValue113;
                     continue looprecoveredValue101;
                  } else {
                     if (recoveredValue88 == 0) {
                        int recoveredValue114 = (recoveredValue18 - 1);
                        java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue98), (java.lang.Object)(recoveredValue3), (int)(recoveredValue97), (int)(recoveredValue114));
                        int recoveredValue115 = (recoveredValue97 + recoveredValue18);
                        int recoveredValue116 = (recoveredValue115 - 1);
                        int recoveredValue117 = recoveredValue116;
                        int recoveredValue118 = (recoveredValue98 + recoveredValue18);
                        int recoveredValue119 = (recoveredValue118 - 1);
                        byte recoveredValue120 = arg0[recoveredValue119];
                        byte recoveredValue121 = recoveredValue120;
                        byte recoveredValue122 = recoveredValue3[recoveredValue117];
                        int recoveredValue123 = (recoveredValue121 & 240);
                        byte recoveredValue124 = (byte)(recoveredValue123);
                        int recoveredValue125 = (recoveredValue122 | recoveredValue124);
                        byte recoveredValue126 = (byte)(recoveredValue125);
                        recoveredValue3[recoveredValue117] = recoveredValue126;
                        int recoveredValue127 = (recoveredValue97 + recoveredValue11);
                        int recoveredValue128 = recoveredValue127;
                        int recoveredValue129 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u201C_;
                        int recoveredValue130 = recoveredValue99 + (1);
                        int recoveredValue131 = (recoveredValue129 + recoveredValue18);
                        int recoveredValue132 = (recoveredValue98 + recoveredValue131);
                        int recoveredValue133 = recoveredValue132;
                        int recoveredValue134 = (int)(recoveredValue128);
                        int recoveredValue135 = (int)(recoveredValue133);
                        int recoveredValue136 = (int)(recoveredValue130);
                        int recoveredValue137 = (int)(recoveredValue130);
                        recoveredValue97 = recoveredValue134;
                        recoveredValue98 = recoveredValue135;
                        recoveredValue99 = recoveredValue136;
                        recoveredValue100 = recoveredValue137;
                        continue looprecoveredValue101;
                     } else {
                        java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue98), (java.lang.Object)(recoveredValue3), (int)(recoveredValue97), (int)(recoveredValue18));
                        int recoveredValue138 = (recoveredValue97 + recoveredValue11);
                        int recoveredValue139 = recoveredValue138;
                        int recoveredValue140 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u201C_;
                        int recoveredValue141 = recoveredValue99 + (1);
                        int recoveredValue142 = (recoveredValue140 + recoveredValue18);
                        int recoveredValue143 = (recoveredValue98 + recoveredValue142);
                        int recoveredValue144 = recoveredValue143;
                        int recoveredValue145 = (int)(recoveredValue139);
                        int recoveredValue146 = (int)(recoveredValue144);
                        int recoveredValue147 = (int)(recoveredValue141);
                        int recoveredValue148 = (int)(recoveredValue141);
                        recoveredValue97 = recoveredValue145;
                        recoveredValue98 = recoveredValue146;
                        recoveredValue99 = recoveredValue147;
                        recoveredValue100 = recoveredValue148;
                        continue looprecoveredValue101;
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue149 = 1;
         int recoveredValue150 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
         int recoveredValue151 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u2026_;
         int recoveredValue152 = (recoveredValue150 + recoveredValue151);
         java.awt.image.BufferedImage recoveredValue153 = ((com.spire.presentation.packages.sprnyda)(this)).spr_u2514__u2121_();
         int recoveredValue154 = ((java.awt.image.BufferedImage)(recoveredValue153)).getWidth();
         if (recoveredValue152 < recoveredValue154) {
            int recoveredValue155 = 0;
            int recoveredValue156 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
            int recoveredValue157 = (recoveredValue156 / 2);
            int recoveredValue158 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
            int recoveredValue159 = (recoveredValue158 * recoveredValue11);
            int recoveredValue160 = (recoveredValue157 + recoveredValue159);
            int recoveredValue161 = recoveredValue160;
            int recoveredValue162 = 0;
            int recoveredValue163 = 0;
            int recoveredValue164 = (int)(recoveredValue161);
            int recoveredValue165 = (int)(recoveredValue162);
            int recoveredValue166 = (int)(recoveredValue163);
            int recoveredValue167 = (int)(0);
            looprecoveredValue168: while (true) {
               int recoveredValue169 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u2018_;
               if (recoveredValue167 >= recoveredValue169) {
                  return;
               } else {
                  if (recoveredValue149 == 0) {
                     java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue165), (java.lang.Object)(recoveredValue3), (int)(recoveredValue164), (int)(recoveredValue18));
                     int recoveredValue170 = (recoveredValue164 + recoveredValue11);
                     int recoveredValue171 = recoveredValue170;
                     int recoveredValue172 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u201C_;
                     int recoveredValue173 = recoveredValue166 + (1);
                     int recoveredValue174 = (recoveredValue172 + recoveredValue18);
                     int recoveredValue175 = (recoveredValue165 + recoveredValue174);
                     int recoveredValue176 = recoveredValue175;
                     int recoveredValue177 = (int)(recoveredValue171);
                     int recoveredValue178 = (int)(recoveredValue176);
                     int recoveredValue179 = (int)(recoveredValue173);
                     int recoveredValue180 = (int)(recoveredValue173);
                     recoveredValue164 = recoveredValue177;
                     recoveredValue165 = recoveredValue178;
                     recoveredValue166 = recoveredValue179;
                     recoveredValue167 = recoveredValue180;
                     continue looprecoveredValue168;
                  } else {
                     if (recoveredValue155 == 0) {
                        int recoveredValue181 = (recoveredValue18 - 1);
                        java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue165), (java.lang.Object)(recoveredValue3), (int)(recoveredValue164), (int)(recoveredValue181));
                        int recoveredValue182 = (recoveredValue164 + recoveredValue18);
                        int recoveredValue183 = (recoveredValue182 - 1);
                        int recoveredValue184 = recoveredValue183;
                        int recoveredValue185 = (recoveredValue165 + recoveredValue18);
                        int recoveredValue186 = (recoveredValue185 - 1);
                        byte recoveredValue187 = arg0[recoveredValue186];
                        byte recoveredValue188 = recoveredValue187;
                        byte recoveredValue189 = recoveredValue3[recoveredValue184];
                        int recoveredValue190 = (recoveredValue188 & 240);
                        byte recoveredValue191 = (byte)(recoveredValue190);
                        int recoveredValue192 = (recoveredValue189 | recoveredValue191);
                        byte recoveredValue193 = (byte)(recoveredValue192);
                        recoveredValue3[recoveredValue184] = recoveredValue193;
                        int recoveredValue194 = (recoveredValue164 + recoveredValue11);
                        int recoveredValue195 = recoveredValue194;
                        int recoveredValue196 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u201C_;
                        int recoveredValue197 = recoveredValue166 + (1);
                        int recoveredValue198 = (recoveredValue196 + recoveredValue18);
                        int recoveredValue199 = (recoveredValue165 + recoveredValue198);
                        int recoveredValue200 = recoveredValue199;
                        int recoveredValue201 = (int)(recoveredValue195);
                        int recoveredValue202 = (int)(recoveredValue200);
                        int recoveredValue203 = (int)(recoveredValue197);
                        int recoveredValue204 = (int)(recoveredValue197);
                        recoveredValue164 = recoveredValue201;
                        recoveredValue165 = recoveredValue202;
                        recoveredValue166 = recoveredValue203;
                        recoveredValue167 = recoveredValue204;
                        continue looprecoveredValue168;
                     } else {
                        java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue165), (java.lang.Object)(recoveredValue3), (int)(recoveredValue164), (int)(recoveredValue18));
                        int recoveredValue205 = (recoveredValue164 + recoveredValue11);
                        int recoveredValue206 = recoveredValue205;
                        int recoveredValue207 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u201C_;
                        int recoveredValue208 = recoveredValue166 + (1);
                        int recoveredValue209 = (recoveredValue207 + recoveredValue18);
                        int recoveredValue210 = (recoveredValue165 + recoveredValue209);
                        int recoveredValue211 = recoveredValue210;
                        int recoveredValue212 = (int)(recoveredValue206);
                        int recoveredValue213 = (int)(recoveredValue211);
                        int recoveredValue214 = (int)(recoveredValue208);
                        int recoveredValue215 = (int)(recoveredValue208);
                        recoveredValue164 = recoveredValue212;
                        recoveredValue165 = recoveredValue213;
                        recoveredValue166 = recoveredValue214;
                        recoveredValue167 = recoveredValue215;
                        continue looprecoveredValue168;
                     }
                  }
               }
            }
         } else {
            int recoveredValue216 = 1;
            int recoveredValue217 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
            int recoveredValue218 = (recoveredValue217 / 2);
            int recoveredValue219 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
            int recoveredValue220 = (recoveredValue219 * recoveredValue11);
            int recoveredValue221 = (recoveredValue218 + recoveredValue220);
            int recoveredValue222 = recoveredValue221;
            int recoveredValue223 = 0;
            int recoveredValue224 = 0;
            int recoveredValue225 = (int)(recoveredValue222);
            int recoveredValue226 = (int)(recoveredValue223);
            int recoveredValue227 = (int)(recoveredValue224);
            int recoveredValue228 = (int)(0);
            looprecoveredValue229: while (true) {
               int recoveredValue230 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u2018_;
               if (recoveredValue228 >= recoveredValue230) {
                  return;
               } else {
                  if (recoveredValue149 == 0) {
                     java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue226), (java.lang.Object)(recoveredValue3), (int)(recoveredValue225), (int)(recoveredValue18));
                     int recoveredValue231 = (recoveredValue225 + recoveredValue11);
                     int recoveredValue232 = recoveredValue231;
                     int recoveredValue233 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u201C_;
                     int recoveredValue234 = recoveredValue227 + (1);
                     int recoveredValue235 = (recoveredValue233 + recoveredValue18);
                     int recoveredValue236 = (recoveredValue226 + recoveredValue235);
                     int recoveredValue237 = recoveredValue236;
                     int recoveredValue238 = (int)(recoveredValue232);
                     int recoveredValue239 = (int)(recoveredValue237);
                     int recoveredValue240 = (int)(recoveredValue234);
                     int recoveredValue241 = (int)(recoveredValue234);
                     recoveredValue225 = recoveredValue238;
                     recoveredValue226 = recoveredValue239;
                     recoveredValue227 = recoveredValue240;
                     recoveredValue228 = recoveredValue241;
                     continue looprecoveredValue229;
                  } else {
                     if (recoveredValue216 == 0) {
                        int recoveredValue242 = (recoveredValue18 - 1);
                        java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue226), (java.lang.Object)(recoveredValue3), (int)(recoveredValue225), (int)(recoveredValue242));
                        int recoveredValue243 = (recoveredValue225 + recoveredValue18);
                        int recoveredValue244 = (recoveredValue243 - 1);
                        int recoveredValue245 = recoveredValue244;
                        int recoveredValue246 = (recoveredValue226 + recoveredValue18);
                        int recoveredValue247 = (recoveredValue246 - 1);
                        byte recoveredValue248 = arg0[recoveredValue247];
                        byte recoveredValue249 = recoveredValue248;
                        byte recoveredValue250 = recoveredValue3[recoveredValue245];
                        int recoveredValue251 = (recoveredValue249 & 240);
                        byte recoveredValue252 = (byte)(recoveredValue251);
                        int recoveredValue253 = (recoveredValue250 | recoveredValue252);
                        byte recoveredValue254 = (byte)(recoveredValue253);
                        recoveredValue3[recoveredValue245] = recoveredValue254;
                        int recoveredValue255 = (recoveredValue225 + recoveredValue11);
                        int recoveredValue256 = recoveredValue255;
                        int recoveredValue257 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u201C_;
                        int recoveredValue258 = recoveredValue227 + (1);
                        int recoveredValue259 = (recoveredValue257 + recoveredValue18);
                        int recoveredValue260 = (recoveredValue226 + recoveredValue259);
                        int recoveredValue261 = recoveredValue260;
                        int recoveredValue262 = (int)(recoveredValue256);
                        int recoveredValue263 = (int)(recoveredValue261);
                        int recoveredValue264 = (int)(recoveredValue258);
                        int recoveredValue265 = (int)(recoveredValue258);
                        recoveredValue225 = recoveredValue262;
                        recoveredValue226 = recoveredValue263;
                        recoveredValue227 = recoveredValue264;
                        recoveredValue228 = recoveredValue265;
                        continue looprecoveredValue229;
                     } else {
                        java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue226), (java.lang.Object)(recoveredValue3), (int)(recoveredValue225), (int)(recoveredValue18));
                        int recoveredValue266 = (recoveredValue225 + recoveredValue11);
                        int recoveredValue267 = recoveredValue266;
                        int recoveredValue268 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u201C_;
                        int recoveredValue269 = recoveredValue227 + (1);
                        int recoveredValue270 = (recoveredValue268 + recoveredValue18);
                        int recoveredValue271 = (recoveredValue226 + recoveredValue270);
                        int recoveredValue272 = recoveredValue271;
                        int recoveredValue273 = (int)(recoveredValue267);
                        int recoveredValue274 = (int)(recoveredValue272);
                        int recoveredValue275 = (int)(recoveredValue269);
                        int recoveredValue276 = (int)(recoveredValue269);
                        recoveredValue225 = recoveredValue273;
                        recoveredValue226 = recoveredValue274;
                        recoveredValue227 = recoveredValue275;
                        recoveredValue228 = recoveredValue276;
                        continue looprecoveredValue229;
                     }
                  }
               }
            }
         }
      }
   }
}
