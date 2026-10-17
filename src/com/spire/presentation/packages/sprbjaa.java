package com.spire.presentation.packages;

@sprtea
public class sprbjaa extends sprjlaa {
   private sprqyo spr_u203C_;
   private String spr_u201D_ = "";
   private static final sprusca spr_u2031_;

   @sprtea
   public sprqyo spr_u2544__u25A8_/* $VF was: spr╄▨ */() {
      return this.spr_u203C_;
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "http://schemas.openxmlformats.org/officeDocument/2006/custom-properties";
      astring[1] = "http://schemas.openxmlformats.org/officeDocument/2006/extended-properties";
      spr_u2031_ = new sprusca(astring);
   }

   @sprtea
   public sprbjaa(sprniga sprniga, sprbmaa sprbmaa) {
      super(sprniga, sprbmaa);
   }

   @sprtea
   public void spr_u2026__u25A6_/* $VF was: spr…▦ */(sprqyo sprqyo) {
      this.spr_u203C_ = sprqyo;
   }

   @sprtea
   public sprbjaa(sprqyo sprqyo, sprbmaa sprbmaa) {
      super(sprqyo.spr_u25D1__u250D_/* $VF was: spr◑┍ */(), sprbmaa);
      this.spr_u203C_ = sprqyo;
      this.spr_u2121__u25A7_/* $VF was: spr℡▧ */(super.spr_u2586__u2542_/* $VF was: spr▆╂ */());
   }

   @Override
   public int spr_u232E__u25A6_/* $VF was: spr⌮▦ */() {
      return sprvjaa.spr_u25D1__u25A6_/* $VF was: spr◑▦ */(this.spr_u2540_/* $VF was: spr╀ */());
   }

   @sprtea
   public sprbjaa(spreen spreen, sprqyo sprqyo, sprbmaa sprbmaa) {
      super(spreen, sprbmaa);
      this.spr_u203C_ = sprqyo;
   }

