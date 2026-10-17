package com.spire.presentation.packages;

import java.awt.Color;

public class sprumfa extends sprhnfa {
   private final int spr_u2020_;
   private static final int spr_u2026_ = 3;
   private final double[][] spr_u203C_;
   private final int spr_u201D_;
   private sprbnfa spr_u2031_;

   public sprumfa(int i, int j, int k, int l, sprfwa sprfwa) {
      super(i, j, k, l, sprfwa);
      this.spr_u201D_ = i;
      this.spr_u2020_ = j;
      this.spr_u203C_ = spr_u2595__u201C__uFEFF__u2014_/* $VF was: spr▕“﻿— */(this.spr_u2589__u00A7_/* $VF was: spr▉§ */(), this.spr_u257D__u00A7_/* $VF was: spr╽§ */());
   }

   @Override
   public void spr_u2031__u00A7__uFEFF__u2014_/* $VF was: spr‱§﻿— */() {
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.dispose();
      }

      super.spr_u2031__u00A7__uFEFF__u2014_/* $VF was: spr‱§﻿— */();
   }

   @Override
   public void spr_u25A0__u2018_(com.spire.presentation.packages.sprcrfa arg0, int[] arg1, com.spire.presentation.packages.sprkrfa arg2, com.spire.presentation.packages.sprkrfa arg3) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u222B__u00AC_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u201D_;
      if (recoveredValue0 != recoveredValue1) {
         com.spire.presentation.packages.sprbnfa recoveredValue2 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
         joinrecoveredValue3: {
   if (recoveredValue2 != null) {
            
            break joinrecoveredValue3;
         } else {
            int recoveredValue5 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u201D_;
            int recoveredValue6 = (7 * recoveredValue5);
            int recoveredValue7 = recoveredValue6;
            com.spire.presentation.packages.sprfrfa recoveredValue12 = new com.spire.presentation.packages.sprfrfa((int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u2020_)), (double[][])((((com.spire.presentation.packages.sprumfa)(this)).spr_u203C_)));
            ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_ = recoveredValue12;
            int recoveredValue13 = 0;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue29;
            tryExitrecoveredValue15: {
      try {
               com.spire.presentation.packages.sprbnfa recoveredValue16 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
               ((com.spire.presentation.packages.sprbnfa)(recoveredValue16)).spr_u2540__u2019__uFEFF__u2014_((int)(recoveredValue7));
               int recoveredValue17 = 1;
               recoveredValue14 = (int)(recoveredValue17);
               recoveredValue29 = (int)(recoveredValue17);
               break tryExitrecoveredValue15;
            } catch (java.lang.OutOfMemoryError recoveredValue19) {
               int recoveredValue20 = recoveredValue14;
               if (recoveredValue20 != 0) {
                  
                  break joinrecoveredValue3;
               } else {
                  com.spire.presentation.packages.sprwsfa recoveredValue26 = new com.spire.presentation.packages.sprwsfa((int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u2020_)), (double[][])((((com.spire.presentation.packages.sprumfa)(this)).spr_u203C_)));
                  ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_ = recoveredValue26;
                  com.spire.presentation.packages.sprbnfa recoveredValue27 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
                  ((com.spire.presentation.packages.sprbnfa)(recoveredValue27)).spr_u2540__u2019__uFEFF__u2014_((int)(recoveredValue7));
                  
                  break joinrecoveredValue3;
               }
            }
            }
            if (recoveredValue29 != 0) {
               
               break joinrecoveredValue3;
            } else {
               com.spire.presentation.packages.sprwsfa recoveredValue35 = new com.spire.presentation.packages.sprwsfa((int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u2020_)), (double[][])((((com.spire.presentation.packages.sprumfa)(this)).spr_u203C_)));
               ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_ = recoveredValue35;
               com.spire.presentation.packages.sprbnfa recoveredValue36 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
               ((com.spire.presentation.packages.sprbnfa)(recoveredValue36)).spr_u2540__u2019__uFEFF__u2014_((int)(recoveredValue7));
               
               break joinrecoveredValue3;
            }
         }
         }
         int recoveredValue38 = 0;
         int recoveredValue39 = (int)(recoveredValue38);
         int recoveredValue40 = (int)(0);
         looprecoveredValue41: while (true) {
            int recoveredValue42 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2525__uFEFF__u2014_();
            if (recoveredValue40 >= recoveredValue42) {
               return;
            } else {
               com.spire.presentation.packages.sprbnfa recoveredValue43 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
               int recoveredValue44 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u222B__u00AC_();
               int recoveredValue45 = (recoveredValue39 * recoveredValue44);
               int recoveredValue46 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u222B__u00AC_();
               int recoveredValue47 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u250E__u250A_();
               int recoveredValue48 = (recoveredValue47 + recoveredValue39);
               ((com.spire.presentation.packages.sprbnfa)(recoveredValue43)).spr_u258C__u2019__uFEFF__u2014_((int[])(arg1), (int)(recoveredValue45), (int)(recoveredValue46), (int)(recoveredValue48));
               int recoveredValue49 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2109__u2513_();
               int recoveredValue50 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u201D_;
               int recoveredValue51 = (recoveredValue49 % recoveredValue50);
               if (recoveredValue51 != 0) {
                  int recoveredValue52 = recoveredValue39 + (1);
                  int recoveredValue53 = (int)(recoveredValue52);
                  int recoveredValue54 = (int)(recoveredValue52);
                  recoveredValue39 = recoveredValue53;
                  recoveredValue40 = recoveredValue54;
                  continue looprecoveredValue41;
               } else {
                  int recoveredValue55 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2518__u250A_();
                  int recoveredValue56 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2020_;
                  int recoveredValue63;
                  joinrecoveredValue57: {
            if (recoveredValue55 != recoveredValue56) {
                     recoveredValue63 = (int)(0);
                     break joinrecoveredValue57;
                  } else {
                     int recoveredValue59 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue60 = (recoveredValue59 - 1);
                     if (recoveredValue39 != recoveredValue60) {
                        recoveredValue63 = (int)(0);
                        break joinrecoveredValue57;
                     } else {
                        recoveredValue63 = (int)(1);
                        break joinrecoveredValue57;
                     }
                  }
                  }
                  int recoveredValue64 = recoveredValue63;
                  if (recoveredValue64 == 0) {
                     com.spire.presentation.packages.sprbnfa recoveredValue65 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
                     int recoveredValue66 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u250E__u250A_();
                     int recoveredValue67 = (recoveredValue66 + recoveredValue39);
                     int recoveredValue68 = (recoveredValue67 - 3);
                     this.spr_u25A5__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprbnfa)(recoveredValue65), (int)(recoveredValue68));
                     int recoveredValue69 = recoveredValue39 + (1);
                     int recoveredValue70 = (int)(recoveredValue69);
                     int recoveredValue71 = (int)(recoveredValue69);
                     recoveredValue39 = recoveredValue70;
                     recoveredValue40 = recoveredValue71;
                     continue looprecoveredValue41;
                  } else {
                     int recoveredValue72 = 0;
                     int recoveredValue73 = (int)(recoveredValue72);
                     int recoveredValue74 = (int)(0);
                     looprecoveredValue75: while (true) {
                        if (recoveredValue74 > 3) {
                           int recoveredValue76 = recoveredValue39 + (1);
                           int recoveredValue77 = (int)(recoveredValue76);
                           int recoveredValue78 = (int)(recoveredValue76);
                           recoveredValue39 = recoveredValue77;
                           recoveredValue40 = recoveredValue78;
                           continue looprecoveredValue41;
                        } else {
                           com.spire.presentation.packages.sprbnfa recoveredValue79 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
                           int recoveredValue80 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u250E__u250A_();
                           int recoveredValue81 = (recoveredValue80 + recoveredValue39);
                           int recoveredValue82 = (recoveredValue81 + recoveredValue73);
                           int recoveredValue83 = recoveredValue73 + (1);
                           int recoveredValue84 = (recoveredValue82 - 3);
                           this.spr_u25A5__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprbnfa)(recoveredValue79), (int)(recoveredValue84));
                           int recoveredValue85 = (int)(recoveredValue83);
                           int recoveredValue86 = (int)(recoveredValue83);
                           recoveredValue73 = recoveredValue85;
                           recoveredValue74 = recoveredValue86;
                           continue looprecoveredValue75;
                        }
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue87 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2525__uFEFF__u2014_();
         int recoveredValue88 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2020_;
         if (recoveredValue87 != recoveredValue88) {
            com.spire.presentation.packages.sprbnfa recoveredValue89 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
            joinrecoveredValue90: {
      if (recoveredValue89 != null) {
               
               break joinrecoveredValue90;
            } else {
               int recoveredValue92 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u201D_;
               int recoveredValue93 = (7 * recoveredValue92);
               int recoveredValue94 = recoveredValue93;
               com.spire.presentation.packages.sprfrfa recoveredValue99 = new com.spire.presentation.packages.sprfrfa((int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u2020_)), (double[][])((((com.spire.presentation.packages.sprumfa)(this)).spr_u203C_)));
               ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_ = recoveredValue99;
               int recoveredValue100 = 0;
               int recoveredValue101 = (int)(recoveredValue100);
               int recoveredValue116;
               tryExitrecoveredValue102: {
         try {
                  com.spire.presentation.packages.sprbnfa recoveredValue103 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
                  ((com.spire.presentation.packages.sprbnfa)(recoveredValue103)).spr_u2540__u2019__uFEFF__u2014_((int)(recoveredValue94));
                  int recoveredValue104 = 1;
                  recoveredValue101 = (int)(recoveredValue104);
                  recoveredValue116 = (int)(recoveredValue104);
                  break tryExitrecoveredValue102;
               } catch (java.lang.OutOfMemoryError recoveredValue106) {
                  int recoveredValue107 = recoveredValue101;
                  if (recoveredValue107 != 0) {
                     
                     break joinrecoveredValue90;
                  } else {
                     com.spire.presentation.packages.sprwsfa recoveredValue113 = new com.spire.presentation.packages.sprwsfa((int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u2020_)), (double[][])((((com.spire.presentation.packages.sprumfa)(this)).spr_u203C_)));
                     ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_ = recoveredValue113;
                     com.spire.presentation.packages.sprbnfa recoveredValue114 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
                     ((com.spire.presentation.packages.sprbnfa)(recoveredValue114)).spr_u2540__u2019__uFEFF__u2014_((int)(recoveredValue94));
                     
                     break joinrecoveredValue90;
                  }
               }
               }
               if (recoveredValue116 != 0) {
                  
                  break joinrecoveredValue90;
               } else {
                  com.spire.presentation.packages.sprwsfa recoveredValue122 = new com.spire.presentation.packages.sprwsfa((int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u2020_)), (double[][])((((com.spire.presentation.packages.sprumfa)(this)).spr_u203C_)));
                  ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_ = recoveredValue122;
                  com.spire.presentation.packages.sprbnfa recoveredValue123 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
                  ((com.spire.presentation.packages.sprbnfa)(recoveredValue123)).spr_u2540__u2019__uFEFF__u2014_((int)(recoveredValue94));
                  
                  break joinrecoveredValue90;
               }
            }
            }
            int recoveredValue125 = 0;
            int recoveredValue126 = (int)(recoveredValue125);
            int recoveredValue127 = (int)(0);
            looprecoveredValue128: while (true) {
               int recoveredValue129 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2525__uFEFF__u2014_();
               if (recoveredValue127 >= recoveredValue129) {
                  return;
               } else {
                  com.spire.presentation.packages.sprbnfa recoveredValue130 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
                  int recoveredValue131 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u222B__u00AC_();
                  int recoveredValue132 = (recoveredValue126 * recoveredValue131);
                  int recoveredValue133 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u222B__u00AC_();
                  int recoveredValue134 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u250E__u250A_();
                  int recoveredValue135 = (recoveredValue134 + recoveredValue126);
                  ((com.spire.presentation.packages.sprbnfa)(recoveredValue130)).spr_u258C__u2019__uFEFF__u2014_((int[])(arg1), (int)(recoveredValue132), (int)(recoveredValue133), (int)(recoveredValue135));
                  int recoveredValue136 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2109__u2513_();
                  int recoveredValue137 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u201D_;
                  int recoveredValue138 = (recoveredValue136 % recoveredValue137);
                  if (recoveredValue138 != 0) {
                     int recoveredValue139 = recoveredValue126 + (1);
                     int recoveredValue140 = (int)(recoveredValue139);
                     int recoveredValue141 = (int)(recoveredValue139);
                     recoveredValue126 = recoveredValue140;
                     recoveredValue127 = recoveredValue141;
                     continue looprecoveredValue128;
                  } else {
                     int recoveredValue142 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2518__u250A_();
                     int recoveredValue143 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2020_;
                     int recoveredValue150;
                     joinrecoveredValue144: {
               if (recoveredValue142 != recoveredValue143) {
                        recoveredValue150 = (int)(0);
                        break joinrecoveredValue144;
                     } else {
                        int recoveredValue146 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2525__uFEFF__u2014_();
                        int recoveredValue147 = (recoveredValue146 - 1);
                        if (recoveredValue126 != recoveredValue147) {
                           recoveredValue150 = (int)(0);
                           break joinrecoveredValue144;
                        } else {
                           recoveredValue150 = (int)(1);
                           break joinrecoveredValue144;
                        }
                     }
                     }
                     int recoveredValue151 = recoveredValue150;
                     if (recoveredValue151 == 0) {
                        com.spire.presentation.packages.sprbnfa recoveredValue152 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
                        int recoveredValue153 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u250E__u250A_();
                        int recoveredValue154 = (recoveredValue153 + recoveredValue126);
                        int recoveredValue155 = (recoveredValue154 - 3);
                        this.spr_u25A5__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprbnfa)(recoveredValue152), (int)(recoveredValue155));
                        int recoveredValue156 = recoveredValue126 + (1);
                        int recoveredValue157 = (int)(recoveredValue156);
                        int recoveredValue158 = (int)(recoveredValue156);
                        recoveredValue126 = recoveredValue157;
                        recoveredValue127 = recoveredValue158;
                        continue looprecoveredValue128;
                     } else {
                        int recoveredValue159 = 0;
                        int recoveredValue160 = (int)(recoveredValue159);
                        int recoveredValue161 = (int)(0);
                        looprecoveredValue162: while (true) {
                           if (recoveredValue161 > 3) {
                              int recoveredValue163 = recoveredValue126 + (1);
                              int recoveredValue164 = (int)(recoveredValue163);
                              int recoveredValue165 = (int)(recoveredValue163);
                              recoveredValue126 = recoveredValue164;
                              recoveredValue127 = recoveredValue165;
                              continue looprecoveredValue128;
                           } else {
                              com.spire.presentation.packages.sprbnfa recoveredValue166 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
                              int recoveredValue167 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u250E__u250A_();
                              int recoveredValue168 = (recoveredValue167 + recoveredValue126);
                              int recoveredValue169 = (recoveredValue168 + recoveredValue160);
                              int recoveredValue170 = recoveredValue160 + (1);
                              int recoveredValue171 = (recoveredValue169 - 3);
                              this.spr_u25A5__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprbnfa)(recoveredValue166), (int)(recoveredValue171));
                              int recoveredValue172 = (int)(recoveredValue170);
                              int recoveredValue173 = (int)(recoveredValue170);
                              recoveredValue160 = recoveredValue172;
                              recoveredValue161 = recoveredValue173;
                              continue looprecoveredValue162;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue174 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2580__u2509_();
            int recoveredValue178;
            joinrecoveredValue175: {
      if (recoveredValue174 != 0) {
               recoveredValue178 = (int)(0);
               break joinrecoveredValue175;
            } else {
               recoveredValue178 = (int)(1);
               break joinrecoveredValue175;
            }
            }
            int recoveredValue179 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u250E__u250A_();
            int recoveredValue183;
            joinrecoveredValue180: {
      if (recoveredValue179 != 0) {
               recoveredValue183 = (int)(0);
               break joinrecoveredValue180;
            } else {
               recoveredValue183 = (int)(1);
               break joinrecoveredValue180;
            }
            }
            int recoveredValue184 = (recoveredValue178 & recoveredValue183);
            if (recoveredValue184 == 0) {
               com.spire.presentation.packages.sprbnfa recoveredValue185 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
               joinrecoveredValue186: {
         if (recoveredValue185 != null) {
                  
                  break joinrecoveredValue186;
               } else {
                  int recoveredValue188 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u201D_;
                  int recoveredValue189 = (7 * recoveredValue188);
                  int recoveredValue190 = recoveredValue189;
                  com.spire.presentation.packages.sprfrfa recoveredValue195 = new com.spire.presentation.packages.sprfrfa((int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u2020_)), (double[][])((((com.spire.presentation.packages.sprumfa)(this)).spr_u203C_)));
                  ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_ = recoveredValue195;
                  int recoveredValue196 = 0;
                  int recoveredValue197 = (int)(recoveredValue196);
                  int recoveredValue212;
                  tryExitrecoveredValue198: {
            try {
                     com.spire.presentation.packages.sprbnfa recoveredValue199 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
                     ((com.spire.presentation.packages.sprbnfa)(recoveredValue199)).spr_u2540__u2019__uFEFF__u2014_((int)(recoveredValue190));
                     int recoveredValue200 = 1;
                     recoveredValue197 = (int)(recoveredValue200);
                     recoveredValue212 = (int)(recoveredValue200);
                     break tryExitrecoveredValue198;
                  } catch (java.lang.OutOfMemoryError recoveredValue202) {
                     int recoveredValue203 = recoveredValue197;
                     if (recoveredValue203 != 0) {
                        
                        break joinrecoveredValue186;
                     } else {
                        com.spire.presentation.packages.sprwsfa recoveredValue209 = new com.spire.presentation.packages.sprwsfa((int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u2020_)), (double[][])((((com.spire.presentation.packages.sprumfa)(this)).spr_u203C_)));
                        ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_ = recoveredValue209;
                        com.spire.presentation.packages.sprbnfa recoveredValue210 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
                        ((com.spire.presentation.packages.sprbnfa)(recoveredValue210)).spr_u2540__u2019__uFEFF__u2014_((int)(recoveredValue190));
                        
                        break joinrecoveredValue186;
                     }
                  }
                  }
                  if (recoveredValue212 != 0) {
                     
                     break joinrecoveredValue186;
                  } else {
                     com.spire.presentation.packages.sprwsfa recoveredValue218 = new com.spire.presentation.packages.sprwsfa((int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u2020_)), (double[][])((((com.spire.presentation.packages.sprumfa)(this)).spr_u203C_)));
                     ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_ = recoveredValue218;
                     com.spire.presentation.packages.sprbnfa recoveredValue219 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
                     ((com.spire.presentation.packages.sprbnfa)(recoveredValue219)).spr_u2540__u2019__uFEFF__u2014_((int)(recoveredValue190));
                     
                     break joinrecoveredValue186;
                  }
               }
               }
               int recoveredValue221 = 0;
               int recoveredValue222 = (int)(recoveredValue221);
               int recoveredValue223 = (int)(0);
               looprecoveredValue224: while (true) {
                  int recoveredValue225 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2525__uFEFF__u2014_();
                  if (recoveredValue223 >= recoveredValue225) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprbnfa recoveredValue226 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
                     int recoveredValue227 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u222B__u00AC_();
                     int recoveredValue228 = (recoveredValue222 * recoveredValue227);
                     int recoveredValue229 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u222B__u00AC_();
                     int recoveredValue230 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u250E__u250A_();
                     int recoveredValue231 = (recoveredValue230 + recoveredValue222);
                     ((com.spire.presentation.packages.sprbnfa)(recoveredValue226)).spr_u258C__u2019__uFEFF__u2014_((int[])(arg1), (int)(recoveredValue228), (int)(recoveredValue229), (int)(recoveredValue231));
                     int recoveredValue232 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2109__u2513_();
                     int recoveredValue233 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u201D_;
                     int recoveredValue234 = (recoveredValue232 % recoveredValue233);
                     if (recoveredValue234 != 0) {
                        int recoveredValue235 = recoveredValue222 + (1);
                        int recoveredValue236 = (int)(recoveredValue235);
                        int recoveredValue237 = (int)(recoveredValue235);
                        recoveredValue222 = recoveredValue236;
                        recoveredValue223 = recoveredValue237;
                        continue looprecoveredValue224;
                     } else {
                        int recoveredValue238 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2518__u250A_();
                        int recoveredValue239 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2020_;
                        int recoveredValue246;
                        joinrecoveredValue240: {
                  if (recoveredValue238 != recoveredValue239) {
                           recoveredValue246 = (int)(0);
                           break joinrecoveredValue240;
                        } else {
                           int recoveredValue242 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2525__uFEFF__u2014_();
                           int recoveredValue243 = (recoveredValue242 - 1);
                           if (recoveredValue222 != recoveredValue243) {
                              recoveredValue246 = (int)(0);
                              break joinrecoveredValue240;
                           } else {
                              recoveredValue246 = (int)(1);
                              break joinrecoveredValue240;
                           }
                        }
                        }
                        int recoveredValue247 = recoveredValue246;
                        if (recoveredValue247 == 0) {
                           com.spire.presentation.packages.sprbnfa recoveredValue248 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
                           int recoveredValue249 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u250E__u250A_();
                           int recoveredValue250 = (recoveredValue249 + recoveredValue222);
                           int recoveredValue251 = (recoveredValue250 - 3);
                           this.spr_u25A5__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprbnfa)(recoveredValue248), (int)(recoveredValue251));
                           int recoveredValue252 = recoveredValue222 + (1);
                           int recoveredValue253 = (int)(recoveredValue252);
                           int recoveredValue254 = (int)(recoveredValue252);
                           recoveredValue222 = recoveredValue253;
                           recoveredValue223 = recoveredValue254;
                           continue looprecoveredValue224;
                        } else {
                           int recoveredValue255 = 0;
                           int recoveredValue256 = (int)(recoveredValue255);
                           int recoveredValue257 = (int)(0);
                           looprecoveredValue258: while (true) {
                              if (recoveredValue257 > 3) {
                                 int recoveredValue259 = recoveredValue222 + (1);
                                 int recoveredValue260 = (int)(recoveredValue259);
                                 int recoveredValue261 = (int)(recoveredValue259);
                                 recoveredValue222 = recoveredValue260;
                                 recoveredValue223 = recoveredValue261;
                                 continue looprecoveredValue224;
                              } else {
                                 com.spire.presentation.packages.sprbnfa recoveredValue262 = ((com.spire.presentation.packages.sprumfa)(this)).spr_u2031_;
                                 int recoveredValue263 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u250E__u250A_();
                                 int recoveredValue264 = (recoveredValue263 + recoveredValue222);
                                 int recoveredValue265 = (recoveredValue264 + recoveredValue256);
                                 int recoveredValue266 = recoveredValue256 + (1);
                                 int recoveredValue267 = (recoveredValue265 - 3);
                                 this.spr_u25A5__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprbnfa)(recoveredValue262), (int)(recoveredValue267));
                                 int recoveredValue268 = (int)(recoveredValue266);
                                 int recoveredValue269 = (int)(recoveredValue266);
                                 recoveredValue256 = recoveredValue268;
                                 recoveredValue257 = recoveredValue269;
                                 continue looprecoveredValue258;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprfrfa recoveredValue274 = new com.spire.presentation.packages.sprfrfa((int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.sprumfa)(this)).spr_u2020_)), (double[][])((((com.spire.presentation.packages.sprumfa)(this)).spr_u203C_)));
               com.spire.presentation.packages.sprfrfa recoveredValue275 = recoveredValue274;
               ((com.spire.presentation.packages.sprfrfa)(recoveredValue275)).spr_u2508__u201C__uFEFF__u2014_((int[])(arg1));
               int recoveredValue276 = 0;
               int recoveredValue277 = (int)(recoveredValue276);
               int recoveredValue278 = (int)(0);
               looprecoveredValue279: while (true) {
                  int recoveredValue280 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u2525__uFEFF__u2014_();
                  if (recoveredValue278 >= recoveredValue280) {
                     return;
                  } else {
                     int recoveredValue281 = recoveredValue277 + (1);
                     this.spr_u25A5__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprbnfa)(recoveredValue275), (int)(recoveredValue277));
                     int recoveredValue282 = (int)(recoveredValue281);
                     int recoveredValue283 = (int)(recoveredValue281);
                     recoveredValue277 = recoveredValue282;
                     recoveredValue278 = recoveredValue283;
                     continue looprecoveredValue279;
                  }
               }
            }
         }
      }
   }

   private void spr_u25A5__u2019__uFEFF__u2014_(sprbnfa arg0, int arg1) {
      sprcrfa var3;
      if (arg1 >= 0 && (var3 = this.spr_uFE3B__u201C__uFEFF__u2014_(new sprcrfa(0, arg1, this.spr_u201D_, 1)).spr_u215C__u2530_()).spr_u222B__u00AC_() > 0 && var3.spr_u2525__uFEFF__u2014_() > 0) {
         int var4 = var3.spr_u2580__u2509_();
         int var5 = var3.spr_u250E__u250A_();
         sprisfa var6;
         int var7 = (var6 = sprlufa.spr_u2555__u2019__uFEFF__u2014_(var3.spr_u215C__u2530_())).spr_u2534__u2026_().spr_u222B__u00AC_();
         int var8 = 0;
         int var9 = var3.spr_u222B__u00AC_() * var3.spr_u2525__uFEFF__u2014_();
         int var10 = var6.spr_u2534__u2026_().spr_u222B__u00AC_();
         int var11 = var6.spr_u2534__u2026_().spr_u2525__uFEFF__u2014_();
         int var12 = 0;
         int var13 = 0;
         double var14 = this.spr_u2528__u201C__uFEFF__u2014_();
         double var16 = this.spr_u00A9__u201C__uFEFF__u2014_();
         sprfwa var18 = this.spr_u2031__u00B6__uFEFF__u2014_();

         while(var8 < var9) {
            int var19;
            if ((var19 = var4 + var12 + var10) > var3.spr_u2109__u2513_()) {
               var10 -= var19 - var3.spr_u2109__u2513_();
            }

            int var20;
            if ((var20 = var5 + var13 + var11) > var3.spr_u2518__u250A_()) {
               var11 -= var20 - var3.spr_u2518__u250A_();
            }

            int var21;
            for(int var10000 = var21 = 0; var10000 < var11; var10000 = var21) {
               int var22;
               for(int var27 = var22 = 0; var27 < var10; var27 = var22) {
                  int var23 = (int)(var14 * ((double)(var22 + var4 + var12) + (double)0.5F));
                  int var24 = (int)(var16 * ((double)(var21 + var5 + var13) + (double)0.5F));
                  Color var25 = arg0.spr_u2120__u2019__uFEFF__u2014_(var23, var24);
                  int[] var28 = var6.spr_u2020__u250D_();
                  int var10001 = var22 + var21 * var7;
                  int var10002 = sprlufa.spr_u2593__u2019__uFEFF__u2014_(var25);
                  ++var22;
                  var28[var10001] = var10002;
               }

               ++var21;
            }

            sprcrfa var26 = new sprcrfa(var4 + var12, var5 + var13, var10, var11);
            var18.spr_u25A0__u2018_(var26.spr_u215C__u2530_(), var6.spr_u2020__u250D_(), var26.spr_u2528__u2502_().spr_u215C__u2530_(), new sprkrfa(var26.spr_u2109__u2513_(), var26.spr_u2518__u250A_()));
            var8 += var10 * var11;
            if (var11 > 1) {
               var13 += var11;
            } else if ((var12 += var10) >= var3.spr_u222B__u00AC_()) {
               var12 = 0;
               int var29 = var6.spr_u2534__u2026_().spr_u222B__u00AC_();
               ++var13;
               var10 = var29;
            }
         }
      }

   }

   private static double[][] spr_u2595__u201C__uFEFF__u2014_(double arg0, double arg1) {
      double[][] recoveredValue0 = new double[7][7];
      double[][] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = -3;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(-3);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 > 3) {
            return (double[][])(recoveredValue1);
         } else {
            double recoveredValue6 = (double)(recoveredValue3);
            double recoveredValue7 = (recoveredValue6 * arg1);
            double recoveredValue8 = recoveredValue7;
            double recoveredValue9 = (recoveredValue8 * 3.141592653589793D);
            double recoveredValue10 = com.spire.presentation.packages.sprrgga.spr_u2023__u203B__uFEFF__u2014_((double)(recoveredValue9));
            double recoveredValue11 = (3.0D * recoveredValue10);
            double recoveredValue12 = (recoveredValue8 * 3.141592653589793D);
            double recoveredValue13 = (recoveredValue12 / 3.0D);
            double recoveredValue14 = com.spire.presentation.packages.sprrgga.spr_u2023__u203B__uFEFF__u2014_((double)(recoveredValue13));
            double recoveredValue15 = (recoveredValue11 * recoveredValue14);
            double recoveredValue16 = (9.869604401089358D * recoveredValue8);
            double recoveredValue17 = (recoveredValue16 * recoveredValue8);
            double recoveredValue18 = (recoveredValue15 / recoveredValue17);
            double recoveredValue19 = recoveredValue18;
            boolean recoveredValue20 = com.spire.presentation.packages.sprssja.spr_u2122__u233C__uFEFF__u2014_((double)(recoveredValue18));
            if ((recoveredValue20 ? 1 : 0) == 0) {
               int recoveredValue21 = -3;
               int recoveredValue22 = (int)(recoveredValue21);
               int recoveredValue23 = (int)(-3);
               looprecoveredValue24: while (true) {
                  if (recoveredValue23 > 3) {
                     int recoveredValue25 = recoveredValue3 + (1);
                     int recoveredValue26 = (int)(recoveredValue25);
                     int recoveredValue27 = (int)(recoveredValue25);
                     recoveredValue3 = recoveredValue26;
                     recoveredValue4 = recoveredValue27;
                     continue looprecoveredValue5;
                  } else {
                     double recoveredValue28 = (double)(recoveredValue22);
                     double recoveredValue29 = (recoveredValue28 * arg0);
                     double recoveredValue30 = recoveredValue29;
                     double recoveredValue31 = (recoveredValue30 * 3.141592653589793D);
                     double recoveredValue32 = com.spire.presentation.packages.sprrgga.spr_u2023__u203B__uFEFF__u2014_((double)(recoveredValue31));
                     double recoveredValue33 = (3.0D * recoveredValue32);
                     double recoveredValue34 = (recoveredValue30 * 3.141592653589793D);
                     double recoveredValue35 = (recoveredValue34 / 3.0D);
                     double recoveredValue36 = com.spire.presentation.packages.sprrgga.spr_u2023__u203B__uFEFF__u2014_((double)(recoveredValue35));
                     double recoveredValue37 = (recoveredValue33 * recoveredValue36);
                     double recoveredValue38 = (9.869604401089358D * recoveredValue30);
                     double recoveredValue39 = (recoveredValue38 * recoveredValue30);
                     double recoveredValue40 = (recoveredValue37 / recoveredValue39);
                     double recoveredValue41 = recoveredValue40;
                     boolean recoveredValue42 = com.spire.presentation.packages.sprssja.spr_u2122__u233C__uFEFF__u2014_((double)(recoveredValue40));
                     if ((recoveredValue42 ? 1 : 0) == 0) {
                        double recoveredValue43 = (recoveredValue41 * recoveredValue19);
                        double recoveredValue44 = recoveredValue43;
                        int recoveredValue45 = (recoveredValue22 + 3);
                        double[] recoveredValue46 = recoveredValue1[recoveredValue45];
                        int recoveredValue47 = (recoveredValue3 + 3);
                        int recoveredValue48 = recoveredValue22 + (1);
                        recoveredValue46[recoveredValue47] = recoveredValue44;
                        int recoveredValue49 = (int)(recoveredValue48);
                        int recoveredValue50 = (int)(recoveredValue48);
                        recoveredValue22 = recoveredValue49;
                        recoveredValue23 = recoveredValue50;
                        continue looprecoveredValue24;
                     } else {
                        double recoveredValue51 = 1.0D;
                        double recoveredValue52 = (recoveredValue51 * recoveredValue19);
                        double recoveredValue53 = recoveredValue52;
                        int recoveredValue54 = (recoveredValue22 + 3);
                        double[] recoveredValue55 = recoveredValue1[recoveredValue54];
                        int recoveredValue56 = (recoveredValue3 + 3);
                        int recoveredValue57 = recoveredValue22 + (1);
                        recoveredValue55[recoveredValue56] = recoveredValue53;
                        int recoveredValue58 = (int)(recoveredValue57);
                        int recoveredValue59 = (int)(recoveredValue57);
                        recoveredValue22 = recoveredValue58;
                        recoveredValue23 = recoveredValue59;
                        continue looprecoveredValue24;
                     }
                  }
               }
            } else {
               double recoveredValue60 = 1.0D;
               int recoveredValue61 = -3;
               int recoveredValue62 = (int)(recoveredValue61);
               int recoveredValue63 = (int)(-3);
               looprecoveredValue64: while (true) {
                  if (recoveredValue63 > 3) {
                     int recoveredValue65 = recoveredValue3 + (1);
                     int recoveredValue66 = (int)(recoveredValue65);
                     int recoveredValue67 = (int)(recoveredValue65);
                     recoveredValue3 = recoveredValue66;
                     recoveredValue4 = recoveredValue67;
                     continue looprecoveredValue5;
                  } else {
                     double recoveredValue68 = (double)(recoveredValue62);
                     double recoveredValue69 = (recoveredValue68 * arg0);
                     double recoveredValue70 = recoveredValue69;
                     double recoveredValue71 = (recoveredValue70 * 3.141592653589793D);
                     double recoveredValue72 = com.spire.presentation.packages.sprrgga.spr_u2023__u203B__uFEFF__u2014_((double)(recoveredValue71));
                     double recoveredValue73 = (3.0D * recoveredValue72);
                     double recoveredValue74 = (recoveredValue70 * 3.141592653589793D);
                     double recoveredValue75 = (recoveredValue74 / 3.0D);
                     double recoveredValue76 = com.spire.presentation.packages.sprrgga.spr_u2023__u203B__uFEFF__u2014_((double)(recoveredValue75));
                     double recoveredValue77 = (recoveredValue73 * recoveredValue76);
                     double recoveredValue78 = (9.869604401089358D * recoveredValue70);
                     double recoveredValue79 = (recoveredValue78 * recoveredValue70);
                     double recoveredValue80 = (recoveredValue77 / recoveredValue79);
                     double recoveredValue81 = recoveredValue80;
                     boolean recoveredValue82 = com.spire.presentation.packages.sprssja.spr_u2122__u233C__uFEFF__u2014_((double)(recoveredValue80));
                     if ((recoveredValue82 ? 1 : 0) == 0) {
                        double recoveredValue83 = (recoveredValue81 * recoveredValue60);
                        double recoveredValue84 = recoveredValue83;
                        int recoveredValue85 = (recoveredValue62 + 3);
                        double[] recoveredValue86 = recoveredValue1[recoveredValue85];
                        int recoveredValue87 = (recoveredValue3 + 3);
                        int recoveredValue88 = recoveredValue62 + (1);
                        recoveredValue86[recoveredValue87] = recoveredValue84;
                        int recoveredValue89 = (int)(recoveredValue88);
                        int recoveredValue90 = (int)(recoveredValue88);
                        recoveredValue62 = recoveredValue89;
                        recoveredValue63 = recoveredValue90;
                        continue looprecoveredValue64;
                     } else {
                        double recoveredValue91 = 1.0D;
                        double recoveredValue92 = (recoveredValue91 * recoveredValue60);
                        double recoveredValue93 = recoveredValue92;
                        int recoveredValue94 = (recoveredValue62 + 3);
                        double[] recoveredValue95 = recoveredValue1[recoveredValue94];
                        int recoveredValue96 = (recoveredValue3 + 3);
                        int recoveredValue97 = recoveredValue62 + (1);
                        recoveredValue95[recoveredValue96] = recoveredValue93;
                        int recoveredValue98 = (int)(recoveredValue97);
                        int recoveredValue99 = (int)(recoveredValue97);
                        recoveredValue62 = recoveredValue98;
                        recoveredValue63 = recoveredValue99;
                        continue looprecoveredValue64;
                     }
                  }
               }
            }
         }
      }
   }
}
