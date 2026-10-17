package com.spire.presentation.drawing.animation;

import com.spire.presentation.AppException;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.packages.spragr;
import com.spire.presentation.packages.spraus;
import com.spire.presentation.packages.sprbar;
import com.spire.presentation.packages.sprenz;
import com.spire.presentation.packages.sprgfr;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprhyq;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprwxq;
import java.lang.reflect.InvocationTargetException;

public class AnimationColorBehavior extends CommonBehavior {
   public ColorFormat spr_u2020_ = new ColorFormat(null);
   public AnimationColorspace spr_u2026_;
   public ColorFormat spr_u203C_ = new ColorFormat(null);
   public sprwxq spr_u201D_ = new sprwxq();
   public AnimationColorDirection spr_u2031_;

   public AnimationColorBehavior() throws Exception {
   }

   public AnimationColorspace getAnimationColorspace() {
      return this.spr_u2026_;
   }

   public ColorFormat getTo() {
      return this.spr_u203C_;
   }

   public sprwxq getBy() {
      return this.spr_u201D_;
   }

   public void setAnimationColorspace(AnimationColorspace animationcolorspace) {
      this.spr_u2026_ = animationcolorspace;
   }

   public void setTo(ColorFormat colorformat) {
      this.spr_u203C_ = colorformat;
   }

   public AnimationColorDirection getDirection() {
      return this.spr_u2031_;
   }

   public void setFrom(ColorFormat colorformat) {
      this.spr_u2020_ = colorformat;
   }

   public ColorFormat getFrom() {
      return this.spr_u2020_;
   }

