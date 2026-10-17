package com.spire.presentation.packages;

public class sprzbg {
   private static int spr_u2019_ = 16;
   private final int spr_u00B6_;
   private final int spr_u201C_;
   private final sprfyf spr_u2018_;
   private final int spr_u2020_;
   private static final int spr_u2026_ = 64;
   private final spryag spr_u203C_;
   private final int spr_u201D_;
   private final int spr_u2031_;

   public void spr_u25D1__u2242_/* $VF was: spr◑≂ */(short[][][] ashort, short[][] ashort1, short[][] ashort2, int i) {
      int j;
      int k;
      for (int i1 = j = 0; i1 < this.spr_u00B6_; i1 = ++j) {
         for (int l = k = 0; l < this.spr_u00B6_; l = ++k) {
            if (i == 1) {
               this.spr_u00B6__u2243_/* $VF was: spr¶≃ */(ashort[k][j], ashort1[k], ashort2[j]);
            } else {
               this.spr_u00B6__u2243_/* $VF was: spr¶≃ */(ashort[j][k], ashort1[k], ashort2[j]);
            }
         }
      }
   }

   public void spr_u2023__u2243_/* $VF was: spr‣≃ */(short[][][] ashort, byte[] abyte) {
      byte[] abyte2 = new byte[this.spr_u00B6_ * this.spr_u2018_.spr_u258C__u2242_/* $VF was: spr▌≂ */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2018_.spr_u2042_.spr_u2532__u2243_/* $VF was: spr┲≃ */(abyte1, abyte, this.spr_u2018_.spr_u2507__u2243_/* $VF was: spr┇≃ */(), abyte1.length);

      int i;
      for (int j = i = 0; j < this.spr_u00B6_; j = i) {
         this.spr_u203C_.spr_u251A__u2243_/* $VF was: spr┚≃ */(abyte1, i * this.spr_u2018_.spr_u258C__u2242_/* $VF was: spr▌≂ */(), ashort[i++]);
      }
   }

   public sprzbg(sprfyf sprfyf) {
      this.spr_u2018_ = sprfyf;
      this.spr_u00B6_ = sprfyf.spr_u2522__u2243_/* $VF was: spr┢≃ */();
      this.spr_u2020_ = sprfyf.spr_u3020__u2242_/* $VF was: spr〠≂ */();
      this.spr_u201C_ = this.spr_u2020_ << 1;
      this.spr_u201D_ = this.spr_u2020_ >> 2;
      this.spr_u2031_ = 2 * this.spr_u201D_ - 1;
      this.spr_u203C_ = sprfyf.spr_u215D__u2242_/* $VF was: spr⅝≂ */();
   }

   public void spr_u2440__u2242_/* $VF was: spr⑀≂ */(short[][] ashort, short[][] ashort1, short[] ashort2) {
      int i;
      for (int j = i = 0; j < this.spr_u00B6_; j = i) {
         this.spr_u00B6__u2243_/* $VF was: spr¶≃ */(ashort[i], ashort1[i++], ashort2);
      }
   }

   public void spr_u250C__u2242_/* $VF was: spr┌≂ */(short[][] ashort, byte[] abyte) {
      byte[] abyte2 = new byte[this.spr_u00B6_ * this.spr_u2018_.spr_u2510__u2243_/* $VF was: spr┐≃ */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2018_.spr_u2042_.spr_u2532__u2243_/* $VF was: spr┲≃ */(abyte1, abyte, this.spr_u2018_.spr_u252C__u2242_/* $VF was: spr┬≂ */(), abyte1.length);

      int i;
      for (int i1 = i = 0; i1 < this.spr_u00B6_; i1 = ++i) {
         int j;
         if (!this.spr_u2018_.spr_uFE3B_) {
            this.spr_u2530__u2243_/* $VF was: spr┰≃ */(ashort[i], abyte1, i * this.spr_u2018_.spr_u2510__u2243_/* $VF was: spr┐≃ */());
         } else {
            for (int k = j = 0; k < this.spr_u2020_ / 4; k = j) {
               ashort[i][4 * j] = (short)((abyte1[j + i * this.spr_u2018_.spr_u2510__u2243_/* $VF was: spr┐≃ */()] & 3 ^ 2) - 2);
               ashort[i][4 * j + 1] = (short)((abyte1[j + i * this.spr_u2018_.spr_u2510__u2243_/* $VF was: spr┐≃ */()] >>> 2 & 3 ^ 2) - 2);
               ashort[i][4 * j + 2] = (short)((abyte1[j + i * this.spr_u2018_.spr_u2510__u2243_/* $VF was: spr┐≃ */()] >>> 4 & 3 ^ 2) - 2);
               short[] ashort1 = ashort[i];
               int l = 4 * j + 3;
               short short1 = (short)((abyte1[j + i * this.spr_u2018_.spr_u2510__u2243_/* $VF was: spr┐≃ */()] >>> 6 & 3 ^ 2) - 2);
               j++;
               ashort1[l] = short1;
            }
         }
      }
   }

   private void spr_u00B6__u2243_(short[] arg0, short[] arg1, short[] arg2) {
      short[] var10000 = new short[2 * this.spr_u2020_];
      short var10002 = 1;
      short[] var5 = var10000;
      this.spr_u252F__u2243_(arg0, arg1, var5);

      int var4;
      for(int var6 = var4 = this.spr_u2020_; var6 < 2 * this.spr_u2020_; var6 = var4) {
         int var10001 = var4 - this.spr_u2020_;
         var10002 = (short)(arg2[var10001] + (var5[var4 - this.spr_u2020_] - var5[var4]));
         ++var4;
         arg2[var10001] = var10002;
      }

   }

   private void spr_u252F__u2243_(short[] arg0, short[] arg1, short[] arg2) {
      int recoveredValue0 = 43691;
      int recoveredValue1 = 36409;
      int recoveredValue2 = 61167;
      int recoveredValue3 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
      int[] recoveredValue4 = new int[recoveredValue3];
      int[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
      int[] recoveredValue7 = new int[recoveredValue6];
      int[] recoveredValue8 = recoveredValue7;
      int recoveredValue9 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
      int[] recoveredValue10 = new int[recoveredValue9];
      int[] recoveredValue11 = recoveredValue10;
      int recoveredValue12 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
      int[] recoveredValue13 = new int[recoveredValue12];
      int[] recoveredValue14 = recoveredValue13;
      int recoveredValue15 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
      int[] recoveredValue16 = new int[recoveredValue15];
      int[] recoveredValue17 = recoveredValue16;
      int recoveredValue18 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
      int[] recoveredValue19 = new int[recoveredValue18];
      int[] recoveredValue20 = recoveredValue19;
      int recoveredValue21 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
      int[] recoveredValue22 = new int[recoveredValue21];
      int[] recoveredValue23 = recoveredValue22;
      int recoveredValue24 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
      int[] recoveredValue25 = new int[recoveredValue24];
      int[] recoveredValue26 = recoveredValue25;
      int recoveredValue27 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
      int[] recoveredValue28 = new int[recoveredValue27];
      int[] recoveredValue29 = recoveredValue28;
      int recoveredValue30 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
      int[] recoveredValue31 = new int[recoveredValue30];
      int[] recoveredValue32 = recoveredValue31;
      int recoveredValue33 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
      int[] recoveredValue34 = new int[recoveredValue33];
      int[] recoveredValue35 = recoveredValue34;
      int recoveredValue36 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
      int[] recoveredValue37 = new int[recoveredValue36];
      int[] recoveredValue38 = recoveredValue37;
      int recoveredValue39 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
      int[] recoveredValue40 = new int[recoveredValue39];
      int[] recoveredValue41 = recoveredValue40;
      int recoveredValue42 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
      int[] recoveredValue43 = new int[recoveredValue42];
      int[] recoveredValue44 = recoveredValue43;
      int recoveredValue45 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u2031_;
      int[] recoveredValue46 = new int[recoveredValue45];
      int[] recoveredValue47 = recoveredValue46;
      int recoveredValue48 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u2031_;
      int[] recoveredValue49 = new int[recoveredValue48];
      int[] recoveredValue50 = recoveredValue49;
      int recoveredValue51 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u2031_;
      int[] recoveredValue52 = new int[recoveredValue51];
      int[] recoveredValue53 = recoveredValue52;
      int recoveredValue54 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u2031_;
      int[] recoveredValue55 = new int[recoveredValue54];
      int[] recoveredValue56 = recoveredValue55;
      int recoveredValue57 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u2031_;
      int[] recoveredValue58 = new int[recoveredValue57];
      int[] recoveredValue59 = recoveredValue58;
      int recoveredValue60 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u2031_;
      int[] recoveredValue61 = new int[recoveredValue60];
      int[] recoveredValue62 = recoveredValue61;
      int recoveredValue63 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u2031_;
      int[] recoveredValue64 = new int[recoveredValue63];
      int[] recoveredValue65 = recoveredValue64;
      short[] recoveredValue66 = arg2;
      int recoveredValue67 = 0;
      int recoveredValue68 = (int)(recoveredValue67);
      int recoveredValue69 = (int)(0);
      looprecoveredValue70: while (true) {
         int recoveredValue71 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
         if (recoveredValue69 >= recoveredValue71) {
            int recoveredValue72 = 0;
            int recoveredValue73 = (int)(recoveredValue72);
            int recoveredValue74 = (int)(0);
            looprecoveredValue75: while (true) {
               int recoveredValue76 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
               if (recoveredValue74 >= recoveredValue76) {
                  this.spr_u2326__u2243_((int[])(recoveredValue5), (int[])(recoveredValue26), (int[])(recoveredValue47));
                  this.spr_u2326__u2243_((int[])(recoveredValue8), (int[])(recoveredValue29), (int[])(recoveredValue50));
                  this.spr_u2326__u2243_((int[])(recoveredValue11), (int[])(recoveredValue32), (int[])(recoveredValue53));
                  this.spr_u2326__u2243_((int[])(recoveredValue14), (int[])(recoveredValue35), (int[])(recoveredValue56));
                  this.spr_u2326__u2243_((int[])(recoveredValue17), (int[])(recoveredValue38), (int[])(recoveredValue59));
                  this.spr_u2326__u2243_((int[])(recoveredValue20), (int[])(recoveredValue41), (int[])(recoveredValue62));
                  this.spr_u2326__u2243_((int[])(recoveredValue23), (int[])(recoveredValue44), (int[])(recoveredValue65));
                  int recoveredValue77 = 0;
                  int recoveredValue78 = (int)(recoveredValue77);
                  int recoveredValue79 = (int)(0);
                  looprecoveredValue80: while (true) {
                     int recoveredValue81 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u2031_;
                     if (recoveredValue79 >= recoveredValue81) {
                        return;
                     } else {
                        int recoveredValue82 = recoveredValue47[recoveredValue78];
                        int recoveredValue83 = recoveredValue82;
                        int recoveredValue84 = recoveredValue50[recoveredValue78];
                        int recoveredValue85 = recoveredValue84;
                        int recoveredValue86 = recoveredValue53[recoveredValue78];
                        int recoveredValue87 = recoveredValue86;
                        int recoveredValue88 = recoveredValue56[recoveredValue78];
                        int recoveredValue89 = recoveredValue88;
                        int recoveredValue90 = recoveredValue59[recoveredValue78];
                        int recoveredValue91 = recoveredValue90;
                        int recoveredValue92 = recoveredValue62[recoveredValue78];
                        int recoveredValue93 = recoveredValue92;
                        int recoveredValue94 = recoveredValue65[recoveredValue78];
                        int recoveredValue95 = recoveredValue94;
                        int recoveredValue96 = (recoveredValue85 + recoveredValue91);
                        int recoveredValue97 = recoveredValue96;
                        int recoveredValue98 = (recoveredValue93 - recoveredValue91);
                        int recoveredValue99 = recoveredValue98;
                        int recoveredValue100 = (recoveredValue89 & 65535);
                        int recoveredValue101 = (recoveredValue87 & 65535);
                        int recoveredValue102 = (recoveredValue100 - recoveredValue101);
                        int recoveredValue103 = (recoveredValue102 >>> 1);
                        int recoveredValue104 = recoveredValue103;
                        int recoveredValue105 = (recoveredValue91 - recoveredValue83);
                        int recoveredValue106 = recoveredValue105;
                        int recoveredValue107 = (recoveredValue95 << 6);
                        int recoveredValue108 = (recoveredValue105 - recoveredValue107);
                        int recoveredValue109 = recoveredValue108;
                        int recoveredValue110 = (recoveredValue108 << 1);
                        int recoveredValue111 = (recoveredValue110 + recoveredValue99);
                        int recoveredValue112 = recoveredValue111;
                        int recoveredValue113 = (recoveredValue87 + recoveredValue104);
                        int recoveredValue114 = recoveredValue113;
                        int recoveredValue115 = (recoveredValue114 << 6);
                        int recoveredValue116 = (recoveredValue97 - recoveredValue115);
                        int recoveredValue117 = (recoveredValue116 - recoveredValue114);
                        int recoveredValue118 = recoveredValue117;
                        int recoveredValue119 = (recoveredValue114 - recoveredValue95);
                        int recoveredValue120 = recoveredValue119;
                        int recoveredValue121 = (recoveredValue119 - recoveredValue83);
                        int recoveredValue122 = recoveredValue121;
                        int recoveredValue123 = (45 * recoveredValue122);
                        int recoveredValue124 = (recoveredValue118 + recoveredValue123);
                        int recoveredValue125 = recoveredValue124;
                        int recoveredValue126 = (recoveredValue112 & 65535);
                        int recoveredValue127 = (recoveredValue122 << 3);
                        int recoveredValue128 = (recoveredValue126 - recoveredValue127);
                        int recoveredValue129 = (recoveredValue128 * recoveredValue0);
                        int recoveredValue130 = (recoveredValue129 >> 3);
                        int recoveredValue131 = recoveredValue130;
                        int recoveredValue132 = (recoveredValue99 + recoveredValue125);
                        int recoveredValue133 = recoveredValue132;
                        int recoveredValue134 = (recoveredValue125 & 65535);
                        int recoveredValue135 = (recoveredValue104 & 65535);
                        int recoveredValue136 = (recoveredValue135 << 4);
                        int recoveredValue137 = (recoveredValue134 + recoveredValue136);
                        int recoveredValue138 = (recoveredValue137 * recoveredValue1);
                        int recoveredValue139 = (recoveredValue138 >> 1);
                        int recoveredValue140 = recoveredValue139;
                        int recoveredValue141 = (recoveredValue104 + recoveredValue140);
                        int recoveredValue142 = -(recoveredValue141);
                        int recoveredValue143 = recoveredValue142;
                        int recoveredValue144 = (recoveredValue140 & 65535);
                        int recoveredValue145 = (30 * recoveredValue144);
                        int recoveredValue146 = (recoveredValue133 & 65535);
                        int recoveredValue147 = (recoveredValue145 - recoveredValue146);
                        int recoveredValue148 = (recoveredValue147 * recoveredValue2);
                        int recoveredValue149 = (recoveredValue148 >> 2);
                        int recoveredValue150 = recoveredValue149;
                        int recoveredValue151 = (recoveredValue122 - recoveredValue131);
                        int recoveredValue152 = recoveredValue151;
                        int recoveredValue153 = (recoveredValue140 - recoveredValue150);
                        int recoveredValue154 = recoveredValue153;
                        short recoveredValue155 = recoveredValue66[recoveredValue78];
                        int recoveredValue156 = (recoveredValue95 & 65535);
                        int recoveredValue157 = (recoveredValue155 + recoveredValue156);
                        short recoveredValue158 = (short)(recoveredValue157);
                        recoveredValue66[recoveredValue78] = recoveredValue158;
                        int recoveredValue159 = (recoveredValue78 + 64);
                        short recoveredValue160 = recoveredValue66[recoveredValue159];
                        int recoveredValue161 = (recoveredValue150 & 65535);
                        int recoveredValue162 = (recoveredValue160 + recoveredValue161);
                        short recoveredValue163 = (short)(recoveredValue162);
                        recoveredValue66[recoveredValue159] = recoveredValue163;
                        int recoveredValue164 = (recoveredValue78 + 128);
                        short recoveredValue165 = recoveredValue66[recoveredValue164];
                        int recoveredValue166 = (recoveredValue131 & 65535);
                        int recoveredValue167 = (recoveredValue165 + recoveredValue166);
                        short recoveredValue168 = (short)(recoveredValue167);
                        recoveredValue66[recoveredValue164] = recoveredValue168;
                        int recoveredValue169 = (recoveredValue78 + 192);
                        short recoveredValue170 = recoveredValue66[recoveredValue169];
                        int recoveredValue171 = (recoveredValue143 & 65535);
                        int recoveredValue172 = (recoveredValue170 + recoveredValue171);
                        short recoveredValue173 = (short)(recoveredValue172);
                        recoveredValue66[recoveredValue169] = recoveredValue173;
                        int recoveredValue174 = (recoveredValue78 + 256);
                        short recoveredValue175 = recoveredValue66[recoveredValue174];
                        int recoveredValue176 = (recoveredValue152 & 65535);
                        int recoveredValue177 = (recoveredValue175 + recoveredValue176);
                        short recoveredValue178 = (short)(recoveredValue177);
                        recoveredValue66[recoveredValue174] = recoveredValue178;
                        int recoveredValue179 = (recoveredValue78 + 320);
                        short recoveredValue180 = recoveredValue66[recoveredValue179];
                        int recoveredValue181 = (recoveredValue154 & 65535);
                        int recoveredValue182 = (recoveredValue180 + recoveredValue181);
                        short recoveredValue183 = (short)(recoveredValue182);
                        recoveredValue66[recoveredValue179] = recoveredValue183;
                        int recoveredValue184 = (recoveredValue78 + 384);
                        short recoveredValue185 = recoveredValue66[recoveredValue184];
                        int recoveredValue186 = (recoveredValue83 & 65535);
                        int recoveredValue187 = (recoveredValue185 + recoveredValue186);
                        short recoveredValue188 = (short)(recoveredValue187);
                        int recoveredValue189 = recoveredValue78 + (1);
                        recoveredValue66[recoveredValue184] = recoveredValue188;
                        int recoveredValue190 = (int)(recoveredValue189);
                        int recoveredValue191 = (int)(recoveredValue189);
                        recoveredValue78 = recoveredValue190;
                        recoveredValue79 = recoveredValue191;
                        continue looprecoveredValue80;
                     }
                  }
               } else {
                  short recoveredValue192 = arg1[recoveredValue73];
                  short recoveredValue193 = recoveredValue192;
                  int recoveredValue194 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
                  int recoveredValue195 = (recoveredValue73 + recoveredValue194);
                  short recoveredValue196 = arg1[recoveredValue195];
                  short recoveredValue197 = recoveredValue196;
                  int recoveredValue198 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
                  int recoveredValue199 = (recoveredValue198 * 2);
                  int recoveredValue200 = (recoveredValue73 + recoveredValue199);
                  short recoveredValue201 = arg1[recoveredValue200];
                  short recoveredValue202 = recoveredValue201;
                  int recoveredValue203 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
                  int recoveredValue204 = (recoveredValue203 * 3);
                  int recoveredValue205 = (recoveredValue73 + recoveredValue204);
                  short recoveredValue206 = arg1[recoveredValue205];
                  short recoveredValue207 = recoveredValue206;
                  int recoveredValue208 = (recoveredValue193 + recoveredValue202);
                  int recoveredValue209 = recoveredValue208;
                  int recoveredValue210 = (recoveredValue197 + recoveredValue207);
                  int recoveredValue211 = recoveredValue210;
                  int recoveredValue212 = (recoveredValue209 + recoveredValue211);
                  int recoveredValue213 = recoveredValue212;
                  int recoveredValue214 = (recoveredValue209 - recoveredValue211);
                  int recoveredValue215 = recoveredValue214;
                  recoveredValue32[recoveredValue73] = recoveredValue213;
                  recoveredValue35[recoveredValue73] = recoveredValue215;
                  int recoveredValue216 = (recoveredValue193 << 2);
                  int recoveredValue217 = (recoveredValue216 + recoveredValue202);
                  int recoveredValue218 = (recoveredValue217 << 1);
                  int recoveredValue219 = recoveredValue218;
                  int recoveredValue220 = (recoveredValue197 << 2);
                  int recoveredValue221 = (recoveredValue220 + recoveredValue207);
                  int recoveredValue222 = recoveredValue221;
                  int recoveredValue223 = (recoveredValue219 + recoveredValue222);
                  int recoveredValue224 = recoveredValue223;
                  int recoveredValue225 = (recoveredValue219 - recoveredValue222);
                  int recoveredValue226 = recoveredValue225;
                  recoveredValue38[recoveredValue73] = recoveredValue224;
                  recoveredValue41[recoveredValue73] = recoveredValue226;
                  int recoveredValue227 = (recoveredValue207 << 3);
                  int recoveredValue228 = (recoveredValue202 << 2);
                  int recoveredValue229 = (recoveredValue227 + recoveredValue228);
                  int recoveredValue230 = (recoveredValue197 << 1);
                  int recoveredValue231 = (recoveredValue229 + recoveredValue230);
                  int recoveredValue232 = (recoveredValue231 + recoveredValue193);
                  int recoveredValue233 = recoveredValue232;
                  recoveredValue29[recoveredValue73] = recoveredValue233;
                  recoveredValue44[recoveredValue73] = recoveredValue193;
                  int recoveredValue234 = recoveredValue73 + (1);
                  recoveredValue26[recoveredValue73] = recoveredValue207;
                  int recoveredValue235 = (int)(recoveredValue234);
                  int recoveredValue236 = (int)(recoveredValue234);
                  recoveredValue73 = recoveredValue235;
                  recoveredValue74 = recoveredValue236;
                  continue looprecoveredValue75;
               }
            }
         } else {
            short recoveredValue237 = arg0[recoveredValue68];
            short recoveredValue238 = recoveredValue237;
            int recoveredValue239 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
            int recoveredValue240 = (recoveredValue68 + recoveredValue239);
            short recoveredValue241 = arg0[recoveredValue240];
            short recoveredValue242 = recoveredValue241;
            int recoveredValue243 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
            int recoveredValue244 = (recoveredValue243 * 2);
            int recoveredValue245 = (recoveredValue68 + recoveredValue244);
            short recoveredValue246 = arg0[recoveredValue245];
            short recoveredValue247 = recoveredValue246;
            int recoveredValue248 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u201D_;
            int recoveredValue249 = (recoveredValue248 * 3);
            int recoveredValue250 = (recoveredValue68 + recoveredValue249);
            short recoveredValue251 = arg0[recoveredValue250];
            short recoveredValue252 = recoveredValue251;
            int recoveredValue253 = (recoveredValue238 + recoveredValue247);
            short recoveredValue254 = (short)(recoveredValue253);
            short recoveredValue255 = recoveredValue254;
            int recoveredValue256 = (recoveredValue242 + recoveredValue252);
            short recoveredValue257 = (short)(recoveredValue256);
            short recoveredValue258 = recoveredValue257;
            int recoveredValue259 = (recoveredValue255 + recoveredValue258);
            short recoveredValue260 = (short)(recoveredValue259);
            short recoveredValue261 = recoveredValue260;
            int recoveredValue262 = (recoveredValue255 - recoveredValue258);
            short recoveredValue263 = (short)(recoveredValue262);
            short recoveredValue264 = recoveredValue263;
            recoveredValue11[recoveredValue68] = recoveredValue261;
            recoveredValue14[recoveredValue68] = recoveredValue264;
            int recoveredValue265 = (recoveredValue238 << 2);
            int recoveredValue266 = (recoveredValue265 + recoveredValue247);
            int recoveredValue267 = (recoveredValue266 << 1);
            short recoveredValue268 = (short)(recoveredValue267);
            short recoveredValue269 = recoveredValue268;
            int recoveredValue270 = (recoveredValue242 << 2);
            int recoveredValue271 = (recoveredValue270 + recoveredValue252);
            short recoveredValue272 = (short)(recoveredValue271);
            short recoveredValue273 = recoveredValue272;
            int recoveredValue274 = (recoveredValue269 + recoveredValue273);
            short recoveredValue275 = (short)(recoveredValue274);
            short recoveredValue276 = recoveredValue275;
            int recoveredValue277 = (recoveredValue269 - recoveredValue273);
            short recoveredValue278 = (short)(recoveredValue277);
            short recoveredValue279 = recoveredValue278;
            recoveredValue17[recoveredValue68] = recoveredValue276;
            recoveredValue20[recoveredValue68] = recoveredValue279;
            int recoveredValue280 = (recoveredValue252 << 3);
            int recoveredValue281 = (recoveredValue247 << 2);
            int recoveredValue282 = (recoveredValue280 + recoveredValue281);
            int recoveredValue283 = (recoveredValue242 << 1);
            int recoveredValue284 = (recoveredValue282 + recoveredValue283);
            int recoveredValue285 = (recoveredValue284 + recoveredValue238);
            short recoveredValue286 = (short)(recoveredValue285);
            short recoveredValue287 = recoveredValue286;
            recoveredValue8[recoveredValue68] = recoveredValue287;
            recoveredValue23[recoveredValue68] = recoveredValue238;
            int recoveredValue288 = recoveredValue68 + (1);
            recoveredValue5[recoveredValue68] = recoveredValue252;
            int recoveredValue289 = (int)(recoveredValue288);
            int recoveredValue290 = (int)(recoveredValue288);
            recoveredValue68 = recoveredValue289;
            recoveredValue69 = recoveredValue290;
            continue looprecoveredValue70;
         }
      }
   }

   private void spr_u2530__u2243_(short[] arg0, byte[] arg1, int arg2) {
      int[] recoveredValue0 = new int[4];
      int[] recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = new int[4];
      int[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprfyf recoveredValue4 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u2018_;
      int recoveredValue5 = ((com.spire.presentation.packages.sprfyf)(recoveredValue4)).spr_u251F__u2242_();
      if (recoveredValue5 != 6) {
         com.spire.presentation.packages.sprfyf recoveredValue6 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u2018_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprfyf)(recoveredValue6)).spr_u251F__u2242_();
         if (recoveredValue7 != 8) {
            com.spire.presentation.packages.sprfyf recoveredValue8 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u2018_;
            int recoveredValue9 = ((com.spire.presentation.packages.sprfyf)(recoveredValue8)).spr_u251F__u2242_();
            if (recoveredValue9 != 10) {
               return;
            } else {
               int recoveredValue10 = 0;
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(0);
               looprecoveredValue13: while (true) {
                  int recoveredValue14 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u2020_;
                  int recoveredValue15 = (recoveredValue14 / 4);
                  if (recoveredValue12 >= recoveredValue15) {
                     return;
                  } else {
                     int recoveredValue16 = (5 * recoveredValue11);
                     int recoveredValue17 = (arg2 + recoveredValue16);
                     long recoveredValue18 = this.spr_u246B__u2243_((byte[])(arg1), (int)(recoveredValue17), (int)(5));
                     long recoveredValue19 = recoveredValue18;
                     long recoveredValue20 = 0L;
                     int recoveredValue21 = 0;
                     int recoveredValue22 = (int)(recoveredValue21);
                     long recoveredValue23 = (long)(recoveredValue20);
                     int recoveredValue24 = (int)(0);
                     looprecoveredValue25: while (true) {
                        if (recoveredValue24 >= 5) {
                           long recoveredValue26 = (recoveredValue23 & 31L);
                           int recoveredValue27 = (int)(recoveredValue26);
                           recoveredValue1[0] = recoveredValue27;
                           long recoveredValue28 = (recoveredValue23 >>> 5);
                           long recoveredValue29 = (recoveredValue28 & 31L);
                           int recoveredValue30 = (int)(recoveredValue29);
                           recoveredValue3[0] = recoveredValue30;
                           long recoveredValue31 = (recoveredValue23 >>> 10);
                           long recoveredValue32 = (recoveredValue31 & 31L);
                           int recoveredValue33 = (int)(recoveredValue32);
                           recoveredValue1[1] = recoveredValue33;
                           long recoveredValue34 = (recoveredValue23 >>> 15);
                           long recoveredValue35 = (recoveredValue34 & 31L);
                           int recoveredValue36 = (int)(recoveredValue35);
                           recoveredValue3[1] = recoveredValue36;
                           long recoveredValue37 = (recoveredValue23 >>> 20);
                           long recoveredValue38 = (recoveredValue37 & 31L);
                           int recoveredValue39 = (int)(recoveredValue38);
                           recoveredValue1[2] = recoveredValue39;
                           long recoveredValue40 = (recoveredValue23 >>> 25);
                           long recoveredValue41 = (recoveredValue40 & 31L);
                           int recoveredValue42 = (int)(recoveredValue41);
                           recoveredValue3[2] = recoveredValue42;
                           long recoveredValue43 = (recoveredValue23 >>> 30);
                           long recoveredValue44 = (recoveredValue43 & 31L);
                           int recoveredValue45 = (int)(recoveredValue44);
                           recoveredValue1[3] = recoveredValue45;
                           long recoveredValue46 = (recoveredValue23 >>> 35);
                           int recoveredValue47 = (int)(recoveredValue46);
                           recoveredValue3[3] = recoveredValue47;
                           int recoveredValue48 = (4 * recoveredValue11);
                           int recoveredValue49 = (recoveredValue48 + 0);
                           int recoveredValue50 = recoveredValue1[0];
                           int recoveredValue51 = recoveredValue3[0];
                           int recoveredValue52 = (recoveredValue50 - recoveredValue51);
                           short recoveredValue53 = (short)(recoveredValue52);
                           arg0[recoveredValue49] = recoveredValue53;
                           int recoveredValue54 = (4 * recoveredValue11);
                           int recoveredValue55 = (recoveredValue54 + 1);
                           int recoveredValue56 = recoveredValue1[1];
                           int recoveredValue57 = recoveredValue3[1];
                           int recoveredValue58 = (recoveredValue56 - recoveredValue57);
                           short recoveredValue59 = (short)(recoveredValue58);
                           arg0[recoveredValue55] = recoveredValue59;
                           int recoveredValue60 = (4 * recoveredValue11);
                           int recoveredValue61 = (recoveredValue60 + 2);
                           int recoveredValue62 = recoveredValue1[2];
                           int recoveredValue63 = recoveredValue3[2];
                           int recoveredValue64 = (recoveredValue62 - recoveredValue63);
                           short recoveredValue65 = (short)(recoveredValue64);
                           arg0[recoveredValue61] = recoveredValue65;
                           int recoveredValue66 = (4 * recoveredValue11);
                           int recoveredValue67 = (recoveredValue66 + 3);
                           int recoveredValue68 = recoveredValue1[3];
                           int recoveredValue69 = recoveredValue3[3];
                           int recoveredValue70 = (recoveredValue68 - recoveredValue69);
                           short recoveredValue71 = (short)(recoveredValue70);
                           int recoveredValue72 = recoveredValue11 + (1);
                           arg0[recoveredValue67] = recoveredValue71;
                           int recoveredValue73 = (int)(recoveredValue72);
                           int recoveredValue74 = (int)(recoveredValue72);
                           recoveredValue11 = recoveredValue73;
                           recoveredValue12 = recoveredValue74;
                           continue looprecoveredValue13;
                        } else {
                           long recoveredValue75 = (recoveredValue19 >>> recoveredValue22);
                           int recoveredValue76 = recoveredValue22 + (1);
                           long recoveredValue77 = (recoveredValue75 & 35468117025L);
                           long recoveredValue78 = (recoveredValue23 + recoveredValue77);
                           long recoveredValue79 = recoveredValue78;
                           int recoveredValue80 = (int)(recoveredValue76);
                           long recoveredValue81 = (long)(recoveredValue79);
                           int recoveredValue82 = (int)(recoveredValue76);
                           recoveredValue22 = recoveredValue80;
                           recoveredValue23 = recoveredValue81;
                           recoveredValue24 = recoveredValue82;
                           continue looprecoveredValue25;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue83 = 0;
            int recoveredValue84 = (int)(recoveredValue83);
            int recoveredValue85 = (int)(0);
            looprecoveredValue86: while (true) {
               int recoveredValue87 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u2020_;
               int recoveredValue88 = (recoveredValue87 / 4);
               if (recoveredValue85 >= recoveredValue88) {
                  return;
               } else {
                  int recoveredValue89 = (4 * recoveredValue84);
                  int recoveredValue90 = (arg2 + recoveredValue89);
                  long recoveredValue91 = this.spr_u246B__u2243_((byte[])(arg1), (int)(recoveredValue90), (int)(4));
                  int recoveredValue92 = (int)(recoveredValue91);
                  int recoveredValue93 = recoveredValue92;
                  int recoveredValue94 = 0;
                  int recoveredValue95 = 0;
                  int recoveredValue96 = (int)(recoveredValue95);
                  int recoveredValue97 = (int)(recoveredValue94);
                  int recoveredValue98 = (int)(0);
                  looprecoveredValue99: while (true) {
                     if (recoveredValue98 >= 4) {
                        int recoveredValue100 = (recoveredValue97 & 15);
                        recoveredValue1[0] = recoveredValue100;
                        int recoveredValue101 = (recoveredValue97 >>> 4);
                        int recoveredValue102 = (recoveredValue101 & 15);
                        recoveredValue3[0] = recoveredValue102;
                        int recoveredValue103 = (recoveredValue97 >>> 8);
                        int recoveredValue104 = (recoveredValue103 & 15);
                        recoveredValue1[1] = recoveredValue104;
                        int recoveredValue105 = (recoveredValue97 >>> 12);
                        int recoveredValue106 = (recoveredValue105 & 15);
                        recoveredValue3[1] = recoveredValue106;
                        int recoveredValue107 = (recoveredValue97 >>> 16);
                        int recoveredValue108 = (recoveredValue107 & 15);
                        recoveredValue1[2] = recoveredValue108;
                        int recoveredValue109 = (recoveredValue97 >>> 20);
                        int recoveredValue110 = (recoveredValue109 & 15);
                        recoveredValue3[2] = recoveredValue110;
                        int recoveredValue111 = (recoveredValue97 >>> 24);
                        int recoveredValue112 = (recoveredValue111 & 15);
                        recoveredValue1[3] = recoveredValue112;
                        int recoveredValue113 = (recoveredValue97 >>> 28);
                        recoveredValue3[3] = recoveredValue113;
                        int recoveredValue114 = (4 * recoveredValue84);
                        int recoveredValue115 = (recoveredValue114 + 0);
                        int recoveredValue116 = recoveredValue1[0];
                        int recoveredValue117 = recoveredValue3[0];
                        int recoveredValue118 = (recoveredValue116 - recoveredValue117);
                        short recoveredValue119 = (short)(recoveredValue118);
                        arg0[recoveredValue115] = recoveredValue119;
                        int recoveredValue120 = (4 * recoveredValue84);
                        int recoveredValue121 = (recoveredValue120 + 1);
                        int recoveredValue122 = recoveredValue1[1];
                        int recoveredValue123 = recoveredValue3[1];
                        int recoveredValue124 = (recoveredValue122 - recoveredValue123);
                        short recoveredValue125 = (short)(recoveredValue124);
                        arg0[recoveredValue121] = recoveredValue125;
                        int recoveredValue126 = (4 * recoveredValue84);
                        int recoveredValue127 = (recoveredValue126 + 2);
                        int recoveredValue128 = recoveredValue1[2];
                        int recoveredValue129 = recoveredValue3[2];
                        int recoveredValue130 = (recoveredValue128 - recoveredValue129);
                        short recoveredValue131 = (short)(recoveredValue130);
                        arg0[recoveredValue127] = recoveredValue131;
                        int recoveredValue132 = (4 * recoveredValue84);
                        int recoveredValue133 = (recoveredValue132 + 3);
                        int recoveredValue134 = recoveredValue1[3];
                        int recoveredValue135 = recoveredValue3[3];
                        int recoveredValue136 = (recoveredValue134 - recoveredValue135);
                        short recoveredValue137 = (short)(recoveredValue136);
                        int recoveredValue138 = recoveredValue84 + (1);
                        arg0[recoveredValue133] = recoveredValue137;
                        int recoveredValue139 = (int)(recoveredValue138);
                        int recoveredValue140 = (int)(recoveredValue138);
                        recoveredValue84 = recoveredValue139;
                        recoveredValue85 = recoveredValue140;
                        continue looprecoveredValue86;
                     } else {
                        int recoveredValue141 = (recoveredValue93 >>> recoveredValue96);
                        int recoveredValue142 = recoveredValue96 + (1);
                        int recoveredValue143 = (recoveredValue141 & 286331153);
                        int recoveredValue144 = (recoveredValue97 + recoveredValue143);
                        int recoveredValue145 = recoveredValue144;
                        int recoveredValue146 = (int)(recoveredValue142);
                        int recoveredValue147 = (int)(recoveredValue145);
                        int recoveredValue148 = (int)(recoveredValue142);
                        recoveredValue96 = recoveredValue146;
                        recoveredValue97 = recoveredValue147;
                        recoveredValue98 = recoveredValue148;
                        continue looprecoveredValue99;
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue149 = 0;
         int recoveredValue150 = (int)(recoveredValue149);
         int recoveredValue151 = (int)(0);
         looprecoveredValue152: while (true) {
            int recoveredValue153 = ((com.spire.presentation.packages.sprzbg)(this)).spr_u2020_;
            int recoveredValue154 = (recoveredValue153 / 4);
            if (recoveredValue151 >= recoveredValue154) {
               return;
            } else {
               int recoveredValue155 = (3 * recoveredValue150);
               int recoveredValue156 = (arg2 + recoveredValue155);
               long recoveredValue157 = this.spr_u246B__u2243_((byte[])(arg1), (int)(recoveredValue156), (int)(3));
               int recoveredValue158 = (int)(recoveredValue157);
               int recoveredValue159 = recoveredValue158;
               int recoveredValue160 = 0;
               int recoveredValue161 = 0;
               int recoveredValue162 = (int)(recoveredValue161);
               int recoveredValue163 = (int)(recoveredValue160);
               int recoveredValue164 = (int)(0);
               looprecoveredValue165: while (true) {
                  if (recoveredValue164 >= 3) {
                     int recoveredValue166 = (recoveredValue163 & 7);
                     recoveredValue1[0] = recoveredValue166;
                     int recoveredValue167 = (recoveredValue163 >>> 3);
                     int recoveredValue168 = (recoveredValue167 & 7);
                     recoveredValue3[0] = recoveredValue168;
                     int recoveredValue169 = (recoveredValue163 >>> 6);
                     int recoveredValue170 = (recoveredValue169 & 7);
                     recoveredValue1[1] = recoveredValue170;
                     int recoveredValue171 = (recoveredValue163 >>> 9);
                     int recoveredValue172 = (recoveredValue171 & 7);
                     recoveredValue3[1] = recoveredValue172;
                     int recoveredValue173 = (recoveredValue163 >>> 12);
                     int recoveredValue174 = (recoveredValue173 & 7);
                     recoveredValue1[2] = recoveredValue174;
                     int recoveredValue175 = (recoveredValue163 >>> 15);
                     int recoveredValue176 = (recoveredValue175 & 7);
                     recoveredValue3[2] = recoveredValue176;
                     int recoveredValue177 = (recoveredValue163 >>> 18);
                     int recoveredValue178 = (recoveredValue177 & 7);
                     recoveredValue1[3] = recoveredValue178;
                     int recoveredValue179 = (recoveredValue163 >>> 21);
                     recoveredValue3[3] = recoveredValue179;
                     int recoveredValue180 = (4 * recoveredValue150);
                     int recoveredValue181 = (recoveredValue180 + 0);
                     int recoveredValue182 = recoveredValue1[0];
                     int recoveredValue183 = recoveredValue3[0];
                     int recoveredValue184 = (recoveredValue182 - recoveredValue183);
                     short recoveredValue185 = (short)(recoveredValue184);
                     arg0[recoveredValue181] = recoveredValue185;
                     int recoveredValue186 = (4 * recoveredValue150);
                     int recoveredValue187 = (recoveredValue186 + 1);
                     int recoveredValue188 = recoveredValue1[1];
                     int recoveredValue189 = recoveredValue3[1];
                     int recoveredValue190 = (recoveredValue188 - recoveredValue189);
                     short recoveredValue191 = (short)(recoveredValue190);
                     arg0[recoveredValue187] = recoveredValue191;
                     int recoveredValue192 = (4 * recoveredValue150);
                     int recoveredValue193 = (recoveredValue192 + 2);
                     int recoveredValue194 = recoveredValue1[2];
                     int recoveredValue195 = recoveredValue3[2];
                     int recoveredValue196 = (recoveredValue194 - recoveredValue195);
                     short recoveredValue197 = (short)(recoveredValue196);
                     arg0[recoveredValue193] = recoveredValue197;
                     int recoveredValue198 = (4 * recoveredValue150);
                     int recoveredValue199 = (recoveredValue198 + 3);
                     int recoveredValue200 = recoveredValue1[3];
                     int recoveredValue201 = recoveredValue3[3];
                     int recoveredValue202 = (recoveredValue200 - recoveredValue201);
                     short recoveredValue203 = (short)(recoveredValue202);
                     int recoveredValue204 = recoveredValue150 + (1);
                     arg0[recoveredValue199] = recoveredValue203;
                     int recoveredValue205 = (int)(recoveredValue204);
                     int recoveredValue206 = (int)(recoveredValue204);
                     recoveredValue150 = recoveredValue205;
                     recoveredValue151 = recoveredValue206;
                     continue looprecoveredValue152;
                  } else {
                     int recoveredValue207 = (recoveredValue159 >> recoveredValue162);
                     int recoveredValue208 = recoveredValue162 + (1);
                     int recoveredValue209 = (recoveredValue207 & 2396745);
                     int recoveredValue210 = (recoveredValue163 + recoveredValue209);
                     int recoveredValue211 = recoveredValue210;
                     int recoveredValue212 = (int)(recoveredValue208);
                     int recoveredValue213 = (int)(recoveredValue211);
                     int recoveredValue214 = (int)(recoveredValue208);
                     recoveredValue162 = recoveredValue212;
                     recoveredValue163 = recoveredValue213;
                     recoveredValue164 = recoveredValue214;
                     continue looprecoveredValue165;
                  }
               }
            }
         }
      }
   }

   private long spr_u246B__u2243_(byte[] arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg1 + 0);
      byte recoveredValue1 = arg0[recoveredValue0];
      int recoveredValue2 = (recoveredValue1 & 255);
      long recoveredValue3 = (long)(recoveredValue2);
      long recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 1;
      int recoveredValue6 = (int)(recoveredValue5);
      long recoveredValue7 = (long)(recoveredValue4);
      int recoveredValue8 = (int)(1);
      looprecoveredValue9: while (true) {
         if (recoveredValue8 >= arg2) {
            return (long)(recoveredValue7);
         } else {
            int recoveredValue10 = (arg1 + recoveredValue6);
            byte recoveredValue11 = arg0[recoveredValue10];
            int recoveredValue12 = (recoveredValue11 & 255);
            long recoveredValue13 = (long)(recoveredValue12);
            int recoveredValue14 = (8 * recoveredValue6);
            int recoveredValue15 = recoveredValue6 + (1);
            long recoveredValue16 = (recoveredValue13 << recoveredValue14);
            long recoveredValue17 = (recoveredValue7 | recoveredValue16);
            long recoveredValue18 = recoveredValue17;
            int recoveredValue19 = (int)(recoveredValue15);
            long recoveredValue20 = (long)(recoveredValue18);
            int recoveredValue21 = (int)(recoveredValue15);
            recoveredValue6 = recoveredValue19;
            recoveredValue7 = recoveredValue20;
            recoveredValue8 = recoveredValue21;
            continue looprecoveredValue9;
         }
      }
   }

   private void spr_u2326__u2243_(int[] arg0, int[] arg1, int[] arg2) {
      int[] recoveredValue0 = new int[31];
      int[] recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = new int[31];
      int[] recoveredValue3 = recoveredValue2;
      int[] recoveredValue4 = new int[31];
      int[] recoveredValue5 = recoveredValue4;
      int[] recoveredValue6 = new int[63];
      int[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = 0;
      int recoveredValue9 = (int)(recoveredValue8);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= 16) {
            int recoveredValue12 = 0;
            int recoveredValue13 = (int)(recoveredValue12);
            int recoveredValue14 = (int)(0);
            looprecoveredValue15: while (true) {
               if (recoveredValue14 >= 31) {
                  int recoveredValue16 = 0;
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (int)(0);
                  looprecoveredValue19: while (true) {
                     if (recoveredValue18 >= 31) {
                        int recoveredValue20 = 0;
                        int recoveredValue21 = (int)(recoveredValue20);
                        int recoveredValue22 = (int)(0);
                        looprecoveredValue23: while (true) {
                           if (recoveredValue22 >= 63) {
                              int recoveredValue24 = 0;
                              int recoveredValue25 = (int)(recoveredValue24);
                              int recoveredValue26 = (int)(0);
                              looprecoveredValue27: while (true) {
                                 if (recoveredValue26 >= 63) {
                                    return;
                                 } else {
                                    int recoveredValue28 = (recoveredValue25 + 32);
                                    int recoveredValue29 = (recoveredValue25 + 32);
                                    int recoveredValue30 = arg2[recoveredValue29];
                                    int recoveredValue31 = recoveredValue7[recoveredValue25];
                                    int recoveredValue32 = (recoveredValue30 + recoveredValue31);
                                    int recoveredValue33 = recoveredValue25 + (1);
                                    arg2[recoveredValue28] = recoveredValue32;
                                    int recoveredValue34 = (int)(recoveredValue33);
                                    int recoveredValue35 = (int)(recoveredValue33);
                                    recoveredValue25 = recoveredValue34;
                                    recoveredValue26 = recoveredValue35;
                                    continue looprecoveredValue27;
                                 }
                              }
                           } else {
                              int recoveredValue36 = recoveredValue7[recoveredValue21];
                              int recoveredValue37 = arg2[recoveredValue21];
                              int recoveredValue38 = (recoveredValue36 - recoveredValue37);
                              int recoveredValue39 = (recoveredValue21 + 64);
                              int recoveredValue40 = arg2[recoveredValue39];
                              int recoveredValue41 = (recoveredValue38 - recoveredValue40);
                              int recoveredValue42 = recoveredValue21 + (1);
                              recoveredValue7[recoveredValue21] = recoveredValue41;
                              int recoveredValue43 = (int)(recoveredValue42);
                              int recoveredValue44 = (int)(recoveredValue42);
                              recoveredValue21 = recoveredValue43;
                              recoveredValue22 = recoveredValue44;
                              continue looprecoveredValue23;
                           }
                        }
                     } else {
                        int recoveredValue45 = (recoveredValue17 + 16);
                        int recoveredValue46 = (recoveredValue17 + 16);
                        int recoveredValue47 = recoveredValue7[recoveredValue46];
                        int recoveredValue48 = recoveredValue3[recoveredValue17];
                        int recoveredValue49 = (recoveredValue47 + recoveredValue48);
                        recoveredValue7[recoveredValue45] = recoveredValue49;
                        int recoveredValue50 = (recoveredValue17 + 16);
                        int recoveredValue51 = (recoveredValue17 + 16);
                        int recoveredValue52 = arg2[recoveredValue51];
                        int recoveredValue53 = recoveredValue1[recoveredValue17];
                        int recoveredValue54 = (recoveredValue52 + recoveredValue53);
                        arg2[recoveredValue50] = recoveredValue54;
                        int recoveredValue55 = (recoveredValue17 + 80);
                        int recoveredValue56 = (recoveredValue17 + 80);
                        int recoveredValue57 = arg2[recoveredValue56];
                        int recoveredValue58 = recoveredValue5[recoveredValue17];
                        int recoveredValue59 = (recoveredValue57 + recoveredValue58);
                        int recoveredValue60 = recoveredValue17 + (1);
                        arg2[recoveredValue55] = recoveredValue59;
                        int recoveredValue61 = (int)(recoveredValue60);
                        int recoveredValue62 = (int)(recoveredValue60);
                        recoveredValue17 = recoveredValue61;
                        recoveredValue18 = recoveredValue62;
                        continue looprecoveredValue19;
                     }
                  }
               } else {
                  int recoveredValue63 = recoveredValue3[recoveredValue13];
                  int recoveredValue64 = (recoveredValue13 + 0);
                  int recoveredValue65 = recoveredValue7[recoveredValue64];
                  int recoveredValue66 = (recoveredValue63 - recoveredValue65);
                  int recoveredValue67 = (recoveredValue13 + 32);
                  int recoveredValue68 = recoveredValue7[recoveredValue67];
                  int recoveredValue69 = (recoveredValue66 - recoveredValue68);
                  recoveredValue3[recoveredValue13] = recoveredValue69;
                  int recoveredValue70 = recoveredValue1[recoveredValue13];
                  int recoveredValue71 = (recoveredValue13 + 0);
                  int recoveredValue72 = arg2[recoveredValue71];
                  int recoveredValue73 = (recoveredValue70 - recoveredValue72);
                  int recoveredValue74 = (recoveredValue13 + 32);
                  int recoveredValue75 = arg2[recoveredValue74];
                  int recoveredValue76 = (recoveredValue73 - recoveredValue75);
                  recoveredValue1[recoveredValue13] = recoveredValue76;
                  int recoveredValue77 = recoveredValue5[recoveredValue13];
                  int recoveredValue78 = (recoveredValue13 + 64);
                  int recoveredValue79 = arg2[recoveredValue78];
                  int recoveredValue80 = (recoveredValue77 - recoveredValue79);
                  int recoveredValue81 = (recoveredValue13 + 96);
                  int recoveredValue82 = arg2[recoveredValue81];
                  int recoveredValue83 = (recoveredValue80 - recoveredValue82);
                  int recoveredValue84 = recoveredValue13 + (1);
                  recoveredValue5[recoveredValue13] = recoveredValue83;
                  int recoveredValue85 = (int)(recoveredValue84);
                  int recoveredValue86 = (int)(recoveredValue84);
                  recoveredValue13 = recoveredValue85;
                  recoveredValue14 = recoveredValue86;
                  continue looprecoveredValue15;
               }
            }
         } else {
            int recoveredValue87 = arg0[recoveredValue9];
            int recoveredValue88 = recoveredValue87;
            int recoveredValue89 = (recoveredValue9 + 16);
            int recoveredValue90 = arg0[recoveredValue89];
            int recoveredValue91 = recoveredValue90;
            int recoveredValue92 = (recoveredValue9 + 32);
            int recoveredValue93 = arg0[recoveredValue92];
            int recoveredValue94 = recoveredValue93;
            int recoveredValue95 = (recoveredValue9 + 48);
            int recoveredValue96 = arg0[recoveredValue95];
            int recoveredValue97 = recoveredValue96;
            int recoveredValue98 = 0;
            int recoveredValue99 = (int)(recoveredValue98);
            int recoveredValue100 = (int)(0);
            looprecoveredValue101: while (true) {
               if (recoveredValue100 >= 16) {
                  int recoveredValue102 = recoveredValue9 + (1);
                  int recoveredValue103 = (int)(recoveredValue102);
                  int recoveredValue104 = (int)(recoveredValue102);
                  recoveredValue9 = recoveredValue103;
                  recoveredValue10 = recoveredValue104;
                  continue looprecoveredValue11;
               } else {
                  int recoveredValue105 = arg1[recoveredValue99];
                  int recoveredValue106 = recoveredValue105;
                  int recoveredValue107 = (recoveredValue99 + 16);
                  int recoveredValue108 = arg1[recoveredValue107];
                  int recoveredValue109 = recoveredValue108;
                  int recoveredValue110 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue111 = (recoveredValue110 + 0);
                  int recoveredValue112 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue113 = (recoveredValue112 + 0);
                  int recoveredValue114 = arg2[recoveredValue113];
                  short recoveredValue115 = this.spr_u233A__u2243_((int)(recoveredValue88), (int)(recoveredValue106));
                  int recoveredValue116 = (recoveredValue114 + recoveredValue115);
                  arg2[recoveredValue111] = recoveredValue116;
                  int recoveredValue117 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue118 = (recoveredValue117 + 32);
                  int recoveredValue119 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue120 = (recoveredValue119 + 32);
                  int recoveredValue121 = arg2[recoveredValue120];
                  short recoveredValue122 = this.spr_u233A__u2243_((int)(recoveredValue91), (int)(recoveredValue109));
                  int recoveredValue123 = (recoveredValue121 + recoveredValue122);
                  arg2[recoveredValue118] = recoveredValue123;
                  int recoveredValue124 = (recoveredValue106 + recoveredValue109);
                  int recoveredValue125 = recoveredValue124;
                  int recoveredValue126 = (recoveredValue88 + recoveredValue91);
                  int recoveredValue127 = recoveredValue126;
                  int recoveredValue128 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue129 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue130 = recoveredValue1[recoveredValue129];
                  long recoveredValue131 = (long)(recoveredValue130);
                  long recoveredValue132 = (long)(recoveredValue125);
                  long recoveredValue133 = (long)(recoveredValue127);
                  long recoveredValue134 = (recoveredValue132 * recoveredValue133);
                  long recoveredValue135 = (recoveredValue131 + recoveredValue134);
                  int recoveredValue136 = (int)(recoveredValue135);
                  recoveredValue1[recoveredValue128] = recoveredValue136;
                  int recoveredValue137 = (recoveredValue99 + 32);
                  int recoveredValue138 = arg1[recoveredValue137];
                  int recoveredValue139 = recoveredValue138;
                  int recoveredValue140 = (recoveredValue99 + 48);
                  int recoveredValue141 = arg1[recoveredValue140];
                  int recoveredValue142 = recoveredValue141;
                  int recoveredValue143 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue144 = (recoveredValue143 + 64);
                  int recoveredValue145 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue146 = (recoveredValue145 + 64);
                  int recoveredValue147 = arg2[recoveredValue146];
                  short recoveredValue148 = this.spr_u233A__u2243_((int)(recoveredValue139), (int)(recoveredValue94));
                  int recoveredValue149 = (recoveredValue147 + recoveredValue148);
                  arg2[recoveredValue144] = recoveredValue149;
                  int recoveredValue150 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue151 = (recoveredValue150 + 96);
                  int recoveredValue152 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue153 = (recoveredValue152 + 96);
                  int recoveredValue154 = arg2[recoveredValue153];
                  short recoveredValue155 = this.spr_u233A__u2243_((int)(recoveredValue142), (int)(recoveredValue97));
                  int recoveredValue156 = (recoveredValue154 + recoveredValue155);
                  arg2[recoveredValue151] = recoveredValue156;
                  int recoveredValue157 = (recoveredValue94 + recoveredValue97);
                  int recoveredValue158 = recoveredValue157;
                  int recoveredValue159 = (recoveredValue139 + recoveredValue142);
                  int recoveredValue160 = recoveredValue159;
                  int recoveredValue161 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue162 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue163 = recoveredValue5[recoveredValue162];
                  short recoveredValue164 = this.spr_u233A__u2243_((int)(recoveredValue158), (int)(recoveredValue160));
                  int recoveredValue165 = (recoveredValue163 + recoveredValue164);
                  recoveredValue5[recoveredValue161] = recoveredValue165;
                  int recoveredValue166 = (recoveredValue106 + recoveredValue139);
                  int recoveredValue167 = recoveredValue166;
                  int recoveredValue168 = (recoveredValue88 + recoveredValue94);
                  int recoveredValue169 = recoveredValue168;
                  int recoveredValue170 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue171 = (recoveredValue170 + 0);
                  int recoveredValue172 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue173 = (recoveredValue172 + 0);
                  int recoveredValue174 = recoveredValue7[recoveredValue173];
                  short recoveredValue175 = this.spr_u233A__u2243_((int)(recoveredValue167), (int)(recoveredValue169));
                  int recoveredValue176 = (recoveredValue174 + recoveredValue175);
                  recoveredValue7[recoveredValue171] = recoveredValue176;
                  int recoveredValue177 = (recoveredValue109 + recoveredValue142);
                  int recoveredValue178 = recoveredValue177;
                  int recoveredValue179 = (recoveredValue91 + recoveredValue97);
                  int recoveredValue180 = recoveredValue179;
                  int recoveredValue181 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue182 = (recoveredValue181 + 32);
                  int recoveredValue183 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue184 = (recoveredValue183 + 32);
                  int recoveredValue185 = recoveredValue7[recoveredValue184];
                  short recoveredValue186 = this.spr_u233A__u2243_((int)(recoveredValue178), (int)(recoveredValue180));
                  int recoveredValue187 = (recoveredValue185 + recoveredValue186);
                  recoveredValue7[recoveredValue182] = recoveredValue187;
                  int recoveredValue188 = (recoveredValue167 + recoveredValue178);
                  int recoveredValue189 = recoveredValue188;
                  int recoveredValue190 = (recoveredValue169 + recoveredValue180);
                  int recoveredValue191 = recoveredValue190;
                  int recoveredValue192 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue193 = (recoveredValue9 + recoveredValue99);
                  int recoveredValue194 = recoveredValue3[recoveredValue193];
                  short recoveredValue195 = this.spr_u233A__u2243_((int)(recoveredValue189), (int)(recoveredValue191));
                  int recoveredValue196 = (recoveredValue194 + recoveredValue195);
                  int recoveredValue197 = recoveredValue99 + (1);
                  recoveredValue3[recoveredValue192] = recoveredValue196;
                  int recoveredValue198 = (int)(recoveredValue197);
                  int recoveredValue199 = (int)(recoveredValue197);
                  recoveredValue99 = recoveredValue198;
                  recoveredValue100 = recoveredValue199;
                  continue looprecoveredValue101;
               }
            }
         }
      }
   }

   private short spr_u233A__u2243_(int arg0, int arg1) {
      int recoveredValue0 = (arg0 * arg1);
      short recoveredValue1 = (short)(recoveredValue0);
      return (short)(recoveredValue1);
   }
}
