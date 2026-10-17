package com.spire.presentation.packages;

import java.lang.reflect.Field;

public final class sprnyp implements sprvaa {
   private final sprnga spr_u2020_;
   private final sprjjq spr_u2026_;
   private final sprzyp spr_u203C_;
   private final sprxaq spr_u201D_;
   private final sprkfq spr_u2031_ = sprkfq.spr_u232C__u2527_/* $VF was: spr⌬┧ */();

   public boolean spr_u222E__u2531_/* $VF was: spr∮┱ */(Field field, boolean i) {
      return spr_u251F__u2532_/* $VF was: spr┟┲ */(field, (boolean)i, this.spr_u203C_);
   }

   public sprnyp(sprjjq sprjjq, sprnga sprnga, sprzyp sprzyp, sprxaq sprxaq) {
      this.spr_u2026_ = sprjjq;
      this.spr_u2020_ = sprnga;
      this.spr_u203C_ = sprzyp;
      this.spr_u201D_ = sprxaq;
   }

   public static boolean spr_u251F__u2532_/* $VF was: spr┟┲ */(Field field, boolean i, sprzyp sprzyp) {
      return !sprzyp.spr_u215A__u2532_/* $VF was: spr⅚┲ */(field.getType(), (boolean)i) && !sprzyp.spr_u222E__u2531_/* $VF was: spr∮┱ */(field, (boolean)i);
   }

   @Override
   public <T> sprhfq<T> spr_u2327__u00AE_/* $VF was: spr⌧® */(sprxdq sprxdq, sprwiq<T> sprwiq) {
      Class oclass = sprwiq.spr_u253B__u2530_/* $VF was: spr┻┰ */();
      if (!Object.class.isAssignableFrom(oclass)) {
         return null;
      }

      sprbda sprbda = this.spr_u2026_.spr_u252E__u2532_/* $VF was: spr┮┲ */(sprwiq);
      return new sprwyp<>(sprbda, this.spr_u2582__u2532_/* $VF was: spr▂┲ */(sprxdq, sprwiq, oclass));
   }

