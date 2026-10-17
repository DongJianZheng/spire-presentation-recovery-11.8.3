package com.spire.presentation.drawing.animation;

import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.packages.sprenz;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.spribr;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprpaia;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprvfja;
import com.spire.presentation.packages.sprwvn;
import java.lang.reflect.InvocationTargetException;

public abstract class TimeAnimationValueCollection implements sproq {
   private sprwvn spr_u201D_ = new sprwvn();
   private static final sprusca spr_u2031_;

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u201D_.clear();
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "strVal";
      astring[1] = "intVal";
      astring[2] = "fltVal";
      astring[3] = "boolVal";
      astring[4] = "clrVal";
      spr_u2031_ = new sprusca(astring);
   }

   public spribr get(int i) {
      return (spribr)this.spr_u201D_.get(i);
   }

   public int spr_u2501__u2539_/* $VF was: spr━┹ */(spribr spribr) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, spribr);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u201D_.remove(i);
   }

   public void spr_u2592__u2539_/* $VF was: spr▒┹ */(int i, spribr spribr) {
      this.spr_u201D_.add(i, spribr);
   }

   public void spr_u2021__u2539_(com.spire.presentation.packages.sprhfr arg0) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
      com.spire.presentation.packages.sprwvn recoveredValue0 = ((com.spire.presentation.drawing.animation.TimeAnimationValueCollection)(this)).spr_u201D_;
      java.util.Iterator recoveredValue1 = ((java.lang.Iterable)(recoveredValue0)).iterator();
      java.util.Iterator recoveredValue2 = recoveredValue1;
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((java.util.Iterator)(recoveredValue2)).hasNext();
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue5 = ((java.util.Iterator)(recoveredValue2)).next();
            com.spire.presentation.packages.spribr recoveredValue6 = (com.spire.presentation.packages.spribr)((java.lang.Object)(recoveredValue5));
            com.spire.presentation.packages.spribr recoveredValue7 = recoveredValue6;
            java.lang.String recoveredValue8 = com.spire.presentation.packages.sprenz.spr_u201C_;
            java.lang.String recoveredValue9 = recoveredValue8;
            java.lang.String recoveredValue10 = "tav";
            com.spire.presentation.packages.sprhfr recoveredValue11 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u25A1__u253B_((java.lang.String)(recoveredValue10), (java.lang.String)(recoveredValue9));
            com.spire.presentation.packages.sprhfr recoveredValue12 = recoveredValue11;
            float recoveredValue13 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u215E__u21A0_();
            boolean recoveredValue14 = java.lang.Float.isNaN((float)(recoveredValue13));
            if ((recoveredValue14 ? 1 : 0) == 0) {
               java.lang.String recoveredValue15 = "tm";
               java.lang.String recoveredValue16 = "";
               float recoveredValue17 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u215E__u21A0_();
               ((com.spire.presentation.packages.sprhfr)(recoveredValue12)).spr_u2013__u253C_((java.lang.String)(recoveredValue15), (java.lang.String)(recoveredValue16), (float)(recoveredValue17), (float)(-1.0F));
               java.lang.String recoveredValue18 = "fmla";
               java.lang.String recoveredValue19 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2508__u2539_();
               java.lang.String recoveredValue20 = "";
               ((com.spire.presentation.packages.sprhfr)(recoveredValue12)).spr_u25D1__u253A_((java.lang.String)(recoveredValue18), (java.lang.String)(recoveredValue20), (java.lang.String)(recoveredValue19), (java.lang.String)(recoveredValue20));
               java.lang.String recoveredValue21 = "val";
               com.spire.presentation.packages.sprhfr recoveredValue22 = ((com.spire.presentation.packages.sprhfr)(recoveredValue12)).spr_u25A1__u253B_((java.lang.String)(recoveredValue21), (java.lang.String)(recoveredValue9));
               com.spire.presentation.packages.sprhfr recoveredValue23 = recoveredValue22;
               java.lang.Object recoveredValue24 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
               boolean recoveredValue25 = ((java.lang.Object)(recoveredValue24) instanceof java.lang.String);
               if ((recoveredValue25 ? 1 : 0) == 0) {
                  java.lang.Object recoveredValue26 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                  boolean recoveredValue27 = ((java.lang.Object)(recoveredValue26) instanceof java.lang.Integer);
                  if ((recoveredValue27 ? 1 : 0) == 0) {
                     java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                     boolean recoveredValue29 = ((java.lang.Object)(recoveredValue28) instanceof java.lang.Float);
                     if ((recoveredValue29 ? 1 : 0) == 0) {
                        java.lang.Object recoveredValue30 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                        boolean recoveredValue31 = ((java.lang.Object)(recoveredValue30) instanceof java.lang.Boolean);
                        if ((recoveredValue31 ? 1 : 0) == 0) {
                           java.lang.Object recoveredValue32 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                           boolean recoveredValue33 = ((java.lang.Object)(recoveredValue32) instanceof com.spire.presentation.drawing.ColorFormat);
                           if ((recoveredValue33 ? 1 : 0) == 0) {
                              continue looprecoveredValue3;
                           } else {
                              java.lang.Object recoveredValue34 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                              com.spire.presentation.drawing.ColorFormat recoveredValue35 = (com.spire.presentation.drawing.ColorFormat)((java.lang.Object)(recoveredValue34));
                              java.lang.String recoveredValue36 = "clrVal";
                              com.spire.presentation.packages.sprhfr recoveredValue37 = ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u25A1__u253B_((java.lang.String)(recoveredValue36), (java.lang.String)(recoveredValue9));
                              java.lang.String recoveredValue38 = com.spire.presentation.packages.sprenz.spr_u2020_;
                              com.spire.presentation.packages.sprhfr recoveredValue39 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue35)).spr_u21C7__u2557_((com.spire.presentation.packages.sprhfr)(recoveredValue37), (java.lang.String)(null), (java.lang.String)(recoveredValue38), (boolean)(((1 & 1) != 0)));
                              continue looprecoveredValue3;
                           }
                        } else {
                           java.lang.String recoveredValue40 = "boolVal";
                           com.spire.presentation.packages.sprhfr recoveredValue41 = ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u25A1__u253B_((java.lang.String)(recoveredValue40), (java.lang.String)(recoveredValue9));
                           java.lang.String recoveredValue42 = "val";
                           java.lang.String recoveredValue43 = "";
                           java.lang.Object recoveredValue44 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                           java.lang.Boolean recoveredValue45 = (java.lang.Boolean)((java.lang.Object)(recoveredValue44));
                           boolean recoveredValue46 = ((java.lang.Boolean)(recoveredValue45)).booleanValue();
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue41)).spr_u215B__u253B_((java.lang.String)(recoveredValue42), (java.lang.String)(recoveredValue43), (boolean)(recoveredValue46));
                           continue looprecoveredValue3;
                        }
                     } else {
                        java.lang.String recoveredValue47 = "fltVal";
                        com.spire.presentation.packages.sprhfr recoveredValue48 = ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u25A1__u253B_((java.lang.String)(recoveredValue47), (java.lang.String)(recoveredValue9));
                        java.lang.String recoveredValue49 = "val";
                        java.lang.Object recoveredValue50 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                        java.lang.Float recoveredValue51 = (java.lang.Float)((java.lang.Object)(recoveredValue50));
                        java.lang.String recoveredValue52 = ((java.lang.Float)(recoveredValue51)).toString();
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue48)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue49), (java.lang.String)(recoveredValue52));
                        continue looprecoveredValue3;
                     }
                  } else {
                     java.lang.String recoveredValue53 = "intVal";
                     com.spire.presentation.packages.sprhfr recoveredValue54 = ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u25A1__u253B_((java.lang.String)(recoveredValue53), (java.lang.String)(recoveredValue9));
                     java.lang.String recoveredValue55 = "val";
                     java.lang.String recoveredValue56 = "";
                     java.lang.Object recoveredValue57 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                     java.lang.Integer recoveredValue58 = (java.lang.Integer)((java.lang.Object)(recoveredValue57));
                     int recoveredValue59 = ((java.lang.Integer)(recoveredValue58)).intValue();
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue54)).spr_u3027__u253B_((java.lang.String)(recoveredValue55), (java.lang.String)(recoveredValue56), (int)(recoveredValue59));
                     continue looprecoveredValue3;
                  }
               } else {
                  java.lang.String recoveredValue60 = "strVal";
                  com.spire.presentation.packages.sprhfr recoveredValue61 = ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u25A1__u253B_((java.lang.String)(recoveredValue60), (java.lang.String)(recoveredValue9));
                  java.lang.String recoveredValue62 = "val";
                  java.lang.Object recoveredValue63 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                  java.lang.String recoveredValue64 = (java.lang.String)((java.lang.Object)(recoveredValue63));
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue61)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue62), (java.lang.String)(recoveredValue64));
                  continue looprecoveredValue3;
               }
            } else {
               java.lang.String recoveredValue65 = "tm";
               java.lang.String recoveredValue66 = "";
               ((com.spire.presentation.packages.sprhfr)(recoveredValue12)).spr_u00AC__u253B_((java.lang.String)(recoveredValue65), (java.lang.String)(recoveredValue66));
               java.lang.String recoveredValue67 = "fmla";
               java.lang.String recoveredValue68 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2508__u2539_();
               java.lang.String recoveredValue69 = "";
               ((com.spire.presentation.packages.sprhfr)(recoveredValue12)).spr_u25D1__u253A_((java.lang.String)(recoveredValue67), (java.lang.String)(recoveredValue69), (java.lang.String)(recoveredValue68), (java.lang.String)(recoveredValue69));
               java.lang.String recoveredValue70 = "val";
               com.spire.presentation.packages.sprhfr recoveredValue71 = ((com.spire.presentation.packages.sprhfr)(recoveredValue12)).spr_u25A1__u253B_((java.lang.String)(recoveredValue70), (java.lang.String)(recoveredValue9));
               com.spire.presentation.packages.sprhfr recoveredValue72 = recoveredValue71;
               java.lang.Object recoveredValue73 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
               boolean recoveredValue74 = ((java.lang.Object)(recoveredValue73) instanceof java.lang.String);
               if ((recoveredValue74 ? 1 : 0) == 0) {
                  java.lang.Object recoveredValue75 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                  boolean recoveredValue76 = ((java.lang.Object)(recoveredValue75) instanceof java.lang.Integer);
                  if ((recoveredValue76 ? 1 : 0) == 0) {
                     java.lang.Object recoveredValue77 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                     boolean recoveredValue78 = ((java.lang.Object)(recoveredValue77) instanceof java.lang.Float);
                     if ((recoveredValue78 ? 1 : 0) == 0) {
                        java.lang.Object recoveredValue79 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                        boolean recoveredValue80 = ((java.lang.Object)(recoveredValue79) instanceof java.lang.Boolean);
                        if ((recoveredValue80 ? 1 : 0) == 0) {
                           java.lang.Object recoveredValue81 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                           boolean recoveredValue82 = ((java.lang.Object)(recoveredValue81) instanceof com.spire.presentation.drawing.ColorFormat);
                           if ((recoveredValue82 ? 1 : 0) == 0) {
                              continue looprecoveredValue3;
                           } else {
                              java.lang.Object recoveredValue83 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                              com.spire.presentation.drawing.ColorFormat recoveredValue84 = (com.spire.presentation.drawing.ColorFormat)((java.lang.Object)(recoveredValue83));
                              java.lang.String recoveredValue85 = "clrVal";
                              com.spire.presentation.packages.sprhfr recoveredValue86 = ((com.spire.presentation.packages.sprhfr)(recoveredValue72)).spr_u25A1__u253B_((java.lang.String)(recoveredValue85), (java.lang.String)(recoveredValue9));
                              java.lang.String recoveredValue87 = com.spire.presentation.packages.sprenz.spr_u2020_;
                              com.spire.presentation.packages.sprhfr recoveredValue88 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue84)).spr_u21C7__u2557_((com.spire.presentation.packages.sprhfr)(recoveredValue86), (java.lang.String)(null), (java.lang.String)(recoveredValue87), (boolean)(((1 & 1) != 0)));
                              continue looprecoveredValue3;
                           }
                        } else {
                           java.lang.String recoveredValue89 = "boolVal";
                           com.spire.presentation.packages.sprhfr recoveredValue90 = ((com.spire.presentation.packages.sprhfr)(recoveredValue72)).spr_u25A1__u253B_((java.lang.String)(recoveredValue89), (java.lang.String)(recoveredValue9));
                           java.lang.String recoveredValue91 = "val";
                           java.lang.String recoveredValue92 = "";
                           java.lang.Object recoveredValue93 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                           java.lang.Boolean recoveredValue94 = (java.lang.Boolean)((java.lang.Object)(recoveredValue93));
                           boolean recoveredValue95 = ((java.lang.Boolean)(recoveredValue94)).booleanValue();
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue90)).spr_u215B__u253B_((java.lang.String)(recoveredValue91), (java.lang.String)(recoveredValue92), (boolean)(recoveredValue95));
                           continue looprecoveredValue3;
                        }
                     } else {
                        java.lang.String recoveredValue96 = "fltVal";
                        com.spire.presentation.packages.sprhfr recoveredValue97 = ((com.spire.presentation.packages.sprhfr)(recoveredValue72)).spr_u25A1__u253B_((java.lang.String)(recoveredValue96), (java.lang.String)(recoveredValue9));
                        java.lang.String recoveredValue98 = "val";
                        java.lang.Object recoveredValue99 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                        java.lang.Float recoveredValue100 = (java.lang.Float)((java.lang.Object)(recoveredValue99));
                        java.lang.String recoveredValue101 = ((java.lang.Float)(recoveredValue100)).toString();
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue97)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue98), (java.lang.String)(recoveredValue101));
                        continue looprecoveredValue3;
                     }
                  } else {
                     java.lang.String recoveredValue102 = "intVal";
                     com.spire.presentation.packages.sprhfr recoveredValue103 = ((com.spire.presentation.packages.sprhfr)(recoveredValue72)).spr_u25A1__u253B_((java.lang.String)(recoveredValue102), (java.lang.String)(recoveredValue9));
                     java.lang.String recoveredValue104 = "val";
                     java.lang.String recoveredValue105 = "";
                     java.lang.Object recoveredValue106 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                     java.lang.Integer recoveredValue107 = (java.lang.Integer)((java.lang.Object)(recoveredValue106));
                     int recoveredValue108 = ((java.lang.Integer)(recoveredValue107)).intValue();
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue103)).spr_u3027__u253B_((java.lang.String)(recoveredValue104), (java.lang.String)(recoveredValue105), (int)(recoveredValue108));
                     continue looprecoveredValue3;
                  }
               } else {
                  java.lang.String recoveredValue109 = "strVal";
                  com.spire.presentation.packages.sprhfr recoveredValue110 = ((com.spire.presentation.packages.sprhfr)(recoveredValue72)).spr_u25A1__u253B_((java.lang.String)(recoveredValue109), (java.lang.String)(recoveredValue9));
                  java.lang.String recoveredValue111 = "val";
                  java.lang.Object recoveredValue112 = ((com.spire.presentation.packages.spribr)(recoveredValue7)).spr_u2540_();
                  java.lang.String recoveredValue113 = (java.lang.String)((java.lang.Object)(recoveredValue112));
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue110)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue111), (java.lang.String)(recoveredValue113));
                  continue looprecoveredValue3;
               }
            }
         }
      }
   }

   public void spr_u250B__u253A_/* $VF was: spr┋┺ */(spribr spribr) {
      this.spr_u201D_.remove(spribr);
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      if (sprhfr != null) {
         int a;
         for (int l = a = 0; l < sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l = ++a) {
            if (sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(a) instanceof sprhfr) {
               sprhfr ax;
               String s = (ax = (sprhfr)sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(a)).spr_u258B__u253B_/* $VF was: spr▋┻ */("tm", "");
               float f = "indefinite".equals(s) ? Float.NaN : ax.spr_u2511__u253B_/* $VF was: spr┑┻ */("tm", "", 0.0F);
               String axx = ax.spr_u258A__u253B_/* $VF was: spr▊┻ */("fmla", "", "");
               sprhfr sprhfrxx = ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("val", sprenz.spr_u201C_);
               String[] astring1 = new String[5];
               boolean flag = true;
               astring1[0] = "strVal";
               astring1[1] = "intVal";
               astring1[2] = "fltVal";
               astring1[3] = "clrVal";
               astring1[4] = "boolVal";
               String[] astring = astring1;

               int axxx;
               for (int k = axxx = 0; k < astring.length; k = ++axxx) {
                  sprhfr axxxx;
                  if ((axxxx = sprhfrxx.spr_u2120__u253A_/* $VF was: spr℠┺ */(astring[axxx], sprenz.spr_u201C_)) != null) {
                     switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(astring[axxx])) {
                        case 0:

                           this.spr_u2501__u2539_/* $VF was: spr━┹ */(new spribr(f, axxxx.spr_u251B__u253B_/* $VF was: spr┛┻ */("val"), axx));
                           break;
                        case 1:
                           this.spr_u2501__u2539_/* $VF was: spr━┹ */(new spribr(f, axxxx.spr_u251F__u253B_/* $VF was: spr┟┻ */("val", "", 0), axx));
                           break;
                        case 2:
                           this.spr_u2501__u2539_/* $VF was: spr━┹ */(
                              new spribr(
                                 f, sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(axxxx.spr_u251B__u253B_/* $VF was: spr┛┻ */("val"), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()), axx
                              )
                           );
                           break;
                        case 3:
                           this.spr_u2501__u2539_/* $VF was: spr━┹ */(new spribr(f, axxxx.spr_u00AE__u253C_/* $VF was: spr®┼ */("val", "", false), axx));
                           break;
                        case 4:
                           ColorFormat colorformat = null;

                           label50: {
                              try {
                                 colorformat = new ColorFormat(null);
                              } catch (Exception exception) {
                                 exception.printStackTrace();
                                 break label50;
                              }

                           }

                           colorformat.spr_u252A__u2547_/* $VF was: spr┪╇ */(axxxx, false);
                           this.spr_u2501__u2539_/* $VF was: spr━┹ */(new spribr(f, colorformat, axx));
                     }
                  }
               }
            }
         }
      }
   }

   public int getCount() {
      return this.spr_u201D_.size();
   }
}
