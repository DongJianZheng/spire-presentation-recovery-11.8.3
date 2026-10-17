package com.spire.presentation.packages;

public class sprplr {
   private spralq spr_u00A9_;
   private static final short spr_u2019_ = 14;
   private static final short spr_u00B6_ = 13;
   private static final short spr_u201C_ = 15;
   private static final short spr_u2018_ = 10;
   private static final short spr_u2020_ = 12;
   private byte[] spr_u2026_;
   private static final short spr_u203C_ = 11;
   private sprwvn spr_u201D_ = new sprwvn();
   private int spr_u2031_;

   public com.spire.presentation.packages.spralq spr_u2508__u2540_() {
      com.spire.presentation.packages.sprplr recoveredValue0 = (com.spire.presentation.packages.sprplr)(this);
      looprecoveredValue1: while (true) {
         int recoveredValue2 = ((com.spire.presentation.packages.sprplr)(recoveredValue0)).spr_u2031_;
         byte[] recoveredValue3 = ((com.spire.presentation.packages.sprplr)(this)).spr_u2026_;
         int recoveredValue4 = recoveredValue3.length;
         if (recoveredValue2 >= recoveredValue4) {
            com.spire.presentation.packages.spralq recoveredValue5 = ((com.spire.presentation.packages.sprplr)(this)).spr_u00A9_;
            return (com.spire.presentation.packages.spralq)(recoveredValue5);
         } else {
            this.spr_u2020__u2541_();
            com.spire.presentation.packages.sprplr recoveredValue6 = (com.spire.presentation.packages.sprplr)(this);
            recoveredValue0 = recoveredValue6;
            continue looprecoveredValue1;
         }
      }
   }

   public sprplr(byte[] abyte) {
      this.spr_u2026_ = abyte;
      this.spr_u00A9_ = new spralq();
   }

