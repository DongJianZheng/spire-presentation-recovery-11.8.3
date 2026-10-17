package com.spire.presentation.packages;

@sprtea
public final class sprrvz implements sprgia {
   private int spr_u2020_;
   private int[] spr_u2026_ = null;
   private sprorz spr_u203C_ = null;
   private sprnha spr_u201D_;
   private sprklaa spr_u2031_;

   public int[] spr_u2557__u25CF_/* $VF was: spr╗● */(int i) {
      if (this.spr_u2026_ == null) {
         throw new IllegalStateException(sprbqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f=6&2s.25s(<2s?62s$6#=f!#2\""));
      }

      if (i >= 0 && i <= this.spr_u2020_) {
         int a;
         int l = a = 0;

         while (l < this.spr_u2026_.length && this.spr_u2026_[a] < i) {
            l = ++a;
         }

         int k = i - this.spr_u2026_[a - 1];
         int[] aint = new int[2];
         boolean flag = true;
         aint[0] = a;
         aint[1] = k;
         return aint;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public com.spire.presentation.packages.sprorz spr_u3020__u25CD_() throws java.lang.Exception {
      java.lang.StringBuilder recoveredValue0 = this.spr_u257F__u25CF_();
      java.lang.StringBuilder recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.lang.StringBuilder)(recoveredValue0)).length();
      this.spr_u2020_ = recoveredValue2;
      int[] recoveredValue3 = this.spr_u2159__u25CF_((java.lang.StringBuilder)(recoveredValue1));
      this.spr_u2026_ = recoveredValue3;
      com.spire.presentation.packages.sprorz recoveredValue6 = new com.spire.presentation.packages.sprorz((java.lang.String)((((java.lang.StringBuilder)(recoveredValue1)).toString())), (com.spire.presentation.packages.sprrvz)(this));
      this.spr_u203C_ = recoveredValue6;
      com.spire.presentation.packages.sprorz recoveredValue7 = this.spr_u203C_;
      return (com.spire.presentation.packages.sprorz)(recoveredValue7);
   }

   public sprrvz(sprnha sprnha, sprklaa sprklaa) {
      this.spr_u201D_ = sprnha;
      this.spr_u2031_ = sprklaa;
   }

   public sprnha spr_u00AE__u25CD_/* $VF was: spr®◍ */() {
      return this.spr_u201D_;
   }

   public sprklaa spr_u253D__u2031_/* $VF was: spr┽‱ */() {
      return this.spr_u2031_;
   }

   private int[] spr_u2159__u25CF_(java.lang.StringBuilder arg0) throws com.spire.presentation.packages.sprqrz {
      com.spire.presentation.packages.sprvrx recoveredValue1 = new com.spire.presentation.packages.sprvrx();
      com.spire.presentation.packages.sprvrx recoveredValue2 = recoveredValue1;
      java.lang.Integer recoveredValue3 = java.lang.Integer.valueOf((int)(-1));
      int recoveredValue4 = com.spire.presentation.packages.sprpkja.spr_u2444__u2444__uFEFF__u2014_((java.lang.Integer)(recoveredValue3));
      java.lang.Integer recoveredValue5 = java.lang.Integer.valueOf((int)(recoveredValue4));
      boolean recoveredValue6 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1)).add((java.lang.Object)(recoveredValue5));
      int recoveredValue7 = 0;
      int recoveredValue8 = ((java.lang.StringBuilder)(arg0)).length();
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = (int)(recoveredValue7);
      int recoveredValue11 = (int)(recoveredValue7);
      looprecoveredValue12: while (true) {
         if (recoveredValue11 >= recoveredValue9) {
            int recoveredValue13 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).size();
            int[] recoveredValue14 = new int[recoveredValue13];
            int[] recoveredValue15 = recoveredValue14;
            int recoveredValue16 = 0;
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = (int)(0);
            looprecoveredValue19: while (true) {
               int recoveredValue20 = recoveredValue15.length;
               if (recoveredValue18 >= recoveredValue20) {
                  return (int[])(recoveredValue15);
               } else {
                  java.lang.Object recoveredValue21 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).get((int)(recoveredValue17));
                  java.lang.Integer recoveredValue22 = (java.lang.Integer)(recoveredValue21);
                  int recoveredValue23 = ((java.lang.Integer)(recoveredValue22)).intValue();
                  int recoveredValue24 = recoveredValue17 + (1);
                  recoveredValue15[recoveredValue17] = recoveredValue23;
                  int recoveredValue25 = (int)(recoveredValue24);
                  int recoveredValue26 = (int)(recoveredValue24);
                  recoveredValue17 = recoveredValue25;
                  recoveredValue18 = recoveredValue26;
                  continue looprecoveredValue19;
               }
            }
         } else {
            char recoveredValue27 = ((java.lang.StringBuilder)(arg0)).charAt((int)(recoveredValue10));
            char recoveredValue28 = recoveredValue27;
            if (recoveredValue27 != 10) {
               if (recoveredValue28 >= 32) {
                  if (recoveredValue28 <= 126) {
                     int recoveredValue29 = recoveredValue10 + (1);
                     int recoveredValue30 = (int)(recoveredValue29);
                     int recoveredValue31 = (int)(recoveredValue29);
                     recoveredValue10 = recoveredValue30;
                     recoveredValue11 = recoveredValue31;
                     continue looprecoveredValue12;
                  } else {
                     if (recoveredValue28 == 65310) {
                        int recoveredValue32 = recoveredValue10 + (1);
                        int recoveredValue33 = (int)(recoveredValue32);
                        int recoveredValue34 = (int)(recoveredValue32);
                        recoveredValue10 = recoveredValue33;
                        recoveredValue11 = recoveredValue34;
                        continue looprecoveredValue12;
                     } else {
                        if (recoveredValue28 != 65308) {
                           int recoveredValue35 = recoveredValue10 + (1);
                           int recoveredValue36 = (int)(recoveredValue35);
                           int recoveredValue37 = (int)(recoveredValue35);
                           recoveredValue10 = recoveredValue36;
                           recoveredValue11 = recoveredValue37;
                           continue looprecoveredValue12;
                        } else {
                           int recoveredValue38 = recoveredValue10 + (1);
                           int recoveredValue39 = (int)(recoveredValue38);
                           int recoveredValue40 = (int)(recoveredValue38);
                           recoveredValue10 = recoveredValue39;
                           recoveredValue11 = recoveredValue40;
                           continue looprecoveredValue12;
                        }
                     }
                  }
               } else {
                  char recoveredValue41 = (char)(recoveredValue28);
                  boolean recoveredValue42 = com.spire.presentation.packages.sprmbka.spr_u215B__u2446__uFEFF__u2014_((char)(recoveredValue41));
                  if ((recoveredValue42 ? 1 : 0) == 0) {
                     if (recoveredValue28 == 65310) {
                        int recoveredValue43 = recoveredValue10 + (1);
                        int recoveredValue44 = (int)(recoveredValue43);
                        int recoveredValue45 = (int)(recoveredValue43);
                        recoveredValue10 = recoveredValue44;
                        recoveredValue11 = recoveredValue45;
                        continue looprecoveredValue12;
                     } else {
                        if (recoveredValue28 != 65308) {
                           int recoveredValue46 = recoveredValue10 + (1);
                           int recoveredValue47 = (int)(recoveredValue46);
                           int recoveredValue48 = (int)(recoveredValue46);
                           recoveredValue10 = recoveredValue47;
                           recoveredValue11 = recoveredValue48;
                           continue looprecoveredValue12;
                        } else {
                           int recoveredValue49 = recoveredValue10 + (1);
                           int recoveredValue50 = (int)(recoveredValue49);
                           int recoveredValue51 = (int)(recoveredValue49);
                           recoveredValue10 = recoveredValue50;
                           recoveredValue11 = recoveredValue51;
                           continue looprecoveredValue12;
                        }
                     }
                  } else {
                     if (recoveredValue28 <= 126) {
                        int recoveredValue52 = recoveredValue10 + (1);
                        int recoveredValue53 = (int)(recoveredValue52);
                        int recoveredValue54 = (int)(recoveredValue52);
                        recoveredValue10 = recoveredValue53;
                        recoveredValue11 = recoveredValue54;
                        continue looprecoveredValue12;
                     } else {
                        if (recoveredValue28 == 65310) {
                           int recoveredValue55 = recoveredValue10 + (1);
                           int recoveredValue56 = (int)(recoveredValue55);
                           int recoveredValue57 = (int)(recoveredValue55);
                           recoveredValue10 = recoveredValue56;
                           recoveredValue11 = recoveredValue57;
                           continue looprecoveredValue12;
                        } else {
                           if (recoveredValue28 != 65308) {
                              int recoveredValue58 = recoveredValue10 + (1);
                              int recoveredValue59 = (int)(recoveredValue58);
                              int recoveredValue60 = (int)(recoveredValue58);
                              recoveredValue10 = recoveredValue59;
                              recoveredValue11 = recoveredValue60;
                              continue looprecoveredValue12;
                           } else {
                              int recoveredValue61 = recoveredValue10 + (1);
                              int recoveredValue62 = (int)(recoveredValue61);
                              int recoveredValue63 = (int)(recoveredValue61);
                              recoveredValue10 = recoveredValue62;
                              recoveredValue11 = recoveredValue63;
                              continue looprecoveredValue12;
                           }
                        }
                     }
                  }
               }
            } else {
               java.lang.Integer recoveredValue64 = java.lang.Integer.valueOf((int)(recoveredValue10));
               int recoveredValue65 = com.spire.presentation.packages.sprpkja.spr_u2444__u2444__uFEFF__u2014_((java.lang.Integer)(recoveredValue64));
               java.lang.Integer recoveredValue66 = java.lang.Integer.valueOf((int)(recoveredValue65));
               boolean recoveredValue67 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).add((java.lang.Object)(recoveredValue66));
               if (recoveredValue28 >= 32) {
                  if (recoveredValue28 <= 126) {
                     int recoveredValue68 = recoveredValue10 + (1);
                     int recoveredValue69 = (int)(recoveredValue68);
                     int recoveredValue70 = (int)(recoveredValue68);
                     recoveredValue10 = recoveredValue69;
                     recoveredValue11 = recoveredValue70;
                     continue looprecoveredValue12;
                  } else {
                     if (recoveredValue28 == 65310) {
                        int recoveredValue71 = recoveredValue10 + (1);
                        int recoveredValue72 = (int)(recoveredValue71);
                        int recoveredValue73 = (int)(recoveredValue71);
                        recoveredValue10 = recoveredValue72;
                        recoveredValue11 = recoveredValue73;
                        continue looprecoveredValue12;
                     } else {
                        if (recoveredValue28 != 65308) {
                           int recoveredValue74 = recoveredValue10 + (1);
                           int recoveredValue75 = (int)(recoveredValue74);
                           int recoveredValue76 = (int)(recoveredValue74);
                           recoveredValue10 = recoveredValue75;
                           recoveredValue11 = recoveredValue76;
                           continue looprecoveredValue12;
                        } else {
                           int recoveredValue77 = recoveredValue10 + (1);
                           int recoveredValue78 = (int)(recoveredValue77);
                           int recoveredValue79 = (int)(recoveredValue77);
                           recoveredValue10 = recoveredValue78;
                           recoveredValue11 = recoveredValue79;
                           continue looprecoveredValue12;
                        }
                     }
                  }
               } else {
                  char recoveredValue80 = (char)(recoveredValue28);
                  boolean recoveredValue81 = com.spire.presentation.packages.sprmbka.spr_u215B__u2446__uFEFF__u2014_((char)(recoveredValue80));
                  if ((recoveredValue81 ? 1 : 0) == 0) {
                     if (recoveredValue28 == 65310) {
                        int recoveredValue82 = recoveredValue10 + (1);
                        int recoveredValue83 = (int)(recoveredValue82);
                        int recoveredValue84 = (int)(recoveredValue82);
                        recoveredValue10 = recoveredValue83;
                        recoveredValue11 = recoveredValue84;
                        continue looprecoveredValue12;
                     } else {
                        if (recoveredValue28 != 65308) {
                           int recoveredValue85 = recoveredValue10 + (1);
                           int recoveredValue86 = (int)(recoveredValue85);
                           int recoveredValue87 = (int)(recoveredValue85);
                           recoveredValue10 = recoveredValue86;
                           recoveredValue11 = recoveredValue87;
                           continue looprecoveredValue12;
                        } else {
                           int recoveredValue88 = recoveredValue10 + (1);
                           int recoveredValue89 = (int)(recoveredValue88);
                           int recoveredValue90 = (int)(recoveredValue88);
                           recoveredValue10 = recoveredValue89;
                           recoveredValue11 = recoveredValue90;
                           continue looprecoveredValue12;
                        }
                     }
                  } else {
                     if (recoveredValue28 <= 126) {
                        int recoveredValue91 = recoveredValue10 + (1);
                        int recoveredValue92 = (int)(recoveredValue91);
                        int recoveredValue93 = (int)(recoveredValue91);
                        recoveredValue10 = recoveredValue92;
                        recoveredValue11 = recoveredValue93;
                        continue looprecoveredValue12;
                     } else {
                        if (recoveredValue28 == 65310) {
                           int recoveredValue94 = recoveredValue10 + (1);
                           int recoveredValue95 = (int)(recoveredValue94);
                           int recoveredValue96 = (int)(recoveredValue94);
                           recoveredValue10 = recoveredValue95;
                           recoveredValue11 = recoveredValue96;
                           continue looprecoveredValue12;
                        } else {
                           if (recoveredValue28 != 65308) {
                              int recoveredValue97 = recoveredValue10 + (1);
                              int recoveredValue98 = (int)(recoveredValue97);
                              int recoveredValue99 = (int)(recoveredValue97);
                              recoveredValue10 = recoveredValue98;
                              recoveredValue11 = recoveredValue99;
                              continue looprecoveredValue12;
                           } else {
                              int recoveredValue100 = recoveredValue10 + (1);
                              int recoveredValue101 = (int)(recoveredValue100);
                              int recoveredValue102 = (int)(recoveredValue100);
                              recoveredValue10 = recoveredValue101;
                              recoveredValue11 = recoveredValue102;
                              continue looprecoveredValue12;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private java.lang.StringBuilder spr_u257F__u25CF_() throws java.lang.Exception {
      com.spire.presentation.packages.sprklaa recoveredValue0 = ((com.spire.presentation.packages.sprrvz)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprklaa)(recoveredValue0)).spr_u2583_();
      switch (recoveredValue1) {
         case 0: {
         java.lang.StringBuilder recoveredValue5 = new java.lang.StringBuilder((java.lang.String)((((com.spire.presentation.packages.sprklaa)((((com.spire.presentation.packages.sprrvz)(this)).spr_u2031_))).spr_u2327_())));
         return (java.lang.StringBuilder)(recoveredValue5);
         }
         case 1: {
         com.spire.presentation.packages.sprrvz recoveredValue6 = (com.spire.presentation.packages.sprrvz)(this);
         looprecoveredValue7: while (true) {
            if (!(0 != 0)) {
               com.spire.presentation.packages.spridja recoveredValue11 = new com.spire.presentation.packages.spridja((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprklaa)((((com.spire.presentation.packages.sprrvz)(this)).spr_u2031_))).spr_u250F__u250E_())));
               java.lang.StringBuilder recoveredValue12 = recoveredValue6.spr_u233C__u25CD_((com.spire.presentation.packages.spriez)(recoveredValue11));
               return (java.lang.StringBuilder)(recoveredValue12);
            }
            com.spire.presentation.packages.sprrvz recoveredValue13 = (com.spire.presentation.packages.sprrvz)(recoveredValue6);
            recoveredValue6 = recoveredValue13;
            continue looprecoveredValue7;
         }
         }
         case 2: {
         com.spire.presentation.packages.spridja recoveredValue17 = new com.spire.presentation.packages.spridja((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprklaa)((((com.spire.presentation.packages.sprrvz)(this)).spr_u2031_))).spr_u2530__uFEFF__u2014_())));
         java.lang.StringBuilder recoveredValue18 = this.spr_u233C__u25CD_((com.spire.presentation.packages.spriez)(recoveredValue17));
         return (java.lang.StringBuilder)(recoveredValue18);
         }
         case 3: {
         com.spire.presentation.packages.sprklaa recoveredValue19 = ((com.spire.presentation.packages.sprrvz)(this)).spr_u2031_;
         com.spire.presentation.packages.spriez recoveredValue20 = ((com.spire.presentation.packages.sprklaa)(recoveredValue19)).spr_u2447__u2514_();
         java.lang.StringBuilder recoveredValue21 = this.spr_u233C__u25CD_((com.spire.presentation.packages.spriez)(recoveredValue20));
         return (java.lang.StringBuilder)(recoveredValue21);
         }
         default: {
         com.spire.presentation.packages.sprogaa recoveredValue32 = new com.spire.presentation.packages.sprogaa((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprpaba.spr_u2156__u201C_((java.lang.String)(("^In_{BhSnC+T|N\u007fDc\u0007hFxB1\u0007"))))))))).append((int)((((com.spire.presentation.packages.sprklaa)((((com.spire.presentation.packages.sprrvz)(this)).spr_u2031_))).spr_u2583_())))))).toString())));
         throw recoveredValue32;
         }
      }
   }

   private java.lang.StringBuilder spr_u233C__u25CD_(com.spire.presentation.packages.spriez arg0) throws java.lang.Exception {
      com.spire.presentation.packages.spriez recoveredValue0 = arg0;
      int recoveredValue1 = 0;
      java.lang.StringBuilder recoveredValue3 = new java.lang.StringBuilder();
      java.lang.StringBuilder recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (int)(recoveredValue1);
      com.spire.presentation.packages.spriez recoveredValue6 = (com.spire.presentation.packages.spriez)(recoveredValue0);
      looprecoveredValue7: while (true) {
         java.lang.String recoveredValue8 = ((com.spire.presentation.packages.spriez)(recoveredValue6)).spr_u3004__u233A_();
         java.lang.String recoveredValue9 = recoveredValue8;
         boolean recoveredValue10 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue8), (java.lang.Object)(null));
         if ((recoveredValue10 ? 1 : 0) != 0) {
            ((com.spire.presentation.packages.spriez)(recoveredValue0)).spr_u222C__uFEFF__u2014_();
            return (java.lang.StringBuilder)(recoveredValue4);
         } else {
            int recoveredValue11 = ((java.lang.String)(recoveredValue9)).length();
            int recoveredValue12 = (recoveredValue11 + 1);
            int recoveredValue13 = (recoveredValue5 + recoveredValue12);
            int recoveredValue14 = recoveredValue13;
            java.lang.StringBuilder recoveredValue15 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue4), (java.lang.String)(recoveredValue9));
            java.lang.String recoveredValue16 = "\n";
            java.lang.StringBuilder recoveredValue17 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue15), (java.lang.String)(recoveredValue16));
            int recoveredValue18 = (int)(recoveredValue14);
            com.spire.presentation.packages.spriez recoveredValue19 = (com.spire.presentation.packages.spriez)(recoveredValue0);
            recoveredValue5 = recoveredValue18;
            recoveredValue6 = recoveredValue19;
            continue looprecoveredValue7;
         }
      }
   }
}
