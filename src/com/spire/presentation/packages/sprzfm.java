package com.spire.presentation.packages;

public class sprzfm extends sprqqe {
   public static final int spr_u201C_ = 999;
   public sprktm spr_u2018_;
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 999;
   public sprktm spr_u203C_;
   public sprktm spr_u201D_;
   public static final int spr_u2031_ = 1;

   public sprktm spr_u2514__u201D_/* $VF was: spr└” */() {
      return this.spr_u2018_;
   }

   public sprktm spr_u252C__u201D_/* $VF was: spr┬” */() {
      return this.spr_u203C_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      if (this.spr_u203C_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      }

      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 0, this.spr_u201D_));
      }

      if (this.spr_u2018_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 1, this.spr_u2018_));
      }

      return new sprcen(sprrvm);
   }

   public static com.spire.presentation.packages.sprzfm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprzfm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprzfm)(null);
         } else {
            com.spire.presentation.packages.sprzfm recoveredValue3 = new com.spire.presentation.packages.sprzfm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprzfm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprzfm recoveredValue4 = (com.spire.presentation.packages.sprzfm)(arg0);
         return (com.spire.presentation.packages.sprzfm)(recoveredValue4);
      }
   }

   

   

   public sprktm spr_u253F__u201D_/* $VF was: spr┿” */() {
      return this.spr_u201D_;
   }


   private sprzfm(com.spire.presentation.packages.sprszm arg0) {
      super();
      this.spr_u203C_ = null;
      this.spr_u201D_ = null;
      this.spr_u2018_ = null;
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue2 >= recoveredValue4) {
            return;
         } else {
            com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue1));
            boolean recoveredValue6 = ((java.lang.Object)(recoveredValue5) instanceof com.spire.presentation.packages.sprktm);
            if ((recoveredValue6 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue1));
               boolean recoveredValue8 = ((java.lang.Object)(recoveredValue7) instanceof com.spire.presentation.packages.sprnvm);
               if ((recoveredValue8 ? 1 : 0) == 0) {
                  int recoveredValue9 = recoveredValue1 + (1);
                  int recoveredValue10 = (int)(recoveredValue9);
                  int recoveredValue11 = (int)(recoveredValue9);
                  recoveredValue1 = recoveredValue10;
                  recoveredValue2 = recoveredValue11;
                  continue looprecoveredValue3;
               } else {
                  com.spire.presentation.packages.sprco recoveredValue12 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue1));
                  com.spire.presentation.packages.sprnvm recoveredValue13 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue12));
                  com.spire.presentation.packages.sprnvm recoveredValue14 = recoveredValue13;
                  int recoveredValue15 = ((com.spire.presentation.packages.sprnvm)(recoveredValue13)).spr_u2502__uFEFF__u2014_();
                  switch (recoveredValue15) {
                     case 0: {
                     com.spire.presentation.packages.sprzfm recoveredValue16 = (com.spire.presentation.packages.sprzfm)(this);
                     looprecoveredValue17: while (true) {
                        if (0 != 0) {
                           com.spire.presentation.packages.sprzfm recoveredValue18 = (com.spire.presentation.packages.sprzfm)(recoveredValue16);
                           recoveredValue16 = recoveredValue18;
                           continue looprecoveredValue17;
                        } else {
                           com.spire.presentation.packages.sprktm recoveredValue19 = com.spire.presentation.packages.sprktm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue14), (boolean)(((0 & 1) != 0)));
                           ((com.spire.presentation.packages.sprzfm)(recoveredValue16)).spr_u201D_ = recoveredValue19;
                           com.spire.presentation.packages.sprktm recoveredValue20 = ((com.spire.presentation.packages.sprzfm)(recoveredValue16)).spr_u201D_;
                           int recoveredValue21 = ((com.spire.presentation.packages.sprktm)(recoveredValue20)).spr_u2122__u232E_();
                           int recoveredValue22 = recoveredValue21;
                           if (recoveredValue21 < 1) {
                              java.lang.IllegalArgumentException recoveredValue26 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnjb.spr_u2156__u201C_((java.lang.String)((")3\u0016<\f4\u0004}\r4\f1\t.@;\t8\f9@g@3\u000f)@4\u000e}HlNsYdYt"))))));
                              throw recoveredValue26;
                           } else {
                              if (!(recoveredValue22 <= 999)) {
                                 java.lang.IllegalArgumentException recoveredValue30 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnjb.spr_u2156__u201C_((java.lang.String)((")3\u0016<\f4\u0004}\r4\f1\t.@;\t8\f9@g@3\u000f)@4\u000e}HlNsYdYt"))))));
                                 throw recoveredValue30;
                              }
                              int recoveredValue31 = recoveredValue1 + (1);
                              int recoveredValue32 = (int)(recoveredValue31);
                              int recoveredValue33 = (int)(recoveredValue31);
                              recoveredValue1 = recoveredValue32;
                              recoveredValue2 = recoveredValue33;
                              continue looprecoveredValue3;
                           }
                        }
                     }
                     }
                     case 1: {
                     com.spire.presentation.packages.sprktm recoveredValue34 = com.spire.presentation.packages.sprktm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue14), (boolean)(((0 & 1) != 0)));
                     this.spr_u2018_ = recoveredValue34;
                     com.spire.presentation.packages.sprktm recoveredValue35 = ((com.spire.presentation.packages.sprzfm)(this)).spr_u2018_;
                     int recoveredValue36 = ((com.spire.presentation.packages.sprktm)(recoveredValue35)).spr_u2122__u232E_();
                     int recoveredValue37 = recoveredValue36;
                     if (recoveredValue36 < 1) {
                        java.lang.IllegalArgumentException recoveredValue41 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprzna.spr_u2156__u201C_((java.lang.String)(("Bg}hg`o)f`h{dz+oblgm+3+gd}+`e)#8%'202 "))))));
                        throw recoveredValue41;
                     } else {
                        if (!(recoveredValue37 <= 999)) {
                           java.lang.IllegalArgumentException recoveredValue45 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprzna.spr_u2156__u201C_((java.lang.String)(("Bg}hg`o)f`h{dz+oblgm+3+gd}+`e)#8%'202 "))))));
                           throw recoveredValue45;
                        }
                        int recoveredValue46 = recoveredValue1 + (1);
                        int recoveredValue47 = (int)(recoveredValue46);
                        int recoveredValue48 = (int)(recoveredValue46);
                        recoveredValue1 = recoveredValue47;
                        recoveredValue2 = recoveredValue48;
                        continue looprecoveredValue3;
                     }
                     }
                     default: {
                     java.lang.IllegalArgumentException recoveredValue52 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnjb.spr_u2156__u201C_((java.lang.String)((")3\u0016<\f4\u0004}\u0014<\u0007}\u000e(\r?\u0005/"))))));
                     throw recoveredValue52;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprco recoveredValue53 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue1));
               com.spire.presentation.packages.sprktm recoveredValue54 = (com.spire.presentation.packages.sprktm)((java.lang.Object)(recoveredValue53));
               this.spr_u203C_ = recoveredValue54;
               int recoveredValue55 = recoveredValue1 + (1);
               int recoveredValue56 = (int)(recoveredValue55);
               int recoveredValue57 = (int)(recoveredValue55);
               recoveredValue1 = recoveredValue56;
               recoveredValue2 = recoveredValue57;
               continue looprecoveredValue3;
            }
         }
      }
   }

   public sprzfm() {
      super();
      return;
   }

   public sprzfm(com.spire.presentation.packages.sprktm arg0, com.spire.presentation.packages.sprktm arg1, com.spire.presentation.packages.sprktm arg2) {
      super();
      if (((java.lang.Object)(null)) == ((java.lang.Object)(arg1))) {
         if (((java.lang.Object)(null)) == ((java.lang.Object)(arg2))) {
            this.spr_u203C_ = arg0;
            this.spr_u201D_ = arg1;
            this.spr_u2018_ = arg2;
            return;
         } else {
            int recoveredValue0 = ((com.spire.presentation.packages.sprktm)(arg2)).spr_u2122__u232E_();
            int recoveredValue1 = recoveredValue0;
            if (recoveredValue0 < 1) {
               java.lang.IllegalArgumentException recoveredValue5 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnjb.spr_u2156__u201C_((java.lang.String)((")3\u0016<\f4\u0004}\r4\u0003/\u000f.@;\t8\f9@g@3\u000f)@4\u000e}HlNsYdYt"))))));
               throw recoveredValue5;
            } else {
               if (!(recoveredValue1 <= 999)) {
                  java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnjb.spr_u2156__u201C_((java.lang.String)((")3\u0016<\f4\u0004}\r4\u0003/\u000f.@;\t8\f9@g@3\u000f)@4\u000e}HlNsYdYt"))))));
                  throw recoveredValue9;
               }
               this.spr_u203C_ = arg0;
               this.spr_u201D_ = arg1;
               this.spr_u2018_ = arg2;
               return;
            }
         }
      } else {
         int recoveredValue10 = ((com.spire.presentation.packages.sprktm)(arg1)).spr_u2122__u232E_();
         int recoveredValue11 = recoveredValue10;
         if (recoveredValue10 < 1) {
            java.lang.IllegalArgumentException recoveredValue15 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprzna.spr_u2156__u201C_((java.lang.String)(("Bg}hg`o)f`gebz+oblgm+3+gd}+`e)#8%'202 "))))));
            throw recoveredValue15;
         } else {
            if (!(recoveredValue11 <= 999)) {
               java.lang.IllegalArgumentException recoveredValue19 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprzna.spr_u2156__u201C_((java.lang.String)(("Bg}hg`o)f`gebz+oblgm+3+gd}+`e)#8%'202 "))))));
               throw recoveredValue19;
            }
            if (((java.lang.Object)(null)) == ((java.lang.Object)(arg2))) {
               this.spr_u203C_ = arg0;
               this.spr_u201D_ = arg1;
               this.spr_u2018_ = arg2;
               return;
            } else {
               int recoveredValue20 = ((com.spire.presentation.packages.sprktm)(arg2)).spr_u2122__u232E_();
               int recoveredValue21 = recoveredValue20;
               if (recoveredValue20 < 1) {
                  java.lang.IllegalArgumentException recoveredValue25 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnjb.spr_u2156__u201C_((java.lang.String)((")3\u0016<\f4\u0004}\r4\u0003/\u000f.@;\t8\f9@g@3\u000f)@4\u000e}HlNsYdYt"))))));
                  throw recoveredValue25;
               } else {
                  if (!(recoveredValue21 <= 999)) {
                     java.lang.IllegalArgumentException recoveredValue29 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnjb.spr_u2156__u201C_((java.lang.String)((")3\u0016<\f4\u0004}\r4\u0003/\u000f.@;\t8\f9@g@3\u000f)@4\u000e}HlNsYdYt"))))));
                     throw recoveredValue29;
                  }
                  this.spr_u203C_ = arg0;
                  this.spr_u201D_ = arg1;
                  this.spr_u2018_ = arg2;
                  return;
               }
            }
         }
      }
   }
}
