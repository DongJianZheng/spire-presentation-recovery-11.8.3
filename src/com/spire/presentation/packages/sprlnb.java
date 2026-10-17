package com.spire.presentation.packages;

public class sprlnb extends sprxsb {
   private int spr_u201C_;
   public static final int spr_u2018_ = 1;
   public static final int spr_u2020_ = 2;
   private sprlc spr_u2026_;
   public static final int spr_u203C_ = 3;
   private int spr_u201D_;

   @Override
   public sprt spr_u257D__u2030_/* $VF was: spr╽‰ */(int i) {
      i /= 8;
      byte[] abyte = this.spr_u2551__u2030_/* $VF was: spr║‰ */(3, i);
      return new sprnld(abyte, 0, i);
   }

   @Override
   public sprt spr_u2122__u2031_/* $VF was: spr™‱ */(int i) {
      i /= 8;
      byte[] abyte = this.spr_u2551__u2030_/* $VF was: spr║‰ */(1, i);
      return new sprnld(abyte, 0, i);
   }

   @Override
   public sprt spr_u222F__u2030_/* $VF was: spr∯‰ */(int i, int j) {
      i /= 8;
      j /= 8;
      byte[] abyte = this.spr_u2551__u2030_/* $VF was: spr║‰ */(1, i);
      byte[] abyte1 = this.spr_u2551__u2030_/* $VF was: spr║‰ */(2, j);
      return new sprnjd(new sprnld(abyte, 0, i), abyte1, 0, j);
   }

