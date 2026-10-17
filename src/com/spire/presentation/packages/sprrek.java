package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Map;

public class sprrek {
   public int spr_u203C_;
   public int spr_u201D_ = 0;
   private final String spr_u2031_;

   public sprrek(String s) {
      this.spr_u203C_ = 0;
      this.spr_u2031_ = s;
   }

   public java.util.Map<java.lang.String, java.lang.String> spr_u2449__u2446_() {
      java.util.HashMap recoveredValue1 = new java.util.HashMap();
      java.util.HashMap recoveredValue2 = recoveredValue1;
      java.lang.Object recoveredValue3 = null;
      java.lang.Object recoveredValue4 = null;
      java.lang.String recoveredValue5 = (java.lang.String)((java.lang.String)(recoveredValue3));
      java.lang.String recoveredValue6 = (java.lang.String)((java.lang.String)(recoveredValue4));
      com.spire.presentation.packages.sprrek recoveredValue7 = (com.spire.presentation.packages.sprrek)(this);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = ((com.spire.presentation.packages.sprrek)(recoveredValue7)).spr_u203C_;
         java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprrek)(this)).spr_u2031_;
         int recoveredValue11 = ((java.lang.String)(recoveredValue10)).length();
         if (recoveredValue9 >= recoveredValue11) {
            return (java.util.Map<java.lang.String, java.lang.String>)((java.util.Map)(recoveredValue2));
         } else {
            this.spr_u215B__u2444_();
            java.lang.String recoveredValue12 = this.spr_u257D__u2444_();
            java.lang.String recoveredValue13 = recoveredValue12;
            int recoveredValue14 = ((java.lang.String)(recoveredValue12)).length();
            if (!(recoveredValue14 != 0)) {
               java.lang.IllegalArgumentException recoveredValue18 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprneca.spr_u2156__u201C_((java.lang.String)(("(d\u001dy\u000eh\u0004r\n<\fp\u001dt\f<\u0001}\u000fy\u00012"))))));
               throw recoveredValue18;
            }
            this.spr_u215B__u2444_();
            boolean recoveredValue19 = this.spr_u2154__u2444_((char)((char)(61)));
            if (!((recoveredValue19 ? 1 : 0) != 0)) {
               java.lang.IllegalArgumentException recoveredValue23 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgyz.spr_u2156__u201C_((java.lang.String)(("5g\u0000z\u0013k\u0019q\u0017?\u0011l\u0003v\u0017qJ?W\"W"))))));
               throw recoveredValue23;
            }
            this.spr_u215B__u2444_();
            boolean recoveredValue24 = this.spr_u2154__u2444_((char)((char)(34)));
            if (!((recoveredValue24 ? 1 : 0) != 0)) {
               java.lang.IllegalArgumentException recoveredValue28 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprneca.spr_u2156__u201C_((java.lang.String)(("(d\u001dy\u000eh\u0004r\n<\u001eh\fn\u0019<\u001ci\u0002h\b&M;O;"))))));
               throw recoveredValue28;
            }
            this.spr_u251D__u2444_();
            java.lang.String recoveredValue29 = this.spr_u2529__u2444_((char)((char)(34)));
            java.lang.String recoveredValue30 = recoveredValue29;
            this.spr_u258C__u2444_((int)(1));
            java.lang.Object recoveredValue31 = ((java.util.Map)(recoveredValue2)).put((java.lang.Object)(recoveredValue13), (java.lang.Object)(recoveredValue30));
            this.spr_u215B__u2444_();
            boolean recoveredValue32 = this.spr_u2154__u2444_((char)((char)(44)));
            if (!((recoveredValue32 ? 1 : 0) != 0)) {
               return (java.util.Map<java.lang.String, java.lang.String>)((java.util.Map)(recoveredValue2));
            }
            this.spr_u251D__u2444_();
            java.lang.String recoveredValue33 = (java.lang.String)(recoveredValue13);
            java.lang.String recoveredValue34 = (java.lang.String)(recoveredValue30);
            com.spire.presentation.packages.sprrek recoveredValue35 = (com.spire.presentation.packages.sprrek)(this);
            recoveredValue5 = recoveredValue33;
            recoveredValue6 = recoveredValue34;
            recoveredValue7 = recoveredValue35;
            continue looprecoveredValue8;
         }
      }
   }

   private void spr_u215B__u2444_() {
      for(sprrek var10000 = this; var10000.spr_u203C_ < this.spr_u2031_.length() && this.spr_u2031_.charAt(this.spr_u203C_) < '!'; ++this.spr_u203C_) {
         var10000 = this;
      }

      this.spr_u201D_ = this.spr_u203C_;
   }

   private boolean spr_u2154__u2444_(char arg0) {
      if (this.spr_u203C_ < this.spr_u2031_.length() && this.spr_u2031_.charAt(this.spr_u203C_) == arg0) {
         ++this.spr_u203C_;
         return true;
      } else {
         return false;
      }
   }

   private void spr_u251D__u2444_() {
      int recoveredValue0 = this.spr_u203C_;
      this.spr_u201D_ = recoveredValue0;
      return;
   }

   private void spr_u258C__u2444_(int arg0) {
      int recoveredValue0 = this.spr_u203C_;
      int recoveredValue1 = (recoveredValue0 + arg0);
      this.spr_u203C_ = recoveredValue1;
      int recoveredValue3 = this.spr_u203C_;
      this.spr_u201D_ = recoveredValue3;
      return;
   }

   private java.lang.String spr_u2529__u2444_(char arg0) {
      com.spire.presentation.packages.sprrek recoveredValue0 = (com.spire.presentation.packages.sprrek)(this);
      looprecoveredValue1: while (true) {
         int recoveredValue2 = ((com.spire.presentation.packages.sprrek)(recoveredValue0)).spr_u203C_;
         java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprrek)(this)).spr_u2031_;
         int recoveredValue4 = ((java.lang.String)(recoveredValue3)).length();
         if (recoveredValue2 >= recoveredValue4) {
            java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprrek)(this)).spr_u2031_;
            int recoveredValue6 = ((com.spire.presentation.packages.sprrek)(this)).spr_u201D_;
            int recoveredValue7 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
            java.lang.String recoveredValue8 = ((java.lang.String)(recoveredValue5)).substring((int)(recoveredValue6), (int)(recoveredValue7));
            java.lang.String recoveredValue9 = recoveredValue8;
            int recoveredValue10 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
            ((com.spire.presentation.packages.sprrek)(this)).spr_u201D_ = recoveredValue10;
            return (java.lang.String)(recoveredValue9);
         } else {
            java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprrek)(this)).spr_u2031_;
            int recoveredValue12 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
            char recoveredValue13 = ((java.lang.String)(recoveredValue11)).charAt((int)(recoveredValue12));
            if (recoveredValue13 == arg0) {
               java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprrek)(this)).spr_u2031_;
               int recoveredValue15 = ((com.spire.presentation.packages.sprrek)(this)).spr_u201D_;
               int recoveredValue16 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
               java.lang.String recoveredValue17 = ((java.lang.String)(recoveredValue14)).substring((int)(recoveredValue15), (int)(recoveredValue16));
               java.lang.String recoveredValue18 = recoveredValue17;
               int recoveredValue19 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprrek)(this)).spr_u201D_ = recoveredValue19;
               return (java.lang.String)(recoveredValue18);
            } else {
               int recoveredValue20 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
               int recoveredValue21 = (recoveredValue20 + 1);
               ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_ = recoveredValue21;
               com.spire.presentation.packages.sprrek recoveredValue22 = (com.spire.presentation.packages.sprrek)(this);
               recoveredValue0 = recoveredValue22;
               continue looprecoveredValue1;
            }
         }
      }
   }

   private java.lang.String spr_u257D__u2444_() {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprrek)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
      char recoveredValue2 = ((java.lang.String)(recoveredValue0)).charAt((int)(recoveredValue1));
      char recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue3);
      com.spire.presentation.packages.sprrek recoveredValue5 = (com.spire.presentation.packages.sprrek)(this);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = ((com.spire.presentation.packages.sprrek)(recoveredValue5)).spr_u203C_;
         java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprrek)(this)).spr_u2031_;
         int recoveredValue9 = ((java.lang.String)(recoveredValue8)).length();
         if (recoveredValue7 >= recoveredValue9) {
            java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprrek)(this)).spr_u2031_;
            int recoveredValue11 = ((com.spire.presentation.packages.sprrek)(this)).spr_u201D_;
            int recoveredValue12 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
            java.lang.String recoveredValue13 = ((java.lang.String)(recoveredValue10)).substring((int)(recoveredValue11), (int)(recoveredValue12));
            java.lang.String recoveredValue14 = recoveredValue13;
            int recoveredValue15 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
            ((com.spire.presentation.packages.sprrek)(this)).spr_u201D_ = recoveredValue15;
            return (java.lang.String)(recoveredValue14);
         } else {
            if (recoveredValue4 < 97) {
               if (recoveredValue4 < 65) {
                  java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprrek)(this)).spr_u2031_;
                  int recoveredValue17 = ((com.spire.presentation.packages.sprrek)(this)).spr_u201D_;
                  int recoveredValue18 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
                  java.lang.String recoveredValue19 = ((java.lang.String)(recoveredValue16)).substring((int)(recoveredValue17), (int)(recoveredValue18));
                  java.lang.String recoveredValue20 = recoveredValue19;
                  int recoveredValue21 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
                  ((com.spire.presentation.packages.sprrek)(this)).spr_u201D_ = recoveredValue21;
                  return (java.lang.String)(recoveredValue20);
               } else {
                  if (recoveredValue4 > 90) {
                     java.lang.String recoveredValue22 = ((com.spire.presentation.packages.sprrek)(this)).spr_u2031_;
                     int recoveredValue23 = ((com.spire.presentation.packages.sprrek)(this)).spr_u201D_;
                     int recoveredValue24 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
                     java.lang.String recoveredValue25 = ((java.lang.String)(recoveredValue22)).substring((int)(recoveredValue23), (int)(recoveredValue24));
                     java.lang.String recoveredValue26 = recoveredValue25;
                     int recoveredValue27 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
                     ((com.spire.presentation.packages.sprrek)(this)).spr_u201D_ = recoveredValue27;
                     return (java.lang.String)(recoveredValue26);
                  } else {
                     int recoveredValue28 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
                     int recoveredValue29 = (recoveredValue28 + 1);
                     ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_ = recoveredValue29;
                     java.lang.String recoveredValue30 = ((com.spire.presentation.packages.sprrek)(this)).spr_u2031_;
                     int recoveredValue31 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
                     char recoveredValue32 = ((java.lang.String)(recoveredValue30)).charAt((int)(recoveredValue31));
                     char recoveredValue33 = recoveredValue32;
                     int recoveredValue34 = (int)(recoveredValue33);
                     com.spire.presentation.packages.sprrek recoveredValue35 = (com.spire.presentation.packages.sprrek)(this);
                     recoveredValue4 = recoveredValue34;
                     recoveredValue5 = recoveredValue35;
                     continue looprecoveredValue6;
                  }
               }
            } else {
               if (recoveredValue4 <= 122) {
                  int recoveredValue36 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
                  int recoveredValue37 = (recoveredValue36 + 1);
                  ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_ = recoveredValue37;
                  java.lang.String recoveredValue38 = ((com.spire.presentation.packages.sprrek)(this)).spr_u2031_;
                  int recoveredValue39 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
                  char recoveredValue40 = ((java.lang.String)(recoveredValue38)).charAt((int)(recoveredValue39));
                  char recoveredValue41 = recoveredValue40;
                  int recoveredValue42 = (int)(recoveredValue41);
                  com.spire.presentation.packages.sprrek recoveredValue43 = (com.spire.presentation.packages.sprrek)(this);
                  recoveredValue4 = recoveredValue42;
                  recoveredValue5 = recoveredValue43;
                  continue looprecoveredValue6;
               } else {
                  if (recoveredValue4 < 65) {
                     java.lang.String recoveredValue44 = ((com.spire.presentation.packages.sprrek)(this)).spr_u2031_;
                     int recoveredValue45 = ((com.spire.presentation.packages.sprrek)(this)).spr_u201D_;
                     int recoveredValue46 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
                     java.lang.String recoveredValue47 = ((java.lang.String)(recoveredValue44)).substring((int)(recoveredValue45), (int)(recoveredValue46));
                     java.lang.String recoveredValue48 = recoveredValue47;
                     int recoveredValue49 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
                     ((com.spire.presentation.packages.sprrek)(this)).spr_u201D_ = recoveredValue49;
                     return (java.lang.String)(recoveredValue48);
                  } else {
                     if (recoveredValue4 > 90) {
                        java.lang.String recoveredValue50 = ((com.spire.presentation.packages.sprrek)(this)).spr_u2031_;
                        int recoveredValue51 = ((com.spire.presentation.packages.sprrek)(this)).spr_u201D_;
                        int recoveredValue52 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
                        java.lang.String recoveredValue53 = ((java.lang.String)(recoveredValue50)).substring((int)(recoveredValue51), (int)(recoveredValue52));
                        java.lang.String recoveredValue54 = recoveredValue53;
                        int recoveredValue55 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
                        ((com.spire.presentation.packages.sprrek)(this)).spr_u201D_ = recoveredValue55;
                        return (java.lang.String)(recoveredValue54);
                     } else {
                        int recoveredValue56 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
                        int recoveredValue57 = (recoveredValue56 + 1);
                        ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_ = recoveredValue57;
                        java.lang.String recoveredValue58 = ((com.spire.presentation.packages.sprrek)(this)).spr_u2031_;
                        int recoveredValue59 = ((com.spire.presentation.packages.sprrek)(this)).spr_u203C_;
                        char recoveredValue60 = ((java.lang.String)(recoveredValue58)).charAt((int)(recoveredValue59));
                        char recoveredValue61 = recoveredValue60;
                        int recoveredValue62 = (int)(recoveredValue61);
                        com.spire.presentation.packages.sprrek recoveredValue63 = (com.spire.presentation.packages.sprrek)(this);
                        recoveredValue4 = recoveredValue62;
                        recoveredValue5 = recoveredValue63;
                        continue looprecoveredValue6;
                     }
                  }
               }
            }
         }
      }
   }
}
