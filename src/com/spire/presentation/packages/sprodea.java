package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;

public class sprodea extends sprqiea {
   @Override
   public void spr_u2501__u2121_/* $VF was: spr━℡ */() {
      DataBuffer databuffer = this.spr_u2508__u2121_/* $VF was: spr┈℡ */();
      byte[] abyte = this.spr_u2557__u2121_/* $VF was: spr╗℡ */();
      int i = 0;
      int j = this.spr_u258F__u2121_/* $VF was: spr▏℡ */();
      int k = this.spr_u2536__u2121_/* $VF was: spr┶℡ */();

      int l;
      for (int k2 = l = 0; k2 < this.spr_u2018_; k2 = l) {
         int i1;
         for (int j2 = i1 = 0; j2 < this.spr_u2026_; j2 = i1) {
            int j1 = (abyte[i + 1] & 255) << 8 | abyte[i] & 255;
            int k1 = (abyte[i + 3] & 255) << 8 | abyte[i + 2] & 255;
            int l1 = (abyte[i + 5] & 255) << 8 | abyte[i + 4] & 255;
            int i2 = (abyte[i + 7] & 255) << 8 | abyte[i + 6] & 255;
            databuffer.setElem(j, l1);
            databuffer.setElem(++j, k1);
            databuffer.setElem(++j, j1);
            j++;
            i1++;
            databuffer.setElem(j, i2);
            i += 8;
            j++;
         }

         i += this.spr_u201C_;
         l++;
         j += k;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u233C__u2120_() {
      java.awt.image.BufferedImage recoveredValue0 = ((com.spire.presentation.packages.sprodea)(this)).spr_u2514__u2121_();
      java.awt.image.BufferedImage recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprodea)(this)).spr_u2557__u2121_();
      byte[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue4);
      int recoveredValue7 = (int)(recoveredValue5);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u2018_;
         if (recoveredValue8 >= recoveredValue10) {
            return;
         } else {
            int recoveredValue11 = 0;
            int recoveredValue12 = (int)(recoveredValue6);
            int recoveredValue13 = (int)(recoveredValue11);
            int recoveredValue14 = (int)(0);
            looprecoveredValue15: while (true) {
               int recoveredValue16 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u2026_;
               if (recoveredValue14 >= recoveredValue16) {
                  int recoveredValue17 = recoveredValue7 + (1);
                  int recoveredValue18 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u201C_;
                  int recoveredValue19 = (recoveredValue12 + recoveredValue18);
                  int recoveredValue20 = recoveredValue19;
                  int recoveredValue21 = (int)(recoveredValue20);
                  int recoveredValue22 = (int)(recoveredValue17);
                  int recoveredValue23 = (int)(recoveredValue17);
                  recoveredValue6 = recoveredValue21;
                  recoveredValue7 = recoveredValue22;
                  recoveredValue8 = recoveredValue23;
                  continue looprecoveredValue9;
               } else {
                  int recoveredValue24 = 0;
                  int recoveredValue25 = this.spr_u222D__u2121_((byte[])(recoveredValue3), (int)(recoveredValue12));
                  int recoveredValue26 = recoveredValue25;
                  long recoveredValue693;
                  int recoveredValue694;
                  int recoveredValue695;
                  int recoveredValue696;
                  tryExitrecoveredValue27: {
            try {
                     int recoveredValue28 = (recoveredValue12 + 7);
                     byte recoveredValue29 = recoveredValue3[recoveredValue28];
                     int recoveredValue30 = (recoveredValue29 << 24);
                     int recoveredValue31 = (recoveredValue12 + 6);
                     byte recoveredValue32 = recoveredValue3[recoveredValue31];
                     int recoveredValue33 = (recoveredValue32 << 16);
                     int recoveredValue34 = (recoveredValue30 | recoveredValue33);
                     int recoveredValue35 = (recoveredValue12 + 5);
                     byte recoveredValue36 = recoveredValue3[recoveredValue35];
                     int recoveredValue37 = (recoveredValue36 << 8);
                     int recoveredValue38 = (recoveredValue34 | recoveredValue37);
                     int recoveredValue39 = (recoveredValue12 + 4);
                     byte recoveredValue40 = recoveredValue3[recoveredValue39];
                     int recoveredValue41 = (recoveredValue40 & 255);
                     int recoveredValue42 = (recoveredValue38 | recoveredValue41);
                     long recoveredValue43 = (long)(recoveredValue42);
                     long recoveredValue44 = recoveredValue43;
                     int recoveredValue45 = com.spire.presentation.packages.sprpdga.spr_u2158__u2046__uFEFF__u2014_((long)(recoveredValue43));
                     int recoveredValue46 = recoveredValue45;
                     int recoveredValue47 = (recoveredValue45 >> 8);
                     int recoveredValue48 = (recoveredValue47 & 255);
                     int recoveredValue49 = recoveredValue48;
                     int recoveredValue50 = (recoveredValue46 & 255);
                     int recoveredValue51 = recoveredValue50;
                     recoveredValue693 = (long)(recoveredValue44);
            recoveredValue694 = (int)(recoveredValue49);
            recoveredValue695 = (int)(recoveredValue51);
            recoveredValue696 = (int)(recoveredValue46);
                     break tryExitrecoveredValue27;
                  } catch (java.lang.IllegalStateException recoveredValue53) {
                     int recoveredValue54 = recoveredValue26;
                     int recoveredValue55 = (recoveredValue12 + 5);
                     byte recoveredValue56 = recoveredValue3[recoveredValue55];
                     int recoveredValue57 = (recoveredValue56 & 255);
                     int recoveredValue58 = (recoveredValue57 << 8);
                     int recoveredValue59 = (recoveredValue12 + 4);
                     byte recoveredValue60 = recoveredValue3[recoveredValue59];
                     int recoveredValue61 = (recoveredValue60 & 255);
                     int recoveredValue62 = (recoveredValue58 | recoveredValue61);
                     byte recoveredValue63 = com.spire.presentation.packages.sprpdga.spr_u2019__u00A9__uFEFF__u2014_((int)(recoveredValue62));
                     int recoveredValue64 = (recoveredValue63 & 255);
                     int recoveredValue65 = recoveredValue64;
                     if (recoveredValue26 == 0) {
                        long recoveredValue285;
                        int recoveredValue286;
                        int recoveredValue287;
                        tryExitrecoveredValue66: {
                  try {
                           int recoveredValue67 = (recoveredValue12 + 7);
                           byte recoveredValue68 = recoveredValue3[recoveredValue67];
                           int recoveredValue69 = (recoveredValue68 << 24);
                           int recoveredValue70 = (recoveredValue12 + 6);
                           byte recoveredValue71 = recoveredValue3[recoveredValue70];
                           int recoveredValue72 = (recoveredValue71 << 16);
                           int recoveredValue73 = (recoveredValue69 | recoveredValue72);
                           int recoveredValue74 = (recoveredValue12 + 3);
                           byte recoveredValue75 = recoveredValue3[recoveredValue74];
                           int recoveredValue76 = (recoveredValue75 << 8);
                           int recoveredValue77 = (recoveredValue73 | recoveredValue76);
                           int recoveredValue78 = (recoveredValue12 + 2);
                           byte recoveredValue79 = recoveredValue3[recoveredValue78];
                           int recoveredValue80 = (recoveredValue79 & 255);
                           int recoveredValue81 = (recoveredValue77 | recoveredValue80);
                           long recoveredValue82 = (long)(recoveredValue81);
                           long recoveredValue83 = recoveredValue82;
                           int recoveredValue84 = com.spire.presentation.packages.sprpdga.spr_u2158__u2046__uFEFF__u2014_((long)(recoveredValue82));
                           int recoveredValue85 = recoveredValue84;
                           int recoveredValue86 = (recoveredValue84 & 255);
                           int recoveredValue87 = recoveredValue86;
                           recoveredValue285 = (long)(recoveredValue83);
                  recoveredValue286 = (int)(recoveredValue87);
                  recoveredValue287 = (int)(recoveredValue85);
                           break tryExitrecoveredValue66;
                        } catch (java.lang.IllegalStateException recoveredValue89) {
                           int recoveredValue90 = recoveredValue26;
                           int recoveredValue91 = (recoveredValue12 + 3);
                           byte recoveredValue92 = recoveredValue3[recoveredValue91];
                           int recoveredValue93 = (recoveredValue92 & 255);
                           int recoveredValue94 = (recoveredValue93 << 8);
                           int recoveredValue95 = (recoveredValue12 + 2);
                           byte recoveredValue96 = recoveredValue3[recoveredValue95];
                           int recoveredValue97 = (recoveredValue96 & 255);
                           int recoveredValue98 = (recoveredValue94 | recoveredValue97);
                           byte recoveredValue99 = com.spire.presentation.packages.sprpdga.spr_u2019__u00A9__uFEFF__u2014_((int)(recoveredValue98));
                           int recoveredValue100 = (recoveredValue99 & 255);
                           int recoveredValue101 = recoveredValue100;
                           if (recoveredValue26 == 0) {
                              long recoveredValue173;
                              int recoveredValue174;
                              int recoveredValue175;
                              tryExitrecoveredValue102: {
                        try {
                                 int recoveredValue103 = (recoveredValue12 + 7);
                                 byte recoveredValue104 = recoveredValue3[recoveredValue103];
                                 int recoveredValue105 = (recoveredValue104 << 24);
                                 int recoveredValue106 = (recoveredValue12 + 6);
                                 byte recoveredValue107 = recoveredValue3[recoveredValue106];
                                 int recoveredValue108 = (recoveredValue107 << 16);
                                 int recoveredValue109 = (recoveredValue105 | recoveredValue108);
                                 int recoveredValue110 = (recoveredValue12 + 1);
                                 byte recoveredValue111 = recoveredValue3[recoveredValue110];
                                 int recoveredValue112 = (recoveredValue111 << 8);
                                 int recoveredValue113 = (recoveredValue109 | recoveredValue112);
                                 int recoveredValue114 = (recoveredValue12 + 0);
                                 byte recoveredValue115 = recoveredValue3[recoveredValue114];
                                 int recoveredValue116 = (recoveredValue115 & 255);
                                 int recoveredValue117 = (recoveredValue113 | recoveredValue116);
                                 long recoveredValue118 = (long)(recoveredValue117);
                                 long recoveredValue119 = recoveredValue118;
                                 int recoveredValue120 = com.spire.presentation.packages.sprpdga.spr_u2158__u2046__uFEFF__u2014_((long)(recoveredValue118));
                                 int recoveredValue121 = recoveredValue120;
                                 int recoveredValue122 = (recoveredValue120 & 255);
                                 int recoveredValue123 = recoveredValue122;
                                 recoveredValue173 = (long)(recoveredValue119);
                        recoveredValue174 = (int)(recoveredValue123);
                        recoveredValue175 = (int)(recoveredValue121);
                                 break tryExitrecoveredValue102;
                              } catch (java.lang.IllegalStateException recoveredValue125) {
                                 int recoveredValue126 = recoveredValue26;
                                 int recoveredValue127 = (recoveredValue12 + 1);
                                 byte recoveredValue128 = recoveredValue3[recoveredValue127];
                                 int recoveredValue129 = (recoveredValue128 & 255);
                                 int recoveredValue130 = (recoveredValue129 << 8);
                                 int recoveredValue131 = (recoveredValue12 + 0);
                                 byte recoveredValue132 = recoveredValue3[recoveredValue131];
                                 int recoveredValue133 = (recoveredValue132 & 255);
                                 int recoveredValue134 = (recoveredValue130 | recoveredValue133);
                                 byte recoveredValue135 = com.spire.presentation.packages.sprpdga.spr_u2019__u00A9__uFEFF__u2014_((int)(recoveredValue134));
                                 int recoveredValue136 = (recoveredValue135 & 255);
                                 int recoveredValue137 = recoveredValue136;
                                 if (recoveredValue26 == 0) {
                                    int recoveredValue138 = (recoveredValue126 << 24);
                                    int recoveredValue139 = (recoveredValue65 << 16);
                                    int recoveredValue140 = (recoveredValue138 | recoveredValue139);
                                    int recoveredValue141 = (recoveredValue101 << 8);
                                    int recoveredValue142 = (recoveredValue140 | recoveredValue141);
                                    int recoveredValue143 = (recoveredValue142 | recoveredValue137);
                                    int recoveredValue144 = recoveredValue143;
                                    int recoveredValue145 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                                    int recoveredValue146 = (recoveredValue145 + recoveredValue13);
                                    int recoveredValue147 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                                    int recoveredValue148 = recoveredValue12 + (8);
                                    int recoveredValue149 = (recoveredValue147 + recoveredValue7);
                                    ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue146), (int)(recoveredValue149), (int)(recoveredValue144));
                                    int recoveredValue150 = recoveredValue13 + (1);
                                    int recoveredValue151 = (int)(recoveredValue148);
                                    int recoveredValue152 = (int)(recoveredValue150);
                                    int recoveredValue153 = (int)(recoveredValue150);
                                    recoveredValue12 = recoveredValue151;
                                    recoveredValue13 = recoveredValue152;
                                    recoveredValue14 = recoveredValue153;
                                    continue looprecoveredValue15;
                                 } else {
                                    int recoveredValue154 = (recoveredValue137 * 255);
                                    int recoveredValue155 = (recoveredValue154 / recoveredValue26);
                                    int recoveredValue156 = recoveredValue155;
                                    int recoveredValue157 = (recoveredValue126 << 24);
                                    int recoveredValue158 = (recoveredValue65 << 16);
                                    int recoveredValue159 = (recoveredValue157 | recoveredValue158);
                                    int recoveredValue160 = (recoveredValue101 << 8);
                                    int recoveredValue161 = (recoveredValue159 | recoveredValue160);
                                    int recoveredValue162 = (recoveredValue161 | recoveredValue156);
                                    int recoveredValue163 = recoveredValue162;
                                    int recoveredValue164 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                                    int recoveredValue165 = (recoveredValue164 + recoveredValue13);
                                    int recoveredValue166 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                                    int recoveredValue167 = recoveredValue12 + (8);
                                    int recoveredValue168 = (recoveredValue166 + recoveredValue7);
                                    ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue165), (int)(recoveredValue168), (int)(recoveredValue163));
                                    int recoveredValue169 = recoveredValue13 + (1);
                                    int recoveredValue170 = (int)(recoveredValue167);
                                    int recoveredValue171 = (int)(recoveredValue169);
                                    int recoveredValue172 = (int)(recoveredValue169);
                                    recoveredValue12 = recoveredValue170;
                                    recoveredValue13 = recoveredValue171;
                                    recoveredValue14 = recoveredValue172;
                                    continue looprecoveredValue15;
                                 }
                              }
                              }
                              int recoveredValue176 = (recoveredValue90 << 24);
                              int recoveredValue177 = (recoveredValue65 << 16);
                              int recoveredValue178 = (recoveredValue176 | recoveredValue177);
                              int recoveredValue179 = (recoveredValue101 << 8);
                              int recoveredValue180 = (recoveredValue178 | recoveredValue179);
                              int recoveredValue181 = (recoveredValue180 | recoveredValue174);
                              int recoveredValue182 = recoveredValue181;
                              int recoveredValue183 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                              int recoveredValue184 = (recoveredValue183 + recoveredValue13);
                              int recoveredValue185 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                              int recoveredValue186 = recoveredValue12 + (8);
                              int recoveredValue187 = (recoveredValue185 + recoveredValue7);
                              ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue184), (int)(recoveredValue187), (int)(recoveredValue182));
                              int recoveredValue188 = recoveredValue13 + (1);
                              int recoveredValue189 = (int)(recoveredValue186);
                              int recoveredValue190 = (int)(recoveredValue188);
                              int recoveredValue191 = (int)(recoveredValue188);
                              recoveredValue12 = recoveredValue189;
                              recoveredValue13 = recoveredValue190;
                              recoveredValue14 = recoveredValue191;
                              continue looprecoveredValue15;
                           } else {
                              int recoveredValue192 = (recoveredValue101 * 255);
                              int recoveredValue193 = (recoveredValue192 / recoveredValue26);
                              int recoveredValue194 = recoveredValue193;
                              long recoveredValue266;
                              int recoveredValue267;
                              int recoveredValue268;
                              tryExitrecoveredValue195: {
                        try {
                                 int recoveredValue196 = (recoveredValue12 + 7);
                                 byte recoveredValue197 = recoveredValue3[recoveredValue196];
                                 int recoveredValue198 = (recoveredValue197 << 24);
                                 int recoveredValue199 = (recoveredValue12 + 6);
                                 byte recoveredValue200 = recoveredValue3[recoveredValue199];
                                 int recoveredValue201 = (recoveredValue200 << 16);
                                 int recoveredValue202 = (recoveredValue198 | recoveredValue201);
                                 int recoveredValue203 = (recoveredValue12 + 1);
                                 byte recoveredValue204 = recoveredValue3[recoveredValue203];
                                 int recoveredValue205 = (recoveredValue204 << 8);
                                 int recoveredValue206 = (recoveredValue202 | recoveredValue205);
                                 int recoveredValue207 = (recoveredValue12 + 0);
                                 byte recoveredValue208 = recoveredValue3[recoveredValue207];
                                 int recoveredValue209 = (recoveredValue208 & 255);
                                 int recoveredValue210 = (recoveredValue206 | recoveredValue209);
                                 long recoveredValue211 = (long)(recoveredValue210);
                                 long recoveredValue212 = recoveredValue211;
                                 int recoveredValue213 = com.spire.presentation.packages.sprpdga.spr_u2158__u2046__uFEFF__u2014_((long)(recoveredValue211));
                                 int recoveredValue214 = recoveredValue213;
                                 int recoveredValue215 = (recoveredValue213 & 255);
                                 int recoveredValue216 = recoveredValue215;
                                 recoveredValue266 = (long)(recoveredValue212);
                        recoveredValue267 = (int)(recoveredValue216);
                        recoveredValue268 = (int)(recoveredValue214);
                                 break tryExitrecoveredValue195;
                              } catch (java.lang.IllegalStateException recoveredValue218) {
                                 int recoveredValue219 = recoveredValue26;
                                 int recoveredValue220 = (recoveredValue12 + 1);
                                 byte recoveredValue221 = recoveredValue3[recoveredValue220];
                                 int recoveredValue222 = (recoveredValue221 & 255);
                                 int recoveredValue223 = (recoveredValue222 << 8);
                                 int recoveredValue224 = (recoveredValue12 + 0);
                                 byte recoveredValue225 = recoveredValue3[recoveredValue224];
                                 int recoveredValue226 = (recoveredValue225 & 255);
                                 int recoveredValue227 = (recoveredValue223 | recoveredValue226);
                                 byte recoveredValue228 = com.spire.presentation.packages.sprpdga.spr_u2019__u00A9__uFEFF__u2014_((int)(recoveredValue227));
                                 int recoveredValue229 = (recoveredValue228 & 255);
                                 int recoveredValue230 = recoveredValue229;
                                 if (recoveredValue26 == 0) {
                                    int recoveredValue231 = (recoveredValue219 << 24);
                                    int recoveredValue232 = (recoveredValue65 << 16);
                                    int recoveredValue233 = (recoveredValue231 | recoveredValue232);
                                    int recoveredValue234 = (recoveredValue194 << 8);
                                    int recoveredValue235 = (recoveredValue233 | recoveredValue234);
                                    int recoveredValue236 = (recoveredValue235 | recoveredValue230);
                                    int recoveredValue237 = recoveredValue236;
                                    int recoveredValue238 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                                    int recoveredValue239 = (recoveredValue238 + recoveredValue13);
                                    int recoveredValue240 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                                    int recoveredValue241 = recoveredValue12 + (8);
                                    int recoveredValue242 = (recoveredValue240 + recoveredValue7);
                                    ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue239), (int)(recoveredValue242), (int)(recoveredValue237));
                                    int recoveredValue243 = recoveredValue13 + (1);
                                    int recoveredValue244 = (int)(recoveredValue241);
                                    int recoveredValue245 = (int)(recoveredValue243);
                                    int recoveredValue246 = (int)(recoveredValue243);
                                    recoveredValue12 = recoveredValue244;
                                    recoveredValue13 = recoveredValue245;
                                    recoveredValue14 = recoveredValue246;
                                    continue looprecoveredValue15;
                                 } else {
                                    int recoveredValue247 = (recoveredValue230 * 255);
                                    int recoveredValue248 = (recoveredValue247 / recoveredValue26);
                                    int recoveredValue249 = recoveredValue248;
                                    int recoveredValue250 = (recoveredValue219 << 24);
                                    int recoveredValue251 = (recoveredValue65 << 16);
                                    int recoveredValue252 = (recoveredValue250 | recoveredValue251);
                                    int recoveredValue253 = (recoveredValue194 << 8);
                                    int recoveredValue254 = (recoveredValue252 | recoveredValue253);
                                    int recoveredValue255 = (recoveredValue254 | recoveredValue249);
                                    int recoveredValue256 = recoveredValue255;
                                    int recoveredValue257 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                                    int recoveredValue258 = (recoveredValue257 + recoveredValue13);
                                    int recoveredValue259 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                                    int recoveredValue260 = recoveredValue12 + (8);
                                    int recoveredValue261 = (recoveredValue259 + recoveredValue7);
                                    ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue258), (int)(recoveredValue261), (int)(recoveredValue256));
                                    int recoveredValue262 = recoveredValue13 + (1);
                                    int recoveredValue263 = (int)(recoveredValue260);
                                    int recoveredValue264 = (int)(recoveredValue262);
                                    int recoveredValue265 = (int)(recoveredValue262);
                                    recoveredValue12 = recoveredValue263;
                                    recoveredValue13 = recoveredValue264;
                                    recoveredValue14 = recoveredValue265;
                                    continue looprecoveredValue15;
                                 }
                              }
                              }
                              int recoveredValue269 = (recoveredValue90 << 24);
                              int recoveredValue270 = (recoveredValue65 << 16);
                              int recoveredValue271 = (recoveredValue269 | recoveredValue270);
                              int recoveredValue272 = (recoveredValue194 << 8);
                              int recoveredValue273 = (recoveredValue271 | recoveredValue272);
                              int recoveredValue274 = (recoveredValue273 | recoveredValue267);
                              int recoveredValue275 = recoveredValue274;
                              int recoveredValue276 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                              int recoveredValue277 = (recoveredValue276 + recoveredValue13);
                              int recoveredValue278 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                              int recoveredValue279 = recoveredValue12 + (8);
                              int recoveredValue280 = (recoveredValue278 + recoveredValue7);
                              ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue277), (int)(recoveredValue280), (int)(recoveredValue275));
                              int recoveredValue281 = recoveredValue13 + (1);
                              int recoveredValue282 = (int)(recoveredValue279);
                              int recoveredValue283 = (int)(recoveredValue281);
                              int recoveredValue284 = (int)(recoveredValue281);
                              recoveredValue12 = recoveredValue282;
                              recoveredValue13 = recoveredValue283;
                              recoveredValue14 = recoveredValue284;
                              continue looprecoveredValue15;
                           }
                        }
                        }
                        long recoveredValue359;
                        int recoveredValue360;
                        int recoveredValue361;
                        tryExitrecoveredValue288: {
                  try {
                           int recoveredValue289 = (recoveredValue12 + 7);
                           byte recoveredValue290 = recoveredValue3[recoveredValue289];
                           int recoveredValue291 = (recoveredValue290 << 24);
                           int recoveredValue292 = (recoveredValue12 + 6);
                           byte recoveredValue293 = recoveredValue3[recoveredValue292];
                           int recoveredValue294 = (recoveredValue293 << 16);
                           int recoveredValue295 = (recoveredValue291 | recoveredValue294);
                           int recoveredValue296 = (recoveredValue12 + 1);
                           byte recoveredValue297 = recoveredValue3[recoveredValue296];
                           int recoveredValue298 = (recoveredValue297 << 8);
                           int recoveredValue299 = (recoveredValue295 | recoveredValue298);
                           int recoveredValue300 = (recoveredValue12 + 0);
                           byte recoveredValue301 = recoveredValue3[recoveredValue300];
                           int recoveredValue302 = (recoveredValue301 & 255);
                           int recoveredValue303 = (recoveredValue299 | recoveredValue302);
                           long recoveredValue304 = (long)(recoveredValue303);
                           long recoveredValue305 = recoveredValue304;
                           int recoveredValue306 = com.spire.presentation.packages.sprpdga.spr_u2158__u2046__uFEFF__u2014_((long)(recoveredValue304));
                           int recoveredValue307 = recoveredValue306;
                           int recoveredValue308 = (recoveredValue306 & 255);
                           int recoveredValue309 = recoveredValue308;
                           recoveredValue359 = (long)(recoveredValue305);
                  recoveredValue360 = (int)(recoveredValue309);
                  recoveredValue361 = (int)(recoveredValue307);
                           break tryExitrecoveredValue288;
                        } catch (java.lang.IllegalStateException recoveredValue311) {
                           int recoveredValue312 = recoveredValue26;
                           int recoveredValue313 = (recoveredValue12 + 1);
                           byte recoveredValue314 = recoveredValue3[recoveredValue313];
                           int recoveredValue315 = (recoveredValue314 & 255);
                           int recoveredValue316 = (recoveredValue315 << 8);
                           int recoveredValue317 = (recoveredValue12 + 0);
                           byte recoveredValue318 = recoveredValue3[recoveredValue317];
                           int recoveredValue319 = (recoveredValue318 & 255);
                           int recoveredValue320 = (recoveredValue316 | recoveredValue319);
                           byte recoveredValue321 = com.spire.presentation.packages.sprpdga.spr_u2019__u00A9__uFEFF__u2014_((int)(recoveredValue320));
                           int recoveredValue322 = (recoveredValue321 & 255);
                           int recoveredValue323 = recoveredValue322;
                           if (recoveredValue26 == 0) {
                              int recoveredValue324 = (recoveredValue312 << 24);
                              int recoveredValue325 = (recoveredValue65 << 16);
                              int recoveredValue326 = (recoveredValue324 | recoveredValue325);
                              int recoveredValue327 = (recoveredValue286 << 8);
                              int recoveredValue328 = (recoveredValue326 | recoveredValue327);
                              int recoveredValue329 = (recoveredValue328 | recoveredValue323);
                              int recoveredValue330 = recoveredValue329;
                              int recoveredValue331 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                              int recoveredValue332 = (recoveredValue331 + recoveredValue13);
                              int recoveredValue333 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                              int recoveredValue334 = recoveredValue12 + (8);
                              int recoveredValue335 = (recoveredValue333 + recoveredValue7);
                              ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue332), (int)(recoveredValue335), (int)(recoveredValue330));
                              int recoveredValue336 = recoveredValue13 + (1);
                              int recoveredValue337 = (int)(recoveredValue334);
                              int recoveredValue338 = (int)(recoveredValue336);
                              int recoveredValue339 = (int)(recoveredValue336);
                              recoveredValue12 = recoveredValue337;
                              recoveredValue13 = recoveredValue338;
                              recoveredValue14 = recoveredValue339;
                              continue looprecoveredValue15;
                           } else {
                              int recoveredValue340 = (recoveredValue323 * 255);
                              int recoveredValue341 = (recoveredValue340 / recoveredValue26);
                              int recoveredValue342 = recoveredValue341;
                              int recoveredValue343 = (recoveredValue312 << 24);
                              int recoveredValue344 = (recoveredValue65 << 16);
                              int recoveredValue345 = (recoveredValue343 | recoveredValue344);
                              int recoveredValue346 = (recoveredValue286 << 8);
                              int recoveredValue347 = (recoveredValue345 | recoveredValue346);
                              int recoveredValue348 = (recoveredValue347 | recoveredValue342);
                              int recoveredValue349 = recoveredValue348;
                              int recoveredValue350 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                              int recoveredValue351 = (recoveredValue350 + recoveredValue13);
                              int recoveredValue352 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                              int recoveredValue353 = recoveredValue12 + (8);
                              int recoveredValue354 = (recoveredValue352 + recoveredValue7);
                              ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue351), (int)(recoveredValue354), (int)(recoveredValue349));
                              int recoveredValue355 = recoveredValue13 + (1);
                              int recoveredValue356 = (int)(recoveredValue353);
                              int recoveredValue357 = (int)(recoveredValue355);
                              int recoveredValue358 = (int)(recoveredValue355);
                              recoveredValue12 = recoveredValue356;
                              recoveredValue13 = recoveredValue357;
                              recoveredValue14 = recoveredValue358;
                              continue looprecoveredValue15;
                           }
                        }
                        }
                        int recoveredValue362 = (recoveredValue54 << 24);
                        int recoveredValue363 = (recoveredValue65 << 16);
                        int recoveredValue364 = (recoveredValue362 | recoveredValue363);
                        int recoveredValue365 = (recoveredValue286 << 8);
                        int recoveredValue366 = (recoveredValue364 | recoveredValue365);
                        int recoveredValue367 = (recoveredValue366 | recoveredValue360);
                        int recoveredValue368 = recoveredValue367;
                        int recoveredValue369 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                        int recoveredValue370 = (recoveredValue369 + recoveredValue13);
                        int recoveredValue371 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                        int recoveredValue372 = recoveredValue12 + (8);
                        int recoveredValue373 = (recoveredValue371 + recoveredValue7);
                        ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue370), (int)(recoveredValue373), (int)(recoveredValue368));
                        int recoveredValue374 = recoveredValue13 + (1);
                        int recoveredValue375 = (int)(recoveredValue372);
                        int recoveredValue376 = (int)(recoveredValue374);
                        int recoveredValue377 = (int)(recoveredValue374);
                        recoveredValue12 = recoveredValue375;
                        recoveredValue13 = recoveredValue376;
                        recoveredValue14 = recoveredValue377;
                        continue looprecoveredValue15;
                     } else {
                        int recoveredValue378 = (recoveredValue65 * 255);
                        int recoveredValue379 = (recoveredValue378 / recoveredValue26);
                        int recoveredValue380 = recoveredValue379;
                        long recoveredValue600;
                        int recoveredValue601;
                        int recoveredValue602;
                        tryExitrecoveredValue381: {
                  try {
                           int recoveredValue382 = (recoveredValue12 + 7);
                           byte recoveredValue383 = recoveredValue3[recoveredValue382];
                           int recoveredValue384 = (recoveredValue383 << 24);
                           int recoveredValue385 = (recoveredValue12 + 6);
                           byte recoveredValue386 = recoveredValue3[recoveredValue385];
                           int recoveredValue387 = (recoveredValue386 << 16);
                           int recoveredValue388 = (recoveredValue384 | recoveredValue387);
                           int recoveredValue389 = (recoveredValue12 + 3);
                           byte recoveredValue390 = recoveredValue3[recoveredValue389];
                           int recoveredValue391 = (recoveredValue390 << 8);
                           int recoveredValue392 = (recoveredValue388 | recoveredValue391);
                           int recoveredValue393 = (recoveredValue12 + 2);
                           byte recoveredValue394 = recoveredValue3[recoveredValue393];
                           int recoveredValue395 = (recoveredValue394 & 255);
                           int recoveredValue396 = (recoveredValue392 | recoveredValue395);
                           long recoveredValue397 = (long)(recoveredValue396);
                           long recoveredValue398 = recoveredValue397;
                           int recoveredValue399 = com.spire.presentation.packages.sprpdga.spr_u2158__u2046__uFEFF__u2014_((long)(recoveredValue397));
                           int recoveredValue400 = recoveredValue399;
                           int recoveredValue401 = (recoveredValue399 & 255);
                           int recoveredValue402 = recoveredValue401;
                           recoveredValue600 = (long)(recoveredValue398);
                  recoveredValue601 = (int)(recoveredValue402);
                  recoveredValue602 = (int)(recoveredValue400);
                           break tryExitrecoveredValue381;
                        } catch (java.lang.IllegalStateException recoveredValue404) {
                           int recoveredValue405 = recoveredValue26;
                           int recoveredValue406 = (recoveredValue12 + 3);
                           byte recoveredValue407 = recoveredValue3[recoveredValue406];
                           int recoveredValue408 = (recoveredValue407 & 255);
                           int recoveredValue409 = (recoveredValue408 << 8);
                           int recoveredValue410 = (recoveredValue12 + 2);
                           byte recoveredValue411 = recoveredValue3[recoveredValue410];
                           int recoveredValue412 = (recoveredValue411 & 255);
                           int recoveredValue413 = (recoveredValue409 | recoveredValue412);
                           byte recoveredValue414 = com.spire.presentation.packages.sprpdga.spr_u2019__u00A9__uFEFF__u2014_((int)(recoveredValue413));
                           int recoveredValue415 = (recoveredValue414 & 255);
                           int recoveredValue416 = recoveredValue415;
                           if (recoveredValue26 == 0) {
                              long recoveredValue488;
                              int recoveredValue489;
                              int recoveredValue490;
                              tryExitrecoveredValue417: {
                        try {
                                 int recoveredValue418 = (recoveredValue12 + 7);
                                 byte recoveredValue419 = recoveredValue3[recoveredValue418];
                                 int recoveredValue420 = (recoveredValue419 << 24);
                                 int recoveredValue421 = (recoveredValue12 + 6);
                                 byte recoveredValue422 = recoveredValue3[recoveredValue421];
                                 int recoveredValue423 = (recoveredValue422 << 16);
                                 int recoveredValue424 = (recoveredValue420 | recoveredValue423);
                                 int recoveredValue425 = (recoveredValue12 + 1);
                                 byte recoveredValue426 = recoveredValue3[recoveredValue425];
                                 int recoveredValue427 = (recoveredValue426 << 8);
                                 int recoveredValue428 = (recoveredValue424 | recoveredValue427);
                                 int recoveredValue429 = (recoveredValue12 + 0);
                                 byte recoveredValue430 = recoveredValue3[recoveredValue429];
                                 int recoveredValue431 = (recoveredValue430 & 255);
                                 int recoveredValue432 = (recoveredValue428 | recoveredValue431);
                                 long recoveredValue433 = (long)(recoveredValue432);
                                 long recoveredValue434 = recoveredValue433;
                                 int recoveredValue435 = com.spire.presentation.packages.sprpdga.spr_u2158__u2046__uFEFF__u2014_((long)(recoveredValue433));
                                 int recoveredValue436 = recoveredValue435;
                                 int recoveredValue437 = (recoveredValue435 & 255);
                                 int recoveredValue438 = recoveredValue437;
                                 recoveredValue488 = (long)(recoveredValue434);
                        recoveredValue489 = (int)(recoveredValue438);
                        recoveredValue490 = (int)(recoveredValue436);
                                 break tryExitrecoveredValue417;
                              } catch (java.lang.IllegalStateException recoveredValue440) {
                                 int recoveredValue441 = recoveredValue26;
                                 int recoveredValue442 = (recoveredValue12 + 1);
                                 byte recoveredValue443 = recoveredValue3[recoveredValue442];
                                 int recoveredValue444 = (recoveredValue443 & 255);
                                 int recoveredValue445 = (recoveredValue444 << 8);
                                 int recoveredValue446 = (recoveredValue12 + 0);
                                 byte recoveredValue447 = recoveredValue3[recoveredValue446];
                                 int recoveredValue448 = (recoveredValue447 & 255);
                                 int recoveredValue449 = (recoveredValue445 | recoveredValue448);
                                 byte recoveredValue450 = com.spire.presentation.packages.sprpdga.spr_u2019__u00A9__uFEFF__u2014_((int)(recoveredValue449));
                                 int recoveredValue451 = (recoveredValue450 & 255);
                                 int recoveredValue452 = recoveredValue451;
                                 if (recoveredValue26 == 0) {
                                    int recoveredValue453 = (recoveredValue441 << 24);
                                    int recoveredValue454 = (recoveredValue380 << 16);
                                    int recoveredValue455 = (recoveredValue453 | recoveredValue454);
                                    int recoveredValue456 = (recoveredValue416 << 8);
                                    int recoveredValue457 = (recoveredValue455 | recoveredValue456);
                                    int recoveredValue458 = (recoveredValue457 | recoveredValue452);
                                    int recoveredValue459 = recoveredValue458;
                                    int recoveredValue460 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                                    int recoveredValue461 = (recoveredValue460 + recoveredValue13);
                                    int recoveredValue462 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                                    int recoveredValue463 = recoveredValue12 + (8);
                                    int recoveredValue464 = (recoveredValue462 + recoveredValue7);
                                    ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue461), (int)(recoveredValue464), (int)(recoveredValue459));
                                    int recoveredValue465 = recoveredValue13 + (1);
                                    int recoveredValue466 = (int)(recoveredValue463);
                                    int recoveredValue467 = (int)(recoveredValue465);
                                    int recoveredValue468 = (int)(recoveredValue465);
                                    recoveredValue12 = recoveredValue466;
                                    recoveredValue13 = recoveredValue467;
                                    recoveredValue14 = recoveredValue468;
                                    continue looprecoveredValue15;
                                 } else {
                                    int recoveredValue469 = (recoveredValue452 * 255);
                                    int recoveredValue470 = (recoveredValue469 / recoveredValue26);
                                    int recoveredValue471 = recoveredValue470;
                                    int recoveredValue472 = (recoveredValue441 << 24);
                                    int recoveredValue473 = (recoveredValue380 << 16);
                                    int recoveredValue474 = (recoveredValue472 | recoveredValue473);
                                    int recoveredValue475 = (recoveredValue416 << 8);
                                    int recoveredValue476 = (recoveredValue474 | recoveredValue475);
                                    int recoveredValue477 = (recoveredValue476 | recoveredValue471);
                                    int recoveredValue478 = recoveredValue477;
                                    int recoveredValue479 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                                    int recoveredValue480 = (recoveredValue479 + recoveredValue13);
                                    int recoveredValue481 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                                    int recoveredValue482 = recoveredValue12 + (8);
                                    int recoveredValue483 = (recoveredValue481 + recoveredValue7);
                                    ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue480), (int)(recoveredValue483), (int)(recoveredValue478));
                                    int recoveredValue484 = recoveredValue13 + (1);
                                    int recoveredValue485 = (int)(recoveredValue482);
                                    int recoveredValue486 = (int)(recoveredValue484);
                                    int recoveredValue487 = (int)(recoveredValue484);
                                    recoveredValue12 = recoveredValue485;
                                    recoveredValue13 = recoveredValue486;
                                    recoveredValue14 = recoveredValue487;
                                    continue looprecoveredValue15;
                                 }
                              }
                              }
                              int recoveredValue491 = (recoveredValue405 << 24);
                              int recoveredValue492 = (recoveredValue380 << 16);
                              int recoveredValue493 = (recoveredValue491 | recoveredValue492);
                              int recoveredValue494 = (recoveredValue416 << 8);
                              int recoveredValue495 = (recoveredValue493 | recoveredValue494);
                              int recoveredValue496 = (recoveredValue495 | recoveredValue489);
                              int recoveredValue497 = recoveredValue496;
                              int recoveredValue498 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                              int recoveredValue499 = (recoveredValue498 + recoveredValue13);
                              int recoveredValue500 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                              int recoveredValue501 = recoveredValue12 + (8);
                              int recoveredValue502 = (recoveredValue500 + recoveredValue7);
                              ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue499), (int)(recoveredValue502), (int)(recoveredValue497));
                              int recoveredValue503 = recoveredValue13 + (1);
                              int recoveredValue504 = (int)(recoveredValue501);
                              int recoveredValue505 = (int)(recoveredValue503);
                              int recoveredValue506 = (int)(recoveredValue503);
                              recoveredValue12 = recoveredValue504;
                              recoveredValue13 = recoveredValue505;
                              recoveredValue14 = recoveredValue506;
                              continue looprecoveredValue15;
                           } else {
                              int recoveredValue507 = (recoveredValue416 * 255);
                              int recoveredValue508 = (recoveredValue507 / recoveredValue26);
                              int recoveredValue509 = recoveredValue508;
                              long recoveredValue581;
                              int recoveredValue582;
                              int recoveredValue583;
                              tryExitrecoveredValue510: {
                        try {
                                 int recoveredValue511 = (recoveredValue12 + 7);
                                 byte recoveredValue512 = recoveredValue3[recoveredValue511];
                                 int recoveredValue513 = (recoveredValue512 << 24);
                                 int recoveredValue514 = (recoveredValue12 + 6);
                                 byte recoveredValue515 = recoveredValue3[recoveredValue514];
                                 int recoveredValue516 = (recoveredValue515 << 16);
                                 int recoveredValue517 = (recoveredValue513 | recoveredValue516);
                                 int recoveredValue518 = (recoveredValue12 + 1);
                                 byte recoveredValue519 = recoveredValue3[recoveredValue518];
                                 int recoveredValue520 = (recoveredValue519 << 8);
                                 int recoveredValue521 = (recoveredValue517 | recoveredValue520);
                                 int recoveredValue522 = (recoveredValue12 + 0);
                                 byte recoveredValue523 = recoveredValue3[recoveredValue522];
                                 int recoveredValue524 = (recoveredValue523 & 255);
                                 int recoveredValue525 = (recoveredValue521 | recoveredValue524);
                                 long recoveredValue526 = (long)(recoveredValue525);
                                 long recoveredValue527 = recoveredValue526;
                                 int recoveredValue528 = com.spire.presentation.packages.sprpdga.spr_u2158__u2046__uFEFF__u2014_((long)(recoveredValue526));
                                 int recoveredValue529 = recoveredValue528;
                                 int recoveredValue530 = (recoveredValue528 & 255);
                                 int recoveredValue531 = recoveredValue530;
                                 recoveredValue581 = (long)(recoveredValue527);
                        recoveredValue582 = (int)(recoveredValue531);
                        recoveredValue583 = (int)(recoveredValue529);
                                 break tryExitrecoveredValue510;
                              } catch (java.lang.IllegalStateException recoveredValue533) {
                                 int recoveredValue534 = recoveredValue26;
                                 int recoveredValue535 = (recoveredValue12 + 1);
                                 byte recoveredValue536 = recoveredValue3[recoveredValue535];
                                 int recoveredValue537 = (recoveredValue536 & 255);
                                 int recoveredValue538 = (recoveredValue537 << 8);
                                 int recoveredValue539 = (recoveredValue12 + 0);
                                 byte recoveredValue540 = recoveredValue3[recoveredValue539];
                                 int recoveredValue541 = (recoveredValue540 & 255);
                                 int recoveredValue542 = (recoveredValue538 | recoveredValue541);
                                 byte recoveredValue543 = com.spire.presentation.packages.sprpdga.spr_u2019__u00A9__uFEFF__u2014_((int)(recoveredValue542));
                                 int recoveredValue544 = (recoveredValue543 & 255);
                                 int recoveredValue545 = recoveredValue544;
                                 if (recoveredValue26 == 0) {
                                    int recoveredValue546 = (recoveredValue534 << 24);
                                    int recoveredValue547 = (recoveredValue380 << 16);
                                    int recoveredValue548 = (recoveredValue546 | recoveredValue547);
                                    int recoveredValue549 = (recoveredValue509 << 8);
                                    int recoveredValue550 = (recoveredValue548 | recoveredValue549);
                                    int recoveredValue551 = (recoveredValue550 | recoveredValue545);
                                    int recoveredValue552 = recoveredValue551;
                                    int recoveredValue553 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                                    int recoveredValue554 = (recoveredValue553 + recoveredValue13);
                                    int recoveredValue555 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                                    int recoveredValue556 = recoveredValue12 + (8);
                                    int recoveredValue557 = (recoveredValue555 + recoveredValue7);
                                    ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue554), (int)(recoveredValue557), (int)(recoveredValue552));
                                    int recoveredValue558 = recoveredValue13 + (1);
                                    int recoveredValue559 = (int)(recoveredValue556);
                                    int recoveredValue560 = (int)(recoveredValue558);
                                    int recoveredValue561 = (int)(recoveredValue558);
                                    recoveredValue12 = recoveredValue559;
                                    recoveredValue13 = recoveredValue560;
                                    recoveredValue14 = recoveredValue561;
                                    continue looprecoveredValue15;
                                 } else {
                                    int recoveredValue562 = (recoveredValue545 * 255);
                                    int recoveredValue563 = (recoveredValue562 / recoveredValue26);
                                    int recoveredValue564 = recoveredValue563;
                                    int recoveredValue565 = (recoveredValue534 << 24);
                                    int recoveredValue566 = (recoveredValue380 << 16);
                                    int recoveredValue567 = (recoveredValue565 | recoveredValue566);
                                    int recoveredValue568 = (recoveredValue509 << 8);
                                    int recoveredValue569 = (recoveredValue567 | recoveredValue568);
                                    int recoveredValue570 = (recoveredValue569 | recoveredValue564);
                                    int recoveredValue571 = recoveredValue570;
                                    int recoveredValue572 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                                    int recoveredValue573 = (recoveredValue572 + recoveredValue13);
                                    int recoveredValue574 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                                    int recoveredValue575 = recoveredValue12 + (8);
                                    int recoveredValue576 = (recoveredValue574 + recoveredValue7);
                                    ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue573), (int)(recoveredValue576), (int)(recoveredValue571));
                                    int recoveredValue577 = recoveredValue13 + (1);
                                    int recoveredValue578 = (int)(recoveredValue575);
                                    int recoveredValue579 = (int)(recoveredValue577);
                                    int recoveredValue580 = (int)(recoveredValue577);
                                    recoveredValue12 = recoveredValue578;
                                    recoveredValue13 = recoveredValue579;
                                    recoveredValue14 = recoveredValue580;
                                    continue looprecoveredValue15;
                                 }
                              }
                              }
                              int recoveredValue584 = (recoveredValue405 << 24);
                              int recoveredValue585 = (recoveredValue380 << 16);
                              int recoveredValue586 = (recoveredValue584 | recoveredValue585);
                              int recoveredValue587 = (recoveredValue509 << 8);
                              int recoveredValue588 = (recoveredValue586 | recoveredValue587);
                              int recoveredValue589 = (recoveredValue588 | recoveredValue582);
                              int recoveredValue590 = recoveredValue589;
                              int recoveredValue591 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                              int recoveredValue592 = (recoveredValue591 + recoveredValue13);
                              int recoveredValue593 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                              int recoveredValue594 = recoveredValue12 + (8);
                              int recoveredValue595 = (recoveredValue593 + recoveredValue7);
                              ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue592), (int)(recoveredValue595), (int)(recoveredValue590));
                              int recoveredValue596 = recoveredValue13 + (1);
                              int recoveredValue597 = (int)(recoveredValue594);
                              int recoveredValue598 = (int)(recoveredValue596);
                              int recoveredValue599 = (int)(recoveredValue596);
                              recoveredValue12 = recoveredValue597;
                              recoveredValue13 = recoveredValue598;
                              recoveredValue14 = recoveredValue599;
                              continue looprecoveredValue15;
                           }
                        }
                        }
                        long recoveredValue674;
                        int recoveredValue675;
                        int recoveredValue676;
                        tryExitrecoveredValue603: {
                  try {
                           int recoveredValue604 = (recoveredValue12 + 7);
                           byte recoveredValue605 = recoveredValue3[recoveredValue604];
                           int recoveredValue606 = (recoveredValue605 << 24);
                           int recoveredValue607 = (recoveredValue12 + 6);
                           byte recoveredValue608 = recoveredValue3[recoveredValue607];
                           int recoveredValue609 = (recoveredValue608 << 16);
                           int recoveredValue610 = (recoveredValue606 | recoveredValue609);
                           int recoveredValue611 = (recoveredValue12 + 1);
                           byte recoveredValue612 = recoveredValue3[recoveredValue611];
                           int recoveredValue613 = (recoveredValue612 << 8);
                           int recoveredValue614 = (recoveredValue610 | recoveredValue613);
                           int recoveredValue615 = (recoveredValue12 + 0);
                           byte recoveredValue616 = recoveredValue3[recoveredValue615];
                           int recoveredValue617 = (recoveredValue616 & 255);
                           int recoveredValue618 = (recoveredValue614 | recoveredValue617);
                           long recoveredValue619 = (long)(recoveredValue618);
                           long recoveredValue620 = recoveredValue619;
                           int recoveredValue621 = com.spire.presentation.packages.sprpdga.spr_u2158__u2046__uFEFF__u2014_((long)(recoveredValue619));
                           int recoveredValue622 = recoveredValue621;
                           int recoveredValue623 = (recoveredValue621 & 255);
                           int recoveredValue624 = recoveredValue623;
                           recoveredValue674 = (long)(recoveredValue620);
                  recoveredValue675 = (int)(recoveredValue624);
                  recoveredValue676 = (int)(recoveredValue622);
                           break tryExitrecoveredValue603;
                        } catch (java.lang.IllegalStateException recoveredValue626) {
                           int recoveredValue627 = recoveredValue26;
                           int recoveredValue628 = (recoveredValue12 + 1);
                           byte recoveredValue629 = recoveredValue3[recoveredValue628];
                           int recoveredValue630 = (recoveredValue629 & 255);
                           int recoveredValue631 = (recoveredValue630 << 8);
                           int recoveredValue632 = (recoveredValue12 + 0);
                           byte recoveredValue633 = recoveredValue3[recoveredValue632];
                           int recoveredValue634 = (recoveredValue633 & 255);
                           int recoveredValue635 = (recoveredValue631 | recoveredValue634);
                           byte recoveredValue636 = com.spire.presentation.packages.sprpdga.spr_u2019__u00A9__uFEFF__u2014_((int)(recoveredValue635));
                           int recoveredValue637 = (recoveredValue636 & 255);
                           int recoveredValue638 = recoveredValue637;
                           if (recoveredValue26 == 0) {
                              int recoveredValue639 = (recoveredValue627 << 24);
                              int recoveredValue640 = (recoveredValue380 << 16);
                              int recoveredValue641 = (recoveredValue639 | recoveredValue640);
                              int recoveredValue642 = (recoveredValue601 << 8);
                              int recoveredValue643 = (recoveredValue641 | recoveredValue642);
                              int recoveredValue644 = (recoveredValue643 | recoveredValue638);
                              int recoveredValue645 = recoveredValue644;
                              int recoveredValue646 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                              int recoveredValue647 = (recoveredValue646 + recoveredValue13);
                              int recoveredValue648 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                              int recoveredValue649 = recoveredValue12 + (8);
                              int recoveredValue650 = (recoveredValue648 + recoveredValue7);
                              ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue647), (int)(recoveredValue650), (int)(recoveredValue645));
                              int recoveredValue651 = recoveredValue13 + (1);
                              int recoveredValue652 = (int)(recoveredValue649);
                              int recoveredValue653 = (int)(recoveredValue651);
                              int recoveredValue654 = (int)(recoveredValue651);
                              recoveredValue12 = recoveredValue652;
                              recoveredValue13 = recoveredValue653;
                              recoveredValue14 = recoveredValue654;
                              continue looprecoveredValue15;
                           } else {
                              int recoveredValue655 = (recoveredValue638 * 255);
                              int recoveredValue656 = (recoveredValue655 / recoveredValue26);
                              int recoveredValue657 = recoveredValue656;
                              int recoveredValue658 = (recoveredValue627 << 24);
                              int recoveredValue659 = (recoveredValue380 << 16);
                              int recoveredValue660 = (recoveredValue658 | recoveredValue659);
                              int recoveredValue661 = (recoveredValue601 << 8);
                              int recoveredValue662 = (recoveredValue660 | recoveredValue661);
                              int recoveredValue663 = (recoveredValue662 | recoveredValue657);
                              int recoveredValue664 = recoveredValue663;
                              int recoveredValue665 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                              int recoveredValue666 = (recoveredValue665 + recoveredValue13);
                              int recoveredValue667 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                              int recoveredValue668 = recoveredValue12 + (8);
                              int recoveredValue669 = (recoveredValue667 + recoveredValue7);
                              ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue666), (int)(recoveredValue669), (int)(recoveredValue664));
                              int recoveredValue670 = recoveredValue13 + (1);
                              int recoveredValue671 = (int)(recoveredValue668);
                              int recoveredValue672 = (int)(recoveredValue670);
                              int recoveredValue673 = (int)(recoveredValue670);
                              recoveredValue12 = recoveredValue671;
                              recoveredValue13 = recoveredValue672;
                              recoveredValue14 = recoveredValue673;
                              continue looprecoveredValue15;
                           }
                        }
                        }
                        int recoveredValue677 = (recoveredValue54 << 24);
                        int recoveredValue678 = (recoveredValue380 << 16);
                        int recoveredValue679 = (recoveredValue677 | recoveredValue678);
                        int recoveredValue680 = (recoveredValue601 << 8);
                        int recoveredValue681 = (recoveredValue679 | recoveredValue680);
                        int recoveredValue682 = (recoveredValue681 | recoveredValue675);
                        int recoveredValue683 = recoveredValue682;
                        int recoveredValue684 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                        int recoveredValue685 = (recoveredValue684 + recoveredValue13);
                        int recoveredValue686 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                        int recoveredValue687 = recoveredValue12 + (8);
                        int recoveredValue688 = (recoveredValue686 + recoveredValue7);
                        ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue685), (int)(recoveredValue688), (int)(recoveredValue683));
                        int recoveredValue689 = recoveredValue13 + (1);
                        int recoveredValue690 = (int)(recoveredValue687);
                        int recoveredValue691 = (int)(recoveredValue689);
                        int recoveredValue692 = (int)(recoveredValue689);
                        recoveredValue12 = recoveredValue690;
                        recoveredValue13 = recoveredValue691;
                        recoveredValue14 = recoveredValue692;
                        continue looprecoveredValue15;
                     }
                  }
                  }
                  long recoveredValue916;
                  int recoveredValue917;
                  int recoveredValue918;
                  tryExitrecoveredValue697: {
            try {
                     int recoveredValue698 = (recoveredValue12 + 7);
                     byte recoveredValue699 = recoveredValue3[recoveredValue698];
                     int recoveredValue700 = (recoveredValue699 << 24);
                     int recoveredValue701 = (recoveredValue12 + 6);
                     byte recoveredValue702 = recoveredValue3[recoveredValue701];
                     int recoveredValue703 = (recoveredValue702 << 16);
                     int recoveredValue704 = (recoveredValue700 | recoveredValue703);
                     int recoveredValue705 = (recoveredValue12 + 3);
                     byte recoveredValue706 = recoveredValue3[recoveredValue705];
                     int recoveredValue707 = (recoveredValue706 << 8);
                     int recoveredValue708 = (recoveredValue704 | recoveredValue707);
                     int recoveredValue709 = (recoveredValue12 + 2);
                     byte recoveredValue710 = recoveredValue3[recoveredValue709];
                     int recoveredValue711 = (recoveredValue710 & 255);
                     int recoveredValue712 = (recoveredValue708 | recoveredValue711);
                     long recoveredValue713 = (long)(recoveredValue712);
                     long recoveredValue714 = recoveredValue713;
                     int recoveredValue715 = com.spire.presentation.packages.sprpdga.spr_u2158__u2046__uFEFF__u2014_((long)(recoveredValue713));
                     int recoveredValue716 = recoveredValue715;
                     int recoveredValue717 = (recoveredValue715 & 255);
                     int recoveredValue718 = recoveredValue717;
                     recoveredValue916 = (long)(recoveredValue714);
            recoveredValue917 = (int)(recoveredValue718);
            recoveredValue918 = (int)(recoveredValue716);
                     break tryExitrecoveredValue697;
                  } catch (java.lang.IllegalStateException recoveredValue720) {
                     int recoveredValue721 = recoveredValue26;
                     int recoveredValue722 = (recoveredValue12 + 3);
                     byte recoveredValue723 = recoveredValue3[recoveredValue722];
                     int recoveredValue724 = (recoveredValue723 & 255);
                     int recoveredValue725 = (recoveredValue724 << 8);
                     int recoveredValue726 = (recoveredValue12 + 2);
                     byte recoveredValue727 = recoveredValue3[recoveredValue726];
                     int recoveredValue728 = (recoveredValue727 & 255);
                     int recoveredValue729 = (recoveredValue725 | recoveredValue728);
                     byte recoveredValue730 = com.spire.presentation.packages.sprpdga.spr_u2019__u00A9__uFEFF__u2014_((int)(recoveredValue729));
                     int recoveredValue731 = (recoveredValue730 & 255);
                     int recoveredValue732 = recoveredValue731;
                     if (recoveredValue26 == 0) {
                        long recoveredValue804;
                        int recoveredValue805;
                        int recoveredValue806;
                        tryExitrecoveredValue733: {
                  try {
                           int recoveredValue734 = (recoveredValue12 + 7);
                           byte recoveredValue735 = recoveredValue3[recoveredValue734];
                           int recoveredValue736 = (recoveredValue735 << 24);
                           int recoveredValue737 = (recoveredValue12 + 6);
                           byte recoveredValue738 = recoveredValue3[recoveredValue737];
                           int recoveredValue739 = (recoveredValue738 << 16);
                           int recoveredValue740 = (recoveredValue736 | recoveredValue739);
                           int recoveredValue741 = (recoveredValue12 + 1);
                           byte recoveredValue742 = recoveredValue3[recoveredValue741];
                           int recoveredValue743 = (recoveredValue742 << 8);
                           int recoveredValue744 = (recoveredValue740 | recoveredValue743);
                           int recoveredValue745 = (recoveredValue12 + 0);
                           byte recoveredValue746 = recoveredValue3[recoveredValue745];
                           int recoveredValue747 = (recoveredValue746 & 255);
                           int recoveredValue748 = (recoveredValue744 | recoveredValue747);
                           long recoveredValue749 = (long)(recoveredValue748);
                           long recoveredValue750 = recoveredValue749;
                           int recoveredValue751 = com.spire.presentation.packages.sprpdga.spr_u2158__u2046__uFEFF__u2014_((long)(recoveredValue749));
                           int recoveredValue752 = recoveredValue751;
                           int recoveredValue753 = (recoveredValue751 & 255);
                           int recoveredValue754 = recoveredValue753;
                           recoveredValue804 = (long)(recoveredValue750);
                  recoveredValue805 = (int)(recoveredValue754);
                  recoveredValue806 = (int)(recoveredValue752);
                           break tryExitrecoveredValue733;
                        } catch (java.lang.IllegalStateException recoveredValue756) {
                           int recoveredValue757 = recoveredValue26;
                           int recoveredValue758 = (recoveredValue12 + 1);
                           byte recoveredValue759 = recoveredValue3[recoveredValue758];
                           int recoveredValue760 = (recoveredValue759 & 255);
                           int recoveredValue761 = (recoveredValue760 << 8);
                           int recoveredValue762 = (recoveredValue12 + 0);
                           byte recoveredValue763 = recoveredValue3[recoveredValue762];
                           int recoveredValue764 = (recoveredValue763 & 255);
                           int recoveredValue765 = (recoveredValue761 | recoveredValue764);
                           byte recoveredValue766 = com.spire.presentation.packages.sprpdga.spr_u2019__u00A9__uFEFF__u2014_((int)(recoveredValue765));
                           int recoveredValue767 = (recoveredValue766 & 255);
                           int recoveredValue768 = recoveredValue767;
                           if (recoveredValue26 == 0) {
                              int recoveredValue769 = (recoveredValue757 << 24);
                              int recoveredValue770 = (recoveredValue695 << 16);
                              int recoveredValue771 = (recoveredValue769 | recoveredValue770);
                              int recoveredValue772 = (recoveredValue732 << 8);
                              int recoveredValue773 = (recoveredValue771 | recoveredValue772);
                              int recoveredValue774 = (recoveredValue773 | recoveredValue768);
                              int recoveredValue775 = recoveredValue774;
                              int recoveredValue776 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                              int recoveredValue777 = (recoveredValue776 + recoveredValue13);
                              int recoveredValue778 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                              int recoveredValue779 = recoveredValue12 + (8);
                              int recoveredValue780 = (recoveredValue778 + recoveredValue7);
                              ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue777), (int)(recoveredValue780), (int)(recoveredValue775));
                              int recoveredValue781 = recoveredValue13 + (1);
                              int recoveredValue782 = (int)(recoveredValue779);
                              int recoveredValue783 = (int)(recoveredValue781);
                              int recoveredValue784 = (int)(recoveredValue781);
                              recoveredValue12 = recoveredValue782;
                              recoveredValue13 = recoveredValue783;
                              recoveredValue14 = recoveredValue784;
                              continue looprecoveredValue15;
                           } else {
                              int recoveredValue785 = (recoveredValue768 * 255);
                              int recoveredValue786 = (recoveredValue785 / recoveredValue26);
                              int recoveredValue787 = recoveredValue786;
                              int recoveredValue788 = (recoveredValue757 << 24);
                              int recoveredValue789 = (recoveredValue695 << 16);
                              int recoveredValue790 = (recoveredValue788 | recoveredValue789);
                              int recoveredValue791 = (recoveredValue732 << 8);
                              int recoveredValue792 = (recoveredValue790 | recoveredValue791);
                              int recoveredValue793 = (recoveredValue792 | recoveredValue787);
                              int recoveredValue794 = recoveredValue793;
                              int recoveredValue795 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                              int recoveredValue796 = (recoveredValue795 + recoveredValue13);
                              int recoveredValue797 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                              int recoveredValue798 = recoveredValue12 + (8);
                              int recoveredValue799 = (recoveredValue797 + recoveredValue7);
                              ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue796), (int)(recoveredValue799), (int)(recoveredValue794));
                              int recoveredValue800 = recoveredValue13 + (1);
                              int recoveredValue801 = (int)(recoveredValue798);
                              int recoveredValue802 = (int)(recoveredValue800);
                              int recoveredValue803 = (int)(recoveredValue800);
                              recoveredValue12 = recoveredValue801;
                              recoveredValue13 = recoveredValue802;
                              recoveredValue14 = recoveredValue803;
                              continue looprecoveredValue15;
                           }
                        }
                        }
                        int recoveredValue807 = (recoveredValue721 << 24);
                        int recoveredValue808 = (recoveredValue695 << 16);
                        int recoveredValue809 = (recoveredValue807 | recoveredValue808);
                        int recoveredValue810 = (recoveredValue732 << 8);
                        int recoveredValue811 = (recoveredValue809 | recoveredValue810);
                        int recoveredValue812 = (recoveredValue811 | recoveredValue805);
                        int recoveredValue813 = recoveredValue812;
                        int recoveredValue814 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                        int recoveredValue815 = (recoveredValue814 + recoveredValue13);
                        int recoveredValue816 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                        int recoveredValue817 = recoveredValue12 + (8);
                        int recoveredValue818 = (recoveredValue816 + recoveredValue7);
                        ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue815), (int)(recoveredValue818), (int)(recoveredValue813));
                        int recoveredValue819 = recoveredValue13 + (1);
                        int recoveredValue820 = (int)(recoveredValue817);
                        int recoveredValue821 = (int)(recoveredValue819);
                        int recoveredValue822 = (int)(recoveredValue819);
                        recoveredValue12 = recoveredValue820;
                        recoveredValue13 = recoveredValue821;
                        recoveredValue14 = recoveredValue822;
                        continue looprecoveredValue15;
                     } else {
                        int recoveredValue823 = (recoveredValue732 * 255);
                        int recoveredValue824 = (recoveredValue823 / recoveredValue26);
                        int recoveredValue825 = recoveredValue824;
                        long recoveredValue897;
                        int recoveredValue898;
                        int recoveredValue899;
                        tryExitrecoveredValue826: {
                  try {
                           int recoveredValue827 = (recoveredValue12 + 7);
                           byte recoveredValue828 = recoveredValue3[recoveredValue827];
                           int recoveredValue829 = (recoveredValue828 << 24);
                           int recoveredValue830 = (recoveredValue12 + 6);
                           byte recoveredValue831 = recoveredValue3[recoveredValue830];
                           int recoveredValue832 = (recoveredValue831 << 16);
                           int recoveredValue833 = (recoveredValue829 | recoveredValue832);
                           int recoveredValue834 = (recoveredValue12 + 1);
                           byte recoveredValue835 = recoveredValue3[recoveredValue834];
                           int recoveredValue836 = (recoveredValue835 << 8);
                           int recoveredValue837 = (recoveredValue833 | recoveredValue836);
                           int recoveredValue838 = (recoveredValue12 + 0);
                           byte recoveredValue839 = recoveredValue3[recoveredValue838];
                           int recoveredValue840 = (recoveredValue839 & 255);
                           int recoveredValue841 = (recoveredValue837 | recoveredValue840);
                           long recoveredValue842 = (long)(recoveredValue841);
                           long recoveredValue843 = recoveredValue842;
                           int recoveredValue844 = com.spire.presentation.packages.sprpdga.spr_u2158__u2046__uFEFF__u2014_((long)(recoveredValue842));
                           int recoveredValue845 = recoveredValue844;
                           int recoveredValue846 = (recoveredValue844 & 255);
                           int recoveredValue847 = recoveredValue846;
                           recoveredValue897 = (long)(recoveredValue843);
                  recoveredValue898 = (int)(recoveredValue847);
                  recoveredValue899 = (int)(recoveredValue845);
                           break tryExitrecoveredValue826;
                        } catch (java.lang.IllegalStateException recoveredValue849) {
                           int recoveredValue850 = recoveredValue26;
                           int recoveredValue851 = (recoveredValue12 + 1);
                           byte recoveredValue852 = recoveredValue3[recoveredValue851];
                           int recoveredValue853 = (recoveredValue852 & 255);
                           int recoveredValue854 = (recoveredValue853 << 8);
                           int recoveredValue855 = (recoveredValue12 + 0);
                           byte recoveredValue856 = recoveredValue3[recoveredValue855];
                           int recoveredValue857 = (recoveredValue856 & 255);
                           int recoveredValue858 = (recoveredValue854 | recoveredValue857);
                           byte recoveredValue859 = com.spire.presentation.packages.sprpdga.spr_u2019__u00A9__uFEFF__u2014_((int)(recoveredValue858));
                           int recoveredValue860 = (recoveredValue859 & 255);
                           int recoveredValue861 = recoveredValue860;
                           if (recoveredValue26 == 0) {
                              int recoveredValue862 = (recoveredValue850 << 24);
                              int recoveredValue863 = (recoveredValue695 << 16);
                              int recoveredValue864 = (recoveredValue862 | recoveredValue863);
                              int recoveredValue865 = (recoveredValue825 << 8);
                              int recoveredValue866 = (recoveredValue864 | recoveredValue865);
                              int recoveredValue867 = (recoveredValue866 | recoveredValue861);
                              int recoveredValue868 = recoveredValue867;
                              int recoveredValue869 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                              int recoveredValue870 = (recoveredValue869 + recoveredValue13);
                              int recoveredValue871 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                              int recoveredValue872 = recoveredValue12 + (8);
                              int recoveredValue873 = (recoveredValue871 + recoveredValue7);
                              ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue870), (int)(recoveredValue873), (int)(recoveredValue868));
                              int recoveredValue874 = recoveredValue13 + (1);
                              int recoveredValue875 = (int)(recoveredValue872);
                              int recoveredValue876 = (int)(recoveredValue874);
                              int recoveredValue877 = (int)(recoveredValue874);
                              recoveredValue12 = recoveredValue875;
                              recoveredValue13 = recoveredValue876;
                              recoveredValue14 = recoveredValue877;
                              continue looprecoveredValue15;
                           } else {
                              int recoveredValue878 = (recoveredValue861 * 255);
                              int recoveredValue879 = (recoveredValue878 / recoveredValue26);
                              int recoveredValue880 = recoveredValue879;
                              int recoveredValue881 = (recoveredValue850 << 24);
                              int recoveredValue882 = (recoveredValue695 << 16);
                              int recoveredValue883 = (recoveredValue881 | recoveredValue882);
                              int recoveredValue884 = (recoveredValue825 << 8);
                              int recoveredValue885 = (recoveredValue883 | recoveredValue884);
                              int recoveredValue886 = (recoveredValue885 | recoveredValue880);
                              int recoveredValue887 = recoveredValue886;
                              int recoveredValue888 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                              int recoveredValue889 = (recoveredValue888 + recoveredValue13);
                              int recoveredValue890 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                              int recoveredValue891 = recoveredValue12 + (8);
                              int recoveredValue892 = (recoveredValue890 + recoveredValue7);
                              ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue889), (int)(recoveredValue892), (int)(recoveredValue887));
                              int recoveredValue893 = recoveredValue13 + (1);
                              int recoveredValue894 = (int)(recoveredValue891);
                              int recoveredValue895 = (int)(recoveredValue893);
                              int recoveredValue896 = (int)(recoveredValue893);
                              recoveredValue12 = recoveredValue894;
                              recoveredValue13 = recoveredValue895;
                              recoveredValue14 = recoveredValue896;
                              continue looprecoveredValue15;
                           }
                        }
                        }
                        int recoveredValue900 = (recoveredValue721 << 24);
                        int recoveredValue901 = (recoveredValue695 << 16);
                        int recoveredValue902 = (recoveredValue900 | recoveredValue901);
                        int recoveredValue903 = (recoveredValue825 << 8);
                        int recoveredValue904 = (recoveredValue902 | recoveredValue903);
                        int recoveredValue905 = (recoveredValue904 | recoveredValue898);
                        int recoveredValue906 = recoveredValue905;
                        int recoveredValue907 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                        int recoveredValue908 = (recoveredValue907 + recoveredValue13);
                        int recoveredValue909 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                        int recoveredValue910 = recoveredValue12 + (8);
                        int recoveredValue911 = (recoveredValue909 + recoveredValue7);
                        ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue908), (int)(recoveredValue911), (int)(recoveredValue906));
                        int recoveredValue912 = recoveredValue13 + (1);
                        int recoveredValue913 = (int)(recoveredValue910);
                        int recoveredValue914 = (int)(recoveredValue912);
                        int recoveredValue915 = (int)(recoveredValue912);
                        recoveredValue12 = recoveredValue913;
                        recoveredValue13 = recoveredValue914;
                        recoveredValue14 = recoveredValue915;
                        continue looprecoveredValue15;
                     }
                  }
                  }
                  long recoveredValue990;
                  int recoveredValue991;
                  int recoveredValue992;
                  tryExitrecoveredValue919: {
            try {
                     int recoveredValue920 = (recoveredValue12 + 7);
                     byte recoveredValue921 = recoveredValue3[recoveredValue920];
                     int recoveredValue922 = (recoveredValue921 << 24);
                     int recoveredValue923 = (recoveredValue12 + 6);
                     byte recoveredValue924 = recoveredValue3[recoveredValue923];
                     int recoveredValue925 = (recoveredValue924 << 16);
                     int recoveredValue926 = (recoveredValue922 | recoveredValue925);
                     int recoveredValue927 = (recoveredValue12 + 1);
                     byte recoveredValue928 = recoveredValue3[recoveredValue927];
                     int recoveredValue929 = (recoveredValue928 << 8);
                     int recoveredValue930 = (recoveredValue926 | recoveredValue929);
                     int recoveredValue931 = (recoveredValue12 + 0);
                     byte recoveredValue932 = recoveredValue3[recoveredValue931];
                     int recoveredValue933 = (recoveredValue932 & 255);
                     int recoveredValue934 = (recoveredValue930 | recoveredValue933);
                     long recoveredValue935 = (long)(recoveredValue934);
                     long recoveredValue936 = recoveredValue935;
                     int recoveredValue937 = com.spire.presentation.packages.sprpdga.spr_u2158__u2046__uFEFF__u2014_((long)(recoveredValue935));
                     int recoveredValue938 = recoveredValue937;
                     int recoveredValue939 = (recoveredValue937 & 255);
                     int recoveredValue940 = recoveredValue939;
                     recoveredValue990 = (long)(recoveredValue936);
            recoveredValue991 = (int)(recoveredValue940);
            recoveredValue992 = (int)(recoveredValue938);
                     break tryExitrecoveredValue919;
                  } catch (java.lang.IllegalStateException recoveredValue942) {
                     int recoveredValue943 = recoveredValue26;
                     int recoveredValue944 = (recoveredValue12 + 1);
                     byte recoveredValue945 = recoveredValue3[recoveredValue944];
                     int recoveredValue946 = (recoveredValue945 & 255);
                     int recoveredValue947 = (recoveredValue946 << 8);
                     int recoveredValue948 = (recoveredValue12 + 0);
                     byte recoveredValue949 = recoveredValue3[recoveredValue948];
                     int recoveredValue950 = (recoveredValue949 & 255);
                     int recoveredValue951 = (recoveredValue947 | recoveredValue950);
                     byte recoveredValue952 = com.spire.presentation.packages.sprpdga.spr_u2019__u00A9__uFEFF__u2014_((int)(recoveredValue951));
                     int recoveredValue953 = (recoveredValue952 & 255);
                     int recoveredValue954 = recoveredValue953;
                     if (recoveredValue26 == 0) {
                        int recoveredValue955 = (recoveredValue943 << 24);
                        int recoveredValue956 = (recoveredValue695 << 16);
                        int recoveredValue957 = (recoveredValue955 | recoveredValue956);
                        int recoveredValue958 = (recoveredValue917 << 8);
                        int recoveredValue959 = (recoveredValue957 | recoveredValue958);
                        int recoveredValue960 = (recoveredValue959 | recoveredValue954);
                        int recoveredValue961 = recoveredValue960;
                        int recoveredValue962 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                        int recoveredValue963 = (recoveredValue962 + recoveredValue13);
                        int recoveredValue964 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                        int recoveredValue965 = recoveredValue12 + (8);
                        int recoveredValue966 = (recoveredValue964 + recoveredValue7);
                        ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue963), (int)(recoveredValue966), (int)(recoveredValue961));
                        int recoveredValue967 = recoveredValue13 + (1);
                        int recoveredValue968 = (int)(recoveredValue965);
                        int recoveredValue969 = (int)(recoveredValue967);
                        int recoveredValue970 = (int)(recoveredValue967);
                        recoveredValue12 = recoveredValue968;
                        recoveredValue13 = recoveredValue969;
                        recoveredValue14 = recoveredValue970;
                        continue looprecoveredValue15;
                     } else {
                        int recoveredValue971 = (recoveredValue954 * 255);
                        int recoveredValue972 = (recoveredValue971 / recoveredValue26);
                        int recoveredValue973 = recoveredValue972;
                        int recoveredValue974 = (recoveredValue943 << 24);
                        int recoveredValue975 = (recoveredValue695 << 16);
                        int recoveredValue976 = (recoveredValue974 | recoveredValue975);
                        int recoveredValue977 = (recoveredValue917 << 8);
                        int recoveredValue978 = (recoveredValue976 | recoveredValue977);
                        int recoveredValue979 = (recoveredValue978 | recoveredValue973);
                        int recoveredValue980 = recoveredValue979;
                        int recoveredValue981 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                        int recoveredValue982 = (recoveredValue981 + recoveredValue13);
                        int recoveredValue983 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                        int recoveredValue984 = recoveredValue12 + (8);
                        int recoveredValue985 = (recoveredValue983 + recoveredValue7);
                        ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue982), (int)(recoveredValue985), (int)(recoveredValue980));
                        int recoveredValue986 = recoveredValue13 + (1);
                        int recoveredValue987 = (int)(recoveredValue984);
                        int recoveredValue988 = (int)(recoveredValue986);
                        int recoveredValue989 = (int)(recoveredValue986);
                        recoveredValue12 = recoveredValue987;
                        recoveredValue13 = recoveredValue988;
                        recoveredValue14 = recoveredValue989;
                        continue looprecoveredValue15;
                     }
                  }
                  }
                  int recoveredValue993 = (recoveredValue694 << 24);
                  int recoveredValue994 = (recoveredValue695 << 16);
                  int recoveredValue995 = (recoveredValue993 | recoveredValue994);
                  int recoveredValue996 = (recoveredValue917 << 8);
                  int recoveredValue997 = (recoveredValue995 | recoveredValue996);
                  int recoveredValue998 = (recoveredValue997 | recoveredValue991);
                  int recoveredValue999 = recoveredValue998;
                  int recoveredValue1000 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
                  int recoveredValue1001 = (recoveredValue1000 + recoveredValue13);
                  int recoveredValue1002 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
                  int recoveredValue1003 = recoveredValue12 + (8);
                  int recoveredValue1004 = (recoveredValue1002 + recoveredValue7);
                  ((java.awt.image.BufferedImage)(recoveredValue1)).setRGB((int)(recoveredValue1001), (int)(recoveredValue1004), (int)(recoveredValue999));
                  int recoveredValue1005 = recoveredValue13 + (1);
                  int recoveredValue1006 = (int)(recoveredValue1003);
                  int recoveredValue1007 = (int)(recoveredValue1005);
                  int recoveredValue1008 = (int)(recoveredValue1005);
                  recoveredValue12 = recoveredValue1006;
                  recoveredValue13 = recoveredValue1007;
                  recoveredValue14 = recoveredValue1008;
                  continue looprecoveredValue15;
               }
            }
         }
      }
   }

   public sprodea(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }

   private int spr_u222D__u2121_(byte[] arg0, int arg1) {
      int recoveredValue0 = (arg1 + 6);
      byte recoveredValue1 = arg0[recoveredValue0];
      int recoveredValue2 = (recoveredValue1 & 255);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (arg1 + 7);
      byte recoveredValue5 = arg0[recoveredValue4];
      int recoveredValue6 = (recoveredValue5 & 255);
      int recoveredValue7 = (recoveredValue6 * 255);
      int recoveredValue8 = (recoveredValue7 + recoveredValue3);
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = (recoveredValue8 >> 5);
      if (recoveredValue10 <= 255) {
         int recoveredValue11 = (recoveredValue9 >> 5);
         int recoveredValue12 = (recoveredValue11 & 255);
         return (int)(recoveredValue12);
      } else {
         byte recoveredValue13 = com.spire.presentation.packages.sprpdga.spr_u2019__u00A9__uFEFF__u2014_((int)(recoveredValue9));
         int recoveredValue14 = (recoveredValue13 & 255);
         return (int)(recoveredValue14);
      }
   }
}
