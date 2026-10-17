package com.spire.presentation.collections;

import com.spire.presentation.Cell;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.TableColumn;
import com.spire.presentation.TableRow;
import com.spire.presentation.packages.spracda;
import com.spire.presentation.packages.sprdgca;
import com.spire.presentation.packages.sprdwaa;
import com.spire.presentation.packages.sprimz;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprwvn;
import java.util.Arrays;

public class ColumnList implements sproq {
   public sprwvn spr_u2031_ ;

   public void spr_u2503__u3027_(int arg0, com.spire.presentation.TableColumn arg1, boolean arg2) throws com.spire.presentation.DocumentEditException, com.spire.presentation.packages.sprdwaa {
      com.spire.presentation.packages.sprdgca recoveredValue0 = ((com.spire.presentation.CellCollection)(arg1)).spr_u2020_;
      com.spire.presentation.packages.sprdgca recoveredValue1 = recoveredValue0;
      com.spire.presentation.TableColumn recoveredValue2 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(0));
      com.spire.presentation.packages.sprdgca recoveredValue3 = ((com.spire.presentation.CellCollection)(recoveredValue2)).spr_u2020_;
      if (!(((java.lang.Object)(recoveredValue3)) == ((java.lang.Object)(recoveredValue1)))) {
         com.spire.presentation.DocumentEditException recoveredValue7 = new com.spire.presentation.DocumentEditException((java.lang.String)((com.spire.presentation.packages.spracda.spr_u2156__u201C_((java.lang.String)(("\u001d\u0001!\u001c\"\rn\u000b+I=\b#\fn\u001d/\u000b\"\f`"))))));
         throw recoveredValue7;
      }
      if (arg0 < 0) {
         java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprimz.spr_u2156__u201C_((java.lang.String)(("Jghgwcnch&tgwc &sh~cb"))))));
         throw recoveredValue11;
      } else {
         int recoveredValue12 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
         if (!(arg0 <= recoveredValue12)) {
            java.lang.IllegalArgumentException recoveredValue16 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprimz.spr_u2156__u201C_((java.lang.String)(("Jghgwcnch&tgwc &sh~cb"))))));
            throw recoveredValue16;
         }
         if (arg0 <= 0) {
            com.spire.presentation.Cell recoveredValue17 = ((com.spire.presentation.TableColumn)(arg1)).spr_u322C__u20DD__u3004_((int)(0));
            int recoveredValue18 = ((com.spire.presentation.Cell)(recoveredValue17)).getFirstColumnIndex();
            int recoveredValue19 = recoveredValue18;
            int recoveredValue20 = (recoveredValue18 + 1);
            int recoveredValue21 = recoveredValue20;
            int recoveredValue22 = ((com.spire.presentation.TableColumn)(arg1)).getCount();
            int recoveredValue23 = recoveredValue22;
            if ((arg2 ? 1 : 0) == 0) {
               int recoveredValue24 = 0;
               int recoveredValue26 = (int)(recoveredValue24);
               int recoveredValue27 = (int)(0);
               int recoveredValue40;
               loopExitrecoveredValue25: {
         looprecoveredValue28: while (true) {
                  if (recoveredValue27 >= recoveredValue23) {
                     recoveredValue40 = (int)(recoveredValue26);
                     break loopExitrecoveredValue25;
                  } else {
                     com.spire.presentation.Cell recoveredValue30 = ((com.spire.presentation.TableColumn)(arg1)).get((int)(recoveredValue26));
                     com.spire.presentation.Cell recoveredValue31 = recoveredValue30;
                     int recoveredValue32 = ((com.spire.presentation.Cell)(recoveredValue30)).getColSpan();
                     if (!(recoveredValue32 <= 1)) {
                        com.spire.presentation.DocumentEditException recoveredValue36 = new com.spire.presentation.DocumentEditException((java.lang.String)((com.spire.presentation.packages.sprimz.spr_u2156__u201C_((java.lang.String)(("E\u007fjv&usnusb\u007f&yivswh4"))))));
                        throw recoveredValue36;
                     }
                     int recoveredValue37 = recoveredValue26 + (1);
                     int recoveredValue38 = (int)(recoveredValue37);
                     int recoveredValue39 = (int)(recoveredValue37);
                     recoveredValue26 = recoveredValue38;
                     recoveredValue27 = recoveredValue39;
                     continue looprecoveredValue28;
                  }
               }
               }
               int recoveredValue41 = (recoveredValue21 - recoveredValue19);
               com.spire.presentation.TableColumn[] recoveredValue42 = new com.spire.presentation.TableColumn[recoveredValue41];
               com.spire.presentation.TableColumn[] recoveredValue43 = recoveredValue42;
               com.spire.presentation.TableColumn recoveredValue44 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue21));
               double recoveredValue45 = ((com.spire.presentation.CellCollection)(recoveredValue44)).spr_u201D_;
               com.spire.presentation.TableColumn recoveredValue46 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue19));
               double recoveredValue47 = ((com.spire.presentation.CellCollection)(recoveredValue46)).spr_u201D_;
               double recoveredValue48 = (recoveredValue45 - recoveredValue47);
               double recoveredValue49 = recoveredValue48;
               int recoveredValue50 = 0;
               int recoveredValue52 = (int)(recoveredValue50);
               int recoveredValue53 = (int)(0);
               int recoveredValue62;
               loopExitrecoveredValue51: {
         looprecoveredValue54: while (true) {
                  int recoveredValue55 = recoveredValue43.length;
                  if (recoveredValue53 >= recoveredValue55) {
                     recoveredValue62 = (int)(recoveredValue52);
                     break loopExitrecoveredValue51;
                  } else {
                     int recoveredValue57 = (recoveredValue19 + recoveredValue52);
                     com.spire.presentation.TableColumn recoveredValue58 = ((com.spire.presentation.collections.ColumnList)(this)).get((int)(recoveredValue57));
                     int recoveredValue59 = recoveredValue52 + (1);
                     ((java.lang.Object[])(recoveredValue43))[recoveredValue52] = recoveredValue58;
                     int recoveredValue60 = (int)(recoveredValue59);
                     int recoveredValue61 = (int)(recoveredValue59);
                     recoveredValue52 = recoveredValue60;
                     recoveredValue53 = recoveredValue61;
                     continue looprecoveredValue54;
                  }
               }
               }
               int recoveredValue63 = recoveredValue43.length;
               com.spire.presentation.TableColumn[] recoveredValue64 = new com.spire.presentation.TableColumn[recoveredValue63];
               com.spire.presentation.TableColumn[] recoveredValue65 = recoveredValue64;
               com.spire.presentation.TableColumn recoveredValue66 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(arg0));
               double recoveredValue67 = ((com.spire.presentation.CellCollection)(recoveredValue66)).spr_u201D_;
               double recoveredValue68 = recoveredValue67;
               com.spire.presentation.TableColumn recoveredValue69 = recoveredValue43[0];
               double recoveredValue70 = ((com.spire.presentation.CellCollection)(recoveredValue69)).spr_u201D_;
               double recoveredValue71 = recoveredValue70;
               int recoveredValue72 = 0;
               int recoveredValue74 = (int)(recoveredValue72);
               int recoveredValue75 = (int)(0);
               int recoveredValue92;
               loopExitrecoveredValue73: {
         looprecoveredValue76: while (true) {
                  int recoveredValue77 = recoveredValue43.length;
                  if (recoveredValue75 >= recoveredValue77) {
                     recoveredValue92 = (int)(recoveredValue74);
                     break loopExitrecoveredValue73;
                  } else {
                     com.spire.presentation.TableColumn recoveredValue80 = new com.spire.presentation.TableColumn((com.spire.presentation.packages.sprdgca)(recoveredValue1));
                     ((java.lang.Object[])(recoveredValue65))[recoveredValue74] = recoveredValue80;
                     com.spire.presentation.TableColumn recoveredValue81 = recoveredValue80;
                     com.spire.presentation.TableColumn recoveredValue82 = recoveredValue43[recoveredValue74];
                     double recoveredValue83 = ((com.spire.presentation.CellCollection)(recoveredValue82)).spr_u201D_;
                     double recoveredValue84 = (recoveredValue68 + recoveredValue83);
                     double recoveredValue85 = (recoveredValue84 - recoveredValue71);
                     ((com.spire.presentation.CellCollection)(recoveredValue80)).spr_u201D_ = recoveredValue85;
                     com.spire.presentation.packages.sprwvn recoveredValue86 = ((com.spire.presentation.CellCollection)(recoveredValue80)).spr_u203C_;
                     int recoveredValue87 = recoveredValue74 + (1);
                     com.spire.presentation.packages.sprwvn recoveredValue88 = ((com.spire.presentation.CellCollection)(arg1)).spr_u203C_;
                     boolean recoveredValue89 = ((com.spire.presentation.packages.sprwvn)(recoveredValue86)).addAll((java.util.Collection)(recoveredValue88));
                     int recoveredValue90 = (int)(recoveredValue87);
                     int recoveredValue91 = (int)(recoveredValue87);
                     recoveredValue74 = recoveredValue90;
                     recoveredValue75 = recoveredValue91;
                     continue looprecoveredValue76;
                  }
               }
               }
               com.spire.presentation.packages.sprwvn recoveredValue93 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u2031_;
               ((com.spire.presentation.packages.sprwvn)(recoveredValue93)).spr_u2020__u2510_((int)(arg0), (java.lang.Object[])(recoveredValue65));
               int recoveredValue94 = 0;
               int recoveredValue96 = (int)(recoveredValue94);
               int recoveredValue97 = (int)(0);
               int recoveredValue129;
               loopExitrecoveredValue95: {
         looprecoveredValue98: while (true) {
                  if (recoveredValue97 > recoveredValue23) {
                     recoveredValue129 = (int)(recoveredValue96);
                     break loopExitrecoveredValue95;
                  } else {
                     com.spire.presentation.Cell recoveredValue100 = ((com.spire.presentation.TableColumn)(arg1)).spr_u322C__u20DD__u3004_((int)(recoveredValue96));
                     com.spire.presentation.TableRow recoveredValue101 = ((com.spire.presentation.Cell)(recoveredValue100)).spr_u322E__u20DE__u2157_();
                     com.spire.presentation.TableRow recoveredValue102 = recoveredValue101;
                     com.spire.presentation.packages.sprwvn recoveredValue103 = ((com.spire.presentation.CellCollection)(recoveredValue101)).spr_u203C_;
                     java.util.List recoveredValue104 = java.util.Arrays.asList((java.lang.Object[])(recoveredValue43));
                     boolean recoveredValue105 = ((com.spire.presentation.packages.sprwvn)(recoveredValue103)).addAll((int)(arg0), (java.util.Collection)(recoveredValue104));
                     int recoveredValue106 = 0;
                     int recoveredValue107 = (int)(recoveredValue106);
                     int recoveredValue108 = (int)(recoveredValue106);
                     looprecoveredValue109: while (true) {
                        int recoveredValue110 = recoveredValue65.length;
                        if (recoveredValue108 >= recoveredValue110) {
                           int recoveredValue111 = recoveredValue96 + (1);
                           int recoveredValue112 = (int)(recoveredValue111);
                           int recoveredValue113 = (int)(recoveredValue111);
                           recoveredValue96 = recoveredValue112;
                           recoveredValue97 = recoveredValue113;
                           continue looprecoveredValue98;
                        } else {
                           com.spire.presentation.TableColumn recoveredValue114 = recoveredValue65[recoveredValue107];
                           com.spire.presentation.packages.sprwvn recoveredValue115 = ((com.spire.presentation.CellCollection)(recoveredValue114)).spr_u203C_;
                           com.spire.presentation.Cell recoveredValue118 = new com.spire.presentation.Cell((com.spire.presentation.TableRow)(recoveredValue102), (com.spire.presentation.TableColumn)((recoveredValue65[recoveredValue107])));
                           java.lang.Object recoveredValue119 = ((com.spire.presentation.packages.sprwvn)(recoveredValue115)).set((int)(recoveredValue96), (java.lang.Object)(recoveredValue118));
                           com.spire.presentation.packages.sprwvn recoveredValue120 = ((com.spire.presentation.CellCollection)(recoveredValue102)).spr_u203C_;
                           int recoveredValue121 = (arg0 + recoveredValue107);
                           com.spire.presentation.TableColumn recoveredValue122 = recoveredValue65[recoveredValue107];
                           com.spire.presentation.packages.sprwvn recoveredValue123 = ((com.spire.presentation.CellCollection)(recoveredValue122)).spr_u203C_;
                           int recoveredValue124 = recoveredValue107 + (1);
                           java.lang.Object recoveredValue125 = ((com.spire.presentation.packages.sprwvn)(recoveredValue123)).get((int)(recoveredValue96));
                           java.lang.Object recoveredValue126 = ((com.spire.presentation.packages.sprwvn)(recoveredValue120)).set((int)(recoveredValue121), (java.lang.Object)(recoveredValue125));
                           int recoveredValue127 = (int)(recoveredValue124);
                           int recoveredValue128 = (int)(recoveredValue124);
                           recoveredValue107 = recoveredValue127;
                           recoveredValue108 = recoveredValue128;
                           continue looprecoveredValue109;
                        }
                     }
                  }
               }
               }
               int recoveredValue130 = recoveredValue65.length;
               int recoveredValue131 = (arg0 + recoveredValue130);
               int recoveredValue132 = recoveredValue131;
               int recoveredValue134 = (int)(recoveredValue132);
               int recoveredValue135 = (int)(recoveredValue131);
               int recoveredValue146;
               loopExitrecoveredValue133: {
         looprecoveredValue136: while (true) {
                  int recoveredValue137 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                  int recoveredValue138 = (recoveredValue137 + 1);
                  if (recoveredValue135 >= recoveredValue138) {
                     recoveredValue146 = (int)(recoveredValue134);
                     break loopExitrecoveredValue133;
                  } else {
                     com.spire.presentation.TableColumn recoveredValue140 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue134));
                     double recoveredValue141 = ((com.spire.presentation.CellCollection)(recoveredValue140)).spr_u201D_;
                     int recoveredValue142 = recoveredValue134 + (1);
                     double recoveredValue143 = (recoveredValue141 + recoveredValue49);
                     ((com.spire.presentation.CellCollection)(recoveredValue140)).spr_u201D_ = recoveredValue143;
                     int recoveredValue144 = (int)(recoveredValue142);
                     int recoveredValue145 = (int)(recoveredValue142);
                     recoveredValue134 = recoveredValue144;
                     recoveredValue135 = recoveredValue145;
                     continue looprecoveredValue136;
                  }
               }
               }
               int recoveredValue147 = 0;
               int recoveredValue149 = (int)(recoveredValue147);
               int recoveredValue150 = (int)(0);
               int recoveredValue209;
               loopExitrecoveredValue148: {
         looprecoveredValue151: while (true) {
                  int recoveredValue152 = recoveredValue43.length;
                  if (recoveredValue150 >= recoveredValue152) {
                     recoveredValue209 = (int)(recoveredValue149);
                     break loopExitrecoveredValue148;
                  } else {
                     com.spire.presentation.TableColumn recoveredValue154 = recoveredValue43[recoveredValue149];
                     com.spire.presentation.TableColumn recoveredValue155 = recoveredValue154;
                     com.spire.presentation.TableColumn recoveredValue156 = recoveredValue65[recoveredValue149];
                     com.spire.presentation.TableColumn recoveredValue157 = recoveredValue156;
                     int recoveredValue158 = 0;
                     int recoveredValue160 = (int)(recoveredValue158);
                     int recoveredValue161 = (int)(0);
                     int recoveredValue205;
                     loopExitrecoveredValue159: {
               looprecoveredValue162: while (true) {
                        if (recoveredValue161 > recoveredValue23) {
                           recoveredValue205 = (int)(recoveredValue160);
                           break loopExitrecoveredValue159;
                        } else {
                           com.spire.presentation.Cell recoveredValue164 = ((com.spire.presentation.TableColumn)(recoveredValue155)).spr_u322C__u20DD__u3004_((int)(recoveredValue160));
                           com.spire.presentation.Cell recoveredValue165 = recoveredValue164;
                           com.spire.presentation.Cell recoveredValue166 = ((com.spire.presentation.Cell)(recoveredValue164)).spr_u252C__u2157_();
                           if (recoveredValue166 != null) {
                              int recoveredValue167 = recoveredValue160 + (1);
                              int recoveredValue168 = (int)(recoveredValue167);
                              int recoveredValue169 = (int)(recoveredValue167);
                              recoveredValue160 = recoveredValue168;
                              recoveredValue161 = recoveredValue169;
                              continue looprecoveredValue162;
                           } else {
                              com.spire.presentation.Cell recoveredValue170 = ((com.spire.presentation.TableColumn)(recoveredValue157)).spr_u322C__u20DD__u3004_((int)(recoveredValue160));
                              com.spire.presentation.Cell recoveredValue171 = recoveredValue170;
                              int recoveredValue172 = ((com.spire.presentation.Cell)(recoveredValue165)).spr_u2031_;
                              int recoveredValue173 = (recoveredValue149 + recoveredValue172);
                              int recoveredValue174 = recoveredValue173;
                              int recoveredValue175 = ((com.spire.presentation.Cell)(recoveredValue165)).spr_u00AE_;
                              int recoveredValue176 = (recoveredValue160 + recoveredValue175);
                              int recoveredValue177 = recoveredValue176;
                              int recoveredValue178 = recoveredValue149;
                              int recoveredValue180 = (int)(recoveredValue178);
                              int recoveredValue181 = (int)(recoveredValue149);
                              int recoveredValue199;
                              loopExitrecoveredValue179: {
                        looprecoveredValue182: while (true) {
                                 if (recoveredValue181 >= recoveredValue174) {
                                    recoveredValue199 = (int)(recoveredValue180);
                                    break loopExitrecoveredValue179;
                                 } else {
                                    int recoveredValue184 = recoveredValue160;
                                    int recoveredValue186 = (int)(recoveredValue184);
                                    int recoveredValue187 = (int)(recoveredValue160);
                                    int recoveredValue195;
                                    loopExitrecoveredValue185: {
                              looprecoveredValue188: while (true) {
                                       if (recoveredValue187 >= recoveredValue177) {
                                          recoveredValue195 = (int)(recoveredValue186);
                                          break loopExitrecoveredValue185;
                                       } else {
                                          com.spire.presentation.TableColumn recoveredValue190 = recoveredValue65[recoveredValue180];
                                          int recoveredValue191 = recoveredValue186 + (1);
                                          com.spire.presentation.Cell recoveredValue192 = ((com.spire.presentation.TableColumn)(recoveredValue190)).spr_u322C__u20DD__u3004_((int)(recoveredValue186));
                                          ((com.spire.presentation.Cell)(recoveredValue192)).spr_u2042_ = recoveredValue171;
                                          int recoveredValue193 = (int)(recoveredValue191);
                                          int recoveredValue194 = (int)(recoveredValue191);
                                          recoveredValue186 = recoveredValue193;
                                          recoveredValue187 = recoveredValue194;
                                          continue looprecoveredValue188;
                                       }
                                    }
                                    }
                                    int recoveredValue196 = recoveredValue180 + (1);
                                    int recoveredValue197 = (int)(recoveredValue196);
                                    int recoveredValue198 = (int)(recoveredValue196);
                                    recoveredValue180 = recoveredValue197;
                                    recoveredValue181 = recoveredValue198;
                                    continue looprecoveredValue182;
                                 }
                              }
                              }
                              ((com.spire.presentation.Cell)(recoveredValue171)).spr_u2042_ = null;
                              int recoveredValue200 = ((com.spire.presentation.Cell)(recoveredValue165)).spr_u2031_;
                              ((com.spire.presentation.Cell)(recoveredValue171)).spr_u2031_ = recoveredValue200;
                              int recoveredValue201 = ((com.spire.presentation.Cell)(recoveredValue165)).spr_u00AE_;
                              ((com.spire.presentation.Cell)(recoveredValue171)).spr_u00AE_ = recoveredValue201;
                              ((com.spire.presentation.Cell)(recoveredValue171)).spr_u2046__u2158_((com.spire.presentation.Cell)(recoveredValue165));
                              int recoveredValue202 = recoveredValue160 + (1);
                              int recoveredValue203 = (int)(recoveredValue202);
                              int recoveredValue204 = (int)(recoveredValue202);
                              recoveredValue160 = recoveredValue203;
                              recoveredValue161 = recoveredValue204;
                              continue looprecoveredValue162;
                           }
                        }
                     }
                     }
                     int recoveredValue206 = recoveredValue149 + (1);
                     int recoveredValue207 = (int)(recoveredValue206);
                     int recoveredValue208 = (int)(recoveredValue206);
                     recoveredValue149 = recoveredValue207;
                     recoveredValue150 = recoveredValue208;
                     continue looprecoveredValue151;
                  }
               }
               }
               return;
            } else {
               int recoveredValue211 = (int)(recoveredValue19);
               int recoveredValue245;
               int recoveredValue246;
               com.spire.presentation.TableColumn recoveredValue247;
               int recoveredValue248;
               loopExitrecoveredValue210: {
         looprecoveredValue212: while (true) {
                  int recoveredValue213 = recoveredValue211;
                  com.spire.presentation.TableColumn recoveredValue214 = ((com.spire.presentation.collections.ColumnList)(this)).get((int)(recoveredValue211));
                  com.spire.presentation.TableColumn recoveredValue215 = recoveredValue214;
                  int recoveredValue216 = 0;
                  int recoveredValue217 = (int)(recoveredValue211);
                  int recoveredValue218 = (int)(recoveredValue216);
                  int recoveredValue219 = (int)(0);
                  looprecoveredValue220: while (true) {
                     int recoveredValue221 = ((com.spire.presentation.TableColumn)(recoveredValue215)).getCount();
                     if (recoveredValue219 >= recoveredValue221) {
                        if (recoveredValue213 != recoveredValue217) {
                           int recoveredValue222 = (int)(recoveredValue217);
                           recoveredValue211 = recoveredValue222;
                           continue looprecoveredValue212;
                        } else {
                           recoveredValue245 = (int)(recoveredValue217);
         recoveredValue246 = (int)(recoveredValue213);
         recoveredValue247 = (com.spire.presentation.TableColumn)(recoveredValue215);
         recoveredValue248 = (int)(recoveredValue218);
                           break loopExitrecoveredValue210;
                        }
                     } else {
                        com.spire.presentation.Cell recoveredValue224 = ((com.spire.presentation.TableColumn)(recoveredValue215)).get((int)(recoveredValue218));
                        com.spire.presentation.Cell recoveredValue225 = recoveredValue224;
                        int recoveredValue226 = ((com.spire.presentation.Cell)(recoveredValue224)).getColSpan();
                        if (recoveredValue226 <= 1) {
                           int recoveredValue227 = recoveredValue218 + (1);
                           int recoveredValue228 = (int)(recoveredValue217);
                           int recoveredValue229 = (int)(recoveredValue227);
                           int recoveredValue230 = (int)(recoveredValue227);
                           recoveredValue217 = recoveredValue228;
                           recoveredValue218 = recoveredValue229;
                           recoveredValue219 = recoveredValue230;
                           continue looprecoveredValue220;
                        } else {
                           com.spire.presentation.TableColumn recoveredValue231 = ((com.spire.presentation.Cell)(recoveredValue225)).spr_u2155__u2157_();
                           if (((java.lang.Object)(recoveredValue231)) == ((java.lang.Object)(recoveredValue215))) {
                              int recoveredValue232 = recoveredValue218 + (1);
                              int recoveredValue233 = (int)(recoveredValue217);
                              int recoveredValue234 = (int)(recoveredValue232);
                              int recoveredValue235 = (int)(recoveredValue232);
                              recoveredValue217 = recoveredValue233;
                              recoveredValue218 = recoveredValue234;
                              recoveredValue219 = recoveredValue235;
                              continue looprecoveredValue220;
                           } else {
                              int recoveredValue236 = ((com.spire.presentation.Cell)(recoveredValue225)).getFirstColumnIndex();
                              int recoveredValue237 = recoveredValue236;
                              if (recoveredValue236 >= recoveredValue217) {
                                 int recoveredValue238 = recoveredValue218 + (1);
                                 int recoveredValue239 = (int)(recoveredValue217);
                                 int recoveredValue240 = (int)(recoveredValue238);
                                 int recoveredValue241 = (int)(recoveredValue238);
                                 recoveredValue217 = recoveredValue239;
                                 recoveredValue218 = recoveredValue240;
                                 recoveredValue219 = recoveredValue241;
                                 continue looprecoveredValue220;
                              } else {
                                 int recoveredValue242 = recoveredValue237;
                                 if (recoveredValue213 != recoveredValue242) {
                                    int recoveredValue243 = (int)(recoveredValue242);
                                    recoveredValue211 = recoveredValue243;
                                    continue looprecoveredValue212;
                                 } else {
                                    recoveredValue245 = (int)(recoveredValue242);
         recoveredValue246 = (int)(recoveredValue213);
         recoveredValue247 = (com.spire.presentation.TableColumn)(recoveredValue215);
         recoveredValue248 = (int)(recoveredValue218);
                                    break loopExitrecoveredValue210;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
               }
               int recoveredValue249 = (int)(recoveredValue21);
               int recoveredValue250 = (int)(recoveredValue246);
               com.spire.presentation.TableColumn recoveredValue251 = (com.spire.presentation.TableColumn)(recoveredValue247);
               int recoveredValue252 = (int)(recoveredValue248);
               looprecoveredValue253: while (true) {
                  int recoveredValue254 = recoveredValue249;
                  com.spire.presentation.TableColumn recoveredValue255 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue249));
                  com.spire.presentation.TableColumn recoveredValue256 = recoveredValue255;
                  int recoveredValue257 = 0;
                  int recoveredValue258 = (int)(recoveredValue249);
                  int recoveredValue259 = (int)(recoveredValue257);
                  int recoveredValue260 = (int)(0);
                  looprecoveredValue261: while (true) {
                     int recoveredValue262 = ((com.spire.presentation.TableColumn)(recoveredValue256)).getCount();
                     if (recoveredValue260 >= recoveredValue262) {
                        if (recoveredValue254 != recoveredValue258) {
                           int recoveredValue263 = (int)(recoveredValue258);
                           int recoveredValue264 = (int)(recoveredValue254);
                           com.spire.presentation.TableColumn recoveredValue265 = (com.spire.presentation.TableColumn)(recoveredValue256);
                           int recoveredValue266 = (int)(recoveredValue259);
                           recoveredValue249 = recoveredValue263;
                           recoveredValue250 = recoveredValue264;
                           recoveredValue251 = recoveredValue265;
                           recoveredValue252 = recoveredValue266;
                           continue looprecoveredValue253;
                        } else {
                           int recoveredValue267 = (recoveredValue258 - recoveredValue245);
                           com.spire.presentation.TableColumn[] recoveredValue268 = new com.spire.presentation.TableColumn[recoveredValue267];
                           com.spire.presentation.TableColumn[] recoveredValue269 = recoveredValue268;
                           com.spire.presentation.TableColumn recoveredValue270 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue258));
                           double recoveredValue271 = ((com.spire.presentation.CellCollection)(recoveredValue270)).spr_u201D_;
                           com.spire.presentation.TableColumn recoveredValue272 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue245));
                           double recoveredValue273 = ((com.spire.presentation.CellCollection)(recoveredValue272)).spr_u201D_;
                           double recoveredValue274 = (recoveredValue271 - recoveredValue273);
                           double recoveredValue275 = recoveredValue274;
                           int recoveredValue276 = 0;
                           int recoveredValue278 = (int)(recoveredValue276);
                           int recoveredValue279 = (int)(0);
                           int recoveredValue288;
                           loopExitrecoveredValue277: {
                     looprecoveredValue280: while (true) {
                              int recoveredValue281 = recoveredValue269.length;
                              if (recoveredValue279 >= recoveredValue281) {
                                 recoveredValue288 = (int)(recoveredValue278);
                                 break loopExitrecoveredValue277;
                              } else {
                                 int recoveredValue283 = (recoveredValue245 + recoveredValue278);
                                 com.spire.presentation.TableColumn recoveredValue284 = ((com.spire.presentation.collections.ColumnList)(this)).get((int)(recoveredValue283));
                                 int recoveredValue285 = recoveredValue278 + (1);
                                 ((java.lang.Object[])(recoveredValue269))[recoveredValue278] = recoveredValue284;
                                 int recoveredValue286 = (int)(recoveredValue285);
                                 int recoveredValue287 = (int)(recoveredValue285);
                                 recoveredValue278 = recoveredValue286;
                                 recoveredValue279 = recoveredValue287;
                                 continue looprecoveredValue280;
                              }
                           }
                           }
                           int recoveredValue289 = recoveredValue269.length;
                           com.spire.presentation.TableColumn[] recoveredValue290 = new com.spire.presentation.TableColumn[recoveredValue289];
                           com.spire.presentation.TableColumn[] recoveredValue291 = recoveredValue290;
                           com.spire.presentation.TableColumn recoveredValue292 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(arg0));
                           double recoveredValue293 = ((com.spire.presentation.CellCollection)(recoveredValue292)).spr_u201D_;
                           double recoveredValue294 = recoveredValue293;
                           com.spire.presentation.TableColumn recoveredValue295 = recoveredValue269[0];
                           double recoveredValue296 = ((com.spire.presentation.CellCollection)(recoveredValue295)).spr_u201D_;
                           double recoveredValue297 = recoveredValue296;
                           int recoveredValue298 = 0;
                           int recoveredValue300 = (int)(recoveredValue298);
                           int recoveredValue301 = (int)(0);
                           int recoveredValue318;
                           loopExitrecoveredValue299: {
                     looprecoveredValue302: while (true) {
                              int recoveredValue303 = recoveredValue269.length;
                              if (recoveredValue301 >= recoveredValue303) {
                                 recoveredValue318 = (int)(recoveredValue300);
                                 break loopExitrecoveredValue299;
                              } else {
                                 com.spire.presentation.TableColumn recoveredValue306 = new com.spire.presentation.TableColumn((com.spire.presentation.packages.sprdgca)(recoveredValue1));
                                 ((java.lang.Object[])(recoveredValue291))[recoveredValue300] = recoveredValue306;
                                 com.spire.presentation.TableColumn recoveredValue307 = recoveredValue306;
                                 com.spire.presentation.TableColumn recoveredValue308 = recoveredValue269[recoveredValue300];
                                 double recoveredValue309 = ((com.spire.presentation.CellCollection)(recoveredValue308)).spr_u201D_;
                                 double recoveredValue310 = (recoveredValue294 + recoveredValue309);
                                 double recoveredValue311 = (recoveredValue310 - recoveredValue297);
                                 ((com.spire.presentation.CellCollection)(recoveredValue306)).spr_u201D_ = recoveredValue311;
                                 com.spire.presentation.packages.sprwvn recoveredValue312 = ((com.spire.presentation.CellCollection)(recoveredValue306)).spr_u203C_;
                                 int recoveredValue313 = recoveredValue300 + (1);
                                 com.spire.presentation.packages.sprwvn recoveredValue314 = ((com.spire.presentation.CellCollection)(arg1)).spr_u203C_;
                                 boolean recoveredValue315 = ((com.spire.presentation.packages.sprwvn)(recoveredValue312)).addAll((java.util.Collection)(recoveredValue314));
                                 int recoveredValue316 = (int)(recoveredValue313);
                                 int recoveredValue317 = (int)(recoveredValue313);
                                 recoveredValue300 = recoveredValue316;
                                 recoveredValue301 = recoveredValue317;
                                 continue looprecoveredValue302;
                              }
                           }
                           }
                           com.spire.presentation.packages.sprwvn recoveredValue319 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u2031_;
                           ((com.spire.presentation.packages.sprwvn)(recoveredValue319)).spr_u2020__u2510_((int)(arg0), (java.lang.Object[])(recoveredValue291));
                           int recoveredValue320 = 0;
                           int recoveredValue322 = (int)(recoveredValue320);
                           int recoveredValue323 = (int)(0);
                           int recoveredValue355;
                           loopExitrecoveredValue321: {
                     looprecoveredValue324: while (true) {
                              if (recoveredValue323 > recoveredValue23) {
                                 recoveredValue355 = (int)(recoveredValue322);
                                 break loopExitrecoveredValue321;
                              } else {
                                 com.spire.presentation.Cell recoveredValue326 = ((com.spire.presentation.TableColumn)(arg1)).spr_u322C__u20DD__u3004_((int)(recoveredValue322));
                                 com.spire.presentation.TableRow recoveredValue327 = ((com.spire.presentation.Cell)(recoveredValue326)).spr_u322E__u20DE__u2157_();
                                 com.spire.presentation.TableRow recoveredValue328 = recoveredValue327;
                                 com.spire.presentation.packages.sprwvn recoveredValue329 = ((com.spire.presentation.CellCollection)(recoveredValue327)).spr_u203C_;
                                 java.util.List recoveredValue330 = java.util.Arrays.asList((java.lang.Object[])(recoveredValue269));
                                 boolean recoveredValue331 = ((com.spire.presentation.packages.sprwvn)(recoveredValue329)).addAll((int)(arg0), (java.util.Collection)(recoveredValue330));
                                 int recoveredValue332 = 0;
                                 int recoveredValue333 = (int)(recoveredValue332);
                                 int recoveredValue334 = (int)(recoveredValue332);
                                 looprecoveredValue335: while (true) {
                                    int recoveredValue336 = recoveredValue291.length;
                                    if (recoveredValue334 >= recoveredValue336) {
                                       int recoveredValue337 = recoveredValue322 + (1);
                                       int recoveredValue338 = (int)(recoveredValue337);
                                       int recoveredValue339 = (int)(recoveredValue337);
                                       recoveredValue322 = recoveredValue338;
                                       recoveredValue323 = recoveredValue339;
                                       continue looprecoveredValue324;
                                    } else {
                                       com.spire.presentation.TableColumn recoveredValue340 = recoveredValue291[recoveredValue333];
                                       com.spire.presentation.packages.sprwvn recoveredValue341 = ((com.spire.presentation.CellCollection)(recoveredValue340)).spr_u203C_;
                                       com.spire.presentation.Cell recoveredValue344 = new com.spire.presentation.Cell((com.spire.presentation.TableRow)(recoveredValue328), (com.spire.presentation.TableColumn)((recoveredValue291[recoveredValue333])));
                                       java.lang.Object recoveredValue345 = ((com.spire.presentation.packages.sprwvn)(recoveredValue341)).set((int)(recoveredValue322), (java.lang.Object)(recoveredValue344));
                                       com.spire.presentation.packages.sprwvn recoveredValue346 = ((com.spire.presentation.CellCollection)(recoveredValue328)).spr_u203C_;
                                       int recoveredValue347 = (arg0 + recoveredValue333);
                                       com.spire.presentation.TableColumn recoveredValue348 = recoveredValue291[recoveredValue333];
                                       com.spire.presentation.packages.sprwvn recoveredValue349 = ((com.spire.presentation.CellCollection)(recoveredValue348)).spr_u203C_;
                                       int recoveredValue350 = recoveredValue333 + (1);
                                       java.lang.Object recoveredValue351 = ((com.spire.presentation.packages.sprwvn)(recoveredValue349)).get((int)(recoveredValue322));
                                       java.lang.Object recoveredValue352 = ((com.spire.presentation.packages.sprwvn)(recoveredValue346)).set((int)(recoveredValue347), (java.lang.Object)(recoveredValue351));
                                       int recoveredValue353 = (int)(recoveredValue350);
                                       int recoveredValue354 = (int)(recoveredValue350);
                                       recoveredValue333 = recoveredValue353;
                                       recoveredValue334 = recoveredValue354;
                                       continue looprecoveredValue335;
                                    }
                                 }
                              }
                           }
                           }
                           int recoveredValue356 = recoveredValue291.length;
                           int recoveredValue357 = (arg0 + recoveredValue356);
                           int recoveredValue358 = recoveredValue357;
                           int recoveredValue360 = (int)(recoveredValue358);
                           int recoveredValue361 = (int)(recoveredValue357);
                           int recoveredValue372;
                           loopExitrecoveredValue359: {
                     looprecoveredValue362: while (true) {
                              int recoveredValue363 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                              int recoveredValue364 = (recoveredValue363 + 1);
                              if (recoveredValue361 >= recoveredValue364) {
                                 recoveredValue372 = (int)(recoveredValue360);
                                 break loopExitrecoveredValue359;
                              } else {
                                 com.spire.presentation.TableColumn recoveredValue366 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue360));
                                 double recoveredValue367 = ((com.spire.presentation.CellCollection)(recoveredValue366)).spr_u201D_;
                                 int recoveredValue368 = recoveredValue360 + (1);
                                 double recoveredValue369 = (recoveredValue367 + recoveredValue275);
                                 ((com.spire.presentation.CellCollection)(recoveredValue366)).spr_u201D_ = recoveredValue369;
                                 int recoveredValue370 = (int)(recoveredValue368);
                                 int recoveredValue371 = (int)(recoveredValue368);
                                 recoveredValue360 = recoveredValue370;
                                 recoveredValue361 = recoveredValue371;
                                 continue looprecoveredValue362;
                              }
                           }
                           }
                           int recoveredValue373 = 0;
                           int recoveredValue375 = (int)(recoveredValue373);
                           int recoveredValue376 = (int)(0);
                           int recoveredValue435;
                           loopExitrecoveredValue374: {
                     looprecoveredValue377: while (true) {
                              int recoveredValue378 = recoveredValue269.length;
                              if (recoveredValue376 >= recoveredValue378) {
                                 recoveredValue435 = (int)(recoveredValue375);
                                 break loopExitrecoveredValue374;
                              } else {
                                 com.spire.presentation.TableColumn recoveredValue380 = recoveredValue269[recoveredValue375];
                                 com.spire.presentation.TableColumn recoveredValue381 = recoveredValue380;
                                 com.spire.presentation.TableColumn recoveredValue382 = recoveredValue291[recoveredValue375];
                                 com.spire.presentation.TableColumn recoveredValue383 = recoveredValue382;
                                 int recoveredValue384 = 0;
                                 int recoveredValue386 = (int)(recoveredValue384);
                                 int recoveredValue387 = (int)(0);
                                 int recoveredValue431;
                                 loopExitrecoveredValue385: {
                           looprecoveredValue388: while (true) {
                                    if (recoveredValue387 > recoveredValue23) {
                                       recoveredValue431 = (int)(recoveredValue386);
                                       break loopExitrecoveredValue385;
                                    } else {
                                       com.spire.presentation.Cell recoveredValue390 = ((com.spire.presentation.TableColumn)(recoveredValue381)).spr_u322C__u20DD__u3004_((int)(recoveredValue386));
                                       com.spire.presentation.Cell recoveredValue391 = recoveredValue390;
                                       com.spire.presentation.Cell recoveredValue392 = ((com.spire.presentation.Cell)(recoveredValue390)).spr_u252C__u2157_();
                                       if (recoveredValue392 != null) {
                                          int recoveredValue393 = recoveredValue386 + (1);
                                          int recoveredValue394 = (int)(recoveredValue393);
                                          int recoveredValue395 = (int)(recoveredValue393);
                                          recoveredValue386 = recoveredValue394;
                                          recoveredValue387 = recoveredValue395;
                                          continue looprecoveredValue388;
                                       } else {
                                          com.spire.presentation.Cell recoveredValue396 = ((com.spire.presentation.TableColumn)(recoveredValue383)).spr_u322C__u20DD__u3004_((int)(recoveredValue386));
                                          com.spire.presentation.Cell recoveredValue397 = recoveredValue396;
                                          int recoveredValue398 = ((com.spire.presentation.Cell)(recoveredValue391)).spr_u2031_;
                                          int recoveredValue399 = (recoveredValue375 + recoveredValue398);
                                          int recoveredValue400 = recoveredValue399;
                                          int recoveredValue401 = ((com.spire.presentation.Cell)(recoveredValue391)).spr_u00AE_;
                                          int recoveredValue402 = (recoveredValue386 + recoveredValue401);
                                          int recoveredValue403 = recoveredValue402;
                                          int recoveredValue404 = recoveredValue375;
                                          int recoveredValue406 = (int)(recoveredValue404);
                                          int recoveredValue407 = (int)(recoveredValue375);
                                          int recoveredValue425;
                                          loopExitrecoveredValue405: {
                                    looprecoveredValue408: while (true) {
                                             if (recoveredValue407 >= recoveredValue400) {
                                                recoveredValue425 = (int)(recoveredValue406);
                                                break loopExitrecoveredValue405;
                                             } else {
                                                int recoveredValue410 = recoveredValue386;
                                                int recoveredValue412 = (int)(recoveredValue410);
                                                int recoveredValue413 = (int)(recoveredValue386);
                                                int recoveredValue421;
                                                loopExitrecoveredValue411: {
                                          looprecoveredValue414: while (true) {
                                                   if (recoveredValue413 >= recoveredValue403) {
                                                      recoveredValue421 = (int)(recoveredValue412);
                                                      break loopExitrecoveredValue411;
                                                   } else {
                                                      com.spire.presentation.TableColumn recoveredValue416 = recoveredValue291[recoveredValue406];
                                                      int recoveredValue417 = recoveredValue412 + (1);
                                                      com.spire.presentation.Cell recoveredValue418 = ((com.spire.presentation.TableColumn)(recoveredValue416)).spr_u322C__u20DD__u3004_((int)(recoveredValue412));
                                                      ((com.spire.presentation.Cell)(recoveredValue418)).spr_u2042_ = recoveredValue397;
                                                      int recoveredValue419 = (int)(recoveredValue417);
                                                      int recoveredValue420 = (int)(recoveredValue417);
                                                      recoveredValue412 = recoveredValue419;
                                                      recoveredValue413 = recoveredValue420;
                                                      continue looprecoveredValue414;
                                                   }
                                                }
                                                }
                                                int recoveredValue422 = recoveredValue406 + (1);
                                                int recoveredValue423 = (int)(recoveredValue422);
                                                int recoveredValue424 = (int)(recoveredValue422);
                                                recoveredValue406 = recoveredValue423;
                                                recoveredValue407 = recoveredValue424;
                                                continue looprecoveredValue408;
                                             }
                                          }
                                          }
                                          ((com.spire.presentation.Cell)(recoveredValue397)).spr_u2042_ = null;
                                          int recoveredValue426 = ((com.spire.presentation.Cell)(recoveredValue391)).spr_u2031_;
                                          ((com.spire.presentation.Cell)(recoveredValue397)).spr_u2031_ = recoveredValue426;
                                          int recoveredValue427 = ((com.spire.presentation.Cell)(recoveredValue391)).spr_u00AE_;
                                          ((com.spire.presentation.Cell)(recoveredValue397)).spr_u00AE_ = recoveredValue427;
                                          ((com.spire.presentation.Cell)(recoveredValue397)).spr_u2046__u2158_((com.spire.presentation.Cell)(recoveredValue391));
                                          int recoveredValue428 = recoveredValue386 + (1);
                                          int recoveredValue429 = (int)(recoveredValue428);
                                          int recoveredValue430 = (int)(recoveredValue428);
                                          recoveredValue386 = recoveredValue429;
                                          recoveredValue387 = recoveredValue430;
                                          continue looprecoveredValue388;
                                       }
                                    }
                                 }
                                 }
                                 int recoveredValue432 = recoveredValue375 + (1);
                                 int recoveredValue433 = (int)(recoveredValue432);
                                 int recoveredValue434 = (int)(recoveredValue432);
                                 recoveredValue375 = recoveredValue433;
                                 recoveredValue376 = recoveredValue434;
                                 continue looprecoveredValue377;
                              }
                           }
                           }
                           return;
                        }
                     } else {
                        com.spire.presentation.Cell recoveredValue436 = ((com.spire.presentation.TableColumn)(recoveredValue256)).get((int)(recoveredValue259));
                        com.spire.presentation.Cell recoveredValue437 = recoveredValue436;
                        int recoveredValue438 = ((com.spire.presentation.Cell)(recoveredValue436)).getColSpan();
                        if (recoveredValue438 <= 1) {
                           int recoveredValue439 = recoveredValue259 + (1);
                           int recoveredValue440 = (int)(recoveredValue258);
                           int recoveredValue441 = (int)(recoveredValue439);
                           int recoveredValue442 = (int)(recoveredValue439);
                           recoveredValue258 = recoveredValue440;
                           recoveredValue259 = recoveredValue441;
                           recoveredValue260 = recoveredValue442;
                           continue looprecoveredValue261;
                        } else {
                           com.spire.presentation.TableColumn recoveredValue443 = ((com.spire.presentation.Cell)(recoveredValue437)).spr_u2155__u2157_();
                           if (((java.lang.Object)(recoveredValue443)) == ((java.lang.Object)(recoveredValue256))) {
                              int recoveredValue444 = recoveredValue259 + (1);
                              int recoveredValue445 = (int)(recoveredValue258);
                              int recoveredValue446 = (int)(recoveredValue444);
                              int recoveredValue447 = (int)(recoveredValue444);
                              recoveredValue258 = recoveredValue445;
                              recoveredValue259 = recoveredValue446;
                              recoveredValue260 = recoveredValue447;
                              continue looprecoveredValue261;
                           } else {
                              int recoveredValue448 = ((com.spire.presentation.Cell)(recoveredValue437)).getFirstColumnIndex();
                              int recoveredValue449 = ((com.spire.presentation.Cell)(recoveredValue437)).getColSpan();
                              int recoveredValue450 = (recoveredValue448 + recoveredValue449);
                              int recoveredValue451 = recoveredValue450;
                              if (recoveredValue254 != recoveredValue451) {
                                 int recoveredValue452 = (int)(recoveredValue451);
                                 int recoveredValue453 = (int)(recoveredValue254);
                                 com.spire.presentation.TableColumn recoveredValue454 = (com.spire.presentation.TableColumn)(recoveredValue256);
                                 int recoveredValue455 = (int)(recoveredValue259);
                                 recoveredValue249 = recoveredValue452;
                                 recoveredValue250 = recoveredValue453;
                                 recoveredValue251 = recoveredValue454;
                                 recoveredValue252 = recoveredValue455;
                                 continue looprecoveredValue253;
                              } else {
                                 int recoveredValue456 = (recoveredValue451 - recoveredValue245);
                                 com.spire.presentation.TableColumn[] recoveredValue457 = new com.spire.presentation.TableColumn[recoveredValue456];
                                 com.spire.presentation.TableColumn[] recoveredValue458 = recoveredValue457;
                                 com.spire.presentation.TableColumn recoveredValue459 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue451));
                                 double recoveredValue460 = ((com.spire.presentation.CellCollection)(recoveredValue459)).spr_u201D_;
                                 com.spire.presentation.TableColumn recoveredValue461 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue245));
                                 double recoveredValue462 = ((com.spire.presentation.CellCollection)(recoveredValue461)).spr_u201D_;
                                 double recoveredValue463 = (recoveredValue460 - recoveredValue462);
                                 double recoveredValue464 = recoveredValue463;
                                 int recoveredValue465 = 0;
                                 int recoveredValue467 = (int)(recoveredValue465);
                                 int recoveredValue468 = (int)(0);
                                 int recoveredValue477;
                                 loopExitrecoveredValue466: {
                           looprecoveredValue469: while (true) {
                                    int recoveredValue470 = recoveredValue458.length;
                                    if (recoveredValue468 >= recoveredValue470) {
                                       recoveredValue477 = (int)(recoveredValue467);
                                       break loopExitrecoveredValue466;
                                    } else {
                                       int recoveredValue472 = (recoveredValue245 + recoveredValue467);
                                       com.spire.presentation.TableColumn recoveredValue473 = ((com.spire.presentation.collections.ColumnList)(this)).get((int)(recoveredValue472));
                                       int recoveredValue474 = recoveredValue467 + (1);
                                       ((java.lang.Object[])(recoveredValue458))[recoveredValue467] = recoveredValue473;
                                       int recoveredValue475 = (int)(recoveredValue474);
                                       int recoveredValue476 = (int)(recoveredValue474);
                                       recoveredValue467 = recoveredValue475;
                                       recoveredValue468 = recoveredValue476;
                                       continue looprecoveredValue469;
                                    }
                                 }
                                 }
                                 int recoveredValue478 = recoveredValue458.length;
                                 com.spire.presentation.TableColumn[] recoveredValue479 = new com.spire.presentation.TableColumn[recoveredValue478];
                                 com.spire.presentation.TableColumn[] recoveredValue480 = recoveredValue479;
                                 com.spire.presentation.TableColumn recoveredValue481 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(arg0));
                                 double recoveredValue482 = ((com.spire.presentation.CellCollection)(recoveredValue481)).spr_u201D_;
                                 double recoveredValue483 = recoveredValue482;
                                 com.spire.presentation.TableColumn recoveredValue484 = recoveredValue458[0];
                                 double recoveredValue485 = ((com.spire.presentation.CellCollection)(recoveredValue484)).spr_u201D_;
                                 double recoveredValue486 = recoveredValue485;
                                 int recoveredValue487 = 0;
                                 int recoveredValue489 = (int)(recoveredValue487);
                                 int recoveredValue490 = (int)(0);
                                 int recoveredValue507;
                                 loopExitrecoveredValue488: {
                           looprecoveredValue491: while (true) {
                                    int recoveredValue492 = recoveredValue458.length;
                                    if (recoveredValue490 >= recoveredValue492) {
                                       recoveredValue507 = (int)(recoveredValue489);
                                       break loopExitrecoveredValue488;
                                    } else {
                                       com.spire.presentation.TableColumn recoveredValue495 = new com.spire.presentation.TableColumn((com.spire.presentation.packages.sprdgca)(recoveredValue1));
                                       ((java.lang.Object[])(recoveredValue480))[recoveredValue489] = recoveredValue495;
                                       com.spire.presentation.TableColumn recoveredValue496 = recoveredValue495;
                                       com.spire.presentation.TableColumn recoveredValue497 = recoveredValue458[recoveredValue489];
                                       double recoveredValue498 = ((com.spire.presentation.CellCollection)(recoveredValue497)).spr_u201D_;
                                       double recoveredValue499 = (recoveredValue483 + recoveredValue498);
                                       double recoveredValue500 = (recoveredValue499 - recoveredValue486);
                                       ((com.spire.presentation.CellCollection)(recoveredValue495)).spr_u201D_ = recoveredValue500;
                                       com.spire.presentation.packages.sprwvn recoveredValue501 = ((com.spire.presentation.CellCollection)(recoveredValue495)).spr_u203C_;
                                       int recoveredValue502 = recoveredValue489 + (1);
                                       com.spire.presentation.packages.sprwvn recoveredValue503 = ((com.spire.presentation.CellCollection)(arg1)).spr_u203C_;
                                       boolean recoveredValue504 = ((com.spire.presentation.packages.sprwvn)(recoveredValue501)).addAll((java.util.Collection)(recoveredValue503));
                                       int recoveredValue505 = (int)(recoveredValue502);
                                       int recoveredValue506 = (int)(recoveredValue502);
                                       recoveredValue489 = recoveredValue505;
                                       recoveredValue490 = recoveredValue506;
                                       continue looprecoveredValue491;
                                    }
                                 }
                                 }
                                 com.spire.presentation.packages.sprwvn recoveredValue508 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u2031_;
                                 ((com.spire.presentation.packages.sprwvn)(recoveredValue508)).spr_u2020__u2510_((int)(arg0), (java.lang.Object[])(recoveredValue480));
                                 int recoveredValue509 = 0;
                                 int recoveredValue511 = (int)(recoveredValue509);
                                 int recoveredValue512 = (int)(0);
                                 int recoveredValue544;
                                 loopExitrecoveredValue510: {
                           looprecoveredValue513: while (true) {
                                    if (recoveredValue512 > recoveredValue23) {
                                       recoveredValue544 = (int)(recoveredValue511);
                                       break loopExitrecoveredValue510;
                                    } else {
                                       com.spire.presentation.Cell recoveredValue515 = ((com.spire.presentation.TableColumn)(arg1)).spr_u322C__u20DD__u3004_((int)(recoveredValue511));
                                       com.spire.presentation.TableRow recoveredValue516 = ((com.spire.presentation.Cell)(recoveredValue515)).spr_u322E__u20DE__u2157_();
                                       com.spire.presentation.TableRow recoveredValue517 = recoveredValue516;
                                       com.spire.presentation.packages.sprwvn recoveredValue518 = ((com.spire.presentation.CellCollection)(recoveredValue516)).spr_u203C_;
                                       java.util.List recoveredValue519 = java.util.Arrays.asList((java.lang.Object[])(recoveredValue458));
                                       boolean recoveredValue520 = ((com.spire.presentation.packages.sprwvn)(recoveredValue518)).addAll((int)(arg0), (java.util.Collection)(recoveredValue519));
                                       int recoveredValue521 = 0;
                                       int recoveredValue522 = (int)(recoveredValue521);
                                       int recoveredValue523 = (int)(recoveredValue521);
                                       looprecoveredValue524: while (true) {
                                          int recoveredValue525 = recoveredValue480.length;
                                          if (recoveredValue523 >= recoveredValue525) {
                                             int recoveredValue526 = recoveredValue511 + (1);
                                             int recoveredValue527 = (int)(recoveredValue526);
                                             int recoveredValue528 = (int)(recoveredValue526);
                                             recoveredValue511 = recoveredValue527;
                                             recoveredValue512 = recoveredValue528;
                                             continue looprecoveredValue513;
                                          } else {
                                             com.spire.presentation.TableColumn recoveredValue529 = recoveredValue480[recoveredValue522];
                                             com.spire.presentation.packages.sprwvn recoveredValue530 = ((com.spire.presentation.CellCollection)(recoveredValue529)).spr_u203C_;
                                             com.spire.presentation.Cell recoveredValue533 = new com.spire.presentation.Cell((com.spire.presentation.TableRow)(recoveredValue517), (com.spire.presentation.TableColumn)((recoveredValue480[recoveredValue522])));
                                             java.lang.Object recoveredValue534 = ((com.spire.presentation.packages.sprwvn)(recoveredValue530)).set((int)(recoveredValue511), (java.lang.Object)(recoveredValue533));
                                             com.spire.presentation.packages.sprwvn recoveredValue535 = ((com.spire.presentation.CellCollection)(recoveredValue517)).spr_u203C_;
                                             int recoveredValue536 = (arg0 + recoveredValue522);
                                             com.spire.presentation.TableColumn recoveredValue537 = recoveredValue480[recoveredValue522];
                                             com.spire.presentation.packages.sprwvn recoveredValue538 = ((com.spire.presentation.CellCollection)(recoveredValue537)).spr_u203C_;
                                             int recoveredValue539 = recoveredValue522 + (1);
                                             java.lang.Object recoveredValue540 = ((com.spire.presentation.packages.sprwvn)(recoveredValue538)).get((int)(recoveredValue511));
                                             java.lang.Object recoveredValue541 = ((com.spire.presentation.packages.sprwvn)(recoveredValue535)).set((int)(recoveredValue536), (java.lang.Object)(recoveredValue540));
                                             int recoveredValue542 = (int)(recoveredValue539);
                                             int recoveredValue543 = (int)(recoveredValue539);
                                             recoveredValue522 = recoveredValue542;
                                             recoveredValue523 = recoveredValue543;
                                             continue looprecoveredValue524;
                                          }
                                       }
                                    }
                                 }
                                 }
                                 int recoveredValue545 = recoveredValue480.length;
                                 int recoveredValue546 = (arg0 + recoveredValue545);
                                 int recoveredValue547 = recoveredValue546;
                                 int recoveredValue549 = (int)(recoveredValue547);
                                 int recoveredValue550 = (int)(recoveredValue546);
                                 int recoveredValue561;
                                 loopExitrecoveredValue548: {
                           looprecoveredValue551: while (true) {
                                    int recoveredValue552 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                    int recoveredValue553 = (recoveredValue552 + 1);
                                    if (recoveredValue550 >= recoveredValue553) {
                                       recoveredValue561 = (int)(recoveredValue549);
                                       break loopExitrecoveredValue548;
                                    } else {
                                       com.spire.presentation.TableColumn recoveredValue555 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue549));
                                       double recoveredValue556 = ((com.spire.presentation.CellCollection)(recoveredValue555)).spr_u201D_;
                                       int recoveredValue557 = recoveredValue549 + (1);
                                       double recoveredValue558 = (recoveredValue556 + recoveredValue464);
                                       ((com.spire.presentation.CellCollection)(recoveredValue555)).spr_u201D_ = recoveredValue558;
                                       int recoveredValue559 = (int)(recoveredValue557);
                                       int recoveredValue560 = (int)(recoveredValue557);
                                       recoveredValue549 = recoveredValue559;
                                       recoveredValue550 = recoveredValue560;
                                       continue looprecoveredValue551;
                                    }
                                 }
                                 }
                                 int recoveredValue562 = 0;
                                 int recoveredValue564 = (int)(recoveredValue562);
                                 int recoveredValue565 = (int)(0);
                                 int recoveredValue624;
                                 loopExitrecoveredValue563: {
                           looprecoveredValue566: while (true) {
                                    int recoveredValue567 = recoveredValue458.length;
                                    if (recoveredValue565 >= recoveredValue567) {
                                       recoveredValue624 = (int)(recoveredValue564);
                                       break loopExitrecoveredValue563;
                                    } else {
                                       com.spire.presentation.TableColumn recoveredValue569 = recoveredValue458[recoveredValue564];
                                       com.spire.presentation.TableColumn recoveredValue570 = recoveredValue569;
                                       com.spire.presentation.TableColumn recoveredValue571 = recoveredValue480[recoveredValue564];
                                       com.spire.presentation.TableColumn recoveredValue572 = recoveredValue571;
                                       int recoveredValue573 = 0;
                                       int recoveredValue575 = (int)(recoveredValue573);
                                       int recoveredValue576 = (int)(0);
                                       int recoveredValue620;
                                       loopExitrecoveredValue574: {
                                 looprecoveredValue577: while (true) {
                                          if (recoveredValue576 > recoveredValue23) {
                                             recoveredValue620 = (int)(recoveredValue575);
                                             break loopExitrecoveredValue574;
                                          } else {
                                             com.spire.presentation.Cell recoveredValue579 = ((com.spire.presentation.TableColumn)(recoveredValue570)).spr_u322C__u20DD__u3004_((int)(recoveredValue575));
                                             com.spire.presentation.Cell recoveredValue580 = recoveredValue579;
                                             com.spire.presentation.Cell recoveredValue581 = ((com.spire.presentation.Cell)(recoveredValue579)).spr_u252C__u2157_();
                                             if (recoveredValue581 != null) {
                                                int recoveredValue582 = recoveredValue575 + (1);
                                                int recoveredValue583 = (int)(recoveredValue582);
                                                int recoveredValue584 = (int)(recoveredValue582);
                                                recoveredValue575 = recoveredValue583;
                                                recoveredValue576 = recoveredValue584;
                                                continue looprecoveredValue577;
                                             } else {
                                                com.spire.presentation.Cell recoveredValue585 = ((com.spire.presentation.TableColumn)(recoveredValue572)).spr_u322C__u20DD__u3004_((int)(recoveredValue575));
                                                com.spire.presentation.Cell recoveredValue586 = recoveredValue585;
                                                int recoveredValue587 = ((com.spire.presentation.Cell)(recoveredValue580)).spr_u2031_;
                                                int recoveredValue588 = (recoveredValue564 + recoveredValue587);
                                                int recoveredValue589 = recoveredValue588;
                                                int recoveredValue590 = ((com.spire.presentation.Cell)(recoveredValue580)).spr_u00AE_;
                                                int recoveredValue591 = (recoveredValue575 + recoveredValue590);
                                                int recoveredValue592 = recoveredValue591;
                                                int recoveredValue593 = recoveredValue564;
                                                int recoveredValue595 = (int)(recoveredValue593);
                                                int recoveredValue596 = (int)(recoveredValue564);
                                                int recoveredValue614;
                                                loopExitrecoveredValue594: {
                                          looprecoveredValue597: while (true) {
                                                   if (recoveredValue596 >= recoveredValue589) {
                                                      recoveredValue614 = (int)(recoveredValue595);
                                                      break loopExitrecoveredValue594;
                                                   } else {
                                                      int recoveredValue599 = recoveredValue575;
                                                      int recoveredValue601 = (int)(recoveredValue599);
                                                      int recoveredValue602 = (int)(recoveredValue575);
                                                      int recoveredValue610;
                                                      loopExitrecoveredValue600: {
                                                looprecoveredValue603: while (true) {
                                                         if (recoveredValue602 >= recoveredValue592) {
                                                            recoveredValue610 = (int)(recoveredValue601);
                                                            break loopExitrecoveredValue600;
                                                         } else {
                                                            com.spire.presentation.TableColumn recoveredValue605 = recoveredValue480[recoveredValue595];
                                                            int recoveredValue606 = recoveredValue601 + (1);
                                                            com.spire.presentation.Cell recoveredValue607 = ((com.spire.presentation.TableColumn)(recoveredValue605)).spr_u322C__u20DD__u3004_((int)(recoveredValue601));
                                                            ((com.spire.presentation.Cell)(recoveredValue607)).spr_u2042_ = recoveredValue586;
                                                            int recoveredValue608 = (int)(recoveredValue606);
                                                            int recoveredValue609 = (int)(recoveredValue606);
                                                            recoveredValue601 = recoveredValue608;
                                                            recoveredValue602 = recoveredValue609;
                                                            continue looprecoveredValue603;
                                                         }
                                                      }
                                                      }
                                                      int recoveredValue611 = recoveredValue595 + (1);
                                                      int recoveredValue612 = (int)(recoveredValue611);
                                                      int recoveredValue613 = (int)(recoveredValue611);
                                                      recoveredValue595 = recoveredValue612;
                                                      recoveredValue596 = recoveredValue613;
                                                      continue looprecoveredValue597;
                                                   }
                                                }
                                                }
                                                ((com.spire.presentation.Cell)(recoveredValue586)).spr_u2042_ = null;
                                                int recoveredValue615 = ((com.spire.presentation.Cell)(recoveredValue580)).spr_u2031_;
                                                ((com.spire.presentation.Cell)(recoveredValue586)).spr_u2031_ = recoveredValue615;
                                                int recoveredValue616 = ((com.spire.presentation.Cell)(recoveredValue580)).spr_u00AE_;
                                                ((com.spire.presentation.Cell)(recoveredValue586)).spr_u00AE_ = recoveredValue616;
                                                ((com.spire.presentation.Cell)(recoveredValue586)).spr_u2046__u2158_((com.spire.presentation.Cell)(recoveredValue580));
                                                int recoveredValue617 = recoveredValue575 + (1);
                                                int recoveredValue618 = (int)(recoveredValue617);
                                                int recoveredValue619 = (int)(recoveredValue617);
                                                recoveredValue575 = recoveredValue618;
                                                recoveredValue576 = recoveredValue619;
                                                continue looprecoveredValue577;
                                             }
                                          }
                                       }
                                       }
                                       int recoveredValue621 = recoveredValue564 + (1);
                                       int recoveredValue622 = (int)(recoveredValue621);
                                       int recoveredValue623 = (int)(recoveredValue621);
                                       recoveredValue564 = recoveredValue622;
                                       recoveredValue565 = recoveredValue623;
                                       continue looprecoveredValue566;
                                    }
                                 }
                                 }
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue625 = (arg0 - 1);
            com.spire.presentation.TableColumn recoveredValue626 = ((com.spire.presentation.collections.ColumnList)(this)).get((int)(recoveredValue625));
            com.spire.presentation.TableColumn recoveredValue627 = recoveredValue626;
            int recoveredValue628 = 0;
            com.spire.presentation.packages.sprwvn recoveredValue629 = ((com.spire.presentation.CellCollection)(recoveredValue627)).spr_u203C_;
            int recoveredValue630 = ((com.spire.presentation.packages.sprwvn)(recoveredValue629)).size();
            int recoveredValue631 = (recoveredValue630 - 1);
            int recoveredValue632 = recoveredValue631;
            int recoveredValue633 = (int)(recoveredValue628);
            int recoveredValue634 = (int)(recoveredValue628);
            looprecoveredValue635: while (true) {
               if (recoveredValue634 >= recoveredValue632) {
                  com.spire.presentation.Cell recoveredValue636 = ((com.spire.presentation.TableColumn)(arg1)).spr_u322C__u20DD__u3004_((int)(0));
                  int recoveredValue637 = ((com.spire.presentation.Cell)(recoveredValue636)).getFirstColumnIndex();
                  int recoveredValue638 = recoveredValue637;
                  int recoveredValue639 = (recoveredValue637 + 1);
                  int recoveredValue640 = recoveredValue639;
                  int recoveredValue641 = ((com.spire.presentation.TableColumn)(arg1)).getCount();
                  int recoveredValue642 = recoveredValue641;
                  if ((arg2 ? 1 : 0) == 0) {
                     int recoveredValue643 = 0;
                     int recoveredValue645 = (int)(recoveredValue643);
                     int recoveredValue646 = (int)(0);
                     int recoveredValue659;
                     loopExitrecoveredValue644: {
               looprecoveredValue647: while (true) {
                        if (recoveredValue646 >= recoveredValue642) {
                           recoveredValue659 = (int)(recoveredValue645);
                           break loopExitrecoveredValue644;
                        } else {
                           com.spire.presentation.Cell recoveredValue649 = ((com.spire.presentation.TableColumn)(arg1)).get((int)(recoveredValue645));
                           com.spire.presentation.Cell recoveredValue650 = recoveredValue649;
                           int recoveredValue651 = ((com.spire.presentation.Cell)(recoveredValue649)).getColSpan();
                           if (!(recoveredValue651 <= 1)) {
                              com.spire.presentation.DocumentEditException recoveredValue655 = new com.spire.presentation.DocumentEditException((java.lang.String)((com.spire.presentation.packages.sprimz.spr_u2156__u201C_((java.lang.String)(("E\u007fjv&usnusb\u007f&yivswh4"))))));
                              throw recoveredValue655;
                           }
                           int recoveredValue656 = recoveredValue645 + (1);
                           int recoveredValue657 = (int)(recoveredValue656);
                           int recoveredValue658 = (int)(recoveredValue656);
                           recoveredValue645 = recoveredValue657;
                           recoveredValue646 = recoveredValue658;
                           continue looprecoveredValue647;
                        }
                     }
                     }
                     int recoveredValue660 = (recoveredValue640 - recoveredValue638);
                     com.spire.presentation.TableColumn[] recoveredValue661 = new com.spire.presentation.TableColumn[recoveredValue660];
                     com.spire.presentation.TableColumn[] recoveredValue662 = recoveredValue661;
                     com.spire.presentation.TableColumn recoveredValue663 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue640));
                     double recoveredValue664 = ((com.spire.presentation.CellCollection)(recoveredValue663)).spr_u201D_;
                     com.spire.presentation.TableColumn recoveredValue665 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue638));
                     double recoveredValue666 = ((com.spire.presentation.CellCollection)(recoveredValue665)).spr_u201D_;
                     double recoveredValue667 = (recoveredValue664 - recoveredValue666);
                     double recoveredValue668 = recoveredValue667;
                     int recoveredValue669 = 0;
                     int recoveredValue671 = (int)(recoveredValue669);
                     int recoveredValue672 = (int)(0);
                     int recoveredValue681;
                     loopExitrecoveredValue670: {
               looprecoveredValue673: while (true) {
                        int recoveredValue674 = recoveredValue662.length;
                        if (recoveredValue672 >= recoveredValue674) {
                           recoveredValue681 = (int)(recoveredValue671);
                           break loopExitrecoveredValue670;
                        } else {
                           int recoveredValue676 = (recoveredValue638 + recoveredValue671);
                           com.spire.presentation.TableColumn recoveredValue677 = ((com.spire.presentation.collections.ColumnList)(this)).get((int)(recoveredValue676));
                           int recoveredValue678 = recoveredValue671 + (1);
                           ((java.lang.Object[])(recoveredValue662))[recoveredValue671] = recoveredValue677;
                           int recoveredValue679 = (int)(recoveredValue678);
                           int recoveredValue680 = (int)(recoveredValue678);
                           recoveredValue671 = recoveredValue679;
                           recoveredValue672 = recoveredValue680;
                           continue looprecoveredValue673;
                        }
                     }
                     }
                     int recoveredValue682 = recoveredValue662.length;
                     com.spire.presentation.TableColumn[] recoveredValue683 = new com.spire.presentation.TableColumn[recoveredValue682];
                     com.spire.presentation.TableColumn[] recoveredValue684 = recoveredValue683;
                     com.spire.presentation.TableColumn recoveredValue685 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(arg0));
                     double recoveredValue686 = ((com.spire.presentation.CellCollection)(recoveredValue685)).spr_u201D_;
                     double recoveredValue687 = recoveredValue686;
                     com.spire.presentation.TableColumn recoveredValue688 = recoveredValue662[0];
                     double recoveredValue689 = ((com.spire.presentation.CellCollection)(recoveredValue688)).spr_u201D_;
                     double recoveredValue690 = recoveredValue689;
                     int recoveredValue691 = 0;
                     int recoveredValue693 = (int)(recoveredValue691);
                     int recoveredValue694 = (int)(0);
                     int recoveredValue711;
                     loopExitrecoveredValue692: {
               looprecoveredValue695: while (true) {
                        int recoveredValue696 = recoveredValue662.length;
                        if (recoveredValue694 >= recoveredValue696) {
                           recoveredValue711 = (int)(recoveredValue693);
                           break loopExitrecoveredValue692;
                        } else {
                           com.spire.presentation.TableColumn recoveredValue699 = new com.spire.presentation.TableColumn((com.spire.presentation.packages.sprdgca)(recoveredValue1));
                           ((java.lang.Object[])(recoveredValue684))[recoveredValue693] = recoveredValue699;
                           com.spire.presentation.TableColumn recoveredValue700 = recoveredValue699;
                           com.spire.presentation.TableColumn recoveredValue701 = recoveredValue662[recoveredValue693];
                           double recoveredValue702 = ((com.spire.presentation.CellCollection)(recoveredValue701)).spr_u201D_;
                           double recoveredValue703 = (recoveredValue687 + recoveredValue702);
                           double recoveredValue704 = (recoveredValue703 - recoveredValue690);
                           ((com.spire.presentation.CellCollection)(recoveredValue699)).spr_u201D_ = recoveredValue704;
                           com.spire.presentation.packages.sprwvn recoveredValue705 = ((com.spire.presentation.CellCollection)(recoveredValue699)).spr_u203C_;
                           int recoveredValue706 = recoveredValue693 + (1);
                           com.spire.presentation.packages.sprwvn recoveredValue707 = ((com.spire.presentation.CellCollection)(arg1)).spr_u203C_;
                           boolean recoveredValue708 = ((com.spire.presentation.packages.sprwvn)(recoveredValue705)).addAll((java.util.Collection)(recoveredValue707));
                           int recoveredValue709 = (int)(recoveredValue706);
                           int recoveredValue710 = (int)(recoveredValue706);
                           recoveredValue693 = recoveredValue709;
                           recoveredValue694 = recoveredValue710;
                           continue looprecoveredValue695;
                        }
                     }
                     }
                     com.spire.presentation.packages.sprwvn recoveredValue712 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u2031_;
                     ((com.spire.presentation.packages.sprwvn)(recoveredValue712)).spr_u2020__u2510_((int)(arg0), (java.lang.Object[])(recoveredValue684));
                     int recoveredValue713 = 0;
                     int recoveredValue715 = (int)(recoveredValue713);
                     int recoveredValue716 = (int)(0);
                     int recoveredValue748;
                     loopExitrecoveredValue714: {
               looprecoveredValue717: while (true) {
                        if (recoveredValue716 > recoveredValue642) {
                           recoveredValue748 = (int)(recoveredValue715);
                           break loopExitrecoveredValue714;
                        } else {
                           com.spire.presentation.Cell recoveredValue719 = ((com.spire.presentation.TableColumn)(arg1)).spr_u322C__u20DD__u3004_((int)(recoveredValue715));
                           com.spire.presentation.TableRow recoveredValue720 = ((com.spire.presentation.Cell)(recoveredValue719)).spr_u322E__u20DE__u2157_();
                           com.spire.presentation.TableRow recoveredValue721 = recoveredValue720;
                           com.spire.presentation.packages.sprwvn recoveredValue722 = ((com.spire.presentation.CellCollection)(recoveredValue720)).spr_u203C_;
                           java.util.List recoveredValue723 = java.util.Arrays.asList((java.lang.Object[])(recoveredValue662));
                           boolean recoveredValue724 = ((com.spire.presentation.packages.sprwvn)(recoveredValue722)).addAll((int)(arg0), (java.util.Collection)(recoveredValue723));
                           int recoveredValue725 = 0;
                           int recoveredValue726 = (int)(recoveredValue725);
                           int recoveredValue727 = (int)(recoveredValue725);
                           looprecoveredValue728: while (true) {
                              int recoveredValue729 = recoveredValue684.length;
                              if (recoveredValue727 >= recoveredValue729) {
                                 int recoveredValue730 = recoveredValue715 + (1);
                                 int recoveredValue731 = (int)(recoveredValue730);
                                 int recoveredValue732 = (int)(recoveredValue730);
                                 recoveredValue715 = recoveredValue731;
                                 recoveredValue716 = recoveredValue732;
                                 continue looprecoveredValue717;
                              } else {
                                 com.spire.presentation.TableColumn recoveredValue733 = recoveredValue684[recoveredValue726];
                                 com.spire.presentation.packages.sprwvn recoveredValue734 = ((com.spire.presentation.CellCollection)(recoveredValue733)).spr_u203C_;
                                 com.spire.presentation.Cell recoveredValue737 = new com.spire.presentation.Cell((com.spire.presentation.TableRow)(recoveredValue721), (com.spire.presentation.TableColumn)((recoveredValue684[recoveredValue726])));
                                 java.lang.Object recoveredValue738 = ((com.spire.presentation.packages.sprwvn)(recoveredValue734)).set((int)(recoveredValue715), (java.lang.Object)(recoveredValue737));
                                 com.spire.presentation.packages.sprwvn recoveredValue739 = ((com.spire.presentation.CellCollection)(recoveredValue721)).spr_u203C_;
                                 int recoveredValue740 = (arg0 + recoveredValue726);
                                 com.spire.presentation.TableColumn recoveredValue741 = recoveredValue684[recoveredValue726];
                                 com.spire.presentation.packages.sprwvn recoveredValue742 = ((com.spire.presentation.CellCollection)(recoveredValue741)).spr_u203C_;
                                 int recoveredValue743 = recoveredValue726 + (1);
                                 java.lang.Object recoveredValue744 = ((com.spire.presentation.packages.sprwvn)(recoveredValue742)).get((int)(recoveredValue715));
                                 java.lang.Object recoveredValue745 = ((com.spire.presentation.packages.sprwvn)(recoveredValue739)).set((int)(recoveredValue740), (java.lang.Object)(recoveredValue744));
                                 int recoveredValue746 = (int)(recoveredValue743);
                                 int recoveredValue747 = (int)(recoveredValue743);
                                 recoveredValue726 = recoveredValue746;
                                 recoveredValue727 = recoveredValue747;
                                 continue looprecoveredValue728;
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue749 = recoveredValue684.length;
                     int recoveredValue750 = (arg0 + recoveredValue749);
                     int recoveredValue751 = recoveredValue750;
                     int recoveredValue753 = (int)(recoveredValue751);
                     int recoveredValue754 = (int)(recoveredValue750);
                     int recoveredValue765;
                     loopExitrecoveredValue752: {
               looprecoveredValue755: while (true) {
                        int recoveredValue756 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                        int recoveredValue757 = (recoveredValue756 + 1);
                        if (recoveredValue754 >= recoveredValue757) {
                           recoveredValue765 = (int)(recoveredValue753);
                           break loopExitrecoveredValue752;
                        } else {
                           com.spire.presentation.TableColumn recoveredValue759 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue753));
                           double recoveredValue760 = ((com.spire.presentation.CellCollection)(recoveredValue759)).spr_u201D_;
                           int recoveredValue761 = recoveredValue753 + (1);
                           double recoveredValue762 = (recoveredValue760 + recoveredValue668);
                           ((com.spire.presentation.CellCollection)(recoveredValue759)).spr_u201D_ = recoveredValue762;
                           int recoveredValue763 = (int)(recoveredValue761);
                           int recoveredValue764 = (int)(recoveredValue761);
                           recoveredValue753 = recoveredValue763;
                           recoveredValue754 = recoveredValue764;
                           continue looprecoveredValue755;
                        }
                     }
                     }
                     int recoveredValue766 = 0;
                     int recoveredValue768 = (int)(recoveredValue766);
                     int recoveredValue769 = (int)(0);
                     int recoveredValue828;
                     loopExitrecoveredValue767: {
               looprecoveredValue770: while (true) {
                        int recoveredValue771 = recoveredValue662.length;
                        if (recoveredValue769 >= recoveredValue771) {
                           recoveredValue828 = (int)(recoveredValue768);
                           break loopExitrecoveredValue767;
                        } else {
                           com.spire.presentation.TableColumn recoveredValue773 = recoveredValue662[recoveredValue768];
                           com.spire.presentation.TableColumn recoveredValue774 = recoveredValue773;
                           com.spire.presentation.TableColumn recoveredValue775 = recoveredValue684[recoveredValue768];
                           com.spire.presentation.TableColumn recoveredValue776 = recoveredValue775;
                           int recoveredValue777 = 0;
                           int recoveredValue779 = (int)(recoveredValue777);
                           int recoveredValue780 = (int)(0);
                           int recoveredValue824;
                           loopExitrecoveredValue778: {
                     looprecoveredValue781: while (true) {
                              if (recoveredValue780 > recoveredValue642) {
                                 recoveredValue824 = (int)(recoveredValue779);
                                 break loopExitrecoveredValue778;
                              } else {
                                 com.spire.presentation.Cell recoveredValue783 = ((com.spire.presentation.TableColumn)(recoveredValue774)).spr_u322C__u20DD__u3004_((int)(recoveredValue779));
                                 com.spire.presentation.Cell recoveredValue784 = recoveredValue783;
                                 com.spire.presentation.Cell recoveredValue785 = ((com.spire.presentation.Cell)(recoveredValue783)).spr_u252C__u2157_();
                                 if (recoveredValue785 != null) {
                                    int recoveredValue786 = recoveredValue779 + (1);
                                    int recoveredValue787 = (int)(recoveredValue786);
                                    int recoveredValue788 = (int)(recoveredValue786);
                                    recoveredValue779 = recoveredValue787;
                                    recoveredValue780 = recoveredValue788;
                                    continue looprecoveredValue781;
                                 } else {
                                    com.spire.presentation.Cell recoveredValue789 = ((com.spire.presentation.TableColumn)(recoveredValue776)).spr_u322C__u20DD__u3004_((int)(recoveredValue779));
                                    com.spire.presentation.Cell recoveredValue790 = recoveredValue789;
                                    int recoveredValue791 = ((com.spire.presentation.Cell)(recoveredValue784)).spr_u2031_;
                                    int recoveredValue792 = (recoveredValue768 + recoveredValue791);
                                    int recoveredValue793 = recoveredValue792;
                                    int recoveredValue794 = ((com.spire.presentation.Cell)(recoveredValue784)).spr_u00AE_;
                                    int recoveredValue795 = (recoveredValue779 + recoveredValue794);
                                    int recoveredValue796 = recoveredValue795;
                                    int recoveredValue797 = recoveredValue768;
                                    int recoveredValue799 = (int)(recoveredValue797);
                                    int recoveredValue800 = (int)(recoveredValue768);
                                    int recoveredValue818;
                                    loopExitrecoveredValue798: {
                              looprecoveredValue801: while (true) {
                                       if (recoveredValue800 >= recoveredValue793) {
                                          recoveredValue818 = (int)(recoveredValue799);
                                          break loopExitrecoveredValue798;
                                       } else {
                                          int recoveredValue803 = recoveredValue779;
                                          int recoveredValue805 = (int)(recoveredValue803);
                                          int recoveredValue806 = (int)(recoveredValue779);
                                          int recoveredValue814;
                                          loopExitrecoveredValue804: {
                                    looprecoveredValue807: while (true) {
                                             if (recoveredValue806 >= recoveredValue796) {
                                                recoveredValue814 = (int)(recoveredValue805);
                                                break loopExitrecoveredValue804;
                                             } else {
                                                com.spire.presentation.TableColumn recoveredValue809 = recoveredValue684[recoveredValue799];
                                                int recoveredValue810 = recoveredValue805 + (1);
                                                com.spire.presentation.Cell recoveredValue811 = ((com.spire.presentation.TableColumn)(recoveredValue809)).spr_u322C__u20DD__u3004_((int)(recoveredValue805));
                                                ((com.spire.presentation.Cell)(recoveredValue811)).spr_u2042_ = recoveredValue790;
                                                int recoveredValue812 = (int)(recoveredValue810);
                                                int recoveredValue813 = (int)(recoveredValue810);
                                                recoveredValue805 = recoveredValue812;
                                                recoveredValue806 = recoveredValue813;
                                                continue looprecoveredValue807;
                                             }
                                          }
                                          }
                                          int recoveredValue815 = recoveredValue799 + (1);
                                          int recoveredValue816 = (int)(recoveredValue815);
                                          int recoveredValue817 = (int)(recoveredValue815);
                                          recoveredValue799 = recoveredValue816;
                                          recoveredValue800 = recoveredValue817;
                                          continue looprecoveredValue801;
                                       }
                                    }
                                    }
                                    ((com.spire.presentation.Cell)(recoveredValue790)).spr_u2042_ = null;
                                    int recoveredValue819 = ((com.spire.presentation.Cell)(recoveredValue784)).spr_u2031_;
                                    ((com.spire.presentation.Cell)(recoveredValue790)).spr_u2031_ = recoveredValue819;
                                    int recoveredValue820 = ((com.spire.presentation.Cell)(recoveredValue784)).spr_u00AE_;
                                    ((com.spire.presentation.Cell)(recoveredValue790)).spr_u00AE_ = recoveredValue820;
                                    ((com.spire.presentation.Cell)(recoveredValue790)).spr_u2046__u2158_((com.spire.presentation.Cell)(recoveredValue784));
                                    int recoveredValue821 = recoveredValue779 + (1);
                                    int recoveredValue822 = (int)(recoveredValue821);
                                    int recoveredValue823 = (int)(recoveredValue821);
                                    recoveredValue779 = recoveredValue822;
                                    recoveredValue780 = recoveredValue823;
                                    continue looprecoveredValue781;
                                 }
                              }
                           }
                           }
                           int recoveredValue825 = recoveredValue768 + (1);
                           int recoveredValue826 = (int)(recoveredValue825);
                           int recoveredValue827 = (int)(recoveredValue825);
                           recoveredValue768 = recoveredValue826;
                           recoveredValue769 = recoveredValue827;
                           continue looprecoveredValue770;
                        }
                     }
                     }
                     return;
                  } else {
                     int recoveredValue830 = (int)(recoveredValue638);
                     int recoveredValue864;
                     int recoveredValue865;
                     com.spire.presentation.TableColumn recoveredValue866;
                     int recoveredValue867;
                     loopExitrecoveredValue829: {
               looprecoveredValue831: while (true) {
                        int recoveredValue832 = recoveredValue830;
                        com.spire.presentation.TableColumn recoveredValue833 = ((com.spire.presentation.collections.ColumnList)(this)).get((int)(recoveredValue830));
                        com.spire.presentation.TableColumn recoveredValue834 = recoveredValue833;
                        int recoveredValue835 = 0;
                        int recoveredValue836 = (int)(recoveredValue830);
                        int recoveredValue837 = (int)(recoveredValue835);
                        int recoveredValue838 = (int)(0);
                        looprecoveredValue839: while (true) {
                           int recoveredValue840 = ((com.spire.presentation.TableColumn)(recoveredValue834)).getCount();
                           if (recoveredValue838 >= recoveredValue840) {
                              if (recoveredValue832 != recoveredValue836) {
                                 int recoveredValue841 = (int)(recoveredValue836);
                                 recoveredValue830 = recoveredValue841;
                                 continue looprecoveredValue831;
                              } else {
                                 recoveredValue864 = (int)(recoveredValue836);
               recoveredValue865 = (int)(recoveredValue832);
               recoveredValue866 = (com.spire.presentation.TableColumn)(recoveredValue834);
               recoveredValue867 = (int)(recoveredValue837);
                                 break loopExitrecoveredValue829;
                              }
                           } else {
                              com.spire.presentation.Cell recoveredValue843 = ((com.spire.presentation.TableColumn)(recoveredValue834)).get((int)(recoveredValue837));
                              com.spire.presentation.Cell recoveredValue844 = recoveredValue843;
                              int recoveredValue845 = ((com.spire.presentation.Cell)(recoveredValue843)).getColSpan();
                              if (recoveredValue845 <= 1) {
                                 int recoveredValue846 = recoveredValue837 + (1);
                                 int recoveredValue847 = (int)(recoveredValue836);
                                 int recoveredValue848 = (int)(recoveredValue846);
                                 int recoveredValue849 = (int)(recoveredValue846);
                                 recoveredValue836 = recoveredValue847;
                                 recoveredValue837 = recoveredValue848;
                                 recoveredValue838 = recoveredValue849;
                                 continue looprecoveredValue839;
                              } else {
                                 com.spire.presentation.TableColumn recoveredValue850 = ((com.spire.presentation.Cell)(recoveredValue844)).spr_u2155__u2157_();
                                 if (((java.lang.Object)(recoveredValue850)) == ((java.lang.Object)(recoveredValue834))) {
                                    int recoveredValue851 = recoveredValue837 + (1);
                                    int recoveredValue852 = (int)(recoveredValue836);
                                    int recoveredValue853 = (int)(recoveredValue851);
                                    int recoveredValue854 = (int)(recoveredValue851);
                                    recoveredValue836 = recoveredValue852;
                                    recoveredValue837 = recoveredValue853;
                                    recoveredValue838 = recoveredValue854;
                                    continue looprecoveredValue839;
                                 } else {
                                    int recoveredValue855 = ((com.spire.presentation.Cell)(recoveredValue844)).getFirstColumnIndex();
                                    int recoveredValue856 = recoveredValue855;
                                    if (recoveredValue855 >= recoveredValue836) {
                                       int recoveredValue857 = recoveredValue837 + (1);
                                       int recoveredValue858 = (int)(recoveredValue836);
                                       int recoveredValue859 = (int)(recoveredValue857);
                                       int recoveredValue860 = (int)(recoveredValue857);
                                       recoveredValue836 = recoveredValue858;
                                       recoveredValue837 = recoveredValue859;
                                       recoveredValue838 = recoveredValue860;
                                       continue looprecoveredValue839;
                                    } else {
                                       int recoveredValue861 = recoveredValue856;
                                       if (recoveredValue832 != recoveredValue861) {
                                          int recoveredValue862 = (int)(recoveredValue861);
                                          recoveredValue830 = recoveredValue862;
                                          continue looprecoveredValue831;
                                       } else {
                                          recoveredValue864 = (int)(recoveredValue861);
               recoveredValue865 = (int)(recoveredValue832);
               recoveredValue866 = (com.spire.presentation.TableColumn)(recoveredValue834);
               recoveredValue867 = (int)(recoveredValue837);
                                          break loopExitrecoveredValue829;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue868 = (int)(recoveredValue640);
                     int recoveredValue869 = (int)(recoveredValue865);
                     com.spire.presentation.TableColumn recoveredValue870 = (com.spire.presentation.TableColumn)(recoveredValue866);
                     int recoveredValue871 = (int)(recoveredValue867);
                     looprecoveredValue872: while (true) {
                        int recoveredValue873 = recoveredValue868;
                        com.spire.presentation.TableColumn recoveredValue874 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue868));
                        com.spire.presentation.TableColumn recoveredValue875 = recoveredValue874;
                        int recoveredValue876 = 0;
                        int recoveredValue877 = (int)(recoveredValue868);
                        int recoveredValue878 = (int)(recoveredValue876);
                        int recoveredValue879 = (int)(0);
                        looprecoveredValue880: while (true) {
                           int recoveredValue881 = ((com.spire.presentation.TableColumn)(recoveredValue875)).getCount();
                           if (recoveredValue879 >= recoveredValue881) {
                              if (recoveredValue873 != recoveredValue877) {
                                 int recoveredValue882 = (int)(recoveredValue877);
                                 int recoveredValue883 = (int)(recoveredValue873);
                                 com.spire.presentation.TableColumn recoveredValue884 = (com.spire.presentation.TableColumn)(recoveredValue875);
                                 int recoveredValue885 = (int)(recoveredValue878);
                                 recoveredValue868 = recoveredValue882;
                                 recoveredValue869 = recoveredValue883;
                                 recoveredValue870 = recoveredValue884;
                                 recoveredValue871 = recoveredValue885;
                                 continue looprecoveredValue872;
                              } else {
                                 int recoveredValue886 = (recoveredValue877 - recoveredValue864);
                                 com.spire.presentation.TableColumn[] recoveredValue887 = new com.spire.presentation.TableColumn[recoveredValue886];
                                 com.spire.presentation.TableColumn[] recoveredValue888 = recoveredValue887;
                                 com.spire.presentation.TableColumn recoveredValue889 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue877));
                                 double recoveredValue890 = ((com.spire.presentation.CellCollection)(recoveredValue889)).spr_u201D_;
                                 com.spire.presentation.TableColumn recoveredValue891 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue864));
                                 double recoveredValue892 = ((com.spire.presentation.CellCollection)(recoveredValue891)).spr_u201D_;
                                 double recoveredValue893 = (recoveredValue890 - recoveredValue892);
                                 double recoveredValue894 = recoveredValue893;
                                 int recoveredValue895 = 0;
                                 int recoveredValue897 = (int)(recoveredValue895);
                                 int recoveredValue898 = (int)(0);
                                 int recoveredValue907;
                                 loopExitrecoveredValue896: {
                           looprecoveredValue899: while (true) {
                                    int recoveredValue900 = recoveredValue888.length;
                                    if (recoveredValue898 >= recoveredValue900) {
                                       recoveredValue907 = (int)(recoveredValue897);
                                       break loopExitrecoveredValue896;
                                    } else {
                                       int recoveredValue902 = (recoveredValue864 + recoveredValue897);
                                       com.spire.presentation.TableColumn recoveredValue903 = ((com.spire.presentation.collections.ColumnList)(this)).get((int)(recoveredValue902));
                                       int recoveredValue904 = recoveredValue897 + (1);
                                       ((java.lang.Object[])(recoveredValue888))[recoveredValue897] = recoveredValue903;
                                       int recoveredValue905 = (int)(recoveredValue904);
                                       int recoveredValue906 = (int)(recoveredValue904);
                                       recoveredValue897 = recoveredValue905;
                                       recoveredValue898 = recoveredValue906;
                                       continue looprecoveredValue899;
                                    }
                                 }
                                 }
                                 int recoveredValue908 = recoveredValue888.length;
                                 com.spire.presentation.TableColumn[] recoveredValue909 = new com.spire.presentation.TableColumn[recoveredValue908];
                                 com.spire.presentation.TableColumn[] recoveredValue910 = recoveredValue909;
                                 com.spire.presentation.TableColumn recoveredValue911 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(arg0));
                                 double recoveredValue912 = ((com.spire.presentation.CellCollection)(recoveredValue911)).spr_u201D_;
                                 double recoveredValue913 = recoveredValue912;
                                 com.spire.presentation.TableColumn recoveredValue914 = recoveredValue888[0];
                                 double recoveredValue915 = ((com.spire.presentation.CellCollection)(recoveredValue914)).spr_u201D_;
                                 double recoveredValue916 = recoveredValue915;
                                 int recoveredValue917 = 0;
                                 int recoveredValue919 = (int)(recoveredValue917);
                                 int recoveredValue920 = (int)(0);
                                 int recoveredValue937;
                                 loopExitrecoveredValue918: {
                           looprecoveredValue921: while (true) {
                                    int recoveredValue922 = recoveredValue888.length;
                                    if (recoveredValue920 >= recoveredValue922) {
                                       recoveredValue937 = (int)(recoveredValue919);
                                       break loopExitrecoveredValue918;
                                    } else {
                                       com.spire.presentation.TableColumn recoveredValue925 = new com.spire.presentation.TableColumn((com.spire.presentation.packages.sprdgca)(recoveredValue1));
                                       ((java.lang.Object[])(recoveredValue910))[recoveredValue919] = recoveredValue925;
                                       com.spire.presentation.TableColumn recoveredValue926 = recoveredValue925;
                                       com.spire.presentation.TableColumn recoveredValue927 = recoveredValue888[recoveredValue919];
                                       double recoveredValue928 = ((com.spire.presentation.CellCollection)(recoveredValue927)).spr_u201D_;
                                       double recoveredValue929 = (recoveredValue913 + recoveredValue928);
                                       double recoveredValue930 = (recoveredValue929 - recoveredValue916);
                                       ((com.spire.presentation.CellCollection)(recoveredValue925)).spr_u201D_ = recoveredValue930;
                                       com.spire.presentation.packages.sprwvn recoveredValue931 = ((com.spire.presentation.CellCollection)(recoveredValue925)).spr_u203C_;
                                       int recoveredValue932 = recoveredValue919 + (1);
                                       com.spire.presentation.packages.sprwvn recoveredValue933 = ((com.spire.presentation.CellCollection)(arg1)).spr_u203C_;
                                       boolean recoveredValue934 = ((com.spire.presentation.packages.sprwvn)(recoveredValue931)).addAll((java.util.Collection)(recoveredValue933));
                                       int recoveredValue935 = (int)(recoveredValue932);
                                       int recoveredValue936 = (int)(recoveredValue932);
                                       recoveredValue919 = recoveredValue935;
                                       recoveredValue920 = recoveredValue936;
                                       continue looprecoveredValue921;
                                    }
                                 }
                                 }
                                 com.spire.presentation.packages.sprwvn recoveredValue938 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u2031_;
                                 ((com.spire.presentation.packages.sprwvn)(recoveredValue938)).spr_u2020__u2510_((int)(arg0), (java.lang.Object[])(recoveredValue910));
                                 int recoveredValue939 = 0;
                                 int recoveredValue941 = (int)(recoveredValue939);
                                 int recoveredValue942 = (int)(0);
                                 int recoveredValue974;
                                 loopExitrecoveredValue940: {
                           looprecoveredValue943: while (true) {
                                    if (recoveredValue942 > recoveredValue642) {
                                       recoveredValue974 = (int)(recoveredValue941);
                                       break loopExitrecoveredValue940;
                                    } else {
                                       com.spire.presentation.Cell recoveredValue945 = ((com.spire.presentation.TableColumn)(arg1)).spr_u322C__u20DD__u3004_((int)(recoveredValue941));
                                       com.spire.presentation.TableRow recoveredValue946 = ((com.spire.presentation.Cell)(recoveredValue945)).spr_u322E__u20DE__u2157_();
                                       com.spire.presentation.TableRow recoveredValue947 = recoveredValue946;
                                       com.spire.presentation.packages.sprwvn recoveredValue948 = ((com.spire.presentation.CellCollection)(recoveredValue946)).spr_u203C_;
                                       java.util.List recoveredValue949 = java.util.Arrays.asList((java.lang.Object[])(recoveredValue888));
                                       boolean recoveredValue950 = ((com.spire.presentation.packages.sprwvn)(recoveredValue948)).addAll((int)(arg0), (java.util.Collection)(recoveredValue949));
                                       int recoveredValue951 = 0;
                                       int recoveredValue952 = (int)(recoveredValue951);
                                       int recoveredValue953 = (int)(recoveredValue951);
                                       looprecoveredValue954: while (true) {
                                          int recoveredValue955 = recoveredValue910.length;
                                          if (recoveredValue953 >= recoveredValue955) {
                                             int recoveredValue956 = recoveredValue941 + (1);
                                             int recoveredValue957 = (int)(recoveredValue956);
                                             int recoveredValue958 = (int)(recoveredValue956);
                                             recoveredValue941 = recoveredValue957;
                                             recoveredValue942 = recoveredValue958;
                                             continue looprecoveredValue943;
                                          } else {
                                             com.spire.presentation.TableColumn recoveredValue959 = recoveredValue910[recoveredValue952];
                                             com.spire.presentation.packages.sprwvn recoveredValue960 = ((com.spire.presentation.CellCollection)(recoveredValue959)).spr_u203C_;
                                             com.spire.presentation.Cell recoveredValue963 = new com.spire.presentation.Cell((com.spire.presentation.TableRow)(recoveredValue947), (com.spire.presentation.TableColumn)((recoveredValue910[recoveredValue952])));
                                             java.lang.Object recoveredValue964 = ((com.spire.presentation.packages.sprwvn)(recoveredValue960)).set((int)(recoveredValue941), (java.lang.Object)(recoveredValue963));
                                             com.spire.presentation.packages.sprwvn recoveredValue965 = ((com.spire.presentation.CellCollection)(recoveredValue947)).spr_u203C_;
                                             int recoveredValue966 = (arg0 + recoveredValue952);
                                             com.spire.presentation.TableColumn recoveredValue967 = recoveredValue910[recoveredValue952];
                                             com.spire.presentation.packages.sprwvn recoveredValue968 = ((com.spire.presentation.CellCollection)(recoveredValue967)).spr_u203C_;
                                             int recoveredValue969 = recoveredValue952 + (1);
                                             java.lang.Object recoveredValue970 = ((com.spire.presentation.packages.sprwvn)(recoveredValue968)).get((int)(recoveredValue941));
                                             java.lang.Object recoveredValue971 = ((com.spire.presentation.packages.sprwvn)(recoveredValue965)).set((int)(recoveredValue966), (java.lang.Object)(recoveredValue970));
                                             int recoveredValue972 = (int)(recoveredValue969);
                                             int recoveredValue973 = (int)(recoveredValue969);
                                             recoveredValue952 = recoveredValue972;
                                             recoveredValue953 = recoveredValue973;
                                             continue looprecoveredValue954;
                                          }
                                       }
                                    }
                                 }
                                 }
                                 int recoveredValue975 = recoveredValue910.length;
                                 int recoveredValue976 = (arg0 + recoveredValue975);
                                 int recoveredValue977 = recoveredValue976;
                                 int recoveredValue979 = (int)(recoveredValue977);
                                 int recoveredValue980 = (int)(recoveredValue976);
                                 int recoveredValue991;
                                 loopExitrecoveredValue978: {
                           looprecoveredValue981: while (true) {
                                    int recoveredValue982 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                    int recoveredValue983 = (recoveredValue982 + 1);
                                    if (recoveredValue980 >= recoveredValue983) {
                                       recoveredValue991 = (int)(recoveredValue979);
                                       break loopExitrecoveredValue978;
                                    } else {
                                       com.spire.presentation.TableColumn recoveredValue985 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue979));
                                       double recoveredValue986 = ((com.spire.presentation.CellCollection)(recoveredValue985)).spr_u201D_;
                                       int recoveredValue987 = recoveredValue979 + (1);
                                       double recoveredValue988 = (recoveredValue986 + recoveredValue894);
                                       ((com.spire.presentation.CellCollection)(recoveredValue985)).spr_u201D_ = recoveredValue988;
                                       int recoveredValue989 = (int)(recoveredValue987);
                                       int recoveredValue990 = (int)(recoveredValue987);
                                       recoveredValue979 = recoveredValue989;
                                       recoveredValue980 = recoveredValue990;
                                       continue looprecoveredValue981;
                                    }
                                 }
                                 }
                                 int recoveredValue992 = 0;
                                 int recoveredValue994 = (int)(recoveredValue992);
                                 int recoveredValue995 = (int)(0);
                                 int recoveredValue1054;
                                 loopExitrecoveredValue993: {
                           looprecoveredValue996: while (true) {
                                    int recoveredValue997 = recoveredValue888.length;
                                    if (recoveredValue995 >= recoveredValue997) {
                                       recoveredValue1054 = (int)(recoveredValue994);
                                       break loopExitrecoveredValue993;
                                    } else {
                                       com.spire.presentation.TableColumn recoveredValue999 = recoveredValue888[recoveredValue994];
                                       com.spire.presentation.TableColumn recoveredValue1000 = recoveredValue999;
                                       com.spire.presentation.TableColumn recoveredValue1001 = recoveredValue910[recoveredValue994];
                                       com.spire.presentation.TableColumn recoveredValue1002 = recoveredValue1001;
                                       int recoveredValue1003 = 0;
                                       int recoveredValue1005 = (int)(recoveredValue1003);
                                       int recoveredValue1006 = (int)(0);
                                       int recoveredValue1050;
                                       loopExitrecoveredValue1004: {
                                 looprecoveredValue1007: while (true) {
                                          if (recoveredValue1006 > recoveredValue642) {
                                             recoveredValue1050 = (int)(recoveredValue1005);
                                             break loopExitrecoveredValue1004;
                                          } else {
                                             com.spire.presentation.Cell recoveredValue1009 = ((com.spire.presentation.TableColumn)(recoveredValue1000)).spr_u322C__u20DD__u3004_((int)(recoveredValue1005));
                                             com.spire.presentation.Cell recoveredValue1010 = recoveredValue1009;
                                             com.spire.presentation.Cell recoveredValue1011 = ((com.spire.presentation.Cell)(recoveredValue1009)).spr_u252C__u2157_();
                                             if (recoveredValue1011 != null) {
                                                int recoveredValue1012 = recoveredValue1005 + (1);
                                                int recoveredValue1013 = (int)(recoveredValue1012);
                                                int recoveredValue1014 = (int)(recoveredValue1012);
                                                recoveredValue1005 = recoveredValue1013;
                                                recoveredValue1006 = recoveredValue1014;
                                                continue looprecoveredValue1007;
                                             } else {
                                                com.spire.presentation.Cell recoveredValue1015 = ((com.spire.presentation.TableColumn)(recoveredValue1002)).spr_u322C__u20DD__u3004_((int)(recoveredValue1005));
                                                com.spire.presentation.Cell recoveredValue1016 = recoveredValue1015;
                                                int recoveredValue1017 = ((com.spire.presentation.Cell)(recoveredValue1010)).spr_u2031_;
                                                int recoveredValue1018 = (recoveredValue994 + recoveredValue1017);
                                                int recoveredValue1019 = recoveredValue1018;
                                                int recoveredValue1020 = ((com.spire.presentation.Cell)(recoveredValue1010)).spr_u00AE_;
                                                int recoveredValue1021 = (recoveredValue1005 + recoveredValue1020);
                                                int recoveredValue1022 = recoveredValue1021;
                                                int recoveredValue1023 = recoveredValue994;
                                                int recoveredValue1025 = (int)(recoveredValue1023);
                                                int recoveredValue1026 = (int)(recoveredValue994);
                                                int recoveredValue1044;
                                                loopExitrecoveredValue1024: {
                                          looprecoveredValue1027: while (true) {
                                                   if (recoveredValue1026 >= recoveredValue1019) {
                                                      recoveredValue1044 = (int)(recoveredValue1025);
                                                      break loopExitrecoveredValue1024;
                                                   } else {
                                                      int recoveredValue1029 = recoveredValue1005;
                                                      int recoveredValue1031 = (int)(recoveredValue1029);
                                                      int recoveredValue1032 = (int)(recoveredValue1005);
                                                      int recoveredValue1040;
                                                      loopExitrecoveredValue1030: {
                                                looprecoveredValue1033: while (true) {
                                                         if (recoveredValue1032 >= recoveredValue1022) {
                                                            recoveredValue1040 = (int)(recoveredValue1031);
                                                            break loopExitrecoveredValue1030;
                                                         } else {
                                                            com.spire.presentation.TableColumn recoveredValue1035 = recoveredValue910[recoveredValue1025];
                                                            int recoveredValue1036 = recoveredValue1031 + (1);
                                                            com.spire.presentation.Cell recoveredValue1037 = ((com.spire.presentation.TableColumn)(recoveredValue1035)).spr_u322C__u20DD__u3004_((int)(recoveredValue1031));
                                                            ((com.spire.presentation.Cell)(recoveredValue1037)).spr_u2042_ = recoveredValue1016;
                                                            int recoveredValue1038 = (int)(recoveredValue1036);
                                                            int recoveredValue1039 = (int)(recoveredValue1036);
                                                            recoveredValue1031 = recoveredValue1038;
                                                            recoveredValue1032 = recoveredValue1039;
                                                            continue looprecoveredValue1033;
                                                         }
                                                      }
                                                      }
                                                      int recoveredValue1041 = recoveredValue1025 + (1);
                                                      int recoveredValue1042 = (int)(recoveredValue1041);
                                                      int recoveredValue1043 = (int)(recoveredValue1041);
                                                      recoveredValue1025 = recoveredValue1042;
                                                      recoveredValue1026 = recoveredValue1043;
                                                      continue looprecoveredValue1027;
                                                   }
                                                }
                                                }
                                                ((com.spire.presentation.Cell)(recoveredValue1016)).spr_u2042_ = null;
                                                int recoveredValue1045 = ((com.spire.presentation.Cell)(recoveredValue1010)).spr_u2031_;
                                                ((com.spire.presentation.Cell)(recoveredValue1016)).spr_u2031_ = recoveredValue1045;
                                                int recoveredValue1046 = ((com.spire.presentation.Cell)(recoveredValue1010)).spr_u00AE_;
                                                ((com.spire.presentation.Cell)(recoveredValue1016)).spr_u00AE_ = recoveredValue1046;
                                                ((com.spire.presentation.Cell)(recoveredValue1016)).spr_u2046__u2158_((com.spire.presentation.Cell)(recoveredValue1010));
                                                int recoveredValue1047 = recoveredValue1005 + (1);
                                                int recoveredValue1048 = (int)(recoveredValue1047);
                                                int recoveredValue1049 = (int)(recoveredValue1047);
                                                recoveredValue1005 = recoveredValue1048;
                                                recoveredValue1006 = recoveredValue1049;
                                                continue looprecoveredValue1007;
                                             }
                                          }
                                       }
                                       }
                                       int recoveredValue1051 = recoveredValue994 + (1);
                                       int recoveredValue1052 = (int)(recoveredValue1051);
                                       int recoveredValue1053 = (int)(recoveredValue1051);
                                       recoveredValue994 = recoveredValue1052;
                                       recoveredValue995 = recoveredValue1053;
                                       continue looprecoveredValue996;
                                    }
                                 }
                                 }
                                 return;
                              }
                           } else {
                              com.spire.presentation.Cell recoveredValue1055 = ((com.spire.presentation.TableColumn)(recoveredValue875)).get((int)(recoveredValue878));
                              com.spire.presentation.Cell recoveredValue1056 = recoveredValue1055;
                              int recoveredValue1057 = ((com.spire.presentation.Cell)(recoveredValue1055)).getColSpan();
                              if (recoveredValue1057 <= 1) {
                                 int recoveredValue1058 = recoveredValue878 + (1);
                                 int recoveredValue1059 = (int)(recoveredValue877);
                                 int recoveredValue1060 = (int)(recoveredValue1058);
                                 int recoveredValue1061 = (int)(recoveredValue1058);
                                 recoveredValue877 = recoveredValue1059;
                                 recoveredValue878 = recoveredValue1060;
                                 recoveredValue879 = recoveredValue1061;
                                 continue looprecoveredValue880;
                              } else {
                                 com.spire.presentation.TableColumn recoveredValue1062 = ((com.spire.presentation.Cell)(recoveredValue1056)).spr_u2155__u2157_();
                                 if (((java.lang.Object)(recoveredValue1062)) == ((java.lang.Object)(recoveredValue875))) {
                                    int recoveredValue1063 = recoveredValue878 + (1);
                                    int recoveredValue1064 = (int)(recoveredValue877);
                                    int recoveredValue1065 = (int)(recoveredValue1063);
                                    int recoveredValue1066 = (int)(recoveredValue1063);
                                    recoveredValue877 = recoveredValue1064;
                                    recoveredValue878 = recoveredValue1065;
                                    recoveredValue879 = recoveredValue1066;
                                    continue looprecoveredValue880;
                                 } else {
                                    int recoveredValue1067 = ((com.spire.presentation.Cell)(recoveredValue1056)).getFirstColumnIndex();
                                    int recoveredValue1068 = ((com.spire.presentation.Cell)(recoveredValue1056)).getColSpan();
                                    int recoveredValue1069 = (recoveredValue1067 + recoveredValue1068);
                                    int recoveredValue1070 = recoveredValue1069;
                                    if (recoveredValue873 != recoveredValue1070) {
                                       int recoveredValue1071 = (int)(recoveredValue1070);
                                       int recoveredValue1072 = (int)(recoveredValue873);
                                       com.spire.presentation.TableColumn recoveredValue1073 = (com.spire.presentation.TableColumn)(recoveredValue875);
                                       int recoveredValue1074 = (int)(recoveredValue878);
                                       recoveredValue868 = recoveredValue1071;
                                       recoveredValue869 = recoveredValue1072;
                                       recoveredValue870 = recoveredValue1073;
                                       recoveredValue871 = recoveredValue1074;
                                       continue looprecoveredValue872;
                                    } else {
                                       int recoveredValue1075 = (recoveredValue1070 - recoveredValue864);
                                       com.spire.presentation.TableColumn[] recoveredValue1076 = new com.spire.presentation.TableColumn[recoveredValue1075];
                                       com.spire.presentation.TableColumn[] recoveredValue1077 = recoveredValue1076;
                                       com.spire.presentation.TableColumn recoveredValue1078 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue1070));
                                       double recoveredValue1079 = ((com.spire.presentation.CellCollection)(recoveredValue1078)).spr_u201D_;
                                       com.spire.presentation.TableColumn recoveredValue1080 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue864));
                                       double recoveredValue1081 = ((com.spire.presentation.CellCollection)(recoveredValue1080)).spr_u201D_;
                                       double recoveredValue1082 = (recoveredValue1079 - recoveredValue1081);
                                       double recoveredValue1083 = recoveredValue1082;
                                       int recoveredValue1084 = 0;
                                       int recoveredValue1086 = (int)(recoveredValue1084);
                                       int recoveredValue1087 = (int)(0);
                                       int recoveredValue1096;
                                       loopExitrecoveredValue1085: {
                                 looprecoveredValue1088: while (true) {
                                          int recoveredValue1089 = recoveredValue1077.length;
                                          if (recoveredValue1087 >= recoveredValue1089) {
                                             recoveredValue1096 = (int)(recoveredValue1086);
                                             break loopExitrecoveredValue1085;
                                          } else {
                                             int recoveredValue1091 = (recoveredValue864 + recoveredValue1086);
                                             com.spire.presentation.TableColumn recoveredValue1092 = ((com.spire.presentation.collections.ColumnList)(this)).get((int)(recoveredValue1091));
                                             int recoveredValue1093 = recoveredValue1086 + (1);
                                             ((java.lang.Object[])(recoveredValue1077))[recoveredValue1086] = recoveredValue1092;
                                             int recoveredValue1094 = (int)(recoveredValue1093);
                                             int recoveredValue1095 = (int)(recoveredValue1093);
                                             recoveredValue1086 = recoveredValue1094;
                                             recoveredValue1087 = recoveredValue1095;
                                             continue looprecoveredValue1088;
                                          }
                                       }
                                       }
                                       int recoveredValue1097 = recoveredValue1077.length;
                                       com.spire.presentation.TableColumn[] recoveredValue1098 = new com.spire.presentation.TableColumn[recoveredValue1097];
                                       com.spire.presentation.TableColumn[] recoveredValue1099 = recoveredValue1098;
                                       com.spire.presentation.TableColumn recoveredValue1100 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(arg0));
                                       double recoveredValue1101 = ((com.spire.presentation.CellCollection)(recoveredValue1100)).spr_u201D_;
                                       double recoveredValue1102 = recoveredValue1101;
                                       com.spire.presentation.TableColumn recoveredValue1103 = recoveredValue1077[0];
                                       double recoveredValue1104 = ((com.spire.presentation.CellCollection)(recoveredValue1103)).spr_u201D_;
                                       double recoveredValue1105 = recoveredValue1104;
                                       int recoveredValue1106 = 0;
                                       int recoveredValue1108 = (int)(recoveredValue1106);
                                       int recoveredValue1109 = (int)(0);
                                       int recoveredValue1126;
                                       loopExitrecoveredValue1107: {
                                 looprecoveredValue1110: while (true) {
                                          int recoveredValue1111 = recoveredValue1077.length;
                                          if (recoveredValue1109 >= recoveredValue1111) {
                                             recoveredValue1126 = (int)(recoveredValue1108);
                                             break loopExitrecoveredValue1107;
                                          } else {
                                             com.spire.presentation.TableColumn recoveredValue1114 = new com.spire.presentation.TableColumn((com.spire.presentation.packages.sprdgca)(recoveredValue1));
                                             ((java.lang.Object[])(recoveredValue1099))[recoveredValue1108] = recoveredValue1114;
                                             com.spire.presentation.TableColumn recoveredValue1115 = recoveredValue1114;
                                             com.spire.presentation.TableColumn recoveredValue1116 = recoveredValue1077[recoveredValue1108];
                                             double recoveredValue1117 = ((com.spire.presentation.CellCollection)(recoveredValue1116)).spr_u201D_;
                                             double recoveredValue1118 = (recoveredValue1102 + recoveredValue1117);
                                             double recoveredValue1119 = (recoveredValue1118 - recoveredValue1105);
                                             ((com.spire.presentation.CellCollection)(recoveredValue1114)).spr_u201D_ = recoveredValue1119;
                                             com.spire.presentation.packages.sprwvn recoveredValue1120 = ((com.spire.presentation.CellCollection)(recoveredValue1114)).spr_u203C_;
                                             int recoveredValue1121 = recoveredValue1108 + (1);
                                             com.spire.presentation.packages.sprwvn recoveredValue1122 = ((com.spire.presentation.CellCollection)(arg1)).spr_u203C_;
                                             boolean recoveredValue1123 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1120)).addAll((java.util.Collection)(recoveredValue1122));
                                             int recoveredValue1124 = (int)(recoveredValue1121);
                                             int recoveredValue1125 = (int)(recoveredValue1121);
                                             recoveredValue1108 = recoveredValue1124;
                                             recoveredValue1109 = recoveredValue1125;
                                             continue looprecoveredValue1110;
                                          }
                                       }
                                       }
                                       com.spire.presentation.packages.sprwvn recoveredValue1127 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u2031_;
                                       ((com.spire.presentation.packages.sprwvn)(recoveredValue1127)).spr_u2020__u2510_((int)(arg0), (java.lang.Object[])(recoveredValue1099));
                                       int recoveredValue1128 = 0;
                                       int recoveredValue1130 = (int)(recoveredValue1128);
                                       int recoveredValue1131 = (int)(0);
                                       int recoveredValue1163;
                                       loopExitrecoveredValue1129: {
                                 looprecoveredValue1132: while (true) {
                                          if (recoveredValue1131 > recoveredValue642) {
                                             recoveredValue1163 = (int)(recoveredValue1130);
                                             break loopExitrecoveredValue1129;
                                          } else {
                                             com.spire.presentation.Cell recoveredValue1134 = ((com.spire.presentation.TableColumn)(arg1)).spr_u322C__u20DD__u3004_((int)(recoveredValue1130));
                                             com.spire.presentation.TableRow recoveredValue1135 = ((com.spire.presentation.Cell)(recoveredValue1134)).spr_u322E__u20DE__u2157_();
                                             com.spire.presentation.TableRow recoveredValue1136 = recoveredValue1135;
                                             com.spire.presentation.packages.sprwvn recoveredValue1137 = ((com.spire.presentation.CellCollection)(recoveredValue1135)).spr_u203C_;
                                             java.util.List recoveredValue1138 = java.util.Arrays.asList((java.lang.Object[])(recoveredValue1077));
                                             boolean recoveredValue1139 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1137)).addAll((int)(arg0), (java.util.Collection)(recoveredValue1138));
                                             int recoveredValue1140 = 0;
                                             int recoveredValue1141 = (int)(recoveredValue1140);
                                             int recoveredValue1142 = (int)(recoveredValue1140);
                                             looprecoveredValue1143: while (true) {
                                                int recoveredValue1144 = recoveredValue1099.length;
                                                if (recoveredValue1142 >= recoveredValue1144) {
                                                   int recoveredValue1145 = recoveredValue1130 + (1);
                                                   int recoveredValue1146 = (int)(recoveredValue1145);
                                                   int recoveredValue1147 = (int)(recoveredValue1145);
                                                   recoveredValue1130 = recoveredValue1146;
                                                   recoveredValue1131 = recoveredValue1147;
                                                   continue looprecoveredValue1132;
                                                } else {
                                                   com.spire.presentation.TableColumn recoveredValue1148 = recoveredValue1099[recoveredValue1141];
                                                   com.spire.presentation.packages.sprwvn recoveredValue1149 = ((com.spire.presentation.CellCollection)(recoveredValue1148)).spr_u203C_;
                                                   com.spire.presentation.Cell recoveredValue1152 = new com.spire.presentation.Cell((com.spire.presentation.TableRow)(recoveredValue1136), (com.spire.presentation.TableColumn)((recoveredValue1099[recoveredValue1141])));
                                                   java.lang.Object recoveredValue1153 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1149)).set((int)(recoveredValue1130), (java.lang.Object)(recoveredValue1152));
                                                   com.spire.presentation.packages.sprwvn recoveredValue1154 = ((com.spire.presentation.CellCollection)(recoveredValue1136)).spr_u203C_;
                                                   int recoveredValue1155 = (arg0 + recoveredValue1141);
                                                   com.spire.presentation.TableColumn recoveredValue1156 = recoveredValue1099[recoveredValue1141];
                                                   com.spire.presentation.packages.sprwvn recoveredValue1157 = ((com.spire.presentation.CellCollection)(recoveredValue1156)).spr_u203C_;
                                                   int recoveredValue1158 = recoveredValue1141 + (1);
                                                   java.lang.Object recoveredValue1159 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1157)).get((int)(recoveredValue1130));
                                                   java.lang.Object recoveredValue1160 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1154)).set((int)(recoveredValue1155), (java.lang.Object)(recoveredValue1159));
                                                   int recoveredValue1161 = (int)(recoveredValue1158);
                                                   int recoveredValue1162 = (int)(recoveredValue1158);
                                                   recoveredValue1141 = recoveredValue1161;
                                                   recoveredValue1142 = recoveredValue1162;
                                                   continue looprecoveredValue1143;
                                                }
                                             }
                                          }
                                       }
                                       }
                                       int recoveredValue1164 = recoveredValue1099.length;
                                       int recoveredValue1165 = (arg0 + recoveredValue1164);
                                       int recoveredValue1166 = recoveredValue1165;
                                       int recoveredValue1168 = (int)(recoveredValue1166);
                                       int recoveredValue1169 = (int)(recoveredValue1165);
                                       int recoveredValue1180;
                                       loopExitrecoveredValue1167: {
                                 looprecoveredValue1170: while (true) {
                                          int recoveredValue1171 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                          int recoveredValue1172 = (recoveredValue1171 + 1);
                                          if (recoveredValue1169 >= recoveredValue1172) {
                                             recoveredValue1180 = (int)(recoveredValue1168);
                                             break loopExitrecoveredValue1167;
                                          } else {
                                             com.spire.presentation.TableColumn recoveredValue1174 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue1168));
                                             double recoveredValue1175 = ((com.spire.presentation.CellCollection)(recoveredValue1174)).spr_u201D_;
                                             int recoveredValue1176 = recoveredValue1168 + (1);
                                             double recoveredValue1177 = (recoveredValue1175 + recoveredValue1083);
                                             ((com.spire.presentation.CellCollection)(recoveredValue1174)).spr_u201D_ = recoveredValue1177;
                                             int recoveredValue1178 = (int)(recoveredValue1176);
                                             int recoveredValue1179 = (int)(recoveredValue1176);
                                             recoveredValue1168 = recoveredValue1178;
                                             recoveredValue1169 = recoveredValue1179;
                                             continue looprecoveredValue1170;
                                          }
                                       }
                                       }
                                       int recoveredValue1181 = 0;
                                       int recoveredValue1183 = (int)(recoveredValue1181);
                                       int recoveredValue1184 = (int)(0);
                                       int recoveredValue1243;
                                       loopExitrecoveredValue1182: {
                                 looprecoveredValue1185: while (true) {
                                          int recoveredValue1186 = recoveredValue1077.length;
                                          if (recoveredValue1184 >= recoveredValue1186) {
                                             recoveredValue1243 = (int)(recoveredValue1183);
                                             break loopExitrecoveredValue1182;
                                          } else {
                                             com.spire.presentation.TableColumn recoveredValue1188 = recoveredValue1077[recoveredValue1183];
                                             com.spire.presentation.TableColumn recoveredValue1189 = recoveredValue1188;
                                             com.spire.presentation.TableColumn recoveredValue1190 = recoveredValue1099[recoveredValue1183];
                                             com.spire.presentation.TableColumn recoveredValue1191 = recoveredValue1190;
                                             int recoveredValue1192 = 0;
                                             int recoveredValue1194 = (int)(recoveredValue1192);
                                             int recoveredValue1195 = (int)(0);
                                             int recoveredValue1239;
                                             loopExitrecoveredValue1193: {
                                       looprecoveredValue1196: while (true) {
                                                if (recoveredValue1195 > recoveredValue642) {
                                                   recoveredValue1239 = (int)(recoveredValue1194);
                                                   break loopExitrecoveredValue1193;
                                                } else {
                                                   com.spire.presentation.Cell recoveredValue1198 = ((com.spire.presentation.TableColumn)(recoveredValue1189)).spr_u322C__u20DD__u3004_((int)(recoveredValue1194));
                                                   com.spire.presentation.Cell recoveredValue1199 = recoveredValue1198;
                                                   com.spire.presentation.Cell recoveredValue1200 = ((com.spire.presentation.Cell)(recoveredValue1198)).spr_u252C__u2157_();
                                                   if (recoveredValue1200 != null) {
                                                      int recoveredValue1201 = recoveredValue1194 + (1);
                                                      int recoveredValue1202 = (int)(recoveredValue1201);
                                                      int recoveredValue1203 = (int)(recoveredValue1201);
                                                      recoveredValue1194 = recoveredValue1202;
                                                      recoveredValue1195 = recoveredValue1203;
                                                      continue looprecoveredValue1196;
                                                   } else {
                                                      com.spire.presentation.Cell recoveredValue1204 = ((com.spire.presentation.TableColumn)(recoveredValue1191)).spr_u322C__u20DD__u3004_((int)(recoveredValue1194));
                                                      com.spire.presentation.Cell recoveredValue1205 = recoveredValue1204;
                                                      int recoveredValue1206 = ((com.spire.presentation.Cell)(recoveredValue1199)).spr_u2031_;
                                                      int recoveredValue1207 = (recoveredValue1183 + recoveredValue1206);
                                                      int recoveredValue1208 = recoveredValue1207;
                                                      int recoveredValue1209 = ((com.spire.presentation.Cell)(recoveredValue1199)).spr_u00AE_;
                                                      int recoveredValue1210 = (recoveredValue1194 + recoveredValue1209);
                                                      int recoveredValue1211 = recoveredValue1210;
                                                      int recoveredValue1212 = recoveredValue1183;
                                                      int recoveredValue1214 = (int)(recoveredValue1212);
                                                      int recoveredValue1215 = (int)(recoveredValue1183);
                                                      int recoveredValue1233;
                                                      loopExitrecoveredValue1213: {
                                                looprecoveredValue1216: while (true) {
                                                         if (recoveredValue1215 >= recoveredValue1208) {
                                                            recoveredValue1233 = (int)(recoveredValue1214);
                                                            break loopExitrecoveredValue1213;
                                                         } else {
                                                            int recoveredValue1218 = recoveredValue1194;
                                                            int recoveredValue1220 = (int)(recoveredValue1218);
                                                            int recoveredValue1221 = (int)(recoveredValue1194);
                                                            int recoveredValue1229;
                                                            loopExitrecoveredValue1219: {
                                                      looprecoveredValue1222: while (true) {
                                                               if (recoveredValue1221 >= recoveredValue1211) {
                                                                  recoveredValue1229 = (int)(recoveredValue1220);
                                                                  break loopExitrecoveredValue1219;
                                                               } else {
                                                                  com.spire.presentation.TableColumn recoveredValue1224 = recoveredValue1099[recoveredValue1214];
                                                                  int recoveredValue1225 = recoveredValue1220 + (1);
                                                                  com.spire.presentation.Cell recoveredValue1226 = ((com.spire.presentation.TableColumn)(recoveredValue1224)).spr_u322C__u20DD__u3004_((int)(recoveredValue1220));
                                                                  ((com.spire.presentation.Cell)(recoveredValue1226)).spr_u2042_ = recoveredValue1205;
                                                                  int recoveredValue1227 = (int)(recoveredValue1225);
                                                                  int recoveredValue1228 = (int)(recoveredValue1225);
                                                                  recoveredValue1220 = recoveredValue1227;
                                                                  recoveredValue1221 = recoveredValue1228;
                                                                  continue looprecoveredValue1222;
                                                               }
                                                            }
                                                            }
                                                            int recoveredValue1230 = recoveredValue1214 + (1);
                                                            int recoveredValue1231 = (int)(recoveredValue1230);
                                                            int recoveredValue1232 = (int)(recoveredValue1230);
                                                            recoveredValue1214 = recoveredValue1231;
                                                            recoveredValue1215 = recoveredValue1232;
                                                            continue looprecoveredValue1216;
                                                         }
                                                      }
                                                      }
                                                      ((com.spire.presentation.Cell)(recoveredValue1205)).spr_u2042_ = null;
                                                      int recoveredValue1234 = ((com.spire.presentation.Cell)(recoveredValue1199)).spr_u2031_;
                                                      ((com.spire.presentation.Cell)(recoveredValue1205)).spr_u2031_ = recoveredValue1234;
                                                      int recoveredValue1235 = ((com.spire.presentation.Cell)(recoveredValue1199)).spr_u00AE_;
                                                      ((com.spire.presentation.Cell)(recoveredValue1205)).spr_u00AE_ = recoveredValue1235;
                                                      ((com.spire.presentation.Cell)(recoveredValue1205)).spr_u2046__u2158_((com.spire.presentation.Cell)(recoveredValue1199));
                                                      int recoveredValue1236 = recoveredValue1194 + (1);
                                                      int recoveredValue1237 = (int)(recoveredValue1236);
                                                      int recoveredValue1238 = (int)(recoveredValue1236);
                                                      recoveredValue1194 = recoveredValue1237;
                                                      recoveredValue1195 = recoveredValue1238;
                                                      continue looprecoveredValue1196;
                                                   }
                                                }
                                             }
                                             }
                                             int recoveredValue1240 = recoveredValue1183 + (1);
                                             int recoveredValue1241 = (int)(recoveredValue1240);
                                             int recoveredValue1242 = (int)(recoveredValue1240);
                                             recoveredValue1183 = recoveredValue1241;
                                             recoveredValue1184 = recoveredValue1242;
                                             continue looprecoveredValue1185;
                                          }
                                       }
                                       }
                                       return;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  com.spire.presentation.Cell recoveredValue1244 = ((com.spire.presentation.TableColumn)(recoveredValue627)).get((int)(recoveredValue633));
                  com.spire.presentation.Cell recoveredValue1245 = recoveredValue1244;
                  int recoveredValue1246 = ((com.spire.presentation.Cell)(recoveredValue1244)).getFirstColumnIndex();
                  int recoveredValue1247 = ((com.spire.presentation.Cell)(recoveredValue1245)).getColSpan();
                  int recoveredValue1248 = (recoveredValue1246 + recoveredValue1247);
                  if (!(recoveredValue1248 <= arg0)) {
                     com.spire.presentation.packages.sprdwaa recoveredValue1252 = new com.spire.presentation.packages.sprdwaa((java.lang.String)((com.spire.presentation.packages.spracda.spr_u2156__u201C_((java.lang.String)(("\u0003\f<\u000e+\rn\n+\u0005\"\u001an\u000f!\u001c \r`"))))));
                     throw recoveredValue1252;
                  }
                  int recoveredValue1253 = ((com.spire.presentation.Cell)(recoveredValue1245)).getRowSpan();
                  int recoveredValue1254 = (recoveredValue633 + recoveredValue1253);
                  int recoveredValue1255 = recoveredValue1254;
                  int recoveredValue1256 = (int)(recoveredValue1255);
                  int recoveredValue1257 = (int)(recoveredValue1254);
                  recoveredValue633 = recoveredValue1256;
                  recoveredValue634 = recoveredValue1257;
                  continue looprecoveredValue635;
               }
            }
         }
      }
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public int spr_u2019__u3027_/* $VF was: spr’〧 */(TableColumn tablecolumn, boolean i) throws DocumentEditException, sprdwaa {
      int a;
      this.spr_u2503__u3027_/* $VF was: spr┃〧 */(a = this.getCount(), tablecolumn, (boolean)i);
      return a;
   }

   public void insert(int i, TableColumn tablecolumn) throws DocumentEditException, sprdwaa {
      this.spr_u2503__u3027_/* $VF was: spr┃〧 */(i, tablecolumn, true);
   }

   public void add(TableColumn tablecolumn) throws DocumentEditException, sprdwaa {
      this.spr_u2019__u3027_/* $VF was: spr’〧 */(tablecolumn, true);
   }

   public void removeAt(int arg0, boolean arg1) throws com.spire.presentation.DocumentEditException {
      com.spire.presentation.TableColumn recoveredValue0 = ((com.spire.presentation.collections.ColumnList)(this)).get((int)(arg0));
      com.spire.presentation.TableColumn recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprdgca recoveredValue2 = ((com.spire.presentation.CellCollection)(recoveredValue0)).spr_u2020_;
      com.spire.presentation.packages.sprdgca recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (arg0 + 1);
      int recoveredValue5 = recoveredValue4;
      if ((arg1 ? 1 : 0) == 0) {
         int recoveredValue6 = 0;
         int recoveredValue7 = (int)(recoveredValue6);
         int recoveredValue8 = (int)(0);
         looprecoveredValue9: while (true) {
            int recoveredValue10 = ((com.spire.presentation.TableColumn)(recoveredValue1)).getCount();
            if (recoveredValue8 >= recoveredValue10) {
               if (arg0 != 0) {
                  com.spire.presentation.TableColumn recoveredValue11 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue5));
                  double recoveredValue12 = ((com.spire.presentation.CellCollection)(recoveredValue11)).spr_u201D_;
                  com.spire.presentation.TableColumn recoveredValue13 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(arg0));
                  double recoveredValue14 = ((com.spire.presentation.CellCollection)(recoveredValue13)).spr_u201D_;
                  double recoveredValue15 = (recoveredValue12 - recoveredValue14);
                  double recoveredValue16 = recoveredValue15;
                  com.spire.presentation.packages.sprwvn recoveredValue17 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u2031_;
                  int recoveredValue18 = (recoveredValue5 - arg0);
                  ((com.spire.presentation.packages.sprwvn)(recoveredValue17)).spr_u2523__u2510_((int)(arg0), (int)(recoveredValue18));
                  int recoveredValue19 = 0;
                  int recoveredValue20 = (int)(recoveredValue19);
                  int recoveredValue21 = (int)(0);
                  looprecoveredValue22: while (true) {
                     com.spire.presentation.collections.TableRowCollection recoveredValue23 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                     int recoveredValue24 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue23)).getCount();
                     int recoveredValue25 = (recoveredValue24 + 1);
                     if (recoveredValue21 >= recoveredValue25) {
                        int recoveredValue26 = arg0;
                        int recoveredValue27 = (int)(recoveredValue26);
                        int recoveredValue28 = (int)(arg0);
                        looprecoveredValue29: while (true) {
                           int recoveredValue30 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                           int recoveredValue31 = (recoveredValue30 + 1);
                           if (recoveredValue28 >= recoveredValue31) {
                              int recoveredValue32 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                              joinrecoveredValue33: {
                        if (recoveredValue32 <= 0) {
                                 
                                 break joinrecoveredValue33;
                              } else {
                                 com.spire.presentation.TableColumn recoveredValue35 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(0));
                                 com.spire.presentation.packages.sprdgca recoveredValue36 = ((com.spire.presentation.CellCollection)(recoveredValue35)).spr_u2020_;
                                 ((com.spire.presentation.packages.sprdgca)(recoveredValue36)).spr_u2527__u2153_();
                                 
                                 break joinrecoveredValue33;
                              }
                              }
                              return;
                           } else {
                              com.spire.presentation.TableColumn recoveredValue38 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue27));
                              double recoveredValue39 = ((com.spire.presentation.CellCollection)(recoveredValue38)).spr_u201D_;
                              int recoveredValue40 = recoveredValue27 + (1);
                              double recoveredValue41 = (recoveredValue39 - recoveredValue16);
                              ((com.spire.presentation.CellCollection)(recoveredValue38)).spr_u201D_ = recoveredValue41;
                              int recoveredValue42 = (int)(recoveredValue40);
                              int recoveredValue43 = (int)(recoveredValue40);
                              recoveredValue27 = recoveredValue42;
                              recoveredValue28 = recoveredValue43;
                              continue looprecoveredValue29;
                           }
                        }
                     } else {
                        int recoveredValue44 = arg0;
                        int recoveredValue45 = (int)(recoveredValue44);
                        int recoveredValue46 = (int)(arg0);
                        looprecoveredValue47: while (true) {
                           if (recoveredValue46 >= recoveredValue5) {
                              int recoveredValue48 = recoveredValue20 + (1);
                              int recoveredValue49 = (int)(recoveredValue48);
                              int recoveredValue50 = (int)(recoveredValue48);
                              recoveredValue20 = recoveredValue49;
                              recoveredValue21 = recoveredValue50;
                              continue looprecoveredValue22;
                           } else {
                              com.spire.presentation.collections.TableRowCollection recoveredValue51 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                              com.spire.presentation.TableRow recoveredValue52 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue51)).spr_u322C__u20DD__u3004_((int)(recoveredValue20));
                              com.spire.presentation.packages.sprwvn recoveredValue53 = ((com.spire.presentation.CellCollection)(recoveredValue52)).spr_u203C_;
                              int recoveredValue54 = recoveredValue45 + (1);
                              java.lang.Object recoveredValue55 = ((com.spire.presentation.packages.sprwvn)(recoveredValue53)).remove((int)(recoveredValue45));
                              int recoveredValue56 = (int)(recoveredValue54);
                              int recoveredValue57 = (int)(recoveredValue54);
                              recoveredValue45 = recoveredValue56;
                              recoveredValue46 = recoveredValue57;
                              continue looprecoveredValue47;
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue58 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                  int recoveredValue59 = (recoveredValue58 + 1);
                  if (!(recoveredValue5 != recoveredValue59)) {
                     com.spire.presentation.ShapeCollection recoveredValue60 = ((com.spire.presentation.Shape)(recoveredValue3)).spr_u00AC_;
                     ((com.spire.presentation.ShapeCollection)(recoveredValue60)).remove((com.spire.presentation.IShape)(recoveredValue3));
                     return;
                  }
                  com.spire.presentation.TableColumn recoveredValue61 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue5));
                  double recoveredValue62 = ((com.spire.presentation.CellCollection)(recoveredValue61)).spr_u201D_;
                  com.spire.presentation.TableColumn recoveredValue63 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(arg0));
                  double recoveredValue64 = ((com.spire.presentation.CellCollection)(recoveredValue63)).spr_u201D_;
                  double recoveredValue65 = (recoveredValue62 - recoveredValue64);
                  double recoveredValue66 = recoveredValue65;
                  com.spire.presentation.packages.sprwvn recoveredValue67 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u2031_;
                  int recoveredValue68 = (recoveredValue5 - arg0);
                  ((com.spire.presentation.packages.sprwvn)(recoveredValue67)).spr_u2523__u2510_((int)(arg0), (int)(recoveredValue68));
                  int recoveredValue69 = 0;
                  int recoveredValue70 = (int)(recoveredValue69);
                  int recoveredValue71 = (int)(0);
                  looprecoveredValue72: while (true) {
                     com.spire.presentation.collections.TableRowCollection recoveredValue73 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                     int recoveredValue74 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue73)).getCount();
                     int recoveredValue75 = (recoveredValue74 + 1);
                     if (recoveredValue71 >= recoveredValue75) {
                        int recoveredValue76 = arg0;
                        int recoveredValue77 = (int)(recoveredValue76);
                        int recoveredValue78 = (int)(arg0);
                        looprecoveredValue79: while (true) {
                           int recoveredValue80 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                           int recoveredValue81 = (recoveredValue80 + 1);
                           if (recoveredValue78 >= recoveredValue81) {
                              int recoveredValue82 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                              joinrecoveredValue83: {
                        if (recoveredValue82 <= 0) {
                                 
                                 break joinrecoveredValue83;
                              } else {
                                 com.spire.presentation.TableColumn recoveredValue85 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(0));
                                 com.spire.presentation.packages.sprdgca recoveredValue86 = ((com.spire.presentation.CellCollection)(recoveredValue85)).spr_u2020_;
                                 ((com.spire.presentation.packages.sprdgca)(recoveredValue86)).spr_u2527__u2153_();
                                 
                                 break joinrecoveredValue83;
                              }
                              }
                              return;
                           } else {
                              com.spire.presentation.TableColumn recoveredValue88 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue77));
                              double recoveredValue89 = ((com.spire.presentation.CellCollection)(recoveredValue88)).spr_u201D_;
                              int recoveredValue90 = recoveredValue77 + (1);
                              double recoveredValue91 = (recoveredValue89 - recoveredValue66);
                              ((com.spire.presentation.CellCollection)(recoveredValue88)).spr_u201D_ = recoveredValue91;
                              int recoveredValue92 = (int)(recoveredValue90);
                              int recoveredValue93 = (int)(recoveredValue90);
                              recoveredValue77 = recoveredValue92;
                              recoveredValue78 = recoveredValue93;
                              continue looprecoveredValue79;
                           }
                        }
                     } else {
                        int recoveredValue94 = arg0;
                        int recoveredValue95 = (int)(recoveredValue94);
                        int recoveredValue96 = (int)(arg0);
                        looprecoveredValue97: while (true) {
                           if (recoveredValue96 >= recoveredValue5) {
                              int recoveredValue98 = recoveredValue70 + (1);
                              int recoveredValue99 = (int)(recoveredValue98);
                              int recoveredValue100 = (int)(recoveredValue98);
                              recoveredValue70 = recoveredValue99;
                              recoveredValue71 = recoveredValue100;
                              continue looprecoveredValue72;
                           } else {
                              com.spire.presentation.collections.TableRowCollection recoveredValue101 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                              com.spire.presentation.TableRow recoveredValue102 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue101)).spr_u322C__u20DD__u3004_((int)(recoveredValue70));
                              com.spire.presentation.packages.sprwvn recoveredValue103 = ((com.spire.presentation.CellCollection)(recoveredValue102)).spr_u203C_;
                              int recoveredValue104 = recoveredValue95 + (1);
                              java.lang.Object recoveredValue105 = ((com.spire.presentation.packages.sprwvn)(recoveredValue103)).remove((int)(recoveredValue95));
                              int recoveredValue106 = (int)(recoveredValue104);
                              int recoveredValue107 = (int)(recoveredValue104);
                              recoveredValue95 = recoveredValue106;
                              recoveredValue96 = recoveredValue107;
                              continue looprecoveredValue97;
                           }
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue108 = ((com.spire.presentation.CellCollection)(recoveredValue1)).spr_u203C_;
               java.lang.Object recoveredValue109 = ((com.spire.presentation.packages.sprwvn)(recoveredValue108)).get((int)(recoveredValue7));
               com.spire.presentation.Cell recoveredValue110 = (com.spire.presentation.Cell)((java.lang.Object)(recoveredValue109));
               com.spire.presentation.Cell recoveredValue111 = recoveredValue110;
               if (recoveredValue110 == null) {
                  int recoveredValue112 = recoveredValue7 + (1);
                  int recoveredValue113 = (int)(recoveredValue112);
                  int recoveredValue114 = (int)(recoveredValue112);
                  recoveredValue7 = recoveredValue113;
                  recoveredValue8 = recoveredValue114;
                  continue looprecoveredValue9;
               } else {
                  int recoveredValue115 = ((com.spire.presentation.Cell)(recoveredValue111)).getColSpan();
                  if (recoveredValue115 <= 1) {
                     com.spire.presentation.Cell recoveredValue116 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                     joinrecoveredValue117: {
               if (recoveredValue116 == null) {
                        
                        break joinrecoveredValue117;
                     } else {
                        int recoveredValue119 = ((com.spire.presentation.Cell)(recoveredValue111)).getColSpan();
                        if (recoveredValue119 != 1) {
                           
                           break joinrecoveredValue117;
                        } else {
                           com.spire.presentation.Cell recoveredValue121 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                           int recoveredValue122 = ((com.spire.presentation.Cell)(recoveredValue121)).getRowSpan();
                           if (recoveredValue122 != 1) {
                              
                              break joinrecoveredValue117;
                           } else {
                              com.spire.presentation.Cell recoveredValue124 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                              com.spire.presentation.Cell recoveredValue125 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                              int recoveredValue126 = ((com.spire.presentation.Cell)(recoveredValue125)).spr_u2031_;
                              int recoveredValue127 = (recoveredValue126 - 1);
                              ((com.spire.presentation.Cell)(recoveredValue124)).spr_u2031_ = recoveredValue127;
                              
                              break joinrecoveredValue117;
                           }
                        }
                     }
                     }
                     com.spire.presentation.Cell recoveredValue129 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u252C__u2157_();
                     int recoveredValue147;
                     joinrecoveredValue130: {
               if (recoveredValue129 == null) {
                        recoveredValue147 = (int)(recoveredValue7);
                        break joinrecoveredValue130;
                     } else {
                        int recoveredValue132 = ((com.spire.presentation.Cell)(recoveredValue111)).getColSpan();
                        if (recoveredValue132 != 1) {
                           recoveredValue147 = (int)(recoveredValue7);
                           break joinrecoveredValue130;
                        } else {
                           com.spire.presentation.Cell recoveredValue134 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u252C__u2157_();
                           int recoveredValue135 = ((com.spire.presentation.Cell)(recoveredValue134)).getRowSpan();
                           if (recoveredValue135 <= 1) {
                              recoveredValue147 = (int)(recoveredValue7);
                              break joinrecoveredValue130;
                           } else {
                              com.spire.presentation.Cell recoveredValue137 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                              com.spire.presentation.Cell recoveredValue138 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                              int recoveredValue139 = ((com.spire.presentation.Cell)(recoveredValue138)).spr_u2031_;
                              int recoveredValue140 = (recoveredValue139 - 1);
                              ((com.spire.presentation.Cell)(recoveredValue137)).spr_u2031_ = recoveredValue140;
                              com.spire.presentation.Cell recoveredValue141 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                              int recoveredValue142 = ((com.spire.presentation.Cell)(recoveredValue141)).getRowSpan();
                              int recoveredValue143 = (recoveredValue7 + recoveredValue142);
                              int recoveredValue144 = (recoveredValue143 - 1);
                              int recoveredValue145 = recoveredValue144;
                              recoveredValue147 = (int)(recoveredValue145);
                              break joinrecoveredValue130;
                           }
                        }
                     }
                     }
                     int recoveredValue148 = recoveredValue147 + (1);
                     int recoveredValue149 = (int)(recoveredValue148);
                     int recoveredValue150 = (int)(recoveredValue148);
                     recoveredValue7 = recoveredValue149;
                     recoveredValue8 = recoveredValue150;
                     continue looprecoveredValue9;
                  } else {
                     com.spire.presentation.collections.TableRowCollection recoveredValue151 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                     int recoveredValue152 = ((com.spire.presentation.Cell)(recoveredValue111)).getFirstRowIndex();
                     com.spire.presentation.TableRow recoveredValue153 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue151)).spr_u322C__u20DD__u3004_((int)(recoveredValue152));
                     com.spire.presentation.packages.sprwvn recoveredValue154 = ((com.spire.presentation.CellCollection)(recoveredValue153)).spr_u203C_;
                     com.spire.presentation.packages.sprwvn recoveredValue155 = recoveredValue154;
                     int recoveredValue156 = ((com.spire.presentation.Cell)(recoveredValue111)).getFirstColumnIndex();
                     int recoveredValue157 = (recoveredValue156 + 1);
                     int recoveredValue158 = ((com.spire.presentation.packages.sprwvn)(recoveredValue155)).size();
                     if (recoveredValue157 > recoveredValue158) {
                        com.spire.presentation.Cell recoveredValue159 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                        joinrecoveredValue160: {
                  if (recoveredValue159 == null) {
                           
                           break joinrecoveredValue160;
                        } else {
                           int recoveredValue162 = ((com.spire.presentation.Cell)(recoveredValue111)).getColSpan();
                           if (recoveredValue162 != 1) {
                              
                              break joinrecoveredValue160;
                           } else {
                              com.spire.presentation.Cell recoveredValue164 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                              int recoveredValue165 = ((com.spire.presentation.Cell)(recoveredValue164)).getRowSpan();
                              if (recoveredValue165 != 1) {
                                 
                                 break joinrecoveredValue160;
                              } else {
                                 com.spire.presentation.Cell recoveredValue167 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                 com.spire.presentation.Cell recoveredValue168 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                 int recoveredValue169 = ((com.spire.presentation.Cell)(recoveredValue168)).spr_u2031_;
                                 int recoveredValue170 = (recoveredValue169 - 1);
                                 ((com.spire.presentation.Cell)(recoveredValue167)).spr_u2031_ = recoveredValue170;
                                 
                                 break joinrecoveredValue160;
                              }
                           }
                        }
                        }
                        com.spire.presentation.Cell recoveredValue172 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u252C__u2157_();
                        int recoveredValue190;
                        joinrecoveredValue173: {
                  if (recoveredValue172 == null) {
                           recoveredValue190 = (int)(recoveredValue7);
                           break joinrecoveredValue173;
                        } else {
                           int recoveredValue175 = ((com.spire.presentation.Cell)(recoveredValue111)).getColSpan();
                           if (recoveredValue175 != 1) {
                              recoveredValue190 = (int)(recoveredValue7);
                              break joinrecoveredValue173;
                           } else {
                              com.spire.presentation.Cell recoveredValue177 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u252C__u2157_();
                              int recoveredValue178 = ((com.spire.presentation.Cell)(recoveredValue177)).getRowSpan();
                              if (recoveredValue178 <= 1) {
                                 recoveredValue190 = (int)(recoveredValue7);
                                 break joinrecoveredValue173;
                              } else {
                                 com.spire.presentation.Cell recoveredValue180 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                 com.spire.presentation.Cell recoveredValue181 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                 int recoveredValue182 = ((com.spire.presentation.Cell)(recoveredValue181)).spr_u2031_;
                                 int recoveredValue183 = (recoveredValue182 - 1);
                                 ((com.spire.presentation.Cell)(recoveredValue180)).spr_u2031_ = recoveredValue183;
                                 com.spire.presentation.Cell recoveredValue184 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                 int recoveredValue185 = ((com.spire.presentation.Cell)(recoveredValue184)).getRowSpan();
                                 int recoveredValue186 = (recoveredValue7 + recoveredValue185);
                                 int recoveredValue187 = (recoveredValue186 - 1);
                                 int recoveredValue188 = recoveredValue187;
                                 recoveredValue190 = (int)(recoveredValue188);
                                 break joinrecoveredValue173;
                              }
                           }
                        }
                        }
                        int recoveredValue191 = recoveredValue190 + (1);
                        int recoveredValue192 = (int)(recoveredValue191);
                        int recoveredValue193 = (int)(recoveredValue191);
                        recoveredValue7 = recoveredValue192;
                        recoveredValue8 = recoveredValue193;
                        continue looprecoveredValue9;
                     } else {
                        int recoveredValue194 = ((com.spire.presentation.Cell)(recoveredValue111)).getFirstColumnIndex();
                        int recoveredValue195 = (recoveredValue194 + 1);
                        java.lang.Object recoveredValue196 = ((com.spire.presentation.packages.sprwvn)(recoveredValue155)).get((int)(recoveredValue195));
                        com.spire.presentation.Cell recoveredValue197 = (com.spire.presentation.Cell)((java.lang.Object)(recoveredValue196));
                        com.spire.presentation.Cell recoveredValue198 = recoveredValue197;
                        ((com.spire.presentation.Cell)(recoveredValue198)).spr_u2046__u2158_((com.spire.presentation.Cell)(recoveredValue111));
                        int recoveredValue199 = ((com.spire.presentation.Cell)(recoveredValue111)).getColSpan();
                        int recoveredValue200 = (recoveredValue199 - 1);
                        ((com.spire.presentation.Cell)(recoveredValue198)).spr_u2031_ = recoveredValue200;
                        ((com.spire.presentation.Cell)(recoveredValue198)).spr_u2042_ = null;
                        int recoveredValue201 = ((com.spire.presentation.Cell)(recoveredValue198)).getFirstColumnIndex();
                        int recoveredValue202 = recoveredValue201;
                        int recoveredValue203 = (recoveredValue201 + 1);
                        int recoveredValue204 = recoveredValue203;
                        int recoveredValue205 = (int)(recoveredValue204);
                        int recoveredValue206 = (int)(recoveredValue203);
                        looprecoveredValue207: while (true) {
                           int recoveredValue208 = ((com.spire.presentation.packages.sprwvn)(recoveredValue155)).size();
                           if (recoveredValue206 >= recoveredValue208) {
                              int recoveredValue209 = ((com.spire.presentation.Cell)(recoveredValue111)).getRowSpan();
                              if (recoveredValue209 <= 1) {
                                 com.spire.presentation.Cell recoveredValue210 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                 joinrecoveredValue211: {
                           if (recoveredValue210 == null) {
                                    
                                    break joinrecoveredValue211;
                                 } else {
                                    int recoveredValue213 = ((com.spire.presentation.Cell)(recoveredValue111)).getColSpan();
                                    if (recoveredValue213 != 1) {
                                       
                                       break joinrecoveredValue211;
                                    } else {
                                       com.spire.presentation.Cell recoveredValue215 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                       int recoveredValue216 = ((com.spire.presentation.Cell)(recoveredValue215)).getRowSpan();
                                       if (recoveredValue216 != 1) {
                                          
                                          break joinrecoveredValue211;
                                       } else {
                                          com.spire.presentation.Cell recoveredValue218 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                          com.spire.presentation.Cell recoveredValue219 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                          int recoveredValue220 = ((com.spire.presentation.Cell)(recoveredValue219)).spr_u2031_;
                                          int recoveredValue221 = (recoveredValue220 - 1);
                                          ((com.spire.presentation.Cell)(recoveredValue218)).spr_u2031_ = recoveredValue221;
                                          
                                          break joinrecoveredValue211;
                                       }
                                    }
                                 }
                                 }
                                 com.spire.presentation.Cell recoveredValue223 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u252C__u2157_();
                                 int recoveredValue241;
                                 joinrecoveredValue224: {
                           if (recoveredValue223 == null) {
                                    recoveredValue241 = (int)(recoveredValue7);
                                    break joinrecoveredValue224;
                                 } else {
                                    int recoveredValue226 = ((com.spire.presentation.Cell)(recoveredValue111)).getColSpan();
                                    if (recoveredValue226 != 1) {
                                       recoveredValue241 = (int)(recoveredValue7);
                                       break joinrecoveredValue224;
                                    } else {
                                       com.spire.presentation.Cell recoveredValue228 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u252C__u2157_();
                                       int recoveredValue229 = ((com.spire.presentation.Cell)(recoveredValue228)).getRowSpan();
                                       if (recoveredValue229 <= 1) {
                                          recoveredValue241 = (int)(recoveredValue7);
                                          break joinrecoveredValue224;
                                       } else {
                                          com.spire.presentation.Cell recoveredValue231 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                          com.spire.presentation.Cell recoveredValue232 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                          int recoveredValue233 = ((com.spire.presentation.Cell)(recoveredValue232)).spr_u2031_;
                                          int recoveredValue234 = (recoveredValue233 - 1);
                                          ((com.spire.presentation.Cell)(recoveredValue231)).spr_u2031_ = recoveredValue234;
                                          com.spire.presentation.Cell recoveredValue235 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                          int recoveredValue236 = ((com.spire.presentation.Cell)(recoveredValue235)).getRowSpan();
                                          int recoveredValue237 = (recoveredValue7 + recoveredValue236);
                                          int recoveredValue238 = (recoveredValue237 - 1);
                                          int recoveredValue239 = recoveredValue238;
                                          recoveredValue241 = (int)(recoveredValue239);
                                          break joinrecoveredValue224;
                                       }
                                    }
                                 }
                                 }
                                 int recoveredValue242 = recoveredValue241 + (1);
                                 int recoveredValue243 = (int)(recoveredValue242);
                                 int recoveredValue244 = (int)(recoveredValue242);
                                 recoveredValue7 = recoveredValue243;
                                 recoveredValue8 = recoveredValue244;
                                 continue looprecoveredValue9;
                              } else {
                                 int recoveredValue245 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u00AE_;
                                 ((com.spire.presentation.Cell)(recoveredValue198)).spr_u00AE_ = recoveredValue245;
                                 int recoveredValue246 = ((com.spire.presentation.Cell)(recoveredValue111)).getFirstColumnIndex();
                                 int recoveredValue247 = (recoveredValue246 + 1);
                                 int recoveredValue248 = recoveredValue247;
                                 int recoveredValue249 = (int)(recoveredValue248);
                                 int recoveredValue250 = (int)(recoveredValue247);
                                 looprecoveredValue251: while (true) {
                                    int recoveredValue252 = ((com.spire.presentation.Cell)(recoveredValue111)).getFirstColumnIndex();
                                    int recoveredValue253 = ((com.spire.presentation.Cell)(recoveredValue111)).getColSpan();
                                    int recoveredValue254 = (recoveredValue252 + recoveredValue253);
                                    if (recoveredValue250 >= recoveredValue254) {
                                       com.spire.presentation.Cell recoveredValue255 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                       joinrecoveredValue256: {
                                 if (recoveredValue255 == null) {
                                          
                                          break joinrecoveredValue256;
                                       } else {
                                          int recoveredValue258 = ((com.spire.presentation.Cell)(recoveredValue111)).getColSpan();
                                          if (recoveredValue258 != 1) {
                                             
                                             break joinrecoveredValue256;
                                          } else {
                                             com.spire.presentation.Cell recoveredValue260 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                             int recoveredValue261 = ((com.spire.presentation.Cell)(recoveredValue260)).getRowSpan();
                                             if (recoveredValue261 != 1) {
                                                
                                                break joinrecoveredValue256;
                                             } else {
                                                com.spire.presentation.Cell recoveredValue263 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                                com.spire.presentation.Cell recoveredValue264 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                                int recoveredValue265 = ((com.spire.presentation.Cell)(recoveredValue264)).spr_u2031_;
                                                int recoveredValue266 = (recoveredValue265 - 1);
                                                ((com.spire.presentation.Cell)(recoveredValue263)).spr_u2031_ = recoveredValue266;
                                                
                                                break joinrecoveredValue256;
                                             }
                                          }
                                       }
                                       }
                                       com.spire.presentation.Cell recoveredValue268 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u252C__u2157_();
                                       int recoveredValue286;
                                       joinrecoveredValue269: {
                                 if (recoveredValue268 == null) {
                                          recoveredValue286 = (int)(recoveredValue7);
                                          break joinrecoveredValue269;
                                       } else {
                                          int recoveredValue271 = ((com.spire.presentation.Cell)(recoveredValue111)).getColSpan();
                                          if (recoveredValue271 != 1) {
                                             recoveredValue286 = (int)(recoveredValue7);
                                             break joinrecoveredValue269;
                                          } else {
                                             com.spire.presentation.Cell recoveredValue273 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u252C__u2157_();
                                             int recoveredValue274 = ((com.spire.presentation.Cell)(recoveredValue273)).getRowSpan();
                                             if (recoveredValue274 <= 1) {
                                                recoveredValue286 = (int)(recoveredValue7);
                                                break joinrecoveredValue269;
                                             } else {
                                                com.spire.presentation.Cell recoveredValue276 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                                com.spire.presentation.Cell recoveredValue277 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                                int recoveredValue278 = ((com.spire.presentation.Cell)(recoveredValue277)).spr_u2031_;
                                                int recoveredValue279 = (recoveredValue278 - 1);
                                                ((com.spire.presentation.Cell)(recoveredValue276)).spr_u2031_ = recoveredValue279;
                                                com.spire.presentation.Cell recoveredValue280 = ((com.spire.presentation.Cell)(recoveredValue111)).spr_u2042_;
                                                int recoveredValue281 = ((com.spire.presentation.Cell)(recoveredValue280)).getRowSpan();
                                                int recoveredValue282 = (recoveredValue7 + recoveredValue281);
                                                int recoveredValue283 = (recoveredValue282 - 1);
                                                int recoveredValue284 = recoveredValue283;
                                                recoveredValue286 = (int)(recoveredValue284);
                                                break joinrecoveredValue269;
                                             }
                                          }
                                       }
                                       }
                                       int recoveredValue287 = recoveredValue286 + (1);
                                       int recoveredValue288 = (int)(recoveredValue287);
                                       int recoveredValue289 = (int)(recoveredValue287);
                                       recoveredValue7 = recoveredValue288;
                                       recoveredValue8 = recoveredValue289;
                                       continue looprecoveredValue9;
                                    } else {
                                       com.spire.presentation.collections.ColumnCollection recoveredValue290 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getColumnsList();
                                       com.spire.presentation.TableColumn recoveredValue291 = ((com.spire.presentation.collections.ColumnCollection)(recoveredValue290)).spr_u322C__u20DD__u3004_((int)(recoveredValue249));
                                       com.spire.presentation.packages.sprwvn recoveredValue292 = ((com.spire.presentation.CellCollection)(recoveredValue291)).spr_u203C_;
                                       com.spire.presentation.packages.sprwvn recoveredValue293 = recoveredValue292;
                                       int recoveredValue294 = ((com.spire.presentation.Cell)(recoveredValue111)).getFirstRowIndex();
                                       int recoveredValue295 = (recoveredValue294 + 1);
                                       int recoveredValue296 = recoveredValue295;
                                       int recoveredValue297 = (int)(recoveredValue296);
                                       int recoveredValue298 = (int)(recoveredValue295);
                                       looprecoveredValue299: while (true) {
                                          int recoveredValue300 = ((com.spire.presentation.Cell)(recoveredValue111)).getFirstRowIndex();
                                          int recoveredValue301 = ((com.spire.presentation.Cell)(recoveredValue111)).getRowSpan();
                                          int recoveredValue302 = (recoveredValue300 + recoveredValue301);
                                          if (recoveredValue298 >= recoveredValue302) {
                                             int recoveredValue303 = recoveredValue249 + (1);
                                             int recoveredValue304 = (int)(recoveredValue303);
                                             int recoveredValue305 = (int)(recoveredValue303);
                                             recoveredValue249 = recoveredValue304;
                                             recoveredValue250 = recoveredValue305;
                                             continue looprecoveredValue251;
                                          } else {
                                             java.lang.Object recoveredValue306 = ((com.spire.presentation.packages.sprwvn)(recoveredValue293)).get((int)(recoveredValue297));
                                             com.spire.presentation.Cell recoveredValue307 = (com.spire.presentation.Cell)((java.lang.Object)(recoveredValue306));
                                             com.spire.presentation.Cell recoveredValue308 = recoveredValue307;
                                             com.spire.presentation.Cell recoveredValue309 = ((com.spire.presentation.Cell)(recoveredValue307)).spr_u252C__u2157_();
                                             joinrecoveredValue310: {
                                       if (((java.lang.Object)(recoveredValue309)) != ((java.lang.Object)(recoveredValue111))) {
                                                
                                                break joinrecoveredValue310;
                                             } else {
                                                ((com.spire.presentation.Cell)(recoveredValue308)).spr_u2042_ = recoveredValue198;
                                                
                                                break joinrecoveredValue310;
                                             }
                                             }
                                             int recoveredValue313 = recoveredValue297 + (1);
                                             int recoveredValue314 = (int)(recoveredValue313);
                                             int recoveredValue315 = (int)(recoveredValue313);
                                             recoveredValue297 = recoveredValue314;
                                             recoveredValue298 = recoveredValue315;
                                             continue looprecoveredValue299;
                                          }
                                       }
                                    }
                                 }
                              }
                           } else {
                              java.lang.Object recoveredValue316 = ((com.spire.presentation.packages.sprwvn)(recoveredValue155)).get((int)(recoveredValue205));
                              com.spire.presentation.Cell recoveredValue317 = (com.spire.presentation.Cell)((java.lang.Object)(recoveredValue316));
                              com.spire.presentation.Cell recoveredValue318 = recoveredValue317;
                              com.spire.presentation.Cell recoveredValue319 = ((com.spire.presentation.Cell)(recoveredValue317)).spr_u2042_;
                              joinrecoveredValue320: {
                        if (((java.lang.Object)(recoveredValue319)) != ((java.lang.Object)(recoveredValue111))) {
                                 
                                 break joinrecoveredValue320;
                              } else {
                                 ((com.spire.presentation.Cell)(recoveredValue318)).spr_u2042_ = recoveredValue198;
                                 
                                 break joinrecoveredValue320;
                              }
                              }
                              int recoveredValue323 = recoveredValue205 + (1);
                              int recoveredValue324 = (int)(recoveredValue323);
                              int recoveredValue325 = (int)(recoveredValue323);
                              recoveredValue205 = recoveredValue324;
                              recoveredValue206 = recoveredValue325;
                              continue looprecoveredValue207;
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue326 = (int)(arg0);
         looprecoveredValue327: while (true) {
            int recoveredValue328 = recoveredValue326;
            com.spire.presentation.TableColumn recoveredValue329 = ((com.spire.presentation.collections.ColumnList)(this)).get((int)(recoveredValue326));
            com.spire.presentation.TableColumn recoveredValue330 = recoveredValue329;
            int recoveredValue331 = 0;
            int recoveredValue332 = (int)(recoveredValue326);
            int recoveredValue333 = (int)(recoveredValue331);
            int recoveredValue334 = (int)(0);
            looprecoveredValue335: while (true) {
               int recoveredValue336 = ((com.spire.presentation.TableColumn)(recoveredValue330)).getCount();
               if (recoveredValue334 >= recoveredValue336) {
                  if (recoveredValue328 != recoveredValue332) {
                     int recoveredValue337 = (int)(recoveredValue332);
                     recoveredValue326 = recoveredValue337;
                     continue looprecoveredValue327;
                  } else {
                     int recoveredValue338 = (int)(recoveredValue5);
                     int recoveredValue339 = (int)(recoveredValue328);
                     com.spire.presentation.TableColumn recoveredValue340 = (com.spire.presentation.TableColumn)(recoveredValue330);
                     int recoveredValue341 = (int)(recoveredValue333);
                     looprecoveredValue342: while (true) {
                        int recoveredValue343 = recoveredValue338;
                        com.spire.presentation.TableColumn recoveredValue344 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue338));
                        com.spire.presentation.TableColumn recoveredValue345 = recoveredValue344;
                        int recoveredValue346 = 0;
                        int recoveredValue347 = (int)(recoveredValue338);
                        int recoveredValue348 = (int)(recoveredValue346);
                        int recoveredValue349 = (int)(0);
                        looprecoveredValue350: while (true) {
                           int recoveredValue351 = ((com.spire.presentation.TableColumn)(recoveredValue345)).getCount();
                           if (recoveredValue349 >= recoveredValue351) {
                              if (recoveredValue343 != recoveredValue347) {
                                 int recoveredValue352 = (int)(recoveredValue347);
                                 int recoveredValue353 = (int)(recoveredValue343);
                                 com.spire.presentation.TableColumn recoveredValue354 = (com.spire.presentation.TableColumn)(recoveredValue345);
                                 int recoveredValue355 = (int)(recoveredValue348);
                                 recoveredValue338 = recoveredValue352;
                                 recoveredValue339 = recoveredValue353;
                                 recoveredValue340 = recoveredValue354;
                                 recoveredValue341 = recoveredValue355;
                                 continue looprecoveredValue342;
                              } else {
                                 if (recoveredValue332 != 0) {
                                    com.spire.presentation.TableColumn recoveredValue356 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue347));
                                    double recoveredValue357 = ((com.spire.presentation.CellCollection)(recoveredValue356)).spr_u201D_;
                                    com.spire.presentation.TableColumn recoveredValue358 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue332));
                                    double recoveredValue359 = ((com.spire.presentation.CellCollection)(recoveredValue358)).spr_u201D_;
                                    double recoveredValue360 = (recoveredValue357 - recoveredValue359);
                                    double recoveredValue361 = recoveredValue360;
                                    com.spire.presentation.packages.sprwvn recoveredValue362 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u2031_;
                                    int recoveredValue363 = (recoveredValue347 - recoveredValue332);
                                    ((com.spire.presentation.packages.sprwvn)(recoveredValue362)).spr_u2523__u2510_((int)(recoveredValue332), (int)(recoveredValue363));
                                    int recoveredValue364 = 0;
                                    int recoveredValue365 = (int)(recoveredValue364);
                                    int recoveredValue366 = (int)(0);
                                    looprecoveredValue367: while (true) {
                                       com.spire.presentation.collections.TableRowCollection recoveredValue368 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                                       int recoveredValue369 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue368)).getCount();
                                       int recoveredValue370 = (recoveredValue369 + 1);
                                       if (recoveredValue366 >= recoveredValue370) {
                                          int recoveredValue371 = recoveredValue332;
                                          int recoveredValue372 = (int)(recoveredValue371);
                                          int recoveredValue373 = (int)(recoveredValue332);
                                          looprecoveredValue374: while (true) {
                                             int recoveredValue375 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                             int recoveredValue376 = (recoveredValue375 + 1);
                                             if (recoveredValue373 >= recoveredValue376) {
                                                int recoveredValue377 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                                joinrecoveredValue378: {
                                          if (recoveredValue377 <= 0) {
                                                   
                                                   break joinrecoveredValue378;
                                                } else {
                                                   com.spire.presentation.TableColumn recoveredValue380 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(0));
                                                   com.spire.presentation.packages.sprdgca recoveredValue381 = ((com.spire.presentation.CellCollection)(recoveredValue380)).spr_u2020_;
                                                   ((com.spire.presentation.packages.sprdgca)(recoveredValue381)).spr_u2527__u2153_();
                                                   
                                                   break joinrecoveredValue378;
                                                }
                                                }
                                                return;
                                             } else {
                                                com.spire.presentation.TableColumn recoveredValue383 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue372));
                                                double recoveredValue384 = ((com.spire.presentation.CellCollection)(recoveredValue383)).spr_u201D_;
                                                int recoveredValue385 = recoveredValue372 + (1);
                                                double recoveredValue386 = (recoveredValue384 - recoveredValue361);
                                                ((com.spire.presentation.CellCollection)(recoveredValue383)).spr_u201D_ = recoveredValue386;
                                                int recoveredValue387 = (int)(recoveredValue385);
                                                int recoveredValue388 = (int)(recoveredValue385);
                                                recoveredValue372 = recoveredValue387;
                                                recoveredValue373 = recoveredValue388;
                                                continue looprecoveredValue374;
                                             }
                                          }
                                       } else {
                                          int recoveredValue389 = recoveredValue332;
                                          int recoveredValue390 = (int)(recoveredValue389);
                                          int recoveredValue391 = (int)(recoveredValue332);
                                          looprecoveredValue392: while (true) {
                                             if (recoveredValue391 >= recoveredValue347) {
                                                int recoveredValue393 = recoveredValue365 + (1);
                                                int recoveredValue394 = (int)(recoveredValue393);
                                                int recoveredValue395 = (int)(recoveredValue393);
                                                recoveredValue365 = recoveredValue394;
                                                recoveredValue366 = recoveredValue395;
                                                continue looprecoveredValue367;
                                             } else {
                                                com.spire.presentation.collections.TableRowCollection recoveredValue396 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                                                com.spire.presentation.TableRow recoveredValue397 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue396)).spr_u322C__u20DD__u3004_((int)(recoveredValue365));
                                                com.spire.presentation.packages.sprwvn recoveredValue398 = ((com.spire.presentation.CellCollection)(recoveredValue397)).spr_u203C_;
                                                int recoveredValue399 = recoveredValue390 + (1);
                                                java.lang.Object recoveredValue400 = ((com.spire.presentation.packages.sprwvn)(recoveredValue398)).remove((int)(recoveredValue390));
                                                int recoveredValue401 = (int)(recoveredValue399);
                                                int recoveredValue402 = (int)(recoveredValue399);
                                                recoveredValue390 = recoveredValue401;
                                                recoveredValue391 = recoveredValue402;
                                                continue looprecoveredValue392;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue403 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                    int recoveredValue404 = (recoveredValue403 + 1);
                                    if (!(recoveredValue347 != recoveredValue404)) {
                                       com.spire.presentation.ShapeCollection recoveredValue405 = ((com.spire.presentation.Shape)(recoveredValue3)).spr_u00AC_;
                                       ((com.spire.presentation.ShapeCollection)(recoveredValue405)).remove((com.spire.presentation.IShape)(recoveredValue3));
                                       return;
                                    }
                                    com.spire.presentation.TableColumn recoveredValue406 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue347));
                                    double recoveredValue407 = ((com.spire.presentation.CellCollection)(recoveredValue406)).spr_u201D_;
                                    com.spire.presentation.TableColumn recoveredValue408 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue332));
                                    double recoveredValue409 = ((com.spire.presentation.CellCollection)(recoveredValue408)).spr_u201D_;
                                    double recoveredValue410 = (recoveredValue407 - recoveredValue409);
                                    double recoveredValue411 = recoveredValue410;
                                    com.spire.presentation.packages.sprwvn recoveredValue412 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u2031_;
                                    int recoveredValue413 = (recoveredValue347 - recoveredValue332);
                                    ((com.spire.presentation.packages.sprwvn)(recoveredValue412)).spr_u2523__u2510_((int)(recoveredValue332), (int)(recoveredValue413));
                                    int recoveredValue414 = 0;
                                    int recoveredValue415 = (int)(recoveredValue414);
                                    int recoveredValue416 = (int)(0);
                                    looprecoveredValue417: while (true) {
                                       com.spire.presentation.collections.TableRowCollection recoveredValue418 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                                       int recoveredValue419 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue418)).getCount();
                                       int recoveredValue420 = (recoveredValue419 + 1);
                                       if (recoveredValue416 >= recoveredValue420) {
                                          int recoveredValue421 = recoveredValue332;
                                          int recoveredValue422 = (int)(recoveredValue421);
                                          int recoveredValue423 = (int)(recoveredValue332);
                                          looprecoveredValue424: while (true) {
                                             int recoveredValue425 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                             int recoveredValue426 = (recoveredValue425 + 1);
                                             if (recoveredValue423 >= recoveredValue426) {
                                                int recoveredValue427 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                                joinrecoveredValue428: {
                                          if (recoveredValue427 <= 0) {
                                                   
                                                   break joinrecoveredValue428;
                                                } else {
                                                   com.spire.presentation.TableColumn recoveredValue430 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(0));
                                                   com.spire.presentation.packages.sprdgca recoveredValue431 = ((com.spire.presentation.CellCollection)(recoveredValue430)).spr_u2020_;
                                                   ((com.spire.presentation.packages.sprdgca)(recoveredValue431)).spr_u2527__u2153_();
                                                   
                                                   break joinrecoveredValue428;
                                                }
                                                }
                                                return;
                                             } else {
                                                com.spire.presentation.TableColumn recoveredValue433 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue422));
                                                double recoveredValue434 = ((com.spire.presentation.CellCollection)(recoveredValue433)).spr_u201D_;
                                                int recoveredValue435 = recoveredValue422 + (1);
                                                double recoveredValue436 = (recoveredValue434 - recoveredValue411);
                                                ((com.spire.presentation.CellCollection)(recoveredValue433)).spr_u201D_ = recoveredValue436;
                                                int recoveredValue437 = (int)(recoveredValue435);
                                                int recoveredValue438 = (int)(recoveredValue435);
                                                recoveredValue422 = recoveredValue437;
                                                recoveredValue423 = recoveredValue438;
                                                continue looprecoveredValue424;
                                             }
                                          }
                                       } else {
                                          int recoveredValue439 = recoveredValue332;
                                          int recoveredValue440 = (int)(recoveredValue439);
                                          int recoveredValue441 = (int)(recoveredValue332);
                                          looprecoveredValue442: while (true) {
                                             if (recoveredValue441 >= recoveredValue347) {
                                                int recoveredValue443 = recoveredValue415 + (1);
                                                int recoveredValue444 = (int)(recoveredValue443);
                                                int recoveredValue445 = (int)(recoveredValue443);
                                                recoveredValue415 = recoveredValue444;
                                                recoveredValue416 = recoveredValue445;
                                                continue looprecoveredValue417;
                                             } else {
                                                com.spire.presentation.collections.TableRowCollection recoveredValue446 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                                                com.spire.presentation.TableRow recoveredValue447 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue446)).spr_u322C__u20DD__u3004_((int)(recoveredValue415));
                                                com.spire.presentation.packages.sprwvn recoveredValue448 = ((com.spire.presentation.CellCollection)(recoveredValue447)).spr_u203C_;
                                                int recoveredValue449 = recoveredValue440 + (1);
                                                java.lang.Object recoveredValue450 = ((com.spire.presentation.packages.sprwvn)(recoveredValue448)).remove((int)(recoveredValue440));
                                                int recoveredValue451 = (int)(recoveredValue449);
                                                int recoveredValue452 = (int)(recoveredValue449);
                                                recoveredValue440 = recoveredValue451;
                                                recoveredValue441 = recoveredValue452;
                                                continue looprecoveredValue442;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           } else {
                              com.spire.presentation.Cell recoveredValue453 = ((com.spire.presentation.TableColumn)(recoveredValue345)).get((int)(recoveredValue348));
                              com.spire.presentation.Cell recoveredValue454 = recoveredValue453;
                              int recoveredValue455 = ((com.spire.presentation.Cell)(recoveredValue453)).getColSpan();
                              if (recoveredValue455 <= 1) {
                                 int recoveredValue456 = recoveredValue348 + (1);
                                 int recoveredValue457 = (int)(recoveredValue347);
                                 int recoveredValue458 = (int)(recoveredValue456);
                                 int recoveredValue459 = (int)(recoveredValue456);
                                 recoveredValue347 = recoveredValue457;
                                 recoveredValue348 = recoveredValue458;
                                 recoveredValue349 = recoveredValue459;
                                 continue looprecoveredValue350;
                              } else {
                                 com.spire.presentation.TableColumn recoveredValue460 = ((com.spire.presentation.Cell)(recoveredValue454)).spr_u2155__u2157_();
                                 if (((java.lang.Object)(recoveredValue460)) == ((java.lang.Object)(recoveredValue345))) {
                                    int recoveredValue461 = recoveredValue348 + (1);
                                    int recoveredValue462 = (int)(recoveredValue347);
                                    int recoveredValue463 = (int)(recoveredValue461);
                                    int recoveredValue464 = (int)(recoveredValue461);
                                    recoveredValue347 = recoveredValue462;
                                    recoveredValue348 = recoveredValue463;
                                    recoveredValue349 = recoveredValue464;
                                    continue looprecoveredValue350;
                                 } else {
                                    int recoveredValue465 = ((com.spire.presentation.Cell)(recoveredValue454)).getFirstColumnIndex();
                                    int recoveredValue466 = ((com.spire.presentation.Cell)(recoveredValue454)).getColSpan();
                                    int recoveredValue467 = (recoveredValue465 + recoveredValue466);
                                    int recoveredValue468 = recoveredValue467;
                                    if (recoveredValue343 != recoveredValue468) {
                                       int recoveredValue469 = (int)(recoveredValue468);
                                       int recoveredValue470 = (int)(recoveredValue343);
                                       com.spire.presentation.TableColumn recoveredValue471 = (com.spire.presentation.TableColumn)(recoveredValue345);
                                       int recoveredValue472 = (int)(recoveredValue348);
                                       recoveredValue338 = recoveredValue469;
                                       recoveredValue339 = recoveredValue470;
                                       recoveredValue340 = recoveredValue471;
                                       recoveredValue341 = recoveredValue472;
                                       continue looprecoveredValue342;
                                    } else {
                                       if (recoveredValue332 != 0) {
                                          com.spire.presentation.TableColumn recoveredValue473 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue468));
                                          double recoveredValue474 = ((com.spire.presentation.CellCollection)(recoveredValue473)).spr_u201D_;
                                          com.spire.presentation.TableColumn recoveredValue475 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue332));
                                          double recoveredValue476 = ((com.spire.presentation.CellCollection)(recoveredValue475)).spr_u201D_;
                                          double recoveredValue477 = (recoveredValue474 - recoveredValue476);
                                          double recoveredValue478 = recoveredValue477;
                                          com.spire.presentation.packages.sprwvn recoveredValue479 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u2031_;
                                          int recoveredValue480 = (recoveredValue468 - recoveredValue332);
                                          ((com.spire.presentation.packages.sprwvn)(recoveredValue479)).spr_u2523__u2510_((int)(recoveredValue332), (int)(recoveredValue480));
                                          int recoveredValue481 = 0;
                                          int recoveredValue482 = (int)(recoveredValue481);
                                          int recoveredValue483 = (int)(0);
                                          looprecoveredValue484: while (true) {
                                             com.spire.presentation.collections.TableRowCollection recoveredValue485 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                                             int recoveredValue486 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue485)).getCount();
                                             int recoveredValue487 = (recoveredValue486 + 1);
                                             if (recoveredValue483 >= recoveredValue487) {
                                                int recoveredValue488 = recoveredValue332;
                                                int recoveredValue489 = (int)(recoveredValue488);
                                                int recoveredValue490 = (int)(recoveredValue332);
                                                looprecoveredValue491: while (true) {
                                                   int recoveredValue492 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                                   int recoveredValue493 = (recoveredValue492 + 1);
                                                   if (recoveredValue490 >= recoveredValue493) {
                                                      int recoveredValue494 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                                      joinrecoveredValue495: {
                                                if (recoveredValue494 <= 0) {
                                                         
                                                         break joinrecoveredValue495;
                                                      } else {
                                                         com.spire.presentation.TableColumn recoveredValue497 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(0));
                                                         com.spire.presentation.packages.sprdgca recoveredValue498 = ((com.spire.presentation.CellCollection)(recoveredValue497)).spr_u2020_;
                                                         ((com.spire.presentation.packages.sprdgca)(recoveredValue498)).spr_u2527__u2153_();
                                                         
                                                         break joinrecoveredValue495;
                                                      }
                                                      }
                                                      return;
                                                   } else {
                                                      com.spire.presentation.TableColumn recoveredValue500 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue489));
                                                      double recoveredValue501 = ((com.spire.presentation.CellCollection)(recoveredValue500)).spr_u201D_;
                                                      int recoveredValue502 = recoveredValue489 + (1);
                                                      double recoveredValue503 = (recoveredValue501 - recoveredValue478);
                                                      ((com.spire.presentation.CellCollection)(recoveredValue500)).spr_u201D_ = recoveredValue503;
                                                      int recoveredValue504 = (int)(recoveredValue502);
                                                      int recoveredValue505 = (int)(recoveredValue502);
                                                      recoveredValue489 = recoveredValue504;
                                                      recoveredValue490 = recoveredValue505;
                                                      continue looprecoveredValue491;
                                                   }
                                                }
                                             } else {
                                                int recoveredValue506 = recoveredValue332;
                                                int recoveredValue507 = (int)(recoveredValue506);
                                                int recoveredValue508 = (int)(recoveredValue332);
                                                looprecoveredValue509: while (true) {
                                                   if (recoveredValue508 >= recoveredValue468) {
                                                      int recoveredValue510 = recoveredValue482 + (1);
                                                      int recoveredValue511 = (int)(recoveredValue510);
                                                      int recoveredValue512 = (int)(recoveredValue510);
                                                      recoveredValue482 = recoveredValue511;
                                                      recoveredValue483 = recoveredValue512;
                                                      continue looprecoveredValue484;
                                                   } else {
                                                      com.spire.presentation.collections.TableRowCollection recoveredValue513 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                                                      com.spire.presentation.TableRow recoveredValue514 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue513)).spr_u322C__u20DD__u3004_((int)(recoveredValue482));
                                                      com.spire.presentation.packages.sprwvn recoveredValue515 = ((com.spire.presentation.CellCollection)(recoveredValue514)).spr_u203C_;
                                                      int recoveredValue516 = recoveredValue507 + (1);
                                                      java.lang.Object recoveredValue517 = ((com.spire.presentation.packages.sprwvn)(recoveredValue515)).remove((int)(recoveredValue507));
                                                      int recoveredValue518 = (int)(recoveredValue516);
                                                      int recoveredValue519 = (int)(recoveredValue516);
                                                      recoveredValue507 = recoveredValue518;
                                                      recoveredValue508 = recoveredValue519;
                                                      continue looprecoveredValue509;
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          int recoveredValue520 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                          int recoveredValue521 = (recoveredValue520 + 1);
                                          if (!(recoveredValue468 != recoveredValue521)) {
                                             com.spire.presentation.ShapeCollection recoveredValue522 = ((com.spire.presentation.Shape)(recoveredValue3)).spr_u00AC_;
                                             ((com.spire.presentation.ShapeCollection)(recoveredValue522)).remove((com.spire.presentation.IShape)(recoveredValue3));
                                             return;
                                          }
                                          com.spire.presentation.TableColumn recoveredValue523 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue468));
                                          double recoveredValue524 = ((com.spire.presentation.CellCollection)(recoveredValue523)).spr_u201D_;
                                          com.spire.presentation.TableColumn recoveredValue525 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue332));
                                          double recoveredValue526 = ((com.spire.presentation.CellCollection)(recoveredValue525)).spr_u201D_;
                                          double recoveredValue527 = (recoveredValue524 - recoveredValue526);
                                          double recoveredValue528 = recoveredValue527;
                                          com.spire.presentation.packages.sprwvn recoveredValue529 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u2031_;
                                          int recoveredValue530 = (recoveredValue468 - recoveredValue332);
                                          ((com.spire.presentation.packages.sprwvn)(recoveredValue529)).spr_u2523__u2510_((int)(recoveredValue332), (int)(recoveredValue530));
                                          int recoveredValue531 = 0;
                                          int recoveredValue532 = (int)(recoveredValue531);
                                          int recoveredValue533 = (int)(0);
                                          looprecoveredValue534: while (true) {
                                             com.spire.presentation.collections.TableRowCollection recoveredValue535 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                                             int recoveredValue536 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue535)).getCount();
                                             int recoveredValue537 = (recoveredValue536 + 1);
                                             if (recoveredValue533 >= recoveredValue537) {
                                                int recoveredValue538 = recoveredValue332;
                                                int recoveredValue539 = (int)(recoveredValue538);
                                                int recoveredValue540 = (int)(recoveredValue332);
                                                looprecoveredValue541: while (true) {
                                                   int recoveredValue542 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                                   int recoveredValue543 = (recoveredValue542 + 1);
                                                   if (recoveredValue540 >= recoveredValue543) {
                                                      int recoveredValue544 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                                      joinrecoveredValue545: {
                                                if (recoveredValue544 <= 0) {
                                                         
                                                         break joinrecoveredValue545;
                                                      } else {
                                                         com.spire.presentation.TableColumn recoveredValue547 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(0));
                                                         com.spire.presentation.packages.sprdgca recoveredValue548 = ((com.spire.presentation.CellCollection)(recoveredValue547)).spr_u2020_;
                                                         ((com.spire.presentation.packages.sprdgca)(recoveredValue548)).spr_u2527__u2153_();
                                                         
                                                         break joinrecoveredValue545;
                                                      }
                                                      }
                                                      return;
                                                   } else {
                                                      com.spire.presentation.TableColumn recoveredValue550 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue539));
                                                      double recoveredValue551 = ((com.spire.presentation.CellCollection)(recoveredValue550)).spr_u201D_;
                                                      int recoveredValue552 = recoveredValue539 + (1);
                                                      double recoveredValue553 = (recoveredValue551 - recoveredValue528);
                                                      ((com.spire.presentation.CellCollection)(recoveredValue550)).spr_u201D_ = recoveredValue553;
                                                      int recoveredValue554 = (int)(recoveredValue552);
                                                      int recoveredValue555 = (int)(recoveredValue552);
                                                      recoveredValue539 = recoveredValue554;
                                                      recoveredValue540 = recoveredValue555;
                                                      continue looprecoveredValue541;
                                                   }
                                                }
                                             } else {
                                                int recoveredValue556 = recoveredValue332;
                                                int recoveredValue557 = (int)(recoveredValue556);
                                                int recoveredValue558 = (int)(recoveredValue332);
                                                looprecoveredValue559: while (true) {
                                                   if (recoveredValue558 >= recoveredValue468) {
                                                      int recoveredValue560 = recoveredValue532 + (1);
                                                      int recoveredValue561 = (int)(recoveredValue560);
                                                      int recoveredValue562 = (int)(recoveredValue560);
                                                      recoveredValue532 = recoveredValue561;
                                                      recoveredValue533 = recoveredValue562;
                                                      continue looprecoveredValue534;
                                                   } else {
                                                      com.spire.presentation.collections.TableRowCollection recoveredValue563 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                                                      com.spire.presentation.TableRow recoveredValue564 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue563)).spr_u322C__u20DD__u3004_((int)(recoveredValue532));
                                                      com.spire.presentation.packages.sprwvn recoveredValue565 = ((com.spire.presentation.CellCollection)(recoveredValue564)).spr_u203C_;
                                                      int recoveredValue566 = recoveredValue557 + (1);
                                                      java.lang.Object recoveredValue567 = ((com.spire.presentation.packages.sprwvn)(recoveredValue565)).remove((int)(recoveredValue557));
                                                      int recoveredValue568 = (int)(recoveredValue566);
                                                      int recoveredValue569 = (int)(recoveredValue566);
                                                      recoveredValue557 = recoveredValue568;
                                                      recoveredValue558 = recoveredValue569;
                                                      continue looprecoveredValue559;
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
                  }
               } else {
                  com.spire.presentation.Cell recoveredValue570 = ((com.spire.presentation.TableColumn)(recoveredValue330)).get((int)(recoveredValue333));
                  com.spire.presentation.Cell recoveredValue571 = recoveredValue570;
                  int recoveredValue572 = ((com.spire.presentation.Cell)(recoveredValue570)).getColSpan();
                  if (recoveredValue572 <= 1) {
                     int recoveredValue573 = recoveredValue333 + (1);
                     int recoveredValue574 = (int)(recoveredValue332);
                     int recoveredValue575 = (int)(recoveredValue573);
                     int recoveredValue576 = (int)(recoveredValue573);
                     recoveredValue332 = recoveredValue574;
                     recoveredValue333 = recoveredValue575;
                     recoveredValue334 = recoveredValue576;
                     continue looprecoveredValue335;
                  } else {
                     com.spire.presentation.TableColumn recoveredValue577 = ((com.spire.presentation.Cell)(recoveredValue571)).spr_u2155__u2157_();
                     if (((java.lang.Object)(recoveredValue577)) == ((java.lang.Object)(recoveredValue330))) {
                        int recoveredValue578 = recoveredValue333 + (1);
                        int recoveredValue579 = (int)(recoveredValue332);
                        int recoveredValue580 = (int)(recoveredValue578);
                        int recoveredValue581 = (int)(recoveredValue578);
                        recoveredValue332 = recoveredValue579;
                        recoveredValue333 = recoveredValue580;
                        recoveredValue334 = recoveredValue581;
                        continue looprecoveredValue335;
                     } else {
                        int recoveredValue582 = ((com.spire.presentation.Cell)(recoveredValue571)).getFirstColumnIndex();
                        int recoveredValue583 = recoveredValue582;
                        if (recoveredValue582 >= recoveredValue332) {
                           int recoveredValue584 = recoveredValue333 + (1);
                           int recoveredValue585 = (int)(recoveredValue332);
                           int recoveredValue586 = (int)(recoveredValue584);
                           int recoveredValue587 = (int)(recoveredValue584);
                           recoveredValue332 = recoveredValue585;
                           recoveredValue333 = recoveredValue586;
                           recoveredValue334 = recoveredValue587;
                           continue looprecoveredValue335;
                        } else {
                           int recoveredValue588 = recoveredValue583;
                           if (recoveredValue328 != recoveredValue588) {
                              int recoveredValue589 = (int)(recoveredValue588);
                              recoveredValue326 = recoveredValue589;
                              continue looprecoveredValue327;
                           } else {
                              int recoveredValue590 = (int)(recoveredValue5);
                              int recoveredValue591 = (int)(recoveredValue328);
                              com.spire.presentation.TableColumn recoveredValue592 = (com.spire.presentation.TableColumn)(recoveredValue330);
                              int recoveredValue593 = (int)(recoveredValue333);
                              looprecoveredValue594: while (true) {
                                 int recoveredValue595 = recoveredValue590;
                                 com.spire.presentation.TableColumn recoveredValue596 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue590));
                                 com.spire.presentation.TableColumn recoveredValue597 = recoveredValue596;
                                 int recoveredValue598 = 0;
                                 int recoveredValue599 = (int)(recoveredValue590);
                                 int recoveredValue600 = (int)(recoveredValue598);
                                 int recoveredValue601 = (int)(0);
                                 looprecoveredValue602: while (true) {
                                    int recoveredValue603 = ((com.spire.presentation.TableColumn)(recoveredValue597)).getCount();
                                    if (recoveredValue601 >= recoveredValue603) {
                                       if (recoveredValue595 != recoveredValue599) {
                                          int recoveredValue604 = (int)(recoveredValue599);
                                          int recoveredValue605 = (int)(recoveredValue595);
                                          com.spire.presentation.TableColumn recoveredValue606 = (com.spire.presentation.TableColumn)(recoveredValue597);
                                          int recoveredValue607 = (int)(recoveredValue600);
                                          recoveredValue590 = recoveredValue604;
                                          recoveredValue591 = recoveredValue605;
                                          recoveredValue592 = recoveredValue606;
                                          recoveredValue593 = recoveredValue607;
                                          continue looprecoveredValue594;
                                       } else {
                                          if (recoveredValue588 != 0) {
                                             com.spire.presentation.TableColumn recoveredValue608 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue599));
                                             double recoveredValue609 = ((com.spire.presentation.CellCollection)(recoveredValue608)).spr_u201D_;
                                             com.spire.presentation.TableColumn recoveredValue610 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue588));
                                             double recoveredValue611 = ((com.spire.presentation.CellCollection)(recoveredValue610)).spr_u201D_;
                                             double recoveredValue612 = (recoveredValue609 - recoveredValue611);
                                             double recoveredValue613 = recoveredValue612;
                                             com.spire.presentation.packages.sprwvn recoveredValue614 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u2031_;
                                             int recoveredValue615 = (recoveredValue599 - recoveredValue588);
                                             ((com.spire.presentation.packages.sprwvn)(recoveredValue614)).spr_u2523__u2510_((int)(recoveredValue588), (int)(recoveredValue615));
                                             int recoveredValue616 = 0;
                                             int recoveredValue617 = (int)(recoveredValue616);
                                             int recoveredValue618 = (int)(0);
                                             looprecoveredValue619: while (true) {
                                                com.spire.presentation.collections.TableRowCollection recoveredValue620 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                                                int recoveredValue621 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue620)).getCount();
                                                int recoveredValue622 = (recoveredValue621 + 1);
                                                if (recoveredValue618 >= recoveredValue622) {
                                                   int recoveredValue623 = recoveredValue588;
                                                   int recoveredValue624 = (int)(recoveredValue623);
                                                   int recoveredValue625 = (int)(recoveredValue588);
                                                   looprecoveredValue626: while (true) {
                                                      int recoveredValue627 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                                      int recoveredValue628 = (recoveredValue627 + 1);
                                                      if (recoveredValue625 >= recoveredValue628) {
                                                         int recoveredValue629 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                                         joinrecoveredValue630: {
                                                   if (recoveredValue629 <= 0) {
                                                            
                                                            break joinrecoveredValue630;
                                                         } else {
                                                            com.spire.presentation.TableColumn recoveredValue632 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(0));
                                                            com.spire.presentation.packages.sprdgca recoveredValue633 = ((com.spire.presentation.CellCollection)(recoveredValue632)).spr_u2020_;
                                                            ((com.spire.presentation.packages.sprdgca)(recoveredValue633)).spr_u2527__u2153_();
                                                            
                                                            break joinrecoveredValue630;
                                                         }
                                                         }
                                                         return;
                                                      } else {
                                                         com.spire.presentation.TableColumn recoveredValue635 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue624));
                                                         double recoveredValue636 = ((com.spire.presentation.CellCollection)(recoveredValue635)).spr_u201D_;
                                                         int recoveredValue637 = recoveredValue624 + (1);
                                                         double recoveredValue638 = (recoveredValue636 - recoveredValue613);
                                                         ((com.spire.presentation.CellCollection)(recoveredValue635)).spr_u201D_ = recoveredValue638;
                                                         int recoveredValue639 = (int)(recoveredValue637);
                                                         int recoveredValue640 = (int)(recoveredValue637);
                                                         recoveredValue624 = recoveredValue639;
                                                         recoveredValue625 = recoveredValue640;
                                                         continue looprecoveredValue626;
                                                      }
                                                   }
                                                } else {
                                                   int recoveredValue641 = recoveredValue588;
                                                   int recoveredValue642 = (int)(recoveredValue641);
                                                   int recoveredValue643 = (int)(recoveredValue588);
                                                   looprecoveredValue644: while (true) {
                                                      if (recoveredValue643 >= recoveredValue599) {
                                                         int recoveredValue645 = recoveredValue617 + (1);
                                                         int recoveredValue646 = (int)(recoveredValue645);
                                                         int recoveredValue647 = (int)(recoveredValue645);
                                                         recoveredValue617 = recoveredValue646;
                                                         recoveredValue618 = recoveredValue647;
                                                         continue looprecoveredValue619;
                                                      } else {
                                                         com.spire.presentation.collections.TableRowCollection recoveredValue648 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                                                         com.spire.presentation.TableRow recoveredValue649 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue648)).spr_u322C__u20DD__u3004_((int)(recoveredValue617));
                                                         com.spire.presentation.packages.sprwvn recoveredValue650 = ((com.spire.presentation.CellCollection)(recoveredValue649)).spr_u203C_;
                                                         int recoveredValue651 = recoveredValue642 + (1);
                                                         java.lang.Object recoveredValue652 = ((com.spire.presentation.packages.sprwvn)(recoveredValue650)).remove((int)(recoveredValue642));
                                                         int recoveredValue653 = (int)(recoveredValue651);
                                                         int recoveredValue654 = (int)(recoveredValue651);
                                                         recoveredValue642 = recoveredValue653;
                                                         recoveredValue643 = recoveredValue654;
                                                         continue looprecoveredValue644;
                                                      }
                                                   }
                                                }
                                             }
                                          } else {
                                             int recoveredValue655 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                             int recoveredValue656 = (recoveredValue655 + 1);
                                             if (!(recoveredValue599 != recoveredValue656)) {
                                                com.spire.presentation.ShapeCollection recoveredValue657 = ((com.spire.presentation.Shape)(recoveredValue3)).spr_u00AC_;
                                                ((com.spire.presentation.ShapeCollection)(recoveredValue657)).remove((com.spire.presentation.IShape)(recoveredValue3));
                                                return;
                                             }
                                             com.spire.presentation.TableColumn recoveredValue658 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue599));
                                             double recoveredValue659 = ((com.spire.presentation.CellCollection)(recoveredValue658)).spr_u201D_;
                                             com.spire.presentation.TableColumn recoveredValue660 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue588));
                                             double recoveredValue661 = ((com.spire.presentation.CellCollection)(recoveredValue660)).spr_u201D_;
                                             double recoveredValue662 = (recoveredValue659 - recoveredValue661);
                                             double recoveredValue663 = recoveredValue662;
                                             com.spire.presentation.packages.sprwvn recoveredValue664 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u2031_;
                                             int recoveredValue665 = (recoveredValue599 - recoveredValue588);
                                             ((com.spire.presentation.packages.sprwvn)(recoveredValue664)).spr_u2523__u2510_((int)(recoveredValue588), (int)(recoveredValue665));
                                             int recoveredValue666 = 0;
                                             int recoveredValue667 = (int)(recoveredValue666);
                                             int recoveredValue668 = (int)(0);
                                             looprecoveredValue669: while (true) {
                                                com.spire.presentation.collections.TableRowCollection recoveredValue670 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                                                int recoveredValue671 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue670)).getCount();
                                                int recoveredValue672 = (recoveredValue671 + 1);
                                                if (recoveredValue668 >= recoveredValue672) {
                                                   int recoveredValue673 = recoveredValue588;
                                                   int recoveredValue674 = (int)(recoveredValue673);
                                                   int recoveredValue675 = (int)(recoveredValue588);
                                                   looprecoveredValue676: while (true) {
                                                      int recoveredValue677 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                                      int recoveredValue678 = (recoveredValue677 + 1);
                                                      if (recoveredValue675 >= recoveredValue678) {
                                                         int recoveredValue679 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                                         joinrecoveredValue680: {
                                                   if (recoveredValue679 <= 0) {
                                                            
                                                            break joinrecoveredValue680;
                                                         } else {
                                                            com.spire.presentation.TableColumn recoveredValue682 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(0));
                                                            com.spire.presentation.packages.sprdgca recoveredValue683 = ((com.spire.presentation.CellCollection)(recoveredValue682)).spr_u2020_;
                                                            ((com.spire.presentation.packages.sprdgca)(recoveredValue683)).spr_u2527__u2153_();
                                                            
                                                            break joinrecoveredValue680;
                                                         }
                                                         }
                                                         return;
                                                      } else {
                                                         com.spire.presentation.TableColumn recoveredValue685 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue674));
                                                         double recoveredValue686 = ((com.spire.presentation.CellCollection)(recoveredValue685)).spr_u201D_;
                                                         int recoveredValue687 = recoveredValue674 + (1);
                                                         double recoveredValue688 = (recoveredValue686 - recoveredValue663);
                                                         ((com.spire.presentation.CellCollection)(recoveredValue685)).spr_u201D_ = recoveredValue688;
                                                         int recoveredValue689 = (int)(recoveredValue687);
                                                         int recoveredValue690 = (int)(recoveredValue687);
                                                         recoveredValue674 = recoveredValue689;
                                                         recoveredValue675 = recoveredValue690;
                                                         continue looprecoveredValue676;
                                                      }
                                                   }
                                                } else {
                                                   int recoveredValue691 = recoveredValue588;
                                                   int recoveredValue692 = (int)(recoveredValue691);
                                                   int recoveredValue693 = (int)(recoveredValue588);
                                                   looprecoveredValue694: while (true) {
                                                      if (recoveredValue693 >= recoveredValue599) {
                                                         int recoveredValue695 = recoveredValue667 + (1);
                                                         int recoveredValue696 = (int)(recoveredValue695);
                                                         int recoveredValue697 = (int)(recoveredValue695);
                                                         recoveredValue667 = recoveredValue696;
                                                         recoveredValue668 = recoveredValue697;
                                                         continue looprecoveredValue669;
                                                      } else {
                                                         com.spire.presentation.collections.TableRowCollection recoveredValue698 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                                                         com.spire.presentation.TableRow recoveredValue699 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue698)).spr_u322C__u20DD__u3004_((int)(recoveredValue667));
                                                         com.spire.presentation.packages.sprwvn recoveredValue700 = ((com.spire.presentation.CellCollection)(recoveredValue699)).spr_u203C_;
                                                         int recoveredValue701 = recoveredValue692 + (1);
                                                         java.lang.Object recoveredValue702 = ((com.spire.presentation.packages.sprwvn)(recoveredValue700)).remove((int)(recoveredValue692));
                                                         int recoveredValue703 = (int)(recoveredValue701);
                                                         int recoveredValue704 = (int)(recoveredValue701);
                                                         recoveredValue692 = recoveredValue703;
                                                         recoveredValue693 = recoveredValue704;
                                                         continue looprecoveredValue694;
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.Cell recoveredValue705 = ((com.spire.presentation.TableColumn)(recoveredValue597)).get((int)(recoveredValue600));
                                       com.spire.presentation.Cell recoveredValue706 = recoveredValue705;
                                       int recoveredValue707 = ((com.spire.presentation.Cell)(recoveredValue705)).getColSpan();
                                       if (recoveredValue707 <= 1) {
                                          int recoveredValue708 = recoveredValue600 + (1);
                                          int recoveredValue709 = (int)(recoveredValue599);
                                          int recoveredValue710 = (int)(recoveredValue708);
                                          int recoveredValue711 = (int)(recoveredValue708);
                                          recoveredValue599 = recoveredValue709;
                                          recoveredValue600 = recoveredValue710;
                                          recoveredValue601 = recoveredValue711;
                                          continue looprecoveredValue602;
                                       } else {
                                          com.spire.presentation.TableColumn recoveredValue712 = ((com.spire.presentation.Cell)(recoveredValue706)).spr_u2155__u2157_();
                                          if (((java.lang.Object)(recoveredValue712)) == ((java.lang.Object)(recoveredValue597))) {
                                             int recoveredValue713 = recoveredValue600 + (1);
                                             int recoveredValue714 = (int)(recoveredValue599);
                                             int recoveredValue715 = (int)(recoveredValue713);
                                             int recoveredValue716 = (int)(recoveredValue713);
                                             recoveredValue599 = recoveredValue714;
                                             recoveredValue600 = recoveredValue715;
                                             recoveredValue601 = recoveredValue716;
                                             continue looprecoveredValue602;
                                          } else {
                                             int recoveredValue717 = ((com.spire.presentation.Cell)(recoveredValue706)).getFirstColumnIndex();
                                             int recoveredValue718 = ((com.spire.presentation.Cell)(recoveredValue706)).getColSpan();
                                             int recoveredValue719 = (recoveredValue717 + recoveredValue718);
                                             int recoveredValue720 = recoveredValue719;
                                             if (recoveredValue595 != recoveredValue720) {
                                                int recoveredValue721 = (int)(recoveredValue720);
                                                int recoveredValue722 = (int)(recoveredValue595);
                                                com.spire.presentation.TableColumn recoveredValue723 = (com.spire.presentation.TableColumn)(recoveredValue597);
                                                int recoveredValue724 = (int)(recoveredValue600);
                                                recoveredValue590 = recoveredValue721;
                                                recoveredValue591 = recoveredValue722;
                                                recoveredValue592 = recoveredValue723;
                                                recoveredValue593 = recoveredValue724;
                                                continue looprecoveredValue594;
                                             } else {
                                                if (recoveredValue588 != 0) {
                                                   com.spire.presentation.TableColumn recoveredValue725 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue720));
                                                   double recoveredValue726 = ((com.spire.presentation.CellCollection)(recoveredValue725)).spr_u201D_;
                                                   com.spire.presentation.TableColumn recoveredValue727 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue588));
                                                   double recoveredValue728 = ((com.spire.presentation.CellCollection)(recoveredValue727)).spr_u201D_;
                                                   double recoveredValue729 = (recoveredValue726 - recoveredValue728);
                                                   double recoveredValue730 = recoveredValue729;
                                                   com.spire.presentation.packages.sprwvn recoveredValue731 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u2031_;
                                                   int recoveredValue732 = (recoveredValue720 - recoveredValue588);
                                                   ((com.spire.presentation.packages.sprwvn)(recoveredValue731)).spr_u2523__u2510_((int)(recoveredValue588), (int)(recoveredValue732));
                                                   int recoveredValue733 = 0;
                                                   int recoveredValue734 = (int)(recoveredValue733);
                                                   int recoveredValue735 = (int)(0);
                                                   looprecoveredValue736: while (true) {
                                                      com.spire.presentation.collections.TableRowCollection recoveredValue737 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                                                      int recoveredValue738 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue737)).getCount();
                                                      int recoveredValue739 = (recoveredValue738 + 1);
                                                      if (recoveredValue735 >= recoveredValue739) {
                                                         int recoveredValue740 = recoveredValue588;
                                                         int recoveredValue741 = (int)(recoveredValue740);
                                                         int recoveredValue742 = (int)(recoveredValue588);
                                                         looprecoveredValue743: while (true) {
                                                            int recoveredValue744 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                                            int recoveredValue745 = (recoveredValue744 + 1);
                                                            if (recoveredValue742 >= recoveredValue745) {
                                                               int recoveredValue746 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                                               joinrecoveredValue747: {
                                                         if (recoveredValue746 <= 0) {
                                                                  
                                                                  break joinrecoveredValue747;
                                                               } else {
                                                                  com.spire.presentation.TableColumn recoveredValue749 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(0));
                                                                  com.spire.presentation.packages.sprdgca recoveredValue750 = ((com.spire.presentation.CellCollection)(recoveredValue749)).spr_u2020_;
                                                                  ((com.spire.presentation.packages.sprdgca)(recoveredValue750)).spr_u2527__u2153_();
                                                                  
                                                                  break joinrecoveredValue747;
                                                               }
                                                               }
                                                               return;
                                                            } else {
                                                               com.spire.presentation.TableColumn recoveredValue752 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue741));
                                                               double recoveredValue753 = ((com.spire.presentation.CellCollection)(recoveredValue752)).spr_u201D_;
                                                               int recoveredValue754 = recoveredValue741 + (1);
                                                               double recoveredValue755 = (recoveredValue753 - recoveredValue730);
                                                               ((com.spire.presentation.CellCollection)(recoveredValue752)).spr_u201D_ = recoveredValue755;
                                                               int recoveredValue756 = (int)(recoveredValue754);
                                                               int recoveredValue757 = (int)(recoveredValue754);
                                                               recoveredValue741 = recoveredValue756;
                                                               recoveredValue742 = recoveredValue757;
                                                               continue looprecoveredValue743;
                                                            }
                                                         }
                                                      } else {
                                                         int recoveredValue758 = recoveredValue588;
                                                         int recoveredValue759 = (int)(recoveredValue758);
                                                         int recoveredValue760 = (int)(recoveredValue588);
                                                         looprecoveredValue761: while (true) {
                                                            if (recoveredValue760 >= recoveredValue720) {
                                                               int recoveredValue762 = recoveredValue734 + (1);
                                                               int recoveredValue763 = (int)(recoveredValue762);
                                                               int recoveredValue764 = (int)(recoveredValue762);
                                                               recoveredValue734 = recoveredValue763;
                                                               recoveredValue735 = recoveredValue764;
                                                               continue looprecoveredValue736;
                                                            } else {
                                                               com.spire.presentation.collections.TableRowCollection recoveredValue765 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                                                               com.spire.presentation.TableRow recoveredValue766 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue765)).spr_u322C__u20DD__u3004_((int)(recoveredValue734));
                                                               com.spire.presentation.packages.sprwvn recoveredValue767 = ((com.spire.presentation.CellCollection)(recoveredValue766)).spr_u203C_;
                                                               int recoveredValue768 = recoveredValue759 + (1);
                                                               java.lang.Object recoveredValue769 = ((com.spire.presentation.packages.sprwvn)(recoveredValue767)).remove((int)(recoveredValue759));
                                                               int recoveredValue770 = (int)(recoveredValue768);
                                                               int recoveredValue771 = (int)(recoveredValue768);
                                                               recoveredValue759 = recoveredValue770;
                                                               recoveredValue760 = recoveredValue771;
                                                               continue looprecoveredValue761;
                                                            }
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   int recoveredValue772 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                                   int recoveredValue773 = (recoveredValue772 + 1);
                                                   if (!(recoveredValue720 != recoveredValue773)) {
                                                      com.spire.presentation.ShapeCollection recoveredValue774 = ((com.spire.presentation.Shape)(recoveredValue3)).spr_u00AC_;
                                                      ((com.spire.presentation.ShapeCollection)(recoveredValue774)).remove((com.spire.presentation.IShape)(recoveredValue3));
                                                      return;
                                                   }
                                                   com.spire.presentation.TableColumn recoveredValue775 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue720));
                                                   double recoveredValue776 = ((com.spire.presentation.CellCollection)(recoveredValue775)).spr_u201D_;
                                                   com.spire.presentation.TableColumn recoveredValue777 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue588));
                                                   double recoveredValue778 = ((com.spire.presentation.CellCollection)(recoveredValue777)).spr_u201D_;
                                                   double recoveredValue779 = (recoveredValue776 - recoveredValue778);
                                                   double recoveredValue780 = recoveredValue779;
                                                   com.spire.presentation.packages.sprwvn recoveredValue781 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u2031_;
                                                   int recoveredValue782 = (recoveredValue720 - recoveredValue588);
                                                   ((com.spire.presentation.packages.sprwvn)(recoveredValue781)).spr_u2523__u2510_((int)(recoveredValue588), (int)(recoveredValue782));
                                                   int recoveredValue783 = 0;
                                                   int recoveredValue784 = (int)(recoveredValue783);
                                                   int recoveredValue785 = (int)(0);
                                                   looprecoveredValue786: while (true) {
                                                      com.spire.presentation.collections.TableRowCollection recoveredValue787 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                                                      int recoveredValue788 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue787)).getCount();
                                                      int recoveredValue789 = (recoveredValue788 + 1);
                                                      if (recoveredValue785 >= recoveredValue789) {
                                                         int recoveredValue790 = recoveredValue588;
                                                         int recoveredValue791 = (int)(recoveredValue790);
                                                         int recoveredValue792 = (int)(recoveredValue588);
                                                         looprecoveredValue793: while (true) {
                                                            int recoveredValue794 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                                            int recoveredValue795 = (recoveredValue794 + 1);
                                                            if (recoveredValue792 >= recoveredValue795) {
                                                               int recoveredValue796 = ((com.spire.presentation.collections.ColumnList)(this)).getCount();
                                                               joinrecoveredValue797: {
                                                         if (recoveredValue796 <= 0) {
                                                                  
                                                                  break joinrecoveredValue797;
                                                               } else {
                                                                  com.spire.presentation.TableColumn recoveredValue799 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(0));
                                                                  com.spire.presentation.packages.sprdgca recoveredValue800 = ((com.spire.presentation.CellCollection)(recoveredValue799)).spr_u2020_;
                                                                  ((com.spire.presentation.packages.sprdgca)(recoveredValue800)).spr_u2527__u2153_();
                                                                  
                                                                  break joinrecoveredValue797;
                                                               }
                                                               }
                                                               return;
                                                            } else {
                                                               com.spire.presentation.TableColumn recoveredValue802 = ((com.spire.presentation.collections.ColumnList)(this)).spr_u322C__u20DD__u3004_((int)(recoveredValue791));
                                                               double recoveredValue803 = ((com.spire.presentation.CellCollection)(recoveredValue802)).spr_u201D_;
                                                               int recoveredValue804 = recoveredValue791 + (1);
                                                               double recoveredValue805 = (recoveredValue803 - recoveredValue780);
                                                               ((com.spire.presentation.CellCollection)(recoveredValue802)).spr_u201D_ = recoveredValue805;
                                                               int recoveredValue806 = (int)(recoveredValue804);
                                                               int recoveredValue807 = (int)(recoveredValue804);
                                                               recoveredValue791 = recoveredValue806;
                                                               recoveredValue792 = recoveredValue807;
                                                               continue looprecoveredValue793;
                                                            }
                                                         }
                                                      } else {
                                                         int recoveredValue808 = recoveredValue588;
                                                         int recoveredValue809 = (int)(recoveredValue808);
                                                         int recoveredValue810 = (int)(recoveredValue588);
                                                         looprecoveredValue811: while (true) {
                                                            if (recoveredValue810 >= recoveredValue720) {
                                                               int recoveredValue812 = recoveredValue784 + (1);
                                                               int recoveredValue813 = (int)(recoveredValue812);
                                                               int recoveredValue814 = (int)(recoveredValue812);
                                                               recoveredValue784 = recoveredValue813;
                                                               recoveredValue785 = recoveredValue814;
                                                               continue looprecoveredValue786;
                                                            } else {
                                                               com.spire.presentation.collections.TableRowCollection recoveredValue815 = ((com.spire.presentation.packages.sprdgca)(recoveredValue3)).getTableRows();
                                                               com.spire.presentation.TableRow recoveredValue816 = ((com.spire.presentation.collections.TableRowCollection)(recoveredValue815)).spr_u322C__u20DD__u3004_((int)(recoveredValue784));
                                                               com.spire.presentation.packages.sprwvn recoveredValue817 = ((com.spire.presentation.CellCollection)(recoveredValue816)).spr_u203C_;
                                                               int recoveredValue818 = recoveredValue809 + (1);
                                                               java.lang.Object recoveredValue819 = ((com.spire.presentation.packages.sprwvn)(recoveredValue817)).remove((int)(recoveredValue809));
                                                               int recoveredValue820 = (int)(recoveredValue818);
                                                               int recoveredValue821 = (int)(recoveredValue818);
                                                               recoveredValue809 = recoveredValue820;
                                                               recoveredValue810 = recoveredValue821;
                                                               continue looprecoveredValue811;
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
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public TableColumn spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(int i) {
      return (TableColumn)this.spr_u2031_.get(i);
   }

   public TableColumn get(int i) {
      if (i >= 0 && i <= this.getCount()) {
         return (TableColumn)this.spr_u2031_.get(i);
      }

      String s = spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\b\"\u001c+I!\u000fn\u0000 \r+\u0011nTn\u0012~\u0014n\u0000=I!\u001c:I!\u000fn\u001b/\u0007)\fnY`G5X3");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = i;
      aobject[1] = this.getCount();
      throw new IndexOutOfBoundsException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
   }

   public int getCount() {
      return this.spr_u2031_.size() - 1;
   }


   public ColumnList() {
      super();
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
