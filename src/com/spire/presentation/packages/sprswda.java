package com.spire.presentation.packages;

public class sprswda {
   public boolean spr_u2122_ ;
   public int spr_u2021_;
   public int spr_u2022_;
   public int spr_u00AE_;
   public int spr_u00A9_;
   public int spr_u2019_;
   public int spr_u00B6_;
   public int spr_u201C_;
   public boolean spr_u2018_;
   public int spr_u2020_ ;
   public int spr_u2026_;
   public int spr_u203C_;
   public int spr_u201D_;
   public boolean spr_u2031_;

   public static void spr_u215B__u2522_/* $VF was: spr⅛┢ */(String s, boolean[] aboolean, boolean i, int[] aint, int[] aint1) {
      int j1;
      int[] aint3 = new int[3];
      int l1 = 1;
      int[] aint2 = aint3;
      int j = 0;
      int k = 0;
      char c0 = 0;
      int l;
      int i1 = l = 0;

      while (true) {
         if (i1 >= s.length()) {
            j1 = j;
            break;
         }

         char c1;
         if ((c1 = s.charAt(l)) != c0 && (c0 != 0 || c1 != '"' && c1 != '\'')) {
            if (c0 == 0 && s.charAt(l) == ';' && (l == 0 || s.charAt(l - 1) != '\\')) {
               int k1 = j;
               l1 = l - k;
               j++;
               aint2[k1] = l1;
               k = l + 1;
               if (j == 3) {
                  j1 = j;
                  break;
               }
            }
         } else if (c0 == 0) {
            c0 = c1;
         } else {
            c0 = 0;
         }

         i1 = ++l;
      }

      if (j1 == 0) {
         aint1[aint[0] = 0] = s.length();
      } else if (j == 1) {
         if (!aboolean[0] && !i) {
            if (aint2[0] + 1 < s.length()) {
               aboolean[0] = true;
               aint[0] = aint2[0] + 1;
               aint1[0] = s.length() - aint[0];
            } else {
               aint[0] = 0;
               aint1[0] = aint2[0];
            }
         } else {
            aint[0] = 0;
            aint1[0] = aint2[0];
         }
      } else if (j == 2) {
         if (i) {
            aint[0] = aint2[0] + aint2[1] + 2;
            aint1[0] = s.length() - aint[0];
         } else if (aboolean[0]) {
            aint1[aint[0] = 0] = aint2[0];
         } else if (aint2[1] > 0) {
            aboolean[0] = true;
            aint[0] = aint2[0] + 1;
            aint1[0] = aint2[1];
         } else {
            aint[0] = 0;
            aint1[0] = aint2[0];
         }
      } else if (j == 3) {
         if (i) {
            aint[0] = aint2[0] + aint2[1] + 2;
            aint1[0] = aint2[2];
         } else if (aboolean[0]) {
            aint1[aint[0] = 0] = aint2[0];
         } else if (aint2[1] > 0) {
            aboolean[0] = true;
            aint[0] = aint2[0] + 1;
            aint1[0] = aint2[1];
         } else {
            aint[0] = 0;
            aint1[0] = aint2[0];
         }
      } else {
         throw new sprquha();
      }
   }