   private java.util.Map<java.lang.String, com.spire.presentation.packages.spraiq> spr_u2582__u2532_(com.spire.presentation.packages.sprxdq arg0, com.spire.presentation.packages.sprwiq<?> arg1, java.lang.Class<?> arg2) {
      java.util.LinkedHashMap recoveredValue1 = new java.util.LinkedHashMap();
      java.util.LinkedHashMap recoveredValue2 = recoveredValue1;
      boolean recoveredValue3 = ((java.lang.Class)(arg2)).isInterface();
      if (!((recoveredValue3 ? 1 : 0) == 0)) {
         return (java.util.Map<java.lang.String, com.spire.presentation.packages.spraiq>)((java.util.Map)(recoveredValue2));
      }
      java.lang.reflect.Type recoveredValue4 = ((com.spire.presentation.packages.sprwiq)(arg1)).spr_u2583_();
      java.lang.reflect.Type recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprwiq recoveredValue6 = (com.spire.presentation.packages.sprwiq)(arg1);
      java.lang.Class recoveredValue7 = (java.lang.Class)(arg2);
      java.lang.Class recoveredValue8 = (java.lang.Class)(arg2);
      looprecoveredValue9: while (true) {
         java.lang.Class recoveredValue10 = java.lang.Object.class;
         if (((java.lang.Object)(recoveredValue8)) == ((java.lang.Object)(recoveredValue10))) {
            return (java.util.Map<java.lang.String, com.spire.presentation.packages.spraiq>)((java.util.Map)(recoveredValue2));
         } else {
            java.lang.reflect.Field[] recoveredValue11 = ((java.lang.Class)(recoveredValue7)).getDeclaredFields();
            java.lang.reflect.Field[] recoveredValue12 = recoveredValue11;
            int recoveredValue13 = recoveredValue11.length;
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = 0;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(0);
            looprecoveredValue18: while (true) {
               if (recoveredValue17 >= recoveredValue14) {
                  java.lang.reflect.Type recoveredValue19 = ((com.spire.presentation.packages.sprwiq)(recoveredValue6)).spr_u2583_();
                  java.lang.reflect.Type recoveredValue20 = ((java.lang.Class)(recoveredValue7)).getGenericSuperclass();
                  java.lang.reflect.Type recoveredValue21 = com.spire.presentation.packages.spryiq.spr_u2528__u2532_((java.lang.reflect.Type)(recoveredValue19), (java.lang.Class)(recoveredValue7), (java.lang.reflect.Type)(recoveredValue20));
                  com.spire.presentation.packages.sprwiq recoveredValue22 = com.spire.presentation.packages.sprwiq.spr_u2501__u2530_((java.lang.reflect.Type)(recoveredValue21));
                  com.spire.presentation.packages.sprwiq recoveredValue23 = recoveredValue22;
                  java.lang.Class recoveredValue24 = ((com.spire.presentation.packages.sprwiq)(recoveredValue22)).spr_u253B__u2530_();
                  java.lang.Class recoveredValue25 = recoveredValue24;
                  com.spire.presentation.packages.sprwiq recoveredValue26 = (com.spire.presentation.packages.sprwiq)(recoveredValue23);
                  java.lang.Class recoveredValue27 = (java.lang.Class)(recoveredValue25);
                  java.lang.Class recoveredValue28 = (java.lang.Class)(recoveredValue24);
                  recoveredValue6 = recoveredValue26;
                  recoveredValue7 = recoveredValue27;
                  recoveredValue8 = recoveredValue28;
                  continue looprecoveredValue9;
               } else {
                  java.lang.reflect.Field recoveredValue29 = recoveredValue12[recoveredValue16];
                  java.lang.reflect.Field recoveredValue30 = recoveredValue29;
                  boolean recoveredValue31 = ((com.spire.presentation.packages.sprnyp)(this)).spr_u222E__u2531_((java.lang.reflect.Field)(recoveredValue30), (boolean)(((1 & 1) != 0)));
                  boolean recoveredValue32 = recoveredValue31;
                  boolean recoveredValue33 = ((com.spire.presentation.packages.sprnyp)(this)).spr_u222E__u2531_((java.lang.reflect.Field)(recoveredValue29), (boolean)(((0 & 1) != 0)));
                  boolean recoveredValue34 = recoveredValue33;
                  if ((recoveredValue32 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprkfq recoveredValue35 = ((com.spire.presentation.packages.sprnyp)(this)).spr_u2031_;
                     ((com.spire.presentation.packages.sprkfq)(recoveredValue35)).spr_u322B__u20E1__u2532_((java.lang.reflect.AccessibleObject)(recoveredValue30));
                     java.lang.reflect.Type recoveredValue36 = ((com.spire.presentation.packages.sprwiq)(recoveredValue6)).spr_u2583_();
                     java.lang.reflect.Type recoveredValue37 = ((java.lang.reflect.Field)(recoveredValue30)).getGenericType();
                     java.lang.reflect.Type recoveredValue38 = com.spire.presentation.packages.spryiq.spr_u2528__u2532_((java.lang.reflect.Type)(recoveredValue36), (java.lang.Class)(recoveredValue7), (java.lang.reflect.Type)(recoveredValue37));
                     java.lang.reflect.Type recoveredValue39 = recoveredValue38;
                     java.util.List recoveredValue40 = this.spr_u257B__u2532_((java.lang.reflect.Field)(recoveredValue30));
                     java.util.List recoveredValue41 = recoveredValue40;
                     java.lang.Object recoveredValue42 = null;
                     int recoveredValue43 = 0;
                     int recoveredValue44 = ((java.util.List)(recoveredValue41)).size();
                     int recoveredValue45 = recoveredValue44;
                     int recoveredValue46 = (int)((recoveredValue32 ? 1 : 0));
                     com.spire.presentation.packages.spraiq recoveredValue47 = (com.spire.presentation.packages.spraiq)((com.spire.presentation.packages.spraiq)(recoveredValue42));
                     int recoveredValue48 = (int)(recoveredValue43);
                     int recoveredValue49 = (int)(recoveredValue43);
                     looprecoveredValue50: while (true) {
                        if (recoveredValue49 >= recoveredValue45) {
                           if (!(recoveredValue47 == null)) {
                              java.lang.IllegalArgumentException recoveredValue61 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).append((java.lang.Object)(recoveredValue5))))).append((java.lang.String)((com.spire.presentation.packages.sprvod.spr_u2156__u201C_((java.lang.String)(("tp1w8u&q'49a8`=d8qt^\u0007[\u001a42}1x0gtz5y1pt"))))))))).append((java.lang.String)((((com.spire.presentation.packages.spraiq)(recoveredValue47)).spr_u2031_)))))).toString())));
                              throw recoveredValue61;
                           }
                           int recoveredValue62 = recoveredValue16 + (1);
                           int recoveredValue63 = (int)(recoveredValue62);
                           int recoveredValue64 = (int)(recoveredValue62);
                           recoveredValue16 = recoveredValue63;
                           recoveredValue17 = recoveredValue64;
                           continue looprecoveredValue18;
                        } else {
                           java.lang.Object recoveredValue65 = ((java.util.List)(recoveredValue41)).get((int)(recoveredValue48));
                           java.lang.String recoveredValue66 = (java.lang.String)((java.lang.Object)(recoveredValue65));
                           java.lang.String recoveredValue67 = recoveredValue66;
                           if (recoveredValue48 == 0) {
                              com.spire.presentation.packages.sprwiq recoveredValue68 = com.spire.presentation.packages.sprwiq.spr_u2501__u2530_((java.lang.reflect.Type)(recoveredValue39));
                              com.spire.presentation.packages.spraiq recoveredValue69 = this.spr_u21C7__u2531_((com.spire.presentation.packages.sprxdq)(arg0), (java.lang.reflect.Field)(recoveredValue30), (java.lang.String)(recoveredValue67), (com.spire.presentation.packages.sprwiq<?>)(recoveredValue68), (boolean)(((recoveredValue46 & 1) != 0)), (boolean)(recoveredValue34));
                              com.spire.presentation.packages.spraiq recoveredValue70 = recoveredValue69;
                              java.lang.Object recoveredValue71 = ((java.util.Map)(recoveredValue2)).put((java.lang.Object)(recoveredValue67), (java.lang.Object)(recoveredValue70));
                              com.spire.presentation.packages.spraiq recoveredValue72 = (com.spire.presentation.packages.spraiq)((java.lang.Object)(recoveredValue71));
                              com.spire.presentation.packages.spraiq recoveredValue73 = recoveredValue72;
                              if (recoveredValue47 != null) {
                                 int recoveredValue74 = recoveredValue48 + (1);
                                 int recoveredValue75 = (int)(recoveredValue46);
                                 com.spire.presentation.packages.spraiq recoveredValue76 = (com.spire.presentation.packages.spraiq)(recoveredValue47);
                                 int recoveredValue77 = (int)(recoveredValue74);
                                 int recoveredValue78 = (int)(recoveredValue74);
                                 recoveredValue46 = recoveredValue75;
                                 recoveredValue47 = recoveredValue76;
                                 recoveredValue48 = recoveredValue77;
                                 recoveredValue49 = recoveredValue78;
                                 continue looprecoveredValue50;
                              } else {
                                 com.spire.presentation.packages.spraiq recoveredValue79 = recoveredValue73;
                                 int recoveredValue80 = recoveredValue48 + (1);
                                 int recoveredValue81 = (int)(recoveredValue46);
                                 com.spire.presentation.packages.spraiq recoveredValue82 = (com.spire.presentation.packages.spraiq)(recoveredValue79);
                                 int recoveredValue83 = (int)(recoveredValue80);
                                 int recoveredValue84 = (int)(recoveredValue80);
                                 recoveredValue46 = recoveredValue81;
                                 recoveredValue47 = recoveredValue82;
                                 recoveredValue48 = recoveredValue83;
                                 recoveredValue49 = recoveredValue84;
                                 continue looprecoveredValue50;
                              }
                           } else {
                              int recoveredValue85 = 0;
                              com.spire.presentation.packages.sprwiq recoveredValue86 = com.spire.presentation.packages.sprwiq.spr_u2501__u2530_((java.lang.reflect.Type)(recoveredValue39));
                              com.spire.presentation.packages.spraiq recoveredValue87 = this.spr_u21C7__u2531_((com.spire.presentation.packages.sprxdq)(arg0), (java.lang.reflect.Field)(recoveredValue30), (java.lang.String)(recoveredValue67), (com.spire.presentation.packages.sprwiq<?>)(recoveredValue86), (boolean)(((recoveredValue85 & 1) != 0)), (boolean)(recoveredValue34));
                              com.spire.presentation.packages.spraiq recoveredValue88 = recoveredValue87;
                              java.lang.Object recoveredValue89 = ((java.util.Map)(recoveredValue2)).put((java.lang.Object)(recoveredValue67), (java.lang.Object)(recoveredValue88));
                              com.spire.presentation.packages.spraiq recoveredValue90 = (com.spire.presentation.packages.spraiq)((java.lang.Object)(recoveredValue89));
                              com.spire.presentation.packages.spraiq recoveredValue91 = recoveredValue90;
                              if (recoveredValue47 != null) {
                                 int recoveredValue92 = recoveredValue48 + (1);
                                 int recoveredValue93 = (int)(recoveredValue85);
                                 com.spire.presentation.packages.spraiq recoveredValue94 = (com.spire.presentation.packages.spraiq)(recoveredValue47);
                                 int recoveredValue95 = (int)(recoveredValue92);
                                 int recoveredValue96 = (int)(recoveredValue92);
                                 recoveredValue46 = recoveredValue93;
                                 recoveredValue47 = recoveredValue94;
                                 recoveredValue48 = recoveredValue95;
                                 recoveredValue49 = recoveredValue96;
                                 continue looprecoveredValue50;
                              } else {
                                 com.spire.presentation.packages.spraiq recoveredValue97 = recoveredValue91;
                                 int recoveredValue98 = recoveredValue48 + (1);
                                 int recoveredValue99 = (int)(recoveredValue85);
                                 com.spire.presentation.packages.spraiq recoveredValue100 = (com.spire.presentation.packages.spraiq)(recoveredValue97);
                                 int recoveredValue101 = (int)(recoveredValue98);
                                 int recoveredValue102 = (int)(recoveredValue98);
                                 recoveredValue46 = recoveredValue99;
                                 recoveredValue47 = recoveredValue100;
                                 recoveredValue48 = recoveredValue101;
                                 recoveredValue49 = recoveredValue102;
                                 continue looprecoveredValue50;
                              }
                           }
                        }
                     }
                  } else {
                     if ((recoveredValue34 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprkfq recoveredValue103 = ((com.spire.presentation.packages.sprnyp)(this)).spr_u2031_;
                        ((com.spire.presentation.packages.sprkfq)(recoveredValue103)).spr_u322B__u20E1__u2532_((java.lang.reflect.AccessibleObject)(recoveredValue30));
                        java.lang.reflect.Type recoveredValue104 = ((com.spire.presentation.packages.sprwiq)(recoveredValue6)).spr_u2583_();
                        java.lang.reflect.Type recoveredValue105 = ((java.lang.reflect.Field)(recoveredValue30)).getGenericType();
                        java.lang.reflect.Type recoveredValue106 = com.spire.presentation.packages.spryiq.spr_u2528__u2532_((java.lang.reflect.Type)(recoveredValue104), (java.lang.Class)(recoveredValue7), (java.lang.reflect.Type)(recoveredValue105));
                        java.lang.reflect.Type recoveredValue107 = recoveredValue106;
                        java.util.List recoveredValue108 = this.spr_u257B__u2532_((java.lang.reflect.Field)(recoveredValue30));
                        java.util.List recoveredValue109 = recoveredValue108;
                        java.lang.Object recoveredValue110 = null;
                        int recoveredValue111 = 0;
                        int recoveredValue112 = ((java.util.List)(recoveredValue109)).size();
                        int recoveredValue113 = recoveredValue112;
                        int recoveredValue114 = (int)((recoveredValue32 ? 1 : 0));
                        com.spire.presentation.packages.spraiq recoveredValue115 = (com.spire.presentation.packages.spraiq)((com.spire.presentation.packages.spraiq)(recoveredValue110));
                        int recoveredValue116 = (int)(recoveredValue111);
                        int recoveredValue117 = (int)(recoveredValue111);
                        looprecoveredValue118: while (true) {
                           if (recoveredValue117 >= recoveredValue113) {
                              if (!(recoveredValue115 == null)) {
                                 java.lang.IllegalArgumentException recoveredValue129 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).append((java.lang.Object)(recoveredValue5))))).append((java.lang.String)((com.spire.presentation.packages.sprvod.spr_u2156__u201C_((java.lang.String)(("tp1w8u&q'49a8`=d8qt^\u0007[\u001a42}1x0gtz5y1pt"))))))))).append((java.lang.String)((((com.spire.presentation.packages.spraiq)(recoveredValue115)).spr_u2031_)))))).toString())));
                                 throw recoveredValue129;
                              }
                              int recoveredValue130 = recoveredValue16 + (1);
                              int recoveredValue131 = (int)(recoveredValue130);
                              int recoveredValue132 = (int)(recoveredValue130);
                              recoveredValue16 = recoveredValue131;
                              recoveredValue17 = recoveredValue132;
                              continue looprecoveredValue18;
                           } else {
                              java.lang.Object recoveredValue133 = ((java.util.List)(recoveredValue109)).get((int)(recoveredValue116));
                              java.lang.String recoveredValue134 = (java.lang.String)((java.lang.Object)(recoveredValue133));
                              java.lang.String recoveredValue135 = recoveredValue134;
                              if (recoveredValue116 == 0) {
                                 com.spire.presentation.packages.sprwiq recoveredValue136 = com.spire.presentation.packages.sprwiq.spr_u2501__u2530_((java.lang.reflect.Type)(recoveredValue107));
                                 com.spire.presentation.packages.spraiq recoveredValue137 = this.spr_u21C7__u2531_((com.spire.presentation.packages.sprxdq)(arg0), (java.lang.reflect.Field)(recoveredValue30), (java.lang.String)(recoveredValue135), (com.spire.presentation.packages.sprwiq<?>)(recoveredValue136), (boolean)(((recoveredValue114 & 1) != 0)), (boolean)(recoveredValue34));
                                 com.spire.presentation.packages.spraiq recoveredValue138 = recoveredValue137;
                                 java.lang.Object recoveredValue139 = ((java.util.Map)(recoveredValue2)).put((java.lang.Object)(recoveredValue135), (java.lang.Object)(recoveredValue138));
                                 com.spire.presentation.packages.spraiq recoveredValue140 = (com.spire.presentation.packages.spraiq)((java.lang.Object)(recoveredValue139));
                                 com.spire.presentation.packages.spraiq recoveredValue141 = recoveredValue140;
                                 if (recoveredValue115 != null) {
                                    int recoveredValue142 = recoveredValue116 + (1);
                                    int recoveredValue143 = (int)(recoveredValue114);
                                    com.spire.presentation.packages.spraiq recoveredValue144 = (com.spire.presentation.packages.spraiq)(recoveredValue115);
                                    int recoveredValue145 = (int)(recoveredValue142);
                                    int recoveredValue146 = (int)(recoveredValue142);
                                    recoveredValue114 = recoveredValue143;
                                    recoveredValue115 = recoveredValue144;
                                    recoveredValue116 = recoveredValue145;
                                    recoveredValue117 = recoveredValue146;
                                    continue looprecoveredValue118;
                                 } else {
                                    com.spire.presentation.packages.spraiq recoveredValue147 = recoveredValue141;
                                    int recoveredValue148 = recoveredValue116 + (1);
                                    int recoveredValue149 = (int)(recoveredValue114);
                                    com.spire.presentation.packages.spraiq recoveredValue150 = (com.spire.presentation.packages.spraiq)(recoveredValue147);
                                    int recoveredValue151 = (int)(recoveredValue148);
                                    int recoveredValue152 = (int)(recoveredValue148);
                                    recoveredValue114 = recoveredValue149;
                                    recoveredValue115 = recoveredValue150;
                                    recoveredValue116 = recoveredValue151;
                                    recoveredValue117 = recoveredValue152;
                                    continue looprecoveredValue118;
                                 }
                              } else {
                                 int recoveredValue153 = 0;
                                 com.spire.presentation.packages.sprwiq recoveredValue154 = com.spire.presentation.packages.sprwiq.spr_u2501__u2530_((java.lang.reflect.Type)(recoveredValue107));
                                 com.spire.presentation.packages.spraiq recoveredValue155 = this.spr_u21C7__u2531_((com.spire.presentation.packages.sprxdq)(arg0), (java.lang.reflect.Field)(recoveredValue30), (java.lang.String)(recoveredValue135), (com.spire.presentation.packages.sprwiq<?>)(recoveredValue154), (boolean)(((recoveredValue153 & 1) != 0)), (boolean)(recoveredValue34));
                                 com.spire.presentation.packages.spraiq recoveredValue156 = recoveredValue155;
                                 java.lang.Object recoveredValue157 = ((java.util.Map)(recoveredValue2)).put((java.lang.Object)(recoveredValue135), (java.lang.Object)(recoveredValue156));
                                 com.spire.presentation.packages.spraiq recoveredValue158 = (com.spire.presentation.packages.spraiq)((java.lang.Object)(recoveredValue157));
                                 com.spire.presentation.packages.spraiq recoveredValue159 = recoveredValue158;
                                 if (recoveredValue115 != null) {
                                    int recoveredValue160 = recoveredValue116 + (1);
                                    int recoveredValue161 = (int)(recoveredValue153);
                                    com.spire.presentation.packages.spraiq recoveredValue162 = (com.spire.presentation.packages.spraiq)(recoveredValue115);
                                    int recoveredValue163 = (int)(recoveredValue160);
                                    int recoveredValue164 = (int)(recoveredValue160);
                                    recoveredValue114 = recoveredValue161;
                                    recoveredValue115 = recoveredValue162;
                                    recoveredValue116 = recoveredValue163;
                                    recoveredValue117 = recoveredValue164;
                                    continue looprecoveredValue118;
                                 } else {
                                    com.spire.presentation.packages.spraiq recoveredValue165 = recoveredValue159;
                                    int recoveredValue166 = recoveredValue116 + (1);
                                    int recoveredValue167 = (int)(recoveredValue153);
                                    com.spire.presentation.packages.spraiq recoveredValue168 = (com.spire.presentation.packages.spraiq)(recoveredValue165);
                                    int recoveredValue169 = (int)(recoveredValue166);
                                    int recoveredValue170 = (int)(recoveredValue166);
                                    recoveredValue114 = recoveredValue167;
                                    recoveredValue115 = recoveredValue168;
                                    recoveredValue116 = recoveredValue169;
                                    recoveredValue117 = recoveredValue170;
                                    continue looprecoveredValue118;
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue171 = recoveredValue16 + (1);
                        int recoveredValue172 = (int)(recoveredValue171);
                        int recoveredValue173 = (int)(recoveredValue171);
                        recoveredValue16 = recoveredValue172;
                        recoveredValue17 = recoveredValue173;
                        continue looprecoveredValue18;
                     }
                  }
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.spraiq spr_u21C7__u2531_(com.spire.presentation.packages.sprxdq arg0, java.lang.reflect.Field arg1, java.lang.String arg2, com.spire.presentation.packages.sprwiq<?> arg3, boolean arg4, boolean arg5) {
      java.lang.Class recoveredValue0 = ((com.spire.presentation.packages.sprwiq)(arg3)).spr_u253B__u2530_();
      boolean recoveredValue1 = com.spire.presentation.packages.spragq.spr_u2020__u2531_((java.lang.reflect.Type)(recoveredValue0));
      boolean recoveredValue2 = recoveredValue1;
      java.lang.Class recoveredValue3 = com.spire.presentation.packages.sprbia.class;
      java.lang.annotation.Annotation recoveredValue4 = ((java.lang.reflect.Field)(arg1)).getAnnotation((java.lang.Class)(recoveredValue3));
      com.spire.presentation.packages.sprbia recoveredValue5 = (com.spire.presentation.packages.sprbia)((java.lang.Object)(recoveredValue4));
      com.spire.presentation.packages.sprbia recoveredValue6 = recoveredValue5;
      java.lang.Object recoveredValue7 = null;
      if (recoveredValue6 == null) {
         if (recoveredValue7 == null) {
            int recoveredValue8 = 0;
            if (recoveredValue7 != null) {
               java.lang.Object recoveredValue9 = recoveredValue7;
               com.spire.presentation.packages.sprmaq recoveredValue11 = new com.spire.presentation.packages.sprmaq((com.spire.presentation.packages.sprnyp)(this), (java.lang.String)(arg2), (boolean)(arg4), (boolean)(arg5), (java.lang.reflect.Field)(arg1), (boolean)(((recoveredValue8 & 1) != 0)), (com.spire.presentation.packages.sprhfq)((com.spire.presentation.packages.sprhfq)(recoveredValue9)), (com.spire.presentation.packages.sprxdq)(arg0), (com.spire.presentation.packages.sprwiq)(arg3), (boolean)(recoveredValue2));
               return (com.spire.presentation.packages.spraiq)(recoveredValue11);
            } else {
               com.spire.presentation.packages.sprhfq recoveredValue12 = ((com.spire.presentation.packages.sprxdq)(arg0)).spr_u2013__u2530_((com.spire.presentation.packages.sprwiq)(arg3));
               com.spire.presentation.packages.sprhfq recoveredValue13 = recoveredValue12;
               com.spire.presentation.packages.sprhfq recoveredValue14 = recoveredValue13;
               com.spire.presentation.packages.sprmaq recoveredValue16 = new com.spire.presentation.packages.sprmaq((com.spire.presentation.packages.sprnyp)(this), (java.lang.String)(arg2), (boolean)(arg4), (boolean)(arg5), (java.lang.reflect.Field)(arg1), (boolean)(((recoveredValue8 & 1) != 0)), (com.spire.presentation.packages.sprhfq)(recoveredValue14), (com.spire.presentation.packages.sprxdq)(arg0), (com.spire.presentation.packages.sprwiq)(arg3), (boolean)(recoveredValue2));
               return (com.spire.presentation.packages.spraiq)(recoveredValue16);
            }
         } else {
            int recoveredValue17 = 1;
            if (recoveredValue7 != null) {
               java.lang.Object recoveredValue18 = recoveredValue7;
               com.spire.presentation.packages.sprmaq recoveredValue20 = new com.spire.presentation.packages.sprmaq((com.spire.presentation.packages.sprnyp)(this), (java.lang.String)(arg2), (boolean)(arg4), (boolean)(arg5), (java.lang.reflect.Field)(arg1), (boolean)(((recoveredValue17 & 1) != 0)), (com.spire.presentation.packages.sprhfq)((com.spire.presentation.packages.sprhfq)(recoveredValue18)), (com.spire.presentation.packages.sprxdq)(arg0), (com.spire.presentation.packages.sprwiq)(arg3), (boolean)(recoveredValue2));
               return (com.spire.presentation.packages.spraiq)(recoveredValue20);
            } else {
               com.spire.presentation.packages.sprhfq recoveredValue21 = ((com.spire.presentation.packages.sprxdq)(arg0)).spr_u2013__u2530_((com.spire.presentation.packages.sprwiq)(arg3));
               com.spire.presentation.packages.sprhfq recoveredValue22 = recoveredValue21;
               com.spire.presentation.packages.sprhfq recoveredValue23 = recoveredValue22;
               com.spire.presentation.packages.sprmaq recoveredValue25 = new com.spire.presentation.packages.sprmaq((com.spire.presentation.packages.sprnyp)(this), (java.lang.String)(arg2), (boolean)(arg4), (boolean)(arg5), (java.lang.reflect.Field)(arg1), (boolean)(((recoveredValue17 & 1) != 0)), (com.spire.presentation.packages.sprhfq)(recoveredValue23), (com.spire.presentation.packages.sprxdq)(arg0), (com.spire.presentation.packages.sprwiq)(arg3), (boolean)(recoveredValue2));
               return (com.spire.presentation.packages.spraiq)(recoveredValue25);
            }
         }
      } else {
         com.spire.presentation.packages.sprxaq recoveredValue26 = ((com.spire.presentation.packages.sprnyp)(this)).spr_u201D_;
         com.spire.presentation.packages.sprjjq recoveredValue27 = ((com.spire.presentation.packages.sprnyp)(this)).spr_u2026_;
         com.spire.presentation.packages.sprhfq recoveredValue28 = ((com.spire.presentation.packages.sprxaq)(recoveredValue26)).spr_u258D__u2532_((com.spire.presentation.packages.sprjjq)(recoveredValue27), (com.spire.presentation.packages.sprxdq)(arg0), (com.spire.presentation.packages.sprwiq)(arg3), (com.spire.presentation.packages.sprbia)(recoveredValue6));
         com.spire.presentation.packages.sprhfq recoveredValue29 = recoveredValue28;
         if (recoveredValue29 == null) {
            int recoveredValue30 = 0;
            if (recoveredValue29 != null) {
               com.spire.presentation.packages.sprhfq recoveredValue31 = recoveredValue29;
               com.spire.presentation.packages.sprmaq recoveredValue33 = new com.spire.presentation.packages.sprmaq((com.spire.presentation.packages.sprnyp)(this), (java.lang.String)(arg2), (boolean)(arg4), (boolean)(arg5), (java.lang.reflect.Field)(arg1), (boolean)(((recoveredValue30 & 1) != 0)), (com.spire.presentation.packages.sprhfq)(recoveredValue31), (com.spire.presentation.packages.sprxdq)(arg0), (com.spire.presentation.packages.sprwiq)(arg3), (boolean)(recoveredValue2));
               return (com.spire.presentation.packages.spraiq)(recoveredValue33);
            } else {
               com.spire.presentation.packages.sprhfq recoveredValue34 = ((com.spire.presentation.packages.sprxdq)(arg0)).spr_u2013__u2530_((com.spire.presentation.packages.sprwiq)(arg3));
               com.spire.presentation.packages.sprhfq recoveredValue35 = recoveredValue34;
               com.spire.presentation.packages.sprhfq recoveredValue36 = recoveredValue35;
               com.spire.presentation.packages.sprmaq recoveredValue38 = new com.spire.presentation.packages.sprmaq((com.spire.presentation.packages.sprnyp)(this), (java.lang.String)(arg2), (boolean)(arg4), (boolean)(arg5), (java.lang.reflect.Field)(arg1), (boolean)(((recoveredValue30 & 1) != 0)), (com.spire.presentation.packages.sprhfq)(recoveredValue36), (com.spire.presentation.packages.sprxdq)(arg0), (com.spire.presentation.packages.sprwiq)(arg3), (boolean)(recoveredValue2));
               return (com.spire.presentation.packages.spraiq)(recoveredValue38);
            }
         } else {
            int recoveredValue39 = 1;
            if (recoveredValue29 != null) {
               com.spire.presentation.packages.sprhfq recoveredValue40 = recoveredValue29;
               com.spire.presentation.packages.sprmaq recoveredValue42 = new com.spire.presentation.packages.sprmaq((com.spire.presentation.packages.sprnyp)(this), (java.lang.String)(arg2), (boolean)(arg4), (boolean)(arg5), (java.lang.reflect.Field)(arg1), (boolean)(((recoveredValue39 & 1) != 0)), (com.spire.presentation.packages.sprhfq)(recoveredValue40), (com.spire.presentation.packages.sprxdq)(arg0), (com.spire.presentation.packages.sprwiq)(arg3), (boolean)(recoveredValue2));
               return (com.spire.presentation.packages.spraiq)(recoveredValue42);
            } else {
               com.spire.presentation.packages.sprhfq recoveredValue43 = ((com.spire.presentation.packages.sprxdq)(arg0)).spr_u2013__u2530_((com.spire.presentation.packages.sprwiq)(arg3));
               com.spire.presentation.packages.sprhfq recoveredValue44 = recoveredValue43;
               com.spire.presentation.packages.sprhfq recoveredValue45 = recoveredValue44;
               com.spire.presentation.packages.sprmaq recoveredValue47 = new com.spire.presentation.packages.sprmaq((com.spire.presentation.packages.sprnyp)(this), (java.lang.String)(arg2), (boolean)(arg4), (boolean)(arg5), (java.lang.reflect.Field)(arg1), (boolean)(((recoveredValue39 & 1) != 0)), (com.spire.presentation.packages.sprhfq)(recoveredValue45), (com.spire.presentation.packages.sprxdq)(arg0), (com.spire.presentation.packages.sprwiq)(arg3), (boolean)(recoveredValue2));
               return (com.spire.presentation.packages.spraiq)(recoveredValue47);
            }
         }
      }
   }

   private java.util.List<java.lang.String> spr_u257B__u2532_(java.lang.reflect.Field arg0) {
      java.lang.Class recoveredValue0 = com.spire.presentation.packages.sprdla.class;
      java.lang.annotation.Annotation recoveredValue1 = ((java.lang.reflect.Field)(arg0)).getAnnotation((java.lang.Class)(recoveredValue0));
      com.spire.presentation.packages.sprdla recoveredValue2 = (com.spire.presentation.packages.sprdla)((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprdla recoveredValue3 = recoveredValue2;
      if (!(recoveredValue2 != null)) {
         com.spire.presentation.packages.sprnga recoveredValue4 = ((com.spire.presentation.packages.sprnyp)(this)).spr_u2020_;
         java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprnga)(recoveredValue4)).spr_u258C__u00A9_((java.lang.reflect.Field)(arg0));
         java.lang.String recoveredValue6 = recoveredValue5;
         java.util.List recoveredValue7 = java.util.Collections.singletonList((java.lang.Object)(recoveredValue5));
         return (java.util.List<java.lang.String>)((java.util.List)(recoveredValue7));
      }
      java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprdla)(recoveredValue3)).spr_u2522__u00AE_();
      java.lang.String recoveredValue9 = recoveredValue8;
      java.lang.String[] recoveredValue10 = ((com.spire.presentation.packages.sprdla)(recoveredValue3)).spr_u2159__u00A9_();
      java.lang.String[] recoveredValue11 = recoveredValue10;
      int recoveredValue12 = recoveredValue10.length;
      if (!(recoveredValue12 != 0)) {
         java.util.List recoveredValue13 = java.util.Collections.singletonList((java.lang.Object)(recoveredValue9));
         return (java.util.List<java.lang.String>)((java.util.List)(recoveredValue13));
      }
      java.util.ArrayList recoveredValue17 = new java.util.ArrayList((int)((((recoveredValue11.length) + 1))));
      java.util.ArrayList recoveredValue18 = recoveredValue17;
      boolean recoveredValue19 = ((java.util.List)(recoveredValue17)).add((java.lang.Object)(recoveredValue9));
      java.lang.String[] recoveredValue20 = recoveredValue11;
      int recoveredValue21 = recoveredValue20.length;
      int recoveredValue22 = recoveredValue21;
      int recoveredValue23 = 0;
      int recoveredValue24 = (int)(recoveredValue23);
      int recoveredValue25 = (int)(0);
      looprecoveredValue26: while (true) {
         if (recoveredValue25 >= recoveredValue22) {
            return (java.util.List<java.lang.String>)((java.util.List)(recoveredValue18));
         } else {
            java.lang.String recoveredValue27 = recoveredValue20[recoveredValue24];
            java.lang.String recoveredValue28 = recoveredValue27;
            int recoveredValue29 = recoveredValue24 + (1);
            boolean recoveredValue30 = ((java.util.List)(recoveredValue18)).add((java.lang.Object)(recoveredValue28));
            int recoveredValue31 = (int)(recoveredValue29);
            int recoveredValue32 = (int)(recoveredValue29);
            recoveredValue24 = recoveredValue31;
            recoveredValue25 = recoveredValue32;
            continue looprecoveredValue26;
         }
      }
   }
}