   private void spr_u2121__u25A7_(com.spire.presentation.packages.sprlnga arg0) {
      com.spire.presentation.packages.sprusca recoveredValue0 = com.spire.presentation.packages.sprbjaa.spr_u2031_;
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A0__u250E_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprusca)(recoveredValue0)).spr_u2327__u2157_((java.lang.String)(recoveredValue1));
      switch (recoveredValue2) {
         case 0: {
         com.spire.presentation.packages.sprbjaa recoveredValue3 = (com.spire.presentation.packages.sprbjaa)(this);
         looprecoveredValue4: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprbjaa recoveredValue5 = (com.spire.presentation.packages.sprbjaa)(recoveredValue3);
               recoveredValue3 = recoveredValue5;
               continue looprecoveredValue4;
            } else {
               java.lang.String recoveredValue6 = "custProperties";
               ((com.spire.presentation.packages.sprbjaa)(recoveredValue3)).spr_u201D_ = recoveredValue6;
               int recoveredValue7 = 0;
               int recoveredValue8 = (int)(recoveredValue7);
               int recoveredValue9 = (int)(0);
               looprecoveredValue10: while (true) {
                  int recoveredValue11 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2539__u2030__uFEFF__u2014_();
                  if (recoveredValue9 >= recoveredValue11) {
                     return;
                  } else {
                     java.lang.String recoveredValue12 = "xmlns";
                     ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2328__u2031__uFEFF__u2014_((int)(recoveredValue8));
                     java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u258D__u250F_();
                     boolean recoveredValue14 = ((java.lang.String)(recoveredValue12)).equals((java.lang.Object)(recoveredValue13));
                     if ((recoveredValue14 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprbmaa recoveredValue15 = ((com.spire.presentation.packages.sprjlaa)(this)).spr_u201D_;
                        com.spire.presentation.packages.sprehaa recoveredValue16 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue15)).spr_u2154__u25A9_();
                        java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprbjaa)(this)).spr_u201D_;
                        java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                        java.lang.String recoveredValue19 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                        ((com.spire.presentation.packages.sprehaa)(recoveredValue16)).spr_u2339__u25A4_((java.lang.String)(recoveredValue17), (java.lang.String)(recoveredValue18), (java.lang.String)(recoveredValue19));
                        java.lang.String recoveredValue20 = "space";
                        java.lang.String recoveredValue21 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                        boolean recoveredValue22 = ((java.lang.String)(recoveredValue20)).equals((java.lang.Object)(recoveredValue21));
                        if ((recoveredValue22 ? 1 : 0) == 0) {
                           int recoveredValue23 = recoveredValue8 + (1);
                           int recoveredValue24 = (int)(recoveredValue23);
                           int recoveredValue25 = (int)(recoveredValue23);
                           recoveredValue8 = recoveredValue24;
                           recoveredValue9 = recoveredValue25;
                           continue looprecoveredValue10;
                        } else {
                           java.lang.String recoveredValue26 = "preserve";
                           java.lang.String recoveredValue27 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                           boolean recoveredValue28 = ((java.lang.String)(recoveredValue26)).equals((java.lang.Object)(recoveredValue27));
                           if ((recoveredValue28 ? 1 : 0) == 0) {
                              int recoveredValue29 = recoveredValue8 + (1);
                              int recoveredValue30 = (int)(recoveredValue29);
                              int recoveredValue31 = (int)(recoveredValue29);
                              recoveredValue8 = recoveredValue30;
                              recoveredValue9 = recoveredValue31;
                              continue looprecoveredValue10;
                           } else {
                              ((com.spire.presentation.packages.sprbjaa)(this)).spr_u232B__u2542_((boolean)(((1 & 1) != 0)));
                              int recoveredValue32 = recoveredValue8 + (1);
                              int recoveredValue33 = (int)(recoveredValue32);
                              int recoveredValue34 = (int)(recoveredValue32);
                              recoveredValue8 = recoveredValue33;
                              recoveredValue9 = recoveredValue34;
                              continue looprecoveredValue10;
                           }
                        }
                     } else {
                        java.lang.String recoveredValue35 = "uri";
                        java.lang.String recoveredValue36 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                        boolean recoveredValue37 = ((java.lang.String)(recoveredValue35)).equals((java.lang.Object)(recoveredValue36));
                        if ((recoveredValue37 ? 1 : 0) == 0) {
                           java.lang.String recoveredValue38 = "space";
                           java.lang.String recoveredValue39 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                           boolean recoveredValue40 = ((java.lang.String)(recoveredValue38)).equals((java.lang.Object)(recoveredValue39));
                           if ((recoveredValue40 ? 1 : 0) == 0) {
                              int recoveredValue41 = recoveredValue8 + (1);
                              int recoveredValue42 = (int)(recoveredValue41);
                              int recoveredValue43 = (int)(recoveredValue41);
                              recoveredValue8 = recoveredValue42;
                              recoveredValue9 = recoveredValue43;
                              continue looprecoveredValue10;
                           } else {
                              java.lang.String recoveredValue44 = "preserve";
                              java.lang.String recoveredValue45 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                              boolean recoveredValue46 = ((java.lang.String)(recoveredValue44)).equals((java.lang.Object)(recoveredValue45));
                              if ((recoveredValue46 ? 1 : 0) == 0) {
                                 int recoveredValue47 = recoveredValue8 + (1);
                                 int recoveredValue48 = (int)(recoveredValue47);
                                 int recoveredValue49 = (int)(recoveredValue47);
                                 recoveredValue8 = recoveredValue48;
                                 recoveredValue9 = recoveredValue49;
                                 continue looprecoveredValue10;
                              } else {
                                 ((com.spire.presentation.packages.sprbjaa)(this)).spr_u232B__u2542_((boolean)(((1 & 1) != 0)));
                                 int recoveredValue50 = recoveredValue8 + (1);
                                 int recoveredValue51 = (int)(recoveredValue50);
                                 int recoveredValue52 = (int)(recoveredValue50);
                                 recoveredValue8 = recoveredValue51;
                                 recoveredValue9 = recoveredValue52;
                                 continue looprecoveredValue10;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprbmaa recoveredValue53 = ((com.spire.presentation.packages.sprjlaa)(this)).spr_u201D_;
                           com.spire.presentation.packages.sprehaa recoveredValue54 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue53)).spr_u2154__u25A9_();
                           java.lang.String recoveredValue55 = ((com.spire.presentation.packages.sprbjaa)(this)).spr_u201D_;
                           java.lang.String recoveredValue56 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                           java.lang.String recoveredValue57 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                           ((com.spire.presentation.packages.sprehaa)(recoveredValue54)).spr_u2339__u25A4_((java.lang.String)(recoveredValue55), (java.lang.String)(recoveredValue56), (java.lang.String)(recoveredValue57));
                           java.lang.String recoveredValue58 = "space";
                           java.lang.String recoveredValue59 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                           boolean recoveredValue60 = ((java.lang.String)(recoveredValue58)).equals((java.lang.Object)(recoveredValue59));
                           if ((recoveredValue60 ? 1 : 0) == 0) {
                              int recoveredValue61 = recoveredValue8 + (1);
                              int recoveredValue62 = (int)(recoveredValue61);
                              int recoveredValue63 = (int)(recoveredValue61);
                              recoveredValue8 = recoveredValue62;
                              recoveredValue9 = recoveredValue63;
                              continue looprecoveredValue10;
                           } else {
                              java.lang.String recoveredValue64 = "preserve";
                              java.lang.String recoveredValue65 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                              boolean recoveredValue66 = ((java.lang.String)(recoveredValue64)).equals((java.lang.Object)(recoveredValue65));
                              if ((recoveredValue66 ? 1 : 0) == 0) {
                                 int recoveredValue67 = recoveredValue8 + (1);
                                 int recoveredValue68 = (int)(recoveredValue67);
                                 int recoveredValue69 = (int)(recoveredValue67);
                                 recoveredValue8 = recoveredValue68;
                                 recoveredValue9 = recoveredValue69;
                                 continue looprecoveredValue10;
                              } else {
                                 ((com.spire.presentation.packages.sprbjaa)(this)).spr_u232B__u2542_((boolean)(((1 & 1) != 0)));
                                 int recoveredValue70 = recoveredValue8 + (1);
                                 int recoveredValue71 = (int)(recoveredValue70);
                                 int recoveredValue72 = (int)(recoveredValue70);
                                 recoveredValue8 = recoveredValue71;
                                 recoveredValue9 = recoveredValue72;
                                 continue looprecoveredValue10;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
         }
         case 1: {
         java.lang.String recoveredValue73 = "appProperties";
         ((com.spire.presentation.packages.sprbjaa)(this)).spr_u201D_ = recoveredValue73;
         int recoveredValue74 = 0;
         int recoveredValue75 = (int)(recoveredValue74);
         int recoveredValue76 = (int)(0);
         looprecoveredValue77: while (true) {
            int recoveredValue78 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2539__u2030__uFEFF__u2014_();
            if (recoveredValue76 >= recoveredValue78) {
               return;
            } else {
               java.lang.String recoveredValue79 = "xmlns";
               ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2328__u2031__uFEFF__u2014_((int)(recoveredValue75));
               java.lang.String recoveredValue80 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u258D__u250F_();
               boolean recoveredValue81 = ((java.lang.String)(recoveredValue79)).equals((java.lang.Object)(recoveredValue80));
               if ((recoveredValue81 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprbmaa recoveredValue82 = ((com.spire.presentation.packages.sprjlaa)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprehaa recoveredValue83 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue82)).spr_u2154__u25A9_();
                  java.lang.String recoveredValue84 = ((com.spire.presentation.packages.sprbjaa)(this)).spr_u201D_;
                  java.lang.String recoveredValue85 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                  java.lang.String recoveredValue86 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                  ((com.spire.presentation.packages.sprehaa)(recoveredValue83)).spr_u2339__u25A4_((java.lang.String)(recoveredValue84), (java.lang.String)(recoveredValue85), (java.lang.String)(recoveredValue86));
                  java.lang.String recoveredValue87 = "space";
                  java.lang.String recoveredValue88 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                  boolean recoveredValue89 = ((java.lang.String)(recoveredValue87)).equals((java.lang.Object)(recoveredValue88));
                  if ((recoveredValue89 ? 1 : 0) == 0) {
                     int recoveredValue90 = recoveredValue75 + (1);
                     int recoveredValue91 = (int)(recoveredValue90);
                     int recoveredValue92 = (int)(recoveredValue90);
                     recoveredValue75 = recoveredValue91;
                     recoveredValue76 = recoveredValue92;
                     continue looprecoveredValue77;
                  } else {
                     java.lang.String recoveredValue93 = "preserve";
                     java.lang.String recoveredValue94 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                     boolean recoveredValue95 = ((java.lang.String)(recoveredValue93)).equals((java.lang.Object)(recoveredValue94));
                     if ((recoveredValue95 ? 1 : 0) == 0) {
                        int recoveredValue96 = recoveredValue75 + (1);
                        int recoveredValue97 = (int)(recoveredValue96);
                        int recoveredValue98 = (int)(recoveredValue96);
                        recoveredValue75 = recoveredValue97;
                        recoveredValue76 = recoveredValue98;
                        continue looprecoveredValue77;
                     } else {
                        ((com.spire.presentation.packages.sprbjaa)(this)).spr_u232B__u2542_((boolean)(((1 & 1) != 0)));
                        int recoveredValue99 = recoveredValue75 + (1);
                        int recoveredValue100 = (int)(recoveredValue99);
                        int recoveredValue101 = (int)(recoveredValue99);
                        recoveredValue75 = recoveredValue100;
                        recoveredValue76 = recoveredValue101;
                        continue looprecoveredValue77;
                     }
                  }
               } else {
                  java.lang.String recoveredValue102 = "uri";
                  java.lang.String recoveredValue103 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                  boolean recoveredValue104 = ((java.lang.String)(recoveredValue102)).equals((java.lang.Object)(recoveredValue103));
                  if ((recoveredValue104 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue105 = "space";
                     java.lang.String recoveredValue106 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                     boolean recoveredValue107 = ((java.lang.String)(recoveredValue105)).equals((java.lang.Object)(recoveredValue106));
                     if ((recoveredValue107 ? 1 : 0) == 0) {
                        int recoveredValue108 = recoveredValue75 + (1);
                        int recoveredValue109 = (int)(recoveredValue108);
                        int recoveredValue110 = (int)(recoveredValue108);
                        recoveredValue75 = recoveredValue109;
                        recoveredValue76 = recoveredValue110;
                        continue looprecoveredValue77;
                     } else {
                        java.lang.String recoveredValue111 = "preserve";
                        java.lang.String recoveredValue112 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                        boolean recoveredValue113 = ((java.lang.String)(recoveredValue111)).equals((java.lang.Object)(recoveredValue112));
                        if ((recoveredValue113 ? 1 : 0) == 0) {
                           int recoveredValue114 = recoveredValue75 + (1);
                           int recoveredValue115 = (int)(recoveredValue114);
                           int recoveredValue116 = (int)(recoveredValue114);
                           recoveredValue75 = recoveredValue115;
                           recoveredValue76 = recoveredValue116;
                           continue looprecoveredValue77;
                        } else {
                           ((com.spire.presentation.packages.sprbjaa)(this)).spr_u232B__u2542_((boolean)(((1 & 1) != 0)));
                           int recoveredValue117 = recoveredValue75 + (1);
                           int recoveredValue118 = (int)(recoveredValue117);
                           int recoveredValue119 = (int)(recoveredValue117);
                           recoveredValue75 = recoveredValue118;
                           recoveredValue76 = recoveredValue119;
                           continue looprecoveredValue77;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprbmaa recoveredValue120 = ((com.spire.presentation.packages.sprjlaa)(this)).spr_u201D_;
                     com.spire.presentation.packages.sprehaa recoveredValue121 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue120)).spr_u2154__u25A9_();
                     java.lang.String recoveredValue122 = ((com.spire.presentation.packages.sprbjaa)(this)).spr_u201D_;
                     java.lang.String recoveredValue123 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                     java.lang.String recoveredValue124 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                     ((com.spire.presentation.packages.sprehaa)(recoveredValue121)).spr_u2339__u25A4_((java.lang.String)(recoveredValue122), (java.lang.String)(recoveredValue123), (java.lang.String)(recoveredValue124));
                     java.lang.String recoveredValue125 = "space";
                     java.lang.String recoveredValue126 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                     boolean recoveredValue127 = ((java.lang.String)(recoveredValue125)).equals((java.lang.Object)(recoveredValue126));
                     if ((recoveredValue127 ? 1 : 0) == 0) {
                        int recoveredValue128 = recoveredValue75 + (1);
                        int recoveredValue129 = (int)(recoveredValue128);
                        int recoveredValue130 = (int)(recoveredValue128);
                        recoveredValue75 = recoveredValue129;
                        recoveredValue76 = recoveredValue130;
                        continue looprecoveredValue77;
                     } else {
                        java.lang.String recoveredValue131 = "preserve";
                        java.lang.String recoveredValue132 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                        boolean recoveredValue133 = ((java.lang.String)(recoveredValue131)).equals((java.lang.Object)(recoveredValue132));
                        if ((recoveredValue133 ? 1 : 0) == 0) {
                           int recoveredValue134 = recoveredValue75 + (1);
                           int recoveredValue135 = (int)(recoveredValue134);
                           int recoveredValue136 = (int)(recoveredValue134);
                           recoveredValue75 = recoveredValue135;
                           recoveredValue76 = recoveredValue136;
                           continue looprecoveredValue77;
                        } else {
                           ((com.spire.presentation.packages.sprbjaa)(this)).spr_u232B__u2542_((boolean)(((1 & 1) != 0)));
                           int recoveredValue137 = recoveredValue75 + (1);
                           int recoveredValue138 = (int)(recoveredValue137);
                           int recoveredValue139 = (int)(recoveredValue137);
                           recoveredValue75 = recoveredValue138;
                           recoveredValue76 = recoveredValue139;
                           continue looprecoveredValue77;
                        }
                     }
                  }
               }
            }
         }
         }
         default: {
         java.lang.String recoveredValue140 = "hdr";
         java.lang.String recoveredValue141 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
         boolean recoveredValue142 = ((java.lang.String)(recoveredValue140)).equals((java.lang.Object)(recoveredValue141));
         if ((recoveredValue142 ? 1 : 0) == 0) {
            java.lang.String recoveredValue143 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
            ((com.spire.presentation.packages.sprbjaa)(this)).spr_u201D_ = recoveredValue143;
            int recoveredValue144 = 0;
            int recoveredValue145 = (int)(recoveredValue144);
            int recoveredValue146 = (int)(0);
            looprecoveredValue147: while (true) {
               int recoveredValue148 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2539__u2030__uFEFF__u2014_();
               if (recoveredValue146 >= recoveredValue148) {
                  return;
               } else {
                  java.lang.String recoveredValue149 = "xmlns";
                  ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2328__u2031__uFEFF__u2014_((int)(recoveredValue145));
                  java.lang.String recoveredValue150 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u258D__u250F_();
                  boolean recoveredValue151 = ((java.lang.String)(recoveredValue149)).equals((java.lang.Object)(recoveredValue150));
                  if ((recoveredValue151 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprbmaa recoveredValue152 = ((com.spire.presentation.packages.sprjlaa)(this)).spr_u201D_;
                     com.spire.presentation.packages.sprehaa recoveredValue153 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue152)).spr_u2154__u25A9_();
                     java.lang.String recoveredValue154 = ((com.spire.presentation.packages.sprbjaa)(this)).spr_u201D_;
                     java.lang.String recoveredValue155 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                     java.lang.String recoveredValue156 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                     ((com.spire.presentation.packages.sprehaa)(recoveredValue153)).spr_u2339__u25A4_((java.lang.String)(recoveredValue154), (java.lang.String)(recoveredValue155), (java.lang.String)(recoveredValue156));
                     java.lang.String recoveredValue157 = "space";
                     java.lang.String recoveredValue158 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                     boolean recoveredValue159 = ((java.lang.String)(recoveredValue157)).equals((java.lang.Object)(recoveredValue158));
                     if ((recoveredValue159 ? 1 : 0) == 0) {
                        int recoveredValue160 = recoveredValue145 + (1);
                        int recoveredValue161 = (int)(recoveredValue160);
                        int recoveredValue162 = (int)(recoveredValue160);
                        recoveredValue145 = recoveredValue161;
                        recoveredValue146 = recoveredValue162;
                        continue looprecoveredValue147;
                     } else {
                        java.lang.String recoveredValue163 = "preserve";
                        java.lang.String recoveredValue164 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                        boolean recoveredValue165 = ((java.lang.String)(recoveredValue163)).equals((java.lang.Object)(recoveredValue164));
                        if ((recoveredValue165 ? 1 : 0) == 0) {
                           int recoveredValue166 = recoveredValue145 + (1);
                           int recoveredValue167 = (int)(recoveredValue166);
                           int recoveredValue168 = (int)(recoveredValue166);
                           recoveredValue145 = recoveredValue167;
                           recoveredValue146 = recoveredValue168;
                           continue looprecoveredValue147;
                        } else {
                           ((com.spire.presentation.packages.sprbjaa)(this)).spr_u232B__u2542_((boolean)(((1 & 1) != 0)));
                           int recoveredValue169 = recoveredValue145 + (1);
                           int recoveredValue170 = (int)(recoveredValue169);
                           int recoveredValue171 = (int)(recoveredValue169);
                           recoveredValue145 = recoveredValue170;
                           recoveredValue146 = recoveredValue171;
                           continue looprecoveredValue147;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue172 = "uri";
                     java.lang.String recoveredValue173 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                     boolean recoveredValue174 = ((java.lang.String)(recoveredValue172)).equals((java.lang.Object)(recoveredValue173));
                     if ((recoveredValue174 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue175 = "space";
                        java.lang.String recoveredValue176 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                        boolean recoveredValue177 = ((java.lang.String)(recoveredValue175)).equals((java.lang.Object)(recoveredValue176));
                        if ((recoveredValue177 ? 1 : 0) == 0) {
                           int recoveredValue178 = recoveredValue145 + (1);
                           int recoveredValue179 = (int)(recoveredValue178);
                           int recoveredValue180 = (int)(recoveredValue178);
                           recoveredValue145 = recoveredValue179;
                           recoveredValue146 = recoveredValue180;
                           continue looprecoveredValue147;
                        } else {
                           java.lang.String recoveredValue181 = "preserve";
                           java.lang.String recoveredValue182 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                           boolean recoveredValue183 = ((java.lang.String)(recoveredValue181)).equals((java.lang.Object)(recoveredValue182));
                           if ((recoveredValue183 ? 1 : 0) == 0) {
                              int recoveredValue184 = recoveredValue145 + (1);
                              int recoveredValue185 = (int)(recoveredValue184);
                              int recoveredValue186 = (int)(recoveredValue184);
                              recoveredValue145 = recoveredValue185;
                              recoveredValue146 = recoveredValue186;
                              continue looprecoveredValue147;
                           } else {
                              ((com.spire.presentation.packages.sprbjaa)(this)).spr_u232B__u2542_((boolean)(((1 & 1) != 0)));
                              int recoveredValue187 = recoveredValue145 + (1);
                              int recoveredValue188 = (int)(recoveredValue187);
                              int recoveredValue189 = (int)(recoveredValue187);
                              recoveredValue145 = recoveredValue188;
                              recoveredValue146 = recoveredValue189;
                              continue looprecoveredValue147;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprbmaa recoveredValue190 = ((com.spire.presentation.packages.sprjlaa)(this)).spr_u201D_;
                        com.spire.presentation.packages.sprehaa recoveredValue191 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue190)).spr_u2154__u25A9_();
                        java.lang.String recoveredValue192 = ((com.spire.presentation.packages.sprbjaa)(this)).spr_u201D_;
                        java.lang.String recoveredValue193 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                        java.lang.String recoveredValue194 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                        ((com.spire.presentation.packages.sprehaa)(recoveredValue191)).spr_u2339__u25A4_((java.lang.String)(recoveredValue192), (java.lang.String)(recoveredValue193), (java.lang.String)(recoveredValue194));
                        java.lang.String recoveredValue195 = "space";
                        java.lang.String recoveredValue196 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                        boolean recoveredValue197 = ((java.lang.String)(recoveredValue195)).equals((java.lang.Object)(recoveredValue196));
                        if ((recoveredValue197 ? 1 : 0) == 0) {
                           int recoveredValue198 = recoveredValue145 + (1);
                           int recoveredValue199 = (int)(recoveredValue198);
                           int recoveredValue200 = (int)(recoveredValue198);
                           recoveredValue145 = recoveredValue199;
                           recoveredValue146 = recoveredValue200;
                           continue looprecoveredValue147;
                        } else {
                           java.lang.String recoveredValue201 = "preserve";
                           java.lang.String recoveredValue202 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                           boolean recoveredValue203 = ((java.lang.String)(recoveredValue201)).equals((java.lang.Object)(recoveredValue202));
                           if ((recoveredValue203 ? 1 : 0) == 0) {
                              int recoveredValue204 = recoveredValue145 + (1);
                              int recoveredValue205 = (int)(recoveredValue204);
                              int recoveredValue206 = (int)(recoveredValue204);
                              recoveredValue145 = recoveredValue205;
                              recoveredValue146 = recoveredValue206;
                              continue looprecoveredValue147;
                           } else {
                              ((com.spire.presentation.packages.sprbjaa)(this)).spr_u232B__u2542_((boolean)(((1 & 1) != 0)));
                              int recoveredValue207 = recoveredValue145 + (1);
                              int recoveredValue208 = (int)(recoveredValue207);
                              int recoveredValue209 = (int)(recoveredValue207);
                              recoveredValue145 = recoveredValue208;
                              recoveredValue146 = recoveredValue209;
                              continue looprecoveredValue147;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            java.lang.String recoveredValue210 = "headerfooter";
            ((com.spire.presentation.packages.sprbjaa)(this)).spr_u201D_ = recoveredValue210;
            int recoveredValue211 = 0;
            int recoveredValue212 = (int)(recoveredValue211);
            int recoveredValue213 = (int)(0);
            looprecoveredValue214: while (true) {
               int recoveredValue215 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2539__u2030__uFEFF__u2014_();
               if (recoveredValue213 >= recoveredValue215) {
                  return;
               } else {
                  java.lang.String recoveredValue216 = "xmlns";
                  ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2328__u2031__uFEFF__u2014_((int)(recoveredValue212));
                  java.lang.String recoveredValue217 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u258D__u250F_();
                  boolean recoveredValue218 = ((java.lang.String)(recoveredValue216)).equals((java.lang.Object)(recoveredValue217));
                  if ((recoveredValue218 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprbmaa recoveredValue219 = ((com.spire.presentation.packages.sprjlaa)(this)).spr_u201D_;
                     com.spire.presentation.packages.sprehaa recoveredValue220 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue219)).spr_u2154__u25A9_();
                     java.lang.String recoveredValue221 = ((com.spire.presentation.packages.sprbjaa)(this)).spr_u201D_;
                     java.lang.String recoveredValue222 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                     java.lang.String recoveredValue223 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                     ((com.spire.presentation.packages.sprehaa)(recoveredValue220)).spr_u2339__u25A4_((java.lang.String)(recoveredValue221), (java.lang.String)(recoveredValue222), (java.lang.String)(recoveredValue223));
                     java.lang.String recoveredValue224 = "space";
                     java.lang.String recoveredValue225 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                     boolean recoveredValue226 = ((java.lang.String)(recoveredValue224)).equals((java.lang.Object)(recoveredValue225));
                     if ((recoveredValue226 ? 1 : 0) == 0) {
                        int recoveredValue227 = recoveredValue212 + (1);
                        int recoveredValue228 = (int)(recoveredValue227);
                        int recoveredValue229 = (int)(recoveredValue227);
                        recoveredValue212 = recoveredValue228;
                        recoveredValue213 = recoveredValue229;
                        continue looprecoveredValue214;
                     } else {
                        java.lang.String recoveredValue230 = "preserve";
                        java.lang.String recoveredValue231 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                        boolean recoveredValue232 = ((java.lang.String)(recoveredValue230)).equals((java.lang.Object)(recoveredValue231));
                        if ((recoveredValue232 ? 1 : 0) == 0) {
                           int recoveredValue233 = recoveredValue212 + (1);
                           int recoveredValue234 = (int)(recoveredValue233);
                           int recoveredValue235 = (int)(recoveredValue233);
                           recoveredValue212 = recoveredValue234;
                           recoveredValue213 = recoveredValue235;
                           continue looprecoveredValue214;
                        } else {
                           ((com.spire.presentation.packages.sprbjaa)(this)).spr_u232B__u2542_((boolean)(((1 & 1) != 0)));
                           int recoveredValue236 = recoveredValue212 + (1);
                           int recoveredValue237 = (int)(recoveredValue236);
                           int recoveredValue238 = (int)(recoveredValue236);
                           recoveredValue212 = recoveredValue237;
                           recoveredValue213 = recoveredValue238;
                           continue looprecoveredValue214;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue239 = "uri";
                     java.lang.String recoveredValue240 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                     boolean recoveredValue241 = ((java.lang.String)(recoveredValue239)).equals((java.lang.Object)(recoveredValue240));
                     if ((recoveredValue241 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue242 = "space";
                        java.lang.String recoveredValue243 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                        boolean recoveredValue244 = ((java.lang.String)(recoveredValue242)).equals((java.lang.Object)(recoveredValue243));
                        if ((recoveredValue244 ? 1 : 0) == 0) {
                           int recoveredValue245 = recoveredValue212 + (1);
                           int recoveredValue246 = (int)(recoveredValue245);
                           int recoveredValue247 = (int)(recoveredValue245);
                           recoveredValue212 = recoveredValue246;
                           recoveredValue213 = recoveredValue247;
                           continue looprecoveredValue214;
                        } else {
                           java.lang.String recoveredValue248 = "preserve";
                           java.lang.String recoveredValue249 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                           boolean recoveredValue250 = ((java.lang.String)(recoveredValue248)).equals((java.lang.Object)(recoveredValue249));
                           if ((recoveredValue250 ? 1 : 0) == 0) {
                              int recoveredValue251 = recoveredValue212 + (1);
                              int recoveredValue252 = (int)(recoveredValue251);
                              int recoveredValue253 = (int)(recoveredValue251);
                              recoveredValue212 = recoveredValue252;
                              recoveredValue213 = recoveredValue253;
                              continue looprecoveredValue214;
                           } else {
                              ((com.spire.presentation.packages.sprbjaa)(this)).spr_u232B__u2542_((boolean)(((1 & 1) != 0)));
                              int recoveredValue254 = recoveredValue212 + (1);
                              int recoveredValue255 = (int)(recoveredValue254);
                              int recoveredValue256 = (int)(recoveredValue254);
                              recoveredValue212 = recoveredValue255;
                              recoveredValue213 = recoveredValue256;
                              continue looprecoveredValue214;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprbmaa recoveredValue257 = ((com.spire.presentation.packages.sprjlaa)(this)).spr_u201D_;
                        com.spire.presentation.packages.sprehaa recoveredValue258 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue257)).spr_u2154__u25A9_();
                        java.lang.String recoveredValue259 = ((com.spire.presentation.packages.sprbjaa)(this)).spr_u201D_;
                        java.lang.String recoveredValue260 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                        java.lang.String recoveredValue261 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                        ((com.spire.presentation.packages.sprehaa)(recoveredValue258)).spr_u2339__u25A4_((java.lang.String)(recoveredValue259), (java.lang.String)(recoveredValue260), (java.lang.String)(recoveredValue261));
                        java.lang.String recoveredValue262 = "space";
                        java.lang.String recoveredValue263 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u25A7__u253B_();
                        boolean recoveredValue264 = ((java.lang.String)(recoveredValue262)).equals((java.lang.Object)(recoveredValue263));
                        if ((recoveredValue264 ? 1 : 0) == 0) {
                           int recoveredValue265 = recoveredValue212 + (1);
                           int recoveredValue266 = (int)(recoveredValue265);
                           int recoveredValue267 = (int)(recoveredValue265);
                           recoveredValue212 = recoveredValue266;
                           recoveredValue213 = recoveredValue267;
                           continue looprecoveredValue214;
                        } else {
                           java.lang.String recoveredValue268 = "preserve";
                           java.lang.String recoveredValue269 = ((com.spire.presentation.packages.sprlnga)(arg0)).spr_u2540_();
                           boolean recoveredValue270 = ((java.lang.String)(recoveredValue268)).equals((java.lang.Object)(recoveredValue269));
                           if ((recoveredValue270 ? 1 : 0) == 0) {
                              int recoveredValue271 = recoveredValue212 + (1);
                              int recoveredValue272 = (int)(recoveredValue271);
                              int recoveredValue273 = (int)(recoveredValue271);
                              recoveredValue212 = recoveredValue272;
                              recoveredValue213 = recoveredValue273;
                              continue looprecoveredValue214;
                           } else {
                              ((com.spire.presentation.packages.sprbjaa)(this)).spr_u232B__u2542_((boolean)(((1 & 1) != 0)));
                              int recoveredValue274 = recoveredValue212 + (1);
                              int recoveredValue275 = (int)(recoveredValue274);
                              int recoveredValue276 = (int)(recoveredValue274);
                              recoveredValue212 = recoveredValue275;
                              recoveredValue213 = recoveredValue276;
                              continue looprecoveredValue214;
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