   private void spr_u2020__u2541_() {
      byte[] recoveredValue0 = new byte[5];
      byte[] recoveredValue1 = recoveredValue0;
      byte recoveredValue2 = this.spr_u2501__u00A9_();
      recoveredValue1[0] = recoveredValue2;
      byte recoveredValue3 = recoveredValue1[0];
      int recoveredValue4 = (recoveredValue3 & 255);
      if (recoveredValue4 < 0) {
         byte recoveredValue5 = recoveredValue1[0];
         if (!(recoveredValue5 != 30)) {
            com.spire.presentation.packages.sprwvn recoveredValue6 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
            double recoveredValue7 = this.spr_u2521__u2540_();
            java.lang.Double recoveredValue8 = java.lang.Double.valueOf((double)(recoveredValue7));
            int recoveredValue9 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue6), (java.lang.Object)(recoveredValue8));
            return;
         }
         byte recoveredValue10 = recoveredValue1[0];
         int recoveredValue11 = (recoveredValue10 & 255);
         if (recoveredValue11 < 32) {
            byte recoveredValue12 = this.spr_u2501__u00A9_();
            recoveredValue1[1] = recoveredValue12;
            byte recoveredValue13 = recoveredValue1[0];
            int recoveredValue14 = (recoveredValue13 & 255);
            if (recoveredValue14 < 247) {
               byte recoveredValue15 = recoveredValue1[0];
               int recoveredValue16 = (recoveredValue15 & 255);
               if (recoveredValue16 < 251) {
                  byte recoveredValue17 = this.spr_u2501__u00A9_();
                  recoveredValue1[2] = recoveredValue17;
                  byte recoveredValue18 = recoveredValue1[0];
                  if (!(recoveredValue18 != 28)) {
                     com.spire.presentation.packages.sprwvn recoveredValue19 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue20 = recoveredValue1[1];
                     int recoveredValue21 = (recoveredValue20 & 255);
                     int recoveredValue22 = (recoveredValue21 << 8);
                     byte recoveredValue23 = recoveredValue1[2];
                     int recoveredValue24 = (recoveredValue23 & 255);
                     int recoveredValue25 = (recoveredValue22 | recoveredValue24);
                     short recoveredValue26 = (short)(recoveredValue25);
                     java.lang.Short recoveredValue27 = java.lang.Short.valueOf((short)(recoveredValue26));
                     int recoveredValue28 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue19), (java.lang.Object)(recoveredValue27));
                     return;
                  }
                  byte recoveredValue29 = this.spr_u2501__u00A9_();
                  recoveredValue1[3] = recoveredValue29;
                  byte recoveredValue30 = this.spr_u2501__u00A9_();
                  recoveredValue1[4] = recoveredValue30;
                  byte recoveredValue31 = recoveredValue1[0];
                  if (!(recoveredValue31 != 29)) {
                     com.spire.presentation.packages.sprwvn recoveredValue32 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue33 = recoveredValue1[1];
                     int recoveredValue34 = (recoveredValue33 & 255);
                     int recoveredValue35 = (recoveredValue34 << 24);
                     byte recoveredValue36 = recoveredValue1[2];
                     int recoveredValue37 = (recoveredValue36 & 255);
                     int recoveredValue38 = (recoveredValue37 << 16);
                     int recoveredValue39 = (recoveredValue35 | recoveredValue38);
                     byte recoveredValue40 = recoveredValue1[3];
                     int recoveredValue41 = (recoveredValue40 & 255);
                     int recoveredValue42 = (recoveredValue41 << 8);
                     int recoveredValue43 = (recoveredValue39 | recoveredValue42);
                     byte recoveredValue44 = recoveredValue1[4];
                     int recoveredValue45 = (recoveredValue44 & 255);
                     int recoveredValue46 = (recoveredValue43 | recoveredValue45);
                     java.lang.Integer recoveredValue47 = java.lang.Integer.valueOf((int)(recoveredValue46));
                     int recoveredValue48 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue32), (java.lang.Object)(recoveredValue47));
                     return;
                  }
                  java.lang.IllegalArgumentException recoveredValue52 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(("g\u0016`\u000b\u00030S:Q>M;\u0003;L:P\u007fM0W\u007fE>O3\u00036M\u007fF6W7F-\u00030E\u007fB<@:S+B=O:\u0003)B3V:Pq"))))));
                  throw recoveredValue52;
               } else {
                  byte recoveredValue53 = recoveredValue1[0];
                  int recoveredValue54 = (recoveredValue53 & 255);
                  if (!(recoveredValue54 > 254)) {
                     com.spire.presentation.packages.sprwvn recoveredValue55 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue56 = recoveredValue1[0];
                     int recoveredValue57 = (recoveredValue56 & 255);
                     int recoveredValue58 = (recoveredValue57 - 251);
                     int recoveredValue59 = (-1 * recoveredValue58);
                     int recoveredValue60 = (recoveredValue59 * 256);
                     byte recoveredValue61 = recoveredValue1[1];
                     int recoveredValue62 = (recoveredValue61 & 255);
                     int recoveredValue63 = (recoveredValue60 - recoveredValue62);
                     int recoveredValue64 = (recoveredValue63 - 108);
                     java.lang.Integer recoveredValue65 = java.lang.Integer.valueOf((int)(recoveredValue64));
                     int recoveredValue66 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue55), (java.lang.Object)(recoveredValue65));
                     return;
                  }
                  byte recoveredValue67 = this.spr_u2501__u00A9_();
                  recoveredValue1[2] = recoveredValue67;
                  byte recoveredValue68 = recoveredValue1[0];
                  if (!(recoveredValue68 != 28)) {
                     com.spire.presentation.packages.sprwvn recoveredValue69 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue70 = recoveredValue1[1];
                     int recoveredValue71 = (recoveredValue70 & 255);
                     int recoveredValue72 = (recoveredValue71 << 8);
                     byte recoveredValue73 = recoveredValue1[2];
                     int recoveredValue74 = (recoveredValue73 & 255);
                     int recoveredValue75 = (recoveredValue72 | recoveredValue74);
                     short recoveredValue76 = (short)(recoveredValue75);
                     java.lang.Short recoveredValue77 = java.lang.Short.valueOf((short)(recoveredValue76));
                     int recoveredValue78 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue69), (java.lang.Object)(recoveredValue77));
                     return;
                  }
                  byte recoveredValue79 = this.spr_u2501__u00A9_();
                  recoveredValue1[3] = recoveredValue79;
                  byte recoveredValue80 = this.spr_u2501__u00A9_();
                  recoveredValue1[4] = recoveredValue80;
                  byte recoveredValue81 = recoveredValue1[0];
                  if (!(recoveredValue81 != 29)) {
                     com.spire.presentation.packages.sprwvn recoveredValue82 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue83 = recoveredValue1[1];
                     int recoveredValue84 = (recoveredValue83 & 255);
                     int recoveredValue85 = (recoveredValue84 << 24);
                     byte recoveredValue86 = recoveredValue1[2];
                     int recoveredValue87 = (recoveredValue86 & 255);
                     int recoveredValue88 = (recoveredValue87 << 16);
                     int recoveredValue89 = (recoveredValue85 | recoveredValue88);
                     byte recoveredValue90 = recoveredValue1[3];
                     int recoveredValue91 = (recoveredValue90 & 255);
                     int recoveredValue92 = (recoveredValue91 << 8);
                     int recoveredValue93 = (recoveredValue89 | recoveredValue92);
                     byte recoveredValue94 = recoveredValue1[4];
                     int recoveredValue95 = (recoveredValue94 & 255);
                     int recoveredValue96 = (recoveredValue93 | recoveredValue95);
                     java.lang.Integer recoveredValue97 = java.lang.Integer.valueOf((int)(recoveredValue96));
                     int recoveredValue98 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue82), (java.lang.Object)(recoveredValue97));
                     return;
                  }
                  java.lang.IllegalArgumentException recoveredValue102 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(("g\u0016`\u000b\u00030S:Q>M;\u0003;L:P\u007fM0W\u007fE>O3\u00036M\u007fF6W7F-\u00030E\u007fB<@:S+B=O:\u0003)B3V:Pq"))))));
                  throw recoveredValue102;
               }
            } else {
               byte recoveredValue103 = recoveredValue1[0];
               int recoveredValue104 = (recoveredValue103 & 255);
               if (!(recoveredValue104 > 250)) {
                  com.spire.presentation.packages.sprwvn recoveredValue105 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                  byte recoveredValue106 = recoveredValue1[0];
                  int recoveredValue107 = (recoveredValue106 & 255);
                  int recoveredValue108 = (recoveredValue107 - 247);
                  int recoveredValue109 = (recoveredValue108 * 256);
                  byte recoveredValue110 = recoveredValue1[1];
                  int recoveredValue111 = (recoveredValue110 & 255);
                  int recoveredValue112 = (recoveredValue109 + recoveredValue111);
                  int recoveredValue113 = (recoveredValue112 + 108);
                  java.lang.Integer recoveredValue114 = java.lang.Integer.valueOf((int)(recoveredValue113));
                  int recoveredValue115 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue105), (java.lang.Object)(recoveredValue114));
                  return;
               }
               byte recoveredValue116 = recoveredValue1[0];
               int recoveredValue117 = (recoveredValue116 & 255);
               if (recoveredValue117 < 251) {
                  byte recoveredValue118 = this.spr_u2501__u00A9_();
                  recoveredValue1[2] = recoveredValue118;
                  byte recoveredValue119 = recoveredValue1[0];
                  if (!(recoveredValue119 != 28)) {
                     com.spire.presentation.packages.sprwvn recoveredValue120 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue121 = recoveredValue1[1];
                     int recoveredValue122 = (recoveredValue121 & 255);
                     int recoveredValue123 = (recoveredValue122 << 8);
                     byte recoveredValue124 = recoveredValue1[2];
                     int recoveredValue125 = (recoveredValue124 & 255);
                     int recoveredValue126 = (recoveredValue123 | recoveredValue125);
                     short recoveredValue127 = (short)(recoveredValue126);
                     java.lang.Short recoveredValue128 = java.lang.Short.valueOf((short)(recoveredValue127));
                     int recoveredValue129 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue120), (java.lang.Object)(recoveredValue128));
                     return;
                  }
                  byte recoveredValue130 = this.spr_u2501__u00A9_();
                  recoveredValue1[3] = recoveredValue130;
                  byte recoveredValue131 = this.spr_u2501__u00A9_();
                  recoveredValue1[4] = recoveredValue131;
                  byte recoveredValue132 = recoveredValue1[0];
                  if (!(recoveredValue132 != 29)) {
                     com.spire.presentation.packages.sprwvn recoveredValue133 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue134 = recoveredValue1[1];
                     int recoveredValue135 = (recoveredValue134 & 255);
                     int recoveredValue136 = (recoveredValue135 << 24);
                     byte recoveredValue137 = recoveredValue1[2];
                     int recoveredValue138 = (recoveredValue137 & 255);
                     int recoveredValue139 = (recoveredValue138 << 16);
                     int recoveredValue140 = (recoveredValue136 | recoveredValue139);
                     byte recoveredValue141 = recoveredValue1[3];
                     int recoveredValue142 = (recoveredValue141 & 255);
                     int recoveredValue143 = (recoveredValue142 << 8);
                     int recoveredValue144 = (recoveredValue140 | recoveredValue143);
                     byte recoveredValue145 = recoveredValue1[4];
                     int recoveredValue146 = (recoveredValue145 & 255);
                     int recoveredValue147 = (recoveredValue144 | recoveredValue146);
                     java.lang.Integer recoveredValue148 = java.lang.Integer.valueOf((int)(recoveredValue147));
                     int recoveredValue149 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue133), (java.lang.Object)(recoveredValue148));
                     return;
                  }
                  java.lang.IllegalArgumentException recoveredValue153 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(("g\u0016`\u000b\u00030S:Q>M;\u0003;L:P\u007fM0W\u007fE>O3\u00036M\u007fF6W7F-\u00030E\u007fB<@:S+B=O:\u0003)B3V:Pq"))))));
                  throw recoveredValue153;
               } else {
                  byte recoveredValue154 = recoveredValue1[0];
                  int recoveredValue155 = (recoveredValue154 & 255);
                  if (!(recoveredValue155 > 254)) {
                     com.spire.presentation.packages.sprwvn recoveredValue156 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue157 = recoveredValue1[0];
                     int recoveredValue158 = (recoveredValue157 & 255);
                     int recoveredValue159 = (recoveredValue158 - 251);
                     int recoveredValue160 = (-1 * recoveredValue159);
                     int recoveredValue161 = (recoveredValue160 * 256);
                     byte recoveredValue162 = recoveredValue1[1];
                     int recoveredValue163 = (recoveredValue162 & 255);
                     int recoveredValue164 = (recoveredValue161 - recoveredValue163);
                     int recoveredValue165 = (recoveredValue164 - 108);
                     java.lang.Integer recoveredValue166 = java.lang.Integer.valueOf((int)(recoveredValue165));
                     int recoveredValue167 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue156), (java.lang.Object)(recoveredValue166));
                     return;
                  }
                  byte recoveredValue168 = this.spr_u2501__u00A9_();
                  recoveredValue1[2] = recoveredValue168;
                  byte recoveredValue169 = recoveredValue1[0];
                  if (!(recoveredValue169 != 28)) {
                     com.spire.presentation.packages.sprwvn recoveredValue170 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue171 = recoveredValue1[1];
                     int recoveredValue172 = (recoveredValue171 & 255);
                     int recoveredValue173 = (recoveredValue172 << 8);
                     byte recoveredValue174 = recoveredValue1[2];
                     int recoveredValue175 = (recoveredValue174 & 255);
                     int recoveredValue176 = (recoveredValue173 | recoveredValue175);
                     short recoveredValue177 = (short)(recoveredValue176);
                     java.lang.Short recoveredValue178 = java.lang.Short.valueOf((short)(recoveredValue177));
                     int recoveredValue179 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue170), (java.lang.Object)(recoveredValue178));
                     return;
                  }
                  byte recoveredValue180 = this.spr_u2501__u00A9_();
                  recoveredValue1[3] = recoveredValue180;
                  byte recoveredValue181 = this.spr_u2501__u00A9_();
                  recoveredValue1[4] = recoveredValue181;
                  byte recoveredValue182 = recoveredValue1[0];
                  if (!(recoveredValue182 != 29)) {
                     com.spire.presentation.packages.sprwvn recoveredValue183 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue184 = recoveredValue1[1];
                     int recoveredValue185 = (recoveredValue184 & 255);
                     int recoveredValue186 = (recoveredValue185 << 24);
                     byte recoveredValue187 = recoveredValue1[2];
                     int recoveredValue188 = (recoveredValue187 & 255);
                     int recoveredValue189 = (recoveredValue188 << 16);
                     int recoveredValue190 = (recoveredValue186 | recoveredValue189);
                     byte recoveredValue191 = recoveredValue1[3];
                     int recoveredValue192 = (recoveredValue191 & 255);
                     int recoveredValue193 = (recoveredValue192 << 8);
                     int recoveredValue194 = (recoveredValue190 | recoveredValue193);
                     byte recoveredValue195 = recoveredValue1[4];
                     int recoveredValue196 = (recoveredValue195 & 255);
                     int recoveredValue197 = (recoveredValue194 | recoveredValue196);
                     java.lang.Integer recoveredValue198 = java.lang.Integer.valueOf((int)(recoveredValue197));
                     int recoveredValue199 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue183), (java.lang.Object)(recoveredValue198));
                     return;
                  }
                  java.lang.IllegalArgumentException recoveredValue203 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(("g\u0016`\u000b\u00030S:Q>M;\u0003;L:P\u007fM0W\u007fE>O3\u00036M\u007fF6W7F-\u00030E\u007fB<@:S+B=O:\u0003)B3V:Pq"))))));
                  throw recoveredValue203;
               }
            }
         } else {
            byte recoveredValue204 = recoveredValue1[0];
            int recoveredValue205 = (recoveredValue204 & 255);
            if (!(recoveredValue205 > 246)) {
               com.spire.presentation.packages.sprwvn recoveredValue206 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
               byte recoveredValue207 = recoveredValue1[0];
               int recoveredValue208 = (recoveredValue207 & 255);
               int recoveredValue209 = (recoveredValue208 - 139);
               java.lang.Integer recoveredValue210 = java.lang.Integer.valueOf((int)(recoveredValue209));
               int recoveredValue211 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue206), (java.lang.Object)(recoveredValue210));
               return;
            }
            byte recoveredValue212 = this.spr_u2501__u00A9_();
            recoveredValue1[1] = recoveredValue212;
            byte recoveredValue213 = recoveredValue1[0];
            int recoveredValue214 = (recoveredValue213 & 255);
            if (recoveredValue214 < 247) {
               byte recoveredValue215 = recoveredValue1[0];
               int recoveredValue216 = (recoveredValue215 & 255);
               if (recoveredValue216 < 251) {
                  byte recoveredValue217 = this.spr_u2501__u00A9_();
                  recoveredValue1[2] = recoveredValue217;
                  byte recoveredValue218 = recoveredValue1[0];
                  if (!(recoveredValue218 != 28)) {
                     com.spire.presentation.packages.sprwvn recoveredValue219 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue220 = recoveredValue1[1];
                     int recoveredValue221 = (recoveredValue220 & 255);
                     int recoveredValue222 = (recoveredValue221 << 8);
                     byte recoveredValue223 = recoveredValue1[2];
                     int recoveredValue224 = (recoveredValue223 & 255);
                     int recoveredValue225 = (recoveredValue222 | recoveredValue224);
                     short recoveredValue226 = (short)(recoveredValue225);
                     java.lang.Short recoveredValue227 = java.lang.Short.valueOf((short)(recoveredValue226));
                     int recoveredValue228 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue219), (java.lang.Object)(recoveredValue227));
                     return;
                  }
                  byte recoveredValue229 = this.spr_u2501__u00A9_();
                  recoveredValue1[3] = recoveredValue229;
                  byte recoveredValue230 = this.spr_u2501__u00A9_();
                  recoveredValue1[4] = recoveredValue230;
                  byte recoveredValue231 = recoveredValue1[0];
                  if (!(recoveredValue231 != 29)) {
                     com.spire.presentation.packages.sprwvn recoveredValue232 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue233 = recoveredValue1[1];
                     int recoveredValue234 = (recoveredValue233 & 255);
                     int recoveredValue235 = (recoveredValue234 << 24);
                     byte recoveredValue236 = recoveredValue1[2];
                     int recoveredValue237 = (recoveredValue236 & 255);
                     int recoveredValue238 = (recoveredValue237 << 16);
                     int recoveredValue239 = (recoveredValue235 | recoveredValue238);
                     byte recoveredValue240 = recoveredValue1[3];
                     int recoveredValue241 = (recoveredValue240 & 255);
                     int recoveredValue242 = (recoveredValue241 << 8);
                     int recoveredValue243 = (recoveredValue239 | recoveredValue242);
                     byte recoveredValue244 = recoveredValue1[4];
                     int recoveredValue245 = (recoveredValue244 & 255);
                     int recoveredValue246 = (recoveredValue243 | recoveredValue245);
                     java.lang.Integer recoveredValue247 = java.lang.Integer.valueOf((int)(recoveredValue246));
                     int recoveredValue248 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue232), (java.lang.Object)(recoveredValue247));
                     return;
                  }
                  java.lang.IllegalArgumentException recoveredValue252 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(("g\u0016`\u000b\u00030S:Q>M;\u0003;L:P\u007fM0W\u007fE>O3\u00036M\u007fF6W7F-\u00030E\u007fB<@:S+B=O:\u0003)B3V:Pq"))))));
                  throw recoveredValue252;
               } else {
                  byte recoveredValue253 = recoveredValue1[0];
                  int recoveredValue254 = (recoveredValue253 & 255);
                  if (!(recoveredValue254 > 254)) {
                     com.spire.presentation.packages.sprwvn recoveredValue255 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue256 = recoveredValue1[0];
                     int recoveredValue257 = (recoveredValue256 & 255);
                     int recoveredValue258 = (recoveredValue257 - 251);
                     int recoveredValue259 = (-1 * recoveredValue258);
                     int recoveredValue260 = (recoveredValue259 * 256);
                     byte recoveredValue261 = recoveredValue1[1];
                     int recoveredValue262 = (recoveredValue261 & 255);
                     int recoveredValue263 = (recoveredValue260 - recoveredValue262);
                     int recoveredValue264 = (recoveredValue263 - 108);
                     java.lang.Integer recoveredValue265 = java.lang.Integer.valueOf((int)(recoveredValue264));
                     int recoveredValue266 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue255), (java.lang.Object)(recoveredValue265));
                     return;
                  }
                  byte recoveredValue267 = this.spr_u2501__u00A9_();
                  recoveredValue1[2] = recoveredValue267;
                  byte recoveredValue268 = recoveredValue1[0];
                  if (!(recoveredValue268 != 28)) {
                     com.spire.presentation.packages.sprwvn recoveredValue269 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue270 = recoveredValue1[1];
                     int recoveredValue271 = (recoveredValue270 & 255);
                     int recoveredValue272 = (recoveredValue271 << 8);
                     byte recoveredValue273 = recoveredValue1[2];
                     int recoveredValue274 = (recoveredValue273 & 255);
                     int recoveredValue275 = (recoveredValue272 | recoveredValue274);
                     short recoveredValue276 = (short)(recoveredValue275);
                     java.lang.Short recoveredValue277 = java.lang.Short.valueOf((short)(recoveredValue276));
                     int recoveredValue278 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue269), (java.lang.Object)(recoveredValue277));
                     return;
                  }
                  byte recoveredValue279 = this.spr_u2501__u00A9_();
                  recoveredValue1[3] = recoveredValue279;
                  byte recoveredValue280 = this.spr_u2501__u00A9_();
                  recoveredValue1[4] = recoveredValue280;
                  byte recoveredValue281 = recoveredValue1[0];
                  if (!(recoveredValue281 != 29)) {
                     com.spire.presentation.packages.sprwvn recoveredValue282 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue283 = recoveredValue1[1];
                     int recoveredValue284 = (recoveredValue283 & 255);
                     int recoveredValue285 = (recoveredValue284 << 24);
                     byte recoveredValue286 = recoveredValue1[2];
                     int recoveredValue287 = (recoveredValue286 & 255);
                     int recoveredValue288 = (recoveredValue287 << 16);
                     int recoveredValue289 = (recoveredValue285 | recoveredValue288);
                     byte recoveredValue290 = recoveredValue1[3];
                     int recoveredValue291 = (recoveredValue290 & 255);
                     int recoveredValue292 = (recoveredValue291 << 8);
                     int recoveredValue293 = (recoveredValue289 | recoveredValue292);
                     byte recoveredValue294 = recoveredValue1[4];
                     int recoveredValue295 = (recoveredValue294 & 255);
                     int recoveredValue296 = (recoveredValue293 | recoveredValue295);
                     java.lang.Integer recoveredValue297 = java.lang.Integer.valueOf((int)(recoveredValue296));
                     int recoveredValue298 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue282), (java.lang.Object)(recoveredValue297));
                     return;
                  }
                  java.lang.IllegalArgumentException recoveredValue302 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(("g\u0016`\u000b\u00030S:Q>M;\u0003;L:P\u007fM0W\u007fE>O3\u00036M\u007fF6W7F-\u00030E\u007fB<@:S+B=O:\u0003)B3V:Pq"))))));
                  throw recoveredValue302;
               }
            } else {
               byte recoveredValue303 = recoveredValue1[0];
               int recoveredValue304 = (recoveredValue303 & 255);
               if (!(recoveredValue304 > 250)) {
                  com.spire.presentation.packages.sprwvn recoveredValue305 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                  byte recoveredValue306 = recoveredValue1[0];
                  int recoveredValue307 = (recoveredValue306 & 255);
                  int recoveredValue308 = (recoveredValue307 - 247);
                  int recoveredValue309 = (recoveredValue308 * 256);
                  byte recoveredValue310 = recoveredValue1[1];
                  int recoveredValue311 = (recoveredValue310 & 255);
                  int recoveredValue312 = (recoveredValue309 + recoveredValue311);
                  int recoveredValue313 = (recoveredValue312 + 108);
                  java.lang.Integer recoveredValue314 = java.lang.Integer.valueOf((int)(recoveredValue313));
                  int recoveredValue315 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue305), (java.lang.Object)(recoveredValue314));
                  return;
               }
               byte recoveredValue316 = recoveredValue1[0];
               int recoveredValue317 = (recoveredValue316 & 255);
               if (recoveredValue317 < 251) {
                  byte recoveredValue318 = this.spr_u2501__u00A9_();
                  recoveredValue1[2] = recoveredValue318;
                  byte recoveredValue319 = recoveredValue1[0];
                  if (!(recoveredValue319 != 28)) {
                     com.spire.presentation.packages.sprwvn recoveredValue320 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue321 = recoveredValue1[1];
                     int recoveredValue322 = (recoveredValue321 & 255);
                     int recoveredValue323 = (recoveredValue322 << 8);
                     byte recoveredValue324 = recoveredValue1[2];
                     int recoveredValue325 = (recoveredValue324 & 255);
                     int recoveredValue326 = (recoveredValue323 | recoveredValue325);
                     short recoveredValue327 = (short)(recoveredValue326);
                     java.lang.Short recoveredValue328 = java.lang.Short.valueOf((short)(recoveredValue327));
                     int recoveredValue329 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue320), (java.lang.Object)(recoveredValue328));
                     return;
                  }
                  byte recoveredValue330 = this.spr_u2501__u00A9_();
                  recoveredValue1[3] = recoveredValue330;
                  byte recoveredValue331 = this.spr_u2501__u00A9_();
                  recoveredValue1[4] = recoveredValue331;
                  byte recoveredValue332 = recoveredValue1[0];
                  if (!(recoveredValue332 != 29)) {
                     com.spire.presentation.packages.sprwvn recoveredValue333 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue334 = recoveredValue1[1];
                     int recoveredValue335 = (recoveredValue334 & 255);
                     int recoveredValue336 = (recoveredValue335 << 24);
                     byte recoveredValue337 = recoveredValue1[2];
                     int recoveredValue338 = (recoveredValue337 & 255);
                     int recoveredValue339 = (recoveredValue338 << 16);
                     int recoveredValue340 = (recoveredValue336 | recoveredValue339);
                     byte recoveredValue341 = recoveredValue1[3];
                     int recoveredValue342 = (recoveredValue341 & 255);
                     int recoveredValue343 = (recoveredValue342 << 8);
                     int recoveredValue344 = (recoveredValue340 | recoveredValue343);
                     byte recoveredValue345 = recoveredValue1[4];
                     int recoveredValue346 = (recoveredValue345 & 255);
                     int recoveredValue347 = (recoveredValue344 | recoveredValue346);
                     java.lang.Integer recoveredValue348 = java.lang.Integer.valueOf((int)(recoveredValue347));
                     int recoveredValue349 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue333), (java.lang.Object)(recoveredValue348));
                     return;
                  }
                  java.lang.IllegalArgumentException recoveredValue353 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(("g\u0016`\u000b\u00030S:Q>M;\u0003;L:P\u007fM0W\u007fE>O3\u00036M\u007fF6W7F-\u00030E\u007fB<@:S+B=O:\u0003)B3V:Pq"))))));
                  throw recoveredValue353;
               } else {
                  byte recoveredValue354 = recoveredValue1[0];
                  int recoveredValue355 = (recoveredValue354 & 255);
                  if (!(recoveredValue355 > 254)) {
                     com.spire.presentation.packages.sprwvn recoveredValue356 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue357 = recoveredValue1[0];
                     int recoveredValue358 = (recoveredValue357 & 255);
                     int recoveredValue359 = (recoveredValue358 - 251);
                     int recoveredValue360 = (-1 * recoveredValue359);
                     int recoveredValue361 = (recoveredValue360 * 256);
                     byte recoveredValue362 = recoveredValue1[1];
                     int recoveredValue363 = (recoveredValue362 & 255);
                     int recoveredValue364 = (recoveredValue361 - recoveredValue363);
                     int recoveredValue365 = (recoveredValue364 - 108);
                     java.lang.Integer recoveredValue366 = java.lang.Integer.valueOf((int)(recoveredValue365));
                     int recoveredValue367 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue356), (java.lang.Object)(recoveredValue366));
                     return;
                  }
                  byte recoveredValue368 = this.spr_u2501__u00A9_();
                  recoveredValue1[2] = recoveredValue368;
                  byte recoveredValue369 = recoveredValue1[0];
                  if (!(recoveredValue369 != 28)) {
                     com.spire.presentation.packages.sprwvn recoveredValue370 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue371 = recoveredValue1[1];
                     int recoveredValue372 = (recoveredValue371 & 255);
                     int recoveredValue373 = (recoveredValue372 << 8);
                     byte recoveredValue374 = recoveredValue1[2];
                     int recoveredValue375 = (recoveredValue374 & 255);
                     int recoveredValue376 = (recoveredValue373 | recoveredValue375);
                     short recoveredValue377 = (short)(recoveredValue376);
                     java.lang.Short recoveredValue378 = java.lang.Short.valueOf((short)(recoveredValue377));
                     int recoveredValue379 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue370), (java.lang.Object)(recoveredValue378));
                     return;
                  }
                  byte recoveredValue380 = this.spr_u2501__u00A9_();
                  recoveredValue1[3] = recoveredValue380;
                  byte recoveredValue381 = this.spr_u2501__u00A9_();
                  recoveredValue1[4] = recoveredValue381;
                  byte recoveredValue382 = recoveredValue1[0];
                  if (!(recoveredValue382 != 29)) {
                     com.spire.presentation.packages.sprwvn recoveredValue383 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue384 = recoveredValue1[1];
                     int recoveredValue385 = (recoveredValue384 & 255);
                     int recoveredValue386 = (recoveredValue385 << 24);
                     byte recoveredValue387 = recoveredValue1[2];
                     int recoveredValue388 = (recoveredValue387 & 255);
                     int recoveredValue389 = (recoveredValue388 << 16);
                     int recoveredValue390 = (recoveredValue386 | recoveredValue389);
                     byte recoveredValue391 = recoveredValue1[3];
                     int recoveredValue392 = (recoveredValue391 & 255);
                     int recoveredValue393 = (recoveredValue392 << 8);
                     int recoveredValue394 = (recoveredValue390 | recoveredValue393);
                     byte recoveredValue395 = recoveredValue1[4];
                     int recoveredValue396 = (recoveredValue395 & 255);
                     int recoveredValue397 = (recoveredValue394 | recoveredValue396);
                     java.lang.Integer recoveredValue398 = java.lang.Integer.valueOf((int)(recoveredValue397));
                     int recoveredValue399 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue383), (java.lang.Object)(recoveredValue398));
                     return;
                  }
                  java.lang.IllegalArgumentException recoveredValue403 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(("g\u0016`\u000b\u00030S:Q>M;\u0003;L:P\u007fM0W\u007fE>O3\u00036M\u007fF6W7F-\u00030E\u007fB<@:S+B=O:\u0003)B3V:Pq"))))));
                  throw recoveredValue403;
               }
            }
         }
      } else {
         byte recoveredValue404 = recoveredValue1[0];
         int recoveredValue405 = (recoveredValue404 & 255);
         if (!(recoveredValue405 > 21)) {
            byte recoveredValue406 = recoveredValue1[0];
            if (recoveredValue406 != 12) {
               com.spire.presentation.packages.spralq recoveredValue407 = ((com.spire.presentation.packages.sprplr)(this)).spr_u00A9_;
               byte recoveredValue408 = recoveredValue1[0];
               int recoveredValue409 = (recoveredValue408 & 255);
               java.lang.Integer recoveredValue410 = java.lang.Integer.valueOf((int)(recoveredValue409));
               com.spire.presentation.packages.sprwvn recoveredValue411 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
               java.lang.Object recoveredValue412 = ((com.spire.presentation.packages.spralq)(recoveredValue407)).put((java.lang.Object)(recoveredValue410), (java.lang.Object)(recoveredValue411));
               com.spire.presentation.packages.sprwvn recoveredValue414 = new com.spire.presentation.packages.sprwvn();
               ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_ = recoveredValue414;
               return;
            } else {
               com.spire.presentation.packages.spralq recoveredValue415 = ((com.spire.presentation.packages.sprplr)(this)).spr_u00A9_;
               byte recoveredValue416 = this.spr_u2501__u00A9_();
               int recoveredValue417 = (recoveredValue416 & 255);
               int recoveredValue418 = (1200 + recoveredValue417);
               java.lang.Integer recoveredValue419 = java.lang.Integer.valueOf((int)(recoveredValue418));
               com.spire.presentation.packages.sprwvn recoveredValue420 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
               java.lang.Object recoveredValue421 = ((com.spire.presentation.packages.spralq)(recoveredValue415)).put((java.lang.Object)(recoveredValue419), (java.lang.Object)(recoveredValue420));
               com.spire.presentation.packages.sprwvn recoveredValue423 = new com.spire.presentation.packages.sprwvn();
               ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_ = recoveredValue423;
               return;
            }
         }
         byte recoveredValue424 = recoveredValue1[0];
         if (!(recoveredValue424 != 30)) {
            com.spire.presentation.packages.sprwvn recoveredValue425 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
            double recoveredValue426 = this.spr_u2521__u2540_();
            java.lang.Double recoveredValue427 = java.lang.Double.valueOf((double)(recoveredValue426));
            int recoveredValue428 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue425), (java.lang.Object)(recoveredValue427));
            return;
         }
         byte recoveredValue429 = recoveredValue1[0];
         int recoveredValue430 = (recoveredValue429 & 255);
         if (recoveredValue430 < 32) {
            byte recoveredValue431 = this.spr_u2501__u00A9_();
            recoveredValue1[1] = recoveredValue431;
            byte recoveredValue432 = recoveredValue1[0];
            int recoveredValue433 = (recoveredValue432 & 255);
            if (recoveredValue433 < 247) {
               byte recoveredValue434 = recoveredValue1[0];
               int recoveredValue435 = (recoveredValue434 & 255);
               if (recoveredValue435 < 251) {
                  byte recoveredValue436 = this.spr_u2501__u00A9_();
                  recoveredValue1[2] = recoveredValue436;
                  byte recoveredValue437 = recoveredValue1[0];
                  if (!(recoveredValue437 != 28)) {
                     com.spire.presentation.packages.sprwvn recoveredValue438 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue439 = recoveredValue1[1];
                     int recoveredValue440 = (recoveredValue439 & 255);
                     int recoveredValue441 = (recoveredValue440 << 8);
                     byte recoveredValue442 = recoveredValue1[2];
                     int recoveredValue443 = (recoveredValue442 & 255);
                     int recoveredValue444 = (recoveredValue441 | recoveredValue443);
                     short recoveredValue445 = (short)(recoveredValue444);
                     java.lang.Short recoveredValue446 = java.lang.Short.valueOf((short)(recoveredValue445));
                     int recoveredValue447 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue438), (java.lang.Object)(recoveredValue446));
                     return;
                  }
                  byte recoveredValue448 = this.spr_u2501__u00A9_();
                  recoveredValue1[3] = recoveredValue448;
                  byte recoveredValue449 = this.spr_u2501__u00A9_();
                  recoveredValue1[4] = recoveredValue449;
                  byte recoveredValue450 = recoveredValue1[0];
                  if (!(recoveredValue450 != 29)) {
                     com.spire.presentation.packages.sprwvn recoveredValue451 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue452 = recoveredValue1[1];
                     int recoveredValue453 = (recoveredValue452 & 255);
                     int recoveredValue454 = (recoveredValue453 << 24);
                     byte recoveredValue455 = recoveredValue1[2];
                     int recoveredValue456 = (recoveredValue455 & 255);
                     int recoveredValue457 = (recoveredValue456 << 16);
                     int recoveredValue458 = (recoveredValue454 | recoveredValue457);
                     byte recoveredValue459 = recoveredValue1[3];
                     int recoveredValue460 = (recoveredValue459 & 255);
                     int recoveredValue461 = (recoveredValue460 << 8);
                     int recoveredValue462 = (recoveredValue458 | recoveredValue461);
                     byte recoveredValue463 = recoveredValue1[4];
                     int recoveredValue464 = (recoveredValue463 & 255);
                     int recoveredValue465 = (recoveredValue462 | recoveredValue464);
                     java.lang.Integer recoveredValue466 = java.lang.Integer.valueOf((int)(recoveredValue465));
                     int recoveredValue467 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue451), (java.lang.Object)(recoveredValue466));
                     return;
                  }
                  java.lang.IllegalArgumentException recoveredValue471 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(("g\u0016`\u000b\u00030S:Q>M;\u0003;L:P\u007fM0W\u007fE>O3\u00036M\u007fF6W7F-\u00030E\u007fB<@:S+B=O:\u0003)B3V:Pq"))))));
                  throw recoveredValue471;
               } else {
                  byte recoveredValue472 = recoveredValue1[0];
                  int recoveredValue473 = (recoveredValue472 & 255);
                  if (!(recoveredValue473 > 254)) {
                     com.spire.presentation.packages.sprwvn recoveredValue474 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue475 = recoveredValue1[0];
                     int recoveredValue476 = (recoveredValue475 & 255);
                     int recoveredValue477 = (recoveredValue476 - 251);
                     int recoveredValue478 = (-1 * recoveredValue477);
                     int recoveredValue479 = (recoveredValue478 * 256);
                     byte recoveredValue480 = recoveredValue1[1];
                     int recoveredValue481 = (recoveredValue480 & 255);
                     int recoveredValue482 = (recoveredValue479 - recoveredValue481);
                     int recoveredValue483 = (recoveredValue482 - 108);
                     java.lang.Integer recoveredValue484 = java.lang.Integer.valueOf((int)(recoveredValue483));
                     int recoveredValue485 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue474), (java.lang.Object)(recoveredValue484));
                     return;
                  }
                  byte recoveredValue486 = this.spr_u2501__u00A9_();
                  recoveredValue1[2] = recoveredValue486;
                  byte recoveredValue487 = recoveredValue1[0];
                  if (!(recoveredValue487 != 28)) {
                     com.spire.presentation.packages.sprwvn recoveredValue488 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue489 = recoveredValue1[1];
                     int recoveredValue490 = (recoveredValue489 & 255);
                     int recoveredValue491 = (recoveredValue490 << 8);
                     byte recoveredValue492 = recoveredValue1[2];
                     int recoveredValue493 = (recoveredValue492 & 255);
                     int recoveredValue494 = (recoveredValue491 | recoveredValue493);
                     short recoveredValue495 = (short)(recoveredValue494);
                     java.lang.Short recoveredValue496 = java.lang.Short.valueOf((short)(recoveredValue495));
                     int recoveredValue497 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue488), (java.lang.Object)(recoveredValue496));
                     return;
                  }
                  byte recoveredValue498 = this.spr_u2501__u00A9_();
                  recoveredValue1[3] = recoveredValue498;
                  byte recoveredValue499 = this.spr_u2501__u00A9_();
                  recoveredValue1[4] = recoveredValue499;
                  byte recoveredValue500 = recoveredValue1[0];
                  if (!(recoveredValue500 != 29)) {
                     com.spire.presentation.packages.sprwvn recoveredValue501 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue502 = recoveredValue1[1];
                     int recoveredValue503 = (recoveredValue502 & 255);
                     int recoveredValue504 = (recoveredValue503 << 24);
                     byte recoveredValue505 = recoveredValue1[2];
                     int recoveredValue506 = (recoveredValue505 & 255);
                     int recoveredValue507 = (recoveredValue506 << 16);
                     int recoveredValue508 = (recoveredValue504 | recoveredValue507);
                     byte recoveredValue509 = recoveredValue1[3];
                     int recoveredValue510 = (recoveredValue509 & 255);
                     int recoveredValue511 = (recoveredValue510 << 8);
                     int recoveredValue512 = (recoveredValue508 | recoveredValue511);
                     byte recoveredValue513 = recoveredValue1[4];
                     int recoveredValue514 = (recoveredValue513 & 255);
                     int recoveredValue515 = (recoveredValue512 | recoveredValue514);
                     java.lang.Integer recoveredValue516 = java.lang.Integer.valueOf((int)(recoveredValue515));
                     int recoveredValue517 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue501), (java.lang.Object)(recoveredValue516));
                     return;
                  }
                  java.lang.IllegalArgumentException recoveredValue521 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(("g\u0016`\u000b\u00030S:Q>M;\u0003;L:P\u007fM0W\u007fE>O3\u00036M\u007fF6W7F-\u00030E\u007fB<@:S+B=O:\u0003)B3V:Pq"))))));
                  throw recoveredValue521;
               }
            } else {
               byte recoveredValue522 = recoveredValue1[0];
               int recoveredValue523 = (recoveredValue522 & 255);
               if (!(recoveredValue523 > 250)) {
                  com.spire.presentation.packages.sprwvn recoveredValue524 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                  byte recoveredValue525 = recoveredValue1[0];
                  int recoveredValue526 = (recoveredValue525 & 255);
                  int recoveredValue527 = (recoveredValue526 - 247);
                  int recoveredValue528 = (recoveredValue527 * 256);
                  byte recoveredValue529 = recoveredValue1[1];
                  int recoveredValue530 = (recoveredValue529 & 255);
                  int recoveredValue531 = (recoveredValue528 + recoveredValue530);
                  int recoveredValue532 = (recoveredValue531 + 108);
                  java.lang.Integer recoveredValue533 = java.lang.Integer.valueOf((int)(recoveredValue532));
                  int recoveredValue534 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue524), (java.lang.Object)(recoveredValue533));
                  return;
               }
               byte recoveredValue535 = recoveredValue1[0];
               int recoveredValue536 = (recoveredValue535 & 255);
               if (recoveredValue536 < 251) {
                  byte recoveredValue537 = this.spr_u2501__u00A9_();
                  recoveredValue1[2] = recoveredValue537;
                  byte recoveredValue538 = recoveredValue1[0];
                  if (!(recoveredValue538 != 28)) {
                     com.spire.presentation.packages.sprwvn recoveredValue539 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue540 = recoveredValue1[1];
                     int recoveredValue541 = (recoveredValue540 & 255);
                     int recoveredValue542 = (recoveredValue541 << 8);
                     byte recoveredValue543 = recoveredValue1[2];
                     int recoveredValue544 = (recoveredValue543 & 255);
                     int recoveredValue545 = (recoveredValue542 | recoveredValue544);
                     short recoveredValue546 = (short)(recoveredValue545);
                     java.lang.Short recoveredValue547 = java.lang.Short.valueOf((short)(recoveredValue546));
                     int recoveredValue548 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue539), (java.lang.Object)(recoveredValue547));
                     return;
                  }
                  byte recoveredValue549 = this.spr_u2501__u00A9_();
                  recoveredValue1[3] = recoveredValue549;
                  byte recoveredValue550 = this.spr_u2501__u00A9_();
                  recoveredValue1[4] = recoveredValue550;
                  byte recoveredValue551 = recoveredValue1[0];
                  if (!(recoveredValue551 != 29)) {
                     com.spire.presentation.packages.sprwvn recoveredValue552 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue553 = recoveredValue1[1];
                     int recoveredValue554 = (recoveredValue553 & 255);
                     int recoveredValue555 = (recoveredValue554 << 24);
                     byte recoveredValue556 = recoveredValue1[2];
                     int recoveredValue557 = (recoveredValue556 & 255);
                     int recoveredValue558 = (recoveredValue557 << 16);
                     int recoveredValue559 = (recoveredValue555 | recoveredValue558);
                     byte recoveredValue560 = recoveredValue1[3];
                     int recoveredValue561 = (recoveredValue560 & 255);
                     int recoveredValue562 = (recoveredValue561 << 8);
                     int recoveredValue563 = (recoveredValue559 | recoveredValue562);
                     byte recoveredValue564 = recoveredValue1[4];
                     int recoveredValue565 = (recoveredValue564 & 255);
                     int recoveredValue566 = (recoveredValue563 | recoveredValue565);
                     java.lang.Integer recoveredValue567 = java.lang.Integer.valueOf((int)(recoveredValue566));
                     int recoveredValue568 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue552), (java.lang.Object)(recoveredValue567));
                     return;
                  }
                  java.lang.IllegalArgumentException recoveredValue572 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(("g\u0016`\u000b\u00030S:Q>M;\u0003;L:P\u007fM0W\u007fE>O3\u00036M\u007fF6W7F-\u00030E\u007fB<@:S+B=O:\u0003)B3V:Pq"))))));
                  throw recoveredValue572;
               } else {
                  byte recoveredValue573 = recoveredValue1[0];
                  int recoveredValue574 = (recoveredValue573 & 255);
                  if (!(recoveredValue574 > 254)) {
                     com.spire.presentation.packages.sprwvn recoveredValue575 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue576 = recoveredValue1[0];
                     int recoveredValue577 = (recoveredValue576 & 255);
                     int recoveredValue578 = (recoveredValue577 - 251);
                     int recoveredValue579 = (-1 * recoveredValue578);
                     int recoveredValue580 = (recoveredValue579 * 256);
                     byte recoveredValue581 = recoveredValue1[1];
                     int recoveredValue582 = (recoveredValue581 & 255);
                     int recoveredValue583 = (recoveredValue580 - recoveredValue582);
                     int recoveredValue584 = (recoveredValue583 - 108);
                     java.lang.Integer recoveredValue585 = java.lang.Integer.valueOf((int)(recoveredValue584));
                     int recoveredValue586 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue575), (java.lang.Object)(recoveredValue585));
                     return;
                  }
                  byte recoveredValue587 = this.spr_u2501__u00A9_();
                  recoveredValue1[2] = recoveredValue587;
                  byte recoveredValue588 = recoveredValue1[0];
                  if (!(recoveredValue588 != 28)) {
                     com.spire.presentation.packages.sprwvn recoveredValue589 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue590 = recoveredValue1[1];
                     int recoveredValue591 = (recoveredValue590 & 255);
                     int recoveredValue592 = (recoveredValue591 << 8);
                     byte recoveredValue593 = recoveredValue1[2];
                     int recoveredValue594 = (recoveredValue593 & 255);
                     int recoveredValue595 = (recoveredValue592 | recoveredValue594);
                     short recoveredValue596 = (short)(recoveredValue595);
                     java.lang.Short recoveredValue597 = java.lang.Short.valueOf((short)(recoveredValue596));
                     int recoveredValue598 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue589), (java.lang.Object)(recoveredValue597));
                     return;
                  }
                  byte recoveredValue599 = this.spr_u2501__u00A9_();
                  recoveredValue1[3] = recoveredValue599;
                  byte recoveredValue600 = this.spr_u2501__u00A9_();
                  recoveredValue1[4] = recoveredValue600;
                  byte recoveredValue601 = recoveredValue1[0];
                  if (!(recoveredValue601 != 29)) {
                     com.spire.presentation.packages.sprwvn recoveredValue602 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue603 = recoveredValue1[1];
                     int recoveredValue604 = (recoveredValue603 & 255);
                     int recoveredValue605 = (recoveredValue604 << 24);
                     byte recoveredValue606 = recoveredValue1[2];
                     int recoveredValue607 = (recoveredValue606 & 255);
                     int recoveredValue608 = (recoveredValue607 << 16);
                     int recoveredValue609 = (recoveredValue605 | recoveredValue608);
                     byte recoveredValue610 = recoveredValue1[3];
                     int recoveredValue611 = (recoveredValue610 & 255);
                     int recoveredValue612 = (recoveredValue611 << 8);
                     int recoveredValue613 = (recoveredValue609 | recoveredValue612);
                     byte recoveredValue614 = recoveredValue1[4];
                     int recoveredValue615 = (recoveredValue614 & 255);
                     int recoveredValue616 = (recoveredValue613 | recoveredValue615);
                     java.lang.Integer recoveredValue617 = java.lang.Integer.valueOf((int)(recoveredValue616));
                     int recoveredValue618 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue602), (java.lang.Object)(recoveredValue617));
                     return;
                  }
                  java.lang.IllegalArgumentException recoveredValue622 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(("g\u0016`\u000b\u00030S:Q>M;\u0003;L:P\u007fM0W\u007fE>O3\u00036M\u007fF6W7F-\u00030E\u007fB<@:S+B=O:\u0003)B3V:Pq"))))));
                  throw recoveredValue622;
               }
            }
         } else {
            byte recoveredValue623 = recoveredValue1[0];
            int recoveredValue624 = (recoveredValue623 & 255);
            if (!(recoveredValue624 > 246)) {
               com.spire.presentation.packages.sprwvn recoveredValue625 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
               byte recoveredValue626 = recoveredValue1[0];
               int recoveredValue627 = (recoveredValue626 & 255);
               int recoveredValue628 = (recoveredValue627 - 139);
               java.lang.Integer recoveredValue629 = java.lang.Integer.valueOf((int)(recoveredValue628));
               int recoveredValue630 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue625), (java.lang.Object)(recoveredValue629));
               return;
            }
            byte recoveredValue631 = this.spr_u2501__u00A9_();
            recoveredValue1[1] = recoveredValue631;
            byte recoveredValue632 = recoveredValue1[0];
            int recoveredValue633 = (recoveredValue632 & 255);
            if (recoveredValue633 < 247) {
               byte recoveredValue634 = recoveredValue1[0];
               int recoveredValue635 = (recoveredValue634 & 255);
               if (recoveredValue635 < 251) {
                  byte recoveredValue636 = this.spr_u2501__u00A9_();
                  recoveredValue1[2] = recoveredValue636;
                  byte recoveredValue637 = recoveredValue1[0];
                  if (!(recoveredValue637 != 28)) {
                     com.spire.presentation.packages.sprwvn recoveredValue638 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue639 = recoveredValue1[1];
                     int recoveredValue640 = (recoveredValue639 & 255);
                     int recoveredValue641 = (recoveredValue640 << 8);
                     byte recoveredValue642 = recoveredValue1[2];
                     int recoveredValue643 = (recoveredValue642 & 255);
                     int recoveredValue644 = (recoveredValue641 | recoveredValue643);
                     short recoveredValue645 = (short)(recoveredValue644);
                     java.lang.Short recoveredValue646 = java.lang.Short.valueOf((short)(recoveredValue645));
                     int recoveredValue647 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue638), (java.lang.Object)(recoveredValue646));
                     return;
                  }
                  byte recoveredValue648 = this.spr_u2501__u00A9_();
                  recoveredValue1[3] = recoveredValue648;
                  byte recoveredValue649 = this.spr_u2501__u00A9_();
                  recoveredValue1[4] = recoveredValue649;
                  byte recoveredValue650 = recoveredValue1[0];
                  if (!(recoveredValue650 != 29)) {
                     com.spire.presentation.packages.sprwvn recoveredValue651 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue652 = recoveredValue1[1];
                     int recoveredValue653 = (recoveredValue652 & 255);
                     int recoveredValue654 = (recoveredValue653 << 24);
                     byte recoveredValue655 = recoveredValue1[2];
                     int recoveredValue656 = (recoveredValue655 & 255);
                     int recoveredValue657 = (recoveredValue656 << 16);
                     int recoveredValue658 = (recoveredValue654 | recoveredValue657);
                     byte recoveredValue659 = recoveredValue1[3];
                     int recoveredValue660 = (recoveredValue659 & 255);
                     int recoveredValue661 = (recoveredValue660 << 8);
                     int recoveredValue662 = (recoveredValue658 | recoveredValue661);
                     byte recoveredValue663 = recoveredValue1[4];
                     int recoveredValue664 = (recoveredValue663 & 255);
                     int recoveredValue665 = (recoveredValue662 | recoveredValue664);
                     java.lang.Integer recoveredValue666 = java.lang.Integer.valueOf((int)(recoveredValue665));
                     int recoveredValue667 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue651), (java.lang.Object)(recoveredValue666));
                     return;
                  }
                  java.lang.IllegalArgumentException recoveredValue671 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(("g\u0016`\u000b\u00030S:Q>M;\u0003;L:P\u007fM0W\u007fE>O3\u00036M\u007fF6W7F-\u00030E\u007fB<@:S+B=O:\u0003)B3V:Pq"))))));
                  throw recoveredValue671;
               } else {
                  byte recoveredValue672 = recoveredValue1[0];
                  int recoveredValue673 = (recoveredValue672 & 255);
                  if (!(recoveredValue673 > 254)) {
                     com.spire.presentation.packages.sprwvn recoveredValue674 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue675 = recoveredValue1[0];
                     int recoveredValue676 = (recoveredValue675 & 255);
                     int recoveredValue677 = (recoveredValue676 - 251);
                     int recoveredValue678 = (-1 * recoveredValue677);
                     int recoveredValue679 = (recoveredValue678 * 256);
                     byte recoveredValue680 = recoveredValue1[1];
                     int recoveredValue681 = (recoveredValue680 & 255);
                     int recoveredValue682 = (recoveredValue679 - recoveredValue681);
                     int recoveredValue683 = (recoveredValue682 - 108);
                     java.lang.Integer recoveredValue684 = java.lang.Integer.valueOf((int)(recoveredValue683));
                     int recoveredValue685 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue674), (java.lang.Object)(recoveredValue684));
                     return;
                  }
                  byte recoveredValue686 = this.spr_u2501__u00A9_();
                  recoveredValue1[2] = recoveredValue686;
                  byte recoveredValue687 = recoveredValue1[0];
                  if (!(recoveredValue687 != 28)) {
                     com.spire.presentation.packages.sprwvn recoveredValue688 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue689 = recoveredValue1[1];
                     int recoveredValue690 = (recoveredValue689 & 255);
                     int recoveredValue691 = (recoveredValue690 << 8);
                     byte recoveredValue692 = recoveredValue1[2];
                     int recoveredValue693 = (recoveredValue692 & 255);
                     int recoveredValue694 = (recoveredValue691 | recoveredValue693);
                     short recoveredValue695 = (short)(recoveredValue694);
                     java.lang.Short recoveredValue696 = java.lang.Short.valueOf((short)(recoveredValue695));
                     int recoveredValue697 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue688), (java.lang.Object)(recoveredValue696));
                     return;
                  }
                  byte recoveredValue698 = this.spr_u2501__u00A9_();
                  recoveredValue1[3] = recoveredValue698;
                  byte recoveredValue699 = this.spr_u2501__u00A9_();
                  recoveredValue1[4] = recoveredValue699;
                  byte recoveredValue700 = recoveredValue1[0];
                  if (!(recoveredValue700 != 29)) {
                     com.spire.presentation.packages.sprwvn recoveredValue701 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue702 = recoveredValue1[1];
                     int recoveredValue703 = (recoveredValue702 & 255);
                     int recoveredValue704 = (recoveredValue703 << 24);
                     byte recoveredValue705 = recoveredValue1[2];
                     int recoveredValue706 = (recoveredValue705 & 255);
                     int recoveredValue707 = (recoveredValue706 << 16);
                     int recoveredValue708 = (recoveredValue704 | recoveredValue707);
                     byte recoveredValue709 = recoveredValue1[3];
                     int recoveredValue710 = (recoveredValue709 & 255);
                     int recoveredValue711 = (recoveredValue710 << 8);
                     int recoveredValue712 = (recoveredValue708 | recoveredValue711);
                     byte recoveredValue713 = recoveredValue1[4];
                     int recoveredValue714 = (recoveredValue713 & 255);
                     int recoveredValue715 = (recoveredValue712 | recoveredValue714);
                     java.lang.Integer recoveredValue716 = java.lang.Integer.valueOf((int)(recoveredValue715));
                     int recoveredValue717 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue701), (java.lang.Object)(recoveredValue716));
                     return;
                  }
                  java.lang.IllegalArgumentException recoveredValue721 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(("g\u0016`\u000b\u00030S:Q>M;\u0003;L:P\u007fM0W\u007fE>O3\u00036M\u007fF6W7F-\u00030E\u007fB<@:S+B=O:\u0003)B3V:Pq"))))));
                  throw recoveredValue721;
               }
            } else {
               byte recoveredValue722 = recoveredValue1[0];
               int recoveredValue723 = (recoveredValue722 & 255);
               if (!(recoveredValue723 > 250)) {
                  com.spire.presentation.packages.sprwvn recoveredValue724 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                  byte recoveredValue725 = recoveredValue1[0];
                  int recoveredValue726 = (recoveredValue725 & 255);
                  int recoveredValue727 = (recoveredValue726 - 247);
                  int recoveredValue728 = (recoveredValue727 * 256);
                  byte recoveredValue729 = recoveredValue1[1];
                  int recoveredValue730 = (recoveredValue729 & 255);
                  int recoveredValue731 = (recoveredValue728 + recoveredValue730);
                  int recoveredValue732 = (recoveredValue731 + 108);
                  java.lang.Integer recoveredValue733 = java.lang.Integer.valueOf((int)(recoveredValue732));
                  int recoveredValue734 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue724), (java.lang.Object)(recoveredValue733));
                  return;
               }
               byte recoveredValue735 = recoveredValue1[0];
               int recoveredValue736 = (recoveredValue735 & 255);
               if (recoveredValue736 < 251) {
                  byte recoveredValue737 = this.spr_u2501__u00A9_();
                  recoveredValue1[2] = recoveredValue737;
                  byte recoveredValue738 = recoveredValue1[0];
                  if (!(recoveredValue738 != 28)) {
                     com.spire.presentation.packages.sprwvn recoveredValue739 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue740 = recoveredValue1[1];
                     int recoveredValue741 = (recoveredValue740 & 255);
                     int recoveredValue742 = (recoveredValue741 << 8);
                     byte recoveredValue743 = recoveredValue1[2];
                     int recoveredValue744 = (recoveredValue743 & 255);
                     int recoveredValue745 = (recoveredValue742 | recoveredValue744);
                     short recoveredValue746 = (short)(recoveredValue745);
                     java.lang.Short recoveredValue747 = java.lang.Short.valueOf((short)(recoveredValue746));
                     int recoveredValue748 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue739), (java.lang.Object)(recoveredValue747));
                     return;
                  }
                  byte recoveredValue749 = this.spr_u2501__u00A9_();
                  recoveredValue1[3] = recoveredValue749;
                  byte recoveredValue750 = this.spr_u2501__u00A9_();
                  recoveredValue1[4] = recoveredValue750;
                  byte recoveredValue751 = recoveredValue1[0];
                  if (!(recoveredValue751 != 29)) {
                     com.spire.presentation.packages.sprwvn recoveredValue752 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue753 = recoveredValue1[1];
                     int recoveredValue754 = (recoveredValue753 & 255);
                     int recoveredValue755 = (recoveredValue754 << 24);
                     byte recoveredValue756 = recoveredValue1[2];
                     int recoveredValue757 = (recoveredValue756 & 255);
                     int recoveredValue758 = (recoveredValue757 << 16);
                     int recoveredValue759 = (recoveredValue755 | recoveredValue758);
                     byte recoveredValue760 = recoveredValue1[3];
                     int recoveredValue761 = (recoveredValue760 & 255);
                     int recoveredValue762 = (recoveredValue761 << 8);
                     int recoveredValue763 = (recoveredValue759 | recoveredValue762);
                     byte recoveredValue764 = recoveredValue1[4];
                     int recoveredValue765 = (recoveredValue764 & 255);
                     int recoveredValue766 = (recoveredValue763 | recoveredValue765);
                     java.lang.Integer recoveredValue767 = java.lang.Integer.valueOf((int)(recoveredValue766));
                     int recoveredValue768 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue752), (java.lang.Object)(recoveredValue767));
                     return;
                  }
                  java.lang.IllegalArgumentException recoveredValue772 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(("g\u0016`\u000b\u00030S:Q>M;\u0003;L:P\u007fM0W\u007fE>O3\u00036M\u007fF6W7F-\u00030E\u007fB<@:S+B=O:\u0003)B3V:Pq"))))));
                  throw recoveredValue772;
               } else {
                  byte recoveredValue773 = recoveredValue1[0];
                  int recoveredValue774 = (recoveredValue773 & 255);
                  if (!(recoveredValue774 > 254)) {
                     com.spire.presentation.packages.sprwvn recoveredValue775 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue776 = recoveredValue1[0];
                     int recoveredValue777 = (recoveredValue776 & 255);
                     int recoveredValue778 = (recoveredValue777 - 251);
                     int recoveredValue779 = (-1 * recoveredValue778);
                     int recoveredValue780 = (recoveredValue779 * 256);
                     byte recoveredValue781 = recoveredValue1[1];
                     int recoveredValue782 = (recoveredValue781 & 255);
                     int recoveredValue783 = (recoveredValue780 - recoveredValue782);
                     int recoveredValue784 = (recoveredValue783 - 108);
                     java.lang.Integer recoveredValue785 = java.lang.Integer.valueOf((int)(recoveredValue784));
                     int recoveredValue786 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue775), (java.lang.Object)(recoveredValue785));
                     return;
                  }
                  byte recoveredValue787 = this.spr_u2501__u00A9_();
                  recoveredValue1[2] = recoveredValue787;
                  byte recoveredValue788 = recoveredValue1[0];
                  if (!(recoveredValue788 != 28)) {
                     com.spire.presentation.packages.sprwvn recoveredValue789 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue790 = recoveredValue1[1];
                     int recoveredValue791 = (recoveredValue790 & 255);
                     int recoveredValue792 = (recoveredValue791 << 8);
                     byte recoveredValue793 = recoveredValue1[2];
                     int recoveredValue794 = (recoveredValue793 & 255);
                     int recoveredValue795 = (recoveredValue792 | recoveredValue794);
                     short recoveredValue796 = (short)(recoveredValue795);
                     java.lang.Short recoveredValue797 = java.lang.Short.valueOf((short)(recoveredValue796));
                     int recoveredValue798 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue789), (java.lang.Object)(recoveredValue797));
                     return;
                  }
                  byte recoveredValue799 = this.spr_u2501__u00A9_();
                  recoveredValue1[3] = recoveredValue799;
                  byte recoveredValue800 = this.spr_u2501__u00A9_();
                  recoveredValue1[4] = recoveredValue800;
                  byte recoveredValue801 = recoveredValue1[0];
                  if (!(recoveredValue801 != 29)) {
                     com.spire.presentation.packages.sprwvn recoveredValue802 = ((com.spire.presentation.packages.sprplr)(this)).spr_u201D_;
                     byte recoveredValue803 = recoveredValue1[1];
                     int recoveredValue804 = (recoveredValue803 & 255);
                     int recoveredValue805 = (recoveredValue804 << 24);
                     byte recoveredValue806 = recoveredValue1[2];
                     int recoveredValue807 = (recoveredValue806 & 255);
                     int recoveredValue808 = (recoveredValue807 << 16);
                     int recoveredValue809 = (recoveredValue805 | recoveredValue808);
                     byte recoveredValue810 = recoveredValue1[3];
                     int recoveredValue811 = (recoveredValue810 & 255);
                     int recoveredValue812 = (recoveredValue811 << 8);
                     int recoveredValue813 = (recoveredValue809 | recoveredValue812);
                     byte recoveredValue814 = recoveredValue1[4];
                     int recoveredValue815 = (recoveredValue814 & 255);
                     int recoveredValue816 = (recoveredValue813 | recoveredValue815);
                     java.lang.Integer recoveredValue817 = java.lang.Integer.valueOf((int)(recoveredValue816));
                     int recoveredValue818 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue802), (java.lang.Object)(recoveredValue817));
                     return;
                  }
                  java.lang.IllegalArgumentException recoveredValue822 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(("g\u0016`\u000b\u00030S:Q>M;\u0003;L:P\u007fM0W\u007fE>O3\u00036M\u007fF6W7F-\u00030E\u007fB<@:S+B=O:\u0003)B3V:Pq"))))));
                  throw recoveredValue822;
               }
            }
         }
      }
   }

   private byte spr_u2501__u00A9_() {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprplr)(this)).spr_u2026_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprplr)(this)).spr_u2031_;
      int recoveredValue2 = (recoveredValue1 + 1);
      ((com.spire.presentation.packages.sprplr)(this)).spr_u2031_ = recoveredValue2;
      byte recoveredValue3 = recoveredValue0[recoveredValue1];
      return (byte)(recoveredValue3);
   }

   private double spr_u2521__u2540_() {
      int recoveredValue0 = 0;
      java.lang.StringBuilder recoveredValue2 = new java.lang.StringBuilder();
      java.lang.StringBuilder recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 != 0) {
            java.lang.String recoveredValue6 = ((java.lang.StringBuilder)(recoveredValue3)).toString();
            double recoveredValue7 = com.spire.presentation.packages.sprebp.spr_u251B__u2521_((java.lang.String)(recoveredValue6));
            return (double)(recoveredValue7);
         } else {
            byte recoveredValue8 = this.spr_u2501__u00A9_();
            int recoveredValue9 = (recoveredValue8 & 255);
            short recoveredValue10 = (short)(recoveredValue9);
            short recoveredValue11 = recoveredValue10;
            short[] recoveredValue12 = new short[2];
            short[] recoveredValue13 = recoveredValue12;
            int recoveredValue14 = (recoveredValue11 & 240);
            int recoveredValue15 = (recoveredValue14 >> 4);
            short recoveredValue16 = (short)(recoveredValue15);
            recoveredValue13[0] = recoveredValue16;
            int recoveredValue17 = (recoveredValue11 & 15);
            short recoveredValue18 = (short)(recoveredValue17);
            recoveredValue13[1] = recoveredValue18;
            int recoveredValue19 = 0;
            int recoveredValue20 = (int)(recoveredValue4);
            int recoveredValue21 = (int)(recoveredValue19);
            int recoveredValue22 = (int)(0);
            looprecoveredValue23: while (true) {
               if (recoveredValue22 >= 2) {
                  int recoveredValue24 = (int)(recoveredValue20);
                  recoveredValue4 = recoveredValue24;
                  continue looprecoveredValue5;
               } else {
                  short recoveredValue25 = recoveredValue13[recoveredValue21];
                  if (recoveredValue25 < 0) {
                     short recoveredValue26 = recoveredValue13[recoveredValue21];
                     switch (recoveredValue26) {
                        case 10: {
                        java.lang.StringBuilder recoveredValue27 = (java.lang.StringBuilder)(recoveredValue3);
                        looprecoveredValue28: while (true) {
                           if (0 != 0) {
                              java.lang.StringBuilder recoveredValue29 = (java.lang.StringBuilder)(recoveredValue27);
                              recoveredValue27 = recoveredValue29;
                              continue looprecoveredValue28;
                           } else {
                              java.lang.String recoveredValue30 = ".";
                              java.lang.StringBuilder recoveredValue31 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue27), (java.lang.String)(recoveredValue30));
                              int recoveredValue32 = recoveredValue21 + (1);
                              int recoveredValue33 = (int)(recoveredValue20);
                              int recoveredValue34 = (int)(recoveredValue32);
                              int recoveredValue35 = (int)(recoveredValue32);
                              recoveredValue20 = recoveredValue33;
                              recoveredValue21 = recoveredValue34;
                              recoveredValue22 = recoveredValue35;
                              continue looprecoveredValue23;
                           }
                        }
                        }
                        case 11: {
                        java.lang.String recoveredValue36 = ".";
                        java.lang.String recoveredValue37 = com.spire.presentation.packages.sprqxe.spr_u2156__u201C_((java.lang.String)(recoveredValue36));
                        java.lang.StringBuilder recoveredValue38 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue3), (java.lang.String)(recoveredValue37));
                        int recoveredValue39 = recoveredValue21 + (1);
                        int recoveredValue40 = (int)(recoveredValue20);
                        int recoveredValue41 = (int)(recoveredValue39);
                        int recoveredValue42 = (int)(recoveredValue39);
                        recoveredValue20 = recoveredValue40;
                        recoveredValue21 = recoveredValue41;
                        recoveredValue22 = recoveredValue42;
                        continue looprecoveredValue23;
                        }
                        case 12: {
                        java.lang.String recoveredValue43 = "fr";
                        java.lang.String recoveredValue44 = com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(recoveredValue43));
                        java.lang.StringBuilder recoveredValue45 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue3), (java.lang.String)(recoveredValue44));
                        int recoveredValue46 = recoveredValue21 + (1);
                        int recoveredValue47 = (int)(recoveredValue20);
                        int recoveredValue48 = (int)(recoveredValue46);
                        int recoveredValue49 = (int)(recoveredValue46);
                        recoveredValue20 = recoveredValue47;
                        recoveredValue21 = recoveredValue48;
                        recoveredValue22 = recoveredValue49;
                        continue looprecoveredValue23;
                        }
                        case 13: {
                        java.lang.IllegalArgumentException recoveredValue53 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqxe.spr_u2156__u201C_((java.lang.String)(("\u001d\u000e<\u000e=\u001d*\u000fo\u0005&\t-\u0007*K9\n#\u001e*E"))))));
                        throw recoveredValue53;
                        }
                        case 14: {
                        java.lang.String recoveredValue54 = "-";
                        java.lang.StringBuilder recoveredValue55 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue3), (java.lang.String)(recoveredValue54));
                        int recoveredValue56 = recoveredValue21 + (1);
                        int recoveredValue57 = (int)(recoveredValue20);
                        int recoveredValue58 = (int)(recoveredValue56);
                        int recoveredValue59 = (int)(recoveredValue56);
                        recoveredValue20 = recoveredValue57;
                        recoveredValue21 = recoveredValue58;
                        recoveredValue22 = recoveredValue59;
                        continue looprecoveredValue23;
                        }
                        case 15: {
                        int recoveredValue60 = 1;
                        joinrecoveredValue61: {
                  if (recoveredValue21 != 0) {
                           
                           break joinrecoveredValue61;
                        } else {
                           
                           break joinrecoveredValue61;
                        }
                        }
                        int recoveredValue64 = recoveredValue21 + (1);
                        int recoveredValue65 = (int)(recoveredValue60);
                        int recoveredValue66 = (int)(recoveredValue64);
                        int recoveredValue67 = (int)(recoveredValue64);
                        recoveredValue20 = recoveredValue65;
                        recoveredValue21 = recoveredValue66;
                        recoveredValue22 = recoveredValue67;
                        continue looprecoveredValue23;
                        }
                        default: {
                        int recoveredValue68 = recoveredValue21 + (1);
                        int recoveredValue69 = (int)(recoveredValue20);
                        int recoveredValue70 = (int)(recoveredValue68);
                        int recoveredValue71 = (int)(recoveredValue68);
                        recoveredValue20 = recoveredValue69;
                        recoveredValue21 = recoveredValue70;
                        recoveredValue22 = recoveredValue71;
                        continue looprecoveredValue23;
                        }
                     }
                  } else {
                     short recoveredValue72 = recoveredValue13[recoveredValue21];
                     if (recoveredValue72 > 9) {
                        short recoveredValue73 = recoveredValue13[recoveredValue21];
                        switch (recoveredValue73) {
                           case 10: {
                           java.lang.StringBuilder recoveredValue74 = (java.lang.StringBuilder)(recoveredValue3);
                           looprecoveredValue75: while (true) {
                              if (0 != 0) {
                                 java.lang.StringBuilder recoveredValue76 = (java.lang.StringBuilder)(recoveredValue74);
                                 recoveredValue74 = recoveredValue76;
                                 continue looprecoveredValue75;
                              } else {
                                 java.lang.String recoveredValue77 = ".";
                                 java.lang.StringBuilder recoveredValue78 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue74), (java.lang.String)(recoveredValue77));
                                 int recoveredValue79 = recoveredValue21 + (1);
                                 int recoveredValue80 = (int)(recoveredValue20);
                                 int recoveredValue81 = (int)(recoveredValue79);
                                 int recoveredValue82 = (int)(recoveredValue79);
                                 recoveredValue20 = recoveredValue80;
                                 recoveredValue21 = recoveredValue81;
                                 recoveredValue22 = recoveredValue82;
                                 continue looprecoveredValue23;
                              }
                           }
                           }
                           case 11: {
                           java.lang.String recoveredValue83 = ".";
                           java.lang.String recoveredValue84 = com.spire.presentation.packages.sprqxe.spr_u2156__u201C_((java.lang.String)(recoveredValue83));
                           java.lang.StringBuilder recoveredValue85 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue3), (java.lang.String)(recoveredValue84));
                           int recoveredValue86 = recoveredValue21 + (1);
                           int recoveredValue87 = (int)(recoveredValue20);
                           int recoveredValue88 = (int)(recoveredValue86);
                           int recoveredValue89 = (int)(recoveredValue86);
                           recoveredValue20 = recoveredValue87;
                           recoveredValue21 = recoveredValue88;
                           recoveredValue22 = recoveredValue89;
                           continue looprecoveredValue23;
                           }
                           case 12: {
                           java.lang.String recoveredValue90 = "fr";
                           java.lang.String recoveredValue91 = com.spire.presentation.packages.sprgpa.spr_u2156__u201C_((java.lang.String)(recoveredValue90));
                           java.lang.StringBuilder recoveredValue92 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue3), (java.lang.String)(recoveredValue91));
                           int recoveredValue93 = recoveredValue21 + (1);
                           int recoveredValue94 = (int)(recoveredValue20);
                           int recoveredValue95 = (int)(recoveredValue93);
                           int recoveredValue96 = (int)(recoveredValue93);
                           recoveredValue20 = recoveredValue94;
                           recoveredValue21 = recoveredValue95;
                           recoveredValue22 = recoveredValue96;
                           continue looprecoveredValue23;
                           }
                           case 13: {
                           java.lang.IllegalArgumentException recoveredValue100 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqxe.spr_u2156__u201C_((java.lang.String)(("\u001d\u000e<\u000e=\u001d*\u000fo\u0005&\t-\u0007*K9\n#\u001e*E"))))));
                           throw recoveredValue100;
                           }
                           case 14: {
                           java.lang.String recoveredValue101 = "-";
                           java.lang.StringBuilder recoveredValue102 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue3), (java.lang.String)(recoveredValue101));
                           int recoveredValue103 = recoveredValue21 + (1);
                           int recoveredValue104 = (int)(recoveredValue20);
                           int recoveredValue105 = (int)(recoveredValue103);
                           int recoveredValue106 = (int)(recoveredValue103);
                           recoveredValue20 = recoveredValue104;
                           recoveredValue21 = recoveredValue105;
                           recoveredValue22 = recoveredValue106;
                           continue looprecoveredValue23;
                           }
                           case 15: {
                           int recoveredValue107 = 1;
                           joinrecoveredValue108: {
                     if (recoveredValue21 != 0) {
                              
                              break joinrecoveredValue108;
                           } else {
                              
                              break joinrecoveredValue108;
                           }
                           }
                           int recoveredValue111 = recoveredValue21 + (1);
                           int recoveredValue112 = (int)(recoveredValue107);
                           int recoveredValue113 = (int)(recoveredValue111);
                           int recoveredValue114 = (int)(recoveredValue111);
                           recoveredValue20 = recoveredValue112;
                           recoveredValue21 = recoveredValue113;
                           recoveredValue22 = recoveredValue114;
                           continue looprecoveredValue23;
                           }
                           default: {
                           int recoveredValue115 = recoveredValue21 + (1);
                           int recoveredValue116 = (int)(recoveredValue20);
                           int recoveredValue117 = (int)(recoveredValue115);
                           int recoveredValue118 = (int)(recoveredValue115);
                           recoveredValue20 = recoveredValue116;
                           recoveredValue21 = recoveredValue117;
                           recoveredValue22 = recoveredValue118;
                           continue looprecoveredValue23;
                           }
                        }
                     } else {
                        short recoveredValue119 = recoveredValue13[recoveredValue21];
                        java.lang.StringBuilder recoveredValue120 = ((java.lang.StringBuilder)(recoveredValue3)).append((int)(recoveredValue119));
                        int recoveredValue121 = recoveredValue21 + (1);
                        int recoveredValue122 = (int)(recoveredValue20);
                        int recoveredValue123 = (int)(recoveredValue121);
                        int recoveredValue124 = (int)(recoveredValue121);
                        recoveredValue20 = recoveredValue122;
                        recoveredValue21 = recoveredValue123;
                        recoveredValue22 = recoveredValue124;
                        continue looprecoveredValue23;
                     }
                  }
               }
            }
         }
      }
   }
}
