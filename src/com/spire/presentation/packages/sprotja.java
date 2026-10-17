package com.spire.presentation.packages;

import com.spire.presentation.pdf.security.PdfSecurity;

public class sprotja {
   public boolean spr_u2026__u233E__uFEFF__u2014_/* $VF was: spr…⌾﻿— */(sprvfia sprvfia) {
      return sprvfia.spr_u224C__u222F__uFEFF__u2014_/* $VF was: spr≌∯﻿— */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(String.class));
   }

   public Object spr_u257A__u233E__uFEFF__u2014_/* $VF was: spr╺⌾﻿— */(sprvfja sprvfja, Object object, sprvfia sprvfia) {
      if (object instanceof sprmqja) {
         sprmqja sprmqja = ((sprmqja)object).spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         if (sprvfia.spr_u224C__u222F__uFEFF__u2014_/* $VF was: spr≌∯﻿— */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(String.class))) {
            if (sprmqja.spr_u2440__u233E__uFEFF__u2014_/* $VF was: spr⑀⌾﻿— */(sprmqja, sprmqja.spr_u2031_)) {
               return "";
            }

            if (!sprmqja.spr_u2326__u233E__uFEFF__u2014_/* $VF was: spr⌦⌾﻿— */() && !sprmqja.spr_u2531__u233E__uFEFF__u2014_/* $VF was: spr┱⌾﻿— */()) {
               String s = sprvfja.spr_u2555__u232C__uFEFF__u2014_/* $VF was: spr╕⌬﻿— */().spr_u251B__u232C__uFEFF__u2014_/* $VF was: spr┛⌬﻿— */();
               StringBuilder stringbuilder = new StringBuilder();
               if ((sprmqja.spr_u2026__u00A9_/* $VF was: spr…© */() & 255) != 255) {
                  stringbuilder.append(sprmqja.spr_u2026__u00A9_/* $VF was: spr…© */() & 255);
                  stringbuilder.append(s);
                  stringbuilder.append(" ");
               }

               stringbuilder.append(sprmqja.spr_u2557__uFE3C_/* $VF was: spr╗︼ */() & 255);
               stringbuilder.append(s);
               stringbuilder.append(" ");
               stringbuilder.append(sprmqja.spr_u2584__u2020_/* $VF was: spr▄† */() & 255);
               stringbuilder.append(s);
               stringbuilder.append(" ");
               stringbuilder.append(sprmqja.spr_u2512__u00AC_/* $VF was: spr┒¬ */() & 255);
               return stringbuilder.toString();
            }

            return sprmqja.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
         }
      }

      throw new sprrdia();
   }

   public static com.spire.presentation.packages.sprmqja spr_u2449__u233E__uFEFF__u2014_(java.lang.String arg0, com.spire.presentation.packages.sprvfja arg1) {
      com.spire.presentation.packages.sprvfja recoveredValue5;
      joinrecoveredValue0: {
if (arg1 != null) {
         recoveredValue5 = (com.spire.presentation.packages.sprvfja)(arg1);
         break joinrecoveredValue0;
      } else {
         com.spire.presentation.packages.sprvfja recoveredValue2 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
         com.spire.presentation.packages.sprvfja recoveredValue3 = recoveredValue2;
         recoveredValue5 = (com.spire.presentation.packages.sprvfja)(recoveredValue3);
         break joinrecoveredValue0;
      }
      }
      java.lang.String recoveredValue6 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(arg0));
      java.lang.String recoveredValue7 = recoveredValue6;
      int recoveredValue8 = ((java.lang.String)(recoveredValue6)).length();
      if (!(recoveredValue8 != 0)) {
         com.spire.presentation.packages.sprmqja recoveredValue9 = com.spire.presentation.packages.sprmqja.spr_u2031_;
         com.spire.presentation.packages.sprmqja recoveredValue10 = ((com.spire.presentation.packages.sprmqja)(recoveredValue9)).spr_u215C__u2530_();
         return (com.spire.presentation.packages.sprmqja)(recoveredValue10);
      }
      char recoveredValue11 = ((java.lang.String)(recoveredValue7)).charAt((int)(0));
      boolean recoveredValue12 = java.lang.Character.isLetter((char)(recoveredValue11));
      if (!((recoveredValue12 ? 1 : 0) == 0)) {
         int recoveredValue30;
         tryExitrecoveredValue13: {
   try {
            java.lang.Class recoveredValue14 = com.spire.presentation.packages.sprgsja.class;
            java.lang.Boolean recoveredValue15 = java.lang.Boolean.valueOf((boolean)(((1 & 1) != 0)));
            long recoveredValue16 = com.spire.presentation.packages.sprjeq.spr_u2550__u252F_((java.lang.Class)(recoveredValue14), (java.lang.String)(recoveredValue7), (java.lang.Boolean)(recoveredValue15));
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = recoveredValue17;
            recoveredValue30 = (int)(recoveredValue18);
            break tryExitrecoveredValue13;
         } catch (java.lang.RuntimeException recoveredValue20) {
            java.lang.String recoveredValue21 = ">\t\u0001\u0006\u001b\u000e\u0013G\u0014\b\u001b\b\u0005G\u0019\u0006\u001a\u0002W@\fW\n@Y";
            java.lang.String recoveredValue22 = com.spire.presentation.pdf.security.PdfSecurity.spr_u2156__u201C_((java.lang.String)(recoveredValue21));
            java.lang.Object[] recoveredValue23 = new java.lang.Object[1];
            ((java.lang.Object[])(recoveredValue23))[0] = recoveredValue7;
            java.lang.String recoveredValue24 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue22), (java.lang.Object[])(recoveredValue23));
            java.lang.String recoveredValue25 = recoveredValue24;
            java.lang.RuntimeException recoveredValue29 = new java.lang.RuntimeException((java.lang.String)(recoveredValue25), (java.lang.Throwable)((new com.spire.presentation.packages.sprrpha((java.lang.String)(recoveredValue25), (java.lang.Throwable)(recoveredValue20)))));
            throw recoveredValue29;
         }
         }
         com.spire.presentation.packages.sprmqja recoveredValue31 = com.spire.presentation.packages.sprjpja.spr_u2556__u233A__uFEFF__u2014_((int)(recoveredValue30));
         return (com.spire.presentation.packages.sprmqja)(recoveredValue31);
      }
      com.spire.presentation.packages.sprddja recoveredValue32 = ((com.spire.presentation.packages.sprvfja)(recoveredValue5)).spr_u2555__u232C__uFEFF__u2014_();
      java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprddja)(recoveredValue32)).spr_u251B__u232C__uFEFF__u2014_();
      java.lang.String recoveredValue34 = recoveredValue33;
      com.spire.presentation.packages.sprmqja recoveredValue35 = com.spire.presentation.packages.sprmqja.spr_u2031_;
      com.spire.presentation.packages.sprmqja recoveredValue36 = ((com.spire.presentation.packages.sprmqja)(recoveredValue35)).spr_u215C__u2530_();
      com.spire.presentation.packages.sprmqja recoveredValue37 = recoveredValue36;
      int recoveredValue38 = 0;
      int recoveredValue39 = ((java.lang.String)(recoveredValue7)).indexOf((java.lang.String)(recoveredValue34));
      if (recoveredValue39 != -1) {
         boolean recoveredValue40 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
         if ((recoveredValue40 ? 1 : 0) == 0) {
            boolean recoveredValue41 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
            if ((recoveredValue41 ? 1 : 0) != 0) {
               return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
            } else {
               if (recoveredValue38 != 0) {
                  return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
               } else {
                  com.spire.presentation.packages.sprmqja recoveredValue42 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                  com.spire.presentation.packages.sprmqja recoveredValue43 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue42));
                  com.spire.presentation.packages.sprmqja recoveredValue44 = ((com.spire.presentation.packages.sprmqja)(recoveredValue43)).spr_u215C__u2530_();
                  com.spire.presentation.packages.sprmqja recoveredValue45 = recoveredValue44;
                  boolean recoveredValue46 = ((com.spire.presentation.packages.sprmqja)(recoveredValue44)).spr_u250A__u2013_();
                  if (!((recoveredValue46 ? 1 : 0) != 0)) {
                     return (com.spire.presentation.packages.sprmqja)(recoveredValue45);
                  }
                  return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
               }
            }
         } else {
            char[] recoveredValue47 = ((java.lang.String)(recoveredValue34)).toCharArray();
            java.lang.String[] recoveredValue48 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue7), (char[])(recoveredValue47));
            java.lang.String[] recoveredValue49 = recoveredValue48;
            int recoveredValue50 = recoveredValue48.length;
            int[] recoveredValue51 = new int[recoveredValue50];
            int[] recoveredValue52 = recoveredValue51;
            int recoveredValue53 = 0;
            int recoveredValue54 = (int)(recoveredValue53);
            int recoveredValue55 = (int)(0);
            looprecoveredValue56: while (true) {
               int recoveredValue57 = recoveredValue52.length;
               if (recoveredValue55 >= recoveredValue57) {
                  int recoveredValue58 = recoveredValue49.length;
                  switch ((int)(recoveredValue58)) {
                     case 1: {
                     int[] recoveredValue59 = (int[])(recoveredValue52);
                     looprecoveredValue60: while (true) {
                        if (0 != 0) {
                           int[] recoveredValue61 = (int[])(recoveredValue59);
                           recoveredValue59 = recoveredValue61;
                           continue looprecoveredValue60;
                        } else {
                           int recoveredValue62 = recoveredValue59[0];
                           com.spire.presentation.packages.sprmqja recoveredValue63 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue62));
                           ((com.spire.presentation.packages.sprmqja)(recoveredValue63)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                           boolean recoveredValue64 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                           if ((recoveredValue64 ? 1 : 0) != 0) {
                              return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                           } else {
                              if (recoveredValue38 != 0) {
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                              } else {
                                 com.spire.presentation.packages.sprmqja recoveredValue65 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                                 com.spire.presentation.packages.sprmqja recoveredValue66 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue65));
                                 com.spire.presentation.packages.sprmqja recoveredValue67 = ((com.spire.presentation.packages.sprmqja)(recoveredValue66)).spr_u215C__u2530_();
                                 com.spire.presentation.packages.sprmqja recoveredValue68 = recoveredValue67;
                                 boolean recoveredValue69 = ((com.spire.presentation.packages.sprmqja)(recoveredValue67)).spr_u250A__u2013_();
                                 if (!((recoveredValue69 ? 1 : 0) != 0)) {
                                    return (com.spire.presentation.packages.sprmqja)(recoveredValue68);
                                 }
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                              }
                           }
                        }
                     }
                     }
                     case 2: default: {
                     com.spire.presentation.packages.sprquha recoveredValue78 = new com.spire.presentation.packages.sprquha((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue7))))).append((java.lang.String)((com.spire.presentation.pdf.security.PdfSecurity.spr_u2156__u201C_((java.lang.String)(("G\u001e\u0014W\t\u0018\u0013W\u0006W\u0011\u0016\u000b\u001e\u0003W\u0004\u0018\u000b\u0018\u0015W\u0011\u0016\u000b\u0002\u0002Y"))))))))).toString())));
                     throw recoveredValue78;
                     }
                     case 3: {
                     int recoveredValue79 = recoveredValue52[0];
                     int recoveredValue80 = recoveredValue52[1];
                     int recoveredValue81 = recoveredValue52[2];
                     com.spire.presentation.packages.sprmqja recoveredValue82 = com.spire.presentation.packages.sprmqja.spr_u2581__u2528_((int)(recoveredValue79), (int)(recoveredValue80), (int)(recoveredValue81));
                     ((com.spire.presentation.packages.sprmqja)(recoveredValue82)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                     boolean recoveredValue83 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                     if ((recoveredValue83 ? 1 : 0) != 0) {
                        return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                     } else {
                        if (recoveredValue38 != 0) {
                           return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                        } else {
                           com.spire.presentation.packages.sprmqja recoveredValue84 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                           com.spire.presentation.packages.sprmqja recoveredValue85 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue84));
                           com.spire.presentation.packages.sprmqja recoveredValue86 = ((com.spire.presentation.packages.sprmqja)(recoveredValue85)).spr_u215C__u2530_();
                           com.spire.presentation.packages.sprmqja recoveredValue87 = recoveredValue86;
                           boolean recoveredValue88 = ((com.spire.presentation.packages.sprmqja)(recoveredValue86)).spr_u250A__u2013_();
                           if (!((recoveredValue88 ? 1 : 0) != 0)) {
                              return (com.spire.presentation.packages.sprmqja)(recoveredValue87);
                           }
                           return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                        }
                     }
                     }
                     case 4: {
                     int recoveredValue89 = recoveredValue52[0];
                     int recoveredValue90 = recoveredValue52[1];
                     int recoveredValue91 = recoveredValue52[2];
                     int recoveredValue92 = recoveredValue52[3];
                     com.spire.presentation.packages.sprmqja recoveredValue93 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue89), (int)(recoveredValue90), (int)(recoveredValue91), (int)(recoveredValue92));
                     ((com.spire.presentation.packages.sprmqja)(recoveredValue93)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                     boolean recoveredValue94 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                     if ((recoveredValue94 ? 1 : 0) != 0) {
                        return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                     } else {
                        if (recoveredValue38 != 0) {
                           return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                        } else {
                           com.spire.presentation.packages.sprmqja recoveredValue95 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                           com.spire.presentation.packages.sprmqja recoveredValue96 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue95));
                           com.spire.presentation.packages.sprmqja recoveredValue97 = ((com.spire.presentation.packages.sprmqja)(recoveredValue96)).spr_u215C__u2530_();
                           com.spire.presentation.packages.sprmqja recoveredValue98 = recoveredValue97;
                           boolean recoveredValue99 = ((com.spire.presentation.packages.sprmqja)(recoveredValue97)).spr_u250A__u2013_();
                           if (!((recoveredValue99 ? 1 : 0) != 0)) {
                              return (com.spire.presentation.packages.sprmqja)(recoveredValue98);
                           }
                           return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                        }
                     }
                     }
                  }
               } else {
                  java.lang.String recoveredValue100 = recoveredValue49[recoveredValue54];
                  int recoveredValue101 = com.spire.presentation.packages.sprmija.spr_u258C__u215A_((java.lang.String)(recoveredValue100), (com.spire.presentation.packages.sprcta)(recoveredValue5));
                  int recoveredValue102 = recoveredValue54 + (1);
                  recoveredValue52[recoveredValue54] = recoveredValue101;
                  int recoveredValue103 = (int)(recoveredValue102);
                  int recoveredValue104 = (int)(recoveredValue102);
                  recoveredValue54 = recoveredValue103;
                  recoveredValue55 = recoveredValue104;
                  continue looprecoveredValue56;
               }
            }
         }
      } else {
         char recoveredValue105 = ((java.lang.String)(recoveredValue7)).charAt((int)(0));
         int recoveredValue109;
         joinrecoveredValue106: {
   if (recoveredValue105 != 35) {
            recoveredValue109 = (int)(0);
            break joinrecoveredValue106;
         } else {
            recoveredValue109 = (int)(1);
            break joinrecoveredValue106;
         }
         }
         int recoveredValue110 = recoveredValue109;
         int recoveredValue114;
         joinrecoveredValue111: {
   if (recoveredValue110 == 0) {
            recoveredValue114 = (int)(0);
            break joinrecoveredValue111;
         } else {
            recoveredValue114 = (int)(1);
            break joinrecoveredValue111;
         }
         }
         int recoveredValue115 = recoveredValue114;
         int recoveredValue116 = 0;
         int recoveredValue117 = ((java.lang.String)(recoveredValue7)).length();
         int recoveredValue118 = (recoveredValue115 + 1);
         int recoveredValue136;
         int recoveredValue137;
         joinrecoveredValue119: {
   if (recoveredValue117 <= recoveredValue118) {
            recoveredValue136 = (int)(recoveredValue115);
   recoveredValue137 = (int)(recoveredValue116);
            break joinrecoveredValue119;
         } else {
            char recoveredValue121 = ((java.lang.String)(recoveredValue7)).charAt((int)(recoveredValue115));
            if (recoveredValue121 != 48) {
               recoveredValue136 = (int)(recoveredValue115);
   recoveredValue137 = (int)(recoveredValue116);
               break joinrecoveredValue119;
            } else {
               int recoveredValue123 = (recoveredValue115 + 1);
               char recoveredValue124 = ((java.lang.String)(recoveredValue7)).charAt((int)(recoveredValue123));
               int recoveredValue131;
               joinrecoveredValue125: {
         if (recoveredValue124 == 120) {
                  recoveredValue131 = (int)(1);
                  break joinrecoveredValue125;
               } else {
                  int recoveredValue127 = (recoveredValue115 + 1);
                  char recoveredValue128 = ((java.lang.String)(recoveredValue7)).charAt((int)(recoveredValue127));
                  if (recoveredValue128 != 88) {
                     recoveredValue131 = (int)(0);
                     break joinrecoveredValue125;
                  } else {
                     recoveredValue131 = (int)(1);
                     break joinrecoveredValue125;
                  }
               }
               }
               int recoveredValue132 = recoveredValue131;
               if (recoveredValue132 == 0) {
                  recoveredValue136 = (int)(recoveredValue115);
   recoveredValue137 = (int)(recoveredValue132);
                  break joinrecoveredValue119;
               } else {
                  int recoveredValue134 = recoveredValue115 + (2);
                  recoveredValue136 = (int)(recoveredValue134);
   recoveredValue137 = (int)(recoveredValue132);
                  break joinrecoveredValue119;
               }
            }
         }
         }
         if (recoveredValue110 != 0) {
            java.lang.String recoveredValue138 = ((java.lang.String)(recoveredValue7)).substring((int)(recoveredValue136));
            java.lang.String recoveredValue139 = recoveredValue138;
            java.lang.String recoveredValue148;
            joinrecoveredValue140: {
      if (recoveredValue110 != 0) {
               recoveredValue148 = (java.lang.String)(recoveredValue139);
               break joinrecoveredValue140;
            } else {
               if (recoveredValue137 == 0) {
                  recoveredValue148 = (java.lang.String)(recoveredValue139);
                  break joinrecoveredValue140;
               } else {
                  int recoveredValue143 = ((java.lang.String)(recoveredValue139)).length();
                  if (recoveredValue143 >= 5) {
                     recoveredValue148 = (java.lang.String)(recoveredValue139);
                     break joinrecoveredValue140;
                  } else {
                     java.lang.String recoveredValue145 = com.spire.presentation.packages.sprraia.spr_u251D__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue139), (int)(5), (char)((char)(48)));
                     java.lang.String recoveredValue146 = recoveredValue145;
                     recoveredValue148 = (java.lang.String)(recoveredValue146);
                     break joinrecoveredValue140;
                  }
               }
            }
            }
            int recoveredValue149 = 0;
            int recoveredValue211;
            int recoveredValue212;
            tryExitrecoveredValue150: {
      tryExitrecoveredValue151: {
      try {
               int recoveredValue152 = ((java.lang.String)(recoveredValue148)).length();
               switch ((int)(recoveredValue152)) {
                  case 1: case 2: {
                  int recoveredValue153 = (int)(recoveredValue149);
                  java.lang.String recoveredValue154 = (java.lang.String)(recoveredValue148);
                  looprecoveredValue155: while (true) {
                     if (0 != 0) {
                        int recoveredValue156 = (int)(recoveredValue153);
                        java.lang.String recoveredValue157 = (java.lang.String)(recoveredValue154);
                        recoveredValue153 = recoveredValue156;
                        recoveredValue154 = recoveredValue157;
                        continue looprecoveredValue155;
                     } else {
                        int recoveredValue158 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue154), (int)(515));
                        int recoveredValue159 = recoveredValue158;
                        int recoveredValue160 = recoveredValue158;
                        recoveredValue212 = (int)(recoveredValue160);
                        break tryExitrecoveredValue151;
                     }
                  }
                  }
                  case 3: {
                  char recoveredValue162 = ((java.lang.String)(recoveredValue148)).charAt((int)(0));
                  java.lang.String recoveredValue163 = com.spire.presentation.packages.sprmbka.spr_u00A9__u2447__uFEFF__u2014_((char)(recoveredValue162));
                  java.lang.String recoveredValue164 = recoveredValue163;
                  char recoveredValue165 = ((java.lang.String)(recoveredValue148)).charAt((int)(1));
                  java.lang.String recoveredValue166 = com.spire.presentation.packages.sprmbka.spr_u00A9__u2447__uFEFF__u2014_((char)(recoveredValue165));
                  java.lang.String recoveredValue167 = recoveredValue166;
                  char recoveredValue168 = ((java.lang.String)(recoveredValue148)).charAt((int)(2));
                  java.lang.String recoveredValue169 = com.spire.presentation.packages.sprmbka.spr_u00A9__u2447__uFEFF__u2014_((char)(recoveredValue168));
                  java.lang.String recoveredValue170 = recoveredValue169;
                  java.lang.StringBuilder recoveredValue172 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue173 = ((java.lang.StringBuilder)(recoveredValue172)).insert((int)(0), (java.lang.String)(recoveredValue164));
                  java.lang.StringBuilder recoveredValue174 = ((java.lang.StringBuilder)(recoveredValue173)).append((java.lang.String)(recoveredValue164));
                  java.lang.String recoveredValue175 = ((java.lang.StringBuilder)(recoveredValue174)).toString();
                  int recoveredValue176 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue175), (int)(515));
                  int recoveredValue177 = recoveredValue176;
                  java.lang.StringBuilder recoveredValue179 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue180 = ((java.lang.StringBuilder)(recoveredValue179)).insert((int)(0), (java.lang.String)(recoveredValue167));
                  java.lang.StringBuilder recoveredValue181 = ((java.lang.StringBuilder)(recoveredValue180)).append((java.lang.String)(recoveredValue167));
                  java.lang.String recoveredValue182 = ((java.lang.StringBuilder)(recoveredValue181)).toString();
                  int recoveredValue183 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue182), (int)(515));
                  int recoveredValue184 = recoveredValue183;
                  java.lang.StringBuilder recoveredValue186 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue187 = ((java.lang.StringBuilder)(recoveredValue186)).insert((int)(0), (java.lang.String)(recoveredValue170));
                  java.lang.StringBuilder recoveredValue188 = ((java.lang.StringBuilder)(recoveredValue187)).append((java.lang.String)(recoveredValue170));
                  java.lang.String recoveredValue189 = ((java.lang.StringBuilder)(recoveredValue188)).toString();
                  int recoveredValue190 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue189), (int)(515));
                  int recoveredValue191 = recoveredValue190;
                  int recoveredValue192 = (recoveredValue177 << 16);
                  int recoveredValue193 = (recoveredValue184 << 8);
                  int recoveredValue194 = (recoveredValue192 + recoveredValue193);
                  int recoveredValue195 = (recoveredValue194 + recoveredValue191);
                  int recoveredValue196 = recoveredValue195;
                  int recoveredValue197 = (recoveredValue195 | -16777216);
                  int recoveredValue198 = recoveredValue197;
                  recoveredValue212 = (int)(recoveredValue198);
                  break tryExitrecoveredValue151;
                  }
                  case 4: case 5: default: {
                  int recoveredValue200 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue148), (int)(515));
                  int recoveredValue201 = recoveredValue200;
                  recoveredValue211 = (int)(recoveredValue201);
                  break tryExitrecoveredValue150;
                  }
               }
            } catch (java.lang.RuntimeException recoveredValue203) {
               java.lang.String recoveredValue204 = "\u0016\u0014)\u001b3\u0013;Z\u0016\u0014+ImZ)\u001b3\u000f:Zx\u0001o\u0007xT";
               java.lang.String recoveredValue205 = com.spire.presentation.packages.sprjnn.spr_u2156__u201C_((java.lang.String)(recoveredValue204));
               java.lang.Object[] recoveredValue206 = new java.lang.Object[1];
               ((java.lang.Object[])(recoveredValue206))[0] = recoveredValue148;
               java.lang.String recoveredValue207 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue205), (java.lang.Object[])(recoveredValue206));
               java.lang.String recoveredValue208 = recoveredValue207;
               java.lang.RuntimeException recoveredValue210 = new java.lang.RuntimeException((java.lang.String)(recoveredValue208), (java.lang.Throwable)(recoveredValue203));
               throw recoveredValue210;
            }
            }
            int recoveredValue213 = ((java.lang.String)(recoveredValue148)).length();
            int recoveredValue252;
            int recoveredValue253;
            joinrecoveredValue214: {
      if (recoveredValue213 < 3) {
               int recoveredValue215 = (recoveredValue212 & 16777215);
               int recoveredValue216 = recoveredValue215;
               recoveredValue252 = (int)(recoveredValue216);
      recoveredValue253 = (int)(recoveredValue215);
               break joinrecoveredValue214;
            } else {
               int recoveredValue218 = ((java.lang.String)(recoveredValue148)).length();
               if (recoveredValue218 != 6) {
                  int recoveredValue219 = ((java.lang.String)(recoveredValue148)).length();
                  int recoveredValue227;
                  joinrecoveredValue220: {
            if (recoveredValue219 != 6) {
                     recoveredValue227 = (int)(recoveredValue212);
                     break joinrecoveredValue220;
                  } else {
                     int recoveredValue222 = (recoveredValue212 >> 24);
                     if (recoveredValue222 != 0) {
                        recoveredValue227 = (int)(recoveredValue212);
                        break joinrecoveredValue220;
                     } else {
                        int recoveredValue224 = (recoveredValue212 | -16777216);
                        int recoveredValue225 = recoveredValue224;
                        recoveredValue227 = (int)(recoveredValue225);
                        break joinrecoveredValue220;
                     }
                  }
                  }
                  recoveredValue252 = (int)(recoveredValue227);
      recoveredValue253 = (int)(recoveredValue227);
                  break joinrecoveredValue214;
               } else {
                  if (recoveredValue110 == 0) {
                     int recoveredValue229 = ((java.lang.String)(recoveredValue148)).length();
                     int recoveredValue237;
                     joinrecoveredValue230: {
               if (recoveredValue229 != 6) {
                        recoveredValue237 = (int)(recoveredValue212);
                        break joinrecoveredValue230;
                     } else {
                        int recoveredValue232 = (recoveredValue212 >> 24);
                        if (recoveredValue232 != 0) {
                           recoveredValue237 = (int)(recoveredValue212);
                           break joinrecoveredValue230;
                        } else {
                           int recoveredValue234 = (recoveredValue212 | -16777216);
                           int recoveredValue235 = recoveredValue234;
                           recoveredValue237 = (int)(recoveredValue235);
                           break joinrecoveredValue230;
                        }
                     }
                     }
                     recoveredValue252 = (int)(recoveredValue237);
      recoveredValue253 = (int)(recoveredValue237);
                     break joinrecoveredValue214;
                  } else {
                     if (recoveredValue137 == 0) {
                        int recoveredValue239 = ((java.lang.String)(recoveredValue148)).length();
                        int recoveredValue247;
                        joinrecoveredValue240: {
                  if (recoveredValue239 != 6) {
                           recoveredValue247 = (int)(recoveredValue212);
                           break joinrecoveredValue240;
                        } else {
                           int recoveredValue242 = (recoveredValue212 >> 24);
                           if (recoveredValue242 != 0) {
                              recoveredValue247 = (int)(recoveredValue212);
                              break joinrecoveredValue240;
                           } else {
                              int recoveredValue244 = (recoveredValue212 | -16777216);
                              int recoveredValue245 = recoveredValue244;
                              recoveredValue247 = (int)(recoveredValue245);
                              break joinrecoveredValue240;
                           }
                        }
                        }
                        recoveredValue252 = (int)(recoveredValue247);
      recoveredValue253 = (int)(recoveredValue247);
                        break joinrecoveredValue214;
                     } else {
                        int recoveredValue249 = (recoveredValue212 & 16777215);
                        int recoveredValue250 = recoveredValue249;
                        recoveredValue252 = (int)(recoveredValue250);
      recoveredValue253 = (int)(recoveredValue249);
                        break joinrecoveredValue214;
                     }
                  }
               }
            }
            }
            com.spire.presentation.packages.sprmqja recoveredValue254 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue253));
            ((com.spire.presentation.packages.sprmqja)(recoveredValue254)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
            boolean recoveredValue255 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
            if ((recoveredValue255 ? 1 : 0) == 0) {
               boolean recoveredValue256 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
               if ((recoveredValue256 ? 1 : 0) != 0) {
                  return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
               } else {
                  if (recoveredValue110 != 0) {
                     return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                  } else {
                     com.spire.presentation.packages.sprmqja recoveredValue257 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                     com.spire.presentation.packages.sprmqja recoveredValue258 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue257));
                     com.spire.presentation.packages.sprmqja recoveredValue259 = ((com.spire.presentation.packages.sprmqja)(recoveredValue258)).spr_u215C__u2530_();
                     com.spire.presentation.packages.sprmqja recoveredValue260 = recoveredValue259;
                     boolean recoveredValue261 = ((com.spire.presentation.packages.sprmqja)(recoveredValue259)).spr_u250A__u2013_();
                     if (!((recoveredValue261 ? 1 : 0) != 0)) {
                        return (com.spire.presentation.packages.sprmqja)(recoveredValue260);
                     }
                     return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                  }
               }
            } else {
               char[] recoveredValue262 = ((java.lang.String)(recoveredValue34)).toCharArray();
               java.lang.String[] recoveredValue263 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue148), (char[])(recoveredValue262));
               java.lang.String[] recoveredValue264 = recoveredValue263;
               int recoveredValue265 = recoveredValue263.length;
               int[] recoveredValue266 = new int[recoveredValue265];
               int[] recoveredValue267 = recoveredValue266;
               int recoveredValue268 = 0;
               int recoveredValue269 = (int)(recoveredValue268);
               int recoveredValue270 = (int)(0);
               looprecoveredValue271: while (true) {
                  int recoveredValue272 = recoveredValue267.length;
                  if (recoveredValue270 >= recoveredValue272) {
                     int recoveredValue273 = recoveredValue264.length;
                     switch ((int)(recoveredValue273)) {
                        case 1: {
                        int[] recoveredValue274 = (int[])(recoveredValue267);
                        looprecoveredValue275: while (true) {
                           if (0 != 0) {
                              int[] recoveredValue276 = (int[])(recoveredValue274);
                              recoveredValue274 = recoveredValue276;
                              continue looprecoveredValue275;
                           } else {
                              int recoveredValue277 = recoveredValue274[0];
                              com.spire.presentation.packages.sprmqja recoveredValue278 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue277));
                              ((com.spire.presentation.packages.sprmqja)(recoveredValue278)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                              boolean recoveredValue279 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                              if ((recoveredValue279 ? 1 : 0) != 0) {
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                              } else {
                                 if (recoveredValue110 != 0) {
                                    return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                                 } else {
                                    com.spire.presentation.packages.sprmqja recoveredValue280 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                                    com.spire.presentation.packages.sprmqja recoveredValue281 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue280));
                                    com.spire.presentation.packages.sprmqja recoveredValue282 = ((com.spire.presentation.packages.sprmqja)(recoveredValue281)).spr_u215C__u2530_();
                                    com.spire.presentation.packages.sprmqja recoveredValue283 = recoveredValue282;
                                    boolean recoveredValue284 = ((com.spire.presentation.packages.sprmqja)(recoveredValue282)).spr_u250A__u2013_();
                                    if (!((recoveredValue284 ? 1 : 0) != 0)) {
                                       return (com.spire.presentation.packages.sprmqja)(recoveredValue283);
                                    }
                                    return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                                 }
                              }
                           }
                        }
                        }
                        case 2: default: {
                        com.spire.presentation.packages.sprquha recoveredValue293 = new com.spire.presentation.packages.sprquha((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue148))))).append((java.lang.String)((com.spire.presentation.pdf.security.PdfSecurity.spr_u2156__u201C_((java.lang.String)(("G\u001e\u0014W\t\u0018\u0013W\u0006W\u0011\u0016\u000b\u001e\u0003W\u0004\u0018\u000b\u0018\u0015W\u0011\u0016\u000b\u0002\u0002Y"))))))))).toString())));
                        throw recoveredValue293;
                        }
                        case 3: {
                        int recoveredValue294 = recoveredValue267[0];
                        int recoveredValue295 = recoveredValue267[1];
                        int recoveredValue296 = recoveredValue267[2];
                        com.spire.presentation.packages.sprmqja recoveredValue297 = com.spire.presentation.packages.sprmqja.spr_u2581__u2528_((int)(recoveredValue294), (int)(recoveredValue295), (int)(recoveredValue296));
                        ((com.spire.presentation.packages.sprmqja)(recoveredValue297)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                        boolean recoveredValue298 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                        if ((recoveredValue298 ? 1 : 0) != 0) {
                           return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                        } else {
                           if (recoveredValue110 != 0) {
                              return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                           } else {
                              com.spire.presentation.packages.sprmqja recoveredValue299 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                              com.spire.presentation.packages.sprmqja recoveredValue300 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue299));
                              com.spire.presentation.packages.sprmqja recoveredValue301 = ((com.spire.presentation.packages.sprmqja)(recoveredValue300)).spr_u215C__u2530_();
                              com.spire.presentation.packages.sprmqja recoveredValue302 = recoveredValue301;
                              boolean recoveredValue303 = ((com.spire.presentation.packages.sprmqja)(recoveredValue301)).spr_u250A__u2013_();
                              if (!((recoveredValue303 ? 1 : 0) != 0)) {
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue302);
                              }
                              return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                           }
                        }
                        }
                        case 4: {
                        int recoveredValue304 = recoveredValue267[0];
                        int recoveredValue305 = recoveredValue267[1];
                        int recoveredValue306 = recoveredValue267[2];
                        int recoveredValue307 = recoveredValue267[3];
                        com.spire.presentation.packages.sprmqja recoveredValue308 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue304), (int)(recoveredValue305), (int)(recoveredValue306), (int)(recoveredValue307));
                        ((com.spire.presentation.packages.sprmqja)(recoveredValue308)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                        boolean recoveredValue309 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                        if ((recoveredValue309 ? 1 : 0) != 0) {
                           return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                        } else {
                           if (recoveredValue110 != 0) {
                              return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                           } else {
                              com.spire.presentation.packages.sprmqja recoveredValue310 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                              com.spire.presentation.packages.sprmqja recoveredValue311 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue310));
                              com.spire.presentation.packages.sprmqja recoveredValue312 = ((com.spire.presentation.packages.sprmqja)(recoveredValue311)).spr_u215C__u2530_();
                              com.spire.presentation.packages.sprmqja recoveredValue313 = recoveredValue312;
                              boolean recoveredValue314 = ((com.spire.presentation.packages.sprmqja)(recoveredValue312)).spr_u250A__u2013_();
                              if (!((recoveredValue314 ? 1 : 0) != 0)) {
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue313);
                              }
                              return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                           }
                        }
                        }
                     }
                  } else {
                     java.lang.String recoveredValue315 = recoveredValue264[recoveredValue269];
                     int recoveredValue316 = com.spire.presentation.packages.sprmija.spr_u258C__u215A_((java.lang.String)(recoveredValue315), (com.spire.presentation.packages.sprcta)(recoveredValue5));
                     int recoveredValue317 = recoveredValue269 + (1);
                     recoveredValue267[recoveredValue269] = recoveredValue316;
                     int recoveredValue318 = (int)(recoveredValue317);
                     int recoveredValue319 = (int)(recoveredValue317);
                     recoveredValue269 = recoveredValue318;
                     recoveredValue270 = recoveredValue319;
                     continue looprecoveredValue271;
                  }
               }
            }
      
            }
            int recoveredValue320 = ((java.lang.String)(recoveredValue148)).length();
            int recoveredValue359;
            int recoveredValue360;
            joinrecoveredValue321: {
      if (recoveredValue320 < 3) {
               int recoveredValue322 = (recoveredValue211 & 16777215);
               int recoveredValue323 = recoveredValue322;
               recoveredValue359 = (int)(recoveredValue323);
      recoveredValue360 = (int)(recoveredValue322);
               break joinrecoveredValue321;
            } else {
               int recoveredValue325 = ((java.lang.String)(recoveredValue148)).length();
               if (recoveredValue325 != 6) {
                  int recoveredValue326 = ((java.lang.String)(recoveredValue148)).length();
                  int recoveredValue334;
                  joinrecoveredValue327: {
            if (recoveredValue326 != 6) {
                     recoveredValue334 = (int)(recoveredValue211);
                     break joinrecoveredValue327;
                  } else {
                     int recoveredValue329 = (recoveredValue211 >> 24);
                     if (recoveredValue329 != 0) {
                        recoveredValue334 = (int)(recoveredValue211);
                        break joinrecoveredValue327;
                     } else {
                        int recoveredValue331 = (recoveredValue211 | -16777216);
                        int recoveredValue332 = recoveredValue331;
                        recoveredValue334 = (int)(recoveredValue332);
                        break joinrecoveredValue327;
                     }
                  }
                  }
                  recoveredValue359 = (int)(recoveredValue334);
      recoveredValue360 = (int)(recoveredValue334);
                  break joinrecoveredValue321;
               } else {
                  if (recoveredValue110 == 0) {
                     int recoveredValue336 = ((java.lang.String)(recoveredValue148)).length();
                     int recoveredValue344;
                     joinrecoveredValue337: {
               if (recoveredValue336 != 6) {
                        recoveredValue344 = (int)(recoveredValue211);
                        break joinrecoveredValue337;
                     } else {
                        int recoveredValue339 = (recoveredValue211 >> 24);
                        if (recoveredValue339 != 0) {
                           recoveredValue344 = (int)(recoveredValue211);
                           break joinrecoveredValue337;
                        } else {
                           int recoveredValue341 = (recoveredValue211 | -16777216);
                           int recoveredValue342 = recoveredValue341;
                           recoveredValue344 = (int)(recoveredValue342);
                           break joinrecoveredValue337;
                        }
                     }
                     }
                     recoveredValue359 = (int)(recoveredValue344);
      recoveredValue360 = (int)(recoveredValue344);
                     break joinrecoveredValue321;
                  } else {
                     if (recoveredValue137 == 0) {
                        int recoveredValue346 = ((java.lang.String)(recoveredValue148)).length();
                        int recoveredValue354;
                        joinrecoveredValue347: {
                  if (recoveredValue346 != 6) {
                           recoveredValue354 = (int)(recoveredValue211);
                           break joinrecoveredValue347;
                        } else {
                           int recoveredValue349 = (recoveredValue211 >> 24);
                           if (recoveredValue349 != 0) {
                              recoveredValue354 = (int)(recoveredValue211);
                              break joinrecoveredValue347;
                           } else {
                              int recoveredValue351 = (recoveredValue211 | -16777216);
                              int recoveredValue352 = recoveredValue351;
                              recoveredValue354 = (int)(recoveredValue352);
                              break joinrecoveredValue347;
                           }
                        }
                        }
                        recoveredValue359 = (int)(recoveredValue354);
      recoveredValue360 = (int)(recoveredValue354);
                        break joinrecoveredValue321;
                     } else {
                        int recoveredValue356 = (recoveredValue211 & 16777215);
                        int recoveredValue357 = recoveredValue356;
                        recoveredValue359 = (int)(recoveredValue357);
      recoveredValue360 = (int)(recoveredValue356);
                        break joinrecoveredValue321;
                     }
                  }
               }
            }
            }
            com.spire.presentation.packages.sprmqja recoveredValue361 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue360));
            ((com.spire.presentation.packages.sprmqja)(recoveredValue361)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
            boolean recoveredValue362 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
            if ((recoveredValue362 ? 1 : 0) == 0) {
               boolean recoveredValue363 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
               if ((recoveredValue363 ? 1 : 0) != 0) {
                  return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
               } else {
                  if (recoveredValue110 != 0) {
                     return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                  } else {
                     com.spire.presentation.packages.sprmqja recoveredValue364 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                     com.spire.presentation.packages.sprmqja recoveredValue365 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue364));
                     com.spire.presentation.packages.sprmqja recoveredValue366 = ((com.spire.presentation.packages.sprmqja)(recoveredValue365)).spr_u215C__u2530_();
                     com.spire.presentation.packages.sprmqja recoveredValue367 = recoveredValue366;
                     boolean recoveredValue368 = ((com.spire.presentation.packages.sprmqja)(recoveredValue366)).spr_u250A__u2013_();
                     if (!((recoveredValue368 ? 1 : 0) != 0)) {
                        return (com.spire.presentation.packages.sprmqja)(recoveredValue367);
                     }
                     return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                  }
               }
            } else {
               char[] recoveredValue369 = ((java.lang.String)(recoveredValue34)).toCharArray();
               java.lang.String[] recoveredValue370 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue148), (char[])(recoveredValue369));
               java.lang.String[] recoveredValue371 = recoveredValue370;
               int recoveredValue372 = recoveredValue370.length;
               int[] recoveredValue373 = new int[recoveredValue372];
               int[] recoveredValue374 = recoveredValue373;
               int recoveredValue375 = 0;
               int recoveredValue376 = (int)(recoveredValue375);
               int recoveredValue377 = (int)(0);
               looprecoveredValue378: while (true) {
                  int recoveredValue379 = recoveredValue374.length;
                  if (recoveredValue377 >= recoveredValue379) {
                     int recoveredValue380 = recoveredValue371.length;
                     switch ((int)(recoveredValue380)) {
                        case 1: {
                        int[] recoveredValue381 = (int[])(recoveredValue374);
                        looprecoveredValue382: while (true) {
                           if (0 != 0) {
                              int[] recoveredValue383 = (int[])(recoveredValue381);
                              recoveredValue381 = recoveredValue383;
                              continue looprecoveredValue382;
                           } else {
                              int recoveredValue384 = recoveredValue381[0];
                              com.spire.presentation.packages.sprmqja recoveredValue385 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue384));
                              ((com.spire.presentation.packages.sprmqja)(recoveredValue385)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                              boolean recoveredValue386 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                              if ((recoveredValue386 ? 1 : 0) != 0) {
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                              } else {
                                 if (recoveredValue110 != 0) {
                                    return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                                 } else {
                                    com.spire.presentation.packages.sprmqja recoveredValue387 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                                    com.spire.presentation.packages.sprmqja recoveredValue388 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue387));
                                    com.spire.presentation.packages.sprmqja recoveredValue389 = ((com.spire.presentation.packages.sprmqja)(recoveredValue388)).spr_u215C__u2530_();
                                    com.spire.presentation.packages.sprmqja recoveredValue390 = recoveredValue389;
                                    boolean recoveredValue391 = ((com.spire.presentation.packages.sprmqja)(recoveredValue389)).spr_u250A__u2013_();
                                    if (!((recoveredValue391 ? 1 : 0) != 0)) {
                                       return (com.spire.presentation.packages.sprmqja)(recoveredValue390);
                                    }
                                    return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                                 }
                              }
                           }
                        }
                        }
                        case 2: default: {
                        com.spire.presentation.packages.sprquha recoveredValue400 = new com.spire.presentation.packages.sprquha((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue148))))).append((java.lang.String)((com.spire.presentation.pdf.security.PdfSecurity.spr_u2156__u201C_((java.lang.String)(("G\u001e\u0014W\t\u0018\u0013W\u0006W\u0011\u0016\u000b\u001e\u0003W\u0004\u0018\u000b\u0018\u0015W\u0011\u0016\u000b\u0002\u0002Y"))))))))).toString())));
                        throw recoveredValue400;
                        }
                        case 3: {
                        int recoveredValue401 = recoveredValue374[0];
                        int recoveredValue402 = recoveredValue374[1];
                        int recoveredValue403 = recoveredValue374[2];
                        com.spire.presentation.packages.sprmqja recoveredValue404 = com.spire.presentation.packages.sprmqja.spr_u2581__u2528_((int)(recoveredValue401), (int)(recoveredValue402), (int)(recoveredValue403));
                        ((com.spire.presentation.packages.sprmqja)(recoveredValue404)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                        boolean recoveredValue405 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                        if ((recoveredValue405 ? 1 : 0) != 0) {
                           return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                        } else {
                           if (recoveredValue110 != 0) {
                              return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                           } else {
                              com.spire.presentation.packages.sprmqja recoveredValue406 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                              com.spire.presentation.packages.sprmqja recoveredValue407 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue406));
                              com.spire.presentation.packages.sprmqja recoveredValue408 = ((com.spire.presentation.packages.sprmqja)(recoveredValue407)).spr_u215C__u2530_();
                              com.spire.presentation.packages.sprmqja recoveredValue409 = recoveredValue408;
                              boolean recoveredValue410 = ((com.spire.presentation.packages.sprmqja)(recoveredValue408)).spr_u250A__u2013_();
                              if (!((recoveredValue410 ? 1 : 0) != 0)) {
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue409);
                              }
                              return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                           }
                        }
                        }
                        case 4: {
                        int recoveredValue411 = recoveredValue374[0];
                        int recoveredValue412 = recoveredValue374[1];
                        int recoveredValue413 = recoveredValue374[2];
                        int recoveredValue414 = recoveredValue374[3];
                        com.spire.presentation.packages.sprmqja recoveredValue415 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue411), (int)(recoveredValue412), (int)(recoveredValue413), (int)(recoveredValue414));
                        ((com.spire.presentation.packages.sprmqja)(recoveredValue415)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                        boolean recoveredValue416 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                        if ((recoveredValue416 ? 1 : 0) != 0) {
                           return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                        } else {
                           if (recoveredValue110 != 0) {
                              return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                           } else {
                              com.spire.presentation.packages.sprmqja recoveredValue417 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                              com.spire.presentation.packages.sprmqja recoveredValue418 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue417));
                              com.spire.presentation.packages.sprmqja recoveredValue419 = ((com.spire.presentation.packages.sprmqja)(recoveredValue418)).spr_u215C__u2530_();
                              com.spire.presentation.packages.sprmqja recoveredValue420 = recoveredValue419;
                              boolean recoveredValue421 = ((com.spire.presentation.packages.sprmqja)(recoveredValue419)).spr_u250A__u2013_();
                              if (!((recoveredValue421 ? 1 : 0) != 0)) {
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue420);
                              }
                              return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                           }
                        }
                        }
                     }
                  } else {
                     java.lang.String recoveredValue422 = recoveredValue371[recoveredValue376];
                     int recoveredValue423 = com.spire.presentation.packages.sprmija.spr_u258C__u215A_((java.lang.String)(recoveredValue422), (com.spire.presentation.packages.sprcta)(recoveredValue5));
                     int recoveredValue424 = recoveredValue376 + (1);
                     recoveredValue374[recoveredValue376] = recoveredValue423;
                     int recoveredValue425 = (int)(recoveredValue424);
                     int recoveredValue426 = (int)(recoveredValue424);
                     recoveredValue376 = recoveredValue425;
                     recoveredValue377 = recoveredValue426;
                     continue looprecoveredValue378;
                  }
               }
            }
         } else {
            if (recoveredValue137 == 0) {
               boolean recoveredValue427 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
               if ((recoveredValue427 ? 1 : 0) == 0) {
                  boolean recoveredValue428 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                  if ((recoveredValue428 ? 1 : 0) != 0) {
                     return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                  } else {
                     if (recoveredValue110 != 0) {
                        return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                     } else {
                        com.spire.presentation.packages.sprmqja recoveredValue429 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                        com.spire.presentation.packages.sprmqja recoveredValue430 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue429));
                        com.spire.presentation.packages.sprmqja recoveredValue431 = ((com.spire.presentation.packages.sprmqja)(recoveredValue430)).spr_u215C__u2530_();
                        com.spire.presentation.packages.sprmqja recoveredValue432 = recoveredValue431;
                        boolean recoveredValue433 = ((com.spire.presentation.packages.sprmqja)(recoveredValue431)).spr_u250A__u2013_();
                        if (!((recoveredValue433 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprmqja)(recoveredValue432);
                        }
                        return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                     }
                  }
               } else {
                  char[] recoveredValue434 = ((java.lang.String)(recoveredValue34)).toCharArray();
                  java.lang.String[] recoveredValue435 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue7), (char[])(recoveredValue434));
                  java.lang.String[] recoveredValue436 = recoveredValue435;
                  int recoveredValue437 = recoveredValue435.length;
                  int[] recoveredValue438 = new int[recoveredValue437];
                  int[] recoveredValue439 = recoveredValue438;
                  int recoveredValue440 = 0;
                  int recoveredValue441 = (int)(recoveredValue440);
                  int recoveredValue442 = (int)(0);
                  looprecoveredValue443: while (true) {
                     int recoveredValue444 = recoveredValue439.length;
                     if (recoveredValue442 >= recoveredValue444) {
                        int recoveredValue445 = recoveredValue436.length;
                        switch ((int)(recoveredValue445)) {
                           case 1: {
                           int[] recoveredValue446 = (int[])(recoveredValue439);
                           looprecoveredValue447: while (true) {
                              if (0 != 0) {
                                 int[] recoveredValue448 = (int[])(recoveredValue446);
                                 recoveredValue446 = recoveredValue448;
                                 continue looprecoveredValue447;
                              } else {
                                 int recoveredValue449 = recoveredValue446[0];
                                 com.spire.presentation.packages.sprmqja recoveredValue450 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue449));
                                 ((com.spire.presentation.packages.sprmqja)(recoveredValue450)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                                 boolean recoveredValue451 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                                 if ((recoveredValue451 ? 1 : 0) != 0) {
                                    return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                                 } else {
                                    if (recoveredValue110 != 0) {
                                       return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                                    } else {
                                       com.spire.presentation.packages.sprmqja recoveredValue452 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                                       com.spire.presentation.packages.sprmqja recoveredValue453 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue452));
                                       com.spire.presentation.packages.sprmqja recoveredValue454 = ((com.spire.presentation.packages.sprmqja)(recoveredValue453)).spr_u215C__u2530_();
                                       com.spire.presentation.packages.sprmqja recoveredValue455 = recoveredValue454;
                                       boolean recoveredValue456 = ((com.spire.presentation.packages.sprmqja)(recoveredValue454)).spr_u250A__u2013_();
                                       if (!((recoveredValue456 ? 1 : 0) != 0)) {
                                          return (com.spire.presentation.packages.sprmqja)(recoveredValue455);
                                       }
                                       return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                                    }
                                 }
                              }
                           }
                           }
                           case 2: default: {
                           com.spire.presentation.packages.sprquha recoveredValue465 = new com.spire.presentation.packages.sprquha((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue7))))).append((java.lang.String)((com.spire.presentation.pdf.security.PdfSecurity.spr_u2156__u201C_((java.lang.String)(("G\u001e\u0014W\t\u0018\u0013W\u0006W\u0011\u0016\u000b\u001e\u0003W\u0004\u0018\u000b\u0018\u0015W\u0011\u0016\u000b\u0002\u0002Y"))))))))).toString())));
                           throw recoveredValue465;
                           }
                           case 3: {
                           int recoveredValue466 = recoveredValue439[0];
                           int recoveredValue467 = recoveredValue439[1];
                           int recoveredValue468 = recoveredValue439[2];
                           com.spire.presentation.packages.sprmqja recoveredValue469 = com.spire.presentation.packages.sprmqja.spr_u2581__u2528_((int)(recoveredValue466), (int)(recoveredValue467), (int)(recoveredValue468));
                           ((com.spire.presentation.packages.sprmqja)(recoveredValue469)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                           boolean recoveredValue470 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                           if ((recoveredValue470 ? 1 : 0) != 0) {
                              return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                           } else {
                              if (recoveredValue110 != 0) {
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                              } else {
                                 com.spire.presentation.packages.sprmqja recoveredValue471 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                                 com.spire.presentation.packages.sprmqja recoveredValue472 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue471));
                                 com.spire.presentation.packages.sprmqja recoveredValue473 = ((com.spire.presentation.packages.sprmqja)(recoveredValue472)).spr_u215C__u2530_();
                                 com.spire.presentation.packages.sprmqja recoveredValue474 = recoveredValue473;
                                 boolean recoveredValue475 = ((com.spire.presentation.packages.sprmqja)(recoveredValue473)).spr_u250A__u2013_();
                                 if (!((recoveredValue475 ? 1 : 0) != 0)) {
                                    return (com.spire.presentation.packages.sprmqja)(recoveredValue474);
                                 }
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                              }
                           }
                           }
                           case 4: {
                           int recoveredValue476 = recoveredValue439[0];
                           int recoveredValue477 = recoveredValue439[1];
                           int recoveredValue478 = recoveredValue439[2];
                           int recoveredValue479 = recoveredValue439[3];
                           com.spire.presentation.packages.sprmqja recoveredValue480 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue476), (int)(recoveredValue477), (int)(recoveredValue478), (int)(recoveredValue479));
                           ((com.spire.presentation.packages.sprmqja)(recoveredValue480)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                           boolean recoveredValue481 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                           if ((recoveredValue481 ? 1 : 0) != 0) {
                              return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                           } else {
                              if (recoveredValue110 != 0) {
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                              } else {
                                 com.spire.presentation.packages.sprmqja recoveredValue482 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                                 com.spire.presentation.packages.sprmqja recoveredValue483 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue482));
                                 com.spire.presentation.packages.sprmqja recoveredValue484 = ((com.spire.presentation.packages.sprmqja)(recoveredValue483)).spr_u215C__u2530_();
                                 com.spire.presentation.packages.sprmqja recoveredValue485 = recoveredValue484;
                                 boolean recoveredValue486 = ((com.spire.presentation.packages.sprmqja)(recoveredValue484)).spr_u250A__u2013_();
                                 if (!((recoveredValue486 ? 1 : 0) != 0)) {
                                    return (com.spire.presentation.packages.sprmqja)(recoveredValue485);
                                 }
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                              }
                           }
                           }
                        }
                     } else {
                        java.lang.String recoveredValue487 = recoveredValue436[recoveredValue441];
                        int recoveredValue488 = com.spire.presentation.packages.sprmija.spr_u258C__u215A_((java.lang.String)(recoveredValue487), (com.spire.presentation.packages.sprcta)(recoveredValue5));
                        int recoveredValue489 = recoveredValue441 + (1);
                        recoveredValue439[recoveredValue441] = recoveredValue488;
                        int recoveredValue490 = (int)(recoveredValue489);
                        int recoveredValue491 = (int)(recoveredValue489);
                        recoveredValue441 = recoveredValue490;
                        recoveredValue442 = recoveredValue491;
                        continue looprecoveredValue443;
                     }
                  }
               }
            } else {
               java.lang.String recoveredValue492 = ((java.lang.String)(recoveredValue7)).substring((int)(recoveredValue136));
               java.lang.String recoveredValue493 = recoveredValue492;
               java.lang.String recoveredValue502;
               joinrecoveredValue494: {
         if (recoveredValue110 != 0) {
                  recoveredValue502 = (java.lang.String)(recoveredValue493);
                  break joinrecoveredValue494;
               } else {
                  if (recoveredValue137 == 0) {
                     recoveredValue502 = (java.lang.String)(recoveredValue493);
                     break joinrecoveredValue494;
                  } else {
                     int recoveredValue497 = ((java.lang.String)(recoveredValue493)).length();
                     if (recoveredValue497 >= 5) {
                        recoveredValue502 = (java.lang.String)(recoveredValue493);
                        break joinrecoveredValue494;
                     } else {
                        java.lang.String recoveredValue499 = com.spire.presentation.packages.sprraia.spr_u251D__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue493), (int)(5), (char)((char)(48)));
                        java.lang.String recoveredValue500 = recoveredValue499;
                        recoveredValue502 = (java.lang.String)(recoveredValue500);
                        break joinrecoveredValue494;
                     }
                  }
               }
               }
               int recoveredValue503 = 0;
               int recoveredValue565;
               int recoveredValue566;
               tryExitrecoveredValue504: {
         tryExitrecoveredValue505: {
         try {
                  int recoveredValue506 = ((java.lang.String)(recoveredValue502)).length();
                  switch ((int)(recoveredValue506)) {
                     case 1: case 2: {
                     int recoveredValue507 = (int)(recoveredValue503);
                     java.lang.String recoveredValue508 = (java.lang.String)(recoveredValue502);
                     looprecoveredValue509: while (true) {
                        if (0 != 0) {
                           int recoveredValue510 = (int)(recoveredValue507);
                           java.lang.String recoveredValue511 = (java.lang.String)(recoveredValue508);
                           recoveredValue507 = recoveredValue510;
                           recoveredValue508 = recoveredValue511;
                           continue looprecoveredValue509;
                        } else {
                           int recoveredValue512 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue508), (int)(515));
                           int recoveredValue513 = recoveredValue512;
                           int recoveredValue514 = recoveredValue512;
                           recoveredValue566 = (int)(recoveredValue514);
                           break tryExitrecoveredValue505;
                        }
                     }
                     }
                     case 3: {
                     char recoveredValue516 = ((java.lang.String)(recoveredValue502)).charAt((int)(0));
                     java.lang.String recoveredValue517 = com.spire.presentation.packages.sprmbka.spr_u00A9__u2447__uFEFF__u2014_((char)(recoveredValue516));
                     java.lang.String recoveredValue518 = recoveredValue517;
                     char recoveredValue519 = ((java.lang.String)(recoveredValue502)).charAt((int)(1));
                     java.lang.String recoveredValue520 = com.spire.presentation.packages.sprmbka.spr_u00A9__u2447__uFEFF__u2014_((char)(recoveredValue519));
                     java.lang.String recoveredValue521 = recoveredValue520;
                     char recoveredValue522 = ((java.lang.String)(recoveredValue502)).charAt((int)(2));
                     java.lang.String recoveredValue523 = com.spire.presentation.packages.sprmbka.spr_u00A9__u2447__uFEFF__u2014_((char)(recoveredValue522));
                     java.lang.String recoveredValue524 = recoveredValue523;
                     java.lang.StringBuilder recoveredValue526 = new java.lang.StringBuilder();
                     java.lang.StringBuilder recoveredValue527 = ((java.lang.StringBuilder)(recoveredValue526)).insert((int)(0), (java.lang.String)(recoveredValue518));
                     java.lang.StringBuilder recoveredValue528 = ((java.lang.StringBuilder)(recoveredValue527)).append((java.lang.String)(recoveredValue518));
                     java.lang.String recoveredValue529 = ((java.lang.StringBuilder)(recoveredValue528)).toString();
                     int recoveredValue530 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue529), (int)(515));
                     int recoveredValue531 = recoveredValue530;
                     java.lang.StringBuilder recoveredValue533 = new java.lang.StringBuilder();
                     java.lang.StringBuilder recoveredValue534 = ((java.lang.StringBuilder)(recoveredValue533)).insert((int)(0), (java.lang.String)(recoveredValue521));
                     java.lang.StringBuilder recoveredValue535 = ((java.lang.StringBuilder)(recoveredValue534)).append((java.lang.String)(recoveredValue521));
                     java.lang.String recoveredValue536 = ((java.lang.StringBuilder)(recoveredValue535)).toString();
                     int recoveredValue537 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue536), (int)(515));
                     int recoveredValue538 = recoveredValue537;
                     java.lang.StringBuilder recoveredValue540 = new java.lang.StringBuilder();
                     java.lang.StringBuilder recoveredValue541 = ((java.lang.StringBuilder)(recoveredValue540)).insert((int)(0), (java.lang.String)(recoveredValue524));
                     java.lang.StringBuilder recoveredValue542 = ((java.lang.StringBuilder)(recoveredValue541)).append((java.lang.String)(recoveredValue524));
                     java.lang.String recoveredValue543 = ((java.lang.StringBuilder)(recoveredValue542)).toString();
                     int recoveredValue544 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue543), (int)(515));
                     int recoveredValue545 = recoveredValue544;
                     int recoveredValue546 = (recoveredValue531 << 16);
                     int recoveredValue547 = (recoveredValue538 << 8);
                     int recoveredValue548 = (recoveredValue546 + recoveredValue547);
                     int recoveredValue549 = (recoveredValue548 + recoveredValue545);
                     int recoveredValue550 = recoveredValue549;
                     int recoveredValue551 = (recoveredValue549 | -16777216);
                     int recoveredValue552 = recoveredValue551;
                     recoveredValue566 = (int)(recoveredValue552);
                     break tryExitrecoveredValue505;
                     }
                     case 4: case 5: default: {
                     int recoveredValue554 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue502), (int)(515));
                     int recoveredValue555 = recoveredValue554;
                     recoveredValue565 = (int)(recoveredValue555);
                     break tryExitrecoveredValue504;
                     }
                  }
               } catch (java.lang.RuntimeException recoveredValue557) {
                  java.lang.String recoveredValue558 = "\u0016\u0014)\u001b3\u0013;Z\u0016\u0014+ImZ)\u001b3\u000f:Zx\u0001o\u0007xT";
                  java.lang.String recoveredValue559 = com.spire.presentation.packages.sprjnn.spr_u2156__u201C_((java.lang.String)(recoveredValue558));
                  java.lang.Object[] recoveredValue560 = new java.lang.Object[1];
                  ((java.lang.Object[])(recoveredValue560))[0] = recoveredValue502;
                  java.lang.String recoveredValue561 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue559), (java.lang.Object[])(recoveredValue560));
                  java.lang.String recoveredValue562 = recoveredValue561;
                  java.lang.RuntimeException recoveredValue564 = new java.lang.RuntimeException((java.lang.String)(recoveredValue562), (java.lang.Throwable)(recoveredValue557));
                  throw recoveredValue564;
               }
               }
               int recoveredValue567 = ((java.lang.String)(recoveredValue502)).length();
               int recoveredValue606;
               int recoveredValue607;
               joinrecoveredValue568: {
         if (recoveredValue567 < 3) {
                  int recoveredValue569 = (recoveredValue566 & 16777215);
                  int recoveredValue570 = recoveredValue569;
                  recoveredValue606 = (int)(recoveredValue570);
         recoveredValue607 = (int)(recoveredValue569);
                  break joinrecoveredValue568;
               } else {
                  int recoveredValue572 = ((java.lang.String)(recoveredValue502)).length();
                  if (recoveredValue572 != 6) {
                     int recoveredValue573 = ((java.lang.String)(recoveredValue502)).length();
                     int recoveredValue581;
                     joinrecoveredValue574: {
               if (recoveredValue573 != 6) {
                        recoveredValue581 = (int)(recoveredValue566);
                        break joinrecoveredValue574;
                     } else {
                        int recoveredValue576 = (recoveredValue566 >> 24);
                        if (recoveredValue576 != 0) {
                           recoveredValue581 = (int)(recoveredValue566);
                           break joinrecoveredValue574;
                        } else {
                           int recoveredValue578 = (recoveredValue566 | -16777216);
                           int recoveredValue579 = recoveredValue578;
                           recoveredValue581 = (int)(recoveredValue579);
                           break joinrecoveredValue574;
                        }
                     }
                     }
                     recoveredValue606 = (int)(recoveredValue581);
         recoveredValue607 = (int)(recoveredValue581);
                     break joinrecoveredValue568;
                  } else {
                     if (recoveredValue110 == 0) {
                        int recoveredValue583 = ((java.lang.String)(recoveredValue502)).length();
                        int recoveredValue591;
                        joinrecoveredValue584: {
                  if (recoveredValue583 != 6) {
                           recoveredValue591 = (int)(recoveredValue566);
                           break joinrecoveredValue584;
                        } else {
                           int recoveredValue586 = (recoveredValue566 >> 24);
                           if (recoveredValue586 != 0) {
                              recoveredValue591 = (int)(recoveredValue566);
                              break joinrecoveredValue584;
                           } else {
                              int recoveredValue588 = (recoveredValue566 | -16777216);
                              int recoveredValue589 = recoveredValue588;
                              recoveredValue591 = (int)(recoveredValue589);
                              break joinrecoveredValue584;
                           }
                        }
                        }
                        recoveredValue606 = (int)(recoveredValue591);
         recoveredValue607 = (int)(recoveredValue591);
                        break joinrecoveredValue568;
                     } else {
                        if (recoveredValue137 == 0) {
                           int recoveredValue593 = ((java.lang.String)(recoveredValue502)).length();
                           int recoveredValue601;
                           joinrecoveredValue594: {
                     if (recoveredValue593 != 6) {
                              recoveredValue601 = (int)(recoveredValue566);
                              break joinrecoveredValue594;
                           } else {
                              int recoveredValue596 = (recoveredValue566 >> 24);
                              if (recoveredValue596 != 0) {
                                 recoveredValue601 = (int)(recoveredValue566);
                                 break joinrecoveredValue594;
                              } else {
                                 int recoveredValue598 = (recoveredValue566 | -16777216);
                                 int recoveredValue599 = recoveredValue598;
                                 recoveredValue601 = (int)(recoveredValue599);
                                 break joinrecoveredValue594;
                              }
                           }
                           }
                           recoveredValue606 = (int)(recoveredValue601);
         recoveredValue607 = (int)(recoveredValue601);
                           break joinrecoveredValue568;
                        } else {
                           int recoveredValue603 = (recoveredValue566 & 16777215);
                           int recoveredValue604 = recoveredValue603;
                           recoveredValue606 = (int)(recoveredValue604);
         recoveredValue607 = (int)(recoveredValue603);
                           break joinrecoveredValue568;
                        }
                     }
                  }
               }
               }
               com.spire.presentation.packages.sprmqja recoveredValue608 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue607));
               ((com.spire.presentation.packages.sprmqja)(recoveredValue608)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
               boolean recoveredValue609 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
               if ((recoveredValue609 ? 1 : 0) == 0) {
                  boolean recoveredValue610 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                  if ((recoveredValue610 ? 1 : 0) != 0) {
                     return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                  } else {
                     if (recoveredValue110 != 0) {
                        return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                     } else {
                        com.spire.presentation.packages.sprmqja recoveredValue611 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                        com.spire.presentation.packages.sprmqja recoveredValue612 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue611));
                        com.spire.presentation.packages.sprmqja recoveredValue613 = ((com.spire.presentation.packages.sprmqja)(recoveredValue612)).spr_u215C__u2530_();
                        com.spire.presentation.packages.sprmqja recoveredValue614 = recoveredValue613;
                        boolean recoveredValue615 = ((com.spire.presentation.packages.sprmqja)(recoveredValue613)).spr_u250A__u2013_();
                        if (!((recoveredValue615 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprmqja)(recoveredValue614);
                        }
                        return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                     }
                  }
               } else {
                  char[] recoveredValue616 = ((java.lang.String)(recoveredValue34)).toCharArray();
                  java.lang.String[] recoveredValue617 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue502), (char[])(recoveredValue616));
                  java.lang.String[] recoveredValue618 = recoveredValue617;
                  int recoveredValue619 = recoveredValue617.length;
                  int[] recoveredValue620 = new int[recoveredValue619];
                  int[] recoveredValue621 = recoveredValue620;
                  int recoveredValue622 = 0;
                  int recoveredValue623 = (int)(recoveredValue622);
                  int recoveredValue624 = (int)(0);
                  looprecoveredValue625: while (true) {
                     int recoveredValue626 = recoveredValue621.length;
                     if (recoveredValue624 >= recoveredValue626) {
                        int recoveredValue627 = recoveredValue618.length;
                        switch ((int)(recoveredValue627)) {
                           case 1: {
                           int[] recoveredValue628 = (int[])(recoveredValue621);
                           looprecoveredValue629: while (true) {
                              if (0 != 0) {
                                 int[] recoveredValue630 = (int[])(recoveredValue628);
                                 recoveredValue628 = recoveredValue630;
                                 continue looprecoveredValue629;
                              } else {
                                 int recoveredValue631 = recoveredValue628[0];
                                 com.spire.presentation.packages.sprmqja recoveredValue632 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue631));
                                 ((com.spire.presentation.packages.sprmqja)(recoveredValue632)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                                 boolean recoveredValue633 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                                 if ((recoveredValue633 ? 1 : 0) != 0) {
                                    return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                                 } else {
                                    if (recoveredValue110 != 0) {
                                       return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                                    } else {
                                       com.spire.presentation.packages.sprmqja recoveredValue634 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                                       com.spire.presentation.packages.sprmqja recoveredValue635 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue634));
                                       com.spire.presentation.packages.sprmqja recoveredValue636 = ((com.spire.presentation.packages.sprmqja)(recoveredValue635)).spr_u215C__u2530_();
                                       com.spire.presentation.packages.sprmqja recoveredValue637 = recoveredValue636;
                                       boolean recoveredValue638 = ((com.spire.presentation.packages.sprmqja)(recoveredValue636)).spr_u250A__u2013_();
                                       if (!((recoveredValue638 ? 1 : 0) != 0)) {
                                          return (com.spire.presentation.packages.sprmqja)(recoveredValue637);
                                       }
                                       return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                                    }
                                 }
                              }
                           }
                           }
                           case 2: default: {
                           com.spire.presentation.packages.sprquha recoveredValue647 = new com.spire.presentation.packages.sprquha((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue502))))).append((java.lang.String)((com.spire.presentation.pdf.security.PdfSecurity.spr_u2156__u201C_((java.lang.String)(("G\u001e\u0014W\t\u0018\u0013W\u0006W\u0011\u0016\u000b\u001e\u0003W\u0004\u0018\u000b\u0018\u0015W\u0011\u0016\u000b\u0002\u0002Y"))))))))).toString())));
                           throw recoveredValue647;
                           }
                           case 3: {
                           int recoveredValue648 = recoveredValue621[0];
                           int recoveredValue649 = recoveredValue621[1];
                           int recoveredValue650 = recoveredValue621[2];
                           com.spire.presentation.packages.sprmqja recoveredValue651 = com.spire.presentation.packages.sprmqja.spr_u2581__u2528_((int)(recoveredValue648), (int)(recoveredValue649), (int)(recoveredValue650));
                           ((com.spire.presentation.packages.sprmqja)(recoveredValue651)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                           boolean recoveredValue652 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                           if ((recoveredValue652 ? 1 : 0) != 0) {
                              return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                           } else {
                              if (recoveredValue110 != 0) {
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                              } else {
                                 com.spire.presentation.packages.sprmqja recoveredValue653 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                                 com.spire.presentation.packages.sprmqja recoveredValue654 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue653));
                                 com.spire.presentation.packages.sprmqja recoveredValue655 = ((com.spire.presentation.packages.sprmqja)(recoveredValue654)).spr_u215C__u2530_();
                                 com.spire.presentation.packages.sprmqja recoveredValue656 = recoveredValue655;
                                 boolean recoveredValue657 = ((com.spire.presentation.packages.sprmqja)(recoveredValue655)).spr_u250A__u2013_();
                                 if (!((recoveredValue657 ? 1 : 0) != 0)) {
                                    return (com.spire.presentation.packages.sprmqja)(recoveredValue656);
                                 }
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                              }
                           }
                           }
                           case 4: {
                           int recoveredValue658 = recoveredValue621[0];
                           int recoveredValue659 = recoveredValue621[1];
                           int recoveredValue660 = recoveredValue621[2];
                           int recoveredValue661 = recoveredValue621[3];
                           com.spire.presentation.packages.sprmqja recoveredValue662 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue658), (int)(recoveredValue659), (int)(recoveredValue660), (int)(recoveredValue661));
                           ((com.spire.presentation.packages.sprmqja)(recoveredValue662)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                           boolean recoveredValue663 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                           if ((recoveredValue663 ? 1 : 0) != 0) {
                              return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                           } else {
                              if (recoveredValue110 != 0) {
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                              } else {
                                 com.spire.presentation.packages.sprmqja recoveredValue664 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                                 com.spire.presentation.packages.sprmqja recoveredValue665 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue664));
                                 com.spire.presentation.packages.sprmqja recoveredValue666 = ((com.spire.presentation.packages.sprmqja)(recoveredValue665)).spr_u215C__u2530_();
                                 com.spire.presentation.packages.sprmqja recoveredValue667 = recoveredValue666;
                                 boolean recoveredValue668 = ((com.spire.presentation.packages.sprmqja)(recoveredValue666)).spr_u250A__u2013_();
                                 if (!((recoveredValue668 ? 1 : 0) != 0)) {
                                    return (com.spire.presentation.packages.sprmqja)(recoveredValue667);
                                 }
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                              }
                           }
                           }
                        }
                     } else {
                        java.lang.String recoveredValue669 = recoveredValue618[recoveredValue623];
                        int recoveredValue670 = com.spire.presentation.packages.sprmija.spr_u258C__u215A_((java.lang.String)(recoveredValue669), (com.spire.presentation.packages.sprcta)(recoveredValue5));
                        int recoveredValue671 = recoveredValue623 + (1);
                        recoveredValue621[recoveredValue623] = recoveredValue670;
                        int recoveredValue672 = (int)(recoveredValue671);
                        int recoveredValue673 = (int)(recoveredValue671);
                        recoveredValue623 = recoveredValue672;
                        recoveredValue624 = recoveredValue673;
                        continue looprecoveredValue625;
                     }
                  }
               }
         
               }
               int recoveredValue674 = ((java.lang.String)(recoveredValue502)).length();
               int recoveredValue713;
               int recoveredValue714;
               joinrecoveredValue675: {
         if (recoveredValue674 < 3) {
                  int recoveredValue676 = (recoveredValue565 & 16777215);
                  int recoveredValue677 = recoveredValue676;
                  recoveredValue713 = (int)(recoveredValue677);
         recoveredValue714 = (int)(recoveredValue676);
                  break joinrecoveredValue675;
               } else {
                  int recoveredValue679 = ((java.lang.String)(recoveredValue502)).length();
                  if (recoveredValue679 != 6) {
                     int recoveredValue680 = ((java.lang.String)(recoveredValue502)).length();
                     int recoveredValue688;
                     joinrecoveredValue681: {
               if (recoveredValue680 != 6) {
                        recoveredValue688 = (int)(recoveredValue565);
                        break joinrecoveredValue681;
                     } else {
                        int recoveredValue683 = (recoveredValue565 >> 24);
                        if (recoveredValue683 != 0) {
                           recoveredValue688 = (int)(recoveredValue565);
                           break joinrecoveredValue681;
                        } else {
                           int recoveredValue685 = (recoveredValue565 | -16777216);
                           int recoveredValue686 = recoveredValue685;
                           recoveredValue688 = (int)(recoveredValue686);
                           break joinrecoveredValue681;
                        }
                     }
                     }
                     recoveredValue713 = (int)(recoveredValue688);
         recoveredValue714 = (int)(recoveredValue688);
                     break joinrecoveredValue675;
                  } else {
                     if (recoveredValue110 == 0) {
                        int recoveredValue690 = ((java.lang.String)(recoveredValue502)).length();
                        int recoveredValue698;
                        joinrecoveredValue691: {
                  if (recoveredValue690 != 6) {
                           recoveredValue698 = (int)(recoveredValue565);
                           break joinrecoveredValue691;
                        } else {
                           int recoveredValue693 = (recoveredValue565 >> 24);
                           if (recoveredValue693 != 0) {
                              recoveredValue698 = (int)(recoveredValue565);
                              break joinrecoveredValue691;
                           } else {
                              int recoveredValue695 = (recoveredValue565 | -16777216);
                              int recoveredValue696 = recoveredValue695;
                              recoveredValue698 = (int)(recoveredValue696);
                              break joinrecoveredValue691;
                           }
                        }
                        }
                        recoveredValue713 = (int)(recoveredValue698);
         recoveredValue714 = (int)(recoveredValue698);
                        break joinrecoveredValue675;
                     } else {
                        if (recoveredValue137 == 0) {
                           int recoveredValue700 = ((java.lang.String)(recoveredValue502)).length();
                           int recoveredValue708;
                           joinrecoveredValue701: {
                     if (recoveredValue700 != 6) {
                              recoveredValue708 = (int)(recoveredValue565);
                              break joinrecoveredValue701;
                           } else {
                              int recoveredValue703 = (recoveredValue565 >> 24);
                              if (recoveredValue703 != 0) {
                                 recoveredValue708 = (int)(recoveredValue565);
                                 break joinrecoveredValue701;
                              } else {
                                 int recoveredValue705 = (recoveredValue565 | -16777216);
                                 int recoveredValue706 = recoveredValue705;
                                 recoveredValue708 = (int)(recoveredValue706);
                                 break joinrecoveredValue701;
                              }
                           }
                           }
                           recoveredValue713 = (int)(recoveredValue708);
         recoveredValue714 = (int)(recoveredValue708);
                           break joinrecoveredValue675;
                        } else {
                           int recoveredValue710 = (recoveredValue565 & 16777215);
                           int recoveredValue711 = recoveredValue710;
                           recoveredValue713 = (int)(recoveredValue711);
         recoveredValue714 = (int)(recoveredValue710);
                           break joinrecoveredValue675;
                        }
                     }
                  }
               }
               }
               com.spire.presentation.packages.sprmqja recoveredValue715 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue714));
               ((com.spire.presentation.packages.sprmqja)(recoveredValue715)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
               boolean recoveredValue716 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
               if ((recoveredValue716 ? 1 : 0) == 0) {
                  boolean recoveredValue717 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                  if ((recoveredValue717 ? 1 : 0) != 0) {
                     return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                  } else {
                     if (recoveredValue110 != 0) {
                        return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                     } else {
                        com.spire.presentation.packages.sprmqja recoveredValue718 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                        com.spire.presentation.packages.sprmqja recoveredValue719 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue718));
                        com.spire.presentation.packages.sprmqja recoveredValue720 = ((com.spire.presentation.packages.sprmqja)(recoveredValue719)).spr_u215C__u2530_();
                        com.spire.presentation.packages.sprmqja recoveredValue721 = recoveredValue720;
                        boolean recoveredValue722 = ((com.spire.presentation.packages.sprmqja)(recoveredValue720)).spr_u250A__u2013_();
                        if (!((recoveredValue722 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprmqja)(recoveredValue721);
                        }
                        return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                     }
                  }
               } else {
                  char[] recoveredValue723 = ((java.lang.String)(recoveredValue34)).toCharArray();
                  java.lang.String[] recoveredValue724 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue502), (char[])(recoveredValue723));
                  java.lang.String[] recoveredValue725 = recoveredValue724;
                  int recoveredValue726 = recoveredValue724.length;
                  int[] recoveredValue727 = new int[recoveredValue726];
                  int[] recoveredValue728 = recoveredValue727;
                  int recoveredValue729 = 0;
                  int recoveredValue730 = (int)(recoveredValue729);
                  int recoveredValue731 = (int)(0);
                  looprecoveredValue732: while (true) {
                     int recoveredValue733 = recoveredValue728.length;
                     if (recoveredValue731 >= recoveredValue733) {
                        int recoveredValue734 = recoveredValue725.length;
                        switch ((int)(recoveredValue734)) {
                           case 1: {
                           int[] recoveredValue735 = (int[])(recoveredValue728);
                           looprecoveredValue736: while (true) {
                              if (0 != 0) {
                                 int[] recoveredValue737 = (int[])(recoveredValue735);
                                 recoveredValue735 = recoveredValue737;
                                 continue looprecoveredValue736;
                              } else {
                                 int recoveredValue738 = recoveredValue735[0];
                                 com.spire.presentation.packages.sprmqja recoveredValue739 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue738));
                                 ((com.spire.presentation.packages.sprmqja)(recoveredValue739)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                                 boolean recoveredValue740 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                                 if ((recoveredValue740 ? 1 : 0) != 0) {
                                    return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                                 } else {
                                    if (recoveredValue110 != 0) {
                                       return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                                    } else {
                                       com.spire.presentation.packages.sprmqja recoveredValue741 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                                       com.spire.presentation.packages.sprmqja recoveredValue742 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue741));
                                       com.spire.presentation.packages.sprmqja recoveredValue743 = ((com.spire.presentation.packages.sprmqja)(recoveredValue742)).spr_u215C__u2530_();
                                       com.spire.presentation.packages.sprmqja recoveredValue744 = recoveredValue743;
                                       boolean recoveredValue745 = ((com.spire.presentation.packages.sprmqja)(recoveredValue743)).spr_u250A__u2013_();
                                       if (!((recoveredValue745 ? 1 : 0) != 0)) {
                                          return (com.spire.presentation.packages.sprmqja)(recoveredValue744);
                                       }
                                       return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                                    }
                                 }
                              }
                           }
                           }
                           case 2: default: {
                           com.spire.presentation.packages.sprquha recoveredValue754 = new com.spire.presentation.packages.sprquha((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue502))))).append((java.lang.String)((com.spire.presentation.pdf.security.PdfSecurity.spr_u2156__u201C_((java.lang.String)(("G\u001e\u0014W\t\u0018\u0013W\u0006W\u0011\u0016\u000b\u001e\u0003W\u0004\u0018\u000b\u0018\u0015W\u0011\u0016\u000b\u0002\u0002Y"))))))))).toString())));
                           throw recoveredValue754;
                           }
                           case 3: {
                           int recoveredValue755 = recoveredValue728[0];
                           int recoveredValue756 = recoveredValue728[1];
                           int recoveredValue757 = recoveredValue728[2];
                           com.spire.presentation.packages.sprmqja recoveredValue758 = com.spire.presentation.packages.sprmqja.spr_u2581__u2528_((int)(recoveredValue755), (int)(recoveredValue756), (int)(recoveredValue757));
                           ((com.spire.presentation.packages.sprmqja)(recoveredValue758)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                           boolean recoveredValue759 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                           if ((recoveredValue759 ? 1 : 0) != 0) {
                              return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                           } else {
                              if (recoveredValue110 != 0) {
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                              } else {
                                 com.spire.presentation.packages.sprmqja recoveredValue760 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                                 com.spire.presentation.packages.sprmqja recoveredValue761 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue760));
                                 com.spire.presentation.packages.sprmqja recoveredValue762 = ((com.spire.presentation.packages.sprmqja)(recoveredValue761)).spr_u215C__u2530_();
                                 com.spire.presentation.packages.sprmqja recoveredValue763 = recoveredValue762;
                                 boolean recoveredValue764 = ((com.spire.presentation.packages.sprmqja)(recoveredValue762)).spr_u250A__u2013_();
                                 if (!((recoveredValue764 ? 1 : 0) != 0)) {
                                    return (com.spire.presentation.packages.sprmqja)(recoveredValue763);
                                 }
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                              }
                           }
                           }
                           case 4: {
                           int recoveredValue765 = recoveredValue728[0];
                           int recoveredValue766 = recoveredValue728[1];
                           int recoveredValue767 = recoveredValue728[2];
                           int recoveredValue768 = recoveredValue728[3];
                           com.spire.presentation.packages.sprmqja recoveredValue769 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue765), (int)(recoveredValue766), (int)(recoveredValue767), (int)(recoveredValue768));
                           ((com.spire.presentation.packages.sprmqja)(recoveredValue769)).spr_u2046__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue37));
                           boolean recoveredValue770 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u250A__u2013_();
                           if ((recoveredValue770 ? 1 : 0) != 0) {
                              return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                           } else {
                              if (recoveredValue110 != 0) {
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                              } else {
                                 com.spire.presentation.packages.sprmqja recoveredValue771 = ((com.spire.presentation.packages.sprmqja)(recoveredValue37)).spr_u215C__u2530_();
                                 com.spire.presentation.packages.sprmqja recoveredValue772 = com.spire.presentation.packages.sprjpja.spr_u2591__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprmqja)(recoveredValue771));
                                 com.spire.presentation.packages.sprmqja recoveredValue773 = ((com.spire.presentation.packages.sprmqja)(recoveredValue772)).spr_u215C__u2530_();
                                 com.spire.presentation.packages.sprmqja recoveredValue774 = recoveredValue773;
                                 boolean recoveredValue775 = ((com.spire.presentation.packages.sprmqja)(recoveredValue773)).spr_u250A__u2013_();
                                 if (!((recoveredValue775 ? 1 : 0) != 0)) {
                                    return (com.spire.presentation.packages.sprmqja)(recoveredValue774);
                                 }
                                 return (com.spire.presentation.packages.sprmqja)(recoveredValue37);
                              }
                           }
                           }
                        }
                     } else {
                        java.lang.String recoveredValue776 = recoveredValue725[recoveredValue730];
                        int recoveredValue777 = com.spire.presentation.packages.sprmija.spr_u258C__u215A_((java.lang.String)(recoveredValue776), (com.spire.presentation.packages.sprcta)(recoveredValue5));
                        int recoveredValue778 = recoveredValue730 + (1);
                        recoveredValue728[recoveredValue730] = recoveredValue777;
                        int recoveredValue779 = (int)(recoveredValue778);
                        int recoveredValue780 = (int)(recoveredValue778);
                        recoveredValue730 = recoveredValue779;
                        recoveredValue731 = recoveredValue780;
                        continue looprecoveredValue732;
                     }
                  }
               }
            }
         }
      }
   }

   public Object spr_u2517__u233E__uFEFF__u2014_/* $VF was: spr┗⌾﻿— */(sprvfja sprvfja, Object object) {
      String s = object instanceof String ? (String)object : null;
      return spr_u2449__u233E__uFEFF__u2014_/* $VF was: spr⑉⌾﻿— */(s, sprvfja);
   }

   public boolean spr_u250E__u233E__uFEFF__u2014_/* $VF was: spr┎⌾﻿— */(sprvfia sprvfia) {
      return sprvfia.spr_u224C__u222F__uFEFF__u2014_/* $VF was: spr≌∯﻿— */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprmqja.class));
   }
}
