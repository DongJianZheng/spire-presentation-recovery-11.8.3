package com.spire.presentation.collections;

import com.spire.presentation.AnimationRepeatType;
import com.spire.presentation.AppException;
import com.spire.presentation.IShape;
import com.spire.presentation.Shape;
import com.spire.presentation.TriState;
import com.spire.presentation.charts.IChart;
import com.spire.presentation.drawing.animation.AnimationColorBehavior;
import com.spire.presentation.drawing.animation.AnimationCommandBehavior;
import com.spire.presentation.drawing.animation.AnimationEffect;
import com.spire.presentation.drawing.animation.AnimationEffectSubtype;
import com.spire.presentation.drawing.animation.AnimationEffectType;
import com.spire.presentation.drawing.animation.AnimationFilterEffect;
import com.spire.presentation.drawing.animation.AnimationMotion;
import com.spire.presentation.drawing.animation.AnimationProperty;
import com.spire.presentation.drawing.animation.AnimationRestartType;
import com.spire.presentation.drawing.animation.AnimationRotation;
import com.spire.presentation.drawing.animation.AnimationScale;
import com.spire.presentation.drawing.animation.AnimationSet;
import com.spire.presentation.drawing.animation.AnimationTriggerType;
import com.spire.presentation.drawing.animation.BehaviorAdditiveType;
import com.spire.presentation.drawing.animation.CommonBehavior;
import com.spire.presentation.drawing.animation.EffectFillType;
import com.spire.presentation.drawing.animation.GraphicAnimation;
import com.spire.presentation.drawing.animation.ParagraphBuildType;
import com.spire.presentation.drawing.animation.TextAnimation;
import com.spire.presentation.drawing.animation.TimeLine;
import com.spire.presentation.drawing.animation.TimeNodePresetClassType;
import com.spire.presentation.drawing.animation.Timing;
import com.spire.presentation.drawing.timeline.TimeNode;
import com.spire.presentation.drawing.timeline.TimeNodeAudioEx;
import com.spire.presentation.packages.spragr;
import com.spire.presentation.packages.sprbar;
import com.spire.presentation.packages.sprbdr;
import com.spire.presentation.packages.sprbfr;
import com.spire.presentation.packages.sprbyq;
import com.spire.presentation.packages.sprcdr;
import com.spire.presentation.packages.sprcfr;
import com.spire.presentation.packages.sprcwr;
import com.spire.presentation.packages.sprcyq;
import com.spire.presentation.packages.sprdbr;
import com.spire.presentation.packages.sprdvq;
import com.spire.presentation.packages.sprefr;
import com.spire.presentation.packages.sprenr;
import com.spire.presentation.packages.sprenz;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfdr;
import com.spire.presentation.packages.sprfyq;
import com.spire.presentation.packages.sprgwq;
import com.spire.presentation.packages.sprhdr;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprigr;
import com.spire.presentation.packages.sprler;
import com.spire.presentation.packages.sprmwq;
import com.spire.presentation.packages.sprnqba;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sproer;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprpoa;
import com.spire.presentation.packages.sprqcr;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrfr;
import com.spire.presentation.packages.sprryq;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprtfr;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwsga;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxfr;
import com.spire.presentation.packages.sprzer;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class AnimationEffectCollection implements sproq {
   public sprwvn spr_uFE3B_ = new sprwvn();
   public Shape spr_u203B_;
   public int spr_u00A7_;
   public Shape spr_u2046_;
   public sprdbr spr_u2122_;
   public long spr_u2021_;
   private sprcwr spr_u2022_;
   public float spr_u00AE_;
   public static AnimationEffectType[] spr_u00A9_;
   public float spr_u2019_;
   public float spr_u00B6_ = 0.0F;
   public long spr_u201C_;
   public AnimationTriggerType spr_u2018_;
   public sprcfr spr_u2020_;
   public TimeLine spr_u2026_;
   public sprdbr spr_u203C_;
   public sprtfr spr_u201D_;
   public static AnimationEffectType[] spr_u2031_;

   public void spr_u2513__u253A_/* $VF was: spr┓┺ */(AnimationEffect animationeffect) {
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_uFE3B_, animationeffect);
   }

   public void spr_u2557__u2539_/* $VF was: spr╗┹ */(sprbyq sprbyq) throws IllegalAccessException, InvocationTargetException, InstantiationException, AppException {
      int i1;
      int k1;
      if (this.spr_uFE3B_.size() != 0) {
         sprcfr sprcfr = new sprcfr();
         sprbyq sprbyqx;
         if (this.spr_u201D_ == sprtfr.spr_u201D_) {
            sprbyqx = sprbyq;
            sprcfr.spr_u232B_ = 2L;
            sprcfr.spr_u2026_ = TriState.TRUE;
            sprcfr.spr_u2031_ = sprfyq.spr_u203C_;
            sprcfr.spr_u222C_ = Float.POSITIVE_INFINITY;
            sprcfr.spr_uFE3B_ = sprtfr.spr_u201D_;
            sprcfr.spr_u222E_ = 1.0F;
            sprcfr.spr_u2013_ = 0.0F;
            sprcfr.spr_u2042_ = 0.0F;
            sprcfr.spr_u2022_ = false;
            sprcfr.spr_u201C__sprcdr_ = sprcdr.spr_u2031_;
            sprcfr.spr_u00AC_ = Float.NaN;
            sprcfr.spr_u201D_.spr_u2159__u2539_/* $VF was: spr⅙┹ */(new sprfdr());
            sprcfr.spr_u201D_.spr_u2534_/* $VF was: spr┴ */(0).spr_u2026_ = sproer.spr_u2026_;
            sprcfr.spr_u201D_.spr_u2534_/* $VF was: spr┴ */(0).spr_u2020_ = 0.0F;
            sprcfr.spr_u201D_.spr_u2534_/* $VF was: spr┴ */(0).spr_u201D_.spr_u2019_ = sprbfr.spr_u201D_;
            sprcfr.spr_u2020_.spr_u2159__u2539_/* $VF was: spr⅙┹ */(new sprfdr());
            sprcfr.spr_u2020_.spr_u2534_/* $VF was: spr┴ */(0).spr_u2026_ = sproer.spr_u203C_;
            sprcfr.spr_u2020_.spr_u2534_/* $VF was: spr┴ */(0).spr_u2020_ = 0.0F;
            sprcfr.spr_u2020_.spr_u2534_/* $VF was: spr┴ */(0).spr_u201D_.spr_u2019_ = sprbfr.spr_u201D_;
         } else {
            if (this.spr_u201D_ == sprtfr.spr_u00B6_) {
               int i = 0;
               Iterator iterator = this.spr_u2026_.spr_u251D__u00AE_/* $VF was: spr┝® */().spr_u2556__u322D__u20DF_/* $VF was: spr╖㈭⃟ */().iterator();

               while (true) {
                  if (iterator.hasNext()) {
                     if ((Shape)iterator.next() != this.spr_u2046_) {
                        continue;
                     }

                     byte b0;
                     i1 = b0 = 1;
                     break;
                  }

                  i1 = i;
                  break;
               }

               if (i1 == 0) {
                  return;
               }

               long l = this.spr_u2046_.spr_u2120__u253E_/* $VF was: spr℠┾ */();
               sprcfr.spr_u232B_ = 2L;
               sprcfr.spr_u2026_ = TriState.TRUE;
               sprcfr.spr_u2031_ = sprfyq.spr_u203C_;
               sprcfr.spr_u222C_ = Float.NaN;
               sprcfr.spr_uFE3B_ = sprtfr.spr_u00B6_;
               sprcfr.spr_u222E_ = 1.0F;
               sprcfr.spr_u2013_ = 0.0F;
               sprcfr.spr_u2042_ = 0.0F;
               sprcfr.spr_u2022_ = false;
               sprcfr.spr_u201C__sprcdr_ = sprcdr.spr_u2031_;
               sprcfr.spr_u00AC_ = Float.NaN;
               sprcfr.spr_u2030_ = sprgwq.spr_u203C_;
               sprcfr.spr_u232C_ = sprler.spr_u2031_;
               sprcfr.spr_u2018__String_ = "cancelBubble";
               sprcfr.spr_u2019_.spr_u2159__u2539_/* $VF was: spr⅙┹ */(new sprfdr());
               sprcfr.spr_u2019_.spr_u2534_/* $VF was: spr┴ */(0).spr_u2026_ = sproer.spr_u201D_;
               sprcfr.spr_u2019_.spr_u2534_/* $VF was: spr┴ */(0).spr_u2020_ = 0.0F;
               sprcfr.spr_u2019_.spr_u2534_/* $VF was: spr┴ */(0).spr_u201D_.spr_u2019_ = sprbfr.spr_u00B6_;
               sprcfr.spr_u2019_.spr_u2534_/* $VF was: spr┴ */(0).spr_u201D_.spr_u2013_ = Long.toString(l);
               sprcfr.spr_u2020_.spr_u2159__u2539_/* $VF was: spr⅙┹ */(new sprfdr());
               sprcfr.spr_u2020_.spr_u2534_/* $VF was: spr┴ */(0).spr_u2026_ = sproer.spr_u201D_;
               sprcfr.spr_u2020_.spr_u2534_/* $VF was: spr┴ */(0).spr_u2020_ = 0.0F;
               sprcfr.spr_u2020_.spr_u2534_/* $VF was: spr┴ */(0).spr_u201D_.spr_u2019_ = sprbfr.spr_u00B6_;
               sprcfr.spr_u2020_.spr_u2534_/* $VF was: spr┴ */(0).spr_u201D_.spr_u2013_ = Long.toString(l);
               sprcfr.spr_u2122_ = new sprfdr();
               sprcfr.spr_u2122_.spr_u2026_ = sproer.spr_u2018_;
               sprcfr.spr_u2122_.spr_u2020_ = 0.0F;
               sprcfr.spr_u2122_.spr_u201D_.spr_u2019_ = sprbfr.spr_u2026_;
               sprnxy a = null;

               try {
                  a = this.spr_u2026_.spr_u251D__u00AE_/* $VF was: spr┝® */().spr_u203B__u2591_/* $VF was: spr※░ */();
               } catch (Exception exception) {
                  exception.printStackTrace();
               }

               String s = sprenz.spr_u201C_;
               String s1 = a.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
               sprcfr.spr_u2122_.spr_u203C_ = (sprhfr)a.createElement(s1, "rtn", s);
               sprcfr.spr_u2122_.spr_u203C_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
               sprcfr.spr_u2122_.spr_u203C_.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("val", "all");
            }

            sprbyqx = sprbyq;
         }

         sprbyqx.spr_u253D__u2539_/* $VF was: spr┽┹ */().get(0).getChildNodes().spr_u2538__u253A_/* $VF was: spr┸┺ */(sprcfr);
         this.spr_u2020_ = sprcfr;
         this.spr_u2020_.getChildNodes().clear();
         this.spr_u00A7_ = 2;
         this.spr_u2122_ = null;
         this.spr_u2031__u3027_/* $VF was: spr‱〧 */(true);
         int k = 0;

         for (int j1 = k; j1 < this.spr_uFE3B_.size(); j1 = ++k) {
            AnimationEffect animationeffect = (AnimationEffect)this.spr_uFE3B_.get(k);
            int j = 0;
            Iterator iterator1 = this.spr_u2026_.spr_u251D__u00AE_/* $VF was: spr┝® */().spr_u2556__u322D__u20DF_/* $VF was: spr╖㈭⃟ */().iterator();

            while (true) {
               if (!iterator1.hasNext()) {
                  k1 = j;
                  break;
               }

               if ((Shape)iterator1.next() == animationeffect.spr_u203C_) {
                  byte b1;
                  k1 = b1 = 1;
                  break;
               }
            }

            if (k1 != 0) {
               if (k > 0 && animationeffect.getTiming().getTriggerType() == AnimationTriggerType.ON_PAGE_CLICK) {
                  this.spr_u2031__u3027_/* $VF was: spr‱〧 */(false);
               }

               this.spr_u2587__u3020_/* $VF was: spr▇〠 */(animationeffect);
            }
         }
      }
   }

   public sprwvn spr_u2594__u3020_/* $VF was: spr▔〠 */(long i) {
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = this.spr_uFE3B_.iterator();

      while (iterator.hasNext()) {
         AnimationEffect a;
         if ((a = (AnimationEffect)iterator.next()).spr_u203C_.spr_u2120__u253E_/* $VF was: spr℠┾ */() == i) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, a);
         }
      }

      return sprwvn;
   }

   public void spr_u2526__u3020_/* $VF was: spr┦〠 */(TimeNode timenode) throws AppException {
      this.spr_u2020_ = (sprcfr)timenode;
      if (this.spr_u201D_ == sprtfr.spr_u00B6_) {
         Iterator iterator = timenode.spr_u2019_.iterator();

         while (iterator.hasNext()) {
            sprfdr a;
            if ((a = (sprfdr)iterator.next()).spr_u2026_ == sproer.spr_u201D_) {
               int ax = Integer.parseInt(a.spr_u201D_.spr_u2013_);
               this.spr_u2046_ = this.spr_u2508__u3027_/* $VF was: spr┈〧 */(ax);
            }
         }
      }

      Iterator iterator1 = timenode.getChildNodes().iterator();

      while (iterator1.hasNext()) {
         TimeNode timenode1;
         if (!((timenode1 = (TimeNode)iterator1.next()) instanceof sprdbr)) {
            throw new AppException(sprwsga.spr_u2156__u201C_/* $VF was: spr⅖“ */(")?&2n"));
         }

         this.spr_u25A6__u3020_/* $VF was: spr▦〠 */(timenode1);
      }
   }

   public void clear() {
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = this.spr_u2026_.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         TextAnimation a;
         if ((a = (TextAnimation)iterator.next()).spr_u00AE_ == this) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, a);
         }
      }

      Iterator iterator1 = iterator = sprwvn.iterator();

      while (iterator1.hasNext()) {
         TextAnimation textanimation1 = (TextAnimation)iterator.next();
         iterator1 = iterator;
         this.spr_u2026_.spr_u201D_.spr_u21A1__u2593_/* $VF was: spr↡▓ */().remove(textanimation1);
      }

      this.spr_uFE3B_.clear();
   }

   static {
      AnimationEffectType[] aanimationeffecttype = new AnimationEffectType[26];
      boolean flag = true;
      aanimationeffecttype[0] = AnimationEffectType.ARC_UP;
      aanimationeffecttype[1] = AnimationEffectType.APPEAR;
      aanimationeffecttype[2] = AnimationEffectType.BLINK;
      aanimationeffecttype[3] = AnimationEffectType.BOLD_FLASH;
      aanimationeffecttype[4] = AnimationEffectType.BOLD_REVEAL;
      aanimationeffecttype[5] = AnimationEffectType.BRUSH_ON_COLOR;
      aanimationeffecttype[6] = AnimationEffectType.BRUSH_ON_UNDERLINE;
      aanimationeffecttype[7] = AnimationEffectType.CHANGE_FILL_COLOR;
      aanimationeffecttype[8] = AnimationEffectType.CHANGE_FONT;
      aanimationeffecttype[9] = AnimationEffectType.CHANGE_FONT_COLOR;
      aanimationeffecttype[10] = AnimationEffectType.CHANGE_FONT_SIZE;
      aanimationeffecttype[11] = AnimationEffectType.CHANGE_FONT_STYLE;
      aanimationeffecttype[12] = AnimationEffectType.CHANGE_LINE_COLOR;
      aanimationeffecttype[13] = AnimationEffectType.COLOR_BLEND;
      aanimationeffecttype[14] = AnimationEffectType.COMPLEMENTARY_COLOR;
      aanimationeffecttype[15] = AnimationEffectType.COMPLEMENTARY_COLOR_2;
      aanimationeffecttype[16] = AnimationEffectType.CONTRASTING_COLOR;
      aanimationeffecttype[17] = AnimationEffectType.DARKEN;
      aanimationeffecttype[18] = AnimationEffectType.DESATURATE;
      aanimationeffecttype[19] = AnimationEffectType.FLASH_ONCE;
      aanimationeffecttype[20] = AnimationEffectType.GROW_SHRINK;
      aanimationeffecttype[21] = AnimationEffectType.GROW_WITH_COLOR;
      aanimationeffecttype[22] = AnimationEffectType.LIGHTEN;
      aanimationeffecttype[23] = AnimationEffectType.SPIN;
      aanimationeffecttype[24] = AnimationEffectType.STYLE_EMPHASIS;
      aanimationeffecttype[25] = AnimationEffectType.TRANSPARENCY;
      spr_u2031_ = aanimationeffecttype;
      aanimationeffecttype = new AnimationEffectType[39];
      flag = true;
      aanimationeffecttype[0] = AnimationEffectType.ASCEND;
      aanimationeffecttype[1] = AnimationEffectType.BLINDS;
      aanimationeffecttype[2] = AnimationEffectType.BOX;
      aanimationeffecttype[3] = AnimationEffectType.CHECKERBOARD;
      aanimationeffecttype[4] = AnimationEffectType.CIRCLE;
      aanimationeffecttype[5] = AnimationEffectType.COLOR_REVEAL;
      aanimationeffecttype[6] = AnimationEffectType.COMPRESS;
      aanimationeffecttype[7] = AnimationEffectType.CRAWL;
      aanimationeffecttype[8] = AnimationEffectType.CREDITS;
      aanimationeffecttype[9] = AnimationEffectType.DESCEND;
      aanimationeffecttype[10] = AnimationEffectType.DIAMOND;
      aanimationeffecttype[11] = AnimationEffectType.DISSOLVE;
      aanimationeffecttype[12] = AnimationEffectType.EASE_IN;
      aanimationeffecttype[13] = AnimationEffectType.EXPAND;
      aanimationeffecttype[14] = AnimationEffectType.FADE;
      aanimationeffecttype[15] = AnimationEffectType.FADED_SWIVEL;
      aanimationeffecttype[16] = AnimationEffectType.FADED_ZOOM;
      aanimationeffecttype[17] = AnimationEffectType.FLY;
      aanimationeffecttype[18] = AnimationEffectType.FOLD;
      aanimationeffecttype[19] = AnimationEffectType.GLIDE;
      aanimationeffecttype[20] = AnimationEffectType.GROW_AND_TURN;
      aanimationeffecttype[21] = AnimationEffectType.PEEK;
      aanimationeffecttype[22] = AnimationEffectType.PINWHEEL;
      aanimationeffecttype[23] = AnimationEffectType.PLUS;
      aanimationeffecttype[24] = AnimationEffectType.RANDOM_BARS;
      aanimationeffecttype[25] = AnimationEffectType.SLING;
      aanimationeffecttype[26] = AnimationEffectType.SPINNER;
      aanimationeffecttype[27] = AnimationEffectType.SPIRAL;
      aanimationeffecttype[28] = AnimationEffectType.SPLIT;
      aanimationeffecttype[29] = AnimationEffectType.STRETCH;
      aanimationeffecttype[30] = AnimationEffectType.STRIPS;
      aanimationeffecttype[31] = AnimationEffectType.SWIVEL;
      aanimationeffecttype[32] = AnimationEffectType.THREAD;
      aanimationeffecttype[33] = AnimationEffectType.UNFOLD;
      aanimationeffecttype[34] = AnimationEffectType.WEDGE;
      aanimationeffecttype[35] = AnimationEffectType.WHEEL;
      aanimationeffecttype[36] = AnimationEffectType.WHIP;
      aanimationeffecttype[37] = AnimationEffectType.WIPE;
      aanimationeffecttype[38] = AnimationEffectType.ZOOM;
      spr_u00A9_ = aanimationeffecttype;
   }

   public void removeAt(int i) {
      if (this.spr_uFE3B_.get(i) != null) {
         ((AnimationEffect)this.spr_uFE3B_.get(i)).spr_u203B_.spr_u201C_.remove(this.spr_uFE3B_.get(i));
      }

      this.spr_uFE3B_.remove(i);
   }

   public AnimationEffect spr_u2593__u3020_/* $VF was: spr▓〠 */(
      IShape ishape, AnimationEffectType animationeffecttype, AnimationEffectSubtype animationeffectsubtype, AnimationTriggerType animationtriggertype
   ) throws Exception {
      TimeNodePresetClassType timenodepresetclasstype = AnimationEffect.spr_u21AE__u253A_/* $VF was: spr↮┺ */(animationeffecttype, animationeffectsubtype);
      AnimationEffect animationeffect = this.spr_u2534__u3020_/* $VF was: spr┴〠 */(
         spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ishape, Shape.class), animationeffecttype, animationeffectsubtype, timenodepresetclasstype, animationtriggertype
      );
      if (ishape instanceof IChart) {
         GraphicAnimation graphicanimation = new GraphicAnimation();
         graphicanimation.spr_u2020_ = this;
         this.spr_u2026_.spr_u2018_.spr_u2022__u3020_/* $VF was: spr•〠 */(graphicanimation);
         graphicanimation.spr_u2026_ = (Shape)ishape;
         graphicanimation.spr_u2031_.add(animationeffect);
         animationeffect.spr_u21A0_ = true;
         animationeffect.spr_u233B_ = graphicanimation;
         return animationeffect;
      } else {
         TextAnimation a = new TextAnimation();
         (a.spr_u00AE_ = this).spr_u2026_.spr_u201D_.spr_u2021__u3020_/* $VF was: spr‡〠 */(a);
         a.spr_u00B6_ = animationeffect;
         a.spr_u2031_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ishape, Shape.class);
         a.spr_u2018_ = ParagraphBuildType.WHOLE;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(a.spr_u201C_, animationeffect);
         animationeffect.spr_u21A0_ = true;
         animationeffect.spr_u203B_ = a;
         return animationeffect;
      }
   }

   public static sprdbr spr_u232E__u3020_/* $VF was: spr⌮〠 */(TimeNode timenode) {
      TimeNode timenode1 = timenode;
      int a;
      int j = a = 0;

      while (j < timenode1.getChildNodes().getCount()) {
         if (timenode1.getChildNodes().get(a) instanceof sprdbr) {
            if (timenode1.getChildNodes().get(a).getChildNodes().getCount() != 0) {
               a = 0;
               timenode1 = timenode1.getChildNodes().get(a);
               j = a;
               continue;
            }

            timenode1 = timenode1.getChildNodes().get(a);
         }

         j = ++a;
      }

      return (sprdbr)timenode1;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u25CF__u3020_/* $VF was: spr●〠 */(AnimationEffect animationeffect) {
      if (!Float.isNaN(animationeffect.spr_u2013_.spr_u201D_) && !Float.isInfinite(animationeffect.spr_u2013_.spr_u201D_)) {
         float a = animationeffect.spr_u2013_.spr_u201D_;
         AnimationEffectType ax = animationeffect.getAnimationEffectType();
         CommonBehaviorCollection axx;
         if ((axx = animationeffect.getCommonBehaviorCollection()) != null) {
            int i;
            if (!String.valueOf(ax).contains(sprpoa.spr_u2156__u201C_/* $VF was: spr⅖“ */("s]WT")) && sprvvja.spr_u2440__u2531_/* $VF was: spr⑀┱ */(spr_u2031_, ax) < 0) {
               if (sprvvja.spr_u2440__u2531_/* $VF was: spr⑀┱ */(spr_u00A9_, ax) >= 0) {
                  for (int k = i = 1; k < axx.getCount(); k = i) {
                     CommonBehavior commonbehavior1 = axx.get(i);
                     i++;
                     commonbehavior1.spr_u201D_.spr_u201D_ = a;
                  }
               } else {
                  int j;
                  switch (sprnqba.spr_u2020_[ax.ordinal()]) {
                     case 1:

                        float f1 = a / 20.0F;

                        for (int j2 = j = 0; j2 < 4; j2 = j) {
                           axx.get(j).spr_u201D_.spr_u201D_ = a - f1;
                           CommonBehavior commonbehavior2 = axx.get(j);
                           j++;
                           commonbehavior2.spr_u201D_.spr_u00A9_ = f1;
                        }

                        axx.get(4).spr_u201D_.spr_u201D_ = a / 10.0F;
                        axx.get(5).spr_u201D_.spr_u201D_ = a / 10.0F;
                        axx.get(5).spr_u201D_.spr_u00A9_ = a / 10.0F;
                        axx.get(6).spr_u201D_.spr_u201D_ = a * 0.3F;
                        axx.get(6).spr_u201D_.spr_u00A9_ = a * 0.7F;
                        return;
                     case 2:
                        axx.get(1).spr_u201D_.spr_u201D_ = a / 2.0F;
                        axx.get(2).spr_u201D_.spr_u201D_ = a / 2.0F;
                        axx.get(3).spr_u201D_.spr_u201D_ = a / 2.0F;
                        axx.get(3).spr_u201D_.spr_u00A9_ = a / 2.0F;
                        axx.get(4).spr_u201D_.spr_u201D_ = a;
                        axx.get(5).spr_u201D_.spr_u201D_ = a / 2.0F;
                        axx.get(6).spr_u201D_.spr_u201D_ = a / 2.0F;
                        axx.get(7).spr_u201D_.spr_u201D_ = a / 2.0F;
                        axx.get(7).spr_u201D_.spr_u00A9_ = a / 2.0F;
                        axx.get(8).spr_u201D_.spr_u201D_ = a;
                        return;
                     case 3:
                     case 4:
                     case 6:
                        for (int i2 = j = 0; i2 < axx.getCount(); i2 = j) {
                           Timing timing5 = axx.get(j).spr_u201D_;
                           j++;
                           timing5.spr_u201D_ = a / 2.0F;
                        }
                        break;
                     case 5:
                        axx.get(1).spr_u201D_.spr_u201D_ = a / 2.0F;
                        axx.get(2).spr_u201D_.spr_u201D_ = a / 2.0F;
                        axx.get(3).spr_u201D_.spr_u201D_ = a;
                        axx.get(4).spr_u201D_.spr_u201D_ = a;
                        return;
                     case 7:
                        axx.get(1).spr_u201D_.spr_u201D_ = a * 0.29F;
                        axx.get(2).spr_u201D_.spr_u201D_ = a * 0.911F;
                        axx.get(3).spr_u201D_.spr_u201D_ = a * 0.332F;
                        axx.get(4).spr_u201D_.spr_u201D_ = a * 0.332F;
                        axx.get(4).spr_u201D_.spr_u00A9_ = a * 0.332F;
                        axx.get(5).spr_u201D_.spr_u201D_ = a * 0.166F;
                        axx.get(5).spr_u201D_.spr_u00A9_ = a * 0.662F;
                        axx.get(6).spr_u201D_.spr_u201D_ = a * 0.082F;
                        axx.get(6).spr_u201D_.spr_u00A9_ = a * 0.828F;
                        axx.get(7).spr_u201D_.spr_u201D_ = a * 0.013F;
                        axx.get(7).spr_u201D_.spr_u00A9_ = a * 0.325F;
                        axx.get(8).spr_u201D_.spr_u201D_ = a * 0.083F;
                        axx.get(8).spr_u201D_.spr_u00A9_ = a * 0.0338F;
                        axx.get(9).spr_u201D_.spr_u201D_ = a * 0.013F;
                        axx.get(9).spr_u201D_.spr_u00A9_ = a * 0.656F;
                        axx.get(10).spr_u201D_.spr_u201D_ = a * 0.083F;
                        axx.get(10).spr_u201D_.spr_u00A9_ = a * 0.669F;
                        axx.get(11).spr_u201D_.spr_u201D_ = a * 0.013F;
                        axx.get(11).spr_u201D_.spr_u00A9_ = a * 0.821F;
                        axx.get(12).spr_u201D_.spr_u201D_ = a * 0.083F;
                        axx.get(12).spr_u201D_.spr_u00A9_ = a * 0.834F;
                        axx.get(13).spr_u201D_.spr_u201D_ = a * 0.013F;
                        axx.get(13).spr_u201D_.spr_u00A9_ = a * 0.904F;
                        axx.get(14).spr_u201D_.spr_u201D_ = a * 0.083F;
                        axx.get(14).spr_u201D_.spr_u00A9_ = a * 0.917F;
                        return;
                     case 8:
                        axx.get(1).spr_u201D_.spr_u201D_ = a * 0.1F;
                        axx.get(2).spr_u201D_.spr_u201D_ = a * 0.4F;
                        axx.get(3).spr_u201D_.spr_u201D_ = a * 0.4F;
                        axx.get(4).spr_u201D_.spr_u201D_ = a * 0.6F;
                        axx.get(4).spr_u201D_.spr_u00A9_ = a * 0.4F;
                        axx.get(5).spr_u201D_.spr_u201D_ = a * 0.6F;
                        axx.get(5).spr_u201D_.spr_u00A9_ = a * 0.4F;
                        return;
                     case 9:
                        axx.get(0).spr_u201D_.spr_u201D_ = a;
                        axx.get(1).spr_u201D_.spr_u201D_ = a / 2.0F;
                        return;
                     case 10:
                        axx.get(1).spr_u201D_.spr_u201D_ = a;
                        axx.get(2).spr_u201D_.spr_u201D_ = a;
                        axx.get(3).spr_u201D_.spr_u201D_ = a * 0.9F;
                        axx.get(4).spr_u201D_.spr_u201D_ = a * 0.1F;
                        axx.get(4).spr_u201D_.spr_u00A9_ = a * 0.9F;
                        return;
                     case 11:
                        for (int l1 = j = 1; l1 < 5; l1 = j) {
                           Timing timing4 = axx.get(j).spr_u201D_;
                           j++;
                           timing4.spr_u201D_ = a * 0.8F;
                        }

                        axx.get(5).spr_u201D_.spr_u201D_ = a * 0.2F;
                        axx.get(5).spr_u201D_.spr_u00A9_ = a * 0.8F;
                        axx.get(6).spr_u201D_.spr_u201D_ = a * 0.2F;
                        axx.get(6).spr_u201D_.spr_u00A9_ = a * 0.8F;
                        return;
                     case 12:
                        axx.get(1).spr_u201D_.spr_u201D_ = a * 0.6F;

                        for (int k1 = j = 2; k1 < 5; k1 = j) {
                           axx.get(j).spr_u201D_.spr_u201D_ = a * 0.2F;
                           Timing timing3 = axx.get(j).spr_u201D_;
                           j++;
                           timing3.spr_u00A9_ = a * 0.6F;
                        }
                        break;
                     case 13:
                        axx.get(0).spr_u201D_.spr_u00A9_ = a - 0.001F;
                        return;
                     case 14:
                        axx.get(1).spr_u201D_.spr_u201D_ = a * 0.455F;
                        axx.get(2).spr_u201D_.spr_u201D_ = a * 0.455F;
                        axx.get(2).spr_u201D_.spr_u00A9_ = a * 0.455F;
                        axx.get(3).spr_u201D_.spr_u201D_ = a * 0.455F;
                        axx.get(4).spr_u201D_.spr_u201D_ = a * 0.156F;
                        axx.get(4).spr_u201D_.spr_u00A9_ = a * 0.455F;
                        axx.get(5).spr_u201D_.spr_u201D_ = a * 0.136F;
                        axx.get(5).spr_u201D_.spr_u00A9_ = a * 0.864F;
                        return;
                     case 15:
                        i = Math.min(5, axx.getCount());

                        for (int i1 = j = 0; i1 < i; i1 = j) {
                           Timing timing1 = axx.get(j).spr_u201D_;
                           j++;
                           timing1.spr_u201D_ = a * 0.1F;
                        }

                        i = Math.min(9, axx.getCount());

                        for (int j1 = j = 5; j1 < i; j1 = j) {
                           axx.get(j).spr_u201D_.spr_u201D_ = a * 0.2F;
                           Timing timing2 = axx.get(j).spr_u201D_;
                           float f2 = a * 0.2F;
                           int k2 = j - 4;
                           j++;
                           timing2.spr_u00A9_ = f2 * k2;
                        }
                        break;
                     case 16:
                        axx.get(0).spr_u201D_.spr_u201D_ = a * 0.5F;
                        axx.get(1).spr_u201D_.spr_u201D_ = a * 0.5F;
                        axx.get(2).spr_u201D_.spr_u201D_ = a;
                        axx.get(3).spr_u201D_.spr_u201D_ = a;
                        axx.get(4).spr_u201D_.spr_u201D_ = a * 0.5F;
                        return;
                     case 17:
                        axx.get(0).spr_u201D_.spr_u201D_ = a * 0.5F;

                        for (int l = j = 1; l < 5; l = j) {
                           axx.get(j).spr_u201D_.spr_u201D_ = a * 0.25F;
                           Timing timing = axx.get(j).spr_u201D_;
                           float f3 = a * 0.25F;
                           int i3 = j - 1;
                           j++;
                           timing.spr_u00A9_ = f3 * i3;
                        }
                        break;
                     case 18:
                        axx.get(1).spr_u201D_.spr_u201D_ = a * 0.385F;
                        axx.get(2).spr_u201D_.spr_u201D_ = a * 0.385F;
                        axx.get(3).spr_u201D_.spr_u201D_ = a * 0.615F;
                        axx.get(3).spr_u201D_.spr_u00A9_ = a * 0.385F;
                        axx.get(4).spr_u201D_.spr_u201D_ = a * 0.385F;
                        axx.get(5).spr_u201D_.spr_u201D_ = a * 0.615F;
                        axx.get(5).spr_u201D_.spr_u00A9_ = a * 0.385F;
                        axx.get(6).spr_u201D_.spr_u201D_ = a * 0.385F;
                        axx.get(7).spr_u201D_.spr_u201D_ = a * 0.615F;
                        axx.get(7).spr_u201D_.spr_u00A9_ = a * 0.385F;
                  }
               }
            } else {
               for (int l2 = i = 0; l2 < axx.getCount(); l2 = i) {
                  CommonBehavior commonbehavior = axx.get(i);
                  i++;
                  commonbehavior.spr_u201D_.spr_u201D_ = a;
               }
            }
         }
      }
   }

   public sprwvn spr_u2529__u3020_/* $VF was: spr┩〠 */(IShape ishape) {
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = this.spr_uFE3B_.iterator();

      while (iterator.hasNext()) {
         AnimationEffect a;
         if ((a = (AnimationEffect)iterator.next()).spr_u203C_ == ishape || a.spr_u00A7__u253A_/* $VF was: spr§┺ */().spr_u2440__u2542_/* $VF was: spr⑀╂ */() == ishape) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, a);
         }
      }

      return sprwvn;
   }

   public void remove(AnimationEffect animationeffect) {
      if (animationeffect != null) {
         animationeffect.spr_u203B_.spr_u201C_.remove(animationeffect);
      }

      int a;
      for (int j = a = 0; j < this.spr_u2026_.getTextAnimations().size(); j = a) {
         TextAnimationCollection textanimationcollection = this.spr_u2026_.getTextAnimations();
         a++;
         textanimationcollection.remove(animationeffect.getTextAnimation());
      }

      this.spr_uFE3B_.remove(animationeffect);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2516__u3027_/* $VF was: spr┖〧 */(spragr spragr, AnimationEffect animationeffect, CommonBehavior commonbehavior) throws AppException {
      commonbehavior.getTiming().setDuration(spragr.spr_u222C_);
      commonbehavior.getTiming().setAccelerate(spragr.spr_u2013_);
      commonbehavior.getTiming().setDecelerate(spragr.spr_u2042_);
      commonbehavior.getTiming().setAutoReverse(spragr.spr_uFEFF__u2014_);
      commonbehavior.getTiming().setRepeatCount(spragr.spr_u2046_);
      commonbehavior.getTiming().setRepeatDuration(spragr.spr_u233B_);
      commonbehavior.getTiming().setRestart(AnimationRestartType.getAnimationRestartTypeFromValue(spragr.spr_u2030_.spr_u2540_/* $VF was: spr╀ */()));
      commonbehavior.getTiming().setSpeed(spragr.spr_u222E_);
      commonbehavior.spr_u00B6_ = spragr.spr_u00B6_;
      commonbehavior.spr_u00A9_ = spragr.spr_u00B6__String_;
      commonbehavior.spr_u2031_ = EffectFillType.getEffectFillTypeFromValue(spragr.spr_u232C_.spr_u2540_/* $VF was: spr╀ */());
      commonbehavior.spr_u2019_ = spragr.spr_u201D_;
      CommonBehavior commonbehavior1;
      switch (sprnqba.spr_u201D_[spragr.spr_u2031_.ordinal()]) {
         case 1:
            commonbehavior1 = commonbehavior;


            commonbehavior.setAccumulate(TriState.TRUE);
            break;
         case 2:
            commonbehavior1 = commonbehavior;
            commonbehavior.setAccumulate(TriState.FALSE);
            break;
         case 3:
            commonbehavior.setAccumulate(TriState.NULL);
         default:
            commonbehavior1 = commonbehavior;
      }

      commonbehavior1.setAdditive(BehaviorAdditiveType.getBehaviorAdditiveTypeFromValue(spragr.spr_u2122_.spr_u2540_/* $VF was: spr╀ */()));
      Iterator iterator = spragr.spr_u2019__sprvfr_.iterator();

      while (iterator.hasNext()) {
         float a;
         if (!Float.isNaN(a = ((sprfdr)iterator.next()).spr_u2020_)) {
            commonbehavior.getTiming().setTriggerDelayTime(a);
         }
      }

      if (this.spr_u203B_ != null) {
         animationeffect.spr_u203C_ = this.spr_u203B_;
      } else {
         switch (sprnqba.spr_u2018_[spragr.spr_u2026_.spr_u2019_.ordinal()]) {
            case 1:

               int k = Integer.parseInt(spragr.spr_u2026_.spr_u2013_);
               animationeffect.spr_u203C_ = this.spr_u2508__u3027_/* $VF was: spr┈〧 */(k);
               if (animationeffect.spr_u203C_ == null) {
                  return;
               } else {
                  switch (sprnqba.spr_u203C_[spragr.spr_u2026_.spr_u2022_.ordinal()]) {
                     case 1:

                        switch (sprnqba.spr_u2026_[spragr.spr_u2026_.spr_u203C_.ordinal()]) {
                           case 1:

                              if (spragr.spr_u2026_ != null) {
                                 int a = (int)(spragr.spr_u2026_.spr_u2026_ & 4294967295L);
                                 int l = (int)(spragr.spr_u2026_.spr_uFE34_ & 4294967295L);
                                 if (animationeffect.spr_u203C_ instanceof sprenr) {
                                    sprenr ax;
                                    int j = (ax = (sprenr)animationeffect.spr_u203C_).getTextFrame().getParagraphs().getCount();
                                    if (a <= j - 1 && k >= 0 && l <= j - 1 && l >= 0) {
                                       animationeffect.spr_u224B_ = ax.getTextFrame().getParagraphs().get(a);
                                       animationeffect.spr_u201C_ = ax.getTextFrame().getParagraphs().get(l);
                                       return;
                                    }
                                 }
                              }
                              break;
                           case 2:
                              if ((spragr.spr_u2026_.spr_uFE34_ & 4294967295L) != 0L && (spragr.spr_u2026_.spr_u2026_ & 4294967295L) != 0L) {
                                 animationeffect.spr_u2030_ = (int)(spragr.spr_u2026_.spr_u2026_ & 4294967295L);
                                 animationeffect.spr_uFEFF__u2014_ = (int)(spragr.spr_u2026_.spr_uFE34_ & 4294967295L);
                                 return;
                              }
                              break;
                           default:
                              return;
                        }

                        return;
                     case 2:
                        commonbehavior.spr_u2018_ = new sprcyq();
                        commonbehavior.spr_u2018_.spr_u2013_ = spragr.spr_u2026_.spr_u2013_;
                        commonbehavior.spr_u2018_.spr_u2019_ = spragr.spr_u2026_.spr_u2019_;
                        commonbehavior.spr_u2018_.spr_u2022_ = sprrfr.spr_u203C_;
                        commonbehavior.spr_u2018_.spr_u2021_ = spragr.spr_u2026_.spr_u2021_;
                        switch (sprnqba.spr_u2019_[commonbehavior.spr_u2018_.spr_u2021_.ordinal()]) {
                           case 1:

                              commonbehavior.spr_u2018_.spr_u00B6_ = spragr.spr_u2026_.spr_u00B6_;
                              commonbehavior.spr_u2018_.spr_u2018_ = spragr.spr_u2026_.spr_u2018_;
                              return;
                           case 2:
                              commonbehavior.spr_u2018_.spr_uFE3B_ = spragr.spr_u2026_.spr_uFE3B_;
                              commonbehavior.spr_u2018_.spr_u00A7_ = spragr.spr_u2026_.spr_u00A7_;
                              commonbehavior.spr_u2018_.spr_u00AE_ = spragr.spr_u2026_.spr_u00AE_;
                        }
                     default:
                        return;
                  }
               }
            case 2:
               return;
            case 3:
               return;
            case 4:
               return;
            default:
               throw new AppException(sprwsga.spr_u2156__u201C_/* $VF was: spr⅖“ */(")?&2n"));
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u25A6__u3020_/* $VF was: spr▦〠 */(TimeNode timenode) throws AppException {
      if (timenode.spr_u2026_ != -1L) {
         this.spr_u2021_ = timenode.spr_u2026_ + -2147483648L;
         this.spr_u201C_ = timenode.spr_u00A7_ + -2147483648L;
         AnimationEffect a;
         AnimationEffect animationeffect1 = a = new AnimationEffect(this);
         animationeffect1.getTiming().setAccelerate(timenode.spr_u2013_);
         animationeffect1.getTiming().setDecelerate(timenode.spr_u2042_);
         animationeffect1.getTiming().setAutoReverse(timenode.spr_uFEFF__u2014_);
         if (Float.isInfinite(timenode.spr_u2046_)) {
            a.getTiming().setAnimationRepeatType(AnimationRepeatType.UtilEndOfSlide);
         }

         a.getTiming().setRepeatCount((float)((long)timenode.spr_u2046_));
         a.getTiming().setRepeatDuration(timenode.spr_u233B_);
         a.getTiming().setRestart(AnimationRestartType.getAnimationRestartTypeFromValue(timenode.spr_u2030_.spr_u2540_/* $VF was: spr╀ */()));
         a.getTiming().setSpeed(timenode.spr_u222E_);
         a.getTiming().setDuration(timenode.spr_u222C_);
         Iterator iterator = timenode.spr_u2019_.iterator();

         while (iterator.hasNext()) {
            sprfdr ax;
            if (!Float.isInfinite((ax = (sprfdr)iterator.next()).spr_u2020_)) {
               a.getTiming().setTriggerDelayTime(ax.spr_u2020_);
            }
         }

         iterator = timenode.spr_u232D_.iterator();

         while (iterator.hasNext()) {
            if (((sprfdr)iterator.next()).spr_u2026_ == sproer.spr_u203C_) {
               a.getTiming().setAnimationRepeatType(AnimationRepeatType.UtilNextClick);
            }
         }

         if (this.spr_u203B_ != null) {
            a.getTiming().setTriggerType(this.spr_u2018_);
         } else {
            switch (sprnqba.spr_u00B6_[timenode.spr_uFE3B_.ordinal()]) {
               case 1:

                  a.getTiming().setTriggerType(AnimationTriggerType.AFTER_PREVIOUS);
                  break;
               case 2:
                  a.getTiming().setTriggerType(AnimationTriggerType.ON_PAGE_CLICK);
                  break;
               case 3:
                  a.getTiming().setTriggerType(AnimationTriggerType.WITH_PREVIOUS);
                  break;
               default:
                  new AppException(sprpoa.spr_u2156__u201C_/* $VF was: spr⅖“ */("rLH\u0003ZLIMX\u0003]SLQSQUBHF\u001cU]OIF\u001d"));
            }
         }

int i; // recovered missing int local from for initializer
         for (int j = i = 0; j < timenode.getChildNodes().getCount(); j = ++i) {
            TimeNode timenode2;
            if ((timenode2 = timenode.getChildNodes().get(i)) instanceof spragr) {
               spragr spragr = (spragr)timenode2;
               CommonBehavior commonbehavior = null;
               CommonBehavior commonbehavior2;
               if (spragr instanceof sprefr) {
                  commonbehavior2 = commonbehavior = new AnimationMotion();
               } else if (spragr instanceof sprxfr) {
                  commonbehavior2 = commonbehavior = new AnimationSet();
               } else if (spragr instanceof sprhdr) {
                  commonbehavior2 = commonbehavior = new AnimationFilterEffect();
               } else if (spragr instanceof sprbdr) {
                  commonbehavior2 = commonbehavior = new AnimationProperty();
               } else {
                  label145:
                  if (spragr instanceof sprbar) {
                     try {
                        commonbehavior = new AnimationColorBehavior();
                     } catch (Exception exception) {
                        commonbehavior2 = commonbehavior;
                        exception.printStackTrace();
                        break label145;
                     }

                     commonbehavior2 = commonbehavior;
                  } else if (spragr instanceof sprigr) {
                     commonbehavior2 = commonbehavior = new AnimationScale();
                  } else if (spragr instanceof sprqcr) {
                     commonbehavior2 = commonbehavior = new AnimationRotation();
                  } else {
                     if (spragr instanceof sprdvq) {
                        commonbehavior = new AnimationCommandBehavior();
                     }

                     commonbehavior2 = commonbehavior;
                  }
               }

               commonbehavior2.spr_u2022_ = a;
               commonbehavior.spr_u2022__u253A_/* $VF was: spr•┺ */(spragr);
               a.getCommonBehaviorCollection().append(commonbehavior);
               this.spr_u2516__u3027_/* $VF was: spr┖〧 */(spragr, a, commonbehavior);
               if (spragr.spr_u2026_.spr_u2019_ == sprbfr.spr_u00B6_ && a.spr_u203C_ == null) {
                  return;
               }
            }
         }

         Iterator iterator3 = iterator = timenode.getSubNodes().iterator();

         while (iterator3.hasNext()) {
            TimeNode timenode3 = (TimeNode)iterator.next();
            iterator3 = iterator;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(a.spr_u2046_, timenode3);
         }

         a.spr_u2122_ = timenode.spr_u2022_;
         a.spr_u00AE_ = timenode.spr_u201C_;
         a.spr_u232D_ = timenode.spr_u00AC_;
         a.spr_u2022_ = EffectFillType.getEffectFillTypeFromValue(timenode.spr_u232C_.spr_u2540_/* $VF was: spr╀ */());
         a.spr_u2023_ = timenode.spr_u2327_;
         switch (sprnqba.spr_u2031_[a.spr_u2023_.ordinal()]) {
            case 1:
               animationeffect1 = a;


               a.spr_u224C_ = TimeNodePresetClassType.ENTRANCE;
               break;
            case 2:
               animationeffect1 = a;
               a.spr_u224C_ = TimeNodePresetClassType.EXIT;
               break;
            case 3:
               animationeffect1 = a;
               a.spr_u224C_ = TimeNodePresetClassType.EMPHASIS;
               break;
            case 4:
               animationeffect1 = a;
               a.spr_u224C_ = TimeNodePresetClassType.PATH;
               break;
            case 5:
               a.spr_u224C_ = TimeNodePresetClassType.MEDIA_CALL;
            default:
               animationeffect1 = a;
         }

         animationeffect1.spr_u2339_ = timenode.spr_uFE34_;
         a.spr_u21A0_ = ((spragr)timenode.getChildNodes().get(0)).spr_u2026_.spr_u2022_ == sprrfr.spr_u2026_;
         a.spr_u201D_ = AnimationEffect.spr_u25CF__u2539_/* $VF was: spr●┹ */(this.spr_u2021_, timenode.spr_u2327_);
         a.spr_uFE34_ = AnimationEffect.getEffectSubtypeByID(a.spr_u2023_, a.spr_u201D_, this.spr_u201C_);
         this.spr_u2501__u2584_/* $VF was: spr━▄ */(a);
         CommonBehaviorCollection commonbehaviorcollection;
         if ((commonbehaviorcollection = a.getCommonBehaviorCollection()) != null) {
            Iterator iterator2 = commonbehaviorcollection.iterator();

            while (iterator2.hasNext()) {
               CommonBehavior commonbehavior1;
               float f = Float.isNaN((commonbehavior1 = (CommonBehavior)iterator2.next()).spr_u201D_.spr_u201D_) ? 0.0F : commonbehavior1.spr_u201D_.spr_u201D_;
               if (!Float.isNaN(commonbehavior1.spr_u201D_.getTriggerDelayTime())) {
                  f += commonbehavior1.spr_u201D_.getTriggerDelayTime();
               }

               if (f > 0.0F && (Float.isNaN(a.spr_u2013_.spr_u201D_) || f > a.spr_u2013_.spr_u201D_)) {
                  a.spr_u2013_.spr_u201D_ = f;
               }
            }
         }

         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_uFE3B_, a);
      }

      Iterator iterator1 = timenode.getChildNodes().iterator();

      while (iterator1.hasNext()) {
         TimeNode timenode1;
         if ((timenode1 = (TimeNode)iterator1.next()) instanceof sprdbr) {
            this.spr_u25A6__u3020_/* $VF was: spr▦〠 */(timenode1);
         }
      }
   }

   public AnimationEffect spr_u2534__u3020_/* $VF was: spr┴〠 */(
      Shape shape,
      AnimationEffectType animationeffecttype,
      AnimationEffectSubtype animationeffectsubtype,
      TimeNodePresetClassType timenodepresetclasstype,
      AnimationTriggerType animationtriggertype
   ) throws Exception {
      this.spr_u203B_ = shape;
      this.spr_u2018_ = animationtriggertype;
      sprnxy sprnxy = this.spr_u2026_.spr_u251D__u00AE_/* $VF was: spr┝® */().spr_u203B__u2591_/* $VF was: spr※░ */();
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      String a = sprnxy.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u25A0__u250E_/* $VF was: spr■┎ */();
      sprhfr sprhfr = sprnxy.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u25A1__u253B_/* $VF was: spr□┻ */("par", a);
      String ax;
      if ((ax = AnimationEffect.spr_u3027__u2539_/* $VF was: spr〧┹ */(animationeffecttype, animationeffectsubtype, timenodepresetclasstype, shape)) == null) {
         ax = AnimationEffect.spr_u3027__u2539_/* $VF was: spr〧┹ */(animationeffecttype, AnimationEffectSubtype.NONE, timenodepresetclasstype, shape);
      }

      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = sprnxy.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(a);
      aobject[1] = sprnxy.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
      sprhfr.spr_u252A__u253B_/* $VF was: spr┪┻ */(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(ax, aobject));
      sprhfr.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      sprhfr.spr_u215B__u253A_/* $VF was: spr⅛┺ */();
      sprdbr axx = new sprdbr();
      axx.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);
      this.spr_u25A6__u3020_/* $VF was: spr▦〠 */(axx);
      sprnxy.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u2538__u253B_/* $VF was: spr┸┻ */(sprhfr);
      this.spr_u203B_ = null;
      AnimationEffect animationeffect = (AnimationEffect)this.spr_uFE3B_.get(this.spr_uFE3B_.size() - 1);
      animationeffect.getTiming().setTriggerType(animationtriggertype);
      return animationeffect;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2501__u2584_/* $VF was: spr━▄ */(AnimationEffect animationeffect) {
      AnimationEffectType a = animationeffect.getAnimationEffectType();
      CommonBehaviorCollection ax;
      if ((ax = animationeffect.getCommonBehaviorCollection()) != null) {
         if (String.valueOf(a).contains(sprwsga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e.*'"))) {
            if (ax.getCount() > 0 && ax.get(0) instanceof AnimationMotion) {
               animationeffect.spr_u2013_.setDuration(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ax.get(0), AnimationMotion.class).spr_u201D__Timing_.getDuration());
            }
         } else if (sprvvja.spr_u2440__u2531_/* $VF was: spr⑀┱ */(spr_u2031_, a) >= 0) {
            if (ax.getCount() > 0) {
               animationeffect.spr_u2013_.setDuration(ax.get(0).spr_u201D_.getDuration());
            }
         } else {
            if (sprvvja.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(spr_u00A9_, a, 0, spr_u00A9_.length) >= 0) {
               Iterator iterator = ax.iterator();

               while (iterator.hasNext()) {
                  CommonBehavior axx;
                  if (!((axx = (CommonBehavior)iterator.next()) instanceof AnimationSet)) {
                     animationeffect.spr_u2013_.spr_u201D_ = axx.spr_u201D_.spr_u201D_;
                     return;
                  }
               }
            }

            switch (sprnqba.spr_u2020_[a.ordinal()]) {
               case 1:

                  animationeffect.spr_u2013_.spr_u201D_ = ax.get(0).spr_u201D_.getDuration() / 0.95F;
                  return;
               case 2:
               case 3:
               case 4:
               case 5:
               case 6:
                  animationeffect.spr_u2013_.spr_u201D_ = ax.get(1).spr_u201D_.getDuration() * 2.0F;
                  return;
               case 7:
                  animationeffect.spr_u2013_.spr_u201D_ = ax.get(1).spr_u201D_.getDuration() / 0.29F;
                  return;
               case 8:
                  animationeffect.spr_u2013_.spr_u201D_ = ax.get(1).spr_u201D_.getDuration() * 10.0F;
                  return;
               case 9:
                  animationeffect.spr_u2013_.spr_u201D_ = ax.get(0).spr_u201D_.getDuration();
                  return;
               case 10:
                  animationeffect.spr_u2013_.spr_u201D_ = ax.get(1).spr_u201D_.getDuration();
                  return;
               case 11:
                  animationeffect.spr_u2013_.spr_u201D_ = ax.get(1).spr_u201D_.getDuration() / 0.8F;
                  return;
               case 12:
                  animationeffect.spr_u2013_.spr_u201D_ = ax.get(1).spr_u201D_.getDuration() / 0.6F;
                  return;
               case 13:
                  animationeffect.spr_u2013_.spr_u201D_ = ax.get(0).spr_u201D_.getDuration() + ax.get(0).spr_u201D_.spr_u00A9_;
                  return;
               case 14:
                  animationeffect.spr_u2013_.spr_u201D_ = ax.get(1).spr_u201D_.getDuration() / 0.455F;
                  return;
               case 15:
                  animationeffect.spr_u2013_.spr_u201D_ = ax.get(0).spr_u201D_.getDuration() * 10.0F;
                  return;
               case 16:
               case 17:
                  animationeffect.spr_u2013_.spr_u201D_ = ax.get(0).spr_u201D_.getDuration() * 2.0F;
                  return;
               case 18:
                  animationeffect.spr_u2013_.spr_u201D_ = ax.get(1).spr_u201D_.getDuration() / 0.385F;
            }
         }
      }
   }

   public Shape getTriggerShape() {
      return this.spr_u2046_;
   }

   public AnimationEffect get(int i) {
      return (AnimationEffect)this.spr_uFE3B_.get(i);
   }

   public sprcwr spr_u00A7__u253A_/* $VF was: spr§┺ */() {
      return this.spr_u2022_;
   }

   public AnimationEffectCollection(TimeLine timeline) {
      this.spr_u00AE_ = 0.0F;
      this.spr_u2019_ = 0.0F;
      this.spr_u2022_ = new sprcwr();
      this.spr_u2026_ = timeline;
   }

   public AnimationEffect addEffect(IShape ishape, AnimationEffectType animationeffecttype) throws Exception {
      return this.spr_u2593__u3020_/* $VF was: spr▓〠 */(ishape, animationeffecttype, AnimationEffectSubtype.NONE, AnimationTriggerType.ON_PAGE_CLICK);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2587__u3020_/* $VF was: spr▇〠 */(AnimationEffect animationeffect) throws AppException, IllegalAccessException, InstantiationException, InvocationTargetException {
      sprfdr sprfdr = null;
      sprdbr sprdbr = null;
      if (animationeffect.getTiming().getTriggerType() == AnimationTriggerType.WITH_PREVIOUS && this.spr_u2122_ != null) {
         sprdbr = this.spr_u2122_;
      } else {
         sprdbr = new sprdbr();
         (this.spr_u2122_ = sprdbr).spr_u232B_ = ++this.spr_u00A7_;
         sprdbr.spr_u232C_ = sprler.spr_u2031_;
         sprdbr.spr_u2022_ = false;
         sprdbr.spr_u201C_ = sprcdr.spr_u2031_;
         sprdbr.spr_u00AC_ = Float.NaN;
         sprdbr.spr_u222E_ = 1.0F;
         sprdbr.spr_u2013_ = 0.0F;
         sprdbr.spr_u2042_ = 0.0F;
         sprfdr sprfdrx = sprfdr = new sprfdr();
         sprfdrx.spr_u2020_ = this.spr_u00B6_;
         sprfdrx.spr_u2026_ = sproer.spr_u00A9_;
         sprfdrx.spr_u201D_.spr_u2019_ = sprbfr.spr_u2026_;
         sprdbr.spr_u2019_.spr_u2159__u2539_/* $VF was: spr⅙┹ */(sprfdr);
         this.spr_u203C_.getChildNodes().spr_u2538__u253A_/* $VF was: spr┸┺ */(sprdbr);
      }

      do {
         sprdbr sprdbrx = new sprdbr();
         sprdbr.getChildNodes().spr_u2538__u253A_/* $VF was: spr┸┺ */(sprdbrx);
         sprdbrx.spr_u232B_ = ++this.spr_u00A7_;
         sprdbrx.spr_u2026_ = AnimationEffect.spr_u250F__u2539_/* $VF was: spr┏┹ */(animationeffect.spr_u201D_, animationeffect.spr_u2023_) - -2147483648L;
         sprdbrx.spr_u00A7_ = AnimationEffect.spr_u2555__u253A_/* $VF was: spr╕┺ */(animationeffect.spr_uFE34_) - -2147483648L;
         sprdbrx.spr_u2327_ = animationeffect.spr_u2023_;
         sprdbrx.spr_u2013_ = animationeffect.getTiming().getAccelerate();
         sprdbrx.spr_u2042_ = animationeffect.getTiming().getDecelerate();
         sprdbrx.spr_uFEFF__u2014_ = animationeffect.getTiming().getAutoReverse();
         sprdbrx.spr_u2030_ = sprgwq.spr_u252F__u253A_/* $VF was: spr┯┺ */(animationeffect.getTiming().getRestart().getValue());
         sprdbrx.spr_u222E_ = animationeffect.getTiming().getSpeed();
         sprdbrx.spr_u222C_ = animationeffect.getTiming().getDuration();
         sprdbrx.spr_u2046_ = animationeffect.getTiming().getRepeatCount();
         if (animationeffect.getTiming().getAnimationRepeatType() != AnimationRepeatType.Number) {
            sprdbrx.spr_u2046_ = Float.POSITIVE_INFINITY;
         }

         sprdbrx.spr_u232C_ = sprler.spr_u251D__u2539_/* $VF was: spr┝┹ */(animationeffect.spr_u2022_.getValue());
         sprdbrx.spr_u2022_ = animationeffect.spr_u2122_;
         sprdbrx.spr_u201C_ = animationeffect.spr_u00AE_;
         sprdbrx.spr_u00AC_ = animationeffect.spr_u232D_;
         animationeffect.spr_u00A9_ = sprdbrx;
         if (animationeffect.getTiming().getTriggerType() != null) {
            switch (sprnqba.spr_u201C_[animationeffect.getTiming().getTriggerType().ordinal()]) {
               case 1:

                  sprdbrx.spr_uFE3B_ = sprtfr.spr_u00AE_;
                  break;
               case 2:
                  sprdbrx.spr_uFE3B_ = sprtfr.spr_u201C_;
                  break;
               case 3:
                  sprdbrx.spr_uFE3B_ = sprtfr.spr_u2031_;
                  break;
               default:
                  throw new AppException(sprpoa.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZBUO\u0012"));
            }
         }

         sprfdr = new sprfdr();
         sprfdr.spr_u2020_ = animationeffect.getTiming().getTriggerDelayTime();
         sprfdr.spr_u2026_ = sproer.spr_u00A9_;
         sprfdr.spr_u201D_.spr_u2019_ = sprbfr.spr_u2026_;
         sprdbrx.spr_u2019_.spr_u2159__u2539_/* $VF was: spr⅙┹ */(sprfdr);
         if (animationeffect.getTiming().getAnimationRepeatType() == AnimationRepeatType.UtilNextClick) {
            sprfdr ax = new sprfdr();
            ax.spr_u2026_ = sproer.spr_u203C_;
            ax.spr_u201D_.spr_u2019_ = sprbfr.spr_u201D_;
            sprdbrx.spr_u232D_.spr_u2159__u2539_/* $VF was: spr⅙┹ */(ax);
         }

         this.spr_u2019_ = 0.0F;
         this.spr_u25CF__u3020_/* $VF was: spr●〠 */(animationeffect);

         Iterator iterator;
         for (Iterator iterator3 = iterator = animationeffect.spr_u00B6_.iterator(); iterator3.hasNext(); iterator3 = iterator) {
            CommonBehavior commonbehavior = (CommonBehavior)iterator.next();
            spragr spragr = null;
            spragr[] aspragr1 = new spragr[1];
            boolean flag = true;
            aspragr1[0] = spragr;
            spragr[] ax = aspragr1;
            commonbehavior.spr_u253E__u253A_/* $VF was: spr┾┺ */(ax);
            if ((spragr = ax[0]) == null) {
               throw new AppException(sprwsga.spr_u2156__u201C_/* $VF was: spr⅖“ */(")?&2a"));
            }

            spragr spragrx;
            switch (sprnqba.spr_u00A9_[commonbehavior.getAccumulate().ordinal()]) {
               case 1:
                  spragrx = spragr;


                  spragr.spr_u2031_ = sprmwq.spr_u201D_;
                  break;
               case 2:
                  spragrx = spragr;
                  spragr.spr_u2031_ = sprmwq.spr_u203C_;
                  break;
               case 3:
                  spragr.spr_u2031_ = sprmwq.spr_u2020_;
               default:
                  spragrx = spragr;
            }

            spragrx.spr_u201D_ = commonbehavior.spr_u2019_;
            spragr.spr_u2022__boolean_ = false;
            spragr.spr_u201C__sprcdr_ = sprcdr.spr_u2031_;
            spragr.spr_u00AC_ = Float.NaN;
            spragr.spr_u222C_ = commonbehavior.getTiming().getDuration();
            spragr.spr_u222E_ = commonbehavior.getTiming().getSpeed();
            spragr.spr_u2013_ = commonbehavior.getTiming().getAccelerate();
            spragr.spr_u2042_ = commonbehavior.getTiming().getDecelerate();
            spragr.spr_uFEFF__u2014_ = commonbehavior.getTiming().getAutoReverse();
            spragr.spr_u2046_ = commonbehavior.getTiming().getRepeatCount();
            spragr.spr_u2122_ = sprryq.spr_u2502__u253A_/* $VF was: spr│┺ */(commonbehavior.getAdditive().getValue());
            spragr.spr_u2026_.spr_u2019_ = sprbfr.spr_u00B6_;
            spragr.spr_u2026_.spr_u2013_ = Long.toString(animationeffect.spr_u203C_.spr_u2120__u253E_/* $VF was: spr℠┾ */());
            if (!Float.isNaN(animationeffect.getTiming().getDuration()) && animationeffect.getAnimationEffectType() == AnimationEffectType.FLASH_BULB) {
               if (commonbehavior instanceof AnimationFilterEffect) {
                  spragr.spr_u222C_ = animationeffect.getTiming().getDuration();
               }

               if (commonbehavior instanceof AnimationScale) {
                  spragr.spr_u222C_ = animationeffect.getTiming().getDuration() / 2.0F;
               }
            }

            if (animationeffect.getStartParagraph() != null && animationeffect.getEndParagraph() != null) {
               spragr.spr_u2026_.spr_u2022_ = sprrfr.spr_u2031_;
               spragr.spr_u2026_.spr_u203C_ = sprzer.spr_u2018_;
               sprenr sprenr = (sprenr)animationeffect.spr_u203C_;

               int axx;
               for (int j = axx = 0; j < sprenr.spr_u201C_.spr_u21C6_.getCount(); j = ++axx) {
                  if (sprenr.spr_u201C_.spr_u21C6_.get(axx) == animationeffect.getStartParagraph()) {
                     spragr.spr_u2026_.spr_u2026_ = Long.valueOf((long)axx);
                  }

                  if (sprenr.spr_u201C_.spr_u21C6_.get(axx) == animationeffect.getEndParagraph()) {
                     spragr.spr_u2026_.spr_uFE34_ = Long.valueOf((long)axx);
                  }
               }
            }

            if (animationeffect.spr_u2031_ != -1 && animationeffect.spr_u2021_ != -1) {
               spragr.spr_u2026_.spr_u2022_ = sprrfr.spr_u2031_;
               spragr.spr_u2026_.spr_u203C_ = sprzer.spr_u2018_;
               spragr.spr_u2026_.spr_uFE34_ = spragr.spr_u2026_.spr_u2026_ = animationeffect.spr_u2031_;
               animationeffect.getTextAnimation().setParagraphBuildType(ParagraphBuildType.CUST);
            }

            if (animationeffect.spr_u252E__u253A_/* $VF was: spr┮┺ */() != -1 && animationeffect.spr_u252D__u2539_/* $VF was: spr┭┹ */() != -1) {
               spragr.spr_u2026_.spr_u2022_ = sprrfr.spr_u2031_;
               spragr.spr_u2026_.spr_u203C_ = sprzer.spr_u2031_;
               spragr.spr_u2026_.spr_u2026_ = Long.valueOf((long)animationeffect.spr_u252E__u253A_/* $VF was: spr┮┺ */());
               spragr.spr_u2026_.spr_uFE34_ = Long.valueOf((long)animationeffect.spr_u252D__u2539_/* $VF was: spr┭┹ */());
            }

            spragr.spr_u232C_ = sprler.spr_u251D__u2539_/* $VF was: spr┝┹ */(commonbehavior.spr_u2031_.getValue());
            spragr.spr_u201C_ = commonbehavior.spr_u00A9_;
            spragr.spr_u232B_ = ++this.spr_u00A7_;
            float f1 = Float.isNaN(commonbehavior.getTiming().getTriggerDelayTime()) ? 0.0F : commonbehavior.getTiming().getTriggerDelayTime();
            if (f1 + commonbehavior.getTiming().getDuration() > this.spr_u2019_) {
               this.spr_u2019_ = f1 + commonbehavior.getTiming().getDuration();
            }

            if (!Float.isNaN(commonbehavior.getTiming().getTriggerDelayTime())) {
               sprfdr = new sprfdr();
               sprfdr.spr_u2020_ = commonbehavior.getTiming().getTriggerDelayTime();
               sprfdr.spr_u2026_ = sproer.spr_u00A9_;
               sprfdr.spr_u201D_.spr_u2019_ = sprbfr.spr_u2026_;
               spragr.spr_u2019__sprvfr_.spr_u2159__u2539_/* $VF was: spr⅙┹ */(sprfdr);
            }

            sprdbrx.getChildNodes().spr_u2538__u253A_/* $VF was: spr┸┺ */(spragr);
         }

         for (Iterator iterator2 = iterator = animationeffect.spr_u2046_.iterator(); iterator2.hasNext(); iterator2 = iterator) {
            TimeNode timenode;
            label137: {
               if ((timenode = (TimeNode)iterator.next()) instanceof TimeNodeAudioEx) {
                  TimeNodeAudioEx timenodeaudioex;
                  Iterator iterator1 = (timenodeaudioex = (TimeNodeAudioEx)timenode).spr_u2019_.iterator();

                  while (iterator1.hasNext()) {
                     sprfdr sprfdrx;
                     if ((sprfdrx = (sprfdr)iterator1.next()).spr_u2026_ == sproer.spr_u2020_) {
                        sprdbrx = sprdbrx;
                        sprfdrx.spr_u203C_.spr_u257C__u253A_/* $VF was: spr╼┺ */("val", "", sprdbrx.spr_u232B_);
                        break label137;
                     }
                  }
               }

               sprdbrx = sprdbrx;
            }

            sprdbrx.getSubNodes().spr_u2538__u253A_/* $VF was: spr┸┺ */(timenode);
         }

         if (animationeffect.getTiming().getTriggerType() == AnimationTriggerType.WITH_PREVIOUS) {
            float f;
            if ((f = this.spr_u2019_ + (Float.isNaN(animationeffect.getTiming().getTriggerDelayTime()) ? 0.0F : animationeffect.getTiming().getTriggerDelayTime()))
               > this.spr_u00AE_) {
               this.spr_u00B6_ = this.spr_u00B6_ - this.spr_u00AE_;
               this.spr_u00B6_ += f;
            }
         } else {
            this.spr_u00B6_ = this.spr_u00B6_
               + (this.spr_u2019_ + (Float.isNaN(animationeffect.getTiming().getTriggerDelayTime()) ? 0.0F : animationeffect.getTiming().getTriggerDelayTime()));
         }

         this.spr_u00AE_ = this.spr_u2019_ + (Float.isNaN(animationeffect.getTiming().getTriggerDelayTime()) ? 0.0F : animationeffect.getTiming().getTriggerDelayTime());
         animationeffect.spr_u2031_++;
      } while (
         animationeffect.spr_u2031_ <= animationeffect.spr_u2021_
            && animationeffect.spr_u2031_ < ((sprenr)animationeffect.getShapeTarget()).getTextFrame().getParagraphs().getCount()
      );
   }

   public void spr_u2031__u3027_/* $VF was: spr‱〧 */(boolean i) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      this.spr_u00B6_ = 0.0F;
      this.spr_u00AE_ = 0.0F;
      this.spr_u203C_ = new sprdbr();
      this.spr_u203C_.spr_u232B_ = ++this.spr_u00A7_;
      this.spr_u203C_.spr_u232C_ = sprler.spr_u2031_;
      this.spr_u203C_.spr_u2022_ = false;
      this.spr_u203C_.spr_u201C_ = sprcdr.spr_u2031_;
      this.spr_u203C_.spr_u00AC_ = Float.NaN;
      this.spr_u203C_.spr_u222E_ = 1.0F;
      this.spr_u203C_.spr_u2013_ = 0.0F;
      this.spr_u203C_.spr_u2042_ = 0.0F;
      this.spr_u203C_.spr_u2019_.spr_u2159__u2539_/* $VF was: spr⅙┹ */(new sprfdr());
      AnimationEffectCollection animationeffectcollection1;
      if (this.spr_u201D_ == sprtfr.spr_u00B6_ && i) {
         animationeffectcollection1 = this;
         this.spr_u203C_.spr_u2019_.spr_u2534_/* $VF was: spr┴ */(0).spr_u2020_ = 0.0F;
      } else {
         animationeffectcollection1 = this;
         this.spr_u203C_.spr_u2019_.spr_u2534_/* $VF was: spr┴ */(0).spr_u2020_ = Float.POSITIVE_INFINITY;
      }

      animationeffectcollection1.spr_u203C_.spr_u2019_.spr_u2534_/* $VF was: spr┴ */(0).spr_u201D_.spr_u2019_ = sprbfr.spr_u2026_;
      AnimationEffect a;
      if (i
         && (
            (a = (AnimationEffect)this.spr_uFE3B_.get(0)).getTiming().getTriggerType() == AnimationTriggerType.AFTER_PREVIOUS
               || a.getTiming().getTriggerType() == AnimationTriggerType.WITH_PREVIOUS
         )) {
         this.spr_u203C_.spr_u2019_.spr_u2159__u2539_/* $VF was: spr⅙┹ */(new sprfdr());
         this.spr_u203C_.spr_u2019_.spr_u2534_/* $VF was: spr┴ */(1).spr_u2020_ = 0.0F;
         this.spr_u203C_.spr_u2019_.spr_u2534_/* $VF was: spr┴ */(1).spr_u2026_ = sproer.spr_u2031_;
         this.spr_u203C_.spr_u2019_.spr_u2534_/* $VF was: spr┴ */(1).spr_u201D_.spr_u2019_ = sprbfr.spr_u2026_;
         sprnxy ax = null;

         try {
            ax = this.spr_u2026_.spr_u251D__u00AE_/* $VF was: spr┝® */().spr_u203B__u2591_/* $VF was: spr※░ */();
         } catch (Exception exception) {
            exception.printStackTrace();
         }

         String s = sprenz.spr_u201C_;
         String s1 = ax.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
         this.spr_u203C_.spr_u2019_.spr_u2534_/* $VF was: spr┴ */(1).spr_u203C_ = (sprhfr)ax.createElement(s1, "tn", s);
         this.spr_u203C_.spr_u2019_.spr_u2534_/* $VF was: spr┴ */(1).spr_u203C_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         int j = this.spr_u00A7_ - 1;
         this.spr_u203C_.spr_u2019_.spr_u2534_/* $VF was: spr┴ */(1).spr_u203C_.spr_u2593__u253A_/* $VF was: spr▓┺ */("val", "", j, 0);
      }

      this.spr_u2020_.getChildNodes().spr_u2538__u253A_/* $VF was: spr┸┺ */(this.spr_u203C_);
   }

   public Shape spr_u2508__u3027_/* $VF was: spr┈〧 */(int i) throws AppException {
      Iterator iterator = this.spr_u2026_.spr_u251D__u00AE_/* $VF was: spr┝® */().spr_u2556__u322D__u20DF_/* $VF was: spr╖㈭⃟ */().iterator();

      while (iterator.hasNext()) {
         Shape a;
         if (((a = (Shape)iterator.next()).spr_u2120__u253E_/* $VF was: spr℠┾ */() & 4294967295L) == i) {
            return a;
         }
      }

      return null;
   }

   @Override
   public sprtca iterator() {
      return this.spr_uFE3B_.iterator();
   }

   public int getCount() {
      return this.spr_uFE3B_.size();
   }

   public void setTriggerShape(Shape shape) {
      this.spr_u2046_ = shape;
   }

   public void spr_u3004__u3020_/* $VF was: spr〄〠 */(IShape ishape) {
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = this.spr_uFE3B_.iterator();

      while (iterator.hasNext()) {
         AnimationEffect a;
         if ((a = (AnimationEffect)iterator.next()).spr_u203C_ == ishape) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, a);
         }
      }

      Iterator iterator1 = iterator = sprwvn.iterator();

      while (iterator1.hasNext()) {
         AnimationEffect animationeffect1 = (AnimationEffect)iterator.next();
         iterator1 = iterator;
         this.remove(animationeffect1);
      }
   }

   public int spr_u258E__u3020_/* $VF was: spr▎〠 */(IShape ishape) {
      int i = 0;
      Iterator iterator = this.spr_uFE3B_.iterator();

      while (iterator.hasNext()) {
         if (((AnimationEffect)iterator.next()).spr_u203C_ == ishape) {
            i++;
         }
      }

      return i;
   }
}
