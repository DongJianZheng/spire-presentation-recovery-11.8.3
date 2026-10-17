package com.spire.presentation.packages;

import java.text.CollationKey;
import java.text.Collator;
import java.util.HashMap;

public class sprndja {
   private static final long spr_u201C_ = 1342177311L;
   private Collator spr_u2018_;
   private sprvfja spr_u2020_;
   private static final long spr_u2026_ = 1879048223L;
   private static HashMap<Integer, Collator> spr_u203C_ = new HashMap<>();
   private static final Object spr_u201D_ = new Object();
   private int spr_u2031_;

   private Collator spr_u2505__u232C__uFEFF__u2014_() {
      if (this.spr_u2018_ == null) {
         synchronized (spr_u201D_) {
            this.spr_u2018_ = spr_u203C_.get(this.spr_u2031_);
         }
         if (this.spr_u2018_ == null) this.spr_u2018_ = Collator.getInstance(sprvfja.spr_u2522__u232C__uFEFF__u2014_(this.spr_u2020_));
      }
      return this.spr_u2018_;
   }

      private int spr_u2587__u232B__uFEFF__u2014_(java.lang.String arg0, int arg1, int arg2, java.lang.String arg3, int arg4, int arg5, long arg6) {
      int recoveredValue0 = (arg1 + arg2);
      java.lang.String recoveredValue1 = ((java.lang.String)(arg0)).substring((int)(arg1), (int)(recoveredValue0));
      java.lang.String recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (arg4 + arg5);
      java.lang.String recoveredValue4 = ((java.lang.String)(arg3)).substring((int)(arg4), (int)(recoveredValue3));
      java.lang.String recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (arg6 > 1073741824L ? 1 : arg6 == 1073741824L ? 0 : -1);
      if (recoveredValue6 == 0) {
         int recoveredValue7 = (arg6 > 268435456L ? 1 : arg6 == 268435456L ? 0 : -1);
         if (recoveredValue7 != 0) {
            int recoveredValue8 = this.spr_u2553__u232B__uFEFF__u2014_((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5), (boolean)(((0 & 1) != 0)));
            return (int)(recoveredValue8);
         } else {
            int recoveredValue9 = this.spr_u2553__u232B__uFEFF__u2014_((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5), (boolean)(((1 & 1) != 0)));
            return (int)(recoveredValue9);
         }
      } else {
         int recoveredValue10 = (arg6 > 268435456L ? 1 : arg6 == 268435456L ? 0 : -1);
         if (!(recoveredValue10 != 0)) {
            int recoveredValue11 = (arg6 > 268435456L ? 1 : arg6 == 268435456L ? 0 : -1);
            if (recoveredValue11 != 0) {
               int recoveredValue12 = this.spr_u2553__u232B__uFEFF__u2014_((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5), (boolean)(((0 & 1) != 0)));
               return (int)(recoveredValue12);
            } else {
               int recoveredValue13 = this.spr_u2553__u232B__uFEFF__u2014_((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5), (boolean)(((1 & 1) != 0)));
               return (int)(recoveredValue13);
            }
         }
         long recoveredValue14 = (arg6 & 1L);
         int recoveredValue15 = (recoveredValue14 > 1L ? 1 : recoveredValue14 == 1L ? 0 : -1);
         if (recoveredValue15 == 0) {
            long recoveredValue16 = (arg6 & 2L);
            int recoveredValue17 = (recoveredValue16 > 2L ? 1 : recoveredValue16 == 2L ? 0 : -1);
            if (recoveredValue17 != 0) {
               int recoveredValue18 = 1;
               long recoveredValue19 = (arg6 & 8L);
               int recoveredValue20 = (recoveredValue19 > 8L ? 1 : recoveredValue19 == 8L ? 0 : -1);
               if (recoveredValue20 == 0) {
                  int recoveredValue21 = 2;
                  java.text.Collator recoveredValue22 = this.spr_u2505__u232C__uFEFF__u2014_();
                  java.text.Collator recoveredValue23 = recoveredValue22;
                  ((java.text.Collator)(recoveredValue23)).setStrength((int)(recoveredValue18));
                  ((java.text.Collator)(recoveredValue23)).setDecomposition((int)(recoveredValue21));
                  int recoveredValue24 = ((java.text.Collator)(recoveredValue23)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                  return (int)(recoveredValue24);
               } else {
                  long recoveredValue25 = (arg6 & 4L);
                  int recoveredValue26 = (recoveredValue25 > 4L ? 1 : recoveredValue25 == 4L ? 0 : -1);
                  if (recoveredValue26 == 0) {
                     int recoveredValue27 = 2;
                     java.text.Collator recoveredValue28 = this.spr_u2505__u232C__uFEFF__u2014_();
                     java.text.Collator recoveredValue29 = recoveredValue28;
                     ((java.text.Collator)(recoveredValue29)).setStrength((int)(recoveredValue18));
                     ((java.text.Collator)(recoveredValue29)).setDecomposition((int)(recoveredValue27));
                     int recoveredValue30 = ((java.text.Collator)(recoveredValue29)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                     return (int)(recoveredValue30);
                  } else {
                     long recoveredValue31 = (arg6 & 16L);
                     int recoveredValue32 = (recoveredValue31 > 16L ? 1 : recoveredValue31 == 16L ? 0 : -1);
                     if (recoveredValue32 != 0) {
                        long recoveredValue33 = (arg6 & 2L);
                        int recoveredValue34 = (recoveredValue33 > 2L ? 1 : recoveredValue33 == 2L ? 0 : -1);
                        if (recoveredValue34 != 0) {
                           int recoveredValue35 = 0;
                           java.text.Collator recoveredValue36 = this.spr_u2505__u232C__uFEFF__u2014_();
                           java.text.Collator recoveredValue37 = recoveredValue36;
                           ((java.text.Collator)(recoveredValue37)).setStrength((int)(recoveredValue18));
                           ((java.text.Collator)(recoveredValue37)).setDecomposition((int)(recoveredValue35));
                           int recoveredValue38 = ((java.text.Collator)(recoveredValue37)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                           return (int)(recoveredValue38);
                        } else {
                           int recoveredValue39 = 1;
                           java.text.Collator recoveredValue40 = this.spr_u2505__u232C__uFEFF__u2014_();
                           java.text.Collator recoveredValue41 = recoveredValue40;
                           ((java.text.Collator)(recoveredValue41)).setStrength((int)(recoveredValue18));
                           ((java.text.Collator)(recoveredValue41)).setDecomposition((int)(recoveredValue39));
                           int recoveredValue42 = ((java.text.Collator)(recoveredValue41)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                           return (int)(recoveredValue42);
                        }
                     } else {
                        int recoveredValue43 = 2;
                        java.text.Collator recoveredValue44 = this.spr_u2505__u232C__uFEFF__u2014_();
                        java.text.Collator recoveredValue45 = recoveredValue44;
                        ((java.text.Collator)(recoveredValue45)).setStrength((int)(recoveredValue18));
                        ((java.text.Collator)(recoveredValue45)).setDecomposition((int)(recoveredValue43));
                        int recoveredValue46 = ((java.text.Collator)(recoveredValue45)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                        return (int)(recoveredValue46);
                     }
                  }
               }
            } else {
               int recoveredValue47 = 0;
               long recoveredValue48 = (arg6 & 8L);
               int recoveredValue49 = (recoveredValue48 > 8L ? 1 : recoveredValue48 == 8L ? 0 : -1);
               if (recoveredValue49 == 0) {
                  int recoveredValue50 = 2;
                  java.text.Collator recoveredValue51 = this.spr_u2505__u232C__uFEFF__u2014_();
                  java.text.Collator recoveredValue52 = recoveredValue51;
                  ((java.text.Collator)(recoveredValue52)).setStrength((int)(recoveredValue47));
                  ((java.text.Collator)(recoveredValue52)).setDecomposition((int)(recoveredValue50));
                  int recoveredValue53 = ((java.text.Collator)(recoveredValue52)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                  return (int)(recoveredValue53);
               } else {
                  long recoveredValue54 = (arg6 & 4L);
                  int recoveredValue55 = (recoveredValue54 > 4L ? 1 : recoveredValue54 == 4L ? 0 : -1);
                  if (recoveredValue55 == 0) {
                     int recoveredValue56 = 2;
                     java.text.Collator recoveredValue57 = this.spr_u2505__u232C__uFEFF__u2014_();
                     java.text.Collator recoveredValue58 = recoveredValue57;
                     ((java.text.Collator)(recoveredValue58)).setStrength((int)(recoveredValue47));
                     ((java.text.Collator)(recoveredValue58)).setDecomposition((int)(recoveredValue56));
                     int recoveredValue59 = ((java.text.Collator)(recoveredValue58)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                     return (int)(recoveredValue59);
                  } else {
                     long recoveredValue60 = (arg6 & 16L);
                     int recoveredValue61 = (recoveredValue60 > 16L ? 1 : recoveredValue60 == 16L ? 0 : -1);
                     if (recoveredValue61 != 0) {
                        long recoveredValue62 = (arg6 & 2L);
                        int recoveredValue63 = (recoveredValue62 > 2L ? 1 : recoveredValue62 == 2L ? 0 : -1);
                        if (recoveredValue63 != 0) {
                           int recoveredValue64 = 0;
                           java.text.Collator recoveredValue65 = this.spr_u2505__u232C__uFEFF__u2014_();
                           java.text.Collator recoveredValue66 = recoveredValue65;
                           ((java.text.Collator)(recoveredValue66)).setStrength((int)(recoveredValue47));
                           ((java.text.Collator)(recoveredValue66)).setDecomposition((int)(recoveredValue64));
                           int recoveredValue67 = ((java.text.Collator)(recoveredValue66)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                           return (int)(recoveredValue67);
                        } else {
                           int recoveredValue68 = 1;
                           java.text.Collator recoveredValue69 = this.spr_u2505__u232C__uFEFF__u2014_();
                           java.text.Collator recoveredValue70 = recoveredValue69;
                           ((java.text.Collator)(recoveredValue70)).setStrength((int)(recoveredValue47));
                           ((java.text.Collator)(recoveredValue70)).setDecomposition((int)(recoveredValue68));
                           int recoveredValue71 = ((java.text.Collator)(recoveredValue70)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                           return (int)(recoveredValue71);
                        }
                     } else {
                        int recoveredValue72 = 2;
                        java.text.Collator recoveredValue73 = this.spr_u2505__u232C__uFEFF__u2014_();
                        java.text.Collator recoveredValue74 = recoveredValue73;
                        ((java.text.Collator)(recoveredValue74)).setStrength((int)(recoveredValue47));
                        ((java.text.Collator)(recoveredValue74)).setDecomposition((int)(recoveredValue72));
                        int recoveredValue75 = ((java.text.Collator)(recoveredValue74)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                        return (int)(recoveredValue75);
                     }
                  }
               }
            }
         } else {
            long recoveredValue76 = (arg6 & 268435456L);
            int recoveredValue77 = (recoveredValue76 > 268435456L ? 1 : recoveredValue76 == 268435456L ? 0 : -1);
            if (recoveredValue77 != 0) {
               int recoveredValue78 = 2;
               long recoveredValue79 = (arg6 & 8L);
               int recoveredValue80 = (recoveredValue79 > 8L ? 1 : recoveredValue79 == 8L ? 0 : -1);
               if (recoveredValue80 == 0) {
                  int recoveredValue81 = 2;
                  java.text.Collator recoveredValue82 = this.spr_u2505__u232C__uFEFF__u2014_();
                  java.text.Collator recoveredValue83 = recoveredValue82;
                  ((java.text.Collator)(recoveredValue83)).setStrength((int)(recoveredValue78));
                  ((java.text.Collator)(recoveredValue83)).setDecomposition((int)(recoveredValue81));
                  int recoveredValue84 = ((java.text.Collator)(recoveredValue83)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                  return (int)(recoveredValue84);
               } else {
                  long recoveredValue85 = (arg6 & 4L);
                  int recoveredValue86 = (recoveredValue85 > 4L ? 1 : recoveredValue85 == 4L ? 0 : -1);
                  if (recoveredValue86 == 0) {
                     int recoveredValue87 = 2;
                     java.text.Collator recoveredValue88 = this.spr_u2505__u232C__uFEFF__u2014_();
                     java.text.Collator recoveredValue89 = recoveredValue88;
                     ((java.text.Collator)(recoveredValue89)).setStrength((int)(recoveredValue78));
                     ((java.text.Collator)(recoveredValue89)).setDecomposition((int)(recoveredValue87));
                     int recoveredValue90 = ((java.text.Collator)(recoveredValue89)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                     return (int)(recoveredValue90);
                  } else {
                     long recoveredValue91 = (arg6 & 16L);
                     int recoveredValue92 = (recoveredValue91 > 16L ? 1 : recoveredValue91 == 16L ? 0 : -1);
                     if (recoveredValue92 != 0) {
                        long recoveredValue93 = (arg6 & 2L);
                        int recoveredValue94 = (recoveredValue93 > 2L ? 1 : recoveredValue93 == 2L ? 0 : -1);
                        if (recoveredValue94 != 0) {
                           int recoveredValue95 = 0;
                           java.text.Collator recoveredValue96 = this.spr_u2505__u232C__uFEFF__u2014_();
                           java.text.Collator recoveredValue97 = recoveredValue96;
                           ((java.text.Collator)(recoveredValue97)).setStrength((int)(recoveredValue78));
                           ((java.text.Collator)(recoveredValue97)).setDecomposition((int)(recoveredValue95));
                           int recoveredValue98 = ((java.text.Collator)(recoveredValue97)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                           return (int)(recoveredValue98);
                        } else {
                           int recoveredValue99 = 1;
                           java.text.Collator recoveredValue100 = this.spr_u2505__u232C__uFEFF__u2014_();
                           java.text.Collator recoveredValue101 = recoveredValue100;
                           ((java.text.Collator)(recoveredValue101)).setStrength((int)(recoveredValue78));
                           ((java.text.Collator)(recoveredValue101)).setDecomposition((int)(recoveredValue99));
                           int recoveredValue102 = ((java.text.Collator)(recoveredValue101)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                           return (int)(recoveredValue102);
                        }
                     } else {
                        int recoveredValue103 = 2;
                        java.text.Collator recoveredValue104 = this.spr_u2505__u232C__uFEFF__u2014_();
                        java.text.Collator recoveredValue105 = recoveredValue104;
                        ((java.text.Collator)(recoveredValue105)).setStrength((int)(recoveredValue78));
                        ((java.text.Collator)(recoveredValue105)).setDecomposition((int)(recoveredValue103));
                        int recoveredValue106 = ((java.text.Collator)(recoveredValue105)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                        return (int)(recoveredValue106);
                     }
                  }
               }
            } else {
               long recoveredValue107 = (arg6 & 2L);
               int recoveredValue108 = (recoveredValue107 > 2L ? 1 : recoveredValue107 == 2L ? 0 : -1);
               if (recoveredValue108 != 0) {
                  int recoveredValue109 = 1;
                  long recoveredValue110 = (arg6 & 8L);
                  int recoveredValue111 = (recoveredValue110 > 8L ? 1 : recoveredValue110 == 8L ? 0 : -1);
                  if (recoveredValue111 == 0) {
                     int recoveredValue112 = 2;
                     java.text.Collator recoveredValue113 = this.spr_u2505__u232C__uFEFF__u2014_();
                     java.text.Collator recoveredValue114 = recoveredValue113;
                     ((java.text.Collator)(recoveredValue114)).setStrength((int)(recoveredValue109));
                     ((java.text.Collator)(recoveredValue114)).setDecomposition((int)(recoveredValue112));
                     int recoveredValue115 = ((java.text.Collator)(recoveredValue114)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                     return (int)(recoveredValue115);
                  } else {
                     long recoveredValue116 = (arg6 & 4L);
                     int recoveredValue117 = (recoveredValue116 > 4L ? 1 : recoveredValue116 == 4L ? 0 : -1);
                     if (recoveredValue117 == 0) {
                        int recoveredValue118 = 2;
                        java.text.Collator recoveredValue119 = this.spr_u2505__u232C__uFEFF__u2014_();
                        java.text.Collator recoveredValue120 = recoveredValue119;
                        ((java.text.Collator)(recoveredValue120)).setStrength((int)(recoveredValue109));
                        ((java.text.Collator)(recoveredValue120)).setDecomposition((int)(recoveredValue118));
                        int recoveredValue121 = ((java.text.Collator)(recoveredValue120)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                        return (int)(recoveredValue121);
                     } else {
                        long recoveredValue122 = (arg6 & 16L);
                        int recoveredValue123 = (recoveredValue122 > 16L ? 1 : recoveredValue122 == 16L ? 0 : -1);
                        if (recoveredValue123 != 0) {
                           long recoveredValue124 = (arg6 & 2L);
                           int recoveredValue125 = (recoveredValue124 > 2L ? 1 : recoveredValue124 == 2L ? 0 : -1);
                           if (recoveredValue125 != 0) {
                              int recoveredValue126 = 0;
                              java.text.Collator recoveredValue127 = this.spr_u2505__u232C__uFEFF__u2014_();
                              java.text.Collator recoveredValue128 = recoveredValue127;
                              ((java.text.Collator)(recoveredValue128)).setStrength((int)(recoveredValue109));
                              ((java.text.Collator)(recoveredValue128)).setDecomposition((int)(recoveredValue126));
                              int recoveredValue129 = ((java.text.Collator)(recoveredValue128)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                              return (int)(recoveredValue129);
                           } else {
                              int recoveredValue130 = 1;
                              java.text.Collator recoveredValue131 = this.spr_u2505__u232C__uFEFF__u2014_();
                              java.text.Collator recoveredValue132 = recoveredValue131;
                              ((java.text.Collator)(recoveredValue132)).setStrength((int)(recoveredValue109));
                              ((java.text.Collator)(recoveredValue132)).setDecomposition((int)(recoveredValue130));
                              int recoveredValue133 = ((java.text.Collator)(recoveredValue132)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                              return (int)(recoveredValue133);
                           }
                        } else {
                           int recoveredValue134 = 2;
                           java.text.Collator recoveredValue135 = this.spr_u2505__u232C__uFEFF__u2014_();
                           java.text.Collator recoveredValue136 = recoveredValue135;
                           ((java.text.Collator)(recoveredValue136)).setStrength((int)(recoveredValue109));
                           ((java.text.Collator)(recoveredValue136)).setDecomposition((int)(recoveredValue134));
                           int recoveredValue137 = ((java.text.Collator)(recoveredValue136)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                           return (int)(recoveredValue137);
                        }
                     }
                  }
               } else {
                  int recoveredValue138 = 0;
                  long recoveredValue139 = (arg6 & 8L);
                  int recoveredValue140 = (recoveredValue139 > 8L ? 1 : recoveredValue139 == 8L ? 0 : -1);
                  if (recoveredValue140 == 0) {
                     int recoveredValue141 = 2;
                     java.text.Collator recoveredValue142 = this.spr_u2505__u232C__uFEFF__u2014_();
                     java.text.Collator recoveredValue143 = recoveredValue142;
                     ((java.text.Collator)(recoveredValue143)).setStrength((int)(recoveredValue138));
                     ((java.text.Collator)(recoveredValue143)).setDecomposition((int)(recoveredValue141));
                     int recoveredValue144 = ((java.text.Collator)(recoveredValue143)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                     return (int)(recoveredValue144);
                  } else {
                     long recoveredValue145 = (arg6 & 4L);
                     int recoveredValue146 = (recoveredValue145 > 4L ? 1 : recoveredValue145 == 4L ? 0 : -1);
                     if (recoveredValue146 == 0) {
                        int recoveredValue147 = 2;
                        java.text.Collator recoveredValue148 = this.spr_u2505__u232C__uFEFF__u2014_();
                        java.text.Collator recoveredValue149 = recoveredValue148;
                        ((java.text.Collator)(recoveredValue149)).setStrength((int)(recoveredValue138));
                        ((java.text.Collator)(recoveredValue149)).setDecomposition((int)(recoveredValue147));
                        int recoveredValue150 = ((java.text.Collator)(recoveredValue149)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                        return (int)(recoveredValue150);
                     } else {
                        long recoveredValue151 = (arg6 & 16L);
                        int recoveredValue152 = (recoveredValue151 > 16L ? 1 : recoveredValue151 == 16L ? 0 : -1);
                        if (recoveredValue152 != 0) {
                           long recoveredValue153 = (arg6 & 2L);
                           int recoveredValue154 = (recoveredValue153 > 2L ? 1 : recoveredValue153 == 2L ? 0 : -1);
                           if (recoveredValue154 != 0) {
                              int recoveredValue155 = 0;
                              java.text.Collator recoveredValue156 = this.spr_u2505__u232C__uFEFF__u2014_();
                              java.text.Collator recoveredValue157 = recoveredValue156;
                              ((java.text.Collator)(recoveredValue157)).setStrength((int)(recoveredValue138));
                              ((java.text.Collator)(recoveredValue157)).setDecomposition((int)(recoveredValue155));
                              int recoveredValue158 = ((java.text.Collator)(recoveredValue157)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                              return (int)(recoveredValue158);
                           } else {
                              int recoveredValue159 = 1;
                              java.text.Collator recoveredValue160 = this.spr_u2505__u232C__uFEFF__u2014_();
                              java.text.Collator recoveredValue161 = recoveredValue160;
                              ((java.text.Collator)(recoveredValue161)).setStrength((int)(recoveredValue138));
                              ((java.text.Collator)(recoveredValue161)).setDecomposition((int)(recoveredValue159));
                              int recoveredValue162 = ((java.text.Collator)(recoveredValue161)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                              return (int)(recoveredValue162);
                           }
                        } else {
                           int recoveredValue163 = 2;
                           java.text.Collator recoveredValue164 = this.spr_u2505__u232C__uFEFF__u2014_();
                           java.text.Collator recoveredValue165 = recoveredValue164;
                           ((java.text.Collator)(recoveredValue165)).setStrength((int)(recoveredValue138));
                           ((java.text.Collator)(recoveredValue165)).setDecomposition((int)(recoveredValue163));
                           int recoveredValue166 = ((java.text.Collator)(recoveredValue165)).compare((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue5));
                           return (int)(recoveredValue166);
                        }
                     }
                  }
               }
            }
         }
      }
   }


   public int spr_u2585__u232C__uFEFF__u2014_/* $VF was: spr▅⌬﻿— */(String s, String s1, int i, int j, long k) {
      if (s == null) {
         throw new sprkyja("source");
      }

      if (s1 == null) {
         throw new sprkyja("value");
      }

      if (i < 0) {
         throw new sprawja(sprpjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O<]:H\u0001R,Y0"));
      }

      if (j < 0 || i - j < -1) {
         throw new sprawja("count");
      }

      if ((k & 1342177311L) != k) {
         throw new sprquha(sprasp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0005\u001d\u001c\u0006\u001b\u001a"));
      }

      if (j == 0) {
         return -1;
      }

      int l;
      if ((l = s1.length()) == 0) {
         return i;
      }

      if (s.length() != s1.length()) {
         int i1;
         for (int k1 = i1 = i; k1 > i - j; k1 = --i1) {
            int j1 = s1.length();
            String s2 = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, i1, Math.min(j1, s.length() - i1));
            if (this.spr_u2554__u232C__uFEFF__u2014_/* $VF was: spr╔⌬﻿— */(s2, s1, k) == 0 && i1 <= i && i1 >= i - j && i1 + j1 - 1 <= i && l <= j) {
               return i1;
            }
         }

         return -1;
      } else {
         return this.spr_u2554__u232C__uFEFF__u2014_/* $VF was: spr╔⌬﻿— */(s, s1, k) == 0 ? 0 : -1;
      }
   }

   public int spr_u253E__u2326__uFEFF__u2014_/* $VF was: spr┾⌦﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, sprpjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f'Q8]:Y\u0001R.Sh\u0011h")).append(this.spr_u2031_).toString();
   }

   public int spr_u2524__u21C6__uFEFF__u2014_/* $VF was: spr┤⇆﻿— */(String s, char i, int j, int k) {
      return this.spr_u2556__u232B__uFEFF__u2014_/* $VF was: spr╖⌫﻿— */(s, (char)i, j, k, 0L);
   }

   public int spr_u2538__u21C6__uFEFF__u2014_/* $VF was: spr┸⇆﻿— */(String s, char i, int j) {
      return this.spr_u25A6__u232B__uFEFF__u2014_/* $VF was: spr▦⌫﻿— */(s, (char)i, j, s.length() - j, 0L);
   }

   public int spr_u2556__u232C__uFEFF__u2014_/* $VF was: spr╖⌬﻿— */(String s, int i, int j, String s1, int k, int l) {
      return this.spr_u2584__u232B__uFEFF__u2014_/* $VF was: spr▄⌫﻿— */(s, i, j, s1, k, l, 0L);
   }

   public static sprndja spr_u2590__u232B__uFEFF__u2014_/* $VF was: spr▐⌫﻿— */(int i) {
      return new sprvfja(i).spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */();
   }

   public int spr_u2533__u21C6__uFEFF__u2014_/* $VF was: spr┳⇆﻿— */(String s, char i) {
      return this.spr_u2556__u232B__uFEFF__u2014_/* $VF was: spr╖⌫﻿— */(s, (char)i, s.length() - 1, s.length(), 0L);
   }

   public CollationKey spr_u2520__u232B__uFEFF__u2014_/* $VF was: spr┠⌫﻿— */(String s, long i) {
      byte b1;
      long j;
      if ((i & 1L) == 1L) {
         if ((i & 2L) == 2L) {
            b1 = 0;
            j = i;
         } else {
            b1 = 1;
            j = i;
         }
      } else {
         b1 = 2;
         j = i;
      }

      byte b0;
      sprndja sprndja;
      if ((j & 8L) == 8L || (i & 4L) == 4L || (i & 16L) == 16L) {
         b0 = 2;
         sprndja = this;
      } else if ((i & 2L) == 2L) {
         b0 = 1;
         sprndja = this;
      } else {
         b0 = 0;
         sprndja = this;
      }

      Collator collator = sprndja.spr_u2505__u232C__uFEFF__u2014_/* $VF was: spr┅⌬﻿— */();
      collator.setStrength(b1);
      collator.setDecomposition(b0);
      return collator.getCollationKey(s);
   }

   public int spr_u3004__u252B_/* $VF was: spr〄┫ */(String s, String s1) {
      return this.spr_u2554__u232C__uFEFF__u2014_/* $VF was: spr╔⌬﻿— */(s, s1, 0L);
   }

   public int spr_u2582__u232C__uFEFF__u2014_/* $VF was: spr▂⌬﻿— */(String s, char i, long j) {
      return this.spr_u2556__u232B__uFEFF__u2014_/* $VF was: spr╖⌫﻿— */(s, (char)i, s.length() - 1, s.length(), j);
   }

   public int spr_u2547__u232C__uFEFF__u2014_/* $VF was: spr╇⌬﻿— */(String s, String s1, int i, long j) {
      return this.spr_u2585__u232C__uFEFF__u2014_/* $VF was: spr▅⌬﻿— */(s, s1, i, i + 1, j);
   }

   public int spr_u251F__u21C6__uFEFF__u2014_/* $VF was: spr┟⇆﻿— */(String s, String s1) {
      return this.spr_u2585__u232C__uFEFF__u2014_/* $VF was: spr▅⌬﻿— */(s, s1, s.length() - 1, s.length(), 0L);
   }

   public int spr_u2554__u232C__uFEFF__u2014_/* $VF was: spr╔⌬﻿— */(String s, String s1, long i) {
      if ((i & 1879048223L) != i) {
         throw new sprquha(sprasp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0005\u001d\u001c\u0006\u001b\u001a"));
      } else if (s == null) {
         return s1 == null ? 0 : -1;
      } else if (s1 == null) {
         return 1;
      } else {
         return s.length() == 0 && s1.length() == 0 ? 0 : this.spr_u2587__u232B__uFEFF__u2014_/* $VF was: spr▇⌫﻿— */(s, 0, s.length(), s1, 0, s1.length(), i);
      }
   }

   public int spr_u2533__u222B__uFEFF__u2014_/* $VF was: spr┳∫﻿— */(String s, char i, int j) {
      return this.spr_u2556__u232B__uFEFF__u2014_/* $VF was: spr╖⌫﻿— */(s, (char)i, j, j + 1, 0L);
   }

   public int spr_u2514__u232B__uFEFF__u2014_/* $VF was: spr└⌫﻿— */(String s, int i, String s1, int j, long k) {
      if ((k & 1879048223L) != k) {
         throw new sprquha(sprpjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("'L<U'R;"));
      }

      if (s == null) {
         return s1 == null ? 0 : -1;
      }

      if (s1 == null) {
         return 1;
      }

      if (s.length() != 0 && i != s.length() || s1.length() != 0 && j != s1.length()) {
         if (i < 0 || j < 0) {
            throw new sprquha(
               sprasp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "%\b\u0007\b\u0018\f\u0001\f\u0007I\u001b\b\u0018\fOI:\u000f\u0013\u001a\u0010\u001d\u0006I\u0018\u001c\u0006\u001dU\u0007\u001a\u001dU\u000b\u0010I\u0019\f\u0006\u001aU\u001d\u001d\b\u001bI\u000f\f\u0007\u0006"
               )
            );
         } else if (i > s.length()) {
            throw new sprquha(
               sprpjo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0018]:]%Y<Y:\u001c&]%Yr\u001c\u0007Z.O-Hy\u001c!Oh[:Y)H-NhH ]&\u001c'NhY9I)PhH'\u001c<T-\u001c$Y&[<ThS.\u001c;H:U&[y"
               )
            );
         } else if (j > s1.length()) {
            throw new sprquha(
               sprasp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "9\u0014\u001b\u0014\u0004\u0010\u001d\u0010\u001bU\u0007\u0014\u0004\u0010SU&\u0013\u000f\u0006\f\u0001[U\u0000\u0006I\u0012\u001b\u0010\b\u0001\f\u0007I\u0001\u0001\u0014\u0007U\u0006\u0007I\u0010\u0018\u0000\b\u0019I\u0001\u0006U\u001d\u001d\fU\u0005\u0010\u0007\u0012\u001d\u001dI\u001a\u000fU\u001a\u0001\u001b\u001c\u0007\u0012["
               )
            );
         } else {
            return this.spr_u2587__u232B__uFEFF__u2014_/* $VF was: spr▇⌫﻿— */(s, i, s.length() - i, s1, j, s1.length() - j, k);
         }
      } else {
         return 0;
      }
   }

   public int spr_u222D__u232C__uFEFF__u2014_/* $VF was: spr∭⌬﻿— */(String s, String s1, int i, long j) {
      return this.spr_u322F__u20E0__u232B__uFEFF__u2014_/* $VF was: spr㈯⃠⌫﻿— */(s, s1, i, s.length() - i, j);
   }

   public int spr_u2578__u232B__uFEFF__u2014_/* $VF was: spr╸⌫﻿— */(String s, char i, long j) {
      return this.spr_u25A6__u232B__uFEFF__u2014_/* $VF was: spr▦⌫﻿— */(s, (char)i, 0, s.length(), j);
   }

   public boolean spr_u252D__u232C__uFEFF__u2014_/* $VF was: spr┭⌬﻿— */(String s, String s1, long i) {
      if (s == null) {
         throw new sprkyja("source");
      } else if (s1 == null) {
         throw new sprkyja(sprpjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O=Z.U0"));
      } else if ((i & 1342177311L) != i) {
         throw new sprquha(sprasp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0005\u001d\u001c\u0006\u001b\u001a"));
      } else {
         return s.length() < s1.length() ? false : this.spr_u2584__u232B__uFEFF__u2014_/* $VF was: spr▄⌫﻿— */(s, s.length() - s1.length(), s1.length(), s1, 0, s1.length(), i) == 0;
      }
   }

   public static sprndja spr_u203C__u232C__uFEFF__u2014_/* $VF was: spr‼⌬﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("name");
      } else {
         return new sprvfja(s).spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */();
      }
   }

   public int spr_u2538__u222B__uFEFF__u2014_/* $VF was: spr┸∫﻿— */(String s, String s1, int i, int j) {
      return this.spr_u2585__u232C__uFEFF__u2014_/* $VF was: spr▅⌬﻿— */(s, s1, i, j, 0L);
   }

   public boolean spr_u2581__u232B__uFEFF__u2014_/* $VF was: spr▁⌫﻿— */(String s, String s1) {
      return this.spr_u2046__u232C__uFEFF__u2014_/* $VF was: spr⁆⌬﻿— */(s, s1, 0L);
   }

   public int spr_u2556__u232B__uFEFF__u2014_/* $VF was: spr╖⌫﻿— */(String s, char i, int j, int k, long l) {
      if (s == null) {
         throw new sprkyja("source");
      }

      if (j < 0) {
         throw new sprawja(sprpjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O<]:H\u0001R,Y0"));
      }

      if (k >= 0 && j - k >= -1) {
         if ((l & 1342177311L) != l) {
            throw new sprquha(sprasp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0005\u001d\u001c\u0006\u001b\u001a"));
         }

         if (k == 0) {
            return -1;
         }

         if ((l & 1073741824L) != 0L) {
            int j1;
            for (int k1 = j1 = j; k1 > j - k; k1 = --j1) {
               if (s.charAt(j1) == i) {
                  return j1;
               }
            }

            return -1;
         } else {
            int i1;
            for (int l1 = i1 = j; l1 > j - k; l1 = --i1) {
               if (this.spr_u2554__u232C__uFEFF__u2014_/* $VF was: spr╔⌬﻿— */(Character.toString(s.charAt(i1)), Character.toString((char)i), l) == 0) {
                  return i1;
               }
            }

            return -1;
         }
      } else {
         throw new sprawja("count");
      }
   }

   public int spr_u2579__u21C6__uFEFF__u2014_/* $VF was: spr╹⇆﻿— */(String s, String s1, int i, int j) {
      return this.spr_u322F__u20E0__u232B__uFEFF__u2014_/* $VF was: spr㈯⃠⌫﻿— */(s, s1, i, j, 0L);
   }

   public int spr_u252B__u21C6__uFEFF__u2014_/* $VF was: spr┫⇆﻿— */(String s, char i, int j, int k) {
      return this.spr_u25A6__u232B__uFEFF__u2014_/* $VF was: spr▦⌫﻿— */(s, (char)i, j, k, 0L);
   }

   public int spr_u2534__u232B__uFEFF__u2014_/* $VF was: spr┴⌫﻿— */(String s, char i, int j, long k) {
      return this.spr_u2556__u232B__uFEFF__u2014_/* $VF was: spr╖⌫﻿— */(s, (char)i, j, j + 1, k);
   }

   @Override
   public int hashCode() {
      return this.spr_u253E__u2326__uFEFF__u2014_/* $VF was: spr┾⌦﻿— */();
   }

   public sprndja(sprvfja sprvfja) {
      this.spr_u2020_ = sprvfja;
      this.spr_u2031_ = sprvfja.spr_u253E__u2326__uFEFF__u2014_/* $VF was: spr┾⌦﻿— */();
   }

   public boolean spr_u2018__u232C__uFEFF__u2014_/* $VF was: spr‘⌬﻿— */(String s, String s1) {
      return this.spr_u252D__u232C__uFEFF__u2014_/* $VF was: spr┭⌬﻿— */(s, s1, 0L);
   }

   @Override
   public boolean equals(Object object) {
      sprndja sprndja = object instanceof sprndja ? (sprndja)object : null;
      return sprndja == null ? false : sprndja.spr_u2031_ == this.spr_u2031_;
   }

   public int spr_u258B__u232C__uFEFF__u2014_/* $VF was: spr▋⌬﻿— */(String s, String s1, long i) {
      return this.spr_u2585__u232C__uFEFF__u2014_/* $VF was: spr▅⌬﻿— */(s, s1, s.length() - 1, s.length(), i);
   }

   public int spr_u25A6__u232B__uFEFF__u2014_/* $VF was: spr▦⌫﻿— */(String s, char i, int j, int k, long l) {
      if (s == null) {
         throw new sprkyja("source");
      }

      if (j < 0) {
         throw new sprawja(sprpjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O<]:H\u0001R,Y0"));
      }

      if (k >= 0 && s.length() - j >= k) {
         if ((l & 1342177311L) != l) {
            throw new sprquha(sprasp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0005\u001d\u001c\u0006\u001b\u001a"));
         }

         if (k == 0) {
            return -1;
         }

         if ((l & 1073741824L) != 0L) {
            int j1;
            for (int k1 = j1 = j; k1 < j + k; k1 = ++j1) {
               if (s.charAt(j1) == i) {
                  return j1;
               }
            }

            return -1;
         } else {
            int i1;
            for (int l1 = i1 = j; l1 < j + k; l1 = ++i1) {
               if (this.spr_u2554__u232C__uFEFF__u2014_/* $VF was: spr╔⌬﻿— */(Character.toString(s.charAt(i1)), Character.toString((char)i), l) == 0) {
                  return i1;
               }
            }

            return -1;
         }
      } else {
         throw new sprawja("count");
      }
   }

   public int spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(String s, char i) {
      return this.spr_u25A6__u232B__uFEFF__u2014_/* $VF was: spr▦⌫﻿— */(s, (char)i, 0, s.length(), 0L);
   }

   public int spr_u2581__u222B__uFEFF__u2014_/* $VF was: spr▁∫﻿— */(String s, String s1, int i) {
      return this.spr_u322F__u20E0__u232B__uFEFF__u2014_/* $VF was: spr㈯⃠⌫﻿— */(s, s1, i, s.length() - i, 0L);
   }

   public boolean spr_u2046__u232C__uFEFF__u2014_/* $VF was: spr⁆⌬﻿— */(String s, String s1, long i) {
      if (s == null) {
         throw new sprkyja("source");
      } else if (s1 == null) {
         throw new sprkyja(sprpjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("L:Y.U0"));
      } else if ((i & 1342177311L) != i) {
         throw new sprquha(sprasp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0005\u001d\u001c\u0006\u001b\u001a"));
      } else {
         return s.length() < s1.length() ? false : this.spr_u2584__u232B__uFEFF__u2014_/* $VF was: spr▄⌫﻿— */(s, 0, s1.length(), s1, 0, s1.length(), i) == 0;
      }
   }

   public int spr_u00B6__u222B__uFEFF__u2014_/* $VF was: spr¶∫﻿— */(String s, String s1, int i) {
      return this.spr_u2585__u232C__uFEFF__u2014_/* $VF was: spr▅⌬﻿— */(s, s1, i, i + 1, 0L);
   }

      public int spr_u2584__u232B__uFEFF__u2014_(java.lang.String arg0, int arg1, int arg2, java.lang.String arg3, int arg4, int arg5, long arg6) {
      long recoveredValue0 = (arg6 & 1879048223L);
      int recoveredValue1 = (recoveredValue0 > arg6 ? 1 : recoveredValue0 == arg6 ? 0 : -1);
      if (!(recoveredValue1 == 0)) {
         com.spire.presentation.packages.sprquha recoveredValue5 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprpjo.spr_u2156__u201C_((java.lang.String)(("'L<U'R;"))))));
         throw recoveredValue5;
      }
      if (!(arg0 != null)) {
         if (!(arg3 != null)) {
            return (int)(0);
         }
         return (int)(-1);
      }
      if (!(arg3 != null)) {
         return (int)(1);
      }
      int recoveredValue6 = ((java.lang.String)(arg0)).length();
      if (recoveredValue6 == 0) {
         int recoveredValue7 = ((java.lang.String)(arg3)).length();
         if (recoveredValue7 == 0) {
            return (int)(0);
         } else {
            int recoveredValue8 = ((java.lang.String)(arg3)).length();
            if (arg4 == recoveredValue8) {
               return (int)(0);
            } else {
               if (!(arg5 != 0)) {
                  return (int)(0);
               }
               if (arg1 < 0) {
                  com.spire.presentation.packages.sprquha recoveredValue12 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("%\b\u0007\b\u0018\f\u0001\f\u0007I\u001b\b\u0018\fOI:\u000f\u0013\u001a\u0010\u001d\u0006I\u0014\u0007\u0011I\u0019\f\u001b\u000e\u0001\u0001\u0006I\u0018\u001c\u0006\u001dU\u0007\u001a\u001dU\u000b\u0010I\u0019\f\u0006\u001aU\u001d\u001d\b\u001bI\u000f\f\u0007\u0006"))))));
                  throw recoveredValue12;
               } else {
                  if (arg2 < 0) {
                     com.spire.presentation.packages.sprquha recoveredValue16 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("%\b\u0007\b\u0018\f\u0001\f\u0007I\u001b\b\u0018\fOI:\u000f\u0013\u001a\u0010\u001d\u0006I\u0014\u0007\u0011I\u0019\f\u001b\u000e\u0001\u0001\u0006I\u0018\u001c\u0006\u001dU\u0007\u001a\u001dU\u000b\u0010I\u0019\f\u0006\u001aU\u001d\u001d\b\u001bI\u000f\f\u0007\u0006"))))));
                     throw recoveredValue16;
                  } else {
                     if (arg4 < 0) {
                        com.spire.presentation.packages.sprquha recoveredValue20 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("%\b\u0007\b\u0018\f\u0001\f\u0007I\u001b\b\u0018\fOI:\u000f\u0013\u001a\u0010\u001d\u0006I\u0014\u0007\u0011I\u0019\f\u001b\u000e\u0001\u0001\u0006I\u0018\u001c\u0006\u001dU\u0007\u001a\u001dU\u000b\u0010I\u0019\f\u0006\u001aU\u001d\u001d\b\u001bI\u000f\f\u0007\u0006"))))));
                        throw recoveredValue20;
                     } else {
                        if (!(arg5 >= 0)) {
                           com.spire.presentation.packages.sprquha recoveredValue24 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("%\b\u0007\b\u0018\f\u0001\f\u0007I\u001b\b\u0018\fOI:\u000f\u0013\u001a\u0010\u001d\u0006I\u0014\u0007\u0011I\u0019\f\u001b\u000e\u0001\u0001\u0006I\u0018\u001c\u0006\u001dU\u0007\u001a\u001dU\u000b\u0010I\u0019\f\u0006\u001aU\u001d\u001d\b\u001bI\u000f\f\u0007\u0006"))))));
                           throw recoveredValue24;
                        }
                        int recoveredValue25 = ((java.lang.String)(arg0)).length();
                        if (!(arg1 <= recoveredValue25)) {
                           com.spire.presentation.packages.sprquha recoveredValue29 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprpjo.spr_u2156__u201C_((java.lang.String)(("\u0018]:]%Y<Y:\u001c&]%Yr\u001c\u0007Z.O-Hy\u001c!Oh[:Y)H-NhH ]&\u001c'NhY9I)PhH'\u001c<T-\u001c$Y&[<ThS.\u001c;H:U&[y"))))));
                           throw recoveredValue29;
                        }
                        int recoveredValue30 = ((java.lang.String)(arg3)).length();
                        if (!(arg4 <= recoveredValue30)) {
                           com.spire.presentation.packages.sprquha recoveredValue34 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("9\u0014\u001b\u0014\u0004\u0010\u001d\u0010\u001bU\u0007\u0014\u0004\u0010SU&\u0013\u000f\u0006\f\u0001[U\u0000\u0006I\u0012\u001b\u0010\b\u0001\f\u0007I\u0001\u0001\u0014\u0007U\u0006\u0007I\u0010\u0018\u0000\b\u0019I\u0001\u0006U\u001d\u001d\fU\u0005\u0010\u0007\u0012\u001d\u001dI\u001a\u000fU\u001a\u0001\u001b\u001c\u0007\u0012["))))));
                           throw recoveredValue34;
                        }
                        int recoveredValue35 = ((java.lang.String)(arg0)).length();
                        int recoveredValue36 = (recoveredValue35 - arg1);
                        if (!(arg2 <= recoveredValue36)) {
                           com.spire.presentation.packages.sprquha recoveredValue40 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprpjo.spr_u2156__u201C_((java.lang.String)(("\u0018]:]%Y<Y:\u001c&]%Yr\u001c\u0004Y&[<Ty\u001c!Oh[:Y)H-NhH ]&\u001c<T-\u001c&I%^-NhS.\u001c+T)N)_<Y:OhZ:S%\u001c'Z.O-Hy\u001c<ShH YhY&XhS.\u001c;H:U&[y"))))));
                           throw recoveredValue40;
                        }
                        int recoveredValue41 = ((java.lang.String)(arg3)).length();
                        int recoveredValue42 = (recoveredValue41 - arg4);
                        if (!(arg5 <= recoveredValue42)) {
                           com.spire.presentation.packages.sprquha recoveredValue46 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("9\u0014\u001b\u0014\u0004\u0010\u001d\u0010\u001bU\u0007\u0014\u0004\u0010SU%\u0010\u0007\u0012\u001d\u001d[U\u0000\u0006I\u0012\u001b\u0010\b\u0001\f\u0007I\u0001\u0001\u0014\u0007U\u001d\u001d\fU\u0007\u0000\u0004\u0017\f\u0007I\u001a\u000fU\n\u001d\b\u0007\b\u0016\u001d\u0010\u001b\u0006I\u0013\u001b\u001a\u0004U\u0006\u0013\u000f\u0006\f\u0001[U\u001d\u001aI\u0001\u0001\u0010I\u0010\u0007\u0011I\u001a\u000fU\u001a\u0001\u001b\u001c\u0007\u0012["))))));
                           throw recoveredValue46;
                        }
                        int recoveredValue47 = this.spr_u2587__u232B__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(arg3), (int)(arg4), (int)(arg5), (long)(arg6));
                        return (int)(recoveredValue47);
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue48 = ((java.lang.String)(arg0)).length();
         if (arg1 == recoveredValue48) {
            int recoveredValue49 = ((java.lang.String)(arg3)).length();
            if (recoveredValue49 == 0) {
               return (int)(0);
            } else {
               int recoveredValue50 = ((java.lang.String)(arg3)).length();
               if (arg4 == recoveredValue50) {
                  return (int)(0);
               } else {
                  if (!(arg5 != 0)) {
                     return (int)(0);
                  }
                  if (arg1 < 0) {
                     com.spire.presentation.packages.sprquha recoveredValue54 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("%\b\u0007\b\u0018\f\u0001\f\u0007I\u001b\b\u0018\fOI:\u000f\u0013\u001a\u0010\u001d\u0006I\u0014\u0007\u0011I\u0019\f\u001b\u000e\u0001\u0001\u0006I\u0018\u001c\u0006\u001dU\u0007\u001a\u001dU\u000b\u0010I\u0019\f\u0006\u001aU\u001d\u001d\b\u001bI\u000f\f\u0007\u0006"))))));
                     throw recoveredValue54;
                  } else {
                     if (arg2 < 0) {
                        com.spire.presentation.packages.sprquha recoveredValue58 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("%\b\u0007\b\u0018\f\u0001\f\u0007I\u001b\b\u0018\fOI:\u000f\u0013\u001a\u0010\u001d\u0006I\u0014\u0007\u0011I\u0019\f\u001b\u000e\u0001\u0001\u0006I\u0018\u001c\u0006\u001dU\u0007\u001a\u001dU\u000b\u0010I\u0019\f\u0006\u001aU\u001d\u001d\b\u001bI\u000f\f\u0007\u0006"))))));
                        throw recoveredValue58;
                     } else {
                        if (arg4 < 0) {
                           com.spire.presentation.packages.sprquha recoveredValue62 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("%\b\u0007\b\u0018\f\u0001\f\u0007I\u001b\b\u0018\fOI:\u000f\u0013\u001a\u0010\u001d\u0006I\u0014\u0007\u0011I\u0019\f\u001b\u000e\u0001\u0001\u0006I\u0018\u001c\u0006\u001dU\u0007\u001a\u001dU\u000b\u0010I\u0019\f\u0006\u001aU\u001d\u001d\b\u001bI\u000f\f\u0007\u0006"))))));
                           throw recoveredValue62;
                        } else {
                           if (!(arg5 >= 0)) {
                              com.spire.presentation.packages.sprquha recoveredValue66 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("%\b\u0007\b\u0018\f\u0001\f\u0007I\u001b\b\u0018\fOI:\u000f\u0013\u001a\u0010\u001d\u0006I\u0014\u0007\u0011I\u0019\f\u001b\u000e\u0001\u0001\u0006I\u0018\u001c\u0006\u001dU\u0007\u001a\u001dU\u000b\u0010I\u0019\f\u0006\u001aU\u001d\u001d\b\u001bI\u000f\f\u0007\u0006"))))));
                              throw recoveredValue66;
                           }
                           int recoveredValue67 = ((java.lang.String)(arg0)).length();
                           if (!(arg1 <= recoveredValue67)) {
                              com.spire.presentation.packages.sprquha recoveredValue71 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprpjo.spr_u2156__u201C_((java.lang.String)(("\u0018]:]%Y<Y:\u001c&]%Yr\u001c\u0007Z.O-Hy\u001c!Oh[:Y)H-NhH ]&\u001c'NhY9I)PhH'\u001c<T-\u001c$Y&[<ThS.\u001c;H:U&[y"))))));
                              throw recoveredValue71;
                           }
                           int recoveredValue72 = ((java.lang.String)(arg3)).length();
                           if (!(arg4 <= recoveredValue72)) {
                              com.spire.presentation.packages.sprquha recoveredValue76 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("9\u0014\u001b\u0014\u0004\u0010\u001d\u0010\u001bU\u0007\u0014\u0004\u0010SU&\u0013\u000f\u0006\f\u0001[U\u0000\u0006I\u0012\u001b\u0010\b\u0001\f\u0007I\u0001\u0001\u0014\u0007U\u0006\u0007I\u0010\u0018\u0000\b\u0019I\u0001\u0006U\u001d\u001d\fU\u0005\u0010\u0007\u0012\u001d\u001dI\u001a\u000fU\u001a\u0001\u001b\u001c\u0007\u0012["))))));
                              throw recoveredValue76;
                           }
                           int recoveredValue77 = ((java.lang.String)(arg0)).length();
                           int recoveredValue78 = (recoveredValue77 - arg1);
                           if (!(arg2 <= recoveredValue78)) {
                              com.spire.presentation.packages.sprquha recoveredValue82 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprpjo.spr_u2156__u201C_((java.lang.String)(("\u0018]:]%Y<Y:\u001c&]%Yr\u001c\u0004Y&[<Ty\u001c!Oh[:Y)H-NhH ]&\u001c<T-\u001c&I%^-NhS.\u001c+T)N)_<Y:OhZ:S%\u001c'Z.O-Hy\u001c<ShH YhY&XhS.\u001c;H:U&[y"))))));
                              throw recoveredValue82;
                           }
                           int recoveredValue83 = ((java.lang.String)(arg3)).length();
                           int recoveredValue84 = (recoveredValue83 - arg4);
                           if (!(arg5 <= recoveredValue84)) {
                              com.spire.presentation.packages.sprquha recoveredValue88 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("9\u0014\u001b\u0014\u0004\u0010\u001d\u0010\u001bU\u0007\u0014\u0004\u0010SU%\u0010\u0007\u0012\u001d\u001d[U\u0000\u0006I\u0012\u001b\u0010\b\u0001\f\u0007I\u0001\u0001\u0014\u0007U\u001d\u001d\fU\u0007\u0000\u0004\u0017\f\u0007I\u001a\u000fU\n\u001d\b\u0007\b\u0016\u001d\u0010\u001b\u0006I\u0013\u001b\u001a\u0004U\u0006\u0013\u000f\u0006\f\u0001[U\u001d\u001aI\u0001\u0001\u0010I\u0010\u0007\u0011I\u001a\u000fU\u001a\u0001\u001b\u001c\u0007\u0012["))))));
                              throw recoveredValue88;
                           }
                           int recoveredValue89 = this.spr_u2587__u232B__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(arg3), (int)(arg4), (int)(arg5), (long)(arg6));
                           return (int)(recoveredValue89);
                        }
                     }
                  }
               }
            }
         } else {
            if (arg2 != 0) {
               if (arg1 < 0) {
                  com.spire.presentation.packages.sprquha recoveredValue93 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("%\b\u0007\b\u0018\f\u0001\f\u0007I\u001b\b\u0018\fOI:\u000f\u0013\u001a\u0010\u001d\u0006I\u0014\u0007\u0011I\u0019\f\u001b\u000e\u0001\u0001\u0006I\u0018\u001c\u0006\u001dU\u0007\u001a\u001dU\u000b\u0010I\u0019\f\u0006\u001aU\u001d\u001d\b\u001bI\u000f\f\u0007\u0006"))))));
                  throw recoveredValue93;
               } else {
                  if (arg2 < 0) {
                     com.spire.presentation.packages.sprquha recoveredValue97 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("%\b\u0007\b\u0018\f\u0001\f\u0007I\u001b\b\u0018\fOI:\u000f\u0013\u001a\u0010\u001d\u0006I\u0014\u0007\u0011I\u0019\f\u001b\u000e\u0001\u0001\u0006I\u0018\u001c\u0006\u001dU\u0007\u001a\u001dU\u000b\u0010I\u0019\f\u0006\u001aU\u001d\u001d\b\u001bI\u000f\f\u0007\u0006"))))));
                     throw recoveredValue97;
                  } else {
                     if (arg4 < 0) {
                        com.spire.presentation.packages.sprquha recoveredValue101 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("%\b\u0007\b\u0018\f\u0001\f\u0007I\u001b\b\u0018\fOI:\u000f\u0013\u001a\u0010\u001d\u0006I\u0014\u0007\u0011I\u0019\f\u001b\u000e\u0001\u0001\u0006I\u0018\u001c\u0006\u001dU\u0007\u001a\u001dU\u000b\u0010I\u0019\f\u0006\u001aU\u001d\u001d\b\u001bI\u000f\f\u0007\u0006"))))));
                        throw recoveredValue101;
                     } else {
                        if (!(arg5 >= 0)) {
                           com.spire.presentation.packages.sprquha recoveredValue105 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("%\b\u0007\b\u0018\f\u0001\f\u0007I\u001b\b\u0018\fOI:\u000f\u0013\u001a\u0010\u001d\u0006I\u0014\u0007\u0011I\u0019\f\u001b\u000e\u0001\u0001\u0006I\u0018\u001c\u0006\u001dU\u0007\u001a\u001dU\u000b\u0010I\u0019\f\u0006\u001aU\u001d\u001d\b\u001bI\u000f\f\u0007\u0006"))))));
                           throw recoveredValue105;
                        }
                        int recoveredValue106 = ((java.lang.String)(arg0)).length();
                        if (!(arg1 <= recoveredValue106)) {
                           com.spire.presentation.packages.sprquha recoveredValue110 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprpjo.spr_u2156__u201C_((java.lang.String)(("\u0018]:]%Y<Y:\u001c&]%Yr\u001c\u0007Z.O-Hy\u001c!Oh[:Y)H-NhH ]&\u001c'NhY9I)PhH'\u001c<T-\u001c$Y&[<ThS.\u001c;H:U&[y"))))));
                           throw recoveredValue110;
                        }
                        int recoveredValue111 = ((java.lang.String)(arg3)).length();
                        if (!(arg4 <= recoveredValue111)) {
                           com.spire.presentation.packages.sprquha recoveredValue115 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("9\u0014\u001b\u0014\u0004\u0010\u001d\u0010\u001bU\u0007\u0014\u0004\u0010SU&\u0013\u000f\u0006\f\u0001[U\u0000\u0006I\u0012\u001b\u0010\b\u0001\f\u0007I\u0001\u0001\u0014\u0007U\u0006\u0007I\u0010\u0018\u0000\b\u0019I\u0001\u0006U\u001d\u001d\fU\u0005\u0010\u0007\u0012\u001d\u001dI\u001a\u000fU\u001a\u0001\u001b\u001c\u0007\u0012["))))));
                           throw recoveredValue115;
                        }
                        int recoveredValue116 = ((java.lang.String)(arg0)).length();
                        int recoveredValue117 = (recoveredValue116 - arg1);
                        if (!(arg2 <= recoveredValue117)) {
                           com.spire.presentation.packages.sprquha recoveredValue121 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprpjo.spr_u2156__u201C_((java.lang.String)(("\u0018]:]%Y<Y:\u001c&]%Yr\u001c\u0004Y&[<Ty\u001c!Oh[:Y)H-NhH ]&\u001c<T-\u001c&I%^-NhS.\u001c+T)N)_<Y:OhZ:S%\u001c'Z.O-Hy\u001c<ShH YhY&XhS.\u001c;H:U&[y"))))));
                           throw recoveredValue121;
                        }
                        int recoveredValue122 = ((java.lang.String)(arg3)).length();
                        int recoveredValue123 = (recoveredValue122 - arg4);
                        if (!(arg5 <= recoveredValue123)) {
                           com.spire.presentation.packages.sprquha recoveredValue127 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("9\u0014\u001b\u0014\u0004\u0010\u001d\u0010\u001bU\u0007\u0014\u0004\u0010SU%\u0010\u0007\u0012\u001d\u001d[U\u0000\u0006I\u0012\u001b\u0010\b\u0001\f\u0007I\u0001\u0001\u0014\u0007U\u001d\u001d\fU\u0007\u0000\u0004\u0017\f\u0007I\u001a\u000fU\n\u001d\b\u0007\b\u0016\u001d\u0010\u001b\u0006I\u0013\u001b\u001a\u0004U\u0006\u0013\u000f\u0006\f\u0001[U\u001d\u001aI\u0001\u0001\u0010I\u0010\u0007\u0011I\u001a\u000fU\u001a\u0001\u001b\u001c\u0007\u0012["))))));
                           throw recoveredValue127;
                        }
                        int recoveredValue128 = this.spr_u2587__u232B__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(arg3), (int)(arg4), (int)(arg5), (long)(arg6));
                        return (int)(recoveredValue128);
                     }
                  }
               }
            } else {
               int recoveredValue129 = ((java.lang.String)(arg3)).length();
               if (recoveredValue129 == 0) {
                  return (int)(0);
               } else {
                  int recoveredValue130 = ((java.lang.String)(arg3)).length();
                  if (arg4 == recoveredValue130) {
                     return (int)(0);
                  } else {
                     if (!(arg5 != 0)) {
                        return (int)(0);
                     }
                     if (arg1 < 0) {
                        com.spire.presentation.packages.sprquha recoveredValue134 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("%\b\u0007\b\u0018\f\u0001\f\u0007I\u001b\b\u0018\fOI:\u000f\u0013\u001a\u0010\u001d\u0006I\u0014\u0007\u0011I\u0019\f\u001b\u000e\u0001\u0001\u0006I\u0018\u001c\u0006\u001dU\u0007\u001a\u001dU\u000b\u0010I\u0019\f\u0006\u001aU\u001d\u001d\b\u001bI\u000f\f\u0007\u0006"))))));
                        throw recoveredValue134;
                     } else {
                        if (arg2 < 0) {
                           com.spire.presentation.packages.sprquha recoveredValue138 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("%\b\u0007\b\u0018\f\u0001\f\u0007I\u001b\b\u0018\fOI:\u000f\u0013\u001a\u0010\u001d\u0006I\u0014\u0007\u0011I\u0019\f\u001b\u000e\u0001\u0001\u0006I\u0018\u001c\u0006\u001dU\u0007\u001a\u001dU\u000b\u0010I\u0019\f\u0006\u001aU\u001d\u001d\b\u001bI\u000f\f\u0007\u0006"))))));
                           throw recoveredValue138;
                        } else {
                           if (arg4 < 0) {
                              com.spire.presentation.packages.sprquha recoveredValue142 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("%\b\u0007\b\u0018\f\u0001\f\u0007I\u001b\b\u0018\fOI:\u000f\u0013\u001a\u0010\u001d\u0006I\u0014\u0007\u0011I\u0019\f\u001b\u000e\u0001\u0001\u0006I\u0018\u001c\u0006\u001dU\u0007\u001a\u001dU\u000b\u0010I\u0019\f\u0006\u001aU\u001d\u001d\b\u001bI\u000f\f\u0007\u0006"))))));
                              throw recoveredValue142;
                           } else {
                              if (!(arg5 >= 0)) {
                                 com.spire.presentation.packages.sprquha recoveredValue146 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("%\b\u0007\b\u0018\f\u0001\f\u0007I\u001b\b\u0018\fOI:\u000f\u0013\u001a\u0010\u001d\u0006I\u0014\u0007\u0011I\u0019\f\u001b\u000e\u0001\u0001\u0006I\u0018\u001c\u0006\u001dU\u0007\u001a\u001dU\u000b\u0010I\u0019\f\u0006\u001aU\u001d\u001d\b\u001bI\u000f\f\u0007\u0006"))))));
                                 throw recoveredValue146;
                              }
                              int recoveredValue147 = ((java.lang.String)(arg0)).length();
                              if (!(arg1 <= recoveredValue147)) {
                                 com.spire.presentation.packages.sprquha recoveredValue151 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprpjo.spr_u2156__u201C_((java.lang.String)(("\u0018]:]%Y<Y:\u001c&]%Yr\u001c\u0007Z.O-Hy\u001c!Oh[:Y)H-NhH ]&\u001c'NhY9I)PhH'\u001c<T-\u001c$Y&[<ThS.\u001c;H:U&[y"))))));
                                 throw recoveredValue151;
                              }
                              int recoveredValue152 = ((java.lang.String)(arg3)).length();
                              if (!(arg4 <= recoveredValue152)) {
                                 com.spire.presentation.packages.sprquha recoveredValue156 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("9\u0014\u001b\u0014\u0004\u0010\u001d\u0010\u001bU\u0007\u0014\u0004\u0010SU&\u0013\u000f\u0006\f\u0001[U\u0000\u0006I\u0012\u001b\u0010\b\u0001\f\u0007I\u0001\u0001\u0014\u0007U\u0006\u0007I\u0010\u0018\u0000\b\u0019I\u0001\u0006U\u001d\u001d\fU\u0005\u0010\u0007\u0012\u001d\u001dI\u001a\u000fU\u001a\u0001\u001b\u001c\u0007\u0012["))))));
                                 throw recoveredValue156;
                              }
                              int recoveredValue157 = ((java.lang.String)(arg0)).length();
                              int recoveredValue158 = (recoveredValue157 - arg1);
                              if (!(arg2 <= recoveredValue158)) {
                                 com.spire.presentation.packages.sprquha recoveredValue162 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprpjo.spr_u2156__u201C_((java.lang.String)(("\u0018]:]%Y<Y:\u001c&]%Yr\u001c\u0004Y&[<Ty\u001c!Oh[:Y)H-NhH ]&\u001c<T-\u001c&I%^-NhS.\u001c+T)N)_<Y:OhZ:S%\u001c'Z.O-Hy\u001c<ShH YhY&XhS.\u001c;H:U&[y"))))));
                                 throw recoveredValue162;
                              }
                              int recoveredValue163 = ((java.lang.String)(arg3)).length();
                              int recoveredValue164 = (recoveredValue163 - arg4);
                              if (!(arg5 <= recoveredValue164)) {
                                 com.spire.presentation.packages.sprquha recoveredValue168 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprasp.spr_u2156__u201C_((java.lang.String)(("9\u0014\u001b\u0014\u0004\u0010\u001d\u0010\u001bU\u0007\u0014\u0004\u0010SU%\u0010\u0007\u0012\u001d\u001d[U\u0000\u0006I\u0012\u001b\u0010\b\u0001\f\u0007I\u0001\u0001\u0014\u0007U\u001d\u001d\fU\u0007\u0000\u0004\u0017\f\u0007I\u001a\u000fU\n\u001d\b\u0007\b\u0016\u001d\u0010\u001b\u0006I\u0013\u001b\u001a\u0004U\u0006\u0013\u000f\u0006\f\u0001[U\u001d\u001aI\u0001\u0001\u0010I\u0010\u0007\u0011I\u001a\u000fU\u001a\u0001\u001b\u001c\u0007\u0012["))))));
                                 throw recoveredValue168;
                              }
                              int recoveredValue169 = this.spr_u2587__u232B__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (int)(arg2), (java.lang.String)(arg3), (int)(arg4), (int)(arg5), (long)(arg6));
                              return (int)(recoveredValue169);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }


   public CollationKey spr_u2589__u232C__uFEFF__u2014_/* $VF was: spr▉⌬﻿— */(String s) {
      return this.spr_u2505__u232C__uFEFF__u2014_/* $VF was: spr┅⌬﻿— */().getCollationKey(s);
   }

   public int spr_u2519__u232C__uFEFF__u2014_/* $VF was: spr┙⌬﻿— */(String s, String s1, long i) {
      return this.spr_u322F__u20E0__u232B__uFEFF__u2014_/* $VF was: spr㈯⃠⌫﻿— */(s, s1, 0, s.length(), i);
   }

   public int spr_u222E__u2022__uFEFF__u2014_/* $VF was: spr∮•﻿— */(String s, String s1) {
      return this.spr_u322F__u20E0__u232B__uFEFF__u2014_/* $VF was: spr㈯⃠⌫﻿— */(s, s1, 0, s.length(), 0L);
   }

   public int spr_u00A7__u232C__uFEFF__u2014_/* $VF was: spr§⌬﻿— */(String s, int i, String s1, int j) {
      return this.spr_u2514__u232B__uFEFF__u2014_/* $VF was: spr└⌫﻿— */(s, i, s1, j, 0L);
   }

   public int spr_u322F__u20E0__u232B__uFEFF__u2014_/* $VF was: spr㈯⃠⌫﻿— */(String s, String s1, int i, int j, long k) {
      if (s == null) {
         throw new sprkyja("source");
      }

      if (s1 == null) {
         throw new sprkyja("value");
      }

      if (i < 0) {
         throw new sprawja(sprpjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O<]:H\u0001R,Y0"));
      }

      if (j < 0 || s.length() - i < j) {
         throw new sprawja("count");
      }

      if ((k & 1342177311L) != k) {
         throw new sprquha(sprasp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0005\u001d\u001c\u0006\u001b\u001a"));
      }

      if (s1.length() == 0) {
         return i;
      }

      if (j == 0) {
         return -1;
      }

      if (s.length() != s1.length()) {
         int l;
         for (int j1 = l = i; j1 < i + j; j1 = ++l) {
            int i1 = s1.length();
            String s2 = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, l, Math.min(i1, s.length() - l));
            if (this.spr_u2554__u232C__uFEFF__u2014_/* $VF was: spr╔⌬﻿— */(s2, s1, k) == 0 && l >= i && l + i1 <= j + i) {
               return l;
            }
         }

         return -1;
      } else {
         return this.spr_u2584__u232B__uFEFF__u2014_/* $VF was: spr▄⌫﻿— */(s, i, j, s1, 0, s1.length(), k) == 0 ? i : -1;
      }
   }

   public int spr_uFE3B__u232C__uFEFF__u2014_/* $VF was: spr︻⌬﻿— */(String s, char i, int j, long k) {
      return this.spr_u25A6__u232B__uFEFF__u2014_/* $VF was: spr▦⌫﻿— */(s, (char)i, j, s.length() - j, k);
   }

   private int spr_u2553__u232B__uFEFF__u2014_(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
      java.lang.String recoveredValue9;
      java.lang.String recoveredValue10;
      joinrecoveredValue0: {
if ((arg2 ? 1 : 0) == 0) {
         recoveredValue9 = (java.lang.String)(arg0);
recoveredValue10 = (java.lang.String)(arg1);
         break joinrecoveredValue0;
      } else {
         com.spire.presentation.packages.sprvfja recoveredValue2 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprraia.spr_u2019__u222B__uFEFF__u2014_((java.lang.String)(arg0), (com.spire.presentation.packages.sprvfja)(recoveredValue2));
         java.lang.String recoveredValue4 = recoveredValue3;
         com.spire.presentation.packages.sprvfja recoveredValue5 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
         java.lang.String recoveredValue6 = com.spire.presentation.packages.sprraia.spr_u2019__u222B__uFEFF__u2014_((java.lang.String)(arg1), (com.spire.presentation.packages.sprvfja)(recoveredValue5));
         java.lang.String recoveredValue7 = recoveredValue6;
         recoveredValue9 = (java.lang.String)(recoveredValue4);
recoveredValue10 = (java.lang.String)(recoveredValue7);
         break joinrecoveredValue0;
      }
      }
      int recoveredValue11 = 0;
      int recoveredValue12 = 0;
      int recoveredValue13 = (int)(recoveredValue11);
      int recoveredValue14 = (int)(recoveredValue12);
      int recoveredValue15 = (int)(0);
      looprecoveredValue16: while (true) {
         int recoveredValue17 = ((java.lang.String)(recoveredValue9)).length();
         if (recoveredValue15 >= recoveredValue17) {
            int recoveredValue32;
            joinrecoveredValue18: {
      if (recoveredValue13 != 0) {
               recoveredValue32 = (int)(recoveredValue13);
               break joinrecoveredValue18;
            } else {
               int recoveredValue20 = ((java.lang.String)(recoveredValue9)).length();
               int recoveredValue21 = ((java.lang.String)(recoveredValue10)).length();
               if (recoveredValue20 == recoveredValue21) {
                  recoveredValue32 = (int)(recoveredValue13);
                  break joinrecoveredValue18;
               } else {
                  int recoveredValue23 = ((java.lang.String)(recoveredValue9)).length();
                  int recoveredValue24 = ((java.lang.String)(recoveredValue10)).length();
                  int recoveredValue25 = (recoveredValue23 - recoveredValue24);
                  int recoveredValue29;
                  joinrecoveredValue26: {
            if (recoveredValue25 <= 0) {
                     recoveredValue29 = (int)(-1);
                     break joinrecoveredValue26;
                  } else {
                     recoveredValue29 = (int)(1);
                     break joinrecoveredValue26;
                  }
                  }
                  int recoveredValue30 = recoveredValue29;
                  recoveredValue32 = (int)(recoveredValue30);
                  break joinrecoveredValue18;
               }
            }
            }
            return (int)(recoveredValue32);
         } else {
            int recoveredValue33 = ((java.lang.String)(recoveredValue10)).length();
            if (recoveredValue14 >= recoveredValue33) {
               int recoveredValue48;
               joinrecoveredValue34: {
         if (recoveredValue13 != 0) {
                  recoveredValue48 = (int)(recoveredValue13);
                  break joinrecoveredValue34;
               } else {
                  int recoveredValue36 = ((java.lang.String)(recoveredValue9)).length();
                  int recoveredValue37 = ((java.lang.String)(recoveredValue10)).length();
                  if (recoveredValue36 == recoveredValue37) {
                     recoveredValue48 = (int)(recoveredValue13);
                     break joinrecoveredValue34;
                  } else {
                     int recoveredValue39 = ((java.lang.String)(recoveredValue9)).length();
                     int recoveredValue40 = ((java.lang.String)(recoveredValue10)).length();
                     int recoveredValue41 = (recoveredValue39 - recoveredValue40);
                     int recoveredValue45;
                     joinrecoveredValue42: {
               if (recoveredValue41 <= 0) {
                        recoveredValue45 = (int)(-1);
                        break joinrecoveredValue42;
                     } else {
                        recoveredValue45 = (int)(1);
                        break joinrecoveredValue42;
                     }
                     }
                     int recoveredValue46 = recoveredValue45;
                     recoveredValue48 = (int)(recoveredValue46);
                     break joinrecoveredValue34;
                  }
               }
               }
               return (int)(recoveredValue48);
            } else {
               char recoveredValue49 = ((java.lang.String)(recoveredValue9)).charAt((int)(recoveredValue14));
               char recoveredValue50 = ((java.lang.String)(recoveredValue10)).charAt((int)(recoveredValue14));
               if (recoveredValue49 == recoveredValue50) {
                  int recoveredValue51 = recoveredValue14 + (1);
                  int recoveredValue52 = (int)(recoveredValue13);
                  int recoveredValue53 = (int)(recoveredValue51);
                  int recoveredValue54 = (int)(recoveredValue51);
                  recoveredValue13 = recoveredValue52;
                  recoveredValue14 = recoveredValue53;
                  recoveredValue15 = recoveredValue54;
                  continue looprecoveredValue16;
               } else {
                  char recoveredValue55 = ((java.lang.String)(recoveredValue9)).charAt((int)(recoveredValue14));
                  char recoveredValue56 = ((java.lang.String)(recoveredValue10)).charAt((int)(recoveredValue14));
                  int recoveredValue57 = (recoveredValue55 - recoveredValue56);
                  int recoveredValue58 = recoveredValue57;
                  int recoveredValue73;
                  joinrecoveredValue59: {
            if (recoveredValue57 != 0) {
                     recoveredValue73 = (int)(recoveredValue58);
                     break joinrecoveredValue59;
                  } else {
                     int recoveredValue61 = ((java.lang.String)(recoveredValue9)).length();
                     int recoveredValue62 = ((java.lang.String)(recoveredValue10)).length();
                     if (recoveredValue61 == recoveredValue62) {
                        recoveredValue73 = (int)(recoveredValue58);
                        break joinrecoveredValue59;
                     } else {
                        int recoveredValue64 = ((java.lang.String)(recoveredValue9)).length();
                        int recoveredValue65 = ((java.lang.String)(recoveredValue10)).length();
                        int recoveredValue66 = (recoveredValue64 - recoveredValue65);
                        int recoveredValue70;
                        joinrecoveredValue67: {
                  if (recoveredValue66 <= 0) {
                           recoveredValue70 = (int)(-1);
                           break joinrecoveredValue67;
                        } else {
                           recoveredValue70 = (int)(1);
                           break joinrecoveredValue67;
                        }
                        }
                        int recoveredValue71 = recoveredValue70;
                        recoveredValue73 = (int)(recoveredValue71);
                        break joinrecoveredValue59;
                     }
                  }
                  }
                  return (int)(recoveredValue73);
               }
            }
         }
      }
   }
}
