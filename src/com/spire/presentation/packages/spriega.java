package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Rectangle2D.Float;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.awt.image.renderable.RenderContext;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.awt.Point;
import java.io.ByteArrayInputStream;

public final class spriega extends sprgsfa {
   private static byte[] spr_u2026_ = null;
   public spridga[] spr_u203C_;
   private sprocga spr_u201D_;
   public sprrcga spr_u2031_;

   @Override
   public void spr_u2550__u2021__uFEFF__u2014_/* $VF was: spr═‡﻿— */(sprdoa sprdoa) {
      throw new sprrdia();
   }

   @Override
   public sprcrfa spr_u2122__u2013_/* $VF was: spr™– */() {
      return new sprcrfa(this.spr_u2031_.spr_u201D_.x, this.spr_u2031_.spr_u201D_.y, this.spr_u2031_.spr_u201D_.width, this.spr_u2031_.spr_u201D_.height);
   }

   

   public java.awt.image.RenderedImage spr_u203C__u2020__uFEFF__u2014_(java.awt.image.renderable.RenderContext arg0) {
      java.awt.geom.AffineTransform recoveredValue0 = ((java.awt.image.renderable.RenderContext)(arg0)).getTransform();
      java.awt.geom.AffineTransform recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = null;
      if (recoveredValue1 != null) {
         if (recoveredValue2 != null) {
            java.awt.Shape recoveredValue3 = ((java.awt.geom.AffineTransform)(recoveredValue1)).createTransformedShape((java.awt.Shape)((java.awt.Shape)(recoveredValue2)));
            java.awt.Rectangle recoveredValue4 = ((java.awt.Shape)(recoveredValue3)).getBounds();
            java.awt.Rectangle recoveredValue5 = recoveredValue4;
            java.awt.image.BufferedImage recoveredValue9 = new java.awt.image.BufferedImage((int)((((java.awt.Rectangle)(recoveredValue5)).width)), (int)((((java.awt.Rectangle)(recoveredValue5)).height)), (int)(2));
            java.awt.image.BufferedImage recoveredValue10 = recoveredValue9;
            java.awt.Graphics2D recoveredValue11 = ((java.awt.image.BufferedImage)(recoveredValue9)).createGraphics();
            java.awt.Graphics2D recoveredValue12 = recoveredValue11;
            java.awt.RenderingHints recoveredValue16 = new java.awt.RenderingHints((java.util.Map)((new java.util.HashMap())));
            java.awt.RenderingHints recoveredValue17 = recoveredValue16;
            java.awt.RenderingHints recoveredValue18 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u00A9_;
            if (recoveredValue18 == null) {
               java.awt.RenderingHints recoveredValue19 = ((java.awt.image.renderable.RenderContext)(arg0)).getRenderingHints();
               java.awt.RenderingHints recoveredValue20 = recoveredValue19;
               if (recoveredValue19 == null) {
                  ((java.awt.Graphics2D)(recoveredValue12)).addRenderingHints((java.util.Map)(recoveredValue17));
                  com.spire.presentation.packages.sprlmfa recoveredValue24 = new com.spire.presentation.packages.sprlmfa((java.awt.image.BufferedImage)(recoveredValue10), (int)((((java.awt.Rectangle)(recoveredValue5)).x)), (int)((((java.awt.Rectangle)(recoveredValue5)).y)), (java.awt.RenderingHints)(recoveredValue20));
                  com.spire.presentation.packages.sprlmfa recoveredValue25 = recoveredValue24;
                  try {
                     if (recoveredValue1 != null) {
                        int recoveredValue26 = ((java.awt.Rectangle)(recoveredValue5)).x;
                        int recoveredValue27 = -(recoveredValue26);
                        double recoveredValue28 = (double)(recoveredValue27);
                        int recoveredValue29 = ((java.awt.Rectangle)(recoveredValue5)).y;
                        int recoveredValue30 = -(recoveredValue29);
                        double recoveredValue31 = (double)(recoveredValue30);
                        java.awt.geom.AffineTransform recoveredValue32 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue28), (double)(recoveredValue31));
                        ((java.awt.geom.AffineTransform)(recoveredValue1)).preConcatenate((java.awt.geom.AffineTransform)(recoveredValue32));
                        java.awt.Color recoveredValue33 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue34 = recoveredValue33;
                        if (recoveredValue33 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue1));
                           return (java.awt.image.RenderedImage)(recoveredValue25);
                        } else {
                           int recoveredValue35 = ((java.awt.Color)(recoveredValue34)).getAlpha();
                           if (recoveredValue35 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue25);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue12)).setPaint((java.awt.Paint)(recoveredValue34));
                              java.awt.geom.Rectangle2D.Float recoveredValue36 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue12)).fill((java.awt.Shape)(recoveredValue36));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue25);
                           }
                        }
                     } else {
                        int recoveredValue37 = ((java.awt.Rectangle)(recoveredValue5)).x;
                        int recoveredValue38 = -(recoveredValue37);
                        double recoveredValue39 = (double)(recoveredValue38);
                        int recoveredValue40 = ((java.awt.Rectangle)(recoveredValue5)).y;
                        int recoveredValue41 = -(recoveredValue40);
                        double recoveredValue42 = (double)(recoveredValue41);
                        java.awt.geom.AffineTransform recoveredValue43 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue39), (double)(recoveredValue42));
                        java.awt.geom.AffineTransform recoveredValue44 = recoveredValue43;
                        java.awt.Color recoveredValue45 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue46 = recoveredValue45;
                        if (recoveredValue45 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue44));
                           return (java.awt.image.RenderedImage)(recoveredValue25);
                        } else {
                           int recoveredValue47 = ((java.awt.Color)(recoveredValue46)).getAlpha();
                           if (recoveredValue47 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue44));
                              return (java.awt.image.RenderedImage)(recoveredValue25);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue12)).setPaint((java.awt.Paint)(recoveredValue46));
                              java.awt.geom.Rectangle2D.Float recoveredValue48 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue12)).fill((java.awt.Shape)(recoveredValue48));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue44));
                              return (java.awt.image.RenderedImage)(recoveredValue25);
                           }
                        }
                     }
                  } catch (com.spire.presentation.packages.sprrofa recoveredValue49) {
                     return (java.awt.image.RenderedImage)(null);
                  }
               } else {
                  ((java.awt.RenderingHints)(recoveredValue17)).add((java.awt.RenderingHints)(recoveredValue20));
                  ((java.awt.Graphics2D)(recoveredValue12)).addRenderingHints((java.util.Map)(recoveredValue17));
                  com.spire.presentation.packages.sprlmfa recoveredValue53 = new com.spire.presentation.packages.sprlmfa((java.awt.image.BufferedImage)(recoveredValue10), (int)((((java.awt.Rectangle)(recoveredValue5)).x)), (int)((((java.awt.Rectangle)(recoveredValue5)).y)), (java.awt.RenderingHints)(recoveredValue20));
                  com.spire.presentation.packages.sprlmfa recoveredValue54 = recoveredValue53;
                  try {
                     if (recoveredValue1 != null) {
                        int recoveredValue55 = ((java.awt.Rectangle)(recoveredValue5)).x;
                        int recoveredValue56 = -(recoveredValue55);
                        double recoveredValue57 = (double)(recoveredValue56);
                        int recoveredValue58 = ((java.awt.Rectangle)(recoveredValue5)).y;
                        int recoveredValue59 = -(recoveredValue58);
                        double recoveredValue60 = (double)(recoveredValue59);
                        java.awt.geom.AffineTransform recoveredValue61 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue57), (double)(recoveredValue60));
                        ((java.awt.geom.AffineTransform)(recoveredValue1)).preConcatenate((java.awt.geom.AffineTransform)(recoveredValue61));
                        java.awt.Color recoveredValue62 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue63 = recoveredValue62;
                        if (recoveredValue62 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue1));
                           return (java.awt.image.RenderedImage)(recoveredValue54);
                        } else {
                           int recoveredValue64 = ((java.awt.Color)(recoveredValue63)).getAlpha();
                           if (recoveredValue64 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue54);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue12)).setPaint((java.awt.Paint)(recoveredValue63));
                              java.awt.geom.Rectangle2D.Float recoveredValue65 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue12)).fill((java.awt.Shape)(recoveredValue65));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue54);
                           }
                        }
                     } else {
                        int recoveredValue66 = ((java.awt.Rectangle)(recoveredValue5)).x;
                        int recoveredValue67 = -(recoveredValue66);
                        double recoveredValue68 = (double)(recoveredValue67);
                        int recoveredValue69 = ((java.awt.Rectangle)(recoveredValue5)).y;
                        int recoveredValue70 = -(recoveredValue69);
                        double recoveredValue71 = (double)(recoveredValue70);
                        java.awt.geom.AffineTransform recoveredValue72 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue68), (double)(recoveredValue71));
                        java.awt.geom.AffineTransform recoveredValue73 = recoveredValue72;
                        java.awt.Color recoveredValue74 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue75 = recoveredValue74;
                        if (recoveredValue74 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue73));
                           return (java.awt.image.RenderedImage)(recoveredValue54);
                        } else {
                           int recoveredValue76 = ((java.awt.Color)(recoveredValue75)).getAlpha();
                           if (recoveredValue76 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue73));
                              return (java.awt.image.RenderedImage)(recoveredValue54);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue12)).setPaint((java.awt.Paint)(recoveredValue75));
                              java.awt.geom.Rectangle2D.Float recoveredValue77 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue12)).fill((java.awt.Shape)(recoveredValue77));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue73));
                              return (java.awt.image.RenderedImage)(recoveredValue54);
                           }
                        }
                     }
                  } catch (com.spire.presentation.packages.sprrofa recoveredValue78) {
                     return (java.awt.image.RenderedImage)(null);
                  }
               }
            } else {
               java.awt.RenderingHints recoveredValue79 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u00A9_;
               ((java.awt.RenderingHints)(recoveredValue17)).add((java.awt.RenderingHints)(recoveredValue79));
               java.awt.RenderingHints recoveredValue80 = ((java.awt.image.renderable.RenderContext)(arg0)).getRenderingHints();
               java.awt.RenderingHints recoveredValue81 = recoveredValue80;
               if (recoveredValue80 == null) {
                  ((java.awt.Graphics2D)(recoveredValue12)).addRenderingHints((java.util.Map)(recoveredValue17));
                  com.spire.presentation.packages.sprlmfa recoveredValue85 = new com.spire.presentation.packages.sprlmfa((java.awt.image.BufferedImage)(recoveredValue10), (int)((((java.awt.Rectangle)(recoveredValue5)).x)), (int)((((java.awt.Rectangle)(recoveredValue5)).y)), (java.awt.RenderingHints)(recoveredValue81));
                  com.spire.presentation.packages.sprlmfa recoveredValue86 = recoveredValue85;
                  try {
                     if (recoveredValue1 != null) {
                        int recoveredValue87 = ((java.awt.Rectangle)(recoveredValue5)).x;
                        int recoveredValue88 = -(recoveredValue87);
                        double recoveredValue89 = (double)(recoveredValue88);
                        int recoveredValue90 = ((java.awt.Rectangle)(recoveredValue5)).y;
                        int recoveredValue91 = -(recoveredValue90);
                        double recoveredValue92 = (double)(recoveredValue91);
                        java.awt.geom.AffineTransform recoveredValue93 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue89), (double)(recoveredValue92));
                        ((java.awt.geom.AffineTransform)(recoveredValue1)).preConcatenate((java.awt.geom.AffineTransform)(recoveredValue93));
                        java.awt.Color recoveredValue94 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue95 = recoveredValue94;
                        if (recoveredValue94 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue1));
                           return (java.awt.image.RenderedImage)(recoveredValue86);
                        } else {
                           int recoveredValue96 = ((java.awt.Color)(recoveredValue95)).getAlpha();
                           if (recoveredValue96 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue86);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue12)).setPaint((java.awt.Paint)(recoveredValue95));
                              java.awt.geom.Rectangle2D.Float recoveredValue97 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue12)).fill((java.awt.Shape)(recoveredValue97));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue86);
                           }
                        }
                     } else {
                        int recoveredValue98 = ((java.awt.Rectangle)(recoveredValue5)).x;
                        int recoveredValue99 = -(recoveredValue98);
                        double recoveredValue100 = (double)(recoveredValue99);
                        int recoveredValue101 = ((java.awt.Rectangle)(recoveredValue5)).y;
                        int recoveredValue102 = -(recoveredValue101);
                        double recoveredValue103 = (double)(recoveredValue102);
                        java.awt.geom.AffineTransform recoveredValue104 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue100), (double)(recoveredValue103));
                        java.awt.geom.AffineTransform recoveredValue105 = recoveredValue104;
                        java.awt.Color recoveredValue106 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue107 = recoveredValue106;
                        if (recoveredValue106 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue105));
                           return (java.awt.image.RenderedImage)(recoveredValue86);
                        } else {
                           int recoveredValue108 = ((java.awt.Color)(recoveredValue107)).getAlpha();
                           if (recoveredValue108 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue105));
                              return (java.awt.image.RenderedImage)(recoveredValue86);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue12)).setPaint((java.awt.Paint)(recoveredValue107));
                              java.awt.geom.Rectangle2D.Float recoveredValue109 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue12)).fill((java.awt.Shape)(recoveredValue109));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue105));
                              return (java.awt.image.RenderedImage)(recoveredValue86);
                           }
                        }
                     }
                  } catch (com.spire.presentation.packages.sprrofa recoveredValue110) {
                     return (java.awt.image.RenderedImage)(null);
                  }
               } else {
                  ((java.awt.RenderingHints)(recoveredValue17)).add((java.awt.RenderingHints)(recoveredValue81));
                  ((java.awt.Graphics2D)(recoveredValue12)).addRenderingHints((java.util.Map)(recoveredValue17));
                  com.spire.presentation.packages.sprlmfa recoveredValue114 = new com.spire.presentation.packages.sprlmfa((java.awt.image.BufferedImage)(recoveredValue10), (int)((((java.awt.Rectangle)(recoveredValue5)).x)), (int)((((java.awt.Rectangle)(recoveredValue5)).y)), (java.awt.RenderingHints)(recoveredValue81));
                  com.spire.presentation.packages.sprlmfa recoveredValue115 = recoveredValue114;
                  try {
                     if (recoveredValue1 != null) {
                        int recoveredValue116 = ((java.awt.Rectangle)(recoveredValue5)).x;
                        int recoveredValue117 = -(recoveredValue116);
                        double recoveredValue118 = (double)(recoveredValue117);
                        int recoveredValue119 = ((java.awt.Rectangle)(recoveredValue5)).y;
                        int recoveredValue120 = -(recoveredValue119);
                        double recoveredValue121 = (double)(recoveredValue120);
                        java.awt.geom.AffineTransform recoveredValue122 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue118), (double)(recoveredValue121));
                        ((java.awt.geom.AffineTransform)(recoveredValue1)).preConcatenate((java.awt.geom.AffineTransform)(recoveredValue122));
                        java.awt.Color recoveredValue123 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue124 = recoveredValue123;
                        if (recoveredValue123 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue1));
                           return (java.awt.image.RenderedImage)(recoveredValue115);
                        } else {
                           int recoveredValue125 = ((java.awt.Color)(recoveredValue124)).getAlpha();
                           if (recoveredValue125 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue115);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue12)).setPaint((java.awt.Paint)(recoveredValue124));
                              java.awt.geom.Rectangle2D.Float recoveredValue126 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue12)).fill((java.awt.Shape)(recoveredValue126));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue115);
                           }
                        }
                     } else {
                        int recoveredValue127 = ((java.awt.Rectangle)(recoveredValue5)).x;
                        int recoveredValue128 = -(recoveredValue127);
                        double recoveredValue129 = (double)(recoveredValue128);
                        int recoveredValue130 = ((java.awt.Rectangle)(recoveredValue5)).y;
                        int recoveredValue131 = -(recoveredValue130);
                        double recoveredValue132 = (double)(recoveredValue131);
                        java.awt.geom.AffineTransform recoveredValue133 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue129), (double)(recoveredValue132));
                        java.awt.geom.AffineTransform recoveredValue134 = recoveredValue133;
                        java.awt.Color recoveredValue135 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue136 = recoveredValue135;
                        if (recoveredValue135 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue134));
                           return (java.awt.image.RenderedImage)(recoveredValue115);
                        } else {
                           int recoveredValue137 = ((java.awt.Color)(recoveredValue136)).getAlpha();
                           if (recoveredValue137 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue134));
                              return (java.awt.image.RenderedImage)(recoveredValue115);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue12)).setPaint((java.awt.Paint)(recoveredValue136));
                              java.awt.geom.Rectangle2D.Float recoveredValue138 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue12)).fill((java.awt.Shape)(recoveredValue138));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue12), (java.awt.geom.AffineTransform)(recoveredValue134));
                              return (java.awt.image.RenderedImage)(recoveredValue115);
                           }
                        }
                     }
                  } catch (com.spire.presentation.packages.sprrofa recoveredValue139) {
                     return (java.awt.image.RenderedImage)(null);
                  }
               }
            }
         } else {
            java.awt.geom.Rectangle2D.Float recoveredValue140 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
            java.awt.geom.Rectangle2D.Float recoveredValue141 = recoveredValue140;
            java.awt.Shape recoveredValue142 = ((java.awt.geom.AffineTransform)(recoveredValue1)).createTransformedShape((java.awt.Shape)(recoveredValue141));
            java.awt.Rectangle recoveredValue143 = ((java.awt.Shape)(recoveredValue142)).getBounds();
            java.awt.Rectangle recoveredValue144 = recoveredValue143;
            java.awt.image.BufferedImage recoveredValue148 = new java.awt.image.BufferedImage((int)((((java.awt.Rectangle)(recoveredValue144)).width)), (int)((((java.awt.Rectangle)(recoveredValue144)).height)), (int)(2));
            java.awt.image.BufferedImage recoveredValue149 = recoveredValue148;
            java.awt.Graphics2D recoveredValue150 = ((java.awt.image.BufferedImage)(recoveredValue148)).createGraphics();
            java.awt.Graphics2D recoveredValue151 = recoveredValue150;
            java.awt.RenderingHints recoveredValue155 = new java.awt.RenderingHints((java.util.Map)((new java.util.HashMap())));
            java.awt.RenderingHints recoveredValue156 = recoveredValue155;
            java.awt.RenderingHints recoveredValue157 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u00A9_;
            if (recoveredValue157 == null) {
               java.awt.RenderingHints recoveredValue158 = ((java.awt.image.renderable.RenderContext)(arg0)).getRenderingHints();
               java.awt.RenderingHints recoveredValue159 = recoveredValue158;
               if (recoveredValue158 == null) {
                  ((java.awt.Graphics2D)(recoveredValue151)).addRenderingHints((java.util.Map)(recoveredValue156));
                  com.spire.presentation.packages.sprlmfa recoveredValue163 = new com.spire.presentation.packages.sprlmfa((java.awt.image.BufferedImage)(recoveredValue149), (int)((((java.awt.Rectangle)(recoveredValue144)).x)), (int)((((java.awt.Rectangle)(recoveredValue144)).y)), (java.awt.RenderingHints)(recoveredValue159));
                  com.spire.presentation.packages.sprlmfa recoveredValue164 = recoveredValue163;
                  try {
                     if (recoveredValue1 != null) {
                        int recoveredValue165 = ((java.awt.Rectangle)(recoveredValue144)).x;
                        int recoveredValue166 = -(recoveredValue165);
                        double recoveredValue167 = (double)(recoveredValue166);
                        int recoveredValue168 = ((java.awt.Rectangle)(recoveredValue144)).y;
                        int recoveredValue169 = -(recoveredValue168);
                        double recoveredValue170 = (double)(recoveredValue169);
                        java.awt.geom.AffineTransform recoveredValue171 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue167), (double)(recoveredValue170));
                        ((java.awt.geom.AffineTransform)(recoveredValue1)).preConcatenate((java.awt.geom.AffineTransform)(recoveredValue171));
                        java.awt.Color recoveredValue172 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue173 = recoveredValue172;
                        if (recoveredValue172 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue1));
                           return (java.awt.image.RenderedImage)(recoveredValue164);
                        } else {
                           int recoveredValue174 = ((java.awt.Color)(recoveredValue173)).getAlpha();
                           if (recoveredValue174 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue164);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue151)).setPaint((java.awt.Paint)(recoveredValue173));
                              java.awt.geom.Rectangle2D.Float recoveredValue175 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue151)).fill((java.awt.Shape)(recoveredValue175));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue164);
                           }
                        }
                     } else {
                        int recoveredValue176 = ((java.awt.Rectangle)(recoveredValue144)).x;
                        int recoveredValue177 = -(recoveredValue176);
                        double recoveredValue178 = (double)(recoveredValue177);
                        int recoveredValue179 = ((java.awt.Rectangle)(recoveredValue144)).y;
                        int recoveredValue180 = -(recoveredValue179);
                        double recoveredValue181 = (double)(recoveredValue180);
                        java.awt.geom.AffineTransform recoveredValue182 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue178), (double)(recoveredValue181));
                        java.awt.geom.AffineTransform recoveredValue183 = recoveredValue182;
                        java.awt.Color recoveredValue184 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue185 = recoveredValue184;
                        if (recoveredValue184 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue183));
                           return (java.awt.image.RenderedImage)(recoveredValue164);
                        } else {
                           int recoveredValue186 = ((java.awt.Color)(recoveredValue185)).getAlpha();
                           if (recoveredValue186 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue183));
                              return (java.awt.image.RenderedImage)(recoveredValue164);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue151)).setPaint((java.awt.Paint)(recoveredValue185));
                              java.awt.geom.Rectangle2D.Float recoveredValue187 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue151)).fill((java.awt.Shape)(recoveredValue187));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue183));
                              return (java.awt.image.RenderedImage)(recoveredValue164);
                           }
                        }
                     }
                  } catch (com.spire.presentation.packages.sprrofa recoveredValue188) {
                     return (java.awt.image.RenderedImage)(null);
                  }
               } else {
                  ((java.awt.RenderingHints)(recoveredValue156)).add((java.awt.RenderingHints)(recoveredValue159));
                  ((java.awt.Graphics2D)(recoveredValue151)).addRenderingHints((java.util.Map)(recoveredValue156));
                  com.spire.presentation.packages.sprlmfa recoveredValue192 = new com.spire.presentation.packages.sprlmfa((java.awt.image.BufferedImage)(recoveredValue149), (int)((((java.awt.Rectangle)(recoveredValue144)).x)), (int)((((java.awt.Rectangle)(recoveredValue144)).y)), (java.awt.RenderingHints)(recoveredValue159));
                  com.spire.presentation.packages.sprlmfa recoveredValue193 = recoveredValue192;
                  try {
                     if (recoveredValue1 != null) {
                        int recoveredValue194 = ((java.awt.Rectangle)(recoveredValue144)).x;
                        int recoveredValue195 = -(recoveredValue194);
                        double recoveredValue196 = (double)(recoveredValue195);
                        int recoveredValue197 = ((java.awt.Rectangle)(recoveredValue144)).y;
                        int recoveredValue198 = -(recoveredValue197);
                        double recoveredValue199 = (double)(recoveredValue198);
                        java.awt.geom.AffineTransform recoveredValue200 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue196), (double)(recoveredValue199));
                        ((java.awt.geom.AffineTransform)(recoveredValue1)).preConcatenate((java.awt.geom.AffineTransform)(recoveredValue200));
                        java.awt.Color recoveredValue201 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue202 = recoveredValue201;
                        if (recoveredValue201 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue1));
                           return (java.awt.image.RenderedImage)(recoveredValue193);
                        } else {
                           int recoveredValue203 = ((java.awt.Color)(recoveredValue202)).getAlpha();
                           if (recoveredValue203 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue193);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue151)).setPaint((java.awt.Paint)(recoveredValue202));
                              java.awt.geom.Rectangle2D.Float recoveredValue204 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue151)).fill((java.awt.Shape)(recoveredValue204));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue193);
                           }
                        }
                     } else {
                        int recoveredValue205 = ((java.awt.Rectangle)(recoveredValue144)).x;
                        int recoveredValue206 = -(recoveredValue205);
                        double recoveredValue207 = (double)(recoveredValue206);
                        int recoveredValue208 = ((java.awt.Rectangle)(recoveredValue144)).y;
                        int recoveredValue209 = -(recoveredValue208);
                        double recoveredValue210 = (double)(recoveredValue209);
                        java.awt.geom.AffineTransform recoveredValue211 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue207), (double)(recoveredValue210));
                        java.awt.geom.AffineTransform recoveredValue212 = recoveredValue211;
                        java.awt.Color recoveredValue213 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue214 = recoveredValue213;
                        if (recoveredValue213 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue212));
                           return (java.awt.image.RenderedImage)(recoveredValue193);
                        } else {
                           int recoveredValue215 = ((java.awt.Color)(recoveredValue214)).getAlpha();
                           if (recoveredValue215 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue212));
                              return (java.awt.image.RenderedImage)(recoveredValue193);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue151)).setPaint((java.awt.Paint)(recoveredValue214));
                              java.awt.geom.Rectangle2D.Float recoveredValue216 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue151)).fill((java.awt.Shape)(recoveredValue216));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue212));
                              return (java.awt.image.RenderedImage)(recoveredValue193);
                           }
                        }
                     }
                  } catch (com.spire.presentation.packages.sprrofa recoveredValue217) {
                     return (java.awt.image.RenderedImage)(null);
                  }
               }
            } else {
               java.awt.RenderingHints recoveredValue218 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u00A9_;
               ((java.awt.RenderingHints)(recoveredValue156)).add((java.awt.RenderingHints)(recoveredValue218));
               java.awt.RenderingHints recoveredValue219 = ((java.awt.image.renderable.RenderContext)(arg0)).getRenderingHints();
               java.awt.RenderingHints recoveredValue220 = recoveredValue219;
               if (recoveredValue219 == null) {
                  ((java.awt.Graphics2D)(recoveredValue151)).addRenderingHints((java.util.Map)(recoveredValue156));
                  com.spire.presentation.packages.sprlmfa recoveredValue224 = new com.spire.presentation.packages.sprlmfa((java.awt.image.BufferedImage)(recoveredValue149), (int)((((java.awt.Rectangle)(recoveredValue144)).x)), (int)((((java.awt.Rectangle)(recoveredValue144)).y)), (java.awt.RenderingHints)(recoveredValue220));
                  com.spire.presentation.packages.sprlmfa recoveredValue225 = recoveredValue224;
                  try {
                     if (recoveredValue1 != null) {
                        int recoveredValue226 = ((java.awt.Rectangle)(recoveredValue144)).x;
                        int recoveredValue227 = -(recoveredValue226);
                        double recoveredValue228 = (double)(recoveredValue227);
                        int recoveredValue229 = ((java.awt.Rectangle)(recoveredValue144)).y;
                        int recoveredValue230 = -(recoveredValue229);
                        double recoveredValue231 = (double)(recoveredValue230);
                        java.awt.geom.AffineTransform recoveredValue232 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue228), (double)(recoveredValue231));
                        ((java.awt.geom.AffineTransform)(recoveredValue1)).preConcatenate((java.awt.geom.AffineTransform)(recoveredValue232));
                        java.awt.Color recoveredValue233 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue234 = recoveredValue233;
                        if (recoveredValue233 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue1));
                           return (java.awt.image.RenderedImage)(recoveredValue225);
                        } else {
                           int recoveredValue235 = ((java.awt.Color)(recoveredValue234)).getAlpha();
                           if (recoveredValue235 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue225);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue151)).setPaint((java.awt.Paint)(recoveredValue234));
                              java.awt.geom.Rectangle2D.Float recoveredValue236 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue151)).fill((java.awt.Shape)(recoveredValue236));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue225);
                           }
                        }
                     } else {
                        int recoveredValue237 = ((java.awt.Rectangle)(recoveredValue144)).x;
                        int recoveredValue238 = -(recoveredValue237);
                        double recoveredValue239 = (double)(recoveredValue238);
                        int recoveredValue240 = ((java.awt.Rectangle)(recoveredValue144)).y;
                        int recoveredValue241 = -(recoveredValue240);
                        double recoveredValue242 = (double)(recoveredValue241);
                        java.awt.geom.AffineTransform recoveredValue243 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue239), (double)(recoveredValue242));
                        java.awt.geom.AffineTransform recoveredValue244 = recoveredValue243;
                        java.awt.Color recoveredValue245 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue246 = recoveredValue245;
                        if (recoveredValue245 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue244));
                           return (java.awt.image.RenderedImage)(recoveredValue225);
                        } else {
                           int recoveredValue247 = ((java.awt.Color)(recoveredValue246)).getAlpha();
                           if (recoveredValue247 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue244));
                              return (java.awt.image.RenderedImage)(recoveredValue225);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue151)).setPaint((java.awt.Paint)(recoveredValue246));
                              java.awt.geom.Rectangle2D.Float recoveredValue248 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue151)).fill((java.awt.Shape)(recoveredValue248));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue244));
                              return (java.awt.image.RenderedImage)(recoveredValue225);
                           }
                        }
                     }
                  } catch (com.spire.presentation.packages.sprrofa recoveredValue249) {
                     return (java.awt.image.RenderedImage)(null);
                  }
               } else {
                  ((java.awt.RenderingHints)(recoveredValue156)).add((java.awt.RenderingHints)(recoveredValue220));
                  ((java.awt.Graphics2D)(recoveredValue151)).addRenderingHints((java.util.Map)(recoveredValue156));
                  com.spire.presentation.packages.sprlmfa recoveredValue253 = new com.spire.presentation.packages.sprlmfa((java.awt.image.BufferedImage)(recoveredValue149), (int)((((java.awt.Rectangle)(recoveredValue144)).x)), (int)((((java.awt.Rectangle)(recoveredValue144)).y)), (java.awt.RenderingHints)(recoveredValue220));
                  com.spire.presentation.packages.sprlmfa recoveredValue254 = recoveredValue253;
                  try {
                     if (recoveredValue1 != null) {
                        int recoveredValue255 = ((java.awt.Rectangle)(recoveredValue144)).x;
                        int recoveredValue256 = -(recoveredValue255);
                        double recoveredValue257 = (double)(recoveredValue256);
                        int recoveredValue258 = ((java.awt.Rectangle)(recoveredValue144)).y;
                        int recoveredValue259 = -(recoveredValue258);
                        double recoveredValue260 = (double)(recoveredValue259);
                        java.awt.geom.AffineTransform recoveredValue261 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue257), (double)(recoveredValue260));
                        ((java.awt.geom.AffineTransform)(recoveredValue1)).preConcatenate((java.awt.geom.AffineTransform)(recoveredValue261));
                        java.awt.Color recoveredValue262 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue263 = recoveredValue262;
                        if (recoveredValue262 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue1));
                           return (java.awt.image.RenderedImage)(recoveredValue254);
                        } else {
                           int recoveredValue264 = ((java.awt.Color)(recoveredValue263)).getAlpha();
                           if (recoveredValue264 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue254);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue151)).setPaint((java.awt.Paint)(recoveredValue263));
                              java.awt.geom.Rectangle2D.Float recoveredValue265 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue151)).fill((java.awt.Shape)(recoveredValue265));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue254);
                           }
                        }
                     } else {
                        int recoveredValue266 = ((java.awt.Rectangle)(recoveredValue144)).x;
                        int recoveredValue267 = -(recoveredValue266);
                        double recoveredValue268 = (double)(recoveredValue267);
                        int recoveredValue269 = ((java.awt.Rectangle)(recoveredValue144)).y;
                        int recoveredValue270 = -(recoveredValue269);
                        double recoveredValue271 = (double)(recoveredValue270);
                        java.awt.geom.AffineTransform recoveredValue272 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue268), (double)(recoveredValue271));
                        java.awt.geom.AffineTransform recoveredValue273 = recoveredValue272;
                        java.awt.Color recoveredValue274 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue275 = recoveredValue274;
                        if (recoveredValue274 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue273));
                           return (java.awt.image.RenderedImage)(recoveredValue254);
                        } else {
                           int recoveredValue276 = ((java.awt.Color)(recoveredValue275)).getAlpha();
                           if (recoveredValue276 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue273));
                              return (java.awt.image.RenderedImage)(recoveredValue254);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue151)).setPaint((java.awt.Paint)(recoveredValue275));
                              java.awt.geom.Rectangle2D.Float recoveredValue277 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue151)).fill((java.awt.Shape)(recoveredValue277));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue151), (java.awt.geom.AffineTransform)(recoveredValue273));
                              return (java.awt.image.RenderedImage)(recoveredValue254);
                           }
                        }
                     }
                  } catch (com.spire.presentation.packages.sprrofa recoveredValue278) {
                     return (java.awt.image.RenderedImage)(null);
                  }
               }
            }
         }
      } else {
         if (recoveredValue2 == null) {
            java.awt.geom.Rectangle2D.Float recoveredValue279 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
            java.awt.Rectangle recoveredValue280 = ((java.awt.geom.Rectangle2D.Float)(recoveredValue279)).getBounds();
            java.awt.Rectangle recoveredValue281 = recoveredValue280;
            java.awt.image.BufferedImage recoveredValue285 = new java.awt.image.BufferedImage((int)((((java.awt.Rectangle)(recoveredValue281)).width)), (int)((((java.awt.Rectangle)(recoveredValue281)).height)), (int)(2));
            java.awt.image.BufferedImage recoveredValue286 = recoveredValue285;
            java.awt.Graphics2D recoveredValue287 = ((java.awt.image.BufferedImage)(recoveredValue285)).createGraphics();
            java.awt.Graphics2D recoveredValue288 = recoveredValue287;
            java.awt.RenderingHints recoveredValue292 = new java.awt.RenderingHints((java.util.Map)((new java.util.HashMap())));
            java.awt.RenderingHints recoveredValue293 = recoveredValue292;
            java.awt.RenderingHints recoveredValue294 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u00A9_;
            if (recoveredValue294 == null) {
               java.awt.RenderingHints recoveredValue295 = ((java.awt.image.renderable.RenderContext)(arg0)).getRenderingHints();
               java.awt.RenderingHints recoveredValue296 = recoveredValue295;
               if (recoveredValue295 == null) {
                  ((java.awt.Graphics2D)(recoveredValue288)).addRenderingHints((java.util.Map)(recoveredValue293));
                  com.spire.presentation.packages.sprlmfa recoveredValue300 = new com.spire.presentation.packages.sprlmfa((java.awt.image.BufferedImage)(recoveredValue286), (int)((((java.awt.Rectangle)(recoveredValue281)).x)), (int)((((java.awt.Rectangle)(recoveredValue281)).y)), (java.awt.RenderingHints)(recoveredValue296));
                  com.spire.presentation.packages.sprlmfa recoveredValue301 = recoveredValue300;
                  try {
                     if (recoveredValue1 != null) {
                        int recoveredValue302 = ((java.awt.Rectangle)(recoveredValue281)).x;
                        int recoveredValue303 = -(recoveredValue302);
                        double recoveredValue304 = (double)(recoveredValue303);
                        int recoveredValue305 = ((java.awt.Rectangle)(recoveredValue281)).y;
                        int recoveredValue306 = -(recoveredValue305);
                        double recoveredValue307 = (double)(recoveredValue306);
                        java.awt.geom.AffineTransform recoveredValue308 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue304), (double)(recoveredValue307));
                        ((java.awt.geom.AffineTransform)(recoveredValue1)).preConcatenate((java.awt.geom.AffineTransform)(recoveredValue308));
                        java.awt.Color recoveredValue309 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue310 = recoveredValue309;
                        if (recoveredValue309 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue1));
                           return (java.awt.image.RenderedImage)(recoveredValue301);
                        } else {
                           int recoveredValue311 = ((java.awt.Color)(recoveredValue310)).getAlpha();
                           if (recoveredValue311 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue301);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue288)).setPaint((java.awt.Paint)(recoveredValue310));
                              java.awt.geom.Rectangle2D.Float recoveredValue312 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue288)).fill((java.awt.Shape)(recoveredValue312));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue301);
                           }
                        }
                     } else {
                        int recoveredValue313 = ((java.awt.Rectangle)(recoveredValue281)).x;
                        int recoveredValue314 = -(recoveredValue313);
                        double recoveredValue315 = (double)(recoveredValue314);
                        int recoveredValue316 = ((java.awt.Rectangle)(recoveredValue281)).y;
                        int recoveredValue317 = -(recoveredValue316);
                        double recoveredValue318 = (double)(recoveredValue317);
                        java.awt.geom.AffineTransform recoveredValue319 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue315), (double)(recoveredValue318));
                        java.awt.geom.AffineTransform recoveredValue320 = recoveredValue319;
                        java.awt.Color recoveredValue321 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue322 = recoveredValue321;
                        if (recoveredValue321 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue320));
                           return (java.awt.image.RenderedImage)(recoveredValue301);
                        } else {
                           int recoveredValue323 = ((java.awt.Color)(recoveredValue322)).getAlpha();
                           if (recoveredValue323 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue320));
                              return (java.awt.image.RenderedImage)(recoveredValue301);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue288)).setPaint((java.awt.Paint)(recoveredValue322));
                              java.awt.geom.Rectangle2D.Float recoveredValue324 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue288)).fill((java.awt.Shape)(recoveredValue324));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue320));
                              return (java.awt.image.RenderedImage)(recoveredValue301);
                           }
                        }
                     }
                  } catch (com.spire.presentation.packages.sprrofa recoveredValue325) {
                     return (java.awt.image.RenderedImage)(null);
                  }
               } else {
                  ((java.awt.RenderingHints)(recoveredValue293)).add((java.awt.RenderingHints)(recoveredValue296));
                  ((java.awt.Graphics2D)(recoveredValue288)).addRenderingHints((java.util.Map)(recoveredValue293));
                  com.spire.presentation.packages.sprlmfa recoveredValue329 = new com.spire.presentation.packages.sprlmfa((java.awt.image.BufferedImage)(recoveredValue286), (int)((((java.awt.Rectangle)(recoveredValue281)).x)), (int)((((java.awt.Rectangle)(recoveredValue281)).y)), (java.awt.RenderingHints)(recoveredValue296));
                  com.spire.presentation.packages.sprlmfa recoveredValue330 = recoveredValue329;
                  try {
                     if (recoveredValue1 != null) {
                        int recoveredValue331 = ((java.awt.Rectangle)(recoveredValue281)).x;
                        int recoveredValue332 = -(recoveredValue331);
                        double recoveredValue333 = (double)(recoveredValue332);
                        int recoveredValue334 = ((java.awt.Rectangle)(recoveredValue281)).y;
                        int recoveredValue335 = -(recoveredValue334);
                        double recoveredValue336 = (double)(recoveredValue335);
                        java.awt.geom.AffineTransform recoveredValue337 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue333), (double)(recoveredValue336));
                        ((java.awt.geom.AffineTransform)(recoveredValue1)).preConcatenate((java.awt.geom.AffineTransform)(recoveredValue337));
                        java.awt.Color recoveredValue338 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue339 = recoveredValue338;
                        if (recoveredValue338 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue1));
                           return (java.awt.image.RenderedImage)(recoveredValue330);
                        } else {
                           int recoveredValue340 = ((java.awt.Color)(recoveredValue339)).getAlpha();
                           if (recoveredValue340 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue330);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue288)).setPaint((java.awt.Paint)(recoveredValue339));
                              java.awt.geom.Rectangle2D.Float recoveredValue341 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue288)).fill((java.awt.Shape)(recoveredValue341));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue330);
                           }
                        }
                     } else {
                        int recoveredValue342 = ((java.awt.Rectangle)(recoveredValue281)).x;
                        int recoveredValue343 = -(recoveredValue342);
                        double recoveredValue344 = (double)(recoveredValue343);
                        int recoveredValue345 = ((java.awt.Rectangle)(recoveredValue281)).y;
                        int recoveredValue346 = -(recoveredValue345);
                        double recoveredValue347 = (double)(recoveredValue346);
                        java.awt.geom.AffineTransform recoveredValue348 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue344), (double)(recoveredValue347));
                        java.awt.geom.AffineTransform recoveredValue349 = recoveredValue348;
                        java.awt.Color recoveredValue350 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue351 = recoveredValue350;
                        if (recoveredValue350 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue349));
                           return (java.awt.image.RenderedImage)(recoveredValue330);
                        } else {
                           int recoveredValue352 = ((java.awt.Color)(recoveredValue351)).getAlpha();
                           if (recoveredValue352 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue349));
                              return (java.awt.image.RenderedImage)(recoveredValue330);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue288)).setPaint((java.awt.Paint)(recoveredValue351));
                              java.awt.geom.Rectangle2D.Float recoveredValue353 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue288)).fill((java.awt.Shape)(recoveredValue353));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue349));
                              return (java.awt.image.RenderedImage)(recoveredValue330);
                           }
                        }
                     }
                  } catch (com.spire.presentation.packages.sprrofa recoveredValue354) {
                     return (java.awt.image.RenderedImage)(null);
                  }
               }
            } else {
               java.awt.RenderingHints recoveredValue355 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u00A9_;
               ((java.awt.RenderingHints)(recoveredValue293)).add((java.awt.RenderingHints)(recoveredValue355));
               java.awt.RenderingHints recoveredValue356 = ((java.awt.image.renderable.RenderContext)(arg0)).getRenderingHints();
               java.awt.RenderingHints recoveredValue357 = recoveredValue356;
               if (recoveredValue356 == null) {
                  ((java.awt.Graphics2D)(recoveredValue288)).addRenderingHints((java.util.Map)(recoveredValue293));
                  com.spire.presentation.packages.sprlmfa recoveredValue361 = new com.spire.presentation.packages.sprlmfa((java.awt.image.BufferedImage)(recoveredValue286), (int)((((java.awt.Rectangle)(recoveredValue281)).x)), (int)((((java.awt.Rectangle)(recoveredValue281)).y)), (java.awt.RenderingHints)(recoveredValue357));
                  com.spire.presentation.packages.sprlmfa recoveredValue362 = recoveredValue361;
                  try {
                     if (recoveredValue1 != null) {
                        int recoveredValue363 = ((java.awt.Rectangle)(recoveredValue281)).x;
                        int recoveredValue364 = -(recoveredValue363);
                        double recoveredValue365 = (double)(recoveredValue364);
                        int recoveredValue366 = ((java.awt.Rectangle)(recoveredValue281)).y;
                        int recoveredValue367 = -(recoveredValue366);
                        double recoveredValue368 = (double)(recoveredValue367);
                        java.awt.geom.AffineTransform recoveredValue369 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue365), (double)(recoveredValue368));
                        ((java.awt.geom.AffineTransform)(recoveredValue1)).preConcatenate((java.awt.geom.AffineTransform)(recoveredValue369));
                        java.awt.Color recoveredValue370 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue371 = recoveredValue370;
                        if (recoveredValue370 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue1));
                           return (java.awt.image.RenderedImage)(recoveredValue362);
                        } else {
                           int recoveredValue372 = ((java.awt.Color)(recoveredValue371)).getAlpha();
                           if (recoveredValue372 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue362);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue288)).setPaint((java.awt.Paint)(recoveredValue371));
                              java.awt.geom.Rectangle2D.Float recoveredValue373 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue288)).fill((java.awt.Shape)(recoveredValue373));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue362);
                           }
                        }
                     } else {
                        int recoveredValue374 = ((java.awt.Rectangle)(recoveredValue281)).x;
                        int recoveredValue375 = -(recoveredValue374);
                        double recoveredValue376 = (double)(recoveredValue375);
                        int recoveredValue377 = ((java.awt.Rectangle)(recoveredValue281)).y;
                        int recoveredValue378 = -(recoveredValue377);
                        double recoveredValue379 = (double)(recoveredValue378);
                        java.awt.geom.AffineTransform recoveredValue380 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue376), (double)(recoveredValue379));
                        java.awt.geom.AffineTransform recoveredValue381 = recoveredValue380;
                        java.awt.Color recoveredValue382 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue383 = recoveredValue382;
                        if (recoveredValue382 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue381));
                           return (java.awt.image.RenderedImage)(recoveredValue362);
                        } else {
                           int recoveredValue384 = ((java.awt.Color)(recoveredValue383)).getAlpha();
                           if (recoveredValue384 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue381));
                              return (java.awt.image.RenderedImage)(recoveredValue362);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue288)).setPaint((java.awt.Paint)(recoveredValue383));
                              java.awt.geom.Rectangle2D.Float recoveredValue385 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue288)).fill((java.awt.Shape)(recoveredValue385));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue381));
                              return (java.awt.image.RenderedImage)(recoveredValue362);
                           }
                        }
                     }
                  } catch (com.spire.presentation.packages.sprrofa recoveredValue386) {
                     return (java.awt.image.RenderedImage)(null);
                  }
               } else {
                  ((java.awt.RenderingHints)(recoveredValue293)).add((java.awt.RenderingHints)(recoveredValue357));
                  ((java.awt.Graphics2D)(recoveredValue288)).addRenderingHints((java.util.Map)(recoveredValue293));
                  com.spire.presentation.packages.sprlmfa recoveredValue390 = new com.spire.presentation.packages.sprlmfa((java.awt.image.BufferedImage)(recoveredValue286), (int)((((java.awt.Rectangle)(recoveredValue281)).x)), (int)((((java.awt.Rectangle)(recoveredValue281)).y)), (java.awt.RenderingHints)(recoveredValue357));
                  com.spire.presentation.packages.sprlmfa recoveredValue391 = recoveredValue390;
                  try {
                     if (recoveredValue1 != null) {
                        int recoveredValue392 = ((java.awt.Rectangle)(recoveredValue281)).x;
                        int recoveredValue393 = -(recoveredValue392);
                        double recoveredValue394 = (double)(recoveredValue393);
                        int recoveredValue395 = ((java.awt.Rectangle)(recoveredValue281)).y;
                        int recoveredValue396 = -(recoveredValue395);
                        double recoveredValue397 = (double)(recoveredValue396);
                        java.awt.geom.AffineTransform recoveredValue398 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue394), (double)(recoveredValue397));
                        ((java.awt.geom.AffineTransform)(recoveredValue1)).preConcatenate((java.awt.geom.AffineTransform)(recoveredValue398));
                        java.awt.Color recoveredValue399 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue400 = recoveredValue399;
                        if (recoveredValue399 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue1));
                           return (java.awt.image.RenderedImage)(recoveredValue391);
                        } else {
                           int recoveredValue401 = ((java.awt.Color)(recoveredValue400)).getAlpha();
                           if (recoveredValue401 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue391);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue288)).setPaint((java.awt.Paint)(recoveredValue400));
                              java.awt.geom.Rectangle2D.Float recoveredValue402 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue288)).fill((java.awt.Shape)(recoveredValue402));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue391);
                           }
                        }
                     } else {
                        int recoveredValue403 = ((java.awt.Rectangle)(recoveredValue281)).x;
                        int recoveredValue404 = -(recoveredValue403);
                        double recoveredValue405 = (double)(recoveredValue404);
                        int recoveredValue406 = ((java.awt.Rectangle)(recoveredValue281)).y;
                        int recoveredValue407 = -(recoveredValue406);
                        double recoveredValue408 = (double)(recoveredValue407);
                        java.awt.geom.AffineTransform recoveredValue409 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue405), (double)(recoveredValue408));
                        java.awt.geom.AffineTransform recoveredValue410 = recoveredValue409;
                        java.awt.Color recoveredValue411 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue412 = recoveredValue411;
                        if (recoveredValue411 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue410));
                           return (java.awt.image.RenderedImage)(recoveredValue391);
                        } else {
                           int recoveredValue413 = ((java.awt.Color)(recoveredValue412)).getAlpha();
                           if (recoveredValue413 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue410));
                              return (java.awt.image.RenderedImage)(recoveredValue391);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue288)).setPaint((java.awt.Paint)(recoveredValue412));
                              java.awt.geom.Rectangle2D.Float recoveredValue414 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue288)).fill((java.awt.Shape)(recoveredValue414));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue288), (java.awt.geom.AffineTransform)(recoveredValue410));
                              return (java.awt.image.RenderedImage)(recoveredValue391);
                           }
                        }
                     }
                  } catch (com.spire.presentation.packages.sprrofa recoveredValue415) {
                     return (java.awt.image.RenderedImage)(null);
                  }
               }
            }
         } else {
            java.awt.Rectangle recoveredValue416 = ((java.awt.Shape)(recoveredValue2)).getBounds();
            java.awt.Rectangle recoveredValue417 = recoveredValue416;
            java.awt.image.BufferedImage recoveredValue421 = new java.awt.image.BufferedImage((int)((((java.awt.Rectangle)(recoveredValue417)).width)), (int)((((java.awt.Rectangle)(recoveredValue417)).height)), (int)(2));
            java.awt.image.BufferedImage recoveredValue422 = recoveredValue421;
            java.awt.Graphics2D recoveredValue423 = ((java.awt.image.BufferedImage)(recoveredValue421)).createGraphics();
            java.awt.Graphics2D recoveredValue424 = recoveredValue423;
            java.awt.RenderingHints recoveredValue428 = new java.awt.RenderingHints((java.util.Map)((new java.util.HashMap())));
            java.awt.RenderingHints recoveredValue429 = recoveredValue428;
            java.awt.RenderingHints recoveredValue430 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u00A9_;
            if (recoveredValue430 == null) {
               java.awt.RenderingHints recoveredValue431 = ((java.awt.image.renderable.RenderContext)(arg0)).getRenderingHints();
               java.awt.RenderingHints recoveredValue432 = recoveredValue431;
               if (recoveredValue431 == null) {
                  ((java.awt.Graphics2D)(recoveredValue424)).addRenderingHints((java.util.Map)(recoveredValue429));
                  com.spire.presentation.packages.sprlmfa recoveredValue436 = new com.spire.presentation.packages.sprlmfa((java.awt.image.BufferedImage)(recoveredValue422), (int)((((java.awt.Rectangle)(recoveredValue417)).x)), (int)((((java.awt.Rectangle)(recoveredValue417)).y)), (java.awt.RenderingHints)(recoveredValue432));
                  com.spire.presentation.packages.sprlmfa recoveredValue437 = recoveredValue436;
                  try {
                     if (recoveredValue1 != null) {
                        int recoveredValue438 = ((java.awt.Rectangle)(recoveredValue417)).x;
                        int recoveredValue439 = -(recoveredValue438);
                        double recoveredValue440 = (double)(recoveredValue439);
                        int recoveredValue441 = ((java.awt.Rectangle)(recoveredValue417)).y;
                        int recoveredValue442 = -(recoveredValue441);
                        double recoveredValue443 = (double)(recoveredValue442);
                        java.awt.geom.AffineTransform recoveredValue444 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue440), (double)(recoveredValue443));
                        ((java.awt.geom.AffineTransform)(recoveredValue1)).preConcatenate((java.awt.geom.AffineTransform)(recoveredValue444));
                        java.awt.Color recoveredValue445 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue446 = recoveredValue445;
                        if (recoveredValue445 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue1));
                           return (java.awt.image.RenderedImage)(recoveredValue437);
                        } else {
                           int recoveredValue447 = ((java.awt.Color)(recoveredValue446)).getAlpha();
                           if (recoveredValue447 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue437);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue424)).setPaint((java.awt.Paint)(recoveredValue446));
                              java.awt.geom.Rectangle2D.Float recoveredValue448 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue424)).fill((java.awt.Shape)(recoveredValue448));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue437);
                           }
                        }
                     } else {
                        int recoveredValue449 = ((java.awt.Rectangle)(recoveredValue417)).x;
                        int recoveredValue450 = -(recoveredValue449);
                        double recoveredValue451 = (double)(recoveredValue450);
                        int recoveredValue452 = ((java.awt.Rectangle)(recoveredValue417)).y;
                        int recoveredValue453 = -(recoveredValue452);
                        double recoveredValue454 = (double)(recoveredValue453);
                        java.awt.geom.AffineTransform recoveredValue455 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue451), (double)(recoveredValue454));
                        java.awt.geom.AffineTransform recoveredValue456 = recoveredValue455;
                        java.awt.Color recoveredValue457 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue458 = recoveredValue457;
                        if (recoveredValue457 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue456));
                           return (java.awt.image.RenderedImage)(recoveredValue437);
                        } else {
                           int recoveredValue459 = ((java.awt.Color)(recoveredValue458)).getAlpha();
                           if (recoveredValue459 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue456));
                              return (java.awt.image.RenderedImage)(recoveredValue437);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue424)).setPaint((java.awt.Paint)(recoveredValue458));
                              java.awt.geom.Rectangle2D.Float recoveredValue460 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue424)).fill((java.awt.Shape)(recoveredValue460));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue456));
                              return (java.awt.image.RenderedImage)(recoveredValue437);
                           }
                        }
                     }
                  } catch (com.spire.presentation.packages.sprrofa recoveredValue461) {
                     return (java.awt.image.RenderedImage)(null);
                  }
               } else {
                  ((java.awt.RenderingHints)(recoveredValue429)).add((java.awt.RenderingHints)(recoveredValue432));
                  ((java.awt.Graphics2D)(recoveredValue424)).addRenderingHints((java.util.Map)(recoveredValue429));
                  com.spire.presentation.packages.sprlmfa recoveredValue465 = new com.spire.presentation.packages.sprlmfa((java.awt.image.BufferedImage)(recoveredValue422), (int)((((java.awt.Rectangle)(recoveredValue417)).x)), (int)((((java.awt.Rectangle)(recoveredValue417)).y)), (java.awt.RenderingHints)(recoveredValue432));
                  com.spire.presentation.packages.sprlmfa recoveredValue466 = recoveredValue465;
                  try {
                     if (recoveredValue1 != null) {
                        int recoveredValue467 = ((java.awt.Rectangle)(recoveredValue417)).x;
                        int recoveredValue468 = -(recoveredValue467);
                        double recoveredValue469 = (double)(recoveredValue468);
                        int recoveredValue470 = ((java.awt.Rectangle)(recoveredValue417)).y;
                        int recoveredValue471 = -(recoveredValue470);
                        double recoveredValue472 = (double)(recoveredValue471);
                        java.awt.geom.AffineTransform recoveredValue473 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue469), (double)(recoveredValue472));
                        ((java.awt.geom.AffineTransform)(recoveredValue1)).preConcatenate((java.awt.geom.AffineTransform)(recoveredValue473));
                        java.awt.Color recoveredValue474 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue475 = recoveredValue474;
                        if (recoveredValue474 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue1));
                           return (java.awt.image.RenderedImage)(recoveredValue466);
                        } else {
                           int recoveredValue476 = ((java.awt.Color)(recoveredValue475)).getAlpha();
                           if (recoveredValue476 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue466);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue424)).setPaint((java.awt.Paint)(recoveredValue475));
                              java.awt.geom.Rectangle2D.Float recoveredValue477 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue424)).fill((java.awt.Shape)(recoveredValue477));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue466);
                           }
                        }
                     } else {
                        int recoveredValue478 = ((java.awt.Rectangle)(recoveredValue417)).x;
                        int recoveredValue479 = -(recoveredValue478);
                        double recoveredValue480 = (double)(recoveredValue479);
                        int recoveredValue481 = ((java.awt.Rectangle)(recoveredValue417)).y;
                        int recoveredValue482 = -(recoveredValue481);
                        double recoveredValue483 = (double)(recoveredValue482);
                        java.awt.geom.AffineTransform recoveredValue484 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue480), (double)(recoveredValue483));
                        java.awt.geom.AffineTransform recoveredValue485 = recoveredValue484;
                        java.awt.Color recoveredValue486 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue487 = recoveredValue486;
                        if (recoveredValue486 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue485));
                           return (java.awt.image.RenderedImage)(recoveredValue466);
                        } else {
                           int recoveredValue488 = ((java.awt.Color)(recoveredValue487)).getAlpha();
                           if (recoveredValue488 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue485));
                              return (java.awt.image.RenderedImage)(recoveredValue466);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue424)).setPaint((java.awt.Paint)(recoveredValue487));
                              java.awt.geom.Rectangle2D.Float recoveredValue489 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue424)).fill((java.awt.Shape)(recoveredValue489));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue485));
                              return (java.awt.image.RenderedImage)(recoveredValue466);
                           }
                        }
                     }
                  } catch (com.spire.presentation.packages.sprrofa recoveredValue490) {
                     return (java.awt.image.RenderedImage)(null);
                  }
               }
            } else {
               java.awt.RenderingHints recoveredValue491 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u00A9_;
               ((java.awt.RenderingHints)(recoveredValue429)).add((java.awt.RenderingHints)(recoveredValue491));
               java.awt.RenderingHints recoveredValue492 = ((java.awt.image.renderable.RenderContext)(arg0)).getRenderingHints();
               java.awt.RenderingHints recoveredValue493 = recoveredValue492;
               if (recoveredValue492 == null) {
                  ((java.awt.Graphics2D)(recoveredValue424)).addRenderingHints((java.util.Map)(recoveredValue429));
                  com.spire.presentation.packages.sprlmfa recoveredValue497 = new com.spire.presentation.packages.sprlmfa((java.awt.image.BufferedImage)(recoveredValue422), (int)((((java.awt.Rectangle)(recoveredValue417)).x)), (int)((((java.awt.Rectangle)(recoveredValue417)).y)), (java.awt.RenderingHints)(recoveredValue493));
                  com.spire.presentation.packages.sprlmfa recoveredValue498 = recoveredValue497;
                  try {
                     if (recoveredValue1 != null) {
                        int recoveredValue499 = ((java.awt.Rectangle)(recoveredValue417)).x;
                        int recoveredValue500 = -(recoveredValue499);
                        double recoveredValue501 = (double)(recoveredValue500);
                        int recoveredValue502 = ((java.awt.Rectangle)(recoveredValue417)).y;
                        int recoveredValue503 = -(recoveredValue502);
                        double recoveredValue504 = (double)(recoveredValue503);
                        java.awt.geom.AffineTransform recoveredValue505 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue501), (double)(recoveredValue504));
                        ((java.awt.geom.AffineTransform)(recoveredValue1)).preConcatenate((java.awt.geom.AffineTransform)(recoveredValue505));
                        java.awt.Color recoveredValue506 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue507 = recoveredValue506;
                        if (recoveredValue506 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue1));
                           return (java.awt.image.RenderedImage)(recoveredValue498);
                        } else {
                           int recoveredValue508 = ((java.awt.Color)(recoveredValue507)).getAlpha();
                           if (recoveredValue508 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue498);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue424)).setPaint((java.awt.Paint)(recoveredValue507));
                              java.awt.geom.Rectangle2D.Float recoveredValue509 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue424)).fill((java.awt.Shape)(recoveredValue509));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue498);
                           }
                        }
                     } else {
                        int recoveredValue510 = ((java.awt.Rectangle)(recoveredValue417)).x;
                        int recoveredValue511 = -(recoveredValue510);
                        double recoveredValue512 = (double)(recoveredValue511);
                        int recoveredValue513 = ((java.awt.Rectangle)(recoveredValue417)).y;
                        int recoveredValue514 = -(recoveredValue513);
                        double recoveredValue515 = (double)(recoveredValue514);
                        java.awt.geom.AffineTransform recoveredValue516 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue512), (double)(recoveredValue515));
                        java.awt.geom.AffineTransform recoveredValue517 = recoveredValue516;
                        java.awt.Color recoveredValue518 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue519 = recoveredValue518;
                        if (recoveredValue518 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue517));
                           return (java.awt.image.RenderedImage)(recoveredValue498);
                        } else {
                           int recoveredValue520 = ((java.awt.Color)(recoveredValue519)).getAlpha();
                           if (recoveredValue520 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue517));
                              return (java.awt.image.RenderedImage)(recoveredValue498);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue424)).setPaint((java.awt.Paint)(recoveredValue519));
                              java.awt.geom.Rectangle2D.Float recoveredValue521 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue424)).fill((java.awt.Shape)(recoveredValue521));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue517));
                              return (java.awt.image.RenderedImage)(recoveredValue498);
                           }
                        }
                     }
                  } catch (com.spire.presentation.packages.sprrofa recoveredValue522) {
                     return (java.awt.image.RenderedImage)(null);
                  }
               } else {
                  ((java.awt.RenderingHints)(recoveredValue429)).add((java.awt.RenderingHints)(recoveredValue493));
                  ((java.awt.Graphics2D)(recoveredValue424)).addRenderingHints((java.util.Map)(recoveredValue429));
                  com.spire.presentation.packages.sprlmfa recoveredValue526 = new com.spire.presentation.packages.sprlmfa((java.awt.image.BufferedImage)(recoveredValue422), (int)((((java.awt.Rectangle)(recoveredValue417)).x)), (int)((((java.awt.Rectangle)(recoveredValue417)).y)), (java.awt.RenderingHints)(recoveredValue493));
                  com.spire.presentation.packages.sprlmfa recoveredValue527 = recoveredValue526;
                  try {
                     if (recoveredValue1 != null) {
                        int recoveredValue528 = ((java.awt.Rectangle)(recoveredValue417)).x;
                        int recoveredValue529 = -(recoveredValue528);
                        double recoveredValue530 = (double)(recoveredValue529);
                        int recoveredValue531 = ((java.awt.Rectangle)(recoveredValue417)).y;
                        int recoveredValue532 = -(recoveredValue531);
                        double recoveredValue533 = (double)(recoveredValue532);
                        java.awt.geom.AffineTransform recoveredValue534 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue530), (double)(recoveredValue533));
                        ((java.awt.geom.AffineTransform)(recoveredValue1)).preConcatenate((java.awt.geom.AffineTransform)(recoveredValue534));
                        java.awt.Color recoveredValue535 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue536 = recoveredValue535;
                        if (recoveredValue535 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue1));
                           return (java.awt.image.RenderedImage)(recoveredValue527);
                        } else {
                           int recoveredValue537 = ((java.awt.Color)(recoveredValue536)).getAlpha();
                           if (recoveredValue537 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue527);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue424)).setPaint((java.awt.Paint)(recoveredValue536));
                              java.awt.geom.Rectangle2D.Float recoveredValue538 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue424)).fill((java.awt.Shape)(recoveredValue538));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue1));
                              return (java.awt.image.RenderedImage)(recoveredValue527);
                           }
                        }
                     } else {
                        int recoveredValue539 = ((java.awt.Rectangle)(recoveredValue417)).x;
                        int recoveredValue540 = -(recoveredValue539);
                        double recoveredValue541 = (double)(recoveredValue540);
                        int recoveredValue542 = ((java.awt.Rectangle)(recoveredValue417)).y;
                        int recoveredValue543 = -(recoveredValue542);
                        double recoveredValue544 = (double)(recoveredValue543);
                        java.awt.geom.AffineTransform recoveredValue545 = java.awt.geom.AffineTransform.getTranslateInstance((double)(recoveredValue541), (double)(recoveredValue544));
                        java.awt.geom.AffineTransform recoveredValue546 = recoveredValue545;
                        java.awt.Color recoveredValue547 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u201C_;
                        java.awt.Color recoveredValue548 = recoveredValue547;
                        if (recoveredValue547 == null) {
                           ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue546));
                           return (java.awt.image.RenderedImage)(recoveredValue527);
                        } else {
                           int recoveredValue549 = ((java.awt.Color)(recoveredValue548)).getAlpha();
                           if (recoveredValue549 <= 0) {
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue546));
                              return (java.awt.image.RenderedImage)(recoveredValue527);
                           } else {
                              ((java.awt.Graphics2D)(recoveredValue424)).setPaint((java.awt.Paint)(recoveredValue548));
                              java.awt.geom.Rectangle2D.Float recoveredValue550 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_;
                              ((java.awt.Graphics2D)(recoveredValue424)).fill((java.awt.Shape)(recoveredValue550));
                              ((com.spire.presentation.packages.spriega)(this)).spr_u00AC__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue424), (java.awt.geom.AffineTransform)(recoveredValue546));
                              return (java.awt.image.RenderedImage)(recoveredValue527);
                           }
                        }
                     }
                  } catch (com.spire.presentation.packages.sprrofa recoveredValue551) {
                     return (java.awt.image.RenderedImage)(null);
                  }
               }
            }
         }
      }
   }

   @Override
   public void spr_u2546__u2021__uFEFF__u2014_/* $VF was: spr╆‡﻿— */(Graphics2D graphics2d) {
      this.spr_u201D_ = new sprocga(graphics2d);
   }

   @Override
   public boolean spr_u25A4__u2515_/* $VF was: spr▤┕ */() {
      return false;
   }

   @Override
   public sprdoa spr_u2042__u2020__uFEFF__u2014_/* $VF was: spr⁂†﻿— */(int i) {
      if (i >= this.spr_u258C__u2021__uFEFF__u2014_/* $VF was: spr▌‡﻿— */()) {
         throw new sprquha(sprsky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005o\bd\u0014!\u0003t\u0018!\u0003gLs\ro\u000bd"));
      } else {
         return this.spr_u203C_[i];
      }
   }

   public static sprzaga spr_u21C6__u2046__uFEFF__u2014_/* $VF was: spr⇆⁆﻿— */(Rectangle rectangle, Dimension dimension, float f, float f1, sprrwa sprrwa) {
      if (!(f <= 0.0F) && !(f1 <= 0.0F)) {
         float f2 = 2540.0F / f;
         float f3 = 2540.0F / f1;
         return new sprzaga(
            new Rectangle(Math.round(rectangle.x * f2), Math.round(rectangle.y * f3), Math.round(rectangle.width * f2), Math.round(rectangle.height * f3)),
            dimension,
            new Dimension((int)Math.round(dimension.width / f * 25.4), (int)Math.round(dimension.height / f1 * 25.4)),
            sprrwa
         );
      } else {
         throw new IllegalArgumentException(
            sprsky.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0003u\u0004!\bq\u0005YL`\u0002eLe\u001ch5!\u0001t\u001fuLc\t!\u000bs\t`\u0018d\u001e!\u0018i\roL1")
         );
      }
   }

   public void spr_u2545__u2046__uFEFF__u2014_/* $VF was: spr╅⁆﻿— */(OutputStream outputstream) throws IOException {
      sprpdja sprpdja = new sprpdja();
      this.spr_u250B__u2122__uFEFF__u2014_/* $VF was: spr┋™﻿— */(sprpdja);
      outputstream.write(sprpdja.spr_u2157__uFE3B_/* $VF was: spr⅗︻ */(), 0, (int)sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */());
   }

   @Override
   public void spr_u222C__u2020__uFEFF__u2014_/* $VF was: spr∬†﻿— */(int i, sprdoa sprdoa, Graphics2D graphics2d) {
      spridga spridga = (spridga)sprdoa;

      try {
         spridga.spr_u2550__u2018_/* $VF was: spr═‘ */(this.spr_u201D_, this, 0);
      } catch (sprrofa sprrofa) {
         this.spr_u201D_.spr_u2109__u2013_/* $VF was: spr℉– */();
         throw new spreica(
            sprxbc.spr_u2156__u201C_/* $VF was: spr⅖“ */("(<\u001f!\u001fn\u001d\"\f7\u0004 \nn\u0000+\u0019/\u000b'\u0001+"),
            new sprrofa(
               new StringBuilder()
                  .insert(0, sprsky.spr_u2156__u201C_/* $VF was: spr⅖“ */(")s\u001en\u001e!\u001ed\u0002e\ts\u0005o\u000b!\u001ed\u000fn\u001eeLo\u0019l\u000ed\u001e!"))
                  .append(i)
                  .toString(),
               sprrofa
            )
         );
      }
   }

   public sprrcga spr_u2530__u2122_/* $VF was: spr┰™ */() {
      return this.spr_u2031_;
   }

   public static sprzaga spr_u2247__u2046__uFEFF__u2014_/* $VF was: spr≇⁆﻿— */(Rectangle rectangle, Dimension dimension, float f, float f1) {
      return spr_u21C6__u2046__uFEFF__u2014_/* $VF was: spr⇆⁆﻿— */(rectangle, dimension, f, f1, null);
   }

   @Override
   public int spr_u258C__u2021__uFEFF__u2014_/* $VF was: spr▌‡﻿— */() {
      return this.spr_u203C_ == null ? 0 : this.spr_u203C_.length;
   }

   

   public static spriega spr_u2581__u2021__uFEFF__u2014_/* $VF was: spr▁‡﻿— */(BufferedImage bufferedimage) throws sprrofa {
      int[] aint1 = new int[1];
      boolean flag = true;
      int[] aint = aint1;
      sproxfa sproxfa = new sproxfa(bufferedimage, false, aint);
      Rectangle rectangle = new Rectangle(bufferedimage.getMinX(), bufferedimage.getMinY(), bufferedimage.getWidth(), bufferedimage.getHeight());
      return spr_u2583__u2020__uFEFF__u2014_/* $VF was: spr▃†﻿— */(sproxfa, rectangle, rectangle, sproxfa.spr_u2021_.getColorModel().hasAlpha() ? 114 : 81);
   }

   public void spr_u251D__u250B_/* $VF was: spr┝┋ */(String s) throws IOException {
      FileOutputStream fileoutputstream = null;

      try {
         fileoutputstream = new FileOutputStream(s);
         this.spr_u2545__u2046__uFEFF__u2014_/* $VF was: spr╅⁆﻿— */(fileoutputstream);
      } finally {
         if (fileoutputstream != null) {
            fileoutputstream.close();
         }
      }
   }

   @Override
   public float spr_u2026__u2513_/* $VF was: spr…┓ */() {
      return (float)(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2544__uFEFF__u2014_.getWidth() / this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2584_.getWidth() * 25.4F);
   }

   @Override
   public void spr_u250B__u2122__uFEFF__u2014_/* $VF was: spr┋™﻿— */(spreen spreen) {
      int i = 0;
      int j = 0;
      int k = 0;

      int l;
      for (int j2 = l = 0; j2 < this.spr_u203C_.length; j2 = ++l) {
         spridga spridgax;
         int i1;
         if ((i1 = sprjsfa.spr_u215F__u2021__uFEFF__u2014_/* $VF was: spr⅟‡﻿— */((spridgax = this.spr_u203C_[l]).spr_u252F__u2013_/* $VF was: spr┯– */())) > i) {
            i = i1;
         }

         k++;
         j += i1;
      }

      this.spr_u2031_.spr_u2538_ = j;
      this.spr_u2031_.spr_u252E__uFEFF__u2014_ = k;
      byte[] abyte1 = new byte[i + 4];
      boolean flag = true;
      byte[] abyte = abyte1;

      int l1;
      for (int i2 = l1 = 0; i2 < this.spr_u203C_.length; i2 = l1) {
         int j1;
         spridga spridga;
         int k1 = sprjsfa.spr_u215F__u2021__uFEFF__u2014_/* $VF was: spr⅟‡﻿— */(j1 = (spridga = this.spr_u203C_[l1]).spr_u252F__u2013_/* $VF was: spr┯– */());
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, 0, spridga.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, 4, k1);
         if (j1 < k1) {
            Arrays.fill(abyte, j1, j1 + 4, (byte)0);
         }

         if (spridga.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, 8) != j1) {
            throw new AssertionError(
               sprxbc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "$ \u0019+\u001f \f\"M+\u001f<\u0002<Wn(\u0003+n\u001f+\u000e!\u001f*M=\u00044\bn\t!\b=M \u0002:M#\f:\u000e&M/\u000e:\u0018/\u0001n\u0003;\u0000,\b<M!\u000bn\u000f7\u0019+\u001en\u001a<\u0004:\u0019+\u0003`"
               )
            );
         }

         l1++;
         spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, k1);
      }
   }

   

   @Override
   public void spr_u251A__u2021__uFEFF__u2014_/* $VF was: spr┚‡﻿— */(Graphics2D graphics2d) {
      this.spr_u201D_.spr_u2109__u2013_/* $VF was: spr℉– */();
   }

   @Override
   public float spr_u2544__u250F_/* $VF was: spr╄┏ */() {
      return (float)(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2544__uFEFF__u2014_.getHeight() / this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2584_.getHeight() * 25.4F);
   }

   public void spr_u2528__u2020__uFEFF__u2014_/* $VF was: spr┨†﻿— */(File file1) throws IOException {
      FileOutputStream fileoutputstream = null;

      try {
         fileoutputstream = new FileOutputStream(file1);
         this.spr_u2545__u2046__uFEFF__u2014_/* $VF was: spr╅⁆﻿— */(fileoutputstream);
      } finally {
         if (fileoutputstream != null) {
            fileoutputstream.close();
         }
      }
   }

   @Override
   public void spr_u251C__u2021__uFEFF__u2014_/* $VF was: spr├‡﻿— */() {
      ArrayList arraylist = new ArrayList();

      int i;
      for (int j = i = 0; j < this.spr_u203C_.length; j = ++i) {
         if (this.spr_u203C_[i] instanceof sprrfga) {
            this.spr_u2122__u2021__uFEFF__u2014_/* $VF was: spr™‡﻿— */(arraylist, ((sprrfga)this.spr_u203C_[i]).spr_u00B6__uFEFF__u2014_);
         } else if (this.spr_u203C_[i] instanceof sprjxfa) {
            this.spr_u2122__u2021__uFEFF__u2014_/* $VF was: spr™‡﻿— */(arraylist, ((sprjxfa)this.spr_u203C_[i]).spr_u215F_);
         } else if (this.spr_u203C_[i] instanceof sprgaga) {
            this.spr_u2122__u2021__uFEFF__u2014_/* $VF was: spr™‡﻿— */(arraylist, ((sprgaga)this.spr_u203C_[i]).spr_u00B6__uFEFF__u2014_);
         } else if (this.spr_u203C_[i] instanceof sprmzfa) {
            this.spr_u2122__u2021__uFEFF__u2014_/* $VF was: spr™‡﻿— */(arraylist, ((sprmzfa)this.spr_u203C_[i]).spr_u2525__uFEFF__u2014_);
         } else if (this.spr_u203C_[i] instanceof sprzdga) {
            this.spr_u2122__u2021__uFEFF__u2014_/* $VF was: spr™‡﻿— */(arraylist, ((sprzdga)this.spr_u203C_[i]).spr_u00B6__uFEFF__u2014_);
         } else if (this.spr_u203C_[i] instanceof sprbwfa) {
            this.spr_u2122__u2021__uFEFF__u2014_/* $VF was: spr™‡﻿— */(arraylist, ((sprbwfa)this.spr_u203C_[i]).spr_u258F__uFEFF__u2014_);
         } else if (this.spr_u203C_[i] instanceof spreega) {
            this.spr_u2122__u2021__uFEFF__u2014_/* $VF was: spr™‡﻿— */(arraylist, ((spreega)this.spr_u203C_[i]).spr_u201D_);
         } else if (this.spr_u203C_[i] instanceof sprhyfa) {
            this.spr_u2122__u2021__uFEFF__u2014_/* $VF was: spr™‡﻿— */(arraylist, ((sprhyfa)this.spr_u203C_[i]).spr_u2031_);
         } else if (this.spr_u203C_[i] instanceof sprdxfa) {
            this.spr_u2122__u2021__uFEFF__u2014_/* $VF was: spr™‡﻿— */(arraylist, ((sprdxfa)this.spr_u203C_[i]).spr_u00B6_);
         }
      }

      sprtwfa[] asprtwfa = new sprtwfa[arraylist.size()];
      boolean flag = true;
      this.spr_u2018_ = asprtwfa;
      arraylist.toArray(this.spr_u2018_);
   }

   public void spr_u21AE__uFEFF__u2014_/* $VF was: spr↮﻿— */(OutputStream outputstream) throws IOException {
      this.spr_u2545__u2046__uFEFF__u2014_/* $VF was: spr╅⁆﻿— */(outputstream);
   }

   public static spriega spr_u2589__u2013_/* $VF was: spr▉– */(byte[] abyte) throws sprrofa {
      int[] aint1 = new int[1];
      boolean flag = true;
      int[] aint = aint1;
      sproxfa sproxfa = new sproxfa(abyte, aint);
      Rectangle rectangle = new Rectangle(sproxfa.spr_u2021_.getMinX(), sproxfa.spr_u2021_.getMinY(), sproxfa.spr_u2021_.getWidth(), sproxfa.spr_u2021_.getHeight());
      return spr_u2583__u2020__uFEFF__u2014_/* $VF was: spr▃†﻿— */(sproxfa, rectangle, rectangle, sproxfa.spr_u2021_.getColorModel().hasAlpha() ? 114 : 81);
   }

   @Override
   public void spr_u251B__u2020__uFEFF__u2014_(java.awt.Graphics2D arg0) throws com.spire.presentation.packages.sprrofa {
      com.spire.presentation.packages.sprocga recoveredValue1 = new com.spire.presentation.packages.sprocga((java.awt.Graphics2D)(arg0));
      com.spire.presentation.packages.sprocga recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.spridga[] recoveredValue3 = ((com.spire.presentation.packages.spriega)(this)).spr_u203C_;
      int recoveredValue4 = recoveredValue3.length;
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue32;
      tryExitrecoveredValue8: {
try {
         int recoveredValue9 = 0;
         recoveredValue7 = (int)(recoveredValue9);
         int recoveredValue10 = (int)(recoveredValue9);
         looprecoveredValue11: while (true) {
            if (recoveredValue10 >= recoveredValue5) {
               recoveredValue32 = (int)(recoveredValue10);
               break tryExitrecoveredValue8;
            } else {
               com.spire.presentation.packages.spridga[] recoveredValue13 = ((com.spire.presentation.packages.spriega)(this)).spr_u203C_;
               com.spire.presentation.packages.spridga recoveredValue14 = recoveredValue13[recoveredValue10];
               int recoveredValue15 = recoveredValue10 + (1);
               recoveredValue7 = (int)(recoveredValue15);
               ((com.spire.presentation.packages.spridga)(recoveredValue14)).spr_u2550__u2018_((com.spire.presentation.packages.sprocga)(recoveredValue2), (com.spire.presentation.packages.sprgsfa)(this), (int)(recoveredValue10));
               int recoveredValue16 = (int)(recoveredValue15);
               recoveredValue10 = recoveredValue16;
               continue looprecoveredValue11;
            }
         }
      } catch (com.spire.presentation.packages.sprrofa recoveredValue17) {
         int recoveredValue18 = recoveredValue7;
         ((com.spire.presentation.packages.sprocga)(recoveredValue2)).spr_u2109__u2013_();
         com.spire.presentation.packages.sprrofa recoveredValue31 = new com.spire.presentation.packages.sprrofa((java.lang.String)((com.spire.presentation.packages.sprsky.spr_u2156__u201C_((java.lang.String)((")s\u001en\u001e!\u001cm\rx\u0005o\u000b!\u0001d\u0018`\nh\u0000d"))))), (java.lang.Throwable)((new com.spire.presentation.packages.sprrofa((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxbc.spr_u2156__u201C_((java.lang.String)(("(<\u001f!\u001fn\u001f+\u0003*\b<\u0004 \nn\u001f+\u000e!\u001f*M \u0018#\u000f+\u001fn"))))))))).append((int)(recoveredValue18))))).toString())), (java.lang.Throwable)(recoveredValue17)))));
         throw recoveredValue31;
      }
      }
      ((com.spire.presentation.packages.sprocga)(recoveredValue2)).spr_u2109__u2013_();
      java.util.ArrayList recoveredValue33 = ((com.spire.presentation.packages.sprocga)(recoveredValue2)).spr_u2023_;
      if (recoveredValue33 == null) {
         return;
      } else {
         java.util.ArrayList recoveredValue34 = ((com.spire.presentation.packages.sprocga)(recoveredValue2)).spr_u2023_;
         int recoveredValue35 = ((java.util.ArrayList)(recoveredValue34)).size();
         int recoveredValue36 = recoveredValue35;
         com.spire.presentation.packages.sprhpfa[] recoveredValue37 = new com.spire.presentation.packages.sprhpfa[recoveredValue35];
         ((com.spire.presentation.packages.sprgsfa)(this)).spr_u203C_ = recoveredValue37;
         int recoveredValue38 = 0;
         int recoveredValue39 = (int)(recoveredValue38);
         int recoveredValue40 = (int)(0);
         looprecoveredValue41: while (true) {
            if (recoveredValue40 >= recoveredValue36) {
               return;
            } else {
               com.spire.presentation.packages.sprhpfa[] recoveredValue42 = ((com.spire.presentation.packages.sprgsfa)(this)).spr_u203C_;
               java.util.ArrayList recoveredValue43 = ((com.spire.presentation.packages.sprocga)(recoveredValue2)).spr_u2023_;
               java.lang.Object recoveredValue44 = ((java.util.ArrayList)(recoveredValue43)).get((int)(recoveredValue39));
               com.spire.presentation.packages.sprhpfa recoveredValue45 = (com.spire.presentation.packages.sprhpfa)((java.lang.Object)(recoveredValue44));
               int recoveredValue46 = recoveredValue39 + (1);
               ((java.lang.Object[])(recoveredValue42))[recoveredValue39] = recoveredValue45;
               int recoveredValue47 = (int)(recoveredValue46);
               int recoveredValue48 = (int)(recoveredValue46);
               recoveredValue39 = recoveredValue47;
               recoveredValue40 = recoveredValue48;
               continue looprecoveredValue41;
            }
         }
      }
   }

   @Override
   public sprwqfa[] spr_u2122__u2018_/* $VF was: spr™‘ */() {
      ArrayList arraylist = new ArrayList();

      int i;
      for (int j = i = 0; j < this.spr_u203C_.length; j = ++i) {
         if (this.spr_u203C_[i] instanceof sprsyfa) {
            arraylist.add(new sprwqfa(this, i));
         }
      }

      sprwqfa[] asprwqfa1 = new sprwqfa[arraylist.size()];
      boolean flag = true;
      sprwqfa[] asprwqfa = asprwqfa1;
      arraylist.toArray(asprwqfa);
      return asprwqfa;
   }

   @Override
   public void spr_u00AC__u2020__uFEFF__u2014_/* $VF was: spr¬†﻿— */(Graphics2D graphics2d, AffineTransform affinetransform) throws sprrofa {
      if (affinetransform == null) {
         this.spr_u251B__u2020__uFEFF__u2014_/* $VF was: spr┛†﻿— */(graphics2d);
      } else {
         AffineTransform affinetransform1;
         AffineTransform affinetransform2 = affinetransform1 = graphics2d.getTransform();
         AffineTransform affinetransform3;
         (affinetransform2 == null ? (affinetransform3 = new AffineTransform()) : (affinetransform3 = (AffineTransform)affinetransform2.clone()))
            .concatenate(affinetransform);
         graphics2d.setTransform(affinetransform3);
         this.spr_u251B__u2020__uFEFF__u2014_/* $VF was: spr┛†﻿— */(graphics2d);
         graphics2d.setTransform(affinetransform1);
      }
   }

   private static com.spire.presentation.packages.spriega spr_u2583__u2020__uFEFF__u2014_(com.spire.presentation.packages.sproxfa arg0, java.awt.Rectangle arg1, java.awt.Rectangle arg2, int arg3) {
      try {
         com.spire.presentation.packages.spriega recoveredValue4 = new com.spire.presentation.packages.spriega((java.io.InputStream)((new java.io.ByteArrayInputStream((byte[])((com.spire.presentation.packages.spriega.spr_u2590__u2021__uFEFF__u2014_()))))));
         com.spire.presentation.packages.spriega recoveredValue5 = recoveredValue4;
         java.util.ArrayList recoveredValue7 = new java.util.ArrayList();
         java.util.ArrayList recoveredValue8 = recoveredValue7;
         int recoveredValue9 = 0;
         com.spire.presentation.packages.spridga[] recoveredValue10 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
         com.spire.presentation.packages.spridga recoveredValue11 = recoveredValue10[0];
         com.spire.presentation.packages.sprrcga recoveredValue12 = (com.spire.presentation.packages.sprrcga)((java.lang.Object)(recoveredValue11));
         com.spire.presentation.packages.sprrcga recoveredValue13 = recoveredValue12;
         java.awt.Dimension recoveredValue15 = new java.awt.Dimension((int)(1280), (int)(1024));
         ((com.spire.presentation.packages.sprrcga)(recoveredValue13)).spr_u2544__uFEFF__u2014_ = recoveredValue15;
         java.awt.Dimension recoveredValue17 = new java.awt.Dimension((int)(333), (int)(266));
         ((com.spire.presentation.packages.sprrcga)(recoveredValue13)).spr_u2584_ = recoveredValue17;
         java.awt.Dimension recoveredValue18 = ((com.spire.presentation.packages.sprrcga)(recoveredValue13)).spr_u2544__uFEFF__u2014_;
         double recoveredValue19 = ((java.awt.Dimension)(recoveredValue18)).getWidth();
         java.awt.Dimension recoveredValue20 = ((com.spire.presentation.packages.sprrcga)(recoveredValue13)).spr_u2584_;
         double recoveredValue21 = ((java.awt.Dimension)(recoveredValue20)).getWidth();
         double recoveredValue22 = (recoveredValue19 / recoveredValue21);
         double recoveredValue23 = recoveredValue22;
         java.awt.Dimension recoveredValue24 = ((com.spire.presentation.packages.sprrcga)(recoveredValue13)).spr_u2544__uFEFF__u2014_;
         double recoveredValue25 = ((java.awt.Dimension)(recoveredValue24)).getHeight();
         java.awt.Dimension recoveredValue26 = ((com.spire.presentation.packages.sprrcga)(recoveredValue13)).spr_u2584_;
         double recoveredValue27 = ((java.awt.Dimension)(recoveredValue26)).getHeight();
         double recoveredValue28 = (recoveredValue25 / recoveredValue27);
         double recoveredValue29 = recoveredValue28;
         java.awt.Rectangle recoveredValue45 = new java.awt.Rectangle((int)(0), (int)(0), (int)(((int)((java.lang.Math.round((double)(((((double)((((((java.awt.image.BufferedImage)((((com.spire.presentation.packages.sproxfa)(arg0)).spr_u2021_))).getWidth()) * 100)))) / recoveredValue23)))))))), (int)(((int)((java.lang.Math.round((double)(((((double)((((((java.awt.image.BufferedImage)((((com.spire.presentation.packages.sproxfa)(arg0)).spr_u2021_))).getHeight()) * 100)))) / recoveredValue29)))))))));
         ((com.spire.presentation.packages.sprrcga)(recoveredValue13)).spr_u2031_ = recoveredValue45;
         java.awt.geom.Rectangle2D.Float recoveredValue67 = new java.awt.geom.Rectangle2D.Float((float)(((float)((((((((java.awt.Rectangle)((((com.spire.presentation.packages.sprrcga)(recoveredValue13)).spr_u2031_))).getX()) / 100.0D)) * recoveredValue23))))), (float)(((float)((((((((java.awt.Rectangle)((((com.spire.presentation.packages.sprrcga)(recoveredValue13)).spr_u2031_))).getY()) / 100.0D)) * recoveredValue29))))), (float)(((float)((((((((java.awt.Rectangle)((((com.spire.presentation.packages.sprrcga)(recoveredValue13)).spr_u2031_))).getWidth()) / 100.0D)) * recoveredValue23))))), (float)(((float)((((((((java.awt.Rectangle)((((com.spire.presentation.packages.sprrcga)(recoveredValue13)).spr_u2031_))).getHeight()) / 100.0D)) * recoveredValue29))))));
         ((com.spire.presentation.packages.sprgsfa)(recoveredValue5)).spr_u2026_ = recoveredValue67;
         int recoveredValue68 = (int)(recoveredValue9);
         com.spire.presentation.packages.spriega recoveredValue69 = (com.spire.presentation.packages.spriega)(recoveredValue5);
         looprecoveredValue70: while (true) {
            com.spire.presentation.packages.spridga[] recoveredValue71 = ((com.spire.presentation.packages.spriega)(recoveredValue69)).spr_u203C_;
            com.spire.presentation.packages.spridga recoveredValue72 = recoveredValue71[recoveredValue68];
            boolean recoveredValue73 = ((java.lang.Object)(recoveredValue72) instanceof com.spire.presentation.packages.sprsyfa);
            if ((recoveredValue73 ? 1 : 0) != 0) {
               int recoveredValue74 = recoveredValue68 + (1);
               com.spire.presentation.packages.spryaga recoveredValue76 = new com.spire.presentation.packages.spryaga();
               boolean recoveredValue77 = ((java.util.ArrayList)(recoveredValue8)).add((java.lang.Object)(recoveredValue76));
               switch (arg3) {
                  case 81: {
                  com.spire.presentation.packages.sprjxfa recoveredValue79 = new com.spire.presentation.packages.sprjxfa((com.spire.presentation.packages.sproxfa)(arg0), (java.awt.Rectangle)(arg1), (java.awt.Rectangle)(arg2));
                  com.spire.presentation.packages.sprjxfa recoveredValue80 = recoveredValue79;
                  boolean recoveredValue81 = ((java.util.ArrayList)(recoveredValue8)).add((java.lang.Object)(recoveredValue80));
                  int recoveredValue82 = (int)(recoveredValue74);
                  int recoveredValue83 = (int)(recoveredValue74);
                  looprecoveredValue84: while (true) {
                     com.spire.presentation.packages.spridga[] recoveredValue85 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
                     int recoveredValue86 = recoveredValue85.length;
                     if (recoveredValue83 >= recoveredValue86) {
                        int recoveredValue87 = ((java.util.ArrayList)(recoveredValue8)).size();
                        com.spire.presentation.packages.spridga[] recoveredValue88 = new com.spire.presentation.packages.spridga[recoveredValue87];
                        java.lang.Object[] recoveredValue89 = ((java.util.ArrayList)(recoveredValue8)).toArray((java.lang.Object[])(recoveredValue88));
                        com.spire.presentation.packages.spridga[] recoveredValue90 = (com.spire.presentation.packages.spridga[])((java.lang.Object)(recoveredValue89));
                        com.spire.presentation.packages.spridga[] recoveredValue91 = (com.spire.presentation.packages.spridga[])((java.lang.Object)(recoveredValue90));
                        ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_ = recoveredValue91;
                        return (com.spire.presentation.packages.spriega)(recoveredValue5);
                     } else {
                        com.spire.presentation.packages.spridga[] recoveredValue92 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
                        com.spire.presentation.packages.spridga recoveredValue93 = recoveredValue92[recoveredValue82];
                        boolean recoveredValue94 = ((java.lang.Object)(recoveredValue93) instanceof com.spire.presentation.packages.sprsdga);
                        if ((recoveredValue94 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spridga[] recoveredValue95 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
                           com.spire.presentation.packages.spridga recoveredValue96 = recoveredValue95[recoveredValue82];
                           boolean recoveredValue97 = ((java.lang.Object)(recoveredValue96) instanceof com.spire.presentation.packages.sprncga);
                           if ((recoveredValue97 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.spridga[] recoveredValue98 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
                              com.spire.presentation.packages.spridga recoveredValue99 = recoveredValue98[recoveredValue82];
                              boolean recoveredValue100 = ((java.util.ArrayList)(recoveredValue8)).add((java.lang.Object)(recoveredValue99));
                              int recoveredValue101 = recoveredValue82 + (1);
                              int recoveredValue102 = (int)(recoveredValue101);
                              int recoveredValue103 = (int)(recoveredValue101);
                              recoveredValue82 = recoveredValue102;
                              recoveredValue83 = recoveredValue103;
                              continue looprecoveredValue84;
                           } else {
                              com.spire.presentation.packages.spridga[] recoveredValue104 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
                              com.spire.presentation.packages.spridga recoveredValue105 = recoveredValue104[recoveredValue82];
                              com.spire.presentation.packages.sprncga recoveredValue106 = (com.spire.presentation.packages.sprncga)((java.lang.Object)(recoveredValue105));
                              java.awt.Dimension recoveredValue112 = new java.awt.Dimension((int)((((java.awt.image.BufferedImage)((((com.spire.presentation.packages.sproxfa)(arg0)).spr_u2021_))).getWidth())), (int)((((java.awt.image.BufferedImage)((((com.spire.presentation.packages.sproxfa)(arg0)).spr_u2021_))).getHeight())));
                              ((com.spire.presentation.packages.sprrzfa)(recoveredValue106)).spr_u2031_ = recoveredValue112;
                              com.spire.presentation.packages.spridga[] recoveredValue113 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
                              com.spire.presentation.packages.spridga recoveredValue114 = recoveredValue113[recoveredValue82];
                              boolean recoveredValue115 = ((java.util.ArrayList)(recoveredValue8)).add((java.lang.Object)(recoveredValue114));
                              int recoveredValue116 = recoveredValue82 + (1);
                              int recoveredValue117 = (int)(recoveredValue116);
                              int recoveredValue118 = (int)(recoveredValue116);
                              recoveredValue82 = recoveredValue117;
                              recoveredValue83 = recoveredValue118;
                              continue looprecoveredValue84;
                           }
                        } else {
                           com.spire.presentation.packages.spridga[] recoveredValue119 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
                           com.spire.presentation.packages.spridga recoveredValue120 = recoveredValue119[recoveredValue82];
                           com.spire.presentation.packages.sprsdga recoveredValue121 = (com.spire.presentation.packages.sprsdga)((java.lang.Object)(recoveredValue120));
                           java.awt.Point recoveredValue123 = new java.awt.Point((int)(0), (int)(0));
                           ((com.spire.presentation.packages.sprzzfa)(recoveredValue121)).spr_u2031_ = recoveredValue123;
                           com.spire.presentation.packages.spridga[] recoveredValue124 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
                           com.spire.presentation.packages.spridga recoveredValue125 = recoveredValue124[recoveredValue82];
                           boolean recoveredValue126 = ((java.util.ArrayList)(recoveredValue8)).add((java.lang.Object)(recoveredValue125));
                           int recoveredValue127 = recoveredValue82 + (1);
                           int recoveredValue128 = (int)(recoveredValue127);
                           int recoveredValue129 = (int)(recoveredValue127);
                           recoveredValue82 = recoveredValue128;
                           recoveredValue83 = recoveredValue129;
                           continue looprecoveredValue84;
                        }
                     }
                  }
                  }
                  case 114: {
                  com.spire.presentation.packages.sprdxfa recoveredValue131 = new com.spire.presentation.packages.sprdxfa((com.spire.presentation.packages.sproxfa)(arg0), (java.awt.Rectangle)(arg1), (java.awt.Rectangle)(arg2), (byte)((byte)(-1)));
                  com.spire.presentation.packages.sprdxfa recoveredValue132 = recoveredValue131;
                  boolean recoveredValue133 = ((java.util.ArrayList)(recoveredValue8)).add((java.lang.Object)(recoveredValue132));
                  int recoveredValue134 = (int)(recoveredValue74);
                  int recoveredValue135 = (int)(recoveredValue74);
                  looprecoveredValue136: while (true) {
                     com.spire.presentation.packages.spridga[] recoveredValue137 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
                     int recoveredValue138 = recoveredValue137.length;
                     if (recoveredValue135 >= recoveredValue138) {
                        int recoveredValue139 = ((java.util.ArrayList)(recoveredValue8)).size();
                        com.spire.presentation.packages.spridga[] recoveredValue140 = new com.spire.presentation.packages.spridga[recoveredValue139];
                        java.lang.Object[] recoveredValue141 = ((java.util.ArrayList)(recoveredValue8)).toArray((java.lang.Object[])(recoveredValue140));
                        com.spire.presentation.packages.spridga[] recoveredValue142 = (com.spire.presentation.packages.spridga[])((java.lang.Object)(recoveredValue141));
                        com.spire.presentation.packages.spridga[] recoveredValue143 = (com.spire.presentation.packages.spridga[])((java.lang.Object)(recoveredValue142));
                        ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_ = recoveredValue143;
                        return (com.spire.presentation.packages.spriega)(recoveredValue5);
                     } else {
                        com.spire.presentation.packages.spridga[] recoveredValue144 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
                        com.spire.presentation.packages.spridga recoveredValue145 = recoveredValue144[recoveredValue134];
                        boolean recoveredValue146 = ((java.lang.Object)(recoveredValue145) instanceof com.spire.presentation.packages.sprsdga);
                        if ((recoveredValue146 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spridga[] recoveredValue147 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
                           com.spire.presentation.packages.spridga recoveredValue148 = recoveredValue147[recoveredValue134];
                           boolean recoveredValue149 = ((java.lang.Object)(recoveredValue148) instanceof com.spire.presentation.packages.sprncga);
                           if ((recoveredValue149 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.spridga[] recoveredValue150 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
                              com.spire.presentation.packages.spridga recoveredValue151 = recoveredValue150[recoveredValue134];
                              boolean recoveredValue152 = ((java.util.ArrayList)(recoveredValue8)).add((java.lang.Object)(recoveredValue151));
                              int recoveredValue153 = recoveredValue134 + (1);
                              int recoveredValue154 = (int)(recoveredValue153);
                              int recoveredValue155 = (int)(recoveredValue153);
                              recoveredValue134 = recoveredValue154;
                              recoveredValue135 = recoveredValue155;
                              continue looprecoveredValue136;
                           } else {
                              com.spire.presentation.packages.spridga[] recoveredValue156 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
                              com.spire.presentation.packages.spridga recoveredValue157 = recoveredValue156[recoveredValue134];
                              com.spire.presentation.packages.sprncga recoveredValue158 = (com.spire.presentation.packages.sprncga)((java.lang.Object)(recoveredValue157));
                              java.awt.Dimension recoveredValue164 = new java.awt.Dimension((int)((((java.awt.image.BufferedImage)((((com.spire.presentation.packages.sproxfa)(arg0)).spr_u2021_))).getWidth())), (int)((((java.awt.image.BufferedImage)((((com.spire.presentation.packages.sproxfa)(arg0)).spr_u2021_))).getHeight())));
                              ((com.spire.presentation.packages.sprrzfa)(recoveredValue158)).spr_u2031_ = recoveredValue164;
                              com.spire.presentation.packages.spridga[] recoveredValue165 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
                              com.spire.presentation.packages.spridga recoveredValue166 = recoveredValue165[recoveredValue134];
                              boolean recoveredValue167 = ((java.util.ArrayList)(recoveredValue8)).add((java.lang.Object)(recoveredValue166));
                              int recoveredValue168 = recoveredValue134 + (1);
                              int recoveredValue169 = (int)(recoveredValue168);
                              int recoveredValue170 = (int)(recoveredValue168);
                              recoveredValue134 = recoveredValue169;
                              recoveredValue135 = recoveredValue170;
                              continue looprecoveredValue136;
                           }
                        } else {
                           com.spire.presentation.packages.spridga[] recoveredValue171 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
                           com.spire.presentation.packages.spridga recoveredValue172 = recoveredValue171[recoveredValue134];
                           com.spire.presentation.packages.sprsdga recoveredValue173 = (com.spire.presentation.packages.sprsdga)((java.lang.Object)(recoveredValue172));
                           java.awt.Point recoveredValue175 = new java.awt.Point((int)(0), (int)(0));
                           ((com.spire.presentation.packages.sprzzfa)(recoveredValue173)).spr_u2031_ = recoveredValue175;
                           com.spire.presentation.packages.spridga[] recoveredValue176 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
                           com.spire.presentation.packages.spridga recoveredValue177 = recoveredValue176[recoveredValue134];
                           boolean recoveredValue178 = ((java.util.ArrayList)(recoveredValue8)).add((java.lang.Object)(recoveredValue177));
                           int recoveredValue179 = recoveredValue134 + (1);
                           int recoveredValue180 = (int)(recoveredValue179);
                           int recoveredValue181 = (int)(recoveredValue179);
                           recoveredValue134 = recoveredValue180;
                           recoveredValue135 = recoveredValue181;
                           continue looprecoveredValue136;
                        }
                     }
                  }
                  }
                  default: {
                  java.lang.AssertionError recoveredValue185 = new java.lang.AssertionError((java.lang.Object)((com.spire.presentation.packages.sprsky.spr_u2156__u201C_((java.lang.String)(("b\u0003lBr\u001ch\u001edBl\tu\rg\u0005m\trLh\u0002u\ts\u0002`\u0000!\ts\u001en\u001e/"))))));
                  throw recoveredValue185;
                  }
               }
            } else {
               com.spire.presentation.packages.spridga[] recoveredValue186 = ((com.spire.presentation.packages.spriega)(recoveredValue5)).spr_u203C_;
               com.spire.presentation.packages.spridga recoveredValue187 = recoveredValue186[recoveredValue68];
               boolean recoveredValue188 = ((java.util.ArrayList)(recoveredValue8)).add((java.lang.Object)(recoveredValue187));
               int recoveredValue189 = recoveredValue68 + (1);
               int recoveredValue190 = (int)(recoveredValue189);
               com.spire.presentation.packages.spriega recoveredValue191 = (com.spire.presentation.packages.spriega)(recoveredValue5);
               recoveredValue68 = recoveredValue190;
               recoveredValue69 = recoveredValue191;
               continue looprecoveredValue70;
            }
         }
      } catch (com.spire.presentation.packages.sprrofa recoveredValue192) {
         java.lang.AssertionError recoveredValue196 = new java.lang.AssertionError((java.lang.Object)((com.spire.presentation.packages.sprxbc.spr_u2156__u201C_((java.lang.String)(("(<\u001f!\u001fn\u001f+\f*\u0004 \nn\u0019+\u0000>\u0001/\u0019+M\u000b \b"))))));
         throw recoveredValue196;
      }
   }

   private void spr_u232D__u322D__u20DF_() {
      return;
   }

   private static byte[] spr_u2590__u2021__uFEFF__u2014_() {
      byte[] recoveredValue0 = com.spire.presentation.packages.spriega.spr_u2026_;
      if (recoveredValue0 != null) {
         byte[] recoveredValue1 = com.spire.presentation.packages.spriega.spr_u2026_;
         return (byte[])(recoveredValue1);
      } else {
         java.io.InputStream recoveredValue23;
         java.io.ByteArrayOutputStream recoveredValue24;
         byte[] recoveredValue25;
         int recoveredValue26;
         tryExitrecoveredValue2: {
   try {
            java.lang.Class recoveredValue3 = com.spire.presentation.packages.spriega.class;
            java.lang.String recoveredValue4 = "-\u0002#B=\u001d'\u001f+B'\u0000/\n'\u0003)B'\u0003:\b<\u0003/\u0001a\u0019+\u0000>\u0001/\u0019+C+\u0000(";
            java.lang.String recoveredValue5 = com.spire.presentation.packages.sprxbc.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
            java.io.InputStream recoveredValue6 = ((java.lang.Class)(recoveredValue3)).getResourceAsStream((java.lang.String)(recoveredValue5));
            java.io.InputStream recoveredValue7 = recoveredValue6;
            java.io.ByteArrayOutputStream recoveredValue9 = new java.io.ByteArrayOutputStream();
            java.io.ByteArrayOutputStream recoveredValue10 = recoveredValue9;
            byte[] recoveredValue11 = new byte[4096];
            byte[] recoveredValue12 = recoveredValue11;
            java.io.InputStream recoveredValue13 = (java.io.InputStream)(recoveredValue7);
            looprecoveredValue14: while (true) {
               int recoveredValue15 = recoveredValue12.length;
               int recoveredValue16 = ((java.io.InputStream)(recoveredValue13)).read((byte[])(recoveredValue12), (int)(0), (int)(recoveredValue15));
               int recoveredValue17 = recoveredValue16;
               if (recoveredValue16 < 0) {
                  byte[] recoveredValue18 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
                  com.spire.presentation.packages.spriega.spr_u2026_ = recoveredValue18;
                  ((java.io.ByteArrayOutputStream)(recoveredValue10)).close();
                  ((java.io.InputStream)(recoveredValue7)).close();
                  recoveredValue23 = (java.io.InputStream)(recoveredValue7);
   recoveredValue24 = (java.io.ByteArrayOutputStream)(recoveredValue10);
   recoveredValue25 = (byte[])(recoveredValue12);
   recoveredValue26 = (int)(recoveredValue17);
                  break tryExitrecoveredValue2;
               } else {
                  ((java.io.ByteArrayOutputStream)(recoveredValue10)).write((byte[])(recoveredValue12), (int)(0), (int)(recoveredValue17));
                  java.io.InputStream recoveredValue20 = (java.io.InputStream)(recoveredValue7);
                  recoveredValue13 = recoveredValue20;
                  continue looprecoveredValue14;
               }
            }
         } catch (java.io.IOException recoveredValue21) {
            byte[] recoveredValue22 = com.spire.presentation.packages.spriega.spr_u2026_;
            return (byte[])(recoveredValue22);
         }
         }
         byte[] recoveredValue27 = com.spire.presentation.packages.spriega.spr_u2026_;
         return (byte[])(recoveredValue27);
      }
   }


   

   

   

   


   public spriega(java.io.InputStream arg0) throws com.spire.presentation.packages.sprrofa {
      this();
      this.spr_u233E__u2021__uFEFF__u2014_((java.io.InputStream)(arg0));
      return;
   }

   private spriega() {
      super();
      this.spr_u203C_ = null;
      return;
   }

   public spriega(java.lang.String arg0) throws com.spire.presentation.packages.sprrofa, java.io.FileNotFoundException {
      java.io.FileInputStream recoveredValue1 = new java.io.FileInputStream((java.lang.String)(arg0));
      this((java.io.InputStream)(recoveredValue1));
      return;
   }

   public spriega(com.spire.presentation.packages.spridga[] arg0) {
      super();
      com.spire.presentation.packages.spridga recoveredValue0 = arg0[0];
      com.spire.presentation.packages.sprrcga recoveredValue1 = (com.spire.presentation.packages.sprrcga)((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      this.spr_u203C_ = arg0;
      com.spire.presentation.packages.sprrcga recoveredValue2 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
      java.awt.Dimension recoveredValue3 = ((com.spire.presentation.packages.sprrcga)(recoveredValue2)).spr_u2544__uFEFF__u2014_;
      double recoveredValue4 = ((java.awt.Dimension)(recoveredValue3)).getWidth();
      com.spire.presentation.packages.sprrcga recoveredValue5 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
      java.awt.Dimension recoveredValue6 = ((com.spire.presentation.packages.sprrcga)(recoveredValue5)).spr_u2584_;
      double recoveredValue7 = ((java.awt.Dimension)(recoveredValue6)).getWidth();
      double recoveredValue8 = (recoveredValue4 / recoveredValue7);
      double recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprrcga recoveredValue10 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
      java.awt.Dimension recoveredValue11 = ((com.spire.presentation.packages.sprrcga)(recoveredValue10)).spr_u2544__uFEFF__u2014_;
      double recoveredValue12 = ((java.awt.Dimension)(recoveredValue11)).getHeight();
      com.spire.presentation.packages.sprrcga recoveredValue13 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
      java.awt.Dimension recoveredValue14 = ((com.spire.presentation.packages.sprrcga)(recoveredValue13)).spr_u2584_;
      double recoveredValue15 = ((java.awt.Dimension)(recoveredValue14)).getHeight();
      double recoveredValue16 = (recoveredValue12 / recoveredValue15);
      double recoveredValue17 = recoveredValue16;
      java.awt.geom.Rectangle2D.Float recoveredValue43 = new java.awt.geom.Rectangle2D.Float((float)(((float)((((((((java.awt.Rectangle)((((com.spire.presentation.packages.sprrcga)((((com.spire.presentation.packages.spriega)(this)).spr_u2031_))).spr_u2031_))).getX()) / 100.0D)) * recoveredValue9))))), (float)(((float)((((((((java.awt.Rectangle)((((com.spire.presentation.packages.sprrcga)((((com.spire.presentation.packages.spriega)(this)).spr_u2031_))).spr_u2031_))).getY()) / 100.0D)) * recoveredValue17))))), (float)(((float)((((((((java.awt.Rectangle)((((com.spire.presentation.packages.sprrcga)((((com.spire.presentation.packages.spriega)(this)).spr_u2031_))).spr_u2031_))).getWidth()) / 100.0D)) * recoveredValue9))))), (float)(((float)((((((((java.awt.Rectangle)((((com.spire.presentation.packages.sprrcga)((((com.spire.presentation.packages.spriega)(this)).spr_u2031_))).spr_u2031_))).getHeight()) / 100.0D)) * recoveredValue17))))));
      ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_ = recoveredValue43;
      com.spire.presentation.packages.spryqfa recoveredValue45 = new com.spire.presentation.packages.spryqfa();
      com.spire.presentation.packages.spryqfa recoveredValue46 = recoveredValue45;
      tryExitrecoveredValue47: {
try {
         ((com.spire.presentation.packages.spriega)(this)).spr_u251B__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue46));
         
         break tryExitrecoveredValue47;
      } catch (com.spire.presentation.packages.sprrofa recoveredValue49) {
         java.awt.geom.Rectangle2D recoveredValue50 = ((com.spire.presentation.packages.spryqfa)(recoveredValue46)).spr_u2122__u2013_();
         java.awt.geom.Rectangle2D recoveredValue51 = recoveredValue50;
         if (recoveredValue50 != null) {
            double recoveredValue52 = ((java.awt.geom.Rectangle2D)(recoveredValue51)).getX();
            double recoveredValue53 = java.lang.Math.floor((double)(recoveredValue52));
            int recoveredValue54 = (int)(recoveredValue53);
            int recoveredValue55 = recoveredValue54;
            double recoveredValue56 = ((java.awt.geom.Rectangle2D)(recoveredValue51)).getY();
            double recoveredValue57 = java.lang.Math.floor((double)(recoveredValue56));
            int recoveredValue58 = (int)(recoveredValue57);
            int recoveredValue59 = recoveredValue58;
            double recoveredValue60 = ((java.awt.geom.Rectangle2D)(recoveredValue51)).getX();
            double recoveredValue61 = ((java.awt.geom.Rectangle2D)(recoveredValue51)).getWidth();
            double recoveredValue62 = (recoveredValue60 + recoveredValue61);
            double recoveredValue63 = java.lang.Math.ceil((double)(recoveredValue62));
            int recoveredValue64 = (int)(recoveredValue63);
            int recoveredValue65 = recoveredValue64;
            double recoveredValue66 = ((java.awt.geom.Rectangle2D)(recoveredValue51)).getY();
            double recoveredValue67 = ((java.awt.geom.Rectangle2D)(recoveredValue51)).getHeight();
            double recoveredValue68 = (recoveredValue66 + recoveredValue67);
            double recoveredValue69 = java.lang.Math.ceil((double)(recoveredValue68));
            int recoveredValue70 = (int)(recoveredValue69);
            int recoveredValue71 = recoveredValue70;
            com.spire.presentation.packages.sprrcga recoveredValue72 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Rectangle recoveredValue76 = new java.awt.Rectangle((int)(recoveredValue55), (int)(recoveredValue59), (int)(((recoveredValue65 - recoveredValue55))), (int)(((recoveredValue71 - recoveredValue59))));
            ((com.spire.presentation.packages.sprrcga)(recoveredValue72)).spr_u201D_ = recoveredValue76;
            this.spr_u232D__u322D__u20DF_();
            return;
         } else {
            java.awt.geom.Rectangle2D.Float recoveredValue86 = new java.awt.geom.Rectangle2D.Float((float)(((float)((((java.awt.Rectangle)((((com.spire.presentation.packages.sprrcga)((((com.spire.presentation.packages.spriega)(this)).spr_u2031_))).spr_u2031_))).x)))), (float)(((float)((((java.awt.Rectangle)((((com.spire.presentation.packages.sprrcga)((((com.spire.presentation.packages.spriega)(this)).spr_u2031_))).spr_u2031_))).y)))), (float)(0.0F), (float)(0.0F));
            java.awt.geom.Rectangle2D.Float recoveredValue87 = recoveredValue86;
            double recoveredValue88 = ((java.awt.geom.Rectangle2D)(recoveredValue87)).getX();
            double recoveredValue89 = java.lang.Math.floor((double)(recoveredValue88));
            int recoveredValue90 = (int)(recoveredValue89);
            int recoveredValue91 = recoveredValue90;
            double recoveredValue92 = ((java.awt.geom.Rectangle2D)(recoveredValue87)).getY();
            double recoveredValue93 = java.lang.Math.floor((double)(recoveredValue92));
            int recoveredValue94 = (int)(recoveredValue93);
            int recoveredValue95 = recoveredValue94;
            double recoveredValue96 = ((java.awt.geom.Rectangle2D)(recoveredValue87)).getX();
            double recoveredValue97 = ((java.awt.geom.Rectangle2D)(recoveredValue87)).getWidth();
            double recoveredValue98 = (recoveredValue96 + recoveredValue97);
            double recoveredValue99 = java.lang.Math.ceil((double)(recoveredValue98));
            int recoveredValue100 = (int)(recoveredValue99);
            int recoveredValue101 = recoveredValue100;
            double recoveredValue102 = ((java.awt.geom.Rectangle2D)(recoveredValue87)).getY();
            double recoveredValue103 = ((java.awt.geom.Rectangle2D)(recoveredValue87)).getHeight();
            double recoveredValue104 = (recoveredValue102 + recoveredValue103);
            double recoveredValue105 = java.lang.Math.ceil((double)(recoveredValue104));
            int recoveredValue106 = (int)(recoveredValue105);
            int recoveredValue107 = recoveredValue106;
            com.spire.presentation.packages.sprrcga recoveredValue108 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Rectangle recoveredValue112 = new java.awt.Rectangle((int)(recoveredValue91), (int)(recoveredValue95), (int)(((recoveredValue101 - recoveredValue91))), (int)(((recoveredValue107 - recoveredValue95))));
            ((com.spire.presentation.packages.sprrcga)(recoveredValue108)).spr_u201D_ = recoveredValue112;
            this.spr_u232D__u322D__u20DF_();
            return;
         }
      }
      }
      java.awt.geom.Rectangle2D recoveredValue113 = ((com.spire.presentation.packages.spryqfa)(recoveredValue46)).spr_u2122__u2013_();
      java.awt.geom.Rectangle2D recoveredValue114 = recoveredValue113;
      if (recoveredValue113 != null) {
         double recoveredValue115 = ((java.awt.geom.Rectangle2D)(recoveredValue114)).getX();
         double recoveredValue116 = java.lang.Math.floor((double)(recoveredValue115));
         int recoveredValue117 = (int)(recoveredValue116);
         int recoveredValue118 = recoveredValue117;
         double recoveredValue119 = ((java.awt.geom.Rectangle2D)(recoveredValue114)).getY();
         double recoveredValue120 = java.lang.Math.floor((double)(recoveredValue119));
         int recoveredValue121 = (int)(recoveredValue120);
         int recoveredValue122 = recoveredValue121;
         double recoveredValue123 = ((java.awt.geom.Rectangle2D)(recoveredValue114)).getX();
         double recoveredValue124 = ((java.awt.geom.Rectangle2D)(recoveredValue114)).getWidth();
         double recoveredValue125 = (recoveredValue123 + recoveredValue124);
         double recoveredValue126 = java.lang.Math.ceil((double)(recoveredValue125));
         int recoveredValue127 = (int)(recoveredValue126);
         int recoveredValue128 = recoveredValue127;
         double recoveredValue129 = ((java.awt.geom.Rectangle2D)(recoveredValue114)).getY();
         double recoveredValue130 = ((java.awt.geom.Rectangle2D)(recoveredValue114)).getHeight();
         double recoveredValue131 = (recoveredValue129 + recoveredValue130);
         double recoveredValue132 = java.lang.Math.ceil((double)(recoveredValue131));
         int recoveredValue133 = (int)(recoveredValue132);
         int recoveredValue134 = recoveredValue133;
         com.spire.presentation.packages.sprrcga recoveredValue135 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
         java.awt.Rectangle recoveredValue139 = new java.awt.Rectangle((int)(recoveredValue118), (int)(recoveredValue122), (int)(((recoveredValue128 - recoveredValue118))), (int)(((recoveredValue134 - recoveredValue122))));
         ((com.spire.presentation.packages.sprrcga)(recoveredValue135)).spr_u201D_ = recoveredValue139;
         this.spr_u232D__u322D__u20DF_();
         return;
      } else {
         java.awt.geom.Rectangle2D.Float recoveredValue149 = new java.awt.geom.Rectangle2D.Float((float)(((float)((((java.awt.Rectangle)((((com.spire.presentation.packages.sprrcga)((((com.spire.presentation.packages.spriega)(this)).spr_u2031_))).spr_u2031_))).x)))), (float)(((float)((((java.awt.Rectangle)((((com.spire.presentation.packages.sprrcga)((((com.spire.presentation.packages.spriega)(this)).spr_u2031_))).spr_u2031_))).y)))), (float)(0.0F), (float)(0.0F));
         java.awt.geom.Rectangle2D.Float recoveredValue150 = recoveredValue149;
         double recoveredValue151 = ((java.awt.geom.Rectangle2D)(recoveredValue150)).getX();
         double recoveredValue152 = java.lang.Math.floor((double)(recoveredValue151));
         int recoveredValue153 = (int)(recoveredValue152);
         int recoveredValue154 = recoveredValue153;
         double recoveredValue155 = ((java.awt.geom.Rectangle2D)(recoveredValue150)).getY();
         double recoveredValue156 = java.lang.Math.floor((double)(recoveredValue155));
         int recoveredValue157 = (int)(recoveredValue156);
         int recoveredValue158 = recoveredValue157;
         double recoveredValue159 = ((java.awt.geom.Rectangle2D)(recoveredValue150)).getX();
         double recoveredValue160 = ((java.awt.geom.Rectangle2D)(recoveredValue150)).getWidth();
         double recoveredValue161 = (recoveredValue159 + recoveredValue160);
         double recoveredValue162 = java.lang.Math.ceil((double)(recoveredValue161));
         int recoveredValue163 = (int)(recoveredValue162);
         int recoveredValue164 = recoveredValue163;
         double recoveredValue165 = ((java.awt.geom.Rectangle2D)(recoveredValue150)).getY();
         double recoveredValue166 = ((java.awt.geom.Rectangle2D)(recoveredValue150)).getHeight();
         double recoveredValue167 = (recoveredValue165 + recoveredValue166);
         double recoveredValue168 = java.lang.Math.ceil((double)(recoveredValue167));
         int recoveredValue169 = (int)(recoveredValue168);
         int recoveredValue170 = recoveredValue169;
         com.spire.presentation.packages.sprrcga recoveredValue171 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
         java.awt.Rectangle recoveredValue175 = new java.awt.Rectangle((int)(recoveredValue154), (int)(recoveredValue158), (int)(((recoveredValue164 - recoveredValue154))), (int)(((recoveredValue170 - recoveredValue158))));
         ((com.spire.presentation.packages.sprrcga)(recoveredValue171)).spr_u201D_ = recoveredValue175;
         this.spr_u232D__u322D__u20DF_();
         return;
      }
   }

   private void spr_u233E__u2021__uFEFF__u2014_(java.io.InputStream arg0) throws com.spire.presentation.packages.sprrofa {
      com.spire.presentation.packages.sprhgga recoveredValue1 = new com.spire.presentation.packages.sprhgga();
      com.spire.presentation.packages.sprhgga recoveredValue2 = recoveredValue1;
      ((com.spire.presentation.packages.sprhgga)(recoveredValue1)).spr_u2535__u2021__uFEFF__u2014_((java.io.InputStream)(arg0));
      tryExitrecoveredValue3: {
tryExitrecoveredValue4: {
try {
         com.spire.presentation.packages.spridga recoveredValue5 = ((com.spire.presentation.packages.sprhgga)(recoveredValue2)).spr_u233B__u2021__uFEFF__u2014_();
         com.spire.presentation.packages.sprrcga recoveredValue6 = (com.spire.presentation.packages.sprrcga)((java.lang.Object)(recoveredValue5));
         ((com.spire.presentation.packages.spriega)(this)).spr_u2031_ = recoveredValue6;
         com.spire.presentation.packages.sprrcga recoveredValue7 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
         int recoveredValue8 = ((com.spire.presentation.packages.sprrcga)(recoveredValue7)).spr_u2538_;
         if (recoveredValue8 <= 0) {
            ((com.spire.presentation.packages.sprhgga)(recoveredValue2)).spr_u201D_ = 16777216;
            
            break tryExitrecoveredValue3;
         } else {
            com.spire.presentation.packages.sprrcga recoveredValue10 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            int recoveredValue11 = ((com.spire.presentation.packages.sprrcga)(recoveredValue10)).spr_u2538_;
            ((com.spire.presentation.packages.sprhgga)(recoveredValue2)).spr_u201D_ = recoveredValue11;
            
            break tryExitrecoveredValue4;
         }
      } catch (java.lang.Exception recoveredValue13) {
         com.spire.presentation.packages.sprrofa recoveredValue17 = new com.spire.presentation.packages.sprrofa((java.lang.String)((com.spire.presentation.packages.sprxbc.spr_u2156__u201C_((java.lang.String)(("\u000b \bM&\b/\t+\u001fn\u0003!\u0019n\u000b!\u0018 \t`"))))));
         throw recoveredValue17;
      }
      }
      java.util.ArrayList recoveredValue21 = new java.util.ArrayList((int)((((com.spire.presentation.packages.sprrcga)((((com.spire.presentation.packages.spriega)(this)).spr_u2031_))).spr_u252E__uFEFF__u2014_)));
      java.util.ArrayList recoveredValue22 = recoveredValue21;
      com.spire.presentation.packages.sprrcga recoveredValue23 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
      boolean recoveredValue24 = ((java.util.ArrayList)(recoveredValue21)).add((java.lang.Object)(recoveredValue23));
      looprecoveredValue25: while (true) {
         com.spire.presentation.packages.spridga recoveredValue26 = ((com.spire.presentation.packages.sprhgga)(recoveredValue2)).spr_u233B__u2021__uFEFF__u2014_();
         com.spire.presentation.packages.spridga recoveredValue27 = recoveredValue26;
         if (recoveredValue26 == null) {
            int recoveredValue28 = ((java.util.ArrayList)(recoveredValue22)).size();
            com.spire.presentation.packages.spridga[] recoveredValue29 = new com.spire.presentation.packages.spridga[recoveredValue28];
            ((com.spire.presentation.packages.spriega)(this)).spr_u203C_ = recoveredValue29;
            com.spire.presentation.packages.spridga[] recoveredValue30 = ((com.spire.presentation.packages.spriega)(this)).spr_u203C_;
            java.lang.Object[] recoveredValue31 = ((java.util.ArrayList)(recoveredValue22)).toArray((java.lang.Object[])(recoveredValue30));
            com.spire.presentation.packages.spridga[] recoveredValue32 = (com.spire.presentation.packages.spridga[])((java.lang.Object)(recoveredValue31));
            com.spire.presentation.packages.spridga[] recoveredValue33 = (com.spire.presentation.packages.spridga[])((java.lang.Object)(recoveredValue32));
            ((com.spire.presentation.packages.spriega)(this)).spr_u203C_ = recoveredValue33;
            com.spire.presentation.packages.sprrcga recoveredValue34 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Dimension recoveredValue35 = ((com.spire.presentation.packages.sprrcga)(recoveredValue34)).spr_u2544__uFEFF__u2014_;
            double recoveredValue36 = ((java.awt.Dimension)(recoveredValue35)).getWidth();
            com.spire.presentation.packages.sprrcga recoveredValue37 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Dimension recoveredValue38 = ((com.spire.presentation.packages.sprrcga)(recoveredValue37)).spr_u2584_;
            double recoveredValue39 = ((java.awt.Dimension)(recoveredValue38)).getWidth();
            double recoveredValue40 = (recoveredValue36 / recoveredValue39);
            double recoveredValue41 = recoveredValue40;
            com.spire.presentation.packages.sprrcga recoveredValue42 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Dimension recoveredValue43 = ((com.spire.presentation.packages.sprrcga)(recoveredValue42)).spr_u2544__uFEFF__u2014_;
            double recoveredValue44 = ((java.awt.Dimension)(recoveredValue43)).getHeight();
            com.spire.presentation.packages.sprrcga recoveredValue45 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Dimension recoveredValue46 = ((com.spire.presentation.packages.sprrcga)(recoveredValue45)).spr_u2584_;
            double recoveredValue47 = ((java.awt.Dimension)(recoveredValue46)).getHeight();
            double recoveredValue48 = (recoveredValue44 / recoveredValue47);
            double recoveredValue49 = recoveredValue48;
            com.spire.presentation.packages.sprrcga recoveredValue50 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Rectangle recoveredValue51 = ((com.spire.presentation.packages.sprrcga)(recoveredValue50)).spr_u2031_;
            double recoveredValue52 = ((java.awt.Rectangle)(recoveredValue51)).getX();
            double recoveredValue53 = (recoveredValue52 / 100.0D);
            double recoveredValue54 = (recoveredValue53 * recoveredValue41);
            float recoveredValue55 = (float)(recoveredValue54);
            float recoveredValue56 = recoveredValue55;
            com.spire.presentation.packages.sprrcga recoveredValue57 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Rectangle recoveredValue58 = ((com.spire.presentation.packages.sprrcga)(recoveredValue57)).spr_u2031_;
            double recoveredValue59 = ((java.awt.Rectangle)(recoveredValue58)).getY();
            double recoveredValue60 = (recoveredValue59 / 100.0D);
            double recoveredValue61 = (recoveredValue60 * recoveredValue49);
            float recoveredValue62 = (float)(recoveredValue61);
            float recoveredValue63 = recoveredValue62;
            com.spire.presentation.packages.sprrcga recoveredValue64 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Rectangle recoveredValue65 = ((com.spire.presentation.packages.sprrcga)(recoveredValue64)).spr_u2031_;
            double recoveredValue66 = ((java.awt.Rectangle)(recoveredValue65)).getWidth();
            double recoveredValue67 = (recoveredValue66 / 100.0D);
            double recoveredValue68 = (recoveredValue67 * recoveredValue41);
            float recoveredValue69 = (float)(recoveredValue68);
            float recoveredValue70 = recoveredValue69;
            com.spire.presentation.packages.sprrcga recoveredValue71 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Rectangle recoveredValue72 = ((com.spire.presentation.packages.sprrcga)(recoveredValue71)).spr_u2031_;
            double recoveredValue73 = ((java.awt.Rectangle)(recoveredValue72)).getHeight();
            double recoveredValue74 = (recoveredValue73 / 100.0D);
            double recoveredValue75 = (recoveredValue74 * recoveredValue49);
            float recoveredValue76 = (float)(recoveredValue75);
            float recoveredValue77 = recoveredValue76;
            int recoveredValue78 = (recoveredValue70 < 0.0F ? -1 : recoveredValue70 == 0.0F ? 0 : 1);
            float recoveredValue86;
            float recoveredValue87;
            joinrecoveredValue79: {
      if (recoveredValue78 >= 0) {
               recoveredValue86 = (float)(recoveredValue56);
      recoveredValue87 = (float)(recoveredValue70);
               break joinrecoveredValue79;
            } else {
               float recoveredValue81 = (recoveredValue56 + recoveredValue70);
               float recoveredValue82 = recoveredValue81;
               float recoveredValue83 = -(recoveredValue70);
               float recoveredValue84 = recoveredValue83;
               recoveredValue86 = (float)(recoveredValue82);
      recoveredValue87 = (float)(recoveredValue84);
               break joinrecoveredValue79;
            }
            }
            int recoveredValue88 = (recoveredValue77 < 0.0F ? -1 : recoveredValue77 == 0.0F ? 0 : 1);
            float recoveredValue96;
            float recoveredValue97;
            joinrecoveredValue89: {
      if (recoveredValue88 >= 0) {
               recoveredValue96 = (float)(recoveredValue63);
      recoveredValue97 = (float)(recoveredValue77);
               break joinrecoveredValue89;
            } else {
               float recoveredValue91 = (recoveredValue63 + recoveredValue77);
               float recoveredValue92 = recoveredValue91;
               float recoveredValue93 = -(recoveredValue77);
               float recoveredValue94 = recoveredValue93;
               recoveredValue96 = (float)(recoveredValue92);
      recoveredValue97 = (float)(recoveredValue94);
               break joinrecoveredValue89;
            }
            }
            java.awt.geom.Rectangle2D.Float recoveredValue107 = new java.awt.geom.Rectangle2D.Float((float)(recoveredValue86), (float)(recoveredValue96), (float)(((float)((java.lang.Math.ceil((double)(((double)(((recoveredValue87 + 0.5F)))))))))), (float)(((float)((java.lang.Math.ceil((double)(((double)(((recoveredValue97 + 0.5F)))))))))));
            ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_ = recoveredValue107;
            return;
         } else {
            boolean recoveredValue108 = ((java.util.ArrayList)(recoveredValue22)).add((java.lang.Object)(recoveredValue27));
            boolean recoveredValue109 = ((java.lang.Object)(recoveredValue27) instanceof com.spire.presentation.packages.sprjyfa);
            if ((recoveredValue109 ? 1 : 0) == 0) {
               continue looprecoveredValue25;
            } else {
               int recoveredValue110 = ((java.util.ArrayList)(recoveredValue22)).size();
               com.spire.presentation.packages.spridga[] recoveredValue111 = new com.spire.presentation.packages.spridga[recoveredValue110];
               ((com.spire.presentation.packages.spriega)(this)).spr_u203C_ = recoveredValue111;
               com.spire.presentation.packages.spridga[] recoveredValue112 = ((com.spire.presentation.packages.spriega)(this)).spr_u203C_;
               java.lang.Object[] recoveredValue113 = ((java.util.ArrayList)(recoveredValue22)).toArray((java.lang.Object[])(recoveredValue112));
               com.spire.presentation.packages.spridga[] recoveredValue114 = (com.spire.presentation.packages.spridga[])((java.lang.Object)(recoveredValue113));
               com.spire.presentation.packages.spridga[] recoveredValue115 = (com.spire.presentation.packages.spridga[])((java.lang.Object)(recoveredValue114));
               ((com.spire.presentation.packages.spriega)(this)).spr_u203C_ = recoveredValue115;
               com.spire.presentation.packages.sprrcga recoveredValue116 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
               java.awt.Dimension recoveredValue117 = ((com.spire.presentation.packages.sprrcga)(recoveredValue116)).spr_u2544__uFEFF__u2014_;
               double recoveredValue118 = ((java.awt.Dimension)(recoveredValue117)).getWidth();
               com.spire.presentation.packages.sprrcga recoveredValue119 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
               java.awt.Dimension recoveredValue120 = ((com.spire.presentation.packages.sprrcga)(recoveredValue119)).spr_u2584_;
               double recoveredValue121 = ((java.awt.Dimension)(recoveredValue120)).getWidth();
               double recoveredValue122 = (recoveredValue118 / recoveredValue121);
               double recoveredValue123 = recoveredValue122;
               com.spire.presentation.packages.sprrcga recoveredValue124 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
               java.awt.Dimension recoveredValue125 = ((com.spire.presentation.packages.sprrcga)(recoveredValue124)).spr_u2544__uFEFF__u2014_;
               double recoveredValue126 = ((java.awt.Dimension)(recoveredValue125)).getHeight();
               com.spire.presentation.packages.sprrcga recoveredValue127 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
               java.awt.Dimension recoveredValue128 = ((com.spire.presentation.packages.sprrcga)(recoveredValue127)).spr_u2584_;
               double recoveredValue129 = ((java.awt.Dimension)(recoveredValue128)).getHeight();
               double recoveredValue130 = (recoveredValue126 / recoveredValue129);
               double recoveredValue131 = recoveredValue130;
               com.spire.presentation.packages.sprrcga recoveredValue132 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
               java.awt.Rectangle recoveredValue133 = ((com.spire.presentation.packages.sprrcga)(recoveredValue132)).spr_u2031_;
               double recoveredValue134 = ((java.awt.Rectangle)(recoveredValue133)).getX();
               double recoveredValue135 = (recoveredValue134 / 100.0D);
               double recoveredValue136 = (recoveredValue135 * recoveredValue123);
               float recoveredValue137 = (float)(recoveredValue136);
               float recoveredValue138 = recoveredValue137;
               com.spire.presentation.packages.sprrcga recoveredValue139 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
               java.awt.Rectangle recoveredValue140 = ((com.spire.presentation.packages.sprrcga)(recoveredValue139)).spr_u2031_;
               double recoveredValue141 = ((java.awt.Rectangle)(recoveredValue140)).getY();
               double recoveredValue142 = (recoveredValue141 / 100.0D);
               double recoveredValue143 = (recoveredValue142 * recoveredValue131);
               float recoveredValue144 = (float)(recoveredValue143);
               float recoveredValue145 = recoveredValue144;
               com.spire.presentation.packages.sprrcga recoveredValue146 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
               java.awt.Rectangle recoveredValue147 = ((com.spire.presentation.packages.sprrcga)(recoveredValue146)).spr_u2031_;
               double recoveredValue148 = ((java.awt.Rectangle)(recoveredValue147)).getWidth();
               double recoveredValue149 = (recoveredValue148 / 100.0D);
               double recoveredValue150 = (recoveredValue149 * recoveredValue123);
               float recoveredValue151 = (float)(recoveredValue150);
               float recoveredValue152 = recoveredValue151;
               com.spire.presentation.packages.sprrcga recoveredValue153 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
               java.awt.Rectangle recoveredValue154 = ((com.spire.presentation.packages.sprrcga)(recoveredValue153)).spr_u2031_;
               double recoveredValue155 = ((java.awt.Rectangle)(recoveredValue154)).getHeight();
               double recoveredValue156 = (recoveredValue155 / 100.0D);
               double recoveredValue157 = (recoveredValue156 * recoveredValue131);
               float recoveredValue158 = (float)(recoveredValue157);
               float recoveredValue159 = recoveredValue158;
               int recoveredValue160 = (recoveredValue152 < 0.0F ? -1 : recoveredValue152 == 0.0F ? 0 : 1);
               float recoveredValue168;
               float recoveredValue169;
               joinrecoveredValue161: {
         if (recoveredValue160 >= 0) {
                  recoveredValue168 = (float)(recoveredValue138);
         recoveredValue169 = (float)(recoveredValue152);
                  break joinrecoveredValue161;
               } else {
                  float recoveredValue163 = (recoveredValue138 + recoveredValue152);
                  float recoveredValue164 = recoveredValue163;
                  float recoveredValue165 = -(recoveredValue152);
                  float recoveredValue166 = recoveredValue165;
                  recoveredValue168 = (float)(recoveredValue164);
         recoveredValue169 = (float)(recoveredValue166);
                  break joinrecoveredValue161;
               }
               }
               int recoveredValue170 = (recoveredValue159 < 0.0F ? -1 : recoveredValue159 == 0.0F ? 0 : 1);
               float recoveredValue178;
               float recoveredValue179;
               joinrecoveredValue171: {
         if (recoveredValue170 >= 0) {
                  recoveredValue178 = (float)(recoveredValue145);
         recoveredValue179 = (float)(recoveredValue159);
                  break joinrecoveredValue171;
               } else {
                  float recoveredValue173 = (recoveredValue145 + recoveredValue159);
                  float recoveredValue174 = recoveredValue173;
                  float recoveredValue175 = -(recoveredValue159);
                  float recoveredValue176 = recoveredValue175;
                  recoveredValue178 = (float)(recoveredValue174);
         recoveredValue179 = (float)(recoveredValue176);
                  break joinrecoveredValue171;
               }
               }
               java.awt.geom.Rectangle2D.Float recoveredValue189 = new java.awt.geom.Rectangle2D.Float((float)(recoveredValue168), (float)(recoveredValue178), (float)(((float)((java.lang.Math.ceil((double)(((double)(((recoveredValue169 + 0.5F)))))))))), (float)(((float)((java.lang.Math.ceil((double)(((double)(((recoveredValue179 + 0.5F)))))))))));
               ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_ = recoveredValue189;
               return;
            }
         }
      }

      }
      java.util.ArrayList recoveredValue193 = new java.util.ArrayList((int)((((com.spire.presentation.packages.sprrcga)((((com.spire.presentation.packages.spriega)(this)).spr_u2031_))).spr_u252E__uFEFF__u2014_)));
      java.util.ArrayList recoveredValue194 = recoveredValue193;
      com.spire.presentation.packages.sprrcga recoveredValue195 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
      boolean recoveredValue196 = ((java.util.ArrayList)(recoveredValue193)).add((java.lang.Object)(recoveredValue195));
      looprecoveredValue197: while (true) {
         com.spire.presentation.packages.spridga recoveredValue198 = ((com.spire.presentation.packages.sprhgga)(recoveredValue2)).spr_u233B__u2021__uFEFF__u2014_();
         com.spire.presentation.packages.spridga recoveredValue199 = recoveredValue198;
         if (recoveredValue198 == null) {
            int recoveredValue200 = ((java.util.ArrayList)(recoveredValue194)).size();
            com.spire.presentation.packages.spridga[] recoveredValue201 = new com.spire.presentation.packages.spridga[recoveredValue200];
            ((com.spire.presentation.packages.spriega)(this)).spr_u203C_ = recoveredValue201;
            com.spire.presentation.packages.spridga[] recoveredValue202 = ((com.spire.presentation.packages.spriega)(this)).spr_u203C_;
            java.lang.Object[] recoveredValue203 = ((java.util.ArrayList)(recoveredValue194)).toArray((java.lang.Object[])(recoveredValue202));
            com.spire.presentation.packages.spridga[] recoveredValue204 = (com.spire.presentation.packages.spridga[])((java.lang.Object)(recoveredValue203));
            com.spire.presentation.packages.spridga[] recoveredValue205 = (com.spire.presentation.packages.spridga[])((java.lang.Object)(recoveredValue204));
            ((com.spire.presentation.packages.spriega)(this)).spr_u203C_ = recoveredValue205;
            com.spire.presentation.packages.sprrcga recoveredValue206 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Dimension recoveredValue207 = ((com.spire.presentation.packages.sprrcga)(recoveredValue206)).spr_u2544__uFEFF__u2014_;
            double recoveredValue208 = ((java.awt.Dimension)(recoveredValue207)).getWidth();
            com.spire.presentation.packages.sprrcga recoveredValue209 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Dimension recoveredValue210 = ((com.spire.presentation.packages.sprrcga)(recoveredValue209)).spr_u2584_;
            double recoveredValue211 = ((java.awt.Dimension)(recoveredValue210)).getWidth();
            double recoveredValue212 = (recoveredValue208 / recoveredValue211);
            double recoveredValue213 = recoveredValue212;
            com.spire.presentation.packages.sprrcga recoveredValue214 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Dimension recoveredValue215 = ((com.spire.presentation.packages.sprrcga)(recoveredValue214)).spr_u2544__uFEFF__u2014_;
            double recoveredValue216 = ((java.awt.Dimension)(recoveredValue215)).getHeight();
            com.spire.presentation.packages.sprrcga recoveredValue217 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Dimension recoveredValue218 = ((com.spire.presentation.packages.sprrcga)(recoveredValue217)).spr_u2584_;
            double recoveredValue219 = ((java.awt.Dimension)(recoveredValue218)).getHeight();
            double recoveredValue220 = (recoveredValue216 / recoveredValue219);
            double recoveredValue221 = recoveredValue220;
            com.spire.presentation.packages.sprrcga recoveredValue222 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Rectangle recoveredValue223 = ((com.spire.presentation.packages.sprrcga)(recoveredValue222)).spr_u2031_;
            double recoveredValue224 = ((java.awt.Rectangle)(recoveredValue223)).getX();
            double recoveredValue225 = (recoveredValue224 / 100.0D);
            double recoveredValue226 = (recoveredValue225 * recoveredValue213);
            float recoveredValue227 = (float)(recoveredValue226);
            float recoveredValue228 = recoveredValue227;
            com.spire.presentation.packages.sprrcga recoveredValue229 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Rectangle recoveredValue230 = ((com.spire.presentation.packages.sprrcga)(recoveredValue229)).spr_u2031_;
            double recoveredValue231 = ((java.awt.Rectangle)(recoveredValue230)).getY();
            double recoveredValue232 = (recoveredValue231 / 100.0D);
            double recoveredValue233 = (recoveredValue232 * recoveredValue221);
            float recoveredValue234 = (float)(recoveredValue233);
            float recoveredValue235 = recoveredValue234;
            com.spire.presentation.packages.sprrcga recoveredValue236 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Rectangle recoveredValue237 = ((com.spire.presentation.packages.sprrcga)(recoveredValue236)).spr_u2031_;
            double recoveredValue238 = ((java.awt.Rectangle)(recoveredValue237)).getWidth();
            double recoveredValue239 = (recoveredValue238 / 100.0D);
            double recoveredValue240 = (recoveredValue239 * recoveredValue213);
            float recoveredValue241 = (float)(recoveredValue240);
            float recoveredValue242 = recoveredValue241;
            com.spire.presentation.packages.sprrcga recoveredValue243 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
            java.awt.Rectangle recoveredValue244 = ((com.spire.presentation.packages.sprrcga)(recoveredValue243)).spr_u2031_;
            double recoveredValue245 = ((java.awt.Rectangle)(recoveredValue244)).getHeight();
            double recoveredValue246 = (recoveredValue245 / 100.0D);
            double recoveredValue247 = (recoveredValue246 * recoveredValue221);
            float recoveredValue248 = (float)(recoveredValue247);
            float recoveredValue249 = recoveredValue248;
            int recoveredValue250 = (recoveredValue242 < 0.0F ? -1 : recoveredValue242 == 0.0F ? 0 : 1);
            float recoveredValue258;
            float recoveredValue259;
            joinrecoveredValue251: {
      if (recoveredValue250 >= 0) {
               recoveredValue258 = (float)(recoveredValue228);
      recoveredValue259 = (float)(recoveredValue242);
               break joinrecoveredValue251;
            } else {
               float recoveredValue253 = (recoveredValue228 + recoveredValue242);
               float recoveredValue254 = recoveredValue253;
               float recoveredValue255 = -(recoveredValue242);
               float recoveredValue256 = recoveredValue255;
               recoveredValue258 = (float)(recoveredValue254);
      recoveredValue259 = (float)(recoveredValue256);
               break joinrecoveredValue251;
            }
            }
            int recoveredValue260 = (recoveredValue249 < 0.0F ? -1 : recoveredValue249 == 0.0F ? 0 : 1);
            float recoveredValue268;
            float recoveredValue269;
            joinrecoveredValue261: {
      if (recoveredValue260 >= 0) {
               recoveredValue268 = (float)(recoveredValue235);
      recoveredValue269 = (float)(recoveredValue249);
               break joinrecoveredValue261;
            } else {
               float recoveredValue263 = (recoveredValue235 + recoveredValue249);
               float recoveredValue264 = recoveredValue263;
               float recoveredValue265 = -(recoveredValue249);
               float recoveredValue266 = recoveredValue265;
               recoveredValue268 = (float)(recoveredValue264);
      recoveredValue269 = (float)(recoveredValue266);
               break joinrecoveredValue261;
            }
            }
            java.awt.geom.Rectangle2D.Float recoveredValue279 = new java.awt.geom.Rectangle2D.Float((float)(recoveredValue258), (float)(recoveredValue268), (float)(((float)((java.lang.Math.ceil((double)(((double)(((recoveredValue259 + 0.5F)))))))))), (float)(((float)((java.lang.Math.ceil((double)(((double)(((recoveredValue269 + 0.5F)))))))))));
            ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_ = recoveredValue279;
            return;
         } else {
            boolean recoveredValue280 = ((java.util.ArrayList)(recoveredValue194)).add((java.lang.Object)(recoveredValue199));
            boolean recoveredValue281 = ((java.lang.Object)(recoveredValue199) instanceof com.spire.presentation.packages.sprjyfa);
            if ((recoveredValue281 ? 1 : 0) == 0) {
               continue looprecoveredValue197;
            } else {
               int recoveredValue282 = ((java.util.ArrayList)(recoveredValue194)).size();
               com.spire.presentation.packages.spridga[] recoveredValue283 = new com.spire.presentation.packages.spridga[recoveredValue282];
               ((com.spire.presentation.packages.spriega)(this)).spr_u203C_ = recoveredValue283;
               com.spire.presentation.packages.spridga[] recoveredValue284 = ((com.spire.presentation.packages.spriega)(this)).spr_u203C_;
               java.lang.Object[] recoveredValue285 = ((java.util.ArrayList)(recoveredValue194)).toArray((java.lang.Object[])(recoveredValue284));
               com.spire.presentation.packages.spridga[] recoveredValue286 = (com.spire.presentation.packages.spridga[])((java.lang.Object)(recoveredValue285));
               com.spire.presentation.packages.spridga[] recoveredValue287 = (com.spire.presentation.packages.spridga[])((java.lang.Object)(recoveredValue286));
               ((com.spire.presentation.packages.spriega)(this)).spr_u203C_ = recoveredValue287;
               com.spire.presentation.packages.sprrcga recoveredValue288 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
               java.awt.Dimension recoveredValue289 = ((com.spire.presentation.packages.sprrcga)(recoveredValue288)).spr_u2544__uFEFF__u2014_;
               double recoveredValue290 = ((java.awt.Dimension)(recoveredValue289)).getWidth();
               com.spire.presentation.packages.sprrcga recoveredValue291 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
               java.awt.Dimension recoveredValue292 = ((com.spire.presentation.packages.sprrcga)(recoveredValue291)).spr_u2584_;
               double recoveredValue293 = ((java.awt.Dimension)(recoveredValue292)).getWidth();
               double recoveredValue294 = (recoveredValue290 / recoveredValue293);
               double recoveredValue295 = recoveredValue294;
               com.spire.presentation.packages.sprrcga recoveredValue296 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
               java.awt.Dimension recoveredValue297 = ((com.spire.presentation.packages.sprrcga)(recoveredValue296)).spr_u2544__uFEFF__u2014_;
               double recoveredValue298 = ((java.awt.Dimension)(recoveredValue297)).getHeight();
               com.spire.presentation.packages.sprrcga recoveredValue299 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
               java.awt.Dimension recoveredValue300 = ((com.spire.presentation.packages.sprrcga)(recoveredValue299)).spr_u2584_;
               double recoveredValue301 = ((java.awt.Dimension)(recoveredValue300)).getHeight();
               double recoveredValue302 = (recoveredValue298 / recoveredValue301);
               double recoveredValue303 = recoveredValue302;
               com.spire.presentation.packages.sprrcga recoveredValue304 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
               java.awt.Rectangle recoveredValue305 = ((com.spire.presentation.packages.sprrcga)(recoveredValue304)).spr_u2031_;
               double recoveredValue306 = ((java.awt.Rectangle)(recoveredValue305)).getX();
               double recoveredValue307 = (recoveredValue306 / 100.0D);
               double recoveredValue308 = (recoveredValue307 * recoveredValue295);
               float recoveredValue309 = (float)(recoveredValue308);
               float recoveredValue310 = recoveredValue309;
               com.spire.presentation.packages.sprrcga recoveredValue311 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
               java.awt.Rectangle recoveredValue312 = ((com.spire.presentation.packages.sprrcga)(recoveredValue311)).spr_u2031_;
               double recoveredValue313 = ((java.awt.Rectangle)(recoveredValue312)).getY();
               double recoveredValue314 = (recoveredValue313 / 100.0D);
               double recoveredValue315 = (recoveredValue314 * recoveredValue303);
               float recoveredValue316 = (float)(recoveredValue315);
               float recoveredValue317 = recoveredValue316;
               com.spire.presentation.packages.sprrcga recoveredValue318 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
               java.awt.Rectangle recoveredValue319 = ((com.spire.presentation.packages.sprrcga)(recoveredValue318)).spr_u2031_;
               double recoveredValue320 = ((java.awt.Rectangle)(recoveredValue319)).getWidth();
               double recoveredValue321 = (recoveredValue320 / 100.0D);
               double recoveredValue322 = (recoveredValue321 * recoveredValue295);
               float recoveredValue323 = (float)(recoveredValue322);
               float recoveredValue324 = recoveredValue323;
               com.spire.presentation.packages.sprrcga recoveredValue325 = ((com.spire.presentation.packages.spriega)(this)).spr_u2031_;
               java.awt.Rectangle recoveredValue326 = ((com.spire.presentation.packages.sprrcga)(recoveredValue325)).spr_u2031_;
               double recoveredValue327 = ((java.awt.Rectangle)(recoveredValue326)).getHeight();
               double recoveredValue328 = (recoveredValue327 / 100.0D);
               double recoveredValue329 = (recoveredValue328 * recoveredValue303);
               float recoveredValue330 = (float)(recoveredValue329);
               float recoveredValue331 = recoveredValue330;
               int recoveredValue332 = (recoveredValue324 < 0.0F ? -1 : recoveredValue324 == 0.0F ? 0 : 1);
               float recoveredValue340;
               float recoveredValue341;
               joinrecoveredValue333: {
         if (recoveredValue332 >= 0) {
                  recoveredValue340 = (float)(recoveredValue310);
         recoveredValue341 = (float)(recoveredValue324);
                  break joinrecoveredValue333;
               } else {
                  float recoveredValue335 = (recoveredValue310 + recoveredValue324);
                  float recoveredValue336 = recoveredValue335;
                  float recoveredValue337 = -(recoveredValue324);
                  float recoveredValue338 = recoveredValue337;
                  recoveredValue340 = (float)(recoveredValue336);
         recoveredValue341 = (float)(recoveredValue338);
                  break joinrecoveredValue333;
               }
               }
               int recoveredValue342 = (recoveredValue331 < 0.0F ? -1 : recoveredValue331 == 0.0F ? 0 : 1);
               float recoveredValue350;
               float recoveredValue351;
               joinrecoveredValue343: {
         if (recoveredValue342 >= 0) {
                  recoveredValue350 = (float)(recoveredValue317);
         recoveredValue351 = (float)(recoveredValue331);
                  break joinrecoveredValue343;
               } else {
                  float recoveredValue345 = (recoveredValue317 + recoveredValue331);
                  float recoveredValue346 = recoveredValue345;
                  float recoveredValue347 = -(recoveredValue331);
                  float recoveredValue348 = recoveredValue347;
                  recoveredValue350 = (float)(recoveredValue346);
         recoveredValue351 = (float)(recoveredValue348);
                  break joinrecoveredValue343;
               }
               }
               java.awt.geom.Rectangle2D.Float recoveredValue361 = new java.awt.geom.Rectangle2D.Float((float)(recoveredValue340), (float)(recoveredValue350), (float)(((float)((java.lang.Math.ceil((double)(((double)(((recoveredValue341 + 0.5F)))))))))), (float)(((float)((java.lang.Math.ceil((double)(((double)(((recoveredValue351 + 0.5F)))))))))));
               ((com.spire.presentation.packages.sprgsfa)(this)).spr_u2026_ = recoveredValue361;
               return;
            }
         }
      }

   }
}
