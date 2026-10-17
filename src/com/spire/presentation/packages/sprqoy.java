package com.spire.presentation.packages;


import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.packages.spragp;
import com.spire.presentation.packages.sprecy;
import com.spire.presentation.packages.sprfhy;
import com.spire.presentation.packages.sprftca;
import com.spire.presentation.packages.sprhyx;
import com.spire.presentation.packages.sprigy;
import com.spire.presentation.packages.sprjoy;
import com.spire.presentation.packages.sprkqy;
import com.spire.presentation.packages.sprlny;
import com.spire.presentation.packages.sprmny;
import com.spire.presentation.packages.sprney;
import com.spire.presentation.packages.sprnwba;
import com.spire.presentation.packages.sprohy;
import com.spire.presentation.packages.sprqq;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtnx;
import com.spire.presentation.packages.sprufba;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprvfy;
import com.spire.presentation.packages.sprwmca;
import com.spire.presentation.packages.sprxxx;
import com.spire.presentation.packages.spryhs;
import com.spire.presentation.packages.sprzby;
import com.spire.presentation.ActiveSlide;
import com.spire.presentation.FontAlignmentType;
import com.spire.presentation.FontScheme;
import com.spire.presentation.PortionFormatEx;
import com.spire.presentation.TextAlignmentType;
import com.spire.presentation.TextBulletType;
import com.spire.presentation.TextFont;
import com.spire.presentation.TextParagraphProperties;
import com.spire.presentation.TextStyle;
import com.spire.presentation.TextUnderlineType;
import com.spire.presentation.TriState;
import com.spire.presentation.drawing.FillFormatType;

@sprtea
public class sprqoy {
   private static final sprusca spr_u201D_;
   private static spragp spr_u2031_ = new spragp();

   @sprtea
   public static short spr_u2533__u258D_/* $VF was: spr┳▍ */(float f) {
      return (short)(f * 8.0F);
   }

   @sprtea
   public static void spr_u2589__u258C_/* $VF was: spr▉▌ */(sprkqy sprkqy) {
      int i = !Float.isNaN(sprkqy.spr_u201D_) ? 1 : 0;
      int j = !Float.isNaN(sprkqy.spr_u2026_) ? 1 : 0;
      if (i != 0) {
         if (j != 0) {
            sprkqy.spr_u203C_ = spr_u2533__u258D_/* $VF was: spr┳▍ */(sprkqy.spr_u201D_);
            sprkqy.spr_u2031_ = (short)(sprkqy.spr_u203C_ + spr_u2533__u258D_/* $VF was: spr┳▍ */(sprkqy.spr_u2026_));
         } else {
            sprkqy.spr_u203C_ = spr_u2533__u258D_/* $VF was: spr┳▍ */(sprkqy.spr_u201D_);
            sprkqy.spr_u2031_ = sprkqy.spr_u203C_;
         }
      } else if (j != 0) {
         if (sprkqy.spr_u2026_ < 0.0F) {
            sprkqy.spr_u2031_ = spr_u2533__u258D_/* $VF was: spr┳▍ */(-sprkqy.spr_u2026_);
         }

         sprkqy.spr_u2031_ = spr_u2533__u258D_/* $VF was: spr┳▍ */(sprkqy.spr_u2026_);
         sprkqy.spr_u203C_ = (short)0;
      } else {
         sprkqy.spr_u2031_ = sprkqy.spr_u203C_ = null;
      }
   }

