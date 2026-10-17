package com.spire.presentation.packages;

import com.spire.presentation.DocumentReadException;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PortionEx;
import com.spire.presentation.ShapeStyleEx;
import com.spire.presentation.ShapeType;
import com.spire.presentation.TextLineFormat;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.GradientShapeType;
import com.spire.presentation.drawing.GradientStyle;
import java.util.Iterator;

public class spremr extends sprenr {
   private FillFormat spr_u00AC_;
   public boolean spr_uFE3B_ ;
   public float spr_u203B_;
   public sprckr spr_u00A7_;
   public sprecz spr_u2046_;
   public sprwgr spr_u2122_;
   public sprzmr spr_u2021_;
   public String spr_u2022_;
   public static float spr_u00AE_ = 0.0F;
   private sprhor spr_u00A9_;
   public sprzmr spr_u2019_;
   public sprxbca spr_u00B6_;
   public sprclr spr_u2018_;
   private TextLineFormat spr_u2020_;
   public float spr_u2026_ ;
   public sprvar spr_u203C_;
   public sprecz spr_u201D_;
   private sprxbca spr_u2031_;

   

   

   public TextLineFormat spr_u322C__u20DD__u253E_/* $VF was: spr㈬⃝┾ */() {
      return this.spr_u2020_;
   }

   public void spr_u252D__u253F_/* $VF was: spr┭┿ */() {
   }