   public void setDirection(AnimationColorDirection animationcolordirection) {
      this.spr_u2031_ = animationcolordirection;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u253E__u253A_(com.spire.presentation.packages.spragr[] arg0) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.lang.InstantiationException {
      com.spire.presentation.packages.sprbar recoveredValue1 = new com.spire.presentation.packages.sprbar();
      ((java.lang.Object[])(arg0))[0] = recoveredValue1;
      com.spire.presentation.packages.spragr recoveredValue2 = arg0[0];
      com.spire.presentation.packages.sprbar recoveredValue3 = (com.spire.presentation.packages.sprbar)((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprbar recoveredValue4 = recoveredValue3;
      com.spire.presentation.drawing.animation.AnimationColorspace recoveredValue5 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u2026_;
      int recoveredValue6 = ((com.spire.presentation.drawing.animation.AnimationColorspace)(recoveredValue5)).getValue();
      com.spire.presentation.packages.sprhyq recoveredValue7 = com.spire.presentation.packages.sprhyq.spr_u2046__u253A_((int)(recoveredValue6));
      ((com.spire.presentation.packages.sprbar)(recoveredValue3)).spr_u2026_ = recoveredValue7;
      com.spire.presentation.drawing.ColorFormat recoveredValue8 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u2020_;
      com.spire.presentation.packages.sprgfr recoveredValue9 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue8)).spr_u2522__u2547_();
      com.spire.presentation.packages.sprgfr recoveredValue10 = com.spire.presentation.packages.sprgfr.spr_u2018_;
      if (((java.lang.Object)(recoveredValue9)) != ((java.lang.Object)(recoveredValue10))) {
         com.spire.presentation.drawing.ColorFormat recoveredValue11 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u2020_;
         ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201D_ = recoveredValue11;
         com.spire.presentation.drawing.ColorFormat recoveredValue12 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u203C_;
         com.spire.presentation.packages.sprgfr recoveredValue13 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue12)).spr_u2522__u2547_();
         com.spire.presentation.packages.sprgfr recoveredValue14 = com.spire.presentation.packages.sprgfr.spr_u2018_;
         if (((java.lang.Object)(recoveredValue13)) != ((java.lang.Object)(recoveredValue14))) {
            com.spire.presentation.drawing.ColorFormat recoveredValue15 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u203C_;
            ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2018_ = recoveredValue15;
            com.spire.presentation.drawing.animation.AnimationColorDirection recoveredValue16 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u2031_;
            int recoveredValue17 = ((com.spire.presentation.drawing.animation.AnimationColorDirection)(recoveredValue16)).getValue();
            long recoveredValue18 = (long)(recoveredValue17);
            com.spire.presentation.packages.spraus recoveredValue19 = com.spire.presentation.packages.spraus.spr_u2156__u2557_((long)(recoveredValue18));
            ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2031_ = recoveredValue19;
            com.spire.presentation.packages.sprwxq recoveredValue20 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
            float recoveredValue21 = ((com.spire.presentation.packages.sprwxq)(recoveredValue20)).spr_u201D_;
            boolean recoveredValue22 = java.lang.Float.isNaN((float)(recoveredValue21));
            if ((recoveredValue22 ? 1 : 0) != 0) {
               try {
                  super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                  return;
               } catch (com.spire.presentation.AppException recoveredValue23) {
                  ((com.spire.presentation.AppException)(recoveredValue23)).printStackTrace();
                  return;
               }
            } else {
               com.spire.presentation.packages.sprwxq recoveredValue24 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
               float recoveredValue25 = ((com.spire.presentation.packages.sprwxq)(recoveredValue24)).spr_u203C_;
               boolean recoveredValue26 = java.lang.Float.isNaN((float)(recoveredValue25));
               if ((recoveredValue26 ? 1 : 0) != 0) {
                  try {
                     super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                     return;
                  } catch (com.spire.presentation.AppException recoveredValue27) {
                     ((com.spire.presentation.AppException)(recoveredValue27)).printStackTrace();
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprwxq recoveredValue28 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                  float recoveredValue29 = ((com.spire.presentation.packages.sprwxq)(recoveredValue28)).spr_u2031_;
                  boolean recoveredValue30 = java.lang.Float.isNaN((float)(recoveredValue29));
                  if ((recoveredValue30 ? 1 : 0) != 0) {
                     try {
                        super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                        return;
                     } catch (com.spire.presentation.AppException recoveredValue31) {
                        ((com.spire.presentation.AppException)(recoveredValue31)).printStackTrace();
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprhyq recoveredValue32 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2026_;
                     com.spire.presentation.packages.sprhyq recoveredValue33 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                     if (((java.lang.Object)(recoveredValue32)) == ((java.lang.Object)(recoveredValue33))) {
                        try {
                           super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                           return;
                        } catch (com.spire.presentation.AppException recoveredValue34) {
                           ((com.spire.presentation.AppException)(recoveredValue34)).printStackTrace();
                           return;
                        }
                     } else {
                        java.lang.Object recoveredValue35 = null;
                        java.lang.Object recoveredValue36 = (java.lang.Object)((java.lang.Object)(recoveredValue35));
                        com.spire.presentation.packages.sprnxy recoveredValue125;
                        tryExitrecoveredValue37: {
                  try {
                           com.spire.presentation.drawing.animation.AnimationEffect recoveredValue38 = ((com.spire.presentation.drawing.animation.CommonBehavior)(this)).spr_u2022_;
                           com.spire.presentation.collections.AnimationEffectCollection recoveredValue39 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue38)).spr_uFE3B_;
                           com.spire.presentation.drawing.animation.TimeLine recoveredValue40 = ((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue39)).spr_u2026_;
                           com.spire.presentation.ActiveSlide recoveredValue41 = ((com.spire.presentation.drawing.animation.TimeLine)(recoveredValue40)).spr_u251D__u00AE_();
                           com.spire.presentation.packages.sprnxy recoveredValue42 = ((com.spire.presentation.ActiveSlide)(recoveredValue41)).spr_u203B__u2591_();
                           com.spire.presentation.packages.sprnxy recoveredValue43 = recoveredValue42;
                           recoveredValue36 = (java.lang.Object)(recoveredValue43);
                           recoveredValue125 = (com.spire.presentation.packages.sprnxy)(recoveredValue43);
                           break tryExitrecoveredValue37;
                        } catch (java.lang.Exception recoveredValue45) {
                           java.lang.Object recoveredValue46 = recoveredValue36;
                           ((java.lang.Exception)(recoveredValue45)).printStackTrace();
                           java.lang.String recoveredValue47 = com.spire.presentation.packages.sprenz.spr_u201C_;
                           java.lang.String recoveredValue48 = recoveredValue47;
                           com.spire.presentation.packages.sprhfr recoveredValue49 = ((com.spire.presentation.packages.sprnxy)(recoveredValue46)).spr_u252F__u253B_();
                           java.lang.String recoveredValue50 = ((com.spire.presentation.packages.sprhfr)(recoveredValue49)).spr_u233E__u253B_((java.lang.String)(recoveredValue48));
                           java.lang.String recoveredValue51 = recoveredValue50;
                           java.lang.String recoveredValue52 = "by";
                           com.spire.presentation.packages.sprqwq recoveredValue53 = ((com.spire.presentation.packages.sprnxy)(recoveredValue46)).createElement((java.lang.String)(recoveredValue51), (java.lang.String)(recoveredValue52), (java.lang.String)(recoveredValue48));
                           com.spire.presentation.packages.sprhfr recoveredValue54 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue53));
                           ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_ = recoveredValue54;
                           com.spire.presentation.packages.sprhfr recoveredValue55 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue55)).spr_u2157__u253B_();
                           com.spire.presentation.packages.sprhyq recoveredValue56 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2026_;
                           com.spire.presentation.packages.sprhyq recoveredValue57 = com.spire.presentation.packages.sprhyq.spr_u203C_;
                           if (((java.lang.Object)(recoveredValue56)) != ((java.lang.Object)(recoveredValue57))) {
                              com.spire.presentation.packages.sprhfr recoveredValue58 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                              java.lang.String recoveredValue59 = "rgb";
                              com.spire.presentation.packages.sprhfr recoveredValue60 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                              java.lang.String recoveredValue61 = ((com.spire.presentation.packages.sprhfr)(recoveredValue60)).spr_u25A0__u250E_();
                              com.spire.presentation.packages.sprhfr recoveredValue62 = ((com.spire.presentation.packages.sprhfr)(recoveredValue58)).spr_u25A1__u253B_((java.lang.String)(recoveredValue59), (java.lang.String)(recoveredValue61));
                              com.spire.presentation.packages.sprhfr recoveredValue63 = recoveredValue62;
                              java.lang.String recoveredValue64 = "b";
                              java.lang.String recoveredValue65 = "g";
                              java.lang.String recoveredValue66 = "r";
                              java.lang.String recoveredValue67 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue68 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue69 = ((com.spire.presentation.packages.sprwxq)(recoveredValue68)).spr_u201D_;
                              float recoveredValue70 = (recoveredValue69 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue63)).spr_u258D__u253A_((java.lang.String)(recoveredValue66), (java.lang.String)(recoveredValue67), (float)(recoveredValue70));
                              java.lang.String recoveredValue71 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue72 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue73 = ((com.spire.presentation.packages.sprwxq)(recoveredValue72)).spr_u203C_;
                              float recoveredValue74 = (recoveredValue73 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue63)).spr_u258D__u253A_((java.lang.String)(recoveredValue65), (java.lang.String)(recoveredValue71), (float)(recoveredValue74));
                              java.lang.String recoveredValue75 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue76 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue77 = ((com.spire.presentation.packages.sprwxq)(recoveredValue76)).spr_u2031_;
                              float recoveredValue78 = (recoveredValue77 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue63)).spr_u258D__u253A_((java.lang.String)(recoveredValue64), (java.lang.String)(recoveredValue75), (float)(recoveredValue78));
                              try {
                                 super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                 return;
                              } catch (com.spire.presentation.AppException recoveredValue79) {
                                 ((com.spire.presentation.AppException)(recoveredValue79)).printStackTrace();
                                 return;
                              }
                           } else {
                              com.spire.presentation.packages.sprhfr recoveredValue80 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                              java.lang.String recoveredValue81 = "hsl";
                              com.spire.presentation.packages.sprhfr recoveredValue82 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                              java.lang.String recoveredValue83 = ((com.spire.presentation.packages.sprhfr)(recoveredValue82)).spr_u25A0__u250E_();
                              com.spire.presentation.packages.sprhfr recoveredValue84 = ((com.spire.presentation.packages.sprhfr)(recoveredValue80)).spr_u25A1__u253B_((java.lang.String)(recoveredValue81), (java.lang.String)(recoveredValue83));
                              com.spire.presentation.packages.sprhfr recoveredValue85 = recoveredValue84;
                              com.spire.presentation.packages.sprwxq recoveredValue86 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue87 = ((com.spire.presentation.packages.sprwxq)(recoveredValue86)).spr_u201D_;
                              float recoveredValue88 = (recoveredValue87 % 360.0F);
                              ((com.spire.presentation.packages.sprwxq)(recoveredValue86)).spr_u201D_ = recoveredValue88;
                              com.spire.presentation.packages.sprwxq recoveredValue89 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue90 = ((com.spire.presentation.packages.sprwxq)(recoveredValue89)).spr_u201D_;
                              int recoveredValue91 = (recoveredValue90 < 0.0F ? -1 : recoveredValue90 == 0.0F ? 0 : 1);
                              if (recoveredValue91 >= 0) {
                                 java.lang.String recoveredValue92 = "l";
                                 java.lang.String recoveredValue93 = "s";
                                 java.lang.String recoveredValue94 = "h";
                                 java.lang.String recoveredValue95 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue96 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue97 = ((com.spire.presentation.packages.sprwxq)(recoveredValue96)).spr_u201D_;
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue85)).spr_u250A__u253B_((java.lang.String)(recoveredValue94), (java.lang.String)(recoveredValue95), (float)(recoveredValue97));
                                 java.lang.String recoveredValue98 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue99 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue100 = ((com.spire.presentation.packages.sprwxq)(recoveredValue99)).spr_u203C_;
                                 float recoveredValue101 = (recoveredValue100 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue85)).spr_u258D__u253A_((java.lang.String)(recoveredValue93), (java.lang.String)(recoveredValue98), (float)(recoveredValue101));
                                 java.lang.String recoveredValue102 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue103 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue104 = ((com.spire.presentation.packages.sprwxq)(recoveredValue103)).spr_u2031_;
                                 float recoveredValue105 = (recoveredValue104 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue85)).spr_u258D__u253A_((java.lang.String)(recoveredValue92), (java.lang.String)(recoveredValue102), (float)(recoveredValue105));
                                 try {
                                    super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                    return;
                                 } catch (com.spire.presentation.AppException recoveredValue106) {
                                    ((com.spire.presentation.AppException)(recoveredValue106)).printStackTrace();
                                    return;
                                 }
                              } else {
                                 com.spire.presentation.packages.sprwxq recoveredValue107 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue108 = ((com.spire.presentation.packages.sprwxq)(recoveredValue107)).spr_u201D_;
                                 float recoveredValue109 = (recoveredValue108 + 360.0F);
                                 ((com.spire.presentation.packages.sprwxq)(recoveredValue107)).spr_u201D_ = recoveredValue109;
                                 java.lang.String recoveredValue110 = "l";
                                 java.lang.String recoveredValue111 = "s";
                                 java.lang.String recoveredValue112 = "h";
                                 java.lang.String recoveredValue113 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue114 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue115 = ((com.spire.presentation.packages.sprwxq)(recoveredValue114)).spr_u201D_;
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue85)).spr_u250A__u253B_((java.lang.String)(recoveredValue112), (java.lang.String)(recoveredValue113), (float)(recoveredValue115));
                                 java.lang.String recoveredValue116 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue117 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue118 = ((com.spire.presentation.packages.sprwxq)(recoveredValue117)).spr_u203C_;
                                 float recoveredValue119 = (recoveredValue118 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue85)).spr_u258D__u253A_((java.lang.String)(recoveredValue111), (java.lang.String)(recoveredValue116), (float)(recoveredValue119));
                                 java.lang.String recoveredValue120 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue121 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue122 = ((com.spire.presentation.packages.sprwxq)(recoveredValue121)).spr_u2031_;
                                 float recoveredValue123 = (recoveredValue122 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue85)).spr_u258D__u253A_((java.lang.String)(recoveredValue110), (java.lang.String)(recoveredValue120), (float)(recoveredValue123));
                                 try {
                                    super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                    return;
                                 } catch (com.spire.presentation.AppException recoveredValue124) {
                                    ((com.spire.presentation.AppException)(recoveredValue124)).printStackTrace();
                                    return;
                                 }
                              }
                           }
                        }
                        }
                        java.lang.String recoveredValue126 = com.spire.presentation.packages.sprenz.spr_u201C_;
                        java.lang.String recoveredValue127 = recoveredValue126;
                        com.spire.presentation.packages.sprhfr recoveredValue128 = ((com.spire.presentation.packages.sprnxy)(recoveredValue125)).spr_u252F__u253B_();
                        java.lang.String recoveredValue129 = ((com.spire.presentation.packages.sprhfr)(recoveredValue128)).spr_u233E__u253B_((java.lang.String)(recoveredValue127));
                        java.lang.String recoveredValue130 = recoveredValue129;
                        java.lang.String recoveredValue131 = "by";
                        com.spire.presentation.packages.sprqwq recoveredValue132 = ((com.spire.presentation.packages.sprnxy)(recoveredValue125)).createElement((java.lang.String)(recoveredValue130), (java.lang.String)(recoveredValue131), (java.lang.String)(recoveredValue127));
                        com.spire.presentation.packages.sprhfr recoveredValue133 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue132));
                        ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_ = recoveredValue133;
                        com.spire.presentation.packages.sprhfr recoveredValue134 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue134)).spr_u2157__u253B_();
                        com.spire.presentation.packages.sprhyq recoveredValue135 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2026_;
                        com.spire.presentation.packages.sprhyq recoveredValue136 = com.spire.presentation.packages.sprhyq.spr_u203C_;
                        if (((java.lang.Object)(recoveredValue135)) != ((java.lang.Object)(recoveredValue136))) {
                           com.spire.presentation.packages.sprhfr recoveredValue137 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           java.lang.String recoveredValue138 = "rgb";
                           com.spire.presentation.packages.sprhfr recoveredValue139 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           java.lang.String recoveredValue140 = ((com.spire.presentation.packages.sprhfr)(recoveredValue139)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue141 = ((com.spire.presentation.packages.sprhfr)(recoveredValue137)).spr_u25A1__u253B_((java.lang.String)(recoveredValue138), (java.lang.String)(recoveredValue140));
                           com.spire.presentation.packages.sprhfr recoveredValue142 = recoveredValue141;
                           java.lang.String recoveredValue143 = "b";
                           java.lang.String recoveredValue144 = "g";
                           java.lang.String recoveredValue145 = "r";
                           java.lang.String recoveredValue146 = "";
                           com.spire.presentation.packages.sprwxq recoveredValue147 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue148 = ((com.spire.presentation.packages.sprwxq)(recoveredValue147)).spr_u201D_;
                           float recoveredValue149 = (recoveredValue148 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue142)).spr_u258D__u253A_((java.lang.String)(recoveredValue145), (java.lang.String)(recoveredValue146), (float)(recoveredValue149));
                           java.lang.String recoveredValue150 = "";
                           com.spire.presentation.packages.sprwxq recoveredValue151 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue152 = ((com.spire.presentation.packages.sprwxq)(recoveredValue151)).spr_u203C_;
                           float recoveredValue153 = (recoveredValue152 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue142)).spr_u258D__u253A_((java.lang.String)(recoveredValue144), (java.lang.String)(recoveredValue150), (float)(recoveredValue153));
                           java.lang.String recoveredValue154 = "";
                           com.spire.presentation.packages.sprwxq recoveredValue155 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue156 = ((com.spire.presentation.packages.sprwxq)(recoveredValue155)).spr_u2031_;
                           float recoveredValue157 = (recoveredValue156 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue142)).spr_u258D__u253A_((java.lang.String)(recoveredValue143), (java.lang.String)(recoveredValue154), (float)(recoveredValue157));
                           try {
                              super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                              return;
                           } catch (com.spire.presentation.AppException recoveredValue158) {
                              ((com.spire.presentation.AppException)(recoveredValue158)).printStackTrace();
                              return;
                           }
                        } else {
                           com.spire.presentation.packages.sprhfr recoveredValue159 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           java.lang.String recoveredValue160 = "hsl";
                           com.spire.presentation.packages.sprhfr recoveredValue161 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           java.lang.String recoveredValue162 = ((com.spire.presentation.packages.sprhfr)(recoveredValue161)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue163 = ((com.spire.presentation.packages.sprhfr)(recoveredValue159)).spr_u25A1__u253B_((java.lang.String)(recoveredValue160), (java.lang.String)(recoveredValue162));
                           com.spire.presentation.packages.sprhfr recoveredValue164 = recoveredValue163;
                           com.spire.presentation.packages.sprwxq recoveredValue165 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue166 = ((com.spire.presentation.packages.sprwxq)(recoveredValue165)).spr_u201D_;
                           float recoveredValue167 = (recoveredValue166 % 360.0F);
                           ((com.spire.presentation.packages.sprwxq)(recoveredValue165)).spr_u201D_ = recoveredValue167;
                           com.spire.presentation.packages.sprwxq recoveredValue168 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue169 = ((com.spire.presentation.packages.sprwxq)(recoveredValue168)).spr_u201D_;
                           int recoveredValue170 = (recoveredValue169 < 0.0F ? -1 : recoveredValue169 == 0.0F ? 0 : 1);
                           if (recoveredValue170 >= 0) {
                              java.lang.String recoveredValue171 = "l";
                              java.lang.String recoveredValue172 = "s";
                              java.lang.String recoveredValue173 = "h";
                              java.lang.String recoveredValue174 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue175 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue176 = ((com.spire.presentation.packages.sprwxq)(recoveredValue175)).spr_u201D_;
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue164)).spr_u250A__u253B_((java.lang.String)(recoveredValue173), (java.lang.String)(recoveredValue174), (float)(recoveredValue176));
                              java.lang.String recoveredValue177 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue178 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue179 = ((com.spire.presentation.packages.sprwxq)(recoveredValue178)).spr_u203C_;
                              float recoveredValue180 = (recoveredValue179 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue164)).spr_u258D__u253A_((java.lang.String)(recoveredValue172), (java.lang.String)(recoveredValue177), (float)(recoveredValue180));
                              java.lang.String recoveredValue181 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue182 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue183 = ((com.spire.presentation.packages.sprwxq)(recoveredValue182)).spr_u2031_;
                              float recoveredValue184 = (recoveredValue183 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue164)).spr_u258D__u253A_((java.lang.String)(recoveredValue171), (java.lang.String)(recoveredValue181), (float)(recoveredValue184));
                              try {
                                 super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                 return;
                              } catch (com.spire.presentation.AppException recoveredValue185) {
                                 ((com.spire.presentation.AppException)(recoveredValue185)).printStackTrace();
                                 return;
                              }
                           } else {
                              com.spire.presentation.packages.sprwxq recoveredValue186 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue187 = ((com.spire.presentation.packages.sprwxq)(recoveredValue186)).spr_u201D_;
                              float recoveredValue188 = (recoveredValue187 + 360.0F);
                              ((com.spire.presentation.packages.sprwxq)(recoveredValue186)).spr_u201D_ = recoveredValue188;
                              java.lang.String recoveredValue189 = "l";
                              java.lang.String recoveredValue190 = "s";
                              java.lang.String recoveredValue191 = "h";
                              java.lang.String recoveredValue192 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue193 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue194 = ((com.spire.presentation.packages.sprwxq)(recoveredValue193)).spr_u201D_;
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue164)).spr_u250A__u253B_((java.lang.String)(recoveredValue191), (java.lang.String)(recoveredValue192), (float)(recoveredValue194));
                              java.lang.String recoveredValue195 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue196 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue197 = ((com.spire.presentation.packages.sprwxq)(recoveredValue196)).spr_u203C_;
                              float recoveredValue198 = (recoveredValue197 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue164)).spr_u258D__u253A_((java.lang.String)(recoveredValue190), (java.lang.String)(recoveredValue195), (float)(recoveredValue198));
                              java.lang.String recoveredValue199 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue200 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue201 = ((com.spire.presentation.packages.sprwxq)(recoveredValue200)).spr_u2031_;
                              float recoveredValue202 = (recoveredValue201 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue164)).spr_u258D__u253A_((java.lang.String)(recoveredValue189), (java.lang.String)(recoveredValue199), (float)(recoveredValue202));
                              try {
                                 super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                 return;
                              } catch (com.spire.presentation.AppException recoveredValue203) {
                                 ((com.spire.presentation.AppException)(recoveredValue203)).printStackTrace();
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2018_ = null;
            com.spire.presentation.drawing.animation.AnimationColorDirection recoveredValue204 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u2031_;
            int recoveredValue205 = ((com.spire.presentation.drawing.animation.AnimationColorDirection)(recoveredValue204)).getValue();
            long recoveredValue206 = (long)(recoveredValue205);
            com.spire.presentation.packages.spraus recoveredValue207 = com.spire.presentation.packages.spraus.spr_u2156__u2557_((long)(recoveredValue206));
            ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2031_ = recoveredValue207;
            com.spire.presentation.packages.sprwxq recoveredValue208 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
            float recoveredValue209 = ((com.spire.presentation.packages.sprwxq)(recoveredValue208)).spr_u201D_;
            boolean recoveredValue210 = java.lang.Float.isNaN((float)(recoveredValue209));
            if ((recoveredValue210 ? 1 : 0) != 0) {
               try {
                  super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                  return;
               } catch (com.spire.presentation.AppException recoveredValue211) {
                  ((com.spire.presentation.AppException)(recoveredValue211)).printStackTrace();
                  return;
               }
            } else {
               com.spire.presentation.packages.sprwxq recoveredValue212 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
               float recoveredValue213 = ((com.spire.presentation.packages.sprwxq)(recoveredValue212)).spr_u203C_;
               boolean recoveredValue214 = java.lang.Float.isNaN((float)(recoveredValue213));
               if ((recoveredValue214 ? 1 : 0) != 0) {
                  try {
                     super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                     return;
                  } catch (com.spire.presentation.AppException recoveredValue215) {
                     ((com.spire.presentation.AppException)(recoveredValue215)).printStackTrace();
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprwxq recoveredValue216 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                  float recoveredValue217 = ((com.spire.presentation.packages.sprwxq)(recoveredValue216)).spr_u2031_;
                  boolean recoveredValue218 = java.lang.Float.isNaN((float)(recoveredValue217));
                  if ((recoveredValue218 ? 1 : 0) != 0) {
                     try {
                        super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                        return;
                     } catch (com.spire.presentation.AppException recoveredValue219) {
                        ((com.spire.presentation.AppException)(recoveredValue219)).printStackTrace();
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprhyq recoveredValue220 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2026_;
                     com.spire.presentation.packages.sprhyq recoveredValue221 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                     if (((java.lang.Object)(recoveredValue220)) == ((java.lang.Object)(recoveredValue221))) {
                        try {
                           super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                           return;
                        } catch (com.spire.presentation.AppException recoveredValue222) {
                           ((com.spire.presentation.AppException)(recoveredValue222)).printStackTrace();
                           return;
                        }
                     } else {
                        java.lang.Object recoveredValue223 = null;
                        java.lang.Object recoveredValue224 = (java.lang.Object)((java.lang.Object)(recoveredValue223));
                        com.spire.presentation.packages.sprnxy recoveredValue313;
                        tryExitrecoveredValue225: {
                  try {
                           com.spire.presentation.drawing.animation.AnimationEffect recoveredValue226 = ((com.spire.presentation.drawing.animation.CommonBehavior)(this)).spr_u2022_;
                           com.spire.presentation.collections.AnimationEffectCollection recoveredValue227 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue226)).spr_uFE3B_;
                           com.spire.presentation.drawing.animation.TimeLine recoveredValue228 = ((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue227)).spr_u2026_;
                           com.spire.presentation.ActiveSlide recoveredValue229 = ((com.spire.presentation.drawing.animation.TimeLine)(recoveredValue228)).spr_u251D__u00AE_();
                           com.spire.presentation.packages.sprnxy recoveredValue230 = ((com.spire.presentation.ActiveSlide)(recoveredValue229)).spr_u203B__u2591_();
                           com.spire.presentation.packages.sprnxy recoveredValue231 = recoveredValue230;
                           recoveredValue224 = (java.lang.Object)(recoveredValue231);
                           recoveredValue313 = (com.spire.presentation.packages.sprnxy)(recoveredValue231);
                           break tryExitrecoveredValue225;
                        } catch (java.lang.Exception recoveredValue233) {
                           java.lang.Object recoveredValue234 = recoveredValue224;
                           ((java.lang.Exception)(recoveredValue233)).printStackTrace();
                           java.lang.String recoveredValue235 = com.spire.presentation.packages.sprenz.spr_u201C_;
                           java.lang.String recoveredValue236 = recoveredValue235;
                           com.spire.presentation.packages.sprhfr recoveredValue237 = ((com.spire.presentation.packages.sprnxy)(recoveredValue234)).spr_u252F__u253B_();
                           java.lang.String recoveredValue238 = ((com.spire.presentation.packages.sprhfr)(recoveredValue237)).spr_u233E__u253B_((java.lang.String)(recoveredValue236));
                           java.lang.String recoveredValue239 = recoveredValue238;
                           java.lang.String recoveredValue240 = "by";
                           com.spire.presentation.packages.sprqwq recoveredValue241 = ((com.spire.presentation.packages.sprnxy)(recoveredValue234)).createElement((java.lang.String)(recoveredValue239), (java.lang.String)(recoveredValue240), (java.lang.String)(recoveredValue236));
                           com.spire.presentation.packages.sprhfr recoveredValue242 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue241));
                           ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_ = recoveredValue242;
                           com.spire.presentation.packages.sprhfr recoveredValue243 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue243)).spr_u2157__u253B_();
                           com.spire.presentation.packages.sprhyq recoveredValue244 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2026_;
                           com.spire.presentation.packages.sprhyq recoveredValue245 = com.spire.presentation.packages.sprhyq.spr_u203C_;
                           if (((java.lang.Object)(recoveredValue244)) != ((java.lang.Object)(recoveredValue245))) {
                              com.spire.presentation.packages.sprhfr recoveredValue246 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                              java.lang.String recoveredValue247 = "rgb";
                              com.spire.presentation.packages.sprhfr recoveredValue248 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                              java.lang.String recoveredValue249 = ((com.spire.presentation.packages.sprhfr)(recoveredValue248)).spr_u25A0__u250E_();
                              com.spire.presentation.packages.sprhfr recoveredValue250 = ((com.spire.presentation.packages.sprhfr)(recoveredValue246)).spr_u25A1__u253B_((java.lang.String)(recoveredValue247), (java.lang.String)(recoveredValue249));
                              com.spire.presentation.packages.sprhfr recoveredValue251 = recoveredValue250;
                              java.lang.String recoveredValue252 = "b";
                              java.lang.String recoveredValue253 = "g";
                              java.lang.String recoveredValue254 = "r";
                              java.lang.String recoveredValue255 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue256 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue257 = ((com.spire.presentation.packages.sprwxq)(recoveredValue256)).spr_u201D_;
                              float recoveredValue258 = (recoveredValue257 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue251)).spr_u258D__u253A_((java.lang.String)(recoveredValue254), (java.lang.String)(recoveredValue255), (float)(recoveredValue258));
                              java.lang.String recoveredValue259 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue260 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue261 = ((com.spire.presentation.packages.sprwxq)(recoveredValue260)).spr_u203C_;
                              float recoveredValue262 = (recoveredValue261 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue251)).spr_u258D__u253A_((java.lang.String)(recoveredValue253), (java.lang.String)(recoveredValue259), (float)(recoveredValue262));
                              java.lang.String recoveredValue263 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue264 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue265 = ((com.spire.presentation.packages.sprwxq)(recoveredValue264)).spr_u2031_;
                              float recoveredValue266 = (recoveredValue265 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue251)).spr_u258D__u253A_((java.lang.String)(recoveredValue252), (java.lang.String)(recoveredValue263), (float)(recoveredValue266));
                              try {
                                 super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                 return;
                              } catch (com.spire.presentation.AppException recoveredValue267) {
                                 ((com.spire.presentation.AppException)(recoveredValue267)).printStackTrace();
                                 return;
                              }
                           } else {
                              com.spire.presentation.packages.sprhfr recoveredValue268 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                              java.lang.String recoveredValue269 = "hsl";
                              com.spire.presentation.packages.sprhfr recoveredValue270 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                              java.lang.String recoveredValue271 = ((com.spire.presentation.packages.sprhfr)(recoveredValue270)).spr_u25A0__u250E_();
                              com.spire.presentation.packages.sprhfr recoveredValue272 = ((com.spire.presentation.packages.sprhfr)(recoveredValue268)).spr_u25A1__u253B_((java.lang.String)(recoveredValue269), (java.lang.String)(recoveredValue271));
                              com.spire.presentation.packages.sprhfr recoveredValue273 = recoveredValue272;
                              com.spire.presentation.packages.sprwxq recoveredValue274 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue275 = ((com.spire.presentation.packages.sprwxq)(recoveredValue274)).spr_u201D_;
                              float recoveredValue276 = (recoveredValue275 % 360.0F);
                              ((com.spire.presentation.packages.sprwxq)(recoveredValue274)).spr_u201D_ = recoveredValue276;
                              com.spire.presentation.packages.sprwxq recoveredValue277 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue278 = ((com.spire.presentation.packages.sprwxq)(recoveredValue277)).spr_u201D_;
                              int recoveredValue279 = (recoveredValue278 < 0.0F ? -1 : recoveredValue278 == 0.0F ? 0 : 1);
                              if (recoveredValue279 >= 0) {
                                 java.lang.String recoveredValue280 = "l";
                                 java.lang.String recoveredValue281 = "s";
                                 java.lang.String recoveredValue282 = "h";
                                 java.lang.String recoveredValue283 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue284 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue285 = ((com.spire.presentation.packages.sprwxq)(recoveredValue284)).spr_u201D_;
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue273)).spr_u250A__u253B_((java.lang.String)(recoveredValue282), (java.lang.String)(recoveredValue283), (float)(recoveredValue285));
                                 java.lang.String recoveredValue286 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue287 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue288 = ((com.spire.presentation.packages.sprwxq)(recoveredValue287)).spr_u203C_;
                                 float recoveredValue289 = (recoveredValue288 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue273)).spr_u258D__u253A_((java.lang.String)(recoveredValue281), (java.lang.String)(recoveredValue286), (float)(recoveredValue289));
                                 java.lang.String recoveredValue290 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue291 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue292 = ((com.spire.presentation.packages.sprwxq)(recoveredValue291)).spr_u2031_;
                                 float recoveredValue293 = (recoveredValue292 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue273)).spr_u258D__u253A_((java.lang.String)(recoveredValue280), (java.lang.String)(recoveredValue290), (float)(recoveredValue293));
                                 try {
                                    super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                    return;
                                 } catch (com.spire.presentation.AppException recoveredValue294) {
                                    ((com.spire.presentation.AppException)(recoveredValue294)).printStackTrace();
                                    return;
                                 }
                              } else {
                                 com.spire.presentation.packages.sprwxq recoveredValue295 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue296 = ((com.spire.presentation.packages.sprwxq)(recoveredValue295)).spr_u201D_;
                                 float recoveredValue297 = (recoveredValue296 + 360.0F);
                                 ((com.spire.presentation.packages.sprwxq)(recoveredValue295)).spr_u201D_ = recoveredValue297;
                                 java.lang.String recoveredValue298 = "l";
                                 java.lang.String recoveredValue299 = "s";
                                 java.lang.String recoveredValue300 = "h";
                                 java.lang.String recoveredValue301 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue302 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue303 = ((com.spire.presentation.packages.sprwxq)(recoveredValue302)).spr_u201D_;
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue273)).spr_u250A__u253B_((java.lang.String)(recoveredValue300), (java.lang.String)(recoveredValue301), (float)(recoveredValue303));
                                 java.lang.String recoveredValue304 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue305 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue306 = ((com.spire.presentation.packages.sprwxq)(recoveredValue305)).spr_u203C_;
                                 float recoveredValue307 = (recoveredValue306 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue273)).spr_u258D__u253A_((java.lang.String)(recoveredValue299), (java.lang.String)(recoveredValue304), (float)(recoveredValue307));
                                 java.lang.String recoveredValue308 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue309 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue310 = ((com.spire.presentation.packages.sprwxq)(recoveredValue309)).spr_u2031_;
                                 float recoveredValue311 = (recoveredValue310 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue273)).spr_u258D__u253A_((java.lang.String)(recoveredValue298), (java.lang.String)(recoveredValue308), (float)(recoveredValue311));
                                 try {
                                    super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                    return;
                                 } catch (com.spire.presentation.AppException recoveredValue312) {
                                    ((com.spire.presentation.AppException)(recoveredValue312)).printStackTrace();
                                    return;
                                 }
                              }
                           }
                        }
                        }
                        java.lang.String recoveredValue314 = com.spire.presentation.packages.sprenz.spr_u201C_;
                        java.lang.String recoveredValue315 = recoveredValue314;
                        com.spire.presentation.packages.sprhfr recoveredValue316 = ((com.spire.presentation.packages.sprnxy)(recoveredValue313)).spr_u252F__u253B_();
                        java.lang.String recoveredValue317 = ((com.spire.presentation.packages.sprhfr)(recoveredValue316)).spr_u233E__u253B_((java.lang.String)(recoveredValue315));
                        java.lang.String recoveredValue318 = recoveredValue317;
                        java.lang.String recoveredValue319 = "by";
                        com.spire.presentation.packages.sprqwq recoveredValue320 = ((com.spire.presentation.packages.sprnxy)(recoveredValue313)).createElement((java.lang.String)(recoveredValue318), (java.lang.String)(recoveredValue319), (java.lang.String)(recoveredValue315));
                        com.spire.presentation.packages.sprhfr recoveredValue321 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue320));
                        ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_ = recoveredValue321;
                        com.spire.presentation.packages.sprhfr recoveredValue322 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue322)).spr_u2157__u253B_();
                        com.spire.presentation.packages.sprhyq recoveredValue323 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2026_;
                        com.spire.presentation.packages.sprhyq recoveredValue324 = com.spire.presentation.packages.sprhyq.spr_u203C_;
                        if (((java.lang.Object)(recoveredValue323)) != ((java.lang.Object)(recoveredValue324))) {
                           com.spire.presentation.packages.sprhfr recoveredValue325 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           java.lang.String recoveredValue326 = "rgb";
                           com.spire.presentation.packages.sprhfr recoveredValue327 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           java.lang.String recoveredValue328 = ((com.spire.presentation.packages.sprhfr)(recoveredValue327)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue329 = ((com.spire.presentation.packages.sprhfr)(recoveredValue325)).spr_u25A1__u253B_((java.lang.String)(recoveredValue326), (java.lang.String)(recoveredValue328));
                           com.spire.presentation.packages.sprhfr recoveredValue330 = recoveredValue329;
                           java.lang.String recoveredValue331 = "b";
                           java.lang.String recoveredValue332 = "g";
                           java.lang.String recoveredValue333 = "r";
                           java.lang.String recoveredValue334 = "";
                           com.spire.presentation.packages.sprwxq recoveredValue335 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue336 = ((com.spire.presentation.packages.sprwxq)(recoveredValue335)).spr_u201D_;
                           float recoveredValue337 = (recoveredValue336 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue330)).spr_u258D__u253A_((java.lang.String)(recoveredValue333), (java.lang.String)(recoveredValue334), (float)(recoveredValue337));
                           java.lang.String recoveredValue338 = "";
                           com.spire.presentation.packages.sprwxq recoveredValue339 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue340 = ((com.spire.presentation.packages.sprwxq)(recoveredValue339)).spr_u203C_;
                           float recoveredValue341 = (recoveredValue340 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue330)).spr_u258D__u253A_((java.lang.String)(recoveredValue332), (java.lang.String)(recoveredValue338), (float)(recoveredValue341));
                           java.lang.String recoveredValue342 = "";
                           com.spire.presentation.packages.sprwxq recoveredValue343 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue344 = ((com.spire.presentation.packages.sprwxq)(recoveredValue343)).spr_u2031_;
                           float recoveredValue345 = (recoveredValue344 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue330)).spr_u258D__u253A_((java.lang.String)(recoveredValue331), (java.lang.String)(recoveredValue342), (float)(recoveredValue345));
                           try {
                              super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                              return;
                           } catch (com.spire.presentation.AppException recoveredValue346) {
                              ((com.spire.presentation.AppException)(recoveredValue346)).printStackTrace();
                              return;
                           }
                        } else {
                           com.spire.presentation.packages.sprhfr recoveredValue347 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           java.lang.String recoveredValue348 = "hsl";
                           com.spire.presentation.packages.sprhfr recoveredValue349 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           java.lang.String recoveredValue350 = ((com.spire.presentation.packages.sprhfr)(recoveredValue349)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue351 = ((com.spire.presentation.packages.sprhfr)(recoveredValue347)).spr_u25A1__u253B_((java.lang.String)(recoveredValue348), (java.lang.String)(recoveredValue350));
                           com.spire.presentation.packages.sprhfr recoveredValue352 = recoveredValue351;
                           com.spire.presentation.packages.sprwxq recoveredValue353 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue354 = ((com.spire.presentation.packages.sprwxq)(recoveredValue353)).spr_u201D_;
                           float recoveredValue355 = (recoveredValue354 % 360.0F);
                           ((com.spire.presentation.packages.sprwxq)(recoveredValue353)).spr_u201D_ = recoveredValue355;
                           com.spire.presentation.packages.sprwxq recoveredValue356 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue357 = ((com.spire.presentation.packages.sprwxq)(recoveredValue356)).spr_u201D_;
                           int recoveredValue358 = (recoveredValue357 < 0.0F ? -1 : recoveredValue357 == 0.0F ? 0 : 1);
                           if (recoveredValue358 >= 0) {
                              java.lang.String recoveredValue359 = "l";
                              java.lang.String recoveredValue360 = "s";
                              java.lang.String recoveredValue361 = "h";
                              java.lang.String recoveredValue362 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue363 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue364 = ((com.spire.presentation.packages.sprwxq)(recoveredValue363)).spr_u201D_;
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue352)).spr_u250A__u253B_((java.lang.String)(recoveredValue361), (java.lang.String)(recoveredValue362), (float)(recoveredValue364));
                              java.lang.String recoveredValue365 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue366 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue367 = ((com.spire.presentation.packages.sprwxq)(recoveredValue366)).spr_u203C_;
                              float recoveredValue368 = (recoveredValue367 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue352)).spr_u258D__u253A_((java.lang.String)(recoveredValue360), (java.lang.String)(recoveredValue365), (float)(recoveredValue368));
                              java.lang.String recoveredValue369 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue370 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue371 = ((com.spire.presentation.packages.sprwxq)(recoveredValue370)).spr_u2031_;
                              float recoveredValue372 = (recoveredValue371 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue352)).spr_u258D__u253A_((java.lang.String)(recoveredValue359), (java.lang.String)(recoveredValue369), (float)(recoveredValue372));
                              try {
                                 super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                 return;
                              } catch (com.spire.presentation.AppException recoveredValue373) {
                                 ((com.spire.presentation.AppException)(recoveredValue373)).printStackTrace();
                                 return;
                              }
                           } else {
                              com.spire.presentation.packages.sprwxq recoveredValue374 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue375 = ((com.spire.presentation.packages.sprwxq)(recoveredValue374)).spr_u201D_;
                              float recoveredValue376 = (recoveredValue375 + 360.0F);
                              ((com.spire.presentation.packages.sprwxq)(recoveredValue374)).spr_u201D_ = recoveredValue376;
                              java.lang.String recoveredValue377 = "l";
                              java.lang.String recoveredValue378 = "s";
                              java.lang.String recoveredValue379 = "h";
                              java.lang.String recoveredValue380 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue381 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue382 = ((com.spire.presentation.packages.sprwxq)(recoveredValue381)).spr_u201D_;
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue352)).spr_u250A__u253B_((java.lang.String)(recoveredValue379), (java.lang.String)(recoveredValue380), (float)(recoveredValue382));
                              java.lang.String recoveredValue383 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue384 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue385 = ((com.spire.presentation.packages.sprwxq)(recoveredValue384)).spr_u203C_;
                              float recoveredValue386 = (recoveredValue385 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue352)).spr_u258D__u253A_((java.lang.String)(recoveredValue378), (java.lang.String)(recoveredValue383), (float)(recoveredValue386));
                              java.lang.String recoveredValue387 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue388 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue389 = ((com.spire.presentation.packages.sprwxq)(recoveredValue388)).spr_u2031_;
                              float recoveredValue390 = (recoveredValue389 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue352)).spr_u258D__u253A_((java.lang.String)(recoveredValue377), (java.lang.String)(recoveredValue387), (float)(recoveredValue390));
                              try {
                                 super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                 return;
                              } catch (com.spire.presentation.AppException recoveredValue391) {
                                 ((com.spire.presentation.AppException)(recoveredValue391)).printStackTrace();
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201D_ = null;
         com.spire.presentation.drawing.ColorFormat recoveredValue392 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u203C_;
         com.spire.presentation.packages.sprgfr recoveredValue393 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue392)).spr_u2522__u2547_();
         com.spire.presentation.packages.sprgfr recoveredValue394 = com.spire.presentation.packages.sprgfr.spr_u2018_;
         if (((java.lang.Object)(recoveredValue393)) != ((java.lang.Object)(recoveredValue394))) {
            com.spire.presentation.drawing.ColorFormat recoveredValue395 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u203C_;
            ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2018_ = recoveredValue395;
            com.spire.presentation.drawing.animation.AnimationColorDirection recoveredValue396 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u2031_;
            int recoveredValue397 = ((com.spire.presentation.drawing.animation.AnimationColorDirection)(recoveredValue396)).getValue();
            long recoveredValue398 = (long)(recoveredValue397);
            com.spire.presentation.packages.spraus recoveredValue399 = com.spire.presentation.packages.spraus.spr_u2156__u2557_((long)(recoveredValue398));
            ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2031_ = recoveredValue399;
            com.spire.presentation.packages.sprwxq recoveredValue400 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
            float recoveredValue401 = ((com.spire.presentation.packages.sprwxq)(recoveredValue400)).spr_u201D_;
            boolean recoveredValue402 = java.lang.Float.isNaN((float)(recoveredValue401));
            if ((recoveredValue402 ? 1 : 0) != 0) {
               try {
                  super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                  return;
               } catch (com.spire.presentation.AppException recoveredValue403) {
                  ((com.spire.presentation.AppException)(recoveredValue403)).printStackTrace();
                  return;
               }
            } else {
               com.spire.presentation.packages.sprwxq recoveredValue404 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
               float recoveredValue405 = ((com.spire.presentation.packages.sprwxq)(recoveredValue404)).spr_u203C_;
               boolean recoveredValue406 = java.lang.Float.isNaN((float)(recoveredValue405));
               if ((recoveredValue406 ? 1 : 0) != 0) {
                  try {
                     super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                     return;
                  } catch (com.spire.presentation.AppException recoveredValue407) {
                     ((com.spire.presentation.AppException)(recoveredValue407)).printStackTrace();
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprwxq recoveredValue408 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                  float recoveredValue409 = ((com.spire.presentation.packages.sprwxq)(recoveredValue408)).spr_u2031_;
                  boolean recoveredValue410 = java.lang.Float.isNaN((float)(recoveredValue409));
                  if ((recoveredValue410 ? 1 : 0) != 0) {
                     try {
                        super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                        return;
                     } catch (com.spire.presentation.AppException recoveredValue411) {
                        ((com.spire.presentation.AppException)(recoveredValue411)).printStackTrace();
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprhyq recoveredValue412 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2026_;
                     com.spire.presentation.packages.sprhyq recoveredValue413 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                     if (((java.lang.Object)(recoveredValue412)) == ((java.lang.Object)(recoveredValue413))) {
                        try {
                           super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                           return;
                        } catch (com.spire.presentation.AppException recoveredValue414) {
                           ((com.spire.presentation.AppException)(recoveredValue414)).printStackTrace();
                           return;
                        }
                     } else {
                        java.lang.Object recoveredValue415 = null;
                        java.lang.Object recoveredValue416 = (java.lang.Object)((java.lang.Object)(recoveredValue415));
                        com.spire.presentation.packages.sprnxy recoveredValue505;
                        tryExitrecoveredValue417: {
                  try {
                           com.spire.presentation.drawing.animation.AnimationEffect recoveredValue418 = ((com.spire.presentation.drawing.animation.CommonBehavior)(this)).spr_u2022_;
                           com.spire.presentation.collections.AnimationEffectCollection recoveredValue419 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue418)).spr_uFE3B_;
                           com.spire.presentation.drawing.animation.TimeLine recoveredValue420 = ((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue419)).spr_u2026_;
                           com.spire.presentation.ActiveSlide recoveredValue421 = ((com.spire.presentation.drawing.animation.TimeLine)(recoveredValue420)).spr_u251D__u00AE_();
                           com.spire.presentation.packages.sprnxy recoveredValue422 = ((com.spire.presentation.ActiveSlide)(recoveredValue421)).spr_u203B__u2591_();
                           com.spire.presentation.packages.sprnxy recoveredValue423 = recoveredValue422;
                           recoveredValue416 = (java.lang.Object)(recoveredValue423);
                           recoveredValue505 = (com.spire.presentation.packages.sprnxy)(recoveredValue423);
                           break tryExitrecoveredValue417;
                        } catch (java.lang.Exception recoveredValue425) {
                           java.lang.Object recoveredValue426 = recoveredValue416;
                           ((java.lang.Exception)(recoveredValue425)).printStackTrace();
                           java.lang.String recoveredValue427 = com.spire.presentation.packages.sprenz.spr_u201C_;
                           java.lang.String recoveredValue428 = recoveredValue427;
                           com.spire.presentation.packages.sprhfr recoveredValue429 = ((com.spire.presentation.packages.sprnxy)(recoveredValue426)).spr_u252F__u253B_();
                           java.lang.String recoveredValue430 = ((com.spire.presentation.packages.sprhfr)(recoveredValue429)).spr_u233E__u253B_((java.lang.String)(recoveredValue428));
                           java.lang.String recoveredValue431 = recoveredValue430;
                           java.lang.String recoveredValue432 = "by";
                           com.spire.presentation.packages.sprqwq recoveredValue433 = ((com.spire.presentation.packages.sprnxy)(recoveredValue426)).createElement((java.lang.String)(recoveredValue431), (java.lang.String)(recoveredValue432), (java.lang.String)(recoveredValue428));
                           com.spire.presentation.packages.sprhfr recoveredValue434 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue433));
                           ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_ = recoveredValue434;
                           com.spire.presentation.packages.sprhfr recoveredValue435 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue435)).spr_u2157__u253B_();
                           com.spire.presentation.packages.sprhyq recoveredValue436 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2026_;
                           com.spire.presentation.packages.sprhyq recoveredValue437 = com.spire.presentation.packages.sprhyq.spr_u203C_;
                           if (((java.lang.Object)(recoveredValue436)) != ((java.lang.Object)(recoveredValue437))) {
                              com.spire.presentation.packages.sprhfr recoveredValue438 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                              java.lang.String recoveredValue439 = "rgb";
                              com.spire.presentation.packages.sprhfr recoveredValue440 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                              java.lang.String recoveredValue441 = ((com.spire.presentation.packages.sprhfr)(recoveredValue440)).spr_u25A0__u250E_();
                              com.spire.presentation.packages.sprhfr recoveredValue442 = ((com.spire.presentation.packages.sprhfr)(recoveredValue438)).spr_u25A1__u253B_((java.lang.String)(recoveredValue439), (java.lang.String)(recoveredValue441));
                              com.spire.presentation.packages.sprhfr recoveredValue443 = recoveredValue442;
                              java.lang.String recoveredValue444 = "b";
                              java.lang.String recoveredValue445 = "g";
                              java.lang.String recoveredValue446 = "r";
                              java.lang.String recoveredValue447 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue448 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue449 = ((com.spire.presentation.packages.sprwxq)(recoveredValue448)).spr_u201D_;
                              float recoveredValue450 = (recoveredValue449 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue443)).spr_u258D__u253A_((java.lang.String)(recoveredValue446), (java.lang.String)(recoveredValue447), (float)(recoveredValue450));
                              java.lang.String recoveredValue451 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue452 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue453 = ((com.spire.presentation.packages.sprwxq)(recoveredValue452)).spr_u203C_;
                              float recoveredValue454 = (recoveredValue453 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue443)).spr_u258D__u253A_((java.lang.String)(recoveredValue445), (java.lang.String)(recoveredValue451), (float)(recoveredValue454));
                              java.lang.String recoveredValue455 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue456 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue457 = ((com.spire.presentation.packages.sprwxq)(recoveredValue456)).spr_u2031_;
                              float recoveredValue458 = (recoveredValue457 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue443)).spr_u258D__u253A_((java.lang.String)(recoveredValue444), (java.lang.String)(recoveredValue455), (float)(recoveredValue458));
                              try {
                                 super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                 return;
                              } catch (com.spire.presentation.AppException recoveredValue459) {
                                 ((com.spire.presentation.AppException)(recoveredValue459)).printStackTrace();
                                 return;
                              }
                           } else {
                              com.spire.presentation.packages.sprhfr recoveredValue460 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                              java.lang.String recoveredValue461 = "hsl";
                              com.spire.presentation.packages.sprhfr recoveredValue462 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                              java.lang.String recoveredValue463 = ((com.spire.presentation.packages.sprhfr)(recoveredValue462)).spr_u25A0__u250E_();
                              com.spire.presentation.packages.sprhfr recoveredValue464 = ((com.spire.presentation.packages.sprhfr)(recoveredValue460)).spr_u25A1__u253B_((java.lang.String)(recoveredValue461), (java.lang.String)(recoveredValue463));
                              com.spire.presentation.packages.sprhfr recoveredValue465 = recoveredValue464;
                              com.spire.presentation.packages.sprwxq recoveredValue466 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue467 = ((com.spire.presentation.packages.sprwxq)(recoveredValue466)).spr_u201D_;
                              float recoveredValue468 = (recoveredValue467 % 360.0F);
                              ((com.spire.presentation.packages.sprwxq)(recoveredValue466)).spr_u201D_ = recoveredValue468;
                              com.spire.presentation.packages.sprwxq recoveredValue469 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue470 = ((com.spire.presentation.packages.sprwxq)(recoveredValue469)).spr_u201D_;
                              int recoveredValue471 = (recoveredValue470 < 0.0F ? -1 : recoveredValue470 == 0.0F ? 0 : 1);
                              if (recoveredValue471 >= 0) {
                                 java.lang.String recoveredValue472 = "l";
                                 java.lang.String recoveredValue473 = "s";
                                 java.lang.String recoveredValue474 = "h";
                                 java.lang.String recoveredValue475 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue476 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue477 = ((com.spire.presentation.packages.sprwxq)(recoveredValue476)).spr_u201D_;
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue465)).spr_u250A__u253B_((java.lang.String)(recoveredValue474), (java.lang.String)(recoveredValue475), (float)(recoveredValue477));
                                 java.lang.String recoveredValue478 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue479 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue480 = ((com.spire.presentation.packages.sprwxq)(recoveredValue479)).spr_u203C_;
                                 float recoveredValue481 = (recoveredValue480 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue465)).spr_u258D__u253A_((java.lang.String)(recoveredValue473), (java.lang.String)(recoveredValue478), (float)(recoveredValue481));
                                 java.lang.String recoveredValue482 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue483 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue484 = ((com.spire.presentation.packages.sprwxq)(recoveredValue483)).spr_u2031_;
                                 float recoveredValue485 = (recoveredValue484 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue465)).spr_u258D__u253A_((java.lang.String)(recoveredValue472), (java.lang.String)(recoveredValue482), (float)(recoveredValue485));
                                 try {
                                    super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                    return;
                                 } catch (com.spire.presentation.AppException recoveredValue486) {
                                    ((com.spire.presentation.AppException)(recoveredValue486)).printStackTrace();
                                    return;
                                 }
                              } else {
                                 com.spire.presentation.packages.sprwxq recoveredValue487 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue488 = ((com.spire.presentation.packages.sprwxq)(recoveredValue487)).spr_u201D_;
                                 float recoveredValue489 = (recoveredValue488 + 360.0F);
                                 ((com.spire.presentation.packages.sprwxq)(recoveredValue487)).spr_u201D_ = recoveredValue489;
                                 java.lang.String recoveredValue490 = "l";
                                 java.lang.String recoveredValue491 = "s";
                                 java.lang.String recoveredValue492 = "h";
                                 java.lang.String recoveredValue493 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue494 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue495 = ((com.spire.presentation.packages.sprwxq)(recoveredValue494)).spr_u201D_;
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue465)).spr_u250A__u253B_((java.lang.String)(recoveredValue492), (java.lang.String)(recoveredValue493), (float)(recoveredValue495));
                                 java.lang.String recoveredValue496 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue497 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue498 = ((com.spire.presentation.packages.sprwxq)(recoveredValue497)).spr_u203C_;
                                 float recoveredValue499 = (recoveredValue498 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue465)).spr_u258D__u253A_((java.lang.String)(recoveredValue491), (java.lang.String)(recoveredValue496), (float)(recoveredValue499));
                                 java.lang.String recoveredValue500 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue501 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue502 = ((com.spire.presentation.packages.sprwxq)(recoveredValue501)).spr_u2031_;
                                 float recoveredValue503 = (recoveredValue502 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue465)).spr_u258D__u253A_((java.lang.String)(recoveredValue490), (java.lang.String)(recoveredValue500), (float)(recoveredValue503));
                                 try {
                                    super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                    return;
                                 } catch (com.spire.presentation.AppException recoveredValue504) {
                                    ((com.spire.presentation.AppException)(recoveredValue504)).printStackTrace();
                                    return;
                                 }
                              }
                           }
                        }
                        }
                        java.lang.String recoveredValue506 = com.spire.presentation.packages.sprenz.spr_u201C_;
                        java.lang.String recoveredValue507 = recoveredValue506;
                        com.spire.presentation.packages.sprhfr recoveredValue508 = ((com.spire.presentation.packages.sprnxy)(recoveredValue505)).spr_u252F__u253B_();
                        java.lang.String recoveredValue509 = ((com.spire.presentation.packages.sprhfr)(recoveredValue508)).spr_u233E__u253B_((java.lang.String)(recoveredValue507));
                        java.lang.String recoveredValue510 = recoveredValue509;
                        java.lang.String recoveredValue511 = "by";
                        com.spire.presentation.packages.sprqwq recoveredValue512 = ((com.spire.presentation.packages.sprnxy)(recoveredValue505)).createElement((java.lang.String)(recoveredValue510), (java.lang.String)(recoveredValue511), (java.lang.String)(recoveredValue507));
                        com.spire.presentation.packages.sprhfr recoveredValue513 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue512));
                        ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_ = recoveredValue513;
                        com.spire.presentation.packages.sprhfr recoveredValue514 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue514)).spr_u2157__u253B_();
                        com.spire.presentation.packages.sprhyq recoveredValue515 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2026_;
                        com.spire.presentation.packages.sprhyq recoveredValue516 = com.spire.presentation.packages.sprhyq.spr_u203C_;
                        if (((java.lang.Object)(recoveredValue515)) != ((java.lang.Object)(recoveredValue516))) {
                           com.spire.presentation.packages.sprhfr recoveredValue517 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           java.lang.String recoveredValue518 = "rgb";
                           com.spire.presentation.packages.sprhfr recoveredValue519 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           java.lang.String recoveredValue520 = ((com.spire.presentation.packages.sprhfr)(recoveredValue519)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue521 = ((com.spire.presentation.packages.sprhfr)(recoveredValue517)).spr_u25A1__u253B_((java.lang.String)(recoveredValue518), (java.lang.String)(recoveredValue520));
                           com.spire.presentation.packages.sprhfr recoveredValue522 = recoveredValue521;
                           java.lang.String recoveredValue523 = "b";
                           java.lang.String recoveredValue524 = "g";
                           java.lang.String recoveredValue525 = "r";
                           java.lang.String recoveredValue526 = "";
                           com.spire.presentation.packages.sprwxq recoveredValue527 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue528 = ((com.spire.presentation.packages.sprwxq)(recoveredValue527)).spr_u201D_;
                           float recoveredValue529 = (recoveredValue528 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue522)).spr_u258D__u253A_((java.lang.String)(recoveredValue525), (java.lang.String)(recoveredValue526), (float)(recoveredValue529));
                           java.lang.String recoveredValue530 = "";
                           com.spire.presentation.packages.sprwxq recoveredValue531 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue532 = ((com.spire.presentation.packages.sprwxq)(recoveredValue531)).spr_u203C_;
                           float recoveredValue533 = (recoveredValue532 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue522)).spr_u258D__u253A_((java.lang.String)(recoveredValue524), (java.lang.String)(recoveredValue530), (float)(recoveredValue533));
                           java.lang.String recoveredValue534 = "";
                           com.spire.presentation.packages.sprwxq recoveredValue535 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue536 = ((com.spire.presentation.packages.sprwxq)(recoveredValue535)).spr_u2031_;
                           float recoveredValue537 = (recoveredValue536 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue522)).spr_u258D__u253A_((java.lang.String)(recoveredValue523), (java.lang.String)(recoveredValue534), (float)(recoveredValue537));
                           try {
                              super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                              return;
                           } catch (com.spire.presentation.AppException recoveredValue538) {
                              ((com.spire.presentation.AppException)(recoveredValue538)).printStackTrace();
                              return;
                           }
                        } else {
                           com.spire.presentation.packages.sprhfr recoveredValue539 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           java.lang.String recoveredValue540 = "hsl";
                           com.spire.presentation.packages.sprhfr recoveredValue541 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           java.lang.String recoveredValue542 = ((com.spire.presentation.packages.sprhfr)(recoveredValue541)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue543 = ((com.spire.presentation.packages.sprhfr)(recoveredValue539)).spr_u25A1__u253B_((java.lang.String)(recoveredValue540), (java.lang.String)(recoveredValue542));
                           com.spire.presentation.packages.sprhfr recoveredValue544 = recoveredValue543;
                           com.spire.presentation.packages.sprwxq recoveredValue545 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue546 = ((com.spire.presentation.packages.sprwxq)(recoveredValue545)).spr_u201D_;
                           float recoveredValue547 = (recoveredValue546 % 360.0F);
                           ((com.spire.presentation.packages.sprwxq)(recoveredValue545)).spr_u201D_ = recoveredValue547;
                           com.spire.presentation.packages.sprwxq recoveredValue548 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue549 = ((com.spire.presentation.packages.sprwxq)(recoveredValue548)).spr_u201D_;
                           int recoveredValue550 = (recoveredValue549 < 0.0F ? -1 : recoveredValue549 == 0.0F ? 0 : 1);
                           if (recoveredValue550 >= 0) {
                              java.lang.String recoveredValue551 = "l";
                              java.lang.String recoveredValue552 = "s";
                              java.lang.String recoveredValue553 = "h";
                              java.lang.String recoveredValue554 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue555 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue556 = ((com.spire.presentation.packages.sprwxq)(recoveredValue555)).spr_u201D_;
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue544)).spr_u250A__u253B_((java.lang.String)(recoveredValue553), (java.lang.String)(recoveredValue554), (float)(recoveredValue556));
                              java.lang.String recoveredValue557 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue558 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue559 = ((com.spire.presentation.packages.sprwxq)(recoveredValue558)).spr_u203C_;
                              float recoveredValue560 = (recoveredValue559 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue544)).spr_u258D__u253A_((java.lang.String)(recoveredValue552), (java.lang.String)(recoveredValue557), (float)(recoveredValue560));
                              java.lang.String recoveredValue561 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue562 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue563 = ((com.spire.presentation.packages.sprwxq)(recoveredValue562)).spr_u2031_;
                              float recoveredValue564 = (recoveredValue563 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue544)).spr_u258D__u253A_((java.lang.String)(recoveredValue551), (java.lang.String)(recoveredValue561), (float)(recoveredValue564));
                              try {
                                 super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                 return;
                              } catch (com.spire.presentation.AppException recoveredValue565) {
                                 ((com.spire.presentation.AppException)(recoveredValue565)).printStackTrace();
                                 return;
                              }
                           } else {
                              com.spire.presentation.packages.sprwxq recoveredValue566 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue567 = ((com.spire.presentation.packages.sprwxq)(recoveredValue566)).spr_u201D_;
                              float recoveredValue568 = (recoveredValue567 + 360.0F);
                              ((com.spire.presentation.packages.sprwxq)(recoveredValue566)).spr_u201D_ = recoveredValue568;
                              java.lang.String recoveredValue569 = "l";
                              java.lang.String recoveredValue570 = "s";
                              java.lang.String recoveredValue571 = "h";
                              java.lang.String recoveredValue572 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue573 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue574 = ((com.spire.presentation.packages.sprwxq)(recoveredValue573)).spr_u201D_;
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue544)).spr_u250A__u253B_((java.lang.String)(recoveredValue571), (java.lang.String)(recoveredValue572), (float)(recoveredValue574));
                              java.lang.String recoveredValue575 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue576 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue577 = ((com.spire.presentation.packages.sprwxq)(recoveredValue576)).spr_u203C_;
                              float recoveredValue578 = (recoveredValue577 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue544)).spr_u258D__u253A_((java.lang.String)(recoveredValue570), (java.lang.String)(recoveredValue575), (float)(recoveredValue578));
                              java.lang.String recoveredValue579 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue580 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue581 = ((com.spire.presentation.packages.sprwxq)(recoveredValue580)).spr_u2031_;
                              float recoveredValue582 = (recoveredValue581 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue544)).spr_u258D__u253A_((java.lang.String)(recoveredValue569), (java.lang.String)(recoveredValue579), (float)(recoveredValue582));
                              try {
                                 super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                 return;
                              } catch (com.spire.presentation.AppException recoveredValue583) {
                                 ((com.spire.presentation.AppException)(recoveredValue583)).printStackTrace();
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2018_ = null;
            com.spire.presentation.drawing.animation.AnimationColorDirection recoveredValue584 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u2031_;
            int recoveredValue585 = ((com.spire.presentation.drawing.animation.AnimationColorDirection)(recoveredValue584)).getValue();
            long recoveredValue586 = (long)(recoveredValue585);
            com.spire.presentation.packages.spraus recoveredValue587 = com.spire.presentation.packages.spraus.spr_u2156__u2557_((long)(recoveredValue586));
            ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2031_ = recoveredValue587;
            com.spire.presentation.packages.sprwxq recoveredValue588 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
            float recoveredValue589 = ((com.spire.presentation.packages.sprwxq)(recoveredValue588)).spr_u201D_;
            boolean recoveredValue590 = java.lang.Float.isNaN((float)(recoveredValue589));
            if ((recoveredValue590 ? 1 : 0) != 0) {
               try {
                  super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                  return;
               } catch (com.spire.presentation.AppException recoveredValue591) {
                  ((com.spire.presentation.AppException)(recoveredValue591)).printStackTrace();
                  return;
               }
            } else {
               com.spire.presentation.packages.sprwxq recoveredValue592 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
               float recoveredValue593 = ((com.spire.presentation.packages.sprwxq)(recoveredValue592)).spr_u203C_;
               boolean recoveredValue594 = java.lang.Float.isNaN((float)(recoveredValue593));
               if ((recoveredValue594 ? 1 : 0) != 0) {
                  try {
                     super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                     return;
                  } catch (com.spire.presentation.AppException recoveredValue595) {
                     ((com.spire.presentation.AppException)(recoveredValue595)).printStackTrace();
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprwxq recoveredValue596 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                  float recoveredValue597 = ((com.spire.presentation.packages.sprwxq)(recoveredValue596)).spr_u2031_;
                  boolean recoveredValue598 = java.lang.Float.isNaN((float)(recoveredValue597));
                  if ((recoveredValue598 ? 1 : 0) != 0) {
                     try {
                        super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                        return;
                     } catch (com.spire.presentation.AppException recoveredValue599) {
                        ((com.spire.presentation.AppException)(recoveredValue599)).printStackTrace();
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprhyq recoveredValue600 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2026_;
                     com.spire.presentation.packages.sprhyq recoveredValue601 = com.spire.presentation.packages.sprhyq.spr_u2020_;
                     if (((java.lang.Object)(recoveredValue600)) == ((java.lang.Object)(recoveredValue601))) {
                        try {
                           super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                           return;
                        } catch (com.spire.presentation.AppException recoveredValue602) {
                           ((com.spire.presentation.AppException)(recoveredValue602)).printStackTrace();
                           return;
                        }
                     } else {
                        java.lang.Object recoveredValue603 = null;
                        java.lang.Object recoveredValue604 = (java.lang.Object)((java.lang.Object)(recoveredValue603));
                        com.spire.presentation.packages.sprnxy recoveredValue693;
                        tryExitrecoveredValue605: {
                  try {
                           com.spire.presentation.drawing.animation.AnimationEffect recoveredValue606 = ((com.spire.presentation.drawing.animation.CommonBehavior)(this)).spr_u2022_;
                           com.spire.presentation.collections.AnimationEffectCollection recoveredValue607 = ((com.spire.presentation.drawing.animation.AnimationEffect)(recoveredValue606)).spr_uFE3B_;
                           com.spire.presentation.drawing.animation.TimeLine recoveredValue608 = ((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue607)).spr_u2026_;
                           com.spire.presentation.ActiveSlide recoveredValue609 = ((com.spire.presentation.drawing.animation.TimeLine)(recoveredValue608)).spr_u251D__u00AE_();
                           com.spire.presentation.packages.sprnxy recoveredValue610 = ((com.spire.presentation.ActiveSlide)(recoveredValue609)).spr_u203B__u2591_();
                           com.spire.presentation.packages.sprnxy recoveredValue611 = recoveredValue610;
                           recoveredValue604 = (java.lang.Object)(recoveredValue611);
                           recoveredValue693 = (com.spire.presentation.packages.sprnxy)(recoveredValue611);
                           break tryExitrecoveredValue605;
                        } catch (java.lang.Exception recoveredValue613) {
                           java.lang.Object recoveredValue614 = recoveredValue604;
                           ((java.lang.Exception)(recoveredValue613)).printStackTrace();
                           java.lang.String recoveredValue615 = com.spire.presentation.packages.sprenz.spr_u201C_;
                           java.lang.String recoveredValue616 = recoveredValue615;
                           com.spire.presentation.packages.sprhfr recoveredValue617 = ((com.spire.presentation.packages.sprnxy)(recoveredValue614)).spr_u252F__u253B_();
                           java.lang.String recoveredValue618 = ((com.spire.presentation.packages.sprhfr)(recoveredValue617)).spr_u233E__u253B_((java.lang.String)(recoveredValue616));
                           java.lang.String recoveredValue619 = recoveredValue618;
                           java.lang.String recoveredValue620 = "by";
                           com.spire.presentation.packages.sprqwq recoveredValue621 = ((com.spire.presentation.packages.sprnxy)(recoveredValue614)).createElement((java.lang.String)(recoveredValue619), (java.lang.String)(recoveredValue620), (java.lang.String)(recoveredValue616));
                           com.spire.presentation.packages.sprhfr recoveredValue622 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue621));
                           ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_ = recoveredValue622;
                           com.spire.presentation.packages.sprhfr recoveredValue623 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue623)).spr_u2157__u253B_();
                           com.spire.presentation.packages.sprhyq recoveredValue624 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2026_;
                           com.spire.presentation.packages.sprhyq recoveredValue625 = com.spire.presentation.packages.sprhyq.spr_u203C_;
                           if (((java.lang.Object)(recoveredValue624)) != ((java.lang.Object)(recoveredValue625))) {
                              com.spire.presentation.packages.sprhfr recoveredValue626 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                              java.lang.String recoveredValue627 = "rgb";
                              com.spire.presentation.packages.sprhfr recoveredValue628 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                              java.lang.String recoveredValue629 = ((com.spire.presentation.packages.sprhfr)(recoveredValue628)).spr_u25A0__u250E_();
                              com.spire.presentation.packages.sprhfr recoveredValue630 = ((com.spire.presentation.packages.sprhfr)(recoveredValue626)).spr_u25A1__u253B_((java.lang.String)(recoveredValue627), (java.lang.String)(recoveredValue629));
                              com.spire.presentation.packages.sprhfr recoveredValue631 = recoveredValue630;
                              java.lang.String recoveredValue632 = "b";
                              java.lang.String recoveredValue633 = "g";
                              java.lang.String recoveredValue634 = "r";
                              java.lang.String recoveredValue635 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue636 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue637 = ((com.spire.presentation.packages.sprwxq)(recoveredValue636)).spr_u201D_;
                              float recoveredValue638 = (recoveredValue637 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue631)).spr_u258D__u253A_((java.lang.String)(recoveredValue634), (java.lang.String)(recoveredValue635), (float)(recoveredValue638));
                              java.lang.String recoveredValue639 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue640 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue641 = ((com.spire.presentation.packages.sprwxq)(recoveredValue640)).spr_u203C_;
                              float recoveredValue642 = (recoveredValue641 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue631)).spr_u258D__u253A_((java.lang.String)(recoveredValue633), (java.lang.String)(recoveredValue639), (float)(recoveredValue642));
                              java.lang.String recoveredValue643 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue644 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue645 = ((com.spire.presentation.packages.sprwxq)(recoveredValue644)).spr_u2031_;
                              float recoveredValue646 = (recoveredValue645 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue631)).spr_u258D__u253A_((java.lang.String)(recoveredValue632), (java.lang.String)(recoveredValue643), (float)(recoveredValue646));
                              try {
                                 super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                 return;
                              } catch (com.spire.presentation.AppException recoveredValue647) {
                                 ((com.spire.presentation.AppException)(recoveredValue647)).printStackTrace();
                                 return;
                              }
                           } else {
                              com.spire.presentation.packages.sprhfr recoveredValue648 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                              java.lang.String recoveredValue649 = "hsl";
                              com.spire.presentation.packages.sprhfr recoveredValue650 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                              java.lang.String recoveredValue651 = ((com.spire.presentation.packages.sprhfr)(recoveredValue650)).spr_u25A0__u250E_();
                              com.spire.presentation.packages.sprhfr recoveredValue652 = ((com.spire.presentation.packages.sprhfr)(recoveredValue648)).spr_u25A1__u253B_((java.lang.String)(recoveredValue649), (java.lang.String)(recoveredValue651));
                              com.spire.presentation.packages.sprhfr recoveredValue653 = recoveredValue652;
                              com.spire.presentation.packages.sprwxq recoveredValue654 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue655 = ((com.spire.presentation.packages.sprwxq)(recoveredValue654)).spr_u201D_;
                              float recoveredValue656 = (recoveredValue655 % 360.0F);
                              ((com.spire.presentation.packages.sprwxq)(recoveredValue654)).spr_u201D_ = recoveredValue656;
                              com.spire.presentation.packages.sprwxq recoveredValue657 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue658 = ((com.spire.presentation.packages.sprwxq)(recoveredValue657)).spr_u201D_;
                              int recoveredValue659 = (recoveredValue658 < 0.0F ? -1 : recoveredValue658 == 0.0F ? 0 : 1);
                              if (recoveredValue659 >= 0) {
                                 java.lang.String recoveredValue660 = "l";
                                 java.lang.String recoveredValue661 = "s";
                                 java.lang.String recoveredValue662 = "h";
                                 java.lang.String recoveredValue663 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue664 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue665 = ((com.spire.presentation.packages.sprwxq)(recoveredValue664)).spr_u201D_;
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue653)).spr_u250A__u253B_((java.lang.String)(recoveredValue662), (java.lang.String)(recoveredValue663), (float)(recoveredValue665));
                                 java.lang.String recoveredValue666 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue667 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue668 = ((com.spire.presentation.packages.sprwxq)(recoveredValue667)).spr_u203C_;
                                 float recoveredValue669 = (recoveredValue668 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue653)).spr_u258D__u253A_((java.lang.String)(recoveredValue661), (java.lang.String)(recoveredValue666), (float)(recoveredValue669));
                                 java.lang.String recoveredValue670 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue671 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue672 = ((com.spire.presentation.packages.sprwxq)(recoveredValue671)).spr_u2031_;
                                 float recoveredValue673 = (recoveredValue672 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue653)).spr_u258D__u253A_((java.lang.String)(recoveredValue660), (java.lang.String)(recoveredValue670), (float)(recoveredValue673));
                                 try {
                                    super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                    return;
                                 } catch (com.spire.presentation.AppException recoveredValue674) {
                                    ((com.spire.presentation.AppException)(recoveredValue674)).printStackTrace();
                                    return;
                                 }
                              } else {
                                 com.spire.presentation.packages.sprwxq recoveredValue675 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue676 = ((com.spire.presentation.packages.sprwxq)(recoveredValue675)).spr_u201D_;
                                 float recoveredValue677 = (recoveredValue676 + 360.0F);
                                 ((com.spire.presentation.packages.sprwxq)(recoveredValue675)).spr_u201D_ = recoveredValue677;
                                 java.lang.String recoveredValue678 = "l";
                                 java.lang.String recoveredValue679 = "s";
                                 java.lang.String recoveredValue680 = "h";
                                 java.lang.String recoveredValue681 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue682 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue683 = ((com.spire.presentation.packages.sprwxq)(recoveredValue682)).spr_u201D_;
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue653)).spr_u250A__u253B_((java.lang.String)(recoveredValue680), (java.lang.String)(recoveredValue681), (float)(recoveredValue683));
                                 java.lang.String recoveredValue684 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue685 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue686 = ((com.spire.presentation.packages.sprwxq)(recoveredValue685)).spr_u203C_;
                                 float recoveredValue687 = (recoveredValue686 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue653)).spr_u258D__u253A_((java.lang.String)(recoveredValue679), (java.lang.String)(recoveredValue684), (float)(recoveredValue687));
                                 java.lang.String recoveredValue688 = "";
                                 com.spire.presentation.packages.sprwxq recoveredValue689 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                                 float recoveredValue690 = ((com.spire.presentation.packages.sprwxq)(recoveredValue689)).spr_u2031_;
                                 float recoveredValue691 = (recoveredValue690 * 100.0F);
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue653)).spr_u258D__u253A_((java.lang.String)(recoveredValue678), (java.lang.String)(recoveredValue688), (float)(recoveredValue691));
                                 try {
                                    super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                    return;
                                 } catch (com.spire.presentation.AppException recoveredValue692) {
                                    ((com.spire.presentation.AppException)(recoveredValue692)).printStackTrace();
                                    return;
                                 }
                              }
                           }
                        }
                        }
                        java.lang.String recoveredValue694 = com.spire.presentation.packages.sprenz.spr_u201C_;
                        java.lang.String recoveredValue695 = recoveredValue694;
                        com.spire.presentation.packages.sprhfr recoveredValue696 = ((com.spire.presentation.packages.sprnxy)(recoveredValue693)).spr_u252F__u253B_();
                        java.lang.String recoveredValue697 = ((com.spire.presentation.packages.sprhfr)(recoveredValue696)).spr_u233E__u253B_((java.lang.String)(recoveredValue695));
                        java.lang.String recoveredValue698 = recoveredValue697;
                        java.lang.String recoveredValue699 = "by";
                        com.spire.presentation.packages.sprqwq recoveredValue700 = ((com.spire.presentation.packages.sprnxy)(recoveredValue693)).createElement((java.lang.String)(recoveredValue698), (java.lang.String)(recoveredValue699), (java.lang.String)(recoveredValue695));
                        com.spire.presentation.packages.sprhfr recoveredValue701 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue700));
                        ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_ = recoveredValue701;
                        com.spire.presentation.packages.sprhfr recoveredValue702 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue702)).spr_u2157__u253B_();
                        com.spire.presentation.packages.sprhyq recoveredValue703 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u2026_;
                        com.spire.presentation.packages.sprhyq recoveredValue704 = com.spire.presentation.packages.sprhyq.spr_u203C_;
                        if (((java.lang.Object)(recoveredValue703)) != ((java.lang.Object)(recoveredValue704))) {
                           com.spire.presentation.packages.sprhfr recoveredValue705 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           java.lang.String recoveredValue706 = "rgb";
                           com.spire.presentation.packages.sprhfr recoveredValue707 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           java.lang.String recoveredValue708 = ((com.spire.presentation.packages.sprhfr)(recoveredValue707)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue709 = ((com.spire.presentation.packages.sprhfr)(recoveredValue705)).spr_u25A1__u253B_((java.lang.String)(recoveredValue706), (java.lang.String)(recoveredValue708));
                           com.spire.presentation.packages.sprhfr recoveredValue710 = recoveredValue709;
                           java.lang.String recoveredValue711 = "b";
                           java.lang.String recoveredValue712 = "g";
                           java.lang.String recoveredValue713 = "r";
                           java.lang.String recoveredValue714 = "";
                           com.spire.presentation.packages.sprwxq recoveredValue715 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue716 = ((com.spire.presentation.packages.sprwxq)(recoveredValue715)).spr_u201D_;
                           float recoveredValue717 = (recoveredValue716 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue710)).spr_u258D__u253A_((java.lang.String)(recoveredValue713), (java.lang.String)(recoveredValue714), (float)(recoveredValue717));
                           java.lang.String recoveredValue718 = "";
                           com.spire.presentation.packages.sprwxq recoveredValue719 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue720 = ((com.spire.presentation.packages.sprwxq)(recoveredValue719)).spr_u203C_;
                           float recoveredValue721 = (recoveredValue720 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue710)).spr_u258D__u253A_((java.lang.String)(recoveredValue712), (java.lang.String)(recoveredValue718), (float)(recoveredValue721));
                           java.lang.String recoveredValue722 = "";
                           com.spire.presentation.packages.sprwxq recoveredValue723 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue724 = ((com.spire.presentation.packages.sprwxq)(recoveredValue723)).spr_u2031_;
                           float recoveredValue725 = (recoveredValue724 * 100.0F);
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue710)).spr_u258D__u253A_((java.lang.String)(recoveredValue711), (java.lang.String)(recoveredValue722), (float)(recoveredValue725));
                           try {
                              super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                              return;
                           } catch (com.spire.presentation.AppException recoveredValue726) {
                              ((com.spire.presentation.AppException)(recoveredValue726)).printStackTrace();
                              return;
                           }
                        } else {
                           com.spire.presentation.packages.sprhfr recoveredValue727 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           java.lang.String recoveredValue728 = "hsl";
                           com.spire.presentation.packages.sprhfr recoveredValue729 = ((com.spire.presentation.packages.sprbar)(recoveredValue4)).spr_u201C_;
                           java.lang.String recoveredValue730 = ((com.spire.presentation.packages.sprhfr)(recoveredValue729)).spr_u25A0__u250E_();
                           com.spire.presentation.packages.sprhfr recoveredValue731 = ((com.spire.presentation.packages.sprhfr)(recoveredValue727)).spr_u25A1__u253B_((java.lang.String)(recoveredValue728), (java.lang.String)(recoveredValue730));
                           com.spire.presentation.packages.sprhfr recoveredValue732 = recoveredValue731;
                           com.spire.presentation.packages.sprwxq recoveredValue733 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue734 = ((com.spire.presentation.packages.sprwxq)(recoveredValue733)).spr_u201D_;
                           float recoveredValue735 = (recoveredValue734 % 360.0F);
                           ((com.spire.presentation.packages.sprwxq)(recoveredValue733)).spr_u201D_ = recoveredValue735;
                           com.spire.presentation.packages.sprwxq recoveredValue736 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                           float recoveredValue737 = ((com.spire.presentation.packages.sprwxq)(recoveredValue736)).spr_u201D_;
                           int recoveredValue738 = (recoveredValue737 < 0.0F ? -1 : recoveredValue737 == 0.0F ? 0 : 1);
                           if (recoveredValue738 >= 0) {
                              java.lang.String recoveredValue739 = "l";
                              java.lang.String recoveredValue740 = "s";
                              java.lang.String recoveredValue741 = "h";
                              java.lang.String recoveredValue742 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue743 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue744 = ((com.spire.presentation.packages.sprwxq)(recoveredValue743)).spr_u201D_;
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue732)).spr_u250A__u253B_((java.lang.String)(recoveredValue741), (java.lang.String)(recoveredValue742), (float)(recoveredValue744));
                              java.lang.String recoveredValue745 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue746 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue747 = ((com.spire.presentation.packages.sprwxq)(recoveredValue746)).spr_u203C_;
                              float recoveredValue748 = (recoveredValue747 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue732)).spr_u258D__u253A_((java.lang.String)(recoveredValue740), (java.lang.String)(recoveredValue745), (float)(recoveredValue748));
                              java.lang.String recoveredValue749 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue750 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue751 = ((com.spire.presentation.packages.sprwxq)(recoveredValue750)).spr_u2031_;
                              float recoveredValue752 = (recoveredValue751 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue732)).spr_u258D__u253A_((java.lang.String)(recoveredValue739), (java.lang.String)(recoveredValue749), (float)(recoveredValue752));
                              try {
                                 super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                 return;
                              } catch (com.spire.presentation.AppException recoveredValue753) {
                                 ((com.spire.presentation.AppException)(recoveredValue753)).printStackTrace();
                                 return;
                              }
                           } else {
                              com.spire.presentation.packages.sprwxq recoveredValue754 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue755 = ((com.spire.presentation.packages.sprwxq)(recoveredValue754)).spr_u201D_;
                              float recoveredValue756 = (recoveredValue755 + 360.0F);
                              ((com.spire.presentation.packages.sprwxq)(recoveredValue754)).spr_u201D_ = recoveredValue756;
                              java.lang.String recoveredValue757 = "l";
                              java.lang.String recoveredValue758 = "s";
                              java.lang.String recoveredValue759 = "h";
                              java.lang.String recoveredValue760 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue761 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue762 = ((com.spire.presentation.packages.sprwxq)(recoveredValue761)).spr_u201D_;
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue732)).spr_u250A__u253B_((java.lang.String)(recoveredValue759), (java.lang.String)(recoveredValue760), (float)(recoveredValue762));
                              java.lang.String recoveredValue763 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue764 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue765 = ((com.spire.presentation.packages.sprwxq)(recoveredValue764)).spr_u203C_;
                              float recoveredValue766 = (recoveredValue765 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue732)).spr_u258D__u253A_((java.lang.String)(recoveredValue758), (java.lang.String)(recoveredValue763), (float)(recoveredValue766));
                              java.lang.String recoveredValue767 = "";
                              com.spire.presentation.packages.sprwxq recoveredValue768 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
                              float recoveredValue769 = ((com.spire.presentation.packages.sprwxq)(recoveredValue768)).spr_u2031_;
                              float recoveredValue770 = (recoveredValue769 * 100.0F);
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue732)).spr_u258D__u253A_((java.lang.String)(recoveredValue757), (java.lang.String)(recoveredValue767), (float)(recoveredValue770));
                              try {
                                 super.spr_u253E__u253A_((com.spire.presentation.packages.spragr[])(arg0));
                                 return;
                              } catch (com.spire.presentation.AppException recoveredValue771) {
                                 ((com.spire.presentation.AppException)(recoveredValue771)).printStackTrace();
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
   }

   public void setBy(sprwxq sprwxq) {
      this.spr_u201D_ = sprwxq;
   }

      public void spr_u2022__u253A_(com.spire.presentation.packages.spragr arg0) throws com.spire.presentation.AppException {
      com.spire.presentation.packages.sprbar recoveredValue0 = (com.spire.presentation.packages.sprbar)((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprbar recoveredValue1 = recoveredValue0;
      com.spire.presentation.drawing.ColorFormat recoveredValue2 = ((com.spire.presentation.packages.sprbar)(recoveredValue1)).spr_u201D_;
      ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u2020_ = recoveredValue2;
      com.spire.presentation.drawing.ColorFormat recoveredValue3 = ((com.spire.presentation.packages.sprbar)(recoveredValue1)).spr_u2018_;
      ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u203C_ = recoveredValue3;
      com.spire.presentation.packages.spraus recoveredValue4 = ((com.spire.presentation.packages.sprbar)(recoveredValue1)).spr_u2031_;
      int recoveredValue5 = ((com.spire.presentation.packages.spraus)(recoveredValue4)).spr_u2540_();
      long recoveredValue6 = (long)(recoveredValue5);
      com.spire.presentation.drawing.animation.AnimationColorDirection recoveredValue7 = com.spire.presentation.drawing.animation.AnimationColorDirection.getAnimationColorDirectionFromValue((long)(recoveredValue6));
      ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u2031_ = recoveredValue7;
      com.spire.presentation.packages.sprhyq recoveredValue8 = ((com.spire.presentation.packages.sprbar)(recoveredValue1)).spr_u2026_;
      byte recoveredValue9 = ((com.spire.presentation.packages.sprhyq)(recoveredValue8)).spr_u2540_();
      long recoveredValue10 = (long)(recoveredValue9);
      com.spire.presentation.drawing.animation.AnimationColorspace recoveredValue11 = com.spire.presentation.drawing.animation.AnimationColorspace.getAnimationColorspaceFromValue((long)(recoveredValue10));
      ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u2026_ = recoveredValue11;
      com.spire.presentation.packages.sprhfr recoveredValue12 = ((com.spire.presentation.packages.sprbar)(recoveredValue1)).spr_u201C_;
      if (recoveredValue12 == null) {
         super.spr_u2022__u253A_((com.spire.presentation.packages.spragr)(arg0));
         return;
      } else {
         java.lang.Object recoveredValue13 = null;
         com.spire.presentation.packages.sprhfr recoveredValue14 = ((com.spire.presentation.packages.sprbar)(recoveredValue1)).spr_u201C_;
         java.lang.String recoveredValue15 = "hsl";
         java.lang.String recoveredValue16 = com.spire.presentation.packages.sprenz.spr_u201C_;
         com.spire.presentation.packages.sprhfr recoveredValue17 = ((com.spire.presentation.packages.sprhfr)(recoveredValue14)).spr_u2120__u253A_((java.lang.String)(recoveredValue15), (java.lang.String)(recoveredValue16));
         com.spire.presentation.packages.sprhfr recoveredValue18 = recoveredValue17;
         if (recoveredValue17 == null) {
            com.spire.presentation.packages.sprhfr recoveredValue19 = ((com.spire.presentation.packages.sprbar)(recoveredValue1)).spr_u201C_;
            java.lang.String recoveredValue20 = "rgb";
            java.lang.String recoveredValue21 = com.spire.presentation.packages.sprenz.spr_u201C_;
            com.spire.presentation.packages.sprhfr recoveredValue22 = ((com.spire.presentation.packages.sprhfr)(recoveredValue19)).spr_u2120__u253A_((java.lang.String)(recoveredValue20), (java.lang.String)(recoveredValue21));
            com.spire.presentation.packages.sprhfr recoveredValue23 = recoveredValue22;
            if (recoveredValue22 == null) {
               super.spr_u2022__u253A_((com.spire.presentation.packages.spragr)(arg0));
               return;
            } else {
               com.spire.presentation.packages.sprwxq recoveredValue24 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
               java.lang.String recoveredValue25 = "r";
               java.lang.String recoveredValue26 = "";
               float recoveredValue27 = ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u2511__u253B_((java.lang.String)(recoveredValue25), (java.lang.String)(recoveredValue26), (float)(0.0F));
               float recoveredValue28 = (recoveredValue27 / 100.0F);
               ((com.spire.presentation.packages.sprwxq)(recoveredValue24)).spr_u201D_ = recoveredValue28;
               com.spire.presentation.packages.sprwxq recoveredValue29 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
               java.lang.String recoveredValue30 = "g";
               java.lang.String recoveredValue31 = "";
               float recoveredValue32 = ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u2511__u253B_((java.lang.String)(recoveredValue30), (java.lang.String)(recoveredValue31), (float)(0.0F));
               float recoveredValue33 = (recoveredValue32 / 100.0F);
               ((com.spire.presentation.packages.sprwxq)(recoveredValue29)).spr_u203C_ = recoveredValue33;
               com.spire.presentation.packages.sprwxq recoveredValue34 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
               java.lang.String recoveredValue35 = "b";
               java.lang.String recoveredValue36 = "";
               float recoveredValue37 = ((com.spire.presentation.packages.sprhfr)(recoveredValue23)).spr_u2511__u253B_((java.lang.String)(recoveredValue35), (java.lang.String)(recoveredValue36), (float)(0.0F));
               float recoveredValue38 = (recoveredValue37 / 100.0F);
               ((com.spire.presentation.packages.sprwxq)(recoveredValue34)).spr_u2031_ = recoveredValue38;
               super.spr_u2022__u253A_((com.spire.presentation.packages.spragr)(arg0));
               return;
            }
         } else {
            com.spire.presentation.packages.sprwxq recoveredValue39 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
            java.lang.String recoveredValue40 = "h";
            java.lang.String recoveredValue41 = "";
            float recoveredValue42 = ((com.spire.presentation.packages.sprhfr)(recoveredValue18)).spr_u25A4__u253A_((java.lang.String)(recoveredValue40), (java.lang.String)(recoveredValue41), (float)(0.0F));
            ((com.spire.presentation.packages.sprwxq)(recoveredValue39)).spr_u201D_ = recoveredValue42;
            com.spire.presentation.packages.sprwxq recoveredValue43 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
            float recoveredValue44 = ((com.spire.presentation.packages.sprwxq)(recoveredValue43)).spr_u201D_;
            float recoveredValue45 = (recoveredValue44 % 360.0F);
            ((com.spire.presentation.packages.sprwxq)(recoveredValue43)).spr_u201D_ = recoveredValue45;
            com.spire.presentation.packages.sprwxq recoveredValue46 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
            float recoveredValue47 = ((com.spire.presentation.packages.sprwxq)(recoveredValue46)).spr_u201D_;
            int recoveredValue48 = (recoveredValue47 < 0.0F ? -1 : recoveredValue47 == 0.0F ? 0 : 1);
            if (recoveredValue48 >= 0) {
               com.spire.presentation.packages.sprwxq recoveredValue49 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
               java.lang.String recoveredValue50 = "s";
               java.lang.String recoveredValue51 = "";
               float recoveredValue52 = ((com.spire.presentation.packages.sprhfr)(recoveredValue18)).spr_u2511__u253B_((java.lang.String)(recoveredValue50), (java.lang.String)(recoveredValue51), (float)(0.0F));
               float recoveredValue53 = (recoveredValue52 / 100.0F);
               ((com.spire.presentation.packages.sprwxq)(recoveredValue49)).spr_u203C_ = recoveredValue53;
               com.spire.presentation.packages.sprwxq recoveredValue54 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
               java.lang.String recoveredValue55 = "l";
               java.lang.String recoveredValue56 = "";
               float recoveredValue57 = ((com.spire.presentation.packages.sprhfr)(recoveredValue18)).spr_u2511__u253B_((java.lang.String)(recoveredValue55), (java.lang.String)(recoveredValue56), (float)(0.0F));
               float recoveredValue58 = (recoveredValue57 / 100.0F);
               ((com.spire.presentation.packages.sprwxq)(recoveredValue54)).spr_u2031_ = recoveredValue58;
               super.spr_u2022__u253A_((com.spire.presentation.packages.spragr)(arg0));
               return;
            } else {
               com.spire.presentation.packages.sprwxq recoveredValue59 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
               float recoveredValue60 = ((com.spire.presentation.packages.sprwxq)(recoveredValue59)).spr_u201D_;
               float recoveredValue61 = (recoveredValue60 + 360.0F);
               ((com.spire.presentation.packages.sprwxq)(recoveredValue59)).spr_u201D_ = recoveredValue61;
               com.spire.presentation.packages.sprwxq recoveredValue62 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
               java.lang.String recoveredValue63 = "s";
               java.lang.String recoveredValue64 = "";
               float recoveredValue65 = ((com.spire.presentation.packages.sprhfr)(recoveredValue18)).spr_u2511__u253B_((java.lang.String)(recoveredValue63), (java.lang.String)(recoveredValue64), (float)(0.0F));
               float recoveredValue66 = (recoveredValue65 / 100.0F);
               ((com.spire.presentation.packages.sprwxq)(recoveredValue62)).spr_u203C_ = recoveredValue66;
               com.spire.presentation.packages.sprwxq recoveredValue67 = ((com.spire.presentation.drawing.animation.AnimationColorBehavior)(this)).spr_u201D_;
               java.lang.String recoveredValue68 = "l";
               java.lang.String recoveredValue69 = "";
               float recoveredValue70 = ((com.spire.presentation.packages.sprhfr)(recoveredValue18)).spr_u2511__u253B_((java.lang.String)(recoveredValue68), (java.lang.String)(recoveredValue69), (float)(0.0F));
               float recoveredValue71 = (recoveredValue70 / 100.0F);
               ((com.spire.presentation.packages.sprwxq)(recoveredValue67)).spr_u2031_ = recoveredValue71;
               super.spr_u2022__u253A_((com.spire.presentation.packages.spragr)(arg0));
               return;
            }
         }
      }
   }

}
