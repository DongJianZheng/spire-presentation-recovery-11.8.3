package com.spire.presentation.packages;

import com.spire.presentation.ISlide;
import com.spire.presentation.Presentation;
import java.util.Iterator;

public class sprjas {
   private sprphja spr_u2026_;
   private sprmrn spr_u203C_;
   private spriy spr_u201D_;
   private boolean spr_u2031_;

   public void spr_u215F__u2542_/* $VF was: spr⅟╂ */(spreen spreen, sprnvr sprnvr) {
      sprxcs a = new sprxcs(sprnvr);
      a.spr_u215B__u2542_/* $VF was: spr⅛╂ */(false);
      a.spr_u2120__u2542_/* $VF was: spr℠╂ */(false);
      spruwr.spr_u2556__u2542_/* $VF was: spr╖╂ */(this.spr_u203C_, this.spr_u2026_, spreen, a, this.spr_u201D_);
   }

   public sprjas(sprmrn sprmrn, sprphja sprphja, boolean i, spriy spriy) {
      this.spr_u203C_ = sprmrn;
      this.spr_u2026_ = sprphja;
      this.spr_u2031_ = (boolean)i;
      this.spr_u201D_ = spriy;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = (2 ^ 5) << 3 ^ 4;
      int i1 = 4 << 3 ^ 5;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 3;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   public void spr_u2551__u2542_(com.spire.presentation.Presentation arg0, com.spire.presentation.ISlide arg1) throws java.lang.Exception {
      com.spire.presentation.packages.sprtyo recoveredValue1 = new com.spire.presentation.packages.sprtyo();
      com.spire.presentation.packages.sprtyo recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprtyo recoveredValue4 = new com.spire.presentation.packages.sprtyo();
      com.spire.presentation.packages.sprtyo recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprxnr recoveredValue7 = new com.spire.presentation.packages.sprxnr();
      com.spire.presentation.packages.sprxnr recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprmrn recoveredValue9 = ((com.spire.presentation.packages.sprjas)(this)).spr_u203C_;
      ((com.spire.presentation.packages.sprxnr)(recoveredValue8)).spr_u2580__u2507_((com.spire.presentation.packages.sprvjn)(recoveredValue9));
      java.lang.Integer recoveredValue10 = java.lang.Integer.valueOf((int)(1));
      com.spire.presentation.packages.sprvrx recoveredValue11 = ((com.spire.presentation.packages.sprxnr)(recoveredValue8)).spr_u2540__u2540_();
      ((com.spire.presentation.packages.sprtyo)(recoveredValue2)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue10), (java.lang.Object)(recoveredValue11));
      java.lang.Integer recoveredValue12 = java.lang.Integer.valueOf((int)(1));
      com.spire.presentation.packages.sprphja recoveredValue13 = ((com.spire.presentation.packages.sprjas)(this)).spr_u2026_;
      ((com.spire.presentation.packages.sprtyo)(recoveredValue5)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue12), (java.lang.Object)(recoveredValue13));
      this.spr_u2511__u2542_((com.spire.presentation.Presentation)(arg0), (com.spire.presentation.packages.sprtyo<java.lang.Integer, com.spire.presentation.packages.sprphja>)(recoveredValue5));
      int recoveredValue14 = 0;
      int recoveredValue15 = (int)(recoveredValue14);
      int recoveredValue16 = (int)(0);
      looprecoveredValue17: while (true) {
         int recoveredValue18 = ((com.spire.presentation.packages.sprtyo)(recoveredValue2)).size();
         if (recoveredValue16 >= recoveredValue18) {
            return;
         } else {
            com.spire.presentation.packages.sprpzja recoveredValue19 = ((com.spire.presentation.packages.sprtyo)(recoveredValue2)).spr_u2551__u00AC_();
            java.util.Iterator recoveredValue20 = ((com.spire.presentation.packages.sprpzja)(recoveredValue19)).iterator();
            java.util.Iterator recoveredValue21 = recoveredValue20;
            looprecoveredValue22: while (true) {
               boolean recoveredValue23 = ((java.util.Iterator)(recoveredValue21)).hasNext();
               if ((recoveredValue23 ? 1 : 0) == 0) {
                  int recoveredValue24 = recoveredValue15 + (1);
                  int recoveredValue25 = (int)(recoveredValue24);
                  int recoveredValue26 = (int)(recoveredValue24);
                  recoveredValue15 = recoveredValue25;
                  recoveredValue16 = recoveredValue26;
                  continue looprecoveredValue17;
               } else {
                  java.lang.Object recoveredValue27 = ((java.util.Iterator)(recoveredValue21)).next();
                  com.spire.presentation.packages.sprvrx recoveredValue28 = (com.spire.presentation.packages.sprvrx)((java.lang.Object)(recoveredValue27));
                  java.util.Iterator recoveredValue29 = ((com.spire.presentation.packages.sprvrx)(recoveredValue28)).iterator();
                  java.util.Iterator recoveredValue30 = recoveredValue29;
                  looprecoveredValue31: while (true) {
                     boolean recoveredValue32 = ((java.util.Iterator)(recoveredValue30)).hasNext();
                     if ((recoveredValue32 ? 1 : 0) == 0) {
                        continue looprecoveredValue22;
                     } else {
                        java.lang.Object recoveredValue33 = ((java.util.Iterator)(recoveredValue30)).next();
                        com.spire.presentation.packages.sprbnr recoveredValue34 = (com.spire.presentation.packages.sprbnr)((java.lang.Object)(recoveredValue33));
                        com.spire.presentation.packages.sprbnr recoveredValue35 = recoveredValue34;
                        boolean recoveredValue36 = ((java.lang.Object)(recoveredValue34) instanceof com.spire.presentation.packages.sprxir);
                        if ((recoveredValue36 ? 1 : 0) == 0) {
                           boolean recoveredValue37 = ((java.lang.Object)(recoveredValue35) instanceof com.spire.presentation.packages.sprmmr);
                           if ((recoveredValue37 ? 1 : 0) == 0) {
                              boolean recoveredValue38 = ((java.lang.Object)(recoveredValue35) instanceof com.spire.presentation.packages.sprtnr);
                              if ((recoveredValue38 ? 1 : 0) == 0) {
                                 continue looprecoveredValue31;
                              } else {
                                 com.spire.presentation.packages.sprtnr recoveredValue39 = (com.spire.presentation.packages.sprtnr)((java.lang.Object)(recoveredValue35));
                                 int recoveredValue40 = (recoveredValue15 + 1);
                                 java.lang.Integer recoveredValue41 = java.lang.Integer.valueOf((int)(recoveredValue40));
                                 java.lang.Object recoveredValue42 = ((com.spire.presentation.packages.sprtyo)(recoveredValue5)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue41));
                                 com.spire.presentation.packages.sprphja recoveredValue43 = (com.spire.presentation.packages.sprphja)((java.lang.Object)(recoveredValue42));
                                 this.spr_u2545__u2542_((com.spire.presentation.packages.sprtnr)(recoveredValue39), (com.spire.presentation.ISlide)(arg1), (com.spire.presentation.packages.sprphja)(recoveredValue43));
                                 continue looprecoveredValue31;
                              }
                           } else {
                              com.spire.presentation.packages.sprmmr recoveredValue44 = (com.spire.presentation.packages.sprmmr)((java.lang.Object)(recoveredValue35));
                              this.spr_u244A__u2542_((com.spire.presentation.packages.sprmmr)(recoveredValue44), (com.spire.presentation.ISlide)(arg1));
                              continue looprecoveredValue31;
                           }
                        } else {
                           com.spire.presentation.packages.sprxir recoveredValue45 = (com.spire.presentation.packages.sprxir)((java.lang.Object)(recoveredValue35));
                           int recoveredValue46 = (recoveredValue15 + 1);
                           java.lang.Integer recoveredValue47 = java.lang.Integer.valueOf((int)(recoveredValue46));
                           java.lang.Object recoveredValue48 = ((com.spire.presentation.packages.sprtyo)(recoveredValue5)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue47));
                           com.spire.presentation.packages.sprphja recoveredValue49 = (com.spire.presentation.packages.sprphja)((java.lang.Object)(recoveredValue48));
                           this.spr_uFE34__u2542_((com.spire.presentation.packages.sprxir)(recoveredValue45), (com.spire.presentation.ISlide)(arg1), (com.spire.presentation.packages.sprphja)(recoveredValue49));
                           continue looprecoveredValue31;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u244A__u2542_(com.spire.presentation.packages.sprmmr arg0, com.spire.presentation.ISlide arg1) throws java.lang.Exception {
      com.spire.presentation.packages.sprvrx recoveredValue1 = new com.spire.presentation.packages.sprvrx();
      com.spire.presentation.packages.sprvrx recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue4 = new com.spire.presentation.packages.sprvrx();
      com.spire.presentation.packages.sprvrx recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = ((com.spire.presentation.packages.sprmmr)(arg0)).spr_u2526__u2541_();
      if ((recoveredValue6 ? 1 : 0) == 0) {
         boolean recoveredValue7 = ((com.spire.presentation.packages.sprvrx)(recoveredValue5)).add((java.lang.Object)(arg0));
         this.spr_u21C7__u2542_((com.spire.presentation.packages.sprvrx)(recoveredValue2), (com.spire.presentation.ISlide)(arg1));
         this.spr_u21C7__u2542_((com.spire.presentation.packages.sprvrx)(recoveredValue5), (com.spire.presentation.ISlide)(arg1));
         return;
      } else {
         boolean recoveredValue8 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).add((java.lang.Object)(arg0));
         this.spr_u21C7__u2542_((com.spire.presentation.packages.sprvrx)(recoveredValue2), (com.spire.presentation.ISlide)(arg1));
         this.spr_u21C7__u2542_((com.spire.presentation.packages.sprvrx)(recoveredValue5), (com.spire.presentation.ISlide)(arg1));
         return;
      }
   }

   private void spr_u2511__u2542_(com.spire.presentation.Presentation arg0, com.spire.presentation.packages.sprtyo<java.lang.Integer, com.spire.presentation.packages.sprphja> arg1) {
      float recoveredValue0 = 960.0F;
      float recoveredValue1 = 540.0F;
      java.util.Iterator recoveredValue2 = ((com.spire.presentation.packages.sprtyo)(arg1)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      float recoveredValue4 = (float)(recoveredValue0);
      float recoveredValue5 = (float)(recoveredValue1);
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue3)).hasNext();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprrbca recoveredValue8 = ((com.spire.presentation._Presentation)(arg0)).spr_u2031_;
            com.spire.presentation.SlideSize recoveredValue9 = ((com.spire.presentation.packages.sprrbca)(recoveredValue8)).spr_u2539__u2589_();
            com.spire.presentation.SlideSizeType recoveredValue10 = com.spire.presentation.SlideSizeType.CUSTOM;
            ((com.spire.presentation.SlideSize)(recoveredValue9)).setType((com.spire.presentation.SlideSizeType)(recoveredValue10));
            com.spire.presentation.packages.sprrbca recoveredValue11 = ((com.spire.presentation._Presentation)(arg0)).spr_u2031_;
            com.spire.presentation.SlideSize recoveredValue12 = ((com.spire.presentation.packages.sprrbca)(recoveredValue11)).spr_u2539__u2589_();
            com.spire.presentation.packages.sprphja recoveredValue14 = new com.spire.presentation.packages.sprphja((float)(recoveredValue4), (float)(recoveredValue5));
            ((com.spire.presentation.SlideSize)(recoveredValue12)).spr_u232B__u2509_((com.spire.presentation.packages.sprphja)(recoveredValue14));
            return;
         } else {
            java.lang.Object recoveredValue15 = ((java.util.Iterator)(recoveredValue3)).next();
            com.spire.presentation.packages.sprueka recoveredValue16 = (com.spire.presentation.packages.sprueka)(recoveredValue15);
            com.spire.presentation.packages.sprueka recoveredValue17 = recoveredValue16;
            java.lang.Object recoveredValue18 = ((com.spire.presentation.packages.sprueka)(recoveredValue16)).spr_u2540_();
            com.spire.presentation.packages.sprphja recoveredValue19 = (com.spire.presentation.packages.sprphja)(recoveredValue18);
            float recoveredValue20 = ((com.spire.presentation.packages.sprphja)(recoveredValue19)).spr_u222B__u00AC_();
            int recoveredValue21 = (recoveredValue20 > recoveredValue4 ? 1 : recoveredValue20 == recoveredValue4 ? 0 : -1);
            if (recoveredValue21 < 0) {
               java.lang.Object recoveredValue22 = ((com.spire.presentation.packages.sprueka)(recoveredValue17)).spr_u2540_();
               com.spire.presentation.packages.sprphja recoveredValue23 = (com.spire.presentation.packages.sprphja)(recoveredValue22);
               float recoveredValue24 = ((com.spire.presentation.packages.sprphja)(recoveredValue23)).spr_u2525__uFEFF__u2014_();
               int recoveredValue25 = (recoveredValue24 > recoveredValue5 ? 1 : recoveredValue24 == recoveredValue5 ? 0 : -1);
               if (recoveredValue25 < 0) {
                  float recoveredValue26 = (float)(recoveredValue4);
                  float recoveredValue27 = (float)(recoveredValue5);
                  recoveredValue4 = recoveredValue26;
                  recoveredValue5 = recoveredValue27;
                  continue looprecoveredValue6;
               } else {
                  java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.sprueka)(recoveredValue17)).spr_u2540_();
                  com.spire.presentation.packages.sprphja recoveredValue29 = (com.spire.presentation.packages.sprphja)(recoveredValue28);
                  float recoveredValue30 = ((com.spire.presentation.packages.sprphja)(recoveredValue29)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue31 = recoveredValue30;
                  float recoveredValue32 = (float)(recoveredValue4);
                  float recoveredValue33 = (float)(recoveredValue31);
                  recoveredValue4 = recoveredValue32;
                  recoveredValue5 = recoveredValue33;
                  continue looprecoveredValue6;
               }
            } else {
               java.lang.Object recoveredValue34 = ((com.spire.presentation.packages.sprueka)(recoveredValue17)).spr_u2540_();
               com.spire.presentation.packages.sprphja recoveredValue35 = (com.spire.presentation.packages.sprphja)(recoveredValue34);
               float recoveredValue36 = ((com.spire.presentation.packages.sprphja)(recoveredValue35)).spr_u222B__u00AC_();
               float recoveredValue37 = recoveredValue36;
               java.lang.Object recoveredValue38 = ((com.spire.presentation.packages.sprueka)(recoveredValue17)).spr_u2540_();
               com.spire.presentation.packages.sprphja recoveredValue39 = (com.spire.presentation.packages.sprphja)(recoveredValue38);
               float recoveredValue40 = ((com.spire.presentation.packages.sprphja)(recoveredValue39)).spr_u2525__uFEFF__u2014_();
               int recoveredValue41 = (recoveredValue40 > recoveredValue5 ? 1 : recoveredValue40 == recoveredValue5 ? 0 : -1);
               if (recoveredValue41 < 0) {
                  float recoveredValue42 = (float)(recoveredValue37);
                  float recoveredValue43 = (float)(recoveredValue5);
                  recoveredValue4 = recoveredValue42;
                  recoveredValue5 = recoveredValue43;
                  continue looprecoveredValue6;
               } else {
                  java.lang.Object recoveredValue44 = ((com.spire.presentation.packages.sprueka)(recoveredValue17)).spr_u2540_();
                  com.spire.presentation.packages.sprphja recoveredValue45 = (com.spire.presentation.packages.sprphja)(recoveredValue44);
                  float recoveredValue46 = ((com.spire.presentation.packages.sprphja)(recoveredValue45)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue47 = recoveredValue46;
                  float recoveredValue48 = (float)(recoveredValue37);
                  float recoveredValue49 = (float)(recoveredValue47);
                  recoveredValue4 = recoveredValue48;
                  recoveredValue5 = recoveredValue49;
                  continue looprecoveredValue6;
               }
            }
         }
      }
   }

   private void spr_u2545__u2542_(com.spire.presentation.packages.sprtnr arg0, com.spire.presentation.ISlide arg1, com.spire.presentation.packages.sprphja arg2) throws com.spire.presentation.DocumentEditException, com.spire.presentation.AppException {
      java.lang.Object recoveredValue0 = null;
      float recoveredValue1 = 0.0F;
      float recoveredValue2 = 0.0F;
      com.spire.presentation.packages.sprgeja recoveredValue19 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)((new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprtnr)(arg0)).spr_u2505__u2509_()))).spr_u2546__uFEFF__u2014_())), (float)((((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprtnr)(arg0)).spr_u2505__u2509_()))).spr_u3181_()) - (((com.spire.presentation.packages.sprphja)((((com.spire.presentation.packages.sprtnr)(arg0)).spr_u252F__u2013_()))).spr_u2525__uFEFF__u2014_()))))))), (com.spire.presentation.packages.sprphja)((new com.spire.presentation.packages.sprphja((float)((((com.spire.presentation.packages.sprphja)((((com.spire.presentation.packages.sprtnr)(arg0)).spr_u252F__u2013_()))).spr_u222B__u00AC_())), (float)((((com.spire.presentation.packages.sprphja)((((com.spire.presentation.packages.sprtnr)(arg0)).spr_u252F__u2013_()))).spr_u2525__uFEFF__u2014_()))))));
      com.spire.presentation.packages.sprgeja recoveredValue20 = recoveredValue19;
      float recoveredValue21 = ((com.spire.presentation.packages.sprtnr)(arg0)).spr_u250C__u00B6_();
      int recoveredValue22 = (recoveredValue21 > 0.0F ? 1 : recoveredValue21 == 0.0F ? 0 : -1);
      float recoveredValue62;
      float recoveredValue63;
      joinrecoveredValue23: {
if (recoveredValue22 == 0) {
         recoveredValue62 = (float)(recoveredValue1);
recoveredValue63 = (float)(recoveredValue2);
         break joinrecoveredValue23;
      } else {
         com.spire.presentation.packages.sprsuja recoveredValue38 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprtnr)(arg0)).spr_u2505__u2509_()))).spr_u2546__uFEFF__u2014_()) + (((((com.spire.presentation.packages.sprphja)((((com.spire.presentation.packages.sprtnr)(arg0)).spr_u252F__u2013_()))).spr_u222B__u00AC_()) / 2.0F))))), (float)((((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprtnr)(arg0)).spr_u2505__u2509_()))).spr_u3181_()) + (((((com.spire.presentation.packages.sprphja)((((com.spire.presentation.packages.sprtnr)(arg0)).spr_u252F__u2013_()))).spr_u2525__uFEFF__u2014_()) / 2.0F))))));
         com.spire.presentation.packages.sprsuja recoveredValue39 = recoveredValue38;
         com.spire.presentation.packages.sprsuja recoveredValue48 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprtnr)(arg0)).spr_u2505__u2509_()))).spr_u2546__uFEFF__u2014_())), (float)((((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprtnr)(arg0)).spr_u2505__u2509_()))).spr_u3181_()) + (((com.spire.presentation.packages.sprphja)((((com.spire.presentation.packages.sprtnr)(arg0)).spr_u252F__u2013_()))).spr_u2525__uFEFF__u2014_())))));
         com.spire.presentation.packages.sprsuja recoveredValue49 = recoveredValue48;
         float recoveredValue50 = ((com.spire.presentation.packages.sprtnr)(arg0)).spr_u250C__u00B6_();
         com.spire.presentation.packages.sprsuja recoveredValue51 = this.spr_u25A9__u2542_((com.spire.presentation.packages.sprsuja)(recoveredValue49), (com.spire.presentation.packages.sprsuja)(recoveredValue39), (float)(recoveredValue50));
         com.spire.presentation.packages.sprsuja recoveredValue52 = recoveredValue51;
         float recoveredValue53 = ((com.spire.presentation.packages.sprsuja)(recoveredValue49)).spr_u2546__uFEFF__u2014_();
         float recoveredValue54 = ((com.spire.presentation.packages.sprsuja)(recoveredValue52)).spr_u2546__uFEFF__u2014_();
         float recoveredValue55 = (recoveredValue53 - recoveredValue54);
         float recoveredValue56 = recoveredValue55;
         float recoveredValue57 = ((com.spire.presentation.packages.sprsuja)(recoveredValue49)).spr_u3181_();
         float recoveredValue58 = ((com.spire.presentation.packages.sprsuja)(recoveredValue52)).spr_u3181_();
         float recoveredValue59 = (recoveredValue57 - recoveredValue58);
         float recoveredValue60 = recoveredValue59;
         recoveredValue62 = (float)(recoveredValue56);
recoveredValue63 = (float)(recoveredValue60);
         break joinrecoveredValue23;
      }
      }
      com.spire.presentation.IAutoShape recoveredValue64 = (com.spire.presentation.IAutoShape)((com.spire.presentation.IAutoShape)(recoveredValue0));
      com.spire.presentation.IAutoShape recoveredValue96;
      tryExitrecoveredValue65: {
try {
         com.spire.presentation.ShapeCollection recoveredValue66 = ((com.spire.presentation.ISlide)(arg1)).getShapes();
         com.spire.presentation.ShapeType recoveredValue67 = com.spire.presentation.ShapeType.RECTANGLE;
         com.spire.presentation.IAutoShape recoveredValue68 = ((com.spire.presentation.ShapeCollection)(recoveredValue66)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue67), (com.spire.presentation.packages.sprgeja)(recoveredValue20));
         com.spire.presentation.IAutoShape recoveredValue69 = recoveredValue68;
         recoveredValue64 = (com.spire.presentation.IAutoShape)(recoveredValue69);
         float recoveredValue70 = ((com.spire.presentation.packages.sprtnr)(arg0)).spr_u3004__u2013_();
         int recoveredValue71 = java.lang.Math.round((float)(recoveredValue70));
         if (recoveredValue71 < 60) {
            float recoveredValue72 = ((com.spire.presentation.packages.sprtnr)(arg0)).spr_u250C__u00B6_();
            ((com.spire.presentation.IAutoShape)(recoveredValue69)).setRotation((float)(recoveredValue72));
            float recoveredValue73 = ((com.spire.presentation.IAutoShape)(recoveredValue69)).getLeft();
            float recoveredValue74 = (recoveredValue73 + recoveredValue62);
            double recoveredValue75 = (double)(recoveredValue74);
            ((com.spire.presentation.IAutoShape)(recoveredValue69)).setLeft((double)(recoveredValue75));
            float recoveredValue76 = ((com.spire.presentation.IAutoShape)(recoveredValue69)).getTop();
            float recoveredValue77 = (recoveredValue76 + recoveredValue63);
            double recoveredValue78 = (double)(recoveredValue77);
            ((com.spire.presentation.IAutoShape)(recoveredValue69)).setTop((double)(recoveredValue78));
            recoveredValue96 = (com.spire.presentation.IAutoShape)(recoveredValue69);
            break tryExitrecoveredValue65;
         } else {
            float recoveredValue80 = ((com.spire.presentation.IAutoShape)(recoveredValue69)).getTop();
            float recoveredValue81 = ((com.spire.presentation.packages.sprtnr)(arg0)).spr_u252E__u2540_();
            float recoveredValue82 = (recoveredValue80 + recoveredValue81);
            float recoveredValue83 = (recoveredValue82 + 3.0F);
            double recoveredValue84 = (double)(recoveredValue83);
            ((com.spire.presentation.IAutoShape)(recoveredValue69)).setTop((double)(recoveredValue84));
            float recoveredValue85 = ((com.spire.presentation.packages.sprtnr)(arg0)).spr_u250C__u00B6_();
            ((com.spire.presentation.IAutoShape)(recoveredValue69)).setRotation((float)(recoveredValue85));
            float recoveredValue86 = ((com.spire.presentation.IAutoShape)(recoveredValue69)).getLeft();
            float recoveredValue87 = (recoveredValue86 + recoveredValue62);
            double recoveredValue88 = (double)(recoveredValue87);
            ((com.spire.presentation.IAutoShape)(recoveredValue69)).setLeft((double)(recoveredValue88));
            float recoveredValue89 = ((com.spire.presentation.IAutoShape)(recoveredValue69)).getTop();
            float recoveredValue90 = (recoveredValue89 + recoveredValue63);
            double recoveredValue91 = (double)(recoveredValue90);
            ((com.spire.presentation.IAutoShape)(recoveredValue69)).setTop((double)(recoveredValue91));
            recoveredValue96 = (com.spire.presentation.IAutoShape)(recoveredValue69);
            break tryExitrecoveredValue65;
         }
      } catch (java.lang.Exception recoveredValue93) {
         com.spire.presentation.IAutoShape recoveredValue94 = recoveredValue64;
         java.lang.String recoveredValue95 = ((com.spire.presentation.packages.sprtnr)(arg0)).spr_u2523__u00AC_();
         this.spr_u25A6__u2541_((com.spire.presentation.IAutoShape)(recoveredValue94), (com.spire.presentation.packages.sprtnr)(arg0), (java.lang.String)(recoveredValue95));
         return;
      }
      }
      java.lang.String recoveredValue97 = ((com.spire.presentation.packages.sprtnr)(arg0)).spr_u2523__u00AC_();
      this.spr_u25A6__u2541_((com.spire.presentation.IAutoShape)(recoveredValue96), (com.spire.presentation.packages.sprtnr)(arg0), (java.lang.String)(recoveredValue97));
      return;
   }

   private com.spire.presentation.packages.sprsuja spr_u25A9__u2542_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1, float arg2) {
      double recoveredValue0 = (double)(arg2);
      double recoveredValue1 = (recoveredValue0 * 3.141592653589793D);
      double recoveredValue2 = (recoveredValue1 / 180.0D);
      float recoveredValue3 = (float)(recoveredValue2);
      float recoveredValue4 = recoveredValue3;
      float recoveredValue5 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue6 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue7 = (recoveredValue5 - recoveredValue6);
      float recoveredValue8 = recoveredValue7;
      float recoveredValue9 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue10 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue11 = (recoveredValue9 - recoveredValue10);
      float recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprsuja recoveredValue36 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_()) + ((((recoveredValue8 * ((float)((java.lang.Math.cos((double)(((double)(recoveredValue4))))))))) - ((recoveredValue12 * ((float)((java.lang.Math.sin((double)(((double)(recoveredValue4)))))))))))))), (float)((((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_()) + ((((recoveredValue8 * ((float)((java.lang.Math.sin((double)(((double)(recoveredValue4))))))))) + ((recoveredValue12 * ((float)((java.lang.Math.cos((double)(((double)(recoveredValue4)))))))))))))));
      return (com.spire.presentation.packages.sprsuja)(recoveredValue36);
   }

   private void spr_u25A6__u2541_(com.spire.presentation.IAutoShape arg0, com.spire.presentation.packages.sprtnr arg1, java.lang.String arg2) throws com.spire.presentation.AppException, com.spire.presentation.DocumentEditException {
      com.spire.presentation.drawing.FillFormat recoveredValue0 = ((com.spire.presentation.IAutoShape)(arg0)).getFill();
      com.spire.presentation.drawing.FillFormatType recoveredValue1 = com.spire.presentation.drawing.FillFormatType.NONE;
      ((com.spire.presentation.drawing.FillFormat)(recoveredValue0)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1));
      com.spire.presentation.ShapeStyleEx recoveredValue2 = ((com.spire.presentation.IAutoShape)(arg0)).getShapeStyle();
      com.spire.presentation.drawing.ColorFormat recoveredValue3 = ((com.spire.presentation.ShapeStyleEx)(recoveredValue2)).getLineColor();
      com.spire.presentation.packages.sprmqja recoveredValue4 = com.spire.presentation.packages.sprmqja.spr_u2031_;
      ((com.spire.presentation.drawing.ColorFormat)(recoveredValue3)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue4));
      com.spire.presentation.ITextFrameProperties recoveredValue5 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
      ((com.spire.presentation.ITextFrameProperties)(recoveredValue5)).setMarginLeft((double)(0.0D));
      com.spire.presentation.ITextFrameProperties recoveredValue6 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
      ((com.spire.presentation.ITextFrameProperties)(recoveredValue6)).setMarginBottom((double)(0.0D));
      com.spire.presentation.ITextFrameProperties recoveredValue7 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
      com.spire.presentation.collections.ParagraphCollection recoveredValue8 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue7)).getParagraphs();
      com.spire.presentation.ParagraphEx recoveredValue9 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue8)).get((int)(0));
      com.spire.presentation.TextAlignmentType recoveredValue10 = com.spire.presentation.TextAlignmentType.LEFT;
      ((com.spire.presentation.ParagraphEx)(recoveredValue9)).setAlignment((com.spire.presentation.TextAlignmentType)(recoveredValue10));
      com.spire.presentation.ITextFrameProperties recoveredValue11 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
      ((com.spire.presentation.ITextFrameProperties)(recoveredValue11)).setText((java.lang.String)(arg2));
      com.spire.presentation.ITextFrameProperties recoveredValue12 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
      ((com.spire.presentation.ITextFrameProperties)(recoveredValue12)).setWordWrap((boolean)(((0 & 1) != 0)));
      int recoveredValue13 = 0;
      java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprtnr)(arg1)).spr_u2523__u00AC_();
      char[] recoveredValue15 = ((java.lang.String)(recoveredValue14)).toCharArray();
      char[] recoveredValue16 = recoveredValue15;
      int recoveredValue17 = recoveredValue15.length;
      int recoveredValue18 = recoveredValue17;
      int recoveredValue19 = 0;
      int recoveredValue20 = (int)(recoveredValue13);
      int recoveredValue21 = (int)(recoveredValue19);
      int recoveredValue22 = (int)(0);
      looprecoveredValue23: while (true) {
         if (recoveredValue22 >= recoveredValue18) {
            joinrecoveredValue24: {
      if (recoveredValue20 == 0) {
               com.spire.presentation.ITextFrameProperties recoveredValue25 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
               com.spire.presentation.collections.ParagraphCollection recoveredValue26 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue25)).getParagraphs();
               com.spire.presentation.ParagraphEx recoveredValue27 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue26)).get((int)(0));
               com.spire.presentation.collections.TextRangeCollection recoveredValue28 = ((com.spire.presentation.ParagraphEx)(recoveredValue27)).getTextRanges();
               com.spire.presentation.PortionEx recoveredValue29 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue28)).get((int)(0));
               com.spire.presentation.TextFont recoveredValue32 = new com.spire.presentation.TextFont((java.lang.String)((((com.spire.presentation.packages.sprtnr)(arg1)).spr_u215A__u00A9_())));
               ((com.spire.presentation.PortionEx)(recoveredValue29)).setLatinFont((com.spire.presentation.TextFont)(recoveredValue32));
               
               break joinrecoveredValue24;
            } else {
               com.spire.presentation.ITextFrameProperties recoveredValue34 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
               com.spire.presentation.collections.ParagraphCollection recoveredValue35 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue34)).getParagraphs();
               com.spire.presentation.ParagraphEx recoveredValue36 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue35)).get((int)(0));
               com.spire.presentation.collections.TextRangeCollection recoveredValue37 = ((com.spire.presentation.ParagraphEx)(recoveredValue36)).getTextRanges();
               com.spire.presentation.PortionEx recoveredValue38 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue37)).get((int)(0));
               java.lang.String recoveredValue39 = "om8F[";
               java.lang.String recoveredValue40 = com.spire.presentation.packages.sprpnn.spr_u2156__u201C_((java.lang.String)(recoveredValue39));
               ((com.spire.presentation.PortionEx)(recoveredValue38)).setLanguage((java.lang.String)(recoveredValue40));
               com.spire.presentation.ITextFrameProperties recoveredValue41 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
               com.spire.presentation.collections.ParagraphCollection recoveredValue42 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue41)).getParagraphs();
               com.spire.presentation.ParagraphEx recoveredValue43 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue42)).get((int)(0));
               com.spire.presentation.collections.TextRangeCollection recoveredValue44 = ((com.spire.presentation.ParagraphEx)(recoveredValue43)).getTextRanges();
               com.spire.presentation.PortionEx recoveredValue45 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue44)).get((int)(0));
               com.spire.presentation.TextFont recoveredValue48 = new com.spire.presentation.TextFont((java.lang.String)((((com.spire.presentation.packages.sprtnr)(arg1)).spr_u215A__u00A9_())));
               ((com.spire.presentation.PortionEx)(recoveredValue45)).setEastAsianFont((com.spire.presentation.TextFont)(recoveredValue48));
               
               break joinrecoveredValue24;
            }
            }
            com.spire.presentation.ITextFrameProperties recoveredValue50 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
            com.spire.presentation.collections.ParagraphCollection recoveredValue51 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue50)).getParagraphs();
            com.spire.presentation.ParagraphEx recoveredValue52 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue51)).get((int)(0));
            com.spire.presentation.collections.TextRangeCollection recoveredValue53 = ((com.spire.presentation.ParagraphEx)(recoveredValue52)).getTextRanges();
            com.spire.presentation.PortionEx recoveredValue54 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue53)).get((int)(0));
            float recoveredValue55 = ((com.spire.presentation.packages.sprtnr)(arg1)).spr_u3004__u2013_();
            ((com.spire.presentation.PortionEx)(recoveredValue54)).setFontHeight((float)(recoveredValue55));
            com.spire.presentation.ITextFrameProperties recoveredValue56 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
            com.spire.presentation.collections.ParagraphCollection recoveredValue57 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue56)).getParagraphs();
            com.spire.presentation.ParagraphEx recoveredValue58 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue57)).get((int)(0));
            com.spire.presentation.collections.TextRangeCollection recoveredValue59 = ((com.spire.presentation.ParagraphEx)(recoveredValue58)).getTextRanges();
            com.spire.presentation.PortionEx recoveredValue60 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue59)).get((int)(0));
            com.spire.presentation.drawing.FillFormat recoveredValue61 = ((com.spire.presentation.PortionEx)(recoveredValue60)).getFill();
            com.spire.presentation.drawing.FillFormatType recoveredValue62 = com.spire.presentation.drawing.FillFormatType.SOLID;
            ((com.spire.presentation.drawing.FillFormat)(recoveredValue61)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue62));
            com.spire.presentation.ITextFrameProperties recoveredValue63 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
            com.spire.presentation.collections.ParagraphCollection recoveredValue64 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue63)).getParagraphs();
            com.spire.presentation.ParagraphEx recoveredValue65 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue64)).get((int)(0));
            com.spire.presentation.collections.TextRangeCollection recoveredValue66 = ((com.spire.presentation.ParagraphEx)(recoveredValue65)).getTextRanges();
            com.spire.presentation.PortionEx recoveredValue67 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue66)).get((int)(0));
            com.spire.presentation.drawing.FillFormat recoveredValue68 = ((com.spire.presentation.PortionEx)(recoveredValue67)).getFill();
            com.spire.presentation.drawing.ColorFormat recoveredValue69 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue68)).getSolidColor();
            com.spire.presentation.packages.sprmqja recoveredValue70 = ((com.spire.presentation.packages.sprtnr)(arg1)).spr_u224C__u00B6_();
            ((com.spire.presentation.drawing.ColorFormat)(recoveredValue69)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue70));
            int recoveredValue71 = ((com.spire.presentation.packages.sprtnr)(arg1)).spr_u2156__u00AE_();
            joinrecoveredValue72: {
      if (recoveredValue71 != 1) {
               
               break joinrecoveredValue72;
            } else {
               com.spire.presentation.ITextFrameProperties recoveredValue74 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
               com.spire.presentation.collections.ParagraphCollection recoveredValue75 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue74)).getParagraphs();
               com.spire.presentation.ParagraphEx recoveredValue76 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue75)).get((int)(0));
               com.spire.presentation.collections.TextRangeCollection recoveredValue77 = ((com.spire.presentation.ParagraphEx)(recoveredValue76)).getTextRanges();
               com.spire.presentation.PortionEx recoveredValue78 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue77)).get((int)(0));
               com.spire.presentation.PortionFormatEx recoveredValue79 = ((com.spire.presentation.PortionEx)(recoveredValue78)).getFormat();
               com.spire.presentation.TriState recoveredValue80 = com.spire.presentation.TriState.TRUE;
               ((com.spire.presentation.PortionFormatEx)(recoveredValue79)).isBold((com.spire.presentation.TriState)(recoveredValue80));
               
               break joinrecoveredValue72;
            }
            }
            int recoveredValue82 = ((com.spire.presentation.packages.sprtnr)(arg1)).spr_u2156__u00AE_();
            joinrecoveredValue83: {
      if (recoveredValue82 != 2) {
               
               break joinrecoveredValue83;
            } else {
               com.spire.presentation.ITextFrameProperties recoveredValue85 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
               com.spire.presentation.collections.ParagraphCollection recoveredValue86 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue85)).getParagraphs();
               com.spire.presentation.ParagraphEx recoveredValue87 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue86)).get((int)(0));
               com.spire.presentation.collections.TextRangeCollection recoveredValue88 = ((com.spire.presentation.ParagraphEx)(recoveredValue87)).getTextRanges();
               com.spire.presentation.PortionEx recoveredValue89 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue88)).get((int)(0));
               com.spire.presentation.PortionFormatEx recoveredValue90 = ((com.spire.presentation.PortionEx)(recoveredValue89)).getFormat();
               com.spire.presentation.TriState recoveredValue91 = com.spire.presentation.TriState.TRUE;
               ((com.spire.presentation.PortionFormatEx)(recoveredValue90)).isItalic((com.spire.presentation.TriState)(recoveredValue91));
               
               break joinrecoveredValue83;
            }
            }
            return;
         } else {
            char recoveredValue93 = recoveredValue16[recoveredValue21];
            boolean recoveredValue94 = this.spr_u258F__u2542_((char)(recoveredValue93));
            if ((recoveredValue94 ? 1 : 0) == 0) {
               int recoveredValue95 = recoveredValue21 + (1);
               int recoveredValue96 = (int)(recoveredValue20);
               int recoveredValue97 = (int)(recoveredValue95);
               int recoveredValue98 = (int)(recoveredValue95);
               recoveredValue20 = recoveredValue96;
               recoveredValue21 = recoveredValue97;
               recoveredValue22 = recoveredValue98;
               continue looprecoveredValue23;
            } else {
               int recoveredValue99 = 1;
               joinrecoveredValue100: {
         if (1 == 0) {
                  com.spire.presentation.ITextFrameProperties recoveredValue101 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
                  com.spire.presentation.collections.ParagraphCollection recoveredValue102 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue101)).getParagraphs();
                  com.spire.presentation.ParagraphEx recoveredValue103 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue102)).get((int)(0));
                  com.spire.presentation.collections.TextRangeCollection recoveredValue104 = ((com.spire.presentation.ParagraphEx)(recoveredValue103)).getTextRanges();
                  com.spire.presentation.PortionEx recoveredValue105 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue104)).get((int)(0));
                  com.spire.presentation.TextFont recoveredValue108 = new com.spire.presentation.TextFont((java.lang.String)((((com.spire.presentation.packages.sprtnr)(arg1)).spr_u215A__u00A9_())));
                  ((com.spire.presentation.PortionEx)(recoveredValue105)).setLatinFont((com.spire.presentation.TextFont)(recoveredValue108));
                  
                  break joinrecoveredValue100;
               } else {
                  com.spire.presentation.ITextFrameProperties recoveredValue110 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
                  com.spire.presentation.collections.ParagraphCollection recoveredValue111 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue110)).getParagraphs();
                  com.spire.presentation.ParagraphEx recoveredValue112 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue111)).get((int)(0));
                  com.spire.presentation.collections.TextRangeCollection recoveredValue113 = ((com.spire.presentation.ParagraphEx)(recoveredValue112)).getTextRanges();
                  com.spire.presentation.PortionEx recoveredValue114 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue113)).get((int)(0));
                  java.lang.String recoveredValue115 = "om8F[";
                  java.lang.String recoveredValue116 = com.spire.presentation.packages.sprpnn.spr_u2156__u201C_((java.lang.String)(recoveredValue115));
                  ((com.spire.presentation.PortionEx)(recoveredValue114)).setLanguage((java.lang.String)(recoveredValue116));
                  com.spire.presentation.ITextFrameProperties recoveredValue117 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
                  com.spire.presentation.collections.ParagraphCollection recoveredValue118 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue117)).getParagraphs();
                  com.spire.presentation.ParagraphEx recoveredValue119 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue118)).get((int)(0));
                  com.spire.presentation.collections.TextRangeCollection recoveredValue120 = ((com.spire.presentation.ParagraphEx)(recoveredValue119)).getTextRanges();
                  com.spire.presentation.PortionEx recoveredValue121 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue120)).get((int)(0));
                  com.spire.presentation.TextFont recoveredValue124 = new com.spire.presentation.TextFont((java.lang.String)((((com.spire.presentation.packages.sprtnr)(arg1)).spr_u215A__u00A9_())));
                  ((com.spire.presentation.PortionEx)(recoveredValue121)).setEastAsianFont((com.spire.presentation.TextFont)(recoveredValue124));
                  
                  break joinrecoveredValue100;
               }
               }
               com.spire.presentation.ITextFrameProperties recoveredValue126 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
               com.spire.presentation.collections.ParagraphCollection recoveredValue127 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue126)).getParagraphs();
               com.spire.presentation.ParagraphEx recoveredValue128 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue127)).get((int)(0));
               com.spire.presentation.collections.TextRangeCollection recoveredValue129 = ((com.spire.presentation.ParagraphEx)(recoveredValue128)).getTextRanges();
               com.spire.presentation.PortionEx recoveredValue130 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue129)).get((int)(0));
               float recoveredValue131 = ((com.spire.presentation.packages.sprtnr)(arg1)).spr_u3004__u2013_();
               ((com.spire.presentation.PortionEx)(recoveredValue130)).setFontHeight((float)(recoveredValue131));
               com.spire.presentation.ITextFrameProperties recoveredValue132 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
               com.spire.presentation.collections.ParagraphCollection recoveredValue133 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue132)).getParagraphs();
               com.spire.presentation.ParagraphEx recoveredValue134 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue133)).get((int)(0));
               com.spire.presentation.collections.TextRangeCollection recoveredValue135 = ((com.spire.presentation.ParagraphEx)(recoveredValue134)).getTextRanges();
               com.spire.presentation.PortionEx recoveredValue136 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue135)).get((int)(0));
               com.spire.presentation.drawing.FillFormat recoveredValue137 = ((com.spire.presentation.PortionEx)(recoveredValue136)).getFill();
               com.spire.presentation.drawing.FillFormatType recoveredValue138 = com.spire.presentation.drawing.FillFormatType.SOLID;
               ((com.spire.presentation.drawing.FillFormat)(recoveredValue137)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue138));
               com.spire.presentation.ITextFrameProperties recoveredValue139 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
               com.spire.presentation.collections.ParagraphCollection recoveredValue140 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue139)).getParagraphs();
               com.spire.presentation.ParagraphEx recoveredValue141 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue140)).get((int)(0));
               com.spire.presentation.collections.TextRangeCollection recoveredValue142 = ((com.spire.presentation.ParagraphEx)(recoveredValue141)).getTextRanges();
               com.spire.presentation.PortionEx recoveredValue143 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue142)).get((int)(0));
               com.spire.presentation.drawing.FillFormat recoveredValue144 = ((com.spire.presentation.PortionEx)(recoveredValue143)).getFill();
               com.spire.presentation.drawing.ColorFormat recoveredValue145 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue144)).getSolidColor();
               com.spire.presentation.packages.sprmqja recoveredValue146 = ((com.spire.presentation.packages.sprtnr)(arg1)).spr_u224C__u00B6_();
               ((com.spire.presentation.drawing.ColorFormat)(recoveredValue145)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue146));
               int recoveredValue147 = ((com.spire.presentation.packages.sprtnr)(arg1)).spr_u2156__u00AE_();
               joinrecoveredValue148: {
         if (recoveredValue147 != 1) {
                  
                  break joinrecoveredValue148;
               } else {
                  com.spire.presentation.ITextFrameProperties recoveredValue150 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
                  com.spire.presentation.collections.ParagraphCollection recoveredValue151 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue150)).getParagraphs();
                  com.spire.presentation.ParagraphEx recoveredValue152 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue151)).get((int)(0));
                  com.spire.presentation.collections.TextRangeCollection recoveredValue153 = ((com.spire.presentation.ParagraphEx)(recoveredValue152)).getTextRanges();
                  com.spire.presentation.PortionEx recoveredValue154 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue153)).get((int)(0));
                  com.spire.presentation.PortionFormatEx recoveredValue155 = ((com.spire.presentation.PortionEx)(recoveredValue154)).getFormat();
                  com.spire.presentation.TriState recoveredValue156 = com.spire.presentation.TriState.TRUE;
                  ((com.spire.presentation.PortionFormatEx)(recoveredValue155)).isBold((com.spire.presentation.TriState)(recoveredValue156));
                  
                  break joinrecoveredValue148;
               }
               }
               int recoveredValue158 = ((com.spire.presentation.packages.sprtnr)(arg1)).spr_u2156__u00AE_();
               joinrecoveredValue159: {
         if (recoveredValue158 != 2) {
                  
                  break joinrecoveredValue159;
               } else {
                  com.spire.presentation.ITextFrameProperties recoveredValue161 = ((com.spire.presentation.IAutoShape)(arg0)).getTextFrame();
                  com.spire.presentation.collections.ParagraphCollection recoveredValue162 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue161)).getParagraphs();
                  com.spire.presentation.ParagraphEx recoveredValue163 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue162)).get((int)(0));
                  com.spire.presentation.collections.TextRangeCollection recoveredValue164 = ((com.spire.presentation.ParagraphEx)(recoveredValue163)).getTextRanges();
                  com.spire.presentation.PortionEx recoveredValue165 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue164)).get((int)(0));
                  com.spire.presentation.PortionFormatEx recoveredValue166 = ((com.spire.presentation.PortionEx)(recoveredValue165)).getFormat();
                  com.spire.presentation.TriState recoveredValue167 = com.spire.presentation.TriState.TRUE;
                  ((com.spire.presentation.PortionFormatEx)(recoveredValue166)).isItalic((com.spire.presentation.TriState)(recoveredValue167));
                  
                  break joinrecoveredValue159;
               }
               }
               return;
            }
         }
      }
   }

   private boolean spr_u258F__u2542_(char arg0) {
      if (arg0 < 19968) {
         return ((0 & 1) != 0);
      } else {
         if (!(arg0 > 40869)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }

   private void spr_u21C7__u2542_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprmmr> arg0, com.spire.presentation.ISlide arg1) throws java.lang.Exception {
      java.util.Iterator recoveredValue0 = ((com.spire.presentation.packages.sprvrx)(arg0)).iterator();
      java.util.Iterator recoveredValue1 = recoveredValue0;
      java.util.Iterator recoveredValue2 = (java.util.Iterator)(recoveredValue0);
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((java.util.Iterator)(recoveredValue2)).hasNext();
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue5 = ((java.util.Iterator)(recoveredValue1)).next();
            com.spire.presentation.packages.sprmmr recoveredValue6 = (com.spire.presentation.packages.sprmmr)((java.lang.Object)(recoveredValue5));
            com.spire.presentation.packages.sprmmr recoveredValue7 = recoveredValue6;
            byte[] recoveredValue8 = ((com.spire.presentation.packages.sprmmr)(recoveredValue7)).spr_u2523__u00A7_();
            com.spire.presentation.packages.sprqgp recoveredValue9 = ((com.spire.presentation.packages.sprmmr)(recoveredValue7)).spr_u2517__u252E_();
            byte[] recoveredValue10 = this.spr_u25A5__u2542_((byte[])(recoveredValue8), (com.spire.presentation.packages.sprqgp)(recoveredValue9), (com.spire.presentation.packages.sprqgp)(null));
            byte[] recoveredValue11 = recoveredValue10;
            com.spire.presentation.packages.sprpdja recoveredValue13 = new com.spire.presentation.packages.sprpdja((byte[])(recoveredValue11));
            com.spire.presentation.packages.sprpdja recoveredValue14 = recoveredValue13;
            com.spire.presentation.Presentation recoveredValue15 = ((com.spire.presentation.ISlide)(arg1)).getPresentation();
            com.spire.presentation.collections.ImageCollection recoveredValue16 = ((com.spire.presentation.Presentation)(recoveredValue15)).getImages();
            com.spire.presentation.drawing.IImageData recoveredValue17 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue16)).spr_u2580__u3004_((com.spire.presentation.packages.spreen)(recoveredValue14));
            com.spire.presentation.drawing.IImageData recoveredValue18 = recoveredValue17;
            com.spire.presentation.packages.sprgeja recoveredValue28 = new com.spire.presentation.packages.sprgeja((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprmmr)(recoveredValue7)).spr_u2505__u2509_()))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprmmr)(recoveredValue7)).spr_u2505__u2509_()))).spr_u3181_())), (float)((java.lang.Math.abs((float)((((com.spire.presentation.packages.sprmmr)(recoveredValue7)).spr_u222B__u00AC_()))))), (float)((java.lang.Math.abs((float)((((com.spire.presentation.packages.sprmmr)(recoveredValue7)).spr_u2525__uFEFF__u2014_()))))));
            com.spire.presentation.packages.sprgeja recoveredValue29 = recoveredValue28;
            java.lang.Object recoveredValue30 = null;
            java.lang.Object recoveredValue31 = (java.lang.Object)((java.lang.Object)(recoveredValue30));
            com.spire.presentation.IEmbedImage recoveredValue44;
            tryExitrecoveredValue32: {
      try {
               com.spire.presentation.ShapeCollection recoveredValue33 = ((com.spire.presentation.ISlide)(arg1)).getShapes();
               com.spire.presentation.ShapeType recoveredValue34 = com.spire.presentation.ShapeType.RECTANGLE;
               com.spire.presentation.IEmbedImage recoveredValue35 = ((com.spire.presentation.ShapeCollection)(recoveredValue33)).spr_u232D__u2154_((com.spire.presentation.ShapeType)(recoveredValue34), (com.spire.presentation.drawing.IImageData)(recoveredValue18), (com.spire.presentation.packages.sprgeja)(recoveredValue29));
               com.spire.presentation.IEmbedImage recoveredValue36 = recoveredValue35;
               recoveredValue31 = (java.lang.Object)(recoveredValue36);
               recoveredValue44 = (com.spire.presentation.IEmbedImage)(recoveredValue36);
               break tryExitrecoveredValue32;
            } catch (java.lang.Exception recoveredValue38) {
               java.lang.Object recoveredValue39 = recoveredValue31;
               com.spire.presentation.TextLineFormat recoveredValue40 = ((com.spire.presentation.IEmbedImage)(recoveredValue39)).getLine();
               ((com.spire.presentation.TextLineFormat)(recoveredValue40)).setWidth((double)(0.0D));
               com.spire.presentation.TextLineFormat recoveredValue41 = ((com.spire.presentation.IEmbedImage)(recoveredValue39)).getLine();
               com.spire.presentation.drawing.FillFormatType recoveredValue42 = com.spire.presentation.drawing.FillFormatType.NONE;
               ((com.spire.presentation.TextLineFormat)(recoveredValue41)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue42));
               java.util.Iterator recoveredValue43 = (java.util.Iterator)(recoveredValue1);
               recoveredValue2 = recoveredValue43;
               continue looprecoveredValue3;
            }
            }
            com.spire.presentation.TextLineFormat recoveredValue45 = ((com.spire.presentation.IEmbedImage)(recoveredValue44)).getLine();
            ((com.spire.presentation.TextLineFormat)(recoveredValue45)).setWidth((double)(0.0D));
            com.spire.presentation.TextLineFormat recoveredValue46 = ((com.spire.presentation.IEmbedImage)(recoveredValue44)).getLine();
            com.spire.presentation.drawing.FillFormatType recoveredValue47 = com.spire.presentation.drawing.FillFormatType.NONE;
            ((com.spire.presentation.TextLineFormat)(recoveredValue46)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue47));
            java.util.Iterator recoveredValue48 = (java.util.Iterator)(recoveredValue1);
            recoveredValue2 = recoveredValue48;
            continue looprecoveredValue3;
         }
      }
   }

   private byte[] spr_u25A5__u2542_(byte[] arg0, com.spire.presentation.packages.sprqgp arg1, com.spire.presentation.packages.sprqgp arg2) {
      boolean recoveredValue0 = this.spr_u2515__u2542_((com.spire.presentation.packages.sprqgp)(arg1));
      if ((recoveredValue0 ? 1 : 0) == 0) {
         int recoveredValue1 = 0;
         boolean recoveredValue2 = this.spr_u2515__u2542_((com.spire.presentation.packages.sprqgp)(arg1));
         if ((recoveredValue2 ? 1 : 0) == 0) {
            boolean recoveredValue3 = this.spr_u2515__u2542_((com.spire.presentation.packages.sprqgp)(arg1));
            if ((recoveredValue3 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprpdja recoveredValue5 = new com.spire.presentation.packages.sprpdja((byte[])(arg0));
               com.spire.presentation.packages.sprgmja recoveredValue6 = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_((com.spire.presentation.packages.spreen)(recoveredValue5));
               ((com.spire.presentation.packages.sprgmja)(recoveredValue6)).spr_u25A4__u00AE__uFEFF__u2014_((int)(recoveredValue1));
               com.spire.presentation.packages.sprpdja recoveredValue8 = new com.spire.presentation.packages.sprpdja();
               com.spire.presentation.packages.sprpdja recoveredValue9 = recoveredValue8;
               com.spire.presentation.packages.sprclja recoveredValue10 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
               ((com.spire.presentation.packages.sprgmja)(recoveredValue6)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue8), (com.spire.presentation.packages.sprclja)(recoveredValue10));
               byte[] recoveredValue11 = ((com.spire.presentation.packages.sprpdja)(recoveredValue9)).spr_u2584__u222B_();
               return (byte[])(recoveredValue11);
            } else {
               boolean recoveredValue12 = this.spr_u2515__u2542_((com.spire.presentation.packages.sprqgp)(arg2));
               if ((recoveredValue12 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprpdja recoveredValue14 = new com.spire.presentation.packages.sprpdja((byte[])(arg0));
                  com.spire.presentation.packages.sprgmja recoveredValue15 = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_((com.spire.presentation.packages.spreen)(recoveredValue14));
                  ((com.spire.presentation.packages.sprgmja)(recoveredValue15)).spr_u25A4__u00AE__uFEFF__u2014_((int)(recoveredValue1));
                  com.spire.presentation.packages.sprpdja recoveredValue17 = new com.spire.presentation.packages.sprpdja();
                  com.spire.presentation.packages.sprpdja recoveredValue18 = recoveredValue17;
                  com.spire.presentation.packages.sprclja recoveredValue19 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
                  ((com.spire.presentation.packages.sprgmja)(recoveredValue15)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue17), (com.spire.presentation.packages.sprclja)(recoveredValue19));
                  byte[] recoveredValue20 = ((com.spire.presentation.packages.sprpdja)(recoveredValue18)).spr_u2584__u222B_();
                  return (byte[])(recoveredValue20);
               } else {
                  int recoveredValue21 = this.spr_u252E__u2542_((com.spire.presentation.packages.sprqgp)(arg1));
                  int recoveredValue22 = recoveredValue21;
                  com.spire.presentation.packages.sprpdja recoveredValue24 = new com.spire.presentation.packages.sprpdja((byte[])(arg0));
                  com.spire.presentation.packages.sprgmja recoveredValue25 = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_((com.spire.presentation.packages.spreen)(recoveredValue24));
                  ((com.spire.presentation.packages.sprgmja)(recoveredValue25)).spr_u25A4__u00AE__uFEFF__u2014_((int)(recoveredValue22));
                  com.spire.presentation.packages.sprpdja recoveredValue27 = new com.spire.presentation.packages.sprpdja();
                  com.spire.presentation.packages.sprpdja recoveredValue28 = recoveredValue27;
                  com.spire.presentation.packages.sprclja recoveredValue29 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
                  ((com.spire.presentation.packages.sprgmja)(recoveredValue25)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue27), (com.spire.presentation.packages.sprclja)(recoveredValue29));
                  byte[] recoveredValue30 = ((com.spire.presentation.packages.sprpdja)(recoveredValue28)).spr_u2584__u222B_();
                  return (byte[])(recoveredValue30);
               }
            }
         } else {
            boolean recoveredValue31 = this.spr_u2515__u2542_((com.spire.presentation.packages.sprqgp)(arg2));
            if ((recoveredValue31 ? 1 : 0) != 0) {
               boolean recoveredValue32 = this.spr_u2515__u2542_((com.spire.presentation.packages.sprqgp)(arg1));
               if ((recoveredValue32 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprpdja recoveredValue34 = new com.spire.presentation.packages.sprpdja((byte[])(arg0));
                  com.spire.presentation.packages.sprgmja recoveredValue35 = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_((com.spire.presentation.packages.spreen)(recoveredValue34));
                  ((com.spire.presentation.packages.sprgmja)(recoveredValue35)).spr_u25A4__u00AE__uFEFF__u2014_((int)(recoveredValue1));
                  com.spire.presentation.packages.sprpdja recoveredValue37 = new com.spire.presentation.packages.sprpdja();
                  com.spire.presentation.packages.sprpdja recoveredValue38 = recoveredValue37;
                  com.spire.presentation.packages.sprclja recoveredValue39 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
                  ((com.spire.presentation.packages.sprgmja)(recoveredValue35)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue37), (com.spire.presentation.packages.sprclja)(recoveredValue39));
                  byte[] recoveredValue40 = ((com.spire.presentation.packages.sprpdja)(recoveredValue38)).spr_u2584__u222B_();
                  return (byte[])(recoveredValue40);
               } else {
                  boolean recoveredValue41 = this.spr_u2515__u2542_((com.spire.presentation.packages.sprqgp)(arg2));
                  if ((recoveredValue41 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprpdja recoveredValue43 = new com.spire.presentation.packages.sprpdja((byte[])(arg0));
                     com.spire.presentation.packages.sprgmja recoveredValue44 = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_((com.spire.presentation.packages.spreen)(recoveredValue43));
                     ((com.spire.presentation.packages.sprgmja)(recoveredValue44)).spr_u25A4__u00AE__uFEFF__u2014_((int)(recoveredValue1));
                     com.spire.presentation.packages.sprpdja recoveredValue46 = new com.spire.presentation.packages.sprpdja();
                     com.spire.presentation.packages.sprpdja recoveredValue47 = recoveredValue46;
                     com.spire.presentation.packages.sprclja recoveredValue48 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprgmja)(recoveredValue44)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue46), (com.spire.presentation.packages.sprclja)(recoveredValue48));
                     byte[] recoveredValue49 = ((com.spire.presentation.packages.sprpdja)(recoveredValue47)).spr_u2584__u222B_();
                     return (byte[])(recoveredValue49);
                  } else {
                     int recoveredValue50 = this.spr_u252E__u2542_((com.spire.presentation.packages.sprqgp)(arg1));
                     int recoveredValue51 = recoveredValue50;
                     com.spire.presentation.packages.sprpdja recoveredValue53 = new com.spire.presentation.packages.sprpdja((byte[])(arg0));
                     com.spire.presentation.packages.sprgmja recoveredValue54 = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_((com.spire.presentation.packages.spreen)(recoveredValue53));
                     ((com.spire.presentation.packages.sprgmja)(recoveredValue54)).spr_u25A4__u00AE__uFEFF__u2014_((int)(recoveredValue51));
                     com.spire.presentation.packages.sprpdja recoveredValue56 = new com.spire.presentation.packages.sprpdja();
                     com.spire.presentation.packages.sprpdja recoveredValue57 = recoveredValue56;
                     com.spire.presentation.packages.sprclja recoveredValue58 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprgmja)(recoveredValue54)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue56), (com.spire.presentation.packages.sprclja)(recoveredValue58));
                     byte[] recoveredValue59 = ((com.spire.presentation.packages.sprpdja)(recoveredValue57)).spr_u2584__u222B_();
                     return (byte[])(recoveredValue59);
                  }
               }
            } else {
               int recoveredValue60 = this.spr_u252E__u2542_((com.spire.presentation.packages.sprqgp)(arg2));
               int recoveredValue61 = recoveredValue60;
               com.spire.presentation.packages.sprpdja recoveredValue63 = new com.spire.presentation.packages.sprpdja((byte[])(arg0));
               com.spire.presentation.packages.sprgmja recoveredValue64 = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_((com.spire.presentation.packages.spreen)(recoveredValue63));
               ((com.spire.presentation.packages.sprgmja)(recoveredValue64)).spr_u25A4__u00AE__uFEFF__u2014_((int)(recoveredValue61));
               com.spire.presentation.packages.sprpdja recoveredValue66 = new com.spire.presentation.packages.sprpdja();
               com.spire.presentation.packages.sprpdja recoveredValue67 = recoveredValue66;
               com.spire.presentation.packages.sprclja recoveredValue68 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
               ((com.spire.presentation.packages.sprgmja)(recoveredValue64)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue66), (com.spire.presentation.packages.sprclja)(recoveredValue68));
               byte[] recoveredValue69 = ((com.spire.presentation.packages.sprpdja)(recoveredValue67)).spr_u2584__u222B_();
               return (byte[])(recoveredValue69);
            }
         }
      } else {
         boolean recoveredValue70 = this.spr_u2515__u2542_((com.spire.presentation.packages.sprqgp)(arg2));
         if (!((recoveredValue70 ? 1 : 0) == 0)) {
            return (byte[])(arg0);
         }
         int recoveredValue71 = 0;
         boolean recoveredValue72 = this.spr_u2515__u2542_((com.spire.presentation.packages.sprqgp)(arg1));
         if ((recoveredValue72 ? 1 : 0) == 0) {
            boolean recoveredValue73 = this.spr_u2515__u2542_((com.spire.presentation.packages.sprqgp)(arg1));
            if ((recoveredValue73 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprpdja recoveredValue75 = new com.spire.presentation.packages.sprpdja((byte[])(arg0));
               com.spire.presentation.packages.sprgmja recoveredValue76 = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_((com.spire.presentation.packages.spreen)(recoveredValue75));
               ((com.spire.presentation.packages.sprgmja)(recoveredValue76)).spr_u25A4__u00AE__uFEFF__u2014_((int)(recoveredValue71));
               com.spire.presentation.packages.sprpdja recoveredValue78 = new com.spire.presentation.packages.sprpdja();
               com.spire.presentation.packages.sprpdja recoveredValue79 = recoveredValue78;
               com.spire.presentation.packages.sprclja recoveredValue80 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
               ((com.spire.presentation.packages.sprgmja)(recoveredValue76)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue78), (com.spire.presentation.packages.sprclja)(recoveredValue80));
               byte[] recoveredValue81 = ((com.spire.presentation.packages.sprpdja)(recoveredValue79)).spr_u2584__u222B_();
               return (byte[])(recoveredValue81);
            } else {
               boolean recoveredValue82 = this.spr_u2515__u2542_((com.spire.presentation.packages.sprqgp)(arg2));
               if ((recoveredValue82 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprpdja recoveredValue84 = new com.spire.presentation.packages.sprpdja((byte[])(arg0));
                  com.spire.presentation.packages.sprgmja recoveredValue85 = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_((com.spire.presentation.packages.spreen)(recoveredValue84));
                  ((com.spire.presentation.packages.sprgmja)(recoveredValue85)).spr_u25A4__u00AE__uFEFF__u2014_((int)(recoveredValue71));
                  com.spire.presentation.packages.sprpdja recoveredValue87 = new com.spire.presentation.packages.sprpdja();
                  com.spire.presentation.packages.sprpdja recoveredValue88 = recoveredValue87;
                  com.spire.presentation.packages.sprclja recoveredValue89 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
                  ((com.spire.presentation.packages.sprgmja)(recoveredValue85)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue87), (com.spire.presentation.packages.sprclja)(recoveredValue89));
                  byte[] recoveredValue90 = ((com.spire.presentation.packages.sprpdja)(recoveredValue88)).spr_u2584__u222B_();
                  return (byte[])(recoveredValue90);
               } else {
                  int recoveredValue91 = this.spr_u252E__u2542_((com.spire.presentation.packages.sprqgp)(arg1));
                  int recoveredValue92 = recoveredValue91;
                  com.spire.presentation.packages.sprpdja recoveredValue94 = new com.spire.presentation.packages.sprpdja((byte[])(arg0));
                  com.spire.presentation.packages.sprgmja recoveredValue95 = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_((com.spire.presentation.packages.spreen)(recoveredValue94));
                  ((com.spire.presentation.packages.sprgmja)(recoveredValue95)).spr_u25A4__u00AE__uFEFF__u2014_((int)(recoveredValue92));
                  com.spire.presentation.packages.sprpdja recoveredValue97 = new com.spire.presentation.packages.sprpdja();
                  com.spire.presentation.packages.sprpdja recoveredValue98 = recoveredValue97;
                  com.spire.presentation.packages.sprclja recoveredValue99 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
                  ((com.spire.presentation.packages.sprgmja)(recoveredValue95)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue97), (com.spire.presentation.packages.sprclja)(recoveredValue99));
                  byte[] recoveredValue100 = ((com.spire.presentation.packages.sprpdja)(recoveredValue98)).spr_u2584__u222B_();
                  return (byte[])(recoveredValue100);
               }
            }
         } else {
            boolean recoveredValue101 = this.spr_u2515__u2542_((com.spire.presentation.packages.sprqgp)(arg2));
            if ((recoveredValue101 ? 1 : 0) != 0) {
               boolean recoveredValue102 = this.spr_u2515__u2542_((com.spire.presentation.packages.sprqgp)(arg1));
               if ((recoveredValue102 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprpdja recoveredValue104 = new com.spire.presentation.packages.sprpdja((byte[])(arg0));
                  com.spire.presentation.packages.sprgmja recoveredValue105 = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_((com.spire.presentation.packages.spreen)(recoveredValue104));
                  ((com.spire.presentation.packages.sprgmja)(recoveredValue105)).spr_u25A4__u00AE__uFEFF__u2014_((int)(recoveredValue71));
                  com.spire.presentation.packages.sprpdja recoveredValue107 = new com.spire.presentation.packages.sprpdja();
                  com.spire.presentation.packages.sprpdja recoveredValue108 = recoveredValue107;
                  com.spire.presentation.packages.sprclja recoveredValue109 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
                  ((com.spire.presentation.packages.sprgmja)(recoveredValue105)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue107), (com.spire.presentation.packages.sprclja)(recoveredValue109));
                  byte[] recoveredValue110 = ((com.spire.presentation.packages.sprpdja)(recoveredValue108)).spr_u2584__u222B_();
                  return (byte[])(recoveredValue110);
               } else {
                  boolean recoveredValue111 = this.spr_u2515__u2542_((com.spire.presentation.packages.sprqgp)(arg2));
                  if ((recoveredValue111 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprpdja recoveredValue113 = new com.spire.presentation.packages.sprpdja((byte[])(arg0));
                     com.spire.presentation.packages.sprgmja recoveredValue114 = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_((com.spire.presentation.packages.spreen)(recoveredValue113));
                     ((com.spire.presentation.packages.sprgmja)(recoveredValue114)).spr_u25A4__u00AE__uFEFF__u2014_((int)(recoveredValue71));
                     com.spire.presentation.packages.sprpdja recoveredValue116 = new com.spire.presentation.packages.sprpdja();
                     com.spire.presentation.packages.sprpdja recoveredValue117 = recoveredValue116;
                     com.spire.presentation.packages.sprclja recoveredValue118 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprgmja)(recoveredValue114)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue116), (com.spire.presentation.packages.sprclja)(recoveredValue118));
                     byte[] recoveredValue119 = ((com.spire.presentation.packages.sprpdja)(recoveredValue117)).spr_u2584__u222B_();
                     return (byte[])(recoveredValue119);
                  } else {
                     int recoveredValue120 = this.spr_u252E__u2542_((com.spire.presentation.packages.sprqgp)(arg1));
                     int recoveredValue121 = recoveredValue120;
                     com.spire.presentation.packages.sprpdja recoveredValue123 = new com.spire.presentation.packages.sprpdja((byte[])(arg0));
                     com.spire.presentation.packages.sprgmja recoveredValue124 = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_((com.spire.presentation.packages.spreen)(recoveredValue123));
                     ((com.spire.presentation.packages.sprgmja)(recoveredValue124)).spr_u25A4__u00AE__uFEFF__u2014_((int)(recoveredValue121));
                     com.spire.presentation.packages.sprpdja recoveredValue126 = new com.spire.presentation.packages.sprpdja();
                     com.spire.presentation.packages.sprpdja recoveredValue127 = recoveredValue126;
                     com.spire.presentation.packages.sprclja recoveredValue128 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprgmja)(recoveredValue124)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue126), (com.spire.presentation.packages.sprclja)(recoveredValue128));
                     byte[] recoveredValue129 = ((com.spire.presentation.packages.sprpdja)(recoveredValue127)).spr_u2584__u222B_();
                     return (byte[])(recoveredValue129);
                  }
               }
            } else {
               int recoveredValue130 = this.spr_u252E__u2542_((com.spire.presentation.packages.sprqgp)(arg2));
               int recoveredValue131 = recoveredValue130;
               com.spire.presentation.packages.sprpdja recoveredValue133 = new com.spire.presentation.packages.sprpdja((byte[])(arg0));
               com.spire.presentation.packages.sprgmja recoveredValue134 = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_((com.spire.presentation.packages.spreen)(recoveredValue133));
               ((com.spire.presentation.packages.sprgmja)(recoveredValue134)).spr_u25A4__u00AE__uFEFF__u2014_((int)(recoveredValue131));
               com.spire.presentation.packages.sprpdja recoveredValue136 = new com.spire.presentation.packages.sprpdja();
               com.spire.presentation.packages.sprpdja recoveredValue137 = recoveredValue136;
               com.spire.presentation.packages.sprclja recoveredValue138 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
               ((com.spire.presentation.packages.sprgmja)(recoveredValue134)).spr_u2154__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue136), (com.spire.presentation.packages.sprclja)(recoveredValue138));
               byte[] recoveredValue139 = ((com.spire.presentation.packages.sprpdja)(recoveredValue137)).spr_u2584__u222B_();
               return (byte[])(recoveredValue139);
            }
         }
      }
   }

   private boolean spr_u2515__u2542_(com.spire.presentation.packages.sprqgp arg0) {
      int recoveredValue0 = this.spr_u252E__u2542_((com.spire.presentation.packages.sprqgp)(arg0));
      if (!(recoveredValue0 != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }

   private int spr_u252E__u2542_(com.spire.presentation.packages.sprqgp arg0) {
      if (!(arg0 != null)) {
         return (int)(0);
      }
      float recoveredValue0 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u254B__u2527_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u2539__u2527_();
      float recoveredValue2 = (recoveredValue0 * recoveredValue1);
      float recoveredValue3 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u2534__u2520_();
      float recoveredValue4 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u2578__u2520_();
      float recoveredValue5 = (recoveredValue3 * recoveredValue4);
      float recoveredValue6 = (recoveredValue2 - recoveredValue5);
      double recoveredValue7 = (double)(recoveredValue6);
      int recoveredValue8 = (recoveredValue7 < 0.0D ? -1 : recoveredValue7 == 0.0D ? 0 : 1);
      joinrecoveredValue9: {
if (recoveredValue8 >= 0) {
         
         break joinrecoveredValue9;
      } else {
         float recoveredValue11 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u2534__u2520_();
         float recoveredValue12 = java.lang.Math.abs((float)(recoveredValue11));
         double recoveredValue13 = (double)(recoveredValue12);
         int recoveredValue14 = (recoveredValue13 < 1e-06D ? -1 : recoveredValue13 == 1e-06D ? 0 : 1);
         if (recoveredValue14 >= 0) {
            
            break joinrecoveredValue9;
         } else {
            float recoveredValue16 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u2578__u2520_();
            float recoveredValue17 = java.lang.Math.abs((float)(recoveredValue16));
            double recoveredValue18 = (double)(recoveredValue17);
            int recoveredValue19 = (recoveredValue18 < 1e-06D ? -1 : recoveredValue18 == 1e-06D ? 0 : 1);
            if (recoveredValue19 >= 0) {
               
               break joinrecoveredValue9;
            } else {
               float recoveredValue21 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u254B__u2527_();
               int recoveredValue22 = (recoveredValue21 < 0.0F ? -1 : recoveredValue21 == 0.0F ? 0 : 1);
               joinrecoveredValue23: {
         if (recoveredValue22 >= 0) {
                  
                  break joinrecoveredValue23;
               } else {
                  float recoveredValue25 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u2539__u2527_();
                  int recoveredValue26 = (recoveredValue25 > 0.0F ? 1 : recoveredValue25 == 0.0F ? 0 : -1);
                  if (!(recoveredValue26 <= 0)) {
                     return (int)(4);
                  }
                  
                  break joinrecoveredValue23;
               }
               }
               float recoveredValue28 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u254B__u2527_();
               int recoveredValue29 = (recoveredValue28 > 0.0F ? 1 : recoveredValue28 == 0.0F ? 0 : -1);
               joinrecoveredValue30: {
         if (recoveredValue29 <= 0) {
                  
                  break joinrecoveredValue30;
               } else {
                  float recoveredValue32 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u2539__u2527_();
                  int recoveredValue33 = (recoveredValue32 < 0.0F ? -1 : recoveredValue32 == 0.0F ? 0 : 1);
                  if (!(recoveredValue33 >= 0)) {
                     return (int)(6);
                  }
                  
                  break joinrecoveredValue30;
               }
               }
               float recoveredValue35 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u254B__u2527_();
               int recoveredValue36 = (recoveredValue35 < 0.0F ? -1 : recoveredValue35 == 0.0F ? 0 : 1);
               if (recoveredValue36 >= 0) {
                  
                  break joinrecoveredValue9;
               } else {
                  float recoveredValue38 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u2539__u2527_();
                  int recoveredValue39 = (recoveredValue38 < 0.0F ? -1 : recoveredValue38 == 0.0F ? 0 : 1);
                  if (!(recoveredValue39 >= 0)) {
                     return (int)(2);
                  }
                  
                  break joinrecoveredValue9;
               }
            }
         }
      }
      }
      float recoveredValue41 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u2534__u2520_();
      double recoveredValue42 = (double)(recoveredValue41);
      float recoveredValue43 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u254B__u2527_();
      double recoveredValue44 = (double)(recoveredValue43);
      double recoveredValue45 = java.lang.Math.atan2((double)(recoveredValue42), (double)(recoveredValue44));
      double recoveredValue46 = (recoveredValue45 * 57.29577951308232D);
      double recoveredValue47 = recoveredValue46;
      double recoveredValue48 = (recoveredValue46 % 360.0D);
      double recoveredValue49 = recoveredValue48;
      int recoveredValue50 = (recoveredValue48 < 0.0D ? -1 : recoveredValue48 == 0.0D ? 0 : 1);
      double recoveredValue56;
      joinrecoveredValue51: {
if (recoveredValue50 >= 0) {
         recoveredValue56 = (double)(recoveredValue49);
         break joinrecoveredValue51;
      } else {
         double recoveredValue53 = (recoveredValue49 + 360.0D);
         double recoveredValue54 = recoveredValue53;
         recoveredValue56 = (double)(recoveredValue54);
         break joinrecoveredValue51;
      }
      }
      double recoveredValue57 = (recoveredValue56 / 90.0D);
      long recoveredValue58 = java.lang.Math.round((double)(recoveredValue57));
      int recoveredValue59 = (int)(recoveredValue58);
      int recoveredValue60 = (recoveredValue59 % 4);
      int recoveredValue61 = recoveredValue60;
      float recoveredValue62 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u254B__u2527_();
      float recoveredValue63 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u2539__u2527_();
      float recoveredValue64 = (recoveredValue62 * recoveredValue63);
      float recoveredValue65 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u2534__u2520_();
      float recoveredValue66 = ((com.spire.presentation.packages.sprqgp)(arg0)).spr_u2578__u2520_();
      float recoveredValue67 = (recoveredValue65 * recoveredValue66);
      float recoveredValue68 = (recoveredValue64 - recoveredValue67);
      int recoveredValue69 = (recoveredValue68 < 0.0F ? -1 : recoveredValue68 == 0.0F ? 0 : 1);
      int recoveredValue73;
      joinrecoveredValue70: {
if (recoveredValue69 >= 0) {
         recoveredValue73 = (int)(0);
         break joinrecoveredValue70;
      } else {
         recoveredValue73 = (int)(1);
         break joinrecoveredValue70;
      }
      }
      int recoveredValue74 = recoveredValue73;
      int recoveredValue75 = 0;
      int recoveredValue76 = 0;
      switch ((int)(recoveredValue61)) {
         case 0: {
         int recoveredValue77 = (int)(recoveredValue75);
         int recoveredValue78 = (int)(recoveredValue76);
         int recoveredValue79 = (int)(recoveredValue74);
         looprecoveredValue80: while (true) {
            if (0 != 0) {
               int recoveredValue81 = (int)(recoveredValue77);
               int recoveredValue82 = (int)(recoveredValue78);
               int recoveredValue83 = (int)(recoveredValue79);
               recoveredValue77 = recoveredValue81;
               recoveredValue78 = recoveredValue82;
               recoveredValue79 = recoveredValue83;
               continue looprecoveredValue80;
            } else {
               int recoveredValue84 = recoveredValue79;
               if (recoveredValue79 == 0) {
                  if (recoveredValue84 == 0) {
                     if (recoveredValue78 == 0) {
                        switch ((int)(recoveredValue61)) {
                           case 0: {
                           int recoveredValue85 = (int)(0);
                           looprecoveredValue86: while (true) {
                              if (!(0 != 0)) {
                                 return (int)(recoveredValue85);
                              }
                              int recoveredValue87 = (int)(recoveredValue85);
                              recoveredValue85 = recoveredValue87;
                              continue looprecoveredValue86;
                           }
                           }
                           case 1: {
                           return (int)(1);
                           }
                           case 2: {
                           return (int)(2);
                           }
                           case 3: {
                           return (int)(3);
                           }
                           default: {
                           return (int)(0);
                           }
                        }
                     } else {
                        switch ((int)(recoveredValue61)) {
                           case 0: {
                           int recoveredValue88 = (int)(4);
                           looprecoveredValue89: while (true) {
                              if (!(0 != 0)) {
                                 return (int)(recoveredValue88);
                              }
                              int recoveredValue90 = (int)(recoveredValue88);
                              recoveredValue88 = recoveredValue90;
                              continue looprecoveredValue89;
                           }
                           }
                           case 1: {
                           return (int)(5);
                           }
                           case 2: {
                           return (int)(6);
                           }
                           case 3: {
                           return (int)(7);
                           }
                           default: {
                           return (int)(0);
                           }
                        }
                     }
                  } else {
                     switch ((int)(recoveredValue61)) {
                        case 0: {
                        int recoveredValue91 = (int)(6);
                        looprecoveredValue92: while (true) {
                           if (!(0 != 0)) {
                              return (int)(recoveredValue91);
                           }
                           int recoveredValue93 = (int)(recoveredValue91);
                           recoveredValue91 = recoveredValue93;
                           continue looprecoveredValue92;
                        }
                        }
                        case 1: {
                        return (int)(7);
                        }
                        case 2: {
                        return (int)(4);
                        }
                        case 3: {
                        return (int)(5);
                        }
                        default: {
                        return (int)(0);
                        }
                     }
                  }
               } else {
                  if (recoveredValue78 == 0) {
                     if (recoveredValue84 == 0) {
                        if (recoveredValue78 == 0) {
                           switch ((int)(recoveredValue61)) {
                              case 0: {
                              int recoveredValue94 = (int)(0);
                              looprecoveredValue95: while (true) {
                                 if (!(0 != 0)) {
                                    return (int)(recoveredValue94);
                                 }
                                 int recoveredValue96 = (int)(recoveredValue94);
                                 recoveredValue94 = recoveredValue96;
                                 continue looprecoveredValue95;
                              }
                              }
                              case 1: {
                              return (int)(1);
                              }
                              case 2: {
                              return (int)(2);
                              }
                              case 3: {
                              return (int)(3);
                              }
                              default: {
                              return (int)(0);
                              }
                           }
                        } else {
                           switch ((int)(recoveredValue61)) {
                              case 0: {
                              int recoveredValue97 = (int)(4);
                              looprecoveredValue98: while (true) {
                                 if (!(0 != 0)) {
                                    return (int)(recoveredValue97);
                                 }
                                 int recoveredValue99 = (int)(recoveredValue97);
                                 recoveredValue97 = recoveredValue99;
                                 continue looprecoveredValue98;
                              }
                              }
                              case 1: {
                              return (int)(5);
                              }
                              case 2: {
                              return (int)(6);
                              }
                              case 3: {
                              return (int)(7);
                              }
                              default: {
                              return (int)(0);
                              }
                           }
                        }
                     } else {
                        switch ((int)(recoveredValue61)) {
                           case 0: {
                           int recoveredValue100 = (int)(6);
                           looprecoveredValue101: while (true) {
                              if (!(0 != 0)) {
                                 return (int)(recoveredValue100);
                              }
                              int recoveredValue102 = (int)(recoveredValue100);
                              recoveredValue100 = recoveredValue102;
                              continue looprecoveredValue101;
                           }
                           }
                           case 1: {
                           return (int)(7);
                           }
                           case 2: {
                           return (int)(4);
                           }
                           case 3: {
                           return (int)(5);
                           }
                           default: {
                           return (int)(0);
                           }
                        }
                     }
                  } else {
                     switch ((int)(recoveredValue61)) {
                        case 0: {
                        int recoveredValue103 = (int)(2);
                        looprecoveredValue104: while (true) {
                           if (!(0 != 0)) {
                              return (int)(recoveredValue103);
                           }
                           int recoveredValue105 = (int)(recoveredValue103);
                           recoveredValue103 = recoveredValue105;
                           continue looprecoveredValue104;
                        }
                        }
                        case 1: {
                        return (int)(3);
                        }
                        case 2: {
                        return (int)(0);
                        }
                        case 3: {
                        return (int)(1);
                        }
                        default: {
                        return (int)(0);
                        }
                     }
                  }
               }
            }
         }
         }
         case 1: {
         int recoveredValue106 = recoveredValue74;
         if (recoveredValue75 == 0) {
            if (recoveredValue75 == 0) {
               if (recoveredValue106 == 0) {
                  switch ((int)(recoveredValue61)) {
                     case 0: {
                     int recoveredValue107 = (int)(0);
                     looprecoveredValue108: while (true) {
                        if (!(0 != 0)) {
                           return (int)(recoveredValue107);
                        }
                        int recoveredValue109 = (int)(recoveredValue107);
                        recoveredValue107 = recoveredValue109;
                        continue looprecoveredValue108;
                     }
                     }
                     case 1: {
                     return (int)(1);
                     }
                     case 2: {
                     return (int)(2);
                     }
                     case 3: {
                     return (int)(3);
                     }
                     default: {
                     return (int)(0);
                     }
                  }
               } else {
                  switch ((int)(recoveredValue61)) {
                     case 0: {
                     int recoveredValue110 = (int)(4);
                     looprecoveredValue111: while (true) {
                        if (!(0 != 0)) {
                           return (int)(recoveredValue110);
                        }
                        int recoveredValue112 = (int)(recoveredValue110);
                        recoveredValue110 = recoveredValue112;
                        continue looprecoveredValue111;
                     }
                     }
                     case 1: {
                     return (int)(5);
                     }
                     case 2: {
                     return (int)(6);
                     }
                     case 3: {
                     return (int)(7);
                     }
                     default: {
                     return (int)(0);
                     }
                  }
               }
            } else {
               switch ((int)(recoveredValue61)) {
                  case 0: {
                  int recoveredValue113 = (int)(6);
                  looprecoveredValue114: while (true) {
                     if (!(0 != 0)) {
                        return (int)(recoveredValue113);
                     }
                     int recoveredValue115 = (int)(recoveredValue113);
                     recoveredValue113 = recoveredValue115;
                     continue looprecoveredValue114;
                  }
                  }
                  case 1: {
                  return (int)(7);
                  }
                  case 2: {
                  return (int)(4);
                  }
                  case 3: {
                  return (int)(5);
                  }
                  default: {
                  return (int)(0);
                  }
               }
            }
         } else {
            if (recoveredValue106 == 0) {
               if (recoveredValue75 == 0) {
                  if (recoveredValue106 == 0) {
                     switch ((int)(recoveredValue61)) {
                        case 0: {
                        int recoveredValue116 = (int)(0);
                        looprecoveredValue117: while (true) {
                           if (!(0 != 0)) {
                              return (int)(recoveredValue116);
                           }
                           int recoveredValue118 = (int)(recoveredValue116);
                           recoveredValue116 = recoveredValue118;
                           continue looprecoveredValue117;
                        }
                        }
                        case 1: {
                        return (int)(1);
                        }
                        case 2: {
                        return (int)(2);
                        }
                        case 3: {
                        return (int)(3);
                        }
                        default: {
                        return (int)(0);
                        }
                     }
                  } else {
                     switch ((int)(recoveredValue61)) {
                        case 0: {
                        int recoveredValue119 = (int)(4);
                        looprecoveredValue120: while (true) {
                           if (!(0 != 0)) {
                              return (int)(recoveredValue119);
                           }
                           int recoveredValue121 = (int)(recoveredValue119);
                           recoveredValue119 = recoveredValue121;
                           continue looprecoveredValue120;
                        }
                        }
                        case 1: {
                        return (int)(5);
                        }
                        case 2: {
                        return (int)(6);
                        }
                        case 3: {
                        return (int)(7);
                        }
                        default: {
                        return (int)(0);
                        }
                     }
                  }
               } else {
                  switch ((int)(recoveredValue61)) {
                     case 0: {
                     int recoveredValue122 = (int)(6);
                     looprecoveredValue123: while (true) {
                        if (!(0 != 0)) {
                           return (int)(recoveredValue122);
                        }
                        int recoveredValue124 = (int)(recoveredValue122);
                        recoveredValue122 = recoveredValue124;
                        continue looprecoveredValue123;
                     }
                     }
                     case 1: {
                     return (int)(7);
                     }
                     case 2: {
                     return (int)(4);
                     }
                     case 3: {
                     return (int)(5);
                     }
                     default: {
                     return (int)(0);
                     }
                  }
               }
            } else {
               switch ((int)(recoveredValue61)) {
                  case 0: {
                  int recoveredValue125 = (int)(2);
                  looprecoveredValue126: while (true) {
                     if (!(0 != 0)) {
                        return (int)(recoveredValue125);
                     }
                     int recoveredValue127 = (int)(recoveredValue125);
                     recoveredValue125 = recoveredValue127;
                     continue looprecoveredValue126;
                  }
                  }
                  case 1: {
                  return (int)(3);
                  }
                  case 2: {
                  return (int)(0);
                  }
                  case 3: {
                  return (int)(1);
                  }
                  default: {
                  return (int)(0);
                  }
               }
            }
         }
         }
         case 2: {
         int recoveredValue128 = recoveredValue74;
         if (recoveredValue74 == 0) {
            if (recoveredValue128 == 0) {
               if (recoveredValue76 == 0) {
                  switch ((int)(recoveredValue61)) {
                     case 0: {
                     int recoveredValue129 = (int)(0);
                     looprecoveredValue130: while (true) {
                        if (!(0 != 0)) {
                           return (int)(recoveredValue129);
                        }
                        int recoveredValue131 = (int)(recoveredValue129);
                        recoveredValue129 = recoveredValue131;
                        continue looprecoveredValue130;
                     }
                     }
                     case 1: {
                     return (int)(1);
                     }
                     case 2: {
                     return (int)(2);
                     }
                     case 3: {
                     return (int)(3);
                     }
                     default: {
                     return (int)(0);
                     }
                  }
               } else {
                  switch ((int)(recoveredValue61)) {
                     case 0: {
                     int recoveredValue132 = (int)(4);
                     looprecoveredValue133: while (true) {
                        if (!(0 != 0)) {
                           return (int)(recoveredValue132);
                        }
                        int recoveredValue134 = (int)(recoveredValue132);
                        recoveredValue132 = recoveredValue134;
                        continue looprecoveredValue133;
                     }
                     }
                     case 1: {
                     return (int)(5);
                     }
                     case 2: {
                     return (int)(6);
                     }
                     case 3: {
                     return (int)(7);
                     }
                     default: {
                     return (int)(0);
                     }
                  }
               }
            } else {
               switch ((int)(recoveredValue61)) {
                  case 0: {
                  int recoveredValue135 = (int)(6);
                  looprecoveredValue136: while (true) {
                     if (!(0 != 0)) {
                        return (int)(recoveredValue135);
                     }
                     int recoveredValue137 = (int)(recoveredValue135);
                     recoveredValue135 = recoveredValue137;
                     continue looprecoveredValue136;
                  }
                  }
                  case 1: {
                  return (int)(7);
                  }
                  case 2: {
                  return (int)(4);
                  }
                  case 3: {
                  return (int)(5);
                  }
                  default: {
                  return (int)(0);
                  }
               }
            }
         } else {
            if (recoveredValue76 == 0) {
               if (recoveredValue128 == 0) {
                  if (recoveredValue76 == 0) {
                     switch ((int)(recoveredValue61)) {
                        case 0: {
                        int recoveredValue138 = (int)(0);
                        looprecoveredValue139: while (true) {
                           if (!(0 != 0)) {
                              return (int)(recoveredValue138);
                           }
                           int recoveredValue140 = (int)(recoveredValue138);
                           recoveredValue138 = recoveredValue140;
                           continue looprecoveredValue139;
                        }
                        }
                        case 1: {
                        return (int)(1);
                        }
                        case 2: {
                        return (int)(2);
                        }
                        case 3: {
                        return (int)(3);
                        }
                        default: {
                        return (int)(0);
                        }
                     }
                  } else {
                     switch ((int)(recoveredValue61)) {
                        case 0: {
                        int recoveredValue141 = (int)(4);
                        looprecoveredValue142: while (true) {
                           if (!(0 != 0)) {
                              return (int)(recoveredValue141);
                           }
                           int recoveredValue143 = (int)(recoveredValue141);
                           recoveredValue141 = recoveredValue143;
                           continue looprecoveredValue142;
                        }
                        }
                        case 1: {
                        return (int)(5);
                        }
                        case 2: {
                        return (int)(6);
                        }
                        case 3: {
                        return (int)(7);
                        }
                        default: {
                        return (int)(0);
                        }
                     }
                  }
               } else {
                  switch ((int)(recoveredValue61)) {
                     case 0: {
                     int recoveredValue144 = (int)(6);
                     looprecoveredValue145: while (true) {
                        if (!(0 != 0)) {
                           return (int)(recoveredValue144);
                        }
                        int recoveredValue146 = (int)(recoveredValue144);
                        recoveredValue144 = recoveredValue146;
                        continue looprecoveredValue145;
                     }
                     }
                     case 1: {
                     return (int)(7);
                     }
                     case 2: {
                     return (int)(4);
                     }
                     case 3: {
                     return (int)(5);
                     }
                     default: {
                     return (int)(0);
                     }
                  }
               }
            } else {
               switch ((int)(recoveredValue61)) {
                  case 0: {
                  int recoveredValue147 = (int)(2);
                  looprecoveredValue148: while (true) {
                     if (!(0 != 0)) {
                        return (int)(recoveredValue147);
                     }
                     int recoveredValue149 = (int)(recoveredValue147);
                     recoveredValue147 = recoveredValue149;
                     continue looprecoveredValue148;
                  }
                  }
                  case 1: {
                  return (int)(3);
                  }
                  case 2: {
                  return (int)(0);
                  }
                  case 3: {
                  return (int)(1);
                  }
                  default: {
                  return (int)(0);
                  }
               }
            }
         }
         }
         case 3: {
         int recoveredValue150 = recoveredValue74;
         if (recoveredValue75 == 0) {
            if (recoveredValue75 == 0) {
               if (recoveredValue150 == 0) {
                  switch ((int)(recoveredValue61)) {
                     case 0: {
                     int recoveredValue151 = (int)(0);
                     looprecoveredValue152: while (true) {
                        if (!(0 != 0)) {
                           return (int)(recoveredValue151);
                        }
                        int recoveredValue153 = (int)(recoveredValue151);
                        recoveredValue151 = recoveredValue153;
                        continue looprecoveredValue152;
                     }
                     }
                     case 1: {
                     return (int)(1);
                     }
                     case 2: {
                     return (int)(2);
                     }
                     case 3: {
                     return (int)(3);
                     }
                     default: {
                     return (int)(0);
                     }
                  }
               } else {
                  switch ((int)(recoveredValue61)) {
                     case 0: {
                     int recoveredValue154 = (int)(4);
                     looprecoveredValue155: while (true) {
                        if (!(0 != 0)) {
                           return (int)(recoveredValue154);
                        }
                        int recoveredValue156 = (int)(recoveredValue154);
                        recoveredValue154 = recoveredValue156;
                        continue looprecoveredValue155;
                     }
                     }
                     case 1: {
                     return (int)(5);
                     }
                     case 2: {
                     return (int)(6);
                     }
                     case 3: {
                     return (int)(7);
                     }
                     default: {
                     return (int)(0);
                     }
                  }
               }
            } else {
               switch ((int)(recoveredValue61)) {
                  case 0: {
                  int recoveredValue157 = (int)(6);
                  looprecoveredValue158: while (true) {
                     if (!(0 != 0)) {
                        return (int)(recoveredValue157);
                     }
                     int recoveredValue159 = (int)(recoveredValue157);
                     recoveredValue157 = recoveredValue159;
                     continue looprecoveredValue158;
                  }
                  }
                  case 1: {
                  return (int)(7);
                  }
                  case 2: {
                  return (int)(4);
                  }
                  case 3: {
                  return (int)(5);
                  }
                  default: {
                  return (int)(0);
                  }
               }
            }
         } else {
            if (recoveredValue150 == 0) {
               if (recoveredValue75 == 0) {
                  if (recoveredValue150 == 0) {
                     switch ((int)(recoveredValue61)) {
                        case 0: {
                        int recoveredValue160 = (int)(0);
                        looprecoveredValue161: while (true) {
                           if (!(0 != 0)) {
                              return (int)(recoveredValue160);
                           }
                           int recoveredValue162 = (int)(recoveredValue160);
                           recoveredValue160 = recoveredValue162;
                           continue looprecoveredValue161;
                        }
                        }
                        case 1: {
                        return (int)(1);
                        }
                        case 2: {
                        return (int)(2);
                        }
                        case 3: {
                        return (int)(3);
                        }
                        default: {
                        return (int)(0);
                        }
                     }
                  } else {
                     switch ((int)(recoveredValue61)) {
                        case 0: {
                        int recoveredValue163 = (int)(4);
                        looprecoveredValue164: while (true) {
                           if (!(0 != 0)) {
                              return (int)(recoveredValue163);
                           }
                           int recoveredValue165 = (int)(recoveredValue163);
                           recoveredValue163 = recoveredValue165;
                           continue looprecoveredValue164;
                        }
                        }
                        case 1: {
                        return (int)(5);
                        }
                        case 2: {
                        return (int)(6);
                        }
                        case 3: {
                        return (int)(7);
                        }
                        default: {
                        return (int)(0);
                        }
                     }
                  }
               } else {
                  switch ((int)(recoveredValue61)) {
                     case 0: {
                     int recoveredValue166 = (int)(6);
                     looprecoveredValue167: while (true) {
                        if (!(0 != 0)) {
                           return (int)(recoveredValue166);
                        }
                        int recoveredValue168 = (int)(recoveredValue166);
                        recoveredValue166 = recoveredValue168;
                        continue looprecoveredValue167;
                     }
                     }
                     case 1: {
                     return (int)(7);
                     }
                     case 2: {
                     return (int)(4);
                     }
                     case 3: {
                     return (int)(5);
                     }
                     default: {
                     return (int)(0);
                     }
                  }
               }
            } else {
               switch ((int)(recoveredValue61)) {
                  case 0: {
                  int recoveredValue169 = (int)(2);
                  looprecoveredValue170: while (true) {
                     if (!(0 != 0)) {
                        return (int)(recoveredValue169);
                     }
                     int recoveredValue171 = (int)(recoveredValue169);
                     recoveredValue169 = recoveredValue171;
                     continue looprecoveredValue170;
                  }
                  }
                  case 1: {
                  return (int)(3);
                  }
                  case 2: {
                  return (int)(0);
                  }
                  case 3: {
                  return (int)(1);
                  }
                  default: {
                  return (int)(0);
                  }
               }
            }
         }
         }
         default: {
         if (recoveredValue75 == 0) {
            if (recoveredValue75 == 0) {
               if (recoveredValue76 == 0) {
                  switch ((int)(recoveredValue61)) {
                     case 0: {
                     int recoveredValue172 = (int)(0);
                     looprecoveredValue173: while (true) {
                        if (!(0 != 0)) {
                           return (int)(recoveredValue172);
                        }
                        int recoveredValue174 = (int)(recoveredValue172);
                        recoveredValue172 = recoveredValue174;
                        continue looprecoveredValue173;
                     }
                     }
                     case 1: {
                     return (int)(1);
                     }
                     case 2: {
                     return (int)(2);
                     }
                     case 3: {
                     return (int)(3);
                     }
                     default: {
                     return (int)(0);
                     }
                  }
               } else {
                  switch ((int)(recoveredValue61)) {
                     case 0: {
                     int recoveredValue175 = (int)(4);
                     looprecoveredValue176: while (true) {
                        if (!(0 != 0)) {
                           return (int)(recoveredValue175);
                        }
                        int recoveredValue177 = (int)(recoveredValue175);
                        recoveredValue175 = recoveredValue177;
                        continue looprecoveredValue176;
                     }
                     }
                     case 1: {
                     return (int)(5);
                     }
                     case 2: {
                     return (int)(6);
                     }
                     case 3: {
                     return (int)(7);
                     }
                     default: {
                     return (int)(0);
                     }
                  }
               }
            } else {
               switch ((int)(recoveredValue61)) {
                  case 0: {
                  int recoveredValue178 = (int)(6);
                  looprecoveredValue179: while (true) {
                     if (!(0 != 0)) {
                        return (int)(recoveredValue178);
                     }
                     int recoveredValue180 = (int)(recoveredValue178);
                     recoveredValue178 = recoveredValue180;
                     continue looprecoveredValue179;
                  }
                  }
                  case 1: {
                  return (int)(7);
                  }
                  case 2: {
                  return (int)(4);
                  }
                  case 3: {
                  return (int)(5);
                  }
                  default: {
                  return (int)(0);
                  }
               }
            }
         } else {
            if (recoveredValue76 == 0) {
               if (recoveredValue75 == 0) {
                  if (recoveredValue76 == 0) {
                     switch ((int)(recoveredValue61)) {
                        case 0: {
                        int recoveredValue181 = (int)(0);
                        looprecoveredValue182: while (true) {
                           if (!(0 != 0)) {
                              return (int)(recoveredValue181);
                           }
                           int recoveredValue183 = (int)(recoveredValue181);
                           recoveredValue181 = recoveredValue183;
                           continue looprecoveredValue182;
                        }
                        }
                        case 1: {
                        return (int)(1);
                        }
                        case 2: {
                        return (int)(2);
                        }
                        case 3: {
                        return (int)(3);
                        }
                        default: {
                        return (int)(0);
                        }
                     }
                  } else {
                     switch ((int)(recoveredValue61)) {
                        case 0: {
                        int recoveredValue184 = (int)(4);
                        looprecoveredValue185: while (true) {
                           if (!(0 != 0)) {
                              return (int)(recoveredValue184);
                           }
                           int recoveredValue186 = (int)(recoveredValue184);
                           recoveredValue184 = recoveredValue186;
                           continue looprecoveredValue185;
                        }
                        }
                        case 1: {
                        return (int)(5);
                        }
                        case 2: {
                        return (int)(6);
                        }
                        case 3: {
                        return (int)(7);
                        }
                        default: {
                        return (int)(0);
                        }
                     }
                  }
               } else {
                  switch ((int)(recoveredValue61)) {
                     case 0: {
                     int recoveredValue187 = (int)(6);
                     looprecoveredValue188: while (true) {
                        if (!(0 != 0)) {
                           return (int)(recoveredValue187);
                        }
                        int recoveredValue189 = (int)(recoveredValue187);
                        recoveredValue187 = recoveredValue189;
                        continue looprecoveredValue188;
                     }
                     }
                     case 1: {
                     return (int)(7);
                     }
                     case 2: {
                     return (int)(4);
                     }
                     case 3: {
                     return (int)(5);
                     }
                     default: {
                     return (int)(0);
                     }
                  }
               }
            } else {
               switch ((int)(recoveredValue61)) {
                  case 0: {
                  int recoveredValue190 = (int)(2);
                  looprecoveredValue191: while (true) {
                     if (!(0 != 0)) {
                        return (int)(recoveredValue190);
                     }
                     int recoveredValue192 = (int)(recoveredValue190);
                     recoveredValue190 = recoveredValue192;
                     continue looprecoveredValue191;
                  }
                  }
                  case 1: {
                  return (int)(3);
                  }
                  case 2: {
                  return (int)(0);
                  }
                  case 3: {
                  return (int)(1);
                  }
                  default: {
                  return (int)(0);
                  }
               }
            }
         }
         }
      }
   }

   private void spr_uFE34__u2542_(com.spire.presentation.packages.sprxir arg0, com.spire.presentation.ISlide arg1, com.spire.presentation.packages.sprphja arg2) throws java.lang.Exception {
      com.spire.presentation.packages.sprvrx recoveredValue0 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).size();
      if (recoveredValue1 != 2) {
         com.spire.presentation.packages.sprvrx recoveredValue2 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
         int recoveredValue3 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).size();
         if (recoveredValue3 != 3) {
            com.spire.presentation.packages.sprvrx recoveredValue4 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
            int recoveredValue5 = ((com.spire.presentation.packages.sprvrx)(recoveredValue4)).size();
            if (recoveredValue5 != 4) {
               float recoveredValue6 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u222B__u00AC_();
               long recoveredValue7 = (long)(recoveredValue6);
               long recoveredValue8 = recoveredValue7;
               float recoveredValue9 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2525__uFEFF__u2014_();
               long recoveredValue10 = (long)(recoveredValue9);
               long recoveredValue11 = recoveredValue10;
               com.spire.presentation.packages.sprvrx recoveredValue13 = new com.spire.presentation.packages.sprvrx();
               com.spire.presentation.packages.sprvrx recoveredValue14 = recoveredValue13;
               com.spire.presentation.packages.sprgeja recoveredValue15 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
               com.spire.presentation.packages.sprgeja recoveredValue16 = com.spire.presentation.packages.sprgeja.spr_u2031_;
               com.spire.presentation.packages.sprvrx recoveredValue58;
               joinrecoveredValue17: {
         if (((java.lang.Object)(recoveredValue15)) == ((java.lang.Object)(recoveredValue16))) {
                  com.spire.presentation.packages.sprvrx recoveredValue18 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                  com.spire.presentation.packages.sprvrx recoveredValue19 = recoveredValue18;
                  recoveredValue58 = (com.spire.presentation.packages.sprvrx)(recoveredValue19);
                  break joinrecoveredValue17;
               } else {
                  com.spire.presentation.packages.sprgeja recoveredValue21 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                  float recoveredValue22 = ((com.spire.presentation.packages.sprgeja)(recoveredValue21)).spr_u222B__u00AC_();
                  int recoveredValue23 = (recoveredValue22 > 1000.0F ? 1 : recoveredValue22 == 1000.0F ? 0 : -1);
                  if (recoveredValue23 == 0) {
                     com.spire.presentation.packages.sprvrx recoveredValue24 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                     com.spire.presentation.packages.sprvrx recoveredValue25 = recoveredValue24;
                     recoveredValue58 = (com.spire.presentation.packages.sprvrx)(recoveredValue25);
                     break joinrecoveredValue17;
                  } else {
                     com.spire.presentation.packages.sprgeja recoveredValue27 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                     float recoveredValue28 = ((com.spire.presentation.packages.sprgeja)(recoveredValue27)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue29 = (recoveredValue28 > 1000.0F ? 1 : recoveredValue28 == 1000.0F ? 0 : -1);
                     if (recoveredValue29 == 0) {
                        com.spire.presentation.packages.sprvrx recoveredValue30 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                        com.spire.presentation.packages.sprvrx recoveredValue31 = recoveredValue30;
                        recoveredValue58 = (com.spire.presentation.packages.sprvrx)(recoveredValue31);
                        break joinrecoveredValue17;
                     } else {
                        com.spire.presentation.packages.sprvrx recoveredValue33 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                        com.spire.presentation.packages.sprgeja recoveredValue34 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                        com.spire.presentation.packages.sprvrx recoveredValue35 = this.spr_u3181__u2542_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsqr>)(recoveredValue33), (com.spire.presentation.packages.sprgeja)(recoveredValue34));
                        com.spire.presentation.packages.sprvrx recoveredValue36 = recoveredValue35;
                        int recoveredValue37 = ((com.spire.presentation.packages.sprvrx)(recoveredValue35)).size();
                        if (!(recoveredValue37 != 0)) {
                           return;
                        }
                        int recoveredValue38 = ((com.spire.presentation.packages.sprvrx)(recoveredValue36)).size();
                        if (recoveredValue38 != 4) {
                           recoveredValue58 = (com.spire.presentation.packages.sprvrx)(recoveredValue36);
                           break joinrecoveredValue17;
                        } else {
                           java.lang.Object recoveredValue40 = ((com.spire.presentation.packages.sprvrx)(recoveredValue36)).get((int)(0));
                           com.spire.presentation.packages.sprsqr recoveredValue41 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue40));
                           com.spire.presentation.packages.sprsuja recoveredValue42 = ((com.spire.presentation.packages.sprsqr)(recoveredValue41)).spr_u25A8__u21A0_();
                           java.lang.Object recoveredValue43 = ((com.spire.presentation.packages.sprvrx)(recoveredValue36)).get((int)(3));
                           com.spire.presentation.packages.sprsqr recoveredValue44 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue43));
                           com.spire.presentation.packages.sprsuja recoveredValue45 = ((com.spire.presentation.packages.sprsqr)(recoveredValue44)).spr_u25A8__u21A0_();
                           boolean recoveredValue46 = ((com.spire.presentation.packages.sprsuja)(recoveredValue42)).equals((java.lang.Object)(recoveredValue45));
                           if ((recoveredValue46 ? 1 : 0) == 0) {
                              recoveredValue58 = (com.spire.presentation.packages.sprvrx)(recoveredValue36);
                              break joinrecoveredValue17;
                           } else {
                              com.spire.presentation.packages.sprvrx recoveredValue49 = new com.spire.presentation.packages.sprvrx();
                              com.spire.presentation.packages.sprvrx recoveredValue50 = recoveredValue49;
                              java.lang.Object recoveredValue51 = ((com.spire.presentation.packages.sprvrx)(recoveredValue36)).get((int)(1));
                              boolean recoveredValue52 = ((com.spire.presentation.packages.sprvrx)(recoveredValue49)).add((java.lang.Object)(recoveredValue51));
                              java.lang.Object recoveredValue53 = ((com.spire.presentation.packages.sprvrx)(recoveredValue36)).get((int)(0));
                              boolean recoveredValue54 = ((com.spire.presentation.packages.sprvrx)(recoveredValue50)).add((java.lang.Object)(recoveredValue53));
                              java.lang.Object recoveredValue55 = ((com.spire.presentation.packages.sprvrx)(recoveredValue36)).get((int)(2));
                              boolean recoveredValue56 = ((com.spire.presentation.packages.sprvrx)(recoveredValue50)).add((java.lang.Object)(recoveredValue55));
                              ((com.spire.presentation.packages.sprvrx)(recoveredValue36)).clear();
                              ((com.spire.presentation.packages.sprvrx)(recoveredValue36)).spr_u2500__u2584_((com.spire.presentation.packages.sprqq)(recoveredValue50));
                              recoveredValue58 = (com.spire.presentation.packages.sprvrx)(recoveredValue36);
                              break joinrecoveredValue17;
                           }
                        }
                     }
                  }
               }
               }
               int recoveredValue59 = 0;
               float recoveredValue60 = 3.4028234663852886e+38F;
               float recoveredValue61 = 3.4028234663852886e+38F;
               float recoveredValue62 = 1.401298464324817e-45F;
               float recoveredValue63 = 1.401298464324817e-45F;
               java.util.Iterator recoveredValue64 = ((com.spire.presentation.packages.sprvrx)(recoveredValue58)).iterator();
               java.util.Iterator recoveredValue65 = recoveredValue64;
               float recoveredValue66 = (float)(recoveredValue60);
               float recoveredValue67 = (float)(recoveredValue62);
               looprecoveredValue68: while (true) {
                  boolean recoveredValue69 = ((java.util.Iterator)(recoveredValue65)).hasNext();
                  if ((recoveredValue69 ? 1 : 0) == 0) {
                     java.util.Iterator recoveredValue70 = ((com.spire.presentation.packages.sprvrx)(recoveredValue58)).iterator();
                     java.util.Iterator recoveredValue71 = recoveredValue70;
                     float recoveredValue72 = (float)(recoveredValue61);
                     float recoveredValue73 = (float)(recoveredValue63);
                     looprecoveredValue74: while (true) {
                        boolean recoveredValue75 = ((java.util.Iterator)(recoveredValue71)).hasNext();
                        if ((recoveredValue75 ? 1 : 0) == 0) {
                           float recoveredValue76 = (recoveredValue66 * 12700.0F);
                           float recoveredValue77 = recoveredValue76;
                           float recoveredValue78 = (recoveredValue72 * 12700.0F);
                           float recoveredValue79 = recoveredValue78;
                           com.spire.presentation.packages.sprvrx recoveredValue81 = new com.spire.presentation.packages.sprvrx();
                           com.spire.presentation.packages.sprvrx recoveredValue82 = recoveredValue81;
                           int recoveredValue83 = ((com.spire.presentation.packages.sprvrx)(recoveredValue58)).size();
                           int recoveredValue84 = (recoveredValue83 * 2);
                           long[] recoveredValue85 = new long[recoveredValue84];
                           long[] recoveredValue86 = recoveredValue85;
                           java.util.Iterator recoveredValue87 = ((com.spire.presentation.packages.sprvrx)(recoveredValue58)).iterator();
                           java.util.Iterator recoveredValue88 = recoveredValue87;
                           looprecoveredValue89: while (true) {
                              int recoveredValue90 = (int)(recoveredValue59);
                              java.util.Iterator recoveredValue91 = (java.util.Iterator)(recoveredValue88);
                              looprecoveredValue92: while (true) {
                                 boolean recoveredValue93 = ((java.util.Iterator)(recoveredValue91)).hasNext();
                                 if ((recoveredValue93 ? 1 : 0) == 0) {
                                    int recoveredValue94 = 1;
                                    int recoveredValue95 = 0;
                                    int recoveredValue96 = 0;
                                    int recoveredValue97 = (int)(recoveredValue94);
                                    int recoveredValue98 = (int)(recoveredValue95);
                                    int recoveredValue99 = (int)(recoveredValue96);
                                    int recoveredValue100 = (int)(0);
                                    looprecoveredValue101: while (true) {
                                       int recoveredValue102 = ((com.spire.presentation.packages.sprvrx)(recoveredValue58)).size();
                                       if (recoveredValue100 >= recoveredValue102) {
                                          int recoveredValue103 = ((com.spire.presentation.packages.sprvrx)(recoveredValue82)).size();
                                          com.spire.presentation.packages.sprwica[] recoveredValue104 = new com.spire.presentation.packages.sprwica[recoveredValue103];
                                          com.spire.presentation.packages.sprwica[] recoveredValue105 = recoveredValue104;
                                          int recoveredValue106 = 0;
                                          int recoveredValue107 = (int)(recoveredValue106);
                                          int recoveredValue108 = (int)(0);
                                          looprecoveredValue109: while (true) {
                                             int recoveredValue110 = ((com.spire.presentation.packages.sprvrx)(recoveredValue82)).size();
                                             if (recoveredValue108 >= recoveredValue110) {
                                                com.spire.presentation.packages.sprgeja recoveredValue122 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)((new com.spire.presentation.packages.sprsuja((float)(((recoveredValue77 / 12700.0F))), (float)(((recoveredValue79 / 12700.0F)))))), (com.spire.presentation.packages.sprphja)((new com.spire.presentation.packages.sprphja((float)(((recoveredValue67 - ((recoveredValue77 / 12700.0F))))), (float)(((recoveredValue73 - ((recoveredValue79 / 12700.0F)))))))));
                                                com.spire.presentation.packages.sprgeja recoveredValue123 = recoveredValue122;
                                                com.spire.presentation.packages.sprsjca recoveredValue132 = new com.spire.presentation.packages.sprsjca((com.spire.presentation.packages.sprwica[])(recoveredValue105), (long[])(recoveredValue86), (long)(((((long)((((com.spire.presentation.packages.sprgeja)(recoveredValue123)).spr_u222B__u00AC_()))) * 12700L))), (long)(((((long)((((com.spire.presentation.packages.sprgeja)(recoveredValue123)).spr_u2525__uFEFF__u2014_()))) * 12700L))), (com.spire.presentation.packages.sprlpca)((com.spire.presentation.packages.sprlpca.spr_u203C_)), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                                                com.spire.presentation.packages.sprsjca recoveredValue133 = recoveredValue132;
                                                com.spire.presentation.packages.sprsjca[] recoveredValue134 = new com.spire.presentation.packages.sprsjca[1];
                                                com.spire.presentation.packages.sprsjca[] recoveredValue135 = recoveredValue134;
                                                ((java.lang.Object[])(recoveredValue134))[0] = recoveredValue133;
                                                com.spire.presentation.ShapeAdjust[] recoveredValue136 = new com.spire.presentation.ShapeAdjust[0];
                                                com.spire.presentation.ShapeAdjust[] recoveredValue137 = recoveredValue136;
                                                com.spire.presentation.packages.sprmlz[] recoveredValue138 = new com.spire.presentation.packages.sprmlz[0];
                                                com.spire.presentation.packages.sprmlz[] recoveredValue139 = recoveredValue138;
                                                com.spire.presentation.packages.sprepr recoveredValue141 = new com.spire.presentation.packages.sprepr((com.spire.presentation.ShapeAdjust[])(recoveredValue137), (com.spire.presentation.packages.sprmlz[])(recoveredValue139), (com.spire.presentation.packages.sprhoz[])(null), (com.spire.presentation.packages.spripz[])(null), (com.spire.presentation.packages.sprsjca[])(recoveredValue135), (com.spire.presentation.packages.sprgoz)(null), (com.spire.presentation.packages.sprgoz)(null));
                                                com.spire.presentation.packages.sprepr recoveredValue142 = recoveredValue141;
                                                java.lang.Object recoveredValue143 = null;
                                                com.spire.presentation.IAutoShape recoveredValue144 = (com.spire.presentation.IAutoShape)((com.spire.presentation.IAutoShape)(recoveredValue143));
                                                com.spire.presentation.IAutoShape recoveredValue155;
                                                tryExitrecoveredValue145: {
                                          try {
                                                   com.spire.presentation.ShapeCollection recoveredValue146 = ((com.spire.presentation.ISlide)(arg1)).getShapes();
                                                   com.spire.presentation.ShapeType recoveredValue147 = com.spire.presentation.ShapeType.CUSTOM;
                                                   com.spire.presentation.IAutoShape recoveredValue148 = ((com.spire.presentation.ShapeCollection)(recoveredValue146)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue147), (com.spire.presentation.packages.sprgeja)(recoveredValue123));
                                                   com.spire.presentation.IAutoShape recoveredValue149 = recoveredValue148;
                                                   recoveredValue144 = (com.spire.presentation.IAutoShape)(recoveredValue149);
                                                   com.spire.presentation.ShapeNode recoveredValue150 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue148));
                                                   ((com.spire.presentation.ShapeNode)(recoveredValue150)).spr_u2031_ = recoveredValue142;
                                                   recoveredValue155 = (com.spire.presentation.IAutoShape)(recoveredValue149);
                                                   break tryExitrecoveredValue145;
                                                } catch (java.lang.Exception recoveredValue152) {
                                                   com.spire.presentation.IAutoShape recoveredValue153 = recoveredValue144;
                                                   recoveredValue155 = (com.spire.presentation.IAutoShape)(recoveredValue153);
                                                   break tryExitrecoveredValue145;
                                                }
                                                }
                                                float recoveredValue156 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
                                                int recoveredValue157 = (recoveredValue156 > 0.0F ? 1 : recoveredValue156 == 0.0F ? 0 : -1);
                                                joinrecoveredValue158: {
                                          if (recoveredValue157 != 0) {
                                                   com.spire.presentation.TextLineFormat recoveredValue159 = ((com.spire.presentation.IShape)(recoveredValue155)).getLine();
                                                   float recoveredValue160 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
                                                   double recoveredValue161 = (double)(recoveredValue160);
                                                   ((com.spire.presentation.TextLineFormat)(recoveredValue159)).setWidth((double)(recoveredValue161));
                                                   com.spire.presentation.TextLineFormat recoveredValue162 = ((com.spire.presentation.IShape)(recoveredValue155)).getLine();
                                                   com.spire.presentation.drawing.FillFormatType recoveredValue163 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                                   ((com.spire.presentation.TextLineFormat)(recoveredValue162)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue163));
                                                   com.spire.presentation.TextLineFormat recoveredValue164 = ((com.spire.presentation.IShape)(recoveredValue155)).getLine();
                                                   com.spire.presentation.drawing.ColorFormat recoveredValue165 = ((com.spire.presentation.TextLineFormat)(recoveredValue164)).getSolidFillColor();
                                                   com.spire.presentation.packages.sprwbp recoveredValue166 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u251C__u250F_();
                                                   int recoveredValue167 = ((com.spire.presentation.packages.sprwbp)(recoveredValue166)).spr_u2447__u2528_();
                                                   com.spire.presentation.packages.sprmqja recoveredValue168 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue167));
                                                   ((com.spire.presentation.drawing.ColorFormat)(recoveredValue165)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue168));
                                                   float[] recoveredValue169 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
                                                   int recoveredValue170 = recoveredValue169.length;
                                                   joinrecoveredValue171: {
                                             if (recoveredValue170 <= 0) {
                                                      
                                                      break joinrecoveredValue171;
                                                   } else {
                                                      com.spire.presentation.TextLineFormat recoveredValue173 = ((com.spire.presentation.IShape)(recoveredValue155)).getLine();
                                                      com.spire.presentation.LineDashStyleType recoveredValue174 = com.spire.presentation.LineDashStyleType.DASH;
                                                      ((com.spire.presentation.TextLineFormat)(recoveredValue173)).setDashStyle((com.spire.presentation.LineDashStyleType)(recoveredValue174));
                                                      com.spire.presentation.TextLineFormat recoveredValue175 = ((com.spire.presentation.IShape)(recoveredValue155)).getLine();
                                                      float[] recoveredValue176 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
                                                      ((com.spire.presentation.TextLineFormat)(recoveredValue175)).spr_u232D__u2520_((float[])(recoveredValue176));
                                                      
                                                      break joinrecoveredValue171;
                                                   }
                                                   }
                                                   
                                                   break joinrecoveredValue158;
                                                } else {
                                                   com.spire.presentation.TextLineFormat recoveredValue179 = ((com.spire.presentation.IShape)(recoveredValue155)).getLine();
                                                   ((com.spire.presentation.TextLineFormat)(recoveredValue179)).setWidth((double)(0.0D));
                                                   com.spire.presentation.TextLineFormat recoveredValue180 = ((com.spire.presentation.IShape)(recoveredValue155)).getLine();
                                                   com.spire.presentation.drawing.FillFormatType recoveredValue181 = com.spire.presentation.drawing.FillFormatType.NONE;
                                                   ((com.spire.presentation.TextLineFormat)(recoveredValue180)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue181));
                                                   
                                                   break joinrecoveredValue158;
                                                }
                                                }
                                                com.spire.presentation.packages.sprpip recoveredValue183 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                joinrecoveredValue184: {
                                          if (recoveredValue183 == null) {
                                                   com.spire.presentation.drawing.FillFormat recoveredValue185 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                   com.spire.presentation.drawing.FillFormatType recoveredValue186 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                                   ((com.spire.presentation.drawing.FillFormat)(recoveredValue185)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue186));
                                                   com.spire.presentation.drawing.FillFormat recoveredValue187 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                   com.spire.presentation.drawing.ColorFormat recoveredValue188 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue187)).getSolidColor();
                                                   com.spire.presentation.packages.sprmqja recoveredValue189 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u253B__u2026_();
                                                   ((com.spire.presentation.drawing.ColorFormat)(recoveredValue188)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue189));
                                                   
                                                   break joinrecoveredValue184;
                                                } else {
                                                   com.spire.presentation.packages.sprpip recoveredValue191 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                   byte[] recoveredValue192 = ((com.spire.presentation.packages.sprpip)(recoveredValue191)).spr_u2013__u2508_();
                                                   com.spire.presentation.packages.sprqgp recoveredValue193 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2517__u252E_();
                                                   com.spire.presentation.packages.sprpip recoveredValue194 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                   com.spire.presentation.packages.sprqgp recoveredValue195 = ((com.spire.presentation.packages.sprpip)(recoveredValue194)).spr_u203B__u2122_();
                                                   byte[] recoveredValue196 = this.spr_u25A5__u2542_((byte[])(recoveredValue192), (com.spire.presentation.packages.sprqgp)(recoveredValue193), (com.spire.presentation.packages.sprqgp)(recoveredValue195));
                                                   byte[] recoveredValue197 = recoveredValue196;
                                                   com.spire.presentation.packages.sprpdja recoveredValue199 = new com.spire.presentation.packages.sprpdja((byte[])(recoveredValue197));
                                                   com.spire.presentation.packages.sprpdja recoveredValue200 = recoveredValue199;
                                                   com.spire.presentation.Presentation recoveredValue201 = ((com.spire.presentation.ISlide)(arg1)).getPresentation();
                                                   com.spire.presentation.collections.ImageCollection recoveredValue202 = ((com.spire.presentation.Presentation)(recoveredValue201)).getImages();
                                                   com.spire.presentation.drawing.IImageData recoveredValue203 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue202)).spr_u2580__u3004_((com.spire.presentation.packages.spreen)(recoveredValue200));
                                                   com.spire.presentation.drawing.IImageData recoveredValue204 = recoveredValue203;
                                                   com.spire.presentation.drawing.FillFormat recoveredValue205 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                   com.spire.presentation.drawing.FillFormatType recoveredValue206 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                                                   ((com.spire.presentation.drawing.FillFormat)(recoveredValue205)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue206));
                                                   com.spire.presentation.drawing.FillFormat recoveredValue207 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                   com.spire.presentation.drawing.PictureFillFormat recoveredValue208 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue207)).getPictureFill();
                                                   com.spire.presentation.PictureShape recoveredValue209 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue208)).getPicture();
                                                   ((com.spire.presentation.PictureShape)(recoveredValue209)).setEmbedImage((com.spire.presentation.drawing.IImageData)(recoveredValue204));
                                                   com.spire.presentation.packages.sprpip recoveredValue210 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                   com.spire.presentation.packages.sprqgp recoveredValue211 = ((com.spire.presentation.packages.sprpip)(recoveredValue210)).spr_u203B__u2122_();
                                                   float recoveredValue212 = ((com.spire.presentation.packages.sprqgp)(recoveredValue211)).spr_u254B__u2527_();
                                                   float recoveredValue213 = java.lang.Math.abs((float)(recoveredValue212));
                                                   int recoveredValue214 = (recoveredValue213 < 1.0F ? -1 : recoveredValue213 == 1.0F ? 0 : 1);
                                                   if (recoveredValue214 > 0) {
                                                      com.spire.presentation.drawing.FillFormat recoveredValue215 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                      com.spire.presentation.drawing.PictureFillFormat recoveredValue216 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue215)).getPictureFill();
                                                      com.spire.presentation.drawing.PictureFillType recoveredValue217 = com.spire.presentation.drawing.PictureFillType.TILE;
                                                      ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue216)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue217));
                                                      com.spire.presentation.drawing.FillFormat recoveredValue218 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                      com.spire.presentation.drawing.PictureFillFormat recoveredValue219 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue218)).getPictureFill();
                                                      com.spire.presentation.packages.sprpip recoveredValue220 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                      com.spire.presentation.packages.sprqgp recoveredValue221 = ((com.spire.presentation.packages.sprpip)(recoveredValue220)).spr_u203B__u2122_();
                                                      float recoveredValue222 = ((com.spire.presentation.packages.sprqgp)(recoveredValue221)).spr_u254B__u2527_();
                                                      float recoveredValue223 = java.lang.Math.abs((float)(recoveredValue222));
                                                      float recoveredValue224 = (recoveredValue223 * 1.3333300352096558F);
                                                      ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue219)).setScaleX((float)(recoveredValue224));
                                                      com.spire.presentation.drawing.FillFormat recoveredValue225 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                      com.spire.presentation.drawing.PictureFillFormat recoveredValue226 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue225)).getPictureFill();
                                                      com.spire.presentation.packages.sprpip recoveredValue227 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                      com.spire.presentation.packages.sprqgp recoveredValue228 = ((com.spire.presentation.packages.sprpip)(recoveredValue227)).spr_u203B__u2122_();
                                                      float recoveredValue229 = ((com.spire.presentation.packages.sprqgp)(recoveredValue228)).spr_u2539__u2527_();
                                                      float recoveredValue230 = java.lang.Math.abs((float)(recoveredValue229));
                                                      float recoveredValue231 = (recoveredValue230 * 1.3333300352096558F);
                                                      ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue226)).setScaleY((float)(recoveredValue231));
                                                      com.spire.presentation.drawing.FillFormat recoveredValue232 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                      com.spire.presentation.drawing.PictureFillFormat recoveredValue233 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue232)).getPictureFill();
                                                      com.spire.presentation.packages.sprpip recoveredValue234 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                      com.spire.presentation.packages.sprqgp recoveredValue235 = ((com.spire.presentation.packages.sprpip)(recoveredValue234)).spr_u203B__u2122_();
                                                      float recoveredValue236 = ((com.spire.presentation.packages.sprqgp)(recoveredValue235)).spr_u251F__u2520_();
                                                      float recoveredValue237 = ((com.spire.presentation.packages.sprgeja)(recoveredValue123)).spr_u2546__uFEFF__u2014_();
                                                      float recoveredValue238 = (recoveredValue236 - recoveredValue237);
                                                      double recoveredValue239 = (double)(recoveredValue238);
                                                      ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue233)).setHorizontalOffset((double)(recoveredValue239));
                                                      com.spire.presentation.drawing.FillFormat recoveredValue240 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                      com.spire.presentation.drawing.PictureFillFormat recoveredValue241 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue240)).getPictureFill();
                                                      com.spire.presentation.packages.sprpip recoveredValue242 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                      com.spire.presentation.packages.sprqgp recoveredValue243 = ((com.spire.presentation.packages.sprpip)(recoveredValue242)).spr_u203B__u2122_();
                                                      float recoveredValue244 = ((com.spire.presentation.packages.sprqgp)(recoveredValue243)).spr_u2505__u2527_();
                                                      float recoveredValue245 = ((com.spire.presentation.packages.sprgeja)(recoveredValue123)).spr_u3181_();
                                                      float recoveredValue246 = (recoveredValue244 - recoveredValue245);
                                                      double recoveredValue247 = (double)(recoveredValue246);
                                                      ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue241)).setVerticalOffset((double)(recoveredValue247));
                                                      
                                                      break joinrecoveredValue184;
                                                   } else {
                                                      com.spire.presentation.packages.sprpip recoveredValue249 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                      com.spire.presentation.packages.sprqgp recoveredValue250 = ((com.spire.presentation.packages.sprpip)(recoveredValue249)).spr_u203B__u2122_();
                                                      float recoveredValue251 = ((com.spire.presentation.packages.sprqgp)(recoveredValue250)).spr_u2539__u2527_();
                                                      float recoveredValue252 = java.lang.Math.abs((float)(recoveredValue251));
                                                      int recoveredValue253 = (recoveredValue252 < 1.0F ? -1 : recoveredValue252 == 1.0F ? 0 : 1);
                                                      if (recoveredValue253 > 0) {
                                                         com.spire.presentation.drawing.FillFormat recoveredValue254 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue255 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue254)).getPictureFill();
                                                         com.spire.presentation.drawing.PictureFillType recoveredValue256 = com.spire.presentation.drawing.PictureFillType.TILE;
                                                         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue255)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue256));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue257 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue258 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue257)).getPictureFill();
                                                         com.spire.presentation.packages.sprpip recoveredValue259 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue260 = ((com.spire.presentation.packages.sprpip)(recoveredValue259)).spr_u203B__u2122_();
                                                         float recoveredValue261 = ((com.spire.presentation.packages.sprqgp)(recoveredValue260)).spr_u254B__u2527_();
                                                         float recoveredValue262 = java.lang.Math.abs((float)(recoveredValue261));
                                                         float recoveredValue263 = (recoveredValue262 * 1.3333300352096558F);
                                                         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue258)).setScaleX((float)(recoveredValue263));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue264 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue265 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue264)).getPictureFill();
                                                         com.spire.presentation.packages.sprpip recoveredValue266 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue267 = ((com.spire.presentation.packages.sprpip)(recoveredValue266)).spr_u203B__u2122_();
                                                         float recoveredValue268 = ((com.spire.presentation.packages.sprqgp)(recoveredValue267)).spr_u2539__u2527_();
                                                         float recoveredValue269 = java.lang.Math.abs((float)(recoveredValue268));
                                                         float recoveredValue270 = (recoveredValue269 * 1.3333300352096558F);
                                                         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue265)).setScaleY((float)(recoveredValue270));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue271 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue272 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue271)).getPictureFill();
                                                         com.spire.presentation.packages.sprpip recoveredValue273 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue274 = ((com.spire.presentation.packages.sprpip)(recoveredValue273)).spr_u203B__u2122_();
                                                         float recoveredValue275 = ((com.spire.presentation.packages.sprqgp)(recoveredValue274)).spr_u251F__u2520_();
                                                         float recoveredValue276 = ((com.spire.presentation.packages.sprgeja)(recoveredValue123)).spr_u2546__uFEFF__u2014_();
                                                         float recoveredValue277 = (recoveredValue275 - recoveredValue276);
                                                         double recoveredValue278 = (double)(recoveredValue277);
                                                         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue272)).setHorizontalOffset((double)(recoveredValue278));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue279 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue280 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue279)).getPictureFill();
                                                         com.spire.presentation.packages.sprpip recoveredValue281 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue282 = ((com.spire.presentation.packages.sprpip)(recoveredValue281)).spr_u203B__u2122_();
                                                         float recoveredValue283 = ((com.spire.presentation.packages.sprqgp)(recoveredValue282)).spr_u2505__u2527_();
                                                         float recoveredValue284 = ((com.spire.presentation.packages.sprgeja)(recoveredValue123)).spr_u3181_();
                                                         float recoveredValue285 = (recoveredValue283 - recoveredValue284);
                                                         double recoveredValue286 = (double)(recoveredValue285);
                                                         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue280)).setVerticalOffset((double)(recoveredValue286));
                                                         
                                                         break joinrecoveredValue184;
                                                      } else {
                                                         com.spire.presentation.drawing.FillFormat recoveredValue288 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue289 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue288)).getPictureFill();
                                                         com.spire.presentation.drawing.PictureFillType recoveredValue290 = com.spire.presentation.drawing.PictureFillType.STRETCH;
                                                         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue289)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue290));
                                                         
                                                         break joinrecoveredValue184;
                                                      }
                                                   }
                                                }
                                                }
                                                boolean recoveredValue292 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2542__u2540_();
                                                if ((recoveredValue292 ? 1 : 0) == 0) {
                                                   return;
                                                } else {
                                                   com.spire.presentation.drawing.FillFormat recoveredValue293 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                   com.spire.presentation.drawing.FillFormatType recoveredValue294 = com.spire.presentation.drawing.FillFormatType.GRADIENT;
                                                   ((com.spire.presentation.drawing.FillFormat)(recoveredValue293)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue294));
                                                   com.spire.presentation.drawing.FillFormat recoveredValue295 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                   com.spire.presentation.drawing.GradientFillFormat recoveredValue296 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue295)).getGradient();
                                                   com.spire.presentation.drawing.GradientShapeType recoveredValue297 = com.spire.presentation.drawing.GradientShapeType.LINEAR;
                                                   ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue296)).setGradientShape((com.spire.presentation.drawing.GradientShapeType)(recoveredValue297));
                                                   com.spire.presentation.drawing.FillFormat recoveredValue298 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                   com.spire.presentation.drawing.GradientFillFormat recoveredValue299 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue298)).getGradient();
                                                   com.spire.presentation.LinearGradientFill recoveredValue300 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue299)).getLinearGradientFill();
                                                   float recoveredValue301 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u250C__u00B6_();
                                                   ((com.spire.presentation.LinearGradientFill)(recoveredValue300)).setAngle((float)(recoveredValue301));
                                                   com.spire.presentation.packages.sprfmp[] recoveredValue302 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2020__u250D_();
                                                   com.spire.presentation.packages.sprfmp[] recoveredValue303 = recoveredValue302;
                                                   int recoveredValue304 = recoveredValue302.length;
                                                   int recoveredValue305 = recoveredValue304;
                                                   int recoveredValue306 = 0;
                                                   int recoveredValue307 = (int)(recoveredValue306);
                                                   int recoveredValue308 = (int)(0);
                                                   looprecoveredValue309: while (true) {
                                                      if (recoveredValue308 >= recoveredValue305) {
                                                         return;
                                                      } else {
                                                         com.spire.presentation.packages.sprfmp recoveredValue310 = recoveredValue303[recoveredValue307];
                                                         com.spire.presentation.packages.sprfmp recoveredValue311 = recoveredValue310;
                                                         com.spire.presentation.drawing.FillFormat recoveredValue312 = ((com.spire.presentation.IShape)(recoveredValue155)).getFill();
                                                         com.spire.presentation.drawing.GradientFillFormat recoveredValue313 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue312)).getGradient();
                                                         com.spire.presentation.collections.GradientStopCollection recoveredValue314 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue313)).getGradientStops();
                                                         float recoveredValue315 = ((com.spire.presentation.packages.sprfmp)(recoveredValue311)).spr_u25A6_();
                                                         com.spire.presentation.packages.sprwbp recoveredValue316 = ((com.spire.presentation.packages.sprfmp)(recoveredValue311)).spr_u224C__u00B6_();
                                                         int recoveredValue317 = ((com.spire.presentation.packages.sprwbp)(recoveredValue316)).spr_u2026__u00A9_();
                                                         com.spire.presentation.packages.sprwbp recoveredValue318 = ((com.spire.presentation.packages.sprfmp)(recoveredValue311)).spr_u224C__u00B6_();
                                                         int recoveredValue319 = ((com.spire.presentation.packages.sprwbp)(recoveredValue318)).spr_u2557__uFE3C_();
                                                         com.spire.presentation.packages.sprwbp recoveredValue320 = ((com.spire.presentation.packages.sprfmp)(recoveredValue311)).spr_u224C__u00B6_();
                                                         int recoveredValue321 = ((com.spire.presentation.packages.sprwbp)(recoveredValue320)).spr_u2584__u2020_();
                                                         com.spire.presentation.packages.sprwbp recoveredValue322 = ((com.spire.presentation.packages.sprfmp)(recoveredValue311)).spr_u224C__u00B6_();
                                                         int recoveredValue323 = recoveredValue307 + (1);
                                                         int recoveredValue324 = ((com.spire.presentation.packages.sprwbp)(recoveredValue322)).spr_u2512__u00AC_();
                                                         com.spire.presentation.packages.sprmqja recoveredValue325 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue317), (int)(recoveredValue319), (int)(recoveredValue321), (int)(recoveredValue324));
                                                         boolean recoveredValue326 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue314)).spr_u2501__u3027_((float)(recoveredValue315), (com.spire.presentation.packages.sprmqja)(recoveredValue325));
                                                         int recoveredValue327 = (int)(recoveredValue323);
                                                         int recoveredValue328 = (int)(recoveredValue323);
                                                         recoveredValue307 = recoveredValue327;
                                                         recoveredValue308 = recoveredValue328;
                                                         continue looprecoveredValue309;
                                                      }
                                                   }
                                                }
                                             } else {
                                                java.lang.Object recoveredValue329 = ((com.spire.presentation.packages.sprvrx)(recoveredValue82)).get((int)(recoveredValue107));
                                                com.spire.presentation.packages.sprwica recoveredValue330 = (com.spire.presentation.packages.sprwica)((java.lang.Object)(recoveredValue329));
                                                int recoveredValue331 = recoveredValue107 + (1);
                                                ((java.lang.Object[])(recoveredValue105))[recoveredValue107] = recoveredValue330;
                                                int recoveredValue332 = (int)(recoveredValue331);
                                                int recoveredValue333 = (int)(recoveredValue331);
                                                recoveredValue107 = recoveredValue332;
                                                recoveredValue108 = recoveredValue333;
                                                continue looprecoveredValue109;
                                             }
                                          }
                                       } else {
                                          java.lang.Object recoveredValue334 = ((com.spire.presentation.packages.sprvrx)(recoveredValue58)).get((int)(recoveredValue99));
                                          com.spire.presentation.packages.sprsqr recoveredValue335 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue334));
                                          com.spire.presentation.packages.sprsqr recoveredValue336 = recoveredValue335;
                                          int recoveredValue368;
                                          int recoveredValue369;
                                          joinrecoveredValue337: {
                                    if (recoveredValue98 != 0) {
                                             java.lang.String recoveredValue338 = ((com.spire.presentation.packages.sprsqr)(recoveredValue336)).spr_u2514__u2022_();
                                             java.lang.String recoveredValue339 = "PsPolyLineSegment";
                                             if (((java.lang.Object)(recoveredValue338)) != ((java.lang.Object)(recoveredValue339))) {
                                                java.lang.String recoveredValue340 = ((com.spire.presentation.packages.sprsqr)(recoveredValue336)).spr_u2514__u2022_();
                                                java.lang.String recoveredValue341 = "PsBezierSegment";
                                                if (((java.lang.Object)(recoveredValue340)) != ((java.lang.Object)(recoveredValue341))) {
                                                   java.lang.String recoveredValue342 = ((com.spire.presentation.packages.sprsqr)(recoveredValue336)).spr_u2514__u2022_();
                                                   java.lang.String recoveredValue343 = "Close";
                                                   if (((java.lang.Object)(recoveredValue342)) != ((java.lang.Object)(recoveredValue343))) {
                                                      java.lang.String recoveredValue344 = ((com.spire.presentation.packages.sprsqr)(recoveredValue336)).spr_u2514__u2022_();
                                                      java.lang.String recoveredValue345 = "Close1";
                                                      if (((java.lang.Object)(recoveredValue344)) != ((java.lang.Object)(recoveredValue345))) {
                                                         recoveredValue368 = (int)(recoveredValue97);
                                    recoveredValue369 = (int)(recoveredValue98);
                                                         break joinrecoveredValue337;
                                                      } else {
                                                         int recoveredValue347 = 0;
                                                         recoveredValue368 = (int)(recoveredValue97);
                                    recoveredValue369 = (int)(recoveredValue347);
                                                         break joinrecoveredValue337;
                                                      }
                                                   } else {
                                                      com.spire.presentation.packages.sprwica recoveredValue349 = com.spire.presentation.packages.sprwica.spr_u2031_;
                                                      boolean recoveredValue350 = ((com.spire.presentation.packages.sprvrx)(recoveredValue82)).add((java.lang.Object)(recoveredValue349));
                                                      int recoveredValue351 = 0;
                                                      recoveredValue368 = (int)(recoveredValue97);
                                    recoveredValue369 = (int)(recoveredValue351);
                                                      break joinrecoveredValue337;
                                                   }
                                                } else {
                                                   int recoveredValue353 = (recoveredValue97 % 3);
                                                   joinrecoveredValue354: {
                                             if (recoveredValue353 != 0) {
                                                      
                                                      break joinrecoveredValue354;
                                                   } else {
                                                      com.spire.presentation.packages.sprwica recoveredValue356 = com.spire.presentation.packages.sprwica.spr_u201C_;
                                                      boolean recoveredValue357 = ((com.spire.presentation.packages.sprvrx)(recoveredValue82)).add((java.lang.Object)(recoveredValue356));
                                                      
                                                      break joinrecoveredValue354;
                                                   }
                                                   }
                                                   int recoveredValue359 = recoveredValue97 + (1);
                                                   recoveredValue368 = (int)(recoveredValue359);
                                    recoveredValue369 = (int)(recoveredValue98);
                                                   break joinrecoveredValue337;
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprwica recoveredValue361 = com.spire.presentation.packages.sprwica.spr_u201D_;
                                                boolean recoveredValue362 = ((com.spire.presentation.packages.sprvrx)(recoveredValue82)).add((java.lang.Object)(recoveredValue361));
                                                recoveredValue368 = (int)(recoveredValue97);
                                    recoveredValue369 = (int)(recoveredValue98);
                                                break joinrecoveredValue337;
                                             }
                                          } else {
                                             int recoveredValue364 = recoveredValue98 + (1);
                                             com.spire.presentation.packages.sprwica recoveredValue365 = com.spire.presentation.packages.sprwica.spr_u2019_;
                                             boolean recoveredValue366 = ((com.spire.presentation.packages.sprvrx)(recoveredValue82)).add((java.lang.Object)(recoveredValue365));
                                             recoveredValue368 = (int)(recoveredValue97);
                                    recoveredValue369 = (int)(recoveredValue364);
                                             break joinrecoveredValue337;
                                          }
                                          }
                                          int recoveredValue370 = recoveredValue99 + (1);
                                          int recoveredValue371 = (int)(recoveredValue368);
                                          int recoveredValue372 = (int)(recoveredValue369);
                                          int recoveredValue373 = (int)(recoveredValue370);
                                          int recoveredValue374 = (int)(recoveredValue370);
                                          recoveredValue97 = recoveredValue371;
                                          recoveredValue98 = recoveredValue372;
                                          recoveredValue99 = recoveredValue373;
                                          recoveredValue100 = recoveredValue374;
                                          continue looprecoveredValue101;
                                       }
                                    }
                                 } else {
                                    java.lang.Object recoveredValue375 = ((java.util.Iterator)(recoveredValue88)).next();
                                    com.spire.presentation.packages.sprsqr recoveredValue376 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue375));
                                    com.spire.presentation.packages.sprsqr recoveredValue377 = recoveredValue376;
                                    long recoveredValue378 = 0L;
                                    long recoveredValue379 = 0L;
                                    java.lang.String recoveredValue380 = ((com.spire.presentation.packages.sprsqr)(recoveredValue377)).spr_u2514__u2022_();
                                    java.lang.String recoveredValue381 = "Close";
                                    if (((java.lang.Object)(recoveredValue380)) == ((java.lang.Object)(recoveredValue381))) {
                                       continue looprecoveredValue89;
                                    } else {
                                       java.lang.String recoveredValue382 = ((com.spire.presentation.packages.sprsqr)(recoveredValue377)).spr_u2514__u2022_();
                                       java.lang.String recoveredValue383 = "Close1";
                                       if (((java.lang.Object)(recoveredValue382)) != ((java.lang.Object)(recoveredValue383))) {
                                          com.spire.presentation.packages.sprsuja recoveredValue384 = ((com.spire.presentation.packages.sprsqr)(recoveredValue377)).spr_u25A8__u21A0_();
                                          float recoveredValue385 = ((com.spire.presentation.packages.sprsuja)(recoveredValue384)).spr_u2546__uFEFF__u2014_();
                                          float recoveredValue386 = (recoveredValue385 * 12700.0F);
                                          float recoveredValue387 = (recoveredValue386 - recoveredValue77);
                                          long recoveredValue388 = (long)(recoveredValue387);
                                          long recoveredValue389 = recoveredValue388;
                                          com.spire.presentation.packages.sprsuja recoveredValue390 = ((com.spire.presentation.packages.sprsqr)(recoveredValue377)).spr_u25A8__u21A0_();
                                          float recoveredValue391 = ((com.spire.presentation.packages.sprsuja)(recoveredValue390)).spr_u3181_();
                                          float recoveredValue392 = (recoveredValue391 * 12700.0F);
                                          float recoveredValue393 = (recoveredValue392 - recoveredValue79);
                                          long recoveredValue394 = (long)(recoveredValue393);
                                          long recoveredValue395 = recoveredValue394;
                                          recoveredValue86[recoveredValue90] = recoveredValue389;
                                          int recoveredValue396 = (recoveredValue90 + 1);
                                          recoveredValue86[recoveredValue396] = recoveredValue395;
                                          int recoveredValue397 = (recoveredValue90 + 2);
                                          int recoveredValue398 = recoveredValue397;
                                          int recoveredValue399 = (int)(recoveredValue398);
                                          java.util.Iterator recoveredValue400 = (java.util.Iterator)(recoveredValue88);
                                          recoveredValue90 = recoveredValue399;
                                          recoveredValue91 = recoveredValue400;
                                          continue looprecoveredValue92;
                                       } else {
                                          int recoveredValue401 = (int)(recoveredValue90);
                                          java.util.Iterator recoveredValue402 = (java.util.Iterator)(recoveredValue88);
                                          recoveredValue90 = recoveredValue401;
                                          recoveredValue91 = recoveredValue402;
                                          continue looprecoveredValue92;
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           java.lang.Object recoveredValue403 = ((java.util.Iterator)(recoveredValue71)).next();
                           com.spire.presentation.packages.sprsqr recoveredValue404 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue403));
                           com.spire.presentation.packages.sprsqr recoveredValue405 = recoveredValue404;
                           com.spire.presentation.packages.sprsuja recoveredValue406 = ((com.spire.presentation.packages.sprsqr)(recoveredValue404)).spr_u25A8__u21A0_();
                           float recoveredValue407 = ((com.spire.presentation.packages.sprsuja)(recoveredValue406)).spr_u3181_();
                           int recoveredValue408 = (recoveredValue407 < recoveredValue72 ? -1 : recoveredValue407 == recoveredValue72 ? 0 : 1);
                           float recoveredValue415;
                           joinrecoveredValue409: {
                     if (recoveredValue408 >= 0) {
                              recoveredValue415 = (float)(recoveredValue72);
                              break joinrecoveredValue409;
                           } else {
                              com.spire.presentation.packages.sprsuja recoveredValue411 = ((com.spire.presentation.packages.sprsqr)(recoveredValue405)).spr_u25A8__u21A0_();
                              float recoveredValue412 = ((com.spire.presentation.packages.sprsuja)(recoveredValue411)).spr_u3181_();
                              float recoveredValue413 = recoveredValue412;
                              recoveredValue415 = (float)(recoveredValue413);
                              break joinrecoveredValue409;
                           }
                           }
                           com.spire.presentation.packages.sprsuja recoveredValue416 = ((com.spire.presentation.packages.sprsqr)(recoveredValue405)).spr_u25A8__u21A0_();
                           float recoveredValue417 = ((com.spire.presentation.packages.sprsuja)(recoveredValue416)).spr_u3181_();
                           int recoveredValue418 = (recoveredValue417 > recoveredValue73 ? 1 : recoveredValue417 == recoveredValue73 ? 0 : -1);
                           if (recoveredValue418 <= 0) {
                              float recoveredValue419 = (float)(recoveredValue415);
                              float recoveredValue420 = (float)(recoveredValue73);
                              recoveredValue72 = recoveredValue419;
                              recoveredValue73 = recoveredValue420;
                              continue looprecoveredValue74;
                           } else {
                              com.spire.presentation.packages.sprsuja recoveredValue421 = ((com.spire.presentation.packages.sprsqr)(recoveredValue405)).spr_u25A8__u21A0_();
                              float recoveredValue422 = ((com.spire.presentation.packages.sprsuja)(recoveredValue421)).spr_u3181_();
                              float recoveredValue423 = recoveredValue422;
                              float recoveredValue424 = (float)(recoveredValue415);
                              float recoveredValue425 = (float)(recoveredValue423);
                              recoveredValue72 = recoveredValue424;
                              recoveredValue73 = recoveredValue425;
                              continue looprecoveredValue74;
                           }
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue426 = ((java.util.Iterator)(recoveredValue65)).next();
                     com.spire.presentation.packages.sprsqr recoveredValue427 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue426));
                     com.spire.presentation.packages.sprsqr recoveredValue428 = recoveredValue427;
                     com.spire.presentation.packages.sprsuja recoveredValue429 = ((com.spire.presentation.packages.sprsqr)(recoveredValue427)).spr_u25A8__u21A0_();
                     float recoveredValue430 = ((com.spire.presentation.packages.sprsuja)(recoveredValue429)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue431 = (recoveredValue430 < recoveredValue66 ? -1 : recoveredValue430 == recoveredValue66 ? 0 : 1);
                     float recoveredValue438;
                     joinrecoveredValue432: {
               if (recoveredValue431 >= 0) {
                        recoveredValue438 = (float)(recoveredValue66);
                        break joinrecoveredValue432;
                     } else {
                        com.spire.presentation.packages.sprsuja recoveredValue434 = ((com.spire.presentation.packages.sprsqr)(recoveredValue428)).spr_u25A8__u21A0_();
                        float recoveredValue435 = ((com.spire.presentation.packages.sprsuja)(recoveredValue434)).spr_u2546__uFEFF__u2014_();
                        float recoveredValue436 = recoveredValue435;
                        recoveredValue438 = (float)(recoveredValue436);
                        break joinrecoveredValue432;
                     }
                     }
                     com.spire.presentation.packages.sprsuja recoveredValue439 = ((com.spire.presentation.packages.sprsqr)(recoveredValue428)).spr_u25A8__u21A0_();
                     float recoveredValue440 = ((com.spire.presentation.packages.sprsuja)(recoveredValue439)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue441 = (recoveredValue440 > recoveredValue67 ? 1 : recoveredValue440 == recoveredValue67 ? 0 : -1);
                     if (recoveredValue441 <= 0) {
                        float recoveredValue442 = (float)(recoveredValue438);
                        float recoveredValue443 = (float)(recoveredValue67);
                        recoveredValue66 = recoveredValue442;
                        recoveredValue67 = recoveredValue443;
                        continue looprecoveredValue68;
                     } else {
                        com.spire.presentation.packages.sprsuja recoveredValue444 = ((com.spire.presentation.packages.sprsqr)(recoveredValue428)).spr_u25A8__u21A0_();
                        float recoveredValue445 = ((com.spire.presentation.packages.sprsuja)(recoveredValue444)).spr_u2546__uFEFF__u2014_();
                        float recoveredValue446 = recoveredValue445;
                        float recoveredValue447 = (float)(recoveredValue438);
                        float recoveredValue448 = (float)(recoveredValue446);
                        recoveredValue66 = recoveredValue447;
                        recoveredValue67 = recoveredValue448;
                        continue looprecoveredValue68;
                     }
                  }
               }
            } else {
               boolean recoveredValue449 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2583__u2540_();
               if ((recoveredValue449 ? 1 : 0) != 0) {
                  float recoveredValue450 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u222B__u00AC_();
                  long recoveredValue451 = (long)(recoveredValue450);
                  long recoveredValue452 = recoveredValue451;
                  float recoveredValue453 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2525__uFEFF__u2014_();
                  long recoveredValue454 = (long)(recoveredValue453);
                  long recoveredValue455 = recoveredValue454;
                  com.spire.presentation.packages.sprvrx recoveredValue457 = new com.spire.presentation.packages.sprvrx();
                  com.spire.presentation.packages.sprvrx recoveredValue458 = recoveredValue457;
                  com.spire.presentation.packages.sprgeja recoveredValue459 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                  com.spire.presentation.packages.sprgeja recoveredValue460 = com.spire.presentation.packages.sprgeja.spr_u2031_;
                  com.spire.presentation.packages.sprvrx recoveredValue502;
                  joinrecoveredValue461: {
            if (((java.lang.Object)(recoveredValue459)) == ((java.lang.Object)(recoveredValue460))) {
                     com.spire.presentation.packages.sprvrx recoveredValue462 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                     com.spire.presentation.packages.sprvrx recoveredValue463 = recoveredValue462;
                     recoveredValue502 = (com.spire.presentation.packages.sprvrx)(recoveredValue463);
                     break joinrecoveredValue461;
                  } else {
                     com.spire.presentation.packages.sprgeja recoveredValue465 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                     float recoveredValue466 = ((com.spire.presentation.packages.sprgeja)(recoveredValue465)).spr_u222B__u00AC_();
                     int recoveredValue467 = (recoveredValue466 > 1000.0F ? 1 : recoveredValue466 == 1000.0F ? 0 : -1);
                     if (recoveredValue467 == 0) {
                        com.spire.presentation.packages.sprvrx recoveredValue468 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                        com.spire.presentation.packages.sprvrx recoveredValue469 = recoveredValue468;
                        recoveredValue502 = (com.spire.presentation.packages.sprvrx)(recoveredValue469);
                        break joinrecoveredValue461;
                     } else {
                        com.spire.presentation.packages.sprgeja recoveredValue471 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                        float recoveredValue472 = ((com.spire.presentation.packages.sprgeja)(recoveredValue471)).spr_u2525__uFEFF__u2014_();
                        int recoveredValue473 = (recoveredValue472 > 1000.0F ? 1 : recoveredValue472 == 1000.0F ? 0 : -1);
                        if (recoveredValue473 == 0) {
                           com.spire.presentation.packages.sprvrx recoveredValue474 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                           com.spire.presentation.packages.sprvrx recoveredValue475 = recoveredValue474;
                           recoveredValue502 = (com.spire.presentation.packages.sprvrx)(recoveredValue475);
                           break joinrecoveredValue461;
                        } else {
                           com.spire.presentation.packages.sprvrx recoveredValue477 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                           com.spire.presentation.packages.sprgeja recoveredValue478 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                           com.spire.presentation.packages.sprvrx recoveredValue479 = this.spr_u3181__u2542_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsqr>)(recoveredValue477), (com.spire.presentation.packages.sprgeja)(recoveredValue478));
                           com.spire.presentation.packages.sprvrx recoveredValue480 = recoveredValue479;
                           int recoveredValue481 = ((com.spire.presentation.packages.sprvrx)(recoveredValue479)).size();
                           if (!(recoveredValue481 != 0)) {
                              return;
                           }
                           int recoveredValue482 = ((com.spire.presentation.packages.sprvrx)(recoveredValue480)).size();
                           if (recoveredValue482 != 4) {
                              recoveredValue502 = (com.spire.presentation.packages.sprvrx)(recoveredValue480);
                              break joinrecoveredValue461;
                           } else {
                              java.lang.Object recoveredValue484 = ((com.spire.presentation.packages.sprvrx)(recoveredValue480)).get((int)(0));
                              com.spire.presentation.packages.sprsqr recoveredValue485 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue484));
                              com.spire.presentation.packages.sprsuja recoveredValue486 = ((com.spire.presentation.packages.sprsqr)(recoveredValue485)).spr_u25A8__u21A0_();
                              java.lang.Object recoveredValue487 = ((com.spire.presentation.packages.sprvrx)(recoveredValue480)).get((int)(3));
                              com.spire.presentation.packages.sprsqr recoveredValue488 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue487));
                              com.spire.presentation.packages.sprsuja recoveredValue489 = ((com.spire.presentation.packages.sprsqr)(recoveredValue488)).spr_u25A8__u21A0_();
                              boolean recoveredValue490 = ((com.spire.presentation.packages.sprsuja)(recoveredValue486)).equals((java.lang.Object)(recoveredValue489));
                              if ((recoveredValue490 ? 1 : 0) == 0) {
                                 recoveredValue502 = (com.spire.presentation.packages.sprvrx)(recoveredValue480);
                                 break joinrecoveredValue461;
                              } else {
                                 com.spire.presentation.packages.sprvrx recoveredValue493 = new com.spire.presentation.packages.sprvrx();
                                 com.spire.presentation.packages.sprvrx recoveredValue494 = recoveredValue493;
                                 java.lang.Object recoveredValue495 = ((com.spire.presentation.packages.sprvrx)(recoveredValue480)).get((int)(1));
                                 boolean recoveredValue496 = ((com.spire.presentation.packages.sprvrx)(recoveredValue493)).add((java.lang.Object)(recoveredValue495));
                                 java.lang.Object recoveredValue497 = ((com.spire.presentation.packages.sprvrx)(recoveredValue480)).get((int)(0));
                                 boolean recoveredValue498 = ((com.spire.presentation.packages.sprvrx)(recoveredValue494)).add((java.lang.Object)(recoveredValue497));
                                 java.lang.Object recoveredValue499 = ((com.spire.presentation.packages.sprvrx)(recoveredValue480)).get((int)(2));
                                 boolean recoveredValue500 = ((com.spire.presentation.packages.sprvrx)(recoveredValue494)).add((java.lang.Object)(recoveredValue499));
                                 ((com.spire.presentation.packages.sprvrx)(recoveredValue480)).clear();
                                 ((com.spire.presentation.packages.sprvrx)(recoveredValue480)).spr_u2500__u2584_((com.spire.presentation.packages.sprqq)(recoveredValue494));
                                 recoveredValue502 = (com.spire.presentation.packages.sprvrx)(recoveredValue480);
                                 break joinrecoveredValue461;
                              }
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue503 = 0;
                  float recoveredValue504 = 3.4028234663852886e+38F;
                  float recoveredValue505 = 3.4028234663852886e+38F;
                  float recoveredValue506 = 1.401298464324817e-45F;
                  float recoveredValue507 = 1.401298464324817e-45F;
                  java.util.Iterator recoveredValue508 = ((com.spire.presentation.packages.sprvrx)(recoveredValue502)).iterator();
                  java.util.Iterator recoveredValue509 = recoveredValue508;
                  float recoveredValue510 = (float)(recoveredValue504);
                  float recoveredValue511 = (float)(recoveredValue506);
                  looprecoveredValue512: while (true) {
                     boolean recoveredValue513 = ((java.util.Iterator)(recoveredValue509)).hasNext();
                     if ((recoveredValue513 ? 1 : 0) == 0) {
                        java.util.Iterator recoveredValue514 = ((com.spire.presentation.packages.sprvrx)(recoveredValue502)).iterator();
                        java.util.Iterator recoveredValue515 = recoveredValue514;
                        float recoveredValue516 = (float)(recoveredValue505);
                        float recoveredValue517 = (float)(recoveredValue507);
                        looprecoveredValue518: while (true) {
                           boolean recoveredValue519 = ((java.util.Iterator)(recoveredValue515)).hasNext();
                           if ((recoveredValue519 ? 1 : 0) == 0) {
                              float recoveredValue520 = (recoveredValue510 * 12700.0F);
                              float recoveredValue521 = recoveredValue520;
                              float recoveredValue522 = (recoveredValue516 * 12700.0F);
                              float recoveredValue523 = recoveredValue522;
                              com.spire.presentation.packages.sprvrx recoveredValue525 = new com.spire.presentation.packages.sprvrx();
                              com.spire.presentation.packages.sprvrx recoveredValue526 = recoveredValue525;
                              int recoveredValue527 = ((com.spire.presentation.packages.sprvrx)(recoveredValue502)).size();
                              int recoveredValue528 = (recoveredValue527 * 2);
                              long[] recoveredValue529 = new long[recoveredValue528];
                              long[] recoveredValue530 = recoveredValue529;
                              java.util.Iterator recoveredValue531 = ((com.spire.presentation.packages.sprvrx)(recoveredValue502)).iterator();
                              java.util.Iterator recoveredValue532 = recoveredValue531;
                              looprecoveredValue533: while (true) {
                                 int recoveredValue534 = (int)(recoveredValue503);
                                 java.util.Iterator recoveredValue535 = (java.util.Iterator)(recoveredValue532);
                                 looprecoveredValue536: while (true) {
                                    boolean recoveredValue537 = ((java.util.Iterator)(recoveredValue535)).hasNext();
                                    if ((recoveredValue537 ? 1 : 0) == 0) {
                                       int recoveredValue538 = 1;
                                       int recoveredValue539 = 0;
                                       int recoveredValue540 = 0;
                                       int recoveredValue541 = (int)(recoveredValue538);
                                       int recoveredValue542 = (int)(recoveredValue539);
                                       int recoveredValue543 = (int)(recoveredValue540);
                                       int recoveredValue544 = (int)(0);
                                       looprecoveredValue545: while (true) {
                                          int recoveredValue546 = ((com.spire.presentation.packages.sprvrx)(recoveredValue502)).size();
                                          if (recoveredValue544 >= recoveredValue546) {
                                             int recoveredValue547 = ((com.spire.presentation.packages.sprvrx)(recoveredValue526)).size();
                                             com.spire.presentation.packages.sprwica[] recoveredValue548 = new com.spire.presentation.packages.sprwica[recoveredValue547];
                                             com.spire.presentation.packages.sprwica[] recoveredValue549 = recoveredValue548;
                                             int recoveredValue550 = 0;
                                             int recoveredValue551 = (int)(recoveredValue550);
                                             int recoveredValue552 = (int)(0);
                                             looprecoveredValue553: while (true) {
                                                int recoveredValue554 = ((com.spire.presentation.packages.sprvrx)(recoveredValue526)).size();
                                                if (recoveredValue552 >= recoveredValue554) {
                                                   com.spire.presentation.packages.sprgeja recoveredValue566 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)((new com.spire.presentation.packages.sprsuja((float)(((recoveredValue521 / 12700.0F))), (float)(((recoveredValue523 / 12700.0F)))))), (com.spire.presentation.packages.sprphja)((new com.spire.presentation.packages.sprphja((float)(((recoveredValue511 - ((recoveredValue521 / 12700.0F))))), (float)(((recoveredValue517 - ((recoveredValue523 / 12700.0F)))))))));
                                                   com.spire.presentation.packages.sprgeja recoveredValue567 = recoveredValue566;
                                                   com.spire.presentation.packages.sprsjca recoveredValue576 = new com.spire.presentation.packages.sprsjca((com.spire.presentation.packages.sprwica[])(recoveredValue549), (long[])(recoveredValue530), (long)(((((long)((((com.spire.presentation.packages.sprgeja)(recoveredValue567)).spr_u222B__u00AC_()))) * 12700L))), (long)(((((long)((((com.spire.presentation.packages.sprgeja)(recoveredValue567)).spr_u2525__uFEFF__u2014_()))) * 12700L))), (com.spire.presentation.packages.sprlpca)((com.spire.presentation.packages.sprlpca.spr_u203C_)), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                                                   com.spire.presentation.packages.sprsjca recoveredValue577 = recoveredValue576;
                                                   com.spire.presentation.packages.sprsjca[] recoveredValue578 = new com.spire.presentation.packages.sprsjca[1];
                                                   com.spire.presentation.packages.sprsjca[] recoveredValue579 = recoveredValue578;
                                                   ((java.lang.Object[])(recoveredValue578))[0] = recoveredValue577;
                                                   com.spire.presentation.ShapeAdjust[] recoveredValue580 = new com.spire.presentation.ShapeAdjust[0];
                                                   com.spire.presentation.ShapeAdjust[] recoveredValue581 = recoveredValue580;
                                                   com.spire.presentation.packages.sprmlz[] recoveredValue582 = new com.spire.presentation.packages.sprmlz[0];
                                                   com.spire.presentation.packages.sprmlz[] recoveredValue583 = recoveredValue582;
                                                   com.spire.presentation.packages.sprepr recoveredValue585 = new com.spire.presentation.packages.sprepr((com.spire.presentation.ShapeAdjust[])(recoveredValue581), (com.spire.presentation.packages.sprmlz[])(recoveredValue583), (com.spire.presentation.packages.sprhoz[])(null), (com.spire.presentation.packages.spripz[])(null), (com.spire.presentation.packages.sprsjca[])(recoveredValue579), (com.spire.presentation.packages.sprgoz)(null), (com.spire.presentation.packages.sprgoz)(null));
                                                   com.spire.presentation.packages.sprepr recoveredValue586 = recoveredValue585;
                                                   java.lang.Object recoveredValue587 = null;
                                                   com.spire.presentation.IAutoShape recoveredValue588 = (com.spire.presentation.IAutoShape)((com.spire.presentation.IAutoShape)(recoveredValue587));
                                                   com.spire.presentation.IAutoShape recoveredValue599;
                                                   tryExitrecoveredValue589: {
                                             try {
                                                      com.spire.presentation.ShapeCollection recoveredValue590 = ((com.spire.presentation.ISlide)(arg1)).getShapes();
                                                      com.spire.presentation.ShapeType recoveredValue591 = com.spire.presentation.ShapeType.CUSTOM;
                                                      com.spire.presentation.IAutoShape recoveredValue592 = ((com.spire.presentation.ShapeCollection)(recoveredValue590)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue591), (com.spire.presentation.packages.sprgeja)(recoveredValue567));
                                                      com.spire.presentation.IAutoShape recoveredValue593 = recoveredValue592;
                                                      recoveredValue588 = (com.spire.presentation.IAutoShape)(recoveredValue593);
                                                      com.spire.presentation.ShapeNode recoveredValue594 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue592));
                                                      ((com.spire.presentation.ShapeNode)(recoveredValue594)).spr_u2031_ = recoveredValue586;
                                                      recoveredValue599 = (com.spire.presentation.IAutoShape)(recoveredValue593);
                                                      break tryExitrecoveredValue589;
                                                   } catch (java.lang.Exception recoveredValue596) {
                                                      com.spire.presentation.IAutoShape recoveredValue597 = recoveredValue588;
                                                      recoveredValue599 = (com.spire.presentation.IAutoShape)(recoveredValue597);
                                                      break tryExitrecoveredValue589;
                                                   }
                                                   }
                                                   float recoveredValue600 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
                                                   int recoveredValue601 = (recoveredValue600 > 0.0F ? 1 : recoveredValue600 == 0.0F ? 0 : -1);
                                                   joinrecoveredValue602: {
                                             if (recoveredValue601 != 0) {
                                                      com.spire.presentation.TextLineFormat recoveredValue603 = ((com.spire.presentation.IShape)(recoveredValue599)).getLine();
                                                      float recoveredValue604 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
                                                      double recoveredValue605 = (double)(recoveredValue604);
                                                      ((com.spire.presentation.TextLineFormat)(recoveredValue603)).setWidth((double)(recoveredValue605));
                                                      com.spire.presentation.TextLineFormat recoveredValue606 = ((com.spire.presentation.IShape)(recoveredValue599)).getLine();
                                                      com.spire.presentation.drawing.FillFormatType recoveredValue607 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                                      ((com.spire.presentation.TextLineFormat)(recoveredValue606)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue607));
                                                      com.spire.presentation.TextLineFormat recoveredValue608 = ((com.spire.presentation.IShape)(recoveredValue599)).getLine();
                                                      com.spire.presentation.drawing.ColorFormat recoveredValue609 = ((com.spire.presentation.TextLineFormat)(recoveredValue608)).getSolidFillColor();
                                                      com.spire.presentation.packages.sprwbp recoveredValue610 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u251C__u250F_();
                                                      int recoveredValue611 = ((com.spire.presentation.packages.sprwbp)(recoveredValue610)).spr_u2447__u2528_();
                                                      com.spire.presentation.packages.sprmqja recoveredValue612 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue611));
                                                      ((com.spire.presentation.drawing.ColorFormat)(recoveredValue609)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue612));
                                                      float[] recoveredValue613 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
                                                      int recoveredValue614 = recoveredValue613.length;
                                                      joinrecoveredValue615: {
                                                if (recoveredValue614 <= 0) {
                                                         
                                                         break joinrecoveredValue615;
                                                      } else {
                                                         com.spire.presentation.TextLineFormat recoveredValue617 = ((com.spire.presentation.IShape)(recoveredValue599)).getLine();
                                                         com.spire.presentation.LineDashStyleType recoveredValue618 = com.spire.presentation.LineDashStyleType.DASH;
                                                         ((com.spire.presentation.TextLineFormat)(recoveredValue617)).setDashStyle((com.spire.presentation.LineDashStyleType)(recoveredValue618));
                                                         com.spire.presentation.TextLineFormat recoveredValue619 = ((com.spire.presentation.IShape)(recoveredValue599)).getLine();
                                                         float[] recoveredValue620 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
                                                         ((com.spire.presentation.TextLineFormat)(recoveredValue619)).spr_u232D__u2520_((float[])(recoveredValue620));
                                                         
                                                         break joinrecoveredValue615;
                                                      }
                                                      }
                                                      
                                                      break joinrecoveredValue602;
                                                   } else {
                                                      com.spire.presentation.TextLineFormat recoveredValue623 = ((com.spire.presentation.IShape)(recoveredValue599)).getLine();
                                                      ((com.spire.presentation.TextLineFormat)(recoveredValue623)).setWidth((double)(0.0D));
                                                      com.spire.presentation.TextLineFormat recoveredValue624 = ((com.spire.presentation.IShape)(recoveredValue599)).getLine();
                                                      com.spire.presentation.drawing.FillFormatType recoveredValue625 = com.spire.presentation.drawing.FillFormatType.NONE;
                                                      ((com.spire.presentation.TextLineFormat)(recoveredValue624)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue625));
                                                      
                                                      break joinrecoveredValue602;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprpip recoveredValue627 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                   joinrecoveredValue628: {
                                             if (recoveredValue627 == null) {
                                                      com.spire.presentation.drawing.FillFormat recoveredValue629 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                      com.spire.presentation.drawing.FillFormatType recoveredValue630 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                                      ((com.spire.presentation.drawing.FillFormat)(recoveredValue629)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue630));
                                                      com.spire.presentation.drawing.FillFormat recoveredValue631 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                      com.spire.presentation.drawing.ColorFormat recoveredValue632 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue631)).getSolidColor();
                                                      com.spire.presentation.packages.sprmqja recoveredValue633 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u253B__u2026_();
                                                      ((com.spire.presentation.drawing.ColorFormat)(recoveredValue632)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue633));
                                                      
                                                      break joinrecoveredValue628;
                                                   } else {
                                                      com.spire.presentation.packages.sprpip recoveredValue635 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                      byte[] recoveredValue636 = ((com.spire.presentation.packages.sprpip)(recoveredValue635)).spr_u2013__u2508_();
                                                      com.spire.presentation.packages.sprqgp recoveredValue637 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2517__u252E_();
                                                      com.spire.presentation.packages.sprpip recoveredValue638 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                      com.spire.presentation.packages.sprqgp recoveredValue639 = ((com.spire.presentation.packages.sprpip)(recoveredValue638)).spr_u203B__u2122_();
                                                      byte[] recoveredValue640 = this.spr_u25A5__u2542_((byte[])(recoveredValue636), (com.spire.presentation.packages.sprqgp)(recoveredValue637), (com.spire.presentation.packages.sprqgp)(recoveredValue639));
                                                      byte[] recoveredValue641 = recoveredValue640;
                                                      com.spire.presentation.packages.sprpdja recoveredValue643 = new com.spire.presentation.packages.sprpdja((byte[])(recoveredValue641));
                                                      com.spire.presentation.packages.sprpdja recoveredValue644 = recoveredValue643;
                                                      com.spire.presentation.Presentation recoveredValue645 = ((com.spire.presentation.ISlide)(arg1)).getPresentation();
                                                      com.spire.presentation.collections.ImageCollection recoveredValue646 = ((com.spire.presentation.Presentation)(recoveredValue645)).getImages();
                                                      com.spire.presentation.drawing.IImageData recoveredValue647 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue646)).spr_u2580__u3004_((com.spire.presentation.packages.spreen)(recoveredValue644));
                                                      com.spire.presentation.drawing.IImageData recoveredValue648 = recoveredValue647;
                                                      com.spire.presentation.drawing.FillFormat recoveredValue649 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                      com.spire.presentation.drawing.FillFormatType recoveredValue650 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                                                      ((com.spire.presentation.drawing.FillFormat)(recoveredValue649)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue650));
                                                      com.spire.presentation.drawing.FillFormat recoveredValue651 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                      com.spire.presentation.drawing.PictureFillFormat recoveredValue652 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue651)).getPictureFill();
                                                      com.spire.presentation.PictureShape recoveredValue653 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue652)).getPicture();
                                                      ((com.spire.presentation.PictureShape)(recoveredValue653)).setEmbedImage((com.spire.presentation.drawing.IImageData)(recoveredValue648));
                                                      com.spire.presentation.packages.sprpip recoveredValue654 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                      com.spire.presentation.packages.sprqgp recoveredValue655 = ((com.spire.presentation.packages.sprpip)(recoveredValue654)).spr_u203B__u2122_();
                                                      float recoveredValue656 = ((com.spire.presentation.packages.sprqgp)(recoveredValue655)).spr_u254B__u2527_();
                                                      float recoveredValue657 = java.lang.Math.abs((float)(recoveredValue656));
                                                      int recoveredValue658 = (recoveredValue657 < 1.0F ? -1 : recoveredValue657 == 1.0F ? 0 : 1);
                                                      if (recoveredValue658 > 0) {
                                                         com.spire.presentation.drawing.FillFormat recoveredValue659 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue660 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue659)).getPictureFill();
                                                         com.spire.presentation.drawing.PictureFillType recoveredValue661 = com.spire.presentation.drawing.PictureFillType.TILE;
                                                         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue660)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue661));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue662 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue663 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue662)).getPictureFill();
                                                         com.spire.presentation.packages.sprpip recoveredValue664 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue665 = ((com.spire.presentation.packages.sprpip)(recoveredValue664)).spr_u203B__u2122_();
                                                         float recoveredValue666 = ((com.spire.presentation.packages.sprqgp)(recoveredValue665)).spr_u254B__u2527_();
                                                         float recoveredValue667 = java.lang.Math.abs((float)(recoveredValue666));
                                                         float recoveredValue668 = (recoveredValue667 * 1.3333300352096558F);
                                                         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue663)).setScaleX((float)(recoveredValue668));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue669 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue670 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue669)).getPictureFill();
                                                         com.spire.presentation.packages.sprpip recoveredValue671 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue672 = ((com.spire.presentation.packages.sprpip)(recoveredValue671)).spr_u203B__u2122_();
                                                         float recoveredValue673 = ((com.spire.presentation.packages.sprqgp)(recoveredValue672)).spr_u2539__u2527_();
                                                         float recoveredValue674 = java.lang.Math.abs((float)(recoveredValue673));
                                                         float recoveredValue675 = (recoveredValue674 * 1.3333300352096558F);
                                                         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue670)).setScaleY((float)(recoveredValue675));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue676 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue677 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue676)).getPictureFill();
                                                         com.spire.presentation.packages.sprpip recoveredValue678 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue679 = ((com.spire.presentation.packages.sprpip)(recoveredValue678)).spr_u203B__u2122_();
                                                         float recoveredValue680 = ((com.spire.presentation.packages.sprqgp)(recoveredValue679)).spr_u251F__u2520_();
                                                         float recoveredValue681 = ((com.spire.presentation.packages.sprgeja)(recoveredValue567)).spr_u2546__uFEFF__u2014_();
                                                         float recoveredValue682 = (recoveredValue680 - recoveredValue681);
                                                         double recoveredValue683 = (double)(recoveredValue682);
                                                         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue677)).setHorizontalOffset((double)(recoveredValue683));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue684 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue685 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue684)).getPictureFill();
                                                         com.spire.presentation.packages.sprpip recoveredValue686 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue687 = ((com.spire.presentation.packages.sprpip)(recoveredValue686)).spr_u203B__u2122_();
                                                         float recoveredValue688 = ((com.spire.presentation.packages.sprqgp)(recoveredValue687)).spr_u2505__u2527_();
                                                         float recoveredValue689 = ((com.spire.presentation.packages.sprgeja)(recoveredValue567)).spr_u3181_();
                                                         float recoveredValue690 = (recoveredValue688 - recoveredValue689);
                                                         double recoveredValue691 = (double)(recoveredValue690);
                                                         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue685)).setVerticalOffset((double)(recoveredValue691));
                                                         
                                                         break joinrecoveredValue628;
                                                      } else {
                                                         com.spire.presentation.packages.sprpip recoveredValue693 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue694 = ((com.spire.presentation.packages.sprpip)(recoveredValue693)).spr_u203B__u2122_();
                                                         float recoveredValue695 = ((com.spire.presentation.packages.sprqgp)(recoveredValue694)).spr_u2539__u2527_();
                                                         float recoveredValue696 = java.lang.Math.abs((float)(recoveredValue695));
                                                         int recoveredValue697 = (recoveredValue696 < 1.0F ? -1 : recoveredValue696 == 1.0F ? 0 : 1);
                                                         if (recoveredValue697 > 0) {
                                                            com.spire.presentation.drawing.FillFormat recoveredValue698 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue699 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue698)).getPictureFill();
                                                            com.spire.presentation.drawing.PictureFillType recoveredValue700 = com.spire.presentation.drawing.PictureFillType.TILE;
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue699)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue700));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue701 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue702 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue701)).getPictureFill();
                                                            com.spire.presentation.packages.sprpip recoveredValue703 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue704 = ((com.spire.presentation.packages.sprpip)(recoveredValue703)).spr_u203B__u2122_();
                                                            float recoveredValue705 = ((com.spire.presentation.packages.sprqgp)(recoveredValue704)).spr_u254B__u2527_();
                                                            float recoveredValue706 = java.lang.Math.abs((float)(recoveredValue705));
                                                            float recoveredValue707 = (recoveredValue706 * 1.3333300352096558F);
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue702)).setScaleX((float)(recoveredValue707));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue708 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue709 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue708)).getPictureFill();
                                                            com.spire.presentation.packages.sprpip recoveredValue710 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue711 = ((com.spire.presentation.packages.sprpip)(recoveredValue710)).spr_u203B__u2122_();
                                                            float recoveredValue712 = ((com.spire.presentation.packages.sprqgp)(recoveredValue711)).spr_u2539__u2527_();
                                                            float recoveredValue713 = java.lang.Math.abs((float)(recoveredValue712));
                                                            float recoveredValue714 = (recoveredValue713 * 1.3333300352096558F);
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue709)).setScaleY((float)(recoveredValue714));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue715 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue716 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue715)).getPictureFill();
                                                            com.spire.presentation.packages.sprpip recoveredValue717 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue718 = ((com.spire.presentation.packages.sprpip)(recoveredValue717)).spr_u203B__u2122_();
                                                            float recoveredValue719 = ((com.spire.presentation.packages.sprqgp)(recoveredValue718)).spr_u251F__u2520_();
                                                            float recoveredValue720 = ((com.spire.presentation.packages.sprgeja)(recoveredValue567)).spr_u2546__uFEFF__u2014_();
                                                            float recoveredValue721 = (recoveredValue719 - recoveredValue720);
                                                            double recoveredValue722 = (double)(recoveredValue721);
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue716)).setHorizontalOffset((double)(recoveredValue722));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue723 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue724 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue723)).getPictureFill();
                                                            com.spire.presentation.packages.sprpip recoveredValue725 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue726 = ((com.spire.presentation.packages.sprpip)(recoveredValue725)).spr_u203B__u2122_();
                                                            float recoveredValue727 = ((com.spire.presentation.packages.sprqgp)(recoveredValue726)).spr_u2505__u2527_();
                                                            float recoveredValue728 = ((com.spire.presentation.packages.sprgeja)(recoveredValue567)).spr_u3181_();
                                                            float recoveredValue729 = (recoveredValue727 - recoveredValue728);
                                                            double recoveredValue730 = (double)(recoveredValue729);
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue724)).setVerticalOffset((double)(recoveredValue730));
                                                            
                                                            break joinrecoveredValue628;
                                                         } else {
                                                            com.spire.presentation.drawing.FillFormat recoveredValue732 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue733 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue732)).getPictureFill();
                                                            com.spire.presentation.drawing.PictureFillType recoveredValue734 = com.spire.presentation.drawing.PictureFillType.STRETCH;
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue733)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue734));
                                                            
                                                            break joinrecoveredValue628;
                                                         }
                                                      }
                                                   }
                                                   }
                                                   boolean recoveredValue736 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2542__u2540_();
                                                   if ((recoveredValue736 ? 1 : 0) == 0) {
                                                      return;
                                                   } else {
                                                      com.spire.presentation.drawing.FillFormat recoveredValue737 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                      com.spire.presentation.drawing.FillFormatType recoveredValue738 = com.spire.presentation.drawing.FillFormatType.GRADIENT;
                                                      ((com.spire.presentation.drawing.FillFormat)(recoveredValue737)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue738));
                                                      com.spire.presentation.drawing.FillFormat recoveredValue739 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                      com.spire.presentation.drawing.GradientFillFormat recoveredValue740 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue739)).getGradient();
                                                      com.spire.presentation.drawing.GradientShapeType recoveredValue741 = com.spire.presentation.drawing.GradientShapeType.LINEAR;
                                                      ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue740)).setGradientShape((com.spire.presentation.drawing.GradientShapeType)(recoveredValue741));
                                                      com.spire.presentation.drawing.FillFormat recoveredValue742 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                      com.spire.presentation.drawing.GradientFillFormat recoveredValue743 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue742)).getGradient();
                                                      com.spire.presentation.LinearGradientFill recoveredValue744 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue743)).getLinearGradientFill();
                                                      float recoveredValue745 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u250C__u00B6_();
                                                      ((com.spire.presentation.LinearGradientFill)(recoveredValue744)).setAngle((float)(recoveredValue745));
                                                      com.spire.presentation.packages.sprfmp[] recoveredValue746 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2020__u250D_();
                                                      com.spire.presentation.packages.sprfmp[] recoveredValue747 = recoveredValue746;
                                                      int recoveredValue748 = recoveredValue746.length;
                                                      int recoveredValue749 = recoveredValue748;
                                                      int recoveredValue750 = 0;
                                                      int recoveredValue751 = (int)(recoveredValue750);
                                                      int recoveredValue752 = (int)(0);
                                                      looprecoveredValue753: while (true) {
                                                         if (recoveredValue752 >= recoveredValue749) {
                                                            return;
                                                         } else {
                                                            com.spire.presentation.packages.sprfmp recoveredValue754 = recoveredValue747[recoveredValue751];
                                                            com.spire.presentation.packages.sprfmp recoveredValue755 = recoveredValue754;
                                                            com.spire.presentation.drawing.FillFormat recoveredValue756 = ((com.spire.presentation.IShape)(recoveredValue599)).getFill();
                                                            com.spire.presentation.drawing.GradientFillFormat recoveredValue757 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue756)).getGradient();
                                                            com.spire.presentation.collections.GradientStopCollection recoveredValue758 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue757)).getGradientStops();
                                                            float recoveredValue759 = ((com.spire.presentation.packages.sprfmp)(recoveredValue755)).spr_u25A6_();
                                                            com.spire.presentation.packages.sprwbp recoveredValue760 = ((com.spire.presentation.packages.sprfmp)(recoveredValue755)).spr_u224C__u00B6_();
                                                            int recoveredValue761 = ((com.spire.presentation.packages.sprwbp)(recoveredValue760)).spr_u2026__u00A9_();
                                                            com.spire.presentation.packages.sprwbp recoveredValue762 = ((com.spire.presentation.packages.sprfmp)(recoveredValue755)).spr_u224C__u00B6_();
                                                            int recoveredValue763 = ((com.spire.presentation.packages.sprwbp)(recoveredValue762)).spr_u2557__uFE3C_();
                                                            com.spire.presentation.packages.sprwbp recoveredValue764 = ((com.spire.presentation.packages.sprfmp)(recoveredValue755)).spr_u224C__u00B6_();
                                                            int recoveredValue765 = ((com.spire.presentation.packages.sprwbp)(recoveredValue764)).spr_u2584__u2020_();
                                                            com.spire.presentation.packages.sprwbp recoveredValue766 = ((com.spire.presentation.packages.sprfmp)(recoveredValue755)).spr_u224C__u00B6_();
                                                            int recoveredValue767 = recoveredValue751 + (1);
                                                            int recoveredValue768 = ((com.spire.presentation.packages.sprwbp)(recoveredValue766)).spr_u2512__u00AC_();
                                                            com.spire.presentation.packages.sprmqja recoveredValue769 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue761), (int)(recoveredValue763), (int)(recoveredValue765), (int)(recoveredValue768));
                                                            boolean recoveredValue770 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue758)).spr_u2501__u3027_((float)(recoveredValue759), (com.spire.presentation.packages.sprmqja)(recoveredValue769));
                                                            int recoveredValue771 = (int)(recoveredValue767);
                                                            int recoveredValue772 = (int)(recoveredValue767);
                                                            recoveredValue751 = recoveredValue771;
                                                            recoveredValue752 = recoveredValue772;
                                                            continue looprecoveredValue753;
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   java.lang.Object recoveredValue773 = ((com.spire.presentation.packages.sprvrx)(recoveredValue526)).get((int)(recoveredValue551));
                                                   com.spire.presentation.packages.sprwica recoveredValue774 = (com.spire.presentation.packages.sprwica)((java.lang.Object)(recoveredValue773));
                                                   int recoveredValue775 = recoveredValue551 + (1);
                                                   ((java.lang.Object[])(recoveredValue549))[recoveredValue551] = recoveredValue774;
                                                   int recoveredValue776 = (int)(recoveredValue775);
                                                   int recoveredValue777 = (int)(recoveredValue775);
                                                   recoveredValue551 = recoveredValue776;
                                                   recoveredValue552 = recoveredValue777;
                                                   continue looprecoveredValue553;
                                                }
                                             }
                                          } else {
                                             java.lang.Object recoveredValue778 = ((com.spire.presentation.packages.sprvrx)(recoveredValue502)).get((int)(recoveredValue543));
                                             com.spire.presentation.packages.sprsqr recoveredValue779 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue778));
                                             com.spire.presentation.packages.sprsqr recoveredValue780 = recoveredValue779;
                                             int recoveredValue812;
                                             int recoveredValue813;
                                             joinrecoveredValue781: {
                                       if (recoveredValue542 != 0) {
                                                java.lang.String recoveredValue782 = ((com.spire.presentation.packages.sprsqr)(recoveredValue780)).spr_u2514__u2022_();
                                                java.lang.String recoveredValue783 = "PsPolyLineSegment";
                                                if (((java.lang.Object)(recoveredValue782)) != ((java.lang.Object)(recoveredValue783))) {
                                                   java.lang.String recoveredValue784 = ((com.spire.presentation.packages.sprsqr)(recoveredValue780)).spr_u2514__u2022_();
                                                   java.lang.String recoveredValue785 = "PsBezierSegment";
                                                   if (((java.lang.Object)(recoveredValue784)) != ((java.lang.Object)(recoveredValue785))) {
                                                      java.lang.String recoveredValue786 = ((com.spire.presentation.packages.sprsqr)(recoveredValue780)).spr_u2514__u2022_();
                                                      java.lang.String recoveredValue787 = "Close";
                                                      if (((java.lang.Object)(recoveredValue786)) != ((java.lang.Object)(recoveredValue787))) {
                                                         java.lang.String recoveredValue788 = ((com.spire.presentation.packages.sprsqr)(recoveredValue780)).spr_u2514__u2022_();
                                                         java.lang.String recoveredValue789 = "Close1";
                                                         if (((java.lang.Object)(recoveredValue788)) != ((java.lang.Object)(recoveredValue789))) {
                                                            recoveredValue812 = (int)(recoveredValue541);
                                       recoveredValue813 = (int)(recoveredValue542);
                                                            break joinrecoveredValue781;
                                                         } else {
                                                            int recoveredValue791 = 0;
                                                            recoveredValue812 = (int)(recoveredValue541);
                                       recoveredValue813 = (int)(recoveredValue791);
                                                            break joinrecoveredValue781;
                                                         }
                                                      } else {
                                                         com.spire.presentation.packages.sprwica recoveredValue793 = com.spire.presentation.packages.sprwica.spr_u2031_;
                                                         boolean recoveredValue794 = ((com.spire.presentation.packages.sprvrx)(recoveredValue526)).add((java.lang.Object)(recoveredValue793));
                                                         int recoveredValue795 = 0;
                                                         recoveredValue812 = (int)(recoveredValue541);
                                       recoveredValue813 = (int)(recoveredValue795);
                                                         break joinrecoveredValue781;
                                                      }
                                                   } else {
                                                      int recoveredValue797 = (recoveredValue541 % 3);
                                                      joinrecoveredValue798: {
                                                if (recoveredValue797 != 0) {
                                                         
                                                         break joinrecoveredValue798;
                                                      } else {
                                                         com.spire.presentation.packages.sprwica recoveredValue800 = com.spire.presentation.packages.sprwica.spr_u201C_;
                                                         boolean recoveredValue801 = ((com.spire.presentation.packages.sprvrx)(recoveredValue526)).add((java.lang.Object)(recoveredValue800));
                                                         
                                                         break joinrecoveredValue798;
                                                      }
                                                      }
                                                      int recoveredValue803 = recoveredValue541 + (1);
                                                      recoveredValue812 = (int)(recoveredValue803);
                                       recoveredValue813 = (int)(recoveredValue542);
                                                      break joinrecoveredValue781;
                                                   }
                                                } else {
                                                   com.spire.presentation.packages.sprwica recoveredValue805 = com.spire.presentation.packages.sprwica.spr_u201D_;
                                                   boolean recoveredValue806 = ((com.spire.presentation.packages.sprvrx)(recoveredValue526)).add((java.lang.Object)(recoveredValue805));
                                                   recoveredValue812 = (int)(recoveredValue541);
                                       recoveredValue813 = (int)(recoveredValue542);
                                                   break joinrecoveredValue781;
                                                }
                                             } else {
                                                int recoveredValue808 = recoveredValue542 + (1);
                                                com.spire.presentation.packages.sprwica recoveredValue809 = com.spire.presentation.packages.sprwica.spr_u2019_;
                                                boolean recoveredValue810 = ((com.spire.presentation.packages.sprvrx)(recoveredValue526)).add((java.lang.Object)(recoveredValue809));
                                                recoveredValue812 = (int)(recoveredValue541);
                                       recoveredValue813 = (int)(recoveredValue808);
                                                break joinrecoveredValue781;
                                             }
                                             }
                                             int recoveredValue814 = recoveredValue543 + (1);
                                             int recoveredValue815 = (int)(recoveredValue812);
                                             int recoveredValue816 = (int)(recoveredValue813);
                                             int recoveredValue817 = (int)(recoveredValue814);
                                             int recoveredValue818 = (int)(recoveredValue814);
                                             recoveredValue541 = recoveredValue815;
                                             recoveredValue542 = recoveredValue816;
                                             recoveredValue543 = recoveredValue817;
                                             recoveredValue544 = recoveredValue818;
                                             continue looprecoveredValue545;
                                          }
                                       }
                                    } else {
                                       java.lang.Object recoveredValue819 = ((java.util.Iterator)(recoveredValue532)).next();
                                       com.spire.presentation.packages.sprsqr recoveredValue820 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue819));
                                       com.spire.presentation.packages.sprsqr recoveredValue821 = recoveredValue820;
                                       long recoveredValue822 = 0L;
                                       long recoveredValue823 = 0L;
                                       java.lang.String recoveredValue824 = ((com.spire.presentation.packages.sprsqr)(recoveredValue821)).spr_u2514__u2022_();
                                       java.lang.String recoveredValue825 = "Close";
                                       if (((java.lang.Object)(recoveredValue824)) == ((java.lang.Object)(recoveredValue825))) {
                                          continue looprecoveredValue533;
                                       } else {
                                          java.lang.String recoveredValue826 = ((com.spire.presentation.packages.sprsqr)(recoveredValue821)).spr_u2514__u2022_();
                                          java.lang.String recoveredValue827 = "Close1";
                                          if (((java.lang.Object)(recoveredValue826)) != ((java.lang.Object)(recoveredValue827))) {
                                             com.spire.presentation.packages.sprsuja recoveredValue828 = ((com.spire.presentation.packages.sprsqr)(recoveredValue821)).spr_u25A8__u21A0_();
                                             float recoveredValue829 = ((com.spire.presentation.packages.sprsuja)(recoveredValue828)).spr_u2546__uFEFF__u2014_();
                                             float recoveredValue830 = (recoveredValue829 * 12700.0F);
                                             float recoveredValue831 = (recoveredValue830 - recoveredValue521);
                                             long recoveredValue832 = (long)(recoveredValue831);
                                             long recoveredValue833 = recoveredValue832;
                                             com.spire.presentation.packages.sprsuja recoveredValue834 = ((com.spire.presentation.packages.sprsqr)(recoveredValue821)).spr_u25A8__u21A0_();
                                             float recoveredValue835 = ((com.spire.presentation.packages.sprsuja)(recoveredValue834)).spr_u3181_();
                                             float recoveredValue836 = (recoveredValue835 * 12700.0F);
                                             float recoveredValue837 = (recoveredValue836 - recoveredValue523);
                                             long recoveredValue838 = (long)(recoveredValue837);
                                             long recoveredValue839 = recoveredValue838;
                                             recoveredValue530[recoveredValue534] = recoveredValue833;
                                             int recoveredValue840 = (recoveredValue534 + 1);
                                             recoveredValue530[recoveredValue840] = recoveredValue839;
                                             int recoveredValue841 = (recoveredValue534 + 2);
                                             int recoveredValue842 = recoveredValue841;
                                             int recoveredValue843 = (int)(recoveredValue842);
                                             java.util.Iterator recoveredValue844 = (java.util.Iterator)(recoveredValue532);
                                             recoveredValue534 = recoveredValue843;
                                             recoveredValue535 = recoveredValue844;
                                             continue looprecoveredValue536;
                                          } else {
                                             int recoveredValue845 = (int)(recoveredValue534);
                                             java.util.Iterator recoveredValue846 = (java.util.Iterator)(recoveredValue532);
                                             recoveredValue534 = recoveredValue845;
                                             recoveredValue535 = recoveredValue846;
                                             continue looprecoveredValue536;
                                          }
                                       }
                                    }
                                 }
                              }
                           } else {
                              java.lang.Object recoveredValue847 = ((java.util.Iterator)(recoveredValue515)).next();
                              com.spire.presentation.packages.sprsqr recoveredValue848 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue847));
                              com.spire.presentation.packages.sprsqr recoveredValue849 = recoveredValue848;
                              com.spire.presentation.packages.sprsuja recoveredValue850 = ((com.spire.presentation.packages.sprsqr)(recoveredValue848)).spr_u25A8__u21A0_();
                              float recoveredValue851 = ((com.spire.presentation.packages.sprsuja)(recoveredValue850)).spr_u3181_();
                              int recoveredValue852 = (recoveredValue851 < recoveredValue516 ? -1 : recoveredValue851 == recoveredValue516 ? 0 : 1);
                              float recoveredValue859;
                              joinrecoveredValue853: {
                        if (recoveredValue852 >= 0) {
                                 recoveredValue859 = (float)(recoveredValue516);
                                 break joinrecoveredValue853;
                              } else {
                                 com.spire.presentation.packages.sprsuja recoveredValue855 = ((com.spire.presentation.packages.sprsqr)(recoveredValue849)).spr_u25A8__u21A0_();
                                 float recoveredValue856 = ((com.spire.presentation.packages.sprsuja)(recoveredValue855)).spr_u3181_();
                                 float recoveredValue857 = recoveredValue856;
                                 recoveredValue859 = (float)(recoveredValue857);
                                 break joinrecoveredValue853;
                              }
                              }
                              com.spire.presentation.packages.sprsuja recoveredValue860 = ((com.spire.presentation.packages.sprsqr)(recoveredValue849)).spr_u25A8__u21A0_();
                              float recoveredValue861 = ((com.spire.presentation.packages.sprsuja)(recoveredValue860)).spr_u3181_();
                              int recoveredValue862 = (recoveredValue861 > recoveredValue517 ? 1 : recoveredValue861 == recoveredValue517 ? 0 : -1);
                              if (recoveredValue862 <= 0) {
                                 float recoveredValue863 = (float)(recoveredValue859);
                                 float recoveredValue864 = (float)(recoveredValue517);
                                 recoveredValue516 = recoveredValue863;
                                 recoveredValue517 = recoveredValue864;
                                 continue looprecoveredValue518;
                              } else {
                                 com.spire.presentation.packages.sprsuja recoveredValue865 = ((com.spire.presentation.packages.sprsqr)(recoveredValue849)).spr_u25A8__u21A0_();
                                 float recoveredValue866 = ((com.spire.presentation.packages.sprsuja)(recoveredValue865)).spr_u3181_();
                                 float recoveredValue867 = recoveredValue866;
                                 float recoveredValue868 = (float)(recoveredValue859);
                                 float recoveredValue869 = (float)(recoveredValue867);
                                 recoveredValue516 = recoveredValue868;
                                 recoveredValue517 = recoveredValue869;
                                 continue looprecoveredValue518;
                              }
                           }
                        }
                     } else {
                        java.lang.Object recoveredValue870 = ((java.util.Iterator)(recoveredValue509)).next();
                        com.spire.presentation.packages.sprsqr recoveredValue871 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue870));
                        com.spire.presentation.packages.sprsqr recoveredValue872 = recoveredValue871;
                        com.spire.presentation.packages.sprsuja recoveredValue873 = ((com.spire.presentation.packages.sprsqr)(recoveredValue871)).spr_u25A8__u21A0_();
                        float recoveredValue874 = ((com.spire.presentation.packages.sprsuja)(recoveredValue873)).spr_u2546__uFEFF__u2014_();
                        int recoveredValue875 = (recoveredValue874 < recoveredValue510 ? -1 : recoveredValue874 == recoveredValue510 ? 0 : 1);
                        float recoveredValue882;
                        joinrecoveredValue876: {
                  if (recoveredValue875 >= 0) {
                           recoveredValue882 = (float)(recoveredValue510);
                           break joinrecoveredValue876;
                        } else {
                           com.spire.presentation.packages.sprsuja recoveredValue878 = ((com.spire.presentation.packages.sprsqr)(recoveredValue872)).spr_u25A8__u21A0_();
                           float recoveredValue879 = ((com.spire.presentation.packages.sprsuja)(recoveredValue878)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue880 = recoveredValue879;
                           recoveredValue882 = (float)(recoveredValue880);
                           break joinrecoveredValue876;
                        }
                        }
                        com.spire.presentation.packages.sprsuja recoveredValue883 = ((com.spire.presentation.packages.sprsqr)(recoveredValue872)).spr_u25A8__u21A0_();
                        float recoveredValue884 = ((com.spire.presentation.packages.sprsuja)(recoveredValue883)).spr_u2546__uFEFF__u2014_();
                        int recoveredValue885 = (recoveredValue884 > recoveredValue511 ? 1 : recoveredValue884 == recoveredValue511 ? 0 : -1);
                        if (recoveredValue885 <= 0) {
                           float recoveredValue886 = (float)(recoveredValue882);
                           float recoveredValue887 = (float)(recoveredValue511);
                           recoveredValue510 = recoveredValue886;
                           recoveredValue511 = recoveredValue887;
                           continue looprecoveredValue512;
                        } else {
                           com.spire.presentation.packages.sprsuja recoveredValue888 = ((com.spire.presentation.packages.sprsqr)(recoveredValue872)).spr_u25A8__u21A0_();
                           float recoveredValue889 = ((com.spire.presentation.packages.sprsuja)(recoveredValue888)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue890 = recoveredValue889;
                           float recoveredValue891 = (float)(recoveredValue882);
                           float recoveredValue892 = (float)(recoveredValue890);
                           recoveredValue510 = recoveredValue891;
                           recoveredValue511 = recoveredValue892;
                           continue looprecoveredValue512;
                        }
                     }
                  }
               } else {
                  boolean recoveredValue893 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2534__u2540_();
                  if ((recoveredValue893 ? 1 : 0) != 0) {
                     float recoveredValue894 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u222B__u00AC_();
                     long recoveredValue895 = (long)(recoveredValue894);
                     long recoveredValue896 = recoveredValue895;
                     float recoveredValue897 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2525__uFEFF__u2014_();
                     long recoveredValue898 = (long)(recoveredValue897);
                     long recoveredValue899 = recoveredValue898;
                     com.spire.presentation.packages.sprvrx recoveredValue901 = new com.spire.presentation.packages.sprvrx();
                     com.spire.presentation.packages.sprvrx recoveredValue902 = recoveredValue901;
                     com.spire.presentation.packages.sprgeja recoveredValue903 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                     com.spire.presentation.packages.sprgeja recoveredValue904 = com.spire.presentation.packages.sprgeja.spr_u2031_;
                     com.spire.presentation.packages.sprvrx recoveredValue946;
                     joinrecoveredValue905: {
               if (((java.lang.Object)(recoveredValue903)) == ((java.lang.Object)(recoveredValue904))) {
                        com.spire.presentation.packages.sprvrx recoveredValue906 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                        com.spire.presentation.packages.sprvrx recoveredValue907 = recoveredValue906;
                        recoveredValue946 = (com.spire.presentation.packages.sprvrx)(recoveredValue907);
                        break joinrecoveredValue905;
                     } else {
                        com.spire.presentation.packages.sprgeja recoveredValue909 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                        float recoveredValue910 = ((com.spire.presentation.packages.sprgeja)(recoveredValue909)).spr_u222B__u00AC_();
                        int recoveredValue911 = (recoveredValue910 > 1000.0F ? 1 : recoveredValue910 == 1000.0F ? 0 : -1);
                        if (recoveredValue911 == 0) {
                           com.spire.presentation.packages.sprvrx recoveredValue912 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                           com.spire.presentation.packages.sprvrx recoveredValue913 = recoveredValue912;
                           recoveredValue946 = (com.spire.presentation.packages.sprvrx)(recoveredValue913);
                           break joinrecoveredValue905;
                        } else {
                           com.spire.presentation.packages.sprgeja recoveredValue915 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                           float recoveredValue916 = ((com.spire.presentation.packages.sprgeja)(recoveredValue915)).spr_u2525__uFEFF__u2014_();
                           int recoveredValue917 = (recoveredValue916 > 1000.0F ? 1 : recoveredValue916 == 1000.0F ? 0 : -1);
                           if (recoveredValue917 == 0) {
                              com.spire.presentation.packages.sprvrx recoveredValue918 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                              com.spire.presentation.packages.sprvrx recoveredValue919 = recoveredValue918;
                              recoveredValue946 = (com.spire.presentation.packages.sprvrx)(recoveredValue919);
                              break joinrecoveredValue905;
                           } else {
                              com.spire.presentation.packages.sprvrx recoveredValue921 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                              com.spire.presentation.packages.sprgeja recoveredValue922 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                              com.spire.presentation.packages.sprvrx recoveredValue923 = this.spr_u3181__u2542_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsqr>)(recoveredValue921), (com.spire.presentation.packages.sprgeja)(recoveredValue922));
                              com.spire.presentation.packages.sprvrx recoveredValue924 = recoveredValue923;
                              int recoveredValue925 = ((com.spire.presentation.packages.sprvrx)(recoveredValue923)).size();
                              if (!(recoveredValue925 != 0)) {
                                 return;
                              }
                              int recoveredValue926 = ((com.spire.presentation.packages.sprvrx)(recoveredValue924)).size();
                              if (recoveredValue926 != 4) {
                                 recoveredValue946 = (com.spire.presentation.packages.sprvrx)(recoveredValue924);
                                 break joinrecoveredValue905;
                              } else {
                                 java.lang.Object recoveredValue928 = ((com.spire.presentation.packages.sprvrx)(recoveredValue924)).get((int)(0));
                                 com.spire.presentation.packages.sprsqr recoveredValue929 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue928));
                                 com.spire.presentation.packages.sprsuja recoveredValue930 = ((com.spire.presentation.packages.sprsqr)(recoveredValue929)).spr_u25A8__u21A0_();
                                 java.lang.Object recoveredValue931 = ((com.spire.presentation.packages.sprvrx)(recoveredValue924)).get((int)(3));
                                 com.spire.presentation.packages.sprsqr recoveredValue932 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue931));
                                 com.spire.presentation.packages.sprsuja recoveredValue933 = ((com.spire.presentation.packages.sprsqr)(recoveredValue932)).spr_u25A8__u21A0_();
                                 boolean recoveredValue934 = ((com.spire.presentation.packages.sprsuja)(recoveredValue930)).equals((java.lang.Object)(recoveredValue933));
                                 if ((recoveredValue934 ? 1 : 0) == 0) {
                                    recoveredValue946 = (com.spire.presentation.packages.sprvrx)(recoveredValue924);
                                    break joinrecoveredValue905;
                                 } else {
                                    com.spire.presentation.packages.sprvrx recoveredValue937 = new com.spire.presentation.packages.sprvrx();
                                    com.spire.presentation.packages.sprvrx recoveredValue938 = recoveredValue937;
                                    java.lang.Object recoveredValue939 = ((com.spire.presentation.packages.sprvrx)(recoveredValue924)).get((int)(1));
                                    boolean recoveredValue940 = ((com.spire.presentation.packages.sprvrx)(recoveredValue937)).add((java.lang.Object)(recoveredValue939));
                                    java.lang.Object recoveredValue941 = ((com.spire.presentation.packages.sprvrx)(recoveredValue924)).get((int)(0));
                                    boolean recoveredValue942 = ((com.spire.presentation.packages.sprvrx)(recoveredValue938)).add((java.lang.Object)(recoveredValue941));
                                    java.lang.Object recoveredValue943 = ((com.spire.presentation.packages.sprvrx)(recoveredValue924)).get((int)(2));
                                    boolean recoveredValue944 = ((com.spire.presentation.packages.sprvrx)(recoveredValue938)).add((java.lang.Object)(recoveredValue943));
                                    ((com.spire.presentation.packages.sprvrx)(recoveredValue924)).clear();
                                    ((com.spire.presentation.packages.sprvrx)(recoveredValue924)).spr_u2500__u2584_((com.spire.presentation.packages.sprqq)(recoveredValue938));
                                    recoveredValue946 = (com.spire.presentation.packages.sprvrx)(recoveredValue924);
                                    break joinrecoveredValue905;
                                 }
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue947 = 0;
                     float recoveredValue948 = 3.4028234663852886e+38F;
                     float recoveredValue949 = 3.4028234663852886e+38F;
                     float recoveredValue950 = 1.401298464324817e-45F;
                     float recoveredValue951 = 1.401298464324817e-45F;
                     java.util.Iterator recoveredValue952 = ((com.spire.presentation.packages.sprvrx)(recoveredValue946)).iterator();
                     java.util.Iterator recoveredValue953 = recoveredValue952;
                     float recoveredValue954 = (float)(recoveredValue948);
                     float recoveredValue955 = (float)(recoveredValue950);
                     looprecoveredValue956: while (true) {
                        boolean recoveredValue957 = ((java.util.Iterator)(recoveredValue953)).hasNext();
                        if ((recoveredValue957 ? 1 : 0) == 0) {
                           java.util.Iterator recoveredValue958 = ((com.spire.presentation.packages.sprvrx)(recoveredValue946)).iterator();
                           java.util.Iterator recoveredValue959 = recoveredValue958;
                           float recoveredValue960 = (float)(recoveredValue949);
                           float recoveredValue961 = (float)(recoveredValue951);
                           looprecoveredValue962: while (true) {
                              boolean recoveredValue963 = ((java.util.Iterator)(recoveredValue959)).hasNext();
                              if ((recoveredValue963 ? 1 : 0) == 0) {
                                 float recoveredValue964 = (recoveredValue954 * 12700.0F);
                                 float recoveredValue965 = recoveredValue964;
                                 float recoveredValue966 = (recoveredValue960 * 12700.0F);
                                 float recoveredValue967 = recoveredValue966;
                                 com.spire.presentation.packages.sprvrx recoveredValue969 = new com.spire.presentation.packages.sprvrx();
                                 com.spire.presentation.packages.sprvrx recoveredValue970 = recoveredValue969;
                                 int recoveredValue971 = ((com.spire.presentation.packages.sprvrx)(recoveredValue946)).size();
                                 int recoveredValue972 = (recoveredValue971 * 2);
                                 long[] recoveredValue973 = new long[recoveredValue972];
                                 long[] recoveredValue974 = recoveredValue973;
                                 java.util.Iterator recoveredValue975 = ((com.spire.presentation.packages.sprvrx)(recoveredValue946)).iterator();
                                 java.util.Iterator recoveredValue976 = recoveredValue975;
                                 looprecoveredValue977: while (true) {
                                    int recoveredValue978 = (int)(recoveredValue947);
                                    java.util.Iterator recoveredValue979 = (java.util.Iterator)(recoveredValue976);
                                    looprecoveredValue980: while (true) {
                                       boolean recoveredValue981 = ((java.util.Iterator)(recoveredValue979)).hasNext();
                                       if ((recoveredValue981 ? 1 : 0) == 0) {
                                          int recoveredValue982 = 1;
                                          int recoveredValue983 = 0;
                                          int recoveredValue984 = 0;
                                          int recoveredValue985 = (int)(recoveredValue982);
                                          int recoveredValue986 = (int)(recoveredValue983);
                                          int recoveredValue987 = (int)(recoveredValue984);
                                          int recoveredValue988 = (int)(0);
                                          looprecoveredValue989: while (true) {
                                             int recoveredValue990 = ((com.spire.presentation.packages.sprvrx)(recoveredValue946)).size();
                                             if (recoveredValue988 >= recoveredValue990) {
                                                int recoveredValue991 = ((com.spire.presentation.packages.sprvrx)(recoveredValue970)).size();
                                                com.spire.presentation.packages.sprwica[] recoveredValue992 = new com.spire.presentation.packages.sprwica[recoveredValue991];
                                                com.spire.presentation.packages.sprwica[] recoveredValue993 = recoveredValue992;
                                                int recoveredValue994 = 0;
                                                int recoveredValue995 = (int)(recoveredValue994);
                                                int recoveredValue996 = (int)(0);
                                                looprecoveredValue997: while (true) {
                                                   int recoveredValue998 = ((com.spire.presentation.packages.sprvrx)(recoveredValue970)).size();
                                                   if (recoveredValue996 >= recoveredValue998) {
                                                      com.spire.presentation.packages.sprgeja recoveredValue1010 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)((new com.spire.presentation.packages.sprsuja((float)(((recoveredValue965 / 12700.0F))), (float)(((recoveredValue967 / 12700.0F)))))), (com.spire.presentation.packages.sprphja)((new com.spire.presentation.packages.sprphja((float)(((recoveredValue955 - ((recoveredValue965 / 12700.0F))))), (float)(((recoveredValue961 - ((recoveredValue967 / 12700.0F)))))))));
                                                      com.spire.presentation.packages.sprgeja recoveredValue1011 = recoveredValue1010;
                                                      com.spire.presentation.packages.sprsjca recoveredValue1020 = new com.spire.presentation.packages.sprsjca((com.spire.presentation.packages.sprwica[])(recoveredValue993), (long[])(recoveredValue974), (long)(((((long)((((com.spire.presentation.packages.sprgeja)(recoveredValue1011)).spr_u222B__u00AC_()))) * 12700L))), (long)(((((long)((((com.spire.presentation.packages.sprgeja)(recoveredValue1011)).spr_u2525__uFEFF__u2014_()))) * 12700L))), (com.spire.presentation.packages.sprlpca)((com.spire.presentation.packages.sprlpca.spr_u203C_)), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                                                      com.spire.presentation.packages.sprsjca recoveredValue1021 = recoveredValue1020;
                                                      com.spire.presentation.packages.sprsjca[] recoveredValue1022 = new com.spire.presentation.packages.sprsjca[1];
                                                      com.spire.presentation.packages.sprsjca[] recoveredValue1023 = recoveredValue1022;
                                                      ((java.lang.Object[])(recoveredValue1022))[0] = recoveredValue1021;
                                                      com.spire.presentation.ShapeAdjust[] recoveredValue1024 = new com.spire.presentation.ShapeAdjust[0];
                                                      com.spire.presentation.ShapeAdjust[] recoveredValue1025 = recoveredValue1024;
                                                      com.spire.presentation.packages.sprmlz[] recoveredValue1026 = new com.spire.presentation.packages.sprmlz[0];
                                                      com.spire.presentation.packages.sprmlz[] recoveredValue1027 = recoveredValue1026;
                                                      com.spire.presentation.packages.sprepr recoveredValue1029 = new com.spire.presentation.packages.sprepr((com.spire.presentation.ShapeAdjust[])(recoveredValue1025), (com.spire.presentation.packages.sprmlz[])(recoveredValue1027), (com.spire.presentation.packages.sprhoz[])(null), (com.spire.presentation.packages.spripz[])(null), (com.spire.presentation.packages.sprsjca[])(recoveredValue1023), (com.spire.presentation.packages.sprgoz)(null), (com.spire.presentation.packages.sprgoz)(null));
                                                      com.spire.presentation.packages.sprepr recoveredValue1030 = recoveredValue1029;
                                                      java.lang.Object recoveredValue1031 = null;
                                                      com.spire.presentation.IAutoShape recoveredValue1032 = (com.spire.presentation.IAutoShape)((com.spire.presentation.IAutoShape)(recoveredValue1031));
                                                      com.spire.presentation.IAutoShape recoveredValue1043;
                                                      tryExitrecoveredValue1033: {
                                                try {
                                                         com.spire.presentation.ShapeCollection recoveredValue1034 = ((com.spire.presentation.ISlide)(arg1)).getShapes();
                                                         com.spire.presentation.ShapeType recoveredValue1035 = com.spire.presentation.ShapeType.CUSTOM;
                                                         com.spire.presentation.IAutoShape recoveredValue1036 = ((com.spire.presentation.ShapeCollection)(recoveredValue1034)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue1035), (com.spire.presentation.packages.sprgeja)(recoveredValue1011));
                                                         com.spire.presentation.IAutoShape recoveredValue1037 = recoveredValue1036;
                                                         recoveredValue1032 = (com.spire.presentation.IAutoShape)(recoveredValue1037);
                                                         com.spire.presentation.ShapeNode recoveredValue1038 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue1036));
                                                         ((com.spire.presentation.ShapeNode)(recoveredValue1038)).spr_u2031_ = recoveredValue1030;
                                                         recoveredValue1043 = (com.spire.presentation.IAutoShape)(recoveredValue1037);
                                                         break tryExitrecoveredValue1033;
                                                      } catch (java.lang.Exception recoveredValue1040) {
                                                         com.spire.presentation.IAutoShape recoveredValue1041 = recoveredValue1032;
                                                         recoveredValue1043 = (com.spire.presentation.IAutoShape)(recoveredValue1041);
                                                         break tryExitrecoveredValue1033;
                                                      }
                                                      }
                                                      float recoveredValue1044 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
                                                      int recoveredValue1045 = (recoveredValue1044 > 0.0F ? 1 : recoveredValue1044 == 0.0F ? 0 : -1);
                                                      joinrecoveredValue1046: {
                                                if (recoveredValue1045 != 0) {
                                                         com.spire.presentation.TextLineFormat recoveredValue1047 = ((com.spire.presentation.IShape)(recoveredValue1043)).getLine();
                                                         float recoveredValue1048 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
                                                         double recoveredValue1049 = (double)(recoveredValue1048);
                                                         ((com.spire.presentation.TextLineFormat)(recoveredValue1047)).setWidth((double)(recoveredValue1049));
                                                         com.spire.presentation.TextLineFormat recoveredValue1050 = ((com.spire.presentation.IShape)(recoveredValue1043)).getLine();
                                                         com.spire.presentation.drawing.FillFormatType recoveredValue1051 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                                         ((com.spire.presentation.TextLineFormat)(recoveredValue1050)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1051));
                                                         com.spire.presentation.TextLineFormat recoveredValue1052 = ((com.spire.presentation.IShape)(recoveredValue1043)).getLine();
                                                         com.spire.presentation.drawing.ColorFormat recoveredValue1053 = ((com.spire.presentation.TextLineFormat)(recoveredValue1052)).getSolidFillColor();
                                                         com.spire.presentation.packages.sprwbp recoveredValue1054 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u251C__u250F_();
                                                         int recoveredValue1055 = ((com.spire.presentation.packages.sprwbp)(recoveredValue1054)).spr_u2447__u2528_();
                                                         com.spire.presentation.packages.sprmqja recoveredValue1056 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue1055));
                                                         ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1053)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue1056));
                                                         float[] recoveredValue1057 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
                                                         int recoveredValue1058 = recoveredValue1057.length;
                                                         joinrecoveredValue1059: {
                                                   if (recoveredValue1058 <= 0) {
                                                            
                                                            break joinrecoveredValue1059;
                                                         } else {
                                                            com.spire.presentation.TextLineFormat recoveredValue1061 = ((com.spire.presentation.IShape)(recoveredValue1043)).getLine();
                                                            com.spire.presentation.LineDashStyleType recoveredValue1062 = com.spire.presentation.LineDashStyleType.DASH;
                                                            ((com.spire.presentation.TextLineFormat)(recoveredValue1061)).setDashStyle((com.spire.presentation.LineDashStyleType)(recoveredValue1062));
                                                            com.spire.presentation.TextLineFormat recoveredValue1063 = ((com.spire.presentation.IShape)(recoveredValue1043)).getLine();
                                                            float[] recoveredValue1064 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
                                                            ((com.spire.presentation.TextLineFormat)(recoveredValue1063)).spr_u232D__u2520_((float[])(recoveredValue1064));
                                                            
                                                            break joinrecoveredValue1059;
                                                         }
                                                         }
                                                         
                                                         break joinrecoveredValue1046;
                                                      } else {
                                                         com.spire.presentation.TextLineFormat recoveredValue1067 = ((com.spire.presentation.IShape)(recoveredValue1043)).getLine();
                                                         ((com.spire.presentation.TextLineFormat)(recoveredValue1067)).setWidth((double)(0.0D));
                                                         com.spire.presentation.TextLineFormat recoveredValue1068 = ((com.spire.presentation.IShape)(recoveredValue1043)).getLine();
                                                         com.spire.presentation.drawing.FillFormatType recoveredValue1069 = com.spire.presentation.drawing.FillFormatType.NONE;
                                                         ((com.spire.presentation.TextLineFormat)(recoveredValue1068)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1069));
                                                         
                                                         break joinrecoveredValue1046;
                                                      }
                                                      }
                                                      com.spire.presentation.packages.sprpip recoveredValue1071 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                      joinrecoveredValue1072: {
                                                if (recoveredValue1071 == null) {
                                                         com.spire.presentation.drawing.FillFormat recoveredValue1073 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                         com.spire.presentation.drawing.FillFormatType recoveredValue1074 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                                         ((com.spire.presentation.drawing.FillFormat)(recoveredValue1073)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1074));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue1075 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                         com.spire.presentation.drawing.ColorFormat recoveredValue1076 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1075)).getSolidColor();
                                                         com.spire.presentation.packages.sprmqja recoveredValue1077 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u253B__u2026_();
                                                         ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1076)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue1077));
                                                         
                                                         break joinrecoveredValue1072;
                                                      } else {
                                                         com.spire.presentation.packages.sprpip recoveredValue1079 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         byte[] recoveredValue1080 = ((com.spire.presentation.packages.sprpip)(recoveredValue1079)).spr_u2013__u2508_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue1081 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2517__u252E_();
                                                         com.spire.presentation.packages.sprpip recoveredValue1082 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue1083 = ((com.spire.presentation.packages.sprpip)(recoveredValue1082)).spr_u203B__u2122_();
                                                         byte[] recoveredValue1084 = this.spr_u25A5__u2542_((byte[])(recoveredValue1080), (com.spire.presentation.packages.sprqgp)(recoveredValue1081), (com.spire.presentation.packages.sprqgp)(recoveredValue1083));
                                                         byte[] recoveredValue1085 = recoveredValue1084;
                                                         com.spire.presentation.packages.sprpdja recoveredValue1087 = new com.spire.presentation.packages.sprpdja((byte[])(recoveredValue1085));
                                                         com.spire.presentation.packages.sprpdja recoveredValue1088 = recoveredValue1087;
                                                         com.spire.presentation.Presentation recoveredValue1089 = ((com.spire.presentation.ISlide)(arg1)).getPresentation();
                                                         com.spire.presentation.collections.ImageCollection recoveredValue1090 = ((com.spire.presentation.Presentation)(recoveredValue1089)).getImages();
                                                         com.spire.presentation.drawing.IImageData recoveredValue1091 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue1090)).spr_u2580__u3004_((com.spire.presentation.packages.spreen)(recoveredValue1088));
                                                         com.spire.presentation.drawing.IImageData recoveredValue1092 = recoveredValue1091;
                                                         com.spire.presentation.drawing.FillFormat recoveredValue1093 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                         com.spire.presentation.drawing.FillFormatType recoveredValue1094 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                                                         ((com.spire.presentation.drawing.FillFormat)(recoveredValue1093)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1094));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue1095 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue1096 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1095)).getPictureFill();
                                                         com.spire.presentation.PictureShape recoveredValue1097 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1096)).getPicture();
                                                         ((com.spire.presentation.PictureShape)(recoveredValue1097)).setEmbedImage((com.spire.presentation.drawing.IImageData)(recoveredValue1092));
                                                         com.spire.presentation.packages.sprpip recoveredValue1098 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue1099 = ((com.spire.presentation.packages.sprpip)(recoveredValue1098)).spr_u203B__u2122_();
                                                         float recoveredValue1100 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1099)).spr_u254B__u2527_();
                                                         float recoveredValue1101 = java.lang.Math.abs((float)(recoveredValue1100));
                                                         int recoveredValue1102 = (recoveredValue1101 < 1.0F ? -1 : recoveredValue1101 == 1.0F ? 0 : 1);
                                                         if (recoveredValue1102 > 0) {
                                                            com.spire.presentation.drawing.FillFormat recoveredValue1103 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue1104 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1103)).getPictureFill();
                                                            com.spire.presentation.drawing.PictureFillType recoveredValue1105 = com.spire.presentation.drawing.PictureFillType.TILE;
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1104)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue1105));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue1106 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue1107 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1106)).getPictureFill();
                                                            com.spire.presentation.packages.sprpip recoveredValue1108 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue1109 = ((com.spire.presentation.packages.sprpip)(recoveredValue1108)).spr_u203B__u2122_();
                                                            float recoveredValue1110 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1109)).spr_u254B__u2527_();
                                                            float recoveredValue1111 = java.lang.Math.abs((float)(recoveredValue1110));
                                                            float recoveredValue1112 = (recoveredValue1111 * 1.3333300352096558F);
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1107)).setScaleX((float)(recoveredValue1112));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue1113 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue1114 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1113)).getPictureFill();
                                                            com.spire.presentation.packages.sprpip recoveredValue1115 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue1116 = ((com.spire.presentation.packages.sprpip)(recoveredValue1115)).spr_u203B__u2122_();
                                                            float recoveredValue1117 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1116)).spr_u2539__u2527_();
                                                            float recoveredValue1118 = java.lang.Math.abs((float)(recoveredValue1117));
                                                            float recoveredValue1119 = (recoveredValue1118 * 1.3333300352096558F);
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1114)).setScaleY((float)(recoveredValue1119));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue1120 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue1121 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1120)).getPictureFill();
                                                            com.spire.presentation.packages.sprpip recoveredValue1122 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue1123 = ((com.spire.presentation.packages.sprpip)(recoveredValue1122)).spr_u203B__u2122_();
                                                            float recoveredValue1124 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1123)).spr_u251F__u2520_();
                                                            float recoveredValue1125 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1011)).spr_u2546__uFEFF__u2014_();
                                                            float recoveredValue1126 = (recoveredValue1124 - recoveredValue1125);
                                                            double recoveredValue1127 = (double)(recoveredValue1126);
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1121)).setHorizontalOffset((double)(recoveredValue1127));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue1128 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue1129 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1128)).getPictureFill();
                                                            com.spire.presentation.packages.sprpip recoveredValue1130 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue1131 = ((com.spire.presentation.packages.sprpip)(recoveredValue1130)).spr_u203B__u2122_();
                                                            float recoveredValue1132 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1131)).spr_u2505__u2527_();
                                                            float recoveredValue1133 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1011)).spr_u3181_();
                                                            float recoveredValue1134 = (recoveredValue1132 - recoveredValue1133);
                                                            double recoveredValue1135 = (double)(recoveredValue1134);
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1129)).setVerticalOffset((double)(recoveredValue1135));
                                                            
                                                            break joinrecoveredValue1072;
                                                         } else {
                                                            com.spire.presentation.packages.sprpip recoveredValue1137 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue1138 = ((com.spire.presentation.packages.sprpip)(recoveredValue1137)).spr_u203B__u2122_();
                                                            float recoveredValue1139 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1138)).spr_u2539__u2527_();
                                                            float recoveredValue1140 = java.lang.Math.abs((float)(recoveredValue1139));
                                                            int recoveredValue1141 = (recoveredValue1140 < 1.0F ? -1 : recoveredValue1140 == 1.0F ? 0 : 1);
                                                            if (recoveredValue1141 > 0) {
                                                               com.spire.presentation.drawing.FillFormat recoveredValue1142 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                               com.spire.presentation.drawing.PictureFillFormat recoveredValue1143 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1142)).getPictureFill();
                                                               com.spire.presentation.drawing.PictureFillType recoveredValue1144 = com.spire.presentation.drawing.PictureFillType.TILE;
                                                               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1143)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue1144));
                                                               com.spire.presentation.drawing.FillFormat recoveredValue1145 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                               com.spire.presentation.drawing.PictureFillFormat recoveredValue1146 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1145)).getPictureFill();
                                                               com.spire.presentation.packages.sprpip recoveredValue1147 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                               com.spire.presentation.packages.sprqgp recoveredValue1148 = ((com.spire.presentation.packages.sprpip)(recoveredValue1147)).spr_u203B__u2122_();
                                                               float recoveredValue1149 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1148)).spr_u254B__u2527_();
                                                               float recoveredValue1150 = java.lang.Math.abs((float)(recoveredValue1149));
                                                               float recoveredValue1151 = (recoveredValue1150 * 1.3333300352096558F);
                                                               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1146)).setScaleX((float)(recoveredValue1151));
                                                               com.spire.presentation.drawing.FillFormat recoveredValue1152 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                               com.spire.presentation.drawing.PictureFillFormat recoveredValue1153 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1152)).getPictureFill();
                                                               com.spire.presentation.packages.sprpip recoveredValue1154 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                               com.spire.presentation.packages.sprqgp recoveredValue1155 = ((com.spire.presentation.packages.sprpip)(recoveredValue1154)).spr_u203B__u2122_();
                                                               float recoveredValue1156 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1155)).spr_u2539__u2527_();
                                                               float recoveredValue1157 = java.lang.Math.abs((float)(recoveredValue1156));
                                                               float recoveredValue1158 = (recoveredValue1157 * 1.3333300352096558F);
                                                               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1153)).setScaleY((float)(recoveredValue1158));
                                                               com.spire.presentation.drawing.FillFormat recoveredValue1159 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                               com.spire.presentation.drawing.PictureFillFormat recoveredValue1160 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1159)).getPictureFill();
                                                               com.spire.presentation.packages.sprpip recoveredValue1161 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                               com.spire.presentation.packages.sprqgp recoveredValue1162 = ((com.spire.presentation.packages.sprpip)(recoveredValue1161)).spr_u203B__u2122_();
                                                               float recoveredValue1163 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1162)).spr_u251F__u2520_();
                                                               float recoveredValue1164 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1011)).spr_u2546__uFEFF__u2014_();
                                                               float recoveredValue1165 = (recoveredValue1163 - recoveredValue1164);
                                                               double recoveredValue1166 = (double)(recoveredValue1165);
                                                               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1160)).setHorizontalOffset((double)(recoveredValue1166));
                                                               com.spire.presentation.drawing.FillFormat recoveredValue1167 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                               com.spire.presentation.drawing.PictureFillFormat recoveredValue1168 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1167)).getPictureFill();
                                                               com.spire.presentation.packages.sprpip recoveredValue1169 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                               com.spire.presentation.packages.sprqgp recoveredValue1170 = ((com.spire.presentation.packages.sprpip)(recoveredValue1169)).spr_u203B__u2122_();
                                                               float recoveredValue1171 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1170)).spr_u2505__u2527_();
                                                               float recoveredValue1172 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1011)).spr_u3181_();
                                                               float recoveredValue1173 = (recoveredValue1171 - recoveredValue1172);
                                                               double recoveredValue1174 = (double)(recoveredValue1173);
                                                               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1168)).setVerticalOffset((double)(recoveredValue1174));
                                                               
                                                               break joinrecoveredValue1072;
                                                            } else {
                                                               com.spire.presentation.drawing.FillFormat recoveredValue1176 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                               com.spire.presentation.drawing.PictureFillFormat recoveredValue1177 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1176)).getPictureFill();
                                                               com.spire.presentation.drawing.PictureFillType recoveredValue1178 = com.spire.presentation.drawing.PictureFillType.STRETCH;
                                                               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1177)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue1178));
                                                               
                                                               break joinrecoveredValue1072;
                                                            }
                                                         }
                                                      }
                                                      }
                                                      boolean recoveredValue1180 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2542__u2540_();
                                                      if ((recoveredValue1180 ? 1 : 0) == 0) {
                                                         return;
                                                      } else {
                                                         com.spire.presentation.drawing.FillFormat recoveredValue1181 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                         com.spire.presentation.drawing.FillFormatType recoveredValue1182 = com.spire.presentation.drawing.FillFormatType.GRADIENT;
                                                         ((com.spire.presentation.drawing.FillFormat)(recoveredValue1181)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1182));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue1183 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                         com.spire.presentation.drawing.GradientFillFormat recoveredValue1184 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1183)).getGradient();
                                                         com.spire.presentation.drawing.GradientShapeType recoveredValue1185 = com.spire.presentation.drawing.GradientShapeType.LINEAR;
                                                         ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue1184)).setGradientShape((com.spire.presentation.drawing.GradientShapeType)(recoveredValue1185));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue1186 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                         com.spire.presentation.drawing.GradientFillFormat recoveredValue1187 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1186)).getGradient();
                                                         com.spire.presentation.LinearGradientFill recoveredValue1188 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue1187)).getLinearGradientFill();
                                                         float recoveredValue1189 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u250C__u00B6_();
                                                         ((com.spire.presentation.LinearGradientFill)(recoveredValue1188)).setAngle((float)(recoveredValue1189));
                                                         com.spire.presentation.packages.sprfmp[] recoveredValue1190 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2020__u250D_();
                                                         com.spire.presentation.packages.sprfmp[] recoveredValue1191 = recoveredValue1190;
                                                         int recoveredValue1192 = recoveredValue1190.length;
                                                         int recoveredValue1193 = recoveredValue1192;
                                                         int recoveredValue1194 = 0;
                                                         int recoveredValue1195 = (int)(recoveredValue1194);
                                                         int recoveredValue1196 = (int)(0);
                                                         looprecoveredValue1197: while (true) {
                                                            if (recoveredValue1196 >= recoveredValue1193) {
                                                               return;
                                                            } else {
                                                               com.spire.presentation.packages.sprfmp recoveredValue1198 = recoveredValue1191[recoveredValue1195];
                                                               com.spire.presentation.packages.sprfmp recoveredValue1199 = recoveredValue1198;
                                                               com.spire.presentation.drawing.FillFormat recoveredValue1200 = ((com.spire.presentation.IShape)(recoveredValue1043)).getFill();
                                                               com.spire.presentation.drawing.GradientFillFormat recoveredValue1201 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1200)).getGradient();
                                                               com.spire.presentation.collections.GradientStopCollection recoveredValue1202 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue1201)).getGradientStops();
                                                               float recoveredValue1203 = ((com.spire.presentation.packages.sprfmp)(recoveredValue1199)).spr_u25A6_();
                                                               com.spire.presentation.packages.sprwbp recoveredValue1204 = ((com.spire.presentation.packages.sprfmp)(recoveredValue1199)).spr_u224C__u00B6_();
                                                               int recoveredValue1205 = ((com.spire.presentation.packages.sprwbp)(recoveredValue1204)).spr_u2026__u00A9_();
                                                               com.spire.presentation.packages.sprwbp recoveredValue1206 = ((com.spire.presentation.packages.sprfmp)(recoveredValue1199)).spr_u224C__u00B6_();
                                                               int recoveredValue1207 = ((com.spire.presentation.packages.sprwbp)(recoveredValue1206)).spr_u2557__uFE3C_();
                                                               com.spire.presentation.packages.sprwbp recoveredValue1208 = ((com.spire.presentation.packages.sprfmp)(recoveredValue1199)).spr_u224C__u00B6_();
                                                               int recoveredValue1209 = ((com.spire.presentation.packages.sprwbp)(recoveredValue1208)).spr_u2584__u2020_();
                                                               com.spire.presentation.packages.sprwbp recoveredValue1210 = ((com.spire.presentation.packages.sprfmp)(recoveredValue1199)).spr_u224C__u00B6_();
                                                               int recoveredValue1211 = recoveredValue1195 + (1);
                                                               int recoveredValue1212 = ((com.spire.presentation.packages.sprwbp)(recoveredValue1210)).spr_u2512__u00AC_();
                                                               com.spire.presentation.packages.sprmqja recoveredValue1213 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue1205), (int)(recoveredValue1207), (int)(recoveredValue1209), (int)(recoveredValue1212));
                                                               boolean recoveredValue1214 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue1202)).spr_u2501__u3027_((float)(recoveredValue1203), (com.spire.presentation.packages.sprmqja)(recoveredValue1213));
                                                               int recoveredValue1215 = (int)(recoveredValue1211);
                                                               int recoveredValue1216 = (int)(recoveredValue1211);
                                                               recoveredValue1195 = recoveredValue1215;
                                                               recoveredValue1196 = recoveredValue1216;
                                                               continue looprecoveredValue1197;
                                                            }
                                                         }
                                                      }
                                                   } else {
                                                      java.lang.Object recoveredValue1217 = ((com.spire.presentation.packages.sprvrx)(recoveredValue970)).get((int)(recoveredValue995));
                                                      com.spire.presentation.packages.sprwica recoveredValue1218 = (com.spire.presentation.packages.sprwica)((java.lang.Object)(recoveredValue1217));
                                                      int recoveredValue1219 = recoveredValue995 + (1);
                                                      ((java.lang.Object[])(recoveredValue993))[recoveredValue995] = recoveredValue1218;
                                                      int recoveredValue1220 = (int)(recoveredValue1219);
                                                      int recoveredValue1221 = (int)(recoveredValue1219);
                                                      recoveredValue995 = recoveredValue1220;
                                                      recoveredValue996 = recoveredValue1221;
                                                      continue looprecoveredValue997;
                                                   }
                                                }
                                             } else {
                                                java.lang.Object recoveredValue1222 = ((com.spire.presentation.packages.sprvrx)(recoveredValue946)).get((int)(recoveredValue987));
                                                com.spire.presentation.packages.sprsqr recoveredValue1223 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue1222));
                                                com.spire.presentation.packages.sprsqr recoveredValue1224 = recoveredValue1223;
                                                int recoveredValue1256;
                                                int recoveredValue1257;
                                                joinrecoveredValue1225: {
                                          if (recoveredValue986 != 0) {
                                                   java.lang.String recoveredValue1226 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1224)).spr_u2514__u2022_();
                                                   java.lang.String recoveredValue1227 = "PsPolyLineSegment";
                                                   if (((java.lang.Object)(recoveredValue1226)) != ((java.lang.Object)(recoveredValue1227))) {
                                                      java.lang.String recoveredValue1228 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1224)).spr_u2514__u2022_();
                                                      java.lang.String recoveredValue1229 = "PsBezierSegment";
                                                      if (((java.lang.Object)(recoveredValue1228)) != ((java.lang.Object)(recoveredValue1229))) {
                                                         java.lang.String recoveredValue1230 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1224)).spr_u2514__u2022_();
                                                         java.lang.String recoveredValue1231 = "Close";
                                                         if (((java.lang.Object)(recoveredValue1230)) != ((java.lang.Object)(recoveredValue1231))) {
                                                            java.lang.String recoveredValue1232 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1224)).spr_u2514__u2022_();
                                                            java.lang.String recoveredValue1233 = "Close1";
                                                            if (((java.lang.Object)(recoveredValue1232)) != ((java.lang.Object)(recoveredValue1233))) {
                                                               recoveredValue1256 = (int)(recoveredValue985);
                                          recoveredValue1257 = (int)(recoveredValue986);
                                                               break joinrecoveredValue1225;
                                                            } else {
                                                               int recoveredValue1235 = 0;
                                                               recoveredValue1256 = (int)(recoveredValue985);
                                          recoveredValue1257 = (int)(recoveredValue1235);
                                                               break joinrecoveredValue1225;
                                                            }
                                                         } else {
                                                            com.spire.presentation.packages.sprwica recoveredValue1237 = com.spire.presentation.packages.sprwica.spr_u2031_;
                                                            boolean recoveredValue1238 = ((com.spire.presentation.packages.sprvrx)(recoveredValue970)).add((java.lang.Object)(recoveredValue1237));
                                                            int recoveredValue1239 = 0;
                                                            recoveredValue1256 = (int)(recoveredValue985);
                                          recoveredValue1257 = (int)(recoveredValue1239);
                                                            break joinrecoveredValue1225;
                                                         }
                                                      } else {
                                                         int recoveredValue1241 = (recoveredValue985 % 3);
                                                         joinrecoveredValue1242: {
                                                   if (recoveredValue1241 != 0) {
                                                            
                                                            break joinrecoveredValue1242;
                                                         } else {
                                                            com.spire.presentation.packages.sprwica recoveredValue1244 = com.spire.presentation.packages.sprwica.spr_u201C_;
                                                            boolean recoveredValue1245 = ((com.spire.presentation.packages.sprvrx)(recoveredValue970)).add((java.lang.Object)(recoveredValue1244));
                                                            
                                                            break joinrecoveredValue1242;
                                                         }
                                                         }
                                                         int recoveredValue1247 = recoveredValue985 + (1);
                                                         recoveredValue1256 = (int)(recoveredValue1247);
                                          recoveredValue1257 = (int)(recoveredValue986);
                                                         break joinrecoveredValue1225;
                                                      }
                                                   } else {
                                                      com.spire.presentation.packages.sprwica recoveredValue1249 = com.spire.presentation.packages.sprwica.spr_u201D_;
                                                      boolean recoveredValue1250 = ((com.spire.presentation.packages.sprvrx)(recoveredValue970)).add((java.lang.Object)(recoveredValue1249));
                                                      recoveredValue1256 = (int)(recoveredValue985);
                                          recoveredValue1257 = (int)(recoveredValue986);
                                                      break joinrecoveredValue1225;
                                                   }
                                                } else {
                                                   int recoveredValue1252 = recoveredValue986 + (1);
                                                   com.spire.presentation.packages.sprwica recoveredValue1253 = com.spire.presentation.packages.sprwica.spr_u2019_;
                                                   boolean recoveredValue1254 = ((com.spire.presentation.packages.sprvrx)(recoveredValue970)).add((java.lang.Object)(recoveredValue1253));
                                                   recoveredValue1256 = (int)(recoveredValue985);
                                          recoveredValue1257 = (int)(recoveredValue1252);
                                                   break joinrecoveredValue1225;
                                                }
                                                }
                                                int recoveredValue1258 = recoveredValue987 + (1);
                                                int recoveredValue1259 = (int)(recoveredValue1256);
                                                int recoveredValue1260 = (int)(recoveredValue1257);
                                                int recoveredValue1261 = (int)(recoveredValue1258);
                                                int recoveredValue1262 = (int)(recoveredValue1258);
                                                recoveredValue985 = recoveredValue1259;
                                                recoveredValue986 = recoveredValue1260;
                                                recoveredValue987 = recoveredValue1261;
                                                recoveredValue988 = recoveredValue1262;
                                                continue looprecoveredValue989;
                                             }
                                          }
                                       } else {
                                          java.lang.Object recoveredValue1263 = ((java.util.Iterator)(recoveredValue976)).next();
                                          com.spire.presentation.packages.sprsqr recoveredValue1264 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue1263));
                                          com.spire.presentation.packages.sprsqr recoveredValue1265 = recoveredValue1264;
                                          long recoveredValue1266 = 0L;
                                          long recoveredValue1267 = 0L;
                                          java.lang.String recoveredValue1268 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1265)).spr_u2514__u2022_();
                                          java.lang.String recoveredValue1269 = "Close";
                                          if (((java.lang.Object)(recoveredValue1268)) == ((java.lang.Object)(recoveredValue1269))) {
                                             continue looprecoveredValue977;
                                          } else {
                                             java.lang.String recoveredValue1270 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1265)).spr_u2514__u2022_();
                                             java.lang.String recoveredValue1271 = "Close1";
                                             if (((java.lang.Object)(recoveredValue1270)) != ((java.lang.Object)(recoveredValue1271))) {
                                                com.spire.presentation.packages.sprsuja recoveredValue1272 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1265)).spr_u25A8__u21A0_();
                                                float recoveredValue1273 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1272)).spr_u2546__uFEFF__u2014_();
                                                float recoveredValue1274 = (recoveredValue1273 * 12700.0F);
                                                float recoveredValue1275 = (recoveredValue1274 - recoveredValue965);
                                                long recoveredValue1276 = (long)(recoveredValue1275);
                                                long recoveredValue1277 = recoveredValue1276;
                                                com.spire.presentation.packages.sprsuja recoveredValue1278 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1265)).spr_u25A8__u21A0_();
                                                float recoveredValue1279 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1278)).spr_u3181_();
                                                float recoveredValue1280 = (recoveredValue1279 * 12700.0F);
                                                float recoveredValue1281 = (recoveredValue1280 - recoveredValue967);
                                                long recoveredValue1282 = (long)(recoveredValue1281);
                                                long recoveredValue1283 = recoveredValue1282;
                                                recoveredValue974[recoveredValue978] = recoveredValue1277;
                                                int recoveredValue1284 = (recoveredValue978 + 1);
                                                recoveredValue974[recoveredValue1284] = recoveredValue1283;
                                                int recoveredValue1285 = (recoveredValue978 + 2);
                                                int recoveredValue1286 = recoveredValue1285;
                                                int recoveredValue1287 = (int)(recoveredValue1286);
                                                java.util.Iterator recoveredValue1288 = (java.util.Iterator)(recoveredValue976);
                                                recoveredValue978 = recoveredValue1287;
                                                recoveredValue979 = recoveredValue1288;
                                                continue looprecoveredValue980;
                                             } else {
                                                int recoveredValue1289 = (int)(recoveredValue978);
                                                java.util.Iterator recoveredValue1290 = (java.util.Iterator)(recoveredValue976);
                                                recoveredValue978 = recoveredValue1289;
                                                recoveredValue979 = recoveredValue1290;
                                                continue looprecoveredValue980;
                                             }
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 java.lang.Object recoveredValue1291 = ((java.util.Iterator)(recoveredValue959)).next();
                                 com.spire.presentation.packages.sprsqr recoveredValue1292 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue1291));
                                 com.spire.presentation.packages.sprsqr recoveredValue1293 = recoveredValue1292;
                                 com.spire.presentation.packages.sprsuja recoveredValue1294 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1292)).spr_u25A8__u21A0_();
                                 float recoveredValue1295 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1294)).spr_u3181_();
                                 int recoveredValue1296 = (recoveredValue1295 < recoveredValue960 ? -1 : recoveredValue1295 == recoveredValue960 ? 0 : 1);
                                 float recoveredValue1303;
                                 joinrecoveredValue1297: {
                           if (recoveredValue1296 >= 0) {
                                    recoveredValue1303 = (float)(recoveredValue960);
                                    break joinrecoveredValue1297;
                                 } else {
                                    com.spire.presentation.packages.sprsuja recoveredValue1299 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1293)).spr_u25A8__u21A0_();
                                    float recoveredValue1300 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1299)).spr_u3181_();
                                    float recoveredValue1301 = recoveredValue1300;
                                    recoveredValue1303 = (float)(recoveredValue1301);
                                    break joinrecoveredValue1297;
                                 }
                                 }
                                 com.spire.presentation.packages.sprsuja recoveredValue1304 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1293)).spr_u25A8__u21A0_();
                                 float recoveredValue1305 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1304)).spr_u3181_();
                                 int recoveredValue1306 = (recoveredValue1305 > recoveredValue961 ? 1 : recoveredValue1305 == recoveredValue961 ? 0 : -1);
                                 if (recoveredValue1306 <= 0) {
                                    float recoveredValue1307 = (float)(recoveredValue1303);
                                    float recoveredValue1308 = (float)(recoveredValue961);
                                    recoveredValue960 = recoveredValue1307;
                                    recoveredValue961 = recoveredValue1308;
                                    continue looprecoveredValue962;
                                 } else {
                                    com.spire.presentation.packages.sprsuja recoveredValue1309 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1293)).spr_u25A8__u21A0_();
                                    float recoveredValue1310 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1309)).spr_u3181_();
                                    float recoveredValue1311 = recoveredValue1310;
                                    float recoveredValue1312 = (float)(recoveredValue1303);
                                    float recoveredValue1313 = (float)(recoveredValue1311);
                                    recoveredValue960 = recoveredValue1312;
                                    recoveredValue961 = recoveredValue1313;
                                    continue looprecoveredValue962;
                                 }
                              }
                           }
                        } else {
                           java.lang.Object recoveredValue1314 = ((java.util.Iterator)(recoveredValue953)).next();
                           com.spire.presentation.packages.sprsqr recoveredValue1315 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue1314));
                           com.spire.presentation.packages.sprsqr recoveredValue1316 = recoveredValue1315;
                           com.spire.presentation.packages.sprsuja recoveredValue1317 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1315)).spr_u25A8__u21A0_();
                           float recoveredValue1318 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1317)).spr_u2546__uFEFF__u2014_();
                           int recoveredValue1319 = (recoveredValue1318 < recoveredValue954 ? -1 : recoveredValue1318 == recoveredValue954 ? 0 : 1);
                           float recoveredValue1326;
                           joinrecoveredValue1320: {
                     if (recoveredValue1319 >= 0) {
                              recoveredValue1326 = (float)(recoveredValue954);
                              break joinrecoveredValue1320;
                           } else {
                              com.spire.presentation.packages.sprsuja recoveredValue1322 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1316)).spr_u25A8__u21A0_();
                              float recoveredValue1323 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1322)).spr_u2546__uFEFF__u2014_();
                              float recoveredValue1324 = recoveredValue1323;
                              recoveredValue1326 = (float)(recoveredValue1324);
                              break joinrecoveredValue1320;
                           }
                           }
                           com.spire.presentation.packages.sprsuja recoveredValue1327 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1316)).spr_u25A8__u21A0_();
                           float recoveredValue1328 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1327)).spr_u2546__uFEFF__u2014_();
                           int recoveredValue1329 = (recoveredValue1328 > recoveredValue955 ? 1 : recoveredValue1328 == recoveredValue955 ? 0 : -1);
                           if (recoveredValue1329 <= 0) {
                              float recoveredValue1330 = (float)(recoveredValue1326);
                              float recoveredValue1331 = (float)(recoveredValue955);
                              recoveredValue954 = recoveredValue1330;
                              recoveredValue955 = recoveredValue1331;
                              continue looprecoveredValue956;
                           } else {
                              com.spire.presentation.packages.sprsuja recoveredValue1332 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1316)).spr_u25A8__u21A0_();
                              float recoveredValue1333 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1332)).spr_u2546__uFEFF__u2014_();
                              float recoveredValue1334 = recoveredValue1333;
                              float recoveredValue1335 = (float)(recoveredValue1326);
                              float recoveredValue1336 = (float)(recoveredValue1334);
                              recoveredValue954 = recoveredValue1335;
                              recoveredValue955 = recoveredValue1336;
                              continue looprecoveredValue956;
                           }
                        }
                     }
                  } else {
                     float recoveredValue1337 = 3.4028234663852886e+38F;
                     float recoveredValue1338 = 3.4028234663852886e+38F;
                     float recoveredValue1339 = 1.401298464324817e-45F;
                     float recoveredValue1340 = 1.401298464324817e-45F;
                     com.spire.presentation.packages.sprvrx recoveredValue1341 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                     java.util.Iterator recoveredValue1342 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1341)).iterator();
                     java.util.Iterator recoveredValue1343 = recoveredValue1342;
                     float recoveredValue1344 = (float)(recoveredValue1337);
                     float recoveredValue1345 = (float)(recoveredValue1338);
                     float recoveredValue1346 = (float)(recoveredValue1339);
                     float recoveredValue1347 = (float)(recoveredValue1340);
                     looprecoveredValue1348: while (true) {
                        boolean recoveredValue1349 = ((java.util.Iterator)(recoveredValue1343)).hasNext();
                        if ((recoveredValue1349 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprgeja recoveredValue1359 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)((new com.spire.presentation.packages.sprsuja((float)(recoveredValue1344), (float)(recoveredValue1345)))), (com.spire.presentation.packages.sprphja)((new com.spire.presentation.packages.sprphja((float)((java.lang.Math.abs((float)(((recoveredValue1346 - recoveredValue1344)))))), (float)((java.lang.Math.abs((float)(((recoveredValue1347 - recoveredValue1345))))))))));
                           com.spire.presentation.packages.sprgeja recoveredValue1360 = recoveredValue1359;
                           java.lang.Object recoveredValue1361 = null;
                           java.lang.Object recoveredValue1362 = (java.lang.Object)((java.lang.Object)(recoveredValue1361));
                           com.spire.presentation.IAutoShape recoveredValue1372;
                           tryExitrecoveredValue1363: {
                     try {
                              com.spire.presentation.ShapeCollection recoveredValue1364 = ((com.spire.presentation.ISlide)(arg1)).getShapes();
                              com.spire.presentation.ShapeType recoveredValue1365 = com.spire.presentation.ShapeType.RECTANGLE;
                              com.spire.presentation.IAutoShape recoveredValue1366 = ((com.spire.presentation.ShapeCollection)(recoveredValue1364)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue1365), (com.spire.presentation.packages.sprgeja)(recoveredValue1360));
                              com.spire.presentation.IAutoShape recoveredValue1367 = recoveredValue1366;
                              recoveredValue1362 = (java.lang.Object)(recoveredValue1367);
                              recoveredValue1372 = (com.spire.presentation.IAutoShape)(recoveredValue1367);
                              break tryExitrecoveredValue1363;
                           } catch (java.lang.Exception recoveredValue1369) {
                              java.lang.Object recoveredValue1370 = recoveredValue1362;
                              recoveredValue1372 = (com.spire.presentation.IAutoShape)((com.spire.presentation.IAutoShape)(recoveredValue1370));
                              break tryExitrecoveredValue1363;
                           }
                           }
                           float recoveredValue1373 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
                           int recoveredValue1374 = (recoveredValue1373 > 0.0F ? 1 : recoveredValue1373 == 0.0F ? 0 : -1);
                           joinrecoveredValue1375: {
                     if (recoveredValue1374 != 0) {
                              com.spire.presentation.TextLineFormat recoveredValue1376 = ((com.spire.presentation.IShape)(recoveredValue1372)).getLine();
                              float recoveredValue1377 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
                              double recoveredValue1378 = (double)(recoveredValue1377);
                              ((com.spire.presentation.TextLineFormat)(recoveredValue1376)).setWidth((double)(recoveredValue1378));
                              com.spire.presentation.TextLineFormat recoveredValue1379 = ((com.spire.presentation.IShape)(recoveredValue1372)).getLine();
                              com.spire.presentation.drawing.FillFormatType recoveredValue1380 = com.spire.presentation.drawing.FillFormatType.SOLID;
                              ((com.spire.presentation.TextLineFormat)(recoveredValue1379)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1380));
                              com.spire.presentation.TextLineFormat recoveredValue1381 = ((com.spire.presentation.IShape)(recoveredValue1372)).getLine();
                              com.spire.presentation.drawing.ColorFormat recoveredValue1382 = ((com.spire.presentation.TextLineFormat)(recoveredValue1381)).getSolidFillColor();
                              com.spire.presentation.packages.sprwbp recoveredValue1383 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u251C__u250F_();
                              int recoveredValue1384 = ((com.spire.presentation.packages.sprwbp)(recoveredValue1383)).spr_u2447__u2528_();
                              com.spire.presentation.packages.sprmqja recoveredValue1385 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue1384));
                              ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1382)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue1385));
                              com.spire.presentation.TextLineFormat recoveredValue1386 = ((com.spire.presentation.IShape)(recoveredValue1372)).getLine();
                              com.spire.presentation.LineJoinType recoveredValue1387 = com.spire.presentation.LineJoinType.MITER;
                              ((com.spire.presentation.TextLineFormat)(recoveredValue1386)).setJoinStyle((com.spire.presentation.LineJoinType)(recoveredValue1387));
                              float[] recoveredValue1388 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
                              int recoveredValue1389 = recoveredValue1388.length;
                              joinrecoveredValue1390: {
                        if (recoveredValue1389 <= 0) {
                                 
                                 break joinrecoveredValue1390;
                              } else {
                                 com.spire.presentation.TextLineFormat recoveredValue1392 = ((com.spire.presentation.IShape)(recoveredValue1372)).getLine();
                                 com.spire.presentation.LineDashStyleType recoveredValue1393 = com.spire.presentation.LineDashStyleType.DASH;
                                 ((com.spire.presentation.TextLineFormat)(recoveredValue1392)).setDashStyle((com.spire.presentation.LineDashStyleType)(recoveredValue1393));
                                 com.spire.presentation.TextLineFormat recoveredValue1394 = ((com.spire.presentation.IShape)(recoveredValue1372)).getLine();
                                 float[] recoveredValue1395 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
                                 ((com.spire.presentation.TextLineFormat)(recoveredValue1394)).spr_u232D__u2520_((float[])(recoveredValue1395));
                                 
                                 break joinrecoveredValue1390;
                              }
                              }
                              
                              break joinrecoveredValue1375;
                           } else {
                              com.spire.presentation.TextLineFormat recoveredValue1398 = ((com.spire.presentation.IShape)(recoveredValue1372)).getLine();
                              ((com.spire.presentation.TextLineFormat)(recoveredValue1398)).setWidth((double)(0.0D));
                              com.spire.presentation.TextLineFormat recoveredValue1399 = ((com.spire.presentation.IShape)(recoveredValue1372)).getLine();
                              com.spire.presentation.drawing.FillFormatType recoveredValue1400 = com.spire.presentation.drawing.FillFormatType.NONE;
                              ((com.spire.presentation.TextLineFormat)(recoveredValue1399)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1400));
                              
                              break joinrecoveredValue1375;
                           }
                           }
                           com.spire.presentation.packages.sprpip recoveredValue1402 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                           joinrecoveredValue1403: {
                     if (recoveredValue1402 == null) {
                              com.spire.presentation.drawing.FillFormat recoveredValue1404 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                              com.spire.presentation.drawing.FillFormatType recoveredValue1405 = com.spire.presentation.drawing.FillFormatType.SOLID;
                              ((com.spire.presentation.drawing.FillFormat)(recoveredValue1404)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1405));
                              com.spire.presentation.drawing.FillFormat recoveredValue1406 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                              com.spire.presentation.drawing.ColorFormat recoveredValue1407 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1406)).getSolidColor();
                              com.spire.presentation.packages.sprmqja recoveredValue1408 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u253B__u2026_();
                              ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1407)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue1408));
                              
                              break joinrecoveredValue1403;
                           } else {
                              com.spire.presentation.packages.sprpip recoveredValue1410 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                              byte[] recoveredValue1411 = ((com.spire.presentation.packages.sprpip)(recoveredValue1410)).spr_u2013__u2508_();
                              com.spire.presentation.packages.sprqgp recoveredValue1412 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2517__u252E_();
                              com.spire.presentation.packages.sprpip recoveredValue1413 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                              com.spire.presentation.packages.sprqgp recoveredValue1414 = ((com.spire.presentation.packages.sprpip)(recoveredValue1413)).spr_u203B__u2122_();
                              byte[] recoveredValue1415 = this.spr_u25A5__u2542_((byte[])(recoveredValue1411), (com.spire.presentation.packages.sprqgp)(recoveredValue1412), (com.spire.presentation.packages.sprqgp)(recoveredValue1414));
                              byte[] recoveredValue1416 = recoveredValue1415;
                              com.spire.presentation.packages.sprpdja recoveredValue1418 = new com.spire.presentation.packages.sprpdja((byte[])(recoveredValue1416));
                              com.spire.presentation.packages.sprpdja recoveredValue1419 = recoveredValue1418;
                              com.spire.presentation.Presentation recoveredValue1420 = ((com.spire.presentation.ISlide)(arg1)).getPresentation();
                              com.spire.presentation.collections.ImageCollection recoveredValue1421 = ((com.spire.presentation.Presentation)(recoveredValue1420)).getImages();
                              com.spire.presentation.drawing.IImageData recoveredValue1422 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue1421)).spr_u2580__u3004_((com.spire.presentation.packages.spreen)(recoveredValue1419));
                              com.spire.presentation.drawing.IImageData recoveredValue1423 = recoveredValue1422;
                              com.spire.presentation.drawing.FillFormat recoveredValue1424 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                              com.spire.presentation.drawing.FillFormatType recoveredValue1425 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                              ((com.spire.presentation.drawing.FillFormat)(recoveredValue1424)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1425));
                              com.spire.presentation.drawing.FillFormat recoveredValue1426 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                              com.spire.presentation.drawing.PictureFillFormat recoveredValue1427 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1426)).getPictureFill();
                              com.spire.presentation.PictureShape recoveredValue1428 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1427)).getPicture();
                              ((com.spire.presentation.PictureShape)(recoveredValue1428)).setEmbedImage((com.spire.presentation.drawing.IImageData)(recoveredValue1423));
                              com.spire.presentation.packages.sprpip recoveredValue1429 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                              com.spire.presentation.packages.sprqgp recoveredValue1430 = ((com.spire.presentation.packages.sprpip)(recoveredValue1429)).spr_u203B__u2122_();
                              float recoveredValue1431 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1430)).spr_u254B__u2527_();
                              float recoveredValue1432 = java.lang.Math.abs((float)(recoveredValue1431));
                              int recoveredValue1433 = (recoveredValue1432 < 1.0F ? -1 : recoveredValue1432 == 1.0F ? 0 : 1);
                              if (recoveredValue1433 > 0) {
                                 com.spire.presentation.drawing.FillFormat recoveredValue1434 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                                 com.spire.presentation.drawing.PictureFillFormat recoveredValue1435 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1434)).getPictureFill();
                                 com.spire.presentation.drawing.PictureFillType recoveredValue1436 = com.spire.presentation.drawing.PictureFillType.TILE;
                                 ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1435)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue1436));
                                 com.spire.presentation.drawing.FillFormat recoveredValue1437 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                                 com.spire.presentation.drawing.PictureFillFormat recoveredValue1438 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1437)).getPictureFill();
                                 com.spire.presentation.packages.sprpip recoveredValue1439 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                 com.spire.presentation.packages.sprqgp recoveredValue1440 = ((com.spire.presentation.packages.sprpip)(recoveredValue1439)).spr_u203B__u2122_();
                                 float recoveredValue1441 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1440)).spr_u254B__u2527_();
                                 float recoveredValue1442 = java.lang.Math.abs((float)(recoveredValue1441));
                                 float recoveredValue1443 = (recoveredValue1442 * 1.3333300352096558F);
                                 ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1438)).setScaleX((float)(recoveredValue1443));
                                 com.spire.presentation.drawing.FillFormat recoveredValue1444 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                                 com.spire.presentation.drawing.PictureFillFormat recoveredValue1445 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1444)).getPictureFill();
                                 com.spire.presentation.packages.sprpip recoveredValue1446 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                 com.spire.presentation.packages.sprqgp recoveredValue1447 = ((com.spire.presentation.packages.sprpip)(recoveredValue1446)).spr_u203B__u2122_();
                                 float recoveredValue1448 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1447)).spr_u2539__u2527_();
                                 float recoveredValue1449 = java.lang.Math.abs((float)(recoveredValue1448));
                                 float recoveredValue1450 = (recoveredValue1449 * 1.3333300352096558F);
                                 ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1445)).setScaleY((float)(recoveredValue1450));
                                 com.spire.presentation.drawing.FillFormat recoveredValue1451 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                                 com.spire.presentation.drawing.PictureFillFormat recoveredValue1452 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1451)).getPictureFill();
                                 com.spire.presentation.packages.sprpip recoveredValue1453 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                 com.spire.presentation.packages.sprqgp recoveredValue1454 = ((com.spire.presentation.packages.sprpip)(recoveredValue1453)).spr_u203B__u2122_();
                                 float recoveredValue1455 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1454)).spr_u251F__u2520_();
                                 float recoveredValue1456 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1360)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue1457 = (recoveredValue1455 - recoveredValue1456);
                                 double recoveredValue1458 = (double)(recoveredValue1457);
                                 ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1452)).setHorizontalOffset((double)(recoveredValue1458));
                                 com.spire.presentation.drawing.FillFormat recoveredValue1459 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                                 com.spire.presentation.drawing.PictureFillFormat recoveredValue1460 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1459)).getPictureFill();
                                 com.spire.presentation.packages.sprpip recoveredValue1461 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                 com.spire.presentation.packages.sprqgp recoveredValue1462 = ((com.spire.presentation.packages.sprpip)(recoveredValue1461)).spr_u203B__u2122_();
                                 float recoveredValue1463 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1462)).spr_u2505__u2527_();
                                 float recoveredValue1464 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1360)).spr_u3181_();
                                 float recoveredValue1465 = (recoveredValue1463 - recoveredValue1464);
                                 double recoveredValue1466 = (double)(recoveredValue1465);
                                 ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1460)).setVerticalOffset((double)(recoveredValue1466));
                                 
                                 break joinrecoveredValue1403;
                              } else {
                                 com.spire.presentation.packages.sprpip recoveredValue1468 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                 com.spire.presentation.packages.sprqgp recoveredValue1469 = ((com.spire.presentation.packages.sprpip)(recoveredValue1468)).spr_u203B__u2122_();
                                 float recoveredValue1470 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1469)).spr_u2539__u2527_();
                                 float recoveredValue1471 = java.lang.Math.abs((float)(recoveredValue1470));
                                 int recoveredValue1472 = (recoveredValue1471 < 1.0F ? -1 : recoveredValue1471 == 1.0F ? 0 : 1);
                                 if (recoveredValue1472 > 0) {
                                    com.spire.presentation.drawing.FillFormat recoveredValue1473 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                                    com.spire.presentation.drawing.PictureFillFormat recoveredValue1474 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1473)).getPictureFill();
                                    com.spire.presentation.drawing.PictureFillType recoveredValue1475 = com.spire.presentation.drawing.PictureFillType.TILE;
                                    ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1474)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue1475));
                                    com.spire.presentation.drawing.FillFormat recoveredValue1476 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                                    com.spire.presentation.drawing.PictureFillFormat recoveredValue1477 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1476)).getPictureFill();
                                    com.spire.presentation.packages.sprpip recoveredValue1478 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                    com.spire.presentation.packages.sprqgp recoveredValue1479 = ((com.spire.presentation.packages.sprpip)(recoveredValue1478)).spr_u203B__u2122_();
                                    float recoveredValue1480 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1479)).spr_u254B__u2527_();
                                    float recoveredValue1481 = java.lang.Math.abs((float)(recoveredValue1480));
                                    float recoveredValue1482 = (recoveredValue1481 * 1.3333300352096558F);
                                    ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1477)).setScaleX((float)(recoveredValue1482));
                                    com.spire.presentation.drawing.FillFormat recoveredValue1483 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                                    com.spire.presentation.drawing.PictureFillFormat recoveredValue1484 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1483)).getPictureFill();
                                    com.spire.presentation.packages.sprpip recoveredValue1485 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                    com.spire.presentation.packages.sprqgp recoveredValue1486 = ((com.spire.presentation.packages.sprpip)(recoveredValue1485)).spr_u203B__u2122_();
                                    float recoveredValue1487 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1486)).spr_u2539__u2527_();
                                    float recoveredValue1488 = java.lang.Math.abs((float)(recoveredValue1487));
                                    float recoveredValue1489 = (recoveredValue1488 * 1.3333300352096558F);
                                    ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1484)).setScaleY((float)(recoveredValue1489));
                                    com.spire.presentation.drawing.FillFormat recoveredValue1490 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                                    com.spire.presentation.drawing.PictureFillFormat recoveredValue1491 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1490)).getPictureFill();
                                    com.spire.presentation.packages.sprpip recoveredValue1492 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                    com.spire.presentation.packages.sprqgp recoveredValue1493 = ((com.spire.presentation.packages.sprpip)(recoveredValue1492)).spr_u203B__u2122_();
                                    float recoveredValue1494 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1493)).spr_u251F__u2520_();
                                    float recoveredValue1495 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1360)).spr_u2546__uFEFF__u2014_();
                                    float recoveredValue1496 = (recoveredValue1494 - recoveredValue1495);
                                    double recoveredValue1497 = (double)(recoveredValue1496);
                                    ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1491)).setHorizontalOffset((double)(recoveredValue1497));
                                    com.spire.presentation.drawing.FillFormat recoveredValue1498 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                                    com.spire.presentation.drawing.PictureFillFormat recoveredValue1499 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1498)).getPictureFill();
                                    com.spire.presentation.packages.sprpip recoveredValue1500 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                    com.spire.presentation.packages.sprqgp recoveredValue1501 = ((com.spire.presentation.packages.sprpip)(recoveredValue1500)).spr_u203B__u2122_();
                                    float recoveredValue1502 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1501)).spr_u2505__u2527_();
                                    float recoveredValue1503 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1360)).spr_u3181_();
                                    float recoveredValue1504 = (recoveredValue1502 - recoveredValue1503);
                                    double recoveredValue1505 = (double)(recoveredValue1504);
                                    ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1499)).setVerticalOffset((double)(recoveredValue1505));
                                    
                                    break joinrecoveredValue1403;
                                 } else {
                                    com.spire.presentation.drawing.FillFormat recoveredValue1507 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                                    com.spire.presentation.drawing.PictureFillFormat recoveredValue1508 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1507)).getPictureFill();
                                    com.spire.presentation.drawing.PictureFillType recoveredValue1509 = com.spire.presentation.drawing.PictureFillType.STRETCH;
                                    ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1508)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue1509));
                                    
                                    break joinrecoveredValue1403;
                                 }
                              }
                           }
                           }
                           boolean recoveredValue1511 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2542__u2540_();
                           if ((recoveredValue1511 ? 1 : 0) == 0) {
                              return;
                           } else {
                              com.spire.presentation.drawing.FillFormat recoveredValue1512 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                              com.spire.presentation.drawing.FillFormatType recoveredValue1513 = com.spire.presentation.drawing.FillFormatType.GRADIENT;
                              ((com.spire.presentation.drawing.FillFormat)(recoveredValue1512)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1513));
                              com.spire.presentation.drawing.FillFormat recoveredValue1514 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                              com.spire.presentation.drawing.GradientFillFormat recoveredValue1515 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1514)).getGradient();
                              com.spire.presentation.drawing.GradientShapeType recoveredValue1516 = com.spire.presentation.drawing.GradientShapeType.LINEAR;
                              ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue1515)).setGradientShape((com.spire.presentation.drawing.GradientShapeType)(recoveredValue1516));
                              com.spire.presentation.drawing.FillFormat recoveredValue1517 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                              com.spire.presentation.drawing.GradientFillFormat recoveredValue1518 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1517)).getGradient();
                              com.spire.presentation.LinearGradientFill recoveredValue1519 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue1518)).getLinearGradientFill();
                              float recoveredValue1520 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u250C__u00B6_();
                              ((com.spire.presentation.LinearGradientFill)(recoveredValue1519)).setAngle((float)(recoveredValue1520));
                              com.spire.presentation.packages.sprfmp[] recoveredValue1521 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2020__u250D_();
                              com.spire.presentation.packages.sprfmp[] recoveredValue1522 = recoveredValue1521;
                              int recoveredValue1523 = recoveredValue1521.length;
                              int recoveredValue1524 = recoveredValue1523;
                              int recoveredValue1525 = 0;
                              int recoveredValue1526 = (int)(recoveredValue1525);
                              int recoveredValue1527 = (int)(0);
                              looprecoveredValue1528: while (true) {
                                 if (recoveredValue1527 >= recoveredValue1524) {
                                    return;
                                 } else {
                                    com.spire.presentation.packages.sprfmp recoveredValue1529 = recoveredValue1522[recoveredValue1526];
                                    com.spire.presentation.packages.sprfmp recoveredValue1530 = recoveredValue1529;
                                    com.spire.presentation.drawing.FillFormat recoveredValue1531 = ((com.spire.presentation.IShape)(recoveredValue1372)).getFill();
                                    com.spire.presentation.drawing.GradientFillFormat recoveredValue1532 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1531)).getGradient();
                                    com.spire.presentation.collections.GradientStopCollection recoveredValue1533 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue1532)).getGradientStops();
                                    float recoveredValue1534 = ((com.spire.presentation.packages.sprfmp)(recoveredValue1530)).spr_u25A6_();
                                    com.spire.presentation.packages.sprwbp recoveredValue1535 = ((com.spire.presentation.packages.sprfmp)(recoveredValue1530)).spr_u224C__u00B6_();
                                    int recoveredValue1536 = ((com.spire.presentation.packages.sprwbp)(recoveredValue1535)).spr_u2026__u00A9_();
                                    com.spire.presentation.packages.sprwbp recoveredValue1537 = ((com.spire.presentation.packages.sprfmp)(recoveredValue1530)).spr_u224C__u00B6_();
                                    int recoveredValue1538 = ((com.spire.presentation.packages.sprwbp)(recoveredValue1537)).spr_u2557__uFE3C_();
                                    com.spire.presentation.packages.sprwbp recoveredValue1539 = ((com.spire.presentation.packages.sprfmp)(recoveredValue1530)).spr_u224C__u00B6_();
                                    int recoveredValue1540 = ((com.spire.presentation.packages.sprwbp)(recoveredValue1539)).spr_u2584__u2020_();
                                    com.spire.presentation.packages.sprwbp recoveredValue1541 = ((com.spire.presentation.packages.sprfmp)(recoveredValue1530)).spr_u224C__u00B6_();
                                    int recoveredValue1542 = recoveredValue1526 + (1);
                                    int recoveredValue1543 = ((com.spire.presentation.packages.sprwbp)(recoveredValue1541)).spr_u2512__u00AC_();
                                    com.spire.presentation.packages.sprmqja recoveredValue1544 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue1536), (int)(recoveredValue1538), (int)(recoveredValue1540), (int)(recoveredValue1543));
                                    boolean recoveredValue1545 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue1533)).spr_u2501__u3027_((float)(recoveredValue1534), (com.spire.presentation.packages.sprmqja)(recoveredValue1544));
                                    int recoveredValue1546 = (int)(recoveredValue1542);
                                    int recoveredValue1547 = (int)(recoveredValue1542);
                                    recoveredValue1526 = recoveredValue1546;
                                    recoveredValue1527 = recoveredValue1547;
                                    continue looprecoveredValue1528;
                                 }
                              }
                           }
                        } else {
                           java.lang.Object recoveredValue1548 = ((java.util.Iterator)(recoveredValue1343)).next();
                           com.spire.presentation.packages.sprsqr recoveredValue1549 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue1548));
                           com.spire.presentation.packages.sprsqr recoveredValue1550 = recoveredValue1549;
                           com.spire.presentation.packages.sprsuja recoveredValue1551 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1549)).spr_u25A8__u21A0_();
                           float recoveredValue1552 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1551)).spr_u2546__uFEFF__u2014_();
                           int recoveredValue1553 = (recoveredValue1552 < recoveredValue1344 ? -1 : recoveredValue1552 == recoveredValue1344 ? 0 : 1);
                           float recoveredValue1560;
                           joinrecoveredValue1554: {
                     if (recoveredValue1553 >= 0) {
                              recoveredValue1560 = (float)(recoveredValue1344);
                              break joinrecoveredValue1554;
                           } else {
                              com.spire.presentation.packages.sprsuja recoveredValue1556 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1550)).spr_u25A8__u21A0_();
                              float recoveredValue1557 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1556)).spr_u2546__uFEFF__u2014_();
                              float recoveredValue1558 = recoveredValue1557;
                              recoveredValue1560 = (float)(recoveredValue1558);
                              break joinrecoveredValue1554;
                           }
                           }
                           com.spire.presentation.packages.sprsuja recoveredValue1561 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1550)).spr_u25A8__u21A0_();
                           float recoveredValue1562 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1561)).spr_u2546__uFEFF__u2014_();
                           int recoveredValue1563 = (recoveredValue1562 > recoveredValue1346 ? 1 : recoveredValue1562 == recoveredValue1346 ? 0 : -1);
                           float recoveredValue1570;
                           joinrecoveredValue1564: {
                     if (recoveredValue1563 <= 0) {
                              recoveredValue1570 = (float)(recoveredValue1346);
                              break joinrecoveredValue1564;
                           } else {
                              com.spire.presentation.packages.sprsuja recoveredValue1566 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1550)).spr_u25A8__u21A0_();
                              float recoveredValue1567 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1566)).spr_u2546__uFEFF__u2014_();
                              float recoveredValue1568 = recoveredValue1567;
                              recoveredValue1570 = (float)(recoveredValue1568);
                              break joinrecoveredValue1564;
                           }
                           }
                           com.spire.presentation.packages.sprsuja recoveredValue1571 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1550)).spr_u25A8__u21A0_();
                           float recoveredValue1572 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1571)).spr_u3181_();
                           int recoveredValue1573 = (recoveredValue1572 < recoveredValue1345 ? -1 : recoveredValue1572 == recoveredValue1345 ? 0 : 1);
                           float recoveredValue1580;
                           joinrecoveredValue1574: {
                     if (recoveredValue1573 >= 0) {
                              recoveredValue1580 = (float)(recoveredValue1345);
                              break joinrecoveredValue1574;
                           } else {
                              com.spire.presentation.packages.sprsuja recoveredValue1576 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1550)).spr_u25A8__u21A0_();
                              float recoveredValue1577 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1576)).spr_u3181_();
                              float recoveredValue1578 = recoveredValue1577;
                              recoveredValue1580 = (float)(recoveredValue1578);
                              break joinrecoveredValue1574;
                           }
                           }
                           com.spire.presentation.packages.sprsuja recoveredValue1581 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1550)).spr_u25A8__u21A0_();
                           float recoveredValue1582 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1581)).spr_u3181_();
                           int recoveredValue1583 = (recoveredValue1582 > recoveredValue1347 ? 1 : recoveredValue1582 == recoveredValue1347 ? 0 : -1);
                           if (recoveredValue1583 <= 0) {
                              float recoveredValue1584 = (float)(recoveredValue1560);
                              float recoveredValue1585 = (float)(recoveredValue1580);
                              float recoveredValue1586 = (float)(recoveredValue1570);
                              float recoveredValue1587 = (float)(recoveredValue1347);
                              recoveredValue1344 = recoveredValue1584;
                              recoveredValue1345 = recoveredValue1585;
                              recoveredValue1346 = recoveredValue1586;
                              recoveredValue1347 = recoveredValue1587;
                              continue looprecoveredValue1348;
                           } else {
                              com.spire.presentation.packages.sprsuja recoveredValue1588 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1550)).spr_u25A8__u21A0_();
                              float recoveredValue1589 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1588)).spr_u3181_();
                              float recoveredValue1590 = recoveredValue1589;
                              float recoveredValue1591 = (float)(recoveredValue1560);
                              float recoveredValue1592 = (float)(recoveredValue1580);
                              float recoveredValue1593 = (float)(recoveredValue1570);
                              float recoveredValue1594 = (float)(recoveredValue1590);
                              recoveredValue1344 = recoveredValue1591;
                              recoveredValue1345 = recoveredValue1592;
                              recoveredValue1346 = recoveredValue1593;
                              recoveredValue1347 = recoveredValue1594;
                              continue looprecoveredValue1348;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            boolean recoveredValue1595 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2583__u2540_();
            if ((recoveredValue1595 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprvrx recoveredValue1596 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
               int recoveredValue1597 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1596)).size();
               if (recoveredValue1597 != 4) {
                  float recoveredValue1598 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u222B__u00AC_();
                  long recoveredValue1599 = (long)(recoveredValue1598);
                  long recoveredValue1600 = recoveredValue1599;
                  float recoveredValue1601 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2525__uFEFF__u2014_();
                  long recoveredValue1602 = (long)(recoveredValue1601);
                  long recoveredValue1603 = recoveredValue1602;
                  com.spire.presentation.packages.sprvrx recoveredValue1605 = new com.spire.presentation.packages.sprvrx();
                  com.spire.presentation.packages.sprvrx recoveredValue1606 = recoveredValue1605;
                  com.spire.presentation.packages.sprgeja recoveredValue1607 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                  com.spire.presentation.packages.sprgeja recoveredValue1608 = com.spire.presentation.packages.sprgeja.spr_u2031_;
                  com.spire.presentation.packages.sprvrx recoveredValue1650;
                  joinrecoveredValue1609: {
            if (((java.lang.Object)(recoveredValue1607)) == ((java.lang.Object)(recoveredValue1608))) {
                     com.spire.presentation.packages.sprvrx recoveredValue1610 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                     com.spire.presentation.packages.sprvrx recoveredValue1611 = recoveredValue1610;
                     recoveredValue1650 = (com.spire.presentation.packages.sprvrx)(recoveredValue1611);
                     break joinrecoveredValue1609;
                  } else {
                     com.spire.presentation.packages.sprgeja recoveredValue1613 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                     float recoveredValue1614 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1613)).spr_u222B__u00AC_();
                     int recoveredValue1615 = (recoveredValue1614 > 1000.0F ? 1 : recoveredValue1614 == 1000.0F ? 0 : -1);
                     if (recoveredValue1615 == 0) {
                        com.spire.presentation.packages.sprvrx recoveredValue1616 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                        com.spire.presentation.packages.sprvrx recoveredValue1617 = recoveredValue1616;
                        recoveredValue1650 = (com.spire.presentation.packages.sprvrx)(recoveredValue1617);
                        break joinrecoveredValue1609;
                     } else {
                        com.spire.presentation.packages.sprgeja recoveredValue1619 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                        float recoveredValue1620 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1619)).spr_u2525__uFEFF__u2014_();
                        int recoveredValue1621 = (recoveredValue1620 > 1000.0F ? 1 : recoveredValue1620 == 1000.0F ? 0 : -1);
                        if (recoveredValue1621 == 0) {
                           com.spire.presentation.packages.sprvrx recoveredValue1622 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                           com.spire.presentation.packages.sprvrx recoveredValue1623 = recoveredValue1622;
                           recoveredValue1650 = (com.spire.presentation.packages.sprvrx)(recoveredValue1623);
                           break joinrecoveredValue1609;
                        } else {
                           com.spire.presentation.packages.sprvrx recoveredValue1625 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                           com.spire.presentation.packages.sprgeja recoveredValue1626 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                           com.spire.presentation.packages.sprvrx recoveredValue1627 = this.spr_u3181__u2542_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsqr>)(recoveredValue1625), (com.spire.presentation.packages.sprgeja)(recoveredValue1626));
                           com.spire.presentation.packages.sprvrx recoveredValue1628 = recoveredValue1627;
                           int recoveredValue1629 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1627)).size();
                           if (!(recoveredValue1629 != 0)) {
                              return;
                           }
                           int recoveredValue1630 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1628)).size();
                           if (recoveredValue1630 != 4) {
                              recoveredValue1650 = (com.spire.presentation.packages.sprvrx)(recoveredValue1628);
                              break joinrecoveredValue1609;
                           } else {
                              java.lang.Object recoveredValue1632 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1628)).get((int)(0));
                              com.spire.presentation.packages.sprsqr recoveredValue1633 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue1632));
                              com.spire.presentation.packages.sprsuja recoveredValue1634 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1633)).spr_u25A8__u21A0_();
                              java.lang.Object recoveredValue1635 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1628)).get((int)(3));
                              com.spire.presentation.packages.sprsqr recoveredValue1636 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue1635));
                              com.spire.presentation.packages.sprsuja recoveredValue1637 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1636)).spr_u25A8__u21A0_();
                              boolean recoveredValue1638 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1634)).equals((java.lang.Object)(recoveredValue1637));
                              if ((recoveredValue1638 ? 1 : 0) == 0) {
                                 recoveredValue1650 = (com.spire.presentation.packages.sprvrx)(recoveredValue1628);
                                 break joinrecoveredValue1609;
                              } else {
                                 com.spire.presentation.packages.sprvrx recoveredValue1641 = new com.spire.presentation.packages.sprvrx();
                                 com.spire.presentation.packages.sprvrx recoveredValue1642 = recoveredValue1641;
                                 java.lang.Object recoveredValue1643 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1628)).get((int)(1));
                                 boolean recoveredValue1644 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1641)).add((java.lang.Object)(recoveredValue1643));
                                 java.lang.Object recoveredValue1645 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1628)).get((int)(0));
                                 boolean recoveredValue1646 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1642)).add((java.lang.Object)(recoveredValue1645));
                                 java.lang.Object recoveredValue1647 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1628)).get((int)(2));
                                 boolean recoveredValue1648 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1642)).add((java.lang.Object)(recoveredValue1647));
                                 ((com.spire.presentation.packages.sprvrx)(recoveredValue1628)).clear();
                                 ((com.spire.presentation.packages.sprvrx)(recoveredValue1628)).spr_u2500__u2584_((com.spire.presentation.packages.sprqq)(recoveredValue1642));
                                 recoveredValue1650 = (com.spire.presentation.packages.sprvrx)(recoveredValue1628);
                                 break joinrecoveredValue1609;
                              }
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue1651 = 0;
                  float recoveredValue1652 = 3.4028234663852886e+38F;
                  float recoveredValue1653 = 3.4028234663852886e+38F;
                  float recoveredValue1654 = 1.401298464324817e-45F;
                  float recoveredValue1655 = 1.401298464324817e-45F;
                  java.util.Iterator recoveredValue1656 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1650)).iterator();
                  java.util.Iterator recoveredValue1657 = recoveredValue1656;
                  float recoveredValue1658 = (float)(recoveredValue1652);
                  float recoveredValue1659 = (float)(recoveredValue1654);
                  looprecoveredValue1660: while (true) {
                     boolean recoveredValue1661 = ((java.util.Iterator)(recoveredValue1657)).hasNext();
                     if ((recoveredValue1661 ? 1 : 0) == 0) {
                        java.util.Iterator recoveredValue1662 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1650)).iterator();
                        java.util.Iterator recoveredValue1663 = recoveredValue1662;
                        float recoveredValue1664 = (float)(recoveredValue1653);
                        float recoveredValue1665 = (float)(recoveredValue1655);
                        looprecoveredValue1666: while (true) {
                           boolean recoveredValue1667 = ((java.util.Iterator)(recoveredValue1663)).hasNext();
                           if ((recoveredValue1667 ? 1 : 0) == 0) {
                              float recoveredValue1668 = (recoveredValue1658 * 12700.0F);
                              float recoveredValue1669 = recoveredValue1668;
                              float recoveredValue1670 = (recoveredValue1664 * 12700.0F);
                              float recoveredValue1671 = recoveredValue1670;
                              com.spire.presentation.packages.sprvrx recoveredValue1673 = new com.spire.presentation.packages.sprvrx();
                              com.spire.presentation.packages.sprvrx recoveredValue1674 = recoveredValue1673;
                              int recoveredValue1675 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1650)).size();
                              int recoveredValue1676 = (recoveredValue1675 * 2);
                              long[] recoveredValue1677 = new long[recoveredValue1676];
                              long[] recoveredValue1678 = recoveredValue1677;
                              java.util.Iterator recoveredValue1679 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1650)).iterator();
                              java.util.Iterator recoveredValue1680 = recoveredValue1679;
                              looprecoveredValue1681: while (true) {
                                 int recoveredValue1682 = (int)(recoveredValue1651);
                                 java.util.Iterator recoveredValue1683 = (java.util.Iterator)(recoveredValue1680);
                                 looprecoveredValue1684: while (true) {
                                    boolean recoveredValue1685 = ((java.util.Iterator)(recoveredValue1683)).hasNext();
                                    if ((recoveredValue1685 ? 1 : 0) == 0) {
                                       int recoveredValue1686 = 1;
                                       int recoveredValue1687 = 0;
                                       int recoveredValue1688 = 0;
                                       int recoveredValue1689 = (int)(recoveredValue1686);
                                       int recoveredValue1690 = (int)(recoveredValue1687);
                                       int recoveredValue1691 = (int)(recoveredValue1688);
                                       int recoveredValue1692 = (int)(0);
                                       looprecoveredValue1693: while (true) {
                                          int recoveredValue1694 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1650)).size();
                                          if (recoveredValue1692 >= recoveredValue1694) {
                                             int recoveredValue1695 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1674)).size();
                                             com.spire.presentation.packages.sprwica[] recoveredValue1696 = new com.spire.presentation.packages.sprwica[recoveredValue1695];
                                             com.spire.presentation.packages.sprwica[] recoveredValue1697 = recoveredValue1696;
                                             int recoveredValue1698 = 0;
                                             int recoveredValue1699 = (int)(recoveredValue1698);
                                             int recoveredValue1700 = (int)(0);
                                             looprecoveredValue1701: while (true) {
                                                int recoveredValue1702 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1674)).size();
                                                if (recoveredValue1700 >= recoveredValue1702) {
                                                   com.spire.presentation.packages.sprgeja recoveredValue1714 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)((new com.spire.presentation.packages.sprsuja((float)(((recoveredValue1669 / 12700.0F))), (float)(((recoveredValue1671 / 12700.0F)))))), (com.spire.presentation.packages.sprphja)((new com.spire.presentation.packages.sprphja((float)(((recoveredValue1659 - ((recoveredValue1669 / 12700.0F))))), (float)(((recoveredValue1665 - ((recoveredValue1671 / 12700.0F)))))))));
                                                   com.spire.presentation.packages.sprgeja recoveredValue1715 = recoveredValue1714;
                                                   com.spire.presentation.packages.sprsjca recoveredValue1724 = new com.spire.presentation.packages.sprsjca((com.spire.presentation.packages.sprwica[])(recoveredValue1697), (long[])(recoveredValue1678), (long)(((((long)((((com.spire.presentation.packages.sprgeja)(recoveredValue1715)).spr_u222B__u00AC_()))) * 12700L))), (long)(((((long)((((com.spire.presentation.packages.sprgeja)(recoveredValue1715)).spr_u2525__uFEFF__u2014_()))) * 12700L))), (com.spire.presentation.packages.sprlpca)((com.spire.presentation.packages.sprlpca.spr_u203C_)), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                                                   com.spire.presentation.packages.sprsjca recoveredValue1725 = recoveredValue1724;
                                                   com.spire.presentation.packages.sprsjca[] recoveredValue1726 = new com.spire.presentation.packages.sprsjca[1];
                                                   com.spire.presentation.packages.sprsjca[] recoveredValue1727 = recoveredValue1726;
                                                   ((java.lang.Object[])(recoveredValue1726))[0] = recoveredValue1725;
                                                   com.spire.presentation.ShapeAdjust[] recoveredValue1728 = new com.spire.presentation.ShapeAdjust[0];
                                                   com.spire.presentation.ShapeAdjust[] recoveredValue1729 = recoveredValue1728;
                                                   com.spire.presentation.packages.sprmlz[] recoveredValue1730 = new com.spire.presentation.packages.sprmlz[0];
                                                   com.spire.presentation.packages.sprmlz[] recoveredValue1731 = recoveredValue1730;
                                                   com.spire.presentation.packages.sprepr recoveredValue1733 = new com.spire.presentation.packages.sprepr((com.spire.presentation.ShapeAdjust[])(recoveredValue1729), (com.spire.presentation.packages.sprmlz[])(recoveredValue1731), (com.spire.presentation.packages.sprhoz[])(null), (com.spire.presentation.packages.spripz[])(null), (com.spire.presentation.packages.sprsjca[])(recoveredValue1727), (com.spire.presentation.packages.sprgoz)(null), (com.spire.presentation.packages.sprgoz)(null));
                                                   com.spire.presentation.packages.sprepr recoveredValue1734 = recoveredValue1733;
                                                   java.lang.Object recoveredValue1735 = null;
                                                   com.spire.presentation.IAutoShape recoveredValue1736 = (com.spire.presentation.IAutoShape)((com.spire.presentation.IAutoShape)(recoveredValue1735));
                                                   com.spire.presentation.IAutoShape recoveredValue1747;
                                                   tryExitrecoveredValue1737: {
                                             try {
                                                      com.spire.presentation.ShapeCollection recoveredValue1738 = ((com.spire.presentation.ISlide)(arg1)).getShapes();
                                                      com.spire.presentation.ShapeType recoveredValue1739 = com.spire.presentation.ShapeType.CUSTOM;
                                                      com.spire.presentation.IAutoShape recoveredValue1740 = ((com.spire.presentation.ShapeCollection)(recoveredValue1738)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue1739), (com.spire.presentation.packages.sprgeja)(recoveredValue1715));
                                                      com.spire.presentation.IAutoShape recoveredValue1741 = recoveredValue1740;
                                                      recoveredValue1736 = (com.spire.presentation.IAutoShape)(recoveredValue1741);
                                                      com.spire.presentation.ShapeNode recoveredValue1742 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue1740));
                                                      ((com.spire.presentation.ShapeNode)(recoveredValue1742)).spr_u2031_ = recoveredValue1734;
                                                      recoveredValue1747 = (com.spire.presentation.IAutoShape)(recoveredValue1741);
                                                      break tryExitrecoveredValue1737;
                                                   } catch (java.lang.Exception recoveredValue1744) {
                                                      com.spire.presentation.IAutoShape recoveredValue1745 = recoveredValue1736;
                                                      recoveredValue1747 = (com.spire.presentation.IAutoShape)(recoveredValue1745);
                                                      break tryExitrecoveredValue1737;
                                                   }
                                                   }
                                                   float recoveredValue1748 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
                                                   int recoveredValue1749 = (recoveredValue1748 > 0.0F ? 1 : recoveredValue1748 == 0.0F ? 0 : -1);
                                                   joinrecoveredValue1750: {
                                             if (recoveredValue1749 != 0) {
                                                      com.spire.presentation.TextLineFormat recoveredValue1751 = ((com.spire.presentation.IShape)(recoveredValue1747)).getLine();
                                                      float recoveredValue1752 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
                                                      double recoveredValue1753 = (double)(recoveredValue1752);
                                                      ((com.spire.presentation.TextLineFormat)(recoveredValue1751)).setWidth((double)(recoveredValue1753));
                                                      com.spire.presentation.TextLineFormat recoveredValue1754 = ((com.spire.presentation.IShape)(recoveredValue1747)).getLine();
                                                      com.spire.presentation.drawing.FillFormatType recoveredValue1755 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                                      ((com.spire.presentation.TextLineFormat)(recoveredValue1754)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1755));
                                                      com.spire.presentation.TextLineFormat recoveredValue1756 = ((com.spire.presentation.IShape)(recoveredValue1747)).getLine();
                                                      com.spire.presentation.drawing.ColorFormat recoveredValue1757 = ((com.spire.presentation.TextLineFormat)(recoveredValue1756)).getSolidFillColor();
                                                      com.spire.presentation.packages.sprwbp recoveredValue1758 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u251C__u250F_();
                                                      int recoveredValue1759 = ((com.spire.presentation.packages.sprwbp)(recoveredValue1758)).spr_u2447__u2528_();
                                                      com.spire.presentation.packages.sprmqja recoveredValue1760 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue1759));
                                                      ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1757)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue1760));
                                                      float[] recoveredValue1761 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
                                                      int recoveredValue1762 = recoveredValue1761.length;
                                                      joinrecoveredValue1763: {
                                                if (recoveredValue1762 <= 0) {
                                                         
                                                         break joinrecoveredValue1763;
                                                      } else {
                                                         com.spire.presentation.TextLineFormat recoveredValue1765 = ((com.spire.presentation.IShape)(recoveredValue1747)).getLine();
                                                         com.spire.presentation.LineDashStyleType recoveredValue1766 = com.spire.presentation.LineDashStyleType.DASH;
                                                         ((com.spire.presentation.TextLineFormat)(recoveredValue1765)).setDashStyle((com.spire.presentation.LineDashStyleType)(recoveredValue1766));
                                                         com.spire.presentation.TextLineFormat recoveredValue1767 = ((com.spire.presentation.IShape)(recoveredValue1747)).getLine();
                                                         float[] recoveredValue1768 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
                                                         ((com.spire.presentation.TextLineFormat)(recoveredValue1767)).spr_u232D__u2520_((float[])(recoveredValue1768));
                                                         
                                                         break joinrecoveredValue1763;
                                                      }
                                                      }
                                                      
                                                      break joinrecoveredValue1750;
                                                   } else {
                                                      com.spire.presentation.TextLineFormat recoveredValue1771 = ((com.spire.presentation.IShape)(recoveredValue1747)).getLine();
                                                      ((com.spire.presentation.TextLineFormat)(recoveredValue1771)).setWidth((double)(0.0D));
                                                      com.spire.presentation.TextLineFormat recoveredValue1772 = ((com.spire.presentation.IShape)(recoveredValue1747)).getLine();
                                                      com.spire.presentation.drawing.FillFormatType recoveredValue1773 = com.spire.presentation.drawing.FillFormatType.NONE;
                                                      ((com.spire.presentation.TextLineFormat)(recoveredValue1772)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1773));
                                                      
                                                      break joinrecoveredValue1750;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprpip recoveredValue1775 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                   joinrecoveredValue1776: {
                                             if (recoveredValue1775 == null) {
                                                      com.spire.presentation.drawing.FillFormat recoveredValue1777 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                      com.spire.presentation.drawing.FillFormatType recoveredValue1778 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                                      ((com.spire.presentation.drawing.FillFormat)(recoveredValue1777)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1778));
                                                      com.spire.presentation.drawing.FillFormat recoveredValue1779 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                      com.spire.presentation.drawing.ColorFormat recoveredValue1780 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1779)).getSolidColor();
                                                      com.spire.presentation.packages.sprmqja recoveredValue1781 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u253B__u2026_();
                                                      ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1780)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue1781));
                                                      
                                                      break joinrecoveredValue1776;
                                                   } else {
                                                      com.spire.presentation.packages.sprpip recoveredValue1783 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                      byte[] recoveredValue1784 = ((com.spire.presentation.packages.sprpip)(recoveredValue1783)).spr_u2013__u2508_();
                                                      com.spire.presentation.packages.sprqgp recoveredValue1785 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2517__u252E_();
                                                      com.spire.presentation.packages.sprpip recoveredValue1786 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                      com.spire.presentation.packages.sprqgp recoveredValue1787 = ((com.spire.presentation.packages.sprpip)(recoveredValue1786)).spr_u203B__u2122_();
                                                      byte[] recoveredValue1788 = this.spr_u25A5__u2542_((byte[])(recoveredValue1784), (com.spire.presentation.packages.sprqgp)(recoveredValue1785), (com.spire.presentation.packages.sprqgp)(recoveredValue1787));
                                                      byte[] recoveredValue1789 = recoveredValue1788;
                                                      com.spire.presentation.packages.sprpdja recoveredValue1791 = new com.spire.presentation.packages.sprpdja((byte[])(recoveredValue1789));
                                                      com.spire.presentation.packages.sprpdja recoveredValue1792 = recoveredValue1791;
                                                      com.spire.presentation.Presentation recoveredValue1793 = ((com.spire.presentation.ISlide)(arg1)).getPresentation();
                                                      com.spire.presentation.collections.ImageCollection recoveredValue1794 = ((com.spire.presentation.Presentation)(recoveredValue1793)).getImages();
                                                      com.spire.presentation.drawing.IImageData recoveredValue1795 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue1794)).spr_u2580__u3004_((com.spire.presentation.packages.spreen)(recoveredValue1792));
                                                      com.spire.presentation.drawing.IImageData recoveredValue1796 = recoveredValue1795;
                                                      com.spire.presentation.drawing.FillFormat recoveredValue1797 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                      com.spire.presentation.drawing.FillFormatType recoveredValue1798 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                                                      ((com.spire.presentation.drawing.FillFormat)(recoveredValue1797)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1798));
                                                      com.spire.presentation.drawing.FillFormat recoveredValue1799 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                      com.spire.presentation.drawing.PictureFillFormat recoveredValue1800 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1799)).getPictureFill();
                                                      com.spire.presentation.PictureShape recoveredValue1801 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1800)).getPicture();
                                                      ((com.spire.presentation.PictureShape)(recoveredValue1801)).setEmbedImage((com.spire.presentation.drawing.IImageData)(recoveredValue1796));
                                                      com.spire.presentation.packages.sprpip recoveredValue1802 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                      com.spire.presentation.packages.sprqgp recoveredValue1803 = ((com.spire.presentation.packages.sprpip)(recoveredValue1802)).spr_u203B__u2122_();
                                                      float recoveredValue1804 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1803)).spr_u254B__u2527_();
                                                      float recoveredValue1805 = java.lang.Math.abs((float)(recoveredValue1804));
                                                      int recoveredValue1806 = (recoveredValue1805 < 1.0F ? -1 : recoveredValue1805 == 1.0F ? 0 : 1);
                                                      if (recoveredValue1806 > 0) {
                                                         com.spire.presentation.drawing.FillFormat recoveredValue1807 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue1808 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1807)).getPictureFill();
                                                         com.spire.presentation.drawing.PictureFillType recoveredValue1809 = com.spire.presentation.drawing.PictureFillType.TILE;
                                                         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1808)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue1809));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue1810 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue1811 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1810)).getPictureFill();
                                                         com.spire.presentation.packages.sprpip recoveredValue1812 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue1813 = ((com.spire.presentation.packages.sprpip)(recoveredValue1812)).spr_u203B__u2122_();
                                                         float recoveredValue1814 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1813)).spr_u254B__u2527_();
                                                         float recoveredValue1815 = java.lang.Math.abs((float)(recoveredValue1814));
                                                         float recoveredValue1816 = (recoveredValue1815 * 1.3333300352096558F);
                                                         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1811)).setScaleX((float)(recoveredValue1816));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue1817 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue1818 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1817)).getPictureFill();
                                                         com.spire.presentation.packages.sprpip recoveredValue1819 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue1820 = ((com.spire.presentation.packages.sprpip)(recoveredValue1819)).spr_u203B__u2122_();
                                                         float recoveredValue1821 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1820)).spr_u2539__u2527_();
                                                         float recoveredValue1822 = java.lang.Math.abs((float)(recoveredValue1821));
                                                         float recoveredValue1823 = (recoveredValue1822 * 1.3333300352096558F);
                                                         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1818)).setScaleY((float)(recoveredValue1823));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue1824 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue1825 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1824)).getPictureFill();
                                                         com.spire.presentation.packages.sprpip recoveredValue1826 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue1827 = ((com.spire.presentation.packages.sprpip)(recoveredValue1826)).spr_u203B__u2122_();
                                                         float recoveredValue1828 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1827)).spr_u251F__u2520_();
                                                         float recoveredValue1829 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1715)).spr_u2546__uFEFF__u2014_();
                                                         float recoveredValue1830 = (recoveredValue1828 - recoveredValue1829);
                                                         double recoveredValue1831 = (double)(recoveredValue1830);
                                                         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1825)).setHorizontalOffset((double)(recoveredValue1831));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue1832 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue1833 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1832)).getPictureFill();
                                                         com.spire.presentation.packages.sprpip recoveredValue1834 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue1835 = ((com.spire.presentation.packages.sprpip)(recoveredValue1834)).spr_u203B__u2122_();
                                                         float recoveredValue1836 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1835)).spr_u2505__u2527_();
                                                         float recoveredValue1837 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1715)).spr_u3181_();
                                                         float recoveredValue1838 = (recoveredValue1836 - recoveredValue1837);
                                                         double recoveredValue1839 = (double)(recoveredValue1838);
                                                         ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1833)).setVerticalOffset((double)(recoveredValue1839));
                                                         
                                                         break joinrecoveredValue1776;
                                                      } else {
                                                         com.spire.presentation.packages.sprpip recoveredValue1841 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue1842 = ((com.spire.presentation.packages.sprpip)(recoveredValue1841)).spr_u203B__u2122_();
                                                         float recoveredValue1843 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1842)).spr_u2539__u2527_();
                                                         float recoveredValue1844 = java.lang.Math.abs((float)(recoveredValue1843));
                                                         int recoveredValue1845 = (recoveredValue1844 < 1.0F ? -1 : recoveredValue1844 == 1.0F ? 0 : 1);
                                                         if (recoveredValue1845 > 0) {
                                                            com.spire.presentation.drawing.FillFormat recoveredValue1846 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue1847 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1846)).getPictureFill();
                                                            com.spire.presentation.drawing.PictureFillType recoveredValue1848 = com.spire.presentation.drawing.PictureFillType.TILE;
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1847)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue1848));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue1849 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue1850 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1849)).getPictureFill();
                                                            com.spire.presentation.packages.sprpip recoveredValue1851 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue1852 = ((com.spire.presentation.packages.sprpip)(recoveredValue1851)).spr_u203B__u2122_();
                                                            float recoveredValue1853 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1852)).spr_u254B__u2527_();
                                                            float recoveredValue1854 = java.lang.Math.abs((float)(recoveredValue1853));
                                                            float recoveredValue1855 = (recoveredValue1854 * 1.3333300352096558F);
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1850)).setScaleX((float)(recoveredValue1855));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue1856 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue1857 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1856)).getPictureFill();
                                                            com.spire.presentation.packages.sprpip recoveredValue1858 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue1859 = ((com.spire.presentation.packages.sprpip)(recoveredValue1858)).spr_u203B__u2122_();
                                                            float recoveredValue1860 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1859)).spr_u2539__u2527_();
                                                            float recoveredValue1861 = java.lang.Math.abs((float)(recoveredValue1860));
                                                            float recoveredValue1862 = (recoveredValue1861 * 1.3333300352096558F);
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1857)).setScaleY((float)(recoveredValue1862));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue1863 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue1864 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1863)).getPictureFill();
                                                            com.spire.presentation.packages.sprpip recoveredValue1865 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue1866 = ((com.spire.presentation.packages.sprpip)(recoveredValue1865)).spr_u203B__u2122_();
                                                            float recoveredValue1867 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1866)).spr_u251F__u2520_();
                                                            float recoveredValue1868 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1715)).spr_u2546__uFEFF__u2014_();
                                                            float recoveredValue1869 = (recoveredValue1867 - recoveredValue1868);
                                                            double recoveredValue1870 = (double)(recoveredValue1869);
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1864)).setHorizontalOffset((double)(recoveredValue1870));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue1871 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue1872 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1871)).getPictureFill();
                                                            com.spire.presentation.packages.sprpip recoveredValue1873 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue1874 = ((com.spire.presentation.packages.sprpip)(recoveredValue1873)).spr_u203B__u2122_();
                                                            float recoveredValue1875 = ((com.spire.presentation.packages.sprqgp)(recoveredValue1874)).spr_u2505__u2527_();
                                                            float recoveredValue1876 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1715)).spr_u3181_();
                                                            float recoveredValue1877 = (recoveredValue1875 - recoveredValue1876);
                                                            double recoveredValue1878 = (double)(recoveredValue1877);
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1872)).setVerticalOffset((double)(recoveredValue1878));
                                                            
                                                            break joinrecoveredValue1776;
                                                         } else {
                                                            com.spire.presentation.drawing.FillFormat recoveredValue1880 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue1881 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1880)).getPictureFill();
                                                            com.spire.presentation.drawing.PictureFillType recoveredValue1882 = com.spire.presentation.drawing.PictureFillType.STRETCH;
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue1881)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue1882));
                                                            
                                                            break joinrecoveredValue1776;
                                                         }
                                                      }
                                                   }
                                                   }
                                                   boolean recoveredValue1884 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2542__u2540_();
                                                   if ((recoveredValue1884 ? 1 : 0) == 0) {
                                                      return;
                                                   } else {
                                                      com.spire.presentation.drawing.FillFormat recoveredValue1885 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                      com.spire.presentation.drawing.FillFormatType recoveredValue1886 = com.spire.presentation.drawing.FillFormatType.GRADIENT;
                                                      ((com.spire.presentation.drawing.FillFormat)(recoveredValue1885)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1886));
                                                      com.spire.presentation.drawing.FillFormat recoveredValue1887 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                      com.spire.presentation.drawing.GradientFillFormat recoveredValue1888 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1887)).getGradient();
                                                      com.spire.presentation.drawing.GradientShapeType recoveredValue1889 = com.spire.presentation.drawing.GradientShapeType.LINEAR;
                                                      ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue1888)).setGradientShape((com.spire.presentation.drawing.GradientShapeType)(recoveredValue1889));
                                                      com.spire.presentation.drawing.FillFormat recoveredValue1890 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                      com.spire.presentation.drawing.GradientFillFormat recoveredValue1891 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1890)).getGradient();
                                                      com.spire.presentation.LinearGradientFill recoveredValue1892 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue1891)).getLinearGradientFill();
                                                      float recoveredValue1893 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u250C__u00B6_();
                                                      ((com.spire.presentation.LinearGradientFill)(recoveredValue1892)).setAngle((float)(recoveredValue1893));
                                                      com.spire.presentation.packages.sprfmp[] recoveredValue1894 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2020__u250D_();
                                                      com.spire.presentation.packages.sprfmp[] recoveredValue1895 = recoveredValue1894;
                                                      int recoveredValue1896 = recoveredValue1894.length;
                                                      int recoveredValue1897 = recoveredValue1896;
                                                      int recoveredValue1898 = 0;
                                                      int recoveredValue1899 = (int)(recoveredValue1898);
                                                      int recoveredValue1900 = (int)(0);
                                                      looprecoveredValue1901: while (true) {
                                                         if (recoveredValue1900 >= recoveredValue1897) {
                                                            return;
                                                         } else {
                                                            com.spire.presentation.packages.sprfmp recoveredValue1902 = recoveredValue1895[recoveredValue1899];
                                                            com.spire.presentation.packages.sprfmp recoveredValue1903 = recoveredValue1902;
                                                            com.spire.presentation.drawing.FillFormat recoveredValue1904 = ((com.spire.presentation.IShape)(recoveredValue1747)).getFill();
                                                            com.spire.presentation.drawing.GradientFillFormat recoveredValue1905 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1904)).getGradient();
                                                            com.spire.presentation.collections.GradientStopCollection recoveredValue1906 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue1905)).getGradientStops();
                                                            float recoveredValue1907 = ((com.spire.presentation.packages.sprfmp)(recoveredValue1903)).spr_u25A6_();
                                                            com.spire.presentation.packages.sprwbp recoveredValue1908 = ((com.spire.presentation.packages.sprfmp)(recoveredValue1903)).spr_u224C__u00B6_();
                                                            int recoveredValue1909 = ((com.spire.presentation.packages.sprwbp)(recoveredValue1908)).spr_u2026__u00A9_();
                                                            com.spire.presentation.packages.sprwbp recoveredValue1910 = ((com.spire.presentation.packages.sprfmp)(recoveredValue1903)).spr_u224C__u00B6_();
                                                            int recoveredValue1911 = ((com.spire.presentation.packages.sprwbp)(recoveredValue1910)).spr_u2557__uFE3C_();
                                                            com.spire.presentation.packages.sprwbp recoveredValue1912 = ((com.spire.presentation.packages.sprfmp)(recoveredValue1903)).spr_u224C__u00B6_();
                                                            int recoveredValue1913 = ((com.spire.presentation.packages.sprwbp)(recoveredValue1912)).spr_u2584__u2020_();
                                                            com.spire.presentation.packages.sprwbp recoveredValue1914 = ((com.spire.presentation.packages.sprfmp)(recoveredValue1903)).spr_u224C__u00B6_();
                                                            int recoveredValue1915 = recoveredValue1899 + (1);
                                                            int recoveredValue1916 = ((com.spire.presentation.packages.sprwbp)(recoveredValue1914)).spr_u2512__u00AC_();
                                                            com.spire.presentation.packages.sprmqja recoveredValue1917 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue1909), (int)(recoveredValue1911), (int)(recoveredValue1913), (int)(recoveredValue1916));
                                                            boolean recoveredValue1918 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue1906)).spr_u2501__u3027_((float)(recoveredValue1907), (com.spire.presentation.packages.sprmqja)(recoveredValue1917));
                                                            int recoveredValue1919 = (int)(recoveredValue1915);
                                                            int recoveredValue1920 = (int)(recoveredValue1915);
                                                            recoveredValue1899 = recoveredValue1919;
                                                            recoveredValue1900 = recoveredValue1920;
                                                            continue looprecoveredValue1901;
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   java.lang.Object recoveredValue1921 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1674)).get((int)(recoveredValue1699));
                                                   com.spire.presentation.packages.sprwica recoveredValue1922 = (com.spire.presentation.packages.sprwica)((java.lang.Object)(recoveredValue1921));
                                                   int recoveredValue1923 = recoveredValue1699 + (1);
                                                   ((java.lang.Object[])(recoveredValue1697))[recoveredValue1699] = recoveredValue1922;
                                                   int recoveredValue1924 = (int)(recoveredValue1923);
                                                   int recoveredValue1925 = (int)(recoveredValue1923);
                                                   recoveredValue1699 = recoveredValue1924;
                                                   recoveredValue1700 = recoveredValue1925;
                                                   continue looprecoveredValue1701;
                                                }
                                             }
                                          } else {
                                             java.lang.Object recoveredValue1926 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1650)).get((int)(recoveredValue1691));
                                             com.spire.presentation.packages.sprsqr recoveredValue1927 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue1926));
                                             com.spire.presentation.packages.sprsqr recoveredValue1928 = recoveredValue1927;
                                             int recoveredValue1960;
                                             int recoveredValue1961;
                                             joinrecoveredValue1929: {
                                       if (recoveredValue1690 != 0) {
                                                java.lang.String recoveredValue1930 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1928)).spr_u2514__u2022_();
                                                java.lang.String recoveredValue1931 = "PsPolyLineSegment";
                                                if (((java.lang.Object)(recoveredValue1930)) != ((java.lang.Object)(recoveredValue1931))) {
                                                   java.lang.String recoveredValue1932 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1928)).spr_u2514__u2022_();
                                                   java.lang.String recoveredValue1933 = "PsBezierSegment";
                                                   if (((java.lang.Object)(recoveredValue1932)) != ((java.lang.Object)(recoveredValue1933))) {
                                                      java.lang.String recoveredValue1934 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1928)).spr_u2514__u2022_();
                                                      java.lang.String recoveredValue1935 = "Close";
                                                      if (((java.lang.Object)(recoveredValue1934)) != ((java.lang.Object)(recoveredValue1935))) {
                                                         java.lang.String recoveredValue1936 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1928)).spr_u2514__u2022_();
                                                         java.lang.String recoveredValue1937 = "Close1";
                                                         if (((java.lang.Object)(recoveredValue1936)) != ((java.lang.Object)(recoveredValue1937))) {
                                                            recoveredValue1960 = (int)(recoveredValue1689);
                                       recoveredValue1961 = (int)(recoveredValue1690);
                                                            break joinrecoveredValue1929;
                                                         } else {
                                                            int recoveredValue1939 = 0;
                                                            recoveredValue1960 = (int)(recoveredValue1689);
                                       recoveredValue1961 = (int)(recoveredValue1939);
                                                            break joinrecoveredValue1929;
                                                         }
                                                      } else {
                                                         com.spire.presentation.packages.sprwica recoveredValue1941 = com.spire.presentation.packages.sprwica.spr_u2031_;
                                                         boolean recoveredValue1942 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1674)).add((java.lang.Object)(recoveredValue1941));
                                                         int recoveredValue1943 = 0;
                                                         recoveredValue1960 = (int)(recoveredValue1689);
                                       recoveredValue1961 = (int)(recoveredValue1943);
                                                         break joinrecoveredValue1929;
                                                      }
                                                   } else {
                                                      int recoveredValue1945 = (recoveredValue1689 % 3);
                                                      joinrecoveredValue1946: {
                                                if (recoveredValue1945 != 0) {
                                                         
                                                         break joinrecoveredValue1946;
                                                      } else {
                                                         com.spire.presentation.packages.sprwica recoveredValue1948 = com.spire.presentation.packages.sprwica.spr_u201C_;
                                                         boolean recoveredValue1949 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1674)).add((java.lang.Object)(recoveredValue1948));
                                                         
                                                         break joinrecoveredValue1946;
                                                      }
                                                      }
                                                      int recoveredValue1951 = recoveredValue1689 + (1);
                                                      recoveredValue1960 = (int)(recoveredValue1951);
                                       recoveredValue1961 = (int)(recoveredValue1690);
                                                      break joinrecoveredValue1929;
                                                   }
                                                } else {
                                                   com.spire.presentation.packages.sprwica recoveredValue1953 = com.spire.presentation.packages.sprwica.spr_u201D_;
                                                   boolean recoveredValue1954 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1674)).add((java.lang.Object)(recoveredValue1953));
                                                   recoveredValue1960 = (int)(recoveredValue1689);
                                       recoveredValue1961 = (int)(recoveredValue1690);
                                                   break joinrecoveredValue1929;
                                                }
                                             } else {
                                                int recoveredValue1956 = recoveredValue1690 + (1);
                                                com.spire.presentation.packages.sprwica recoveredValue1957 = com.spire.presentation.packages.sprwica.spr_u2019_;
                                                boolean recoveredValue1958 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1674)).add((java.lang.Object)(recoveredValue1957));
                                                recoveredValue1960 = (int)(recoveredValue1689);
                                       recoveredValue1961 = (int)(recoveredValue1956);
                                                break joinrecoveredValue1929;
                                             }
                                             }
                                             int recoveredValue1962 = recoveredValue1691 + (1);
                                             int recoveredValue1963 = (int)(recoveredValue1960);
                                             int recoveredValue1964 = (int)(recoveredValue1961);
                                             int recoveredValue1965 = (int)(recoveredValue1962);
                                             int recoveredValue1966 = (int)(recoveredValue1962);
                                             recoveredValue1689 = recoveredValue1963;
                                             recoveredValue1690 = recoveredValue1964;
                                             recoveredValue1691 = recoveredValue1965;
                                             recoveredValue1692 = recoveredValue1966;
                                             continue looprecoveredValue1693;
                                          }
                                       }
                                    } else {
                                       java.lang.Object recoveredValue1967 = ((java.util.Iterator)(recoveredValue1680)).next();
                                       com.spire.presentation.packages.sprsqr recoveredValue1968 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue1967));
                                       com.spire.presentation.packages.sprsqr recoveredValue1969 = recoveredValue1968;
                                       long recoveredValue1970 = 0L;
                                       long recoveredValue1971 = 0L;
                                       java.lang.String recoveredValue1972 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1969)).spr_u2514__u2022_();
                                       java.lang.String recoveredValue1973 = "Close";
                                       if (((java.lang.Object)(recoveredValue1972)) == ((java.lang.Object)(recoveredValue1973))) {
                                          continue looprecoveredValue1681;
                                       } else {
                                          java.lang.String recoveredValue1974 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1969)).spr_u2514__u2022_();
                                          java.lang.String recoveredValue1975 = "Close1";
                                          if (((java.lang.Object)(recoveredValue1974)) != ((java.lang.Object)(recoveredValue1975))) {
                                             com.spire.presentation.packages.sprsuja recoveredValue1976 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1969)).spr_u25A8__u21A0_();
                                             float recoveredValue1977 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1976)).spr_u2546__uFEFF__u2014_();
                                             float recoveredValue1978 = (recoveredValue1977 * 12700.0F);
                                             float recoveredValue1979 = (recoveredValue1978 - recoveredValue1669);
                                             long recoveredValue1980 = (long)(recoveredValue1979);
                                             long recoveredValue1981 = recoveredValue1980;
                                             com.spire.presentation.packages.sprsuja recoveredValue1982 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1969)).spr_u25A8__u21A0_();
                                             float recoveredValue1983 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1982)).spr_u3181_();
                                             float recoveredValue1984 = (recoveredValue1983 * 12700.0F);
                                             float recoveredValue1985 = (recoveredValue1984 - recoveredValue1671);
                                             long recoveredValue1986 = (long)(recoveredValue1985);
                                             long recoveredValue1987 = recoveredValue1986;
                                             recoveredValue1678[recoveredValue1682] = recoveredValue1981;
                                             int recoveredValue1988 = (recoveredValue1682 + 1);
                                             recoveredValue1678[recoveredValue1988] = recoveredValue1987;
                                             int recoveredValue1989 = (recoveredValue1682 + 2);
                                             int recoveredValue1990 = recoveredValue1989;
                                             int recoveredValue1991 = (int)(recoveredValue1990);
                                             java.util.Iterator recoveredValue1992 = (java.util.Iterator)(recoveredValue1680);
                                             recoveredValue1682 = recoveredValue1991;
                                             recoveredValue1683 = recoveredValue1992;
                                             continue looprecoveredValue1684;
                                          } else {
                                             int recoveredValue1993 = (int)(recoveredValue1682);
                                             java.util.Iterator recoveredValue1994 = (java.util.Iterator)(recoveredValue1680);
                                             recoveredValue1682 = recoveredValue1993;
                                             recoveredValue1683 = recoveredValue1994;
                                             continue looprecoveredValue1684;
                                          }
                                       }
                                    }
                                 }
                              }
                           } else {
                              java.lang.Object recoveredValue1995 = ((java.util.Iterator)(recoveredValue1663)).next();
                              com.spire.presentation.packages.sprsqr recoveredValue1996 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue1995));
                              com.spire.presentation.packages.sprsqr recoveredValue1997 = recoveredValue1996;
                              com.spire.presentation.packages.sprsuja recoveredValue1998 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1996)).spr_u25A8__u21A0_();
                              float recoveredValue1999 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1998)).spr_u3181_();
                              int recoveredValue2000 = (recoveredValue1999 < recoveredValue1664 ? -1 : recoveredValue1999 == recoveredValue1664 ? 0 : 1);
                              float recoveredValue2007;
                              joinrecoveredValue2001: {
                        if (recoveredValue2000 >= 0) {
                                 recoveredValue2007 = (float)(recoveredValue1664);
                                 break joinrecoveredValue2001;
                              } else {
                                 com.spire.presentation.packages.sprsuja recoveredValue2003 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1997)).spr_u25A8__u21A0_();
                                 float recoveredValue2004 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2003)).spr_u3181_();
                                 float recoveredValue2005 = recoveredValue2004;
                                 recoveredValue2007 = (float)(recoveredValue2005);
                                 break joinrecoveredValue2001;
                              }
                              }
                              com.spire.presentation.packages.sprsuja recoveredValue2008 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1997)).spr_u25A8__u21A0_();
                              float recoveredValue2009 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2008)).spr_u3181_();
                              int recoveredValue2010 = (recoveredValue2009 > recoveredValue1665 ? 1 : recoveredValue2009 == recoveredValue1665 ? 0 : -1);
                              if (recoveredValue2010 <= 0) {
                                 float recoveredValue2011 = (float)(recoveredValue2007);
                                 float recoveredValue2012 = (float)(recoveredValue1665);
                                 recoveredValue1664 = recoveredValue2011;
                                 recoveredValue1665 = recoveredValue2012;
                                 continue looprecoveredValue1666;
                              } else {
                                 com.spire.presentation.packages.sprsuja recoveredValue2013 = ((com.spire.presentation.packages.sprsqr)(recoveredValue1997)).spr_u25A8__u21A0_();
                                 float recoveredValue2014 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2013)).spr_u3181_();
                                 float recoveredValue2015 = recoveredValue2014;
                                 float recoveredValue2016 = (float)(recoveredValue2007);
                                 float recoveredValue2017 = (float)(recoveredValue2015);
                                 recoveredValue1664 = recoveredValue2016;
                                 recoveredValue1665 = recoveredValue2017;
                                 continue looprecoveredValue1666;
                              }
                           }
                        }
                     } else {
                        java.lang.Object recoveredValue2018 = ((java.util.Iterator)(recoveredValue1657)).next();
                        com.spire.presentation.packages.sprsqr recoveredValue2019 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue2018));
                        com.spire.presentation.packages.sprsqr recoveredValue2020 = recoveredValue2019;
                        com.spire.presentation.packages.sprsuja recoveredValue2021 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2019)).spr_u25A8__u21A0_();
                        float recoveredValue2022 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2021)).spr_u2546__uFEFF__u2014_();
                        int recoveredValue2023 = (recoveredValue2022 < recoveredValue1658 ? -1 : recoveredValue2022 == recoveredValue1658 ? 0 : 1);
                        float recoveredValue2030;
                        joinrecoveredValue2024: {
                  if (recoveredValue2023 >= 0) {
                           recoveredValue2030 = (float)(recoveredValue1658);
                           break joinrecoveredValue2024;
                        } else {
                           com.spire.presentation.packages.sprsuja recoveredValue2026 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2020)).spr_u25A8__u21A0_();
                           float recoveredValue2027 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2026)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue2028 = recoveredValue2027;
                           recoveredValue2030 = (float)(recoveredValue2028);
                           break joinrecoveredValue2024;
                        }
                        }
                        com.spire.presentation.packages.sprsuja recoveredValue2031 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2020)).spr_u25A8__u21A0_();
                        float recoveredValue2032 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2031)).spr_u2546__uFEFF__u2014_();
                        int recoveredValue2033 = (recoveredValue2032 > recoveredValue1659 ? 1 : recoveredValue2032 == recoveredValue1659 ? 0 : -1);
                        if (recoveredValue2033 <= 0) {
                           float recoveredValue2034 = (float)(recoveredValue2030);
                           float recoveredValue2035 = (float)(recoveredValue1659);
                           recoveredValue1658 = recoveredValue2034;
                           recoveredValue1659 = recoveredValue2035;
                           continue looprecoveredValue1660;
                        } else {
                           com.spire.presentation.packages.sprsuja recoveredValue2036 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2020)).spr_u25A8__u21A0_();
                           float recoveredValue2037 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2036)).spr_u2546__uFEFF__u2014_();
                           float recoveredValue2038 = recoveredValue2037;
                           float recoveredValue2039 = (float)(recoveredValue2030);
                           float recoveredValue2040 = (float)(recoveredValue2038);
                           recoveredValue1658 = recoveredValue2039;
                           recoveredValue1659 = recoveredValue2040;
                           continue looprecoveredValue1660;
                        }
                     }
                  }
               } else {
                  boolean recoveredValue2041 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2583__u2540_();
                  if ((recoveredValue2041 ? 1 : 0) != 0) {
                     float recoveredValue2042 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u222B__u00AC_();
                     long recoveredValue2043 = (long)(recoveredValue2042);
                     long recoveredValue2044 = recoveredValue2043;
                     float recoveredValue2045 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2525__uFEFF__u2014_();
                     long recoveredValue2046 = (long)(recoveredValue2045);
                     long recoveredValue2047 = recoveredValue2046;
                     com.spire.presentation.packages.sprvrx recoveredValue2049 = new com.spire.presentation.packages.sprvrx();
                     com.spire.presentation.packages.sprvrx recoveredValue2050 = recoveredValue2049;
                     com.spire.presentation.packages.sprgeja recoveredValue2051 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                     com.spire.presentation.packages.sprgeja recoveredValue2052 = com.spire.presentation.packages.sprgeja.spr_u2031_;
                     com.spire.presentation.packages.sprvrx recoveredValue2094;
                     joinrecoveredValue2053: {
               if (((java.lang.Object)(recoveredValue2051)) == ((java.lang.Object)(recoveredValue2052))) {
                        com.spire.presentation.packages.sprvrx recoveredValue2054 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                        com.spire.presentation.packages.sprvrx recoveredValue2055 = recoveredValue2054;
                        recoveredValue2094 = (com.spire.presentation.packages.sprvrx)(recoveredValue2055);
                        break joinrecoveredValue2053;
                     } else {
                        com.spire.presentation.packages.sprgeja recoveredValue2057 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                        float recoveredValue2058 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2057)).spr_u222B__u00AC_();
                        int recoveredValue2059 = (recoveredValue2058 > 1000.0F ? 1 : recoveredValue2058 == 1000.0F ? 0 : -1);
                        if (recoveredValue2059 == 0) {
                           com.spire.presentation.packages.sprvrx recoveredValue2060 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                           com.spire.presentation.packages.sprvrx recoveredValue2061 = recoveredValue2060;
                           recoveredValue2094 = (com.spire.presentation.packages.sprvrx)(recoveredValue2061);
                           break joinrecoveredValue2053;
                        } else {
                           com.spire.presentation.packages.sprgeja recoveredValue2063 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                           float recoveredValue2064 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2063)).spr_u2525__uFEFF__u2014_();
                           int recoveredValue2065 = (recoveredValue2064 > 1000.0F ? 1 : recoveredValue2064 == 1000.0F ? 0 : -1);
                           if (recoveredValue2065 == 0) {
                              com.spire.presentation.packages.sprvrx recoveredValue2066 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                              com.spire.presentation.packages.sprvrx recoveredValue2067 = recoveredValue2066;
                              recoveredValue2094 = (com.spire.presentation.packages.sprvrx)(recoveredValue2067);
                              break joinrecoveredValue2053;
                           } else {
                              com.spire.presentation.packages.sprvrx recoveredValue2069 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                              com.spire.presentation.packages.sprgeja recoveredValue2070 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                              com.spire.presentation.packages.sprvrx recoveredValue2071 = this.spr_u3181__u2542_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsqr>)(recoveredValue2069), (com.spire.presentation.packages.sprgeja)(recoveredValue2070));
                              com.spire.presentation.packages.sprvrx recoveredValue2072 = recoveredValue2071;
                              int recoveredValue2073 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2071)).size();
                              if (!(recoveredValue2073 != 0)) {
                                 return;
                              }
                              int recoveredValue2074 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2072)).size();
                              if (recoveredValue2074 != 4) {
                                 recoveredValue2094 = (com.spire.presentation.packages.sprvrx)(recoveredValue2072);
                                 break joinrecoveredValue2053;
                              } else {
                                 java.lang.Object recoveredValue2076 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2072)).get((int)(0));
                                 com.spire.presentation.packages.sprsqr recoveredValue2077 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue2076));
                                 com.spire.presentation.packages.sprsuja recoveredValue2078 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2077)).spr_u25A8__u21A0_();
                                 java.lang.Object recoveredValue2079 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2072)).get((int)(3));
                                 com.spire.presentation.packages.sprsqr recoveredValue2080 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue2079));
                                 com.spire.presentation.packages.sprsuja recoveredValue2081 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2080)).spr_u25A8__u21A0_();
                                 boolean recoveredValue2082 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2078)).equals((java.lang.Object)(recoveredValue2081));
                                 if ((recoveredValue2082 ? 1 : 0) == 0) {
                                    recoveredValue2094 = (com.spire.presentation.packages.sprvrx)(recoveredValue2072);
                                    break joinrecoveredValue2053;
                                 } else {
                                    com.spire.presentation.packages.sprvrx recoveredValue2085 = new com.spire.presentation.packages.sprvrx();
                                    com.spire.presentation.packages.sprvrx recoveredValue2086 = recoveredValue2085;
                                    java.lang.Object recoveredValue2087 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2072)).get((int)(1));
                                    boolean recoveredValue2088 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2085)).add((java.lang.Object)(recoveredValue2087));
                                    java.lang.Object recoveredValue2089 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2072)).get((int)(0));
                                    boolean recoveredValue2090 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2086)).add((java.lang.Object)(recoveredValue2089));
                                    java.lang.Object recoveredValue2091 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2072)).get((int)(2));
                                    boolean recoveredValue2092 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2086)).add((java.lang.Object)(recoveredValue2091));
                                    ((com.spire.presentation.packages.sprvrx)(recoveredValue2072)).clear();
                                    ((com.spire.presentation.packages.sprvrx)(recoveredValue2072)).spr_u2500__u2584_((com.spire.presentation.packages.sprqq)(recoveredValue2086));
                                    recoveredValue2094 = (com.spire.presentation.packages.sprvrx)(recoveredValue2072);
                                    break joinrecoveredValue2053;
                                 }
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue2095 = 0;
                     float recoveredValue2096 = 3.4028234663852886e+38F;
                     float recoveredValue2097 = 3.4028234663852886e+38F;
                     float recoveredValue2098 = 1.401298464324817e-45F;
                     float recoveredValue2099 = 1.401298464324817e-45F;
                     java.util.Iterator recoveredValue2100 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2094)).iterator();
                     java.util.Iterator recoveredValue2101 = recoveredValue2100;
                     float recoveredValue2102 = (float)(recoveredValue2096);
                     float recoveredValue2103 = (float)(recoveredValue2098);
                     looprecoveredValue2104: while (true) {
                        boolean recoveredValue2105 = ((java.util.Iterator)(recoveredValue2101)).hasNext();
                        if ((recoveredValue2105 ? 1 : 0) == 0) {
                           java.util.Iterator recoveredValue2106 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2094)).iterator();
                           java.util.Iterator recoveredValue2107 = recoveredValue2106;
                           float recoveredValue2108 = (float)(recoveredValue2097);
                           float recoveredValue2109 = (float)(recoveredValue2099);
                           looprecoveredValue2110: while (true) {
                              boolean recoveredValue2111 = ((java.util.Iterator)(recoveredValue2107)).hasNext();
                              if ((recoveredValue2111 ? 1 : 0) == 0) {
                                 float recoveredValue2112 = (recoveredValue2102 * 12700.0F);
                                 float recoveredValue2113 = recoveredValue2112;
                                 float recoveredValue2114 = (recoveredValue2108 * 12700.0F);
                                 float recoveredValue2115 = recoveredValue2114;
                                 com.spire.presentation.packages.sprvrx recoveredValue2117 = new com.spire.presentation.packages.sprvrx();
                                 com.spire.presentation.packages.sprvrx recoveredValue2118 = recoveredValue2117;
                                 int recoveredValue2119 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2094)).size();
                                 int recoveredValue2120 = (recoveredValue2119 * 2);
                                 long[] recoveredValue2121 = new long[recoveredValue2120];
                                 long[] recoveredValue2122 = recoveredValue2121;
                                 java.util.Iterator recoveredValue2123 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2094)).iterator();
                                 java.util.Iterator recoveredValue2124 = recoveredValue2123;
                                 looprecoveredValue2125: while (true) {
                                    int recoveredValue2126 = (int)(recoveredValue2095);
                                    java.util.Iterator recoveredValue2127 = (java.util.Iterator)(recoveredValue2124);
                                    looprecoveredValue2128: while (true) {
                                       boolean recoveredValue2129 = ((java.util.Iterator)(recoveredValue2127)).hasNext();
                                       if ((recoveredValue2129 ? 1 : 0) == 0) {
                                          int recoveredValue2130 = 1;
                                          int recoveredValue2131 = 0;
                                          int recoveredValue2132 = 0;
                                          int recoveredValue2133 = (int)(recoveredValue2130);
                                          int recoveredValue2134 = (int)(recoveredValue2131);
                                          int recoveredValue2135 = (int)(recoveredValue2132);
                                          int recoveredValue2136 = (int)(0);
                                          looprecoveredValue2137: while (true) {
                                             int recoveredValue2138 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2094)).size();
                                             if (recoveredValue2136 >= recoveredValue2138) {
                                                int recoveredValue2139 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2118)).size();
                                                com.spire.presentation.packages.sprwica[] recoveredValue2140 = new com.spire.presentation.packages.sprwica[recoveredValue2139];
                                                com.spire.presentation.packages.sprwica[] recoveredValue2141 = recoveredValue2140;
                                                int recoveredValue2142 = 0;
                                                int recoveredValue2143 = (int)(recoveredValue2142);
                                                int recoveredValue2144 = (int)(0);
                                                looprecoveredValue2145: while (true) {
                                                   int recoveredValue2146 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2118)).size();
                                                   if (recoveredValue2144 >= recoveredValue2146) {
                                                      com.spire.presentation.packages.sprgeja recoveredValue2158 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)((new com.spire.presentation.packages.sprsuja((float)(((recoveredValue2113 / 12700.0F))), (float)(((recoveredValue2115 / 12700.0F)))))), (com.spire.presentation.packages.sprphja)((new com.spire.presentation.packages.sprphja((float)(((recoveredValue2103 - ((recoveredValue2113 / 12700.0F))))), (float)(((recoveredValue2109 - ((recoveredValue2115 / 12700.0F)))))))));
                                                      com.spire.presentation.packages.sprgeja recoveredValue2159 = recoveredValue2158;
                                                      com.spire.presentation.packages.sprsjca recoveredValue2168 = new com.spire.presentation.packages.sprsjca((com.spire.presentation.packages.sprwica[])(recoveredValue2141), (long[])(recoveredValue2122), (long)(((((long)((((com.spire.presentation.packages.sprgeja)(recoveredValue2159)).spr_u222B__u00AC_()))) * 12700L))), (long)(((((long)((((com.spire.presentation.packages.sprgeja)(recoveredValue2159)).spr_u2525__uFEFF__u2014_()))) * 12700L))), (com.spire.presentation.packages.sprlpca)((com.spire.presentation.packages.sprlpca.spr_u203C_)), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                                                      com.spire.presentation.packages.sprsjca recoveredValue2169 = recoveredValue2168;
                                                      com.spire.presentation.packages.sprsjca[] recoveredValue2170 = new com.spire.presentation.packages.sprsjca[1];
                                                      com.spire.presentation.packages.sprsjca[] recoveredValue2171 = recoveredValue2170;
                                                      ((java.lang.Object[])(recoveredValue2170))[0] = recoveredValue2169;
                                                      com.spire.presentation.ShapeAdjust[] recoveredValue2172 = new com.spire.presentation.ShapeAdjust[0];
                                                      com.spire.presentation.ShapeAdjust[] recoveredValue2173 = recoveredValue2172;
                                                      com.spire.presentation.packages.sprmlz[] recoveredValue2174 = new com.spire.presentation.packages.sprmlz[0];
                                                      com.spire.presentation.packages.sprmlz[] recoveredValue2175 = recoveredValue2174;
                                                      com.spire.presentation.packages.sprepr recoveredValue2177 = new com.spire.presentation.packages.sprepr((com.spire.presentation.ShapeAdjust[])(recoveredValue2173), (com.spire.presentation.packages.sprmlz[])(recoveredValue2175), (com.spire.presentation.packages.sprhoz[])(null), (com.spire.presentation.packages.spripz[])(null), (com.spire.presentation.packages.sprsjca[])(recoveredValue2171), (com.spire.presentation.packages.sprgoz)(null), (com.spire.presentation.packages.sprgoz)(null));
                                                      com.spire.presentation.packages.sprepr recoveredValue2178 = recoveredValue2177;
                                                      java.lang.Object recoveredValue2179 = null;
                                                      com.spire.presentation.IAutoShape recoveredValue2180 = (com.spire.presentation.IAutoShape)((com.spire.presentation.IAutoShape)(recoveredValue2179));
                                                      com.spire.presentation.IAutoShape recoveredValue2191;
                                                      tryExitrecoveredValue2181: {
                                                try {
                                                         com.spire.presentation.ShapeCollection recoveredValue2182 = ((com.spire.presentation.ISlide)(arg1)).getShapes();
                                                         com.spire.presentation.ShapeType recoveredValue2183 = com.spire.presentation.ShapeType.CUSTOM;
                                                         com.spire.presentation.IAutoShape recoveredValue2184 = ((com.spire.presentation.ShapeCollection)(recoveredValue2182)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue2183), (com.spire.presentation.packages.sprgeja)(recoveredValue2159));
                                                         com.spire.presentation.IAutoShape recoveredValue2185 = recoveredValue2184;
                                                         recoveredValue2180 = (com.spire.presentation.IAutoShape)(recoveredValue2185);
                                                         com.spire.presentation.ShapeNode recoveredValue2186 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue2184));
                                                         ((com.spire.presentation.ShapeNode)(recoveredValue2186)).spr_u2031_ = recoveredValue2178;
                                                         recoveredValue2191 = (com.spire.presentation.IAutoShape)(recoveredValue2185);
                                                         break tryExitrecoveredValue2181;
                                                      } catch (java.lang.Exception recoveredValue2188) {
                                                         com.spire.presentation.IAutoShape recoveredValue2189 = recoveredValue2180;
                                                         recoveredValue2191 = (com.spire.presentation.IAutoShape)(recoveredValue2189);
                                                         break tryExitrecoveredValue2181;
                                                      }
                                                      }
                                                      float recoveredValue2192 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
                                                      int recoveredValue2193 = (recoveredValue2192 > 0.0F ? 1 : recoveredValue2192 == 0.0F ? 0 : -1);
                                                      joinrecoveredValue2194: {
                                                if (recoveredValue2193 != 0) {
                                                         com.spire.presentation.TextLineFormat recoveredValue2195 = ((com.spire.presentation.IShape)(recoveredValue2191)).getLine();
                                                         float recoveredValue2196 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
                                                         double recoveredValue2197 = (double)(recoveredValue2196);
                                                         ((com.spire.presentation.TextLineFormat)(recoveredValue2195)).setWidth((double)(recoveredValue2197));
                                                         com.spire.presentation.TextLineFormat recoveredValue2198 = ((com.spire.presentation.IShape)(recoveredValue2191)).getLine();
                                                         com.spire.presentation.drawing.FillFormatType recoveredValue2199 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                                         ((com.spire.presentation.TextLineFormat)(recoveredValue2198)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue2199));
                                                         com.spire.presentation.TextLineFormat recoveredValue2200 = ((com.spire.presentation.IShape)(recoveredValue2191)).getLine();
                                                         com.spire.presentation.drawing.ColorFormat recoveredValue2201 = ((com.spire.presentation.TextLineFormat)(recoveredValue2200)).getSolidFillColor();
                                                         com.spire.presentation.packages.sprwbp recoveredValue2202 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u251C__u250F_();
                                                         int recoveredValue2203 = ((com.spire.presentation.packages.sprwbp)(recoveredValue2202)).spr_u2447__u2528_();
                                                         com.spire.presentation.packages.sprmqja recoveredValue2204 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue2203));
                                                         ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2201)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue2204));
                                                         float[] recoveredValue2205 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
                                                         int recoveredValue2206 = recoveredValue2205.length;
                                                         joinrecoveredValue2207: {
                                                   if (recoveredValue2206 <= 0) {
                                                            
                                                            break joinrecoveredValue2207;
                                                         } else {
                                                            com.spire.presentation.TextLineFormat recoveredValue2209 = ((com.spire.presentation.IShape)(recoveredValue2191)).getLine();
                                                            com.spire.presentation.LineDashStyleType recoveredValue2210 = com.spire.presentation.LineDashStyleType.DASH;
                                                            ((com.spire.presentation.TextLineFormat)(recoveredValue2209)).setDashStyle((com.spire.presentation.LineDashStyleType)(recoveredValue2210));
                                                            com.spire.presentation.TextLineFormat recoveredValue2211 = ((com.spire.presentation.IShape)(recoveredValue2191)).getLine();
                                                            float[] recoveredValue2212 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
                                                            ((com.spire.presentation.TextLineFormat)(recoveredValue2211)).spr_u232D__u2520_((float[])(recoveredValue2212));
                                                            
                                                            break joinrecoveredValue2207;
                                                         }
                                                         }
                                                         
                                                         break joinrecoveredValue2194;
                                                      } else {
                                                         com.spire.presentation.TextLineFormat recoveredValue2215 = ((com.spire.presentation.IShape)(recoveredValue2191)).getLine();
                                                         ((com.spire.presentation.TextLineFormat)(recoveredValue2215)).setWidth((double)(0.0D));
                                                         com.spire.presentation.TextLineFormat recoveredValue2216 = ((com.spire.presentation.IShape)(recoveredValue2191)).getLine();
                                                         com.spire.presentation.drawing.FillFormatType recoveredValue2217 = com.spire.presentation.drawing.FillFormatType.NONE;
                                                         ((com.spire.presentation.TextLineFormat)(recoveredValue2216)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue2217));
                                                         
                                                         break joinrecoveredValue2194;
                                                      }
                                                      }
                                                      com.spire.presentation.packages.sprpip recoveredValue2219 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                      joinrecoveredValue2220: {
                                                if (recoveredValue2219 == null) {
                                                         com.spire.presentation.drawing.FillFormat recoveredValue2221 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                         com.spire.presentation.drawing.FillFormatType recoveredValue2222 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                                         ((com.spire.presentation.drawing.FillFormat)(recoveredValue2221)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue2222));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue2223 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                         com.spire.presentation.drawing.ColorFormat recoveredValue2224 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2223)).getSolidColor();
                                                         com.spire.presentation.packages.sprmqja recoveredValue2225 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u253B__u2026_();
                                                         ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2224)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue2225));
                                                         
                                                         break joinrecoveredValue2220;
                                                      } else {
                                                         com.spire.presentation.packages.sprpip recoveredValue2227 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         byte[] recoveredValue2228 = ((com.spire.presentation.packages.sprpip)(recoveredValue2227)).spr_u2013__u2508_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue2229 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2517__u252E_();
                                                         com.spire.presentation.packages.sprpip recoveredValue2230 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue2231 = ((com.spire.presentation.packages.sprpip)(recoveredValue2230)).spr_u203B__u2122_();
                                                         byte[] recoveredValue2232 = this.spr_u25A5__u2542_((byte[])(recoveredValue2228), (com.spire.presentation.packages.sprqgp)(recoveredValue2229), (com.spire.presentation.packages.sprqgp)(recoveredValue2231));
                                                         byte[] recoveredValue2233 = recoveredValue2232;
                                                         com.spire.presentation.packages.sprpdja recoveredValue2235 = new com.spire.presentation.packages.sprpdja((byte[])(recoveredValue2233));
                                                         com.spire.presentation.packages.sprpdja recoveredValue2236 = recoveredValue2235;
                                                         com.spire.presentation.Presentation recoveredValue2237 = ((com.spire.presentation.ISlide)(arg1)).getPresentation();
                                                         com.spire.presentation.collections.ImageCollection recoveredValue2238 = ((com.spire.presentation.Presentation)(recoveredValue2237)).getImages();
                                                         com.spire.presentation.drawing.IImageData recoveredValue2239 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue2238)).spr_u2580__u3004_((com.spire.presentation.packages.spreen)(recoveredValue2236));
                                                         com.spire.presentation.drawing.IImageData recoveredValue2240 = recoveredValue2239;
                                                         com.spire.presentation.drawing.FillFormat recoveredValue2241 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                         com.spire.presentation.drawing.FillFormatType recoveredValue2242 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                                                         ((com.spire.presentation.drawing.FillFormat)(recoveredValue2241)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue2242));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue2243 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                         com.spire.presentation.drawing.PictureFillFormat recoveredValue2244 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2243)).getPictureFill();
                                                         com.spire.presentation.PictureShape recoveredValue2245 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2244)).getPicture();
                                                         ((com.spire.presentation.PictureShape)(recoveredValue2245)).setEmbedImage((com.spire.presentation.drawing.IImageData)(recoveredValue2240));
                                                         com.spire.presentation.packages.sprpip recoveredValue2246 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         com.spire.presentation.packages.sprqgp recoveredValue2247 = ((com.spire.presentation.packages.sprpip)(recoveredValue2246)).spr_u203B__u2122_();
                                                         float recoveredValue2248 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2247)).spr_u254B__u2527_();
                                                         float recoveredValue2249 = java.lang.Math.abs((float)(recoveredValue2248));
                                                         int recoveredValue2250 = (recoveredValue2249 < 1.0F ? -1 : recoveredValue2249 == 1.0F ? 0 : 1);
                                                         if (recoveredValue2250 > 0) {
                                                            com.spire.presentation.drawing.FillFormat recoveredValue2251 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue2252 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2251)).getPictureFill();
                                                            com.spire.presentation.drawing.PictureFillType recoveredValue2253 = com.spire.presentation.drawing.PictureFillType.TILE;
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2252)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue2253));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue2254 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue2255 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2254)).getPictureFill();
                                                            com.spire.presentation.packages.sprpip recoveredValue2256 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue2257 = ((com.spire.presentation.packages.sprpip)(recoveredValue2256)).spr_u203B__u2122_();
                                                            float recoveredValue2258 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2257)).spr_u254B__u2527_();
                                                            float recoveredValue2259 = java.lang.Math.abs((float)(recoveredValue2258));
                                                            float recoveredValue2260 = (recoveredValue2259 * 1.3333300352096558F);
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2255)).setScaleX((float)(recoveredValue2260));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue2261 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue2262 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2261)).getPictureFill();
                                                            com.spire.presentation.packages.sprpip recoveredValue2263 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue2264 = ((com.spire.presentation.packages.sprpip)(recoveredValue2263)).spr_u203B__u2122_();
                                                            float recoveredValue2265 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2264)).spr_u2539__u2527_();
                                                            float recoveredValue2266 = java.lang.Math.abs((float)(recoveredValue2265));
                                                            float recoveredValue2267 = (recoveredValue2266 * 1.3333300352096558F);
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2262)).setScaleY((float)(recoveredValue2267));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue2268 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue2269 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2268)).getPictureFill();
                                                            com.spire.presentation.packages.sprpip recoveredValue2270 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue2271 = ((com.spire.presentation.packages.sprpip)(recoveredValue2270)).spr_u203B__u2122_();
                                                            float recoveredValue2272 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2271)).spr_u251F__u2520_();
                                                            float recoveredValue2273 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2159)).spr_u2546__uFEFF__u2014_();
                                                            float recoveredValue2274 = (recoveredValue2272 - recoveredValue2273);
                                                            double recoveredValue2275 = (double)(recoveredValue2274);
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2269)).setHorizontalOffset((double)(recoveredValue2275));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue2276 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue2277 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2276)).getPictureFill();
                                                            com.spire.presentation.packages.sprpip recoveredValue2278 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue2279 = ((com.spire.presentation.packages.sprpip)(recoveredValue2278)).spr_u203B__u2122_();
                                                            float recoveredValue2280 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2279)).spr_u2505__u2527_();
                                                            float recoveredValue2281 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2159)).spr_u3181_();
                                                            float recoveredValue2282 = (recoveredValue2280 - recoveredValue2281);
                                                            double recoveredValue2283 = (double)(recoveredValue2282);
                                                            ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2277)).setVerticalOffset((double)(recoveredValue2283));
                                                            
                                                            break joinrecoveredValue2220;
                                                         } else {
                                                            com.spire.presentation.packages.sprpip recoveredValue2285 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue2286 = ((com.spire.presentation.packages.sprpip)(recoveredValue2285)).spr_u203B__u2122_();
                                                            float recoveredValue2287 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2286)).spr_u2539__u2527_();
                                                            float recoveredValue2288 = java.lang.Math.abs((float)(recoveredValue2287));
                                                            int recoveredValue2289 = (recoveredValue2288 < 1.0F ? -1 : recoveredValue2288 == 1.0F ? 0 : 1);
                                                            if (recoveredValue2289 > 0) {
                                                               com.spire.presentation.drawing.FillFormat recoveredValue2290 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                               com.spire.presentation.drawing.PictureFillFormat recoveredValue2291 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2290)).getPictureFill();
                                                               com.spire.presentation.drawing.PictureFillType recoveredValue2292 = com.spire.presentation.drawing.PictureFillType.TILE;
                                                               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2291)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue2292));
                                                               com.spire.presentation.drawing.FillFormat recoveredValue2293 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                               com.spire.presentation.drawing.PictureFillFormat recoveredValue2294 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2293)).getPictureFill();
                                                               com.spire.presentation.packages.sprpip recoveredValue2295 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                               com.spire.presentation.packages.sprqgp recoveredValue2296 = ((com.spire.presentation.packages.sprpip)(recoveredValue2295)).spr_u203B__u2122_();
                                                               float recoveredValue2297 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2296)).spr_u254B__u2527_();
                                                               float recoveredValue2298 = java.lang.Math.abs((float)(recoveredValue2297));
                                                               float recoveredValue2299 = (recoveredValue2298 * 1.3333300352096558F);
                                                               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2294)).setScaleX((float)(recoveredValue2299));
                                                               com.spire.presentation.drawing.FillFormat recoveredValue2300 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                               com.spire.presentation.drawing.PictureFillFormat recoveredValue2301 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2300)).getPictureFill();
                                                               com.spire.presentation.packages.sprpip recoveredValue2302 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                               com.spire.presentation.packages.sprqgp recoveredValue2303 = ((com.spire.presentation.packages.sprpip)(recoveredValue2302)).spr_u203B__u2122_();
                                                               float recoveredValue2304 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2303)).spr_u2539__u2527_();
                                                               float recoveredValue2305 = java.lang.Math.abs((float)(recoveredValue2304));
                                                               float recoveredValue2306 = (recoveredValue2305 * 1.3333300352096558F);
                                                               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2301)).setScaleY((float)(recoveredValue2306));
                                                               com.spire.presentation.drawing.FillFormat recoveredValue2307 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                               com.spire.presentation.drawing.PictureFillFormat recoveredValue2308 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2307)).getPictureFill();
                                                               com.spire.presentation.packages.sprpip recoveredValue2309 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                               com.spire.presentation.packages.sprqgp recoveredValue2310 = ((com.spire.presentation.packages.sprpip)(recoveredValue2309)).spr_u203B__u2122_();
                                                               float recoveredValue2311 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2310)).spr_u251F__u2520_();
                                                               float recoveredValue2312 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2159)).spr_u2546__uFEFF__u2014_();
                                                               float recoveredValue2313 = (recoveredValue2311 - recoveredValue2312);
                                                               double recoveredValue2314 = (double)(recoveredValue2313);
                                                               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2308)).setHorizontalOffset((double)(recoveredValue2314));
                                                               com.spire.presentation.drawing.FillFormat recoveredValue2315 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                               com.spire.presentation.drawing.PictureFillFormat recoveredValue2316 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2315)).getPictureFill();
                                                               com.spire.presentation.packages.sprpip recoveredValue2317 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                               com.spire.presentation.packages.sprqgp recoveredValue2318 = ((com.spire.presentation.packages.sprpip)(recoveredValue2317)).spr_u203B__u2122_();
                                                               float recoveredValue2319 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2318)).spr_u2505__u2527_();
                                                               float recoveredValue2320 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2159)).spr_u3181_();
                                                               float recoveredValue2321 = (recoveredValue2319 - recoveredValue2320);
                                                               double recoveredValue2322 = (double)(recoveredValue2321);
                                                               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2316)).setVerticalOffset((double)(recoveredValue2322));
                                                               
                                                               break joinrecoveredValue2220;
                                                            } else {
                                                               com.spire.presentation.drawing.FillFormat recoveredValue2324 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                               com.spire.presentation.drawing.PictureFillFormat recoveredValue2325 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2324)).getPictureFill();
                                                               com.spire.presentation.drawing.PictureFillType recoveredValue2326 = com.spire.presentation.drawing.PictureFillType.STRETCH;
                                                               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2325)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue2326));
                                                               
                                                               break joinrecoveredValue2220;
                                                            }
                                                         }
                                                      }
                                                      }
                                                      boolean recoveredValue2328 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2542__u2540_();
                                                      if ((recoveredValue2328 ? 1 : 0) == 0) {
                                                         return;
                                                      } else {
                                                         com.spire.presentation.drawing.FillFormat recoveredValue2329 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                         com.spire.presentation.drawing.FillFormatType recoveredValue2330 = com.spire.presentation.drawing.FillFormatType.GRADIENT;
                                                         ((com.spire.presentation.drawing.FillFormat)(recoveredValue2329)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue2330));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue2331 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                         com.spire.presentation.drawing.GradientFillFormat recoveredValue2332 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2331)).getGradient();
                                                         com.spire.presentation.drawing.GradientShapeType recoveredValue2333 = com.spire.presentation.drawing.GradientShapeType.LINEAR;
                                                         ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue2332)).setGradientShape((com.spire.presentation.drawing.GradientShapeType)(recoveredValue2333));
                                                         com.spire.presentation.drawing.FillFormat recoveredValue2334 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                         com.spire.presentation.drawing.GradientFillFormat recoveredValue2335 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2334)).getGradient();
                                                         com.spire.presentation.LinearGradientFill recoveredValue2336 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue2335)).getLinearGradientFill();
                                                         float recoveredValue2337 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u250C__u00B6_();
                                                         ((com.spire.presentation.LinearGradientFill)(recoveredValue2336)).setAngle((float)(recoveredValue2337));
                                                         com.spire.presentation.packages.sprfmp[] recoveredValue2338 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2020__u250D_();
                                                         com.spire.presentation.packages.sprfmp[] recoveredValue2339 = recoveredValue2338;
                                                         int recoveredValue2340 = recoveredValue2338.length;
                                                         int recoveredValue2341 = recoveredValue2340;
                                                         int recoveredValue2342 = 0;
                                                         int recoveredValue2343 = (int)(recoveredValue2342);
                                                         int recoveredValue2344 = (int)(0);
                                                         looprecoveredValue2345: while (true) {
                                                            if (recoveredValue2344 >= recoveredValue2341) {
                                                               return;
                                                            } else {
                                                               com.spire.presentation.packages.sprfmp recoveredValue2346 = recoveredValue2339[recoveredValue2343];
                                                               com.spire.presentation.packages.sprfmp recoveredValue2347 = recoveredValue2346;
                                                               com.spire.presentation.drawing.FillFormat recoveredValue2348 = ((com.spire.presentation.IShape)(recoveredValue2191)).getFill();
                                                               com.spire.presentation.drawing.GradientFillFormat recoveredValue2349 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2348)).getGradient();
                                                               com.spire.presentation.collections.GradientStopCollection recoveredValue2350 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue2349)).getGradientStops();
                                                               float recoveredValue2351 = ((com.spire.presentation.packages.sprfmp)(recoveredValue2347)).spr_u25A6_();
                                                               com.spire.presentation.packages.sprwbp recoveredValue2352 = ((com.spire.presentation.packages.sprfmp)(recoveredValue2347)).spr_u224C__u00B6_();
                                                               int recoveredValue2353 = ((com.spire.presentation.packages.sprwbp)(recoveredValue2352)).spr_u2026__u00A9_();
                                                               com.spire.presentation.packages.sprwbp recoveredValue2354 = ((com.spire.presentation.packages.sprfmp)(recoveredValue2347)).spr_u224C__u00B6_();
                                                               int recoveredValue2355 = ((com.spire.presentation.packages.sprwbp)(recoveredValue2354)).spr_u2557__uFE3C_();
                                                               com.spire.presentation.packages.sprwbp recoveredValue2356 = ((com.spire.presentation.packages.sprfmp)(recoveredValue2347)).spr_u224C__u00B6_();
                                                               int recoveredValue2357 = ((com.spire.presentation.packages.sprwbp)(recoveredValue2356)).spr_u2584__u2020_();
                                                               com.spire.presentation.packages.sprwbp recoveredValue2358 = ((com.spire.presentation.packages.sprfmp)(recoveredValue2347)).spr_u224C__u00B6_();
                                                               int recoveredValue2359 = recoveredValue2343 + (1);
                                                               int recoveredValue2360 = ((com.spire.presentation.packages.sprwbp)(recoveredValue2358)).spr_u2512__u00AC_();
                                                               com.spire.presentation.packages.sprmqja recoveredValue2361 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue2353), (int)(recoveredValue2355), (int)(recoveredValue2357), (int)(recoveredValue2360));
                                                               boolean recoveredValue2362 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue2350)).spr_u2501__u3027_((float)(recoveredValue2351), (com.spire.presentation.packages.sprmqja)(recoveredValue2361));
                                                               int recoveredValue2363 = (int)(recoveredValue2359);
                                                               int recoveredValue2364 = (int)(recoveredValue2359);
                                                               recoveredValue2343 = recoveredValue2363;
                                                               recoveredValue2344 = recoveredValue2364;
                                                               continue looprecoveredValue2345;
                                                            }
                                                         }
                                                      }
                                                   } else {
                                                      java.lang.Object recoveredValue2365 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2118)).get((int)(recoveredValue2143));
                                                      com.spire.presentation.packages.sprwica recoveredValue2366 = (com.spire.presentation.packages.sprwica)((java.lang.Object)(recoveredValue2365));
                                                      int recoveredValue2367 = recoveredValue2143 + (1);
                                                      ((java.lang.Object[])(recoveredValue2141))[recoveredValue2143] = recoveredValue2366;
                                                      int recoveredValue2368 = (int)(recoveredValue2367);
                                                      int recoveredValue2369 = (int)(recoveredValue2367);
                                                      recoveredValue2143 = recoveredValue2368;
                                                      recoveredValue2144 = recoveredValue2369;
                                                      continue looprecoveredValue2145;
                                                   }
                                                }
                                             } else {
                                                java.lang.Object recoveredValue2370 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2094)).get((int)(recoveredValue2135));
                                                com.spire.presentation.packages.sprsqr recoveredValue2371 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue2370));
                                                com.spire.presentation.packages.sprsqr recoveredValue2372 = recoveredValue2371;
                                                int recoveredValue2404;
                                                int recoveredValue2405;
                                                joinrecoveredValue2373: {
                                          if (recoveredValue2134 != 0) {
                                                   java.lang.String recoveredValue2374 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2372)).spr_u2514__u2022_();
                                                   java.lang.String recoveredValue2375 = "PsPolyLineSegment";
                                                   if (((java.lang.Object)(recoveredValue2374)) != ((java.lang.Object)(recoveredValue2375))) {
                                                      java.lang.String recoveredValue2376 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2372)).spr_u2514__u2022_();
                                                      java.lang.String recoveredValue2377 = "PsBezierSegment";
                                                      if (((java.lang.Object)(recoveredValue2376)) != ((java.lang.Object)(recoveredValue2377))) {
                                                         java.lang.String recoveredValue2378 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2372)).spr_u2514__u2022_();
                                                         java.lang.String recoveredValue2379 = "Close";
                                                         if (((java.lang.Object)(recoveredValue2378)) != ((java.lang.Object)(recoveredValue2379))) {
                                                            java.lang.String recoveredValue2380 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2372)).spr_u2514__u2022_();
                                                            java.lang.String recoveredValue2381 = "Close1";
                                                            if (((java.lang.Object)(recoveredValue2380)) != ((java.lang.Object)(recoveredValue2381))) {
                                                               recoveredValue2404 = (int)(recoveredValue2133);
                                          recoveredValue2405 = (int)(recoveredValue2134);
                                                               break joinrecoveredValue2373;
                                                            } else {
                                                               int recoveredValue2383 = 0;
                                                               recoveredValue2404 = (int)(recoveredValue2133);
                                          recoveredValue2405 = (int)(recoveredValue2383);
                                                               break joinrecoveredValue2373;
                                                            }
                                                         } else {
                                                            com.spire.presentation.packages.sprwica recoveredValue2385 = com.spire.presentation.packages.sprwica.spr_u2031_;
                                                            boolean recoveredValue2386 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2118)).add((java.lang.Object)(recoveredValue2385));
                                                            int recoveredValue2387 = 0;
                                                            recoveredValue2404 = (int)(recoveredValue2133);
                                          recoveredValue2405 = (int)(recoveredValue2387);
                                                            break joinrecoveredValue2373;
                                                         }
                                                      } else {
                                                         int recoveredValue2389 = (recoveredValue2133 % 3);
                                                         joinrecoveredValue2390: {
                                                   if (recoveredValue2389 != 0) {
                                                            
                                                            break joinrecoveredValue2390;
                                                         } else {
                                                            com.spire.presentation.packages.sprwica recoveredValue2392 = com.spire.presentation.packages.sprwica.spr_u201C_;
                                                            boolean recoveredValue2393 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2118)).add((java.lang.Object)(recoveredValue2392));
                                                            
                                                            break joinrecoveredValue2390;
                                                         }
                                                         }
                                                         int recoveredValue2395 = recoveredValue2133 + (1);
                                                         recoveredValue2404 = (int)(recoveredValue2395);
                                          recoveredValue2405 = (int)(recoveredValue2134);
                                                         break joinrecoveredValue2373;
                                                      }
                                                   } else {
                                                      com.spire.presentation.packages.sprwica recoveredValue2397 = com.spire.presentation.packages.sprwica.spr_u201D_;
                                                      boolean recoveredValue2398 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2118)).add((java.lang.Object)(recoveredValue2397));
                                                      recoveredValue2404 = (int)(recoveredValue2133);
                                          recoveredValue2405 = (int)(recoveredValue2134);
                                                      break joinrecoveredValue2373;
                                                   }
                                                } else {
                                                   int recoveredValue2400 = recoveredValue2134 + (1);
                                                   com.spire.presentation.packages.sprwica recoveredValue2401 = com.spire.presentation.packages.sprwica.spr_u2019_;
                                                   boolean recoveredValue2402 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2118)).add((java.lang.Object)(recoveredValue2401));
                                                   recoveredValue2404 = (int)(recoveredValue2133);
                                          recoveredValue2405 = (int)(recoveredValue2400);
                                                   break joinrecoveredValue2373;
                                                }
                                                }
                                                int recoveredValue2406 = recoveredValue2135 + (1);
                                                int recoveredValue2407 = (int)(recoveredValue2404);
                                                int recoveredValue2408 = (int)(recoveredValue2405);
                                                int recoveredValue2409 = (int)(recoveredValue2406);
                                                int recoveredValue2410 = (int)(recoveredValue2406);
                                                recoveredValue2133 = recoveredValue2407;
                                                recoveredValue2134 = recoveredValue2408;
                                                recoveredValue2135 = recoveredValue2409;
                                                recoveredValue2136 = recoveredValue2410;
                                                continue looprecoveredValue2137;
                                             }
                                          }
                                       } else {
                                          java.lang.Object recoveredValue2411 = ((java.util.Iterator)(recoveredValue2124)).next();
                                          com.spire.presentation.packages.sprsqr recoveredValue2412 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue2411));
                                          com.spire.presentation.packages.sprsqr recoveredValue2413 = recoveredValue2412;
                                          long recoveredValue2414 = 0L;
                                          long recoveredValue2415 = 0L;
                                          java.lang.String recoveredValue2416 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2413)).spr_u2514__u2022_();
                                          java.lang.String recoveredValue2417 = "Close";
                                          if (((java.lang.Object)(recoveredValue2416)) == ((java.lang.Object)(recoveredValue2417))) {
                                             continue looprecoveredValue2125;
                                          } else {
                                             java.lang.String recoveredValue2418 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2413)).spr_u2514__u2022_();
                                             java.lang.String recoveredValue2419 = "Close1";
                                             if (((java.lang.Object)(recoveredValue2418)) != ((java.lang.Object)(recoveredValue2419))) {
                                                com.spire.presentation.packages.sprsuja recoveredValue2420 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2413)).spr_u25A8__u21A0_();
                                                float recoveredValue2421 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2420)).spr_u2546__uFEFF__u2014_();
                                                float recoveredValue2422 = (recoveredValue2421 * 12700.0F);
                                                float recoveredValue2423 = (recoveredValue2422 - recoveredValue2113);
                                                long recoveredValue2424 = (long)(recoveredValue2423);
                                                long recoveredValue2425 = recoveredValue2424;
                                                com.spire.presentation.packages.sprsuja recoveredValue2426 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2413)).spr_u25A8__u21A0_();
                                                float recoveredValue2427 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2426)).spr_u3181_();
                                                float recoveredValue2428 = (recoveredValue2427 * 12700.0F);
                                                float recoveredValue2429 = (recoveredValue2428 - recoveredValue2115);
                                                long recoveredValue2430 = (long)(recoveredValue2429);
                                                long recoveredValue2431 = recoveredValue2430;
                                                recoveredValue2122[recoveredValue2126] = recoveredValue2425;
                                                int recoveredValue2432 = (recoveredValue2126 + 1);
                                                recoveredValue2122[recoveredValue2432] = recoveredValue2431;
                                                int recoveredValue2433 = (recoveredValue2126 + 2);
                                                int recoveredValue2434 = recoveredValue2433;
                                                int recoveredValue2435 = (int)(recoveredValue2434);
                                                java.util.Iterator recoveredValue2436 = (java.util.Iterator)(recoveredValue2124);
                                                recoveredValue2126 = recoveredValue2435;
                                                recoveredValue2127 = recoveredValue2436;
                                                continue looprecoveredValue2128;
                                             } else {
                                                int recoveredValue2437 = (int)(recoveredValue2126);
                                                java.util.Iterator recoveredValue2438 = (java.util.Iterator)(recoveredValue2124);
                                                recoveredValue2126 = recoveredValue2437;
                                                recoveredValue2127 = recoveredValue2438;
                                                continue looprecoveredValue2128;
                                             }
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 java.lang.Object recoveredValue2439 = ((java.util.Iterator)(recoveredValue2107)).next();
                                 com.spire.presentation.packages.sprsqr recoveredValue2440 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue2439));
                                 com.spire.presentation.packages.sprsqr recoveredValue2441 = recoveredValue2440;
                                 com.spire.presentation.packages.sprsuja recoveredValue2442 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2440)).spr_u25A8__u21A0_();
                                 float recoveredValue2443 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2442)).spr_u3181_();
                                 int recoveredValue2444 = (recoveredValue2443 < recoveredValue2108 ? -1 : recoveredValue2443 == recoveredValue2108 ? 0 : 1);
                                 float recoveredValue2451;
                                 joinrecoveredValue2445: {
                           if (recoveredValue2444 >= 0) {
                                    recoveredValue2451 = (float)(recoveredValue2108);
                                    break joinrecoveredValue2445;
                                 } else {
                                    com.spire.presentation.packages.sprsuja recoveredValue2447 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2441)).spr_u25A8__u21A0_();
                                    float recoveredValue2448 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2447)).spr_u3181_();
                                    float recoveredValue2449 = recoveredValue2448;
                                    recoveredValue2451 = (float)(recoveredValue2449);
                                    break joinrecoveredValue2445;
                                 }
                                 }
                                 com.spire.presentation.packages.sprsuja recoveredValue2452 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2441)).spr_u25A8__u21A0_();
                                 float recoveredValue2453 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2452)).spr_u3181_();
                                 int recoveredValue2454 = (recoveredValue2453 > recoveredValue2109 ? 1 : recoveredValue2453 == recoveredValue2109 ? 0 : -1);
                                 if (recoveredValue2454 <= 0) {
                                    float recoveredValue2455 = (float)(recoveredValue2451);
                                    float recoveredValue2456 = (float)(recoveredValue2109);
                                    recoveredValue2108 = recoveredValue2455;
                                    recoveredValue2109 = recoveredValue2456;
                                    continue looprecoveredValue2110;
                                 } else {
                                    com.spire.presentation.packages.sprsuja recoveredValue2457 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2441)).spr_u25A8__u21A0_();
                                    float recoveredValue2458 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2457)).spr_u3181_();
                                    float recoveredValue2459 = recoveredValue2458;
                                    float recoveredValue2460 = (float)(recoveredValue2451);
                                    float recoveredValue2461 = (float)(recoveredValue2459);
                                    recoveredValue2108 = recoveredValue2460;
                                    recoveredValue2109 = recoveredValue2461;
                                    continue looprecoveredValue2110;
                                 }
                              }
                           }
                        } else {
                           java.lang.Object recoveredValue2462 = ((java.util.Iterator)(recoveredValue2101)).next();
                           com.spire.presentation.packages.sprsqr recoveredValue2463 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue2462));
                           com.spire.presentation.packages.sprsqr recoveredValue2464 = recoveredValue2463;
                           com.spire.presentation.packages.sprsuja recoveredValue2465 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2463)).spr_u25A8__u21A0_();
                           float recoveredValue2466 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2465)).spr_u2546__uFEFF__u2014_();
                           int recoveredValue2467 = (recoveredValue2466 < recoveredValue2102 ? -1 : recoveredValue2466 == recoveredValue2102 ? 0 : 1);
                           float recoveredValue2474;
                           joinrecoveredValue2468: {
                     if (recoveredValue2467 >= 0) {
                              recoveredValue2474 = (float)(recoveredValue2102);
                              break joinrecoveredValue2468;
                           } else {
                              com.spire.presentation.packages.sprsuja recoveredValue2470 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2464)).spr_u25A8__u21A0_();
                              float recoveredValue2471 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2470)).spr_u2546__uFEFF__u2014_();
                              float recoveredValue2472 = recoveredValue2471;
                              recoveredValue2474 = (float)(recoveredValue2472);
                              break joinrecoveredValue2468;
                           }
                           }
                           com.spire.presentation.packages.sprsuja recoveredValue2475 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2464)).spr_u25A8__u21A0_();
                           float recoveredValue2476 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2475)).spr_u2546__uFEFF__u2014_();
                           int recoveredValue2477 = (recoveredValue2476 > recoveredValue2103 ? 1 : recoveredValue2476 == recoveredValue2103 ? 0 : -1);
                           if (recoveredValue2477 <= 0) {
                              float recoveredValue2478 = (float)(recoveredValue2474);
                              float recoveredValue2479 = (float)(recoveredValue2103);
                              recoveredValue2102 = recoveredValue2478;
                              recoveredValue2103 = recoveredValue2479;
                              continue looprecoveredValue2104;
                           } else {
                              com.spire.presentation.packages.sprsuja recoveredValue2480 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2464)).spr_u25A8__u21A0_();
                              float recoveredValue2481 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2480)).spr_u2546__uFEFF__u2014_();
                              float recoveredValue2482 = recoveredValue2481;
                              float recoveredValue2483 = (float)(recoveredValue2474);
                              float recoveredValue2484 = (float)(recoveredValue2482);
                              recoveredValue2102 = recoveredValue2483;
                              recoveredValue2103 = recoveredValue2484;
                              continue looprecoveredValue2104;
                           }
                        }
                     }
                  } else {
                     boolean recoveredValue2485 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2534__u2540_();
                     if ((recoveredValue2485 ? 1 : 0) != 0) {
                        float recoveredValue2486 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u222B__u00AC_();
                        long recoveredValue2487 = (long)(recoveredValue2486);
                        long recoveredValue2488 = recoveredValue2487;
                        float recoveredValue2489 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2525__uFEFF__u2014_();
                        long recoveredValue2490 = (long)(recoveredValue2489);
                        long recoveredValue2491 = recoveredValue2490;
                        com.spire.presentation.packages.sprvrx recoveredValue2493 = new com.spire.presentation.packages.sprvrx();
                        com.spire.presentation.packages.sprvrx recoveredValue2494 = recoveredValue2493;
                        com.spire.presentation.packages.sprgeja recoveredValue2495 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                        com.spire.presentation.packages.sprgeja recoveredValue2496 = com.spire.presentation.packages.sprgeja.spr_u2031_;
                        com.spire.presentation.packages.sprvrx recoveredValue2538;
                        joinrecoveredValue2497: {
                  if (((java.lang.Object)(recoveredValue2495)) == ((java.lang.Object)(recoveredValue2496))) {
                           com.spire.presentation.packages.sprvrx recoveredValue2498 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                           com.spire.presentation.packages.sprvrx recoveredValue2499 = recoveredValue2498;
                           recoveredValue2538 = (com.spire.presentation.packages.sprvrx)(recoveredValue2499);
                           break joinrecoveredValue2497;
                        } else {
                           com.spire.presentation.packages.sprgeja recoveredValue2501 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                           float recoveredValue2502 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2501)).spr_u222B__u00AC_();
                           int recoveredValue2503 = (recoveredValue2502 > 1000.0F ? 1 : recoveredValue2502 == 1000.0F ? 0 : -1);
                           if (recoveredValue2503 == 0) {
                              com.spire.presentation.packages.sprvrx recoveredValue2504 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                              com.spire.presentation.packages.sprvrx recoveredValue2505 = recoveredValue2504;
                              recoveredValue2538 = (com.spire.presentation.packages.sprvrx)(recoveredValue2505);
                              break joinrecoveredValue2497;
                           } else {
                              com.spire.presentation.packages.sprgeja recoveredValue2507 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                              float recoveredValue2508 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2507)).spr_u2525__uFEFF__u2014_();
                              int recoveredValue2509 = (recoveredValue2508 > 1000.0F ? 1 : recoveredValue2508 == 1000.0F ? 0 : -1);
                              if (recoveredValue2509 == 0) {
                                 com.spire.presentation.packages.sprvrx recoveredValue2510 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                                 com.spire.presentation.packages.sprvrx recoveredValue2511 = recoveredValue2510;
                                 recoveredValue2538 = (com.spire.presentation.packages.sprvrx)(recoveredValue2511);
                                 break joinrecoveredValue2497;
                              } else {
                                 com.spire.presentation.packages.sprvrx recoveredValue2513 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                                 com.spire.presentation.packages.sprgeja recoveredValue2514 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u00A9_();
                                 com.spire.presentation.packages.sprvrx recoveredValue2515 = this.spr_u3181__u2542_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsqr>)(recoveredValue2513), (com.spire.presentation.packages.sprgeja)(recoveredValue2514));
                                 com.spire.presentation.packages.sprvrx recoveredValue2516 = recoveredValue2515;
                                 int recoveredValue2517 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2515)).size();
                                 if (!(recoveredValue2517 != 0)) {
                                    return;
                                 }
                                 int recoveredValue2518 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2516)).size();
                                 if (recoveredValue2518 != 4) {
                                    recoveredValue2538 = (com.spire.presentation.packages.sprvrx)(recoveredValue2516);
                                    break joinrecoveredValue2497;
                                 } else {
                                    java.lang.Object recoveredValue2520 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2516)).get((int)(0));
                                    com.spire.presentation.packages.sprsqr recoveredValue2521 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue2520));
                                    com.spire.presentation.packages.sprsuja recoveredValue2522 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2521)).spr_u25A8__u21A0_();
                                    java.lang.Object recoveredValue2523 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2516)).get((int)(3));
                                    com.spire.presentation.packages.sprsqr recoveredValue2524 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue2523));
                                    com.spire.presentation.packages.sprsuja recoveredValue2525 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2524)).spr_u25A8__u21A0_();
                                    boolean recoveredValue2526 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2522)).equals((java.lang.Object)(recoveredValue2525));
                                    if ((recoveredValue2526 ? 1 : 0) == 0) {
                                       recoveredValue2538 = (com.spire.presentation.packages.sprvrx)(recoveredValue2516);
                                       break joinrecoveredValue2497;
                                    } else {
                                       com.spire.presentation.packages.sprvrx recoveredValue2529 = new com.spire.presentation.packages.sprvrx();
                                       com.spire.presentation.packages.sprvrx recoveredValue2530 = recoveredValue2529;
                                       java.lang.Object recoveredValue2531 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2516)).get((int)(1));
                                       boolean recoveredValue2532 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2529)).add((java.lang.Object)(recoveredValue2531));
                                       java.lang.Object recoveredValue2533 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2516)).get((int)(0));
                                       boolean recoveredValue2534 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2530)).add((java.lang.Object)(recoveredValue2533));
                                       java.lang.Object recoveredValue2535 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2516)).get((int)(2));
                                       boolean recoveredValue2536 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2530)).add((java.lang.Object)(recoveredValue2535));
                                       ((com.spire.presentation.packages.sprvrx)(recoveredValue2516)).clear();
                                       ((com.spire.presentation.packages.sprvrx)(recoveredValue2516)).spr_u2500__u2584_((com.spire.presentation.packages.sprqq)(recoveredValue2530));
                                       recoveredValue2538 = (com.spire.presentation.packages.sprvrx)(recoveredValue2516);
                                       break joinrecoveredValue2497;
                                    }
                                 }
                              }
                           }
                        }
                        }
                        int recoveredValue2539 = 0;
                        float recoveredValue2540 = 3.4028234663852886e+38F;
                        float recoveredValue2541 = 3.4028234663852886e+38F;
                        float recoveredValue2542 = 1.401298464324817e-45F;
                        float recoveredValue2543 = 1.401298464324817e-45F;
                        java.util.Iterator recoveredValue2544 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2538)).iterator();
                        java.util.Iterator recoveredValue2545 = recoveredValue2544;
                        float recoveredValue2546 = (float)(recoveredValue2540);
                        float recoveredValue2547 = (float)(recoveredValue2542);
                        looprecoveredValue2548: while (true) {
                           boolean recoveredValue2549 = ((java.util.Iterator)(recoveredValue2545)).hasNext();
                           if ((recoveredValue2549 ? 1 : 0) == 0) {
                              java.util.Iterator recoveredValue2550 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2538)).iterator();
                              java.util.Iterator recoveredValue2551 = recoveredValue2550;
                              float recoveredValue2552 = (float)(recoveredValue2541);
                              float recoveredValue2553 = (float)(recoveredValue2543);
                              looprecoveredValue2554: while (true) {
                                 boolean recoveredValue2555 = ((java.util.Iterator)(recoveredValue2551)).hasNext();
                                 if ((recoveredValue2555 ? 1 : 0) == 0) {
                                    float recoveredValue2556 = (recoveredValue2546 * 12700.0F);
                                    float recoveredValue2557 = recoveredValue2556;
                                    float recoveredValue2558 = (recoveredValue2552 * 12700.0F);
                                    float recoveredValue2559 = recoveredValue2558;
                                    com.spire.presentation.packages.sprvrx recoveredValue2561 = new com.spire.presentation.packages.sprvrx();
                                    com.spire.presentation.packages.sprvrx recoveredValue2562 = recoveredValue2561;
                                    int recoveredValue2563 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2538)).size();
                                    int recoveredValue2564 = (recoveredValue2563 * 2);
                                    long[] recoveredValue2565 = new long[recoveredValue2564];
                                    long[] recoveredValue2566 = recoveredValue2565;
                                    java.util.Iterator recoveredValue2567 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2538)).iterator();
                                    java.util.Iterator recoveredValue2568 = recoveredValue2567;
                                    looprecoveredValue2569: while (true) {
                                       int recoveredValue2570 = (int)(recoveredValue2539);
                                       java.util.Iterator recoveredValue2571 = (java.util.Iterator)(recoveredValue2568);
                                       looprecoveredValue2572: while (true) {
                                          boolean recoveredValue2573 = ((java.util.Iterator)(recoveredValue2571)).hasNext();
                                          if ((recoveredValue2573 ? 1 : 0) == 0) {
                                             int recoveredValue2574 = 1;
                                             int recoveredValue2575 = 0;
                                             int recoveredValue2576 = 0;
                                             int recoveredValue2577 = (int)(recoveredValue2574);
                                             int recoveredValue2578 = (int)(recoveredValue2575);
                                             int recoveredValue2579 = (int)(recoveredValue2576);
                                             int recoveredValue2580 = (int)(0);
                                             looprecoveredValue2581: while (true) {
                                                int recoveredValue2582 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2538)).size();
                                                if (recoveredValue2580 >= recoveredValue2582) {
                                                   int recoveredValue2583 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2562)).size();
                                                   com.spire.presentation.packages.sprwica[] recoveredValue2584 = new com.spire.presentation.packages.sprwica[recoveredValue2583];
                                                   com.spire.presentation.packages.sprwica[] recoveredValue2585 = recoveredValue2584;
                                                   int recoveredValue2586 = 0;
                                                   int recoveredValue2587 = (int)(recoveredValue2586);
                                                   int recoveredValue2588 = (int)(0);
                                                   looprecoveredValue2589: while (true) {
                                                      int recoveredValue2590 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2562)).size();
                                                      if (recoveredValue2588 >= recoveredValue2590) {
                                                         com.spire.presentation.packages.sprgeja recoveredValue2602 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)((new com.spire.presentation.packages.sprsuja((float)(((recoveredValue2557 / 12700.0F))), (float)(((recoveredValue2559 / 12700.0F)))))), (com.spire.presentation.packages.sprphja)((new com.spire.presentation.packages.sprphja((float)(((recoveredValue2547 - ((recoveredValue2557 / 12700.0F))))), (float)(((recoveredValue2553 - ((recoveredValue2559 / 12700.0F)))))))));
                                                         com.spire.presentation.packages.sprgeja recoveredValue2603 = recoveredValue2602;
                                                         com.spire.presentation.packages.sprsjca recoveredValue2612 = new com.spire.presentation.packages.sprsjca((com.spire.presentation.packages.sprwica[])(recoveredValue2585), (long[])(recoveredValue2566), (long)(((((long)((((com.spire.presentation.packages.sprgeja)(recoveredValue2603)).spr_u222B__u00AC_()))) * 12700L))), (long)(((((long)((((com.spire.presentation.packages.sprgeja)(recoveredValue2603)).spr_u2525__uFEFF__u2014_()))) * 12700L))), (com.spire.presentation.packages.sprlpca)((com.spire.presentation.packages.sprlpca.spr_u203C_)), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                                                         com.spire.presentation.packages.sprsjca recoveredValue2613 = recoveredValue2612;
                                                         com.spire.presentation.packages.sprsjca[] recoveredValue2614 = new com.spire.presentation.packages.sprsjca[1];
                                                         com.spire.presentation.packages.sprsjca[] recoveredValue2615 = recoveredValue2614;
                                                         ((java.lang.Object[])(recoveredValue2614))[0] = recoveredValue2613;
                                                         com.spire.presentation.ShapeAdjust[] recoveredValue2616 = new com.spire.presentation.ShapeAdjust[0];
                                                         com.spire.presentation.ShapeAdjust[] recoveredValue2617 = recoveredValue2616;
                                                         com.spire.presentation.packages.sprmlz[] recoveredValue2618 = new com.spire.presentation.packages.sprmlz[0];
                                                         com.spire.presentation.packages.sprmlz[] recoveredValue2619 = recoveredValue2618;
                                                         com.spire.presentation.packages.sprepr recoveredValue2621 = new com.spire.presentation.packages.sprepr((com.spire.presentation.ShapeAdjust[])(recoveredValue2617), (com.spire.presentation.packages.sprmlz[])(recoveredValue2619), (com.spire.presentation.packages.sprhoz[])(null), (com.spire.presentation.packages.spripz[])(null), (com.spire.presentation.packages.sprsjca[])(recoveredValue2615), (com.spire.presentation.packages.sprgoz)(null), (com.spire.presentation.packages.sprgoz)(null));
                                                         com.spire.presentation.packages.sprepr recoveredValue2622 = recoveredValue2621;
                                                         java.lang.Object recoveredValue2623 = null;
                                                         com.spire.presentation.IAutoShape recoveredValue2624 = (com.spire.presentation.IAutoShape)((com.spire.presentation.IAutoShape)(recoveredValue2623));
                                                         com.spire.presentation.IAutoShape recoveredValue2635;
                                                         tryExitrecoveredValue2625: {
                                                   try {
                                                            com.spire.presentation.ShapeCollection recoveredValue2626 = ((com.spire.presentation.ISlide)(arg1)).getShapes();
                                                            com.spire.presentation.ShapeType recoveredValue2627 = com.spire.presentation.ShapeType.CUSTOM;
                                                            com.spire.presentation.IAutoShape recoveredValue2628 = ((com.spire.presentation.ShapeCollection)(recoveredValue2626)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue2627), (com.spire.presentation.packages.sprgeja)(recoveredValue2603));
                                                            com.spire.presentation.IAutoShape recoveredValue2629 = recoveredValue2628;
                                                            recoveredValue2624 = (com.spire.presentation.IAutoShape)(recoveredValue2629);
                                                            com.spire.presentation.ShapeNode recoveredValue2630 = (com.spire.presentation.ShapeNode)((java.lang.Object)(recoveredValue2628));
                                                            ((com.spire.presentation.ShapeNode)(recoveredValue2630)).spr_u2031_ = recoveredValue2622;
                                                            recoveredValue2635 = (com.spire.presentation.IAutoShape)(recoveredValue2629);
                                                            break tryExitrecoveredValue2625;
                                                         } catch (java.lang.Exception recoveredValue2632) {
                                                            com.spire.presentation.IAutoShape recoveredValue2633 = recoveredValue2624;
                                                            recoveredValue2635 = (com.spire.presentation.IAutoShape)(recoveredValue2633);
                                                            break tryExitrecoveredValue2625;
                                                         }
                                                         }
                                                         float recoveredValue2636 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
                                                         int recoveredValue2637 = (recoveredValue2636 > 0.0F ? 1 : recoveredValue2636 == 0.0F ? 0 : -1);
                                                         joinrecoveredValue2638: {
                                                   if (recoveredValue2637 != 0) {
                                                            com.spire.presentation.TextLineFormat recoveredValue2639 = ((com.spire.presentation.IShape)(recoveredValue2635)).getLine();
                                                            float recoveredValue2640 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
                                                            double recoveredValue2641 = (double)(recoveredValue2640);
                                                            ((com.spire.presentation.TextLineFormat)(recoveredValue2639)).setWidth((double)(recoveredValue2641));
                                                            com.spire.presentation.TextLineFormat recoveredValue2642 = ((com.spire.presentation.IShape)(recoveredValue2635)).getLine();
                                                            com.spire.presentation.drawing.FillFormatType recoveredValue2643 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                                            ((com.spire.presentation.TextLineFormat)(recoveredValue2642)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue2643));
                                                            com.spire.presentation.TextLineFormat recoveredValue2644 = ((com.spire.presentation.IShape)(recoveredValue2635)).getLine();
                                                            com.spire.presentation.drawing.ColorFormat recoveredValue2645 = ((com.spire.presentation.TextLineFormat)(recoveredValue2644)).getSolidFillColor();
                                                            com.spire.presentation.packages.sprwbp recoveredValue2646 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u251C__u250F_();
                                                            int recoveredValue2647 = ((com.spire.presentation.packages.sprwbp)(recoveredValue2646)).spr_u2447__u2528_();
                                                            com.spire.presentation.packages.sprmqja recoveredValue2648 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue2647));
                                                            ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2645)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue2648));
                                                            float[] recoveredValue2649 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
                                                            int recoveredValue2650 = recoveredValue2649.length;
                                                            joinrecoveredValue2651: {
                                                      if (recoveredValue2650 <= 0) {
                                                               
                                                               break joinrecoveredValue2651;
                                                            } else {
                                                               com.spire.presentation.TextLineFormat recoveredValue2653 = ((com.spire.presentation.IShape)(recoveredValue2635)).getLine();
                                                               com.spire.presentation.LineDashStyleType recoveredValue2654 = com.spire.presentation.LineDashStyleType.DASH;
                                                               ((com.spire.presentation.TextLineFormat)(recoveredValue2653)).setDashStyle((com.spire.presentation.LineDashStyleType)(recoveredValue2654));
                                                               com.spire.presentation.TextLineFormat recoveredValue2655 = ((com.spire.presentation.IShape)(recoveredValue2635)).getLine();
                                                               float[] recoveredValue2656 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
                                                               ((com.spire.presentation.TextLineFormat)(recoveredValue2655)).spr_u232D__u2520_((float[])(recoveredValue2656));
                                                               
                                                               break joinrecoveredValue2651;
                                                            }
                                                            }
                                                            
                                                            break joinrecoveredValue2638;
                                                         } else {
                                                            com.spire.presentation.TextLineFormat recoveredValue2659 = ((com.spire.presentation.IShape)(recoveredValue2635)).getLine();
                                                            ((com.spire.presentation.TextLineFormat)(recoveredValue2659)).setWidth((double)(0.0D));
                                                            com.spire.presentation.TextLineFormat recoveredValue2660 = ((com.spire.presentation.IShape)(recoveredValue2635)).getLine();
                                                            com.spire.presentation.drawing.FillFormatType recoveredValue2661 = com.spire.presentation.drawing.FillFormatType.NONE;
                                                            ((com.spire.presentation.TextLineFormat)(recoveredValue2660)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue2661));
                                                            
                                                            break joinrecoveredValue2638;
                                                         }
                                                         }
                                                         com.spire.presentation.packages.sprpip recoveredValue2663 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                         joinrecoveredValue2664: {
                                                   if (recoveredValue2663 == null) {
                                                            com.spire.presentation.drawing.FillFormat recoveredValue2665 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                            com.spire.presentation.drawing.FillFormatType recoveredValue2666 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                                            ((com.spire.presentation.drawing.FillFormat)(recoveredValue2665)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue2666));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue2667 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                            com.spire.presentation.drawing.ColorFormat recoveredValue2668 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2667)).getSolidColor();
                                                            com.spire.presentation.packages.sprmqja recoveredValue2669 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u253B__u2026_();
                                                            ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2668)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue2669));
                                                            
                                                            break joinrecoveredValue2664;
                                                         } else {
                                                            com.spire.presentation.packages.sprpip recoveredValue2671 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            byte[] recoveredValue2672 = ((com.spire.presentation.packages.sprpip)(recoveredValue2671)).spr_u2013__u2508_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue2673 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2517__u252E_();
                                                            com.spire.presentation.packages.sprpip recoveredValue2674 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue2675 = ((com.spire.presentation.packages.sprpip)(recoveredValue2674)).spr_u203B__u2122_();
                                                            byte[] recoveredValue2676 = this.spr_u25A5__u2542_((byte[])(recoveredValue2672), (com.spire.presentation.packages.sprqgp)(recoveredValue2673), (com.spire.presentation.packages.sprqgp)(recoveredValue2675));
                                                            byte[] recoveredValue2677 = recoveredValue2676;
                                                            com.spire.presentation.packages.sprpdja recoveredValue2679 = new com.spire.presentation.packages.sprpdja((byte[])(recoveredValue2677));
                                                            com.spire.presentation.packages.sprpdja recoveredValue2680 = recoveredValue2679;
                                                            com.spire.presentation.Presentation recoveredValue2681 = ((com.spire.presentation.ISlide)(arg1)).getPresentation();
                                                            com.spire.presentation.collections.ImageCollection recoveredValue2682 = ((com.spire.presentation.Presentation)(recoveredValue2681)).getImages();
                                                            com.spire.presentation.drawing.IImageData recoveredValue2683 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue2682)).spr_u2580__u3004_((com.spire.presentation.packages.spreen)(recoveredValue2680));
                                                            com.spire.presentation.drawing.IImageData recoveredValue2684 = recoveredValue2683;
                                                            com.spire.presentation.drawing.FillFormat recoveredValue2685 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                            com.spire.presentation.drawing.FillFormatType recoveredValue2686 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                                                            ((com.spire.presentation.drawing.FillFormat)(recoveredValue2685)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue2686));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue2687 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                            com.spire.presentation.drawing.PictureFillFormat recoveredValue2688 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2687)).getPictureFill();
                                                            com.spire.presentation.PictureShape recoveredValue2689 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2688)).getPicture();
                                                            ((com.spire.presentation.PictureShape)(recoveredValue2689)).setEmbedImage((com.spire.presentation.drawing.IImageData)(recoveredValue2684));
                                                            com.spire.presentation.packages.sprpip recoveredValue2690 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                            com.spire.presentation.packages.sprqgp recoveredValue2691 = ((com.spire.presentation.packages.sprpip)(recoveredValue2690)).spr_u203B__u2122_();
                                                            float recoveredValue2692 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2691)).spr_u254B__u2527_();
                                                            float recoveredValue2693 = java.lang.Math.abs((float)(recoveredValue2692));
                                                            int recoveredValue2694 = (recoveredValue2693 < 1.0F ? -1 : recoveredValue2693 == 1.0F ? 0 : 1);
                                                            if (recoveredValue2694 > 0) {
                                                               com.spire.presentation.drawing.FillFormat recoveredValue2695 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                               com.spire.presentation.drawing.PictureFillFormat recoveredValue2696 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2695)).getPictureFill();
                                                               com.spire.presentation.drawing.PictureFillType recoveredValue2697 = com.spire.presentation.drawing.PictureFillType.TILE;
                                                               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2696)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue2697));
                                                               com.spire.presentation.drawing.FillFormat recoveredValue2698 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                               com.spire.presentation.drawing.PictureFillFormat recoveredValue2699 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2698)).getPictureFill();
                                                               com.spire.presentation.packages.sprpip recoveredValue2700 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                               com.spire.presentation.packages.sprqgp recoveredValue2701 = ((com.spire.presentation.packages.sprpip)(recoveredValue2700)).spr_u203B__u2122_();
                                                               float recoveredValue2702 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2701)).spr_u254B__u2527_();
                                                               float recoveredValue2703 = java.lang.Math.abs((float)(recoveredValue2702));
                                                               float recoveredValue2704 = (recoveredValue2703 * 1.3333300352096558F);
                                                               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2699)).setScaleX((float)(recoveredValue2704));
                                                               com.spire.presentation.drawing.FillFormat recoveredValue2705 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                               com.spire.presentation.drawing.PictureFillFormat recoveredValue2706 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2705)).getPictureFill();
                                                               com.spire.presentation.packages.sprpip recoveredValue2707 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                               com.spire.presentation.packages.sprqgp recoveredValue2708 = ((com.spire.presentation.packages.sprpip)(recoveredValue2707)).spr_u203B__u2122_();
                                                               float recoveredValue2709 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2708)).spr_u2539__u2527_();
                                                               float recoveredValue2710 = java.lang.Math.abs((float)(recoveredValue2709));
                                                               float recoveredValue2711 = (recoveredValue2710 * 1.3333300352096558F);
                                                               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2706)).setScaleY((float)(recoveredValue2711));
                                                               com.spire.presentation.drawing.FillFormat recoveredValue2712 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                               com.spire.presentation.drawing.PictureFillFormat recoveredValue2713 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2712)).getPictureFill();
                                                               com.spire.presentation.packages.sprpip recoveredValue2714 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                               com.spire.presentation.packages.sprqgp recoveredValue2715 = ((com.spire.presentation.packages.sprpip)(recoveredValue2714)).spr_u203B__u2122_();
                                                               float recoveredValue2716 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2715)).spr_u251F__u2520_();
                                                               float recoveredValue2717 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2603)).spr_u2546__uFEFF__u2014_();
                                                               float recoveredValue2718 = (recoveredValue2716 - recoveredValue2717);
                                                               double recoveredValue2719 = (double)(recoveredValue2718);
                                                               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2713)).setHorizontalOffset((double)(recoveredValue2719));
                                                               com.spire.presentation.drawing.FillFormat recoveredValue2720 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                               com.spire.presentation.drawing.PictureFillFormat recoveredValue2721 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2720)).getPictureFill();
                                                               com.spire.presentation.packages.sprpip recoveredValue2722 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                               com.spire.presentation.packages.sprqgp recoveredValue2723 = ((com.spire.presentation.packages.sprpip)(recoveredValue2722)).spr_u203B__u2122_();
                                                               float recoveredValue2724 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2723)).spr_u2505__u2527_();
                                                               float recoveredValue2725 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2603)).spr_u3181_();
                                                               float recoveredValue2726 = (recoveredValue2724 - recoveredValue2725);
                                                               double recoveredValue2727 = (double)(recoveredValue2726);
                                                               ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2721)).setVerticalOffset((double)(recoveredValue2727));
                                                               
                                                               break joinrecoveredValue2664;
                                                            } else {
                                                               com.spire.presentation.packages.sprpip recoveredValue2729 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                               com.spire.presentation.packages.sprqgp recoveredValue2730 = ((com.spire.presentation.packages.sprpip)(recoveredValue2729)).spr_u203B__u2122_();
                                                               float recoveredValue2731 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2730)).spr_u2539__u2527_();
                                                               float recoveredValue2732 = java.lang.Math.abs((float)(recoveredValue2731));
                                                               int recoveredValue2733 = (recoveredValue2732 < 1.0F ? -1 : recoveredValue2732 == 1.0F ? 0 : 1);
                                                               if (recoveredValue2733 > 0) {
                                                                  com.spire.presentation.drawing.FillFormat recoveredValue2734 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                                  com.spire.presentation.drawing.PictureFillFormat recoveredValue2735 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2734)).getPictureFill();
                                                                  com.spire.presentation.drawing.PictureFillType recoveredValue2736 = com.spire.presentation.drawing.PictureFillType.TILE;
                                                                  ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2735)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue2736));
                                                                  com.spire.presentation.drawing.FillFormat recoveredValue2737 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                                  com.spire.presentation.drawing.PictureFillFormat recoveredValue2738 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2737)).getPictureFill();
                                                                  com.spire.presentation.packages.sprpip recoveredValue2739 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                                  com.spire.presentation.packages.sprqgp recoveredValue2740 = ((com.spire.presentation.packages.sprpip)(recoveredValue2739)).spr_u203B__u2122_();
                                                                  float recoveredValue2741 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2740)).spr_u254B__u2527_();
                                                                  float recoveredValue2742 = java.lang.Math.abs((float)(recoveredValue2741));
                                                                  float recoveredValue2743 = (recoveredValue2742 * 1.3333300352096558F);
                                                                  ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2738)).setScaleX((float)(recoveredValue2743));
                                                                  com.spire.presentation.drawing.FillFormat recoveredValue2744 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                                  com.spire.presentation.drawing.PictureFillFormat recoveredValue2745 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2744)).getPictureFill();
                                                                  com.spire.presentation.packages.sprpip recoveredValue2746 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                                  com.spire.presentation.packages.sprqgp recoveredValue2747 = ((com.spire.presentation.packages.sprpip)(recoveredValue2746)).spr_u203B__u2122_();
                                                                  float recoveredValue2748 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2747)).spr_u2539__u2527_();
                                                                  float recoveredValue2749 = java.lang.Math.abs((float)(recoveredValue2748));
                                                                  float recoveredValue2750 = (recoveredValue2749 * 1.3333300352096558F);
                                                                  ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2745)).setScaleY((float)(recoveredValue2750));
                                                                  com.spire.presentation.drawing.FillFormat recoveredValue2751 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                                  com.spire.presentation.drawing.PictureFillFormat recoveredValue2752 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2751)).getPictureFill();
                                                                  com.spire.presentation.packages.sprpip recoveredValue2753 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                                  com.spire.presentation.packages.sprqgp recoveredValue2754 = ((com.spire.presentation.packages.sprpip)(recoveredValue2753)).spr_u203B__u2122_();
                                                                  float recoveredValue2755 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2754)).spr_u251F__u2520_();
                                                                  float recoveredValue2756 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2603)).spr_u2546__uFEFF__u2014_();
                                                                  float recoveredValue2757 = (recoveredValue2755 - recoveredValue2756);
                                                                  double recoveredValue2758 = (double)(recoveredValue2757);
                                                                  ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2752)).setHorizontalOffset((double)(recoveredValue2758));
                                                                  com.spire.presentation.drawing.FillFormat recoveredValue2759 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                                  com.spire.presentation.drawing.PictureFillFormat recoveredValue2760 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2759)).getPictureFill();
                                                                  com.spire.presentation.packages.sprpip recoveredValue2761 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                                                  com.spire.presentation.packages.sprqgp recoveredValue2762 = ((com.spire.presentation.packages.sprpip)(recoveredValue2761)).spr_u203B__u2122_();
                                                                  float recoveredValue2763 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2762)).spr_u2505__u2527_();
                                                                  float recoveredValue2764 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2603)).spr_u3181_();
                                                                  float recoveredValue2765 = (recoveredValue2763 - recoveredValue2764);
                                                                  double recoveredValue2766 = (double)(recoveredValue2765);
                                                                  ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2760)).setVerticalOffset((double)(recoveredValue2766));
                                                                  
                                                                  break joinrecoveredValue2664;
                                                               } else {
                                                                  com.spire.presentation.drawing.FillFormat recoveredValue2768 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                                  com.spire.presentation.drawing.PictureFillFormat recoveredValue2769 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2768)).getPictureFill();
                                                                  com.spire.presentation.drawing.PictureFillType recoveredValue2770 = com.spire.presentation.drawing.PictureFillType.STRETCH;
                                                                  ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue2769)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue2770));
                                                                  
                                                                  break joinrecoveredValue2664;
                                                               }
                                                            }
                                                         }
                                                         }
                                                         boolean recoveredValue2772 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2542__u2540_();
                                                         if ((recoveredValue2772 ? 1 : 0) == 0) {
                                                            return;
                                                         } else {
                                                            com.spire.presentation.drawing.FillFormat recoveredValue2773 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                            com.spire.presentation.drawing.FillFormatType recoveredValue2774 = com.spire.presentation.drawing.FillFormatType.GRADIENT;
                                                            ((com.spire.presentation.drawing.FillFormat)(recoveredValue2773)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue2774));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue2775 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                            com.spire.presentation.drawing.GradientFillFormat recoveredValue2776 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2775)).getGradient();
                                                            com.spire.presentation.drawing.GradientShapeType recoveredValue2777 = com.spire.presentation.drawing.GradientShapeType.LINEAR;
                                                            ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue2776)).setGradientShape((com.spire.presentation.drawing.GradientShapeType)(recoveredValue2777));
                                                            com.spire.presentation.drawing.FillFormat recoveredValue2778 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                            com.spire.presentation.drawing.GradientFillFormat recoveredValue2779 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2778)).getGradient();
                                                            com.spire.presentation.LinearGradientFill recoveredValue2780 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue2779)).getLinearGradientFill();
                                                            float recoveredValue2781 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u250C__u00B6_();
                                                            ((com.spire.presentation.LinearGradientFill)(recoveredValue2780)).setAngle((float)(recoveredValue2781));
                                                            com.spire.presentation.packages.sprfmp[] recoveredValue2782 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2020__u250D_();
                                                            com.spire.presentation.packages.sprfmp[] recoveredValue2783 = recoveredValue2782;
                                                            int recoveredValue2784 = recoveredValue2782.length;
                                                            int recoveredValue2785 = recoveredValue2784;
                                                            int recoveredValue2786 = 0;
                                                            int recoveredValue2787 = (int)(recoveredValue2786);
                                                            int recoveredValue2788 = (int)(0);
                                                            looprecoveredValue2789: while (true) {
                                                               if (recoveredValue2788 >= recoveredValue2785) {
                                                                  return;
                                                               } else {
                                                                  com.spire.presentation.packages.sprfmp recoveredValue2790 = recoveredValue2783[recoveredValue2787];
                                                                  com.spire.presentation.packages.sprfmp recoveredValue2791 = recoveredValue2790;
                                                                  com.spire.presentation.drawing.FillFormat recoveredValue2792 = ((com.spire.presentation.IShape)(recoveredValue2635)).getFill();
                                                                  com.spire.presentation.drawing.GradientFillFormat recoveredValue2793 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2792)).getGradient();
                                                                  com.spire.presentation.collections.GradientStopCollection recoveredValue2794 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue2793)).getGradientStops();
                                                                  float recoveredValue2795 = ((com.spire.presentation.packages.sprfmp)(recoveredValue2791)).spr_u25A6_();
                                                                  com.spire.presentation.packages.sprwbp recoveredValue2796 = ((com.spire.presentation.packages.sprfmp)(recoveredValue2791)).spr_u224C__u00B6_();
                                                                  int recoveredValue2797 = ((com.spire.presentation.packages.sprwbp)(recoveredValue2796)).spr_u2026__u00A9_();
                                                                  com.spire.presentation.packages.sprwbp recoveredValue2798 = ((com.spire.presentation.packages.sprfmp)(recoveredValue2791)).spr_u224C__u00B6_();
                                                                  int recoveredValue2799 = ((com.spire.presentation.packages.sprwbp)(recoveredValue2798)).spr_u2557__uFE3C_();
                                                                  com.spire.presentation.packages.sprwbp recoveredValue2800 = ((com.spire.presentation.packages.sprfmp)(recoveredValue2791)).spr_u224C__u00B6_();
                                                                  int recoveredValue2801 = ((com.spire.presentation.packages.sprwbp)(recoveredValue2800)).spr_u2584__u2020_();
                                                                  com.spire.presentation.packages.sprwbp recoveredValue2802 = ((com.spire.presentation.packages.sprfmp)(recoveredValue2791)).spr_u224C__u00B6_();
                                                                  int recoveredValue2803 = recoveredValue2787 + (1);
                                                                  int recoveredValue2804 = ((com.spire.presentation.packages.sprwbp)(recoveredValue2802)).spr_u2512__u00AC_();
                                                                  com.spire.presentation.packages.sprmqja recoveredValue2805 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue2797), (int)(recoveredValue2799), (int)(recoveredValue2801), (int)(recoveredValue2804));
                                                                  boolean recoveredValue2806 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue2794)).spr_u2501__u3027_((float)(recoveredValue2795), (com.spire.presentation.packages.sprmqja)(recoveredValue2805));
                                                                  int recoveredValue2807 = (int)(recoveredValue2803);
                                                                  int recoveredValue2808 = (int)(recoveredValue2803);
                                                                  recoveredValue2787 = recoveredValue2807;
                                                                  recoveredValue2788 = recoveredValue2808;
                                                                  continue looprecoveredValue2789;
                                                               }
                                                            }
                                                         }
                                                      } else {
                                                         java.lang.Object recoveredValue2809 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2562)).get((int)(recoveredValue2587));
                                                         com.spire.presentation.packages.sprwica recoveredValue2810 = (com.spire.presentation.packages.sprwica)((java.lang.Object)(recoveredValue2809));
                                                         int recoveredValue2811 = recoveredValue2587 + (1);
                                                         ((java.lang.Object[])(recoveredValue2585))[recoveredValue2587] = recoveredValue2810;
                                                         int recoveredValue2812 = (int)(recoveredValue2811);
                                                         int recoveredValue2813 = (int)(recoveredValue2811);
                                                         recoveredValue2587 = recoveredValue2812;
                                                         recoveredValue2588 = recoveredValue2813;
                                                         continue looprecoveredValue2589;
                                                      }
                                                   }
                                                } else {
                                                   java.lang.Object recoveredValue2814 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2538)).get((int)(recoveredValue2579));
                                                   com.spire.presentation.packages.sprsqr recoveredValue2815 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue2814));
                                                   com.spire.presentation.packages.sprsqr recoveredValue2816 = recoveredValue2815;
                                                   int recoveredValue2848;
                                                   int recoveredValue2849;
                                                   joinrecoveredValue2817: {
                                             if (recoveredValue2578 != 0) {
                                                      java.lang.String recoveredValue2818 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2816)).spr_u2514__u2022_();
                                                      java.lang.String recoveredValue2819 = "PsPolyLineSegment";
                                                      if (((java.lang.Object)(recoveredValue2818)) != ((java.lang.Object)(recoveredValue2819))) {
                                                         java.lang.String recoveredValue2820 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2816)).spr_u2514__u2022_();
                                                         java.lang.String recoveredValue2821 = "PsBezierSegment";
                                                         if (((java.lang.Object)(recoveredValue2820)) != ((java.lang.Object)(recoveredValue2821))) {
                                                            java.lang.String recoveredValue2822 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2816)).spr_u2514__u2022_();
                                                            java.lang.String recoveredValue2823 = "Close";
                                                            if (((java.lang.Object)(recoveredValue2822)) != ((java.lang.Object)(recoveredValue2823))) {
                                                               java.lang.String recoveredValue2824 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2816)).spr_u2514__u2022_();
                                                               java.lang.String recoveredValue2825 = "Close1";
                                                               if (((java.lang.Object)(recoveredValue2824)) != ((java.lang.Object)(recoveredValue2825))) {
                                                                  recoveredValue2848 = (int)(recoveredValue2577);
                                             recoveredValue2849 = (int)(recoveredValue2578);
                                                                  break joinrecoveredValue2817;
                                                               } else {
                                                                  int recoveredValue2827 = 0;
                                                                  recoveredValue2848 = (int)(recoveredValue2577);
                                             recoveredValue2849 = (int)(recoveredValue2827);
                                                                  break joinrecoveredValue2817;
                                                               }
                                                            } else {
                                                               com.spire.presentation.packages.sprwica recoveredValue2829 = com.spire.presentation.packages.sprwica.spr_u2031_;
                                                               boolean recoveredValue2830 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2562)).add((java.lang.Object)(recoveredValue2829));
                                                               int recoveredValue2831 = 0;
                                                               recoveredValue2848 = (int)(recoveredValue2577);
                                             recoveredValue2849 = (int)(recoveredValue2831);
                                                               break joinrecoveredValue2817;
                                                            }
                                                         } else {
                                                            int recoveredValue2833 = (recoveredValue2577 % 3);
                                                            joinrecoveredValue2834: {
                                                      if (recoveredValue2833 != 0) {
                                                               
                                                               break joinrecoveredValue2834;
                                                            } else {
                                                               com.spire.presentation.packages.sprwica recoveredValue2836 = com.spire.presentation.packages.sprwica.spr_u201C_;
                                                               boolean recoveredValue2837 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2562)).add((java.lang.Object)(recoveredValue2836));
                                                               
                                                               break joinrecoveredValue2834;
                                                            }
                                                            }
                                                            int recoveredValue2839 = recoveredValue2577 + (1);
                                                            recoveredValue2848 = (int)(recoveredValue2839);
                                             recoveredValue2849 = (int)(recoveredValue2578);
                                                            break joinrecoveredValue2817;
                                                         }
                                                      } else {
                                                         com.spire.presentation.packages.sprwica recoveredValue2841 = com.spire.presentation.packages.sprwica.spr_u201D_;
                                                         boolean recoveredValue2842 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2562)).add((java.lang.Object)(recoveredValue2841));
                                                         recoveredValue2848 = (int)(recoveredValue2577);
                                             recoveredValue2849 = (int)(recoveredValue2578);
                                                         break joinrecoveredValue2817;
                                                      }
                                                   } else {
                                                      int recoveredValue2844 = recoveredValue2578 + (1);
                                                      com.spire.presentation.packages.sprwica recoveredValue2845 = com.spire.presentation.packages.sprwica.spr_u2019_;
                                                      boolean recoveredValue2846 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2562)).add((java.lang.Object)(recoveredValue2845));
                                                      recoveredValue2848 = (int)(recoveredValue2577);
                                             recoveredValue2849 = (int)(recoveredValue2844);
                                                      break joinrecoveredValue2817;
                                                   }
                                                   }
                                                   int recoveredValue2850 = recoveredValue2579 + (1);
                                                   int recoveredValue2851 = (int)(recoveredValue2848);
                                                   int recoveredValue2852 = (int)(recoveredValue2849);
                                                   int recoveredValue2853 = (int)(recoveredValue2850);
                                                   int recoveredValue2854 = (int)(recoveredValue2850);
                                                   recoveredValue2577 = recoveredValue2851;
                                                   recoveredValue2578 = recoveredValue2852;
                                                   recoveredValue2579 = recoveredValue2853;
                                                   recoveredValue2580 = recoveredValue2854;
                                                   continue looprecoveredValue2581;
                                                }
                                             }
                                          } else {
                                             java.lang.Object recoveredValue2855 = ((java.util.Iterator)(recoveredValue2568)).next();
                                             com.spire.presentation.packages.sprsqr recoveredValue2856 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue2855));
                                             com.spire.presentation.packages.sprsqr recoveredValue2857 = recoveredValue2856;
                                             long recoveredValue2858 = 0L;
                                             long recoveredValue2859 = 0L;
                                             java.lang.String recoveredValue2860 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2857)).spr_u2514__u2022_();
                                             java.lang.String recoveredValue2861 = "Close";
                                             if (((java.lang.Object)(recoveredValue2860)) == ((java.lang.Object)(recoveredValue2861))) {
                                                continue looprecoveredValue2569;
                                             } else {
                                                java.lang.String recoveredValue2862 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2857)).spr_u2514__u2022_();
                                                java.lang.String recoveredValue2863 = "Close1";
                                                if (((java.lang.Object)(recoveredValue2862)) != ((java.lang.Object)(recoveredValue2863))) {
                                                   com.spire.presentation.packages.sprsuja recoveredValue2864 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2857)).spr_u25A8__u21A0_();
                                                   float recoveredValue2865 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2864)).spr_u2546__uFEFF__u2014_();
                                                   float recoveredValue2866 = (recoveredValue2865 * 12700.0F);
                                                   float recoveredValue2867 = (recoveredValue2866 - recoveredValue2557);
                                                   long recoveredValue2868 = (long)(recoveredValue2867);
                                                   long recoveredValue2869 = recoveredValue2868;
                                                   com.spire.presentation.packages.sprsuja recoveredValue2870 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2857)).spr_u25A8__u21A0_();
                                                   float recoveredValue2871 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2870)).spr_u3181_();
                                                   float recoveredValue2872 = (recoveredValue2871 * 12700.0F);
                                                   float recoveredValue2873 = (recoveredValue2872 - recoveredValue2559);
                                                   long recoveredValue2874 = (long)(recoveredValue2873);
                                                   long recoveredValue2875 = recoveredValue2874;
                                                   recoveredValue2566[recoveredValue2570] = recoveredValue2869;
                                                   int recoveredValue2876 = (recoveredValue2570 + 1);
                                                   recoveredValue2566[recoveredValue2876] = recoveredValue2875;
                                                   int recoveredValue2877 = (recoveredValue2570 + 2);
                                                   int recoveredValue2878 = recoveredValue2877;
                                                   int recoveredValue2879 = (int)(recoveredValue2878);
                                                   java.util.Iterator recoveredValue2880 = (java.util.Iterator)(recoveredValue2568);
                                                   recoveredValue2570 = recoveredValue2879;
                                                   recoveredValue2571 = recoveredValue2880;
                                                   continue looprecoveredValue2572;
                                                } else {
                                                   int recoveredValue2881 = (int)(recoveredValue2570);
                                                   java.util.Iterator recoveredValue2882 = (java.util.Iterator)(recoveredValue2568);
                                                   recoveredValue2570 = recoveredValue2881;
                                                   recoveredValue2571 = recoveredValue2882;
                                                   continue looprecoveredValue2572;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    java.lang.Object recoveredValue2883 = ((java.util.Iterator)(recoveredValue2551)).next();
                                    com.spire.presentation.packages.sprsqr recoveredValue2884 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue2883));
                                    com.spire.presentation.packages.sprsqr recoveredValue2885 = recoveredValue2884;
                                    com.spire.presentation.packages.sprsuja recoveredValue2886 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2884)).spr_u25A8__u21A0_();
                                    float recoveredValue2887 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2886)).spr_u3181_();
                                    int recoveredValue2888 = (recoveredValue2887 < recoveredValue2552 ? -1 : recoveredValue2887 == recoveredValue2552 ? 0 : 1);
                                    float recoveredValue2895;
                                    joinrecoveredValue2889: {
                              if (recoveredValue2888 >= 0) {
                                       recoveredValue2895 = (float)(recoveredValue2552);
                                       break joinrecoveredValue2889;
                                    } else {
                                       com.spire.presentation.packages.sprsuja recoveredValue2891 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2885)).spr_u25A8__u21A0_();
                                       float recoveredValue2892 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2891)).spr_u3181_();
                                       float recoveredValue2893 = recoveredValue2892;
                                       recoveredValue2895 = (float)(recoveredValue2893);
                                       break joinrecoveredValue2889;
                                    }
                                    }
                                    com.spire.presentation.packages.sprsuja recoveredValue2896 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2885)).spr_u25A8__u21A0_();
                                    float recoveredValue2897 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2896)).spr_u3181_();
                                    int recoveredValue2898 = (recoveredValue2897 > recoveredValue2553 ? 1 : recoveredValue2897 == recoveredValue2553 ? 0 : -1);
                                    if (recoveredValue2898 <= 0) {
                                       float recoveredValue2899 = (float)(recoveredValue2895);
                                       float recoveredValue2900 = (float)(recoveredValue2553);
                                       recoveredValue2552 = recoveredValue2899;
                                       recoveredValue2553 = recoveredValue2900;
                                       continue looprecoveredValue2554;
                                    } else {
                                       com.spire.presentation.packages.sprsuja recoveredValue2901 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2885)).spr_u25A8__u21A0_();
                                       float recoveredValue2902 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2901)).spr_u3181_();
                                       float recoveredValue2903 = recoveredValue2902;
                                       float recoveredValue2904 = (float)(recoveredValue2895);
                                       float recoveredValue2905 = (float)(recoveredValue2903);
                                       recoveredValue2552 = recoveredValue2904;
                                       recoveredValue2553 = recoveredValue2905;
                                       continue looprecoveredValue2554;
                                    }
                                 }
                              }
                           } else {
                              java.lang.Object recoveredValue2906 = ((java.util.Iterator)(recoveredValue2545)).next();
                              com.spire.presentation.packages.sprsqr recoveredValue2907 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue2906));
                              com.spire.presentation.packages.sprsqr recoveredValue2908 = recoveredValue2907;
                              com.spire.presentation.packages.sprsuja recoveredValue2909 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2907)).spr_u25A8__u21A0_();
                              float recoveredValue2910 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2909)).spr_u2546__uFEFF__u2014_();
                              int recoveredValue2911 = (recoveredValue2910 < recoveredValue2546 ? -1 : recoveredValue2910 == recoveredValue2546 ? 0 : 1);
                              float recoveredValue2918;
                              joinrecoveredValue2912: {
                        if (recoveredValue2911 >= 0) {
                                 recoveredValue2918 = (float)(recoveredValue2546);
                                 break joinrecoveredValue2912;
                              } else {
                                 com.spire.presentation.packages.sprsuja recoveredValue2914 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2908)).spr_u25A8__u21A0_();
                                 float recoveredValue2915 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2914)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue2916 = recoveredValue2915;
                                 recoveredValue2918 = (float)(recoveredValue2916);
                                 break joinrecoveredValue2912;
                              }
                              }
                              com.spire.presentation.packages.sprsuja recoveredValue2919 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2908)).spr_u25A8__u21A0_();
                              float recoveredValue2920 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2919)).spr_u2546__uFEFF__u2014_();
                              int recoveredValue2921 = (recoveredValue2920 > recoveredValue2547 ? 1 : recoveredValue2920 == recoveredValue2547 ? 0 : -1);
                              if (recoveredValue2921 <= 0) {
                                 float recoveredValue2922 = (float)(recoveredValue2918);
                                 float recoveredValue2923 = (float)(recoveredValue2547);
                                 recoveredValue2546 = recoveredValue2922;
                                 recoveredValue2547 = recoveredValue2923;
                                 continue looprecoveredValue2548;
                              } else {
                                 com.spire.presentation.packages.sprsuja recoveredValue2924 = ((com.spire.presentation.packages.sprsqr)(recoveredValue2908)).spr_u25A8__u21A0_();
                                 float recoveredValue2925 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2924)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue2926 = recoveredValue2925;
                                 float recoveredValue2927 = (float)(recoveredValue2918);
                                 float recoveredValue2928 = (float)(recoveredValue2926);
                                 recoveredValue2546 = recoveredValue2927;
                                 recoveredValue2547 = recoveredValue2928;
                                 continue looprecoveredValue2548;
                              }
                           }
                        }
                     } else {
                        float recoveredValue2929 = 3.4028234663852886e+38F;
                        float recoveredValue2930 = 3.4028234663852886e+38F;
                        float recoveredValue2931 = 1.401298464324817e-45F;
                        float recoveredValue2932 = 1.401298464324817e-45F;
                        com.spire.presentation.packages.sprvrx recoveredValue2933 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_();
                        java.util.Iterator recoveredValue2934 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2933)).iterator();
                        java.util.Iterator recoveredValue2935 = recoveredValue2934;
                        float recoveredValue2936 = (float)(recoveredValue2929);
                        float recoveredValue2937 = (float)(recoveredValue2930);
                        float recoveredValue2938 = (float)(recoveredValue2931);
                        float recoveredValue2939 = (float)(recoveredValue2932);
                        looprecoveredValue2940: while (true) {
                           boolean recoveredValue2941 = ((java.util.Iterator)(recoveredValue2935)).hasNext();
                           if ((recoveredValue2941 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprgeja recoveredValue2951 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)((new com.spire.presentation.packages.sprsuja((float)(recoveredValue2936), (float)(recoveredValue2937)))), (com.spire.presentation.packages.sprphja)((new com.spire.presentation.packages.sprphja((float)((java.lang.Math.abs((float)(((recoveredValue2938 - recoveredValue2936)))))), (float)((java.lang.Math.abs((float)(((recoveredValue2939 - recoveredValue2937))))))))));
                              com.spire.presentation.packages.sprgeja recoveredValue2952 = recoveredValue2951;
                              java.lang.Object recoveredValue2953 = null;
                              java.lang.Object recoveredValue2954 = (java.lang.Object)((java.lang.Object)(recoveredValue2953));
                              com.spire.presentation.IAutoShape recoveredValue2964;
                              tryExitrecoveredValue2955: {
                        try {
                                 com.spire.presentation.ShapeCollection recoveredValue2956 = ((com.spire.presentation.ISlide)(arg1)).getShapes();
                                 com.spire.presentation.ShapeType recoveredValue2957 = com.spire.presentation.ShapeType.RECTANGLE;
                                 com.spire.presentation.IAutoShape recoveredValue2958 = ((com.spire.presentation.ShapeCollection)(recoveredValue2956)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue2957), (com.spire.presentation.packages.sprgeja)(recoveredValue2952));
                                 com.spire.presentation.IAutoShape recoveredValue2959 = recoveredValue2958;
                                 recoveredValue2954 = (java.lang.Object)(recoveredValue2959);
                                 recoveredValue2964 = (com.spire.presentation.IAutoShape)(recoveredValue2959);
                                 break tryExitrecoveredValue2955;
                              } catch (java.lang.Exception recoveredValue2961) {
                                 java.lang.Object recoveredValue2962 = recoveredValue2954;
                                 recoveredValue2964 = (com.spire.presentation.IAutoShape)((com.spire.presentation.IAutoShape)(recoveredValue2962));
                                 break tryExitrecoveredValue2955;
                              }
                              }
                              float recoveredValue2965 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
                              int recoveredValue2966 = (recoveredValue2965 > 0.0F ? 1 : recoveredValue2965 == 0.0F ? 0 : -1);
                              joinrecoveredValue2967: {
                        if (recoveredValue2966 != 0) {
                                 com.spire.presentation.TextLineFormat recoveredValue2968 = ((com.spire.presentation.IShape)(recoveredValue2964)).getLine();
                                 float recoveredValue2969 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
                                 double recoveredValue2970 = (double)(recoveredValue2969);
                                 ((com.spire.presentation.TextLineFormat)(recoveredValue2968)).setWidth((double)(recoveredValue2970));
                                 com.spire.presentation.TextLineFormat recoveredValue2971 = ((com.spire.presentation.IShape)(recoveredValue2964)).getLine();
                                 com.spire.presentation.drawing.FillFormatType recoveredValue2972 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                 ((com.spire.presentation.TextLineFormat)(recoveredValue2971)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue2972));
                                 com.spire.presentation.TextLineFormat recoveredValue2973 = ((com.spire.presentation.IShape)(recoveredValue2964)).getLine();
                                 com.spire.presentation.drawing.ColorFormat recoveredValue2974 = ((com.spire.presentation.TextLineFormat)(recoveredValue2973)).getSolidFillColor();
                                 com.spire.presentation.packages.sprwbp recoveredValue2975 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u251C__u250F_();
                                 int recoveredValue2976 = ((com.spire.presentation.packages.sprwbp)(recoveredValue2975)).spr_u2447__u2528_();
                                 com.spire.presentation.packages.sprmqja recoveredValue2977 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue2976));
                                 ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2974)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue2977));
                                 com.spire.presentation.TextLineFormat recoveredValue2978 = ((com.spire.presentation.IShape)(recoveredValue2964)).getLine();
                                 com.spire.presentation.LineJoinType recoveredValue2979 = com.spire.presentation.LineJoinType.MITER;
                                 ((com.spire.presentation.TextLineFormat)(recoveredValue2978)).setJoinStyle((com.spire.presentation.LineJoinType)(recoveredValue2979));
                                 float[] recoveredValue2980 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
                                 int recoveredValue2981 = recoveredValue2980.length;
                                 joinrecoveredValue2982: {
                           if (recoveredValue2981 <= 0) {
                                    
                                    break joinrecoveredValue2982;
                                 } else {
                                    com.spire.presentation.TextLineFormat recoveredValue2984 = ((com.spire.presentation.IShape)(recoveredValue2964)).getLine();
                                    com.spire.presentation.LineDashStyleType recoveredValue2985 = com.spire.presentation.LineDashStyleType.DASH;
                                    ((com.spire.presentation.TextLineFormat)(recoveredValue2984)).setDashStyle((com.spire.presentation.LineDashStyleType)(recoveredValue2985));
                                    com.spire.presentation.TextLineFormat recoveredValue2986 = ((com.spire.presentation.IShape)(recoveredValue2964)).getLine();
                                    float[] recoveredValue2987 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
                                    ((com.spire.presentation.TextLineFormat)(recoveredValue2986)).spr_u232D__u2520_((float[])(recoveredValue2987));
                                    
                                    break joinrecoveredValue2982;
                                 }
                                 }
                                 
                                 break joinrecoveredValue2967;
                              } else {
                                 com.spire.presentation.TextLineFormat recoveredValue2990 = ((com.spire.presentation.IShape)(recoveredValue2964)).getLine();
                                 ((com.spire.presentation.TextLineFormat)(recoveredValue2990)).setWidth((double)(0.0D));
                                 com.spire.presentation.TextLineFormat recoveredValue2991 = ((com.spire.presentation.IShape)(recoveredValue2964)).getLine();
                                 com.spire.presentation.drawing.FillFormatType recoveredValue2992 = com.spire.presentation.drawing.FillFormatType.NONE;
                                 ((com.spire.presentation.TextLineFormat)(recoveredValue2991)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue2992));
                                 
                                 break joinrecoveredValue2967;
                              }
                              }
                              com.spire.presentation.packages.sprpip recoveredValue2994 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                              joinrecoveredValue2995: {
                        if (recoveredValue2994 == null) {
                                 com.spire.presentation.drawing.FillFormat recoveredValue2996 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                 com.spire.presentation.drawing.FillFormatType recoveredValue2997 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                 ((com.spire.presentation.drawing.FillFormat)(recoveredValue2996)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue2997));
                                 com.spire.presentation.drawing.FillFormat recoveredValue2998 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                 com.spire.presentation.drawing.ColorFormat recoveredValue2999 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue2998)).getSolidColor();
                                 com.spire.presentation.packages.sprmqja recoveredValue3000 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u253B__u2026_();
                                 ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2999)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue3000));
                                 
                                 break joinrecoveredValue2995;
                              } else {
                                 com.spire.presentation.packages.sprpip recoveredValue3002 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                 byte[] recoveredValue3003 = ((com.spire.presentation.packages.sprpip)(recoveredValue3002)).spr_u2013__u2508_();
                                 com.spire.presentation.packages.sprqgp recoveredValue3004 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2517__u252E_();
                                 com.spire.presentation.packages.sprpip recoveredValue3005 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                 com.spire.presentation.packages.sprqgp recoveredValue3006 = ((com.spire.presentation.packages.sprpip)(recoveredValue3005)).spr_u203B__u2122_();
                                 byte[] recoveredValue3007 = this.spr_u25A5__u2542_((byte[])(recoveredValue3003), (com.spire.presentation.packages.sprqgp)(recoveredValue3004), (com.spire.presentation.packages.sprqgp)(recoveredValue3006));
                                 byte[] recoveredValue3008 = recoveredValue3007;
                                 com.spire.presentation.packages.sprpdja recoveredValue3010 = new com.spire.presentation.packages.sprpdja((byte[])(recoveredValue3008));
                                 com.spire.presentation.packages.sprpdja recoveredValue3011 = recoveredValue3010;
                                 com.spire.presentation.Presentation recoveredValue3012 = ((com.spire.presentation.ISlide)(arg1)).getPresentation();
                                 com.spire.presentation.collections.ImageCollection recoveredValue3013 = ((com.spire.presentation.Presentation)(recoveredValue3012)).getImages();
                                 com.spire.presentation.drawing.IImageData recoveredValue3014 = ((com.spire.presentation.collections.ImageCollection)(recoveredValue3013)).spr_u2580__u3004_((com.spire.presentation.packages.spreen)(recoveredValue3011));
                                 com.spire.presentation.drawing.IImageData recoveredValue3015 = recoveredValue3014;
                                 com.spire.presentation.drawing.FillFormat recoveredValue3016 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                 com.spire.presentation.drawing.FillFormatType recoveredValue3017 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                                 ((com.spire.presentation.drawing.FillFormat)(recoveredValue3016)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue3017));
                                 com.spire.presentation.drawing.FillFormat recoveredValue3018 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                 com.spire.presentation.drawing.PictureFillFormat recoveredValue3019 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3018)).getPictureFill();
                                 com.spire.presentation.PictureShape recoveredValue3020 = ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue3019)).getPicture();
                                 ((com.spire.presentation.PictureShape)(recoveredValue3020)).setEmbedImage((com.spire.presentation.drawing.IImageData)(recoveredValue3015));
                                 com.spire.presentation.packages.sprpip recoveredValue3021 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                 com.spire.presentation.packages.sprqgp recoveredValue3022 = ((com.spire.presentation.packages.sprpip)(recoveredValue3021)).spr_u203B__u2122_();
                                 float recoveredValue3023 = ((com.spire.presentation.packages.sprqgp)(recoveredValue3022)).spr_u254B__u2527_();
                                 float recoveredValue3024 = java.lang.Math.abs((float)(recoveredValue3023));
                                 int recoveredValue3025 = (recoveredValue3024 < 1.0F ? -1 : recoveredValue3024 == 1.0F ? 0 : 1);
                                 if (recoveredValue3025 > 0) {
                                    com.spire.presentation.drawing.FillFormat recoveredValue3026 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                    com.spire.presentation.drawing.PictureFillFormat recoveredValue3027 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3026)).getPictureFill();
                                    com.spire.presentation.drawing.PictureFillType recoveredValue3028 = com.spire.presentation.drawing.PictureFillType.TILE;
                                    ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue3027)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue3028));
                                    com.spire.presentation.drawing.FillFormat recoveredValue3029 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                    com.spire.presentation.drawing.PictureFillFormat recoveredValue3030 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3029)).getPictureFill();
                                    com.spire.presentation.packages.sprpip recoveredValue3031 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                    com.spire.presentation.packages.sprqgp recoveredValue3032 = ((com.spire.presentation.packages.sprpip)(recoveredValue3031)).spr_u203B__u2122_();
                                    float recoveredValue3033 = ((com.spire.presentation.packages.sprqgp)(recoveredValue3032)).spr_u254B__u2527_();
                                    float recoveredValue3034 = java.lang.Math.abs((float)(recoveredValue3033));
                                    float recoveredValue3035 = (recoveredValue3034 * 1.3333300352096558F);
                                    ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue3030)).setScaleX((float)(recoveredValue3035));
                                    com.spire.presentation.drawing.FillFormat recoveredValue3036 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                    com.spire.presentation.drawing.PictureFillFormat recoveredValue3037 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3036)).getPictureFill();
                                    com.spire.presentation.packages.sprpip recoveredValue3038 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                    com.spire.presentation.packages.sprqgp recoveredValue3039 = ((com.spire.presentation.packages.sprpip)(recoveredValue3038)).spr_u203B__u2122_();
                                    float recoveredValue3040 = ((com.spire.presentation.packages.sprqgp)(recoveredValue3039)).spr_u2539__u2527_();
                                    float recoveredValue3041 = java.lang.Math.abs((float)(recoveredValue3040));
                                    float recoveredValue3042 = (recoveredValue3041 * 1.3333300352096558F);
                                    ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue3037)).setScaleY((float)(recoveredValue3042));
                                    com.spire.presentation.drawing.FillFormat recoveredValue3043 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                    com.spire.presentation.drawing.PictureFillFormat recoveredValue3044 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3043)).getPictureFill();
                                    com.spire.presentation.packages.sprpip recoveredValue3045 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                    com.spire.presentation.packages.sprqgp recoveredValue3046 = ((com.spire.presentation.packages.sprpip)(recoveredValue3045)).spr_u203B__u2122_();
                                    float recoveredValue3047 = ((com.spire.presentation.packages.sprqgp)(recoveredValue3046)).spr_u251F__u2520_();
                                    float recoveredValue3048 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2952)).spr_u2546__uFEFF__u2014_();
                                    float recoveredValue3049 = (recoveredValue3047 - recoveredValue3048);
                                    double recoveredValue3050 = (double)(recoveredValue3049);
                                    ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue3044)).setHorizontalOffset((double)(recoveredValue3050));
                                    com.spire.presentation.drawing.FillFormat recoveredValue3051 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                    com.spire.presentation.drawing.PictureFillFormat recoveredValue3052 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3051)).getPictureFill();
                                    com.spire.presentation.packages.sprpip recoveredValue3053 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                    com.spire.presentation.packages.sprqgp recoveredValue3054 = ((com.spire.presentation.packages.sprpip)(recoveredValue3053)).spr_u203B__u2122_();
                                    float recoveredValue3055 = ((com.spire.presentation.packages.sprqgp)(recoveredValue3054)).spr_u2505__u2527_();
                                    float recoveredValue3056 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2952)).spr_u3181_();
                                    float recoveredValue3057 = (recoveredValue3055 - recoveredValue3056);
                                    double recoveredValue3058 = (double)(recoveredValue3057);
                                    ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue3052)).setVerticalOffset((double)(recoveredValue3058));
                                    
                                    break joinrecoveredValue2995;
                                 } else {
                                    com.spire.presentation.packages.sprpip recoveredValue3060 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                    com.spire.presentation.packages.sprqgp recoveredValue3061 = ((com.spire.presentation.packages.sprpip)(recoveredValue3060)).spr_u203B__u2122_();
                                    float recoveredValue3062 = ((com.spire.presentation.packages.sprqgp)(recoveredValue3061)).spr_u2539__u2527_();
                                    float recoveredValue3063 = java.lang.Math.abs((float)(recoveredValue3062));
                                    int recoveredValue3064 = (recoveredValue3063 < 1.0F ? -1 : recoveredValue3063 == 1.0F ? 0 : 1);
                                    if (recoveredValue3064 > 0) {
                                       com.spire.presentation.drawing.FillFormat recoveredValue3065 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                       com.spire.presentation.drawing.PictureFillFormat recoveredValue3066 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3065)).getPictureFill();
                                       com.spire.presentation.drawing.PictureFillType recoveredValue3067 = com.spire.presentation.drawing.PictureFillType.TILE;
                                       ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue3066)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue3067));
                                       com.spire.presentation.drawing.FillFormat recoveredValue3068 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                       com.spire.presentation.drawing.PictureFillFormat recoveredValue3069 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3068)).getPictureFill();
                                       com.spire.presentation.packages.sprpip recoveredValue3070 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                       com.spire.presentation.packages.sprqgp recoveredValue3071 = ((com.spire.presentation.packages.sprpip)(recoveredValue3070)).spr_u203B__u2122_();
                                       float recoveredValue3072 = ((com.spire.presentation.packages.sprqgp)(recoveredValue3071)).spr_u254B__u2527_();
                                       float recoveredValue3073 = java.lang.Math.abs((float)(recoveredValue3072));
                                       float recoveredValue3074 = (recoveredValue3073 * 1.3333300352096558F);
                                       ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue3069)).setScaleX((float)(recoveredValue3074));
                                       com.spire.presentation.drawing.FillFormat recoveredValue3075 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                       com.spire.presentation.drawing.PictureFillFormat recoveredValue3076 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3075)).getPictureFill();
                                       com.spire.presentation.packages.sprpip recoveredValue3077 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                       com.spire.presentation.packages.sprqgp recoveredValue3078 = ((com.spire.presentation.packages.sprpip)(recoveredValue3077)).spr_u203B__u2122_();
                                       float recoveredValue3079 = ((com.spire.presentation.packages.sprqgp)(recoveredValue3078)).spr_u2539__u2527_();
                                       float recoveredValue3080 = java.lang.Math.abs((float)(recoveredValue3079));
                                       float recoveredValue3081 = (recoveredValue3080 * 1.3333300352096558F);
                                       ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue3076)).setScaleY((float)(recoveredValue3081));
                                       com.spire.presentation.drawing.FillFormat recoveredValue3082 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                       com.spire.presentation.drawing.PictureFillFormat recoveredValue3083 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3082)).getPictureFill();
                                       com.spire.presentation.packages.sprpip recoveredValue3084 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                       com.spire.presentation.packages.sprqgp recoveredValue3085 = ((com.spire.presentation.packages.sprpip)(recoveredValue3084)).spr_u203B__u2122_();
                                       float recoveredValue3086 = ((com.spire.presentation.packages.sprqgp)(recoveredValue3085)).spr_u251F__u2520_();
                                       float recoveredValue3087 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2952)).spr_u2546__uFEFF__u2014_();
                                       float recoveredValue3088 = (recoveredValue3086 - recoveredValue3087);
                                       double recoveredValue3089 = (double)(recoveredValue3088);
                                       ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue3083)).setHorizontalOffset((double)(recoveredValue3089));
                                       com.spire.presentation.drawing.FillFormat recoveredValue3090 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                       com.spire.presentation.drawing.PictureFillFormat recoveredValue3091 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3090)).getPictureFill();
                                       com.spire.presentation.packages.sprpip recoveredValue3092 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2120__u2013_();
                                       com.spire.presentation.packages.sprqgp recoveredValue3093 = ((com.spire.presentation.packages.sprpip)(recoveredValue3092)).spr_u203B__u2122_();
                                       float recoveredValue3094 = ((com.spire.presentation.packages.sprqgp)(recoveredValue3093)).spr_u2505__u2527_();
                                       float recoveredValue3095 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2952)).spr_u3181_();
                                       float recoveredValue3096 = (recoveredValue3094 - recoveredValue3095);
                                       double recoveredValue3097 = (double)(recoveredValue3096);
                                       ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue3091)).setVerticalOffset((double)(recoveredValue3097));
                                       
                                       break joinrecoveredValue2995;
                                    } else {
                                       com.spire.presentation.drawing.FillFormat recoveredValue3099 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                       com.spire.presentation.drawing.PictureFillFormat recoveredValue3100 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3099)).getPictureFill();
                                       com.spire.presentation.drawing.PictureFillType recoveredValue3101 = com.spire.presentation.drawing.PictureFillType.STRETCH;
                                       ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue3100)).setFillType((com.spire.presentation.drawing.PictureFillType)(recoveredValue3101));
                                       
                                       break joinrecoveredValue2995;
                                    }
                                 }
                              }
                              }
                              boolean recoveredValue3103 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2542__u2540_();
                              if ((recoveredValue3103 ? 1 : 0) == 0) {
                                 return;
                              } else {
                                 com.spire.presentation.drawing.FillFormat recoveredValue3104 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                 com.spire.presentation.drawing.FillFormatType recoveredValue3105 = com.spire.presentation.drawing.FillFormatType.GRADIENT;
                                 ((com.spire.presentation.drawing.FillFormat)(recoveredValue3104)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue3105));
                                 com.spire.presentation.drawing.FillFormat recoveredValue3106 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                 com.spire.presentation.drawing.GradientFillFormat recoveredValue3107 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3106)).getGradient();
                                 com.spire.presentation.drawing.GradientShapeType recoveredValue3108 = com.spire.presentation.drawing.GradientShapeType.LINEAR;
                                 ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue3107)).setGradientShape((com.spire.presentation.drawing.GradientShapeType)(recoveredValue3108));
                                 com.spire.presentation.drawing.FillFormat recoveredValue3109 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                 com.spire.presentation.drawing.GradientFillFormat recoveredValue3110 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3109)).getGradient();
                                 com.spire.presentation.LinearGradientFill recoveredValue3111 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue3110)).getLinearGradientFill();
                                 float recoveredValue3112 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u250C__u00B6_();
                                 ((com.spire.presentation.LinearGradientFill)(recoveredValue3111)).setAngle((float)(recoveredValue3112));
                                 com.spire.presentation.packages.sprfmp[] recoveredValue3113 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2020__u250D_();
                                 com.spire.presentation.packages.sprfmp[] recoveredValue3114 = recoveredValue3113;
                                 int recoveredValue3115 = recoveredValue3113.length;
                                 int recoveredValue3116 = recoveredValue3115;
                                 int recoveredValue3117 = 0;
                                 int recoveredValue3118 = (int)(recoveredValue3117);
                                 int recoveredValue3119 = (int)(0);
                                 looprecoveredValue3120: while (true) {
                                    if (recoveredValue3119 >= recoveredValue3116) {
                                       return;
                                    } else {
                                       com.spire.presentation.packages.sprfmp recoveredValue3121 = recoveredValue3114[recoveredValue3118];
                                       com.spire.presentation.packages.sprfmp recoveredValue3122 = recoveredValue3121;
                                       com.spire.presentation.drawing.FillFormat recoveredValue3123 = ((com.spire.presentation.IShape)(recoveredValue2964)).getFill();
                                       com.spire.presentation.drawing.GradientFillFormat recoveredValue3124 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3123)).getGradient();
                                       com.spire.presentation.collections.GradientStopCollection recoveredValue3125 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue3124)).getGradientStops();
                                       float recoveredValue3126 = ((com.spire.presentation.packages.sprfmp)(recoveredValue3122)).spr_u25A6_();
                                       com.spire.presentation.packages.sprwbp recoveredValue3127 = ((com.spire.presentation.packages.sprfmp)(recoveredValue3122)).spr_u224C__u00B6_();
                                       int recoveredValue3128 = ((com.spire.presentation.packages.sprwbp)(recoveredValue3127)).spr_u2026__u00A9_();
                                       com.spire.presentation.packages.sprwbp recoveredValue3129 = ((com.spire.presentation.packages.sprfmp)(recoveredValue3122)).spr_u224C__u00B6_();
                                       int recoveredValue3130 = ((com.spire.presentation.packages.sprwbp)(recoveredValue3129)).spr_u2557__uFE3C_();
                                       com.spire.presentation.packages.sprwbp recoveredValue3131 = ((com.spire.presentation.packages.sprfmp)(recoveredValue3122)).spr_u224C__u00B6_();
                                       int recoveredValue3132 = ((com.spire.presentation.packages.sprwbp)(recoveredValue3131)).spr_u2584__u2020_();
                                       com.spire.presentation.packages.sprwbp recoveredValue3133 = ((com.spire.presentation.packages.sprfmp)(recoveredValue3122)).spr_u224C__u00B6_();
                                       int recoveredValue3134 = recoveredValue3118 + (1);
                                       int recoveredValue3135 = ((com.spire.presentation.packages.sprwbp)(recoveredValue3133)).spr_u2512__u00AC_();
                                       com.spire.presentation.packages.sprmqja recoveredValue3136 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue3128), (int)(recoveredValue3130), (int)(recoveredValue3132), (int)(recoveredValue3135));
                                       boolean recoveredValue3137 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue3125)).spr_u2501__u3027_((float)(recoveredValue3126), (com.spire.presentation.packages.sprmqja)(recoveredValue3136));
                                       int recoveredValue3138 = (int)(recoveredValue3134);
                                       int recoveredValue3139 = (int)(recoveredValue3134);
                                       recoveredValue3118 = recoveredValue3138;
                                       recoveredValue3119 = recoveredValue3139;
                                       continue looprecoveredValue3120;
                                    }
                                 }
                              }
                           } else {
                              java.lang.Object recoveredValue3140 = ((java.util.Iterator)(recoveredValue2935)).next();
                              com.spire.presentation.packages.sprsqr recoveredValue3141 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue3140));
                              com.spire.presentation.packages.sprsqr recoveredValue3142 = recoveredValue3141;
                              com.spire.presentation.packages.sprsuja recoveredValue3143 = ((com.spire.presentation.packages.sprsqr)(recoveredValue3141)).spr_u25A8__u21A0_();
                              float recoveredValue3144 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3143)).spr_u2546__uFEFF__u2014_();
                              int recoveredValue3145 = (recoveredValue3144 < recoveredValue2936 ? -1 : recoveredValue3144 == recoveredValue2936 ? 0 : 1);
                              float recoveredValue3152;
                              joinrecoveredValue3146: {
                        if (recoveredValue3145 >= 0) {
                                 recoveredValue3152 = (float)(recoveredValue2936);
                                 break joinrecoveredValue3146;
                              } else {
                                 com.spire.presentation.packages.sprsuja recoveredValue3148 = ((com.spire.presentation.packages.sprsqr)(recoveredValue3142)).spr_u25A8__u21A0_();
                                 float recoveredValue3149 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3148)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue3150 = recoveredValue3149;
                                 recoveredValue3152 = (float)(recoveredValue3150);
                                 break joinrecoveredValue3146;
                              }
                              }
                              com.spire.presentation.packages.sprsuja recoveredValue3153 = ((com.spire.presentation.packages.sprsqr)(recoveredValue3142)).spr_u25A8__u21A0_();
                              float recoveredValue3154 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3153)).spr_u2546__uFEFF__u2014_();
                              int recoveredValue3155 = (recoveredValue3154 > recoveredValue2938 ? 1 : recoveredValue3154 == recoveredValue2938 ? 0 : -1);
                              float recoveredValue3162;
                              joinrecoveredValue3156: {
                        if (recoveredValue3155 <= 0) {
                                 recoveredValue3162 = (float)(recoveredValue2938);
                                 break joinrecoveredValue3156;
                              } else {
                                 com.spire.presentation.packages.sprsuja recoveredValue3158 = ((com.spire.presentation.packages.sprsqr)(recoveredValue3142)).spr_u25A8__u21A0_();
                                 float recoveredValue3159 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3158)).spr_u2546__uFEFF__u2014_();
                                 float recoveredValue3160 = recoveredValue3159;
                                 recoveredValue3162 = (float)(recoveredValue3160);
                                 break joinrecoveredValue3156;
                              }
                              }
                              com.spire.presentation.packages.sprsuja recoveredValue3163 = ((com.spire.presentation.packages.sprsqr)(recoveredValue3142)).spr_u25A8__u21A0_();
                              float recoveredValue3164 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3163)).spr_u3181_();
                              int recoveredValue3165 = (recoveredValue3164 < recoveredValue2937 ? -1 : recoveredValue3164 == recoveredValue2937 ? 0 : 1);
                              float recoveredValue3172;
                              joinrecoveredValue3166: {
                        if (recoveredValue3165 >= 0) {
                                 recoveredValue3172 = (float)(recoveredValue2937);
                                 break joinrecoveredValue3166;
                              } else {
                                 com.spire.presentation.packages.sprsuja recoveredValue3168 = ((com.spire.presentation.packages.sprsqr)(recoveredValue3142)).spr_u25A8__u21A0_();
                                 float recoveredValue3169 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3168)).spr_u3181_();
                                 float recoveredValue3170 = recoveredValue3169;
                                 recoveredValue3172 = (float)(recoveredValue3170);
                                 break joinrecoveredValue3166;
                              }
                              }
                              com.spire.presentation.packages.sprsuja recoveredValue3173 = ((com.spire.presentation.packages.sprsqr)(recoveredValue3142)).spr_u25A8__u21A0_();
                              float recoveredValue3174 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3173)).spr_u3181_();
                              int recoveredValue3175 = (recoveredValue3174 > recoveredValue2939 ? 1 : recoveredValue3174 == recoveredValue2939 ? 0 : -1);
                              if (recoveredValue3175 <= 0) {
                                 float recoveredValue3176 = (float)(recoveredValue3152);
                                 float recoveredValue3177 = (float)(recoveredValue3172);
                                 float recoveredValue3178 = (float)(recoveredValue3162);
                                 float recoveredValue3179 = (float)(recoveredValue2939);
                                 recoveredValue2936 = recoveredValue3176;
                                 recoveredValue2937 = recoveredValue3177;
                                 recoveredValue2938 = recoveredValue3178;
                                 recoveredValue2939 = recoveredValue3179;
                                 continue looprecoveredValue2940;
                              } else {
                                 com.spire.presentation.packages.sprsuja recoveredValue3180 = ((com.spire.presentation.packages.sprsqr)(recoveredValue3142)).spr_u25A8__u21A0_();
                                 float recoveredValue3181 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3180)).spr_u3181_();
                                 float recoveredValue3182 = recoveredValue3181;
                                 float recoveredValue3183 = (float)(recoveredValue3152);
                                 float recoveredValue3184 = (float)(recoveredValue3172);
                                 float recoveredValue3185 = (float)(recoveredValue3162);
                                 float recoveredValue3186 = (float)(recoveredValue3182);
                                 recoveredValue2936 = recoveredValue3183;
                                 recoveredValue2937 = recoveredValue3184;
                                 recoveredValue2938 = recoveredValue3185;
                                 recoveredValue2939 = recoveredValue3186;
                                 continue looprecoveredValue2940;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprgeja recoveredValue3226 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)((new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprsqr)(((com.spire.presentation.packages.sprsqr)((java.lang.Object)((((com.spire.presentation.packages.sprvrx)((((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_()))).get((int)(0)))))))).spr_u25A8__u21A0_()))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprsqr)(((com.spire.presentation.packages.sprsqr)((java.lang.Object)((((com.spire.presentation.packages.sprvrx)((((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_()))).get((int)(1)))))))).spr_u25A8__u21A0_()))).spr_u3181_()))))), (com.spire.presentation.packages.sprphja)((new com.spire.presentation.packages.sprphja((float)((java.lang.Math.abs((float)((((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprsqr)(((com.spire.presentation.packages.sprsqr)((java.lang.Object)((((com.spire.presentation.packages.sprvrx)((((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_()))).get((int)(0)))))))).spr_u25A8__u21A0_()))).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprsqr)(((com.spire.presentation.packages.sprsqr)((java.lang.Object)((((com.spire.presentation.packages.sprvrx)((((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_()))).get((int)(2)))))))).spr_u25A8__u21A0_()))).spr_u2546__uFEFF__u2014_()))))))), (float)((java.lang.Math.abs((float)((((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprsqr)(((com.spire.presentation.packages.sprsqr)((java.lang.Object)((((com.spire.presentation.packages.sprvrx)((((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_()))).get((int)(0)))))))).spr_u25A8__u21A0_()))).spr_u3181_()) - (((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprsqr)(((com.spire.presentation.packages.sprsqr)((java.lang.Object)((((com.spire.presentation.packages.sprvrx)((((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_()))).get((int)(1)))))))).spr_u25A8__u21A0_()))).spr_u3181_())))))))))));
               com.spire.presentation.packages.sprgeja recoveredValue3227 = recoveredValue3226;
               java.lang.Object recoveredValue3228 = null;
               java.lang.Object recoveredValue3229 = (java.lang.Object)((java.lang.Object)(recoveredValue3228));
               com.spire.presentation.IAutoShape recoveredValue3239;
               tryExitrecoveredValue3230: {
         try {
                  com.spire.presentation.ShapeCollection recoveredValue3231 = ((com.spire.presentation.ISlide)(arg1)).getShapes();
                  com.spire.presentation.ShapeType recoveredValue3232 = com.spire.presentation.ShapeType.TRIANGLE;
                  com.spire.presentation.IAutoShape recoveredValue3233 = ((com.spire.presentation.ShapeCollection)(recoveredValue3231)).spr_u2103__u2153_((com.spire.presentation.ShapeType)(recoveredValue3232), (com.spire.presentation.packages.sprgeja)(recoveredValue3227));
                  com.spire.presentation.IAutoShape recoveredValue3234 = recoveredValue3233;
                  recoveredValue3229 = (java.lang.Object)(recoveredValue3234);
                  recoveredValue3239 = (com.spire.presentation.IAutoShape)(recoveredValue3234);
                  break tryExitrecoveredValue3230;
               } catch (java.lang.Exception recoveredValue3236) {
                  java.lang.Object recoveredValue3237 = recoveredValue3229;
                  recoveredValue3239 = (com.spire.presentation.IAutoShape)((com.spire.presentation.IAutoShape)(recoveredValue3237));
                  break tryExitrecoveredValue3230;
               }
               }
               float recoveredValue3240 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
               int recoveredValue3241 = (recoveredValue3240 > 0.0F ? 1 : recoveredValue3240 == 0.0F ? 0 : -1);
               joinrecoveredValue3242: {
         if (recoveredValue3241 != 0) {
                  com.spire.presentation.TextLineFormat recoveredValue3243 = ((com.spire.presentation.IShape)(recoveredValue3239)).getLine();
                  float recoveredValue3244 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
                  double recoveredValue3245 = (double)(recoveredValue3244);
                  ((com.spire.presentation.TextLineFormat)(recoveredValue3243)).setWidth((double)(recoveredValue3245));
                  com.spire.presentation.TextLineFormat recoveredValue3246 = ((com.spire.presentation.IShape)(recoveredValue3239)).getLine();
                  com.spire.presentation.drawing.FillFormatType recoveredValue3247 = com.spire.presentation.drawing.FillFormatType.SOLID;
                  ((com.spire.presentation.TextLineFormat)(recoveredValue3246)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue3247));
                  com.spire.presentation.TextLineFormat recoveredValue3248 = ((com.spire.presentation.IShape)(recoveredValue3239)).getLine();
                  com.spire.presentation.drawing.ColorFormat recoveredValue3249 = ((com.spire.presentation.TextLineFormat)(recoveredValue3248)).getSolidFillColor();
                  com.spire.presentation.packages.sprwbp recoveredValue3250 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u251C__u250F_();
                  int recoveredValue3251 = ((com.spire.presentation.packages.sprwbp)(recoveredValue3250)).spr_u2447__u2528_();
                  com.spire.presentation.packages.sprmqja recoveredValue3252 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue3251));
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue3249)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue3252));
                  
                  break joinrecoveredValue3242;
               } else {
                  com.spire.presentation.TextLineFormat recoveredValue3254 = ((com.spire.presentation.IShape)(recoveredValue3239)).getLine();
                  ((com.spire.presentation.TextLineFormat)(recoveredValue3254)).setWidth((double)(0.0D));
                  com.spire.presentation.TextLineFormat recoveredValue3255 = ((com.spire.presentation.IShape)(recoveredValue3239)).getLine();
                  com.spire.presentation.drawing.FillFormatType recoveredValue3256 = com.spire.presentation.drawing.FillFormatType.NONE;
                  ((com.spire.presentation.TextLineFormat)(recoveredValue3255)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue3256));
                  
                  break joinrecoveredValue3242;
               }
               }
               com.spire.presentation.drawing.FillFormat recoveredValue3258 = ((com.spire.presentation.IShape)(recoveredValue3239)).getFill();
               com.spire.presentation.drawing.FillFormatType recoveredValue3259 = com.spire.presentation.drawing.FillFormatType.SOLID;
               ((com.spire.presentation.drawing.FillFormat)(recoveredValue3258)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue3259));
               com.spire.presentation.drawing.FillFormat recoveredValue3260 = ((com.spire.presentation.IShape)(recoveredValue3239)).getFill();
               com.spire.presentation.drawing.ColorFormat recoveredValue3261 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3260)).getSolidColor();
               com.spire.presentation.packages.sprmqja recoveredValue3262 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u253B__u2026_();
               ((com.spire.presentation.drawing.ColorFormat)(recoveredValue3261)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue3262));
               boolean recoveredValue3263 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2542__u2540_();
               if ((recoveredValue3263 ? 1 : 0) == 0) {
                  return;
               } else {
                  com.spire.presentation.drawing.FillFormat recoveredValue3264 = ((com.spire.presentation.IShape)(recoveredValue3239)).getFill();
                  com.spire.presentation.drawing.FillFormatType recoveredValue3265 = com.spire.presentation.drawing.FillFormatType.GRADIENT;
                  ((com.spire.presentation.drawing.FillFormat)(recoveredValue3264)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue3265));
                  com.spire.presentation.drawing.FillFormat recoveredValue3266 = ((com.spire.presentation.IShape)(recoveredValue3239)).getFill();
                  com.spire.presentation.drawing.GradientFillFormat recoveredValue3267 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3266)).getGradient();
                  com.spire.presentation.drawing.GradientShapeType recoveredValue3268 = com.spire.presentation.drawing.GradientShapeType.LINEAR;
                  ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue3267)).setGradientShape((com.spire.presentation.drawing.GradientShapeType)(recoveredValue3268));
                  com.spire.presentation.drawing.FillFormat recoveredValue3269 = ((com.spire.presentation.IShape)(recoveredValue3239)).getFill();
                  com.spire.presentation.drawing.GradientFillFormat recoveredValue3270 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3269)).getGradient();
                  com.spire.presentation.LinearGradientFill recoveredValue3271 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue3270)).getLinearGradientFill();
                  float recoveredValue3272 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u250C__u00B6_();
                  ((com.spire.presentation.LinearGradientFill)(recoveredValue3271)).setAngle((float)(recoveredValue3272));
                  com.spire.presentation.packages.sprfmp[] recoveredValue3273 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2020__u250D_();
                  com.spire.presentation.packages.sprfmp[] recoveredValue3274 = recoveredValue3273;
                  int recoveredValue3275 = recoveredValue3273.length;
                  int recoveredValue3276 = recoveredValue3275;
                  int recoveredValue3277 = 0;
                  int recoveredValue3278 = (int)(recoveredValue3277);
                  int recoveredValue3279 = (int)(0);
                  looprecoveredValue3280: while (true) {
                     if (recoveredValue3279 >= recoveredValue3276) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprfmp recoveredValue3281 = recoveredValue3274[recoveredValue3278];
                        com.spire.presentation.packages.sprfmp recoveredValue3282 = recoveredValue3281;
                        com.spire.presentation.drawing.FillFormat recoveredValue3283 = ((com.spire.presentation.IShape)(recoveredValue3239)).getFill();
                        com.spire.presentation.drawing.GradientFillFormat recoveredValue3284 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue3283)).getGradient();
                        com.spire.presentation.collections.GradientStopCollection recoveredValue3285 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue3284)).getGradientStops();
                        float recoveredValue3286 = ((com.spire.presentation.packages.sprfmp)(recoveredValue3282)).spr_u25A6_();
                        com.spire.presentation.packages.sprwbp recoveredValue3287 = ((com.spire.presentation.packages.sprfmp)(recoveredValue3282)).spr_u224C__u00B6_();
                        int recoveredValue3288 = ((com.spire.presentation.packages.sprwbp)(recoveredValue3287)).spr_u2026__u00A9_();
                        com.spire.presentation.packages.sprwbp recoveredValue3289 = ((com.spire.presentation.packages.sprfmp)(recoveredValue3282)).spr_u224C__u00B6_();
                        int recoveredValue3290 = ((com.spire.presentation.packages.sprwbp)(recoveredValue3289)).spr_u2557__uFE3C_();
                        com.spire.presentation.packages.sprwbp recoveredValue3291 = ((com.spire.presentation.packages.sprfmp)(recoveredValue3282)).spr_u224C__u00B6_();
                        int recoveredValue3292 = ((com.spire.presentation.packages.sprwbp)(recoveredValue3291)).spr_u2584__u2020_();
                        com.spire.presentation.packages.sprwbp recoveredValue3293 = ((com.spire.presentation.packages.sprfmp)(recoveredValue3282)).spr_u224C__u00B6_();
                        int recoveredValue3294 = recoveredValue3278 + (1);
                        int recoveredValue3295 = ((com.spire.presentation.packages.sprwbp)(recoveredValue3293)).spr_u2512__u00AC_();
                        com.spire.presentation.packages.sprmqja recoveredValue3296 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue3288), (int)(recoveredValue3290), (int)(recoveredValue3292), (int)(recoveredValue3295));
                        boolean recoveredValue3297 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue3285)).spr_u2501__u3027_((float)(recoveredValue3286), (com.spire.presentation.packages.sprmqja)(recoveredValue3296));
                        int recoveredValue3298 = (int)(recoveredValue3294);
                        int recoveredValue3299 = (int)(recoveredValue3294);
                        recoveredValue3278 = recoveredValue3298;
                        recoveredValue3279 = recoveredValue3299;
                        continue looprecoveredValue3280;
                     }
                  }
               }
            }
         }
      } else {
         java.lang.Object recoveredValue3300 = null;
         java.lang.Object recoveredValue3301 = (java.lang.Object)((java.lang.Object)(recoveredValue3300));
         com.spire.presentation.IAutoShape recoveredValue3337;
         com.spire.presentation.IAutoShape recoveredValue3338;
         tryExitrecoveredValue3302: {
   try {
            com.spire.presentation.ShapeCollection recoveredValue3303 = ((com.spire.presentation.ISlide)(arg1)).getShapes();
            com.spire.presentation.ShapeType recoveredValue3304 = com.spire.presentation.ShapeType.LINE;
            com.spire.presentation.packages.sprsuja recoveredValue3316 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprsqr)(((com.spire.presentation.packages.sprsqr)((java.lang.Object)((((com.spire.presentation.packages.sprvrx)((((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_()))).get((int)(0)))))))).spr_u25A8__u21A0_()))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprsqr)(((com.spire.presentation.packages.sprsqr)((java.lang.Object)((((com.spire.presentation.packages.sprvrx)((((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_()))).get((int)(0)))))))).spr_u25A8__u21A0_()))).spr_u3181_())));
            java.awt.geom.Point2D recoveredValue3317 = com.spire.presentation.packages.sprsuja.spr_u2544__u232E__uFEFF__u2014_((com.spire.presentation.packages.sprsuja)(recoveredValue3316));
            com.spire.presentation.packages.sprsuja recoveredValue3329 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprsqr)(((com.spire.presentation.packages.sprsqr)((java.lang.Object)((((com.spire.presentation.packages.sprvrx)((((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_()))).get((int)(1)))))))).spr_u25A8__u21A0_()))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.sprsqr)(((com.spire.presentation.packages.sprsqr)((java.lang.Object)((((com.spire.presentation.packages.sprvrx)((((com.spire.presentation.packages.sprxir)(arg0)).spr_u2515__u2541_()))).get((int)(1)))))))).spr_u25A8__u21A0_()))).spr_u3181_())));
            java.awt.geom.Point2D recoveredValue3330 = com.spire.presentation.packages.sprsuja.spr_u2544__u232E__uFEFF__u2014_((com.spire.presentation.packages.sprsuja)(recoveredValue3329));
            com.spire.presentation.IAutoShape recoveredValue3331 = ((com.spire.presentation.ShapeCollection)(recoveredValue3303)).appendShape((com.spire.presentation.ShapeType)(recoveredValue3304), (java.awt.geom.Point2D)(recoveredValue3317), (java.awt.geom.Point2D)(recoveredValue3330));
            com.spire.presentation.IAutoShape recoveredValue3332 = recoveredValue3331;
            recoveredValue3301 = (java.lang.Object)(recoveredValue3332);
            recoveredValue3337 = (com.spire.presentation.IAutoShape)(recoveredValue3332);
   recoveredValue3338 = (com.spire.presentation.IAutoShape)(recoveredValue3332);
            break tryExitrecoveredValue3302;
         } catch (java.lang.Exception recoveredValue3334) {
            java.lang.Object recoveredValue3335 = recoveredValue3301;
            recoveredValue3337 = (com.spire.presentation.IAutoShape)((com.spire.presentation.IAutoShape)(recoveredValue3335));
   recoveredValue3338 = (com.spire.presentation.IAutoShape)((com.spire.presentation.IAutoShape)(recoveredValue3335));
            break tryExitrecoveredValue3302;
         }
         }
         com.spire.presentation.TextLineFormat recoveredValue3339 = ((com.spire.presentation.IShape)(recoveredValue3338)).getLine();
         float recoveredValue3340 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2578__u00AC_();
         double recoveredValue3341 = (double)(recoveredValue3340);
         ((com.spire.presentation.TextLineFormat)(recoveredValue3339)).setWidth((double)(recoveredValue3341));
         com.spire.presentation.TextLineFormat recoveredValue3342 = ((com.spire.presentation.IShape)(recoveredValue3337)).getLine();
         com.spire.presentation.drawing.FillFormatType recoveredValue3343 = com.spire.presentation.drawing.FillFormatType.SOLID;
         ((com.spire.presentation.TextLineFormat)(recoveredValue3342)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue3343));
         com.spire.presentation.TextLineFormat recoveredValue3344 = ((com.spire.presentation.IShape)(recoveredValue3337)).getLine();
         com.spire.presentation.drawing.ColorFormat recoveredValue3345 = ((com.spire.presentation.TextLineFormat)(recoveredValue3344)).getSolidFillColor();
         com.spire.presentation.packages.sprwbp recoveredValue3346 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u251C__u250F_();
         int recoveredValue3347 = ((com.spire.presentation.packages.sprwbp)(recoveredValue3346)).spr_u2447__u2528_();
         com.spire.presentation.packages.sprmqja recoveredValue3348 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue3347));
         ((com.spire.presentation.drawing.ColorFormat)(recoveredValue3345)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue3348));
         float[] recoveredValue3349 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
         int recoveredValue3350 = recoveredValue3349.length;
         joinrecoveredValue3351: {
   if (recoveredValue3350 == 0) {
            
            break joinrecoveredValue3351;
         } else {
            com.spire.presentation.TextLineFormat recoveredValue3353 = ((com.spire.presentation.IShape)(recoveredValue3337)).getLine();
            com.spire.presentation.LineDashStyleType recoveredValue3354 = com.spire.presentation.LineDashStyleType.CUSTOM;
            ((com.spire.presentation.TextLineFormat)(recoveredValue3353)).setDashStyle((com.spire.presentation.LineDashStyleType)(recoveredValue3354));
            com.spire.presentation.TextLineFormat recoveredValue3355 = ((com.spire.presentation.IShape)(recoveredValue3337)).getLine();
            float[] recoveredValue3356 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2500__u250F_();
            ((com.spire.presentation.TextLineFormat)(recoveredValue3355)).spr_u25A2__u3028_((float[])(recoveredValue3356));
            
            break joinrecoveredValue3351;
         }
         }
         boolean recoveredValue3358 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2542__u2540_();
         if ((recoveredValue3358 ? 1 : 0) == 0) {
            return;
         } else {
            com.spire.presentation.TextLineFormat recoveredValue3359 = ((com.spire.presentation.IShape)(recoveredValue3337)).getLine();
            com.spire.presentation.drawing.FillFormatType recoveredValue3360 = com.spire.presentation.drawing.FillFormatType.GRADIENT;
            ((com.spire.presentation.TextLineFormat)(recoveredValue3359)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue3360));
            com.spire.presentation.packages.sprfmp[] recoveredValue3361 = ((com.spire.presentation.packages.sprxir)(arg0)).spr_u2020__u250D_();
            com.spire.presentation.packages.sprfmp[] recoveredValue3362 = recoveredValue3361;
            int recoveredValue3363 = recoveredValue3361.length;
            int recoveredValue3364 = recoveredValue3363;
            int recoveredValue3365 = 0;
            int recoveredValue3366 = (int)(recoveredValue3365);
            int recoveredValue3367 = (int)(0);
            looprecoveredValue3368: while (true) {
               if (recoveredValue3367 >= recoveredValue3364) {
                  return;
               } else {
                  com.spire.presentation.packages.sprfmp recoveredValue3369 = recoveredValue3362[recoveredValue3366];
                  com.spire.presentation.packages.sprfmp recoveredValue3370 = recoveredValue3369;
                  com.spire.presentation.TextLineFormat recoveredValue3371 = ((com.spire.presentation.IShape)(recoveredValue3337)).getLine();
                  com.spire.presentation.drawing.GradientFillFormat recoveredValue3372 = ((com.spire.presentation.TextLineFormat)(recoveredValue3371)).getGradient();
                  com.spire.presentation.collections.GradientStopCollection recoveredValue3373 = ((com.spire.presentation.drawing.GradientFillFormat)(recoveredValue3372)).getGradientStops();
                  float recoveredValue3374 = ((com.spire.presentation.packages.sprfmp)(recoveredValue3370)).spr_u25A6_();
                  com.spire.presentation.packages.sprwbp recoveredValue3375 = ((com.spire.presentation.packages.sprfmp)(recoveredValue3370)).spr_u224C__u00B6_();
                  int recoveredValue3376 = ((com.spire.presentation.packages.sprwbp)(recoveredValue3375)).spr_u2026__u00A9_();
                  com.spire.presentation.packages.sprwbp recoveredValue3377 = ((com.spire.presentation.packages.sprfmp)(recoveredValue3370)).spr_u224C__u00B6_();
                  int recoveredValue3378 = ((com.spire.presentation.packages.sprwbp)(recoveredValue3377)).spr_u2557__uFE3C_();
                  com.spire.presentation.packages.sprwbp recoveredValue3379 = ((com.spire.presentation.packages.sprfmp)(recoveredValue3370)).spr_u224C__u00B6_();
                  int recoveredValue3380 = ((com.spire.presentation.packages.sprwbp)(recoveredValue3379)).spr_u2584__u2020_();
                  com.spire.presentation.packages.sprwbp recoveredValue3381 = ((com.spire.presentation.packages.sprfmp)(recoveredValue3370)).spr_u224C__u00B6_();
                  int recoveredValue3382 = recoveredValue3366 + (1);
                  int recoveredValue3383 = ((com.spire.presentation.packages.sprwbp)(recoveredValue3381)).spr_u2512__u00AC_();
                  com.spire.presentation.packages.sprmqja recoveredValue3384 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(recoveredValue3376), (int)(recoveredValue3378), (int)(recoveredValue3380), (int)(recoveredValue3383));
                  boolean recoveredValue3385 = ((com.spire.presentation.collections.GradientStopCollection)(recoveredValue3373)).spr_u2501__u3027_((float)(recoveredValue3374), (com.spire.presentation.packages.sprmqja)(recoveredValue3384));
                  int recoveredValue3386 = (int)(recoveredValue3382);
                  int recoveredValue3387 = (int)(recoveredValue3382);
                  recoveredValue3366 = recoveredValue3386;
                  recoveredValue3367 = recoveredValue3387;
                  continue looprecoveredValue3368;
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsqr> spr_u3181__u2542_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsqr> arg0, com.spire.presentation.packages.sprgeja arg1) {
      com.spire.presentation.packages.sprvrx recoveredValue1 = new com.spire.presentation.packages.sprvrx();
      com.spire.presentation.packages.sprvrx recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprvrx)(arg0)).size();
      if (!(recoveredValue3 != 0)) {
         return (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsqr>)((com.spire.presentation.packages.sprvrx)(recoveredValue2));
      }
      int recoveredValue4 = 1;
      int recoveredValue5 = 0;
      java.lang.Object recoveredValue6 = ((com.spire.presentation.packages.sprvrx)(arg0)).get((int)(0));
      com.spire.presentation.packages.sprsqr recoveredValue7 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue6));
      com.spire.presentation.packages.sprsuja recoveredValue8 = ((com.spire.presentation.packages.sprsqr)(recoveredValue7)).spr_u25A8__u21A0_();
      com.spire.presentation.packages.sprsuja recoveredValue9 = recoveredValue8;
      java.util.Iterator recoveredValue10 = ((com.spire.presentation.packages.sprvrx)(arg0)).iterator();
      java.util.Iterator recoveredValue11 = recoveredValue10;
      int recoveredValue12 = (int)(recoveredValue4);
      int recoveredValue13 = (int)(recoveredValue5);
      com.spire.presentation.packages.sprsuja recoveredValue14 = (com.spire.presentation.packages.sprsuja)(recoveredValue9);
      java.util.Iterator recoveredValue15 = (java.util.Iterator)(recoveredValue10);
      looprecoveredValue16: while (true) {
         boolean recoveredValue17 = ((java.util.Iterator)(recoveredValue15)).hasNext();
         if ((recoveredValue17 ? 1 : 0) == 0) {
            return (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsqr>)((com.spire.presentation.packages.sprvrx)(recoveredValue2));
         } else {
            java.lang.Object recoveredValue18 = ((java.util.Iterator)(recoveredValue11)).next();
            com.spire.presentation.packages.sprsqr recoveredValue19 = (com.spire.presentation.packages.sprsqr)((java.lang.Object)(recoveredValue18));
            com.spire.presentation.packages.sprsqr recoveredValue20 = recoveredValue19;
            com.spire.presentation.packages.sprsuja[] recoveredValue21 = new com.spire.presentation.packages.sprsuja[1];
            com.spire.presentation.packages.sprsuja[] recoveredValue22 = recoveredValue21;
            boolean[] recoveredValue23 = new boolean[1];
            boolean[] recoveredValue24 = recoveredValue23;
            com.spire.presentation.packages.sprsuja recoveredValue25 = ((com.spire.presentation.packages.sprsqr)(recoveredValue20)).spr_u25A8__u21A0_();
            this.spr_u257B__u2542_((com.spire.presentation.packages.sprsuja)(recoveredValue25), (com.spire.presentation.packages.sprgeja)(arg1), (com.spire.presentation.packages.sprsuja[])(recoveredValue22), (boolean[])(recoveredValue24));
            int recoveredValue62;
            joinrecoveredValue26: {
      if (recoveredValue12 == 0) {
               boolean recoveredValue27 = recoveredValue24[0];
               joinrecoveredValue28: {
         if (recoveredValue13 == (recoveredValue27 ? 1 : 0)) {
                  
                  break joinrecoveredValue28;
               } else {
                  com.spire.presentation.packages.sprsuja[] recoveredValue30 = new com.spire.presentation.packages.sprsuja[1];
                  com.spire.presentation.packages.sprsuja[] recoveredValue31 = recoveredValue30;
                  com.spire.presentation.packages.sprsuja recoveredValue32 = ((com.spire.presentation.packages.sprsqr)(recoveredValue20)).spr_u25A8__u21A0_();
                  boolean recoveredValue33 = this.spr_u2588__u2541_((com.spire.presentation.packages.sprsuja)(recoveredValue14), (com.spire.presentation.packages.sprsuja)(recoveredValue32), (com.spire.presentation.packages.sprgeja)(arg1), (com.spire.presentation.packages.sprsuja[])(recoveredValue31));
                  if ((recoveredValue33 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue28;
                  } else {
                     com.spire.presentation.packages.sprsqr recoveredValue38 = new com.spire.presentation.packages.sprsqr((com.spire.presentation.packages.sprsuja)((recoveredValue31[0])), (java.lang.String)((((com.spire.presentation.packages.sprsqr)(recoveredValue20)).spr_u2514__u2022_())));
                     boolean recoveredValue39 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).add((java.lang.Object)(recoveredValue38));
                     
                     break joinrecoveredValue28;
                  }
               }
               }
               boolean recoveredValue41 = recoveredValue24[0];
               joinrecoveredValue42: {
         if ((recoveredValue41 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue42;
               } else {
                  com.spire.presentation.packages.sprsqr recoveredValue47 = new com.spire.presentation.packages.sprsqr((com.spire.presentation.packages.sprsuja)((recoveredValue22[0])), (java.lang.String)((((com.spire.presentation.packages.sprsqr)(recoveredValue20)).spr_u2514__u2022_())));
                  boolean recoveredValue48 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).add((java.lang.Object)(recoveredValue47));
                  
                  break joinrecoveredValue42;
               }
               }
               recoveredValue62 = (int)(recoveredValue12);
               break joinrecoveredValue26;
            } else {
               boolean recoveredValue51 = recoveredValue24[0];
               joinrecoveredValue52: {
         if ((recoveredValue51 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue52;
               } else {
                  com.spire.presentation.packages.sprsqr recoveredValue57 = new com.spire.presentation.packages.sprsqr((com.spire.presentation.packages.sprsuja)((recoveredValue22[0])), (java.lang.String)((((com.spire.presentation.packages.sprsqr)(recoveredValue20)).spr_u2514__u2022_())));
                  boolean recoveredValue58 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).add((java.lang.Object)(recoveredValue57));
                  
                  break joinrecoveredValue52;
               }
               }
               int recoveredValue60 = 0;
               recoveredValue62 = (int)(recoveredValue60);
               break joinrecoveredValue26;
            }
            }
            boolean recoveredValue63 = recoveredValue24[0];
            boolean recoveredValue64 = recoveredValue63;
            com.spire.presentation.packages.sprsuja recoveredValue65 = ((com.spire.presentation.packages.sprsqr)(recoveredValue20)).spr_u25A8__u21A0_();
            com.spire.presentation.packages.sprsuja recoveredValue66 = recoveredValue65;
            int recoveredValue67 = (int)(recoveredValue62);
            int recoveredValue68 = (int)((recoveredValue64 ? 1 : 0));
            com.spire.presentation.packages.sprsuja recoveredValue69 = (com.spire.presentation.packages.sprsuja)(recoveredValue66);
            java.util.Iterator recoveredValue70 = (java.util.Iterator)(recoveredValue11);
            recoveredValue12 = recoveredValue67;
            recoveredValue13 = recoveredValue68;
            recoveredValue14 = recoveredValue69;
            recoveredValue15 = recoveredValue70;
            continue looprecoveredValue16;
         }
      }
   }

   private void spr_u257B__u2542_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprgeja arg1, com.spire.presentation.packages.sprsuja[] arg2, boolean[] arg3) {
      com.spire.presentation.packages.sprsuja recoveredValue3 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_())));
      com.spire.presentation.packages.sprsuja recoveredValue4 = recoveredValue3;
      ((java.lang.Object[])(arg2))[0] = recoveredValue4;
      arg3[0] = ((1 & 1) != 0);
      com.spire.presentation.packages.sprsuja recoveredValue5 = arg2[0];
      float recoveredValue6 = ((com.spire.presentation.packages.sprsuja)(recoveredValue5)).spr_u2546__uFEFF__u2014_();
      float recoveredValue7 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2580__u2509_();
      int recoveredValue8 = (recoveredValue6 < recoveredValue7 ? -1 : recoveredValue6 == recoveredValue7 ? 0 : 1);
      if (recoveredValue8 >= 0) {
         com.spire.presentation.packages.sprsuja recoveredValue9 = arg2[0];
         float recoveredValue10 = ((com.spire.presentation.packages.sprsuja)(recoveredValue9)).spr_u2546__uFEFF__u2014_();
         float recoveredValue11 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2109__u2513_();
         int recoveredValue12 = (recoveredValue10 > recoveredValue11 ? 1 : recoveredValue10 == recoveredValue11 ? 0 : -1);
         if (recoveredValue12 <= 0) {
            com.spire.presentation.packages.sprsuja recoveredValue13 = arg2[0];
            float recoveredValue14 = ((com.spire.presentation.packages.sprsuja)(recoveredValue13)).spr_u3181_();
            float recoveredValue15 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u250E__u250A_();
            int recoveredValue16 = (recoveredValue14 < recoveredValue15 ? -1 : recoveredValue14 == recoveredValue15 ? 0 : 1);
            if (!(recoveredValue16 >= 0)) {
               com.spire.presentation.packages.sprsuja recoveredValue17 = arg2[0];
               float recoveredValue18 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u250E__u250A_();
               ((com.spire.presentation.packages.sprsuja)(recoveredValue17)).spr_u2514__u253F_((float)(recoveredValue18));
               arg3[0] = ((0 & 1) != 0);
               return;
            }
            com.spire.presentation.packages.sprsuja recoveredValue19 = arg2[0];
            float recoveredValue20 = ((com.spire.presentation.packages.sprsuja)(recoveredValue19)).spr_u3181_();
            float recoveredValue21 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2518__u250A_();
            int recoveredValue22 = (recoveredValue20 > recoveredValue21 ? 1 : recoveredValue20 == recoveredValue21 ? 0 : -1);
            if (recoveredValue22 <= 0) {
               return;
            } else {
               com.spire.presentation.packages.sprsuja recoveredValue23 = arg2[0];
               float recoveredValue24 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2518__u250A_();
               ((com.spire.presentation.packages.sprsuja)(recoveredValue23)).spr_u2514__u253F_((float)(recoveredValue24));
               arg3[0] = ((0 & 1) != 0);
               return;
            }
         } else {
            com.spire.presentation.packages.sprsuja recoveredValue25 = arg2[0];
            float recoveredValue26 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2109__u2513_();
            ((com.spire.presentation.packages.sprsuja)(recoveredValue25)).spr_u25A0__u253F_((float)(recoveredValue26));
            arg3[0] = ((0 & 1) != 0);
            com.spire.presentation.packages.sprsuja recoveredValue27 = arg2[0];
            float recoveredValue28 = ((com.spire.presentation.packages.sprsuja)(recoveredValue27)).spr_u3181_();
            float recoveredValue29 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u250E__u250A_();
            int recoveredValue30 = (recoveredValue28 < recoveredValue29 ? -1 : recoveredValue28 == recoveredValue29 ? 0 : 1);
            if (!(recoveredValue30 >= 0)) {
               com.spire.presentation.packages.sprsuja recoveredValue31 = arg2[0];
               float recoveredValue32 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u250E__u250A_();
               ((com.spire.presentation.packages.sprsuja)(recoveredValue31)).spr_u2514__u253F_((float)(recoveredValue32));
               arg3[0] = ((0 & 1) != 0);
               return;
            }
            com.spire.presentation.packages.sprsuja recoveredValue33 = arg2[0];
            float recoveredValue34 = ((com.spire.presentation.packages.sprsuja)(recoveredValue33)).spr_u3181_();
            float recoveredValue35 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2518__u250A_();
            int recoveredValue36 = (recoveredValue34 > recoveredValue35 ? 1 : recoveredValue34 == recoveredValue35 ? 0 : -1);
            if (recoveredValue36 <= 0) {
               return;
            } else {
               com.spire.presentation.packages.sprsuja recoveredValue37 = arg2[0];
               float recoveredValue38 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2518__u250A_();
               ((com.spire.presentation.packages.sprsuja)(recoveredValue37)).spr_u2514__u253F_((float)(recoveredValue38));
               arg3[0] = ((0 & 1) != 0);
               return;
            }
         }
      } else {
         com.spire.presentation.packages.sprsuja recoveredValue39 = arg2[0];
         float recoveredValue40 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2580__u2509_();
         ((com.spire.presentation.packages.sprsuja)(recoveredValue39)).spr_u25A0__u253F_((float)(recoveredValue40));
         arg3[0] = ((0 & 1) != 0);
         com.spire.presentation.packages.sprsuja recoveredValue41 = arg2[0];
         float recoveredValue42 = ((com.spire.presentation.packages.sprsuja)(recoveredValue41)).spr_u3181_();
         float recoveredValue43 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u250E__u250A_();
         int recoveredValue44 = (recoveredValue42 < recoveredValue43 ? -1 : recoveredValue42 == recoveredValue43 ? 0 : 1);
         if (!(recoveredValue44 >= 0)) {
            com.spire.presentation.packages.sprsuja recoveredValue45 = arg2[0];
            float recoveredValue46 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u250E__u250A_();
            ((com.spire.presentation.packages.sprsuja)(recoveredValue45)).spr_u2514__u253F_((float)(recoveredValue46));
            arg3[0] = ((0 & 1) != 0);
            return;
         }
         com.spire.presentation.packages.sprsuja recoveredValue47 = arg2[0];
         float recoveredValue48 = ((com.spire.presentation.packages.sprsuja)(recoveredValue47)).spr_u3181_();
         float recoveredValue49 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2518__u250A_();
         int recoveredValue50 = (recoveredValue48 > recoveredValue49 ? 1 : recoveredValue48 == recoveredValue49 ? 0 : -1);
         if (recoveredValue50 <= 0) {
            return;
         } else {
            com.spire.presentation.packages.sprsuja recoveredValue51 = arg2[0];
            float recoveredValue52 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2518__u250A_();
            ((com.spire.presentation.packages.sprsuja)(recoveredValue51)).spr_u2514__u253F_((float)(recoveredValue52));
            arg3[0] = ((0 & 1) != 0);
            return;
         }
      }
   }

   private boolean spr_u2588__u2541_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1, com.spire.presentation.packages.sprgeja arg2, com.spire.presentation.packages.sprsuja[] arg3) {
      com.spire.presentation.packages.sprsuja recoveredValue0 = com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_();
      ((java.lang.Object[])(arg3))[0] = recoveredValue0;
      com.spire.presentation.packages.sprvrx recoveredValue2 = new com.spire.presentation.packages.sprvrx();
      com.spire.presentation.packages.sprvrx recoveredValue3 = recoveredValue2;
      float recoveredValue4 = ((com.spire.presentation.packages.sprgeja)(arg2)).spr_u2580__u2509_();
      float recoveredValue5 = ((com.spire.presentation.packages.sprgeja)(arg2)).spr_u250E__u250A_();
      float recoveredValue6 = ((com.spire.presentation.packages.sprgeja)(arg2)).spr_u2518__u250A_();
      this.spr_u250C__u2542_((com.spire.presentation.packages.sprsuja)(arg0), (com.spire.presentation.packages.sprsuja)(arg1), (float)(recoveredValue4), (float)(recoveredValue5), (float)(recoveredValue6), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsuja>)(recoveredValue3));
      float recoveredValue7 = ((com.spire.presentation.packages.sprgeja)(arg2)).spr_u2109__u2513_();
      float recoveredValue8 = ((com.spire.presentation.packages.sprgeja)(arg2)).spr_u250E__u250A_();
      float recoveredValue9 = ((com.spire.presentation.packages.sprgeja)(arg2)).spr_u2518__u250A_();
      this.spr_u250C__u2542_((com.spire.presentation.packages.sprsuja)(arg0), (com.spire.presentation.packages.sprsuja)(arg1), (float)(recoveredValue7), (float)(recoveredValue8), (float)(recoveredValue9), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsuja>)(recoveredValue3));
      float recoveredValue10 = ((com.spire.presentation.packages.sprgeja)(arg2)).spr_u250E__u250A_();
      float recoveredValue11 = ((com.spire.presentation.packages.sprgeja)(arg2)).spr_u2580__u2509_();
      float recoveredValue12 = ((com.spire.presentation.packages.sprgeja)(arg2)).spr_u2109__u2513_();
      this.spr_u250C__u2542_((com.spire.presentation.packages.sprsuja)(arg0), (com.spire.presentation.packages.sprsuja)(arg1), (float)(recoveredValue10), (float)(recoveredValue11), (float)(recoveredValue12), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsuja>)(recoveredValue3));
      float recoveredValue13 = ((com.spire.presentation.packages.sprgeja)(arg2)).spr_u2518__u250A_();
      float recoveredValue14 = ((com.spire.presentation.packages.sprgeja)(arg2)).spr_u2580__u2509_();
      float recoveredValue15 = ((com.spire.presentation.packages.sprgeja)(arg2)).spr_u2109__u2513_();
      this.spr_u250C__u2542_((com.spire.presentation.packages.sprsuja)(arg0), (com.spire.presentation.packages.sprsuja)(arg1), (float)(recoveredValue13), (float)(recoveredValue14), (float)(recoveredValue15), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsuja>)(recoveredValue3));
      int recoveredValue16 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).size();
      if (recoveredValue16 <= 0) {
         return ((0 & 1) != 0);
      } else {
         float recoveredValue17 = 3.4028234663852886e+38F;
         java.util.Iterator recoveredValue18 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).iterator();
         java.util.Iterator recoveredValue19 = recoveredValue18;
         float recoveredValue20 = (float)(recoveredValue17);
         looprecoveredValue21: while (true) {
            boolean recoveredValue22 = ((java.util.Iterator)(recoveredValue19)).hasNext();
            if ((recoveredValue22 ? 1 : 0) == 0) {
               return ((1 & 1) != 0);
            } else {
               java.lang.Object recoveredValue23 = ((java.util.Iterator)(recoveredValue19)).next();
               com.spire.presentation.packages.sprsuja recoveredValue24 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue23));
               com.spire.presentation.packages.sprsuja recoveredValue25 = recoveredValue24;
               float recoveredValue26 = ((com.spire.presentation.packages.sprsuja)(recoveredValue24)).spr_u2546__uFEFF__u2014_();
               float recoveredValue27 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
               float recoveredValue28 = (recoveredValue26 - recoveredValue27);
               double recoveredValue29 = (double)(recoveredValue28);
               double recoveredValue30 = java.lang.Math.pow((double)(recoveredValue29), (double)(2.0D));
               float recoveredValue31 = ((com.spire.presentation.packages.sprsuja)(recoveredValue25)).spr_u3181_();
               float recoveredValue32 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
               float recoveredValue33 = (recoveredValue31 - recoveredValue32);
               double recoveredValue34 = (double)(recoveredValue33);
               double recoveredValue35 = java.lang.Math.pow((double)(recoveredValue34), (double)(2.0D));
               double recoveredValue36 = (recoveredValue30 + recoveredValue35);
               float recoveredValue37 = (float)(recoveredValue36);
               float recoveredValue38 = recoveredValue37;
               int recoveredValue39 = (recoveredValue37 < recoveredValue20 ? -1 : recoveredValue37 == recoveredValue20 ? 0 : 1);
               if (recoveredValue39 >= 0) {
                  float recoveredValue40 = (float)(recoveredValue20);
                  recoveredValue20 = recoveredValue40;
                  continue looprecoveredValue21;
               } else {
                  float recoveredValue41 = recoveredValue38;
                  ((java.lang.Object[])(arg3))[0] = recoveredValue25;
                  float recoveredValue42 = (float)(recoveredValue41);
                  recoveredValue20 = recoveredValue42;
                  continue looprecoveredValue21;
               }
            }
         }
      }
   }

   private void spr_u250C__u2542_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1, float arg2, float arg3, float arg4, boolean arg5, com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprsuja> arg6) {
      float recoveredValue0 = 0.0F;
      com.spire.presentation.packages.sprsuja recoveredValue2 = new com.spire.presentation.packages.sprsuja();
      com.spire.presentation.packages.sprsuja recoveredValue3 = recoveredValue2;
      if ((arg5 ? 1 : 0) == 0) {
         float recoveredValue4 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
         int recoveredValue5 = (recoveredValue4 < arg2 ? -1 : recoveredValue4 == arg2 ? 0 : 1);
         if (recoveredValue5 >= 0) {
            float recoveredValue6 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
            int recoveredValue7 = (recoveredValue6 > arg2 ? 1 : recoveredValue6 == arg2 ? 0 : -1);
            if (recoveredValue7 <= 0) {
               float recoveredValue8 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
               float recoveredValue9 = (arg2 - recoveredValue8);
               float recoveredValue10 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
               float recoveredValue11 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
               float recoveredValue12 = (recoveredValue10 - recoveredValue11);
               float recoveredValue13 = (recoveredValue9 / recoveredValue12);
               float recoveredValue14 = recoveredValue13;
               float recoveredValue15 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
               float recoveredValue16 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
               float recoveredValue17 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
               float recoveredValue18 = (recoveredValue16 - recoveredValue17);
               float recoveredValue19 = (recoveredValue14 * recoveredValue18);
               float recoveredValue20 = (recoveredValue15 + recoveredValue19);
               ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u25A0__u253F_((float)(recoveredValue20));
               ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2514__u253F_((float)(arg2));
               float recoveredValue21 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2546__uFEFF__u2014_();
               int recoveredValue22 = (recoveredValue21 > arg3 ? 1 : recoveredValue21 == arg3 ? 0 : -1);
               if (recoveredValue22 < 0) {
                  return;
               } else {
                  float recoveredValue23 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2546__uFEFF__u2014_();
                  int recoveredValue24 = (recoveredValue23 < arg4 ? -1 : recoveredValue23 == arg4 ? 0 : 1);
                  if (recoveredValue24 > 0) {
                     return;
                  } else {
                     boolean recoveredValue25 = ((com.spire.presentation.packages.sprvrx)(arg6)).add((java.lang.Object)(recoveredValue3));
                     return;
                  }
               }
            } else {
               float recoveredValue26 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
               int recoveredValue27 = (recoveredValue26 > arg2 ? 1 : recoveredValue26 == arg2 ? 0 : -1);
               if (!(recoveredValue27 <= 0)) {
                  return;
               }
               float recoveredValue28 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
               float recoveredValue29 = (arg2 - recoveredValue28);
               float recoveredValue30 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
               float recoveredValue31 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
               float recoveredValue32 = (recoveredValue30 - recoveredValue31);
               float recoveredValue33 = (recoveredValue29 / recoveredValue32);
               float recoveredValue34 = recoveredValue33;
               float recoveredValue35 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
               float recoveredValue36 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
               float recoveredValue37 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
               float recoveredValue38 = (recoveredValue36 - recoveredValue37);
               float recoveredValue39 = (recoveredValue34 * recoveredValue38);
               float recoveredValue40 = (recoveredValue35 + recoveredValue39);
               ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u25A0__u253F_((float)(recoveredValue40));
               ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2514__u253F_((float)(arg2));
               float recoveredValue41 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2546__uFEFF__u2014_();
               int recoveredValue42 = (recoveredValue41 > arg3 ? 1 : recoveredValue41 == arg3 ? 0 : -1);
               if (recoveredValue42 < 0) {
                  return;
               } else {
                  float recoveredValue43 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2546__uFEFF__u2014_();
                  int recoveredValue44 = (recoveredValue43 < arg4 ? -1 : recoveredValue43 == arg4 ? 0 : 1);
                  if (recoveredValue44 > 0) {
                     return;
                  } else {
                     boolean recoveredValue45 = ((com.spire.presentation.packages.sprvrx)(arg6)).add((java.lang.Object)(recoveredValue3));
                     return;
                  }
               }
            }
         } else {
            float recoveredValue46 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
            int recoveredValue47 = (recoveredValue46 < arg2 ? -1 : recoveredValue46 == arg2 ? 0 : 1);
            if (recoveredValue47 < 0) {
               return;
            } else {
               float recoveredValue48 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
               int recoveredValue49 = (recoveredValue48 > arg2 ? 1 : recoveredValue48 == arg2 ? 0 : -1);
               if (recoveredValue49 <= 0) {
                  float recoveredValue50 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
                  float recoveredValue51 = (arg2 - recoveredValue50);
                  float recoveredValue52 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
                  float recoveredValue53 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
                  float recoveredValue54 = (recoveredValue52 - recoveredValue53);
                  float recoveredValue55 = (recoveredValue51 / recoveredValue54);
                  float recoveredValue56 = recoveredValue55;
                  float recoveredValue57 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue58 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue59 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue60 = (recoveredValue58 - recoveredValue59);
                  float recoveredValue61 = (recoveredValue56 * recoveredValue60);
                  float recoveredValue62 = (recoveredValue57 + recoveredValue61);
                  ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u25A0__u253F_((float)(recoveredValue62));
                  ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2514__u253F_((float)(arg2));
                  float recoveredValue63 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2546__uFEFF__u2014_();
                  int recoveredValue64 = (recoveredValue63 > arg3 ? 1 : recoveredValue63 == arg3 ? 0 : -1);
                  if (recoveredValue64 < 0) {
                     return;
                  } else {
                     float recoveredValue65 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue66 = (recoveredValue65 < arg4 ? -1 : recoveredValue65 == arg4 ? 0 : 1);
                     if (recoveredValue66 > 0) {
                        return;
                     } else {
                        boolean recoveredValue67 = ((com.spire.presentation.packages.sprvrx)(arg6)).add((java.lang.Object)(recoveredValue3));
                        return;
                     }
                  }
               } else {
                  float recoveredValue68 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
                  int recoveredValue69 = (recoveredValue68 > arg2 ? 1 : recoveredValue68 == arg2 ? 0 : -1);
                  if (!(recoveredValue69 <= 0)) {
                     return;
                  }
                  float recoveredValue70 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
                  float recoveredValue71 = (arg2 - recoveredValue70);
                  float recoveredValue72 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
                  float recoveredValue73 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
                  float recoveredValue74 = (recoveredValue72 - recoveredValue73);
                  float recoveredValue75 = (recoveredValue71 / recoveredValue74);
                  float recoveredValue76 = recoveredValue75;
                  float recoveredValue77 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue78 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue79 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue80 = (recoveredValue78 - recoveredValue79);
                  float recoveredValue81 = (recoveredValue76 * recoveredValue80);
                  float recoveredValue82 = (recoveredValue77 + recoveredValue81);
                  ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u25A0__u253F_((float)(recoveredValue82));
                  ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2514__u253F_((float)(arg2));
                  float recoveredValue83 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2546__uFEFF__u2014_();
                  int recoveredValue84 = (recoveredValue83 > arg3 ? 1 : recoveredValue83 == arg3 ? 0 : -1);
                  if (recoveredValue84 < 0) {
                     return;
                  } else {
                     float recoveredValue85 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue86 = (recoveredValue85 < arg4 ? -1 : recoveredValue85 == arg4 ? 0 : 1);
                     if (recoveredValue86 > 0) {
                        return;
                     } else {
                        boolean recoveredValue87 = ((com.spire.presentation.packages.sprvrx)(arg6)).add((java.lang.Object)(recoveredValue3));
                        return;
                     }
                  }
               }
            }
         }
      } else {
         float recoveredValue88 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
         int recoveredValue89 = (recoveredValue88 < arg2 ? -1 : recoveredValue88 == arg2 ? 0 : 1);
         if (recoveredValue89 >= 0) {
            float recoveredValue90 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
            int recoveredValue91 = (recoveredValue90 > arg2 ? 1 : recoveredValue90 == arg2 ? 0 : -1);
            if (recoveredValue91 <= 0) {
               float recoveredValue92 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
               float recoveredValue93 = (arg2 - recoveredValue92);
               float recoveredValue94 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
               float recoveredValue95 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
               float recoveredValue96 = (recoveredValue94 - recoveredValue95);
               float recoveredValue97 = (recoveredValue93 / recoveredValue96);
               float recoveredValue98 = recoveredValue97;
               float recoveredValue99 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
               float recoveredValue100 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
               float recoveredValue101 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
               float recoveredValue102 = (recoveredValue100 - recoveredValue101);
               float recoveredValue103 = (recoveredValue98 * recoveredValue102);
               float recoveredValue104 = (recoveredValue99 + recoveredValue103);
               ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2514__u253F_((float)(recoveredValue104));
               ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u25A0__u253F_((float)(arg2));
               float recoveredValue105 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u3181_();
               int recoveredValue106 = (recoveredValue105 > arg3 ? 1 : recoveredValue105 == arg3 ? 0 : -1);
               if (recoveredValue106 < 0) {
                  return;
               } else {
                  float recoveredValue107 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u3181_();
                  int recoveredValue108 = (recoveredValue107 < arg4 ? -1 : recoveredValue107 == arg4 ? 0 : 1);
                  if (!(recoveredValue108 > 0)) {
                     boolean recoveredValue109 = ((com.spire.presentation.packages.sprvrx)(arg6)).add((java.lang.Object)(recoveredValue3));
                     return;
                  }
                  return;
               }
            } else {
               float recoveredValue110 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
               int recoveredValue111 = (recoveredValue110 > arg2 ? 1 : recoveredValue110 == arg2 ? 0 : -1);
               if (!(recoveredValue111 <= 0)) {
                  return;
               }
               float recoveredValue112 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
               float recoveredValue113 = (arg2 - recoveredValue112);
               float recoveredValue114 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
               float recoveredValue115 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
               float recoveredValue116 = (recoveredValue114 - recoveredValue115);
               float recoveredValue117 = (recoveredValue113 / recoveredValue116);
               float recoveredValue118 = recoveredValue117;
               float recoveredValue119 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
               float recoveredValue120 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
               float recoveredValue121 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
               float recoveredValue122 = (recoveredValue120 - recoveredValue121);
               float recoveredValue123 = (recoveredValue118 * recoveredValue122);
               float recoveredValue124 = (recoveredValue119 + recoveredValue123);
               ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2514__u253F_((float)(recoveredValue124));
               ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u25A0__u253F_((float)(arg2));
               float recoveredValue125 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u3181_();
               int recoveredValue126 = (recoveredValue125 > arg3 ? 1 : recoveredValue125 == arg3 ? 0 : -1);
               if (recoveredValue126 < 0) {
                  return;
               } else {
                  float recoveredValue127 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u3181_();
                  int recoveredValue128 = (recoveredValue127 < arg4 ? -1 : recoveredValue127 == arg4 ? 0 : 1);
                  if (!(recoveredValue128 > 0)) {
                     boolean recoveredValue129 = ((com.spire.presentation.packages.sprvrx)(arg6)).add((java.lang.Object)(recoveredValue3));
                     return;
                  }
                  return;
               }
            }
         } else {
            float recoveredValue130 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
            int recoveredValue131 = (recoveredValue130 < arg2 ? -1 : recoveredValue130 == arg2 ? 0 : 1);
            if (recoveredValue131 < 0) {
               return;
            } else {
               float recoveredValue132 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
               int recoveredValue133 = (recoveredValue132 > arg2 ? 1 : recoveredValue132 == arg2 ? 0 : -1);
               if (recoveredValue133 <= 0) {
                  float recoveredValue134 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue135 = (arg2 - recoveredValue134);
                  float recoveredValue136 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue137 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue138 = (recoveredValue136 - recoveredValue137);
                  float recoveredValue139 = (recoveredValue135 / recoveredValue138);
                  float recoveredValue140 = recoveredValue139;
                  float recoveredValue141 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
                  float recoveredValue142 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
                  float recoveredValue143 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
                  float recoveredValue144 = (recoveredValue142 - recoveredValue143);
                  float recoveredValue145 = (recoveredValue140 * recoveredValue144);
                  float recoveredValue146 = (recoveredValue141 + recoveredValue145);
                  ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2514__u253F_((float)(recoveredValue146));
                  ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u25A0__u253F_((float)(arg2));
                  float recoveredValue147 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u3181_();
                  int recoveredValue148 = (recoveredValue147 > arg3 ? 1 : recoveredValue147 == arg3 ? 0 : -1);
                  if (recoveredValue148 < 0) {
                     return;
                  } else {
                     float recoveredValue149 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u3181_();
                     int recoveredValue150 = (recoveredValue149 < arg4 ? -1 : recoveredValue149 == arg4 ? 0 : 1);
                     if (!(recoveredValue150 > 0)) {
                        boolean recoveredValue151 = ((com.spire.presentation.packages.sprvrx)(arg6)).add((java.lang.Object)(recoveredValue3));
                        return;
                     }
                     return;
                  }
               } else {
                  float recoveredValue152 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
                  int recoveredValue153 = (recoveredValue152 > arg2 ? 1 : recoveredValue152 == arg2 ? 0 : -1);
                  if (!(recoveredValue153 <= 0)) {
                     return;
                  }
                  float recoveredValue154 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue155 = (arg2 - recoveredValue154);
                  float recoveredValue156 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue157 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue158 = (recoveredValue156 - recoveredValue157);
                  float recoveredValue159 = (recoveredValue155 / recoveredValue158);
                  float recoveredValue160 = recoveredValue159;
                  float recoveredValue161 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
                  float recoveredValue162 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
                  float recoveredValue163 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
                  float recoveredValue164 = (recoveredValue162 - recoveredValue163);
                  float recoveredValue165 = (recoveredValue160 * recoveredValue164);
                  float recoveredValue166 = (recoveredValue161 + recoveredValue165);
                  ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2514__u253F_((float)(recoveredValue166));
                  ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u25A0__u253F_((float)(arg2));
                  float recoveredValue167 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u3181_();
                  int recoveredValue168 = (recoveredValue167 > arg3 ? 1 : recoveredValue167 == arg3 ? 0 : -1);
                  if (recoveredValue168 < 0) {
                     return;
                  } else {
                     float recoveredValue169 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u3181_();
                     int recoveredValue170 = (recoveredValue169 < arg4 ? -1 : recoveredValue169 == arg4 ? 0 : 1);
                     if (!(recoveredValue170 > 0)) {
                        boolean recoveredValue171 = ((com.spire.presentation.packages.sprvrx)(arg6)).add((java.lang.Object)(recoveredValue3));
                        return;
                     }
                     return;
                  }
               }
            }
         }
      }
   }
}