   @sprtea
   public static void spr_u322F__u20E0__u258C_(com.spire.presentation.PortionFormatEx arg0, com.spire.presentation.packages.sprney arg1, com.spire.presentation.packages.sprjoy arg2, com.spire.presentation.ActiveSlide arg3) {
      if (!(arg0 != null)) {
         return;
      }
      com.spire.presentation.TriState recoveredValue0 = ((com.spire.presentation.PortionFormatEx)(arg0)).isBold();
      int recoveredValue1 = ((com.spire.presentation.TriState)(recoveredValue0)).getValue();
      ((com.spire.presentation.packages.sprney)(arg1)).spr_u2504__u2586_((int)(recoveredValue1));
      com.spire.presentation.TriState recoveredValue2 = ((com.spire.presentation.PortionFormatEx)(arg0)).isItalic();
      int recoveredValue3 = ((com.spire.presentation.TriState)(recoveredValue2)).getValue();
      ((com.spire.presentation.packages.sprney)(arg1)).spr_u251E__u2586_((int)(recoveredValue3));
      com.spire.presentation.TextUnderlineType recoveredValue4 = ((com.spire.presentation.PortionFormatEx)(arg0)).getTextUnderlineType();
      com.spire.presentation.TextUnderlineType recoveredValue5 = com.spire.presentation.TextUnderlineType.UN_DEFINED;
      joinrecoveredValue6: {
if (((java.lang.Object)(recoveredValue4)) == ((java.lang.Object)(recoveredValue5))) {
         com.spire.presentation.TriState recoveredValue7 = com.spire.presentation.TriState.NULL;
         int recoveredValue8 = ((com.spire.presentation.TriState)(recoveredValue7)).getValue();
         ((com.spire.presentation.packages.sprney)(arg1)).spr_u250B__u2586_((int)(recoveredValue8));
         
         break joinrecoveredValue6;
      } else {
         com.spire.presentation.TextUnderlineType recoveredValue10 = ((com.spire.presentation.PortionFormatEx)(arg0)).getTextUnderlineType();
         com.spire.presentation.TextUnderlineType recoveredValue11 = com.spire.presentation.TextUnderlineType.NONE;
         int recoveredValue19;
         joinrecoveredValue12: {
   if (((java.lang.Object)(recoveredValue10)) == ((java.lang.Object)(recoveredValue11))) {
            com.spire.presentation.TriState recoveredValue13 = com.spire.presentation.TriState.FALSE;
            int recoveredValue14 = ((com.spire.presentation.TriState)(recoveredValue13)).getValue();
            recoveredValue19 = (int)(recoveredValue14);
            break joinrecoveredValue12;
         } else {
            com.spire.presentation.TriState recoveredValue16 = com.spire.presentation.TriState.TRUE;
            int recoveredValue17 = ((com.spire.presentation.TriState)(recoveredValue16)).getValue();
            recoveredValue19 = (int)(recoveredValue17);
            break joinrecoveredValue12;
         }
         }
         ((com.spire.presentation.packages.sprney)(arg1)).spr_u250B__u2586_((int)(recoveredValue19));
         
         break joinrecoveredValue6;
      }
      }
      com.spire.presentation.drawing.EffectDag recoveredValue21 = ((com.spire.presentation.PortionFormatEx)(arg0)).getEffectDag();
      com.spire.presentation.drawing.InnerShadowEffect recoveredValue22 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue21)).getInnerShadowEffect();
      int recoveredValue45;
      joinrecoveredValue23: {
if (recoveredValue22 != null) {
         com.spire.presentation.TriState recoveredValue24 = com.spire.presentation.TriState.TRUE;
         int recoveredValue25 = ((com.spire.presentation.TriState)(recoveredValue24)).getValue();
         recoveredValue45 = (int)(recoveredValue25);
         break joinrecoveredValue23;
      } else {
         com.spire.presentation.drawing.EffectDag recoveredValue27 = ((com.spire.presentation.PortionFormatEx)(arg0)).getEffectDag();
         com.spire.presentation.drawing.OuterShadowEffect recoveredValue28 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue27)).getOuterShadowEffect();
         if (recoveredValue28 != null) {
            com.spire.presentation.TriState recoveredValue29 = com.spire.presentation.TriState.TRUE;
            int recoveredValue30 = ((com.spire.presentation.TriState)(recoveredValue29)).getValue();
            recoveredValue45 = (int)(recoveredValue30);
            break joinrecoveredValue23;
         } else {
            com.spire.presentation.drawing.EffectDag recoveredValue32 = ((com.spire.presentation.PortionFormatEx)(arg0)).getEffectDag();
            com.spire.presentation.drawing.PresetShadow recoveredValue33 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue32)).getPresetShadowEffect();
            if (recoveredValue33 != null) {
               com.spire.presentation.TriState recoveredValue34 = com.spire.presentation.TriState.TRUE;
               int recoveredValue35 = ((com.spire.presentation.TriState)(recoveredValue34)).getValue();
               recoveredValue45 = (int)(recoveredValue35);
               break joinrecoveredValue23;
            } else {
               com.spire.presentation.drawing.EffectDag recoveredValue37 = ((com.spire.presentation.PortionFormatEx)(arg0)).getEffectDag();
               boolean recoveredValue38 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue37)).spr_u2026_;
               if ((recoveredValue38 ? 1 : 0) == 0) {
                  com.spire.presentation.TriState recoveredValue39 = com.spire.presentation.TriState.NULL;
                  int recoveredValue40 = ((com.spire.presentation.TriState)(recoveredValue39)).getValue();
                  recoveredValue45 = (int)(recoveredValue40);
                  break joinrecoveredValue23;
               } else {
                  com.spire.presentation.TriState recoveredValue42 = com.spire.presentation.TriState.TRUE;
                  int recoveredValue43 = ((com.spire.presentation.TriState)(recoveredValue42)).getValue();
                  recoveredValue45 = (int)(recoveredValue43);
                  break joinrecoveredValue23;
               }
            }
         }
      }
      }
      ((com.spire.presentation.packages.sprney)(arg1)).spr_u2157__u2586_((int)(recoveredValue45));
      com.spire.presentation.TriState recoveredValue46 = ((com.spire.presentation.PortionFormatEx)(arg0)).getKumimoji();
      int recoveredValue47 = ((com.spire.presentation.TriState)(recoveredValue46)).getValue();
      ((com.spire.presentation.packages.sprney)(arg1)).spr_u25A5__u2586_((int)(recoveredValue47));
      com.spire.presentation.packages.sprevx recoveredValue48 = com.spire.presentation.packages.sprtnx.spr_u2158__u2584_((com.spire.presentation.packages.sprjoy)(arg2));
      com.spire.presentation.packages.sprevx recoveredValue49 = recoveredValue48;
      java.lang.Object recoveredValue50 = null;
      com.spire.presentation.packages.sprxmy recoveredValue51 = ((com.spire.presentation.packages.sprjoy)(arg2)).spr_u2022_;
      com.spire.presentation.packages.sprwmca recoveredValue63;
      joinrecoveredValue52: {
if (recoveredValue51 == null) {
         recoveredValue63 = (com.spire.presentation.packages.sprwmca)((com.spire.presentation.packages.sprwmca)(recoveredValue50));
         break joinrecoveredValue52;
      } else {
         com.spire.presentation.packages.sprxmy recoveredValue54 = ((com.spire.presentation.packages.sprjoy)(arg2)).spr_u2022_;
         com.spire.presentation.ActiveSlide recoveredValue55 = ((com.spire.presentation.packages.sprxmy)(recoveredValue54)).spr_u2511__u258E_();
         boolean recoveredValue56 = ((java.lang.Object)(recoveredValue55) instanceof com.spire.presentation.packages.sprwmca);
         if ((recoveredValue56 ? 1 : 0) == 0) {
            recoveredValue63 = (com.spire.presentation.packages.sprwmca)((com.spire.presentation.packages.sprwmca)(recoveredValue50));
            break joinrecoveredValue52;
         } else {
            com.spire.presentation.packages.sprxmy recoveredValue58 = ((com.spire.presentation.packages.sprjoy)(arg2)).spr_u2022_;
            com.spire.presentation.ActiveSlide recoveredValue59 = ((com.spire.presentation.packages.sprxmy)(recoveredValue58)).spr_u2511__u258E_();
            com.spire.presentation.packages.sprwmca recoveredValue60 = (com.spire.presentation.packages.sprwmca)((java.lang.Object)(recoveredValue59));
            com.spire.presentation.packages.sprwmca recoveredValue61 = recoveredValue60;
            recoveredValue63 = (com.spire.presentation.packages.sprwmca)(recoveredValue61);
            break joinrecoveredValue52;
         }
      }
      }
      com.spire.presentation.TextFont recoveredValue64 = ((com.spire.presentation.PortionFormatEx)(arg0)).getLatinFont();
      joinrecoveredValue65: {
if (recoveredValue64 == null) {
         
         break joinrecoveredValue65;
      } else {
         java.lang.String recoveredValue124;
         java.lang.String recoveredValue125;
         joinrecoveredValue67: {
   if (arg3 == null) {
            if (recoveredValue63 == null) {
               com.spire.presentation.TextFont recoveredValue68 = ((com.spire.presentation.PortionFormatEx)(arg0)).getLatinFont();
               com.spire.presentation.packages.sprrbca recoveredValue69 = ((com.spire.presentation.packages.sprjoy)(arg2)).spr_u2339__u258E_();
               com.spire.presentation.collections.MasterSlideCollection recoveredValue70 = ((com.spire.presentation.packages.sprrbca)(recoveredValue69)).spr_u2511__u322E__u20DE_();
               com.spire.presentation.IMasterSlide recoveredValue71 = ((com.spire.presentation.collections.MasterSlideCollection)(recoveredValue70)).get((int)(0));
               com.spire.presentation.Theme recoveredValue72 = ((com.spire.presentation.IMasterSlide)(recoveredValue71)).getTheme();
               com.spire.presentation.FontScheme recoveredValue73 = ((com.spire.presentation.Theme)(recoveredValue72)).getFontScheme();
               java.lang.String recoveredValue74 = com.spire.presentation.packages.sprqoy.spr_u2589__u258D_((com.spire.presentation.TextFont)(recoveredValue68), (com.spire.presentation.FontScheme)(recoveredValue73));
               java.lang.String recoveredValue75 = recoveredValue74;
               recoveredValue124 = (java.lang.String)(recoveredValue75);
   recoveredValue125 = (java.lang.String)(recoveredValue74);
               break joinrecoveredValue67;
            } else {
               com.spire.presentation.TextFont recoveredValue77 = ((com.spire.presentation.PortionFormatEx)(arg0)).getLatinFont();
               com.spire.presentation.Theme recoveredValue78 = ((com.spire.presentation.packages.sprwmca)(recoveredValue63)).getTheme();
               com.spire.presentation.FontScheme recoveredValue79 = ((com.spire.presentation.Theme)(recoveredValue78)).getFontScheme();
               java.lang.String recoveredValue80 = com.spire.presentation.packages.sprqoy.spr_u2589__u258D_((com.spire.presentation.TextFont)(recoveredValue77), (com.spire.presentation.FontScheme)(recoveredValue79));
               java.lang.String recoveredValue81 = recoveredValue80;
               recoveredValue124 = (java.lang.String)(recoveredValue81);
   recoveredValue125 = (java.lang.String)(recoveredValue80);
               break joinrecoveredValue67;
            }
         } else {
            boolean recoveredValue83 = ((java.lang.Object)(arg3) instanceof com.spire.presentation.packages.sprnwba);
            if ((recoveredValue83 ? 1 : 0) == 0) {
               if (recoveredValue63 == null) {
                  com.spire.presentation.TextFont recoveredValue84 = ((com.spire.presentation.PortionFormatEx)(arg0)).getLatinFont();
                  com.spire.presentation.packages.sprrbca recoveredValue85 = ((com.spire.presentation.packages.sprjoy)(arg2)).spr_u2339__u258E_();
                  com.spire.presentation.collections.MasterSlideCollection recoveredValue86 = ((com.spire.presentation.packages.sprrbca)(recoveredValue85)).spr_u2511__u322E__u20DE_();
                  com.spire.presentation.IMasterSlide recoveredValue87 = ((com.spire.presentation.collections.MasterSlideCollection)(recoveredValue86)).get((int)(0));
                  com.spire.presentation.Theme recoveredValue88 = ((com.spire.presentation.IMasterSlide)(recoveredValue87)).getTheme();
                  com.spire.presentation.FontScheme recoveredValue89 = ((com.spire.presentation.Theme)(recoveredValue88)).getFontScheme();
                  java.lang.String recoveredValue90 = com.spire.presentation.packages.sprqoy.spr_u2589__u258D_((com.spire.presentation.TextFont)(recoveredValue84), (com.spire.presentation.FontScheme)(recoveredValue89));
                  java.lang.String recoveredValue91 = recoveredValue90;
                  recoveredValue124 = (java.lang.String)(recoveredValue91);
   recoveredValue125 = (java.lang.String)(recoveredValue90);
                  break joinrecoveredValue67;
               } else {
                  com.spire.presentation.TextFont recoveredValue93 = ((com.spire.presentation.PortionFormatEx)(arg0)).getLatinFont();
                  com.spire.presentation.Theme recoveredValue94 = ((com.spire.presentation.packages.sprwmca)(recoveredValue63)).getTheme();
                  com.spire.presentation.FontScheme recoveredValue95 = ((com.spire.presentation.Theme)(recoveredValue94)).getFontScheme();
                  java.lang.String recoveredValue96 = com.spire.presentation.packages.sprqoy.spr_u2589__u258D_((com.spire.presentation.TextFont)(recoveredValue93), (com.spire.presentation.FontScheme)(recoveredValue95));
                  java.lang.String recoveredValue97 = recoveredValue96;
                  recoveredValue124 = (java.lang.String)(recoveredValue97);
   recoveredValue125 = (java.lang.String)(recoveredValue96);
                  break joinrecoveredValue67;
               }
            } else {
               com.spire.presentation.ActiveSlide[] recoveredValue99 = ((com.spire.presentation.ActiveSlide)(arg3)).spr_u2327__u2154_();
               int recoveredValue100 = recoveredValue99.length;
               if (recoveredValue100 <= 1) {
                  if (recoveredValue63 == null) {
                     com.spire.presentation.TextFont recoveredValue101 = ((com.spire.presentation.PortionFormatEx)(arg0)).getLatinFont();
                     com.spire.presentation.packages.sprrbca recoveredValue102 = ((com.spire.presentation.packages.sprjoy)(arg2)).spr_u2339__u258E_();
                     com.spire.presentation.collections.MasterSlideCollection recoveredValue103 = ((com.spire.presentation.packages.sprrbca)(recoveredValue102)).spr_u2511__u322E__u20DE_();
                     com.spire.presentation.IMasterSlide recoveredValue104 = ((com.spire.presentation.collections.MasterSlideCollection)(recoveredValue103)).get((int)(0));
                     com.spire.presentation.Theme recoveredValue105 = ((com.spire.presentation.IMasterSlide)(recoveredValue104)).getTheme();
                     com.spire.presentation.FontScheme recoveredValue106 = ((com.spire.presentation.Theme)(recoveredValue105)).getFontScheme();
                     java.lang.String recoveredValue107 = com.spire.presentation.packages.sprqoy.spr_u2589__u258D_((com.spire.presentation.TextFont)(recoveredValue101), (com.spire.presentation.FontScheme)(recoveredValue106));
                     java.lang.String recoveredValue108 = recoveredValue107;
                     recoveredValue124 = (java.lang.String)(recoveredValue108);
   recoveredValue125 = (java.lang.String)(recoveredValue107);
                     break joinrecoveredValue67;
                  } else {
                     com.spire.presentation.TextFont recoveredValue110 = ((com.spire.presentation.PortionFormatEx)(arg0)).getLatinFont();
                     com.spire.presentation.Theme recoveredValue111 = ((com.spire.presentation.packages.sprwmca)(recoveredValue63)).getTheme();
                     com.spire.presentation.FontScheme recoveredValue112 = ((com.spire.presentation.Theme)(recoveredValue111)).getFontScheme();
                     java.lang.String recoveredValue113 = com.spire.presentation.packages.sprqoy.spr_u2589__u258D_((com.spire.presentation.TextFont)(recoveredValue110), (com.spire.presentation.FontScheme)(recoveredValue112));
                     java.lang.String recoveredValue114 = recoveredValue113;
                     recoveredValue124 = (java.lang.String)(recoveredValue114);
   recoveredValue125 = (java.lang.String)(recoveredValue113);
                     break joinrecoveredValue67;
                  }
               } else {
                  com.spire.presentation.TextFont recoveredValue116 = ((com.spire.presentation.PortionFormatEx)(arg0)).getLatinFont();
                  com.spire.presentation.ActiveSlide[] recoveredValue117 = ((com.spire.presentation.ActiveSlide)(arg3)).spr_u2327__u2154_();
                  com.spire.presentation.ActiveSlide recoveredValue118 = recoveredValue117[1];
                  com.spire.presentation.Theme recoveredValue119 = ((com.spire.presentation.ActiveSlide)(recoveredValue118)).getTheme();
                  com.spire.presentation.FontScheme recoveredValue120 = ((com.spire.presentation.Theme)(recoveredValue119)).getFontScheme();
                  java.lang.String recoveredValue121 = com.spire.presentation.packages.sprqoy.spr_u2589__u258D_((com.spire.presentation.TextFont)(recoveredValue116), (com.spire.presentation.FontScheme)(recoveredValue120));
                  java.lang.String recoveredValue122 = recoveredValue121;
                  recoveredValue124 = (java.lang.String)(recoveredValue122);
   recoveredValue125 = (java.lang.String)(recoveredValue121);
                  break joinrecoveredValue67;
               }
            }
         }
         }
         com.spire.presentation.TextFont recoveredValue126 = ((com.spire.presentation.PortionFormatEx)(arg0)).getLatinFont();
         java.lang.String recoveredValue127 = ((com.spire.presentation.TextFont)(recoveredValue126)).getFontName();
         boolean recoveredValue128 = ((java.lang.String)(recoveredValue125)).equals((java.lang.Object)(recoveredValue127));
         if ((recoveredValue128 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprftca recoveredValue129 = com.spire.presentation.packages.sprftca.LATIN;
            int recoveredValue130 = ((com.spire.presentation.packages.sprftca)(recoveredValue129)).spr_u2540_();
            com.spire.presentation.TextFont recoveredValue132 = new com.spire.presentation.TextFont((java.lang.String)(recoveredValue124));
            int recoveredValue133 = ((com.spire.presentation.packages.sprevx)(recoveredValue49)).spr_u252B__u2584_((int)(recoveredValue130), (com.spire.presentation.TextFont)(recoveredValue132));
            int recoveredValue134 = (recoveredValue133 & 65535);
            int recoveredValue135 = recoveredValue134;
            com.spire.presentation.packages.sprtyo recoveredValue136 = ((com.spire.presentation.packages.sprevx)(recoveredValue49)).spr_u2520__u2584_();
            java.lang.Integer recoveredValue137 = java.lang.Integer.valueOf((int)(recoveredValue135));
            boolean recoveredValue138 = ((com.spire.presentation.packages.sprtyo)(recoveredValue136)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue137));
            int recoveredValue148;
            joinrecoveredValue139: {
      if ((recoveredValue138 ? 1 : 0) == 0) {
               recoveredValue148 = (int)(0);
               break joinrecoveredValue139;
            } else {
               com.spire.presentation.packages.sprtyo recoveredValue141 = ((com.spire.presentation.packages.sprevx)(recoveredValue49)).spr_u2520__u2584_();
               java.lang.Integer recoveredValue142 = java.lang.Integer.valueOf((int)(recoveredValue135));
               java.lang.Object recoveredValue143 = ((com.spire.presentation.packages.sprtyo)(recoveredValue141)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue142));
               java.lang.Integer recoveredValue144 = (java.lang.Integer)((java.lang.Object)(recoveredValue143));
               int recoveredValue145 = ((java.lang.Integer)(recoveredValue144)).intValue();
               int recoveredValue146 = (recoveredValue145 & 65535);
               recoveredValue148 = (int)(recoveredValue146);
               break joinrecoveredValue139;
            }
            }
            java.lang.Integer recoveredValue149 = java.lang.Integer.valueOf((int)(recoveredValue148));
            ((com.spire.presentation.packages.sprney)(arg1)).spr_u25A2__u2586_((java.lang.Integer)(recoveredValue149));
            
            break joinrecoveredValue65;
         } else {
            com.spire.presentation.packages.sprftca recoveredValue151 = com.spire.presentation.packages.sprftca.LATIN;
            int recoveredValue152 = ((com.spire.presentation.packages.sprftca)(recoveredValue151)).spr_u2540_();
            com.spire.presentation.TextFont recoveredValue153 = ((com.spire.presentation.PortionFormatEx)(arg0)).getLatinFont();
            int recoveredValue154 = ((com.spire.presentation.packages.sprevx)(recoveredValue49)).spr_u252B__u2584_((int)(recoveredValue152), (com.spire.presentation.TextFont)(recoveredValue153));
            int recoveredValue155 = (recoveredValue154 & 65535);
            int recoveredValue156 = recoveredValue155;
            com.spire.presentation.packages.sprtyo recoveredValue157 = ((com.spire.presentation.packages.sprevx)(recoveredValue49)).spr_u2520__u2584_();
            java.lang.Integer recoveredValue158 = java.lang.Integer.valueOf((int)(recoveredValue156));
            boolean recoveredValue159 = ((com.spire.presentation.packages.sprtyo)(recoveredValue157)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue158));
            int recoveredValue169;
            joinrecoveredValue160: {
      if ((recoveredValue159 ? 1 : 0) == 0) {
               recoveredValue169 = (int)(0);
               break joinrecoveredValue160;
            } else {
               com.spire.presentation.packages.sprtyo recoveredValue162 = ((com.spire.presentation.packages.sprevx)(recoveredValue49)).spr_u2520__u2584_();
               java.lang.Integer recoveredValue163 = java.lang.Integer.valueOf((int)(recoveredValue156));
               java.lang.Object recoveredValue164 = ((com.spire.presentation.packages.sprtyo)(recoveredValue162)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue163));
               java.lang.Integer recoveredValue165 = (java.lang.Integer)((java.lang.Object)(recoveredValue164));
               int recoveredValue166 = ((java.lang.Integer)(recoveredValue165)).intValue();
               int recoveredValue167 = (recoveredValue166 & 65535);
               recoveredValue169 = (int)(recoveredValue167);
               break joinrecoveredValue160;
            }
            }
            java.lang.Integer recoveredValue170 = java.lang.Integer.valueOf((int)(recoveredValue169));
            ((com.spire.presentation.packages.sprney)(arg1)).spr_u25A2__u2586_((java.lang.Integer)(recoveredValue170));
            
            break joinrecoveredValue65;
         }
      }
      }
      com.spire.presentation.TextFont recoveredValue172 = ((com.spire.presentation.PortionFormatEx)(arg0)).getEastAsianFont();
      joinrecoveredValue173: {
if (recoveredValue172 == null) {
         
         break joinrecoveredValue173;
      } else {
         java.lang.String recoveredValue249;
         java.lang.String recoveredValue250;
         joinrecoveredValue175: {
   if (arg3 == null) {
            if (recoveredValue63 == null) {
               com.spire.presentation.TextFont recoveredValue176 = ((com.spire.presentation.PortionFormatEx)(arg0)).getEastAsianFont();
               com.spire.presentation.packages.sprrbca recoveredValue177 = ((com.spire.presentation.packages.sprjoy)(arg2)).spr_u2339__u258E_();
               com.spire.presentation.collections.MasterSlideCollection recoveredValue178 = ((com.spire.presentation.packages.sprrbca)(recoveredValue177)).spr_u2511__u322E__u20DE_();
               com.spire.presentation.IMasterSlide recoveredValue179 = ((com.spire.presentation.collections.MasterSlideCollection)(recoveredValue178)).get((int)(0));
               com.spire.presentation.Theme recoveredValue180 = ((com.spire.presentation.IMasterSlide)(recoveredValue179)).getTheme();
               com.spire.presentation.FontScheme recoveredValue181 = ((com.spire.presentation.Theme)(recoveredValue180)).getFontScheme();
               java.lang.String recoveredValue182 = com.spire.presentation.packages.sprqoy.spr_u2589__u258D_((com.spire.presentation.TextFont)(recoveredValue176), (com.spire.presentation.FontScheme)(recoveredValue181));
               java.lang.String recoveredValue183 = recoveredValue182;
               recoveredValue249 = (java.lang.String)(recoveredValue183);
   recoveredValue250 = (java.lang.String)(recoveredValue183);
               break joinrecoveredValue175;
            } else {
               com.spire.presentation.TextFont recoveredValue185 = ((com.spire.presentation.PortionFormatEx)(arg0)).getLatinFont();
               com.spire.presentation.Theme recoveredValue186 = ((com.spire.presentation.packages.sprwmca)(recoveredValue63)).getTheme();
               com.spire.presentation.FontScheme recoveredValue187 = ((com.spire.presentation.Theme)(recoveredValue186)).getFontScheme();
               java.lang.String recoveredValue188 = com.spire.presentation.packages.sprqoy.spr_u2589__u258D_((com.spire.presentation.TextFont)(recoveredValue185), (com.spire.presentation.FontScheme)(recoveredValue187));
               java.lang.String recoveredValue189 = recoveredValue188;
               recoveredValue249 = (java.lang.String)(recoveredValue189);
   recoveredValue250 = (java.lang.String)(recoveredValue188);
               break joinrecoveredValue175;
            }
         } else {
            boolean recoveredValue191 = ((java.lang.Object)(arg3) instanceof com.spire.presentation.packages.sprnwba);
            if ((recoveredValue191 ? 1 : 0) == 0) {
               if (recoveredValue63 == null) {
                  com.spire.presentation.TextFont recoveredValue192 = ((com.spire.presentation.PortionFormatEx)(arg0)).getEastAsianFont();
                  com.spire.presentation.packages.sprrbca recoveredValue193 = ((com.spire.presentation.packages.sprjoy)(arg2)).spr_u2339__u258E_();
                  com.spire.presentation.collections.MasterSlideCollection recoveredValue194 = ((com.spire.presentation.packages.sprrbca)(recoveredValue193)).spr_u2511__u322E__u20DE_();
                  com.spire.presentation.IMasterSlide recoveredValue195 = ((com.spire.presentation.collections.MasterSlideCollection)(recoveredValue194)).get((int)(0));
                  com.spire.presentation.Theme recoveredValue196 = ((com.spire.presentation.IMasterSlide)(recoveredValue195)).getTheme();
                  com.spire.presentation.FontScheme recoveredValue197 = ((com.spire.presentation.Theme)(recoveredValue196)).getFontScheme();
                  java.lang.String recoveredValue198 = com.spire.presentation.packages.sprqoy.spr_u2589__u258D_((com.spire.presentation.TextFont)(recoveredValue192), (com.spire.presentation.FontScheme)(recoveredValue197));
                  java.lang.String recoveredValue199 = recoveredValue198;
                  recoveredValue249 = (java.lang.String)(recoveredValue199);
   recoveredValue250 = (java.lang.String)(recoveredValue199);
                  break joinrecoveredValue175;
               } else {
                  com.spire.presentation.TextFont recoveredValue201 = ((com.spire.presentation.PortionFormatEx)(arg0)).getLatinFont();
                  com.spire.presentation.Theme recoveredValue202 = ((com.spire.presentation.packages.sprwmca)(recoveredValue63)).getTheme();
                  com.spire.presentation.FontScheme recoveredValue203 = ((com.spire.presentation.Theme)(recoveredValue202)).getFontScheme();
                  java.lang.String recoveredValue204 = com.spire.presentation.packages.sprqoy.spr_u2589__u258D_((com.spire.presentation.TextFont)(recoveredValue201), (com.spire.presentation.FontScheme)(recoveredValue203));
                  java.lang.String recoveredValue205 = recoveredValue204;
                  recoveredValue249 = (java.lang.String)(recoveredValue205);
   recoveredValue250 = (java.lang.String)(recoveredValue204);
                  break joinrecoveredValue175;
               }
            } else {
               com.spire.presentation.ActiveSlide[] recoveredValue207 = ((com.spire.presentation.ActiveSlide)(arg3)).spr_u2327__u2154_();
               int recoveredValue208 = recoveredValue207.length;
               if (recoveredValue208 <= 1) {
                  if (recoveredValue63 == null) {
                     com.spire.presentation.TextFont recoveredValue209 = ((com.spire.presentation.PortionFormatEx)(arg0)).getEastAsianFont();
                     com.spire.presentation.packages.sprrbca recoveredValue210 = ((com.spire.presentation.packages.sprjoy)(arg2)).spr_u2339__u258E_();
                     com.spire.presentation.collections.MasterSlideCollection recoveredValue211 = ((com.spire.presentation.packages.sprrbca)(recoveredValue210)).spr_u2511__u322E__u20DE_();
                     com.spire.presentation.IMasterSlide recoveredValue212 = ((com.spire.presentation.collections.MasterSlideCollection)(recoveredValue211)).get((int)(0));
                     com.spire.presentation.Theme recoveredValue213 = ((com.spire.presentation.IMasterSlide)(recoveredValue212)).getTheme();
                     com.spire.presentation.FontScheme recoveredValue214 = ((com.spire.presentation.Theme)(recoveredValue213)).getFontScheme();
                     java.lang.String recoveredValue215 = com.spire.presentation.packages.sprqoy.spr_u2589__u258D_((com.spire.presentation.TextFont)(recoveredValue209), (com.spire.presentation.FontScheme)(recoveredValue214));
                     java.lang.String recoveredValue216 = recoveredValue215;
                     recoveredValue249 = (java.lang.String)(recoveredValue216);
   recoveredValue250 = (java.lang.String)(recoveredValue216);
                     break joinrecoveredValue175;
                  } else {
                     com.spire.presentation.TextFont recoveredValue218 = ((com.spire.presentation.PortionFormatEx)(arg0)).getLatinFont();
                     com.spire.presentation.Theme recoveredValue219 = ((com.spire.presentation.packages.sprwmca)(recoveredValue63)).getTheme();
                     com.spire.presentation.FontScheme recoveredValue220 = ((com.spire.presentation.Theme)(recoveredValue219)).getFontScheme();
                     java.lang.String recoveredValue221 = com.spire.presentation.packages.sprqoy.spr_u2589__u258D_((com.spire.presentation.TextFont)(recoveredValue218), (com.spire.presentation.FontScheme)(recoveredValue220));
                     java.lang.String recoveredValue222 = recoveredValue221;
                     recoveredValue249 = (java.lang.String)(recoveredValue222);
   recoveredValue250 = (java.lang.String)(recoveredValue221);
                     break joinrecoveredValue175;
                  }
               } else {
                  com.spire.presentation.ActiveSlide[] recoveredValue224 = ((com.spire.presentation.ActiveSlide)(arg3)).spr_u2327__u2154_();
                  com.spire.presentation.ActiveSlide recoveredValue225 = recoveredValue224[1];
                  com.spire.presentation.Theme recoveredValue226 = ((com.spire.presentation.ActiveSlide)(recoveredValue225)).getTheme();
                  com.spire.presentation.FontScheme recoveredValue227 = ((com.spire.presentation.Theme)(recoveredValue226)).getFontScheme();
                  java.lang.String recoveredValue228 = com.spire.presentation.packages.sprqoy.spr_u25D1__u258C_((com.spire.presentation.PortionFormatEx)(arg0), (com.spire.presentation.FontScheme)(recoveredValue227));
                  java.lang.String recoveredValue229 = recoveredValue228;
                  if (recoveredValue228 == null) {
                     com.spire.presentation.TextFont recoveredValue230 = ((com.spire.presentation.PortionFormatEx)(arg0)).getEastAsianFont();
                     com.spire.presentation.ActiveSlide[] recoveredValue231 = ((com.spire.presentation.ActiveSlide)(arg3)).spr_u2327__u2154_();
                     com.spire.presentation.ActiveSlide recoveredValue232 = recoveredValue231[1];
                     com.spire.presentation.Theme recoveredValue233 = ((com.spire.presentation.ActiveSlide)(recoveredValue232)).getTheme();
                     com.spire.presentation.FontScheme recoveredValue234 = ((com.spire.presentation.Theme)(recoveredValue233)).getFontScheme();
                     java.lang.String recoveredValue235 = com.spire.presentation.packages.sprqoy.spr_u2589__u258D_((com.spire.presentation.TextFont)(recoveredValue230), (com.spire.presentation.FontScheme)(recoveredValue234));
                     java.lang.String recoveredValue236 = recoveredValue235;
                     recoveredValue249 = (java.lang.String)(recoveredValue236);
   recoveredValue250 = (java.lang.String)(recoveredValue235);
                     break joinrecoveredValue175;
                  } else {
                     java.lang.String recoveredValue238 = "";
                     boolean recoveredValue239 = ((java.lang.String)(recoveredValue229)).equals((java.lang.Object)(recoveredValue238));
                     if ((recoveredValue239 ? 1 : 0) == 0) {
                        recoveredValue249 = (java.lang.String)(recoveredValue229);
   recoveredValue250 = (java.lang.String)(recoveredValue229);
                        break joinrecoveredValue175;
                     } else {
                        com.spire.presentation.TextFont recoveredValue241 = ((com.spire.presentation.PortionFormatEx)(arg0)).getEastAsianFont();
                        com.spire.presentation.ActiveSlide[] recoveredValue242 = ((com.spire.presentation.ActiveSlide)(arg3)).spr_u2327__u2154_();
                        com.spire.presentation.ActiveSlide recoveredValue243 = recoveredValue242[1];
                        com.spire.presentation.Theme recoveredValue244 = ((com.spire.presentation.ActiveSlide)(recoveredValue243)).getTheme();
                        com.spire.presentation.FontScheme recoveredValue245 = ((com.spire.presentation.Theme)(recoveredValue244)).getFontScheme();
                        java.lang.String recoveredValue246 = com.spire.presentation.packages.sprqoy.spr_u2589__u258D_((com.spire.presentation.TextFont)(recoveredValue241), (com.spire.presentation.FontScheme)(recoveredValue245));
                        java.lang.String recoveredValue247 = recoveredValue246;
                        recoveredValue249 = (java.lang.String)(recoveredValue247);
   recoveredValue250 = (java.lang.String)(recoveredValue246);
                        break joinrecoveredValue175;
                     }
                  }
               }
            }
         }
         }
         com.spire.presentation.TextFont recoveredValue251 = ((com.spire.presentation.PortionFormatEx)(arg0)).getEastAsianFont();
         java.lang.String recoveredValue252 = ((com.spire.presentation.TextFont)(recoveredValue251)).getFontName();
         boolean recoveredValue253 = ((java.lang.String)(recoveredValue250)).equals((java.lang.Object)(recoveredValue252));
         if ((recoveredValue253 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprftca recoveredValue254 = com.spire.presentation.packages.sprftca.EAST_ASIAN;
            int recoveredValue255 = ((com.spire.presentation.packages.sprftca)(recoveredValue254)).spr_u2540_();
            com.spire.presentation.TextFont recoveredValue257 = new com.spire.presentation.TextFont((java.lang.String)(recoveredValue249));
            int recoveredValue258 = ((com.spire.presentation.packages.sprevx)(recoveredValue49)).spr_u252B__u2584_((int)(recoveredValue255), (com.spire.presentation.TextFont)(recoveredValue257));
            int recoveredValue259 = (recoveredValue258 & 65535);
            int recoveredValue260 = recoveredValue259;
            com.spire.presentation.packages.sprtyo recoveredValue261 = ((com.spire.presentation.packages.sprevx)(recoveredValue49)).spr_u2520__u2584_();
            java.lang.Integer recoveredValue262 = java.lang.Integer.valueOf((int)(recoveredValue260));
            boolean recoveredValue263 = ((com.spire.presentation.packages.sprtyo)(recoveredValue261)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue262));
            int recoveredValue273;
            joinrecoveredValue264: {
      if ((recoveredValue263 ? 1 : 0) == 0) {
               recoveredValue273 = (int)(0);
               break joinrecoveredValue264;
            } else {
               com.spire.presentation.packages.sprtyo recoveredValue266 = ((com.spire.presentation.packages.sprevx)(recoveredValue49)).spr_u2520__u2584_();
               java.lang.Integer recoveredValue267 = java.lang.Integer.valueOf((int)(recoveredValue260));
               java.lang.Object recoveredValue268 = ((com.spire.presentation.packages.sprtyo)(recoveredValue266)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue267));
               java.lang.Integer recoveredValue269 = (java.lang.Integer)((java.lang.Object)(recoveredValue268));
               int recoveredValue270 = ((java.lang.Integer)(recoveredValue269)).intValue();
               int recoveredValue271 = (recoveredValue270 & 65535);
               recoveredValue273 = (int)(recoveredValue271);
               break joinrecoveredValue264;
            }
            }
            java.lang.Integer recoveredValue274 = java.lang.Integer.valueOf((int)(recoveredValue273));
            ((com.spire.presentation.packages.sprney)(arg1)).spr_u2156__u2585_((java.lang.Integer)(recoveredValue274));
            
            break joinrecoveredValue173;
         } else {
            com.spire.presentation.packages.sprftca recoveredValue276 = com.spire.presentation.packages.sprftca.EAST_ASIAN;
            int recoveredValue277 = ((com.spire.presentation.packages.sprftca)(recoveredValue276)).spr_u2540_();
            com.spire.presentation.TextFont recoveredValue278 = ((com.spire.presentation.PortionFormatEx)(arg0)).getEastAsianFont();
            int recoveredValue279 = ((com.spire.presentation.packages.sprevx)(recoveredValue49)).spr_u252B__u2584_((int)(recoveredValue277), (com.spire.presentation.TextFont)(recoveredValue278));
            int recoveredValue280 = (recoveredValue279 & 65535);
            int recoveredValue281 = recoveredValue280;
            com.spire.presentation.packages.sprtyo recoveredValue282 = ((com.spire.presentation.packages.sprevx)(recoveredValue49)).spr_u2520__u2584_();
            java.lang.Integer recoveredValue283 = java.lang.Integer.valueOf((int)(recoveredValue281));
            boolean recoveredValue284 = ((com.spire.presentation.packages.sprtyo)(recoveredValue282)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue283));
            int recoveredValue294;
            joinrecoveredValue285: {
      if ((recoveredValue284 ? 1 : 0) == 0) {
               recoveredValue294 = (int)(0);
               break joinrecoveredValue285;
            } else {
               com.spire.presentation.packages.sprtyo recoveredValue287 = ((com.spire.presentation.packages.sprevx)(recoveredValue49)).spr_u2520__u2584_();
               java.lang.Integer recoveredValue288 = java.lang.Integer.valueOf((int)(recoveredValue281));
               java.lang.Object recoveredValue289 = ((com.spire.presentation.packages.sprtyo)(recoveredValue287)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue288));
               java.lang.Integer recoveredValue290 = (java.lang.Integer)((java.lang.Object)(recoveredValue289));
               int recoveredValue291 = ((java.lang.Integer)(recoveredValue290)).intValue();
               int recoveredValue292 = (recoveredValue291 & 65535);
               recoveredValue294 = (int)(recoveredValue292);
               break joinrecoveredValue285;
            }
            }
            java.lang.Integer recoveredValue295 = java.lang.Integer.valueOf((int)(recoveredValue294));
            ((com.spire.presentation.packages.sprney)(arg1)).spr_u2156__u2585_((java.lang.Integer)(recoveredValue295));
            
            break joinrecoveredValue173;
         }
      }
      }
      com.spire.presentation.TextFont recoveredValue297 = ((com.spire.presentation.PortionFormatEx)(arg0)).getSymbolFont();
      joinrecoveredValue298: {
if (recoveredValue297 == null) {
         
         break joinrecoveredValue298;
      } else {
         com.spire.presentation.packages.sprftca recoveredValue300 = com.spire.presentation.packages.sprftca.LATIN;
         int recoveredValue301 = ((com.spire.presentation.packages.sprftca)(recoveredValue300)).spr_u2540_();
         com.spire.presentation.TextFont recoveredValue302 = ((com.spire.presentation.PortionFormatEx)(arg0)).getSymbolFont();
         int recoveredValue303 = ((com.spire.presentation.packages.sprevx)(recoveredValue49)).spr_u252B__u2584_((int)(recoveredValue301), (com.spire.presentation.TextFont)(recoveredValue302));
         int recoveredValue304 = (recoveredValue303 & 65535);
         int recoveredValue305 = recoveredValue304;
         com.spire.presentation.packages.sprtyo recoveredValue306 = ((com.spire.presentation.packages.sprevx)(recoveredValue49)).spr_u2520__u2584_();
         java.lang.Integer recoveredValue307 = java.lang.Integer.valueOf((int)(recoveredValue305));
         boolean recoveredValue308 = ((com.spire.presentation.packages.sprtyo)(recoveredValue306)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue307));
         int recoveredValue318;
         joinrecoveredValue309: {
   if ((recoveredValue308 ? 1 : 0) == 0) {
            recoveredValue318 = (int)(0);
            break joinrecoveredValue309;
         } else {
            com.spire.presentation.packages.sprtyo recoveredValue311 = ((com.spire.presentation.packages.sprevx)(recoveredValue49)).spr_u2520__u2584_();
            java.lang.Integer recoveredValue312 = java.lang.Integer.valueOf((int)(recoveredValue305));
            java.lang.Object recoveredValue313 = ((com.spire.presentation.packages.sprtyo)(recoveredValue311)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue312));
            java.lang.Integer recoveredValue314 = (java.lang.Integer)((java.lang.Object)(recoveredValue313));
            int recoveredValue315 = ((java.lang.Integer)(recoveredValue314)).intValue();
            int recoveredValue316 = (recoveredValue315 & 65535);
            recoveredValue318 = (int)(recoveredValue316);
            break joinrecoveredValue309;
         }
         }
         java.lang.Integer recoveredValue319 = java.lang.Integer.valueOf((int)(recoveredValue318));
         ((com.spire.presentation.packages.sprney)(arg1)).spr_u2508__u2586_((java.lang.Integer)(recoveredValue319));
         
         break joinrecoveredValue298;
      }
      }
      float recoveredValue321 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFontHeight();
      boolean recoveredValue322 = java.lang.Float.isNaN((float)(recoveredValue321));
      joinrecoveredValue323: {
if ((recoveredValue322 ? 1 : 0) != 0) {
         ((com.spire.presentation.packages.sprney)(arg1)).spr_u25CD__u2585_((java.lang.Short)(null));
         
         break joinrecoveredValue323;
      } else {
         float recoveredValue325 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFontHeight();
         int recoveredValue326 = (int)(recoveredValue325);
         short recoveredValue327 = (short)(recoveredValue326);
         java.lang.Short recoveredValue328 = java.lang.Short.valueOf((short)(recoveredValue327));
         ((com.spire.presentation.packages.sprney)(arg1)).spr_u25CD__u2585_((java.lang.Short)(recoveredValue328));
         
         break joinrecoveredValue323;
      }
      }
      com.spire.presentation.drawing.FillFormat recoveredValue330 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
      com.spire.presentation.drawing.FillFormatType recoveredValue331 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue330)).getFillType();
      com.spire.presentation.drawing.FillFormatType recoveredValue332 = com.spire.presentation.drawing.FillFormatType.SOLID;
      joinrecoveredValue333: {
if (((java.lang.Object)(recoveredValue331)) != ((java.lang.Object)(recoveredValue332))) {
         
         break joinrecoveredValue333;
      } else {
         com.spire.presentation.drawing.FillFormat recoveredValue335 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
         com.spire.presentation.drawing.ColorFormat recoveredValue336 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue335)).getSolidColor();
         com.spire.presentation.packages.sprsby recoveredValue337 = com.spire.presentation.packages.sprmny.spr_u06E9__u258E_((com.spire.presentation.drawing.ColorFormat)(recoveredValue336));
         ((com.spire.presentation.packages.sprney)(arg1)).spr_u2553__u2585_((com.spire.presentation.packages.sprsby)(recoveredValue337));
         
         break joinrecoveredValue333;
      }
      }
      float recoveredValue339 = ((com.spire.presentation.PortionFormatEx)(arg0)).getScriptDistance();
      boolean recoveredValue340 = java.lang.Float.isNaN((float)(recoveredValue339));
      joinrecoveredValue341: {
if ((recoveredValue340 ? 1 : 0) != 0) {
         
         break joinrecoveredValue341;
      } else {
         float recoveredValue343 = ((com.spire.presentation.PortionFormatEx)(arg0)).getScriptDistance();
         int recoveredValue344 = (int)(recoveredValue343);
         short recoveredValue345 = (short)(recoveredValue344);
         java.lang.Short recoveredValue346 = java.lang.Short.valueOf((short)(recoveredValue345));
         ((com.spire.presentation.packages.sprney)(arg1)).spr_u2547__u2586_((java.lang.Short)(recoveredValue346));
         
         break joinrecoveredValue341;
      }
      }
      return;
   }

   public static void spr_u2546__u258C_/* $VF was: spr╆▌ */(sprney sprney, sprhyx sprhyx, sprlny sprlny, int i) {
      sprney sprneyx = new sprney();
      if (sprlny.spr_u2339__u258F_/* $VF was: spr⌹▏ */() != null) {
         sprney.spr_u257B__u2586_/* $VF was: spr╻▆ */(sprlny.spr_u2339__u258F_/* $VF was: spr⌹▏ */().spr_u2122__u2586_/* $VF was: spr™▆ */());
      }

      if (sprlny.spr_u233B__u258E_/* $VF was: spr⌻▎ */() != null) {
         sprneyx.spr_u257B__u2586_/* $VF was: spr╻▆ */(sprlny.spr_u233B__u258E_/* $VF was: spr⌻▎ */().spr_u2122__u2586_/* $VF was: spr™▆ */());
      }

      if (sprlny.spr_u2023__u258F_/* $VF was: spr‣▏ */() != null) {
         sprneyx.spr_u257B__u2586_/* $VF was: spr╻▆ */(sprlny.spr_u2023__u258F_/* $VF was: spr‣▏ */().spr_u2122__u2586_/* $VF was: spr™▆ */());
      }

      sprney.spr_u2440__u2586_/* $VF was: spr⑀▆ */(sprneyx);
   }

   @sprtea
   public static void spr_u253A__u258D_(com.spire.presentation.TextParagraphProperties arg0, com.spire.presentation.packages.sprvfy arg1, com.spire.presentation.packages.sprjoy arg2) throws java.lang.Exception {
      if (!(arg0 != null)) {
         return;
      }
      com.spire.presentation.PortionFormatEx recoveredValue0 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
      ((com.spire.presentation.PortionFormatEx)(recoveredValue0)).spr_u2018_ = 12.0F;
      com.spire.presentation.TextBulletType recoveredValue1 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getTextTextBulletType();
      com.spire.presentation.TextBulletType recoveredValue2 = com.spire.presentation.TextBulletType.UN_DEFINED;
      joinrecoveredValue3: {
if (((java.lang.Object)(recoveredValue1)) == ((java.lang.Object)(recoveredValue2))) {
         com.spire.presentation.TriState recoveredValue4 = com.spire.presentation.TriState.NULL;
         int recoveredValue5 = ((com.spire.presentation.TriState)(recoveredValue4)).getValue();
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u25A9__u2585_((int)(recoveredValue5));
         
         break joinrecoveredValue3;
      } else {
         com.spire.presentation.TextBulletType recoveredValue7 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getTextTextBulletType();
         com.spire.presentation.TextBulletType recoveredValue8 = com.spire.presentation.TextBulletType.NONE;
         int recoveredValue16;
         joinrecoveredValue9: {
   if (((java.lang.Object)(recoveredValue7)) == ((java.lang.Object)(recoveredValue8))) {
            com.spire.presentation.TriState recoveredValue10 = com.spire.presentation.TriState.FALSE;
            int recoveredValue11 = ((com.spire.presentation.TriState)(recoveredValue10)).getValue();
            recoveredValue16 = (int)(recoveredValue11);
            break joinrecoveredValue9;
         } else {
            com.spire.presentation.TriState recoveredValue13 = com.spire.presentation.TriState.TRUE;
            int recoveredValue14 = ((com.spire.presentation.TriState)(recoveredValue13)).getValue();
            recoveredValue16 = (int)(recoveredValue14);
            break joinrecoveredValue9;
         }
         }
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u25A9__u2585_((int)(recoveredValue16));
         
         break joinrecoveredValue3;
      }
      }
      com.spire.presentation.TriState recoveredValue18 = ((com.spire.presentation.TextParagraphProperties)(arg0)).isBulletInheritFont();
      int recoveredValue19 = ((com.spire.presentation.TriState)(recoveredValue18)).getValue();
      ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u322F__u20E0__u2585_((int)(recoveredValue19));
      com.spire.presentation.TriState recoveredValue20 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u250B__u3028_();
      int recoveredValue21 = ((com.spire.presentation.TriState)(recoveredValue20)).getValue();
      ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2592__u2585_((int)(recoveredValue21));
      float recoveredValue22 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getBulletSize();
      boolean recoveredValue23 = java.lang.Float.isNaN((float)(recoveredValue22));
      joinrecoveredValue24: {
if ((recoveredValue23 ? 1 : 0) != 0) {
         com.spire.presentation.TriState recoveredValue25 = com.spire.presentation.TriState.NULL;
         int recoveredValue26 = ((com.spire.presentation.TriState)(recoveredValue25)).getValue();
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2103__u2585_((int)(recoveredValue26));
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2156__u2586_((java.lang.Short)(null));
         
         break joinrecoveredValue24;
      } else {
         com.spire.presentation.TriState recoveredValue28 = com.spire.presentation.TriState.TRUE;
         int recoveredValue29 = ((com.spire.presentation.TriState)(recoveredValue28)).getValue();
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2103__u2585_((int)(recoveredValue29));
         float recoveredValue30 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getBulletSize();
         int recoveredValue31 = (int)(recoveredValue30);
         short recoveredValue32 = (short)(recoveredValue31);
         java.lang.Short recoveredValue33 = java.lang.Short.valueOf((short)(recoveredValue32));
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2156__u2586_((java.lang.Short)(recoveredValue33));
         
         break joinrecoveredValue24;
      }
      }
      char recoveredValue35 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getBulletChar();
      short recoveredValue36 = (short)(recoveredValue35);
      joinrecoveredValue37: {
if (recoveredValue36 == -1) {
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2516__u2586_((java.lang.Short)(null));
         
         break joinrecoveredValue37;
      } else {
         char recoveredValue39 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getBulletChar();
         short recoveredValue40 = (short)(recoveredValue39);
         java.lang.Short recoveredValue41 = java.lang.Short.valueOf((short)(recoveredValue40));
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2516__u2586_((java.lang.Short)(recoveredValue41));
         
         break joinrecoveredValue37;
      }
      }
      com.spire.presentation.packages.sprevx recoveredValue43 = com.spire.presentation.packages.sprtnx.spr_u2158__u2584_((com.spire.presentation.packages.sprjoy)(arg2));
      com.spire.presentation.packages.sprevx recoveredValue44 = recoveredValue43;
      com.spire.presentation.TriState recoveredValue45 = ((com.spire.presentation.TextParagraphProperties)(arg0)).isBulletInheritFont();
      com.spire.presentation.TriState recoveredValue46 = com.spire.presentation.TriState.NULL;
      joinrecoveredValue47: {
if (((java.lang.Object)(recoveredValue45)) == ((java.lang.Object)(recoveredValue46))) {
         
         break joinrecoveredValue47;
      } else {
         com.spire.presentation.TriState recoveredValue49 = ((com.spire.presentation.TextParagraphProperties)(arg0)).isBulletInheritFont();
         com.spire.presentation.TriState recoveredValue50 = com.spire.presentation.TriState.TRUE;
         if (((java.lang.Object)(recoveredValue49)) != ((java.lang.Object)(recoveredValue50))) {
            java.lang.Integer recoveredValue51 = java.lang.Integer.valueOf((int)(65535));
            ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2538__u2586_((java.lang.Integer)(recoveredValue51));
            
            break joinrecoveredValue47;
         } else {
            com.spire.presentation.packages.sprftca recoveredValue53 = com.spire.presentation.packages.sprftca.LATIN;
            int recoveredValue54 = ((com.spire.presentation.packages.sprftca)(recoveredValue53)).spr_u2540_();
            com.spire.presentation.TextFont recoveredValue55 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getBulletFont();
            int recoveredValue56 = ((com.spire.presentation.packages.sprevx)(recoveredValue44)).spr_u252B__u2584_((int)(recoveredValue54), (com.spire.presentation.TextFont)(recoveredValue55));
            int recoveredValue57 = (recoveredValue56 & 65535);
            int recoveredValue58 = recoveredValue57;
            com.spire.presentation.packages.sprtyo recoveredValue59 = ((com.spire.presentation.packages.sprevx)(recoveredValue44)).spr_u2520__u2584_();
            java.lang.Integer recoveredValue60 = java.lang.Integer.valueOf((int)(recoveredValue58));
            boolean recoveredValue61 = ((com.spire.presentation.packages.sprtyo)(recoveredValue59)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue60));
            int recoveredValue71;
            joinrecoveredValue62: {
      if ((recoveredValue61 ? 1 : 0) == 0) {
               recoveredValue71 = (int)(0);
               break joinrecoveredValue62;
            } else {
               com.spire.presentation.packages.sprtyo recoveredValue64 = ((com.spire.presentation.packages.sprevx)(recoveredValue44)).spr_u2520__u2584_();
               java.lang.Integer recoveredValue65 = java.lang.Integer.valueOf((int)(recoveredValue58));
               java.lang.Object recoveredValue66 = ((com.spire.presentation.packages.sprtyo)(recoveredValue64)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue65));
               java.lang.Integer recoveredValue67 = (java.lang.Integer)((java.lang.Object)(recoveredValue66));
               int recoveredValue68 = ((java.lang.Integer)(recoveredValue67)).intValue();
               int recoveredValue69 = (recoveredValue68 & 65535);
               recoveredValue71 = (int)(recoveredValue69);
               break joinrecoveredValue62;
            }
            }
            java.lang.Integer recoveredValue72 = java.lang.Integer.valueOf((int)(recoveredValue71));
            ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2538__u2586_((java.lang.Integer)(recoveredValue72));
            
            break joinrecoveredValue47;
         }
      }
      }
      com.spire.presentation.TriState recoveredValue74 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u250B__u3028_();
      com.spire.presentation.TriState recoveredValue75 = com.spire.presentation.TriState.TRUE;
      joinrecoveredValue76: {
if (((java.lang.Object)(recoveredValue74)) != ((java.lang.Object)(recoveredValue75))) {
         
         break joinrecoveredValue76;
      } else {
         com.spire.presentation.drawing.ColorFormat recoveredValue78 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getBulletColor();
         com.spire.presentation.packages.sprsby recoveredValue79 = com.spire.presentation.packages.sprmny.spr_u06E9__u258E_((com.spire.presentation.drawing.ColorFormat)(recoveredValue78));
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2121__u2585_((com.spire.presentation.packages.sprsby)(recoveredValue79));
         
         break joinrecoveredValue76;
      }
      }
      com.spire.presentation.TextAlignmentType recoveredValue81 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u203C_;
      com.spire.presentation.TextAlignmentType recoveredValue82 = com.spire.presentation.TextAlignmentType.NONE;
      joinrecoveredValue83: {
if (((java.lang.Object)(recoveredValue81)) == ((java.lang.Object)(recoveredValue82))) {
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u252D__u2586_((java.lang.Integer)(null));
         
         break joinrecoveredValue83;
      } else {
         com.spire.presentation.TextAlignmentType recoveredValue85 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u203C_;
         int recoveredValue86 = ((com.spire.presentation.TextAlignmentType)(recoveredValue85)).getValue();
         java.lang.Integer recoveredValue87 = java.lang.Integer.valueOf((int)(recoveredValue86));
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u252D__u2586_((java.lang.Integer)(recoveredValue87));
         
         break joinrecoveredValue83;
      }
      }
      float recoveredValue89 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2546__u3027_();
      boolean recoveredValue90 = java.lang.Float.isNaN((float)(recoveredValue89));
      joinrecoveredValue91: {
if ((recoveredValue90 ? 1 : 0) != 0) {
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u257B__u2585_((java.lang.Short)(null));
         
         break joinrecoveredValue91;
      } else {
         float recoveredValue93 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2546__u3027_();
         short recoveredValue94 = com.spire.presentation.packages.sprqoy.spr_u2592__u258D_((float)(recoveredValue93));
         java.lang.Short recoveredValue95 = java.lang.Short.valueOf((short)(recoveredValue94));
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u257B__u2585_((java.lang.Short)(recoveredValue95));
         
         break joinrecoveredValue91;
      }
      }
      float recoveredValue97 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getSpaceBefore();
      boolean recoveredValue98 = java.lang.Float.isNaN((float)(recoveredValue97));
      joinrecoveredValue99: {
if ((recoveredValue98 ? 1 : 0) != 0) {
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2529__u2586_((java.lang.Short)(null));
         
         break joinrecoveredValue99;
      } else {
         float recoveredValue101 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getSpaceBefore();
         short recoveredValue102 = com.spire.presentation.packages.sprqoy.spr_u2592__u258D_((float)(recoveredValue101));
         java.lang.Short recoveredValue103 = java.lang.Short.valueOf((short)(recoveredValue102));
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2529__u2586_((java.lang.Short)(recoveredValue103));
         
         break joinrecoveredValue99;
      }
      }
      float recoveredValue105 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getSpaceAfter();
      boolean recoveredValue106 = java.lang.Float.isNaN((float)(recoveredValue105));
      joinrecoveredValue107: {
if ((recoveredValue106 ? 1 : 0) != 0) {
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u21AE__u2586_((java.lang.Short)(null));
         
         break joinrecoveredValue107;
      } else {
         float recoveredValue109 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getSpaceAfter();
         short recoveredValue110 = com.spire.presentation.packages.sprqoy.spr_u2592__u258D_((float)(recoveredValue109));
         java.lang.Short recoveredValue111 = java.lang.Short.valueOf((short)(recoveredValue110));
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u21AE__u2586_((java.lang.Short)(recoveredValue111));
         
         break joinrecoveredValue107;
      }
      }
      com.spire.presentation.packages.sprkqy recoveredValue114 = new com.spire.presentation.packages.sprkqy();
      com.spire.presentation.packages.sprkqy recoveredValue115 = recoveredValue114;
      float recoveredValue116 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getLeftMargin();
      ((com.spire.presentation.packages.sprkqy)(recoveredValue115)).spr_u201D_ = recoveredValue116;
      float recoveredValue117 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getIndent();
      ((com.spire.presentation.packages.sprkqy)(recoveredValue114)).spr_u2026_ = recoveredValue117;
      com.spire.presentation.packages.sprqoy.spr_u2589__u258C_((com.spire.presentation.packages.sprkqy)(recoveredValue115));
      java.lang.Short recoveredValue118 = ((com.spire.presentation.packages.sprkqy)(recoveredValue115)).spr_u203C_;
      ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2018__u2586_((java.lang.Short)(recoveredValue118));
      java.lang.Short recoveredValue119 = ((com.spire.presentation.packages.sprkqy)(recoveredValue114)).spr_u2031_;
      ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u222F__u2586_((java.lang.Short)(recoveredValue119));
      float recoveredValue120 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTabSize();
      double recoveredValue121 = (double)(recoveredValue120);
      boolean recoveredValue122 = java.lang.Double.isNaN((double)(recoveredValue121));
      joinrecoveredValue123: {
if ((recoveredValue122 ? 1 : 0) != 0) {
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u322E__u20DE__u2585_((java.lang.Short)(null));
         
         break joinrecoveredValue123;
      } else {
         float recoveredValue125 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTabSize();
         short recoveredValue126 = com.spire.presentation.packages.sprqoy.spr_u2533__u258D_((float)(recoveredValue125));
         java.lang.Short recoveredValue127 = java.lang.Short.valueOf((short)(recoveredValue126));
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u322E__u20DE__u2585_((java.lang.Short)(recoveredValue127));
         
         break joinrecoveredValue123;
      }
      }
      com.spire.presentation.collections.TabStopCollection recoveredValue129 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getTabStopsList();
      int recoveredValue130 = ((com.spire.presentation.collections.TabStopCollection)(recoveredValue129)).getCount();
      if (recoveredValue130 <= 0) {
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u250D__u2586_((com.spire.presentation.packages.sprigy)(null));
         com.spire.presentation.FontAlignmentType recoveredValue131 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getFontAlignment();
         com.spire.presentation.FontAlignmentType recoveredValue132 = com.spire.presentation.FontAlignmentType.AUTO;
         joinrecoveredValue133: {
   if (((java.lang.Object)(recoveredValue131)) == ((java.lang.Object)(recoveredValue132))) {
            ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2155__u2585_((java.lang.Integer)(null));
            
            break joinrecoveredValue133;
         } else {
            com.spire.presentation.FontAlignmentType recoveredValue135 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getFontAlignment();
            int recoveredValue136 = ((com.spire.presentation.FontAlignmentType)(recoveredValue135)).getValue();
            int recoveredValue137 = com.spire.presentation.packages.sprqoy.spr_u25A5__u258D_((int)(recoveredValue136));
            java.lang.Integer recoveredValue138 = java.lang.Integer.valueOf((int)(recoveredValue137));
            ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2155__u2585_((java.lang.Integer)(recoveredValue138));
            
            break joinrecoveredValue133;
         }
         }
         com.spire.presentation.TriState recoveredValue140 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getRightToLeft();
         com.spire.presentation.TriState recoveredValue141 = com.spire.presentation.TriState.NULL;
         joinrecoveredValue142: {
   if (((java.lang.Object)(recoveredValue140)) == ((java.lang.Object)(recoveredValue141))) {
            ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u258A__u2585_((java.lang.Integer)(null));
            
            break joinrecoveredValue142;
         } else {
            com.spire.presentation.TriState recoveredValue144 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getRightToLeft();
            com.spire.presentation.TriState recoveredValue145 = com.spire.presentation.TriState.TRUE;
            int recoveredValue149;
            joinrecoveredValue146: {
      if (((java.lang.Object)(recoveredValue144)) != ((java.lang.Object)(recoveredValue145))) {
               recoveredValue149 = (int)(0);
               break joinrecoveredValue146;
            } else {
               recoveredValue149 = (int)(1);
               break joinrecoveredValue146;
            }
            }
            java.lang.Integer recoveredValue150 = java.lang.Integer.valueOf((int)(recoveredValue149));
            ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u258A__u2585_((java.lang.Integer)(recoveredValue150));
            
            break joinrecoveredValue142;
         }
         }
         com.spire.presentation.TriState recoveredValue152 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getEastAsianLineBreak();
         int recoveredValue153 = ((com.spire.presentation.TriState)(recoveredValue152)).getValue();
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2509__u2586_((int)(recoveredValue153));
         com.spire.presentation.TriState recoveredValue154 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
         int recoveredValue155 = ((com.spire.presentation.TriState)(recoveredValue154)).getValue();
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2526__u2586_((int)(recoveredValue155));
         return;
      } else {
         com.spire.presentation.packages.sprigy recoveredValue157 = new com.spire.presentation.packages.sprigy();
         ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u250D__u2586_((com.spire.presentation.packages.sprigy)(recoveredValue157));
         int recoveredValue158 = 0;
         int recoveredValue159 = (int)(recoveredValue158);
         int recoveredValue160 = (int)(0);
         looprecoveredValue161: while (true) {
            com.spire.presentation.collections.TabStopCollection recoveredValue162 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getTabStopsList();
            int recoveredValue163 = ((com.spire.presentation.collections.TabStopCollection)(recoveredValue162)).getCount();
            if (recoveredValue160 >= recoveredValue163) {
               com.spire.presentation.FontAlignmentType recoveredValue164 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getFontAlignment();
               com.spire.presentation.FontAlignmentType recoveredValue165 = com.spire.presentation.FontAlignmentType.AUTO;
               joinrecoveredValue166: {
         if (((java.lang.Object)(recoveredValue164)) == ((java.lang.Object)(recoveredValue165))) {
                  ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2155__u2585_((java.lang.Integer)(null));
                  
                  break joinrecoveredValue166;
               } else {
                  com.spire.presentation.FontAlignmentType recoveredValue168 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getFontAlignment();
                  int recoveredValue169 = ((com.spire.presentation.FontAlignmentType)(recoveredValue168)).getValue();
                  int recoveredValue170 = com.spire.presentation.packages.sprqoy.spr_u25A5__u258D_((int)(recoveredValue169));
                  java.lang.Integer recoveredValue171 = java.lang.Integer.valueOf((int)(recoveredValue170));
                  ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2155__u2585_((java.lang.Integer)(recoveredValue171));
                  
                  break joinrecoveredValue166;
               }
               }
               com.spire.presentation.TriState recoveredValue173 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getRightToLeft();
               com.spire.presentation.TriState recoveredValue174 = com.spire.presentation.TriState.NULL;
               joinrecoveredValue175: {
         if (((java.lang.Object)(recoveredValue173)) == ((java.lang.Object)(recoveredValue174))) {
                  ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u258A__u2585_((java.lang.Integer)(null));
                  
                  break joinrecoveredValue175;
               } else {
                  com.spire.presentation.TriState recoveredValue177 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getRightToLeft();
                  com.spire.presentation.TriState recoveredValue178 = com.spire.presentation.TriState.TRUE;
                  int recoveredValue182;
                  joinrecoveredValue179: {
            if (((java.lang.Object)(recoveredValue177)) != ((java.lang.Object)(recoveredValue178))) {
                     recoveredValue182 = (int)(0);
                     break joinrecoveredValue179;
                  } else {
                     recoveredValue182 = (int)(1);
                     break joinrecoveredValue179;
                  }
                  }
                  java.lang.Integer recoveredValue183 = java.lang.Integer.valueOf((int)(recoveredValue182));
                  ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u258A__u2585_((java.lang.Integer)(recoveredValue183));
                  
                  break joinrecoveredValue175;
               }
               }
               com.spire.presentation.TriState recoveredValue185 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getEastAsianLineBreak();
               int recoveredValue186 = ((com.spire.presentation.TriState)(recoveredValue185)).getValue();
               ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2509__u2586_((int)(recoveredValue186));
               com.spire.presentation.TriState recoveredValue187 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
               int recoveredValue188 = ((com.spire.presentation.TriState)(recoveredValue187)).getValue();
               ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2526__u2586_((int)(recoveredValue188));
               return;
            } else {
               com.spire.presentation.collections.TabStopCollection recoveredValue189 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getTabStopsList();
               com.spire.presentation.TabStop recoveredValue190 = ((com.spire.presentation.collections.TabStopCollection)(recoveredValue189)).get((int)(recoveredValue159));
               double recoveredValue191 = ((com.spire.presentation.TabStop)(recoveredValue190)).getPosition();
               double recoveredValue192 = (recoveredValue191 * 8.0D);
               int recoveredValue193 = (int)(recoveredValue192);
               short recoveredValue194 = (short)(recoveredValue193);
               short recoveredValue195 = recoveredValue194;
               com.spire.presentation.collections.TabStopCollection recoveredValue196 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getTabStopsList();
               com.spire.presentation.TabStop recoveredValue197 = ((com.spire.presentation.collections.TabStopCollection)(recoveredValue196)).get((int)(recoveredValue159));
               com.spire.presentation.TabAlignmentType recoveredValue198 = ((com.spire.presentation.TabStop)(recoveredValue197)).getAlignment();
               int recoveredValue199 = ((com.spire.presentation.TabAlignmentType)(recoveredValue198)).getValue();
               int recoveredValue200 = com.spire.presentation.packages.sprqoy.spr_u25A1__u258D_((int)(recoveredValue199));
               int recoveredValue201 = recoveredValue200;
               com.spire.presentation.packages.sprigy recoveredValue202 = ((com.spire.presentation.packages.sprvfy)(arg1)).spr_u2583__u2544_();
               int recoveredValue204;
               com.spire.presentation.packages.sprecy recoveredValue205 = new com.spire.presentation.packages.sprecy((switch (0) { default -> {
                  recoveredValue204 = recoveredValue159 + (1);
                  yield (short)(recoveredValue195);
               } }), (int)(recoveredValue201));
               int recoveredValue206 = ((com.spire.presentation.packages.sprigy)(recoveredValue202)).spr_u222C__u2586_((com.spire.presentation.packages.sprecy)(recoveredValue205));
               int recoveredValue207 = (int)(recoveredValue204);
               int recoveredValue208 = (int)(recoveredValue204);
               recoveredValue159 = recoveredValue207;
               recoveredValue160 = recoveredValue208;
               continue looprecoveredValue161;
            }
         }
      }
   }

   @sprtea
   public static void spr_u2557__u258D_/* $VF was: spr╗▍ */(sprkqy sprkqy) {
      int i = sprkqy.spr_u203C_ != null ? 1 : 0;
      int j = sprkqy.spr_u2031_ != null ? 1 : 0;
      if (i != 0) {
         if (j != 0) {
            sprkqy.spr_u201D_ = spr_u00A9__u258D_/* $VF was: spr©▍ */(sprkqy.spr_u203C_);
            sprkqy.spr_u2026_ = spr_u00A9__u258D_/* $VF was: spr©▍ */(sprkqy.spr_u2031_) - sprkqy.spr_u201D_;
         } else {
            sprkqy.spr_u201D_ = spr_u00A9__u258D_/* $VF was: spr©▍ */(sprkqy.spr_u203C_);
            sprkqy.spr_u2026_ = -sprkqy.spr_u201D_;
         }
      } else if (j != 0) {
         sprkqy.spr_u201D_ = 0.0F;
         sprkqy.spr_u2026_ = -spr_u00A9__u258D_/* $VF was: spr©▍ */(sprkqy.spr_u2031_);
      } else {
         sprkqy.spr_u201D_ = Float.NaN;
         sprkqy.spr_u2026_ = Float.NaN;
      }
   }

   @sprtea
   public static void spr_u222E__u258D_/* $VF was: spr∮▍ */(sprhyx sprhyx) {
      if (sprhyx != null) {
         ;
      }
   }

   @sprtea
   public static void spr_u222F__u258D_/* $VF was: spr∯▍ */(PortionFormatEx portionformatex, sprney sprney, sprjoy sprjoy) {
      spr_u322F__u20E0__u258C_/* $VF was: spr㈯⃠▌ */(portionformatex, sprney, sprjoy, null);
   }

   @sprtea
   public static int spr_u25A5__u258D_/* $VF was: spr▥▍ */(int i) {
      switch (i) {
         case -1:

            return 0;
         case 0:
            return 0;
         case 1:
            return 1;
         case 2:
            return 2;
         case 3:
            return 3;
         case 4:
            return 0;
         default:
            throw new IllegalArgumentException();
      }
   }

   @sprtea
   public static sprhyx spr_u2122__u258C_/* $VF was: spr™▌ */(TextStyle textstyle, sprjoy sprjoy) throws Exception {
      if (textstyle == null) {
         return null;
      }

      sprhyx sprhyx = new sprhyx();
      if (textstyle.spr_u201C_ != null) {
         sprhyx.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)textstyle.spr_u201C_.intValue());
      }

      if (textstyle.spr_u201C_ != null && textstyle.spr_u201C_ == 7) {
         int j = 1;
      } else {
         int l = 0;
      }

      int a;
      int k = a = 0;

      while (true) {
         if (k >= 5) {
            sprhyx = sprhyx;
            break;
         }

         TextParagraphProperties ax;
         if ((ax = textstyle.getListLevelTextStyle(a)) == null) {
            sprhyx = sprhyx;
            break;
         }

         PortionFormatEx portionformatex = ax.getDefaultTextRangeProperties();
         sprxxx sprxxx = new sprxxx(a);
         sprhyx.spr_u2153__u2013_/* $VF was: spr⅓– */().add(sprxxx);
         spr_u253A__u258D_/* $VF was: spr┺▍ */(ax, sprxxx.spr_u25A8__u2586_/* $VF was: spr▨▆ */(), sprjoy);
         a++;
         spr_u222F__u258D_/* $VF was: spr∯▍ */(portionformatex, sprxxx.spr_u2122__u2586_/* $VF was: spr™▆ */(), sprjoy);
         k = a;
      }

      return sprhyx.spr_u2153__u2013_/* $VF was: spr⅓– */().size() < 1 ? null : sprhyx;
   }

   @sprtea
   public static void spr_u2157__u258C_/* $VF was: spr⅗▌ */(sprhyx sprhyx, TextStyle textstyle, sprjoy sprjoy) throws Exception {
      if (sprhyx != null) {
         if (sprhyx.spr_u2519__u2586_/* $VF was: spr┙▆ */()) {
            sprhyx sprhyxx;
            if ((sprhyxx = spr_u2122__u258C_/* $VF was: spr™▌ */(textstyle, sprjoy)) != null) {
               sprhyx.spr_u2153__u2013_/* $VF was: spr⅓– */().clear();
               sprhyx.spr_u2153__u2013_/* $VF was: spr⅓– */().spr_u2500__u2584_/* $VF was: spr─▄ */(sprhyxx.spr_u2153__u2013_/* $VF was: spr⅓– */());
               sprhyx.spr_u25D0__u2586_/* $VF was: spr◐▆ */(false);
            }

            if (sprhyx.spr_u2153__u2013_/* $VF was: spr⅓– */().size() > 0 && sprhyx.spr_u232C__u2527_/* $VF was: spr⌬┧ */() < 5) {
               ((sprxxx)sprhyx.spr_u2153__u2013_/* $VF was: spr⅓– */().spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u2122__u2586_/* $VF was: spr™▆ */().spr_u2583__u2586_/* $VF was: spr▃▆ */(true);
            }
         }
      }
   }

   public static Integer spr_u2554__u258D_/* $VF was: spr╔▍ */(String s) {
      return spr_u2031_.spr_u2543__u2525_/* $VF was: spr╃┥ */(s) ? (Integer)spr_u2031_.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(spr_u2031_.spr_u3020__u2526_/* $VF was: spr〠┦ */(s)) : 0;
   }

   @sprtea
   public static String spr_u25D1__u258C_/* $VF was: spr◑▌ */(PortionFormatEx portionformatex, FontScheme fontscheme) {
      String a;
      if (portionformatex.getEastAsianFont() == null || (a = portionformatex.getEastAsianFont().getFontName()) == null || "".equals(a)) {
         return spr_u2540__u258D_/* $VF was: spr╀▍ */(portionformatex, fontscheme);
      } else {
         String ax;
         if (a.charAt(0) == '+' && (ax = spr_u2103__u258D_/* $VF was: spr℃▍ */(a, fontscheme, portionformatex.getLanguage())) != null && !"".equals(ax)) {
            return ax;
         } else {
            return (ax = spr_u2589__u258D_/* $VF was: spr▉▍ */(portionformatex.getEastAsianFont(), fontscheme)) != null && !"".equals(ax)
               ? ax
               : spr_u2540__u258D_/* $VF was: spr╀▍ */(portionformatex, fontscheme);
         }
      }
   }

   @sprtea
   public static String spr_u2589__u258D_/* $VF was: spr▉▍ */(TextFont textfont, FontScheme fontscheme) {
      if (textfont == null) {
         return "Arial";
      }

      String a;
      if ((a = textfont.getFontName()) != null && a.length() != 0) {
         if (a.charAt(0) == '+') {
            TextFont textfont1 = null;
            TextFont textfont2;
            switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(a)) {
               case 0:

                  textfont2 = textfont1 = fontscheme.getMinorFont().getLatinFont();
                  break;
               case 1:
                  textfont2 = textfont1 = fontscheme.getMinorFont().getEastAsianFont();
                  break;
               case 2:
                  textfont2 = textfont1 = fontscheme.getMinorFont().getComplexScriptFont();
                  break;
               case 3:
                  textfont2 = textfont1 = fontscheme.getMajorFont().getLatinFont();
                  break;
               case 4:
                  textfont2 = textfont1 = fontscheme.getMajorFont().getEastAsianFont();
                  break;
               case 5:
                  textfont1 = fontscheme.getMajorFont().getComplexScriptFont();
               default:
                  textfont2 = textfont1;
            }

            a = textfont2 != null ? textfont1.getFontName() : "Arial";
         }

         return a;
      } else {
         return "Arial";
      }
   }

   @sprtea
   public static int spr_u251E__u258D_/* $VF was: spr┞▍ */(int i) {
      if ((i & 4294967295L) > 3L) {
         throw new IllegalArgumentException();
      } else {
         return i;
      }
   }

   public static void spr_u2538__u258D_/* $VF was: spr┸▍ */(sprvfy sprvfy, sprlny sprlny) {
      sprvfy sprvfyx = new sprvfy();
      if (sprlny.spr_u2339__u258F_/* $VF was: spr⌹▏ */() != null) {
         sprvfy.spr_u252A__u2586_/* $VF was: spr┪▆ */(sprlny.spr_u2339__u258F_/* $VF was: spr⌹▏ */().spr_u25A8__u2586_/* $VF was: spr▨▆ */());
      }

      if (sprlny.spr_u233B__u258E_/* $VF was: spr⌻▎ */() != null) {
         sprvfyx.spr_u252A__u2586_/* $VF was: spr┪▆ */(sprlny.spr_u233B__u258E_/* $VF was: spr⌻▎ */().spr_u25A8__u2586_/* $VF was: spr▨▆ */());
      }

      if (sprlny.spr_u2023__u258F_/* $VF was: spr‣▏ */() != null) {
         sprvfyx.spr_u252A__u2586_/* $VF was: spr┪▆ */(sprlny.spr_u2023__u258F_/* $VF was: spr‣▏ */().spr_u25A8__u2586_/* $VF was: spr▨▆ */());
      }

      sprvfy.spr_u2503__u2586_/* $VF was: spr┃▆ */(sprvfyx);
   }

   @sprtea
   public static int spr_u25A1__u258D_/* $VF was: spr□▍ */(int i) {
      if ((i & 4294967295L) > 3L) {
         throw new IllegalArgumentException();
      } else {
         return i;
      }
   }

   @sprtea
   public static short spr_u2592__u258D_/* $VF was: spr▒▍ */(float f) {
      return (short)(f < 0.0F ? f * 8.0F : f);
   }

   static {
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1025, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("N}\u0002\\n"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1026, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("$ek@\u0001"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1027, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ln\u0002J|"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1028, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("<jkV\u0011"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1029, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("L|\u0002Lu"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1030, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"ckF\r"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1031, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("Kj\u0002Kj"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1032, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("#nkE\u0014"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1033, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ja\u0002Z|"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1035, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */(" kkD\u000f"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1036, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("I}\u0002I}"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1037, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */(".gkK\n"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1038, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("Gz\u0002Gz"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1039, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("/qkK\u0015"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1040, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("F{\u0002F{"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1041, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */(",ckH\u0016"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1042, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("D`\u0002D}"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1043, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("(nkL\n"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1044, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("Am\u0002A`"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1045, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("6nkR\n"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1046, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("_{\u0002M}"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1047, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("4okA\u000e"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1048, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("]`\u0002]`"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1049, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("4wkP\u0013"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1050, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("G}\u0002G}"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1051, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("5ikQ\r"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1052, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\~\u0002Nc"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1053, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("5tkQ\u0003"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1054, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("[g\u0002[g"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1055, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("2pkV\u0014"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1056, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z}\u0002_d"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1057, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("/fkK\u0002"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(1065, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("In\u0002F}"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(2057, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("#lkE\u0004"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(14337, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("N}\u0002Nj"));
      String[] astring = new String[6];
      boolean flag = true;
      astring[0] = sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */(")+lkn2");
      astring[1] = spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("$Ba\u0002jN");
      astring[2] = sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */(")+lka5");
      astring[3] = spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("$Be\u0002c[");
      astring[4] = sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */(")+hkg'");
      astring[5] = spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("$Be\u0002l\\");
      spr_u201D_ = new sprusca(astring);
   }

   @sprtea
   public static String spr_u2556__u258C_/* $VF was: spr╖▌ */(PortionFormatEx portionformatex, FontScheme fontscheme) {
      String a;
      if (portionformatex.getLatinFont() == null || (a = portionformatex.getLatinFont().getFontName()) == null || "".equals(a)) {
         return null;
      }

      String ax;
      return a.charAt(0) == '+' && (ax = spr_u2103__u258D_/* $VF was: spr℃▍ */(a, fontscheme, portionformatex.getLanguage())) != null && !"".equals(ax)
         ? ax
         : spr_u2589__u258D_/* $VF was: spr▉▍ */(portionformatex.getLatinFont(), fontscheme);
   }

   @sprtea
   public static void spr_u2524__u258D_/* $VF was: spr┤▍ */(sprzby sprzby, TextParagraphProperties textparagraphproperties, PortionFormatEx portionformatex) {
      if (portionformatex.getLanguage() != null && !"".equals(portionformatex.getLanguage())) {
         sprzby.spr_u3180__u2586_/* $VF was: sprㆀ▆ */(spr_u2554__u258D_/* $VF was: spr╔▍ */(portionformatex.getLanguage()));
      }

      if (portionformatex.getAlternativeLanguage() != null && !"".equals(portionformatex.getAlternativeLanguage())) {
         sprzby.spr_u2158__u2586_/* $VF was: spr⅘▆ */(spr_u2554__u258D_/* $VF was: spr╔▍ */(portionformatex.getAlternativeLanguage()));
      }
   }

   @sprtea
   public static float spr_u257C__u258C_/* $VF was: spr╼▌ */(short i) {
      return i < 0 ? i / 8.0F : i;
   }

   @sprtea
   public static float spr_u00A9__u258D_/* $VF was: spr©▍ */(short i) {
      return i / 8.0F;
   }

   public static void spr_u25A6__u258C_/* $VF was: spr▦▌ */(sprhyx sprhyx, int i, sprlny sprlny) {
      sprlny.spr_u2506__u258D_/* $VF was: spr┆▍ */(null);
      sprlny.spr_u246B__u258E_/* $VF was: spr⑫▎ */(null);
      sprlny.spr_u232D__u258D_/* $VF was: spr⌭▍ */(null);
      if (sprhyx != null && (i & 65535) < sprhyx.spr_u2153__u2013_/* $VF was: spr⅓– */().size()) {
         sprlny.spr_u2506__u258D_/* $VF was: spr┆▍ */((sprxxx)sprhyx.spr_u2153__u2013_/* $VF was: spr⅓– */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i & 65535));
      }

      if (sprlny.spr_u224C__u258F_/* $VF was: spr≌▏ */()) {
         if (sprlny.spr_u2595__u258E_/* $VF was: spr▕▎ */() != null && (i & 65535) < sprlny.spr_u2595__u258E_/* $VF was: spr▕▎ */().spr_u2153__u2013_/* $VF was: spr⅓– */().size()) {
            sprlny.spr_u232D__u258D_/* $VF was: spr⌭▍ */((sprxxx)sprlny.spr_u2595__u258E_/* $VF was: spr▕▎ */().spr_u2153__u2013_/* $VF was: spr⅓– */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i & 65535));
            return;
         }
      } else if (sprlny.spr_u2505__u258E_/* $VF was: spr┅▎ */() != null && (i & 65535) < sprlny.spr_u2505__u258E_/* $VF was: spr┅▎ */().spr_u2153__u2013_/* $VF was: spr⅓– */().size()) {
         sprlny.spr_u246B__u258E_/* $VF was: spr⑫▎ */((sprxxx)sprlny.spr_u2505__u258E_/* $VF was: spr┅▎ */().spr_u2153__u2013_/* $VF was: spr⅓– */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i & 65535));
      }
   }

   private static /* synthetic */ String spr_u2540__u258D_(PortionFormatEx textRpr, FontScheme fontScheme) {
        String a;
        if (textRpr.getComplexScriptFont() != null && (a = textRpr.getComplexScriptFont().getFontName()) != null && !"".equals(a)) {
            String a2;
            if (a.charAt(0) == '+' && (a2 = sprqoy.spr_u2103__u258D_(a, fontScheme, textRpr.getLanguage())) != null && !"".equals(a2)) {
                return a2;
            }
            a2 = sprqoy.spr_u2589__u258D_(textRpr.getComplexScriptFont(), fontScheme);
            if (a2 != null && !"".equals(a2)) {
                return a2;
            }
            return sprqoy.spr_u2556__u258C_(textRpr, fontScheme);
        }
        return sprqoy.spr_u2556__u258C_(textRpr, fontScheme);
    }

   private static /* synthetic */ String spr_u2103__u258D_(String fontName, FontScheme fontScheme, String language) {
        if (fontName.charAt(0) == '+') {
            if (fontName.startsWith(sprufba.spr_u2156__u201C_((String)"mo("))) {
                return fontScheme.getMinorFont().spr_u2586__u2156_(language);
            }
            if (fontName.startsWith(spryhs.spr_u2156__u201C_((String)"\u0004bE"))) {
                return fontScheme.getMajorFont().spr_u2586__u2156_(language);
            }
        }
        return null;
    }
}
