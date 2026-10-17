package com.spire.presentation.packages;

import com.spire.presentation.AppException;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.Shape;
import com.spire.presentation.ShapeNode;
import java.util.Iterator;

public class sprekr {
   private static final sprusca spr_u2031_;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2528__u2541_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1, boolean arg2) throws com.spire.presentation.AppException, com.spire.presentation.DocumentEditException {
      com.spire.presentation.Shape recoveredValue0 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.Shape recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         int[] recoveredValue2 = com.spire.presentation.packages.spruhr.spr_u203C_;
         com.spire.presentation.packages.sprcir recoveredValue3 = ((com.spire.presentation.packages.sprair)(arg1)).spr_uFE3B_;
         com.spire.presentation.packages.sprats recoveredValue4 = ((com.spire.presentation.packages.sprcir)(recoveredValue3)).spr_u203C_;
         int recoveredValue5 = ((com.spire.presentation.packages.sprats)(recoveredValue4)).ordinal();
         int recoveredValue6 = recoveredValue2[recoveredValue5];
         switch ((int)(recoveredValue6)) {
            case 1: {
            com.spire.presentation.packages.sprekr recoveredValue7 = (com.spire.presentation.packages.sprekr)(this);
            looprecoveredValue8: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprekr recoveredValue9 = (com.spire.presentation.packages.sprekr)(recoveredValue7);
                  recoveredValue7 = recoveredValue9;
                  continue looprecoveredValue8;
               } else {
                  recoveredValue7.spr_u2476__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
                  com.spire.presentation.packages.sprwvn recoveredValue10 = recoveredValue7.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
                  com.spire.presentation.packages.sprwvn recoveredValue11 = recoveredValue10;
                  int recoveredValue12 = 0;
                  int recoveredValue13 = (int)(recoveredValue12);
                  int recoveredValue14 = (int)(0);
                  looprecoveredValue15: while (true) {
                     int recoveredValue16 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).size();
                     if (recoveredValue14 >= recoveredValue16) {
                        return;
                     } else {
                        java.lang.Object recoveredValue17 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).get((int)(recoveredValue13));
                        com.spire.presentation.packages.sprair recoveredValue18 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue17));
                        com.spire.presentation.Shape recoveredValue19 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue18));
                        com.spire.presentation.Shape recoveredValue20 = recoveredValue19;
                        java.lang.StringBuilder recoveredValue22 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue23 = "\u0014\u0000HO\u0001g\teHZ\u0000h\u0018lH*";
                        java.lang.String recoveredValue24 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue23));
                        java.lang.StringBuilder recoveredValue25 = ((java.lang.StringBuilder)(recoveredValue22)).insert((int)(0), (java.lang.String)(recoveredValue24));
                        java.lang.StringBuilder recoveredValue26 = ((java.lang.StringBuilder)(recoveredValue25)).append((int)(recoveredValue13));
                        java.lang.String recoveredValue27 = "E\u0005";
                        java.lang.String recoveredValue28 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue27));
                        java.lang.StringBuilder recoveredValue29 = ((java.lang.StringBuilder)(recoveredValue26)).append((java.lang.String)(recoveredValue28));
                        java.lang.String recoveredValue30 = ((java.lang.StringBuilder)(recoveredValue29)).toString();
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue30));
                        boolean recoveredValue31 = ((java.lang.Object)(recoveredValue20) instanceof com.spire.presentation.ShapeNode);
                        if ((recoveredValue31 ? 1 : 0) == 0) {
                           int recoveredValue32 = recoveredValue13 + (1);
                           int recoveredValue33 = (int)(recoveredValue32);
                           int recoveredValue34 = (int)(recoveredValue32);
                           recoveredValue13 = recoveredValue33;
                           recoveredValue14 = recoveredValue34;
                           continue looprecoveredValue15;
                        } else {
                           com.spire.presentation.ShapeNode recoveredValue35 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue20));
                           com.spire.presentation.ShapeNode recoveredValue36 = recoveredValue35;
                           java.lang.StringBuilder recoveredValue38 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue39 = " ";
                           java.lang.StringBuilder recoveredValue40 = ((java.lang.StringBuilder)(recoveredValue38)).insert((int)(0), (java.lang.String)(recoveredValue39));
                           com.spire.presentation.ShapeType recoveredValue41 = ((com.spire.presentation.ShapeNode)(recoveredValue36)).getShapeType();
                           java.lang.StringBuilder recoveredValue42 = ((java.lang.StringBuilder)(recoveredValue40)).append((java.lang.Object)(recoveredValue41));
                           java.lang.String recoveredValue43 = " ";
                           java.lang.StringBuilder recoveredValue44 = ((java.lang.StringBuilder)(recoveredValue42)).append((java.lang.String)(recoveredValue43));
                           java.lang.String recoveredValue45 = ((java.lang.StringBuilder)(recoveredValue44)).toString();
                           com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue45));
                           int recoveredValue46 = recoveredValue13 + (1);
                           int recoveredValue47 = (int)(recoveredValue46);
                           int recoveredValue48 = (int)(recoveredValue46);
                           recoveredValue13 = recoveredValue47;
                           recoveredValue14 = recoveredValue48;
                           continue looprecoveredValue15;
                        }
                     }
                  }
               }
            }
            }
            case 2: {
            this.spr_u251E__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            com.spire.presentation.packages.sprwvn recoveredValue49 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
            com.spire.presentation.packages.sprwvn recoveredValue50 = recoveredValue49;
            int recoveredValue51 = 0;
            int recoveredValue52 = (int)(recoveredValue51);
            int recoveredValue53 = (int)(0);
            looprecoveredValue54: while (true) {
               int recoveredValue55 = ((com.spire.presentation.packages.sprwvn)(recoveredValue50)).size();
               if (recoveredValue53 >= recoveredValue55) {
                  return;
               } else {
                  java.lang.Object recoveredValue56 = ((com.spire.presentation.packages.sprwvn)(recoveredValue50)).get((int)(recoveredValue52));
                  com.spire.presentation.packages.sprair recoveredValue57 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue56));
                  com.spire.presentation.Shape recoveredValue58 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue57));
                  com.spire.presentation.Shape recoveredValue59 = recoveredValue58;
                  java.lang.StringBuilder recoveredValue61 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue62 = "\u0014\u0000HO\u0001g\teHZ\u0000h\u0018lH*";
                  java.lang.String recoveredValue63 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue62));
                  java.lang.StringBuilder recoveredValue64 = ((java.lang.StringBuilder)(recoveredValue61)).insert((int)(0), (java.lang.String)(recoveredValue63));
                  java.lang.StringBuilder recoveredValue65 = ((java.lang.StringBuilder)(recoveredValue64)).append((int)(recoveredValue52));
                  java.lang.String recoveredValue66 = "E\u0005";
                  java.lang.String recoveredValue67 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue66));
                  java.lang.StringBuilder recoveredValue68 = ((java.lang.StringBuilder)(recoveredValue65)).append((java.lang.String)(recoveredValue67));
                  java.lang.String recoveredValue69 = ((java.lang.StringBuilder)(recoveredValue68)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue69));
                  boolean recoveredValue70 = ((java.lang.Object)(recoveredValue59) instanceof com.spire.presentation.ShapeNode);
                  if ((recoveredValue70 ? 1 : 0) == 0) {
                     int recoveredValue71 = recoveredValue52 + (1);
                     int recoveredValue72 = (int)(recoveredValue71);
                     int recoveredValue73 = (int)(recoveredValue71);
                     recoveredValue52 = recoveredValue72;
                     recoveredValue53 = recoveredValue73;
                     continue looprecoveredValue54;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue74 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue59));
                     com.spire.presentation.ShapeNode recoveredValue75 = recoveredValue74;
                     java.lang.StringBuilder recoveredValue77 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue78 = " ";
                     java.lang.StringBuilder recoveredValue79 = ((java.lang.StringBuilder)(recoveredValue77)).insert((int)(0), (java.lang.String)(recoveredValue78));
                     com.spire.presentation.ShapeType recoveredValue80 = ((com.spire.presentation.ShapeNode)(recoveredValue75)).getShapeType();
                     java.lang.StringBuilder recoveredValue81 = ((java.lang.StringBuilder)(recoveredValue79)).append((java.lang.Object)(recoveredValue80));
                     java.lang.String recoveredValue82 = " ";
                     java.lang.StringBuilder recoveredValue83 = ((java.lang.StringBuilder)(recoveredValue81)).append((java.lang.String)(recoveredValue82));
                     java.lang.String recoveredValue84 = ((java.lang.StringBuilder)(recoveredValue83)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue84));
                     int recoveredValue85 = recoveredValue52 + (1);
                     int recoveredValue86 = (int)(recoveredValue85);
                     int recoveredValue87 = (int)(recoveredValue85);
                     recoveredValue52 = recoveredValue86;
                     recoveredValue53 = recoveredValue87;
                     continue looprecoveredValue54;
                  }
               }
            }
            }
            case 3: {
            this.spr_u2556__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            com.spire.presentation.packages.sprwvn recoveredValue88 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
            com.spire.presentation.packages.sprwvn recoveredValue89 = recoveredValue88;
            int recoveredValue90 = 0;
            int recoveredValue91 = (int)(recoveredValue90);
            int recoveredValue92 = (int)(0);
            looprecoveredValue93: while (true) {
               int recoveredValue94 = ((com.spire.presentation.packages.sprwvn)(recoveredValue89)).size();
               if (recoveredValue92 >= recoveredValue94) {
                  return;
               } else {
                  java.lang.Object recoveredValue95 = ((com.spire.presentation.packages.sprwvn)(recoveredValue89)).get((int)(recoveredValue91));
                  com.spire.presentation.packages.sprair recoveredValue96 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue95));
                  com.spire.presentation.Shape recoveredValue97 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue96));
                  com.spire.presentation.Shape recoveredValue98 = recoveredValue97;
                  java.lang.StringBuilder recoveredValue100 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue101 = "\u0014\u0000HO\u0001g\teHZ\u0000h\u0018lH*";
                  java.lang.String recoveredValue102 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue101));
                  java.lang.StringBuilder recoveredValue103 = ((java.lang.StringBuilder)(recoveredValue100)).insert((int)(0), (java.lang.String)(recoveredValue102));
                  java.lang.StringBuilder recoveredValue104 = ((java.lang.StringBuilder)(recoveredValue103)).append((int)(recoveredValue91));
                  java.lang.String recoveredValue105 = "E\u0005";
                  java.lang.String recoveredValue106 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue105));
                  java.lang.StringBuilder recoveredValue107 = ((java.lang.StringBuilder)(recoveredValue104)).append((java.lang.String)(recoveredValue106));
                  java.lang.String recoveredValue108 = ((java.lang.StringBuilder)(recoveredValue107)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue108));
                  boolean recoveredValue109 = ((java.lang.Object)(recoveredValue98) instanceof com.spire.presentation.ShapeNode);
                  if ((recoveredValue109 ? 1 : 0) == 0) {
                     int recoveredValue110 = recoveredValue91 + (1);
                     int recoveredValue111 = (int)(recoveredValue110);
                     int recoveredValue112 = (int)(recoveredValue110);
                     recoveredValue91 = recoveredValue111;
                     recoveredValue92 = recoveredValue112;
                     continue looprecoveredValue93;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue113 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue98));
                     com.spire.presentation.ShapeNode recoveredValue114 = recoveredValue113;
                     java.lang.StringBuilder recoveredValue116 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue117 = " ";
                     java.lang.StringBuilder recoveredValue118 = ((java.lang.StringBuilder)(recoveredValue116)).insert((int)(0), (java.lang.String)(recoveredValue117));
                     com.spire.presentation.ShapeType recoveredValue119 = ((com.spire.presentation.ShapeNode)(recoveredValue114)).getShapeType();
                     java.lang.StringBuilder recoveredValue120 = ((java.lang.StringBuilder)(recoveredValue118)).append((java.lang.Object)(recoveredValue119));
                     java.lang.String recoveredValue121 = " ";
                     java.lang.StringBuilder recoveredValue122 = ((java.lang.StringBuilder)(recoveredValue120)).append((java.lang.String)(recoveredValue121));
                     java.lang.String recoveredValue123 = ((java.lang.StringBuilder)(recoveredValue122)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue123));
                     int recoveredValue124 = recoveredValue91 + (1);
                     int recoveredValue125 = (int)(recoveredValue124);
                     int recoveredValue126 = (int)(recoveredValue124);
                     recoveredValue91 = recoveredValue125;
                     recoveredValue92 = recoveredValue126;
                     continue looprecoveredValue93;
                  }
               }
            }
            }
            case 4: {
            this.spr_u3027__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            com.spire.presentation.packages.sprwvn recoveredValue127 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
            com.spire.presentation.packages.sprwvn recoveredValue128 = recoveredValue127;
            int recoveredValue129 = 0;
            int recoveredValue130 = (int)(recoveredValue129);
            int recoveredValue131 = (int)(0);
            looprecoveredValue132: while (true) {
               int recoveredValue133 = ((com.spire.presentation.packages.sprwvn)(recoveredValue128)).size();
               if (recoveredValue131 >= recoveredValue133) {
                  return;
               } else {
                  java.lang.Object recoveredValue134 = ((com.spire.presentation.packages.sprwvn)(recoveredValue128)).get((int)(recoveredValue130));
                  com.spire.presentation.packages.sprair recoveredValue135 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue134));
                  com.spire.presentation.Shape recoveredValue136 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue135));
                  com.spire.presentation.Shape recoveredValue137 = recoveredValue136;
                  java.lang.StringBuilder recoveredValue139 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue140 = "\u0014\u0000HO\u0001g\teHZ\u0000h\u0018lH*";
                  java.lang.String recoveredValue141 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue140));
                  java.lang.StringBuilder recoveredValue142 = ((java.lang.StringBuilder)(recoveredValue139)).insert((int)(0), (java.lang.String)(recoveredValue141));
                  java.lang.StringBuilder recoveredValue143 = ((java.lang.StringBuilder)(recoveredValue142)).append((int)(recoveredValue130));
                  java.lang.String recoveredValue144 = "E\u0005";
                  java.lang.String recoveredValue145 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue144));
                  java.lang.StringBuilder recoveredValue146 = ((java.lang.StringBuilder)(recoveredValue143)).append((java.lang.String)(recoveredValue145));
                  java.lang.String recoveredValue147 = ((java.lang.StringBuilder)(recoveredValue146)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue147));
                  boolean recoveredValue148 = ((java.lang.Object)(recoveredValue137) instanceof com.spire.presentation.ShapeNode);
                  if ((recoveredValue148 ? 1 : 0) == 0) {
                     int recoveredValue149 = recoveredValue130 + (1);
                     int recoveredValue150 = (int)(recoveredValue149);
                     int recoveredValue151 = (int)(recoveredValue149);
                     recoveredValue130 = recoveredValue150;
                     recoveredValue131 = recoveredValue151;
                     continue looprecoveredValue132;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue152 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue137));
                     com.spire.presentation.ShapeNode recoveredValue153 = recoveredValue152;
                     java.lang.StringBuilder recoveredValue155 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue156 = " ";
                     java.lang.StringBuilder recoveredValue157 = ((java.lang.StringBuilder)(recoveredValue155)).insert((int)(0), (java.lang.String)(recoveredValue156));
                     com.spire.presentation.ShapeType recoveredValue158 = ((com.spire.presentation.ShapeNode)(recoveredValue153)).getShapeType();
                     java.lang.StringBuilder recoveredValue159 = ((java.lang.StringBuilder)(recoveredValue157)).append((java.lang.Object)(recoveredValue158));
                     java.lang.String recoveredValue160 = " ";
                     java.lang.StringBuilder recoveredValue161 = ((java.lang.StringBuilder)(recoveredValue159)).append((java.lang.String)(recoveredValue160));
                     java.lang.String recoveredValue162 = ((java.lang.StringBuilder)(recoveredValue161)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue162));
                     int recoveredValue163 = recoveredValue130 + (1);
                     int recoveredValue164 = (int)(recoveredValue163);
                     int recoveredValue165 = (int)(recoveredValue163);
                     recoveredValue130 = recoveredValue164;
                     recoveredValue131 = recoveredValue165;
                     continue looprecoveredValue132;
                  }
               }
            }
            }
            case 5: {
            this.spr_u252D__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            com.spire.presentation.packages.sprwvn recoveredValue166 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
            com.spire.presentation.packages.sprwvn recoveredValue167 = recoveredValue166;
            int recoveredValue168 = 0;
            int recoveredValue169 = (int)(recoveredValue168);
            int recoveredValue170 = (int)(0);
            looprecoveredValue171: while (true) {
               int recoveredValue172 = ((com.spire.presentation.packages.sprwvn)(recoveredValue167)).size();
               if (recoveredValue170 >= recoveredValue172) {
                  return;
               } else {
                  java.lang.Object recoveredValue173 = ((com.spire.presentation.packages.sprwvn)(recoveredValue167)).get((int)(recoveredValue169));
                  com.spire.presentation.packages.sprair recoveredValue174 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue173));
                  com.spire.presentation.Shape recoveredValue175 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue174));
                  com.spire.presentation.Shape recoveredValue176 = recoveredValue175;
                  java.lang.StringBuilder recoveredValue178 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue179 = "\u0014\u0000HO\u0001g\teHZ\u0000h\u0018lH*";
                  java.lang.String recoveredValue180 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue179));
                  java.lang.StringBuilder recoveredValue181 = ((java.lang.StringBuilder)(recoveredValue178)).insert((int)(0), (java.lang.String)(recoveredValue180));
                  java.lang.StringBuilder recoveredValue182 = ((java.lang.StringBuilder)(recoveredValue181)).append((int)(recoveredValue169));
                  java.lang.String recoveredValue183 = "E\u0005";
                  java.lang.String recoveredValue184 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue183));
                  java.lang.StringBuilder recoveredValue185 = ((java.lang.StringBuilder)(recoveredValue182)).append((java.lang.String)(recoveredValue184));
                  java.lang.String recoveredValue186 = ((java.lang.StringBuilder)(recoveredValue185)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue186));
                  boolean recoveredValue187 = ((java.lang.Object)(recoveredValue176) instanceof com.spire.presentation.ShapeNode);
                  if ((recoveredValue187 ? 1 : 0) == 0) {
                     int recoveredValue188 = recoveredValue169 + (1);
                     int recoveredValue189 = (int)(recoveredValue188);
                     int recoveredValue190 = (int)(recoveredValue188);
                     recoveredValue169 = recoveredValue189;
                     recoveredValue170 = recoveredValue190;
                     continue looprecoveredValue171;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue191 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue176));
                     com.spire.presentation.ShapeNode recoveredValue192 = recoveredValue191;
                     java.lang.StringBuilder recoveredValue194 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue195 = " ";
                     java.lang.StringBuilder recoveredValue196 = ((java.lang.StringBuilder)(recoveredValue194)).insert((int)(0), (java.lang.String)(recoveredValue195));
                     com.spire.presentation.ShapeType recoveredValue197 = ((com.spire.presentation.ShapeNode)(recoveredValue192)).getShapeType();
                     java.lang.StringBuilder recoveredValue198 = ((java.lang.StringBuilder)(recoveredValue196)).append((java.lang.Object)(recoveredValue197));
                     java.lang.String recoveredValue199 = " ";
                     java.lang.StringBuilder recoveredValue200 = ((java.lang.StringBuilder)(recoveredValue198)).append((java.lang.String)(recoveredValue199));
                     java.lang.String recoveredValue201 = ((java.lang.StringBuilder)(recoveredValue200)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue201));
                     int recoveredValue202 = recoveredValue169 + (1);
                     int recoveredValue203 = (int)(recoveredValue202);
                     int recoveredValue204 = (int)(recoveredValue202);
                     recoveredValue169 = recoveredValue203;
                     recoveredValue170 = recoveredValue204;
                     continue looprecoveredValue171;
                  }
               }
            }
            }
            case 6: {
            this.spr_u2529__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            com.spire.presentation.packages.sprwvn recoveredValue205 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
            com.spire.presentation.packages.sprwvn recoveredValue206 = recoveredValue205;
            int recoveredValue207 = 0;
            int recoveredValue208 = (int)(recoveredValue207);
            int recoveredValue209 = (int)(0);
            looprecoveredValue210: while (true) {
               int recoveredValue211 = ((com.spire.presentation.packages.sprwvn)(recoveredValue206)).size();
               if (recoveredValue209 >= recoveredValue211) {
                  return;
               } else {
                  java.lang.Object recoveredValue212 = ((com.spire.presentation.packages.sprwvn)(recoveredValue206)).get((int)(recoveredValue208));
                  com.spire.presentation.packages.sprair recoveredValue213 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue212));
                  com.spire.presentation.Shape recoveredValue214 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue213));
                  com.spire.presentation.Shape recoveredValue215 = recoveredValue214;
                  java.lang.StringBuilder recoveredValue217 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue218 = "\u0014\u0000HO\u0001g\teHZ\u0000h\u0018lH*";
                  java.lang.String recoveredValue219 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue218));
                  java.lang.StringBuilder recoveredValue220 = ((java.lang.StringBuilder)(recoveredValue217)).insert((int)(0), (java.lang.String)(recoveredValue219));
                  java.lang.StringBuilder recoveredValue221 = ((java.lang.StringBuilder)(recoveredValue220)).append((int)(recoveredValue208));
                  java.lang.String recoveredValue222 = "E\u0005";
                  java.lang.String recoveredValue223 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue222));
                  java.lang.StringBuilder recoveredValue224 = ((java.lang.StringBuilder)(recoveredValue221)).append((java.lang.String)(recoveredValue223));
                  java.lang.String recoveredValue225 = ((java.lang.StringBuilder)(recoveredValue224)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue225));
                  boolean recoveredValue226 = ((java.lang.Object)(recoveredValue215) instanceof com.spire.presentation.ShapeNode);
                  if ((recoveredValue226 ? 1 : 0) == 0) {
                     int recoveredValue227 = recoveredValue208 + (1);
                     int recoveredValue228 = (int)(recoveredValue227);
                     int recoveredValue229 = (int)(recoveredValue227);
                     recoveredValue208 = recoveredValue228;
                     recoveredValue209 = recoveredValue229;
                     continue looprecoveredValue210;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue230 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue215));
                     com.spire.presentation.ShapeNode recoveredValue231 = recoveredValue230;
                     java.lang.StringBuilder recoveredValue233 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue234 = " ";
                     java.lang.StringBuilder recoveredValue235 = ((java.lang.StringBuilder)(recoveredValue233)).insert((int)(0), (java.lang.String)(recoveredValue234));
                     com.spire.presentation.ShapeType recoveredValue236 = ((com.spire.presentation.ShapeNode)(recoveredValue231)).getShapeType();
                     java.lang.StringBuilder recoveredValue237 = ((java.lang.StringBuilder)(recoveredValue235)).append((java.lang.Object)(recoveredValue236));
                     java.lang.String recoveredValue238 = " ";
                     java.lang.StringBuilder recoveredValue239 = ((java.lang.StringBuilder)(recoveredValue237)).append((java.lang.String)(recoveredValue238));
                     java.lang.String recoveredValue240 = ((java.lang.StringBuilder)(recoveredValue239)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue240));
                     int recoveredValue241 = recoveredValue208 + (1);
                     int recoveredValue242 = (int)(recoveredValue241);
                     int recoveredValue243 = (int)(recoveredValue241);
                     recoveredValue208 = recoveredValue242;
                     recoveredValue209 = recoveredValue243;
                     continue looprecoveredValue210;
                  }
               }
            }
            }
            case 7: {
            this.spr_u252A__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            com.spire.presentation.packages.sprwvn recoveredValue244 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
            com.spire.presentation.packages.sprwvn recoveredValue245 = recoveredValue244;
            int recoveredValue246 = 0;
            int recoveredValue247 = (int)(recoveredValue246);
            int recoveredValue248 = (int)(0);
            looprecoveredValue249: while (true) {
               int recoveredValue250 = ((com.spire.presentation.packages.sprwvn)(recoveredValue245)).size();
               if (recoveredValue248 >= recoveredValue250) {
                  return;
               } else {
                  java.lang.Object recoveredValue251 = ((com.spire.presentation.packages.sprwvn)(recoveredValue245)).get((int)(recoveredValue247));
                  com.spire.presentation.packages.sprair recoveredValue252 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue251));
                  com.spire.presentation.Shape recoveredValue253 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue252));
                  com.spire.presentation.Shape recoveredValue254 = recoveredValue253;
                  java.lang.StringBuilder recoveredValue256 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue257 = "\u0014\u0000HO\u0001g\teHZ\u0000h\u0018lH*";
                  java.lang.String recoveredValue258 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue257));
                  java.lang.StringBuilder recoveredValue259 = ((java.lang.StringBuilder)(recoveredValue256)).insert((int)(0), (java.lang.String)(recoveredValue258));
                  java.lang.StringBuilder recoveredValue260 = ((java.lang.StringBuilder)(recoveredValue259)).append((int)(recoveredValue247));
                  java.lang.String recoveredValue261 = "E\u0005";
                  java.lang.String recoveredValue262 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue261));
                  java.lang.StringBuilder recoveredValue263 = ((java.lang.StringBuilder)(recoveredValue260)).append((java.lang.String)(recoveredValue262));
                  java.lang.String recoveredValue264 = ((java.lang.StringBuilder)(recoveredValue263)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue264));
                  boolean recoveredValue265 = ((java.lang.Object)(recoveredValue254) instanceof com.spire.presentation.ShapeNode);
                  if ((recoveredValue265 ? 1 : 0) == 0) {
                     int recoveredValue266 = recoveredValue247 + (1);
                     int recoveredValue267 = (int)(recoveredValue266);
                     int recoveredValue268 = (int)(recoveredValue266);
                     recoveredValue247 = recoveredValue267;
                     recoveredValue248 = recoveredValue268;
                     continue looprecoveredValue249;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue269 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue254));
                     com.spire.presentation.ShapeNode recoveredValue270 = recoveredValue269;
                     java.lang.StringBuilder recoveredValue272 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue273 = " ";
                     java.lang.StringBuilder recoveredValue274 = ((java.lang.StringBuilder)(recoveredValue272)).insert((int)(0), (java.lang.String)(recoveredValue273));
                     com.spire.presentation.ShapeType recoveredValue275 = ((com.spire.presentation.ShapeNode)(recoveredValue270)).getShapeType();
                     java.lang.StringBuilder recoveredValue276 = ((java.lang.StringBuilder)(recoveredValue274)).append((java.lang.Object)(recoveredValue275));
                     java.lang.String recoveredValue277 = " ";
                     java.lang.StringBuilder recoveredValue278 = ((java.lang.StringBuilder)(recoveredValue276)).append((java.lang.String)(recoveredValue277));
                     java.lang.String recoveredValue279 = ((java.lang.StringBuilder)(recoveredValue278)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue279));
                     int recoveredValue280 = recoveredValue247 + (1);
                     int recoveredValue281 = (int)(recoveredValue280);
                     int recoveredValue282 = (int)(recoveredValue280);
                     recoveredValue247 = recoveredValue281;
                     recoveredValue248 = recoveredValue282;
                     continue looprecoveredValue249;
                  }
               }
            }
            }
            case 8: {
            this.spr_u3180__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            com.spire.presentation.packages.sprwvn recoveredValue283 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
            com.spire.presentation.packages.sprwvn recoveredValue284 = recoveredValue283;
            int recoveredValue285 = 0;
            int recoveredValue286 = (int)(recoveredValue285);
            int recoveredValue287 = (int)(0);
            looprecoveredValue288: while (true) {
               int recoveredValue289 = ((com.spire.presentation.packages.sprwvn)(recoveredValue284)).size();
               if (recoveredValue287 >= recoveredValue289) {
                  return;
               } else {
                  java.lang.Object recoveredValue290 = ((com.spire.presentation.packages.sprwvn)(recoveredValue284)).get((int)(recoveredValue286));
                  com.spire.presentation.packages.sprair recoveredValue291 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue290));
                  com.spire.presentation.Shape recoveredValue292 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue291));
                  com.spire.presentation.Shape recoveredValue293 = recoveredValue292;
                  java.lang.StringBuilder recoveredValue295 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue296 = "\u0014\u0000HO\u0001g\teHZ\u0000h\u0018lH*";
                  java.lang.String recoveredValue297 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue296));
                  java.lang.StringBuilder recoveredValue298 = ((java.lang.StringBuilder)(recoveredValue295)).insert((int)(0), (java.lang.String)(recoveredValue297));
                  java.lang.StringBuilder recoveredValue299 = ((java.lang.StringBuilder)(recoveredValue298)).append((int)(recoveredValue286));
                  java.lang.String recoveredValue300 = "E\u0005";
                  java.lang.String recoveredValue301 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue300));
                  java.lang.StringBuilder recoveredValue302 = ((java.lang.StringBuilder)(recoveredValue299)).append((java.lang.String)(recoveredValue301));
                  java.lang.String recoveredValue303 = ((java.lang.StringBuilder)(recoveredValue302)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue303));
                  boolean recoveredValue304 = ((java.lang.Object)(recoveredValue293) instanceof com.spire.presentation.ShapeNode);
                  if ((recoveredValue304 ? 1 : 0) == 0) {
                     int recoveredValue305 = recoveredValue286 + (1);
                     int recoveredValue306 = (int)(recoveredValue305);
                     int recoveredValue307 = (int)(recoveredValue305);
                     recoveredValue286 = recoveredValue306;
                     recoveredValue287 = recoveredValue307;
                     continue looprecoveredValue288;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue308 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue293));
                     com.spire.presentation.ShapeNode recoveredValue309 = recoveredValue308;
                     java.lang.StringBuilder recoveredValue311 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue312 = " ";
                     java.lang.StringBuilder recoveredValue313 = ((java.lang.StringBuilder)(recoveredValue311)).insert((int)(0), (java.lang.String)(recoveredValue312));
                     com.spire.presentation.ShapeType recoveredValue314 = ((com.spire.presentation.ShapeNode)(recoveredValue309)).getShapeType();
                     java.lang.StringBuilder recoveredValue315 = ((java.lang.StringBuilder)(recoveredValue313)).append((java.lang.Object)(recoveredValue314));
                     java.lang.String recoveredValue316 = " ";
                     java.lang.StringBuilder recoveredValue317 = ((java.lang.StringBuilder)(recoveredValue315)).append((java.lang.String)(recoveredValue316));
                     java.lang.String recoveredValue318 = ((java.lang.StringBuilder)(recoveredValue317)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue318));
                     int recoveredValue319 = recoveredValue286 + (1);
                     int recoveredValue320 = (int)(recoveredValue319);
                     int recoveredValue321 = (int)(recoveredValue319);
                     recoveredValue286 = recoveredValue320;
                     recoveredValue287 = recoveredValue321;
                     continue looprecoveredValue288;
                  }
               }
            }
            }
            default: {
            com.spire.presentation.AppException recoveredValue325 = new com.spire.presentation.AppException((java.lang.String)((com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(("$2\u00021\u00177\u00116\b~\u000b1\u0011~\f3\u00152\u00003\u00000\u0011;\u0001\u007f"))))));
            throw recoveredValue325;
            }
         }
      } else {
         com.spire.presentation.packages.sprenr recoveredValue326 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue1));
         com.spire.presentation.packages.sprenr recoveredValue327 = recoveredValue326;
         int[] recoveredValue328 = com.spire.presentation.packages.spruhr.spr_u203C_;
         com.spire.presentation.packages.sprcir recoveredValue329 = ((com.spire.presentation.packages.sprair)(arg1)).spr_uFE3B_;
         com.spire.presentation.packages.sprats recoveredValue330 = ((com.spire.presentation.packages.sprcir)(recoveredValue329)).spr_u203C_;
         int recoveredValue331 = ((com.spire.presentation.packages.sprats)(recoveredValue330)).ordinal();
         int recoveredValue332 = recoveredValue328[recoveredValue331];
         switch ((int)(recoveredValue332)) {
            case 1: {
            com.spire.presentation.packages.sprekr recoveredValue333 = (com.spire.presentation.packages.sprekr)(this);
            looprecoveredValue334: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprekr recoveredValue335 = (com.spire.presentation.packages.sprekr)(recoveredValue333);
                  recoveredValue333 = recoveredValue335;
                  continue looprecoveredValue334;
               } else {
                  recoveredValue333.spr_u2476__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
                  com.spire.presentation.packages.sprwvn recoveredValue336 = recoveredValue333.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
                  com.spire.presentation.packages.sprwvn recoveredValue337 = recoveredValue336;
                  int recoveredValue338 = 0;
                  int recoveredValue339 = (int)(recoveredValue338);
                  int recoveredValue340 = (int)(0);
                  looprecoveredValue341: while (true) {
                     int recoveredValue342 = ((com.spire.presentation.packages.sprwvn)(recoveredValue337)).size();
                     if (recoveredValue340 >= recoveredValue342) {
                        return;
                     } else {
                        java.lang.Object recoveredValue343 = ((com.spire.presentation.packages.sprwvn)(recoveredValue337)).get((int)(recoveredValue339));
                        com.spire.presentation.packages.sprair recoveredValue344 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue343));
                        com.spire.presentation.Shape recoveredValue345 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue344));
                        com.spire.presentation.Shape recoveredValue346 = recoveredValue345;
                        java.lang.StringBuilder recoveredValue348 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue349 = "\u0014\u0000HO\u0001g\teHZ\u0000h\u0018lH*";
                        java.lang.String recoveredValue350 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue349));
                        java.lang.StringBuilder recoveredValue351 = ((java.lang.StringBuilder)(recoveredValue348)).insert((int)(0), (java.lang.String)(recoveredValue350));
                        java.lang.StringBuilder recoveredValue352 = ((java.lang.StringBuilder)(recoveredValue351)).append((int)(recoveredValue339));
                        java.lang.String recoveredValue353 = "E\u0005";
                        java.lang.String recoveredValue354 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue353));
                        java.lang.StringBuilder recoveredValue355 = ((java.lang.StringBuilder)(recoveredValue352)).append((java.lang.String)(recoveredValue354));
                        java.lang.String recoveredValue356 = ((java.lang.StringBuilder)(recoveredValue355)).toString();
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue356));
                        boolean recoveredValue357 = ((java.lang.Object)(recoveredValue346) instanceof com.spire.presentation.ShapeNode);
                        if ((recoveredValue357 ? 1 : 0) == 0) {
                           int recoveredValue358 = recoveredValue339 + (1);
                           int recoveredValue359 = (int)(recoveredValue358);
                           int recoveredValue360 = (int)(recoveredValue358);
                           recoveredValue339 = recoveredValue359;
                           recoveredValue340 = recoveredValue360;
                           continue looprecoveredValue341;
                        } else {
                           com.spire.presentation.ShapeNode recoveredValue361 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue346));
                           com.spire.presentation.ShapeNode recoveredValue362 = recoveredValue361;
                           java.lang.StringBuilder recoveredValue364 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue365 = " ";
                           java.lang.StringBuilder recoveredValue366 = ((java.lang.StringBuilder)(recoveredValue364)).insert((int)(0), (java.lang.String)(recoveredValue365));
                           com.spire.presentation.ShapeType recoveredValue367 = ((com.spire.presentation.ShapeNode)(recoveredValue362)).getShapeType();
                           java.lang.StringBuilder recoveredValue368 = ((java.lang.StringBuilder)(recoveredValue366)).append((java.lang.Object)(recoveredValue367));
                           java.lang.String recoveredValue369 = " ";
                           java.lang.StringBuilder recoveredValue370 = ((java.lang.StringBuilder)(recoveredValue368)).append((java.lang.String)(recoveredValue369));
                           java.lang.String recoveredValue371 = ((java.lang.StringBuilder)(recoveredValue370)).toString();
                           com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue371));
                           int recoveredValue372 = recoveredValue339 + (1);
                           int recoveredValue373 = (int)(recoveredValue372);
                           int recoveredValue374 = (int)(recoveredValue372);
                           recoveredValue339 = recoveredValue373;
                           recoveredValue340 = recoveredValue374;
                           continue looprecoveredValue341;
                        }
                     }
                  }
               }
            }
            }
            case 2: {
            this.spr_u251E__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            com.spire.presentation.packages.sprwvn recoveredValue375 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
            com.spire.presentation.packages.sprwvn recoveredValue376 = recoveredValue375;
            int recoveredValue377 = 0;
            int recoveredValue378 = (int)(recoveredValue377);
            int recoveredValue379 = (int)(0);
            looprecoveredValue380: while (true) {
               int recoveredValue381 = ((com.spire.presentation.packages.sprwvn)(recoveredValue376)).size();
               if (recoveredValue379 >= recoveredValue381) {
                  return;
               } else {
                  java.lang.Object recoveredValue382 = ((com.spire.presentation.packages.sprwvn)(recoveredValue376)).get((int)(recoveredValue378));
                  com.spire.presentation.packages.sprair recoveredValue383 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue382));
                  com.spire.presentation.Shape recoveredValue384 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue383));
                  com.spire.presentation.Shape recoveredValue385 = recoveredValue384;
                  java.lang.StringBuilder recoveredValue387 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue388 = "\u0014\u0000HO\u0001g\teHZ\u0000h\u0018lH*";
                  java.lang.String recoveredValue389 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue388));
                  java.lang.StringBuilder recoveredValue390 = ((java.lang.StringBuilder)(recoveredValue387)).insert((int)(0), (java.lang.String)(recoveredValue389));
                  java.lang.StringBuilder recoveredValue391 = ((java.lang.StringBuilder)(recoveredValue390)).append((int)(recoveredValue378));
                  java.lang.String recoveredValue392 = "E\u0005";
                  java.lang.String recoveredValue393 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue392));
                  java.lang.StringBuilder recoveredValue394 = ((java.lang.StringBuilder)(recoveredValue391)).append((java.lang.String)(recoveredValue393));
                  java.lang.String recoveredValue395 = ((java.lang.StringBuilder)(recoveredValue394)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue395));
                  boolean recoveredValue396 = ((java.lang.Object)(recoveredValue385) instanceof com.spire.presentation.ShapeNode);
                  if ((recoveredValue396 ? 1 : 0) == 0) {
                     int recoveredValue397 = recoveredValue378 + (1);
                     int recoveredValue398 = (int)(recoveredValue397);
                     int recoveredValue399 = (int)(recoveredValue397);
                     recoveredValue378 = recoveredValue398;
                     recoveredValue379 = recoveredValue399;
                     continue looprecoveredValue380;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue400 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue385));
                     com.spire.presentation.ShapeNode recoveredValue401 = recoveredValue400;
                     java.lang.StringBuilder recoveredValue403 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue404 = " ";
                     java.lang.StringBuilder recoveredValue405 = ((java.lang.StringBuilder)(recoveredValue403)).insert((int)(0), (java.lang.String)(recoveredValue404));
                     com.spire.presentation.ShapeType recoveredValue406 = ((com.spire.presentation.ShapeNode)(recoveredValue401)).getShapeType();
                     java.lang.StringBuilder recoveredValue407 = ((java.lang.StringBuilder)(recoveredValue405)).append((java.lang.Object)(recoveredValue406));
                     java.lang.String recoveredValue408 = " ";
                     java.lang.StringBuilder recoveredValue409 = ((java.lang.StringBuilder)(recoveredValue407)).append((java.lang.String)(recoveredValue408));
                     java.lang.String recoveredValue410 = ((java.lang.StringBuilder)(recoveredValue409)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue410));
                     int recoveredValue411 = recoveredValue378 + (1);
                     int recoveredValue412 = (int)(recoveredValue411);
                     int recoveredValue413 = (int)(recoveredValue411);
                     recoveredValue378 = recoveredValue412;
                     recoveredValue379 = recoveredValue413;
                     continue looprecoveredValue380;
                  }
               }
            }
            }
            case 3: {
            this.spr_u2556__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            com.spire.presentation.packages.sprwvn recoveredValue414 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
            com.spire.presentation.packages.sprwvn recoveredValue415 = recoveredValue414;
            int recoveredValue416 = 0;
            int recoveredValue417 = (int)(recoveredValue416);
            int recoveredValue418 = (int)(0);
            looprecoveredValue419: while (true) {
               int recoveredValue420 = ((com.spire.presentation.packages.sprwvn)(recoveredValue415)).size();
               if (recoveredValue418 >= recoveredValue420) {
                  return;
               } else {
                  java.lang.Object recoveredValue421 = ((com.spire.presentation.packages.sprwvn)(recoveredValue415)).get((int)(recoveredValue417));
                  com.spire.presentation.packages.sprair recoveredValue422 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue421));
                  com.spire.presentation.Shape recoveredValue423 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue422));
                  com.spire.presentation.Shape recoveredValue424 = recoveredValue423;
                  java.lang.StringBuilder recoveredValue426 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue427 = "\u0014\u0000HO\u0001g\teHZ\u0000h\u0018lH*";
                  java.lang.String recoveredValue428 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue427));
                  java.lang.StringBuilder recoveredValue429 = ((java.lang.StringBuilder)(recoveredValue426)).insert((int)(0), (java.lang.String)(recoveredValue428));
                  java.lang.StringBuilder recoveredValue430 = ((java.lang.StringBuilder)(recoveredValue429)).append((int)(recoveredValue417));
                  java.lang.String recoveredValue431 = "E\u0005";
                  java.lang.String recoveredValue432 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue431));
                  java.lang.StringBuilder recoveredValue433 = ((java.lang.StringBuilder)(recoveredValue430)).append((java.lang.String)(recoveredValue432));
                  java.lang.String recoveredValue434 = ((java.lang.StringBuilder)(recoveredValue433)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue434));
                  boolean recoveredValue435 = ((java.lang.Object)(recoveredValue424) instanceof com.spire.presentation.ShapeNode);
                  if ((recoveredValue435 ? 1 : 0) == 0) {
                     int recoveredValue436 = recoveredValue417 + (1);
                     int recoveredValue437 = (int)(recoveredValue436);
                     int recoveredValue438 = (int)(recoveredValue436);
                     recoveredValue417 = recoveredValue437;
                     recoveredValue418 = recoveredValue438;
                     continue looprecoveredValue419;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue439 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue424));
                     com.spire.presentation.ShapeNode recoveredValue440 = recoveredValue439;
                     java.lang.StringBuilder recoveredValue442 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue443 = " ";
                     java.lang.StringBuilder recoveredValue444 = ((java.lang.StringBuilder)(recoveredValue442)).insert((int)(0), (java.lang.String)(recoveredValue443));
                     com.spire.presentation.ShapeType recoveredValue445 = ((com.spire.presentation.ShapeNode)(recoveredValue440)).getShapeType();
                     java.lang.StringBuilder recoveredValue446 = ((java.lang.StringBuilder)(recoveredValue444)).append((java.lang.Object)(recoveredValue445));
                     java.lang.String recoveredValue447 = " ";
                     java.lang.StringBuilder recoveredValue448 = ((java.lang.StringBuilder)(recoveredValue446)).append((java.lang.String)(recoveredValue447));
                     java.lang.String recoveredValue449 = ((java.lang.StringBuilder)(recoveredValue448)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue449));
                     int recoveredValue450 = recoveredValue417 + (1);
                     int recoveredValue451 = (int)(recoveredValue450);
                     int recoveredValue452 = (int)(recoveredValue450);
                     recoveredValue417 = recoveredValue451;
                     recoveredValue418 = recoveredValue452;
                     continue looprecoveredValue419;
                  }
               }
            }
            }
            case 4: {
            this.spr_u3027__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            com.spire.presentation.packages.sprwvn recoveredValue453 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
            com.spire.presentation.packages.sprwvn recoveredValue454 = recoveredValue453;
            int recoveredValue455 = 0;
            int recoveredValue456 = (int)(recoveredValue455);
            int recoveredValue457 = (int)(0);
            looprecoveredValue458: while (true) {
               int recoveredValue459 = ((com.spire.presentation.packages.sprwvn)(recoveredValue454)).size();
               if (recoveredValue457 >= recoveredValue459) {
                  return;
               } else {
                  java.lang.Object recoveredValue460 = ((com.spire.presentation.packages.sprwvn)(recoveredValue454)).get((int)(recoveredValue456));
                  com.spire.presentation.packages.sprair recoveredValue461 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue460));
                  com.spire.presentation.Shape recoveredValue462 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue461));
                  com.spire.presentation.Shape recoveredValue463 = recoveredValue462;
                  java.lang.StringBuilder recoveredValue465 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue466 = "\u0014\u0000HO\u0001g\teHZ\u0000h\u0018lH*";
                  java.lang.String recoveredValue467 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue466));
                  java.lang.StringBuilder recoveredValue468 = ((java.lang.StringBuilder)(recoveredValue465)).insert((int)(0), (java.lang.String)(recoveredValue467));
                  java.lang.StringBuilder recoveredValue469 = ((java.lang.StringBuilder)(recoveredValue468)).append((int)(recoveredValue456));
                  java.lang.String recoveredValue470 = "E\u0005";
                  java.lang.String recoveredValue471 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue470));
                  java.lang.StringBuilder recoveredValue472 = ((java.lang.StringBuilder)(recoveredValue469)).append((java.lang.String)(recoveredValue471));
                  java.lang.String recoveredValue473 = ((java.lang.StringBuilder)(recoveredValue472)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue473));
                  boolean recoveredValue474 = ((java.lang.Object)(recoveredValue463) instanceof com.spire.presentation.ShapeNode);
                  if ((recoveredValue474 ? 1 : 0) == 0) {
                     int recoveredValue475 = recoveredValue456 + (1);
                     int recoveredValue476 = (int)(recoveredValue475);
                     int recoveredValue477 = (int)(recoveredValue475);
                     recoveredValue456 = recoveredValue476;
                     recoveredValue457 = recoveredValue477;
                     continue looprecoveredValue458;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue478 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue463));
                     com.spire.presentation.ShapeNode recoveredValue479 = recoveredValue478;
                     java.lang.StringBuilder recoveredValue481 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue482 = " ";
                     java.lang.StringBuilder recoveredValue483 = ((java.lang.StringBuilder)(recoveredValue481)).insert((int)(0), (java.lang.String)(recoveredValue482));
                     com.spire.presentation.ShapeType recoveredValue484 = ((com.spire.presentation.ShapeNode)(recoveredValue479)).getShapeType();
                     java.lang.StringBuilder recoveredValue485 = ((java.lang.StringBuilder)(recoveredValue483)).append((java.lang.Object)(recoveredValue484));
                     java.lang.String recoveredValue486 = " ";
                     java.lang.StringBuilder recoveredValue487 = ((java.lang.StringBuilder)(recoveredValue485)).append((java.lang.String)(recoveredValue486));
                     java.lang.String recoveredValue488 = ((java.lang.StringBuilder)(recoveredValue487)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue488));
                     int recoveredValue489 = recoveredValue456 + (1);
                     int recoveredValue490 = (int)(recoveredValue489);
                     int recoveredValue491 = (int)(recoveredValue489);
                     recoveredValue456 = recoveredValue490;
                     recoveredValue457 = recoveredValue491;
                     continue looprecoveredValue458;
                  }
               }
            }
            }
            case 5: {
            this.spr_u252D__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            com.spire.presentation.packages.sprwvn recoveredValue492 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
            com.spire.presentation.packages.sprwvn recoveredValue493 = recoveredValue492;
            int recoveredValue494 = 0;
            int recoveredValue495 = (int)(recoveredValue494);
            int recoveredValue496 = (int)(0);
            looprecoveredValue497: while (true) {
               int recoveredValue498 = ((com.spire.presentation.packages.sprwvn)(recoveredValue493)).size();
               if (recoveredValue496 >= recoveredValue498) {
                  return;
               } else {
                  java.lang.Object recoveredValue499 = ((com.spire.presentation.packages.sprwvn)(recoveredValue493)).get((int)(recoveredValue495));
                  com.spire.presentation.packages.sprair recoveredValue500 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue499));
                  com.spire.presentation.Shape recoveredValue501 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue500));
                  com.spire.presentation.Shape recoveredValue502 = recoveredValue501;
                  java.lang.StringBuilder recoveredValue504 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue505 = "\u0014\u0000HO\u0001g\teHZ\u0000h\u0018lH*";
                  java.lang.String recoveredValue506 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue505));
                  java.lang.StringBuilder recoveredValue507 = ((java.lang.StringBuilder)(recoveredValue504)).insert((int)(0), (java.lang.String)(recoveredValue506));
                  java.lang.StringBuilder recoveredValue508 = ((java.lang.StringBuilder)(recoveredValue507)).append((int)(recoveredValue495));
                  java.lang.String recoveredValue509 = "E\u0005";
                  java.lang.String recoveredValue510 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue509));
                  java.lang.StringBuilder recoveredValue511 = ((java.lang.StringBuilder)(recoveredValue508)).append((java.lang.String)(recoveredValue510));
                  java.lang.String recoveredValue512 = ((java.lang.StringBuilder)(recoveredValue511)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue512));
                  boolean recoveredValue513 = ((java.lang.Object)(recoveredValue502) instanceof com.spire.presentation.ShapeNode);
                  if ((recoveredValue513 ? 1 : 0) == 0) {
                     int recoveredValue514 = recoveredValue495 + (1);
                     int recoveredValue515 = (int)(recoveredValue514);
                     int recoveredValue516 = (int)(recoveredValue514);
                     recoveredValue495 = recoveredValue515;
                     recoveredValue496 = recoveredValue516;
                     continue looprecoveredValue497;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue517 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue502));
                     com.spire.presentation.ShapeNode recoveredValue518 = recoveredValue517;
                     java.lang.StringBuilder recoveredValue520 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue521 = " ";
                     java.lang.StringBuilder recoveredValue522 = ((java.lang.StringBuilder)(recoveredValue520)).insert((int)(0), (java.lang.String)(recoveredValue521));
                     com.spire.presentation.ShapeType recoveredValue523 = ((com.spire.presentation.ShapeNode)(recoveredValue518)).getShapeType();
                     java.lang.StringBuilder recoveredValue524 = ((java.lang.StringBuilder)(recoveredValue522)).append((java.lang.Object)(recoveredValue523));
                     java.lang.String recoveredValue525 = " ";
                     java.lang.StringBuilder recoveredValue526 = ((java.lang.StringBuilder)(recoveredValue524)).append((java.lang.String)(recoveredValue525));
                     java.lang.String recoveredValue527 = ((java.lang.StringBuilder)(recoveredValue526)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue527));
                     int recoveredValue528 = recoveredValue495 + (1);
                     int recoveredValue529 = (int)(recoveredValue528);
                     int recoveredValue530 = (int)(recoveredValue528);
                     recoveredValue495 = recoveredValue529;
                     recoveredValue496 = recoveredValue530;
                     continue looprecoveredValue497;
                  }
               }
            }
            }
            case 6: {
            this.spr_u2529__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            com.spire.presentation.packages.sprwvn recoveredValue531 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
            com.spire.presentation.packages.sprwvn recoveredValue532 = recoveredValue531;
            int recoveredValue533 = 0;
            int recoveredValue534 = (int)(recoveredValue533);
            int recoveredValue535 = (int)(0);
            looprecoveredValue536: while (true) {
               int recoveredValue537 = ((com.spire.presentation.packages.sprwvn)(recoveredValue532)).size();
               if (recoveredValue535 >= recoveredValue537) {
                  return;
               } else {
                  java.lang.Object recoveredValue538 = ((com.spire.presentation.packages.sprwvn)(recoveredValue532)).get((int)(recoveredValue534));
                  com.spire.presentation.packages.sprair recoveredValue539 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue538));
                  com.spire.presentation.Shape recoveredValue540 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue539));
                  com.spire.presentation.Shape recoveredValue541 = recoveredValue540;
                  java.lang.StringBuilder recoveredValue543 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue544 = "\u0014\u0000HO\u0001g\teHZ\u0000h\u0018lH*";
                  java.lang.String recoveredValue545 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue544));
                  java.lang.StringBuilder recoveredValue546 = ((java.lang.StringBuilder)(recoveredValue543)).insert((int)(0), (java.lang.String)(recoveredValue545));
                  java.lang.StringBuilder recoveredValue547 = ((java.lang.StringBuilder)(recoveredValue546)).append((int)(recoveredValue534));
                  java.lang.String recoveredValue548 = "E\u0005";
                  java.lang.String recoveredValue549 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue548));
                  java.lang.StringBuilder recoveredValue550 = ((java.lang.StringBuilder)(recoveredValue547)).append((java.lang.String)(recoveredValue549));
                  java.lang.String recoveredValue551 = ((java.lang.StringBuilder)(recoveredValue550)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue551));
                  boolean recoveredValue552 = ((java.lang.Object)(recoveredValue541) instanceof com.spire.presentation.ShapeNode);
                  if ((recoveredValue552 ? 1 : 0) == 0) {
                     int recoveredValue553 = recoveredValue534 + (1);
                     int recoveredValue554 = (int)(recoveredValue553);
                     int recoveredValue555 = (int)(recoveredValue553);
                     recoveredValue534 = recoveredValue554;
                     recoveredValue535 = recoveredValue555;
                     continue looprecoveredValue536;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue556 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue541));
                     com.spire.presentation.ShapeNode recoveredValue557 = recoveredValue556;
                     java.lang.StringBuilder recoveredValue559 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue560 = " ";
                     java.lang.StringBuilder recoveredValue561 = ((java.lang.StringBuilder)(recoveredValue559)).insert((int)(0), (java.lang.String)(recoveredValue560));
                     com.spire.presentation.ShapeType recoveredValue562 = ((com.spire.presentation.ShapeNode)(recoveredValue557)).getShapeType();
                     java.lang.StringBuilder recoveredValue563 = ((java.lang.StringBuilder)(recoveredValue561)).append((java.lang.Object)(recoveredValue562));
                     java.lang.String recoveredValue564 = " ";
                     java.lang.StringBuilder recoveredValue565 = ((java.lang.StringBuilder)(recoveredValue563)).append((java.lang.String)(recoveredValue564));
                     java.lang.String recoveredValue566 = ((java.lang.StringBuilder)(recoveredValue565)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue566));
                     int recoveredValue567 = recoveredValue534 + (1);
                     int recoveredValue568 = (int)(recoveredValue567);
                     int recoveredValue569 = (int)(recoveredValue567);
                     recoveredValue534 = recoveredValue568;
                     recoveredValue535 = recoveredValue569;
                     continue looprecoveredValue536;
                  }
               }
            }
            }
            case 7: {
            this.spr_u252A__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            com.spire.presentation.packages.sprwvn recoveredValue570 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
            com.spire.presentation.packages.sprwvn recoveredValue571 = recoveredValue570;
            int recoveredValue572 = 0;
            int recoveredValue573 = (int)(recoveredValue572);
            int recoveredValue574 = (int)(0);
            looprecoveredValue575: while (true) {
               int recoveredValue576 = ((com.spire.presentation.packages.sprwvn)(recoveredValue571)).size();
               if (recoveredValue574 >= recoveredValue576) {
                  return;
               } else {
                  java.lang.Object recoveredValue577 = ((com.spire.presentation.packages.sprwvn)(recoveredValue571)).get((int)(recoveredValue573));
                  com.spire.presentation.packages.sprair recoveredValue578 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue577));
                  com.spire.presentation.Shape recoveredValue579 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue578));
                  com.spire.presentation.Shape recoveredValue580 = recoveredValue579;
                  java.lang.StringBuilder recoveredValue582 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue583 = "\u0014\u0000HO\u0001g\teHZ\u0000h\u0018lH*";
                  java.lang.String recoveredValue584 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue583));
                  java.lang.StringBuilder recoveredValue585 = ((java.lang.StringBuilder)(recoveredValue582)).insert((int)(0), (java.lang.String)(recoveredValue584));
                  java.lang.StringBuilder recoveredValue586 = ((java.lang.StringBuilder)(recoveredValue585)).append((int)(recoveredValue573));
                  java.lang.String recoveredValue587 = "E\u0005";
                  java.lang.String recoveredValue588 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue587));
                  java.lang.StringBuilder recoveredValue589 = ((java.lang.StringBuilder)(recoveredValue586)).append((java.lang.String)(recoveredValue588));
                  java.lang.String recoveredValue590 = ((java.lang.StringBuilder)(recoveredValue589)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue590));
                  boolean recoveredValue591 = ((java.lang.Object)(recoveredValue580) instanceof com.spire.presentation.ShapeNode);
                  if ((recoveredValue591 ? 1 : 0) == 0) {
                     int recoveredValue592 = recoveredValue573 + (1);
                     int recoveredValue593 = (int)(recoveredValue592);
                     int recoveredValue594 = (int)(recoveredValue592);
                     recoveredValue573 = recoveredValue593;
                     recoveredValue574 = recoveredValue594;
                     continue looprecoveredValue575;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue595 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue580));
                     com.spire.presentation.ShapeNode recoveredValue596 = recoveredValue595;
                     java.lang.StringBuilder recoveredValue598 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue599 = " ";
                     java.lang.StringBuilder recoveredValue600 = ((java.lang.StringBuilder)(recoveredValue598)).insert((int)(0), (java.lang.String)(recoveredValue599));
                     com.spire.presentation.ShapeType recoveredValue601 = ((com.spire.presentation.ShapeNode)(recoveredValue596)).getShapeType();
                     java.lang.StringBuilder recoveredValue602 = ((java.lang.StringBuilder)(recoveredValue600)).append((java.lang.Object)(recoveredValue601));
                     java.lang.String recoveredValue603 = " ";
                     java.lang.StringBuilder recoveredValue604 = ((java.lang.StringBuilder)(recoveredValue602)).append((java.lang.String)(recoveredValue603));
                     java.lang.String recoveredValue605 = ((java.lang.StringBuilder)(recoveredValue604)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue605));
                     int recoveredValue606 = recoveredValue573 + (1);
                     int recoveredValue607 = (int)(recoveredValue606);
                     int recoveredValue608 = (int)(recoveredValue606);
                     recoveredValue573 = recoveredValue607;
                     recoveredValue574 = recoveredValue608;
                     continue looprecoveredValue575;
                  }
               }
            }
            }
            case 8: {
            this.spr_u3180__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            com.spire.presentation.packages.sprwvn recoveredValue609 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
            com.spire.presentation.packages.sprwvn recoveredValue610 = recoveredValue609;
            int recoveredValue611 = 0;
            int recoveredValue612 = (int)(recoveredValue611);
            int recoveredValue613 = (int)(0);
            looprecoveredValue614: while (true) {
               int recoveredValue615 = ((com.spire.presentation.packages.sprwvn)(recoveredValue610)).size();
               if (recoveredValue613 >= recoveredValue615) {
                  return;
               } else {
                  java.lang.Object recoveredValue616 = ((com.spire.presentation.packages.sprwvn)(recoveredValue610)).get((int)(recoveredValue612));
                  com.spire.presentation.packages.sprair recoveredValue617 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue616));
                  com.spire.presentation.Shape recoveredValue618 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue617));
                  com.spire.presentation.Shape recoveredValue619 = recoveredValue618;
                  java.lang.StringBuilder recoveredValue621 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue622 = "\u0014\u0000HO\u0001g\teHZ\u0000h\u0018lH*";
                  java.lang.String recoveredValue623 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue622));
                  java.lang.StringBuilder recoveredValue624 = ((java.lang.StringBuilder)(recoveredValue621)).insert((int)(0), (java.lang.String)(recoveredValue623));
                  java.lang.StringBuilder recoveredValue625 = ((java.lang.StringBuilder)(recoveredValue624)).append((int)(recoveredValue612));
                  java.lang.String recoveredValue626 = "E\u0005";
                  java.lang.String recoveredValue627 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue626));
                  java.lang.StringBuilder recoveredValue628 = ((java.lang.StringBuilder)(recoveredValue625)).append((java.lang.String)(recoveredValue627));
                  java.lang.String recoveredValue629 = ((java.lang.StringBuilder)(recoveredValue628)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue629));
                  boolean recoveredValue630 = ((java.lang.Object)(recoveredValue619) instanceof com.spire.presentation.ShapeNode);
                  if ((recoveredValue630 ? 1 : 0) == 0) {
                     int recoveredValue631 = recoveredValue612 + (1);
                     int recoveredValue632 = (int)(recoveredValue631);
                     int recoveredValue633 = (int)(recoveredValue631);
                     recoveredValue612 = recoveredValue632;
                     recoveredValue613 = recoveredValue633;
                     continue looprecoveredValue614;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue634 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue619));
                     com.spire.presentation.ShapeNode recoveredValue635 = recoveredValue634;
                     java.lang.StringBuilder recoveredValue637 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue638 = " ";
                     java.lang.StringBuilder recoveredValue639 = ((java.lang.StringBuilder)(recoveredValue637)).insert((int)(0), (java.lang.String)(recoveredValue638));
                     com.spire.presentation.ShapeType recoveredValue640 = ((com.spire.presentation.ShapeNode)(recoveredValue635)).getShapeType();
                     java.lang.StringBuilder recoveredValue641 = ((java.lang.StringBuilder)(recoveredValue639)).append((java.lang.Object)(recoveredValue640));
                     java.lang.String recoveredValue642 = " ";
                     java.lang.StringBuilder recoveredValue643 = ((java.lang.StringBuilder)(recoveredValue641)).append((java.lang.String)(recoveredValue642));
                     java.lang.String recoveredValue644 = ((java.lang.StringBuilder)(recoveredValue643)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue644));
                     int recoveredValue645 = recoveredValue612 + (1);
                     int recoveredValue646 = (int)(recoveredValue645);
                     int recoveredValue647 = (int)(recoveredValue645);
                     recoveredValue612 = recoveredValue646;
                     recoveredValue613 = recoveredValue647;
                     continue looprecoveredValue614;
                  }
               }
            }
            }
            default: {
            com.spire.presentation.AppException recoveredValue651 = new com.spire.presentation.AppException((java.lang.String)((com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(("$2\u00021\u00177\u00116\b~\u000b1\u0011~\f3\u00152\u00003\u00000\u0011;\u0001\u007f"))))));
            throw recoveredValue651;
            }
         }
      }
   }

   static {
      String[] astring = new String[15];
      boolean flag = true;
      astring[0] = "fromB";
      astring[1] = "fromL";
      astring[2] = "fromR ";
      astring[3] = "fromT";
      astring[4] = "l";
      astring[5] = "ctr";
      astring[6] = "r";
      astring[7] = "b";
      astring[8] = "mid";
      astring[9] = "t";
      astring[10] = "fixed";
      astring[11] = "bal";
      astring[12] = "tR";
      astring[13] = "bL";
      astring[14] = "bR";
      spr_u2031_ = new sprusca(astring);
   }

   public Shape spr_u2504__u2541_/* $VF was: spr┄╁ */(sprwgr sprwgr, sprair sprair) {
      Iterator iterator = sprwgr.spr_u2046_.iterator();

      label36:
      while (true) {
         for (Iterator iterator2 = iterator; iterator2.hasNext(); iterator2 = iterator) {
            sprair sprairx;
            if ((sprairx = (sprair)iterator.next()).spr_u00A9_ != sprclr.spr_u203C_) {
               if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprairx.spr_u2019_, sprair.spr_u201D_.spr_u2013_)) {
                  Iterator iterator1 = sprwgr.spr_u252B__u253F_/* $VF was: spr┫┿ */(sprairx).spr_u00AC__u00AE_/* $VF was: spr¬® */().iterator();

                  while (iterator1.hasNext()) {
                     spremr ax;
                     if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((ax = (spremr)iterator1.next()).spr_u2019_.spr_u00AE_, sprair.spr_u201D_.spr_u00AE_)) {
                        return ax;
                     }
                  }
               }
               continue label36;
            }
         }

         return sprwgr;
      }
   }

   private void spr_u3027__u2540_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) throws com.spire.presentation.AppException, com.spire.presentation.DocumentEditException {
      this.spr_u2519__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.packages.spruxq recoveredValue1 = new com.spire.presentation.packages.spruxq();
      com.spire.presentation.packages.spruxq recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprzmr recoveredValue3 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u201D_;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprzmr)(recoveredValue3)).spr_u2013_;
      com.spire.presentation.packages.sprjkr recoveredValue5 = com.spire.presentation.packages.sprjkr.spr_u2031_;
      com.spire.presentation.packages.sprtgr recoveredValue6 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2046_;
      com.spire.presentation.packages.sprair recoveredValue7 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2581__u253F_((java.lang.String)(recoveredValue4), (com.spire.presentation.packages.sprjkr)(recoveredValue5), (com.spire.presentation.packages.sprtgr)(recoveredValue6));
      com.spire.presentation.packages.sprckr recoveredValue8 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u252B__u253F_((com.spire.presentation.packages.sprair)(recoveredValue7));
      com.spire.presentation.packages.sprckr recoveredValue9 = recoveredValue8;
      if (recoveredValue8 == null) {
         com.spire.presentation.packages.sprwvn recoveredValue10 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
         com.spire.presentation.packages.sprwvn recoveredValue11 = recoveredValue10;
         int recoveredValue12 = 0;
         int recoveredValue13 = (int)(recoveredValue12);
         int recoveredValue14 = (int)(0);
         looprecoveredValue15: while (true) {
            int recoveredValue16 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).size();
            if (recoveredValue14 >= recoveredValue16) {
               int recoveredValue17 = 0;
               int recoveredValue18 = (int)(recoveredValue17);
               int recoveredValue19 = (int)(0);
               looprecoveredValue20: while (true) {
                  int recoveredValue21 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).size();
                  if (recoveredValue19 >= recoveredValue21) {
                     return;
                  } else {
                     java.lang.Object recoveredValue22 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).get((int)(recoveredValue18));
                     com.spire.presentation.packages.sprair recoveredValue23 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue22));
                     com.spire.presentation.packages.sprair recoveredValue24 = recoveredValue23;
                     ((com.spire.presentation.packages.sprair)(recoveredValue24)).spr_u00B6_ = arg1;
                     int recoveredValue25 = recoveredValue18 + (1);
                     ((com.spire.presentation.packages.sprekr)(this)).spr_u2528__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue24), (boolean)(((0 & 1) != 0)));
                     int recoveredValue26 = (int)(recoveredValue25);
                     int recoveredValue27 = (int)(recoveredValue25);
                     recoveredValue18 = recoveredValue26;
                     recoveredValue19 = recoveredValue27;
                     continue looprecoveredValue20;
                  }
               }
            } else {
               java.lang.StringBuilder recoveredValue29 = new java.lang.StringBuilder();
               java.lang.String recoveredValue30 = "ua)$f\u000bh\u001clHZ\u0000h\u0018lH*";
               java.lang.String recoveredValue31 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue30));
               java.lang.StringBuilder recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue29)).insert((int)(0), (java.lang.String)(recoveredValue31));
               java.lang.StringBuilder recoveredValue33 = ((java.lang.StringBuilder)(recoveredValue32)).append((int)(recoveredValue13));
               java.lang.String recoveredValue34 = "E\u0005";
               java.lang.String recoveredValue35 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue34));
               java.lang.StringBuilder recoveredValue36 = ((java.lang.StringBuilder)(recoveredValue33)).append((java.lang.String)(recoveredValue35));
               java.lang.String recoveredValue37 = ((java.lang.StringBuilder)(recoveredValue36)).toString();
               com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue37));
               java.lang.Object recoveredValue38 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).get((int)(recoveredValue13));
               com.spire.presentation.packages.sprair recoveredValue39 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue38));
               com.spire.presentation.Shape recoveredValue40 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue39));
               com.spire.presentation.Shape recoveredValue41 = recoveredValue40;
               boolean recoveredValue42 = ((java.lang.Object)(recoveredValue40) instanceof com.spire.presentation.ShapeNode);
               if ((recoveredValue42 ? 1 : 0) == 0) {
                  int recoveredValue43 = recoveredValue13 + (1);
                  int recoveredValue44 = (int)(recoveredValue43);
                  int recoveredValue45 = (int)(recoveredValue43);
                  recoveredValue13 = recoveredValue44;
                  recoveredValue14 = recoveredValue45;
                  continue looprecoveredValue15;
               } else {
                  com.spire.presentation.ShapeNode recoveredValue46 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue41));
                  com.spire.presentation.ShapeNode recoveredValue47 = recoveredValue46;
                  java.lang.StringBuilder recoveredValue49 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue50 = " ";
                  java.lang.StringBuilder recoveredValue51 = ((java.lang.StringBuilder)(recoveredValue49)).insert((int)(0), (java.lang.String)(recoveredValue50));
                  com.spire.presentation.ShapeType recoveredValue52 = ((com.spire.presentation.ShapeNode)(recoveredValue47)).getShapeType();
                  java.lang.StringBuilder recoveredValue53 = ((java.lang.StringBuilder)(recoveredValue51)).append((java.lang.Object)(recoveredValue52));
                  java.lang.String recoveredValue54 = " ";
                  java.lang.StringBuilder recoveredValue55 = ((java.lang.StringBuilder)(recoveredValue53)).append((java.lang.String)(recoveredValue54));
                  java.lang.String recoveredValue56 = ((java.lang.StringBuilder)(recoveredValue55)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue56));
                  int recoveredValue57 = recoveredValue13 + (1);
                  int recoveredValue58 = (int)(recoveredValue57);
                  int recoveredValue59 = (int)(recoveredValue57);
                  recoveredValue13 = recoveredValue58;
                  recoveredValue14 = recoveredValue59;
                  continue looprecoveredValue15;
               }
            }
         }
      } else {
         com.spire.presentation.packages.spruxq recoveredValue60 = ((com.spire.presentation.packages.sprckr)(recoveredValue9)).spr_u00B6_;
         com.spire.presentation.packages.spruxq recoveredValue61 = recoveredValue60;
         com.spire.presentation.packages.sprwvn recoveredValue62 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
         com.spire.presentation.packages.sprwvn recoveredValue63 = recoveredValue62;
         int recoveredValue64 = 0;
         int recoveredValue65 = (int)(recoveredValue64);
         int recoveredValue66 = (int)(0);
         looprecoveredValue67: while (true) {
            int recoveredValue68 = ((com.spire.presentation.packages.sprwvn)(recoveredValue63)).size();
            if (recoveredValue66 >= recoveredValue68) {
               int recoveredValue69 = 0;
               int recoveredValue70 = (int)(recoveredValue69);
               int recoveredValue71 = (int)(0);
               looprecoveredValue72: while (true) {
                  int recoveredValue73 = ((com.spire.presentation.packages.sprwvn)(recoveredValue63)).size();
                  if (recoveredValue71 >= recoveredValue73) {
                     return;
                  } else {
                     java.lang.Object recoveredValue74 = ((com.spire.presentation.packages.sprwvn)(recoveredValue63)).get((int)(recoveredValue70));
                     com.spire.presentation.packages.sprair recoveredValue75 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue74));
                     com.spire.presentation.packages.sprair recoveredValue76 = recoveredValue75;
                     ((com.spire.presentation.packages.sprair)(recoveredValue76)).spr_u00B6_ = arg1;
                     int recoveredValue77 = recoveredValue70 + (1);
                     ((com.spire.presentation.packages.sprekr)(this)).spr_u2528__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue76), (boolean)(((0 & 1) != 0)));
                     int recoveredValue78 = (int)(recoveredValue77);
                     int recoveredValue79 = (int)(recoveredValue77);
                     recoveredValue70 = recoveredValue78;
                     recoveredValue71 = recoveredValue79;
                     continue looprecoveredValue72;
                  }
               }
            } else {
               java.lang.StringBuilder recoveredValue81 = new java.lang.StringBuilder();
               java.lang.String recoveredValue82 = "ua)$f\u000bh\u001clHZ\u0000h\u0018lH*";
               java.lang.String recoveredValue83 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue82));
               java.lang.StringBuilder recoveredValue84 = ((java.lang.StringBuilder)(recoveredValue81)).insert((int)(0), (java.lang.String)(recoveredValue83));
               java.lang.StringBuilder recoveredValue85 = ((java.lang.StringBuilder)(recoveredValue84)).append((int)(recoveredValue65));
               java.lang.String recoveredValue86 = "E\u0005";
               java.lang.String recoveredValue87 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue86));
               java.lang.StringBuilder recoveredValue88 = ((java.lang.StringBuilder)(recoveredValue85)).append((java.lang.String)(recoveredValue87));
               java.lang.String recoveredValue89 = ((java.lang.StringBuilder)(recoveredValue88)).toString();
               com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue89));
               java.lang.Object recoveredValue90 = ((com.spire.presentation.packages.sprwvn)(recoveredValue63)).get((int)(recoveredValue65));
               com.spire.presentation.packages.sprair recoveredValue91 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue90));
               com.spire.presentation.Shape recoveredValue92 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue91));
               com.spire.presentation.Shape recoveredValue93 = recoveredValue92;
               boolean recoveredValue94 = ((java.lang.Object)(recoveredValue92) instanceof com.spire.presentation.ShapeNode);
               if ((recoveredValue94 ? 1 : 0) == 0) {
                  int recoveredValue95 = recoveredValue65 + (1);
                  int recoveredValue96 = (int)(recoveredValue95);
                  int recoveredValue97 = (int)(recoveredValue95);
                  recoveredValue65 = recoveredValue96;
                  recoveredValue66 = recoveredValue97;
                  continue looprecoveredValue67;
               } else {
                  com.spire.presentation.ShapeNode recoveredValue98 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue93));
                  com.spire.presentation.ShapeNode recoveredValue99 = recoveredValue98;
                  java.lang.StringBuilder recoveredValue101 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue102 = " ";
                  java.lang.StringBuilder recoveredValue103 = ((java.lang.StringBuilder)(recoveredValue101)).insert((int)(0), (java.lang.String)(recoveredValue102));
                  com.spire.presentation.ShapeType recoveredValue104 = ((com.spire.presentation.ShapeNode)(recoveredValue99)).getShapeType();
                  java.lang.StringBuilder recoveredValue105 = ((java.lang.StringBuilder)(recoveredValue103)).append((java.lang.Object)(recoveredValue104));
                  java.lang.String recoveredValue106 = " ";
                  java.lang.StringBuilder recoveredValue107 = ((java.lang.StringBuilder)(recoveredValue105)).append((java.lang.String)(recoveredValue106));
                  java.lang.String recoveredValue108 = ((java.lang.StringBuilder)(recoveredValue107)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue108));
                  int recoveredValue109 = recoveredValue65 + (1);
                  int recoveredValue110 = (int)(recoveredValue109);
                  int recoveredValue111 = (int)(recoveredValue109);
                  recoveredValue65 = recoveredValue110;
                  recoveredValue66 = recoveredValue111;
                  continue looprecoveredValue67;
               }
            }
         }
      }
   }

   private void spr_u2529__u2540_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) throws com.spire.presentation.AppException, com.spire.presentation.DocumentEditException {
      this.spr_u322F__u20E0__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.packages.spruxq recoveredValue1 = new com.spire.presentation.packages.spruxq();
      com.spire.presentation.packages.spruxq recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprzmr recoveredValue3 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u201D_;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprzmr)(recoveredValue3)).spr_u2013_;
      com.spire.presentation.packages.sprjkr recoveredValue5 = com.spire.presentation.packages.sprjkr.spr_u2031_;
      com.spire.presentation.packages.sprtgr recoveredValue6 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2046_;
      com.spire.presentation.packages.sprair recoveredValue7 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2581__u253F_((java.lang.String)(recoveredValue4), (com.spire.presentation.packages.sprjkr)(recoveredValue5), (com.spire.presentation.packages.sprtgr)(recoveredValue6));
      com.spire.presentation.packages.sprckr recoveredValue8 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u252B__u253F_((com.spire.presentation.packages.sprair)(recoveredValue7));
      com.spire.presentation.packages.sprckr recoveredValue9 = recoveredValue8;
      if (recoveredValue8 == null) {
         java.util.Iterator recoveredValue10 = ((java.lang.Iterable)(recoveredValue2)).iterator();
         java.util.Iterator recoveredValue11 = recoveredValue10;
         java.util.Iterator recoveredValue12 = (java.util.Iterator)(recoveredValue10);
         looprecoveredValue13: while (true) {
            boolean recoveredValue14 = ((java.util.Iterator)(recoveredValue12)).hasNext();
            if ((recoveredValue14 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprwvn recoveredValue15 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
               com.spire.presentation.packages.sprwvn recoveredValue16 = recoveredValue15;
               int recoveredValue17 = 0;
               int recoveredValue18 = (int)(recoveredValue17);
               int recoveredValue19 = (int)(0);
               looprecoveredValue20: while (true) {
                  int recoveredValue21 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).size();
                  if (recoveredValue19 >= recoveredValue21) {
                     int recoveredValue22 = 0;
                     int recoveredValue23 = (int)(recoveredValue22);
                     int recoveredValue24 = (int)(0);
                     looprecoveredValue25: while (true) {
                        int recoveredValue26 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).size();
                        if (recoveredValue24 >= recoveredValue26) {
                           return;
                        } else {
                           java.lang.Object recoveredValue27 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).get((int)(recoveredValue23));
                           com.spire.presentation.packages.sprair recoveredValue28 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue27));
                           com.spire.presentation.packages.sprair recoveredValue29 = recoveredValue28;
                           ((com.spire.presentation.packages.sprair)(recoveredValue29)).spr_u00B6_ = arg1;
                           int recoveredValue30 = recoveredValue23 + (1);
                           ((com.spire.presentation.packages.sprekr)(this)).spr_u2528__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue29), (boolean)(((0 & 1) != 0)));
                           int recoveredValue31 = (int)(recoveredValue30);
                           int recoveredValue32 = (int)(recoveredValue30);
                           recoveredValue23 = recoveredValue31;
                           recoveredValue24 = recoveredValue32;
                           continue looprecoveredValue25;
                        }
                     }
                  } else {
                     java.lang.StringBuilder recoveredValue34 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue35 = "ua)$f\u000bh\u001clHZ\u0000h\u0018lH*";
                     java.lang.String recoveredValue36 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue35));
                     java.lang.StringBuilder recoveredValue37 = ((java.lang.StringBuilder)(recoveredValue34)).insert((int)(0), (java.lang.String)(recoveredValue36));
                     java.lang.StringBuilder recoveredValue38 = ((java.lang.StringBuilder)(recoveredValue37)).append((int)(recoveredValue18));
                     java.lang.String recoveredValue39 = "E\u0005";
                     java.lang.String recoveredValue40 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue39));
                     java.lang.StringBuilder recoveredValue41 = ((java.lang.StringBuilder)(recoveredValue38)).append((java.lang.String)(recoveredValue40));
                     java.lang.String recoveredValue42 = ((java.lang.StringBuilder)(recoveredValue41)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue42));
                     java.lang.Object recoveredValue43 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).get((int)(recoveredValue18));
                     com.spire.presentation.packages.sprair recoveredValue44 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue43));
                     com.spire.presentation.Shape recoveredValue45 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue44));
                     com.spire.presentation.Shape recoveredValue46 = recoveredValue45;
                     boolean recoveredValue47 = ((java.lang.Object)(recoveredValue45) instanceof com.spire.presentation.ShapeNode);
                     if ((recoveredValue47 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprvnr recoveredValue48 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        float recoveredValue49 = ((com.spire.presentation.packages.sprvnr)(recoveredValue48)).spr_u2031_;
                        double recoveredValue50 = (double)(recoveredValue49);
                        ((com.spire.presentation.Shape)(recoveredValue46)).setLeft((double)(recoveredValue50));
                        com.spire.presentation.packages.sprvnr recoveredValue51 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        float recoveredValue52 = ((com.spire.presentation.packages.sprvnr)(recoveredValue51)).spr_u203C_;
                        double recoveredValue53 = (double)(recoveredValue52);
                        ((com.spire.presentation.Shape)(recoveredValue46)).setTop((double)(recoveredValue53));
                        com.spire.presentation.packages.sprvnr recoveredValue54 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        float recoveredValue55 = ((com.spire.presentation.packages.sprvnr)(recoveredValue54)).spr_u201D_;
                        ((com.spire.presentation.Shape)(recoveredValue46)).setWidth((float)(recoveredValue55));
                        int recoveredValue56 = recoveredValue18 + (1);
                        com.spire.presentation.packages.sprvnr recoveredValue57 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        float recoveredValue58 = ((com.spire.presentation.packages.sprvnr)(recoveredValue57)).spr_u2020_;
                        ((com.spire.presentation.Shape)(recoveredValue46)).setHeight((float)(recoveredValue58));
                        int recoveredValue59 = (int)(recoveredValue56);
                        int recoveredValue60 = (int)(recoveredValue56);
                        recoveredValue18 = recoveredValue59;
                        recoveredValue19 = recoveredValue60;
                        continue looprecoveredValue20;
                     } else {
                        com.spire.presentation.ShapeNode recoveredValue61 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue46));
                        com.spire.presentation.ShapeNode recoveredValue62 = recoveredValue61;
                        java.lang.StringBuilder recoveredValue64 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue65 = " ";
                        java.lang.StringBuilder recoveredValue66 = ((java.lang.StringBuilder)(recoveredValue64)).insert((int)(0), (java.lang.String)(recoveredValue65));
                        com.spire.presentation.ShapeType recoveredValue67 = ((com.spire.presentation.ShapeNode)(recoveredValue62)).getShapeType();
                        java.lang.StringBuilder recoveredValue68 = ((java.lang.StringBuilder)(recoveredValue66)).append((java.lang.Object)(recoveredValue67));
                        java.lang.String recoveredValue69 = " ";
                        java.lang.StringBuilder recoveredValue70 = ((java.lang.StringBuilder)(recoveredValue68)).append((java.lang.String)(recoveredValue69));
                        java.lang.String recoveredValue71 = ((java.lang.StringBuilder)(recoveredValue70)).toString();
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue71));
                        com.spire.presentation.packages.sprvnr recoveredValue72 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        float recoveredValue73 = ((com.spire.presentation.packages.sprvnr)(recoveredValue72)).spr_u2031_;
                        double recoveredValue74 = (double)(recoveredValue73);
                        ((com.spire.presentation.Shape)(recoveredValue46)).setLeft((double)(recoveredValue74));
                        com.spire.presentation.packages.sprvnr recoveredValue75 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        float recoveredValue76 = ((com.spire.presentation.packages.sprvnr)(recoveredValue75)).spr_u203C_;
                        double recoveredValue77 = (double)(recoveredValue76);
                        ((com.spire.presentation.Shape)(recoveredValue46)).setTop((double)(recoveredValue77));
                        com.spire.presentation.packages.sprvnr recoveredValue78 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        float recoveredValue79 = ((com.spire.presentation.packages.sprvnr)(recoveredValue78)).spr_u201D_;
                        ((com.spire.presentation.Shape)(recoveredValue46)).setWidth((float)(recoveredValue79));
                        int recoveredValue80 = recoveredValue18 + (1);
                        com.spire.presentation.packages.sprvnr recoveredValue81 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        float recoveredValue82 = ((com.spire.presentation.packages.sprvnr)(recoveredValue81)).spr_u2020_;
                        ((com.spire.presentation.Shape)(recoveredValue46)).setHeight((float)(recoveredValue82));
                        int recoveredValue83 = (int)(recoveredValue80);
                        int recoveredValue84 = (int)(recoveredValue80);
                        recoveredValue18 = recoveredValue83;
                        recoveredValue19 = recoveredValue84;
                        continue looprecoveredValue20;
                     }
                  }
               }
            } else {
               java.lang.Object recoveredValue85 = ((java.util.Iterator)(recoveredValue11)).next();
               com.spire.presentation.packages.sprlir recoveredValue86 = (com.spire.presentation.packages.sprlir)((java.lang.Object)(recoveredValue85));
               com.spire.presentation.packages.sprlir recoveredValue87 = recoveredValue86;
               this.spr_u233A__u2541_((com.spire.presentation.packages.sprlir)(recoveredValue87), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg0));
               java.util.Iterator recoveredValue88 = (java.util.Iterator)(recoveredValue11);
               recoveredValue12 = recoveredValue88;
               continue looprecoveredValue13;
            }
         }
      } else {
         com.spire.presentation.packages.spruxq recoveredValue89 = ((com.spire.presentation.packages.sprckr)(recoveredValue9)).spr_u00B6_;
         com.spire.presentation.packages.spruxq recoveredValue90 = recoveredValue89;
         java.util.Iterator recoveredValue91 = ((java.lang.Iterable)(recoveredValue90)).iterator();
         java.util.Iterator recoveredValue92 = recoveredValue91;
         java.util.Iterator recoveredValue93 = (java.util.Iterator)(recoveredValue91);
         looprecoveredValue94: while (true) {
            boolean recoveredValue95 = ((java.util.Iterator)(recoveredValue93)).hasNext();
            if ((recoveredValue95 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprwvn recoveredValue96 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
               com.spire.presentation.packages.sprwvn recoveredValue97 = recoveredValue96;
               int recoveredValue98 = 0;
               int recoveredValue99 = (int)(recoveredValue98);
               int recoveredValue100 = (int)(0);
               looprecoveredValue101: while (true) {
                  int recoveredValue102 = ((com.spire.presentation.packages.sprwvn)(recoveredValue97)).size();
                  if (recoveredValue100 >= recoveredValue102) {
                     int recoveredValue103 = 0;
                     int recoveredValue104 = (int)(recoveredValue103);
                     int recoveredValue105 = (int)(0);
                     looprecoveredValue106: while (true) {
                        int recoveredValue107 = ((com.spire.presentation.packages.sprwvn)(recoveredValue97)).size();
                        if (recoveredValue105 >= recoveredValue107) {
                           return;
                        } else {
                           java.lang.Object recoveredValue108 = ((com.spire.presentation.packages.sprwvn)(recoveredValue97)).get((int)(recoveredValue104));
                           com.spire.presentation.packages.sprair recoveredValue109 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue108));
                           com.spire.presentation.packages.sprair recoveredValue110 = recoveredValue109;
                           ((com.spire.presentation.packages.sprair)(recoveredValue110)).spr_u00B6_ = arg1;
                           int recoveredValue111 = recoveredValue104 + (1);
                           ((com.spire.presentation.packages.sprekr)(this)).spr_u2528__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue110), (boolean)(((0 & 1) != 0)));
                           int recoveredValue112 = (int)(recoveredValue111);
                           int recoveredValue113 = (int)(recoveredValue111);
                           recoveredValue104 = recoveredValue112;
                           recoveredValue105 = recoveredValue113;
                           continue looprecoveredValue106;
                        }
                     }
                  } else {
                     java.lang.StringBuilder recoveredValue115 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue116 = "ua)$f\u000bh\u001clHZ\u0000h\u0018lH*";
                     java.lang.String recoveredValue117 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue116));
                     java.lang.StringBuilder recoveredValue118 = ((java.lang.StringBuilder)(recoveredValue115)).insert((int)(0), (java.lang.String)(recoveredValue117));
                     java.lang.StringBuilder recoveredValue119 = ((java.lang.StringBuilder)(recoveredValue118)).append((int)(recoveredValue99));
                     java.lang.String recoveredValue120 = "E\u0005";
                     java.lang.String recoveredValue121 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue120));
                     java.lang.StringBuilder recoveredValue122 = ((java.lang.StringBuilder)(recoveredValue119)).append((java.lang.String)(recoveredValue121));
                     java.lang.String recoveredValue123 = ((java.lang.StringBuilder)(recoveredValue122)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue123));
                     java.lang.Object recoveredValue124 = ((com.spire.presentation.packages.sprwvn)(recoveredValue97)).get((int)(recoveredValue99));
                     com.spire.presentation.packages.sprair recoveredValue125 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue124));
                     com.spire.presentation.Shape recoveredValue126 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue125));
                     com.spire.presentation.Shape recoveredValue127 = recoveredValue126;
                     boolean recoveredValue128 = ((java.lang.Object)(recoveredValue126) instanceof com.spire.presentation.ShapeNode);
                     if ((recoveredValue128 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprvnr recoveredValue129 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        float recoveredValue130 = ((com.spire.presentation.packages.sprvnr)(recoveredValue129)).spr_u2031_;
                        double recoveredValue131 = (double)(recoveredValue130);
                        ((com.spire.presentation.Shape)(recoveredValue127)).setLeft((double)(recoveredValue131));
                        com.spire.presentation.packages.sprvnr recoveredValue132 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        float recoveredValue133 = ((com.spire.presentation.packages.sprvnr)(recoveredValue132)).spr_u203C_;
                        double recoveredValue134 = (double)(recoveredValue133);
                        ((com.spire.presentation.Shape)(recoveredValue127)).setTop((double)(recoveredValue134));
                        com.spire.presentation.packages.sprvnr recoveredValue135 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        float recoveredValue136 = ((com.spire.presentation.packages.sprvnr)(recoveredValue135)).spr_u201D_;
                        ((com.spire.presentation.Shape)(recoveredValue127)).setWidth((float)(recoveredValue136));
                        int recoveredValue137 = recoveredValue99 + (1);
                        com.spire.presentation.packages.sprvnr recoveredValue138 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        float recoveredValue139 = ((com.spire.presentation.packages.sprvnr)(recoveredValue138)).spr_u2020_;
                        ((com.spire.presentation.Shape)(recoveredValue127)).setHeight((float)(recoveredValue139));
                        int recoveredValue140 = (int)(recoveredValue137);
                        int recoveredValue141 = (int)(recoveredValue137);
                        recoveredValue99 = recoveredValue140;
                        recoveredValue100 = recoveredValue141;
                        continue looprecoveredValue101;
                     } else {
                        com.spire.presentation.ShapeNode recoveredValue142 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue127));
                        com.spire.presentation.ShapeNode recoveredValue143 = recoveredValue142;
                        java.lang.StringBuilder recoveredValue145 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue146 = " ";
                        java.lang.StringBuilder recoveredValue147 = ((java.lang.StringBuilder)(recoveredValue145)).insert((int)(0), (java.lang.String)(recoveredValue146));
                        com.spire.presentation.ShapeType recoveredValue148 = ((com.spire.presentation.ShapeNode)(recoveredValue143)).getShapeType();
                        java.lang.StringBuilder recoveredValue149 = ((java.lang.StringBuilder)(recoveredValue147)).append((java.lang.Object)(recoveredValue148));
                        java.lang.String recoveredValue150 = " ";
                        java.lang.StringBuilder recoveredValue151 = ((java.lang.StringBuilder)(recoveredValue149)).append((java.lang.String)(recoveredValue150));
                        java.lang.String recoveredValue152 = ((java.lang.StringBuilder)(recoveredValue151)).toString();
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue152));
                        com.spire.presentation.packages.sprvnr recoveredValue153 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        float recoveredValue154 = ((com.spire.presentation.packages.sprvnr)(recoveredValue153)).spr_u2031_;
                        double recoveredValue155 = (double)(recoveredValue154);
                        ((com.spire.presentation.Shape)(recoveredValue127)).setLeft((double)(recoveredValue155));
                        com.spire.presentation.packages.sprvnr recoveredValue156 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        float recoveredValue157 = ((com.spire.presentation.packages.sprvnr)(recoveredValue156)).spr_u203C_;
                        double recoveredValue158 = (double)(recoveredValue157);
                        ((com.spire.presentation.Shape)(recoveredValue127)).setTop((double)(recoveredValue158));
                        com.spire.presentation.packages.sprvnr recoveredValue159 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        float recoveredValue160 = ((com.spire.presentation.packages.sprvnr)(recoveredValue159)).spr_u201D_;
                        ((com.spire.presentation.Shape)(recoveredValue127)).setWidth((float)(recoveredValue160));
                        int recoveredValue161 = recoveredValue99 + (1);
                        com.spire.presentation.packages.sprvnr recoveredValue162 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        float recoveredValue163 = ((com.spire.presentation.packages.sprvnr)(recoveredValue162)).spr_u2020_;
                        ((com.spire.presentation.Shape)(recoveredValue127)).setHeight((float)(recoveredValue163));
                        int recoveredValue164 = (int)(recoveredValue161);
                        int recoveredValue165 = (int)(recoveredValue161);
                        recoveredValue99 = recoveredValue164;
                        recoveredValue100 = recoveredValue165;
                        continue looprecoveredValue101;
                     }
                  }
               }
            } else {
               java.lang.Object recoveredValue166 = ((java.util.Iterator)(recoveredValue92)).next();
               com.spire.presentation.packages.sprlir recoveredValue167 = (com.spire.presentation.packages.sprlir)((java.lang.Object)(recoveredValue166));
               com.spire.presentation.packages.sprlir recoveredValue168 = recoveredValue167;
               this.spr_u233A__u2541_((com.spire.presentation.packages.sprlir)(recoveredValue168), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg0));
               java.util.Iterator recoveredValue169 = (java.util.Iterator)(recoveredValue92);
               recoveredValue93 = recoveredValue169;
               continue looprecoveredValue94;
            }
         }
      }
   }

   private void spr_u252D__u2540_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) throws com.spire.presentation.AppException, com.spire.presentation.DocumentEditException {
      this.spr_u2557__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.packages.spruxq recoveredValue1 = new com.spire.presentation.packages.spruxq();
      com.spire.presentation.packages.spruxq recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprzmr recoveredValue3 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u201D_;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprzmr)(recoveredValue3)).spr_u2013_;
      com.spire.presentation.packages.sprjkr recoveredValue5 = com.spire.presentation.packages.sprjkr.spr_u2031_;
      com.spire.presentation.packages.sprtgr recoveredValue6 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2046_;
      com.spire.presentation.packages.sprair recoveredValue7 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2581__u253F_((java.lang.String)(recoveredValue4), (com.spire.presentation.packages.sprjkr)(recoveredValue5), (com.spire.presentation.packages.sprtgr)(recoveredValue6));
      com.spire.presentation.packages.sprckr recoveredValue8 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u252B__u253F_((com.spire.presentation.packages.sprair)(recoveredValue7));
      com.spire.presentation.packages.sprckr recoveredValue9 = recoveredValue8;
      if (recoveredValue8 == null) {
         com.spire.presentation.packages.sprwvn recoveredValue10 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
         com.spire.presentation.packages.sprwvn recoveredValue11 = recoveredValue10;
         com.spire.presentation.packages.sprvnr recoveredValue12 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
         com.spire.presentation.packages.sprlnr recoveredValue13 = (com.spire.presentation.packages.sprlnr)((java.lang.Object)(recoveredValue12));
         com.spire.presentation.packages.sprlnr recoveredValue14 = recoveredValue13;
         com.spire.presentation.Shape recoveredValue15 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
         com.spire.presentation.Shape recoveredValue16 = recoveredValue15;
         int recoveredValue17 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).size();
         if (recoveredValue17 <= 0) {
            com.spire.presentation.Shape recoveredValue18 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            com.spire.presentation.packages.spremr recoveredValue19 = (com.spire.presentation.packages.spremr)((java.lang.Object)(recoveredValue18));
            com.spire.presentation.packages.spremr recoveredValue20 = recoveredValue19;
            com.spire.presentation.ShapeType recoveredValue21 = ((com.spire.presentation.packages.spremr)(recoveredValue19)).getShapeType();
            com.spire.presentation.ShapeType recoveredValue22 = com.spire.presentation.ShapeType.NONE;
            if (((java.lang.Object)(recoveredValue21)) != ((java.lang.Object)(recoveredValue22))) {
               if (recoveredValue16 == null) {
                  return;
               } else {
                  float recoveredValue23 = ((com.spire.presentation.Shape)(recoveredValue16)).getLeft();
                  double recoveredValue24 = (double)(recoveredValue23);
                  ((com.spire.presentation.packages.spremr)(recoveredValue20)).setLeft((double)(recoveredValue24));
                  float recoveredValue25 = ((com.spire.presentation.Shape)(recoveredValue16)).getTop();
                  double recoveredValue26 = (double)(recoveredValue25);
                  ((com.spire.presentation.packages.spremr)(recoveredValue20)).setTop((double)(recoveredValue26));
                  float recoveredValue27 = ((com.spire.presentation.Shape)(recoveredValue16)).getWidth();
                  ((com.spire.presentation.packages.spremr)(recoveredValue20)).setWidth((float)(recoveredValue27));
                  float recoveredValue28 = ((com.spire.presentation.Shape)(recoveredValue16)).getHeight();
                  ((com.spire.presentation.packages.spremr)(recoveredValue20)).setHeight((float)(recoveredValue28));
                  return;
               }
            } else {
               com.spire.presentation.ShapeType recoveredValue29 = com.spire.presentation.ShapeType.RECTANGLE;
               ((com.spire.presentation.packages.spremr)(recoveredValue20)).setShapeType((com.spire.presentation.ShapeType)(recoveredValue29));
               if (recoveredValue16 == null) {
                  return;
               } else {
                  float recoveredValue30 = ((com.spire.presentation.Shape)(recoveredValue16)).getLeft();
                  double recoveredValue31 = (double)(recoveredValue30);
                  ((com.spire.presentation.packages.spremr)(recoveredValue20)).setLeft((double)(recoveredValue31));
                  float recoveredValue32 = ((com.spire.presentation.Shape)(recoveredValue16)).getTop();
                  double recoveredValue33 = (double)(recoveredValue32);
                  ((com.spire.presentation.packages.spremr)(recoveredValue20)).setTop((double)(recoveredValue33));
                  float recoveredValue34 = ((com.spire.presentation.Shape)(recoveredValue16)).getWidth();
                  ((com.spire.presentation.packages.spremr)(recoveredValue20)).setWidth((float)(recoveredValue34));
                  float recoveredValue35 = ((com.spire.presentation.Shape)(recoveredValue16)).getHeight();
                  ((com.spire.presentation.packages.spremr)(recoveredValue20)).setHeight((float)(recoveredValue35));
                  return;
               }
            }
         } else {
            int recoveredValue36 = 0;
            int recoveredValue37 = (int)(recoveredValue36);
            int recoveredValue38 = (int)(0);
            looprecoveredValue39: while (true) {
               int recoveredValue40 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).size();
               if (recoveredValue38 >= recoveredValue40) {
                  int recoveredValue41 = 0;
                  int recoveredValue42 = (int)(recoveredValue41);
                  int recoveredValue43 = (int)(0);
                  looprecoveredValue44: while (true) {
                     int recoveredValue45 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).size();
                     if (recoveredValue43 >= recoveredValue45) {
                        return;
                     } else {
                        java.lang.Object recoveredValue46 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).get((int)(recoveredValue42));
                        com.spire.presentation.packages.sprair recoveredValue47 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue46));
                        com.spire.presentation.packages.sprair recoveredValue48 = recoveredValue47;
                        ((com.spire.presentation.packages.sprair)(recoveredValue48)).spr_u00B6_ = arg1;
                        int recoveredValue49 = recoveredValue42 + (1);
                        ((com.spire.presentation.packages.sprekr)(this)).spr_u2528__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue48), (boolean)(((0 & 1) != 0)));
                        int recoveredValue50 = (int)(recoveredValue49);
                        int recoveredValue51 = (int)(recoveredValue49);
                        recoveredValue42 = recoveredValue50;
                        recoveredValue43 = recoveredValue51;
                        continue looprecoveredValue44;
                     }
                  }
               } else {
                  java.lang.StringBuilder recoveredValue53 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue54 = "ua)$f\u000bh\u001clHZ\u0000h\u0018lH*";
                  java.lang.String recoveredValue55 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue54));
                  java.lang.StringBuilder recoveredValue56 = ((java.lang.StringBuilder)(recoveredValue53)).insert((int)(0), (java.lang.String)(recoveredValue55));
                  java.lang.StringBuilder recoveredValue57 = ((java.lang.StringBuilder)(recoveredValue56)).append((int)(recoveredValue37));
                  java.lang.String recoveredValue58 = "E\u0005";
                  java.lang.String recoveredValue59 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue58));
                  java.lang.StringBuilder recoveredValue60 = ((java.lang.StringBuilder)(recoveredValue57)).append((java.lang.String)(recoveredValue59));
                  java.lang.String recoveredValue61 = ((java.lang.StringBuilder)(recoveredValue60)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue61));
                  java.lang.Object recoveredValue62 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).get((int)(recoveredValue37));
                  com.spire.presentation.packages.sprair recoveredValue63 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue62));
                  com.spire.presentation.Shape recoveredValue64 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue63));
                  com.spire.presentation.Shape recoveredValue65 = recoveredValue64;
                  boolean recoveredValue66 = ((java.lang.Object)(recoveredValue64) instanceof com.spire.presentation.ShapeNode);
                  if ((recoveredValue66 ? 1 : 0) == 0) {
                     if (recoveredValue16 == null) {
                        int recoveredValue67 = recoveredValue37 + (1);
                        int recoveredValue68 = (int)(recoveredValue67);
                        int recoveredValue69 = (int)(recoveredValue67);
                        recoveredValue37 = recoveredValue68;
                        recoveredValue38 = recoveredValue69;
                        continue looprecoveredValue39;
                     } else {
                        float recoveredValue70 = ((com.spire.presentation.Shape)(recoveredValue16)).getLeft();
                        double recoveredValue71 = (double)(recoveredValue70);
                        ((com.spire.presentation.Shape)(recoveredValue65)).setLeft((double)(recoveredValue71));
                        float recoveredValue72 = ((com.spire.presentation.Shape)(recoveredValue16)).getTop();
                        double recoveredValue73 = (double)(recoveredValue72);
                        ((com.spire.presentation.Shape)(recoveredValue65)).setTop((double)(recoveredValue73));
                        float recoveredValue74 = ((com.spire.presentation.Shape)(recoveredValue16)).getWidth();
                        ((com.spire.presentation.Shape)(recoveredValue65)).setWidth((float)(recoveredValue74));
                        float recoveredValue75 = ((com.spire.presentation.Shape)(recoveredValue16)).getHeight();
                        ((com.spire.presentation.Shape)(recoveredValue65)).setHeight((float)(recoveredValue75));
                        int recoveredValue76 = recoveredValue37 + (1);
                        int recoveredValue77 = (int)(recoveredValue76);
                        int recoveredValue78 = (int)(recoveredValue76);
                        recoveredValue37 = recoveredValue77;
                        recoveredValue38 = recoveredValue78;
                        continue looprecoveredValue39;
                     }
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue79 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue65));
                     com.spire.presentation.ShapeNode recoveredValue80 = recoveredValue79;
                     java.lang.StringBuilder recoveredValue82 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue83 = " ";
                     java.lang.StringBuilder recoveredValue84 = ((java.lang.StringBuilder)(recoveredValue82)).insert((int)(0), (java.lang.String)(recoveredValue83));
                     com.spire.presentation.ShapeType recoveredValue85 = ((com.spire.presentation.ShapeNode)(recoveredValue80)).getShapeType();
                     java.lang.StringBuilder recoveredValue86 = ((java.lang.StringBuilder)(recoveredValue84)).append((java.lang.Object)(recoveredValue85));
                     java.lang.String recoveredValue87 = " ";
                     java.lang.StringBuilder recoveredValue88 = ((java.lang.StringBuilder)(recoveredValue86)).append((java.lang.String)(recoveredValue87));
                     java.lang.String recoveredValue89 = ((java.lang.StringBuilder)(recoveredValue88)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue89));
                     if (recoveredValue16 == null) {
                        int recoveredValue90 = recoveredValue37 + (1);
                        int recoveredValue91 = (int)(recoveredValue90);
                        int recoveredValue92 = (int)(recoveredValue90);
                        recoveredValue37 = recoveredValue91;
                        recoveredValue38 = recoveredValue92;
                        continue looprecoveredValue39;
                     } else {
                        float recoveredValue93 = ((com.spire.presentation.Shape)(recoveredValue16)).getLeft();
                        double recoveredValue94 = (double)(recoveredValue93);
                        ((com.spire.presentation.Shape)(recoveredValue65)).setLeft((double)(recoveredValue94));
                        float recoveredValue95 = ((com.spire.presentation.Shape)(recoveredValue16)).getTop();
                        double recoveredValue96 = (double)(recoveredValue95);
                        ((com.spire.presentation.Shape)(recoveredValue65)).setTop((double)(recoveredValue96));
                        float recoveredValue97 = ((com.spire.presentation.Shape)(recoveredValue16)).getWidth();
                        ((com.spire.presentation.Shape)(recoveredValue65)).setWidth((float)(recoveredValue97));
                        float recoveredValue98 = ((com.spire.presentation.Shape)(recoveredValue16)).getHeight();
                        ((com.spire.presentation.Shape)(recoveredValue65)).setHeight((float)(recoveredValue98));
                        int recoveredValue99 = recoveredValue37 + (1);
                        int recoveredValue100 = (int)(recoveredValue99);
                        int recoveredValue101 = (int)(recoveredValue99);
                        recoveredValue37 = recoveredValue100;
                        recoveredValue38 = recoveredValue101;
                        continue looprecoveredValue39;
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.spruxq recoveredValue102 = ((com.spire.presentation.packages.sprckr)(recoveredValue9)).spr_u00B6_;
         com.spire.presentation.packages.spruxq recoveredValue103 = recoveredValue102;
         com.spire.presentation.packages.sprwvn recoveredValue104 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
         com.spire.presentation.packages.sprwvn recoveredValue105 = recoveredValue104;
         com.spire.presentation.packages.sprvnr recoveredValue106 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
         com.spire.presentation.packages.sprlnr recoveredValue107 = (com.spire.presentation.packages.sprlnr)((java.lang.Object)(recoveredValue106));
         com.spire.presentation.packages.sprlnr recoveredValue108 = recoveredValue107;
         com.spire.presentation.Shape recoveredValue109 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
         com.spire.presentation.Shape recoveredValue110 = recoveredValue109;
         int recoveredValue111 = ((com.spire.presentation.packages.sprwvn)(recoveredValue105)).size();
         if (recoveredValue111 <= 0) {
            com.spire.presentation.Shape recoveredValue112 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            com.spire.presentation.packages.spremr recoveredValue113 = (com.spire.presentation.packages.spremr)((java.lang.Object)(recoveredValue112));
            com.spire.presentation.packages.spremr recoveredValue114 = recoveredValue113;
            com.spire.presentation.ShapeType recoveredValue115 = ((com.spire.presentation.packages.spremr)(recoveredValue113)).getShapeType();
            com.spire.presentation.ShapeType recoveredValue116 = com.spire.presentation.ShapeType.NONE;
            if (((java.lang.Object)(recoveredValue115)) != ((java.lang.Object)(recoveredValue116))) {
               if (recoveredValue110 == null) {
                  return;
               } else {
                  float recoveredValue117 = ((com.spire.presentation.Shape)(recoveredValue110)).getLeft();
                  double recoveredValue118 = (double)(recoveredValue117);
                  ((com.spire.presentation.packages.spremr)(recoveredValue114)).setLeft((double)(recoveredValue118));
                  float recoveredValue119 = ((com.spire.presentation.Shape)(recoveredValue110)).getTop();
                  double recoveredValue120 = (double)(recoveredValue119);
                  ((com.spire.presentation.packages.spremr)(recoveredValue114)).setTop((double)(recoveredValue120));
                  float recoveredValue121 = ((com.spire.presentation.Shape)(recoveredValue110)).getWidth();
                  ((com.spire.presentation.packages.spremr)(recoveredValue114)).setWidth((float)(recoveredValue121));
                  float recoveredValue122 = ((com.spire.presentation.Shape)(recoveredValue110)).getHeight();
                  ((com.spire.presentation.packages.spremr)(recoveredValue114)).setHeight((float)(recoveredValue122));
                  return;
               }
            } else {
               com.spire.presentation.ShapeType recoveredValue123 = com.spire.presentation.ShapeType.RECTANGLE;
               ((com.spire.presentation.packages.spremr)(recoveredValue114)).setShapeType((com.spire.presentation.ShapeType)(recoveredValue123));
               if (recoveredValue110 == null) {
                  return;
               } else {
                  float recoveredValue124 = ((com.spire.presentation.Shape)(recoveredValue110)).getLeft();
                  double recoveredValue125 = (double)(recoveredValue124);
                  ((com.spire.presentation.packages.spremr)(recoveredValue114)).setLeft((double)(recoveredValue125));
                  float recoveredValue126 = ((com.spire.presentation.Shape)(recoveredValue110)).getTop();
                  double recoveredValue127 = (double)(recoveredValue126);
                  ((com.spire.presentation.packages.spremr)(recoveredValue114)).setTop((double)(recoveredValue127));
                  float recoveredValue128 = ((com.spire.presentation.Shape)(recoveredValue110)).getWidth();
                  ((com.spire.presentation.packages.spremr)(recoveredValue114)).setWidth((float)(recoveredValue128));
                  float recoveredValue129 = ((com.spire.presentation.Shape)(recoveredValue110)).getHeight();
                  ((com.spire.presentation.packages.spremr)(recoveredValue114)).setHeight((float)(recoveredValue129));
                  return;
               }
            }
         } else {
            int recoveredValue130 = 0;
            int recoveredValue131 = (int)(recoveredValue130);
            int recoveredValue132 = (int)(0);
            looprecoveredValue133: while (true) {
               int recoveredValue134 = ((com.spire.presentation.packages.sprwvn)(recoveredValue105)).size();
               if (recoveredValue132 >= recoveredValue134) {
                  int recoveredValue135 = 0;
                  int recoveredValue136 = (int)(recoveredValue135);
                  int recoveredValue137 = (int)(0);
                  looprecoveredValue138: while (true) {
                     int recoveredValue139 = ((com.spire.presentation.packages.sprwvn)(recoveredValue105)).size();
                     if (recoveredValue137 >= recoveredValue139) {
                        return;
                     } else {
                        java.lang.Object recoveredValue140 = ((com.spire.presentation.packages.sprwvn)(recoveredValue105)).get((int)(recoveredValue136));
                        com.spire.presentation.packages.sprair recoveredValue141 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue140));
                        com.spire.presentation.packages.sprair recoveredValue142 = recoveredValue141;
                        ((com.spire.presentation.packages.sprair)(recoveredValue142)).spr_u00B6_ = arg1;
                        int recoveredValue143 = recoveredValue136 + (1);
                        ((com.spire.presentation.packages.sprekr)(this)).spr_u2528__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue142), (boolean)(((0 & 1) != 0)));
                        int recoveredValue144 = (int)(recoveredValue143);
                        int recoveredValue145 = (int)(recoveredValue143);
                        recoveredValue136 = recoveredValue144;
                        recoveredValue137 = recoveredValue145;
                        continue looprecoveredValue138;
                     }
                  }
               } else {
                  java.lang.StringBuilder recoveredValue147 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue148 = "ua)$f\u000bh\u001clHZ\u0000h\u0018lH*";
                  java.lang.String recoveredValue149 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue148));
                  java.lang.StringBuilder recoveredValue150 = ((java.lang.StringBuilder)(recoveredValue147)).insert((int)(0), (java.lang.String)(recoveredValue149));
                  java.lang.StringBuilder recoveredValue151 = ((java.lang.StringBuilder)(recoveredValue150)).append((int)(recoveredValue131));
                  java.lang.String recoveredValue152 = "E\u0005";
                  java.lang.String recoveredValue153 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue152));
                  java.lang.StringBuilder recoveredValue154 = ((java.lang.StringBuilder)(recoveredValue151)).append((java.lang.String)(recoveredValue153));
                  java.lang.String recoveredValue155 = ((java.lang.StringBuilder)(recoveredValue154)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue155));
                  java.lang.Object recoveredValue156 = ((com.spire.presentation.packages.sprwvn)(recoveredValue105)).get((int)(recoveredValue131));
                  com.spire.presentation.packages.sprair recoveredValue157 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue156));
                  com.spire.presentation.Shape recoveredValue158 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue157));
                  com.spire.presentation.Shape recoveredValue159 = recoveredValue158;
                  boolean recoveredValue160 = ((java.lang.Object)(recoveredValue158) instanceof com.spire.presentation.ShapeNode);
                  if ((recoveredValue160 ? 1 : 0) == 0) {
                     if (recoveredValue110 == null) {
                        int recoveredValue161 = recoveredValue131 + (1);
                        int recoveredValue162 = (int)(recoveredValue161);
                        int recoveredValue163 = (int)(recoveredValue161);
                        recoveredValue131 = recoveredValue162;
                        recoveredValue132 = recoveredValue163;
                        continue looprecoveredValue133;
                     } else {
                        float recoveredValue164 = ((com.spire.presentation.Shape)(recoveredValue110)).getLeft();
                        double recoveredValue165 = (double)(recoveredValue164);
                        ((com.spire.presentation.Shape)(recoveredValue159)).setLeft((double)(recoveredValue165));
                        float recoveredValue166 = ((com.spire.presentation.Shape)(recoveredValue110)).getTop();
                        double recoveredValue167 = (double)(recoveredValue166);
                        ((com.spire.presentation.Shape)(recoveredValue159)).setTop((double)(recoveredValue167));
                        float recoveredValue168 = ((com.spire.presentation.Shape)(recoveredValue110)).getWidth();
                        ((com.spire.presentation.Shape)(recoveredValue159)).setWidth((float)(recoveredValue168));
                        float recoveredValue169 = ((com.spire.presentation.Shape)(recoveredValue110)).getHeight();
                        ((com.spire.presentation.Shape)(recoveredValue159)).setHeight((float)(recoveredValue169));
                        int recoveredValue170 = recoveredValue131 + (1);
                        int recoveredValue171 = (int)(recoveredValue170);
                        int recoveredValue172 = (int)(recoveredValue170);
                        recoveredValue131 = recoveredValue171;
                        recoveredValue132 = recoveredValue172;
                        continue looprecoveredValue133;
                     }
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue173 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue159));
                     com.spire.presentation.ShapeNode recoveredValue174 = recoveredValue173;
                     java.lang.StringBuilder recoveredValue176 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue177 = " ";
                     java.lang.StringBuilder recoveredValue178 = ((java.lang.StringBuilder)(recoveredValue176)).insert((int)(0), (java.lang.String)(recoveredValue177));
                     com.spire.presentation.ShapeType recoveredValue179 = ((com.spire.presentation.ShapeNode)(recoveredValue174)).getShapeType();
                     java.lang.StringBuilder recoveredValue180 = ((java.lang.StringBuilder)(recoveredValue178)).append((java.lang.Object)(recoveredValue179));
                     java.lang.String recoveredValue181 = " ";
                     java.lang.StringBuilder recoveredValue182 = ((java.lang.StringBuilder)(recoveredValue180)).append((java.lang.String)(recoveredValue181));
                     java.lang.String recoveredValue183 = ((java.lang.StringBuilder)(recoveredValue182)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue183));
                     if (recoveredValue110 == null) {
                        int recoveredValue184 = recoveredValue131 + (1);
                        int recoveredValue185 = (int)(recoveredValue184);
                        int recoveredValue186 = (int)(recoveredValue184);
                        recoveredValue131 = recoveredValue185;
                        recoveredValue132 = recoveredValue186;
                        continue looprecoveredValue133;
                     } else {
                        float recoveredValue187 = ((com.spire.presentation.Shape)(recoveredValue110)).getLeft();
                        double recoveredValue188 = (double)(recoveredValue187);
                        ((com.spire.presentation.Shape)(recoveredValue159)).setLeft((double)(recoveredValue188));
                        float recoveredValue189 = ((com.spire.presentation.Shape)(recoveredValue110)).getTop();
                        double recoveredValue190 = (double)(recoveredValue189);
                        ((com.spire.presentation.Shape)(recoveredValue159)).setTop((double)(recoveredValue190));
                        float recoveredValue191 = ((com.spire.presentation.Shape)(recoveredValue110)).getWidth();
                        ((com.spire.presentation.Shape)(recoveredValue159)).setWidth((float)(recoveredValue191));
                        float recoveredValue192 = ((com.spire.presentation.Shape)(recoveredValue110)).getHeight();
                        ((com.spire.presentation.Shape)(recoveredValue159)).setHeight((float)(recoveredValue192));
                        int recoveredValue193 = recoveredValue131 + (1);
                        int recoveredValue194 = (int)(recoveredValue193);
                        int recoveredValue195 = (int)(recoveredValue193);
                        recoveredValue131 = recoveredValue194;
                        recoveredValue132 = recoveredValue195;
                        continue looprecoveredValue133;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u252A__u2541_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) throws com.spire.presentation.AppException, com.spire.presentation.DocumentEditException {
      this.spr_uFEFF__u2014__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.packages.spruxq recoveredValue1 = new com.spire.presentation.packages.spruxq();
      com.spire.presentation.packages.spruxq recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprzmr recoveredValue3 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u201D_;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprzmr)(recoveredValue3)).spr_u2013_;
      com.spire.presentation.packages.sprjkr recoveredValue5 = com.spire.presentation.packages.sprjkr.spr_u2031_;
      com.spire.presentation.packages.sprtgr recoveredValue6 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2046_;
      com.spire.presentation.packages.sprair recoveredValue7 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2581__u253F_((java.lang.String)(recoveredValue4), (com.spire.presentation.packages.sprjkr)(recoveredValue5), (com.spire.presentation.packages.sprtgr)(recoveredValue6));
      com.spire.presentation.packages.sprckr recoveredValue8 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u252B__u253F_((com.spire.presentation.packages.sprair)(recoveredValue7));
      com.spire.presentation.packages.sprckr recoveredValue9 = recoveredValue8;
      if (recoveredValue8 == null) {
         com.spire.presentation.packages.sprwvn recoveredValue10 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
         com.spire.presentation.packages.sprwvn recoveredValue11 = recoveredValue10;
         int recoveredValue12 = 0;
         int recoveredValue13 = (int)(recoveredValue12);
         int recoveredValue14 = (int)(0);
         looprecoveredValue15: while (true) {
            int recoveredValue16 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).size();
            if (recoveredValue14 >= recoveredValue16) {
               int recoveredValue17 = 0;
               int recoveredValue18 = (int)(recoveredValue17);
               int recoveredValue19 = (int)(0);
               looprecoveredValue20: while (true) {
                  int recoveredValue21 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).size();
                  if (recoveredValue19 >= recoveredValue21) {
                     return;
                  } else {
                     java.lang.Object recoveredValue22 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).get((int)(recoveredValue18));
                     com.spire.presentation.packages.sprair recoveredValue23 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue22));
                     com.spire.presentation.packages.sprair recoveredValue24 = recoveredValue23;
                     ((com.spire.presentation.packages.sprair)(recoveredValue24)).spr_u00B6_ = arg1;
                     int recoveredValue25 = recoveredValue18 + (1);
                     ((com.spire.presentation.packages.sprekr)(this)).spr_u2528__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue24), (boolean)(((0 & 1) != 0)));
                     int recoveredValue26 = (int)(recoveredValue25);
                     int recoveredValue27 = (int)(recoveredValue25);
                     recoveredValue18 = recoveredValue26;
                     recoveredValue19 = recoveredValue27;
                     continue looprecoveredValue20;
                  }
               }
            } else {
               java.lang.StringBuilder recoveredValue29 = new java.lang.StringBuilder();
               java.lang.String recoveredValue30 = "ua)$f\u000bh\u001clHZ\u0000h\u0018lH*";
               java.lang.String recoveredValue31 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue30));
               java.lang.StringBuilder recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue29)).insert((int)(0), (java.lang.String)(recoveredValue31));
               java.lang.StringBuilder recoveredValue33 = ((java.lang.StringBuilder)(recoveredValue32)).append((int)(recoveredValue13));
               java.lang.String recoveredValue34 = "E\u0005";
               java.lang.String recoveredValue35 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue34));
               java.lang.StringBuilder recoveredValue36 = ((java.lang.StringBuilder)(recoveredValue33)).append((java.lang.String)(recoveredValue35));
               java.lang.String recoveredValue37 = ((java.lang.StringBuilder)(recoveredValue36)).toString();
               com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue37));
               java.lang.Object recoveredValue38 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).get((int)(recoveredValue13));
               com.spire.presentation.packages.sprair recoveredValue39 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue38));
               com.spire.presentation.Shape recoveredValue40 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue39));
               com.spire.presentation.Shape recoveredValue41 = recoveredValue40;
               boolean recoveredValue42 = ((java.lang.Object)(recoveredValue40) instanceof com.spire.presentation.ShapeNode);
               if ((recoveredValue42 ? 1 : 0) == 0) {
                  int recoveredValue43 = recoveredValue13 + (1);
                  int recoveredValue44 = (int)(recoveredValue43);
                  int recoveredValue45 = (int)(recoveredValue43);
                  recoveredValue13 = recoveredValue44;
                  recoveredValue14 = recoveredValue45;
                  continue looprecoveredValue15;
               } else {
                  com.spire.presentation.ShapeNode recoveredValue46 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue41));
                  com.spire.presentation.ShapeNode recoveredValue47 = recoveredValue46;
                  java.lang.StringBuilder recoveredValue49 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue50 = " ";
                  java.lang.StringBuilder recoveredValue51 = ((java.lang.StringBuilder)(recoveredValue49)).insert((int)(0), (java.lang.String)(recoveredValue50));
                  com.spire.presentation.ShapeType recoveredValue52 = ((com.spire.presentation.ShapeNode)(recoveredValue47)).getShapeType();
                  java.lang.StringBuilder recoveredValue53 = ((java.lang.StringBuilder)(recoveredValue51)).append((java.lang.Object)(recoveredValue52));
                  java.lang.String recoveredValue54 = " ";
                  java.lang.StringBuilder recoveredValue55 = ((java.lang.StringBuilder)(recoveredValue53)).append((java.lang.String)(recoveredValue54));
                  java.lang.String recoveredValue56 = ((java.lang.StringBuilder)(recoveredValue55)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue56));
                  int recoveredValue57 = recoveredValue13 + (1);
                  int recoveredValue58 = (int)(recoveredValue57);
                  int recoveredValue59 = (int)(recoveredValue57);
                  recoveredValue13 = recoveredValue58;
                  recoveredValue14 = recoveredValue59;
                  continue looprecoveredValue15;
               }
            }
         }
      } else {
         com.spire.presentation.packages.spruxq recoveredValue60 = ((com.spire.presentation.packages.sprckr)(recoveredValue9)).spr_u00B6_;
         com.spire.presentation.packages.spruxq recoveredValue61 = recoveredValue60;
         com.spire.presentation.packages.sprwvn recoveredValue62 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
         com.spire.presentation.packages.sprwvn recoveredValue63 = recoveredValue62;
         int recoveredValue64 = 0;
         int recoveredValue65 = (int)(recoveredValue64);
         int recoveredValue66 = (int)(0);
         looprecoveredValue67: while (true) {
            int recoveredValue68 = ((com.spire.presentation.packages.sprwvn)(recoveredValue63)).size();
            if (recoveredValue66 >= recoveredValue68) {
               int recoveredValue69 = 0;
               int recoveredValue70 = (int)(recoveredValue69);
               int recoveredValue71 = (int)(0);
               looprecoveredValue72: while (true) {
                  int recoveredValue73 = ((com.spire.presentation.packages.sprwvn)(recoveredValue63)).size();
                  if (recoveredValue71 >= recoveredValue73) {
                     return;
                  } else {
                     java.lang.Object recoveredValue74 = ((com.spire.presentation.packages.sprwvn)(recoveredValue63)).get((int)(recoveredValue70));
                     com.spire.presentation.packages.sprair recoveredValue75 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue74));
                     com.spire.presentation.packages.sprair recoveredValue76 = recoveredValue75;
                     ((com.spire.presentation.packages.sprair)(recoveredValue76)).spr_u00B6_ = arg1;
                     int recoveredValue77 = recoveredValue70 + (1);
                     ((com.spire.presentation.packages.sprekr)(this)).spr_u2528__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue76), (boolean)(((0 & 1) != 0)));
                     int recoveredValue78 = (int)(recoveredValue77);
                     int recoveredValue79 = (int)(recoveredValue77);
                     recoveredValue70 = recoveredValue78;
                     recoveredValue71 = recoveredValue79;
                     continue looprecoveredValue72;
                  }
               }
            } else {
               java.lang.StringBuilder recoveredValue81 = new java.lang.StringBuilder();
               java.lang.String recoveredValue82 = "ua)$f\u000bh\u001clHZ\u0000h\u0018lH*";
               java.lang.String recoveredValue83 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue82));
               java.lang.StringBuilder recoveredValue84 = ((java.lang.StringBuilder)(recoveredValue81)).insert((int)(0), (java.lang.String)(recoveredValue83));
               java.lang.StringBuilder recoveredValue85 = ((java.lang.StringBuilder)(recoveredValue84)).append((int)(recoveredValue65));
               java.lang.String recoveredValue86 = "E\u0005";
               java.lang.String recoveredValue87 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue86));
               java.lang.StringBuilder recoveredValue88 = ((java.lang.StringBuilder)(recoveredValue85)).append((java.lang.String)(recoveredValue87));
               java.lang.String recoveredValue89 = ((java.lang.StringBuilder)(recoveredValue88)).toString();
               com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue89));
               java.lang.Object recoveredValue90 = ((com.spire.presentation.packages.sprwvn)(recoveredValue63)).get((int)(recoveredValue65));
               com.spire.presentation.packages.sprair recoveredValue91 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue90));
               com.spire.presentation.Shape recoveredValue92 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue91));
               com.spire.presentation.Shape recoveredValue93 = recoveredValue92;
               boolean recoveredValue94 = ((java.lang.Object)(recoveredValue92) instanceof com.spire.presentation.ShapeNode);
               if ((recoveredValue94 ? 1 : 0) == 0) {
                  int recoveredValue95 = recoveredValue65 + (1);
                  int recoveredValue96 = (int)(recoveredValue95);
                  int recoveredValue97 = (int)(recoveredValue95);
                  recoveredValue65 = recoveredValue96;
                  recoveredValue66 = recoveredValue97;
                  continue looprecoveredValue67;
               } else {
                  com.spire.presentation.ShapeNode recoveredValue98 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue93));
                  com.spire.presentation.ShapeNode recoveredValue99 = recoveredValue98;
                  java.lang.StringBuilder recoveredValue101 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue102 = " ";
                  java.lang.StringBuilder recoveredValue103 = ((java.lang.StringBuilder)(recoveredValue101)).insert((int)(0), (java.lang.String)(recoveredValue102));
                  com.spire.presentation.ShapeType recoveredValue104 = ((com.spire.presentation.ShapeNode)(recoveredValue99)).getShapeType();
                  java.lang.StringBuilder recoveredValue105 = ((java.lang.StringBuilder)(recoveredValue103)).append((java.lang.Object)(recoveredValue104));
                  java.lang.String recoveredValue106 = " ";
                  java.lang.StringBuilder recoveredValue107 = ((java.lang.StringBuilder)(recoveredValue105)).append((java.lang.String)(recoveredValue106));
                  java.lang.String recoveredValue108 = ((java.lang.StringBuilder)(recoveredValue107)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue108));
                  int recoveredValue109 = recoveredValue65 + (1);
                  int recoveredValue110 = (int)(recoveredValue109);
                  int recoveredValue111 = (int)(recoveredValue109);
                  recoveredValue65 = recoveredValue110;
                  recoveredValue66 = recoveredValue111;
                  continue looprecoveredValue67;
               }
            }
         }
      }
   }

   private void spr_u3180__u2540_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) throws com.spire.presentation.AppException, com.spire.presentation.DocumentEditException {
      this.spr_u2520__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.packages.spruxq recoveredValue1 = new com.spire.presentation.packages.spruxq();
      com.spire.presentation.packages.spruxq recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprzmr recoveredValue3 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u201D_;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprzmr)(recoveredValue3)).spr_u2013_;
      com.spire.presentation.packages.sprjkr recoveredValue5 = com.spire.presentation.packages.sprjkr.spr_u2031_;
      com.spire.presentation.packages.sprtgr recoveredValue6 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2046_;
      com.spire.presentation.packages.sprair recoveredValue7 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2581__u253F_((java.lang.String)(recoveredValue4), (com.spire.presentation.packages.sprjkr)(recoveredValue5), (com.spire.presentation.packages.sprtgr)(recoveredValue6));
      com.spire.presentation.packages.sprckr recoveredValue8 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u252B__u253F_((com.spire.presentation.packages.sprair)(recoveredValue7));
      com.spire.presentation.packages.sprckr recoveredValue9 = recoveredValue8;
      if (recoveredValue8 == null) {
         java.util.Iterator recoveredValue10 = ((java.lang.Iterable)(recoveredValue2)).iterator();
         java.util.Iterator recoveredValue11 = recoveredValue10;
         java.util.Iterator recoveredValue12 = (java.util.Iterator)(recoveredValue10);
         looprecoveredValue13: while (true) {
            boolean recoveredValue14 = ((java.util.Iterator)(recoveredValue12)).hasNext();
            if ((recoveredValue14 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprwvn recoveredValue15 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
               com.spire.presentation.packages.sprwvn recoveredValue16 = recoveredValue15;
               com.spire.presentation.packages.sprvnr recoveredValue17 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
               com.spire.presentation.packages.sprvjr recoveredValue18 = (com.spire.presentation.packages.sprvjr)((java.lang.Object)(recoveredValue17));
               com.spire.presentation.packages.sprvjr recoveredValue19 = recoveredValue18;
               float recoveredValue20 = ((com.spire.presentation.packages.sprvnr)(recoveredValue18)).spr_u201D_;
               float recoveredValue21 = recoveredValue20;
               float recoveredValue22 = ((com.spire.presentation.packages.sprvnr)(recoveredValue18)).spr_u2020_;
               float recoveredValue23 = recoveredValue22;
               int recoveredValue24 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).size();
               int recoveredValue25 = (2 * recoveredValue24);
               float recoveredValue26 = (float)(recoveredValue25);
               float recoveredValue27 = (recoveredValue21 / recoveredValue26);
               float recoveredValue28 = recoveredValue27;
               int recoveredValue29 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).size();
               float recoveredValue30 = (float)(recoveredValue29);
               float recoveredValue31 = (recoveredValue23 / recoveredValue30);
               float recoveredValue32 = recoveredValue31;
               float recoveredValue33 = (recoveredValue21 * 100000.0F);
               float recoveredValue34 = (recoveredValue23 * 2.0F);
               float recoveredValue35 = (recoveredValue33 / recoveredValue34);
               long recoveredValue36 = (long)(recoveredValue35);
               long recoveredValue37 = recoveredValue36;
               int recoveredValue38 = 0;
               int recoveredValue39 = (int)(recoveredValue38);
               int recoveredValue40 = (int)(0);
               looprecoveredValue41: while (true) {
                  int recoveredValue42 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).size();
                  if (recoveredValue40 >= recoveredValue42) {
                     int recoveredValue43 = 0;
                     int recoveredValue44 = (int)(recoveredValue43);
                     int recoveredValue45 = (int)(0);
                     looprecoveredValue46: while (true) {
                        int recoveredValue47 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).size();
                        if (recoveredValue45 >= recoveredValue47) {
                           return;
                        } else {
                           java.lang.Object recoveredValue48 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).get((int)(recoveredValue44));
                           com.spire.presentation.packages.sprair recoveredValue49 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue48));
                           com.spire.presentation.packages.sprair recoveredValue50 = recoveredValue49;
                           ((com.spire.presentation.packages.sprair)(recoveredValue50)).spr_u00B6_ = arg1;
                           int recoveredValue51 = recoveredValue44 + (1);
                           ((com.spire.presentation.packages.sprekr)(this)).spr_u2528__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue50), (boolean)(((0 & 1) != 0)));
                           int recoveredValue52 = (int)(recoveredValue51);
                           int recoveredValue53 = (int)(recoveredValue51);
                           recoveredValue44 = recoveredValue52;
                           recoveredValue45 = recoveredValue53;
                           continue looprecoveredValue46;
                        }
                     }
                  } else {
                     java.lang.StringBuilder recoveredValue55 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue56 = "ua)$f\u000bh\u001clHZ\u0000h\u0018lH*";
                     java.lang.String recoveredValue57 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue56));
                     java.lang.StringBuilder recoveredValue58 = ((java.lang.StringBuilder)(recoveredValue55)).insert((int)(0), (java.lang.String)(recoveredValue57));
                     java.lang.StringBuilder recoveredValue59 = ((java.lang.StringBuilder)(recoveredValue58)).append((int)(recoveredValue39));
                     java.lang.String recoveredValue60 = "E\u0005";
                     java.lang.String recoveredValue61 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue60));
                     java.lang.StringBuilder recoveredValue62 = ((java.lang.StringBuilder)(recoveredValue59)).append((java.lang.String)(recoveredValue61));
                     java.lang.String recoveredValue63 = ((java.lang.StringBuilder)(recoveredValue62)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue63));
                     java.lang.Object recoveredValue64 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).get((int)(recoveredValue39));
                     com.spire.presentation.packages.sprair recoveredValue65 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue64));
                     com.spire.presentation.Shape recoveredValue66 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue65));
                     com.spire.presentation.Shape recoveredValue67 = recoveredValue66;
                     boolean recoveredValue68 = ((java.lang.Object)(recoveredValue66) instanceof com.spire.presentation.ShapeNode);
                     if ((recoveredValue68 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue69 = "fromB";
                        java.lang.String recoveredValue70 = ((com.spire.presentation.packages.sprvjr)(recoveredValue19)).spr_u2026_;
                        boolean recoveredValue71 = ((java.lang.String)(recoveredValue69)).equals((java.lang.Object)(recoveredValue70));
                        if ((recoveredValue71 ? 1 : 0) == 0) {
                           float recoveredValue72 = ((com.spire.presentation.packages.sprvnr)(recoveredValue19)).spr_u2031_;
                           float recoveredValue73 = (recoveredValue21 / 2.0F);
                           float recoveredValue74 = (recoveredValue72 + recoveredValue73);
                           int recoveredValue75 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).size();
                           int recoveredValue76 = (recoveredValue75 - recoveredValue39);
                           float recoveredValue77 = (float)(recoveredValue76);
                           float recoveredValue78 = (recoveredValue77 * recoveredValue28);
                           float recoveredValue79 = (recoveredValue74 - recoveredValue78);
                           double recoveredValue80 = (double)(recoveredValue79);
                           ((com.spire.presentation.Shape)(recoveredValue67)).setLeft((double)(recoveredValue80));
                           int recoveredValue81 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).size();
                           int recoveredValue82 = (recoveredValue81 - recoveredValue39);
                           float recoveredValue83 = (float)(recoveredValue82);
                           float recoveredValue84 = (recoveredValue83 * recoveredValue28);
                           float recoveredValue85 = (recoveredValue84 * 2.0F);
                           ((com.spire.presentation.Shape)(recoveredValue67)).setWidth((float)(recoveredValue85));
                           float recoveredValue86 = ((com.spire.presentation.packages.sprvnr)(recoveredValue19)).spr_u203C_;
                           int recoveredValue87 = (recoveredValue39 + 1);
                           float recoveredValue88 = (float)(recoveredValue87);
                           float recoveredValue89 = (recoveredValue88 * recoveredValue32);
                           float recoveredValue90 = (recoveredValue86 + recoveredValue89);
                           double recoveredValue91 = (double)(recoveredValue90);
                           ((com.spire.presentation.Shape)(recoveredValue67)).setTop((double)(recoveredValue91));
                           float recoveredValue92 = -(recoveredValue32);
                           ((com.spire.presentation.Shape)(recoveredValue67)).setHeight((float)(recoveredValue92));
                           int recoveredValue93 = recoveredValue39 + (1);
                           int recoveredValue94 = (int)(recoveredValue93);
                           int recoveredValue95 = (int)(recoveredValue93);
                           recoveredValue39 = recoveredValue94;
                           recoveredValue40 = recoveredValue95;
                           continue looprecoveredValue41;
                        } else {
                           float recoveredValue96 = ((com.spire.presentation.packages.sprvnr)(recoveredValue19)).spr_u2031_;
                           float recoveredValue97 = (recoveredValue21 / 2.0F);
                           float recoveredValue98 = (recoveredValue96 + recoveredValue97);
                           int recoveredValue99 = (recoveredValue39 + 1);
                           float recoveredValue100 = (float)(recoveredValue99);
                           float recoveredValue101 = (recoveredValue100 * recoveredValue28);
                           float recoveredValue102 = (recoveredValue98 - recoveredValue101);
                           double recoveredValue103 = (double)(recoveredValue102);
                           ((com.spire.presentation.Shape)(recoveredValue67)).setLeft((double)(recoveredValue103));
                           int recoveredValue104 = (recoveredValue39 + 1);
                           float recoveredValue105 = (float)(recoveredValue104);
                           float recoveredValue106 = (recoveredValue105 * recoveredValue28);
                           float recoveredValue107 = (recoveredValue106 * 2.0F);
                           ((com.spire.presentation.Shape)(recoveredValue67)).setWidth((float)(recoveredValue107));
                           float recoveredValue108 = ((com.spire.presentation.packages.sprvnr)(recoveredValue19)).spr_u203C_;
                           float recoveredValue109 = (float)(recoveredValue39);
                           float recoveredValue110 = (recoveredValue109 * recoveredValue32);
                           float recoveredValue111 = (recoveredValue108 + recoveredValue110);
                           double recoveredValue112 = (double)(recoveredValue111);
                           ((com.spire.presentation.Shape)(recoveredValue67)).setTop((double)(recoveredValue112));
                           ((com.spire.presentation.Shape)(recoveredValue67)).setHeight((float)(recoveredValue32));
                           int recoveredValue113 = recoveredValue39 + (1);
                           int recoveredValue114 = (int)(recoveredValue113);
                           int recoveredValue115 = (int)(recoveredValue113);
                           recoveredValue39 = recoveredValue114;
                           recoveredValue40 = recoveredValue115;
                           continue looprecoveredValue41;
                        }
                     } else {
                        com.spire.presentation.ShapeNode recoveredValue116 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue67));
                        com.spire.presentation.ShapeNode recoveredValue117 = recoveredValue116;
                        com.spire.presentation.ShapeType recoveredValue118 = ((com.spire.presentation.ShapeNode)(recoveredValue116)).getShapeType();
                        com.spire.presentation.ShapeType recoveredValue119 = com.spire.presentation.ShapeType.NONE;
                        if (((java.lang.Object)(recoveredValue118)) != ((java.lang.Object)(recoveredValue119))) {
                           java.lang.StringBuilder recoveredValue121 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue122 = " ";
                           java.lang.StringBuilder recoveredValue123 = ((java.lang.StringBuilder)(recoveredValue121)).insert((int)(0), (java.lang.String)(recoveredValue122));
                           com.spire.presentation.ShapeType recoveredValue124 = ((com.spire.presentation.ShapeNode)(recoveredValue117)).getShapeType();
                           java.lang.StringBuilder recoveredValue125 = ((java.lang.StringBuilder)(recoveredValue123)).append((java.lang.Object)(recoveredValue124));
                           java.lang.String recoveredValue126 = " ";
                           java.lang.StringBuilder recoveredValue127 = ((java.lang.StringBuilder)(recoveredValue125)).append((java.lang.String)(recoveredValue126));
                           java.lang.String recoveredValue128 = ((java.lang.StringBuilder)(recoveredValue127)).toString();
                           com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue128));
                           java.lang.String recoveredValue129 = "fromB";
                           java.lang.String recoveredValue130 = ((com.spire.presentation.packages.sprvjr)(recoveredValue19)).spr_u2026_;
                           boolean recoveredValue131 = ((java.lang.String)(recoveredValue129)).equals((java.lang.Object)(recoveredValue130));
                           if ((recoveredValue131 ? 1 : 0) == 0) {
                              float recoveredValue132 = ((com.spire.presentation.packages.sprvnr)(recoveredValue19)).spr_u2031_;
                              float recoveredValue133 = (recoveredValue21 / 2.0F);
                              float recoveredValue134 = (recoveredValue132 + recoveredValue133);
                              int recoveredValue135 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).size();
                              int recoveredValue136 = (recoveredValue135 - recoveredValue39);
                              float recoveredValue137 = (float)(recoveredValue136);
                              float recoveredValue138 = (recoveredValue137 * recoveredValue28);
                              float recoveredValue139 = (recoveredValue134 - recoveredValue138);
                              double recoveredValue140 = (double)(recoveredValue139);
                              ((com.spire.presentation.Shape)(recoveredValue67)).setLeft((double)(recoveredValue140));
                              int recoveredValue141 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).size();
                              int recoveredValue142 = (recoveredValue141 - recoveredValue39);
                              float recoveredValue143 = (float)(recoveredValue142);
                              float recoveredValue144 = (recoveredValue143 * recoveredValue28);
                              float recoveredValue145 = (recoveredValue144 * 2.0F);
                              ((com.spire.presentation.Shape)(recoveredValue67)).setWidth((float)(recoveredValue145));
                              float recoveredValue146 = ((com.spire.presentation.packages.sprvnr)(recoveredValue19)).spr_u203C_;
                              int recoveredValue147 = (recoveredValue39 + 1);
                              float recoveredValue148 = (float)(recoveredValue147);
                              float recoveredValue149 = (recoveredValue148 * recoveredValue32);
                              float recoveredValue150 = (recoveredValue146 + recoveredValue149);
                              double recoveredValue151 = (double)(recoveredValue150);
                              ((com.spire.presentation.Shape)(recoveredValue67)).setTop((double)(recoveredValue151));
                              float recoveredValue152 = -(recoveredValue32);
                              ((com.spire.presentation.Shape)(recoveredValue67)).setHeight((float)(recoveredValue152));
                              int recoveredValue153 = recoveredValue39 + (1);
                              int recoveredValue154 = (int)(recoveredValue153);
                              int recoveredValue155 = (int)(recoveredValue153);
                              recoveredValue39 = recoveredValue154;
                              recoveredValue40 = recoveredValue155;
                              continue looprecoveredValue41;
                           } else {
                              float recoveredValue156 = ((com.spire.presentation.packages.sprvnr)(recoveredValue19)).spr_u2031_;
                              float recoveredValue157 = (recoveredValue21 / 2.0F);
                              float recoveredValue158 = (recoveredValue156 + recoveredValue157);
                              int recoveredValue159 = (recoveredValue39 + 1);
                              float recoveredValue160 = (float)(recoveredValue159);
                              float recoveredValue161 = (recoveredValue160 * recoveredValue28);
                              float recoveredValue162 = (recoveredValue158 - recoveredValue161);
                              double recoveredValue163 = (double)(recoveredValue162);
                              ((com.spire.presentation.Shape)(recoveredValue67)).setLeft((double)(recoveredValue163));
                              int recoveredValue164 = (recoveredValue39 + 1);
                              float recoveredValue165 = (float)(recoveredValue164);
                              float recoveredValue166 = (recoveredValue165 * recoveredValue28);
                              float recoveredValue167 = (recoveredValue166 * 2.0F);
                              ((com.spire.presentation.Shape)(recoveredValue67)).setWidth((float)(recoveredValue167));
                              float recoveredValue168 = ((com.spire.presentation.packages.sprvnr)(recoveredValue19)).spr_u203C_;
                              float recoveredValue169 = (float)(recoveredValue39);
                              float recoveredValue170 = (recoveredValue169 * recoveredValue32);
                              float recoveredValue171 = (recoveredValue168 + recoveredValue170);
                              double recoveredValue172 = (double)(recoveredValue171);
                              ((com.spire.presentation.Shape)(recoveredValue67)).setTop((double)(recoveredValue172));
                              ((com.spire.presentation.Shape)(recoveredValue67)).setHeight((float)(recoveredValue32));
                              int recoveredValue173 = recoveredValue39 + (1);
                              int recoveredValue174 = (int)(recoveredValue173);
                              int recoveredValue175 = (int)(recoveredValue173);
                              recoveredValue39 = recoveredValue174;
                              recoveredValue40 = recoveredValue175;
                              continue looprecoveredValue41;
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue177 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue178 = " ";
                           java.lang.StringBuilder recoveredValue179 = ((java.lang.StringBuilder)(recoveredValue177)).insert((int)(0), (java.lang.String)(recoveredValue178));
                           com.spire.presentation.ShapeType recoveredValue180 = ((com.spire.presentation.ShapeNode)(recoveredValue117)).getShapeType();
                           java.lang.StringBuilder recoveredValue181 = ((java.lang.StringBuilder)(recoveredValue179)).append((java.lang.Object)(recoveredValue180));
                           java.lang.String recoveredValue182 = " ";
                           java.lang.StringBuilder recoveredValue183 = ((java.lang.StringBuilder)(recoveredValue181)).append((java.lang.String)(recoveredValue182));
                           java.lang.String recoveredValue184 = ((java.lang.StringBuilder)(recoveredValue183)).toString();
                           com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue184));
                           java.lang.String recoveredValue185 = "fromB";
                           java.lang.String recoveredValue186 = ((com.spire.presentation.packages.sprvjr)(recoveredValue19)).spr_u2026_;
                           boolean recoveredValue187 = ((java.lang.String)(recoveredValue185)).equals((java.lang.Object)(recoveredValue186));
                           if ((recoveredValue187 ? 1 : 0) == 0) {
                              float recoveredValue188 = ((com.spire.presentation.packages.sprvnr)(recoveredValue19)).spr_u2031_;
                              float recoveredValue189 = (recoveredValue21 / 2.0F);
                              float recoveredValue190 = (recoveredValue188 + recoveredValue189);
                              int recoveredValue191 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).size();
                              int recoveredValue192 = (recoveredValue191 - recoveredValue39);
                              float recoveredValue193 = (float)(recoveredValue192);
                              float recoveredValue194 = (recoveredValue193 * recoveredValue28);
                              float recoveredValue195 = (recoveredValue190 - recoveredValue194);
                              double recoveredValue196 = (double)(recoveredValue195);
                              ((com.spire.presentation.Shape)(recoveredValue67)).setLeft((double)(recoveredValue196));
                              int recoveredValue197 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).size();
                              int recoveredValue198 = (recoveredValue197 - recoveredValue39);
                              float recoveredValue199 = (float)(recoveredValue198);
                              float recoveredValue200 = (recoveredValue199 * recoveredValue28);
                              float recoveredValue201 = (recoveredValue200 * 2.0F);
                              ((com.spire.presentation.Shape)(recoveredValue67)).setWidth((float)(recoveredValue201));
                              float recoveredValue202 = ((com.spire.presentation.packages.sprvnr)(recoveredValue19)).spr_u203C_;
                              int recoveredValue203 = (recoveredValue39 + 1);
                              float recoveredValue204 = (float)(recoveredValue203);
                              float recoveredValue205 = (recoveredValue204 * recoveredValue32);
                              float recoveredValue206 = (recoveredValue202 + recoveredValue205);
                              double recoveredValue207 = (double)(recoveredValue206);
                              ((com.spire.presentation.Shape)(recoveredValue67)).setTop((double)(recoveredValue207));
                              float recoveredValue208 = -(recoveredValue32);
                              ((com.spire.presentation.Shape)(recoveredValue67)).setHeight((float)(recoveredValue208));
                              int recoveredValue209 = recoveredValue39 + (1);
                              int recoveredValue210 = (int)(recoveredValue209);
                              int recoveredValue211 = (int)(recoveredValue209);
                              recoveredValue39 = recoveredValue210;
                              recoveredValue40 = recoveredValue211;
                              continue looprecoveredValue41;
                           } else {
                              float recoveredValue212 = ((com.spire.presentation.packages.sprvnr)(recoveredValue19)).spr_u2031_;
                              float recoveredValue213 = (recoveredValue21 / 2.0F);
                              float recoveredValue214 = (recoveredValue212 + recoveredValue213);
                              int recoveredValue215 = (recoveredValue39 + 1);
                              float recoveredValue216 = (float)(recoveredValue215);
                              float recoveredValue217 = (recoveredValue216 * recoveredValue28);
                              float recoveredValue218 = (recoveredValue214 - recoveredValue217);
                              double recoveredValue219 = (double)(recoveredValue218);
                              ((com.spire.presentation.Shape)(recoveredValue67)).setLeft((double)(recoveredValue219));
                              int recoveredValue220 = (recoveredValue39 + 1);
                              float recoveredValue221 = (float)(recoveredValue220);
                              float recoveredValue222 = (recoveredValue221 * recoveredValue28);
                              float recoveredValue223 = (recoveredValue222 * 2.0F);
                              ((com.spire.presentation.Shape)(recoveredValue67)).setWidth((float)(recoveredValue223));
                              float recoveredValue224 = ((com.spire.presentation.packages.sprvnr)(recoveredValue19)).spr_u203C_;
                              float recoveredValue225 = (float)(recoveredValue39);
                              float recoveredValue226 = (recoveredValue225 * recoveredValue32);
                              float recoveredValue227 = (recoveredValue224 + recoveredValue226);
                              double recoveredValue228 = (double)(recoveredValue227);
                              ((com.spire.presentation.Shape)(recoveredValue67)).setTop((double)(recoveredValue228));
                              ((com.spire.presentation.Shape)(recoveredValue67)).setHeight((float)(recoveredValue32));
                              int recoveredValue229 = recoveredValue39 + (1);
                              int recoveredValue230 = (int)(recoveredValue229);
                              int recoveredValue231 = (int)(recoveredValue229);
                              recoveredValue39 = recoveredValue230;
                              recoveredValue40 = recoveredValue231;
                              continue looprecoveredValue41;
                           }
                        }
                     }
                  }
               }
            } else {
               java.lang.Object recoveredValue232 = ((java.util.Iterator)(recoveredValue11)).next();
               com.spire.presentation.packages.sprlir recoveredValue233 = (com.spire.presentation.packages.sprlir)((java.lang.Object)(recoveredValue232));
               com.spire.presentation.packages.sprlir recoveredValue234 = recoveredValue233;
               this.spr_u233A__u2541_((com.spire.presentation.packages.sprlir)(recoveredValue234), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg0));
               java.util.Iterator recoveredValue235 = (java.util.Iterator)(recoveredValue11);
               recoveredValue12 = recoveredValue235;
               continue looprecoveredValue13;
            }
         }
      } else {
         com.spire.presentation.packages.spruxq recoveredValue236 = ((com.spire.presentation.packages.sprckr)(recoveredValue9)).spr_u00B6_;
         com.spire.presentation.packages.spruxq recoveredValue237 = recoveredValue236;
         java.util.Iterator recoveredValue238 = ((java.lang.Iterable)(recoveredValue237)).iterator();
         java.util.Iterator recoveredValue239 = recoveredValue238;
         java.util.Iterator recoveredValue240 = (java.util.Iterator)(recoveredValue238);
         looprecoveredValue241: while (true) {
            boolean recoveredValue242 = ((java.util.Iterator)(recoveredValue240)).hasNext();
            if ((recoveredValue242 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprwvn recoveredValue243 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
               com.spire.presentation.packages.sprwvn recoveredValue244 = recoveredValue243;
               com.spire.presentation.packages.sprvnr recoveredValue245 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
               com.spire.presentation.packages.sprvjr recoveredValue246 = (com.spire.presentation.packages.sprvjr)((java.lang.Object)(recoveredValue245));
               com.spire.presentation.packages.sprvjr recoveredValue247 = recoveredValue246;
               float recoveredValue248 = ((com.spire.presentation.packages.sprvnr)(recoveredValue246)).spr_u201D_;
               float recoveredValue249 = recoveredValue248;
               float recoveredValue250 = ((com.spire.presentation.packages.sprvnr)(recoveredValue246)).spr_u2020_;
               float recoveredValue251 = recoveredValue250;
               int recoveredValue252 = ((com.spire.presentation.packages.sprwvn)(recoveredValue244)).size();
               int recoveredValue253 = (2 * recoveredValue252);
               float recoveredValue254 = (float)(recoveredValue253);
               float recoveredValue255 = (recoveredValue249 / recoveredValue254);
               float recoveredValue256 = recoveredValue255;
               int recoveredValue257 = ((com.spire.presentation.packages.sprwvn)(recoveredValue244)).size();
               float recoveredValue258 = (float)(recoveredValue257);
               float recoveredValue259 = (recoveredValue251 / recoveredValue258);
               float recoveredValue260 = recoveredValue259;
               float recoveredValue261 = (recoveredValue249 * 100000.0F);
               float recoveredValue262 = (recoveredValue251 * 2.0F);
               float recoveredValue263 = (recoveredValue261 / recoveredValue262);
               long recoveredValue264 = (long)(recoveredValue263);
               long recoveredValue265 = recoveredValue264;
               int recoveredValue266 = 0;
               int recoveredValue267 = (int)(recoveredValue266);
               int recoveredValue268 = (int)(0);
               looprecoveredValue269: while (true) {
                  int recoveredValue270 = ((com.spire.presentation.packages.sprwvn)(recoveredValue244)).size();
                  if (recoveredValue268 >= recoveredValue270) {
                     int recoveredValue271 = 0;
                     int recoveredValue272 = (int)(recoveredValue271);
                     int recoveredValue273 = (int)(0);
                     looprecoveredValue274: while (true) {
                        int recoveredValue275 = ((com.spire.presentation.packages.sprwvn)(recoveredValue244)).size();
                        if (recoveredValue273 >= recoveredValue275) {
                           return;
                        } else {
                           java.lang.Object recoveredValue276 = ((com.spire.presentation.packages.sprwvn)(recoveredValue244)).get((int)(recoveredValue272));
                           com.spire.presentation.packages.sprair recoveredValue277 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue276));
                           com.spire.presentation.packages.sprair recoveredValue278 = recoveredValue277;
                           ((com.spire.presentation.packages.sprair)(recoveredValue278)).spr_u00B6_ = arg1;
                           int recoveredValue279 = recoveredValue272 + (1);
                           ((com.spire.presentation.packages.sprekr)(this)).spr_u2528__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue278), (boolean)(((0 & 1) != 0)));
                           int recoveredValue280 = (int)(recoveredValue279);
                           int recoveredValue281 = (int)(recoveredValue279);
                           recoveredValue272 = recoveredValue280;
                           recoveredValue273 = recoveredValue281;
                           continue looprecoveredValue274;
                        }
                     }
                  } else {
                     java.lang.StringBuilder recoveredValue283 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue284 = "ua)$f\u000bh\u001clHZ\u0000h\u0018lH*";
                     java.lang.String recoveredValue285 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue284));
                     java.lang.StringBuilder recoveredValue286 = ((java.lang.StringBuilder)(recoveredValue283)).insert((int)(0), (java.lang.String)(recoveredValue285));
                     java.lang.StringBuilder recoveredValue287 = ((java.lang.StringBuilder)(recoveredValue286)).append((int)(recoveredValue267));
                     java.lang.String recoveredValue288 = "E\u0005";
                     java.lang.String recoveredValue289 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue288));
                     java.lang.StringBuilder recoveredValue290 = ((java.lang.StringBuilder)(recoveredValue287)).append((java.lang.String)(recoveredValue289));
                     java.lang.String recoveredValue291 = ((java.lang.StringBuilder)(recoveredValue290)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue291));
                     java.lang.Object recoveredValue292 = ((com.spire.presentation.packages.sprwvn)(recoveredValue244)).get((int)(recoveredValue267));
                     com.spire.presentation.packages.sprair recoveredValue293 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue292));
                     com.spire.presentation.Shape recoveredValue294 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue293));
                     com.spire.presentation.Shape recoveredValue295 = recoveredValue294;
                     boolean recoveredValue296 = ((java.lang.Object)(recoveredValue294) instanceof com.spire.presentation.ShapeNode);
                     if ((recoveredValue296 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue297 = "fromB";
                        java.lang.String recoveredValue298 = ((com.spire.presentation.packages.sprvjr)(recoveredValue247)).spr_u2026_;
                        boolean recoveredValue299 = ((java.lang.String)(recoveredValue297)).equals((java.lang.Object)(recoveredValue298));
                        if ((recoveredValue299 ? 1 : 0) == 0) {
                           float recoveredValue300 = ((com.spire.presentation.packages.sprvnr)(recoveredValue247)).spr_u2031_;
                           float recoveredValue301 = (recoveredValue249 / 2.0F);
                           float recoveredValue302 = (recoveredValue300 + recoveredValue301);
                           int recoveredValue303 = ((com.spire.presentation.packages.sprwvn)(recoveredValue244)).size();
                           int recoveredValue304 = (recoveredValue303 - recoveredValue267);
                           float recoveredValue305 = (float)(recoveredValue304);
                           float recoveredValue306 = (recoveredValue305 * recoveredValue256);
                           float recoveredValue307 = (recoveredValue302 - recoveredValue306);
                           double recoveredValue308 = (double)(recoveredValue307);
                           ((com.spire.presentation.Shape)(recoveredValue295)).setLeft((double)(recoveredValue308));
                           int recoveredValue309 = ((com.spire.presentation.packages.sprwvn)(recoveredValue244)).size();
                           int recoveredValue310 = (recoveredValue309 - recoveredValue267);
                           float recoveredValue311 = (float)(recoveredValue310);
                           float recoveredValue312 = (recoveredValue311 * recoveredValue256);
                           float recoveredValue313 = (recoveredValue312 * 2.0F);
                           ((com.spire.presentation.Shape)(recoveredValue295)).setWidth((float)(recoveredValue313));
                           float recoveredValue314 = ((com.spire.presentation.packages.sprvnr)(recoveredValue247)).spr_u203C_;
                           int recoveredValue315 = (recoveredValue267 + 1);
                           float recoveredValue316 = (float)(recoveredValue315);
                           float recoveredValue317 = (recoveredValue316 * recoveredValue260);
                           float recoveredValue318 = (recoveredValue314 + recoveredValue317);
                           double recoveredValue319 = (double)(recoveredValue318);
                           ((com.spire.presentation.Shape)(recoveredValue295)).setTop((double)(recoveredValue319));
                           float recoveredValue320 = -(recoveredValue260);
                           ((com.spire.presentation.Shape)(recoveredValue295)).setHeight((float)(recoveredValue320));
                           int recoveredValue321 = recoveredValue267 + (1);
                           int recoveredValue322 = (int)(recoveredValue321);
                           int recoveredValue323 = (int)(recoveredValue321);
                           recoveredValue267 = recoveredValue322;
                           recoveredValue268 = recoveredValue323;
                           continue looprecoveredValue269;
                        } else {
                           float recoveredValue324 = ((com.spire.presentation.packages.sprvnr)(recoveredValue247)).spr_u2031_;
                           float recoveredValue325 = (recoveredValue249 / 2.0F);
                           float recoveredValue326 = (recoveredValue324 + recoveredValue325);
                           int recoveredValue327 = (recoveredValue267 + 1);
                           float recoveredValue328 = (float)(recoveredValue327);
                           float recoveredValue329 = (recoveredValue328 * recoveredValue256);
                           float recoveredValue330 = (recoveredValue326 - recoveredValue329);
                           double recoveredValue331 = (double)(recoveredValue330);
                           ((com.spire.presentation.Shape)(recoveredValue295)).setLeft((double)(recoveredValue331));
                           int recoveredValue332 = (recoveredValue267 + 1);
                           float recoveredValue333 = (float)(recoveredValue332);
                           float recoveredValue334 = (recoveredValue333 * recoveredValue256);
                           float recoveredValue335 = (recoveredValue334 * 2.0F);
                           ((com.spire.presentation.Shape)(recoveredValue295)).setWidth((float)(recoveredValue335));
                           float recoveredValue336 = ((com.spire.presentation.packages.sprvnr)(recoveredValue247)).spr_u203C_;
                           float recoveredValue337 = (float)(recoveredValue267);
                           float recoveredValue338 = (recoveredValue337 * recoveredValue260);
                           float recoveredValue339 = (recoveredValue336 + recoveredValue338);
                           double recoveredValue340 = (double)(recoveredValue339);
                           ((com.spire.presentation.Shape)(recoveredValue295)).setTop((double)(recoveredValue340));
                           ((com.spire.presentation.Shape)(recoveredValue295)).setHeight((float)(recoveredValue260));
                           int recoveredValue341 = recoveredValue267 + (1);
                           int recoveredValue342 = (int)(recoveredValue341);
                           int recoveredValue343 = (int)(recoveredValue341);
                           recoveredValue267 = recoveredValue342;
                           recoveredValue268 = recoveredValue343;
                           continue looprecoveredValue269;
                        }
                     } else {
                        com.spire.presentation.ShapeNode recoveredValue344 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue295));
                        com.spire.presentation.ShapeNode recoveredValue345 = recoveredValue344;
                        com.spire.presentation.ShapeType recoveredValue346 = ((com.spire.presentation.ShapeNode)(recoveredValue344)).getShapeType();
                        com.spire.presentation.ShapeType recoveredValue347 = com.spire.presentation.ShapeType.NONE;
                        if (((java.lang.Object)(recoveredValue346)) != ((java.lang.Object)(recoveredValue347))) {
                           java.lang.StringBuilder recoveredValue349 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue350 = " ";
                           java.lang.StringBuilder recoveredValue351 = ((java.lang.StringBuilder)(recoveredValue349)).insert((int)(0), (java.lang.String)(recoveredValue350));
                           com.spire.presentation.ShapeType recoveredValue352 = ((com.spire.presentation.ShapeNode)(recoveredValue345)).getShapeType();
                           java.lang.StringBuilder recoveredValue353 = ((java.lang.StringBuilder)(recoveredValue351)).append((java.lang.Object)(recoveredValue352));
                           java.lang.String recoveredValue354 = " ";
                           java.lang.StringBuilder recoveredValue355 = ((java.lang.StringBuilder)(recoveredValue353)).append((java.lang.String)(recoveredValue354));
                           java.lang.String recoveredValue356 = ((java.lang.StringBuilder)(recoveredValue355)).toString();
                           com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue356));
                           java.lang.String recoveredValue357 = "fromB";
                           java.lang.String recoveredValue358 = ((com.spire.presentation.packages.sprvjr)(recoveredValue247)).spr_u2026_;
                           boolean recoveredValue359 = ((java.lang.String)(recoveredValue357)).equals((java.lang.Object)(recoveredValue358));
                           if ((recoveredValue359 ? 1 : 0) == 0) {
                              float recoveredValue360 = ((com.spire.presentation.packages.sprvnr)(recoveredValue247)).spr_u2031_;
                              float recoveredValue361 = (recoveredValue249 / 2.0F);
                              float recoveredValue362 = (recoveredValue360 + recoveredValue361);
                              int recoveredValue363 = ((com.spire.presentation.packages.sprwvn)(recoveredValue244)).size();
                              int recoveredValue364 = (recoveredValue363 - recoveredValue267);
                              float recoveredValue365 = (float)(recoveredValue364);
                              float recoveredValue366 = (recoveredValue365 * recoveredValue256);
                              float recoveredValue367 = (recoveredValue362 - recoveredValue366);
                              double recoveredValue368 = (double)(recoveredValue367);
                              ((com.spire.presentation.Shape)(recoveredValue295)).setLeft((double)(recoveredValue368));
                              int recoveredValue369 = ((com.spire.presentation.packages.sprwvn)(recoveredValue244)).size();
                              int recoveredValue370 = (recoveredValue369 - recoveredValue267);
                              float recoveredValue371 = (float)(recoveredValue370);
                              float recoveredValue372 = (recoveredValue371 * recoveredValue256);
                              float recoveredValue373 = (recoveredValue372 * 2.0F);
                              ((com.spire.presentation.Shape)(recoveredValue295)).setWidth((float)(recoveredValue373));
                              float recoveredValue374 = ((com.spire.presentation.packages.sprvnr)(recoveredValue247)).spr_u203C_;
                              int recoveredValue375 = (recoveredValue267 + 1);
                              float recoveredValue376 = (float)(recoveredValue375);
                              float recoveredValue377 = (recoveredValue376 * recoveredValue260);
                              float recoveredValue378 = (recoveredValue374 + recoveredValue377);
                              double recoveredValue379 = (double)(recoveredValue378);
                              ((com.spire.presentation.Shape)(recoveredValue295)).setTop((double)(recoveredValue379));
                              float recoveredValue380 = -(recoveredValue260);
                              ((com.spire.presentation.Shape)(recoveredValue295)).setHeight((float)(recoveredValue380));
                              int recoveredValue381 = recoveredValue267 + (1);
                              int recoveredValue382 = (int)(recoveredValue381);
                              int recoveredValue383 = (int)(recoveredValue381);
                              recoveredValue267 = recoveredValue382;
                              recoveredValue268 = recoveredValue383;
                              continue looprecoveredValue269;
                           } else {
                              float recoveredValue384 = ((com.spire.presentation.packages.sprvnr)(recoveredValue247)).spr_u2031_;
                              float recoveredValue385 = (recoveredValue249 / 2.0F);
                              float recoveredValue386 = (recoveredValue384 + recoveredValue385);
                              int recoveredValue387 = (recoveredValue267 + 1);
                              float recoveredValue388 = (float)(recoveredValue387);
                              float recoveredValue389 = (recoveredValue388 * recoveredValue256);
                              float recoveredValue390 = (recoveredValue386 - recoveredValue389);
                              double recoveredValue391 = (double)(recoveredValue390);
                              ((com.spire.presentation.Shape)(recoveredValue295)).setLeft((double)(recoveredValue391));
                              int recoveredValue392 = (recoveredValue267 + 1);
                              float recoveredValue393 = (float)(recoveredValue392);
                              float recoveredValue394 = (recoveredValue393 * recoveredValue256);
                              float recoveredValue395 = (recoveredValue394 * 2.0F);
                              ((com.spire.presentation.Shape)(recoveredValue295)).setWidth((float)(recoveredValue395));
                              float recoveredValue396 = ((com.spire.presentation.packages.sprvnr)(recoveredValue247)).spr_u203C_;
                              float recoveredValue397 = (float)(recoveredValue267);
                              float recoveredValue398 = (recoveredValue397 * recoveredValue260);
                              float recoveredValue399 = (recoveredValue396 + recoveredValue398);
                              double recoveredValue400 = (double)(recoveredValue399);
                              ((com.spire.presentation.Shape)(recoveredValue295)).setTop((double)(recoveredValue400));
                              ((com.spire.presentation.Shape)(recoveredValue295)).setHeight((float)(recoveredValue260));
                              int recoveredValue401 = recoveredValue267 + (1);
                              int recoveredValue402 = (int)(recoveredValue401);
                              int recoveredValue403 = (int)(recoveredValue401);
                              recoveredValue267 = recoveredValue402;
                              recoveredValue268 = recoveredValue403;
                              continue looprecoveredValue269;
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue405 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue406 = " ";
                           java.lang.StringBuilder recoveredValue407 = ((java.lang.StringBuilder)(recoveredValue405)).insert((int)(0), (java.lang.String)(recoveredValue406));
                           com.spire.presentation.ShapeType recoveredValue408 = ((com.spire.presentation.ShapeNode)(recoveredValue345)).getShapeType();
                           java.lang.StringBuilder recoveredValue409 = ((java.lang.StringBuilder)(recoveredValue407)).append((java.lang.Object)(recoveredValue408));
                           java.lang.String recoveredValue410 = " ";
                           java.lang.StringBuilder recoveredValue411 = ((java.lang.StringBuilder)(recoveredValue409)).append((java.lang.String)(recoveredValue410));
                           java.lang.String recoveredValue412 = ((java.lang.StringBuilder)(recoveredValue411)).toString();
                           com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue412));
                           java.lang.String recoveredValue413 = "fromB";
                           java.lang.String recoveredValue414 = ((com.spire.presentation.packages.sprvjr)(recoveredValue247)).spr_u2026_;
                           boolean recoveredValue415 = ((java.lang.String)(recoveredValue413)).equals((java.lang.Object)(recoveredValue414));
                           if ((recoveredValue415 ? 1 : 0) == 0) {
                              float recoveredValue416 = ((com.spire.presentation.packages.sprvnr)(recoveredValue247)).spr_u2031_;
                              float recoveredValue417 = (recoveredValue249 / 2.0F);
                              float recoveredValue418 = (recoveredValue416 + recoveredValue417);
                              int recoveredValue419 = ((com.spire.presentation.packages.sprwvn)(recoveredValue244)).size();
                              int recoveredValue420 = (recoveredValue419 - recoveredValue267);
                              float recoveredValue421 = (float)(recoveredValue420);
                              float recoveredValue422 = (recoveredValue421 * recoveredValue256);
                              float recoveredValue423 = (recoveredValue418 - recoveredValue422);
                              double recoveredValue424 = (double)(recoveredValue423);
                              ((com.spire.presentation.Shape)(recoveredValue295)).setLeft((double)(recoveredValue424));
                              int recoveredValue425 = ((com.spire.presentation.packages.sprwvn)(recoveredValue244)).size();
                              int recoveredValue426 = (recoveredValue425 - recoveredValue267);
                              float recoveredValue427 = (float)(recoveredValue426);
                              float recoveredValue428 = (recoveredValue427 * recoveredValue256);
                              float recoveredValue429 = (recoveredValue428 * 2.0F);
                              ((com.spire.presentation.Shape)(recoveredValue295)).setWidth((float)(recoveredValue429));
                              float recoveredValue430 = ((com.spire.presentation.packages.sprvnr)(recoveredValue247)).spr_u203C_;
                              int recoveredValue431 = (recoveredValue267 + 1);
                              float recoveredValue432 = (float)(recoveredValue431);
                              float recoveredValue433 = (recoveredValue432 * recoveredValue260);
                              float recoveredValue434 = (recoveredValue430 + recoveredValue433);
                              double recoveredValue435 = (double)(recoveredValue434);
                              ((com.spire.presentation.Shape)(recoveredValue295)).setTop((double)(recoveredValue435));
                              float recoveredValue436 = -(recoveredValue260);
                              ((com.spire.presentation.Shape)(recoveredValue295)).setHeight((float)(recoveredValue436));
                              int recoveredValue437 = recoveredValue267 + (1);
                              int recoveredValue438 = (int)(recoveredValue437);
                              int recoveredValue439 = (int)(recoveredValue437);
                              recoveredValue267 = recoveredValue438;
                              recoveredValue268 = recoveredValue439;
                              continue looprecoveredValue269;
                           } else {
                              float recoveredValue440 = ((com.spire.presentation.packages.sprvnr)(recoveredValue247)).spr_u2031_;
                              float recoveredValue441 = (recoveredValue249 / 2.0F);
                              float recoveredValue442 = (recoveredValue440 + recoveredValue441);
                              int recoveredValue443 = (recoveredValue267 + 1);
                              float recoveredValue444 = (float)(recoveredValue443);
                              float recoveredValue445 = (recoveredValue444 * recoveredValue256);
                              float recoveredValue446 = (recoveredValue442 - recoveredValue445);
                              double recoveredValue447 = (double)(recoveredValue446);
                              ((com.spire.presentation.Shape)(recoveredValue295)).setLeft((double)(recoveredValue447));
                              int recoveredValue448 = (recoveredValue267 + 1);
                              float recoveredValue449 = (float)(recoveredValue448);
                              float recoveredValue450 = (recoveredValue449 * recoveredValue256);
                              float recoveredValue451 = (recoveredValue450 * 2.0F);
                              ((com.spire.presentation.Shape)(recoveredValue295)).setWidth((float)(recoveredValue451));
                              float recoveredValue452 = ((com.spire.presentation.packages.sprvnr)(recoveredValue247)).spr_u203C_;
                              float recoveredValue453 = (float)(recoveredValue267);
                              float recoveredValue454 = (recoveredValue453 * recoveredValue260);
                              float recoveredValue455 = (recoveredValue452 + recoveredValue454);
                              double recoveredValue456 = (double)(recoveredValue455);
                              ((com.spire.presentation.Shape)(recoveredValue295)).setTop((double)(recoveredValue456));
                              ((com.spire.presentation.Shape)(recoveredValue295)).setHeight((float)(recoveredValue260));
                              int recoveredValue457 = recoveredValue267 + (1);
                              int recoveredValue458 = (int)(recoveredValue457);
                              int recoveredValue459 = (int)(recoveredValue457);
                              recoveredValue267 = recoveredValue458;
                              recoveredValue268 = recoveredValue459;
                              continue looprecoveredValue269;
                           }
                        }
                     }
                  }
               }
            } else {
               java.lang.Object recoveredValue460 = ((java.util.Iterator)(recoveredValue239)).next();
               com.spire.presentation.packages.sprlir recoveredValue461 = (com.spire.presentation.packages.sprlir)((java.lang.Object)(recoveredValue460));
               com.spire.presentation.packages.sprlir recoveredValue462 = recoveredValue461;
               this.spr_u233A__u2541_((com.spire.presentation.packages.sprlir)(recoveredValue462), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg0));
               java.util.Iterator recoveredValue463 = (java.util.Iterator)(recoveredValue239);
               recoveredValue240 = recoveredValue463;
               continue looprecoveredValue241;
            }
         }
      }
   }

   private com.spire.presentation.packages.sprwvn spr_u2589__u2540_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1, boolean arg2, com.spire.presentation.packages.sprwvn arg3) {
      if (arg3 != null) {
         com.spire.presentation.packages.sprvor recoveredValue0 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u201D_;
         java.lang.Iterable recoveredValue1 = (java.lang.Iterable)(recoveredValue0);
         java.util.Iterator recoveredValue2 = ((java.lang.Iterable)(recoveredValue1)).iterator();
         java.util.Iterator recoveredValue3 = recoveredValue2;
         looprecoveredValue4: while (true) {
            boolean recoveredValue5 = ((java.util.Iterator)(recoveredValue3)).hasNext();
            if ((recoveredValue5 ? 1 : 0) == 0) {
               return (com.spire.presentation.packages.sprwvn)(arg3);
            } else {
               java.lang.Object recoveredValue6 = ((java.util.Iterator)(recoveredValue3)).next();
               com.spire.presentation.packages.sprkkr recoveredValue7 = (com.spire.presentation.packages.sprkkr)(recoveredValue6);
               com.spire.presentation.packages.sprkkr recoveredValue8 = recoveredValue7;
               com.spire.presentation.packages.sprvgr recoveredValue9 = ((com.spire.presentation.packages.sprkkr)(recoveredValue7)).spr_u00B6_;
               com.spire.presentation.packages.sprvgr recoveredValue10 = com.spire.presentation.packages.sprvgr.spr_u2031_;
               if (((java.lang.Object)(recoveredValue9)) != ((java.lang.Object)(recoveredValue10))) {
                  continue looprecoveredValue4;
               } else {
                  java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprkkr)(recoveredValue8)).spr_u2026_;
                  java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2019_;
                  boolean recoveredValue13 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue11), (java.lang.String)(recoveredValue12));
                  if ((recoveredValue13 ? 1 : 0) == 0) {
                     continue looprecoveredValue4;
                  } else {
                     java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprkkr)(recoveredValue8)).spr_u2018_;
                     com.spire.presentation.packages.sprjkr recoveredValue15 = com.spire.presentation.packages.sprjkr.spr_u201D_;
                     com.spire.presentation.packages.sprtgr recoveredValue16 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2046_;
                     com.spire.presentation.packages.sprair recoveredValue17 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2581__u253F_((java.lang.String)(recoveredValue14), (com.spire.presentation.packages.sprjkr)(recoveredValue15), (com.spire.presentation.packages.sprtgr)(recoveredValue16));
                     com.spire.presentation.packages.sprair recoveredValue18 = recoveredValue17;
                     int recoveredValue19 = 0;
                     java.util.Iterator recoveredValue20 = ((java.lang.Iterable)(arg3)).iterator();
                     java.util.Iterator recoveredValue21 = recoveredValue20;
                     int recoveredValue22 = (int)(recoveredValue19);
                     looprecoveredValue23: while (true) {
                        boolean recoveredValue24 = ((java.util.Iterator)(recoveredValue21)).hasNext();
                        if ((recoveredValue24 ? 1 : 0) == 0) {
                           if (recoveredValue22 != 0) {
                              if ((arg2 ? 1 : 0) == 0) {
                                 continue looprecoveredValue4;
                              } else {
                                 com.spire.presentation.packages.sprwvn recoveredValue25 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue18), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(arg3));
                                 continue looprecoveredValue4;
                              }
                           } else {
                              int recoveredValue26 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(arg3), (java.lang.Object)(recoveredValue18));
                              if ((arg2 ? 1 : 0) == 0) {
                                 continue looprecoveredValue4;
                              } else {
                                 com.spire.presentation.packages.sprwvn recoveredValue27 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue18), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(arg3));
                                 continue looprecoveredValue4;
                              }
                           }
                        } else {
                           java.lang.Object recoveredValue28 = ((java.util.Iterator)(recoveredValue21)).next();
                           com.spire.presentation.packages.sprair recoveredValue29 = (com.spire.presentation.packages.sprair)(recoveredValue28);
                           if (((java.lang.Object)(recoveredValue29)) != ((java.lang.Object)(recoveredValue18))) {
                              int recoveredValue30 = (int)(recoveredValue22);
                              recoveredValue22 = recoveredValue30;
                              continue looprecoveredValue23;
                           } else {
                              int recoveredValue31 = 1;
                              if (1 != 0) {
                                 if ((arg2 ? 1 : 0) == 0) {
                                    continue looprecoveredValue4;
                                 } else {
                                    com.spire.presentation.packages.sprwvn recoveredValue32 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue18), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(arg3));
                                    continue looprecoveredValue4;
                                 }
                              } else {
                                 int recoveredValue33 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(arg3), (java.lang.Object)(recoveredValue18));
                                 if ((arg2 ? 1 : 0) == 0) {
                                    continue looprecoveredValue4;
                                 } else {
                                    com.spire.presentation.packages.sprwvn recoveredValue34 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue18), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(arg3));
                                    continue looprecoveredValue4;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprwvn recoveredValue36 = new com.spire.presentation.packages.sprwvn();
         com.spire.presentation.packages.sprwvn recoveredValue37 = recoveredValue36;
         com.spire.presentation.packages.sprvor recoveredValue38 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u201D_;
         java.lang.Iterable recoveredValue39 = (java.lang.Iterable)(recoveredValue38);
         java.util.Iterator recoveredValue40 = ((java.lang.Iterable)(recoveredValue39)).iterator();
         java.util.Iterator recoveredValue41 = recoveredValue40;
         looprecoveredValue42: while (true) {
            boolean recoveredValue43 = ((java.util.Iterator)(recoveredValue41)).hasNext();
            if ((recoveredValue43 ? 1 : 0) == 0) {
               return (com.spire.presentation.packages.sprwvn)(recoveredValue37);
            } else {
               java.lang.Object recoveredValue44 = ((java.util.Iterator)(recoveredValue41)).next();
               com.spire.presentation.packages.sprkkr recoveredValue45 = (com.spire.presentation.packages.sprkkr)(recoveredValue44);
               com.spire.presentation.packages.sprkkr recoveredValue46 = recoveredValue45;
               com.spire.presentation.packages.sprvgr recoveredValue47 = ((com.spire.presentation.packages.sprkkr)(recoveredValue45)).spr_u00B6_;
               com.spire.presentation.packages.sprvgr recoveredValue48 = com.spire.presentation.packages.sprvgr.spr_u2031_;
               if (((java.lang.Object)(recoveredValue47)) != ((java.lang.Object)(recoveredValue48))) {
                  continue looprecoveredValue42;
               } else {
                  java.lang.String recoveredValue49 = ((com.spire.presentation.packages.sprkkr)(recoveredValue46)).spr_u2026_;
                  java.lang.String recoveredValue50 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2019_;
                  boolean recoveredValue51 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue49), (java.lang.String)(recoveredValue50));
                  if ((recoveredValue51 ? 1 : 0) == 0) {
                     continue looprecoveredValue42;
                  } else {
                     java.lang.String recoveredValue52 = ((com.spire.presentation.packages.sprkkr)(recoveredValue46)).spr_u2018_;
                     com.spire.presentation.packages.sprjkr recoveredValue53 = com.spire.presentation.packages.sprjkr.spr_u201D_;
                     com.spire.presentation.packages.sprtgr recoveredValue54 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2046_;
                     com.spire.presentation.packages.sprair recoveredValue55 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2581__u253F_((java.lang.String)(recoveredValue52), (com.spire.presentation.packages.sprjkr)(recoveredValue53), (com.spire.presentation.packages.sprtgr)(recoveredValue54));
                     com.spire.presentation.packages.sprair recoveredValue56 = recoveredValue55;
                     int recoveredValue57 = 0;
                     java.util.Iterator recoveredValue58 = ((java.lang.Iterable)(recoveredValue37)).iterator();
                     java.util.Iterator recoveredValue59 = recoveredValue58;
                     int recoveredValue60 = (int)(recoveredValue57);
                     looprecoveredValue61: while (true) {
                        boolean recoveredValue62 = ((java.util.Iterator)(recoveredValue59)).hasNext();
                        if ((recoveredValue62 ? 1 : 0) == 0) {
                           if (recoveredValue60 != 0) {
                              if ((arg2 ? 1 : 0) == 0) {
                                 continue looprecoveredValue42;
                              } else {
                                 com.spire.presentation.packages.sprwvn recoveredValue63 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue56), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(recoveredValue37));
                                 continue looprecoveredValue42;
                              }
                           } else {
                              int recoveredValue64 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue37), (java.lang.Object)(recoveredValue56));
                              if ((arg2 ? 1 : 0) == 0) {
                                 continue looprecoveredValue42;
                              } else {
                                 com.spire.presentation.packages.sprwvn recoveredValue65 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue56), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(recoveredValue37));
                                 continue looprecoveredValue42;
                              }
                           }
                        } else {
                           java.lang.Object recoveredValue66 = ((java.util.Iterator)(recoveredValue59)).next();
                           com.spire.presentation.packages.sprair recoveredValue67 = (com.spire.presentation.packages.sprair)(recoveredValue66);
                           if (((java.lang.Object)(recoveredValue67)) != ((java.lang.Object)(recoveredValue56))) {
                              int recoveredValue68 = (int)(recoveredValue60);
                              recoveredValue60 = recoveredValue68;
                              continue looprecoveredValue61;
                           } else {
                              int recoveredValue69 = 1;
                              if (1 != 0) {
                                 if ((arg2 ? 1 : 0) == 0) {
                                    continue looprecoveredValue42;
                                 } else {
                                    com.spire.presentation.packages.sprwvn recoveredValue70 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue56), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(recoveredValue37));
                                    continue looprecoveredValue42;
                                 }
                              } else {
                                 int recoveredValue71 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue37), (java.lang.Object)(recoveredValue56));
                                 if ((arg2 ? 1 : 0) == 0) {
                                    continue looprecoveredValue42;
                                 } else {
                                    com.spire.presentation.packages.sprwvn recoveredValue72 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue56), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(recoveredValue37));
                                    continue looprecoveredValue42;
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

   private void spr_uFEFF__u2014__u2541_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) {
      this.spr_u2509__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.packages.sprcir recoveredValue0 = ((com.spire.presentation.packages.sprair)(arg1)).spr_uFE3B_;
      java.util.Iterator recoveredValue1 = ((java.lang.Iterable)(recoveredValue0)).iterator();
      java.util.Iterator recoveredValue2 = recoveredValue1;
      java.util.Iterator recoveredValue3 = (java.util.Iterator)(recoveredValue1);
      looprecoveredValue4: while (true) {
         boolean recoveredValue5 = ((java.util.Iterator)(recoveredValue3)).hasNext();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue6 = ((java.util.Iterator)(recoveredValue2)).next();
            com.spire.presentation.packages.sprhlr recoveredValue7 = (com.spire.presentation.packages.sprhlr)((java.lang.Object)(recoveredValue6));
            com.spire.presentation.packages.sprhlr recoveredValue8 = recoveredValue7;
            java.util.Iterator recoveredValue9 = (java.util.Iterator)(recoveredValue2);
            recoveredValue3 = recoveredValue9;
            continue looprecoveredValue4;
         }
      }
   }

   private void spr_u322F__u20E0__u2540_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) {
      com.spire.presentation.packages.sprhkr recoveredValue1 = new com.spire.presentation.packages.sprhkr();
      ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_ = recoveredValue1;
      this.spr_u2509__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.packages.sprvnr recoveredValue2 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
      com.spire.presentation.packages.sprhkr recoveredValue3 = (com.spire.presentation.packages.sprhkr)((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprhkr recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprcir recoveredValue5 = ((com.spire.presentation.packages.sprair)(arg1)).spr_uFE3B_;
      java.util.Iterator recoveredValue6 = ((java.lang.Iterable)(recoveredValue5)).iterator();
      java.util.Iterator recoveredValue7 = recoveredValue6;
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = ((java.util.Iterator)(recoveredValue7)).hasNext();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue10 = ((java.util.Iterator)(recoveredValue7)).next();
            com.spire.presentation.packages.sprhlr recoveredValue11 = (com.spire.presentation.packages.sprhlr)((java.lang.Object)(recoveredValue10));
            com.spire.presentation.packages.sprhlr recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprhir recoveredValue13 = ((com.spire.presentation.packages.sprhlr)(recoveredValue11)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue14 = com.spire.presentation.packages.sprhir.spr_u00A9_;
            if (((java.lang.Object)(recoveredValue13)) != ((java.lang.Object)(recoveredValue14))) {
               com.spire.presentation.packages.sprhir recoveredValue15 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
               com.spire.presentation.packages.sprhir recoveredValue16 = com.spire.presentation.packages.sprhir.spr_u2018_;
               if (((java.lang.Object)(recoveredValue15)) != ((java.lang.Object)(recoveredValue16))) {
                  com.spire.presentation.packages.sprhir recoveredValue17 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
                  com.spire.presentation.packages.sprhir recoveredValue18 = com.spire.presentation.packages.sprhir.spr_u2247_;
                  if (((java.lang.Object)(recoveredValue17)) != ((java.lang.Object)(recoveredValue18))) {
                     continue looprecoveredValue8;
                  } else {
                     java.lang.String recoveredValue19 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
                     ((com.spire.presentation.packages.sprhkr)(recoveredValue4)).spr_uFEFF__u2014_ = recoveredValue19;
                     continue looprecoveredValue8;
                  }
               } else {
                  java.lang.String recoveredValue20 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
                  ((com.spire.presentation.packages.sprhkr)(recoveredValue4)).spr_u00A7_ = recoveredValue20;
                  com.spire.presentation.packages.sprhir recoveredValue21 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
                  com.spire.presentation.packages.sprhir recoveredValue22 = com.spire.presentation.packages.sprhir.spr_u2247_;
                  if (((java.lang.Object)(recoveredValue21)) != ((java.lang.Object)(recoveredValue22))) {
                     continue looprecoveredValue8;
                  } else {
                     java.lang.String recoveredValue23 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
                     ((com.spire.presentation.packages.sprhkr)(recoveredValue4)).spr_uFEFF__u2014_ = recoveredValue23;
                     continue looprecoveredValue8;
                  }
               }
            } else {
               java.lang.String recoveredValue24 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               double recoveredValue25 = com.spire.presentation.packages.sprpkja.spr_u2120__u2530_((java.lang.String)(recoveredValue24));
               float recoveredValue26 = (float)(recoveredValue25);
               ((com.spire.presentation.packages.sprhkr)(recoveredValue4)).spr_u00AC_ = recoveredValue26;
               com.spire.presentation.packages.sprhir recoveredValue27 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
               com.spire.presentation.packages.sprhir recoveredValue28 = com.spire.presentation.packages.sprhir.spr_u2018_;
               if (((java.lang.Object)(recoveredValue27)) != ((java.lang.Object)(recoveredValue28))) {
                  com.spire.presentation.packages.sprhir recoveredValue29 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
                  com.spire.presentation.packages.sprhir recoveredValue30 = com.spire.presentation.packages.sprhir.spr_u2247_;
                  if (((java.lang.Object)(recoveredValue29)) != ((java.lang.Object)(recoveredValue30))) {
                     continue looprecoveredValue8;
                  } else {
                     java.lang.String recoveredValue31 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
                     ((com.spire.presentation.packages.sprhkr)(recoveredValue4)).spr_uFEFF__u2014_ = recoveredValue31;
                     continue looprecoveredValue8;
                  }
               } else {
                  java.lang.String recoveredValue32 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
                  ((com.spire.presentation.packages.sprhkr)(recoveredValue4)).spr_u00A7_ = recoveredValue32;
                  com.spire.presentation.packages.sprhir recoveredValue33 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
                  com.spire.presentation.packages.sprhir recoveredValue34 = com.spire.presentation.packages.sprhir.spr_u2247_;
                  if (((java.lang.Object)(recoveredValue33)) != ((java.lang.Object)(recoveredValue34))) {
                     continue looprecoveredValue8;
                  } else {
                     java.lang.String recoveredValue35 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
                     ((com.spire.presentation.packages.sprhkr)(recoveredValue4)).spr_uFEFF__u2014_ = recoveredValue35;
                     continue looprecoveredValue8;
                  }
               }
            }
         }
      }
   }

   private void spr_u2519__u2541_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) {
      this.spr_u2509__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.packages.sprcir recoveredValue0 = ((com.spire.presentation.packages.sprair)(arg1)).spr_uFE3B_;
      java.util.Iterator recoveredValue1 = ((java.lang.Iterable)(recoveredValue0)).iterator();
      java.util.Iterator recoveredValue2 = recoveredValue1;
      java.util.Iterator recoveredValue3 = (java.util.Iterator)(recoveredValue1);
      looprecoveredValue4: while (true) {
         boolean recoveredValue5 = ((java.util.Iterator)(recoveredValue3)).hasNext();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue6 = ((java.util.Iterator)(recoveredValue2)).next();
            com.spire.presentation.packages.sprhlr recoveredValue7 = (com.spire.presentation.packages.sprhlr)((java.lang.Object)(recoveredValue6));
            com.spire.presentation.packages.sprhlr recoveredValue8 = recoveredValue7;
            java.util.Iterator recoveredValue9 = (java.util.Iterator)(recoveredValue2);
            recoveredValue3 = recoveredValue9;
            continue looprecoveredValue4;
         }
      }
   }

   private void spr_u2476__u2541_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) throws com.spire.presentation.AppException, com.spire.presentation.DocumentEditException {
      this.spr_u21A0__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.packages.spruxq recoveredValue1 = new com.spire.presentation.packages.spruxq();
      com.spire.presentation.packages.spruxq recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprzmr recoveredValue3 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u201D_;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprzmr)(recoveredValue3)).spr_u2013_;
      com.spire.presentation.packages.sprjkr recoveredValue5 = com.spire.presentation.packages.sprjkr.spr_u2031_;
      com.spire.presentation.packages.sprtgr recoveredValue6 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2046_;
      com.spire.presentation.packages.sprair recoveredValue7 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2581__u253F_((java.lang.String)(recoveredValue4), (com.spire.presentation.packages.sprjkr)(recoveredValue5), (com.spire.presentation.packages.sprtgr)(recoveredValue6));
      com.spire.presentation.packages.sprckr recoveredValue8 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u252B__u253F_((com.spire.presentation.packages.sprair)(recoveredValue7));
      com.spire.presentation.packages.sprckr recoveredValue9 = recoveredValue8;
      if (recoveredValue8 == null) {
         java.util.Iterator recoveredValue10 = ((java.lang.Iterable)(recoveredValue2)).iterator();
         java.util.Iterator recoveredValue11 = recoveredValue10;
         java.util.Iterator recoveredValue12 = (java.util.Iterator)(recoveredValue10);
         looprecoveredValue13: while (true) {
            boolean recoveredValue14 = ((java.util.Iterator)(recoveredValue12)).hasNext();
            if ((recoveredValue14 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprwvn recoveredValue15 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
               com.spire.presentation.packages.sprwvn recoveredValue16 = recoveredValue15;
               com.spire.presentation.packages.sprvnr recoveredValue17 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
               com.spire.presentation.packages.sprkmr recoveredValue18 = (com.spire.presentation.packages.sprkmr)((java.lang.Object)(recoveredValue17));
               com.spire.presentation.packages.sprkmr recoveredValue19 = recoveredValue18;
               float recoveredValue20 = 0.0F;
               float recoveredValue21 = 0.0F;
               int recoveredValue22 = 0;
               float recoveredValue23 = (float)(recoveredValue20);
               float recoveredValue24 = (float)(recoveredValue21);
               int recoveredValue25 = (int)(recoveredValue22);
               int recoveredValue26 = (int)(0);
               looprecoveredValue27: while (true) {
                  int recoveredValue28 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).size();
                  if (recoveredValue26 >= recoveredValue28) {
                     int recoveredValue29 = 0;
                     int recoveredValue30 = (int)(recoveredValue29);
                     int recoveredValue31 = (int)(0);
                     looprecoveredValue32: while (true) {
                        int recoveredValue33 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).size();
                        if (recoveredValue31 >= recoveredValue33) {
                           int recoveredValue34 = 0;
                           int recoveredValue35 = (int)(recoveredValue34);
                           int recoveredValue36 = (int)(0);
                           looprecoveredValue37: while (true) {
                              int recoveredValue38 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).size();
                              if (recoveredValue36 >= recoveredValue38) {
                                 this.spr_u2512__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
                                 return;
                              } else {
                                 java.lang.Object recoveredValue39 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).get((int)(recoveredValue35));
                                 com.spire.presentation.packages.sprair recoveredValue40 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue39));
                                 com.spire.presentation.packages.sprair recoveredValue41 = recoveredValue40;
                                 ((com.spire.presentation.packages.sprair)(recoveredValue41)).spr_u00B6_ = arg1;
                                 int recoveredValue42 = recoveredValue35 + (1);
                                 ((com.spire.presentation.packages.sprekr)(this)).spr_u2528__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue41), (boolean)(((0 & 1) != 0)));
                                 int recoveredValue43 = (int)(recoveredValue42);
                                 int recoveredValue44 = (int)(recoveredValue42);
                                 recoveredValue35 = recoveredValue43;
                                 recoveredValue36 = recoveredValue44;
                                 continue looprecoveredValue37;
                              }
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue46 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue47 = "ua)%f\f`\u000epHZ\u0000h\u0018lH*";
                           java.lang.String recoveredValue48 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue47));
                           java.lang.StringBuilder recoveredValue49 = ((java.lang.StringBuilder)(recoveredValue46)).insert((int)(0), (java.lang.String)(recoveredValue48));
                           java.lang.StringBuilder recoveredValue50 = ((java.lang.StringBuilder)(recoveredValue49)).append((int)(recoveredValue30));
                           java.lang.String recoveredValue51 = "E\u0005";
                           java.lang.String recoveredValue52 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue51));
                           java.lang.StringBuilder recoveredValue53 = ((java.lang.StringBuilder)(recoveredValue50)).append((java.lang.String)(recoveredValue52));
                           java.lang.String recoveredValue54 = ((java.lang.StringBuilder)(recoveredValue53)).toString();
                           com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue54));
                           java.lang.Object recoveredValue55 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).get((int)(recoveredValue30));
                           com.spire.presentation.packages.sprair recoveredValue56 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue55));
                           com.spire.presentation.Shape recoveredValue57 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue56));
                           com.spire.presentation.Shape recoveredValue58 = recoveredValue57;
                           com.spire.presentation.packages.sprusca recoveredValue59 = com.spire.presentation.packages.sprekr.spr_u2031_;
                           java.lang.String recoveredValue60 = ((com.spire.presentation.packages.sprkmr)(recoveredValue19)).spr_u2026_;
                           int recoveredValue61 = ((com.spire.presentation.packages.sprusca)(recoveredValue59)).spr_u2327__u2157_((java.lang.String)(recoveredValue60));
                           switch ((int)(recoveredValue61)) {
                              case 6: {
                              com.spire.presentation.packages.sprair recoveredValue62 = (com.spire.presentation.packages.sprair)(arg1);
                              looprecoveredValue63: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprair recoveredValue64 = (com.spire.presentation.packages.sprair)(recoveredValue62);
                                    recoveredValue62 = recoveredValue64;
                                    continue looprecoveredValue63;
                                 } else {
                                    com.spire.presentation.packages.sprvnr recoveredValue65 = ((com.spire.presentation.packages.sprair)(recoveredValue62)).spr_u2046_;
                                    float recoveredValue66 = ((com.spire.presentation.packages.sprvnr)(recoveredValue65)).spr_u201D_;
                                    float recoveredValue67 = (recoveredValue66 / recoveredValue23);
                                    float recoveredValue68 = recoveredValue67;
                                    float recoveredValue69 = ((com.spire.presentation.Shape)(recoveredValue58)).getWidth();
                                    float recoveredValue70 = (recoveredValue67 * recoveredValue69);
                                    ((com.spire.presentation.Shape)(recoveredValue58)).setWidth((float)(recoveredValue70));
                                    float recoveredValue71 = ((com.spire.presentation.Shape)(recoveredValue58)).getLeft();
                                    float recoveredValue72 = (recoveredValue67 * recoveredValue71);
                                    com.spire.presentation.packages.sprvnr recoveredValue73 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                                    float recoveredValue74 = ((com.spire.presentation.packages.sprvnr)(recoveredValue73)).spr_u2031_;
                                    float recoveredValue75 = (recoveredValue72 + recoveredValue74);
                                    double recoveredValue76 = (double)(recoveredValue75);
                                    ((com.spire.presentation.Shape)(recoveredValue58)).setLeft((double)(recoveredValue76));
                                    int recoveredValue77 = recoveredValue30 + (1);
                                    int recoveredValue78 = (int)(recoveredValue77);
                                    int recoveredValue79 = (int)(recoveredValue77);
                                    recoveredValue30 = recoveredValue78;
                                    recoveredValue31 = recoveredValue79;
                                    continue looprecoveredValue32;
                                 }
                              }
                              }
                              case 7: {
                              com.spire.presentation.packages.sprvnr recoveredValue80 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              float recoveredValue81 = ((com.spire.presentation.packages.sprvnr)(recoveredValue80)).spr_u2020_;
                              float recoveredValue82 = (recoveredValue81 / recoveredValue24);
                              float recoveredValue83 = recoveredValue82;
                              float recoveredValue84 = ((com.spire.presentation.Shape)(recoveredValue58)).getHeight();
                              float recoveredValue85 = (recoveredValue82 * recoveredValue84);
                              ((com.spire.presentation.Shape)(recoveredValue58)).setHeight((float)(recoveredValue85));
                              float recoveredValue86 = ((com.spire.presentation.Shape)(recoveredValue58)).getTop();
                              float recoveredValue87 = (recoveredValue82 * recoveredValue86);
                              com.spire.presentation.packages.sprvnr recoveredValue88 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              float recoveredValue89 = ((com.spire.presentation.packages.sprvnr)(recoveredValue88)).spr_u203C_;
                              float recoveredValue90 = (recoveredValue87 + recoveredValue89);
                              double recoveredValue91 = (double)(recoveredValue90);
                              ((com.spire.presentation.Shape)(recoveredValue58)).setTop((double)(recoveredValue91));
                              int recoveredValue92 = recoveredValue30 + (1);
                              int recoveredValue93 = (int)(recoveredValue92);
                              int recoveredValue94 = (int)(recoveredValue92);
                              recoveredValue30 = recoveredValue93;
                              recoveredValue31 = recoveredValue94;
                              continue looprecoveredValue32;
                              }
                              case 8: default: {
                              com.spire.presentation.packages.sprvnr recoveredValue95 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              float recoveredValue96 = ((com.spire.presentation.packages.sprvnr)(recoveredValue95)).spr_u201D_;
                              float recoveredValue97 = (recoveredValue96 / recoveredValue23);
                              float recoveredValue98 = recoveredValue97;
                              float recoveredValue99 = ((com.spire.presentation.Shape)(recoveredValue58)).getWidth();
                              float recoveredValue100 = (recoveredValue97 * recoveredValue99);
                              ((com.spire.presentation.Shape)(recoveredValue58)).setWidth((float)(recoveredValue100));
                              float recoveredValue101 = ((com.spire.presentation.Shape)(recoveredValue58)).getLeft();
                              float recoveredValue102 = (recoveredValue97 * recoveredValue101);
                              com.spire.presentation.packages.sprvnr recoveredValue103 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              float recoveredValue104 = ((com.spire.presentation.packages.sprvnr)(recoveredValue103)).spr_u2031_;
                              float recoveredValue105 = (recoveredValue102 + recoveredValue104);
                              double recoveredValue106 = (double)(recoveredValue105);
                              ((com.spire.presentation.Shape)(recoveredValue58)).setLeft((double)(recoveredValue106));
                              int recoveredValue107 = recoveredValue30 + (1);
                              int recoveredValue108 = (int)(recoveredValue107);
                              int recoveredValue109 = (int)(recoveredValue107);
                              recoveredValue30 = recoveredValue108;
                              recoveredValue31 = recoveredValue109;
                              continue looprecoveredValue32;
                              }
                              case 9: {
                              com.spire.presentation.packages.sprvnr recoveredValue110 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              float recoveredValue111 = ((com.spire.presentation.packages.sprvnr)(recoveredValue110)).spr_u2020_;
                              float recoveredValue112 = (recoveredValue111 / recoveredValue24);
                              float recoveredValue113 = recoveredValue112;
                              float recoveredValue114 = ((com.spire.presentation.Shape)(recoveredValue58)).getHeight();
                              float recoveredValue115 = (recoveredValue112 * recoveredValue114);
                              ((com.spire.presentation.Shape)(recoveredValue58)).setHeight((float)(recoveredValue115));
                              float recoveredValue116 = ((com.spire.presentation.Shape)(recoveredValue58)).getTop();
                              float recoveredValue117 = (recoveredValue112 * recoveredValue116);
                              com.spire.presentation.packages.sprvnr recoveredValue118 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              float recoveredValue119 = ((com.spire.presentation.packages.sprvnr)(recoveredValue118)).spr_u203C_;
                              float recoveredValue120 = (recoveredValue117 + recoveredValue119);
                              double recoveredValue121 = (double)(recoveredValue120);
                              ((com.spire.presentation.Shape)(recoveredValue58)).setTop((double)(recoveredValue121));
                              int recoveredValue122 = recoveredValue30 + (1);
                              int recoveredValue123 = (int)(recoveredValue122);
                              int recoveredValue124 = (int)(recoveredValue122);
                              recoveredValue30 = recoveredValue123;
                              recoveredValue31 = recoveredValue124;
                              continue looprecoveredValue32;
                              }
                           }
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue125 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).get((int)(recoveredValue25));
                     com.spire.presentation.packages.sprair recoveredValue126 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue125));
                     com.spire.presentation.Shape recoveredValue127 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue126));
                     com.spire.presentation.Shape recoveredValue128 = recoveredValue127;
                     java.lang.StringBuilder recoveredValue130 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue131 = "ua)$f\u000bh\u001clHZ\u0000h\u0018lH*";
                     java.lang.String recoveredValue132 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue131));
                     java.lang.StringBuilder recoveredValue133 = ((java.lang.StringBuilder)(recoveredValue130)).insert((int)(0), (java.lang.String)(recoveredValue132));
                     java.lang.StringBuilder recoveredValue134 = ((java.lang.StringBuilder)(recoveredValue133)).append((int)(recoveredValue25));
                     java.lang.String recoveredValue135 = "E\u0005";
                     java.lang.String recoveredValue136 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue135));
                     java.lang.StringBuilder recoveredValue137 = ((java.lang.StringBuilder)(recoveredValue134)).append((java.lang.String)(recoveredValue136));
                     java.lang.String recoveredValue138 = ((java.lang.StringBuilder)(recoveredValue137)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue138));
                     float recoveredValue139 = recoveredValue23;
                     float recoveredValue140 = recoveredValue24;
                     com.spire.presentation.packages.sprusca recoveredValue141 = com.spire.presentation.packages.sprekr.spr_u2031_;
                     java.lang.String recoveredValue142 = ((com.spire.presentation.packages.sprkmr)(recoveredValue19)).spr_u2026_;
                     int recoveredValue143 = ((com.spire.presentation.packages.sprusca)(recoveredValue141)).spr_u2327__u2157_((java.lang.String)(recoveredValue142));
                     switch ((int)(recoveredValue143)) {
                        case 6: {
                        java.lang.String recoveredValue144 = ":`\u000fa\u001c)E$V)$l\u000e}";
                        float recoveredValue145 = (float)(recoveredValue23);
                        float recoveredValue146 = (float)(recoveredValue139);
                        java.lang.String recoveredValue147 = (java.lang.String)(recoveredValue144);
                        looprecoveredValue148: while (true) {
                           if (0 != 0) {
                              float recoveredValue149 = (float)(recoveredValue145);
                              float recoveredValue150 = (float)(recoveredValue146);
                              java.lang.String recoveredValue151 = (java.lang.String)(recoveredValue147);
                              recoveredValue145 = recoveredValue149;
                              recoveredValue146 = recoveredValue150;
                              recoveredValue147 = recoveredValue151;
                              continue looprecoveredValue148;
                           } else {
                              java.lang.String recoveredValue152 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue147));
                              com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue152));
                              float recoveredValue153 = ((com.spire.presentation.Shape)(recoveredValue128)).getWidth();
                              float recoveredValue154 = (recoveredValue145 - recoveredValue153);
                              float recoveredValue155 = recoveredValue154;
                              float recoveredValue156 = recoveredValue154;
                              double recoveredValue157 = (double)(recoveredValue156);
                              ((com.spire.presentation.Shape)(recoveredValue128)).setLeft((double)(recoveredValue157));
                              int recoveredValue158 = recoveredValue25 + (1);
                              double recoveredValue159 = (double)(recoveredValue140);
                              ((com.spire.presentation.Shape)(recoveredValue128)).setTop((double)(recoveredValue159));
                              float recoveredValue160 = (float)(recoveredValue155);
                              float recoveredValue161 = (float)(recoveredValue24);
                              int recoveredValue162 = (int)(recoveredValue158);
                              int recoveredValue163 = (int)(recoveredValue158);
                              recoveredValue23 = recoveredValue160;
                              recoveredValue24 = recoveredValue161;
                              recoveredValue25 = recoveredValue162;
                              recoveredValue26 = recoveredValue163;
                              continue looprecoveredValue27;
                           }
                        }
                        }
                        case 7: {
                        java.lang.String recoveredValue164 = "\u001a\n)\u000b~Hs[~0.";
                        java.lang.String recoveredValue165 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue164));
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue165));
                        float recoveredValue166 = ((com.spire.presentation.Shape)(recoveredValue128)).getHeight();
                        float recoveredValue167 = (recoveredValue24 - recoveredValue166);
                        float recoveredValue168 = recoveredValue167;
                        float recoveredValue169 = recoveredValue167;
                        double recoveredValue170 = (double)(recoveredValue139);
                        ((com.spire.presentation.Shape)(recoveredValue128)).setLeft((double)(recoveredValue170));
                        int recoveredValue171 = recoveredValue25 + (1);
                        double recoveredValue172 = (double)(recoveredValue169);
                        ((com.spire.presentation.Shape)(recoveredValue128)).setTop((double)(recoveredValue172));
                        float recoveredValue173 = (float)(recoveredValue23);
                        float recoveredValue174 = (float)(recoveredValue168);
                        int recoveredValue175 = (int)(recoveredValue171);
                        int recoveredValue176 = (int)(recoveredValue171);
                        recoveredValue23 = recoveredValue173;
                        recoveredValue24 = recoveredValue174;
                        recoveredValue25 = recoveredValue175;
                        recoveredValue26 = recoveredValue176;
                        continue looprecoveredValue27;
                        }
                        case 8: default: {
                        java.lang.String recoveredValue177 = ");\u0003*EsH`E\f\f9\r*";
                        java.lang.String recoveredValue178 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue177));
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue178));
                        float recoveredValue179 = ((com.spire.presentation.Shape)(recoveredValue128)).getWidth();
                        float recoveredValue180 = (recoveredValue23 + recoveredValue179);
                        float recoveredValue181 = recoveredValue180;
                        double recoveredValue182 = (double)(recoveredValue139);
                        ((com.spire.presentation.Shape)(recoveredValue128)).setLeft((double)(recoveredValue182));
                        int recoveredValue183 = recoveredValue25 + (1);
                        double recoveredValue184 = (double)(recoveredValue140);
                        ((com.spire.presentation.Shape)(recoveredValue128)).setTop((double)(recoveredValue184));
                        float recoveredValue185 = (float)(recoveredValue181);
                        float recoveredValue186 = (float)(recoveredValue24);
                        int recoveredValue187 = (int)(recoveredValue183);
                        int recoveredValue188 = (int)(recoveredValue183);
                        recoveredValue23 = recoveredValue185;
                        recoveredValue24 = recoveredValue186;
                        recoveredValue25 = recoveredValue187;
                        recoveredValue26 = recoveredValue188;
                        continue looprecoveredValue27;
                        }
                        case 9: {
                        java.lang.String recoveredValue189 = "\\\u0018)E$V),f\u001fg";
                        java.lang.String recoveredValue190 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue189));
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue190));
                        float recoveredValue191 = ((com.spire.presentation.Shape)(recoveredValue128)).getHeight();
                        float recoveredValue192 = (recoveredValue24 + recoveredValue191);
                        float recoveredValue193 = recoveredValue192;
                        double recoveredValue194 = (double)(recoveredValue139);
                        ((com.spire.presentation.Shape)(recoveredValue128)).setLeft((double)(recoveredValue194));
                        int recoveredValue195 = recoveredValue25 + (1);
                        double recoveredValue196 = (double)(recoveredValue140);
                        ((com.spire.presentation.Shape)(recoveredValue128)).setTop((double)(recoveredValue196));
                        float recoveredValue197 = (float)(recoveredValue23);
                        float recoveredValue198 = (float)(recoveredValue193);
                        int recoveredValue199 = (int)(recoveredValue195);
                        int recoveredValue200 = (int)(recoveredValue195);
                        recoveredValue23 = recoveredValue197;
                        recoveredValue24 = recoveredValue198;
                        recoveredValue25 = recoveredValue199;
                        recoveredValue26 = recoveredValue200;
                        continue looprecoveredValue27;
                        }
                     }
                  }
               }
            } else {
               java.lang.Object recoveredValue201 = ((java.util.Iterator)(recoveredValue11)).next();
               com.spire.presentation.packages.sprlir recoveredValue202 = (com.spire.presentation.packages.sprlir)((java.lang.Object)(recoveredValue201));
               com.spire.presentation.packages.sprlir recoveredValue203 = recoveredValue202;
               this.spr_u233A__u2541_((com.spire.presentation.packages.sprlir)(recoveredValue203), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg0));
               java.util.Iterator recoveredValue204 = (java.util.Iterator)(recoveredValue11);
               recoveredValue12 = recoveredValue204;
               continue looprecoveredValue13;
            }
         }
      } else {
         com.spire.presentation.packages.spruxq recoveredValue205 = ((com.spire.presentation.packages.sprckr)(recoveredValue9)).spr_u00B6_;
         com.spire.presentation.packages.spruxq recoveredValue206 = recoveredValue205;
         java.util.Iterator recoveredValue207 = ((java.lang.Iterable)(recoveredValue206)).iterator();
         java.util.Iterator recoveredValue208 = recoveredValue207;
         java.util.Iterator recoveredValue209 = (java.util.Iterator)(recoveredValue207);
         looprecoveredValue210: while (true) {
            boolean recoveredValue211 = ((java.util.Iterator)(recoveredValue209)).hasNext();
            if ((recoveredValue211 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprwvn recoveredValue212 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
               com.spire.presentation.packages.sprwvn recoveredValue213 = recoveredValue212;
               com.spire.presentation.packages.sprvnr recoveredValue214 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
               com.spire.presentation.packages.sprkmr recoveredValue215 = (com.spire.presentation.packages.sprkmr)((java.lang.Object)(recoveredValue214));
               com.spire.presentation.packages.sprkmr recoveredValue216 = recoveredValue215;
               float recoveredValue217 = 0.0F;
               float recoveredValue218 = 0.0F;
               int recoveredValue219 = 0;
               float recoveredValue220 = (float)(recoveredValue217);
               float recoveredValue221 = (float)(recoveredValue218);
               int recoveredValue222 = (int)(recoveredValue219);
               int recoveredValue223 = (int)(0);
               looprecoveredValue224: while (true) {
                  int recoveredValue225 = ((com.spire.presentation.packages.sprwvn)(recoveredValue213)).size();
                  if (recoveredValue223 >= recoveredValue225) {
                     int recoveredValue226 = 0;
                     int recoveredValue227 = (int)(recoveredValue226);
                     int recoveredValue228 = (int)(0);
                     looprecoveredValue229: while (true) {
                        int recoveredValue230 = ((com.spire.presentation.packages.sprwvn)(recoveredValue213)).size();
                        if (recoveredValue228 >= recoveredValue230) {
                           int recoveredValue231 = 0;
                           int recoveredValue232 = (int)(recoveredValue231);
                           int recoveredValue233 = (int)(0);
                           looprecoveredValue234: while (true) {
                              int recoveredValue235 = ((com.spire.presentation.packages.sprwvn)(recoveredValue213)).size();
                              if (recoveredValue233 >= recoveredValue235) {
                                 this.spr_u2512__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
                                 return;
                              } else {
                                 java.lang.Object recoveredValue236 = ((com.spire.presentation.packages.sprwvn)(recoveredValue213)).get((int)(recoveredValue232));
                                 com.spire.presentation.packages.sprair recoveredValue237 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue236));
                                 com.spire.presentation.packages.sprair recoveredValue238 = recoveredValue237;
                                 ((com.spire.presentation.packages.sprair)(recoveredValue238)).spr_u00B6_ = arg1;
                                 int recoveredValue239 = recoveredValue232 + (1);
                                 ((com.spire.presentation.packages.sprekr)(this)).spr_u2528__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue238), (boolean)(((0 & 1) != 0)));
                                 int recoveredValue240 = (int)(recoveredValue239);
                                 int recoveredValue241 = (int)(recoveredValue239);
                                 recoveredValue232 = recoveredValue240;
                                 recoveredValue233 = recoveredValue241;
                                 continue looprecoveredValue234;
                              }
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue243 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue244 = "ua)%f\f`\u000epHZ\u0000h\u0018lH*";
                           java.lang.String recoveredValue245 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue244));
                           java.lang.StringBuilder recoveredValue246 = ((java.lang.StringBuilder)(recoveredValue243)).insert((int)(0), (java.lang.String)(recoveredValue245));
                           java.lang.StringBuilder recoveredValue247 = ((java.lang.StringBuilder)(recoveredValue246)).append((int)(recoveredValue227));
                           java.lang.String recoveredValue248 = "E\u0005";
                           java.lang.String recoveredValue249 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue248));
                           java.lang.StringBuilder recoveredValue250 = ((java.lang.StringBuilder)(recoveredValue247)).append((java.lang.String)(recoveredValue249));
                           java.lang.String recoveredValue251 = ((java.lang.StringBuilder)(recoveredValue250)).toString();
                           com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue251));
                           java.lang.Object recoveredValue252 = ((com.spire.presentation.packages.sprwvn)(recoveredValue213)).get((int)(recoveredValue227));
                           com.spire.presentation.packages.sprair recoveredValue253 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue252));
                           com.spire.presentation.Shape recoveredValue254 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue253));
                           com.spire.presentation.Shape recoveredValue255 = recoveredValue254;
                           com.spire.presentation.packages.sprusca recoveredValue256 = com.spire.presentation.packages.sprekr.spr_u2031_;
                           java.lang.String recoveredValue257 = ((com.spire.presentation.packages.sprkmr)(recoveredValue216)).spr_u2026_;
                           int recoveredValue258 = ((com.spire.presentation.packages.sprusca)(recoveredValue256)).spr_u2327__u2157_((java.lang.String)(recoveredValue257));
                           switch ((int)(recoveredValue258)) {
                              case 6: {
                              com.spire.presentation.packages.sprair recoveredValue259 = (com.spire.presentation.packages.sprair)(arg1);
                              looprecoveredValue260: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprair recoveredValue261 = (com.spire.presentation.packages.sprair)(recoveredValue259);
                                    recoveredValue259 = recoveredValue261;
                                    continue looprecoveredValue260;
                                 } else {
                                    com.spire.presentation.packages.sprvnr recoveredValue262 = ((com.spire.presentation.packages.sprair)(recoveredValue259)).spr_u2046_;
                                    float recoveredValue263 = ((com.spire.presentation.packages.sprvnr)(recoveredValue262)).spr_u201D_;
                                    float recoveredValue264 = (recoveredValue263 / recoveredValue220);
                                    float recoveredValue265 = recoveredValue264;
                                    float recoveredValue266 = ((com.spire.presentation.Shape)(recoveredValue255)).getWidth();
                                    float recoveredValue267 = (recoveredValue264 * recoveredValue266);
                                    ((com.spire.presentation.Shape)(recoveredValue255)).setWidth((float)(recoveredValue267));
                                    float recoveredValue268 = ((com.spire.presentation.Shape)(recoveredValue255)).getLeft();
                                    float recoveredValue269 = (recoveredValue264 * recoveredValue268);
                                    com.spire.presentation.packages.sprvnr recoveredValue270 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                                    float recoveredValue271 = ((com.spire.presentation.packages.sprvnr)(recoveredValue270)).spr_u2031_;
                                    float recoveredValue272 = (recoveredValue269 + recoveredValue271);
                                    double recoveredValue273 = (double)(recoveredValue272);
                                    ((com.spire.presentation.Shape)(recoveredValue255)).setLeft((double)(recoveredValue273));
                                    int recoveredValue274 = recoveredValue227 + (1);
                                    int recoveredValue275 = (int)(recoveredValue274);
                                    int recoveredValue276 = (int)(recoveredValue274);
                                    recoveredValue227 = recoveredValue275;
                                    recoveredValue228 = recoveredValue276;
                                    continue looprecoveredValue229;
                                 }
                              }
                              }
                              case 7: {
                              com.spire.presentation.packages.sprvnr recoveredValue277 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              float recoveredValue278 = ((com.spire.presentation.packages.sprvnr)(recoveredValue277)).spr_u2020_;
                              float recoveredValue279 = (recoveredValue278 / recoveredValue221);
                              float recoveredValue280 = recoveredValue279;
                              float recoveredValue281 = ((com.spire.presentation.Shape)(recoveredValue255)).getHeight();
                              float recoveredValue282 = (recoveredValue279 * recoveredValue281);
                              ((com.spire.presentation.Shape)(recoveredValue255)).setHeight((float)(recoveredValue282));
                              float recoveredValue283 = ((com.spire.presentation.Shape)(recoveredValue255)).getTop();
                              float recoveredValue284 = (recoveredValue279 * recoveredValue283);
                              com.spire.presentation.packages.sprvnr recoveredValue285 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              float recoveredValue286 = ((com.spire.presentation.packages.sprvnr)(recoveredValue285)).spr_u203C_;
                              float recoveredValue287 = (recoveredValue284 + recoveredValue286);
                              double recoveredValue288 = (double)(recoveredValue287);
                              ((com.spire.presentation.Shape)(recoveredValue255)).setTop((double)(recoveredValue288));
                              int recoveredValue289 = recoveredValue227 + (1);
                              int recoveredValue290 = (int)(recoveredValue289);
                              int recoveredValue291 = (int)(recoveredValue289);
                              recoveredValue227 = recoveredValue290;
                              recoveredValue228 = recoveredValue291;
                              continue looprecoveredValue229;
                              }
                              case 8: default: {
                              com.spire.presentation.packages.sprvnr recoveredValue292 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              float recoveredValue293 = ((com.spire.presentation.packages.sprvnr)(recoveredValue292)).spr_u201D_;
                              float recoveredValue294 = (recoveredValue293 / recoveredValue220);
                              float recoveredValue295 = recoveredValue294;
                              float recoveredValue296 = ((com.spire.presentation.Shape)(recoveredValue255)).getWidth();
                              float recoveredValue297 = (recoveredValue294 * recoveredValue296);
                              ((com.spire.presentation.Shape)(recoveredValue255)).setWidth((float)(recoveredValue297));
                              float recoveredValue298 = ((com.spire.presentation.Shape)(recoveredValue255)).getLeft();
                              float recoveredValue299 = (recoveredValue294 * recoveredValue298);
                              com.spire.presentation.packages.sprvnr recoveredValue300 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              float recoveredValue301 = ((com.spire.presentation.packages.sprvnr)(recoveredValue300)).spr_u2031_;
                              float recoveredValue302 = (recoveredValue299 + recoveredValue301);
                              double recoveredValue303 = (double)(recoveredValue302);
                              ((com.spire.presentation.Shape)(recoveredValue255)).setLeft((double)(recoveredValue303));
                              int recoveredValue304 = recoveredValue227 + (1);
                              int recoveredValue305 = (int)(recoveredValue304);
                              int recoveredValue306 = (int)(recoveredValue304);
                              recoveredValue227 = recoveredValue305;
                              recoveredValue228 = recoveredValue306;
                              continue looprecoveredValue229;
                              }
                              case 9: {
                              com.spire.presentation.packages.sprvnr recoveredValue307 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              float recoveredValue308 = ((com.spire.presentation.packages.sprvnr)(recoveredValue307)).spr_u2020_;
                              float recoveredValue309 = (recoveredValue308 / recoveredValue221);
                              float recoveredValue310 = recoveredValue309;
                              float recoveredValue311 = ((com.spire.presentation.Shape)(recoveredValue255)).getHeight();
                              float recoveredValue312 = (recoveredValue309 * recoveredValue311);
                              ((com.spire.presentation.Shape)(recoveredValue255)).setHeight((float)(recoveredValue312));
                              float recoveredValue313 = ((com.spire.presentation.Shape)(recoveredValue255)).getTop();
                              float recoveredValue314 = (recoveredValue309 * recoveredValue313);
                              com.spire.presentation.packages.sprvnr recoveredValue315 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              float recoveredValue316 = ((com.spire.presentation.packages.sprvnr)(recoveredValue315)).spr_u203C_;
                              float recoveredValue317 = (recoveredValue314 + recoveredValue316);
                              double recoveredValue318 = (double)(recoveredValue317);
                              ((com.spire.presentation.Shape)(recoveredValue255)).setTop((double)(recoveredValue318));
                              int recoveredValue319 = recoveredValue227 + (1);
                              int recoveredValue320 = (int)(recoveredValue319);
                              int recoveredValue321 = (int)(recoveredValue319);
                              recoveredValue227 = recoveredValue320;
                              recoveredValue228 = recoveredValue321;
                              continue looprecoveredValue229;
                              }
                           }
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue322 = ((com.spire.presentation.packages.sprwvn)(recoveredValue213)).get((int)(recoveredValue222));
                     com.spire.presentation.packages.sprair recoveredValue323 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue322));
                     com.spire.presentation.Shape recoveredValue324 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue323));
                     com.spire.presentation.Shape recoveredValue325 = recoveredValue324;
                     java.lang.StringBuilder recoveredValue327 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue328 = "ua)$f\u000bh\u001clHZ\u0000h\u0018lH*";
                     java.lang.String recoveredValue329 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue328));
                     java.lang.StringBuilder recoveredValue330 = ((java.lang.StringBuilder)(recoveredValue327)).insert((int)(0), (java.lang.String)(recoveredValue329));
                     java.lang.StringBuilder recoveredValue331 = ((java.lang.StringBuilder)(recoveredValue330)).append((int)(recoveredValue222));
                     java.lang.String recoveredValue332 = "E\u0005";
                     java.lang.String recoveredValue333 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue332));
                     java.lang.StringBuilder recoveredValue334 = ((java.lang.StringBuilder)(recoveredValue331)).append((java.lang.String)(recoveredValue333));
                     java.lang.String recoveredValue335 = ((java.lang.StringBuilder)(recoveredValue334)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue335));
                     float recoveredValue336 = recoveredValue220;
                     float recoveredValue337 = recoveredValue221;
                     com.spire.presentation.packages.sprusca recoveredValue338 = com.spire.presentation.packages.sprekr.spr_u2031_;
                     java.lang.String recoveredValue339 = ((com.spire.presentation.packages.sprkmr)(recoveredValue216)).spr_u2026_;
                     int recoveredValue340 = ((com.spire.presentation.packages.sprusca)(recoveredValue338)).spr_u2327__u2157_((java.lang.String)(recoveredValue339));
                     switch ((int)(recoveredValue340)) {
                        case 6: {
                        java.lang.String recoveredValue341 = ":`\u000fa\u001c)E$V)$l\u000e}";
                        float recoveredValue342 = (float)(recoveredValue220);
                        float recoveredValue343 = (float)(recoveredValue336);
                        java.lang.String recoveredValue344 = (java.lang.String)(recoveredValue341);
                        looprecoveredValue345: while (true) {
                           if (0 != 0) {
                              float recoveredValue346 = (float)(recoveredValue342);
                              float recoveredValue347 = (float)(recoveredValue343);
                              java.lang.String recoveredValue348 = (java.lang.String)(recoveredValue344);
                              recoveredValue342 = recoveredValue346;
                              recoveredValue343 = recoveredValue347;
                              recoveredValue344 = recoveredValue348;
                              continue looprecoveredValue345;
                           } else {
                              java.lang.String recoveredValue349 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue344));
                              com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue349));
                              float recoveredValue350 = ((com.spire.presentation.Shape)(recoveredValue325)).getWidth();
                              float recoveredValue351 = (recoveredValue342 - recoveredValue350);
                              float recoveredValue352 = recoveredValue351;
                              float recoveredValue353 = recoveredValue351;
                              double recoveredValue354 = (double)(recoveredValue353);
                              ((com.spire.presentation.Shape)(recoveredValue325)).setLeft((double)(recoveredValue354));
                              int recoveredValue355 = recoveredValue222 + (1);
                              double recoveredValue356 = (double)(recoveredValue337);
                              ((com.spire.presentation.Shape)(recoveredValue325)).setTop((double)(recoveredValue356));
                              float recoveredValue357 = (float)(recoveredValue352);
                              float recoveredValue358 = (float)(recoveredValue221);
                              int recoveredValue359 = (int)(recoveredValue355);
                              int recoveredValue360 = (int)(recoveredValue355);
                              recoveredValue220 = recoveredValue357;
                              recoveredValue221 = recoveredValue358;
                              recoveredValue222 = recoveredValue359;
                              recoveredValue223 = recoveredValue360;
                              continue looprecoveredValue224;
                           }
                        }
                        }
                        case 7: {
                        java.lang.String recoveredValue361 = "\u001a\n)\u000b~Hs[~0.";
                        java.lang.String recoveredValue362 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue361));
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue362));
                        float recoveredValue363 = ((com.spire.presentation.Shape)(recoveredValue325)).getHeight();
                        float recoveredValue364 = (recoveredValue221 - recoveredValue363);
                        float recoveredValue365 = recoveredValue364;
                        float recoveredValue366 = recoveredValue364;
                        double recoveredValue367 = (double)(recoveredValue336);
                        ((com.spire.presentation.Shape)(recoveredValue325)).setLeft((double)(recoveredValue367));
                        int recoveredValue368 = recoveredValue222 + (1);
                        double recoveredValue369 = (double)(recoveredValue366);
                        ((com.spire.presentation.Shape)(recoveredValue325)).setTop((double)(recoveredValue369));
                        float recoveredValue370 = (float)(recoveredValue220);
                        float recoveredValue371 = (float)(recoveredValue365);
                        int recoveredValue372 = (int)(recoveredValue368);
                        int recoveredValue373 = (int)(recoveredValue368);
                        recoveredValue220 = recoveredValue370;
                        recoveredValue221 = recoveredValue371;
                        recoveredValue222 = recoveredValue372;
                        recoveredValue223 = recoveredValue373;
                        continue looprecoveredValue224;
                        }
                        case 8: default: {
                        java.lang.String recoveredValue374 = ");\u0003*EsH`E\f\f9\r*";
                        java.lang.String recoveredValue375 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue374));
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue375));
                        float recoveredValue376 = ((com.spire.presentation.Shape)(recoveredValue325)).getWidth();
                        float recoveredValue377 = (recoveredValue220 + recoveredValue376);
                        float recoveredValue378 = recoveredValue377;
                        double recoveredValue379 = (double)(recoveredValue336);
                        ((com.spire.presentation.Shape)(recoveredValue325)).setLeft((double)(recoveredValue379));
                        int recoveredValue380 = recoveredValue222 + (1);
                        double recoveredValue381 = (double)(recoveredValue337);
                        ((com.spire.presentation.Shape)(recoveredValue325)).setTop((double)(recoveredValue381));
                        float recoveredValue382 = (float)(recoveredValue378);
                        float recoveredValue383 = (float)(recoveredValue221);
                        int recoveredValue384 = (int)(recoveredValue380);
                        int recoveredValue385 = (int)(recoveredValue380);
                        recoveredValue220 = recoveredValue382;
                        recoveredValue221 = recoveredValue383;
                        recoveredValue222 = recoveredValue384;
                        recoveredValue223 = recoveredValue385;
                        continue looprecoveredValue224;
                        }
                        case 9: {
                        java.lang.String recoveredValue386 = "\\\u0018)E$V),f\u001fg";
                        java.lang.String recoveredValue387 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue386));
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue387));
                        float recoveredValue388 = ((com.spire.presentation.Shape)(recoveredValue325)).getHeight();
                        float recoveredValue389 = (recoveredValue221 + recoveredValue388);
                        float recoveredValue390 = recoveredValue389;
                        double recoveredValue391 = (double)(recoveredValue336);
                        ((com.spire.presentation.Shape)(recoveredValue325)).setLeft((double)(recoveredValue391));
                        int recoveredValue392 = recoveredValue222 + (1);
                        double recoveredValue393 = (double)(recoveredValue337);
                        ((com.spire.presentation.Shape)(recoveredValue325)).setTop((double)(recoveredValue393));
                        float recoveredValue394 = (float)(recoveredValue220);
                        float recoveredValue395 = (float)(recoveredValue390);
                        int recoveredValue396 = (int)(recoveredValue392);
                        int recoveredValue397 = (int)(recoveredValue392);
                        recoveredValue220 = recoveredValue394;
                        recoveredValue221 = recoveredValue395;
                        recoveredValue222 = recoveredValue396;
                        recoveredValue223 = recoveredValue397;
                        continue looprecoveredValue224;
                        }
                     }
                  }
               }
            } else {
               java.lang.Object recoveredValue398 = ((java.util.Iterator)(recoveredValue208)).next();
               com.spire.presentation.packages.sprlir recoveredValue399 = (com.spire.presentation.packages.sprlir)((java.lang.Object)(recoveredValue398));
               com.spire.presentation.packages.sprlir recoveredValue400 = recoveredValue399;
               this.spr_u233A__u2541_((com.spire.presentation.packages.sprlir)(recoveredValue400), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg0));
               java.util.Iterator recoveredValue401 = (java.util.Iterator)(recoveredValue208);
               recoveredValue209 = recoveredValue401;
               continue looprecoveredValue210;
            }
         }
      }
   }

   private void spr_u2520__u2540_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) {
      com.spire.presentation.packages.sprvjr recoveredValue1 = new com.spire.presentation.packages.sprvjr();
      ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_ = recoveredValue1;
      this.spr_u2509__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.packages.sprvnr recoveredValue2 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
      com.spire.presentation.packages.sprvjr recoveredValue3 = (com.spire.presentation.packages.sprvjr)((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprvjr recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprcir recoveredValue5 = ((com.spire.presentation.packages.sprair)(arg1)).spr_uFE3B_;
      java.util.Iterator recoveredValue6 = ((java.lang.Iterable)(recoveredValue5)).iterator();
      java.util.Iterator recoveredValue7 = recoveredValue6;
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = ((java.util.Iterator)(recoveredValue7)).hasNext();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue10 = ((java.util.Iterator)(recoveredValue7)).next();
            com.spire.presentation.packages.sprhlr recoveredValue11 = (com.spire.presentation.packages.sprhlr)((java.lang.Object)(recoveredValue10));
            com.spire.presentation.packages.sprhlr recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprhir recoveredValue13 = ((com.spire.presentation.packages.sprhlr)(recoveredValue11)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue14 = com.spire.presentation.packages.sprhir.spr_u2020_;
            if (((java.lang.Object)(recoveredValue13)) != ((java.lang.Object)(recoveredValue14))) {
               continue looprecoveredValue8;
            } else {
               java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               ((com.spire.presentation.packages.sprvjr)(recoveredValue4)).spr_u2026_ = recoveredValue15;
               continue looprecoveredValue8;
            }
         }
      }
   }

   private void spr_u233A__u2541_(com.spire.presentation.packages.sprlir arg0, com.spire.presentation.packages.sprair arg1, com.spire.presentation.packages.sprwgr arg2) {
      com.spire.presentation.packages.sprtmr recoveredValue0 = ((com.spire.presentation.packages.sprlir)(arg0)).spr_u2019_;
      com.spire.presentation.packages.sprwvn recoveredValue1 = this.spr_u00AE__u2541_((com.spire.presentation.packages.sprtmr)(recoveredValue0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2));
      java.util.Iterator recoveredValue2 = ((java.lang.Iterable)(recoveredValue1)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      looprecoveredValue4: while (true) {
         java.util.Iterator recoveredValue5 = (java.util.Iterator)(recoveredValue3);
         looprecoveredValue6: while (true) {
            boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue5)).hasNext();
            if ((recoveredValue7 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue8 = ((java.util.Iterator)(recoveredValue3)).next();
               com.spire.presentation.packages.sprair recoveredValue9 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue8));
               com.spire.presentation.packages.sprair recoveredValue10 = recoveredValue9;
               com.spire.presentation.packages.sprjkr recoveredValue11 = ((com.spire.presentation.packages.sprlir)(arg0)).spr_u2046_;
               boolean recoveredValue12 = this.spr_u00AC__u2541_((com.spire.presentation.packages.sprjkr)(recoveredValue11), (com.spire.presentation.packages.sprair)(recoveredValue10), (com.spire.presentation.packages.sprwgr)(arg2));
               if ((recoveredValue12 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue13 = "";
                  java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprlir)(arg0)).spr_u2031_;
                  boolean recoveredValue15 = ((java.lang.String)(recoveredValue13)).equals((java.lang.Object)(recoveredValue14));
                  if ((recoveredValue15 ? 1 : 0) != 0) {
                     com.spire.presentation.Shape recoveredValue16 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg2), (com.spire.presentation.packages.sprair)(recoveredValue10));
                     com.spire.presentation.Shape recoveredValue17 = recoveredValue16;
                     int[] recoveredValue18 = com.spire.presentation.packages.spruhr.spr_u2031_;
                     com.spire.presentation.packages.sprrjr recoveredValue19 = ((com.spire.presentation.packages.sprlir)(arg0)).spr_u201D_;
                     int recoveredValue20 = ((com.spire.presentation.packages.sprrjr)(recoveredValue19)).ordinal();
                     int recoveredValue21 = recoveredValue18[recoveredValue20];
                     switch (recoveredValue21) {
                        case 1: {
                        com.spire.presentation.Shape recoveredValue22 = (com.spire.presentation.Shape)(recoveredValue17);
                        looprecoveredValue23: while (true) {
                           if (0 != 0) {
                              com.spire.presentation.Shape recoveredValue24 = (com.spire.presentation.Shape)(recoveredValue22);
                              recoveredValue22 = recoveredValue24;
                              continue looprecoveredValue23;
                           } else {
                              float recoveredValue25 = ((com.spire.presentation.Shape)(recoveredValue17)).getWidth();
                              float recoveredValue26 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue17), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue25));
                              ((com.spire.presentation.Shape)(recoveredValue22)).setWidth((float)(recoveredValue26));
                              java.util.Iterator recoveredValue27 = (java.util.Iterator)(recoveredValue3);
                              recoveredValue5 = recoveredValue27;
                              continue looprecoveredValue6;
                           }
                        }
                        }
                        case 2: {
                        float recoveredValue28 = ((com.spire.presentation.Shape)(recoveredValue17)).getHeight();
                        float recoveredValue29 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue17), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue28));
                        ((com.spire.presentation.Shape)(recoveredValue17)).setHeight((float)(recoveredValue29));
                        java.util.Iterator recoveredValue30 = (java.util.Iterator)(recoveredValue3);
                        recoveredValue5 = recoveredValue30;
                        continue looprecoveredValue6;
                        }
                        case 3: {
                        java.lang.Class recoveredValue31 = com.spire.presentation.packages.spremr.class;
                        java.lang.Object recoveredValue32 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue17), (java.lang.Class)(recoveredValue31));
                        com.spire.presentation.packages.spremr recoveredValue33 = (com.spire.presentation.packages.spremr)((java.lang.Object)(recoveredValue32));
                        java.lang.Class recoveredValue34 = com.spire.presentation.packages.spremr.class;
                        java.lang.Object recoveredValue35 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue17), (java.lang.Class)(recoveredValue34));
                        com.spire.presentation.packages.spremr recoveredValue36 = (com.spire.presentation.packages.spremr)((java.lang.Object)(recoveredValue35));
                        float recoveredValue37 = ((com.spire.presentation.packages.spremr)(recoveredValue36)).spr_u2026_;
                        float recoveredValue38 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue17), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue37));
                        ((com.spire.presentation.packages.spremr)(recoveredValue33)).spr_u2026_ = recoveredValue38;
                        continue looprecoveredValue4;
                        }
                        case 4: {
                        java.lang.Class recoveredValue39 = com.spire.presentation.packages.spremr.class;
                        java.lang.Object recoveredValue40 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue17), (java.lang.Class)(recoveredValue39));
                        com.spire.presentation.packages.spremr recoveredValue41 = (com.spire.presentation.packages.spremr)((java.lang.Object)(recoveredValue40));
                        java.lang.Class recoveredValue42 = com.spire.presentation.packages.spremr.class;
                        java.lang.Object recoveredValue43 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue17), (java.lang.Class)(recoveredValue42));
                        com.spire.presentation.packages.spremr recoveredValue44 = (com.spire.presentation.packages.spremr)((java.lang.Object)(recoveredValue43));
                        float recoveredValue45 = ((com.spire.presentation.packages.spremr)(recoveredValue44)).spr_u203B_;
                        float recoveredValue46 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue17), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue45));
                        ((com.spire.presentation.packages.spremr)(recoveredValue41)).spr_u203B_ = recoveredValue46;
                        continue looprecoveredValue4;
                        }
                        case 5: {
                        continue looprecoveredValue4;
                        }
                        case 6: {
                        continue looprecoveredValue4;
                        }
                        case 7: {
                        continue looprecoveredValue4;
                        }
                        case 8: {
                        continue looprecoveredValue4;
                        }
                        case 9: {
                        float recoveredValue47 = ((com.spire.presentation.Shape)(recoveredValue17)).getTop();
                        float recoveredValue48 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue17), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue47));
                        double recoveredValue49 = (double)(recoveredValue48);
                        ((com.spire.presentation.Shape)(recoveredValue17)).setTop((double)(recoveredValue49));
                        continue looprecoveredValue4;
                        }
                        case 10: {
                        float recoveredValue50 = ((com.spire.presentation.Shape)(recoveredValue17)).getLeft();
                        float recoveredValue51 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue17), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue50));
                        double recoveredValue52 = (double)(recoveredValue51);
                        ((com.spire.presentation.Shape)(recoveredValue17)).setLeft((double)(recoveredValue52));
                        java.util.Iterator recoveredValue53 = (java.util.Iterator)(recoveredValue3);
                        recoveredValue5 = recoveredValue53;
                        continue looprecoveredValue6;
                        }
                        case 11: {
                        continue looprecoveredValue4;
                        }
                        case 12: {
                        com.spire.presentation.packages.sprvnr recoveredValue54 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        boolean recoveredValue55 = ((java.lang.Object)(recoveredValue54) instanceof com.spire.presentation.packages.sprsrr);
                        if ((recoveredValue55 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprvnr recoveredValue56 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                           boolean recoveredValue57 = ((java.lang.Object)(recoveredValue56) instanceof com.spire.presentation.packages.sprwlr);
                           if ((recoveredValue57 ? 1 : 0) == 0) {
                              continue looprecoveredValue4;
                           } else {
                              com.spire.presentation.packages.sprvnr recoveredValue58 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              java.lang.Class recoveredValue59 = com.spire.presentation.packages.sprwlr.class;
                              java.lang.Object recoveredValue60 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue58), (java.lang.Class)(recoveredValue59));
                              com.spire.presentation.packages.sprwlr recoveredValue61 = (com.spire.presentation.packages.sprwlr)((java.lang.Object)(recoveredValue60));
                              com.spire.presentation.packages.sprwlr recoveredValue62 = recoveredValue61;
                              float recoveredValue63 = ((com.spire.presentation.packages.sprwlr)(recoveredValue62)).spr_u00A9_;
                              float recoveredValue64 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue17), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue63));
                              ((com.spire.presentation.packages.sprwlr)(recoveredValue61)).spr_u00A9_ = recoveredValue64;
                              continue looprecoveredValue4;
                           }
                        } else {
                           com.spire.presentation.packages.sprvnr recoveredValue65 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                           java.lang.Class recoveredValue66 = com.spire.presentation.packages.sprsrr.class;
                           java.lang.Object recoveredValue67 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue65), (java.lang.Class)(recoveredValue66));
                           com.spire.presentation.packages.sprsrr recoveredValue68 = (com.spire.presentation.packages.sprsrr)((java.lang.Object)(recoveredValue67));
                           com.spire.presentation.packages.sprsrr recoveredValue69 = recoveredValue68;
                           float recoveredValue70 = ((com.spire.presentation.packages.sprsrr)(recoveredValue69)).spr_u2022_;
                           float recoveredValue71 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue17), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue70));
                           ((com.spire.presentation.packages.sprsrr)(recoveredValue68)).spr_u2022_ = recoveredValue71;
                           com.spire.presentation.packages.sprvnr recoveredValue72 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                           boolean recoveredValue73 = ((java.lang.Object)(recoveredValue72) instanceof com.spire.presentation.packages.sprwlr);
                           if ((recoveredValue73 ? 1 : 0) == 0) {
                              continue looprecoveredValue4;
                           } else {
                              com.spire.presentation.packages.sprvnr recoveredValue74 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              java.lang.Class recoveredValue75 = com.spire.presentation.packages.sprwlr.class;
                              java.lang.Object recoveredValue76 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue74), (java.lang.Class)(recoveredValue75));
                              com.spire.presentation.packages.sprwlr recoveredValue77 = (com.spire.presentation.packages.sprwlr)((java.lang.Object)(recoveredValue76));
                              com.spire.presentation.packages.sprwlr recoveredValue78 = recoveredValue77;
                              float recoveredValue79 = ((com.spire.presentation.packages.sprwlr)(recoveredValue78)).spr_u00A9_;
                              float recoveredValue80 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue17), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue79));
                              ((com.spire.presentation.packages.sprwlr)(recoveredValue77)).spr_u00A9_ = recoveredValue80;
                              continue looprecoveredValue4;
                           }
                        }
                        }
                        case 13: {
                        com.spire.presentation.packages.sprvnr recoveredValue81 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        boolean recoveredValue82 = ((java.lang.Object)(recoveredValue81) instanceof com.spire.presentation.packages.sprwlr);
                        if ((recoveredValue82 ? 1 : 0) == 0) {
                           continue looprecoveredValue4;
                        } else {
                           com.spire.presentation.packages.sprvnr recoveredValue83 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                           java.lang.Class recoveredValue84 = com.spire.presentation.packages.sprwlr.class;
                           java.lang.Object recoveredValue85 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue83), (java.lang.Class)(recoveredValue84));
                           com.spire.presentation.packages.sprwlr recoveredValue86 = (com.spire.presentation.packages.sprwlr)((java.lang.Object)(recoveredValue85));
                           com.spire.presentation.packages.sprwlr recoveredValue87 = recoveredValue86;
                           float recoveredValue88 = ((com.spire.presentation.packages.sprwlr)(recoveredValue87)).spr_u2022_;
                           float recoveredValue89 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue17), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue88));
                           ((com.spire.presentation.packages.sprwlr)(recoveredValue86)).spr_u2022_ = recoveredValue89;
                           continue looprecoveredValue4;
                        }
                        }
                        case 14: {
                        com.spire.presentation.packages.sprvnr recoveredValue90 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        boolean recoveredValue91 = ((java.lang.Object)(recoveredValue90) instanceof com.spire.presentation.packages.sprwlr);
                        if ((recoveredValue91 ? 1 : 0) == 0) {
                           continue looprecoveredValue4;
                        } else {
                           com.spire.presentation.packages.sprvnr recoveredValue92 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                           java.lang.Class recoveredValue93 = com.spire.presentation.packages.sprwlr.class;
                           java.lang.Object recoveredValue94 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue92), (java.lang.Class)(recoveredValue93));
                           com.spire.presentation.packages.sprwlr recoveredValue95 = (com.spire.presentation.packages.sprwlr)((java.lang.Object)(recoveredValue94));
                           com.spire.presentation.packages.sprwlr recoveredValue96 = recoveredValue95;
                           float recoveredValue97 = ((com.spire.presentation.packages.sprwlr)(recoveredValue96)).spr_u2026_;
                           float recoveredValue98 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue17), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue97));
                           ((com.spire.presentation.packages.sprwlr)(recoveredValue95)).spr_u2026_ = recoveredValue98;
                           continue looprecoveredValue4;
                        }
                        }
                        case 15: {
                        com.spire.presentation.packages.sprvnr recoveredValue99 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        boolean recoveredValue100 = ((java.lang.Object)(recoveredValue99) instanceof com.spire.presentation.packages.sprsrr);
                        if ((recoveredValue100 ? 1 : 0) == 0) {
                           continue looprecoveredValue4;
                        } else {
                           com.spire.presentation.packages.sprvnr recoveredValue101 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                           java.lang.Class recoveredValue102 = com.spire.presentation.packages.sprsrr.class;
                           java.lang.Object recoveredValue103 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue101), (java.lang.Class)(recoveredValue102));
                           com.spire.presentation.packages.sprsrr recoveredValue104 = (com.spire.presentation.packages.sprsrr)((java.lang.Object)(recoveredValue103));
                           com.spire.presentation.packages.sprsrr recoveredValue105 = recoveredValue104;
                           float recoveredValue106 = ((com.spire.presentation.packages.sprsrr)(recoveredValue105)).spr_u2018_;
                           float recoveredValue107 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue17), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue106));
                           ((com.spire.presentation.packages.sprsrr)(recoveredValue104)).spr_u2018_ = recoveredValue107;
                           continue looprecoveredValue4;
                        }
                        }
                        case 16: {
                        com.spire.presentation.packages.sprvnr recoveredValue108 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        boolean recoveredValue109 = ((java.lang.Object)(recoveredValue108) instanceof com.spire.presentation.packages.sprsrr);
                        if ((recoveredValue109 ? 1 : 0) == 0) {
                           continue looprecoveredValue4;
                        } else {
                           com.spire.presentation.packages.sprvnr recoveredValue110 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                           java.lang.Class recoveredValue111 = com.spire.presentation.packages.sprsrr.class;
                           java.lang.Object recoveredValue112 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue110), (java.lang.Class)(recoveredValue111));
                           com.spire.presentation.packages.sprsrr recoveredValue113 = (com.spire.presentation.packages.sprsrr)((java.lang.Object)(recoveredValue112));
                           com.spire.presentation.packages.sprsrr recoveredValue114 = recoveredValue113;
                           float recoveredValue115 = ((com.spire.presentation.packages.sprsrr)(recoveredValue114)).spr_u2046_;
                           float recoveredValue116 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue17), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue115));
                           ((com.spire.presentation.packages.sprsrr)(recoveredValue113)).spr_u2046_ = recoveredValue116;
                           continue looprecoveredValue4;
                        }
                        }
                        case 17: {
                        com.spire.presentation.packages.sprvnr recoveredValue117 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                        boolean recoveredValue118 = ((java.lang.Object)(recoveredValue117) instanceof com.spire.presentation.packages.sprsrr);
                        if ((recoveredValue118 ? 1 : 0) == 0) {
                           continue looprecoveredValue4;
                        } else {
                           com.spire.presentation.packages.sprvnr recoveredValue119 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                           java.lang.Class recoveredValue120 = com.spire.presentation.packages.sprlnr.class;
                           java.lang.Object recoveredValue121 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue119), (java.lang.Class)(recoveredValue120));
                           com.spire.presentation.packages.sprlnr recoveredValue122 = (com.spire.presentation.packages.sprlnr)((java.lang.Object)(recoveredValue121));
                           com.spire.presentation.packages.sprlnr recoveredValue123 = recoveredValue122;
                           float recoveredValue124 = ((com.spire.presentation.packages.sprlnr)(recoveredValue123)).spr_u2122_;
                           float recoveredValue125 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue17), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue124));
                           ((com.spire.presentation.packages.sprlnr)(recoveredValue122)).spr_u2122_ = recoveredValue125;
                           continue looprecoveredValue4;
                        }
                        }
                        default: {
                        continue looprecoveredValue4;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue126 = ((com.spire.presentation.packages.sprlir)(arg0)).spr_u2031_;
                     com.spire.presentation.packages.sprzmr recoveredValue127 = ((com.spire.presentation.packages.sprair)(recoveredValue10)).spr_u201D_;
                     java.lang.String recoveredValue128 = ((com.spire.presentation.packages.sprzmr)(recoveredValue127)).spr_u00AE_;
                     boolean recoveredValue129 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue126), (java.lang.String)(recoveredValue128));
                     if ((recoveredValue129 ? 1 : 0) != 0) {
                        com.spire.presentation.Shape recoveredValue130 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg2), (com.spire.presentation.packages.sprair)(recoveredValue10));
                        com.spire.presentation.Shape recoveredValue131 = recoveredValue130;
                        int[] recoveredValue132 = com.spire.presentation.packages.spruhr.spr_u2031_;
                        com.spire.presentation.packages.sprrjr recoveredValue133 = ((com.spire.presentation.packages.sprlir)(arg0)).spr_u201D_;
                        int recoveredValue134 = ((com.spire.presentation.packages.sprrjr)(recoveredValue133)).ordinal();
                        int recoveredValue135 = recoveredValue132[recoveredValue134];
                        switch (recoveredValue135) {
                           case 1: {
                           com.spire.presentation.Shape recoveredValue136 = (com.spire.presentation.Shape)(recoveredValue131);
                           looprecoveredValue137: while (true) {
                              if (0 != 0) {
                                 com.spire.presentation.Shape recoveredValue138 = (com.spire.presentation.Shape)(recoveredValue136);
                                 recoveredValue136 = recoveredValue138;
                                 continue looprecoveredValue137;
                              } else {
                                 float recoveredValue139 = ((com.spire.presentation.Shape)(recoveredValue131)).getWidth();
                                 float recoveredValue140 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue131), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue139));
                                 ((com.spire.presentation.Shape)(recoveredValue136)).setWidth((float)(recoveredValue140));
                                 java.util.Iterator recoveredValue141 = (java.util.Iterator)(recoveredValue3);
                                 recoveredValue5 = recoveredValue141;
                                 continue looprecoveredValue6;
                              }
                           }
                           }
                           case 2: {
                           float recoveredValue142 = ((com.spire.presentation.Shape)(recoveredValue131)).getHeight();
                           float recoveredValue143 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue131), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue142));
                           ((com.spire.presentation.Shape)(recoveredValue131)).setHeight((float)(recoveredValue143));
                           java.util.Iterator recoveredValue144 = (java.util.Iterator)(recoveredValue3);
                           recoveredValue5 = recoveredValue144;
                           continue looprecoveredValue6;
                           }
                           case 3: {
                           java.lang.Class recoveredValue145 = com.spire.presentation.packages.spremr.class;
                           java.lang.Object recoveredValue146 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue131), (java.lang.Class)(recoveredValue145));
                           com.spire.presentation.packages.spremr recoveredValue147 = (com.spire.presentation.packages.spremr)((java.lang.Object)(recoveredValue146));
                           java.lang.Class recoveredValue148 = com.spire.presentation.packages.spremr.class;
                           java.lang.Object recoveredValue149 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue131), (java.lang.Class)(recoveredValue148));
                           com.spire.presentation.packages.spremr recoveredValue150 = (com.spire.presentation.packages.spremr)((java.lang.Object)(recoveredValue149));
                           float recoveredValue151 = ((com.spire.presentation.packages.spremr)(recoveredValue150)).spr_u2026_;
                           float recoveredValue152 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue131), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue151));
                           ((com.spire.presentation.packages.spremr)(recoveredValue147)).spr_u2026_ = recoveredValue152;
                           continue looprecoveredValue4;
                           }
                           case 4: {
                           java.lang.Class recoveredValue153 = com.spire.presentation.packages.spremr.class;
                           java.lang.Object recoveredValue154 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue131), (java.lang.Class)(recoveredValue153));
                           com.spire.presentation.packages.spremr recoveredValue155 = (com.spire.presentation.packages.spremr)((java.lang.Object)(recoveredValue154));
                           java.lang.Class recoveredValue156 = com.spire.presentation.packages.spremr.class;
                           java.lang.Object recoveredValue157 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue131), (java.lang.Class)(recoveredValue156));
                           com.spire.presentation.packages.spremr recoveredValue158 = (com.spire.presentation.packages.spremr)((java.lang.Object)(recoveredValue157));
                           float recoveredValue159 = ((com.spire.presentation.packages.spremr)(recoveredValue158)).spr_u203B_;
                           float recoveredValue160 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue131), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue159));
                           ((com.spire.presentation.packages.spremr)(recoveredValue155)).spr_u203B_ = recoveredValue160;
                           continue looprecoveredValue4;
                           }
                           case 5: {
                           continue looprecoveredValue4;
                           }
                           case 6: {
                           continue looprecoveredValue4;
                           }
                           case 7: {
                           continue looprecoveredValue4;
                           }
                           case 8: {
                           continue looprecoveredValue4;
                           }
                           case 9: {
                           float recoveredValue161 = ((com.spire.presentation.Shape)(recoveredValue131)).getTop();
                           float recoveredValue162 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue131), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue161));
                           double recoveredValue163 = (double)(recoveredValue162);
                           ((com.spire.presentation.Shape)(recoveredValue131)).setTop((double)(recoveredValue163));
                           continue looprecoveredValue4;
                           }
                           case 10: {
                           float recoveredValue164 = ((com.spire.presentation.Shape)(recoveredValue131)).getLeft();
                           float recoveredValue165 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue131), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue164));
                           double recoveredValue166 = (double)(recoveredValue165);
                           ((com.spire.presentation.Shape)(recoveredValue131)).setLeft((double)(recoveredValue166));
                           java.util.Iterator recoveredValue167 = (java.util.Iterator)(recoveredValue3);
                           recoveredValue5 = recoveredValue167;
                           continue looprecoveredValue6;
                           }
                           case 11: {
                           continue looprecoveredValue4;
                           }
                           case 12: {
                           com.spire.presentation.packages.sprvnr recoveredValue168 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                           boolean recoveredValue169 = ((java.lang.Object)(recoveredValue168) instanceof com.spire.presentation.packages.sprsrr);
                           if ((recoveredValue169 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprvnr recoveredValue170 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              boolean recoveredValue171 = ((java.lang.Object)(recoveredValue170) instanceof com.spire.presentation.packages.sprwlr);
                              if ((recoveredValue171 ? 1 : 0) == 0) {
                                 continue looprecoveredValue4;
                              } else {
                                 com.spire.presentation.packages.sprvnr recoveredValue172 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                                 java.lang.Class recoveredValue173 = com.spire.presentation.packages.sprwlr.class;
                                 java.lang.Object recoveredValue174 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue172), (java.lang.Class)(recoveredValue173));
                                 com.spire.presentation.packages.sprwlr recoveredValue175 = (com.spire.presentation.packages.sprwlr)((java.lang.Object)(recoveredValue174));
                                 com.spire.presentation.packages.sprwlr recoveredValue176 = recoveredValue175;
                                 float recoveredValue177 = ((com.spire.presentation.packages.sprwlr)(recoveredValue176)).spr_u00A9_;
                                 float recoveredValue178 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue131), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue177));
                                 ((com.spire.presentation.packages.sprwlr)(recoveredValue175)).spr_u00A9_ = recoveredValue178;
                                 continue looprecoveredValue4;
                              }
                           } else {
                              com.spire.presentation.packages.sprvnr recoveredValue179 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              java.lang.Class recoveredValue180 = com.spire.presentation.packages.sprsrr.class;
                              java.lang.Object recoveredValue181 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue179), (java.lang.Class)(recoveredValue180));
                              com.spire.presentation.packages.sprsrr recoveredValue182 = (com.spire.presentation.packages.sprsrr)((java.lang.Object)(recoveredValue181));
                              com.spire.presentation.packages.sprsrr recoveredValue183 = recoveredValue182;
                              float recoveredValue184 = ((com.spire.presentation.packages.sprsrr)(recoveredValue183)).spr_u2022_;
                              float recoveredValue185 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue131), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue184));
                              ((com.spire.presentation.packages.sprsrr)(recoveredValue182)).spr_u2022_ = recoveredValue185;
                              com.spire.presentation.packages.sprvnr recoveredValue186 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              boolean recoveredValue187 = ((java.lang.Object)(recoveredValue186) instanceof com.spire.presentation.packages.sprwlr);
                              if ((recoveredValue187 ? 1 : 0) == 0) {
                                 continue looprecoveredValue4;
                              } else {
                                 com.spire.presentation.packages.sprvnr recoveredValue188 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                                 java.lang.Class recoveredValue189 = com.spire.presentation.packages.sprwlr.class;
                                 java.lang.Object recoveredValue190 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue188), (java.lang.Class)(recoveredValue189));
                                 com.spire.presentation.packages.sprwlr recoveredValue191 = (com.spire.presentation.packages.sprwlr)((java.lang.Object)(recoveredValue190));
                                 com.spire.presentation.packages.sprwlr recoveredValue192 = recoveredValue191;
                                 float recoveredValue193 = ((com.spire.presentation.packages.sprwlr)(recoveredValue192)).spr_u00A9_;
                                 float recoveredValue194 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue131), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue193));
                                 ((com.spire.presentation.packages.sprwlr)(recoveredValue191)).spr_u00A9_ = recoveredValue194;
                                 continue looprecoveredValue4;
                              }
                           }
                           }
                           case 13: {
                           com.spire.presentation.packages.sprvnr recoveredValue195 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                           boolean recoveredValue196 = ((java.lang.Object)(recoveredValue195) instanceof com.spire.presentation.packages.sprwlr);
                           if ((recoveredValue196 ? 1 : 0) == 0) {
                              continue looprecoveredValue4;
                           } else {
                              com.spire.presentation.packages.sprvnr recoveredValue197 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              java.lang.Class recoveredValue198 = com.spire.presentation.packages.sprwlr.class;
                              java.lang.Object recoveredValue199 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue197), (java.lang.Class)(recoveredValue198));
                              com.spire.presentation.packages.sprwlr recoveredValue200 = (com.spire.presentation.packages.sprwlr)((java.lang.Object)(recoveredValue199));
                              com.spire.presentation.packages.sprwlr recoveredValue201 = recoveredValue200;
                              float recoveredValue202 = ((com.spire.presentation.packages.sprwlr)(recoveredValue201)).spr_u2022_;
                              float recoveredValue203 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue131), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue202));
                              ((com.spire.presentation.packages.sprwlr)(recoveredValue200)).spr_u2022_ = recoveredValue203;
                              continue looprecoveredValue4;
                           }
                           }
                           case 14: {
                           com.spire.presentation.packages.sprvnr recoveredValue204 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                           boolean recoveredValue205 = ((java.lang.Object)(recoveredValue204) instanceof com.spire.presentation.packages.sprwlr);
                           if ((recoveredValue205 ? 1 : 0) == 0) {
                              continue looprecoveredValue4;
                           } else {
                              com.spire.presentation.packages.sprvnr recoveredValue206 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              java.lang.Class recoveredValue207 = com.spire.presentation.packages.sprwlr.class;
                              java.lang.Object recoveredValue208 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue206), (java.lang.Class)(recoveredValue207));
                              com.spire.presentation.packages.sprwlr recoveredValue209 = (com.spire.presentation.packages.sprwlr)((java.lang.Object)(recoveredValue208));
                              com.spire.presentation.packages.sprwlr recoveredValue210 = recoveredValue209;
                              float recoveredValue211 = ((com.spire.presentation.packages.sprwlr)(recoveredValue210)).spr_u2026_;
                              float recoveredValue212 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue131), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue211));
                              ((com.spire.presentation.packages.sprwlr)(recoveredValue209)).spr_u2026_ = recoveredValue212;
                              continue looprecoveredValue4;
                           }
                           }
                           case 15: {
                           com.spire.presentation.packages.sprvnr recoveredValue213 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                           boolean recoveredValue214 = ((java.lang.Object)(recoveredValue213) instanceof com.spire.presentation.packages.sprsrr);
                           if ((recoveredValue214 ? 1 : 0) == 0) {
                              continue looprecoveredValue4;
                           } else {
                              com.spire.presentation.packages.sprvnr recoveredValue215 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              java.lang.Class recoveredValue216 = com.spire.presentation.packages.sprsrr.class;
                              java.lang.Object recoveredValue217 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue215), (java.lang.Class)(recoveredValue216));
                              com.spire.presentation.packages.sprsrr recoveredValue218 = (com.spire.presentation.packages.sprsrr)((java.lang.Object)(recoveredValue217));
                              com.spire.presentation.packages.sprsrr recoveredValue219 = recoveredValue218;
                              float recoveredValue220 = ((com.spire.presentation.packages.sprsrr)(recoveredValue219)).spr_u2018_;
                              float recoveredValue221 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue131), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue220));
                              ((com.spire.presentation.packages.sprsrr)(recoveredValue218)).spr_u2018_ = recoveredValue221;
                              continue looprecoveredValue4;
                           }
                           }
                           case 16: {
                           com.spire.presentation.packages.sprvnr recoveredValue222 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                           boolean recoveredValue223 = ((java.lang.Object)(recoveredValue222) instanceof com.spire.presentation.packages.sprsrr);
                           if ((recoveredValue223 ? 1 : 0) == 0) {
                              continue looprecoveredValue4;
                           } else {
                              com.spire.presentation.packages.sprvnr recoveredValue224 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              java.lang.Class recoveredValue225 = com.spire.presentation.packages.sprsrr.class;
                              java.lang.Object recoveredValue226 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue224), (java.lang.Class)(recoveredValue225));
                              com.spire.presentation.packages.sprsrr recoveredValue227 = (com.spire.presentation.packages.sprsrr)((java.lang.Object)(recoveredValue226));
                              com.spire.presentation.packages.sprsrr recoveredValue228 = recoveredValue227;
                              float recoveredValue229 = ((com.spire.presentation.packages.sprsrr)(recoveredValue228)).spr_u2046_;
                              float recoveredValue230 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue131), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue229));
                              ((com.spire.presentation.packages.sprsrr)(recoveredValue227)).spr_u2046_ = recoveredValue230;
                              continue looprecoveredValue4;
                           }
                           }
                           case 17: {
                           com.spire.presentation.packages.sprvnr recoveredValue231 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                           boolean recoveredValue232 = ((java.lang.Object)(recoveredValue231) instanceof com.spire.presentation.packages.sprsrr);
                           if ((recoveredValue232 ? 1 : 0) == 0) {
                              continue looprecoveredValue4;
                           } else {
                              com.spire.presentation.packages.sprvnr recoveredValue233 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
                              java.lang.Class recoveredValue234 = com.spire.presentation.packages.sprlnr.class;
                              java.lang.Object recoveredValue235 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue233), (java.lang.Class)(recoveredValue234));
                              com.spire.presentation.packages.sprlnr recoveredValue236 = (com.spire.presentation.packages.sprlnr)((java.lang.Object)(recoveredValue235));
                              com.spire.presentation.packages.sprlnr recoveredValue237 = recoveredValue236;
                              float recoveredValue238 = ((com.spire.presentation.packages.sprlnr)(recoveredValue237)).spr_u2122_;
                              float recoveredValue239 = this.spr_u2155__u2540_((com.spire.presentation.Shape)(recoveredValue131), (com.spire.presentation.packages.sprlir)(arg0), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg2), (float)(recoveredValue238));
                              ((com.spire.presentation.packages.sprlnr)(recoveredValue236)).spr_u2122_ = recoveredValue239;
                              continue looprecoveredValue4;
                           }
                           }
                           default: {
                           continue looprecoveredValue4;
                           }
                        }
                     } else {
                        java.util.Iterator recoveredValue240 = (java.util.Iterator)(recoveredValue3);
                        recoveredValue5 = recoveredValue240;
                        continue looprecoveredValue6;
                     }
                  }
               } else {
                  java.util.Iterator recoveredValue241 = (java.util.Iterator)(recoveredValue3);
                  recoveredValue5 = recoveredValue241;
                  continue looprecoveredValue6;
               }
            }
         }
      }
   }

   private void spr_u2509__u2541_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) {
      com.spire.presentation.packages.sprvnr recoveredValue0 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
      com.spire.presentation.packages.sprvnr recoveredValue1 = recoveredValue0;
      com.spire.presentation.Shape recoveredValue2 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.packages.spremr recoveredValue3 = (com.spire.presentation.packages.spremr)((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.spremr recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprclr recoveredValue5 = ((com.spire.presentation.packages.spremr)(recoveredValue3)).spr_u2018_;
      com.spire.presentation.packages.sprclr recoveredValue6 = com.spire.presentation.packages.sprclr.spr_u2031_;
      if (((java.lang.Object)(recoveredValue5)) != ((java.lang.Object)(recoveredValue6))) {
         com.spire.presentation.packages.sprclr recoveredValue7 = ((com.spire.presentation.packages.spremr)(recoveredValue4)).spr_u2018_;
         com.spire.presentation.packages.sprclr recoveredValue8 = com.spire.presentation.packages.sprclr.spr_u2020_;
         if (((java.lang.Object)(recoveredValue7)) != ((java.lang.Object)(recoveredValue8))) {
            return;
         } else {
            float recoveredValue9 = ((com.spire.presentation.packages.spremr)(recoveredValue4)).getHeight();
            ((com.spire.presentation.packages.sprvnr)(recoveredValue1)).spr_u2020_ = recoveredValue9;
            float recoveredValue10 = ((com.spire.presentation.packages.spremr)(recoveredValue4)).getWidth();
            ((com.spire.presentation.packages.sprvnr)(recoveredValue1)).spr_u201D_ = recoveredValue10;
            float recoveredValue11 = ((com.spire.presentation.packages.spremr)(recoveredValue4)).getLeft();
            ((com.spire.presentation.packages.sprvnr)(recoveredValue1)).spr_u2031_ = recoveredValue11;
            float recoveredValue12 = ((com.spire.presentation.packages.spremr)(recoveredValue4)).getTop();
            ((com.spire.presentation.packages.sprvnr)(recoveredValue1)).spr_u203C_ = recoveredValue12;
            return;
         }
      } else {
         float recoveredValue13 = ((com.spire.presentation.packages.sprwgr)(arg0)).getHeight();
         ((com.spire.presentation.packages.sprvnr)(recoveredValue1)).spr_u2020_ = recoveredValue13;
         float recoveredValue14 = ((com.spire.presentation.packages.sprwgr)(arg0)).getWidth();
         ((com.spire.presentation.packages.sprvnr)(recoveredValue1)).spr_u201D_ = recoveredValue14;
         float recoveredValue15 = ((com.spire.presentation.packages.sprwgr)(arg0)).getLeft();
         ((com.spire.presentation.packages.sprvnr)(recoveredValue1)).spr_u2031_ = recoveredValue15;
         float recoveredValue16 = ((com.spire.presentation.packages.sprwgr)(arg0)).getTop();
         ((com.spire.presentation.packages.sprvnr)(recoveredValue1)).spr_u203C_ = recoveredValue16;
         com.spire.presentation.packages.sprclr recoveredValue17 = ((com.spire.presentation.packages.spremr)(recoveredValue4)).spr_u2018_;
         com.spire.presentation.packages.sprclr recoveredValue18 = com.spire.presentation.packages.sprclr.spr_u2020_;
         if (((java.lang.Object)(recoveredValue17)) != ((java.lang.Object)(recoveredValue18))) {
            return;
         } else {
            float recoveredValue19 = ((com.spire.presentation.packages.spremr)(recoveredValue4)).getHeight();
            ((com.spire.presentation.packages.sprvnr)(recoveredValue1)).spr_u2020_ = recoveredValue19;
            float recoveredValue20 = ((com.spire.presentation.packages.spremr)(recoveredValue4)).getWidth();
            ((com.spire.presentation.packages.sprvnr)(recoveredValue1)).spr_u201D_ = recoveredValue20;
            float recoveredValue21 = ((com.spire.presentation.packages.spremr)(recoveredValue4)).getLeft();
            ((com.spire.presentation.packages.sprvnr)(recoveredValue1)).spr_u2031_ = recoveredValue21;
            float recoveredValue22 = ((com.spire.presentation.packages.spremr)(recoveredValue4)).getTop();
            ((com.spire.presentation.packages.sprvnr)(recoveredValue1)).spr_u203C_ = recoveredValue22;
            return;
         }
      }
   }

   private void spr_u2512__u2541_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) {
      com.spire.presentation.packages.sprwvn recoveredValue0 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
      com.spire.presentation.packages.sprwvn recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprvnr recoveredValue2 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
      com.spire.presentation.packages.sprvnr recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprgeja recoveredValue5 = new com.spire.presentation.packages.sprgeja();
      com.spire.presentation.packages.sprgeja recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprsuja recoveredValue8 = new com.spire.presentation.packages.sprsuja();
      com.spire.presentation.packages.sprsuja recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprsuja recoveredValue11 = new com.spire.presentation.packages.sprsuja();
      com.spire.presentation.packages.sprsuja recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprsuja recoveredValue16 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprvnr)(recoveredValue3)).spr_u2031_)), (float)((((com.spire.presentation.packages.sprvnr)(recoveredValue3)).spr_u203C_)));
      ((com.spire.presentation.packages.sprgeja)(recoveredValue6)).spr_u2535__u250B_((com.spire.presentation.packages.sprsuja)(recoveredValue16));
      com.spire.presentation.packages.sprphja recoveredValue20 = new com.spire.presentation.packages.sprphja((float)((((com.spire.presentation.packages.sprvnr)(recoveredValue3)).spr_u201D_)), (float)((((com.spire.presentation.packages.sprvnr)(recoveredValue3)).spr_u2020_)));
      ((com.spire.presentation.packages.sprgeja)(recoveredValue6)).spr_u232B__u2509_((com.spire.presentation.packages.sprphja)(recoveredValue20));
      int recoveredValue21 = 0;
      com.spire.presentation.packages.sprsuja recoveredValue22 = (com.spire.presentation.packages.sprsuja)(recoveredValue9);
      com.spire.presentation.packages.sprsuja recoveredValue23 = (com.spire.presentation.packages.sprsuja)(recoveredValue12);
      int recoveredValue24 = (int)(recoveredValue21);
      int recoveredValue25 = (int)(0);
      looprecoveredValue26: while (true) {
         int recoveredValue27 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1)).size();
         if (recoveredValue25 >= recoveredValue27) {
            float recoveredValue28 = ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u2546__uFEFF__u2014_();
            float recoveredValue29 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u2546__uFEFF__u2014_();
            float recoveredValue30 = (recoveredValue28 - recoveredValue29);
            float recoveredValue31 = recoveredValue30;
            float recoveredValue32 = ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u3181_();
            float recoveredValue33 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
            float recoveredValue34 = (recoveredValue32 - recoveredValue33);
            float recoveredValue35 = recoveredValue34;
            float recoveredValue36 = 0.0F;
            float recoveredValue37 = 0.0F;
            float recoveredValue38 = ((com.spire.presentation.packages.sprgeja)(recoveredValue6)).spr_u222B__u00AC_();
            float recoveredValue39 = (recoveredValue38 / recoveredValue31);
            float recoveredValue40 = recoveredValue39;
            float recoveredValue41 = (recoveredValue35 * recoveredValue40);
            float recoveredValue42 = ((com.spire.presentation.packages.sprgeja)(recoveredValue6)).spr_u2525__uFEFF__u2014_();
            int recoveredValue43 = (recoveredValue41 > recoveredValue42 ? 1 : recoveredValue41 == recoveredValue42 ? 0 : -1);
            if (recoveredValue43 <= 0) {
               float recoveredValue44 = ((com.spire.presentation.packages.sprgeja)(recoveredValue6)).spr_u2525__uFEFF__u2014_();
               float recoveredValue45 = (recoveredValue35 * recoveredValue40);
               float recoveredValue46 = (recoveredValue44 - recoveredValue45);
               float recoveredValue47 = (recoveredValue46 / 2.0F);
               float recoveredValue48 = recoveredValue47;
               int recoveredValue49 = 0;
               int recoveredValue50 = (int)(recoveredValue49);
               int recoveredValue51 = (int)(0);
               looprecoveredValue52: while (true) {
                  int recoveredValue53 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1)).size();
                  if (recoveredValue51 >= recoveredValue53) {
                     return;
                  } else {
                     java.lang.Object recoveredValue54 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1)).get((int)(recoveredValue50));
                     com.spire.presentation.packages.sprair recoveredValue55 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue54));
                     com.spire.presentation.Shape recoveredValue56 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue55));
                     float recoveredValue57 = ((com.spire.presentation.Shape)(recoveredValue56)).getLeft();
                     float recoveredValue58 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u2546__uFEFF__u2014_();
                     float recoveredValue59 = (recoveredValue57 - recoveredValue58);
                     float recoveredValue60 = (recoveredValue59 * recoveredValue40);
                     float recoveredValue61 = ((com.spire.presentation.packages.sprgeja)(recoveredValue6)).spr_u2546__uFEFF__u2014_();
                     float recoveredValue62 = (recoveredValue60 + recoveredValue61);
                     float recoveredValue63 = (recoveredValue62 + recoveredValue36);
                     float recoveredValue64 = recoveredValue63;
                     float recoveredValue65 = ((com.spire.presentation.Shape)(recoveredValue56)).getTop();
                     float recoveredValue66 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                     float recoveredValue67 = (recoveredValue65 - recoveredValue66);
                     float recoveredValue68 = (recoveredValue67 * recoveredValue40);
                     float recoveredValue69 = ((com.spire.presentation.packages.sprgeja)(recoveredValue6)).spr_u3181_();
                     float recoveredValue70 = (recoveredValue68 + recoveredValue69);
                     float recoveredValue71 = (recoveredValue70 + recoveredValue48);
                     float recoveredValue72 = recoveredValue71;
                     double recoveredValue73 = (double)(recoveredValue64);
                     ((com.spire.presentation.Shape)(recoveredValue56)).setLeft((double)(recoveredValue73));
                     double recoveredValue74 = (double)(recoveredValue72);
                     ((com.spire.presentation.Shape)(recoveredValue56)).setTop((double)(recoveredValue74));
                     float recoveredValue75 = ((com.spire.presentation.Shape)(recoveredValue56)).getWidth();
                     float recoveredValue76 = (recoveredValue75 * recoveredValue40);
                     ((com.spire.presentation.Shape)(recoveredValue56)).setWidth((float)(recoveredValue76));
                     float recoveredValue77 = ((com.spire.presentation.Shape)(recoveredValue56)).getHeight();
                     int recoveredValue78 = recoveredValue50 + (1);
                     float recoveredValue79 = (recoveredValue77 * recoveredValue40);
                     ((com.spire.presentation.Shape)(recoveredValue56)).setHeight((float)(recoveredValue79));
                     int recoveredValue80 = (int)(recoveredValue78);
                     int recoveredValue81 = (int)(recoveredValue78);
                     recoveredValue50 = recoveredValue80;
                     recoveredValue51 = recoveredValue81;
                     continue looprecoveredValue52;
                  }
               }
            } else {
               float recoveredValue82 = ((com.spire.presentation.packages.sprgeja)(recoveredValue6)).spr_u2525__uFEFF__u2014_();
               float recoveredValue83 = (recoveredValue82 / recoveredValue35);
               float recoveredValue84 = recoveredValue83;
               float recoveredValue85 = ((com.spire.presentation.packages.sprgeja)(recoveredValue6)).spr_u222B__u00AC_();
               float recoveredValue86 = (recoveredValue31 * recoveredValue84);
               float recoveredValue87 = (recoveredValue85 - recoveredValue86);
               float recoveredValue88 = (recoveredValue87 / 2.0F);
               float recoveredValue89 = recoveredValue88;
               int recoveredValue90 = 0;
               int recoveredValue91 = (int)(recoveredValue90);
               int recoveredValue92 = (int)(0);
               looprecoveredValue93: while (true) {
                  int recoveredValue94 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1)).size();
                  if (recoveredValue92 >= recoveredValue94) {
                     return;
                  } else {
                     java.lang.Object recoveredValue95 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1)).get((int)(recoveredValue91));
                     com.spire.presentation.packages.sprair recoveredValue96 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue95));
                     com.spire.presentation.Shape recoveredValue97 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue96));
                     float recoveredValue98 = ((com.spire.presentation.Shape)(recoveredValue97)).getLeft();
                     float recoveredValue99 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u2546__uFEFF__u2014_();
                     float recoveredValue100 = (recoveredValue98 - recoveredValue99);
                     float recoveredValue101 = (recoveredValue100 * recoveredValue84);
                     float recoveredValue102 = ((com.spire.presentation.packages.sprgeja)(recoveredValue6)).spr_u2546__uFEFF__u2014_();
                     float recoveredValue103 = (recoveredValue101 + recoveredValue102);
                     float recoveredValue104 = (recoveredValue103 + recoveredValue89);
                     float recoveredValue105 = recoveredValue104;
                     float recoveredValue106 = ((com.spire.presentation.Shape)(recoveredValue97)).getTop();
                     float recoveredValue107 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                     float recoveredValue108 = (recoveredValue106 - recoveredValue107);
                     float recoveredValue109 = (recoveredValue108 * recoveredValue84);
                     float recoveredValue110 = ((com.spire.presentation.packages.sprgeja)(recoveredValue6)).spr_u3181_();
                     float recoveredValue111 = (recoveredValue109 + recoveredValue110);
                     float recoveredValue112 = (recoveredValue111 + recoveredValue37);
                     float recoveredValue113 = recoveredValue112;
                     double recoveredValue114 = (double)(recoveredValue105);
                     ((com.spire.presentation.Shape)(recoveredValue97)).setLeft((double)(recoveredValue114));
                     double recoveredValue115 = (double)(recoveredValue113);
                     ((com.spire.presentation.Shape)(recoveredValue97)).setTop((double)(recoveredValue115));
                     float recoveredValue116 = ((com.spire.presentation.Shape)(recoveredValue97)).getWidth();
                     float recoveredValue117 = (recoveredValue116 * recoveredValue84);
                     ((com.spire.presentation.Shape)(recoveredValue97)).setWidth((float)(recoveredValue117));
                     float recoveredValue118 = ((com.spire.presentation.Shape)(recoveredValue97)).getHeight();
                     int recoveredValue119 = recoveredValue91 + (1);
                     float recoveredValue120 = (recoveredValue118 * recoveredValue84);
                     ((com.spire.presentation.Shape)(recoveredValue97)).setHeight((float)(recoveredValue120));
                     int recoveredValue121 = (int)(recoveredValue119);
                     int recoveredValue122 = (int)(recoveredValue119);
                     recoveredValue91 = recoveredValue121;
                     recoveredValue92 = recoveredValue122;
                     continue looprecoveredValue93;
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue123 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1)).get((int)(recoveredValue24));
            com.spire.presentation.packages.sprair recoveredValue124 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue123));
            com.spire.presentation.Shape recoveredValue125 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue124));
            com.spire.presentation.Shape recoveredValue126 = recoveredValue125;
            if (recoveredValue24 != 0) {
               float recoveredValue127 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
               float recoveredValue128 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u2546__uFEFF__u2014_();
               int recoveredValue129 = (recoveredValue127 < recoveredValue128 ? -1 : recoveredValue127 == recoveredValue128 ? 0 : 1);
               if (recoveredValue129 >= 0) {
                  float recoveredValue130 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                  float recoveredValue131 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                  int recoveredValue132 = (recoveredValue130 < recoveredValue131 ? -1 : recoveredValue130 == recoveredValue131 ? 0 : 1);
                  if (recoveredValue132 >= 0) {
                     float recoveredValue133 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                     float recoveredValue134 = ((com.spire.presentation.Shape)(recoveredValue126)).getWidth();
                     float recoveredValue135 = (recoveredValue133 + recoveredValue134);
                     float recoveredValue136 = ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue137 = (recoveredValue135 > recoveredValue136 ? 1 : recoveredValue135 == recoveredValue136 ? 0 : -1);
                     if (recoveredValue137 <= 0) {
                        float recoveredValue138 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                        float recoveredValue139 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                        float recoveredValue140 = (recoveredValue138 + recoveredValue139);
                        float recoveredValue141 = ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u3181_();
                        int recoveredValue142 = (recoveredValue140 > recoveredValue141 ? 1 : recoveredValue140 == recoveredValue141 ? 0 : -1);
                        if (recoveredValue142 <= 0) {
                           int recoveredValue143 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue144 = (com.spire.presentation.packages.sprsuja)(recoveredValue22);
                           com.spire.presentation.packages.sprsuja recoveredValue145 = (com.spire.presentation.packages.sprsuja)(recoveredValue23);
                           int recoveredValue146 = (int)(recoveredValue143);
                           int recoveredValue147 = (int)(recoveredValue143);
                           recoveredValue22 = recoveredValue144;
                           recoveredValue23 = recoveredValue145;
                           recoveredValue24 = recoveredValue146;
                           recoveredValue25 = recoveredValue147;
                           continue looprecoveredValue26;
                        } else {
                           float recoveredValue148 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                           float recoveredValue149 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                           float recoveredValue150 = (recoveredValue148 + recoveredValue149);
                           ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u2514__u253F_((float)(recoveredValue150));
                           int recoveredValue151 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue152 = (com.spire.presentation.packages.sprsuja)(recoveredValue22);
                           com.spire.presentation.packages.sprsuja recoveredValue153 = (com.spire.presentation.packages.sprsuja)(recoveredValue23);
                           int recoveredValue154 = (int)(recoveredValue151);
                           int recoveredValue155 = (int)(recoveredValue151);
                           recoveredValue22 = recoveredValue152;
                           recoveredValue23 = recoveredValue153;
                           recoveredValue24 = recoveredValue154;
                           recoveredValue25 = recoveredValue155;
                           continue looprecoveredValue26;
                        }
                     } else {
                        float recoveredValue156 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                        float recoveredValue157 = ((com.spire.presentation.Shape)(recoveredValue126)).getWidth();
                        float recoveredValue158 = (recoveredValue156 + recoveredValue157);
                        ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u25A0__u253F_((float)(recoveredValue158));
                        float recoveredValue159 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                        float recoveredValue160 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                        float recoveredValue161 = (recoveredValue159 + recoveredValue160);
                        float recoveredValue162 = ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u3181_();
                        int recoveredValue163 = (recoveredValue161 > recoveredValue162 ? 1 : recoveredValue161 == recoveredValue162 ? 0 : -1);
                        if (recoveredValue163 <= 0) {
                           int recoveredValue164 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue165 = (com.spire.presentation.packages.sprsuja)(recoveredValue22);
                           com.spire.presentation.packages.sprsuja recoveredValue166 = (com.spire.presentation.packages.sprsuja)(recoveredValue23);
                           int recoveredValue167 = (int)(recoveredValue164);
                           int recoveredValue168 = (int)(recoveredValue164);
                           recoveredValue22 = recoveredValue165;
                           recoveredValue23 = recoveredValue166;
                           recoveredValue24 = recoveredValue167;
                           recoveredValue25 = recoveredValue168;
                           continue looprecoveredValue26;
                        } else {
                           float recoveredValue169 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                           float recoveredValue170 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                           float recoveredValue171 = (recoveredValue169 + recoveredValue170);
                           ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u2514__u253F_((float)(recoveredValue171));
                           int recoveredValue172 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue173 = (com.spire.presentation.packages.sprsuja)(recoveredValue22);
                           com.spire.presentation.packages.sprsuja recoveredValue174 = (com.spire.presentation.packages.sprsuja)(recoveredValue23);
                           int recoveredValue175 = (int)(recoveredValue172);
                           int recoveredValue176 = (int)(recoveredValue172);
                           recoveredValue22 = recoveredValue173;
                           recoveredValue23 = recoveredValue174;
                           recoveredValue24 = recoveredValue175;
                           recoveredValue25 = recoveredValue176;
                           continue looprecoveredValue26;
                        }
                     }
                  } else {
                     float recoveredValue177 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                     ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u2514__u253F_((float)(recoveredValue177));
                     float recoveredValue178 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                     float recoveredValue179 = ((com.spire.presentation.Shape)(recoveredValue126)).getWidth();
                     float recoveredValue180 = (recoveredValue178 + recoveredValue179);
                     float recoveredValue181 = ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue182 = (recoveredValue180 > recoveredValue181 ? 1 : recoveredValue180 == recoveredValue181 ? 0 : -1);
                     if (recoveredValue182 <= 0) {
                        float recoveredValue183 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                        float recoveredValue184 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                        float recoveredValue185 = (recoveredValue183 + recoveredValue184);
                        float recoveredValue186 = ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u3181_();
                        int recoveredValue187 = (recoveredValue185 > recoveredValue186 ? 1 : recoveredValue185 == recoveredValue186 ? 0 : -1);
                        if (recoveredValue187 <= 0) {
                           int recoveredValue188 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue189 = (com.spire.presentation.packages.sprsuja)(recoveredValue22);
                           com.spire.presentation.packages.sprsuja recoveredValue190 = (com.spire.presentation.packages.sprsuja)(recoveredValue23);
                           int recoveredValue191 = (int)(recoveredValue188);
                           int recoveredValue192 = (int)(recoveredValue188);
                           recoveredValue22 = recoveredValue189;
                           recoveredValue23 = recoveredValue190;
                           recoveredValue24 = recoveredValue191;
                           recoveredValue25 = recoveredValue192;
                           continue looprecoveredValue26;
                        } else {
                           float recoveredValue193 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                           float recoveredValue194 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                           float recoveredValue195 = (recoveredValue193 + recoveredValue194);
                           ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u2514__u253F_((float)(recoveredValue195));
                           int recoveredValue196 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue197 = (com.spire.presentation.packages.sprsuja)(recoveredValue22);
                           com.spire.presentation.packages.sprsuja recoveredValue198 = (com.spire.presentation.packages.sprsuja)(recoveredValue23);
                           int recoveredValue199 = (int)(recoveredValue196);
                           int recoveredValue200 = (int)(recoveredValue196);
                           recoveredValue22 = recoveredValue197;
                           recoveredValue23 = recoveredValue198;
                           recoveredValue24 = recoveredValue199;
                           recoveredValue25 = recoveredValue200;
                           continue looprecoveredValue26;
                        }
                     } else {
                        float recoveredValue201 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                        float recoveredValue202 = ((com.spire.presentation.Shape)(recoveredValue126)).getWidth();
                        float recoveredValue203 = (recoveredValue201 + recoveredValue202);
                        ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u25A0__u253F_((float)(recoveredValue203));
                        float recoveredValue204 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                        float recoveredValue205 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                        float recoveredValue206 = (recoveredValue204 + recoveredValue205);
                        float recoveredValue207 = ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u3181_();
                        int recoveredValue208 = (recoveredValue206 > recoveredValue207 ? 1 : recoveredValue206 == recoveredValue207 ? 0 : -1);
                        if (recoveredValue208 <= 0) {
                           int recoveredValue209 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue210 = (com.spire.presentation.packages.sprsuja)(recoveredValue22);
                           com.spire.presentation.packages.sprsuja recoveredValue211 = (com.spire.presentation.packages.sprsuja)(recoveredValue23);
                           int recoveredValue212 = (int)(recoveredValue209);
                           int recoveredValue213 = (int)(recoveredValue209);
                           recoveredValue22 = recoveredValue210;
                           recoveredValue23 = recoveredValue211;
                           recoveredValue24 = recoveredValue212;
                           recoveredValue25 = recoveredValue213;
                           continue looprecoveredValue26;
                        } else {
                           float recoveredValue214 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                           float recoveredValue215 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                           float recoveredValue216 = (recoveredValue214 + recoveredValue215);
                           ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u2514__u253F_((float)(recoveredValue216));
                           int recoveredValue217 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue218 = (com.spire.presentation.packages.sprsuja)(recoveredValue22);
                           com.spire.presentation.packages.sprsuja recoveredValue219 = (com.spire.presentation.packages.sprsuja)(recoveredValue23);
                           int recoveredValue220 = (int)(recoveredValue217);
                           int recoveredValue221 = (int)(recoveredValue217);
                           recoveredValue22 = recoveredValue218;
                           recoveredValue23 = recoveredValue219;
                           recoveredValue24 = recoveredValue220;
                           recoveredValue25 = recoveredValue221;
                           continue looprecoveredValue26;
                        }
                     }
                  }
               } else {
                  float recoveredValue222 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                  ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u25A0__u253F_((float)(recoveredValue222));
                  float recoveredValue223 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                  float recoveredValue224 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                  int recoveredValue225 = (recoveredValue223 < recoveredValue224 ? -1 : recoveredValue223 == recoveredValue224 ? 0 : 1);
                  if (recoveredValue225 >= 0) {
                     float recoveredValue226 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                     float recoveredValue227 = ((com.spire.presentation.Shape)(recoveredValue126)).getWidth();
                     float recoveredValue228 = (recoveredValue226 + recoveredValue227);
                     float recoveredValue229 = ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue230 = (recoveredValue228 > recoveredValue229 ? 1 : recoveredValue228 == recoveredValue229 ? 0 : -1);
                     if (recoveredValue230 <= 0) {
                        float recoveredValue231 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                        float recoveredValue232 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                        float recoveredValue233 = (recoveredValue231 + recoveredValue232);
                        float recoveredValue234 = ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u3181_();
                        int recoveredValue235 = (recoveredValue233 > recoveredValue234 ? 1 : recoveredValue233 == recoveredValue234 ? 0 : -1);
                        if (recoveredValue235 <= 0) {
                           int recoveredValue236 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue237 = (com.spire.presentation.packages.sprsuja)(recoveredValue22);
                           com.spire.presentation.packages.sprsuja recoveredValue238 = (com.spire.presentation.packages.sprsuja)(recoveredValue23);
                           int recoveredValue239 = (int)(recoveredValue236);
                           int recoveredValue240 = (int)(recoveredValue236);
                           recoveredValue22 = recoveredValue237;
                           recoveredValue23 = recoveredValue238;
                           recoveredValue24 = recoveredValue239;
                           recoveredValue25 = recoveredValue240;
                           continue looprecoveredValue26;
                        } else {
                           float recoveredValue241 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                           float recoveredValue242 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                           float recoveredValue243 = (recoveredValue241 + recoveredValue242);
                           ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u2514__u253F_((float)(recoveredValue243));
                           int recoveredValue244 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue245 = (com.spire.presentation.packages.sprsuja)(recoveredValue22);
                           com.spire.presentation.packages.sprsuja recoveredValue246 = (com.spire.presentation.packages.sprsuja)(recoveredValue23);
                           int recoveredValue247 = (int)(recoveredValue244);
                           int recoveredValue248 = (int)(recoveredValue244);
                           recoveredValue22 = recoveredValue245;
                           recoveredValue23 = recoveredValue246;
                           recoveredValue24 = recoveredValue247;
                           recoveredValue25 = recoveredValue248;
                           continue looprecoveredValue26;
                        }
                     } else {
                        float recoveredValue249 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                        float recoveredValue250 = ((com.spire.presentation.Shape)(recoveredValue126)).getWidth();
                        float recoveredValue251 = (recoveredValue249 + recoveredValue250);
                        ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u25A0__u253F_((float)(recoveredValue251));
                        float recoveredValue252 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                        float recoveredValue253 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                        float recoveredValue254 = (recoveredValue252 + recoveredValue253);
                        float recoveredValue255 = ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u3181_();
                        int recoveredValue256 = (recoveredValue254 > recoveredValue255 ? 1 : recoveredValue254 == recoveredValue255 ? 0 : -1);
                        if (recoveredValue256 <= 0) {
                           int recoveredValue257 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue258 = (com.spire.presentation.packages.sprsuja)(recoveredValue22);
                           com.spire.presentation.packages.sprsuja recoveredValue259 = (com.spire.presentation.packages.sprsuja)(recoveredValue23);
                           int recoveredValue260 = (int)(recoveredValue257);
                           int recoveredValue261 = (int)(recoveredValue257);
                           recoveredValue22 = recoveredValue258;
                           recoveredValue23 = recoveredValue259;
                           recoveredValue24 = recoveredValue260;
                           recoveredValue25 = recoveredValue261;
                           continue looprecoveredValue26;
                        } else {
                           float recoveredValue262 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                           float recoveredValue263 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                           float recoveredValue264 = (recoveredValue262 + recoveredValue263);
                           ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u2514__u253F_((float)(recoveredValue264));
                           int recoveredValue265 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue266 = (com.spire.presentation.packages.sprsuja)(recoveredValue22);
                           com.spire.presentation.packages.sprsuja recoveredValue267 = (com.spire.presentation.packages.sprsuja)(recoveredValue23);
                           int recoveredValue268 = (int)(recoveredValue265);
                           int recoveredValue269 = (int)(recoveredValue265);
                           recoveredValue22 = recoveredValue266;
                           recoveredValue23 = recoveredValue267;
                           recoveredValue24 = recoveredValue268;
                           recoveredValue25 = recoveredValue269;
                           continue looprecoveredValue26;
                        }
                     }
                  } else {
                     float recoveredValue270 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                     ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u2514__u253F_((float)(recoveredValue270));
                     float recoveredValue271 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                     float recoveredValue272 = ((com.spire.presentation.Shape)(recoveredValue126)).getWidth();
                     float recoveredValue273 = (recoveredValue271 + recoveredValue272);
                     float recoveredValue274 = ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue275 = (recoveredValue273 > recoveredValue274 ? 1 : recoveredValue273 == recoveredValue274 ? 0 : -1);
                     if (recoveredValue275 <= 0) {
                        float recoveredValue276 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                        float recoveredValue277 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                        float recoveredValue278 = (recoveredValue276 + recoveredValue277);
                        float recoveredValue279 = ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u3181_();
                        int recoveredValue280 = (recoveredValue278 > recoveredValue279 ? 1 : recoveredValue278 == recoveredValue279 ? 0 : -1);
                        if (recoveredValue280 <= 0) {
                           int recoveredValue281 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue282 = (com.spire.presentation.packages.sprsuja)(recoveredValue22);
                           com.spire.presentation.packages.sprsuja recoveredValue283 = (com.spire.presentation.packages.sprsuja)(recoveredValue23);
                           int recoveredValue284 = (int)(recoveredValue281);
                           int recoveredValue285 = (int)(recoveredValue281);
                           recoveredValue22 = recoveredValue282;
                           recoveredValue23 = recoveredValue283;
                           recoveredValue24 = recoveredValue284;
                           recoveredValue25 = recoveredValue285;
                           continue looprecoveredValue26;
                        } else {
                           float recoveredValue286 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                           float recoveredValue287 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                           float recoveredValue288 = (recoveredValue286 + recoveredValue287);
                           ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u2514__u253F_((float)(recoveredValue288));
                           int recoveredValue289 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue290 = (com.spire.presentation.packages.sprsuja)(recoveredValue22);
                           com.spire.presentation.packages.sprsuja recoveredValue291 = (com.spire.presentation.packages.sprsuja)(recoveredValue23);
                           int recoveredValue292 = (int)(recoveredValue289);
                           int recoveredValue293 = (int)(recoveredValue289);
                           recoveredValue22 = recoveredValue290;
                           recoveredValue23 = recoveredValue291;
                           recoveredValue24 = recoveredValue292;
                           recoveredValue25 = recoveredValue293;
                           continue looprecoveredValue26;
                        }
                     } else {
                        float recoveredValue294 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                        float recoveredValue295 = ((com.spire.presentation.Shape)(recoveredValue126)).getWidth();
                        float recoveredValue296 = (recoveredValue294 + recoveredValue295);
                        ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u25A0__u253F_((float)(recoveredValue296));
                        float recoveredValue297 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                        float recoveredValue298 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                        float recoveredValue299 = (recoveredValue297 + recoveredValue298);
                        float recoveredValue300 = ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u3181_();
                        int recoveredValue301 = (recoveredValue299 > recoveredValue300 ? 1 : recoveredValue299 == recoveredValue300 ? 0 : -1);
                        if (recoveredValue301 <= 0) {
                           int recoveredValue302 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue303 = (com.spire.presentation.packages.sprsuja)(recoveredValue22);
                           com.spire.presentation.packages.sprsuja recoveredValue304 = (com.spire.presentation.packages.sprsuja)(recoveredValue23);
                           int recoveredValue305 = (int)(recoveredValue302);
                           int recoveredValue306 = (int)(recoveredValue302);
                           recoveredValue22 = recoveredValue303;
                           recoveredValue23 = recoveredValue304;
                           recoveredValue24 = recoveredValue305;
                           recoveredValue25 = recoveredValue306;
                           continue looprecoveredValue26;
                        } else {
                           float recoveredValue307 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                           float recoveredValue308 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                           float recoveredValue309 = (recoveredValue307 + recoveredValue308);
                           ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u2514__u253F_((float)(recoveredValue309));
                           int recoveredValue310 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue311 = (com.spire.presentation.packages.sprsuja)(recoveredValue22);
                           com.spire.presentation.packages.sprsuja recoveredValue312 = (com.spire.presentation.packages.sprsuja)(recoveredValue23);
                           int recoveredValue313 = (int)(recoveredValue310);
                           int recoveredValue314 = (int)(recoveredValue310);
                           recoveredValue22 = recoveredValue311;
                           recoveredValue23 = recoveredValue312;
                           recoveredValue24 = recoveredValue313;
                           recoveredValue25 = recoveredValue314;
                           continue looprecoveredValue26;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprsuja recoveredValue318 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.Shape)(recoveredValue126)).getLeft())), (float)((((com.spire.presentation.Shape)(recoveredValue126)).getTop())));
               com.spire.presentation.packages.sprsuja recoveredValue319 = recoveredValue318;
               com.spire.presentation.packages.sprsuja recoveredValue327 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.Shape)(recoveredValue126)).getLeft()) + (((com.spire.presentation.Shape)(recoveredValue126)).getWidth())))), (float)((((((com.spire.presentation.Shape)(recoveredValue126)).getTop()) + (((com.spire.presentation.Shape)(recoveredValue126)).getHeight())))));
               com.spire.presentation.packages.sprsuja recoveredValue328 = recoveredValue327;
               float recoveredValue329 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
               float recoveredValue330 = ((com.spire.presentation.packages.sprsuja)(recoveredValue319)).spr_u2546__uFEFF__u2014_();
               int recoveredValue331 = (recoveredValue329 < recoveredValue330 ? -1 : recoveredValue329 == recoveredValue330 ? 0 : 1);
               if (recoveredValue331 >= 0) {
                  float recoveredValue332 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                  float recoveredValue333 = ((com.spire.presentation.packages.sprsuja)(recoveredValue319)).spr_u3181_();
                  int recoveredValue334 = (recoveredValue332 < recoveredValue333 ? -1 : recoveredValue332 == recoveredValue333 ? 0 : 1);
                  if (recoveredValue334 >= 0) {
                     float recoveredValue335 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                     float recoveredValue336 = ((com.spire.presentation.Shape)(recoveredValue126)).getWidth();
                     float recoveredValue337 = (recoveredValue335 + recoveredValue336);
                     float recoveredValue338 = ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue339 = (recoveredValue337 > recoveredValue338 ? 1 : recoveredValue337 == recoveredValue338 ? 0 : -1);
                     if (recoveredValue339 <= 0) {
                        float recoveredValue340 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                        float recoveredValue341 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                        float recoveredValue342 = (recoveredValue340 + recoveredValue341);
                        float recoveredValue343 = ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u3181_();
                        int recoveredValue344 = (recoveredValue342 > recoveredValue343 ? 1 : recoveredValue342 == recoveredValue343 ? 0 : -1);
                        if (recoveredValue344 <= 0) {
                           int recoveredValue345 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue346 = (com.spire.presentation.packages.sprsuja)(recoveredValue319);
                           com.spire.presentation.packages.sprsuja recoveredValue347 = (com.spire.presentation.packages.sprsuja)(recoveredValue328);
                           int recoveredValue348 = (int)(recoveredValue345);
                           int recoveredValue349 = (int)(recoveredValue345);
                           recoveredValue22 = recoveredValue346;
                           recoveredValue23 = recoveredValue347;
                           recoveredValue24 = recoveredValue348;
                           recoveredValue25 = recoveredValue349;
                           continue looprecoveredValue26;
                        } else {
                           float recoveredValue350 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                           float recoveredValue351 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                           float recoveredValue352 = (recoveredValue350 + recoveredValue351);
                           ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u2514__u253F_((float)(recoveredValue352));
                           int recoveredValue353 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue354 = (com.spire.presentation.packages.sprsuja)(recoveredValue319);
                           com.spire.presentation.packages.sprsuja recoveredValue355 = (com.spire.presentation.packages.sprsuja)(recoveredValue328);
                           int recoveredValue356 = (int)(recoveredValue353);
                           int recoveredValue357 = (int)(recoveredValue353);
                           recoveredValue22 = recoveredValue354;
                           recoveredValue23 = recoveredValue355;
                           recoveredValue24 = recoveredValue356;
                           recoveredValue25 = recoveredValue357;
                           continue looprecoveredValue26;
                        }
                     } else {
                        float recoveredValue358 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                        float recoveredValue359 = ((com.spire.presentation.Shape)(recoveredValue126)).getWidth();
                        float recoveredValue360 = (recoveredValue358 + recoveredValue359);
                        ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u25A0__u253F_((float)(recoveredValue360));
                        float recoveredValue361 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                        float recoveredValue362 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                        float recoveredValue363 = (recoveredValue361 + recoveredValue362);
                        float recoveredValue364 = ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u3181_();
                        int recoveredValue365 = (recoveredValue363 > recoveredValue364 ? 1 : recoveredValue363 == recoveredValue364 ? 0 : -1);
                        if (recoveredValue365 <= 0) {
                           int recoveredValue366 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue367 = (com.spire.presentation.packages.sprsuja)(recoveredValue319);
                           com.spire.presentation.packages.sprsuja recoveredValue368 = (com.spire.presentation.packages.sprsuja)(recoveredValue328);
                           int recoveredValue369 = (int)(recoveredValue366);
                           int recoveredValue370 = (int)(recoveredValue366);
                           recoveredValue22 = recoveredValue367;
                           recoveredValue23 = recoveredValue368;
                           recoveredValue24 = recoveredValue369;
                           recoveredValue25 = recoveredValue370;
                           continue looprecoveredValue26;
                        } else {
                           float recoveredValue371 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                           float recoveredValue372 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                           float recoveredValue373 = (recoveredValue371 + recoveredValue372);
                           ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u2514__u253F_((float)(recoveredValue373));
                           int recoveredValue374 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue375 = (com.spire.presentation.packages.sprsuja)(recoveredValue319);
                           com.spire.presentation.packages.sprsuja recoveredValue376 = (com.spire.presentation.packages.sprsuja)(recoveredValue328);
                           int recoveredValue377 = (int)(recoveredValue374);
                           int recoveredValue378 = (int)(recoveredValue374);
                           recoveredValue22 = recoveredValue375;
                           recoveredValue23 = recoveredValue376;
                           recoveredValue24 = recoveredValue377;
                           recoveredValue25 = recoveredValue378;
                           continue looprecoveredValue26;
                        }
                     }
                  } else {
                     float recoveredValue379 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                     ((com.spire.presentation.packages.sprsuja)(recoveredValue319)).spr_u2514__u253F_((float)(recoveredValue379));
                     float recoveredValue380 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                     float recoveredValue381 = ((com.spire.presentation.Shape)(recoveredValue126)).getWidth();
                     float recoveredValue382 = (recoveredValue380 + recoveredValue381);
                     float recoveredValue383 = ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue384 = (recoveredValue382 > recoveredValue383 ? 1 : recoveredValue382 == recoveredValue383 ? 0 : -1);
                     if (recoveredValue384 <= 0) {
                        float recoveredValue385 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                        float recoveredValue386 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                        float recoveredValue387 = (recoveredValue385 + recoveredValue386);
                        float recoveredValue388 = ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u3181_();
                        int recoveredValue389 = (recoveredValue387 > recoveredValue388 ? 1 : recoveredValue387 == recoveredValue388 ? 0 : -1);
                        if (recoveredValue389 <= 0) {
                           int recoveredValue390 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue391 = (com.spire.presentation.packages.sprsuja)(recoveredValue319);
                           com.spire.presentation.packages.sprsuja recoveredValue392 = (com.spire.presentation.packages.sprsuja)(recoveredValue328);
                           int recoveredValue393 = (int)(recoveredValue390);
                           int recoveredValue394 = (int)(recoveredValue390);
                           recoveredValue22 = recoveredValue391;
                           recoveredValue23 = recoveredValue392;
                           recoveredValue24 = recoveredValue393;
                           recoveredValue25 = recoveredValue394;
                           continue looprecoveredValue26;
                        } else {
                           float recoveredValue395 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                           float recoveredValue396 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                           float recoveredValue397 = (recoveredValue395 + recoveredValue396);
                           ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u2514__u253F_((float)(recoveredValue397));
                           int recoveredValue398 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue399 = (com.spire.presentation.packages.sprsuja)(recoveredValue319);
                           com.spire.presentation.packages.sprsuja recoveredValue400 = (com.spire.presentation.packages.sprsuja)(recoveredValue328);
                           int recoveredValue401 = (int)(recoveredValue398);
                           int recoveredValue402 = (int)(recoveredValue398);
                           recoveredValue22 = recoveredValue399;
                           recoveredValue23 = recoveredValue400;
                           recoveredValue24 = recoveredValue401;
                           recoveredValue25 = recoveredValue402;
                           continue looprecoveredValue26;
                        }
                     } else {
                        float recoveredValue403 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                        float recoveredValue404 = ((com.spire.presentation.Shape)(recoveredValue126)).getWidth();
                        float recoveredValue405 = (recoveredValue403 + recoveredValue404);
                        ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u25A0__u253F_((float)(recoveredValue405));
                        float recoveredValue406 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                        float recoveredValue407 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                        float recoveredValue408 = (recoveredValue406 + recoveredValue407);
                        float recoveredValue409 = ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u3181_();
                        int recoveredValue410 = (recoveredValue408 > recoveredValue409 ? 1 : recoveredValue408 == recoveredValue409 ? 0 : -1);
                        if (recoveredValue410 <= 0) {
                           int recoveredValue411 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue412 = (com.spire.presentation.packages.sprsuja)(recoveredValue319);
                           com.spire.presentation.packages.sprsuja recoveredValue413 = (com.spire.presentation.packages.sprsuja)(recoveredValue328);
                           int recoveredValue414 = (int)(recoveredValue411);
                           int recoveredValue415 = (int)(recoveredValue411);
                           recoveredValue22 = recoveredValue412;
                           recoveredValue23 = recoveredValue413;
                           recoveredValue24 = recoveredValue414;
                           recoveredValue25 = recoveredValue415;
                           continue looprecoveredValue26;
                        } else {
                           float recoveredValue416 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                           float recoveredValue417 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                           float recoveredValue418 = (recoveredValue416 + recoveredValue417);
                           ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u2514__u253F_((float)(recoveredValue418));
                           int recoveredValue419 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue420 = (com.spire.presentation.packages.sprsuja)(recoveredValue319);
                           com.spire.presentation.packages.sprsuja recoveredValue421 = (com.spire.presentation.packages.sprsuja)(recoveredValue328);
                           int recoveredValue422 = (int)(recoveredValue419);
                           int recoveredValue423 = (int)(recoveredValue419);
                           recoveredValue22 = recoveredValue420;
                           recoveredValue23 = recoveredValue421;
                           recoveredValue24 = recoveredValue422;
                           recoveredValue25 = recoveredValue423;
                           continue looprecoveredValue26;
                        }
                     }
                  }
               } else {
                  float recoveredValue424 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                  ((com.spire.presentation.packages.sprsuja)(recoveredValue319)).spr_u25A0__u253F_((float)(recoveredValue424));
                  float recoveredValue425 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                  float recoveredValue426 = ((com.spire.presentation.packages.sprsuja)(recoveredValue319)).spr_u3181_();
                  int recoveredValue427 = (recoveredValue425 < recoveredValue426 ? -1 : recoveredValue425 == recoveredValue426 ? 0 : 1);
                  if (recoveredValue427 >= 0) {
                     float recoveredValue428 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                     float recoveredValue429 = ((com.spire.presentation.Shape)(recoveredValue126)).getWidth();
                     float recoveredValue430 = (recoveredValue428 + recoveredValue429);
                     float recoveredValue431 = ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue432 = (recoveredValue430 > recoveredValue431 ? 1 : recoveredValue430 == recoveredValue431 ? 0 : -1);
                     if (recoveredValue432 <= 0) {
                        float recoveredValue433 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                        float recoveredValue434 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                        float recoveredValue435 = (recoveredValue433 + recoveredValue434);
                        float recoveredValue436 = ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u3181_();
                        int recoveredValue437 = (recoveredValue435 > recoveredValue436 ? 1 : recoveredValue435 == recoveredValue436 ? 0 : -1);
                        if (recoveredValue437 <= 0) {
                           int recoveredValue438 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue439 = (com.spire.presentation.packages.sprsuja)(recoveredValue319);
                           com.spire.presentation.packages.sprsuja recoveredValue440 = (com.spire.presentation.packages.sprsuja)(recoveredValue328);
                           int recoveredValue441 = (int)(recoveredValue438);
                           int recoveredValue442 = (int)(recoveredValue438);
                           recoveredValue22 = recoveredValue439;
                           recoveredValue23 = recoveredValue440;
                           recoveredValue24 = recoveredValue441;
                           recoveredValue25 = recoveredValue442;
                           continue looprecoveredValue26;
                        } else {
                           float recoveredValue443 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                           float recoveredValue444 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                           float recoveredValue445 = (recoveredValue443 + recoveredValue444);
                           ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u2514__u253F_((float)(recoveredValue445));
                           int recoveredValue446 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue447 = (com.spire.presentation.packages.sprsuja)(recoveredValue319);
                           com.spire.presentation.packages.sprsuja recoveredValue448 = (com.spire.presentation.packages.sprsuja)(recoveredValue328);
                           int recoveredValue449 = (int)(recoveredValue446);
                           int recoveredValue450 = (int)(recoveredValue446);
                           recoveredValue22 = recoveredValue447;
                           recoveredValue23 = recoveredValue448;
                           recoveredValue24 = recoveredValue449;
                           recoveredValue25 = recoveredValue450;
                           continue looprecoveredValue26;
                        }
                     } else {
                        float recoveredValue451 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                        float recoveredValue452 = ((com.spire.presentation.Shape)(recoveredValue126)).getWidth();
                        float recoveredValue453 = (recoveredValue451 + recoveredValue452);
                        ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u25A0__u253F_((float)(recoveredValue453));
                        float recoveredValue454 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                        float recoveredValue455 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                        float recoveredValue456 = (recoveredValue454 + recoveredValue455);
                        float recoveredValue457 = ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u3181_();
                        int recoveredValue458 = (recoveredValue456 > recoveredValue457 ? 1 : recoveredValue456 == recoveredValue457 ? 0 : -1);
                        if (recoveredValue458 <= 0) {
                           int recoveredValue459 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue460 = (com.spire.presentation.packages.sprsuja)(recoveredValue319);
                           com.spire.presentation.packages.sprsuja recoveredValue461 = (com.spire.presentation.packages.sprsuja)(recoveredValue328);
                           int recoveredValue462 = (int)(recoveredValue459);
                           int recoveredValue463 = (int)(recoveredValue459);
                           recoveredValue22 = recoveredValue460;
                           recoveredValue23 = recoveredValue461;
                           recoveredValue24 = recoveredValue462;
                           recoveredValue25 = recoveredValue463;
                           continue looprecoveredValue26;
                        } else {
                           float recoveredValue464 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                           float recoveredValue465 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                           float recoveredValue466 = (recoveredValue464 + recoveredValue465);
                           ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u2514__u253F_((float)(recoveredValue466));
                           int recoveredValue467 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue468 = (com.spire.presentation.packages.sprsuja)(recoveredValue319);
                           com.spire.presentation.packages.sprsuja recoveredValue469 = (com.spire.presentation.packages.sprsuja)(recoveredValue328);
                           int recoveredValue470 = (int)(recoveredValue467);
                           int recoveredValue471 = (int)(recoveredValue467);
                           recoveredValue22 = recoveredValue468;
                           recoveredValue23 = recoveredValue469;
                           recoveredValue24 = recoveredValue470;
                           recoveredValue25 = recoveredValue471;
                           continue looprecoveredValue26;
                        }
                     }
                  } else {
                     float recoveredValue472 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                     ((com.spire.presentation.packages.sprsuja)(recoveredValue319)).spr_u2514__u253F_((float)(recoveredValue472));
                     float recoveredValue473 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                     float recoveredValue474 = ((com.spire.presentation.Shape)(recoveredValue126)).getWidth();
                     float recoveredValue475 = (recoveredValue473 + recoveredValue474);
                     float recoveredValue476 = ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue477 = (recoveredValue475 > recoveredValue476 ? 1 : recoveredValue475 == recoveredValue476 ? 0 : -1);
                     if (recoveredValue477 <= 0) {
                        float recoveredValue478 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                        float recoveredValue479 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                        float recoveredValue480 = (recoveredValue478 + recoveredValue479);
                        float recoveredValue481 = ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u3181_();
                        int recoveredValue482 = (recoveredValue480 > recoveredValue481 ? 1 : recoveredValue480 == recoveredValue481 ? 0 : -1);
                        if (recoveredValue482 <= 0) {
                           int recoveredValue483 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue484 = (com.spire.presentation.packages.sprsuja)(recoveredValue319);
                           com.spire.presentation.packages.sprsuja recoveredValue485 = (com.spire.presentation.packages.sprsuja)(recoveredValue328);
                           int recoveredValue486 = (int)(recoveredValue483);
                           int recoveredValue487 = (int)(recoveredValue483);
                           recoveredValue22 = recoveredValue484;
                           recoveredValue23 = recoveredValue485;
                           recoveredValue24 = recoveredValue486;
                           recoveredValue25 = recoveredValue487;
                           continue looprecoveredValue26;
                        } else {
                           float recoveredValue488 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                           float recoveredValue489 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                           float recoveredValue490 = (recoveredValue488 + recoveredValue489);
                           ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u2514__u253F_((float)(recoveredValue490));
                           int recoveredValue491 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue492 = (com.spire.presentation.packages.sprsuja)(recoveredValue319);
                           com.spire.presentation.packages.sprsuja recoveredValue493 = (com.spire.presentation.packages.sprsuja)(recoveredValue328);
                           int recoveredValue494 = (int)(recoveredValue491);
                           int recoveredValue495 = (int)(recoveredValue491);
                           recoveredValue22 = recoveredValue492;
                           recoveredValue23 = recoveredValue493;
                           recoveredValue24 = recoveredValue494;
                           recoveredValue25 = recoveredValue495;
                           continue looprecoveredValue26;
                        }
                     } else {
                        float recoveredValue496 = ((com.spire.presentation.Shape)(recoveredValue126)).getLeft();
                        float recoveredValue497 = ((com.spire.presentation.Shape)(recoveredValue126)).getWidth();
                        float recoveredValue498 = (recoveredValue496 + recoveredValue497);
                        ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u25A0__u253F_((float)(recoveredValue498));
                        float recoveredValue499 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                        float recoveredValue500 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                        float recoveredValue501 = (recoveredValue499 + recoveredValue500);
                        float recoveredValue502 = ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u3181_();
                        int recoveredValue503 = (recoveredValue501 > recoveredValue502 ? 1 : recoveredValue501 == recoveredValue502 ? 0 : -1);
                        if (recoveredValue503 <= 0) {
                           int recoveredValue504 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue505 = (com.spire.presentation.packages.sprsuja)(recoveredValue319);
                           com.spire.presentation.packages.sprsuja recoveredValue506 = (com.spire.presentation.packages.sprsuja)(recoveredValue328);
                           int recoveredValue507 = (int)(recoveredValue504);
                           int recoveredValue508 = (int)(recoveredValue504);
                           recoveredValue22 = recoveredValue505;
                           recoveredValue23 = recoveredValue506;
                           recoveredValue24 = recoveredValue507;
                           recoveredValue25 = recoveredValue508;
                           continue looprecoveredValue26;
                        } else {
                           float recoveredValue509 = ((com.spire.presentation.Shape)(recoveredValue126)).getTop();
                           float recoveredValue510 = ((com.spire.presentation.Shape)(recoveredValue126)).getHeight();
                           float recoveredValue511 = (recoveredValue509 + recoveredValue510);
                           ((com.spire.presentation.packages.sprsuja)(recoveredValue328)).spr_u2514__u253F_((float)(recoveredValue511));
                           int recoveredValue512 = recoveredValue24 + (1);
                           com.spire.presentation.packages.sprsuja recoveredValue513 = (com.spire.presentation.packages.sprsuja)(recoveredValue319);
                           com.spire.presentation.packages.sprsuja recoveredValue514 = (com.spire.presentation.packages.sprsuja)(recoveredValue328);
                           int recoveredValue515 = (int)(recoveredValue512);
                           int recoveredValue516 = (int)(recoveredValue512);
                           recoveredValue22 = recoveredValue513;
                           recoveredValue23 = recoveredValue514;
                           recoveredValue24 = recoveredValue515;
                           recoveredValue25 = recoveredValue516;
                           continue looprecoveredValue26;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprwvn spr_u00AE__u2541_(com.spire.presentation.packages.sprtmr arg0, com.spire.presentation.packages.sprair arg1, com.spire.presentation.packages.sprwgr arg2) {
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
      com.spire.presentation.packages.sprwvn recoveredValue2 = recoveredValue1;
      int[] recoveredValue3 = com.spire.presentation.packages.spruhr.spr_u201D_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprtmr)(arg0)).ordinal();
      int recoveredValue5 = recoveredValue3[recoveredValue4];
      switch (recoveredValue5) {
         case 1: {
         com.spire.presentation.packages.sprekr recoveredValue6 = (com.spire.presentation.packages.sprekr)(this);
         looprecoveredValue7: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprekr recoveredValue8 = (com.spire.presentation.packages.sprekr)(recoveredValue6);
               recoveredValue6 = recoveredValue8;
               continue looprecoveredValue7;
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue9 = recoveredValue6.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg2), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
               com.spire.presentation.packages.sprwvn recoveredValue10 = recoveredValue9;
               return (com.spire.presentation.packages.sprwvn)(recoveredValue9);
            }
         }
         }
         case 2: {
         com.spire.presentation.packages.sprwvn recoveredValue11 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg2), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
         com.spire.presentation.packages.sprwvn recoveredValue12 = recoveredValue11;
         return (com.spire.presentation.packages.sprwvn)(recoveredValue11);
         }
         default: {
         int recoveredValue13 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(arg1));
         return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
         }
      }
   }

   private boolean spr_u00AC__u2541_(com.spire.presentation.packages.sprjkr arg0, com.spire.presentation.packages.sprair arg1, com.spire.presentation.packages.sprwgr arg2) {
      com.spire.presentation.packages.sprjkr recoveredValue0 = com.spire.presentation.packages.sprjkr.spr_u2018_;
      if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue0))) {
         return ((1 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprjkr recoveredValue1 = com.spire.presentation.packages.sprjkr.spr_u2031_;
         if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue1)))) {
            return ((1 & 1) != 0);
         }
         java.lang.Object recoveredValue2 = null;
         com.spire.presentation.packages.sprtgr recoveredValue3 = ((com.spire.presentation.packages.sprwgr)(arg2)).spr_u2046_;
         java.util.Iterator recoveredValue4 = ((java.lang.Iterable)(recoveredValue3)).iterator();
         java.util.Iterator recoveredValue5 = recoveredValue4;
         java.lang.Object recoveredValue6 = (java.lang.Object)((java.lang.Object)(recoveredValue2));
         looprecoveredValue7: while (true) {
            boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue5)).hasNext();
            if ((recoveredValue8 ? 1 : 0) == 0) {
               if (recoveredValue6 == null) {
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprjkr recoveredValue9 = com.spire.presentation.packages.sprjkr.spr_u2019_;
                  if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue9))) {
                     com.spire.presentation.packages.sprjkr recoveredValue10 = com.spire.presentation.packages.sprjkr.spr_u2021_;
                     if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue10))) {
                        com.spire.presentation.packages.sprjkr recoveredValue11 = com.spire.presentation.packages.sprjkr.spr_u00AE_;
                        if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue11))) {
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.packages.sprclr recoveredValue12 = ((com.spire.presentation.packages.sprair)(recoveredValue6)).spr_u00A9_;
                           com.spire.presentation.packages.sprclr recoveredValue13 = com.spire.presentation.packages.sprclr.spr_u00B6_;
                           if (!(((java.lang.Object)(recoveredValue12)) == ((java.lang.Object)(recoveredValue13)))) {
                              return ((0 & 1) != 0);
                           }
                           return ((1 & 1) != 0);
                        }
                     } else {
                        com.spire.presentation.packages.sprclr recoveredValue14 = ((com.spire.presentation.packages.sprair)(recoveredValue6)).spr_u00A9_;
                        com.spire.presentation.packages.sprclr recoveredValue15 = com.spire.presentation.packages.sprclr.spr_u2020_;
                        if (!(((java.lang.Object)(recoveredValue14)) == ((java.lang.Object)(recoveredValue15)))) {
                           return ((0 & 1) != 0);
                        }
                        com.spire.presentation.packages.sprjkr recoveredValue16 = com.spire.presentation.packages.sprjkr.spr_u00AE_;
                        if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue16))) {
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.packages.sprclr recoveredValue17 = ((com.spire.presentation.packages.sprair)(recoveredValue6)).spr_u00A9_;
                           com.spire.presentation.packages.sprclr recoveredValue18 = com.spire.presentation.packages.sprclr.spr_u00B6_;
                           if (!(((java.lang.Object)(recoveredValue17)) == ((java.lang.Object)(recoveredValue18)))) {
                              return ((0 & 1) != 0);
                           }
                           return ((1 & 1) != 0);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprclr recoveredValue19 = ((com.spire.presentation.packages.sprair)(recoveredValue6)).spr_u00A9_;
                     com.spire.presentation.packages.sprclr recoveredValue20 = com.spire.presentation.packages.sprclr.spr_u201D_;
                     if (!(((java.lang.Object)(recoveredValue19)) == ((java.lang.Object)(recoveredValue20)))) {
                        return ((0 & 1) != 0);
                     }
                     com.spire.presentation.packages.sprjkr recoveredValue21 = com.spire.presentation.packages.sprjkr.spr_u2021_;
                     if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue21))) {
                        com.spire.presentation.packages.sprjkr recoveredValue22 = com.spire.presentation.packages.sprjkr.spr_u00AE_;
                        if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue22))) {
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.packages.sprclr recoveredValue23 = ((com.spire.presentation.packages.sprair)(recoveredValue6)).spr_u00A9_;
                           com.spire.presentation.packages.sprclr recoveredValue24 = com.spire.presentation.packages.sprclr.spr_u00B6_;
                           if (!(((java.lang.Object)(recoveredValue23)) == ((java.lang.Object)(recoveredValue24)))) {
                              return ((0 & 1) != 0);
                           }
                           return ((1 & 1) != 0);
                        }
                     } else {
                        com.spire.presentation.packages.sprclr recoveredValue25 = ((com.spire.presentation.packages.sprair)(recoveredValue6)).spr_u00A9_;
                        com.spire.presentation.packages.sprclr recoveredValue26 = com.spire.presentation.packages.sprclr.spr_u2020_;
                        if (!(((java.lang.Object)(recoveredValue25)) == ((java.lang.Object)(recoveredValue26)))) {
                           return ((0 & 1) != 0);
                        }
                        com.spire.presentation.packages.sprjkr recoveredValue27 = com.spire.presentation.packages.sprjkr.spr_u00AE_;
                        if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue27))) {
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.packages.sprclr recoveredValue28 = ((com.spire.presentation.packages.sprair)(recoveredValue6)).spr_u00A9_;
                           com.spire.presentation.packages.sprclr recoveredValue29 = com.spire.presentation.packages.sprclr.spr_u00B6_;
                           if (!(((java.lang.Object)(recoveredValue28)) == ((java.lang.Object)(recoveredValue29)))) {
                              return ((0 & 1) != 0);
                           }
                           return ((1 & 1) != 0);
                        }
                     }
                  }
               }
            } else {
               java.lang.Object recoveredValue30 = ((java.util.Iterator)(recoveredValue5)).next();
               com.spire.presentation.packages.sprair recoveredValue31 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue30));
               com.spire.presentation.packages.sprair recoveredValue32 = recoveredValue31;
               java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprair)(recoveredValue31)).spr_u2019_;
               com.spire.presentation.packages.sprzmr recoveredValue34 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u201D_;
               java.lang.String recoveredValue35 = ((com.spire.presentation.packages.sprzmr)(recoveredValue34)).spr_u2013_;
               boolean recoveredValue36 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue33), (java.lang.String)(recoveredValue35));
               if ((recoveredValue36 ? 1 : 0) == 0) {
                  java.lang.Object recoveredValue37 = (java.lang.Object)((java.lang.Object)(recoveredValue6));
                  recoveredValue6 = recoveredValue37;
                  continue looprecoveredValue7;
               } else {
                  com.spire.presentation.packages.sprair recoveredValue38 = recoveredValue32;
                  if (recoveredValue32 == null) {
                     return ((1 & 1) != 0);
                  } else {
                     com.spire.presentation.packages.sprjkr recoveredValue39 = com.spire.presentation.packages.sprjkr.spr_u2019_;
                     if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue39))) {
                        com.spire.presentation.packages.sprjkr recoveredValue40 = com.spire.presentation.packages.sprjkr.spr_u2021_;
                        if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue40))) {
                           com.spire.presentation.packages.sprjkr recoveredValue41 = com.spire.presentation.packages.sprjkr.spr_u00AE_;
                           if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue41))) {
                              return ((1 & 1) != 0);
                           } else {
                              com.spire.presentation.packages.sprclr recoveredValue42 = ((com.spire.presentation.packages.sprair)(recoveredValue38)).spr_u00A9_;
                              com.spire.presentation.packages.sprclr recoveredValue43 = com.spire.presentation.packages.sprclr.spr_u00B6_;
                              if (!(((java.lang.Object)(recoveredValue42)) == ((java.lang.Object)(recoveredValue43)))) {
                                 return ((0 & 1) != 0);
                              }
                              return ((1 & 1) != 0);
                           }
                        } else {
                           com.spire.presentation.packages.sprclr recoveredValue44 = ((com.spire.presentation.packages.sprair)(recoveredValue38)).spr_u00A9_;
                           com.spire.presentation.packages.sprclr recoveredValue45 = com.spire.presentation.packages.sprclr.spr_u2020_;
                           if (!(((java.lang.Object)(recoveredValue44)) == ((java.lang.Object)(recoveredValue45)))) {
                              return ((0 & 1) != 0);
                           }
                           com.spire.presentation.packages.sprjkr recoveredValue46 = com.spire.presentation.packages.sprjkr.spr_u00AE_;
                           if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue46))) {
                              return ((1 & 1) != 0);
                           } else {
                              com.spire.presentation.packages.sprclr recoveredValue47 = ((com.spire.presentation.packages.sprair)(recoveredValue38)).spr_u00A9_;
                              com.spire.presentation.packages.sprclr recoveredValue48 = com.spire.presentation.packages.sprclr.spr_u00B6_;
                              if (!(((java.lang.Object)(recoveredValue47)) == ((java.lang.Object)(recoveredValue48)))) {
                                 return ((0 & 1) != 0);
                              }
                              return ((1 & 1) != 0);
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprclr recoveredValue49 = ((com.spire.presentation.packages.sprair)(recoveredValue38)).spr_u00A9_;
                        com.spire.presentation.packages.sprclr recoveredValue50 = com.spire.presentation.packages.sprclr.spr_u201D_;
                        if (!(((java.lang.Object)(recoveredValue49)) == ((java.lang.Object)(recoveredValue50)))) {
                           return ((0 & 1) != 0);
                        }
                        com.spire.presentation.packages.sprjkr recoveredValue51 = com.spire.presentation.packages.sprjkr.spr_u2021_;
                        if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue51))) {
                           com.spire.presentation.packages.sprjkr recoveredValue52 = com.spire.presentation.packages.sprjkr.spr_u00AE_;
                           if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue52))) {
                              return ((1 & 1) != 0);
                           } else {
                              com.spire.presentation.packages.sprclr recoveredValue53 = ((com.spire.presentation.packages.sprair)(recoveredValue38)).spr_u00A9_;
                              com.spire.presentation.packages.sprclr recoveredValue54 = com.spire.presentation.packages.sprclr.spr_u00B6_;
                              if (!(((java.lang.Object)(recoveredValue53)) == ((java.lang.Object)(recoveredValue54)))) {
                                 return ((0 & 1) != 0);
                              }
                              return ((1 & 1) != 0);
                           }
                        } else {
                           com.spire.presentation.packages.sprclr recoveredValue55 = ((com.spire.presentation.packages.sprair)(recoveredValue38)).spr_u00A9_;
                           com.spire.presentation.packages.sprclr recoveredValue56 = com.spire.presentation.packages.sprclr.spr_u2020_;
                           if (!(((java.lang.Object)(recoveredValue55)) == ((java.lang.Object)(recoveredValue56)))) {
                              return ((0 & 1) != 0);
                           }
                           com.spire.presentation.packages.sprjkr recoveredValue57 = com.spire.presentation.packages.sprjkr.spr_u00AE_;
                           if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue57))) {
                              return ((1 & 1) != 0);
                           } else {
                              com.spire.presentation.packages.sprclr recoveredValue58 = ((com.spire.presentation.packages.sprair)(recoveredValue38)).spr_u00A9_;
                              com.spire.presentation.packages.sprclr recoveredValue59 = com.spire.presentation.packages.sprclr.spr_u00B6_;
                              if (!(((java.lang.Object)(recoveredValue58)) == ((java.lang.Object)(recoveredValue59)))) {
                                 return ((0 & 1) != 0);
                              }
                              return ((1 & 1) != 0);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u251E__u2540_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) throws com.spire.presentation.AppException, com.spire.presentation.DocumentEditException {
      this.spr_u233C__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.packages.spruxq recoveredValue1 = new com.spire.presentation.packages.spruxq();
      com.spire.presentation.packages.spruxq recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprzmr recoveredValue3 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u201D_;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprzmr)(recoveredValue3)).spr_u2013_;
      com.spire.presentation.packages.sprjkr recoveredValue5 = com.spire.presentation.packages.sprjkr.spr_u2031_;
      com.spire.presentation.packages.sprtgr recoveredValue6 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2046_;
      com.spire.presentation.packages.sprair recoveredValue7 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2581__u253F_((java.lang.String)(recoveredValue4), (com.spire.presentation.packages.sprjkr)(recoveredValue5), (com.spire.presentation.packages.sprtgr)(recoveredValue6));
      com.spire.presentation.packages.sprckr recoveredValue8 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u252B__u253F_((com.spire.presentation.packages.sprair)(recoveredValue7));
      com.spire.presentation.packages.sprckr recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.spruxq recoveredValue15;
      joinrecoveredValue10: {
if (recoveredValue8 == null) {
         recoveredValue15 = (com.spire.presentation.packages.spruxq)(recoveredValue2);
         break joinrecoveredValue10;
      } else {
         com.spire.presentation.packages.spruxq recoveredValue12 = ((com.spire.presentation.packages.sprckr)(recoveredValue9)).spr_u00B6_;
         com.spire.presentation.packages.spruxq recoveredValue13 = recoveredValue12;
         recoveredValue15 = (com.spire.presentation.packages.spruxq)(recoveredValue13);
         break joinrecoveredValue10;
      }
      }
      java.util.Iterator recoveredValue16 = ((java.lang.Iterable)(recoveredValue15)).iterator();
      java.util.Iterator recoveredValue17 = recoveredValue16;
      java.util.Iterator recoveredValue18 = (java.util.Iterator)(recoveredValue16);
      looprecoveredValue19: while (true) {
         boolean recoveredValue20 = ((java.util.Iterator)(recoveredValue18)).hasNext();
         if ((recoveredValue20 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprwvn recoveredValue21 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
            com.spire.presentation.packages.sprwvn recoveredValue22 = recoveredValue21;
            com.spire.presentation.packages.sprvnr recoveredValue23 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
            com.spire.presentation.packages.sprwlr recoveredValue24 = (com.spire.presentation.packages.sprwlr)((java.lang.Object)(recoveredValue23));
            com.spire.presentation.packages.sprwlr recoveredValue25 = recoveredValue24;
            float recoveredValue26 = ((com.spire.presentation.packages.sprvnr)(recoveredValue24)).spr_u2020_;
            float recoveredValue27 = ((com.spire.presentation.packages.sprvnr)(recoveredValue24)).spr_u201D_;
            int recoveredValue28 = (recoveredValue26 > recoveredValue27 ? 1 : recoveredValue26 == recoveredValue27 ? 0 : -1);
            float recoveredValue34;
            joinrecoveredValue29: {
      if (recoveredValue28 < 0) {
               float recoveredValue30 = ((com.spire.presentation.packages.sprvnr)(recoveredValue25)).spr_u2020_;
               recoveredValue34 = (float)(recoveredValue30);
               break joinrecoveredValue29;
            } else {
               float recoveredValue32 = ((com.spire.presentation.packages.sprvnr)(recoveredValue25)).spr_u201D_;
               recoveredValue34 = (float)(recoveredValue32);
               break joinrecoveredValue29;
            }
            }
            float recoveredValue35 = recoveredValue34;
            java.lang.String recoveredValue36 = "o&f\fl";
            java.lang.String recoveredValue37 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue36));
            java.lang.String recoveredValue38 = ((com.spire.presentation.packages.sprwlr)(recoveredValue25)).spr_u00B6_;
            boolean recoveredValue39 = ((java.lang.String)(recoveredValue37)).equals((java.lang.Object)(recoveredValue38));
            boolean recoveredValue40 = recoveredValue39;
            int recoveredValue41 = ((com.spire.presentation.packages.sprwvn)(recoveredValue22)).size();
            int recoveredValue42 = (recoveredValue41 + 1);
            int recoveredValue43 = (recoveredValue42 / 2);
            int recoveredValue44 = recoveredValue43;
            float recoveredValue59;
            joinrecoveredValue45: {
      if ((recoveredValue40 ? 1 : 0) == 0) {
               int recoveredValue46 = ((com.spire.presentation.packages.sprwlr)(recoveredValue25)).spr_u2122_;
               float recoveredValue47 = (float)(recoveredValue46);
               float recoveredValue48 = (float)(recoveredValue44);
               float recoveredValue49 = (recoveredValue47 / recoveredValue48);
               float recoveredValue50 = recoveredValue49;
               recoveredValue59 = (float)(recoveredValue50);
               break joinrecoveredValue45;
            } else {
               int recoveredValue52 = ((com.spire.presentation.packages.sprwlr)(recoveredValue25)).spr_u2122_;
               float recoveredValue53 = (float)(recoveredValue52);
               int recoveredValue54 = (recoveredValue44 - 1);
               float recoveredValue55 = (float)(recoveredValue54);
               float recoveredValue56 = (recoveredValue53 / recoveredValue55);
               float recoveredValue57 = recoveredValue56;
               recoveredValue59 = (float)(recoveredValue57);
               break joinrecoveredValue45;
            }
            }
            float recoveredValue60 = 50.0F;
            double recoveredValue61 = (double)(50.0F);
            double recoveredValue62 = (recoveredValue61 * 1.5D);
            double recoveredValue63 = (double)(recoveredValue59);
            double recoveredValue64 = (recoveredValue63 * 3.141592653589793D);
            double recoveredValue65 = (recoveredValue64 / 360.0D);
            double recoveredValue66 = java.lang.Math.sin((double)(recoveredValue65));
            double recoveredValue67 = (recoveredValue62 / recoveredValue66);
            float recoveredValue68 = (float)(recoveredValue67);
            float recoveredValue69 = recoveredValue68;
            float recoveredValue70 = ((com.spire.presentation.packages.sprvnr)(recoveredValue25)).spr_u2031_;
            float recoveredValue71 = (recoveredValue70 + recoveredValue69);
            float recoveredValue72 = (recoveredValue71 + recoveredValue60);
            float recoveredValue73 = recoveredValue72;
            float recoveredValue74 = ((com.spire.presentation.packages.sprvnr)(recoveredValue25)).spr_u203C_;
            float recoveredValue75 = (recoveredValue74 + recoveredValue69);
            float recoveredValue76 = (recoveredValue75 + recoveredValue60);
            float recoveredValue77 = recoveredValue76;
            int recoveredValue81;
            joinrecoveredValue78: {
      if ((recoveredValue40 ? 1 : 0) == 0) {
               recoveredValue81 = (int)(0);
               break joinrecoveredValue78;
            } else {
               recoveredValue81 = (int)(-1);
               break joinrecoveredValue78;
            }
            }
            int recoveredValue82 = recoveredValue81;
            float recoveredValue83 = 0.0F;
            com.spire.presentation.packages.sprsuja recoveredValue85 = new com.spire.presentation.packages.sprsuja();
            com.spire.presentation.packages.sprsuja recoveredValue86 = recoveredValue85;
            com.spire.presentation.packages.sprsuja recoveredValue88 = new com.spire.presentation.packages.sprsuja();
            com.spire.presentation.packages.sprsuja recoveredValue89 = recoveredValue88;
            com.spire.presentation.packages.sprsuja recoveredValue91 = new com.spire.presentation.packages.sprsuja();
            com.spire.presentation.packages.sprsuja recoveredValue92 = recoveredValue91;
            java.lang.Object recoveredValue93 = null;
            int recoveredValue94 = 0;
            int recoveredValue95 = (int)(recoveredValue82);
            float recoveredValue96 = (float)(recoveredValue83);
            com.spire.presentation.packages.sprsuja recoveredValue97 = (com.spire.presentation.packages.sprsuja)(recoveredValue86);
            com.spire.presentation.packages.sprsuja recoveredValue98 = (com.spire.presentation.packages.sprsuja)(recoveredValue89);
            com.spire.presentation.packages.sprsuja recoveredValue99 = (com.spire.presentation.packages.sprsuja)(recoveredValue92);
            com.spire.presentation.ShapeNode recoveredValue100 = (com.spire.presentation.ShapeNode)((com.spire.presentation.ShapeNode)(recoveredValue93));
            int recoveredValue101 = (int)(recoveredValue94);
            int recoveredValue102 = (int)(0);
            looprecoveredValue103: while (true) {
               int recoveredValue104 = ((com.spire.presentation.packages.sprwvn)(recoveredValue22)).size();
               if (recoveredValue102 >= recoveredValue104) {
                  this.spr_u2512__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
                  int recoveredValue105 = 0;
                  int recoveredValue106 = (int)(recoveredValue105);
                  int recoveredValue107 = (int)(0);
                  looprecoveredValue108: while (true) {
                     int recoveredValue109 = ((com.spire.presentation.packages.sprwvn)(recoveredValue22)).size();
                     if (recoveredValue107 >= recoveredValue109) {
                        return;
                     } else {
                        java.lang.Object recoveredValue110 = ((com.spire.presentation.packages.sprwvn)(recoveredValue22)).get((int)(recoveredValue106));
                        com.spire.presentation.packages.sprair recoveredValue111 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue110));
                        com.spire.presentation.packages.sprair recoveredValue112 = recoveredValue111;
                        ((com.spire.presentation.packages.sprair)(recoveredValue112)).spr_u00B6_ = arg1;
                        int recoveredValue113 = recoveredValue106 + (1);
                        ((com.spire.presentation.packages.sprekr)(this)).spr_u2528__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue112), (boolean)(((0 & 1) != 0)));
                        int recoveredValue114 = (int)(recoveredValue113);
                        int recoveredValue115 = (int)(recoveredValue113);
                        recoveredValue106 = recoveredValue114;
                        recoveredValue107 = recoveredValue115;
                        continue looprecoveredValue108;
                     }
                  }
               } else {
                  java.lang.Object recoveredValue116 = ((com.spire.presentation.packages.sprwvn)(recoveredValue22)).get((int)(recoveredValue101));
                  com.spire.presentation.packages.sprair recoveredValue117 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue116));
                  com.spire.presentation.Shape recoveredValue118 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue117));
                  com.spire.presentation.Shape recoveredValue119 = recoveredValue118;
                  java.lang.StringBuilder recoveredValue121 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue122 = "\"l~)1\u0006?\u0011;E\r\r?\u0015;E}";
                  java.lang.String recoveredValue123 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue122));
                  java.lang.StringBuilder recoveredValue124 = ((java.lang.StringBuilder)(recoveredValue121)).insert((int)(0), (java.lang.String)(recoveredValue123));
                  java.lang.StringBuilder recoveredValue125 = ((java.lang.StringBuilder)(recoveredValue124)).append((int)(recoveredValue101));
                  java.lang.String recoveredValue126 = "HR";
                  java.lang.String recoveredValue127 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue126));
                  java.lang.StringBuilder recoveredValue128 = ((java.lang.StringBuilder)(recoveredValue125)).append((java.lang.String)(recoveredValue127));
                  java.lang.String recoveredValue129 = ((java.lang.StringBuilder)(recoveredValue128)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue129));
                  boolean recoveredValue130 = ((java.lang.Object)(recoveredValue119) instanceof com.spire.presentation.ShapeNode);
                  joinrecoveredValue131: {
            if ((recoveredValue130 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue131;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue133 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue119));
                     com.spire.presentation.ShapeNode recoveredValue134 = recoveredValue133;
                     java.lang.StringBuilder recoveredValue136 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue137 = " ";
                     java.lang.StringBuilder recoveredValue138 = ((java.lang.StringBuilder)(recoveredValue136)).insert((int)(0), (java.lang.String)(recoveredValue137));
                     com.spire.presentation.ShapeType recoveredValue139 = ((com.spire.presentation.ShapeNode)(recoveredValue134)).getShapeType();
                     java.lang.StringBuilder recoveredValue140 = ((java.lang.StringBuilder)(recoveredValue138)).append((java.lang.Object)(recoveredValue139));
                     java.lang.String recoveredValue141 = " ";
                     java.lang.StringBuilder recoveredValue142 = ((java.lang.StringBuilder)(recoveredValue140)).append((java.lang.String)(recoveredValue141));
                     java.lang.String recoveredValue143 = ((java.lang.StringBuilder)(recoveredValue142)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue143));
                     
                     break joinrecoveredValue131;
                  }
                  }
                  float recoveredValue145 = (recoveredValue60 * 2.0F);
                  ((com.spire.presentation.Shape)(recoveredValue119)).setWidth((float)(recoveredValue145));
                  float recoveredValue146 = (recoveredValue60 * 2.0F);
                  ((com.spire.presentation.Shape)(recoveredValue119)).setHeight((float)(recoveredValue146));
                  int recoveredValue147 = (recoveredValue101 % 2);
                  int recoveredValue526;
                  float recoveredValue527;
                  com.spire.presentation.packages.sprsuja recoveredValue528;
                  com.spire.presentation.packages.sprsuja recoveredValue529;
                  com.spire.presentation.packages.sprsuja recoveredValue530;
                  com.spire.presentation.ShapeNode recoveredValue531;
                  joinrecoveredValue148: {
            if (recoveredValue147 != 0) {
                     com.spire.presentation.ShapeNode recoveredValue149 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue119));
                     com.spire.presentation.ShapeNode recoveredValue150 = recoveredValue149;
                     recoveredValue526 = (int)(recoveredValue95);
            recoveredValue527 = (float)(recoveredValue96);
            recoveredValue528 = (com.spire.presentation.packages.sprsuja)(recoveredValue97);
            recoveredValue529 = (com.spire.presentation.packages.sprsuja)(recoveredValue98);
            recoveredValue530 = (com.spire.presentation.packages.sprsuja)(recoveredValue99);
            recoveredValue531 = (com.spire.presentation.ShapeNode)(recoveredValue150);
                     break joinrecoveredValue148;
                  } else {
                     float recoveredValue516;
                     com.spire.presentation.packages.sprsuja recoveredValue517;
                     com.spire.presentation.packages.sprsuja recoveredValue518;
                     com.spire.presentation.packages.sprsuja recoveredValue519;
                     float recoveredValue520;
                     float recoveredValue521;
                     joinrecoveredValue152: {
               if (recoveredValue95 >= 0) {
                        float recoveredValue153 = (float)(recoveredValue95);
                        float recoveredValue154 = (recoveredValue153 * recoveredValue59);
                        int recoveredValue155 = ((com.spire.presentation.packages.sprwlr)(recoveredValue25)).spr_u2019_;
                        float recoveredValue156 = (float)(recoveredValue155);
                        float recoveredValue157 = (recoveredValue154 + recoveredValue156);
                        double recoveredValue158 = (double)(recoveredValue157);
                        double recoveredValue159 = (3.141592653589793D * recoveredValue158);
                        double recoveredValue160 = (recoveredValue159 / 180.0D);
                        double recoveredValue161 = recoveredValue160;
                        com.spire.presentation.packages.sprsuja recoveredValue171 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)(recoveredValue69)) * (java.lang.Math.sin((double)(recoveredValue161)))))))), (float)(((float)(((((double)(recoveredValue69)) * (java.lang.Math.cos((double)(recoveredValue161)))))))));
                        com.spire.presentation.packages.sprsuja recoveredValue172 = recoveredValue171;
                        float recoveredValue173 = ((com.spire.presentation.packages.sprsuja)(recoveredValue172)).spr_u2546__uFEFF__u2014_();
                        float recoveredValue174 = (recoveredValue73 + recoveredValue173);
                        float recoveredValue175 = (recoveredValue174 - recoveredValue60);
                        float recoveredValue176 = recoveredValue175;
                        float recoveredValue177 = ((com.spire.presentation.packages.sprsuja)(recoveredValue172)).spr_u3181_();
                        float recoveredValue178 = (recoveredValue77 - recoveredValue177);
                        float recoveredValue179 = (recoveredValue178 - recoveredValue60);
                        float recoveredValue180 = recoveredValue179;
                        com.spire.presentation.packages.sprsuja recoveredValue184 = new com.spire.presentation.packages.sprsuja((float)(((recoveredValue176 + recoveredValue60))), (float)(((recoveredValue180 + recoveredValue60))));
                        com.spire.presentation.packages.sprsuja recoveredValue185 = recoveredValue184;
                        com.spire.presentation.packages.sprsuja recoveredValue194;
                        joinrecoveredValue186: {
                  if (recoveredValue95 != 0) {
                           recoveredValue194 = (com.spire.presentation.packages.sprsuja)(recoveredValue97);
                           break joinrecoveredValue186;
                        } else {
                           com.spire.presentation.packages.sprsuja recoveredValue191 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue185)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue185)).spr_u3181_())));
                           com.spire.presentation.packages.sprsuja recoveredValue192 = recoveredValue191;
                           recoveredValue194 = (com.spire.presentation.packages.sprsuja)(recoveredValue192);
                           break joinrecoveredValue186;
                        }
                        }
                        joinrecoveredValue195: {
                  if (recoveredValue100 == null) {
                           
                           break joinrecoveredValue195;
                        } else {
                           float recoveredValue197 = ((com.spire.presentation.packages.sprsuja)(recoveredValue185)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue198 = ((com.spire.presentation.packages.sprsuja)(recoveredValue98)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue199 = (recoveredValue197 - recoveredValue198);
                           float recoveredValue200 = recoveredValue199;
                           float recoveredValue201 = ((com.spire.presentation.packages.sprsuja)(recoveredValue185)).spr_u3181_();
                           float recoveredValue202 = ((com.spire.presentation.packages.sprsuja)(recoveredValue98)).spr_u3181_();
                           float recoveredValue203 = (recoveredValue201 - recoveredValue202);
                           float recoveredValue204 = recoveredValue203;
                           float recoveredValue205 = (recoveredValue200 * recoveredValue200);
                           float recoveredValue206 = (recoveredValue204 * recoveredValue204);
                           float recoveredValue207 = (recoveredValue205 + recoveredValue206);
                           double recoveredValue208 = (double)(recoveredValue207);
                           double recoveredValue209 = java.lang.Math.sqrt((double)(recoveredValue208));
                           float recoveredValue210 = (float)(recoveredValue209);
                           float recoveredValue211 = recoveredValue210;
                           java.lang.StringBuilder recoveredValue213 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue214 = "M\u001a\f-\u0011?\u000b=\u0000~X~";
                           java.lang.String recoveredValue215 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue214));
                           java.lang.StringBuilder recoveredValue216 = ((java.lang.StringBuilder)(recoveredValue213)).insert((int)(0), (java.lang.String)(recoveredValue215));
                           java.lang.StringBuilder recoveredValue217 = ((java.lang.StringBuilder)(recoveredValue216)).append((float)(recoveredValue211));
                           java.lang.String recoveredValue218 = ")";
                           java.lang.StringBuilder recoveredValue219 = ((java.lang.StringBuilder)(recoveredValue217)).append((java.lang.String)(recoveredValue218));
                           java.lang.String recoveredValue220 = ((java.lang.StringBuilder)(recoveredValue219)).toString();
                           com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue220));
                           if (recoveredValue44 <= 2) {
                              int recoveredValue221 = (recoveredValue96 > recoveredValue60 ? 1 : recoveredValue96 == recoveredValue60 ? 0 : -1);
                              com.spire.presentation.packages.sprsuja recoveredValue418;
                              com.spire.presentation.packages.sprsuja recoveredValue419;
                              joinrecoveredValue222: {
                        if (recoveredValue221 != 0) {
                                 double recoveredValue223 = (double)(recoveredValue96);
                                 double recoveredValue224 = recoveredValue223;
                                 double recoveredValue225 = (double)(recoveredValue60);
                                 double recoveredValue226 = recoveredValue225;
                                 com.spire.presentation.packages.sprsuja recoveredValue230 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue98)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue98)).spr_u3181_())));
                                 com.spire.presentation.packages.sprsuja recoveredValue231 = recoveredValue230;
                                 com.spire.presentation.packages.sprsuja recoveredValue235 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue185)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue185)).spr_u3181_())));
                                 com.spire.presentation.packages.sprsuja recoveredValue236 = recoveredValue235;
                                 int recoveredValue237 = (recoveredValue96 > recoveredValue60 ? 1 : recoveredValue96 == recoveredValue60 ? 0 : -1);
                                 double recoveredValue255;
                                 double recoveredValue256;
                                 com.spire.presentation.packages.sprsuja recoveredValue257;
                                 com.spire.presentation.packages.sprsuja recoveredValue258;
                                 joinrecoveredValue238: {
                           if (recoveredValue237 <= 0) {
                                    recoveredValue255 = (double)(recoveredValue224);
                           recoveredValue256 = (double)(recoveredValue226);
                           recoveredValue257 = (com.spire.presentation.packages.sprsuja)(recoveredValue231);
                           recoveredValue258 = (com.spire.presentation.packages.sprsuja)(recoveredValue236);
                                    break joinrecoveredValue238;
                                 } else {
                                    double recoveredValue240 = (double)(recoveredValue60);
                                    double recoveredValue241 = recoveredValue240;
                                    double recoveredValue242 = (double)(recoveredValue96);
                                    double recoveredValue243 = recoveredValue242;
                                    com.spire.presentation.packages.sprsuja recoveredValue247 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue185)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue185)).spr_u3181_())));
                                    com.spire.presentation.packages.sprsuja recoveredValue248 = recoveredValue247;
                                    com.spire.presentation.packages.sprsuja recoveredValue252 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue98)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue98)).spr_u3181_())));
                                    com.spire.presentation.packages.sprsuja recoveredValue253 = recoveredValue252;
                                    recoveredValue255 = (double)(recoveredValue241);
                           recoveredValue256 = (double)(recoveredValue243);
                           recoveredValue257 = (com.spire.presentation.packages.sprsuja)(recoveredValue248);
                           recoveredValue258 = (com.spire.presentation.packages.sprsuja)(recoveredValue253);
                                    break joinrecoveredValue238;
                                 }
                                 }
                                 double recoveredValue259 = (recoveredValue256 - recoveredValue255);
                                 double recoveredValue260 = recoveredValue259;
                                 double recoveredValue261 = (recoveredValue259 * recoveredValue259);
                                 double recoveredValue262 = (double)(recoveredValue211);
                                 double recoveredValue263 = (recoveredValue261 / recoveredValue262);
                                 double recoveredValue264 = recoveredValue263;
                                 double recoveredValue265 = (double)(recoveredValue211);
                                 double recoveredValue266 = (recoveredValue265 - recoveredValue264);
                                 double recoveredValue267 = recoveredValue266;
                                 double recoveredValue268 = (recoveredValue260 * recoveredValue260);
                                 double recoveredValue269 = (recoveredValue264 * recoveredValue264);
                                 double recoveredValue270 = (recoveredValue268 - recoveredValue269);
                                 double recoveredValue271 = java.lang.Math.sqrt((double)(recoveredValue270));
                                 double recoveredValue272 = recoveredValue271;
                                 com.spire.presentation.packages.sprsuja recoveredValue296 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue257)).spr_u2546__uFEFF__u2014_()))) + ((((((double)((((((com.spire.presentation.packages.sprsuja)(recoveredValue258)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue257)).spr_u2546__uFEFF__u2014_()))))) * recoveredValue267)) / ((double)(recoveredValue211))))))))), (float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue257)).spr_u3181_()))) + ((((((double)((((((com.spire.presentation.packages.sprsuja)(recoveredValue258)).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue257)).spr_u3181_()))))) * recoveredValue267)) / ((double)(recoveredValue211))))))))));
                                 com.spire.presentation.packages.sprsuja recoveredValue297 = recoveredValue296;
                                 com.spire.presentation.packages.sprsuja recoveredValue323 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)((((((com.spire.presentation.packages.sprsuja)(recoveredValue297)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue258)).spr_u2546__uFEFF__u2014_()))))) - ((((((double)((((((com.spire.presentation.packages.sprsuja)(recoveredValue297)).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue258)).spr_u3181_()))))) * recoveredValue272)) / recoveredValue264))))))), (float)(((float)(((((double)((((((com.spire.presentation.packages.sprsuja)(recoveredValue297)).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue258)).spr_u3181_()))))) + ((((((double)((((((com.spire.presentation.packages.sprsuja)(recoveredValue297)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue258)).spr_u2546__uFEFF__u2014_()))))) * recoveredValue272)) / recoveredValue264))))))));
                                 com.spire.presentation.packages.sprsuja recoveredValue324 = recoveredValue323;
                                 com.spire.presentation.packages.sprsuja recoveredValue350 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)((((((com.spire.presentation.packages.sprsuja)(recoveredValue297)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue258)).spr_u2546__uFEFF__u2014_()))))) + ((((((double)((((((com.spire.presentation.packages.sprsuja)(recoveredValue297)).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue258)).spr_u3181_()))))) * recoveredValue272)) / recoveredValue264))))))), (float)(((float)(((((double)((((((com.spire.presentation.packages.sprsuja)(recoveredValue297)).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue258)).spr_u3181_()))))) - ((((((double)((((((com.spire.presentation.packages.sprsuja)(recoveredValue297)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue258)).spr_u2546__uFEFF__u2014_()))))) * recoveredValue272)) / recoveredValue264))))))));
                                 com.spire.presentation.packages.sprsuja recoveredValue351 = recoveredValue350;
                                 com.spire.presentation.packages.sprsuja recoveredValue369 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue257)).spr_u2546__uFEFF__u2014_()))) + ((((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue324)).spr_u2546__uFEFF__u2014_()))) * recoveredValue255)) / recoveredValue260))))))), (float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue257)).spr_u3181_()))) + ((((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue324)).spr_u3181_()))) * recoveredValue255)) / recoveredValue260))))))));
                                 com.spire.presentation.packages.sprsuja recoveredValue370 = recoveredValue369;
                                 com.spire.presentation.packages.sprsuja recoveredValue388 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue258)).spr_u2546__uFEFF__u2014_()))) + ((((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue324)).spr_u2546__uFEFF__u2014_()))) * recoveredValue256)) / recoveredValue260))))))), (float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue258)).spr_u3181_()))) + ((((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue324)).spr_u3181_()))) * recoveredValue256)) / recoveredValue260))))))));
                                 com.spire.presentation.packages.sprsuja recoveredValue389 = recoveredValue388;
                                 recoveredValue418 = (com.spire.presentation.packages.sprsuja)(recoveredValue370);
                        recoveredValue419 = (com.spire.presentation.packages.sprsuja)(recoveredValue389);
                                 break joinrecoveredValue222;
                              } else {
                                 com.spire.presentation.packages.sprsuja recoveredValue397 = new com.spire.presentation.packages.sprsuja((float)((((((-(recoveredValue204)) * recoveredValue60)) / recoveredValue211))), (float)(((((recoveredValue200 * recoveredValue60)) / recoveredValue211))));
                                 com.spire.presentation.packages.sprsuja recoveredValue398 = recoveredValue397;
                                 com.spire.presentation.packages.sprsuja recoveredValue406 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue98)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue398)).spr_u2546__uFEFF__u2014_())))), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue98)).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue398)).spr_u3181_())))));
                                 com.spire.presentation.packages.sprsuja recoveredValue407 = recoveredValue406;
                                 com.spire.presentation.packages.sprsuja recoveredValue415 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue185)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue398)).spr_u2546__uFEFF__u2014_())))), (float)((((((com.spire.presentation.packages.sprsuja)(recoveredValue185)).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)(recoveredValue398)).spr_u3181_())))));
                                 com.spire.presentation.packages.sprsuja recoveredValue416 = recoveredValue415;
                                 recoveredValue418 = (com.spire.presentation.packages.sprsuja)(recoveredValue407);
                        recoveredValue419 = (com.spire.presentation.packages.sprsuja)(recoveredValue416);
                                 break joinrecoveredValue222;
                              }
                              }
                              com.spire.presentation.ShapeType recoveredValue420 = ((com.spire.presentation.ShapeNode)(recoveredValue100)).getShapeType();
                              com.spire.presentation.ShapeType recoveredValue421 = com.spire.presentation.ShapeType.NONE;
                              joinrecoveredValue422: {
                        if (((java.lang.Object)(recoveredValue420)) != ((java.lang.Object)(recoveredValue421))) {
                                 
                                 break joinrecoveredValue422;
                              } else {
                                 com.spire.presentation.ShapeType recoveredValue424 = com.spire.presentation.ShapeType.RIGHT_ARROW;
                                 ((com.spire.presentation.ShapeNode)(recoveredValue100)).setShapeType((com.spire.presentation.ShapeType)(recoveredValue424));
                                 
                                 break joinrecoveredValue422;
                              }
                              }
                              float recoveredValue426 = ((com.spire.presentation.packages.sprsuja)(recoveredValue419)).spr_u2546__uFEFF__u2014_();
                              float recoveredValue427 = ((com.spire.presentation.packages.sprsuja)(recoveredValue418)).spr_u2546__uFEFF__u2014_();
                              float recoveredValue428 = (recoveredValue426 - recoveredValue427);
                              float recoveredValue429 = recoveredValue428;
                              float recoveredValue430 = ((com.spire.presentation.packages.sprsuja)(recoveredValue419)).spr_u3181_();
                              float recoveredValue431 = ((com.spire.presentation.packages.sprsuja)(recoveredValue418)).spr_u3181_();
                              float recoveredValue432 = (recoveredValue430 - recoveredValue431);
                              float recoveredValue433 = recoveredValue432;
                              float recoveredValue434 = (recoveredValue429 * recoveredValue429);
                              float recoveredValue435 = (recoveredValue433 * recoveredValue433);
                              float recoveredValue436 = (recoveredValue434 + recoveredValue435);
                              double recoveredValue437 = (double)(recoveredValue436);
                              double recoveredValue438 = java.lang.Math.sqrt((double)(recoveredValue437));
                              float recoveredValue439 = (float)(recoveredValue438);
                              float recoveredValue440 = recoveredValue439;
                              float recoveredValue441 = (recoveredValue440 * 2.0F);
                              float recoveredValue442 = (recoveredValue441 / 5.0F);
                              ((com.spire.presentation.ShapeNode)(recoveredValue100)).setWidth((float)(recoveredValue442));
                              ((com.spire.presentation.ShapeNode)(recoveredValue100)).setHeight((float)(40.0F));
                              float recoveredValue443 = ((com.spire.presentation.packages.sprsuja)(recoveredValue418)).spr_u2546__uFEFF__u2014_();
                              float recoveredValue444 = ((com.spire.presentation.ShapeNode)(recoveredValue100)).getWidth();
                              float recoveredValue445 = (recoveredValue444 / 2.0F);
                              float recoveredValue446 = (recoveredValue443 - recoveredValue445);
                              float recoveredValue447 = (recoveredValue429 / 2.0F);
                              float recoveredValue448 = (recoveredValue446 + recoveredValue447);
                              double recoveredValue449 = (double)(recoveredValue448);
                              ((com.spire.presentation.ShapeNode)(recoveredValue100)).setLeft((double)(recoveredValue449));
                              float recoveredValue450 = ((com.spire.presentation.packages.sprsuja)(recoveredValue418)).spr_u3181_();
                              float recoveredValue451 = ((com.spire.presentation.ShapeNode)(recoveredValue100)).getHeight();
                              float recoveredValue452 = (recoveredValue451 / 2.0F);
                              float recoveredValue453 = (recoveredValue450 - recoveredValue452);
                              float recoveredValue454 = (recoveredValue433 / 2.0F);
                              float recoveredValue455 = (recoveredValue453 + recoveredValue454);
                              double recoveredValue456 = (double)(recoveredValue455);
                              ((com.spire.presentation.ShapeNode)(recoveredValue100)).setTop((double)(recoveredValue456));
                              double recoveredValue457 = (double)(recoveredValue433);
                              double recoveredValue458 = (double)(recoveredValue429);
                              double recoveredValue459 = java.lang.Math.atan2((double)(recoveredValue457), (double)(recoveredValue458));
                              double recoveredValue460 = (180.0D * recoveredValue459);
                              double recoveredValue461 = (recoveredValue460 / 3.141592653589793D);
                              float recoveredValue462 = (float)(recoveredValue461);
                              ((com.spire.presentation.ShapeNode)(recoveredValue100)).setRotation((float)(recoveredValue462));
                              com.spire.presentation.TextLineFormat recoveredValue463 = ((com.spire.presentation.ShapeNode)(recoveredValue100)).getLine();
                              ((com.spire.presentation.TextLineFormat)(recoveredValue463)).setWidth((double)(2.0D));
                              
                              break joinrecoveredValue195;
                           } else {
                              float recoveredValue465 = (recoveredValue211 - recoveredValue60);
                              float recoveredValue466 = (recoveredValue465 - recoveredValue96);
                              float recoveredValue467 = recoveredValue466;
                              float recoveredValue468 = (recoveredValue467 / 2.0F);
                              float recoveredValue469 = (recoveredValue96 + recoveredValue468);
                              float recoveredValue470 = recoveredValue469;
                              float recoveredValue471 = (recoveredValue467 * 3.0F);
                              float recoveredValue472 = (recoveredValue471 / 4.0F);
                              ((com.spire.presentation.ShapeNode)(recoveredValue100)).setWidth((float)(recoveredValue472));
                              ((com.spire.presentation.ShapeNode)(recoveredValue100)).setHeight((float)(40.0F));
                              float recoveredValue473 = ((com.spire.presentation.ShapeNode)(recoveredValue100)).getWidth();
                              float recoveredValue474 = -(recoveredValue473);
                              float recoveredValue475 = (recoveredValue474 / 2.0F);
                              float recoveredValue476 = ((com.spire.presentation.packages.sprsuja)(recoveredValue98)).spr_u2546__uFEFF__u2014_();
                              float recoveredValue477 = (recoveredValue475 + recoveredValue476);
                              float recoveredValue478 = (recoveredValue200 * recoveredValue470);
                              float recoveredValue479 = (recoveredValue478 / recoveredValue211);
                              float recoveredValue480 = (recoveredValue477 + recoveredValue479);
                              double recoveredValue481 = (double)(recoveredValue480);
                              ((com.spire.presentation.ShapeNode)(recoveredValue100)).setLeft((double)(recoveredValue481));
                              float recoveredValue482 = ((com.spire.presentation.ShapeNode)(recoveredValue100)).getHeight();
                              float recoveredValue483 = -(recoveredValue482);
                              float recoveredValue484 = (recoveredValue483 / 2.0F);
                              float recoveredValue485 = ((com.spire.presentation.packages.sprsuja)(recoveredValue98)).spr_u3181_();
                              float recoveredValue486 = (recoveredValue484 + recoveredValue485);
                              float recoveredValue487 = (recoveredValue204 * recoveredValue470);
                              float recoveredValue488 = (recoveredValue487 / recoveredValue211);
                              float recoveredValue489 = (recoveredValue486 + recoveredValue488);
                              double recoveredValue490 = (double)(recoveredValue489);
                              ((com.spire.presentation.ShapeNode)(recoveredValue100)).setTop((double)(recoveredValue490));
                              com.spire.presentation.ShapeType recoveredValue491 = ((com.spire.presentation.ShapeNode)(recoveredValue100)).getShapeType();
                              com.spire.presentation.ShapeType recoveredValue492 = com.spire.presentation.ShapeType.NONE;
                              joinrecoveredValue493: {
                        if (((java.lang.Object)(recoveredValue491)) != ((java.lang.Object)(recoveredValue492))) {
                                 
                                 break joinrecoveredValue493;
                              } else {
                                 com.spire.presentation.ShapeType recoveredValue495 = com.spire.presentation.ShapeType.RIGHT_ARROW;
                                 ((com.spire.presentation.ShapeNode)(recoveredValue100)).setShapeType((com.spire.presentation.ShapeType)(recoveredValue495));
                                 
                                 break joinrecoveredValue493;
                              }
                              }
                              double recoveredValue497 = (double)(recoveredValue204);
                              double recoveredValue498 = (double)(recoveredValue200);
                              double recoveredValue499 = java.lang.Math.atan2((double)(recoveredValue497), (double)(recoveredValue498));
                              double recoveredValue500 = (180.0D * recoveredValue499);
                              double recoveredValue501 = (recoveredValue500 / 3.141592653589793D);
                              float recoveredValue502 = (float)(recoveredValue501);
                              ((com.spire.presentation.ShapeNode)(recoveredValue100)).setRotation((float)(recoveredValue502));
                              
                              break joinrecoveredValue195;
                           }
                        }
                        }
                        com.spire.presentation.packages.sprsuja recoveredValue507 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue185)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue185)).spr_u3181_())));
                        com.spire.presentation.packages.sprsuja recoveredValue508 = recoveredValue507;
                        float recoveredValue509 = recoveredValue60;
                        recoveredValue516 = (float)(recoveredValue509);
               recoveredValue517 = (com.spire.presentation.packages.sprsuja)(recoveredValue194);
               recoveredValue518 = (com.spire.presentation.packages.sprsuja)(recoveredValue508);
               recoveredValue519 = (com.spire.presentation.packages.sprsuja)(recoveredValue185);
               recoveredValue520 = (float)(recoveredValue176);
               recoveredValue521 = (float)(recoveredValue180);
                        break joinrecoveredValue152;
                     } else {
                        float recoveredValue511 = (recoveredValue73 - recoveredValue60);
                        float recoveredValue512 = recoveredValue511;
                        float recoveredValue513 = (recoveredValue77 - recoveredValue60);
                        float recoveredValue514 = recoveredValue513;
                        recoveredValue516 = (float)(recoveredValue96);
               recoveredValue517 = (com.spire.presentation.packages.sprsuja)(recoveredValue97);
               recoveredValue518 = (com.spire.presentation.packages.sprsuja)(recoveredValue98);
               recoveredValue519 = (com.spire.presentation.packages.sprsuja)(recoveredValue99);
               recoveredValue520 = (float)(recoveredValue512);
               recoveredValue521 = (float)(recoveredValue514);
                        break joinrecoveredValue152;
                     }
                     }
                     double recoveredValue522 = (double)(recoveredValue520);
                     ((com.spire.presentation.Shape)(recoveredValue119)).setLeft((double)(recoveredValue522));
                     int recoveredValue523 = recoveredValue95 + (1);
                     double recoveredValue524 = (double)(recoveredValue521);
                     ((com.spire.presentation.Shape)(recoveredValue119)).setTop((double)(recoveredValue524));
                     recoveredValue526 = (int)(recoveredValue523);
            recoveredValue527 = (float)(recoveredValue516);
            recoveredValue528 = (com.spire.presentation.packages.sprsuja)(recoveredValue517);
            recoveredValue529 = (com.spire.presentation.packages.sprsuja)(recoveredValue518);
            recoveredValue530 = (com.spire.presentation.packages.sprsuja)(recoveredValue519);
            recoveredValue531 = (com.spire.presentation.ShapeNode)(recoveredValue100);
                     break joinrecoveredValue148;
                  }
                  }
                  int recoveredValue532 = recoveredValue101 + (1);
                  int recoveredValue533 = (int)(recoveredValue526);
                  float recoveredValue534 = (float)(recoveredValue527);
                  com.spire.presentation.packages.sprsuja recoveredValue535 = (com.spire.presentation.packages.sprsuja)(recoveredValue528);
                  com.spire.presentation.packages.sprsuja recoveredValue536 = (com.spire.presentation.packages.sprsuja)(recoveredValue529);
                  com.spire.presentation.packages.sprsuja recoveredValue537 = (com.spire.presentation.packages.sprsuja)(recoveredValue530);
                  com.spire.presentation.ShapeNode recoveredValue538 = (com.spire.presentation.ShapeNode)(recoveredValue531);
                  int recoveredValue539 = (int)(recoveredValue532);
                  int recoveredValue540 = (int)(recoveredValue532);
                  recoveredValue95 = recoveredValue533;
                  recoveredValue96 = recoveredValue534;
                  recoveredValue97 = recoveredValue535;
                  recoveredValue98 = recoveredValue536;
                  recoveredValue99 = recoveredValue537;
                  recoveredValue100 = recoveredValue538;
                  recoveredValue101 = recoveredValue539;
                  recoveredValue102 = recoveredValue540;
                  continue looprecoveredValue103;
               }
            }
         } else {
            java.lang.Object recoveredValue541 = ((java.util.Iterator)(recoveredValue17)).next();
            com.spire.presentation.packages.sprlir recoveredValue542 = (com.spire.presentation.packages.sprlir)((java.lang.Object)(recoveredValue541));
            com.spire.presentation.packages.sprlir recoveredValue543 = recoveredValue542;
            this.spr_u233A__u2541_((com.spire.presentation.packages.sprlir)(recoveredValue543), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg0));
            java.util.Iterator recoveredValue544 = (java.util.Iterator)(recoveredValue17);
            recoveredValue18 = recoveredValue544;
            continue looprecoveredValue19;
         }
      }
   }

   private void spr_u2557__u2540_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) {
      com.spire.presentation.packages.sprlnr recoveredValue1 = new com.spire.presentation.packages.sprlnr();
      ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_ = recoveredValue1;
      this.spr_u2509__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.packages.sprvnr recoveredValue2 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
      com.spire.presentation.packages.sprlnr recoveredValue3 = (com.spire.presentation.packages.sprlnr)((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprlnr recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprcir recoveredValue5 = ((com.spire.presentation.packages.sprair)(arg1)).spr_uFE3B_;
      java.util.Iterator recoveredValue6 = ((java.lang.Iterable)(recoveredValue5)).iterator();
      java.util.Iterator recoveredValue7 = recoveredValue6;
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = ((java.util.Iterator)(recoveredValue7)).hasNext();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue10 = ((java.util.Iterator)(recoveredValue7)).next();
            com.spire.presentation.packages.sprhlr recoveredValue11 = (com.spire.presentation.packages.sprhlr)((java.lang.Object)(recoveredValue10));
            com.spire.presentation.packages.sprhlr recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprhir recoveredValue13 = ((com.spire.presentation.packages.sprhlr)(recoveredValue11)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue14 = com.spire.presentation.packages.sprhir.spr_u2046_;
            joinrecoveredValue15: {
      if (((java.lang.Object)(recoveredValue13)) != ((java.lang.Object)(recoveredValue14))) {
               
               break joinrecoveredValue15;
            } else {
               java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               ((com.spire.presentation.packages.sprlnr)(recoveredValue4)).spr_u00A9_ = recoveredValue17;
               
               break joinrecoveredValue15;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue19 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue20 = com.spire.presentation.packages.sprhir.spr_u2019_;
            joinrecoveredValue21: {
      if (((java.lang.Object)(recoveredValue19)) != ((java.lang.Object)(recoveredValue20))) {
               
               break joinrecoveredValue21;
            } else {
               java.lang.String recoveredValue23 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               ((com.spire.presentation.packages.sprlnr)(recoveredValue4)).spr_u2018_ = recoveredValue23;
               
               break joinrecoveredValue21;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue25 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue26 = com.spire.presentation.packages.sprhir.spr_u21C6_;
            joinrecoveredValue27: {
      if (((java.lang.Object)(recoveredValue25)) != ((java.lang.Object)(recoveredValue26))) {
               
               break joinrecoveredValue27;
            } else {
               java.lang.String recoveredValue29 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               java.lang.String[] recoveredValue30 = com.spire.presentation.packages.sprraia.spr_u224C__u201D_((java.lang.String)(recoveredValue29), (char)((char)(44)));
               ((com.spire.presentation.packages.sprlnr)(recoveredValue4)).spr_u00B6_ = recoveredValue30;
               
               break joinrecoveredValue27;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue32 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue33 = com.spire.presentation.packages.sprhir.spr_u00AE_;
            joinrecoveredValue34: {
      if (((java.lang.Object)(recoveredValue32)) != ((java.lang.Object)(recoveredValue33))) {
               
               break joinrecoveredValue34;
            } else {
               java.lang.String recoveredValue36 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               java.lang.String[] recoveredValue37 = com.spire.presentation.packages.sprraia.spr_u224C__u201D_((java.lang.String)(recoveredValue36), (char)((char)(44)));
               ((com.spire.presentation.packages.sprlnr)(recoveredValue4)).spr_uFEFF__u2014_ = recoveredValue37;
               
               break joinrecoveredValue34;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue39 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue40 = com.spire.presentation.packages.sprhir.spr_u2026_;
            joinrecoveredValue41: {
      if (((java.lang.Object)(recoveredValue39)) != ((java.lang.Object)(recoveredValue40))) {
               
               break joinrecoveredValue41;
            } else {
               java.lang.String recoveredValue43 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               ((com.spire.presentation.packages.sprlnr)(recoveredValue4)).spr_u201C_ = recoveredValue43;
               
               break joinrecoveredValue41;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue45 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue46 = com.spire.presentation.packages.sprhir.spr_u224C_;
            joinrecoveredValue47: {
      if (((java.lang.Object)(recoveredValue45)) != ((java.lang.Object)(recoveredValue46))) {
               
               break joinrecoveredValue47;
            } else {
               java.lang.String recoveredValue49 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               ((com.spire.presentation.packages.sprlnr)(recoveredValue4)).spr_u2020_ = recoveredValue49;
               
               break joinrecoveredValue47;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue51 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue52 = com.spire.presentation.packages.sprhir.spr_u232E_;
            joinrecoveredValue53: {
      if (((java.lang.Object)(recoveredValue51)) != ((java.lang.Object)(recoveredValue52))) {
               
               break joinrecoveredValue53;
            } else {
               java.lang.String recoveredValue55 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               ((com.spire.presentation.packages.sprlnr)(recoveredValue4)).spr_u2019_ = recoveredValue55;
               
               break joinrecoveredValue53;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue57 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue58 = com.spire.presentation.packages.sprhir.spr_u2510_;
            joinrecoveredValue59: {
      if (((java.lang.Object)(recoveredValue57)) != ((java.lang.Object)(recoveredValue58))) {
               
               break joinrecoveredValue59;
            } else {
               java.lang.String recoveredValue61 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               ((com.spire.presentation.packages.sprlnr)(recoveredValue4)).spr_u2042_ = recoveredValue61;
               
               break joinrecoveredValue59;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue63 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue64 = com.spire.presentation.packages.sprhir.spr_u203C_;
            joinrecoveredValue65: {
      if (((java.lang.Object)(recoveredValue63)) != ((java.lang.Object)(recoveredValue64))) {
               
               break joinrecoveredValue65;
            } else {
               java.lang.String recoveredValue67 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               ((com.spire.presentation.packages.sprlnr)(recoveredValue4)).spr_u201D_ = recoveredValue67;
               
               break joinrecoveredValue65;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue69 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue70 = com.spire.presentation.packages.sprhir.spr_u2023_;
            joinrecoveredValue71: {
      if (((java.lang.Object)(recoveredValue69)) != ((java.lang.Object)(recoveredValue70))) {
               
               break joinrecoveredValue71;
            } else {
               java.lang.String recoveredValue73 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               boolean recoveredValue74 = com.spire.presentation.packages.sprpkja.spr_u250E__u3020_((java.lang.String)(recoveredValue73));
               ((com.spire.presentation.packages.sprlnr)(recoveredValue4)).spr_u00A7_ = recoveredValue74;
               
               break joinrecoveredValue71;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue76 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue77 = com.spire.presentation.packages.sprhir.spr_u2018_;
            joinrecoveredValue78: {
      if (((java.lang.Object)(recoveredValue76)) != ((java.lang.Object)(recoveredValue77))) {
               
               break joinrecoveredValue78;
            } else {
               java.lang.String recoveredValue80 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               ((com.spire.presentation.packages.sprlnr)(recoveredValue4)).spr_u2021_ = recoveredValue80;
               
               break joinrecoveredValue78;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue82 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue83 = com.spire.presentation.packages.sprhir.spr_u2247_;
            if (((java.lang.Object)(recoveredValue82)) != ((java.lang.Object)(recoveredValue83))) {
               continue looprecoveredValue8;
            } else {
               java.lang.String recoveredValue84 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               ((com.spire.presentation.packages.sprlnr)(recoveredValue4)).spr_u2031_ = recoveredValue84;
               continue looprecoveredValue8;
            }
         }
      }
   }

   private void spr_u233C__u2540_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) {
      com.spire.presentation.packages.sprcir recoveredValue0 = ((com.spire.presentation.packages.sprair)(arg1)).spr_uFE3B_;
      com.spire.presentation.packages.sprcir recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprwlr recoveredValue3 = new com.spire.presentation.packages.sprwlr();
      ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_ = recoveredValue3;
      this.spr_u2509__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.packages.sprvnr recoveredValue4 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
      com.spire.presentation.packages.sprwlr recoveredValue5 = (com.spire.presentation.packages.sprwlr)((java.lang.Object)(recoveredValue4));
      com.spire.presentation.packages.sprwlr recoveredValue6 = recoveredValue5;
      java.util.Iterator recoveredValue7 = ((java.lang.Iterable)(recoveredValue1)).iterator();
      java.util.Iterator recoveredValue8 = recoveredValue7;
      looprecoveredValue9: while (true) {
         boolean recoveredValue10 = ((java.util.Iterator)(recoveredValue8)).hasNext();
         if ((recoveredValue10 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue11 = ((java.util.Iterator)(recoveredValue8)).next();
            com.spire.presentation.packages.sprhlr recoveredValue12 = (com.spire.presentation.packages.sprhlr)((java.lang.Object)(recoveredValue11));
            com.spire.presentation.packages.sprhlr recoveredValue13 = recoveredValue12;
            com.spire.presentation.packages.sprhir recoveredValue14 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue15 = com.spire.presentation.packages.sprhir.spr_u2031_;
            joinrecoveredValue16: {
      if (((java.lang.Object)(recoveredValue14)) != ((java.lang.Object)(recoveredValue15))) {
               
               break joinrecoveredValue16;
            } else {
               java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprhlr)(recoveredValue13)).spr_u2031_;
               ((com.spire.presentation.packages.sprwlr)(recoveredValue6)).spr_u201D_ = recoveredValue18;
               
               break joinrecoveredValue16;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue20 = ((com.spire.presentation.packages.sprhlr)(recoveredValue13)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue21 = com.spire.presentation.packages.sprhir.spr_u2506_;
            joinrecoveredValue22: {
      if (((java.lang.Object)(recoveredValue20)) != ((java.lang.Object)(recoveredValue21))) {
               
               break joinrecoveredValue22;
            } else {
               java.lang.String recoveredValue24 = ((com.spire.presentation.packages.sprhlr)(recoveredValue13)).spr_u2031_;
               short recoveredValue25 = com.spire.presentation.packages.sprpkja.spr_u2103__uFE3C__uFEFF__u2014_((java.lang.String)(recoveredValue24));
               ((com.spire.presentation.packages.sprwlr)(recoveredValue6)).spr_u2019_ = recoveredValue25;
               
               break joinrecoveredValue22;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue27 = ((com.spire.presentation.packages.sprhlr)(recoveredValue13)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue28 = com.spire.presentation.packages.sprhir.spr_u21A0_;
            joinrecoveredValue29: {
      if (((java.lang.Object)(recoveredValue27)) != ((java.lang.Object)(recoveredValue28))) {
               
               break joinrecoveredValue29;
            } else {
               java.lang.String recoveredValue31 = ((com.spire.presentation.packages.sprhlr)(recoveredValue13)).spr_u2031_;
               short recoveredValue32 = com.spire.presentation.packages.sprpkja.spr_u2103__uFE3C__uFEFF__u2014_((java.lang.String)(recoveredValue31));
               ((com.spire.presentation.packages.sprwlr)(recoveredValue6)).spr_u2122_ = recoveredValue32;
               
               break joinrecoveredValue29;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue34 = ((com.spire.presentation.packages.sprhlr)(recoveredValue13)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue35 = com.spire.presentation.packages.sprhir.spr_u2327_;
            joinrecoveredValue36: {
      if (((java.lang.Object)(recoveredValue34)) != ((java.lang.Object)(recoveredValue35))) {
               
               break joinrecoveredValue36;
            } else {
               java.lang.String recoveredValue38 = ((com.spire.presentation.packages.sprhlr)(recoveredValue13)).spr_u2031_;
               ((com.spire.presentation.packages.sprwlr)(recoveredValue6)).spr_u2021_ = recoveredValue38;
               
               break joinrecoveredValue36;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue40 = ((com.spire.presentation.packages.sprhlr)(recoveredValue13)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue41 = com.spire.presentation.packages.sprhir.spr_u2511_;
            joinrecoveredValue42: {
      if (((java.lang.Object)(recoveredValue40)) != ((java.lang.Object)(recoveredValue41))) {
               
               break joinrecoveredValue42;
            } else {
               java.lang.String recoveredValue44 = ((com.spire.presentation.packages.sprhlr)(recoveredValue13)).spr_u2031_;
               ((com.spire.presentation.packages.sprwlr)(recoveredValue6)).spr_u00B6_ = recoveredValue44;
               
               break joinrecoveredValue42;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue46 = ((com.spire.presentation.packages.sprhlr)(recoveredValue13)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue47 = com.spire.presentation.packages.sprhir.spr_u2247_;
            joinrecoveredValue48: {
      if (((java.lang.Object)(recoveredValue46)) != ((java.lang.Object)(recoveredValue47))) {
               
               break joinrecoveredValue48;
            } else {
               java.lang.String recoveredValue50 = ((com.spire.presentation.packages.sprhlr)(recoveredValue13)).spr_u2031_;
               ((com.spire.presentation.packages.sprwlr)(recoveredValue6)).spr_u201C_ = recoveredValue50;
               
               break joinrecoveredValue48;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue52 = ((com.spire.presentation.packages.sprhlr)(recoveredValue13)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue53 = com.spire.presentation.packages.sprhir.spr_u2018_;
            if (((java.lang.Object)(recoveredValue52)) != ((java.lang.Object)(recoveredValue53))) {
               continue looprecoveredValue9;
            } else {
               java.lang.String recoveredValue54 = ((com.spire.presentation.packages.sprhlr)(recoveredValue13)).spr_u2031_;
               ((com.spire.presentation.packages.sprwlr)(recoveredValue6)).spr_u2031_ = recoveredValue54;
               continue looprecoveredValue9;
            }
         }
      }
   }

   private float spr_u2155__u2540_(com.spire.presentation.Shape arg0, com.spire.presentation.packages.sprlir arg1, com.spire.presentation.packages.sprair arg2, com.spire.presentation.packages.sprwgr arg3, float arg4) {
      com.spire.presentation.packages.sprtmr recoveredValue0 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u2021_;
      com.spire.presentation.packages.sprtmr recoveredValue1 = com.spire.presentation.packages.sprtmr.spr_u2031_;
      if (((java.lang.Object)(recoveredValue0)) == ((java.lang.Object)(recoveredValue1))) {
         int[] recoveredValue2 = com.spire.presentation.packages.spruhr.spr_u2031_;
         com.spire.presentation.packages.sprrjr recoveredValue3 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u203C_;
         int recoveredValue4 = ((com.spire.presentation.packages.sprrjr)(recoveredValue3)).ordinal();
         int recoveredValue5 = recoveredValue2[recoveredValue4];
         switch (recoveredValue5) {
            case 1: {
            com.spire.presentation.packages.sprlir recoveredValue6 = (com.spire.presentation.packages.sprlir)(arg1);
            looprecoveredValue7: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprlir recoveredValue8 = (com.spire.presentation.packages.sprlir)(recoveredValue6);
                  recoveredValue6 = recoveredValue8;
                  continue looprecoveredValue7;
               } else {
                  com.spire.presentation.packages.sprhnr recoveredValue9 = ((com.spire.presentation.packages.sprlir)(recoveredValue6)).spr_u00B6_;
                  com.spire.presentation.packages.sprhnr recoveredValue10 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                  if (((java.lang.Object)(recoveredValue9)) == ((java.lang.Object)(recoveredValue10))) {
                     com.spire.presentation.packages.sprvnr recoveredValue11 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                     float recoveredValue12 = ((com.spire.presentation.packages.sprvnr)(recoveredValue11)).spr_u201D_;
                     float recoveredValue13 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                     float recoveredValue14 = (recoveredValue12 * recoveredValue13);
                     return (float)(recoveredValue14);
                  } else {
                     com.spire.presentation.packages.sprhnr recoveredValue15 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                     com.spire.presentation.packages.sprhnr recoveredValue16 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                     if (!(((java.lang.Object)(recoveredValue15)) != ((java.lang.Object)(recoveredValue16)))) {
                        com.spire.presentation.packages.sprvnr recoveredValue17 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                        float recoveredValue18 = ((com.spire.presentation.packages.sprvnr)(recoveredValue17)).spr_u201D_;
                        float recoveredValue19 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                        float recoveredValue20 = (recoveredValue18 * recoveredValue19);
                        return (float)(recoveredValue20);
                     }
                     return (float)(arg4);
                  }
               }
            }
            }
            case 2: {
            com.spire.presentation.packages.sprhnr recoveredValue21 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
            com.spire.presentation.packages.sprhnr recoveredValue22 = com.spire.presentation.packages.sprhnr.spr_u203C_;
            if (((java.lang.Object)(recoveredValue21)) == ((java.lang.Object)(recoveredValue22))) {
               com.spire.presentation.packages.sprvnr recoveredValue23 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
               float recoveredValue24 = ((com.spire.presentation.packages.sprvnr)(recoveredValue23)).spr_u2020_;
               float recoveredValue25 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
               float recoveredValue26 = (recoveredValue24 * recoveredValue25);
               return (float)(recoveredValue26);
            } else {
               com.spire.presentation.packages.sprhnr recoveredValue27 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
               com.spire.presentation.packages.sprhnr recoveredValue28 = com.spire.presentation.packages.sprhnr.spr_u2026_;
               if (!(((java.lang.Object)(recoveredValue27)) != ((java.lang.Object)(recoveredValue28)))) {
                  com.spire.presentation.packages.sprvnr recoveredValue29 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                  float recoveredValue30 = ((com.spire.presentation.packages.sprvnr)(recoveredValue29)).spr_u2020_;
                  float recoveredValue31 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                  float recoveredValue32 = (recoveredValue30 * recoveredValue31);
                  return (float)(recoveredValue32);
               }
               return (float)(arg4);
            }
            }
            case 18: {
            com.spire.presentation.packages.sprhnr recoveredValue33 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
            com.spire.presentation.packages.sprhnr recoveredValue34 = com.spire.presentation.packages.sprhnr.spr_u203C_;
            if (((java.lang.Object)(recoveredValue33)) == ((java.lang.Object)(recoveredValue34))) {
               com.spire.presentation.packages.sprvnr recoveredValue35 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
               float recoveredValue36 = ((com.spire.presentation.packages.sprvnr)(recoveredValue35)).spr_u2031_;
               float recoveredValue37 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
               float recoveredValue38 = (recoveredValue36 * recoveredValue37);
               return (float)(recoveredValue38);
            } else {
               com.spire.presentation.packages.sprhnr recoveredValue39 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
               com.spire.presentation.packages.sprhnr recoveredValue40 = com.spire.presentation.packages.sprhnr.spr_u2026_;
               if (!(((java.lang.Object)(recoveredValue39)) != ((java.lang.Object)(recoveredValue40)))) {
                  com.spire.presentation.packages.sprvnr recoveredValue41 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                  float recoveredValue42 = ((com.spire.presentation.packages.sprvnr)(recoveredValue41)).spr_u2031_;
                  float recoveredValue43 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                  float recoveredValue44 = (recoveredValue42 * recoveredValue43);
                  return (float)(recoveredValue44);
               }
               return (float)(arg4);
            }
            }
            default: {
            return (float)(arg4);
            }
         }
      } else {
         com.spire.presentation.packages.sprtmr recoveredValue45 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u2021_;
         com.spire.presentation.packages.sprwvn recoveredValue46 = this.spr_u00AE__u2541_((com.spire.presentation.packages.sprtmr)(recoveredValue45), (com.spire.presentation.packages.sprair)(arg2), (com.spire.presentation.packages.sprwgr)(arg3));
         java.util.Iterator recoveredValue47 = ((java.lang.Iterable)(recoveredValue46)).iterator();
         java.util.Iterator recoveredValue48 = recoveredValue47;
         java.util.Iterator recoveredValue49 = (java.util.Iterator)(recoveredValue47);
         looprecoveredValue50: while (true) {
            boolean recoveredValue51 = ((java.util.Iterator)(recoveredValue49)).hasNext();
            if ((recoveredValue51 ? 1 : 0) == 0) {
               int[] recoveredValue52 = com.spire.presentation.packages.spruhr.spr_u2031_;
               com.spire.presentation.packages.sprrjr recoveredValue53 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u203C_;
               int recoveredValue54 = ((com.spire.presentation.packages.sprrjr)(recoveredValue53)).ordinal();
               int recoveredValue55 = recoveredValue52[recoveredValue54];
               switch (recoveredValue55) {
                  case 1: {
                  com.spire.presentation.packages.sprlir recoveredValue56 = (com.spire.presentation.packages.sprlir)(arg1);
                  looprecoveredValue57: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.sprlir recoveredValue58 = (com.spire.presentation.packages.sprlir)(recoveredValue56);
                        recoveredValue56 = recoveredValue58;
                        continue looprecoveredValue57;
                     } else {
                        com.spire.presentation.packages.sprhnr recoveredValue59 = ((com.spire.presentation.packages.sprlir)(recoveredValue56)).spr_u00B6_;
                        com.spire.presentation.packages.sprhnr recoveredValue60 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                        if (((java.lang.Object)(recoveredValue59)) == ((java.lang.Object)(recoveredValue60))) {
                           com.spire.presentation.packages.sprvnr recoveredValue61 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                           float recoveredValue62 = ((com.spire.presentation.packages.sprvnr)(recoveredValue61)).spr_u201D_;
                           float recoveredValue63 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                           float recoveredValue64 = (recoveredValue62 * recoveredValue63);
                           return (float)(recoveredValue64);
                        } else {
                           com.spire.presentation.packages.sprhnr recoveredValue65 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                           com.spire.presentation.packages.sprhnr recoveredValue66 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue65)) != ((java.lang.Object)(recoveredValue66)))) {
                              com.spire.presentation.packages.sprvnr recoveredValue67 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                              float recoveredValue68 = ((com.spire.presentation.packages.sprvnr)(recoveredValue67)).spr_u201D_;
                              float recoveredValue69 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                              float recoveredValue70 = (recoveredValue68 * recoveredValue69);
                              return (float)(recoveredValue70);
                           }
                           return (float)(arg4);
                        }
                     }
                  }
                  }
                  case 2: {
                  com.spire.presentation.packages.sprhnr recoveredValue71 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                  com.spire.presentation.packages.sprhnr recoveredValue72 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                  if (((java.lang.Object)(recoveredValue71)) == ((java.lang.Object)(recoveredValue72))) {
                     com.spire.presentation.packages.sprvnr recoveredValue73 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                     float recoveredValue74 = ((com.spire.presentation.packages.sprvnr)(recoveredValue73)).spr_u2020_;
                     float recoveredValue75 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                     float recoveredValue76 = (recoveredValue74 * recoveredValue75);
                     return (float)(recoveredValue76);
                  } else {
                     com.spire.presentation.packages.sprhnr recoveredValue77 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                     com.spire.presentation.packages.sprhnr recoveredValue78 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                     if (!(((java.lang.Object)(recoveredValue77)) != ((java.lang.Object)(recoveredValue78)))) {
                        com.spire.presentation.packages.sprvnr recoveredValue79 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                        float recoveredValue80 = ((com.spire.presentation.packages.sprvnr)(recoveredValue79)).spr_u2020_;
                        float recoveredValue81 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                        float recoveredValue82 = (recoveredValue80 * recoveredValue81);
                        return (float)(recoveredValue82);
                     }
                     return (float)(arg4);
                  }
                  }
                  case 18: {
                  com.spire.presentation.packages.sprhnr recoveredValue83 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                  com.spire.presentation.packages.sprhnr recoveredValue84 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                  if (((java.lang.Object)(recoveredValue83)) == ((java.lang.Object)(recoveredValue84))) {
                     com.spire.presentation.packages.sprvnr recoveredValue85 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                     float recoveredValue86 = ((com.spire.presentation.packages.sprvnr)(recoveredValue85)).spr_u2031_;
                     float recoveredValue87 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                     float recoveredValue88 = (recoveredValue86 * recoveredValue87);
                     return (float)(recoveredValue88);
                  } else {
                     com.spire.presentation.packages.sprhnr recoveredValue89 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                     com.spire.presentation.packages.sprhnr recoveredValue90 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                     if (!(((java.lang.Object)(recoveredValue89)) != ((java.lang.Object)(recoveredValue90)))) {
                        com.spire.presentation.packages.sprvnr recoveredValue91 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                        float recoveredValue92 = ((com.spire.presentation.packages.sprvnr)(recoveredValue91)).spr_u2031_;
                        float recoveredValue93 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                        float recoveredValue94 = (recoveredValue92 * recoveredValue93);
                        return (float)(recoveredValue94);
                     }
                     return (float)(arg4);
                  }
                  }
                  default: {
                  return (float)(arg4);
                  }
               }
            } else {
               java.lang.Object recoveredValue95 = ((java.util.Iterator)(recoveredValue48)).next();
               com.spire.presentation.packages.sprair recoveredValue96 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue95));
               com.spire.presentation.packages.sprair recoveredValue97 = recoveredValue96;
               com.spire.presentation.packages.sprjkr recoveredValue98 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u201C_;
               boolean recoveredValue99 = this.spr_u00AC__u2541_((com.spire.presentation.packages.sprjkr)(recoveredValue98), (com.spire.presentation.packages.sprair)(recoveredValue97), (com.spire.presentation.packages.sprwgr)(arg3));
               if ((recoveredValue99 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue100 = "";
                  java.lang.String recoveredValue101 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u2122_;
                  boolean recoveredValue102 = ((java.lang.String)(recoveredValue100)).equals((java.lang.Object)(recoveredValue101));
                  if ((recoveredValue102 ? 1 : 0) != 0) {
                     com.spire.presentation.Shape recoveredValue103 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg3), (com.spire.presentation.packages.sprair)(recoveredValue97));
                     com.spire.presentation.Shape recoveredValue104 = recoveredValue103;
                     int[] recoveredValue105 = com.spire.presentation.packages.spruhr.spr_u2031_;
                     com.spire.presentation.packages.sprrjr recoveredValue106 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u203C_;
                     int recoveredValue107 = ((com.spire.presentation.packages.sprrjr)(recoveredValue106)).ordinal();
                     int recoveredValue108 = recoveredValue105[recoveredValue107];
                     switch (recoveredValue108) {
                        case 1: {
                        com.spire.presentation.Shape recoveredValue109 = (com.spire.presentation.Shape)(recoveredValue104);
                        com.spire.presentation.packages.sprekr recoveredValue110 = (com.spire.presentation.packages.sprekr)(this);
                        looprecoveredValue111: while (true) {
                           if (0 != 0) {
                              com.spire.presentation.Shape recoveredValue112 = (com.spire.presentation.Shape)(recoveredValue109);
                              com.spire.presentation.packages.sprekr recoveredValue113 = (com.spire.presentation.packages.sprekr)(recoveredValue110);
                              recoveredValue109 = recoveredValue112;
                              recoveredValue110 = recoveredValue113;
                              continue looprecoveredValue111;
                           } else {
                              com.spire.presentation.Shape recoveredValue114 = ((com.spire.presentation.packages.sprekr)(recoveredValue110)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg3), (com.spire.presentation.packages.sprair)(recoveredValue97));
                              com.spire.presentation.Shape recoveredValue115 = recoveredValue114;
                              com.spire.presentation.packages.sprhnr recoveredValue116 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                              com.spire.presentation.packages.sprhnr recoveredValue117 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                              if (((java.lang.Object)(recoveredValue116)) == ((java.lang.Object)(recoveredValue117))) {
                                 float recoveredValue118 = ((com.spire.presentation.Shape)(recoveredValue115)).getWidth();
                                 float recoveredValue119 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                 float recoveredValue120 = (recoveredValue118 * recoveredValue119);
                                 return (float)(recoveredValue120);
                              } else {
                                 com.spire.presentation.packages.sprhnr recoveredValue121 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                 com.spire.presentation.packages.sprhnr recoveredValue122 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                 if (!(((java.lang.Object)(recoveredValue121)) != ((java.lang.Object)(recoveredValue122)))) {
                                    float recoveredValue123 = ((com.spire.presentation.Shape)(recoveredValue115)).getWidth();
                                    float recoveredValue124 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                    float recoveredValue125 = (recoveredValue123 * recoveredValue124);
                                    return (float)(recoveredValue125);
                                 }
                                 int[] recoveredValue126 = com.spire.presentation.packages.spruhr.spr_u2031_;
                                 com.spire.presentation.packages.sprrjr recoveredValue127 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u203C_;
                                 int recoveredValue128 = ((com.spire.presentation.packages.sprrjr)(recoveredValue127)).ordinal();
                                 int recoveredValue129 = recoveredValue126[recoveredValue128];
                                 switch (recoveredValue129) {
                                    case 1: {
                                    com.spire.presentation.packages.sprlir recoveredValue130 = (com.spire.presentation.packages.sprlir)(arg1);
                                    looprecoveredValue131: while (true) {
                                       if (0 != 0) {
                                          com.spire.presentation.packages.sprlir recoveredValue132 = (com.spire.presentation.packages.sprlir)(recoveredValue130);
                                          recoveredValue130 = recoveredValue132;
                                          continue looprecoveredValue131;
                                       } else {
                                          com.spire.presentation.packages.sprhnr recoveredValue133 = ((com.spire.presentation.packages.sprlir)(recoveredValue130)).spr_u00B6_;
                                          com.spire.presentation.packages.sprhnr recoveredValue134 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                          if (((java.lang.Object)(recoveredValue133)) == ((java.lang.Object)(recoveredValue134))) {
                                             com.spire.presentation.packages.sprvnr recoveredValue135 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                             float recoveredValue136 = ((com.spire.presentation.packages.sprvnr)(recoveredValue135)).spr_u201D_;
                                             float recoveredValue137 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                             float recoveredValue138 = (recoveredValue136 * recoveredValue137);
                                             return (float)(recoveredValue138);
                                          } else {
                                             com.spire.presentation.packages.sprhnr recoveredValue139 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                             com.spire.presentation.packages.sprhnr recoveredValue140 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                             if (!(((java.lang.Object)(recoveredValue139)) != ((java.lang.Object)(recoveredValue140)))) {
                                                com.spire.presentation.packages.sprvnr recoveredValue141 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                                float recoveredValue142 = ((com.spire.presentation.packages.sprvnr)(recoveredValue141)).spr_u201D_;
                                                float recoveredValue143 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                                float recoveredValue144 = (recoveredValue142 * recoveredValue143);
                                                return (float)(recoveredValue144);
                                             }
                                             return (float)(arg4);
                                          }
                                       }
                                    }
                                    }
                                    case 2: {
                                    com.spire.presentation.packages.sprhnr recoveredValue145 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                    com.spire.presentation.packages.sprhnr recoveredValue146 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                    if (((java.lang.Object)(recoveredValue145)) == ((java.lang.Object)(recoveredValue146))) {
                                       com.spire.presentation.packages.sprvnr recoveredValue147 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                       float recoveredValue148 = ((com.spire.presentation.packages.sprvnr)(recoveredValue147)).spr_u2020_;
                                       float recoveredValue149 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                       float recoveredValue150 = (recoveredValue148 * recoveredValue149);
                                       return (float)(recoveredValue150);
                                    } else {
                                       com.spire.presentation.packages.sprhnr recoveredValue151 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                       com.spire.presentation.packages.sprhnr recoveredValue152 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                       if (!(((java.lang.Object)(recoveredValue151)) != ((java.lang.Object)(recoveredValue152)))) {
                                          com.spire.presentation.packages.sprvnr recoveredValue153 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                          float recoveredValue154 = ((com.spire.presentation.packages.sprvnr)(recoveredValue153)).spr_u2020_;
                                          float recoveredValue155 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                          float recoveredValue156 = (recoveredValue154 * recoveredValue155);
                                          return (float)(recoveredValue156);
                                       }
                                       return (float)(arg4);
                                    }
                                    }
                                    case 18: {
                                    com.spire.presentation.packages.sprhnr recoveredValue157 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                    com.spire.presentation.packages.sprhnr recoveredValue158 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                    if (((java.lang.Object)(recoveredValue157)) == ((java.lang.Object)(recoveredValue158))) {
                                       com.spire.presentation.packages.sprvnr recoveredValue159 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                       float recoveredValue160 = ((com.spire.presentation.packages.sprvnr)(recoveredValue159)).spr_u2031_;
                                       float recoveredValue161 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                       float recoveredValue162 = (recoveredValue160 * recoveredValue161);
                                       return (float)(recoveredValue162);
                                    } else {
                                       com.spire.presentation.packages.sprhnr recoveredValue163 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                       com.spire.presentation.packages.sprhnr recoveredValue164 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                       if (!(((java.lang.Object)(recoveredValue163)) != ((java.lang.Object)(recoveredValue164)))) {
                                          com.spire.presentation.packages.sprvnr recoveredValue165 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                          float recoveredValue166 = ((com.spire.presentation.packages.sprvnr)(recoveredValue165)).spr_u2031_;
                                          float recoveredValue167 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                          float recoveredValue168 = (recoveredValue166 * recoveredValue167);
                                          return (float)(recoveredValue168);
                                       }
                                       return (float)(arg4);
                                    }
                                    }
                                    default: {
                                    return (float)(arg4);
                                    }
                                 }
                              }
                           }
                        }
                        }
                        case 2: {
                        com.spire.presentation.Shape recoveredValue169 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg3), (com.spire.presentation.packages.sprair)(recoveredValue97));
                        com.spire.presentation.Shape recoveredValue170 = recoveredValue169;
                        com.spire.presentation.packages.sprhnr recoveredValue171 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                        com.spire.presentation.packages.sprhnr recoveredValue172 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                        if (((java.lang.Object)(recoveredValue171)) == ((java.lang.Object)(recoveredValue172))) {
                           float recoveredValue173 = ((com.spire.presentation.Shape)(recoveredValue170)).getHeight();
                           float recoveredValue174 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                           float recoveredValue175 = (recoveredValue173 * recoveredValue174);
                           return (float)(recoveredValue175);
                        } else {
                           com.spire.presentation.packages.sprhnr recoveredValue176 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                           com.spire.presentation.packages.sprhnr recoveredValue177 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue176)) != ((java.lang.Object)(recoveredValue177)))) {
                              float recoveredValue178 = ((com.spire.presentation.Shape)(recoveredValue170)).getHeight();
                              float recoveredValue179 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                              float recoveredValue180 = (recoveredValue178 * recoveredValue179);
                              return (float)(recoveredValue180);
                           }
                           int[] recoveredValue181 = com.spire.presentation.packages.spruhr.spr_u2031_;
                           com.spire.presentation.packages.sprrjr recoveredValue182 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u203C_;
                           int recoveredValue183 = ((com.spire.presentation.packages.sprrjr)(recoveredValue182)).ordinal();
                           int recoveredValue184 = recoveredValue181[recoveredValue183];
                           switch (recoveredValue184) {
                              case 1: {
                              com.spire.presentation.packages.sprlir recoveredValue185 = (com.spire.presentation.packages.sprlir)(arg1);
                              looprecoveredValue186: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprlir recoveredValue187 = (com.spire.presentation.packages.sprlir)(recoveredValue185);
                                    recoveredValue185 = recoveredValue187;
                                    continue looprecoveredValue186;
                                 } else {
                                    com.spire.presentation.packages.sprhnr recoveredValue188 = ((com.spire.presentation.packages.sprlir)(recoveredValue185)).spr_u00B6_;
                                    com.spire.presentation.packages.sprhnr recoveredValue189 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                    if (((java.lang.Object)(recoveredValue188)) == ((java.lang.Object)(recoveredValue189))) {
                                       com.spire.presentation.packages.sprvnr recoveredValue190 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                       float recoveredValue191 = ((com.spire.presentation.packages.sprvnr)(recoveredValue190)).spr_u201D_;
                                       float recoveredValue192 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                       float recoveredValue193 = (recoveredValue191 * recoveredValue192);
                                       return (float)(recoveredValue193);
                                    } else {
                                       com.spire.presentation.packages.sprhnr recoveredValue194 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                       com.spire.presentation.packages.sprhnr recoveredValue195 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                       if (!(((java.lang.Object)(recoveredValue194)) != ((java.lang.Object)(recoveredValue195)))) {
                                          com.spire.presentation.packages.sprvnr recoveredValue196 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                          float recoveredValue197 = ((com.spire.presentation.packages.sprvnr)(recoveredValue196)).spr_u201D_;
                                          float recoveredValue198 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                          float recoveredValue199 = (recoveredValue197 * recoveredValue198);
                                          return (float)(recoveredValue199);
                                       }
                                       return (float)(arg4);
                                    }
                                 }
                              }
                              }
                              case 2: {
                              com.spire.presentation.packages.sprhnr recoveredValue200 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                              com.spire.presentation.packages.sprhnr recoveredValue201 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                              if (((java.lang.Object)(recoveredValue200)) == ((java.lang.Object)(recoveredValue201))) {
                                 com.spire.presentation.packages.sprvnr recoveredValue202 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                 float recoveredValue203 = ((com.spire.presentation.packages.sprvnr)(recoveredValue202)).spr_u2020_;
                                 float recoveredValue204 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                 float recoveredValue205 = (recoveredValue203 * recoveredValue204);
                                 return (float)(recoveredValue205);
                              } else {
                                 com.spire.presentation.packages.sprhnr recoveredValue206 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                 com.spire.presentation.packages.sprhnr recoveredValue207 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                 if (!(((java.lang.Object)(recoveredValue206)) != ((java.lang.Object)(recoveredValue207)))) {
                                    com.spire.presentation.packages.sprvnr recoveredValue208 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                    float recoveredValue209 = ((com.spire.presentation.packages.sprvnr)(recoveredValue208)).spr_u2020_;
                                    float recoveredValue210 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                    float recoveredValue211 = (recoveredValue209 * recoveredValue210);
                                    return (float)(recoveredValue211);
                                 }
                                 return (float)(arg4);
                              }
                              }
                              case 18: {
                              com.spire.presentation.packages.sprhnr recoveredValue212 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                              com.spire.presentation.packages.sprhnr recoveredValue213 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                              if (((java.lang.Object)(recoveredValue212)) == ((java.lang.Object)(recoveredValue213))) {
                                 com.spire.presentation.packages.sprvnr recoveredValue214 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                 float recoveredValue215 = ((com.spire.presentation.packages.sprvnr)(recoveredValue214)).spr_u2031_;
                                 float recoveredValue216 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                 float recoveredValue217 = (recoveredValue215 * recoveredValue216);
                                 return (float)(recoveredValue217);
                              } else {
                                 com.spire.presentation.packages.sprhnr recoveredValue218 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                 com.spire.presentation.packages.sprhnr recoveredValue219 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                 if (!(((java.lang.Object)(recoveredValue218)) != ((java.lang.Object)(recoveredValue219)))) {
                                    com.spire.presentation.packages.sprvnr recoveredValue220 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                    float recoveredValue221 = ((com.spire.presentation.packages.sprvnr)(recoveredValue220)).spr_u2031_;
                                    float recoveredValue222 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                    float recoveredValue223 = (recoveredValue221 * recoveredValue222);
                                    return (float)(recoveredValue223);
                                 }
                                 return (float)(arg4);
                              }
                              }
                              default: {
                              return (float)(arg4);
                              }
                           }
                        }
                        }
                        case 3: {
                        com.spire.presentation.Shape recoveredValue224 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg3), (com.spire.presentation.packages.sprair)(recoveredValue97));
                        com.spire.presentation.Shape recoveredValue225 = recoveredValue224;
                        com.spire.presentation.packages.sprhnr recoveredValue226 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                        com.spire.presentation.packages.sprhnr recoveredValue227 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                        if (((java.lang.Object)(recoveredValue226)) == ((java.lang.Object)(recoveredValue227))) {
                           java.lang.Class recoveredValue228 = com.spire.presentation.packages.spremr.class;
                           java.lang.Object recoveredValue229 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue225), (java.lang.Class)(recoveredValue228));
                           com.spire.presentation.packages.spremr recoveredValue230 = (com.spire.presentation.packages.spremr)((java.lang.Object)(recoveredValue229));
                           float recoveredValue231 = ((com.spire.presentation.packages.spremr)(recoveredValue230)).spr_u2026_;
                           float recoveredValue232 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                           float recoveredValue233 = (recoveredValue231 * recoveredValue232);
                           return (float)(recoveredValue233);
                        } else {
                           com.spire.presentation.packages.sprhnr recoveredValue234 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                           com.spire.presentation.packages.sprhnr recoveredValue235 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue234)) != ((java.lang.Object)(recoveredValue235)))) {
                              java.lang.Class recoveredValue236 = com.spire.presentation.packages.spremr.class;
                              java.lang.Object recoveredValue237 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue225), (java.lang.Class)(recoveredValue236));
                              com.spire.presentation.packages.spremr recoveredValue238 = (com.spire.presentation.packages.spremr)((java.lang.Object)(recoveredValue237));
                              float recoveredValue239 = ((com.spire.presentation.packages.spremr)(recoveredValue238)).spr_u2026_;
                              float recoveredValue240 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                              float recoveredValue241 = (recoveredValue239 * recoveredValue240);
                              return (float)(recoveredValue241);
                           }
                           int[] recoveredValue242 = com.spire.presentation.packages.spruhr.spr_u2031_;
                           com.spire.presentation.packages.sprrjr recoveredValue243 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u203C_;
                           int recoveredValue244 = ((com.spire.presentation.packages.sprrjr)(recoveredValue243)).ordinal();
                           int recoveredValue245 = recoveredValue242[recoveredValue244];
                           switch (recoveredValue245) {
                              case 1: {
                              com.spire.presentation.packages.sprlir recoveredValue246 = (com.spire.presentation.packages.sprlir)(arg1);
                              looprecoveredValue247: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprlir recoveredValue248 = (com.spire.presentation.packages.sprlir)(recoveredValue246);
                                    recoveredValue246 = recoveredValue248;
                                    continue looprecoveredValue247;
                                 } else {
                                    com.spire.presentation.packages.sprhnr recoveredValue249 = ((com.spire.presentation.packages.sprlir)(recoveredValue246)).spr_u00B6_;
                                    com.spire.presentation.packages.sprhnr recoveredValue250 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                    if (((java.lang.Object)(recoveredValue249)) == ((java.lang.Object)(recoveredValue250))) {
                                       com.spire.presentation.packages.sprvnr recoveredValue251 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                       float recoveredValue252 = ((com.spire.presentation.packages.sprvnr)(recoveredValue251)).spr_u201D_;
                                       float recoveredValue253 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                       float recoveredValue254 = (recoveredValue252 * recoveredValue253);
                                       return (float)(recoveredValue254);
                                    } else {
                                       com.spire.presentation.packages.sprhnr recoveredValue255 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                       com.spire.presentation.packages.sprhnr recoveredValue256 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                       if (!(((java.lang.Object)(recoveredValue255)) != ((java.lang.Object)(recoveredValue256)))) {
                                          com.spire.presentation.packages.sprvnr recoveredValue257 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                          float recoveredValue258 = ((com.spire.presentation.packages.sprvnr)(recoveredValue257)).spr_u201D_;
                                          float recoveredValue259 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                          float recoveredValue260 = (recoveredValue258 * recoveredValue259);
                                          return (float)(recoveredValue260);
                                       }
                                       return (float)(arg4);
                                    }
                                 }
                              }
                              }
                              case 2: {
                              com.spire.presentation.packages.sprhnr recoveredValue261 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                              com.spire.presentation.packages.sprhnr recoveredValue262 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                              if (((java.lang.Object)(recoveredValue261)) == ((java.lang.Object)(recoveredValue262))) {
                                 com.spire.presentation.packages.sprvnr recoveredValue263 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                 float recoveredValue264 = ((com.spire.presentation.packages.sprvnr)(recoveredValue263)).spr_u2020_;
                                 float recoveredValue265 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                 float recoveredValue266 = (recoveredValue264 * recoveredValue265);
                                 return (float)(recoveredValue266);
                              } else {
                                 com.spire.presentation.packages.sprhnr recoveredValue267 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                 com.spire.presentation.packages.sprhnr recoveredValue268 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                 if (!(((java.lang.Object)(recoveredValue267)) != ((java.lang.Object)(recoveredValue268)))) {
                                    com.spire.presentation.packages.sprvnr recoveredValue269 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                    float recoveredValue270 = ((com.spire.presentation.packages.sprvnr)(recoveredValue269)).spr_u2020_;
                                    float recoveredValue271 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                    float recoveredValue272 = (recoveredValue270 * recoveredValue271);
                                    return (float)(recoveredValue272);
                                 }
                                 return (float)(arg4);
                              }
                              }
                              case 18: {
                              com.spire.presentation.packages.sprhnr recoveredValue273 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                              com.spire.presentation.packages.sprhnr recoveredValue274 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                              if (((java.lang.Object)(recoveredValue273)) == ((java.lang.Object)(recoveredValue274))) {
                                 com.spire.presentation.packages.sprvnr recoveredValue275 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                 float recoveredValue276 = ((com.spire.presentation.packages.sprvnr)(recoveredValue275)).spr_u2031_;
                                 float recoveredValue277 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                 float recoveredValue278 = (recoveredValue276 * recoveredValue277);
                                 return (float)(recoveredValue278);
                              } else {
                                 com.spire.presentation.packages.sprhnr recoveredValue279 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                 com.spire.presentation.packages.sprhnr recoveredValue280 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                 if (!(((java.lang.Object)(recoveredValue279)) != ((java.lang.Object)(recoveredValue280)))) {
                                    com.spire.presentation.packages.sprvnr recoveredValue281 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                    float recoveredValue282 = ((com.spire.presentation.packages.sprvnr)(recoveredValue281)).spr_u2031_;
                                    float recoveredValue283 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                    float recoveredValue284 = (recoveredValue282 * recoveredValue283);
                                    return (float)(recoveredValue284);
                                 }
                                 return (float)(arg4);
                              }
                              }
                              default: {
                              return (float)(arg4);
                              }
                           }
                        }
                        }
                        case 18: {
                        com.spire.presentation.Shape recoveredValue285 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg3), (com.spire.presentation.packages.sprair)(recoveredValue97));
                        com.spire.presentation.Shape recoveredValue286 = recoveredValue285;
                        com.spire.presentation.packages.sprhnr recoveredValue287 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                        com.spire.presentation.packages.sprhnr recoveredValue288 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                        if (((java.lang.Object)(recoveredValue287)) == ((java.lang.Object)(recoveredValue288))) {
                           float recoveredValue289 = ((com.spire.presentation.Shape)(recoveredValue286)).getLeft();
                           float recoveredValue290 = ((com.spire.presentation.Shape)(recoveredValue286)).getWidth();
                           float recoveredValue291 = (recoveredValue289 + recoveredValue290);
                           return (float)(recoveredValue291);
                        } else {
                           com.spire.presentation.packages.sprhnr recoveredValue292 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                           com.spire.presentation.packages.sprhnr recoveredValue293 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                           if (!(((java.lang.Object)(recoveredValue292)) != ((java.lang.Object)(recoveredValue293)))) {
                              float recoveredValue294 = ((com.spire.presentation.Shape)(recoveredValue286)).getLeft();
                              float recoveredValue295 = ((com.spire.presentation.Shape)(recoveredValue286)).getWidth();
                              float recoveredValue296 = (recoveredValue294 + recoveredValue295);
                              return (float)(recoveredValue296);
                           }
                           int[] recoveredValue297 = com.spire.presentation.packages.spruhr.spr_u2031_;
                           com.spire.presentation.packages.sprrjr recoveredValue298 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u203C_;
                           int recoveredValue299 = ((com.spire.presentation.packages.sprrjr)(recoveredValue298)).ordinal();
                           int recoveredValue300 = recoveredValue297[recoveredValue299];
                           switch (recoveredValue300) {
                              case 1: {
                              com.spire.presentation.packages.sprlir recoveredValue301 = (com.spire.presentation.packages.sprlir)(arg1);
                              looprecoveredValue302: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprlir recoveredValue303 = (com.spire.presentation.packages.sprlir)(recoveredValue301);
                                    recoveredValue301 = recoveredValue303;
                                    continue looprecoveredValue302;
                                 } else {
                                    com.spire.presentation.packages.sprhnr recoveredValue304 = ((com.spire.presentation.packages.sprlir)(recoveredValue301)).spr_u00B6_;
                                    com.spire.presentation.packages.sprhnr recoveredValue305 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                    if (((java.lang.Object)(recoveredValue304)) == ((java.lang.Object)(recoveredValue305))) {
                                       com.spire.presentation.packages.sprvnr recoveredValue306 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                       float recoveredValue307 = ((com.spire.presentation.packages.sprvnr)(recoveredValue306)).spr_u201D_;
                                       float recoveredValue308 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                       float recoveredValue309 = (recoveredValue307 * recoveredValue308);
                                       return (float)(recoveredValue309);
                                    } else {
                                       com.spire.presentation.packages.sprhnr recoveredValue310 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                       com.spire.presentation.packages.sprhnr recoveredValue311 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                       if (!(((java.lang.Object)(recoveredValue310)) != ((java.lang.Object)(recoveredValue311)))) {
                                          com.spire.presentation.packages.sprvnr recoveredValue312 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                          float recoveredValue313 = ((com.spire.presentation.packages.sprvnr)(recoveredValue312)).spr_u201D_;
                                          float recoveredValue314 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                          float recoveredValue315 = (recoveredValue313 * recoveredValue314);
                                          return (float)(recoveredValue315);
                                       }
                                       return (float)(arg4);
                                    }
                                 }
                              }
                              }
                              case 2: {
                              com.spire.presentation.packages.sprhnr recoveredValue316 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                              com.spire.presentation.packages.sprhnr recoveredValue317 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                              if (((java.lang.Object)(recoveredValue316)) == ((java.lang.Object)(recoveredValue317))) {
                                 com.spire.presentation.packages.sprvnr recoveredValue318 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                 float recoveredValue319 = ((com.spire.presentation.packages.sprvnr)(recoveredValue318)).spr_u2020_;
                                 float recoveredValue320 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                 float recoveredValue321 = (recoveredValue319 * recoveredValue320);
                                 return (float)(recoveredValue321);
                              } else {
                                 com.spire.presentation.packages.sprhnr recoveredValue322 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                 com.spire.presentation.packages.sprhnr recoveredValue323 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                 if (!(((java.lang.Object)(recoveredValue322)) != ((java.lang.Object)(recoveredValue323)))) {
                                    com.spire.presentation.packages.sprvnr recoveredValue324 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                    float recoveredValue325 = ((com.spire.presentation.packages.sprvnr)(recoveredValue324)).spr_u2020_;
                                    float recoveredValue326 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                    float recoveredValue327 = (recoveredValue325 * recoveredValue326);
                                    return (float)(recoveredValue327);
                                 }
                                 return (float)(arg4);
                              }
                              }
                              case 18: {
                              com.spire.presentation.packages.sprhnr recoveredValue328 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                              com.spire.presentation.packages.sprhnr recoveredValue329 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                              if (((java.lang.Object)(recoveredValue328)) == ((java.lang.Object)(recoveredValue329))) {
                                 com.spire.presentation.packages.sprvnr recoveredValue330 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                 float recoveredValue331 = ((com.spire.presentation.packages.sprvnr)(recoveredValue330)).spr_u2031_;
                                 float recoveredValue332 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                 float recoveredValue333 = (recoveredValue331 * recoveredValue332);
                                 return (float)(recoveredValue333);
                              } else {
                                 com.spire.presentation.packages.sprhnr recoveredValue334 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                 com.spire.presentation.packages.sprhnr recoveredValue335 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                 if (!(((java.lang.Object)(recoveredValue334)) != ((java.lang.Object)(recoveredValue335)))) {
                                    com.spire.presentation.packages.sprvnr recoveredValue336 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                    float recoveredValue337 = ((com.spire.presentation.packages.sprvnr)(recoveredValue336)).spr_u2031_;
                                    float recoveredValue338 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                    float recoveredValue339 = (recoveredValue337 * recoveredValue338);
                                    return (float)(recoveredValue339);
                                 }
                                 return (float)(arg4);
                              }
                              }
                              default: {
                              return (float)(arg4);
                              }
                           }
                        }
                        }
                        default: {
                        int[] recoveredValue340 = com.spire.presentation.packages.spruhr.spr_u2031_;
                        com.spire.presentation.packages.sprrjr recoveredValue341 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u203C_;
                        int recoveredValue342 = ((com.spire.presentation.packages.sprrjr)(recoveredValue341)).ordinal();
                        int recoveredValue343 = recoveredValue340[recoveredValue342];
                        switch (recoveredValue343) {
                           case 1: {
                           com.spire.presentation.packages.sprlir recoveredValue344 = (com.spire.presentation.packages.sprlir)(arg1);
                           looprecoveredValue345: while (true) {
                              if (0 != 0) {
                                 com.spire.presentation.packages.sprlir recoveredValue346 = (com.spire.presentation.packages.sprlir)(recoveredValue344);
                                 recoveredValue344 = recoveredValue346;
                                 continue looprecoveredValue345;
                              } else {
                                 com.spire.presentation.packages.sprhnr recoveredValue347 = ((com.spire.presentation.packages.sprlir)(recoveredValue344)).spr_u00B6_;
                                 com.spire.presentation.packages.sprhnr recoveredValue348 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                 if (((java.lang.Object)(recoveredValue347)) == ((java.lang.Object)(recoveredValue348))) {
                                    com.spire.presentation.packages.sprvnr recoveredValue349 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                    float recoveredValue350 = ((com.spire.presentation.packages.sprvnr)(recoveredValue349)).spr_u201D_;
                                    float recoveredValue351 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                    float recoveredValue352 = (recoveredValue350 * recoveredValue351);
                                    return (float)(recoveredValue352);
                                 } else {
                                    com.spire.presentation.packages.sprhnr recoveredValue353 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                    com.spire.presentation.packages.sprhnr recoveredValue354 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                    if (!(((java.lang.Object)(recoveredValue353)) != ((java.lang.Object)(recoveredValue354)))) {
                                       com.spire.presentation.packages.sprvnr recoveredValue355 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                       float recoveredValue356 = ((com.spire.presentation.packages.sprvnr)(recoveredValue355)).spr_u201D_;
                                       float recoveredValue357 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                       float recoveredValue358 = (recoveredValue356 * recoveredValue357);
                                       return (float)(recoveredValue358);
                                    }
                                    return (float)(arg4);
                                 }
                              }
                           }
                           }
                           case 2: {
                           com.spire.presentation.packages.sprhnr recoveredValue359 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                           com.spire.presentation.packages.sprhnr recoveredValue360 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                           if (((java.lang.Object)(recoveredValue359)) == ((java.lang.Object)(recoveredValue360))) {
                              com.spire.presentation.packages.sprvnr recoveredValue361 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                              float recoveredValue362 = ((com.spire.presentation.packages.sprvnr)(recoveredValue361)).spr_u2020_;
                              float recoveredValue363 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                              float recoveredValue364 = (recoveredValue362 * recoveredValue363);
                              return (float)(recoveredValue364);
                           } else {
                              com.spire.presentation.packages.sprhnr recoveredValue365 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                              com.spire.presentation.packages.sprhnr recoveredValue366 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                              if (!(((java.lang.Object)(recoveredValue365)) != ((java.lang.Object)(recoveredValue366)))) {
                                 com.spire.presentation.packages.sprvnr recoveredValue367 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                 float recoveredValue368 = ((com.spire.presentation.packages.sprvnr)(recoveredValue367)).spr_u2020_;
                                 float recoveredValue369 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                 float recoveredValue370 = (recoveredValue368 * recoveredValue369);
                                 return (float)(recoveredValue370);
                              }
                              return (float)(arg4);
                           }
                           }
                           case 18: {
                           com.spire.presentation.packages.sprhnr recoveredValue371 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                           com.spire.presentation.packages.sprhnr recoveredValue372 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                           if (((java.lang.Object)(recoveredValue371)) == ((java.lang.Object)(recoveredValue372))) {
                              com.spire.presentation.packages.sprvnr recoveredValue373 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                              float recoveredValue374 = ((com.spire.presentation.packages.sprvnr)(recoveredValue373)).spr_u2031_;
                              float recoveredValue375 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                              float recoveredValue376 = (recoveredValue374 * recoveredValue375);
                              return (float)(recoveredValue376);
                           } else {
                              com.spire.presentation.packages.sprhnr recoveredValue377 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                              com.spire.presentation.packages.sprhnr recoveredValue378 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                              if (!(((java.lang.Object)(recoveredValue377)) != ((java.lang.Object)(recoveredValue378)))) {
                                 com.spire.presentation.packages.sprvnr recoveredValue379 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                 float recoveredValue380 = ((com.spire.presentation.packages.sprvnr)(recoveredValue379)).spr_u2031_;
                                 float recoveredValue381 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                 float recoveredValue382 = (recoveredValue380 * recoveredValue381);
                                 return (float)(recoveredValue382);
                              }
                              return (float)(arg4);
                           }
                           }
                           default: {
                           return (float)(arg4);
                           }
                        }
                        }
                     }
                  } else {
                     java.lang.String recoveredValue383 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u2122_;
                     com.spire.presentation.packages.sprzmr recoveredValue384 = ((com.spire.presentation.packages.sprair)(recoveredValue97)).spr_u201D_;
                     java.lang.String recoveredValue385 = ((com.spire.presentation.packages.sprzmr)(recoveredValue384)).spr_u00AE_;
                     boolean recoveredValue386 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue383), (java.lang.String)(recoveredValue385));
                     if ((recoveredValue386 ? 1 : 0) != 0) {
                        com.spire.presentation.Shape recoveredValue387 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg3), (com.spire.presentation.packages.sprair)(recoveredValue97));
                        com.spire.presentation.Shape recoveredValue388 = recoveredValue387;
                        int[] recoveredValue389 = com.spire.presentation.packages.spruhr.spr_u2031_;
                        com.spire.presentation.packages.sprrjr recoveredValue390 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u203C_;
                        int recoveredValue391 = ((com.spire.presentation.packages.sprrjr)(recoveredValue390)).ordinal();
                        int recoveredValue392 = recoveredValue389[recoveredValue391];
                        switch (recoveredValue392) {
                           case 1: {
                           com.spire.presentation.Shape recoveredValue393 = (com.spire.presentation.Shape)(recoveredValue388);
                           com.spire.presentation.packages.sprekr recoveredValue394 = (com.spire.presentation.packages.sprekr)(this);
                           looprecoveredValue395: while (true) {
                              if (0 != 0) {
                                 com.spire.presentation.Shape recoveredValue396 = (com.spire.presentation.Shape)(recoveredValue393);
                                 com.spire.presentation.packages.sprekr recoveredValue397 = (com.spire.presentation.packages.sprekr)(recoveredValue394);
                                 recoveredValue393 = recoveredValue396;
                                 recoveredValue394 = recoveredValue397;
                                 continue looprecoveredValue395;
                              } else {
                                 com.spire.presentation.Shape recoveredValue398 = ((com.spire.presentation.packages.sprekr)(recoveredValue394)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg3), (com.spire.presentation.packages.sprair)(recoveredValue97));
                                 com.spire.presentation.Shape recoveredValue399 = recoveredValue398;
                                 com.spire.presentation.packages.sprhnr recoveredValue400 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                 com.spire.presentation.packages.sprhnr recoveredValue401 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                 if (((java.lang.Object)(recoveredValue400)) == ((java.lang.Object)(recoveredValue401))) {
                                    float recoveredValue402 = ((com.spire.presentation.Shape)(recoveredValue399)).getWidth();
                                    float recoveredValue403 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                    float recoveredValue404 = (recoveredValue402 * recoveredValue403);
                                    return (float)(recoveredValue404);
                                 } else {
                                    com.spire.presentation.packages.sprhnr recoveredValue405 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                    com.spire.presentation.packages.sprhnr recoveredValue406 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                    if (!(((java.lang.Object)(recoveredValue405)) != ((java.lang.Object)(recoveredValue406)))) {
                                       float recoveredValue407 = ((com.spire.presentation.Shape)(recoveredValue399)).getWidth();
                                       float recoveredValue408 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                       float recoveredValue409 = (recoveredValue407 * recoveredValue408);
                                       return (float)(recoveredValue409);
                                    }
                                    int[] recoveredValue410 = com.spire.presentation.packages.spruhr.spr_u2031_;
                                    com.spire.presentation.packages.sprrjr recoveredValue411 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u203C_;
                                    int recoveredValue412 = ((com.spire.presentation.packages.sprrjr)(recoveredValue411)).ordinal();
                                    int recoveredValue413 = recoveredValue410[recoveredValue412];
                                    switch (recoveredValue413) {
                                       case 1: {
                                       com.spire.presentation.packages.sprlir recoveredValue414 = (com.spire.presentation.packages.sprlir)(arg1);
                                       looprecoveredValue415: while (true) {
                                          if (0 != 0) {
                                             com.spire.presentation.packages.sprlir recoveredValue416 = (com.spire.presentation.packages.sprlir)(recoveredValue414);
                                             recoveredValue414 = recoveredValue416;
                                             continue looprecoveredValue415;
                                          } else {
                                             com.spire.presentation.packages.sprhnr recoveredValue417 = ((com.spire.presentation.packages.sprlir)(recoveredValue414)).spr_u00B6_;
                                             com.spire.presentation.packages.sprhnr recoveredValue418 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                             if (((java.lang.Object)(recoveredValue417)) == ((java.lang.Object)(recoveredValue418))) {
                                                com.spire.presentation.packages.sprvnr recoveredValue419 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                                float recoveredValue420 = ((com.spire.presentation.packages.sprvnr)(recoveredValue419)).spr_u201D_;
                                                float recoveredValue421 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                                float recoveredValue422 = (recoveredValue420 * recoveredValue421);
                                                return (float)(recoveredValue422);
                                             } else {
                                                com.spire.presentation.packages.sprhnr recoveredValue423 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                                com.spire.presentation.packages.sprhnr recoveredValue424 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                                if (!(((java.lang.Object)(recoveredValue423)) != ((java.lang.Object)(recoveredValue424)))) {
                                                   com.spire.presentation.packages.sprvnr recoveredValue425 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                                   float recoveredValue426 = ((com.spire.presentation.packages.sprvnr)(recoveredValue425)).spr_u201D_;
                                                   float recoveredValue427 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                                   float recoveredValue428 = (recoveredValue426 * recoveredValue427);
                                                   return (float)(recoveredValue428);
                                                }
                                                return (float)(arg4);
                                             }
                                          }
                                       }
                                       }
                                       case 2: {
                                       com.spire.presentation.packages.sprhnr recoveredValue429 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                       com.spire.presentation.packages.sprhnr recoveredValue430 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                       if (((java.lang.Object)(recoveredValue429)) == ((java.lang.Object)(recoveredValue430))) {
                                          com.spire.presentation.packages.sprvnr recoveredValue431 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                          float recoveredValue432 = ((com.spire.presentation.packages.sprvnr)(recoveredValue431)).spr_u2020_;
                                          float recoveredValue433 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                          float recoveredValue434 = (recoveredValue432 * recoveredValue433);
                                          return (float)(recoveredValue434);
                                       } else {
                                          com.spire.presentation.packages.sprhnr recoveredValue435 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                          com.spire.presentation.packages.sprhnr recoveredValue436 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                          if (!(((java.lang.Object)(recoveredValue435)) != ((java.lang.Object)(recoveredValue436)))) {
                                             com.spire.presentation.packages.sprvnr recoveredValue437 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                             float recoveredValue438 = ((com.spire.presentation.packages.sprvnr)(recoveredValue437)).spr_u2020_;
                                             float recoveredValue439 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                             float recoveredValue440 = (recoveredValue438 * recoveredValue439);
                                             return (float)(recoveredValue440);
                                          }
                                          return (float)(arg4);
                                       }
                                       }
                                       case 18: {
                                       com.spire.presentation.packages.sprhnr recoveredValue441 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                       com.spire.presentation.packages.sprhnr recoveredValue442 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                       if (((java.lang.Object)(recoveredValue441)) == ((java.lang.Object)(recoveredValue442))) {
                                          com.spire.presentation.packages.sprvnr recoveredValue443 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                          float recoveredValue444 = ((com.spire.presentation.packages.sprvnr)(recoveredValue443)).spr_u2031_;
                                          float recoveredValue445 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                          float recoveredValue446 = (recoveredValue444 * recoveredValue445);
                                          return (float)(recoveredValue446);
                                       } else {
                                          com.spire.presentation.packages.sprhnr recoveredValue447 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                          com.spire.presentation.packages.sprhnr recoveredValue448 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                          if (!(((java.lang.Object)(recoveredValue447)) != ((java.lang.Object)(recoveredValue448)))) {
                                             com.spire.presentation.packages.sprvnr recoveredValue449 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                             float recoveredValue450 = ((com.spire.presentation.packages.sprvnr)(recoveredValue449)).spr_u2031_;
                                             float recoveredValue451 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                             float recoveredValue452 = (recoveredValue450 * recoveredValue451);
                                             return (float)(recoveredValue452);
                                          }
                                          return (float)(arg4);
                                       }
                                       }
                                       default: {
                                       return (float)(arg4);
                                       }
                                    }
                                 }
                              }
                           }
                           }
                           case 2: {
                           com.spire.presentation.Shape recoveredValue453 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg3), (com.spire.presentation.packages.sprair)(recoveredValue97));
                           com.spire.presentation.Shape recoveredValue454 = recoveredValue453;
                           com.spire.presentation.packages.sprhnr recoveredValue455 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                           com.spire.presentation.packages.sprhnr recoveredValue456 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                           if (((java.lang.Object)(recoveredValue455)) == ((java.lang.Object)(recoveredValue456))) {
                              float recoveredValue457 = ((com.spire.presentation.Shape)(recoveredValue454)).getHeight();
                              float recoveredValue458 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                              float recoveredValue459 = (recoveredValue457 * recoveredValue458);
                              return (float)(recoveredValue459);
                           } else {
                              com.spire.presentation.packages.sprhnr recoveredValue460 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                              com.spire.presentation.packages.sprhnr recoveredValue461 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                              if (!(((java.lang.Object)(recoveredValue460)) != ((java.lang.Object)(recoveredValue461)))) {
                                 float recoveredValue462 = ((com.spire.presentation.Shape)(recoveredValue454)).getHeight();
                                 float recoveredValue463 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                 float recoveredValue464 = (recoveredValue462 * recoveredValue463);
                                 return (float)(recoveredValue464);
                              }
                              int[] recoveredValue465 = com.spire.presentation.packages.spruhr.spr_u2031_;
                              com.spire.presentation.packages.sprrjr recoveredValue466 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u203C_;
                              int recoveredValue467 = ((com.spire.presentation.packages.sprrjr)(recoveredValue466)).ordinal();
                              int recoveredValue468 = recoveredValue465[recoveredValue467];
                              switch (recoveredValue468) {
                                 case 1: {
                                 com.spire.presentation.packages.sprlir recoveredValue469 = (com.spire.presentation.packages.sprlir)(arg1);
                                 looprecoveredValue470: while (true) {
                                    if (0 != 0) {
                                       com.spire.presentation.packages.sprlir recoveredValue471 = (com.spire.presentation.packages.sprlir)(recoveredValue469);
                                       recoveredValue469 = recoveredValue471;
                                       continue looprecoveredValue470;
                                    } else {
                                       com.spire.presentation.packages.sprhnr recoveredValue472 = ((com.spire.presentation.packages.sprlir)(recoveredValue469)).spr_u00B6_;
                                       com.spire.presentation.packages.sprhnr recoveredValue473 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                       if (((java.lang.Object)(recoveredValue472)) == ((java.lang.Object)(recoveredValue473))) {
                                          com.spire.presentation.packages.sprvnr recoveredValue474 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                          float recoveredValue475 = ((com.spire.presentation.packages.sprvnr)(recoveredValue474)).spr_u201D_;
                                          float recoveredValue476 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                          float recoveredValue477 = (recoveredValue475 * recoveredValue476);
                                          return (float)(recoveredValue477);
                                       } else {
                                          com.spire.presentation.packages.sprhnr recoveredValue478 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                          com.spire.presentation.packages.sprhnr recoveredValue479 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                          if (!(((java.lang.Object)(recoveredValue478)) != ((java.lang.Object)(recoveredValue479)))) {
                                             com.spire.presentation.packages.sprvnr recoveredValue480 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                             float recoveredValue481 = ((com.spire.presentation.packages.sprvnr)(recoveredValue480)).spr_u201D_;
                                             float recoveredValue482 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                             float recoveredValue483 = (recoveredValue481 * recoveredValue482);
                                             return (float)(recoveredValue483);
                                          }
                                          return (float)(arg4);
                                       }
                                    }
                                 }
                                 }
                                 case 2: {
                                 com.spire.presentation.packages.sprhnr recoveredValue484 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                 com.spire.presentation.packages.sprhnr recoveredValue485 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                 if (((java.lang.Object)(recoveredValue484)) == ((java.lang.Object)(recoveredValue485))) {
                                    com.spire.presentation.packages.sprvnr recoveredValue486 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                    float recoveredValue487 = ((com.spire.presentation.packages.sprvnr)(recoveredValue486)).spr_u2020_;
                                    float recoveredValue488 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                    float recoveredValue489 = (recoveredValue487 * recoveredValue488);
                                    return (float)(recoveredValue489);
                                 } else {
                                    com.spire.presentation.packages.sprhnr recoveredValue490 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                    com.spire.presentation.packages.sprhnr recoveredValue491 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                    if (!(((java.lang.Object)(recoveredValue490)) != ((java.lang.Object)(recoveredValue491)))) {
                                       com.spire.presentation.packages.sprvnr recoveredValue492 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                       float recoveredValue493 = ((com.spire.presentation.packages.sprvnr)(recoveredValue492)).spr_u2020_;
                                       float recoveredValue494 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                       float recoveredValue495 = (recoveredValue493 * recoveredValue494);
                                       return (float)(recoveredValue495);
                                    }
                                    return (float)(arg4);
                                 }
                                 }
                                 case 18: {
                                 com.spire.presentation.packages.sprhnr recoveredValue496 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                 com.spire.presentation.packages.sprhnr recoveredValue497 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                 if (((java.lang.Object)(recoveredValue496)) == ((java.lang.Object)(recoveredValue497))) {
                                    com.spire.presentation.packages.sprvnr recoveredValue498 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                    float recoveredValue499 = ((com.spire.presentation.packages.sprvnr)(recoveredValue498)).spr_u2031_;
                                    float recoveredValue500 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                    float recoveredValue501 = (recoveredValue499 * recoveredValue500);
                                    return (float)(recoveredValue501);
                                 } else {
                                    com.spire.presentation.packages.sprhnr recoveredValue502 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                    com.spire.presentation.packages.sprhnr recoveredValue503 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                    if (!(((java.lang.Object)(recoveredValue502)) != ((java.lang.Object)(recoveredValue503)))) {
                                       com.spire.presentation.packages.sprvnr recoveredValue504 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                       float recoveredValue505 = ((com.spire.presentation.packages.sprvnr)(recoveredValue504)).spr_u2031_;
                                       float recoveredValue506 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                       float recoveredValue507 = (recoveredValue505 * recoveredValue506);
                                       return (float)(recoveredValue507);
                                    }
                                    return (float)(arg4);
                                 }
                                 }
                                 default: {
                                 return (float)(arg4);
                                 }
                              }
                           }
                           }
                           case 3: {
                           com.spire.presentation.Shape recoveredValue508 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg3), (com.spire.presentation.packages.sprair)(recoveredValue97));
                           com.spire.presentation.Shape recoveredValue509 = recoveredValue508;
                           com.spire.presentation.packages.sprhnr recoveredValue510 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                           com.spire.presentation.packages.sprhnr recoveredValue511 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                           if (((java.lang.Object)(recoveredValue510)) == ((java.lang.Object)(recoveredValue511))) {
                              java.lang.Class recoveredValue512 = com.spire.presentation.packages.spremr.class;
                              java.lang.Object recoveredValue513 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue509), (java.lang.Class)(recoveredValue512));
                              com.spire.presentation.packages.spremr recoveredValue514 = (com.spire.presentation.packages.spremr)((java.lang.Object)(recoveredValue513));
                              float recoveredValue515 = ((com.spire.presentation.packages.spremr)(recoveredValue514)).spr_u2026_;
                              float recoveredValue516 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                              float recoveredValue517 = (recoveredValue515 * recoveredValue516);
                              return (float)(recoveredValue517);
                           } else {
                              com.spire.presentation.packages.sprhnr recoveredValue518 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                              com.spire.presentation.packages.sprhnr recoveredValue519 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                              if (!(((java.lang.Object)(recoveredValue518)) != ((java.lang.Object)(recoveredValue519)))) {
                                 java.lang.Class recoveredValue520 = com.spire.presentation.packages.spremr.class;
                                 java.lang.Object recoveredValue521 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue509), (java.lang.Class)(recoveredValue520));
                                 com.spire.presentation.packages.spremr recoveredValue522 = (com.spire.presentation.packages.spremr)((java.lang.Object)(recoveredValue521));
                                 float recoveredValue523 = ((com.spire.presentation.packages.spremr)(recoveredValue522)).spr_u2026_;
                                 float recoveredValue524 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                 float recoveredValue525 = (recoveredValue523 * recoveredValue524);
                                 return (float)(recoveredValue525);
                              }
                              int[] recoveredValue526 = com.spire.presentation.packages.spruhr.spr_u2031_;
                              com.spire.presentation.packages.sprrjr recoveredValue527 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u203C_;
                              int recoveredValue528 = ((com.spire.presentation.packages.sprrjr)(recoveredValue527)).ordinal();
                              int recoveredValue529 = recoveredValue526[recoveredValue528];
                              switch (recoveredValue529) {
                                 case 1: {
                                 com.spire.presentation.packages.sprlir recoveredValue530 = (com.spire.presentation.packages.sprlir)(arg1);
                                 looprecoveredValue531: while (true) {
                                    if (0 != 0) {
                                       com.spire.presentation.packages.sprlir recoveredValue532 = (com.spire.presentation.packages.sprlir)(recoveredValue530);
                                       recoveredValue530 = recoveredValue532;
                                       continue looprecoveredValue531;
                                    } else {
                                       com.spire.presentation.packages.sprhnr recoveredValue533 = ((com.spire.presentation.packages.sprlir)(recoveredValue530)).spr_u00B6_;
                                       com.spire.presentation.packages.sprhnr recoveredValue534 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                       if (((java.lang.Object)(recoveredValue533)) == ((java.lang.Object)(recoveredValue534))) {
                                          com.spire.presentation.packages.sprvnr recoveredValue535 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                          float recoveredValue536 = ((com.spire.presentation.packages.sprvnr)(recoveredValue535)).spr_u201D_;
                                          float recoveredValue537 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                          float recoveredValue538 = (recoveredValue536 * recoveredValue537);
                                          return (float)(recoveredValue538);
                                       } else {
                                          com.spire.presentation.packages.sprhnr recoveredValue539 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                          com.spire.presentation.packages.sprhnr recoveredValue540 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                          if (!(((java.lang.Object)(recoveredValue539)) != ((java.lang.Object)(recoveredValue540)))) {
                                             com.spire.presentation.packages.sprvnr recoveredValue541 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                             float recoveredValue542 = ((com.spire.presentation.packages.sprvnr)(recoveredValue541)).spr_u201D_;
                                             float recoveredValue543 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                             float recoveredValue544 = (recoveredValue542 * recoveredValue543);
                                             return (float)(recoveredValue544);
                                          }
                                          return (float)(arg4);
                                       }
                                    }
                                 }
                                 }
                                 case 2: {
                                 com.spire.presentation.packages.sprhnr recoveredValue545 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                 com.spire.presentation.packages.sprhnr recoveredValue546 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                 if (((java.lang.Object)(recoveredValue545)) == ((java.lang.Object)(recoveredValue546))) {
                                    com.spire.presentation.packages.sprvnr recoveredValue547 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                    float recoveredValue548 = ((com.spire.presentation.packages.sprvnr)(recoveredValue547)).spr_u2020_;
                                    float recoveredValue549 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                    float recoveredValue550 = (recoveredValue548 * recoveredValue549);
                                    return (float)(recoveredValue550);
                                 } else {
                                    com.spire.presentation.packages.sprhnr recoveredValue551 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                    com.spire.presentation.packages.sprhnr recoveredValue552 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                    if (!(((java.lang.Object)(recoveredValue551)) != ((java.lang.Object)(recoveredValue552)))) {
                                       com.spire.presentation.packages.sprvnr recoveredValue553 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                       float recoveredValue554 = ((com.spire.presentation.packages.sprvnr)(recoveredValue553)).spr_u2020_;
                                       float recoveredValue555 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                       float recoveredValue556 = (recoveredValue554 * recoveredValue555);
                                       return (float)(recoveredValue556);
                                    }
                                    return (float)(arg4);
                                 }
                                 }
                                 case 18: {
                                 com.spire.presentation.packages.sprhnr recoveredValue557 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                 com.spire.presentation.packages.sprhnr recoveredValue558 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                 if (((java.lang.Object)(recoveredValue557)) == ((java.lang.Object)(recoveredValue558))) {
                                    com.spire.presentation.packages.sprvnr recoveredValue559 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                    float recoveredValue560 = ((com.spire.presentation.packages.sprvnr)(recoveredValue559)).spr_u2031_;
                                    float recoveredValue561 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                    float recoveredValue562 = (recoveredValue560 * recoveredValue561);
                                    return (float)(recoveredValue562);
                                 } else {
                                    com.spire.presentation.packages.sprhnr recoveredValue563 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                    com.spire.presentation.packages.sprhnr recoveredValue564 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                    if (!(((java.lang.Object)(recoveredValue563)) != ((java.lang.Object)(recoveredValue564)))) {
                                       com.spire.presentation.packages.sprvnr recoveredValue565 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                       float recoveredValue566 = ((com.spire.presentation.packages.sprvnr)(recoveredValue565)).spr_u2031_;
                                       float recoveredValue567 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                       float recoveredValue568 = (recoveredValue566 * recoveredValue567);
                                       return (float)(recoveredValue568);
                                    }
                                    return (float)(arg4);
                                 }
                                 }
                                 default: {
                                 return (float)(arg4);
                                 }
                              }
                           }
                           }
                           case 18: {
                           com.spire.presentation.Shape recoveredValue569 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg3), (com.spire.presentation.packages.sprair)(recoveredValue97));
                           com.spire.presentation.Shape recoveredValue570 = recoveredValue569;
                           com.spire.presentation.packages.sprhnr recoveredValue571 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                           com.spire.presentation.packages.sprhnr recoveredValue572 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                           if (((java.lang.Object)(recoveredValue571)) == ((java.lang.Object)(recoveredValue572))) {
                              float recoveredValue573 = ((com.spire.presentation.Shape)(recoveredValue570)).getLeft();
                              float recoveredValue574 = ((com.spire.presentation.Shape)(recoveredValue570)).getWidth();
                              float recoveredValue575 = (recoveredValue573 + recoveredValue574);
                              return (float)(recoveredValue575);
                           } else {
                              com.spire.presentation.packages.sprhnr recoveredValue576 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                              com.spire.presentation.packages.sprhnr recoveredValue577 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                              if (!(((java.lang.Object)(recoveredValue576)) != ((java.lang.Object)(recoveredValue577)))) {
                                 float recoveredValue578 = ((com.spire.presentation.Shape)(recoveredValue570)).getLeft();
                                 float recoveredValue579 = ((com.spire.presentation.Shape)(recoveredValue570)).getWidth();
                                 float recoveredValue580 = (recoveredValue578 + recoveredValue579);
                                 return (float)(recoveredValue580);
                              }
                              int[] recoveredValue581 = com.spire.presentation.packages.spruhr.spr_u2031_;
                              com.spire.presentation.packages.sprrjr recoveredValue582 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u203C_;
                              int recoveredValue583 = ((com.spire.presentation.packages.sprrjr)(recoveredValue582)).ordinal();
                              int recoveredValue584 = recoveredValue581[recoveredValue583];
                              switch (recoveredValue584) {
                                 case 1: {
                                 com.spire.presentation.packages.sprlir recoveredValue585 = (com.spire.presentation.packages.sprlir)(arg1);
                                 looprecoveredValue586: while (true) {
                                    if (0 != 0) {
                                       com.spire.presentation.packages.sprlir recoveredValue587 = (com.spire.presentation.packages.sprlir)(recoveredValue585);
                                       recoveredValue585 = recoveredValue587;
                                       continue looprecoveredValue586;
                                    } else {
                                       com.spire.presentation.packages.sprhnr recoveredValue588 = ((com.spire.presentation.packages.sprlir)(recoveredValue585)).spr_u00B6_;
                                       com.spire.presentation.packages.sprhnr recoveredValue589 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                       if (((java.lang.Object)(recoveredValue588)) == ((java.lang.Object)(recoveredValue589))) {
                                          com.spire.presentation.packages.sprvnr recoveredValue590 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                          float recoveredValue591 = ((com.spire.presentation.packages.sprvnr)(recoveredValue590)).spr_u201D_;
                                          float recoveredValue592 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                          float recoveredValue593 = (recoveredValue591 * recoveredValue592);
                                          return (float)(recoveredValue593);
                                       } else {
                                          com.spire.presentation.packages.sprhnr recoveredValue594 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                          com.spire.presentation.packages.sprhnr recoveredValue595 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                          if (!(((java.lang.Object)(recoveredValue594)) != ((java.lang.Object)(recoveredValue595)))) {
                                             com.spire.presentation.packages.sprvnr recoveredValue596 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                             float recoveredValue597 = ((com.spire.presentation.packages.sprvnr)(recoveredValue596)).spr_u201D_;
                                             float recoveredValue598 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                             float recoveredValue599 = (recoveredValue597 * recoveredValue598);
                                             return (float)(recoveredValue599);
                                          }
                                          return (float)(arg4);
                                       }
                                    }
                                 }
                                 }
                                 case 2: {
                                 com.spire.presentation.packages.sprhnr recoveredValue600 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                 com.spire.presentation.packages.sprhnr recoveredValue601 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                 if (((java.lang.Object)(recoveredValue600)) == ((java.lang.Object)(recoveredValue601))) {
                                    com.spire.presentation.packages.sprvnr recoveredValue602 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                    float recoveredValue603 = ((com.spire.presentation.packages.sprvnr)(recoveredValue602)).spr_u2020_;
                                    float recoveredValue604 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                    float recoveredValue605 = (recoveredValue603 * recoveredValue604);
                                    return (float)(recoveredValue605);
                                 } else {
                                    com.spire.presentation.packages.sprhnr recoveredValue606 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                    com.spire.presentation.packages.sprhnr recoveredValue607 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                    if (!(((java.lang.Object)(recoveredValue606)) != ((java.lang.Object)(recoveredValue607)))) {
                                       com.spire.presentation.packages.sprvnr recoveredValue608 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                       float recoveredValue609 = ((com.spire.presentation.packages.sprvnr)(recoveredValue608)).spr_u2020_;
                                       float recoveredValue610 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                       float recoveredValue611 = (recoveredValue609 * recoveredValue610);
                                       return (float)(recoveredValue611);
                                    }
                                    return (float)(arg4);
                                 }
                                 }
                                 case 18: {
                                 com.spire.presentation.packages.sprhnr recoveredValue612 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                 com.spire.presentation.packages.sprhnr recoveredValue613 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                 if (((java.lang.Object)(recoveredValue612)) == ((java.lang.Object)(recoveredValue613))) {
                                    com.spire.presentation.packages.sprvnr recoveredValue614 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                    float recoveredValue615 = ((com.spire.presentation.packages.sprvnr)(recoveredValue614)).spr_u2031_;
                                    float recoveredValue616 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                    float recoveredValue617 = (recoveredValue615 * recoveredValue616);
                                    return (float)(recoveredValue617);
                                 } else {
                                    com.spire.presentation.packages.sprhnr recoveredValue618 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                    com.spire.presentation.packages.sprhnr recoveredValue619 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                    if (!(((java.lang.Object)(recoveredValue618)) != ((java.lang.Object)(recoveredValue619)))) {
                                       com.spire.presentation.packages.sprvnr recoveredValue620 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                       float recoveredValue621 = ((com.spire.presentation.packages.sprvnr)(recoveredValue620)).spr_u2031_;
                                       float recoveredValue622 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                       float recoveredValue623 = (recoveredValue621 * recoveredValue622);
                                       return (float)(recoveredValue623);
                                    }
                                    return (float)(arg4);
                                 }
                                 }
                                 default: {
                                 return (float)(arg4);
                                 }
                              }
                           }
                           }
                           default: {
                           int[] recoveredValue624 = com.spire.presentation.packages.spruhr.spr_u2031_;
                           com.spire.presentation.packages.sprrjr recoveredValue625 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u203C_;
                           int recoveredValue626 = ((com.spire.presentation.packages.sprrjr)(recoveredValue625)).ordinal();
                           int recoveredValue627 = recoveredValue624[recoveredValue626];
                           switch (recoveredValue627) {
                              case 1: {
                              com.spire.presentation.packages.sprlir recoveredValue628 = (com.spire.presentation.packages.sprlir)(arg1);
                              looprecoveredValue629: while (true) {
                                 if (0 != 0) {
                                    com.spire.presentation.packages.sprlir recoveredValue630 = (com.spire.presentation.packages.sprlir)(recoveredValue628);
                                    recoveredValue628 = recoveredValue630;
                                    continue looprecoveredValue629;
                                 } else {
                                    com.spire.presentation.packages.sprhnr recoveredValue631 = ((com.spire.presentation.packages.sprlir)(recoveredValue628)).spr_u00B6_;
                                    com.spire.presentation.packages.sprhnr recoveredValue632 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                                    if (((java.lang.Object)(recoveredValue631)) == ((java.lang.Object)(recoveredValue632))) {
                                       com.spire.presentation.packages.sprvnr recoveredValue633 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                       float recoveredValue634 = ((com.spire.presentation.packages.sprvnr)(recoveredValue633)).spr_u201D_;
                                       float recoveredValue635 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                       float recoveredValue636 = (recoveredValue634 * recoveredValue635);
                                       return (float)(recoveredValue636);
                                    } else {
                                       com.spire.presentation.packages.sprhnr recoveredValue637 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                       com.spire.presentation.packages.sprhnr recoveredValue638 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                       if (!(((java.lang.Object)(recoveredValue637)) != ((java.lang.Object)(recoveredValue638)))) {
                                          com.spire.presentation.packages.sprvnr recoveredValue639 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                          float recoveredValue640 = ((com.spire.presentation.packages.sprvnr)(recoveredValue639)).spr_u201D_;
                                          float recoveredValue641 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                          float recoveredValue642 = (recoveredValue640 * recoveredValue641);
                                          return (float)(recoveredValue642);
                                       }
                                       return (float)(arg4);
                                    }
                                 }
                              }
                              }
                              case 2: {
                              com.spire.presentation.packages.sprhnr recoveredValue643 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                              com.spire.presentation.packages.sprhnr recoveredValue644 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                              if (((java.lang.Object)(recoveredValue643)) == ((java.lang.Object)(recoveredValue644))) {
                                 com.spire.presentation.packages.sprvnr recoveredValue645 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                 float recoveredValue646 = ((com.spire.presentation.packages.sprvnr)(recoveredValue645)).spr_u2020_;
                                 float recoveredValue647 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                 float recoveredValue648 = (recoveredValue646 * recoveredValue647);
                                 return (float)(recoveredValue648);
                              } else {
                                 com.spire.presentation.packages.sprhnr recoveredValue649 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                 com.spire.presentation.packages.sprhnr recoveredValue650 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                 if (!(((java.lang.Object)(recoveredValue649)) != ((java.lang.Object)(recoveredValue650)))) {
                                    com.spire.presentation.packages.sprvnr recoveredValue651 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                    float recoveredValue652 = ((com.spire.presentation.packages.sprvnr)(recoveredValue651)).spr_u2020_;
                                    float recoveredValue653 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                    float recoveredValue654 = (recoveredValue652 * recoveredValue653);
                                    return (float)(recoveredValue654);
                                 }
                                 return (float)(arg4);
                              }
                              }
                              case 18: {
                              com.spire.presentation.packages.sprhnr recoveredValue655 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                              com.spire.presentation.packages.sprhnr recoveredValue656 = com.spire.presentation.packages.sprhnr.spr_u203C_;
                              if (((java.lang.Object)(recoveredValue655)) == ((java.lang.Object)(recoveredValue656))) {
                                 com.spire.presentation.packages.sprvnr recoveredValue657 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                 float recoveredValue658 = ((com.spire.presentation.packages.sprvnr)(recoveredValue657)).spr_u2031_;
                                 float recoveredValue659 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                 float recoveredValue660 = (recoveredValue658 * recoveredValue659);
                                 return (float)(recoveredValue660);
                              } else {
                                 com.spire.presentation.packages.sprhnr recoveredValue661 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00B6_;
                                 com.spire.presentation.packages.sprhnr recoveredValue662 = com.spire.presentation.packages.sprhnr.spr_u2026_;
                                 if (!(((java.lang.Object)(recoveredValue661)) != ((java.lang.Object)(recoveredValue662)))) {
                                    com.spire.presentation.packages.sprvnr recoveredValue663 = ((com.spire.presentation.packages.sprair)(arg2)).spr_u2046_;
                                    float recoveredValue664 = ((com.spire.presentation.packages.sprvnr)(recoveredValue663)).spr_u2031_;
                                    float recoveredValue665 = ((com.spire.presentation.packages.sprlir)(arg1)).spr_u00AE_;
                                    float recoveredValue666 = (recoveredValue664 * recoveredValue665);
                                    return (float)(recoveredValue666);
                                 }
                                 return (float)(arg4);
                              }
                              }
                              default: {
                              return (float)(arg4);
                              }
                           }
                           }
                        }
                     } else {
                        java.util.Iterator recoveredValue667 = (java.util.Iterator)(recoveredValue48);
                        recoveredValue49 = recoveredValue667;
                        continue looprecoveredValue50;
                     }
                  }
               } else {
                  java.util.Iterator recoveredValue668 = (java.util.Iterator)(recoveredValue48);
                  recoveredValue49 = recoveredValue668;
                  continue looprecoveredValue50;
               }
            }
         }
      }
   }


   public sprekr() {
      super();
      return;
   }

   private float spr_u2447__u2540_(com.spire.presentation.packages.sprphja arg0, com.spire.presentation.packages.sprphja arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprphja)(arg0)).spr_u222B__u00AC_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprphja)(arg1)).spr_u222B__u00AC_();
      float recoveredValue2 = (recoveredValue0 / recoveredValue1);
      float recoveredValue3 = recoveredValue2;
      float recoveredValue4 = ((com.spire.presentation.packages.sprphja)(arg1)).spr_u2525__uFEFF__u2014_();
      float recoveredValue5 = (recoveredValue4 * recoveredValue3);
      float recoveredValue6 = ((com.spire.presentation.packages.sprphja)(arg0)).spr_u2525__uFEFF__u2014_();
      int recoveredValue7 = (recoveredValue5 > recoveredValue6 ? 1 : recoveredValue5 == recoveredValue6 ? 0 : -1);
      if (recoveredValue7 <= 0) {
         return (float)(recoveredValue3);
      } else {
         float recoveredValue8 = ((com.spire.presentation.packages.sprphja)(arg0)).spr_u2525__uFEFF__u2014_();
         float recoveredValue9 = ((com.spire.presentation.packages.sprphja)(arg1)).spr_u2525__uFEFF__u2014_();
         float recoveredValue10 = (recoveredValue8 / recoveredValue9);
         float recoveredValue11 = recoveredValue10;
         return (float)(recoveredValue11);
      }
   }

   private void spr_u2556__u2540_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) throws com.spire.presentation.AppException, com.spire.presentation.DocumentEditException {
      this.spr_u252C__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.packages.spruxq recoveredValue1 = new com.spire.presentation.packages.spruxq();
      com.spire.presentation.packages.spruxq recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprzmr recoveredValue3 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u201D_;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprzmr)(recoveredValue3)).spr_u2013_;
      com.spire.presentation.packages.sprjkr recoveredValue5 = com.spire.presentation.packages.sprjkr.spr_u2031_;
      com.spire.presentation.packages.sprtgr recoveredValue6 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2046_;
      com.spire.presentation.packages.sprair recoveredValue7 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u2581__u253F_((java.lang.String)(recoveredValue4), (com.spire.presentation.packages.sprjkr)(recoveredValue5), (com.spire.presentation.packages.sprtgr)(recoveredValue6));
      com.spire.presentation.packages.sprckr recoveredValue8 = ((com.spire.presentation.packages.sprwgr)(arg0)).spr_u252B__u253F_((com.spire.presentation.packages.sprair)(recoveredValue7));
      com.spire.presentation.packages.sprckr recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.spruxq recoveredValue15;
      joinrecoveredValue10: {
if (recoveredValue8 == null) {
         recoveredValue15 = (com.spire.presentation.packages.spruxq)(recoveredValue2);
         break joinrecoveredValue10;
      } else {
         com.spire.presentation.packages.spruxq recoveredValue12 = ((com.spire.presentation.packages.sprckr)(recoveredValue9)).spr_u00B6_;
         com.spire.presentation.packages.spruxq recoveredValue13 = recoveredValue12;
         recoveredValue15 = (com.spire.presentation.packages.spruxq)(recoveredValue13);
         break joinrecoveredValue10;
      }
      }
      java.util.Iterator recoveredValue16 = ((java.lang.Iterable)(recoveredValue15)).iterator();
      java.util.Iterator recoveredValue17 = recoveredValue16;
      java.util.Iterator recoveredValue19 = (java.util.Iterator)(recoveredValue16);
      loopExitrecoveredValue18: {
looprecoveredValue20: while (true) {
         boolean recoveredValue21 = ((java.util.Iterator)(recoveredValue19)).hasNext();
         if ((recoveredValue21 ? 1 : 0) == 0) {
            
            break loopExitrecoveredValue18;
         } else {
            java.lang.Object recoveredValue23 = ((java.util.Iterator)(recoveredValue17)).next();
            com.spire.presentation.packages.sprlir recoveredValue24 = (com.spire.presentation.packages.sprlir)((java.lang.Object)(recoveredValue23));
            com.spire.presentation.packages.sprlir recoveredValue25 = recoveredValue24;
            this.spr_u233A__u2541_((com.spire.presentation.packages.sprlir)(recoveredValue25), (com.spire.presentation.packages.sprair)(arg1), (com.spire.presentation.packages.sprwgr)(arg0));
            java.util.Iterator recoveredValue26 = (java.util.Iterator)(recoveredValue17);
            recoveredValue19 = recoveredValue26;
            continue looprecoveredValue20;
         }
      }
      }
      com.spire.presentation.packages.sprwvn recoveredValue27 = this.spr_u2589__u2540_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprwvn)(null));
      com.spire.presentation.packages.sprwvn recoveredValue28 = recoveredValue27;
      com.spire.presentation.packages.sprvnr recoveredValue29 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
      com.spire.presentation.packages.sprsrr recoveredValue30 = (com.spire.presentation.packages.sprsrr)((java.lang.Object)(recoveredValue29));
      com.spire.presentation.packages.sprsrr recoveredValue31 = recoveredValue30;
      int recoveredValue32 = 0;
      int recoveredValue33 = 0;
      int recoveredValue34 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).size();
      int recoveredValue35 = (recoveredValue34 / 2);
      int recoveredValue36 = (1 + recoveredValue35);
      int recoveredValue37 = recoveredValue36;
      com.spire.presentation.packages.sprusca recoveredValue38 = com.spire.presentation.packages.sprekr.spr_u2031_;
      java.lang.String recoveredValue39 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u201D_;
      int recoveredValue40 = ((com.spire.presentation.packages.sprusca)(recoveredValue38)).spr_u2327__u2157_((java.lang.String)(recoveredValue39));
      switch ((int)(recoveredValue40)) {
         case 10: {
         com.spire.presentation.AppException recoveredValue44 = new com.spire.presentation.AppException((java.lang.String)((com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(("O\u0001q\rmHj\u0007|\u0006}Hf\u000e)\u0006f\fl\u001b)\u0001gHz\u0006h\u0003lHh\u0004n\u0007{\u0001}\u0000dH`\u001b)\u0006f\u001c)\u0001d\u0018e\rd\rg\u001cl\f("))))));
         throw recoveredValue44;
         }
         case 11: {
         int recoveredValue45 = (int)(recoveredValue32);
         int recoveredValue46 = (int)(recoveredValue33);
         looprecoveredValue47: while (true) {
            int recoveredValue53;
            int recoveredValue54;
            int recoveredValue55;
            joinrecoveredValue48: {
      if (recoveredValue46 <= recoveredValue45) {
               int recoveredValue49 = recoveredValue46 + (1);
               recoveredValue53 = (int)(recoveredValue45);
      recoveredValue54 = (int)(recoveredValue49);
      recoveredValue55 = (int)(recoveredValue49);
               break joinrecoveredValue48;
            } else {
               int recoveredValue51 = recoveredValue45 + (1);
               recoveredValue53 = (int)(recoveredValue51);
      recoveredValue54 = (int)(recoveredValue46);
      recoveredValue55 = (int)(recoveredValue46);
               break joinrecoveredValue48;
            }
            }
            int recoveredValue56 = (recoveredValue55 * recoveredValue53);
            if (recoveredValue56 <= recoveredValue37) {
               int recoveredValue57 = (int)(recoveredValue53);
               int recoveredValue58 = (int)(recoveredValue54);
               recoveredValue45 = recoveredValue57;
               recoveredValue46 = recoveredValue58;
               continue looprecoveredValue47;
            } else {
               com.spire.presentation.packages.sprusca recoveredValue59 = com.spire.presentation.packages.sprekr.spr_u2031_;
               java.lang.String recoveredValue60 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u00A9_;
               int recoveredValue61 = ((com.spire.presentation.packages.sprusca)(recoveredValue59)).spr_u2327__u2157_((java.lang.String)(recoveredValue60));
               int recoveredValue101;
               int recoveredValue102;
               float recoveredValue103;
               float recoveredValue104;
               joinrecoveredValue62: {
         switch ((int)(recoveredValue61)) {
                  case 12: {
                  int recoveredValue63 = (int)(0);
                  looprecoveredValue64: while (true) {
                     int recoveredValue65 = recoveredValue63;
                     int recoveredValue66 = 1;
                     float recoveredValue67 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2031_;
                     float recoveredValue68 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u201D_;
                     float recoveredValue69 = (recoveredValue67 + recoveredValue68);
                     float recoveredValue70 = recoveredValue69;
                     float recoveredValue71 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u203C_;
                     float recoveredValue72 = recoveredValue71;
                     recoveredValue101 = (int)(recoveredValue65);
         recoveredValue102 = (int)(recoveredValue66);
         recoveredValue103 = (float)(recoveredValue70);
         recoveredValue104 = (float)(recoveredValue72);
                     break joinrecoveredValue62;
                  }
                  }
                  case 13: {
                  int recoveredValue74 = 1;
                  int recoveredValue75 = 0;
                  float recoveredValue76 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2031_;
                  float recoveredValue77 = recoveredValue76;
                  float recoveredValue78 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u203C_;
                  float recoveredValue79 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2020_;
                  float recoveredValue80 = (recoveredValue78 + recoveredValue79);
                  float recoveredValue81 = recoveredValue80;
                  recoveredValue101 = (int)(recoveredValue74);
         recoveredValue102 = (int)(recoveredValue75);
         recoveredValue103 = (float)(recoveredValue77);
         recoveredValue104 = (float)(recoveredValue81);
                  break joinrecoveredValue62;
                  }
                  case 14: {
                  int recoveredValue83 = 0;
                  int recoveredValue84 = 0;
                  float recoveredValue85 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2031_;
                  float recoveredValue86 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u201D_;
                  float recoveredValue87 = (recoveredValue85 + recoveredValue86);
                  float recoveredValue88 = recoveredValue87;
                  float recoveredValue89 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u203C_;
                  float recoveredValue90 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2020_;
                  float recoveredValue91 = (recoveredValue89 + recoveredValue90);
                  float recoveredValue92 = recoveredValue91;
                  recoveredValue101 = (int)(recoveredValue83);
         recoveredValue102 = (int)(recoveredValue84);
         recoveredValue103 = (float)(recoveredValue88);
         recoveredValue104 = (float)(recoveredValue92);
                  break joinrecoveredValue62;
                  }
                  default: {
                  int recoveredValue94 = 1;
                  int recoveredValue95 = 1;
                  float recoveredValue96 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2031_;
                  float recoveredValue97 = recoveredValue96;
                  float recoveredValue98 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u203C_;
                  float recoveredValue99 = recoveredValue98;
                  recoveredValue101 = (int)(recoveredValue94);
         recoveredValue102 = (int)(recoveredValue95);
         recoveredValue103 = (float)(recoveredValue97);
         recoveredValue104 = (float)(recoveredValue99);
                  break joinrecoveredValue62;
                  }
               }
               }
               java.lang.Object recoveredValue105 = null;
               int recoveredValue106 = 0;
               int recoveredValue107 = 0;
               float recoveredValue108 = recoveredValue103;
               float recoveredValue109 = recoveredValue104;
               com.spire.presentation.packages.sprgeja recoveredValue111 = new com.spire.presentation.packages.sprgeja();
               com.spire.presentation.packages.sprgeja recoveredValue112 = recoveredValue111;
               com.spire.presentation.packages.sprgeja recoveredValue114 = new com.spire.presentation.packages.sprgeja();
               com.spire.presentation.packages.sprgeja recoveredValue115 = recoveredValue114;
               int recoveredValue116 = 0;
               int recoveredValue117 = 0;
               int recoveredValue119 = (int)(recoveredValue101);
               int recoveredValue120 = (int)(recoveredValue102);
               com.spire.presentation.ShapeNode recoveredValue121 = (com.spire.presentation.ShapeNode)((com.spire.presentation.ShapeNode)(recoveredValue105));
               int recoveredValue122 = (int)(recoveredValue106);
               int recoveredValue123 = (int)(recoveredValue107);
               float recoveredValue124 = (float)(recoveredValue108);
               float recoveredValue125 = (float)(recoveredValue109);
               com.spire.presentation.packages.sprgeja recoveredValue126 = (com.spire.presentation.packages.sprgeja)(recoveredValue112);
               int recoveredValue127 = (int)(recoveredValue116);
               int recoveredValue128 = (int)(recoveredValue117);
               int recoveredValue129 = (int)(0);
               int recoveredValue523;
               int recoveredValue524;
               com.spire.presentation.ShapeNode recoveredValue525;
               int recoveredValue526;
               int recoveredValue527;
               float recoveredValue528;
               float recoveredValue529;
               com.spire.presentation.packages.sprgeja recoveredValue530;
               int recoveredValue531;
               int recoveredValue532;
               loopExitrecoveredValue118: {
         looprecoveredValue130: while (true) {
                  int recoveredValue131 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).size();
                  if (recoveredValue129 >= recoveredValue131) {
                     recoveredValue523 = (int)(recoveredValue119);
         recoveredValue524 = (int)(recoveredValue120);
         recoveredValue525 = (com.spire.presentation.ShapeNode)(recoveredValue121);
         recoveredValue526 = (int)(recoveredValue122);
         recoveredValue527 = (int)(recoveredValue123);
         recoveredValue528 = (float)(recoveredValue124);
         recoveredValue529 = (float)(recoveredValue125);
         recoveredValue530 = (com.spire.presentation.packages.sprgeja)(recoveredValue126);
         recoveredValue531 = (int)(recoveredValue127);
         recoveredValue532 = (int)(recoveredValue128);
                     break loopExitrecoveredValue118;
                  } else {
                     java.lang.StringBuilder recoveredValue134 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue135 = "\"l~)1\u0006?\u0011;E\r\r?\u0015;E}";
                     java.lang.String recoveredValue136 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue135));
                     java.lang.StringBuilder recoveredValue137 = ((java.lang.StringBuilder)(recoveredValue134)).insert((int)(0), (java.lang.String)(recoveredValue136));
                     java.lang.StringBuilder recoveredValue138 = ((java.lang.StringBuilder)(recoveredValue137)).append((int)(recoveredValue128));
                     java.lang.String recoveredValue139 = "HR";
                     java.lang.String recoveredValue140 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue139));
                     java.lang.StringBuilder recoveredValue141 = ((java.lang.StringBuilder)(recoveredValue138)).append((java.lang.String)(recoveredValue140));
                     java.lang.String recoveredValue142 = ((java.lang.StringBuilder)(recoveredValue141)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue142));
                     java.lang.Object recoveredValue143 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).get((int)(recoveredValue128));
                     com.spire.presentation.packages.sprair recoveredValue144 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue143));
                     com.spire.presentation.Shape recoveredValue145 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue144));
                     com.spire.presentation.Shape recoveredValue146 = recoveredValue145;
                     boolean recoveredValue147 = ((java.lang.Object)(recoveredValue145) instanceof com.spire.presentation.ShapeNode);
                     joinrecoveredValue148: {
               if ((recoveredValue147 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue148;
                     } else {
                        com.spire.presentation.ShapeNode recoveredValue150 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue146));
                        com.spire.presentation.ShapeNode recoveredValue151 = recoveredValue150;
                        java.lang.StringBuilder recoveredValue153 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue154 = " ";
                        java.lang.StringBuilder recoveredValue155 = ((java.lang.StringBuilder)(recoveredValue153)).insert((int)(0), (java.lang.String)(recoveredValue154));
                        com.spire.presentation.ShapeType recoveredValue156 = ((com.spire.presentation.ShapeNode)(recoveredValue151)).getShapeType();
                        java.lang.StringBuilder recoveredValue157 = ((java.lang.StringBuilder)(recoveredValue155)).append((java.lang.Object)(recoveredValue156));
                        java.lang.String recoveredValue158 = " ";
                        java.lang.StringBuilder recoveredValue159 = ((java.lang.StringBuilder)(recoveredValue157)).append((java.lang.String)(recoveredValue158));
                        java.lang.String recoveredValue160 = ((java.lang.StringBuilder)(recoveredValue159)).toString();
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue160));
                        
                        break joinrecoveredValue148;
                     }
                     }
                     int recoveredValue162 = (recoveredValue128 % 2);
                     int recoveredValue501;
                     int recoveredValue502;
                     com.spire.presentation.ShapeNode recoveredValue503;
                     int recoveredValue504;
                     int recoveredValue505;
                     float recoveredValue506;
                     float recoveredValue507;
                     com.spire.presentation.packages.sprgeja recoveredValue508;
                     com.spire.presentation.packages.sprgeja recoveredValue509;
                     int recoveredValue510;
                     joinrecoveredValue163: {
               if (recoveredValue162 != 0) {
                        com.spire.presentation.ShapeNode recoveredValue164 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue146));
                        com.spire.presentation.ShapeNode recoveredValue165 = recoveredValue164;
                        recoveredValue501 = (int)(recoveredValue119);
               recoveredValue502 = (int)(recoveredValue120);
               recoveredValue503 = (com.spire.presentation.ShapeNode)(recoveredValue165);
               recoveredValue504 = (int)(recoveredValue122);
               recoveredValue505 = (int)(recoveredValue123);
               recoveredValue506 = (float)(recoveredValue124);
               recoveredValue507 = (float)(recoveredValue125);
               recoveredValue508 = (com.spire.presentation.packages.sprgeja)(recoveredValue126);
               recoveredValue509 = (com.spire.presentation.packages.sprgeja)(recoveredValue115);
               recoveredValue510 = (int)(recoveredValue127);
                        break joinrecoveredValue163;
                     } else {
                        java.lang.String recoveredValue167 = "col";
                        java.lang.String recoveredValue168 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u203C_;
                        boolean recoveredValue169 = ((java.lang.String)(recoveredValue167)).equals((java.lang.Object)(recoveredValue168));
                        int recoveredValue243;
                        int recoveredValue244;
                        float recoveredValue245;
                        float recoveredValue246;
                        joinrecoveredValue170: {
                  if ((recoveredValue169 ? 1 : 0) == 0) {
                           float recoveredValue184;
                           joinrecoveredValue171: {
                     if (recoveredValue123 <= 0) {
                              recoveredValue184 = (float)(recoveredValue124);
                              break joinrecoveredValue171;
                           } else {
                              int recoveredValue176;
                              joinrecoveredValue173: {
                        if (recoveredValue119 == 0) {
                                 recoveredValue176 = (int)(-1);
                                 break joinrecoveredValue173;
                              } else {
                                 recoveredValue176 = (int)(1);
                                 break joinrecoveredValue173;
                              }
                              }
                              float recoveredValue177 = (float)(recoveredValue176);
                              float recoveredValue178 = ((com.spire.presentation.Shape)(recoveredValue146)).getWidth();
                              float recoveredValue179 = (recoveredValue177 * recoveredValue178);
                              float recoveredValue180 = (recoveredValue179 * 0.10000000149011612F);
                              float recoveredValue181 = (recoveredValue124 + recoveredValue180);
                              float recoveredValue182 = recoveredValue181;
                              recoveredValue184 = (float)(recoveredValue182);
                              break joinrecoveredValue171;
                           }
                           }
                           java.lang.StringBuilder recoveredValue186 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue187 = "H[\u0007~.e\u0007~R)";
                           java.lang.String recoveredValue188 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue187));
                           java.lang.StringBuilder recoveredValue189 = ((java.lang.StringBuilder)(recoveredValue186)).insert((int)(0), (java.lang.String)(recoveredValue188));
                           java.lang.StringBuilder recoveredValue190 = ((java.lang.StringBuilder)(recoveredValue189)).append((int)(recoveredValue123));
                           java.lang.String recoveredValue191 = ((java.lang.StringBuilder)(recoveredValue190)).toString();
                           com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue191));
                           double recoveredValue192 = (double)(recoveredValue125);
                           ((com.spire.presentation.Shape)(recoveredValue146)).setTop((double)(recoveredValue192));
                           float recoveredValue204;
                           joinrecoveredValue193: {
                     if (recoveredValue119 == 0) {
                              float recoveredValue194 = ((com.spire.presentation.Shape)(recoveredValue146)).getWidth();
                              float recoveredValue195 = (recoveredValue184 - recoveredValue194);
                              float recoveredValue196 = recoveredValue195;
                              double recoveredValue197 = (double)(recoveredValue196);
                              ((com.spire.presentation.Shape)(recoveredValue146)).setLeft((double)(recoveredValue197));
                              recoveredValue204 = (float)(recoveredValue196);
                              break joinrecoveredValue193;
                           } else {
                              double recoveredValue199 = (double)(recoveredValue184);
                              ((com.spire.presentation.Shape)(recoveredValue146)).setLeft((double)(recoveredValue199));
                              float recoveredValue200 = ((com.spire.presentation.Shape)(recoveredValue146)).getWidth();
                              float recoveredValue201 = (recoveredValue184 + recoveredValue200);
                              float recoveredValue202 = recoveredValue201;
                              recoveredValue204 = (float)(recoveredValue202);
                              break joinrecoveredValue193;
                           }
                           }
                           int recoveredValue205 = recoveredValue123 + (1);
                           recoveredValue243 = (int)(recoveredValue122);
                  recoveredValue244 = (int)(recoveredValue205);
                  recoveredValue245 = (float)(recoveredValue204);
                  recoveredValue246 = (float)(recoveredValue125);
                           break joinrecoveredValue170;
                        } else {
                           float recoveredValue220;
                           joinrecoveredValue207: {
                     if (recoveredValue122 <= 0) {
                              recoveredValue220 = (float)(recoveredValue125);
                              break joinrecoveredValue207;
                           } else {
                              int recoveredValue212;
                              joinrecoveredValue209: {
                        if (recoveredValue120 == 0) {
                                 recoveredValue212 = (int)(-1);
                                 break joinrecoveredValue209;
                              } else {
                                 recoveredValue212 = (int)(1);
                                 break joinrecoveredValue209;
                              }
                              }
                              float recoveredValue213 = (float)(recoveredValue212);
                              float recoveredValue214 = ((com.spire.presentation.Shape)(recoveredValue146)).getHeight();
                              float recoveredValue215 = (recoveredValue213 * recoveredValue214);
                              float recoveredValue216 = (recoveredValue215 * 0.10000000149011612F);
                              float recoveredValue217 = (recoveredValue125 + recoveredValue216);
                              float recoveredValue218 = recoveredValue217;
                              recoveredValue220 = (float)(recoveredValue218);
                              break joinrecoveredValue207;
                           }
                           }
                           java.lang.StringBuilder recoveredValue222 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue223 = "~&1\t+\b0#2\n)Ed";
                           java.lang.String recoveredValue224 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue223));
                           java.lang.StringBuilder recoveredValue225 = ((java.lang.StringBuilder)(recoveredValue222)).insert((int)(0), (java.lang.String)(recoveredValue224));
                           java.lang.StringBuilder recoveredValue226 = ((java.lang.StringBuilder)(recoveredValue225)).append((int)(recoveredValue122));
                           java.lang.String recoveredValue227 = ((java.lang.StringBuilder)(recoveredValue226)).toString();
                           com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue227));
                           double recoveredValue228 = (double)(recoveredValue124);
                           ((com.spire.presentation.Shape)(recoveredValue146)).setLeft((double)(recoveredValue228));
                           float recoveredValue240;
                           joinrecoveredValue229: {
                     if (recoveredValue120 == 0) {
                              float recoveredValue230 = ((com.spire.presentation.Shape)(recoveredValue146)).getHeight();
                              float recoveredValue231 = (recoveredValue220 - recoveredValue230);
                              float recoveredValue232 = recoveredValue231;
                              double recoveredValue233 = (double)(recoveredValue232);
                              ((com.spire.presentation.Shape)(recoveredValue146)).setTop((double)(recoveredValue233));
                              recoveredValue240 = (float)(recoveredValue232);
                              break joinrecoveredValue229;
                           } else {
                              double recoveredValue235 = (double)(recoveredValue220);
                              ((com.spire.presentation.Shape)(recoveredValue146)).setTop((double)(recoveredValue235));
                              float recoveredValue236 = ((com.spire.presentation.Shape)(recoveredValue146)).getHeight();
                              float recoveredValue237 = (recoveredValue220 + recoveredValue236);
                              float recoveredValue238 = recoveredValue237;
                              recoveredValue240 = (float)(recoveredValue238);
                              break joinrecoveredValue229;
                           }
                           }
                           int recoveredValue241 = recoveredValue122 + (1);
                           recoveredValue243 = (int)(recoveredValue241);
                  recoveredValue244 = (int)(recoveredValue123);
                  recoveredValue245 = (float)(recoveredValue124);
                  recoveredValue246 = (float)(recoveredValue240);
                           break joinrecoveredValue170;
                        }
                        }
                        com.spire.presentation.packages.sprgeja recoveredValue247 = recoveredValue126;
                        com.spire.presentation.packages.sprgeja recoveredValue253 = new com.spire.presentation.packages.sprgeja((float)((((com.spire.presentation.Shape)(recoveredValue146)).getLeft())), (float)((((com.spire.presentation.Shape)(recoveredValue146)).getTop())), (float)((((com.spire.presentation.Shape)(recoveredValue146)).getWidth())), (float)((((com.spire.presentation.Shape)(recoveredValue146)).getHeight())));
                        com.spire.presentation.packages.sprgeja recoveredValue254 = recoveredValue253;
                        int recoveredValue420;
                        joinrecoveredValue255: {
                  if (recoveredValue121 == null) {
                           recoveredValue420 = (int)(recoveredValue127);
                           break joinrecoveredValue255;
                        } else {
                           float recoveredValue257 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue258 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue259 = (recoveredValue257 - recoveredValue258);
                           float recoveredValue260 = recoveredValue259;
                           float recoveredValue261 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u3181_();
                           float recoveredValue262 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u3181_();
                           float recoveredValue263 = (recoveredValue261 - recoveredValue262);
                           float recoveredValue264 = recoveredValue263;
                           if (recoveredValue127 == 0) {
                              int recoveredValue265 = (recoveredValue260 > 0.0F ? 1 : recoveredValue260 == 0.0F ? 0 : -1);
                              joinrecoveredValue266: {
                        if (recoveredValue265 == 0) {
                                 
                                 break joinrecoveredValue266;
                              } else {
                                 float recoveredValue268 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u2525__uFEFF__u2014_();
                                 float recoveredValue269 = (recoveredValue268 * 0.5F);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue121)).setHeight((float)(recoveredValue269));
                                 float recoveredValue270 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u3181_();
                                 float recoveredValue271 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u2525__uFEFF__u2014_();
                                 float recoveredValue272 = (recoveredValue271 * 0.25F);
                                 float recoveredValue273 = (recoveredValue270 + recoveredValue272);
                                 double recoveredValue274 = (double)(recoveredValue273);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue121)).setTop((double)(recoveredValue274));
                                 int recoveredValue275 = (recoveredValue260 > 0.0F ? 1 : recoveredValue260 == 0.0F ? 0 : -1);
                                 if (recoveredValue275 <= 0) {
                                    float recoveredValue276 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u2546__uFEFF__u2014_();
                                    float recoveredValue277 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u222B__u00AC_();
                                    float recoveredValue278 = (recoveredValue276 + recoveredValue277);
                                    double recoveredValue279 = (double)(recoveredValue278);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setLeft((double)(recoveredValue279));
                                    float recoveredValue280 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u2546__uFEFF__u2014_();
                                    float recoveredValue281 = ((com.spire.presentation.ShapeNode)(recoveredValue121)).getLeft();
                                    float recoveredValue282 = (recoveredValue280 - recoveredValue281);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setWidth((float)(recoveredValue282));
                                    
                                    break joinrecoveredValue266;
                                 } else {
                                    float recoveredValue284 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u2546__uFEFF__u2014_();
                                    float recoveredValue285 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u222B__u00AC_();
                                    float recoveredValue286 = (recoveredValue284 + recoveredValue285);
                                    double recoveredValue287 = (double)(recoveredValue286);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setLeft((double)(recoveredValue287));
                                    float recoveredValue288 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u2546__uFEFF__u2014_();
                                    float recoveredValue289 = ((com.spire.presentation.ShapeNode)(recoveredValue121)).getLeft();
                                    float recoveredValue290 = (recoveredValue288 - recoveredValue289);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setWidth((float)(recoveredValue290));
                                    
                                    break joinrecoveredValue266;
                                 }
                              }
                              }
                              int recoveredValue292 = (recoveredValue264 > 0.0F ? 1 : recoveredValue264 == 0.0F ? 0 : -1);
                              if (recoveredValue292 == 0) {
                                 recoveredValue420 = (int)(recoveredValue127);
                                 break joinrecoveredValue255;
                              } else {
                                 float recoveredValue294 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u222B__u00AC_();
                                 float recoveredValue295 = (recoveredValue294 * 0.5F);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue121)).setWidth((float)(recoveredValue295));
                                 float recoveredValue296 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue297 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u222B__u00AC_();
                                 float recoveredValue298 = (recoveredValue297 * 0.25F);
                                 float recoveredValue299 = (recoveredValue296 + recoveredValue298);
                                 double recoveredValue300 = (double)(recoveredValue299);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue121)).setLeft((double)(recoveredValue300));
                                 int recoveredValue301 = (recoveredValue264 > 0.0F ? 1 : recoveredValue264 == 0.0F ? 0 : -1);
                                 if (recoveredValue301 <= 0) {
                                    float recoveredValue302 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u3181_();
                                    float recoveredValue303 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u2525__uFEFF__u2014_();
                                    float recoveredValue304 = (recoveredValue302 + recoveredValue303);
                                    double recoveredValue305 = (double)(recoveredValue304);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setTop((double)(recoveredValue305));
                                    float recoveredValue306 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u3181_();
                                    float recoveredValue307 = ((com.spire.presentation.ShapeNode)(recoveredValue121)).getTop();
                                    float recoveredValue308 = (recoveredValue306 - recoveredValue307);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setHeight((float)(recoveredValue308));
                                    recoveredValue420 = (int)(recoveredValue127);
                                    break joinrecoveredValue255;
                                 } else {
                                    float recoveredValue310 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u3181_();
                                    float recoveredValue311 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u2525__uFEFF__u2014_();
                                    float recoveredValue312 = (recoveredValue310 + recoveredValue311);
                                    double recoveredValue313 = (double)(recoveredValue312);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setTop((double)(recoveredValue313));
                                    float recoveredValue314 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u3181_();
                                    float recoveredValue315 = ((com.spire.presentation.ShapeNode)(recoveredValue121)).getTop();
                                    float recoveredValue316 = (recoveredValue314 - recoveredValue315);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setHeight((float)(recoveredValue316));
                                    recoveredValue420 = (int)(recoveredValue127);
                                    break joinrecoveredValue255;
                                 }
                              }
                           } else {
                              int recoveredValue318 = 0;
                              java.lang.String recoveredValue319 = "col";
                              java.lang.String recoveredValue320 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u203C_;
                              boolean recoveredValue321 = ((java.lang.String)(recoveredValue319)).equals((java.lang.Object)(recoveredValue320));
                              if ((recoveredValue321 ? 1 : 0) == 0) {
                                 int recoveredValue322 = (recoveredValue264 > 0.0F ? 1 : recoveredValue264 == 0.0F ? 0 : -1);
                                 joinrecoveredValue323: {
                           if (recoveredValue322 <= 0) {
                                    float recoveredValue324 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u3181_();
                                    float recoveredValue325 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u2525__uFEFF__u2014_();
                                    float recoveredValue326 = (recoveredValue324 + recoveredValue325);
                                    double recoveredValue327 = (double)(recoveredValue326);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setTop((double)(recoveredValue327));
                                    float recoveredValue328 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u3181_();
                                    float recoveredValue329 = ((com.spire.presentation.ShapeNode)(recoveredValue121)).getTop();
                                    float recoveredValue330 = (recoveredValue328 - recoveredValue329);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setHeight((float)(recoveredValue330));
                                    
                                    break joinrecoveredValue323;
                                 } else {
                                    float recoveredValue332 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u3181_();
                                    float recoveredValue333 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u2525__uFEFF__u2014_();
                                    float recoveredValue334 = (recoveredValue332 + recoveredValue333);
                                    double recoveredValue335 = (double)(recoveredValue334);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setTop((double)(recoveredValue335));
                                    float recoveredValue336 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u3181_();
                                    float recoveredValue337 = ((com.spire.presentation.ShapeNode)(recoveredValue121)).getTop();
                                    float recoveredValue338 = (recoveredValue336 - recoveredValue337);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setHeight((float)(recoveredValue338));
                                    
                                    break joinrecoveredValue323;
                                 }
                                 }
                                 java.lang.String recoveredValue340 = "revDir";
                                 java.lang.String recoveredValue341 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u2021_;
                                 boolean recoveredValue342 = ((java.lang.String)(recoveredValue340)).equals((java.lang.Object)(recoveredValue341));
                                 if ((recoveredValue342 ? 1 : 0) == 0) {
                                    int recoveredValue343 = (recoveredValue260 > 0.0F ? 1 : recoveredValue260 == 0.0F ? 0 : -1);
                                    if (recoveredValue343 <= 0) {
                                       float recoveredValue344 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u2546__uFEFF__u2014_();
                                       float recoveredValue345 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u222B__u00AC_();
                                       float recoveredValue346 = (recoveredValue345 * 0.25F);
                                       float recoveredValue347 = (recoveredValue344 + recoveredValue346);
                                       double recoveredValue348 = (double)(recoveredValue347);
                                       ((com.spire.presentation.ShapeNode)(recoveredValue121)).setLeft((double)(recoveredValue348));
                                       float recoveredValue349 = -(recoveredValue260);
                                       float recoveredValue350 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u222B__u00AC_();
                                       float recoveredValue351 = (recoveredValue350 * 0.5F);
                                       float recoveredValue352 = (recoveredValue349 + recoveredValue351);
                                       ((com.spire.presentation.ShapeNode)(recoveredValue121)).setWidth((float)(recoveredValue352));
                                       recoveredValue420 = (int)(recoveredValue318);
                                       break joinrecoveredValue255;
                                    } else {
                                       float recoveredValue354 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u2546__uFEFF__u2014_();
                                       float recoveredValue355 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u222B__u00AC_();
                                       float recoveredValue356 = (recoveredValue355 * 0.25F);
                                       float recoveredValue357 = (recoveredValue354 + recoveredValue356);
                                       double recoveredValue358 = (double)(recoveredValue357);
                                       ((com.spire.presentation.ShapeNode)(recoveredValue121)).setLeft((double)(recoveredValue358));
                                       float recoveredValue359 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u222B__u00AC_();
                                       float recoveredValue360 = (recoveredValue359 * 0.5F);
                                       float recoveredValue361 = (recoveredValue260 + recoveredValue360);
                                       ((com.spire.presentation.ShapeNode)(recoveredValue121)).setWidth((float)(recoveredValue361));
                                       recoveredValue420 = (int)(recoveredValue318);
                                       break joinrecoveredValue255;
                                    }
                                 } else {
                                    float recoveredValue363 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u222B__u00AC_();
                                    float recoveredValue364 = (recoveredValue363 * 0.5F);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setWidth((float)(recoveredValue364));
                                    float recoveredValue365 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u2546__uFEFF__u2014_();
                                    float recoveredValue366 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u222B__u00AC_();
                                    float recoveredValue367 = (recoveredValue366 * 0.25F);
                                    float recoveredValue368 = (recoveredValue365 + recoveredValue367);
                                    double recoveredValue369 = (double)(recoveredValue368);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setLeft((double)(recoveredValue369));
                                    recoveredValue420 = (int)(recoveredValue318);
                                    break joinrecoveredValue255;
                                 }
                              } else {
                                 int recoveredValue371 = (recoveredValue260 > 0.0F ? 1 : recoveredValue260 == 0.0F ? 0 : -1);
                                 joinrecoveredValue372: {
                           if (recoveredValue371 <= 0) {
                                    float recoveredValue373 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u2546__uFEFF__u2014_();
                                    float recoveredValue374 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u222B__u00AC_();
                                    float recoveredValue375 = (recoveredValue373 + recoveredValue374);
                                    double recoveredValue376 = (double)(recoveredValue375);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setLeft((double)(recoveredValue376));
                                    float recoveredValue377 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u2546__uFEFF__u2014_();
                                    float recoveredValue378 = ((com.spire.presentation.ShapeNode)(recoveredValue121)).getLeft();
                                    float recoveredValue379 = (recoveredValue377 - recoveredValue378);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setWidth((float)(recoveredValue379));
                                    
                                    break joinrecoveredValue372;
                                 } else {
                                    float recoveredValue381 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u2546__uFEFF__u2014_();
                                    float recoveredValue382 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u222B__u00AC_();
                                    float recoveredValue383 = (recoveredValue381 + recoveredValue382);
                                    double recoveredValue384 = (double)(recoveredValue383);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setLeft((double)(recoveredValue384));
                                    float recoveredValue385 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u2546__uFEFF__u2014_();
                                    float recoveredValue386 = ((com.spire.presentation.ShapeNode)(recoveredValue121)).getLeft();
                                    float recoveredValue387 = (recoveredValue385 - recoveredValue386);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setWidth((float)(recoveredValue387));
                                    
                                    break joinrecoveredValue372;
                                 }
                                 }
                                 java.lang.String recoveredValue389 = "revDir";
                                 java.lang.String recoveredValue390 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u2021_;
                                 boolean recoveredValue391 = ((java.lang.String)(recoveredValue389)).equals((java.lang.Object)(recoveredValue390));
                                 if ((recoveredValue391 ? 1 : 0) == 0) {
                                    int recoveredValue392 = (recoveredValue264 > 0.0F ? 1 : recoveredValue264 == 0.0F ? 0 : -1);
                                    if (recoveredValue392 <= 0) {
                                       float recoveredValue393 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u3181_();
                                       float recoveredValue394 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u2525__uFEFF__u2014_();
                                       float recoveredValue395 = (recoveredValue394 * 0.25F);
                                       float recoveredValue396 = (recoveredValue393 + recoveredValue395);
                                       double recoveredValue397 = (double)(recoveredValue396);
                                       ((com.spire.presentation.ShapeNode)(recoveredValue121)).setTop((double)(recoveredValue397));
                                       float recoveredValue398 = -(recoveredValue264);
                                       float recoveredValue399 = ((com.spire.presentation.packages.sprgeja)(recoveredValue254)).spr_u2525__uFEFF__u2014_();
                                       float recoveredValue400 = (recoveredValue399 * 0.5F);
                                       float recoveredValue401 = (recoveredValue398 + recoveredValue400);
                                       ((com.spire.presentation.ShapeNode)(recoveredValue121)).setHeight((float)(recoveredValue401));
                                       recoveredValue420 = (int)(recoveredValue318);
                                       break joinrecoveredValue255;
                                    } else {
                                       float recoveredValue403 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u3181_();
                                       float recoveredValue404 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u2525__uFEFF__u2014_();
                                       float recoveredValue405 = (recoveredValue404 * 0.25F);
                                       float recoveredValue406 = (recoveredValue403 + recoveredValue405);
                                       double recoveredValue407 = (double)(recoveredValue406);
                                       ((com.spire.presentation.ShapeNode)(recoveredValue121)).setTop((double)(recoveredValue407));
                                       float recoveredValue408 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u2525__uFEFF__u2014_();
                                       float recoveredValue409 = (recoveredValue408 * 0.5F);
                                       float recoveredValue410 = (recoveredValue264 + recoveredValue409);
                                       ((com.spire.presentation.ShapeNode)(recoveredValue121)).setHeight((float)(recoveredValue410));
                                       recoveredValue420 = (int)(recoveredValue318);
                                       break joinrecoveredValue255;
                                    }
                                 } else {
                                    float recoveredValue412 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u2525__uFEFF__u2014_();
                                    float recoveredValue413 = (recoveredValue412 * 0.5F);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setHeight((float)(recoveredValue413));
                                    float recoveredValue414 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u3181_();
                                    float recoveredValue415 = ((com.spire.presentation.packages.sprgeja)(recoveredValue247)).spr_u2525__uFEFF__u2014_();
                                    float recoveredValue416 = (recoveredValue415 * 0.25F);
                                    float recoveredValue417 = (recoveredValue414 + recoveredValue416);
                                    double recoveredValue418 = (double)(recoveredValue417);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue121)).setTop((double)(recoveredValue418));
                                    recoveredValue420 = (int)(recoveredValue318);
                                    break joinrecoveredValue255;
                                 }
                              }
                           }
                        }
                        }
                        int recoveredValue459;
                        int recoveredValue460;
                        float recoveredValue461;
                        float recoveredValue462;
                        int recoveredValue463;
                        joinrecoveredValue421: {
                  if (recoveredValue243 < recoveredValue53) {
                           recoveredValue459 = (int)(recoveredValue120);
                  recoveredValue460 = (int)(recoveredValue243);
                  recoveredValue461 = (float)(recoveredValue245);
                  recoveredValue462 = (float)(recoveredValue246);
                  recoveredValue463 = (int)(recoveredValue420);
                           break joinrecoveredValue421;
                        } else {
                           int recoveredValue423 = 0;
                           int recoveredValue424 = 1;
                           float recoveredValue431;
                           joinrecoveredValue425: {
                     if (recoveredValue119 == 0) {
                              recoveredValue431 = (float)(recoveredValue245);
                              break joinrecoveredValue425;
                           } else {
                              float recoveredValue427 = ((com.spire.presentation.Shape)(recoveredValue146)).getWidth();
                              float recoveredValue428 = (recoveredValue245 + recoveredValue427);
                              float recoveredValue429 = recoveredValue428;
                              recoveredValue431 = (float)(recoveredValue429);
                              break joinrecoveredValue425;
                           }
                           }
                           int recoveredValue435;
                           joinrecoveredValue432: {
                     if (recoveredValue119 == 0) {
                              recoveredValue435 = (int)(-1);
                              break joinrecoveredValue432;
                           } else {
                              recoveredValue435 = (int)(1);
                              break joinrecoveredValue432;
                           }
                           }
                           int recoveredValue436 = (recoveredValue435 * 48);
                           float recoveredValue437 = (float)(recoveredValue436);
                           float recoveredValue438 = (recoveredValue431 + recoveredValue437);
                           float recoveredValue439 = recoveredValue438;
                           java.lang.String recoveredValue440 = "revDir";
                           java.lang.String recoveredValue441 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u2021_;
                           boolean recoveredValue442 = ((java.lang.String)(recoveredValue440)).equals((java.lang.Object)(recoveredValue441));
                           int recoveredValue452;
                           float recoveredValue453;
                           joinrecoveredValue443: {
                     if ((recoveredValue442 ? 1 : 0) == 0) {
                              float recoveredValue444 = recoveredValue104;
                              recoveredValue452 = (int)(recoveredValue120);
                     recoveredValue453 = (float)(recoveredValue444);
                              break joinrecoveredValue443;
                           } else {
                              int recoveredValue449;
                              joinrecoveredValue446: {
                        if (recoveredValue120 != 0) {
                                 recoveredValue449 = (int)(0);
                                 break joinrecoveredValue446;
                              } else {
                                 recoveredValue449 = (int)(1);
                                 break joinrecoveredValue446;
                              }
                              }
                              int recoveredValue450 = recoveredValue449;
                              recoveredValue452 = (int)(recoveredValue450);
                     recoveredValue453 = (float)(recoveredValue246);
                              break joinrecoveredValue443;
                           }
                           }
                           if (recoveredValue119 != 0) {
                              recoveredValue459 = (int)(recoveredValue452);
                  recoveredValue460 = (int)(recoveredValue423);
                  recoveredValue461 = (float)(recoveredValue439);
                  recoveredValue462 = (float)(recoveredValue453);
                  recoveredValue463 = (int)(recoveredValue424);
                              break joinrecoveredValue421;
                           } else {
                              float recoveredValue455 = ((com.spire.presentation.Shape)(recoveredValue146)).getWidth();
                              float recoveredValue456 = (recoveredValue439 - recoveredValue455);
                              float recoveredValue457 = recoveredValue456;
                              recoveredValue459 = (int)(recoveredValue452);
                  recoveredValue460 = (int)(recoveredValue423);
                  recoveredValue461 = (float)(recoveredValue457);
                  recoveredValue462 = (float)(recoveredValue453);
                  recoveredValue463 = (int)(recoveredValue424);
                              break joinrecoveredValue421;
                           }
                        }
                        }
                        if (recoveredValue244 < recoveredValue54) {
                           recoveredValue501 = (int)(recoveredValue119);
               recoveredValue502 = (int)(recoveredValue459);
               recoveredValue503 = (com.spire.presentation.ShapeNode)(recoveredValue121);
               recoveredValue504 = (int)(recoveredValue460);
               recoveredValue505 = (int)(recoveredValue244);
               recoveredValue506 = (float)(recoveredValue461);
               recoveredValue507 = (float)(recoveredValue462);
               recoveredValue508 = (com.spire.presentation.packages.sprgeja)(recoveredValue254);
               recoveredValue509 = (com.spire.presentation.packages.sprgeja)(recoveredValue247);
               recoveredValue510 = (int)(recoveredValue463);
                           break joinrecoveredValue163;
                        } else {
                           int recoveredValue465 = 0;
                           int recoveredValue466 = 1;
                           float recoveredValue473;
                           joinrecoveredValue467: {
                     if (recoveredValue459 == 0) {
                              recoveredValue473 = (float)(recoveredValue462);
                              break joinrecoveredValue467;
                           } else {
                              float recoveredValue469 = ((com.spire.presentation.Shape)(recoveredValue146)).getHeight();
                              float recoveredValue470 = (recoveredValue462 + recoveredValue469);
                              float recoveredValue471 = recoveredValue470;
                              recoveredValue473 = (float)(recoveredValue471);
                              break joinrecoveredValue467;
                           }
                           }
                           int recoveredValue477;
                           joinrecoveredValue474: {
                     if (recoveredValue459 == 0) {
                              recoveredValue477 = (int)(-1);
                              break joinrecoveredValue474;
                           } else {
                              recoveredValue477 = (int)(1);
                              break joinrecoveredValue474;
                           }
                           }
                           int recoveredValue478 = (recoveredValue477 * 48);
                           float recoveredValue479 = (float)(recoveredValue478);
                           float recoveredValue480 = (recoveredValue473 + recoveredValue479);
                           float recoveredValue481 = recoveredValue480;
                           java.lang.String recoveredValue482 = "revDir";
                           java.lang.String recoveredValue483 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u2021_;
                           boolean recoveredValue484 = ((java.lang.String)(recoveredValue482)).equals((java.lang.Object)(recoveredValue483));
                           int recoveredValue494;
                           float recoveredValue495;
                           joinrecoveredValue485: {
                     if ((recoveredValue484 ? 1 : 0) == 0) {
                              float recoveredValue486 = recoveredValue103;
                              recoveredValue494 = (int)(recoveredValue119);
                     recoveredValue495 = (float)(recoveredValue486);
                              break joinrecoveredValue485;
                           } else {
                              int recoveredValue491;
                              joinrecoveredValue488: {
                        if (recoveredValue119 != 0) {
                                 recoveredValue491 = (int)(0);
                                 break joinrecoveredValue488;
                              } else {
                                 recoveredValue491 = (int)(1);
                                 break joinrecoveredValue488;
                              }
                              }
                              int recoveredValue492 = recoveredValue491;
                              recoveredValue494 = (int)(recoveredValue492);
                     recoveredValue495 = (float)(recoveredValue461);
                              break joinrecoveredValue485;
                           }
                           }
                           if (recoveredValue459 != 0) {
                              recoveredValue501 = (int)(recoveredValue494);
               recoveredValue502 = (int)(recoveredValue459);
               recoveredValue503 = (com.spire.presentation.ShapeNode)(recoveredValue121);
               recoveredValue504 = (int)(recoveredValue460);
               recoveredValue505 = (int)(recoveredValue465);
               recoveredValue506 = (float)(recoveredValue495);
               recoveredValue507 = (float)(recoveredValue481);
               recoveredValue508 = (com.spire.presentation.packages.sprgeja)(recoveredValue254);
               recoveredValue509 = (com.spire.presentation.packages.sprgeja)(recoveredValue247);
               recoveredValue510 = (int)(recoveredValue466);
                              break joinrecoveredValue163;
                           } else {
                              float recoveredValue497 = ((com.spire.presentation.Shape)(recoveredValue146)).getHeight();
                              float recoveredValue498 = (recoveredValue481 - recoveredValue497);
                              float recoveredValue499 = recoveredValue498;
                              recoveredValue501 = (int)(recoveredValue494);
               recoveredValue502 = (int)(recoveredValue459);
               recoveredValue503 = (com.spire.presentation.ShapeNode)(recoveredValue121);
               recoveredValue504 = (int)(recoveredValue460);
               recoveredValue505 = (int)(recoveredValue465);
               recoveredValue506 = (float)(recoveredValue495);
               recoveredValue507 = (float)(recoveredValue499);
               recoveredValue508 = (com.spire.presentation.packages.sprgeja)(recoveredValue254);
               recoveredValue509 = (com.spire.presentation.packages.sprgeja)(recoveredValue247);
               recoveredValue510 = (int)(recoveredValue466);
                              break joinrecoveredValue163;
                           }
                        }
                     }
                     }
                     int recoveredValue511 = recoveredValue128 + (1);
                     int recoveredValue512 = (int)(recoveredValue501);
                     int recoveredValue513 = (int)(recoveredValue502);
                     com.spire.presentation.ShapeNode recoveredValue514 = (com.spire.presentation.ShapeNode)(recoveredValue503);
                     int recoveredValue515 = (int)(recoveredValue504);
                     int recoveredValue516 = (int)(recoveredValue505);
                     float recoveredValue517 = (float)(recoveredValue506);
                     float recoveredValue518 = (float)(recoveredValue507);
                     com.spire.presentation.packages.sprgeja recoveredValue519 = (com.spire.presentation.packages.sprgeja)(recoveredValue508);
                     int recoveredValue520 = (int)(recoveredValue510);
                     int recoveredValue521 = (int)(recoveredValue511);
                     int recoveredValue522 = (int)(recoveredValue511);
                     recoveredValue119 = recoveredValue512;
                     recoveredValue120 = recoveredValue513;
                     recoveredValue121 = recoveredValue514;
                     recoveredValue122 = recoveredValue515;
                     recoveredValue123 = recoveredValue516;
                     recoveredValue124 = recoveredValue517;
                     recoveredValue125 = recoveredValue518;
                     recoveredValue126 = recoveredValue519;
                     recoveredValue127 = recoveredValue520;
                     recoveredValue128 = recoveredValue521;
                     recoveredValue129 = recoveredValue522;
                     continue looprecoveredValue130;
                  }
               }
               }
               this.spr_u2512__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
               int recoveredValue533 = 0;
               int recoveredValue534 = (int)(recoveredValue533);
               int recoveredValue535 = (int)(0);
               looprecoveredValue536: while (true) {
                  int recoveredValue537 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).size();
                  if (recoveredValue535 >= recoveredValue537) {
                     int recoveredValue538 = 0;
                     int recoveredValue539 = (int)(recoveredValue538);
                     int recoveredValue540 = (int)(0);
                     looprecoveredValue541: while (true) {
                        int recoveredValue542 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).size();
                        if (recoveredValue540 >= recoveredValue542) {
                           return;
                        } else {
                           java.lang.StringBuilder recoveredValue544 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue545 = "\"l~66\u0004.\u0000~51\u00167\u00117\n0E\u0005";
                           java.lang.String recoveredValue546 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue545));
                           java.lang.StringBuilder recoveredValue547 = ((java.lang.StringBuilder)(recoveredValue544)).insert((int)(0), (java.lang.String)(recoveredValue546));
                           java.lang.StringBuilder recoveredValue548 = ((java.lang.StringBuilder)(recoveredValue547)).append((int)(recoveredValue539));
                           java.lang.String recoveredValue549 = ((java.lang.StringBuilder)(recoveredValue548)).toString();
                           com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue549));
                           java.lang.Object recoveredValue550 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).get((int)(recoveredValue539));
                           com.spire.presentation.packages.sprair recoveredValue551 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue550));
                           com.spire.presentation.Shape recoveredValue552 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue551));
                           com.spire.presentation.Shape recoveredValue553 = recoveredValue552;
                           java.lang.StringBuilder recoveredValue555 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue556 = "TR)";
                           java.lang.String recoveredValue557 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue556));
                           java.lang.StringBuilder recoveredValue558 = ((java.lang.StringBuilder)(recoveredValue555)).insert((int)(0), (java.lang.String)(recoveredValue557));
                           float recoveredValue559 = ((com.spire.presentation.Shape)(recoveredValue553)).getLeft();
                           java.lang.StringBuilder recoveredValue560 = ((java.lang.StringBuilder)(recoveredValue558)).append((float)(recoveredValue559));
                           java.lang.String recoveredValue561 = "~J~";
                           java.lang.String recoveredValue562 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue561));
                           java.lang.StringBuilder recoveredValue563 = ((java.lang.StringBuilder)(recoveredValue560)).append((java.lang.String)(recoveredValue562));
                           float recoveredValue564 = ((com.spire.presentation.Shape)(recoveredValue553)).getTop();
                           int recoveredValue565 = recoveredValue539 + (1);
                           java.lang.StringBuilder recoveredValue566 = ((java.lang.StringBuilder)(recoveredValue563)).append((float)(recoveredValue564));
                           java.lang.String recoveredValue567 = ((java.lang.StringBuilder)(recoveredValue566)).toString();
                           com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue567));
                           int recoveredValue568 = (int)(recoveredValue565);
                           int recoveredValue569 = (int)(recoveredValue565);
                           recoveredValue539 = recoveredValue568;
                           recoveredValue540 = recoveredValue569;
                           continue looprecoveredValue541;
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue570 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).get((int)(recoveredValue534));
                     com.spire.presentation.packages.sprair recoveredValue571 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue570));
                     com.spire.presentation.packages.sprair recoveredValue572 = recoveredValue571;
                     ((com.spire.presentation.packages.sprair)(recoveredValue572)).spr_u00B6_ = arg1;
                     int recoveredValue573 = recoveredValue534 + (1);
                     ((com.spire.presentation.packages.sprekr)(this)).spr_u2528__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue572), (boolean)(((0 & 1) != 0)));
                     int recoveredValue574 = (int)(recoveredValue573);
                     int recoveredValue575 = (int)(recoveredValue573);
                     recoveredValue534 = recoveredValue574;
                     recoveredValue535 = recoveredValue575;
                     continue looprecoveredValue536;
                  }
               }
            }
         }
         }
         default: {
         if (recoveredValue37 <= 1) {
            int recoveredValue576 = 1;
            int recoveredValue577 = 1;
            com.spire.presentation.packages.sprusca recoveredValue578 = com.spire.presentation.packages.sprekr.spr_u2031_;
            java.lang.String recoveredValue579 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u00A9_;
            int recoveredValue580 = ((com.spire.presentation.packages.sprusca)(recoveredValue578)).spr_u2327__u2157_((java.lang.String)(recoveredValue579));
            int recoveredValue620;
            int recoveredValue621;
            float recoveredValue622;
            float recoveredValue623;
            joinrecoveredValue581: {
      switch ((int)(recoveredValue580)) {
               case 12: {
               int recoveredValue582 = (int)(0);
               looprecoveredValue583: while (true) {
                  int recoveredValue584 = recoveredValue582;
                  int recoveredValue585 = 1;
                  float recoveredValue586 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2031_;
                  float recoveredValue587 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u201D_;
                  float recoveredValue588 = (recoveredValue586 + recoveredValue587);
                  float recoveredValue589 = recoveredValue588;
                  float recoveredValue590 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u203C_;
                  float recoveredValue591 = recoveredValue590;
                  recoveredValue620 = (int)(recoveredValue584);
      recoveredValue621 = (int)(recoveredValue585);
      recoveredValue622 = (float)(recoveredValue589);
      recoveredValue623 = (float)(recoveredValue591);
                  break joinrecoveredValue581;
               }
               }
               case 13: {
               int recoveredValue593 = 1;
               int recoveredValue594 = 0;
               float recoveredValue595 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2031_;
               float recoveredValue596 = recoveredValue595;
               float recoveredValue597 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u203C_;
               float recoveredValue598 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2020_;
               float recoveredValue599 = (recoveredValue597 + recoveredValue598);
               float recoveredValue600 = recoveredValue599;
               recoveredValue620 = (int)(recoveredValue593);
      recoveredValue621 = (int)(recoveredValue594);
      recoveredValue622 = (float)(recoveredValue596);
      recoveredValue623 = (float)(recoveredValue600);
               break joinrecoveredValue581;
               }
               case 14: {
               int recoveredValue602 = 0;
               int recoveredValue603 = 0;
               float recoveredValue604 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2031_;
               float recoveredValue605 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u201D_;
               float recoveredValue606 = (recoveredValue604 + recoveredValue605);
               float recoveredValue607 = recoveredValue606;
               float recoveredValue608 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u203C_;
               float recoveredValue609 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2020_;
               float recoveredValue610 = (recoveredValue608 + recoveredValue609);
               float recoveredValue611 = recoveredValue610;
               recoveredValue620 = (int)(recoveredValue602);
      recoveredValue621 = (int)(recoveredValue603);
      recoveredValue622 = (float)(recoveredValue607);
      recoveredValue623 = (float)(recoveredValue611);
               break joinrecoveredValue581;
               }
               default: {
               int recoveredValue613 = 1;
               int recoveredValue614 = 1;
               float recoveredValue615 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2031_;
               float recoveredValue616 = recoveredValue615;
               float recoveredValue617 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u203C_;
               float recoveredValue618 = recoveredValue617;
               recoveredValue620 = (int)(recoveredValue613);
      recoveredValue621 = (int)(recoveredValue614);
      recoveredValue622 = (float)(recoveredValue616);
      recoveredValue623 = (float)(recoveredValue618);
               break joinrecoveredValue581;
               }
            }
            }
            java.lang.Object recoveredValue624 = null;
            int recoveredValue625 = 0;
            int recoveredValue626 = 0;
            float recoveredValue627 = recoveredValue622;
            float recoveredValue628 = recoveredValue623;
            com.spire.presentation.packages.sprgeja recoveredValue630 = new com.spire.presentation.packages.sprgeja();
            com.spire.presentation.packages.sprgeja recoveredValue631 = recoveredValue630;
            com.spire.presentation.packages.sprgeja recoveredValue633 = new com.spire.presentation.packages.sprgeja();
            com.spire.presentation.packages.sprgeja recoveredValue634 = recoveredValue633;
            int recoveredValue635 = 0;
            int recoveredValue636 = 0;
            int recoveredValue638 = (int)(recoveredValue620);
            int recoveredValue639 = (int)(recoveredValue621);
            com.spire.presentation.ShapeNode recoveredValue640 = (com.spire.presentation.ShapeNode)((com.spire.presentation.ShapeNode)(recoveredValue624));
            int recoveredValue641 = (int)(recoveredValue625);
            int recoveredValue642 = (int)(recoveredValue626);
            float recoveredValue643 = (float)(recoveredValue627);
            float recoveredValue644 = (float)(recoveredValue628);
            com.spire.presentation.packages.sprgeja recoveredValue645 = (com.spire.presentation.packages.sprgeja)(recoveredValue631);
            int recoveredValue646 = (int)(recoveredValue635);
            int recoveredValue647 = (int)(recoveredValue636);
            int recoveredValue648 = (int)(0);
            int recoveredValue1042;
            int recoveredValue1043;
            com.spire.presentation.ShapeNode recoveredValue1044;
            int recoveredValue1045;
            int recoveredValue1046;
            float recoveredValue1047;
            float recoveredValue1048;
            com.spire.presentation.packages.sprgeja recoveredValue1049;
            int recoveredValue1050;
            int recoveredValue1051;
            loopExitrecoveredValue637: {
      looprecoveredValue649: while (true) {
               int recoveredValue650 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).size();
               if (recoveredValue648 >= recoveredValue650) {
                  recoveredValue1042 = (int)(recoveredValue638);
      recoveredValue1043 = (int)(recoveredValue639);
      recoveredValue1044 = (com.spire.presentation.ShapeNode)(recoveredValue640);
      recoveredValue1045 = (int)(recoveredValue641);
      recoveredValue1046 = (int)(recoveredValue642);
      recoveredValue1047 = (float)(recoveredValue643);
      recoveredValue1048 = (float)(recoveredValue644);
      recoveredValue1049 = (com.spire.presentation.packages.sprgeja)(recoveredValue645);
      recoveredValue1050 = (int)(recoveredValue646);
      recoveredValue1051 = (int)(recoveredValue647);
                  break loopExitrecoveredValue637;
               } else {
                  java.lang.StringBuilder recoveredValue653 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue654 = "\"l~)1\u0006?\u0011;E\r\r?\u0015;E}";
                  java.lang.String recoveredValue655 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue654));
                  java.lang.StringBuilder recoveredValue656 = ((java.lang.StringBuilder)(recoveredValue653)).insert((int)(0), (java.lang.String)(recoveredValue655));
                  java.lang.StringBuilder recoveredValue657 = ((java.lang.StringBuilder)(recoveredValue656)).append((int)(recoveredValue647));
                  java.lang.String recoveredValue658 = "HR";
                  java.lang.String recoveredValue659 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue658));
                  java.lang.StringBuilder recoveredValue660 = ((java.lang.StringBuilder)(recoveredValue657)).append((java.lang.String)(recoveredValue659));
                  java.lang.String recoveredValue661 = ((java.lang.StringBuilder)(recoveredValue660)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue661));
                  java.lang.Object recoveredValue662 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).get((int)(recoveredValue647));
                  com.spire.presentation.packages.sprair recoveredValue663 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue662));
                  com.spire.presentation.Shape recoveredValue664 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue663));
                  com.spire.presentation.Shape recoveredValue665 = recoveredValue664;
                  boolean recoveredValue666 = ((java.lang.Object)(recoveredValue664) instanceof com.spire.presentation.ShapeNode);
                  joinrecoveredValue667: {
            if ((recoveredValue666 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue667;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue669 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue665));
                     com.spire.presentation.ShapeNode recoveredValue670 = recoveredValue669;
                     java.lang.StringBuilder recoveredValue672 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue673 = " ";
                     java.lang.StringBuilder recoveredValue674 = ((java.lang.StringBuilder)(recoveredValue672)).insert((int)(0), (java.lang.String)(recoveredValue673));
                     com.spire.presentation.ShapeType recoveredValue675 = ((com.spire.presentation.ShapeNode)(recoveredValue670)).getShapeType();
                     java.lang.StringBuilder recoveredValue676 = ((java.lang.StringBuilder)(recoveredValue674)).append((java.lang.Object)(recoveredValue675));
                     java.lang.String recoveredValue677 = " ";
                     java.lang.StringBuilder recoveredValue678 = ((java.lang.StringBuilder)(recoveredValue676)).append((java.lang.String)(recoveredValue677));
                     java.lang.String recoveredValue679 = ((java.lang.StringBuilder)(recoveredValue678)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue679));
                     
                     break joinrecoveredValue667;
                  }
                  }
                  int recoveredValue681 = (recoveredValue647 % 2);
                  int recoveredValue1020;
                  int recoveredValue1021;
                  com.spire.presentation.ShapeNode recoveredValue1022;
                  int recoveredValue1023;
                  int recoveredValue1024;
                  float recoveredValue1025;
                  float recoveredValue1026;
                  com.spire.presentation.packages.sprgeja recoveredValue1027;
                  com.spire.presentation.packages.sprgeja recoveredValue1028;
                  int recoveredValue1029;
                  joinrecoveredValue682: {
            if (recoveredValue681 != 0) {
                     com.spire.presentation.ShapeNode recoveredValue683 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue665));
                     com.spire.presentation.ShapeNode recoveredValue684 = recoveredValue683;
                     recoveredValue1020 = (int)(recoveredValue638);
            recoveredValue1021 = (int)(recoveredValue639);
            recoveredValue1022 = (com.spire.presentation.ShapeNode)(recoveredValue684);
            recoveredValue1023 = (int)(recoveredValue641);
            recoveredValue1024 = (int)(recoveredValue642);
            recoveredValue1025 = (float)(recoveredValue643);
            recoveredValue1026 = (float)(recoveredValue644);
            recoveredValue1027 = (com.spire.presentation.packages.sprgeja)(recoveredValue645);
            recoveredValue1028 = (com.spire.presentation.packages.sprgeja)(recoveredValue634);
            recoveredValue1029 = (int)(recoveredValue646);
                     break joinrecoveredValue682;
                  } else {
                     java.lang.String recoveredValue686 = "col";
                     java.lang.String recoveredValue687 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u203C_;
                     boolean recoveredValue688 = ((java.lang.String)(recoveredValue686)).equals((java.lang.Object)(recoveredValue687));
                     int recoveredValue762;
                     int recoveredValue763;
                     float recoveredValue764;
                     float recoveredValue765;
                     joinrecoveredValue689: {
               if ((recoveredValue688 ? 1 : 0) == 0) {
                        float recoveredValue703;
                        joinrecoveredValue690: {
                  if (recoveredValue642 <= 0) {
                           recoveredValue703 = (float)(recoveredValue643);
                           break joinrecoveredValue690;
                        } else {
                           int recoveredValue695;
                           joinrecoveredValue692: {
                     if (recoveredValue638 == 0) {
                              recoveredValue695 = (int)(-1);
                              break joinrecoveredValue692;
                           } else {
                              recoveredValue695 = (int)(1);
                              break joinrecoveredValue692;
                           }
                           }
                           float recoveredValue696 = (float)(recoveredValue695);
                           float recoveredValue697 = ((com.spire.presentation.Shape)(recoveredValue665)).getWidth();
                           float recoveredValue698 = (recoveredValue696 * recoveredValue697);
                           float recoveredValue699 = (recoveredValue698 * 0.10000000149011612F);
                           float recoveredValue700 = (recoveredValue643 + recoveredValue699);
                           float recoveredValue701 = recoveredValue700;
                           recoveredValue703 = (float)(recoveredValue701);
                           break joinrecoveredValue690;
                        }
                        }
                        java.lang.StringBuilder recoveredValue705 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue706 = "H[\u0007~.e\u0007~R)";
                        java.lang.String recoveredValue707 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue706));
                        java.lang.StringBuilder recoveredValue708 = ((java.lang.StringBuilder)(recoveredValue705)).insert((int)(0), (java.lang.String)(recoveredValue707));
                        java.lang.StringBuilder recoveredValue709 = ((java.lang.StringBuilder)(recoveredValue708)).append((int)(recoveredValue642));
                        java.lang.String recoveredValue710 = ((java.lang.StringBuilder)(recoveredValue709)).toString();
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue710));
                        double recoveredValue711 = (double)(recoveredValue644);
                        ((com.spire.presentation.Shape)(recoveredValue665)).setTop((double)(recoveredValue711));
                        float recoveredValue723;
                        joinrecoveredValue712: {
                  if (recoveredValue638 == 0) {
                           float recoveredValue713 = ((com.spire.presentation.Shape)(recoveredValue665)).getWidth();
                           float recoveredValue714 = (recoveredValue703 - recoveredValue713);
                           float recoveredValue715 = recoveredValue714;
                           double recoveredValue716 = (double)(recoveredValue715);
                           ((com.spire.presentation.Shape)(recoveredValue665)).setLeft((double)(recoveredValue716));
                           recoveredValue723 = (float)(recoveredValue715);
                           break joinrecoveredValue712;
                        } else {
                           double recoveredValue718 = (double)(recoveredValue703);
                           ((com.spire.presentation.Shape)(recoveredValue665)).setLeft((double)(recoveredValue718));
                           float recoveredValue719 = ((com.spire.presentation.Shape)(recoveredValue665)).getWidth();
                           float recoveredValue720 = (recoveredValue703 + recoveredValue719);
                           float recoveredValue721 = recoveredValue720;
                           recoveredValue723 = (float)(recoveredValue721);
                           break joinrecoveredValue712;
                        }
                        }
                        int recoveredValue724 = recoveredValue642 + (1);
                        recoveredValue762 = (int)(recoveredValue641);
               recoveredValue763 = (int)(recoveredValue724);
               recoveredValue764 = (float)(recoveredValue723);
               recoveredValue765 = (float)(recoveredValue644);
                        break joinrecoveredValue689;
                     } else {
                        float recoveredValue739;
                        joinrecoveredValue726: {
                  if (recoveredValue641 <= 0) {
                           recoveredValue739 = (float)(recoveredValue644);
                           break joinrecoveredValue726;
                        } else {
                           int recoveredValue731;
                           joinrecoveredValue728: {
                     if (recoveredValue639 == 0) {
                              recoveredValue731 = (int)(-1);
                              break joinrecoveredValue728;
                           } else {
                              recoveredValue731 = (int)(1);
                              break joinrecoveredValue728;
                           }
                           }
                           float recoveredValue732 = (float)(recoveredValue731);
                           float recoveredValue733 = ((com.spire.presentation.Shape)(recoveredValue665)).getHeight();
                           float recoveredValue734 = (recoveredValue732 * recoveredValue733);
                           float recoveredValue735 = (recoveredValue734 * 0.10000000149011612F);
                           float recoveredValue736 = (recoveredValue644 + recoveredValue735);
                           float recoveredValue737 = recoveredValue736;
                           recoveredValue739 = (float)(recoveredValue737);
                           break joinrecoveredValue726;
                        }
                        }
                        java.lang.StringBuilder recoveredValue741 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue742 = "~&1\t+\b0#2\n)Ed";
                        java.lang.String recoveredValue743 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue742));
                        java.lang.StringBuilder recoveredValue744 = ((java.lang.StringBuilder)(recoveredValue741)).insert((int)(0), (java.lang.String)(recoveredValue743));
                        java.lang.StringBuilder recoveredValue745 = ((java.lang.StringBuilder)(recoveredValue744)).append((int)(recoveredValue641));
                        java.lang.String recoveredValue746 = ((java.lang.StringBuilder)(recoveredValue745)).toString();
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue746));
                        double recoveredValue747 = (double)(recoveredValue643);
                        ((com.spire.presentation.Shape)(recoveredValue665)).setLeft((double)(recoveredValue747));
                        float recoveredValue759;
                        joinrecoveredValue748: {
                  if (recoveredValue639 == 0) {
                           float recoveredValue749 = ((com.spire.presentation.Shape)(recoveredValue665)).getHeight();
                           float recoveredValue750 = (recoveredValue739 - recoveredValue749);
                           float recoveredValue751 = recoveredValue750;
                           double recoveredValue752 = (double)(recoveredValue751);
                           ((com.spire.presentation.Shape)(recoveredValue665)).setTop((double)(recoveredValue752));
                           recoveredValue759 = (float)(recoveredValue751);
                           break joinrecoveredValue748;
                        } else {
                           double recoveredValue754 = (double)(recoveredValue739);
                           ((com.spire.presentation.Shape)(recoveredValue665)).setTop((double)(recoveredValue754));
                           float recoveredValue755 = ((com.spire.presentation.Shape)(recoveredValue665)).getHeight();
                           float recoveredValue756 = (recoveredValue739 + recoveredValue755);
                           float recoveredValue757 = recoveredValue756;
                           recoveredValue759 = (float)(recoveredValue757);
                           break joinrecoveredValue748;
                        }
                        }
                        int recoveredValue760 = recoveredValue641 + (1);
                        recoveredValue762 = (int)(recoveredValue760);
               recoveredValue763 = (int)(recoveredValue642);
               recoveredValue764 = (float)(recoveredValue643);
               recoveredValue765 = (float)(recoveredValue759);
                        break joinrecoveredValue689;
                     }
                     }
                     com.spire.presentation.packages.sprgeja recoveredValue766 = recoveredValue645;
                     com.spire.presentation.packages.sprgeja recoveredValue772 = new com.spire.presentation.packages.sprgeja((float)((((com.spire.presentation.Shape)(recoveredValue665)).getLeft())), (float)((((com.spire.presentation.Shape)(recoveredValue665)).getTop())), (float)((((com.spire.presentation.Shape)(recoveredValue665)).getWidth())), (float)((((com.spire.presentation.Shape)(recoveredValue665)).getHeight())));
                     com.spire.presentation.packages.sprgeja recoveredValue773 = recoveredValue772;
                     int recoveredValue939;
                     joinrecoveredValue774: {
               if (recoveredValue640 == null) {
                        recoveredValue939 = (int)(recoveredValue646);
                        break joinrecoveredValue774;
                     } else {
                        float recoveredValue776 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u2546__uFEFF__u2014_();
                        float recoveredValue777 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u2546__uFEFF__u2014_();
                        float recoveredValue778 = (recoveredValue776 - recoveredValue777);
                        float recoveredValue779 = recoveredValue778;
                        float recoveredValue780 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u3181_();
                        float recoveredValue781 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u3181_();
                        float recoveredValue782 = (recoveredValue780 - recoveredValue781);
                        float recoveredValue783 = recoveredValue782;
                        if (recoveredValue646 == 0) {
                           int recoveredValue784 = (recoveredValue779 > 0.0F ? 1 : recoveredValue779 == 0.0F ? 0 : -1);
                           joinrecoveredValue785: {
                     if (recoveredValue784 == 0) {
                              
                              break joinrecoveredValue785;
                           } else {
                              float recoveredValue787 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u2525__uFEFF__u2014_();
                              float recoveredValue788 = (recoveredValue787 * 0.5F);
                              ((com.spire.presentation.ShapeNode)(recoveredValue640)).setHeight((float)(recoveredValue788));
                              float recoveredValue789 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u3181_();
                              float recoveredValue790 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u2525__uFEFF__u2014_();
                              float recoveredValue791 = (recoveredValue790 * 0.25F);
                              float recoveredValue792 = (recoveredValue789 + recoveredValue791);
                              double recoveredValue793 = (double)(recoveredValue792);
                              ((com.spire.presentation.ShapeNode)(recoveredValue640)).setTop((double)(recoveredValue793));
                              int recoveredValue794 = (recoveredValue779 > 0.0F ? 1 : recoveredValue779 == 0.0F ? 0 : -1);
                              if (recoveredValue794 <= 0) {
                                 float recoveredValue795 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue796 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u222B__u00AC_();
                                 float recoveredValue797 = (recoveredValue795 + recoveredValue796);
                                 double recoveredValue798 = (double)(recoveredValue797);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setLeft((double)(recoveredValue798));
                                 float recoveredValue799 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue800 = ((com.spire.presentation.ShapeNode)(recoveredValue640)).getLeft();
                                 float recoveredValue801 = (recoveredValue799 - recoveredValue800);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setWidth((float)(recoveredValue801));
                                 
                                 break joinrecoveredValue785;
                              } else {
                                 float recoveredValue803 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue804 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u222B__u00AC_();
                                 float recoveredValue805 = (recoveredValue803 + recoveredValue804);
                                 double recoveredValue806 = (double)(recoveredValue805);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setLeft((double)(recoveredValue806));
                                 float recoveredValue807 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue808 = ((com.spire.presentation.ShapeNode)(recoveredValue640)).getLeft();
                                 float recoveredValue809 = (recoveredValue807 - recoveredValue808);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setWidth((float)(recoveredValue809));
                                 
                                 break joinrecoveredValue785;
                              }
                           }
                           }
                           int recoveredValue811 = (recoveredValue783 > 0.0F ? 1 : recoveredValue783 == 0.0F ? 0 : -1);
                           if (recoveredValue811 == 0) {
                              recoveredValue939 = (int)(recoveredValue646);
                              break joinrecoveredValue774;
                           } else {
                              float recoveredValue813 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u222B__u00AC_();
                              float recoveredValue814 = (recoveredValue813 * 0.5F);
                              ((com.spire.presentation.ShapeNode)(recoveredValue640)).setWidth((float)(recoveredValue814));
                              float recoveredValue815 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u2546__uFEFF__u2014_();
                              float recoveredValue816 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u222B__u00AC_();
                              float recoveredValue817 = (recoveredValue816 * 0.25F);
                              float recoveredValue818 = (recoveredValue815 + recoveredValue817);
                              double recoveredValue819 = (double)(recoveredValue818);
                              ((com.spire.presentation.ShapeNode)(recoveredValue640)).setLeft((double)(recoveredValue819));
                              int recoveredValue820 = (recoveredValue783 > 0.0F ? 1 : recoveredValue783 == 0.0F ? 0 : -1);
                              if (recoveredValue820 <= 0) {
                                 float recoveredValue821 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u3181_();
                                 float recoveredValue822 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u2525__uFEFF__u2014_();
                                 float recoveredValue823 = (recoveredValue821 + recoveredValue822);
                                 double recoveredValue824 = (double)(recoveredValue823);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setTop((double)(recoveredValue824));
                                 float recoveredValue825 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u3181_();
                                 float recoveredValue826 = ((com.spire.presentation.ShapeNode)(recoveredValue640)).getTop();
                                 float recoveredValue827 = (recoveredValue825 - recoveredValue826);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setHeight((float)(recoveredValue827));
                                 recoveredValue939 = (int)(recoveredValue646);
                                 break joinrecoveredValue774;
                              } else {
                                 float recoveredValue829 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u3181_();
                                 float recoveredValue830 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u2525__uFEFF__u2014_();
                                 float recoveredValue831 = (recoveredValue829 + recoveredValue830);
                                 double recoveredValue832 = (double)(recoveredValue831);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setTop((double)(recoveredValue832));
                                 float recoveredValue833 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u3181_();
                                 float recoveredValue834 = ((com.spire.presentation.ShapeNode)(recoveredValue640)).getTop();
                                 float recoveredValue835 = (recoveredValue833 - recoveredValue834);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setHeight((float)(recoveredValue835));
                                 recoveredValue939 = (int)(recoveredValue646);
                                 break joinrecoveredValue774;
                              }
                           }
                        } else {
                           int recoveredValue837 = 0;
                           java.lang.String recoveredValue838 = "col";
                           java.lang.String recoveredValue839 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u203C_;
                           boolean recoveredValue840 = ((java.lang.String)(recoveredValue838)).equals((java.lang.Object)(recoveredValue839));
                           if ((recoveredValue840 ? 1 : 0) == 0) {
                              int recoveredValue841 = (recoveredValue783 > 0.0F ? 1 : recoveredValue783 == 0.0F ? 0 : -1);
                              joinrecoveredValue842: {
                        if (recoveredValue841 <= 0) {
                                 float recoveredValue843 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u3181_();
                                 float recoveredValue844 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u2525__uFEFF__u2014_();
                                 float recoveredValue845 = (recoveredValue843 + recoveredValue844);
                                 double recoveredValue846 = (double)(recoveredValue845);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setTop((double)(recoveredValue846));
                                 float recoveredValue847 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u3181_();
                                 float recoveredValue848 = ((com.spire.presentation.ShapeNode)(recoveredValue640)).getTop();
                                 float recoveredValue849 = (recoveredValue847 - recoveredValue848);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setHeight((float)(recoveredValue849));
                                 
                                 break joinrecoveredValue842;
                              } else {
                                 float recoveredValue851 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u3181_();
                                 float recoveredValue852 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u2525__uFEFF__u2014_();
                                 float recoveredValue853 = (recoveredValue851 + recoveredValue852);
                                 double recoveredValue854 = (double)(recoveredValue853);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setTop((double)(recoveredValue854));
                                 float recoveredValue855 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u3181_();
                                 float recoveredValue856 = ((com.spire.presentation.ShapeNode)(recoveredValue640)).getTop();
                                 float recoveredValue857 = (recoveredValue855 - recoveredValue856);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setHeight((float)(recoveredValue857));
                                 
                                 break joinrecoveredValue842;
                              }
                              }
                              java.lang.String recoveredValue859 = "revDir";
                              java.lang.String recoveredValue860 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u2021_;
                              boolean recoveredValue861 = ((java.lang.String)(recoveredValue859)).equals((java.lang.Object)(recoveredValue860));
                              if ((recoveredValue861 ? 1 : 0) == 0) {
                                 int recoveredValue862 = (recoveredValue779 > 0.0F ? 1 : recoveredValue779 == 0.0F ? 0 : -1);
                                 if (recoveredValue862 <= 0) {
                                    float recoveredValue863 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u2546__uFEFF__u2014_();
                                    float recoveredValue864 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u222B__u00AC_();
                                    float recoveredValue865 = (recoveredValue864 * 0.25F);
                                    float recoveredValue866 = (recoveredValue863 + recoveredValue865);
                                    double recoveredValue867 = (double)(recoveredValue866);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue640)).setLeft((double)(recoveredValue867));
                                    float recoveredValue868 = -(recoveredValue779);
                                    float recoveredValue869 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u222B__u00AC_();
                                    float recoveredValue870 = (recoveredValue869 * 0.5F);
                                    float recoveredValue871 = (recoveredValue868 + recoveredValue870);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue640)).setWidth((float)(recoveredValue871));
                                    recoveredValue939 = (int)(recoveredValue837);
                                    break joinrecoveredValue774;
                                 } else {
                                    float recoveredValue873 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u2546__uFEFF__u2014_();
                                    float recoveredValue874 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u222B__u00AC_();
                                    float recoveredValue875 = (recoveredValue874 * 0.25F);
                                    float recoveredValue876 = (recoveredValue873 + recoveredValue875);
                                    double recoveredValue877 = (double)(recoveredValue876);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue640)).setLeft((double)(recoveredValue877));
                                    float recoveredValue878 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u222B__u00AC_();
                                    float recoveredValue879 = (recoveredValue878 * 0.5F);
                                    float recoveredValue880 = (recoveredValue779 + recoveredValue879);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue640)).setWidth((float)(recoveredValue880));
                                    recoveredValue939 = (int)(recoveredValue837);
                                    break joinrecoveredValue774;
                                 }
                              } else {
                                 float recoveredValue882 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u222B__u00AC_();
                                 float recoveredValue883 = (recoveredValue882 * 0.5F);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setWidth((float)(recoveredValue883));
                                 float recoveredValue884 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue885 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u222B__u00AC_();
                                 float recoveredValue886 = (recoveredValue885 * 0.25F);
                                 float recoveredValue887 = (recoveredValue884 + recoveredValue886);
                                 double recoveredValue888 = (double)(recoveredValue887);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setLeft((double)(recoveredValue888));
                                 recoveredValue939 = (int)(recoveredValue837);
                                 break joinrecoveredValue774;
                              }
                           } else {
                              int recoveredValue890 = (recoveredValue779 > 0.0F ? 1 : recoveredValue779 == 0.0F ? 0 : -1);
                              joinrecoveredValue891: {
                        if (recoveredValue890 <= 0) {
                                 float recoveredValue892 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue893 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u222B__u00AC_();
                                 float recoveredValue894 = (recoveredValue892 + recoveredValue893);
                                 double recoveredValue895 = (double)(recoveredValue894);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setLeft((double)(recoveredValue895));
                                 float recoveredValue896 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue897 = ((com.spire.presentation.ShapeNode)(recoveredValue640)).getLeft();
                                 float recoveredValue898 = (recoveredValue896 - recoveredValue897);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setWidth((float)(recoveredValue898));
                                 
                                 break joinrecoveredValue891;
                              } else {
                                 float recoveredValue900 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue901 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u222B__u00AC_();
                                 float recoveredValue902 = (recoveredValue900 + recoveredValue901);
                                 double recoveredValue903 = (double)(recoveredValue902);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setLeft((double)(recoveredValue903));
                                 float recoveredValue904 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue905 = ((com.spire.presentation.ShapeNode)(recoveredValue640)).getLeft();
                                 float recoveredValue906 = (recoveredValue904 - recoveredValue905);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setWidth((float)(recoveredValue906));
                                 
                                 break joinrecoveredValue891;
                              }
                              }
                              java.lang.String recoveredValue908 = "revDir";
                              java.lang.String recoveredValue909 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u2021_;
                              boolean recoveredValue910 = ((java.lang.String)(recoveredValue908)).equals((java.lang.Object)(recoveredValue909));
                              if ((recoveredValue910 ? 1 : 0) == 0) {
                                 int recoveredValue911 = (recoveredValue783 > 0.0F ? 1 : recoveredValue783 == 0.0F ? 0 : -1);
                                 if (recoveredValue911 <= 0) {
                                    float recoveredValue912 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u3181_();
                                    float recoveredValue913 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u2525__uFEFF__u2014_();
                                    float recoveredValue914 = (recoveredValue913 * 0.25F);
                                    float recoveredValue915 = (recoveredValue912 + recoveredValue914);
                                    double recoveredValue916 = (double)(recoveredValue915);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue640)).setTop((double)(recoveredValue916));
                                    float recoveredValue917 = -(recoveredValue783);
                                    float recoveredValue918 = ((com.spire.presentation.packages.sprgeja)(recoveredValue773)).spr_u2525__uFEFF__u2014_();
                                    float recoveredValue919 = (recoveredValue918 * 0.5F);
                                    float recoveredValue920 = (recoveredValue917 + recoveredValue919);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue640)).setHeight((float)(recoveredValue920));
                                    recoveredValue939 = (int)(recoveredValue837);
                                    break joinrecoveredValue774;
                                 } else {
                                    float recoveredValue922 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u3181_();
                                    float recoveredValue923 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u2525__uFEFF__u2014_();
                                    float recoveredValue924 = (recoveredValue923 * 0.25F);
                                    float recoveredValue925 = (recoveredValue922 + recoveredValue924);
                                    double recoveredValue926 = (double)(recoveredValue925);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue640)).setTop((double)(recoveredValue926));
                                    float recoveredValue927 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u2525__uFEFF__u2014_();
                                    float recoveredValue928 = (recoveredValue927 * 0.5F);
                                    float recoveredValue929 = (recoveredValue783 + recoveredValue928);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue640)).setHeight((float)(recoveredValue929));
                                    recoveredValue939 = (int)(recoveredValue837);
                                    break joinrecoveredValue774;
                                 }
                              } else {
                                 float recoveredValue931 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u2525__uFEFF__u2014_();
                                 float recoveredValue932 = (recoveredValue931 * 0.5F);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setHeight((float)(recoveredValue932));
                                 float recoveredValue933 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u3181_();
                                 float recoveredValue934 = ((com.spire.presentation.packages.sprgeja)(recoveredValue766)).spr_u2525__uFEFF__u2014_();
                                 float recoveredValue935 = (recoveredValue934 * 0.25F);
                                 float recoveredValue936 = (recoveredValue933 + recoveredValue935);
                                 double recoveredValue937 = (double)(recoveredValue936);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue640)).setTop((double)(recoveredValue937));
                                 recoveredValue939 = (int)(recoveredValue837);
                                 break joinrecoveredValue774;
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue978;
                     int recoveredValue979;
                     float recoveredValue980;
                     float recoveredValue981;
                     int recoveredValue982;
                     joinrecoveredValue940: {
               if (recoveredValue762 < recoveredValue576) {
                        recoveredValue978 = (int)(recoveredValue639);
               recoveredValue979 = (int)(recoveredValue762);
               recoveredValue980 = (float)(recoveredValue764);
               recoveredValue981 = (float)(recoveredValue765);
               recoveredValue982 = (int)(recoveredValue939);
                        break joinrecoveredValue940;
                     } else {
                        int recoveredValue942 = 0;
                        int recoveredValue943 = 1;
                        float recoveredValue950;
                        joinrecoveredValue944: {
                  if (recoveredValue638 == 0) {
                           recoveredValue950 = (float)(recoveredValue764);
                           break joinrecoveredValue944;
                        } else {
                           float recoveredValue946 = ((com.spire.presentation.Shape)(recoveredValue665)).getWidth();
                           float recoveredValue947 = (recoveredValue764 + recoveredValue946);
                           float recoveredValue948 = recoveredValue947;
                           recoveredValue950 = (float)(recoveredValue948);
                           break joinrecoveredValue944;
                        }
                        }
                        int recoveredValue954;
                        joinrecoveredValue951: {
                  if (recoveredValue638 == 0) {
                           recoveredValue954 = (int)(-1);
                           break joinrecoveredValue951;
                        } else {
                           recoveredValue954 = (int)(1);
                           break joinrecoveredValue951;
                        }
                        }
                        int recoveredValue955 = (recoveredValue954 * 48);
                        float recoveredValue956 = (float)(recoveredValue955);
                        float recoveredValue957 = (recoveredValue950 + recoveredValue956);
                        float recoveredValue958 = recoveredValue957;
                        java.lang.String recoveredValue959 = "revDir";
                        java.lang.String recoveredValue960 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u2021_;
                        boolean recoveredValue961 = ((java.lang.String)(recoveredValue959)).equals((java.lang.Object)(recoveredValue960));
                        int recoveredValue971;
                        float recoveredValue972;
                        joinrecoveredValue962: {
                  if ((recoveredValue961 ? 1 : 0) == 0) {
                           float recoveredValue963 = recoveredValue623;
                           recoveredValue971 = (int)(recoveredValue639);
                  recoveredValue972 = (float)(recoveredValue963);
                           break joinrecoveredValue962;
                        } else {
                           int recoveredValue968;
                           joinrecoveredValue965: {
                     if (recoveredValue639 != 0) {
                              recoveredValue968 = (int)(0);
                              break joinrecoveredValue965;
                           } else {
                              recoveredValue968 = (int)(1);
                              break joinrecoveredValue965;
                           }
                           }
                           int recoveredValue969 = recoveredValue968;
                           recoveredValue971 = (int)(recoveredValue969);
                  recoveredValue972 = (float)(recoveredValue765);
                           break joinrecoveredValue962;
                        }
                        }
                        if (recoveredValue638 != 0) {
                           recoveredValue978 = (int)(recoveredValue971);
               recoveredValue979 = (int)(recoveredValue942);
               recoveredValue980 = (float)(recoveredValue958);
               recoveredValue981 = (float)(recoveredValue972);
               recoveredValue982 = (int)(recoveredValue943);
                           break joinrecoveredValue940;
                        } else {
                           float recoveredValue974 = ((com.spire.presentation.Shape)(recoveredValue665)).getWidth();
                           float recoveredValue975 = (recoveredValue958 - recoveredValue974);
                           float recoveredValue976 = recoveredValue975;
                           recoveredValue978 = (int)(recoveredValue971);
               recoveredValue979 = (int)(recoveredValue942);
               recoveredValue980 = (float)(recoveredValue976);
               recoveredValue981 = (float)(recoveredValue972);
               recoveredValue982 = (int)(recoveredValue943);
                           break joinrecoveredValue940;
                        }
                     }
                     }
                     if (recoveredValue763 < recoveredValue577) {
                        recoveredValue1020 = (int)(recoveredValue638);
            recoveredValue1021 = (int)(recoveredValue978);
            recoveredValue1022 = (com.spire.presentation.ShapeNode)(recoveredValue640);
            recoveredValue1023 = (int)(recoveredValue979);
            recoveredValue1024 = (int)(recoveredValue763);
            recoveredValue1025 = (float)(recoveredValue980);
            recoveredValue1026 = (float)(recoveredValue981);
            recoveredValue1027 = (com.spire.presentation.packages.sprgeja)(recoveredValue773);
            recoveredValue1028 = (com.spire.presentation.packages.sprgeja)(recoveredValue766);
            recoveredValue1029 = (int)(recoveredValue982);
                        break joinrecoveredValue682;
                     } else {
                        int recoveredValue984 = 0;
                        int recoveredValue985 = 1;
                        float recoveredValue992;
                        joinrecoveredValue986: {
                  if (recoveredValue978 == 0) {
                           recoveredValue992 = (float)(recoveredValue981);
                           break joinrecoveredValue986;
                        } else {
                           float recoveredValue988 = ((com.spire.presentation.Shape)(recoveredValue665)).getHeight();
                           float recoveredValue989 = (recoveredValue981 + recoveredValue988);
                           float recoveredValue990 = recoveredValue989;
                           recoveredValue992 = (float)(recoveredValue990);
                           break joinrecoveredValue986;
                        }
                        }
                        int recoveredValue996;
                        joinrecoveredValue993: {
                  if (recoveredValue978 == 0) {
                           recoveredValue996 = (int)(-1);
                           break joinrecoveredValue993;
                        } else {
                           recoveredValue996 = (int)(1);
                           break joinrecoveredValue993;
                        }
                        }
                        int recoveredValue997 = (recoveredValue996 * 48);
                        float recoveredValue998 = (float)(recoveredValue997);
                        float recoveredValue999 = (recoveredValue992 + recoveredValue998);
                        float recoveredValue1000 = recoveredValue999;
                        java.lang.String recoveredValue1001 = "revDir";
                        java.lang.String recoveredValue1002 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u2021_;
                        boolean recoveredValue1003 = ((java.lang.String)(recoveredValue1001)).equals((java.lang.Object)(recoveredValue1002));
                        int recoveredValue1013;
                        float recoveredValue1014;
                        joinrecoveredValue1004: {
                  if ((recoveredValue1003 ? 1 : 0) == 0) {
                           float recoveredValue1005 = recoveredValue622;
                           recoveredValue1013 = (int)(recoveredValue638);
                  recoveredValue1014 = (float)(recoveredValue1005);
                           break joinrecoveredValue1004;
                        } else {
                           int recoveredValue1010;
                           joinrecoveredValue1007: {
                     if (recoveredValue638 != 0) {
                              recoveredValue1010 = (int)(0);
                              break joinrecoveredValue1007;
                           } else {
                              recoveredValue1010 = (int)(1);
                              break joinrecoveredValue1007;
                           }
                           }
                           int recoveredValue1011 = recoveredValue1010;
                           recoveredValue1013 = (int)(recoveredValue1011);
                  recoveredValue1014 = (float)(recoveredValue980);
                           break joinrecoveredValue1004;
                        }
                        }
                        if (recoveredValue978 != 0) {
                           recoveredValue1020 = (int)(recoveredValue1013);
            recoveredValue1021 = (int)(recoveredValue978);
            recoveredValue1022 = (com.spire.presentation.ShapeNode)(recoveredValue640);
            recoveredValue1023 = (int)(recoveredValue979);
            recoveredValue1024 = (int)(recoveredValue984);
            recoveredValue1025 = (float)(recoveredValue1014);
            recoveredValue1026 = (float)(recoveredValue1000);
            recoveredValue1027 = (com.spire.presentation.packages.sprgeja)(recoveredValue773);
            recoveredValue1028 = (com.spire.presentation.packages.sprgeja)(recoveredValue766);
            recoveredValue1029 = (int)(recoveredValue985);
                           break joinrecoveredValue682;
                        } else {
                           float recoveredValue1016 = ((com.spire.presentation.Shape)(recoveredValue665)).getHeight();
                           float recoveredValue1017 = (recoveredValue1000 - recoveredValue1016);
                           float recoveredValue1018 = recoveredValue1017;
                           recoveredValue1020 = (int)(recoveredValue1013);
            recoveredValue1021 = (int)(recoveredValue978);
            recoveredValue1022 = (com.spire.presentation.ShapeNode)(recoveredValue640);
            recoveredValue1023 = (int)(recoveredValue979);
            recoveredValue1024 = (int)(recoveredValue984);
            recoveredValue1025 = (float)(recoveredValue1014);
            recoveredValue1026 = (float)(recoveredValue1018);
            recoveredValue1027 = (com.spire.presentation.packages.sprgeja)(recoveredValue773);
            recoveredValue1028 = (com.spire.presentation.packages.sprgeja)(recoveredValue766);
            recoveredValue1029 = (int)(recoveredValue985);
                           break joinrecoveredValue682;
                        }
                     }
                  }
                  }
                  int recoveredValue1030 = recoveredValue647 + (1);
                  int recoveredValue1031 = (int)(recoveredValue1020);
                  int recoveredValue1032 = (int)(recoveredValue1021);
                  com.spire.presentation.ShapeNode recoveredValue1033 = (com.spire.presentation.ShapeNode)(recoveredValue1022);
                  int recoveredValue1034 = (int)(recoveredValue1023);
                  int recoveredValue1035 = (int)(recoveredValue1024);
                  float recoveredValue1036 = (float)(recoveredValue1025);
                  float recoveredValue1037 = (float)(recoveredValue1026);
                  com.spire.presentation.packages.sprgeja recoveredValue1038 = (com.spire.presentation.packages.sprgeja)(recoveredValue1027);
                  int recoveredValue1039 = (int)(recoveredValue1029);
                  int recoveredValue1040 = (int)(recoveredValue1030);
                  int recoveredValue1041 = (int)(recoveredValue1030);
                  recoveredValue638 = recoveredValue1031;
                  recoveredValue639 = recoveredValue1032;
                  recoveredValue640 = recoveredValue1033;
                  recoveredValue641 = recoveredValue1034;
                  recoveredValue642 = recoveredValue1035;
                  recoveredValue643 = recoveredValue1036;
                  recoveredValue644 = recoveredValue1037;
                  recoveredValue645 = recoveredValue1038;
                  recoveredValue646 = recoveredValue1039;
                  recoveredValue647 = recoveredValue1040;
                  recoveredValue648 = recoveredValue1041;
                  continue looprecoveredValue649;
               }
            }
            }
            this.spr_u2512__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            int recoveredValue1052 = 0;
            int recoveredValue1053 = (int)(recoveredValue1052);
            int recoveredValue1054 = (int)(0);
            looprecoveredValue1055: while (true) {
               int recoveredValue1056 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).size();
               if (recoveredValue1054 >= recoveredValue1056) {
                  int recoveredValue1057 = 0;
                  int recoveredValue1058 = (int)(recoveredValue1057);
                  int recoveredValue1059 = (int)(0);
                  looprecoveredValue1060: while (true) {
                     int recoveredValue1061 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).size();
                     if (recoveredValue1059 >= recoveredValue1061) {
                        return;
                     } else {
                        java.lang.StringBuilder recoveredValue1063 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue1064 = "\"l~66\u0004.\u0000~51\u00167\u00117\n0E\u0005";
                        java.lang.String recoveredValue1065 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue1064));
                        java.lang.StringBuilder recoveredValue1066 = ((java.lang.StringBuilder)(recoveredValue1063)).insert((int)(0), (java.lang.String)(recoveredValue1065));
                        java.lang.StringBuilder recoveredValue1067 = ((java.lang.StringBuilder)(recoveredValue1066)).append((int)(recoveredValue1058));
                        java.lang.String recoveredValue1068 = ((java.lang.StringBuilder)(recoveredValue1067)).toString();
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue1068));
                        java.lang.Object recoveredValue1069 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).get((int)(recoveredValue1058));
                        com.spire.presentation.packages.sprair recoveredValue1070 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue1069));
                        com.spire.presentation.Shape recoveredValue1071 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue1070));
                        com.spire.presentation.Shape recoveredValue1072 = recoveredValue1071;
                        java.lang.StringBuilder recoveredValue1074 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue1075 = "TR)";
                        java.lang.String recoveredValue1076 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue1075));
                        java.lang.StringBuilder recoveredValue1077 = ((java.lang.StringBuilder)(recoveredValue1074)).insert((int)(0), (java.lang.String)(recoveredValue1076));
                        float recoveredValue1078 = ((com.spire.presentation.Shape)(recoveredValue1072)).getLeft();
                        java.lang.StringBuilder recoveredValue1079 = ((java.lang.StringBuilder)(recoveredValue1077)).append((float)(recoveredValue1078));
                        java.lang.String recoveredValue1080 = "~J~";
                        java.lang.String recoveredValue1081 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue1080));
                        java.lang.StringBuilder recoveredValue1082 = ((java.lang.StringBuilder)(recoveredValue1079)).append((java.lang.String)(recoveredValue1081));
                        float recoveredValue1083 = ((com.spire.presentation.Shape)(recoveredValue1072)).getTop();
                        int recoveredValue1084 = recoveredValue1058 + (1);
                        java.lang.StringBuilder recoveredValue1085 = ((java.lang.StringBuilder)(recoveredValue1082)).append((float)(recoveredValue1083));
                        java.lang.String recoveredValue1086 = ((java.lang.StringBuilder)(recoveredValue1085)).toString();
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue1086));
                        int recoveredValue1087 = (int)(recoveredValue1084);
                        int recoveredValue1088 = (int)(recoveredValue1084);
                        recoveredValue1058 = recoveredValue1087;
                        recoveredValue1059 = recoveredValue1088;
                        continue looprecoveredValue1060;
                     }
                  }
               } else {
                  java.lang.Object recoveredValue1089 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).get((int)(recoveredValue1053));
                  com.spire.presentation.packages.sprair recoveredValue1090 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue1089));
                  com.spire.presentation.packages.sprair recoveredValue1091 = recoveredValue1090;
                  ((com.spire.presentation.packages.sprair)(recoveredValue1091)).spr_u00B6_ = arg1;
                  int recoveredValue1092 = recoveredValue1053 + (1);
                  ((com.spire.presentation.packages.sprekr)(this)).spr_u2528__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue1091), (boolean)(((0 & 1) != 0)));
                  int recoveredValue1093 = (int)(recoveredValue1092);
                  int recoveredValue1094 = (int)(recoveredValue1092);
                  recoveredValue1053 = recoveredValue1093;
                  recoveredValue1054 = recoveredValue1094;
                  continue looprecoveredValue1055;
               }
            }
         } else {
            com.spire.presentation.packages.sprphja recoveredValue1098 = new com.spire.presentation.packages.sprphja((float)((((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u201D_)), (float)((((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2020_)));
            com.spire.presentation.packages.sprphja recoveredValue1099 = recoveredValue1098;
            java.lang.Object recoveredValue1100 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).get((int)(0));
            com.spire.presentation.packages.sprair recoveredValue1101 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue1100));
            com.spire.presentation.Shape recoveredValue1102 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue1101));
            com.spire.presentation.Shape recoveredValue1103 = recoveredValue1102;
            com.spire.presentation.packages.sprphja recoveredValue1107 = new com.spire.presentation.packages.sprphja((float)((((com.spire.presentation.Shape)(recoveredValue1103)).getWidth())), (float)((((com.spire.presentation.Shape)(recoveredValue1103)).getHeight())));
            com.spire.presentation.packages.sprphja recoveredValue1108 = recoveredValue1107;
            java.lang.Object recoveredValue1109 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).get((int)(1));
            com.spire.presentation.packages.sprair recoveredValue1110 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue1109));
            com.spire.presentation.Shape recoveredValue1111 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue1110));
            com.spire.presentation.Shape recoveredValue1112 = recoveredValue1111;
            com.spire.presentation.packages.sprphja recoveredValue1116 = new com.spire.presentation.packages.sprphja((float)((((com.spire.presentation.Shape)(recoveredValue1112)).getWidth())), (float)((((com.spire.presentation.Shape)(recoveredValue1112)).getHeight())));
            com.spire.presentation.packages.sprphja recoveredValue1117 = recoveredValue1116;
            int recoveredValue1118 = recoveredValue37;
            float recoveredValue1119 = 0.0F;
            int recoveredValue1121 = (int)(recoveredValue32);
            int recoveredValue1122 = (int)(recoveredValue33);
            int recoveredValue1123 = (int)(recoveredValue1118);
            float recoveredValue1124 = (float)(recoveredValue1119);
            int recoveredValue1216;
            int recoveredValue1217;
            com.spire.presentation.packages.sprphja recoveredValue1218;
            com.spire.presentation.packages.sprphja recoveredValue1219;
            int recoveredValue1220;
            float recoveredValue1221;
            int recoveredValue1222;
            int recoveredValue1223;
            int recoveredValue1224;
            float recoveredValue1225;
            loopExitrecoveredValue1120: {
      looprecoveredValue1125: while (true) {
               int recoveredValue1126 = 1;
               int recoveredValue1127 = 0;
               int recoveredValue1128 = recoveredValue37;
               com.spire.presentation.packages.sprphja recoveredValue1139 = new com.spire.presentation.packages.sprphja((float)((((com.spire.presentation.packages.sprphja)(recoveredValue1108)).spr_u222B__u00AC_())), (float)(((((((float)(recoveredValue1123)) * (((com.spire.presentation.packages.sprphja)(recoveredValue1108)).spr_u2525__uFEFF__u2014_()))) + ((((float)(((recoveredValue1123 - 1)))) * (((com.spire.presentation.packages.sprphja)(recoveredValue1117)).spr_u222B__u00AC_())))))));
               com.spire.presentation.packages.sprphja recoveredValue1140 = recoveredValue1139;
               com.spire.presentation.packages.sprphja recoveredValue1151 = new com.spire.presentation.packages.sprphja((float)(((((((float)(recoveredValue1123)) * (((com.spire.presentation.packages.sprphja)(recoveredValue1108)).spr_u222B__u00AC_()))) + ((((float)(((recoveredValue1123 - 1)))) * (((com.spire.presentation.packages.sprphja)(recoveredValue1117)).spr_u222B__u00AC_())))))), (float)((((com.spire.presentation.packages.sprphja)(recoveredValue1108)).spr_u2525__uFEFF__u2014_())));
               com.spire.presentation.packages.sprphja recoveredValue1152 = recoveredValue1151;
               int recoveredValue1154 = (int)(recoveredValue1126);
               int recoveredValue1155 = (int)(recoveredValue1127);
               int recoveredValue1156 = (int)(recoveredValue1128);
               int recoveredValue1157 = (int)(recoveredValue1128);
               int recoveredValue1183;
               int recoveredValue1184;
               int recoveredValue1185;
               loopExitrecoveredValue1153: {
         looprecoveredValue1158: while (true) {
                  if (recoveredValue1157 <= 0) {
                     recoveredValue1183 = (int)(recoveredValue1154);
         recoveredValue1184 = (int)(recoveredValue1155);
         recoveredValue1185 = (int)(recoveredValue1156);
                     break loopExitrecoveredValue1153;
                  } else {
                     int recoveredValue1160 = recoveredValue1155 + (1);
                     int recoveredValue1176;
                     int recoveredValue1177;
                     joinrecoveredValue1161: {
               if (recoveredValue1160 <= recoveredValue1123) {
                        recoveredValue1176 = (int)(recoveredValue1154);
               recoveredValue1177 = (int)(recoveredValue1160);
                        break joinrecoveredValue1161;
                     } else {
                        int recoveredValue1163 = 1;
                        int recoveredValue1164 = recoveredValue1154 + (1);
                        float recoveredValue1165 = ((com.spire.presentation.packages.sprphja)(recoveredValue1140)).spr_u222B__u00AC_();
                        float recoveredValue1166 = ((com.spire.presentation.packages.sprphja)(recoveredValue1117)).spr_u222B__u00AC_();
                        float recoveredValue1167 = (recoveredValue1165 + recoveredValue1166);
                        float recoveredValue1168 = ((com.spire.presentation.packages.sprphja)(recoveredValue1108)).spr_u222B__u00AC_();
                        float recoveredValue1169 = (recoveredValue1167 + recoveredValue1168);
                        ((com.spire.presentation.packages.sprphja)(recoveredValue1140)).spr_u2339__u00AC_((float)(recoveredValue1169));
                        float recoveredValue1170 = ((com.spire.presentation.packages.sprphja)(recoveredValue1152)).spr_u2525__uFEFF__u2014_();
                        float recoveredValue1171 = ((com.spire.presentation.packages.sprphja)(recoveredValue1117)).spr_u222B__u00AC_();
                        float recoveredValue1172 = (recoveredValue1170 + recoveredValue1171);
                        float recoveredValue1173 = ((com.spire.presentation.packages.sprphja)(recoveredValue1108)).spr_u2525__uFEFF__u2014_();
                        float recoveredValue1174 = (recoveredValue1172 + recoveredValue1173);
                        ((com.spire.presentation.packages.sprphja)(recoveredValue1152)).spr_u2581__u2539_((float)(recoveredValue1174));
                        recoveredValue1176 = (int)(recoveredValue1164);
               recoveredValue1177 = (int)(recoveredValue1163);
                        break joinrecoveredValue1161;
                     }
                     }
                     int recoveredValue1178 = recoveredValue1156 + (-1);
                     int recoveredValue1179 = (int)(recoveredValue1176);
                     int recoveredValue1180 = (int)(recoveredValue1177);
                     int recoveredValue1181 = (int)(recoveredValue1178);
                     int recoveredValue1182 = (int)(recoveredValue1178);
                     recoveredValue1154 = recoveredValue1179;
                     recoveredValue1155 = recoveredValue1180;
                     recoveredValue1156 = recoveredValue1181;
                     recoveredValue1157 = recoveredValue1182;
                     continue looprecoveredValue1158;
                  }
               }
               }
               float recoveredValue1186 = this.spr_u2447__u2540_((com.spire.presentation.packages.sprphja)(recoveredValue1099), (com.spire.presentation.packages.sprphja)(recoveredValue1140));
               float recoveredValue1187 = recoveredValue1186;
               int recoveredValue1188 = (recoveredValue1186 > recoveredValue1124 ? 1 : recoveredValue1186 == recoveredValue1124 ? 0 : -1);
               int recoveredValue1195;
               int recoveredValue1196;
               float recoveredValue1197;
               joinrecoveredValue1189: {
         if (recoveredValue1188 <= 0) {
                  recoveredValue1195 = (int)(recoveredValue1121);
         recoveredValue1196 = (int)(recoveredValue1122);
         recoveredValue1197 = (float)(recoveredValue1124);
                  break joinrecoveredValue1189;
               } else {
                  float recoveredValue1191 = recoveredValue1187;
                  int recoveredValue1192 = recoveredValue1183;
                  int recoveredValue1193 = recoveredValue1123;
                  recoveredValue1195 = (int)(recoveredValue1193);
         recoveredValue1196 = (int)(recoveredValue1192);
         recoveredValue1197 = (float)(recoveredValue1191);
                  break joinrecoveredValue1189;
               }
               }
               float recoveredValue1198 = this.spr_u2447__u2540_((com.spire.presentation.packages.sprphja)(recoveredValue1099), (com.spire.presentation.packages.sprphja)(recoveredValue1152));
               float recoveredValue1199 = recoveredValue1198;
               int recoveredValue1200 = (recoveredValue1198 > recoveredValue1197 ? 1 : recoveredValue1198 == recoveredValue1197 ? 0 : -1);
               int recoveredValue1207;
               int recoveredValue1208;
               float recoveredValue1209;
               joinrecoveredValue1201: {
         if (recoveredValue1200 <= 0) {
                  recoveredValue1207 = (int)(recoveredValue1195);
         recoveredValue1208 = (int)(recoveredValue1196);
         recoveredValue1209 = (float)(recoveredValue1197);
                  break joinrecoveredValue1201;
               } else {
                  float recoveredValue1203 = recoveredValue1199;
                  int recoveredValue1204 = recoveredValue1123;
                  int recoveredValue1205 = recoveredValue1183;
                  recoveredValue1207 = (int)(recoveredValue1205);
         recoveredValue1208 = (int)(recoveredValue1204);
         recoveredValue1209 = (float)(recoveredValue1203);
                  break joinrecoveredValue1201;
               }
               }
               int recoveredValue1210 = recoveredValue1123 + (-1);
               if (recoveredValue1183 < recoveredValue1210) {
                  int recoveredValue1211 = (int)(recoveredValue1207);
                  int recoveredValue1212 = (int)(recoveredValue1208);
                  int recoveredValue1213 = (int)(recoveredValue1210);
                  float recoveredValue1214 = (float)(recoveredValue1209);
                  recoveredValue1121 = recoveredValue1211;
                  recoveredValue1122 = recoveredValue1212;
                  recoveredValue1123 = recoveredValue1213;
                  recoveredValue1124 = recoveredValue1214;
                  continue looprecoveredValue1125;
               } else {
                  recoveredValue1216 = (int)(recoveredValue1207);
      recoveredValue1217 = (int)(recoveredValue1208);
      recoveredValue1218 = (com.spire.presentation.packages.sprphja)(recoveredValue1140);
      recoveredValue1219 = (com.spire.presentation.packages.sprphja)(recoveredValue1152);
      recoveredValue1220 = (int)(recoveredValue1210);
      recoveredValue1221 = (float)(recoveredValue1209);
      recoveredValue1222 = (int)(recoveredValue1183);
      recoveredValue1223 = (int)(recoveredValue1184);
      recoveredValue1224 = (int)(recoveredValue1185);
      recoveredValue1225 = (float)(recoveredValue1199);
                  break loopExitrecoveredValue1120;
               }
            }
            }
            com.spire.presentation.packages.sprusca recoveredValue1226 = com.spire.presentation.packages.sprekr.spr_u2031_;
            java.lang.String recoveredValue1227 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u00A9_;
            int recoveredValue1228 = ((com.spire.presentation.packages.sprusca)(recoveredValue1226)).spr_u2327__u2157_((java.lang.String)(recoveredValue1227));
            int recoveredValue1268;
            int recoveredValue1269;
            float recoveredValue1270;
            float recoveredValue1271;
            joinrecoveredValue1229: {
      switch ((int)(recoveredValue1228)) {
               case 12: {
               int recoveredValue1230 = (int)(0);
               looprecoveredValue1231: while (true) {
                  int recoveredValue1232 = recoveredValue1230;
                  int recoveredValue1233 = 1;
                  float recoveredValue1234 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2031_;
                  float recoveredValue1235 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u201D_;
                  float recoveredValue1236 = (recoveredValue1234 + recoveredValue1235);
                  float recoveredValue1237 = recoveredValue1236;
                  float recoveredValue1238 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u203C_;
                  float recoveredValue1239 = recoveredValue1238;
                  recoveredValue1268 = (int)(recoveredValue1232);
      recoveredValue1269 = (int)(recoveredValue1233);
      recoveredValue1270 = (float)(recoveredValue1237);
      recoveredValue1271 = (float)(recoveredValue1239);
                  break joinrecoveredValue1229;
               }
               }
               case 13: {
               int recoveredValue1241 = 1;
               int recoveredValue1242 = 0;
               float recoveredValue1243 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2031_;
               float recoveredValue1244 = recoveredValue1243;
               float recoveredValue1245 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u203C_;
               float recoveredValue1246 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2020_;
               float recoveredValue1247 = (recoveredValue1245 + recoveredValue1246);
               float recoveredValue1248 = recoveredValue1247;
               recoveredValue1268 = (int)(recoveredValue1241);
      recoveredValue1269 = (int)(recoveredValue1242);
      recoveredValue1270 = (float)(recoveredValue1244);
      recoveredValue1271 = (float)(recoveredValue1248);
               break joinrecoveredValue1229;
               }
               case 14: {
               int recoveredValue1250 = 0;
               int recoveredValue1251 = 0;
               float recoveredValue1252 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2031_;
               float recoveredValue1253 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u201D_;
               float recoveredValue1254 = (recoveredValue1252 + recoveredValue1253);
               float recoveredValue1255 = recoveredValue1254;
               float recoveredValue1256 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u203C_;
               float recoveredValue1257 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2020_;
               float recoveredValue1258 = (recoveredValue1256 + recoveredValue1257);
               float recoveredValue1259 = recoveredValue1258;
               recoveredValue1268 = (int)(recoveredValue1250);
      recoveredValue1269 = (int)(recoveredValue1251);
      recoveredValue1270 = (float)(recoveredValue1255);
      recoveredValue1271 = (float)(recoveredValue1259);
               break joinrecoveredValue1229;
               }
               default: {
               int recoveredValue1261 = 1;
               int recoveredValue1262 = 1;
               float recoveredValue1263 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u2031_;
               float recoveredValue1264 = recoveredValue1263;
               float recoveredValue1265 = ((com.spire.presentation.packages.sprvnr)(recoveredValue31)).spr_u203C_;
               float recoveredValue1266 = recoveredValue1265;
               recoveredValue1268 = (int)(recoveredValue1261);
      recoveredValue1269 = (int)(recoveredValue1262);
      recoveredValue1270 = (float)(recoveredValue1264);
      recoveredValue1271 = (float)(recoveredValue1266);
               break joinrecoveredValue1229;
               }
            }
            }
            java.lang.Object recoveredValue1272 = null;
            int recoveredValue1273 = 0;
            int recoveredValue1274 = 0;
            float recoveredValue1275 = recoveredValue1270;
            float recoveredValue1276 = recoveredValue1271;
            com.spire.presentation.packages.sprgeja recoveredValue1278 = new com.spire.presentation.packages.sprgeja();
            com.spire.presentation.packages.sprgeja recoveredValue1279 = recoveredValue1278;
            com.spire.presentation.packages.sprgeja recoveredValue1281 = new com.spire.presentation.packages.sprgeja();
            com.spire.presentation.packages.sprgeja recoveredValue1282 = recoveredValue1281;
            int recoveredValue1283 = 0;
            int recoveredValue1284 = 0;
            int recoveredValue1286 = (int)(recoveredValue1268);
            int recoveredValue1287 = (int)(recoveredValue1269);
            com.spire.presentation.ShapeNode recoveredValue1288 = (com.spire.presentation.ShapeNode)((com.spire.presentation.ShapeNode)(recoveredValue1272));
            int recoveredValue1289 = (int)(recoveredValue1273);
            int recoveredValue1290 = (int)(recoveredValue1274);
            float recoveredValue1291 = (float)(recoveredValue1275);
            float recoveredValue1292 = (float)(recoveredValue1276);
            com.spire.presentation.packages.sprgeja recoveredValue1293 = (com.spire.presentation.packages.sprgeja)(recoveredValue1279);
            int recoveredValue1294 = (int)(recoveredValue1283);
            int recoveredValue1295 = (int)(recoveredValue1284);
            int recoveredValue1296 = (int)(0);
            int recoveredValue1690;
            int recoveredValue1691;
            com.spire.presentation.ShapeNode recoveredValue1692;
            int recoveredValue1693;
            int recoveredValue1694;
            float recoveredValue1695;
            float recoveredValue1696;
            com.spire.presentation.packages.sprgeja recoveredValue1697;
            int recoveredValue1698;
            int recoveredValue1699;
            loopExitrecoveredValue1285: {
      looprecoveredValue1297: while (true) {
               int recoveredValue1298 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).size();
               if (recoveredValue1296 >= recoveredValue1298) {
                  recoveredValue1690 = (int)(recoveredValue1286);
      recoveredValue1691 = (int)(recoveredValue1287);
      recoveredValue1692 = (com.spire.presentation.ShapeNode)(recoveredValue1288);
      recoveredValue1693 = (int)(recoveredValue1289);
      recoveredValue1694 = (int)(recoveredValue1290);
      recoveredValue1695 = (float)(recoveredValue1291);
      recoveredValue1696 = (float)(recoveredValue1292);
      recoveredValue1697 = (com.spire.presentation.packages.sprgeja)(recoveredValue1293);
      recoveredValue1698 = (int)(recoveredValue1294);
      recoveredValue1699 = (int)(recoveredValue1295);
                  break loopExitrecoveredValue1285;
               } else {
                  java.lang.StringBuilder recoveredValue1301 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue1302 = "\"l~)1\u0006?\u0011;E\r\r?\u0015;E}";
                  java.lang.String recoveredValue1303 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue1302));
                  java.lang.StringBuilder recoveredValue1304 = ((java.lang.StringBuilder)(recoveredValue1301)).insert((int)(0), (java.lang.String)(recoveredValue1303));
                  java.lang.StringBuilder recoveredValue1305 = ((java.lang.StringBuilder)(recoveredValue1304)).append((int)(recoveredValue1295));
                  java.lang.String recoveredValue1306 = "HR";
                  java.lang.String recoveredValue1307 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue1306));
                  java.lang.StringBuilder recoveredValue1308 = ((java.lang.StringBuilder)(recoveredValue1305)).append((java.lang.String)(recoveredValue1307));
                  java.lang.String recoveredValue1309 = ((java.lang.StringBuilder)(recoveredValue1308)).toString();
                  com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue1309));
                  java.lang.Object recoveredValue1310 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).get((int)(recoveredValue1295));
                  com.spire.presentation.packages.sprair recoveredValue1311 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue1310));
                  com.spire.presentation.Shape recoveredValue1312 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue1311));
                  com.spire.presentation.Shape recoveredValue1313 = recoveredValue1312;
                  boolean recoveredValue1314 = ((java.lang.Object)(recoveredValue1312) instanceof com.spire.presentation.ShapeNode);
                  joinrecoveredValue1315: {
            if ((recoveredValue1314 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue1315;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue1317 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue1313));
                     com.spire.presentation.ShapeNode recoveredValue1318 = recoveredValue1317;
                     java.lang.StringBuilder recoveredValue1320 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue1321 = " ";
                     java.lang.StringBuilder recoveredValue1322 = ((java.lang.StringBuilder)(recoveredValue1320)).insert((int)(0), (java.lang.String)(recoveredValue1321));
                     com.spire.presentation.ShapeType recoveredValue1323 = ((com.spire.presentation.ShapeNode)(recoveredValue1318)).getShapeType();
                     java.lang.StringBuilder recoveredValue1324 = ((java.lang.StringBuilder)(recoveredValue1322)).append((java.lang.Object)(recoveredValue1323));
                     java.lang.String recoveredValue1325 = " ";
                     java.lang.StringBuilder recoveredValue1326 = ((java.lang.StringBuilder)(recoveredValue1324)).append((java.lang.String)(recoveredValue1325));
                     java.lang.String recoveredValue1327 = ((java.lang.StringBuilder)(recoveredValue1326)).toString();
                     com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue1327));
                     
                     break joinrecoveredValue1315;
                  }
                  }
                  int recoveredValue1329 = (recoveredValue1295 % 2);
                  int recoveredValue1668;
                  int recoveredValue1669;
                  com.spire.presentation.ShapeNode recoveredValue1670;
                  int recoveredValue1671;
                  int recoveredValue1672;
                  float recoveredValue1673;
                  float recoveredValue1674;
                  com.spire.presentation.packages.sprgeja recoveredValue1675;
                  com.spire.presentation.packages.sprgeja recoveredValue1676;
                  int recoveredValue1677;
                  joinrecoveredValue1330: {
            if (recoveredValue1329 != 0) {
                     com.spire.presentation.ShapeNode recoveredValue1331 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue1313));
                     com.spire.presentation.ShapeNode recoveredValue1332 = recoveredValue1331;
                     recoveredValue1668 = (int)(recoveredValue1286);
            recoveredValue1669 = (int)(recoveredValue1287);
            recoveredValue1670 = (com.spire.presentation.ShapeNode)(recoveredValue1332);
            recoveredValue1671 = (int)(recoveredValue1289);
            recoveredValue1672 = (int)(recoveredValue1290);
            recoveredValue1673 = (float)(recoveredValue1291);
            recoveredValue1674 = (float)(recoveredValue1292);
            recoveredValue1675 = (com.spire.presentation.packages.sprgeja)(recoveredValue1293);
            recoveredValue1676 = (com.spire.presentation.packages.sprgeja)(recoveredValue1282);
            recoveredValue1677 = (int)(recoveredValue1294);
                     break joinrecoveredValue1330;
                  } else {
                     java.lang.String recoveredValue1334 = "col";
                     java.lang.String recoveredValue1335 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u203C_;
                     boolean recoveredValue1336 = ((java.lang.String)(recoveredValue1334)).equals((java.lang.Object)(recoveredValue1335));
                     int recoveredValue1410;
                     int recoveredValue1411;
                     float recoveredValue1412;
                     float recoveredValue1413;
                     joinrecoveredValue1337: {
               if ((recoveredValue1336 ? 1 : 0) == 0) {
                        float recoveredValue1351;
                        joinrecoveredValue1338: {
                  if (recoveredValue1290 <= 0) {
                           recoveredValue1351 = (float)(recoveredValue1291);
                           break joinrecoveredValue1338;
                        } else {
                           int recoveredValue1343;
                           joinrecoveredValue1340: {
                     if (recoveredValue1286 == 0) {
                              recoveredValue1343 = (int)(-1);
                              break joinrecoveredValue1340;
                           } else {
                              recoveredValue1343 = (int)(1);
                              break joinrecoveredValue1340;
                           }
                           }
                           float recoveredValue1344 = (float)(recoveredValue1343);
                           float recoveredValue1345 = ((com.spire.presentation.Shape)(recoveredValue1313)).getWidth();
                           float recoveredValue1346 = (recoveredValue1344 * recoveredValue1345);
                           float recoveredValue1347 = (recoveredValue1346 * 0.10000000149011612F);
                           float recoveredValue1348 = (recoveredValue1291 + recoveredValue1347);
                           float recoveredValue1349 = recoveredValue1348;
                           recoveredValue1351 = (float)(recoveredValue1349);
                           break joinrecoveredValue1338;
                        }
                        }
                        java.lang.StringBuilder recoveredValue1353 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue1354 = "H[\u0007~.e\u0007~R)";
                        java.lang.String recoveredValue1355 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue1354));
                        java.lang.StringBuilder recoveredValue1356 = ((java.lang.StringBuilder)(recoveredValue1353)).insert((int)(0), (java.lang.String)(recoveredValue1355));
                        java.lang.StringBuilder recoveredValue1357 = ((java.lang.StringBuilder)(recoveredValue1356)).append((int)(recoveredValue1290));
                        java.lang.String recoveredValue1358 = ((java.lang.StringBuilder)(recoveredValue1357)).toString();
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue1358));
                        double recoveredValue1359 = (double)(recoveredValue1292);
                        ((com.spire.presentation.Shape)(recoveredValue1313)).setTop((double)(recoveredValue1359));
                        float recoveredValue1371;
                        joinrecoveredValue1360: {
                  if (recoveredValue1286 == 0) {
                           float recoveredValue1361 = ((com.spire.presentation.Shape)(recoveredValue1313)).getWidth();
                           float recoveredValue1362 = (recoveredValue1351 - recoveredValue1361);
                           float recoveredValue1363 = recoveredValue1362;
                           double recoveredValue1364 = (double)(recoveredValue1363);
                           ((com.spire.presentation.Shape)(recoveredValue1313)).setLeft((double)(recoveredValue1364));
                           recoveredValue1371 = (float)(recoveredValue1363);
                           break joinrecoveredValue1360;
                        } else {
                           double recoveredValue1366 = (double)(recoveredValue1351);
                           ((com.spire.presentation.Shape)(recoveredValue1313)).setLeft((double)(recoveredValue1366));
                           float recoveredValue1367 = ((com.spire.presentation.Shape)(recoveredValue1313)).getWidth();
                           float recoveredValue1368 = (recoveredValue1351 + recoveredValue1367);
                           float recoveredValue1369 = recoveredValue1368;
                           recoveredValue1371 = (float)(recoveredValue1369);
                           break joinrecoveredValue1360;
                        }
                        }
                        int recoveredValue1372 = recoveredValue1290 + (1);
                        recoveredValue1410 = (int)(recoveredValue1289);
               recoveredValue1411 = (int)(recoveredValue1372);
               recoveredValue1412 = (float)(recoveredValue1371);
               recoveredValue1413 = (float)(recoveredValue1292);
                        break joinrecoveredValue1337;
                     } else {
                        float recoveredValue1387;
                        joinrecoveredValue1374: {
                  if (recoveredValue1289 <= 0) {
                           recoveredValue1387 = (float)(recoveredValue1292);
                           break joinrecoveredValue1374;
                        } else {
                           int recoveredValue1379;
                           joinrecoveredValue1376: {
                     if (recoveredValue1287 == 0) {
                              recoveredValue1379 = (int)(-1);
                              break joinrecoveredValue1376;
                           } else {
                              recoveredValue1379 = (int)(1);
                              break joinrecoveredValue1376;
                           }
                           }
                           float recoveredValue1380 = (float)(recoveredValue1379);
                           float recoveredValue1381 = ((com.spire.presentation.Shape)(recoveredValue1313)).getHeight();
                           float recoveredValue1382 = (recoveredValue1380 * recoveredValue1381);
                           float recoveredValue1383 = (recoveredValue1382 * 0.10000000149011612F);
                           float recoveredValue1384 = (recoveredValue1292 + recoveredValue1383);
                           float recoveredValue1385 = recoveredValue1384;
                           recoveredValue1387 = (float)(recoveredValue1385);
                           break joinrecoveredValue1374;
                        }
                        }
                        java.lang.StringBuilder recoveredValue1389 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue1390 = "~&1\t+\b0#2\n)Ed";
                        java.lang.String recoveredValue1391 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue1390));
                        java.lang.StringBuilder recoveredValue1392 = ((java.lang.StringBuilder)(recoveredValue1389)).insert((int)(0), (java.lang.String)(recoveredValue1391));
                        java.lang.StringBuilder recoveredValue1393 = ((java.lang.StringBuilder)(recoveredValue1392)).append((int)(recoveredValue1289));
                        java.lang.String recoveredValue1394 = ((java.lang.StringBuilder)(recoveredValue1393)).toString();
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue1394));
                        double recoveredValue1395 = (double)(recoveredValue1291);
                        ((com.spire.presentation.Shape)(recoveredValue1313)).setLeft((double)(recoveredValue1395));
                        float recoveredValue1407;
                        joinrecoveredValue1396: {
                  if (recoveredValue1287 == 0) {
                           float recoveredValue1397 = ((com.spire.presentation.Shape)(recoveredValue1313)).getHeight();
                           float recoveredValue1398 = (recoveredValue1387 - recoveredValue1397);
                           float recoveredValue1399 = recoveredValue1398;
                           double recoveredValue1400 = (double)(recoveredValue1399);
                           ((com.spire.presentation.Shape)(recoveredValue1313)).setTop((double)(recoveredValue1400));
                           recoveredValue1407 = (float)(recoveredValue1399);
                           break joinrecoveredValue1396;
                        } else {
                           double recoveredValue1402 = (double)(recoveredValue1387);
                           ((com.spire.presentation.Shape)(recoveredValue1313)).setTop((double)(recoveredValue1402));
                           float recoveredValue1403 = ((com.spire.presentation.Shape)(recoveredValue1313)).getHeight();
                           float recoveredValue1404 = (recoveredValue1387 + recoveredValue1403);
                           float recoveredValue1405 = recoveredValue1404;
                           recoveredValue1407 = (float)(recoveredValue1405);
                           break joinrecoveredValue1396;
                        }
                        }
                        int recoveredValue1408 = recoveredValue1289 + (1);
                        recoveredValue1410 = (int)(recoveredValue1408);
               recoveredValue1411 = (int)(recoveredValue1290);
               recoveredValue1412 = (float)(recoveredValue1291);
               recoveredValue1413 = (float)(recoveredValue1407);
                        break joinrecoveredValue1337;
                     }
                     }
                     com.spire.presentation.packages.sprgeja recoveredValue1414 = recoveredValue1293;
                     com.spire.presentation.packages.sprgeja recoveredValue1420 = new com.spire.presentation.packages.sprgeja((float)((((com.spire.presentation.Shape)(recoveredValue1313)).getLeft())), (float)((((com.spire.presentation.Shape)(recoveredValue1313)).getTop())), (float)((((com.spire.presentation.Shape)(recoveredValue1313)).getWidth())), (float)((((com.spire.presentation.Shape)(recoveredValue1313)).getHeight())));
                     com.spire.presentation.packages.sprgeja recoveredValue1421 = recoveredValue1420;
                     int recoveredValue1587;
                     joinrecoveredValue1422: {
               if (recoveredValue1288 == null) {
                        recoveredValue1587 = (int)(recoveredValue1294);
                        break joinrecoveredValue1422;
                     } else {
                        float recoveredValue1424 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u2546__uFEFF__u2014_();
                        float recoveredValue1425 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u2546__uFEFF__u2014_();
                        float recoveredValue1426 = (recoveredValue1424 - recoveredValue1425);
                        float recoveredValue1427 = recoveredValue1426;
                        float recoveredValue1428 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u3181_();
                        float recoveredValue1429 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u3181_();
                        float recoveredValue1430 = (recoveredValue1428 - recoveredValue1429);
                        float recoveredValue1431 = recoveredValue1430;
                        if (recoveredValue1294 == 0) {
                           int recoveredValue1432 = (recoveredValue1427 > 0.0F ? 1 : recoveredValue1427 == 0.0F ? 0 : -1);
                           joinrecoveredValue1433: {
                     if (recoveredValue1432 == 0) {
                              
                              break joinrecoveredValue1433;
                           } else {
                              float recoveredValue1435 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u2525__uFEFF__u2014_();
                              float recoveredValue1436 = (recoveredValue1435 * 0.5F);
                              ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setHeight((float)(recoveredValue1436));
                              float recoveredValue1437 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u3181_();
                              float recoveredValue1438 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u2525__uFEFF__u2014_();
                              float recoveredValue1439 = (recoveredValue1438 * 0.25F);
                              float recoveredValue1440 = (recoveredValue1437 + recoveredValue1439);
                              double recoveredValue1441 = (double)(recoveredValue1440);
                              ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setTop((double)(recoveredValue1441));
                              int recoveredValue1442 = (recoveredValue1427 > 0.0F ? 1 : recoveredValue1427 == 0.0F ? 0 : -1);
                              if (recoveredValue1442 <= 0) {
                                 float recoveredValue1443 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue1444 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u222B__u00AC_();
                                 float recoveredValue1445 = (recoveredValue1443 + recoveredValue1444);
                                 double recoveredValue1446 = (double)(recoveredValue1445);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setLeft((double)(recoveredValue1446));
                                 float recoveredValue1447 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue1448 = ((com.spire.presentation.ShapeNode)(recoveredValue1288)).getLeft();
                                 float recoveredValue1449 = (recoveredValue1447 - recoveredValue1448);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setWidth((float)(recoveredValue1449));
                                 
                                 break joinrecoveredValue1433;
                              } else {
                                 float recoveredValue1451 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue1452 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u222B__u00AC_();
                                 float recoveredValue1453 = (recoveredValue1451 + recoveredValue1452);
                                 double recoveredValue1454 = (double)(recoveredValue1453);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setLeft((double)(recoveredValue1454));
                                 float recoveredValue1455 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue1456 = ((com.spire.presentation.ShapeNode)(recoveredValue1288)).getLeft();
                                 float recoveredValue1457 = (recoveredValue1455 - recoveredValue1456);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setWidth((float)(recoveredValue1457));
                                 
                                 break joinrecoveredValue1433;
                              }
                           }
                           }
                           int recoveredValue1459 = (recoveredValue1431 > 0.0F ? 1 : recoveredValue1431 == 0.0F ? 0 : -1);
                           if (recoveredValue1459 == 0) {
                              recoveredValue1587 = (int)(recoveredValue1294);
                              break joinrecoveredValue1422;
                           } else {
                              float recoveredValue1461 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u222B__u00AC_();
                              float recoveredValue1462 = (recoveredValue1461 * 0.5F);
                              ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setWidth((float)(recoveredValue1462));
                              float recoveredValue1463 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u2546__uFEFF__u2014_();
                              float recoveredValue1464 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u222B__u00AC_();
                              float recoveredValue1465 = (recoveredValue1464 * 0.25F);
                              float recoveredValue1466 = (recoveredValue1463 + recoveredValue1465);
                              double recoveredValue1467 = (double)(recoveredValue1466);
                              ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setLeft((double)(recoveredValue1467));
                              int recoveredValue1468 = (recoveredValue1431 > 0.0F ? 1 : recoveredValue1431 == 0.0F ? 0 : -1);
                              if (recoveredValue1468 <= 0) {
                                 float recoveredValue1469 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u3181_();
                                 float recoveredValue1470 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u2525__uFEFF__u2014_();
                                 float recoveredValue1471 = (recoveredValue1469 + recoveredValue1470);
                                 double recoveredValue1472 = (double)(recoveredValue1471);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setTop((double)(recoveredValue1472));
                                 float recoveredValue1473 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u3181_();
                                 float recoveredValue1474 = ((com.spire.presentation.ShapeNode)(recoveredValue1288)).getTop();
                                 float recoveredValue1475 = (recoveredValue1473 - recoveredValue1474);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setHeight((float)(recoveredValue1475));
                                 recoveredValue1587 = (int)(recoveredValue1294);
                                 break joinrecoveredValue1422;
                              } else {
                                 float recoveredValue1477 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u3181_();
                                 float recoveredValue1478 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u2525__uFEFF__u2014_();
                                 float recoveredValue1479 = (recoveredValue1477 + recoveredValue1478);
                                 double recoveredValue1480 = (double)(recoveredValue1479);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setTop((double)(recoveredValue1480));
                                 float recoveredValue1481 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u3181_();
                                 float recoveredValue1482 = ((com.spire.presentation.ShapeNode)(recoveredValue1288)).getTop();
                                 float recoveredValue1483 = (recoveredValue1481 - recoveredValue1482);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setHeight((float)(recoveredValue1483));
                                 recoveredValue1587 = (int)(recoveredValue1294);
                                 break joinrecoveredValue1422;
                              }
                           }
                        } else {
                           int recoveredValue1485 = 0;
                           java.lang.String recoveredValue1486 = "col";
                           java.lang.String recoveredValue1487 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u203C_;
                           boolean recoveredValue1488 = ((java.lang.String)(recoveredValue1486)).equals((java.lang.Object)(recoveredValue1487));
                           if ((recoveredValue1488 ? 1 : 0) == 0) {
                              int recoveredValue1489 = (recoveredValue1431 > 0.0F ? 1 : recoveredValue1431 == 0.0F ? 0 : -1);
                              joinrecoveredValue1490: {
                        if (recoveredValue1489 <= 0) {
                                 float recoveredValue1491 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u3181_();
                                 float recoveredValue1492 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u2525__uFEFF__u2014_();
                                 float recoveredValue1493 = (recoveredValue1491 + recoveredValue1492);
                                 double recoveredValue1494 = (double)(recoveredValue1493);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setTop((double)(recoveredValue1494));
                                 float recoveredValue1495 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u3181_();
                                 float recoveredValue1496 = ((com.spire.presentation.ShapeNode)(recoveredValue1288)).getTop();
                                 float recoveredValue1497 = (recoveredValue1495 - recoveredValue1496);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setHeight((float)(recoveredValue1497));
                                 
                                 break joinrecoveredValue1490;
                              } else {
                                 float recoveredValue1499 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u3181_();
                                 float recoveredValue1500 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u2525__uFEFF__u2014_();
                                 float recoveredValue1501 = (recoveredValue1499 + recoveredValue1500);
                                 double recoveredValue1502 = (double)(recoveredValue1501);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setTop((double)(recoveredValue1502));
                                 float recoveredValue1503 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u3181_();
                                 float recoveredValue1504 = ((com.spire.presentation.ShapeNode)(recoveredValue1288)).getTop();
                                 float recoveredValue1505 = (recoveredValue1503 - recoveredValue1504);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setHeight((float)(recoveredValue1505));
                                 
                                 break joinrecoveredValue1490;
                              }
                              }
                              java.lang.String recoveredValue1507 = "revDir";
                              java.lang.String recoveredValue1508 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u2021_;
                              boolean recoveredValue1509 = ((java.lang.String)(recoveredValue1507)).equals((java.lang.Object)(recoveredValue1508));
                              if ((recoveredValue1509 ? 1 : 0) == 0) {
                                 int recoveredValue1510 = (recoveredValue1427 > 0.0F ? 1 : recoveredValue1427 == 0.0F ? 0 : -1);
                                 if (recoveredValue1510 <= 0) {
                                    float recoveredValue1511 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u2546__uFEFF__u2014_();
                                    float recoveredValue1512 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u222B__u00AC_();
                                    float recoveredValue1513 = (recoveredValue1512 * 0.25F);
                                    float recoveredValue1514 = (recoveredValue1511 + recoveredValue1513);
                                    double recoveredValue1515 = (double)(recoveredValue1514);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setLeft((double)(recoveredValue1515));
                                    float recoveredValue1516 = -(recoveredValue1427);
                                    float recoveredValue1517 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u222B__u00AC_();
                                    float recoveredValue1518 = (recoveredValue1517 * 0.5F);
                                    float recoveredValue1519 = (recoveredValue1516 + recoveredValue1518);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setWidth((float)(recoveredValue1519));
                                    recoveredValue1587 = (int)(recoveredValue1485);
                                    break joinrecoveredValue1422;
                                 } else {
                                    float recoveredValue1521 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u2546__uFEFF__u2014_();
                                    float recoveredValue1522 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u222B__u00AC_();
                                    float recoveredValue1523 = (recoveredValue1522 * 0.25F);
                                    float recoveredValue1524 = (recoveredValue1521 + recoveredValue1523);
                                    double recoveredValue1525 = (double)(recoveredValue1524);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setLeft((double)(recoveredValue1525));
                                    float recoveredValue1526 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u222B__u00AC_();
                                    float recoveredValue1527 = (recoveredValue1526 * 0.5F);
                                    float recoveredValue1528 = (recoveredValue1427 + recoveredValue1527);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setWidth((float)(recoveredValue1528));
                                    recoveredValue1587 = (int)(recoveredValue1485);
                                    break joinrecoveredValue1422;
                                 }
                              } else {
                                 float recoveredValue1530 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u222B__u00AC_();
                                 float recoveredValue1531 = (recoveredValue1530 * 0.5F);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setWidth((float)(recoveredValue1531));
                                 float recoveredValue1532 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue1533 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u222B__u00AC_();
                                 float recoveredValue1534 = (recoveredValue1533 * 0.25F);
                                 float recoveredValue1535 = (recoveredValue1532 + recoveredValue1534);
                                 double recoveredValue1536 = (double)(recoveredValue1535);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setLeft((double)(recoveredValue1536));
                                 recoveredValue1587 = (int)(recoveredValue1485);
                                 break joinrecoveredValue1422;
                              }
                           } else {
                              int recoveredValue1538 = (recoveredValue1427 > 0.0F ? 1 : recoveredValue1427 == 0.0F ? 0 : -1);
                              joinrecoveredValue1539: {
                        if (recoveredValue1538 <= 0) {
                                 float recoveredValue1540 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue1541 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u222B__u00AC_();
                                 float recoveredValue1542 = (recoveredValue1540 + recoveredValue1541);
                                 double recoveredValue1543 = (double)(recoveredValue1542);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setLeft((double)(recoveredValue1543));
                                 float recoveredValue1544 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue1545 = ((com.spire.presentation.ShapeNode)(recoveredValue1288)).getLeft();
                                 float recoveredValue1546 = (recoveredValue1544 - recoveredValue1545);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setWidth((float)(recoveredValue1546));
                                 
                                 break joinrecoveredValue1539;
                              } else {
                                 float recoveredValue1548 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue1549 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u222B__u00AC_();
                                 float recoveredValue1550 = (recoveredValue1548 + recoveredValue1549);
                                 double recoveredValue1551 = (double)(recoveredValue1550);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setLeft((double)(recoveredValue1551));
                                 float recoveredValue1552 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue1553 = ((com.spire.presentation.ShapeNode)(recoveredValue1288)).getLeft();
                                 float recoveredValue1554 = (recoveredValue1552 - recoveredValue1553);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setWidth((float)(recoveredValue1554));
                                 
                                 break joinrecoveredValue1539;
                              }
                              }
                              java.lang.String recoveredValue1556 = "revDir";
                              java.lang.String recoveredValue1557 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u2021_;
                              boolean recoveredValue1558 = ((java.lang.String)(recoveredValue1556)).equals((java.lang.Object)(recoveredValue1557));
                              if ((recoveredValue1558 ? 1 : 0) == 0) {
                                 int recoveredValue1559 = (recoveredValue1431 > 0.0F ? 1 : recoveredValue1431 == 0.0F ? 0 : -1);
                                 if (recoveredValue1559 <= 0) {
                                    float recoveredValue1560 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u3181_();
                                    float recoveredValue1561 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u2525__uFEFF__u2014_();
                                    float recoveredValue1562 = (recoveredValue1561 * 0.25F);
                                    float recoveredValue1563 = (recoveredValue1560 + recoveredValue1562);
                                    double recoveredValue1564 = (double)(recoveredValue1563);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setTop((double)(recoveredValue1564));
                                    float recoveredValue1565 = -(recoveredValue1431);
                                    float recoveredValue1566 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1421)).spr_u2525__uFEFF__u2014_();
                                    float recoveredValue1567 = (recoveredValue1566 * 0.5F);
                                    float recoveredValue1568 = (recoveredValue1565 + recoveredValue1567);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setHeight((float)(recoveredValue1568));
                                    recoveredValue1587 = (int)(recoveredValue1485);
                                    break joinrecoveredValue1422;
                                 } else {
                                    float recoveredValue1570 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u3181_();
                                    float recoveredValue1571 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u2525__uFEFF__u2014_();
                                    float recoveredValue1572 = (recoveredValue1571 * 0.25F);
                                    float recoveredValue1573 = (recoveredValue1570 + recoveredValue1572);
                                    double recoveredValue1574 = (double)(recoveredValue1573);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setTop((double)(recoveredValue1574));
                                    float recoveredValue1575 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u2525__uFEFF__u2014_();
                                    float recoveredValue1576 = (recoveredValue1575 * 0.5F);
                                    float recoveredValue1577 = (recoveredValue1431 + recoveredValue1576);
                                    ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setHeight((float)(recoveredValue1577));
                                    recoveredValue1587 = (int)(recoveredValue1485);
                                    break joinrecoveredValue1422;
                                 }
                              } else {
                                 float recoveredValue1579 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u2525__uFEFF__u2014_();
                                 float recoveredValue1580 = (recoveredValue1579 * 0.5F);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setHeight((float)(recoveredValue1580));
                                 float recoveredValue1581 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u3181_();
                                 float recoveredValue1582 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1414)).spr_u2525__uFEFF__u2014_();
                                 float recoveredValue1583 = (recoveredValue1582 * 0.25F);
                                 float recoveredValue1584 = (recoveredValue1581 + recoveredValue1583);
                                 double recoveredValue1585 = (double)(recoveredValue1584);
                                 ((com.spire.presentation.ShapeNode)(recoveredValue1288)).setTop((double)(recoveredValue1585));
                                 recoveredValue1587 = (int)(recoveredValue1485);
                                 break joinrecoveredValue1422;
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue1626;
                     int recoveredValue1627;
                     float recoveredValue1628;
                     float recoveredValue1629;
                     int recoveredValue1630;
                     joinrecoveredValue1588: {
               if (recoveredValue1410 < recoveredValue1216) {
                        recoveredValue1626 = (int)(recoveredValue1287);
               recoveredValue1627 = (int)(recoveredValue1410);
               recoveredValue1628 = (float)(recoveredValue1412);
               recoveredValue1629 = (float)(recoveredValue1413);
               recoveredValue1630 = (int)(recoveredValue1587);
                        break joinrecoveredValue1588;
                     } else {
                        int recoveredValue1590 = 0;
                        int recoveredValue1591 = 1;
                        float recoveredValue1598;
                        joinrecoveredValue1592: {
                  if (recoveredValue1286 == 0) {
                           recoveredValue1598 = (float)(recoveredValue1412);
                           break joinrecoveredValue1592;
                        } else {
                           float recoveredValue1594 = ((com.spire.presentation.Shape)(recoveredValue1313)).getWidth();
                           float recoveredValue1595 = (recoveredValue1412 + recoveredValue1594);
                           float recoveredValue1596 = recoveredValue1595;
                           recoveredValue1598 = (float)(recoveredValue1596);
                           break joinrecoveredValue1592;
                        }
                        }
                        int recoveredValue1602;
                        joinrecoveredValue1599: {
                  if (recoveredValue1286 == 0) {
                           recoveredValue1602 = (int)(-1);
                           break joinrecoveredValue1599;
                        } else {
                           recoveredValue1602 = (int)(1);
                           break joinrecoveredValue1599;
                        }
                        }
                        int recoveredValue1603 = (recoveredValue1602 * 48);
                        float recoveredValue1604 = (float)(recoveredValue1603);
                        float recoveredValue1605 = (recoveredValue1598 + recoveredValue1604);
                        float recoveredValue1606 = recoveredValue1605;
                        java.lang.String recoveredValue1607 = "revDir";
                        java.lang.String recoveredValue1608 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u2021_;
                        boolean recoveredValue1609 = ((java.lang.String)(recoveredValue1607)).equals((java.lang.Object)(recoveredValue1608));
                        int recoveredValue1619;
                        float recoveredValue1620;
                        joinrecoveredValue1610: {
                  if ((recoveredValue1609 ? 1 : 0) == 0) {
                           float recoveredValue1611 = recoveredValue1271;
                           recoveredValue1619 = (int)(recoveredValue1287);
                  recoveredValue1620 = (float)(recoveredValue1611);
                           break joinrecoveredValue1610;
                        } else {
                           int recoveredValue1616;
                           joinrecoveredValue1613: {
                     if (recoveredValue1287 != 0) {
                              recoveredValue1616 = (int)(0);
                              break joinrecoveredValue1613;
                           } else {
                              recoveredValue1616 = (int)(1);
                              break joinrecoveredValue1613;
                           }
                           }
                           int recoveredValue1617 = recoveredValue1616;
                           recoveredValue1619 = (int)(recoveredValue1617);
                  recoveredValue1620 = (float)(recoveredValue1413);
                           break joinrecoveredValue1610;
                        }
                        }
                        if (recoveredValue1286 != 0) {
                           recoveredValue1626 = (int)(recoveredValue1619);
               recoveredValue1627 = (int)(recoveredValue1590);
               recoveredValue1628 = (float)(recoveredValue1606);
               recoveredValue1629 = (float)(recoveredValue1620);
               recoveredValue1630 = (int)(recoveredValue1591);
                           break joinrecoveredValue1588;
                        } else {
                           float recoveredValue1622 = ((com.spire.presentation.Shape)(recoveredValue1313)).getWidth();
                           float recoveredValue1623 = (recoveredValue1606 - recoveredValue1622);
                           float recoveredValue1624 = recoveredValue1623;
                           recoveredValue1626 = (int)(recoveredValue1619);
               recoveredValue1627 = (int)(recoveredValue1590);
               recoveredValue1628 = (float)(recoveredValue1624);
               recoveredValue1629 = (float)(recoveredValue1620);
               recoveredValue1630 = (int)(recoveredValue1591);
                           break joinrecoveredValue1588;
                        }
                     }
                     }
                     if (recoveredValue1411 < recoveredValue1217) {
                        recoveredValue1668 = (int)(recoveredValue1286);
            recoveredValue1669 = (int)(recoveredValue1626);
            recoveredValue1670 = (com.spire.presentation.ShapeNode)(recoveredValue1288);
            recoveredValue1671 = (int)(recoveredValue1627);
            recoveredValue1672 = (int)(recoveredValue1411);
            recoveredValue1673 = (float)(recoveredValue1628);
            recoveredValue1674 = (float)(recoveredValue1629);
            recoveredValue1675 = (com.spire.presentation.packages.sprgeja)(recoveredValue1421);
            recoveredValue1676 = (com.spire.presentation.packages.sprgeja)(recoveredValue1414);
            recoveredValue1677 = (int)(recoveredValue1630);
                        break joinrecoveredValue1330;
                     } else {
                        int recoveredValue1632 = 0;
                        int recoveredValue1633 = 1;
                        float recoveredValue1640;
                        joinrecoveredValue1634: {
                  if (recoveredValue1626 == 0) {
                           recoveredValue1640 = (float)(recoveredValue1629);
                           break joinrecoveredValue1634;
                        } else {
                           float recoveredValue1636 = ((com.spire.presentation.Shape)(recoveredValue1313)).getHeight();
                           float recoveredValue1637 = (recoveredValue1629 + recoveredValue1636);
                           float recoveredValue1638 = recoveredValue1637;
                           recoveredValue1640 = (float)(recoveredValue1638);
                           break joinrecoveredValue1634;
                        }
                        }
                        int recoveredValue1644;
                        joinrecoveredValue1641: {
                  if (recoveredValue1626 == 0) {
                           recoveredValue1644 = (int)(-1);
                           break joinrecoveredValue1641;
                        } else {
                           recoveredValue1644 = (int)(1);
                           break joinrecoveredValue1641;
                        }
                        }
                        int recoveredValue1645 = (recoveredValue1644 * 48);
                        float recoveredValue1646 = (float)(recoveredValue1645);
                        float recoveredValue1647 = (recoveredValue1640 + recoveredValue1646);
                        float recoveredValue1648 = recoveredValue1647;
                        java.lang.String recoveredValue1649 = "revDir";
                        java.lang.String recoveredValue1650 = ((com.spire.presentation.packages.sprsrr)(recoveredValue31)).spr_u2021_;
                        boolean recoveredValue1651 = ((java.lang.String)(recoveredValue1649)).equals((java.lang.Object)(recoveredValue1650));
                        int recoveredValue1661;
                        float recoveredValue1662;
                        joinrecoveredValue1652: {
                  if ((recoveredValue1651 ? 1 : 0) == 0) {
                           float recoveredValue1653 = recoveredValue1270;
                           recoveredValue1661 = (int)(recoveredValue1286);
                  recoveredValue1662 = (float)(recoveredValue1653);
                           break joinrecoveredValue1652;
                        } else {
                           int recoveredValue1658;
                           joinrecoveredValue1655: {
                     if (recoveredValue1286 != 0) {
                              recoveredValue1658 = (int)(0);
                              break joinrecoveredValue1655;
                           } else {
                              recoveredValue1658 = (int)(1);
                              break joinrecoveredValue1655;
                           }
                           }
                           int recoveredValue1659 = recoveredValue1658;
                           recoveredValue1661 = (int)(recoveredValue1659);
                  recoveredValue1662 = (float)(recoveredValue1628);
                           break joinrecoveredValue1652;
                        }
                        }
                        if (recoveredValue1626 != 0) {
                           recoveredValue1668 = (int)(recoveredValue1661);
            recoveredValue1669 = (int)(recoveredValue1626);
            recoveredValue1670 = (com.spire.presentation.ShapeNode)(recoveredValue1288);
            recoveredValue1671 = (int)(recoveredValue1627);
            recoveredValue1672 = (int)(recoveredValue1632);
            recoveredValue1673 = (float)(recoveredValue1662);
            recoveredValue1674 = (float)(recoveredValue1648);
            recoveredValue1675 = (com.spire.presentation.packages.sprgeja)(recoveredValue1421);
            recoveredValue1676 = (com.spire.presentation.packages.sprgeja)(recoveredValue1414);
            recoveredValue1677 = (int)(recoveredValue1633);
                           break joinrecoveredValue1330;
                        } else {
                           float recoveredValue1664 = ((com.spire.presentation.Shape)(recoveredValue1313)).getHeight();
                           float recoveredValue1665 = (recoveredValue1648 - recoveredValue1664);
                           float recoveredValue1666 = recoveredValue1665;
                           recoveredValue1668 = (int)(recoveredValue1661);
            recoveredValue1669 = (int)(recoveredValue1626);
            recoveredValue1670 = (com.spire.presentation.ShapeNode)(recoveredValue1288);
            recoveredValue1671 = (int)(recoveredValue1627);
            recoveredValue1672 = (int)(recoveredValue1632);
            recoveredValue1673 = (float)(recoveredValue1662);
            recoveredValue1674 = (float)(recoveredValue1666);
            recoveredValue1675 = (com.spire.presentation.packages.sprgeja)(recoveredValue1421);
            recoveredValue1676 = (com.spire.presentation.packages.sprgeja)(recoveredValue1414);
            recoveredValue1677 = (int)(recoveredValue1633);
                           break joinrecoveredValue1330;
                        }
                     }
                  }
                  }
                  int recoveredValue1678 = recoveredValue1295 + (1);
                  int recoveredValue1679 = (int)(recoveredValue1668);
                  int recoveredValue1680 = (int)(recoveredValue1669);
                  com.spire.presentation.ShapeNode recoveredValue1681 = (com.spire.presentation.ShapeNode)(recoveredValue1670);
                  int recoveredValue1682 = (int)(recoveredValue1671);
                  int recoveredValue1683 = (int)(recoveredValue1672);
                  float recoveredValue1684 = (float)(recoveredValue1673);
                  float recoveredValue1685 = (float)(recoveredValue1674);
                  com.spire.presentation.packages.sprgeja recoveredValue1686 = (com.spire.presentation.packages.sprgeja)(recoveredValue1675);
                  int recoveredValue1687 = (int)(recoveredValue1677);
                  int recoveredValue1688 = (int)(recoveredValue1678);
                  int recoveredValue1689 = (int)(recoveredValue1678);
                  recoveredValue1286 = recoveredValue1679;
                  recoveredValue1287 = recoveredValue1680;
                  recoveredValue1288 = recoveredValue1681;
                  recoveredValue1289 = recoveredValue1682;
                  recoveredValue1290 = recoveredValue1683;
                  recoveredValue1291 = recoveredValue1684;
                  recoveredValue1292 = recoveredValue1685;
                  recoveredValue1293 = recoveredValue1686;
                  recoveredValue1294 = recoveredValue1687;
                  recoveredValue1295 = recoveredValue1688;
                  recoveredValue1296 = recoveredValue1689;
                  continue looprecoveredValue1297;
               }
            }
            }
            this.spr_u2512__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
            int recoveredValue1700 = 0;
            int recoveredValue1701 = (int)(recoveredValue1700);
            int recoveredValue1702 = (int)(0);
            looprecoveredValue1703: while (true) {
               int recoveredValue1704 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).size();
               if (recoveredValue1702 >= recoveredValue1704) {
                  int recoveredValue1705 = 0;
                  int recoveredValue1706 = (int)(recoveredValue1705);
                  int recoveredValue1707 = (int)(0);
                  looprecoveredValue1708: while (true) {
                     int recoveredValue1709 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).size();
                     if (recoveredValue1707 >= recoveredValue1709) {
                        return;
                     } else {
                        java.lang.StringBuilder recoveredValue1711 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue1712 = "\"l~66\u0004.\u0000~51\u00167\u00117\n0E\u0005";
                        java.lang.String recoveredValue1713 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue1712));
                        java.lang.StringBuilder recoveredValue1714 = ((java.lang.StringBuilder)(recoveredValue1711)).insert((int)(0), (java.lang.String)(recoveredValue1713));
                        java.lang.StringBuilder recoveredValue1715 = ((java.lang.StringBuilder)(recoveredValue1714)).append((int)(recoveredValue1706));
                        java.lang.String recoveredValue1716 = ((java.lang.StringBuilder)(recoveredValue1715)).toString();
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue1716));
                        java.lang.Object recoveredValue1717 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).get((int)(recoveredValue1706));
                        com.spire.presentation.packages.sprair recoveredValue1718 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue1717));
                        com.spire.presentation.Shape recoveredValue1719 = ((com.spire.presentation.packages.sprekr)(this)).spr_u2504__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue1718));
                        com.spire.presentation.Shape recoveredValue1720 = recoveredValue1719;
                        java.lang.StringBuilder recoveredValue1722 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue1723 = "TR)";
                        java.lang.String recoveredValue1724 = com.spire.presentation.packages.sprzro.spr_u2156__u201C_((java.lang.String)(recoveredValue1723));
                        java.lang.StringBuilder recoveredValue1725 = ((java.lang.StringBuilder)(recoveredValue1722)).insert((int)(0), (java.lang.String)(recoveredValue1724));
                        float recoveredValue1726 = ((com.spire.presentation.Shape)(recoveredValue1720)).getLeft();
                        java.lang.StringBuilder recoveredValue1727 = ((java.lang.StringBuilder)(recoveredValue1725)).append((float)(recoveredValue1726));
                        java.lang.String recoveredValue1728 = "~J~";
                        java.lang.String recoveredValue1729 = com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(recoveredValue1728));
                        java.lang.StringBuilder recoveredValue1730 = ((java.lang.StringBuilder)(recoveredValue1727)).append((java.lang.String)(recoveredValue1729));
                        float recoveredValue1731 = ((com.spire.presentation.Shape)(recoveredValue1720)).getTop();
                        int recoveredValue1732 = recoveredValue1706 + (1);
                        java.lang.StringBuilder recoveredValue1733 = ((java.lang.StringBuilder)(recoveredValue1730)).append((float)(recoveredValue1731));
                        java.lang.String recoveredValue1734 = ((java.lang.StringBuilder)(recoveredValue1733)).toString();
                        com.spire.presentation.packages.sprgpja.spr_u251D__u250B_((java.lang.String)(recoveredValue1734));
                        int recoveredValue1735 = (int)(recoveredValue1732);
                        int recoveredValue1736 = (int)(recoveredValue1732);
                        recoveredValue1706 = recoveredValue1735;
                        recoveredValue1707 = recoveredValue1736;
                        continue looprecoveredValue1708;
                     }
                  }
               } else {
                  java.lang.Object recoveredValue1737 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).get((int)(recoveredValue1701));
                  com.spire.presentation.packages.sprair recoveredValue1738 = (com.spire.presentation.packages.sprair)((java.lang.Object)(recoveredValue1737));
                  com.spire.presentation.packages.sprair recoveredValue1739 = recoveredValue1738;
                  ((com.spire.presentation.packages.sprair)(recoveredValue1739)).spr_u00B6_ = arg1;
                  int recoveredValue1740 = recoveredValue1701 + (1);
                  ((com.spire.presentation.packages.sprekr)(this)).spr_u2528__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(recoveredValue1739), (boolean)(((0 & 1) != 0)));
                  int recoveredValue1741 = (int)(recoveredValue1740);
                  int recoveredValue1742 = (int)(recoveredValue1740);
                  recoveredValue1701 = recoveredValue1741;
                  recoveredValue1702 = recoveredValue1742;
                  continue looprecoveredValue1703;
               }
            }
         }
         }
      }
   }

   private void spr_u21A0__u2541_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) {
      com.spire.presentation.packages.sprcir recoveredValue0 = ((com.spire.presentation.packages.sprair)(arg1)).spr_uFE3B_;
      com.spire.presentation.packages.sprcir recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprkmr recoveredValue3 = new com.spire.presentation.packages.sprkmr();
      ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_ = recoveredValue3;
      this.spr_u2509__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.packages.sprvnr recoveredValue4 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
      com.spire.presentation.packages.sprkmr recoveredValue5 = (com.spire.presentation.packages.sprkmr)((java.lang.Object)(recoveredValue4));
      com.spire.presentation.packages.sprkmr recoveredValue6 = recoveredValue5;
      java.util.Iterator recoveredValue7 = ((java.lang.Iterable)(recoveredValue1)).iterator();
      java.util.Iterator recoveredValue8 = recoveredValue7;
      loopExitrecoveredValue9: {
looprecoveredValue10: while (true) {
         boolean recoveredValue11 = ((java.util.Iterator)(recoveredValue8)).hasNext();
         if ((recoveredValue11 ? 1 : 0) == 0) {
            
            break loopExitrecoveredValue9;
         } else {
            java.lang.Object recoveredValue13 = ((java.util.Iterator)(recoveredValue8)).next();
            com.spire.presentation.packages.sprhlr recoveredValue14 = (com.spire.presentation.packages.sprhlr)((java.lang.Object)(recoveredValue13));
            com.spire.presentation.packages.sprhlr recoveredValue15 = recoveredValue14;
            com.spire.presentation.packages.sprhir recoveredValue16 = ((com.spire.presentation.packages.sprhlr)(recoveredValue14)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue17 = com.spire.presentation.packages.sprhir.spr_u2020_;
            joinrecoveredValue18: {
      if (((java.lang.Object)(recoveredValue16)) != ((java.lang.Object)(recoveredValue17))) {
               
               break joinrecoveredValue18;
            } else {
               com.spire.presentation.packages.sprusca recoveredValue20 = com.spire.presentation.packages.sprekr.spr_u2031_;
               java.lang.String recoveredValue21 = ((com.spire.presentation.packages.sprhlr)(recoveredValue15)).spr_u2031_;
               int recoveredValue22 = ((com.spire.presentation.packages.sprusca)(recoveredValue20)).spr_u2327__u2157_((java.lang.String)(recoveredValue21));
               switch ((int)(recoveredValue22)) {
                  case 0: {
                  com.spire.presentation.packages.sprkmr recoveredValue23 = (com.spire.presentation.packages.sprkmr)(recoveredValue6);
                  looprecoveredValue24: while (true) {
                     java.lang.String recoveredValue25 = "b";
                     ((com.spire.presentation.packages.sprkmr)(recoveredValue23)).spr_u2026_ = recoveredValue25;
                     
                     break joinrecoveredValue18;
                  }
                  }
                  case 1: {
                  java.lang.String recoveredValue27 = "l";
                  ((com.spire.presentation.packages.sprkmr)(recoveredValue6)).spr_u2026_ = recoveredValue27;
                  
                  break joinrecoveredValue18;
                  }
                  case 2: {
                  java.lang.String recoveredValue29 = "r";
                  ((com.spire.presentation.packages.sprkmr)(recoveredValue6)).spr_u2026_ = recoveredValue29;
                  
                  break joinrecoveredValue18;
                  }
                  case 3: {
                  java.lang.String recoveredValue31 = "t";
                  ((com.spire.presentation.packages.sprkmr)(recoveredValue6)).spr_u2026_ = recoveredValue31;
                  
                  break joinrecoveredValue18;
                  }
                  default: {
                  
                  break joinrecoveredValue18;
                  }
               }
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue34 = ((com.spire.presentation.packages.sprhlr)(recoveredValue15)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue35 = com.spire.presentation.packages.sprhir.spr_uFEFF__u2014_;
            joinrecoveredValue36: {
      if (((java.lang.Object)(recoveredValue34)) != ((java.lang.Object)(recoveredValue35))) {
               
               break joinrecoveredValue36;
            } else {
               com.spire.presentation.packages.sprusca recoveredValue38 = com.spire.presentation.packages.sprekr.spr_u2031_;
               java.lang.String recoveredValue39 = ((com.spire.presentation.packages.sprhlr)(recoveredValue15)).spr_u2031_;
               int recoveredValue40 = ((com.spire.presentation.packages.sprusca)(recoveredValue38)).spr_u2327__u2157_((java.lang.String)(recoveredValue39));
               switch ((int)(recoveredValue40)) {
                  case 4: {
                  com.spire.presentation.packages.sprkmr recoveredValue41 = (com.spire.presentation.packages.sprkmr)(recoveredValue6);
                  looprecoveredValue42: while (true) {
                     java.lang.String recoveredValue43 = "l";
                     ((com.spire.presentation.packages.sprkmr)(recoveredValue41)).spr_u201D_ = recoveredValue43;
                     
                     break joinrecoveredValue36;
                  }
                  }
                  case 5: {
                  java.lang.String recoveredValue45 = "ctr";
                  ((com.spire.presentation.packages.sprkmr)(recoveredValue6)).spr_u201D_ = recoveredValue45;
                  
                  break joinrecoveredValue36;
                  }
                  case 6: {
                  java.lang.String recoveredValue47 = "r";
                  ((com.spire.presentation.packages.sprkmr)(recoveredValue6)).spr_u201D_ = recoveredValue47;
                  
                  break joinrecoveredValue36;
                  }
                  default: {
                  
                  break joinrecoveredValue36;
                  }
               }
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue50 = ((com.spire.presentation.packages.sprhlr)(recoveredValue15)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue51 = com.spire.presentation.packages.sprhir.spr_u203B_;
            joinrecoveredValue52: {
      if (((java.lang.Object)(recoveredValue50)) != ((java.lang.Object)(recoveredValue51))) {
               
               break joinrecoveredValue52;
            } else {
               com.spire.presentation.packages.sprusca recoveredValue54 = com.spire.presentation.packages.sprekr.spr_u2031_;
               java.lang.String recoveredValue55 = ((com.spire.presentation.packages.sprhlr)(recoveredValue15)).spr_u2031_;
               int recoveredValue56 = ((com.spire.presentation.packages.sprusca)(recoveredValue54)).spr_u2327__u2157_((java.lang.String)(recoveredValue55));
               switch ((int)(recoveredValue56)) {
                  case 7: {
                  com.spire.presentation.packages.sprkmr recoveredValue57 = (com.spire.presentation.packages.sprkmr)(recoveredValue6);
                  looprecoveredValue58: while (true) {
                     java.lang.String recoveredValue59 = "b";
                     ((com.spire.presentation.packages.sprkmr)(recoveredValue57)).spr_u203C_ = recoveredValue59;
                     
                     break joinrecoveredValue52;
                  }
                  }
                  case 8: {
                  java.lang.String recoveredValue61 = "mid";
                  ((com.spire.presentation.packages.sprkmr)(recoveredValue6)).spr_u203C_ = recoveredValue61;
                  
                  break joinrecoveredValue52;
                  }
                  case 9: {
                  java.lang.String recoveredValue63 = "t";
                  ((com.spire.presentation.packages.sprkmr)(recoveredValue6)).spr_u203C_ = recoveredValue63;
                  
                  break joinrecoveredValue52;
                  }
                  default: {
                  
                  break joinrecoveredValue52;
                  }
               }
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue66 = ((com.spire.presentation.packages.sprhlr)(recoveredValue15)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue67 = com.spire.presentation.packages.sprhir.spr_u2018_;
            joinrecoveredValue68: {
      if (((java.lang.Object)(recoveredValue66)) != ((java.lang.Object)(recoveredValue67))) {
               
               break joinrecoveredValue68;
            } else {
               com.spire.presentation.packages.sprusca recoveredValue70 = com.spire.presentation.packages.sprekr.spr_u2031_;
               java.lang.String recoveredValue71 = ((com.spire.presentation.packages.sprhlr)(recoveredValue15)).spr_u2031_;
               int recoveredValue72 = ((com.spire.presentation.packages.sprusca)(recoveredValue70)).spr_u2327__u2157_((java.lang.String)(recoveredValue71));
               switch ((int)(recoveredValue72)) {
                  case 4: {
                  com.spire.presentation.packages.sprkmr recoveredValue73 = (com.spire.presentation.packages.sprkmr)(recoveredValue6);
                  looprecoveredValue74: while (true) {
                     java.lang.String recoveredValue75 = "l";
                     ((com.spire.presentation.packages.sprkmr)(recoveredValue73)).spr_u2018_ = recoveredValue75;
                     
                     break joinrecoveredValue68;
                  }
                  }
                  case 5: {
                  java.lang.String recoveredValue77 = "ctr";
                  ((com.spire.presentation.packages.sprkmr)(recoveredValue6)).spr_u2018_ = recoveredValue77;
                  
                  break joinrecoveredValue68;
                  }
                  case 6: {
                  java.lang.String recoveredValue79 = "r";
                  ((com.spire.presentation.packages.sprkmr)(recoveredValue6)).spr_u2018_ = recoveredValue79;
                  
                  break joinrecoveredValue68;
                  }
                  default: {
                  
                  break joinrecoveredValue68;
                  }
               }
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue82 = ((com.spire.presentation.packages.sprhlr)(recoveredValue15)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue83 = com.spire.presentation.packages.sprhir.spr_u2247_;
            joinrecoveredValue84: {
      if (((java.lang.Object)(recoveredValue82)) != ((java.lang.Object)(recoveredValue83))) {
               
               break joinrecoveredValue84;
            } else {
               com.spire.presentation.packages.sprusca recoveredValue86 = com.spire.presentation.packages.sprekr.spr_u2031_;
               java.lang.String recoveredValue87 = ((com.spire.presentation.packages.sprhlr)(recoveredValue15)).spr_u2031_;
               int recoveredValue88 = ((com.spire.presentation.packages.sprusca)(recoveredValue86)).spr_u2327__u2157_((java.lang.String)(recoveredValue87));
               switch ((int)(recoveredValue88)) {
                  case 7: {
                  com.spire.presentation.packages.sprkmr recoveredValue89 = (com.spire.presentation.packages.sprkmr)(recoveredValue6);
                  looprecoveredValue90: while (true) {
                     java.lang.String recoveredValue91 = "b";
                     ((com.spire.presentation.packages.sprkmr)(recoveredValue89)).spr_u2031_ = recoveredValue91;
                     
                     break joinrecoveredValue84;
                  }
                  }
                  case 8: {
                  java.lang.String recoveredValue93 = "mid";
                  ((com.spire.presentation.packages.sprkmr)(recoveredValue6)).spr_u2031_ = recoveredValue93;
                  
                  break joinrecoveredValue84;
                  }
                  case 9: {
                  java.lang.String recoveredValue95 = "t";
                  ((com.spire.presentation.packages.sprkmr)(recoveredValue6)).spr_u2031_ = recoveredValue95;
                  
                  break joinrecoveredValue84;
                  }
                  default: {
                  
                  break joinrecoveredValue84;
                  }
               }
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue98 = ((com.spire.presentation.packages.sprhlr)(recoveredValue15)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue99 = com.spire.presentation.packages.sprhir.spr_u250D_;
            if (((java.lang.Object)(recoveredValue98)) != ((java.lang.Object)(recoveredValue99))) {
               continue looprecoveredValue10;
            } else {
               continue looprecoveredValue10;
            }
         }
      }
      }
      ((com.spire.presentation.packages.sprvnr)(recoveredValue6)).spr_u2026_ = ((1 & 1) != 0);
      return;
   }

   private void spr_u252C__u2540_(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprair arg1) {
      com.spire.presentation.packages.sprsrr recoveredValue1 = new com.spire.presentation.packages.sprsrr();
      ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_ = recoveredValue1;
      this.spr_u2509__u2541_((com.spire.presentation.packages.sprwgr)(arg0), (com.spire.presentation.packages.sprair)(arg1));
      com.spire.presentation.packages.sprvnr recoveredValue2 = ((com.spire.presentation.packages.sprair)(arg1)).spr_u2046_;
      com.spire.presentation.packages.sprsrr recoveredValue3 = (com.spire.presentation.packages.sprsrr)((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprsrr recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprcir recoveredValue5 = ((com.spire.presentation.packages.sprair)(arg1)).spr_uFE3B_;
      java.util.Iterator recoveredValue6 = ((java.lang.Iterable)(recoveredValue5)).iterator();
      java.util.Iterator recoveredValue7 = recoveredValue6;
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = ((java.util.Iterator)(recoveredValue7)).hasNext();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue10 = ((java.util.Iterator)(recoveredValue7)).next();
            com.spire.presentation.packages.sprhlr recoveredValue11 = (com.spire.presentation.packages.sprhlr)((java.lang.Object)(recoveredValue10));
            com.spire.presentation.packages.sprhlr recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprhir recoveredValue13 = ((com.spire.presentation.packages.sprhlr)(recoveredValue11)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue14 = com.spire.presentation.packages.sprhir.spr_u233A_;
            joinrecoveredValue15: {
      if (((java.lang.Object)(recoveredValue13)) != ((java.lang.Object)(recoveredValue14))) {
               
               break joinrecoveredValue15;
            } else {
               java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               ((com.spire.presentation.packages.sprsrr)(recoveredValue4)).spr_u201D_ = recoveredValue17;
               
               break joinrecoveredValue15;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue19 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue20 = com.spire.presentation.packages.sprhir.spr_u232B_;
            joinrecoveredValue21: {
      if (((java.lang.Object)(recoveredValue19)) != ((java.lang.Object)(recoveredValue20))) {
               
               break joinrecoveredValue21;
            } else {
               java.lang.String recoveredValue23 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               int recoveredValue24 = com.spire.presentation.packages.sprpkja.spr_u244A__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue23));
               ((com.spire.presentation.packages.sprsrr)(recoveredValue4)).spr_u2122_ = recoveredValue24;
               
               break joinrecoveredValue21;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue26 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue27 = com.spire.presentation.packages.sprhir.spr_u232C_;
            joinrecoveredValue28: {
      if (((java.lang.Object)(recoveredValue26)) != ((java.lang.Object)(recoveredValue27))) {
               
               break joinrecoveredValue28;
            } else {
               java.lang.String recoveredValue30 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               ((com.spire.presentation.packages.sprsrr)(recoveredValue4)).spr_u2026_ = recoveredValue30;
               
               break joinrecoveredValue28;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue32 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue33 = com.spire.presentation.packages.sprhir.spr_u222D_;
            joinrecoveredValue34: {
      if (((java.lang.Object)(recoveredValue32)) != ((java.lang.Object)(recoveredValue33))) {
               
               break joinrecoveredValue34;
            } else {
               java.lang.String recoveredValue36 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               ((com.spire.presentation.packages.sprsrr)(recoveredValue4)).spr_u2021_ = recoveredValue36;
               
               break joinrecoveredValue34;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue38 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue39 = com.spire.presentation.packages.sprhir.spr_u2013_;
            joinrecoveredValue40: {
      if (((java.lang.Object)(recoveredValue38)) != ((java.lang.Object)(recoveredValue39))) {
               
               break joinrecoveredValue40;
            } else {
               java.lang.String recoveredValue42 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               ((com.spire.presentation.packages.sprsrr)(recoveredValue4)).spr_u00A9_ = recoveredValue42;
               
               break joinrecoveredValue40;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue44 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue45 = com.spire.presentation.packages.sprhir.spr_u2339_;
            joinrecoveredValue46: {
      if (((java.lang.Object)(recoveredValue44)) != ((java.lang.Object)(recoveredValue45))) {
               
               break joinrecoveredValue46;
            } else {
               java.lang.String recoveredValue48 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               ((com.spire.presentation.packages.sprsrr)(recoveredValue4)).spr_u203C_ = recoveredValue48;
               
               break joinrecoveredValue46;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue50 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue51 = com.spire.presentation.packages.sprhir.spr_uFEFF__u2014_;
            joinrecoveredValue52: {
      if (((java.lang.Object)(recoveredValue50)) != ((java.lang.Object)(recoveredValue51))) {
               
               break joinrecoveredValue52;
            } else {
               java.lang.String recoveredValue54 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               ((com.spire.presentation.packages.sprsrr)(recoveredValue4)).spr_u2031_ = recoveredValue54;
               
               break joinrecoveredValue52;
            }
            }
            com.spire.presentation.packages.sprhir recoveredValue56 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u201D_;
            com.spire.presentation.packages.sprhir recoveredValue57 = com.spire.presentation.packages.sprhir.spr_u203B_;
            if (((java.lang.Object)(recoveredValue56)) != ((java.lang.Object)(recoveredValue57))) {
               continue looprecoveredValue8;
            } else {
               java.lang.String recoveredValue58 = ((com.spire.presentation.packages.sprhlr)(recoveredValue12)).spr_u2031_;
               ((com.spire.presentation.packages.sprsrr)(recoveredValue4)).spr_u2019_ = recoveredValue58;
               continue looprecoveredValue8;
            }
         }
      }
   }
}
