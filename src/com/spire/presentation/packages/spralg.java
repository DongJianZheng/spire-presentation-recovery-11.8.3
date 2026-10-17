package com.spire.presentation.packages;

import java.io.IOException;

public class spralg implements sprng {
   private final Object spr_u2026_;
   private static final sprlem[] spr_u203C_;
   private final sprgh spr_u201D_;
   private static final byte[] spr_u2031_;

   public spralg(Object object) {
      this.spr_u2026_ = object;
      this.spr_u201D_ = null;
   }

   static {
      sprlem[] asprlem = new sprlem[2];
      boolean flag = true;
      asprlem[0] = sprbr.spr_u2339_;
      asprlem[1] = sprgt.spr_u00AE_;
      spr_u203C_ = asprlem;
      byte[] abyte = new byte[16];
      flag = true;
      abyte[0] = 48;
      abyte[1] = 49;
      abyte[2] = 50;
      abyte[3] = 51;
      abyte[4] = 52;
      abyte[5] = 53;
      abyte[6] = 54;
      abyte[7] = 55;
      abyte[8] = 56;
      abyte[9] = 57;
      abyte[10] = 65;
      abyte[11] = 66;
      abyte[12] = 67;
      abyte[13] = 68;
      abyte[14] = 69;
      abyte[15] = 70;
      spr_u2031_ = abyte;
   }