   public void spr_u2023__u253F_/* $VF was: spr‣┿ */(sprxbca sprxbca) {
      this.spr_u2031_ = sprxbca;
   }

   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz sprdtz, spraeca spraeca) throws Exception {
      FillFormat a = this.spr_u233B_;
      TextLineFormat textlineformat = this.spr_u232B_;

      spremr spremr;
      label215: {
         try {
            int i = 0;
            GradientStyle gradientstyle = GradientStyle.NONE;
            if (this.spr_u257C__u2026_/* $VF was: spr╼… */().spr_u2584__u253D_/* $VF was: spr▄┽ */() == ShapeType.CUSTOM
               && this.spr_u233B_.getFillType() == FillFormatType.GRADIENT
               && this.spr_u233B_.getGradient() != null
               && this.spr_u233B_.getGradient().getGradientShape() == GradientShapeType.PATH) {
               i = 1;
               this.spr_u233B_.getGradient().setGradientShape(GradientShapeType.RADIAL);
               gradientstyle = this.spr_u233B_.getGradient().getGradientStyle();
               this.spr_u233B_.getGradient().setGradientStyle(GradientStyle.FROM_CENTER);
            }

            this.spr_u233B_ = this.spr_u00AC_;
            this.spr_u232B_ = this.spr_u2020_;
            super.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
            if (i != 0) {
               this.spr_u233B_.getGradient().setGradientShape(GradientShapeType.PATH);
               this.spr_u233B_.getGradient().setGradientStyle(gradientstyle);
            }

            sprxbca ax = this.spr_u2030__u2540_/* $VF was: spr‰╀ */();
            if (!this.isHidden() && ax != null) {
               float axx = ((com.spire.presentation.Shape )this).spr_u00B6_.spr_u250C__u00B6_/* $VF was: spr┌¶ */();
               float axxx = ((com.spire.presentation.Shape )this).spr_u00B6_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               float axxxx = ((com.spire.presentation.Shape )this).spr_u00B6_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               float axxxxx = ((com.spire.presentation.Shape )this).spr_u00B6_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               float axxxxxx = ((com.spire.presentation.Shape )this).spr_u00B6_.spr_u3181_();
               if (this.getShapeType() == ShapeType.TWO_SAMESIDE_ROUND_CORNER_RECTANGLE && ((com.spire.presentation.Shape )this).spr_u00B6_.spr_u250C__u00B6_/* $VF was: spr┌¶ */() == 90.0F) {
                  ((com.spire.presentation.Shape )this).spr_u00B6_.spr_u257B__u2540_/* $VF was: spr╻╀ */(axx - 90.0F);
                  ((com.spire.presentation.Shape )this).spr_u00B6_.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(axxxx);
                  ((com.spire.presentation.Shape )this).spr_u00B6_.spr_u2581__u2539_/* $VF was: spr▁┹ */(axxx);
                  ((com.spire.presentation.Shape )this).spr_u00B6_.spr_u25A0__u253F_/* $VF was: spr■┿ */(((com.spire.presentation.Shape )this).spr_u00B6_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axxxx / 2.0F + axxx / 2.0F);
                  ((com.spire.presentation.Shape )this).spr_u00B6_.spr_u2514__u253F_/* $VF was: spr└┿ */(((com.spire.presentation.Shape )this).spr_u00B6_.spr_u3181_() + axxxx / 2.0F - axxx / 2.0F);
               }

               sprqgp sprqgp = ax.spr_u2594__u3027_/* $VF was: spr▔〧 */(this, spraeca);
               ((com.spire.presentation.Shape )this).spr_u00B6_.spr_u257B__u2540_/* $VF was: spr╻╀ */(axx);
               ((com.spire.presentation.Shape )this).spr_u00B6_.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(axxx);
               ((com.spire.presentation.Shape )this).spr_u00B6_.spr_u2581__u2539_/* $VF was: spr▁┹ */(axxxx);
               ((com.spire.presentation.Shape )this).spr_u00B6_.spr_u25A0__u253F_/* $VF was: spr■┿ */(axxxxx);
               ((com.spire.presentation.Shape )this).spr_u00B6_.spr_u2514__u253F_/* $VF was: spr└┿ */(axxxxxx);
               boolean flag = false /* VF: Semaphore variable */;

               try {
                  flag = true;
                  if (ax.spr_u25A5__u3027_/* $VF was: spr▥〧 */()) {
                     sprsvz sprsvz = new sprsvz(null);

                     try {
                        sprsvz.spr_u2539__u25A0_/* $VF was: spr┹■ */(sprdtz, spraeca, this, ax, sprqgp);
                     } finally {
                        if (sprsvz != null) {
                           sprsvz.spr_u215D__u2122_/* $VF was: spr⅝™ */();
                        }
                     }

                     flag = false;
                  } else {
                     sprdtz.spr_u21C6__u250A_/* $VF was: spr⇆┊ */(sprqgp);
                     ax.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
                     flag = false;
                  }
               } finally {
                  if (flag) {
                     if (!ax.spr_u25A5__u3027_/* $VF was: spr▥〧 */()) {
                        sprdtz.spr_u2154__u2508_/* $VF was: spr⅔┈ */();
                     }
                  }
               }

               if (!ax.spr_u25A5__u3027_/* $VF was: spr▥〧 */()) {
                  spremr = this;
                  sprdtz.spr_u2154__u2508_/* $VF was: spr⅔┈ */();
                  break label215;
               }
            }
         } catch (Throwable throwable) {
            this.spr_u233B_ = a;
            this.spr_u232B_ = textlineformat;
            throw throwable;
         }

         spremr = this;
      }

      spremr.spr_u233B_ = a;
      this.spr_u232B_ = textlineformat;
   }

   public sprxbca spr_u2030__u2540_/* $VF was: spr‰╀ */() {
      return this.spr_u2031_;
   }

   public void spr_u253F__u253F_/* $VF was: spr┿┿ */() {
      this.spr_u00AC_.spr_u2545__u253A_/* $VF was: spr╅┺ */(this.spr_u3180__u253E_/* $VF was: sprㆀ┾ */());
      this.spr_u2020_.spr_u253B__u3028_/* $VF was: spr┻〨 */(this.spr_u258D__u253F_/* $VF was: spr▍┿ */());
   }

   public void spr_u25CF__u253F_/* $VF was: spr●┿ */(double d0) {
      super.spr_u222F__u2540_/* $VF was: spr∯╀ */().spr_u257B__u2540_/* $VF was: spr╻╀ */((float)d0);
   }

   @Override
   public void setShapeType(ShapeType shapetype) {
      if (shapetype == ShapeType.NONE) {
         throw new IllegalArgumentException(spryae.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00018,~6y1<6y,6,<b81y11#)'y6 2<"));
      }

      if (shapetype == ShapeType.CUSTOM) {
         throw new IllegalArgumentException(sprseaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("x0UvOqH4OqX$H%T<\u001b0HqH9Z!^qO(K4"));
      }

      super.setShapeType(shapetype);
   }

   public FillFormat spr_u2533__u253F_/* $VF was: spr┳┿ */() {
      return this.spr_u00AC_;
   }

   @Override
   public ShapeType getShapeType() {
      return super.getShapeType();
   }


   public spremr(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprglr arg1) {
      com.spire.presentation.ActiveSlide recoveredValue0 = ((com.spire.presentation.packages.sprwgr)(arg0)).getParent();
      super((com.spire.presentation.ActiveSlide)(recoveredValue0));
      this.spr_uFE3B_ = ((0 & 1) != 0);
      this.spr_u2026_ = 0.0F;
      this.spr_u203B_ = 0.0F;
      this.spr_u2122_ = arg0;
      com.spire.presentation.packages.sprepr recoveredValue2 = new com.spire.presentation.packages.sprepr();
      ((com.spire.presentation.ShapeNode)(this)).spr_u2031_ = recoveredValue2;
      com.spire.presentation.packages.sprnpz recoveredValue4 = new com.spire.presentation.packages.sprnpz();
      ((com.spire.presentation.Shape)(this)).spr_u00B6_ = recoveredValue4;
      tryExitrecoveredValue5: {
try {
         com.spire.presentation.ShapeStyleEx recoveredValue7 = new com.spire.presentation.ShapeStyleEx();
         ((com.spire.presentation.ShapeNode)(this)).spr_u203C_ = recoveredValue7;
         
         break tryExitrecoveredValue5;
      } catch (java.lang.Exception recoveredValue9) {
         ((java.lang.Exception)(recoveredValue9)).printStackTrace();
         com.spire.presentation.packages.sprhor recoveredValue10 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_u2504__u21C7_();
         this.spr_u00A9_ = recoveredValue10;
         com.spire.presentation.drawing.FillFormat recoveredValue12 = new com.spire.presentation.drawing.FillFormat((com.spire.presentation.ISlideComponent)(this));
         this.spr_u00AC_ = recoveredValue12;
         com.spire.presentation.TextLineFormat recoveredValue14 = new com.spire.presentation.TextLineFormat((com.spire.presentation.ISlideComponent)(this));
         this.spr_u2020_ = recoveredValue14;
         ((com.spire.presentation.packages.spremr)(this)).spr_u215F__u253E_((boolean)(((1 & 1) != 0)));
         return;
      }
      }
      com.spire.presentation.packages.sprhor recoveredValue15 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_u2504__u21C7_();
      this.spr_u00A9_ = recoveredValue15;
      com.spire.presentation.drawing.FillFormat recoveredValue17 = new com.spire.presentation.drawing.FillFormat((com.spire.presentation.ISlideComponent)(this));
      this.spr_u00AC_ = recoveredValue17;
      com.spire.presentation.TextLineFormat recoveredValue19 = new com.spire.presentation.TextLineFormat((com.spire.presentation.ISlideComponent)(this));
      this.spr_u2020_ = recoveredValue19;
      ((com.spire.presentation.packages.spremr)(this)).spr_u215F__u253E_((boolean)(((1 & 1) != 0)));
      return;
   }

   public spremr(com.spire.presentation.packages.sprecz arg0, com.spire.presentation.packages.sprzmr arg1, com.spire.presentation.packages.sprecz arg2, com.spire.presentation.packages.sprzmr arg3, com.spire.presentation.packages.sprxbca arg4, com.spire.presentation.packages.sprwgr arg5, com.spire.presentation.packages.sprckr arg6) {
      com.spire.presentation.ActiveSlide recoveredValue0 = ((com.spire.presentation.Shape)(arg5)).spr_u203B_;
      super((com.spire.presentation.ActiveSlide)(recoveredValue0));
      this.spr_uFE3B_ = ((0 & 1) != 0);
      this.spr_u2026_ = 0.0F;
      this.spr_u203B_ = 0.0F;
      ((com.spire.presentation.packages.spremr)(this)).spr_u215F__u253E_((boolean)(((1 & 1) != 0)));
      this.spr_u2122_ = arg5;
      this.spr_u00A7_ = arg6;
      com.spire.presentation.packages.sprckr recoveredValue1 = ((com.spire.presentation.packages.spremr)(this)).spr_u00A7_;
      com.spire.presentation.ShapeCollection recoveredValue2 = ((com.spire.presentation.packages.sprckr)(recoveredValue1)).spr_u2046_;
      ((com.spire.presentation.Shape)(this)).spr_u00AC_ = recoveredValue2;
      this.spr_u00B6_ = arg4;
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprnxy.spr_u201D_;
      java.lang.String recoveredValue4 = recoveredValue3;
      java.lang.String recoveredValue5 = "xfrm";
      java.lang.String recoveredValue6 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      com.spire.presentation.packages.sprhfr recoveredValue7 = ((com.spire.presentation.packages.sprecz)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue5), (java.lang.String)(recoveredValue6));
      com.spire.presentation.packages.sprhfr recoveredValue8 = recoveredValue7;
      joinrecoveredValue9: {
if (recoveredValue7 == null) {
         com.spire.presentation.packages.sprnpz recoveredValue11 = new com.spire.presentation.packages.sprnpz();
         ((com.spire.presentation.Shape)(this)).spr_u00B6_ = recoveredValue11;
         
         break joinrecoveredValue9;
      } else {
         com.spire.presentation.packages.sprnpz recoveredValue14 = new com.spire.presentation.packages.sprnpz((com.spire.presentation.packages.sprhfr)(recoveredValue8));
         ((com.spire.presentation.Shape)(this)).spr_u00B6_ = recoveredValue14;
         
         break joinrecoveredValue9;
      }
      }
      com.spire.presentation.packages.sprepr recoveredValue17 = new com.spire.presentation.packages.sprepr();
      ((com.spire.presentation.ShapeNode)(this)).spr_u2031_ = recoveredValue17;
      tryExitrecoveredValue18: {
try {
         com.spire.presentation.packages.sprepr recoveredValue19 = ((com.spire.presentation.ShapeNode)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprepr)(recoveredValue19)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         
         break tryExitrecoveredValue18;
      } catch (com.spire.presentation.DocumentReadException recoveredValue21) {
         ((com.spire.presentation.DocumentReadException)(recoveredValue21)).printStackTrace();
         com.spire.presentation.drawing.FillFormat recoveredValue23 = new com.spire.presentation.drawing.FillFormat((com.spire.presentation.ISlideComponent)(this));
         ((com.spire.presentation.Shape)(this)).spr_u233B_ = recoveredValue23;
         java.lang.String recoveredValue24 = "ln";
         com.spire.presentation.drawing.FillFormat recoveredValue25 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
         ((com.spire.presentation.drawing.FillFormat)(recoveredValue25)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         java.lang.String recoveredValue26 = "http://schemas.openxmlformats.org/drawingml/2006/main";
         com.spire.presentation.packages.sprhfr recoveredValue27 = ((com.spire.presentation.packages.sprecz)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue24), (java.lang.String)(recoveredValue26));
         com.spire.presentation.packages.sprhfr recoveredValue28 = recoveredValue27;
         joinrecoveredValue29: {
   if (recoveredValue27 == null) {
            
            break joinrecoveredValue29;
         } else {
            com.spire.presentation.TextLineFormat recoveredValue31 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
            ((com.spire.presentation.TextLineFormat)(recoveredValue31)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue28));
            
            break joinrecoveredValue29;
         }
         }
         com.spire.presentation.drawing.EffectDag recoveredValue33 = ((com.spire.presentation.Shape)(this)).spr_u203C_;
         ((com.spire.presentation.drawing.EffectDag)(recoveredValue33)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         com.spire.presentation.drawing.FormatThreeD recoveredValue34 = ((com.spire.presentation.Shape)(this)).spr_u2018_;
         ((com.spire.presentation.drawing.FormatThreeD)(recoveredValue34)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
         tryExitrecoveredValue35: {
   try {
            com.spire.presentation.ShapeStyleEx recoveredValue37 = new com.spire.presentation.ShapeStyleEx();
            ((com.spire.presentation.ShapeNode)(this)).spr_u203C_ = recoveredValue37;
            
            break tryExitrecoveredValue35;
         } catch (java.lang.Exception recoveredValue39) {
            ((java.lang.Exception)(recoveredValue39)).printStackTrace();
            joinrecoveredValue40: {
      if (arg1 == null) {
               
               break joinrecoveredValue40;
            } else {
               com.spire.presentation.ShapeStyleEx recoveredValue42 = ((com.spire.presentation.packages.sprzmr)(arg1)).spr_u203B_;
               if (recoveredValue42 == null) {
                  
                  break joinrecoveredValue40;
               } else {
                  com.spire.presentation.ShapeStyleEx recoveredValue44 = ((com.spire.presentation.packages.sprzmr)(arg1)).spr_u203B_;
                  ((com.spire.presentation.ShapeNode)(this)).spr_u203C_ = recoveredValue44;
                  
                  break joinrecoveredValue40;
               }
            }
            }
            com.spire.presentation.packages.sprnpz recoveredValue47 = new com.spire.presentation.packages.sprnpz();
            ((com.spire.presentation.Shape)(this)).spr_u00B6_ = recoveredValue47;
            com.spire.presentation.packages.sprnpz recoveredValue48 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
            ((com.spire.presentation.packages.sprnpz)(recoveredValue48)).spr_u25A0__u253F_((float)(0.0F));
            com.spire.presentation.packages.sprnpz recoveredValue49 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
            ((com.spire.presentation.packages.sprnpz)(recoveredValue49)).spr_u2514__u253F_((float)(0.0F));
            com.spire.presentation.packages.sprnpz recoveredValue50 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
            ((com.spire.presentation.packages.sprnpz)(recoveredValue50)).spr_u2339__u00AC_((float)(100.5F));
            com.spire.presentation.packages.sprnpz recoveredValue51 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
            ((com.spire.presentation.packages.sprnpz)(recoveredValue51)).spr_u2581__u2539_((float)(100.5F));
            com.spire.presentation.ITextFrameProperties recoveredValue52 = ((com.spire.presentation.packages.sprckr)(arg6)).getTextFrame();
            com.spire.presentation.collections.ParagraphCollection recoveredValue53 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue52)).getParagraphs();
            java.util.Iterator recoveredValue54 = ((java.lang.Iterable)(recoveredValue53)).iterator();
            java.util.Iterator recoveredValue55 = recoveredValue54;
            looprecoveredValue56: while (true) {
               boolean recoveredValue57 = ((java.util.Iterator)(recoveredValue55)).hasNext();
               if ((recoveredValue57 ? 1 : 0) == 0) {
                  this.spr_u2046_ = arg0;
                  this.spr_u2021_ = arg1;
                  this.spr_u201D_ = arg2;
                  this.spr_u2019_ = arg3;
                  return;
               } else {
                  java.lang.Object recoveredValue58 = ((java.util.Iterator)(recoveredValue55)).next();
                  com.spire.presentation.ParagraphEx recoveredValue59 = (com.spire.presentation.ParagraphEx)((java.lang.Object)(recoveredValue58));
                  com.spire.presentation.collections.TextRangeCollection recoveredValue60 = ((com.spire.presentation.ParagraphEx)(recoveredValue59)).getTextRanges();
                  java.util.Iterator recoveredValue61 = ((java.lang.Iterable)(recoveredValue60)).iterator();
                  java.util.Iterator recoveredValue62 = recoveredValue61;
                  java.util.Iterator recoveredValue63 = (java.util.Iterator)(recoveredValue61);
                  looprecoveredValue64: while (true) {
                     boolean recoveredValue65 = ((java.util.Iterator)(recoveredValue63)).hasNext();
                     if ((recoveredValue65 ? 1 : 0) == 0) {
                        continue looprecoveredValue56;
                     } else {
                        java.lang.Object recoveredValue66 = ((java.util.Iterator)(recoveredValue62)).next();
                        com.spire.presentation.PortionEx recoveredValue67 = (com.spire.presentation.PortionEx)((java.lang.Object)(recoveredValue66));
                        com.spire.presentation.PortionFormatEx recoveredValue68 = ((com.spire.presentation.PortionEx)(recoveredValue67)).getFormat();
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue68)).setFontHeight((float)(65.0F));
                        java.util.Iterator recoveredValue69 = (java.util.Iterator)(recoveredValue62);
                        recoveredValue63 = recoveredValue69;
                        continue looprecoveredValue64;
                     }
                  }
               }
            }
         }
         }
         joinrecoveredValue70: {
   if (arg1 == null) {
            
            break joinrecoveredValue70;
         } else {
            com.spire.presentation.ShapeStyleEx recoveredValue72 = ((com.spire.presentation.packages.sprzmr)(arg1)).spr_u203B_;
            if (recoveredValue72 == null) {
               
               break joinrecoveredValue70;
            } else {
               com.spire.presentation.ShapeStyleEx recoveredValue74 = ((com.spire.presentation.packages.sprzmr)(arg1)).spr_u203B_;
               ((com.spire.presentation.ShapeNode)(this)).spr_u203C_ = recoveredValue74;
               
               break joinrecoveredValue70;
            }
         }
         }
         com.spire.presentation.packages.sprnpz recoveredValue77 = new com.spire.presentation.packages.sprnpz();
         ((com.spire.presentation.Shape)(this)).spr_u00B6_ = recoveredValue77;
         com.spire.presentation.packages.sprnpz recoveredValue78 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         ((com.spire.presentation.packages.sprnpz)(recoveredValue78)).spr_u25A0__u253F_((float)(0.0F));
         com.spire.presentation.packages.sprnpz recoveredValue79 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         ((com.spire.presentation.packages.sprnpz)(recoveredValue79)).spr_u2514__u253F_((float)(0.0F));
         com.spire.presentation.packages.sprnpz recoveredValue80 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         ((com.spire.presentation.packages.sprnpz)(recoveredValue80)).spr_u2339__u00AC_((float)(100.5F));
         com.spire.presentation.packages.sprnpz recoveredValue81 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         ((com.spire.presentation.packages.sprnpz)(recoveredValue81)).spr_u2581__u2539_((float)(100.5F));
         com.spire.presentation.ITextFrameProperties recoveredValue82 = ((com.spire.presentation.packages.sprckr)(arg6)).getTextFrame();
         com.spire.presentation.collections.ParagraphCollection recoveredValue83 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue82)).getParagraphs();
         java.util.Iterator recoveredValue84 = ((java.lang.Iterable)(recoveredValue83)).iterator();
         java.util.Iterator recoveredValue85 = recoveredValue84;
         looprecoveredValue86: while (true) {
            boolean recoveredValue87 = ((java.util.Iterator)(recoveredValue85)).hasNext();
            if ((recoveredValue87 ? 1 : 0) == 0) {
               this.spr_u2046_ = arg0;
               this.spr_u2021_ = arg1;
               this.spr_u201D_ = arg2;
               this.spr_u2019_ = arg3;
               return;
            } else {
               java.lang.Object recoveredValue88 = ((java.util.Iterator)(recoveredValue85)).next();
               com.spire.presentation.ParagraphEx recoveredValue89 = (com.spire.presentation.ParagraphEx)((java.lang.Object)(recoveredValue88));
               com.spire.presentation.collections.TextRangeCollection recoveredValue90 = ((com.spire.presentation.ParagraphEx)(recoveredValue89)).getTextRanges();
               java.util.Iterator recoveredValue91 = ((java.lang.Iterable)(recoveredValue90)).iterator();
               java.util.Iterator recoveredValue92 = recoveredValue91;
               java.util.Iterator recoveredValue93 = (java.util.Iterator)(recoveredValue91);
               looprecoveredValue94: while (true) {
                  boolean recoveredValue95 = ((java.util.Iterator)(recoveredValue93)).hasNext();
                  if ((recoveredValue95 ? 1 : 0) == 0) {
                     continue looprecoveredValue86;
                  } else {
                     java.lang.Object recoveredValue96 = ((java.util.Iterator)(recoveredValue92)).next();
                     com.spire.presentation.PortionEx recoveredValue97 = (com.spire.presentation.PortionEx)((java.lang.Object)(recoveredValue96));
                     com.spire.presentation.PortionFormatEx recoveredValue98 = ((com.spire.presentation.PortionEx)(recoveredValue97)).getFormat();
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue98)).setFontHeight((float)(65.0F));
                     java.util.Iterator recoveredValue99 = (java.util.Iterator)(recoveredValue92);
                     recoveredValue93 = recoveredValue99;
                     continue looprecoveredValue94;
                  }
               }
            }
         }
      }
      }
      com.spire.presentation.drawing.FillFormat recoveredValue101 = new com.spire.presentation.drawing.FillFormat((com.spire.presentation.ISlideComponent)(this));
      ((com.spire.presentation.Shape)(this)).spr_u233B_ = recoveredValue101;
      java.lang.String recoveredValue102 = "ln";
      com.spire.presentation.drawing.FillFormat recoveredValue103 = ((com.spire.presentation.Shape)(this)).spr_u233B_;
      ((com.spire.presentation.drawing.FillFormat)(recoveredValue103)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
      java.lang.String recoveredValue104 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      com.spire.presentation.packages.sprhfr recoveredValue105 = ((com.spire.presentation.packages.sprecz)(arg0)).spr_u2120__u253A_((java.lang.String)(recoveredValue102), (java.lang.String)(recoveredValue104));
      com.spire.presentation.packages.sprhfr recoveredValue106 = recoveredValue105;
      joinrecoveredValue107: {
if (recoveredValue105 == null) {
         
         break joinrecoveredValue107;
      } else {
         com.spire.presentation.TextLineFormat recoveredValue109 = ((com.spire.presentation.Shape)(this)).spr_u232B_;
         ((com.spire.presentation.TextLineFormat)(recoveredValue109)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue106));
         
         break joinrecoveredValue107;
      }
      }
      com.spire.presentation.drawing.EffectDag recoveredValue111 = ((com.spire.presentation.Shape)(this)).spr_u203C_;
      ((com.spire.presentation.drawing.EffectDag)(recoveredValue111)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
      com.spire.presentation.drawing.FormatThreeD recoveredValue112 = ((com.spire.presentation.Shape)(this)).spr_u2018_;
      ((com.spire.presentation.drawing.FormatThreeD)(recoveredValue112)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(arg0));
      tryExitrecoveredValue113: {
try {
         com.spire.presentation.ShapeStyleEx recoveredValue115 = new com.spire.presentation.ShapeStyleEx();
         ((com.spire.presentation.ShapeNode)(this)).spr_u203C_ = recoveredValue115;
         
         break tryExitrecoveredValue113;
      } catch (java.lang.Exception recoveredValue117) {
         ((java.lang.Exception)(recoveredValue117)).printStackTrace();
         joinrecoveredValue118: {
   if (arg1 == null) {
            
            break joinrecoveredValue118;
         } else {
            com.spire.presentation.ShapeStyleEx recoveredValue120 = ((com.spire.presentation.packages.sprzmr)(arg1)).spr_u203B_;
            if (recoveredValue120 == null) {
               
               break joinrecoveredValue118;
            } else {
               com.spire.presentation.ShapeStyleEx recoveredValue122 = ((com.spire.presentation.packages.sprzmr)(arg1)).spr_u203B_;
               ((com.spire.presentation.ShapeNode)(this)).spr_u203C_ = recoveredValue122;
               
               break joinrecoveredValue118;
            }
         }
         }
         com.spire.presentation.packages.sprnpz recoveredValue125 = new com.spire.presentation.packages.sprnpz();
         ((com.spire.presentation.Shape)(this)).spr_u00B6_ = recoveredValue125;
         com.spire.presentation.packages.sprnpz recoveredValue126 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         ((com.spire.presentation.packages.sprnpz)(recoveredValue126)).spr_u25A0__u253F_((float)(0.0F));
         com.spire.presentation.packages.sprnpz recoveredValue127 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         ((com.spire.presentation.packages.sprnpz)(recoveredValue127)).spr_u2514__u253F_((float)(0.0F));
         com.spire.presentation.packages.sprnpz recoveredValue128 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         ((com.spire.presentation.packages.sprnpz)(recoveredValue128)).spr_u2339__u00AC_((float)(100.5F));
         com.spire.presentation.packages.sprnpz recoveredValue129 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
         ((com.spire.presentation.packages.sprnpz)(recoveredValue129)).spr_u2581__u2539_((float)(100.5F));
         com.spire.presentation.ITextFrameProperties recoveredValue130 = ((com.spire.presentation.packages.sprckr)(arg6)).getTextFrame();
         com.spire.presentation.collections.ParagraphCollection recoveredValue131 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue130)).getParagraphs();
         java.util.Iterator recoveredValue132 = ((java.lang.Iterable)(recoveredValue131)).iterator();
         java.util.Iterator recoveredValue133 = recoveredValue132;
         looprecoveredValue134: while (true) {
            boolean recoveredValue135 = ((java.util.Iterator)(recoveredValue133)).hasNext();
            if ((recoveredValue135 ? 1 : 0) == 0) {
               this.spr_u2046_ = arg0;
               this.spr_u2021_ = arg1;
               this.spr_u201D_ = arg2;
               this.spr_u2019_ = arg3;
               return;
            } else {
               java.lang.Object recoveredValue136 = ((java.util.Iterator)(recoveredValue133)).next();
               com.spire.presentation.ParagraphEx recoveredValue137 = (com.spire.presentation.ParagraphEx)((java.lang.Object)(recoveredValue136));
               com.spire.presentation.collections.TextRangeCollection recoveredValue138 = ((com.spire.presentation.ParagraphEx)(recoveredValue137)).getTextRanges();
               java.util.Iterator recoveredValue139 = ((java.lang.Iterable)(recoveredValue138)).iterator();
               java.util.Iterator recoveredValue140 = recoveredValue139;
               java.util.Iterator recoveredValue141 = (java.util.Iterator)(recoveredValue139);
               looprecoveredValue142: while (true) {
                  boolean recoveredValue143 = ((java.util.Iterator)(recoveredValue141)).hasNext();
                  if ((recoveredValue143 ? 1 : 0) == 0) {
                     continue looprecoveredValue134;
                  } else {
                     java.lang.Object recoveredValue144 = ((java.util.Iterator)(recoveredValue140)).next();
                     com.spire.presentation.PortionEx recoveredValue145 = (com.spire.presentation.PortionEx)((java.lang.Object)(recoveredValue144));
                     com.spire.presentation.PortionFormatEx recoveredValue146 = ((com.spire.presentation.PortionEx)(recoveredValue145)).getFormat();
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue146)).setFontHeight((float)(65.0F));
                     java.util.Iterator recoveredValue147 = (java.util.Iterator)(recoveredValue140);
                     recoveredValue141 = recoveredValue147;
                     continue looprecoveredValue142;
                  }
               }
            }
         }
      }
      }
      joinrecoveredValue148: {
if (arg1 == null) {
         
         break joinrecoveredValue148;
      } else {
         com.spire.presentation.ShapeStyleEx recoveredValue150 = ((com.spire.presentation.packages.sprzmr)(arg1)).spr_u203B_;
         if (recoveredValue150 == null) {
            
            break joinrecoveredValue148;
         } else {
            com.spire.presentation.ShapeStyleEx recoveredValue152 = ((com.spire.presentation.packages.sprzmr)(arg1)).spr_u203B_;
            ((com.spire.presentation.ShapeNode)(this)).spr_u203C_ = recoveredValue152;
            
            break joinrecoveredValue148;
         }
      }
      }
      com.spire.presentation.packages.sprnpz recoveredValue155 = new com.spire.presentation.packages.sprnpz();
      ((com.spire.presentation.Shape)(this)).spr_u00B6_ = recoveredValue155;
      com.spire.presentation.packages.sprnpz recoveredValue156 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
      ((com.spire.presentation.packages.sprnpz)(recoveredValue156)).spr_u25A0__u253F_((float)(0.0F));
      com.spire.presentation.packages.sprnpz recoveredValue157 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
      ((com.spire.presentation.packages.sprnpz)(recoveredValue157)).spr_u2514__u253F_((float)(0.0F));
      com.spire.presentation.packages.sprnpz recoveredValue158 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
      ((com.spire.presentation.packages.sprnpz)(recoveredValue158)).spr_u2339__u00AC_((float)(100.5F));
      com.spire.presentation.packages.sprnpz recoveredValue159 = ((com.spire.presentation.Shape)(this)).spr_u00B6_;
      ((com.spire.presentation.packages.sprnpz)(recoveredValue159)).spr_u2581__u2539_((float)(100.5F));
      com.spire.presentation.ITextFrameProperties recoveredValue160 = ((com.spire.presentation.packages.sprckr)(arg6)).getTextFrame();
      com.spire.presentation.collections.ParagraphCollection recoveredValue161 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue160)).getParagraphs();
      java.util.Iterator recoveredValue162 = ((java.lang.Iterable)(recoveredValue161)).iterator();
      java.util.Iterator recoveredValue163 = recoveredValue162;
      looprecoveredValue164: while (true) {
         boolean recoveredValue165 = ((java.util.Iterator)(recoveredValue163)).hasNext();
         if ((recoveredValue165 ? 1 : 0) == 0) {
            this.spr_u2046_ = arg0;
            this.spr_u2021_ = arg1;
            this.spr_u201D_ = arg2;
            this.spr_u2019_ = arg3;
            return;
         } else {
            java.lang.Object recoveredValue166 = ((java.util.Iterator)(recoveredValue163)).next();
            com.spire.presentation.ParagraphEx recoveredValue167 = (com.spire.presentation.ParagraphEx)((java.lang.Object)(recoveredValue166));
            com.spire.presentation.collections.TextRangeCollection recoveredValue168 = ((com.spire.presentation.ParagraphEx)(recoveredValue167)).getTextRanges();
            java.util.Iterator recoveredValue169 = ((java.lang.Iterable)(recoveredValue168)).iterator();
            java.util.Iterator recoveredValue170 = recoveredValue169;
            java.util.Iterator recoveredValue171 = (java.util.Iterator)(recoveredValue169);
            looprecoveredValue172: while (true) {
               boolean recoveredValue173 = ((java.util.Iterator)(recoveredValue171)).hasNext();
               if ((recoveredValue173 ? 1 : 0) == 0) {
                  continue looprecoveredValue164;
               } else {
                  java.lang.Object recoveredValue174 = ((java.util.Iterator)(recoveredValue170)).next();
                  com.spire.presentation.PortionEx recoveredValue175 = (com.spire.presentation.PortionEx)((java.lang.Object)(recoveredValue174));
                  com.spire.presentation.PortionFormatEx recoveredValue176 = ((com.spire.presentation.PortionEx)(recoveredValue175)).getFormat();
                  ((com.spire.presentation.PortionFormatEx)(recoveredValue176)).setFontHeight((float)(65.0F));
                  java.util.Iterator recoveredValue177 = (java.util.Iterator)(recoveredValue170);
                  recoveredValue171 = recoveredValue177;
                  continue looprecoveredValue172;
               }
            }
         }
      }
   }
}
