package com.spire.presentation.packages;

public class spryce extends sprkra {
   public sprooe spr_u201C_;
   public static final int spr_u2018_ = 999;
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 999;
   public static final int spr_u203C_ = 1;
   public sprooe spr_u201D_;
   public sprooe spr_u2031_;

   

   public sprooe spr_u2514__u201D_/* $VF was: spr└” */() {
      return this.spr_u2031_;
   }

   public sprooe spr_u252C__u201D_/* $VF was: spr┬” */() {
      return this.spr_u201C_;
   }

   public sprooe spr_u253F__u201D_/* $VF was: spr┿” */() {
      return this.spr_u201D_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u201C_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201C_);
      }

      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 0, this.spr_u201D_));
      }

      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 1, this.spr_u2031_));
      }

      return new sprpse(sprlre);
   }

   public static com.spire.presentation.packages.spryce spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spryce);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spryce)(null);
         } else {
            com.spire.presentation.packages.spryce recoveredValue3 = new com.spire.presentation.packages.spryce((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spryce)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spryce recoveredValue4 = (com.spire.presentation.packages.spryce)(arg0);
         return (com.spire.presentation.packages.spryce)(recoveredValue4);
      }
   }

   


   private spryce(com.spire.presentation.packages.sprbne arg0) {
      super();
      this.spr_u201C_ = null;
      this.spr_u201D_ = null;
      this.spr_u2031_ = null;
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (recoveredValue2 >= recoveredValue4) {
            return;
         } else {
            com.spire.presentation.packages.spra recoveredValue5 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue1));
            boolean recoveredValue6 = ((java.lang.Object)(recoveredValue5) instanceof com.spire.presentation.packages.sprooe);
            if ((recoveredValue6 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spra recoveredValue7 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue1));
               boolean recoveredValue8 = ((java.lang.Object)(recoveredValue7) instanceof com.spire.presentation.packages.sprhse);
               if ((recoveredValue8 ? 1 : 0) == 0) {
                  int recoveredValue9 = recoveredValue1 + (1);
                  int recoveredValue10 = (int)(recoveredValue9);
                  int recoveredValue11 = (int)(recoveredValue9);
                  recoveredValue1 = recoveredValue10;
                  recoveredValue2 = recoveredValue11;
                  continue looprecoveredValue3;
               } else {
                  com.spire.presentation.packages.spra recoveredValue12 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue1));
                  com.spire.presentation.packages.sprhse recoveredValue13 = (com.spire.presentation.packages.sprhse)((java.lang.Object)(recoveredValue12));
                  com.spire.presentation.packages.sprhse recoveredValue14 = recoveredValue13;
                  int recoveredValue15 = ((com.spire.presentation.packages.sprhse)(recoveredValue13)).spr_u2502__uFEFF__u2014_();
                  switch (recoveredValue15) {
                     case 0: {
                     com.spire.presentation.packages.spryce recoveredValue16 = (com.spire.presentation.packages.spryce)(this);
                     looprecoveredValue17: while (true) {
                        if (0 != 0) {
                           com.spire.presentation.packages.spryce recoveredValue18 = (com.spire.presentation.packages.spryce)(recoveredValue16);
                           recoveredValue16 = recoveredValue18;
                           continue looprecoveredValue17;
                        } else {
                           com.spire.presentation.packages.sprooe recoveredValue19 = com.spire.presentation.packages.sprooe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue14), (boolean)(((0 & 1) != 0)));
                           ((com.spire.presentation.packages.spryce)(recoveredValue16)).spr_u201D_ = recoveredValue19;
                           com.spire.presentation.packages.sprooe recoveredValue20 = ((com.spire.presentation.packages.spryce)(recoveredValue16)).spr_u201D_;
                           java.math.BigInteger recoveredValue21 = ((com.spire.presentation.packages.sprooe)(recoveredValue20)).spr_u2540_();
                           int recoveredValue22 = ((java.math.BigInteger)(recoveredValue21)).intValue();
                           if (recoveredValue22 < 1) {
                              java.lang.IllegalArgumentException recoveredValue26 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqtp.spr_u2156__u201C_((java.lang.String)(("\u0010\u0000/\u000f5\u0007=N4\u00075\u00020\u001dy\b0\u000b5\nyTy\u00006\u001ay\u00077Nq_w@`W`Gw"))))));
                              throw recoveredValue26;
                           } else {
                              com.spire.presentation.packages.sprooe recoveredValue27 = ((com.spire.presentation.packages.spryce)(this)).spr_u201D_;
                              java.math.BigInteger recoveredValue28 = ((com.spire.presentation.packages.sprooe)(recoveredValue27)).spr_u2540_();
                              int recoveredValue29 = ((java.math.BigInteger)(recoveredValue28)).intValue();
                              if (!(recoveredValue29 <= 999)) {
                                 java.lang.IllegalArgumentException recoveredValue33 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqtp.spr_u2156__u201C_((java.lang.String)(("\u0010\u0000/\u000f5\u0007=N4\u00075\u00020\u001dy\b0\u000b5\nyTy\u00006\u001ay\u00077Nq_w@`W`Gw"))))));
                                 throw recoveredValue33;
                              }
                              int recoveredValue34 = recoveredValue1 + (1);
                              int recoveredValue35 = (int)(recoveredValue34);
                              int recoveredValue36 = (int)(recoveredValue34);
                              recoveredValue1 = recoveredValue35;
                              recoveredValue2 = recoveredValue36;
                              continue looprecoveredValue3;
                           }
                        }
                     }
                     }
                     case 1: {
                     com.spire.presentation.packages.sprooe recoveredValue37 = com.spire.presentation.packages.sprooe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue14), (boolean)(((0 & 1) != 0)));
                     this.spr_u2031_ = recoveredValue37;
                     com.spire.presentation.packages.sprooe recoveredValue38 = ((com.spire.presentation.packages.spryce)(this)).spr_u2031_;
                     java.math.BigInteger recoveredValue39 = ((com.spire.presentation.packages.sprooe)(recoveredValue38)).spr_u2540_();
                     int recoveredValue40 = ((java.math.BigInteger)(recoveredValue39)).intValue();
                     if (recoveredValue40 < 1) {
                        java.lang.IllegalArgumentException recoveredValue44 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcty.spr_u2156__u201C_((java.lang.String)(("\u0012*-%7-?d6-8647{\"2!7 {~{*40{-5dsuujb}bmu"))))));
                        throw recoveredValue44;
                     } else {
                        com.spire.presentation.packages.sprooe recoveredValue45 = ((com.spire.presentation.packages.spryce)(this)).spr_u2031_;
                        java.math.BigInteger recoveredValue46 = ((com.spire.presentation.packages.sprooe)(recoveredValue45)).spr_u2540_();
                        int recoveredValue47 = ((java.math.BigInteger)(recoveredValue46)).intValue();
                        if (!(recoveredValue47 <= 999)) {
                           java.lang.IllegalArgumentException recoveredValue51 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcty.spr_u2156__u201C_((java.lang.String)(("\u0012*-%7-?d6-8647{\"2!7 {~{*40{-5dsuujb}bmu"))))));
                           throw recoveredValue51;
                        }
                        int recoveredValue52 = recoveredValue1 + (1);
                        int recoveredValue53 = (int)(recoveredValue52);
                        int recoveredValue54 = (int)(recoveredValue52);
                        recoveredValue1 = recoveredValue53;
                        recoveredValue2 = recoveredValue54;
                        continue looprecoveredValue3;
                     }
                     }
                     default: {
                     java.lang.IllegalArgumentException recoveredValue58 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqtp.spr_u2156__u201C_((java.lang.String)(("'7\u00188\u00020\ty\u001a8\ty\u0000,\u0003;\u000b+"))))));
                     throw recoveredValue58;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.spra recoveredValue59 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue1));
               com.spire.presentation.packages.sprooe recoveredValue60 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue59));
               this.spr_u201C_ = recoveredValue60;
               int recoveredValue61 = recoveredValue1 + (1);
               int recoveredValue62 = (int)(recoveredValue61);
               int recoveredValue63 = (int)(recoveredValue61);
               recoveredValue1 = recoveredValue62;
               recoveredValue2 = recoveredValue63;
               continue looprecoveredValue3;
            }
         }
      }
   }

   public spryce() {
      super();
      return;
   }

   public spryce(com.spire.presentation.packages.sprooe arg0, com.spire.presentation.packages.sprooe arg1, com.spire.presentation.packages.sprooe arg2) {
      super();
      this.spr_u201C_ = arg0;
      if (arg1 == null) {
         this.spr_u201D_ = arg1;
         if (arg2 == null) {
            this.spr_u2031_ = arg2;
            return;
         } else {
            java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprooe)(arg2)).spr_u2540_();
            int recoveredValue1 = ((java.math.BigInteger)(recoveredValue0)).intValue();
            if (recoveredValue1 < 1) {
               java.lang.IllegalArgumentException recoveredValue5 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqtp.spr_u2156__u201C_((java.lang.String)(("'7\u00188\u00020\ny\u00030\r+\u0001*N?\u0007<\u0002=NcN7\u0001-N0\u0000yFh@wW`Wp"))))));
               throw recoveredValue5;
            } else {
               java.math.BigInteger recoveredValue6 = ((com.spire.presentation.packages.sprooe)(arg2)).spr_u2540_();
               int recoveredValue7 = ((java.math.BigInteger)(recoveredValue6)).intValue();
               if (!(recoveredValue7 <= 999)) {
                  java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqtp.spr_u2156__u201C_((java.lang.String)(("'7\u00188\u00020\ny\u00030\r+\u0001*N?\u0007<\u0002=NcN7\u0001-N0\u0000yFh@wW`Wp"))))));
                  throw recoveredValue11;
               }
               this.spr_u2031_ = arg2;
               return;
            }
         }
      } else {
         java.math.BigInteger recoveredValue12 = ((com.spire.presentation.packages.sprooe)(arg1)).spr_u2540_();
         int recoveredValue13 = ((java.math.BigInteger)(recoveredValue12)).intValue();
         if (recoveredValue13 < 1) {
            java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcty.spr_u2156__u201C_((java.lang.String)(("\r52:(2 {)2(7-(d=->(?dad5+/d2*{ljju}b}r"))))));
            throw recoveredValue17;
         } else {
            java.math.BigInteger recoveredValue18 = ((com.spire.presentation.packages.sprooe)(arg1)).spr_u2540_();
            int recoveredValue19 = ((java.math.BigInteger)(recoveredValue18)).intValue();
            if (!(recoveredValue19 <= 999)) {
               java.lang.IllegalArgumentException recoveredValue23 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcty.spr_u2156__u201C_((java.lang.String)(("\r52:(2 {)2(7-(d=->(?dad5+/d2*{ljju}b}r"))))));
               throw recoveredValue23;
            }
            this.spr_u201D_ = arg1;
            if (arg2 == null) {
               this.spr_u2031_ = arg2;
               return;
            } else {
               java.math.BigInteger recoveredValue24 = ((com.spire.presentation.packages.sprooe)(arg2)).spr_u2540_();
               int recoveredValue25 = ((java.math.BigInteger)(recoveredValue24)).intValue();
               if (recoveredValue25 < 1) {
                  java.lang.IllegalArgumentException recoveredValue29 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqtp.spr_u2156__u201C_((java.lang.String)(("'7\u00188\u00020\ny\u00030\r+\u0001*N?\u0007<\u0002=NcN7\u0001-N0\u0000yFh@wW`Wp"))))));
                  throw recoveredValue29;
               } else {
                  java.math.BigInteger recoveredValue30 = ((com.spire.presentation.packages.sprooe)(arg2)).spr_u2540_();
                  int recoveredValue31 = ((java.math.BigInteger)(recoveredValue30)).intValue();
                  if (!(recoveredValue31 <= 999)) {
                     java.lang.IllegalArgumentException recoveredValue35 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqtp.spr_u2156__u201C_((java.lang.String)(("'7\u00188\u00020\ny\u00030\r+\u0001*N?\u0007<\u0002=NcN7\u0001-N0\u0000yFh@wW`Wp"))))));
                     throw recoveredValue35;
                  }
                  this.spr_u2031_ = arg2;
                  return;
               }
            }
         }
      }
   }
}