   @Override
   public com.spire.presentation.packages.sprcle spr_u2023_() throws com.spire.presentation.packages.sprboe {
      try {
         java.lang.Object recoveredValue0 = ((com.spire.presentation.packages.spralg)(this)).spr_u2026_;
         com.spire.presentation.packages.sprcle recoveredValue1 = this.spr_u2523__u2042_((java.lang.Object)(recoveredValue0));
         return (com.spire.presentation.packages.sprcle)(recoveredValue1);
      } catch (java.io.IOException recoveredValue2) {
         com.spire.presentation.packages.sprboe recoveredValue12 = new com.spire.presentation.packages.sprboe((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(("o\u000bi\nn\fd\u0002*\u0000r\u0006o\u0015~\fe\u000b0E"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue2)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue2));
         throw recoveredValue12;
      }
   }

   public spralg(Object object, sprgh sprgh) {
      this.spr_u2026_ = object;
      this.spr_u201D_ = sprgh;
   }

   private com.spire.presentation.packages.sprcle spr_u2523__u2042_(java.lang.Object arg0) throws java.io.IOException {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprcle);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprcle recoveredValue1 = (com.spire.presentation.packages.sprcle)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprcle)(recoveredValue1);
      }
      boolean recoveredValue2 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprng);
      if (!((recoveredValue2 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprng recoveredValue3 = (com.spire.presentation.packages.sprng)((java.lang.Object)(arg0));
         com.spire.presentation.packages.sprcle recoveredValue4 = ((com.spire.presentation.packages.sprng)(recoveredValue3)).spr_u2023_();
         return (com.spire.presentation.packages.sprcle)(recoveredValue4);
      }
      boolean recoveredValue5 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprtpl);
      if ((recoveredValue5 ? 1 : 0) == 0) {
         boolean recoveredValue6 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprpxl);
         if ((recoveredValue6 ? 1 : 0) == 0) {
            boolean recoveredValue7 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprzmg);
            if ((recoveredValue7 ? 1 : 0) == 0) {
               boolean recoveredValue8 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprcom);
               if ((recoveredValue8 ? 1 : 0) == 0) {
                  boolean recoveredValue9 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprvhm);
                  if ((recoveredValue9 ? 1 : 0) == 0) {
                     boolean recoveredValue10 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprypl);
                     if ((recoveredValue10 ? 1 : 0) == 0) {
                        boolean recoveredValue11 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprmqg);
                        if ((recoveredValue11 ? 1 : 0) == 0) {
                           boolean recoveredValue12 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprakg);
                           if ((recoveredValue12 ? 1 : 0) == 0) {
                              boolean recoveredValue13 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprlvm);
                              if ((recoveredValue13 ? 1 : 0) == 0) {
                                 com.spire.presentation.packages.sprboe recoveredValue17 = new com.spire.presentation.packages.sprboe((java.lang.String)((com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(("\u0010d\u000ed\n}\u000b*\nh\u000fo\u0006~Ez\u0004y\u0016o\u0001*H*\u0006k\u000b-\u0011*\u0000d\u0006e\u0001oK"))))));
                                 throw recoveredValue17;
                              } else {
                                 java.lang.String recoveredValue18 = "PKCS7";
                                 java.lang.String recoveredValue19 = recoveredValue18;
                                 com.spire.presentation.packages.sprlvm recoveredValue20 = (com.spire.presentation.packages.sprlvm)((java.lang.Object)(arg0));
                                 byte[] recoveredValue21 = ((com.spire.presentation.packages.sprlvm)(recoveredValue20)).spr_u2018_();
                                 byte[] recoveredValue22 = recoveredValue21;
                                 com.spire.presentation.packages.sprgh recoveredValue23 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                                 if (!(recoveredValue23 == null)) {
                                    com.spire.presentation.packages.sprgh recoveredValue24 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                                    java.lang.String recoveredValue25 = ((com.spire.presentation.packages.sprgh)(recoveredValue24)).spr_u250F_();
                                    java.lang.String recoveredValue26 = com.spire.presentation.packages.sprkoe.spr_u2543__u201D_((java.lang.String)(recoveredValue25));
                                    java.lang.String recoveredValue27 = recoveredValue26;
                                    java.lang.String recoveredValue28 = "\u0019h\u000eh\u0019h";
                                    java.lang.String recoveredValue29 = com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(recoveredValue28));
                                    boolean recoveredValue30 = ((java.lang.String)(recoveredValue26)).equals((java.lang.Object)(recoveredValue29));
                                    java.lang.String recoveredValue37;
                                    joinrecoveredValue31: {
                              if ((recoveredValue30 ? 1 : 0) == 0) {
                                       recoveredValue37 = (java.lang.String)(recoveredValue27);
                                       break joinrecoveredValue31;
                                    } else {
                                       java.lang.String recoveredValue33 = "N YHO!OV'&H&";
                                       java.lang.String recoveredValue34 = com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(recoveredValue33));
                                       java.lang.String recoveredValue35 = recoveredValue34;
                                       recoveredValue37 = (java.lang.String)(recoveredValue35);
                                       break joinrecoveredValue31;
                                    }
                                    }
                                    com.spire.presentation.packages.sprgh recoveredValue38 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                                    byte[] recoveredValue39 = ((com.spire.presentation.packages.sprgh)(recoveredValue38)).spr_u252A_();
                                    byte[] recoveredValue40 = recoveredValue39;
                                    com.spire.presentation.packages.sprgh recoveredValue41 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                                    byte[] recoveredValue42 = ((com.spire.presentation.packages.sprgh)(recoveredValue41)).spr_u2520_((byte[])(recoveredValue22));
                                    byte[] recoveredValue43 = recoveredValue42;
                                    java.util.ArrayList recoveredValue45 = new java.util.ArrayList((int)(2));
                                    java.util.ArrayList recoveredValue46 = recoveredValue45;
                                    com.spire.presentation.packages.sprqme recoveredValue52 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("}/B>\u0000\tT-H"))))), (java.lang.String)((com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(("Q& D&X<Z1O!"))))));
                                    boolean recoveredValue53 = ((java.util.List)(recoveredValue45)).add((java.lang.Object)(recoveredValue52));
                                    com.spire.presentation.packages.sprqme recoveredValue65 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("\u0019h\u0016\u0000\u0014C;B"))))), (java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue37))))).append((java.lang.String)((",")))))).append((java.lang.String)((this.spr_u2522__u203B_((byte[])(recoveredValue40)))))))).toString())));
                                    boolean recoveredValue66 = ((java.util.List)(recoveredValue46)).add((java.lang.Object)(recoveredValue65));
                                    com.spire.presentation.packages.sprcle recoveredValue68 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue19), (java.util.List)(recoveredValue46), (byte[])(recoveredValue43));
                                    return (com.spire.presentation.packages.sprcle)(recoveredValue68);
                                 }
                                 com.spire.presentation.packages.sprcle recoveredValue70 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue19), (byte[])(recoveredValue22));
                                 return (com.spire.presentation.packages.sprcle)(recoveredValue70);
                              }
                           } else {
                              java.lang.String recoveredValue71 = "ENCRYPTED PRIVATE KEY";
                              java.lang.String recoveredValue72 = recoveredValue71;
                              com.spire.presentation.packages.sprakg recoveredValue73 = (com.spire.presentation.packages.sprakg)((java.lang.Object)(arg0));
                              byte[] recoveredValue74 = ((com.spire.presentation.packages.sprakg)(recoveredValue73)).spr_u2018_();
                              byte[] recoveredValue75 = recoveredValue74;
                              com.spire.presentation.packages.sprgh recoveredValue76 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                              if (!(recoveredValue76 == null)) {
                                 com.spire.presentation.packages.sprgh recoveredValue77 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                                 java.lang.String recoveredValue78 = ((com.spire.presentation.packages.sprgh)(recoveredValue77)).spr_u250F_();
                                 java.lang.String recoveredValue79 = com.spire.presentation.packages.sprkoe.spr_u2543__u201D_((java.lang.String)(recoveredValue78));
                                 java.lang.String recoveredValue80 = recoveredValue79;
                                 java.lang.String recoveredValue81 = "\u0019h\u000eh\u0019h";
                                 java.lang.String recoveredValue82 = com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(recoveredValue81));
                                 boolean recoveredValue83 = ((java.lang.String)(recoveredValue79)).equals((java.lang.Object)(recoveredValue82));
                                 java.lang.String recoveredValue90;
                                 joinrecoveredValue84: {
                           if ((recoveredValue83 ? 1 : 0) == 0) {
                                    recoveredValue90 = (java.lang.String)(recoveredValue80);
                                    break joinrecoveredValue84;
                                 } else {
                                    java.lang.String recoveredValue86 = "N YHO!OV'&H&";
                                    java.lang.String recoveredValue87 = com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(recoveredValue86));
                                    java.lang.String recoveredValue88 = recoveredValue87;
                                    recoveredValue90 = (java.lang.String)(recoveredValue88);
                                    break joinrecoveredValue84;
                                 }
                                 }
                                 com.spire.presentation.packages.sprgh recoveredValue91 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                                 byte[] recoveredValue92 = ((com.spire.presentation.packages.sprgh)(recoveredValue91)).spr_u252A_();
                                 byte[] recoveredValue93 = recoveredValue92;
                                 com.spire.presentation.packages.sprgh recoveredValue94 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                                 byte[] recoveredValue95 = ((com.spire.presentation.packages.sprgh)(recoveredValue94)).spr_u2520_((byte[])(recoveredValue75));
                                 byte[] recoveredValue96 = recoveredValue95;
                                 java.util.ArrayList recoveredValue98 = new java.util.ArrayList((int)(2));
                                 java.util.ArrayList recoveredValue99 = recoveredValue98;
                                 com.spire.presentation.packages.sprqme recoveredValue105 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("}/B>\u0000\tT-H"))))), (java.lang.String)((com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(("Q& D&X<Z1O!"))))));
                                 boolean recoveredValue106 = ((java.util.List)(recoveredValue98)).add((java.lang.Object)(recoveredValue105));
                                 com.spire.presentation.packages.sprqme recoveredValue118 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("\u0019h\u0016\u0000\u0014C;B"))))), (java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue90))))).append((java.lang.String)((",")))))).append((java.lang.String)((this.spr_u2522__u203B_((byte[])(recoveredValue93)))))))).toString())));
                                 boolean recoveredValue119 = ((java.util.List)(recoveredValue99)).add((java.lang.Object)(recoveredValue118));
                                 com.spire.presentation.packages.sprcle recoveredValue121 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue72), (java.util.List)(recoveredValue99), (byte[])(recoveredValue96));
                                 return (com.spire.presentation.packages.sprcle)(recoveredValue121);
                              }
                              com.spire.presentation.packages.sprcle recoveredValue123 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue72), (byte[])(recoveredValue75));
                              return (com.spire.presentation.packages.sprcle)(recoveredValue123);
                           }
                        } else {
                           java.lang.String recoveredValue124 = "CERTIFICATE REQUEST";
                           java.lang.String recoveredValue125 = recoveredValue124;
                           com.spire.presentation.packages.sprmqg recoveredValue126 = (com.spire.presentation.packages.sprmqg)((java.lang.Object)(arg0));
                           byte[] recoveredValue127 = ((com.spire.presentation.packages.sprmqg)(recoveredValue126)).spr_u2018_();
                           byte[] recoveredValue128 = recoveredValue127;
                           com.spire.presentation.packages.sprgh recoveredValue129 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                           if (!(recoveredValue129 == null)) {
                              com.spire.presentation.packages.sprgh recoveredValue130 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                              java.lang.String recoveredValue131 = ((com.spire.presentation.packages.sprgh)(recoveredValue130)).spr_u250F_();
                              java.lang.String recoveredValue132 = com.spire.presentation.packages.sprkoe.spr_u2543__u201D_((java.lang.String)(recoveredValue131));
                              java.lang.String recoveredValue133 = recoveredValue132;
                              java.lang.String recoveredValue134 = "\u0019h\u000eh\u0019h";
                              java.lang.String recoveredValue135 = com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(recoveredValue134));
                              boolean recoveredValue136 = ((java.lang.String)(recoveredValue132)).equals((java.lang.Object)(recoveredValue135));
                              java.lang.String recoveredValue143;
                              joinrecoveredValue137: {
                        if ((recoveredValue136 ? 1 : 0) == 0) {
                                 recoveredValue143 = (java.lang.String)(recoveredValue133);
                                 break joinrecoveredValue137;
                              } else {
                                 java.lang.String recoveredValue139 = "N YHO!OV'&H&";
                                 java.lang.String recoveredValue140 = com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(recoveredValue139));
                                 java.lang.String recoveredValue141 = recoveredValue140;
                                 recoveredValue143 = (java.lang.String)(recoveredValue141);
                                 break joinrecoveredValue137;
                              }
                              }
                              com.spire.presentation.packages.sprgh recoveredValue144 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                              byte[] recoveredValue145 = ((com.spire.presentation.packages.sprgh)(recoveredValue144)).spr_u252A_();
                              byte[] recoveredValue146 = recoveredValue145;
                              com.spire.presentation.packages.sprgh recoveredValue147 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                              byte[] recoveredValue148 = ((com.spire.presentation.packages.sprgh)(recoveredValue147)).spr_u2520_((byte[])(recoveredValue128));
                              byte[] recoveredValue149 = recoveredValue148;
                              java.util.ArrayList recoveredValue151 = new java.util.ArrayList((int)(2));
                              java.util.ArrayList recoveredValue152 = recoveredValue151;
                              com.spire.presentation.packages.sprqme recoveredValue158 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("}/B>\u0000\tT-H"))))), (java.lang.String)((com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(("Q& D&X<Z1O!"))))));
                              boolean recoveredValue159 = ((java.util.List)(recoveredValue151)).add((java.lang.Object)(recoveredValue158));
                              com.spire.presentation.packages.sprqme recoveredValue171 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("\u0019h\u0016\u0000\u0014C;B"))))), (java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue143))))).append((java.lang.String)((",")))))).append((java.lang.String)((this.spr_u2522__u203B_((byte[])(recoveredValue146)))))))).toString())));
                              boolean recoveredValue172 = ((java.util.List)(recoveredValue152)).add((java.lang.Object)(recoveredValue171));
                              com.spire.presentation.packages.sprcle recoveredValue174 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue125), (java.util.List)(recoveredValue152), (byte[])(recoveredValue149));
                              return (com.spire.presentation.packages.sprcle)(recoveredValue174);
                           }
                           com.spire.presentation.packages.sprcle recoveredValue176 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue125), (byte[])(recoveredValue128));
                           return (com.spire.presentation.packages.sprcle)(recoveredValue176);
                        }
                     } else {
                        java.lang.String recoveredValue177 = "ATTRIBUTE CERTIFICATE";
                        java.lang.String recoveredValue178 = recoveredValue177;
                        com.spire.presentation.packages.sprypl recoveredValue179 = (com.spire.presentation.packages.sprypl)((java.lang.Object)(arg0));
                        byte[] recoveredValue180 = ((com.spire.presentation.packages.sprypl)(recoveredValue179)).spr_u2018_();
                        byte[] recoveredValue181 = recoveredValue180;
                        com.spire.presentation.packages.sprgh recoveredValue182 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                        if (!(recoveredValue182 == null)) {
                           com.spire.presentation.packages.sprgh recoveredValue183 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                           java.lang.String recoveredValue184 = ((com.spire.presentation.packages.sprgh)(recoveredValue183)).spr_u250F_();
                           java.lang.String recoveredValue185 = com.spire.presentation.packages.sprkoe.spr_u2543__u201D_((java.lang.String)(recoveredValue184));
                           java.lang.String recoveredValue186 = recoveredValue185;
                           java.lang.String recoveredValue187 = "\u0019h\u000eh\u0019h";
                           java.lang.String recoveredValue188 = com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(recoveredValue187));
                           boolean recoveredValue189 = ((java.lang.String)(recoveredValue185)).equals((java.lang.Object)(recoveredValue188));
                           java.lang.String recoveredValue196;
                           joinrecoveredValue190: {
                     if ((recoveredValue189 ? 1 : 0) == 0) {
                              recoveredValue196 = (java.lang.String)(recoveredValue186);
                              break joinrecoveredValue190;
                           } else {
                              java.lang.String recoveredValue192 = "N YHO!OV'&H&";
                              java.lang.String recoveredValue193 = com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(recoveredValue192));
                              java.lang.String recoveredValue194 = recoveredValue193;
                              recoveredValue196 = (java.lang.String)(recoveredValue194);
                              break joinrecoveredValue190;
                           }
                           }
                           com.spire.presentation.packages.sprgh recoveredValue197 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                           byte[] recoveredValue198 = ((com.spire.presentation.packages.sprgh)(recoveredValue197)).spr_u252A_();
                           byte[] recoveredValue199 = recoveredValue198;
                           com.spire.presentation.packages.sprgh recoveredValue200 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                           byte[] recoveredValue201 = ((com.spire.presentation.packages.sprgh)(recoveredValue200)).spr_u2520_((byte[])(recoveredValue181));
                           byte[] recoveredValue202 = recoveredValue201;
                           java.util.ArrayList recoveredValue204 = new java.util.ArrayList((int)(2));
                           java.util.ArrayList recoveredValue205 = recoveredValue204;
                           com.spire.presentation.packages.sprqme recoveredValue211 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("}/B>\u0000\tT-H"))))), (java.lang.String)((com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(("Q& D&X<Z1O!"))))));
                           boolean recoveredValue212 = ((java.util.List)(recoveredValue204)).add((java.lang.Object)(recoveredValue211));
                           com.spire.presentation.packages.sprqme recoveredValue224 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("\u0019h\u0016\u0000\u0014C;B"))))), (java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue196))))).append((java.lang.String)((",")))))).append((java.lang.String)((this.spr_u2522__u203B_((byte[])(recoveredValue199)))))))).toString())));
                           boolean recoveredValue225 = ((java.util.List)(recoveredValue205)).add((java.lang.Object)(recoveredValue224));
                           com.spire.presentation.packages.sprcle recoveredValue227 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue178), (java.util.List)(recoveredValue205), (byte[])(recoveredValue202));
                           return (com.spire.presentation.packages.sprcle)(recoveredValue227);
                        }
                        com.spire.presentation.packages.sprcle recoveredValue229 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue178), (byte[])(recoveredValue181));
                        return (com.spire.presentation.packages.sprcle)(recoveredValue229);
                     }
                  } else {
                     java.lang.String recoveredValue230 = "PUBLIC KEY";
                     java.lang.String recoveredValue231 = recoveredValue230;
                     com.spire.presentation.packages.sprvhm recoveredValue232 = (com.spire.presentation.packages.sprvhm)((java.lang.Object)(arg0));
                     byte[] recoveredValue233 = ((com.spire.presentation.packages.sprvhm)(recoveredValue232)).spr_u2018_();
                     byte[] recoveredValue234 = recoveredValue233;
                     com.spire.presentation.packages.sprgh recoveredValue235 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                     if (!(recoveredValue235 == null)) {
                        com.spire.presentation.packages.sprgh recoveredValue236 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                        java.lang.String recoveredValue237 = ((com.spire.presentation.packages.sprgh)(recoveredValue236)).spr_u250F_();
                        java.lang.String recoveredValue238 = com.spire.presentation.packages.sprkoe.spr_u2543__u201D_((java.lang.String)(recoveredValue237));
                        java.lang.String recoveredValue239 = recoveredValue238;
                        java.lang.String recoveredValue240 = "\u0019h\u000eh\u0019h";
                        java.lang.String recoveredValue241 = com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(recoveredValue240));
                        boolean recoveredValue242 = ((java.lang.String)(recoveredValue238)).equals((java.lang.Object)(recoveredValue241));
                        java.lang.String recoveredValue249;
                        joinrecoveredValue243: {
                  if ((recoveredValue242 ? 1 : 0) == 0) {
                           recoveredValue249 = (java.lang.String)(recoveredValue239);
                           break joinrecoveredValue243;
                        } else {
                           java.lang.String recoveredValue245 = "N YHO!OV'&H&";
                           java.lang.String recoveredValue246 = com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(recoveredValue245));
                           java.lang.String recoveredValue247 = recoveredValue246;
                           recoveredValue249 = (java.lang.String)(recoveredValue247);
                           break joinrecoveredValue243;
                        }
                        }
                        com.spire.presentation.packages.sprgh recoveredValue250 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                        byte[] recoveredValue251 = ((com.spire.presentation.packages.sprgh)(recoveredValue250)).spr_u252A_();
                        byte[] recoveredValue252 = recoveredValue251;
                        com.spire.presentation.packages.sprgh recoveredValue253 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                        byte[] recoveredValue254 = ((com.spire.presentation.packages.sprgh)(recoveredValue253)).spr_u2520_((byte[])(recoveredValue234));
                        byte[] recoveredValue255 = recoveredValue254;
                        java.util.ArrayList recoveredValue257 = new java.util.ArrayList((int)(2));
                        java.util.ArrayList recoveredValue258 = recoveredValue257;
                        com.spire.presentation.packages.sprqme recoveredValue264 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("}/B>\u0000\tT-H"))))), (java.lang.String)((com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(("Q& D&X<Z1O!"))))));
                        boolean recoveredValue265 = ((java.util.List)(recoveredValue257)).add((java.lang.Object)(recoveredValue264));
                        com.spire.presentation.packages.sprqme recoveredValue277 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("\u0019h\u0016\u0000\u0014C;B"))))), (java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue249))))).append((java.lang.String)((",")))))).append((java.lang.String)((this.spr_u2522__u203B_((byte[])(recoveredValue252)))))))).toString())));
                        boolean recoveredValue278 = ((java.util.List)(recoveredValue258)).add((java.lang.Object)(recoveredValue277));
                        com.spire.presentation.packages.sprcle recoveredValue280 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue231), (java.util.List)(recoveredValue258), (byte[])(recoveredValue255));
                        return (com.spire.presentation.packages.sprcle)(recoveredValue280);
                     }
                     com.spire.presentation.packages.sprcle recoveredValue282 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue231), (byte[])(recoveredValue234));
                     return (com.spire.presentation.packages.sprcle)(recoveredValue282);
                  }
               } else {
                  com.spire.presentation.packages.sprcom recoveredValue283 = (com.spire.presentation.packages.sprcom)((java.lang.Object)(arg0));
                  com.spire.presentation.packages.sprcom recoveredValue284 = recoveredValue283;
                  com.spire.presentation.packages.sprddm recoveredValue285 = ((com.spire.presentation.packages.sprcom)(recoveredValue283)).spr_u25D1__u21C7_();
                  com.spire.presentation.packages.sprlem recoveredValue286 = ((com.spire.presentation.packages.sprddm)(recoveredValue285)).spr_u250F_();
                  com.spire.presentation.packages.sprlem recoveredValue287 = recoveredValue286;
                  com.spire.presentation.packages.sprlem recoveredValue288 = com.spire.presentation.packages.sprdl.spr_u252A_;
                  boolean recoveredValue289 = ((com.spire.presentation.packages.sprlem)(recoveredValue286)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue288));
                  java.lang.String recoveredValue392;
                  byte[] recoveredValue393;
                  joinrecoveredValue290: {
            if ((recoveredValue289 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprlem[] recoveredValue291 = com.spire.presentation.packages.spralg.spr_u203C_;
                     com.spire.presentation.packages.sprlem recoveredValue292 = recoveredValue291[0];
                     boolean recoveredValue293 = ((com.spire.presentation.packages.sprlem)(recoveredValue287)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue292));
                     if ((recoveredValue293 ? 1 : 0) != 0) {
                        java.lang.String recoveredValue294 = "DSA PRIVATE KEY";
                        java.lang.String recoveredValue295 = recoveredValue294;
                        com.spire.presentation.packages.sprddm recoveredValue296 = ((com.spire.presentation.packages.sprcom)(recoveredValue284)).spr_u25D1__u21C7_();
                        com.spire.presentation.packages.sprco recoveredValue297 = ((com.spire.presentation.packages.sprddm)(recoveredValue296)).spr_u25D1_();
                        com.spire.presentation.packages.sprxem recoveredValue298 = com.spire.presentation.packages.sprxem.spr_u2531__u201C_((java.lang.Object)(recoveredValue297));
                        com.spire.presentation.packages.sprxem recoveredValue299 = recoveredValue298;
                        com.spire.presentation.packages.sprrvm recoveredValue301 = new com.spire.presentation.packages.sprrvm();
                        com.spire.presentation.packages.sprrvm recoveredValue302 = recoveredValue301;
                        com.spire.presentation.packages.sprktm recoveredValue304 = new com.spire.presentation.packages.sprktm((long)(0L));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue301)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue304));
                        com.spire.presentation.packages.sprktm recoveredValue307 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)((((com.spire.presentation.packages.sprxem)(recoveredValue299)).spr_u2523__u2046_())));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue302)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue307));
                        com.spire.presentation.packages.sprktm recoveredValue310 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)((((com.spire.presentation.packages.sprxem)(recoveredValue299)).spr_u322C__u20DD_())));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue301)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue310));
                        com.spire.presentation.packages.sprktm recoveredValue313 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)((((com.spire.presentation.packages.sprxem)(recoveredValue299)).spr_u2584__u2020_())));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue301)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue313));
                        com.spire.presentation.packages.sprco recoveredValue314 = ((com.spire.presentation.packages.sprcom)(recoveredValue284)).spr_u2518__u21C7_();
                        com.spire.presentation.packages.sprktm recoveredValue315 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue314));
                        java.math.BigInteger recoveredValue316 = ((com.spire.presentation.packages.sprktm)(recoveredValue315)).spr_u2540_();
                        java.math.BigInteger recoveredValue317 = recoveredValue316;
                        java.math.BigInteger recoveredValue318 = ((com.spire.presentation.packages.sprxem)(recoveredValue299)).spr_u2584__u2020_();
                        java.math.BigInteger recoveredValue319 = ((com.spire.presentation.packages.sprxem)(recoveredValue299)).spr_u2523__u2046_();
                        java.math.BigInteger recoveredValue320 = ((java.math.BigInteger)(recoveredValue318)).modPow((java.math.BigInteger)(recoveredValue317), (java.math.BigInteger)(recoveredValue319));
                        java.math.BigInteger recoveredValue321 = recoveredValue320;
                        com.spire.presentation.packages.sprktm recoveredValue323 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(recoveredValue321));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue302)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue323));
                        com.spire.presentation.packages.sprktm recoveredValue325 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(recoveredValue317));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue302)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue325));
                        com.spire.presentation.packages.sprcen recoveredValue327 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue302));
                        byte[] recoveredValue328 = ((com.spire.presentation.packages.sprcen)(recoveredValue327)).spr_u2018_();
                        byte[] recoveredValue329 = recoveredValue328;
                        recoveredValue392 = (java.lang.String)(recoveredValue295);
            recoveredValue393 = (byte[])(recoveredValue329);
                        break joinrecoveredValue290;
                     } else {
                        com.spire.presentation.packages.sprlem[] recoveredValue331 = com.spire.presentation.packages.spralg.spr_u203C_;
                        com.spire.presentation.packages.sprlem recoveredValue332 = recoveredValue331[1];
                        boolean recoveredValue333 = ((com.spire.presentation.packages.sprlem)(recoveredValue287)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue332));
                        if ((recoveredValue333 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprlem recoveredValue334 = com.spire.presentation.packages.sprbr.spr_u21C6_;
                           boolean recoveredValue335 = ((com.spire.presentation.packages.sprlem)(recoveredValue287)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue334));
                           if ((recoveredValue335 ? 1 : 0) == 0) {
                              java.lang.String recoveredValue336 = "PRIVATE KEY";
                              java.lang.String recoveredValue337 = recoveredValue336;
                              byte[] recoveredValue338 = ((com.spire.presentation.packages.sprcom)(recoveredValue284)).spr_u2018_();
                              byte[] recoveredValue339 = recoveredValue338;
                              recoveredValue392 = (java.lang.String)(recoveredValue337);
            recoveredValue393 = (byte[])(recoveredValue339);
                              break joinrecoveredValue290;
                           } else {
                              java.lang.String recoveredValue341 = "EC PRIVATE KEY";
                              java.lang.String recoveredValue342 = recoveredValue341;
                              com.spire.presentation.packages.sprco recoveredValue343 = ((com.spire.presentation.packages.sprcom)(recoveredValue284)).spr_u2518__u21C7_();
                              com.spire.presentation.packages.sprxgf recoveredValue344 = ((com.spire.presentation.packages.sprco)(recoveredValue343)).spr_u201C_();
                              byte[] recoveredValue345 = ((com.spire.presentation.packages.sprxgf)(recoveredValue344)).spr_u2018_();
                              byte[] recoveredValue346 = recoveredValue345;
                              recoveredValue392 = (java.lang.String)(recoveredValue342);
            recoveredValue393 = (byte[])(recoveredValue346);
                              break joinrecoveredValue290;
                           }
                        } else {
                           java.lang.String recoveredValue348 = "DSA PRIVATE KEY";
                           java.lang.String recoveredValue349 = recoveredValue348;
                           com.spire.presentation.packages.sprddm recoveredValue350 = ((com.spire.presentation.packages.sprcom)(recoveredValue284)).spr_u25D1__u21C7_();
                           com.spire.presentation.packages.sprco recoveredValue351 = ((com.spire.presentation.packages.sprddm)(recoveredValue350)).spr_u25D1_();
                           com.spire.presentation.packages.sprxem recoveredValue352 = com.spire.presentation.packages.sprxem.spr_u2531__u201C_((java.lang.Object)(recoveredValue351));
                           com.spire.presentation.packages.sprxem recoveredValue353 = recoveredValue352;
                           com.spire.presentation.packages.sprrvm recoveredValue355 = new com.spire.presentation.packages.sprrvm();
                           com.spire.presentation.packages.sprrvm recoveredValue356 = recoveredValue355;
                           com.spire.presentation.packages.sprktm recoveredValue358 = new com.spire.presentation.packages.sprktm((long)(0L));
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue355)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue358));
                           com.spire.presentation.packages.sprktm recoveredValue361 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)((((com.spire.presentation.packages.sprxem)(recoveredValue353)).spr_u2523__u2046_())));
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue356)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue361));
                           com.spire.presentation.packages.sprktm recoveredValue364 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)((((com.spire.presentation.packages.sprxem)(recoveredValue353)).spr_u322C__u20DD_())));
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue355)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue364));
                           com.spire.presentation.packages.sprktm recoveredValue367 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)((((com.spire.presentation.packages.sprxem)(recoveredValue353)).spr_u2584__u2020_())));
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue355)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue367));
                           com.spire.presentation.packages.sprco recoveredValue368 = ((com.spire.presentation.packages.sprcom)(recoveredValue284)).spr_u2518__u21C7_();
                           com.spire.presentation.packages.sprktm recoveredValue369 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue368));
                           java.math.BigInteger recoveredValue370 = ((com.spire.presentation.packages.sprktm)(recoveredValue369)).spr_u2540_();
                           java.math.BigInteger recoveredValue371 = recoveredValue370;
                           java.math.BigInteger recoveredValue372 = ((com.spire.presentation.packages.sprxem)(recoveredValue353)).spr_u2584__u2020_();
                           java.math.BigInteger recoveredValue373 = ((com.spire.presentation.packages.sprxem)(recoveredValue353)).spr_u2523__u2046_();
                           java.math.BigInteger recoveredValue374 = ((java.math.BigInteger)(recoveredValue372)).modPow((java.math.BigInteger)(recoveredValue371), (java.math.BigInteger)(recoveredValue373));
                           java.math.BigInteger recoveredValue375 = recoveredValue374;
                           com.spire.presentation.packages.sprktm recoveredValue377 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(recoveredValue375));
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue356)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue377));
                           com.spire.presentation.packages.sprktm recoveredValue379 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(recoveredValue371));
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue356)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue379));
                           com.spire.presentation.packages.sprcen recoveredValue381 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue356));
                           byte[] recoveredValue382 = ((com.spire.presentation.packages.sprcen)(recoveredValue381)).spr_u2018_();
                           byte[] recoveredValue383 = recoveredValue382;
                           recoveredValue392 = (java.lang.String)(recoveredValue349);
            recoveredValue393 = (byte[])(recoveredValue383);
                           break joinrecoveredValue290;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue385 = "RSA PRIVATE KEY";
                     java.lang.String recoveredValue386 = recoveredValue385;
                     com.spire.presentation.packages.sprco recoveredValue387 = ((com.spire.presentation.packages.sprcom)(recoveredValue284)).spr_u2518__u21C7_();
                     com.spire.presentation.packages.sprxgf recoveredValue388 = ((com.spire.presentation.packages.sprco)(recoveredValue387)).spr_u201C_();
                     byte[] recoveredValue389 = ((com.spire.presentation.packages.sprxgf)(recoveredValue388)).spr_u2018_();
                     byte[] recoveredValue390 = recoveredValue389;
                     recoveredValue392 = (java.lang.String)(recoveredValue386);
            recoveredValue393 = (byte[])(recoveredValue390);
                     break joinrecoveredValue290;
                  }
                  }
                  com.spire.presentation.packages.sprgh recoveredValue394 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                  if (!(recoveredValue394 == null)) {
                     com.spire.presentation.packages.sprgh recoveredValue395 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                     java.lang.String recoveredValue396 = ((com.spire.presentation.packages.sprgh)(recoveredValue395)).spr_u250F_();
                     java.lang.String recoveredValue397 = com.spire.presentation.packages.sprkoe.spr_u2543__u201D_((java.lang.String)(recoveredValue396));
                     java.lang.String recoveredValue398 = recoveredValue397;
                     java.lang.String recoveredValue399 = "\u0019h\u000eh\u0019h";
                     java.lang.String recoveredValue400 = com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(recoveredValue399));
                     boolean recoveredValue401 = ((java.lang.String)(recoveredValue397)).equals((java.lang.Object)(recoveredValue400));
                     java.lang.String recoveredValue408;
                     joinrecoveredValue402: {
               if ((recoveredValue401 ? 1 : 0) == 0) {
                        recoveredValue408 = (java.lang.String)(recoveredValue398);
                        break joinrecoveredValue402;
                     } else {
                        java.lang.String recoveredValue404 = "N YHO!OV'&H&";
                        java.lang.String recoveredValue405 = com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(recoveredValue404));
                        java.lang.String recoveredValue406 = recoveredValue405;
                        recoveredValue408 = (java.lang.String)(recoveredValue406);
                        break joinrecoveredValue402;
                     }
                     }
                     com.spire.presentation.packages.sprgh recoveredValue409 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                     byte[] recoveredValue410 = ((com.spire.presentation.packages.sprgh)(recoveredValue409)).spr_u252A_();
                     byte[] recoveredValue411 = recoveredValue410;
                     com.spire.presentation.packages.sprgh recoveredValue412 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                     byte[] recoveredValue413 = ((com.spire.presentation.packages.sprgh)(recoveredValue412)).spr_u2520_((byte[])(recoveredValue393));
                     byte[] recoveredValue414 = recoveredValue413;
                     java.util.ArrayList recoveredValue416 = new java.util.ArrayList((int)(2));
                     java.util.ArrayList recoveredValue417 = recoveredValue416;
                     com.spire.presentation.packages.sprqme recoveredValue423 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("}/B>\u0000\tT-H"))))), (java.lang.String)((com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(("Q& D&X<Z1O!"))))));
                     boolean recoveredValue424 = ((java.util.List)(recoveredValue416)).add((java.lang.Object)(recoveredValue423));
                     com.spire.presentation.packages.sprqme recoveredValue436 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("\u0019h\u0016\u0000\u0014C;B"))))), (java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue408))))).append((java.lang.String)((",")))))).append((java.lang.String)((this.spr_u2522__u203B_((byte[])(recoveredValue411)))))))).toString())));
                     boolean recoveredValue437 = ((java.util.List)(recoveredValue417)).add((java.lang.Object)(recoveredValue436));
                     com.spire.presentation.packages.sprcle recoveredValue439 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue392), (java.util.List)(recoveredValue417), (byte[])(recoveredValue414));
                     return (com.spire.presentation.packages.sprcle)(recoveredValue439);
                  }
                  com.spire.presentation.packages.sprcle recoveredValue441 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue392), (byte[])(recoveredValue393));
                  return (com.spire.presentation.packages.sprcle)(recoveredValue441);
               }
            } else {
               java.lang.String recoveredValue442 = "TRUSTED CERTIFICATE";
               java.lang.String recoveredValue443 = recoveredValue442;
               com.spire.presentation.packages.sprzmg recoveredValue444 = (com.spire.presentation.packages.sprzmg)((java.lang.Object)(arg0));
               byte[] recoveredValue445 = ((com.spire.presentation.packages.sprzmg)(recoveredValue444)).spr_u2018_();
               byte[] recoveredValue446 = recoveredValue445;
               com.spire.presentation.packages.sprgh recoveredValue447 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
               if (!(recoveredValue447 == null)) {
                  com.spire.presentation.packages.sprgh recoveredValue448 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                  java.lang.String recoveredValue449 = ((com.spire.presentation.packages.sprgh)(recoveredValue448)).spr_u250F_();
                  java.lang.String recoveredValue450 = com.spire.presentation.packages.sprkoe.spr_u2543__u201D_((java.lang.String)(recoveredValue449));
                  java.lang.String recoveredValue451 = recoveredValue450;
                  java.lang.String recoveredValue452 = "\u0019h\u000eh\u0019h";
                  java.lang.String recoveredValue453 = com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(recoveredValue452));
                  boolean recoveredValue454 = ((java.lang.String)(recoveredValue450)).equals((java.lang.Object)(recoveredValue453));
                  java.lang.String recoveredValue461;
                  joinrecoveredValue455: {
            if ((recoveredValue454 ? 1 : 0) == 0) {
                     recoveredValue461 = (java.lang.String)(recoveredValue451);
                     break joinrecoveredValue455;
                  } else {
                     java.lang.String recoveredValue457 = "N YHO!OV'&H&";
                     java.lang.String recoveredValue458 = com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(recoveredValue457));
                     java.lang.String recoveredValue459 = recoveredValue458;
                     recoveredValue461 = (java.lang.String)(recoveredValue459);
                     break joinrecoveredValue455;
                  }
                  }
                  com.spire.presentation.packages.sprgh recoveredValue462 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                  byte[] recoveredValue463 = ((com.spire.presentation.packages.sprgh)(recoveredValue462)).spr_u252A_();
                  byte[] recoveredValue464 = recoveredValue463;
                  com.spire.presentation.packages.sprgh recoveredValue465 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
                  byte[] recoveredValue466 = ((com.spire.presentation.packages.sprgh)(recoveredValue465)).spr_u2520_((byte[])(recoveredValue446));
                  byte[] recoveredValue467 = recoveredValue466;
                  java.util.ArrayList recoveredValue469 = new java.util.ArrayList((int)(2));
                  java.util.ArrayList recoveredValue470 = recoveredValue469;
                  com.spire.presentation.packages.sprqme recoveredValue476 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("}/B>\u0000\tT-H"))))), (java.lang.String)((com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(("Q& D&X<Z1O!"))))));
                  boolean recoveredValue477 = ((java.util.List)(recoveredValue469)).add((java.lang.Object)(recoveredValue476));
                  com.spire.presentation.packages.sprqme recoveredValue489 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("\u0019h\u0016\u0000\u0014C;B"))))), (java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue461))))).append((java.lang.String)((",")))))).append((java.lang.String)((this.spr_u2522__u203B_((byte[])(recoveredValue464)))))))).toString())));
                  boolean recoveredValue490 = ((java.util.List)(recoveredValue470)).add((java.lang.Object)(recoveredValue489));
                  com.spire.presentation.packages.sprcle recoveredValue492 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue443), (java.util.List)(recoveredValue470), (byte[])(recoveredValue467));
                  return (com.spire.presentation.packages.sprcle)(recoveredValue492);
               }
               com.spire.presentation.packages.sprcle recoveredValue494 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue443), (byte[])(recoveredValue446));
               return (com.spire.presentation.packages.sprcle)(recoveredValue494);
            }
         } else {
            java.lang.String recoveredValue495 = "X509 CRL";
            java.lang.String recoveredValue496 = recoveredValue495;
            com.spire.presentation.packages.sprpxl recoveredValue497 = (com.spire.presentation.packages.sprpxl)((java.lang.Object)(arg0));
            byte[] recoveredValue498 = ((com.spire.presentation.packages.sprpxl)(recoveredValue497)).spr_u2018_();
            byte[] recoveredValue499 = recoveredValue498;
            com.spire.presentation.packages.sprgh recoveredValue500 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
            if (!(recoveredValue500 == null)) {
               com.spire.presentation.packages.sprgh recoveredValue501 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
               java.lang.String recoveredValue502 = ((com.spire.presentation.packages.sprgh)(recoveredValue501)).spr_u250F_();
               java.lang.String recoveredValue503 = com.spire.presentation.packages.sprkoe.spr_u2543__u201D_((java.lang.String)(recoveredValue502));
               java.lang.String recoveredValue504 = recoveredValue503;
               java.lang.String recoveredValue505 = "\u0019h\u000eh\u0019h";
               java.lang.String recoveredValue506 = com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(recoveredValue505));
               boolean recoveredValue507 = ((java.lang.String)(recoveredValue503)).equals((java.lang.Object)(recoveredValue506));
               java.lang.String recoveredValue514;
               joinrecoveredValue508: {
         if ((recoveredValue507 ? 1 : 0) == 0) {
                  recoveredValue514 = (java.lang.String)(recoveredValue504);
                  break joinrecoveredValue508;
               } else {
                  java.lang.String recoveredValue510 = "N YHO!OV'&H&";
                  java.lang.String recoveredValue511 = com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(recoveredValue510));
                  java.lang.String recoveredValue512 = recoveredValue511;
                  recoveredValue514 = (java.lang.String)(recoveredValue512);
                  break joinrecoveredValue508;
               }
               }
               com.spire.presentation.packages.sprgh recoveredValue515 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
               byte[] recoveredValue516 = ((com.spire.presentation.packages.sprgh)(recoveredValue515)).spr_u252A_();
               byte[] recoveredValue517 = recoveredValue516;
               com.spire.presentation.packages.sprgh recoveredValue518 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
               byte[] recoveredValue519 = ((com.spire.presentation.packages.sprgh)(recoveredValue518)).spr_u2520_((byte[])(recoveredValue499));
               byte[] recoveredValue520 = recoveredValue519;
               java.util.ArrayList recoveredValue522 = new java.util.ArrayList((int)(2));
               java.util.ArrayList recoveredValue523 = recoveredValue522;
               com.spire.presentation.packages.sprqme recoveredValue529 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("}/B>\u0000\tT-H"))))), (java.lang.String)((com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(("Q& D&X<Z1O!"))))));
               boolean recoveredValue530 = ((java.util.List)(recoveredValue522)).add((java.lang.Object)(recoveredValue529));
               com.spire.presentation.packages.sprqme recoveredValue542 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("\u0019h\u0016\u0000\u0014C;B"))))), (java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue514))))).append((java.lang.String)((",")))))).append((java.lang.String)((this.spr_u2522__u203B_((byte[])(recoveredValue517)))))))).toString())));
               boolean recoveredValue543 = ((java.util.List)(recoveredValue523)).add((java.lang.Object)(recoveredValue542));
               com.spire.presentation.packages.sprcle recoveredValue545 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue496), (java.util.List)(recoveredValue523), (byte[])(recoveredValue520));
               return (com.spire.presentation.packages.sprcle)(recoveredValue545);
            }
            com.spire.presentation.packages.sprcle recoveredValue547 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue496), (byte[])(recoveredValue499));
            return (com.spire.presentation.packages.sprcle)(recoveredValue547);
         }
      } else {
         java.lang.String recoveredValue548 = "CERTIFICATE";
         java.lang.String recoveredValue549 = recoveredValue548;
         com.spire.presentation.packages.sprtpl recoveredValue550 = (com.spire.presentation.packages.sprtpl)((java.lang.Object)(arg0));
         byte[] recoveredValue551 = ((com.spire.presentation.packages.sprtpl)(recoveredValue550)).spr_u2018_();
         byte[] recoveredValue552 = recoveredValue551;
         com.spire.presentation.packages.sprgh recoveredValue553 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
         if (!(recoveredValue553 == null)) {
            com.spire.presentation.packages.sprgh recoveredValue554 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
            java.lang.String recoveredValue555 = ((com.spire.presentation.packages.sprgh)(recoveredValue554)).spr_u250F_();
            java.lang.String recoveredValue556 = com.spire.presentation.packages.sprkoe.spr_u2543__u201D_((java.lang.String)(recoveredValue555));
            java.lang.String recoveredValue557 = recoveredValue556;
            java.lang.String recoveredValue558 = "\u0019h\u000eh\u0019h";
            java.lang.String recoveredValue559 = com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(recoveredValue558));
            boolean recoveredValue560 = ((java.lang.String)(recoveredValue556)).equals((java.lang.Object)(recoveredValue559));
            java.lang.String recoveredValue567;
            joinrecoveredValue561: {
      if ((recoveredValue560 ? 1 : 0) == 0) {
               recoveredValue567 = (java.lang.String)(recoveredValue557);
               break joinrecoveredValue561;
            } else {
               java.lang.String recoveredValue563 = "N YHO!OV'&H&";
               java.lang.String recoveredValue564 = com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(recoveredValue563));
               java.lang.String recoveredValue565 = recoveredValue564;
               recoveredValue567 = (java.lang.String)(recoveredValue565);
               break joinrecoveredValue561;
            }
            }
            com.spire.presentation.packages.sprgh recoveredValue568 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
            byte[] recoveredValue569 = ((com.spire.presentation.packages.sprgh)(recoveredValue568)).spr_u252A_();
            byte[] recoveredValue570 = recoveredValue569;
            com.spire.presentation.packages.sprgh recoveredValue571 = ((com.spire.presentation.packages.spralg)(this)).spr_u201D_;
            byte[] recoveredValue572 = ((com.spire.presentation.packages.sprgh)(recoveredValue571)).spr_u2520_((byte[])(recoveredValue552));
            byte[] recoveredValue573 = recoveredValue572;
            java.util.ArrayList recoveredValue575 = new java.util.ArrayList((int)(2));
            java.util.ArrayList recoveredValue576 = recoveredValue575;
            com.spire.presentation.packages.sprqme recoveredValue582 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("}/B>\u0000\tT-H"))))), (java.lang.String)((com.spire.presentation.packages.sprvsr.spr_u2156__u201C_((java.lang.String)(("Q& D&X<Z1O!"))))));
            boolean recoveredValue583 = ((java.util.List)(recoveredValue575)).add((java.lang.Object)(recoveredValue582));
            com.spire.presentation.packages.sprqme recoveredValue595 = new com.spire.presentation.packages.sprqme((java.lang.String)((com.spire.presentation.packages.sprndz.spr_u2156__u201C_((java.lang.String)(("\u0019h\u0016\u0000\u0014C;B"))))), (java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue567))))).append((java.lang.String)((",")))))).append((java.lang.String)((this.spr_u2522__u203B_((byte[])(recoveredValue570)))))))).toString())));
            boolean recoveredValue596 = ((java.util.List)(recoveredValue576)).add((java.lang.Object)(recoveredValue595));
            com.spire.presentation.packages.sprcle recoveredValue598 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue549), (java.util.List)(recoveredValue576), (byte[])(recoveredValue573));
            return (com.spire.presentation.packages.sprcle)(recoveredValue598);
         }
         com.spire.presentation.packages.sprcle recoveredValue600 = new com.spire.presentation.packages.sprcle((java.lang.String)(recoveredValue549), (byte[])(recoveredValue552));
         return (com.spire.presentation.packages.sprcle)(recoveredValue600);
      }
   }

   private java.lang.String spr_u2522__u203B_(byte[] arg0) throws java.io.IOException {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 * 2);
      char[] recoveredValue2 = new char[recoveredValue1];
      char[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = arg0.length;
         if (recoveredValue6 == recoveredValue8) {
            java.lang.String recoveredValue10 = new java.lang.String((char[])(recoveredValue3));
            return (java.lang.String)(recoveredValue10);
         } else {
            byte recoveredValue11 = arg0[recoveredValue5];
            int recoveredValue12 = (recoveredValue11 & 255);
            int recoveredValue13 = recoveredValue12;
            int recoveredValue14 = (2 * recoveredValue5);
            byte[] recoveredValue15 = com.spire.presentation.packages.spralg.spr_u2031_;
            int recoveredValue16 = (recoveredValue13 >>> 4);
            byte recoveredValue17 = recoveredValue15[recoveredValue16];
            char recoveredValue18 = (char)(recoveredValue17);
            recoveredValue3[recoveredValue14] = recoveredValue18;
            int recoveredValue19 = (2 * recoveredValue5);
            int recoveredValue20 = (recoveredValue19 + 1);
            byte[] recoveredValue21 = com.spire.presentation.packages.spralg.spr_u2031_;
            int recoveredValue22 = (recoveredValue13 & 15);
            byte recoveredValue23 = recoveredValue21[recoveredValue22];
            char recoveredValue24 = (char)(recoveredValue23);
            int recoveredValue25 = recoveredValue5 + (1);
            recoveredValue3[recoveredValue20] = recoveredValue24;
            int recoveredValue26 = (int)(recoveredValue25);
            int recoveredValue27 = (int)(recoveredValue25);
            recoveredValue5 = recoveredValue26;
            recoveredValue6 = recoveredValue27;
            continue looprecoveredValue7;
         }
      }
   }
}