   public static com.spire.presentation.packages.sprswda spr_u258B__u215E_(java.lang.String arg0, int arg1, int arg2, com.spire.presentation.packages.sprxija arg3) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 1;
      int recoveredValue2 = 0;
      int recoveredValue3 = 0;
      int recoveredValue4 = 1;
      com.spire.presentation.packages.sprswda recoveredValue6 = new com.spire.presentation.packages.sprswda();
      com.spire.presentation.packages.sprswda recoveredValue7 = recoveredValue6;
      int recoveredValue8 = 0;
      int recoveredValue9 = arg1;
      int recoveredValue11 = (int)(recoveredValue0);
      int recoveredValue12 = (int)(recoveredValue1);
      int recoveredValue13 = (int)(recoveredValue2);
      int recoveredValue14 = (int)(recoveredValue3);
      int recoveredValue15 = (int)(recoveredValue4);
      int recoveredValue16 = (int)(recoveredValue8);
      int recoveredValue17 = (int)(recoveredValue9);
      int recoveredValue18 = (int)(arg1);
      int recoveredValue278;
      int recoveredValue279;
      int recoveredValue280;
      int recoveredValue281;
      int recoveredValue282;
      int recoveredValue283;
      int recoveredValue284;
      loopExitrecoveredValue10: {
looprecoveredValue19: while (true) {
         int recoveredValue20 = (recoveredValue18 - arg1);
         if (recoveredValue20 >= arg2) {
            recoveredValue278 = (int)(recoveredValue11);
recoveredValue279 = (int)(recoveredValue12);
recoveredValue280 = (int)(recoveredValue13);
recoveredValue281 = (int)(recoveredValue14);
recoveredValue282 = (int)(recoveredValue15);
recoveredValue283 = (int)(recoveredValue16);
recoveredValue284 = (int)(recoveredValue17);
            break loopExitrecoveredValue10;
         } else {
            char recoveredValue22 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue17));
            char recoveredValue23 = recoveredValue22;
            joinrecoveredValue24: {
      if (recoveredValue22 != recoveredValue11) {
               
               break joinrecoveredValue24;
            } else {
               if (recoveredValue23 == 0) {
                  
                  break joinrecoveredValue24;
               } else {
                  int recoveredValue27 = 0;
                  int recoveredValue28 = recoveredValue17 + (1);
                  int recoveredValue29 = (int)(recoveredValue27);
                  int recoveredValue30 = (int)(recoveredValue12);
                  int recoveredValue31 = (int)(recoveredValue13);
                  int recoveredValue32 = (int)(recoveredValue14);
                  int recoveredValue33 = (int)(recoveredValue15);
                  int recoveredValue34 = (int)(recoveredValue16);
                  int recoveredValue35 = (int)(recoveredValue28);
                  int recoveredValue36 = (int)(recoveredValue28);
                  recoveredValue11 = recoveredValue29;
                  recoveredValue12 = recoveredValue30;
                  recoveredValue13 = recoveredValue31;
                  recoveredValue14 = recoveredValue32;
                  recoveredValue15 = recoveredValue33;
                  recoveredValue16 = recoveredValue34;
                  recoveredValue17 = recoveredValue35;
                  recoveredValue18 = recoveredValue36;
                  continue looprecoveredValue19;
               }
            }
            }
            if (recoveredValue11 == 0) {
               joinrecoveredValue37: {
         if (recoveredValue14 == 0) {
                  
                  break joinrecoveredValue37;
               } else {
                  if (recoveredValue23 == 0) {
                     
                     break joinrecoveredValue37;
                  } else {
                     if (recoveredValue23 == 48) {
                        
                        break joinrecoveredValue37;
                     } else {
                        if (recoveredValue23 == 35) {
                           
                           break joinrecoveredValue37;
                        } else {
                           int recoveredValue42 = 0;
                           int recoveredValue43 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2022_;
                           int recoveredValue47;
                           joinrecoveredValue44: {
                     if (recoveredValue43 >= 0) {
                              recoveredValue47 = (int)(0);
                              break joinrecoveredValue44;
                           } else {
                              recoveredValue47 = (int)(1);
                              break joinrecoveredValue44;
                           }
                           }
                           int recoveredValue48 = recoveredValue47;
                           int recoveredValue52;
                           joinrecoveredValue49: {
                     if (recoveredValue48 != 0) {
                              recoveredValue52 = (int)(0);
                              break joinrecoveredValue49;
                           } else {
                              recoveredValue52 = (int)(1);
                              break joinrecoveredValue49;
                           }
                           }
                           int recoveredValue53 = recoveredValue52;
                           int recoveredValue54 = recoveredValue17 + (-1);
                           int recoveredValue55 = recoveredValue54 + (1);
                           int recoveredValue56 = (int)(recoveredValue11);
                           int recoveredValue57 = (int)(recoveredValue48);
                           int recoveredValue58 = (int)(recoveredValue53);
                           int recoveredValue59 = (int)(recoveredValue42);
                           int recoveredValue60 = (int)(recoveredValue15);
                           int recoveredValue61 = (int)(recoveredValue16);
                           int recoveredValue62 = (int)(recoveredValue55);
                           int recoveredValue63 = (int)(recoveredValue55);
                           recoveredValue11 = recoveredValue56;
                           recoveredValue12 = recoveredValue57;
                           recoveredValue13 = recoveredValue58;
                           recoveredValue14 = recoveredValue59;
                           recoveredValue15 = recoveredValue60;
                           recoveredValue16 = recoveredValue61;
                           recoveredValue17 = recoveredValue62;
                           recoveredValue18 = recoveredValue63;
                           continue looprecoveredValue19;
                        }
                     }
                  }
               }
               }
               switch ((int)(recoveredValue23)) {
                  case 34: case 39: {
                  int recoveredValue64 = (int)(recoveredValue11);
                  int recoveredValue65 = (int)(recoveredValue12);
                  int recoveredValue66 = (int)(recoveredValue13);
                  int recoveredValue67 = (int)(recoveredValue14);
                  int recoveredValue68 = (int)(recoveredValue15);
                  int recoveredValue69 = (int)(recoveredValue16);
                  int recoveredValue70 = (int)(recoveredValue17);
                  int recoveredValue71 = (int)(recoveredValue23);
                  looprecoveredValue72: while (true) {
                     if (0 != 0) {
                        int recoveredValue73 = (int)(recoveredValue64);
                        int recoveredValue74 = (int)(recoveredValue65);
                        int recoveredValue75 = (int)(recoveredValue66);
                        int recoveredValue76 = (int)(recoveredValue67);
                        int recoveredValue77 = (int)(recoveredValue68);
                        int recoveredValue78 = (int)(recoveredValue69);
                        int recoveredValue79 = (int)(recoveredValue70);
                        int recoveredValue80 = (int)(recoveredValue71);
                        recoveredValue64 = recoveredValue73;
                        recoveredValue65 = recoveredValue74;
                        recoveredValue66 = recoveredValue75;
                        recoveredValue67 = recoveredValue76;
                        recoveredValue68 = recoveredValue77;
                        recoveredValue69 = recoveredValue78;
                        recoveredValue70 = recoveredValue79;
                        recoveredValue71 = recoveredValue80;
                        continue looprecoveredValue72;
                     } else {
                        int recoveredValue87;
                        joinrecoveredValue81: {
                  if (recoveredValue71 == 34) {
                           char recoveredValue82 = recoveredValue23;
                           recoveredValue87 = (int)(recoveredValue82);
                           break joinrecoveredValue81;
                        } else {
                           if (recoveredValue23 != 39) {
                              recoveredValue87 = (int)(recoveredValue64);
                              break joinrecoveredValue81;
                           } else {
                              char recoveredValue85 = recoveredValue23;
                              recoveredValue87 = (int)(recoveredValue85);
                              break joinrecoveredValue81;
                           }
                        }
                        }
                        int recoveredValue88 = recoveredValue70 + (1);
                        int recoveredValue89 = (int)(recoveredValue87);
                        int recoveredValue90 = (int)(recoveredValue65);
                        int recoveredValue91 = (int)(recoveredValue66);
                        int recoveredValue92 = (int)(recoveredValue67);
                        int recoveredValue93 = (int)(recoveredValue68);
                        int recoveredValue94 = (int)(recoveredValue69);
                        int recoveredValue95 = (int)(recoveredValue88);
                        int recoveredValue96 = (int)(recoveredValue88);
                        recoveredValue11 = recoveredValue89;
                        recoveredValue12 = recoveredValue90;
                        recoveredValue13 = recoveredValue91;
                        recoveredValue14 = recoveredValue92;
                        recoveredValue15 = recoveredValue93;
                        recoveredValue16 = recoveredValue94;
                        recoveredValue17 = recoveredValue95;
                        recoveredValue18 = recoveredValue96;
                        continue looprecoveredValue19;
                     }
                  }
                  }
                  case 35: case 48: {
                  joinrecoveredValue97: {
            if (recoveredValue23 != 35) {
                     
                     break joinrecoveredValue97;
                  } else {
                     if (recoveredValue15 == 0) {
                        if (recoveredValue13 == 0) {
                           joinrecoveredValue99: {
                     if (recoveredValue14 == 0) {
                              
                              break joinrecoveredValue99;
                           } else {
                              int recoveredValue101 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2021_;
                              int recoveredValue102 = (recoveredValue101 + 1);
                              ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2021_ = recoveredValue102;
                              
                              break joinrecoveredValue99;
                           }
                           }
                           
                           break joinrecoveredValue97;
                        } else {
                           int recoveredValue105 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u00AE_;
                           int recoveredValue106 = (recoveredValue105 + 1);
                           ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u00AE_ = recoveredValue106;
                           
                           break joinrecoveredValue97;
                        }
                     } else {
                        if (recoveredValue12 == 0) {
                           if (recoveredValue13 == 0) {
                              joinrecoveredValue108: {
                        if (recoveredValue14 == 0) {
                                 
                                 break joinrecoveredValue108;
                              } else {
                                 int recoveredValue110 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2021_;
                                 int recoveredValue111 = (recoveredValue110 + 1);
                                 ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2021_ = recoveredValue111;
                                 
                                 break joinrecoveredValue108;
                              }
                              }
                              
                              break joinrecoveredValue97;
                           } else {
                              int recoveredValue114 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u00AE_;
                              int recoveredValue115 = (recoveredValue114 + 1);
                              ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u00AE_ = recoveredValue115;
                              
                              break joinrecoveredValue97;
                           }
                        } else {
                           int recoveredValue117 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u203C_;
                           int recoveredValue118 = (recoveredValue117 + 1);
                           ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u203C_ = recoveredValue118;
                           
                           break joinrecoveredValue97;
                        }
                     }
                  }
                  }
                  int recoveredValue128;
                  joinrecoveredValue120: {
            if (recoveredValue23 == 35) {
                     recoveredValue128 = (int)(recoveredValue15);
                     break joinrecoveredValue120;
                  } else {
                     int recoveredValue122 = 0;
                     if (recoveredValue13 == 0) {
                        joinrecoveredValue123: {
                  if (recoveredValue14 == 0) {
                           
                           break joinrecoveredValue123;
                        } else {
                           ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2021_ = 0;
                           
                           break joinrecoveredValue123;
                        }
                        }
                        recoveredValue128 = (int)(recoveredValue122);
                        break joinrecoveredValue120;
                     } else {
                        ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u00AE_ = 0;
                        recoveredValue128 = (int)(recoveredValue122);
                        break joinrecoveredValue120;
                     }
                  }
                  }
                  int recoveredValue129 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u201D_;
                  joinrecoveredValue130: {
            if (recoveredValue129 != -1) {
                     
                     break joinrecoveredValue130;
                  } else {
                     ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u201D_ = recoveredValue17;
                     
                     break joinrecoveredValue130;
                  }
                  }
                  int recoveredValue148;
                  joinrecoveredValue133: {
            if (recoveredValue12 == 0) {
                     if (recoveredValue13 == 0) {
                        if (recoveredValue14 == 0) {
                           recoveredValue148 = (int)(recoveredValue16);
                           break joinrecoveredValue133;
                        } else {
                           int recoveredValue135 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u00B6_;
                           int recoveredValue136 = (recoveredValue135 + 1);
                           ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u00B6_ = recoveredValue136;
                           recoveredValue148 = (int)(recoveredValue16);
                           break joinrecoveredValue133;
                        }
                     } else {
                        int recoveredValue138 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2020_;
                        int recoveredValue139 = (recoveredValue138 + 1);
                        ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2020_ = recoveredValue139;
                        recoveredValue148 = (int)(recoveredValue16);
                        break joinrecoveredValue133;
                     }
                  } else {
                     int recoveredValue141 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2019_;
                     int recoveredValue142 = (recoveredValue141 + 1);
                     ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2019_ = recoveredValue142;
                     joinrecoveredValue143: {
               if (recoveredValue16 <= 0) {
                        
                        break joinrecoveredValue143;
                     } else {
                        ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2122_ = ((1 & 1) != 0);
                        
                        break joinrecoveredValue143;
                     }
                     }
                     int recoveredValue146 = 0;
                     recoveredValue148 = (int)(recoveredValue146);
                     break joinrecoveredValue133;
                  }
                  }
                  int recoveredValue149 = recoveredValue17 + (1);
                  int recoveredValue150 = (int)(recoveredValue11);
                  int recoveredValue151 = (int)(recoveredValue12);
                  int recoveredValue152 = (int)(recoveredValue13);
                  int recoveredValue153 = (int)(recoveredValue14);
                  int recoveredValue154 = (int)(recoveredValue128);
                  int recoveredValue155 = (int)(recoveredValue148);
                  int recoveredValue156 = (int)(recoveredValue149);
                  int recoveredValue157 = (int)(recoveredValue149);
                  recoveredValue11 = recoveredValue150;
                  recoveredValue12 = recoveredValue151;
                  recoveredValue13 = recoveredValue152;
                  recoveredValue14 = recoveredValue153;
                  recoveredValue15 = recoveredValue154;
                  recoveredValue16 = recoveredValue155;
                  recoveredValue17 = recoveredValue156;
                  recoveredValue18 = recoveredValue157;
                  continue looprecoveredValue19;
                  }
                  case 37: {
                  int recoveredValue158 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u201C_;
                  int recoveredValue159 = (recoveredValue158 + 1);
                  ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u201C_ = recoveredValue159;
                  int recoveredValue160 = recoveredValue17 + (1);
                  int recoveredValue161 = (int)(recoveredValue11);
                  int recoveredValue162 = (int)(recoveredValue12);
                  int recoveredValue163 = (int)(recoveredValue13);
                  int recoveredValue164 = (int)(recoveredValue14);
                  int recoveredValue165 = (int)(recoveredValue15);
                  int recoveredValue166 = (int)(recoveredValue16);
                  int recoveredValue167 = (int)(recoveredValue160);
                  int recoveredValue168 = (int)(recoveredValue160);
                  recoveredValue11 = recoveredValue161;
                  recoveredValue12 = recoveredValue162;
                  recoveredValue13 = recoveredValue163;
                  recoveredValue14 = recoveredValue164;
                  recoveredValue15 = recoveredValue165;
                  recoveredValue16 = recoveredValue166;
                  recoveredValue17 = recoveredValue167;
                  recoveredValue18 = recoveredValue168;
                  continue looprecoveredValue19;
                  }
                  case 44: {
                  int recoveredValue175;
                  joinrecoveredValue169: {
            if (recoveredValue12 == 0) {
                     recoveredValue175 = (int)(recoveredValue16);
                     break joinrecoveredValue169;
                  } else {
                     int recoveredValue171 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2019_;
                     if (recoveredValue171 <= 0) {
                        recoveredValue175 = (int)(recoveredValue16);
                        break joinrecoveredValue169;
                     } else {
                        int recoveredValue173 = recoveredValue16 + (1);
                        recoveredValue175 = (int)(recoveredValue173);
                        break joinrecoveredValue169;
                     }
                  }
                  }
                  int recoveredValue176 = recoveredValue17 + (1);
                  int recoveredValue177 = (int)(recoveredValue11);
                  int recoveredValue178 = (int)(recoveredValue12);
                  int recoveredValue179 = (int)(recoveredValue13);
                  int recoveredValue180 = (int)(recoveredValue14);
                  int recoveredValue181 = (int)(recoveredValue15);
                  int recoveredValue182 = (int)(recoveredValue175);
                  int recoveredValue183 = (int)(recoveredValue176);
                  int recoveredValue184 = (int)(recoveredValue176);
                  recoveredValue11 = recoveredValue177;
                  recoveredValue12 = recoveredValue178;
                  recoveredValue13 = recoveredValue179;
                  recoveredValue14 = recoveredValue180;
                  recoveredValue15 = recoveredValue181;
                  recoveredValue16 = recoveredValue182;
                  recoveredValue17 = recoveredValue183;
                  recoveredValue18 = recoveredValue184;
                  continue looprecoveredValue19;
                  }
                  case 46: {
                  int recoveredValue185 = 0;
                  int recoveredValue186 = 1;
                  int recoveredValue187 = 0;
                  int recoveredValue188 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2022_;
                  joinrecoveredValue189: {
            if (recoveredValue188 != -1) {
                     
                     break joinrecoveredValue189;
                  } else {
                     ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2022_ = recoveredValue17;
                     
                     break joinrecoveredValue189;
                  }
                  }
                  int recoveredValue192 = recoveredValue17 + (1);
                  int recoveredValue193 = (int)(recoveredValue11);
                  int recoveredValue194 = (int)(recoveredValue185);
                  int recoveredValue195 = (int)(recoveredValue186);
                  int recoveredValue196 = (int)(recoveredValue187);
                  int recoveredValue197 = (int)(recoveredValue15);
                  int recoveredValue198 = (int)(recoveredValue16);
                  int recoveredValue199 = (int)(recoveredValue192);
                  int recoveredValue200 = (int)(recoveredValue192);
                  recoveredValue11 = recoveredValue193;
                  recoveredValue12 = recoveredValue194;
                  recoveredValue13 = recoveredValue195;
                  recoveredValue14 = recoveredValue196;
                  recoveredValue15 = recoveredValue197;
                  recoveredValue16 = recoveredValue198;
                  recoveredValue17 = recoveredValue199;
                  recoveredValue18 = recoveredValue200;
                  continue looprecoveredValue19;
                  }
                  case 69: case 101: {
                  boolean recoveredValue201 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2031_;
                  int recoveredValue226;
                  int recoveredValue227;
                  int recoveredValue228;
                  int recoveredValue229;
                  joinrecoveredValue202: {
            if ((recoveredValue201 ? 1 : 0) == 0) {
                     ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2031_ = ((1 & 1) != 0);
                     int recoveredValue203 = 0;
                     int recoveredValue204 = 0;
                     int recoveredValue205 = 1;
                     int recoveredValue206 = (recoveredValue17 + 1);
                     int recoveredValue207 = (recoveredValue206 - arg1);
                     if (recoveredValue207 >= arg2) {
                        recoveredValue226 = (int)(recoveredValue203);
            recoveredValue227 = (int)(recoveredValue204);
            recoveredValue228 = (int)(recoveredValue205);
            recoveredValue229 = (int)(recoveredValue17);
                        break joinrecoveredValue202;
                     } else {
                        int recoveredValue209 = (recoveredValue17 + 1);
                        char recoveredValue210 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue209));
                        char recoveredValue211 = recoveredValue210;
                        joinrecoveredValue212: {
                  if (recoveredValue210 != 43) {
                           
                           break joinrecoveredValue212;
                        } else {
                           ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2018_ = ((0 & 1) != 0);
                           
                           break joinrecoveredValue212;
                        }
                        }
                        if (recoveredValue211 == 43) {
                           int recoveredValue215 = recoveredValue17 + (1);
                           recoveredValue226 = (int)(recoveredValue203);
            recoveredValue227 = (int)(recoveredValue204);
            recoveredValue228 = (int)(recoveredValue205);
            recoveredValue229 = (int)(recoveredValue215);
                           break joinrecoveredValue202;
                        } else {
                           if (recoveredValue211 != 45) {
                              if (recoveredValue211 == 48) {
                                 recoveredValue226 = (int)(recoveredValue203);
            recoveredValue227 = (int)(recoveredValue204);
            recoveredValue228 = (int)(recoveredValue205);
            recoveredValue229 = (int)(recoveredValue17);
                                 break joinrecoveredValue202;
                              } else {
                                 if (recoveredValue211 == 35) {
                                    recoveredValue226 = (int)(recoveredValue203);
            recoveredValue227 = (int)(recoveredValue204);
            recoveredValue228 = (int)(recoveredValue205);
            recoveredValue229 = (int)(recoveredValue17);
                                    break joinrecoveredValue202;
                                 } else {
                                    ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2031_ = ((0 & 1) != 0);
                                    int recoveredValue219 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2022_;
                                    if (recoveredValue219 >= 0) {
                                       recoveredValue226 = (int)(recoveredValue203);
            recoveredValue227 = (int)(recoveredValue204);
            recoveredValue228 = (int)(recoveredValue205);
            recoveredValue229 = (int)(recoveredValue17);
                                       break joinrecoveredValue202;
                                    } else {
                                       int recoveredValue221 = 1;
                                       recoveredValue226 = (int)(recoveredValue221);
            recoveredValue227 = (int)(recoveredValue204);
            recoveredValue228 = (int)(recoveredValue205);
            recoveredValue229 = (int)(recoveredValue17);
                                       break joinrecoveredValue202;
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue223 = recoveredValue17 + (1);
                              recoveredValue226 = (int)(recoveredValue203);
            recoveredValue227 = (int)(recoveredValue204);
            recoveredValue228 = (int)(recoveredValue205);
            recoveredValue229 = (int)(recoveredValue223);
                              break joinrecoveredValue202;
                           }
                        }
                     }
                  } else {
                     recoveredValue226 = (int)(recoveredValue12);
            recoveredValue227 = (int)(recoveredValue13);
            recoveredValue228 = (int)(recoveredValue14);
            recoveredValue229 = (int)(recoveredValue17);
                     break joinrecoveredValue202;
                  }
                  }
                  int recoveredValue230 = recoveredValue229 + (1);
                  int recoveredValue231 = (int)(recoveredValue11);
                  int recoveredValue232 = (int)(recoveredValue226);
                  int recoveredValue233 = (int)(recoveredValue227);
                  int recoveredValue234 = (int)(recoveredValue228);
                  int recoveredValue235 = (int)(recoveredValue15);
                  int recoveredValue236 = (int)(recoveredValue16);
                  int recoveredValue237 = (int)(recoveredValue230);
                  int recoveredValue238 = (int)(recoveredValue230);
                  recoveredValue11 = recoveredValue231;
                  recoveredValue12 = recoveredValue232;
                  recoveredValue13 = recoveredValue233;
                  recoveredValue14 = recoveredValue234;
                  recoveredValue15 = recoveredValue235;
                  recoveredValue16 = recoveredValue236;
                  recoveredValue17 = recoveredValue237;
                  recoveredValue18 = recoveredValue238;
                  continue looprecoveredValue19;
                  }
                  case 92: {
                  int recoveredValue239 = recoveredValue17 + (1);
                  int recoveredValue240 = recoveredValue239 + (1);
                  int recoveredValue241 = (int)(recoveredValue11);
                  int recoveredValue242 = (int)(recoveredValue12);
                  int recoveredValue243 = (int)(recoveredValue13);
                  int recoveredValue244 = (int)(recoveredValue14);
                  int recoveredValue245 = (int)(recoveredValue15);
                  int recoveredValue246 = (int)(recoveredValue16);
                  int recoveredValue247 = (int)(recoveredValue240);
                  int recoveredValue248 = (int)(recoveredValue240);
                  recoveredValue11 = recoveredValue241;
                  recoveredValue12 = recoveredValue242;
                  recoveredValue13 = recoveredValue243;
                  recoveredValue14 = recoveredValue244;
                  recoveredValue15 = recoveredValue245;
                  recoveredValue16 = recoveredValue246;
                  recoveredValue17 = recoveredValue247;
                  recoveredValue18 = recoveredValue248;
                  continue looprecoveredValue19;
                  }
                  case 8240: {
                  int recoveredValue249 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u00A9_;
                  int recoveredValue250 = (recoveredValue249 + 1);
                  ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u00A9_ = recoveredValue250;
                  int recoveredValue251 = recoveredValue17 + (1);
                  int recoveredValue252 = (int)(recoveredValue11);
                  int recoveredValue253 = (int)(recoveredValue12);
                  int recoveredValue254 = (int)(recoveredValue13);
                  int recoveredValue255 = (int)(recoveredValue14);
                  int recoveredValue256 = (int)(recoveredValue15);
                  int recoveredValue257 = (int)(recoveredValue16);
                  int recoveredValue258 = (int)(recoveredValue251);
                  int recoveredValue259 = (int)(recoveredValue251);
                  recoveredValue11 = recoveredValue252;
                  recoveredValue12 = recoveredValue253;
                  recoveredValue13 = recoveredValue254;
                  recoveredValue14 = recoveredValue255;
                  recoveredValue15 = recoveredValue256;
                  recoveredValue16 = recoveredValue257;
                  recoveredValue17 = recoveredValue258;
                  recoveredValue18 = recoveredValue259;
                  continue looprecoveredValue19;
                  }
                  default: {
                  int recoveredValue260 = recoveredValue17 + (1);
                  int recoveredValue261 = (int)(recoveredValue11);
                  int recoveredValue262 = (int)(recoveredValue12);
                  int recoveredValue263 = (int)(recoveredValue13);
                  int recoveredValue264 = (int)(recoveredValue14);
                  int recoveredValue265 = (int)(recoveredValue15);
                  int recoveredValue266 = (int)(recoveredValue16);
                  int recoveredValue267 = (int)(recoveredValue260);
                  int recoveredValue268 = (int)(recoveredValue260);
                  recoveredValue11 = recoveredValue261;
                  recoveredValue12 = recoveredValue262;
                  recoveredValue13 = recoveredValue263;
                  recoveredValue14 = recoveredValue264;
                  recoveredValue15 = recoveredValue265;
                  recoveredValue16 = recoveredValue266;
                  recoveredValue17 = recoveredValue267;
                  recoveredValue18 = recoveredValue268;
                  continue looprecoveredValue19;
                  }
               }
            } else {
               int recoveredValue269 = recoveredValue17 + (1);
               int recoveredValue270 = (int)(recoveredValue11);
               int recoveredValue271 = (int)(recoveredValue12);
               int recoveredValue272 = (int)(recoveredValue13);
               int recoveredValue273 = (int)(recoveredValue14);
               int recoveredValue274 = (int)(recoveredValue15);
               int recoveredValue275 = (int)(recoveredValue16);
               int recoveredValue276 = (int)(recoveredValue269);
               int recoveredValue277 = (int)(recoveredValue269);
               recoveredValue11 = recoveredValue270;
               recoveredValue12 = recoveredValue271;
               recoveredValue13 = recoveredValue272;
               recoveredValue14 = recoveredValue273;
               recoveredValue15 = recoveredValue274;
               recoveredValue16 = recoveredValue275;
               recoveredValue17 = recoveredValue276;
               recoveredValue18 = recoveredValue277;
               continue looprecoveredValue19;
            }
         }
      }
      }
      int recoveredValue285 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u00B6_;
      joinrecoveredValue286: {
if (recoveredValue285 != 0) {
         ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u203C_ = 0;
         
         break joinrecoveredValue286;
      } else {
         ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2031_ = ((0 & 1) != 0);
         
         break joinrecoveredValue286;
      }
      }
      int recoveredValue289 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2020_;
      joinrecoveredValue290: {
if (recoveredValue289 != 0) {
         
         break joinrecoveredValue290;
      } else {
         ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2022_ = -1;
         
         break joinrecoveredValue290;
      }
      }
      int recoveredValue293 = ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2026_;
      int recoveredValue294 = (recoveredValue283 * 3);
      int recoveredValue295 = (recoveredValue293 + recoveredValue294);
      ((com.spire.presentation.packages.sprswda)(recoveredValue7)).spr_u2026_ = recoveredValue295;
      return (com.spire.presentation.packages.sprswda)(recoveredValue7);
   }

      public java.lang.String spr_u2513__u215E_(java.lang.String arg0, int arg1, int arg2, com.spire.presentation.packages.sprxija arg3, boolean arg4, com.spire.presentation.packages.sprghha arg5, com.spire.presentation.packages.sprghha arg6, com.spire.presentation.packages.sprghha arg7) {
      com.spire.presentation.packages.sprghha recoveredValue1 = new com.spire.presentation.packages.sprghha();
      com.spire.presentation.packages.sprghha recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = 1;
      int recoveredValue5 = 0;
      int recoveredValue6 = 0;
      int recoveredValue7 = 0;
      int recoveredValue8 = 0;
      int[] recoveredValue9 = ((com.spire.presentation.packages.sprxija)(arg3)).spr_u2524__u232B__uFEFF__u2014_();
      int[] recoveredValue10 = recoveredValue9;
      java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprxija)(arg3)).spr_u2102__u232B__uFEFF__u2014_();
      java.lang.String recoveredValue12 = recoveredValue11;
      int recoveredValue13 = 0;
      int recoveredValue14 = 0;
      int recoveredValue15 = 0;
      int recoveredValue16 = 0;
      int recoveredValue17 = 0;
      boolean recoveredValue18 = ((com.spire.presentation.packages.sprswda)(this)).spr_u2122_;
      int recoveredValue89;
      int recoveredValue90;
      int recoveredValue91;
      int recoveredValue92;
      int recoveredValue93;
      joinrecoveredValue19: {
if ((recoveredValue18 ? 1 : 0) == 0) {
         ((com.spire.presentation.packages.sprswda)(this)).spr_u2122_ = ((0 & 1) != 0);
         recoveredValue89 = (int)(recoveredValue13);
recoveredValue90 = (int)(recoveredValue14);
recoveredValue91 = (int)(recoveredValue15);
recoveredValue92 = (int)(recoveredValue16);
recoveredValue93 = (int)(recoveredValue17);
         break joinrecoveredValue19;
      } else {
         int recoveredValue21 = recoveredValue10.length;
         if (recoveredValue21 <= 0) {
            ((com.spire.presentation.packages.sprswda)(this)).spr_u2122_ = ((0 & 1) != 0);
            recoveredValue89 = (int)(recoveredValue13);
recoveredValue90 = (int)(recoveredValue14);
recoveredValue91 = (int)(recoveredValue15);
recoveredValue92 = (int)(recoveredValue16);
recoveredValue93 = (int)(recoveredValue17);
            break joinrecoveredValue19;
         } else {
            int recoveredValue23 = ((com.spire.presentation.packages.sprghha)(arg5)).spr_u2031__u2013_();
            int recoveredValue24 = recoveredValue23;
            int recoveredValue25 = 0;
            int recoveredValue27 = (int)(recoveredValue14);
            int recoveredValue28 = (int)(recoveredValue15);
            int recoveredValue29 = (int)(recoveredValue25);
            int recoveredValue30 = (int)(0);
            int recoveredValue46;
            int recoveredValue47;
            int recoveredValue48;
            loopExitrecoveredValue26: {
      looprecoveredValue31: while (true) {
               int recoveredValue32 = recoveredValue10.length;
               if (recoveredValue30 >= recoveredValue32) {
                  recoveredValue46 = (int)(recoveredValue27);
      recoveredValue47 = (int)(recoveredValue28);
      recoveredValue48 = (int)(recoveredValue29);
                  break loopExitrecoveredValue26;
               } else {
                  int recoveredValue34 = recoveredValue10[recoveredValue29];
                  int recoveredValue35 = (recoveredValue27 + recoveredValue34);
                  if (recoveredValue35 > recoveredValue24) {
                     recoveredValue46 = (int)(recoveredValue27);
      recoveredValue47 = (int)(recoveredValue28);
      recoveredValue48 = (int)(recoveredValue29);
                     break loopExitrecoveredValue26;
                  } else {
                     int recoveredValue37 = recoveredValue29;
                     int recoveredValue38 = recoveredValue29 + (1);
                     int recoveredValue39 = recoveredValue10[recoveredValue29];
                     int recoveredValue40 = (recoveredValue27 + recoveredValue39);
                     int recoveredValue41 = recoveredValue40;
                     int recoveredValue42 = (int)(recoveredValue41);
                     int recoveredValue43 = (int)(recoveredValue37);
                     int recoveredValue44 = (int)(recoveredValue38);
                     int recoveredValue45 = (int)(recoveredValue38);
                     recoveredValue27 = recoveredValue42;
                     recoveredValue28 = recoveredValue43;
                     recoveredValue29 = recoveredValue44;
                     recoveredValue30 = recoveredValue45;
                     continue looprecoveredValue31;
                  }
               }
            }
            }
            int recoveredValue49 = recoveredValue10[recoveredValue47];
            int recoveredValue50 = recoveredValue49;
            int recoveredValue55;
            joinrecoveredValue51: {
      if (recoveredValue24 <= recoveredValue46) {
               recoveredValue55 = (int)(0);
               break joinrecoveredValue51;
            } else {
               int recoveredValue53 = (recoveredValue24 - recoveredValue46);
               recoveredValue55 = (int)(recoveredValue53);
               break joinrecoveredValue51;
            }
            }
            int recoveredValue56 = recoveredValue55;
            int recoveredValue76;
            int recoveredValue77;
            joinrecoveredValue57: {
      if (recoveredValue50 != 0) {
               recoveredValue76 = (int)(recoveredValue47);
      recoveredValue77 = (int)(recoveredValue50);
               break joinrecoveredValue57;
            } else {
               int recoveredValue59 = (int)(recoveredValue47);
               int recoveredValue60 = (int)(recoveredValue47);
               looprecoveredValue61: while (true) {
                  joinrecoveredValue62: {
            if (recoveredValue60 < 0) {
                     
                     break joinrecoveredValue62;
                  } else {
                     int recoveredValue64 = recoveredValue10[recoveredValue59];
                     if (recoveredValue64 != 0) {
                        
                        break joinrecoveredValue62;
                     } else {
                        int recoveredValue66 = recoveredValue59 + (-1);
                        int recoveredValue67 = (int)(recoveredValue66);
                        int recoveredValue68 = (int)(recoveredValue66);
                        recoveredValue59 = recoveredValue67;
                        recoveredValue60 = recoveredValue68;
                        continue looprecoveredValue61;
                     }
                  }
                  }
                  int recoveredValue73;
                  joinrecoveredValue69: {
            if (recoveredValue56 <= 0) {
                     int recoveredValue70 = recoveredValue10[recoveredValue59];
                     recoveredValue73 = (int)(recoveredValue70);
                     break joinrecoveredValue69;
                  } else {
                     recoveredValue73 = (int)(recoveredValue56);
                     break joinrecoveredValue69;
                  }
                  }
                  int recoveredValue74 = recoveredValue73;
                  recoveredValue76 = (int)(recoveredValue59);
      recoveredValue77 = (int)(recoveredValue74);
                  break joinrecoveredValue57;
               }
            }
            }
            if (recoveredValue56 != 0) {
               int recoveredValue78 = (recoveredValue56 / recoveredValue77);
               int recoveredValue79 = (recoveredValue76 + recoveredValue78);
               int recoveredValue80 = recoveredValue79;
               int recoveredValue81 = (recoveredValue56 % recoveredValue77);
               int recoveredValue82 = recoveredValue81;
               if (recoveredValue81 != 0) {
                  int recoveredValue83 = recoveredValue80 + (1);
                  recoveredValue89 = (int)(recoveredValue24);
recoveredValue90 = (int)(recoveredValue46);
recoveredValue91 = (int)(recoveredValue83);
recoveredValue92 = (int)(recoveredValue82);
recoveredValue93 = (int)(recoveredValue77);
                  break joinrecoveredValue19;
               } else {
                  int recoveredValue85 = recoveredValue77;
                  recoveredValue89 = (int)(recoveredValue24);
recoveredValue90 = (int)(recoveredValue46);
recoveredValue91 = (int)(recoveredValue80);
recoveredValue92 = (int)(recoveredValue85);
recoveredValue93 = (int)(recoveredValue77);
                  break joinrecoveredValue19;
               }
            } else {
               int recoveredValue87 = recoveredValue77;
               recoveredValue89 = (int)(recoveredValue24);
recoveredValue90 = (int)(recoveredValue46);
recoveredValue91 = (int)(recoveredValue76);
recoveredValue92 = (int)(recoveredValue87);
recoveredValue93 = (int)(recoveredValue77);
               break joinrecoveredValue19;
            }
         }
      }
      }
      int recoveredValue94 = arg1;
      com.spire.presentation.packages.sprghha recoveredValue96 = (com.spire.presentation.packages.sprghha)(arg7);
      int recoveredValue97 = (int)(recoveredValue3);
      int recoveredValue98 = (int)(recoveredValue4);
      int recoveredValue99 = (int)(recoveredValue5);
      int recoveredValue100 = (int)(recoveredValue6);
      int recoveredValue101 = (int)(recoveredValue7);
      int recoveredValue102 = (int)(recoveredValue8);
      int recoveredValue103 = (int)(recoveredValue89);
      int recoveredValue104 = (int)(recoveredValue91);
      int recoveredValue105 = (int)(recoveredValue92);
      int recoveredValue106 = (int)(recoveredValue93);
      int recoveredValue107 = (int)(recoveredValue94);
      int recoveredValue108 = (int)(arg1);
      com.spire.presentation.packages.sprghha recoveredValue621;
      int recoveredValue622;
      int recoveredValue623;
      int recoveredValue624;
      int recoveredValue625;
      int recoveredValue626;
      int recoveredValue627;
      int recoveredValue628;
      int recoveredValue629;
      int recoveredValue630;
      int recoveredValue631;
      int recoveredValue632;
      loopExitrecoveredValue95: {
looprecoveredValue109: while (true) {
         int recoveredValue110 = (recoveredValue108 - arg1);
         if (recoveredValue110 >= arg2) {
            recoveredValue621 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
recoveredValue622 = (int)(recoveredValue97);
recoveredValue623 = (int)(recoveredValue98);
recoveredValue624 = (int)(recoveredValue99);
recoveredValue625 = (int)(recoveredValue100);
recoveredValue626 = (int)(recoveredValue101);
recoveredValue627 = (int)(recoveredValue102);
recoveredValue628 = (int)(recoveredValue103);
recoveredValue629 = (int)(recoveredValue104);
recoveredValue630 = (int)(recoveredValue105);
recoveredValue631 = (int)(recoveredValue106);
recoveredValue632 = (int)(recoveredValue107);
            break loopExitrecoveredValue95;
         } else {
            char recoveredValue112 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue107));
            char recoveredValue113 = recoveredValue112;
            com.spire.presentation.packages.sprghha recoveredValue595;
            int recoveredValue596;
            int recoveredValue597;
            int recoveredValue598;
            int recoveredValue599;
            int recoveredValue600;
            int recoveredValue601;
            int recoveredValue602;
            int recoveredValue603;
            int recoveredValue604;
            int recoveredValue605;
            int recoveredValue606;
            joinrecoveredValue114: {
      if (recoveredValue112 != recoveredValue97) {
               if (recoveredValue97 == 0) {
                  switch ((int)(recoveredValue113)) {
                     case 34: case 39: {
                     com.spire.presentation.packages.sprghha recoveredValue115 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
                     int recoveredValue116 = (int)(recoveredValue97);
                     int recoveredValue117 = (int)(recoveredValue98);
                     int recoveredValue118 = (int)(recoveredValue99);
                     int recoveredValue119 = (int)(recoveredValue100);
                     int recoveredValue120 = (int)(recoveredValue101);
                     int recoveredValue121 = (int)(recoveredValue102);
                     int recoveredValue122 = (int)(recoveredValue103);
                     int recoveredValue123 = (int)(recoveredValue104);
                     int recoveredValue124 = (int)(recoveredValue105);
                     int recoveredValue125 = (int)(recoveredValue106);
                     int recoveredValue126 = (int)(recoveredValue107);
                     int recoveredValue127 = (int)(recoveredValue113);
                     looprecoveredValue128: while (true) {
                        if (recoveredValue127 == 34) {
                           char recoveredValue129 = recoveredValue113;
                           recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue115);
      recoveredValue596 = (int)(recoveredValue129);
      recoveredValue597 = (int)(recoveredValue117);
      recoveredValue598 = (int)(recoveredValue118);
      recoveredValue599 = (int)(recoveredValue119);
      recoveredValue600 = (int)(recoveredValue120);
      recoveredValue601 = (int)(recoveredValue121);
      recoveredValue602 = (int)(recoveredValue122);
      recoveredValue603 = (int)(recoveredValue123);
      recoveredValue604 = (int)(recoveredValue124);
      recoveredValue605 = (int)(recoveredValue125);
      recoveredValue606 = (int)(recoveredValue126);
                           break joinrecoveredValue114;
                        } else {
                           if (recoveredValue113 != 39) {
                              recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue115);
      recoveredValue596 = (int)(recoveredValue116);
      recoveredValue597 = (int)(recoveredValue117);
      recoveredValue598 = (int)(recoveredValue118);
      recoveredValue599 = (int)(recoveredValue119);
      recoveredValue600 = (int)(recoveredValue120);
      recoveredValue601 = (int)(recoveredValue121);
      recoveredValue602 = (int)(recoveredValue122);
      recoveredValue603 = (int)(recoveredValue123);
      recoveredValue604 = (int)(recoveredValue124);
      recoveredValue605 = (int)(recoveredValue125);
      recoveredValue606 = (int)(recoveredValue126);
                              break joinrecoveredValue114;
                           } else {
                              char recoveredValue132 = recoveredValue113;
                              recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue115);
      recoveredValue596 = (int)(recoveredValue132);
      recoveredValue597 = (int)(recoveredValue117);
      recoveredValue598 = (int)(recoveredValue118);
      recoveredValue599 = (int)(recoveredValue119);
      recoveredValue600 = (int)(recoveredValue120);
      recoveredValue601 = (int)(recoveredValue121);
      recoveredValue602 = (int)(recoveredValue122);
      recoveredValue603 = (int)(recoveredValue123);
      recoveredValue604 = (int)(recoveredValue124);
      recoveredValue605 = (int)(recoveredValue125);
      recoveredValue606 = (int)(recoveredValue126);
                              break joinrecoveredValue114;
                           }
                        }
                     }
                     }
                     case 35: case 48: {
                     if (recoveredValue98 == 0) {
                        if (recoveredValue99 == 0) {
                           com.spire.presentation.packages.sprghha recoveredValue134 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue113));
                           recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                           break joinrecoveredValue114;
                        } else {
                           int recoveredValue136 = ((com.spire.presentation.packages.sprghha)(arg6)).spr_u2031__u2013_();
                           if (recoveredValue102 >= recoveredValue136) {
                              recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                              break joinrecoveredValue114;
                           } else {
                              char recoveredValue138 = ((com.spire.presentation.packages.sprghha)(arg6)).spr_u2326__u21C7__uFEFF__u2014_((int)(recoveredValue102));
                              com.spire.presentation.packages.sprghha recoveredValue139 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue138));
                              int recoveredValue140 = recoveredValue102 + (1);
                              recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue140);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                              break joinrecoveredValue114;
                           }
                        }
                     } else {
                        int recoveredValue142 = ((com.spire.presentation.packages.sprswda)(this)).spr_u2019_;
                        int recoveredValue143 = recoveredValue100 + (1);
                        int recoveredValue144 = (recoveredValue142 - recoveredValue143);
                        int recoveredValue145 = ((com.spire.presentation.packages.sprghha)(arg5)).spr_u2031__u2013_();
                        int recoveredValue146 = (recoveredValue145 + recoveredValue101);
                        if (recoveredValue144 < recoveredValue146) {
                           int recoveredValue147 = (int)(recoveredValue101);
                           int recoveredValue148 = (int)(recoveredValue103);
                           int recoveredValue149 = (int)(recoveredValue105);
                           looprecoveredValue150: while (true) {
                              int recoveredValue151 = (int)(recoveredValue147);
                              int recoveredValue152 = (int)(recoveredValue148);
                              int recoveredValue153 = (int)(recoveredValue104);
                              int recoveredValue154 = (int)(recoveredValue149);
                              int recoveredValue155 = (int)(recoveredValue106);
                              com.spire.presentation.packages.sprswda recoveredValue156 = (com.spire.presentation.packages.sprswda)(this);
                              looprecoveredValue157: while (true) {
                                 int recoveredValue158 = ((com.spire.presentation.packages.sprswda)(recoveredValue156)).spr_u2019_;
                                 int recoveredValue159 = (recoveredValue158 - recoveredValue143);
                                 int recoveredValue160 = (recoveredValue159 + recoveredValue151);
                                 int recoveredValue161 = ((com.spire.presentation.packages.sprghha)(arg5)).spr_u2031__u2013_();
                                 if (recoveredValue160 >= recoveredValue161) {
                                    recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue143);
      recoveredValue600 = (int)(recoveredValue151);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue152);
      recoveredValue603 = (int)(recoveredValue153);
      recoveredValue604 = (int)(recoveredValue154);
      recoveredValue605 = (int)(recoveredValue155);
      recoveredValue606 = (int)(recoveredValue107);
                                    break joinrecoveredValue114;
                                 } else {
                                    char recoveredValue163 = ((com.spire.presentation.packages.sprghha)(arg5)).spr_u2326__u21C7__uFEFF__u2014_((int)(recoveredValue151));
                                    com.spire.presentation.packages.sprghha recoveredValue164 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue163));
                                    int recoveredValue165 = recoveredValue151 + (1);
                                    boolean recoveredValue166 = ((com.spire.presentation.packages.sprswda)(this)).spr_u2122_;
                                    if ((recoveredValue166 ? 1 : 0) == 0) {
                                       int recoveredValue167 = (int)(recoveredValue165);
                                       int recoveredValue168 = (int)(recoveredValue152);
                                       int recoveredValue169 = (int)(recoveredValue154);
                                       recoveredValue147 = recoveredValue167;
                                       recoveredValue148 = recoveredValue168;
                                       recoveredValue149 = recoveredValue169;
                                       continue looprecoveredValue150;
                                    } else {
                                       int recoveredValue170 = recoveredValue152 + (-1);
                                       if (recoveredValue170 <= 0) {
                                          int recoveredValue171 = (int)(recoveredValue165);
                                          int recoveredValue172 = (int)(recoveredValue170);
                                          int recoveredValue173 = (int)(recoveredValue154);
                                          recoveredValue147 = recoveredValue171;
                                          recoveredValue148 = recoveredValue172;
                                          recoveredValue149 = recoveredValue173;
                                          continue looprecoveredValue150;
                                       } else {
                                          int recoveredValue174 = recoveredValue154 + (-1);
                                          if (recoveredValue174 != 0) {
                                             int recoveredValue175 = (int)(recoveredValue165);
                                             int recoveredValue176 = (int)(recoveredValue170);
                                             int recoveredValue177 = (int)(recoveredValue174);
                                             recoveredValue147 = recoveredValue175;
                                             recoveredValue148 = recoveredValue176;
                                             recoveredValue149 = recoveredValue177;
                                             continue looprecoveredValue150;
                                          } else {
                                             int recoveredValue178 = recoveredValue153 + (-1);
                                             com.spire.presentation.packages.sprghha recoveredValue179 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue12));
                                             int recoveredValue180 = recoveredValue10.length;
                                             int recoveredValue187;
                                             joinrecoveredValue181: {
                                       if (recoveredValue178 >= recoveredValue180) {
                                                recoveredValue187 = (int)(recoveredValue155);
                                                break joinrecoveredValue181;
                                             } else {
                                                if (recoveredValue178 < 0) {
                                                   recoveredValue187 = (int)(recoveredValue155);
                                                   break joinrecoveredValue181;
                                                } else {
                                                   int recoveredValue184 = recoveredValue10[recoveredValue178];
                                                   int recoveredValue185 = recoveredValue184;
                                                   recoveredValue187 = (int)(recoveredValue185);
                                                   break joinrecoveredValue181;
                                                }
                                             }
                                             }
                                             int recoveredValue188 = recoveredValue187;
                                             int recoveredValue189 = (int)(recoveredValue165);
                                             int recoveredValue190 = (int)(recoveredValue170);
                                             int recoveredValue191 = (int)(recoveredValue178);
                                             int recoveredValue192 = (int)(recoveredValue188);
                                             int recoveredValue193 = (int)(recoveredValue187);
                                             com.spire.presentation.packages.sprswda recoveredValue194 = (com.spire.presentation.packages.sprswda)(this);
                                             recoveredValue151 = recoveredValue189;
                                             recoveredValue152 = recoveredValue190;
                                             recoveredValue153 = recoveredValue191;
                                             recoveredValue154 = recoveredValue192;
                                             recoveredValue155 = recoveredValue193;
                                             recoveredValue156 = recoveredValue194;
                                             continue looprecoveredValue157;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           if (recoveredValue113 != 48) {
                              recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue143);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                              break joinrecoveredValue114;
                           } else {
                              int recoveredValue196 = (int)(recoveredValue101);
                              int recoveredValue197 = (int)(recoveredValue103);
                              int recoveredValue198 = (int)(recoveredValue105);
                              looprecoveredValue199: while (true) {
                                 int recoveredValue200 = (int)(recoveredValue196);
                                 int recoveredValue201 = (int)(recoveredValue197);
                                 int recoveredValue202 = (int)(recoveredValue104);
                                 int recoveredValue203 = (int)(recoveredValue198);
                                 int recoveredValue204 = (int)(recoveredValue106);
                                 com.spire.presentation.packages.sprswda recoveredValue205 = (com.spire.presentation.packages.sprswda)(this);
                                 looprecoveredValue206: while (true) {
                                    int recoveredValue207 = ((com.spire.presentation.packages.sprswda)(recoveredValue205)).spr_u2019_;
                                    int recoveredValue208 = (recoveredValue207 - recoveredValue143);
                                    int recoveredValue209 = (recoveredValue208 + recoveredValue200);
                                    int recoveredValue210 = ((com.spire.presentation.packages.sprghha)(arg5)).spr_u2031__u2013_();
                                    if (recoveredValue209 >= recoveredValue210) {
                                       recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue143);
      recoveredValue600 = (int)(recoveredValue200);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue201);
      recoveredValue603 = (int)(recoveredValue202);
      recoveredValue604 = (int)(recoveredValue203);
      recoveredValue605 = (int)(recoveredValue204);
      recoveredValue606 = (int)(recoveredValue107);
                                       break joinrecoveredValue114;
                                    } else {
                                       char recoveredValue212 = ((com.spire.presentation.packages.sprghha)(arg5)).spr_u2326__u21C7__uFEFF__u2014_((int)(recoveredValue200));
                                       com.spire.presentation.packages.sprghha recoveredValue213 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue212));
                                       int recoveredValue214 = recoveredValue200 + (1);
                                       boolean recoveredValue215 = ((com.spire.presentation.packages.sprswda)(this)).spr_u2122_;
                                       if ((recoveredValue215 ? 1 : 0) == 0) {
                                          int recoveredValue216 = (int)(recoveredValue214);
                                          int recoveredValue217 = (int)(recoveredValue201);
                                          int recoveredValue218 = (int)(recoveredValue203);
                                          recoveredValue196 = recoveredValue216;
                                          recoveredValue197 = recoveredValue217;
                                          recoveredValue198 = recoveredValue218;
                                          continue looprecoveredValue199;
                                       } else {
                                          int recoveredValue219 = recoveredValue201 + (-1);
                                          if (recoveredValue219 <= 0) {
                                             int recoveredValue220 = (int)(recoveredValue214);
                                             int recoveredValue221 = (int)(recoveredValue219);
                                             int recoveredValue222 = (int)(recoveredValue203);
                                             recoveredValue196 = recoveredValue220;
                                             recoveredValue197 = recoveredValue221;
                                             recoveredValue198 = recoveredValue222;
                                             continue looprecoveredValue199;
                                          } else {
                                             int recoveredValue223 = recoveredValue203 + (-1);
                                             if (recoveredValue223 != 0) {
                                                int recoveredValue224 = (int)(recoveredValue214);
                                                int recoveredValue225 = (int)(recoveredValue219);
                                                int recoveredValue226 = (int)(recoveredValue223);
                                                recoveredValue196 = recoveredValue224;
                                                recoveredValue197 = recoveredValue225;
                                                recoveredValue198 = recoveredValue226;
                                                continue looprecoveredValue199;
                                             } else {
                                                int recoveredValue227 = recoveredValue202 + (-1);
                                                com.spire.presentation.packages.sprghha recoveredValue228 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue12));
                                                int recoveredValue229 = recoveredValue10.length;
                                                int recoveredValue236;
                                                joinrecoveredValue230: {
                                          if (recoveredValue227 >= recoveredValue229) {
                                                   recoveredValue236 = (int)(recoveredValue204);
                                                   break joinrecoveredValue230;
                                                } else {
                                                   if (recoveredValue227 < 0) {
                                                      recoveredValue236 = (int)(recoveredValue204);
                                                      break joinrecoveredValue230;
                                                   } else {
                                                      int recoveredValue233 = recoveredValue10[recoveredValue227];
                                                      int recoveredValue234 = recoveredValue233;
                                                      recoveredValue236 = (int)(recoveredValue234);
                                                      break joinrecoveredValue230;
                                                   }
                                                }
                                                }
                                                int recoveredValue237 = recoveredValue236;
                                                int recoveredValue238 = (int)(recoveredValue214);
                                                int recoveredValue239 = (int)(recoveredValue219);
                                                int recoveredValue240 = (int)(recoveredValue227);
                                                int recoveredValue241 = (int)(recoveredValue237);
                                                int recoveredValue242 = (int)(recoveredValue236);
                                                com.spire.presentation.packages.sprswda recoveredValue243 = (com.spire.presentation.packages.sprswda)(this);
                                                recoveredValue200 = recoveredValue238;
                                                recoveredValue201 = recoveredValue239;
                                                recoveredValue202 = recoveredValue240;
                                                recoveredValue203 = recoveredValue241;
                                                recoveredValue204 = recoveredValue242;
                                                recoveredValue205 = recoveredValue243;
                                                continue looprecoveredValue206;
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
                     case 37: {
                     java.lang.String recoveredValue244 = ((com.spire.presentation.packages.sprxija)(arg3)).spr_u2159__u232B__uFEFF__u2014_();
                     com.spire.presentation.packages.sprghha recoveredValue245 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue244));
                     recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                     break joinrecoveredValue114;
                     }
                     case 44: {
                     recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                     break joinrecoveredValue114;
                     }
                     case 46: {
                     int recoveredValue248 = ((com.spire.presentation.packages.sprswda)(this)).spr_u2022_;
                     int recoveredValue273;
                     joinrecoveredValue249: {
               if (recoveredValue248 != recoveredValue107) {
                        recoveredValue273 = (int)(recoveredValue101);
                        break joinrecoveredValue249;
                     } else {
                        int recoveredValue251 = ((com.spire.presentation.packages.sprswda)(this)).spr_u2020_;
                        int recoveredValue267;
                        joinrecoveredValue252: {
                  if (recoveredValue251 <= 0) {
                           recoveredValue267 = (int)(recoveredValue101);
                           break joinrecoveredValue252;
                        } else {
                           int recoveredValue255 = (int)(recoveredValue101);
                           int recoveredValue256 = (int)(recoveredValue101);
                           int recoveredValue265;
                           loopExitrecoveredValue254: {
                     looprecoveredValue257: while (true) {
                              int recoveredValue258 = ((com.spire.presentation.packages.sprghha)(arg5)).spr_u2031__u2013_();
                              if (recoveredValue256 >= recoveredValue258) {
                                 recoveredValue265 = (int)(recoveredValue255);
                                 break loopExitrecoveredValue254;
                              } else {
                                 char recoveredValue260 = ((com.spire.presentation.packages.sprghha)(arg5)).spr_u2326__u21C7__uFEFF__u2014_((int)(recoveredValue255));
                                 com.spire.presentation.packages.sprghha recoveredValue261 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue260));
                                 int recoveredValue262 = recoveredValue255 + (1);
                                 int recoveredValue263 = (int)(recoveredValue262);
                                 int recoveredValue264 = (int)(recoveredValue262);
                                 recoveredValue255 = recoveredValue263;
                                 recoveredValue256 = recoveredValue264;
                                 continue looprecoveredValue257;
                              }
                           }
                           }
                           recoveredValue267 = (int)(recoveredValue265);
                           break joinrecoveredValue252;
                        }
                        }
                        int recoveredValue268 = ((com.spire.presentation.packages.sprghha)(arg6)).spr_u2031__u2013_();
                        if (recoveredValue268 <= 0) {
                           recoveredValue273 = (int)(recoveredValue267);
                           break joinrecoveredValue249;
                        } else {
                           java.lang.String recoveredValue270 = ((com.spire.presentation.packages.sprxija)(arg3)).spr_u233C__u232C__uFEFF__u2014_();
                           com.spire.presentation.packages.sprghha recoveredValue271 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue270));
                           recoveredValue273 = (int)(recoveredValue267);
                           break joinrecoveredValue249;
                        }
                     }
                     }
                     int recoveredValue274 = 0;
                     int recoveredValue275 = 1;
                     recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue274);
      recoveredValue598 = (int)(recoveredValue275);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue273);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                     break joinrecoveredValue114;
                     }
                     case 69: case 101: {
                     if (recoveredValue96 == null) {
                        com.spire.presentation.packages.sprghha recoveredValue277 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue113));
                        recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                        break joinrecoveredValue114;
                     } else {
                        boolean recoveredValue279 = ((com.spire.presentation.packages.sprswda)(this)).spr_u2031_;
                        if ((recoveredValue279 ? 1 : 0) != 0) {
                           int recoveredValue280 = 1;
                           int recoveredValue281 = 0;
                           int recoveredValue282 = (recoveredValue107 + 1);
                           int recoveredValue283 = recoveredValue282;
                           int recoveredValue284 = (int)(recoveredValue280);
                           int recoveredValue285 = (int)(recoveredValue281);
                           int recoveredValue286 = (int)(recoveredValue283);
                           int recoveredValue287 = (int)(recoveredValue282);
                           looprecoveredValue288: while (true) {
                              int recoveredValue289 = (recoveredValue287 - arg1);
                              int recoveredValue318;
                              int recoveredValue319;
                              joinrecoveredValue290: {
                        if (recoveredValue289 >= arg2) {
                                 recoveredValue318 = (int)(recoveredValue284);
                        recoveredValue319 = (int)(recoveredValue284);
                                 break joinrecoveredValue290;
                              } else {
                                 char recoveredValue292 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue286));
                                 if (recoveredValue292 != 48) {
                                    int recoveredValue293 = (recoveredValue107 + 1);
                                    if (recoveredValue286 != recoveredValue293) {
                                       if (recoveredValue285 != 0) {
                                          recoveredValue318 = (int)(recoveredValue284);
                        recoveredValue319 = (int)(recoveredValue284);
                                          break joinrecoveredValue290;
                                       } else {
                                          int recoveredValue295 = 0;
                                          recoveredValue318 = (int)(recoveredValue295);
                        recoveredValue319 = (int)(0);
                                          break joinrecoveredValue290;
                                       }
                                    } else {
                                       char recoveredValue297 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue286));
                                       if (recoveredValue297 == 43) {
                                          int recoveredValue298 = recoveredValue286 + (1);
                                          int recoveredValue299 = (int)(recoveredValue284);
                                          int recoveredValue300 = (int)(recoveredValue285);
                                          int recoveredValue301 = (int)(recoveredValue298);
                                          int recoveredValue302 = (int)(recoveredValue298);
                                          recoveredValue284 = recoveredValue299;
                                          recoveredValue285 = recoveredValue300;
                                          recoveredValue286 = recoveredValue301;
                                          recoveredValue287 = recoveredValue302;
                                          continue looprecoveredValue288;
                                       } else {
                                          char recoveredValue303 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue286));
                                          if (recoveredValue303 != 45) {
                                             if (recoveredValue285 != 0) {
                                                recoveredValue318 = (int)(recoveredValue284);
                        recoveredValue319 = (int)(recoveredValue284);
                                                break joinrecoveredValue290;
                                             } else {
                                                int recoveredValue305 = 0;
                                                recoveredValue318 = (int)(recoveredValue305);
                        recoveredValue319 = (int)(0);
                                                break joinrecoveredValue290;
                                             }
                                          } else {
                                             int recoveredValue307 = recoveredValue286 + (1);
                                             int recoveredValue308 = (int)(recoveredValue284);
                                             int recoveredValue309 = (int)(recoveredValue285);
                                             int recoveredValue310 = (int)(recoveredValue307);
                                             int recoveredValue311 = (int)(recoveredValue307);
                                             recoveredValue284 = recoveredValue308;
                                             recoveredValue285 = recoveredValue309;
                                             recoveredValue286 = recoveredValue310;
                                             recoveredValue287 = recoveredValue311;
                                             continue looprecoveredValue288;
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue312 = 1;
                                    int recoveredValue313 = recoveredValue286 + (1);
                                    int recoveredValue314 = (int)(recoveredValue284);
                                    int recoveredValue315 = (int)(recoveredValue312);
                                    int recoveredValue316 = (int)(recoveredValue313);
                                    int recoveredValue317 = (int)(recoveredValue313);
                                    recoveredValue284 = recoveredValue314;
                                    recoveredValue285 = recoveredValue315;
                                    recoveredValue286 = recoveredValue316;
                                    recoveredValue287 = recoveredValue317;
                                    continue looprecoveredValue288;
                                 }
                              }
                              }
                              if (recoveredValue319 == 0) {
                                 com.spire.presentation.packages.sprghha recoveredValue320 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue113));
                                 recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                                 break joinrecoveredValue114;
                              } else {
                                 int recoveredValue322 = (recoveredValue286 - 1);
                                 int recoveredValue323 = recoveredValue322;
                                 int recoveredValue324 = ((com.spire.presentation.packages.sprswda)(this)).spr_u2022_;
                                 int recoveredValue328;
                                 joinrecoveredValue325: {
                           if (recoveredValue324 >= 0) {
                                    recoveredValue328 = (int)(0);
                                    break joinrecoveredValue325;
                                 } else {
                                    recoveredValue328 = (int)(1);
                                    break joinrecoveredValue325;
                                 }
                                 }
                                 int recoveredValue329 = recoveredValue328;
                                 int recoveredValue333;
                                 joinrecoveredValue330: {
                           if (recoveredValue329 != 0) {
                                    recoveredValue333 = (int)(0);
                                    break joinrecoveredValue330;
                                 } else {
                                    recoveredValue333 = (int)(1);
                                    break joinrecoveredValue330;
                                 }
                                 }
                                 int recoveredValue334 = recoveredValue333;
                                 com.spire.presentation.packages.sprghha recoveredValue335 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue113));
                                 com.spire.presentation.packages.sprghha recoveredValue336 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u2526__u21C7__uFEFF__u2014_((java.lang.Object)(recoveredValue96));
                                 java.lang.Object recoveredValue337 = null;
                                 recoveredValue595 = (com.spire.presentation.packages.sprghha)((com.spire.presentation.packages.sprghha)(recoveredValue337));
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue329);
      recoveredValue598 = (int)(recoveredValue334);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue323);
                                 break joinrecoveredValue114;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprghha recoveredValue339 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue113));
                           recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                           break joinrecoveredValue114;
                        }
                     }
                     }
                     case 92: {
                     int recoveredValue341 = recoveredValue107 + (1);
                     int recoveredValue342 = (recoveredValue341 - arg1);
                     if (recoveredValue342 >= arg2) {
                        recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue341);
                        break joinrecoveredValue114;
                     } else {
                        char recoveredValue344 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue341));
                        com.spire.presentation.packages.sprghha recoveredValue345 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue344));
                        recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue341);
                        break joinrecoveredValue114;
                     }
                     }
                     case 8240: {
                     java.lang.String recoveredValue347 = ((com.spire.presentation.packages.sprxija)(arg3)).spr_u244A__u232C__uFEFF__u2014_();
                     com.spire.presentation.packages.sprghha recoveredValue348 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue347));
                     recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                     break joinrecoveredValue114;
                     }
                     default: {
                     com.spire.presentation.packages.sprghha recoveredValue350 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue113));
                     recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                     break joinrecoveredValue114;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprghha recoveredValue352 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue113));
                  recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                  break joinrecoveredValue114;
               }
            } else {
               if (recoveredValue113 == 0) {
                  if (recoveredValue97 == 0) {
                     switch ((int)(recoveredValue113)) {
                        case 34: case 39: {
                        com.spire.presentation.packages.sprghha recoveredValue354 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
                        int recoveredValue355 = (int)(recoveredValue97);
                        int recoveredValue356 = (int)(recoveredValue98);
                        int recoveredValue357 = (int)(recoveredValue99);
                        int recoveredValue358 = (int)(recoveredValue100);
                        int recoveredValue359 = (int)(recoveredValue101);
                        int recoveredValue360 = (int)(recoveredValue102);
                        int recoveredValue361 = (int)(recoveredValue103);
                        int recoveredValue362 = (int)(recoveredValue104);
                        int recoveredValue363 = (int)(recoveredValue105);
                        int recoveredValue364 = (int)(recoveredValue106);
                        int recoveredValue365 = (int)(recoveredValue107);
                        int recoveredValue366 = (int)(recoveredValue113);
                        looprecoveredValue367: while (true) {
                           if (recoveredValue366 == 34) {
                              char recoveredValue368 = recoveredValue113;
                              recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue354);
      recoveredValue596 = (int)(recoveredValue368);
      recoveredValue597 = (int)(recoveredValue356);
      recoveredValue598 = (int)(recoveredValue357);
      recoveredValue599 = (int)(recoveredValue358);
      recoveredValue600 = (int)(recoveredValue359);
      recoveredValue601 = (int)(recoveredValue360);
      recoveredValue602 = (int)(recoveredValue361);
      recoveredValue603 = (int)(recoveredValue362);
      recoveredValue604 = (int)(recoveredValue363);
      recoveredValue605 = (int)(recoveredValue364);
      recoveredValue606 = (int)(recoveredValue365);
                              break joinrecoveredValue114;
                           } else {
                              if (recoveredValue113 != 39) {
                                 recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue354);
      recoveredValue596 = (int)(recoveredValue355);
      recoveredValue597 = (int)(recoveredValue356);
      recoveredValue598 = (int)(recoveredValue357);
      recoveredValue599 = (int)(recoveredValue358);
      recoveredValue600 = (int)(recoveredValue359);
      recoveredValue601 = (int)(recoveredValue360);
      recoveredValue602 = (int)(recoveredValue361);
      recoveredValue603 = (int)(recoveredValue362);
      recoveredValue604 = (int)(recoveredValue363);
      recoveredValue605 = (int)(recoveredValue364);
      recoveredValue606 = (int)(recoveredValue365);
                                 break joinrecoveredValue114;
                              } else {
                                 char recoveredValue371 = recoveredValue113;
                                 recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue354);
      recoveredValue596 = (int)(recoveredValue371);
      recoveredValue597 = (int)(recoveredValue356);
      recoveredValue598 = (int)(recoveredValue357);
      recoveredValue599 = (int)(recoveredValue358);
      recoveredValue600 = (int)(recoveredValue359);
      recoveredValue601 = (int)(recoveredValue360);
      recoveredValue602 = (int)(recoveredValue361);
      recoveredValue603 = (int)(recoveredValue362);
      recoveredValue604 = (int)(recoveredValue363);
      recoveredValue605 = (int)(recoveredValue364);
      recoveredValue606 = (int)(recoveredValue365);
                                 break joinrecoveredValue114;
                              }
                           }
                        }
                        }
                        case 35: case 48: {
                        if (recoveredValue98 == 0) {
                           if (recoveredValue99 == 0) {
                              com.spire.presentation.packages.sprghha recoveredValue373 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue113));
                              recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                              break joinrecoveredValue114;
                           } else {
                              int recoveredValue375 = ((com.spire.presentation.packages.sprghha)(arg6)).spr_u2031__u2013_();
                              if (recoveredValue102 >= recoveredValue375) {
                                 recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                                 break joinrecoveredValue114;
                              } else {
                                 char recoveredValue377 = ((com.spire.presentation.packages.sprghha)(arg6)).spr_u2326__u21C7__uFEFF__u2014_((int)(recoveredValue102));
                                 com.spire.presentation.packages.sprghha recoveredValue378 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue377));
                                 int recoveredValue379 = recoveredValue102 + (1);
                                 recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue379);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                                 break joinrecoveredValue114;
                              }
                           }
                        } else {
                           int recoveredValue381 = ((com.spire.presentation.packages.sprswda)(this)).spr_u2019_;
                           int recoveredValue382 = recoveredValue100 + (1);
                           int recoveredValue383 = (recoveredValue381 - recoveredValue382);
                           int recoveredValue384 = ((com.spire.presentation.packages.sprghha)(arg5)).spr_u2031__u2013_();
                           int recoveredValue385 = (recoveredValue384 + recoveredValue101);
                           if (recoveredValue383 < recoveredValue385) {
                              int recoveredValue386 = (int)(recoveredValue101);
                              int recoveredValue387 = (int)(recoveredValue103);
                              int recoveredValue388 = (int)(recoveredValue105);
                              looprecoveredValue389: while (true) {
                                 int recoveredValue390 = (int)(recoveredValue386);
                                 int recoveredValue391 = (int)(recoveredValue387);
                                 int recoveredValue392 = (int)(recoveredValue104);
                                 int recoveredValue393 = (int)(recoveredValue388);
                                 int recoveredValue394 = (int)(recoveredValue106);
                                 com.spire.presentation.packages.sprswda recoveredValue395 = (com.spire.presentation.packages.sprswda)(this);
                                 looprecoveredValue396: while (true) {
                                    int recoveredValue397 = ((com.spire.presentation.packages.sprswda)(recoveredValue395)).spr_u2019_;
                                    int recoveredValue398 = (recoveredValue397 - recoveredValue382);
                                    int recoveredValue399 = (recoveredValue398 + recoveredValue390);
                                    int recoveredValue400 = ((com.spire.presentation.packages.sprghha)(arg5)).spr_u2031__u2013_();
                                    if (recoveredValue399 >= recoveredValue400) {
                                       recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue382);
      recoveredValue600 = (int)(recoveredValue390);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue391);
      recoveredValue603 = (int)(recoveredValue392);
      recoveredValue604 = (int)(recoveredValue393);
      recoveredValue605 = (int)(recoveredValue394);
      recoveredValue606 = (int)(recoveredValue107);
                                       break joinrecoveredValue114;
                                    } else {
                                       char recoveredValue402 = ((com.spire.presentation.packages.sprghha)(arg5)).spr_u2326__u21C7__uFEFF__u2014_((int)(recoveredValue390));
                                       com.spire.presentation.packages.sprghha recoveredValue403 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue402));
                                       int recoveredValue404 = recoveredValue390 + (1);
                                       boolean recoveredValue405 = ((com.spire.presentation.packages.sprswda)(this)).spr_u2122_;
                                       if ((recoveredValue405 ? 1 : 0) == 0) {
                                          int recoveredValue406 = (int)(recoveredValue404);
                                          int recoveredValue407 = (int)(recoveredValue391);
                                          int recoveredValue408 = (int)(recoveredValue393);
                                          recoveredValue386 = recoveredValue406;
                                          recoveredValue387 = recoveredValue407;
                                          recoveredValue388 = recoveredValue408;
                                          continue looprecoveredValue389;
                                       } else {
                                          int recoveredValue409 = recoveredValue391 + (-1);
                                          if (recoveredValue409 <= 0) {
                                             int recoveredValue410 = (int)(recoveredValue404);
                                             int recoveredValue411 = (int)(recoveredValue409);
                                             int recoveredValue412 = (int)(recoveredValue393);
                                             recoveredValue386 = recoveredValue410;
                                             recoveredValue387 = recoveredValue411;
                                             recoveredValue388 = recoveredValue412;
                                             continue looprecoveredValue389;
                                          } else {
                                             int recoveredValue413 = recoveredValue393 + (-1);
                                             if (recoveredValue413 != 0) {
                                                int recoveredValue414 = (int)(recoveredValue404);
                                                int recoveredValue415 = (int)(recoveredValue409);
                                                int recoveredValue416 = (int)(recoveredValue413);
                                                recoveredValue386 = recoveredValue414;
                                                recoveredValue387 = recoveredValue415;
                                                recoveredValue388 = recoveredValue416;
                                                continue looprecoveredValue389;
                                             } else {
                                                int recoveredValue417 = recoveredValue392 + (-1);
                                                com.spire.presentation.packages.sprghha recoveredValue418 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue12));
                                                int recoveredValue419 = recoveredValue10.length;
                                                int recoveredValue426;
                                                joinrecoveredValue420: {
                                          if (recoveredValue417 >= recoveredValue419) {
                                                   recoveredValue426 = (int)(recoveredValue394);
                                                   break joinrecoveredValue420;
                                                } else {
                                                   if (recoveredValue417 < 0) {
                                                      recoveredValue426 = (int)(recoveredValue394);
                                                      break joinrecoveredValue420;
                                                   } else {
                                                      int recoveredValue423 = recoveredValue10[recoveredValue417];
                                                      int recoveredValue424 = recoveredValue423;
                                                      recoveredValue426 = (int)(recoveredValue424);
                                                      break joinrecoveredValue420;
                                                   }
                                                }
                                                }
                                                int recoveredValue427 = recoveredValue426;
                                                int recoveredValue428 = (int)(recoveredValue404);
                                                int recoveredValue429 = (int)(recoveredValue409);
                                                int recoveredValue430 = (int)(recoveredValue417);
                                                int recoveredValue431 = (int)(recoveredValue427);
                                                int recoveredValue432 = (int)(recoveredValue426);
                                                com.spire.presentation.packages.sprswda recoveredValue433 = (com.spire.presentation.packages.sprswda)(this);
                                                recoveredValue390 = recoveredValue428;
                                                recoveredValue391 = recoveredValue429;
                                                recoveredValue392 = recoveredValue430;
                                                recoveredValue393 = recoveredValue431;
                                                recoveredValue394 = recoveredValue432;
                                                recoveredValue395 = recoveredValue433;
                                                continue looprecoveredValue396;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           } else {
                              if (recoveredValue113 != 48) {
                                 recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue382);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                                 break joinrecoveredValue114;
                              } else {
                                 int recoveredValue435 = (int)(recoveredValue101);
                                 int recoveredValue436 = (int)(recoveredValue103);
                                 int recoveredValue437 = (int)(recoveredValue105);
                                 looprecoveredValue438: while (true) {
                                    int recoveredValue439 = (int)(recoveredValue435);
                                    int recoveredValue440 = (int)(recoveredValue436);
                                    int recoveredValue441 = (int)(recoveredValue104);
                                    int recoveredValue442 = (int)(recoveredValue437);
                                    int recoveredValue443 = (int)(recoveredValue106);
                                    com.spire.presentation.packages.sprswda recoveredValue444 = (com.spire.presentation.packages.sprswda)(this);
                                    looprecoveredValue445: while (true) {
                                       int recoveredValue446 = ((com.spire.presentation.packages.sprswda)(recoveredValue444)).spr_u2019_;
                                       int recoveredValue447 = (recoveredValue446 - recoveredValue382);
                                       int recoveredValue448 = (recoveredValue447 + recoveredValue439);
                                       int recoveredValue449 = ((com.spire.presentation.packages.sprghha)(arg5)).spr_u2031__u2013_();
                                       if (recoveredValue448 >= recoveredValue449) {
                                          recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue382);
      recoveredValue600 = (int)(recoveredValue439);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue440);
      recoveredValue603 = (int)(recoveredValue441);
      recoveredValue604 = (int)(recoveredValue442);
      recoveredValue605 = (int)(recoveredValue443);
      recoveredValue606 = (int)(recoveredValue107);
                                          break joinrecoveredValue114;
                                       } else {
                                          char recoveredValue451 = ((com.spire.presentation.packages.sprghha)(arg5)).spr_u2326__u21C7__uFEFF__u2014_((int)(recoveredValue439));
                                          com.spire.presentation.packages.sprghha recoveredValue452 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue451));
                                          int recoveredValue453 = recoveredValue439 + (1);
                                          boolean recoveredValue454 = ((com.spire.presentation.packages.sprswda)(this)).spr_u2122_;
                                          if ((recoveredValue454 ? 1 : 0) == 0) {
                                             int recoveredValue455 = (int)(recoveredValue453);
                                             int recoveredValue456 = (int)(recoveredValue440);
                                             int recoveredValue457 = (int)(recoveredValue442);
                                             recoveredValue435 = recoveredValue455;
                                             recoveredValue436 = recoveredValue456;
                                             recoveredValue437 = recoveredValue457;
                                             continue looprecoveredValue438;
                                          } else {
                                             int recoveredValue458 = recoveredValue440 + (-1);
                                             if (recoveredValue458 <= 0) {
                                                int recoveredValue459 = (int)(recoveredValue453);
                                                int recoveredValue460 = (int)(recoveredValue458);
                                                int recoveredValue461 = (int)(recoveredValue442);
                                                recoveredValue435 = recoveredValue459;
                                                recoveredValue436 = recoveredValue460;
                                                recoveredValue437 = recoveredValue461;
                                                continue looprecoveredValue438;
                                             } else {
                                                int recoveredValue462 = recoveredValue442 + (-1);
                                                if (recoveredValue462 != 0) {
                                                   int recoveredValue463 = (int)(recoveredValue453);
                                                   int recoveredValue464 = (int)(recoveredValue458);
                                                   int recoveredValue465 = (int)(recoveredValue462);
                                                   recoveredValue435 = recoveredValue463;
                                                   recoveredValue436 = recoveredValue464;
                                                   recoveredValue437 = recoveredValue465;
                                                   continue looprecoveredValue438;
                                                } else {
                                                   int recoveredValue466 = recoveredValue441 + (-1);
                                                   com.spire.presentation.packages.sprghha recoveredValue467 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue12));
                                                   int recoveredValue468 = recoveredValue10.length;
                                                   int recoveredValue475;
                                                   joinrecoveredValue469: {
                                             if (recoveredValue466 >= recoveredValue468) {
                                                      recoveredValue475 = (int)(recoveredValue443);
                                                      break joinrecoveredValue469;
                                                   } else {
                                                      if (recoveredValue466 < 0) {
                                                         recoveredValue475 = (int)(recoveredValue443);
                                                         break joinrecoveredValue469;
                                                      } else {
                                                         int recoveredValue472 = recoveredValue10[recoveredValue466];
                                                         int recoveredValue473 = recoveredValue472;
                                                         recoveredValue475 = (int)(recoveredValue473);
                                                         break joinrecoveredValue469;
                                                      }
                                                   }
                                                   }
                                                   int recoveredValue476 = recoveredValue475;
                                                   int recoveredValue477 = (int)(recoveredValue453);
                                                   int recoveredValue478 = (int)(recoveredValue458);
                                                   int recoveredValue479 = (int)(recoveredValue466);
                                                   int recoveredValue480 = (int)(recoveredValue476);
                                                   int recoveredValue481 = (int)(recoveredValue475);
                                                   com.spire.presentation.packages.sprswda recoveredValue482 = (com.spire.presentation.packages.sprswda)(this);
                                                   recoveredValue439 = recoveredValue477;
                                                   recoveredValue440 = recoveredValue478;
                                                   recoveredValue441 = recoveredValue479;
                                                   recoveredValue442 = recoveredValue480;
                                                   recoveredValue443 = recoveredValue481;
                                                   recoveredValue444 = recoveredValue482;
                                                   continue looprecoveredValue445;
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
                        case 37: {
                        java.lang.String recoveredValue483 = ((com.spire.presentation.packages.sprxija)(arg3)).spr_u2159__u232B__uFEFF__u2014_();
                        com.spire.presentation.packages.sprghha recoveredValue484 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue483));
                        recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                        break joinrecoveredValue114;
                        }
                        case 44: {
                        recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                        break joinrecoveredValue114;
                        }
                        case 46: {
                        int recoveredValue487 = ((com.spire.presentation.packages.sprswda)(this)).spr_u2022_;
                        int recoveredValue512;
                        joinrecoveredValue488: {
                  if (recoveredValue487 != recoveredValue107) {
                           recoveredValue512 = (int)(recoveredValue101);
                           break joinrecoveredValue488;
                        } else {
                           int recoveredValue490 = ((com.spire.presentation.packages.sprswda)(this)).spr_u2020_;
                           int recoveredValue506;
                           joinrecoveredValue491: {
                     if (recoveredValue490 <= 0) {
                              recoveredValue506 = (int)(recoveredValue101);
                              break joinrecoveredValue491;
                           } else {
                              int recoveredValue494 = (int)(recoveredValue101);
                              int recoveredValue495 = (int)(recoveredValue101);
                              int recoveredValue504;
                              loopExitrecoveredValue493: {
                        looprecoveredValue496: while (true) {
                                 int recoveredValue497 = ((com.spire.presentation.packages.sprghha)(arg5)).spr_u2031__u2013_();
                                 if (recoveredValue495 >= recoveredValue497) {
                                    recoveredValue504 = (int)(recoveredValue494);
                                    break loopExitrecoveredValue493;
                                 } else {
                                    char recoveredValue499 = ((com.spire.presentation.packages.sprghha)(arg5)).spr_u2326__u21C7__uFEFF__u2014_((int)(recoveredValue494));
                                    com.spire.presentation.packages.sprghha recoveredValue500 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue499));
                                    int recoveredValue501 = recoveredValue494 + (1);
                                    int recoveredValue502 = (int)(recoveredValue501);
                                    int recoveredValue503 = (int)(recoveredValue501);
                                    recoveredValue494 = recoveredValue502;
                                    recoveredValue495 = recoveredValue503;
                                    continue looprecoveredValue496;
                                 }
                              }
                              }
                              recoveredValue506 = (int)(recoveredValue504);
                              break joinrecoveredValue491;
                           }
                           }
                           int recoveredValue507 = ((com.spire.presentation.packages.sprghha)(arg6)).spr_u2031__u2013_();
                           if (recoveredValue507 <= 0) {
                              recoveredValue512 = (int)(recoveredValue506);
                              break joinrecoveredValue488;
                           } else {
                              java.lang.String recoveredValue509 = ((com.spire.presentation.packages.sprxija)(arg3)).spr_u233C__u232C__uFEFF__u2014_();
                              com.spire.presentation.packages.sprghha recoveredValue510 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue509));
                              recoveredValue512 = (int)(recoveredValue506);
                              break joinrecoveredValue488;
                           }
                        }
                        }
                        int recoveredValue513 = 0;
                        int recoveredValue514 = 1;
                        recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue513);
      recoveredValue598 = (int)(recoveredValue514);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue512);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                        break joinrecoveredValue114;
                        }
                        case 69: case 101: {
                        if (recoveredValue96 == null) {
                           com.spire.presentation.packages.sprghha recoveredValue516 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue113));
                           recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                           break joinrecoveredValue114;
                        } else {
                           boolean recoveredValue518 = ((com.spire.presentation.packages.sprswda)(this)).spr_u2031_;
                           if ((recoveredValue518 ? 1 : 0) != 0) {
                              int recoveredValue519 = 1;
                              int recoveredValue520 = 0;
                              int recoveredValue521 = (recoveredValue107 + 1);
                              int recoveredValue522 = recoveredValue521;
                              int recoveredValue523 = (int)(recoveredValue519);
                              int recoveredValue524 = (int)(recoveredValue520);
                              int recoveredValue525 = (int)(recoveredValue522);
                              int recoveredValue526 = (int)(recoveredValue521);
                              looprecoveredValue527: while (true) {
                                 int recoveredValue528 = (recoveredValue526 - arg1);
                                 int recoveredValue557;
                                 int recoveredValue558;
                                 joinrecoveredValue529: {
                           if (recoveredValue528 >= arg2) {
                                    recoveredValue557 = (int)(recoveredValue523);
                           recoveredValue558 = (int)(recoveredValue523);
                                    break joinrecoveredValue529;
                                 } else {
                                    char recoveredValue531 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue525));
                                    if (recoveredValue531 != 48) {
                                       int recoveredValue532 = (recoveredValue107 + 1);
                                       if (recoveredValue525 != recoveredValue532) {
                                          if (recoveredValue524 != 0) {
                                             recoveredValue557 = (int)(recoveredValue523);
                           recoveredValue558 = (int)(recoveredValue523);
                                             break joinrecoveredValue529;
                                          } else {
                                             int recoveredValue534 = 0;
                                             recoveredValue557 = (int)(recoveredValue534);
                           recoveredValue558 = (int)(0);
                                             break joinrecoveredValue529;
                                          }
                                       } else {
                                          char recoveredValue536 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue525));
                                          if (recoveredValue536 == 43) {
                                             int recoveredValue537 = recoveredValue525 + (1);
                                             int recoveredValue538 = (int)(recoveredValue523);
                                             int recoveredValue539 = (int)(recoveredValue524);
                                             int recoveredValue540 = (int)(recoveredValue537);
                                             int recoveredValue541 = (int)(recoveredValue537);
                                             recoveredValue523 = recoveredValue538;
                                             recoveredValue524 = recoveredValue539;
                                             recoveredValue525 = recoveredValue540;
                                             recoveredValue526 = recoveredValue541;
                                             continue looprecoveredValue527;
                                          } else {
                                             char recoveredValue542 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue525));
                                             if (recoveredValue542 != 45) {
                                                if (recoveredValue524 != 0) {
                                                   recoveredValue557 = (int)(recoveredValue523);
                           recoveredValue558 = (int)(recoveredValue523);
                                                   break joinrecoveredValue529;
                                                } else {
                                                   int recoveredValue544 = 0;
                                                   recoveredValue557 = (int)(recoveredValue544);
                           recoveredValue558 = (int)(0);
                                                   break joinrecoveredValue529;
                                                }
                                             } else {
                                                int recoveredValue546 = recoveredValue525 + (1);
                                                int recoveredValue547 = (int)(recoveredValue523);
                                                int recoveredValue548 = (int)(recoveredValue524);
                                                int recoveredValue549 = (int)(recoveredValue546);
                                                int recoveredValue550 = (int)(recoveredValue546);
                                                recoveredValue523 = recoveredValue547;
                                                recoveredValue524 = recoveredValue548;
                                                recoveredValue525 = recoveredValue549;
                                                recoveredValue526 = recoveredValue550;
                                                continue looprecoveredValue527;
                                             }
                                          }
                                       }
                                    } else {
                                       int recoveredValue551 = 1;
                                       int recoveredValue552 = recoveredValue525 + (1);
                                       int recoveredValue553 = (int)(recoveredValue523);
                                       int recoveredValue554 = (int)(recoveredValue551);
                                       int recoveredValue555 = (int)(recoveredValue552);
                                       int recoveredValue556 = (int)(recoveredValue552);
                                       recoveredValue523 = recoveredValue553;
                                       recoveredValue524 = recoveredValue554;
                                       recoveredValue525 = recoveredValue555;
                                       recoveredValue526 = recoveredValue556;
                                       continue looprecoveredValue527;
                                    }
                                 }
                                 }
                                 if (recoveredValue558 == 0) {
                                    com.spire.presentation.packages.sprghha recoveredValue559 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue113));
                                    recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                                    break joinrecoveredValue114;
                                 } else {
                                    int recoveredValue561 = (recoveredValue525 - 1);
                                    int recoveredValue562 = recoveredValue561;
                                    int recoveredValue563 = ((com.spire.presentation.packages.sprswda)(this)).spr_u2022_;
                                    int recoveredValue567;
                                    joinrecoveredValue564: {
                              if (recoveredValue563 >= 0) {
                                       recoveredValue567 = (int)(0);
                                       break joinrecoveredValue564;
                                    } else {
                                       recoveredValue567 = (int)(1);
                                       break joinrecoveredValue564;
                                    }
                                    }
                                    int recoveredValue568 = recoveredValue567;
                                    int recoveredValue572;
                                    joinrecoveredValue569: {
                              if (recoveredValue568 != 0) {
                                       recoveredValue572 = (int)(0);
                                       break joinrecoveredValue569;
                                    } else {
                                       recoveredValue572 = (int)(1);
                                       break joinrecoveredValue569;
                                    }
                                    }
                                    int recoveredValue573 = recoveredValue572;
                                    com.spire.presentation.packages.sprghha recoveredValue574 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue113));
                                    com.spire.presentation.packages.sprghha recoveredValue575 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u2526__u21C7__uFEFF__u2014_((java.lang.Object)(recoveredValue96));
                                    java.lang.Object recoveredValue576 = null;
                                    recoveredValue595 = (com.spire.presentation.packages.sprghha)((com.spire.presentation.packages.sprghha)(recoveredValue576));
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue568);
      recoveredValue598 = (int)(recoveredValue573);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue562);
                                    break joinrecoveredValue114;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprghha recoveredValue578 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue113));
                              recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                              break joinrecoveredValue114;
                           }
                        }
                        }
                        case 92: {
                        int recoveredValue580 = recoveredValue107 + (1);
                        int recoveredValue581 = (recoveredValue580 - arg1);
                        if (recoveredValue581 >= arg2) {
                           recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue580);
                           break joinrecoveredValue114;
                        } else {
                           char recoveredValue583 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue580));
                           com.spire.presentation.packages.sprghha recoveredValue584 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue583));
                           recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue580);
                           break joinrecoveredValue114;
                        }
                        }
                        case 8240: {
                        java.lang.String recoveredValue586 = ((com.spire.presentation.packages.sprxija)(arg3)).spr_u244A__u232C__uFEFF__u2014_();
                        com.spire.presentation.packages.sprghha recoveredValue587 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue586));
                        recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                        break joinrecoveredValue114;
                        }
                        default: {
                        com.spire.presentation.packages.sprghha recoveredValue589 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue113));
                        recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                        break joinrecoveredValue114;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprghha recoveredValue591 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u257D__u2523_((char)(recoveredValue113));
                     recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue97);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                     break joinrecoveredValue114;
                  }
               } else {
                  int recoveredValue593 = 0;
                  recoveredValue595 = (com.spire.presentation.packages.sprghha)(recoveredValue96);
      recoveredValue596 = (int)(recoveredValue593);
      recoveredValue597 = (int)(recoveredValue98);
      recoveredValue598 = (int)(recoveredValue99);
      recoveredValue599 = (int)(recoveredValue100);
      recoveredValue600 = (int)(recoveredValue101);
      recoveredValue601 = (int)(recoveredValue102);
      recoveredValue602 = (int)(recoveredValue103);
      recoveredValue603 = (int)(recoveredValue104);
      recoveredValue604 = (int)(recoveredValue105);
      recoveredValue605 = (int)(recoveredValue106);
      recoveredValue606 = (int)(recoveredValue107);
                  break joinrecoveredValue114;
               }
            }
            }
            int recoveredValue607 = recoveredValue606 + (1);
            com.spire.presentation.packages.sprghha recoveredValue608 = (com.spire.presentation.packages.sprghha)(recoveredValue595);
            int recoveredValue609 = (int)(recoveredValue596);
            int recoveredValue610 = (int)(recoveredValue597);
            int recoveredValue611 = (int)(recoveredValue598);
            int recoveredValue612 = (int)(recoveredValue599);
            int recoveredValue613 = (int)(recoveredValue600);
            int recoveredValue614 = (int)(recoveredValue601);
            int recoveredValue615 = (int)(recoveredValue602);
            int recoveredValue616 = (int)(recoveredValue603);
            int recoveredValue617 = (int)(recoveredValue604);
            int recoveredValue618 = (int)(recoveredValue605);
            int recoveredValue619 = (int)(recoveredValue607);
            int recoveredValue620 = (int)(recoveredValue607);
            recoveredValue96 = recoveredValue608;
            recoveredValue97 = recoveredValue609;
            recoveredValue98 = recoveredValue610;
            recoveredValue99 = recoveredValue611;
            recoveredValue100 = recoveredValue612;
            recoveredValue101 = recoveredValue613;
            recoveredValue102 = recoveredValue614;
            recoveredValue103 = recoveredValue615;
            recoveredValue104 = recoveredValue616;
            recoveredValue105 = recoveredValue617;
            recoveredValue106 = recoveredValue618;
            recoveredValue107 = recoveredValue619;
            recoveredValue108 = recoveredValue620;
            continue looprecoveredValue109;
         }
      }
      }
      joinrecoveredValue633: {
if ((arg4 ? 1 : 0) != 0) {
         
         break joinrecoveredValue633;
      } else {
         java.lang.String recoveredValue635 = ((com.spire.presentation.packages.sprxija)(arg3)).spr_u2579__u232C__uFEFF__u2014_();
         com.spire.presentation.packages.sprghha recoveredValue636 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u251F__u2521_((int)(0), (java.lang.String)(recoveredValue635));
         
         break joinrecoveredValue633;
      }
      }
      java.lang.String recoveredValue638 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).toString();
      java.lang.String recoveredValue639 = recoveredValue638;
      java.lang.String recoveredValue640 = "\u0015\u001b";
      java.lang.String recoveredValue641 = com.spire.presentation.packages.sprrun.spr_u2156__u201C_((java.lang.String)(recoveredValue640));
      boolean recoveredValue642 = ((java.lang.String)(recoveredValue638)).equals((java.lang.Object)(recoveredValue641));
      java.lang.String recoveredValue648;
      joinrecoveredValue643: {
if ((recoveredValue642 ? 1 : 0) == 0) {
         recoveredValue648 = (java.lang.String)(recoveredValue639);
         break joinrecoveredValue643;
      } else {
         java.lang.String recoveredValue645 = "";
         java.lang.String recoveredValue646 = recoveredValue645;
         recoveredValue648 = (java.lang.String)(recoveredValue646);
         break joinrecoveredValue643;
      }
      }
      return (java.lang.String)(recoveredValue648);
   }



   private sprswda() {
      super();
      this.spr_u2122_ = ((0 & 1) != 0);
      this.spr_u2020_ = 0;
      this.spr_u2022_ = -1;
      this.spr_u00AE_ = 0;
      this.spr_u2019_ = 0;
      this.spr_u203C_ = 0;
      this.spr_u201D_ = 0;
      this.spr_u2031_ = ((0 & 1) != 0);
      this.spr_u00B6_ = 0;
      this.spr_u2021_ = 0;
      this.spr_u2018_ = ((1 & 1) != 0);
      this.spr_u2026_ = 0;
      this.spr_u201C_ = 0;
      this.spr_u00A9_ = 0;
      return;
   }
}