   public sprlnb(sprlc sprlc) {
      this.spr_u2026_ = sprlc;
      if (sprlc instanceof sprfmd) {
         this.spr_u201D_ = 16;
         this.spr_u201C_ = 64;
      } else if (sprlc instanceof sprlid) {
         this.spr_u201D_ = 20;
         this.spr_u201C_ = 64;
      } else if (sprlc instanceof sprand) {
         this.spr_u201D_ = 20;
         this.spr_u201C_ = 64;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprxaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("2D\u0011H\u0005YV"))
               .append(sprlc.spr_u2589_/* $VF was: spr▉ */())
               .append(sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("tz:|!\u007f$`&{1k"))
               .toString()
         );
      }
   }

   private byte[] spr_u2551__u2030_(int arg0, int arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
      byte[] recoveredValue1 = new byte[recoveredValue0];
      byte[] recoveredValue2 = recoveredValue1;
      byte[] recoveredValue3 = new byte[arg1];
      byte[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = recoveredValue2.length;
         if (recoveredValue7 == recoveredValue9) {
            byte[] recoveredValue10 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u201D_;
            if (recoveredValue10 == null) {
               byte[] recoveredValue11 = new byte[0];
               byte[] recoveredValue12 = recoveredValue11;
               byte[] recoveredValue13 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u203C_;
               if (recoveredValue13 == null) {
                  byte[] recoveredValue14 = new byte[0];
                  byte[] recoveredValue15 = recoveredValue14;
                  int recoveredValue16 = recoveredValue12.length;
                  int recoveredValue17 = recoveredValue15.length;
                  int recoveredValue18 = (recoveredValue16 + recoveredValue17);
                  byte[] recoveredValue19 = new byte[recoveredValue18];
                  byte[] recoveredValue20 = recoveredValue19;
                  int recoveredValue21 = recoveredValue12.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(0), (java.lang.Object)(recoveredValue20), (int)(0), (int)(recoveredValue21));
                  int recoveredValue22 = recoveredValue12.length;
                  int recoveredValue23 = recoveredValue15.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue15), (int)(0), (java.lang.Object)(recoveredValue20), (int)(recoveredValue22), (int)(recoveredValue23));
                  int recoveredValue24 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                  byte[] recoveredValue25 = new byte[recoveredValue24];
                  byte[] recoveredValue26 = recoveredValue25;
                  int recoveredValue27 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                  int recoveredValue28 = (arg1 + recoveredValue27);
                  int recoveredValue29 = (recoveredValue28 - 1);
                  int recoveredValue30 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                  int recoveredValue31 = (recoveredValue29 / recoveredValue30);
                  int recoveredValue32 = recoveredValue31;
                  int recoveredValue33 = 1;
                  int recoveredValue34 = (int)(recoveredValue33);
                  int recoveredValue35 = (int)(1);
                  looprecoveredValue36: while (true) {
                     if (recoveredValue35 > recoveredValue32) {
                        return (byte[])(recoveredValue4);
                     } else {
                        int recoveredValue37 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                        byte[] recoveredValue38 = new byte[recoveredValue37];
                        byte[] recoveredValue39 = recoveredValue38;
                        com.spire.presentation.packages.sprlc recoveredValue40 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                        int recoveredValue41 = recoveredValue2.length;
                        ((com.spire.presentation.packages.sprlc)(recoveredValue40)).spr_u2449_((byte[])(recoveredValue2), (int)(0), (int)(recoveredValue41));
                        com.spire.presentation.packages.sprlc recoveredValue42 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                        int recoveredValue43 = recoveredValue20.length;
                        ((com.spire.presentation.packages.sprlc)(recoveredValue42)).spr_u2449_((byte[])(recoveredValue20), (int)(0), (int)(recoveredValue43));
                        com.spire.presentation.packages.sprlc recoveredValue44 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                        int recoveredValue45 = ((com.spire.presentation.packages.sprlc)(recoveredValue44)).spr_u257E_((byte[])(recoveredValue39), (int)(0));
                        int recoveredValue46 = 1;
                        int recoveredValue47 = (int)(recoveredValue46);
                        int recoveredValue48 = (int)(recoveredValue46);
                        looprecoveredValue49: while (true) {
                           int recoveredValue50 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u2031_;
                           if (recoveredValue48 == recoveredValue50) {
                              int recoveredValue51 = 0;
                              int recoveredValue52 = (int)(recoveredValue51);
                              int recoveredValue53 = (int)(0);
                              looprecoveredValue54: while (true) {
                                 int recoveredValue55 = recoveredValue26.length;
                                 if (recoveredValue53 == recoveredValue55) {
                                    int recoveredValue56 = 0;
                                    int recoveredValue57 = (int)(recoveredValue56);
                                    int recoveredValue58 = (int)(0);
                                    looprecoveredValue59: while (true) {
                                       int recoveredValue60 = recoveredValue20.length;
                                       int recoveredValue61 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                       int recoveredValue62 = (recoveredValue60 / recoveredValue61);
                                       if (recoveredValue58 == recoveredValue62) {
                                          joinrecoveredValue63: {
                                    if (recoveredValue34 != recoveredValue32) {
                                             int recoveredValue64 = (recoveredValue34 - 1);
                                             int recoveredValue65 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                             int recoveredValue66 = (recoveredValue64 * recoveredValue65);
                                             int recoveredValue67 = recoveredValue39.length;
                                             java.lang.System.arraycopy((java.lang.Object)(recoveredValue39), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue66), (int)(recoveredValue67));
                                             
                                             break joinrecoveredValue63;
                                          } else {
                                             int recoveredValue69 = (recoveredValue34 - 1);
                                             int recoveredValue70 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                             int recoveredValue71 = (recoveredValue69 * recoveredValue70);
                                             int recoveredValue72 = recoveredValue4.length;
                                             int recoveredValue73 = (recoveredValue34 - 1);
                                             int recoveredValue74 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                             int recoveredValue75 = (recoveredValue73 * recoveredValue74);
                                             int recoveredValue76 = (recoveredValue72 - recoveredValue75);
                                             java.lang.System.arraycopy((java.lang.Object)(recoveredValue39), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue71), (int)(recoveredValue76));
                                             
                                             break joinrecoveredValue63;
                                          }
                                          }
                                          int recoveredValue78 = recoveredValue34 + (1);
                                          int recoveredValue79 = (int)(recoveredValue78);
                                          int recoveredValue80 = (int)(recoveredValue78);
                                          recoveredValue34 = recoveredValue79;
                                          recoveredValue35 = recoveredValue80;
                                          continue looprecoveredValue36;
                                       } else {
                                          int recoveredValue81 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                          int recoveredValue82 = recoveredValue57 + (1);
                                          int recoveredValue83 = (recoveredValue57 * recoveredValue81);
                                          this.spr_u253B__u2030_((byte[])(recoveredValue20), (int)(recoveredValue83), (byte[])(recoveredValue26));
                                          int recoveredValue84 = (int)(recoveredValue82);
                                          int recoveredValue85 = (int)(recoveredValue82);
                                          recoveredValue57 = recoveredValue84;
                                          recoveredValue58 = recoveredValue85;
                                          continue looprecoveredValue59;
                                       }
                                    }
                                 } else {
                                    int recoveredValue86 = recoveredValue39.length;
                                    int recoveredValue87 = (recoveredValue52 % recoveredValue86);
                                    byte recoveredValue88 = recoveredValue39[recoveredValue87];
                                    int recoveredValue89 = recoveredValue52 + (1);
                                    recoveredValue26[recoveredValue34] = recoveredValue88;
                                    int recoveredValue90 = (int)(recoveredValue89);
                                    int recoveredValue91 = (int)(recoveredValue89);
                                    recoveredValue52 = recoveredValue90;
                                    recoveredValue53 = recoveredValue91;
                                    continue looprecoveredValue54;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprlc recoveredValue92 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                              int recoveredValue93 = recoveredValue39.length;
                              ((com.spire.presentation.packages.sprlc)(recoveredValue92)).spr_u2449_((byte[])(recoveredValue39), (int)(0), (int)(recoveredValue93));
                              com.spire.presentation.packages.sprlc recoveredValue94 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                              int recoveredValue95 = recoveredValue47 + (1);
                              int recoveredValue96 = ((com.spire.presentation.packages.sprlc)(recoveredValue94)).spr_u257E_((byte[])(recoveredValue39), (int)(0));
                              int recoveredValue97 = (int)(recoveredValue95);
                              int recoveredValue98 = (int)(recoveredValue95);
                              recoveredValue47 = recoveredValue97;
                              recoveredValue48 = recoveredValue98;
                              continue looprecoveredValue49;
                           }
                        }
                     }
                  }
               } else {
                  byte[] recoveredValue99 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u203C_;
                  int recoveredValue100 = recoveredValue99.length;
                  if (recoveredValue100 == 0) {
                     byte[] recoveredValue101 = new byte[0];
                     byte[] recoveredValue102 = recoveredValue101;
                     int recoveredValue103 = recoveredValue12.length;
                     int recoveredValue104 = recoveredValue102.length;
                     int recoveredValue105 = (recoveredValue103 + recoveredValue104);
                     byte[] recoveredValue106 = new byte[recoveredValue105];
                     byte[] recoveredValue107 = recoveredValue106;
                     int recoveredValue108 = recoveredValue12.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(0), (java.lang.Object)(recoveredValue107), (int)(0), (int)(recoveredValue108));
                     int recoveredValue109 = recoveredValue12.length;
                     int recoveredValue110 = recoveredValue102.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue102), (int)(0), (java.lang.Object)(recoveredValue107), (int)(recoveredValue109), (int)(recoveredValue110));
                     int recoveredValue111 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                     byte[] recoveredValue112 = new byte[recoveredValue111];
                     byte[] recoveredValue113 = recoveredValue112;
                     int recoveredValue114 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                     int recoveredValue115 = (arg1 + recoveredValue114);
                     int recoveredValue116 = (recoveredValue115 - 1);
                     int recoveredValue117 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                     int recoveredValue118 = (recoveredValue116 / recoveredValue117);
                     int recoveredValue119 = recoveredValue118;
                     int recoveredValue120 = 1;
                     int recoveredValue121 = (int)(recoveredValue120);
                     int recoveredValue122 = (int)(1);
                     looprecoveredValue123: while (true) {
                        if (recoveredValue122 > recoveredValue119) {
                           return (byte[])(recoveredValue4);
                        } else {
                           int recoveredValue124 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                           byte[] recoveredValue125 = new byte[recoveredValue124];
                           byte[] recoveredValue126 = recoveredValue125;
                           com.spire.presentation.packages.sprlc recoveredValue127 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                           int recoveredValue128 = recoveredValue2.length;
                           ((com.spire.presentation.packages.sprlc)(recoveredValue127)).spr_u2449_((byte[])(recoveredValue2), (int)(0), (int)(recoveredValue128));
                           com.spire.presentation.packages.sprlc recoveredValue129 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                           int recoveredValue130 = recoveredValue107.length;
                           ((com.spire.presentation.packages.sprlc)(recoveredValue129)).spr_u2449_((byte[])(recoveredValue107), (int)(0), (int)(recoveredValue130));
                           com.spire.presentation.packages.sprlc recoveredValue131 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                           int recoveredValue132 = ((com.spire.presentation.packages.sprlc)(recoveredValue131)).spr_u257E_((byte[])(recoveredValue126), (int)(0));
                           int recoveredValue133 = 1;
                           int recoveredValue134 = (int)(recoveredValue133);
                           int recoveredValue135 = (int)(recoveredValue133);
                           looprecoveredValue136: while (true) {
                              int recoveredValue137 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u2031_;
                              if (recoveredValue135 == recoveredValue137) {
                                 int recoveredValue138 = 0;
                                 int recoveredValue139 = (int)(recoveredValue138);
                                 int recoveredValue140 = (int)(0);
                                 looprecoveredValue141: while (true) {
                                    int recoveredValue142 = recoveredValue113.length;
                                    if (recoveredValue140 == recoveredValue142) {
                                       int recoveredValue143 = 0;
                                       int recoveredValue144 = (int)(recoveredValue143);
                                       int recoveredValue145 = (int)(0);
                                       looprecoveredValue146: while (true) {
                                          int recoveredValue147 = recoveredValue107.length;
                                          int recoveredValue148 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                          int recoveredValue149 = (recoveredValue147 / recoveredValue148);
                                          if (recoveredValue145 == recoveredValue149) {
                                             joinrecoveredValue150: {
                                       if (recoveredValue121 != recoveredValue119) {
                                                int recoveredValue151 = (recoveredValue121 - 1);
                                                int recoveredValue152 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                int recoveredValue153 = (recoveredValue151 * recoveredValue152);
                                                int recoveredValue154 = recoveredValue126.length;
                                                java.lang.System.arraycopy((java.lang.Object)(recoveredValue126), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue153), (int)(recoveredValue154));
                                                
                                                break joinrecoveredValue150;
                                             } else {
                                                int recoveredValue156 = (recoveredValue121 - 1);
                                                int recoveredValue157 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                int recoveredValue158 = (recoveredValue156 * recoveredValue157);
                                                int recoveredValue159 = recoveredValue4.length;
                                                int recoveredValue160 = (recoveredValue121 - 1);
                                                int recoveredValue161 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                int recoveredValue162 = (recoveredValue160 * recoveredValue161);
                                                int recoveredValue163 = (recoveredValue159 - recoveredValue162);
                                                java.lang.System.arraycopy((java.lang.Object)(recoveredValue126), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue158), (int)(recoveredValue163));
                                                
                                                break joinrecoveredValue150;
                                             }
                                             }
                                             int recoveredValue165 = recoveredValue121 + (1);
                                             int recoveredValue166 = (int)(recoveredValue165);
                                             int recoveredValue167 = (int)(recoveredValue165);
                                             recoveredValue121 = recoveredValue166;
                                             recoveredValue122 = recoveredValue167;
                                             continue looprecoveredValue123;
                                          } else {
                                             int recoveredValue168 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                             int recoveredValue169 = recoveredValue144 + (1);
                                             int recoveredValue170 = (recoveredValue144 * recoveredValue168);
                                             this.spr_u253B__u2030_((byte[])(recoveredValue107), (int)(recoveredValue170), (byte[])(recoveredValue113));
                                             int recoveredValue171 = (int)(recoveredValue169);
                                             int recoveredValue172 = (int)(recoveredValue169);
                                             recoveredValue144 = recoveredValue171;
                                             recoveredValue145 = recoveredValue172;
                                             continue looprecoveredValue146;
                                          }
                                       }
                                    } else {
                                       int recoveredValue173 = recoveredValue126.length;
                                       int recoveredValue174 = (recoveredValue139 % recoveredValue173);
                                       byte recoveredValue175 = recoveredValue126[recoveredValue174];
                                       int recoveredValue176 = recoveredValue139 + (1);
                                       recoveredValue113[recoveredValue121] = recoveredValue175;
                                       int recoveredValue177 = (int)(recoveredValue176);
                                       int recoveredValue178 = (int)(recoveredValue176);
                                       recoveredValue139 = recoveredValue177;
                                       recoveredValue140 = recoveredValue178;
                                       continue looprecoveredValue141;
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprlc recoveredValue179 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                 int recoveredValue180 = recoveredValue126.length;
                                 ((com.spire.presentation.packages.sprlc)(recoveredValue179)).spr_u2449_((byte[])(recoveredValue126), (int)(0), (int)(recoveredValue180));
                                 com.spire.presentation.packages.sprlc recoveredValue181 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                 int recoveredValue182 = recoveredValue134 + (1);
                                 int recoveredValue183 = ((com.spire.presentation.packages.sprlc)(recoveredValue181)).spr_u257E_((byte[])(recoveredValue126), (int)(0));
                                 int recoveredValue184 = (int)(recoveredValue182);
                                 int recoveredValue185 = (int)(recoveredValue182);
                                 recoveredValue134 = recoveredValue184;
                                 recoveredValue135 = recoveredValue185;
                                 continue looprecoveredValue136;
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue186 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                     byte[] recoveredValue187 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u203C_;
                     int recoveredValue188 = recoveredValue187.length;
                     int recoveredValue189 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                     int recoveredValue190 = (recoveredValue188 + recoveredValue189);
                     int recoveredValue191 = (recoveredValue190 - 1);
                     int recoveredValue192 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                     int recoveredValue193 = (recoveredValue191 / recoveredValue192);
                     int recoveredValue194 = (recoveredValue186 * recoveredValue193);
                     byte[] recoveredValue195 = new byte[recoveredValue194];
                     byte[] recoveredValue196 = recoveredValue195;
                     int recoveredValue197 = 0;
                     int recoveredValue198 = (int)(recoveredValue197);
                     int recoveredValue199 = (int)(0);
                     looprecoveredValue200: while (true) {
                        int recoveredValue201 = recoveredValue196.length;
                        if (recoveredValue199 == recoveredValue201) {
                           int recoveredValue202 = recoveredValue12.length;
                           int recoveredValue203 = recoveredValue196.length;
                           int recoveredValue204 = (recoveredValue202 + recoveredValue203);
                           byte[] recoveredValue205 = new byte[recoveredValue204];
                           byte[] recoveredValue206 = recoveredValue205;
                           int recoveredValue207 = recoveredValue12.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(0), (java.lang.Object)(recoveredValue206), (int)(0), (int)(recoveredValue207));
                           int recoveredValue208 = recoveredValue12.length;
                           int recoveredValue209 = recoveredValue196.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue196), (int)(0), (java.lang.Object)(recoveredValue206), (int)(recoveredValue208), (int)(recoveredValue209));
                           int recoveredValue210 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                           byte[] recoveredValue211 = new byte[recoveredValue210];
                           byte[] recoveredValue212 = recoveredValue211;
                           int recoveredValue213 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                           int recoveredValue214 = (arg1 + recoveredValue213);
                           int recoveredValue215 = (recoveredValue214 - 1);
                           int recoveredValue216 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                           int recoveredValue217 = (recoveredValue215 / recoveredValue216);
                           int recoveredValue218 = recoveredValue217;
                           int recoveredValue219 = 1;
                           int recoveredValue220 = (int)(recoveredValue219);
                           int recoveredValue221 = (int)(1);
                           looprecoveredValue222: while (true) {
                              if (recoveredValue221 > recoveredValue218) {
                                 return (byte[])(recoveredValue4);
                              } else {
                                 int recoveredValue223 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                 byte[] recoveredValue224 = new byte[recoveredValue223];
                                 byte[] recoveredValue225 = recoveredValue224;
                                 com.spire.presentation.packages.sprlc recoveredValue226 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                 int recoveredValue227 = recoveredValue2.length;
                                 ((com.spire.presentation.packages.sprlc)(recoveredValue226)).spr_u2449_((byte[])(recoveredValue2), (int)(0), (int)(recoveredValue227));
                                 com.spire.presentation.packages.sprlc recoveredValue228 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                 int recoveredValue229 = recoveredValue206.length;
                                 ((com.spire.presentation.packages.sprlc)(recoveredValue228)).spr_u2449_((byte[])(recoveredValue206), (int)(0), (int)(recoveredValue229));
                                 com.spire.presentation.packages.sprlc recoveredValue230 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                 int recoveredValue231 = ((com.spire.presentation.packages.sprlc)(recoveredValue230)).spr_u257E_((byte[])(recoveredValue225), (int)(0));
                                 int recoveredValue232 = 1;
                                 int recoveredValue233 = (int)(recoveredValue232);
                                 int recoveredValue234 = (int)(recoveredValue232);
                                 looprecoveredValue235: while (true) {
                                    int recoveredValue236 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u2031_;
                                    if (recoveredValue234 == recoveredValue236) {
                                       int recoveredValue237 = 0;
                                       int recoveredValue238 = (int)(recoveredValue237);
                                       int recoveredValue239 = (int)(0);
                                       looprecoveredValue240: while (true) {
                                          int recoveredValue241 = recoveredValue212.length;
                                          if (recoveredValue239 == recoveredValue241) {
                                             int recoveredValue242 = 0;
                                             int recoveredValue243 = (int)(recoveredValue242);
                                             int recoveredValue244 = (int)(0);
                                             looprecoveredValue245: while (true) {
                                                int recoveredValue246 = recoveredValue206.length;
                                                int recoveredValue247 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                                int recoveredValue248 = (recoveredValue246 / recoveredValue247);
                                                if (recoveredValue244 == recoveredValue248) {
                                                   joinrecoveredValue249: {
                                             if (recoveredValue220 != recoveredValue218) {
                                                      int recoveredValue250 = (recoveredValue220 - 1);
                                                      int recoveredValue251 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                      int recoveredValue252 = (recoveredValue250 * recoveredValue251);
                                                      int recoveredValue253 = recoveredValue225.length;
                                                      java.lang.System.arraycopy((java.lang.Object)(recoveredValue225), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue252), (int)(recoveredValue253));
                                                      
                                                      break joinrecoveredValue249;
                                                   } else {
                                                      int recoveredValue255 = (recoveredValue220 - 1);
                                                      int recoveredValue256 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                      int recoveredValue257 = (recoveredValue255 * recoveredValue256);
                                                      int recoveredValue258 = recoveredValue4.length;
                                                      int recoveredValue259 = (recoveredValue220 - 1);
                                                      int recoveredValue260 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                      int recoveredValue261 = (recoveredValue259 * recoveredValue260);
                                                      int recoveredValue262 = (recoveredValue258 - recoveredValue261);
                                                      java.lang.System.arraycopy((java.lang.Object)(recoveredValue225), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue257), (int)(recoveredValue262));
                                                      
                                                      break joinrecoveredValue249;
                                                   }
                                                   }
                                                   int recoveredValue264 = recoveredValue220 + (1);
                                                   int recoveredValue265 = (int)(recoveredValue264);
                                                   int recoveredValue266 = (int)(recoveredValue264);
                                                   recoveredValue220 = recoveredValue265;
                                                   recoveredValue221 = recoveredValue266;
                                                   continue looprecoveredValue222;
                                                } else {
                                                   int recoveredValue267 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                                   int recoveredValue268 = recoveredValue243 + (1);
                                                   int recoveredValue269 = (recoveredValue243 * recoveredValue267);
                                                   this.spr_u253B__u2030_((byte[])(recoveredValue206), (int)(recoveredValue269), (byte[])(recoveredValue212));
                                                   int recoveredValue270 = (int)(recoveredValue268);
                                                   int recoveredValue271 = (int)(recoveredValue268);
                                                   recoveredValue243 = recoveredValue270;
                                                   recoveredValue244 = recoveredValue271;
                                                   continue looprecoveredValue245;
                                                }
                                             }
                                          } else {
                                             int recoveredValue272 = recoveredValue225.length;
                                             int recoveredValue273 = (recoveredValue238 % recoveredValue272);
                                             byte recoveredValue274 = recoveredValue225[recoveredValue273];
                                             int recoveredValue275 = recoveredValue238 + (1);
                                             recoveredValue212[recoveredValue220] = recoveredValue274;
                                             int recoveredValue276 = (int)(recoveredValue275);
                                             int recoveredValue277 = (int)(recoveredValue275);
                                             recoveredValue238 = recoveredValue276;
                                             recoveredValue239 = recoveredValue277;
                                             continue looprecoveredValue240;
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprlc recoveredValue278 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                       int recoveredValue279 = recoveredValue225.length;
                                       ((com.spire.presentation.packages.sprlc)(recoveredValue278)).spr_u2449_((byte[])(recoveredValue225), (int)(0), (int)(recoveredValue279));
                                       com.spire.presentation.packages.sprlc recoveredValue280 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                       int recoveredValue281 = recoveredValue233 + (1);
                                       int recoveredValue282 = ((com.spire.presentation.packages.sprlc)(recoveredValue280)).spr_u257E_((byte[])(recoveredValue225), (int)(0));
                                       int recoveredValue283 = (int)(recoveredValue281);
                                       int recoveredValue284 = (int)(recoveredValue281);
                                       recoveredValue233 = recoveredValue283;
                                       recoveredValue234 = recoveredValue284;
                                       continue looprecoveredValue235;
                                    }
                                 }
                              }
                           }
                        } else {
                           byte[] recoveredValue285 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u203C_;
                           byte[] recoveredValue286 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u203C_;
                           int recoveredValue287 = recoveredValue286.length;
                           int recoveredValue288 = (recoveredValue198 % recoveredValue287);
                           byte recoveredValue289 = recoveredValue285[recoveredValue288];
                           int recoveredValue290 = recoveredValue198 + (1);
                           recoveredValue196[recoveredValue198] = recoveredValue289;
                           int recoveredValue291 = (int)(recoveredValue290);
                           int recoveredValue292 = (int)(recoveredValue290);
                           recoveredValue198 = recoveredValue291;
                           recoveredValue199 = recoveredValue292;
                           continue looprecoveredValue200;
                        }
                     }
                  }
               }
            } else {
               byte[] recoveredValue293 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u201D_;
               int recoveredValue294 = recoveredValue293.length;
               if (recoveredValue294 == 0) {
                  byte[] recoveredValue295 = new byte[0];
                  byte[] recoveredValue296 = recoveredValue295;
                  byte[] recoveredValue297 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u203C_;
                  if (recoveredValue297 == null) {
                     byte[] recoveredValue298 = new byte[0];
                     byte[] recoveredValue299 = recoveredValue298;
                     int recoveredValue300 = recoveredValue296.length;
                     int recoveredValue301 = recoveredValue299.length;
                     int recoveredValue302 = (recoveredValue300 + recoveredValue301);
                     byte[] recoveredValue303 = new byte[recoveredValue302];
                     byte[] recoveredValue304 = recoveredValue303;
                     int recoveredValue305 = recoveredValue296.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue296), (int)(0), (java.lang.Object)(recoveredValue304), (int)(0), (int)(recoveredValue305));
                     int recoveredValue306 = recoveredValue296.length;
                     int recoveredValue307 = recoveredValue299.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue299), (int)(0), (java.lang.Object)(recoveredValue304), (int)(recoveredValue306), (int)(recoveredValue307));
                     int recoveredValue308 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                     byte[] recoveredValue309 = new byte[recoveredValue308];
                     byte[] recoveredValue310 = recoveredValue309;
                     int recoveredValue311 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                     int recoveredValue312 = (arg1 + recoveredValue311);
                     int recoveredValue313 = (recoveredValue312 - 1);
                     int recoveredValue314 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                     int recoveredValue315 = (recoveredValue313 / recoveredValue314);
                     int recoveredValue316 = recoveredValue315;
                     int recoveredValue317 = 1;
                     int recoveredValue318 = (int)(recoveredValue317);
                     int recoveredValue319 = (int)(1);
                     looprecoveredValue320: while (true) {
                        if (recoveredValue319 > recoveredValue316) {
                           return (byte[])(recoveredValue4);
                        } else {
                           int recoveredValue321 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                           byte[] recoveredValue322 = new byte[recoveredValue321];
                           byte[] recoveredValue323 = recoveredValue322;
                           com.spire.presentation.packages.sprlc recoveredValue324 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                           int recoveredValue325 = recoveredValue2.length;
                           ((com.spire.presentation.packages.sprlc)(recoveredValue324)).spr_u2449_((byte[])(recoveredValue2), (int)(0), (int)(recoveredValue325));
                           com.spire.presentation.packages.sprlc recoveredValue326 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                           int recoveredValue327 = recoveredValue304.length;
                           ((com.spire.presentation.packages.sprlc)(recoveredValue326)).spr_u2449_((byte[])(recoveredValue304), (int)(0), (int)(recoveredValue327));
                           com.spire.presentation.packages.sprlc recoveredValue328 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                           int recoveredValue329 = ((com.spire.presentation.packages.sprlc)(recoveredValue328)).spr_u257E_((byte[])(recoveredValue323), (int)(0));
                           int recoveredValue330 = 1;
                           int recoveredValue331 = (int)(recoveredValue330);
                           int recoveredValue332 = (int)(recoveredValue330);
                           looprecoveredValue333: while (true) {
                              int recoveredValue334 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u2031_;
                              if (recoveredValue332 == recoveredValue334) {
                                 int recoveredValue335 = 0;
                                 int recoveredValue336 = (int)(recoveredValue335);
                                 int recoveredValue337 = (int)(0);
                                 looprecoveredValue338: while (true) {
                                    int recoveredValue339 = recoveredValue310.length;
                                    if (recoveredValue337 == recoveredValue339) {
                                       int recoveredValue340 = 0;
                                       int recoveredValue341 = (int)(recoveredValue340);
                                       int recoveredValue342 = (int)(0);
                                       looprecoveredValue343: while (true) {
                                          int recoveredValue344 = recoveredValue304.length;
                                          int recoveredValue345 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                          int recoveredValue346 = (recoveredValue344 / recoveredValue345);
                                          if (recoveredValue342 == recoveredValue346) {
                                             joinrecoveredValue347: {
                                       if (recoveredValue318 != recoveredValue316) {
                                                int recoveredValue348 = (recoveredValue318 - 1);
                                                int recoveredValue349 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                int recoveredValue350 = (recoveredValue348 * recoveredValue349);
                                                int recoveredValue351 = recoveredValue323.length;
                                                java.lang.System.arraycopy((java.lang.Object)(recoveredValue323), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue350), (int)(recoveredValue351));
                                                
                                                break joinrecoveredValue347;
                                             } else {
                                                int recoveredValue353 = (recoveredValue318 - 1);
                                                int recoveredValue354 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                int recoveredValue355 = (recoveredValue353 * recoveredValue354);
                                                int recoveredValue356 = recoveredValue4.length;
                                                int recoveredValue357 = (recoveredValue318 - 1);
                                                int recoveredValue358 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                int recoveredValue359 = (recoveredValue357 * recoveredValue358);
                                                int recoveredValue360 = (recoveredValue356 - recoveredValue359);
                                                java.lang.System.arraycopy((java.lang.Object)(recoveredValue323), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue355), (int)(recoveredValue360));
                                                
                                                break joinrecoveredValue347;
                                             }
                                             }
                                             int recoveredValue362 = recoveredValue318 + (1);
                                             int recoveredValue363 = (int)(recoveredValue362);
                                             int recoveredValue364 = (int)(recoveredValue362);
                                             recoveredValue318 = recoveredValue363;
                                             recoveredValue319 = recoveredValue364;
                                             continue looprecoveredValue320;
                                          } else {
                                             int recoveredValue365 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                             int recoveredValue366 = recoveredValue341 + (1);
                                             int recoveredValue367 = (recoveredValue341 * recoveredValue365);
                                             this.spr_u253B__u2030_((byte[])(recoveredValue304), (int)(recoveredValue367), (byte[])(recoveredValue310));
                                             int recoveredValue368 = (int)(recoveredValue366);
                                             int recoveredValue369 = (int)(recoveredValue366);
                                             recoveredValue341 = recoveredValue368;
                                             recoveredValue342 = recoveredValue369;
                                             continue looprecoveredValue343;
                                          }
                                       }
                                    } else {
                                       int recoveredValue370 = recoveredValue323.length;
                                       int recoveredValue371 = (recoveredValue336 % recoveredValue370);
                                       byte recoveredValue372 = recoveredValue323[recoveredValue371];
                                       int recoveredValue373 = recoveredValue336 + (1);
                                       recoveredValue310[recoveredValue318] = recoveredValue372;
                                       int recoveredValue374 = (int)(recoveredValue373);
                                       int recoveredValue375 = (int)(recoveredValue373);
                                       recoveredValue336 = recoveredValue374;
                                       recoveredValue337 = recoveredValue375;
                                       continue looprecoveredValue338;
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprlc recoveredValue376 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                 int recoveredValue377 = recoveredValue323.length;
                                 ((com.spire.presentation.packages.sprlc)(recoveredValue376)).spr_u2449_((byte[])(recoveredValue323), (int)(0), (int)(recoveredValue377));
                                 com.spire.presentation.packages.sprlc recoveredValue378 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                 int recoveredValue379 = recoveredValue331 + (1);
                                 int recoveredValue380 = ((com.spire.presentation.packages.sprlc)(recoveredValue378)).spr_u257E_((byte[])(recoveredValue323), (int)(0));
                                 int recoveredValue381 = (int)(recoveredValue379);
                                 int recoveredValue382 = (int)(recoveredValue379);
                                 recoveredValue331 = recoveredValue381;
                                 recoveredValue332 = recoveredValue382;
                                 continue looprecoveredValue333;
                              }
                           }
                        }
                     }
                  } else {
                     byte[] recoveredValue383 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u203C_;
                     int recoveredValue384 = recoveredValue383.length;
                     if (recoveredValue384 == 0) {
                        byte[] recoveredValue385 = new byte[0];
                        byte[] recoveredValue386 = recoveredValue385;
                        int recoveredValue387 = recoveredValue296.length;
                        int recoveredValue388 = recoveredValue386.length;
                        int recoveredValue389 = (recoveredValue387 + recoveredValue388);
                        byte[] recoveredValue390 = new byte[recoveredValue389];
                        byte[] recoveredValue391 = recoveredValue390;
                        int recoveredValue392 = recoveredValue296.length;
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue296), (int)(0), (java.lang.Object)(recoveredValue391), (int)(0), (int)(recoveredValue392));
                        int recoveredValue393 = recoveredValue296.length;
                        int recoveredValue394 = recoveredValue386.length;
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue386), (int)(0), (java.lang.Object)(recoveredValue391), (int)(recoveredValue393), (int)(recoveredValue394));
                        int recoveredValue395 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                        byte[] recoveredValue396 = new byte[recoveredValue395];
                        byte[] recoveredValue397 = recoveredValue396;
                        int recoveredValue398 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                        int recoveredValue399 = (arg1 + recoveredValue398);
                        int recoveredValue400 = (recoveredValue399 - 1);
                        int recoveredValue401 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                        int recoveredValue402 = (recoveredValue400 / recoveredValue401);
                        int recoveredValue403 = recoveredValue402;
                        int recoveredValue404 = 1;
                        int recoveredValue405 = (int)(recoveredValue404);
                        int recoveredValue406 = (int)(1);
                        looprecoveredValue407: while (true) {
                           if (recoveredValue406 > recoveredValue403) {
                              return (byte[])(recoveredValue4);
                           } else {
                              int recoveredValue408 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                              byte[] recoveredValue409 = new byte[recoveredValue408];
                              byte[] recoveredValue410 = recoveredValue409;
                              com.spire.presentation.packages.sprlc recoveredValue411 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                              int recoveredValue412 = recoveredValue2.length;
                              ((com.spire.presentation.packages.sprlc)(recoveredValue411)).spr_u2449_((byte[])(recoveredValue2), (int)(0), (int)(recoveredValue412));
                              com.spire.presentation.packages.sprlc recoveredValue413 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                              int recoveredValue414 = recoveredValue391.length;
                              ((com.spire.presentation.packages.sprlc)(recoveredValue413)).spr_u2449_((byte[])(recoveredValue391), (int)(0), (int)(recoveredValue414));
                              com.spire.presentation.packages.sprlc recoveredValue415 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                              int recoveredValue416 = ((com.spire.presentation.packages.sprlc)(recoveredValue415)).spr_u257E_((byte[])(recoveredValue410), (int)(0));
                              int recoveredValue417 = 1;
                              int recoveredValue418 = (int)(recoveredValue417);
                              int recoveredValue419 = (int)(recoveredValue417);
                              looprecoveredValue420: while (true) {
                                 int recoveredValue421 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u2031_;
                                 if (recoveredValue419 == recoveredValue421) {
                                    int recoveredValue422 = 0;
                                    int recoveredValue423 = (int)(recoveredValue422);
                                    int recoveredValue424 = (int)(0);
                                    looprecoveredValue425: while (true) {
                                       int recoveredValue426 = recoveredValue397.length;
                                       if (recoveredValue424 == recoveredValue426) {
                                          int recoveredValue427 = 0;
                                          int recoveredValue428 = (int)(recoveredValue427);
                                          int recoveredValue429 = (int)(0);
                                          looprecoveredValue430: while (true) {
                                             int recoveredValue431 = recoveredValue391.length;
                                             int recoveredValue432 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                             int recoveredValue433 = (recoveredValue431 / recoveredValue432);
                                             if (recoveredValue429 == recoveredValue433) {
                                                joinrecoveredValue434: {
                                          if (recoveredValue405 != recoveredValue403) {
                                                   int recoveredValue435 = (recoveredValue405 - 1);
                                                   int recoveredValue436 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                   int recoveredValue437 = (recoveredValue435 * recoveredValue436);
                                                   int recoveredValue438 = recoveredValue410.length;
                                                   java.lang.System.arraycopy((java.lang.Object)(recoveredValue410), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue437), (int)(recoveredValue438));
                                                   
                                                   break joinrecoveredValue434;
                                                } else {
                                                   int recoveredValue440 = (recoveredValue405 - 1);
                                                   int recoveredValue441 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                   int recoveredValue442 = (recoveredValue440 * recoveredValue441);
                                                   int recoveredValue443 = recoveredValue4.length;
                                                   int recoveredValue444 = (recoveredValue405 - 1);
                                                   int recoveredValue445 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                   int recoveredValue446 = (recoveredValue444 * recoveredValue445);
                                                   int recoveredValue447 = (recoveredValue443 - recoveredValue446);
                                                   java.lang.System.arraycopy((java.lang.Object)(recoveredValue410), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue442), (int)(recoveredValue447));
                                                   
                                                   break joinrecoveredValue434;
                                                }
                                                }
                                                int recoveredValue449 = recoveredValue405 + (1);
                                                int recoveredValue450 = (int)(recoveredValue449);
                                                int recoveredValue451 = (int)(recoveredValue449);
                                                recoveredValue405 = recoveredValue450;
                                                recoveredValue406 = recoveredValue451;
                                                continue looprecoveredValue407;
                                             } else {
                                                int recoveredValue452 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                                int recoveredValue453 = recoveredValue428 + (1);
                                                int recoveredValue454 = (recoveredValue428 * recoveredValue452);
                                                this.spr_u253B__u2030_((byte[])(recoveredValue391), (int)(recoveredValue454), (byte[])(recoveredValue397));
                                                int recoveredValue455 = (int)(recoveredValue453);
                                                int recoveredValue456 = (int)(recoveredValue453);
                                                recoveredValue428 = recoveredValue455;
                                                recoveredValue429 = recoveredValue456;
                                                continue looprecoveredValue430;
                                             }
                                          }
                                       } else {
                                          int recoveredValue457 = recoveredValue410.length;
                                          int recoveredValue458 = (recoveredValue423 % recoveredValue457);
                                          byte recoveredValue459 = recoveredValue410[recoveredValue458];
                                          int recoveredValue460 = recoveredValue423 + (1);
                                          recoveredValue397[recoveredValue405] = recoveredValue459;
                                          int recoveredValue461 = (int)(recoveredValue460);
                                          int recoveredValue462 = (int)(recoveredValue460);
                                          recoveredValue423 = recoveredValue461;
                                          recoveredValue424 = recoveredValue462;
                                          continue looprecoveredValue425;
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprlc recoveredValue463 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                    int recoveredValue464 = recoveredValue410.length;
                                    ((com.spire.presentation.packages.sprlc)(recoveredValue463)).spr_u2449_((byte[])(recoveredValue410), (int)(0), (int)(recoveredValue464));
                                    com.spire.presentation.packages.sprlc recoveredValue465 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                    int recoveredValue466 = recoveredValue418 + (1);
                                    int recoveredValue467 = ((com.spire.presentation.packages.sprlc)(recoveredValue465)).spr_u257E_((byte[])(recoveredValue410), (int)(0));
                                    int recoveredValue468 = (int)(recoveredValue466);
                                    int recoveredValue469 = (int)(recoveredValue466);
                                    recoveredValue418 = recoveredValue468;
                                    recoveredValue419 = recoveredValue469;
                                    continue looprecoveredValue420;
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue470 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                        byte[] recoveredValue471 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u203C_;
                        int recoveredValue472 = recoveredValue471.length;
                        int recoveredValue473 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                        int recoveredValue474 = (recoveredValue472 + recoveredValue473);
                        int recoveredValue475 = (recoveredValue474 - 1);
                        int recoveredValue476 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                        int recoveredValue477 = (recoveredValue475 / recoveredValue476);
                        int recoveredValue478 = (recoveredValue470 * recoveredValue477);
                        byte[] recoveredValue479 = new byte[recoveredValue478];
                        byte[] recoveredValue480 = recoveredValue479;
                        int recoveredValue481 = 0;
                        int recoveredValue482 = (int)(recoveredValue481);
                        int recoveredValue483 = (int)(0);
                        looprecoveredValue484: while (true) {
                           int recoveredValue485 = recoveredValue480.length;
                           if (recoveredValue483 == recoveredValue485) {
                              int recoveredValue486 = recoveredValue296.length;
                              int recoveredValue487 = recoveredValue480.length;
                              int recoveredValue488 = (recoveredValue486 + recoveredValue487);
                              byte[] recoveredValue489 = new byte[recoveredValue488];
                              byte[] recoveredValue490 = recoveredValue489;
                              int recoveredValue491 = recoveredValue296.length;
                              java.lang.System.arraycopy((java.lang.Object)(recoveredValue296), (int)(0), (java.lang.Object)(recoveredValue490), (int)(0), (int)(recoveredValue491));
                              int recoveredValue492 = recoveredValue296.length;
                              int recoveredValue493 = recoveredValue480.length;
                              java.lang.System.arraycopy((java.lang.Object)(recoveredValue480), (int)(0), (java.lang.Object)(recoveredValue490), (int)(recoveredValue492), (int)(recoveredValue493));
                              int recoveredValue494 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                              byte[] recoveredValue495 = new byte[recoveredValue494];
                              byte[] recoveredValue496 = recoveredValue495;
                              int recoveredValue497 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                              int recoveredValue498 = (arg1 + recoveredValue497);
                              int recoveredValue499 = (recoveredValue498 - 1);
                              int recoveredValue500 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                              int recoveredValue501 = (recoveredValue499 / recoveredValue500);
                              int recoveredValue502 = recoveredValue501;
                              int recoveredValue503 = 1;
                              int recoveredValue504 = (int)(recoveredValue503);
                              int recoveredValue505 = (int)(1);
                              looprecoveredValue506: while (true) {
                                 if (recoveredValue505 > recoveredValue502) {
                                    return (byte[])(recoveredValue4);
                                 } else {
                                    int recoveredValue507 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                    byte[] recoveredValue508 = new byte[recoveredValue507];
                                    byte[] recoveredValue509 = recoveredValue508;
                                    com.spire.presentation.packages.sprlc recoveredValue510 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                    int recoveredValue511 = recoveredValue2.length;
                                    ((com.spire.presentation.packages.sprlc)(recoveredValue510)).spr_u2449_((byte[])(recoveredValue2), (int)(0), (int)(recoveredValue511));
                                    com.spire.presentation.packages.sprlc recoveredValue512 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                    int recoveredValue513 = recoveredValue490.length;
                                    ((com.spire.presentation.packages.sprlc)(recoveredValue512)).spr_u2449_((byte[])(recoveredValue490), (int)(0), (int)(recoveredValue513));
                                    com.spire.presentation.packages.sprlc recoveredValue514 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                    int recoveredValue515 = ((com.spire.presentation.packages.sprlc)(recoveredValue514)).spr_u257E_((byte[])(recoveredValue509), (int)(0));
                                    int recoveredValue516 = 1;
                                    int recoveredValue517 = (int)(recoveredValue516);
                                    int recoveredValue518 = (int)(recoveredValue516);
                                    looprecoveredValue519: while (true) {
                                       int recoveredValue520 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u2031_;
                                       if (recoveredValue518 == recoveredValue520) {
                                          int recoveredValue521 = 0;
                                          int recoveredValue522 = (int)(recoveredValue521);
                                          int recoveredValue523 = (int)(0);
                                          looprecoveredValue524: while (true) {
                                             int recoveredValue525 = recoveredValue496.length;
                                             if (recoveredValue523 == recoveredValue525) {
                                                int recoveredValue526 = 0;
                                                int recoveredValue527 = (int)(recoveredValue526);
                                                int recoveredValue528 = (int)(0);
                                                looprecoveredValue529: while (true) {
                                                   int recoveredValue530 = recoveredValue490.length;
                                                   int recoveredValue531 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                                   int recoveredValue532 = (recoveredValue530 / recoveredValue531);
                                                   if (recoveredValue528 == recoveredValue532) {
                                                      joinrecoveredValue533: {
                                                if (recoveredValue504 != recoveredValue502) {
                                                         int recoveredValue534 = (recoveredValue504 - 1);
                                                         int recoveredValue535 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                         int recoveredValue536 = (recoveredValue534 * recoveredValue535);
                                                         int recoveredValue537 = recoveredValue509.length;
                                                         java.lang.System.arraycopy((java.lang.Object)(recoveredValue509), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue536), (int)(recoveredValue537));
                                                         
                                                         break joinrecoveredValue533;
                                                      } else {
                                                         int recoveredValue539 = (recoveredValue504 - 1);
                                                         int recoveredValue540 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                         int recoveredValue541 = (recoveredValue539 * recoveredValue540);
                                                         int recoveredValue542 = recoveredValue4.length;
                                                         int recoveredValue543 = (recoveredValue504 - 1);
                                                         int recoveredValue544 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                         int recoveredValue545 = (recoveredValue543 * recoveredValue544);
                                                         int recoveredValue546 = (recoveredValue542 - recoveredValue545);
                                                         java.lang.System.arraycopy((java.lang.Object)(recoveredValue509), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue541), (int)(recoveredValue546));
                                                         
                                                         break joinrecoveredValue533;
                                                      }
                                                      }
                                                      int recoveredValue548 = recoveredValue504 + (1);
                                                      int recoveredValue549 = (int)(recoveredValue548);
                                                      int recoveredValue550 = (int)(recoveredValue548);
                                                      recoveredValue504 = recoveredValue549;
                                                      recoveredValue505 = recoveredValue550;
                                                      continue looprecoveredValue506;
                                                   } else {
                                                      int recoveredValue551 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                                      int recoveredValue552 = recoveredValue527 + (1);
                                                      int recoveredValue553 = (recoveredValue527 * recoveredValue551);
                                                      this.spr_u253B__u2030_((byte[])(recoveredValue490), (int)(recoveredValue553), (byte[])(recoveredValue496));
                                                      int recoveredValue554 = (int)(recoveredValue552);
                                                      int recoveredValue555 = (int)(recoveredValue552);
                                                      recoveredValue527 = recoveredValue554;
                                                      recoveredValue528 = recoveredValue555;
                                                      continue looprecoveredValue529;
                                                   }
                                                }
                                             } else {
                                                int recoveredValue556 = recoveredValue509.length;
                                                int recoveredValue557 = (recoveredValue522 % recoveredValue556);
                                                byte recoveredValue558 = recoveredValue509[recoveredValue557];
                                                int recoveredValue559 = recoveredValue522 + (1);
                                                recoveredValue496[recoveredValue504] = recoveredValue558;
                                                int recoveredValue560 = (int)(recoveredValue559);
                                                int recoveredValue561 = (int)(recoveredValue559);
                                                recoveredValue522 = recoveredValue560;
                                                recoveredValue523 = recoveredValue561;
                                                continue looprecoveredValue524;
                                             }
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprlc recoveredValue562 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                          int recoveredValue563 = recoveredValue509.length;
                                          ((com.spire.presentation.packages.sprlc)(recoveredValue562)).spr_u2449_((byte[])(recoveredValue509), (int)(0), (int)(recoveredValue563));
                                          com.spire.presentation.packages.sprlc recoveredValue564 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                          int recoveredValue565 = recoveredValue517 + (1);
                                          int recoveredValue566 = ((com.spire.presentation.packages.sprlc)(recoveredValue564)).spr_u257E_((byte[])(recoveredValue509), (int)(0));
                                          int recoveredValue567 = (int)(recoveredValue565);
                                          int recoveredValue568 = (int)(recoveredValue565);
                                          recoveredValue517 = recoveredValue567;
                                          recoveredValue518 = recoveredValue568;
                                          continue looprecoveredValue519;
                                       }
                                    }
                                 }
                              }
                           } else {
                              byte[] recoveredValue569 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u203C_;
                              byte[] recoveredValue570 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u203C_;
                              int recoveredValue571 = recoveredValue570.length;
                              int recoveredValue572 = (recoveredValue482 % recoveredValue571);
                              byte recoveredValue573 = recoveredValue569[recoveredValue572];
                              int recoveredValue574 = recoveredValue482 + (1);
                              recoveredValue480[recoveredValue482] = recoveredValue573;
                              int recoveredValue575 = (int)(recoveredValue574);
                              int recoveredValue576 = (int)(recoveredValue574);
                              recoveredValue482 = recoveredValue575;
                              recoveredValue483 = recoveredValue576;
                              continue looprecoveredValue484;
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue577 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                  byte[] recoveredValue578 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u201D_;
                  int recoveredValue579 = recoveredValue578.length;
                  int recoveredValue580 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                  int recoveredValue581 = (recoveredValue579 + recoveredValue580);
                  int recoveredValue582 = (recoveredValue581 - 1);
                  int recoveredValue583 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                  int recoveredValue584 = (recoveredValue582 / recoveredValue583);
                  int recoveredValue585 = (recoveredValue577 * recoveredValue584);
                  byte[] recoveredValue586 = new byte[recoveredValue585];
                  byte[] recoveredValue587 = recoveredValue586;
                  int recoveredValue588 = 0;
                  int recoveredValue589 = (int)(recoveredValue588);
                  int recoveredValue590 = (int)(0);
                  looprecoveredValue591: while (true) {
                     int recoveredValue592 = recoveredValue587.length;
                     if (recoveredValue590 == recoveredValue592) {
                        byte[] recoveredValue593 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u203C_;
                        if (recoveredValue593 == null) {
                           byte[] recoveredValue594 = new byte[0];
                           byte[] recoveredValue595 = recoveredValue594;
                           int recoveredValue596 = recoveredValue587.length;
                           int recoveredValue597 = recoveredValue595.length;
                           int recoveredValue598 = (recoveredValue596 + recoveredValue597);
                           byte[] recoveredValue599 = new byte[recoveredValue598];
                           byte[] recoveredValue600 = recoveredValue599;
                           int recoveredValue601 = recoveredValue587.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue587), (int)(0), (java.lang.Object)(recoveredValue600), (int)(0), (int)(recoveredValue601));
                           int recoveredValue602 = recoveredValue587.length;
                           int recoveredValue603 = recoveredValue595.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue595), (int)(0), (java.lang.Object)(recoveredValue600), (int)(recoveredValue602), (int)(recoveredValue603));
                           int recoveredValue604 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                           byte[] recoveredValue605 = new byte[recoveredValue604];
                           byte[] recoveredValue606 = recoveredValue605;
                           int recoveredValue607 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                           int recoveredValue608 = (arg1 + recoveredValue607);
                           int recoveredValue609 = (recoveredValue608 - 1);
                           int recoveredValue610 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                           int recoveredValue611 = (recoveredValue609 / recoveredValue610);
                           int recoveredValue612 = recoveredValue611;
                           int recoveredValue613 = 1;
                           int recoveredValue614 = (int)(recoveredValue613);
                           int recoveredValue615 = (int)(1);
                           looprecoveredValue616: while (true) {
                              if (recoveredValue615 > recoveredValue612) {
                                 return (byte[])(recoveredValue4);
                              } else {
                                 int recoveredValue617 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                 byte[] recoveredValue618 = new byte[recoveredValue617];
                                 byte[] recoveredValue619 = recoveredValue618;
                                 com.spire.presentation.packages.sprlc recoveredValue620 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                 int recoveredValue621 = recoveredValue2.length;
                                 ((com.spire.presentation.packages.sprlc)(recoveredValue620)).spr_u2449_((byte[])(recoveredValue2), (int)(0), (int)(recoveredValue621));
                                 com.spire.presentation.packages.sprlc recoveredValue622 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                 int recoveredValue623 = recoveredValue600.length;
                                 ((com.spire.presentation.packages.sprlc)(recoveredValue622)).spr_u2449_((byte[])(recoveredValue600), (int)(0), (int)(recoveredValue623));
                                 com.spire.presentation.packages.sprlc recoveredValue624 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                 int recoveredValue625 = ((com.spire.presentation.packages.sprlc)(recoveredValue624)).spr_u257E_((byte[])(recoveredValue619), (int)(0));
                                 int recoveredValue626 = 1;
                                 int recoveredValue627 = (int)(recoveredValue626);
                                 int recoveredValue628 = (int)(recoveredValue626);
                                 looprecoveredValue629: while (true) {
                                    int recoveredValue630 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u2031_;
                                    if (recoveredValue628 == recoveredValue630) {
                                       int recoveredValue631 = 0;
                                       int recoveredValue632 = (int)(recoveredValue631);
                                       int recoveredValue633 = (int)(0);
                                       looprecoveredValue634: while (true) {
                                          int recoveredValue635 = recoveredValue606.length;
                                          if (recoveredValue633 == recoveredValue635) {
                                             int recoveredValue636 = 0;
                                             int recoveredValue637 = (int)(recoveredValue636);
                                             int recoveredValue638 = (int)(0);
                                             looprecoveredValue639: while (true) {
                                                int recoveredValue640 = recoveredValue600.length;
                                                int recoveredValue641 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                                int recoveredValue642 = (recoveredValue640 / recoveredValue641);
                                                if (recoveredValue638 == recoveredValue642) {
                                                   joinrecoveredValue643: {
                                             if (recoveredValue614 != recoveredValue612) {
                                                      int recoveredValue644 = (recoveredValue614 - 1);
                                                      int recoveredValue645 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                      int recoveredValue646 = (recoveredValue644 * recoveredValue645);
                                                      int recoveredValue647 = recoveredValue619.length;
                                                      java.lang.System.arraycopy((java.lang.Object)(recoveredValue619), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue646), (int)(recoveredValue647));
                                                      
                                                      break joinrecoveredValue643;
                                                   } else {
                                                      int recoveredValue649 = (recoveredValue614 - 1);
                                                      int recoveredValue650 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                      int recoveredValue651 = (recoveredValue649 * recoveredValue650);
                                                      int recoveredValue652 = recoveredValue4.length;
                                                      int recoveredValue653 = (recoveredValue614 - 1);
                                                      int recoveredValue654 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                      int recoveredValue655 = (recoveredValue653 * recoveredValue654);
                                                      int recoveredValue656 = (recoveredValue652 - recoveredValue655);
                                                      java.lang.System.arraycopy((java.lang.Object)(recoveredValue619), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue651), (int)(recoveredValue656));
                                                      
                                                      break joinrecoveredValue643;
                                                   }
                                                   }
                                                   int recoveredValue658 = recoveredValue614 + (1);
                                                   int recoveredValue659 = (int)(recoveredValue658);
                                                   int recoveredValue660 = (int)(recoveredValue658);
                                                   recoveredValue614 = recoveredValue659;
                                                   recoveredValue615 = recoveredValue660;
                                                   continue looprecoveredValue616;
                                                } else {
                                                   int recoveredValue661 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                                   int recoveredValue662 = recoveredValue637 + (1);
                                                   int recoveredValue663 = (recoveredValue637 * recoveredValue661);
                                                   this.spr_u253B__u2030_((byte[])(recoveredValue600), (int)(recoveredValue663), (byte[])(recoveredValue606));
                                                   int recoveredValue664 = (int)(recoveredValue662);
                                                   int recoveredValue665 = (int)(recoveredValue662);
                                                   recoveredValue637 = recoveredValue664;
                                                   recoveredValue638 = recoveredValue665;
                                                   continue looprecoveredValue639;
                                                }
                                             }
                                          } else {
                                             int recoveredValue666 = recoveredValue619.length;
                                             int recoveredValue667 = (recoveredValue632 % recoveredValue666);
                                             byte recoveredValue668 = recoveredValue619[recoveredValue667];
                                             int recoveredValue669 = recoveredValue632 + (1);
                                             recoveredValue606[recoveredValue614] = recoveredValue668;
                                             int recoveredValue670 = (int)(recoveredValue669);
                                             int recoveredValue671 = (int)(recoveredValue669);
                                             recoveredValue632 = recoveredValue670;
                                             recoveredValue633 = recoveredValue671;
                                             continue looprecoveredValue634;
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprlc recoveredValue672 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                       int recoveredValue673 = recoveredValue619.length;
                                       ((com.spire.presentation.packages.sprlc)(recoveredValue672)).spr_u2449_((byte[])(recoveredValue619), (int)(0), (int)(recoveredValue673));
                                       com.spire.presentation.packages.sprlc recoveredValue674 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                       int recoveredValue675 = recoveredValue627 + (1);
                                       int recoveredValue676 = ((com.spire.presentation.packages.sprlc)(recoveredValue674)).spr_u257E_((byte[])(recoveredValue619), (int)(0));
                                       int recoveredValue677 = (int)(recoveredValue675);
                                       int recoveredValue678 = (int)(recoveredValue675);
                                       recoveredValue627 = recoveredValue677;
                                       recoveredValue628 = recoveredValue678;
                                       continue looprecoveredValue629;
                                    }
                                 }
                              }
                           }
                        } else {
                           byte[] recoveredValue679 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u203C_;
                           int recoveredValue680 = recoveredValue679.length;
                           if (recoveredValue680 == 0) {
                              byte[] recoveredValue681 = new byte[0];
                              byte[] recoveredValue682 = recoveredValue681;
                              int recoveredValue683 = recoveredValue587.length;
                              int recoveredValue684 = recoveredValue682.length;
                              int recoveredValue685 = (recoveredValue683 + recoveredValue684);
                              byte[] recoveredValue686 = new byte[recoveredValue685];
                              byte[] recoveredValue687 = recoveredValue686;
                              int recoveredValue688 = recoveredValue587.length;
                              java.lang.System.arraycopy((java.lang.Object)(recoveredValue587), (int)(0), (java.lang.Object)(recoveredValue687), (int)(0), (int)(recoveredValue688));
                              int recoveredValue689 = recoveredValue587.length;
                              int recoveredValue690 = recoveredValue682.length;
                              java.lang.System.arraycopy((java.lang.Object)(recoveredValue682), (int)(0), (java.lang.Object)(recoveredValue687), (int)(recoveredValue689), (int)(recoveredValue690));
                              int recoveredValue691 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                              byte[] recoveredValue692 = new byte[recoveredValue691];
                              byte[] recoveredValue693 = recoveredValue692;
                              int recoveredValue694 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                              int recoveredValue695 = (arg1 + recoveredValue694);
                              int recoveredValue696 = (recoveredValue695 - 1);
                              int recoveredValue697 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                              int recoveredValue698 = (recoveredValue696 / recoveredValue697);
                              int recoveredValue699 = recoveredValue698;
                              int recoveredValue700 = 1;
                              int recoveredValue701 = (int)(recoveredValue700);
                              int recoveredValue702 = (int)(1);
                              looprecoveredValue703: while (true) {
                                 if (recoveredValue702 > recoveredValue699) {
                                    return (byte[])(recoveredValue4);
                                 } else {
                                    int recoveredValue704 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                    byte[] recoveredValue705 = new byte[recoveredValue704];
                                    byte[] recoveredValue706 = recoveredValue705;
                                    com.spire.presentation.packages.sprlc recoveredValue707 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                    int recoveredValue708 = recoveredValue2.length;
                                    ((com.spire.presentation.packages.sprlc)(recoveredValue707)).spr_u2449_((byte[])(recoveredValue2), (int)(0), (int)(recoveredValue708));
                                    com.spire.presentation.packages.sprlc recoveredValue709 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                    int recoveredValue710 = recoveredValue687.length;
                                    ((com.spire.presentation.packages.sprlc)(recoveredValue709)).spr_u2449_((byte[])(recoveredValue687), (int)(0), (int)(recoveredValue710));
                                    com.spire.presentation.packages.sprlc recoveredValue711 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                    int recoveredValue712 = ((com.spire.presentation.packages.sprlc)(recoveredValue711)).spr_u257E_((byte[])(recoveredValue706), (int)(0));
                                    int recoveredValue713 = 1;
                                    int recoveredValue714 = (int)(recoveredValue713);
                                    int recoveredValue715 = (int)(recoveredValue713);
                                    looprecoveredValue716: while (true) {
                                       int recoveredValue717 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u2031_;
                                       if (recoveredValue715 == recoveredValue717) {
                                          int recoveredValue718 = 0;
                                          int recoveredValue719 = (int)(recoveredValue718);
                                          int recoveredValue720 = (int)(0);
                                          looprecoveredValue721: while (true) {
                                             int recoveredValue722 = recoveredValue693.length;
                                             if (recoveredValue720 == recoveredValue722) {
                                                int recoveredValue723 = 0;
                                                int recoveredValue724 = (int)(recoveredValue723);
                                                int recoveredValue725 = (int)(0);
                                                looprecoveredValue726: while (true) {
                                                   int recoveredValue727 = recoveredValue687.length;
                                                   int recoveredValue728 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                                   int recoveredValue729 = (recoveredValue727 / recoveredValue728);
                                                   if (recoveredValue725 == recoveredValue729) {
                                                      joinrecoveredValue730: {
                                                if (recoveredValue701 != recoveredValue699) {
                                                         int recoveredValue731 = (recoveredValue701 - 1);
                                                         int recoveredValue732 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                         int recoveredValue733 = (recoveredValue731 * recoveredValue732);
                                                         int recoveredValue734 = recoveredValue706.length;
                                                         java.lang.System.arraycopy((java.lang.Object)(recoveredValue706), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue733), (int)(recoveredValue734));
                                                         
                                                         break joinrecoveredValue730;
                                                      } else {
                                                         int recoveredValue736 = (recoveredValue701 - 1);
                                                         int recoveredValue737 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                         int recoveredValue738 = (recoveredValue736 * recoveredValue737);
                                                         int recoveredValue739 = recoveredValue4.length;
                                                         int recoveredValue740 = (recoveredValue701 - 1);
                                                         int recoveredValue741 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                         int recoveredValue742 = (recoveredValue740 * recoveredValue741);
                                                         int recoveredValue743 = (recoveredValue739 - recoveredValue742);
                                                         java.lang.System.arraycopy((java.lang.Object)(recoveredValue706), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue738), (int)(recoveredValue743));
                                                         
                                                         break joinrecoveredValue730;
                                                      }
                                                      }
                                                      int recoveredValue745 = recoveredValue701 + (1);
                                                      int recoveredValue746 = (int)(recoveredValue745);
                                                      int recoveredValue747 = (int)(recoveredValue745);
                                                      recoveredValue701 = recoveredValue746;
                                                      recoveredValue702 = recoveredValue747;
                                                      continue looprecoveredValue703;
                                                   } else {
                                                      int recoveredValue748 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                                      int recoveredValue749 = recoveredValue724 + (1);
                                                      int recoveredValue750 = (recoveredValue724 * recoveredValue748);
                                                      this.spr_u253B__u2030_((byte[])(recoveredValue687), (int)(recoveredValue750), (byte[])(recoveredValue693));
                                                      int recoveredValue751 = (int)(recoveredValue749);
                                                      int recoveredValue752 = (int)(recoveredValue749);
                                                      recoveredValue724 = recoveredValue751;
                                                      recoveredValue725 = recoveredValue752;
                                                      continue looprecoveredValue726;
                                                   }
                                                }
                                             } else {
                                                int recoveredValue753 = recoveredValue706.length;
                                                int recoveredValue754 = (recoveredValue719 % recoveredValue753);
                                                byte recoveredValue755 = recoveredValue706[recoveredValue754];
                                                int recoveredValue756 = recoveredValue719 + (1);
                                                recoveredValue693[recoveredValue701] = recoveredValue755;
                                                int recoveredValue757 = (int)(recoveredValue756);
                                                int recoveredValue758 = (int)(recoveredValue756);
                                                recoveredValue719 = recoveredValue757;
                                                recoveredValue720 = recoveredValue758;
                                                continue looprecoveredValue721;
                                             }
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprlc recoveredValue759 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                          int recoveredValue760 = recoveredValue706.length;
                                          ((com.spire.presentation.packages.sprlc)(recoveredValue759)).spr_u2449_((byte[])(recoveredValue706), (int)(0), (int)(recoveredValue760));
                                          com.spire.presentation.packages.sprlc recoveredValue761 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                          int recoveredValue762 = recoveredValue714 + (1);
                                          int recoveredValue763 = ((com.spire.presentation.packages.sprlc)(recoveredValue761)).spr_u257E_((byte[])(recoveredValue706), (int)(0));
                                          int recoveredValue764 = (int)(recoveredValue762);
                                          int recoveredValue765 = (int)(recoveredValue762);
                                          recoveredValue714 = recoveredValue764;
                                          recoveredValue715 = recoveredValue765;
                                          continue looprecoveredValue716;
                                       }
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue766 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                              byte[] recoveredValue767 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u203C_;
                              int recoveredValue768 = recoveredValue767.length;
                              int recoveredValue769 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                              int recoveredValue770 = (recoveredValue768 + recoveredValue769);
                              int recoveredValue771 = (recoveredValue770 - 1);
                              int recoveredValue772 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                              int recoveredValue773 = (recoveredValue771 / recoveredValue772);
                              int recoveredValue774 = (recoveredValue766 * recoveredValue773);
                              byte[] recoveredValue775 = new byte[recoveredValue774];
                              byte[] recoveredValue776 = recoveredValue775;
                              int recoveredValue777 = 0;
                              int recoveredValue778 = (int)(recoveredValue777);
                              int recoveredValue779 = (int)(0);
                              looprecoveredValue780: while (true) {
                                 int recoveredValue781 = recoveredValue776.length;
                                 if (recoveredValue779 == recoveredValue781) {
                                    int recoveredValue782 = recoveredValue587.length;
                                    int recoveredValue783 = recoveredValue776.length;
                                    int recoveredValue784 = (recoveredValue782 + recoveredValue783);
                                    byte[] recoveredValue785 = new byte[recoveredValue784];
                                    byte[] recoveredValue786 = recoveredValue785;
                                    int recoveredValue787 = recoveredValue587.length;
                                    java.lang.System.arraycopy((java.lang.Object)(recoveredValue587), (int)(0), (java.lang.Object)(recoveredValue786), (int)(0), (int)(recoveredValue787));
                                    int recoveredValue788 = recoveredValue587.length;
                                    int recoveredValue789 = recoveredValue776.length;
                                    java.lang.System.arraycopy((java.lang.Object)(recoveredValue776), (int)(0), (java.lang.Object)(recoveredValue786), (int)(recoveredValue788), (int)(recoveredValue789));
                                    int recoveredValue790 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                    byte[] recoveredValue791 = new byte[recoveredValue790];
                                    byte[] recoveredValue792 = recoveredValue791;
                                    int recoveredValue793 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                    int recoveredValue794 = (arg1 + recoveredValue793);
                                    int recoveredValue795 = (recoveredValue794 - 1);
                                    int recoveredValue796 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                    int recoveredValue797 = (recoveredValue795 / recoveredValue796);
                                    int recoveredValue798 = recoveredValue797;
                                    int recoveredValue799 = 1;
                                    int recoveredValue800 = (int)(recoveredValue799);
                                    int recoveredValue801 = (int)(1);
                                    looprecoveredValue802: while (true) {
                                       if (recoveredValue801 > recoveredValue798) {
                                          return (byte[])(recoveredValue4);
                                       } else {
                                          int recoveredValue803 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                          byte[] recoveredValue804 = new byte[recoveredValue803];
                                          byte[] recoveredValue805 = recoveredValue804;
                                          com.spire.presentation.packages.sprlc recoveredValue806 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                          int recoveredValue807 = recoveredValue2.length;
                                          ((com.spire.presentation.packages.sprlc)(recoveredValue806)).spr_u2449_((byte[])(recoveredValue2), (int)(0), (int)(recoveredValue807));
                                          com.spire.presentation.packages.sprlc recoveredValue808 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                          int recoveredValue809 = recoveredValue786.length;
                                          ((com.spire.presentation.packages.sprlc)(recoveredValue808)).spr_u2449_((byte[])(recoveredValue786), (int)(0), (int)(recoveredValue809));
                                          com.spire.presentation.packages.sprlc recoveredValue810 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                          int recoveredValue811 = ((com.spire.presentation.packages.sprlc)(recoveredValue810)).spr_u257E_((byte[])(recoveredValue805), (int)(0));
                                          int recoveredValue812 = 1;
                                          int recoveredValue813 = (int)(recoveredValue812);
                                          int recoveredValue814 = (int)(recoveredValue812);
                                          looprecoveredValue815: while (true) {
                                             int recoveredValue816 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u2031_;
                                             if (recoveredValue814 == recoveredValue816) {
                                                int recoveredValue817 = 0;
                                                int recoveredValue818 = (int)(recoveredValue817);
                                                int recoveredValue819 = (int)(0);
                                                looprecoveredValue820: while (true) {
                                                   int recoveredValue821 = recoveredValue792.length;
                                                   if (recoveredValue819 == recoveredValue821) {
                                                      int recoveredValue822 = 0;
                                                      int recoveredValue823 = (int)(recoveredValue822);
                                                      int recoveredValue824 = (int)(0);
                                                      looprecoveredValue825: while (true) {
                                                         int recoveredValue826 = recoveredValue786.length;
                                                         int recoveredValue827 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                                         int recoveredValue828 = (recoveredValue826 / recoveredValue827);
                                                         if (recoveredValue824 == recoveredValue828) {
                                                            joinrecoveredValue829: {
                                                      if (recoveredValue800 != recoveredValue798) {
                                                               int recoveredValue830 = (recoveredValue800 - 1);
                                                               int recoveredValue831 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                               int recoveredValue832 = (recoveredValue830 * recoveredValue831);
                                                               int recoveredValue833 = recoveredValue805.length;
                                                               java.lang.System.arraycopy((java.lang.Object)(recoveredValue805), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue832), (int)(recoveredValue833));
                                                               
                                                               break joinrecoveredValue829;
                                                            } else {
                                                               int recoveredValue835 = (recoveredValue800 - 1);
                                                               int recoveredValue836 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                               int recoveredValue837 = (recoveredValue835 * recoveredValue836);
                                                               int recoveredValue838 = recoveredValue4.length;
                                                               int recoveredValue839 = (recoveredValue800 - 1);
                                                               int recoveredValue840 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201D_;
                                                               int recoveredValue841 = (recoveredValue839 * recoveredValue840);
                                                               int recoveredValue842 = (recoveredValue838 - recoveredValue841);
                                                               java.lang.System.arraycopy((java.lang.Object)(recoveredValue805), (int)(0), (java.lang.Object)(recoveredValue4), (int)(recoveredValue837), (int)(recoveredValue842));
                                                               
                                                               break joinrecoveredValue829;
                                                            }
                                                            }
                                                            int recoveredValue844 = recoveredValue800 + (1);
                                                            int recoveredValue845 = (int)(recoveredValue844);
                                                            int recoveredValue846 = (int)(recoveredValue844);
                                                            recoveredValue800 = recoveredValue845;
                                                            recoveredValue801 = recoveredValue846;
                                                            continue looprecoveredValue802;
                                                         } else {
                                                            int recoveredValue847 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u201C_;
                                                            int recoveredValue848 = recoveredValue823 + (1);
                                                            int recoveredValue849 = (recoveredValue823 * recoveredValue847);
                                                            this.spr_u253B__u2030_((byte[])(recoveredValue786), (int)(recoveredValue849), (byte[])(recoveredValue792));
                                                            int recoveredValue850 = (int)(recoveredValue848);
                                                            int recoveredValue851 = (int)(recoveredValue848);
                                                            recoveredValue823 = recoveredValue850;
                                                            recoveredValue824 = recoveredValue851;
                                                            continue looprecoveredValue825;
                                                         }
                                                      }
                                                   } else {
                                                      int recoveredValue852 = recoveredValue805.length;
                                                      int recoveredValue853 = (recoveredValue818 % recoveredValue852);
                                                      byte recoveredValue854 = recoveredValue805[recoveredValue853];
                                                      int recoveredValue855 = recoveredValue818 + (1);
                                                      recoveredValue792[recoveredValue800] = recoveredValue854;
                                                      int recoveredValue856 = (int)(recoveredValue855);
                                                      int recoveredValue857 = (int)(recoveredValue855);
                                                      recoveredValue818 = recoveredValue856;
                                                      recoveredValue819 = recoveredValue857;
                                                      continue looprecoveredValue820;
                                                   }
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprlc recoveredValue858 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                                int recoveredValue859 = recoveredValue805.length;
                                                ((com.spire.presentation.packages.sprlc)(recoveredValue858)).spr_u2449_((byte[])(recoveredValue805), (int)(0), (int)(recoveredValue859));
                                                com.spire.presentation.packages.sprlc recoveredValue860 = ((com.spire.presentation.packages.sprlnb)(this)).spr_u2026_;
                                                int recoveredValue861 = recoveredValue813 + (1);
                                                int recoveredValue862 = ((com.spire.presentation.packages.sprlc)(recoveredValue860)).spr_u257E_((byte[])(recoveredValue805), (int)(0));
                                                int recoveredValue863 = (int)(recoveredValue861);
                                                int recoveredValue864 = (int)(recoveredValue861);
                                                recoveredValue813 = recoveredValue863;
                                                recoveredValue814 = recoveredValue864;
                                                continue looprecoveredValue815;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    byte[] recoveredValue865 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u203C_;
                                    byte[] recoveredValue866 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u203C_;
                                    int recoveredValue867 = recoveredValue866.length;
                                    int recoveredValue868 = (recoveredValue778 % recoveredValue867);
                                    byte recoveredValue869 = recoveredValue865[recoveredValue868];
                                    int recoveredValue870 = recoveredValue778 + (1);
                                    recoveredValue776[recoveredValue778] = recoveredValue869;
                                    int recoveredValue871 = (int)(recoveredValue870);
                                    int recoveredValue872 = (int)(recoveredValue870);
                                    recoveredValue778 = recoveredValue871;
                                    recoveredValue779 = recoveredValue872;
                                    continue looprecoveredValue780;
                                 }
                              }
                           }
                        }
                     } else {
                        byte[] recoveredValue873 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u201D_;
                        byte[] recoveredValue874 = ((com.spire.presentation.packages.sprxsb)(this)).spr_u201D_;
                        int recoveredValue875 = recoveredValue874.length;
                        int recoveredValue876 = (recoveredValue589 % recoveredValue875);
                        byte recoveredValue877 = recoveredValue873[recoveredValue876];
                        int recoveredValue878 = recoveredValue589 + (1);
                        recoveredValue587[recoveredValue589] = recoveredValue877;
                        int recoveredValue879 = (int)(recoveredValue878);
                        int recoveredValue880 = (int)(recoveredValue878);
                        recoveredValue589 = recoveredValue879;
                        recoveredValue590 = recoveredValue880;
                        continue looprecoveredValue591;
                     }
                  }
               }
            }
         } else {
            byte recoveredValue881 = (byte)(arg0);
            int recoveredValue882 = recoveredValue6 + (1);
            recoveredValue2[recoveredValue6] = recoveredValue881;
            int recoveredValue883 = (int)(recoveredValue882);
            int recoveredValue884 = (int)(recoveredValue882);
            recoveredValue6 = recoveredValue883;
            recoveredValue7 = recoveredValue884;
            continue looprecoveredValue8;
         }
      }
   }

   private void spr_u253B__u2030_(byte[] arg0, int arg1, byte[] arg2) {
      int recoveredValue0 = arg2.length;
      int recoveredValue1 = (recoveredValue0 - 1);
      byte recoveredValue2 = arg2[recoveredValue1];
      int recoveredValue3 = (recoveredValue2 & 255);
      int recoveredValue4 = arg2.length;
      int recoveredValue5 = (arg1 + recoveredValue4);
      int recoveredValue6 = (recoveredValue5 - 1);
      byte recoveredValue7 = arg0[recoveredValue6];
      int recoveredValue8 = (recoveredValue7 & 255);
      int recoveredValue9 = (recoveredValue3 + recoveredValue8);
      int recoveredValue10 = (recoveredValue9 + 1);
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = arg2.length;
      int recoveredValue13 = (arg1 + recoveredValue12);
      int recoveredValue14 = (recoveredValue13 - 1);
      byte recoveredValue15 = (byte)(recoveredValue11);
      arg0[recoveredValue14] = recoveredValue15;
      int recoveredValue16 = (recoveredValue11 >>> 8);
      int recoveredValue17 = recoveredValue16;
      int recoveredValue18 = arg2.length;
      int recoveredValue19 = (recoveredValue18 - 2);
      int recoveredValue20 = recoveredValue19;
      int recoveredValue21 = (int)(recoveredValue17);
      int recoveredValue22 = (int)(recoveredValue20);
      int recoveredValue23 = (int)(recoveredValue19);
      looprecoveredValue24: while (true) {
         if (recoveredValue23 < 0) {
            return;
         } else {
            byte recoveredValue25 = arg2[recoveredValue22];
            int recoveredValue26 = (recoveredValue25 & 255);
            int recoveredValue27 = (arg1 + recoveredValue22);
            byte recoveredValue28 = arg0[recoveredValue27];
            int recoveredValue29 = (recoveredValue28 & 255);
            int recoveredValue30 = (recoveredValue26 + recoveredValue29);
            int recoveredValue31 = (recoveredValue21 + recoveredValue30);
            int recoveredValue32 = recoveredValue31;
            int recoveredValue33 = (arg1 + recoveredValue22);
            byte recoveredValue34 = (byte)(recoveredValue32);
            arg0[recoveredValue33] = recoveredValue34;
            int recoveredValue35 = recoveredValue22 + (-1);
            int recoveredValue36 = (recoveredValue32 >>> 8);
            int recoveredValue37 = recoveredValue36;
            int recoveredValue38 = (int)(recoveredValue37);
            int recoveredValue39 = (int)(recoveredValue35);
            int recoveredValue40 = (int)(recoveredValue35);
            recoveredValue21 = recoveredValue38;
            recoveredValue22 = recoveredValue39;
            recoveredValue23 = recoveredValue40;
            continue looprecoveredValue24;
         }
      }
   }
}
