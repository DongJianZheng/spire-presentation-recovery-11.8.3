package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprunn {
   private static sprtyo<Integer, sprskn> spr_u203C_ = new sprtyo<>();
   private static int spr_u201D_;
   private static sprtyo<Integer, sprskn> spr_u2031_ = new sprtyo<>();

   static {
      spr_u257A__u2507_/* $VF was: spr╺┇ */();
   }

   @sprtea
   public static com.spire.presentation.packages.sprskn[] spr_u25A6__u2507_(int[] arg0, int[] arg1, boolean arg2, com.spire.presentation.packages.sprjqn arg3) {
      com.spire.presentation.packages.sprtyo recoveredValue2 = new com.spire.presentation.packages.sprtyo((int)((com.spire.presentation.packages.sprunn.spr_u201D_)));
      com.spire.presentation.packages.sprtyo recoveredValue3 = recoveredValue2;
      int[] recoveredValue4 = arg0;
      int recoveredValue5 = arg0.length;
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue7);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         if (recoveredValue9 >= recoveredValue6) {
            int[] recoveredValue11 = arg1;
            int recoveredValue12 = arg1.length;
            int recoveredValue13 = recoveredValue12;
            int recoveredValue14 = 0;
            int recoveredValue15 = (int)(recoveredValue14);
            int recoveredValue16 = (int)(0);
            looprecoveredValue17: while (true) {
               if (recoveredValue16 >= recoveredValue13) {
                  joinrecoveredValue18: {
            if ((arg2 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue18;
                  } else {
                     com.spire.presentation.packages.sprunn.spr_u2589__u2508_((com.spire.presentation.packages.sprtyo)(recoveredValue3), (com.spire.presentation.packages.sprjqn)(arg3));
                     
                     break joinrecoveredValue18;
                  }
                  }
                  com.spire.presentation.packages.sprskn recoveredValue22 = new com.spire.presentation.packages.sprskn();
                  int recoveredValue23 = ((com.spire.presentation.packages.sprtyo)(recoveredValue3)).size();
                  com.sun.jna.Structure[] recoveredValue24 = ((com.spire.presentation.packages.sprskn)(recoveredValue22)).toArray((int)(recoveredValue23));
                  com.spire.presentation.packages.sprskn[] recoveredValue25 = (com.spire.presentation.packages.sprskn[])((java.lang.Object)(recoveredValue24));
                  com.spire.presentation.packages.sprskn[] recoveredValue26 = (com.spire.presentation.packages.sprskn[])((java.lang.Object)(recoveredValue25));
                  com.spire.presentation.packages.sprskn[] recoveredValue27 = recoveredValue26;
                  int recoveredValue28 = 0;
                  com.spire.presentation.packages.sproq recoveredValue29 = ((com.spire.presentation.packages.sprtyo)(recoveredValue3)).spr_u232D__u2525_();
                  java.util.Iterator recoveredValue30 = ((com.spire.presentation.packages.sproq)(recoveredValue29)).iterator();
                  java.util.Iterator recoveredValue31 = recoveredValue30;
                  int recoveredValue32 = (int)(recoveredValue28);
                  java.util.Iterator recoveredValue33 = (java.util.Iterator)(recoveredValue30);
                  looprecoveredValue34: while (true) {
                     boolean recoveredValue35 = ((java.util.Iterator)(recoveredValue33)).hasNext();
                     if ((recoveredValue35 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprskn[])(recoveredValue27);
                     } else {
                        java.lang.Object recoveredValue36 = ((java.util.Iterator)(recoveredValue31)).next();
                        com.spire.presentation.packages.sprnyja recoveredValue37 = (com.spire.presentation.packages.sprnyja)((java.lang.Object)(recoveredValue36));
                        com.spire.presentation.packages.sprnyja recoveredValue38 = recoveredValue37;
                        java.lang.Object recoveredValue39 = ((com.spire.presentation.packages.sprnyja)(recoveredValue37)).getKey();
                        java.lang.Integer recoveredValue40 = (java.lang.Integer)((java.lang.Object)(recoveredValue39));
                        int recoveredValue41 = ((java.lang.Integer)(recoveredValue40)).intValue();
                        int recoveredValue42 = recoveredValue41;
                        java.lang.Object recoveredValue43 = ((com.spire.presentation.packages.sprnyja)(recoveredValue38)).getValue();
                        java.lang.Boolean recoveredValue44 = (java.lang.Boolean)((java.lang.Object)(recoveredValue43));
                        boolean recoveredValue45 = ((java.lang.Boolean)(recoveredValue44)).booleanValue();
                        joinrecoveredValue46: {
                  if ((recoveredValue45 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprtyo recoveredValue47 = com.spire.presentation.packages.sprunn.spr_u203C_;
                           java.lang.Integer recoveredValue48 = java.lang.Integer.valueOf((int)(recoveredValue42));
                           java.lang.Object recoveredValue49 = ((com.spire.presentation.packages.sprtyo)(recoveredValue47)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue48));
                           com.spire.presentation.packages.sprskn recoveredValue50 = (com.spire.presentation.packages.sprskn)((java.lang.Object)(recoveredValue49));
                           ((java.lang.Object[])(recoveredValue27))[recoveredValue32] = recoveredValue50;
                           
                           break joinrecoveredValue46;
                        } else {
                           com.spire.presentation.packages.sprtyo recoveredValue52 = com.spire.presentation.packages.sprunn.spr_u2031_;
                           java.lang.Integer recoveredValue53 = java.lang.Integer.valueOf((int)(recoveredValue42));
                           java.lang.Object recoveredValue54 = ((com.spire.presentation.packages.sprtyo)(recoveredValue52)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue53));
                           com.spire.presentation.packages.sprskn recoveredValue55 = (com.spire.presentation.packages.sprskn)((java.lang.Object)(recoveredValue54));
                           ((java.lang.Object[])(recoveredValue27))[recoveredValue32] = recoveredValue55;
                           
                           break joinrecoveredValue46;
                        }
                        }
                        int recoveredValue57 = recoveredValue32 + (1);
                        int recoveredValue58 = (int)(recoveredValue57);
                        java.util.Iterator recoveredValue59 = (java.util.Iterator)(recoveredValue31);
                        recoveredValue32 = recoveredValue58;
                        recoveredValue33 = recoveredValue59;
                        continue looprecoveredValue34;
                     }
                  }
               } else {
                  int recoveredValue60 = recoveredValue11[recoveredValue15];
                  int recoveredValue61 = recoveredValue60;
                  java.lang.Integer recoveredValue62 = java.lang.Integer.valueOf((int)(recoveredValue60));
                  int recoveredValue63 = recoveredValue15 + (1);
                  java.lang.Boolean recoveredValue64 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                  ((com.spire.presentation.packages.sprtyo)(recoveredValue3)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue62), (java.lang.Object)(recoveredValue64));
                  int recoveredValue65 = (int)(recoveredValue63);
                  int recoveredValue66 = (int)(recoveredValue63);
                  recoveredValue15 = recoveredValue65;
                  recoveredValue16 = recoveredValue66;
                  continue looprecoveredValue17;
               }
            }
         } else {
            int recoveredValue67 = recoveredValue4[recoveredValue8];
            int recoveredValue68 = recoveredValue67;
            java.lang.Integer recoveredValue69 = java.lang.Integer.valueOf((int)(recoveredValue67));
            int recoveredValue70 = recoveredValue8 + (1);
            java.lang.Boolean recoveredValue71 = java.lang.Boolean.valueOf((boolean)(((1 & 1) != 0)));
            ((com.spire.presentation.packages.sprtyo)(recoveredValue3)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue69), (java.lang.Object)(recoveredValue71));
            int recoveredValue72 = (int)(recoveredValue70);
            int recoveredValue73 = (int)(recoveredValue70);
            recoveredValue8 = recoveredValue72;
            recoveredValue9 = recoveredValue73;
            continue looprecoveredValue10;
         }
      }
   }

   @sprtea
   public static String spr_u2591__u2507_/* $VF was: spr░┇ */(int i) {
      switch (i) {
         case 1667460464:
         default:
            return sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000;\u000e(");
         case 1668049255:

            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("p*z!");
         case 1684826471:
            return sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00074\n?");
         case 1751935335:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("{*z!");
         case 1801810542:
            return "kern";
         case 1818847073:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f/t'");
         case 1819178349:
            return sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f6\u00165");
         case 1869509997:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("|(f+");
         case 1886287213:
            return sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00136\u00165");
         case 1919707495:
            return sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00114\n?");
         case 1936928817:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("`5#w");
         case 1936928818:
            return sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010+Sj");
         case 1936928819:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("`5#u");
         case 1936928820:
            return sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010+Sl");
         case 1936928821:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("`5#s");
         case 1936928822:
            return sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010+Sn");
         case 1936928823:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("`5#q");
         case 1936928824:
            return sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010+S`");
         case 1936928825:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("`5#\u007f");
         case 1936929072:
            return sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010+Rh");
         case 1936929073:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("`5\"w");
         case 1936929074:
            return sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010+Rj");
         case 1936929075:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("`5\"u");
         case 1936929076:
            return sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010+Rl");
         case 1936929077:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("`5\"s");
         case 1936929078:
            return sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010+Rn");
         case 1936929079:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("`5\"q");
         case 1936929080:
            return sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010+R`");
         case 1936929081:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("`5\"\u007f");
         case 1936929328:
            return sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010+Qh");
         case 1953396077:
            return spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("g(f+");
         case 1986359924:
            return "vert";
         case 1987212338:
            return sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015*\u0017j");
      }
   }

   private static void spr_u2589__u2508_(com.spire.presentation.packages.sprtyo arg0, com.spire.presentation.packages.sprjqn arg1) {
      com.spire.presentation.packages.sprjqn recoveredValue0 = com.spire.presentation.packages.sprjqn.spr_u224B_;
      if (((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue0))) {
         int recoveredValue1 = 0;
         com.spire.presentation.packages.sprjqn recoveredValue2 = com.spire.presentation.packages.sprjqn.spr_u251A_;
         if (((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue2))) {
            int recoveredValue3 = 0;
            java.lang.Integer recoveredValue4 = java.lang.Integer.valueOf((int)(1667460464));
            boolean recoveredValue5 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue4));
            if ((recoveredValue5 ? 1 : 0) != 0) {
               if (recoveredValue1 != 0) {
                  if (recoveredValue1 != 0) {
                     return;
                  } else {
                     if (recoveredValue3 != 0) {
                        return;
                     } else {
                        java.lang.Integer recoveredValue6 = java.lang.Integer.valueOf((int)(1818847073));
                        boolean recoveredValue7 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue6));
                        if ((recoveredValue7 ? 1 : 0) != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue8 = java.lang.Integer.valueOf((int)(1818847073));
                           java.lang.Boolean recoveredValue9 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                           ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue8), (java.lang.Object)(recoveredValue9));
                           return;
                        }
                     }
                  }
               } else {
                  java.lang.Integer recoveredValue10 = java.lang.Integer.valueOf((int)(1801810542));
                  boolean recoveredValue11 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue10));
                  if ((recoveredValue11 ? 1 : 0) != 0) {
                     if (recoveredValue1 != 0) {
                        return;
                     } else {
                        if (recoveredValue3 != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue12 = java.lang.Integer.valueOf((int)(1818847073));
                           boolean recoveredValue13 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue12));
                           if ((recoveredValue13 ? 1 : 0) != 0) {
                              return;
                           } else {
                              java.lang.Integer recoveredValue14 = java.lang.Integer.valueOf((int)(1818847073));
                              java.lang.Boolean recoveredValue15 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue14), (java.lang.Object)(recoveredValue15));
                              return;
                           }
                        }
                     }
                  } else {
                     java.lang.Integer recoveredValue16 = java.lang.Integer.valueOf((int)(1801810542));
                     java.lang.Boolean recoveredValue17 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                     ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue16), (java.lang.Object)(recoveredValue17));
                     if (recoveredValue1 != 0) {
                        return;
                     } else {
                        if (recoveredValue3 != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue18 = java.lang.Integer.valueOf((int)(1818847073));
                           boolean recoveredValue19 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue18));
                           if ((recoveredValue19 ? 1 : 0) != 0) {
                              return;
                           } else {
                              java.lang.Integer recoveredValue20 = java.lang.Integer.valueOf((int)(1818847073));
                              java.lang.Boolean recoveredValue21 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue20), (java.lang.Object)(recoveredValue21));
                              return;
                           }
                        }
                     }
                  }
               }
            } else {
               java.lang.Integer recoveredValue22 = java.lang.Integer.valueOf((int)(1667460464));
               java.lang.Boolean recoveredValue23 = java.lang.Boolean.valueOf((boolean)(((1 & 1) != 0)));
               ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue22), (java.lang.Object)(recoveredValue23));
               if (recoveredValue1 != 0) {
                  if (recoveredValue1 != 0) {
                     return;
                  } else {
                     if (recoveredValue3 != 0) {
                        return;
                     } else {
                        java.lang.Integer recoveredValue24 = java.lang.Integer.valueOf((int)(1818847073));
                        boolean recoveredValue25 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue24));
                        if ((recoveredValue25 ? 1 : 0) != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue26 = java.lang.Integer.valueOf((int)(1818847073));
                           java.lang.Boolean recoveredValue27 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                           ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue26), (java.lang.Object)(recoveredValue27));
                           return;
                        }
                     }
                  }
               } else {
                  java.lang.Integer recoveredValue28 = java.lang.Integer.valueOf((int)(1801810542));
                  boolean recoveredValue29 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue28));
                  if ((recoveredValue29 ? 1 : 0) != 0) {
                     if (recoveredValue1 != 0) {
                        return;
                     } else {
                        if (recoveredValue3 != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue30 = java.lang.Integer.valueOf((int)(1818847073));
                           boolean recoveredValue31 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue30));
                           if ((recoveredValue31 ? 1 : 0) != 0) {
                              return;
                           } else {
                              java.lang.Integer recoveredValue32 = java.lang.Integer.valueOf((int)(1818847073));
                              java.lang.Boolean recoveredValue33 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue32), (java.lang.Object)(recoveredValue33));
                              return;
                           }
                        }
                     }
                  } else {
                     java.lang.Integer recoveredValue34 = java.lang.Integer.valueOf((int)(1801810542));
                     java.lang.Boolean recoveredValue35 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                     ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue34), (java.lang.Object)(recoveredValue35));
                     if (recoveredValue1 != 0) {
                        return;
                     } else {
                        if (recoveredValue3 != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue36 = java.lang.Integer.valueOf((int)(1818847073));
                           boolean recoveredValue37 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue36));
                           if ((recoveredValue37 ? 1 : 0) != 0) {
                              return;
                           } else {
                              java.lang.Integer recoveredValue38 = java.lang.Integer.valueOf((int)(1818847073));
                              java.lang.Boolean recoveredValue39 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue38), (java.lang.Object)(recoveredValue39));
                              return;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue40 = 1;
            java.lang.Integer recoveredValue41 = java.lang.Integer.valueOf((int)(1667460464));
            boolean recoveredValue42 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue41));
            if ((recoveredValue42 ? 1 : 0) != 0) {
               if (recoveredValue1 != 0) {
                  if (recoveredValue1 != 0) {
                     return;
                  } else {
                     if (recoveredValue40 != 0) {
                        return;
                     } else {
                        java.lang.Integer recoveredValue43 = java.lang.Integer.valueOf((int)(1818847073));
                        boolean recoveredValue44 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue43));
                        if ((recoveredValue44 ? 1 : 0) != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue45 = java.lang.Integer.valueOf((int)(1818847073));
                           java.lang.Boolean recoveredValue46 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                           ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue45), (java.lang.Object)(recoveredValue46));
                           return;
                        }
                     }
                  }
               } else {
                  java.lang.Integer recoveredValue47 = java.lang.Integer.valueOf((int)(1801810542));
                  boolean recoveredValue48 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue47));
                  if ((recoveredValue48 ? 1 : 0) != 0) {
                     if (recoveredValue1 != 0) {
                        return;
                     } else {
                        if (recoveredValue40 != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue49 = java.lang.Integer.valueOf((int)(1818847073));
                           boolean recoveredValue50 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue49));
                           if ((recoveredValue50 ? 1 : 0) != 0) {
                              return;
                           } else {
                              java.lang.Integer recoveredValue51 = java.lang.Integer.valueOf((int)(1818847073));
                              java.lang.Boolean recoveredValue52 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue51), (java.lang.Object)(recoveredValue52));
                              return;
                           }
                        }
                     }
                  } else {
                     java.lang.Integer recoveredValue53 = java.lang.Integer.valueOf((int)(1801810542));
                     java.lang.Boolean recoveredValue54 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                     ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue53), (java.lang.Object)(recoveredValue54));
                     if (recoveredValue1 != 0) {
                        return;
                     } else {
                        if (recoveredValue40 != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue55 = java.lang.Integer.valueOf((int)(1818847073));
                           boolean recoveredValue56 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue55));
                           if ((recoveredValue56 ? 1 : 0) != 0) {
                              return;
                           } else {
                              java.lang.Integer recoveredValue57 = java.lang.Integer.valueOf((int)(1818847073));
                              java.lang.Boolean recoveredValue58 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue57), (java.lang.Object)(recoveredValue58));
                              return;
                           }
                        }
                     }
                  }
               }
            } else {
               java.lang.Integer recoveredValue59 = java.lang.Integer.valueOf((int)(1667460464));
               java.lang.Boolean recoveredValue60 = java.lang.Boolean.valueOf((boolean)(((1 & 1) != 0)));
               ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue59), (java.lang.Object)(recoveredValue60));
               if (recoveredValue1 != 0) {
                  if (recoveredValue1 != 0) {
                     return;
                  } else {
                     if (recoveredValue40 != 0) {
                        return;
                     } else {
                        java.lang.Integer recoveredValue61 = java.lang.Integer.valueOf((int)(1818847073));
                        boolean recoveredValue62 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue61));
                        if ((recoveredValue62 ? 1 : 0) != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue63 = java.lang.Integer.valueOf((int)(1818847073));
                           java.lang.Boolean recoveredValue64 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                           ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue63), (java.lang.Object)(recoveredValue64));
                           return;
                        }
                     }
                  }
               } else {
                  java.lang.Integer recoveredValue65 = java.lang.Integer.valueOf((int)(1801810542));
                  boolean recoveredValue66 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue65));
                  if ((recoveredValue66 ? 1 : 0) != 0) {
                     if (recoveredValue1 != 0) {
                        return;
                     } else {
                        if (recoveredValue40 != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue67 = java.lang.Integer.valueOf((int)(1818847073));
                           boolean recoveredValue68 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue67));
                           if ((recoveredValue68 ? 1 : 0) != 0) {
                              return;
                           } else {
                              java.lang.Integer recoveredValue69 = java.lang.Integer.valueOf((int)(1818847073));
                              java.lang.Boolean recoveredValue70 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue69), (java.lang.Object)(recoveredValue70));
                              return;
                           }
                        }
                     }
                  } else {
                     java.lang.Integer recoveredValue71 = java.lang.Integer.valueOf((int)(1801810542));
                     java.lang.Boolean recoveredValue72 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                     ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue71), (java.lang.Object)(recoveredValue72));
                     if (recoveredValue1 != 0) {
                        return;
                     } else {
                        if (recoveredValue40 != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue73 = java.lang.Integer.valueOf((int)(1818847073));
                           boolean recoveredValue74 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue73));
                           if ((recoveredValue74 ? 1 : 0) != 0) {
                              return;
                           } else {
                              java.lang.Integer recoveredValue75 = java.lang.Integer.valueOf((int)(1818847073));
                              java.lang.Boolean recoveredValue76 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue75), (java.lang.Object)(recoveredValue76));
                              return;
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue77 = 1;
         com.spire.presentation.packages.sprjqn recoveredValue78 = com.spire.presentation.packages.sprjqn.spr_u251A_;
         if (((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue78))) {
            int recoveredValue79 = 0;
            java.lang.Integer recoveredValue80 = java.lang.Integer.valueOf((int)(1667460464));
            boolean recoveredValue81 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue80));
            if ((recoveredValue81 ? 1 : 0) != 0) {
               if (recoveredValue77 != 0) {
                  if (recoveredValue77 != 0) {
                     return;
                  } else {
                     if (recoveredValue79 != 0) {
                        return;
                     } else {
                        java.lang.Integer recoveredValue82 = java.lang.Integer.valueOf((int)(1818847073));
                        boolean recoveredValue83 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue82));
                        if ((recoveredValue83 ? 1 : 0) != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue84 = java.lang.Integer.valueOf((int)(1818847073));
                           java.lang.Boolean recoveredValue85 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                           ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue84), (java.lang.Object)(recoveredValue85));
                           return;
                        }
                     }
                  }
               } else {
                  java.lang.Integer recoveredValue86 = java.lang.Integer.valueOf((int)(1801810542));
                  boolean recoveredValue87 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue86));
                  if ((recoveredValue87 ? 1 : 0) != 0) {
                     if (recoveredValue77 != 0) {
                        return;
                     } else {
                        if (recoveredValue79 != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue88 = java.lang.Integer.valueOf((int)(1818847073));
                           boolean recoveredValue89 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue88));
                           if ((recoveredValue89 ? 1 : 0) != 0) {
                              return;
                           } else {
                              java.lang.Integer recoveredValue90 = java.lang.Integer.valueOf((int)(1818847073));
                              java.lang.Boolean recoveredValue91 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue90), (java.lang.Object)(recoveredValue91));
                              return;
                           }
                        }
                     }
                  } else {
                     java.lang.Integer recoveredValue92 = java.lang.Integer.valueOf((int)(1801810542));
                     java.lang.Boolean recoveredValue93 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                     ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue92), (java.lang.Object)(recoveredValue93));
                     if (recoveredValue77 != 0) {
                        return;
                     } else {
                        if (recoveredValue79 != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue94 = java.lang.Integer.valueOf((int)(1818847073));
                           boolean recoveredValue95 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue94));
                           if ((recoveredValue95 ? 1 : 0) != 0) {
                              return;
                           } else {
                              java.lang.Integer recoveredValue96 = java.lang.Integer.valueOf((int)(1818847073));
                              java.lang.Boolean recoveredValue97 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue96), (java.lang.Object)(recoveredValue97));
                              return;
                           }
                        }
                     }
                  }
               }
            } else {
               java.lang.Integer recoveredValue98 = java.lang.Integer.valueOf((int)(1667460464));
               java.lang.Boolean recoveredValue99 = java.lang.Boolean.valueOf((boolean)(((1 & 1) != 0)));
               ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue98), (java.lang.Object)(recoveredValue99));
               if (recoveredValue77 != 0) {
                  if (recoveredValue77 != 0) {
                     return;
                  } else {
                     if (recoveredValue79 != 0) {
                        return;
                     } else {
                        java.lang.Integer recoveredValue100 = java.lang.Integer.valueOf((int)(1818847073));
                        boolean recoveredValue101 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue100));
                        if ((recoveredValue101 ? 1 : 0) != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue102 = java.lang.Integer.valueOf((int)(1818847073));
                           java.lang.Boolean recoveredValue103 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                           ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue102), (java.lang.Object)(recoveredValue103));
                           return;
                        }
                     }
                  }
               } else {
                  java.lang.Integer recoveredValue104 = java.lang.Integer.valueOf((int)(1801810542));
                  boolean recoveredValue105 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue104));
                  if ((recoveredValue105 ? 1 : 0) != 0) {
                     if (recoveredValue77 != 0) {
                        return;
                     } else {
                        if (recoveredValue79 != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue106 = java.lang.Integer.valueOf((int)(1818847073));
                           boolean recoveredValue107 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue106));
                           if ((recoveredValue107 ? 1 : 0) != 0) {
                              return;
                           } else {
                              java.lang.Integer recoveredValue108 = java.lang.Integer.valueOf((int)(1818847073));
                              java.lang.Boolean recoveredValue109 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue108), (java.lang.Object)(recoveredValue109));
                              return;
                           }
                        }
                     }
                  } else {
                     java.lang.Integer recoveredValue110 = java.lang.Integer.valueOf((int)(1801810542));
                     java.lang.Boolean recoveredValue111 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                     ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue110), (java.lang.Object)(recoveredValue111));
                     if (recoveredValue77 != 0) {
                        return;
                     } else {
                        if (recoveredValue79 != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue112 = java.lang.Integer.valueOf((int)(1818847073));
                           boolean recoveredValue113 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue112));
                           if ((recoveredValue113 ? 1 : 0) != 0) {
                              return;
                           } else {
                              java.lang.Integer recoveredValue114 = java.lang.Integer.valueOf((int)(1818847073));
                              java.lang.Boolean recoveredValue115 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue114), (java.lang.Object)(recoveredValue115));
                              return;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue116 = 1;
            java.lang.Integer recoveredValue117 = java.lang.Integer.valueOf((int)(1667460464));
            boolean recoveredValue118 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue117));
            if ((recoveredValue118 ? 1 : 0) != 0) {
               if (recoveredValue77 != 0) {
                  if (recoveredValue77 != 0) {
                     return;
                  } else {
                     if (recoveredValue116 != 0) {
                        return;
                     } else {
                        java.lang.Integer recoveredValue119 = java.lang.Integer.valueOf((int)(1818847073));
                        boolean recoveredValue120 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue119));
                        if ((recoveredValue120 ? 1 : 0) != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue121 = java.lang.Integer.valueOf((int)(1818847073));
                           java.lang.Boolean recoveredValue122 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                           ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue121), (java.lang.Object)(recoveredValue122));
                           return;
                        }
                     }
                  }
               } else {
                  java.lang.Integer recoveredValue123 = java.lang.Integer.valueOf((int)(1801810542));
                  boolean recoveredValue124 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue123));
                  if ((recoveredValue124 ? 1 : 0) != 0) {
                     if (recoveredValue77 != 0) {
                        return;
                     } else {
                        if (recoveredValue116 != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue125 = java.lang.Integer.valueOf((int)(1818847073));
                           boolean recoveredValue126 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue125));
                           if ((recoveredValue126 ? 1 : 0) != 0) {
                              return;
                           } else {
                              java.lang.Integer recoveredValue127 = java.lang.Integer.valueOf((int)(1818847073));
                              java.lang.Boolean recoveredValue128 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue127), (java.lang.Object)(recoveredValue128));
                              return;
                           }
                        }
                     }
                  } else {
                     java.lang.Integer recoveredValue129 = java.lang.Integer.valueOf((int)(1801810542));
                     java.lang.Boolean recoveredValue130 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                     ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue129), (java.lang.Object)(recoveredValue130));
                     if (recoveredValue77 != 0) {
                        return;
                     } else {
                        if (recoveredValue116 != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue131 = java.lang.Integer.valueOf((int)(1818847073));
                           boolean recoveredValue132 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue131));
                           if ((recoveredValue132 ? 1 : 0) != 0) {
                              return;
                           } else {
                              java.lang.Integer recoveredValue133 = java.lang.Integer.valueOf((int)(1818847073));
                              java.lang.Boolean recoveredValue134 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue133), (java.lang.Object)(recoveredValue134));
                              return;
                           }
                        }
                     }
                  }
               }
            } else {
               java.lang.Integer recoveredValue135 = java.lang.Integer.valueOf((int)(1667460464));
               java.lang.Boolean recoveredValue136 = java.lang.Boolean.valueOf((boolean)(((1 & 1) != 0)));
               ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue135), (java.lang.Object)(recoveredValue136));
               if (recoveredValue77 != 0) {
                  if (recoveredValue77 != 0) {
                     return;
                  } else {
                     if (recoveredValue116 != 0) {
                        return;
                     } else {
                        java.lang.Integer recoveredValue137 = java.lang.Integer.valueOf((int)(1818847073));
                        boolean recoveredValue138 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue137));
                        if ((recoveredValue138 ? 1 : 0) != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue139 = java.lang.Integer.valueOf((int)(1818847073));
                           java.lang.Boolean recoveredValue140 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                           ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue139), (java.lang.Object)(recoveredValue140));
                           return;
                        }
                     }
                  }
               } else {
                  java.lang.Integer recoveredValue141 = java.lang.Integer.valueOf((int)(1801810542));
                  boolean recoveredValue142 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue141));
                  if ((recoveredValue142 ? 1 : 0) != 0) {
                     if (recoveredValue77 != 0) {
                        return;
                     } else {
                        if (recoveredValue116 != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue143 = java.lang.Integer.valueOf((int)(1818847073));
                           boolean recoveredValue144 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue143));
                           if ((recoveredValue144 ? 1 : 0) != 0) {
                              return;
                           } else {
                              java.lang.Integer recoveredValue145 = java.lang.Integer.valueOf((int)(1818847073));
                              java.lang.Boolean recoveredValue146 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue145), (java.lang.Object)(recoveredValue146));
                              return;
                           }
                        }
                     }
                  } else {
                     java.lang.Integer recoveredValue147 = java.lang.Integer.valueOf((int)(1801810542));
                     java.lang.Boolean recoveredValue148 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                     ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue147), (java.lang.Object)(recoveredValue148));
                     if (recoveredValue77 != 0) {
                        return;
                     } else {
                        if (recoveredValue116 != 0) {
                           return;
                        } else {
                           java.lang.Integer recoveredValue149 = java.lang.Integer.valueOf((int)(1818847073));
                           boolean recoveredValue150 = ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue149));
                           if ((recoveredValue150 ? 1 : 0) != 0) {
                              return;
                           } else {
                              java.lang.Integer recoveredValue151 = java.lang.Integer.valueOf((int)(1818847073));
                              java.lang.Boolean recoveredValue152 = java.lang.Boolean.valueOf((boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprtyo)(arg0)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue151), (java.lang.Object)(recoveredValue152));
                              return;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }


   public sprunn() {
      super();
      return;
   }

   private static void spr_u257A__u2507_() {
      int[] recoveredValue0 = com.spire.presentation.packages.sprtmn.spr_u2551__u00AC_();
      int[] recoveredValue1 = (int[])((java.lang.Object)(recoveredValue0));
      int[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = recoveredValue1.length;
      com.spire.presentation.packages.sprunn.spr_u201D_ = recoveredValue3;
      int[] recoveredValue4 = recoveredValue2;
      int recoveredValue5 = recoveredValue2.length;
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue7);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         if (recoveredValue9 >= recoveredValue6) {
            return;
         } else {
            int recoveredValue11 = recoveredValue4[recoveredValue8];
            int recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprskn recoveredValue14 = new com.spire.presentation.packages.sprskn();
            com.spire.presentation.packages.sprskn recoveredValue15 = recoveredValue14;
            ((com.spire.presentation.packages.sprskn)(recoveredValue15)).setStart((int)(0));
            ((com.spire.presentation.packages.sprskn)(recoveredValue15)).setEnd((int)(2147483647));
            java.lang.String recoveredValue16 = com.spire.presentation.packages.sprunn.spr_u2591__u2507_((int)(recoveredValue12));
            com.spire.presentation.packages.sprmjn recoveredValue17 = com.spire.presentation.packages.sprmjn.spr_u00AE__u2507_((java.lang.String)(recoveredValue16));
            ((com.spire.presentation.packages.sprskn)(recoveredValue15)).setTag((com.spire.presentation.packages.sprmjn)(recoveredValue17));
            ((com.spire.presentation.packages.sprskn)(recoveredValue15)).setValue((int)(0));
            com.spire.presentation.packages.sprskn recoveredValue19 = new com.spire.presentation.packages.sprskn();
            com.spire.presentation.packages.sprskn recoveredValue20 = recoveredValue19;
            ((com.spire.presentation.packages.sprskn)(recoveredValue20)).setStart((int)(0));
            ((com.spire.presentation.packages.sprskn)(recoveredValue20)).setEnd((int)(2147483647));
            java.lang.String recoveredValue21 = com.spire.presentation.packages.sprunn.spr_u2591__u2507_((int)(recoveredValue12));
            com.spire.presentation.packages.sprmjn recoveredValue22 = com.spire.presentation.packages.sprmjn.spr_u00AE__u2507_((java.lang.String)(recoveredValue21));
            ((com.spire.presentation.packages.sprskn)(recoveredValue20)).setTag((com.spire.presentation.packages.sprmjn)(recoveredValue22));
            ((com.spire.presentation.packages.sprskn)(recoveredValue20)).setValue((int)(1));
            com.spire.presentation.packages.sprtyo recoveredValue23 = com.spire.presentation.packages.sprunn.spr_u203C_;
            java.lang.Integer recoveredValue24 = java.lang.Integer.valueOf((int)(recoveredValue12));
            ((com.spire.presentation.packages.sprtyo)(recoveredValue23)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue24), (java.lang.Object)(recoveredValue15));
            com.spire.presentation.packages.sprtyo recoveredValue25 = com.spire.presentation.packages.sprunn.spr_u2031_;
            int recoveredValue26 = recoveredValue8 + (1);
            java.lang.Integer recoveredValue27 = java.lang.Integer.valueOf((int)(recoveredValue12));
            ((com.spire.presentation.packages.sprtyo)(recoveredValue25)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue27), (java.lang.Object)(recoveredValue20));
            int recoveredValue28 = (int)(recoveredValue26);
            int recoveredValue29 = (int)(recoveredValue26);
            recoveredValue8 = recoveredValue28;
            recoveredValue9 = recoveredValue29;
            continue looprecoveredValue10;
         }
      }
   }
}
