package com.spire.presentation.drawing.animation;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.AppException;
import com.spire.presentation.DocumentReadException;
import com.spire.presentation.PptObject;
import com.spire.presentation.Shape;
import com.spire.presentation.collections.AnimationEffectCollection;
import com.spire.presentation.collections.TextAnimationCollection;
import com.spire.presentation.drawing.timeline.TimeNode;
import com.spire.presentation.packages.spragp;
import com.spire.presentation.packages.spragr;
import com.spire.presentation.packages.sprbyq;
import com.spire.presentation.packages.sprcdr;
import com.spire.presentation.packages.sprdbr;
import com.spire.presentation.packages.sprenz;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprftaa;
import com.spire.presentation.packages.sprgwq;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprjdda;
import com.spire.presentation.packages.sprler;
import com.spire.presentation.packages.sprluba;
import com.spire.presentation.packages.sprmkaa;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprobr;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprrfr;
import com.spire.presentation.packages.sprtfr;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprzer;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class TimeLine extends PptObject {
   public spragp spr_u201C_ = new spragp();
   public sprluba spr_u2018_;
   public SequenceCollection spr_u2020_;
   public AnimationEffectCollection spr_u2026_;
   private ActiveSlide spr_u203C_;
   public TextAnimationCollection spr_u201D_ = new TextAnimationCollection();
   private static final sprusca spr_u2031_;

   public SequenceCollection getInteractiveSequences() {
      return this.spr_u2020_;
   }

   public void spr_u2102__u2539_/* $VF was: sprℂ┹ */(TimeNode timenode, int[] aint) {
      Iterator a;
      Iterator iterator1 = a = timenode.spr_u203B_.iterator();

      while (iterator1.hasNext()) {
         TimeNode ax;
         (ax = (TimeNode)a.next()).spr_u232B_ = ++aint[0];
         iterator1 = a;
         this.spr_u2102__u2539_/* $VF was: sprℂ┹ */(ax, aint);
      }
   }

   public TextAnimationCollection getTextAnimations() {
      return this.spr_u201D_;
   }

   public void spr_u254B__u2539_/* $VF was: spr╋┹ */(sprbyq sprbyq) throws DocumentReadException, AppException, sprftaa {
      if (sprbyq.spr_u253D__u2539_/* $VF was: spr┽┹ */().getCount() != 0) {
         if (sprbyq.spr_u253D__u2539_/* $VF was: spr┽┹ */().get(0).spr_uFE3B_ != sprtfr.spr_u203C_) {
            throw new DocumentReadException(
               sprjdda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "D\u001a}\u0016\\\u001a~\u0016>?\u007f\u0012t_0\u0016b\u0001\u007f\u00010\u0001u\u0012t\u001a~\u00140\u0000|\u001at\u0016>"
               )
            );
         }

         if (sprbyq.spr_u253D__u2539_/* $VF was: spr┽┹ */().get(0).getChildNodes().getCount() != 0) {
            Iterator iterator = sprbyq.spr_u253D__u2539_/* $VF was: spr┽┹ */().get(0).getChildNodes().iterator();

            while (iterator.hasNext()) {
               TimeNode a;
               if ((a = (TimeNode)iterator.next()).spr_uFE3B_ == sprtfr.spr_u201D_) {
                  this.spr_u2026_.spr_u2526__u3020_/* $VF was: spr┦〠 */(a);
               }

               if (a.spr_uFE3B_ == sprtfr.spr_u00B6_) {
                  this.spr_u2020_.add(null).spr_u2526__u3020_/* $VF was: spr┦〠 */(a);
               }
            }

            try {
               if (sprbyq.spr_u201D_ != null) {
                  sprwvn sprwvnx;
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvnx = new sprwvn(), this.spr_u2026_);
                  Iterator iterator2 = this.getInteractiveSequences().iterator();
                  Iterator iterator6 = iterator2;

                  while (iterator6.hasNext()) {
                     AnimationEffectCollection a = (AnimationEffectCollection)iterator2.next();
                     iterator6 = iterator2;
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvnx, a);
                  }

                  sprhfr[] asprhfr = sprbyq.spr_u201D_.spr_u2122__u253C_/* $VF was: spr™┼ */("bldP", sprenz.spr_u201C_);

                  int k;
                  TextAnimation textanimation1;
                  for (int k1 = k = 0; k1 < asprhfr.length; k1 = ++k) {
                     int a = asprhfr[k].spr_u251F__u253B_/* $VF was: spr┟┻ */("spid", "", 0);
                     int j = asprhfr[k].spr_u251F__u253B_/* $VF was: spr┟┻ */("grpId", "", 0);
                     TextAnimation ax = new TextAnimation();
                     ax.spr_u00AE_ = null;
                     Iterator iterator1 = sprwvnx.iterator();

                     while (iterator1.hasNext()) {
                        AnimationEffectCollection axx;
                        Iterator effectIterator = (axx = (AnimationEffectCollection)iterator1.next()).spr_u2594__u3020_/* $VF was: spr▔〠 */(a).iterator();
                        while (effectIterator.hasNext()) {
                           AnimationEffect animationeffect1 = (AnimationEffect)effectIterator.next();
                           if (j == (animationeffect1.spr_u2339_ & 4294967295L)) {
                              ax.spr_u00AE_ = axx;
                           }
                        }
                     }

                     if (ax.spr_u00AE_ != null) {
                        this.spr_u201D_.spr_u2021__u3020_/* $VF was: spr‡〠 */(ax);
                        Iterator iterator3 = (sprwvnx = ax.spr_u00AE_.spr_u2594__u3020_/* $VF was: spr▔〠 */(a)).iterator();

                        while (iterator3.hasNext()) {
                           AnimationEffect axx;
                           if ((int)((axx = (AnimationEffect)iterator3.next()).spr_u2339_ & 4294967295L) == j) {
                              sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(ax.spr_u201C_, axx);
                              if (axx.spr_u21A0_) {
                                 ax.spr_u00B6_ = axx;
                              }
                           }
                        }

                        String s = asprhfr[k].spr_u258A__u253B_/* $VF was: spr▊┻ */("advAuto", "", "indefinite");
                        ax.spr_u201D_ = "indefinite".equals(s) ? Integer.MIN_VALUE : Integer.parseInt(s);
                        ax.spr_u2020_ = asprhfr[k].spr_u00AE__u253C_/* $VF was: spr®┼ */("rev", "", false);
                        ax.spr_u2511__u253A_/* $VF was: spr┑┺ */();
                        label153:
                        switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(asprhfr[k].spr_u251B__u253B_/* $VF was: spr┛┻ */("build"))) {
                           case 0:
                              textanimation1 = ax;


                              ax.spr_u2018_ = ParagraphBuildType.CUST;
                              break;
                           case 1:
                              textanimation1 = ax;
                              ax.spr_u2018_ = ParagraphBuildType.WHOLE;
                              break;
                           case 2:
                              textanimation1 = ax;
                              ax.spr_u2018_ = ParagraphBuildType.ALL_AT_ONCE;
                              break;
                           case 3:
                              switch (asprhfr[k].spr_u251F__u253B_/* $VF was: spr┟┻ */("bldLvl", "", 1)) {
                                 case 1:
                                    textanimation1 = ax;


                                    ax.spr_u2018_ = ParagraphBuildType.PARAGRAPHS_1;
                                    break label153;
                                 case 2:
                                    textanimation1 = ax;
                                    ax.spr_u2018_ = ParagraphBuildType.PARAGRAPHS_2;
                                    break label153;
                                 case 3:
                                    textanimation1 = ax;
                                    ax.spr_u2018_ = ParagraphBuildType.PARAGRAPHS_3;
                                    break label153;
                                 case 4:
                                    textanimation1 = ax;
                                    ax.spr_u2018_ = ParagraphBuildType.PARAGRAPHS_4;
                                    break label153;
                                 case 5:
                                    ax.spr_u2018_ = ParagraphBuildType.PARAGRAPHS_5;
                              }
                           default:
                              textanimation1 = ax;
                        }

                        textanimation1.spr_u2031_ = ((AnimationEffect)sprwvnx.get(0)).spr_u203C_;
                     }
                  }

                  sprhfr[] asprhfr1 = sprbyq.spr_u201D_.spr_u2122__u253C_/* $VF was: spr™┼ */("bldGraphic", sprenz.spr_u201C_);

                  for (int l = 0; l < asprhfr1.length; l++) {
                     int i1 = asprhfr1[l].spr_u251F__u253B_/* $VF was: spr┟┻ */("spid", "", 0);
                     int j1 = asprhfr1[l].spr_u251F__u253B_/* $VF was: spr┟┻ */("grpId", "", 0);
                     GraphicAnimation graphicanimation = new GraphicAnimation();
                     graphicanimation.spr_u2020_ = null;
                     Iterator iterator4 = sprwvnx.iterator();

                     while (iterator4.hasNext()) {
                        AnimationEffectCollection animationeffectcollection2;
                        Iterator effectIterator2 = (animationeffectcollection2 = (AnimationEffectCollection)iterator4.next())
                           .spr_u2594__u3020_/* $VF was: spr▔〠 */(i1).iterator();
                        while (effectIterator2.hasNext()) {
                           AnimationEffect animationeffect2 = (AnimationEffect)effectIterator2.next();
                           if (j1 == animationeffect2.spr_u2339_) {
                              graphicanimation.spr_u2020_ = animationeffectcollection2;
                           }
                        }
                     }

                     if (graphicanimation.spr_u2020_ != null) {
                        this.spr_u2018_.spr_u2022__u3020_/* $VF was: spr•〠 */(graphicanimation);
                        Iterator iterator5 = (sprwvnx = graphicanimation.spr_u2020_.spr_u2594__u3020_/* $VF was: spr▔〠 */(i1)).iterator();

                        while (iterator5.hasNext()) {
                           AnimationEffect animationeffect3;
                           if ((int)(animationeffect3 = (AnimationEffect)iterator5.next()).spr_u2339_ == j1) {
                              graphicanimation.spr_u2031_.add(animationeffect3);
                           }
                        }

                        graphicanimation.spr_u2511__u253A_/* $VF was: spr┑┺ */();
                        graphicanimation.spr_u2026_ = ((AnimationEffect)sprwvnx.get(0)).spr_u203C_;
                     }
                  }
               }
            } catch (Exception exception) {
               throw new sprftaa(sprmkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u007f1~9t7:1t9w1n9u>:7h?o :6{9v5~~"), exception);
            }
         }
      }
   }

   public AnimationEffectCollection getMainSequence() {
      return this.spr_u2026_;
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "cust";
      astring[1] = "whole";
      astring[2] = "allAtOnce";
      astring[3] = "p";
      spr_u2031_ = new sprusca(astring);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2557__u2539_/* $VF was: spr╗┹ */(sprbyq sprbyq) throws InvocationTargetException, AppException, InstantiationException, IllegalAccessException {
      int i = 0;
      sprbyq.spr_u253D__u2539_/* $VF was: spr┽┹ */().clear();
      sprdbr a;
      sprdbr sprdbrx = a = new sprdbr();
      i++;
      sprdbrx.spr_uFE3B_ = sprtfr.spr_u203C_;
      sprdbrx.spr_u232B_ = i;
      sprdbrx.spr_u232C_ = sprler.spr_u201D_;
      sprdbrx.spr_u222C_ = Float.POSITIVE_INFINITY;
      sprdbrx.spr_u2022_ = false;
      sprdbrx.spr_u201C_ = sprcdr.spr_u2031_;
      sprdbrx.spr_u00AC_ = Float.NaN;
      sprdbrx.spr_u222E_ = 1.0F;
      sprdbrx.spr_u2013_ = 0.0F;
      sprdbrx.spr_u2042_ = 0.0F;
      sprdbrx.spr_u2030_ = sprgwq.spr_u2026_;
      sprbyq.spr_u253D__u2539_/* $VF was: spr┽┹ */().spr_u2538__u253A_/* $VF was: spr┸┺ */(a);
      sprbyq.spr_u253D__u2539_/* $VF was: spr┽┹ */().get(0).getChildNodes().clear();
      this.spr_u2026_.spr_u2557__u2539_/* $VF was: spr╗┹ */(sprbyq);
      Iterator ax = this.getInteractiveSequences().iterator();
      Iterator iterator7 = ax;

      while (iterator7.hasNext()) {
         AnimationEffectCollection axx = (AnimationEffectCollection)ax.next();
         iterator7 = ax;
         axx.spr_u2557__u2539_/* $VF was: spr╗┹ */(sprbyq);
      }

      int[] aint1 = new int[1];
      boolean flag = true;
      aint1[0] = i;
      int[] aint = aint1;
      this.spr_u2102__u2539_/* $VF was: sprℂ┹ */(a, aint);
      i = aint[0];
      if (sprbyq.spr_u201D_ != null) {
         sprbyq.spr_u201D_.spr_u00AC__u253B_/* $VF was: spr¬┻ */("bldP", sprenz.spr_u201C_);
      } else if (this.spr_u201D_.getCount() != 0) {
         sprnxy sprnxy = null;

         try {
            sprnxy = this.spr_u203C_.spr_u203B__u2591_/* $VF was: spr※░ */();
         } catch (Exception exception) {
            exception.printStackTrace();
         }

         String s = sprenz.spr_u201C_;
         String s1 = sprnxy.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
         sprbyq.spr_u201D_ = (sprhfr)sprnxy.createElement(s1, "bldLst", s);
         sprbyq.spr_u201D_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
      }

      int k = 0;
      TextAnimation textanimation1;
      String s3;
      sprhfr sprhfrx;

      Iterator iterator3;
      for (Iterator iterator6 = iterator3 = this.spr_u201D_.iterator(); iterator6.hasNext(); iterator6 = iterator3) {
         TextAnimation textanimation = (TextAnimation)iterator3.next();
         sprhfr axx = sprbyq.spr_u201D_.spr_u25A1__u253B_/* $VF was: spr□┻ */("bldP", sprenz.spr_u201C_);
         axx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("spid", Long.toString(textanimation.spr_u2031_.spr_u2120__u253E_/* $VF was: spr℠┾ */()));
         axx.spr_u3027__u253B_/* $VF was: spr〧┻ */("grpId", "", k);
         axx.spr_u215B__u253B_/* $VF was: spr⅛┻ */("uiExpand", "", textanimation.spr_u201C_.size() > 1);
         axx.spr_u252E__u253B_/* $VF was: spr┮┻ */("advAuto", "", textanimation.spr_u201D_ == Integer.MIN_VALUE ? "indefinite" : Integer.toString(textanimation.spr_u201D_));
         axx.spr_u258B__u253A_/* $VF was: spr▋┺ */("rev", "", textanimation.spr_u2020_, false);
         long axxx = 0L;
         Iterator axxxx = textanimation.spr_u201C_.iterator();

         label159:
         while (true) {
            if (!axxxx.hasNext()) {
               k++;
               s3 = "cust";
               switch (sprobr.spr_u201D_[textanimation.spr_u2018_.ordinal()]) {
                  case 1:

                     s3 = "whole";
                     sprhfrx = axx;
                     break label159;
                  case 2:
                     s3 = "allAtOnce";
                     sprhfrx = axx;
                     break label159;
                  case 3:
                     s3 = "p";
                     sprhfrx = axx;
                     axx.spr_u3027__u253B_/* $VF was: spr〧┻ */("bldLvl", "", 1);
                     break label159;
                  case 4:
                     s3 = "p";
                     sprhfrx = axx;
                     axx.spr_u3027__u253B_/* $VF was: spr〧┻ */("bldLvl", "", 2);
                     break label159;
                  case 5:
                     s3 = "p";
                     sprhfrx = axx;
                     axx.spr_u3027__u253B_/* $VF was: spr〧┻ */("bldLvl", "", 3);
                     break label159;
                  case 6:
                     s3 = "p";
                     sprhfrx = axx;
                     axx.spr_u3027__u253B_/* $VF was: spr〧┻ */("bldLvl", "", 4);
                     break label159;
                  case 7:
                     s3 = "p";
                     axx.spr_u3027__u253B_/* $VF was: spr〧┻ */("bldLvl", "", 5);
                  default:
                     sprhfrx = axx;
                     break label159;
               }
            }

            AnimationEffect axxxxx;
            if ((axxxxx = (AnimationEffect)axxxx.next()).spr_u00A9_ != null) {
               axxxxx.spr_u00A9_.spr_uFE34_ = k;
            }

            if (textanimation.spr_u2018_ != ParagraphBuildType.WHOLE && textanimation.spr_u2018_ != ParagraphBuildType.CUST) {
               Iterator iterator2 = axxxxx.spr_u00A9_.getChildNodes().iterator();

               while (iterator2.hasNext()) {
                  spragr spragr = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((TimeNode)iterator2.next(), spragr.class);
                  if (axxxxx.spr_u21A0_) {
                     spragr.spr_u2026_.spr_u2022_ = sprrfr.spr_u2026_;
                  } else {
                     spragr.spr_u2026_.spr_u2022_ = sprrfr.spr_u2031_;
                     spragr.spr_u2026_.spr_u203C_ = sprzer.spr_u2018_;
                     spragr.spr_u2026_.spr_u2026_ = axxx;
                     spragr.spr_u2026_.spr_uFE34_ = axxx;
                  }
               }

               if (!axxxxx.spr_u21A0_) {
                  axxx++;
               }
            }
         }

         sprhfrx.spr_u252E__u253B_/* $VF was: spr┮┻ */("build", "", s3);
         axx.spr_u258B__u253A_/* $VF was: spr▋┺ */("animBg", "", textanimation.spr_u00B6_ != null, false);
      }

      iterator7 = iterator3 = this.spr_u2018_.iterator();

      while (iterator7.hasNext()) {
         GraphicAnimation graphicanimation = (GraphicAnimation)iterator3.next();
         int l = 0;
         int j1;
         Iterator iterator4 = this.spr_u251D__u00AE_/* $VF was: spr┝® */().spr_u2556__u322D__u20DF_/* $VF was: spr╖㈭⃟ */().iterator();

         while (true) {
            if (!iterator4.hasNext()) {
               j1 = l;
               break;
            }

            if ((Shape)iterator4.next() == graphicanimation.spr_u2026_) {
               byte b0;
               j1 = b0 = 1;
               break;
            }
         }

         if (j1 == 0) {
            iterator7 = iterator3;
         } else {
            if (sprbyq.spr_u201D_ == null) {
               sprnxy sprnxy = this.spr_u203C_.spr_u203B__u2591_/* $VF was: spr※░ */();
               String s2 = sprenz.spr_u201C_;
               String s4 = sprnxy.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s2);
               sprbyq.spr_u201D_ = (sprhfr)sprnxy.createElement(s4, "bldLst", s2);
               sprbyq.spr_u201D_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
            }

            sprhfr sprhfrxx = sprbyq.spr_u201D_.spr_u25A1__u253B_/* $VF was: spr□┻ */("bldGraphic", sprenz.spr_u201C_);
            sprhfrxx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("spid", String.valueOf(graphicanimation.spr_u2026_.spr_u2120__u253E_/* $VF was: spr℠┾ */()));
            sprhfrxx.spr_u3027__u253B_/* $VF was: spr〧┻ */("grpId", "", k);
            sprhfrxx.spr_u215B__u253B_/* $VF was: spr⅛┻ */("uiExpand", "", graphicanimation.spr_u2031_.size() > 1);
            if (graphicanimation.spr_u201D_ == GraphicBuildType.BUILD_AS_ONE) {
               sprhfrx = sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("bldAsOne", sprenz.spr_u201C_);
            } else {
               sprhfrx = sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("bldSub", sprenz.spr_u201C_)
                  .spr_u25A1__u253B_/* $VF was: spr□┻ */("bldChart", "http://schemas.openxmlformats.org/drawingml/2006/main");
            }

            switch (sprobr.spr_u2031_[graphicanimation.spr_u201D_.ordinal()]) {
               case 1:

                  sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("bld", "category");
                  break;
               case 2:
                  sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("bld", "categoryEl");
                  break;
               case 3:
                  sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("bld", "series");
                  break;
               case 4:
                  sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("bld", "seriesEl");
            }

            long i1 = 0L;
            Iterator iterator5 = graphicanimation.spr_u2031_.iterator();

            while (iterator5.hasNext()) {
               AnimationEffect axx;
               if ((axx = (AnimationEffect)iterator5.next()).spr_u00A9_ != null) {
                  axx.spr_u00A9_.spr_uFE34_ = k;
               }
            }

            k++;
            iterator7 = iterator3;
         }
      }
   }

   public ActiveSlide spr_u251D__u00AE_/* $VF was: spr┝® */() {
      return this.spr_u203C_;
   }

   public TimeLine(ActiveSlide activeslide) {
      this.spr_u2018_ = new sprluba();
      this.spr_u203C_ = activeslide;
      this.spr_u2020_ = new SequenceCollection(this);
      this.spr_u2026_ = new AnimationEffectCollection(this);
      this.spr_u2026_.spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u2582__u2542_/* $VF was: spr▂╂ */(sprtfr.spr_u201D_);
      this.spr_u2026_.spr_u201D_ = sprtfr.spr_u201D_;
   }
}
